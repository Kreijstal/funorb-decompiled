/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RegistrationAgreementPane extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener {
    static GameAppletShell field_E;
    static RgbSprite[] field_G;
    private AccountCreationResultPanel field_H;
    private RichTextWidget field_L;
    static DisplayNameSelectionPanel field_M;
    static ResourceArchive field_J;
    static int field_K;
    private InteractiveWidget field_I;
    static int[] field_F;

    final static void detachMouseListeners(java.awt.Component param0, int param1) {
        try {
          param0.removeMouseListener(MeshFaceBucketsAndSoundEffects.field_b);
          param0.removeMouseMotionListener(MeshFaceBucketsAndSoundEffects.field_b);
          int var2_int = -15 / ((31 - param1) / 48);
          param0.removeFocusListener(MeshFaceBucketsAndSoundEffects.field_b);
          AccountRegistrationPanel.field_I = 0;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "te.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void drawAgreementBackground(boolean param0) {
        if (!param0) {
          RegistrationAgreementPane.clearAgreementPaneStatics(-69);
          PendingIntegerArrayRequest.field_p.drawOpaque(0, 0);
          return;
        }
        PendingIntegerArrayRequest.field_p.drawOpaque(0, 0);
    }

    private final String getAgreementLinkClosingTag(int param0) {
        if (param0 != 4897) {
          field_E = (GameAppletShell) null;
          return "</col></u>";
        }
        return "</col></u>";
    }

    public final void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, byte param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = -3 % ((param4 + 63) / 52);
          if (this.field_I != param3) {
            return;
          }
          ModalDialog.requestLoginAfterRegistration((byte) -25);
          this.field_H.closeDialog((byte) -120);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("te.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearAgreementPaneStatics(int param0) {
        field_G = null;
        field_F = null;
        if (param0 == 0) {
          field_M = null;
          field_J = null;
          return;
        }
        java.awt.Component var2 = (java.awt.Component) null;
        RegistrationAgreementPane.detachMouseListeners((java.awt.Component) null, -11);
        field_M = null;
        field_J = null;
    }

    final boolean handleKey(int param0, UiWidget param1, int param2, char param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param2 == 98) {
            stackIn_7_0 = this.focusPreviousChild(param1, (byte) -74);
            return stackIn_7_0;
          }
          if (99 != param2) {
            return false;
          }
          stackIn_11_0 = this.focusNextChild((byte) -78, param1);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("te.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public final void onTextHotspotActivated(int param0, int param1, RichTextWidget param2, int param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param0 != -2) {
            field_E = (GameAppletShell) null;
          }
          if (param1 == 0) {
            Base37AccountNames.requestAccountPage("terms.ws", (byte) 127);
            return;
          }
          if (param1 == 1) {
            Base37AccountNames.requestAccountPage("privacy.ws", (byte) 114);
            return;
          }
          if (param1 != 2) {
            return;
          }
          Base37AccountNames.requestAccountPage("conduct.ws", (byte) -123);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("te.T(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    RegistrationAgreementPane(AccountCreationResultPanel param0) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        String var7 = null;
        int var3 = 0;
        DefaultTextWidgetRenderer var4 = null;
        int var5 = 0;
        int var6 = 0;
        try {
          this.field_H = param0;
          this.field_I = new InteractiveWidget(FullscreenNoticeType.field_e, (WidgetEventListener) null);
          this.field_I.field_h = (WidgetRenderer) ((Object) new ThemedButtonRenderer());
          var7 = AccountTextAndPasswordRules.substituteIndexedPlaceholders(new String[]{this.getAgreementLinkOpeningTag((byte) -61), this.getAgreementLinkClosingTag(4897)}, 89, AccountRequestIdentifier.field_a);
          var3 = 20;
          var4 = new DefaultTextWidgetRenderer(PendingScoreSubmission.field_s, 0, 0, 0, 0, 16777215, -1, 3, 0, PendingScoreSubmission.field_s.field_y, -1, 2147483647, true);
          this.field_L = new RichTextWidget(var7, var4);
          this.field_L.field_i = "";
          this.field_L.setHotspotTooltip(-1, KeyboardInput.field_e, 0);
          this.field_L.setHotspotTooltip(-1, KeyboardInput.field_e, 1);
          this.field_L.field_p = (WidgetEventListener) (this);
          this.field_L.field_s = this.field_s - 40;
          this.field_L.setTextBounds(true, this.field_s - 40, 26, var3);
          var3 = var3 + (15 + this.field_L.field_x);
          this.addChild(51448, this.field_L);
          var5 = 4;
          var6 = 200;
          this.field_I.setBounds(var6, var3, 0, -var6 + 300 >> 1, 40);
          this.field_I.field_p = (WidgetEventListener) (this);
          this.addChild(51448, this.field_I);
          this.setBounds(300, 0, 0, 0, var3 - (-55 - var5));
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "te.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final String getAgreementLinkOpeningTag(byte param0) {
        String discarded$0 = null;
        if (param0 > -24) {
          discarded$0 = this.getAgreementLinkOpeningTag((byte) 48);
          return "<u=2164A2><col=2164A2>";
        }
        return "<u=2164A2><col=2164A2>";
    }

    static {
        field_E = null;
        field_K = 0;
        field_F = new int[4];
        field_F[2] = 100;
        field_F[1] = 200;
        field_F[0] = 200;
        field_F[3] = 2;
    }
}
