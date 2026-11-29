/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChessScreenController {
    static LobbyWidget field_g;
    private int field_d;
    private int field_h;
    static int field_i;
    private int field_c;
    static String field_a;
    private int field_b;
    private MenuSelectionInput field_e;
    static int field_f;

    private final int getMenuItemRightEdge(int param0, int param1) {
        if (this.field_c == 4 &&
          !PcmOutputWorker.isSignedOutLobbyMode(-3)) {
          return param1 >= 2 ? 380 : 300 + 240 * param1;
        }
        if (this.field_c != 5) {
          if (param0 != -3) {
            this.field_e = (MenuSelectionInput) null;
          }
          return ChessMatchStatsSubmission.field_r[this.field_c];
        }
        return this.getMenuItemLeftEdge(0, param1) + 140;
    }

    private final int findMenuItemAtPointer(int param0, byte param1, int param2) {
        int var4;
        int var5;
        int var6;
        boolean stackIn_7_0 = false;
        var6 = Chess.field_G;
        if (param1 > -43) {
          this.handleScreenMenuAction(false, -21, 28);
        }
        var4 = 0;
        while (true) {
          if (ChessMatchStatsSubmission.field_q[this.field_c].length <= var4) {
            return -1;
          }
          var5 = this.getMenuItemTopEdge(var4, 210);
          stackIn_7_0 = this.isMenuItemSelectable(var4, (byte) 113);
          if (var6 != 0) {
            return stackIn_7_0 ? 1 : 0;
          }
          if (stackIn_7_0 &&
            param0 >= this.getMenuItemLeftEdge(0, var4) &&
            param0 < this.getMenuItemRightEdge(-3, var4) &&
            param2 >= var5 &&
            var5 + this.getMenuItemHeight(32, var4) > param2) {
            return var4;
          }
          var4++;
        }
    }

    final void drawChessScreen(byte param0) {
        int stackIn_5_0 = 0;
        int stackIn_51_0;
        IndexedSprite[] stackIn_51_1;
        int stackIn_51_2;
        int stackIn_51_3;
        int stackIn_51_4;
        int stackIn_51_5;
        int stackIn_51_6;
        int stackIn_51_7;
        int stackIn_51_8;
        boolean stackIn_51_9;
        boolean stackIn_52_10 = false;
        int stackIn_55_9 = 0;
        int stackIn_57_0;
        IndexedSprite[] stackIn_57_1;
        int stackIn_57_2;
        int stackIn_57_3;
        int stackIn_57_4;
        int stackIn_57_5;
        int stackIn_57_6;
        int stackIn_57_7;
        boolean stackIn_57_8;
        boolean stackIn_58_9 = false;
        int stackIn_61_8;
        Object stackIn_70_0;
        boolean stackIn_71_4 = false;
        int stackIn_92_1 = 0;
        int stackIn_92_2 = 0;
        int stackIn_92_3 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int[] var14 = null;
        var10 = Chess.field_G;
        var2 = this.getScreenTransitionOffset(param0 ^ -40);
        if (MultiMarkerSliderWidget.field_T != 0 &&
          16 <= MultiMarkerSliderWidget.field_T) {
          stackIn_5_0 = AsyncUrlDownload.field_h;
        } else {
          stackIn_5_0 = this.field_c;
        }
        var3 = stackIn_5_0;
        var4 = 64;
        var14 = SoftwareRasterizer.field_d;
        if (param0 != 59) {
          this.drawMatchReplayScreen(108);
        }
        var6 = SoftwareRasterizer.field_h;
        var7 = SoftwareRasterizer.field_c;
        if (var3 == 0) {
          EncodedNameLoginCredentials.updateMainScreenViewFlag(-7125);
        }
        if (AccountOverlayLayout.field_b == 2 && (AccountNameAvailabilityValidator.getDisplayedChessMatch(23156) == null ||
          AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_g &&
          MultiMarkerSliderWidget.field_T == 0)) {
          if (null == SpriteDecodeAndDisplaySupport.field_a) {
            SpriteDecodeAndDisplaySupport.field_a = new RgbSprite(SoftwareRasterizer.field_h, SoftwareRasterizer.field_c);
          }
          SpriteDecodeAndDisplaySupport.field_a.bindAsRenderTarget();
          TriangleRasterizer.useRasterClip();
          TriangleRasterizer.setProjectionCenter(370, 240 + PasswordLoginCredentials.getBoardVerticalOffset((byte) -63));
        }
        boolean decompiledFrameRemainder1 = true;
        if (var3 == 0 ||
          var3 == 6 ||
          var3 == 4 ||
          5 == var3 &&
          (0 == AsyncUrlDownload.field_h ||
          LeaderboardQuery.field_s == 0) ||
          var3 == 8) {
          MusicPatchNode.field_w.drawProjectedChessBoard(param0 ^ -113);
          var4 = 32;
          this.drawMenuBackgroundHatching(var4, -var2, 13551);
          decompiledFrameRemainder1 = (var10 != 0);
        }
        if (decompiledFrameRemainder1) {
          if (var3 != 2 &&
            11 != var3 &&
            var3 != 1 &&
            var3 != 9 && (5 != var3 ||
            0 == AsyncUrlDownload.field_h ||
            LeaderboardQuery.field_s == 0)) {
            if (3 == var3 ||
              var3 == 10) {
              this.drawMatchReplayScreen(17922);
              var4 = 128;
              if (var10 != 0) {
                this.drawMatchBoardBackdrop(130);
                var4 = 128;
                this.drawMenuBackgroundHatching(var4 / 2, -var2, param0 ^ 13524);
              }
            }
          } else {
            this.drawMatchBoardBackdrop(130);
            var4 = 128;
            this.drawMenuBackgroundHatching(var4 / 2, -var2, param0 ^ 13524);
          }
        }
        this.drawMenuFrame(var2, -7098);
        if (AccountNameAvailabilityValidator.getDisplayedChessMatch(param0 + 23097) != null &&
          (this.field_c == 1 ||
          2 == this.field_c ||
          this.field_c == 11)) {
          MouseWheelInput.drawPaddedRoundedRectangle(16777215, ChessMatchStatsSubmission.field_m[this.field_c] - 50, -100 + (var2 + 320), 10, ChessMatchStatsSubmission.field_m[this.field_c] - 25, 0, (byte) 63, 100 + var2 + 320);
          stackIn_51_0 = 16777215;
          stackIn_51_1 = LeaderboardQuery.field_v;
          stackIn_51_2 = 320 + (var2 - 90);
          stackIn_51_3 = ChessMatchStatsSubmission.field_m[this.field_c] - 50;
          stackIn_51_4 = 3;
          stackIn_51_5 = 60;
          stackIn_51_6 = 0;
          stackIn_51_7 = AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_e / 50;
          stackIn_51_8 = 3;
          stackIn_51_9 = AccountNameAvailabilityValidator.getDisplayedChessMatch(param0 ^ 23119).field_b;
          stackIn_52_10 = (0 == (LobbyPlayerRow.field_Eb / 50 & 1));
          if (stackIn_51_9 | !stackIn_52_10) {
            stackIn_55_9 = 0;
          } else {
            stackIn_55_9 = 32;
          }
          RichTextWidget.drawChessClockDigits(stackIn_51_0, stackIn_51_1, stackIn_51_2, stackIn_51_3, stackIn_51_4, stackIn_51_5, stackIn_51_6, stackIn_51_7, stackIn_51_8 | stackIn_55_9, CachedArchiveSource.field_y);
          stackIn_57_0 = 16711680;
          stackIn_57_1 = LeaderboardQuery.field_v;
          stackIn_57_2 = 10 + (320 + var2);
          stackIn_57_3 = -50 + ChessMatchStatsSubmission.field_m[this.field_c];
          stackIn_57_4 = 3;
          stackIn_57_5 = 60;
          stackIn_57_6 = 0;
          stackIn_57_7 = AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_v / 50;
          stackIn_57_8 = AccountNameAvailabilityValidator.getDisplayedChessMatch(param0 ^ 23119).field_b;
          stackIn_58_9 = ((LobbyPlayerRow.field_Eb / 50 & 1) == 0);
          if (stackIn_57_8 | stackIn_58_9) {
            stackIn_61_8 = 32;
          } else {
            stackIn_61_8 = 0;
          }
          RichTextWidget.drawChessClockDigits(stackIn_57_0, stackIn_57_1, stackIn_57_2, stackIn_57_3, stackIn_57_4, stackIn_57_5, stackIn_57_6, stackIn_57_7, stackIn_61_8 | 3, CachedArchiveSource.field_y);
        }
        if (this.field_c < PendingProgressSubmission.field_n.length &&
          PendingProgressSubmission.field_n[this.field_c] != null) {
          PendingProgressSubmission.field_n[this.field_c].draw(var2, 0);
        }
        var8 = 0;
        var9 = ChessMatchStatsSubmission.field_m[this.field_c];
        scanLoop1: while (true) {
          boolean decompiledFrameRemainder0 = true;
          boolean decompiledFrameCompleted0 = true;
          if (var8 < this.field_e.field_f) {
            stackIn_92_1 = 0;
            stackIn_92_2 = var8;
            stackIn_92_3 = var9;
            if (var10 == 0) {
              stackIn_70_0 = this;
              stackIn_71_4 = (this.field_e.field_h == var8);
              this.drawScreenMenuItem(stackIn_92_1 != 0, stackIn_92_2, stackIn_92_3, stackIn_71_4, var2);
              var9 = var9 + ChessMatchStatsSubmission.field_y[this.field_c];
              var8++;
              continue;
            }
          } else {
            if (var3 == 3 ||
              var3 == 10) {
              var8 = 0;
              while (5 > var8) {
                ScrollableLobbyPane.field_Ib[var8].drawReplayButton((byte) 56);
                var8++;
                if (var10 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
            }
            if ((decompiledFrameCompleted0) &&
              (decompiledFrameRemainder0 = (this.field_c != 4))) {
              if (5 == this.field_c) {
                this.drawHelpTopic(var2, true);
                if (var10 == 0) {
                  break scanLoop1;
                }
              }
              if (this.field_c != 6) {
                if (this.field_c == 7) {
                  this.drawAchievementList(-18210, true, var2);
                  if (var10 == 0) {
                    break scanLoop1;
                  }
                }
                if (this.field_c != 8) {
                  break scanLoop1;
                }
                MouseWheelInput.drawPaddedRoundedRectangle(16777215, 155, 50 + var2, 10, ChessMatchStatsSubmission.field_m[this.field_c] - 30, 0, (byte) 63, var2 + 590);
                WeightedLruCache.field_j.drawParagraph(DualLinkDeque.field_d, var2 + 50, 155, 540, 480, 16444375, -1, 0, 0, WeightedLruCache.field_j.field_q);
                if (var10 == 0) {
                  break scanLoop1;
                }
              }
              stackIn_92_1 = -18210;
              stackIn_92_2 = 0;
              stackIn_92_3 = var2;
            }
          }
          if ((decompiledFrameRemainder0) &&
            (decompiledFrameCompleted0)) {
            this.drawAchievementList(stackIn_92_1, stackIn_92_2 != 0, stackIn_92_3);
            if (var10 == 0) {
              break scanLoop1;
            }
          }
          this.drawRankingsPanel(-481, var2);
          break;
        }
        SoftwareRasterizer.setRasterBuffer(var14, var6, var7);
        if (null != SpriteDecodeAndDisplaySupport.field_a &&
          2 == AccountOverlayLayout.field_b && (AccountNameAvailabilityValidator.getDisplayedChessMatch(23156) == null ||
          AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_g &&
          MultiMarkerSliderWidget.field_T == 0)) {
          SpriteDecodeAndDisplaySupport.field_a.drawWithOpacity(0, 0, var4 << 1);
        }
        if (MatchingFieldValidator.field_p != null) {
          AccountActionButtonRenderer.drawAchievementToast(16777215);
        }
        return;
    }

    private final int getMenuItemHeight(int param0, int param1) {
        if (param0 != 32) {
          this.drawScreenMenuItem(true, -60, -103, true, -118);
        }
        return 30;
    }

    private final boolean isMenuItemSelectable(int param0, byte param1) {
        if (param1 <= 111) {
          RgbSprite var4 = (RgbSprite) null;
          ChessScreenController.createSingleTileFrameSprites((RgbSprite) null, 106);
          return true;
        }
        return true;
    }

    final void processMenuKeyboardInput(byte param0) {
        int var2;
        int var3;
        int var4;
        int stackIn_16_0 = 0;
        int stackIn_19_0 = 0;
        boolean decompiledFrameRemainder0 = true;
        var4 = Chess.field_G;
        if (AccountRequestText.field_a != 13) {
          if (IntrusiveDeque.field_f == 5) {
            this.handleVerticalMenuNavigation(-36);
            if (var4 != 0) {
              this.field_e.handleVerticalNavigation((byte) 127);
            }
          } else {
            this.field_e.handleVerticalNavigation((byte) 127);
          }
          decompiledFrameRemainder0 = (this.field_e.field_h != -1);
          if (decompiledFrameRemainder0) {
            this.handleScreenMenuAction(false, 2, this.field_e.field_h);
            decompiledFrameRemainder0 = (var4 != 0);
          }
        }
        if (decompiledFrameRemainder0) {
          if (1 == this.field_c ||
            this.field_c == 2 ||
            this.field_c == 3 ||
            this.field_c == 11) {
            stackIn_16_0 = (this.field_c != 3) ? 0 : 1;
            var2 = stackIn_16_0;
            stackIn_19_0 = (var2 == 0) ? -1 : -5;
            var3 = stackIn_19_0;
            ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, false, 28333, var3);
            if ((var4 != 0) &&
              (7 != IntrusiveDeque.field_f)) {
              var2 = LeaderboardQuery.field_s;
              ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, false, 28333, var2);
            }
          } else {
            if (7 != IntrusiveDeque.field_f) {
              var2 = LeaderboardQuery.field_s;
              ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, false, 28333, var2);
            }
          }
        }
        if (param0 <= 89) {
          this.drawMenuBackgroundHatching(-113, -38, -3);
        }
    }

    private final void drawMenuFrame(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        var3 = 10;
        var4 = 0;
        var5 = 16777215;
        var6 = param0 + ChessMatchStatsSubmission.field_k[this.field_c];
        var7 = ChessMatchStatsSubmission.field_m[this.field_c];
        var8 = param0 + ChessMatchStatsSubmission.field_r[this.field_c];
        var9 = -5;
        if (param1 != -7098) {
          this.field_h = 10;
        }
        var10 = this.field_e.field_f * ChessMatchStatsSubmission.field_y[this.field_c] + (var7 + var9);
        if (this.field_c == 5) {
          var10 = var9 + (var7 + ChessMatchStatsSubmission.field_y[this.field_c] * (-3 + this.field_e.field_f));
          MouseWheelInput.drawPaddedRoundedRectangle(var5, var7, var6, var3, var10, var4, (byte) 63, var8);
          var7 = 2 * ChessMatchStatsSubmission.field_y[this.field_c] + var10 - var9;
          var10 = var7 + (var9 + ChessMatchStatsSubmission.field_y[this.field_c]);
          MouseWheelInput.drawPaddedRoundedRectangle(var5, var7, var6, var3, var10, var4, (byte) 63, var8);
          if (Chess.field_G != 0) {
            MouseWheelInput.drawPaddedRoundedRectangle(var5, var7, var6, var3, var10, var4, (byte) 63, var8);
          }
        } else {
          MouseWheelInput.drawPaddedRoundedRectangle(var5, var7, var6, var3, var10, var4, (byte) 63, var8);
        }
    }

    private final int getMenuItemTopEdge(int param0, int param1) {
        if (param1 != 210) {
          this.drawAchievementList(124, false, -22);
        }
        if (this.field_c == 4 &&
          !PcmOutputWorker.isSignedOutLobbyMode(-3)) {
          if (param0 < 2) {
            return ChessMatchStatsSubmission.field_m[this.field_c];
          }
          return ChessMatchStatsSubmission.field_m[this.field_c] + ChessMatchStatsSubmission.field_y[this.field_c];
        }
        if (this.field_c == 5) {
          return ChessMatchStatsSubmission.field_m[this.field_c];
        }
        return param0 * ChessMatchStatsSubmission.field_y[this.field_c] + ChessMatchStatsSubmission.field_m[this.field_c];
    }

    final static void writeAppletSettingsCookie(java.applet.Applet param0, int param1, String param2) {
        try {
          Throwable throwable = null;
          RuntimeException runtimeException = null;
          String var4 = null;
          String var5 = null;
          String var6 = null;
          String var7 = null;
          RuntimeException stackIn_11_0 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          StringBuilder stackIn_14_1 = null;
          String stackIn_15_2 = null;
          Throwable decompiledCaughtException = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          String var5Lifetime5;
          String var5Lifetime6;
          try {
            HorizontalSpriteSlider.field_p = param2;
            try {
              var6 = param0.getParameter("cookieprefix");
              var5 = var6;
              var5Lifetime1 = var6;
              var4 = param0.getParameter("cookiehost");
              var5Lifetime2 = var4;
              var5Lifetime3 = var4;
              var7 = var6 + "settings=" + param2 + "; version=1; path=/; domain=" + var4;
              var5Lifetime4 = var7;
              var5Lifetime5 = var7;
              var5Lifetime6 = var7;
              if (param1 == ~param2.length()) {
                var5Lifetime6 = var7 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
                if (Chess.field_G != 0) {
                  var5Lifetime6 = var5Lifetime6 + "; Expires=" + TypeZeroEncodedNameCredentials.formatCookieExpiryDate(5, 94608000000L + ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2)) + "; Max-Age=" + 94608000L;
                }
              } else {
                var5Lifetime6 = var5Lifetime6 + "; Expires=" + TypeZeroEncodedNameCredentials.formatCookieExpiryDate(5, 94608000000L + ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2)) + "; Max-Age=" + 94608000L;
              }
              JavaScriptBridge.evaluate((byte) -81, "document.cookie=\"" + var5Lifetime6 + "\"", param0);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              throwable = decompiledCaughtException;
            }
            WhirlpoolAndBrowserSupport.updateBrowserNavigationLinks(false, param0);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            runtimeException = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_11_0 = runtimeException;
            stackIn_11_1 = new StringBuilder().append("aa.EA(");
            if (param0 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_15_2 = "null";
            } else {
              stackIn_15_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void drawScreenMenuItem(boolean param0, int param1, int param2, boolean param3, int param4) {
        int stackIn_26_0 = 0;
        int stackIn_35_0 = 0;
        HorizontalSpriteSlider stackIn_38_0 = null;
        int stackIn_52_0 = 0;
        int var6 = 0;
        int var7 = 0;
        String var8 = null;
        String var9_ref_String = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        HorizontalSpriteSlider var12_ref_wg = null;
        HorizontalSpriteSlider var13_ref_wg = null;
        int var13 = 0;
        int var14 = 0;
        String var9_ref_StringLifetime1;
        String var9_ref_StringLifetime2;
        int var11Lifetime1;
        int var11Lifetime2;
        int var12Lifetime1;
        int var13Lifetime1;
        var14 = Chess.field_G;
        if (param0) {
          field_f = -70;
        }
        var6 = ChessMatchStatsSubmission.field_k[this.field_c] + param4;
        var7 = ChessMatchStatsSubmission.field_q[this.field_c][param1];
        var8 = ModalDialogHost.field_R[var7];
        if (35 == var7) {
          return;
        }
        if (var7 == 33 &&
          this.field_h == 19) {
          return;
        }
        if (var7 == 34 &&
          this.field_h == 25) {
          return;
        }
        if (12 == var7) {
          var8 = CachedArchiveSource.field_C[GameConnectionStage.field_e];
          var9_ref_String = var8;
          var9_ref_StringLifetime2 = var8;
        }
        if (var7 == 26) {
          if (AccountOverlayLayout.field_b != 0) {
            if (AccountOverlayLayout.field_b != 1) {
              var9_ref_StringLifetime1 = MatchPointerControl.field_h;
              if (var14 != 0) {
                var9_ref_StringLifetime1 = MarkerSliderRenderer.field_t;
                var9_ref_StringLifetime1 = LoginCredentials.field_a;
              }
            } else {
              var9_ref_StringLifetime1 = MarkerSliderRenderer.field_t;
              if (var14 != 0) {
                var9_ref_StringLifetime1 = LoginCredentials.field_a;
              }
            }
          } else {
            var9_ref_StringLifetime1 = LoginCredentials.field_a;
          }
          var8 = var8 + var9_ref_StringLifetime1;
        }
        stackIn_26_0 = (param3) ? 13732679 : 16444375;
        var9 = stackIn_26_0;
        if (this.field_h == var7) {
          var8 = "{<col=b0b0b0>" + var8 + "</col>}";
        }
        var10 = 2043695;
        WeightedLruCache.field_j.drawString(var8, var6, WeightedLruCache.field_j.field_C + param2, var9, var10);
        if (var7 == 14 ||
          var7 == 15) {
          var11 = 75 + var6;
          if (var7 == 14) {
            stackIn_35_0 = AlphaWidgetContainer.field_S;
          } else {
            stackIn_35_0 = AudioVolumeAndLobbyText.field_b;
          }
          var12 = stackIn_35_0;
          if (var7 != 14) {
            stackIn_38_0 = QuickChatParameterType.field_b;
          } else {
            stackIn_38_0 = MusicPatchPcmStream.field_q;
          }
          var13_ref_wg = stackIn_38_0;
          var13_ref_wg.field_i = var11;
          var13_ref_wg.field_k = param2 + 8;
          var13_ref_wg.field_x = var12;
          var13_ref_wg.drawSpriteSlider(110);
        }
        if (var7 == 32) {
          var11Lifetime1 = 67 + var6;
          var12_ref_wg = ScrollableLobbyPanel.field_Fb;
          if (var12_ref_wg != null) {
            var12_ref_wg.field_i = var11Lifetime1;
            var12_ref_wg.field_k = param2 + 8;
            var12_ref_wg.drawSpriteSlider(-116);
            var13 = 0;
            while (!(ScrollableLobbyPane.field_Ib.length <= var13)) {
              ScrollableLobbyPane.field_Ib[var13].field_i = var12_ref_wg.field_i + 22 * var13;
              ScrollableLobbyPane.field_Ib[var13].field_k = WeightedLruCache.field_j.field_q + (param2 + 6);
              var13++;
              if (var14 != 0) {
                return;
              }
            }
          }
        }
        if (param3) {
          if (this.field_c != 9) {
            return;
          }
          var11Lifetime2 = ChessMatchStatsSubmission.field_m[this.field_c];
          var12Lifetime1 = var6 + 160;
          stackIn_52_0 = (0 != MatchingFieldValidator.field_p.field_C) ? 0 : 1;
          var13Lifetime1 = stackIn_52_0;
          if (var7 == 29) {
            MouseInputHandler.field_d[var13Lifetime1][3].drawHalfSize(var12Lifetime1, var11Lifetime2);
          }
          if (var7 == 28) {
            MouseInputHandler.field_d[var13Lifetime1][2].drawHalfSize(var12Lifetime1, var11Lifetime2);
          }
          if (var7 == 30) {
            MouseInputHandler.field_d[var13Lifetime1][5].drawHalfSize(var12Lifetime1, var11Lifetime2);
          }
          if (var7 == 27) {
            MouseInputHandler.field_d[var13Lifetime1][4].drawHalfSize(var12Lifetime1, var11Lifetime2);
            return;
          }
        }
        return;
    }

    private final void drawHelpTopic(int param0, boolean param1) {
        String var3;
        String var4;
        int var5;
        int var6_int;
        IndexedSprite var6;
        int var7;
        int var8;
        int var9;
        var9 = Chess.field_G;
        if (!param1) {
          this.field_c = 16;
        }
        var6_int = this.field_h;
        switch ((var9 == 0
          || var6_int == 20
          || var6_int == 23
          || var6_int == 25
          ) ? var6_int : -1) {
          case 20:
            var5 = 0;
            if (var9 == 0) {
              break;
            }
          case 21:
            var5 = 1;
            if (var9 == 0) {
              break;
            }
          case 22:
            var5 = 2;
            if (var9 == 0) {
              break;
            }
          case 23:
            var5 = 3;
            if (var9 == 0) {
              break;
            }
          case 24:
            var5 = 4;
            if (var9 == 0) {
              break;
            }
          case 25:
            var5 = 5;
            if (var9 == 0) {
              break;
            }
          default:
            var5 = -1;
        }
        if (-1 == var5) {
          var3 = ArchiveNetworkClient.field_i;
          var4 = ChatTextAndNavigationSupport.field_a;
          if (var9 != 0) {
            var4 = IntrusiveNode.field_i[var5];
            var3 = PendingProgressQuery.field_j[var5];
          }
        } else {
          var4 = IntrusiveNode.field_i[var5];
          var3 = PendingProgressQuery.field_j[var5];
        }
        ConnectionStageAndAccountUiSupport.field_a.draw(-param0, 0);
        SoftwareRasterizer.drawRectangleShadow(ConnectionStageAndAccountUiSupport.field_a.field_s + 1 - param0, ConnectionStageAndAccountUiSupport.field_a.field_r + 1, ConnectionStageAndAccountUiSupport.field_a.field_w - 1, ConnectionStageAndAccountUiSupport.field_a.field_t - 1, 1);
        WeightedLruCache.field_j.drawString(var4, 15 - param0, WeightedLruCache.field_j.field_q + 155, 4096, -1);
        ClientOverlayAndReplySupport.field_d.drawParagraph(var3, 15 - param0, 165, 250, 640, 4096, -1, 0, 0, -1 + ClientOverlayAndReplySupport.field_d.field_q);
        if (var5 != -1) {
          var6 = BrowserLoginMethod.field_c[var5];
          var7 = 285 - param0;
          var8 = 148;
          var6.drawOpaque(var7, var8);
          SoftwareRasterizer.drawRectangleBorder(var7 - 2, var8 - 2, var6.field_k + 4, 4 + var6.field_h, 2, 1);
          SoftwareRasterizer.drawRectangleShadow(-1 + var7, var8 - 1, var6.field_k + 3, var6.field_h + 3, 1);
        }
    }

    private final int getScreenTransitionOffset(int param0) {
        int var2;
        int var3;
        var2 = 0;
        var3 = 87 % ((param0 - 70) / 52);
        if (MultiMarkerSliderWidget.field_T != 0) {
          if (16 > MultiMarkerSliderWidget.field_T) {
            var2 = MultiMarkerSliderWidget.field_T * 640 / 16;
            if (Chess.field_G != 0) {
              var2 = (-MultiMarkerSliderWidget.field_T * 640 + 20480) / 16;
            }
          } else {
            var2 = (-MultiMarkerSliderWidget.field_T * 640 + 20480) / 16;
          }
        }
        return var2;
    }

    private final void drawMenuBackgroundHatching(int param0, int param1, int param2) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        var7 = Chess.field_G;
        var4 = 300 + param1;
        var5 = 50 + var4;
        var6 = var4;
        do {
          if (var6 >= var5) {
            var4 = param1 + 500;
            var5 = 75 + var4;
            break;
          }
          SoftwareRasterizer.drawLineAlpha(var6, 0, 0, var6, 16777215, param0);
          var6++;
        } while (var7 == 0);
        var6 = var4;
        do {
          if (var6 >= var5) {
            var4 = 600 + param1;
            var5 = 25 + var4;
            break;
          }
          SoftwareRasterizer.drawLineAlpha(var6, 0, 0, var6, 16777215, param0);
          var6++;
        } while (var7 == 0);
        if (param2 != 13551) {
          return;
        }
        var6 = var4;
        while (var5 > var6) {
          SoftwareRasterizer.drawLineAlpha(var6, 0, 0, var6, 16777215, param0);
          var6++;
          if (var7 == 0) {
            continue;
          }
          break;
        }
        return;
    }

    final static void loadChessLogoMeshes(int param0, ResourceArchive param1) {
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        LogoMeshData var5 = null;
        int[] var6 = null;
        int var7 = 0;
        BitPacketBuffer var8 = null;
        BitPacketBuffer var9 = null;
        var7 = Chess.field_G;
        try {
          var8 = new BitPacketBuffer(param1.getFileByName("logo.fo3d", 30045, ""));
          var9 = var8;
          if (param0 != -8428) {
            field_f = 65;
          }
          var3 = var9.readUnsignedByte(param0 ^ 8372);
          var9.beginBitAccess(param0 ^ 18713);
          ChessBoardAndScoreSupport.field_e = AudioAndLogoMaterialSupport.decodeLogoMaterials(param0 ^ 13190, var9);
          LobbyWidgetNode.field_v = new LogoMeshData[var3];
          ByteArrayPoolSupport.field_a = new int[var3][];
          var4 = 0;
          do {
            if (var4 >= var3) {
              var9.endBitAccess((byte) 67);
              break;
            }
            LobbyWidgetNode.field_v[var4] = ChessAchievementSubmission.readLogoMesh(var8, true);
            var4++;
          } while (var7 == 0);
          var4 = 0;
          while (var4 < var3) {
            var5 = LobbyWidgetNode.field_v[var4];
            var5.scaleMeshVertices(6, 6, (byte) -70, 6, 1);
            var5.computeMeshBoundsIfNeeded(param0 ^ -24341);
            var6 = new int[]{var5.field_K + var5.field_P >> 1, var5.field_I + var5.field_v >> 1, var5.field_x + var5.field_n >> 1};
            ByteArrayPoolSupport.field_a[var4] = var6;
            var5.translateMeshVertices(-var6[1], -var6[0], -var6[2], (byte) -81);
            var4++;
            if (var7 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_17_0 = var2;
          stackIn_17_1 = new StringBuilder().append("aa.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    private final void leaveActiveMatchScreen(int param0, boolean param1) {
        int var3 = 0;
        if (ArchiveSourceManager.field_i) {
          var3 = param1 ? 1 : 0;
          ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var3 != 0, 28333, -5);
        }
        if (DefaultTextWidgetRenderer.field_h) {
          AccountAndClientServiceSupport.writeSpectateTableRequest(11, (byte) -60, 0);
        }
        if (param0 != 11) {
          this.field_d = -42;
        }
    }

    private final void handleVerticalMenuNavigation(int param0) {
        if (!this.field_e.isPointerHeld(false) &&
          AccountRequestText.field_a == 98) {
          do {
            this.field_e.field_h = this.field_e.field_h - 1;
            if (0 > this.field_e.field_h) {
              this.field_e.field_h = -1 + this.field_e.field_f;
            }
          } while (ChessMatchStatsSubmission.field_q[IntrusiveDeque.field_f][this.field_e.field_h] == 35);
          this.field_e.field_e = false;
        }
        if (!this.field_e.isPointerHeld(false)) {
          if (AccountRequestText.field_a != 99) {
          } else {
            do {
              this.field_e.field_h = this.field_e.field_h + 1;
              if (this.field_e.field_f <= this.field_e.field_h) {
                this.field_e.field_h = 0;
              }
            } while (ChessMatchStatsSubmission.field_q[IntrusiveDeque.field_f][this.field_e.field_h] == 35);
            this.field_e.field_e = false;
          }
        }
        if (param0 != -36) {
          field_i = -71;
        }
        this.field_e.captureCurrentKey((byte) -61);
    }

    private final void handleScreenMenuAction(boolean param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        HorizontalSpriteSlider var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var5Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var11 = Chess.field_G;
        if (param1 != 2) {
          field_f = -103;
        }
        var4 = ChessMatchStatsSubmission.field_q[this.field_c][param2];
        if (this.field_e.isClickOrConfirmRequested((byte) 91) &&
          var4 != 14 &&
          var4 != 15 &&
          var4 != 32) {
          LoginPanel.playClientSoundEffect(ResourceArchive.field_l[0], 59);
        }
        regionExit1: {
          regionExit2: {
            boolean decompiledFrameRemainder1 = true;
            regionExit3: {
              regionExit4: {
                boolean decompiledFrameRemainder19 = true;
                boolean decompiledFrameRemainder18 = true;
                boolean decompiledFrameRemainder17 = true;
                boolean decompiledFrameRemainder16 = true;
                boolean decompiledFrameRemainder15 = true;
                boolean decompiledFrameRemainder14 = true;
                boolean decompiledFrameRemainder13 = true;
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
                regionExit5: {
                  regionExit6: {
                    regionExit7: {
                      regionExit8: {
                        boolean decompiledFrameRemainder0 = true;
                        var9 = var4;
                        if ((var9 != 0) &&
                          (decompiledFrameRemainder0 = (var9 != 1 ||
                          var11 != 0))) {
                          if (var9 == 2 &&
                            var11 == 0) {
                            break regionExit8;
                          }
                          if (var9 == 37 &&
                            var11 == 0) {
                            break regionExit8;
                          }
                          if (var9 == 6 &&
                            var11 == 0) {
                            break regionExit7;
                          }
                          if (18 == var9 &&
                            var11 == 0) {
                            break regionExit6;
                          }
                          if (var9 == 16 &&
                            var11 == 0) {
                            break regionExit5;
                          }
                          decompiledFrameRemainder2 = (var9 != 4 ||
                            var11 != 0);
                          if ((decompiledFrameRemainder2) &&
                            (decompiledFrameRemainder3 = (var9 != 7 ||
                            var11 != 0)) &&
                            (decompiledFrameRemainder4 = (var9 != 3 ||
                            var11 != 0)) &&
                            (decompiledFrameRemainder5 = (var9 != 14 ||
                            var11 != 0)) &&
                            (decompiledFrameRemainder6 = (var9 != 15)) &&
                            (decompiledFrameRemainder7 = (var9 != 5)) &&
                            (decompiledFrameRemainder8 = (var9 != 26 ||
                            var11 != 0)) &&
                            (decompiledFrameRemainder9 = (8 != var9 ||
                            var11 != 0)) &&
                            (decompiledFrameRemainder10 = (var9 != 9)) &&
                            (decompiledFrameRemainder11 = (10 != var9)) &&
                            (decompiledFrameRemainder12 = (11 != var9)) &&
                            (decompiledFrameRemainder13 = (var9 != 12 ||
                            var11 != 0)) &&
                            (decompiledFrameRemainder14 = (var9 != 17 ||
                            var11 != 0)) &&
                            (decompiledFrameRemainder15 = (var9 != 13 ||
                            var11 != 0)) &&
                            (decompiledFrameRemainder16 = (30 != var9 ||
                            var11 != 0)) &&
                            (decompiledFrameRemainder17 = (var9 != 27)) &&
                            (decompiledFrameRemainder18 = (28 != var9)) &&
                            (decompiledFrameRemainder19 = (29 != var9 ||
                            var11 != 0))) {
                            if (var9 == 31) {
                              break regionExit4;
                            }
                            if (var9 == 19 &&
                              var11 == 0) {
                              break regionExit3;
                            }
                            if (var9 == 20 &&
                              var11 == 0) {
                              break regionExit3;
                            }
                            if (var9 == 21 &&
                              var11 == 0) {
                              break regionExit3;
                            }
                            if (22 == var9 &&
                              var11 == 0) {
                              break regionExit3;
                            }
                            if (var9 == 23 &&
                              var11 == 0) {
                              break regionExit3;
                            }
                            if (var9 == 24 &&
                              var11 == 0) {
                              break regionExit3;
                            }
                            if (var9 == 25) {
                              break regionExit3;
                            }
                            if (var9 == 33) {
                              break regionExit1;
                            }
                            if (var9 == 34 &&
                              var11 == 0) {
                              break regionExit2;
                            }
                            if (var9 == 35 &&
                              var11 == 0) {
                              break regionExit2;
                            }
                            if (32 != var9) {
                              break regionExit2;
                            }
                            decompiledFrameRemainder1 = (var11 != 0);
                          }
                        }
                        if ((decompiledFrameRemainder19) &&
                          (decompiledFrameRemainder18) &&
                          (decompiledFrameRemainder17) &&
                          (decompiledFrameRemainder16) &&
                          (decompiledFrameRemainder15) &&
                          (decompiledFrameRemainder14) &&
                          (decompiledFrameRemainder13) &&
                          (decompiledFrameRemainder12) &&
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
                          if (!this.field_e.isClickOrConfirmRequested((byte) 34)) {
                            break regionExit1;
                          }
                          AsyncUrlDownload.field_h = -3;
                          EncodedNameLoginCredentials.updateMainScreenViewFlag(-7125);
                          if (var11 == 0) {
                            break regionExit2;
                          }
                        }
                        if ((decompiledFrameRemainder19) &&
                          (decompiledFrameRemainder18) &&
                          (decompiledFrameRemainder17) &&
                          (decompiledFrameRemainder16) &&
                          (decompiledFrameRemainder15) &&
                          (decompiledFrameRemainder14) &&
                          (decompiledFrameRemainder13) &&
                          (decompiledFrameRemainder12) &&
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
                          if (!this.field_e.isClickOrConfirmRequested((byte) 34)) {
                            break regionExit2;
                          }
                          if (!PcmOutputWorker.isSignedOutLobbyMode(-3)) {
                            var9 = param0 ? 1 : 0;
                            ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var9 != 0, 28333, -4);
                            if (var11 == 0) {
                              break regionExit2;
                            }
                          }
                          LobbyRosterAndInterfaceSupport.configureInterfaceThemeFromSprites(0, WeightedLruCache.field_j.field_t + (WeightedLruCache.field_j.field_H - 2), WeightedLruCache.field_j.field_H, TextDecodingAndLobbyAssets.field_b, (byte) 113, 320, 240, TextDecodingAndLobbyAssets.field_b, MusicVolumeAndChatState.field_d, 8, 2, WeightedLruCache.field_j, param0, 8, true);
                          if (var11 == 0) {
                            break regionExit2;
                          }
                        }
                      }
                      if ((decompiledFrameRemainder19) &&
                        (decompiledFrameRemainder18) &&
                        (decompiledFrameRemainder17) &&
                        (decompiledFrameRemainder16) &&
                        (decompiledFrameRemainder15) &&
                        (decompiledFrameRemainder14) &&
                        (decompiledFrameRemainder13) &&
                        (decompiledFrameRemainder12) &&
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
                        if (!this.field_e.isClickOrConfirmRequested((byte) 84)) {
                          break regionExit2;
                        }
                        var9 = param0 ? 1 : 0;
                        ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var9 != 0, 28333, -1);
                        if (var11 == 0) {
                          break regionExit2;
                        }
                      }
                    }
                    if ((decompiledFrameRemainder19) &&
                      (decompiledFrameRemainder18) &&
                      (decompiledFrameRemainder17) &&
                      (decompiledFrameRemainder16) &&
                      (decompiledFrameRemainder15) &&
                      (decompiledFrameRemainder14) &&
                      (decompiledFrameRemainder13) &&
                      (decompiledFrameRemainder12) &&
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
                      if (!this.field_e.isClickOrConfirmRequested((byte) 35)) {
                        break regionExit2;
                      }
                      var9 = param0 ? 1 : 0;
                      ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var9 != 0, 28333, 0);
                      DequeWidgetContainer.field_D = false;
                      if (var11 == 0) {
                        break regionExit2;
                      }
                    }
                  }
                  if ((decompiledFrameRemainder19) &&
                    (decompiledFrameRemainder18) &&
                    (decompiledFrameRemainder17) &&
                    (decompiledFrameRemainder16) &&
                    (decompiledFrameRemainder15) &&
                    (decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13) &&
                    (decompiledFrameRemainder12) &&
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
                    if (!this.field_e.isClickOrConfirmRequested((byte) 36)) {
                      break regionExit1;
                    }
                    var9 = param0 ? 1 : 0;
                    ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var9 != 0, 28333, 0);
                    UiWidget.field_o = true;
                    if (var11 == 0) {
                      break regionExit2;
                    }
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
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
                  if (!this.field_e.isClickOrConfirmRequested((byte) 101)) {
                    break regionExit1;
                  }
                  var9 = param0 ? 1 : 0;
                  ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var9 != 0, param1 + 28331, 6);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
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
                  if (!this.field_e.isClickOrConfirmRequested((byte) 64)) {
                    break regionExit1;
                  }
                  var9Lifetime3 = param0 ? 1 : 0;
                  ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var9Lifetime3 != 0, param1 ^ 28335, 5);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
                  (decompiledFrameRemainder11) &&
                  (decompiledFrameRemainder10) &&
                  (decompiledFrameRemainder9) &&
                  (decompiledFrameRemainder8) &&
                  (decompiledFrameRemainder7) &&
                  (decompiledFrameRemainder6) &&
                  (decompiledFrameRemainder5) &&
                  (decompiledFrameRemainder4) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 40)) {
                    break regionExit1;
                  }
                  var9Lifetime2 = LeaderboardQuery.field_s;
                  var10 = param0 ? 1 : 0;
                  ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var10 != 0, 28333, var9Lifetime2);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
                  (decompiledFrameRemainder11) &&
                  (decompiledFrameRemainder10) &&
                  (decompiledFrameRemainder9) &&
                  (decompiledFrameRemainder8) &&
                  (decompiledFrameRemainder7) &&
                  (decompiledFrameRemainder6) &&
                  (decompiledFrameRemainder5) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 101)) {
                    break regionExit2;
                  }
                  var9Lifetime1 = param0 ? 1 : 0;
                  ChessBoardState.switchChessScreen(AsyncUrlDownload.field_h, var9Lifetime1 != 0, 28333, 4);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
                  (decompiledFrameRemainder11) &&
                  (decompiledFrameRemainder10) &&
                  (decompiledFrameRemainder9) &&
                  (decompiledFrameRemainder8) &&
                  (decompiledFrameRemainder7) &&
                  (decompiledFrameRemainder6) &&
                  (decompiledFrameRemainder1)) {
                  var5 = AlphaWidgetContainer.field_S;
                  if (this.field_e.isHomePressed((byte) 94)) {
                    MusicVolumeAndChatState.setMusicVolume(0, (byte) 81);
                  }
                  if (this.field_e.isEndPressed(true)) {
                    MusicVolumeAndChatState.setMusicVolume(80, (byte) 84);
                  }
                  if (this.field_e.isPointerHeld(false)) {
                    MusicPatchPcmStream.field_q.updateSpriteSliderInput((byte) 57);
                    if (!MusicPatchPcmStream.field_q.field_d) {
                      if (MusicPatchPcmStream.field_q.field_i > BufferedSocket.field_k) {
                        MusicVolumeAndChatState.setMusicVolume(0, (byte) 87);
                        if (var11 != 0) {
                          MusicVolumeAndChatState.setMusicVolume(80, (byte) 99);
                          MusicVolumeAndChatState.setMusicVolume(MusicPatchPcmStream.field_q.field_x, (byte) 95);
                        }
                      } else {
                        MusicVolumeAndChatState.setMusicVolume(80, (byte) 99);
                        if (var11 != 0) {
                          MusicVolumeAndChatState.setMusicVolume(MusicPatchPcmStream.field_q.field_x, (byte) 95);
                        }
                      }
                    } else {
                      MusicVolumeAndChatState.setMusicVolume(MusicPatchPcmStream.field_q.field_x, (byte) 95);
                    }
                  }
                  if (this.field_e.isLeftPressed(-97)) {
                    LoginCredentials.decreaseMusicVolume(false);
                  }
                  if (this.field_e.isRightPressed(97)) {
                    TextFieldValidator.increaseMusicVolume(1);
                  }
                  if (AlphaWidgetContainer.field_S == var5) {
                    break regionExit2;
                  }
                  MusicPatchPcmStream.field_q.field_x = AlphaWidgetContainer.field_S;
                  LoginPanel.playClientSoundEffect(ResourceArchive.field_l[0], 18);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
                  (decompiledFrameRemainder11) &&
                  (decompiledFrameRemainder10) &&
                  (decompiledFrameRemainder9) &&
                  (decompiledFrameRemainder8) &&
                  (decompiledFrameRemainder7) &&
                  (decompiledFrameRemainder1)) {
                  var5Lifetime1 = AudioVolumeAndLobbyText.field_b;
                  if (this.field_e.isHomePressed((byte) 94)) {
                    ClientAudioAndRenderSupport.setMasterVolumeFromLevel(80, 0);
                  }
                  if (this.field_e.isEndPressed(true)) {
                    ClientAudioAndRenderSupport.setMasterVolumeFromLevel(80, 80);
                  }
                  if (this.field_e.isPointerHeld(false)) {
                    QuickChatParameterType.field_b.updateSpriteSliderInput((byte) 90);
                    if (QuickChatParameterType.field_b.field_d) {
                      ClientAudioAndRenderSupport.setMasterVolumeFromLevel(80, QuickChatParameterType.field_b.field_x);
                      if (var11 != 0) {
                        if (QuickChatParameterType.field_b.field_i > BufferedSocket.field_k) {
                          ClientAudioAndRenderSupport.setMasterVolumeFromLevel(param1 ^ 82, 0);
                          ClientAudioAndRenderSupport.setMasterVolumeFromLevel(param1 + 78, 80);
                        } else {
                          ClientAudioAndRenderSupport.setMasterVolumeFromLevel(param1 + 78, 80);
                        }
                      }
                    } else {
                      if (QuickChatParameterType.field_b.field_i > BufferedSocket.field_k) {
                        ClientAudioAndRenderSupport.setMasterVolumeFromLevel(param1 ^ 82, 0);
                        if (var11 != 0) {
                          ClientAudioAndRenderSupport.setMasterVolumeFromLevel(param1 + 78, 80);
                        }
                      } else {
                        ClientAudioAndRenderSupport.setMasterVolumeFromLevel(param1 + 78, 80);
                      }
                    }
                  }
                  if (this.field_e.isLeftPressed(param1 ^ -99)) {
                    CacheEntry.decreaseMasterVolume((byte) -104);
                  }
                  if (this.field_e.isRightPressed(97)) {
                    AudioAndLogoMaterialSupport.increaseMasterVolume((byte) 27);
                  }
                  if (var5Lifetime1 != AudioVolumeAndLobbyText.field_b) {
                    QuickChatParameterType.field_b.field_x = AudioVolumeAndLobbyText.field_b;
                    LoginPanel.playClientSoundEffect(ResourceArchive.field_l[0], -77);
                  }
                  LobbySelectionState.field_a = AudioVolumeAndLobbyText.field_b;
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
                  (decompiledFrameRemainder11) &&
                  (decompiledFrameRemainder10) &&
                  (decompiledFrameRemainder9) &&
                  (decompiledFrameRemainder8) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 111)) {
                    break regionExit2;
                  }
                  if (StripedProgressWidget.field_R != null) {
                    SpriteDecodeAndDisplaySupport.exitFullscreen(true);
                    if (var11 == 0) {
                      break regionExit2;
                    }
                  }
                  SpriteGeometry.configureDefaultAccountOverlayTheme(param0, 15);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
                  (decompiledFrameRemainder11) &&
                  (decompiledFrameRemainder10) &&
                  (decompiledFrameRemainder9) &&
                  (decompiledFrameRemainder1)) {
                  var6 = AccountOverlayLayout.field_b;
                  if (this.field_e.isNextOptionRequested(84)) {
                    AccountOverlayLayout.field_b = AccountOverlayLayout.field_b + 1;
                  }
                  if (this.field_e.isPreviousOptionRequested(0)) {
                    AccountOverlayLayout.field_b = AccountOverlayLayout.field_b - 1;
                  }
                  if (2 < AccountOverlayLayout.field_b) {
                    AccountOverlayLayout.field_b = 0;
                  }
                  if (0 > AccountOverlayLayout.field_b) {
                    AccountOverlayLayout.field_b = 2;
                  }
                  if (AccountOverlayLayout.field_b == var6) {
                    break regionExit2;
                  }
                  EncodedNameLoginCredentials.updateMainScreenViewFlag(-7125);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
                  (decompiledFrameRemainder11) &&
                  (decompiledFrameRemainder10) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 99)) {
                    break regionExit1;
                  }
                  BufferedRandomAccessFile.field_q = true;
                  AsyncUrlDownload.field_h = 0;
                  DequeWidgetContainer.field_D = false;
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
                  (decompiledFrameRemainder11) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 63)) {
                    break regionExit1;
                  }
                  MatchingFieldValidator.field_p.sendResignRequest(28);
                  AsyncUrlDownload.field_h = -1;
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder12) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 92)) {
                    break regionExit2;
                  }
                  MatchingFieldValidator.field_p.sendDrawOfferAction(true);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder13) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 92)) {
                    break regionExit1;
                  }
                  this.leaveActiveMatchScreen(param1 + 9, param0);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder14) &&
                  (decompiledFrameRemainder1)) {
                  if (this.field_e.isPreviousOptionRequested(0)) {
                    GameConnectionStage.field_e = GameConnectionStage.field_e - 1;
                    if (GameConnectionStage.field_e < 0) {
                      GameConnectionStage.field_e = -1 + CacheEntry.field_r.length;
                    }
                  }
                  if (!this.field_e.isNextOptionRequested(84)) {
                    break regionExit1;
                  }
                  GameConnectionStage.field_e = GameConnectionStage.field_e + 1;
                  if (CacheEntry.field_r.length != GameConnectionStage.field_e) {
                    break regionExit1;
                  }
                  GameConnectionStage.field_e = 0;
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder15) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 68)) {
                    break regionExit2;
                  }
                  if (this.field_c != 7) {
                    if (this.field_c != 6 &&
                      4 != IntrusiveDeque.field_f) {
                      break regionExit2;
                    }
                    ArchiveSourceManager.setMenuTextOffsets(this.field_c, this.field_c, false);
                    if (var11 == 0) {
                      break regionExit2;
                    }
                  }
                  ArchiveSourceManager.setMenuTextOffsets(this.field_c, this.field_c, false);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder16) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 116)) {
                    break regionExit2;
                  }
                  if (StripedProgressWidget.field_R != null) {
                    SpriteDecodeAndDisplaySupport.exitFullscreen(true);
                  }
                  LobbyContextMenuController.openQuitPage(ArrayWidgetContainer.getActiveApplet(81), true);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder17) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 123)) {
                    break regionExit2;
                  }
                  this.commitPawnPromotion((byte) 110, 5);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder18) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 119)) {
                    break regionExit1;
                  }
                  this.commitPawnPromotion((byte) 125, 4);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if ((decompiledFrameRemainder19) &&
                  (decompiledFrameRemainder1)) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 38)) {
                    break regionExit1;
                  }
                  this.commitPawnPromotion((byte) 112, 2);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
                if (decompiledFrameRemainder1) {
                  if (!this.field_e.isClickOrConfirmRequested((byte) 114)) {
                    break regionExit2;
                  }
                  this.commitPawnPromotion((byte) 118, 3);
                  if (var11 == 0) {
                    break regionExit2;
                  }
                }
              }
              if (decompiledFrameRemainder1) {
                if (!this.field_e.isClickOrConfirmRequested((byte) 43)) {
                  break regionExit2;
                }
                MatchingFieldValidator.field_p.field_t.selectSquareAndGenerateMoves(-1, false, -1);
                AsyncUrlDownload.field_h = -1;
                if (var11 == 0) {
                  break regionExit2;
                }
              }
            }
            if (decompiledFrameRemainder1) {
              if (this.field_e.field_e &&
                !this.field_e.isClickOrConfirmRequested((byte) 84)) {
                break regionExit2;
              }
              this.field_h = var4;
              if (var11 == 0) {
                break regionExit2;
              }
            }
            var7 = ScrollableLobbyPanel.field_Fb;
            if (var7 != null ||
              var11 != 0) {
              var7.updateSpriteSliderInput((byte) -119);
              if (null != AccountNameAvailabilityValidator.getDisplayedChessMatch(param1 + 23154)) {
                var7.field_y = AccountNameAvailabilityValidator.getDisplayedChessMatch(param1 ^ 23158).field_t.countRecordedMoves((byte) -113);
                if (var7.field_x == -1) {
                  var7.field_x = var7.field_y;
                }
              }
              var8 = 0;
              if (this.field_e.isRightPressed(97)) {
                ScrollableLobbyPanel.field_Fb.field_x = ScrollableLobbyPanel.field_Fb.field_x + 1;
                if (ScrollableLobbyPanel.field_Fb.field_y < ScrollableLobbyPanel.field_Fb.field_x) {
                  ScrollableLobbyPanel.field_Fb.field_x = ScrollableLobbyPanel.field_Fb.field_y;
                }
                var8 = 1;
              }
              if (this.field_e.isLeftPressed(param1 - 99)) {
                ScrollableLobbyPanel.field_Fb.field_x = ScrollableLobbyPanel.field_Fb.field_x - 1;
                if (0 > ScrollableLobbyPanel.field_Fb.field_x) {
                  ScrollableLobbyPanel.field_Fb.field_x = 0;
                }
                var8 = 1;
              }
              if (var7.field_d &&
                ScrollableLobbyPanel.field_Fb.field_x != AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_t.field_o) {
                var8 = 1;
              }
              if (var8 != 0) {
                AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_t.field_o = ScrollableLobbyPanel.field_Fb.field_x;
                LoginPanel.playClientSoundEffect(ResourceArchive.field_l[0], param1 + 122);
              }
            }
          }
        }
    }

    private final void commitPawnPromotion(byte param0, int param1) {
        if (param0 < 108) {
          this.field_d = 116;
        }
        if (AccountNameAvailabilityValidator.getDisplayedChessMatch(23156) != null &&
          param1 != 0) {
          AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_l = param1;
          AsyncUrlDownload.field_h = -1;
          AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).commitSelectedMove(AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_u, -111);
        }
    }

    final void updateScreenMenuInput(byte param0) {
        int var2 = 0;
        int var3 = 0;
        HorizontalSpriteSlider var4 = null;
        HorizontalSpriteSlider var5 = null;
        var3 = Chess.field_G;
        var2 = 0;
        while (var2 < 5) {
          ScrollableLobbyPane.field_Ib[var2].updateReplayButtonInput(-108);
          var2++;
          if (var3 == 0) {
            continue;
          }
          break;
        }
        var4 = ScrollableLobbyPanel.field_Fb;
        var5 = var4;
        if (var5 != null) {
          if (ScrollableLobbyPane.field_Ib[0].field_d) {
            var4.field_x = 0;
          }
          if (ScrollableLobbyPane.field_Ib[1].field_d) {
            var5.field_x = var5.field_x - 1;
          }
          if (ScrollableLobbyPane.field_Ib[2].field_u) {
            this.field_b = 50 + LobbyPlayerRow.field_Eb;
          }
          if (ScrollableLobbyPane.field_Ib[2].field_d &&
            this.field_b <= LobbyPlayerRow.field_Eb) {
            this.field_b = LobbyPlayerRow.field_Eb + 50;
            var5.field_x = var5.field_x + 1;
          }
          if (ScrollableLobbyPane.field_Ib[3].field_d) {
            var5.field_x = var5.field_x + 1;
          }
          if (ScrollableLobbyPane.field_Ib[4].field_d) {
            var5.field_x = var5.field_y;
          }
          var5.updateSpriteSliderInput((byte) 73);
        }
        if (param0 >= -91) {
          return;
        }
        if (this.field_d == 0) {
          this.field_d = QuickChatCacheSupport.field_d;
        }
        if (!LobbyPlayerRow.field_bc &&
          !ContextMenuOverlayState.field_a) {
          while (true) {
            if (MusicPatch.pollInputKeyEvent(18954)) {
              this.processMenuKeyboardInput((byte) 101);
              if (var3 == 0) {
                continue;
              }
            } else {
              this.field_e.updatePointerSelectionFromBounds(61, ChessMatchStatsSubmission.field_k[this.field_c], ChessMatchStatsSubmission.field_r[this.field_c], ChessMatchStatsSubmission.field_y[this.field_c], ChessMatchStatsSubmission.field_m[this.field_c]);
            }
            if (-1 == this.field_e.field_h) {
              break;
            }
            this.handleScreenMenuAction(true, 2, this.field_e.field_h);
            break;
          }
        }
        MusicPatchNode.field_w.setCameraOrbit(-0.1, (double)LobbyPlayerRow.field_Eb / 300.0, true);
    }

    final void initializeScreenSelection(byte param0, boolean param1, int param2) {
        if (this.field_e.field_h != -1) {
          param2 = this.field_e.field_h;
        }
        this.field_e.initializeSelection(param2, this.findMenuItemAtPointer(BufferedSocket.field_k, (byte) -89, ClientAudioAndRenderSupport.field_b), param1, 0);
        if (param0 >= 92) {
          DualLinkDeque.field_a = -1;
          LobbyChatMenuState.field_e = -1;
          return;
        }
    }

    final void releaseRankingsScreenData(byte param0) {
        if (param0 != -57) {
          return;
        }
        if (this.field_c == 4) {
          ChatContextAndLeaderboardSupport.field_b = null;
        }
    }

    ChessScreenController(int param0) {
        this.field_h = 19;
        this.field_d = QuickChatCacheSupport.field_d;
        this.field_c = param0;
        this.field_e = new MenuSelectionInput(ChessMatchStatsSubmission.field_q[this.field_c].length);
    }

    private final void drawAchievementList(int param0, boolean param1, int param2) {
        int stackIn_4_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_21_0 = 0;
        boolean stackIn_28_0 = false;
        int stackIn_63_0 = 0;
        int stackIn_66_0 = 0;
        int stackIn_72_0 = 0;
        boolean stackOut_27_0;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14_int = 0;
        int[] var14 = null;
        Object var15_ref = null;
        String var15_ref_String = null;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        BinaryBitmapFont var19 = null;
        BinaryBitmapFont var21 = null;
        int[] var24 = null;
        int var7Lifetime1;
        int var10Lifetime1;
        int var13Lifetime1;
        var18 = Chess.field_G;
        var19 = WeightedLruCache.field_j;
        var21 = var19;
        var5 = param2 + 90;
        var24 = new int[4];
        SoftwareRasterizer.saveClip(var24);
        SoftwareRasterizer.setClip(5 + var5, 135, var5 + 455, 385);
        var7 = 16772045;
        SoftwareRasterizer.fillRectangleVerticalGradient(5 + var5, 135, 450, 250, 13875857, 15987691);
        var7Lifetime1 = 5189423;
        var8 = 0;
        if (param0 != -18210) {
          this.releaseRankingsScreenData((byte) 94);
        }
        var9 = 16;
        while (true) {
          stackIn_4_0 = -481;
          if (stackIn_4_0 < ~var9) {
            stackIn_18_0 = 16;
            if (var18 == 0) {
              var10 = stackIn_18_0;
              while (640 > var10) {
                stackIn_4_0 = var8;
                stackIn_12_0 = (stackIn_4_0 != 0) ? 0 : 1;
                var8 = stackIn_12_0;
                if (var8 != 0) {
                  SoftwareRasterizer.fillRectangleAlpha(var10, var9, 44, 44, var7Lifetime1, 16);
                }
                var10 += 44;
              }
              var9 += 44;
              continue;
            }
          } else {
            SoftwareRasterizer.restoreClip(var24);
            stackIn_18_0 = param1 ? 1 : 0;
          }
          if (stackIn_18_0 != 0) {
            stackIn_21_0 = ChatAndSpriteState.field_b;
          } else {
            stackIn_21_0 = TextFieldFrameRenderer.field_w;
          }
          var9 = stackIn_21_0;
          var10Lifetime1 = var5 + 10;
          DualLinkDeque.field_a = -1;
          var11 = 146;
          if ((1024 & var9) == 0 &&
            ChessScreenAndThemeSupport.field_g != 1) {
            var12 = 44;
            if (var18 != 0) {
              var12 = 40;
            }
          } else {
            var12 = 40;
          }
          var13 = 0;
          while (true) {
            if (!(var13 < CachedArchiveSource.field_m.length)) {
              var10Lifetime1 = 16 + (var5 + param2);
              var11 = 210 + var21.field_q;
              this.field_d = 0;
              stackIn_63_0 = 0;
              break;
            }
            stackOut_27_0 = ChessScreenAndThemeSupport.field_f[var13];
            stackIn_63_0 = stackOut_27_0 ? 1 : 0;
            stackIn_28_0 = stackOut_27_0;
            if (var18 == 0) {
              boolean decompiledFrameRemainder0 = true;
              if (stackIn_28_0 ||
                0 != (var9 & 1 << var13)) {
                if (-1 == DualLinkDeque.field_a &&
                  BufferedSocket.field_k >= var10Lifetime1 &&
                  var10Lifetime1 + var12 >= BufferedSocket.field_k &&
                  ClientAudioAndRenderSupport.field_b >= var11 &&
                  ClientAudioAndRenderSupport.field_b <= var11 + 32) {
                  DualLinkDeque.field_a = var13;
                  if (1 == this.field_d) {
                    if (LobbyChatMenuState.field_e != DualLinkDeque.field_a) {
                      LobbyChatMenuState.field_e = DualLinkDeque.field_a;
                    } else {
                      LobbyChatMenuState.field_e = -1;
                    }
                    this.field_d = 0;
                  }
                }
                if ((1 << var13 & var9) == 0) {
                  decompiledFrameRemainder0 = !(param1);
                  if (decompiledFrameRemainder0) {
                    if (var13 == LobbyChatMenuState.field_e) {
                      ArchiveIndex.field_n.drawQuarterSizeAveraged(6 + var10Lifetime1 + param2, var11);
                    } else if (var13 != DualLinkDeque.field_a) {
                      ArchiveIndex.field_n.drawQuarterSizeAveraged(param2 + 6 + var10Lifetime1, var11);
                    } else {
                      ArchiveIndex.field_n.drawQuarterSizeAveraged(6 + (var10Lifetime1 + param2), var11);
                    }
                  }
                } else {
                  ContactRosterAndTextSupport.field_c[var13].drawQuarterSizeAveraged(6 + var10Lifetime1, var11);
                }
                if (decompiledFrameRemainder0) {
                  if (DualLinkDeque.field_a == var13) {
                    SoftwareRasterizer.drawRectangleOutlineAlpha(var10Lifetime1 + 6, var11, 32, 32, 3100495, 64);
                  }
                  if (var13 == LobbyChatMenuState.field_e) {
                    SoftwareRasterizer.drawRectangleOutline(var10Lifetime1 + 6, var11, 32, 32, 3100495);
                  }
                  SoftwareRasterizer.drawHorizontalLine(-10 + var10Lifetime1, 32 + (var11 + 5), var12 + 20, 1);
                  var10Lifetime1 = var10Lifetime1 + var12;
                }
              }
              var13++;
              continue;
            }
            break;
          }
          if (stackIn_63_0 == ~LobbyChatMenuState.field_e) {
            stackIn_66_0 = DualLinkDeque.field_a;
          } else {
            stackIn_66_0 = LobbyChatMenuState.field_e;
          }
          boolean decompiledFrameCompleted0 = true;
          var13Lifetime1 = stackIn_66_0;
          if (-1 != var13Lifetime1) {
            var21.drawCentred("<u=000001>" + CachedArchiveSource.field_m[var13Lifetime1] + "</u>", param2 + 320, 210, 1, -1);
            if (PcmOutputWorker.isSignedOutLobbyMode(param0 + 18207)) {
              ClientOverlayAndReplySupport.field_b.drawCentred(DateInputWidget.field_N, 320 + param2, var11, 1, -1);
            }
            stackIn_72_0 = ((1 << var13Lifetime1 & var9) == 0) ? 0 : 1;
            var14_int = stackIn_72_0;
            var15_ref = null;
            if (var14_int != 0) {
              ContactRosterAndTextSupport.field_c[var13Lifetime1].draw(var10Lifetime1, var11);
              var15_ref_String = LobbyRosterAndInterfaceSupport.field_d;
            } else {
              ArchiveIndex.field_n.draw(var10Lifetime1, var11);
              var15_ref_String = DefaultWidgetThemeSupport.field_d;
            }
            var21.drawString(var15_ref_String, var10Lifetime1, ArchiveIndex.field_n.field_h + var11 + var21.field_q, 1, -1);
            var10Lifetime1 = var10Lifetime1 + (16 + ArchiveIndex.field_n.field_k + 20);
            var16 = 460 + var5;
            var19.drawParagraph(WidgetAppearance.field_a[var13Lifetime1], var10Lifetime1, var11, -var10Lifetime1 + (-10 + var16), 480, 1, -1, 0, 0, var21.field_C);
            var11 += 7;
            var21.drawString(LobbyScrollbar.field_Ob + DequeWidgetContainer.field_J[var13Lifetime1], var10Lifetime1, var11 + 4 * var21.field_q, 1, -1);
            var11 = var11 + (-(HighscorePlayerEntry.field_e.field_h / 4) + 128);
            var21.drawString(SecondaryNodeDequeIterator.field_d, var10Lifetime1, var21.field_C + var11, 1, -1);
            var17 = 0;
            while (var17 < RichTextWidget.field_ab[var13Lifetime1]) {
              HighscorePlayerEntry.field_e.drawQuarterSizeAveraged(var17 * 5 + var21.stringWidth(SecondaryNodeDequeIterator.field_d) + (10 + var10Lifetime1), var11);
              var17++;
              if (var18 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if ((decompiledFrameCompleted0) &&
              (var18 != 0)) {
              var21.drawCentred(TextDecodingAndLobbyAssets.field_d, param2 + 320, 210, 1, -1);
            }
          } else {
            var21.drawCentred(TextDecodingAndLobbyAssets.field_d, param2 + 320, 210, 1, -1);
          }
          var14 = new int[]{1, 16777215, 3100495, 3100495, 3100495};
          var15 = 4;
          while (var15 >= 0) {
            SoftwareRasterizer.drawRoundedRectangleOutline(var15 + var5, var15 + 130, 460 - (var15 << 1), 260 - (var15 << 1), 10 - var15, var14[var15]);
            SoftwareRasterizer.drawRoundedRectangleOutline(var15 + var5, var15 + 130, 460 - (var15 << 1), 260 - (var15 << 1), 10 - (var15 << 1), var14[var15]);
            var15--;
            if (var18 == 0) {
              continue;
            }
            break;
          }
          return;
        }
    }

    final static RgbSprite[] createSingleTileFrameSprites(RgbSprite param0, int param1) {
        RgbSprite[] var2 = null;
        RuntimeException var2_ref = null;
        RgbSprite[] var3 = null;
        RgbSprite[] stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new RgbSprite[9];
          var2 = var3;
          var3[param1] = param0;
          stackIn_1_0 = var2;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_4_0 = var2_ref;
          stackIn_4_1 = new StringBuilder().append("aa.I(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_g = null;
        if (param0 != 0) {
          field_g = (LobbyWidget) null;
        }
    }

    private final void drawRankingsPanel(int param0, int param1) {
        int stackIn_4_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_17_0 = 0;
        String stackIn_35_0 = null;
        String stackIn_46_0 = null;
        int var4 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        int[] var10 = null;
        String var11_ref_String = null;
        int var11 = 0;
        String[] var12_ref_String__ = null;
        int var12 = 0;
        int[] var13 = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22_int = 0;
        String var22 = null;
        int var23_int = 0;
        String var23 = null;
        String var24 = null;
        String var25 = null;
        String var26 = null;
        String var27 = null;
        String var28 = null;
        int var29 = 0;
        BinaryBitmapFont var31 = null;
        String var32 = null;
        String var33 = null;
        String var34 = null;
        int[] var37 = null;
        String var25Lifetime1;
        int var6Lifetime1;
        int var9Lifetime1;
        int var17Lifetime1;
        var29 = Chess.field_G;
        var31 = WeightedLruCache.field_j;
        ChessMatchStatsSubmission.field_y[4] = ChessMatchStatsSubmission.field_y[6];
        if (param0 != -481) {
          return;
        }
        var4 = 70 + param1;
        var37 = new int[4];
        SoftwareRasterizer.saveClip(var37);
        SoftwareRasterizer.setClip(5 + var4, 135, -10 + var4 + 5 + 500, 385);
        SoftwareRasterizer.fillRectangleVerticalGradient(5 + var4, 135, 490, 250, 13875857, 15987691);
        var6 = 16772045;
        var6Lifetime1 = 5189423;
        var7 = 0;
        var8 = 16;
        while (true) {
          stackIn_4_0 = -481;
          if (stackIn_4_0 < ~var8) {
            stackIn_17_0 = 16;
            if (var29 == 0) {
              var9 = stackIn_17_0;
              while (var9 < 640) {
                stackIn_4_0 = var7;
                stackIn_12_0 = (stackIn_4_0 != 0) ? 0 : 1;
                var7 = stackIn_12_0;
                if (var7 != 0) {
                  SoftwareRasterizer.fillRectangleAlpha(var9, var8, 44, 44, var6Lifetime1, 16);
                }
                var9 += 44;
              }
              var8 += 44;
              continue;
            }
          } else {
            SoftwareRasterizer.restoreClip(var37);
            var8 = 110 + param1;
            stackIn_17_0 = 550 + param1;
          }
          var9Lifetime1 = stackIn_17_0;
          if (!PcmOutputWorker.isSignedOutLobbyMode(-3)) {
            if (ChatContextAndLeaderboardSupport.field_b == null) {
              ChatContextAndLeaderboardSupport.field_b = FullscreenStatusDialog.getOrRequestLeaderboard(true, 7, 0, 10);
            }
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted0 = true;
            var10_int = GameConnectionStage.field_e;
            if (!ChatContextAndLeaderboardSupport.field_b.field_l) {
              var11_ref_String = ChessBoardAndScoreSupport.field_c;
              decompiledFrameRemainder0 = (var29 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (null == ChatContextAndLeaderboardSupport.field_b.field_t) {
                var11_ref_String = GuestPlayConfirmationForm.field_O;
                decompiledFrameRemainder0 = (var29 != 0);
              }
              if (decompiledFrameRemainder0) {
                var11_ref_String = ResourceArchive.field_h;
                var12_ref_String__ = ChatContextAndLeaderboardSupport.field_b.field_t[var10_int];
                var13 = ChatContextAndLeaderboardSupport.field_b.field_j[var10_int];
                var14 = 140 + var31.field_C;
                var15 = 1;
                var31.drawString(HighscorePlayerEntry.field_j, var8, var14, var15, -1);
                var31.drawRightAligned(GameConnectionStage.field_f, -220 + var9Lifetime1, var14, var15, -1);
                var31.drawRightAligned(ChessBoardRenderer.field_y, var9Lifetime1 - 150, var14, var15, -1);
                var31.drawCentred(ModalDialogHost.field_O, -115 + var9Lifetime1, var14, var15, -1);
                var31.drawCentred(AccountNameCheck.field_g, var9Lifetime1 - 65, var14, var15, -1);
                var31.drawCentred(IntrusiveNodeHashTable.field_a, var9Lifetime1 - 15, var14, var15, -1);
                SoftwareRasterizer.drawHorizontalLineAlpha(-35 + var8, 1 + var14, 50 + var9Lifetime1 - var8, 1, 128);
                SoftwareRasterizer.drawHorizontalLineAlpha(var8 - 35, var14 + 1 + 2, -var8 + var9Lifetime1 + 50, 1, 128);
                var14 += 20;
                var16 = 0;
                var17 = 0;
                while (var17 < 10) {
                  if (var29 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                  if (null != var12_ref_String__[var17]) {
                    var18 = 1;
                    var19 = var13[4 * var17 + 1];
                    var20 = var13[var17 * 4 + 2];
                    var21 = var13[var17 * 4 + 3];
                    var22_int = var13[4 * var17];
                    var23_int = var19 - (-var20 - var21);
                    var32 = var12_ref_String__[var17];
                    if (MusicPatchNode.matchesLocalDisplayName((byte) 13, var32)) {
                      var16 = 1;
                      var18 = 13732679;
                    }
                    var31.drawRightAligned(var17 + 1 + ". ", var8, var14, var18, -1);
                    var31.drawString(var32, var8, var14, var18, -1);
                    var31.drawRightAligned(Integer.toString(var22_int), -220 + var9Lifetime1, var14, var18, -1);
                    if (var23_int > 50) {
                      stackIn_35_0 = "50+";
                    } else {
                      stackIn_35_0 = Integer.toString(var23_int);
                    }
                    var33 = stackIn_35_0;
                    var25 = var33;
                    var31.drawRightAligned(var33, var9Lifetime1 - 150, var14, var18, -1);
                    if (var23_int != 0) {
                      var26 = MatchingFieldValidator.substituteIndexedPlaceholders(LoginPanel.field_S, new String[]{Integer.toString(100 * var19 / var23_int)}, (byte) -95);
                      var27 = MatchingFieldValidator.substituteIndexedPlaceholders(LoginPanel.field_S, new String[]{Integer.toString(var21 * 100 / var23_int)}, (byte) -59);
                      var28 = MatchingFieldValidator.substituteIndexedPlaceholders(LoginPanel.field_S, new String[]{Integer.toString(100 * var20 / var23_int)}, (byte) -96);
                    } else {
                      var28 = Chess.field_C;
                      var27 = Chess.field_C;
                      var26 = Chess.field_C;
                    }
                    var31.drawCentred(var26, var9Lifetime1 - 115, var14, var18, -1);
                    var31.drawCentred(var27, -65 + var9Lifetime1, var14, var18, -1);
                    var31.drawCentred(var28, var9Lifetime1 - 15, var14, var18, -1);
                    SoftwareRasterizer.drawHorizontalLineAlpha(var8 - 35, var14 + 1, var9Lifetime1 - var8 + 50, 1, 32);
                    SoftwareRasterizer.drawVerticalLineAlpha(-278 + var9Lifetime1, -19 + var14, 20, 1, 16);
                    SoftwareRasterizer.drawVerticalLineAlpha(-215 + var9Lifetime1, 1 - (-var14 + 20), 20, 1, 16);
                    SoftwareRasterizer.drawVerticalLineAlpha(var9Lifetime1 - 140, 1 + var14 - 20, 20, 1, 16);
                    SoftwareRasterizer.drawVerticalLineAlpha(-90 + var9Lifetime1, -20 + (var14 + 1), 20, 1, 16);
                    var11_ref_String = "";
                    SoftwareRasterizer.drawVerticalLineAlpha(var9Lifetime1 - 40, var14 - 19, 20, 1, 16);
                  }
                  var14 += 20;
                  var17++;
                }
                if ((decompiledFrameCompleted0) &&
                  (var16 == 0 &&
                  var11_ref_String.length() == 0)) {
                  var17Lifetime1 = 13732679;
                  var31.drawString(LobbyWidget.field_J, var8, var14, var17Lifetime1, -1);
                  var31.drawRightAligned(Integer.toString(ChatContextAndLeaderboardSupport.field_b.field_k), var9Lifetime1 - 220, var14, var17Lifetime1, -1);
                  var18 = ChatContextAndLeaderboardSupport.field_b.field_m;
                  var19 = ChatContextAndLeaderboardSupport.field_b.field_r;
                  var20 = ChatContextAndLeaderboardSupport.field_b.field_p;
                  var21 = var20 + var18 + var19;
                  if (50 < var21) {
                    stackIn_46_0 = "50+";
                  } else {
                    stackIn_46_0 = Integer.toString(var21);
                  }
                  var34 = stackIn_46_0;
                  var25Lifetime1 = var34;
                  var31.drawRightAligned(var34, -150 + var9Lifetime1, var14, var17Lifetime1, -1);
                  if (0 != var21) {
                    var22 = MatchingFieldValidator.substituteIndexedPlaceholders(LoginPanel.field_S, new String[]{Integer.toString(100 * var18 / var21)}, (byte) -102);
                    var23 = MatchingFieldValidator.substituteIndexedPlaceholders(LoginPanel.field_S, new String[]{Integer.toString(var19 * 100 / var21)}, (byte) -88);
                    var24 = MatchingFieldValidator.substituteIndexedPlaceholders(LoginPanel.field_S, new String[]{Integer.toString(var20 * 100 / var21)}, (byte) -98);
                  }
                  if (0 == var21 ||
                    var29 != 0) {
                    var24 = Chess.field_C;
                    var23 = Chess.field_C;
                    var22 = Chess.field_C;
                  }
                  var31.drawCentred(var22, var9Lifetime1 - 115, var14, var17Lifetime1, -1);
                  var31.drawCentred(var23, -65 + var9Lifetime1, var14, var17Lifetime1, -1);
                  var31.drawCentred(var24, var9Lifetime1 - 15, var14, var17Lifetime1, -1);
                }
              }
            }
            var12 = 100 + var31.field_C + 140;
            var31.drawCentred(var11_ref_String, param1 + 330, var12, 1, -1);
            if (var29 != 0) {
              WeightedLruCache.field_j.drawCentred(DateInputWidget.field_N, param1 + 320, 240, 1, -1);
            }
          } else {
            WeightedLruCache.field_j.drawCentred(DateInputWidget.field_N, param1 + 320, 240, 1, -1);
          }
          var10 = new int[]{1, 16777215, 3100495, 3100495, 3100495};
          var11 = 4;
          while (var11 >= 0) {
            SoftwareRasterizer.drawRoundedRectangleOutline(var11 + var4, 130 + var11, 500 - (var11 << 1), 260 - (var11 << 1), -var11 + 10, var10[var11]);
            SoftwareRasterizer.drawRoundedRectangleOutline(var11 + var4, var11 + 130, -(var11 << 1) + 500, -(var11 << 1) + 260, 10 - (var11 << 1), var10[var11]);
            var11--;
            if (var29 == 0) {
              continue;
            }
            break;
          }
          return;
        }
    }

    private final int getMenuItemLeftEdge(int param0, int param1) {
        if (param0 != 0) {
          this.field_h = -33;
        }
        if (4 == this.field_c &&
          !PcmOutputWorker.isSignedOutLobbyMode(-3)) {
          return 2 > param1 ? 100 + 240 * param1 : 260;
        }
        if (this.field_c == 5) {
          return 180 * param1 + ChessMatchStatsSubmission.field_k[this.field_c];
        }
        return ChessMatchStatsSubmission.field_k[this.field_c];
    }

    private final void drawMatchReplayScreen(int param0) {
        int stackIn_51_0 = 0;
        int stackIn_51_1 = 0;
        RoundedTextButton stackIn_57_0 = null;
        boolean stackIn_59_1 = false;
        Object var2 = null;
        RgbSprite var2_ref = null;
        ChessBoardRenderer var3 = null;
        int var4 = 0;
        int var5_int = 0;
        HorizontalSpriteSlider var5 = null;
        int var6 = 0;
        int var7 = 0;
        String[] var8 = null;
        int var9 = 0;
        String var10_ref_String = null;
        int var10 = 0;
        String[] var11_ref_String__ = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        String var16 = null;
        int[] var20 = null;
        int var9Lifetime1;
        boolean decompiledFrameRemainder1 = true;
        var15 = Chess.field_G;
        if (AccountNameAvailabilityValidator.getDisplayedChessMatch(23156) != null) {
          boolean decompiledFrameRemainder0 = true;
          AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_t.rebuildMoveHistoryToPly(ScrollableLobbyPanel.field_Fb.field_y, -1);
          var2 = null;
          var3 = AccountNameAvailabilityValidator.getDisplayedChessMatch(param0 + 5234).field_t.field_K;
          if (var3 == null) {
            var4 = -1;
            decompiledFrameRemainder0 = (var15 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (!((ChessBoardState) ((Object) var3)).isCheckmated((byte) 61, 4096)) {
              if (((ChessBoardState) ((Object) var3)).isCheckmated((byte) 61, 0)) {
                var4 = 1;
                decompiledFrameRemainder0 = (var15 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_B.field_d) {
                  var4 = BoundedRandomAccessFile.getPlayerRelativeSide(AccountNameAvailabilityValidator.getDisplayedChessMatch(param0 ^ 7286).field_B.field_l, 0, AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_B.field_k);
                  if (var15 != 0) {
                    var4 = -1;
                    var4 = 0;
                  }
                } else {
                  var4 = -1;
                  if (var15 != 0) {
                    var4 = 0;
                  }
                }
              }
            } else {
              var4 = 0;
            }
          }
          boolean decompiledFrameRemainder2 = true;
          var5_int = var4;
          if (var5_int != 0) {
            if (var5_int == 1 &&
              var15 == 0) {
              var2_ref = ProgressMessageDialog.field_Bb;
              decompiledFrameRemainder2 = false;
            }
            else {
              if ((var5_int != -1) &&
                (-3 != var5_int)) {
                var2_ref = GameAppletShell.field_e;
                decompiledFrameRemainder2 = false;
              }
              if ((decompiledFrameRemainder2) &&
                (var5_int == -1 ||
                var15 == 0)) {
                var2_ref = GameAppletShell.field_e;
                decompiledFrameRemainder2 = false;
              }
            }
          }
          if (decompiledFrameRemainder2) {
            var2_ref = LobbyOverlayState.field_b;
          }
          boolean decompiledSharedTail0 = !(16 <= MultiMarkerSliderWidget.field_T);
          if (!decompiledSharedTail0) {
            this.drawMatchBoardBackdrop(param0 - 17792);
            var2_ref.drawWithOpacity(0, 0, (-4096 + MultiMarkerSliderWidget.field_T * 256) / 16);
            decompiledSharedTail0 = (var15 != 0);
          }
          if (decompiledSharedTail0) {
            var2_ref.drawOpaque(0, 0);
            SoftwareRasterizer.fillRoundedRectangleAlpha(15, 16, 210, 2 * PasswordLoginCredentials.getBoardVerticalOffset((byte) -63) + 435, 9, 13421772, 96);
          }
          var5 = ScrollableLobbyPanel.field_Fb;
          if (var5 != null) {
            var5.field_y = AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_t.countRecordedMoves((byte) -114);
            if (var5.field_x == -1) {
              var5.field_x = var5.field_y;
            }
          }
          var6 = PasswordLoginCredentials.getBoardVerticalOffset((byte) -63) * 2 + 435;
          var7 = ChessMatchStatsSubmission.field_m[3] + this.field_e.field_f * ChessMatchStatsSubmission.field_y[this.field_c];
          SoftwareRasterizer.fillRoundedRectangleAlpha(21, 218, 198, var6 - var7, 9, 1, 170);
          var8 = AccountNameAvailabilityValidator.getDisplayedChessMatch(param0 + 5234).field_t.field_L;
          if (var8 == null ||
            0 == var8.length) {
            var9 = WeightedLruCache.field_j.field_t + WeightedLruCache.field_j.field_C;
            var10_ref_String = TextFieldFrameRenderer.field_F;
            var11_ref_String__ = new String[50];
            var20 = new int[50];
            var13 = 0;
            while (true) {
              if (var13 < 50) {
                var20[var13] = 200;
                var13++;
                if (var15 == 0) {
                  continue;
                }
              } else {
                var13 = WeightedLruCache.field_j.wrapText(var10_ref_String, var20, var11_ref_String__);
              }
              break;
            }
            var14 = var13 * var9 + var9 / 2;
            SoftwareRasterizer.fillRoundedRectangleAlpha(331, 191, 218, 18 + var14, 9, 13421772, 96);
            SoftwareRasterizer.fillRoundedRectangleAlpha(335, 195, 210, var14 + 10, 9, 1, 170);
            WeightedLruCache.field_j.drawParagraph(var10_ref_String, 340, 200, 200, var14, 16777215, 1, 1, 1, var9);
            decompiledFrameRemainder1 = (var15 != 0);
          }
          if (decompiledFrameRemainder1) {
            AccountNameAvailabilityValidator.getDisplayedChessMatch(param0 ^ 7286).field_t.drawReplayBoard(true, LobbyPlayerRow.field_Eb, ScrollableLobbyPanel.field_Fb.field_x);
            var9Lifetime1 = var8.length;
            var11 = -1 + var9Lifetime1;
            var12 = 256;
            while (true) {
              boolean decompiledFrameRemainder3 = true;
              if (var11 >= 0) {
                stackIn_51_0 = 0;
                stackIn_51_1 = var12;
                decompiledFrameRemainder3 = (var15 == 0);
                if ((decompiledFrameRemainder3) &&
                  (stackIn_51_0 < stackIn_51_1)) {
                  var10 = (var11 - var9Lifetime1) * WeightedLruCache.field_j.field_q + var6;
                  var12 = 256 * (-var7 + var10) / (var6 - var7);
                  if (var12 >= 0) {
                    WeightedLruCache.field_j.drawStringAlpha(var8[var11], ChessMatchStatsSubmission.field_k[10], var10 + WeightedLruCache.field_j.field_C, 16777215, 1, var12);
                  }
                  var11--;
                  continue;
                }
              }
              if (decompiledFrameRemainder3) {
                if (!AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_b) {
                  break;
                }
                stackIn_51_0 = param0;
                stackIn_51_1 = 7286;
              }
              AccountNameAvailabilityValidator.getDisplayedChessMatch(stackIn_51_0 ^ stackIn_51_1).drawMatchChatToggle(param0 - 17921, true);
              break;
            }
          }
        }
        if (param0 != 17922) {
          var16 = (String) null;
          ChessScreenController.writeAppletSettingsCookie((java.applet.Applet) null, -125, (String) null);
        }
        ScrollableLobbyPanel.updateReplayPositionAndResult(0, 25);
        IntHashTable.field_b.field_J = (BitmapFont) ((Object) ClientOverlayAndReplySupport.field_b);
        stackIn_57_0 = IntHashTable.field_b;
        stackIn_59_1 = (DefaultTextWidgetRenderer.field_h) || (MatchPointerControl.field_j);
        stackIn_57_0.field_C = stackIn_59_1;
        IntHashTable.field_b.drawButtonForPointerState((byte) -2);
    }

    private final void drawMatchBoardBackdrop(int param0) {
        ChessBoardRenderer stackIn_10_0 = null;
        boolean stackIn_10_1 = false;
        boolean stackIn_11_2 = false;
        if (AccountNameAvailabilityValidator.getDisplayedChessMatch(param0 ^ 23286) == null) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 1, 64);
          return;
        }
        if (param0 != 130) {
          field_a = (String) null;
        }
        boolean decompiledSharedTail0 = !(AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_g);
        if (!decompiledSharedTail0) {
          AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_t.drawProjectedChessBoard(-78);
          decompiledSharedTail0 = (Chess.field_G != 0);
        }
        if (decompiledSharedTail0) {
          stackIn_10_0 = AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).field_t;
          stackIn_10_1 = AccountNameAvailabilityValidator.getDisplayedChessMatch(23156).shouldFlipOnlineBoard(0);
          stackIn_11_2 = (IntrusiveDeque.field_f == -1);
          ((ChessBoardRenderer) (Object) stackIn_10_0).drawFlatChessBoard(stackIn_10_1, stackIn_11_2, SettingsTextAndOverlayState.field_a, 0, (byte) -104, true);
        }
    }

    static {
        field_a = "Log in / Create account";
    }
}
