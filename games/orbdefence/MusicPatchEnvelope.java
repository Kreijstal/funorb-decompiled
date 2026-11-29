/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchEnvelope {
    int field_f;
    static BitmapFont field_a;
    static QuickChatParameterType field_m;
    byte[] field_e;
    int field_g;
    int field_k;
    int field_c;
    int field_h;
    byte[] field_l;
    int field_j;
    static int field_d;
    int field_b;
    static String field_i;

    final static boolean canUseAdaptiveCanvasSize(int param0) {
        int var1 = 51 % ((-1 - param0) / 32);
        if (StartupMeshesAndDisplayCapabilities.field_b == null) {
          return false;
        }
        if (StartupMeshesAndDisplayCapabilities.field_b.canUseAdaptiveSize(95)) {
          return true;
        }
        return false;
    }

    public static void clearSharedMusicPatchReferences(int param0) {
        field_a = null;
        if (param0 >= -116) {
          MusicPatchEnvelope.canUseAdaptiveCanvasSize(7);
          field_m = null;
          field_i = null;
          return;
        }
        field_m = null;
        field_i = null;
    }

    static {
        field_m = new QuickChatParameterType(0, 2, 2, 1);
        field_i = "Fullscreen";
    }
}
