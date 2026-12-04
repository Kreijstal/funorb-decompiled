/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DungeonAssaultScreen {
    static int field_a;
    static int field_j;
    static int field_n;
    static int field_l;
    static RgbSprite[] field_i;
    NormalMappedSprite field_e;
    private static int field_d;
    private static StatusEffectIndicator[] field_k;
    AnimatedTooltipDisplay field_q;
    static int field_f;
    private static int[][] field_g;
    static int field_c;
    IntrusiveDeque field_p;
    private static int[][] field_h;
    DungeonModalDialog field_b;
    private static RgbSprite[] field_o;
    private static int[] field_m;

    final void resetScreenWidgets() {
        DungeonWidget var1 = null;
        if (this.field_p != null) {
          var1 = (DungeonWidget) (this.field_p.beginBackward(-24172));
          while (var1 != null) {
            var1.detachWidget((byte) 30);
            var1 = (DungeonWidget) (this.field_p.nextBackward(4));
          }
        }
        this.field_p = new IntrusiveDeque();
    }

    final static void blendHorizontalLine(int param0, int param1, int param2, int param3, int param4) {
        int var13 = 0;
        int incrementValue$0 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var14;
        if (param1 >= SoftwareRasterizer.field_f &&
          param1 < SoftwareRasterizer.field_e) {
          if (param0 < SoftwareRasterizer.field_j) {
            param2 = param2 - (SoftwareRasterizer.field_j - param0);
            param0 = SoftwareRasterizer.field_j;
          }
          if (param0 + param2 > SoftwareRasterizer.field_h) {
            param2 = SoftwareRasterizer.field_h - param0;
          }
          var5 = 256 - param4;
          var6 = (param3 >> 16 & 255) * param4;
          var7 = (param3 >> 8 & 255) * param4;
          var8 = (param3 & 255) * param4;
          var12 = param0 + param1 * SoftwareRasterizer.field_i;
          for (var13 = 0; var13 < param2; var13++) {
            var9 = (SoftwareRasterizer.field_b[var12] >> 16 & 255) * var5;
            var10 = (SoftwareRasterizer.field_b[var12] >> 8 & 255) * var5;
            var11 = (SoftwareRasterizer.field_b[var12] & 255) * var5;
            var14 = (var6 + var9 >> 8 << 16) + (var7 + var10 >> 8 << 8) + (var8 + var11 >> 8);
            incrementValue$0 = var12;
            var12++;
            SoftwareRasterizer.field_b[incrementValue$0] = SoftwareRasterizer.field_b[var12] & -16777216 | var14;
          }
          return;
        }
    }

    private final static void applyPixelLighting(int[] param0, int[] param1, int param2, int param3, int param4, int param5) {
        int var6;
        while (param5 >= 0) {
          var6 = param0[param5] >>> 25 & 255;
          if (var6 != 0) {
            param2 = param1[param5];
            param2 = 256 - (var6 * (256 - param2) >> 8);
            param3 = param0[param5];
            param4 = param3 & 65280;
            param3 = param3 & 16711935;
            param3 = param3 * param2;
            param4 = param4 * param2;
            param3 = param3 & -16711936;
            param4 = param4 & 16711680;
            param0[param5] = (param3 | param4) >>> 8 | 65793;
          }
          param5--;
        }
    }

    final static void drawRaiderTypeStatBars(int param0, int param1, RaiderDefinition param2) {
        if (param2 != null) {
          DungeonAssaultScreen.drawRightwardStatBarStack(param0, param1, field_i, field_h, new int[]{param2.field_m, param2.field_r, param2.field_b, param2.field_o});
        } else {
          DungeonAssaultScreen.drawRightwardStatBarStack(param0, param1, field_i, field_h, new int[]{0, 0, 0, 0});
        }
    }

    final static void blendHorizontalLineWithStoredAlpha(int param0, int param1, int param2, int param3, int param4, int param5) {
        int var14 = 0;
        int incrementValue$0 = 0;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var15;
        if (param1 >= SoftwareRasterizer.field_f &&
          param1 < SoftwareRasterizer.field_e) {
          if (param0 < SoftwareRasterizer.field_j) {
            param2 = param2 - (SoftwareRasterizer.field_j - param0);
            param0 = SoftwareRasterizer.field_j;
          }
          if (param0 + param2 > SoftwareRasterizer.field_h) {
            param2 = SoftwareRasterizer.field_h - param0;
          }
          var6 = 256 - param4;
          var7 = (param3 >> 16 & 255) * param4;
          var8 = (param3 >> 8 & 255) * param4;
          var9 = (param3 & 255) * param4;
          param5 = param5 << 24;
          var13 = param0 + param1 * SoftwareRasterizer.field_i;
          for (var14 = 0; var14 < param2; var14++) {
            var10 = (SoftwareRasterizer.field_b[var13] >> 16 & 255) * var6;
            var11 = (SoftwareRasterizer.field_b[var13] >> 8 & 255) * var6;
            var12 = (SoftwareRasterizer.field_b[var13] & 255) * var6;
            var15 = (var7 + var10 >> 8 << 16) + (var8 + var11 >> 8 << 8) + (var9 + var12 >> 8);
            incrementValue$0 = var13;
            var13++;
            SoftwareRasterizer.field_b[incrementValue$0] = param5 | var15;
          }
          return;
        }
    }

    final static StatusEffectIndicator[] buildRaiderStatusIndicators(Raider param0, int param1) {
        int var2 = DungeonAssaultScreen.appendRaiderStatAndStatusIndicators(param0, param1, field_k);
        if (var2 == 0) {
          return null;
        }
        StatusEffectIndicator[] var3 = new StatusEffectIndicator[var2];
        ArrayBlockSupport.copyObjectRange(field_k, 0, var3, 0, var2);
        return var3;
    }

    final static void drawStatusIndicatorGrid(int param0, int param1, int param2, StatusEffectIndicator[] param3, int param4) {
        int var5;
        int var6;
        int var7;
        StatusEffectIndicator var8;
        var5 = param0 - 18;
        var6 = param1 - 18;
        var7 = 0;
        while (var7 < param4) {
          var8 = param3[var7];
          var8.field_c.drawGrayModulated(var5, var6, var8.field_a);
          var5 -= 16;
          var7++;
          if (var7 % param2 != 0) {
            continue;
          }
          var5 = param0 - 18;
          var6 -= 16;
        }
    }

    final static void tintPanelRegionGreen(NormalMappedSprite param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        for (var6 = param2; var6 < param4; var6++) {
          var5 = var6 * 640 + param1;
          for (var7 = param1; var7 < param3; var7++) {
            var8 = 64 + (param0.field_a.field_B[var5] & 255);
            param0.field_a.field_B[var5] = -16777216 | 6 * var8 >> 2 << 16 | var8 << 8 | var8 >> 1;
            var5++;
          }
        }
    }

    final static void blendRectangleOutlineWithStoredAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        DungeonAssaultScreen.blendHorizontalLineWithStoredAlpha(param0, param1, param2, param4, param5, param6);
        DungeonAssaultScreen.blendHorizontalLineWithStoredAlpha(param0, param1 + param3 - 1, param2, param4, param5, param6);
        if (param3 >= 3) {
          DungeonAssaultScreen.blendVerticalLineWithStoredAlpha(param0, param1 + 1, param3 - 2, param4, param5, param6);
          DungeonAssaultScreen.blendVerticalLineWithStoredAlpha(param0 + param2 - 1, param1 + 1, param3 - 2, param4, param5, param6);
        }
    }

    final static void tintPanelWithRadialLight(NormalMappedSprite param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var7 = param2 * param0.field_d + param1;
        int var8 = param0.field_d - (param3 - param1);
        int var9 = param2;
        while (var9 < param4) {
          var10 = param1;
          while (var10 < param3) {
            var11 = (var9 - param6) * (var9 - param6) / 480 + (var10 - param5) * (var10 - param5) / 640;
            var12 = (int)(256.0 / (1.0 + (double)var11 * 16.0 / 640.0));
            var12 -= 64;
            if (var12 < 0) {
              var12 = 0;
            }
            var13 = param0.field_a.field_B[var7] & 255;
            var14 = 2097184 + (16711680 * var12 >>> 8 & 16711935);
            var15 = 8192 + (24576 * var12 >>> 8 & 65280);
            var14 = var14 * (256 - var13);
            var15 = var15 * (256 - var13);
            var14 = var14 & -16711936;
            var15 = var15 & 16711680;
            param0.field_a.field_B[var7] = -16777216 | (var13 >> 2) + ((var14 | var15) >>> 8);
            var10++;
            var7++;
          }
          var9++;
          var7 = var7 + var8;
        }
    }

    private final static StatusEffectIndicator createStatDifferenceIndicator(int param0, int param1, String param2, RgbSprite param3) {
        if (param0 < param1) {
          return new StatusEffectIndicator(StandardContentDialog.substituteIndexedPlaceholders(new String[]{param2, Integer.toString(param1 - param0)}, RaiderStatChangeText.field_b, 30496), param3, 16711680);
        }
        if (param0 <= param1) {
          return null;
        }
        return new StatusEffectIndicator(StandardContentDialog.substituteIndexedPlaceholders(new String[]{param2, Integer.toString(param0 - param1)}, IntrusiveListLinking.field_a, 30496), param3, 65280);
    }

    void releaseScreenResources() {
        DungeonWidget var1 = null;
        this.field_e = null;
        if (this.field_b != null) {
          this.field_b.disposeDialogWidgets(-121);
        }
        if (this.field_p != null) {
          var1 = (DungeonWidget) (this.field_p.beginBackward(-24172));
          while (var1 != null) {
            var1.detachWidget((byte) 30);
            var1 = (DungeonWidget) (this.field_p.nextBackward(4));
          }
        }
        this.field_b = null;
        this.field_p = null;
    }

    final static void drawRaiderStatusIndicators(int param0, int param1, int param2, Raider param3, int param4) {
        int var5 = DungeonAssaultScreen.appendRaiderStatAndStatusIndicators(param3, param4, field_k);
        DungeonAssaultScreen.drawStatusIndicatorGrid(param0, param1, param2, field_k, var5);
    }

    private final static int appendRaiderStatAndStatusIndicators(Raider param0, int param1, StatusEffectIndicator[] param2) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        int incrementValue$6 = 0;
        int incrementValue$7 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        StatusEffectIndicator var8;
        StatusEffectIndicator var8Lifetime1;
        StatusEffectIndicator var8Lifetime2;
        StatusEffectIndicator var8Lifetime3;
        var3 = 0;
        var4 = param0.field_e;
        var5 = param0.field_g;
        var6 = param0.field_f;
        var7 = param0.field_k;
        if ((param0.field_d & 1) != 0) {
          var5 = var5 << 1;
        }
        if ((param0.field_d & 2) != 0) {
          var7 = var7 << 1;
        }
        var7 = var7 - param1;
        if (var7 < 0) {
          var7 = 0;
        }
        var8 = DungeonAssaultScreen.createStatDifferenceIndicator(var4, param0.field_n.field_m, SpriteFrameSkin.field_d, QueuedBinaryServiceSubmission.field_i[0]);
        if (var8 != null) {
          incrementValue$0 = var3;
          var3++;
          param2[incrementValue$0] = var8;
        }
        var8Lifetime1 = DungeonAssaultScreen.createStatDifferenceIndicator(var5, param0.field_n.field_r, IntrusiveDequeCursor.field_c, QueuedBinaryServiceSubmission.field_i[1]);
        if (var8Lifetime1 != null) {
          incrementValue$1 = var3;
          var3++;
          param2[incrementValue$1] = var8Lifetime1;
        }
        var8Lifetime2 = DungeonAssaultScreen.createStatDifferenceIndicator(var6, param0.field_n.field_b, RaidRankingsRequest.field_n, QueuedBinaryServiceSubmission.field_i[2]);
        if (var8Lifetime2 != null) {
          incrementValue$2 = var3;
          var3++;
          param2[incrementValue$2] = var8Lifetime2;
        }
        var8Lifetime3 = DungeonAssaultScreen.createStatDifferenceIndicator(var7, param0.field_n.field_o, QuickChatPhraseDefinition.field_x, QueuedBinaryServiceSubmission.field_i[3]);
        if (var8Lifetime3 != null) {
          incrementValue$3 = var3;
          var3++;
          param2[incrementValue$3] = var8Lifetime3;
        }
        if ((param0.field_d & 4) != 0) {
          incrementValue$4 = var3;
          var3++;
          param2[incrementValue$4] = new StatusEffectIndicator(DungeonModalDialog.field_b, QueuedBinaryServiceSubmission.field_i[6], 16744703);
        }
        if ((param0.field_o & 4) != 0) {
          incrementValue$5 = var3;
          var3++;
          param2[incrementValue$5] = new StatusEffectIndicator(GameAppletShell.field_m, QueuedBinaryServiceSubmission.field_i[5], 16711680);
        }
        if ((param0.field_o & 2) != 0) {
          incrementValue$6 = var3;
          var3++;
          param2[incrementValue$6] = new StatusEffectIndicator(DungeonViewSettings.field_Hb, QueuedBinaryServiceSubmission.field_i[4], 16776960);
        }
        if ((param0.field_o & 1) != 0) {
          incrementValue$7 = var3;
          var3++;
          param2[incrementValue$7] = new StatusEffectIndicator(ProgressDialog.field_nb, QueuedBinaryServiceSubmission.field_i[6], 8438015);
        }
        return var3;
    }

    private final static void blendVerticalLineWithStoredAlpha(int param0, int param1, int param2, int param3, int param4, int param5) {
        int var14 = 0;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var15;
        if (param0 >= SoftwareRasterizer.field_j &&
          param0 < SoftwareRasterizer.field_h) {
          if (param1 < SoftwareRasterizer.field_f) {
            param2 = param2 - (SoftwareRasterizer.field_f - param1);
            param1 = SoftwareRasterizer.field_f;
          }
          if (param1 + param2 > SoftwareRasterizer.field_e) {
            param2 = SoftwareRasterizer.field_e - param1;
          }
          var6 = 256 - param4;
          var7 = (param3 >> 16 & 255) * param4;
          var8 = (param3 >> 8 & 255) * param4;
          var9 = (param3 & 255) * param4;
          param5 = param5 << 24;
          var13 = param0 + param1 * SoftwareRasterizer.field_i;
          for (var14 = 0; var14 < param2; var14++) {
            var10 = (SoftwareRasterizer.field_b[var13] >> 16 & 255) * var6;
            var11 = (SoftwareRasterizer.field_b[var13] >> 8 & 255) * var6;
            var12 = (SoftwareRasterizer.field_b[var13] & 255) * var6;
            var15 = (var7 + var10 >> 8 << 16) + (var8 + var11 >> 8 << 8) + (var9 + var12 >> 8);
            SoftwareRasterizer.field_b[var13] = param5 | var15;
            var13 = var13 + SoftwareRasterizer.field_i;
          }
          return;
        }
    }

    final boolean dispatchModalOrPointerInput() {
        if (this.field_b != null) {
          this.field_b.processDialogPointerInput(false);
          return true;
        }
        WeightedLruCache.processWidgetPointerInput(this.field_p, true);
        return false;
    }

    final static void setStatBarIcons(RgbSprite param0, RgbSprite param1, RgbSprite param2, RgbSprite param3, RgbSprite param4, RgbSprite param5) {
        field_o = new RgbSprite[]{param0, param1, param4, param5};
        field_i = new RgbSprite[]{param0, param1, param2, param3};
    }

    final static void lightDialogBackground(NormalMappedSprite param0, int param1, int param2, int param3, int param4) {
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var17;
        int var19;
        int var20;
        int var21;
        int var22;
        int[] var26;
        int var19Lifetime1;
        var5 = 0;
        var11 = param2 - (field_c >> 16);
        var7 = param1 - (field_n >> 16);
        var14 = -(param4 >> 1);
        var15 = -(param3 >> 1);
        var16 = field_d & 3;
        if (var16 == 1 ||
          var16 == 3) {
          var5 = var5 + param3;
          var11++;
        }
        if (var16 == 1 ||
          var16 == 2) {
          var5++;
          var7++;
        }
        var6 = 10000 + var11 * var11 + var7 * var7;
        var17 = 160 + (int)(64.0 * (1.0 + ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a)));
        if (var17 > 256) {
          var17 = 256;
        }
        var26 = param0.field_c;
        while (var14 < 0) {
          var10 = var7;
          var8 = var6;
          var9 = var15;
          while (var9 < 0) {
            var12 = HorizontalScrollbar.integerSquareRoot(var8, false);
            var19 = var26[var5];
            var20 = (byte)(var19 >> 16);
            var21 = (byte)(var19 >> 8);
            var22 = (byte)var19;
            var13 = 64 + 5 * ((var10 * var20 + var11 * var21 + 100 * var22) * var12 * var17 >> 24);
            if (var13 < 64) {
              var13 = 64;
            }
            FullscreenStatusDialog.field_ib[var5] = var13;
            var5 += 2;
            var9++;
            var8 = var8 + (var10 + 1 << 2);
            var10 += 2;
          }
          var14++;
          var6 = var6 + (var11 + 1 << 2);
          var11 += 2;
          var5 = var5 + param3;
        }
        var19Lifetime1 = param3 * param4;
        DungeonAssaultScreen.applyPixelLighting(param0.field_a.field_B, FullscreenStatusDialog.field_ib, 0, 0, 0, var19Lifetime1 - 1);
    }

    final static void drawRoomDefinitionStatBars(int param0, int param1, DungeonRoomType param2) {
        if (param2 != null) {
          DungeonAssaultScreen.drawRightwardStatBarStack(param0, param1, field_o, field_g, new int[]{param2.field_A, param2.field_k, param2.field_y, param2.field_r});
        } else {
          DungeonAssaultScreen.drawRightwardStatBarStack(param0, param1, field_o, field_g, new int[]{0, 0, 0, 0});
        }
    }

    void handleScreenKeyPress() {
        if (DualLinkNode.field_k &&
          ProgressUpdateRequest.field_t == 1) {
          DungeonPreviewSelection.field_b = !DungeonPreviewSelection.field_b ? true : false;
        }
        if (this.field_b != null) {
          this.field_b.handleDialogKey(false);
          return;
        }
    }

    public static void clearStaticReferences() {
        field_m = null;
        field_g = (int[][]) null;
        field_h = (int[][]) null;
        field_k = null;
        field_o = null;
        field_i = null;
    }

    void initializeScreen(boolean param0) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int[] var2 = new int[64];
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        for (var3_int = 0; var3_int < 64; var3_int++) {
          var2[var3_int] = -2147483648 | 65793 * (24 + var3_int);
        }
        RgbSprite var3 = new RgbSprite(640, 480);
        NormalMappedRenderTargetStack.pushColorRenderTarget(var3);
        for (var4 = 0; var4 < 480; var4 = var4 + GlowingOrbAnimation.field_d.field_v) {
          for (var5 = 0; var5 < 640; var5 = var5 + GlowingOrbAnimation.field_d.field_y) {
            GlowingOrbAnimation.field_d.drawOpaque(var5, var4);
          }
        }
        var4Lifetime1 = 0;
        for (var5Lifetime1 = 0; var5Lifetime1 < 480; var5Lifetime1++) {
          var6 = 0;
          while (var6 < 640) {
            SoftwareRasterizer.field_b[var4Lifetime1] = -16777216 | (SoftwareRasterizer.field_b[var4Lifetime1] & 16579836) >>> 2;
            var6++;
            var4Lifetime1++;
          }
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
        int[] var11 = ProceduralTextureGenerator.buildNoiseNormalMap(640, 480, 0.125);
        this.field_e = new NormalMappedSprite(var3, var11);
        field_m = new int[307200];
        int var7 = 0;
        var6Lifetime1 = var7;
        while (var7 < 307200) {
          field_m[var7] = 64;
          var7++;
        }
    }

    final static void drawDungeonTilePreview(int param0, int param1, DungeonTileState param2) {
        SoftwareRasterizer.fillRectangle(param0 - 4, param1 - 4, 120, 120, 0);
        ClientSecureRandomState.drawBeveledPanelBorder(4, 112, (byte) 108, param0, 112, DialogMessagePane.field_V, param1);
        if (param2 != null) {
          if (param2.field_c != null) {
            param2.field_c.drawAnimation(108, param1 + 2, (byte) 102, param0 + 2, 108);
          }
          if (param2.field_f != null) {
            DungeonAssaultScreen.drawStatusIndicatorGrid(param0 + 112, param1 + 112, 7, param2.field_f, param2.field_f.length);
          }
        }
    }

    final static StatusEffectIndicator[] createRoomStatAndStatusIndicators(DungeonTileState param0, boolean param1, boolean param2, int param3) {
        int var4 = DungeonAssaultScreen.appendRoomStatAndStatusIndicators(param0, param1, param2, param3, field_k);
        StatusEffectIndicator[] var5 = new StatusEffectIndicator[var4];
        ArrayBlockSupport.copyObjectRange(field_k, 0, var5, 0, var4);
        return var5;
    }

    void updateScreen(boolean param0) {
        int var2;
        int var3;
        int var4;
        AnimatedTooltipDisplay var5;
        if (RaiderSelectionWidget.field_S != -1) {
          field_f = RaiderSelectionWidget.field_S << 16;
          field_l = SpriteAnimation.field_h << 16;
        }
        var2 = field_f - field_n;
        var3 = field_l - field_c;
        var4 = MidiPcmStream.approximateIntegerSquareRoot(true, (var2 >> 12) * (var2 >> 12) + (var3 >> 12) * (var3 >> 12)) >> 6;
        if (var4 < 0) {
          throw new RuntimeException();
        }
        if (var4 != 0) {
          var2 = var2 / var4;
          var3 = var3 / var4;
          field_a = field_a + var2;
          field_j = field_j + var3;
          field_a = field_a * 14 >> 4;
          field_j = field_j * 14 >> 4;
        }
        field_n = field_n + (int)(1048576.0 * ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a));
        field_c = field_c + (int)(1048576.0 * ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a ^ 773223));
        field_n = field_n + field_a;
        field_c = field_c + field_j;
        if (this.field_b != null) {
          this.field_b.advanceDialogAnimation((byte) 72);
        }
        if (this.field_q == null) {
          var5 = (AnimatedTooltipDisplay) null;
          AchievementIconEntry.updateHoveredWidgetTooltip((AnimatedTooltipDisplay) null, -21);
        } else {
          AchievementIconEntry.updateHoveredWidgetTooltip(this.field_q, -21);
          this.field_q.advanceTooltipAnimation(false);
        }
    }

    final static void blendVerticalLine(int param0, int param1, int param2, int param3, int param4) {
        int var13 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var14;
        if (param0 >= SoftwareRasterizer.field_j &&
          param0 < SoftwareRasterizer.field_h) {
          if (param1 < SoftwareRasterizer.field_f) {
            param2 = param2 - (SoftwareRasterizer.field_f - param1);
            param1 = SoftwareRasterizer.field_f;
          }
          if (param1 + param2 > SoftwareRasterizer.field_e) {
            param2 = SoftwareRasterizer.field_e - param1;
          }
          var5 = 256 - param4;
          var6 = (param3 >> 16 & 255) * param4;
          var7 = (param3 >> 8 & 255) * param4;
          var8 = (param3 & 255) * param4;
          var12 = param0 + param1 * SoftwareRasterizer.field_i;
          for (var13 = 0; var13 < param2; var13++) {
            var9 = (SoftwareRasterizer.field_b[var12] >> 16 & 255) * var5;
            var10 = (SoftwareRasterizer.field_b[var12] >> 8 & 255) * var5;
            var11 = (SoftwareRasterizer.field_b[var12] & 255) * var5;
            var14 = (var6 + var9 >> 8 << 16) + (var7 + var10 >> 8 << 8) + (var8 + var11 >> 8);
            SoftwareRasterizer.field_b[var12] = SoftwareRasterizer.field_b[var12] & -16777216 | var14;
            var12 = var12 + SoftwareRasterizer.field_i;
          }
          return;
        }
    }

    final static void drawRecessedPanelFrame(int param0, int param1, int param2, int param3) {
        SoftwareRasterizer.fillRectangle(param0 - 1, param1 - 1, param2 + 2, param3 + 2, 0);
        LayeredWidgetTreeNode.drawHorizontalGradientRows(param0, param1, (byte) -102, param3, param2);
        DungeonAssaultScreen.drawInsetPanelShadow(param0 + 2, param1 + 2, param2 - 4, param3 - 4, 256, 64, 4, 128);
        ClientSecureRandomState.drawBeveledPanelBorder(5, param2 - 4, (byte) 108, param0 + 2, param3 - 4, DialogMessagePane.field_S, param1 + 2);
    }

    final static void drawFramedSpriteAnimation(int param0, int param1, SpriteAnimationPlayer param2, int[][] param3) {
        SoftwareRasterizer.fillRectangle(param0 - 4, param1 - 4, 120, 120, 0);
        ClientSecureRandomState.drawBeveledPanelBorder(4, 112, (byte) 108, param0, 112, param3, param1);
        if (param2 != null) {
          param2.drawAnimation(108, param1 + 2, (byte) 102, param0 + 2, 108);
        }
    }

    final static void drawDungeonTileStatBars(int param0, int param1, DungeonTileState param2, boolean param3, int param4) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var5 = 0;
        if (param2 != null) {
          var5 = param2.field_p;
          var6 = param2.field_g;
          var7 = param2.field_r;
          var8 = param2.field_q;
          if (param3) {
            var5 = var5 + 1 >> 1;
            var6 = var6 + 1 >> 1;
          }
          var5 = var5 - param4;
          if (var5 < 0) {
            var5 = 0;
          }
          DungeonAssaultScreen.drawLeftwardStatBarStack(param0, param1, field_o, field_g, new int[]{var5, var6, var7, var8});
        } else {
          DungeonAssaultScreen.drawLeftwardStatBarStack(param0, param1, field_o, field_g, new int[]{0, 0, 0, 0});
        }
    }

    final static void drawInsetPanelShadow(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        for (var8 = 0; var8 < param6; var8++) {
          var9 = param4 - param5 * var8;
          var10 = param7 * var8 / param6;
          DungeonAssaultScreen.blendHorizontalLineWithStoredAlpha(param0, param1 + var8, param2, 0, var9, var10);
          DungeonAssaultScreen.blendHorizontalLineWithStoredAlpha(param0, param1 + param3 - 1 - var8, param2, 0, var9, var10);
          DungeonAssaultScreen.blendVerticalLineWithStoredAlpha(param0 + var8, param1, param3, 0, var9, var10);
          DungeonAssaultScreen.blendVerticalLineWithStoredAlpha(param0 + param2 - 1 - var8, param1, param3, 0, var9, var10);
        }
    }

    void renderScreen(boolean param0) {
    }

    private final static int appendRoomStatAndStatusIndicators(DungeonTileState param0, boolean param1, boolean param2, int param3, StatusEffectIndicator[] param4) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        int incrementValue$6 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        StatusEffectIndicator var10;
        int var11;
        StatusEffectIndicator var10Lifetime1;
        StatusEffectIndicator var10Lifetime2;
        StatusEffectIndicator var10Lifetime3;
        var5 = 0;
        var6 = param0.field_p;
        var7 = param0.field_g;
        var8 = param0.field_r;
        var9 = param0.field_q;
        if (param2) {
          var6 = var6 + 1 >> 1;
          var7 = var7 + 1 >> 1;
        }
        var6 = var6 - param3;
        if (var6 < 0) {
          var6 = 0;
        }
        var10 = DungeonAssaultScreen.createStatDifferenceIndicator(var6, param0.field_h.field_A, SpriteFrameSkin.field_d, QueuedBinaryServiceSubmission.field_i[0]);
        if (var10 != null) {
          incrementValue$0 = var5;
          var5++;
          param4[incrementValue$0] = var10;
        }
        var10Lifetime1 = DungeonAssaultScreen.createStatDifferenceIndicator(var7, param0.field_h.field_k, IntrusiveDequeCursor.field_c, QueuedBinaryServiceSubmission.field_i[1]);
        if (var10Lifetime1 != null) {
          incrementValue$1 = var5;
          var5++;
          param4[incrementValue$1] = var10Lifetime1;
        }
        var10Lifetime2 = DungeonAssaultScreen.createStatDifferenceIndicator(var8, param0.field_h.field_y, BufferedSocket.field_a, QueuedBinaryServiceSubmission.field_i[7]);
        if (var10Lifetime2 != null) {
          incrementValue$2 = var5;
          var5++;
          param4[incrementValue$2] = var10Lifetime2;
        }
        var10Lifetime3 = DungeonAssaultScreen.createStatDifferenceIndicator(var9, param0.field_h.field_r, WeightedLruCache.field_f, QueuedBinaryServiceSubmission.field_i[8]);
        if (var10Lifetime3 != null) {
          incrementValue$3 = var5;
          var5++;
          param4[incrementValue$3] = var10Lifetime3;
        }
        if (param2) {
          incrementValue$4 = var5;
          var5++;
          param4[incrementValue$4] = new StatusEffectIndicator(ClientSceneResources.field_c, QueuedBinaryServiceSubmission.field_i[6], 16744703);
        }
        if (param1) {
          var11 = param0.field_h.field_g;
          if (var11 != 2) {
            if (var11 == 1 ||
              var11 == 3) {
              incrementValue$5 = var5;
              var5++;
              param4[incrementValue$5] = new StatusEffectIndicator(InstructionsScreen.field_t, QueuedBinaryServiceSubmission.field_i[4], 16777215);
            }
          } else {
            incrementValue$6 = var5;
            var5++;
            param4[incrementValue$6] = new StatusEffectIndicator(DequeWidgetContainer.field_C, QueuedBinaryServiceSubmission.field_i[4], 16777215);
          }
        }
        return var5;
    }

    final static void drawRaiderPreview(int param0, int param1, Raider param2) {
        SoftwareRasterizer.fillRectangle(param0 - 4, param1 - 4, 120, 120, 0);
        ClientSecureRandomState.drawBeveledPanelBorder(4, 112, (byte) 108, param0, 112, DialogMessagePane.field_S, param1);
        if (param2 == null) {
          SoftwareRasterizer.fillRectangle(param0 + 2, param1 + 2, 108, 108, 0);
        } else {
          param2.field_b.drawAnimation(108, param1 + 2, (byte) 102, param0 + 2, 108);
          if (param2.field_i != null) {
            DungeonAssaultScreen.drawStatusIndicatorGrid(param0 + 112, param1 + 112, 7, param2.field_i, param2.field_i.length);
          }
        }
    }

    private final static void drawRightwardStatBar(int param0, int param1, int param2, int param3, int param4, RgbSprite param5, int param6, int param7) {
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        DungeonAssaultScreen.drawOuterPanelShadow(param0, param1, 16, 16, 128, 64, 2, 192);
        param5.drawOpaque(param0, param1);
        if (param3 > param4) {
          param3 = param4;
        }
        int var8 = 1 + param3 * (param2 - 1) / param4;
        ClientSocialListSupport.drawStatBarFrame(4, param0 + 26, param2, -104, param1 + 6);
        int var9 = param6 & 16711935;
        int var10 = param6 & 65280;
        int var11 = param7 & 16711935;
        int var12 = param7 & 65280;
        for (var13 = 0; var13 < var8; var13++) {
          var14 = (var13 << 8) / param2;
          var15 = 256 - var14;
          param6 = var9 * var15 + var11 * var14 & -16711936;
          param7 = var10 * var15 + var12 * var14 & 16711680;
          SoftwareRasterizer.drawVerticalLine(param0 + 26 + var13, param1 + 6, 4, (param6 | param7) >>> 8);
        }
    }

    private final static void drawLeftwardStatBarStack(int param0, int param1, RgbSprite[] param2, int[][] param3, int[] param4) {
        int var5 = 0;
        for (var5 = 0; var5 < param4.length; var5++) {
          DungeonAssaultScreen.drawLeftwardStatBar(param0, param1 + 16 * var5, 96, param4[var5], 10, param2[var5], param3[var5][0], param3[var5][1]);
        }
    }

    private final static void drawLeftwardStatBar(int param0, int param1, int param2, int param3, int param4, RgbSprite param5, int param6, int param7) {
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        DungeonAssaultScreen.drawOuterPanelShadow(param0 - 16, param1, 16, 16, 128, 64, 2, 192);
        param5.drawOpaque(param0 - 16, param1);
        if (param3 > param4) {
          param3 = param4;
        }
        int var8 = 1 + param3 * (param2 - 1) / param4;
        ClientSocialListSupport.drawStatBarFrame(4, param0 - 26 - param2, param2, -75, param1 + 6);
        int var9 = param6 & 16711935;
        int var10 = param6 & 65280;
        int var11 = param7 & 16711935;
        int var12 = param7 & 65280;
        for (var13 = 0; var13 < var8; var13++) {
          var14 = (var13 << 8) / param2;
          var15 = 256 - var14;
          param6 = var9 * var15 + var11 * var14 & -16711936;
          param7 = var10 * var15 + var12 * var14 & 16711680;
          SoftwareRasterizer.drawVerticalLine(param0 - 27 - var13, param1 + 6, 4, (param6 | param7) >>> 8);
        }
    }

    final static void applyScreenLighting() {
        int fieldTemp$0 = 0;
        int var0;
        int var1;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var17;
        int[] var21;
        int var14Lifetime1;
        var0 = 0;
        var21 = NormalMappedRenderTargetStack.field_d;
        var6 = -(field_c >> 16);
        var2 = -(field_n >> 16);
        var10 = -240;
        var11 = -320;
        fieldTemp$0 = field_d + 1;
        field_d = field_d + 1;
        var12 = fieldTemp$0 & 3;
        if (var12 == 1 ||
          var12 == 3) {
          var0 += 640;
          var6++;
        }
        if (var12 == 1 ||
          var12 == 2) {
          var0++;
          var2++;
        }
        var1 = 10000 + var6 * var6 + var2 * var2;
        var13 = 160 + (int)(64.0 * (1.0 + ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a)));
        if (var13 > 256) {
          var13 = 256;
        }
        while (var10 < 0) {
          var5 = var2;
          var3 = var1;
          var4 = var11;
          while (var4 < 0) {
            var7 = HorizontalScrollbar.integerSquareRoot(var3, false);
            var14 = var21[var0];
            var15 = (byte)(var14 >> 16);
            var16 = (byte)(var14 >> 8);
            var17 = (byte)var14;
            var8 = 64 + 5 * ((var5 * var15 + var6 * var16 + 100 * var17) * var7 * var13 >> 24);
            if (var8 < 64) {
              var8 = 64;
            }
            field_m[var0] = var8;
            var0 += 2;
            var4++;
            var3 = var3 + (var5 + 1 << 2);
            var5 += 2;
          }
          var10++;
          var1 = var1 + (var6 + 1 << 2);
          var6 += 2;
          var0 += 640;
        }
        var14Lifetime1 = 307200;
        DungeonAssaultScreen.applyPixelLighting(SoftwareRasterizer.field_b, field_m, 0, 0, 0, var14Lifetime1 - 1);
    }

    private final static void drawRightwardStatBarStack(int param0, int param1, RgbSprite[] param2, int[][] param3, int[] param4) {
        int var5 = 0;
        for (var5 = 0; var5 < param4.length; var5++) {
          DungeonAssaultScreen.drawRightwardStatBar(param0, param1 + 16 * var5, 96, param4[var5], 10, param2[var5], param3[var5][0], param3[var5][1]);
        }
    }

    final static void drawRaiderStatBars(int param0, int param1, Raider param2, int param3) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var4 = 0;
        if (param2 != null) {
          var4 = param2.field_e;
          var5 = param2.field_g;
          var6 = param2.field_f;
          var7 = param2.field_k;
          if ((param2.field_d & 1) != 0) {
            var5 = var5 << 1;
          }
          if ((param2.field_d & 2) != 0) {
            var7 = var7 << 1;
          }
          var7 = var7 - param3;
          if (var7 < 0) {
            var7 = 0;
          }
          DungeonAssaultScreen.drawRightwardStatBarStack(param0, param1, field_i, field_h, new int[]{var4, var5, var6, var7});
        } else {
          DungeonAssaultScreen.drawRightwardStatBarStack(param0, param1, field_i, field_h, new int[]{0, 0, 0, 0});
        }
    }

    final static void blendFilledRectangleWithStoredAlpha(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var10 = 0;
        int var11 = 0;
        int incrementValue$0 = 0;
        int var7;
        int var8;
        int var9;
        int var12;
        if (param0 < SoftwareRasterizer.field_j) {
          param2 = param2 - (SoftwareRasterizer.field_j - param0);
          param0 = SoftwareRasterizer.field_j;
        }
        if (param1 < SoftwareRasterizer.field_f) {
          param3 = param3 - (SoftwareRasterizer.field_f - param1);
          param1 = SoftwareRasterizer.field_f;
        }
        if (param0 + param2 > SoftwareRasterizer.field_h) {
          param2 = SoftwareRasterizer.field_h - param0;
        }
        if (param1 + param3 > SoftwareRasterizer.field_e) {
          param3 = SoftwareRasterizer.field_e - param1;
        }
        param4 = ((param4 & 16711935) * param5 >> 8 & 16711935) + ((param4 & 65280) * param5 >> 8 & 65280);
        param6 = param6 << 24;
        var7 = 256 - param5;
        var8 = SoftwareRasterizer.field_i - param2;
        var9 = param0 + param1 * SoftwareRasterizer.field_i;
        for (var10 = 0; var10 < param3; var10++) {
          for (var11 = -param2; var11 < 0; var11++) {
            var12 = SoftwareRasterizer.field_b[var9];
            var12 = ((var12 & 16711935) * var7 >> 8 & 16711935) + ((var12 & 65280) * var7 >> 8 & 65280);
            incrementValue$0 = var9;
            var9++;
            SoftwareRasterizer.field_b[incrementValue$0] = param6 | param4 + var12;
          }
          var9 = var9 + var8;
        }
    }

    final static void drawOuterPanelShadow(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var8 = 0;
        for (var8 = 0; var8 < param6; var8++) {
          DungeonAssaultScreen.blendRectangleOutlineWithStoredAlpha(param0 - 1 - var8, param1 - 1 - var8, param2 + 2 + 2 * var8, param3 + 2 + 2 * var8, 0, param4 - param5 * var8, param7);
        }
    }

    static {
        field_k = new StatusEffectIndicator[32];
        field_g = new int[][]{new int[]{16716800, 16756480}, new int[]{685312, 5826816}, new int[]{10449103, 12690143}, new int[]{8086330, 12428684}};
        field_h = new int[][]{new int[]{16716800, 16756480}, new int[]{685312, 5826816}, new int[]{2188106, 7054732}, new int[]{42962, 62200}};
    }
}
