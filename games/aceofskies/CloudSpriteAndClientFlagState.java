/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CloudSpriteAndClientFlagState {
    static volatile boolean field_a;
    static Sprite field_b;
    static SpriteData[] cloudSpriteData;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        if (param0 != 6481) {
          CloudSpriteAndClientFlagState.clearStaticReferences(36);
          cloudSpriteData = null;
          field_b = null;
          return;
        }
        cloudSpriteData = null;
        field_b = null;
    }

    static {
        field_z = "na.A(";
        field_a = true;
    }
}
