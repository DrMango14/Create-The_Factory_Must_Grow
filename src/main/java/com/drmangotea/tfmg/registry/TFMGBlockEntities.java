/*
 * Copyright (c) 2026 DrMangoTea
 *
 * Code is licensed under the MIT NON-AI License. Assets under src/main/resources/assets/ are All Rights Reserved.
 * Full license: https://metallurgists.dev/about-us/licence
 */

package com.drmangotea.tfmg.registry;

import com.drmangotea.tfmg.base.HalfShaftRenderer;
import com.drmangotea.tfmg.content.decoration.doors.TFMGSlidingDoorRenderer;
import com.drmangotea.tfmg.content.decoration.kinetics.cogs.TFMGCogwheelRenderer;
import com.drmangotea.tfmg.content.decoration.kinetics.cogs.TFMGCogwheelVisual;
import com.drmangotea.tfmg.content.decoration.kinetics.cogs.TFMGEncasedCogRenderer;
import com.drmangotea.tfmg.content.decoration.kinetics.cogs.TFMGEncasedCogVisual;
import com.drmangotea.tfmg.content.decoration.kinetics.flywheels.TFMGFlywheelRenderer;
import com.drmangotea.tfmg.content.decoration.kinetics.flywheels.TFMGFlywheelVisual;
import com.drmangotea.tfmg.content.decoration.pipes.TFMGPipeBlockEntity;
import com.drmangotea.tfmg.content.decoration.pipes.TFMGPipes;
import com.drmangotea.tfmg.content.decoration.pipes.rendering.TFMGMechanicalPumpRenderer;
import com.drmangotea.tfmg.content.decoration.pipes.rendering.TFMGMechanicalPumpVisual;
import com.drmangotea.tfmg.content.decoration.tanks.TFMGFluidTankBlockEntity;
import com.drmangotea.tfmg.content.decoration.tanks.TFMGFluidTankRenderer;
import com.drmangotea.tfmg.content.decoration.tanks.steel.SteelFluidTankRenderer;
import com.drmangotea.tfmg.content.decoration.tanks.steel.SteelTankBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.cables.DiagonalCableBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.devices.electric_motor.ElectricMotorBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.devices.electric_pump.ElectricPumpBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.devices.generators.creative_generator.CreativeGeneratorBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.devices.generators.large_generator.RotorBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.devices.generators.large_generator.RotorRenderer;
import com.drmangotea.tfmg.content.electricity.content.devices.generators.large_generator.RotorVisual;
import com.drmangotea.tfmg.content.electricity.content.devices.generators.large_generator.StatorBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.devices.generators.three_phase_generator.ThreePhaseGeneratorBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.devices.polarizer.PolarizerBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.devices.polarizer.PolarizerRenderer;
import com.drmangotea.tfmg.content.electricity.content.devices.resistor.DebugResistorBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.devices.segmented_display.SegmentedDisplayBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.devices.segmented_display.SegmentedDisplayRenderer;
import com.drmangotea.tfmg.content.electricity.content.devices.voltage_observer.VoltageObserverBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.lights.ElectricLightBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.lights.LightBulbRenderer;
import com.drmangotea.tfmg.content.electricity.content.lights.neon_tube.NeonTubeBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.lights.neon_tube.NeonTubeRenderer;
import com.drmangotea.tfmg.content.electricity.content.lights.variants.AluminumLampRenderer;
import com.drmangotea.tfmg.content.electricity.content.lights.variants.CircularLightRenderer;
import com.drmangotea.tfmg.content.electricity.content.lights.variants.ModernLightRenderer;
import com.drmangotea.tfmg.content.electricity.content.measuring_instruments.VoltMeterBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.measuring_instruments.VoltMeterRenderer;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.adapters.ElectricAdapterBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.cables.CableBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.cables.cable_hubs.CableHubBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.cables.copycat_cable.CopycatCableBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.energy_storage.accumulator_control_unit.AccumulatorControlUnitBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.energy_storage.accumulator_rack.AccumulatorRackBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.switches.electric_switch.ElectricSwitchBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.switches.large_switch.LargeSwitchBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.switches.large_switch.LargeSwitchRenderer;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.transformers.large.LargeCoilBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.transformers.large.LargeTransformerBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.transformers.small.TransformerBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.transformers.small.TransformerRenderer;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.wires.RealConnectorBlockEntity;
import com.drmangotea.tfmg.content.electricity.content.power_transmission.switches.large_switch.LargeSwitchVisual;
import com.drmangotea.tfmg.content.engines.engine_gearbox.EngineGearboxBlockEntity;
import com.drmangotea.tfmg.content.engines.types.large_engine.LargeEngineBlockEntity;
import com.drmangotea.tfmg.content.engines.types.large_engine.LargeEngineRenderer;
import com.drmangotea.tfmg.content.engines.types.radial_engine.RadialEngineBlockEntity;
import com.drmangotea.tfmg.content.engines.types.regular_engine.RegularEngineBlockEntity;
import com.drmangotea.tfmg.content.engines.types.regular_engine.RegularEngineRenderer;
import com.drmangotea.tfmg.content.engines.types.regular_engine.RegularEngineVisual;
import com.drmangotea.tfmg.content.engines.types.turbine_engine.TurbineEngineBlockEntity;
import com.drmangotea.tfmg.content.machinery.metallurgy.blast_furnace.BlastFurnaceHatchBlockEntity;
import com.drmangotea.tfmg.content.machinery.metallurgy.blast_furnace.BlastFurnaceOutputBlockEntity;
import com.drmangotea.tfmg.content.machinery.metallurgy.blast_furnace.BlastFurnaceRenderer;
import com.drmangotea.tfmg.content.machinery.metallurgy.blast_stove.BlastStoveBlockEntity;
import com.drmangotea.tfmg.content.machinery.metallurgy.casting_basin.CastingBasinBlockEntity;
import com.drmangotea.tfmg.content.machinery.metallurgy.casting_basin.CastingBasinRenderer;
import com.drmangotea.tfmg.content.machinery.metallurgy.coke_oven.CokeOvenBlockEntity;
import com.drmangotea.tfmg.content.machinery.metallurgy.coke_oven.CokeOvenRenderer;
import com.drmangotea.tfmg.content.machinery.misc.air_intake.AirIntakeBlockEntity;
import com.drmangotea.tfmg.content.machinery.misc.air_intake.AirIntakeRenderer;
import com.drmangotea.tfmg.content.machinery.misc.concrete_hose.ConcreteHoseBlockEntity;
import com.drmangotea.tfmg.content.machinery.misc.concrete_hose.ConcreteHoseRenderer;
import com.drmangotea.tfmg.content.machinery.misc.concrete_hose.ConcreteHoseVisual;
import com.drmangotea.tfmg.content.machinery.misc.exhaust.ExhaustBlockEntity;
import com.drmangotea.tfmg.content.machinery.misc.firebox.FireboxBlockEntity;
import com.drmangotea.tfmg.content.machinery.misc.flarestack.FlarestackBlockEntity;
import com.drmangotea.tfmg.content.machinery.misc.gas_lamp.GasLampBlockEntity;
import com.drmangotea.tfmg.content.machinery.misc.machine_input.MachineInputBlockEntity;
import com.drmangotea.tfmg.content.machinery.misc.smokestack.SmokestackBlockEntity;
import com.drmangotea.tfmg.content.machinery.misc.winding_machine.WindingMachineBlockEntity;
import com.drmangotea.tfmg.content.machinery.misc.winding_machine.WindingMachineRenderer;
import com.drmangotea.tfmg.content.machinery.misc.winding_machine.WindingMachineVisual;
import com.drmangotea.tfmg.content.machinery.oil_processing.distillation_tower.controller.DistillationControllerBlockEntity;
import com.drmangotea.tfmg.content.machinery.oil_processing.distillation_tower.controller.DistillationControllerRenderer;
import com.drmangotea.tfmg.content.machinery.oil_processing.distillation_tower.output.DistillationOutputBlockEntity;
import com.drmangotea.tfmg.content.machinery.oil_processing.pumpjack.base.PumpjackBaseBlockEntity;
import com.drmangotea.tfmg.content.machinery.oil_processing.pumpjack.crank.PumpjackCrankBlockEntity;
import com.drmangotea.tfmg.content.machinery.oil_processing.pumpjack.crank.PumpjackCrankRenderer;
import com.drmangotea.tfmg.content.machinery.oil_processing.pumpjack.hammer.PumpjackBlockEntity;
import com.drmangotea.tfmg.content.machinery.oil_processing.pumpjack.hammer.PumpjackRenderer;
import com.drmangotea.tfmg.content.machinery.oil_processing.surface_scanner.SurfaceScannerBlockEntity;
import com.drmangotea.tfmg.content.machinery.oil_processing.surface_scanner.SurfaceScannerRenderer;
import com.drmangotea.tfmg.content.machinery.vat.base.VatBlockEntity;
import com.drmangotea.tfmg.content.machinery.vat.base.VatRenderer;
import com.drmangotea.tfmg.content.machinery.vat.compressor.CompressorBlockEntity;
import com.drmangotea.tfmg.content.machinery.vat.compressor.CompressorRenderer;
import com.drmangotea.tfmg.content.machinery.vat.compressor.CompressorVisual;
import com.drmangotea.tfmg.content.machinery.vat.electrode_holder.ElectrodeHolderBlockEntity;
import com.drmangotea.tfmg.content.machinery.vat.electrode_holder.ElectrodeHolderRenderer;
import com.drmangotea.tfmg.content.machinery.vat.freezer.FreezerBlockEntity;
import com.drmangotea.tfmg.content.machinery.vat.industrial_mixer.IndustrialMixerBlockEntity;
import com.drmangotea.tfmg.content.machinery.vat.industrial_mixer.IndustrialMixerRenderer;
import com.drmangotea.tfmg.content.machinery.vat.industrial_mixer.IndustrialMixerVisual;
import com.drmangotea.tfmg.content.world.resevoir.OilDepositBlockEntity;
import com.simibubi.create.AllPartialModels;
import com.simibubi.create.content.decoration.slidingDoor.SlidingDoorBlockEntity;
import com.simibubi.create.content.fluids.pipes.FluidPipeBlockEntity;
import com.simibubi.create.content.fluids.pipes.SmartFluidPipeBlockEntity;
import com.simibubi.create.content.fluids.pipes.StraightPipeBlockEntity;
import com.simibubi.create.content.fluids.pipes.TransparentStraightPipeRenderer;
import com.simibubi.create.content.fluids.pipes.valve.FluidValveBlockEntity;
import com.simibubi.create.content.fluids.pipes.valve.FluidValveRenderer;
import com.simibubi.create.content.fluids.pipes.valve.FluidValveVisual;
import com.simibubi.create.content.fluids.pump.PumpBlockEntity;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.simibubi.create.content.kinetics.base.OrientedRotatingVisual;
import com.simibubi.create.content.kinetics.base.ShaftRenderer;
import com.simibubi.create.content.kinetics.base.SingleAxisRotatingVisual;
import com.simibubi.create.content.kinetics.flywheel.FlywheelBlockEntity;
import com.simibubi.create.content.kinetics.gearbox.GearboxBlockEntity;
import com.simibubi.create.content.kinetics.gearbox.GearboxRenderer;
import com.simibubi.create.content.kinetics.gearbox.GearboxVisual;
import com.simibubi.create.content.kinetics.simpleRelays.BracketedKineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.SimpleKineticBlockEntity;
import com.simibubi.create.content.kinetics.simpleRelays.encased.EncasedCogRenderer;
import com.simibubi.create.content.kinetics.simpleRelays.encased.EncasedCogVisual;
import com.simibubi.create.foundation.blockEntity.renderer.SmartBlockEntityRenderer;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

