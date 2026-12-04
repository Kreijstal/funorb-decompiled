/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MasteryOrbWidget extends DungeonImageButton {
    static int field_S;
    static int field_T;
    static String field_Q;
    static int[][] field_R;
    int field_O;
    static String field_P;

    final static void queuePolicyPageNavigation(String param0, byte param1) {
        try {
          DungeonConstructionBudget.field_d = param0;
          DungeonFrameDrawing.setClientOverlayStage(93, 12);
          if (param1 != 58) {
            MasteryOrbWidget.releaseIntroSlideshowResources(87);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "lk.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawWidget(int param0, int param1, int param2) {
        int var4 = 0;
        int var5 = 0;
        if (param1 == 8187) {
          var4 = param0 + this.field_t;
          var5 = this.field_i + param2;
          SpriteAnimationPlayer.field_l[this.field_O].drawGlowingOrb(20 + var5, 30 + var4, true, 30);
          super.drawWidget(param0, param1 ^ 0, param2);
          return;
        }
    }

    MasteryOrbWidget(int param0, int param1, int param2, int param3, int param4) {
        super(param0, param1, param2, param3, 0);
        this.field_O = param4;
        this.refreshMasteryOrbArtwork(255);
    }

    public static void clearMasteryOrbStatics(int param0) {
        field_Q = null;
        field_R = (int[][]) null;
        if (param0 == 25161) {
          field_P = null;
          return;
        }
        String var2 = (String) null;
        MasteryOrbWidget.queuePolicyPageNavigation((String) null, (byte) -122);
        field_P = null;
    }

    final void refreshMasteryOrbArtwork(int param0) {
        String var9 = null;
        String var10 = null;
        String var11 = null;
        String var12 = null;
        String var14 = null;
        String var13 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var2 = DungeonProfileState.field_d.field_J[this.field_O];
        int var3 = DungeonProfileState.field_d.field_F[this.field_O];
        Object var4 = null;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var6Lifetime4;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        if (var2 != 0) {
          var9 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var2)}, ResourceArchive.field_i, 30496);
          var4 = var9;
          var4 = var9;
          var4 = var9;
          if (var3 != 0) {
            var4 = var9 + ", " + StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var3)}, ClientOverlayActionSupport.field_a, 30496);
          }
          if (!FixedPointVector3.usesStandardClientDisplay(false)) {
            var10 = RaidRankingsQueue.field_b[this.field_O];
            var6 = DungeonOverviewScreen.field_v.stringWidth(var10);
            var7 = DungeonOverviewScreen.field_v.field_H + ChatMessage.field_b.field_E;
            if (var4 != null) {
              var8 = DungeonOverviewScreen.field_v.stringWidth((String) (var4));
              if (var8 > var6) {
                var6 = var8;
              }
              var7 = var7 + DungeonOverviewScreen.field_v.field_H;
            }
            this.field_K = new RgbSprite(var6, var7);
            this.field_H = new RgbSprite(var6, var7);
            this.field_z = new RgbSprite(var6, var7);
            NormalMappedRenderTargetStack.saveRenderTarget();
            this.field_K.bindAsRenderTarget();
            DungeonOverviewScreen.field_v.drawString(var10, 0, ChatMessage.field_b.field_H, 12632256, -1);
            if (var4 == null) {
              this.field_H.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              this.field_K.drawSilhouette(0, 0, 16744448);
              this.field_z.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              this.field_K.drawSilhouette(0, 0, 12690143);
              NormalMappedRenderTargetStack.restoreRenderTarget();
              this.field_K.field_A = this.field_x - var7 >> 1;
              this.field_K.field_w = 60;
              this.field_H.field_w = 60;
              this.field_H.field_A = this.field_x - var7 >> 1;
              this.field_z.field_w = 60;
              this.field_z.field_A = this.field_x - var7 >> 1;
              this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_z, param0, (byte) -33);
              this.field_N = CheckboxWidget.createColoredSpriteOutline(16, this.field_H, 16711680, (byte) -18);
              return;
            }
            DungeonOverviewScreen.field_v.drawString((String) (var4), 0, ChatMessage.field_b.field_H * 2, 8421504, -1);
            this.field_H.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            this.field_K.drawSilhouette(0, 0, 16744448);
            this.field_z.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            this.field_K.drawSilhouette(0, 0, 12690143);
            NormalMappedRenderTargetStack.restoreRenderTarget();
            this.field_K.field_A = this.field_x - var7 >> 1;
            this.field_K.field_w = 60;
            this.field_H.field_w = 60;
            this.field_H.field_A = this.field_x - var7 >> 1;
            this.field_z.field_w = 60;
            this.field_z.field_A = this.field_x - var7 >> 1;
            this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_z, param0, (byte) -33);
            this.field_N = CheckboxWidget.createColoredSpriteOutline(16, this.field_H, 16711680, (byte) -18);
            return;
          }
          if (!AchievementIconEntry.field_m[this.field_O]) {
            var11 = RaidRankingsQueue.field_b[this.field_O];
            var6Lifetime2 = DungeonOverviewScreen.field_v.stringWidth(var11);
            var7Lifetime2 = DungeonOverviewScreen.field_v.field_H + ChatMessage.field_b.field_E;
            if (var4 != null) {
              var8Lifetime2 = DungeonOverviewScreen.field_v.stringWidth((String) (var4));
              if (var8Lifetime2 > var6Lifetime2) {
                var6Lifetime2 = var8Lifetime2;
              }
              var7Lifetime2 = var7Lifetime2 + DungeonOverviewScreen.field_v.field_H;
            }
            this.field_K = new RgbSprite(var6Lifetime2, var7Lifetime2);
            this.field_H = new RgbSprite(var6Lifetime2, var7Lifetime2);
            this.field_z = new RgbSprite(var6Lifetime2, var7Lifetime2);
            NormalMappedRenderTargetStack.saveRenderTarget();
            this.field_K.bindAsRenderTarget();
            DungeonOverviewScreen.field_v.drawString(var11, 0, ChatMessage.field_b.field_H, 12632256, -1);
            if (var4 == null) {
              this.field_H.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              this.field_K.drawSilhouette(0, 0, 16744448);
              this.field_z.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              this.field_K.drawSilhouette(0, 0, 12690143);
              NormalMappedRenderTargetStack.restoreRenderTarget();
              this.field_K.field_A = this.field_x - var7Lifetime2 >> 1;
              this.field_K.field_w = 60;
              this.field_H.field_w = 60;
              this.field_H.field_A = this.field_x - var7Lifetime2 >> 1;
              this.field_z.field_w = 60;
              this.field_z.field_A = this.field_x - var7Lifetime2 >> 1;
              this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_z, param0, (byte) -33);
              this.field_N = CheckboxWidget.createColoredSpriteOutline(16, this.field_H, 16711680, (byte) -18);
              return;
            }
            DungeonOverviewScreen.field_v.drawString((String) (var4), 0, ChatMessage.field_b.field_H * 2, 8421504, -1);
            this.field_H.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            this.field_K.drawSilhouette(0, 0, 16744448);
            this.field_z.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            this.field_K.drawSilhouette(0, 0, 12690143);
            NormalMappedRenderTargetStack.restoreRenderTarget();
            this.field_K.field_A = this.field_x - var7Lifetime2 >> 1;
            this.field_K.field_w = 60;
            this.field_H.field_w = 60;
            this.field_H.field_A = this.field_x - var7Lifetime2 >> 1;
            this.field_z.field_w = 60;
            this.field_z.field_A = this.field_x - var7Lifetime2 >> 1;
            this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_z, param0, (byte) -33);
            this.field_N = CheckboxWidget.createColoredSpriteOutline(16, this.field_H, 16711680, (byte) -18);
            return;
          }
          if (var2 < 5) {
            var12 = RaidRankingsQueue.field_b[this.field_O];
            var6Lifetime3 = DungeonOverviewScreen.field_v.stringWidth(var12);
            var7Lifetime3 = DungeonOverviewScreen.field_v.field_H + ChatMessage.field_b.field_E;
            if (var4 != null) {
              var8Lifetime3 = DungeonOverviewScreen.field_v.stringWidth((String) (var4));
              if (var8Lifetime3 > var6Lifetime3) {
                var6Lifetime3 = var8Lifetime3;
              }
              var7Lifetime3 = var7Lifetime3 + DungeonOverviewScreen.field_v.field_H;
            }
            this.field_K = new RgbSprite(var6Lifetime3, var7Lifetime3);
            this.field_H = new RgbSprite(var6Lifetime3, var7Lifetime3);
            this.field_z = new RgbSprite(var6Lifetime3, var7Lifetime3);
            NormalMappedRenderTargetStack.saveRenderTarget();
            this.field_K.bindAsRenderTarget();
            DungeonOverviewScreen.field_v.drawString(var12, 0, ChatMessage.field_b.field_H, 12632256, -1);
            if (var4 == null) {
              this.field_H.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              this.field_K.drawSilhouette(0, 0, 16744448);
              this.field_z.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              this.field_K.drawSilhouette(0, 0, 12690143);
              NormalMappedRenderTargetStack.restoreRenderTarget();
              this.field_K.field_A = this.field_x - var7Lifetime3 >> 1;
              this.field_K.field_w = 60;
              this.field_H.field_w = 60;
              this.field_H.field_A = this.field_x - var7Lifetime3 >> 1;
              this.field_z.field_w = 60;
              this.field_z.field_A = this.field_x - var7Lifetime3 >> 1;
              this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_z, param0, (byte) -33);
              this.field_N = CheckboxWidget.createColoredSpriteOutline(16, this.field_H, 16711680, (byte) -18);
              return;
            }
            DungeonOverviewScreen.field_v.drawString((String) (var4), 0, ChatMessage.field_b.field_H * 2, 8421504, -1);
            this.field_H.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            this.field_K.drawSilhouette(0, 0, 16744448);
            this.field_z.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            this.field_K.drawSilhouette(0, 0, 12690143);
            NormalMappedRenderTargetStack.restoreRenderTarget();
            this.field_K.field_A = this.field_x - var7Lifetime3 >> 1;
            this.field_K.field_w = 60;
            this.field_H.field_w = 60;
            this.field_H.field_A = this.field_x - var7Lifetime3 >> 1;
            this.field_z.field_w = 60;
            this.field_z.field_A = this.field_x - var7Lifetime3 >> 1;
            this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_z, param0, (byte) -33);
            this.field_N = CheckboxWidget.createColoredSpriteOutline(16, this.field_H, 16711680, (byte) -18);
            return;
          }
          var14 = (String) (var4) + ", " + TriangleMesh.field_j;
          var13 = RaidRankingsQueue.field_b[this.field_O];
          var6Lifetime4 = DungeonOverviewScreen.field_v.stringWidth(var13);
          var7Lifetime4 = DungeonOverviewScreen.field_v.field_H + ChatMessage.field_b.field_E;
          if (var14 != null) {
            var8Lifetime4 = DungeonOverviewScreen.field_v.stringWidth(var14);
            if (var8Lifetime4 > var6Lifetime4) {
              var6Lifetime4 = var8Lifetime4;
            }
            var7Lifetime4 = var7Lifetime4 + DungeonOverviewScreen.field_v.field_H;
          }
          this.field_K = new RgbSprite(var6Lifetime4, var7Lifetime4);
          this.field_H = new RgbSprite(var6Lifetime4, var7Lifetime4);
          this.field_z = new RgbSprite(var6Lifetime4, var7Lifetime4);
          NormalMappedRenderTargetStack.saveRenderTarget();
          this.field_K.bindAsRenderTarget();
          DungeonOverviewScreen.field_v.drawString(var13, 0, ChatMessage.field_b.field_H, 12632256, -1);
          if (var14 == null) {
            this.field_H.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            this.field_K.drawSilhouette(0, 0, 16744448);
            this.field_z.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            this.field_K.drawSilhouette(0, 0, 12690143);
            NormalMappedRenderTargetStack.restoreRenderTarget();
            this.field_K.field_A = this.field_x - var7Lifetime4 >> 1;
            this.field_K.field_w = 60;
            this.field_H.field_w = 60;
            this.field_H.field_A = this.field_x - var7Lifetime4 >> 1;
            this.field_z.field_w = 60;
            this.field_z.field_A = this.field_x - var7Lifetime4 >> 1;
            this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_z, param0, (byte) -33);
            this.field_N = CheckboxWidget.createColoredSpriteOutline(16, this.field_H, 16711680, (byte) -18);
            return;
          }
          DungeonOverviewScreen.field_v.drawString(var14, 0, ChatMessage.field_b.field_H * 2, 8421504, -1);
          this.field_H.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          this.field_K.drawSilhouette(0, 0, 16744448);
          this.field_z.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          this.field_K.drawSilhouette(0, 0, 12690143);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          this.field_K.field_A = this.field_x - var7Lifetime4 >> 1;
          this.field_K.field_w = 60;
          this.field_H.field_w = 60;
          this.field_H.field_A = this.field_x - var7Lifetime4 >> 1;
          this.field_z.field_w = 60;
          this.field_z.field_A = this.field_x - var7Lifetime4 >> 1;
          this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_z, param0, (byte) -33);
          this.field_N = CheckboxWidget.createColoredSpriteOutline(16, this.field_H, 16711680, (byte) -18);
          return;
        }
        if (var3 != 0) {
          var4 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var3)}, ClientOverlayActionSupport.field_a, 30496);
        }
        String var15 = RaidRankingsQueue.field_b[this.field_O];
        var6Lifetime1 = DungeonOverviewScreen.field_v.stringWidth(var15);
        var7Lifetime1 = DungeonOverviewScreen.field_v.field_H + ChatMessage.field_b.field_E;
        if (var4 != null) {
          var8Lifetime1 = DungeonOverviewScreen.field_v.stringWidth((String) (var4));
          if (var8Lifetime1 > var6Lifetime1) {
            var6Lifetime1 = var8Lifetime1;
          }
          var7Lifetime1 = var7Lifetime1 + DungeonOverviewScreen.field_v.field_H;
        }
        this.field_K = new RgbSprite(var6Lifetime1, var7Lifetime1);
        this.field_H = new RgbSprite(var6Lifetime1, var7Lifetime1);
        this.field_z = new RgbSprite(var6Lifetime1, var7Lifetime1);
        NormalMappedRenderTargetStack.saveRenderTarget();
        this.field_K.bindAsRenderTarget();
        DungeonOverviewScreen.field_v.drawString(var15, 0, ChatMessage.field_b.field_H, 12632256, -1);
        if (var4 == null) {
          this.field_H.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          this.field_K.drawSilhouette(0, 0, 16744448);
          this.field_z.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          this.field_K.drawSilhouette(0, 0, 12690143);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          this.field_K.field_A = this.field_x - var7Lifetime1 >> 1;
          this.field_K.field_w = 60;
          this.field_H.field_w = 60;
          this.field_H.field_A = this.field_x - var7Lifetime1 >> 1;
          this.field_z.field_w = 60;
          this.field_z.field_A = this.field_x - var7Lifetime1 >> 1;
          this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_z, param0, (byte) -33);
          this.field_N = CheckboxWidget.createColoredSpriteOutline(16, this.field_H, 16711680, (byte) -18);
          return;
        }
        DungeonOverviewScreen.field_v.drawString((String) (var4), 0, ChatMessage.field_b.field_H * 2, 8421504, -1);
        this.field_H.bindAsRenderTarget();
        SoftwareRasterizer.clearRaster();
        this.field_K.drawSilhouette(0, 0, 16744448);
        this.field_z.bindAsRenderTarget();
        SoftwareRasterizer.clearRaster();
        this.field_K.drawSilhouette(0, 0, 12690143);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        this.field_K.field_A = this.field_x - var7Lifetime1 >> 1;
        this.field_K.field_w = 60;
        this.field_H.field_w = 60;
        this.field_H.field_A = this.field_x - var7Lifetime1 >> 1;
        this.field_z.field_w = 60;
        this.field_z.field_A = this.field_x - var7Lifetime1 >> 1;
        this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_z, param0, (byte) -33);
        this.field_N = CheckboxWidget.createColoredSpriteOutline(16, this.field_H, 16711680, (byte) -18);
    }

    final static String formatArchiveLoadingStatus(String param0, ResourceArchive param1, String param2, byte param3) {
        RuntimeException var4 = null;
        String stackIn_2_0 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1.ensureIndexLoaded(-14354)) {
            stackIn_2_0 = (String) (param2);
            return stackIn_2_0;
          }
          if (param3 <= -119) {
            stackIn_7_0 = param0 + " - " + param1.getArchiveLoadPercent(100) + "%";
            return stackIn_7_0;
          }
          stackIn_5_0 = (String) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("lk.D(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void releaseIntroSlideshowResources(int param0) {
        GuestPlayConfirmationForm.field_K = null;
        GouraudTriangleDrawing.field_b = null;
        ConfirmedEmailAvailabilityValidator.field_o = null;
        RaidSetupAndResultsDialog.field_B = false;
        if (param0 != 16) {
          field_S = 2;
        } else {
          System.gc();
          return;
        }
        System.gc();
    }

    final void drawWidgetBackground(int param0, int param1, byte param2) {
        int var6 = 0;
        int var8 = DungeonAssault.field_K;
        int var4 = this.field_t + param0;
        int var5 = param1 + this.field_i;
        int var7 = 63 / ((param2 - 41) / 61);
        for (var6 = 0; 10 > var6; var6++) {
          SoftwareRasterizer.fillCircleAlpha(30 + var4, 20 + var5, 20 + var6, 0, 16);
        }
    }

    static {
        field_P = "CONFIRM";
        field_S = 0;
        field_Q = "Your email address is used to identify this account";
    }
}
