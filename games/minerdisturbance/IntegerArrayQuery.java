/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntegerArrayQuery extends IntrusiveNode {
    int[] field_r;
    static boolean field_q;
    int field_n;
    static int[] field_o;
    static int field_p;

    final static boolean drawAchievementGrid(boolean param0, byte param1, boolean param2, int param3, boolean param4) {
        int var25 = 0;
        int[] stackIn_4_0 = null;
        int stackIn_12_0 = 0;
        int stackIn_33_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        Object var25_ref = null;
        int var26 = 0;
        int[] var27 = null;
        int[] var28 = null;
        int[] var30 = null;
        int[] var33 = null;
        int var9Lifetime1;
        int var10Lifetime1;
        int var18Lifetime1;
        var26 = MinerDisturbance.field_ab;
        try {
          param3 = 640 + (-param3 - 640);
          MineStoryText.field_c.draw(param3 + (320 - (MineStoryText.field_c.field_x >> 1)), 15);
          var6 = -33 % ((-13 - param1) / 33);
          if (!param0) {
            stackIn_4_0 = LoginMethodPreference.field_d;
          } else {
            stackIn_4_0 = MidiPcmStream.field_x;
          }
          var30 = stackIn_4_0;
          var28 = var30;
          var27 = var28;
          var33 = var27;
          var7 = 420;
          if (var27 == null) {
            ArchiveIndex.drawNineSliceFrame(80, 326, param3 + (640 - var7) / 2, var7, (byte) 121, IndexedSpriteState.field_d);
            return false;
          }
          var8 = 0;
          for (var9 = 33; var9 >= 0; var9--) {
            stackIn_12_0 = (!DiskCacheWorker.isBitSet(var9, var30, -827843803)) ? 0 : 1;
            var10 = stackIn_12_0;
            if (var10 != 0 ||
              !param0 &&
              !IntrusiveNode.field_k[var9] &&
              (!IntrusiveNode.field_e[var9] ||
              !(PlaceMythEditorTool.field_a <= 0))) {
              var8++;
            }
          }
          var9Lifetime1 = (-1 + var8) / 9;
          var10Lifetime1 = 20 * (var9Lifetime1 * 9 + (-var8 + 9));
          var11 = 32 * (1 - var9Lifetime1 + 3);
          var12 = 145 + param3;
          var13 = 126;
          var14 = 0;
          var15 = -1;
          if (AccountFormState.field_c == 3) {
            var7 = 480;
          }
          ArchiveIndex.drawNineSliceFrame(80, 262 + 32 * var9Lifetime1, param3 + (640 - var7) / 2, var7, (byte) 16, IndexedSpriteState.field_d);
          if (param0 &&
            !PlaceSilverOreEditorTool.hasNonzeroAchievementWord(var30, -1)) {
            DisplaySupport.field_b.drawString(Bzip2State.field_K, 110 + param3 + 60, 166, 16610816, -1);
            return false;
          }
          stackIn_33_0 = (AchievementPopupEntry.field_o != 1) ? 0 : 1;
          var16 = stackIn_33_0;
          var17 = 0;
          for (var18 = 0; CipherPacketBuffer.field_A.length > var18; var18++) {
            boolean decompiledFrameRemainder0 = true;
            if (DiskCacheWorker.isBitSet(var18, var33, -827843803)) {
              MineMenuBackdrop.field_c[var18].drawQuarterSize(var12, var13);
            } else {
              decompiledFrameRemainder0 = !(param0);
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameRemainder0 = !(IntrusiveNode.field_k[var18]))) {
                if (PlaceMythEditorTool.field_a <= 0) {
                  decompiledFrameRemainder0 = !(IntrusiveNode.field_e[var18]);
                  if (decompiledFrameRemainder0) {
                    AccountTextSupport.field_c.drawQuarterSize(var12, var13);
                  }
                } else {
                  AccountTextSupport.field_c.drawQuarterSize(var12, var13);
                }
              }
            }
            if (decompiledFrameRemainder0) {
              if (RasterTargetSnapshot.field_w >= var12 &&
                var12 + 32 >= RasterTargetSnapshot.field_w &&
                var13 <= NodeHashTableIterator.field_e &&
                NodeHashTableIterator.field_e <= 32 + var13) {
                if (CheckboxWidgetRenderer.field_c < 0) {
                  PlaceWalrusEditorTool.field_d[0].draw(var12 - 16, -8 + var13);
                  if (CheckboxWidgetRenderer.field_c < 10) {
                    PlaceWalrusEditorTool.field_d[TitleMusicAndTextSupport.field_c / 4 % 5].draw(-16 + var12, -8 + var13);
                  }
                }
                var15 = var18;
              }
              if (DialogFadeOutState.field_e == var18) {
                if (CheckboxWidgetRenderer.field_c >= 0) {
                  if (CheckboxWidgetRenderer.field_c >= 5) {
                    PlaceWalrusEditorTool.field_d[CheckboxWidgetRenderer.field_c].draw(var12 - 16, -8 + var13);
                  } else {
                    PlaceWalrusEditorTool.field_d[0].draw(-16 + var12, var13 - 8);
                    PlaceWalrusEditorTool.field_d[CheckboxWidgetRenderer.field_c].draw(var12 - 16, -8 + var13);
                  }
                } else {
                  AccountDialogHostState.field_d[4].draw(var12 - 1, -4 + var13);
                }
              }
              var14++;
              if (var14 != 9) {
                var12 += 40;
              } else {
                var13 += 32;
                var12 = 145 + param3;
                var17++;
                if (var9Lifetime1 == var17) {
                  var12 = var12 + var10Lifetime1;
                }
                var14 = 0;
                if (!param2) {
                  var13 += 5;
                }
              }
            }
          }
          var18Lifetime1 = -var11 + 314;
          if (DialogFadeOutState.field_e >= 0) {
            var15 = DialogFadeOutState.field_e;
          }
          var19 = 105 + param3;
          if (var15 != -1) {
            MineAchievementMenu.field_d.drawCentred(CipherPacketBuffer.field_A[var15], param3 + 320, var18Lifetime1, 0, -1);
            var20 = MineAchievementMenu.field_d.field_G + 3;
            var21 = 30 + (278 - var11);
            var22 = DiskCacheWorker.isBitSet(var15, var33, -827843803) ? 1 : 0;
            if (var22 == 0) {
              AccountTextSupport.field_c.draw(30 + var19, var21 + 7);
              var21 += 30;
              PrintMineValueAction.field_a.drawString(MinerMarket.field_e, 150 + var19, var21, 33023, -1);
            } else {
              MineMenuBackdrop.field_c[var15].draw(var19 + 30, 7 + var21);
              var21 += 30;
              PrintMineValueAction.field_a.drawString(ClientNoticeAndMouseSupport.field_f, 50 + (var19 + 150), var21, 33023, -1);
            }
            var21 += 23;
            var23 = 440 - var11;
            var24 = 30 - var11 + 380;
            if (IntrusiveNode.field_j[var15] &&
              var22 == 0) {
              MineAchievementMenu.field_d.drawParagraph(MineAudioAndAssetSupport.field_b, 290 + param3, var21 - var20, 215, 480, 1, -1, 0, 0, var20);
            } else {
              var21 = var21 + MineAchievementMenu.field_d.field_N * MineAchievementMenu.field_d.drawParagraph(MineAchievementDescriptions.field_g[var15], 290 + param3, var21 - var20, 215, 480, 1, -1, 0, 0, var20);
              if (param4 &&
                AccountNameSuggestionSupport.field_a[var15] != null) {
                var21 += 10;
                var25_ref = null;
                if (var16 == 0 && (var15 == 3 ||
                  var15 == 1 ||
                  var15 == 0 ||
                  var15 == 2)) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -118, AccountNameSuggestionSupport.field_a[var15], new String[]{CanvasSupport.formatLocalizedFixedPointNumber(0, AccountFormState.field_c, true, (long)MineScoreAndPlayerAssets.field_c, true)});
                }
                if (var16 != 0 && (var15 == 14 ||
                  var15 == 15 ||
                  16 == var15 ||
                  var15 == 17 ||
                  25 == var15)) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -119, AccountNameSuggestionSupport.field_a[var15], new String[]{CanvasSupport.formatLocalizedFixedPointNumber(0, AccountFormState.field_c, true, (long)MineScoreAndPlayerAssets.field_c, true)});
                }
                if (var15 == 4) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -73, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[0]});
                }
                if (5 == var15) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -95, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[1]});
                }
                if (var15 == 6) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -84, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[2]});
                }
                if (var15 == 7) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -77, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[3]});
                }
                if (8 == var15 ||
                  13 == var15) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -121, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[4]});
                }
                if (var16 != 0 &&
                  var15 == 18) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -113, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[5]});
                }
                if (var15 == 9) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -113, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + MidiNoteMask.field_p});
                }
                if (var15 == 11) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -127, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + WidgetTheme.field_q});
                }
                if (var15 == 12) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -81, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + SingleChildWidgetContainer.field_H});
                }
                if (var16 != 0 &&
                  var15 == 19) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -124, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + ClientStartupSupport.field_b});
                }
                if (var16 != 0 &&
                  var15 == 21) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -73, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + ClientStartupSupport.field_e});
                }
                if (var16 != 0 &&
                  24 == var15) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -107, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + TextHotspotBounds.field_r});
                }
                if (var16 != 0 &&
                  28 == var15) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -124, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + PlaceIronOreEditorTool.field_d});
                }
                if (var16 != 0 &&
                  var15 == 27) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -75, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + LabeledWidgetContainer.countSeenMineHints((byte) -50), "35"});
                }
                if (var16 != 0 &&
                  var15 == 31) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -92, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + BufferedRandomAccessFile.field_h / 50});
                }
                if (var16 != 0 &&
                  var15 == 26) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -83, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + IntrusiveNode.field_a * 100 / 2800});
                }
                if (33 == var15) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -121, AccountNameSuggestionSupport.field_a[var15], new String[]{SoundCache.formatElapsedTime((byte) 115)});
                }
                if (var25_ref != null) {
                  MineAchievementMenu.field_d.drawParagraph((String) (var25_ref), 290 + param3, -var20 + var24, 215, 480, 8947848, -1, 0, 0, var20);
                }
              }
            }
            for (var25 = 0; IntrusiveNode.field_m[var15] > var25; var25++) {
              TextFieldValidator.field_e.drawQuarterSize(var25 * 10 + 165 + var19, var24);
            }
            MineAchievementMenu.field_d.drawRightAligned(DelimitedTextRecord.field_q, -130 + (var19 + 505), var23 + (-MineAchievementMenu.field_d.field_I - MineAchievementMenu.field_d.field_E), 1, -1);
            MineAchievementMenu.field_d.drawCentred(Integer.toString(IntrusiveNode.field_i[var15]), -31 + (-130 + var19) + 505, var23, 1, -1);
          } else {
            MineAchievementMenu.field_d.drawCentred(PlaceDiamondOreEditorTool.field_d, param3 + 320, var18Lifetime1, 0, -1);
          }
          return !(0 > var15);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var5), "jb.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private IntegerArrayQuery() throws Throwable {
        throw new Error();
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 110) {
          return;
        }
        field_o = null;
    }

    static {
        field_o = new int[]{128, 180};
        field_p = 500;
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static boolean drawAchievementGridWithIntGuard(boolean param0, int param1, boolean param2, int param3, boolean param4) {
        int var25 = 0;
        int[] stackIn_4_0 = null;
        int stackIn_12_0 = 0;
        int stackIn_33_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        Object var25_ref = null;
        int var26 = 0;
        int[] var27 = null;
        int[] var28 = null;
        int[] var30 = null;
        int[] var33 = null;
        int var9Lifetime1;
        int var10Lifetime1;
        int var18Lifetime1;
        var26 = MinerDisturbance.field_ab;
        try {
          param3 = 640 + (-param3 - 640);
          MineStoryText.field_c.draw(param3 + (320 - (MineStoryText.field_c.field_x >> 1)), 15);
          var6 = -33 % ((-13 - param1) / 33);
          if (!param0) {
            stackIn_4_0 = LoginMethodPreference.field_d;
          } else {
            stackIn_4_0 = MidiPcmStream.field_x;
          }
          var30 = stackIn_4_0;
          var28 = var30;
          var27 = var28;
          var33 = var27;
          var7 = 420;
          if (var27 == null) {
            ArchiveIndex.drawNineSliceFrame(80, 326, param3 + (640 - var7) / 2, var7, (byte) 121, IndexedSpriteState.field_d);
            return false;
          }
          var8 = 0;
          for (var9 = 33; var9 >= 0; var9--) {
            stackIn_12_0 = (!DiskCacheWorker.isBitSet(var9, var30, -827843803)) ? 0 : 1;
            var10 = stackIn_12_0;
            if (var10 != 0 ||
              !param0 &&
              !IntrusiveNode.field_k[var9] &&
              (!IntrusiveNode.field_e[var9] ||
              !(PlaceMythEditorTool.field_a <= 0))) {
              var8++;
            }
          }
          var9Lifetime1 = (-1 + var8) / 9;
          var10Lifetime1 = 20 * (var9Lifetime1 * 9 + (-var8 + 9));
          var11 = 32 * (1 - var9Lifetime1 + 3);
          var12 = 145 + param3;
          var13 = 126;
          var14 = 0;
          var15 = -1;
          if (AccountFormState.field_c == 3) {
            var7 = 480;
          }
          ArchiveIndex.drawNineSliceFrame(80, 262 + 32 * var9Lifetime1, param3 + (640 - var7) / 2, var7, (byte) 16, IndexedSpriteState.field_d);
          if (param0 &&
            !PlaceSilverOreEditorTool.hasNonzeroAchievementWord(var30, -1)) {
            DisplaySupport.field_b.drawString(Bzip2State.field_K, 110 + param3 + 60, 166, 16610816, -1);
            return false;
          }
          stackIn_33_0 = (AchievementPopupEntry.field_o != 1) ? 0 : 1;
          var16 = stackIn_33_0;
          var17 = 0;
          for (var18 = 0; CipherPacketBuffer.field_A.length > var18; var18++) {
            boolean decompiledFrameRemainder0 = true;
            if (DiskCacheWorker.isBitSet(var18, var33, -827843803)) {
              MineMenuBackdrop.field_c[var18].drawQuarterSize(var12, var13);
            } else {
              decompiledFrameRemainder0 = !(param0);
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameRemainder0 = !(IntrusiveNode.field_k[var18]))) {
                if (PlaceMythEditorTool.field_a <= 0) {
                  decompiledFrameRemainder0 = !(IntrusiveNode.field_e[var18]);
                  if (decompiledFrameRemainder0) {
                    AccountTextSupport.field_c.drawQuarterSize(var12, var13);
                  }
                } else {
                  AccountTextSupport.field_c.drawQuarterSize(var12, var13);
                }
              }
            }
            if (decompiledFrameRemainder0) {
              if (RasterTargetSnapshot.field_w >= var12 &&
                var12 + 32 >= RasterTargetSnapshot.field_w &&
                var13 <= NodeHashTableIterator.field_e &&
                NodeHashTableIterator.field_e <= 32 + var13) {
                if (CheckboxWidgetRenderer.field_c < 0) {
                  PlaceWalrusEditorTool.field_d[0].draw(var12 - 16, -8 + var13);
                  if (CheckboxWidgetRenderer.field_c < 10) {
                    PlaceWalrusEditorTool.field_d[TitleMusicAndTextSupport.field_c / 4 % 5].draw(-16 + var12, -8 + var13);
                  }
                }
                var15 = var18;
              }
              if (DialogFadeOutState.field_e == var18) {
                if (CheckboxWidgetRenderer.field_c >= 0) {
                  if (CheckboxWidgetRenderer.field_c >= 5) {
                    PlaceWalrusEditorTool.field_d[CheckboxWidgetRenderer.field_c].draw(var12 - 16, -8 + var13);
                  } else {
                    PlaceWalrusEditorTool.field_d[0].draw(-16 + var12, var13 - 8);
                    PlaceWalrusEditorTool.field_d[CheckboxWidgetRenderer.field_c].draw(var12 - 16, -8 + var13);
                  }
                } else {
                  AccountDialogHostState.field_d[4].draw(var12 - 1, -4 + var13);
                }
              }
              var14++;
              if (var14 != 9) {
                var12 += 40;
              } else {
                var13 += 32;
                var12 = 145 + param3;
                var17++;
                if (var9Lifetime1 == var17) {
                  var12 = var12 + var10Lifetime1;
                }
                var14 = 0;
                if (!param2) {
                  var13 += 5;
                }
              }
            }
          }
          var18Lifetime1 = -var11 + 314;
          if (DialogFadeOutState.field_e >= 0) {
            var15 = DialogFadeOutState.field_e;
          }
          var19 = 105 + param3;
          if (var15 != -1) {
            MineAchievementMenu.field_d.drawCentred(CipherPacketBuffer.field_A[var15], param3 + 320, var18Lifetime1, 0, -1);
            var20 = MineAchievementMenu.field_d.field_G + 3;
            var21 = 30 + (278 - var11);
            var22 = DiskCacheWorker.isBitSet(var15, var33, -827843803) ? 1 : 0;
            if (var22 == 0) {
              AccountTextSupport.field_c.draw(30 + var19, var21 + 7);
              var21 += 30;
              PrintMineValueAction.field_a.drawString(MinerMarket.field_e, 150 + var19, var21, 33023, -1);
            } else {
              MineMenuBackdrop.field_c[var15].draw(var19 + 30, 7 + var21);
              var21 += 30;
              PrintMineValueAction.field_a.drawString(ClientNoticeAndMouseSupport.field_f, 50 + (var19 + 150), var21, 33023, -1);
            }
            var21 += 23;
            var23 = 440 - var11;
            var24 = 30 - var11 + 380;
            if (IntrusiveNode.field_j[var15] &&
              var22 == 0) {
              MineAchievementMenu.field_d.drawParagraph(MineAudioAndAssetSupport.field_b, 290 + param3, var21 - var20, 215, 480, 1, -1, 0, 0, var20);
            } else {
              var21 = var21 + MineAchievementMenu.field_d.field_N * MineAchievementMenu.field_d.drawParagraph(MineAchievementDescriptions.field_g[var15], 290 + param3, var21 - var20, 215, 480, 1, -1, 0, 0, var20);
              if (param4 &&
                AccountNameSuggestionSupport.field_a[var15] != null) {
                var21 += 10;
                var25_ref = null;
                if (var16 == 0 && (var15 == 3 ||
                  var15 == 1 ||
                  var15 == 0 ||
                  var15 == 2)) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -118, AccountNameSuggestionSupport.field_a[var15], new String[]{CanvasSupport.formatLocalizedFixedPointNumber(0, AccountFormState.field_c, true, (long)MineScoreAndPlayerAssets.field_c, true)});
                }
                if (var16 != 0 && (var15 == 14 ||
                  var15 == 15 ||
                  16 == var15 ||
                  var15 == 17 ||
                  25 == var15)) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -119, AccountNameSuggestionSupport.field_a[var15], new String[]{CanvasSupport.formatLocalizedFixedPointNumber(0, AccountFormState.field_c, true, (long)MineScoreAndPlayerAssets.field_c, true)});
                }
                if (var15 == 4) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -73, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[0]});
                }
                if (5 == var15) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -95, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[1]});
                }
                if (var15 == 6) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -84, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[2]});
                }
                if (var15 == 7) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -77, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[3]});
                }
                if (8 == var15 ||
                  13 == var15) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -121, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[4]});
                }
                if (var16 != 0 &&
                  var15 == 18) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -113, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + DiskCacheWorker.field_g[5]});
                }
                if (var15 == 9) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -113, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + MidiNoteMask.field_p});
                }
                if (var15 == 11) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -127, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + WidgetTheme.field_q});
                }
                if (var15 == 12) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -81, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + SingleChildWidgetContainer.field_H});
                }
                if (var16 != 0 &&
                  var15 == 19) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -124, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + ClientStartupSupport.field_b});
                }
                if (var16 != 0 &&
                  var15 == 21) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -73, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + ClientStartupSupport.field_e});
                }
                if (var16 != 0 &&
                  24 == var15) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -107, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + TextHotspotBounds.field_r});
                }
                if (var16 != 0 &&
                  28 == var15) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -124, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + PlaceIronOreEditorTool.field_d});
                }
                if (var16 != 0 &&
                  var15 == 27) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -75, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + LabeledWidgetContainer.countSeenMineHints((byte) -50), "35"});
                }
                if (var16 != 0 &&
                  var15 == 31) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -92, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + BufferedRandomAccessFile.field_h / 50});
                }
                if (var16 != 0 &&
                  var15 == 26) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -83, AccountNameSuggestionSupport.field_a[var15], new String[]{"" + IntrusiveNode.field_a * 100 / 2800});
                }
                if (33 == var15) {
                  var25_ref = DefaultTextStyle.substituteIndexedPlaceholders((byte) -121, AccountNameSuggestionSupport.field_a[var15], new String[]{SoundCache.formatElapsedTime((byte) 115)});
                }
                if (var25_ref != null) {
                  MineAchievementMenu.field_d.drawParagraph((String) (var25_ref), 290 + param3, -var20 + var24, 215, 480, 8947848, -1, 0, 0, var20);
                }
              }
            }
            for (var25 = 0; IntrusiveNode.field_m[var15] > var25; var25++) {
              TextFieldValidator.field_e.drawQuarterSize(var25 * 10 + 165 + var19, var24);
            }
            MineAchievementMenu.field_d.drawRightAligned(DelimitedTextRecord.field_q, -130 + (var19 + 505), var23 + (-MineAchievementMenu.field_d.field_I - MineAchievementMenu.field_d.field_E), 1, -1);
            MineAchievementMenu.field_d.drawCentred(Integer.toString(IntrusiveNode.field_i[var15]), -31 + (-130 + var19) + 505, var23, 1, -1);
          } else {
            MineAchievementMenu.field_d.drawCentred(PlaceDiamondOreEditorTool.field_d, param3 + 320, var18Lifetime1, 0, -1);
          }
          return !(0 > var15);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var5), "jb.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }
}
