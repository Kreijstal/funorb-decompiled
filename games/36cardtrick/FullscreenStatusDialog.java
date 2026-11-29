/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    static int field_W;
    private InteractiveWidget field_Y;
    static int field_X;

    final static IndexedSprite[] loadIndexedSpriteFramesById(int param0, ResourceArchive param1, int param2, int param3) {
        RuntimeException var4 = null;
        IndexedSprite[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 505437496) {
            field_W = 25;
          }
          if (!OverlayFrameResources.decodeSpriteSheetFromArchive(param0, param2, param3 ^ 505429695, param1)) {
            return null;
          }
          stackIn_6_0 = SectorCacheStore.createDecodedIndexedSprites(param3 - 502094224);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("ol.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, int param4) {
        int var6_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          var6_int = -98 / ((-62 - param1) / 32);
          if (this.field_Y == param3) {
            this.closeStatusNotice(0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_5_0 = var6;
          stackIn_5_1 = new StringBuilder().append("ol.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param4).append(')').toString());
        }
    }

    private final InteractiveWidget createCloseButton(String param0, int param1, WidgetEventListener param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        ResourceArchive var6 = null;
        InteractiveWidget stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param0, param2);
          if (param1 != -29995) {
            var6 = (ResourceArchive) null;
            FullscreenStatusDialog.loadIndexedSpriteFramesById(76, (ResourceArchive) null, 39, 118);
          }
          var4.field_v = (WidgetRenderer) ((Object) new ButtonRenderer());
          var5 = -6 + this.field_q;
          this.field_q = this.field_q + 38;
          var4.setBounds(30, var5, -14 + this.field_h - 16, 15, true);
          this.addChild(var4, (byte) 118);
          this.refreshLayout(26947);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("ol.GA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    FullscreenStatusDialog(ModalDialogHost param0, FullscreenNoticeType param1) {
        super(param0, 200, 150);
        Object var3 = null;
        Object stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        UiWidget var4 = null;
        try {
          var3 = null;
          if (param1 == AchievementProgressRequest.field_l) {
            var3 = FullscreenAndAccountMessages.field_a;
          } else {
            if (param1 == BufferedRandomAccessFile.field_b) {
              var3 = LoginCredentialType.field_d;
              this.field_q = this.field_q + 10;
              if (DialogLayoutAndSpriteOffsets.canUseAdaptiveViewportSize(false)) {
                this.field_q = this.field_q + 20;
                var3 = GameApplet.field_f;
              }
            } else {
              if (IndexedSpriteState.field_d == param1) {
                var3 = AchievementQueueAndOverlayResources.field_b;
                this.field_q = this.field_q + 30;
              }
            }
          }
          var4 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var4.field_o = 0;
          var4.field_q = 80;
          var4.field_i = 50;
          var4.field_h = this.field_h;
          var4.field_v = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(MenuThemeAndChatHistory.field_c, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(var4, (byte) 118);
          this.field_Y = this.createCloseButton(PendingLeaderboardAcknowledgement.field_i, -29995, (WidgetEventListener) (this));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("ol.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    private final void closeStatusNotice(int param0) {
        if (param0 != 0) {
          return;
        }
        if (!this.field_E) {
          return;
        }
        this.field_E = false;
    }

    final static RgbSprite[] createDecodedRgbOrArgbSprites(int param0) {
        int var2 = 0;
        int var6 = 0;
        int var7 = 0;
        RgbSprite[] var1;
        int var3;
        byte[] var5;
        int[] var6_ref_int__;
        int var8;
        byte[] var9;
        int[] var10;
        byte[] var11;
        int[] var13;
        byte[] var15;
        int[] var17;
        byte[] var21;
        int[] var22;
        var8 = Main.field_T;
        var1 = new RgbSprite[SpriteTextureProvider.field_c];
        for (var2 = 0; var2 < SpriteTextureProvider.field_c; var2++) {
          var3 = NetworkArchiveRequest.field_q[var2] * MenuTransitionAndSpriteState.field_a[var2];
          var21 = EmailFormatValidator.field_k[var2];
          if (!InteractiveWidget.field_y[var2]) {
            var10 = new int[var3];
            var22 = var10;
            for (var6 = 0; var6 < var3; var6++) {
              var10[var6] = ImageProducerRasterBuffer.field_i[ScoreRowDecoder.bitwiseAnd((int) var21[var6], 255)];
            }
            var1[var2] = new RgbSprite(ConfirmedEmailAvailabilityValidator.field_l, FrameTimer.field_a, DialogLayoutAndSpriteOffsets.field_c[var2], FullscreenNoticeType.field_b[var2], NetworkArchiveRequest.field_q[var2], MenuTransitionAndSpriteState.field_a[var2], var22);
          } else {
            var15 = QuickChatPhraseDefinition.field_r[var2];
            var11 = var15;
            var9 = var11;
            var5 = var9;
            var17 = new int[var3];
            var13 = var17;
            var6_ref_int__ = var13;
            for (var7 = 0; var3 > var7; var7++) {
              var6_ref_int__[var7] = GameApplet.intOr(ScoreRowDecoder.bitwiseAnd(255, (int) var15[var7]) << 24, ImageProducerRasterBuffer.field_i[ScoreRowDecoder.bitwiseAnd((int) var21[var7], 255)]);
            }
            var1[var2] = (RgbSprite) ((Object) new ArgbSprite(ConfirmedEmailAvailabilityValidator.field_l, FrameTimer.field_a, DialogLayoutAndSpriteOffsets.field_c[var2], FullscreenNoticeType.field_b[var2], NetworkArchiveRequest.field_q[var2], MenuTransitionAndSpriteState.field_a[var2], var17));
          }
        }
        PendingAchievementAcknowledgement.clearDecodedSpriteData(79);
        if (param0 >= -84) {
          FullscreenStatusDialog.createDecodedRgbOrArgbSprites(-125);
        }
        return var1;
    }

    static {
        field_X = 0;
    }
}
