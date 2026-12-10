package com.rpicos.circuitsimcraft;

import com.rpicos.circuitsimcraft.block.AcSourceBlock;
import com.rpicos.circuitsimcraft.block.AmmeterBlock;
import com.rpicos.circuitsimcraft.block.CapacitorBlock;
import com.rpicos.circuitsimcraft.block.CccsBlock;
import com.rpicos.circuitsimcraft.block.CcvsBlock;
import com.rpicos.circuitsimcraft.block.CurrentSourceBlock;
import com.rpicos.circuitsimcraft.block.DiodeBlock;
import com.rpicos.circuitsimcraft.block.FrequencyModuleBlock;
import com.rpicos.circuitsimcraft.block.FunctionGeneratorBlock;
import com.rpicos.circuitsimcraft.block.GroundBlock;
import com.rpicos.circuitsimcraft.block.InductorBlock;
import com.rpicos.circuitsimcraft.block.MemristorBlock;
import com.rpicos.circuitsimcraft.block.NmosBlock;
import com.rpicos.circuitsimcraft.block.NpnBlock;
import com.rpicos.circuitsimcraft.block.OpAmpBlock;
import com.rpicos.circuitsimcraft.block.PmosBlock;
import com.rpicos.circuitsimcraft.block.PnpBlock;
import com.rpicos.circuitsimcraft.block.PowerSupplyBlock;
import com.rpicos.circuitsimcraft.block.R2VConverterBlock;
import com.rpicos.circuitsimcraft.block.ResistorBlock;
import com.rpicos.circuitsimcraft.block.ThreePhaseAmmeterBlock;
import com.rpicos.circuitsimcraft.block.ThreePhaseBundlerBlock;
import com.rpicos.circuitsimcraft.block.ThreePhaseCapacitorBlock;
import com.rpicos.circuitsimcraft.block.ThreePhaseInductorBlock;
import com.rpicos.circuitsimcraft.block.ThreePhaseResistorBlock;
import com.rpicos.circuitsimcraft.block.ThreePhaseSourceBlock;
import com.rpicos.circuitsimcraft.block.ThreePhaseUnbundlerBlock;
import com.rpicos.circuitsimcraft.block.ThreePhaseWireBlock;
import com.rpicos.circuitsimcraft.block.V2RConverterBlock;
import com.rpicos.circuitsimcraft.block.VccsBlock;
import com.rpicos.circuitsimcraft.block.TransformerBlock;
import com.rpicos.circuitsimcraft.block.VcvsBlock;
import com.rpicos.circuitsimcraft.block.VoltageModuleBlock;
import com.rpicos.circuitsimcraft.block.VoltmeterBlock;
import com.rpicos.circuitsimcraft.block.WireBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public final class ModBlocks {
	public static final Block RESISTOR = register("resistor", ResistorBlock::new, componentProperties());
	public static final Block CAPACITOR = register("capacitor", CapacitorBlock::new, componentProperties());
	public static final Block INDUCTOR = register("inductor", InductorBlock::new, componentProperties());
	public static final Block MEMRISTOR = register("memristor", MemristorBlock::new, componentProperties());
	public static final Block POWER_SUPPLY = register("power_supply", PowerSupplyBlock::new, componentProperties());
	public static final Block FUNCTION_GENERATOR = register("function_generator", FunctionGeneratorBlock::new, componentProperties());
	public static final Block WIRE = register("wire", WireBlock::new, componentProperties());
	public static final Block AMMETER = register("ammeter", AmmeterBlock::new, componentProperties());
	public static final Block VOLTAGE_MODULE = register("voltage_module", VoltageModuleBlock::new, componentProperties());
	public static final Block FREQUENCY_MODULE = register("frequency_module", FrequencyModuleBlock::new, componentProperties());
	public static final Block GROUND = register("ground", GroundBlock::new, componentProperties());
	public static final Block DIODE = register("diode", DiodeBlock::new, componentProperties());
	public static final Block OP_AMP = register("op_amp", OpAmpBlock::new, componentProperties());
	public static final Block AC_SOURCE = register("ac_source", AcSourceBlock::new, componentProperties());
	public static final Block R2V_CONVERTER = register("r2v_converter", R2VConverterBlock::new, componentProperties());
	public static final Block V2R_CONVERTER = register("v2r_converter", V2RConverterBlock::new, componentProperties());
	public static final Block CURRENT_SOURCE = register("current_source", CurrentSourceBlock::new, componentProperties());
	public static final Block VOLTMETER = register("voltmeter", VoltmeterBlock::new, componentProperties());
	public static final Block NPN = register("npn", NpnBlock::new, componentProperties());
	public static final Block PNP = register("pnp", PnpBlock::new, componentProperties());
	public static final Block NMOS = register("nmos", NmosBlock::new, componentProperties());
	public static final Block PMOS = register("pmos", PmosBlock::new, componentProperties());
	public static final Block VCVS = register("vcvs", VcvsBlock::new, componentProperties());
	public static final Block VCCS = register("vccs", VccsBlock::new, componentProperties());
	public static final Block CCCS = register("cccs", CccsBlock::new, componentProperties());
	public static final Block CCVS = register("ccvs", CcvsBlock::new, componentProperties());
	public static final Block TRANSFORMER = register("transformer", TransformerBlock::new, componentProperties());

	// Three-phase electricity (step 1: bundled-node network primitive verification slice - only
	// the wire, source, and ammeter exist so far; resistor/inductor/capacitor/bundler/unbundler
	// come once this slice is verified end-to-end, see SESSION_NOTES.md).
	public static final Block THREE_PHASE_WIRE = register("three_phase_wire", ThreePhaseWireBlock::new, componentProperties());
	public static final Block THREE_PHASE_SOURCE = register("three_phase_source", ThreePhaseSourceBlock::new, componentProperties());
	public static final Block THREE_PHASE_AMMETER = register("three_phase_ammeter", ThreePhaseAmmeterBlock::new, componentProperties());
	public static final Block THREE_PHASE_BUNDLER = register("three_phase_bundler", ThreePhaseBundlerBlock::new, componentProperties());
	public static final Block THREE_PHASE_UNBUNDLER = register("three_phase_unbundler", ThreePhaseUnbundlerBlock::new, componentProperties());
	public static final Block THREE_PHASE_RESISTOR = register("three_phase_resistor", ThreePhaseResistorBlock::new, componentProperties());
	public static final Block THREE_PHASE_INDUCTOR = register("three_phase_inductor", ThreePhaseInductorBlock::new, componentProperties());
	public static final Block THREE_PHASE_CAPACITOR = register("three_phase_capacitor", ThreePhaseCapacitorBlock::new, componentProperties());

	/** Plain block, no facing/block-entity: the Electrician's job site, not a circuit
	 *  participant, so it doesn't extend ComponentBlock or implement EntityBlock. */
	public static final Block BREADBOARD = register("breadboard", Block::new, breadboardProperties());

	/** The Electronics Engineer's job site - same shape as the Breadboard above. */
	public static final Block WORKBENCH = register("workbench", Block::new, breadboardProperties());

	/** The Electrical Engineer's job site - same shape as the Breadboard/Workbench above. */
	public static final Block SWITCHBOARD = register("switchboard", Block::new, breadboardProperties());

	private static BlockBehaviour.Properties componentProperties() {
		return BlockBehaviour.Properties.of().strength(1.0F).sound(BlockSoundSets.METAL);
	}

	private static BlockBehaviour.Properties breadboardProperties() {
		return BlockBehaviour.Properties.of().strength(2.5F).sound(BlockSoundSets.WOOD);
	}

	private static <T extends Block> T register(String path, Function<BlockBehaviour.Properties, T> factory, BlockBehaviour.Properties properties) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, CircuitSimCraft.id(path));
		T block = factory.apply(properties.setId(key));
		return Registry.register(BuiltInRegistries.BLOCK, key, block);
	}

	public static void init() {
	}
}
