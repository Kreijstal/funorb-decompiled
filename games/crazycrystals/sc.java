/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class sc extends IntrusiveNode {
    int field_k;
    static int field_h;
    static int field_g;
    int[] field_j;
    int field_f;
    static SpatialSoundEffect[] field_i;

    public static void clearCrystalSoundPlayers(byte param0) {
        field_i = null;
        if (param0 != -34) {
          sc.a((byte) -64);
        }
    }

    final static int a(byte param0) {
        GrowableIntArray.field_d.pollArchiveSources(true);
        if (!oi.field_d.pollNetwork((byte) 94)) {
          return StripedProgressWidget.i(1);
        }
        if (param0 > -56) {
          return 98;
        }
        return 0;
    }

    final static void a(int param0, int param1, int param2) {
        int var3 = -60 % ((59 - param1) / 58);
        ce.field_gb = param2;
        pe.field_i = param0;
    }

    sc() {
    }

    static {
        field_i = new SpatialSoundEffect[2];
    }
}
