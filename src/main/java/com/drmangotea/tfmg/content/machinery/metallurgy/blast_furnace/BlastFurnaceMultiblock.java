/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.content.machinery.metallurgy.blast_furnace;

import com.drmangotea.tfmg.config.TFMGConfigs;
import com.drmangotea.tfmg.registry.TFMGBlocks;
import com.drmangotea.tfmg.registry.TFMGTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

import static net.minecraft.world.level.block.HorizontalDirectionalBlock.FACING;

public class BlastFurnaceMultiblock {
    private final BlastFurnaceOutputBlockEntity master;
    private @Nullable BlockPos tuyerePos;
    private @Nullable BlastFurnaceHatchBlockEntity tuyere;
    private @Nullable BlockPos topHatchPos;
    private @Nullable BlastFurnaceHatchBlockEntity topHatch;
    private int size = 0;
    private boolean reinforced = false;

    public BlastFurnaceMultiblock(BlastFurnaceOutputBlockEntity master) {
        this.master = master;
    }

    public void setTuyere(@Nullable BlockPos pos) {
        this.tuyerePos = pos;
        this.tuyere = null;
        if (pos != null)
            reevaluateTuyere(pos);
    }

    public void setTopHatch(@Nullable BlockPos pos) {
        this.topHatchPos = pos;
        this.topHatch = null;
        if (pos != null)
            reevaluateTopHatch(pos);
    }

    public void reevaluateTuyere(BlockPos pos) {
        if (master.getLevel() == null) return;
        BlockEntity potentialTuyere = master.getLevel().getBlockEntity(pos);
        if (potentialTuyere instanceof BlastFurnaceHatchBlockEntity hatch) {
            this.tuyere = hatch;
            hatch.setTuyere();
        } else {
            this.tuyere = null;
            setTuyere(null);
        }
    }

    public void reevaluateTopHatch(BlockPos pos) {
        if (master.getLevel() == null) return;
        BlockEntity potentialTopHatch = master.getLevel().getBlockEntity(pos);
        if (potentialTopHatch instanceof BlastFurnaceHatchBlockEntity hatch) {
            this.topHatch = hatch;
            hatch.setTopHatch();
        } else {
            this.topHatch = null;
            setTopHatch(null);
        }
    }

    void setSize(int size) {
        this.size = size;
    }

    void setReinforced(boolean reinforced) {
        this.reinforced = reinforced;
    }

    @Nullable
    public BlockPos getTuyere() {
        return this.tuyerePos;
    }

    @Nullable
    public BlastFurnaceHatchBlockEntity getTuyereBlockEntity() {
        return this.tuyere;
    }

    @Nullable
    public BlockPos getTopHatch() {
        return this.topHatchPos;
    }

    @Nullable
    public BlastFurnaceHatchBlockEntity getTopHatchBlockEntity() {
        return this.topHatch;
    }

    public int getSize() {
        return this.size;
    }

    public boolean isReinforced() {
        return this.reinforced;
    }

    public void evaluate() {
        setTuyere(null);
        setTopHatch(null);
        setSize(0);
        setReinforced(false);
        var level = master.getLevel();
        if (level == null)
            return;
        BlockPos middlePos = master.getBlockPos().relative(master.getBlockState().getValue(FACING).getOpposite());
        if (!wallType(middlePos).valid() || level.getBlockState(middlePos).is(TFMGBlocks.BLAST_FURNACE_HATCH.get()))
            return;

        // Only commit the hatch and reinforcement state of a complete, contiguous layer.
        BlockPos inlet = null;
        boolean allReinforced = true;
        layers:
        for (int y = 0; y < TFMGConfigs.common().machines.blastFurnaceMaxHeight.get(); y++) {
            if (y > 0 && !level.getBlockState(middlePos.above(y)).isAir())
                break;
            BlockPos layerInlet = null;
            boolean reinforcedLayer = true;
            for (int x = -1; x <= 1; x++) {
                for (int z = -1; z <= 1; z++) {
                    if (x == 0 && z == 0)
                        continue;
                    BlockPos pos = middlePos.offset(x, y, z);
                    if (pos.equals(master.getBlockPos()))
                        continue;
                    boolean corner = x != 0 && z != 0;
                    BlockType type = corner ? supportType(pos) : wallType(pos);
                    if (!type.valid())
                        break layers;
                    if (!corner && level.getBlockState(pos).is(TFMGBlocks.BLAST_FURNACE_HATCH.get())) {
                        if (inlet != null || layerInlet != null)
                            break layers;
                        layerInlet = pos;
                    }
                    reinforcedLayer &= type.reinforced();
                }
            }
            if (layerInlet != null)
                inlet = layerInlet;
            allReinforced &= reinforcedLayer;
            setSize(y + 1);
        }

        if (getSize() == 0)
            return;
        setReinforced(allReinforced);
        setTuyere(inlet);
        BlockPos top = middlePos.above(getSize());
        if (level.getBlockEntity(top) instanceof BlastFurnaceHatchBlockEntity)
            setTopHatch(top);
    }

    public BlockType wallType(BlockPos pos) {
        if (master.getLevel() == null) return BlockType.INVALID;
        return BlockType.forWall(master.getLevel().getBlockState(pos));
    }

    public BlockType supportType(BlockPos pos) {
        if (master.getLevel() == null) return BlockType.INVALID;
        BlockState state = master.getLevel().getBlockState(pos);
        return BlockType.forSupport(state);
    }

    protected void read(CompoundTag beData, String key, HolderLookup.Provider registries, boolean clientPacket) {
        CompoundTag compound = beData.getCompound(key);
        setTuyere(NbtUtils.readBlockPos(compound, "Tuyere").orElse(null));
        setTopHatch(NbtUtils.readBlockPos(compound, "TopHatch").orElse(null));
        setReinforced(compound.getBoolean("Reinforced"));
        setSize(compound.getInt("Size"));
    }

    public CompoundTag write(HolderLookup.Provider registries, boolean clientPacket) {
        CompoundTag compound = new CompoundTag();
        if (getTuyere() != null) {
            compound.put("Tuyere", NbtUtils.writeBlockPos(getTuyere()));
        }
        if (getTopHatch() != null) {
            compound.put("TopHatch", NbtUtils.writeBlockPos(getTopHatch()));
        }
        compound.putBoolean("Reinforced", isReinforced());
        compound.putInt("Size", getSize());
        return compound;
    }

    public enum BlockType {
        INVALID,
        VALID,
        REINFORCED;

        public boolean valid() {
            return this != INVALID;
        }

        public boolean reinforced() {
            return this == REINFORCED;
        }

        public static BlockType forWall(BlockState state) {
            if (state.is(TFMGTags.Blocks.REINFORCED_BLAST_FURNACE_WALL.tag))
                return REINFORCED;
            if (state.is(TFMGTags.Blocks.BLAST_FURNACE_WALL.tag))
                return VALID;
            return INVALID;
        }

        public static BlockType forSupport(BlockState state) {
            if (state.is(TFMGTags.Blocks.REINFORCED_BLAST_FURNACE_SUPPORT.tag))
                return REINFORCED;
            if (state.is(TFMGTags.Blocks.BLAST_FURNACE_SUPPORT.tag))
                return VALID;
            return INVALID;
        }
    }
}
