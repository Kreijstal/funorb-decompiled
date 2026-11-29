/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuScreen {
    private int field_b;
    MenuSelectionInput field_a;
    private int field_h;
    static IndexedSprite[] field_d;
    static int[] field_k;
    static String[] field_f;
    private Torquing field_c;
    static boolean field_g;
    int field_i;
    private int field_j;
    private int field_e;

    private final void drawHighlightedRoundedPanel(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        SoftwareRasterizer.fillRoundedRectangle(param1, param7, param5, param4, 7, param0);
        SoftwareRasterizer.drawRoundedRectangleOutline(param1, param7, param5, param4, 7, param6);
        int var10 = 121 % ((-55 - param3) / 58);
        int[] var13 = new int[4];
        int[] var12 = var13;
        int[] var11 = var12;
        int[] var9 = var11;
        SoftwareRasterizer.saveClip(var13);
        SoftwareRasterizer.intersectClip(param1, param7, param5 + param1, param7 + 3);
        SoftwareRasterizer.drawRoundedRectangleOutline(param1, param7, param5, param4, 7, param2);
        SoftwareRasterizer.restoreClip(var13);
        SoftwareRasterizer.intersectClip(param1, param7, param1 + 3, param7 + param4);
        SoftwareRasterizer.drawRoundedRectangleOutline(param1, param7, param5, param4, 7, param2);
        SoftwareRasterizer.restoreClip(var13);
    }

    final void drawMenuOption(boolean param0, int param1, int param2, int param3) {
        int stackIn_3_0 = 0;
        int stackIn_19_0 = 0;
        int stackIn_22_0 = 0;
        int stackIn_27_0 = 0;
        PalettedBitmapFont stackIn_29_0;
        String stackIn_29_1;
        int stackIn_29_2;
        int stackIn_29_3;
        int stackIn_30_4;
        int stackIn_54_0 = 0;
        int stackIn_57_0 = 0;
        int stackIn_60_0 = 0;
        int stackIn_63_0 = 0;
        PalettedBitmapFont stackIn_65_0;
        String stackIn_65_1;
        int stackIn_65_2;
        int stackIn_65_3;
        int stackIn_66_4;
        PalettedBitmapFont stackIn_85_0;
        String stackIn_85_1;
        int stackIn_85_2;
        int stackIn_85_3;
        int stackIn_86_4 = 0;
        int stackIn_88_5;
        int stackIn_89_6 = 0;
        int stackIn_97_0 = 0;
        int stackIn_105_0 = 0;
        Sprite stackIn_130_0 = null;
        int stackIn_130_1 = 0;
        int stackIn_130_2 = 0;
        int stackIn_131_3 = 0;
        int stackIn_135_0 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        Sprite var14_ref_t = null;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        Sprite var17_ref_t = null;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        String var23 = null;
        String var24 = null;
        var22 = Torquing.field_u;
        var5 = this.getOptionLeft(param2, 1);
        var6 = var5 + this.getOptionRight((byte) -125, param2) >> 1;
        var7 = IntroAndMenuResources.field_c[this.field_h];
        var8 = ThemedButtonRenderer.field_q[this.field_h][param2];
        var23 = MandelbrotTextureOperation.field_u[var8];
        var9 = var23;
        var9 = var23;
        var24 = var23;
        var9 = var24;
        var9 = var24;
        var9 = var24;
        var10 = FullscreenStatusDialog.field_Q.stringWidth(MandelbrotTextureOperation.field_u[2]);
        var11 = FullscreenStatusDialog.field_Q.stringWidth(MandelbrotTextureOperation.field_u[13]);
        stackIn_3_0 = (var11 < var10) ? var10 : var11;
        var12 = stackIn_3_0;
        if (param3 != 0) {
          this.field_j = 99;
        }
        boolean decompiledFrameRemainder2 = true;
        boolean decompiledFrameRemainder1 = true;
        boolean decompiledFrameRemainder0 = true;
        var13 = var8;
        if ((var13 != 2 &&
          var13 != 13) &&
          (decompiledFrameRemainder0 = (var13 != 10)) &&
          (decompiledFrameRemainder1 = (var13 != 18 ||
          var22 != 0))) {
          if (var13 == 19 &&
            var22 == 0) {
            var13 = LevelWorldIndex.field_a[SliderScaleRenderer.field_j];
            stackIn_54_0 = (param0) ? 9 : 1;
            var14 = stackIn_54_0;
            stackIn_57_0 = (param0) ? 10 : 8;
            var15 = stackIn_57_0;
            if (~LevelWorldIndex.field_a.length == ~AchievementStateRequest.field_k) {
              stackIn_60_0 = LevelWorldIndex.field_a[-1 + AchievementStateRequest.field_k] + 1;
            } else {
              stackIn_60_0 = LevelWorldIndex.field_a[AchievementStateRequest.field_k];
            }
            var16 = stackIn_60_0;
            var17 = StandardContentDialog.field_ab[var13];
            var18 = TorquingTextResources.field_d[SliderScaleRenderer.field_j];
            if (var16 > var13) {
              stackIn_63_0 = var17;
            } else {
              stackIn_63_0 = TorquingTextResources.field_d[AchievementStateRequest.field_k];
            }
            var19 = stackIn_63_0;
            param1 = 157;
            stackIn_65_0 = FullscreenStatusDialog.field_Q;
            stackIn_65_1 = SecondaryNodeDeque.field_b;
            stackIn_65_2 = 104;
            stackIn_65_3 = 24 + param1;
            if (param0) {
              stackIn_66_4 = 9;
            } else {
              stackIn_66_4 = 1;
            }
            ((PalettedBitmapFont) (Object) stackIn_65_0).drawCentred(stackIn_65_1, stackIn_65_2, stackIn_65_3, stackIn_66_4, -1);
            var20 = 168;
            var21 = 0;
            while (true) {
              if (var21 >= var17) {
                return;
              }
              if (~var18 != ~var21) {
                if (this.field_a.field_k &&
                  var21 != var18 &&
                  var21 <= var19 &&
                  NoisePermutationEntry.field_t >= -3 + var20 &&
                  QuickChatParameterKind.field_e >= (-2 + param1) &&
                  NoisePermutationEntry.field_t < (FullscreenStatusDialog.field_N.charWidth((char)(49 + var21)) + (var20 + 3)) &&
                  QuickChatParameterKind.field_e < (24 + FullscreenStatusDialog.field_N.field_t + (param1 + 6))) {
                  this.drawHighlightedRoundedPanel(15000804, -3 + var20, 11184810, 82, 8 + (FullscreenStatusDialog.field_N.field_t + 24), 6 + FullscreenStatusDialog.field_N.charWidth((char)(var21 + 49)), 1052688, param1 - 2);
                } else if (~var21 != ~var18 &&
                  var21 <= var19) {
                  this.drawHighlightedRoundedPanel(14211288, -3 + var20, 8947848, 7, FullscreenStatusDialog.field_N.field_t + 24 + 8, 6 + FullscreenStatusDialog.field_N.charWidth((char)(49 + var21)), 8947848, -2 + param1);
                }
              } else {
                this.drawHighlightedRoundedPanel(10526880, var20 - 3, 1052688, -121, 8 + (24 + FullscreenStatusDialog.field_N.field_t), FullscreenStatusDialog.field_N.charWidth((char)(49 + var21)) + 6, 11184810, -2 + param1);
              }
              FullscreenStatusDialog.field_Q.field_O[8][1] = 16776960;
              stackIn_85_0 = FullscreenStatusDialog.field_Q;
              stackIn_85_1 = Integer.toString(var21 + 1);
              stackIn_85_2 = var20;
              stackIn_85_3 = 24 + param1;
              if (var21 != var18) {
                stackIn_86_4 = var14;
              } else {
                stackIn_86_4 = var15;
              }
              stackIn_88_5 = -1;
              if (var21 <= var19) {
                stackIn_89_6 = 256;
              } else {
                stackIn_89_6 = 64;
              }
              ((PalettedBitmapFont) (Object) stackIn_85_0).drawStringAlpha(stackIn_85_1, stackIn_85_2, stackIn_85_3, stackIn_86_4, stackIn_88_5, stackIn_89_6);
              var20 += 40;
              var21++;
            }
          }
          decompiledFrameRemainder2 = (var13 == 20);
          if (decompiledFrameRemainder2) {
            if (this.field_h == 3) {
              param1 = 307;
            }
            var13 = 320 - (MatchingFieldValidator.field_m.stringWidth(var24) >> 1);
            stackIn_97_0 = (40 < var7) ? 40 : var7;
            var14 = stackIn_97_0;
            var15 = 0;
            do {
              if (GrowableIntArray.field_d.length <= var15) {
                return;
              }
              var16 = 1;
              if (~var15 == ~DialWidgetRenderer.field_k) {
                if (!this.field_a.field_k &&
                  param0) {
                  stackIn_105_0 = 9;
                } else {
                  stackIn_105_0 = 6;
                }
                var16 = stackIn_105_0;
              }
              if (this.field_a.field_k &&
                param0 &&
                NoisePermutationEntry.field_t >= var13 &&
                param1 <= QuickChatParameterKind.field_e &&
                QuickChatParameterKind.field_e < (var14 + param1) &&
                NoisePermutationEntry.field_t < (MatchingFieldValidator.field_m.stringWidth(GrowableIntArray.field_d[var15]) + var13)) {
                var16 = 9;
              }
              var17 = MatchingFieldValidator.field_m.stringWidth(GrowableIntArray.field_d[var15]);
              FullscreenStatusDialog.field_Q.drawCentred(GrowableIntArray.field_d[var15], var13 + (var17 >> 1), param1 + MatchingFieldValidator.field_m.field_x, var16, -1);
              var13 = var13 + var17;
              if (2 != var15) {
                var17 = MatchingFieldValidator.field_m.stringWidth(" / ");
                FullscreenStatusDialog.field_Q.drawCentred(" / ", (var17 >> 1) + var13, MatchingFieldValidator.field_m.field_x + param1, 0, -1);
                var13 = var13 + var17;
              }
              var15++;
            } while (var22 == 0);
            return;
          }
        }
        if ((decompiledFrameRemainder2) &&
          (decompiledFrameRemainder1) &&
          (decompiledFrameRemainder0)) {
          var13 = -(var12 + 160 >> 1) + var6 + var12;
          if (var8 != 2) {
            stackIn_19_0 = VertexMesh.field_m;
          } else {
            stackIn_19_0 = MenuBackdropState.field_c;
          }
          var14 = stackIn_19_0;
          FullscreenFocusCanvas.drawVolumeSliderTrack(var13 + 3, (byte) -128, 14145495, 5 + param1, 14145495);
          SpriteState.drawVolumeSliderThumb(param1 + 5, 14145495, 126, var13 + 3 + var14, 14145495);
          FullscreenFocusCanvas.drawVolumeSliderTrack(var13 + 2, (byte) -126, 8947848, 4 + param1, 8947848);
          SpriteState.drawVolumeSliderThumb(param1 + 4, 8947848, 126, var14 + 2 + var13, 8947848);
          FullscreenFocusCanvas.drawVolumeSliderTrack(var13 + 1, (byte) -128, 6710886, 3 + param1, 6710886);
          SpriteState.drawVolumeSliderThumb(3 + param1, 6710886, param3 ^ 36, var13 + 1 + var14, 6710886);
          if (!param0) {
            stackIn_22_0 = FullscreenStatusDialog.field_Q.field_O[1][1];
          } else {
            stackIn_22_0 = FullscreenStatusDialog.field_Q.field_O[9][1];
          }
          var15 = stackIn_22_0;
          FullscreenFocusCanvas.drawVolumeSliderTrack(var13, (byte) -125, var15, param1 + 2, 0);
          SpriteState.drawVolumeSliderThumb(2 + param1, var15, 126, var13 + var14, 0);
          decompiledFrameRemainder2 = (var22 != 0);
        }
        if ((decompiledFrameRemainder2) &&
          (decompiledFrameRemainder1)) {
          var9 = var23 + ConstantColorTextureOperation.field_t[SceneMeshBatch.field_f];
          decompiledFrameRemainder2 = (var22 != 0);
        }
        if (decompiledFrameRemainder2) {
          var13 = LevelWorldIndex.field_a[SliderScaleRenderer.field_j];
          if (~AchievementStateRequest.field_k != ~LevelWorldIndex.field_a.length) {
            stackIn_27_0 = LevelWorldIndex.field_a[AchievementStateRequest.field_k];
          } else {
            stackIn_27_0 = 1 + LevelWorldIndex.field_a[-1 + AchievementStateRequest.field_k];
          }
          var14 = stackIn_27_0;
          stackIn_29_0 = FullscreenStatusDialog.field_Q;
          stackIn_29_1 = OutgoingPacketState.field_c;
          stackIn_29_2 = 104;
          stackIn_29_3 = 108;
          if (param0) {
            stackIn_30_4 = 9;
          } else {
            stackIn_30_4 = 1;
          }
          ((PalettedBitmapFont) (Object) stackIn_29_0).drawCentred(stackIn_29_1, stackIn_29_2, stackIn_29_3, stackIn_30_4, -1);
          var15 = 168;
          param1 = 72;
          var16 = 0;
          while (var16 < 8) {
            var17_ref_t = ArchiveLoadStage.field_b[var16];
            if (var22 != 0) {
              return;
            }
            if (var13 != var16) {
              if (!this.field_a.field_k ||
                var14 < var16 ||
                !(NoisePermutationEntry.field_t >= (var15 - 3)) ||
                !((-3 + param1) <= QuickChatParameterKind.field_e) ||
                !(NoisePermutationEntry.field_t < (var15 + var17_ref_t.field_s + 3)) ||
                !(3 + (var17_ref_t.field_u + param1) > QuickChatParameterKind.field_e)) {
                if (var14 >= var16) {
                  this.drawHighlightedRoundedPanel(14211288, var15 - 3, 8947848, 111, var17_ref_t.field_u + 6, 6 + var17_ref_t.field_s, 8947848, -3 + param1);
                  ArchiveLoadStage.field_b[var16 + 8].draw(var15, param1);
                } else {
                  var17_ref_t.drawWithOpacity(var15, param1, 96);
                }
              } else {
                this.drawHighlightedRoundedPanel(15000804, -3 + var15, 11184810, param3 + 72, var17_ref_t.field_u + 6, 6 + var17_ref_t.field_s, 1052688, -3 + param1);
                ArchiveLoadStage.field_b[var16 + 16].draw(var15, param1);
              }
            } else {
              this.drawHighlightedRoundedPanel(10526880, var15 - 3, 1052688, -123, 6 + var17_ref_t.field_u, var17_ref_t.field_s + 6, 11184810, -3 + param1);
              ArchiveLoadStage.field_b[24 + var16].draw(var15, param1);
            }
            var15 = var15 + (var17_ref_t.field_s + 10);
            var16++;
          }
          FullscreenStatusDialog.field_Q.drawCentred(Js5Transport.field_n[var13], 314, 123 + MatchingFieldValidator.field_m.field_x, 0, -1);
          return;
        }
        if (this.field_h == 9) {
          param1 = param1 - (var7 << 1);
        }
        var13 = var5;
        if (3 == this.field_h &&
          var8 == 14) {
          param1 = 205;
          var6 = 320;
          var13 = 156;
        }
        if (2 == var8 ||
          var8 == 13) {
          var6 = var6 - (160 + var12 >> 1);
          var6 = var6 + (var12 >> 1);
        }
        boolean decompiledSharedTail0 = (var9 != null);
        if (!decompiledSharedTail0) {
          var14_ref_t = MeshTextureMappingSupport.field_a[Model.field_p[var8]];
          stackIn_130_0 = var14_ref_t;
          stackIn_130_1 = var13;
          stackIn_130_2 = param1;
          if (!param0) {
            stackIn_131_3 = FullscreenStatusDialog.field_Q.field_O[1][1];
          } else {
            stackIn_131_3 = FullscreenStatusDialog.field_Q.field_O[9][1];
          }
          ((Sprite) (Object) stackIn_130_0).drawGrayModulated(stackIn_130_1, stackIn_130_2, stackIn_131_3);
          decompiledSharedTail0 = (var22 != 0);
        }
        if (decompiledSharedTail0) {
          stackIn_135_0 = (param0) ? 9 : 1;
          var14 = stackIn_135_0;
          FullscreenStatusDialog.field_Q.drawCentred(var9, var6, param1 + 24, var14, -1);
        }
    }

    final int getOptionTop(int param0, int param1) {
        if (param0 != 23) {
          field_f = (String[]) null;
        }
        if (ThemedButtonRenderer.field_x[this.field_h]) {
          return EmailValidationError.field_b[this.field_h];
        }
        return CheckboxWidget.field_C[this.field_h] + IntroAndMenuResources.field_c[this.field_h] * param1;
    }

    private final int findOptionAt(int param0, int param1, int param2) {
        int stackIn_104_0 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13_int = 0;
        Sprite var13 = null;
        int var14 = 0;
        int var15 = 0;
        String var16 = null;
        String var17 = null;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13_intLifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        int var9Lifetime2;
        int var9Lifetime3;
        int var9Lifetime4;
        int var10Lifetime2;
        int var10Lifetime3;
        int var10Lifetime4;
        int var8Lifetime1Lifetime1;
        var15 = Torquing.field_u;
        if (param1 <= 77) {
          this.field_j = -33;
        }
        boolean decompiledFrameCompleted1 = true;
        boolean decompiledFrameCompleted0 = true;
        boolean decompiledFrameRemainder0 = true;
        var4 = EmailValidationError.field_b[this.field_h];
        var5 = EmailAvailabilityRequest.field_e[this.field_h];
        var6 = CheckboxWidget.field_C[this.field_h];
        var7 = IntroAndMenuResources.field_c[this.field_h];
        if (this.field_h != 2) {
          if (this.field_h == 3 &&
            116 <= param0 &&
            param0 < 525) {
            if ((UnderlinedTextRenderer.isGuestSession((byte) 102)) &&
              (decompiledFrameRemainder0 = !(param2 < 205)) &&
              (decompiledFrameRemainder0 = !(param2 >= 245))) {
              return 2;
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameRemainder0 = !(param2 < 307)) &&
              (decompiledFrameRemainder0 = !(param2 >= 347))) {
              return 2;
            }
          }
          if (decompiledFrameRemainder0) {
            if ((9 != this.field_h) &&
              (decompiledFrameRemainder0 = (this.field_h == 6 ||
              this.field_h == 8 ||
              7 == this.field_h ||
              10 == this.field_h))) {
              if (param2 < var6) {
                return -1;
              }
              var8 = (param2 - var6) / var7;
              if (this.field_a.field_i <= var8) {
                return -1;
              }
              if (40 < var7 &&
                var7 * var8 + var6 + 40 < param2) {
                return -1;
              }
              var9 = var5 + var4 >> 1;
              var10 = ThemedButtonRenderer.field_q[this.field_h][var8];
              var11 = MatchingFieldValidator.field_m.stringWidth(MandelbrotTextureOperation.field_u[var10]);
              if ((var9 - (var11 >> 1)) <= param0 &&
                param0 < (var9 + (var11 >> 1))) {
                return var8;
              }
              return -1;
            }
            if (decompiledFrameRemainder0) {
              boolean decompiledFrameCompleted2 = true;
              if (69 <= param2 &&
                param2 < 3 + (72 + ArchiveLoadStage.field_b[0].field_u)) {
                var8Lifetime2 = 165;
                var9Lifetime2 = 6 + var8Lifetime2;
                var10Lifetime2 = 0;
                while (8 > var10Lifetime2) {
                  var9Lifetime2 = var9Lifetime2 + (10 + ArchiveLoadStage.field_b[var10Lifetime2].field_s);
                  var10Lifetime2++;
                  if (var15 != 0) {
                    decompiledFrameCompleted2 = false;
                    break;
                  }
                }
                if ((decompiledFrameCompleted2) &&
                  (var8Lifetime2 <= param0 &&
                  var9Lifetime2 > param0)) {
                  return 0;
                }
              }
              if (155 <= param2 &&
                6 + (FullscreenStatusDialog.field_N.field_t + 181) > param2) {
                var8Lifetime3 = LevelWorldIndex.field_a[SliderScaleRenderer.field_j];
                var9Lifetime3 = StandardContentDialog.field_ab[var8Lifetime3];
                var10Lifetime3 = 165;
                var11Lifetime1 = 6 + FullscreenStatusDialog.field_N.charWidth((char)(var9Lifetime3 + 48)) + ((-1 + var9Lifetime3) * 40 + var10Lifetime3);
                if (param0 >= var10Lifetime3 &&
                  param0 < var11Lifetime1) {
                  return 1;
                }
              }
              var8Lifetime4 = var6;
              var9Lifetime4 = 2;
              while (ThemedButtonRenderer.field_q[this.field_h].length > var9Lifetime4) {
                var10Lifetime4 = ThemedButtonRenderer.field_q[this.field_h][var9Lifetime4];
                var16 = MandelbrotTextureOperation.field_u[var10Lifetime4];
                var12 = FullscreenStatusDialog.field_N.stringWidth(var16);
                var13_int = param0 - (-(var12 >> 1) + 164) - (var4 - 2);
                var14 = -var8Lifetime4 - (-2 - param2);
                stackIn_104_0 = ~var13_int;
                if (var15 != 0) {
                  decompiledFrameCompleted1 = false;
                  break;
                }
                if (stackIn_104_0 <= -1 &&
                  var14 >= 0 &&
                  var13_int < var12 + 6 &&
                  24 + (FullscreenStatusDialog.field_N.field_t + 8) > var14) {
                  return var9Lifetime4;
                }
                var8Lifetime4 = var8Lifetime4 + var7;
                var9Lifetime4++;
              }
              if (decompiledFrameCompleted1) {
                return -1;
              }
            }
          }
        }
        if ((decompiledFrameRemainder0) && (decompiledFrameCompleted1) && (param2 > -8 + AppletHostSupport.field_c &&
          param2 < MatchingFieldValidator.field_m.field_x + AppletHostSupport.field_c + 8)) {
          if ((InvertTextureOperation.field_v - 8) < param0 &&
            InvertTextureOperation.field_v + FullscreenStatusDialog.field_N.charWidth('<') > param0) {
            return -1;
          }
          if (param0 > (ClientMusicState.field_f - 8) &&
            ClientMusicState.field_f + FullscreenStatusDialog.field_N.charWidth('>') > param0) {
            return -1;
          }
        }
        if (decompiledFrameCompleted1) {
          if (!ThemedButtonRenderer.field_x[this.field_h]) {
            if (param0 >= var4 &&
              param0 < var5) {
              if (param2 < var6) {
                return -1;
              }
              var8Lifetime1 = (-var6 + param2) / var7;
              if (this.field_a.field_i <= var8Lifetime1) {
                return -1;
              }
              if (var7 > 40 &&
                param2 > 40 + (var7 * var8Lifetime1 + var6)) {
                var8Lifetime1 = -1;
              }
              return var8Lifetime1;
            }
            return -1;
          }
          if (var4 <= param2 &&
            param2 < var5) {
            var8Lifetime1Lifetime1 = var6;
            var9Lifetime1 = 0;
            while (var9Lifetime1 < this.field_a.field_i) {
              var10Lifetime1 = ThemedButtonRenderer.field_q[this.field_h][var9Lifetime1];
              stackIn_104_0 = 3;
              if (var15 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_104_0 != this.field_h ||
                var10Lifetime1 != 14 ||
                var15 != 0) {
                var17 = MandelbrotTextureOperation.field_u[var10Lifetime1];
                if (this.isMenuOptionEnabled(4, var9Lifetime1)) {
                  if (var17 != null) {
                    var12Lifetime1 = var8Lifetime1Lifetime1 + (var7 >> 1);
                    var13_intLifetime1 = MatchingFieldValidator.field_m.stringWidth(var17);
                    if ((-(var13_intLifetime1 >> 1) + var12Lifetime1) <= param0 &&
                      (var13_intLifetime1 >> 1) + var12Lifetime1 > param0) {
                      return var9Lifetime1;
                    }
                  } else {
                    var12Lifetime1 = Model.field_p[ThemedButtonRenderer.field_q[this.field_h][var9Lifetime1]];
                    var13 = MeshTextureMappingSupport.field_a[var12Lifetime1];
                    if (param0 < (var8Lifetime1Lifetime1 + var13.field_v)) {
                      return -1;
                    }
                    if ((var13.field_v + var8Lifetime1Lifetime1 + var13.field_s) >= param0) {
                      return var9Lifetime1;
                    }
                  }
                }
                var8Lifetime1Lifetime1 = var8Lifetime1Lifetime1 + var7;
              }
              var9Lifetime1++;
            }
            if (decompiledFrameCompleted0) {
              return -1;
            }
          }
          if (decompiledFrameCompleted0) {
            return -1;
          }
        }
        return stackIn_104_0;
    }

    final static VertexMesh decodePackedVertexMesh(int param0, IsaacPacketBuffer param1) {
        int stackIn_19_0 = 0;
        int stackIn_19_1 = 0;
        VertexMesh stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        VertexMesh var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = Torquing.field_u;
        try {
          var2_int = param1.readBits(8, 62);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          var3 = IsaacPacketBuffer.readBooleanBit(param1, -47) ? 1 : 0;
          var4 = IsaacPacketBuffer.readBooleanBit(param1, -44) ? 1 : 0;
          var5 = new VertexMesh();
          var5.vertexCount = (short)param1.readBits(16, param0 ^ -191);
          var5.vertexX = SocketJs5Transport.readPackedShortArray(param1, 0, var5.vertexX, 16);
          var5.vertexY = SocketJs5Transport.readPackedShortArray(param1, 0, var5.vertexY, 16);
          var5.vertexZ = SocketJs5Transport.readPackedShortArray(param1, 0, var5.vertexZ, 16);
          var5.field_R = (short)param1.readBits(16, -85);
          var5.field_G = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_G, 16);
          var5.field_r = SocketJs5Transport.readPackedShortArray(param1, param0 ^ param0, var5.field_r, 16);
          var5.field_I = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_I, 16);
          if (var3 != 0) {
            var5.field_C = (short)param1.readBits(16, -105);
            var5.field_q = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_q, 16);
            var5.field_P = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_P, 16);
            var5.field_a = SocketJs5Transport.readPackedShortArray(param1, param0 - 255, var5.field_a, 16);
            var5.field_O = SocketJs5Transport.readPackedShortArray(param1, param0 - 255, var5.field_O, 16);
            var5.field_J = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_J, 16);
            var5.field_F = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_F, 16);
          }
          if (var4 != 0) {
            param1.readBits(16, 72);
            var5.field_t = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_t, 16);
            var5.field_s = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_s, 16);
            var5.field_z = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_z, 16);
            var5.field_E = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_E, 16);
            var5.field_b = SocketJs5Transport.readPackedShortArray(param1, param0 ^ 255, var5.field_b, 16);
          }
          if (IsaacPacketBuffer.readBooleanBit(param1, -76)) {
            var5.field_c = SocketJs5Transport.readPackedShortArray(param1, 0, var5.field_c, 16);
          }
          if (IsaacPacketBuffer.readBooleanBit(param1, -95)) {
            var5.field_i = LoginPanel.readPackedByteArray(112, 16, var5.field_i, param1);
            var6 = 0;
            var7 = 0;
            while (true) {
              if (var7 < var5.field_i.length) {
                stackIn_19_0 = ~var6;
                stackIn_19_1 = ~(255 & var5.field_i[var7]);
                if (var8 == 0) {
                  if (stackIn_19_0 > stackIn_19_1) {
                    var6 = var5.field_i[var7] & 255;
                  }
                  var7++;
                  continue;
                }
              } else {
                stackIn_19_0 = ~var6;
                stackIn_19_1 = -1;
              }
              if (stackIn_19_0 != stackIn_19_1) {
                var5.field_M = (byte)(var6 + 1);
                if (var8 == 0) {
                  break;
                }
              }
              var5.field_i = null;
              break;
            }
          }
          stackIn_24_0 = var5;
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("mh.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    private final int getOptionLeft(int param0, int param1) {
        int discarded$0 = 0;
        if (param1 != 1) {
          discarded$0 = this.getOptionRight((byte) -37, -11);
        }
        if (ThemedButtonRenderer.field_x[this.field_h]) {
          return CheckboxWidget.field_C[this.field_h] + IntroAndMenuResources.field_c[this.field_h] * param0;
        }
        return EmailValidationError.field_b[this.field_h];
    }

    final void initializeMenuScreen(byte param0, boolean param1) {
        if (param0 <= 80) {
          this.field_j = -80;
        }
        int var3 = 0;
        if (this.field_h == 0 &&
          -1 != this.field_a.field_g) {
          var3 = this.field_a.field_g;
        }
        if (this.field_h == 1 &&
          this.field_a.field_g != -1 &&
          NineSliceSprite.field_c != -1) {
          var3 = this.field_a.field_g;
        }
        if (this.field_h == 4) {
          var3 = 2;
        }
        if (this.field_h != 11) {
          this.field_a.initializeSelection(this.findOptionAt(NoisePermutationEntry.field_t, 126, QuickChatParameterKind.field_e), (byte) 83, param1, var3);
        }
        this.field_i = 0;
        this.field_e = -1;
    }

    private final void activateOptionAtIndex(int param0, byte param1, boolean param2) {
        this.dispatchMenuAction(ThemedButtonRenderer.field_q[this.field_h][param0], param2, -73, false);
        if (param1 < 77) {
          this.drawHighlightedRoundedPanel(-36, 41, 69, 35, -99, 97, 24, 76);
        }
    }

    private final Sprite renderLevelPreview(int param0, int param1) {
        Sprite var3 = null;
        int[] var3_array = null;
        int var4 = 0;
        int var5 = 0;
        Sprite var6 = null;
        Level var7 = null;
        SceneMeshBatch var8 = null;
        Model[] var9_ref_kh__ = null;
        int var9 = 0;
        int var10 = 0;
        Model var11_ref_kh = null;
        int var11 = 0;
        int var12 = 0;
        int var14 = 0;
        LevelObject var15 = null;
        int var16 = 0;
        int[] var17 = null;
        TriangleShadowMask[] var18 = null;
        TriangleShadowMask var19 = null;
        LevelObject[] var20 = null;
        int[] var21 = null;
        int[] var22 = null;
        var16 = Torquing.field_u;
        var3 = (Sprite) (ProceduralTextureArchive.field_a.beginBackward(0));
        while (var3 != null) {
          if (~(-var3.field_t + var3.field_u) == ~param1) {
            var3.unlink(0);
            ProceduralTextureArchive.field_a.addLast((byte) 68, var3);
            return var3;
          }
          var3 = (Sprite) (ProceduralTextureArchive.field_a.nextBackward(-24059));
          if (var16 == 0) {
            continue;
          }
          break;
        }
        var22 = SoftwareRasterizer.field_e;
        var21 = var22;
        var17 = var21;
        var3_array = var17;
        var4 = SoftwareRasterizer.field_j;
        var5 = SoftwareRasterizer.field_d;
        var6 = new Sprite(160, 120);
        var6.bindAsRenderTarget();
        var7 = ContactCandidateSupport.field_f[param1];
        var8 = ResizableModalDialog.field_L.initializeLevelScene(-58, var7);
        var9_ref_kh__ = MouseWheelInput.field_c;
        var10 = 0;
        while (var10 < var9_ref_kh__.length) {
          var11_ref_kh = var9_ref_kh__[var10];
          if (var11_ref_kh != null) {
            var8.updateTransformedMeshVertices(var11_ref_kh, ValidationStatusIcon.field_D);
          }
          var10++;
          if (var16 == 0) {
            continue;
          }
          break;
        }
        var9 = 0;
        do {
          if (!(var8.field_y > var9)) {
            IntArrayReadRequest.field_j = var7.getViewPresetIndex(false);
            VectorMath3D.buildFixedPointRotation(HuffmanDecoder.field_a, AccountNameAvailabilityValidator.field_m[IntArrayReadRequest.field_j]);
            ResizableModalDialog.field_L.copyPositionTo(true, HuffmanDecoder.field_a);
            var9 = ArchiveLoadProgress.field_j[IntArrayReadRequest.field_j][0];
            var10 = ArchiveLoadProgress.field_j[IntArrayReadRequest.field_j][1];
            break;
          }
          var8.lightMeshSlotIfNeeded(var9, 80, 1365, -1, -12, 12);
          var9++;
        } while (var16 == 0);
        var11 = ArchiveLoadProgress.field_j[IntArrayReadRequest.field_j][2];
        HuffmanDecoder.field_a[1] = HuffmanDecoder.field_a[1] + (HuffmanDecoder.field_a[10] * var11 + (HuffmanDecoder.field_a[7] * var10 + var9 * HuffmanDecoder.field_a[4]) >> 16);
        HuffmanDecoder.field_a[0] = HuffmanDecoder.field_a[0] + (HuffmanDecoder.field_a[9] * var11 + HuffmanDecoder.field_a[3] * var9 + HuffmanDecoder.field_a[6] * var10 >> 16);
        HuffmanDecoder.field_a[2] = HuffmanDecoder.field_a[2] + (HuffmanDecoder.field_a[11] * var11 + (var10 * HuffmanDecoder.field_a[8] + var9 * HuffmanDecoder.field_a[5]) >> 16);
        HuffmanDecoder.field_a[10] = HuffmanDecoder.field_a[10] << 2;
        HuffmanDecoder.field_a[11] = HuffmanDecoder.field_a[11] << 2;
        HuffmanDecoder.field_a[9] = HuffmanDecoder.field_a[9] << 2;
        ResizableModalDialog.field_L.refreshShadowCasterShape(1);
        SoftwareRasterizer.setClip(0, 0, 160, 120);
        var12 = LevelWorldIndex.field_a[param1];
        if (var7.getViewPresetIndex(false) != 1 ||
          ChatMessage.field_h[var12] == null) {
          UiWidget.field_r[var12].drawScaled(0, 0, 160, 120);
          if (var16 != 0) {
            ChatMessage.field_h[var12].drawScaled(0, 0, 160, 120);
          }
        } else {
          ChatMessage.field_h[var12].drawScaled(0, 0, 160, 120);
        }
        TriangleRasterizer.setClip(0, 0, 160, 120);
        var8.renderScene(HuffmanDecoder.field_a);
        if (var7.field_k != null) {
          var18 = var7.field_k;
          var14 = 0;
          while (var18.length > var14) {
            var19 = var18[var14];
            if (var19 != null) {
              var19.releaseShadedTexture((byte) 62);
            }
            var14++;
            if (var16 == 0) {
              continue;
            }
            break;
          }
        }
        var20 = var7.field_q;
        var14 = 0;
        do {
          if (var20.length <= var14) {
            if (ProceduralTextureArchive.field_a.size(false) > 2) {
              ProceduralTextureArchive.field_a.removeFirst((byte) 108);
            }
            var6.field_u = param1 + var6.field_t;
            ProceduralTextureArchive.field_a.addLast((byte) 68, var6);
            SoftwareRasterizer.setRasterBuffer(var22, var4, var5);
            SoftwareRasterizer.resetClip();
            TriangleRasterizer.setClip(0, 0, param0, 480);
            break;
          }
          var15 = var20[var14];
          var15.field_c = -1;
          var15.field_h = null;
          var14++;
        } while (var16 == 0);
        return var6;
    }

    private final void handleMenuPointerInput(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_27_0 = 0;
        int stackIn_39_0 = 0;
        int stackIn_39_1 = 0;
        int stackIn_43_0 = 0;
        int stackIn_55_0 = 0;
        int stackIn_55_1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        boolean decompiledFrameCompleted0 = true;
        boolean decompiledFrameRemainder0 = true;
        var9 = Torquing.field_u;
        if ((this.field_h == 2 ||
          this.field_h == 3) &&
          (decompiledFrameRemainder0 = (1 == DualLinkNode.field_o)) &&
          (decompiledFrameRemainder0 = !(IntrusiveDequeCursor.field_c <= -8 + AppletHostSupport.field_c)) &&
          (decompiledFrameRemainder0 = !((8 + (MatchingFieldValidator.field_m.field_x + AppletHostSupport.field_c)) <= IntrusiveDequeCursor.field_c))) {
          if ((!((-8 + InvertTextureOperation.field_v) < NormalMapTextureOperation.field_s) ||
            !(NormalMapTextureOperation.field_s < (InvertTextureOperation.field_v + FullscreenStatusDialog.field_N.charWidth('<')))) &&
            (decompiledFrameRemainder0 = !(-8 + ClientMusicState.field_f >= NormalMapTextureOperation.field_s)) &&
            (decompiledFrameRemainder0 = !(NormalMapTextureOperation.field_s >= (ClientMusicState.field_f + FullscreenStatusDialog.field_N.charWidth('>'))))) {
            fieldTemp$0 = DialWidgetRenderer.field_k + 1;
            DialWidgetRenderer.field_k = DialWidgetRenderer.field_k + 1;
            if (fieldTemp$0 == 3) {
              DialWidgetRenderer.field_k = 0;
            }
            DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
            decompiledFrameRemainder0 = (var9 != 0);
          }
          if (decompiledFrameRemainder0) {
            fieldTemp$1 = DialWidgetRenderer.field_k - 1;
            DialWidgetRenderer.field_k = DialWidgetRenderer.field_k - 1;
            if (fieldTemp$1 < 0) {
              DialWidgetRenderer.field_k = 2;
            }
            DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
            decompiledFrameRemainder0 = (var9 != 0);
          }
        }
        if ((decompiledFrameRemainder0) && (this.field_h == 9 &&
          0 != DualLinkNode.field_o)) {
          if (AchievementStateRequest.field_k != LevelWorldIndex.field_a.length) {
            stackIn_27_0 = LevelWorldIndex.field_a[AchievementStateRequest.field_k];
          } else {
            stackIn_27_0 = LevelWorldIndex.field_a[-1 + AchievementStateRequest.field_k];
          }
          boolean decompiledFrameCompleted1 = true;
          var2 = stackIn_27_0;
          var3 = 72;
          if (IntrusiveDequeCursor.field_c >= var3 &&
            IntrusiveDequeCursor.field_c < (var3 + ArchiveLoadStage.field_b[0].field_u)) {
            var4 = 168;
            var5 = 0;
            while (var2 >= var5) {
              stackIn_39_0 = ~NormalMapTextureOperation.field_s;
              stackIn_39_1 = ~var4;
              if (var9 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
              if (stackIn_39_0 <= stackIn_39_1 &&
                NormalMapTextureOperation.field_s < (ArchiveLoadStage.field_b[var5].field_s + var4) &&
                var5 != LevelWorldIndex.field_a[SliderScaleRenderer.field_j]) {
                SliderScaleRenderer.field_j = ClientRasterState.field_c[var5];
                break;
              }
              var4 = var4 + (ArchiveLoadStage.field_b[var5].field_s + 10);
              var5++;
            }
          }
          if (decompiledFrameCompleted1) {
            var4Lifetime1 = LevelWorldIndex.field_a[SliderScaleRenderer.field_j];
            var5 = StandardContentDialog.field_ab[var4Lifetime1];
            stackIn_39_0 = var2;
            stackIn_39_1 = var4Lifetime1;
          }
          if (stackIn_39_0 <= stackIn_39_1 &&
            AchievementStateRequest.field_k != LevelWorldIndex.field_a.length) {
            stackIn_43_0 = TorquingTextResources.field_d[AchievementStateRequest.field_k];
          } else {
            stackIn_43_0 = var5;
          }
          var6 = stackIn_43_0;
          var3Lifetime1 = 157;
          if (IntrusiveDequeCursor.field_c >= var3Lifetime1 &&
            IntrusiveDequeCursor.field_c < FullscreenStatusDialog.field_N.field_t + var3Lifetime1 + FullscreenStatusDialog.field_N.field_x + 6) {
            var7 = 168;
            var8 = 0;
            while (var8 <= var6) {
              stackIn_55_0 = NormalMapTextureOperation.field_s;
              stackIn_55_1 = var7 - 3;
              if (var9 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_55_0 >= stackIn_55_1 &&
                NormalMapTextureOperation.field_s < var7 + FullscreenStatusDialog.field_N.charWidth((char)(var8 + 49)) + 3) {
                SliderScaleRenderer.field_j = SliderScaleRenderer.field_j + (-TorquingTextResources.field_d[SliderScaleRenderer.field_j] + var8);
                break;
              }
              var7 += 40;
              var8++;
            }
          }
        }
        if (decompiledFrameCompleted0) {
          stackIn_55_0 = 0;
          stackIn_55_1 = DualLinkNode.field_o;
        }
        if (stackIn_55_0 != stackIn_55_1) {
          this.field_j = NormalMapTextureOperation.field_s;
          this.field_b = IntrusiveDequeCursor.field_c;
        }
        this.field_a.updatePointerSelection(true, this.findOptionAt(NoisePermutationEntry.field_t, 88, QuickChatParameterKind.field_e), this.findOptionAt(NormalMapTextureOperation.field_s, 126, IntrusiveDequeCursor.field_c));
        if (param0 != 60) {
          return;
        }
        if (this.field_a.field_g != -1) {
          this.activateOptionAtIndex(this.mapSelectionToOptionIndex(118, this.field_a.field_g), (byte) 96, true);
        }
    }

    final void updateMenuScreen(boolean param0, int param1) {
        Torquing stackIn_38_0;
        boolean stackIn_38_1;
        int stackIn_38_2;
        int stackIn_38_3;
        boolean stackIn_39_4 = false;
        int stackIn_59_0 = 0;
        int stackIn_59_1 = 0;
        int stackIn_71_0 = 0;
        int stackIn_71_1 = 0;
        int stackIn_81_0 = 0;
        int stackIn_81_1 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Sprite var6_ref_t = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = Torquing.field_u;
        if (this.field_h != 1 &&
          this.field_h != 5) {
          if (this.field_h == 0) {
            StripedProgressWidget.field_F = 0;
            if (var8 != 0) {
              StripedProgressWidget.field_F = -1 + FixedPointTrigSupport.field_b.field_q;
            }
          }
        } else {
          StripedProgressWidget.field_F = -1 + FixedPointTrigSupport.field_b.field_q;
        }
        RotationQuaternion.tickQueuedNotifications(param1 ^ param1);
        if (11 == this.field_h) {
          var3 = HslAdjustTextureOperation.updateMembershipSlides(-457010900, param0);
          switch (var3) {
            default:
              break;
            case 2:
              this.dispatchMenuAction(1, true, -54, true);
              if (var8 == 0) {
                break;
              }
            case 1:
              this.dispatchMenuAction(1, false, param1 + 22924, true);
              if (var8 == 0) {
                break;
              }
            case 3:
              this.dispatchMenuAction(24, true, 95, true);
              break;
          }
        }
        if (RichTextLayout.field_m >= 0) {
          if (!(RichTextLayout.field_m <= 0)) {
            RichTextLayout.field_m = RichTextLayout.field_m - 5;
            if (!(0 <= RichTextLayout.field_m)) {
              RichTextLayout.field_m = 0;
              if (var8 != 0) {
                RichTextLayout.field_m = RichTextLayout.field_m + 5;
                if (RichTextLayout.field_m > 0) {
                  RichTextLayout.field_m = 0;
                }
              }
            }
          }
        } else {
          RichTextLayout.field_m = RichTextLayout.field_m + 5;
          if (RichTextLayout.field_m > 0) {
            RichTextLayout.field_m = 0;
          }
        }
        boolean decompiledFrameRemainder0 = true;
        if (5 != this.field_h) {
          if (this.field_i == 0 && (3 == this.field_h ||
            this.field_h == 2)) {
            ClientMusicState.field_f = -2147483648;
            InvertTextureOperation.field_v = -2147483648;
            AppletHostSupport.field_c = -2147483648;
            decompiledFrameRemainder0 = (var8 == 0);
          }
          if (decompiledFrameRemainder0) {
            boolean decompiledFrameCompleted2 = true;
            if (this.field_h != 11) {
              while (NanoFrameTimer.pollKeyEvent((byte) -13)) {
                stackIn_59_0 = 13;
                stackIn_59_1 = UsernameLoginCredentials.field_f;
                if (var8 != 0) {
                  decompiledFrameCompleted2 = false;
                  break;
                }
                if (stackIn_59_0 == stackIn_59_1) {
                  if (this.field_h == 1) {
                    this.dispatchMenuAction(4, false, 71, true);
                    continue;
                  }
                  if (3 != this.field_h) {
                    if (0 == this.field_h) {
                      continue;
                    }
                    if (this.field_h == 5) {
                      continue;
                    }
                    if (this.field_h == 7) {
                      continue;
                    }
                    if (this.field_h == 11) {
                      continue;
                    }
                    this.dispatchMenuAction(12, false, -126, true);
                    continue;
                  }
                  this.dispatchMenuAction(8, false, -84, true);
                  continue;
                }
                this.handleMenuKeyInput((byte) 79);
              }
              if (decompiledFrameCompleted2) {
                this.handleMenuPointerInput(60);
              }
            }
            if (decompiledFrameCompleted2) {
              stackIn_59_0 = ~this.field_h;
              stackIn_59_1 = -10;
            }
            if (stackIn_59_0 == stackIn_59_1 &&
              this.field_a.field_k) {
              boolean decompiledFrameCompleted1 = true;
              var3 = -1;
              if (69 <= QuickChatParameterKind.field_e &&
                (ArchiveLoadStage.field_b[0].field_u + 75) > QuickChatParameterKind.field_e) {
                var4 = 168;
                var5 = 0;
                while (var5 < 8) {
                  var6_ref_t = ArchiveLoadStage.field_b[var5];
                  stackIn_71_0 = var4 - 3;
                  stackIn_71_1 = NoisePermutationEntry.field_t;
                  if (var8 != 0) {
                    decompiledFrameCompleted1 = false;
                    break;
                  }
                  if (stackIn_71_0 <= stackIn_71_1 &&
                    NoisePermutationEntry.field_t < 3 + var6_ref_t.field_s + var4) {
                    var3 = var5;
                  }
                  var4 = var4 + (10 + var6_ref_t.field_s);
                  var5++;
                }
              }
              if (decompiledFrameCompleted1) {
                stackIn_71_0 = -156;
                stackIn_71_1 = ~QuickChatParameterKind.field_e;
              }
              boolean decompiledFrameCompleted0 = true;
              if (stackIn_71_0 >= stackIn_71_1 &&
                6 + (FullscreenStatusDialog.field_N.field_t + 157 + FullscreenStatusDialog.field_N.field_x) > QuickChatParameterKind.field_e) {
                var4 = LevelWorldIndex.field_a[SliderScaleRenderer.field_j];
                var5 = StandardContentDialog.field_ab[var4];
                var6 = 168;
                var7 = 0;
                while (var5 > var7) {
                  stackIn_81_0 = ~NoisePermutationEntry.field_t;
                  stackIn_81_1 = ~(var6 - 3);
                  if (var8 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                  if (stackIn_81_0 <= stackIn_81_1 &&
                    NoisePermutationEntry.field_t < var6 + (FullscreenStatusDialog.field_N.charWidth((char)(var7 + 49)) + 3)) {
                    var3 = var7 + 10;
                  }
                  var6 += 40;
                  var7++;
                }
              }
              if (decompiledFrameCompleted0) {
                stackIn_81_0 = -1;
                stackIn_81_1 = var3;
              }
              HighscorePlayerNameEntry.updateLevelHoverState(stackIn_81_0, stackIn_81_1);
            }
            return;
          }
        }
        if (150 > this.field_i &&
          MouseInputHandler.field_d == 0 &&
          !FullscreenStatusDialog.field_P[13] &&
          !FullscreenStatusDialog.field_P[84] &&
          !FullscreenStatusDialog.field_P[83]) {
          return;
        }
        stackIn_38_0 = this.field_c;
        stackIn_38_1 = true;
        stackIn_38_2 = 3;
        stackIn_38_3 = 1;
        stackIn_39_4 = (MouseInputHandler.field_d == 0) ? false : true;
        ((Torquing) (Object) stackIn_38_0).transitionGameScreen(stackIn_38_1, stackIn_38_2, stackIn_38_3, stackIn_39_4);
    }

    private final void drawAchievementGallery(boolean param0, byte param1) {
        int stackIn_5_0 = 0;
        boolean stackIn_8_0 = false;
        int stackIn_16_0 = 0;
        boolean stackIn_24_0 = false;
        int stackIn_56_0 = 0;
        int stackIn_68_0 = 0;
        PalettedBitmapFont stackIn_70_0 = null;
        String stackIn_71_1 = null;
        int stackIn_83_0 = 0;
        boolean stackOut_7_0;
        boolean stackOut_23_0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        String var15 = null;
        int var16 = 0;
        String var17 = null;
        int var18 = 0;
        int var19 = 0;
        int var3Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = Torquing.field_u;
        var4 = 85;
        if (param1 >= -117) {
          this.drawMenuOption(false, 21, -18, 62);
        }
        if (!param0) {
          stackIn_5_0 = AchievementUnlockState.field_b;
        } else {
          stackIn_5_0 = SocketConnector.field_f;
        }
        var5 = stackIn_5_0;
        var6 = 0;
        var7 = -1;
        var8 = QuickChatParameterKind.field_b.length;
        var9 = 0;
        var10 = 0;
        boolean decompiledNaturalLoopExit1 = false;
        while (!(decompiledNaturalLoopExit1 = (var8 <= var10))) {
          stackOut_7_0 = param0;
          stackIn_16_0 = stackOut_7_0 ? 1 : 0;
          stackIn_8_0 = stackOut_7_0;
          if (var19 == 0) {
            if ((!stackIn_8_0 ||
              (var5 & 1 << var10) != 0) &&
              HighscoreSubmission.isAchievementUnlocked(false, var10)) {
              var9++;
            }
            var10++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit1) {
          var10 = 1;
          stackIn_16_0 = var9;
        }
        var11 = stackIn_16_0;
        if (var9 > 7) {
          var10 = 2;
          var11 = var9 >> 1;
        }
        if (var10 == 1) {
          var4 += 20;
        }
        var3 = 4 + (320 - (40 * var11 >> 1));
        var12 = 0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (!(var12 < QuickChatParameterKind.field_b.length)))) {
          var13 = ViewportSizingController.field_q[var12];
          stackOut_23_0 = HighscoreSubmission.isAchievementUnlocked(false, var13);
          stackIn_56_0 = stackOut_23_0 ? 1 : 0;
          stackIn_24_0 = stackOut_23_0;
          if (var19 == 0) {
            boolean decompiledFrameRemainder0 = true;
            if (stackIn_24_0) {
              if (0 != (1 << var13 & var5)) {
                AchievementUnlockEvent.field_n[var13].drawQuarterSize(var3, var4);
              } else {
                decompiledFrameRemainder0 = !(param0);
                if (decompiledFrameRemainder0) {
                  if (StripePatternTextureOperation.field_w <= 0 &&
                    ViewportSizingController.field_y[var13]) {
                    LoginPanel.field_J.drawQuarterSize(var3, var4);
                  } else {
                    VolumeScaledPcmStream.field_o.drawQuarterSize(var3, var4);
                  }
                }
              }
              if (decompiledFrameRemainder0) {
                if (var3 <= NoisePermutationEntry.field_t &&
                  NoisePermutationEntry.field_t <= (var3 + 32) &&
                  QuickChatParameterKind.field_e >= var4 &&
                  QuickChatParameterKind.field_e <= 32 + var4) {
                  SoftwareRasterizer.drawRoundedRectangleOutline(-2 + var3, var4 - 2, 36, 36, 6, 8421504);
                  var7 = var13;
                }
                if (-1 != this.field_j &&
                  this.field_j >= var3 &&
                  var3 + 32 >= this.field_j &&
                  var4 <= this.field_b &&
                  this.field_b <= var4 + 32) {
                  this.field_j = -1;
                  if (var13 != this.field_e) {
                    this.field_e = var13;
                  } else {
                    this.field_e = -1;
                  }
                }
                if (var13 == this.field_e) {
                  SoftwareRasterizer.drawRoundedRectangleOutline(-2 + var3, -2 + var4, 36, 36, 6, 1579032);
                }
                var6++;
                if (~var11 != ~var6) {
                  var3 += 40;
                } else {
                  var6 = 0;
                  var11 = -var11 + var9;
                  var4 += 40;
                  var3 = -(40 * var11 >> 1) + 324;
                }
              }
            }
            var12++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_56_0 = 0;
        }
        if (stackIn_56_0 > ~this.field_e) {
          var7 = this.field_e;
        }
        if (var7 == -1) {
          if (UnderlinedTextRenderer.isGuestSession((byte) 59)) {
            FullscreenStatusDialog.field_Q.drawCentred(AchievementStateRequest.field_p, 320, 230, 0, -1);
            FullscreenStatusDialog.field_Q.drawParagraph(TriangleShadowMask.field_m, 47, 270, 534, 1000, 0, -1, 1, 0, 3 * MatchingFieldValidator.field_m.field_x / 2);
            if (var19 == 0) {
              return;
            }
          }
          FullscreenStatusDialog.field_Q.drawCentred(AchievementStateRequest.field_p, 320, 275, 0, -1);
          if (var19 == 0) {
            return;
          }
        }
        FullscreenStatusDialog.field_Q.drawCentred(QuickChatParameterKind.field_b[var7], 320, 202, 0, -1);
        stackIn_68_0 = ((var5 & 1 << var7) == 0) ? 0 : 1;
        var12Lifetime1 = stackIn_68_0;
        var13Lifetime1 = 3 * MeshVertexNormal.field_c.field_x / 2;
        var14 = 208;
        stackIn_70_0 = CubicCurveRasterizer.field_c;
        if (var12Lifetime1 != 0) {
          stackIn_71_1 = CubicCurveRasterizer.field_d;
        } else {
          stackIn_71_1 = TooltipPanel.field_t;
        }
        ((PalettedBitmapFont) (Object) stackIn_70_0).drawCentred(stackIn_71_1, 321, 1 + var14 + MeshVertexNormal.field_c.field_x, 1, -1);
        if (var12Lifetime1 != 0) {
          AchievementUnlockEvent.field_n[var7].draw(256, 30 + var14);
          if (var19 != 0) {
            if (StripePatternTextureOperation.field_w <= 0 &&
              ViewportSizingController.field_y[var7]) {
              LoginPanel.field_J.draw(256, 30 + var14);
              VolumeScaledPcmStream.field_o.draw(256, 30 + var14);
            } else {
              VolumeScaledPcmStream.field_o.draw(256, 30 + var14);
            }
          }
        } else {
          if (StripePatternTextureOperation.field_w <= 0 &&
            ViewportSizingController.field_y[var7]) {
            LoginPanel.field_J.draw(256, 30 + var14);
            if (var19 != 0) {
              VolumeScaledPcmStream.field_o.draw(256, 30 + var14);
            }
          } else {
            VolumeScaledPcmStream.field_o.draw(256, 30 + var14);
          }
        }
        var14 = var14 + (FullscreenStatusDialog.field_N.field_x + 46);
        var15 = AchievementRequirements.field_a[var7];
        if (var7 == 14 &&
          (1 << var7 & var5) == 0) {
          stackIn_83_0 = 1;
        } else {
          stackIn_83_0 = 0;
        }
        var16 = stackIn_83_0;
        if (var16 != 0) {
          var15 = WeightedLruCache.field_f;
        }
        CubicCurveRasterizer.field_c.drawParagraph(var15, 65, var14 - 3, 184, 1000, 0, -1, 0, 0, (3 + MeshVertexNormal.field_c.field_x * 3) / 2);
        var17 = Integer.toString(100 * Cp1252ExtensionTable.field_d[var7]);
        if (var16 != 0) {
          var17 = MenuLayer.field_b;
        }
        CubicCurveRasterizer.field_c.drawString(LevelObject.field_s + var17, 401, var14 - 3 + CubicCurveRasterizer.field_c.field_q, 0, -1);
        var14 = var14 + var13Lifetime1;
        var3Lifetime1 = 401;
        CubicCurveRasterizer.field_c.drawString(TextureOperation.field_j, var3Lifetime1, var14 + (-3 + CubicCurveRasterizer.field_c.field_x), 0, -1);
        var3Lifetime1 = var3Lifetime1 + CubicCurveRasterizer.field_c.stringWidth(TextureOperation.field_j);
        if (var16 != 0) {
          Model.field_r.draw(var3Lifetime1, var14 + 1);
          CubicCurveRasterizer.field_c.drawString(DirectionalLightingTextureOperation.field_u, var3Lifetime1 + Model.field_r.field_s, CubicCurveRasterizer.field_c.field_x + (-3 + var14), 0, -1);
          if (var19 == 0) {
            return;
          }
        }
        var18 = 0;
        while (!(Cp1252ExtensionTable.field_d[var7] <= var18)) {
          Model.field_r.draw(var3Lifetime1, var14 + 1);
          var3Lifetime1 = var3Lifetime1 + Model.field_r.field_s / 3;
          var18++;
          if (var19 != 0) {
            return;
          }
        }
        return;
    }

    final static int measureMenuText(boolean param0, int param1, String param2) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -78) {
            stackIn_2_0 = -24;
            return stackIn_2_0;
          }
          if (param0) {
            stackIn_7_0 = ProgressDialog.field_Q.stringWidth(param2);
            return stackIn_7_0;
          }
          stackIn_5_0 = ArchiveSourceManager.field_e.stringWidth(param2);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("mh.U(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final boolean isMenuOptionEnabled(int param0, int param1) {
        if (this.field_h == param0) {
          if (param1 == 0 &&
            ClippedEllipseRasterizer.field_e == 0) {
            return false;
          }
          if (2 == param1) {
            if (TorquingTextResources.field_b.length - 1 != ClippedEllipseRasterizer.field_e) {
              return true;
            }
            return false;
          }
        }
        return true;
    }

    final static void fillCircleWithBorder(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        RuntimeException runtimeException = null;
        int var7_int = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        int var17 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int[] var27 = null;
        int[] var28 = null;
        int[] var29 = null;
        int[] var30 = null;
        int[] var31 = null;
        int[] var32 = null;
        int[] var35 = null;
        int stackIn_21_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var20Lifetime1;
        int var21Lifetime1;
        int var22Lifetime1;
        int var23Lifetime1;
        int var24Lifetime1;
        var25 = Torquing.field_u;
        try {
          ColorToGrayscaleTextureOperation.ensureCircleSpanCapacity(param2, 88);
          var7_int = 0;
          var8 = -param0 + param2;
          if (var8 < 0) {
            var8 = 0;
          }
          var9 = param2;
          var10 = -param2;
          var11 = var8;
          var12 = -var8;
          var13 = -1;
          var14 = -1;
          var35 = ShapeRasterState.field_a[param4];
          if (param5 != 15783) {
            return;
          }
          var16 = param1 - var8;
          IndexedSpriteLayer.fillShapeSpan(-param2 + param1, (byte) 77, param3, var35, var16);
          var17 = var8 + param1;
          IndexedSpriteLayer.fillShapeSpan(var16, (byte) 105, param6, var35, var17);
          IndexedSpriteLayer.fillShapeSpan(var17, (byte) 107, param3, var35, param2 + param1);
          while (var9 > var7_int) {
            var14 += 2;
            var13 += 2;
            var10 = var10 + var13;
            var12 = var12 + var14;
            if (var25 != 0) {
              return;
            }
            if (var12 >= 0 &&
              var11 >= 1) {
              MouseWheelInput.field_a[var11] = var7_int;
              var11--;
              var12 = var12 - (var11 << 1);
            }
            var7_int++;
            if (var10 >= 0) {
              var9--;
              if (var8 > var9) {
                var27 = ShapeRasterState.field_a[var9 + param4];
                var28 = ShapeRasterState.field_a[param4 - var9];
                var20 = MouseWheelInput.field_a[var9];
                var21 = param1 + var7_int;
                var22 = -var7_int + param1;
                var23 = param1 + var20;
                var24 = param1 - var20;
                IndexedSpriteLayer.fillShapeSpan(var22, (byte) 84, param3, var27, var24);
                IndexedSpriteLayer.fillShapeSpan(var24, (byte) -120, param6, var27, var23);
                IndexedSpriteLayer.fillShapeSpan(var23, (byte) 33, param3, var27, var21);
                IndexedSpriteLayer.fillShapeSpan(var22, (byte) -109, param3, var28, var24);
                IndexedSpriteLayer.fillShapeSpan(var24, (byte) 25, param6, var28, var23);
                IndexedSpriteLayer.fillShapeSpan(var23, (byte) -122, param3, var28, var21);
              } else {
                var29 = ShapeRasterState.field_a[param4 + var9];
                var30 = ShapeRasterState.field_a[-var9 + param4];
                var20 = param1 + var7_int;
                var21 = -var7_int + param1;
                IndexedSpriteLayer.fillShapeSpan(var21, (byte) -97, param3, var29, var20);
                IndexedSpriteLayer.fillShapeSpan(var21, (byte) 14, param3, var30, var20);
              }
              var10 = var10 - (var9 << 1);
            }
            var31 = ShapeRasterState.field_a[param4 + var7_int];
            var32 = ShapeRasterState.field_a[-var7_int + param4];
            var20Lifetime1 = param1 + var9;
            var21Lifetime1 = -var9 + param1;
            if (var8 > var7_int) {
              if (var7_int <= var11) {
                stackIn_21_0 = var11;
              } else {
                stackIn_21_0 = MouseWheelInput.field_a[var7_int];
              }
              var22Lifetime1 = stackIn_21_0;
              var23Lifetime1 = var22Lifetime1 + param1;
              var24Lifetime1 = param1 - var22Lifetime1;
              IndexedSpriteLayer.fillShapeSpan(var21Lifetime1, (byte) 109, param3, var31, var24Lifetime1);
              IndexedSpriteLayer.fillShapeSpan(var24Lifetime1, (byte) -121, param6, var31, var23Lifetime1);
              IndexedSpriteLayer.fillShapeSpan(var23Lifetime1, (byte) 89, param3, var31, var20Lifetime1);
              IndexedSpriteLayer.fillShapeSpan(var21Lifetime1, (byte) 87, param3, var32, var24Lifetime1);
              IndexedSpriteLayer.fillShapeSpan(var24Lifetime1, (byte) -97, param6, var32, var23Lifetime1);
              IndexedSpriteLayer.fillShapeSpan(var23Lifetime1, (byte) 115, param3, var32, var20Lifetime1);
            } else {
              IndexedSpriteLayer.fillShapeSpan(var21Lifetime1, (byte) 62, param3, var31, var20Lifetime1);
              IndexedSpriteLayer.fillShapeSpan(var21Lifetime1, (byte) 94, param3, var32, var20Lifetime1);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "mh.H(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    private final void dispatchMenuAction(int param0, boolean param1, int param2, boolean param3) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_60_0 = 0;
        int stackIn_63_0 = 0;
        int stackIn_70_0 = 0;
        Torquing stackIn_78_0 = null;
        boolean stackIn_78_1 = false;
        int stackIn_79_2 = 0;
        Torquing stackIn_96_0 = null;
        boolean stackIn_96_1 = false;
        int stackIn_97_2 = 0;
        int stackIn_104_0 = 0;
        Torquing stackIn_106_0 = null;
        boolean stackIn_106_1 = false;
        int stackIn_107_2 = 0;
        int stackIn_114_0 = 0;
        int stackIn_125_0 = 0;
        int stackIn_129_0 = 0;
        int stackIn_171_0 = 0;
        int var5;
        int var6;
        int var7_int;
        String var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var7_intLifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var7_intLifetime2;
        int var8Lifetime2;
        int var7_intLifetime3;
        regionExit1: {
          regionExit2: {
            boolean decompiledFrameCompleted0 = true;
            var11 = Torquing.field_u;
            var5 = -86 % ((12 - param2) / 41);
            if (ProxyAuthenticationRequiredException.field_c[param0] == -1) {
              boolean decompiledFrameRemainder1 = true;
              boolean decompiledFrameRemainder12 = true;
              boolean decompiledFrameRemainder11 = true;
              boolean decompiledFrameRemainder10 = true;
              boolean decompiledFrameRemainder9 = true;
              boolean decompiledFrameRemainder8 = true;
              boolean decompiledFrameRemainder7 = true;
              boolean decompiledFrameRemainder6 = true;
              boolean decompiledFrameRemainder5 = true;
              boolean decompiledFrameRemainder4 = true;
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              regionExit3: {
                regionExit4: {
                  regionExit5: {
                    regionExit6: {
                      regionExit7: {
                        regionExit8: {
                          regionExit9: {
                            boolean decompiledFrameRemainder0 = true;
                            var7_int = param0;
                            if ((var7_int != 0) &&
                              (decompiledFrameRemainder0 = (var7_int != 17 ||
                              var11 != 0))) {
                              if (4 == var7_int) {
                                break regionExit9;
                              }
                              if (12 == var7_int) {
                                break regionExit8;
                              }
                              if (var7_int == 11) {
                                break regionExit7;
                              }
                              if (9 == var7_int &&
                                var11 == 0) {
                                break regionExit6;
                              }
                              if (var7_int == 18) {
                                break regionExit5;
                              }
                              if (19 == var7_int &&
                                var11 == 0) {
                                break regionExit4;
                              }
                              if (var7_int == 14 &&
                                var11 == 0) {
                                break regionExit3;
                              }
                              decompiledFrameRemainder2 = (var7_int != 15 ||
                                var11 != 0);
                              if ((decompiledFrameRemainder2) &&
                                (decompiledFrameRemainder3 = (var7_int != 10 ||
                                var11 != 0)) &&
                                (decompiledFrameRemainder4 = (var7_int != 6)) &&
                                (decompiledFrameRemainder5 = (var7_int != 5 ||
                                var11 != 0)) &&
                                (decompiledFrameRemainder6 = (21 != var7_int ||
                                var11 != 0)) &&
                                (decompiledFrameRemainder7 = (var7_int != 8 ||
                                var11 != 0)) &&
                                (decompiledFrameRemainder8 = (var7_int != 23 ||
                                var11 != 0)) &&
                                (decompiledFrameRemainder9 = (22 != var7_int ||
                                var11 != 0)) &&
                                (decompiledFrameRemainder10 = (var7_int != 24)) &&
                                (decompiledFrameRemainder11 = (2 != var7_int ||
                                var11 != 0)) &&
                                (decompiledFrameRemainder12 = (var7_int != 13 ||
                                var11 != 0))) {
                                if (var7_int != 20) {
                                  break regionExit1;
                                }
                                decompiledFrameRemainder1 = (var11 != 0);
                              }
                            }
                            if ((decompiledFrameRemainder12) &&
                              (decompiledFrameRemainder11) &&
                              (decompiledFrameRemainder10) &&
                              (decompiledFrameRemainder9) &&
                              (decompiledFrameRemainder8) &&
                              (decompiledFrameRemainder7) &&
                              (decompiledFrameRemainder6) &&
                              (decompiledFrameRemainder5) &&
                              (decompiledFrameRemainder4) &&
                              (decompiledFrameRemainder3) &&
                              (decompiledFrameRemainder2) &&
                              (decompiledFrameRemainder1) &&
                              (decompiledFrameRemainder0)) {
                              if (!this.field_a.isActivationRequested(-97) &&
                                !param3) {
                                break regionExit1;
                              }
                              DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                              this.field_c.transitionGameScreen(true, 9, 1, param1);
                              DualLinkNode.field_n = 0;
                              if (var11 == 0) {
                                break regionExit2;
                              }
                            }
                            if ((decompiledFrameRemainder12) &&
                              (decompiledFrameRemainder11) &&
                              (decompiledFrameRemainder10) &&
                              (decompiledFrameRemainder9) &&
                              (decompiledFrameRemainder8) &&
                              (decompiledFrameRemainder7) &&
                              (decompiledFrameRemainder6) &&
                              (decompiledFrameRemainder5) &&
                              (decompiledFrameRemainder4) &&
                              (decompiledFrameRemainder3) &&
                              (decompiledFrameRemainder2) &&
                              (decompiledFrameRemainder1)) {
                              if (!this.field_a.isActivationRequested(-97) &&
                                !param3) {
                                break regionExit2;
                              }
                              DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                              if (this.field_h == 9) {
                                stackIn_60_0 = SliderScaleRenderer.field_j;
                              } else {
                                stackIn_60_0 = 0;
                              }
                              var7_int = stackIn_60_0;
                              FixedPointTrigSupport.field_b = new LevelRun(this.field_c, var7_int);
                              this.field_c.transitionGameScreen(true, LevelWorldIndex.field_a[var7_int], 3, param1);
                              stackIn_63_0 = (StripePatternTextureOperation.field_w <= 0) ? 11 : 0;
                              DualLinkNode.field_n = stackIn_63_0;
                              if (var11 == 0) {
                                break regionExit2;
                              }
                            }
                          }
                          if ((decompiledFrameRemainder12) &&
                            (decompiledFrameRemainder11) &&
                            (decompiledFrameRemainder10) &&
                            (decompiledFrameRemainder9) &&
                            (decompiledFrameRemainder8) &&
                            (decompiledFrameRemainder7) &&
                            (decompiledFrameRemainder6) &&
                            (decompiledFrameRemainder5) &&
                            (decompiledFrameRemainder4) &&
                            (decompiledFrameRemainder3) &&
                            (decompiledFrameRemainder2) &&
                            (decompiledFrameRemainder1)) {
                            if (!this.field_a.isActivationRequested(-97) &&
                              !param3) {
                              break regionExit1;
                            }
                            this.field_c.transitionGameScreen(true, -1, 10, param1);
                            DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                            stackIn_70_0 = (0 < StripePatternTextureOperation.field_w) ? 0 : 11;
                            DualLinkNode.field_n = stackIn_70_0;
                            if (var11 == 0) {
                              break regionExit2;
                            }
                          }
                        }
                        if ((decompiledFrameRemainder12) &&
                          (decompiledFrameRemainder11) &&
                          (decompiledFrameRemainder10) &&
                          (decompiledFrameRemainder9) &&
                          (decompiledFrameRemainder8) &&
                          (decompiledFrameRemainder7) &&
                          (decompiledFrameRemainder6) &&
                          (decompiledFrameRemainder5) &&
                          (decompiledFrameRemainder4) &&
                          (decompiledFrameRemainder3) &&
                          (decompiledFrameRemainder2) &&
                          (decompiledFrameRemainder1)) {
                          if (!this.field_a.isActivationRequested(-97) &&
                            !param3) {
                            break regionExit2;
                          }
                          if (this.field_h == 10 &&
                            !UnderlinedTextRenderer.isGuestSession((byte) 41)) {
                            stackIn_78_0 = this.field_c;
                            stackIn_78_1 = true;
                            if (SocketConnector.field_f != 0) {
                              stackIn_79_2 = 8;
                            } else {
                              stackIn_79_2 = 2;
                            }
                            ((Torquing) (Object) stackIn_78_0).transitionGameScreen(stackIn_78_1, stackIn_79_2, 1, param1);
                            if (var11 != 0) {
                              if (DualLinkNode.field_n == 11 &&
                                0 < StripePatternTextureOperation.field_w) {
                                DualLinkNode.field_n = 0;
                              }
                              this.field_c.transitionGameScreen(true, DualLinkNode.field_n, 1, param1);
                            }
                          } else {
                            if (DualLinkNode.field_n == 11 &&
                              0 < StripePatternTextureOperation.field_w) {
                              DualLinkNode.field_n = 0;
                            }
                            this.field_c.transitionGameScreen(true, DualLinkNode.field_n, 1, param1);
                          }
                          DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                          if (var11 == 0) {
                            break regionExit2;
                          }
                        }
                      }
                      if ((decompiledFrameRemainder12) &&
                        (decompiledFrameRemainder11) &&
                        (decompiledFrameRemainder10) &&
                        (decompiledFrameRemainder9) &&
                        (decompiledFrameRemainder8) &&
                        (decompiledFrameRemainder7) &&
                        (decompiledFrameRemainder6) &&
                        (decompiledFrameRemainder5) &&
                        (decompiledFrameRemainder4) &&
                        (decompiledFrameRemainder3) &&
                        (decompiledFrameRemainder2) &&
                        (decompiledFrameRemainder1)) {
                        if (!this.field_a.isActivationRequested(-97) &&
                          !param3) {
                          break regionExit2;
                        }
                        this.field_c.transitionGameScreen(true, 4, 1, param1);
                        RichTextLayout.field_m = 0;
                        ClippedEllipseRasterizer.field_e = 0;
                        DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                        DualLinkNode.field_n = this.field_h;
                        if (var11 == 0) {
                          break regionExit2;
                        }
                      }
                    }
                    if ((decompiledFrameRemainder12) &&
                      (decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9) &&
                      (decompiledFrameRemainder8) &&
                      (decompiledFrameRemainder7) &&
                      (decompiledFrameRemainder6) &&
                      (decompiledFrameRemainder5) &&
                      (decompiledFrameRemainder4) &&
                      (decompiledFrameRemainder3) &&
                      (decompiledFrameRemainder2) &&
                      (decompiledFrameRemainder1)) {
                      if (!this.field_a.isActivationRequested(-97) &&
                        !param3) {
                        break regionExit2;
                      }
                      if (!UnderlinedTextRenderer.isGuestSession((byte) 100)) {
                        stackIn_96_0 = this.field_c;
                        stackIn_96_1 = true;
                        if (SocketConnector.field_f != 0) {
                          stackIn_97_2 = 8;
                        } else {
                          stackIn_97_2 = 0;
                        }
                        ((Torquing) (Object) stackIn_96_0).transitionGameScreen(stackIn_96_1, stackIn_97_2, 1, param1);
                        if (var11 != 0) {
                          if (0 == FixedPointTrigSupport.field_b.field_s &&
                            SocketConnector.field_f == 0 &&
                            0 == FixedPointTrigSupport.field_b.field_L) {
                            stackIn_104_0 = 0;
                          } else {
                            stackIn_104_0 = 1;
                          }
                          var7_int = stackIn_104_0;
                          stackIn_106_0 = this.field_c;
                          stackIn_106_1 = true;
                          if (var7_int != 0) {
                            stackIn_107_2 = 7;
                          } else {
                            stackIn_107_2 = 0;
                          }
                          ((Torquing) (Object) stackIn_106_0).transitionGameScreen(stackIn_106_1, stackIn_107_2, 1, param1);
                        }
                      } else {
                        if (0 == FixedPointTrigSupport.field_b.field_s &&
                          SocketConnector.field_f == 0 &&
                          0 == FixedPointTrigSupport.field_b.field_L) {
                          stackIn_104_0 = 0;
                        } else {
                          stackIn_104_0 = 1;
                        }
                        var7_int = stackIn_104_0;
                        stackIn_106_0 = this.field_c;
                        stackIn_106_1 = true;
                        if (var7_int != 0) {
                          stackIn_107_2 = 7;
                        } else {
                          stackIn_107_2 = 0;
                        }
                        ((Torquing) (Object) stackIn_106_0).transitionGameScreen(stackIn_106_1, stackIn_107_2, 1, param1);
                      }
                      DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                      if (var11 == 0) {
                        break regionExit2;
                      }
                    }
                  }
                  if ((decompiledFrameRemainder12) &&
                    (decompiledFrameRemainder11) &&
                    (decompiledFrameRemainder10) &&
                    (decompiledFrameRemainder9) &&
                    (decompiledFrameRemainder8) &&
                    (decompiledFrameRemainder7) &&
                    (decompiledFrameRemainder6) &&
                    (decompiledFrameRemainder5) &&
                    (decompiledFrameRemainder4) &&
                    (decompiledFrameRemainder3) &&
                    (decompiledFrameRemainder2) &&
                    (decompiledFrameRemainder1)) {
                    if (this.field_a.isRightPressed(7632)) {
                      var7_int = LevelWorldIndex.field_a[SliderScaleRenderer.field_j];
                      if (LevelWorldIndex.field_a.length == AchievementStateRequest.field_k) {
                        stackIn_114_0 = LevelWorldIndex.field_a[AchievementStateRequest.field_k - 1];
                      } else {
                        stackIn_114_0 = LevelWorldIndex.field_a[AchievementStateRequest.field_k];
                      }
                      var8 = stackIn_114_0;
                      if (var8 > var7_int) {
                        SliderScaleRenderer.field_j = ClientRasterState.field_c[var7_int + 1];
                      }
                    }
                    if (!this.field_a.isLeftPressed((byte) 76)) {
                      break regionExit2;
                    }
                    var7_int = LevelWorldIndex.field_a[SliderScaleRenderer.field_j];
                    if (var7_int > 0) {
                      SliderScaleRenderer.field_j = ClientRasterState.field_c[-1 + var7_int];
                    }
                    if (var11 == 0) {
                      break regionExit2;
                    }
                  }
                }
                if ((decompiledFrameRemainder12) &&
                  (decompiledFrameRemainder11) &&
                  (decompiledFrameRemainder10) &&
                  (decompiledFrameRemainder9) &&
                  (decompiledFrameRemainder8) &&
                  (decompiledFrameRemainder7) &&
                  (decompiledFrameRemainder6) &&
                  (decompiledFrameRemainder5) &&
                  (decompiledFrameRemainder4) &&
                  (decompiledFrameRemainder3) &&
                  (decompiledFrameRemainder2) &&
                  (decompiledFrameRemainder1)) {
                  if (this.field_a.isRightPressed(7632)) {
                    var7_int = LevelWorldIndex.field_a[SliderScaleRenderer.field_j];
                    if (LevelWorldIndex.field_a.length == AchievementStateRequest.field_k) {
                      stackIn_125_0 = LevelWorldIndex.field_a[-1 + AchievementStateRequest.field_k];
                    } else {
                      stackIn_125_0 = LevelWorldIndex.field_a[AchievementStateRequest.field_k];
                    }
                    var8Lifetime2 = stackIn_125_0;
                    var9 = TorquingTextResources.field_d[SliderScaleRenderer.field_j];
                    if (var8Lifetime2 <= var7_int &&
                      LevelWorldIndex.field_a.length != AchievementStateRequest.field_k) {
                      stackIn_129_0 = TorquingTextResources.field_d[AchievementStateRequest.field_k];
                    } else {
                      stackIn_129_0 = -1 + StandardContentDialog.field_ab[var7_int];
                    }
                    var10 = stackIn_129_0;
                    if (var10 > var9) {
                      SliderScaleRenderer.field_j = SliderScaleRenderer.field_j + 1;
                    }
                  }
                  if (!this.field_a.isLeftPressed((byte) 68)) {
                    break regionExit1;
                  }
                  var7_int = TorquingTextResources.field_d[SliderScaleRenderer.field_j];
                  if (var7_int > 0) {
                    SliderScaleRenderer.field_j = SliderScaleRenderer.field_j - 1;
                  }
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder11) &&
                (decompiledFrameRemainder10) &&
                (decompiledFrameRemainder9) &&
                (decompiledFrameRemainder8) &&
                (decompiledFrameRemainder7) &&
                (decompiledFrameRemainder6) &&
                (decompiledFrameRemainder5) &&
                (decompiledFrameRemainder4) &&
                (decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (decompiledFrameRemainder1)) {
                if (!this.field_a.isActivationRequested(-97) &&
                  !param3) {
                  break regionExit2;
                }
                if (this.field_h != 6) {
                  if (this.field_h != 9) {
                    if (this.field_h != 2) {
                      var7_int = 0;
                      if (var11 != 0) {
                        var7_int = 1;
                        var7_int = 3;
                        var7_int = 2;
                      }
                    } else {
                      var7_int = 1;
                      if (var11 != 0) {
                        var7_int = 3;
                        var7_int = 2;
                      }
                    }
                  } else {
                    var7_int = 3;
                    if (var11 != 0) {
                      var7_int = 2;
                    }
                  }
                } else {
                  var7_int = 2;
                }
                SectorCacheStore.field_e = var7_int;
                PacketReceiveState.field_b = 0;
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder11) &&
                (decompiledFrameRemainder10) &&
                (decompiledFrameRemainder9) &&
                (decompiledFrameRemainder8) &&
                (decompiledFrameRemainder7) &&
                (decompiledFrameRemainder6) &&
                (decompiledFrameRemainder5) &&
                (decompiledFrameRemainder4) &&
                (decompiledFrameRemainder3) &&
                (decompiledFrameRemainder1)) {
                if (!this.field_a.isActivationRequested(-97) &&
                  !param3) {
                  break regionExit1;
                }
                this.field_c.transitionGameScreen(true, 11, 1, param1);
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder11) &&
                (decompiledFrameRemainder10) &&
                (decompiledFrameRemainder9) &&
                (decompiledFrameRemainder8) &&
                (decompiledFrameRemainder7) &&
                (decompiledFrameRemainder6) &&
                (decompiledFrameRemainder5) &&
                (decompiledFrameRemainder4) &&
                (decompiledFrameRemainder1)) {
                if (this.field_a.isNextOptionRequested(97)) {
                  SceneMeshBatch.field_f = (SceneMeshBatch.field_f + 1) % 3;
                  DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                }
                if (!this.field_a.isPreviousOptionRequested((byte) -108)) {
                  break regionExit2;
                }
                SceneMeshBatch.field_f = (2 + SceneMeshBatch.field_f) % 3;
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder11) &&
                (decompiledFrameRemainder10) &&
                (decompiledFrameRemainder9) &&
                (decompiledFrameRemainder8) &&
                (decompiledFrameRemainder7) &&
                (decompiledFrameRemainder6) &&
                (decompiledFrameRemainder5) &&
                (decompiledFrameRemainder1)) {
                if (!this.field_a.isActivationRequested(-97) &&
                  !param3) {
                  break regionExit1;
                }
                if (null == TranslucentSpriteLayer.field_i) {
                  var7_intLifetime3 = param1 ? 1 : 0;
                  ColorGradientTextureOperation.applyAccountOverlayTheme(var7_intLifetime3 != 0, MatchingFieldValidator.field_m.field_x, (Sprite[]) null, 0, FullscreenStatusDialog.field_Q, 0, (Sprite[]) null, 3, 320, 0, 3 * MatchingFieldValidator.field_m.field_x / 2, 240);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                FullscreenExitSupport.restoreCanvasAfterFullscreen(-105);
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder11) &&
                (decompiledFrameRemainder10) &&
                (decompiledFrameRemainder9) &&
                (decompiledFrameRemainder8) &&
                (decompiledFrameRemainder7) &&
                (decompiledFrameRemainder6) &&
                (decompiledFrameRemainder1)) {
                if (!this.field_a.isActivationRequested(-97) &&
                  !param3) {
                  break regionExit1;
                }
                FixedPointTrigSupport.field_b.leaveLevelRun((byte) -103);
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                stackIn_171_0 = (0 >= StripePatternTextureOperation.field_w) ? 11 : 0;
                DualLinkNode.field_n = stackIn_171_0;
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder11) &&
                (decompiledFrameRemainder10) &&
                (decompiledFrameRemainder9) &&
                (decompiledFrameRemainder8) &&
                (decompiledFrameRemainder7) &&
                (decompiledFrameRemainder1)) {
                if (!this.field_a.isActivationRequested(-97) &&
                  !param3) {
                  break regionExit1;
                }
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                if (TranslucentSpriteLayer.field_i != null) {
                  FullscreenExitSupport.restoreCanvasAfterFullscreen(-124);
                }
                LevelProgressRequestState.openQuitPage(AppletContextSupport.getCurrentApplet(9), -46);
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder11) &&
                (decompiledFrameRemainder10) &&
                (decompiledFrameRemainder9) &&
                (decompiledFrameRemainder8) &&
                (decompiledFrameRemainder1)) {
                if (!this.field_a.isActivationRequested(-97) &&
                  !param3) {
                  break regionExit1;
                }
                FixedPointTrigSupport.field_b.restartLevelRun(1000);
                this.field_c.transitionGameScreen(true, -1, 10, param1);
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                SingleChildWidgetContainer.restartMusicWithPlayer(ResourceArchive.field_k[FixedPointTrigSupport.field_b.field_q], 0);
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder11) &&
                (decompiledFrameRemainder10) &&
                (decompiledFrameRemainder9) &&
                (decompiledFrameRemainder1)) {
                if (!this.field_a.isActivationRequested(-97) &&
                  !param3) {
                  break regionExit2;
                }
                if (TorquingTextResources.field_b.length <= ClippedEllipseRasterizer.field_e + 1) {
                  break regionExit1;
                }
                ClippedEllipseRasterizer.field_e = ClippedEllipseRasterizer.field_e + 1;
                RichTextLayout.field_m = RichTextLayout.field_m - 298;
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                if (~(-1 + TorquingTextResources.field_b.length) != ~ClippedEllipseRasterizer.field_e) {
                  break regionExit2;
                }
                if (param1) {
                  break regionExit2;
                }
                this.field_a.field_g = 1;
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder11) &&
                (decompiledFrameRemainder10) &&
                (decompiledFrameRemainder1)) {
                if (!this.field_a.isActivationRequested(-97) &&
                  !param3) {
                  break regionExit1;
                }
                if (ClippedEllipseRasterizer.field_e <= 0) {
                  break regionExit1;
                }
                RichTextLayout.field_m = RichTextLayout.field_m + 298;
                ClippedEllipseRasterizer.field_e = ClippedEllipseRasterizer.field_e - 1;
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
                if (0 != ClippedEllipseRasterizer.field_e) {
                  break regionExit2;
                }
                if (param1) {
                  break regionExit2;
                }
                this.field_a.field_g = 2;
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder11) &&
                (decompiledFrameRemainder1)) {
                if (!this.field_a.isActivationRequested(-97) &&
                  !param3) {
                  break regionExit1;
                }
                SelectiveColorScaleTextureOperation.openSubscriptionPage(true, AppletContextSupport.getCurrentApplet(9));
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if ((decompiledFrameRemainder12) &&
                (decompiledFrameRemainder1)) {
                var6 = MenuBackdropState.field_c;
                if (this.field_a.isHomePressed((byte) 110)) {
                  DiagonalTileMaskTextureOperation.setEffectsVolume(false, 0);
                }
                if (this.field_a.isEndPressed((byte) 106)) {
                  DiagonalTileMaskTextureOperation.setEffectsVolume(false, 160);
                }
                if (this.field_a.isPointerHeld((byte) -116)) {
                  var7_intLifetime2 = NoisePermutationEntry.field_t + (-152 - EmailValidationError.field_b[this.field_h]);
                  if (var7_intLifetime2 > 0) {
                    if (var7_intLifetime2 >= 160) {
                      DiagonalTileMaskTextureOperation.setEffectsVolume(false, 160);
                      if (var11 != 0) {
                        DiagonalTileMaskTextureOperation.setEffectsVolume(false, var7_intLifetime2);
                        DiagonalTileMaskTextureOperation.setEffectsVolume(false, 0);
                      }
                    } else {
                      DiagonalTileMaskTextureOperation.setEffectsVolume(false, var7_intLifetime2);
                      if (var11 != 0) {
                        DiagonalTileMaskTextureOperation.setEffectsVolume(false, 0);
                      }
                    }
                  } else {
                    DiagonalTileMaskTextureOperation.setEffectsVolume(false, 0);
                  }
                }
                if (this.field_a.isLeftPressed((byte) 123)) {
                  HashNoiseTextureOperation.decreaseEffectsVolume(69);
                }
                if (this.field_a.isRightPressed(7632)) {
                  AlternateUsernameLoginCredentials.increaseEffectsVolume(123);
                }
                if (var6 == MenuBackdropState.field_c) {
                  break regionExit2;
                }
                if (AccountTextFieldRenderer.field_r[25] == null) {
                  AccountTextFieldRenderer.field_r[25] = PcmSampleStream.createForPlaybackRate(DisplayNameSelectionPanel.field_F[25], 100, 96);
                }
                if (AccountTextFieldRenderer.field_r[25].isLinked(17)) {
                  break regionExit1;
                }
                AccountTextFieldRenderer.field_r[25].setSamplePosition(0);
                ChecksummedPayloadRequest.addClientSampleStream(AccountTextFieldRenderer.field_r[25], true);
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if (decompiledFrameRemainder1) {
                if (this.field_a.isHomePressed((byte) -116)) {
                  InvertTextureOperation.setMusicVolume(-47, 0);
                }
                if (this.field_a.isEndPressed((byte) 106)) {
                  InvertTextureOperation.setMusicVolume(-82, 160);
                }
                if (this.field_a.isPointerHeld((byte) -116)) {
                  var7_intLifetime1 = NoisePermutationEntry.field_t - 152 - EmailValidationError.field_b[this.field_h];
                  if (0 < var7_intLifetime1) {
                    if (var7_intLifetime1 >= 160) {
                      InvertTextureOperation.setMusicVolume(-94, 160);
                      if (var11 != 0) {
                        InvertTextureOperation.setMusicVolume(-17, var7_intLifetime1);
                        InvertTextureOperation.setMusicVolume(-116, 0);
                      }
                    } else {
                      InvertTextureOperation.setMusicVolume(-17, var7_intLifetime1);
                      if (var11 != 0) {
                        InvertTextureOperation.setMusicVolume(-116, 0);
                      }
                    }
                  } else {
                    InvertTextureOperation.setMusicVolume(-116, 0);
                  }
                }
                if (this.field_a.isLeftPressed((byte) 41)) {
                  DiagonalTileMaskTextureOperation.decreaseMusicVolume(115);
                }
                if (!this.field_a.isRightPressed(7632)) {
                  break regionExit2;
                }
                FramedPanelLayer.increaseMusicVolume(117);
                if (var11 == 0) {
                  break regionExit2;
                }
              }
              if (this.field_a.isRightPressed(7632)) {
                fieldTemp$0 = DialWidgetRenderer.field_k + 1;
                DialWidgetRenderer.field_k = DialWidgetRenderer.field_k + 1;
                if (fieldTemp$0 == 3) {
                  DialWidgetRenderer.field_k = 0;
                }
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
              }
              if (this.field_a.isLeftPressed((byte) 67)) {
                fieldTemp$1 = DialWidgetRenderer.field_k - 1;
                DialWidgetRenderer.field_k = DialWidgetRenderer.field_k - 1;
                if (0 > fieldTemp$1) {
                  DialWidgetRenderer.field_k = 2;
                }
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
              }
              if (!this.field_a.isPointerHeld((byte) -116)) {
                break regionExit2;
              }
              if (!this.field_a.isClickOrConfirmRequested((byte) -60)) {
                break regionExit2;
              }
              var7 = MandelbrotTextureOperation.field_u[20];
              var8Lifetime1 = NoisePermutationEntry.field_t;
              var9Lifetime1 = -(MatchingFieldValidator.field_m.stringWidth(var7) >> 1) + 320;
              var10Lifetime1 = 0;
              while (var10Lifetime1 < GrowableIntArray.field_d.length) {
                if (var11 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (var9Lifetime1 <= var8Lifetime1 &&
                  var8Lifetime1 < MatchingFieldValidator.field_m.stringWidth(GrowableIntArray.field_d[var10Lifetime1]) + var9Lifetime1) {
                  DialWidgetRenderer.field_k = var10Lifetime1;
                }
                var9Lifetime1 = var9Lifetime1 + (MatchingFieldValidator.field_m.stringWidth(GrowableIntArray.field_d[var10Lifetime1]) + MatchingFieldValidator.field_m.stringWidth(" / "));
                var10Lifetime1++;
              }
              if ((decompiledFrameCompleted0) &&
                (var11 == 0)) {
                break regionExit2;
              }
            }
            if ((decompiledFrameCompleted0) && (this.field_a.isActivationRequested(-97) ||
              param3)) {
              this.field_c.transitionGameScreen(true, ProxyAuthenticationRequiredException.field_c[param0], 1, param1);
              DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[23]);
              if (0 == this.field_h) {
                if (GzipDecompressor.field_c != 6 &&
                  GzipDecompressor.field_c != 2) {
                  break regionExit1;
                }
                DualLinkNode.field_n = this.field_h;
              }
            }
          }
        }
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        if (param0 != 32) {
          return;
        }
        field_f = null;
        field_d = null;
    }

    private final int getOptionRight(byte param0, int param1) {
        if (ThemedButtonRenderer.field_x[this.field_h]) {
          return CheckboxWidget.field_C[this.field_h] + IntroAndMenuResources.field_c[this.field_h] * (1 + param1);
        }
        if (param0 >= -118) {
          this.field_h = -8;
        }
        return EmailAvailabilityRequest.field_e[this.field_h];
    }

    final void renderMenuScreen(int param0) {
        TooltipPanel dupTemp$0 = null;
        int stackIn_26_0 = 0;
        PalettedBitmapFont stackIn_35_0 = null;
        boolean stackIn_36_1 = false;
        int stackIn_38_2 = 0;
        boolean stackIn_39_3 = false;
        boolean stackIn_42_4;
        int stackIn_43_0 = 0;
        PalettedBitmapFont stackIn_58_0 = null;
        boolean stackIn_59_1 = false;
        int stackIn_61_2 = 0;
        boolean stackIn_62_3 = false;
        boolean stackIn_65_4 = false;
        PalettedBitmapFont stackIn_67_0 = null;
        boolean stackIn_68_1 = false;
        boolean stackIn_71_2 = false;
        int stackIn_73_3;
        boolean stackIn_74_4 = false;
        PalettedBitmapFont stackIn_76_0 = null;
        boolean stackIn_77_1 = false;
        int stackIn_79_2 = 0;
        boolean stackIn_80_3 = false;
        boolean stackIn_83_4 = false;
        int stackIn_96_0 = 0;
        boolean stackIn_104_0 = false;
        boolean stackIn_108_1 = false;
        int stackIn_111_0 = 0;
        int stackIn_115_0 = 0;
        int stackIn_118_0 = 0;
        boolean stackOut_103_0;
        MenuLayer[] var2_ref_af__ = null;
        int var2 = 0;
        int var3 = 0;
        MenuLayer var4_ref_af = null;
        int var4 = 0;
        TooltipPanel var5_ref_uf = null;
        int var5 = 0;
        int var6_int = 0;
        Object var6 = null;
        int var7 = 0;
        int var8 = 0;
        MenuLayer[] var9 = null;
        TooltipPanel var10 = null;
        String var11 = null;
        String var12 = null;
        TooltipPanel var13 = null;
        Level var14 = null;
        String var15 = null;
        String var16 = null;
        int stackIn_43_0Lifetime1;
        int var2Lifetime1;
        int var2Lifetime2;
        int var4Lifetime1;
        int var5Lifetime1;
        int var2Lifetime3;
        int var4Lifetime2;
        int var4Lifetime3;
        var8 = Torquing.field_u;
        if (this.field_h != 1 &&
          5 != this.field_h) {
          if (this.field_h == 0) {
            StripedProgressWidget.field_F = 0;
            if (var8 != 0) {
              StripedProgressWidget.field_F = -1 + FixedPointTrigSupport.field_b.field_q;
            }
          }
        } else {
          StripedProgressWidget.field_F = -1 + FixedPointTrigSupport.field_b.field_q;
        }
        if (FramedPanelLayer.isGameFeatureEnabled(-22426, 0)) {
          StripedProgressWidget.field_F = 6;
        }
        QuickChatParameterKind.drawMenuGradientBackground(StripedProgressWidget.field_F, 1);
        ScrollingCircleRenderer.drawScrollingCircleClusters(StripedProgressWidget.field_F, true);
        var9 = ArchiveClientState.field_a[this.field_h];
        var2_ref_af__ = var9;
        var3 = 0;
        do {
          if (var9.length <= var3) {
            SoftwareRasterizer.drawRectangleOutline(0, 0, 640, 480, 16777215);
            break;
          }
          var4_ref_af = var9[var3];
          var4_ref_af.drawLayer(6);
          var3++;
        } while (var8 == 0);
        if (param0 != 93) {
          this.field_i = 4;
        }
        regionExit1: {
          boolean decompiledFrameCompleted0 = true;
          if (this.field_h == 2) {
            this.drawHighscoreTable(120, (byte) 92);
            if (var8 == 0) {
              break regionExit1;
            }
          }
          if (this.field_h == 3) {
            if (!UnderlinedTextRenderer.isGuestSession((byte) 95)) {
              this.drawHighscoreTable(27, (byte) 107);
              if (var8 == 0) {
                break regionExit1;
              }
            }
            var11 = ColorRowCache.field_e;
            CubicCurveRasterizer.field_c.drawString(var11, 148, MatchingFieldValidator.field_m.field_x + 34, 2, -1);
            var12 = Integer.toString(FixedPointTrigSupport.field_b.field_s);
            CubicCurveRasterizer.field_c.drawRightAligned(var12, 517, 34 + MatchingFieldValidator.field_m.field_x, 2, -1);
            var4 = 135;
            var5 = IntrusiveDequeCursor.countSetBits(252645135, SocketConnector.field_f);
            if (-48 + var5 * 48 < 338) {
              stackIn_26_0 = 48;
            } else {
              stackIn_26_0 = 338 / (-1 + var5);
            }
            var6_int = stackIn_26_0;
            var7 = 0;
            while (true) {
              if (!(var7 < QuickChatParameterKind.field_b.length)) {
                stackIn_35_0 = CubicCurveRasterizer.field_c;
                stackIn_36_1 = (0 != FixedPointTrigSupport.field_b.field_s);
                stackIn_38_2 = 100;
                stackIn_39_3 = (FixedPointTrigSupport.field_b.field_L != 0);
                stackIn_42_4 = (AchievementUnlockState.field_b != 0);
                stackIn_43_0 = ((PalettedBitmapFont) (Object) stackIn_35_0).drawParagraph(ProxyAuthenticationRequiredException.getSaveResultsLoginPromptWithIntGuard(stackIn_36_1, stackIn_38_2, stackIn_39_3, stackIn_42_4), 135, 169 - FullscreenStatusDialog.field_N.field_x, 370, 1000, 0, -1, 1, 0, FullscreenStatusDialog.field_N.field_x);
                break;
              }
              stackIn_43_0Lifetime1 = -1;
              if (var8 == 0) {
                if (stackIn_43_0Lifetime1 != ~(1 << var7 & SocketConnector.field_f)) {
                  AchievementUnlockEvent.field_n[var7].drawQuarterSize(var4, 93);
                  var4 = var4 + var6_int;
                }
                var7++;
                continue;
              }
              break;
            }
            break regionExit1;
          }
          if (this.field_h == 4) {
            var2 = RichTextLayout.field_m + 298 * ClippedEllipseRasterizer.field_e;
            SoftwareRasterizer.setClip(47, 120, 583, 418);
            var3 = 120 - var2;
            var4Lifetime2 = 0;
            while (var4Lifetime2 < TorquingTextResources.field_b.length) {
              var5_ref_uf = TorquingTextResources.field_b[var4Lifetime2];
              var5_ref_uf.drawPanel(47, -116, var3);
              MeshVertexNormal.field_c.drawRightAligned(var4Lifetime2 + 1 + "/" + TorquingTextResources.field_b.length, 573, var3 + (var5_ref_uf.field_k - 3), 8421504, -1);
              var3 = var3 + var5_ref_uf.field_k;
              var4Lifetime2++;
              if (var8 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              SoftwareRasterizer.resetClip();
              break regionExit1;
            }
          }
          if (decompiledFrameCompleted0) {
            if (this.field_h == 5) {
              ValidationStatusWidget.field_L[DebouncedFieldValidator.field_b].drawOpaque(115, 111);
              SoftwareRasterizer.setClip(0, 150, 640, 480);
              ShapeRasterState.field_c[DebouncedFieldValidator.field_b].drawOpaque(0, 0);
              SoftwareRasterizer.resetClip();
            } else {
              if (this.field_h == 9) {
                var14 = ContactCandidateSupport.field_f[SliderScaleRenderer.field_j];
                if (TriangleShadowMask.field_l == null) {
                  TriangleShadowMask.field_l = new TooltipPanel[TorquingTextResources.field_d.length];
                }
                dupTemp$0 = new TooltipPanel(CubicCurveRasterizer.field_c, 0, 359, 166, (IndexedSprite) null, 0, 0);
                TriangleShadowMask.field_l[SliderScaleRenderer.field_j] = dupTemp$0;
                var10 = dupTemp$0;
                var13 = var10;
                var13.addFlexibleVerticalSpace((byte) 85, 30);
                this.field_c.populateLevelDescription(0, var14, var13);
                var13.addFlexibleVerticalSpace((byte) -109, 30);
                var10.justifyPanelContents(0);
                TriangleShadowMask.field_l[SliderScaleRenderer.field_j].drawPanel(51, -116, 195);
                this.renderLevelPreview(param0 ^ 733, SliderScaleRenderer.field_j).drawOpaque(414, 216);
                SoftwareRasterizer.drawRectangleOutline(414, 216, 160, 120, 16777215);
                SoftwareRasterizer.drawRectangleOutline(413, 215, 162, 122, 0);
                var3 = 195;
                SoftwareRasterizer.drawHorizontalLine(37, var3, 554, 3355443);
                SoftwareRasterizer.drawHorizontalLine(35, var3 + 1, 558, 15116313);
                SoftwareRasterizer.drawHorizontalLine(37, 2 + var3, 554, 3355443);
                var4Lifetime3 = 350;
                SoftwareRasterizer.drawHorizontalLine(37, var4Lifetime3, 554, 3355443);
                SoftwareRasterizer.drawHorizontalLine(35, var4Lifetime3 + 1, 558, 15116313);
                SoftwareRasterizer.drawHorizontalLine(37, 2 + var4Lifetime3, 554, 3355443);
              } else {
                if (this.field_h != 6 &&
                  this.field_h != 8) {
                  if (7 == this.field_h) {
                    CubicCurveRasterizer.field_c.drawCentred(RangeRemapTextureOperation.field_s, 321, 1 + (MeshVertexNormal.field_c.field_x + 167), 0, -1);
                    stackIn_58_0 = CubicCurveRasterizer.field_c;
                    stackIn_59_1 = (0 != FixedPointTrigSupport.field_b.field_s);
                    stackIn_61_2 = 0;
                    stackIn_62_3 = (FixedPointTrigSupport.field_b.field_L != 0);
                    stackIn_65_4 = (AchievementUnlockState.field_b != 0);
                    ((PalettedBitmapFont) (Object) stackIn_58_0).drawCentred(SpriteSheetDecoder.getSaveResultsRequirementLine(stackIn_59_1, stackIn_61_2, stackIn_62_3, stackIn_65_4), 321, 190 + MeshVertexNormal.field_c.field_x + 1, 0, -1);
                    stackIn_67_0 = CubicCurveRasterizer.field_c;
                    stackIn_68_1 = (FixedPointTrigSupport.field_b.field_s != 0);
                    stackIn_71_2 = (AchievementUnlockState.field_b != 0);
                    stackIn_73_3 = param0 ^ 95;
                    stackIn_74_4 = (FixedPointTrigSupport.field_b.field_L != 0);
                    ((PalettedBitmapFont) (Object) stackIn_67_0).drawCentred(FullscreenFocusCanvas.getSaveResultsSignInPrompt(stackIn_68_1, stackIn_71_2, stackIn_73_3, stackIn_74_4), 321, 280 + MeshVertexNormal.field_c.field_x + 1, 0, -1);
                    stackIn_76_0 = CubicCurveRasterizer.field_c;
                    stackIn_77_1 = (0 != FixedPointTrigSupport.field_b.field_s);
                    stackIn_79_2 = 2;
                    stackIn_80_3 = (FixedPointTrigSupport.field_b.field_L != 0);
                    stackIn_83_4 = (AchievementUnlockState.field_b != 0);
                    ((PalettedBitmapFont) (Object) stackIn_76_0).drawCentred(BrickPatternTextureOperation.getDiscardResultsPromptSuffix(stackIn_77_1, stackIn_79_2, stackIn_80_3, stackIn_83_4), 321, 329 + MeshVertexNormal.field_c.field_x, 0, -1);
                    if (var8 == 0) {
                      break regionExit1;
                    }
                  }
                  if (10 == this.field_h) {
                    FullscreenStatusDialog.field_Q.drawParagraph(ArchiveLoadProgress.field_m, 62, 250 + MatchingFieldValidator.field_m.field_x, 315, 1000, 0, -1, 0, 0, 3 * MatchingFieldValidator.field_m.field_x / 2);
                    if (var8 == 0) {
                      break regionExit1;
                    }
                  }
                  if (this.field_h != 11) {
                    break regionExit1;
                  }
                  SlopeMagnitudeTextureOperation.loadBenefitsScreenAssets(-1);
                  AccountRequestState.field_a[AccountIdentifierState.field_a].drawTransparent(245, 199);
                  if (RangeRemapTextureOperation.field_t < DitheredSpriteRenderer.field_a.length << 2) {
                    DitheredSpriteRenderer.drawIndexedSpriteWithDither(-(RangeRemapTextureOperation.field_t >> 2) + DitheredSpriteRenderer.field_a.length, AccountRequestState.field_a[TextFieldValidator.field_h], 245, 199, DitheredSpriteRenderer.field_a);
                  }
                  SoftwareRasterizer.drawRectangleOutline(243, 197, AccountRequestState.field_a[0].field_j + 4, 4 + AccountRequestState.field_a[0].field_e, 1);
                  return;
                }
                stackIn_96_0 = (this.field_h == 6) ? 0 : 1;
                var2Lifetime3 = stackIn_96_0;
                this.drawAchievementGallery(var2Lifetime3 != 0, (byte) -128);
                var3 = 168;
                SoftwareRasterizer.drawHorizontalLine(33, var3, 573, 3355443);
                SoftwareRasterizer.drawHorizontalLine(31, 1 + var3, 577, 15116313);
                SoftwareRasterizer.drawHorizontalLine(33, 2 + var3, 573, 3355443);
                var4Lifetime3 = 373;
                SoftwareRasterizer.drawHorizontalLine(33, var4Lifetime3, 573, 3355443);
                SoftwareRasterizer.drawHorizontalLine(31, 1 + var4Lifetime3, 577, 15116313);
                SoftwareRasterizer.drawHorizontalLine(33, var4Lifetime3 + 2, 573, 3355443);
              }
            }
          }
        }
        var2Lifetime1 = 0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (!(var2Lifetime1 < this.field_a.field_i)))) {
          stackOut_103_0 = this.isMenuOptionEnabled(4, var2Lifetime1);
          stackIn_111_0 = stackOut_103_0 ? 1 : 0;
          stackIn_104_0 = stackOut_103_0;
          if (var8 == 0) {
            if (stackIn_104_0) {
              stackIn_108_1 = (~var2Lifetime1 == ~this.field_a.field_g);
              this.drawMenuOption(stackIn_108_1, this.getOptionTop(23, var2Lifetime1), var2Lifetime1, 0);
            }
            var2Lifetime1++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_111_0 = ~this.field_h;
        }
        if (stackIn_111_0 == -10) {
          var2Lifetime2 = DropTargetWidgetContainer.getVisibleLevelHoverIndex(param0 ^ 93);
          if (~LevelWorldIndex.field_a.length == ~AchievementStateRequest.field_k) {
            stackIn_115_0 = 1 + LevelWorldIndex.field_a[AchievementStateRequest.field_k - 1];
          } else {
            stackIn_115_0 = LevelWorldIndex.field_a[AchievementStateRequest.field_k];
          }
          var3 = stackIn_115_0;
          var4Lifetime1 = LevelWorldIndex.field_a[SliderScaleRenderer.field_j];
          if (var4Lifetime1 < var3) {
            stackIn_118_0 = StandardContentDialog.field_ab[var4Lifetime1];
          } else {
            stackIn_118_0 = TorquingTextResources.field_d[AchievementStateRequest.field_k];
          }
          var5Lifetime1 = stackIn_118_0;
          var6 = null;
          if (10 > var2Lifetime2 &&
            var3 < var2Lifetime2) {
            var15 = ContactCandidateSupport.field_d;
            var6 = var15;
            if (UnderlinedTextRenderer.isGuestSession((byte) 46)) {
              var6 = var15 + " " + IsaacCipher.field_i;
            }
            if (2 > var2Lifetime2 ||
              !(StripePatternTextureOperation.field_w <= 0)) {
              var16 = MeshFaceNormal.field_g;
              var6 = var16;
              if (UnderlinedTextRenderer.isGuestSession((byte) 81)) {
                var6 = var16 + " " + IsaacCipher.field_i;
              }
            }
          }
          if (var2Lifetime2 > (var5Lifetime1 + 10)) {
            var6 = MeshVertexNormal.field_b;
            if (UnderlinedTextRenderer.isGuestSession((byte) 115)) {
              var6 = WidgetVisualStyle.field_j;
            }
          }
          if (var6 != null) {
            ClientPresentationSupport.drawWrappedPointerTooltip(false, DirectionalLightingTextureOperation.field_s, 0, (String) (var6), 250, 16777120);
          }
        }
        return;
    }

    private final void handleMenuKeyInput(byte param0) {
        int decompiledRegionSelector0 = 0;
        Throwable decompiledCaughtException = null;
        int var2 = 0;
        Throwable var3 = null;
        int var4 = 0;
        int var2Lifetime1;
        var4 = Torquing.field_u;
        if (UsernameLoginCredentials.field_f == 70) {
          TriangleShadowMask.field_k = TriangleShadowMask.field_k ^ true;
          return;
        }
        try {
          boolean decompiledFrameRemainder2 = true;
          boolean decompiledFrameRemainder1 = true;
          if (MarkerSliderWidget.field_E >= 2 && (9 == this.field_h ||
            0 == this.field_h) && (48 == UsernameLoginCredentials.field_f &&
            FullscreenStatusDialog.field_P[82])) {
            AchievementStateRequest.field_k = LevelWorldIndex.field_a.length;
            decompiledFrameRemainder1 = !(!UnderlinedTextRenderer.field_c);
            if (decompiledFrameRemainder1) {
              StripePatternTextureOperation.field_w = 1;
              CombineTextureOperation.field_s = false;
              AppletHostSupport.field_f = false;
              decompiledFrameRemainder1 = (var4 != 0);
            }
          }
          if (decompiledFrameRemainder1) {
            if ((4 == this.field_h) &&
              (decompiledFrameRemainder1 = !(this.field_a.isPointerHeld((byte) -116)))) {
              if ((104 == UsernameLoginCredentials.field_f) &&
                (decompiledFrameRemainder1 = !(ClippedEllipseRasterizer.field_e <= 0))) {
                ClippedEllipseRasterizer.field_e = ClippedEllipseRasterizer.field_e - 1;
                RichTextLayout.field_m = RichTextLayout.field_m + 298;
                decompiledFrameRemainder1 = (0 == ClippedEllipseRasterizer.field_e);
                if ((decompiledFrameRemainder1) &&
                  (decompiledFrameRemainder1 = (this.field_a.field_g == 0))) {
                  this.field_a.field_g = 2;
                  decompiledFrameRemainder1 = (var4 != 0);
                }
              }
              if (decompiledFrameRemainder1) {
                if ((UsernameLoginCredentials.field_f == 105) &&
                  (decompiledFrameRemainder1 = !(TorquingTextResources.field_b.length <= (ClippedEllipseRasterizer.field_e + 1)))) {
                  RichTextLayout.field_m = RichTextLayout.field_m - 298;
                  ClippedEllipseRasterizer.field_e = ClippedEllipseRasterizer.field_e + 1;
                  decompiledFrameRemainder1 = (TorquingTextResources.field_b.length - 1 == ClippedEllipseRasterizer.field_e);
                  if ((decompiledFrameRemainder1) &&
                    (decompiledFrameRemainder1 = (this.field_a.field_g == 2))) {
                    this.field_a.field_g = 1;
                    decompiledFrameRemainder1 = (var4 != 0);
                  }
                }
                if (decompiledFrameRemainder1) {
                  if ((102 != UsernameLoginCredentials.field_f) &&
                    (decompiledFrameRemainder1 = (103 == UsernameLoginCredentials.field_f))) {
                    var2 = -ClippedEllipseRasterizer.field_e + (-1 + TorquingTextResources.field_b.length);
                    ClippedEllipseRasterizer.field_e = ClippedEllipseRasterizer.field_e + var2;
                    RichTextLayout.field_m = RichTextLayout.field_m - var2 * 298;
                    if (this.field_a.field_g == 2) {
                      this.field_a.field_g = 1;
                    }
                    decompiledFrameRemainder1 = (var4 != 0);
                  }
                  if (decompiledFrameRemainder1) {
                    RichTextLayout.field_m = RichTextLayout.field_m + 298 * ClippedEllipseRasterizer.field_e;
                    ClippedEllipseRasterizer.field_e = 0;
                    decompiledFrameRemainder1 = (this.field_a.field_g == 0);
                    if (decompiledFrameRemainder1) {
                      this.field_a.field_g = 2;
                      decompiledFrameRemainder1 = (var4 != 0);
                    }
                  }
                }
              }
            }
            if ((decompiledFrameRemainder1) &&
              (this.field_h == 3)) {
              if (UsernameLoginCredentials.field_f != 98 &&
                UsernameLoginCredentials.field_f != 99) {
                if (UsernameLoginCredentials.field_f == 96) {
                  if (this.field_a.field_g != -1) {
                    if (!(2 <= this.field_a.field_g)) {
                      this.field_a.selectOption(-this.field_a.field_g + 1, -1);
                      if (var4 != 0) {
                        this.field_a.selectOption(1, -1);
                      }
                    }
                  } else {
                    this.field_a.selectOption(1, -1);
                  }
                  this.field_a.captureCurrentKey(true);
                  decompiledRegionSelector0 = 1;
                  decompiledFrameRemainder2 = false;
                }
                else {
                  decompiledFrameRemainder1 = (UsernameLoginCredentials.field_f == 97);
                  if (decompiledFrameRemainder1) {
                    if (-1 != this.field_a.field_g) {
                      if (!(2 <= this.field_a.field_g)) {
                        this.field_a.selectOption(-this.field_a.field_g + 1, -1);
                        if (var4 != 0) {
                          this.field_a.selectOption(0, -1);
                        }
                      }
                    } else {
                      this.field_a.selectOption(0, -1);
                    }
                    this.field_a.captureCurrentKey(true);
                    decompiledRegionSelector0 = 2;
                    decompiledFrameRemainder2 = false;
                  }
                }
              }
              if ((decompiledFrameRemainder2) &&
                (decompiledFrameRemainder1)) {
                boolean decompiledFrameRemainder0 = true;
                if (this.field_a.field_g == 2) {
                  this.field_a.selectOption(WhirlpoolHasher.field_k, -1);
                  decompiledFrameRemainder0 = (var4 != 0);
                }
                if (decompiledFrameRemainder0) {
                  if (this.field_a.field_g == -1) {
                    if (99 != UsernameLoginCredentials.field_f) {
                      this.field_a.selectOption(WhirlpoolHasher.field_k, -1);
                      if (var4 != 0) {
                        this.field_a.selectOption(2, -1);
                        WhirlpoolHasher.field_k = this.field_a.field_g;
                        this.field_a.selectOption(2, -1);
                      }
                    } else {
                      this.field_a.selectOption(2, -1);
                      if (var4 != 0) {
                        WhirlpoolHasher.field_k = this.field_a.field_g;
                        this.field_a.selectOption(2, -1);
                      }
                    }
                  } else {
                    WhirlpoolHasher.field_k = this.field_a.field_g;
                    this.field_a.selectOption(2, -1);
                  }
                }
                this.field_a.captureCurrentKey(true);
                decompiledRegionSelector0 = 0;
                decompiledFrameRemainder2 = false;
              }
            }
          }
          if (decompiledFrameRemainder2) {
            if (param0 < 65) {
              this.drawHighscoreTable(-115, (byte) 99);
            }
            var2Lifetime1 = this.field_a.field_g;
            if (!ThemedButtonRenderer.field_x[this.field_h]) {
              this.field_a.handleVerticalNavigation(0);
              if (var4 != 0) {
                this.field_a.handleHorizontalNavigation(false);
              }
            } else {
              this.field_a.handleHorizontalNavigation(false);
            }
            if (~var2Lifetime1 != ~this.field_a.field_g &&
              !this.isMenuOptionEnabled(4, this.field_a.field_g)) {
              if (!ThemedButtonRenderer.field_x[this.field_h]) {
                this.field_a.handleVerticalNavigation(0);
                if (var4 != 0) {
                  this.field_a.handleHorizontalNavigation(false);
                }
              } else {
                this.field_a.handleHorizontalNavigation(false);
              }
            }
            decompiledRegionSelector0 = 3;
          }
        } catch (java.lang.Throwable decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          if (this.field_a.field_g != -1) {
            this.activateOptionAtIndex(this.mapSelectionToOptionIndex(-76, this.field_a.field_g), (byte) 109, false);
          }
          throw MenuScreen.<RuntimeException>throwUnchecked(var3);
        }
        if (decompiledRegionSelector0 != 0 &&
          decompiledRegionSelector0 != 1 &&
          decompiledRegionSelector0 != 2) {
          if (this.field_a.field_g != -1) {
            this.activateOptionAtIndex(this.mapSelectionToOptionIndex(-76, this.field_a.field_g), (byte) 109, false);
          }
          return;
        }
        if (this.field_a.field_g == -1) {
          return;
        }
        this.activateOptionAtIndex(this.mapSelectionToOptionIndex(-76, this.field_a.field_g), (byte) 109, false);
    }

    private final int mapSelectionToOptionIndex(int param0, int param1) {
        int var3 = -21 % ((8 - param0) / 51);
        if (this.field_h != 11) {
          return param1;
        }
        if (param1 == -1) {
          return -1;
        }
        return -param1 + 1;
    }

    private final void drawHighscoreTable(int param0, byte param1) {
        int stackIn_34_0 = 0;
        int stackIn_34_1 = 0;
        int var3 = 0;
        String var4 = null;
        int var5 = 0;
        String[] var6 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        String var14 = null;
        String var15 = null;
        String var16 = null;
        String var17 = null;
        int var18 = 0;
        HighscoreTableRequest var19 = null;
        HighscoreTableRequest var20 = null;
        long[] var27 = null;
        int[] var28 = null;
        int var5Lifetime1;
        var18 = Torquing.field_u;
        if (UnderlinedTextRenderer.isGuestSession((byte) 107)) {
          var3 = 90 + param0;
          CubicCurveRasterizer.field_c.drawCentred(RandomLineTextureOperation.field_v, 320, var3 + CubicCurveRasterizer.field_c.field_x, 0, -1);
          var3 = var3 + CubicCurveRasterizer.field_c.field_x * 3;
          CubicCurveRasterizer.field_c.drawParagraph(TriangleShadowMask.field_m, 130, var3, 380, 1000, 0, -1, 1, 0, CubicCurveRasterizer.field_c.field_x * 3 / 2);
          return;
        }
        if (null == IterableNodeHashTable.field_c) {
          IterableNodeHashTable.field_c = SpriteBase.getOrRequestHighscoreTable(11, 3, 1, (byte) 44, 10);
        }
        if (param1 < 45) {
          this.drawHighlightedRoundedPanel(-7, 127, -114, -69, 82, 6, 92, -22);
        }
        regionExit1: {
          boolean decompiledFrameRemainder0 = true;
          var19 = IterableNodeHashTable.field_c;
          var20 = var19;
          if (!var20.field_k) {
            var4 = ReflectionCheckRequest.field_p;
            decompiledFrameRemainder0 = (var18 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (null != var20.field_p) {
              var4 = RandomLineTextureOperation.field_v;
              var5 = DialWidgetRenderer.field_k;
              var6 = var19.field_p[var5];
              var27 = var19.field_m[var5];
              var28 = var19.field_n[var5];
              var9 = 0;
              var10 = 7 + param0;
              var11 = 0;
              scanLoop2: while (true) {
                if (10 >= var11) {
                  stackIn_34_0 = ~var11;
                  stackIn_34_1 = -11;
                  if (var18 != 0) {
                    break regionExit1;
                  }
                  boolean decompiledFrameRemainder1 = true;
                  if (stackIn_34_0 != stackIn_34_1) {
                    if (null == var6[var11]) {
                      var10 += 20;
                      decompiledFrameRemainder1 = false;
                    }
                    else {
                      var12 = 0;
                      if (SpriteBase.matchesCurrentDisplayName(var6[var11], -17310) &&
                        var9 == 0 &&
                        null != IsaacCipher.field_l &&
                        ~var27[var11] == ~IsaacCipher.field_l.field_l &&
                        ~var28[var11] == ~FixedPointTrigSupport.field_b.field_s) {
                        var12 = 2;
                        var9 = 1;
                      }
                      var15 = var11 + 1 + ". ";
                      var13 = var28[var11];
                      var4 = "";
                      var14 = var6[var11];
                    }
                  } else {
                    if (FixedPointTrigSupport.field_b == null) {
                      break scanLoop2;
                    }
                    if (var9 != 0) {
                      break scanLoop2;
                    }
                    var12 = 2;
                    var14 = IntrusiveDequeCursor.field_e;
                    var13 = FixedPointTrigSupport.field_b.field_s;
                    var15 = "";
                  }
                  if (decompiledFrameRemainder1) {
                    CubicCurveRasterizer.field_c.drawRightAligned(var15, 148, var10 + CubicCurveRasterizer.field_c.field_x, var12, -1);
                    var16 = var14;
                    CubicCurveRasterizer.field_c.drawString(var16, 148, CubicCurveRasterizer.field_c.field_x + var10, var12, -1);
                    var17 = Integer.toString(var13);
                    CubicCurveRasterizer.field_c.drawRightAligned(var17, 517, var10 + CubicCurveRasterizer.field_c.field_x, var12, -1);
                    var10 += 20;
                  }
                  var11++;
                  continue;
                }
                break;
              }
              if (var18 != 0) {
                var4 = AchievementProgressUpdate.field_o;
              }
            } else {
              var4 = AchievementProgressUpdate.field_o;
            }
          }
          CubicCurveRasterizer.field_c.drawParagraph(NoisePermutationEntry.field_r, 130, 13 + param0 + 220, 380, 1000, 0, -1, 1, 0, CubicCurveRasterizer.field_c.field_x * 3 / 2);
          stackIn_34_0 = param0;
          stackIn_34_1 = 90;
        }
        var5Lifetime1 = stackIn_34_0 + stackIn_34_1;
        FullscreenStatusDialog.field_Q.drawCentred(var4, 320, var5Lifetime1 + MatchingFieldValidator.field_m.field_x, 4, -1);
    }

    MenuScreen(Torquing param0, int param1) {
        this.field_b = -1;
        this.field_j = -1;
        this.field_e = -1;
        try {
          this.field_c = param0;
          this.field_h = param1;
          this.field_a = new MenuSelectionInput(ThemedButtonRenderer.field_q[param1].length);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "mh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_f = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
