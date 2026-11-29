/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RegistrationAgreementPane extends WidgetContainer implements TextHotspotListener, WidgetActivationListener {
    private InteractiveWidget field_H;
    static int[] field_G;
    static String field_F;
    private AccountCreationResultPanel field_D;
    private RichTextWidget field_E;

    public final void onTextHotspotActivated(int param0, int param1, int param2, RichTextWidget param3) {
        int var6 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = SolKnight.field_L ? 1 : 0;
        try {
          if (param1 == 0) {
            FinalScoreAndPlayfieldState.requestPolicyPage(11692, "terms.ws");
          } else {
            if (param1 == 1) {
              FinalScoreAndPlayfieldState.requestPolicyPage(11692, "privacy.ws");
            } else {
              if (param1 == 2) {
                FinalScoreAndPlayfieldState.requestPolicyPage(11692, "conduct.ws");
              }
            }
          }
          if (param2 == 50) {
            return;
          }
          this.field_E = (RichTextWidget) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("qe.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, boolean param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 == this.field_H) {
            NameSuggestionsPanel.retryLoginWithStoredCredentials((byte) -118);
            this.field_D.closeDialog(param4);
          }
          if (param4) {
            return;
          }
          RegistrationAgreementPane.clearAgreementPaneStaticReferences(3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("qe.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(')').toString());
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
          this.field_D = param0;
          this.field_H = new InteractiveWidget(DialogNoticeAndContinueResources.field_a, (WidgetEventListener) null);
          this.field_H.field_w = (WidgetRenderer) ((Object) new ButtonFrameRenderer());
          var7 = LoginPanel.substituteIndexedPlaceholders(AccountRegistrationPanel.field_F, new String[]{this.getAgreementLinkOpeningTag(true), this.getAgreementLinkClosingTag(-18655)}, -63);
          var3 = 20;
          var4 = new DefaultTextWidgetRenderer(NameSuggestionsPanel.field_G, 0, 0, 0, 0, 16777215, -1, 3, 0, NameSuggestionsPanel.field_G.field_F, -1, 2147483647, true);
          this.field_E = new RichTextWidget(var7, var4);
          this.field_E.field_z = "";
          this.field_E.setHotspotTooltip(0, FrameTimingAndPopupResources.field_a, 1);
          this.field_E.setHotspotTooltip(1, FrameTimingAndPopupResources.field_a, 1);
          this.field_E.field_n = (WidgetEventListener) (this);
          this.field_E.field_t = -40 + this.field_t;
          this.field_E.setTextBounds(26, var3, 1, this.field_t - 40);
          var3 = var3 + (this.field_E.field_x + 15);
          this.addChild(this.field_E, 5411);
          var5 = 4;
          var6 = 200;
          this.field_H.setBounds(40, var6, -var6 + 300 >> 1, 0, var3);
          this.field_H.field_n = (WidgetEventListener) (this);
          this.addChild(this.field_H, 5411);
          this.setBounds(var5 + (55 + var3), 300, 0, 0, 0);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "qe.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean handleKey(char param0, byte param1, int param2, UiWidget param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, (byte) -127, param2, param3)) {
            return true;
          }
          if (param2 == 98) {
            stackIn_7_0 = this.focusPreviousChild((byte) -125, param3);
            return stackIn_7_0;
          }
          if (param2 == 99) {
            stackIn_11_0 = this.focusNextChild(120, param3);
            return stackIn_11_0;
          }
          var5_int = 68 / ((param1 - 31) / 56);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("qe.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public static void clearAgreementPaneStaticReferences(int param0) {
        if (param0 != -28528) {
          RegistrationAgreementPane.getRegistrationAgreementText((byte) 127);
          field_G = null;
          field_F = null;
          return;
        }
        field_G = null;
        field_F = null;
    }

    final static String getRegistrationAgreementText(byte param0) {
        if (ArchiveSourceManager.field_g == null) {
          return "";
        }
        int var1 = -98 % ((54 - param0) / 59);
        return ArchiveSourceManager.field_g;
    }

    private final String getAgreementLinkClosingTag(int param0) {
        if (param0 != -18655) {
          this.field_E = (RichTextWidget) null;
          return "</col></u>";
        }
        return "</col></u>";
    }

    private final String getAgreementLinkOpeningTag(boolean param0) {
        if (!param0) {
          UiWidget var3 = (UiWidget) null;
          this.handleKey('￘', (byte) -57, -43, (UiWidget) null);
          return "<u=2164A2><col=2164A2>";
        }
        return "<u=2164A2><col=2164A2>";
    }

    static {
        field_F = "End Game";
    }
}
