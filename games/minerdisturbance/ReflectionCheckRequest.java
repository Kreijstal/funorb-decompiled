/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckRequest extends IntrusiveNode {
    static RawPcmStream[] field_u;
    int[] field_s;
    int field_n;
    int[] field_p;
    PlatformTask[] field_r;
    int field_y;
    int[] field_w;
    static boolean field_o;
    static String field_t;
    byte[][][] field_v;
    PlatformTask[] field_q;
    static String[] field_x;

    final static void markMineHintShownDuringRun(int param0, int param1) {
        if (!ValidatedTextField.field_V) {
          if (param1 == 25) {
            return;
          }
          ReflectionCheckRequest.clearMineSoundAndTextReferences(-79);
          return;
        }
        if (!BeveledFrameFactory.field_b) {
          if (param1 == 25) {
            return;
          }
          ReflectionCheckRequest.clearMineSoundAndTextReferences(-79);
          return;
        }
        ValidatedTextField.field_X[param0] = true;
        if (param1 == 25) {
          return;
        }
        ReflectionCheckRequest.clearMineSoundAndTextReferences(-79);
    }

    public static void clearMineSoundAndTextReferences(int param0) {
        field_u = null;
        field_x = null;
        if (param0 != -2869) {
          ReflectionCheckRequest.markMineHintShownDuringRun(30, 98);
          field_t = null;
          return;
        }
        field_t = null;
    }

    ReflectionCheckRequest() {
    }

    static {
        field_u = new RawPcmStream[25];
        field_t = "More suggestions";
        field_x = new String[]{"This more than doubles the time you can spend underwater, and volcanoes are full of water. Where do you think all the mineral water comes from?", "This more than doubles the time you can spend underwater, and the Super Volcano has plenty of ice, which is made of water. Might be some water about, don't ya think?"};
    }
}
