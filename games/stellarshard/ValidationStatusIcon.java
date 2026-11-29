/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusIcon extends InteractiveWidget {
    static int field_J;
    private int field_I;
    static String field_G;
    static String field_F;
    private FieldValidator field_H;

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        Sprite var15 = null;
        Sprite var18 = null;
        Sprite var12 = null;
        Sprite var21 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = stellarshard.field_B;
        int var9Lifetime1;
        int var10Lifetime1;
        super.drawWidget(param0, param1, param2, param3);
        if (param0 != 0) {
          return;
        }
        int var5 = param3 + this.field_w + (this.field_p >> 1);
        int var6 = (this.field_t >> 1) + (param2 + this.field_k);
        OverlayUiTheme var8 = this.field_H.getValidationStatus(-28036);
        if (HighscoreResponseHandler.field_c == var8) {
          var15 = DualLinkNode.field_p[0];
          var9 = var15.field_w << 1;
          var10 = var15.field_x << 1;
          if (PendingRankingListRequest.field_s == null) {
            PendingRankingListRequest.field_s = new Sprite(var9, var10);
            AchievementRecorder.pushSpriteRasterTarget(PendingRankingListRequest.field_s, 1);
            var15.drawRotatedAboutBilinear(112, 144, var15.field_w << 4, var15.field_x << 4, -this.field_I << 10, 4096);
            DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
            PendingRankingListRequest.field_s.drawAdditive(-var15.field_w + var5, -var15.field_x + var6, 256);
            return;
          }
          if (var9 > PendingRankingListRequest.field_s.field_v) {
            PendingRankingListRequest.field_s = new Sprite(var9, var10);
            AchievementRecorder.pushSpriteRasterTarget(PendingRankingListRequest.field_s, 1);
            var15.drawRotatedAboutBilinear(112, 144, var15.field_w << 4, var15.field_x << 4, -this.field_I << 10, 4096);
            DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
            PendingRankingListRequest.field_s.drawAdditive(-var15.field_w + var5, -var15.field_x + var6, 256);
            return;
          }
          if (PendingRankingListRequest.field_s.field_y >= var10) {
            AchievementRecorder.pushSpriteRasterTarget(PendingRankingListRequest.field_s, 1);
            SoftwareRasterizer.clearRaster();
            var15.drawRotatedAboutBilinear(112, 144, var15.field_w << 4, var15.field_x << 4, -this.field_I << 10, 4096);
            DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
            PendingRankingListRequest.field_s.drawAdditive(-var15.field_w + var5, -var15.field_x + var6, 256);
            return;
          }
          PendingRankingListRequest.field_s = new Sprite(var9, var10);
          AchievementRecorder.pushSpriteRasterTarget(PendingRankingListRequest.field_s, 1);
          var15.drawRotatedAboutBilinear(112, 144, var15.field_w << 4, var15.field_x << 4, -this.field_I << 10, 4096);
          DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
          PendingRankingListRequest.field_s.drawAdditive(-var15.field_w + var5, -var15.field_x + var6, 256);
          return;
        }
        if (var8 == TextLayout.field_d) {
          var18 = DualLinkNode.field_p[0];
          var9Lifetime1 = var18.field_w << 1;
          var10Lifetime1 = var18.field_x << 1;
          if (PendingRankingListRequest.field_s == null) {
            PendingRankingListRequest.field_s = new Sprite(var9Lifetime1, var10Lifetime1);
            AchievementRecorder.pushSpriteRasterTarget(PendingRankingListRequest.field_s, 1);
            var18.drawRotatedAboutBilinear(112, 144, var18.field_w << 4, var18.field_x << 4, -this.field_I << 10, 4096);
            DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
            PendingRankingListRequest.field_s.drawAdditive(-var18.field_w + var5, -var18.field_x + var6, 256);
            return;
          }
          if (var9Lifetime1 > PendingRankingListRequest.field_s.field_v) {
            PendingRankingListRequest.field_s = new Sprite(var9Lifetime1, var10Lifetime1);
            AchievementRecorder.pushSpriteRasterTarget(PendingRankingListRequest.field_s, 1);
            var18.drawRotatedAboutBilinear(112, 144, var18.field_w << 4, var18.field_x << 4, -this.field_I << 10, 4096);
            DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
            PendingRankingListRequest.field_s.drawAdditive(-var18.field_w + var5, -var18.field_x + var6, 256);
            return;
          }
          if (PendingRankingListRequest.field_s.field_y >= var10Lifetime1) {
            AchievementRecorder.pushSpriteRasterTarget(PendingRankingListRequest.field_s, 1);
            SoftwareRasterizer.clearRaster();
            var18.drawRotatedAboutBilinear(112, 144, var18.field_w << 4, var18.field_x << 4, -this.field_I << 10, 4096);
            DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
            PendingRankingListRequest.field_s.drawAdditive(-var18.field_w + var5, -var18.field_x + var6, 256);
            return;
          }
          PendingRankingListRequest.field_s = new Sprite(var9Lifetime1, var10Lifetime1);
          AchievementRecorder.pushSpriteRasterTarget(PendingRankingListRequest.field_s, 1);
          var18.drawRotatedAboutBilinear(112, 144, var18.field_w << 4, var18.field_x << 4, -this.field_I << 10, 4096);
          DefaultTextWidgetRenderer.restoreSavedRasterState((byte) -58);
          PendingRankingListRequest.field_s.drawAdditive(-var18.field_w + var5, -var18.field_x + var6, 256);
          return;
        }
        if (var8 == GameFontResources.field_c) {
          var12 = DualLinkNode.field_p[2];
          var12.drawAdditive(-(var12.field_v >> 1) + var5, -(var12.field_y >> 1) + var6, 256);
          return;
        }
        if (var8 == AccountTextCharacterCheck.field_c) {
          var21 = DualLinkNode.field_p[1];
          var21.drawAdditive(var5 - (var21.field_v >> 1), -(var21.field_y >> 1) + var6, 256);
          return;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_F = null;
        if (param0 != 25) {
          field_G = (String) null;
          field_G = null;
          return;
        }
        field_G = null;
    }

    final static void writeRankingRequestPacket(PendingRankingRequest param0, int param1, byte param2) {
        CipheredBitPacketBuffer var3 = null;
        try {
          if (param2 <= 11) {
            field_F = (String) null;
          }
          var3 = StandardContentDialog.field_fb;
          var3.writeCipheredByte(param1, 950);
          var3.writeByte(false, param0.field_q);
          var3.writeShort(param0.field_n, -115);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ii.K(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void snapshotPointerInput(int param0) {
        Object var1 = null;
        Throwable decompiledCaughtException = null;
        Object var1_ref = null;
        var1_ref = AccountDialogState.field_c;
        synchronized (var1_ref) {
          ArchiveNetworkClient.field_n = MenuRowController.field_g;
          if (param0 != 256) {
            return;
          }
          GameApplet.field_e = GameApplet.field_e + 1;
          StartupUiState.field_e = StandardContentDialog.field_gb;
          KeyHandler.field_a = ArchiveGroupLoadingStatus.field_e;
          NineSliceFrame.field_a = DelegatingCanvas.field_a;
          DelegatingCanvas.field_a = false;
          ClientInputTiming.field_c = AppletUrlContext.field_b;
          FullscreenNoticeType.field_b = ReflectionCheckQueue.field_b;
          ReflectionCheckQueue.field_e = ContentTransitionDialog.field_R;
          AppletUrlContext.field_b = 0;
        }
    }

    final boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -2147483648) {
            var4 = (UiWidget) null;
            this.updatePointer(43, false, 76, (UiWidget) null);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ii.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void updatePointer(int param0, boolean param1, int param2, UiWidget param3) {
        try {
          this.field_I = this.field_I + 1;
          super.updatePointer(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ii.N(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final String getTooltipText(int param0) {
        if (param0 != 3690) {
          return (String) null;
        }
        if (!this.field_q) {
          return null;
        }
        return this.field_H.getValidationMessage(-22773);
    }

    ValidationStatusIcon(FieldValidator param0) {
        try {
          this.field_H = param0;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ii.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_G = "Fullscreen play is an option available to subscribing members only. For more details see the website.";
        field_F = null;
    }
}
