/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PowerIconSpriteDataState {
    static String field_a;
    static SpriteData[] powerIconSpriteData;
    private static String field_z;

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          powerIconSpriteData = (SpriteData[]) null;
          powerIconSpriteData = null;
          field_a = null;
          return;
        }
        powerIconSpriteData = null;
        field_a = null;
    }

    static {
        field_z = "nu.A(";
        field_a = "Just play";
    }
}
