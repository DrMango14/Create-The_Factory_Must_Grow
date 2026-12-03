package com.drmangotea.tfmg.content.electricity.packets;

import com.drmangotea.tfmg.content.electricity.ElectricalProperties;
import com.drmangotea.tfmg.content.electricity.ElectricalNetworkManager;
import com.drmangotea.tfmg.content.electricity.ElectricalNetwork;
import com.drmangotea.tfmg.content.electricity.WireConnection;
import com.drmangotea.tfmg.content.electricity.content.DirectionalElectricalProperties;
import com.drmangotea.tfmg.content.electricity.saved_data.NetworkSavedData;
import com.drmangotea.tfmg.content.electricity.simulation.ElectricalComponent;
import com.drmangotea.tfmg.content.electricity.simulation.IdealVoltageSource;
import com.drmangotea.tfmg.content.electricity.simulation.Resistance;
import com.drmangotea.tfmg.content.electricity.simulation.Transformer;
import com.drmangotea.tfmg.registry.TFMGPackets;
import com.simibubi.create.content.trains.graph.DimensionPalette;
import net.createmod.catnip.net.base.ClientboundPacketPayload;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NetworkLoadPacket implements ClientboundPacketPayload {
    public static final StreamCodec<FriendlyByteBuf, NetworkLoadPacket> STREAM_CODEC = StreamCodec.of((b, v) -> v.write(b), NetworkLoadPacket::new);
	
    public Map<ResourceKey<Level>, ElectricalNetwork> networks = new HashMap<>();

    public NetworkLoadPacket(List<ElectricalNetwork> networks) {
        networks.forEach(n -> {
            if (n.world instanceof ServerLevel level) {
                this.networks.put(level.dimension(), n);
            }
        });
    }

    public NetworkLoadPacket(FriendlyByteBuf buffer) {
        int networkCount = buffer.readInt();

        DimensionPalette dimensions = DimensionPalette.receive(buffer);

        for (int i = 0; i < networkCount; i++) {
            ResourceKey<Level> dimension = dimensions.decode(i);

            ElectricalNetwork network = new ElectricalNetwork(null);

            int memberCount = buffer.readInt();

            for (int j = 0; j < memberCount; j++) {
                BlockPos position = buffer.readBlockPos();

                ResourceLocation id = buffer.readResourceLocation();
                Direction direction = Direction.from3DDataValue(buffer.readInt());
                List<Direction> directions = new ArrayList<>();
                int directionCount = buffer.readInt();
                for (int k = 0; k < directionCount; k++) {
                    directions.add(Direction.from3DDataValue(buffer.readInt()));
                }

                ElectricalProperties properties = NetworkSavedData.getElectricalProperties(id, direction, directions, position);
				if (properties == null) return;

                int resistorCount = buffer.readInt();
                List<Double> resistors = new ArrayList<>();
                for (int y = 0; y < resistorCount; y++) {
                    resistors.add(buffer.readDouble());
                }

                int sourceCount = buffer.readInt();
                List<Integer> sources = new ArrayList<>();
                for (int y = 0; y < sourceCount; y++) {
                    sources.add(buffer.readInt());
                }

                int transformerCount = buffer.readInt();
                List<Double> transformers = new ArrayList<>();
                for (int y = 0; y < transformerCount; y++) {
                    transformers.add(buffer.readDouble());
                }
                int rIndex = 0;
                int sIndex = 0;
                int tIndex = 0;

                for (ElectricalComponent c : properties.components) {

                    if (c instanceof Resistance r && !resistors.isEmpty()) {
                        r.resistance = resistors.get(rIndex);

                        rIndex++;
                    }
                    if (c instanceof IdealVoltageSource s && !sources.isEmpty()) {
                        s.amplitude = sources.get(sIndex);
                        sIndex++;
                    }
                    if (c instanceof Transformer t && !transformers.isEmpty()) {
                        t.turnsRatio = transformers.get(tIndex);
                        tIndex++;
                    }
                }
                network.members.put(position, properties);

            }

            network.connections.addAll(WireConnection.STREAM_LIST_CODEC.decode(buffer));
			
            networks.put(dimension, network);
        }
    }

    public void write(FriendlyByteBuf buffer) {
        buffer.writeInt(networks.size());
        DimensionPalette dimensions = new DimensionPalette();
        networks.forEach((d, n) -> dimensions.encode(d));
        dimensions.send(buffer);

        networks.forEach((a, network) -> {
            buffer.writeInt(network.members.size());
			
            for (var entry : network.members.entrySet()) {
                buffer.writeBlockPos(entry.getKey());
                ElectricalProperties property = entry.getValue();
                buffer.writeResourceLocation(property.getType().id());

                //
                Direction direction = Direction.NORTH;
                if (property instanceof DirectionalElectricalProperties directionalProperties) {
                    direction = directionalProperties.direction;
                }
                buffer.writeInt(direction.get3DDataValue());

                buffer.writeInt(property.getConnectableDirections().size());
                for (Direction d : property.getConnectableDirections()) {
                    buffer.writeInt(d.get3DDataValue());
                }

                //
                List<Resistance> resistors = new ArrayList<>();
                List<IdealVoltageSource> sources = new ArrayList<>();
                List<Transformer> transformers = new ArrayList<>();
                for (ElectricalComponent component : property.components) {
                    if (component instanceof IdealVoltageSource source) {
                        sources.add(source);
                    }
                    if (component instanceof Resistance resistance) {
                        resistors.add(resistance);
                    }
                    if (component instanceof Transformer transformer) {
                        transformers.add(transformer);
                    }
                }
                buffer.writeInt(resistors.size());
                resistors.forEach(r -> buffer.writeDouble(r.resistance));
                buffer.writeInt(sources.size());
                sources.forEach(r -> buffer.writeInt((int) r.amplitude));
                buffer.writeInt(transformers.size());
                transformers.forEach(t -> buffer.writeDouble(t.turnsRatio));
            }
			WireConnection.STREAM_LIST_CODEC.encode(buffer, network.connections);
        });
    }

    @Override
    public void handle(LocalPlayer player) {
        ElectricalNetwork network = networks.get(player.level().dimension());
		if (network == null) return;
		
		ElectricalNetwork present = ElectricalNetworkManager.getNetwork(player.level());
		present.members.putAll(network.members);
		present.connections.addAll(network.connections);
    }

    @Override
    public PacketTypeProvider getTypeProvider() {
        return TFMGPackets.NETWORK_LOAD;
    }
}
