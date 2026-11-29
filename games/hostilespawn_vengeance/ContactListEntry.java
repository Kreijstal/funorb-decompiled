/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactListEntry extends MenuWidget {
    String field_Mb;
    static String field_Fb;
    String field_Ib;
    static float field_Jb;
    static String field_Hb;
    static RgbSprite field_Lb;
    int field_Gb;
    static RgbSprite[] field_Kb;

    public static void clearStaticReferences(int param0) {
        field_Hb = null;
        if (param0 != 17469) {
          return;
        }
        field_Lb = null;
        field_Fb = null;
        field_Kb = null;
    }

    ContactListEntry() {
        super(0L, (MenuWidget) null);
    }

    final static int pollAccountScreen(int param0, int param1, int param2, boolean param3) {
        int var4 = -25 / ((param1 - 1) / 62);
        return KeyboardInput.processAccountScreenInput(-84);
    }

    static {
        field_Jb = 0.0f;
        field_Fb = "Explore the medical bay and find a way down to the next level.";
        field_Hb = "<col=ffffff>Railgun</col><br>The railgun is powered by fuel-cell packs and accelerates a narrow slug up to speeds of Mach 40. It is designed to penetrate multiple targets over great distances.";
        SubtilePosition discarded$0 = new SubtilePosition();
    }
}
