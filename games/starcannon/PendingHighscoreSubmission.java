/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingHighscoreSubmission extends IntrusiveNode {
    int field_p;
    static Sprite field_f;
    int[] field_o;
    int field_n;
    int field_h;
    int field_m;
    int field_i;
    long field_k;
    static Sprite field_l;
    static String field_q;
    int field_j;
    int field_g;

    public static void clearStaticReferences(int param0) {
        field_l = null;
        field_q = null;
        field_f = null;
        if (param0 != 0) {
          field_l = (Sprite) null;
        }
    }

    final static FullscreenFocusCanvas createFullscreenCanvas(int param0, PlatformTaskDispatcher param1, int param2, boolean param3, int param4, int param5) {
        java.awt.Frame var6 = null;
        RuntimeException var6_ref = null;
        FullscreenFocusCanvas var7 = null;
        java.awt.Frame var8 = null;
        FullscreenFocusCanvas stackIn_5_0 = null;
        FullscreenFocusCanvas stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = RankedRowsAndReconnectState.openFullscreenFrame(param5, param1, param2, param4, param0, -100);
          var6 = var8;
          if (var8 == null) {
            return null;
          }
          if (!param3) {
            stackIn_5_0 = (FullscreenFocusCanvas) null;
            return stackIn_5_0;
          }
          var7 = new FullscreenFocusCanvas();
          var7.fullscreenFrame = var8;
          var7.fullscreenFrame.add((java.awt.Component) ((Object) var7));
          var7.setBounds(0, 0, param4, param5);
          var7.addFocusListener(var7);
          var7.requestFocus();
          stackIn_7_0 = var7;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_10_0 = var6_ref;
          stackIn_10_1 = new StringBuilder().append("re.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static void exitFullscreenAndRestoreCanvas(int param0) {
        if (null == MenuSelectionInput.field_a) {
          return;
        }
        AchievementUnlockNotice.detachCanvasInputListeners(MenuSelectionInput.field_a, false);
        if (param0 != 0) {
          return;
        }
        MenuSelectionInput.field_a.exitFullscreen(LogoMeshAndSoftwareDrawing.field_e, (byte) -63);
        MenuSelectionInput.field_a = null;
        if (NameSuggestionsPanel.field_B == null) {
          DialogMessagePane.field_E.requestFocus();
          return;
        }
        NameSuggestionsPanel.field_B.restoreWindowedSize(false);
        DialogMessagePane.field_E.requestFocus();
    }

    PendingHighscoreSubmission(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        int fieldTemp$0 = 0;
        try {
          this.field_m = param3;
          this.field_i = param2;
          this.field_h = param1;
          fieldTemp$0 = ImageProducerRasterBuffer.field_h;
          ImageProducerRasterBuffer.field_h = ImageProducerRasterBuffer.field_h + 1;
          this.field_g = 65535 & fieldTemp$0;
          this.field_n = param0;
          this.field_o = param6;
          this.field_j = param5;
          this.field_p = param4;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "re.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
