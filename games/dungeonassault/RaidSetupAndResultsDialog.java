/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaidSetupAndResultsDialog extends DungeonModalDialog {
    private int field_r;
    private int field_A;
    private int field_t;
    private SpriteAnimationPlayer field_o;
    private DungeonRaidScreen field_p;
    static boolean field_B;
    private int field_z;
    private RgbSprite field_v;
    private MultiStateSpriteButton field_s;
    private AnimatedTooltipDisplay field_w;
    private RgbSprite field_q;
    private SpriteAnimation field_y;
    static boolean field_u;
    private int field_x;
    private int field_C;
    static String field_m;
    private int field_D;
    private HorizontalScrollbar field_n;

    final void drawDialog(int param0) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = DungeonAssault.field_K;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        int var4Lifetime6;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var6Lifetime4;
        int var4Lifetime7;
        int var4Lifetime8;
        int var4Lifetime9;
        int var4Lifetime10;
        int var5Lifetime5;
        int var5Lifetime6;
        int var6Lifetime5;
        int var6Lifetime6;
        int var4Lifetime1Lifetime1;
        int var4Lifetime1Lifetime2;
        int var4Lifetime2Lifetime1;
        int var4Lifetime2Lifetime2;
        int var4Lifetime3Lifetime1;
        super.drawDialog(-125);
        int var2 = (this.field_a - 200 >> 1) + this.field_k;
        int var3 = this.field_j + 80;
        SoftwareRasterizer.fillRectangle(var2 - 5, -5 + var3, 210, 210, 0);
        ClientSecureRandomState.drawBeveledPanelBorder(4, 202, (byte) 108, var2 - 1, 202, DialogMessagePane.field_S, -1 + var3);
        this.field_o.drawAnimation(200, var3, (byte) 102, var2, 200);
        if (this.field_w == null) {
          this.drawRaidTreasureAndRiskSummary(this.field_k, -80 + (this.field_j + this.field_i), this.field_a, (byte) 4, 80);
          if (this.field_t == 5) {
            if (null == this.field_v) {
            } else {
              var4 = (-this.field_v.field_y + 200 >> 1) + var2;
              var5 = 192 + (-this.field_v.field_v + var3);
              if (100 <= this.field_z) {
                this.field_q.drawAdditive(var4, var5, 256);
                this.field_v.draw(var4, var5);
              } else {
                var6 = (this.field_z << 8) / 100;
                this.field_q.drawAdditive(var4, var5, var6);
                this.field_v.drawWithOpacity(var4, var5, var6);
              }
            }
            var4 = -49 % ((param0 - 41) / 63);
            return;
          }
          if (0 == this.field_t) {
            if (null == this.field_v) {
            } else {
              var4Lifetime7 = (-this.field_v.field_y + 200 >> 1) + var2;
              var5Lifetime5 = 192 + (-this.field_v.field_v + var3);
              if (100 <= this.field_z) {
                this.field_q.drawAdditive(var4Lifetime7, var5Lifetime5, 256);
                this.field_v.draw(var4Lifetime7, var5Lifetime5);
              } else {
                var6Lifetime5 = (this.field_z << 8) / 100;
                this.field_q.drawAdditive(var4Lifetime7, var5Lifetime5, var6Lifetime5);
                this.field_v.drawWithOpacity(var4Lifetime7, var5Lifetime5, var6Lifetime5);
              }
            }
            var4Lifetime7 = -49 % ((param0 - 41) / 63);
            return;
          }
          if (4 != this.field_t) {
            this.drawGoldIngotStack((byte) -111, this.field_k - 18, -60 + this.field_i + this.field_j, this.field_A, false);
            this.drawGoldIngotStack((byte) -109, this.field_a + this.field_k - 66, -60 + this.field_i + this.field_j, this.field_A - 8, true);
          }
          if (null == this.field_v) {
            var4Lifetime8 = -49 % ((param0 - 41) / 63);
            return;
          }
          var4Lifetime9 = (-this.field_v.field_y + 200 >> 1) + var2;
          var5Lifetime6 = 192 + (-this.field_v.field_v + var3);
          if (100 > this.field_z) {
            var6Lifetime6 = (this.field_z << 8) / 100;
            this.field_q.drawAdditive(var4Lifetime9, var5Lifetime6, var6Lifetime6);
            this.field_v.drawWithOpacity(var4Lifetime9, var5Lifetime6, var6Lifetime6);
            var4Lifetime9 = -49 % ((param0 - 41) / 63);
            return;
          }
          this.field_q.drawAdditive(var4Lifetime9, var5Lifetime6, 256);
          this.field_v.draw(var4Lifetime9, var5Lifetime6);
          var4Lifetime10 = -49 % ((param0 - 41) / 63);
          return;
        }
        this.field_w.drawTooltipTransition((byte) -108);
        if (this.field_t == 5) {
          if (null == this.field_v) {
            var4Lifetime1 = -49 % ((param0 - 41) / 63);
            return;
          }
          var4Lifetime1Lifetime1 = (-this.field_v.field_y + 200 >> 1) + var2;
          var5Lifetime1 = 192 + (-this.field_v.field_v + var3);
          if (100 > this.field_z) {
            var6Lifetime1 = (this.field_z << 8) / 100;
            this.field_q.drawAdditive(var4Lifetime1Lifetime1, var5Lifetime1, var6Lifetime1);
            this.field_v.drawWithOpacity(var4Lifetime1Lifetime1, var5Lifetime1, var6Lifetime1);
            var4Lifetime1Lifetime1 = -49 % ((param0 - 41) / 63);
            return;
          }
          this.field_q.drawAdditive(var4Lifetime1Lifetime1, var5Lifetime1, 256);
          this.field_v.draw(var4Lifetime1Lifetime1, var5Lifetime1);
          var4Lifetime1Lifetime2 = -49 % ((param0 - 41) / 63);
          return;
        }
        if (0 == this.field_t) {
          if (null == this.field_v) {
            var4Lifetime2 = -49 % ((param0 - 41) / 63);
            return;
          }
          var4Lifetime2Lifetime1 = (-this.field_v.field_y + 200 >> 1) + var2;
          var5Lifetime2 = 192 + (-this.field_v.field_v + var3);
          if (100 > this.field_z) {
            var6Lifetime2 = (this.field_z << 8) / 100;
            this.field_q.drawAdditive(var4Lifetime2Lifetime1, var5Lifetime2, var6Lifetime2);
            this.field_v.drawWithOpacity(var4Lifetime2Lifetime1, var5Lifetime2, var6Lifetime2);
            var4Lifetime2Lifetime1 = -49 % ((param0 - 41) / 63);
            return;
          }
          this.field_q.drawAdditive(var4Lifetime2Lifetime1, var5Lifetime2, 256);
          this.field_v.draw(var4Lifetime2Lifetime1, var5Lifetime2);
          var4Lifetime2Lifetime2 = -49 % ((param0 - 41) / 63);
          return;
        }
        if (4 == this.field_t) {
          if (null == this.field_v) {
          } else {
            var4Lifetime3 = (-this.field_v.field_y + 200 >> 1) + var2;
            var5Lifetime3 = 192 + (-this.field_v.field_v + var3);
            if (100 <= this.field_z) {
              this.field_q.drawAdditive(var4Lifetime3, var5Lifetime3, 256);
              this.field_v.draw(var4Lifetime3, var5Lifetime3);
            } else {
              var6Lifetime3 = (this.field_z << 8) / 100;
              this.field_q.drawAdditive(var4Lifetime3, var5Lifetime3, var6Lifetime3);
              this.field_v.drawWithOpacity(var4Lifetime3, var5Lifetime3, var6Lifetime3);
            }
          }
          var4Lifetime3Lifetime1 = -49 % ((param0 - 41) / 63);
          return;
        }
        this.drawGoldIngotStack((byte) -111, this.field_k - 18, -60 + this.field_i + this.field_j, this.field_A, false);
        this.drawGoldIngotStack((byte) -109, this.field_a + this.field_k - 66, -60 + this.field_i + this.field_j, this.field_A - 8, true);
        if (null == this.field_v) {
          var4Lifetime4 = -49 % ((param0 - 41) / 63);
          return;
        }
        var4Lifetime5 = (-this.field_v.field_y + 200 >> 1) + var2;
        var5Lifetime4 = 192 + (-this.field_v.field_v + var3);
        if (100 > this.field_z) {
          var6Lifetime4 = (this.field_z << 8) / 100;
          this.field_q.drawAdditive(var4Lifetime5, var5Lifetime4, var6Lifetime4);
          this.field_v.drawWithOpacity(var4Lifetime5, var5Lifetime4, var6Lifetime4);
          var4Lifetime5 = -49 % ((param0 - 41) / 63);
          return;
        }
        this.field_q.drawAdditive(var4Lifetime5, var5Lifetime4, 256);
        this.field_v.draw(var4Lifetime5, var5Lifetime4);
        var4Lifetime6 = -49 % ((param0 - 41) / 63);
    }

    private final int getAnimatedStolenGold(int param0) {
        int var2 = this.getTreasureAnimationDuration(-2);
        if (var2 == 0) {
          return 0;
        }
        if (param0 <= -41) {
          return (int)((long)this.field_A * (long)this.field_D * (long)(var2 * 2 - this.field_A) / (long)(var2 * var2));
        }
        this.field_x = -95;
        return (int)((long)this.field_A * (long)this.field_D * (long)(var2 * 2 - this.field_A) / (long)(var2 * var2));
    }

    private final void drawGoldIngotStack(byte param0, int param1, int param2, int param3, boolean param4) {
        if (param0 < -32) {
          if (param4) {
            if (param3 <= 0) {
              return;
            }
            this.drawAnimatedTreasureSprite(DualLinkHashTable.field_a, param2 - 24, (byte) 9, param1 + 2, param3);
            param3 -= 16;
            if (0 >= param3) {
              return;
            }
            this.drawAnimatedTreasureSprite(DualLinkHashTable.field_a, param2 - 24 + 15, (byte) 9, param1 + 22, param3);
            param3 -= 16;
            param2 -= 24;
          }
          while (param3 > 0) {
            this.drawAnimatedTreasureSprite(OverlayActionState.field_e, param2, (byte) 9, param1, param3);
            param3 -= 16;
            if (param3 <= 0) {
              return;
            }
            this.drawAnimatedTreasureSprite(OverlayActionState.field_e, param2 - 15, (byte) 9, param1 + 20, param3);
            param3 -= 16;
            if (param3 <= 0) {
              return;
            }
            this.drawAnimatedTreasureSprite(DualLinkHashTable.field_a, param2 - 24, (byte) 9, param1 + 2, param3);
            param3 -= 16;
            if (param3 <= 0) {
              return;
            }
            this.drawAnimatedTreasureSprite(DualLinkHashTable.field_a, -24 + (param2 + 15), (byte) 9, 22 + param1, param3);
            param2 -= 24;
            param3 -= 16;
          }
          return;
        }
        this.field_A = 117;
        if (param4) {
          if (param3 <= 0) {
            return;
          }
          this.drawAnimatedTreasureSprite(DualLinkHashTable.field_a, param2 - 24, (byte) 9, param1 + 2, param3);
          param3 -= 16;
          if (0 >= param3) {
            return;
          }
          this.drawAnimatedTreasureSprite(DualLinkHashTable.field_a, param2 - 24 + 15, (byte) 9, param1 + 22, param3);
          param3 -= 16;
          param2 -= 24;
        }
        while (param3 > 0) {
          this.drawAnimatedTreasureSprite(OverlayActionState.field_e, param2, (byte) 9, param1, param3);
          param3 -= 16;
          if (param3 <= 0) {
            return;
          }
          this.drawAnimatedTreasureSprite(OverlayActionState.field_e, param2 - 15, (byte) 9, param1 + 20, param3);
          param3 -= 16;
          if (param3 <= 0) {
            return;
          }
          this.drawAnimatedTreasureSprite(DualLinkHashTable.field_a, param2 - 24, (byte) 9, param1 + 2, param3);
          param3 -= 16;
          if (param3 <= 0) {
            return;
          }
          this.drawAnimatedTreasureSprite(DualLinkHashTable.field_a, -24 + (param2 + 15), (byte) 9, 22 + param1, param3);
          param2 -= 24;
          param3 -= 16;
        }
    }

    private final void drawAnimatedTreasureSprite(IndexedSprite param0, int param1, byte param2, int param3, int param4) {
        int var7 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = DungeonAssault.field_K;
        try {
          if (this.field_t != 1 &&
            param4 < 20) {
            return;
          }
          if (param2 != 9) {
            this.field_s = (MultiStateSpriteButton) null;
          }
          if (param4 < 16) {
            param0.drawAlpha(param3, (param4 << 2) + param1 - 64, param4 << 4);
          } else {
            if (param4 >= 18) {
              if (param4 < 20) {
                param0.draw(param3, param4 + (-20 + param1));
              } else {
                param0.draw(param3, param1);
              }
            } else {
              param0.draw(param3, -param4 + 16 + param1);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("ro.R(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void showRaidDefeat(int param0) {
        this.field_t = 4;
        this.field_D = 0;
        if (null != this.field_n) {
          this.field_n.detachWidget((byte) 30);
        }
        this.field_n = null;
        this.field_s.detachWidget((byte) 30);
        this.field_s = ValidationStatusWidget.createLabeledMenuButton(this.field_k + (-ClientSocialListSupport.field_i.field_y + this.field_a >> 1), -ClientSocialListSupport.field_i.field_v + this.field_i + this.field_j, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -124, TexturedTitleSprite.field_g);
        this.field_f.addFirst(this.field_s, false);
        this.field_y.clearAnimationFrameCaches((byte) -19);
        System.gc();
        this.field_o.startAnimation(ConfirmedEmailAvailabilityValidator.field_n, SocialContactNode.field_Lb, -10872);
        this.field_A = 0;
        if (param0 == 2) {
          this.showRaidResultMessage(true, 16711680, HighscoreLookupRequest.field_n);
          return;
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -79) {
          RaidRankingsRequest var2 = (RaidRankingsRequest) null;
          RaidSetupAndResultsDialog.writeRaidRankingsLookupPacket((RaidRankingsRequest) null, 81, -61);
          field_m = null;
          return;
        }
        field_m = null;
    }

    final void startTreasureAnimationWithoutCasualties(byte param0, int param1) {
        this.field_C = 0;
        this.field_x = -1;
        this.field_t = 1;
        this.field_D = param1;
        if (param0 == 101) {
          if (this.field_n != null) {
            this.field_n.detachWidget((byte) 30);
          }
          this.field_n = null;
          return;
        }
        this.field_w = (AnimatedTooltipDisplay) null;
        if (this.field_n != null) {
          this.field_n.detachWidget((byte) 30);
        }
        this.field_n = null;
    }

    final void startTreasureAnimationWithCasualties(int param0, int param1, byte param2) {
        int var4 = 37 % ((65 - param2) / 45);
        this.field_D = param1;
        this.field_t = 1;
        this.field_C = param0;
        int var5 = this.getTreasureAnimationDuration(-2);
        this.field_x = var5 != 0 ? DraggableWidgetContainer.nextDungeonRandomInt(0, this.getTreasureAnimationDuration(-2)) : 0;
        if (null == this.field_n) {
          this.field_n = null;
          return;
        }
        this.field_n.detachWidget((byte) 30);
        this.field_n = null;
    }

    final void buildDialogBackground(byte param0) {
        int var3_int = 0;
        int var9 = DungeonAssault.field_K;
        int[] var10 = new int[64];
        int[] var2 = var10;
        for (var3_int = 0; var3_int < 64; var3_int++) {
          var10[var3_int] = ClientSoundAndTextSupport.bitwiseOr(-2147483648, 1579032 + var3_int * 65793);
        }
        RgbSprite var3 = ProceduralTextureGenerator.buildNoiseTexture(this.field_a - 32, this.field_i - 28, var10, 16, 8, 0.125);
        int[] var4 = ProceduralTextureGenerator.buildNoiseNormalMap(this.field_a - 32, -28 + this.field_i, 0.125);
        RgbSprite var5 = new RgbSprite(0, 0);
        var5.field_B = var4;
        var5.field_v = this.field_i - 28;
        var5.field_y = this.field_a - 32;
        NormalMappedSprite var6 = new NormalMappedSprite(var3, var5);
        RgbSprite var7 = new RgbSprite(this.field_a, this.field_i);
        RgbSprite var8 = new RgbSprite(this.field_a, this.field_i);
        this.field_l = new NormalMappedSprite(var7, var8);
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_l);
        if (param0 == 37) {
          var6.drawOpaque(16, 16);
          DungeonAssaultScreen.drawInsetPanelShadow(23, 13, this.field_a - 46, -34 + this.field_i, 256, 32, 8, 128);
          DecodedSpriteMetrics.drawVerticalFrameTrim(-26 + this.field_i, 16, 14, 1, 2, 1);
          DecodedSpriteMetrics.drawVerticalFrameTrim(this.field_i - 26, this.field_a - 24, 14, 1, param0 ^ 39, 1);
          RaidTargetSelectionState.drawTiledHorizontalFrame(-16 + this.field_a, 2, -14561, 2, 8, 0);
          RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, -14561, 2, 0, 6);
          RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, param0 - 14598, 2, 0, 54);
          RaidTargetSelectionState.drawTiledHorizontalFrame(-16 + this.field_a, 2, -14561, 2, 8, this.field_i - 16);
          RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, -14561, 2, 0, -22 + this.field_i);
          DecodedSpriteMetrics.drawVerticalFrameTrim(40, 70, 14, 1, 2, 1);
          DecodedSpriteMetrics.drawVerticalFrameTrim(40, this.field_a - 78, 14, 1, 2, 1);
          ReflectionCheckRequest.field_m.draw(8, 21);
          ReflectionCheckRequest.field_m.drawFlippedHorizontal(-63 + this.field_a, 21);
          QuickChatParameterType.field_e.drawFlippedVertical(23, -38 + this.field_i);
          QuickChatParameterType.field_e.drawFlippedBothAxes(-39 + this.field_a, this.field_i - 38);
          SingleChildWidgetContainer.drawCenteredTexturedTitle(AchievementSubmission.field_p, RegistrationAgreementPane.field_M, this.field_a >> 1, 1917623617, (36 + IntrusiveNode.field_c.field_H >> 1) + 14, IntrusiveNode.field_c);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          return;
        }
        this.drawRaidTreasureAndRiskSummary(-55, 119, -92, (byte) -82, -62);
        var6.drawOpaque(16, 16);
        DungeonAssaultScreen.drawInsetPanelShadow(23, 13, this.field_a - 46, -34 + this.field_i, 256, 32, 8, 128);
        DecodedSpriteMetrics.drawVerticalFrameTrim(-26 + this.field_i, 16, 14, 1, 2, 1);
        DecodedSpriteMetrics.drawVerticalFrameTrim(this.field_i - 26, this.field_a - 24, 14, 1, param0 ^ 39, 1);
        RaidTargetSelectionState.drawTiledHorizontalFrame(-16 + this.field_a, 2, -14561, 2, 8, 0);
        RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, -14561, 2, 0, 6);
        RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, param0 - 14598, 2, 0, 54);
        RaidTargetSelectionState.drawTiledHorizontalFrame(-16 + this.field_a, 2, -14561, 2, 8, this.field_i - 16);
        RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, -14561, 2, 0, -22 + this.field_i);
        DecodedSpriteMetrics.drawVerticalFrameTrim(40, 70, 14, 1, 2, 1);
        DecodedSpriteMetrics.drawVerticalFrameTrim(40, this.field_a - 78, 14, 1, 2, 1);
        ReflectionCheckRequest.field_m.draw(8, 21);
        ReflectionCheckRequest.field_m.drawFlippedHorizontal(-63 + this.field_a, 21);
        QuickChatParameterType.field_e.drawFlippedVertical(23, -38 + this.field_i);
        QuickChatParameterType.field_e.drawFlippedBothAxes(-39 + this.field_a, this.field_i - 38);
        SingleChildWidgetContainer.drawCenteredTexturedTitle(AchievementSubmission.field_p, RegistrationAgreementPane.field_M, this.field_a >> 1, 1917623617, (36 + IntrusiveNode.field_c.field_H >> 1) + 14, IntrusiveNode.field_c);
        NormalMappedRenderTargetStack.restoreRenderTarget();
    }

    final void disposeDialogWidgets(int param0) {
        SpriteAnimation var4 = null;
        int var5 = DungeonAssault.field_K;
        super.disposeDialogWidgets(-125);
        SpriteAnimation[] var6 = AccountRegistrationPanel.field_M;
        SpriteAnimation[] var2 = var6;
        int var3 = 0;
        if (param0 >= -115) {
          return;
        }
        while (var6.length > var3) {
          var4 = var6[var3];
          var4.clearAnimationFrameCaches((byte) -19);
          var3++;
        }
        SocialContactNode.field_Lb.clearAnimationFrameCaches((byte) -19);
        FindDragonDialog.field_v.clearAnimationFrameCaches((byte) -19);
        ImageProducerRasterBuffer.field_j.clearAnimationFrameCaches((byte) -19);
    }

    RaidSetupAndResultsDialog(DungeonRaidScreen param0) {
        super(300, 420);
        int var2_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        this.field_t = 0;
        try {
          this.field_p = param0;
          this.field_r = 16777215;
          this.field_D = 0;
          var2_int = this.field_p.field_Y.field_o;
          this.field_n = new HorizontalScrollbar(40 + this.field_k, this.field_i + this.field_j - 118, 0, this.field_a - 80, var2_int, this.field_D);
          RaidMusicPlayback.transitionMusicWithVolume(64, DungeonViewSettings.field_Ib, true, true);
          this.field_y = AccountRegistrationPanel.field_M[0];
          this.field_o = new SpriteAnimationPlayer(this.field_y);
          if (this.field_p.field_Y.field_l <= 0) {
            this.field_s = ValidationStatusWidget.createLabeledMenuButton((this.field_a - ClientSocialListSupport.field_i.field_y >> 1) + this.field_k, -ClientSocialListSupport.field_i.field_v + this.field_j + this.field_i, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -75, QueuedAchievementQuery.field_n);
            this.field_f.addFirst(this.field_s, false);
            this.field_f.addFirst(this.field_n, false);
            this.field_t = 0;
          } else {
            this.field_s = ValidationStatusWidget.createLabeledMenuButton(this.field_k + (-ClientSocialListSupport.field_i.field_y + this.field_a >> 1), this.field_j + this.field_i - ClientSocialListSupport.field_i.field_v, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -47, RaiderSelectionWidget.field_X);
            this.field_f.addFirst(this.field_s, false);
            this.field_t = 5;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ro.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final int getTreasureAnimationDuration(int param0) {
        if (param0 != -2) {
          return -82;
        }
        return (int)(Math.log((double)(this.field_D + 1)) * 250.0 / Math.log(10.0));
    }

    private final void showRaidResultCloseButton(byte param0) {
        this.field_s.detachWidget((byte) 30);
        this.field_s = ValidationStatusWidget.createLabeledMenuButton((this.field_a - ClientSocialListSupport.field_i.field_y >> 1) + this.field_k, -ClientSocialListSupport.field_i.field_v + (this.field_i + this.field_j), IntrusiveNode.field_c, ClientSocialListSupport.field_i, -64, TexturedTitleSprite.field_g);
        if (param0 > -86) {
          this.buildDialogBackground((byte) -86);
          this.field_f.addFirst(this.field_s, false);
          SocialContactNode.field_Lb.clearAnimationFrameCaches((byte) -19);
          this.field_t = 3;
          this.field_s.field_w = true;
          return;
        }
        this.field_f.addFirst(this.field_s, false);
        SocialContactNode.field_Lb.clearAnimationFrameCaches((byte) -19);
        this.field_t = 3;
        this.field_s.field_w = true;
    }

    private final void showRaidResultMessage(boolean param0, int param1, String param2) {
        RgbSprite var5 = null;
        try {
          if (this.field_w == null) {
            this.field_w = new AnimatedTooltipDisplay(60 + this.field_k, (ChatMessage.field_b.field_H >> 1) - 120 + (this.field_i + this.field_j), this.field_a - 120, 80);
            this.field_w.field_k = 0;
            var5 = new RgbSprite(this.field_a - 120, 80);
            NormalMappedRenderTargetStack.pushColorRenderTarget(var5);
            this.drawRaidTreasureAndRiskSummary(-60, -(ChatMessage.field_b.field_H >> 1) + 40, this.field_a, (byte) 4, 120);
            NormalMappedRenderTargetStack.restoreRenderTarget();
            this.field_w.displayCenteredTooltipSprite(1929, true, var5);
          }
          this.field_w.displayFormattedTooltipText(param0, (String) null, (byte) 91, param2, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ro.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final void setRaidResultBanner(String param0, int param1, int param2) {
        int var4_int = IntrusiveNode.field_c.stringWidth(param0);
        int var5 = IntrusiveNode.field_c.field_E + IntrusiveNode.field_c.field_H;
        if (param2 > -75) {
          return;
        }
        try {
          this.field_v = new RgbSprite(var4_int, var5);
          NormalMappedRenderTargetStack.pushColorRenderTarget(this.field_v);
          IntrusiveNode.field_c.drawString(param0, 0, IntrusiveNode.field_c.field_H, param1, -1);
          this.field_q = CheckboxWidget.createColoredSpriteOutline(16, this.field_v, param1, (byte) 86);
          this.field_v.addOutline(65793);
          NormalMappedRenderTargetStack.restoreRenderTarget();
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ro.P(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void advanceDialogAnimation(byte param0) {
        int var2;
        int var3;
        int var4;
        String var5;
        int var7;
        int var8;
        Object var9;
        String var10;
        String var11;
        String var12;
        String var13;
        Object var14;
        String var15;
        String var16;
        String var17;
        int var2Lifetime1;
        int var3Lifetime1;
        int var7Lifetime1;
        var8 = DungeonAssault.field_K;
        super.advanceDialogAnimation((byte) -97);
        this.field_o.advanceAnimation((byte) 109, 20);
        if (null == this.field_w) {
          var2 = 93 % ((-34 - param0) / 57);
          if (this.field_v != null) {
            this.field_z = this.field_z + 1;
          }
          if (this.field_t != 5) {
            if (this.field_t == 0) {
              this.field_D = this.field_n.field_F;
              this.refreshRaidRiskFeedback((byte) -97);
              return;
            }
            if (this.field_t == 1) {
              this.field_A = this.field_A + 1;
              if (18 <= this.field_A) {
                if (0 != (7 & -18 + this.field_A)) {
                  if (this.field_x != -1 &&
                    this.field_A >= this.field_x) {
                    this.field_y.clearAnimationFrameCaches((byte) -19);
                    System.gc();
                    this.field_o.startAnimation(ConfirmedEmailAvailabilityValidator.field_n, SocialContactNode.field_Lb, -10872);
                    this.field_t = 2;
                    this.field_s.field_w = true;
                    return;
                  }
                  if (this.field_A >= this.getTreasureAnimationDuration(-2)) {
                    System.gc();
                    this.field_p.announceStolenTreasure((byte) -121);
                    this.showRaidResultMessage(true, 16744448, StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(this.getAnimatedStolenGold(-90))}, ProgressDialog.field_qb, 30496));
                    this.setRaidResultBanner(DungeonRoomType.field_h, 16744448, -84);
                    this.showRaidResultCloseButton((byte) -94);
                  }
                  return;
                }
                ArchiveSourceManager.playRandomSoundEffect(0, MarkerSliderWidget.field_O);
              }
              if (this.field_x != -1 &&
                this.field_A >= this.field_x) {
                this.field_y.clearAnimationFrameCaches((byte) -19);
                System.gc();
                this.field_o.startAnimation(ConfirmedEmailAvailabilityValidator.field_n, SocialContactNode.field_Lb, -10872);
                this.field_t = 2;
                this.field_s.field_w = true;
                return;
              }
              if (this.field_A < this.getTreasureAnimationDuration(-2)) {
                return;
              }
              System.gc();
              this.field_p.announceStolenTreasure((byte) -121);
              this.showRaidResultMessage(true, 16744448, StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(this.getAnimatedStolenGold(-90))}, ProgressDialog.field_qb, 30496));
              this.setRaidResultBanner(DungeonRoomType.field_h, 16744448, -84);
              this.showRaidResultCloseButton((byte) -94);
              return;
            }
            if (2 == this.field_t) {
              if (ConfirmedEmailAvailabilityValidator.field_n == this.field_o.field_k) {
                regionExit1: {
                  this.field_o.startAnimation(ConfirmedEmailAvailabilityValidator.field_n, FindDragonDialog.field_v, -10872);
                  var3 = this.field_p.applyHoardRaidCasualties(1, this.field_C);
                  var4 = NetworkGameClient.countSetBits(var3, 8);
                  if (var3 != 0) {
                    if (var4 <= 1) {
                      var9 = null;
                      var7 = 0;
                      while (true) {
                        if (var7 >= 4) {
                          var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{((String) (var9)).toUpperCase()}, ClientSecureRandomState.field_a, 30496);
                          break regionExit1;
                        }
                        if ((1 << var7 & var3) == 0) {
                          var7++;
                          continue;
                        }
                        break;
                      }
                      var10 = this.field_p.field_Y.field_A[var7].field_n.field_F;
                      var11 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var10.toUpperCase()}, ClientSecureRandomState.field_a, 30496);
                      var5 = var11;
                      this.showRaidResultMessage(true, 16711680, LogoMeshMaterial.field_e + "<br><br>" + var11);
                      this.setRaidResultBanner(MusicPatchNode.field_n, 8421504, -103);
                      this.showRaidResultCloseButton((byte) -88);
                      return;
                    }
                    var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var4)}, FieldValidationState.field_c, 30496);
                    var10 = var5;
                    var10 = var5;
                  } else {
                    var5 = TextLayout.field_f;
                  }
                }
                this.showRaidResultMessage(true, 16711680, LogoMeshMaterial.field_e + "<br><br>" + var5);
                this.setRaidResultBanner(MusicPatchNode.field_n, 8421504, -103);
                this.showRaidResultCloseButton((byte) -88);
                return;
              }
            } else {
              if (this.field_t == 4 &&
                this.field_o.field_k == ConfirmedEmailAvailabilityValidator.field_n) {
                this.field_o.startAnimation(ConfirmedEmailAvailabilityValidator.field_n, FindDragonDialog.field_v, -10872);
                this.showRaidResultCloseButton((byte) -108);
              }
            }
          }
          return;
        }
        this.field_w.advanceTooltipAnimation(false);
        var2Lifetime1 = 93 % ((-34 - param0) / 57);
        if (this.field_v != null) {
          this.field_z = this.field_z + 1;
        }
        if (this.field_t != 5) {
          if (this.field_t == 0) {
            this.field_D = this.field_n.field_F;
            this.refreshRaidRiskFeedback((byte) -97);
            return;
          }
          if (this.field_t == 1) {
            this.field_A = this.field_A + 1;
            if (18 <= this.field_A &&
              0 == (7 & -18 + this.field_A)) {
              ArchiveSourceManager.playRandomSoundEffect(0, MarkerSliderWidget.field_O);
            }
            if (this.field_x != -1 &&
              this.field_A >= this.field_x) {
              this.field_y.clearAnimationFrameCaches((byte) -19);
              System.gc();
              this.field_o.startAnimation(ConfirmedEmailAvailabilityValidator.field_n, SocialContactNode.field_Lb, -10872);
              this.field_t = 2;
              this.field_s.field_w = true;
              return;
            }
            if (this.field_A < this.getTreasureAnimationDuration(-2)) {
              return;
            }
            System.gc();
            this.field_p.announceStolenTreasure((byte) -121);
            this.showRaidResultMessage(true, 16744448, StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(this.getAnimatedStolenGold(-90))}, ProgressDialog.field_qb, 30496));
            this.setRaidResultBanner(DungeonRoomType.field_h, 16744448, -84);
            this.showRaidResultCloseButton((byte) -94);
            return;
          }
          if (2 == this.field_t) {
            if (ConfirmedEmailAvailabilityValidator.field_n != this.field_o.field_k) {
              return;
            }
            this.field_o.startAnimation(ConfirmedEmailAvailabilityValidator.field_n, FindDragonDialog.field_v, -10872);
            var3Lifetime1 = this.field_p.applyHoardRaidCasualties(1, this.field_C);
            var4 = NetworkGameClient.countSetBits(var3Lifetime1, 8);
            if (var3Lifetime1 == 0) {
              var12 = TextLayout.field_f;
              var16 = var12;
              var16 = var12;
              this.showRaidResultMessage(true, 16711680, LogoMeshMaterial.field_e + "<br><br>" + var12);
              this.setRaidResultBanner(MusicPatchNode.field_n, 8421504, -103);
              this.showRaidResultCloseButton((byte) -88);
              return;
            }
            if (var4 > 1) {
              var13 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var4)}, FieldValidationState.field_c, 30496);
              var16 = var13;
              var16 = var13;
              this.showRaidResultMessage(true, 16711680, LogoMeshMaterial.field_e + "<br><br>" + var13);
              this.setRaidResultBanner(MusicPatchNode.field_n, 8421504, -103);
              this.showRaidResultCloseButton((byte) -88);
              return;
            }
            var14 = null;
            var7Lifetime1 = 0;
            while (true) {
              if (var7Lifetime1 >= 4) {
                var15 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{((String) (var14)).toUpperCase()}, ClientSecureRandomState.field_a, 30496);
                this.showRaidResultMessage(true, 16711680, LogoMeshMaterial.field_e + "<br><br>" + var15);
                this.setRaidResultBanner(MusicPatchNode.field_n, 8421504, -103);
                this.showRaidResultCloseButton((byte) -88);
                return;
              }
              if ((1 << var7Lifetime1 & var3Lifetime1) == 0) {
                var7Lifetime1++;
                continue;
              }
              break;
            }
            var16 = this.field_p.field_Y.field_A[var7Lifetime1].field_n.field_F;
            var17 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var16.toUpperCase()}, ClientSecureRandomState.field_a, 30496);
            this.showRaidResultMessage(true, 16711680, LogoMeshMaterial.field_e + "<br><br>" + var17);
            this.setRaidResultBanner(MusicPatchNode.field_n, 8421504, -103);
            this.showRaidResultCloseButton((byte) -88);
            return;
          }
          if (this.field_t == 4 &&
            this.field_o.field_k == ConfirmedEmailAvailabilityValidator.field_n) {
            this.field_o.startAnimation(ConfirmedEmailAvailabilityValidator.field_n, FindDragonDialog.field_v, -10872);
            this.showRaidResultCloseButton((byte) -108);
          }
        }
        return;
    }

    final void processDialogPointerInput(boolean param0) {
        int var3 = DungeonAssault.field_K;
        super.processDialogPointerInput(param0);
        if (DefaultTextWidgetRenderer.field_s != this.field_s) {
          return;
        }
        if (this.field_t == 5) {
          this.field_f.addFirst(this.field_n, param0);
          DungeonMusicAndMenuResources.updateTextButtonArtwork(this.field_s, QueuedAchievementQuery.field_n, IntrusiveNode.field_c, 13195, ClientSocialListSupport.field_i);
          this.field_t = 0;
          return;
        }
        if (0 == this.field_t) {
          this.field_n.field_w = false;
          this.field_s.field_w = false;
          this.field_p.requestHoardTreasureTheft(this.field_D, 69);
          return;
        }
        if (this.field_t > 1) {
          this.field_d = true;
          return;
        }
    }

    private final void drawRaidTreasureAndRiskSummary(int param0, int param1, int param2, byte param3, int param4) {
        int var6;
        int var7;
        int var8;
        double var9;
        double var11;
        int var13;
        int var14;
        var14 = DungeonAssault.field_K;
        var6 = this.field_D;
        if (this.field_t == 5) {
          DungeonOverviewScreen.field_v.drawParagraph(StandardContentDialog.substituteIndexedPlaceholders(new String[]{DungeonRoomDefinitions.formatSignedTenths(this.field_p.field_Y.field_l, (byte) -120)}, PackedBitSet.field_e, 30496), 30 + param0, param1 - 20, param2 - 60, 40, 16777215, -1, 1, 1, ChatMessage.field_b.field_H);
        } else {
          if (this.field_t != 0) {
            if (this.field_t != 4) {
              var7 = (param2 * 5 >> 3) + param0;
              var8 = param1 + 10;
              DungeonOverviewScreen.field_v.drawRightAligned(SpriteAnimation.field_a, var7, var8, 16777215, -1);
              DungeonOverviewScreen.field_v.drawString(Integer.toString(this.getAnimatedStolenGold(param3 - 60)), var7, var8, 16777215, -1);
            }
          } else {
            var7 = (3 * param2 >> 2) + param0;
            var8 = param1;
            DungeonOverviewScreen.field_v.drawRightAligned(EmailValidationError.field_b, var7, var8, this.field_r, -1);
            DungeonOverviewScreen.field_v.drawString(Integer.toString(this.field_D), var7, var8, this.field_r, -1);
            var8 = var8 + (2 + DungeonOverviewScreen.field_v.field_H);
            DungeonOverviewScreen.field_v.drawRightAligned(RaidRankingsQueue.field_e, var7, var8, this.field_r, -1);
            DungeonOverviewScreen.field_v.drawString((int)(0.5 + 100.0 * this.field_p.field_Y.calculateDragonWakeRisk(DungeonProfileState.field_d.field_N, this.field_D, 82)) + "%", var7, var8, this.field_r, -1);
            var8 = var8 + (2 + DungeonOverviewScreen.field_v.field_H);
            if (var6 > this.field_p.field_Y.getMaximumHoardGoldToSteal(-82)) {
              DungeonOverviewScreen.field_v.drawParagraph(SoundEffectVolumeSettings.field_b, 30 + param0, -DungeonOverviewScreen.field_v.field_H + var8, param2 - 60, 30, this.field_r, -1, 1, 1, DungeonOverviewScreen.field_v.field_H);
            } else {
              if (var6 < 0) {
                DungeonOverviewScreen.field_v.drawRightAligned(DecodedSpriteMetrics.field_a, var7, var8, this.field_r, -1);
                DungeonOverviewScreen.field_v.drawString(DungeonRoomDefinitions.formatSignedTenths(-var6, (byte) -123), var7, var8, this.field_r, -1);
                var8 = var8 + (2 + DungeonOverviewScreen.field_v.field_H);
              } else {
                DungeonOverviewScreen.field_v.drawRightAligned(DungeonModalDialog.field_e, var7, var8, this.field_r, -1);
                DungeonOverviewScreen.field_v.drawString(DungeonRoomDefinitions.formatSignedTenths(var6, (byte) -122), var7, var8, this.field_r, -1);
                var8 = var8 + (2 + DungeonOverviewScreen.field_v.field_H);
                var9 = (double)DungeonProfileState.field_d.field_b / (double)DungeonProfileState.field_d.field_l;
                var11 = Math.sqrt(var9);
                var13 = (int)Math.ceil((double)var6 * var11);
                if (var13 > DungeonProfileState.field_d.field_b) {
                  var13 = DungeonProfileState.field_d.field_b;
                }
                var6 = var6 - var13;
                DungeonOverviewScreen.field_v.drawRightAligned(FullscreenStatusDialog.field_jb, var7, var8, this.field_r, -1);
                DungeonOverviewScreen.field_v.drawString(DungeonRoomDefinitions.formatSignedTenths(var6, (byte) -106), var7, var8, this.field_r, -1);
                var8 = var8 + (DungeonOverviewScreen.field_v.field_H + 2);
              }
            }
          }
        }
        if (param3 == 4) {
          return;
        }
        this.advanceDialogAnimation((byte) 44);
    }

    final static void writeRaidRankingsLookupPacket(RaidRankingsRequest param0, int param1, int param2) {
        CipherPacketBuffer var3 = null;
        try {
          var3 = DungeonRoomType.field_B;
          int var4 = -85 % ((-8 - param2) / 52);
          var3.writeCipheredByte((byte) -126, param1);
          var3.writeByte(6, param0.field_j);
          var3.writeByte(6, param0.field_i);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ro.L(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void refreshRaidRiskFeedback(byte param0) {
        int stackIn_7_1 = 0;
        int stackIn_10_0 = 0;
        MultiStateSpriteButton stackIn_28_0 = null;
        boolean stackIn_30_1 = false;
        double var2;
        int var4;
        int var5;
        var2 = this.field_p.field_Y.calculateDragonWakeRisk(DungeonProfileState.field_d.field_N, this.field_D, 69);
        if (param0 > -52) {
          return;
        }
        if (!(1.0 <= var2)) {
          if (!(var2 >= 0.5)) {
            stackIn_7_1 = 16777215;
          } else {
            stackIn_7_1 = 16776960;
          }
        } else {
          stackIn_7_1 = 16711680;
        }
        this.field_r = stackIn_7_1;
        stackIn_10_0 = (this.field_p.field_Y.calculateDragonWakeRisk(DungeonProfileState.field_d.field_N, 0, 53) != 1.0) ? 0 : 1;
        var4 = stackIn_10_0;
        stackIn_28_0 = this.field_s;
        boolean decompiledFrameRemainder0 = true;
        if (var4 != 0) {
          stackIn_30_1 = true;
        } else {
          if (var2 < 1.0) {
            stackIn_28_0.field_w = true;
            if (!(this.field_D <= this.field_p.field_Y.getMaximumHoardGoldToSteal(-114))) {
              this.field_s.field_w = false;
              this.field_r = 16711680;
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            stackIn_30_1 = false;
          }
        }
        if (decompiledFrameRemainder0) {
          stackIn_28_0.field_w = stackIn_30_1;
          if (this.field_D > this.field_p.field_Y.getMaximumHoardGoldToSteal(-114)) {
            this.field_s.field_w = false;
            this.field_r = 16711680;
          }
        }
        var5 = (int)(var2 * 4.0);
        if (var5 > 3) {
          var5 = 3;
        }
        if (AccountRegistrationPanel.field_M[var5] != this.field_y) {
          this.field_y = AccountRegistrationPanel.field_M[var5];
          this.field_o = new SpriteAnimationPlayer(this.field_y);
        }
        return;
    }

    static {
        field_B = false;
        field_u = false;
        field_m = "Black Knight";
    }
}
