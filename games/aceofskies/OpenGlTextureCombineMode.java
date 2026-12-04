/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlTextureCombineMode {
    static long field_b;
    static String field_a;
    static int field_c;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static CoverageBitmapFont loadBitmapFontByName(ResourceArchive param0, int param1, ResourceArchive param2, String param3, String param4) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        String stackIn_13_2 = null;
        String stackIn_16_2 = null;
        try {
          if (param1 > -89) {
            field_b = -94L;
          }
          int var5_int = param2.getGroupIdByName(param4, 0);
          int var6 = param2.getFileIdByName(-110, var5_int, param3);
          CoverageBitmapFont stackIn_3_0 = HighscoreQuery.loadBitmapFontById(121, param0, var6, param2, var5_int);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var5;
          StringBuilder stackIn_6_1 = new StringBuilder().append("as.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          StringBuilder stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          StringBuilder stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static void refreshDialogAndTooltipState(int param0) {
        if (null != AgeValidator.field_f) {
          AgeValidator.field_f.snapAndPruneDialogs(0);
        }
        int var1 = -41 % ((param0 + 56) / 53);
        if (null != OpenGlVertexBufferObject.field_d) {
          OpenGlVertexBufferObject.field_d.freezeNormalProgressAnimation(-116);
        }
        RenderStateSnapshot.resetTooltip(0);
    }

    public static void resetStaticState(int param0) {
        field_a = null;
        if (param0 < 120) {
          field_c = -80;
        }
    }

    static {
        field_a = "Please send me news and updates (I can unsubscribe at any time)";
    }
}
