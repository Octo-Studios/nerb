package it.hurts.shatterbyte.nerb.common.compat.craftingmanager;

import it.hurts.shatterbyte.nerb.common.compat.craftingmanager.impl.EMIEntry;
import it.hurts.shatterbyte.nerb.common.compat.craftingmanager.impl.JEIEntry;
import it.hurts.shatterbyte.nerb.common.compat.craftingmanager.impl.REIEntry;
import it.hurts.shatterbyte.nerb.common.compat.craftingmanager.impl.base.ICMEntry;

import java.util.HashMap;
import java.util.function.Predicate;

public class CraftingManagerCompat {
    public static HashMap<String, ICMEntry> ENTRIES = new HashMap<>();

    public static boolean isJEILoaded() {
        return ENTRIES.containsKey("jei");
    }

    public static boolean isREILoaded() {
        return ENTRIES.containsKey("roughlyenoughitems");
    }

    public static boolean isEMILoaded() {
        return ENTRIES.containsKey("emi");
    }

    public static boolean isAnyLoaded() {
        return isJEILoaded() || isREILoaded() || isEMILoaded();
    }

    public static void setupCommon(Predicate<String> isModLoaded) {
        if (isModLoaded.test("jei") && !isModLoaded.test("toomanyrecipeviewers"))
            ENTRIES.put("jei", new JEIEntry());

        if (isModLoaded.test("roughlyenoughitems"))
            ENTRIES.put("roughlyenoughitems", new REIEntry());

        if (isModLoaded.test("emi"))
            ENTRIES.put("emi", new EMIEntry());
    }
}
