package astramod.content;

import arc.struct.*;
import arc.util.Log;
import mindustry.content.*;
import mindustry.ctype.UnlockableContent;
import mindustry.game.Objectives.*;

import static mindustry.content.TechTree.*;
import static astramod.content.AstraBlocks.*;
import static astramod.content.AstraUnitTypes.*;
import static astramod.content.AstraSectorPresets.*;

public class AzirisTechTree {
	public static final Runnable none = () -> { };

	public static void load() {
		Log.info("Loading tech tree");

		AstraPlanets.aziris.techTree = nodeRoot("aziris", coreNode, () -> {
			node(coreHub, research(platedTitaniumWallLarge, platedContainer), () -> {
				node(coreNexus, research(steelWallLarge, platedVault), () -> {
					// Core Matrix
				});
			});

			node(smelterModule, research(ironFurnace), () -> {
				node(fabricatorModule, research(castIronPress, castIronSmelter, castIronKiln), () -> {
					node(rtgModule, research(largePowerCell), none);
				});
				node(storageModule, research(platedContainer), () -> {
					node(storageModuleLarge, research(platedVault), none);
				});
				node(controlModule, research(primaryMechAssembler), () -> {
					node(gathererModule, research(primaryAirAssembler), () -> {
						node(initiateModule, research(mendBeam), () -> {
							node(wardModule, research(coreNexus), none);
						});
						node(seekerModule, research(coreHub), none);
					});
				});
				node(defenseModule, research(seekerModule, mortar), () -> {
					node(shieldModule, research(wardModule), none);
				});
			});

			node(hematiteConveyor, () -> {
				node(hematiteJunction, () -> {
					node(hematiteRouter);
				});
				node(ironConveyor, () -> {
					node(ironJunction, () -> {
						node(ironBridge, () -> {
							node(ironUnloader, research(platedContainer), none);
						});
					});
					node(ironRouter, () -> {
						node(ironDistributor);
						node(ironOverflowGate, () -> {
							node(ironUnderflowGate);
						});
						node(ironSorter, () -> {
							node(invertedIronSorter);
						});
						node(platedContainer, () -> {
							node(platedVault, research(coreHub, durasteelConveyor), () -> {
								node(platedCrypt, research(coreNexus, platedDistributor), none);
							});
						});
					});
					node(durasteelConveyor, () -> {
						node(platedSteelConveyor, () -> {
							node(platedJunction, research(ironJunction), () -> {
								node(platedBridge, research(ironBridge), none);
							});
							node(platedRouter, research(ironRouter), () -> {
								node(platedDistributor, research(ironDistributor), none);
								node(platedOverflowGate, research(ironOverflowGate), () -> {
									node(platedUnderflowGate, research(ironUnderflowGate), none);
								});
								node(platedSorter, research(ironSorter), () -> {
									node(invertedPlatedSorter, research(invertedIronSorter), none);
								});
							});
						});
					});
					node(bulkConveyor, () -> {
						node(surgeBulkConveyor, () -> {
							node(surgeBulkJunction, research(platedJunction), none);
							node(surgeBulkRouter, research(platedRouter), none);
						});
					});
				});
			});

			node(compactDrill, () -> {
				node(ironDrill, research(ironFurnace), () -> {
					node(augerDrill, research(steelForge), () -> {
						node(plasmaDrill, research(plasmaEnergizer), () -> {
							node(excavationDrill, research(astraniumForge), none);
						});
						node(frackingDrill, research(turbinePump), none);
					});
				});
				node(compactBore, research(hematiteConveyor), () -> {
					node(ironBore, research(ironFurnace), () -> {
						node(laserBore, research(steelForge), () -> {
							node(pulseBore, research(plasmaEnergizer), none);
						});
					});
				});
			});

			node(compactPump, research(compactBore), () -> {
				node(turbinePump, research(wavePipeline), () -> {
					node(jetstreamPump, research(steelTank), () -> {
						node(tidalPump, research(tidalPipeline), none);
					});
				});
				node(ripplePipeline, research(hematiteConveyor), () -> {
					node(wavePipeline, research(ironConveyor), () -> {
						node(jetPipeline, research(durasteelConveyor), () -> {
							node(crystalPipeline, research(platedSteelConveyor), () -> {
								node(tidalPipeline, research(crystalTank), () -> {
									node(tidalJunction, research(crystalJunction), none);
									node(tidalRouter, research(crystalRouter), none);
								});
								node(crystalJunction, research(waveJunction), () -> {
									node(crystalBridge, research(waveBridge), none);
								});
								node(crystalRouter, research(waveRouter), none);
							});
							node(jetJunction, () -> {
								node(jetRouter);
							});
						});
						node(waveJunction, () -> {
							node(waveRouter);
							node(waveBridge);
						});
					});
					node(rippleJunction, () -> {
						node(rippleRouter);
					});
				});
				node(ironTank, research(wavePipeline), () -> {
					node(steelTank, research(jetPipeline), () -> {
						node(crystalTank, research(crystalPipeline), none);
					});
				});
			});

			node(ironFurnace, research(compactDrill), () -> {
				node(castIronPress, research(windTurbine), () -> {
					node(plastaniumCompressor, research(magnetiteSynthesizer, castIronKiln), () -> {
						node(phaseWeaver, research(magnetiteSynthesizer, purificationSmelter), () -> {
							node(phaseLoom, research(plasmaDrill, crystalReactor, formulationMixer), none);
						});
						node(plastaniumFabricator, research(hydraulicPress, oilPlant, explosivesRefinery), () -> {
							node(vacuumChamber, research(plasmaEnergizer, cryofluidProcessor, crystalTank), none);
						});
					});
					node(hydraulicPress, research(plastaniumCompressor, repulsionGenerator, jetPipeline), none);
				});
				node(castIronSmelter, research(windTurbine), () -> {
					node(steelForge, research(coalPlant, ironDrill), () -> {
						node(surgeArcFurnace, research(augerDrill, purificationSmelter, steamEngine), () -> {
							node(surgeArcCrucible, research(highCapacityPowerCell, steelFoundry, plasmaEnergizer), none);
							node(astraniumForge, research(crystaglassKiln, platedSurgeWallLarge, enrichmentPlant), none);
						});
						node(steelFoundry, research(AstraItems.vanadium, surgeArcFurnace, oilPlant), none);
					});
					node(purificationSmelter, research(blastFurnace, geothermalPlant, steelWallLarge), none);
				});
				node(castIronKiln, research(windTurbine), () -> {
					node(crystaglassKiln, research(AstraItems.crystals, blastFurnace, platedPlastaniumWallLarge), none);
					node(cryofluidBlender, research(turbinePump, ironTank), () -> {
						node(ferrofluidMixer, research(Liquids.oil, steelTank, formulationMixer), none);
						node(cryofluidProcessor, research(hydraulicPress, steelTank, jetPipeline), none);
					});
				});
				node(castIronMixer, research(windTurbine), () -> {
					node(magnetiteSynthesizer, research(castIronPress), () -> {
						node(plasmaEnergizer, research(crystalPipeline, hydrogenPlant, crystalReactor), none);
					});
					node(explosivesRefinery, research(exothermicReactor, incendiaryMine), none);
					node(formulationMixer, research(ember, magnetiteSynthesizer), none);
				});
				node(hydrogenPlant, research(coalPlant, ironTank), none);
				node(blastFurnace, research(steelForge, castIronMixer, platedTitaniumWallLarge), none);
			});

			node(windTurbine, () -> {
				node(wireRelay, () -> {
					node(powerRelay, () -> {
						node(switchRelay);
						node(largePowerRelay, () -> {
							node(relayTower);
						});
					});
					node(powerCell, () -> {
						node(largePowerCell, research(steamTurbine), () -> {
							node(highCapacityPowerCell, research(steamEngine), () -> {
								node(erythronitePowerCell, research(crystalReactor), none);
							});
						});
					});
					node(largeWireRelay, research(largePowerRelay), none);
				});
				node(solarCell, () -> {
					node(solarCellLarge, () -> {
						node(solarArray);
					});
				});
				node(coalPlant, research(compactPump, ironFurnace), () -> {
					node(oilPlant, research(steelTank, steelForge), () -> {
						node(fissionReactor, research(crystalReactor, enrichmentPlant), () -> {
							node(thermalSink, research(geothermalPlant), none);
							node(coolantPump, research(jetstreamPump), none);
							node(nuclearSteamTower, research(steamEngine), none);
						});
					});
					node(geothermalPlant, research(turbinePump, castIronKiln), none);
				});
				node(steamTurbine, research(coalPlant, ripplePipeline), () -> {
					node(exothermicReactor, research(castIronMixer, ironBore), () -> {
						node(crystalReactor, research(steamEngine, laserBore), none);
					});
					node(repulsionGenerator, research(magnetiteSynthesizer, windTurbineLarge), () -> {
						node(fusionReactor, research(fissionReactor, plasmaEnergizer), () -> {
							node(heliumDiverter, research(tidalPipeline), none);
							node(hydrogenBreeder, research(exothermicReactor), none);
						});
					});
					node(steamEngine, research(oilPlant, windTurbineLarge), none);
				});
				node(lamp);
				node(windTurbineLarge, research(powerRelay), none);
			});

			node(dart, () -> {
				node(viper, research(compactBore), () -> {
					
				});
				node(ember, research(Items.coal, ironDrill), () -> {
					node(incendiaryMine, research(castIronMixer), () -> {
						node(blastMine, research(explosivesRefinery), () -> {
							node(fragMine, research(plastaniumCompressor), () -> {
								node(largeFragMine, research(plastaniumFabricator), none);
							});
							node(navalMine, /* research(primaryShipyard), */ none);
						});
						node(surgeMine, research(surgeArcFurnace), () -> {
							node(magneticMine, research(astraniumForge), none);
						});
					});
				});
				node(mortar, research(castIronPress), () -> {
					node(ballista, research(largePowerRelay, repulsionGenerator, magnetiteSynthesizer), none);
				});
				node(bolt, research(ironConveyor, coreHub), () -> {
					node(monsoon, research(turbinePump, steelTank), none);
				});
				node(mendBeam, research(castIronSmelter, wireRelay), () -> {
					node(mendDome, research(crystalReactor, largeWireRelay), none);
				});
				node(detector, research(windTurbine), () -> {
					node(sensorArray, research(magnetiteSynthesizer), () -> {
						node(advancedSensorArray, research(repulsionGenerator), none);
					});
				});
			});

			node(hematiteWall, () -> {
				node(hematiteWallLarge);
				node(ironWall, () -> {
					node(ironWallLarge, () -> {
						node(ironDoor, research(primaryMechAssembler), none);
					});
					node(platedTitaniumWall, () -> {
						node(platedTitaniumWallLarge);
						node(steelWall, () -> {
							node(steelWallLarge);
							node(platedSurgeWall, () -> {
								node(platedSurgeWallLarge);
								node(astraniumWall, () -> {
									node(astraniumWallLarge);
								});
							});
						});
						node(platedPlastaniumWall, () -> {
							node(platedPlastaniumWallLarge);
							node(platedThoriumWall, () -> {
								node(platedThoriumWallLarge);
							});
							node(platedPhaseWall, () -> {
								node(platedPhaseWallLarge);
								node(phaseDoor, research(ironDoor), none);
								node(aerotechWall, () -> {
									node(aerotechWallLarge);
								});
							});
						});
					});
				});
			});

			node(primaryMechAssembler, research(castIronSmelter), () -> {
				node(dicentra, () -> {
					node(achillion, () -> {
						node(strelitz);
					});
				});
				node(legion, () -> {
					node(decanus, () -> {
						node(centurion);
					});
				});
				node(zenaida, () -> {
					node(trexon, () -> {
						node(oriolus);
					});
				});
				node(baeri, () -> {
					node(vorhies);
				});
				node(primaryTankAssembler, research(detector, castIronPress), () -> {
					node(hymeno, () -> {
						node(vitex);
					});
					node(aculei, () -> {
						node(echidna);
					});
					node(arbalest, () -> {
						node(bartizan);
					});
					node(meissa, () -> {
						node(saiph);
					});
					node(secondaryTankAssembler);
				});
				node(primaryAirAssembler, research(coalPlant), () -> {
					node(asilis);
					node(fledge, () -> {
						node(newt);
					});
					node(primaryAirshipAssembler, research(Items.titanium), () -> {
						node(dromai);
						node(milvus, () -> {
							node(pandion);
						});
						node(secondaryAirshipAssembler);
					});
					node(secondaryAirAssembler, () -> {
						node(tertiaryAirAssembler);
					});
				});
				node(secondaryMechAssembler, () -> {
					node(tertiaryGroundAssembler);
				});
			});

			node(pointOne, () -> {
				node(stoneMesa);
				node(hardstoneCanyon);
				node(mines);
			});

			nodeProduce(AstraItems.hematite, () -> {
				nodeProduce(Items.copper, () -> {
					nodeProduce(AstraItems.lithium, () -> {
						nodeProduce(AstraItems.crystals, none);
						nodeProduce(Items.surgeAlloy, none);
					});
					nodeProduce(Liquids.water, () -> {
						nodeProduce(AstraFluids.steam, () -> {
							nodeProduce(Liquids.hydrogen, () -> {
								nodeProduce(AstraFluids.plasma, () -> {
									nodeProduce(AstraFluids.helium, none);
								});
							});
						});
						nodeProduce(Liquids.oil, () -> {
							nodeProduce(Items.plastanium, none);
							nodeProduce(AstraFluids.ferrofluid, none);
						});
					});
				});
				nodeProduce(Items.lead, () -> {
					nodeProduce(Items.metaglass, () -> {
						nodeProduce(AstraItems.crystaglass, none);
					});
					nodeProduce(Items.titanium, () -> {
						nodeProduce(AstraItems.vanadium, none);
						nodeProduce(Items.thorium, () -> {
							nodeProduce(AstraItems.neodymium, () -> {
								nodeProduce(AstraItems.astranium, none);
							});
							nodeProduce(Items.phaseFabric, () -> {
								nodeProduce(AstraItems.aerogel, none);
							});
							nodeProduce(AstraItems.nuclearRod, none);
						});
						nodeProduce(Liquids.cryofluid, none);
					});
				});
				nodeProduce(AstraItems.iron, () -> {
					nodeProduce(AstraItems.steel, () -> {
						nodeProduce(Items.tungsten, none);
					});
				});
				nodeProduce(Items.coal, () -> {
					nodeProduce(Items.graphite, () -> {
						nodeProduce(AstraItems.magnetite, none);
					});
					nodeProduce(Items.pyratite, () -> {
						nodeProduce(Items.blastCompound, none);
					});
				});
				nodeProduce(Items.sand, () -> {
					nodeProduce(Items.silicon, none);
				});
				nodeProduce(Items.scrap, () -> {
					nodeProduce(Liquids.slag, none);
				});
			});
		});
	};

	public static Seq<Objective> research(UnlockableContent... content) {
		Seq<Objective> r = new Seq<>();
		for (UnlockableContent c : content) {
			if (c != null) r.add(new Research(c));
			else Log.warn("Null requisite detected in tech tree.");
		}
		return r;
	}
}