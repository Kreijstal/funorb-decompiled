/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    volatile boolean field_f;
    static PrimaryNodeDeque field_b;
    java.awt.Frame field_e;
    static ResourceArchive field_a;
    static String field_c;
    static PcmSample field_d;
    static String field_g;

    public final void paint(java.awt.Graphics param0) {
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.field_f = true;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "gj.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void exitFullscreen(int param0, PlatformTaskDispatcher param1) {
        if (param0 > -76) {
          return;
        }
        try {
          LoginPacketMethod.exitFullscreenAndDisposeFrame(this.field_e, param1, true);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "gj.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_g = null;
        field_c = null;
        if (param0 > -40) {
          return;
        }
        field_b = null;
        field_a = null;
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final void update(java.awt.Graphics param0) {
    }

    GameCanvas() {
    }

    final static void handleAccountNameResponse(String param0, boolean param1, String[] param2, int param3) {
        int var5 = 0;
        String[] var8 = null;
        int stackIn_9_0 = 0;
        boolean stackIn_10_1 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        String[] var6 = null;
        String[] var7 = null;
        var5 = Confined.field_J ? 1 : 0;
        try {
          RichTextWidget.field_S = CheckboxRenderer.field_a;
          if (param3 == 255) {
            stackIn_9_0 = -108;
            stackIn_10_1 = !(BossShip.field_Ob >= 13);
            IntrusiveDeque.field_e = ProgressDialog.createAccountSuccessResultWithIntGuard(stackIn_9_0, stackIn_10_1);
            var7 = (String[]) null;
            IsaacRandom.publishAccountNameSuggestions(-7212, (String[]) null);
          } else {
            if (param3 < 100) {
              IntrusiveDeque.field_e = ProgressMarkerRequest.createAccountErrorResult(4, param0, param3);
            } else {
              if (105 < param3) {
                IntrusiveDeque.field_e = ProgressMarkerRequest.createAccountErrorResult(4, param0, param3);
              } else {
                var8 = param2;
                IsaacRandom.publishAccountNameSuggestions(-7212, var8);
                IntrusiveDeque.field_e = AccountMessagesAndResultFactory.createAccountSuggestionsResult(26663, param2);
              }
            }
          }
          if (param1) {
            return;
          }
          var6 = (String[]) null;
          GameCanvas.handleAccountNameResponse((String) null, false, (String[]) null, -96);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_16_0 = var4;
          stackIn_16_1 = new StringBuilder().append("gj.A(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_b = new PrimaryNodeDeque();
        field_c = "Please try again in a few minutes.";
        field_g = "You have <%0> unread messages!";
    }
}
