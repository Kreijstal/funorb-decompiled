/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InstructionPanelArtwork {
    static String field_d;
    static int[] field_b;
    static Sprite[] field_a;
    static long field_c;
    static String[] field_e;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_b = null;
        field_d = null;
        field_a = null;
        if (param0 != 6650) {
          field_d = (String) null;
        }
    }

    final static void drawFaintMapBoundaryScenery(BattleState param0, byte param1, int param2, int param3) {
        try {
          if (param1 != 71) {
            InstructionPanelArtwork.clearStaticReferences(-67);
          }
          SocketArchiveNetworkClient.field_r[76].drawTransparentWithIntensity(param2 - 32, param3 - 64, 64);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "pf.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_d = "Open minimap";
        field_e = new String[]{"", "", "Battle Armour", "Shielded Armour"};
    }
}
