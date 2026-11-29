/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameScreen {
    static int keyQueueWrite;
    static ModalDialogHost field_b;
    private int field_c;
    MenuSelectionState field_e;
    private int field_h;
    static boolean mouseMoved;
    private int field_d;
    private int field_g;

    final void tickGameScreen(int param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        LevelData var7;
        int var8;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        var8 = TrackController.field_F ? 1 : 0;
        TrackTileSprites.field_o = TrackTileSprites.field_o + 1;
        if (MenuLevelViews.field_f[this.field_c] != null) {
          MenuLevelViews.field_f[this.field_c].tick(true, 90);
        }
        var2 = this.getLevelListTargetScroll((byte) 125);
        var3 = SecondaryNodeQueueWithCursor.field_b - var2;
        if (param0 != -99) {
          return;
        }
        if (var3 > 0) {
          var3 = (var3 << 3) - var3 >> 3;
        } else {
          if (var3 < 0) {
            var3 = -(var3 + (-var3 << 3) >> 3);
          }
        }
        SecondaryNodeQueueWithCursor.field_b = var3 + var2;
        while (MidiInstrumentPatch.pollKeyboardEvent(127)) {
          this.handleMenuKeyboardInput((byte) -55);
        }
        this.field_e.updateMenuSelection(-118, this.findMenuItemAt((byte) 6, MouseXAndInputSupport.mouseX, MouseYAndWeekdayNames.mouseY), this.findMenuItemAt((byte) 6, ContentTransitionDialog.clickX, ArchiveSourceManager.clickY));
        if (this.field_e.field_e != -1) {
          this.activateMenuItem(this.field_e.field_e, false, true);
        }
        if (this.field_c == 2 ||
          this.field_c == 3) {
          var4 = -1;
          var5 = -1;
          if (MouseXAndInputSupport.mouseX >= 576 &&
            MouseXAndInputSupport.mouseX < 602) {
            if (67 <= MouseYAndWeekdayNames.mouseY &&
              MouseYAndWeekdayNames.mouseY < 93) {
              var4 = 0;
            }
            if (MouseYAndWeekdayNames.mouseY >= 431 &&
              457 > MouseYAndWeekdayNames.mouseY) {
              var4 = 1;
            }
          }
          if (null != this.findLevelListEntryAt(MouseXAndInputSupport.mouseX, 2600, MouseYAndWeekdayNames.mouseY)) {
            var4 = 2;
          }
          if (ContentTransitionDialog.clickX >= 576 &&
            ContentTransitionDialog.clickX < 602) {
            if (67 <= ArchiveSourceManager.clickY &&
              ArchiveSourceManager.clickY < 93) {
              var5 = 0;
            }
            if (ArchiveSourceManager.clickY >= 431 &&
              457 > ArchiveSourceManager.clickY) {
              var5 = 1;
            }
          }
          if (this.findLevelListEntryAt(ContentTransitionDialog.clickX, 2600, ArchiveSourceManager.clickY) != null) {
            var5 = 2;
          }
          if (InboundPacketAndTextSupport.clickButton != 0) {
            RandomAccessCacheFile.field_b = var5;
          }
          if (!this.field_e.isPointerSelectionInProgress(0) && (this.field_e.field_a ||
            mouseMoved)) {
            if (0 <= var4) {
              RandomAccessCacheFile.field_b = var4;
              this.field_e.field_a = true;
            } else {
              if (this.field_e.field_a) {
                RandomAccessCacheFile.field_b = -1;
              }
            }
          }
          if (this.field_e.isMenuConfirmRequested(0)) {
            var6 = GrowableIntArray.field_b.levelIndex;
            var7 = this.findLevelListEntryAt(ContentTransitionDialog.clickX, 2600, ArchiveSourceManager.clickY);
            if (var7 != null) {
              this.field_e.field_a = true;
              GrowableIntArray.field_b = var7;
            }
            var6 = var6 - GrowableIntArray.field_b.levelIndex;
            SecondaryNodeQueueWithCursor.field_b = SecondaryNodeQueueWithCursor.field_b - var6 * 26;
          }
          if (this.field_e.isSelectionActivated(false)) {
            var6Lifetime1 = GrowableIntArray.field_b.levelIndex;
            if (RandomAccessCacheFile.field_b == 0 &&
              GrowableIntArray.field_b.levelIndex > 1) {
              GrowableIntArray.field_b = LevelCatalog.levels[-2 + GrowableIntArray.field_b.levelIndex];
            } else {
              if (RandomAccessCacheFile.field_b == 1 &&
                LevelCatalog.levels.length > GrowableIntArray.field_b.levelIndex) {
                GrowableIntArray.field_b = LevelCatalog.levels[GrowableIntArray.field_b.levelIndex];
              }
            }
            var6Lifetime1 = var6Lifetime1 - GrowableIntArray.field_b.levelIndex;
            SecondaryNodeQueueWithCursor.field_b = SecondaryNodeQueueWithCursor.field_b - var6Lifetime1 * 26;
          }
        }
        if (InboundPacketAndTextSupport.clickButton != 0) {
          this.field_g = ArchiveSourceManager.clickY;
          this.field_h = ContentTransitionDialog.clickX;
        }
        var4Lifetime1 = -1;
        var5Lifetime1 = this.findMenuItemAt((byte) 6, MouseXAndInputSupport.mouseX, MouseYAndWeekdayNames.mouseY);
        if (var5Lifetime1 != -1) {
          var4Lifetime1 = this.resolveMenuAction(79, var5Lifetime1);
        }
        ProxySocketConnector.updateHoverTooltipTarget(var4Lifetime1, (byte) 20);
    }

    private final int getLevelListTargetScroll(byte param0) {
        if (param0 != 125) {
          keyQueueWrite = 111;
        }
        int var2 = 0;
        if (8 > GrowableIntArray.field_b.levelIndex) {
          var2 = -208 + GrowableIntArray.field_b.levelIndex * 26;
        }
        if (!(GrowableIntArray.field_b.levelIndex <= 24)) {
          var2 = (-24 + GrowableIntArray.field_b.levelIndex) * 26;
        }
        return var2;
    }

    final static int getDialogBottom(byte param0) {
        if (param0 != -29) {
          field_b = (ModalDialogHost) null;
        }
        return SecondaryNodeQueueWithCursor.field_f;
    }

    final static int findDialogOptionAt(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_8_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int stackIn_13_0Lifetime1;
        var8 = TrackController.field_F ? 1 : 0;
        try {
          var3_int = param1;
          var4 = MovingBlock.field_q;
          while (var3_int < LabeledWidgetContainer.field_I.length) {
            var5 = RotatedTrackSpriteFrames.field_b[var3_int];
            stackIn_13_0 = var5;
            if (stackIn_13_0 < 0) {
              var4 = var4 + PendingProgressSubmission.field_l;
            } else {
              var6 = GameScreenState.measureSelectedFontTextWidth(true, param1 ^ 10, LabeledWidgetContainer.field_I[var3_int]);
              var7 = -(var6 >> 1) + GuestPlayConfirmationForm.field_F;
              var4 = var4 + NineSliceFrame.field_e;
              if (NanoFrameTimer.containsPointInRectangle(-SecondaryNodeQueueWithCursor.field_c + var7, param0, param1 ^ 10, (SecondaryNodeQueueWithCursor.field_c << 1) + var6, var4, param2, ArchiveIndex.field_m + (AlternateBase37LoginCredentials.field_f << 1))) {
                stackIn_8_0 = var5;
                return stackIn_8_0;
              }
              var4 = var4 + (ArchiveIndex.field_m + ((AlternateBase37LoginCredentials.field_f << 1) + NineSliceFrame.field_e));
            }
            var3_int++;
          }
          stackIn_13_0Lifetime1 = -1;
          return stackIn_13_0Lifetime1;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var3), "mg.M(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final LevelData findLevelListEntryAt(int param0, int param1, int param2) {
        int var4 = 0;
        param0 -= 359;
        param2 = param2 - (DisplayNameSelectionPanel.font.field_u + 62);
        if (param0 >= 0 &&
          param0 < 182 &&
          param2 >= 0 &&
          param2 < 390) {
          var4 = GrowableIntArray.field_b.levelIndex - (-((param2 - (SecondaryNodeQueueWithCursor.field_b - 2600)) / 26) + 100 + 8);
          if (var4 >= 0 &&
            !(LevelCatalog.levels.length <= var4)) {
            return LevelCatalog.levels[var4];
          }
        }
        if (param1 == 2600) {
          return null;
        }
        return (LevelData) null;
    }

    private final void activateMenuItem(int param0, boolean param1, boolean param2) {
        this.dispatchMenuAction(param1, param2, param0, 390);
    }

    private final void drawInstructionsPage(byte param0) {
        int var4 = 0;
        int var3;
        int var5;
        int var6_int;
        Sprite var6;
        int var7;
        int var8;
        int var9;
        BitmapFont var10;
        BitmapFont var11;
        var9 = TrackController.field_F ? 1 : 0;
        if (param0 != -114) {
          this.field_d = 37;
        }
        var10 = DisplayNameSelectionPanel.font;
        var11 = var10;
        UiWidget.field_z[2].drawTransparent(-UiWidget.field_z[2].field_t + 640 >> 1, 1);
        var3 = 74;
        if (WidgetThemeAndTooltipStyle.field_b == 0) {
          var3 += 20;
          var3 = var3 + var11.drawParagraph(EmailAndRasterSupport.field_b, 34, -var11.field_q + var3, 572, 1000, 0, -1, 3, 0, 26) * 26;
          var3 += 26;
          var11.drawParagraph(RotarySelectorRenderer.field_e, 34, -var11.field_q + var3, 572, 1000, 0, -1, 3, 0, 26);
        } else {
          if (1 == WidgetThemeAndTooltipStyle.field_b) {
            for (var4 = 0; IntrusiveDeque.field_a.length > var4; var4++) {
              var5 = IntrusiveDeque.field_a[var4];
              if (3 == var5) {
                var6_int = TrackTileSprites.field_o / 5 % ActiveLevel.field_H.length;
                var5 = ActiveLevel.field_H[var6_int];
              }
              SoftwareRasterizer.drawRectangleOutline(46, -1 + var3, 28, 28, 16763904);
              var6 = TrackTileSprites.tileSprites[var5];
              var6.drawOpaque(47, var3);
              var7 = 86;
              var8 = var10.drawParagraph(MovingBlock.field_p[var4], var7, -6 + (var3 + 26) - var11.field_G, 606 - var7, 1000, 0, -1, 0, 0, 26);
              var3 = var3 + (var8 * 26 + 26);
            }
          }
        }
        var11.drawRightAligned(PacketBuffer.formatPageIndicator((byte) 22, 2, 1 + WidgetThemeAndTooltipStyle.field_b), 606, 406, 0, -1);
    }

    private final void drawHighscores(int param0) {
        int var2_int = 0;
        int var7 = 0;
        int stackIn_4_0;
        int stackIn_4_1;
        int stackIn_4_2;
        int stackIn_4_3;
        int stackIn_5_4 = 0;
        int stackIn_7_0;
        int stackIn_7_1;
        int stackIn_7_2;
        int stackIn_7_3;
        int stackIn_8_4;
        int stackIn_54_0 = 0;
        int stackIn_54_1 = 0;
        String var2;
        String[] var3_ref_String__;
        int var3;
        int var4;
        int var6;
        int var8;
        Object var9;
        Object var10;
        int var11;
        LevelView var12;
        int var13;
        int[] var17;
        int stackIn_54_0Lifetime1;
        int stackIn_54_1Lifetime1;
        var13 = TrackController.field_F ? 1 : 0;
        for (var2_int = 0; var2_int < 11; var2_int++) {
          stackIn_4_0 = 151;
          stackIn_4_1 = 48 + var2_int * 26 + 26;
          stackIn_4_2 = 208;
          stackIn_4_3 = 26;
          if ((var2_int & 1) == 0) {
            stackIn_5_4 = 9073738;
          } else {
            stackIn_5_4 = 6048056;
          }
          SoftwareRasterizer.fillRectangle(stackIn_4_0, stackIn_4_1, stackIn_4_2, stackIn_4_3, stackIn_5_4);
          stackIn_7_0 = 385;
          stackIn_7_1 = 26 * (var2_int + 1) + 48;
          stackIn_7_2 = 104;
          stackIn_7_3 = 26;
          if ((var2_int & 1) == 0) {
            stackIn_8_4 = 9073738;
          } else {
            stackIn_8_4 = 6048056;
          }
          SoftwareRasterizer.fillRectangle(stackIn_7_0, stackIn_7_1, stackIn_7_2, stackIn_7_3, stackIn_8_4);
        }
        SoftwareRasterizer.drawRectangleOutline(152, 75, 206, 284, 3352864);
        SoftwareRasterizer.drawRectangleOutline(386, 75, 102, 284, 3352864);
        if (ProgressMessageDialog.isGuestSession(23)) {
          var2 = NameSuggestionsPanel.field_I;
          DisplayNameSelectionPanel.font.drawCentred(SecondaryNodeDequeIterator.field_b, 320, 406, 0, -1);
        } else {
          if (null == SpriteState.field_w) {
            SpriteState.field_w = PcmOutputWorker.getOrRequestRankingTable(3, 10, 1, 10, (byte) -102);
          }
          if (SpriteState.field_w.field_o) {
            if (SpriteState.field_w.field_m != null) {
              var2 = NameSuggestionsPanel.field_I;
              var3_ref_String__ = SpriteState.field_w.field_m[TextFieldValidator.field_i];
              var4 = -1;
              var17 = SpriteState.field_w.field_n[TextFieldValidator.field_i];
              var6 = 94;
              for (var7 = 0; var7 <= 10; var7++) {
                var8 = 0;
                var9 = null;
                stackIn_54_0 = ~var7;
                stackIn_54_1 = -11;
                boolean decompiledFrameRemainder0 = true;
                if (stackIn_54_0 != stackIn_54_1) {
                  if (var3_ref_String__[var7] != null) {
                    var2 = "";
                    var8 = var17[var7];
                    if (var4 < 0 &&
                      var3_ref_String__[var7] == IntrusiveDequeCursor.field_a &&
                      null != ProgressDialog.field_bb &&
                      ~ProgressDialog.field_bb.field_j == ~SpriteState.field_w.field_q[TextFieldValidator.field_i][var7] &&
                      ValidationStatusIcon.field_L != null &&
                      var17[var7] == ValidationStatusIcon.field_L.score) {
                      var4 = var7;
                    }
                    var9 = var3_ref_String__[var7];
                  }
                } else {
                  decompiledFrameRemainder0 = !(0 <= var4);
                  if ((decompiledFrameRemainder0) &&
                    (decompiledFrameRemainder0 = (null != ValidationStatusIcon.field_L))) {
                    var8 = ValidationStatusIcon.field_L.score;
                    var4 = var7;
                    var9 = IntrusiveDequeCursor.field_a;
                  }
                }
                if (decompiledFrameRemainder0) {
                  if (var9 != null) {
                    var10 = var9;
                    var11 = 0;
                    if (var7 == var4 &&
                      null == MenuLevelViews.field_f[this.field_c]) {
                      var11 = 1;
                    }
                    if (var7 < 10) {
                      DisplayNameSelectionPanel.font.drawRightAligned(var7 + 1 + ". ", 181, var6, var11, -1);
                    }
                    DisplayNameSelectionPanel.font.drawString((String) (var10), 181, var6, var11, -1);
                    DisplayNameSelectionPanel.font.drawRightAligned(Integer.toString(var8), 487, var6, var11, -1);
                    if (var4 == var7 &&
                      MenuLevelViews.field_f[this.field_c] != null) {
                      var12 = MenuLevelViews.field_f[this.field_c];
                      var12.drawAnimatedTrackSprite(468 + var12.field_a, var12.field_f + 26 * (1 + var7), 0, 4);
                      var12.drawAnimatedTrackSprite(104 + var12.field_a, 26 * (1 + var7) + var12.field_f, 0, 3);
                    }
                  }
                  var6 += 26;
                }
              }
            } else {
              var2 = EmailValidationResult.field_e;
            }
          } else {
            var2 = AppletEventSupport.field_d;
          }
          DisplayNameSelectionPanel.font.drawCentred(StrongObjectCacheEntry.field_s, 320, 406, 0, -1);
        }
        stackIn_54_0Lifetime1 = param0;
        stackIn_54_1Lifetime1 = -4;
        if (stackIn_54_0Lifetime1 > stackIn_54_1Lifetime1) {
          this.activateMenuItem(52, false, false);
        }
        var3 = 224;
        DisplayNameSelectionPanel.font.drawCentred(var2, 255, var3, 0, -1);
    }

    private final void drawMenuItem(boolean param0, int param1, int param2, int param3, int param4) {
        boolean discarded$0 = false;
        int stackIn_5_0 = 0;
        String stackIn_11_0 = null;
        int stackIn_20_0 = 0;
        int stackIn_42_0 = 0;
        int stackIn_45_0 = 0;
        Sprite[] stackIn_52_0 = null;
        int stackIn_53_1 = 0;
        int var6;
        String var7;
        int var8;
        int var9;
        Sprite var10;
        int var10_int;
        int var11;
        int var12;
        int var13;
        int var9Lifetime1;
        var13 = TrackController.field_F ? 1 : 0;
        var6 = this.resolveMenuAction(66, param3);
        var7 = IntrusiveDeque.field_c[var6];
        NineSliceFramePainter.drawNineSliceFrame(DualLinkNode.field_l, param1, 26, param2, 156, param4 ^ 5);
        if (var6 != 2 &&
          var6 != 3) {
          stackIn_5_0 = 0;
        } else {
          stackIn_5_0 = 1;
        }
        var8 = stackIn_5_0;
        if (var7 == null) {
          var9 = var6;
          if (12 != var9) {
            throw new IllegalStateException("Unexpected optionNo: " + var6);
          }
          if (1 != WidgetThemeAndTooltipStyle.field_b) {
            stackIn_11_0 = ChatMessageRecord.field_o;
          } else {
            stackIn_11_0 = EmailFormatValidator.field_n;
          }
          var7 = stackIn_11_0;
        }
        if (this.isMenuActionEnabled((byte) 83, var6)) {
          stackIn_20_0 = (!param0) ? 0 : 1;
        } else {
          stackIn_20_0 = (!param0) ? 2 : 3;
        }
        var9Lifetime1 = stackIn_20_0;
        if (!param0) {
          if (var6 == 23 &&
            TextFieldValidator.field_i == 0) {
            var9Lifetime1 = 6;
          }
          if (24 == var6 &&
            1 == TextFieldValidator.field_i) {
            var9Lifetime1 = 6;
          }
          if (var6 == 25 &&
            TextFieldValidator.field_i == 2) {
            var9Lifetime1 = 6;
          }
        }
        if (param4 != 1) {
          discarded$0 = this.isMenuActionEnabled((byte) -90, -120);
        }
        if (var8 == 0) {
          if (26 == var6) {
            stackIn_52_0 = GameKeyboardAndMusicState.field_e;
            stackIn_53_1 = (!TextHotspotBounds.field_i) ? 1 : 0;
            var10 = stackIn_52_0[stackIn_53_1];
            var11 = DisplayNameSelectionPanel.font.stringWidth(var7) - (-DisplayNameSelectionPanel.font.charWidth(' ') - var10.field_s);
            var12 = param1 + (156 - var11 >> 1);
            DisplayNameSelectionPanel.font.drawString(var7, var12, -2 + (DisplayNameSelectionPanel.font.field_G + param2), var9Lifetime1, -1);
            var10.drawTransparent(var12 - (-var11 + var10.field_s), (1 - var10.field_v + 26 >> 1) + param2);
          } else {
            DisplayNameSelectionPanel.font.drawCentred(var7, 78 + param1, param2 - (-DisplayNameSelectionPanel.font.field_G + 2), var9Lifetime1, -1);
          }
        } else {
          DisplayNameSelectionPanel.font.drawString(var7, param1 + 13, DisplayNameSelectionPanel.font.field_G + param2 - 2, var9Lifetime1, -1);
          if (!this.isMenuActionEnabled((byte) 60, var6)) {
            stackIn_42_0 = (!param0) ? 4473924 : 12303291;
          } else {
            stackIn_42_0 = (param0) ? 8110658 : 15252224;
          }
          var10_int = stackIn_42_0;
          SoftwareRasterizer.fillRectangle(param1 + 78, param2 + 13, 64, 2, var10_int);
          if (var6 == 2) {
            stackIn_45_0 = CanvasAndMusicOutput.field_d;
          } else {
            stackIn_45_0 = AchievementResponsesAndAudioSettings.field_b;
          }
          var11 = stackIn_45_0 >> 2;
          if (var11 < 0) {
            var11 = 0;
          }
          SoftwareRasterizer.fillRectangle(param1 + (78 - (-var11 + 1)), -6 + param2 + 13, 3, 14, 8110658);
          SoftwareRasterizer.drawVerticalLine(var11 + (78 + param1) - 2, 13 + param2, 2, 16580608);
          SoftwareRasterizer.drawVerticalLine(2 + (param1 + 78 + var11), param2 + 13, 2, 16580608);
        }
    }

    private final int getMenuLeft(byte param0) {
        if (param0 <= 51) {
          return 61;
        }
        if ((this.field_c == 4 || this.field_c == 5 || this.field_c == 6 || this.field_c == 7) &&
          WidgetThemeAndTooltipStyle.field_b == 0) {
          return GameScreenMenuLayout.field_a[this.field_c] + GameScreenMenuLayout.field_d[this.field_c];
        }
        return GameScreenMenuLayout.field_a[this.field_c];
    }

    private final boolean isMenuActionEnabled(byte param0, int param1) {
        int var3;
        boolean stackIn_5_0 = false;
        var3 = 92 % ((-2 - param0) / 57);
        if (param1 != 1) {
          return true;
        }
        stackIn_5_0 = (GrowableIntArray.field_b != null) && ((ArchiveIndex.field_i + 1) >= GrowableIntArray.field_b.levelIndex);
        return stackIn_5_0;
    }

    private final int findMenuItemAt(byte param0, int param1, int param2) {
        int var4;
        int var5;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        if (param0 != 6) {
          this.field_d = 56;
        }
        if (this.field_c == 11) {
          param1 = param1 - GameScreenMenuLayout.field_a[this.field_c];
          param2 = param2 - GameScreenMenuLayout.field_h[this.field_c];
          if (0 <= param1 &&
            param2 >= 0) {
            var4 = param2 / GameScreenMenuLayout.field_b[this.field_c];
            var5 = param1 / GameScreenMenuLayout.field_d[this.field_c];
            param1 = param1 - var5 * GameScreenMenuLayout.field_d[this.field_c];
            if (param1 >= 156) {
              return -1;
            }
            if (var4 == 0 &&
              3 > var5) {
              return var5;
            }
            if (1 == var4 &&
              var5 == 1) {
              return 3;
            }
            return -1;
          }
          return -1;
        }
        if (!GameScreenMenuLayout.field_i[this.field_c]) {
          if (param1 >= GameScreenMenuLayout.field_a[this.field_c] &&
            param1 < (GameScreenMenuLayout.field_b[this.field_c] + GameScreenMenuLayout.field_a[this.field_c])) {
            if (GameScreenMenuLayout.field_h[this.field_c] > param2) {
              return -1;
            }
            var4Lifetime1 = (param2 - GameScreenMenuLayout.field_h[this.field_c]) / GameScreenMenuLayout.field_d[this.field_c];
            if (GameScreenMenuLayout.field_f[this.field_c].length <= var4Lifetime1) {
              return -1;
            }
            if ((26 + GameScreenMenuLayout.field_d[this.field_c] * var4Lifetime1 + GameScreenMenuLayout.field_h[this.field_c]) >= param2) {
              return var4Lifetime1;
            }
            return -1;
          }
          return -1;
        }
        if (GameScreenMenuLayout.field_h[this.field_c] <= param2 &&
          GameScreenMenuLayout.field_b[this.field_c] + GameScreenMenuLayout.field_h[this.field_c] > param2) {
          var4Lifetime2 = this.getMenuLeft((byte) 121);
          if (param1 < var4Lifetime2) {
            return -1;
          }
          var5Lifetime1 = (param1 - var4Lifetime2) / GameScreenMenuLayout.field_d[this.field_c];
          if (GameScreenMenuLayout.field_f[this.field_c].length <= var5Lifetime1) {
            return -1;
          }
          param1 = -(var5Lifetime1 * GameScreenMenuLayout.field_d[this.field_c]) - var4Lifetime2 + param1;
          if (param1 >= 156) {
            return -1;
          }
          return var5Lifetime1;
        }
        return -1;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != -8381) {
          GameScreen.clearStaticReferences(-48);
        }
    }

    final void enterGameScreen(int param0, boolean param1) {
        int var3;
        var3 = 0;
        if ((this.field_c == 0 ||
          this.field_c == 1) && this.field_e.field_e != -1) {
          var3 = this.field_e.field_e;
        }
        if ((this.field_c == 12 ||
          this.field_c == 13) &&
          (this.field_e.field_e != -1 &&
          GameScreenState.field_a != -1)) {
          var3 = this.field_e.field_e;
        }
        if (this.field_c == 4 ||
          this.field_c == 5 ||
          this.field_c == 6 ||
          this.field_c == 7) {
          var3 = 1;
        }
        this.field_e.resetSelectionMode(var3, this.findMenuItemAt((byte) 6, MouseXAndInputSupport.mouseX, MouseYAndWeekdayNames.mouseY), param1, 120);
        if (this.field_c == 2 ||
          3 == this.field_c) {
          SecondaryNodeQueueWithCursor.field_b = this.getLevelListTargetScroll((byte) 125);
        }
        if (param0 != 10412) {
          this.tickGameScreen(-110);
        }
    }

    private final void handleMenuKeyboardInput(byte param0) {
        boolean stackIn_6_0 = false;
        int var2;
        int var3;
        int var4;
        int var5;
        int var4Lifetime1;
        var5 = TrackController.field_F ? 1 : 0;
        if (2 <= LevelGrid.field_j &&
          1 == GameKeyboardAndMusicState.field_d) {
          stackIn_6_0 = !(IsaacRandom.field_f);
          IsaacRandom.field_f = stackIn_6_0;
        }
        var2 = 86 / ((22 - param0) / 62);
        if (GameKeyboardAndMusicState.field_d == 13 &&
          -2147483648 != GameScreenMenuLayout.field_e[this.field_c]) {
          IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
          EmailLoginCredentials.field_g = GameScreenMenuLayout.field_e[this.field_c];
        }
        boolean decompiledFrameRemainder0 = true;
        if (11 == this.field_c) {
          if (!this.field_e.isPointerSelectionInProgress(0)) {
            if (GameKeyboardAndMusicState.field_d == 96) {
              if (0 >= this.field_e.field_e) {
                this.field_e.field_e = 2;
              } else {
                if (3 != this.field_e.field_e) {
                  this.field_e.field_e = this.field_e.field_e - 1;
                }
              }
              this.field_e.field_a = false;
            } else {
              if (GameKeyboardAndMusicState.field_d != 97) {
                if (99 == GameKeyboardAndMusicState.field_d) {
                  if (-1 != this.field_e.field_e &&
                    this.field_e.field_e != 3) {
                    this.field_e.field_e = 3;
                  } else {
                    this.field_e.field_e = TextFieldValidator.field_i;
                  }
                  this.field_e.field_a = false;
                } else {
                  if (GameKeyboardAndMusicState.field_d == 98) {
                    if (3 == this.field_e.field_e) {
                      this.field_e.field_e = TextFieldValidator.field_i;
                    } else {
                      this.field_e.field_e = 3;
                    }
                    this.field_e.field_a = false;
                  }
                }
              } else {
                if (2 > this.field_e.field_e) {
                  this.field_e.field_e = this.field_e.field_e + 1;
                } else {
                  if (2 == this.field_e.field_e) {
                    this.field_e.field_e = 0;
                  }
                }
                this.field_e.field_a = false;
              }
            }
          }
          this.field_e.setPendingPointerAction(0);
        } else {
          if (this.field_c != 2 &&
            3 != this.field_c) {
            if (!GameScreenMenuLayout.field_i[this.field_c]) {
              this.field_e.updateSelectionFromUpDownKeys((byte) -76);
            } else {
              this.field_e.updateSelectionFromLeftRightKeys((byte) 20);
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            if (this.field_e.isPointerSelectionInProgress(0)) {
              this.field_e.setPendingPointerAction(0);
            } else {
              if (GameKeyboardAndMusicState.field_d != 97 && (GameKeyboardAndMusicState.field_d != 80 ||
                MatchingFieldValidator.keyDown[81])) {
                if (GameKeyboardAndMusicState.field_d != 96 && (GameKeyboardAndMusicState.field_d != 80 ||
                  !MatchingFieldValidator.keyDown[81])) {
                  if (this.field_e.field_e >= 0) {
                    this.field_e.updateSelectionFromUpDownKeys((byte) -113);
                  } else {
                    var3 = GrowableIntArray.field_b.levelIndex;
                    if (GameKeyboardAndMusicState.field_d == 98) {
                      RandomAccessCacheFile.field_b = 2;
                      if (GrowableIntArray.field_b.levelIndex > 1) {
                        GrowableIntArray.field_b = LevelCatalog.levels[-2 + GrowableIntArray.field_b.levelIndex];
                      }
                      this.field_e.field_a = false;
                    }
                    if (99 == GameKeyboardAndMusicState.field_d) {
                      RandomAccessCacheFile.field_b = 2;
                      if (LevelCatalog.levels.length > GrowableIntArray.field_b.levelIndex) {
                        GrowableIntArray.field_b = LevelCatalog.levels[GrowableIntArray.field_b.levelIndex];
                      }
                      this.field_e.field_a = false;
                    }
                    if (RandomAccessCacheFile.field_b == 0 && (GameKeyboardAndMusicState.field_d == 83 ||
                      GameKeyboardAndMusicState.field_d == 84)) {
                      if (GrowableIntArray.field_b.levelIndex > 1) {
                        GrowableIntArray.field_b = LevelCatalog.levels[-2 + GrowableIntArray.field_b.levelIndex];
                      }
                      this.field_e.field_a = false;
                    }
                    if (RandomAccessCacheFile.field_b == 1 && (GameKeyboardAndMusicState.field_d == 83 ||
                      GameKeyboardAndMusicState.field_d == 84)) {
                      if (GrowableIntArray.field_b.levelIndex < LevelCatalog.levels.length) {
                        GrowableIntArray.field_b = LevelCatalog.levels[GrowableIntArray.field_b.levelIndex];
                      }
                      this.field_e.field_a = false;
                    }
                    if (2 != RandomAccessCacheFile.field_b) {
                      var3 = var3 - GrowableIntArray.field_b.levelIndex;
                      SecondaryNodeQueueWithCursor.field_b = SecondaryNodeQueueWithCursor.field_b - 26 * var3;
                    } else {
                      if (GameKeyboardAndMusicState.field_d == 104) {
                        var4 = GrowableIntArray.field_b.levelIndex - 9;
                        if (var4 < 0) {
                          var4 = 0;
                        }
                        GrowableIntArray.field_b = LevelCatalog.levels[var4];
                        this.field_e.field_a = false;
                      }
                      if (GameKeyboardAndMusicState.field_d == 105) {
                        var4Lifetime1 = 7 + GrowableIntArray.field_b.levelIndex;
                        if (var4Lifetime1 >= LevelCatalog.levels.length) {
                          var4Lifetime1 = LevelCatalog.levels.length - 1;
                        }
                        GrowableIntArray.field_b = LevelCatalog.levels[var4Lifetime1];
                        this.field_e.field_a = false;
                      }
                      if (GameKeyboardAndMusicState.field_d == 102) {
                        this.field_e.field_a = false;
                        GrowableIntArray.field_b = LevelCatalog.levels[0];
                      }
                      if (GameKeyboardAndMusicState.field_d == 103) {
                        GrowableIntArray.field_b = LevelCatalog.levels[LevelCatalog.levels.length - 1];
                        this.field_e.field_a = false;
                      }
                      if (84 == GameKeyboardAndMusicState.field_d &&
                        1 + ArchiveIndex.field_i >= GrowableIntArray.field_b.levelIndex) {
                        IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                        SpriteState.field_w = null;
                        ProgressDialog.field_bb = null;
                        ValidationStatusIcon.field_L = new ActiveLevel();
                        EmailLoginCredentials.field_g = -1;
                        IntHashTable.field_e = 0;
                      }
                      var3 = var3 - GrowableIntArray.field_b.levelIndex;
                      SecondaryNodeQueueWithCursor.field_b = SecondaryNodeQueueWithCursor.field_b - 26 * var3;
                    }
                  }
                } else {
                  if (2 != RandomAccessCacheFile.field_b) {
                    RandomAccessCacheFile.field_b = 2;
                    this.field_e.field_e = -1;
                  } else {
                    RandomAccessCacheFile.field_b = -1;
                    this.field_e.field_e = 0;
                  }
                  this.field_e.field_a = false;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (this.field_e.field_e < 0) {
                  RandomAccessCacheFile.field_b = -1;
                  this.field_e.field_e = 0;
                } else {
                  RandomAccessCacheFile.field_b = 2;
                  this.field_e.field_e = -1;
                }
                this.field_e.field_a = false;
              }
            }
          }
        }
        if (this.field_e.field_e != -1) {
          this.activateMenuItem(this.field_e.field_e, false, false);
        }
    }

    private final void drawAchievements(boolean param0, int param1) {
        int incrementValue$0 = 0;
        int stackIn_3_0 = 0;
        boolean stackIn_9_0 = false;
        int stackIn_37_0 = 0;
        int stackIn_40_0 = 0;
        boolean stackOut_8_0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var3Lifetime1;
        int var6Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int stackIn_40_0Lifetime1;
        var10 = TrackController.field_F ? 1 : 0;
        var3 = 122;
        var4 = 128;
        if (!param0) {
          stackIn_3_0 = PendingAchievementQuery.field_l;
        } else {
          stackIn_3_0 = IntHashTable.field_e;
        }
        var5 = stackIn_3_0;
        if (param0) {
          var6 = EmailLoginCredentials.countSetBits(var5, param1 - 17461);
          if (var6 <= 8) {
            var3 = var3 + (-var6 + 8) * 52 / 2;
          }
        }
        var6Lifetime1 = 0;
        var7 = -1;
        var8 = 0;
        while (var8 < DelayedInboundPacket.field_k.length) {
          stackOut_8_0 = this.hasEarnedAchievement(var8, 10);
          stackIn_40_0 = stackOut_8_0 ? 1 : 0;
          stackIn_9_0 = stackOut_8_0;
          boolean decompiledFrameRemainder0 = true;
          if (stackIn_9_0) {
            if ((1 << var8 & var5) != 0) {
              AchievementIconResources.field_b[var8].drawQuarterSize(var3, var4);
            } else {
              decompiledFrameRemainder0 = !(param0);
              if (decompiledFrameRemainder0) {
                AchievementAndResultResources.field_a.drawQuarterSize(var3, var4);
              }
            }
            if (decompiledFrameRemainder0) {
              if (MouseXAndInputSupport.mouseX >= var3 &&
                MouseXAndInputSupport.mouseX <= (32 + var3) &&
                MouseYAndWeekdayNames.mouseY >= var4 &&
                MouseYAndWeekdayNames.mouseY <= (32 + var4)) {
                var7 = var8;
                SoftwareRasterizer.drawRoundedRectangleOutline(-2 + var3, var4 - 2, 36, 36, 6, 16711680);
              }
              if (-1 != this.field_h &&
                var3 <= this.field_h &&
                this.field_h <= (var3 + 32) &&
                var4 <= this.field_g &&
                (32 + var4) >= this.field_g) {
                this.field_h = -1;
                if (~var8 != ~this.field_d) {
                  this.field_d = var8;
                } else {
                  this.field_d = -1;
                }
              }
              if (var8 == this.field_d) {
                SoftwareRasterizer.drawRoundedRectangleOutline(var3 - 2, -2 + var4, 36, 36, 6, 15252224);
              }
              incrementValue$0 = var6Lifetime1;
              var6Lifetime1++;
              if (incrementValue$0 == 7) {
                stackIn_37_0 = (!this.hasEarnedAchievement(12, 10)) ? 4 : 5;
                var9 = stackIn_37_0;
                var4 -= 52;
                var3 = 122 + (416 - var9 * 52 >> 1);
              } else {
                var3 += 52;
              }
            }
          }
          var8++;
        }
        stackIn_40_0Lifetime1 = param1;
        if (stackIn_40_0Lifetime1 != 17460) {
          return;
        }
        if (this.field_d > -1) {
          var7 = this.field_d;
        }
        if (var7 != -1) {
          DisplayNameSelectionPanel.font.drawCentred(DelayedInboundPacket.field_k[var7], 320, 224, 0, -1);
          if ((1 << var7 & var5) != 0) {
            DisplayNameSelectionPanel.font.drawCentred(SecondaryNodeQueueWithCursor.field_a, 320, 250, 0, -1);
          } else {
            DisplayNameSelectionPanel.font.drawCentred(GamePacketAndLoginState.field_c, 320, 250, 7, -1);
          }
          if ((var5 & 1 << var7) != 0) {
            AchievementIconResources.field_b[var7].drawTransparent(256, 282);
          } else {
            AchievementAndResultResources.field_a.drawTransparent(256, 282);
          }
          DisplayNameSelectionPanel.font.drawParagraph(LevelCatalog.field_b[var7], 50, 302 - DisplayNameSelectionPanel.font.field_G, 201, 1000, 0, -1, 0, 0, 26);
          var8Lifetime1 = 302;
          DisplayNameSelectionPanel.font.drawString(AchievementResponsesAndAudioSettings.field_a + 100 * WidgetThemeAndTooltipStyle.field_f[var7], 410, var8Lifetime1, 0, -1);
          var3Lifetime1 = 410;
          var8Lifetime1 += 26;
          DisplayNameSelectionPanel.font.drawString(TextFieldValidator.field_l, var3Lifetime1, var8Lifetime1, 0, -1);
          var3Lifetime1 = var3Lifetime1 + DisplayNameSelectionPanel.font.stringWidth(TextFieldValidator.field_l);
          for (var9Lifetime1 = 0; WidgetThemeAndTooltipStyle.field_f[var7] > var9Lifetime1; var9Lifetime1++) {
            DropTargetWidgetContainer.field_E.drawTransparent(var3Lifetime1, -DisplayNameSelectionPanel.font.field_G + var8Lifetime1);
            var3Lifetime1 = var3Lifetime1 + DropTargetWidgetContainer.field_E.field_t / 3;
          }
          return;
        }
        DisplayNameSelectionPanel.font.drawCentred(NodeHashTable.field_a, 320, 302, 0, -1);
        if (ProgressMessageDialog.isGuestSession(39)) {
          DisplayNameSelectionPanel.font.drawCentred(SecondaryNodeDequeIterator.field_b, 320, 354, 0, -1);
        }
        return;
    }

    private final int resolveMenuAction(int param0, int param1) {
        int var3;
        int var4;
        var4 = TrackController.field_F ? 1 : 0;
        if (param0 < 46) {
          this.field_c = -79;
        }
        var3 = GameScreenMenuLayout.field_f[this.field_c][param1];
        if (this.field_c == 4) {
          if (WidgetThemeAndTooltipStyle.field_b == 0) {
            if (param1 == 0) {
              var3 = 10;
            } else {
              if (param1 == 1) {
                var3 = 12;
              }
            }
          } else {
            if (param1 == 0) {
              var3 = 12;
            } else {
              if (param1 == 1) {
                var3 = 10;
              }
            }
          }
        }
        if (5 == this.field_c) {
          if (WidgetThemeAndTooltipStyle.field_b != 0) {
            if (param1 != 0) {
              if (param1 == 1) {
                var3 = 11;
              }
            } else {
              var3 = 12;
            }
          } else {
            if (param1 == 0) {
              var3 = 11;
            } else {
              if (param1 == 1) {
                var3 = 12;
              }
            }
          }
        }
        if (6 == this.field_c) {
          if (WidgetThemeAndTooltipStyle.field_b == 0) {
            if (param1 != 0) {
              if (1 == param1) {
                var3 = 12;
              }
            } else {
              var3 = 14;
            }
          } else {
            if (param1 != 0) {
              if (param1 == 1) {
                var3 = 14;
              }
            } else {
              var3 = 12;
            }
          }
        }
        if (this.field_c == 7) {
          if (0 == WidgetThemeAndTooltipStyle.field_b) {
            if (0 != param1) {
              if (1 == param1) {
                var3 = 12;
              }
            } else {
              var3 = 15;
            }
          } else {
            if (0 == param1) {
              var3 = 12;
            } else {
              if (param1 == 1) {
                var3 = 15;
              }
            }
          }
        }
        return var3;
    }

    private final boolean hasEarnedAchievement(int param0, int param1) {
        boolean stackIn_9_0 = false;
        if (param1 != 10) {
          field_b = (ModalDialogHost) null;
        }
        if (0 != (PendingAchievementQuery.field_l & 1 << param0)) {
          return true;
        }
        stackIn_9_0 = (param0 != 12) || (PasswordValidator.isResourceSelectionEnabled(0, true));
        return stackIn_9_0;
    }

    final void drawGameScreen(int param0) {
        int var10 = 0;
        boolean stackIn_33_1 = false;
        int stackIn_73_0 = 0;
        int stackIn_76_0 = 0;
        BitmapFont stackIn_99_0 = null;
        boolean stackIn_100_1 = false;
        boolean stackIn_103_2 = false;
        boolean stackIn_106_3 = false;
        BitmapFont stackIn_108_0 = null;
        boolean stackIn_109_1 = false;
        boolean stackIn_112_2 = false;
        boolean stackIn_115_3 = false;
        BitmapFont stackIn_117_0 = null;
        boolean stackIn_118_1 = false;
        int stackIn_120_2 = 0;
        boolean stackIn_121_3 = false;
        boolean stackIn_124_4;
        int stackIn_127_1 = 0;
        int stackIn_127_2 = 0;
        int var2;
        int var3;
        int var4;
        String var4_ref_String;
        Object var5;
        int var6;
        int var7;
        int var8;
        LevelData[] var9;
        LevelData var11;
        String var12;
        int var13;
        int var14;
        int var4Lifetime1;
        Object var5Lifetime1;
        String var12Lifetime1;
        String var12Lifetime2;
        var14 = TrackController.field_F ? 1 : 0;
        if (this.field_c != 12 &&
          this.field_c != 13) {
          if (this.field_c != 2 &&
            this.field_c != 3) {
            if (this.field_c == 15) {
              NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 37, 254, 118, 566, 4);
            } else if (this.field_c != 8 &&
              this.field_c != 9 &&
              16 != this.field_c) {
              if (null == MenuLevelViews.field_f[this.field_c]) {
                NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 11, 436, 38, 618, 4);
              } else {
                NineSliceFramePainter.drawNineSliceFrame(MidiVoice.field_m, 11, 436, 38, 618, 4);
                if (this.field_c == 10 ||
                  this.field_c == 11) {
                  SoftwareRasterizer.setClip(19, 384, 621, 466);
                  NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 11, 436, 38, 618, param0 ^ -5);
                  SoftwareRasterizer.resetClip();
                }
              }
            } else {
              NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 102, 124, 56, 436, 4);
              NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 11, 280, 194, 618, 4);
            }
          } else {
            NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, -10 + this.getMenuLeft((byte) 62), 20 + GameScreenMenuLayout.field_f[this.field_c].length * GameScreenMenuLayout.field_d[this.field_c], -10 + GameScreenMenuLayout.field_h[this.field_c], 176, 4);
            NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 349, 410, 52 + DisplayNameSelectionPanel.font.field_u, 212, 4);
          }
        } else {
          NineSliceFramePainter.drawNineSliceFrame(MidiVoice.field_m, 6, 436, 38, 436, 4);
          NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 457, 124, 10, 176, param0 ^ -5);
          NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 457, GameScreenMenuLayout.field_f[this.field_c].length * 26 + 20, 219, 176, param0 ^ -5);
        }
        if (null != MenuLevelViews.field_f[this.field_c]) {
          MenuLevelViews.field_f[this.field_c].drawAnimatedLevelView(true);
        }
        if (this.field_c == 12 ||
          13 == this.field_c) {
          ValidationStatusIcon.field_L.drawLevelScorePanel(false);
        }
        var2 = this.getMenuLeft((byte) 59);
        var3 = GameScreenMenuLayout.field_h[this.field_c];
        var4 = 0;
        if (param0 != -1) {
          return;
        }
        scanLoop1: while (true) {
          boolean decompiledFrameRemainder0 = true;
          if (GameScreenMenuLayout.field_f[this.field_c].length > var4) {
            stackIn_127_1 = ~var4;
            stackIn_127_2 = ~this.field_e.field_e;
            stackIn_33_1 = (stackIn_127_1 == stackIn_127_2);
            this.drawMenuItem(stackIn_33_1, var2, var3, var4, 1);
            if (!GameScreenMenuLayout.field_i[this.field_c]) {
              var3 = var3 + GameScreenMenuLayout.field_d[this.field_c];
            } else {
              var2 = var2 + GameScreenMenuLayout.field_d[this.field_c];
            }
            if (this.field_c == 11 &&
              2 == var4) {
              var2 = var2 - (GameScreenMenuLayout.field_d[this.field_c] << 1);
              var3 = var3 + GameScreenMenuLayout.field_b[this.field_c];
            }
            var4++;
            continue;
          }
          if (this.field_c != 0 &&
            this.field_c != 1) {
            if (this.field_c != 13 &&
              this.field_c != 12) {
              if (10 != this.field_c &&
                11 != this.field_c) {
                if (this.field_c != 8 &&
                  9 != this.field_c) {
                  if (this.field_c == 16) {
                    UiWidget.field_z[5].drawTransparent(640 - UiWidget.field_z[5].field_t >> 1, 1);
                    this.drawAchievements(true, param0 + 17461);
                    break scanLoop1;
                  }
                  if (this.field_c != 15) {
                    if (this.field_c != 4 &&
                      5 != this.field_c &&
                      this.field_c != 6 &&
                      this.field_c != 7) {
                      if (this.field_c != 2 &&
                        this.field_c != 3) {
                        if (this.field_c != 14) {
                          break scanLoop1;
                        }
                        var4 = 154 - (-DisplayNameSelectionPanel.font.field_G + 2);
                        DisplayNameSelectionPanel.font.drawCentred(PasswordValidator.field_n, 320, var4, 5, -1);
                        break scanLoop1;
                      }
                      UiWidget.field_z[3].drawTransparent(-UiWidget.field_z[3].field_t + 640 >> 1, 1);
                      if (GrowableIntArray.field_b.levelIndex > (1 + ArchiveIndex.field_i)) {
                        NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 90, 254, 57, 176, 4);
                        if (!ProgressMessageDialog.isGuestSession(param0 + 54)) {
                          var4_ref_String = Archive.field_a;
                          var12 = var4_ref_String;
                          var12Lifetime2 = var4_ref_String;
                        } else {
                          var4_ref_String = GameKeyHandler.field_f;
                        }
                        DisplayNameSelectionPanel.font.drawParagraph(var4_ref_String, 100, 67, 156, 234, 0, -1, 1, 1, 26);
                      } else {
                        GrowableIntArray.field_b.drawTrackGoalPanel(100, (byte) -127, 67);
                        IndexedSpriteState.field_d.drawTransparent(-367, -162);
                      }
                      NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 566, 46, 57, 46, param0 + 5);
                      stackIn_73_0 = (RandomAccessCacheFile.field_b != 0) ? 15252224 : 8110658;
                      var4 = stackIn_73_0;
                      TrackTileSprites.tileSprites[52].drawTinted(576, 67, var4);
                      NineSliceFramePainter.drawNineSliceFrame(NameSuggestionsPanel.field_L, 566, 46, 421, 46, 4);
                      stackIn_76_0 = (RandomAccessCacheFile.field_b != 1) ? 15252224 : 8110658;
                      var4 = stackIn_76_0;
                      TrackTileSprites.tileSprites[53].drawTinted(576, 431, var4);
                      var5 = this.findLevelListEntryAt(MouseXAndInputSupport.mouseX, 2600, MouseYAndWeekdayNames.mouseY);
                      var6 = 269 - (-(26 * (1 - GrowableIntArray.field_b.levelIndex)) - SecondaryNodeQueueWithCursor.field_b);
                      var7 = 359;
                      var8 = 62 + DisplayNameSelectionPanel.font.field_u;
                      SoftwareRasterizer.setClip(var7, var8, var7 + 182 + 10, var8 + 390);
                      var9 = LevelCatalog.levels;
                      for (var10 = 0; var9.length > var10; var10++) {
                        var11 = var9[var10];
                        var12Lifetime1 = var11.name;
                        if (var11.levelIndex > (ArchiveIndex.field_i + 1)) {
                          var12Lifetime1 = ChatHistoryUpdates.field_a;
                        }
                        var13 = 0;
                        if (var11 == GrowableIntArray.field_b) {
                          var13 = 6;
                        }
                        if (!this.field_e.field_a &&
                          this.field_e.field_e == -1 &&
                          RandomAccessCacheFile.field_b == 2 &&
                          var11 == GrowableIntArray.field_b) {
                          var13 = 1;
                        }
                        if (this.field_e.field_a &&
                          var5 == var11) {
                          var13 = 1;
                        }
                        DisplayNameSelectionPanel.font.drawString(var12Lifetime1, 390, var6, var13, -1);
                        DisplayNameSelectionPanel.font.drawRightAligned(var11.levelIndex + ". ", 390, var6, var13, -1);
                        var6 += 26;
                      }
                      SoftwareRasterizer.resetClip();
                      break scanLoop1;
                    }
                    this.drawInstructionsPage((byte) -114);
                    break scanLoop1;
                  }
                  UiWidget.field_z[0].drawTransparent(-UiWidget.field_z[0].field_t + 640 >> 1, 1);
                  DisplayNameSelectionPanel.font.drawCentred(ChatHistoryUpdates.field_b, 320, DisplayNameSelectionPanel.font.field_G + 154, 5, -1);
                  stackIn_99_0 = DisplayNameSelectionPanel.font;
                  stackIn_100_1 = (0 != IntHashTable.field_e);
                  stackIn_103_2 = (0 != ValidationStatusIcon.field_L.score);
                  stackIn_106_3 = (0 != ValidationStatusIcon.field_L.score);
                  ((BitmapFont) (Object) stackIn_99_0).drawCentred(AchievementAndResultResources.getSaveResultsRequirementLine(stackIn_100_1, stackIn_103_2, stackIn_106_3, 118), 320, 180 + DisplayNameSelectionPanel.font.field_G, 5, -1);
                  stackIn_108_0 = DisplayNameSelectionPanel.font;
                  stackIn_109_1 = (0 != ValidationStatusIcon.field_L.score);
                  stackIn_112_2 = (IntHashTable.field_e != 0);
                  stackIn_115_3 = (ValidationStatusIcon.field_L.score != 0);
                  ((BitmapFont) (Object) stackIn_108_0).drawCentred(IntrusiveNode.getDiscardResultsSuffix(stackIn_109_1, stackIn_112_2, stackIn_115_3, 12105912), 320, DisplayNameSelectionPanel.font.field_G + 258, 5, -1);
                  stackIn_117_0 = DisplayNameSelectionPanel.font;
                  stackIn_118_1 = (ValidationStatusIcon.field_L.score != 0);
                  stackIn_120_2 = -98;
                  stackIn_121_3 = (IntHashTable.field_e != 0);
                  stackIn_124_4 = (ValidationStatusIcon.field_L.score != 0);
                  ((BitmapFont) (Object) stackIn_117_0).drawCentred(ProxySocketConnector.getDiscardResultsPromptSuffixWithIntGuard(stackIn_118_1, stackIn_120_2, stackIn_121_3, stackIn_124_4), 320, DisplayNameSelectionPanel.font.field_G + 310, 5, -1);
                  break scanLoop1;
                }
                UiWidget.field_z[1].drawTransparent(-UiWidget.field_z[1].field_t + 640 >> 1, 1);
                stackIn_127_1 = 0;
                stackIn_127_2 = 17460;
                decompiledFrameRemainder0 = false;
              }
              else {
                UiWidget.field_z[4].drawTransparent(-UiWidget.field_z[4].field_t + 640 >> 1, 1);
                this.drawHighscores(-25);
                break scanLoop1;
              }
            }
            if (decompiledFrameRemainder0) {
              UiWidget.field_z[0].drawTransparent(41, 1);
              break scanLoop1;
            }
          }
          if (decompiledFrameRemainder0) {
            UiWidget.field_z[0].drawTransparent(640 - UiWidget.field_z[0].field_t >> 1, 1);
            break scanLoop1;
          }
          this.drawAchievements(stackIn_127_1 != 0, stackIn_127_2);
          break;
        }
        var4Lifetime1 = SpriteState.getHoveredTooltipIndex(1);
        var5Lifetime1 = null;
        if (23 == var4Lifetime1) {
          var5Lifetime1 = GzipDecompressor.field_a;
        }
        if (var4Lifetime1 == 24) {
          var5Lifetime1 = NodeHashTable.field_i;
        }
        if (var4Lifetime1 == 25) {
          var5Lifetime1 = OverlayAndLoadingStatus.field_b;
        }
        if (var5Lifetime1 != null) {
          ModalDialogHost.drawHoverTooltip(-21173, (String) (var5Lifetime1));
        }
        return;
    }

    private final void dispatchMenuAction(boolean param0, boolean param1, int param2, int param3) {
        boolean stackIn_79_0 = false;
        int stackIn_155_0 = 0;
        int stackIn_156_1 = 0;
        int stackIn_174_0 = 0;
        int stackIn_175_1 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var7Lifetime1;
        var8 = TrackController.field_F ? 1 : 0;
        var5 = this.resolveMenuAction(121, param2);
        if (!this.isMenuActionEnabled((byte) 67, var5) &&
          var5 != 13) {
          return;
        }
        if (param3 != 390) {
          this.drawHighscores(0);
        }
        boolean decompiledFrameRemainder0 = true;
        var6 = var5;
        if (var6 == 0) {
          if (this.field_e.isSelectionActivated(false)) {
            IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
            if (2 <= LevelGrid.field_j &&
              MatchingFieldValidator.keyDown[48]) {
              ArchiveIndex.field_i = 31;
            }
            if (this.field_c != 0) {
              if (this.field_c != 1) {
                throw new RuntimeException();
              }
              EmailLoginCredentials.field_g = 3;
            } else {
              EmailLoginCredentials.field_g = 2;
            }
          }
        } else {
          if (var6 == 1) {
            if (this.field_e.isSelectionActivated(false)) {
              IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
              ProgressDialog.field_bb = null;
              SpriteState.field_w = null;
              ValidationStatusIcon.field_L = new ActiveLevel();
              IntHashTable.field_e = 0;
              EmailLoginCredentials.field_g = -1;
            }
          } else {
            if (13 == var6) {
              if (!(!this.field_e.isSelectionActivated(false))) {
                IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                if (AccountCreationResultPanel.field_rb != null) {
                  FullscreenAndProjectionSupport.exitFullscreenAndRestoreCanvas(-127);
                } else {
                  var6 = param1 ? 1 : 0;
                  EmailValidationResult.configureOverlayThemeAndDisplay(26, DualLinkNode.field_l, 26, DisplayNameSelectionPanel.font, DisplayNameSelectionPanel.font, 10, 320, 20, 240, DualLinkNode.field_l, -3748, var6 != 0, 18, 0, 0);
                }
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if (var6 == 4) {
                if (this.field_e.isSelectionActivated(false)) {
                  IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                  EmailLoginCredentials.field_g = -1;
                }
              } else {
                if (21 != var6) {
                  if (22 == var6) {
                    if (!(!this.field_e.isSelectionActivated(false))) {
                      IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                      EmailLoginCredentials.field_g = 11;
                    }
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (var6 == 26) {
                      if (!(!this.field_e.isSelectionActivated(false))) {
                        IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                        stackIn_79_0 = !(TextHotspotBounds.field_i);
                        TextHotspotBounds.field_i = stackIn_79_0;
                      }
                      decompiledFrameRemainder0 = false;
                    }
                    else {
                      if (var6 == 14) {
                        if (this.field_e.isSelectionActivated(false)) {
                          IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                          EmailLoginCredentials.field_g = 12;
                        }
                      } else {
                        if (var6 == 15) {
                          if (this.field_e.isSelectionActivated(false)) {
                            IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                            EmailLoginCredentials.field_g = 13;
                          }
                        } else {
                          if (var6 == 23) {
                            if (!(!this.field_e.isSelectionActivated(false))) {
                              IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                              TextFieldValidator.field_i = 0;
                            }
                            decompiledFrameRemainder0 = false;
                          }
                          else {
                            if (var6 == 24) {
                              if (!(!this.field_e.isSelectionActivated(false))) {
                                IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                TextFieldValidator.field_i = 1;
                              }
                              decompiledFrameRemainder0 = false;
                            }
                            else {
                              if (var6 != 25) {
                                if (6 != var6) {
                                  if (var6 != 7) {
                                    if (var6 != 8) {
                                      if (9 == var6) {
                                        if (!(!this.field_e.isSelectionActivated(false))) {
                                          IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                          WidgetThemeAndTooltipStyle.field_b = 0;
                                          EmailLoginCredentials.field_g = 7;
                                        }
                                        decompiledFrameRemainder0 = false;
                                      }
                                      else {
                                        if (10 != var6) {
                                          if (var6 == 11) {
                                            if (!(!this.field_e.isSelectionActivated(false))) {
                                              IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                              EmailLoginCredentials.field_g = 1;
                                            }
                                            decompiledFrameRemainder0 = false;
                                          }
                                          else {
                                            if (var6 != 20) {
                                              if (var6 == 28) {
                                                if (!(!this.field_e.isSelectionActivated(false))) {
                                                  IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                                  if (AccountCreationResultPanel.field_rb != null) {
                                                    FullscreenAndProjectionSupport.exitFullscreenAndRestoreCanvas(param3 ^ -499);
                                                  }
                                                  AlternateBase37LoginCredentials.openSubscriptionPage(-80, CachedArchiveSource.getActiveApplet((byte) 77));
                                                }
                                                decompiledFrameRemainder0 = false;
                                              }
                                              else {
                                                if (12 != var6) {
                                                  if (var6 != 17) {
                                                    if (var6 != 18) {
                                                      if (19 == var6) {
                                                        if (this.field_e.isSelectionActivated(false)) {
                                                          IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                                          if (this.field_c == 8) {
                                                            StrongObjectCacheEntry.beginGameScreenTransition(this.field_c, 9, (byte) -120);
                                                          } else {
                                                            if (10 == this.field_c) {
                                                              StrongObjectCacheEntry.beginGameScreenTransition(this.field_c, 11, (byte) -109);
                                                            } else {
                                                              if (this.field_c == 15) {
                                                                StrongObjectCacheEntry.beginGameScreenTransition(this.field_c, -3, (byte) -47);
                                                              } else {
                                                                if (2 != this.field_c) {
                                                                  throw new RuntimeException();
                                                                }
                                                                StrongObjectCacheEntry.beginGameScreenTransition(this.field_c, 3, (byte) -78);
                                                              }
                                                            }
                                                          }
                                                        }
                                                      } else {
                                                        if (var6 == 16) {
                                                          if (!(!this.field_e.isSelectionActivated(false))) {
                                                            IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                                            AccountNameAvailabilityValidator.openQuitPage(CachedArchiveSource.getActiveApplet((byte) 77), (byte) -9);
                                                          }
                                                          decompiledFrameRemainder0 = false;
                                                        }
                                                        else {
                                                          if (var6 == 5) {
                                                            if (!(!this.field_e.isSelectionActivated(false))) {
                                                              IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                                              ValidationStatusIcon.field_L.exitActiveLevel(3, 117);
                                                            }
                                                            decompiledFrameRemainder0 = false;
                                                          }
                                                          else {
                                                            if (var6 == 27) {
                                                              if (this.field_e.isSelectionActivated(false)) {
                                                                IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                                                if (ProgressMessageDialog.isGuestSession(49)) {
                                                                  if ((ValidationStatusIcon.field_L.score | IntHashTable.field_e) == 0) {
                                                                    EmailLoginCredentials.field_g = 0;
                                                                  } else {
                                                                    EmailLoginCredentials.field_g = 15;
                                                                  }
                                                                  decompiledFrameRemainder0 = false;
                                                                }
                                                                else {
                                                                  if (IntHashTable.field_e != 0) {
                                                                    EmailLoginCredentials.field_g = 16;
                                                                  } else {
                                                                    if (ValidationStatusIcon.field_L.score == 0) {
                                                                      EmailLoginCredentials.field_g = 1;
                                                                    } else {
                                                                      EmailLoginCredentials.field_g = 11;
                                                                    }
                                                                  }
                                                                }
                                                              }
                                                            } else {
                                                              if (var6 == 2) {
                                                                if (this.field_e.isMinimumValueShortcutPressed(true)) {
                                                                  SocketArchiveRequestConnection.setSoundEffectsVolume(0, (byte) -74);
                                                                }
                                                                if (this.field_e.isMaximumValueShortcutPressed(-32)) {
                                                                  SocketArchiveRequestConnection.setSoundEffectsVolume(256, (byte) -74);
                                                                }
                                                                if (this.field_e.isPointerSelectionInProgress(0)) {
                                                                  stackIn_155_0 = this.getMenuLeft((byte) 57);
                                                                  if (GameScreenMenuLayout.field_i[this.field_c]) {
                                                                    stackIn_156_1 = GameScreenMenuLayout.field_d[this.field_c] * param2;
                                                                  } else {
                                                                    stackIn_156_1 = 0;
                                                                  }
                                                                  var6 = stackIn_155_0 + stackIn_156_1;
                                                                  var7 = -var6 + MouseXAndInputSupport.mouseX - 78 << 2;
                                                                  if (0 <= var7) {
                                                                    if (var7 >= 256) {
                                                                      SocketArchiveRequestConnection.setSoundEffectsVolume(256, (byte) -74);
                                                                    } else {
                                                                      SocketArchiveRequestConnection.setSoundEffectsVolume(var7, (byte) -74);
                                                                    }
                                                                  } else {
                                                                    SocketArchiveRequestConnection.setSoundEffectsVolume(0, (byte) -74);
                                                                  }
                                                                }
                                                                if (this.field_e.isRightKeyPressed(0)) {
                                                                  MusicPatchPcmStream.raiseSoundEffectsVolume(256);
                                                                }
                                                                if (!(!this.field_e.isLeftKeyPressed((byte) 11))) {
                                                                  SpriteState.lowerSoundEffectsVolume(-96);
                                                                }
                                                                decompiledFrameRemainder0 = false;
                                                              }
                                                              else {
                                                                if (var6 == 3) {
                                                                  if (this.field_e.isMinimumValueShortcutPressed(true)) {
                                                                    CanvasAndMusicOutput.setMusicVolume(false, 0);
                                                                  }
                                                                  if (this.field_e.isMaximumValueShortcutPressed(param3 - 293)) {
                                                                    CanvasAndMusicOutput.setMusicVolume(false, 256);
                                                                  }
                                                                  if (this.field_e.isPointerSelectionInProgress(0)) {
                                                                    stackIn_174_0 = this.getMenuLeft((byte) 99);
                                                                    if (!GameScreenMenuLayout.field_i[this.field_c]) {
                                                                      stackIn_175_1 = 0;
                                                                    } else {
                                                                      stackIn_175_1 = param2 * GameScreenMenuLayout.field_d[this.field_c];
                                                                    }
                                                                    var6 = stackIn_174_0 + stackIn_175_1;
                                                                    var7Lifetime1 = -var6 + (MouseXAndInputSupport.mouseX - 78) << 2;
                                                                    if (var7Lifetime1 < 0) {
                                                                      CanvasAndMusicOutput.setMusicVolume(false, 0);
                                                                    } else {
                                                                      if (var7Lifetime1 < 256) {
                                                                        CanvasAndMusicOutput.setMusicVolume(false, var7Lifetime1);
                                                                      } else {
                                                                        CanvasAndMusicOutput.setMusicVolume(false, 256);
                                                                      }
                                                                    }
                                                                  }
                                                                  if (this.field_e.isRightKeyPressed(0)) {
                                                                    CrossMarkCheckboxRenderer.raiseVolumeToNextStep((byte) -109);
                                                                  }
                                                                  if (this.field_e.isLeftKeyPressed((byte) 11)) {
                                                                    ChatHistoryUpdates.lowerVolumeToPreviousStep(13);
                                                                  }
                                                                }
                                                              }
                                                            }
                                                          }
                                                        }
                                                      }
                                                    } else {
                                                      if (this.field_e.isSelectionActivated(false)) {
                                                        IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                                        EmailLoginCredentials.field_g = 9;
                                                      }
                                                    }
                                                  } else {
                                                    if (this.field_e.isSelectionActivated(false)) {
                                                      IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                                      EmailLoginCredentials.field_g = 8;
                                                    }
                                                  }
                                                } else {
                                                  if (this.field_e.isSelectionActivated(false)) {
                                                    IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                                    WidgetThemeAndTooltipStyle.field_b = (WidgetThemeAndTooltipStyle.field_b + 1) % 2;
                                                  }
                                                }
                                              }
                                            } else {
                                              if (this.field_e.isSelectionActivated(false)) {
                                                IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                                PlayerNameAndScoreState.field_d.clear(param3 ^ 391);
                                                PendingAchievementQuery.field_l = 0;
                                                ArchiveIndex.field_i = 0;
                                                IntHashTable.field_e = 0;
                                                MenuSelectionState.field_h.clear(1);
                                                EmailLoginCredentials.field_g = 0;
                                              }
                                            }
                                          }
                                        } else {
                                          if (this.field_e.isSelectionActivated(false)) {
                                            IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                            EmailLoginCredentials.field_g = 0;
                                          }
                                        }
                                      }
                                    } else {
                                      if (this.field_e.isSelectionActivated(false)) {
                                        IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                        WidgetThemeAndTooltipStyle.field_b = 0;
                                        EmailLoginCredentials.field_g = 6;
                                      }
                                    }
                                  } else {
                                    if (this.field_e.isSelectionActivated(false)) {
                                      IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                      WidgetThemeAndTooltipStyle.field_b = 0;
                                      EmailLoginCredentials.field_g = 5;
                                    }
                                  }
                                } else {
                                  if (this.field_e.isSelectionActivated(false)) {
                                    IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                    EmailLoginCredentials.field_g = 4;
                                    WidgetThemeAndTooltipStyle.field_b = 0;
                                  }
                                }
                              } else {
                                if (this.field_e.isSelectionActivated(false)) {
                                  IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                                  TextFieldValidator.field_i = 2;
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                } else {
                  if (this.field_e.isSelectionActivated(false)) {
                    IndexedSoundEffects.playIndexedSoundEffectWithIntGuard(-68, 5);
                    EmailLoginCredentials.field_g = 10;
                  }
                }
              }
            }
          }
        }

    }

    GameScreen(TrackController param0, int param1) {
        this.field_h = -1;
        this.field_d = -1;
        this.field_g = -1;
        try {
          this.field_e = new MenuSelectionState(GameScreenMenuLayout.field_f[param1].length);
          this.field_c = param1;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "mg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        keyQueueWrite = 0;
        mouseMoved = false;
    }
}
