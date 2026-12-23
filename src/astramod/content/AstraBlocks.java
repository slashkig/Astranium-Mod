package astramod.content;

import arc.graphics.*;
import arc.graphics.g2d.*;
import arc.math.*;
import arc.struct.*;
import arc.util.*;
import mindustry.content.*;
import mindustry.entities.*;
import mindustry.entities.bullet.*;
import mindustry.entities.effect.*;
import mindustry.entities.part.*;
import mindustry.entities.pattern.*;
import mindustry.entities.units.*;
import mindustry.gen.*;
import mindustry.graphics.*;
import mindustry.type.*;
import mindustry.world.*;
import mindustry.world.blocks.defense.*;
import mindustry.world.blocks.defense.turrets.*;
import mindustry.world.blocks.distribution.*;
import mindustry.world.blocks.environment.*;
import mindustry.world.blocks.liquid.*;
import mindustry.world.blocks.power.*;
import mindustry.world.blocks.production.*;
import mindustry.world.blocks.units.*;
import mindustry.world.draw.*;
import mindustry.world.meta.*;
import astramod.entities.bullet.*;
import astramod.entities.part.*;
import astramod.graphics.*;
import astramod.world.blocks.GenericBlock;
import astramod.world.blocks.defense.*;
import astramod.world.blocks.defense.turrets.*;
import astramod.world.blocks.distribution.*;
import astramod.world.blocks.environment.*;
import astramod.world.blocks.liquid.*;
import astramod.world.blocks.modular.*;
import astramod.world.blocks.modular.block.*;
import astramod.world.blocks.modular.core.*;
import astramod.world.blocks.power.*;
import astramod.world.blocks.production.*;
import astramod.world.blocks.storage.*;
import astramod.world.blocks.units.*;
import astramod.world.draw.*;
import astramod.world.meta.*;

import static mindustry.Vars.*;

// TODO new sound library
public class AstraBlocks {
	public static Block
		// Environment
		hardstone, hardstoneWall, bedrock, bedrockWall,

		// Ores
		oreTestium, oreHematite, oreLithium, oreNeodymium,
		wallOreCopper, wallOreLead, wallOreLithium, wallOreVanadium, erythronicHardstoneWall,

		// Factories
		ironFurnace, blastFurnace, castIronPress, hydraulicPress, castIronSmelter, purificationSmelter, castIronKiln,
		castIronMixer, formulationMixer, hydrogenPlant, magnetiteSynthesizer, explosivesRefinery, cryofluidBlender,
		cryofluidProcessor, plastaniumCompressor, plastaniumFabricator, steelForge, steelFoundry, ferrofluidMixer,
		crystaglassKiln, phaseWeaver, phaseLoom, surgeArcFurnace, surgeArcCrucible, enrichmentPlant, plasmaEnergizer,
		vacuumChamber, astraniumForge,

		// Power
		wireRelay, largeWireRelay, powerRelay, largePowerRelay, relayTower, centralRelayTower, switchRelay,
		powerCell, largePowerCell, highCapacityPowerCell, erythronitePowerCell,
		windTurbine, windTurbineLarge, waterMill, solarCell, solarCellLarge, solarArray,
		coalPlant, steamTurbine, exothermicReactor, repulsionGenerator, geothermalPlant, oilPlant, steamEngine,
		crystalReactor, fissionReactor, fusionReactor,
		coolantPump, thermalSink, nuclearSteamTower, heliumPump, hydrogenBreeder, heliumDiverter,

		// Drills and Pumps
		compactDrill, ironDrill, augerDrill, plasmaDrill, excavationDrill, compactBore, ironBore, laserBore, pulseBore,
		frackingDrill, compactPump, turbinePump, jetstreamPump, tidalPump,

		// Walls
		hematiteWall, hematiteWallLarge, ironWall, ironWallLarge, ironDoor, platedTitaniumWall, platedTitaniumWallLarge,
		platedPlastaniumWall, platedPlastaniumWallLarge, steelWall, steelWallLarge, platedThoriumWall,
		platedThoriumWallLarge, platedSurgeWall, platedSurgeWallLarge, platedPhaseWall, platedPhaseWallLarge, phaseDoor,
		aerotechWall, aerotechWallLarge, astraniumWall, astraniumWallLarge,

		// Distribution
		hematiteConveyor, ironConveyor, durasteelConveyor, platedSteelConveyor, bulkConveyor, surgeBulkConveyor,
		surgeBulkJunction, surgeBulkRouter,
		hematiteJunction, hematiteRouter,
		ironJunction, ironBridge, ironRouter, ironDistributor, ironOverflowGate, ironUnderflowGate, ironSorter, invertedIronSorter,
		platedJunction, platedBridge, platedRouter, platedDistributor, platedOverflowGate, platedUnderflowGate, platedSorter, invertedPlatedSorter,
		ironUnloader,

		// Pipes
		ripplePipeline, wavePipeline, jetPipeline, crystalPipeline, tidalPipeline,
		rippleJunction, rippleRouter, waveJunction, waveBridge, waveRouter, jetJunction, jetRouter, crystalJunction, crystalBridge, crystalRouter, tidalJunction, tidalRouter,

		// Fluid Tanks
		ironTank, steelTank, crystalTank,

		// Core
		coreNode, coreHub, coreNexus,
		controlModule, gathererModule, initiateModule, seekerModule, wardModule,
		storageModule, storageModuleLarge, smelterModule, fabricatorModule, defenseModule, rtgModule,
		shieldModule,

		// Storage
		platedContainer, platedVault, platedCrypt,

		// Utility
		lamp, mendBeam, mendNode, mendDome, detector, sensorArray, advancedSensorArray,

		// Mines
		incendiaryMine, blastMine, giantMine, fragMine, largeFragMine, surgeMine, magneticMine, navalMine,

		// Turrets
		dart, viper, ember, mortar, bolt, monsoon, ballista,

		// Unit assemblers
		primaryMechAssembler, primaryTankAssembler, primaryAirAssembler, primaryShipyard, primaryAirshipAssembler,
		secondaryMechAssembler, secondaryAirAssembler, secondaryTankAssembler, secondaryShipyard, secondaryAirshipAssembler,
		tertiaryGroundAssembler, tertiaryAirAssembler, tertiaryShipyard,

		// Sandbox
		omegafactory, uberwall, superRouter, testblaster, ohno;

	public static final ObjectSet<Block> cooledBlocks = new ObjectSet<>();
	public static final ObjectSet<Block> heatedBlocks = new ObjectSet<>();

