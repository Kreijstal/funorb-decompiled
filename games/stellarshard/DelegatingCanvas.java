/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelegatingCanvas extends java.awt.Canvas {
    static HighscorePlayerInfo[] field_e;
    private java.awt.Component field_b;
    static AccountServiceResult field_d;
    static String field_c;
    static volatile boolean field_a;

    final static int reverseLowBits(int param0, byte param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = stellarshard.field_B;
        try {
          if (param1 != 109) {
            DelegatingCanvas.clearStaticReferences((byte) -90);
          }
          var3_int = 0;
          while (param0 > 0) {
            var3_int = var3_int << 1 | 1 & param2;
            param2 = param2 >>> 1;
            param0--;
          }
          stackIn_7_0 = var3_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "hi.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public final void paint(java.awt.Graphics param0) {
        try {
          this.field_b.paint(param0);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hi.paint(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    DelegatingCanvas(java.awt.Component param0) {
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 != -92) {
          DelegatingCanvas.clearStaticReferences((byte) 93);
        }
        field_c = null;
        field_d = null;
    }

    public final void update(java.awt.Graphics param0) {
        try {
          this.field_b.update(param0);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hi.update(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static AccountNameValidationResult getOrRefreshAccountNameValidation(String param0, boolean param1) {
        RuntimeException var2 = null;
        AccountNameValidationResult stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (SecondaryNodeQueue.field_f.hasValidationResponse(param1) &&
            !param0.equals(SecondaryNodeQueue.field_f.getRequestedName(-112))) {
            SecondaryNodeQueue.field_f = RankingRowSorter.createAccountNameValidationResult(param0, -49);
          }
          stackIn_4_0 = SecondaryNodeQueue.field_f;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("hi.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void refreshLoginAndProgressDialogs(byte param0) {
        RasterBuffer.settleDialogsAndResetTooltip(true);
        if (param0 != 109) {
          String var2 = (String) null;
          DelegatingCanvas.getOrRefreshAccountNameValidation((String) null, false);
        }
    }

    static {
        int var0 = 0;
        field_e = new HighscorePlayerInfo[255];
        field_c = "Create your own free Jagex account";
        for (var0 = 0; var0 < field_e.length; var0++) {
          field_e[var0] = new HighscorePlayerInfo();
        }
        field_a = false;
    }
}
