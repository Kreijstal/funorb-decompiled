/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementQueueAndSpriteState {
    static IntrusiveDeque field_e;
    static int[] field_b;
    static boolean field_c;
    static int field_a;
    static int field_d;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 >= -125) {
          AchievementQueueAndSpriteState.clearStaticReferences(16);
          field_e = null;
          field_b = null;
          return;
        }
        field_e = null;
        field_b = null;
    }

    static {
        field_z = "mb.A(";
        field_e = new IntrusiveDeque();
        DisplayMode.clearStaticReferences(50, -1937866142);
    }
}