import static com.drmangotea.tfmg.TFMG.REGISTRATE;

public class TFMGBlockEntities {

    public static final BlockEntityEntry<AccumulatorControlUnitBlockEntity> ACCUMULATOR_CONTROL_UNIT = REGISTRATE
            .blockEntity("accumulator_control_unit", AccumulatorControlUnitBlockEntity::new)
            .validBlocks(TFMGBlocks.ACCUMULATOR_CONTROL_UNIT)
            .register();

    public static final BlockEntityEntry<AccumulatorRackBlockEntity> ACCUMULATOR_RACK = REGISTRATE
            .blockEntity("accumulator_rack", AccumulatorRackBlockEntity::new)
            .validBlocks(TFMGBlocks.ACCUMULATOR_RACK)
            .register();

    public static final BlockEntityEntry<PolarizerBlockEntity> POLARIZER = REGISTRATE
            .blockEntity("polarizer", PolarizerBlockEntity::new)
            .validBlocks(TFMGBlocks.POLARIZER)
            .renderer(() -> PolarizerRenderer::new)
            .register();

    public static final BlockEntityEntry<TransformerBlockEntity> TRANSFORMER = REGISTRATE
            .blockEntity("transformer", TransformerBlockEntity::new)
            .validBlocks(TFMGBlocks.TRANSFORMER)
            .renderer(() -> TransformerRenderer::new)
            .register();

