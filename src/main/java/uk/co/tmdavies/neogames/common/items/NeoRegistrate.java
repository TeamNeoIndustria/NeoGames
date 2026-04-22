package uk.co.tmdavies.neogames.common.items;

import com.tterrag.registrate.AbstractRegistrate;
import uk.co.tmdavies.neogames.common.NeoConstants;

public class NeoRegistrate extends AbstractRegistrate<NeoRegistrate> {
    protected NeoRegistrate(String modid) {
        super(modid);
    }

    public static NeoRegistrate create() {
        return new NeoRegistrate(NeoConstants.MODID);
    }
}
