/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntArrayReadRequest extends IntrusiveNode {
    static PcmSample field_r;
    int[] field_p;
    int field_m;
    static String field_q;
    static int[] field_n;
    static Boolean field_o;
    static String field_s;

    public static void clearStaticReferences(int param0) {
        field_r = null;
        if (param0 != -1635) {
          return;
        }
        field_s = null;
        field_q = null;
        field_o = null;
        field_n = null;
    }

    private IntArrayReadRequest() throws Throwable {
        throw new Error();
    }

    final static void buildNextPaletteChunk(int param0) {
        if (Quaternion.field_h > 0) {
          TriangleRasterizer.buildColorPaletteRange(DialogFrameAndTextSupport.field_c, DialogFrameAndTextSupport.field_c + 64);
          DialogFrameAndTextSupport.field_c = 64 + DialogFrameAndTextSupport.field_c & 511;
          Quaternion.field_h = Quaternion.field_h - 64;
        }
        if (param0 != 511) {
          field_s = (String) null;
        }
    }

    final static void pollAccountUiAction(int param0, int param1) {
        IncomingChatMessage.pollAccountUiAction(1);
        if (param1 != -1856653215) {
          IntArrayReadRequest.pollAccountUiAction(19, -59);
        }
    }

    static {
        int var1 = 0;
        int var2 = 0;
        int var0;
        field_q = "CONFINED";
        field_n = new int[256];
        for (var1 = 0; var1 < 256; var1++) {
          var0 = var1;
          for (var2 = 0; 8 > var2; var2++) {
            if ((1 & var0) != 1) {
              var0 = var0 >>> 1;
            } else {
              var0 = var0 >>> 1 ^ -306674912;
            }
          }
          field_n[var1] = var0;
        }
        field_s = "Normal Difficulty";
    }
}