	public static void load() {
		Log.info("Loading blocks");

		// region ENVIRONMENT

		hardstone = new Floor("hardstone") {{ variants = 4; }};

		hardstoneWall = new AstraStaticWall("hardstone-wall") {{
			variants = 3; largeVariants = 2;
			hardstone.asFloor().wall = this;
		}};

		bedrock = new Floor("bedrock") {{ variants = 4; }};

		bedrockWall = new AstraStaticWall("bedrock-wall") {{
			variants = 3; largeVariants = 2;
			bedrock.asFloor().wall = this;
		}};

		// region ORES

		oreTestium = new OreBlock(AstraItems.testium) {{ variants = 1; }};

		oreHematite = new OreBlock(AstraItems.hematite) {{ variants = 4; }};

		oreLithium = new OreBlock(AstraItems.lithium) {{ variants = 4; }};

		oreNeodymium = new OreBlock(AstraItems.neodymium) {{ variants = 4; }};

		wallOreCopper = new OreBlock("ore-wall-copper", Items.copper) {{ wallOre = true; variants = 4; }};

		wallOreLead = new OreBlock("ore-wall-lead", Items.lead) {{ wallOre = true; variants = 4; }};

		wallOreLithium = new OreBlock("ore-wall-lithium", AstraItems.lithium) {{ wallOre = true; variants = 4; }};

		wallOreVanadium = new OreBlock("ore-wall-vanadinite", AstraItems.vanadium) {{ wallOre = true; variants = 4; }};

		erythronicHardstoneWall = new AstraStaticWall("erythronite-hardstone-wall") {{
			itemDrop = AstraItems.crystals;
			variants = 3; largeVariants = 2;
		}};

		// region CRAFTERS

		ironFurnace = new BoostableCrafter("iron-furnace") {{
			requirements(Category.crafting, ItemStack.with(AstraItems.hematite, 40, Items.lead, 10));
			researchCostMultiplier = 0.1f;
			size = 2;
			fogRadius = 2;
			hasPower = hasItems = hasLiquids = true;

			consumeItem(AstraItems.hematite, 2);
			consumeLiquidBoost(Liquids.hydrogen, 0.04f, 0.5f);
			consumePower(0.40f);
			craftTime = 50f;
			outputItem = new ItemStack(AstraItems.iron, 1);

			drawer = new DrawMultiIntegrated(new DrawFlame(AstraPal.ironSmoke));
			ambientSound = Sounds.loopSmelter;
			craftEffect = Fx.smeltsmoke;
		}};

		blastFurnace = new BoostableCrafter("blast-furnace") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 100,
				AstraItems.lithium, 60,
				Items.titanium, 80,
				Items.graphite, 75
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 55f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = hasLiquids = true;
			itemCapacity = 20;
			liquidCapacity = 30f;

			consumeItems(ItemStack.with(AstraItems.hematite, 8, Items.pyratite, 2));
			consumeLiquidBoost(Liquids.hydrogen, 0.15f, 0.5f);
			consumePower(2.8f);
			craftTime = 60f;
			outputItem = new ItemStack(AstraItems.iron, 6);

			drawer = new DrawMultiIntegrated(new DrawTopHeat(), new DrawGlowRegion(), new DrawEmitSmoke() {{
				color = AstraPal.ironSmoke;
				particles = 20;
				particleLife = 90f;
				particleRad = 6f;
			}});
			ambientSound = Sounds.loopSmelter;
			craftEffect = Fx.smeltsmoke;
		}};

		castIronPress = new GenericCrafter("cast-iron-press") {{
			requirements(Category.crafting, ItemStack.with(AstraItems.iron, 40, Items.lead, 25, Items.copper, 10));
			researchCostMultiplier = 0.5f;
			scaledHealth = 45f;
			size = 2;
			fogRadius = 2;
			hasItems = true;

			consumeItem(Items.coal, 4);
			consumePower(0.25f);
			craftTime = 120f;
			outputItem = new ItemStack(Items.graphite, 2);

			drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawPistons() {{
				sinMag = 2f;
				sinScl = 2f * (15f / Mathf.PI);
				sinOffset = 30f;
				lenOffset = -2f;
			}}, new DrawDefault());
			craftEffect = Fx.pulverizeMedium;
		}};

		hydraulicPress = new MultiLiquidCrafter("hydraulic-press") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 120,
				Items.graphite, 100,
				AstraItems.magnetite, 60,
				Items.plastanium, 75,
				Items.silicon, 50
			));
			buildCostMultiplier = 1.4f;
			scaledHealth = 60f;
			size = 3;
			fogRadius = 3;
			hasPower = hasLiquids = hasItems = true;
			itemCapacity = 20;
			liquidCapacity = 25f;

			consumeItem(Items.coal, 8);
			consumeLiquidsMulti(0.15f, Liquids.water, 0.75f, Liquids.oil, 1.5f);
			consumePower(2.2f);
			craftTime = 75f;
			outputItem = new ItemStack(Items.graphite, 5);

			drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawPistons() {{
				sinMag = 2.5f;
				sinScl = (5f / 6f) * (15f / Mathf.PI);
				sinOffset = 12.5f;
				lenOffset = -2.5f;
			}}, new DrawDefault());
			craftEffect = Fx.pulverizeMedium;
		}};

		castIronSmelter = new GenericCrafter("cast-iron-smelter") {{
			requirements(Category.crafting, ItemStack.with(AstraItems.iron, 60, Items.copper, 30, Items.graphite, 20));
			scaledHealth = 45f;
			size = 2;
			fogRadius = 2;
			hasPower = hasItems = true;

			consumeItems(ItemStack.with(Items.coal, 2, Items.sand, 4));
			consumePower(0.70f);
			craftTime = 200f / 3;
			outputItem = new ItemStack(Items.silicon, 2);

			drawer = new DrawMultiIntegrated(new DrawFlame(AstraPal.siliconSmoke));
			ambientSound = Sounds.loopSmelter;
			craftEffect = Fx.smeltsmoke;
		}};

		purificationSmelter = new BoostableCrafter("purification-smelter") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 125,
				Items.silicon, 90,
				Items.graphite, 100,
				Items.plastanium, 60,
				AstraItems.lithium, 75
			));
			buildCostMultiplier = 1.4f;
			scaledHealth = 60f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			itemCapacity = 20;

			consumeItems(ItemStack.with(Items.sand, 5, Items.graphite, 2));
			consumeItemBoost(Items.pyratite, 2, 0.8f);
			consumePower(5f);
			craftTime = 50f;
			outputItem = new ItemStack(Items.silicon, 5);

			drawer = new DrawMultiIntegrated(new DrawTopHeat(), new DrawGlowRegion(), new DrawEmitSmoke() {{
				color = AstraPal.siliconSmoke;
				particles = 20;
				particleLife = 90f;
				particleRad = 6f;
			}});
			ambientSound = Sounds.loopSmelter;
			craftEffect = Fx.smeltsmoke;
		}};

		castIronKiln = new GenericCrafter("cast-iron-kiln") {{
			requirements(Category.crafting, ItemStack.with(AstraItems.iron, 60, Items.lead, 40, Items.copper, 30));
			scaledHealth = 45f;
			size = 2;
			fogRadius = 2;
			hasPower = hasItems = true;

			consumeItems(ItemStack.with(Items.lead, 3, Items.sand, 3));
			consumePower(0.60f);
			craftTime = 80f;
			outputItem = new ItemStack(Items.metaglass, 3);

			drawer = new DrawMultiIntegrated(new DrawFlame(AstraPal.glassSmoke));
			ambientSound = Sounds.loopSmelter;
			craftEffect = Fx.smeltsmoke;
		}};

		castIronMixer = new GenericCrafter("cast-iron-mixer") {{
			requirements(Category.crafting, ItemStack.with(AstraItems.iron, 50, Items.lead, 30, Items.graphite, 25));
			scaledHealth = 45f;
			size = 2;
			fogRadius = 2;
			hasPower = hasItems = true;

			consumeItems(ItemStack.with(AstraItems.hematite, 2, Items.coal, 4, Items.sand, 3));
			consumePower(0.40f);
			craftTime = 150f;
			outputItem = new ItemStack(Items.pyratite, 2);

			craftEffect = Fx.smeltsmoke;
		}};

		formulationMixer = new GenericCrafter("formulation-mixer") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 100,
				Items.plastanium, 50,
				Items.graphite, 90,
				Items.metaglass, 70,
				AstraItems.magnetite, 60
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 55f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			itemCapacity = 20;

			consumeItems(ItemStack.with(AstraItems.hematite, 5, Items.coal, 8, Items.sand, 6));
			consumePower(3.5f);
			craftTime = 120f;
			outputItem = new ItemStack(Items.pyratite, 5);

			//drawer = new DrawMultiIntegrated(1, new DrawRegion("-spinner", 4, true));
			craftEffect = Fx.smeltsmoke;
		}};

		hydrogenPlant = new GenericCrafter("hydrogen-plant") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.iron, 75,
				Items.metaglass, 50,
				Items.silicon, 60,
				Items.lead, 100
			));
			scaledHealth = 45f;
			size = 2;
			fogRadius = 2;
			hasPower = hasItems = true;
			hasLiquids = outputsLiquid = true;
			liquidCapacity = 60f;

			consumeItem(Items.coal, 2);
			consumeLiquid(AstraFluids.steam, 0.25f);
			consumePower(0.9f);
			craftTime = 90f;
			outputLiquid = new LiquidStack(Liquids.hydrogen, 0.35f);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawParticles() {{
					color = Liquids.hydrogen.color;
					particles = 10;
					alpha = 0.4f;
					particleSize = 1.8f;
					particleRad = 6f;
					particleLife = 180f;
					reverse = true;
					particleSizeInterp = Interp.one;
				}},
				new DrawLiquidTile(Liquids.hydrogen),
				new DrawDefault()
			);
		}};

		magnetiteSynthesizer = new GenericCrafter("magnetite-synthesizer") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.iron, 80,
				Items.copper, 160,
				Items.graphite, 65,
				Items.silicon, 55
			));
			buildCostMultiplier = 1.2f;
			scaledHealth = 50f;
			size = 2;
			fogRadius = 2;
			hasPower = hasItems = true;

			consumeItems(ItemStack.with(AstraItems.hematite, 2, Items.graphite, 1));
			consumePower(1.8f);
			craftTime = 200f / 3;
			outputItem = new ItemStack(AstraItems.magnetite, 1);

			drawer = new DrawMultiIntegrated(new DrawTopHeat());
			ambientSound = Sounds.loopElectricHum;
			craftEffect = Fx.smeltsmoke;
		}};

		cryofluidBlender = new GenericCrafter("cryofluid-blender") {{
			requirements(Category.crafting, ItemStack.with(AstraItems.iron, 90, Items.metaglass, 60, Items.titanium, 40));
			scaledHealth = 50f;
			size = 2;
			fogRadius = 2;
			hasPower = hasItems = true;
			hasLiquids = outputsLiquid = true;
			liquidCapacity = 50f;

			consumeItem(Items.titanium, 2);
			consumeLiquid(Liquids.water, 0.25f);
			consumePower(1.2f);
			craftTime = 200f;
			outputLiquid = new LiquidStack(Liquids.cryofluid, 0.25f);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(Liquids.water),
				new DrawLiquidTile(Liquids.cryofluid) {{ drawLiquidLight = true; }},
				new DrawDefault()
			);
			lightLiquid = Liquids.cryofluid;
		}};

		cryofluidProcessor = new GenericCrafter("cryofluid-processor") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 140,
				Items.metaglass, 125,
				Items.plastanium, 90,
				Items.silicon, 100,
				Items.graphite, 120
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 65f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			hasLiquids = outputsLiquid = true;
			itemCapacity = 20;
			liquidCapacity = 120f;

			consumeItem(Items.titanium, 5);
			consumeLiquid(Liquids.water, 0.8f);
			consumePower(4.4f);
			craftTime = 500f / 3;
			outputLiquid = new LiquidStack(Liquids.cryofluid, 0.8f);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(Liquids.water),
				new DrawLiquidTile(Liquids.cryofluid) {{ drawLiquidLight = true; }},
				new DrawBubbles(Color.valueOf("8be8ff")) {{
					sides = 10;
					recurrence = 3f;
					spread = 6;
					radius = 1.5f;
					amount = 20;
				}},
				new DrawRegion("-spinner", 1, true),
				new DrawDefault()
			);
			lightLiquid = Liquids.cryofluid;
		}};

		plastaniumCompressor = new GenericCrafter("plastanium-compressor") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.iron, 100,
				Items.lead, 100,
				Items.silicon, 50,
				AstraItems.magnetite, 70
			));
			scaledHealth = 60f;
			size = 2;
			fogRadius = 2;
			hasPower = hasItems = hasLiquids = true;
			liquidCapacity = 60f;

			consumeItem(Items.titanium, 4);
			consumeLiquid(Liquids.oil, 0.3f);
			consumePower(3.6f);
			craftTime = 96f;
			outputItem = new ItemStack(Items.plastanium, 2);

			//drawer = new DrawMultiIntegrated(new DrawFade());
			craftEffect = Fx.formsmoke;
			updateEffect = Fx.plasticburn;
		}};

		plastaniumFabricator = new GenericCrafter("plastanium-fabricator") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 140,
				Items.silicon, 120,
				Items.plastanium, 100,
				AstraItems.lithium, 90,
				Items.phaseFabric, 50,
				AstraItems.neodymium, 60
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 70f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = hasLiquids = true;
			itemCapacity = 20;
			liquidCapacity = 100f;

			consumeItems(ItemStack.with(Items.titanium, 9, AstraItems.lithium, 3));
			consumeLiquid(Liquids.oil, 0.8f);
			consumePower(9f);
			craftTime = 90f;
			outputItem = new ItemStack(Items.plastanium, 6);

			//drawer = new DrawMultiIntegrated(new DrawFade());
			craftEffect = Fx.formsmoke;
			updateEffect = Fx.plasticburn;
		}};

		steelForge = new GenericCrafter("steel-forge") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.iron, 120,
				Items.graphite, 80,
				Items.silicon, 60,
				Items.titanium, 60
			));
			scaledHealth = 55f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			itemCapacity = 20;

			consumeItems(ItemStack.with(AstraItems.iron, 3, Items.coal, 4));
			consumePower(4.5f);
			craftTime = 80f;
			outputItem = new ItemStack(AstraItems.steel, 2);

			drawer = new DrawMultiIntegrated(new DrawTopHeat(), new DrawGlowRegion());
			ambientSound = Sounds.loopSmelter;
			ambientSoundVolume = 0.2f;
			craftEffect = Fx.smeltsmoke;
		}};

		steelFoundry = new GenericCrafter("steel-foundry") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 200,
				Items.plastanium, 175,
				Items.silicon, 150,
				Items.graphite, 190,
				AstraItems.crystals, 100,
				Items.thorium, 120
			));
			buildCostMultiplier = 1.4f;
			scaledHealth = 60f;
			armor = 5f;
			size = 4;
			fogRadius = 4;
			hasPower = hasItems = true;
			itemCapacity = 40;

			consumeItems(ItemStack.with(AstraItems.iron, 4, Items.coal, 6, AstraItems.vanadium, 1));
			consumePower(12f);
			craftTime = 48f;
			outputItem = new ItemStack(AstraItems.steel, 4);

			drawer = new DrawMultiIntegrated(new DrawTopHeat(), new DrawGlowRegion(), new DrawCircles() {{
				color = Color.valueOf("ffc073").a(0.25f);
				strokeMax = 2.5f;
				radius = 10f;
				amount = 2;
				timeScl = 240f;
			}}, new DrawEmitSmoke() {{
				color = Color.valueOf("2a2a2a");
				alpha = 0.4f;
				particles = 30;
				particleLife = 150f;
				particleRad = 10f;
				particleSize = 4f;
				addSizeMult = 0.3f;
			}});
			ambientSound = Sounds.loopSmelter;
			ambientSoundVolume = 0.8f;
			craftEffect = Fx.smeltsmoke;
			updateEffect = Fx.smeltsmoke;
		}};

		explosivesRefinery = new GenericCrafter("explosives-refinery") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 110,
				Items.titanium, 80,
				Items.silicon, 60,
				AstraItems.magnetite, 50
			));
			buildCostMultiplier = 1.2f;
			scaledHealth = 60f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			itemCapacity = 20;

			consumeItems(ItemStack.with(AstraItems.lithium, 1, Items.pyratite, 2));
			consumePower(4.2f);
			craftTime = 75f;
			outputItem = new ItemStack(Items.blastCompound, 2);

			//drawer = new DrawMultiIntegrated(1, new DrawRegion("-spinner", 4, true));
			craftEffect = Fx.smeltsmoke;
		}};

		ferrofluidMixer = new BoostableCrafter("ferrofluid-mixer") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 180,
				Items.metaglass, 140,
				Items.thorium, 80,
				AstraItems.magnetite, 150,
				Items.graphite, 200
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 65f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			hasLiquids = outputsLiquid = true;
			liquidCapacity = 80f;

			consumeItem(AstraItems.magnetite, 1);
			consumeItemBoost(AstraItems.crystals, 1, 1.2f);
			consumeLiquid(Liquids.oil, 0.25f);
			consumePower(4.5f);
			craftTime = 40f;
			outputLiquid = new LiquidStack(AstraFluids.ferrofluid, 0.25f);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(Liquids.oil),
				new DrawLiquidTile(AstraFluids.ferrofluid),
				new DrawCircles() {{
					color = Color.valueOf("662222").a(0.3f);
					strokeMax = 1.5f;
					radius = 10f;
					amount = 2;
				}},
				new DrawRegion("-spinner", 1, true),
				new DrawDefault()
			);
		}};

		crystaglassKiln = new GenericCrafter("crystal-kiln") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 200,
				Items.plastanium, 140,
				AstraItems.lithium, 125,
				Items.thorium, 100,
				Items.silicon, 160
			));
			buildCostMultiplier = 1.4f;
			scaledHealth = 65f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			itemCapacity = 30;

			consumeItems(ItemStack.with(AstraItems.crystals, 3, Items.metaglass, 8));
			consumeLiquid(Liquids.hydrogen, 5f / 60f);
			consumePower(13.0f);
			craftTime = 120f;
			outputItem = new ItemStack(AstraItems.crystaglass, 2);

			drawer = new DrawMultiIntegrated(new DrawTopHeat(), new DrawGlowRegion(), new DrawEmitSmoke() {{
				color = Color.valueOf("ffeef1");
				particles = 20;
				particleLife = 90f;
				particleRad = 6f;
				particleSize = 2f;
			}});
			ambientSound = Sounds.loopSmelter;
			craftEffect = Fx.smeltsmoke;
		}};

		phaseWeaver = new GenericCrafter("phase-weaver") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 180,
				Items.silicon, 160,
				AstraItems.lithium, 150,
				AstraItems.magnetite, 100,
				Items.thorium, 120
			));
			buildCostMultiplier = 1.2f;
			scaledHealth = 60f;
			size = 2;
			fogRadius = 2;
			hasPower = hasItems = true;
			itemCapacity = 30;

			consumeItems(ItemStack.with(Items.thorium, 8, Items.sand, 16));
			consumePower(7f);
			craftTime = 180f;
			outputItem = new ItemStack(Items.phaseFabric, 2);

			drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawWeave(), new DrawDefault());
			ambientSound = Sounds.loopTech;
			craftEffect = Fx.smeltsmoke;
		}};

		phaseLoom = new GenericCrafter("phase-loom") {{
			requirements(Category.crafting, ItemStack.with(
				Items.tungsten, 260,
				Items.silicon, 280,
				AstraItems.vanadium, 200,
				Items.thorium, 180,
				AstraItems.neodymium, 140,
				Items.phaseFabric, 100
			));
			buildCostMultiplier = 1.5f;
			scaledHealth = 70f;
			armor = 2f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			itemCapacity = 40;

			consumeItems(ItemStack.with(Items.thorium, 10, Items.sand, 20, AstraItems.crystals, 3));
			consumePower(16f);
			craftTime = 120f;
			outputItem = new ItemStack(Items.phaseFabric, 3);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawMultiWeave() {{ glowColor = new Color(1f, 0.4f, 0.4f, 0.8f); }},
				new DrawDefault(),
				new DrawGlowRegion() {{ color = Items.thorium.color; }}
			);
			ambientSound = Sounds.loopTech;
			ambientSoundVolume = 0.4f;
			craftEffect = Fx.smeltsmoke;
		}};

		surgeArcFurnace = new GenericCrafter("surge-arc-furnace") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 220,
				Items.silicon, 160,
				Items.graphite, 180,
				AstraItems.lithium, 120,
				Items.thorium, 100
			));
			buildCostMultiplier = 1.2f;
			scaledHealth = 65f;
			armor = 2f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			itemCapacity = 30;

			consumeItems(ItemStack.with(Items.copper, 8, AstraItems.lithium, 4, Items.titanium, 4, Items.silicon, 6));
			consumePower(6f);
			craftTime = 120f;
			outputItem = new ItemStack(Items.surgeAlloy, 2);

			drawer = new DrawMultiIntegrated(new DrawTopHeat(), new DrawGlowRegion(), new DrawSoftParticles());
			ambientSound = Sounds.loopSmelter;
			ambientSoundVolume = 0.3f;
			craftEffect = Fx.smeltsmoke;
		}};

		surgeArcCrucible = new GenericCrafter("surge-arc-crucible") {{
			requirements(Category.crafting, ItemStack.with(
				Items.tungsten, 300,
				Items.silicon, 200,
				Items.plastanium, 250,
				Items.surgeAlloy, 180,
				AstraItems.neodymium, 175,
				AstraItems.crystals, 160
			));
			buildCostMultiplier = 1.5f;
			scaledHealth = 70f;
			armor = 6f;
			size = 4;
			fogRadius = 4;
			hasPower = hasItems = hasLiquids = true;
			itemCapacity = 50;
			liquidCapacity = 75f;

			warmupSpeed = 0.014f;
			consumeItems(ItemStack.with(Items.copper, 10, AstraItems.lithium, 8, Items.titanium, 6, Items.silicon, 10));
			consumeLiquid(Liquids.slag, 0.5f);
			consumePower(18f);
			craftTime = 80f;
			outputItem = new ItemStack(Items.surgeAlloy, 4);

			drawer = new DrawMultiIntegrated(new DrawTopHeat(), new DrawGlowRegion(), new DrawSoftParticles() {{
				alpha = 0.35f;
				particleRad = 12f;
				particleSize = 9f;
				particleLife = 120f;
				particles = 27;
			}});
			ambientSound = Sounds.loopSmelter;
			ambientSoundVolume = 0.3f;
			craftEffect = Fx.smeltsmoke;
		}};

		enrichmentPlant = new GenericCrafter("enrichment-plant") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 180,
				Items.silicon, 160,
				Items.lead, 200,
				AstraItems.lithium, 140,
				AstraItems.vanadium, 115,
				Items.graphite, 150
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 60f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			itemCapacity = 20;

			consumeItems(ItemStack.with(Items.thorium, 5, Items.graphite, 3, Items.metaglass, 2));
			consumePower(6.4f);
			craftTime = 360f;
			outputItem = new ItemStack(AstraItems.nuclearRod, 1);

			drawer = new DrawMultiIntegrated(
				new DrawTopHeat(),
				new DrawGlowRegion("-glow") {{ color = Color.cyan; glowIntensity = 0.3f; layer = Layer.blockOver; }}
			);
		}};

		plasmaEnergizer = new BoostableCrafter("plasma-energizer") {{
			requirements(Category.crafting, ItemStack.with(
				AstraItems.steel, 160,
				AstraItems.crystaglass, 125,
				Items.plastanium, 110,
				AstraItems.magnetite, 140,
				AstraItems.vanadium, 90,
				Items.silicon, 175
			));
			buildCostMultiplier = 1.4f;
			scaledHealth = 65f;
			size = 3;
			fogRadius = 3;
			hasPower = hasItems = true;
			hasLiquids = outputsLiquid = true;
			liquidCapacity = 100f;

			warmupSpeed = 0.008f;
			consumeItem(AstraItems.crystals, 2);
			consumeLiquid(Liquids.hydrogen, 2f / 3f);
			consumePower(7.2f);
			craftTime = 40f;
			outputLiquid = new LiquidStack(AstraFluids.plasma, 1f / 3f);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(Liquids.water),
				new DrawLiquidTile(AstraFluids.plasma) {{ drawLiquidLight = true; }},
				new DrawPlasmaBall(),
				new DrawDefault()
			);

			ambientSound = Sounds.loopFlux;
			ambientSoundVolume = 0.3f;
		}};

		vacuumChamber = new GenericCrafter("vacuum-chamber") {{
			requirements(Category.crafting, ItemStack.with(
				Items.tungsten, 320,
				Items.plastanium, 280,
				AstraItems.crystaglass, 250,
				Items.silicon, 220,
				Items.phaseFabric, 225,
				AstraItems.neodymium, 200
			));
			buildCostMultiplier = 1.6f;
			scaledHealth = 70f;
			armor = 5f;
			size = 4;
			fogRadius = 4;
			hasPower = hasItems = hasLiquids = true;
			itemCapacity = 40;
			liquidCapacity = 200f;

			consumeItems(ItemStack.with(Items.phaseFabric, 4, Items.silicon, 8, AstraItems.crystals, 5));
			consumeLiquid(Liquids.cryofluid, 1.2f);
			consumePower(20f);
			craftTime = 200f;
			outputItem = new ItemStack(AstraItems.aerogel, 2);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(Liquids.cryofluid) {{ drawLiquidLight = true; }},
				new DrawCrucibleFlame() {{ flameColor = AstraItems.aerogel.color; }},
				new DrawDefault()
			);
			ambientSound = Sounds.loopElectricHum;
			ambientSoundVolume = 0.5f;
			updateEffect = Fx.plasticburn; // Not sure why it's called that
			craftEffect = Fx.smeltsmoke;
		}};

		astraniumForge = new GenericCrafter("astranium-forge") {{
			requirements(Category.crafting, ItemStack.with(
				Items.tungsten, 325,
				Items.silicon, 280,
				AstraItems.vanadium, 220,
				Items.surgeAlloy, 250,
				AstraItems.neodymium, 180,
				AstraItems.crystals, 300
			));
			buildCostMultiplier = 1.7f;
			scaledHealth = 75f;
			armor = 8f;
			size = 4;
			fogRadius = 4;
			hasPower = hasItems = hasLiquids = true;
			itemCapacity = 50;
			liquidCapacity = 100f;

			warmupSpeed = 0.001f;
			consumeItems(ItemStack.with(Items.surgeAlloy, 6, AstraItems.crystals, 10, AstraItems.neodymium, 8));
			consumeLiquid(AstraFluids.ferrofluid, 0.6f);
			consumePower(21f);
			craftTime = 240f;
			outputItem = new ItemStack(AstraItems.astranium, 2);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawRegion("-spinner", 5, true),
				new DrawGlowRegion("-spinner-glow") {{ color = Color.purple; glowIntensity = 0.3f; rotateSpeed = 5f; rotate = true; layer = Layer.block; }},
				new DrawArcSmelt() {{ flameColor = AstraItems.astranium.color; }},
				new DrawDefault(),
				new DrawTopHeat() {{ alphaMag = 0.3f; maxAlpha = 0.6f; }},
				new DrawGlowRegion() {{ color = Color.purple; glowIntensity = 0.8f; }}
			);
			ambientSound = Sounds.loopPulse;
			ambientSoundVolume = 0.15f;
			craftEffect = Fx.smeltsmoke;
		}};

		// region POWER

		wireRelay = new WireRelay("cable-relay") {{
			requirements(Category.power, ItemStack.with(Items.copper, 24, AstraItems.hematite, 16));
			researchCostMultiplier = 0.1f;
			size = 2;
			fogRadius = 4;
			wireRange = 9;
		}};

		largeWireRelay = new WireRelay("large-cable-relay") {{
			requirements(Category.power, ItemStack.with(Items.copper, 60, AstraItems.steel, 30, Items.titanium, 20));
			buildCostMultiplier = 1.3f;
			armor = 3f;
			scaledHealth = 50f;
			size = 3;
			fogRadius = 5;
			wireRange = 15;
		}};

		powerRelay = new PowerRelay("power-relay") {{
			requirements(Category.power, ItemStack.with(Items.copper, 20, AstraItems.iron, 10));
			researchCostMultiplier = 0.5f;
			size = 2;
			fogRadius = 2;
			maxNodes = 3;
			laserRange = 14f;

			consumePowerBuffered(1000);

			squareSprite = false;
		}};

		largePowerRelay = new PowerRelay("large-power-relay") {{
			requirements(Category.power, ItemStack.with(Items.copper, 50, Items.silicon, 25, AstraItems.steel, 20));
			buildCostMultiplier = 1.2f;
			scaledHealth = 50f;
			armor = 2f;
			size = 3;
			fogRadius = 3;
			maxNodes = 5;
			laserRange = 26f;

			consumePowerBuffered(4000);

			squareSprite = false;
		}};

		relayTower = new PowerRelay("relay-tower") {{
			requirements(Category.power, ItemStack.with(
				Items.copper, 90,
				Items.surgeAlloy, 35,
				AstraItems.steel, 30,
				AstraItems.crystals, 40
			));
			buildCostMultiplier = 1.6f;
			scaledHealth = 60f;
			armor = 5f;
			size = 3;
			fogRadius = 3;
			maxNodes = 2;
			laserRange = 60f;

			consumePowerBuffered(10000);

			squareSprite = false;
		}};

		centralRelayTower = new PowerRelay("central-relay-tower") {{
			requirements(Category.power, BuildVisibility.sandboxOnly, ItemStack.with(
				Items.copper, 1000,
				AstraItems.astranium, 100,
				AstraItems.steel, 500,
				AstraItems.crystals, 300
			));
			hideDetails = false;
			buildCostMultiplier = 1.6f;
			scaledHealth = 100f;
			armor = 12f;
			size = 4;
			fogRadius = 4;
			maxNodes = 4;
			laserRange = 500f;
			autolink = false;

			consumePowerBuffered(100000);

			squareSprite = false;
		}};

		switchRelay = new SwitchRelay("switch-relay") {{
			requirements(Category.power, ItemStack.with(Items.copper, 15, Items.silicon, 5, AstraItems.iron, 10));
			size = 2;
			fogRadius = 2;
			maxNodes = 2;
			laserRange = 14f;

			squareSprite = false;
		}};

		powerCell = new Battery("power-cell") {{
			requirements(Category.power, ItemStack.with(Items.metaglass, 20, Items.copper, 25, Items.lead, 40));
			scaledHealth = 45f;
			size = 2;
			fogRadius = 2;

			consumePowerBuffered(15000f);
			baseExplosiveness = 2f;

			drawer = new DrawMulti(new DrawEnergyBars(3), new DrawDefault());
		}};

		largePowerCell = new Battery("power-cell-large") {{
			requirements(Category.power, ItemStack.with(
				Items.titanium, 25,
				Items.metaglass, 35,
				Items.copper, 50,
				AstraItems.lithium, 60
			));
			buildCostMultiplier = 1.2f;
			scaledHealth = 50f;
			size = 3;
			fogRadius = 3;

			consumePowerBuffered(75000f);
			baseExplosiveness = 7.5f;

			drawer = new DrawMulti(new DrawEnergyBars(4), new DrawDefault());
		}};

		highCapacityPowerCell = new Battery("power-bank") {{
			requirements(Category.power, ItemStack.with(
				Items.plastanium, 50,
				Items.metaglass, 65,
				Items.copper, 80,
				AstraItems.vanadium, 90,
				Items.silicon, 60
			));
			buildCostMultiplier = 1.5f;
			scaledHealth = 55f;
			size = 4;
			fogRadius = 4;

			consumePowerBuffered(400000f);
			baseExplosiveness = 6f;

			drawer = new DrawMulti(new DrawEnergyBars(4) {{ rows = 2; xOffset = 1f; }}, new DrawDefault());
		}};

		erythronitePowerCell = new CooledBattery("crystal-battery") {{
			requirements(Category.power, ItemStack.with(
				Items.surgeAlloy, 60,
				AstraItems.neodymium, 40,
				AstraItems.crystaglass, 75,
				Items.thorium, 120,
				Items.copper, 200,
				AstraItems.crystals, 150
			));
			buildCostMultiplier = 1.7f;
			scaledHealth = 65f;
			size = 4;
			fogRadius = 4;
			liquidCapacity = 30f;

			consumePowerBuffered(1800000f);
			baseExplosiveness = 20f;
			coolant = Liquids.water;
			coolantAmount = 0.2f;

			drawer = new DrawMulti(new DrawEnergyBars(4) {{
				xOffset = 0f;
				emptyColor = Color.valueOf("84626c");
				fullColor = AstraPal.crystalRed;
			}}, new DrawDefault());
			lightningColor = AstraPal.crystalRed;
			unstableGlowColor = Color.purple;
		}};

		// region GENERATORS

		waterMill = new WaterGenerator("water-turbine") {{
			requirements(Category.power, BuildVisibility.hidden, ItemStack.with(AstraItems.hematite, 90, Items.copper, 50));
			size = 3;
			fogRadius = 3;

			powerProduction = 2.2f;

			drawer = new DrawMultiIntegrated(1, new DrawRegion() {{ suffix = "-frame0"; }});
		}};

		windTurbine = new WindGenerator("wind-turbine") {{
			requirements(Category.power, ItemStack.with(AstraItems.hematite, 30, Items.copper, 40));
			researchCostMultiplier = 0.1f;
			size = 2;
			fogRadius = 2;

			powerProduction = 0.8f;

			drawer = new DrawMultiIntegrated(1, new DrawRegion("-rotator", 4f, true) {{ layer = Layer.blockOver; }});
		}};

		windTurbineLarge = new WindGenerator("wind-turbine-large") {{
			requirements(Category.power, ItemStack.with(AstraItems.iron, 70, Items.copper, 100, Items.silicon, 50));
			buildCostMultiplier = 1.2f;
			scaledHealth = 45f;
			size = 3;
			fogRadius = 3;

			powerProduction = 3f;

			drawer = new DrawMultiIntegrated(1, new DrawRegion("-rotator", 5f, true) {{ layer = Layer.blockOver; }});
		}};

		solarCell = new SolarGenerator("solar-cell") {{
			requirements(Category.power, ItemStack.with(Items.copper, 40, Items.silicon, 40, Items.metaglass, 20));
			scaledHealth = 30f;
			size = 2;
			fogRadius = 2;
			powerProduction = 0.4f;
		}};

		solarCellLarge = new SolarGenerator("solar-cell-large") {{
			requirements(Category.power, ItemStack.with(
				Items.copper, 75,
				Items.silicon, 100,
				Items.plastanium, 25,
				AstraItems.lithium, 40
			));
			buildCostMultiplier = 1.4f;
			scaledHealth = 25f;
			size = 4;
			fogRadius = 4;
			powerProduction = 2.2f;
		}};

		solarArray = new SolarGenerator("solar-array") {{
			requirements(Category.power, ItemStack.with(
				Items.surgeAlloy, 60,
				Items.silicon, 160,
				AstraItems.aerogel, 40,
				AstraItems.crystaglass, 30
			));
			buildCostMultiplier = 1.8f;
			scaledHealth = 20f;
			size = 6;
			fogRadius = 6;
			powerProduction = 7.5f;
		}};

		coalPlant = new GenericCrafter("boiler") {{
			requirements(Category.power, ItemStack.with(AstraItems.iron, 50, Items.graphite, 20, Items.metaglass, 20));
			scaledHealth = 50f;
			size = 2;
			fogRadius = 2;
			hasLiquids = outputsLiquid = true;
			liquidCapacity = 50f;

			consumeItem(Items.coal, 1);
			consumeLiquid(Liquids.water, 0.3f);
			craftTime = 75f;
			outputLiquid = new LiquidStack(AstraFluids.steam, 0.3f);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(Liquids.water),
				new DrawBubbles(AstraPal.waterBubble) {{
					sides = 10;
					radius = 1f;
					amount = 10;
				}},
				new DrawLiquidTile(AstraFluids.steam),
				new DrawDefault()
			);
		}};

		steamTurbine = new ConsumeGenerator("steam-turbine") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.iron, 60,
				Items.copper, 80,
				Items.metaglass, 40,
				Items.graphite, 25
			));
			scaledHealth = 45f;
			size = 3;
			fogRadius = 3;
			hasLiquids = true;

			consumeLiquid(AstraFluids.steam, 8f / 60f);
			powerProduction = 4.5f;

			explosionShake = 1f;

			drawer = new DrawMultiIntegrated(4,
				new DrawBlurSpin("-rotator", 6f),
				new DrawRegion("-edge"),
				new DrawEmitSmoke() {{
					color = AstraFluids.steam.color;
					particles = 20;
					particleRad = 12f;
					rotateScl = 1.5f;
					layer = -1;
					particleInterp = new Interp.PowOut(2);
				}},
				new DrawRegion("-top")
			);
		}};

		exothermicReactor = new ConsumeGenerator("exothermic-reactor") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.iron, 100,
				Items.copper, 125,
				Items.metaglass, 75,
				Items.graphite, 90,
				Items.titanium, 40
			));
			buildCostMultiplier = 1.2f;
			scaledHealth = 50f;
			size = 3;
			fogRadius = 3;
			hasLiquids = true;
			liquidCapacity = 60f;

			consumeItem(AstraItems.lithium);
			consumeLiquid(Liquids.water, 0.6f);
			itemDuration = 80f;
			powerProduction = 11f;
			outputLiquid = new LiquidStack(Liquids.hydrogen, 0.2f);

			explodeOnFull = true;
			explosionShake = 2f;
			explosionScorchSize = 3;
			explosionFireballs = 8;
			explosionIgnitionChance = 0.5f;
			explosionPuddleLiquid = Liquids.water;

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(Liquids.water),
				new DrawFlame(AstraItems.lithium.color) {{ flameRadiusScl = 4f; flameRadius = 2f; flameRadiusIn = 1f; flameRadiusMag = 1f; flameRadiusInMag = 0.5f; }},
				new DrawDefault(),
				new DrawTopHeat() {{ alphaMag = 0.6f; alphaScl = 9f; maxAlpha = 0.5f; }}
			);
		}};

		repulsionGenerator = new StartupGenerator("repulsion-generator") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.iron, 120,
				Items.copper, 150,
				AstraItems.magnetite, 100,
				Items.silicon, 125,
				AstraItems.lithium, 75
			));
			buildCostMultiplier = 1.2f;
			scaledHealth = 50f;
			size = 3;
			fogRadius = 3;
			hasPower = consumesPower = true;
			baseExplosiveness = 1f;

			consumePower(3f);
			consumeLiquidsMulti(1f / 12f, Liquids.hydrogen, AstraFluids.helium);
			powerProduction = 16f;

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(),
				new DrawRegion("-mid"),
				new DrawPistons() {{ lenOffset = 0f; sideOffset = Mathf.PI * 2f; sinOffset = 0f; sinScl = 4f; sinMag = 2.25f; }},
				new DrawRegion("-rotator") {{ rotateSpeed = -45f / (4 * Mathf.PI); rotation = -45f; }},
				new DrawDefault()
			);
		}};

		geothermalPlant = new AttributeCrafter("geothermal-plant") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.steel, 125,
				Items.metaglass, 100,
				Items.graphite, 140,
				Items.silicon, 100,
				AstraItems.lithium, 60
			));
			scaledHealth = 55f;
			size = 3;
			fogRadius = 3;
			floating = true;
			liquidCapacity = 100f;

			consumeLiquid(Liquids.water, 35f / 60f);
			baseEfficiency = 0f;
			minEfficiency = 0.1f;
			boostScale = 0.225f;
			maxBoost = 2f;
			scaleLiquidConsumption = true;
			outputLiquid = new LiquidStack(AstraFluids.steam, 35f / 60f);

			drawer = new DrawMultiIntegrated(new DrawTopHeat() {{ alphaMag = 0.6f; alphaScl = 12f; maxAlpha = 0.5f; }});
			updateEffect = Fx.redgeneratespark;
			updateEffectChance = 0.015f;
		}};

		oilPlant = new GenericCrafter("oil-plant") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.steel, 150,
				Items.metaglass, 125,
				Items.graphite, 120,
				Items.plastanium, 100,
				AstraItems.lithium, 75
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 60f;
			size = 3;
			fogRadius = 3;
			hasLiquids = outputsLiquid = true;
			liquidCapacity = 120f;

			consumePower(2.8f);
			consumeLiquids(LiquidStack.with(Liquids.water, 5f / 6f, Liquids.oil, 0.45f));
			outputLiquid = new LiquidStack(AstraFluids.steam, 5f / 6f);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(Liquids.water),
				new DrawBubbles(AstraPal.waterBubble) {{
					amount = 25;
					sides = 10;
					radius = 2f;
					spread = 5f;
				}},
				new DrawLiquidTile(AstraFluids.steam),
				new DrawDefault(),
				new DrawTopHeat() {{ alphaMag = 0.6f; alphaScl = 12f; }},
				new DrawGlowRegion()
			);
		}};

		steamEngine = new ConsumeGenerator("steam-engine") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.steel, 120,
				Items.copper, 160,
				AstraItems.magnetite, 100,
				Items.plastanium, 90,
				Items.metaglass, 150
			));
			buildCostMultiplier = 1.4f;
			scaledHealth = 60f;
			size = 4;
			fogRadius = 4;
			hasLiquids = true;
			liquidCapacity = 30f;

			consumeLiquid(AstraFluids.steam, 0.75f);
			powerProduction = 31f;
			warmupSpeed = 0.01f;

			explosionShake = 3f;
			ambientSound = Sounds.loopMachine;

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawBlurSpin("-rotator", 6f) {{ blurThresh = 0.95f; }},
				new DrawEmitSmoke() {{
					color = AstraFluids.steam.color;
					particles = 30;
					particleRad = 12f;
					particleSize = 2.5f;
					rotateScl = 0.3f;
					layer = -1;
					particleInterp = new Interp.PowOut(2);
				}},
				new DrawDefault(),
				new DrawPistons() {{ sinOffset = Mathf.PI * 2f; sinScl = 4f; sinMag = 1f; }}
				// new DrawTopHeat() {{ alphaScl = 20f; alphaMag = 0.5f; maxAlpha = 0.5f; }},
				// new DrawGlowRegion() {{ alpha = 0.6f; }}
			);
		}};

		crystalReactor = new ScaledConsumeGenerator("crystal-generator") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.steel, 175,
				Items.copper, 210,
				Items.thorium, 120,
				Items.phaseFabric, 50,
				Items.plastanium, 150,
				Items.silicon, 190
			));
			buildCostMultiplier = 1.5f;
			scaledHealth = 65f;
			size = 3;
			fogRadius = 3;
			itemCapacity = 30;
			flags = EnumSet.of(BlockFlag.reactor, BlockFlag.generator);

			consumeItem(targetItem = AstraItems.crystals);
			itemDuration = 1200f;
			powerProduction = 1.25f;

			explosionRadius = 5;
			explosionDamage = 500;
			explosionScorchSize = 3;
			explodeSound = Sounds.blockExplodeElectricBig;

			drawer = new DrawMultiIntegrated(1,
				new DrawCrystal(),
				new DrawTopHeat() {{ alphaMag = 0.6f; alphaScl = 9f; maxAlpha = 0.4f; }},
				new DrawGlowRegion() {{ alpha = 0.5f; }}
			);
		}};

		fissionReactor = new FissionReactor("fission-reactor") {{
			requirements(Category.power, ItemStack.with(
				Items.tungsten, 250,
				Items.surgeAlloy, 200,
				AstraItems.vanadium, 240,
				AstraItems.crystaglass, 180,
				Items.lead, 400,
				Items.silicon, 220
			));
			buildCostMultiplier = 1.7f;
			scaledHealth = 65f;
			armor = 2f;
			size = 4;
			fogRadius = 4;
			hasPower = true;
			hasLiquids = outputsLiquid = true;
			itemCapacity = 20;
			liquidCapacity = 450f;

			consumeItem(hazardItem = AstraItems.nuclearRod);
			consumeLiquid(Liquids.water, 8f / 3f);
			consumePower(5.2f);
			craftTime = 480f;
			outputLiquid = new LiquidStack(AstraFluids.steam, 8f / 3f);

			coolantCapacity = 120f;
			coolantThreshhold = 80f;
			heating = 0.003f;
			coolantPower = 0.04f;
			maxCoolantConsumption = 0.75f;
			noRemoveThreshold = 0.6f;

			explosionRadius = 30;
			explosionDamage = 10000;
			explosionShake = 10f;
			explosionScorchSize = 9;
			explosionIgnitionChance = 0.6f;
			explosionFireballs = 20;

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(Liquids.water),
				new DrawLiquidTile(AstraFluids.steam),
				new DrawGlowRegion("-glow") {{ color = Color.cyan; glowIntensity = 0.3f; layer = Layer.block; }},
				new DrawDefault()
			);
			ambientSound = Sounds.loopHum;
			explodeEffect = Fx.impactReactorExplosion;
		}};

		fusionReactor = new FusionReactor("fusion-reactor") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.astranium, 300,
				Items.surgeAlloy, 220,
				AstraItems.neodymium, 240,
				AstraItems.crystaglass, 350,
				Items.graphite, 400,
				AstraItems.lithium, 260
			));
			buildCostMultiplier = 2f;
			scaledHealth = 70f;
			armor = 4f;
			size = 5;
			fogRadius = 5;
			hasItems = false;
			liquidCapacity = 200f;

			consumeLiquid(AstraFluids.plasma, 5f / 6f);
			consumePower(125f / 6f);
			powerProduction = 250f;
			byproductLiquid = new LiquidStack(AstraFluids.helium, 5f / 12f);
			byproductPoisoning = 0.65f;
			warmupSpeed = 1f / 1200f;

			coolantCapacity = 60f;
			coolantConsumption = 0.35f;

			explosionMinWarmup = 0.6f;
			explosionRadius = 6;
			explosionDamage = 1000;
			explodeEffect = Fx.titanExplosion;

			ambientSound = Sounds.loopMalign;
			ambientSoundVolume = 0.5f;

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(AstraFluids.plasma),
				new DrawRegion("-mid"),
				new DrawLiquidTile(AstraFluids.helium),
				new DrawPlasma(),
				new DrawDefault(),
				new DrawGlowRegion() {{ color = AstraFluids.plasma.color; }}
			);
		}};

		// region POWER MODULES

		thermalSink = new HeatsinkBlockModule("module-thermal-sink") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.iron, 75,
				Items.copper, 100,
				Items.graphite, 80,
				Items.plastanium, 50
			));
			size = 2;
			fogRadius = 2;

			heatConduction = 0.005f;
			heatDecay = 1f / 2700f;
			heatOutput = 10f;

			drawer = new DrawMultiIntegrated(new DrawHeatOutput());
		}};

		coolantPump = new CoolantBlockModule("module-coolant-pump") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.steel, 80,
				Items.metaglass, 100,
				AstraItems.magnetite, 60,
				Items.titanium, 70
			));
			size = 2;
			fogRadius = 2;
			liquidCapacity = 50f;

			warmupSpeed = 1f / 330f;
			consumeLiquid(Liquids.cryofluid, 0.3f);
			consumePower(1.3f);
			coolantProduction = 0.4f;

			drawer = new DrawMultiIntegrated(2,
				new DrawLiquidRegion(Liquids.cryofluid),
				new DrawVerticalPump() {{ suffix = "-rotator"; maxScale = 1.1f; cycleTime = 120f; downTime = 0.5f; }},
				// new DrawRegion("-rotator", 1, true),
				new DrawSideRegion()
			);
		}};

		nuclearSteamTower = new GeneratorBlockModule("module-steam-tower") {{
			requirements(Category.power, ItemStack.with(
				AstraItems.steel, 140,
				AstraItems.crystaglass, 90,
				Items.plastanium, 120,
				Items.surgeAlloy, 75,
				AstraItems.neodymium, 50
			));
			size = 3;
			fogRadius = 3;
			scaledHealth = 125f;
			targetBlockType = fissionReactor;

			consumeLiquid(AstraFluids.steam, 2.6f);
			powerProduction = 135f;

			drawer = new DrawMultiIntegrated(new DrawEmitSmoke() {{
				color = Color.valueOf("e9e9e9");
				alpha = 0.6f;
				particles = 15;
				particleLife = 150f;
				particleRad = 6f;
				particleSize = 3f;
				addSizeMult = 0.6f;
			}});
		}};

		heliumPump = new CoolantBlockModule("module-helium-pump") {{
			requirements(Category.power, BuildVisibility.hidden, ItemStack.with(
				Items.tungsten, 90,
				Items.metaglass, 150,
				AstraItems.magnetite, 80,
				Items.phaseFabric, 75
			));
			size = 2;
			fogRadius = 2;
			liquidCapacity = 60f;
			targetBlockType = fissionReactor;

			warmupSpeed = 1f / 150f;
			consumeLiquid(AstraFluids.helium, 0.4f);
			consumePower(2.1f);
			coolantProduction = 0.8f;

			drawer = new DrawMultiIntegrated(2,
				new DrawLiquidRegion(AstraFluids.helium),
				new DrawRegion("-rotator", 1, true),
				new DrawSideRegion()
			);
		}};

		heliumDiverter = new ExtractorBlockModule("module-helium-diverter") {{
			requirements(Category.power, ItemStack.with(
				Items.tungsten, 80,
				AstraItems.crystaglass, 90,
				Items.silicon, 120,
				AstraItems.magnetite, 100
			));
			size = 2;
			fogRadius = 2;
			liquidCapacity = 40f;
			targetBlockType = fusionReactor;

			extractLiquid = new LiquidStack(AstraFluids.helium, 0.3f);

			drawer = new DrawMulti(
				new DrawRegion("-bottom"),
				new DrawLiquidTile(AstraFluids.helium),
				new DrawRegion("-rotator", 5, true),
				new DrawDefault(),
				new DrawSideRegion() { @Override public TextureRegion[] icons(Block block) { return new TextureRegion[0]; }},
				new DrawRegion("-top")
			);
		}};

		hydrogenBreeder = new CrafterBlockModule("module-tritium-breeder") {{
			requirements(Category.power, ItemStack.with(
				Items.tungsten, 95,
				AstraItems.crystaglass, 100,
				Items.plastanium, 75,
				Items.phaseFabric, 60
			));
			size = 2;
			fogRadius = 2;
			liquidCapacity = 30f;
			targetBlockType = fusionReactor;

			consumeItem(AstraItems.lithium, 2);
			consumePower(1.8f);
			craftTime = 300f;
			outputLiquid = new LiquidStack(Liquids.hydrogen, 0.3f);
			byproductLiquid = new LiquidStack(AstraFluids.helium, 0.15f);

			drawer = new DrawMultiIntegrated(new DrawSideRegion(), new DrawGlowRegion());
		}};

		// region DRILLS

		compactDrill = new MultiCoolantDrill("compact-drill") {{
			requirements(Category.production, ItemStack.with(AstraItems.hematite, 14, Items.lead, 6));
			researchCostMultiplier = 0.1f;
			size = 2;
			fogRadius = 2;

			liquidBoostIntensity = 1.4f;
			consumeLiquidBoosts(0.04f, Liquids.water, 1.4f, AstraFluids.ferrofluid, 1.6f);
			drillTime = 500;
			tier = 2;
			hardnessDrillMultiplier = 75f;
		}};

		ironDrill = new MultiCoolantDrill("iron-drill") {{
			requirements(Category.production, ItemStack.with(AstraItems.iron, 25, Items.copper, 30, Items.graphite, 20));
			size = 3;
			fogRadius = 3;
			hasPower = true;
			liquidCapacity = 7.5f;

			liquidBoostIntensity = 1.5f;
			consumePower(0.55f);
			consumeLiquidBoosts(0.07f, Liquids.water, 1.5f, AstraFluids.ferrofluid, 1.75f);
			drillTime = 360;
			tier = 3;
			hardnessDrillMultiplier = 65f;
			drillMultipliers.put(AstraItems.lithium, 0.6f);

			rotateSpeed = 3f;
			updateEffect = Fx.pulverizeMedium;
			drillEffect = Fx.mineBig;
		}};

		augerDrill = new MultiCoolantDrill("auger-drill") {{
			requirements(Category.production, ItemStack.with(
				AstraItems.steel, 40,
				AstraItems.magnetite, 30,
				Items.graphite, 45,
				Items.titanium, 35
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 55f;
			size = 3;
			fogRadius = 3;
			hasPower = true;
			itemCapacity = 20;
			liquidCapacity = 10f;

			liquidBoostIntensity = 1.6f;
			consumePower(1.2f);
			consumeLiquidBoosts(0.1f, Liquids.water, 1.6f, AstraFluids.ferrofluid, 1.95f);
			drillTime = 240;
			tier = 4;
			hardnessDrillMultiplier = 55f;
			drillMultipliers.put(AstraItems.lithium, 0.7f);

			rotateSpeed = 4.5f;
			drawRim = true;
			updateEffect = Fx.pulverizeMedium;
			updateEffectChance = 0.03f;
			drillEffect = Fx.mineBig;
		}};

		plasmaDrill = new PlasmaDrill("plasma-drill") {{
			requirements(Category.production, ItemStack.with(
				AstraItems.steel, 60,
				AstraItems.magnetite, 50,
				AstraItems.vanadium, 55,
				AstraItems.lithium, 65,
				Items.silicon, 70
			));
			buildCostMultiplier = 1.5f;
			scaledHealth = 60f;
			size = 4;
			fogRadius = 4;
			hasPower = true;
			itemCapacity = 30;
			liquidCapacity = 15f;

			warmupSpeed = 0.008f;
			liquidBoostIntensity = 1.65f;
			consumePower(4f);
			consumeLiquid(AstraFluids.plasma, 0.06f);
			consumeLiquidBoosts(0.14f, Liquids.water, 1.65f, AstraFluids.ferrofluid, 2.05f);
			drillTime = 200;
			tier = 5;
			hardnessDrillMultiplier = 45f;
			drillMultipliers.put(AstraItems.lithium, 0.8f);
			drillMultipliers.put(AstraItems.neodymium, 0.75f);

			rotateSpeed = 6f;
			drawRim = true;
			heatColor = AstraPal.plasmaGlowBlue;
			updateEffect = AstraFx.pulverizePurple;
			updateEffectChance = 0.03f;
			drillEffect = Fx.mineHuge;
		}};

		excavationDrill = new PlasmaDrill("excavation-drill") {{
			requirements(Category.production, ItemStack.with(
				AstraItems.astranium, 80,
				AstraItems.neodymium, 70,
				Items.plastanium, 95,
				Items.surgeAlloy, 100,
				AstraItems.crystals, 85,
				AstraItems.aerogel, 70
			));
			buildCostMultiplier = 1.9f;
			scaledHealth = 65f;
			size = 5;
			fogRadius = 5;
			hasPower = true;
			itemCapacity = 40;
			liquidCapacity = 20f;

			warmupSpeed = 0.005f;
			liquidBoostIntensity = 1.7f;
			consumePower(9f);
			consumeLiquid(AstraFluids.plasma, 0.15f);
			consumeLiquidBoosts(0.18f, Liquids.water, 1.7f, AstraFluids.ferrofluid, 2.2f);
			drillTime = 175;
			tier = 5;
			hardnessDrillMultiplier = 35f;
			drillMultipliers.put(AstraItems.lithium, 0.9f);

			rotateSpeed = 7f;
			drawRim = true;
			heatColor = AstraPal.plasmaGlowBlue;
			updateEffect = AstraFx.pulverizePurple;
			updateEffectChance = 0.05f;
			drillEffect = Fx.mineHuge;
		}};

		compactBore = new WallDrill("compact-bore") {{
			requirements(Category.production, ItemStack.with(AstraItems.hematite, 18, Items.lead, 8));
			researchCostMultiplier = 0.1f;
			size = 2;
			fogRadius = 2;
			liquidCapacity = 7.5f;

			liquidBoostIntensity = 1.8f;
			consumeLiquidBoosts(0.05f, Liquids.water, 1.8f, AstraFluids.ferrofluid, 3f);
			drillTime = 200f;
			tier = 2;
			hardnessDrillMultiplier = 50f;

			rotateSpeed = 2f;
			ambientSound = Sounds.loopDrill;
			ambientSoundVolume = 0.05f;
			updateEffectChance = 0.01f;
		}};

		ironBore = new WallDrill("iron-bore") {{
			requirements(Category.production, ItemStack.with(AstraItems.iron, 35, Items.silicon, 20, Items.graphite, 25));
			buildCostMultiplier = 1.2f;
			size = 2;
			fogRadius = 2;
			scaledHealth = 50f;
			hasPower = true;
			liquidCapacity = 10f;

			liquidBoostIntensity = 2f;
			consumePower(0.65f);
			consumeLiquidBoosts(0.075f, Liquids.water, 2f, AstraFluids.ferrofluid, 3.25f);
			drillTime = 135f;
			tier = 3;
			hardnessDrillMultiplier = 30f;

			rotateSpeed = 3f;
			ambientSound = Sounds.loopDrill;
			ambientSoundVolume = 0.075f;
			updateEffectChance = 0.015f;
		}};

		laserBore = new LaserBore("lazer-bore") {{
			requirements(Category.production, ItemStack.with(
				AstraItems.steel, 50,
				AstraItems.lithium, 40,
				Items.metaglass, 60,
				Items.silicon, 55
			));
			buildCostMultiplier = 1.5f;
			scaledHealth = 55f;
			size = 3;
			fogRadius = 4;
			itemCapacity = 20;
			liquidCapacity = 15f;

			optionalBoostIntensity = 2.65f;
			consumePower(2.1f);
			consumeLiquid(AstraFluids.plasma, 0.08f).boost();
			drillTime = 100f;
			tier = 4;
			range = 4;
			hardnessMult = 0.2f;

			boostHeatColor = AstraFluids.plasma.color;
		}};

		pulseBore = new LaserBore("pulse-bore") {{
			requirements(Category.production, ItemStack.with(
				AstraItems.astranium, 75,
				Items.surgeAlloy, 80,
				AstraItems.crystaglass, 70,
				Items.silicon, 90,
				AstraItems.neodymium, 60
			));
			buildCostMultiplier = 1.9f;
			scaledHealth = 60f;
			size = 4;
			fogRadius = 5;
			itemCapacity = 30;
			liquidCapacity = 20f;

			optionalBoostIntensity = 2.6f;
			consumePower(6.2f);
			consumeLiquid(AstraFluids.plasma, 0.12f);
			consumeLiquid(Liquids.cryofluid, 0.22f).boost();
			drillTime = 40f;
			tier = 5;
			range = 6;
			hardnessMult = 0.1f;

			heatColor = AstraFluids.plasma.color;
			boostHeatColor = Liquids.cryofluid.color;
		}};

		frackingDrill = new DrawFracker("fracker-drill") {{
			requirements(Category.production, ItemStack.with(
				AstraItems.steel, 100,
				Items.graphite, 160,
				AstraItems.magnetite, 125,
				Items.metaglass, 150,
				Items.titanium, 140
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 60f;
			size = 3;
			fogRadius = 3;
			itemCapacity = 20;
			liquidCapacity = 60f;

			attribute = Attribute.oil;
			baseEfficiency = 0f;
			consumeItem(Items.sand, 6);
			consumePower(3.8f);
			consumeLiquid(Liquids.water, 0.25f);
			itemUseTime = 300f;
			result = Liquids.oil;
			pumpAmount = 0.35f;

			drawer = new DrawMultiIntegrated(2,
				new DrawLiquidRegion(Liquids.oil),
				new DrawVerticalPump() {{
					maxScale = 1.2f;
					cycleTime = 300f;
					rotate = false;
					downTime = 0.25f;
				}}
			);
			consumeEffect = new MultiEffect(Fx.mineImpact, AstraFx.oilSmoke, Fx.shockwave);
		}};

		// region WALLS

		hematiteWall = new Wall("hematite-wall") {{
			requirements(Category.defense, ItemStack.with(AstraItems.hematite, 6));
			researchCostMultiplier = 0.1f;
			health = 90 * 4;
			fogRadius = 2;
		}};

		hematiteWallLarge = new Wall("hematite-wall-large") {{
			requirements(Category.defense, ItemStack.mult(hematiteWall.requirements, 4));
			researchCostMultiplier = 0.5f;
			health = 90 * 16;
			size = 2;
			fogRadius = 2;
		}};

		ironWall = new Wall("iron-wall") {{
			requirements(Category.defense, ItemStack.with(AstraItems.iron, 6));
			health = 120 * 4;
			armor = 2f;
			fogRadius = 2;
		}};

		ironWallLarge = new Wall("iron-wall-large") {{
			requirements(Category.defense, ItemStack.mult(ironWall.requirements, 4));
			health = 120 * 16;
			armor = 2f;
			size = 2;
			fogRadius = 2;
		}};

		ironDoor = new AutoDoor("iron-door") {{
			requirements(Category.defense, ItemStack.with(AstraItems.iron, 20, Items.silicon, 10));
			buildCostMultiplier *= 1.2f;
			health = 115 * 16;
			armor = 2f;
			size = 2;
			fogRadius = 2;
		}};

		platedTitaniumWall = new Wall("plated-titanium-wall") {{
			requirements(Category.defense, ItemStack.with(Items.titanium, 6, Items.graphite, 2));
			buildCostMultiplier *= 0.8f;
			health = 160 * 4;
			armor = 4f;
			fogRadius = 2;
		}};

		platedTitaniumWallLarge = new Wall("plated-titanium-wall-large") {{
			requirements(Category.defense, ItemStack.mult(platedTitaniumWall.requirements, 4));
			buildCostMultiplier *= 0.8f;
			health = 160 * 16;
			armor = 4f;
			size = 2;
			fogRadius = 2;
		}};

		platedPlastaniumWall = new Wall("plated-plastanium-wall") {{
			requirements(Category.defense, ItemStack.with(Items.plastanium, 6, Items.metaglass, 4));
			health = 175 * 4;
			armor = 2f;
			fogRadius = 2;

			insulated = true;
			absorbLasers = true;
		}};

		platedPlastaniumWallLarge = new Wall("plated-plastanium-wall-large") {{
			requirements(Category.defense, ItemStack.mult(platedPlastaniumWall.requirements, 4));
			health = 175 * 16;
			armor = 2f;
			size = 2;
			fogRadius = 2;

			insulated = true;
			absorbLasers = true;
		}};

		steelWall = new Wall("steel-wall") {{
			requirements(Category.defense, ItemStack.with(AstraItems.steel, 8));
			health = 220 * 4;
			armor = 8f;
			fogRadius = 2;
		}};

		steelWallLarge = new Wall("steel-wall-large") {{
			requirements(Category.defense, ItemStack.mult(steelWall.requirements, 4));
			health = 220 * 16;
			armor = 8f;
			size = 2;
			fogRadius = 2;
		}};

		platedThoriumWall = new EffectWall("plated-thorium-wall") {{
			requirements(Category.defense, ItemStack.with(Items.thorium, 6, AstraItems.crystals, 2));
			health = 205 * 4;
			armor = 6f;
			fogRadius = 2;

			effectRange = 12f;
			effectStrength = 4f;
			statusEffect = AstraStatusEffects.irradiated;
			statusEffectTime = 1f * Time.toSeconds;
			effect = build -> {
				Units.nearbyEnemies(build.team, build.x, build.y, effectRange, unit -> {
					unit.damageContinuousPierce(effectStrength / Time.toSeconds);
					unit.apply(statusEffect, statusEffectTime);
				});
			};

			effectColor = Color.purple;
			effectAlpha = 0.1f;
			lightAlpha = 0.75f;
			effectStat = Stat.damage;
			effectUnit = StatUnit.perSecond;
		}};

		platedThoriumWallLarge = new EffectWall("plated-thorium-wall-large") {{
			requirements(Category.defense, ItemStack.mult(platedThoriumWall.requirements, 4));
			health = 205 * 16;
			armor = 6f;
			size = 2;
			fogRadius = 2;

			effectRange = 24f;
			effectStrength = 16f;
			statusEffect = AstraStatusEffects.irradiated;
			statusEffectTime = 2f * Time.toSeconds;
			effect = build -> {
				Units.nearbyEnemies(build.team, build.x, build.y, effectRange, unit -> {
					unit.damageContinuousPierce(effectStrength / Time.toSeconds);
					unit.apply(statusEffect, statusEffectTime);
				});
			};

			effectColor = Color.purple;
			effectAlpha = 0.1f;
			lightAlpha = 0.75f;
			effectStat = Stat.damage;
			effectUnit = StatUnit.perSecond;
		}};

		platedSurgeWall = new Wall("plated-surge-wall") {{
			requirements(Category.defense, ItemStack.with(Items.surgeAlloy, 8, AstraItems.lithium, 6));
			health = 280 * 4;
			armor = 16f;
			fogRadius = 2;

			lightningChance = 0.075f;
			lightningDamage = 45f;
		}};

		platedSurgeWallLarge = new Wall("plated-surge-wall-large") {{
			requirements(Category.defense, ItemStack.mult(platedSurgeWall.requirements, 4));
			health = 280 * 16;
			armor = 16f;
			size = 2;
			fogRadius = 2;

			lightningChance = 0.075f;
			lightningDamage = 45f;
		}};

		platedPhaseWall = new Wall("plated-phase-wall") {{
			requirements(Category.defense, ItemStack.with(Items.phaseFabric, 8, AstraItems.magnetite, 6));
			health = 190 * 4;
			armor = 10f;
			fogRadius = 2;

			chanceDeflect = 16f;
			flashHit = true;
		}};

		platedPhaseWallLarge = new Wall("plated-phase-wall-large") {{
			requirements(Category.defense, ItemStack.mult(platedPhaseWall.requirements, 4));
			health = 190 * 16;
			armor = 10f;
			size = 2;
			fogRadius = 2;

			chanceDeflect = 16f;
			flashHit = true;
		}};

		phaseDoor = new PhaseDoor("phase-door") {{
			requirements(Category.defense, ItemStack.with(Items.phaseFabric, 32, AstraItems.vanadium, 20));
			health = 185 * 16;
			armor = 10f;
			size = 2;
			fogRadius = 2;

			chanceDeflect = 12f;
			flashHit = true;
			triggerMargin = 14f;
		}};

		aerotechWall = new ProjectorWall("aerotech-wall", 1.6f) {{
			requirements(Category.defense, ItemStack.with(AstraItems.aerogel, 8, Items.silicon, 6, AstraItems.crystaglass, 5));
			health = 210 * 4;
			armor = 12f;
			fogRadius = 3;

			consumePower(0.2f);
			shieldHealth = 150f;
			breakCooldown = 25f * Time.toSeconds;
			regenSpeed = 0.25f;
			flashHit = true;
			absorbLightning = absorbLasers = true;
		}};

		aerotechWallLarge = new ProjectorWall("aerotech-wall-large", 3.2f) {{
			requirements(Category.defense, ItemStack.mult(aerotechWall.requirements, 4));
			health = 210 * 16;
			armor = 12f;
			size = 2;
			fogRadius = 4;

			consumePower(1f);
			shieldHealth = 600f;
			breakCooldown = 30f * Time.toSeconds;
			regenSpeed = 1f;
			flashHit = true;
			absorbLightning = absorbLasers = true;
		}};

		astraniumWall = new EffectWall("astranium-wall") {{
			requirements(Category.defense, ItemStack.with(AstraItems.astranium, 8, AstraItems.crystals, 6, AstraItems.neodymium, 5));
			health = 360 * 4;
			armor = 25f;
			fogRadius = 2;

			effectRange = 24f;
			effectStrength = 50f;
			effect = build -> {
				Seq<Bullet> bullets = Groups.bullet.intersect(build.x - effectRange, build.y - effectRange, effectRange * 2, effectRange * 2);
				for (Bullet bullet : bullets) {
					if (bullet.team != build.team && bullet.type.hittable) {
						bullet.vel.setAngle(Angles.moveToward(bullet.rotation(), bullet.angleTo(build), effectStrength * Time.delta / 60f));
					}
				}
			};

			effectColor = AstraItems.astranium.color;
			lightAlpha = 0.6f;
			effectStat = AstraStat.magneticStrength;
			effectUnit = StatUnit.percent;
		}};

		astraniumWallLarge = new EffectWall("astranium-wall-large") {{
			requirements(Category.defense, ItemStack.mult(astraniumWall.requirements, 4));
			health = 360 * 16;
			armor = 25f;
			size = 2;
			fogRadius = 2;

			effectRange = 40f;
			effectStrength = 150f;
			effect = build -> {
				Seq<Bullet> bullets = Groups.bullet.intersect(build.x - effectRange, build.y - effectRange, effectRange * 2, effectRange * 2);
				for (Bullet bullet : bullets) {
					if (bullet.team != build.team && bullet.type.hittable) {
						bullet.vel.setAngle(Angles.moveToward(bullet.rotation(), bullet.angleTo(build), effectStrength * Time.delta / 60f));
					}
				}
			};

			effectColor = AstraItems.astranium.color;
			lightAlpha = 0.6f;
			effectStat = AstraStat.magneticStrength;
			effectUnit = StatUnit.percent;
		}};

		// region TRANSPORT

		hematiteConveyor = new Conveyor("hematite-conveyor") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.hematite, 1));
			researchCost = ItemStack.with(AstraItems.hematite, 8);
			health = 40;
			fogRadius = 1;
			speed = 0.05f;
			displayedSpeed = 7f;
		}};

		ironConveyor = new Conveyor("iron-conveyor") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.iron, 1, Items.lead, 1));
			buildCostMultiplier = 1.2f;
			health = 60;
			fogRadius = 1;
			speed = 0.1f;
			displayedSpeed = 14f;
			buildCostMultiplier = 1.5f;
		}};

		durasteelConveyor = new Conveyor("durasteel-conveyor") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.steel, 1, AstraItems.magnetite, 1, Items.titanium, 1));
			buildCostMultiplier = 1.5f;
			health = 180;
			fogRadius = 1;
			speed = 0.15f;
			displayedSpeed = 21f;
		}};

		platedSteelConveyor = new ArmoredConveyor("plated-conveyor") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.steel, 1, Items.thorium, 1, Items.graphite, 2));
			buildCostMultiplier = 1.8f;
			health = 300;
			armor = 2f;
			fogRadius = 1;
			speed = 0.15f;
			displayedSpeed = 21f;
			buildCostMultiplier = 1.5f;
		}};

		bulkConveyor = new StackConveyor("bulk-conveyor") {{
			requirements(Category.distribution, ItemStack.with(Items.plastanium, 1, Items.metaglass, 1, Items.silicon, 1));
			buildCostMultiplier = 2f;
			health = 140;
			armor = 1f;
			fogRadius = 1;
			speed = 0.07f;
			itemCapacity = 10;
		}};

		surgeBulkConveyor = new RailConveyor("surge-bulk-conveyor") {{
			requirements(Category.distribution, ItemStack.with(Items.surgeAlloy, 1, AstraItems.magnetite, 2, AstraItems.lithium, 2));
			buildCostMultiplier = 3f;
			health = 340;
			armor = 3f;
			fogRadius = 1;
			speed = 0.08f;
			itemCapacity = 20;
			floating = true;
		}};

		// region DISTRIBUTION

		hematiteJunction = new Junction("hematite-junction") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.hematite, 2));
			researchCostMultiplier = 0.1f;
			health = 50;
			fogRadius = 1;
			buildCostMultiplier = 3f;
			speed = 16f;
			capacity = 4;

			((Conveyor)hematiteConveyor).junctionReplacement = this;
		}};

		hematiteRouter = new Router("hematite-router") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.hematite, 3));
			researchCostMultiplier = 0.1f;
			health = 50;
			fogRadius = 1;
			buildCostMultiplier = 3f;
		}};

		ironJunction = new Junction("iron-junction") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.iron, 2));
			health = 70;
			armor = 1f;
			fogRadius = 1;
			buildCostMultiplier = 3f;
			speed = 12f;
			capacity = 4;

			((Conveyor)ironConveyor).junctionReplacement = this;
		}};

		ironBridge = new AstraItemBridge("iron-bridge") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.iron, 6, Items.lead, 6));
			health = 70;
			armor = 1f;
			fogRadius = 2;
			fadeIn = moveArrows = false;
			range = 4;
			speed = 40f;
			bufferCapacity = 14;
			noAcceptDisabled = true;

			arrowSpacing = 6f;
			bridgeWidth = 8f;
			((Conveyor)hematiteConveyor).bridgeReplacement = this;
			((Conveyor)ironConveyor).bridgeReplacement = this;
		}};

		ironRouter = new Router("iron-router") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.iron, 3));
			health = 100;
			armor = 1f;
			fogRadius = 2;
			buildCostMultiplier = 3f;
		}};

		ironDistributor = new Router("iron-distributor") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.iron, 10));
			health = 300;
			size = 2;
			fogRadius = 2;
			buildCostMultiplier = 2f;
			itemCapacity = 4;
		}};

		ironOverflowGate = new OverflowGate("iron-overflow-gate") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.iron, 2, Items.lead, 2));
			health = 70;
			armor = 1f;
			fogRadius = 2;
			buildCostMultiplier = 2f;
		}};

		ironUnderflowGate = new OverflowGate("iron-underflow-gate") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.iron, 2, Items.lead, 2));
			health = 70;
			armor = 1f;
			fogRadius = 2;
			buildCostMultiplier = 2f;
			invert = true;
		}};

		ironSorter = new Sorter("iron-sorter") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.iron, 2, Items.copper, 3));
			health = 70;
			armor = 1f;
			fogRadius = 2;
			buildCostMultiplier = 3f;
		}};

		invertedIronSorter = new Sorter("inverted-iron-sorter") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.iron, 2, Items.copper, 3));
			health = 70;
			armor = 1f;
			fogRadius = 2;
			buildCostMultiplier = 3f;
			invert = true;
		}};

		ironUnloader = new AstraDirectionalUnloader("iron-unloader") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.iron, 20, Items.silicon, 15));
			health = 100;
			armor = 1f;
		}};

		platedJunction = new Junction("plated-junction") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.steel, 2, Items.thorium, 2, Items.graphite, 4));
			buildCostMultiplier = 1.5f;
			health = 320;
			armor = 2f;
			fogRadius = 1;
			speed = 8f;
			capacity = 8;

			((Conveyor)durasteelConveyor).junctionReplacement = this;
			((Conveyor)platedSteelConveyor).junctionReplacement = this;
		}};

		platedBridge = new AstraItemBridge("plated-bridge") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.steel, 8, Items.thorium, 6, Items.plastanium, 4));
			buildCostMultiplier = 1.5f;
			health = 335;
			armor = 2f;
			fogRadius = 2;
			fadeIn = moveArrows = false;
			range = 7;
			speed = 25f;
			bufferSpeed = 2f;
			itemCapacity = 20;
			bufferCapacity = 22;
			noAcceptDisabled = true;

			arrowSpacing = 6f;
			bridgeWidth = 8f;

			((Conveyor)durasteelConveyor).bridgeReplacement = this;
			((Conveyor)platedSteelConveyor).bridgeReplacement = this;
		}};

		platedRouter = new Router("plated-router") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.steel, 3, Items.thorium, 2, AstraItems.magnetite, 2));
			buildCostMultiplier = 1.5f;
			health = 350;
			armor = 3f;
			fogRadius = 2;
			buildCostMultiplier = 1.8f;
			itemCapacity = 2;
		}};

		platedDistributor = new Router("plated-distributor") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.steel, 10, Items.thorium, 8, AstraItems.magnetite, 6));
			buildCostMultiplier = 1.5f;
			health = 900;
			armor = 4f;
			size = 2;
			fogRadius = 2;
			itemCapacity = 8;
		}};

		platedOverflowGate = new OverflowGate("plated-overflow-gate") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.steel, 2, Items.thorium, 2, Items.plastanium, 1));
			buildCostMultiplier = 1.5f;
			health = 320;
			armor = 2f;
			fogRadius = 2;
			buildCostMultiplier = 2.2f;
			maxConsecutive = 3;
		}};

		platedUnderflowGate = new OverflowGate("plated-underflow-gate") {{
			requirements(Category.distribution, ItemStack.with(AstraItems.steel, 2, Items.thorium, 2, Items.plastanium, 1));
			buildCostMultiplier = 1.5f;
			health = 320;
			armor = 2f;
			fogRadius = 2;
			buildCostMultiplier = 2.2f;
			invert = true;
			maxConsecutive = 3;
		}};

		platedSorter = new Sorter("plated-sorter") {{
			requirements(Category.distribution, ItemStack.with(
				AstraItems.steel, 2,
				Items.thorium, 2,
				Items.silicon, 4,
				AstraItems.magnetite, 2
			));
			buildCostMultiplier = 1.5f;
			health = 320;
			armor = 2f;
			fogRadius = 2;
			buildCostMultiplier = 2f;
			maxConsecutive = 3;
		}};

		invertedPlatedSorter = new Sorter("inverted-plated-sorter") {{
			requirements(Category.distribution, ItemStack.with(
				AstraItems.steel, 2,
				Items.thorium, 2,
				Items.silicon, 4,
				AstraItems.magnetite, 2
			));
			buildCostMultiplier = 1.5f;
			health = 320;
			armor = 2f;
			fogRadius = 2;
			buildCostMultiplier = 2f;
			invert = true;
			maxConsecutive = 3;
		}};

		surgeBulkJunction = new Junction("surge-bulk-junction") {{
			requirements(Category.distribution, ItemStack.with(Items.surgeAlloy, 4, Items.phaseFabric, 2));
			buildCostMultiplier = 3f;
			health = 360;
			armor = 4f;
			fogRadius = 2;
			speed = 0f;
			capacity = 25;

			((RailConveyor)surgeBulkConveyor).junctionReplacement = this;
		}};

		surgeBulkRouter = new StackRouter("surge-bulk-router") {{
			requirements(Category.distribution, ItemStack.with(Items.surgeAlloy, 10, AstraItems.neodymium, 8, Items.silicon, 16));
			buildCostMultiplier = 2.5f;
			health = 680;
			armor = 5f;
			fogRadius = 3;
			itemCapacity = 20;
			speed = 12.5f;
			buildCostMultiplier = 2f;

			hasPower = true;
			consumesPower = true;
			conductivePower = true;
			baseEfficiency = 0f;
			underBullets = true;
			solid = false;
			consumePower(1f / 3f);
		}};

		// region FLUIDS

		compactPump = new Pump("compact-pump") {{
			requirements(Category.liquid, ItemStack.with(AstraItems.hematite, 25, Items.copper, 30, Items.lead, 20));
			size = 2;
			fogRadius = 2;
			liquidCapacity = 40f;

			pumpAmount = 0.08f;

			drawer = new DrawMultiIntegrated(2, new DrawPumpLiquid(), new DrawVerticalPump() {{ cycleTime = 75f; maxScale = 1.25f; }});
			squareSprite = false;
		}};

		turbinePump = new Pump("turbine-pump") {{
			requirements(Category.liquid, ItemStack.with(
				AstraItems.iron, 50,
				Items.titanium, 40,
				Items.metaglass, 60,
				Items.graphite, 35
			));
			buildCostMultiplier = 1.2f;
			scaledHealth = 50f;
			size = 2;
			fogRadius = 2;
			hasPower = true;
			liquidCapacity = 60f;

			consumePower(0.5f);
			pumpAmount = 0.21f;
			liquidPressure = 1.05f;

			drawer = new DrawMultiIntegrated(2, new DrawPumpLiquid(), new DrawVerticalPump() {{ cycleTime = 90f; maxScale = 1.2f; }});
			squareSprite = false;
		}};

		jetstreamPump = new Pump("jetstream-pump") {{
			requirements(Category.liquid, ItemStack.with(
				AstraItems.steel, 70,
				Items.metaglass, 75,
				Items.graphite, 60,
				AstraItems.magnetite, 40,
				Items.thorium, 50
			));
			buildCostMultiplier = 1.5f;
			scaledHealth = 55f;
			armor = 2f;
			size = 3;
			fogRadius = 3;
			hasPower = true;
			liquidCapacity = 80f;

			consumePower(1.4f);
			pumpAmount = 0.24f;
			liquidPressure = 1.1f;

			drawer = new DrawMultiIntegrated(2, new DrawPumpLiquid(), new DrawVerticalPump() {{ cycleTime = 105f; maxScale = 1.2f; }});
			squareSprite = false;
		}};

		tidalPump = new Pump("tidal-pump") {{
			requirements(Category.liquid, ItemStack.with(
				Items.tungsten, 100,
				AstraItems.crystaglass, 120,
				AstraItems.neodymium, 60,
				Items.plastanium, 80,
				Items.graphite, 115,
				Items.surgeAlloy, 90
			));
			buildCostMultiplier = 1.8f;
			scaledHealth = 60f;
			armor = 4f;
			size = 4;
			fogRadius = 4;
			hasPower = true;
			placeableLiquid = true;
			liquidCapacity = 120f;

			consumePower(3.4f);
			consumeLiquid(Liquids.hydrogen, 0.1f);
			pumpAmount = 0.34f;
			liquidPressure = 1.15f;

			drawer = new DrawMultiIntegrated(2, new DrawPumpLiquid(), new DrawVerticalPump() {{ cycleTime = 120f; maxScale = 1.15f; }});
			squareSprite = false;
		}};

		ripplePipeline = new Pipeline("ripple-pipeline") {{
			requirements(Category.liquid, ItemStack.with(Items.copper, 1, Items.lead, 1));
			health = 50;
			fogRadius = 1;
			heatCapacity = 0.6f;
		}};

		wavePipeline = new Pipeline("wave-pipeline") {{
			requirements(Category.liquid, ItemStack.with(Items.metaglass, 1, Items.copper, 2, Items.graphite, 1));
			buildCostMultiplier = 1.2f;
			health = 120;
			fogRadius = 1;
			liquidCapacity = 14f;
			liquidPressure = 1.02f;
			heatCapacity = 0.9f;
		}};

		jetPipeline = new Pipeline("jet-pipeline") {{
			requirements(Category.liquid, ItemStack.with(Items.metaglass, 2, Items.titanium, 1, AstraItems.magnetite, 1));
			buildCostMultiplier = 1.5f;
			health = 200;
			fogRadius = 1;
			liquidCapacity = 18f;
			liquidPressure = 1.05f;
			heatCapacity = 1.5f;
			leaks = false;
		}};

		crystalPipeline = new ArmoredPipeline("crystal-pipeline") {{
			requirements(Category.liquid, ItemStack.with(AstraItems.crystaglass, 2, Items.thorium, 1, Items.plastanium, 1));
			buildCostMultiplier = 1.8f;
			health = 310;
			armor = 2;
			fogRadius = 1;
			liquidCapacity = 24f;
			liquidPressure = 1.1f;
			heatCapacity = 2.4f;
		}};

		tidalPipeline = new LargePipeline("tidal-pipeline") {{
			requirements(Category.liquid, ItemStack.with(
				AstraItems.crystaglass, 10,
				Items.thorium, 5,
				Items.plastanium, 6,
				AstraItems.neodymium, 2
			));
			buildCostMultiplier = 2.2f;
			health = 820;
			armor = 4;
			size = 2;
			fogRadius = 2;
			liquidCapacity = 90f;
			liquidPressure = 1.1f;
			heatCapacity = 3.2f;
		}};

		rippleRouter = new PipelineRouter("ripple-router") {{
			requirements(Category.liquid, ItemStack.with(Items.copper, 2, Items.lead, 2));
			health = 80;
			fogRadius = 1;
			heatCapacity = 0.6f;
			liquidCapacity = 12f;
		}};

		rippleJunction = new PipelineJunction("ripple-junction") {{
			requirements(Category.liquid, ItemStack.with(Items.copper, 2, Items.lead, 2));
			health = 80;
			fogRadius = 1;
			heatCapacity = 0.6f;

			((Conduit)ripplePipeline).junctionReplacement = this;
		}};

		waveJunction = new PipelineJunction("wave-junction") {{
			requirements(Category.liquid, ItemStack.with(Items.copper, 6, Items.metaglass, 4, Items.graphite, 2));
			health = 140;
			fogRadius = 1;
			liquidCapacity = 14f;
			liquidPressure = 1.02f;
			heatCapacity = 1f;

			((Conduit)wavePipeline).junctionReplacement = this;
			((Pipeline)jetPipeline).fallbackJunction = this;
		}};

		waveBridge = new PipelineBridge("wave-bridge") {{
			requirements(Category.liquid, ItemStack.with(Items.copper, 10, Items.metaglass, 6, Items.graphite, 4));
			health = 140;
			fogRadius = 2;
			liquidCapacity = 16f;
			liquidPressure = 1.02f;
			heatCapacity = 1f;
			range = 4;
			hasPower = false;
			noAcceptDisabled = true;

			((Conduit)ripplePipeline).bridgeReplacement = this;
			((Conduit)wavePipeline).bridgeReplacement = this;
			((Pipeline)jetPipeline).fallbackBridge = this;
		}};

		waveRouter = new PipelineRouter("wave-router") {{
			requirements(Category.liquid, ItemStack.with(Items.copper, 4, Items.metaglass, 4, Items.graphite, 4));
			health = 140;
			fogRadius = 2;
			liquidCapacity = 16f;
			liquidPressure = 1.02f;
			heatCapacity = 1f;
		}};

		jetJunction = new PipelineJunction("jet-junction") {{
			requirements(Category.liquid, ItemStack.with(Items.metaglass, 6, Items.titanium, 4, AstraItems.magnetite, 2));
			buildCostMultiplier = 1.5f;
			health = 220;
			fogRadius = 1;
			liquidCapacity = 20f;
			liquidPressure = 1.05f;
			heatCapacity = 1.5f;
			leaks = false;

			((Conduit)jetPipeline).junctionReplacement = this;
		}};

		jetRouter = new PipelineRouter("jet-router") {{
			requirements(Category.liquid, ItemStack.with(Items.metaglass, 4, Items.titanium, 4, AstraItems.magnetite, 4));
			buildCostMultiplier = 1.5f;
			health = 220;
			fogRadius = 1;
			liquidCapacity = 20f;
			liquidPressure = 1.05f;
			heatCapacity = 1.5f;
		}};

		crystalJunction = new PipelineJunction("crystal-junction") {{
			requirements(Category.liquid, ItemStack.with(AstraItems.crystaglass, 6, Items.thorium, 2, Items.plastanium, 4));
			buildCostMultiplier = 1.6f;
			health = 340;
			armor = 2;
			fogRadius = 1;
			liquidCapacity = 24f;
			liquidPressure = 1.1f;
			heatCapacity = 2.4f;
			leaks = false;

			((Conduit)crystalPipeline).junctionReplacement = this;
		}};

		crystalBridge = new PipelineBridge("crystal-bridge") {{
			requirements(Category.liquid, ItemStack.with(
				AstraItems.crystaglass, 10,
				Items.thorium, 6,
				Items.plastanium, 8,
				AstraItems.magnetite, 4
			));
			buildCostMultiplier = 1.6f;
			health = 350;
			armor = 3;
			fogRadius = 2;
			liquidCapacity = 26f;
			liquidPressure = 1.1f;
			heatCapacity = 2.4f;
			range = 7;
			hasPower = false;
			noAcceptDisabled = true;

			((Conduit)jetPipeline).bridgeReplacement = this;
			((Conduit)crystalPipeline).bridgeReplacement = this;
		}};

		crystalRouter = new PipelineRouter("crystal-router") {{
			requirements(Category.liquid, ItemStack.with(
				AstraItems.crystaglass, 4,
				Items.thorium, 2,
				Items.plastanium, 4,
				AstraItems.magnetite, 2
			));
			buildCostMultiplier = 1.6f;
			health = 350;
			armor = 3;
			fogRadius = 2;
			liquidCapacity = 26f;
			liquidPressure = 1.1f;
			heatCapacity = 2.4f;
		}};

		tidalJunction = new LargePipelineJunction("tidal-junction") {{
			requirements(Category.liquid, ItemStack.with(
				AstraItems.crystaglass, 24,
				Items.thorium, 12,
				Items.plastanium, 15,
				AstraItems.neodymium, 6
			));
			buildCostMultiplier = 2.4f;
			health = 850;
			armor = 4;
			size = 2;
			fogRadius = 2;
			liquidCapacity = 90f;
			liquidPressure = 1.1f;
			heatCapacity = 3.2f;

			((Conduit)tidalPipeline).junctionReplacement = this;
		}};

		tidalRouter = new PipelineRouter("tidal-router") {{
			requirements(Category.liquid, ItemStack.with(
				AstraItems.crystaglass, 18,
				Items.thorium, 8,
				Items.plastanium, 10,
				AstraItems.neodymium, 8
			));
			buildCostMultiplier = 2.4f;
			health = 850;
			armor = 6;
			size = 2;
			fogRadius = 3;
			solid = true;
			placeableLiquid = true;
			liquidCapacity = 200f;
			liquidPressure = 1.1f;
			heatCapacity = 3.2f;
		}};

		ironTank = new PipelineRouter("iron-tank") {{
			requirements(Category.liquid, ItemStack.with(AstraItems.iron, 60, Items.copper, 90, Items.metaglass, 50));
			scaledHealth = 60f;
			armor = 1f;
			size = 2;
			fogRadius = 2;
			solid = true;
			liquidCapacity = 800f;
			heatCapacity = 1.2f;
		}};

		steelTank = new PipelineRouter("steel-tank") {{
			requirements(Category.liquid, ItemStack.with(
				AstraItems.steel, 80,
				Items.metaglass, 100,
				Items.titanium, 40,
				AstraItems.magnetite, 25
			));
			buildCostMultiplier = 1.4f;
			scaledHealth = 70f;
			armor = 3f;
			size = 3;
			fogRadius = 3;
			solid = true;
			liquidCapacity = 2000f;
			liquidPressure = 1.04f;
			heatCapacity = 2f;
		}};

		crystalTank = new PipelineRouter("crystal-tank") {{
			requirements(Category.liquid, ItemStack.with(
				Items.tungsten, 100,
				AstraItems.crystaglass, 125,
				Items.thorium, 50,
				AstraItems.neodymium, 40,
				Items.plastanium, 80
			));
			buildCostMultiplier = 1.8f;
			scaledHealth = 80f;
			armor = 6f;
			size = 4;
			fogRadius = 4;
			solid = true;
			liquidCapacity = 6000f;
			liquidPressure = 1.1f;
			heatCapacity = 3.5f;
		}};

		// region CORES

		coreNode = new AstraCoreBlock("core-node") {{
			requirements(Category.effect, ItemStack.with(AstraItems.iron, 1000, Items.graphite, 500, Items.lead, 1000));
			health = 2000;
			size = 4;
			itemCapacity = 5000;
			alwaysUnlocked = true;
			isFirstTier = true;
			extraFogRadius = 24f;

			unitType = AstraUnitTypes.manager;
			unitCapModifier = 4;

			thrusterLength = 8f;
		}};

		coreHub = new AstraCoreBlock("core-hub") {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.iron, 4000,
				Items.graphite, 3000,
				Items.titanium, 2000,
				Items.silicon, 2500
			));
			health = 4500;
			armor = 4f;
			size = 5;
			itemCapacity = 7500;
			extraFogRadius = 32f;

			unitType = AstraUnitTypes.director;
			unitCapModifier = 6;

			thrusterLength = 10f;
		}};

		coreNexus = new AstraCoreBlock("core-nexus") {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.steel, 6000,
				AstraItems.crystals, 2500,
				Items.thorium, 3500,
				AstraItems.lithium, 4000,
				Items.silicon, 5000
			));
			health = 8000;
			armor = 8f;
			size = 6;
			itemCapacity = 10000;
			extraFogRadius = 40f;

			unitType = AstraUnitTypes.overseer;
			unitCapModifier = 8;

			thrusterLength = 15f;
		}};

		storageModule = new GenericCoreModule("module-storage") {{
			requirements(Category.effect, ItemStack.with(AstraItems.iron, 80, Items.graphite, 45));
			size = 2;
			scaledHealth = 55f;
			itemCapacity = 400;
		}};

		storageModuleLarge = new GenericCoreModule("module-storage-large") {{
			requirements(Category.effect, ItemStack.with(AstraItems.steel, 175, Items.titanium, 80));
			buildCostMultiplier = 1.4f;
			size = 3;
			scaledHealth = 65f;
			itemCapacity = 1500;
		}};

		controlModule = new GenericCoreModule("module-control") {{
			requirements(Category.effect, ItemStack.with(AstraItems.iron, 50, AstraItems.magnetite, 60, Items.silicon, 40, Items.copper, 75));
			scaledHealth = 40f;
			size = 2;
			unitCapModifier = 2;
		}};

		smelterModule = new CrafterCoreModule("module-smelter") {{
			requirements(Category.effect, ItemStack.with(AstraItems.iron, 45, Items.lead, 25));
			scaledHealth = 40f;
			size = 2;
			itemCapacity = 20;
			hasPower = hasItems = true;

			consumeItem(AstraItems.hematite, 6);
			consumePower(0.9f);
			craftTime = 40f;
			outputItem = new ItemStack(AstraItems.iron, 3);

			drawer = new DrawMultiIntegrated(new DrawFlame(AstraPal.ironSmoke));
			ambientSound = Sounds.loopSmelter;
			craftEffect = Fx.smeltsmoke;
		}};

		fabricatorModule = new CrafterCoreModule("module-fabricator") {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.iron, 130,
				Items.graphite, 25,
				Items.copper, 50,
				Items.lead, 60
			));
			scaledHealth = 40f;
			size = 3;
			itemCapacity = 20;
			hasPower = hasItems = true;

			consumeItems(ItemStack.with(Items.sand, 3, Items.coal, 3, Items.lead, 1));
			consumePower(1.4f);
			craftTime = 40f;
			outputItems = ItemStack.with(Items.graphite, 1, Items.silicon, 1, Items.metaglass, 1);

			drawer = new DrawMultiIntegrated(new DrawTopHeat(), new DrawGlowRegion());
			ambientSound = Sounds.loopSmelter;
			craftEffect = Fx.smeltsmoke;
		}};

		gathererModule = new UnitCoreModule("module-gatherer", AstraUnitTypes.gatherer) {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.iron, 60,
				Items.graphite, 30,
				Items.silicon, 80,
				Items.lead, 50
			));
			scaledHealth = 50f;
			size = 2;
			itemCapacity = 50;
			numUnits = 2;
			unitRange = 400f;
		}};

		initiateModule = new UnitCoreModule("module-initiate", AstraUnitTypes.initiate) {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.iron, 80,
				Items.copper, 90,
				Items.silicon, 100,
				Items.titanium, 40
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 45f;
			size = 3;
			itemCapacity = 60;
			numUnits = 1;
			unitBuildTime = 16f * 60f;
			unitRange = 300f;
		}};

		seekerModule = new UnitCoreModule("module-seeker", AstraUnitTypes.seeker) {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.iron, 90,
				Items.graphite, 60,
				Items.silicon, 75,
				AstraItems.lithium, 50
			));
			buildCostMultiplier = 1.3f;
			scaledHealth = 55f;
			size = 3;
			itemCapacity = 40;
			numUnits = 1;
			unitBuildTime = 10f * 60f;
			unitRange = 400f;
		}};

		wardModule = new UnitCoreModule("module-warder", AstraUnitTypes.ward) {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.steel, 80,
				Items.plastanium, 50,
				Items.silicon, 85,
				Items.metaglass, 60
			));
			buildCostMultiplier = 1.5f;
			scaledHealth = 50f;
			size = 3;
			numUnits = 2;
			unitBuildTime = 12f * 60f;
			unitRange = 500f;
		}};

		defenseModule = new TurretCoreModule("module-defense") {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.steel, 100,
				Items.graphite, 125,
				AstraItems.magnetite, 65,
				Items.titanium, 80
			));
			buildCostMultiplier = 1.5f;

			ammo(
				Items.graphite, new ImpactBulletType(3.6f, 40) {{
					knockback = 0.5f;
					buildingDamageMultiplier = 0.4f;

					frontColor = AstraPal.graphiteFront;
					backColor = AstraPal.graphiteBack;
				}},
				Items.titanium, new ImpactBulletType(3.6f, 60) {{
					rangeChange = 1.5f * tilesize;
					buildingDamageMultiplier = 0.4f;

					frontColor = AstraPal.titaniumFront;
					backColor = AstraPal.titaniumBack;
				}},
				Items.plastanium, new ImpactBulletType(3.6f, 72) {{
					knockback = 2f;
					rangeChange = 3f * tilesize;
					buildingDamageMultiplier = 0.4f;

					frontColor = Pal.plastaniumFront;
					backColor = Pal.plastaniumBack;
				}},
				AstraItems.crystals, new ImpactBulletType(3.6f, 90) {{
					knockback = 3f;
					splashDamageRadius = 1.5f * tilesize;
					rangeChange = 2f * tilesize;
					buildingDamageMultiplier = 0.4f;
					status = AstraStatusEffects.overcharged;
					statusDuration = 2f * Time.toSeconds;
					statusChance = 0.5f;

					frontColor = AstraPal.crystalFront;
					backColor = AstraPal.crystalBack;
				}},
				Items.surgeAlloy, new ImpactBulletType(4f, 100) {{
					knockback = 4f;
					rangeChange = 5f * tilesize;
					buildingDamageMultiplier = 0.4f;
					lightning = 3;
					lightningLength = 6;
					lightningDamage = 14;

					frontColor = Pal.surgeAmmoFront;
					backColor = Pal.surgeAmmoBack;
				}},
				AstraItems.astranium, new ImpactBulletType(4f, 180) {{
					knockback = 6f;
					splashDamageRadius = 1.5f * tilesize;
					rangeChange = 8f * tilesize;
					buildingDamageMultiplier = 0.4f;
					status = AstraStatusEffects.magnetized;
					statusDuration = 10f * Time.toSeconds;

					frontColor = AstraPal.astraFront;
					backColor = AstraPal.astraBack;
				}}
			);

			drawer = new DrawTeamTurret() {
				@Override public void drawHeat(Turret block, TurretBuild build) {
					if (build.heat > 0.00001f && ((TurretCoreModuleBuild)build).getCurrentAmmo() == AstraItems.crystals) {
						Drawf.additive(heat, AstraPal.crystalRed.write(Tmp.c1).a(build.heat), build.x + build.recoilOffset.x, build.y + build.recoilOffset.y, build.drawrot(), Layer.turretHeat);
					}
					else super.drawHeat(block, build);
				}
			};
			addBarrelPart(true, -2f);

			scaledHealth = 150f;
			armor = 5;
			size = 3;
			range = 37.5f * tilesize;
			reload = 60f;

			unitSort = UnitSorts.strongest;
			rotateSpeed = 2f;
			shootCone = 2f;

			recoil = 2f;
			shootY = 7f;
			shootSound = Sounds.shootArtillery;

			limitRange();
			colorFx(2f);
		}};

		rtgModule = new PowerCoreModule("module-rtg") {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.steel, 60,
				Items.thorium, 250,
				Items.plastanium, 50,
				Items.graphite, 75
			));
			buildCostMultiplier = 1.5f;
			scaledHealth = 55f;
			armor = 1f;
			size = 2;
			itemCapacity = 0;

			powerProduction = 20f;
			envEnabled = Env.any;
			generateEffect = Fx.generatespark;

			drawer = new DrawMultiIntegrated(new DrawGlowRegion() {{ color = Pal.thoriumPink; }});
		}};

		shieldModule = new ProjectorCoreModule("module-shield") {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.steel, 150,
				AstraItems.crystals, 100,
				Items.silicon, 125,
				Items.phaseFabric, 80,
				Items.lead, 200
			));
			buildCostMultiplier = 1.7f;
			scaledHealth = 60f;
			size = 3;
			itemCapacity = 20;
			shieldHealth = 2000f;
			radius = 80f;
			consumeCoolant = false;
			hasPower = false;
		}};

		// region UTILITY

		platedContainer = new AstraStorageBlock("plated-container") {{
			requirements(Category.effect, ItemStack.with(AstraItems.iron, 100, Items.graphite, 40));
			size = 2;
			fogRadius = 2;
			scaledHealth = 60f;
			itemCapacity = 500;
		}};

		platedVault = new AstraStorageBlock("plated-vault") {{
			requirements(Category.effect, ItemStack.with(AstraItems.steel, 200, Items.titanium, 75));
			buildCostMultiplier = 1.4f;
			size = 3;
			fogRadius = 3;
			scaledHealth = 70f;
			armor = 3f;
			itemCapacity = 2000;
		}};

		platedCrypt = new AstraStorageBlock("plated-crypt") {{
			requirements(Category.effect, ItemStack.with(Items.tungsten, 350, Items.thorium, 125));
			buildCostMultiplier = 1.8f;
			size = 4;
			fogRadius = 4;
			scaledHealth = 80f;
			armor = 6f;
			itemCapacity = 7500;
		}};

		lamp = new LightBlock("lamp") {{
			requirements(Category.effect, BuildVisibility.lightingOnly, ItemStack.with(
				AstraItems.iron, 5,
				Items.metaglass, 5,
				Items.copper, 3
			));
			size = 1;
			fogRadius = 6;
			brightness = 1f;
			radius = 140f;
			consumePower(0.4f);
		}};

		mendBeam = new MendTurret("mend-beam") {{
			requirements(Category.effect, ItemStack.with(AstraItems.iron, 80, Items.silicon, 35, Items.lead, 40));
			size = 2;
			fogRadius = 5;
			scaledHealth = 80f;

			repairRadius = 90f;
			repairSpeed = 1.5f;
			rotateSpeed = 0.2f;
			targetingArc = 10f;
			powerUse = 0.9f;
			beamWidth = 0.6f;
		}};

		mendNode = new AstraMendProjector("mend-node") {{
			requirements(Category.effect, BuildVisibility.sandboxOnly, ItemStack.with(
				AstraItems.iron, 75,
				Items.metaglass, 40,
				Items.silicon, 50,
				Items.titanium, 35
			));
			hideDetails = false;
			size = 2;
			fogRadius = 5;
			scaledHealth = 75f;

			consumePower(1.25f);
			range = 80f;
			healAmount = 200f;
			reload = 360f;

			drawer = new DrawMultiIntegrated(1,
				new DrawCrystal(),
				new DrawSquareRipple() {{ color = AstraPal.mend; }},
				new DrawTopHeat() {{ heatColor = AstraPal.mend; alphaMag = 1f; alphaScl = 50f / Mathf.PI2; maxAlpha = 0.5f; }}
			);
		}};

		mendDome = new AstraMendProjector("mend-dome") {{
			requirements(Category.effect, ItemStack.with(
				Items.tungsten, 90,
				AstraItems.crystals, 35,
				Items.plastanium, 55,
				Items.silicon, 80,
				Items.lead, 120
			));
			buildCostMultiplier = 1.6f;
			size = 3;
			fogRadius = 6;
			scaledHealth = 90f;
			armor = 3;

			consumePower(8f);
			consumeLiquid(Liquids.hydrogen, 0.1f);
			range = 160f;
			healAmount = 600f;
			reload = 300f;

			drawer = new DrawMultiIntegrated(1,
				new DrawCrystal(),
				new DrawSquareRipple() {{ color = AstraPal.mend; }},
				new DrawTopHeat() {{ heatColor = AstraPal.mend; alphaMag = 1f; alphaScl = 50f / Mathf.PI2; maxAlpha = 0.5f; }}
			);
		}};

		detector = new SensorArray("detector") {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.hematite, 35,
				Items.copper, 25,
				Items.silicon, 20
			));
			buildCostMultiplier = 1.2f;
			size = 1;
			fogRadius = 20;
			rotateSpeed = 4f;

			consumePower(0.8f);
		}};

		sensorArray = new SensorArray("sensor-array") {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.iron, 50,
				AstraItems.magnetite, 35,
				Items.titanium, 25,
				Items.copper, 40,
				Items.silicon, 40
			));
			buildCostMultiplier = 1.4f;
			scaledHealth = 45f;
			size = 2;
			fogRadius = 40;
			rotateSpeed = 4f;

			consumePower(2.7f);
		}};

		advancedSensorArray = new SensorArray("advanced-sensor-array") {{
			requirements(Category.effect, ItemStack.with(
				AstraItems.steel, 85,
				Items.plastanium, 40,
				Items.silicon, 130,
				AstraItems.neodymium, 55,
				AstraItems.vanadium, 30
			));
			buildCostMultiplier = 1.8f;
			scaledHealth = 50f;
			size = 3;
			fogRadius = 75;
			rotateSpeed = 3f;

			consumePower(6.1f);
		}};

		// region MINES

		incendiaryMine = new Mine("incendiary-mine") {{
			requirements(Category.effect, ItemStack.with(Items.silicon, 6, Items.pyratite, 8));

			destroyBullet = new ExplosionBulletType(60f, 3f * tilesize) {{
				knockback = 1f;
				makeFire = true;
				incendAmount = 10;
				status = StatusEffects.burning;
				statusDuration = 4f * Time.toSeconds;
			}};
			destroyEffect = AstraFx.incendiaryMine;
		}};

		blastMine = new Mine("blast-mine") {{
			requirements(Category.effect, ItemStack.with(Items.silicon, 6, Items.blastCompound, 8));
			buildCostMultiplier *= 1.2f;

			destroyBullet = new ExplosionBulletType(300f, 4f * tilesize) {{
				knockback = 3f;
				status = StatusEffects.blasted;
			}};
			destroyEffect = AstraFx.blastMine;
		}};

		giantMine = new Mine("giant-mine") {{
			requirements(Category.effect, BuildVisibility.sandboxOnly, ItemStack.with(
				Items.silicon, 15,
				Items.blastCompound, 24,
				AstraItems.vanadium, 15
			));
			buildCostMultiplier *= 1.2f;
			size = 2;
			health = 200;

			cloaked = true;
			drawAlpha = 0.65f;
			destroyBullet = new ExplosionBulletType(1200f, 8f * tilesize) {{
				knockback = 6f;
				status = StatusEffects.blasted;
			}};
			destroyEffect = AstraFx.giantMine;
		}};

		fragMine = new Mine("frag-mine") {{
			requirements(Category.effect, ItemStack.with(Items.silicon, 6, Items.blastCompound, 6, Items.plastanium, 8));

			destroyBullet = new ExplosionBulletType(100f, 1.5f * tilesize) {{
				knockback = 1f;
				fragBullets = 8;
				fragSpread = 45f;
				fragRandomSpread = 10f;
				fragBullet = new BasicBulletType(4f, 16) {{
					lifetime = 10f;
					width = 5f;
					height = 6f;
					pierceCap = 3;
					backColor = Pal.plastaniumBack;
					frontColor = Pal.plastaniumFront;
					despawnEffect = Fx.none;
					hitEffect = AstraFx.hitColor(this);
				}};
			}};
			destroyEffect = AstraFx.fragMine;
		}};

		largeFragMine = new Mine("frag-mine-large") {{
			requirements(Category.effect, ItemStack.with(Items.silicon, 15, Items.blastCompound, 15, Items.plastanium, 20));
			buildCostMultiplier *= 1.2f;
			size = 2;
			health = 200;

			destroyBullet = new ExplosionBulletType(250f, 2f * tilesize) {{
				knockback = 2f;
				fragBullets = 32;
				fragSpread = 11.25f;
				fragRandomSpread = 5f;
				fragBullet = fragMine.destroyBullet.fragBullet;
			}};
			destroyEffect = AstraFx.largeFragMine;
		}};

		surgeMine = new Mine("surge-mine") {{
			requirements(Category.effect, ItemStack.with(Items.silicon, 6, Items.surgeAlloy, 8));
			buildCostMultiplier *= 1.5f;

			destroyBullet = new ExplosionBulletType(20f, 1f * tilesize) {{
				lightning = 10;
				lightningDamage = 30f;
				lightningLength = 10;
				status = StatusEffects.shocked;
			}};
			destroyEffect = AstraFx.surgeMine;
		}};

		navalMine = new Mine("naval-mine") {{
			requirements(Category.effect, ItemStack.with(AstraItems.iron, 15, Items.blastCompound, 15));
			buildCostMultiplier *= 1.4f;
			size = 2;
			health = 140;
			armor = 1;
			placeableLiquid = requiresWater = true;

			damageResistFactor = 0.75f;
			destroyBullet = new ExplosionBulletType(800f, 2.5f * tilesize);
			destroyBullet.armorMultiplier = 0.5f;
			destroyEffect = AstraFx.navalMine;

			cloaked = true;
			createRubble = false;
			drawAlpha = 0.5f;
		}};

		magneticMine = new Mine("magnetic-mine") {{
			requirements(Category.effect, ItemStack.with(Items.silicon, 15, AstraItems.astranium, 10, AstraItems.vanadium, 6));
			buildCostMultiplier *= 2.5f;
			size = 2;
			health = 300;
			armor = 2;

			cloaked = true;
			drawAlpha = 0.65f;
			destroyBullet = new MagneticBulletType(50f, 10f * tilesize) {{
				magneticStrength = 40f;
				status = StatusEffects.slow;
				statusDuration = magnetizedDuration = 8f * Time.toSeconds;
			}};
			destroyEffect = AstraFx.magneticMine;
			// TODO: Custom sound
		}};

		// region TURRETS

		dart = new AstraItemTurret("dart") {{
			requirements(Category.turret, ItemStack.with(AstraItems.hematite, 50, Items.lead, 20));
			researchCostMultiplier = 0.1f;
			ammo(
				AstraItems.hematite, new BasicBulletType(3f, 8, "astramod-fragger") {{
					width = 8f;
					height = 10f;
					ammoMultiplier = 2;
					reloadMultiplier = 0.9f;
					collidesAir = false;
					fragBullets = 3;
					fragRandomSpread = 120f;
					fragBullet = new BasicBulletType(3f, 4) {{
						lifetime = 20f;
						width = 6f;
						height = 8f;
						shrinkY = 1f;
						armorMultiplier = 2f;
						despawnEffect = Fx.none;
						collidesAir = false;

						frontColor = AstraPal.hemaFront;
						backColor = AstraPal.hemaBack;
					}};

					frontColor = AstraPal.hemaFront;
					backColor = AstraPal.hemaBack;
					hitEffect = AstraFx.hitColor(this);
					despawnEffect = Fx.none;
				}},
				Items.lead, new BasicBulletType(3f, 14) {{
					width = 8f;
					height = 10f;
					ammoMultiplier = 3;
					collidesAir = false;

					frontColor = AstraPal.leadFront;
					backColor = AstraPal.leadBack;
				}},
				AstraItems.iron, new BasicBulletType(3f, 18) {{
					width = 9f;
					height = 11f;
					ammoMultiplier = 4;
					collidesAir = false;

					knockback = 1f;
					status = StatusEffects.slow;
					statusDuration = 1.5f * Time.toSeconds;
					statusChance = 0.1f;

					frontColor = AstraPal.ironFront;
					backColor = AstraPal.ironBack;
				}},
				Items.graphite, new BasicBulletType(4f, 24) {{
					width = 10f;
					height = 12f;
					ammoMultiplier = 4;
					rangeChange = 3f * tilesize;
					reloadMultiplier = 0.75f;
					collidesAir = false;

					frontColor = Pal.graphiteAmmoFront;
					backColor = Pal.graphiteAmmoBack;
				}},
				Items.silicon, new BasicBulletType(3.5f, 20) {{
					width = 9f;
					height = 11f;
					ammoMultiplier = 5;
					reloadMultiplier = 1.2f;
					homingPower = 0.15f;
					collidesAir = false;

					frontColor = Pal.siliconAmmoFront;
					backColor = trailColor = Pal.siliconAmmoBack;
					trailLength = 6;
				}}
			);

			addBarrelPart(true, -1f);

			scaledHealth = 120f;
			size = 2;
			range = 19f * tilesize;
			fogRadiusMultiplier = 0.25f;
			reload = 30f;

			targetAir = false;
			rotateSpeed = 8f;
			inaccuracy = 3f;
			shootCone = 12f;

			coolant = consumeCoolant(0.15f);

			recoil = 1f;
			shootY = 7f;
			ammoUseEffect = Fx.casing2;

			limitRange();
			colorFx();
		}};

		viper = new AstraItemTurret("aa-rocket") {{
			requirements(Category.turret, ItemStack.with(AstraItems.iron, 60, Items.lead, 35));
			ammo(
				Items.copper, new MissileBulletType(4.5f, 10) {{
					width = 6f;
					height = 7f;
					ammoMultiplier = 3;
					homingPower = 0.15f;
					homingRange = 10f * tilesize;
					collidesGround = false;

					frontColor = Pal.copperAmmoFront;
					backColor = trailColor = Pal.copperAmmoBack;
				}},
				Items.silicon, new MissileBulletType(5.5f, 15) {{
					width = 7f;
					height = 7f;
					ammoMultiplier = 4;
					reloadMultiplier = 1.25f;
					homingPower = 0.6f;
					homingRange = 16f * tilesize;
					collidesGround = false;

					frontColor = Pal.siliconAmmoFront;
					backColor = trailColor = Pal.siliconAmmoBack;
					trailLength = 6;
					trailWidth = 1.5f;
					trailChance = 0f;
				}},
				Items.pyratite, new MissileBulletType(5f, 20) {{
					width = 6f;
					height = 7f;
					ammoMultiplier = 5;
					homingPower = 0.35f;
					homingRange = 10f * tilesize;
					status = StatusEffects.burning;
					statusDuration = 6f * Time.toSeconds;
					statusChance = 0.5f;
					makeFire = true;
					collidesGround = false;

					frontColor = AstraPal.fireBulletFront;
					backColor = AstraPal.fireBulletBack;
					trailEffect = AstraFx.fireBulletTrail;
					trailChance = 0.6f;
					shootEffect = AstraFx.fireShoot;
					hitEffect = despawnEffect = AstraFx.fireBulletHitLarge;
				}},
				AstraItems.lithium, new MissileBulletType(5.5f, 30) {{
					width = 7f;
					height = 8f;
					ammoMultiplier = 4;
					reloadMultiplier = 0.9f;
					rangeChange = 2f * tilesize;
					homingPower = 0.4f;
					homingRange = 12f * tilesize;
					status = AstraStatusEffects.chemicalBurn;
					statusDuration = 4f * Time.toSeconds;
					makeFire = true;
					collidesGround = false;

					frontColor = AstraPal.lithiumFront;
					backColor = AstraPal.lithiumBack;
					trailEffect = AstraFx.chemicalBurnTrail;
					trailChance = 0.6f;
					shootEffect = AstraFx.chemicalBurnShoot;
					hitEffect = despawnEffect = AstraFx.chemicalBurnHitLarge;
				}}
			);

			addBarrelPart();

			scaledHealth = 150f;
			size = 2;
			range = 28f * tilesize;
			fogRadiusMultiplier = 0.2f;
			reload = 30f;
			shoot = new ShootAlternate(6.5f) {{ shots = 2; shotDelay = 4f; }};
			consumeAmmoOnce = false;

			targetGround = false;
			rotateSpeed = 8f;
			inaccuracy = 10f;
			shootCone = 30f;

			coolant = consumeCoolant(0.2f);

			shootY = 4.5f;
			shootSound = Sounds.shootMissile;

			limitRange();
			colorFx();
		}};

		ember = new ItemTurret("ember") {{
			requirements(Category.turret, ItemStack.with(AstraItems.iron, 80, Items.lead, 50, Items.graphite, 40));
			buildCostMultiplier = 1.2f;

			ammo(
				Items.coal, new BulletType(3f, 12) {{
					ammoMultiplier = 5;
					hitSize = 7f;
					lifetime = 22f;

					inaccuracy = 5f;
					reloadMultiplier = 0.75f;
					rangeChange = -2f * tilesize;
					status = StatusEffects.burning;
					statusDuration = 4f * Time.toSeconds;

					hittable = false;
					pierce = true;
					collidesAir = false;

					shootEffect = AstraFx.emberCoalFlame;
					hitEffect = Fx.hitFlameSmall;
					despawnEffect = Fx.none;
				}},
				Items.pyratite, new BulletType(4f, 18) {{
					ammoMultiplier = 10;
					hitSize = 8f;
					lifetime = 18f;

					status = StatusEffects.burning;
					statusDuration = 10f * Time.toSeconds;

					hittable = false;
					pierce = true;
					collidesAir = false;

					shootEffect = AstraFx.emberPyraFlame;
					hitEffect = Fx.hitFlameSmall;
					despawnEffect = Fx.none;
				}}
			);

			drawer = new DrawTurret("astranium-") {{
				parts.addAll(
					new RegionPart("-side") {{
						progress = PartProgress.warmup;
						mirror = true;
						moveX = 1f;
					}},
					new FirePart() {{
						particleCount = 14;
						minProgress = 0.01f;
						distOffset = -0.5f;
					}}
				);
			}};

			scaledHealth = 160f;
			armor = 3;
			size = 2;
			range = 10f * tilesize;
			fogRadiusMultiplier = 0.35f;
			reload = 3f;
			maxAmmo = 80;

			targetAir = false;
			inaccuracy = 20f;
			shootCone = 50f;

			minWarmup = 0.9f;
			shootWarmupSpeed = 0.05f;
			warmupMaintainTime = 90f;

			recoil = 0f;
			shootY = 9f;
			cooldownTime = 60f;

			ammoUseEffect = Fx.none;
			shootSound = Sounds.shootFlame;
			smokeEffect = Fx.none;
		}};

		mortar = new BlindspotTurret("mortar") {{
			requirements(Category.turret, ItemStack.with(
				AstraItems.iron, 120,
				Items.graphite, 90,
				Items.lead, 100,
				Items.silicon, 50
			));
			buildCostMultiplier = 1.2f;

			ammo(
				AstraItems.iron, new ArtilleryBulletType(3f, 10) {{
					width = 12f;
					height = 14f;
					ammoMultiplier = 2;

					splashDamageRadius = 3.2f * tilesize;
					splashDamage = 80f;
					knockback = 5f;
					status = StatusEffects.slow;
					statusDuration = 2.5f * Time.toSeconds;
					statusChance = 0.4f;

					frontColor = AstraPal.ironFront;
					backColor = hitColor = trailColor = AstraPal.ironBack;
				}},
				Items.graphite, new ArtilleryBulletType(3f, 10) {{
					width = 14f;
					height = 16f;
					ammoMultiplier = 2;

					splashDamageRadius = 2.8f * tilesize;
					splashDamage = 90f;
					knockback = 3f;
					minRangeChange = 3f * tilesize;
					rangeChange = 5f * tilesize;
					reloadMultiplier = 0.8f;

					frontColor = Pal.graphiteAmmoFront;
					backColor = hitColor = trailColor = Pal.graphiteAmmoBack;
				}},
				Items.metaglass, new ArtilleryBulletType(3f, 10, "astramod-heavy-fragger") {{
					width = 12f;
					height = 14f;
					ammoMultiplier = 2;

					splashDamageRadius = 4f * tilesize;
					splashDamage = 60f;
					knockback = 1.5f;

					fragBullets = 12;
					fragRandomSpread = 120f;
					fragBullet = new BasicBulletType(4f, 10) {{
						lifetime = 18f;
						width = 6f;
						height = 8f;
						shrinkY = 1f;
						collidesAir = false;

						frontColor = Pal.glassAmmoFront;
						backColor = hitColor = Pal.glassAmmoBack;
						hitEffect = AstraFx.hitColor(this);
						despawnEffect = Fx.none;
					}};

					frontColor = Pal.glassAmmoFront;
					backColor = hitColor = trailColor = Pal.glassAmmoBack;
					hitEffect = AstraFx.dynamicExplosion(this);
					despawnEffect = AstraFx.hitColor(this);
				}},
				Items.titanium, new ArtilleryBulletType(3f, 10) {{
					width = 12f;
					height = 14f;
					ammoMultiplier = 2;

					splashDamageRadius = 3f * tilesize;
					splashDamage = 100f;
					knockback = 2f;
					reloadMultiplier = 0.7f;
					inaccuracy = -1f;

					shootPattern = new ShootPattern() {{ shots = 2; shotDelay = 10f; }};

					frontColor = AstraPal.titaniumFront;
					backColor = hitColor = trailColor = AstraPal.titaniumBack;
				}},
				Items.blastCompound, new ArtilleryBulletType(3f, 10) {{
					width = 14f;
					height = 16f;
					ammoMultiplier = 2;

					splashDamageRadius = 5f * tilesize;
					splashDamage = 120f;
					knockback = 2.5f;
					status = StatusEffects.blasted;

					frontColor = Pal.blastAmmoFront;
					backColor = hitColor = trailColor = Pal.blastAmmoBack;
					shootEffect = AstraFx.mortarShoot(this, 2.5f);
				}}
			);

			addParts(new RegionPart("-barrel") {{
				progress = PartProgress.recoil;
				under = true;
				moveY = -3f;
				layerOffset = -0.005f;
				turretHeatLayer = Layer.turret - 0.002f;
			}});

			scaledHealth = 100f;
			armor = 2;
			size = 3;
			minRange = 8f * tilesize;
			range = 32f * tilesize;
			fogRadiusMultiplier = 0.2f;
			reload = 100f;
			maxAmmo = 20;
			consumeAmmoOnce = false;

			targetAir = false;
			targetInterval = 60f;
			unitSort = UnitSorts.grouped;
			rotateSpeed = 1f;
			inaccuracy = 5f;
			shootCone = 10f;

			coolant = consumeCoolant(0.15f);

			recoil = 1f;
			shootY = 7f;
			ammoUseEffect = Fx.casing3;
			shootSound = Sounds.shootRipple;
			smokeEffect = Fx.none;

			limitRange();
			artilleryBulletFx();
		}};

		bolt = new AstraItemTurret("bolt") {{
			requirements(Category.turret, ItemStack.with(
				AstraItems.iron, 160,
				Items.lead, 200,
				Items.titanium, 100,
				Items.graphite, 175
			));
			buildCostMultiplier = 1.2f;

			ammo(
				AstraItems.hematite, new BasicBulletType(4f, 16, "astramod-fragger") {{
					width = 8f;
					height = 10f;
					ammoMultiplier = 3;
					reloadMultiplier = 0.9f;
					armorMultiplier = 1.8f;

					fragBullets = 3;
					fragRandomSpread = 120f;
					fragBullet = new BasicBulletType(3f, 6) {{
						lifetime = 18f;
						shrinkY = 1f;
						armorMultiplier = 1.8f;
						despawnEffect = Fx.none;
						hitEffect = AstraFx.hitColor(this);

						frontColor = AstraPal.hemaFront;
						backColor = AstraPal.hemaBack;
					}};

					frontColor = AstraPal.hemaFront;
					backColor = AstraPal.hemaBack;
					shootEffect = AstraFx.boltTurretShoot(this);
					hitEffect = AstraFx.hitColor(this);
					despawnEffect = Fx.none;
				}},
				Items.graphite, new BasicBulletType(5f, 40) {{
					width = 7f;
					height = 14f;
					ammoMultiplier = 4;

					armorMultiplier = 1.4f;
					rangeChange = 2.5f * tilesize;
					reloadMultiplier = 0.7f;

					frontColor = Pal.graphiteAmmoFront;
					backColor = Pal.graphiteAmmoBack;
					shootEffect = AstraFx.boltTurretShoot(this);
					hitEffect = despawnEffect = AstraFx.hitColor(this);
				}},
				Items.silicon, new BasicBulletType(4.5f, 28) {{
					width = 6f;
					height = 12f;
					ammoMultiplier = 5;

					reloadMultiplier = 1.25f;
					homingPower = 0.18f;

					frontColor = Pal.siliconAmmoFront;
					backColor = trailColor = Pal.siliconAmmoBack;
					trailLength = 6;
					trailWidth = 1.5f;
					shootEffect = AstraFx.boltTurretShoot(this);
				}},
				Items.pyratite, new BasicBulletType(4.5f, 36) {{
					width = 7f;
					height = 14f;
					ammoMultiplier = 4;

					status = StatusEffects.burning;
					statusDuration = 4f * Time.toSeconds;
					statusChance = 0.3f;

					frontColor = AstraPal.fireBulletFront;
					backColor = AstraPal.fireBulletBack;
					trailEffect = AstraFx.fireBulletTrail;
					trailChance = 0.7f;
					shootEffect = AstraFx.fireShootLarge;
					hitEffect = despawnEffect = AstraFx.fireBulletHitLarge;
				}},
				Items.blastCompound, new FlakBulletType(4.5f, 8) {{
					width = 5f;
					height = 11f;
					ammoMultiplier = 4;
					collidesGround = true;

					splashDamage = 48f;
					splashDamageRadius = 2.4f * tilesize;
					scaledSplashDamage = true;
					explodeRange = 3f * tilesize;
					rangeChange = -2f * tilesize;
					status = StatusEffects.blasted;

					frontColor = Pal.blastAmmoFront;
					backColor = hitColor = Pal.blastAmmoBack;
					shootEffect = AstraFx.boltTurretShoot(this, false, true, 1.5f);
					hitEffect = AstraFx.dynamicExplosion(this, 8, 2);
				}},
				Items.plastanium, new FlakBulletType(4.5f, 18) {{
					sprite = "astramod-fragger-shell";
					width = 5f;
					height = 11f;
					ammoMultiplier = 4;
					collidesGround = true;

					splashDamageRadius = -1f;
					splashDamage = 0f;
					explodeRange = 5f * tilesize;
					explodeDelay = 10f;
					armorMultiplier = 0.75f;

					fragBullets = 6;
					fragBullet = new BasicBulletType(3f, 14) {{
						lifetime = 18f;
						armorMultiplier = 0.75f;
						shrinkY = 0.8f;
						frontColor = Pal.plastaniumFront;
						backColor = hitColor = Pal.plastaniumBack;
						hitEffect = AstraFx.hitColor(this);
						despawnEffect = Fx.none;
					}};

					frontColor = Pal.plastaniumFront;
					backColor = Pal.plastaniumBack;
					despawnHit = false;
					shootEffect = AstraFx.boltTurretShoot(this, false, true);
					hitEffect = AstraFx.hitColor(this);
					despawnEffect = Fx.none;
				}}
			);

			heats = recoils = 2;
			drawer = new DrawBarrelTurret("astranium-");
			addBarrelParts(true, -2f);

			scaledHealth = 125f;
			armor = 3;
			size = 3;
			range = 22f * tilesize;
			fogRadiusMultiplier = 0.25f;
			reload = 8f;
			maxAmmo = 40;
			shoot = new ShootAlternate(10f);

			inaccuracy = 5f;
			rotateSpeed = 6f;

			coolant = consumeCoolant(0.15f);

			recoil = 0.5f;
			shootY = 10f;
			shootSound = AstraSounds.shootBolt;
			shootSoundVolume = 0.5f;
			smokeEffect = Fx.none;

			limitRange();
			colorFx();
		}};

		monsoon = new AstraLiquidTurret("monsoon") {{
			requirements(Category.turret, ItemStack.with(
				AstraItems.steel, 250,
				Items.plastanium, 160,
				Items.titanium, 175,
				Items.metaglass, 220,
				AstraItems.magnetite, 100
			));
			buildCostMultiplier = 1.3f;

			ammo(
				Liquids.water, new LiquidBulletType(Liquids.water) {{
					speed = 6f;
					lifetime = 25f;
					knockback = 2f;
					statusDuration = 1.5f * Time.toSeconds;

					hittable = false;
					drag = 0.001f;
					orbSize = 4f;
					puddleSize = 45f;
					layer = Layer.bullet - 2f;
					shootEffect = Fx.shootLiquid;
				}},
				Liquids.slag, new LiquidBulletType(Liquids.slag) {{
					damage = 6f;
					speed = 5f;
					lifetime = 30f;
					reloadMultiplier = 0.6f;
					armorMultiplier = 0.5f;
					knockback = 1.4f;
					statusDuration = 1.5f * Time.toSeconds;

					hittable = false;
					drag = 0.003f;
					orbSize = 3.3f;
					puddleSize = 10f;
					shootEffect = Fx.shootLiquid;
				}},
				Liquids.oil, new LiquidBulletType(Liquids.oil) {{
					speed = 5f;
					lifetime = 30f;
					knockback = 1.4f;
					statusDuration = 1.5f * Time.toSeconds;

					hittable = false;
					drag = 0.003f;
					puddleSize = 10f;
					orbSize = 3.3f;
					layer = Layer.bullet - 2f;
					hitEffect = AstraFx.hitLiquid;
					shootEffect = AstraFx.shootLiquid;
				}},
				Liquids.cryofluid, new LiquidBulletType(Liquids.cryofluid) {{
					damage = 1f;
					speed = 5f;
					lifetime = 30f;
					knockback = 1.4f;
					statusDuration = 1.5f * Time.toSeconds;

					hittable = false;
					drag = 0.002f;
					orbSize = 3.3f;
					puddleSize = 10f;
					shootEffect = Fx.shootLiquid;
				}},
				AstraFluids.steam, new LiquidBulletType(AstraFluids.steam) {{
					damage = 4f;
					speed = 6f;
					lifetime = boilTime = 25f;
					reloadMultiplier = 1.2f;

					hittable = false;
					drag = 0.002f;
					orbSize = 2.3f;
					layer = Layer.bullet - 2f;
					shootEffect = AstraFx.shootGas;
				}},
				AstraFluids.ferrofluid, new LiquidBulletType(AstraFluids.ferrofluid) {{
					speed = 6f;
					lifetime = 25f;
					knockback = 1.5f;
					statusDuration = 1.5f * Time.toSeconds;

					hittable = false;
					drag = 0.002f;
					orbSize = 3.3f;
					puddleSize = 10f;
					layer = Layer.bullet - 2f;
					hitEffect = AstraFx.hitLiquid;
					shootEffect = AstraFx.shootLiquid;
				}}
			);

			addParts(new RegionPart("-barrel") {{
				under = true;
				moveY = -1f;
				children = Seq.with(
					new LiquidPart("-barrel-liquid") {{ under = true; }},
					new RegionPart("-barrel-top") {{ outline = false; }}
				);
			}});

			scaledHealth = 150f;
			armor = 3f;
			size = 3;
			range = 18.5f * tilesize;
			reload = 3f;
			fogRadiusMultiplier = 0.2f;
			shoot = new ShootAlternate(4f);
			shoot.shots = 4;
			liquidCapacity = 100f;
			consumeAmmoOnce = false;

			inaccuracy = 20f;
			shootCone = 60f;
			velocityRnd = 0.05f;
			recoil = 0f;

			shootEffect = null;
			loopSound = Sounds.shootSublimate;
		}};

		ballista = new AstraItemTurret("ballista") {{
			requirements(Category.turret, ItemStack.with(
				AstraItems.steel, 200,
				Items.copper, 250,
				AstraItems.magnetite, 160,
				Items.graphite, 180,
				Items.titanium, 125
			));
			buildCostMultiplier = 1.5f;

			ammo(
				AstraItems.iron, new BoltBulletType(10f, 150) {{
					height = 17f;
					width = 7f;
					buildingDamageMultiplier = 0.6f;
					pierceCap = 15;
					pierceDamageFactor = 1f / 15f;
					armorPenetration = 5f;
					knockback = 10f;

					trailLength = 7;
					frontColor = AstraPal.ironFront;
					backColor = AstraPal.ironBack;
				}},
				AstraItems.magnetite, new BoltBulletType(12f, 220) {{
					height = 18f;
					width = 7f;
					pierceCap = 10;
					pierceDamageFactor = 1f / 10f;
					rangeChange = 2f * tilesize;
					knockback = 12f;

					trailLength = 8;
					frontColor = AstraPal.magnetFront;
					backColor = AstraPal.magnetBack;
				}},
				AstraItems.steel, new BoltBulletType(10f, 320) {{
					height = 20f;
					width = 7.5f;
					buildingDamageMultiplier = 0.6f;
					pierceCap = 20;
					pierceDamageFactor = 1f / 20f;
					armorPenetration = 10f;
					knockback = 10f;

					trailWidth = 1.2f;
					trailLength = 8;
					frontColor = AstraPal.steelFront;
					backColor = AstraPal.steelBack;
				}},
				AstraItems.neodymium, new BoltBulletType(12f, 300) {{
					height = 19f;
					width = 7.5f;
					pierceCap = 15;
					pierceDamageFactor = 1f / 15f;
					rangeChange = 4.5f * tilesize;
					reloadMultiplier = 1.3f;
					knockback = 14f;

					trailWidth = 1.2f;
					trailLength = 9;
					frontColor = AstraPal.neoFront;
					backColor = AstraPal.neoBack;
				}}
			);

			scaledHealth = 160f;
			armor = 4;
			size = 3;
			range = 27.5f * tilesize;
			fogRadiusMultiplier = 0.2f;
			reload = 120f;
			maxAmmo = 12;

			rotateSpeed = 1.5f;
			shootCone = 2f;
			targetUnderBlocks = false;
			unitSort = UnitSorts.mostArmor;

			consumePower(4f);
			coolant = consumeCoolant(0.3f);
			coolantMultiplier = 2.5f;

			recoil = 4f;
			recoilTime = 100f;
			shootY = 0f;
			shake = 1.5f;

			ammoUseEffect = Fx.casing3;
			smokeEffect = Fx.shootBigSmoke;
			shootSound = Sounds.shootSmite;

			limitRange();
			railgunShootFx();
		}};

		// region UNITS

		primaryMechAssembler = new UnitFactory("primary-mech-assembler") {{
			requirements(Category.units, ItemStack.with(
				AstraItems.iron, 100,
				Items.lead, 80,
				Items.silicon, 75,
				Items.copper, 60
			));
			regionSuffix = "-mech";
			size = 3;
			consumePower(1.2f);

			plans = Seq.with(
				new UnitPlan(AstraUnitTypes.dicentra, 15f * Time.toSeconds, ItemStack.with(
					AstraItems.iron, 15,
					Items.silicon, 10,
					Items.lead, 10
				)),
				new UnitPlan(AstraUnitTypes.legion, 16f * Time.toSeconds, ItemStack.with(
					AstraItems.iron, 15,
					Items.pyratite, 10,
					Items.silicon, 15
				)),
				new UnitPlan(AstraUnitTypes.zenaida, 18f * Time.toSeconds, ItemStack.with(
					AstraItems.iron, 20,
					Items.metaglass, 15,
					Items.silicon, 10
				)),
				new UnitPlan(AstraUnitTypes.baeri, 16f * Time.toSeconds, ItemStack.with(
					AstraItems.iron, 20,
					Items.silicon, 10,
					Items.graphite, 5
				))
			);
		}};

		primaryTankAssembler = new UnitFactory("primary-tank-assembler") {{
			requirements(Category.units, ItemStack.with(
				AstraItems.iron, 140,
				AstraItems.magnetite, 50,
				Items.silicon, 100,
				Items.lead, 110
			));
			regionSuffix = "-tank";
			scaledHealth = 30f;
			size = 5;
			consumePower(2.1f);

			plans = Seq.with(
				new UnitPlan(AstraUnitTypes.hymeno, 18f * Time.toSeconds, ItemStack.with(
					AstraItems.iron, 15,
					Items.copper, 20,
					Items.silicon, 25
				)),
				new UnitPlan(AstraUnitTypes.aculei, 22f * Time.toSeconds, ItemStack.with(
					AstraItems.iron, 25,
					Items.silicon, 20,
					Items.lead, 25
				)),
				new UnitPlan(AstraUnitTypes.meissa, 24f * Time.toSeconds, ItemStack.with(
					AstraItems.magnetite, 20,
					Items.silicon, 20,
					Items.copper, 30
				)),
				new UnitPlan(AstraUnitTypes.arbalest, 26f * Time.toSeconds, ItemStack.with(
					AstraItems.iron, 20,
					Items.silicon, 20,
					Items.graphite, 15
				))
			);
		}};

		primaryAirAssembler = new UnitFactory("primary-air-assembler") {{
			requirements(Category.units, ItemStack.with(
				AstraItems.iron, 80,
				Items.silicon, 70,
				Items.lead, 50,
				Items.copper, 75
			));
			regionSuffix = "-air";
			size = 3;
			consumePower(1.6f);

			plans = Seq.with(
				new UnitPlan(AstraUnitTypes.asilis, 15f * Time.toSeconds, ItemStack.with(
					Items.lead, 25,
					Items.silicon, 10
				)),
				new UnitPlan(AstraUnitTypes.fledge, 18f * Time.toSeconds, ItemStack.with(
					Items.lead, 20,
					Items.silicon, 10,
					Items.titanium, 15
				))
			);
		}};

		primaryAirshipAssembler = new UnitFactory("primary-airship-assembler") {{
			requirements(Category.units, ItemStack.with(
				AstraItems.iron, 125,
				AstraItems.magnetite, 60,
				Items.silicon, 100,
				Items.copper, 120
			));
			regionSuffix = "-airship";
			scaledHealth = 30f;
			size = 5;
			consumePower(2.5f);

			plans = Seq.with(
				new UnitPlan(AstraUnitTypes.dromai, 18f * Time.toSeconds, ItemStack.with(
					Items.lead, 20,
					Items.silicon, 20,
					Items.graphite, 15
				)),
				new UnitPlan(AstraUnitTypes.milvus, 21f * Time.toSeconds, ItemStack.with(
					AstraItems.iron, 25,
					Items.lead, 25,
					Items.silicon, 20
				))
			);
		}};

		// TODO rapid assembly module

		secondaryMechAssembler = new DynamicReconstructor("secondary-mech-assembler") {{
			requirements(Category.units, ItemStack.with(
				AstraItems.iron, 150,
				AstraItems.magnetite, 80,
				Items.silicon, 100,
				Items.graphite, 120,
				Items.lead, 120
			));
			regionSuffix = "-mech";
			scaledHealth = 45f;
			armor = 1f;
			size = 3;
			consumePower(4.5f);

			addUpgrade(AstraUnitTypes.dicentra, AstraUnitTypes.achillion, 18f * Time.toSeconds, ItemStack.with(
				AstraItems.iron, 30,
				Items.silicon, 30,
				Items.graphite, 25
			));
			addUpgrade(AstraUnitTypes.legion, AstraUnitTypes.decanus, 18f * Time.toSeconds, ItemStack.with(
				Items.graphite, 30,
				Items.silicon, 30,
				Items.pyratite, 25
			));
			addUpgrade(AstraUnitTypes.zenaida, AstraUnitTypes.trexon, 20f * Time.toSeconds, ItemStack.with(
				Items.metaglass, 35,
				Items.silicon, 30,
				Items.titanium, 20
			));
			addUpgrade(AstraUnitTypes.baeri, AstraUnitTypes.vorhies, 19f * Time.toSeconds, ItemStack.with(
				Items.silicon, 30,
				Items.pyratite, 20,
				Items.graphite, 30
			));
		}};

		secondaryTankAssembler = new DynamicReconstructor("secondary-tank-assembler") {{
			requirements(Category.units, ItemStack.with(
				AstraItems.iron, 200,
				AstraItems.magnetite, 100,
				Items.titanium, 90,
				Items.silicon, 125,
				Items.graphite, 130
			));
			regionSuffix = "-tank";
			scaledHealth = 35f;
			armor = 1f;
			size = 5;
			consumePower(6f);

			addUpgrade(AstraUnitTypes.hymeno, AstraUnitTypes.vitex, 20f * Time.toSeconds, ItemStack.with(
				AstraItems.iron, 30,
				Items.titanium, 20,
				Items.silicon, 35,
				Items.copper, 60
			));
			addUpgrade(AstraUnitTypes.aculei, AstraUnitTypes.echidna, 22f * Time.toSeconds, ItemStack.with(
				AstraItems.iron, 70,
				Items.silicon, 30,
				Items.graphite, 45
			));
			addUpgrade(AstraUnitTypes.meissa, AstraUnitTypes.saiph, 23f * Time.toSeconds, ItemStack.with(
				AstraItems.iron, 40,
				AstraItems.lithium, 20,
				Items.silicon, 30,
				Items.metaglass, 35
			));
			addUpgrade(AstraUnitTypes.arbalest, AstraUnitTypes.bartizan, 25f * Time.toSeconds, ItemStack.with(
				AstraItems.iron, 30,
				AstraItems.magnetite, 50,
				Items.silicon, 30
			));
		}};

		secondaryAirAssembler = new DynamicReconstructor("secondary-air-assembler") {{
			requirements(Category.units, ItemStack.with(
				AstraItems.iron, 130,
				AstraItems.magnetite, 90,
				Items.silicon, 100,
				Items.graphite, 100,
				Items.copper, 125
			));
			regionSuffix = "-air";
			scaledHealth = 45f;
			armor = 1f;
			size = 3;
			consumePower(4.8f);

			addUpgrade(AstraUnitTypes.fledge, AstraUnitTypes.newt, 20f * Time.toSeconds, ItemStack.with(
				Items.lead, 35,
				Items.silicon, 30,
				Items.titanium, 25
			));
		}};

		secondaryAirshipAssembler = new DynamicReconstructor("secondary-airship-assembler") {{
			requirements(Category.units, ItemStack.with(
				AstraItems.iron, 180,
				AstraItems.magnetite, 110,
				Items.titanium, 100,
				Items.silicon, 120,
				Items.copper, 140
			));
			regionSuffix = "-airship";
			scaledHealth = 35f;
			armor = 1f;
			size = 5;
			consumePower(6.4f);

			addUpgrade(AstraUnitTypes.milvus, AstraUnitTypes.pandion, 23f * Time.toSeconds, ItemStack.with(
				AstraItems.iron, 35,
				Items.silicon, 30,
				Items.graphite, 35
			));
		}};

		tertiaryGroundAssembler = new DynamicReconstructor("tertiary-ground-assembler") {{
			requirements(Category.units, ItemStack.with(
				AstraItems.steel, 300,
				AstraItems.magnetite, 225,
				Items.graphite, 320,
				Items.titanium, 240,
				Items.silicon, 250,
				Items.lead, 360
			));
			regionSuffix = "-tank";
			scaledHealth = 42.5f;
			armor = 3f;
			size = 5;
			consumePower(10.2f);

			addUpgrade(AstraUnitTypes.trexon, AstraUnitTypes.oriolus, 40f * Time.toSeconds, ItemStack.with(
				AstraItems.steel, 60,
				AstraItems.magnetite, 55,
				Items.silicon, 80,
				Items.titanium, 50
			));
			addUpgrade(AstraUnitTypes.achillion, AstraUnitTypes.strelitz, 38f * Time.toSeconds, ItemStack.with(
				AstraItems.steel, 75,
				Items.graphite, 50,
				Items.silicon, 80,
				Items.titanium, 60
			));
			addUpgrade(AstraUnitTypes.decanus, AstraUnitTypes.centurion, 39f * Time.toSeconds, ItemStack.with(
				Items.graphite, 80,
				Items.silicon, 90,
				AstraItems.lithium, 50,
				Items.blastCompound, 40
			));

			// Tank T3 Upgrades
			addUpgrade(AstraUnitTypes.echidna, AstraUnitTypes.pilos, 60f * Time.toSeconds, ItemStack.with(
				AstraItems.steel, 140,
				AstraItems.magnetite, 120,
				Items.plastanium, 100,
				Items.silicon, 180
			));
		}};

		tertiaryAirAssembler = new DynamicReconstructor("tertiary-airship-assembler") {{
			requirements(Category.units, BuildVisibility.sandboxOnly, ItemStack.with(
				AstraItems.steel, 280,
				AstraItems.magnetite, 210,
				AstraItems.lithium, 240,
				Items.graphite, 300,
				Items.silicon, 225,
				Items.copper, 350
			));
			regionSuffix = "-airship";
			scaledHealth = 42.5f;
			armor = 3f;
			size = 5;
			consumePower(11f);

			addUpgrade(AstraUnitTypes.pandion, UnitTypes.zenith, 40f * Time.toSeconds, ItemStack.with(
				AstraItems.steel, 60,
				AstraItems.lithium, 60,
				Items.silicon, 80,
				Items.titanium, 60
			));
		}};

		// region EXTRAS

		omegafactory = new GenericCrafter("omegafactory") {{
			requirements(Category.crafting, BuildVisibility.sandboxOnly, ItemStack.with(AstraItems.testium, 1500));
			hideDetails = false;
			health = 10000000;
			armor = 100f;
			size = 3;
			fogRadius = 10;
			hasItems = true;
			itemCapacity = 100;

			consumeItem(AstraItems.testium, 1);
			craftTime = 6f;
			outputItems = ItemStack.with(
				AstraItems.iron, 10,
				Items.graphite, 10,
				Items.silicon, 10,
				Items.metaglass, 10,
				Items.pyratite, 10,
				AstraItems.magnetite, 10,
				Items.oxide, 10,
				Items.plastanium, 10,
				AstraItems.steel, 10,
				Items.blastCompound, 10,
				Items.carbide, 10,
				AstraItems.crystaglass, 10,
				AstraItems.nuclearRod, 10,
				Items.phaseFabric, 10,
				Items.surgeAlloy, 10,
				AstraItems.aerogel, 10,
				AstraItems.astranium, 10
			);

			drawer = new DrawMulti(new DrawRegion("-bottom"), new DrawPlasmaBall() {{
				color = AstraPal.testPink;
				lifetime = 20f;
				particles = 20;
				ballRad = 2.5f;
			}}, new DrawDefault());
		}};

		uberwall = new EffectWall("uberwall") {{
			requirements(Category.defense, BuildVisibility.sandboxOnly, ItemStack.with(AstraItems.testium, 500));
			hideDetails = false;
			health = 1000000000;
			armor = 10000f;
			size = 2;
			fogRadius = 10;

			lightningChance = 1f;
			lightningDamage = 100000f;
			lightningLength = 100;
			lightningColor = AstraPal.testPink;
			chanceDeflect = 100f;
			effectRange = 80f;
			effectStrength = 100000f;
			effect = build -> {
				Units.nearbyEnemies(build.team, build.x, build.y, effectRange, unit -> {
					build.heal(unit.health);
					unit.damage(effectStrength * Time.delta / 60f);
				});
				Seq<Bullet> bullets = Groups.bullet.intersect(build.x - effectRange, build.y - effectRange, effectRange * 2, effectRange * 2);
				for (Bullet bullet : bullets) {
					if (bullet.team != build.team && bullet.type.hittable) {
						bullet.vel.setAngle(Angles.moveToward(bullet.rotation(), bullet.angleTo(build), 100f * Time.delta));
					}
				}
			};

			effectColor = AstraPal.testPink;
			effectAlpha = 0.1f;
			lightAlpha = 0.2f;
			effectStat = Stat.damage;
		}};

		superRouter = new SuperRouter("super-router") {{
			requirements(Category.distribution, BuildVisibility.sandboxOnly, ItemStack.with(AstraItems.testium, 200));
			hideDetails = false;
			health = 1;
			fogRadius = 10;

			speed = 1000f;
			routateSpeed = 4f;
			range = 160f;
			bullet = new LaserBoltBulletType(8f, 10000f) {{
				lifetime = 60f;
				backColor = AstraPal.testPink;
				frontColor = Color.white;
				smokeEffect = hitEffect = despawnEffect = AstraFx.colorLaser;
			}};

			color = AstraPal.testPink;
			circles = new DrawCircles() {{
				color = AstraPal.testPink.cpy().a(0.3f);
				strokeMax = 2.5f;
				radius = 6f;
				amount = 1;
				timeScl = 100f;
			}};
		}};

		testblaster = new ItemTurret("testblaster") {{
			requirements(Category.turret, BuildVisibility.sandboxOnly, ItemStack.with(AstraItems.testium, 1000));
			hideDetails = false;

			ammo(
				AstraItems.testium, new BasicBulletType(10f, 10000000) {{
					lifetime = 100f;
					width = 20f;
					height = 25f;
					pierceCap = 100;
					ammoMultiplier = 10;
					frontColor = AstraPal.testPinkDark;
					backColor = AstraPal.testPink;
				}},
				AstraItems.lithium, new BasicBulletType(8f, 1) {{
					status = AstraStatusEffects.enraged;
					statusDuration = 10f * Time.toSeconds;
					reloadMultiplier = 0.05f;
				}},
				AstraItems.iron, new BasicBulletType(8f, 1) {{
					status = AstraStatusEffects.reinforced;
					statusDuration = 10f * Time.toSeconds;
					reloadMultiplier = 0.05f;
				}},
				AstraItems.steel, new BasicBulletType(8f, 1) {{
					status = AstraStatusEffects.breached;
					statusDuration = 10f * Time.toSeconds;
					reloadMultiplier = 0.05f;
				}},
				AstraItems.magnetite, new BasicBulletType(8f, 1) {{
					status = AstraStatusEffects.magnetized;
					statusDuration = 10f * Time.toSeconds;
					reloadMultiplier = 0.05f;
				}},
				AstraItems.nuclearRod, new BasicBulletType(8f, 1) {{
					status = AstraStatusEffects.irradiated;
					statusDuration = 10f * Time.toSeconds;
					reloadMultiplier = 0.05f;
				}},
				AstraItems.crystals, new BasicBulletType(8f, 1) {{
					status = AstraStatusEffects.overcharged;
					statusDuration = 2f * Time.toSeconds;
					reloadMultiplier = 0.1f;
				}},
				Items.titanium, new BasicBulletType(6f, 10) {{
					width = 3f;
					height = 5f;
					reloadMultiplier = 1.5f;
					rangeChange = -100f;
					shoot = new ShootAlternate(2f);
					trailLength = 4;
					trailWidth = 0.5f;

					shootSoundVolume = 0.2f;
				}}
			);

			drawer = new DrawTurret() {{
				parts.add(new RegionPart("-barrel") {{
					progress = PartProgress.recoil;
					under = true;
					moveY = -5f;
				}});
			}};

			maxAmmo = 1000;
			recoil = 2.5f;
			reload = 6f;
			rotateSpeed = 10f;
			shootCone = 10f;
			range = 320f;
			size = 2;
			health = 100000000;
			shootY = 7.5f;

			ammoUseEffect = Fx.none;
			shootSound = Sounds.shootMissile;

			limitRange();
		}};

		ohno = new GenericBlock("ohno") {{
			requirements(Category.logic, BuildVisibility.sandboxOnly, ItemStack.with(AstraItems.testium, 1));
			hideDetails = false;
			health = 1;
			drawer = new DrawVerticalPump() {{ downTime = 0.5f; }
				@Override public void drawPlan(Block block, BuildPlan plan, Eachable<BuildPlan> list) { block.drawDefaultPlanRegion(plan, list); }
			};
		}};

		for (Block block : content.blocks()) {
			if (block instanceof BaseModularBlock m) {
				var types = m.getModuleTypes();
				if (types.contains(ModularType.cooled)) cooledBlocks.add(block);
				if (types.contains(ModularType.heat)) heatedBlocks.add(block);
			}
		}
	}
}