/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerSpawnAnimationAssets {
    static int[] field_a;
    static IndexedSprite[] field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 < 76) {
          PlayerSpawnAnimationAssets.clearStaticReferences(-86);
        }
    }

    static {
        field_z = "ii.A(";
        field_a = new int[8192];
        IntrusiveDeque discarded$0 = new IntrusiveDeque();
    }
}
