package xyz.neonetwork.neogames.common.items;

import com.tterrag.registrate.AbstractRegistrate;
import xyz.neonetwork.neogames.common.NeoConstants;

public class NeoRegistrate extends AbstractRegistrate<NeoRegistrate> {
    protected NeoRegistrate(String modid) {
        super(modid);
    }

    public static NeoRegistrate create() {
        return new NeoRegistrate(NeoConstants.MODID);
    }
}
