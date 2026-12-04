/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class cm {
    static QuickChatParameterType field_a;
    static String[] field_b;
    static String field_c;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 > -113) {
          cm.clearStaticReferences(40);
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static void resetActiveSessionMenu(int param0) {
        if (!fj.isSessionMenuActive(136)) {
          return;
        }
        MouseInputHandler.a(112, 4, false);
        if (param0 != -15544) {
          cm.clearStaticReferences(44);
        }
    }

    static {
        field_a = new QuickChatParameterType(9, 0, 4, 1);
        field_b = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
        field_c = "Once you have collected all the crystals, the level will be complete.";
    }
}