    public static final BlockEntityEntry<VoltMeterBlockEntity> VOLTMETER = REGISTRATE
            .blockEntity("voltmeter", VoltMeterBlockEntity::new)
            .validBlocks(TFMGBlocks.VOLTMETER, TFMGBlocks.AMMETER)
            .renderer(() -> VoltMeterRenderer::new)
            .register();

    public static final BlockEntityEntry<CableBlockEntity> CABLE = REGISTRATE
            .blockEntity("cable", CableBlockEntity::new)
            .validBlocks(TFMGBlocks.CABLE)
            .register();

    public static final BlockEntityEntry<CableHubBlockEntity> DEBUG_CABLE_HUB = REGISTRATE
            .blockEntity("debug_cable_hub",CableHubBlockEntity::new)
            .validBlocks(
                    TFMGBlocks.BRASS_CABLE_HUB,
                    TFMGBlocks.COPPER_CABLE_HUB,
                    TFMGBlocks.STEEL_CABLE_HUB,
                    TFMGBlocks.ALUMINUM_CABLE_HUB,
                    TFMGBlocks.HEAVY_CABLE_HUB,
                    TFMGBlocks.STEEL_CASING_CABLE_HUB)
            .register();

    public static final BlockEntityEntry<ElectricAdapterBlockEntity> CABLE_ADAPTER = REGISTRATE
            .blockEntity("cable_adapter", ElectricAdapterBlockEntity::new)
            .validBlocks(TFMGBlocks.TWO_SLOT_ADAPTER, TFMGBlocks.FOUR_SLOT_ADAPTER)
            .register();

    public static final BlockEntityEntry<DebugResistorBlockEntity> DEBUG_RESISTOR = REGISTRATE
            .blockEntity("debug_resistor", DebugResistorBlockEntity::new)
            .validBlocks(TFMGBlocks.RESISTOR)
            .register();

    public static final BlockEntityEntry<ElectricLightBlockEntity> ELECTRIC_LIGHT = REGISTRATE
            .blockEntity("electric_light", ElectricLightBlockEntity::new)
            .validBlocks(TFMGBlocks.LIGHT_BULB)
            .renderer(() -> LightBulbRenderer::new)
            .register();
    public static final BlockEntityEntry<ElectricLightBlockEntity> CIRCULAR_LIGHT = REGISTRATE
            .blockEntity("circular_light", ElectricLightBlockEntity::new)
            .validBlocks(TFMGBlocks.CIRCULAR_LIGHT)
            .renderer(() -> CircularLightRenderer::new)
            .register();
    public static final BlockEntityEntry<ElectricLightBlockEntity> MODERN_LIGHT = REGISTRATE
            .blockEntity("modern_light", ElectricLightBlockEntity::new)
            .validBlocks(TFMGBlocks.MODERN_LIGHT)
            .renderer(() -> ModernLightRenderer::new)
            .register();
    public static final BlockEntityEntry<ElectricLightBlockEntity> ALUMINUM_LAMP = REGISTRATE
            .blockEntity("aluminum_lamp", ElectricLightBlockEntity::new)
            .validBlocks(TFMGBlocks.ALUMINUM_LAMP)
            .renderer(() -> AluminumLampRenderer::new)
            .register();

    public static final BlockEntityEntry<RealConnectorBlockEntity> DEBUG_CONNECTOR = REGISTRATE
            .blockEntity("debug_connector", RealConnectorBlockEntity::new)
            .validBlocks(TFMGBlocks.CABLE_CONNECTOR, TFMGBlocks.GLASS_CABLE_CONNECTOR)
            .register();

    public static final BlockEntityEntry<ThreePhaseGeneratorBlockEntity> THREE_PHASE_GENERATOR = REGISTRATE
            .blockEntity("three_phase_generator", ThreePhaseGeneratorBlockEntity::new)
            .visual(() -> OrientedRotatingVisual.of(AllPartialModels.SHAFT_HALF))
            .validBlocks(TFMGBlocks.THREE_PHASE_GENERATOR)
            .renderer(() -> HalfShaftRenderer::new)
            .register();

