    /*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.content.machinery.oil_processing.distillation_tower.controller;

import com.drmangotea.tfmg.base.TFMGUtils;
import com.drmangotea.tfmg.base.lang.TFMGTexts;
import com.drmangotea.tfmg.content.decoration.tanks.steel.SteelTankBlock;
import com.drmangotea.tfmg.content.decoration.tanks.steel.SteelTankBlockEntity;
import com.drmangotea.tfmg.content.machinery.oil_processing.distillation_tower.output.DistillationOutputBlockEntity;
import com.drmangotea.tfmg.mixin.accessor.FluidTankBlockEntityAccessor;
import com.drmangotea.tfmg.recipes.DistillationRecipe;
import com.drmangotea.tfmg.recipes.input.DistillationRecipeInput;
import com.drmangotea.tfmg.registry.TFMGBlockEntities;
import com.drmangotea.tfmg.registry.TFMGRecipeTypes;
import com.drmangotea.tfmg.registry.TFMGTags;
import com.simibubi.create.api.equipment.goggles.IHaveGoggleInformation;
import com.simibubi.create.foundation.blockEntity.SmartBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.BlockEntityBehaviour;
import com.simibubi.create.foundation.fluid.SmartFluidTank;
import net.createmod.catnip.animation.LerpedFloat;
import net.createmod.catnip.platform.CatnipServices;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

import static com.drmangotea.tfmg.content.machinery.oil_processing.distillation_tower.controller.DistillationControllerBlock.getFacing;

public class DistillationControllerBlockEntity extends SmartBlockEntity implements IHaveGoggleInformation {

    LerpedFloat angle = LerpedFloat.angular();

    protected IFluidHandler fluidCapability;
    public final SmartFluidTank tank;

    protected boolean updateCapability;

    private final RecipeManager.CachedCheck<DistillationRecipeInput, DistillationRecipe> quickCheck;
    protected int recipeDuration;
    int timer = 0;
    public DistillationRecipe currentRecipe;

    public boolean refreshOutputs;
    public List<BlockPos> outputs = new ArrayList<>();

    public DistillationControllerBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
        this.tank = new SmartFluidTank(8000, this::onFluidStackChanged);
        this.fluidCapability = tank;
        this.quickCheck = RecipeManager.createCheck(TFMGRecipeTypes.DISTILLATION.getType());
        refreshOutputs = true;
        updateCapability = false;
        refreshCapability();
    }

    public static void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                TFMGBlockEntities.DISTILLATION_CONTROLLER.get(),
                (be, context) -> be.fluidCapability
        );
    }

    @Override
    public void remove() {
        super.remove();
        if (level == null || !(getBlockState().getBlock() instanceof DistillationControllerBlock))
            return;
        SteelTankBlock.updateTowerState(level, getBlockPos().relative(getFacing(getBlockState()).getOpposite()),false,false);
    }

    @Override
    public void addBehaviours(List<BlockEntityBehaviour> behaviours) {
    }

    @Override
    public void invalidate() {
        super.invalidate();
        invalidateCapabilities();
    }

    public void refreshCapability() {
        fluidCapability = tank;
        invalidateCapabilities();
    }

    public void manageDialRendering(){
        if (level != null && level.isClientSide) {
            angle.chase(180 * ((float) tank.getFluidAmount() / tank.getCapacity()), 0.2f, LerpedFloat.Chaser.EXP);
            angle.tickChaser();
        }
    }
	
	@Override
	public void onLoad() {
		super.onLoad();
		if (level == null || !(getBlockState().getBlock() instanceof DistillationControllerBlock))
			return;
		SteelTankBlock.updateTowerState(level, getBlockPos().relative(getFacing(getBlockState()).getOpposite()),true,false);
		if (level instanceof ServerLevel serverLevel)
			CatnipServices.NETWORK.sendToClientsTrackingChunk(serverLevel, new ChunkPos(getBlockPos()),new DistillationTowerPacket(getBlockPos(),getBlockPos().relative(getFacing(getBlockState()).getOpposite()),true));
	}

    public @Nullable DistillationRecipe findRecipe() {
        if (level == null)
            return null;
        RecipeHolder<DistillationRecipe> recipeholder;
        if (!tank.isEmpty()) {
            recipeholder = quickCheck.getRecipeFor(new DistillationRecipeInput(tank.getFluidInTank(0), outputs.size()), level).orElse(null);
        } else {
            return null;
        }
        if(recipeholder == null) {
            return null;
        }
        recipeDuration = recipeholder.value().getProcessingDuration();
        return recipeholder.value();
    }

    private void resetRecipe() {
        currentRecipe = null;
        timer = 0;
        recipeDuration = -1;
        setChanged();
        sendData();
    }

    public void manageRecipe(SteelTankBlockEntity controllerBe) {
        if (level == null || currentRecipe == null || level.isClientSide && !isVirtual())
            return;
        if (!currentRecipe.matches(tank, outputs.size())) {
            resetRecipe();
            return;
        }
        if (controllerBe == null || controllerBe.isRemoved() || !controllerBe.isController()
                || !controllerBe.isDistillationTower || controllerBe.activeHeat <= 0
                || controllerBe.getHeight() < outputs.size() * 2
                || (outputs.size() > 3 && ((FluidTankBlockEntityAccessor) controllerBe).tfmg$getWidth() < 2))
            return;

        if (timer < currentRecipe.getProcessingDuration()) {
            timer += controllerBe.activeHeat;
            setChanged();
            sendData();
            return;
        }

        // A pipe or outlet may have been removed since the last lazy tick.
        refreshOutputs();
        if (currentRecipe == null)
            return;
        var results = currentRecipe.getFluidResults();
        List<DistillationOutputBlockEntity> destinations = new ArrayList<>(outputs.size());
        for (int i = 0; i < outputs.size(); i++) {
            DistillationOutputBlockEntity output = getOutput(outputs.get(i));
            FluidStack result = results.get(i);
            if (output == null || output.isRemoved() || result.isEmpty())
                return;
            // The void option allows overflow, not mixing different products.
            if (!output.tank.isEmpty() && !FluidStack.isSameFluidSameComponents(output.tank.getFluid(), result))
                return;
            if (output.mode.get() == DistillationOutputBlockEntity.DistillationOutputMode.KEEP_FLUID
                    && output.tank.forceFill(result, IFluidHandler.FluidAction.SIMULATE) != result.getAmount())
                return;
            destinations.add(output);
        }

        // Check the whole batch before writing even the first fraction.
        int toDrain = currentRecipe.getInputFluid().amount();
        if (tank.drain(toDrain, IFluidHandler.FluidAction.SIMULATE).getAmount() != toDrain)
            return;
        for (int i = 0; i < destinations.size(); i++)
            destinations.get(i).tank.forceFill(results.get(i).copy(), IFluidHandler.FluidAction.EXECUTE);
        tank.drain(toDrain, IFluidHandler.FluidAction.EXECUTE);
        resetRecipe();
    }

    @Nullable
    private SteelTankBlockEntity getTankController() {
        if (level == null || !(getBlockState().getBlock() instanceof DistillationControllerBlock))
            return null;
        BlockPos behind = getBlockPos().relative(getFacing(getBlockState()).getOpposite());
        if (!level.isLoaded(behind) || !(level.getBlockEntity(behind) instanceof SteelTankBlockEntity part) || part.isRemoved())
            return null;
        SteelTankBlockEntity controller = part.getControllerBE();
        return controller != null && !controller.isRemoved() && controller.isController() ? controller : null;
    }

    @Override
    public void tick() {
        super.tick();
        if (level == null || isRemoved()) return;

        if (updateCapability) {
            updateCapability = false;
            refreshCapability();
        }

        if (!level.isClientSide || isVirtual()) {
            if (refreshOutputs) {
                refreshOutputs();
                refreshOutputs = false;
            }
            if (currentRecipe != null)
                manageRecipe(getTankController());
        }
        manageDialRendering();
    }

    @Override
    public void lazyTick() {
        super.lazyTick();
        if (level == null || isRemoved() || level.isClientSide && !isVirtual())
            return;
        refreshOutputs();
        refreshOutputs = false;
        if (currentRecipe == null)
            currentRecipe = findRecipe();
    }

    protected void onFluidStackChanged(FluidStack newFluidStack) {
        if (!hasLevel())
            return;

        if (level != null && !level.isClientSide) {
            setChanged();
            sendData();
        }
    }

    @Override
    public boolean addToGoggleTooltip(List<Component> tooltip, boolean isPlayerSneaking) {
        if (level == null)
            return false;
        SteelTankBlockEntity controllerBe = getTankController();
        if (controllerBe != null) {
            TFMGTexts.header("distillation_tower").style(ChatFormatting.GRAY).forGoggles(tooltip, 1);
            TFMGTexts.progress(timer, recipeDuration).forGoggles(tooltip, 1);
            TFMGTexts.Distillation.level(controllerBe.activeHeat).forGoggles(tooltip, 1);
            TFMGTexts.Distillation.outputs(outputs.size()).forGoggles(tooltip, 1);
        } else
            TFMGTexts.Distillation.tankNotFound().forGoggles(tooltip, 1);

        TFMGUtils.createFluidTooltip(tooltip, fluidCapability);

        return true;
    }

    public DistillationOutputBlockEntity getOutput(BlockPos pos) {
        if (level == null) return null;
        if (level.getBlockEntity(pos) instanceof DistillationOutputBlockEntity be) {
            return be;
        } else {
            refreshOutputs = true;
        }
        return null;
    }

    public void refreshOutputs() {
        ArrayList<BlockPos> outputs = new ArrayList<>();
        if (level == null) return;
        BlockPos checkedPos = this.getBlockPos().above();
        for (int i = 0; i < 11; i++) {
            if ((i % 2) == 0) {
                if (level.getBlockEntity(checkedPos) instanceof DistillationOutputBlockEntity) {
                    outputs.add(checkedPos);
                } else break;
            } else {
                if (!(level.getBlockState(checkedPos).is(TFMGTags.Blocks.INDUSTRIAL_PIPE.tag)))
                    break;
            }
            checkedPos = checkedPos.above();
        }
        if (!this.outputs.equals(outputs)) {
            this.outputs = outputs;
            resetRecipe();
        }
    }

    @Override
    protected void read(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.read(compound,registries , clientPacket);
        tank.readFromNBT(registries,compound.getCompound("TankContent"));
        outputs = new ArrayList<>();
        for (int i = 0; i < compound.getInt("OutputCount"); i++) {
            NbtUtils.readBlockPos(compound, "Output" + i).ifPresent(output -> outputs.add(output));
        }
        timer = compound.getInt("Timer");
        recipeDuration = compound.getInt("RecipeDuration");
        updateCapability = true;
    }

    @Override
    public void write(CompoundTag compound, HolderLookup.Provider registries, boolean clientPacket) {
        super.write(compound, registries, clientPacket);
        compound.put("TankContent", tank.writeToNBT(registries,new CompoundTag()));
        compound.putInt("OutputCount", outputs.size());
        for (int i = 0; i < outputs.size(); i++) {
            BlockPos output = outputs.get(i);
            compound.put("Output" + i, NbtUtils.writeBlockPos(output));
        }
        compound.putInt("Timer", timer);
        compound.putInt("RecipeDuration", recipeDuration);
    }
}
