/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GameMenuController {
    static String field_c;
    private MenuSelectionInput field_b;
    private int field_f;
    private int field_e;
    private int field_g;
    static int field_d;
    static int field_a;
    private int field_i;
    static RgbSprite[] field_h;

    private final boolean isMenuOptionEnabled(byte param0, int param1) {
        int var3;
        int var4;
        if (3 == this.field_i) {
          if (0 == param1 &&
            SocketArchiveNetworkClient.field_s == 0) {
            return false;
          }
          if (param1 == 2 &&
            SocketArchiveNetworkClient.field_s == -1 + RecentAwardUnlock.field_k.length) {
            return false;
          }
        }
        var3 = 32 % ((param0 - 19) / 41);
        var4 = AwardListRequest.field_p[this.field_i][param1];
        if (var4 != 20) {
          return true;
        }
        if ((fleas.field_E != 0 ||
          !(ResourceArchive.field_c.field_x >= 15) ||
          !DiskArchiveRequest.isOfflineMode((byte) 62) &&
          !(0 >= MusicPatch.field_q)) && ResourceArchive.field_c.isLevelEnabled(ResourceArchive.field_c.field_x, 98)) {
          return true;
        }
        return false;
    }

    private final void drawLevelCompleteSummary(int param0) {
        int var2 = 160;
        int var3 = 0;
        int var4 = 0;
        MatchingFieldValidator.field_p.drawCentred(LevelProgressRequest.field_l, 320, var2, var3, var4);
        var2 += 40;
        int var5 = CurrentLevelState.field_a;
        if (!(CurrentLevelState.field_a < LevelBackgroundSprites.field_c[fleas.field_E].length)) {
          var5 = -1 + LevelBackgroundSprites.field_c[fleas.field_E].length;
        }
        MatchingFieldValidator.field_p.drawParagraph(ModalDialog.substituteIndexedPlaceholders(DraggableWidgetContainer.field_G, new String[]{FrameTimer.field_c[fleas.field_E][var5]}, true), 170, var2 - 27, 300, 320, var3, var4, 1, 0, MatchingFieldValidator.field_p.field_H);
        var2 += 90;
        MatchingFieldValidator.field_p.drawCentred(ModalDialog.substituteIndexedPlaceholders(ViewportSizingController.field_s, new String[]{Integer.toString(MenuSelectionInput.field_f), Integer.toString((int) AwardListRequest.field_m[fleas.field_E][var5].field_f)}, true), 320, var2, var3, var4);
        var2 += 40;
        MatchingFieldValidator.field_p.drawCentred(ModalDialog.substituteIndexedPlaceholders(SocketConnector.field_h, new String[]{Integer.toString(MenuControl.field_b)}, true), 320, var2, var3, var4);
        int var7 = -113 % ((param0 - 12) / 34);
        String var6 = ModalDialog.substituteIndexedPlaceholders(fleas.field_I, new String[]{WhirlpoolHasher.formatLevelBonusTimer(false)}, true);
        MatchingFieldValidator.field_p.drawCentred(ModalDialog.substituteIndexedPlaceholders(var6, new String[]{"0"}, true), 320, var2 + MatchingFieldValidator.field_p.field_N, var3, var4);
    }

    final void initializeMenuSelection(boolean param0, boolean param1) {
        if (!param1) {
          return;
        }
        int var3 = 0;
        if (this.field_i == 7) {
          var3 = -1;
        }
        if (0 == this.field_i &&
          this.field_b.field_k != -1) {
          var3 = this.field_b.field_k;
        }
        if (1 == this.field_i &&
          this.field_b.field_k != -1 &&
          -1 != Cp1252TextDecoder.field_b) {
          var3 = this.field_b.field_k;
        }
        if (this.field_i == 3) {
          var3 = 2;
        }
        this.field_b.initializeSelection(this.findMenuOptionAt(WeightedLruCache.field_f, LoginCredentials.field_b, (byte) -57), var3, param0, -60);
        this.field_f = -1;
        if (this.field_i == 7) {
          DiskArchiveRequest.resetMembershipScreen(param0, false);
        }
    }

    private final void drawHighscores(int param0) {
        int var9 = 0;
        int var13 = 0;
        String var2;
        BitmapFont var3;
        HighscoreTableRequest var4_ref_ll;
        int var4;
        String[] var5;
        int var7;
        int var8;
        int var10;
        int var11;
        String var12;
        int var14;
        int[] var18;
        regionExit1: {
          var14 = fleas.field_A ? 1 : 0;
          var3 = StripedProgressWidget.field_Q;
          this.drawMenuPreviewSprite(2, AccountDialogState.field_g);
          if (!DiskArchiveRequest.isOfflineMode((byte) 122)) {
            if (NoticeActionState.field_b == null) {
              NoticeActionState.field_b = DialogMessagePane.getOrRequestHighscoreTable(false, 3, 1, 10, 40);
            }
            var4_ref_ll = NoticeActionState.field_b;
            if (!var4_ref_ll.field_l) {
              var2 = RichTextWidget.field_L;
            } else {
              if (null != var4_ref_ll.field_i) {
                var2 = HighscoreSubmission.field_n;
                var5 = var4_ref_ll.field_i[AccountDialogState.field_g];
                var18 = var4_ref_ll.field_p[AccountDialogState.field_g];
                var7 = GameAppletShell.findSubmittedScoreRow(var4_ref_ll, IndexedSpriteState.field_b, 0, AccountDialogState.field_g);
                var8 = 115 + var3.field_H;
                for (var9 = 0; var9 < 10; var9++) {
                  if (var5[var9] != null) {
                    var10 = 0;
                    var11 = var18[var9];
                    if (var9 == var7) {
                      var10 = 16711680;
                    }
                    var12 = var5[var9];
                    var3.drawRightAligned(var9 + 1 + ". ", 180, var8, var10, -1);
                    var3.drawString(var12, 180, var8, var10, -1);
                    var3.drawRightAligned(Integer.toString(var11), 500, var8, var10, -1);
                    for (var13 = 180; var13 < 500; var13 += 2) {
                      SoftwareRasterizer.drawHorizontalLine(var13, 1 + var8, 1, 1);
                    }
                    var2 = "";
                  }
                  var8 += 21;
                }
                if (((MenuControl.field_p != null)) &&
                  ((var7 == -1))) {
                  var3.drawString(PlayerDisplayNameState.field_e, 180, var8, 16711680, -1);
                  var3.drawRightAligned(Integer.toString(MenuControl.field_b), 500, var8, 16711680, -1);
                }
                break regionExit1;
              }
              var2 = ArchiveContainerDecoder.field_e;
            }
          } else {
            var2 = HighscoreSubmission.field_n;
          }
        }
        var4 = 115 - (-var3.field_H - 105);
        var3.drawCentred(var2, 320, var4, 0, -1);
        if (param0 != -1) {
          this.drawHighscores(73);
        }
        if (!DiskArchiveRequest.isOfflineMode((byte) 32)) {
          AccountNameCheck.field_d.drawParagraph(ArchiveContainerDecoder.field_a, 195, -31 + AwardListRequest.field_j[2], 250, 100, 0, -1, 1, 0, AccountNameCheck.field_d.field_N);
        } else {
          var3.drawParagraph(KeyboardSnapshotSupport.field_b, 190, AwardListRequest.field_j[2] - 120, 260, 100, 0, -1, 1, 0, var3.field_N);
        }
    }

    private final void drawMenuPreviewSprite(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        var3 = (-ValidationStatusIcon.field_O[3].field_w + 640) / param0;
        var4 = (480 - ValidationStatusIcon.field_O[3].field_t) / 2;
        var4 += 50;
        var5 = param1 % ValidationStatusIcon.field_O.length;
        if (var5 == 0 ||
          var5 == 1) {
          var4 += 180;
        }
        ValidationStatusIcon.field_O[var5].drawTinted(var3, var4, 16, 13089168);
    }

    final void advanceScrollingMenuSprites(int param0) {
        int var2 = 0;
        int dupTemp$1 = 0;
        int dupTemp$2 = 0;
        int discarded$0 = 0;
        int var3;
        var3 = fleas.field_A ? 1 : 0;
        for (var2 = 0; PlayerDisplayNameState.field_d.length > var2; var2++) {
          dupTemp$1 = PlayerDisplayNameState.field_d[var2] + (2 + var2);
          PlayerDisplayNameState.field_d[var2] = dupTemp$1;
          if (dupTemp$1 > 640) {
            PlayerDisplayNameState.field_d[var2] = -400;
            ContextualRuntimeException.field_g[var2] = ValidationStatusIcon.field_O[this.pickUnusedMenuSpriteIndex(param0 + 399)];
          }
          dupTemp$2 = ByteStorage.field_h[var2] - (2 + var2);
          ByteStorage.field_h[var2] = dupTemp$2;
          if (dupTemp$2 < -400) {
            ByteStorage.field_h[var2] = 1040;
            AccountCreationResultPanel.field_tb[var2] = ValidationStatusIcon.field_O[this.pickUnusedMenuSpriteIndex(TooltipState.bitwiseXor(param0, 399))];
          }
        }
        if (param0 != -400) {
          discarded$0 = this.getMenuOptionX((byte) -118, -47);
        }
    }

    private final int getMenuOptionX(byte param0, int param1) {
        if (2 == this.field_i &&
          !DiskArchiveRequest.isOfflineMode((byte) 73)) {
          if (param1 < 3) {
            return AwardListRequest.field_t[this.field_i] + 180 * param1;
          }
          return 180 + AwardListRequest.field_t[this.field_i];
        }
        if (this.field_i == 3) {
          return AwardListRequest.field_t[this.field_i] + param1 * 160;
        }
        if (param0 != -13) {
          this.field_b = (MenuSelectionInput) null;
        }
        return AwardListRequest.field_t[this.field_i];
    }

    private final void drawGameCompletionScreen(boolean param0) {
        int discarded$0 = 0;
        int var2 = 150;
        MatchingFieldValidator.field_p.drawWaveText(HighscoreSubmission.field_u[0], 320, var2 + 2 * MatchingFieldValidator.field_p.field_N, 0, -1, PacketBuffer.field_j / 3);
        MatchingFieldValidator.field_p.drawWaveText(DiskArchiveRequest.isOfflineMode((byte) 111) ? TypeDescriptorResolver.field_b : HighscoreSubmission.field_u[1], 320, var2 + (int)((double)MatchingFieldValidator.field_p.field_N * 3.5), 0, -1, PacketBuffer.field_j / 3);
        ResizableModalDialog.field_P.draw((640 - ResizableModalDialog.field_P.field_w) / 2, var2 + MatchingFieldValidator.field_p.field_N * 4);
        MatchingFieldValidator.field_p.drawCentred(SocketConnector.field_h + MenuControl.field_b, 320, 200 + var2, 0, -1);
        AccountRegistrationPanel.field_L.updateFireworkBursts(50, 100, 0, -4575, 380);
        ClientNoticeContent.field_a.updateFireworkBursts(50, 100, 0, -4575, 380);
        GzipDecompressor.field_b.updateFireworkBursts(50, 100, 0, -4575, 380);
        IndexedSpriteState.field_i.updateFireworkBursts(50, 100, 540, -4575, 380);
        CrossfadingMidiPcmStream.field_z.updateFireworkBursts(50, 100, 540, -4575, 380);
        FireworkEmitter.field_e.updateFireworkBursts(50, 100, 540, -4575, 380);
        AccountRegistrationPanel.field_L.drawFireworkBursts(1);
        ClientNoticeContent.field_a.drawFireworkBursts(1);
        GzipDecompressor.field_b.drawFireworkBursts(1);
        IndexedSpriteState.field_i.drawFireworkBursts(1);
        CrossfadingMidiPcmStream.field_z.drawFireworkBursts(1);
        FireworkEmitter.field_e.drawFireworkBursts(1);
        if (param0) {
          discarded$0 = this.findMenuOptionAt(24, -60, (byte) 102);
        }
    }

    private final void drawGuestProgressNotice(int param0) {
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_16_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        String var8;
        String var9;
        BitmapFont var10;
        var10 = MatchingFieldValidator.field_p;
        if (param0 != 2758) {
          this.field_e = -80;
        }
        if (DiskArchiveRequest.isOfflineMode((byte) 94)) {
          var3 = 150 + var10.field_N;
          var4 = var10.field_K + (var10.field_y + 4);
          stackIn_7_0 = (fleas.field_L == 0) ? 0 : 1;
          var5 = stackIn_7_0;
          stackIn_10_0 = (MenuControl.field_b == 0) ? 0 : 1;
          var6 = stackIn_10_0;
          if (LevelUnlockState.field_a[1] == 0) {
            stackIn_16_0 = (LevelUnlockState.field_a[0] != 0) ? 1 : 0;
          } else {
            stackIn_16_0 = 1;
          }
          var7 = stackIn_16_0;
          var8 = GuestProgressText.getGuestProgressSummary(param0 ^ -2780, var6 != 0, var5 != 0, var7 != 0);
          if (var8 == null) {
            var8 = "";
          }
          var9 = ResizableModalDialog.field_X + " " + var8;
          var10.drawParagraph(var9, 165, -100 + var3, 310, 215, 0, -1, 1, 2, var10.field_N);
          var10.drawCentred(PendingGameDataQuery.getGuestProgressActionLabel(var6 != 0, -121, var7 != 0, var5 != 0), 320, 90 + (var3 + 3 * var4 + 10), 0, -1);
          var10.drawParagraph(FullscreenStatusDialog.getGuestProgressSignInPrompt(param0 - 2634, var6 != 0, var7 != 0, var5 != 0), 160, 90 + var4 * 4 + (var3 + 10), 320, 100, 0, -1, 1, 0, var10.field_N);
        } else {
          var10.drawCentred(TypeDescriptorResolver.field_b, 320, 240, 0, -1);
          AccountRegistrationPanel.field_L.updateFireworkBursts(50, 100, 0, param0 - 7333, 380);
          ClientNoticeContent.field_a.updateFireworkBursts(50, 100, 0, param0 ^ -6937, 380);
          GzipDecompressor.field_b.updateFireworkBursts(50, 100, 0, -4575, 380);
          IndexedSpriteState.field_i.updateFireworkBursts(50, 100, 540, param0 - 7333, 380);
          CrossfadingMidiPcmStream.field_z.updateFireworkBursts(50, 100, 540, -4575, 380);
          FireworkEmitter.field_e.updateFireworkBursts(50, 100, 540, -4575, 380);
          AccountRegistrationPanel.field_L.drawFireworkBursts(1);
          ClientNoticeContent.field_a.drawFireworkBursts(1);
          GzipDecompressor.field_b.drawFireworkBursts(1);
          IndexedSpriteState.field_i.drawFireworkBursts(1);
          CrossfadingMidiPcmStream.field_z.drawFireworkBursts(1);
          FireworkEmitter.field_e.drawFireworkBursts(1);
        }
    }

    private final void drawAwardsScreen(boolean param0, byte param1) {
        int discarded$0 = 0;
        int incrementValue$1 = 0;
        int var13 = 0;
        int stackIn_5_0 = 0;
        RgbSprite stackIn_16_0 = null;
        int stackIn_54_0 = 0;
        BitmapFont stackIn_56_0 = null;
        String stackIn_57_1 = null;
        int stackIn_59_2;
        int stackIn_59_3;
        int stackIn_60_4;
        RgbSprite stackIn_70_0 = null;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        String var12;
        int var14;
        BitmapFont var15;
        int var4Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        var14 = fleas.field_A ? 1 : 0;
        if (param1 <= 2) {
          discarded$0 = this.findMenuOptionAt(-16, 3, (byte) 34);
        }
        var15 = MatchingFieldValidator.field_p;
        var4 = 164;
        var5 = 110;
        this.drawMenuPreviewSprite(2, AccountRequestState.field_e);
        RegistrationAgreementPane.drawNineSliceFrame(var5 - SoundEffectPlayback.field_k[0].field_r, SoundEffectPlayback.field_k, 91, var4 - SoundEffectPlayback.field_k[0].field_x, SoundEffectPlayback.field_k[6].field_r + (SoundEffectPlayback.field_k[0].field_r + 80) - 8, 312 - (-SoundEffectPlayback.field_k[0].field_x - SoundEffectPlayback.field_k[2].field_x));
        if (!param0) {
          stackIn_5_0 = LevelDefinition.field_b;
        } else {
          stackIn_5_0 = fleas.field_L;
        }
        var6 = stackIn_5_0;
        var7 = 0;
        var8 = -1;
        for (var9 = 0; var9 < WhirlpoolHasher.field_f.length; var9++) {
          regionExit1: {
            if ((var6 & 1 << var9) != 0) {
              HighscorePlayerEntry.field_d[var9].drawQuarterSizeAveraged(var4, var5);
            } else {
              if (param0) {
                break regionExit1;
              }
              if (MusicPatch.field_q <= 0 &&
                ResourceArchive.field_j[var9]) {
                stackIn_16_0 = FireworkEmitter.field_g;
              } else {
                stackIn_16_0 = WeightedCacheEntry.field_u;
              }
              ((RgbSprite) (Object) stackIn_16_0).drawQuarterSizeAveraged(var4, var5);
            }
            if (WeightedLruCache.field_f >= var4 &&
              32 + var4 >= WeightedLruCache.field_f &&
              LoginCredentials.field_b >= var5 &&
              32 + var5 >= LoginCredentials.field_b) {
              SoftwareRasterizer.drawRoundedRectangleOutline(-3 + var4, var5 - 3, 37, 37, 6, 8421504);
              var8 = var9;
            }
            if (this.field_g >= var4 &&
              32 + var4 >= this.field_g &&
              this.field_e >= var5 &&
              var5 + 32 >= this.field_e) {
              if (var9 == this.field_f) {
                this.field_f = -1;
              } else {
                this.field_f = var9;
              }
              this.field_g = -1;
            }
            if (this.field_f == var9) {
              SoftwareRasterizer.drawRoundedRectangleOutline(var4 - 3, -3 + var5, 37, 37, 6, 16777215);
            }
            incrementValue$1 = var7;
            var7++;
            if (incrementValue$1 != 7) {
              var4 += 40;
            } else {
              var7 = 0;
              var4 = 164;
              var5 += 40;
            }
          }
        }
        for (var9Lifetime1 = 0; var9Lifetime1 < 2; var9Lifetime1++) {
          SoftwareRasterizer.drawHorizontalLine(100, var9Lifetime1 * 2 + 200, 440, 1);
        }
        if (this.field_f >= 0) {
          var8 = this.field_f;
        }
        if (var8 != -1) {
          var9Lifetime2 = var15.field_N;
          var15.drawCentred(WhirlpoolHasher.field_f[var8], 320, 230, 0, -1);
          stackIn_54_0 = (0 == (var6 & 1 << var8)) ? 0 : 1;
          var10 = stackIn_54_0;
          stackIn_56_0 = StripedProgressWidget.field_Q;
          if (var10 != 0) {
            stackIn_57_1 = CheckboxWidget.field_M;
          } else {
            stackIn_57_1 = ProxySocketConnector.field_i;
          }
          stackIn_59_2 = 320;
          stackIn_59_3 = StripedProgressWidget.field_Q.field_N + 225;
          if (var10 == 0) {
            stackIn_60_4 = 8388608;
          } else {
            stackIn_60_4 = 24576;
          }
          ((BitmapFont) (Object) stackIn_56_0).drawCentred(stackIn_57_1, stackIn_59_2, stackIn_59_3, stackIn_60_4, -1);
          var11 = 200;
          var11 += 60;
          StripedProgressWidget.field_Q.drawParagraph(NameSuggestionsPanel.field_J[var8], 100, var11, 320, 100, 0, -1, 0, 0, StripedProgressWidget.field_Q.field_N - 7);
          var12 = ClientErrorFormatting.field_a + 100 * ArchiveIndex.field_c[var8];
          var4Lifetime1 = 100;
          var15.drawString(var12, 100, AwardListRequest.field_j[4] - (int)((double)var15.field_N * 1.5), 0, -1);
          var11 = var11 + var9Lifetime2;
          var15.drawString(LinkTextPainter.field_e, 100, -(int)(0.5 * (double)var15.field_N) + AwardListRequest.field_j[4], 0, -1);
          var4Lifetime1 = var4Lifetime1 + var15.stringWidth(LinkTextPainter.field_e);
          for (var13 = 0; ArchiveIndex.field_c[var8] > var13; var13++) {
            FullscreenFocusCanvas.field_a.draw(var4Lifetime1, AwardListRequest.field_j[4] - (-var15.field_K + var15.field_N) - (var15.field_H - (int)((double)var15.field_N * 0.5)));
            var4Lifetime1 = var4Lifetime1 + FullscreenFocusCanvas.field_a.field_w / 3;
          }
          if (var10 != 0) {
            HighscorePlayerEntry.field_d[var8].draw(420, 252);
          } else if (0 < MusicPatch.field_q) {
            WeightedCacheEntry.field_u.draw(420, 252);
          } else {
            if (!ResourceArchive.field_j[var8]) {
              stackIn_70_0 = WeightedCacheEntry.field_u;
            } else {
              stackIn_70_0 = FireworkEmitter.field_g;
            }
            ((RgbSprite) (Object) stackIn_70_0).draw(420, 252);
          }
        } else {
          var15.drawParagraph(PendingControlRequestState.field_d, 165, 200, 310, 100, 0, -1, 1, 0, var15.field_N);
          if (DiskArchiveRequest.isOfflineMode((byte) 90)) {
            var15.drawParagraph(KeyboardSnapshotSupport.field_b, 165, 280, 310, 100, 0, -1, 1, 0, var15.field_N);
          }
        }
    }

    final void drawMenuScreen(int param0) {
        int var2_int = 0;
        int stackIn_73_1 = 0;
        int stackIn_73_2 = 0;
        Object stackIn_74_0;
        boolean stackIn_74_3;
        Object var2;
        Object var3;
        int var4;
        int var5;
        int var4Lifetime1;
        Object var2Lifetime1;
        var5 = fleas.field_A ? 1 : 0;
        ResourceArchive.field_c.field_a = 100;
        if (this.field_i != 1) {
          ArchiveContainerDecoder.field_c.drawOpaque(0, 0);
          for (var2_int = 0; var2_int < ContextualRuntimeException.field_g.length; var2_int++) {
            ContextualRuntimeException.field_g[var2_int].draw(PlayerDisplayNameState.field_d[var2_int], 200 + var2_int * 5);
            AccountCreationResultPanel.field_tb[var2_int].drawFlippedHorizontal(ByteStorage.field_h[var2_int], 200 + 5 * var2_int);
          }
        } else {
          FullscreenNoticeType.drawGameplayBoard(param0 ^ 124);
          SoftwareRasterizer.darkenRectangleHalf(0, 0, 640, 480);
        }
        var2 = null;
        var3 = null;
        var4 = this.field_i;
        if (var4 != 0 &&
          -2 != var4 &&
          1 != var4) {
          if (var4 == 10) {
            if (MenuSelectionInput.field_l[fleas.field_E] / 3 > CurrentLevelState.field_a) {
              var3 = ModalDialogHost.field_E;
            } else {
              if (CurrentLevelState.field_a < MenuSelectionInput.field_l[fleas.field_E] * 2 / 3) {
                var3 = LinkTextPainter.field_g;
              } else {
                var3 = MusicPatchNode.field_s;
              }
            }
            var2Lifetime1 = ModalDialog.field_I;
          } else if (8 == var4) {
            var2Lifetime1 = LevelSelectionArtwork.field_f;
          } else if (var4 == 3) {
            var2Lifetime1 = QuickChatPhraseDefinition.field_v;
            var3 = ReconnectDialogSupport.field_c;
          } else if (2 == var4) {
            var2Lifetime1 = ViewportSizingController.field_g;
            var3 = RasterStateSnapshot.field_k;
          } else if (4 != var4 &&
            var4 != 5) {
            if (var4 == 6) {
              var3 = RasterStateSnapshot.field_k;
              var2Lifetime1 = MusicPatchEnvelope.field_a;
            } else if (9 != var4) {
              var3 = null;
              var2Lifetime1 = null;
            } else {
              var2Lifetime1 = ArchiveConnectionState.field_t;
              var3 = RasterStateSnapshot.field_k;
            }
          } else {
            var2Lifetime1 = ReflectionCheckRequest.field_j;
            var3 = ReconnectDialogSupport.field_c;
          }
        } else {
          var2Lifetime1 = MusicPatchEnvelope.field_a;
        }
        if (var3 != null) {
          ((RgbSprite) (var3)).draw((-((RgbSprite) (var3)).field_x + 640) / 2, 45);
        }
        if (this.field_i != 1 &&
          this.field_i != 7) {
          TriangleMesh.field_C.draw(0, 0);
        }
        if (param0 != 2) {
          field_a = 76;
        }
        if (var2Lifetime1 != null) {
          ((RgbSprite) (var2Lifetime1)).draw((-((RgbSprite) (var2Lifetime1)).field_x + 640) / 2, 10);
        }
        if (this.field_i == 2) {
          this.drawHighscores(-1);
        } else {
          if (this.field_i != 3) {
            if (this.field_i == 4) {
              this.drawAwardsScreen(false, (byte) 60);
            } else {
              if (this.field_i == 5) {
                this.drawAwardsScreen(true, (byte) 116);
              } else {
                if (this.field_i == 6) {
                  this.drawGuestProgressNotice(2758);
                } else {
                  if (this.field_i == 7) {
                    LoginProtocolState.drawMembershipBenefitsScreen(param0 ^ -110);
                    return;
                  }
                  if (8 != this.field_i) {
                    if (this.field_i != 10) {
                      if (this.field_i == 9) {
                        this.drawGameCompletionScreen(false);
                      }
                    } else {
                      this.drawLevelCompleteSummary(param0 ^ 98);
                    }
                  } else {
                    this.drawLevelSelectionScreen(-25155);
                  }
                }
              }
            }
          } else {
            this.drawInstructionsPage((byte) -123);
          }
        }
        for (var4Lifetime1 = 0; this.field_b.field_m > var4Lifetime1; var4Lifetime1++) {
          if (this.isMenuOptionEnabled((byte) 120, var4Lifetime1)) {
            stackIn_73_1 = -1;
            stackIn_73_2 = var4Lifetime1;
            if (var4Lifetime1 != this.field_b.field_k) {
              stackIn_74_0 = this;
              stackIn_74_3 = false;
            } else {
              stackIn_74_0 = this;
              stackIn_74_3 = true;
            }
            this.drawMenuOption(stackIn_73_1, stackIn_73_2, stackIn_74_3);
          }
        }
    }

    private final int getMenuOptionRight(int param0, int param1) {
        if (this.field_i == 2 &&
          !DiskArchiveRequest.isOfflineMode((byte) 32)) {
          return 165 + this.getMenuOptionX((byte) -13, param0);
        }
        if (param1 != -19631) {
          this.drawLevelSelectionScreen(52);
        }
        if (3 == this.field_i) {
          return 150 + this.getMenuOptionX((byte) -13, param0);
        }
        return AwardListRequest.field_l[this.field_i];
    }

    private final int getMenuOptionHeight(int param0, int param1) {
        if (param1 != 1205) {
          this.field_e = -69;
        }
        return 30;
    }

    private final void drawLevelSelectionScreen(int param0) {
        int stackIn_6_0 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8_int;
        LevelDefinition var8;
        int var9_int;
        BitmapFont var9;
        String var10;
        int var11;
        int var6Lifetime1;
        var11 = fleas.field_A ? 1 : 0;
        RegistrationAgreementPane.drawNineSliceFrame(ResourceArchive.field_c.field_a + 22, LoginHandshakeValue.field_b, 93, -4 + ResourceArchive.field_c.field_l, ResourceArchive.field_c.field_d - 17, ResourceArchive.field_c.field_n + 9);
        ResourceArchive.field_c.drawLevelList(-1);
        if (ResourceArchive.field_c.field_i) {
          SoftwareRasterizer.drawRectangleOutlineAlpha(ResourceArchive.field_c.field_l, ResourceArchive.field_c.field_D.field_N + ResourceArchive.field_c.field_a, ResourceArchive.field_c.field_n + 1, ResourceArchive.field_c.field_d - ResourceArchive.field_c.field_D.field_N + 1, 32928, 256);
        }
        stackIn_6_0 = (ResourceArchive.field_c.field_x > LevelUnlockState.field_a[fleas.field_E]) ? 0 : 1;
        var2 = stackIn_6_0;
        var3 = 0;
        if (fleas.field_E == 0 &&
          ResourceArchive.field_c.field_x >= 15 && (DiskArchiveRequest.isOfflineMode((byte) 36) ||
          !(MusicPatch.field_q > 0))) {
          var2 = 0;
          var3 = 1;
        }
        var4 = ResourceArchive.field_c.field_l + ResourceArchive.field_c.field_n + 20;
        var5 = ResourceArchive.field_c.field_D.field_N + ResourceArchive.field_c.field_a;
        var6 = IntHashTable.field_b.field_w / 4;
        var7 = IntHashTable.field_b.field_t / 4;
        RegistrationAgreementPane.drawNineSliceFrame(var5 - 6, LoginHandshakeValue.field_b, param0 + 25267, -6 + var4, ResourceArchive.field_c.field_d - 17, GameAppletSupport.field_a.field_w + 12);
        if (null != IntHashTable.field_b) {
          var8_int = -(FireworkEmitter.field_g.field_x / 4) + var6 / 2 + (var4 + 13);
          var9_int = -(FireworkEmitter.field_g.field_t / 4) + var5 + 14 + var7 / 2;
          if (var2 == 0) {
            SoftwareRasterizer.fillRectangle(var4 + 13, var5 + 14, var6, var7, 1);
            MatchingFieldValidator.field_p.drawCentred(FullscreenNoticeType.field_b, 25 + var4 + 13, 30 + var5 + 14, 0, -1);
            MatchingFieldValidator.field_p.drawCentred(FullscreenNoticeType.field_b, var6 + var4 - 12, -15 + (var5 - (-var7 - 14)), 0, -1);
            WeightedCacheEntry.field_u.drawHalfSize(var8_int, var9_int);
          } else {
            IntHashTable.field_b.drawQuarterSizeAveraged(var4 + 13, var5 + 14);
          }
          if (var3 != 0) {
            FireworkEmitter.field_g.drawHalfSize(var8_int, var9_int);
          }
          GameAppletSupport.field_a.draw(var4, var5);
          var5 = var5 + (20 + var7);
        }
        if (param0 != -25155) {
          return;
        }
        var6Lifetime1 = GameAppletSupport.field_a.field_w;
        var5 += 15;
        var8 = AwardListRequest.field_m[fleas.field_E][ResourceArchive.field_c.field_x];
        MouseInputHandler.field_e.draw(-(MouseInputHandler.field_e.field_x / 2) + (var6Lifetime1 / 2 + var4), var5);
        if (ResourceArchive.field_c.field_d + ResourceArchive.field_c.field_a >= 397) {
          MouseInputHandler.field_e.drawFlippedVertical(var6Lifetime1 / 2 + (var4 - MouseInputHandler.field_e.field_x / 2), -20 + (ResourceArchive.field_c.field_d + ResourceArchive.field_c.field_a));
        }
        var9 = StripedProgressWidget.field_Q;
        var5 = var5 + (20 + var9.field_N);
        var9.drawCentred(ResourceArchive.field_c.field_z[ResourceArchive.field_c.field_x], var4 + var6Lifetime1 / 2, var5, 1, -1);
        if (var2 != 0) {
          var5 = var5 + (var9.field_N + 15);
          var9.drawCentred(ModalDialog.substituteIndexedPlaceholders(TutorialHintText.field_b, new String[]{Integer.toString((int) var8.field_f)}, true), var4 + var6Lifetime1 / 2, var5, 1, -1);
          var5 = var5 + var9.field_N;
          var9.drawCentred(ModalDialog.substituteIndexedPlaceholders(fleas.field_H, new String[]{Integer.toString((int) var8.field_e)}, true), var4 + var6Lifetime1 / 2, var5, 1, -1);
        } else {
          var10 = QuickChatPhraseRepository.field_b;
          var5 += 10;
          if (var3 != 0) {
            var10 = TintedButtonPainter.field_u;
          }
          AccountNameCheck.field_d.drawParagraph(var10, var4 + 5, var5, -10 + var6Lifetime1, var7, 1, -1, 0, 0, AccountNameCheck.field_d.field_N);
          if (DiskArchiveRequest.isOfflineMode((byte) 125)) {
            var5 = var5 + AccountNameCheck.field_d.field_N * 3;
            AccountNameCheck.field_d.drawParagraph(IsaacRandom.field_m, var4 + 5, var5, -10 + var6Lifetime1, var7, 1, -1, 0, 0, AccountNameCheck.field_d.field_N);
          }
        }
        return;
    }

    private final int pickUnusedMenuSpriteIndex(int param0) {
        int var2;
        int var3;
        var3 = fleas.field_A ? 1 : 0;
        var2 = param0;
        while (true) {
          if (var2 > 0 &&
            ContextualRuntimeException.field_g[0] != ValidationStatusIcon.field_O[var2] &&
            ContextualRuntimeException.field_g[1] != ValidationStatusIcon.field_O[var2] &&
            AccountCreationResultPanel.field_tb[0] != ValidationStatusIcon.field_O[var2] &&
            AccountCreationResultPanel.field_tb[1] != ValidationStatusIcon.field_O[var2]) {
            return var2;
          }
          var2 = ModalDialog.nextBoundedRandomInt((byte) -115, fleas.field_F, ValidationStatusIcon.field_O.length);
        }
    }

    private final void drawMenuOption(int param0, int param1, boolean param2) {
        int stackIn_17_0 = 0;
        int var5;
        int var6;
        int var7;
        String var8;
        int var9;
        int var10;
        RgbSprite[] var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        BitmapFont var17;
        BitmapFont var18;
        var16 = fleas.field_A ? 1 : 0;
        var17 = MatchingFieldValidator.field_p;
        var18 = var17;
        var5 = this.getMenuOptionY(param1, (byte) 118);
        var6 = this.getMenuOptionX((byte) -13, param1);
        var7 = AwardListRequest.field_p[this.field_i][param1];
        var8 = DualLinkNode.field_i[var7];
        if (var8 == null) {
          var8 = "ERROR: missing text";
        }
        var9 = this.getMenuOptionRight(param1, -19631) - var6;
        var10 = this.getMenuOptionHeight(param1, 1205) + 2;
        var11 = SpriteGeometry.field_z;
        if (param2) {
          var11 = LevelSelectionArtwork.field_b;
        }
        if (8 <= var7 &&
          var7 <= 10 &&
          param1 == AccountDialogState.field_g) {
          var11 = DequeWidgetContainer.field_E;
        }
        if (6 == this.field_i) {
          var6 = var6 + var9 / 2;
          var9 = 20 + var18.stringWidth(var8);
          var6 = var6 - var9 / 2;
        }
        RegistrationAgreementPane.drawNineSliceFrame(var5, var11, 86, var6, var10, var9);
        stackIn_17_0 = (!param2) ? 0 : 1;
        var12 = stackIn_17_0;
        if (var7 == 19 &&
          StripedProgressWidget.field_D.field_k) {
          var12 = 2;
        }
        if (param0 != -1) {
          return;
        }
        var13 = 0;
        if (SpriteGeometry.field_z != null) {
          var13 = -var17.field_K + (var10 - SpriteGeometry.field_z[0].field_r - SpriteGeometry.field_z[6].field_r) - var18.field_H;
        }
        var14 = 0;
        if (SpriteGeometry.field_z != null &&
          SpriteGeometry.field_z[0] != null) {
          var14 = SpriteGeometry.field_z[0].field_r;
        }
        var15 = var18.field_H + var5 + (var14 + (var13 >> 1));
        var15 -= 3;
        if (var7 == 12) {
          ModalDialogHost.field_G.field_l = (-AwardListRequest.field_t[this.field_i] + AwardListRequest.field_l[this.field_i]) / 2 + (-20 + AwardListRequest.field_t[this.field_i]);
          ModalDialogHost.field_G.field_a = var15 - 13;
          ModalDialogHost.field_G.drawSlider((byte) 72);
          ModalDialogHost.field_G.field_w.field_v = 6;
          var18.drawRightAligned(var8, ModalDialogHost.field_G.field_l, var15, var12, -1);
        } else {
          if (13 == var7) {
            WeightedCacheEntry.field_w.field_l = (-AwardListRequest.field_t[this.field_i] + AwardListRequest.field_l[this.field_i]) / 2 + AwardListRequest.field_t[this.field_i] - 20;
            WeightedCacheEntry.field_w.field_a = var15 - 13;
            WeightedCacheEntry.field_w.drawSlider((byte) 72);
            var18.drawRightAligned(var8, WeightedCacheEntry.field_w.field_l, var15, var12, -1);
          } else {
            var18.drawCentred(var8, var6 + (var9 >> 1), var15, var12, -1);
          }
        }
        return;
    }

    private final void handleMenuOptionInput(boolean param0, byte param1, int param2) {
        int stackIn_48_0 = 0;
        int stackIn_54_0 = 0;
        int stackIn_124_0 = 0;
        int stackIn_131_0 = 0;
        int stackIn_150_0 = 0;
        int stackIn_175_0 = 0;
        boolean stackIn_187_0 = false;
        int stackIn_190_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        int[] var11;
        var7 = fleas.field_A ? 1 : 0;
        if (param1 >= -24) {
          this.drawMenuOption(-100, 39, false);
        }
        var5 = AwardListRequest.field_p[this.field_i][param2];
        if (this.field_b.isActivationRequested(120) &&
          var5 != 12 &&
          var5 != 13) {
          LevelSelectionList.playSoundEffect(FrameTimer.field_b[0], (byte) -84);
        }
        regionExit1: {
          var6 = var5;
          if (var6 != 0 &&
            21 != var6) {
            if (1 == var6) {
              if (!(!this.field_b.isActivationRequested(-17))) {
                PendingBinarySubmission.switchMenuScreen(-1, param0, -86);
                stackIn_54_0 = (0 < MusicPatch.field_q) ? 0 : 7;
                ImageProducerRasterBuffer.field_m = stackIn_54_0;
              }
            } else {
              if (var6 == 5) {
                if (!(!this.field_b.isActivationRequested(111))) {
                  PendingBinarySubmission.switchMenuScreen(0, param0, -79);
                }
              } else {
                if (16 == var6) {
                  if (!(!this.field_b.isActivationRequested(-38))) {
                    PendingBinarySubmission.switchMenuScreen(7, param0, 69);
                    var11 = LevelUnlockState.field_a;
                    LevelUnlockState.field_a[1] = 0;
                    fleas.field_L = 0;
                    LevelDefinition.field_b = 0;
                    var11[0] = 0;
                    LevelSelectionArtwork.field_e.clear(1);
                  }
                } else {
                  if (var6 == 14) {
                    if (!(!this.field_b.isActivationRequested(109))) {
                      PendingBinarySubmission.switchMenuScreen(4, param0, 99);
                      ImageProducerRasterBuffer.field_m = this.field_i;
                      AccountRequestState.field_e = ModalDialog.nextBoundedRandomInt((byte) -115, fleas.field_F, ValidationStatusIcon.field_O.length);
                    }
                  } else {
                    if (var6 == 3) {
                      if (!(!this.field_b.isActivationRequested(103))) {
                        SocketArchiveNetworkClient.field_s = 0;
                        PendingBinarySubmission.switchMenuScreen(3, param0, 75);
                        ImageProducerRasterBuffer.field_m = this.field_i;
                      }
                    } else {
                      if (var6 == 6) {
                        if (this.field_b.isActivationRequested(-64)) {
                          PendingBinarySubmission.switchMenuScreen(ImageProducerRasterBuffer.field_m, param0, 14);
                          break regionExit1;
                        }
                      } else {
                        if (var6 == 2) {
                          if (!(!this.field_b.isActivationRequested(125))) {
                            PendingBinarySubmission.switchMenuScreen(2, param0, -127);
                          }
                          break regionExit1;
                        }
                        if (var6 != 12) {
                          if (var6 == 13) {
                            var4 = CrossfadingMidiPcmStream.field_D;
                            if (this.field_b.isHomePressed(-115)) {
                              ClientMusicAndChatSupport.setMusicVolume(-104, 0);
                            }
                            if (this.field_b.isEndPressed((byte) -29)) {
                              ClientMusicAndChatSupport.setMusicVolume(-99, 256);
                            }
                            if (this.field_b.isLeftPressed(96)) {
                              TypeDescriptorResolver.decreaseMusicVolume((byte) -102);
                            }
                            if (this.field_b.isRightPressed(-23670)) {
                              DualLinkNode.increaseMusicVolume((byte) 93);
                            }
                            if (this.field_b.isPointerHeld(false)) {
                              WeightedCacheEntry.field_w.updateSliderDrag(94);
                              if (WeightedCacheEntry.field_w.field_g) {
                                ClientMusicAndChatSupport.setMusicVolume(-119, WeightedCacheEntry.field_w.field_A);
                              } else {
                                if (WeightedCacheEntry.field_w.field_l <= WeightedLruCache.field_f) {
                                  ClientMusicAndChatSupport.setMusicVolume(-107, 256);
                                } else {
                                  ClientMusicAndChatSupport.setMusicVolume(-118, 0);
                                }
                              }
                            }
                            if (var4 != CrossfadingMidiPcmStream.field_D) {
                              WeightedCacheEntry.field_w.field_A = CrossfadingMidiPcmStream.field_D;
                              LevelSelectionList.playSoundEffect(FrameTimer.field_b[1], (byte) -84);
                              break regionExit1;
                            }
                          } else {
                            if (4 == var6) {
                              if (this.field_b.isActivationRequested(119)) {
                                if (ResourceArchive.field_p != null) {
                                  IntrusiveNode.exitFullscreenMode(false);
                                } else {
                                  var6 = param0 ? 1 : 0;
                                  EditableTextField.configureNoticeThemeAndDisplay(320, (byte) 78, MatchingFieldValidator.field_p.field_K + MatchingFieldValidator.field_p.field_y, LevelSelectionArtwork.field_b, 8, 2, MatchingFieldValidator.field_p, SpriteGeometry.field_z, 240, MatchingFieldValidator.field_p.field_y, var6 != 0, 8);
                                }
                                break regionExit1;
                              }
                            } else {
                              switch (var6) {
                                case 9:
                                  if (this.field_b.isActivationRequested(-28)) {
                                    AccountDialogState.field_g = 1;
                                    break regionExit1;
                                  }
                                  break;
                                case 15:
                                  if (!this.field_b.isActivationRequested(118)) {
                                    break regionExit1;
                                  }
                                  if (this.field_i != 4 &&
                                    this.field_i != 2) {
                                    if (this.field_i != 6 &&
                                      this.field_i != 9) {
                                      if (8 == this.field_i) {
                                        LinkTextPainter.startMenuTransition(this.field_i, this.field_i, false);
                                      } else {
                                        if (this.field_i != 7) {
                                          break;
                                        }
                                        HighscorePlayerEntry.openSubscriptionPage((byte) 77, BoundedRandomAccessFile.getApplet((byte) -66));
                                      }
                                    } else {
                                      stackIn_150_0 = (fleas.field_L == 0) ? 2 : 5;
                                      LinkTextPainter.startMenuTransition(stackIn_150_0, 6, false);
                                    }
                                    break regionExit1;
                                  }
                                  LinkTextPainter.startMenuTransition(this.field_i, this.field_i, false);
                                  break regionExit1;
                                case 11:
                                  if (!this.field_b.isActivationRequested(108)) {
                                    break regionExit1;
                                  }
                                  if (ResourceArchive.field_p != null) {
                                    IntrusiveNode.exitFullscreenMode(false);
                                  }
                                  DisplayMode.openQuitPage(BoundedRandomAccessFile.getApplet((byte) -51), -80);
                                  break regionExit1;
                                case 19:
                                  if (this.field_b.isActivationRequested(106)) {
                                    if (!(StripedProgressWidget.field_D.field_k)) {
                                      GameLoginRequestState.resumeLevelAfterPrompt(-25319);
                                      PendingBinarySubmission.switchMenuScreen(-1, param0, -126);
                                      stackIn_175_0 = (MusicPatch.field_q > 0) ? 0 : 7;
                                      ImageProducerRasterBuffer.field_m = stackIn_175_0;
                                    }
                                    break regionExit1;
                                  }
                                  break;
                                case 20:
                                  if (!this.field_b.isActivationRequested(111)) {
                                    break regionExit1;
                                  }
                                  IndexedSpriteState.field_b = null;
                                  NoticeActionState.field_b = null;
                                  MenuControl.field_p = new GameScoreTracker();
                                  CurrentLevelState.field_a = ResourceArchive.field_c.field_x;
                                  if (ResourceArchive.field_c.field_x <= LevelUnlockState.field_a[fleas.field_E] &&
                                    ResourceArchive.field_c.isLevelEnabled(ResourceArchive.field_c.field_x, 110)) {
                                    QuickChatPhraseRepository.startSelectedLevel((byte) -39);
                                    stackIn_187_0 = (CurrentLevelState.field_a == 0);
                                    TrigonometricLookupTables.field_g = stackIn_187_0;
                                    PendingBinarySubmission.switchMenuScreen(-1, param0, 45);
                                    stackIn_190_0 = (MusicPatch.field_q > 0) ? 0 : 7;
                                    ImageProducerRasterBuffer.field_m = stackIn_190_0;
                                    break regionExit1;
                                  }
                                  if (AccountDialogState.field_e != ResourceArchive.field_c.field_z[ResourceArchive.field_c.field_x]) {
                                    break regionExit1;
                                  }
                                  ImageProducerRasterBuffer.field_m = this.field_i;
                                  PendingBinarySubmission.switchMenuScreen(7, param0, 43);
                                  break regionExit1;
                                default:
                                  break regionExit1;
                                case 22:
                                  if (this.field_b.isActivationRequested(-76)) {
                                    if (this.field_i != 9 &&
                                      6 != this.field_i) {
                                      if (CurrentLevelState.field_a + 1 < AwardListRequest.field_m[fleas.field_E].length && (fleas.field_E != 0 ||
                                        !(MusicPatch.field_q <= 0) ||
                                        !(CurrentLevelState.field_a + 1 >= 15))) {
                                        PendingBinarySubmission.switchMenuScreen(-1, param0, 101);
                                        break regionExit1;
                                      }
                                      if (!DiskArchiveRequest.isOfflineMode((byte) 109)) {
                                        MenuControl.field_p.queueHighscoreSubmission(-1);
                                      }
                                      NoticeActionState.field_b = null;
                                      PendingBinarySubmission.switchMenuScreen(9, param0, -93);
                                    } else {
                                      if (DiskArchiveRequest.isOfflineMode((byte) 64)) {
                                        PendingBinarySubmission.switchMenuScreen(6, param0, 81);
                                      } else {
                                        if (fleas.field_L == 0) {
                                          PendingBinarySubmission.switchMenuScreen(2, param0, -66);
                                        } else {
                                          PendingBinarySubmission.switchMenuScreen(5, param0, 29);
                                        }
                                      }
                                      break regionExit1;
                                    }
                                  }
                                  break;
                                case 18:
                                  if (this.field_b.isActivationRequested(125)) {
                                    if (!(!this.isMenuOptionEnabled((byte) -94, param2))) {
                                      SocketArchiveNetworkClient.field_s = SocketArchiveNetworkClient.field_s + 1;
                                    }
                                    break regionExit1;
                                  }
                                  break;
                                case 17:
                                  if (this.field_b.isActivationRequested(-23)) {
                                    if (!(!this.isMenuOptionEnabled((byte) -97, param2))) {
                                      SocketArchiveNetworkClient.field_s = SocketArchiveNetworkClient.field_s - 1;
                                    }
                                    break regionExit1;
                                  }
                                  break;
                                case 10:
                                  if (this.field_b.isActivationRequested(107)) {
                                    AccountDialogState.field_g = 2;
                                    break regionExit1;
                                  }
                                  break;
                                case 8:
                                  if (this.field_b.isActivationRequested(116)) {
                                    AccountDialogState.field_g = 0;
                                    break regionExit1;
                                  }
                                  break;
                                case 7:
                                  if (this.field_b.isActivationRequested(-80)) {
                                    if (DiskArchiveRequest.isOfflineMode((byte) 68)) {
                                      if ((DiskArchiveRequest.isOfflineMode((byte) 72) ||
                                        !(MusicPatch.field_q > 0)) &&
                                        IsaacRandom.hasProgressToSave(true)) {
                                        stackIn_124_0 = 6;
                                      } else {
                                        stackIn_124_0 = 0;
                                      }
                                      PendingBinarySubmission.switchMenuScreen(stackIn_124_0, param0, -84);
                                    } else {
                                      MenuControl.field_p.queueHighscoreSubmission(-1);
                                      NoticeActionState.field_b = null;
                                      if (fleas.field_L == 0) {
                                        PendingBinarySubmission.switchMenuScreen(2, param0, -70);
                                      } else {
                                        PendingBinarySubmission.switchMenuScreen(5, param0, 57);
                                      }
                                    }
                                    if (MusicPatch.field_q > 0) {
                                      ImageProducerRasterBuffer.field_m = 0;
                                    } else {
                                      if (!IsaacRandom.hasProgressToSave(true)) {
                                        ImageProducerRasterBuffer.field_m = 0;
                                      } else {
                                        stackIn_131_0 = 7;
                                        ImageProducerRasterBuffer.field_m = stackIn_131_0;
                                      }
                                    }
                                    break regionExit1;
                                  }
                                  break;
                              }
                            }
                          }
                        } else {
                          var4 = ByteArrayPoolSupport.field_d;
                          if (this.field_b.isHomePressed(-63)) {
                            AwardListRequest.setSoundEffectVolume(true, 0);
                          }
                          if (this.field_b.isEndPressed((byte) -29)) {
                            AwardListRequest.setSoundEffectVolume(true, 256);
                          }
                          if (this.field_b.isLeftPressed(96)) {
                            FireworkBurst.decreaseSoundEffectVolume(-9340);
                          }
                          if (this.field_b.isRightPressed(-23670)) {
                            ContextualRuntimeException.increaseSoundEffectVolume(-32);
                          }
                          if (this.field_b.isPointerHeld(false)) {
                            ModalDialogHost.field_G.updateSliderDrag(103);
                            if (ModalDialogHost.field_G.field_g) {
                              AwardListRequest.setSoundEffectVolume(true, ModalDialogHost.field_G.field_A);
                            } else {
                              if (ModalDialogHost.field_G.field_l <= WeightedLruCache.field_f) {
                                AwardListRequest.setSoundEffectVolume(true, 256);
                              } else {
                                AwardListRequest.setSoundEffectVolume(true, 0);
                              }
                            }
                          }
                          if (ByteArrayPoolSupport.field_d != var4) {
                            ModalDialogHost.field_G.field_A = ByteArrayPoolSupport.field_d;
                            LevelSelectionList.playSoundEffect(FrameTimer.field_b[1], (byte) -84);
                            break regionExit1;
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
            break regionExit1;
          }
          if (this.field_b.isActivationRequested(111)) {
            stackIn_48_0 = (var5 == 0) ? 0 : 1;
            fleas.field_E = stackIn_48_0;
            AccountNameAvailabilityValidator.refreshLevelSelectionEntries(-6359);
            PendingBinarySubmission.switchMenuScreen(8, param0, -67);
          }
        }
    }

    private final int findMenuOptionAt(int param0, int param1, byte param2) {
        int var5 = 0;
        int var6 = 0;
        int var7 = fleas.field_A ? 1 : 0;
        int var4 = -12 % ((param2 + 6) / 33);
        for (var5 = 0; var5 < AwardListRequest.field_p[this.field_i].length; var5++) {
          var6 = this.getMenuOptionY(var5, (byte) 127);
          if (this.isMenuOptionEnabled((byte) 87, var5) &&
            !(this.getMenuOptionX((byte) -13, var5) > param0) &&
            !(this.getMenuOptionRight(var5, -19631) <= param0) &&
            param1 >= var6 &&
            !(var6 + this.getMenuOptionHeight(var5, 1205) <= param1)) {
            return var5;
          }
        }
        return -1;
    }

    final void updateMenuInput(byte param0) {
        StringBuilder discarded$0 = null;
        int stackIn_4_0 = 0;
        boolean stackIn_5_1 = false;
        int stackIn_42_0 = 0;
        int var2;
        int var3;
        var3 = fleas.field_A ? 1 : 0;
        this.advanceScrollingMenuSprites(-400);
        if (this.field_i == 7) {
          stackIn_4_0 = 26;
          stackIn_5_1 = (HighscorePlayerEntry.requestConnectionAndCheckReady((byte) 78)) ? false : true;
          var2 = TriangleMesh.updateMembershipSlides(stackIn_4_0, stackIn_5_1);
          if (var2 == 3) {
            if (null != ResourceArchive.field_p) {
              IntrusiveNode.exitFullscreenMode(false);
            }
            HighscorePlayerEntry.openSubscriptionPage((byte) 77, BoundedRandomAccessFile.getApplet((byte) -99));
          }
          if (var2 == 1) {
            PendingBinarySubmission.switchMenuScreen(0, false, 40);
          }
          if (var2 != 2) {
            return;
          }
          PendingBinarySubmission.switchMenuScreen(0, true, param0 - 134);
          return;
        }
        if (this.field_i == 0) {
          fleas.field_L = 0;
        }
        if (this.field_i == 8) {
          ResourceArchive.field_c.updateLevelListInput(param0 ^ 121);
          if (ResourceArchive.field_c.field_J) {
            HighscoreTableRequest.renderSelectedLevelPreview(param0 ^ 330);
          }
          if (0 <= ResourceArchive.field_c.field_x &&
            ResourceArchive.field_c.field_x < ResourceArchive.field_c.field_z.length) {
            discarded$0 = new StringBuilder(ResourceArchive.field_c.field_z[ResourceArchive.field_c.field_x]);
          } else {
            DualLinkNode.field_i[20] = RankingRequest.field_o;
          }
        }
        if (this.field_i == 3) {
          DequeWidgetContainer.field_A.field_t = IntHashTable.field_f;
          DequeWidgetContainer.field_A.updateToggleInput(106);
          IntHashTable.field_f = DequeWidgetContainer.field_A.field_t;
        }
        if (this.field_i == 10) {
          if (ProxyAuthenticationRequiredException.field_b <= 30) {
            if (0 < ProxyAuthenticationRequiredException.field_b) {
              MenuControl.field_p.addLevelPoints(param0 - 150, ProxyAuthenticationRequiredException.field_b);
              ProxyAuthenticationRequiredException.field_b = 0;
            }
          } else {
            ProxyAuthenticationRequiredException.field_b = ProxyAuthenticationRequiredException.field_b - 30;
            MenuControl.field_p.addLevelPoints(-116, 30);
          }
          MenuControl.field_p.bankLevelScore(false);
          DiskArchiveRequest.field_y = DiskArchiveRequest.field_y + 1;
        }
        while (SecondaryNodeDeque.pollKeyboardEvent(-97)) {
          if (FireworkParticle.field_a != 13) {
            this.handleMenuKeyEvent((byte) 72);
            if (-1 == this.field_b.field_k) {
              continue;
            }
            this.handleMenuOptionInput(false, (byte) -44, this.field_b.field_k);
            continue;
          }
          if (1 == this.field_i) {
            PendingBinarySubmission.switchMenuScreen(-1, false, -96);
            stackIn_42_0 = (MusicPatch.field_q <= 0) ? 7 : 0;
            ImageProducerRasterBuffer.field_m = stackIn_42_0;
            continue;
          }
          if (6 == this.field_i) {
            continue;
          }
          PendingBinarySubmission.switchMenuScreen(ImageProducerRasterBuffer.field_m, false, 126);
        }
        this.field_b.updatePointerSelection(112, this.findMenuOptionAt(GameAudioResources.field_d, EmailValidationError.field_e, (byte) 41), this.findMenuOptionAt(WeightedLruCache.field_f, LoginCredentials.field_b, (byte) 103));
        if (param0 != 26) {
          this.drawMenuPreviewSprite(-77, 70);
        }
        if (this.field_b.field_k != -1) {
          this.handleMenuOptionInput(true, (byte) -99, this.field_b.field_k);
        }
        if (ProxySocketConnector.field_r != 0) {
          this.field_g = GameAudioResources.field_d;
          this.field_e = EmailValidationError.field_e;
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 9973) {
          return;
        }
        field_c = null;
        field_h = null;
    }

    private final void handleMenuKeyEvent(byte param0) {
        int stackIn_30_0 = 0;
        int stackIn_33_0 = 0;
        LevelSelectionList stackIn_56_0 = null;
        boolean stackIn_57_1 = false;
        int var2;
        int var3;
        int var4;
        var4 = fleas.field_A ? 1 : 0;
        if (2 == this.field_i &&
          !DiskArchiveRequest.isOfflineMode((byte) 34)) {
          if (96 == FireworkParticle.field_a) {
            if (this.field_b.field_k > 0) {
              if (this.field_b.field_k != 3) {
                this.field_b.selectOption(-1 + this.field_b.field_k, (byte) -120);
              }
            } else {
              this.field_b.selectOption(2, (byte) -102);
            }
          }
          if (FireworkParticle.field_a == 97) {
            if (this.field_b.field_k < 2) {
              this.field_b.selectOption(1 + this.field_b.field_k, (byte) -123);
            } else {
              if (2 == this.field_b.field_k) {
                this.field_b.selectOption(0, (byte) -111);
              }
            }
          }
          if (FireworkParticle.field_a == 99) {
            if (this.field_b.field_k >= 0 &&
              2 >= this.field_b.field_k) {
              this.field_b.selectOption(3, (byte) -97);
            } else {
              this.field_b.selectOption(AccountDialogState.field_g, (byte) -117);
            }
          }
          if (FireworkParticle.field_a == 98) {
            if (this.field_b.field_k != 3) {
              this.field_b.selectOption(3, (byte) -106);
            } else {
              this.field_b.selectOption(AccountDialogState.field_g, (byte) -79);
            }
          }
          this.field_b.captureCurrentKey(-13093);
          return;
        }
        if (this.field_i != 3) {
          if (8 == this.field_i) {
            if (FireworkParticle.field_a != 96 &&
              FireworkParticle.field_a != 97) {
              if (ResourceArchive.field_c.field_i) {
                return;
              }
            } else {
              stackIn_56_0 = ResourceArchive.field_c;
              stackIn_57_1 = !(ResourceArchive.field_c.field_i);
              stackIn_56_0.field_i = stackIn_57_1;
            }
          }
          this.field_b.handleVerticalNavigation(0);
          if (param0 < 21) {
            field_a = 42;
          }
          return;
        }
        stackIn_30_0 = (SocketArchiveNetworkClient.field_s != 0) ? 0 : 1;
        var2 = stackIn_30_0;
        stackIn_33_0 = (RecentAwardUnlock.field_k.length - 1 != SocketArchiveNetworkClient.field_s) ? 0 : 1;
        var3 = stackIn_33_0;
        if ((var2 != 0 ||
          var3 != 0) && (96 == FireworkParticle.field_a ||
          97 == FireworkParticle.field_a)) {
          this.field_b.handleHorizontalNavigation(-42);
          if (var2 != 0 &&
            this.field_b.field_k == 0) {
            this.field_b.handleHorizontalNavigation(-125);
            return;
          }
          if (var3 != 0 &&
            2 == this.field_b.field_k) {
            this.field_b.handleHorizontalNavigation(-78);
          }
          return;
        }
        this.field_b.handleHorizontalNavigation(-46);
        return;
    }

    private final void drawInstructionsPage(byte param0) {
        int discarded$0 = 0;
        int stackIn_6_0 = 0;
        RgbSprite[] stackIn_14_0 = null;
        int stackIn_15_1 = 0;
        RgbSprite[] stackIn_17_0 = null;
        int stackIn_18_1 = 0;
        RgbSprite[] stackIn_23_0 = null;
        int stackIn_24_1 = 0;
        RgbSprite[] stackIn_26_0 = null;
        int stackIn_27_1 = 0;
        RgbSprite[] stackIn_31_0 = null;
        int stackIn_32_1 = 0;
        RgbSprite[] stackIn_41_0 = null;
        int stackIn_42_1 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        BitmapFont var9;
        BitmapFont var10;
        int var3Lifetime1;
        var8 = fleas.field_A ? 1 : 0;
        var9 = AccountNameCheck.field_d;
        var10 = var9;
        this.drawMenuPreviewSprite(2, SocketArchiveNetworkClient.field_s);
        var10.drawRightAligned(NanoFrameTimer.formatPageCount((byte) 85, 1 + SocketArchiveNetworkClient.field_s, RecentAwardUnlock.field_k.length), 530, 110, 1, 16777215);
        AgeValidator.field_s[6][3] = 310;
        MatchingFieldValidator.field_p.drawString(ValidationStatusWidget.field_R[SocketArchiveNetworkClient.field_s], 95, 145, 0, -1);
        for (var3 = 0; var3 < RecentAwardUnlock.field_k[SocketArchiveNetworkClient.field_s].length; var3++) {
          var9.drawParagraph(RecentAwardUnlock.field_k[SocketArchiveNetworkClient.field_s][var3], 95 + MarkerSliderPainter.field_a[SocketArchiveNetworkClient.field_s][var3], AgeValidator.field_s[SocketArchiveNetworkClient.field_s][var3], -MarkerSliderPainter.field_a[SocketArchiveNetworkClient.field_s][var3] + 450, 50, 2105392, -1, 0, 0, var10.field_N);
        }
        stackIn_6_0 = ((19 & PacketBuffer.field_j) >>> 4 != 0) ? 0 : 1;
        var3Lifetime1 = stackIn_6_0;
        var4 = (PacketBuffer.field_j >>> 5) % TerrainBackdropSprites.field_a.length;
        if (param0 > -82) {
          discarded$0 = this.getMenuOptionRight(-42, 28);
        }
        if (SocketArchiveNetworkClient.field_s == 0) {
          DequeWidgetContainer.field_A.field_l = 265;
          DequeWidgetContainer.field_A.field_a = 320;
          DequeWidgetContainer.field_A.drawSpriteToggle((byte) -107);
        } else {
          boolean decompiledFrameRemainder0 = true;
          if (SocketArchiveNetworkClient.field_s == 1) {
            QuickChatPhraseDefinition.field_t[2].draw(105, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][1] - 2);
            MidiNoteMask.drawClippedSpriteFrame(AgeValidator.field_s[SocketArchiveNetworkClient.field_s][1] + 2, 0, 109, var4);
            QuickChatPhraseDefinition.field_t[3].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][2] + 1);
            QuickChatPhraseDefinition.field_t[4].draw(116, 1 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][2]);
            for (var5 = 4; var5 <= 6; var5++) {
              var6 = 88 + MarkerSliderPainter.field_a[SocketArchiveNetworkClient.field_s][var5];
              var7 = AgeValidator.field_s[SocketArchiveNetworkClient.field_s][var5] + 7;
              SoftwareRasterizer.fillCircle(var6, var7, 3, 1);
            }
          } else {
            if (2 == SocketArchiveNetworkClient.field_s) {
              QuickChatPhraseDefinition.field_t[1].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][1] + 3);
              QuickChatPhraseDefinition.field_t[2].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][2] + 3);
              MidiNoteMask.drawClippedSpriteFrame(AgeValidator.field_s[SocketArchiveNetworkClient.field_s][2] + 7, 0, 99, var4);
              QuickChatPhraseDefinition.field_t[3].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][3] + 3);
              QuickChatPhraseDefinition.field_t[11].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][4] + 12);
              QuickChatPhraseDefinition.field_t[5].draw(95, 3 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][4]);
              QuickChatPhraseDefinition.field_t[6].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][5] + 6);
              stackIn_41_0 = QuickChatPhraseDefinition.field_t;
              if (var3Lifetime1 != 0) {
                stackIn_42_1 = 8;
              } else {
                stackIn_42_1 = 9;
              }
              ((RgbSprite) (Object) stackIn_41_0[stackIn_42_1]).draw(95, 6 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][6]);
            } else {
              if (SocketArchiveNetworkClient.field_s != 3) {
                if (SocketArchiveNetworkClient.field_s != 4) {
                  if ((SocketArchiveNetworkClient.field_s == 5 ||
                    SocketArchiveNetworkClient.field_s == 6)) {
                    for (var5 = 0; var5 < AgeValidator.field_s[SocketArchiveNetworkClient.field_s].length; var5++) {
                      var6 = MarkerSliderPainter.field_a[SocketArchiveNetworkClient.field_s][var5] + 88;
                      var7 = 7 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][var5];
                      SoftwareRasterizer.fillCircle(var6, var7, 3, 1);
                    }
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  QuickChatPhraseDefinition.field_t[19].draw(95, 3 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][1]);
                  QuickChatPhraseDefinition.field_t[20].draw(111, 3 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][2]);
                  QuickChatPhraseDefinition.field_t[23].draw(95, 3 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][2]);
                  QuickChatPhraseDefinition.field_t[21].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][3] + 3);
                  stackIn_31_0 = QuickChatPhraseDefinition.field_t;
                  if (var3Lifetime1 == 0) {
                    stackIn_32_1 = 26;
                  } else {
                    stackIn_32_1 = 22;
                  }
                  ((RgbSprite) (Object) stackIn_31_0[stackIn_32_1]).draw(95, 6 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][4]);
                  QuickChatPhraseDefinition.field_t[24].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][5] + 3);
                  QuickChatPhraseDefinition.field_t[25].draw(95, 3 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][6]);
                }
              } else {
                QuickChatPhraseDefinition.field_t[10].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][1] + 3);
                stackIn_14_0 = QuickChatPhraseDefinition.field_t;
                if (var3Lifetime1 != 0) {
                  stackIn_15_1 = 13;
                } else {
                  stackIn_15_1 = 27;
                }
                ((RgbSprite) (Object) stackIn_14_0[stackIn_15_1]).draw(95, -5 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][2]);
                stackIn_17_0 = QuickChatPhraseDefinition.field_t;
                if (var3Lifetime1 != 0) {
                  stackIn_18_1 = 14;
                } else {
                  stackIn_18_1 = 28;
                }
                ((RgbSprite) (Object) stackIn_17_0[stackIn_18_1]).draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][3] + 3);
                QuickChatPhraseDefinition.field_t[30].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][4] + 3);
                var5 = (int)((double)PacketBuffer.field_j / 2.0 % 16.0 * 2.0);
                if (var5 > 16) {
                  var5 = -var5 + 32;
                }
                QuickChatPhraseDefinition.field_t[15].draw(95, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][4] + (3 + var5));
                stackIn_23_0 = QuickChatPhraseDefinition.field_t;
                if (var3Lifetime1 != 0) {
                  stackIn_24_1 = 16;
                } else {
                  stackIn_24_1 = 29;
                }
                ((RgbSprite) (Object) stackIn_23_0[stackIn_24_1]).draw(95, 3 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][5]);
                stackIn_26_0 = QuickChatPhraseDefinition.field_t;
                if (var3Lifetime1 != 0) {
                  stackIn_27_1 = 17;
                } else {
                  stackIn_27_1 = 31;
                }
                ((RgbSprite) (Object) stackIn_26_0[stackIn_27_1]).draw(95, 3 + AgeValidator.field_s[SocketArchiveNetworkClient.field_s][6]);
                LevelProgressUpdate.drawShadedTerrainTilePreview(var4, -121, AgeValidator.field_s[SocketArchiveNetworkClient.field_s][7] + 3, 95);
              }
            }
          }
        }
    }

    private final int getMenuOptionY(int param0, byte param1) {
        if (this.field_i == 2 &&
          !DiskArchiveRequest.isOfflineMode((byte) 97)) {
          if (param0 < 3) {
            return AwardListRequest.field_j[this.field_i];
          }
          return AwardListRequest.field_j[this.field_i] + AwardListRequest.field_r[this.field_i];
        }
        if (this.field_i == 3) {
          return AwardListRequest.field_j[this.field_i];
        }
        if (param1 <= 117) {
          field_a = -121;
        }
        return AwardListRequest.field_r[this.field_i] * param0 + AwardListRequest.field_j[this.field_i];
    }

    GameMenuController(int param0) {
        this.field_g = -1;
        this.field_f = -1;
        this.field_i = param0;
        this.field_b = new MenuSelectionInput(AwardListRequest.field_p[param0].length);
    }

    static {
        field_c = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
    }
}
