package xyz.neonetwork.neogames.common.items;

import com.tterrag.registrate.util.entry.ItemEntry;
import net.minecraft.world.item.Item;
import xyz.neonetwork.neogames.common.NeoConstants;

import java.util.HashMap;

public class GameItems {
    public static final HashMap<String, ItemEntry<?>> GAME_ITEMS = new HashMap<>() {{
        put("seven", NeoConstants.REGISTRATE.item("seven", Item::new).register());
        put("lemon", NeoConstants.REGISTRATE.item("lemon", Item::new).register());
        put("cherry", NeoConstants.REGISTRATE.item("cherry", Item::new).register());
    }};

    public static void register() {
    }
}