    public static final BlockEntityEntry<ElectricMotorBlockEntity> ELECTRIC_MOTOR = REGISTRATE
            .blockEntity("electric_motor", ElectricMotorBlockEntity::new)
            .visual(() -> OrientedRotatingVisual.of(AllPartialModels.SHAFT_HALF))
            .validBlocks(TFMGBlocks.ELECTRIC_MOTOR, TFMGBlocks.HEAVY_ELECTRIC_MOTOR)
            .renderer(() -> HalfShaftRenderer::new)
            .register();


    public static final BlockEntityEntry<DistillationOutputBlockEntity> DISTILLATION_OUTPUT = REGISTRATE
            .blockEntity("distillation_tower_output", DistillationOutputBlockEntity::new)
            .validBlocks(TFMGBlocks.STEEL_DISTILLATION_OUTPUT)
            .register();
    public static final BlockEntityEntry<ElectricPumpBlockEntity> ELECTRIC_PUMP = REGISTRATE
            .blockEntity("electric_pump", ElectricPumpBlockEntity::new)
            .validBlocks(TFMGBlocks.ELECTRIC_PUMP)
            .register();
    public static final BlockEntityEntry<ElectricSwitchBlockEntity> ELECTRIC_SWITCH = REGISTRATE
            .blockEntity("electrical_switch", ElectricSwitchBlockEntity::new)
            .validBlocks(TFMGBlocks.ELECTRICAL_SWITCH)
            .register();
    public static final BlockEntityEntry<LargeSwitchBlockEntity> LARGE_SWITCH = REGISTRATE
            .blockEntity("large_switch", LargeSwitchBlockEntity::new)
            .visual(() -> LargeSwitchVisual::new)
            .validBlocks(TFMGBlocks.LARGE_SWITCH)
            .renderer(() -> LargeSwitchRenderer::new)
            .register();
    public static final BlockEntityEntry<LargeTransformerBlockEntity> LARGE_TRANSFORMER = REGISTRATE
            .blockEntity("large_transformer", LargeTransformerBlockEntity::new)
            .validBlocks(TFMGBlocks.LARGE_TRANSFORMER)
            .register();

    public static final BlockEntityEntry<CopycatCableBlockEntity> COPYCAT_CABLE =
            REGISTRATE.blockEntity("copycat_cable", CopycatCableBlockEntity::new)
                    .validBlocks(TFMGBlocks.COPYCAT_CABLE_BLOCK)
                    .register();
    public static final BlockEntityEntry<StatorBlockEntity> STATOR = REGISTRATE
            .blockEntity("stator", StatorBlockEntity::new)
            .validBlocks(TFMGBlocks.STATOR)
            .register();

    public static final BlockEntityEntry<NeonTubeBlockEntity> NEON_TUBE = REGISTRATE
            .blockEntity("neon_tube", NeonTubeBlockEntity::new)
            .validBlocks(TFMGBlocks.NEON_TUBE)
            .renderer(() -> NeonTubeRenderer::new)
            .register();

    public static final BlockEntityEntry<DiagonalCableBlockEntity> DIAGONAL_CABLE_BLOCK = REGISTRATE
            .blockEntity("diagonal_cable_block", DiagonalCableBlockEntity::new)
            .validBlocks(TFMGBlocks.DIAGONAL_CABLE_BLOCK)
            .register();

    public static final BlockEntityEntry<RotorBlockEntity> ROTOR = REGISTRATE
            .blockEntity("rotor", RotorBlockEntity::new)
            .visual(() -> RotorVisual::new)
            .validBlocks(TFMGBlocks.ROTOR)
            .renderer(() -> RotorRenderer::new)
            .register();
    public static final BlockEntityEntry<ConcreteHoseBlockEntity> CONCRETE_HOSE = REGISTRATE
            .blockEntity("concrete_hose", ConcreteHoseBlockEntity::new)
            .visual(() -> ConcreteHoseVisual::new)
            .validBlocks(TFMGBlocks.CONCRETE_HOSE)
            .renderer(() -> ConcreteHoseRenderer::new)
            .register();
    public static final BlockEntityEntry<PumpjackBlockEntity> PUMPJACK_HAMMER = REGISTRATE
            .blockEntity("pumpjack_hammer", PumpjackBlockEntity::new)
            .validBlocks(TFMGBlocks.PUMPJACK_HAMMER)
            .renderer(() -> PumpjackRenderer::new)
            .register();

    public static final BlockEntityEntry<PumpjackCrankBlockEntity> PUMPJACK_CRANK = REGISTRATE
            .blockEntity("pumpjack_crank", PumpjackCrankBlockEntity::new)
            .validBlocks(TFMGBlocks.PUMPJACK_CRANK)
            .renderer(() -> PumpjackCrankRenderer::new)
            .register();

    public static final BlockEntityEntry<PumpjackBaseBlockEntity> PUMPJACK_BASE = REGISTRATE
            .blockEntity("pumpjack_base", PumpjackBaseBlockEntity::new)
            .validBlocks(TFMGBlocks.PUMPJACK_BASE)
            .register();

    public static final BlockEntityEntry<CastingBasinBlockEntity> CASTING_BASIN = REGISTRATE
            .blockEntity("casting_basin", CastingBasinBlockEntity::new)
            .validBlocks(TFMGBlocks.CASTING_BASIN)
            .renderer(() -> CastingBasinRenderer::new)
            .register();

