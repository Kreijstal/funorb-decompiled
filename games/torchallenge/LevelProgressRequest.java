/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelProgressRequest extends IntrusiveNode {
    static int[][] field_m;
    int field_j;
    int[] field_n;
    static AsyncUrlDownload field_o;
    static int field_l;
    boolean field_i;
    static boolean field_k;

    final static void configureDialogFrameBorders(NineSliceFrame param0, NineSliceFrame param1, byte param2, int param3, int param4, int param5) {
        try {
          EmailLoginCredentials.field_e = param1;
          if (param2 != 27) {
            LevelProgressRequest.clearMouseListenerReference(-10);
          }
          HuffmanAndNoticeSupport.field_a = param3;
          ArchiveIndex.field_f = param0;
          RadialSelectorWidget.field_Y = param5;
          ArchiveLoadRequirement.field_i = param4;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "tc.A(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static void clearMouseListenerReference(int param0) {
        int var1 = 0;
        Object var2 = null;
        Throwable var3 = null;
        Throwable decompiledCaughtException = null;
        var1 = 124 % ((param0 + 32) / 63);
        if (null == KeyboardAndLoginSupport.field_b) {
          return;
        }
        var2 = KeyboardAndLoginSupport.field_b;
        synchronized (var2) {
          KeyboardAndLoginSupport.field_b = null;
        }
    }

    LevelProgressRequest() {
    }

    public static void clearStaticReferences(int param0) {
        field_m = (int[][]) null;
        if (param0 < 97) {
          field_m = (int[][]) null;
          field_o = null;
          return;
        }
        field_o = null;
    }

    static {
        field_m = new int[][]{new int[]{-1, 0, 1}, new int[]{-1, 0}, new int[]{-1, 0, 1, -1}, new int[]{-1, -1, -1, -1, -1, -1}, new int[]{-1, 0, 1}, new int[]{-1}, new int[]{-1, -1, -1, -1, -1, -1}};
    }
}
