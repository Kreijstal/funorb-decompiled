/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class AchievementsMenu extends IconButtonMenuScreen {
    private boolean field_k;
    private Sprite field_l;
    static String field_r;
    private String field_m;
    static int[] field_o;
    static String field_s;
    private int field_t;
    private Sprite[] field_q;
    static UiComponent field_n;
    private int field_p;

    final void onMenuExit(int param0) {
        this.field_q = null;
        super.onMenuExit(param0);
    }

    private final boolean isAchievementVisible(int param0, int param1) {
        if (param1 < 71) {
          return true;
        }
        if (!this.field_k) {
          if (this.isAchievementUnlocked(param0, true)) {
            return true;
          }
          if (MoveInfoPanel.usesLimitedContent((byte) -24) &&
            LobbyListAndActionState.field_f[param0]) {
            return false;
          }
          return !FridgeViewProgressState.isPackedBitSet(param0, (byte) -99, BoardTileChangeSequence.field_l) ? true : false;
        }
        return FridgeViewProgressState.isPackedBitSet(param0, (byte) -102, TextureLine.field_i);
    }

    public static void releaseStatics(byte param0) {
        field_n = null;
        if (param0 >= -70) {
          return;
        }
        field_o = null;
        field_s = null;
        field_r = null;
    }

    final int getButtonHeight(int param0, int param1) {
        int var3 = -41 % ((param0 + 64) / 38);
        return 40;
    }

    final void drawMenu(int param0) {
        this.drawMenuBackground(-12988);
        InsanoSauceEvent.drawCenteredBoardCaption(InvertOperator.field_k, 40, 16760896, true, 320, false);
        SoftwareRasterizer.fillRoundedRectangleAlpha(40, 60, 342, 335, 20, 0, 80);
        SoftwareRasterizer.fillRoundedRectangleAlpha(390, 60, 210, 335, 20, 0, 80);
        SoftwareRasterizer.fillRoundedRectangleAlpha(399, 69, 192, 136, 11, 0, 80);
        this.drawAchievementGrid(true);
        this.drawAchievementDetails(param0 - 2);
        this.drawEnabledMenuButtons(true);
        EmbossOperator.field_n.drawParagraph(LobbyChatHistoryState.field_m, 89, 340, 250, 100, 10, -1, 1, 0, 12);
        if (param0 != 9) {
          this.field_m = (String) null;
        }
    }

    private final Sprite getAchievementIcon(int param0, int param1) {
        if (this.isAchievementUnlocked(param1, true)) {
          return AchievementArtworkAndStatusEffects.field_a[param1];
        }
        if (param0 < 95) {
          return (Sprite) null;
        }
        return FridgeFoodIconWidget.field_yb;
    }

    final Sprite getButtonIcon(int param0, byte param1) {
        int var3;
        int var4;
        var4 = BachelorFridge.field_y;
        if (param1 <= 62) {
          return (Sprite) null;
        }
        var3 = param0;
        if (var3 == 0) {
          return FoodShopPanel.field_g;
        }
        if (var3 != 1) {
          throw new IllegalStateException();
        }
        return BattleScreen.field_F;
    }

    private final void drawAchievementGrid(boolean param0) {
        int stackIn_10_0 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var8Lifetime1;
        var9 = BachelorFridge.field_y;
        var2 = this.countVisibleAchievements((byte) 126);
        var3 = -1;
        var4 = 0;
        var5 = -1;
        var6 = -1;
        if (!param0) {
          this.drawAchievementGrid(false);
        }
        var7 = 0;
        while (var2 > 0) {
          if (var3 == -1 ||
            var4 == 8) {
            var4 = 0;
            var3++;
            stackIn_10_0 = (var2 < 8) ? var2 : 8;
            var8 = stackIn_10_0;
            var5 = 51 + (8 - var8 >> 1) * 40;
            var6 = 71 + 44 * var3;
          }
          if (this.isAchievementVisible(var7, 78)) {
            var8Lifetime1 = 0;
            if (var7 == this.field_t) {
              var8Lifetime1 = 96 + (RadialSelectorPainter.sampleFixedPointSine(ResourceArchive.field_b << 6, (byte) 103) >> 11);
            } else {
              if (var7 == this.field_p) {
                var8Lifetime1 = (RadialSelectorPainter.sampleFixedPointSine(ResourceArchive.field_b << 6, (byte) 83) >> 12) + 32;
              }
            }
            if (0 != var8Lifetime1) {
              this.getAchievementHighlightSprite(18958, var7).drawAdditive(var5 + 4, var6 + 4, var8Lifetime1);
            }
            this.getAchievementIcon(97, var7).drawQuarterSize(var5 + 4, var6 + 4);
            var5 += 40;
            var4++;
            var2--;
          }
          var7++;
        }
    }

    final int getButtonLeft(int param0, boolean param1) {
        int var3;
        if (!param1) {
          this.field_t = 105;
        }
        var3 = param0;
        if (var3 == 0) {
          return 260;
        }
        if (var3 != 1) {
          throw new IllegalArgumentException();
        }
        return 475;
    }

    final void onMenuEnter(boolean param0, int param1) {
        super.onMenuEnter(param0, param1);
        this.field_p = -1;
        this.field_t = -1;
        this.field_q = new Sprite[ConfirmEmailLabelState.field_a];
    }

    final int getButtonRight(int param0, int param1) {
        int var3;
        int var4;
        var4 = BachelorFridge.field_y;
        if (param1 != 40) {
          this.field_t = -3;
        }
        var3 = param0;
        if (var3 == 0) {
          return 450;
        }
        if (1 != var3) {
          throw new IllegalArgumentException();
        }
        return 600;
    }

    private final void drawAchievementDetails(int param0) {
        int stackIn_3_0 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        String var6;
        String var7;
        Sprite var8;
        AntialiasedBitmapFont var9;
        int var10_int;
        String var10;
        int var11;
        int var12;
        var12 = BachelorFridge.field_y;
        if (this.field_t == -1) {
          stackIn_3_0 = this.field_p;
        } else {
          stackIn_3_0 = this.field_t;
        }
        var2 = stackIn_3_0;
        if (var2 == -1) {
          return;
        }
        var3 = 41;
        var4 = var3 + 390;
        var5 = 73;
        this.getAchievementIcon(125, var2).draw(var4, var5);
        var6 = EventEffect.field_g[var2];
        var7 = DiveBomberAnimation.field_y[var2];
        var8 = this.getAchievementTitleSprite(872364388, var6);
        var8.drawWithOpacity((210 - var8.field_n >> 1) + 390, -(var8.field_o >> 1) + 235, 160);
        if (this.isAchievementUnlocked(var2, true)) {
          EmbossOperator.field_n.drawCentred(DualLinkNode.field_g, 495, 265, 10, -1);
        } else {
          EmbossOperator.field_n.drawCentred(QuarterWaveTrigTable.field_e, 495, 265, 10, -1);
        }
        var9 = HslAdjustOperator.field_k;
        ((BitmapFont) ((Object) var9)).drawParagraph(var7, 400, 275, 190, 100, 16777215, -1, 3, 0, ((BitmapFont) ((Object) var9)).field_u);
        var10_int = 0;
        if (param0 != 7) {
          this.isMenuButtonEnabled(8, -78);
        }
        var11 = 405;
        while (ProceduralTextureGraph.field_u[var2] > var10_int) {
          SleepSpecial.field_p.draw(var11, 330);
          var11 += 20;
          var10_int++;
        }
        var10 = IceTrayTopSpriteState.field_a + Integer.toString(FixedCapacityNodeCache.field_d[var2]);
        TileCaptureFlash.field_g.drawText(var10, 405, 380, 16777215, -1);
        return;
    }

    private final int findAchievementAtPoint(byte param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int stackIn_10_0 = 0;
        var11 = BachelorFridge.field_y;
        var4 = this.countVisibleAchievements((byte) 125);
        var5 = -1;
        if (param0 > -114) {
          return 93;
        }
        var6 = 0;
        var7 = -1;
        var8 = -1;
        var9 = 0;
        while (var4 > 0) {
          if (var5 == -1 ||
            8 == var6) {
            var6 = 0;
            var5++;
            stackIn_10_0 = (8 > var4) ? var4 : 8;
            var10 = stackIn_10_0;
            var7 = (-var10 + 8 >> 1) * 40 + 51;
            var8 = var5 * 44 + 71;
          }
          if (this.isAchievementVisible(var9, 110)) {
            if (param1 >= var7 &&
              param2 >= var8 &&
              40 + var7 > param1 &&
              param2 < 44 + var8) {
              return var9;
            }
            var4--;
            var7 += 40;
            var6++;
          }
          var9++;
        }
        return -1;
    }

    final int getButtonTop(int param0, byte param1) {
        if (param1 >= -38) {
          this.getButtonTop(113, (byte) -5);
        }
        return 418;
    }

    private final Sprite getAchievementHighlightSprite(int param0, int param1) {
        int[] var6 = null;
        int[] var3 = null;
        int var4_int = 0;
        Sprite var4 = null;
        int var5 = BachelorFridge.field_y;
        if (null == this.field_q[param1]) {
          var6 = new int[256];
          var3 = var6;
          for (var4_int = 0; var4_int < 256; var4_int++) {
            var6[var4_int] = MassPoisonSpecial.bitwiseOr(var4_int << 7, MissileLaunchTileReveal.bitwiseAnd(4128768, var4_int << 14));
          }
          var4 = new Sprite(32, 32);
          ScoringTileFlash.pushSpriteRasterTarget(param0 ^ 18958, var4);
          this.getAchievementIcon(121, param1).drawQuarterSize(0, 0);
          StartupArchiveState.restoreRasterState(109);
          this.field_q[param1] = SlowAllSpecial.buildPaddedSpriteEffect(var4, var3, false, 255, 91, 8);
        }
        if (param0 != 18958) {
          this.field_q = (Sprite[]) null;
        }
        return this.field_q[param1];
    }

    private final boolean isAchievementUnlocked(int param0, boolean param1) {
        if (!param1) {
          this.drawMenu(-29);
        }
        return FridgeViewProgressState.isPackedBitSet(param0, (byte) -121, ZombiesSpecial.field_q);
    }

    final void updateMenu(int param0) {
        int var2;
        this.field_p = this.findAchievementAtPoint((byte) -117, CreatureProfileDialog.field_p, PointerYAndBoardTileState.field_m);
        if (1 == FoodListSelectionState.field_c) {
          EmailDomainAndSampleSupport.playSoundEffect(AirstrikeSpecial.field_r[0], true);
          var2 = this.findAchievementAtPoint((byte) -123, PointerXState.field_a, QuickChatCategoryDefinition.field_r);
          if (this.field_t == var2) {
            this.field_t = -1;
          } else {
            if (var2 != -1) {
              this.field_t = var2;
            }
          }
        }
        super.updateMenu(param0);
    }

    private final Sprite getAchievementTitleSprite(int param0, String param1) {
        Sprite stackIn_3_0 = null;
        Sprite stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        BinaryBitmapFont var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        Sprite var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var8Lifetime1;
        var9 = BachelorFridge.field_y;
        try {
          if (param0 != 872364388) {
            stackIn_3_0 = (Sprite) null;
            return stackIn_3_0;
          }
          if (!param1.equals(this.field_m)) {
            var3 = TileCaptureFlash.field_g;
            var4 = ((BitmapFont) ((Object) var3)).stringWidth(param1);
            var5 = 30 + var4;
            var6 = ((BitmapFont) ((Object) var3)).field_u << 1;
            var7 = new Sprite(var5, var6);
            ScoringTileFlash.pushSpriteRasterTarget(0, var7);
            FridgeViewProgressState.drawNineSliceFrame(var5, 0, (byte) 108, var6, StripedProgressWidget.field_A, 0);
            for (var8 = 0; var7.field_v.length > var8; var8++) {
              if (0 != var7.field_v[var8]) {
                var7.field_v[var8] = MassPoisonSpecial.bitwiseOr(var7.field_v[var8], -16777216);
              }
            }
            this.field_l = (Sprite) ((Object) new ArgbSprite(var5 << 1, var6 << 1));
            this.field_l.bindAsRenderTarget();
            var8Lifetime1 = DiveBomberAnimation.nextIntBelowBound(768, BattleSoundAndDisarmState.field_a, -2147483648) - 384;
            MassPoisonEvent.blitSpriteIntoSoftwareRaster(false, var6 << 3, var5 << 4, 4096, 4096, var6 << 4, var5 << 3, var8Lifetime1, var7);
            ((BitmapFont) ((Object) var3)).drawCentred(param1, var5, (9 * var6 >> 3) - 2, -16711423, -1);
            StartupArchiveState.restoreRasterState(104);
            this.field_l.trimTransparentBorders();
            this.field_m = param1;
          }
          stackIn_13_0 = this.field_l;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("ina.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    private final int countVisibleAchievements(byte param0) {
        int var3 = 0;
        int var2;
        int var4;
        var4 = BachelorFridge.field_y;
        var2 = 0;
        if (param0 < 108) {
          return 72;
        }
        for (var3 = 0; var3 < ConfirmEmailLabelState.field_a; var3++) {
          if (this.isAchievementVisible(var3, 94)) {
            var2++;
          }
        }
        return var2;
    }

    final boolean isMenuButtonEnabled(int param0, int param1) {
        if (!AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
          return param0 != 0 ? true : false;
        }
        if (param1 != 19950) {
          return true;
        }
        return true;
    }

    AchievementsMenu(boolean param0) {
        super(param0 ? 8 : 7);
        this.field_k = param0 ? true : false;
    }

    static {
        field_o = new int[]{55, 75, 75, 55, 65, 75};
        field_s = "Back";
        field_r = null;
    }
}
