package com.extendedfeatures;

import com.gregtechceu.gtceu.client.renderer.machine.DynamicRenderManager;
import com.extendedfeatures.client.integration.terminals.GTCEuTerminalsPlugin;
import com.extendedfeatures.client.internal.logic.multiblock.fisher.FisherTankRender;
import com.extendedfeatures.init.features.MultiParts;
import com.extendedfeatures.client.misc.RecipeTypes;
import com.extendedfeatures.client.misc.ConfigClass;
import com.extendedfeatures.client.internal.visual.PacketManager;
import com.extendedfeatures.init.features.Multiblocks;
import com.extendedfeatures.init.features.UniversalCircuits;

import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;

import com.tterrag.registrate.util.entry.ItemEntry;

import net.minecraft.resources.ResourceLocation;

import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import net.minecraftforge.fml.loading.FMLEnvironment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

@Mod(ExtendedFeaturesCore.MOD_ID)
@SuppressWarnings("all")
public class ExtendedFeaturesCore {

    public static final String MOD_ID = "extendedfeatures";
    public static final Logger EFLogger = LogManager.getLogger();
    public static final GTRegistrate ExtendedFeaturesRegister = GTRegistrate.create(ExtendedFeaturesCore.MOD_ID);

    public ExtendedFeaturesCore() {

        ConfigClass.init();

        if (FMLEnvironment.dist == Dist.CLIENT) {
            DynamicRenderManager.register(ExtendedFeaturesCore.id("region_block"), FisherTankRender.TYPE);
        }

        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        UniversalCircuits.register(modEventBus);

        ExtendedFeaturesRegister.registerRegistrate();

        // Has to be executed before common setup
        PacketManager.register();

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);
        modEventBus.addListener(this::onBuildCreativeTab);

        modEventBus.addGenericListener(GTRecipeType.class, this::registerRecipeTypes);
        modEventBus.addGenericListener(MachineDefinition.class, this::registerMachines);

        MinecraftForge.EVENT_BUS.register(this);

    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(ExtendedFeaturesCore.MOD_ID, path);
    }

    // tracks "isHighTier" condition from GTCEu
    private void onBuildCreativeTab(BuildCreativeModeTabContentsEvent event) {
        if (!event.getTabKey().location().getNamespace().equals(ExtendedFeaturesCore.MOD_ID)) return;
        if (GTCEuAPI.isHighTier()) return;

        List<ItemEntry<Item>> hideHighTier = new ArrayList<>();
        hideHighTier.addAll(UniversalCircuits.getUniversalHighTierCircuits());
        hideHighTier.forEach(entry -> event.getEntries().remove(entry.asStack()));
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> EFLogger.info("Hello from FMLCommonSetupEvent!"));
        if ((ModList.get().isLoaded("gtceuterminal")) && ConfigClass.INSTANCE.MachinesConfig.areWirelessOpticalHatchesEnabled != false)  {
            GTCEuTerminalsPlugin.init();
        }
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        EFLogger.info("If you see this, congrats, the addon has been loaded!");
    }

    private void registerRecipeTypes(GTCEuAPI.RegisterEvent<ResourceLocation, GTRecipeType> event) {
        RecipeTypes.init();
    }

    private void registerMachines(GTCEuAPI.RegisterEvent<ResourceLocation, MachineDefinition> event) {
        Multiblocks.init();
        MultiParts.init();
    }

}
