/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetRenderStyle {
    private int field_d;
    Sprite[] field_c;
    private int field_e;
    private boolean field_b;
    private int field_h;
    Sprite field_g;
    private int field_a;
    private int field_f;

    final static boolean dispatchActiveWidgetInput(int param0, int param1, int param2, boolean param3) {
        if (param3) {
          LobbyChatEntry var5 = (LobbyChatEntry) null;
          WidgetRenderStyle.getChatMessageColor(false, (LobbyChatEntry) null);
        }
        if (AlphaWidgetContainer.field_I) {
          return BirthMonthSelector.field_d.processKeyInput(DefeatedCreatureEntry.field_j, (byte) 7, TileSpriteParticleAnimation.field_k);
        }
        if (MoveOrder.field_k) {
          return CachedRasterTextureProvider.handleQuickChatKey(93, param1, param0);
        }
        if (ParticleRandomAndLobbyLayoutState.submitChatComposerMessage(param1, (byte) -89, param0)) {
          return true;
        }
        if (ToggleBoxPainter.field_j) {
          return false;
        }
        return GzipDecompressor.handleChatComposerTextKey(param2, 1, param1);
    }

    final void copyStyleTo(int param0, WidgetRenderStyle param1) {
        if (param0 != 8) {
          return;
        }
        try {
          param1.field_g = this.field_g;
          param1.field_a = this.field_a;
          param1.field_b = this.field_b;
          param1.field_c = this.field_c;
          param1.field_f = this.field_f;
          param1.field_e = this.field_e;
          param1.field_d = this.field_d;
          param1.field_h = this.field_h;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tc.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final WidgetRenderStyle setVerticalOffset(byte param0, int param1) {
        this.field_d = param1;
        if (param0 != 0) {
          this.field_d = 23;
        }
        return this;
    }

    final WidgetRenderStyle setBackgroundSprites(Sprite[] param0, byte param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -40) {
            WidgetRenderStyle.sendPendingClientRecords(-101, -18);
          }
          this.field_c = param0;
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("tc.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawDepthSortedModels(int param0) {
        int var15 = 0;
        int var17_int = 0;
        int var18 = 0;
        int var1_int = 0;
        int[] var2 = null;
        int var3 = 0;
        PackedCreatureMesh var4_ref_ma = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        double var10 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        int var19 = 0;
        int[] var20 = null;
        int[] var21 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        PackedCreatureMesh var17 = null;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        double var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = BachelorFridge.field_y;
        try {
          TileParticleBurst.field_g = new int[]{0, 0, param0, 65536, 0, 0, 0, -65536, 0, 0, 0, 65536};
          var1_int = CreatureRemovalConfirmationDialog.field_i.length;
          var21 = new int[var1_int];
          var20 = var21;
          var2 = var20;
          for (var3 = 0; var3 < var1_int; var3++) {
            var4_ref_ma = CreatureRemovalConfirmationDialog.field_i[var3];
            var4_ref_ma.computeBoundsIfNeeded(108);
            LobbyMenuButtonStyleState.updateStartupLogoMeshTransform(var3, 11259);
            var5 = var4_ref_ma.field_u + var4_ref_ma.field_A >> 1;
            var6 = var4_ref_ma.field_B + var4_ref_ma.field_G >> 1;
            var7 = var4_ref_ma.field_I + var4_ref_ma.field_q >> 1;
            var8 = TileParticleBurst.field_g[9] >> 2;
            var9 = TileParticleBurst.field_g[10] >> 2;
            var10_int = TileParticleBurst.field_g[11] >> 2;
            var11 = BattleResultsMenu.field_j[3] * var8 + (var9 * BattleResultsMenu.field_j[4] + BattleResultsMenu.field_j[5] * var10_int) >> 14;
            var12 = var10_int * BattleResultsMenu.field_j[8] + BattleResultsMenu.field_j[6] * var8 + BattleResultsMenu.field_j[7] * var9 >> 14;
            var13 = BattleResultsMenu.field_j[11] * var10_int + BattleResultsMenu.field_j[9] * var8 + BattleResultsMenu.field_j[10] * var9 >> 14;
            var2[var3] = var13 * var7 + var6 * var12 + var11 * var5 >> 16;
          }
          var3Lifetime1 = TileParticleBurst.field_g[9] >> 8;
          var4 = TileParticleBurst.field_g[10] >> 8;
          var5Lifetime1 = TileParticleBurst.field_g[11] >> 8;
          var6Lifetime1 = WhirlpoolDigest.field_d << 4;
          var7Lifetime1 = 0;
          var8Lifetime1 = RadialSelectorPainter.sampleFixedPointSine(var6Lifetime1, (byte) 59) >> 8;
          var9Lifetime1 = ManifestFileEntry.lookupFixedPointCosine(var6Lifetime1, (byte) -128) >> 8;
          if (-1 != CreatureProfileDialog.field_p &&
            PointerYAndBoardTileState.field_m != -1) {
            var9Lifetime1 = -128;
            var7Lifetime1 = CreatureProfileDialog.field_p - 320;
            var8Lifetime1 = -PointerYAndBoardTileState.field_m + 240;
          }
          var10 = 256.0 / Math.sqrt((double)(var9Lifetime1 * var9Lifetime1 + var8Lifetime1 * var8Lifetime1 + var7Lifetime1 * var7Lifetime1));
          var7Lifetime1 = (int)((double)var7Lifetime1 * var10);
          var9Lifetime1 = (int)((double)var9Lifetime1 * var10);
          var8Lifetime1 = (int)((double)var8Lifetime1 * var10);
          var12Lifetime1 = -var3Lifetime1 + var7Lifetime1;
          var13Lifetime1 = var8Lifetime1 - var4;
          var14 = var9Lifetime1 - var5Lifetime1;
          var10Lifetime1 = 256.0 / Math.sqrt((double)(var13Lifetime1 * var13Lifetime1 + (var12Lifetime1 * var12Lifetime1 + var14 * var14)));
          var14 = (int)((double)var14 * var10Lifetime1);
          var13Lifetime1 = (int)((double)var13Lifetime1 * var10Lifetime1);
          var12Lifetime1 = (int)((double)var12Lifetime1 * var10Lifetime1);
          for (var15 = 0; CreatureRemovalConfirmationDialog.field_i.length > var15; var15++) {
            var16 = 0;
            for (var17_int = 1; var17_int < CreatureRemovalConfirmationDialog.field_i.length; var17_int++) {
              if (var21[var17_int] > var21[var16]) {
                var16 = var17_int;
              }
            }
            var21[var16] = -2147483648;
            var17 = CreatureRemovalConfirmationDialog.field_i[var16];
            LobbyMenuButtonStyleState.updateStartupLogoMeshTransform(var16, 11259);
            for (var18 = 0; 3 > var18; var18++) {
              BattleResultsMenu.field_j[var18] = BattleResultsMenu.field_j[var18] + AlternateUsernameCredentials.field_l[var15][var18];
            }
            FrameAndConfirmButtonPainter.projectMeshForRasterization(true, TileParticleBurst.field_g, var17, false, (byte) -121, false, BattleResultsMenu.field_j);
            QuickChatCategoryArchive.drawLitCreatureMeshFaces(var7Lifetime1, var9Lifetime1, var13Lifetime1, var8Lifetime1, var17, (byte) -98, var14, var12Lifetime1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "tc.J(" + param0 + ')');
        }
    }

    final void resetStyle(int param0) {
        this.field_h = 0;
        this.field_e = -1;
        this.field_f = 0;
        if (param0 != 11) {
          this.field_g = (Sprite) null;
        }
        this.field_g = null;
        this.field_c = null;
        this.field_d = 0;
        this.field_a = 256;
    }

    final static boolean hasTutorialStatusMarker(int param0, java.applet.Applet param1) {
        try {
          int var5 = 0;
          String var2 = null;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          LobbyChatEntry var8 = null;
          boolean stackIn_20_0 = false;
          RuntimeException stackIn_23_0 = null;
          StringBuilder stackIn_23_1 = null;
          String stackIn_24_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          RuntimeException var2_ref2 = null;
          var7 = BachelorFridge.field_y;
          try {
            if (CreatureStatusCallout.field_p) {
              return true;
            }
            try {
              if (param0 != 24215) {
                var8 = (LobbyChatEntry) null;
                WidgetRenderStyle.getChatMessageColor(true, (LobbyChatEntry) null);
              }
              var2 = "tuhstatbut";
              var3 = (String) (JavaScriptBridge.callWithoutArguments(param1, "getcookies", (byte) 64));
              var4 = RemoveDefeatedCreatureEffect.splitOnCharacter(-1, ';', var3);
              for (var5 = 0; var4.length > var5; var5++) {
                var6 = var4[var5].indexOf('=');
                if (0 <= var6 &&
                  var4[var5].substring(0, var6).trim().equals(var2)) {
                  return true;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_20_0 = (null != param1.getParameter("tuhstatbut"));
            return stackIn_20_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_23_0 = var2_ref2;
            stackIn_23_1 = new StringBuilder().append("tc.G(").append(param0).append(',');
            if (param1 == null) {
              stackIn_24_2 = "null";
            } else {
              stackIn_24_2 = "{...}";
            }
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void drawStyledWidget(int param0, WidgetStyle param1, UiWidget param2, int param3, int param4) {
        BitmapFont stackIn_21_0 = null;
        String stackIn_21_1 = null;
        int stackIn_22_2 = 0;
        int stackIn_24_2;
        int stackIn_24_3;
        int stackIn_24_4;
        int stackIn_25_5 = 0;
        int stackIn_27_3;
        int stackIn_27_4;
        int stackIn_27_5;
        int stackIn_27_6;
        int stackIn_27_7;
        int stackIn_28_8;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        String var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        try {
          FridgeViewProgressState.drawNineSliceFrame(param2.width, param4 + param2.x, (byte) -5, param2.height, this.field_c, param2.y + param0);
          if (null != this.field_g) {
            var6_int = param4 + (param2.x + this.field_f);
            var7 = param0 - (-param2.y - this.field_d);
            if (param1.field_m == 1) {
              var6_int = var6_int + (-this.field_g.field_n + param2.width) / 2;
            }
            if (param1.field_m == 2) {
              var6_int = var6_int + (param2.width - this.field_g.field_n);
            }
            if (1 == param1.field_g) {
              var7 = var7 + (param2.height - this.field_g.field_o) / 2;
            }
            if (param1.field_g == 2) {
              var7 = var7 + (param2.height - this.field_g.field_o);
            }
            this.field_g.draw(var6_int, var7);
          }
          if (param3 >= -17) {
            this.field_a = 54;
          }
          var6 = param1.resolveDisplayText(param2, 1);
          if (var6 != null &&
            null != param1.field_l) {
            if (this.field_h < 0) {
              return;
            }
            stackIn_21_0 = param1.field_l;
            stackIn_21_1 = var6;
            if (this.field_f == -2147483648) {
              stackIn_22_2 = 0;
            } else {
              stackIn_22_2 = this.field_f;
            }
            stackIn_24_2 = stackIn_22_2 + param1.field_i + param2.x + param4;
            stackIn_24_3 = param1.field_j;
            stackIn_24_4 = param2.y + param0;
            if (this.field_d != -2147483648) {
              stackIn_25_5 = this.field_d;
            } else {
              stackIn_25_5 = 0;
            }
            stackIn_27_3 = stackIn_24_3 + (stackIn_24_4 + stackIn_25_5);
            stackIn_27_4 = -param1.field_s + param2.width - param1.field_i;
            stackIn_27_5 = param2.height + (-param1.field_j - param1.field_r);
            stackIn_27_6 = this.field_h;
            stackIn_27_7 = this.field_e;
            if (this.field_a == -2147483648) {
              stackIn_28_8 = 256;
            } else {
              stackIn_28_8 = this.field_a;
            }
            ((BitmapFont) (Object) stackIn_21_0).drawParagraphAlpha(stackIn_21_1, stackIn_24_2, stackIn_27_3, stackIn_27_4, stackIn_27_5, stackIn_27_6, stackIn_27_7, stackIn_28_8, param1.field_m, param1.field_g, param1.field_c);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_32_0 = var6_ref;
          stackIn_32_1 = new StringBuilder().append("tc.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',');
          if (param2 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final WidgetRenderStyle setResetBeforeApplying(boolean param0, int param1) {
        this.field_b = param0 ? true : false;
        if (param1 != -2147483648) {
          this.field_c = (Sprite[]) null;
        }
        return this;
    }

    final WidgetRenderStyle setHorizontalOffset(byte param0, int param1) {
        if (param0 != -88) {
          this.field_f = 97;
        }
        this.field_f = param1;
        return this;
    }

    final void applyStyleTo(WidgetStyle param0, int param1, UiWidget param2, byte param3, WidgetRenderStyle param4, int param5) {
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        try {
          if (this.field_b) {
            param4.drawStyledWidget(param5, param0, param2, -118, param1);
            param4.resetStyle(11);
          }
          if (this.field_a != -2147483648) {
            param4.field_a = this.field_a;
          }
          if (-1 <= this.field_e) {
            param4.field_e = this.field_e;
          }
          if (this.field_c != null) {
            param4.field_c = this.field_c;
          }
          if (this.field_h >= -1) {
            param4.field_h = this.field_h;
          }
          if (null != this.field_g) {
            param4.field_g = this.field_g;
          }
          if (-2147483648 != this.field_f) {
            param4.field_f = this.field_f;
          }
          if (this.field_d != -2147483648) {
            param4.field_d = this.field_d;
          }
          var7_int = -38 % ((param3 + 21) / 35);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_26_0 = var7;
          stackIn_26_1 = new StringBuilder().append("tc.M(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param5).append(')').toString());
        }
    }

    final WidgetRenderStyle setTextColor(int param0, int param1) {
        if (param1 != -25251) {
          this.field_g = (Sprite) null;
        }
        this.field_h = param0;
        return this;
    }

    final WidgetRenderStyle setTextShadowColor(int param0, int param1) {
        this.field_e = param1;
        if (param0 <= 113) {
          return (WidgetRenderStyle) null;
        }
        return this;
    }

    final static int getChatMessageColor(boolean param0, LobbyChatEntry param1) {
        int var2_int = 0;
        int var3 = 0;
        int stackIn_16_0 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var2_intLifetime1;
        var3 = BachelorFridge.field_y;
        try {
          var2_int = SlowAllAnimation.field_w;
          if (param1.field_p != 2) {
            if (param1.field_p != 4) {
              if (LabeledWidgetContainer.field_F == param1.field_a) {
                var2_intLifetime1 = HazmatEvent.field_u[param1.field_p];
              } else {
                var2_intLifetime1 = DetonateTimedTileChange.field_q[param1.field_p];
              }
            } else {
              var2_intLifetime1 = DetonateTimedTileChange.field_q[param1.field_p];
            }
          } else {
            if (!param1.field_i) {
              if (param1.field_m == 0 &&
                param1.field_j == 0) {
                var2_intLifetime1 = HazmatEvent.field_u[param1.field_p];
              } else {
                var2_intLifetime1 = DetonateTimedTileChange.field_q[param1.field_p];
              }
            } else {
              var2_intLifetime1 = SlowAllAnimation.field_w;
            }
          }
          if (param0) {
            WidgetRenderStyle.sendPendingClientRecords(104, 4);
          }
          stackIn_16_0 = var2_intLifetime1;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_19_0 = var2;
          stackIn_19_1 = new StringBuilder().append("tc.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    WidgetRenderStyle() {
        this.field_d = -2147483648;
        this.field_c = null;
        this.field_b = false;
        this.field_g = null;
        this.field_a = -2147483648;
        this.field_f = -2147483648;
        this.field_h = -2;
        this.field_e = -2;
    }

    final static void sendPendingClientRecords(int param0, int param1) {
        int var3 = 0;
        QuickChatLobbyMessages var4 = null;
        LeaderboardRequestAndNoticeState var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = BachelorFridge.field_y;
        try {
          var4 = (QuickChatLobbyMessages) (WidgetStyle.field_t.beginForward((byte) 90));
          while (var4 != null) {
            JaggrabDownloader.writeAchievementSubmissionPacket(var4, 5, param0);
            var4 = (QuickChatLobbyMessages) (WidgetStyle.field_t.nextForward(0));
          }
          if (param1 != -16482) {
            return;
          }
          var5 = (LeaderboardRequestAndNoticeState) (ModalDialogHost.field_C.beginForward((byte) 90));
          while (var5 != null) {
            FoodBasketIconWidget.writeProgressQueryPacket(93, var5, param0);
            var5 = (LeaderboardRequestAndNoticeState) (ModalDialogHost.field_C.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "tc.E(" + param0 + ',' + param1 + ')');
        }
    }

    static {
    }
}
