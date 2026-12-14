package unstable

import net.fabricmc.api.ModInitializer
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents
import net.minecraft.core.registries.BuiltInRegistries
import net.minecraft.core.registries.Registries
import net.minecraft.resources.Identifier
import net.minecraft.resources.ResourceKey
import net.minecraft.world.item.CreativeModeTabs
import net.minecraft.world.item.Item
import net.minecraft.core.Registry
import org.slf4j.LoggerFactory

object Unstable : ModInitializer {
    const val MOD_ID: String = "unstable"
    private val LOGGER = LoggerFactory.getLogger(MOD_ID)

    // These are non-combat display collectibles. They have no attack stats or abilities.
    private val collectibleIds = listOf(
        "gambit", "crucible", "executioner", "incinerator", "nulls_mace", "nightfall", "vengeance",
        "fragger", "the_flame", "resolve", "nightrider", "cometfell", "karma", "halastair", "sunder",
        "reyna", "hello_world", "your_blade", "princeblade", "riptide_trident", "spear_relic",
        "orbital_strike_cannon", "orbital_wither_cannon", "arrow_cannon", "dog_cannon", "ashswaggs_fishing_rod",
        "warden_rod", "thorns_machine", "chunk_ban_relic", "bomber_plane_relic",
        "unstable_alloy", "rift_crystal", "ember_core", "void_fragment", "storm_shard"
    )

    val items: Map<String, Item> = collectibleIds.associateWith { path ->
        val key = ResourceKey.create(Registries.ITEM, id(path))
        val item = Item(Item.Properties().setId(key).stacksTo(1))
        Registry.register(BuiltInRegistries.ITEM, key, item)
    }

    override fun onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register { entries ->
            items.values.forEach(entries::accept)
        }
        LOGGER.info("Unstable Relics initialized: {} collectibles", items.size)
    }

    fun id(path: String): Identifier = Identifier.fromNamespaceAndPath(MOD_ID, path)
}
