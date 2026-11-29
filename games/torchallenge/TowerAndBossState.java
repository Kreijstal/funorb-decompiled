/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TowerAndBossState {
    static boolean field_g;
    static int field_b;
    static ResourceArchive field_f;
    static int field_d;
    static Sprite[][] field_a;
    static int field_e;
    static int field_c;
    static int[] field_h;

    final static void startMenuTransition(int param0, int param1, int param2) {
        if (param1 != 7284) {
          return;
        }
        DiskCacheWorker.field_b = 1;
        ResourceArchive.field_e = param2;
        GrowableIntArray.field_h = param0;
    }

    public static void resetStaticState(byte param0) {
        if (param0 <= -23) {
          field_h = null;
          field_a = (Sprite[][]) null;
          field_f = null;
          return;
        }
        field_g = false;
        field_h = null;
        field_a = (Sprite[][]) null;
        field_f = null;
    }

    static {
        field_a = new Sprite[2][32];
        field_h = new int[2];
        field_d = 0;
    }
}
