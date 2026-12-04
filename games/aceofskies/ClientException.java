/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientException extends RuntimeException {
    static StandardContentDialog field_d;
    Throwable field_c;
    static int[] field_b;
    String field_a;
    static boolean field_e;
    static int[] menuRight;

    public static void clearClientExceptionSharedReferences(boolean param0) {
        field_d = null;
        field_b = null;
        if (!param0) {
          menuRight = null;
          return;
        }
        int[] var2 = (int[]) null;
        ClientException.copyIndexedSpriteWithPalette(-20, (IndexedSprite) null, (int[]) null);
        menuRight = null;
    }

    final static void queueScoreSubmission(ScoreSubmission submission, boolean obfuscationGuard, int opcode) {
        try {
          OpenGlVertexLayout.pendingScoreSubmissions.addLast(84, submission);
          SoftwareDepthBuffer.writeScoreSubmission(0, opcode, submission);
          if (!obfuscationGuard) {
            field_e = false;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ak.C(" + (submission != null ? "{...}" : "null") + ',' + obfuscationGuard + ',' + opcode + ')');
        }
    }

    final static IndexedSprite copyIndexedSpriteWithPalette(int param0, IndexedSprite param1, int[] param2) {
        String stackIn_8_2 = null;
        String stackIn_11_2 = null;
        try {
          IndexedSprite var3 = new IndexedSprite(0, 0, 0);
          var3.trimY = param1.trimY;
          var3.palette = param2;
          var3.fullWidth = param1.fullWidth;
          var3.indices = param1.indices;
          var3.fullHeight = param1.fullHeight;
          if (param0 != 15810) {
            IndexedSprite stackIn_2_0 = (IndexedSprite) null;
            return stackIn_2_0;
          }
          var3.width = param1.width;
          var3.height = param1.height;
          var3.trimX = param1.trimX;
          IndexedSprite stackIn_4_0 = var3;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var3_ref;
          StringBuilder stackIn_7_1 = new StringBuilder().append("ak.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          StringBuilder stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    ClientException(Throwable param0, String param1) {
        this.field_a = param1;
        this.field_c = param0;
    }

    static {
        field_b = new int[1];
        field_e = false;
        menuRight = new int[8];
    }
}
