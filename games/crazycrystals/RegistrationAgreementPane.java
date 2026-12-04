/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RegistrationAgreementPane extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener {
    static FullscreenFocusCanvas field_E;
    private AccountCreationResultPanel field_z;
    private RichTextWidget field_B;
    private InteractiveWidget field_C;

    public final void onTextHotspotActivated(int param0, int param1, RichTextWidget param2, byte param3) {
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = CrazyCrystals.field_B;
        try {
          if (param0 != 0) {
            if (1 == param0) {
              PlayerTileEntity.queueBrowserPage(-121, "privacy.ws");
            } else {
              if (param0 == 2) {
                PlayerTileEntity.queueBrowserPage(30, "conduct.ws");
              }
            }
          } else {
            PlayerTileEntity.queueBrowserPage(96, "terms.ws");
          }
          if (param3 < -127) {
            return;
          }
          this.field_C = (InteractiveWidget) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ph.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    private final String getAgreementLinkOpeningTag(int param0) {
        if (param0 <= 104) {
          field_E = (FullscreenFocusCanvas) null;
          return "<u=2164A2><col=2164A2>";
        }
        return "<u=2164A2><col=2164A2>";
    }

    final boolean handleKey(int param0, int param1, UiWidget param2, char param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param0 == 98) {
            stackIn_6_0 = this.focusPreviousChild((byte) -89, param2);
            return stackIn_6_0;
          }
          if (99 != param0) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param2, -25911);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("ph.AA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param3).append(')').toString());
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
          this.field_z = param0;
          this.field_C = new InteractiveWidget(FriendlyFirePenalty.field_j, (WidgetEventListener) null);
          this.field_C.field_i = (WidgetRenderer) ((Object) new TintedFrameButtonRenderer());
          var7 = AgeValidator.substituteIndexedPlaceholders(new String[]{this.getAgreementLinkOpeningTag(106), this.getAgreementLinkClosingTag(64)}, MembershipOfferSupport.field_d, 3);
          var3 = 20;
          var4 = new DefaultTextWidgetRenderer(AsyncUrlDownload.field_h, 0, 0, 0, 0, 16777215, -1, 3, 0, AsyncUrlDownload.field_h.field_o, -1, 2147483647, true);
          this.field_B = new RichTextWidget(var7, var4);
          this.field_B.field_t = "";
          this.field_B.setHotspotTooltip(47, HighScoreSubmission.field_r, 0);
          this.field_B.setHotspotTooltip(47, HighScoreSubmission.field_r, 1);
          this.field_B.field_l = (WidgetEventListener) (this);
          this.field_B.field_g = this.field_g - 40;
          this.field_B.setTextBounds(var3, 47, 26, -40 + this.field_g);
          var3 = var3 + (this.field_B.field_f + 15);
          this.addChild(this.field_B, -119);
          var5 = 4;
          var6 = 200;
          this.field_C.setBounds(40, -var6 + 300 >> 1, var3, var6, (byte) -52);
          this.field_C.field_l = (WidgetEventListener) (this);
          this.addChild(this.field_C, 94);
          this.setBounds(var3 + (55 + var5), 0, 0, 300, (byte) -52);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ph.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(byte param0, int param1, int param2, int param3, InteractiveWidget param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = 2 / ((83 - param0) / 36);
          if (param4 != this.field_C) {
            return;
          }
          MirrorTile.showReconnectDialogWithRetainedCredentials(-53);
          this.field_z.closeDialog((byte) -46);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_5_0 = var6;
          stackIn_5_1 = new StringBuilder().append("ph.BA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final static void addTallyScoreAndFloatingLabel(int param0, byte param1, int param2, AnimatedScoreTallyPhase param3) {
        try {
          KeyTallyStep.field_g[param2] = KeyTallyStep.field_g[param2] + param0;
          TallyAnimationData.field_b.addElement(new FloatingScoreLabel(param3.field_j * 15 + (-30 + HighscoreCategoryMenu.field_l[param2] * 15), -15 + 15 * param3.field_g, Integer.toString(param0)));
          if (param1 != 107) {
            AnimatedScoreTallyPhase var5 = (AnimatedScoreTallyPhase) null;
            RegistrationAgreementPane.addTallyScoreAndFloatingLabel(67, (byte) 78, -61, (AnimatedScoreTallyPhase) null);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ph.E(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_E = null;
        if (!param0) {
          field_E = (FullscreenFocusCanvas) null;
        }
    }

    private final String getAgreementLinkClosingTag(int param0) {
        int var2 = 101 % ((param0 + 27) / 56);
        return "</col></u>";
    }

    static {
    }
}
