/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatAndSoundState {
    static SoundCache field_b;
    static SpatialSoundEffect field_a;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != 20293) {
          field_a = (SpatialSoundEffect) null;
        }
    }

    static {
        field_z = "aa.A(";
    }
}