    public static final BlockEntityEntry<SurfaceScannerBlockEntity> SURFACE_SCANNER = REGISTRATE
            .blockEntity("surface_scanner", SurfaceScannerBlockEntity::new)
            .validBlocks(TFMGBlocks.SURFACE_SCANNER)
            .renderer(() -> SurfaceScannerRenderer::new)
            .register();
    public static final BlockEntityEntry<FireboxBlockEntity> FIREBOX = REGISTRATE
            .blockEntity("firebox", FireboxBlockEntity::new)
            .validBlocks(TFMGBlocks.FIREBOX)
            .register();
    public static final BlockEntityEntry<VoltageObserverBlockEntity> VOLTAGE_OBSERVER = REGISTRATE
            .blockEntity("voltage_observer", VoltageObserverBlockEntity::new)
            .validBlocks(TFMGBlocks.VOLTAGE_OBSERVER)
            .register();
    public static final BlockEntityEntry<DistillationControllerBlockEntity> DISTILLATION_CONTROLLER = REGISTRATE
            .blockEntity("distillation_tower_controller", DistillationControllerBlockEntity::new)
            .validBlocks(TFMGBlocks.STEEL_DISTILLATION_CONTROLLER)
            .renderer(() -> DistillationControllerRenderer::new)
            .register();
    public static final BlockEntityEntry<MachineInputBlockEntity> MACHINE_INPUT = REGISTRATE
            .blockEntity("machine_input", MachineInputBlockEntity::new)
            .visual(() -> OrientedRotatingVisual.of(AllPartialModels.SHAFT_HALF))
            .validBlocks(TFMGBlocks.MACHINE_INPUT)
            .renderer(() -> HalfShaftRenderer::new)
            .register();


    public static final BlockEntityEntry<LargeCoilBlockEntity> LARGE_COIL = REGISTRATE
            .blockEntity("large_coil", LargeCoilBlockEntity::new)
            .validBlocks(TFMGBlocks.LARGE_COIL)
            .register();


    public static final BlockEntityEntry<RegularEngineBlockEntity> REGULAR_ENGINE = REGISTRATE
            .blockEntity("regular_engine", RegularEngineBlockEntity::new)
            .visual(() -> RegularEngineVisual::new, true)
            .renderer(() -> RegularEngineRenderer::new)
            .validBlocks(TFMGBlocks.REGULAR_ENGINE)
            .register();

    public static final BlockEntityEntry<TurbineEngineBlockEntity> TURBINE_ENGINE = REGISTRATE
            .blockEntity("turbine_engine", TurbineEngineBlockEntity::new)
            .visual(() -> RegularEngineVisual::new, true)
            .renderer(() -> RegularEngineRenderer::new)
            .validBlocks(TFMGBlocks.TURBINE_ENGINE)
            .register();


    public static final BlockEntityEntry<LargeEngineBlockEntity> LARGE_ENGINE = REGISTRATE
            .blockEntity("large_engine", LargeEngineBlockEntity::new)
            .renderer(() -> LargeEngineRenderer::new)
            .validBlocks(TFMGBlocks.LARGE_ENGINE, TFMGBlocks.SIMPLE_LARGE_ENGINE)
            .register();
    //
    public static final BlockEntityEntry<RadialEngineBlockEntity> RADIAL_ENGINE = REGISTRATE
            .blockEntity("radial_engine", RadialEngineBlockEntity::new)
            .visual(() -> RegularEngineVisual::new, true)
            .renderer(() -> RegularEngineRenderer::new)
            .validBlocks(TFMGBlocks.RADIAL_ENGINE)
            .register();

    public static final BlockEntityEntry<GasLampBlockEntity> GAS_LAMP = REGISTRATE
            .blockEntity("gas_lamp", GasLampBlockEntity::new)
            .validBlocks(TFMGBlocks.GAS_LAMP)
            .register();


    public static final BlockEntityEntry<SlidingDoorBlockEntity> TFMG_SLIDING_DOOR =
            REGISTRATE.blockEntity("tfmg_sliding_door", SlidingDoorBlockEntity::new)
                    .renderer(() -> TFMGSlidingDoorRenderer::new)
                    .validBlocks(TFMGBlocks.HEAVY_CASING_DOOR, TFMGBlocks.STEEL_CASING_DOOR, TFMGBlocks.HEAVY_PLATED_DOOR, TFMGBlocks.ALUMINUM_DOOR)
                    .register();
    public static final BlockEntityEntry<EngineGearboxBlockEntity> ENGINE_GEARBOX = REGISTRATE
            .blockEntity("engine_gearbox", EngineGearboxBlockEntity::new)
            .visual(() -> SingleAxisRotatingVisual::shaft)
            .validBlocks(TFMGBlocks.ENGINE_GEARBOX)
            .renderer(() -> ShaftRenderer::new)
            .register();
    //
    //public static final BlockEntityEntry<EngineControllerBlockEntity> ENGINE_CONTROLLER = REGISTRATE
    //        .blockEntity("engine_controller", EngineControllerBlockEntity::new)
    //        .validBlocks(TFMGBlocks.ENGINE_CONTROLLER)
    //        .renderer(() -> EngineControllerRenderer::new)
    //        .register();
    public static final BlockEntityEntry<IndustrialMixerBlockEntity> INDUSTRIAL_MIXER = REGISTRATE
            .blockEntity("industrial_mixer", IndustrialMixerBlockEntity::new)
            .visual(() -> IndustrialMixerVisual::new, true)
            .renderer(() -> IndustrialMixerRenderer::new)
            .validBlocks(TFMGBlocks.INDUSTRIAL_MIXER)
            .register();
    public static final BlockEntityEntry<ElectrodeHolderBlockEntity> ELECTRODE_HOLDER = REGISTRATE
            .blockEntity("electrode_holder", ElectrodeHolderBlockEntity::new)
            .validBlocks(TFMGBlocks.ELECTRODE_HOLDER)
            .renderer(() -> ElectrodeHolderRenderer::new)
            .register();
    public static final BlockEntityEntry<FreezerBlockEntity> FREEZER = REGISTRATE
            .blockEntity("freezer", FreezerBlockEntity::new)
            .validBlocks(TFMGBlocks.FREEZER)
            .register();
    public static final BlockEntityEntry<CompressorBlockEntity> COMPRESSOR = REGISTRATE
            .blockEntity("compressor", CompressorBlockEntity::new)
            .visual(() -> CompressorVisual::new)
            .validBlocks(TFMGBlocks.COMPRESSOR)
            .renderer(() -> CompressorRenderer::new)
            .register();
    public static final BlockEntityEntry<SteelTankBlockEntity> STEEL_FLUID_TANK = REGISTRATE
            .blockEntity("steel_fluid_tank", SteelTankBlockEntity::new)
            .validBlocks(TFMGBlocks.STEEL_FLUID_TANK)
            .renderer(() -> SteelFluidTankRenderer::new)
            .register();

