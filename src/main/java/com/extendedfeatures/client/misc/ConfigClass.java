package com.extendedfeatures.client.misc;

import com.extendedfeatures.ExtendedFeaturesCore;
import dev.toma.configuration.config.Config;
import dev.toma.configuration.config.ConfigHolder;
import dev.toma.configuration.config.Configurable;
import dev.toma.configuration.config.format.ConfigFormats;

import static dev.toma.configuration.Configuration.registerConfig;

@Config(id = ExtendedFeaturesCore.MOD_ID)
public class ConfigClass {

    public static ConfigClass INSTANCE;
    public static ConfigHolder<ConfigClass> CONFIG_HOLDER;

    public static void init() {
        CONFIG_HOLDER = registerConfig(ConfigClass.class, ConfigFormats.yaml());
        INSTANCE = CONFIG_HOLDER.getConfigInstance();
    }

    @Configurable
    @Configurable.Comment("ConfigClass Toggles for MultiblocksConfig")
    public MultiblocksToggles MultiblocksConfig = new MultiblocksToggles();

    @Configurable
    @Configurable.Comment("ConfigClass Toggles for Normal MultiParts")
    public MachineToggles MachinesConfig = new MachineToggles();

    public static class MultiblocksToggles {

        @Configurable
        @Configurable.Comment({
                "Whether the Robust Alloy Materializer is Enabled",
                "Default = True"
        })
        public boolean isRobustAlloyMaterializerEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Large Cracking Machine is Enabled",
                "Default = True"
        })
        public boolean isLargeCrackingMachineEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Synthesis Vessel is Enabled",
                "Default = True"
        })
        public boolean isSynthesisVesselEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Large Pyrolysis Oven is Enabled",
                "Default = True"
        })
        public boolean isLargePyrolysisOvenEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Expanded Assembly Line is Enabled",
                "Default = True"
        })
        public boolean isExpandedAssemblyLineEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Rock Processing Plant is Enabled",
                "§8Tip: Controller recipe should have a large macerator, large centrifuge and large electrolyzer",
                "Default = True"
        })
        public boolean isRockProcessingPlantEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Industrial Greenhouse is Enabled",
                "Default = True"
        })
        public boolean isIndustrialGreenhouseEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Artifical Conservatory (IV Greenhouse) is Enabled",
                "Default = True"
        })
        public boolean isArtificialConservatoryEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Disassembler is enabled",
                "§cUniversal Circuits MUST be enabled",
                "Default = True"
        })
        public boolean isDisassemblerEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Large Air Collector is Enabled",
                "Default = True"
        })
        public boolean isLargeGasCollectorEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Matrix Data Relay is Enabled",
                "§cRequires Wireless Optical Hatches enabled",
                "Default = True"
        })
        public boolean isMatrixDataRelayEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Energy Distribution Center is Enabled",
                "Default = True"
        })
        public boolean isPowerTransformerEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Fisher Multiblock is Enabled",
                "Default = True"
        })
        public boolean isFisherEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Dual Oversized Computation Array is Enabled",
                "Default = True"
        })
        public boolean isDOCAEnabled = true;

    }

    public static class MachineToggles {

        @Configurable
        @Configurable.Comment({
                "Whether the Expanded Data Access Hatches are Enabled",
                "Default = True"
        })
        public boolean areExpandedDataAccessHatchesEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Wireless Optical Hatches are Enabled",
                "Default = True"
        })
        public boolean areWirelessOpticalHatchesEnabled = true;

        @Configurable
        @Configurable.Comment({
                "Whether the Configurable Cleaning Maintenance Hatch is Enabled",
                "Default = True"
        })
        public boolean isCCMHatchEnabled = true;

    }

    @Configurable
    @Configurable.Comment({ "Whether the Universal Circuits are Enabled" })
    public boolean areUniversalCircuitsEnabled = true;

    @Configurable
    @Configurable.Comment({
            "Whether Wireless Optical Hatches must link only to Data Access Hatches that are part of a Matrix Data Relay multiblock",
            "If false, the linking behavior is reverted to connect to all and any Data Access Hatch in range (e.g. Data Banks & Variants)",
            "Default = True"
    })
    public boolean isDataHatchLinkingBehaviorEnabled = true;

}
