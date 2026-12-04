/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RegistrationAgreementPane extends WidgetContainer implements TextHotspotListener, WidgetActivationListener {
    static LeaderboardRequest field_J;
    private RichTextWidget field_L;
    private InteractiveWidget field_P;
    private AccountCreationResultPanel field_E;
    static int[] field_G;
    static String field_K;
    static String[] field_F;
    static int[] field_M;
    static String field_H;
    static int field_O;
    static Sprite field_N;

    private final String getAgreementLinkClosingTag(byte param0) {
        if (param0 != -88) {
          RegistrationAgreementPane.setAnimatedChatPanelPosition((byte) 47, 58);
        }
        return "</col></u>";
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, byte param2, int param3, int param4) {
        int var6_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          var6_int = -34 % ((-63 - param2) / 51);
          if (this.field_P == param1) {
            ProgressMessageDialog.openInitialLoginProgress((byte) -123);
            this.field_E.closeDialog((byte) 114);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_5_0 = var6;
          stackIn_5_1 = new StringBuilder().append("ue.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void setAnimatedChatPanelPosition(byte param0, int param1) {
        int var2 = 0;
        int var3 = 0;
        if (param0 != 77) {
          RegistrationAgreementPane.setAnimatedChatPanelPosition((byte) -108, -114);
        }
        ChatPanelAndBackButtonResources.field_b = param1;
        if (GameOptionUnlockResources.field_b != TextFieldValidator.field_i) {
          var2 = GameOptionUnlockResources.field_b * GameOptionUnlockResources.field_b;
          var3 = var2 - TextFieldValidator.field_i * TextFieldValidator.field_i;
          param1 = param1 + (-param1 + DisplayNameAndLobbySupport.field_b) * var3 / var2;
        }
        DialWidgetStyle.field_c.setBoundsAndResetScroll(91, 640, 120, param1, TextFieldStyle.field_w);
        ProxyAuthenticationRequiredException.positionQuickChatMenu(640, Archive.field_j, 0, -24 + DisplayNameAndLobbySupport.field_b, param0 - 4880, NetworkArchiveRequest.field_G, 5);
    }

    RegistrationAgreementPane(AccountCreationResultPanel param0) {
        super(0, 0, 288, 0, (WidgetListener) null);
        String var7 = null;
        int var3 = 0;
        DefaultTextWidgetRenderer var4 = null;
        int var5 = 0;
        int var6 = 0;
        try {
          this.field_E = param0;
          this.field_P = new InteractiveWidget(CampaignScoreSubmission.field_x, (WidgetEventListener) null);
          this.field_P.listener = (WidgetListener) ((Object) new ThreeSliceButtonStyle());
          var7 = Vertigo2.substituteIndexedPlaceholders(new String[]{this.getAgreementLinkOpeningTag(0), this.getAgreementLinkClosingTag((byte) -88)}, BlastDebrisModel.field_n, -127);
          var3 = 20;
          var4 = new DefaultTextWidgetRenderer(WeightedCacheEntry.field_x, 0, 0, 0, 0, 16777215, -1, 3, 0, WeightedCacheEntry.field_x.field_z, -1, 2147483647, true);
          this.field_L = new RichTextWidget(var7, var4);
          this.field_L.field_q = "";
          this.field_L.setHotspotTooltip(0, 0, ChatPanelSetup.field_c);
          this.field_L.setHotspotTooltip(1, 0, ChatPanelSetup.field_c);
          this.field_L.field_v = (WidgetEventListener) (this);
          this.field_L.width = -40 + this.width;
          this.field_L.setTextBounds(26, var3, (byte) 119, -40 + this.width);
          var3 = var3 + (15 + this.field_L.height);
          this.addChild((byte) 87, this.field_L);
          var5 = 4;
          var6 = 200;
          this.field_P.setBounds(false, 300 - var6 >> 1, var3, 40, var6);
          this.field_P.field_v = (WidgetEventListener) (this);
          this.addChild((byte) 77, this.field_P);
          this.setBounds(false, 0, 0, var5 + (55 + var3), 300);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "ue.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final String getAgreementLinkOpeningTag(int param0) {
        if (param0 != 0) {
          InteractiveWidget var3 = (InteractiveWidget) null;
          this.onWidgetActivated(-116, (InteractiveWidget) null, (byte) -51, -31, 41);
        }
        return "<u=2164A2><col=2164A2>";
    }

    final boolean handleKey(char param0, int param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param2 == 98) {
            stackIn_7_0 = this.focusPreviousChild(32345, param3);
            return stackIn_7_0;
          }
          if (param2 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild((byte) -95, param3);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("ue.M(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public final void onTextHotspotActivated(RichTextWidget param0, int param1, int param2, byte param3) {
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param3 != 70) {
            return;
          }
          if (0 != param1) {
            if (param1 == 1) {
              SlopeMagnitudeTextureFilter.queueAppletNavigationAction("privacy.ws", 12);
            } else {
              if (param1 == 2) {
                SlopeMagnitudeTextureFilter.queueAppletNavigationAction("conduct.ws", 12);
              }
            }
          } else {
            SlopeMagnitudeTextureFilter.queueAppletNavigationAction("terms.ws", 12);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ue.A(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_F = null;
        field_H = null;
        field_J = null;
        if (param0 != 1) {
          return;
        }
        field_M = null;
        field_K = null;
        field_G = null;
        field_N = null;
    }

    static {
        int var0 = 0;
        field_J = null;
        field_G = new int[4096];
        for (var0 = 0; var0 < 4096; var0++) {
          field_G[var0] = ModelAnimationPlayer.quinticNoiseFade(0, var0);
        }
        field_F = new String[]{"<lt><lt> ", " <gt><gt>"};
        field_K = "The game can be played online in 2 distinct modes:";
        field_H = "You are offering an unrated rematch.";
    }
}