    public static final BlockEntityEntry<TFMGFluidTankBlockEntity> TFMG_FLUID_TANK = REGISTRATE
            .blockEntity("tfmg_fluid_tank", TFMGFluidTankBlockEntity::new)
            .validBlocks(TFMGBlocks.ALUMINUM_FLUID_TANK, TFMGBlocks.CAST_IRON_FLUID_TANK)
            .renderer(() -> TFMGFluidTankRenderer::new)
            .register();


    public static final BlockEntityEntry<VatBlockEntity> CHEMICAL_VAT = REGISTRATE
            .blockEntity("chemical_vat", VatBlockEntity::new)
            .validBlocks(TFMGBlocks.STEEL_CHEMICAL_VAT, TFMGBlocks.FIREPROOF_CHEMICAL_VAT, TFMGBlocks.CAST_IRON_CHEMICAL_VAT)
            .renderer(() -> VatRenderer::new)
            .register();
    public static final BlockEntityEntry<BlastStoveBlockEntity> BLAST_STOVE = REGISTRATE
            .blockEntity("blast_stove", BlastStoveBlockEntity::new)
            .validBlocks(TFMGBlocks.BLAST_STOVE)
            .register();


    public static final BlockEntityEntry<CreativeGeneratorBlockEntity> CREATIVE_GENERATOR = REGISTRATE
            .blockEntity("creative_generator", CreativeGeneratorBlockEntity::new)
            .validBlocks(TFMGBlocks.CREATIVE_GENERATOR)
            .register();


    /*public static final BlockEntityEntry<TrafficLightBlockEntity> TRAFFIC_LIGHT = REGISTRATE
            .blockEntity("traffic_light", TrafficLightBlockEntity::new)
            .validBlocks(TFMGBlocks.TRAFFIC_LIGHT)
            .renderer(() -> TrafficLightRenderer::new)
            .register();*/
	
    public static final BlockEntityEntry<SegmentedDisplayBlockEntity> SEGMENTED_DISPLAY = REGISTRATE
            .blockEntity("segmented_display", SegmentedDisplayBlockEntity::new)
            .validBlocks(TFMGBlocks.SEGMENTED_DISPLAY)
            .renderer(() -> SegmentedDisplayRenderer::new)
            .register();

    public static final BlockEntityEntry<SmokestackBlockEntity> SMOKESTACK = REGISTRATE
            .blockEntity("smokestack", SmokestackBlockEntity::new)
            .validBlocks(TFMGBlocks.BRICK_SMOKESTACK, TFMGBlocks.METAL_SMOKESTACK, TFMGBlocks.CONCRETE_SMOKESTACK)
            .register();

    public static final BlockEntityEntry<ExhaustBlockEntity> EXHAUST = REGISTRATE
            .blockEntity("exhaust", ExhaustBlockEntity::new)
            .validBlocks(TFMGBlocks.EXHAUST)
            .register();

    public static final BlockEntityEntry<FlarestackBlockEntity> FLARESTACK = REGISTRATE
            .blockEntity("flarestack", FlarestackBlockEntity::new)
            .validBlocks(TFMGBlocks.FLARESTACK)
            .register();

    public static final BlockEntityEntry<BracketedKineticBlockEntity> TFMG_COGWHEEL = REGISTRATE
            .blockEntity("tfmg_simple_kinetic", BracketedKineticBlockEntity::new)
            .visual(() -> TFMGCogwheelVisual::create, true)
            .validBlocks(TFMGBlocks.STEEL_COGWHEEL, TFMGBlocks.LARGE_STEEL_COGWHEEL, TFMGBlocks.ALUMINUM_COGWHEEL, TFMGBlocks.LARGE_ALUMINUM_COGWHEEL)
            .renderer(() -> TFMGCogwheelRenderer::new)
            .register();

    public static final BlockEntityEntry<SimpleKineticBlockEntity> ENCASED_STEEL_COGWHEEL = REGISTRATE
            .blockEntity("tfmg_encased_steel_cogwheel", SimpleKineticBlockEntity::new)
            .visual(() -> TFMGEncasedCogVisual::steelSmall, false)
            .validBlocks(
                    TFMGEncasedBlocks.STEEL_ENCASED_STEEL_COGWHEEL,
                    TFMGEncasedBlocks.HEAVY_ENCASED_STEEL_COGWHEEL,
                    TFMGEncasedBlocks.INDUSTRIAL_ENCASED_STEEL_COGWHEEL
            )
            .renderer(() -> TFMGEncasedCogRenderer::steelSmall)
            .register();

