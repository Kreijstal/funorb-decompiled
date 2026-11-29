/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RegistrationAgreementPane extends DequeWidgetContainer implements TextHotspotListener, WidgetActivationListener {
    static IndexedSprite field_K;
    private AccountCreationResultPanel field_J;
    static boolean field_M;
    private RichTextWidget field_L;
    private InteractiveWidget field_I;

    RegistrationAgreementPane(AccountCreationResultPanel param0) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        String var7 = null;
        int var3 = 0;
        DefaultTextWidgetRenderer var4 = null;
        int var5 = 0;
        int var6 = 0;
        try {
          this.field_J = param0;
          this.field_I = new InteractiveWidget(StrongCacheValueEntry.field_A, (WidgetEventListener) null);
          this.field_I.field_A = (WidgetRenderer) ((Object) new TintedButtonRenderer());
          var7 = DefaultTextStyle.substituteIndexedPlaceholders((byte) -98, PlaceEffluviumOreEditorTool.field_b, new String[]{this.getAgreementLinkOpeningTag(false), this.getAgreementLinkClosingTag((byte) -65)});
          var3 = 20;
          var4 = new DefaultTextWidgetRenderer(FinishEditingAction.field_d, 0, 0, 0, 0, 16777215, -1, 3, 0, FinishEditingAction.field_d.field_I, -1, 2147483647, true);
          this.field_L = new RichTextWidget(var7, var4);
          this.field_L.field_n = "";
          this.field_L.setHotspotTooltip(-24, 0, ExpansionPanelState.field_d);
          this.field_L.setHotspotTooltip(-100, 1, ExpansionPanelState.field_d);
          this.field_L.field_v = -40 + this.field_v;
          this.field_L.field_y = (WidgetEventListener) (this);
          this.field_L.setTextBounds(26, -40 + this.field_v, 32088, var3);
          var3 = var3 + (15 + this.field_L.field_q);
          this.addChild(-1, this.field_L);
          var5 = 4;
          var6 = 200;
          this.field_I.setBounds(40, -82, -var6 + 300 >> 1, var6, var3);
          this.field_I.field_y = (WidgetEventListener) (this);
          this.addChild(-1, this.field_I);
          this.setBounds(var5 + var3 + 55, -99, 0, 300, 0);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ba.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final String getAgreementLinkClosingTag(byte param0) {
        if (param0 != -65) {
          field_K = (IndexedSprite) null;
          return "</col></u>";
        }
        return "</col></u>";
    }

    public final void onTextHotspotActivated(RichTextWidget param0, int param1, int param2, int param3) {
        String discarded$1 = null;
        RuntimeException var5 = null;
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = MinerDisturbance.field_ab;
        try {
          if (param2 != 12278) {
            discarded$1 = this.getAgreementLinkOpeningTag(true);
          }
          if (param3 == 0) {
            GuestPlayConfirmationForm.queueAppletPageNavigation(5, "terms.ws");
            return;
          }
          if (param3 == 1) {
            GuestPlayConfirmationForm.queueAppletPageNavigation(5, "privacy.ws");
            return;
          }
          if (2 != param3) {
            return;
          }
          GuestPlayConfirmationForm.queueAppletPageNavigation(5, "conduct.ws");
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ba.I(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void resetStaticState(byte param0) {
        field_K = null;
        if (param0 < 49) {
          field_M = false;
        }
    }

    private final String getAgreementLinkOpeningTag(boolean param0) {
        if (param0) {
          return (String) null;
        }
        return "<u=2164A2><col=2164A2>";
    }

    final boolean handleKey(char param0, UiWidget param1, byte param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (98 == param3) {
            stackIn_6_0 = this.focusPreviousChild(param1, 0);
            return stackIn_6_0;
          }
          if (param3 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild(param1, (byte) 12);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("ba.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, byte param1, InteractiveWidget param2, int param3, int param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 6) {
            RegistrationAgreementPane.resetStaticState((byte) 20);
          }
          if (this.field_I != param2) {
            return;
          }
          SoftwareMesh.startLoginWithRegistrationCredentials(-94);
          this.field_J.closeDialog(2121792);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_7_0 = var6;
          stackIn_7_1 = new StringBuilder().append("ba.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void loadMineMusicTracks(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, boolean param3, ResourceArchive param4) {
        MidiPcmStream stackIn_4_0 = null;
        boolean stackIn_5_1 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        SoundCache var6 = null;
        try {
          TitleMusicAndTextSupport.field_a = MusicTrack.load(param4, "", "md_title_music");
          ClientTextAndRasterSupport.field_d = MusicTrack.load(param4, "", "md_game_music");
          MineMenuPageSwitch.field_b = MusicTrack.load(param4, "", "md_volcano_music");
          DefaultTextWidgetRenderer.field_p = MusicTrack.load(param4, "", "md_ice_music");
          PlaceBouldersEditorTool.field_a = MusicTrack.load(param4, "", "md_ice_panic_music");
          DualLinkNode.field_s = MusicTrack.load(param4, "", "md_win");
          GrowableIntArray.field_e = MusicTrack.load(param4, "", "md_lose");
          var6 = new SoundCache(param0, param1);
          MineMusicAndScoreState.field_a.prepareTrackSamples(false, TitleMusicAndTextSupport.field_a, var6, 0, param2);
          if (!param3) {
            return;
          }
          MineMusicAndScoreState.field_a.prepareTrackSamples(false, ClientTextAndRasterSupport.field_d, var6, 0, param2);
          stackIn_4_0 = MineMusicAndScoreState.field_a;
          stackIn_5_1 = !(param3);
          ((MidiPcmStream) (Object) stackIn_4_0).prepareTrackSamples(stackIn_5_1, MineMenuPageSwitch.field_b, var6, 0, param2);
          MineMusicAndScoreState.field_a.prepareTrackSamples(false, DefaultTextWidgetRenderer.field_p, var6, 0, param2);
          MineMusicAndScoreState.field_a.prepareTrackSamples(false, PlaceBouldersEditorTool.field_a, var6, 0, param2);
          MineMusicAndScoreState.field_a.prepareTrackSamples(false, DualLinkNode.field_s, var6, 0, param2);
          MineMusicAndScoreState.field_a.prepareTrackSamples(false, GrowableIntArray.field_e, var6, 0, param2);
          MineMusicAndScoreState.field_a.releasePatchSampleIds(100);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("ba.D(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    static {
    }
}
