package net.runelite.client.plugins.microbot.sailing;

import net.runelite.client.config.*;

@ConfigGroup(SailingConfig.GROUP)
public interface SailingConfig extends Config {

    String GROUP = "micro-sailing";

    @ConfigSection(
            name = "Salvaging",
            description = "Basic salvaging settings",
            position = 0
    )
    String SALVAGING_SECTION = "salvaging";

    @ConfigItem(
            keyName = "salvaging",
            name = "Enable salvaging",
            description = "Enable the basic salvaging loop.",
            position = 0,
            section = SALVAGING_SECTION
    )
    default boolean salvaging() {
        return false;
    }

    @ConfigItem(
            keyName = "hook",
            name = "Enable Hook",
            description = "Enable hook",
            position = 1,
            section = SALVAGING_SECTION
    )
    default boolean hook() {
        return false;
    }

    @ConfigItem(
            keyName = "useCustomHookID",
            name = "Enable Custom Hook ID",
            description = "Enable Custom Hook ID",
            position = 2,
            section = SALVAGING_SECTION
    )
    default boolean useCustomHookID() {
        return false;
    }

    @ConfigItem(
            keyName = "hookID",
            name = "Custom Hook ID Number",
            description = "Hook ID Number",
            position = 2,
            section = SALVAGING_SECTION
    )
    default int hookID() { return 0; }

    @ConfigItem(
            keyName = "cargoHold",
            name = "Enable Cargo Hold",
            description = "Enable cargo hold.",
            position = 3,
            section = SALVAGING_SECTION
    )
    default boolean cargoHold() {
        return false;
    }

    @ConfigItem(
            keyName = "useCustomCargoHoldID",
            name = "Enable Custom Hook ID",
            description = "Enable Custom Hook ID",
            position = 4,
            section = SALVAGING_SECTION
    )
    default boolean useCustomCargoHoldID() {
        return false;
    }

    @ConfigItem(
            keyName = "cargoHoldID",
            name = "Custom Cargo Hold ID Number",
            description = "Cargo Hold ID Number",
            position = 4,
            section = SALVAGING_SECTION
    )
    default int cargoHoldID() { return 0; }

    @ConfigItem(
            keyName = "crystalExtractor",
            name = "Enable Crystal Extractor",
            description = "Enable crystal extractor",
            position = 5,
            section = SALVAGING_SECTION
    )
    default boolean crystalExtractor() {
        return false;
    }

    @ConfigItem(
            keyName = "salvagingStation",
            name = "Enable Salvaging Station",
            description = "Enable salvaging station",
            position = 6,
            section = SALVAGING_SECTION
    )
    default boolean salvagingStation() {
        return false;
    }

    @ConfigItem(
            keyName = "herbSack",
            name = "Enable Herb Sack",
            description = "Enable herb sack",
            position = 7,
            section = SALVAGING_SECTION
    )
    default boolean herbSack() {
        return false;
    }

    @ConfigItem(
            keyName = "dropAll",
            name = "Enable Drop All",
            description = "Enable drop all",
            position = 8,
            section = SALVAGING_SECTION
    )
    default boolean dropALL() {
        return false;
    }

    @ConfigItem(
            keyName = "dropItems",
            name = "Drop items",
            description = "Comma-separated item names to drop when the inventory is full.",
            position = 99,
            section = SALVAGING_SECTION
    )
    default String dropItems() {
        return "casket, oyster pearl, oyster pearls, teak logs, steel nails, mithril nails, giant seaweed, mithril cannonball, adamant cannonball, elkhorn frag, plank, oak plank, hemp seed, flax seed, mahogany repair kit, teak repair kit, rum";
    }
}