    public static final BlockEntityEntry<SimpleKineticBlockEntity> ENCASED_LARGE_STEEL_COGWHEEL = REGISTRATE
            .blockEntity("encased_large_steel_cogwheel", SimpleKineticBlockEntity::new)
            .visual(() -> TFMGEncasedCogVisual::steelLarge, false)
            .validBlocks(
                    TFMGEncasedBlocks.STEEL_ENCASED_LARGE_STEEL_COGWHEEL,
                    TFMGEncasedBlocks.HEAVY_ENCASED_LARGE_STEEL_COGWHEEL,
                    TFMGEncasedBlocks.INDUSTRIAL_ENCASED_LARGE_STEEL_COGWHEEL
            )
            .renderer(() -> TFMGEncasedCogRenderer::steellarge)
            .register();
    public static final BlockEntityEntry<SimpleKineticBlockEntity> ENCASED_ALUMINUM_COGWHEEL = REGISTRATE
            .blockEntity("tfmg_encased_aluminum_cogwheel", SimpleKineticBlockEntity::new)
            .visual(() -> TFMGEncasedCogVisual::aluminumSmall, false)
            .validBlocks(
                    TFMGEncasedBlocks.STEEL_ENCASED_ALUMINUM_COGWHEEL,
                    TFMGEncasedBlocks.HEAVY_ENCASED_ALUMINUM_COGWHEEL,
                    TFMGEncasedBlocks.INDUSTRIAL_ENCASED_ALUMINUM_COGWHEEL

            )
            .renderer(() -> TFMGEncasedCogRenderer::aluminumSmall)
            .register();

    public static final BlockEntityEntry<SimpleKineticBlockEntity> ENCASED_LARGE_ALUMINUM_COGWHEEL = REGISTRATE
            .blockEntity("encased_large_aluminum_cogwheel", SimpleKineticBlockEntity::new)
            .visual(() -> TFMGEncasedCogVisual::aluminumLarge, false)
            .validBlocks(
                    TFMGEncasedBlocks.STEEL_ENCASED_LARGE_ALUMINUM_COGWHEEL,
                    TFMGEncasedBlocks.HEAVY_ENCASED_LARGE_ALUMINUM_COGWHEEL,
                    TFMGEncasedBlocks.INDUSTRIAL_ENCASED_LARGE_ALUMINUM_COGWHEEL
            )
            .renderer(() -> TFMGEncasedCogRenderer::aluminumlarge)
            .register();

    public static final BlockEntityEntry<KineticBlockEntity> TFMG_ENCASED_SHAFT = REGISTRATE
            .blockEntity("tfmg_encased_shaft", KineticBlockEntity::new)
            .visual(() -> SingleAxisRotatingVisual::shaft, false)
            .validBlocks(
                    TFMGEncasedBlocks.STEEL_ENCASED_SHAFT,
                    TFMGEncasedBlocks.HEAVY_ENCASED_SHAFT,
                    TFMGEncasedBlocks.INDUSTRIAL_ENCASED_SHAFT
            )
            .renderer(() -> ShaftRenderer::new)
            .register();

    public static final BlockEntityEntry<SimpleKineticBlockEntity> TFMG_ENCASED_COGWHEEL = REGISTRATE
            .blockEntity("tfmg_encased_cogwheel", SimpleKineticBlockEntity::new)
            .visual(() -> EncasedCogVisual::small, false)
            .validBlocks(
                    TFMGEncasedBlocks.STEEL_ENCASED_COGWHEEL,
                    TFMGEncasedBlocks.HEAVY_ENCASED_COGWHEEL,
                    TFMGEncasedBlocks.INDUSTRIAL_ENCASED_COGWHEEL
            )
            .renderer(() -> EncasedCogRenderer::small)
            .register();

    public static final BlockEntityEntry<SimpleKineticBlockEntity> TFMG_ENCASED_LARGE_COGWHEEL = REGISTRATE
            .blockEntity("tfmg_encased_large_cogwheel", SimpleKineticBlockEntity::new)
            .visual(() -> EncasedCogVisual::large, false)
            .validBlocks(
                    TFMGEncasedBlocks.STEEL_ENCASED_LARGE_COGWHEEL,
                    TFMGEncasedBlocks.HEAVY_ENCASED_LARGE_COGWHEEL,
                    TFMGEncasedBlocks.INDUSTRIAL_ENCASED_LARGE_COGWHEEL
            )
            .renderer(() -> EncasedCogRenderer::large)
            .register();

    public static final BlockEntityEntry<GearboxBlockEntity> STEEL_GEARBOX = REGISTRATE
            .blockEntity("steel_gearbox", GearboxBlockEntity::new)
            .visual(() -> GearboxVisual::new, false)
            .validBlocks(TFMGBlocks.STEEL_GEARBOX)
            .renderer(() -> GearboxRenderer::new)
            .register();

    public static final BlockEntityEntry<FlywheelBlockEntity> TFMG_FLYWHEEL = REGISTRATE
            .blockEntity("steel_flywheel", FlywheelBlockEntity::new)
            .visual(() -> TFMGFlywheelVisual::new, false)
            .validBlocks(
                    TFMGBlocks.STEEL_FLYWHEEL,
                    TFMGBlocks.ALUMINUM_FLYWHEEL,
                    TFMGBlocks.CAST_IRON_FLYWHEEL,
                    TFMGBlocks.LEAD_FLYWHEEL,
                    TFMGBlocks.NICKEL_FLYWHEEL
//
            )
            .renderer(() -> TFMGFlywheelRenderer::new)
            .register();

    public static final BlockEntityEntry<BlastFurnaceOutputBlockEntity> BLAST_FURNACE_OUTPUT = REGISTRATE
            .blockEntity("blast_furnace_output", BlastFurnaceOutputBlockEntity::new)
            .renderer(() -> BlastFurnaceRenderer::new)
            .validBlocks(TFMGBlocks.BLAST_FURNACE_OUTPUT)
            .register();

    public static final BlockEntityEntry<BlastFurnaceHatchBlockEntity> BLAST_FURNACE_HATCH = REGISTRATE
            .blockEntity("blast_furnace_hatch", BlastFurnaceHatchBlockEntity::new)
            .validBlocks(TFMGBlocks.BLAST_FURNACE_HATCH)
            .register();


    public static final BlockEntityEntry<CokeOvenBlockEntity> COKE_OVEN = REGISTRATE
            .blockEntity("coke_oven", CokeOvenBlockEntity::new)
            .renderer(() -> CokeOvenRenderer::new)
            .validBlocks(TFMGBlocks.COKE_OVEN)
            .register();

    //public static final BlockEntityEntry<GeneratorBlockEntity> GENERATOR = REGISTRATE
    //        .blockEntity("generator", GeneratorBlockEntity::new)
    //        .visual(() -> OrientedRotatingVisual.of(AllPartialModels.SHAFT_HALF))
    //        .validBlocks(TFMGBlocks.GENERATOR)
    //        .renderer(() -> HalfShaftRenderer::new)
    //        .register();


    public static final BlockEntityEntry<AirIntakeBlockEntity> AIR_INTAKE = REGISTRATE
            .blockEntity("air_intake", AirIntakeBlockEntity::new)
            .renderer(() -> AirIntakeRenderer::new)
            .validBlocks(TFMGBlocks.AIR_INTAKE)
            .register();


    //public static final BlockEntityEntry<CableConnectorBlockEntity> CABLE_CONNECTOR = REGISTRATE
    //        .blockEntity("cable_connector", CableConnectorBlockEntity::new)
    //        .renderer(() -> CableConnectorRenderer::new)
    //        .validBlocks(TFMGBlocks.CABLE_CONNECTOR, TFMGBlocks.GLASS_CABLE_CONNECTOR)
    //        .register();

    public static final BlockEntityEntry<WindingMachineBlockEntity> WINDING_MACHINE = REGISTRATE
            .blockEntity("winding_machine", WindingMachineBlockEntity::new)
            .visual(() -> WindingMachineVisual::new, true)
            .validBlocks(TFMGBlocks.WINDING_MACHINE)
            .renderer(() -> WindingMachineRenderer::new)
            .register();


    public static final BlockEntityEntry<TFMGPipeBlockEntity> TFMG_PIPE = REGISTRATE
            .blockEntity("tfmg_pipe", TFMGPipeBlockEntity::new)
            .validBlocks(
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.BRASS).getPipe(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.STEEL).getPipe(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.ALUMINUM).getPipe(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.CAST_IRON).getPipe(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.PLASTIC).getPipe()
            )
            .register();

    public static final BlockEntityEntry<StraightPipeBlockEntity> GLASS_TFMG_PIPE = REGISTRATE
            .blockEntity("glass_tfmg_pipe", StraightPipeBlockEntity::new)
            .validBlocks(
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.BRASS).getGlass(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.STEEL).getGlass(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.ALUMINUM).getGlass(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.CAST_IRON).getGlass(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.PLASTIC).getGlass()
            )
            .renderer(() -> TransparentStraightPipeRenderer::new)
            .register();


    public static final BlockEntityEntry<FluidPipeBlockEntity> ENCASED_TFMG_PIPE = REGISTRATE
            .blockEntity("encased_tfmg_pipe", FluidPipeBlockEntity::new)
            .validBlocks(
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.BRASS).getEncased(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.STEEL).getEncased(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.ALUMINUM).getEncased(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.CAST_IRON).getEncased(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.PLASTIC).getEncased()
            )
            .register();


    public static final BlockEntityEntry<PumpBlockEntity> TFMG_MECHANICAL_PUMP = REGISTRATE
            .blockEntity("mechanical_pump", PumpBlockEntity::new)
            .visual(() -> TFMGMechanicalPumpVisual::new)
            .validBlocks(
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.BRASS).getPump(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.STEEL).getPump(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.ALUMINUM).getPump(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.CAST_IRON).getPump(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.PLASTIC).getPump()
            )
            .renderer(() -> TFMGMechanicalPumpRenderer::new)
            .register();

    public static final BlockEntityEntry<SmartFluidPipeBlockEntity> TFMG_SMART_FLUID_PIPE = REGISTRATE
            .blockEntity("smart_fluid_pipe", SmartFluidPipeBlockEntity::new)
            .validBlocks(
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.BRASS).getSmart(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.STEEL).getSmart(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.ALUMINUM).getSmart(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.CAST_IRON).getSmart(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.PLASTIC).getSmart()
            )
            .renderer(() -> SmartBlockEntityRenderer::new)
            .register();

    public static final BlockEntityEntry<FluidValveBlockEntity> TFMG_FLUID_VALVE = REGISTRATE
            .blockEntity("fluid_valve", FluidValveBlockEntity::new)
            .visual(() -> FluidValveVisual::new)
            .validBlocks(
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.BRASS).getValve(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.STEEL).getValve(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.ALUMINUM).getValve(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.CAST_IRON).getValve(),
                    TFMGPipes.PIPES.get(TFMGPipes.PipeMaterial.PLASTIC).getValve()
            )
            .renderer(() -> FluidValveRenderer::new)
            .register();

    public static final BlockEntityEntry<OilDepositBlockEntity> OIL_DEPOSIT = REGISTRATE
            .blockEntity("oil_deposit", OilDepositBlockEntity::new)
            .validBlocks(TFMGBlocks.OIL_DEPOSIT)
            .register();

    public static void init() { }
}
