/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestAccountMenu extends FrontendMenu {
    static int field_f;
    private HighscoreCategoryMenu field_t;
    private int field_j;
    private boolean field_r;
    private boolean field_p;
    private int field_h;
    private boolean field_k;
    private boolean field_n;
    private int field_l;
    private MainMenu field_g;
    private int field_q;
    private int field_v;
    private int field_e;
    private boolean field_u;
    private boolean field_s;
    private int field_o;
    static String field_i;
    static String field_m;

    final void drawMenu(int param0) {
        int var15 = 0;
        int stackIn_5_0 = 0;
        MainMenu stackIn_9_0 = null;
        int stackIn_10_1 = 0;
        int stackIn_63_0 = 0;
        int stackIn_74_0 = 0;
        String stackIn_77_0 = null;
        BinaryBitmapFont stackIn_79_0 = null;
        String stackIn_80_1 = null;
        int stackIn_82_2;
        int stackIn_82_3;
        int stackIn_83_4 = 0;
        BinaryBitmapFont stackIn_85_0 = null;
        String stackIn_86_1 = null;
        MenuControl stackIn_106_0 = null;
        boolean stackIn_107_1 = false;
        int stackIn_110_2 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        RgbSprite var11;
        int var12;
        String var13;
        int var14;
        int var16;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var10Lifetime2;
        int var9Lifetime1Lifetime1;
        RgbSprite var11Lifetime1;
        RgbSprite var11Lifetime2;
        var16 = CrazyCrystals.field_B;
        this.field_g.drawMenuBackground(41);
        if (param0 != 8) {
          this.drawMenu(-19);
        }
        var2 = 580 * ByteStorage.field_a * ByteStorage.field_a / 400 + 30;
        if (!this.field_n) {
          stackIn_5_0 = this.field_v;
        } else {
          stackIn_5_0 = this.field_v - 30;
        }
        var3 = stackIn_5_0;
        var4 = this.field_l;
        IndexedSpriteState.drawTranslucentMenuBackdrop(30, PasswordValidator.field_o, var3, var4 - var3, (byte) -71, -30 + var2);
        SoftwareRasterizer.fillRectangleAlpha(38, var3 + 8, -46 + var2, -16 + (var4 - var3), 0, 192);
        if (this.field_g.field_f != 0) {
          return;
        }
        stackIn_9_0 = this.field_g;
        stackIn_10_1 = (this.field_u) ? -1 : 10;
        ((MainMenu) (Object) stackIn_9_0).drawMenuItems(stackIn_10_1, false);
        if (ByteStorage.field_a != 20) {
          return;
        }
        if (this.field_n) {
          FriendlyFirePenalty.field_l.drawCentred(PcmOutputWorker.field_a, 320, this.field_v - 5, 16777215, -1);
        }
        var5 = this.field_o;
        var6 = StyledWidgetRenderer.field_s;
        var7 = this.countAvailableGuestMenuEntries((byte) -55);
        var8 = 304 - 20 * (-1 + var7 / 2);
        if (this.field_n) {
          var6 = InteractiveWidget.field_y;
          var8 = 324 - 20 * SpriteAndCanvasSupport.countSetBits(var6, (byte) -37);
        }
        var9 = this.field_q;
        for (var10 = 0; 17 > var10; var10++) {
          if (this.isGuestMenuEntryAvailable(var10, (byte) -92) && (!this.field_n ||
            0 != (var6 & 1 << var10))) {
            regionExit1: {
              if (this.field_o != var10 && (!(var8 <= ScoreModifierCountStep.field_i) ||
                !(32 + var8 > ScoreModifierCountStep.field_i) ||
                !(IsaacRandom.field_h >= var9) ||
                !(IsaacRandom.field_h < var9 + 32))) {
                var11 = DraggableWidgetContainer.field_B;
                if (DelayedIncomingPacket.field_l <= 0 &&
                  (1 << var10 & 769) == 0) {
                  var11 = PauseMenu.field_k;
                }
                if ((1 << var10 & var6) != 0) {
                  var11 = ReflectionCheckAndCameraState.field_c[var10];
                }
                var11.draw(var8, var9);
                break regionExit1;
              }
              var11Lifetime2 = MirrorTile.field_q;
              if (DelayedIncomingPacket.field_l <= 0 &&
                (1 << var10 & 769) == 0) {
                var11Lifetime2 = WhirlpoolHasher.field_b;
              }
              if (0 != (var6 & 1 << var10)) {
                var11Lifetime2 = AppletCookieAndAchievementAssets.field_c[var10];
              }
              if (this.field_o != var10) {
                var11Lifetime2.drawDownscaledAreaAveraged(var8 - 2, -2 + var9, 36, 36);
                var5 = var10;
              } else {
                var11Lifetime2.drawDownscaledAreaAveraged(var8 - 4, -4 + var9, 40, 40);
              }
            }
            var8 += 40;
            if (!this.field_n &&
              var10 == var7 / 2 - 1) {
              var8 = var8 - var7 * 40 / 2;
              var9 += 40;
            }
          }
        }
        if (0 <= this.field_o) {
          var5 = this.field_o;
        }
        if (0 > var5) {
          if (!this.field_n ||
            0 != var6) {
            FriendlyFirePenalty.field_l.drawCentred(StickyBall.field_A, 320, -5 + this.field_h, 8438015, -1);
          }
        } else {
          stackIn_63_0 = ((var6 & 1 << var5) == 0) ? 0 : 1;
          var10Lifetime1 = stackIn_63_0;
          FriendlyFirePenalty.field_l.drawCentred(MouseWheelInput.field_e[var5], 320, -5 + this.field_h, 16760896, -1);
          var11Lifetime1 = MirrorTile.field_q;
          if (DelayedIncomingPacket.field_l <= 0 &&
            (1 << var5 & 769) == 0) {
            var11Lifetime1 = WhirlpoolHasher.field_b;
          }
          if (var10Lifetime1 != 0) {
            var11Lifetime1 = AppletCookieAndAchievementAssets.field_c[var5];
          }
          var8Lifetime1 = 256;
          var9Lifetime1 = this.field_h;
          var11Lifetime1.draw(var8Lifetime1, var9Lifetime1);
          if (var10Lifetime1 == 0) {
            stackIn_74_0 = ((16 & 1 << var5) != 0) ? 1 : 0;
          } else {
            stackIn_74_0 = 0;
          }
          var12 = stackIn_74_0;
          if (var12 != 0) {
            stackIn_77_0 = PlayerLevelStatistics.field_n;
          } else {
            stackIn_77_0 = LevelMenuRow.field_o[var5];
          }
          var13 = stackIn_77_0;
          var14 = 1 + FriendlyFirePenalty.field_l.lineCount(var13, 191);
          var9Lifetime1Lifetime1 = -(var14 * 20 / 2) + (15 + this.field_h) + 64;
          var9Lifetime1Lifetime1 = var9Lifetime1Lifetime1 + 20 * FriendlyFirePenalty.field_l.drawParagraph(var13, 50, -FriendlyFirePenalty.field_l.field_o + var9Lifetime1Lifetime1, 191, 1000, 8438015, -1, 2, 0, 20);
          stackIn_79_0 = FriendlyFirePenalty.field_l;
          if (var10Lifetime1 == 0) {
            stackIn_80_1 = CheckboxRenderer.field_l;
          } else {
            stackIn_80_1 = IsaacRandom.field_j;
          }
          stackIn_82_2 = 241;
          stackIn_82_3 = var9Lifetime1Lifetime1;
          if (var10Lifetime1 != 0) {
            stackIn_83_4 = 16760896;
          } else {
            stackIn_83_4 = 16728064;
          }
          ((BinaryBitmapFont) (Object) stackIn_79_0).drawRightAligned(stackIn_80_1, stackIn_82_2, stackIn_82_3, stackIn_83_4, -1);
          FriendlyFirePenalty.field_l.drawRightAligned(GzipDecompressor.field_d, 510, -5 + (64 + this.field_h), 8438015, -1);
          stackIn_85_0 = FriendlyFirePenalty.field_l;
          if (var12 == 0) {
            stackIn_86_1 = Integer.toString(IntrusiveDequeIterator.field_a[var5]);
          } else {
            stackIn_86_1 = "?";
          }
          ((BinaryBitmapFont) (Object) stackIn_85_0).drawString(stackIn_86_1, 510, -5 + (64 + this.field_h), 16760896, -1);
          FriendlyFirePenalty.field_l.drawRightAligned(AccountCreationAndBoardSupport.field_b, 510, this.field_h + 64 + 15, 8438015, -1);
          if (var12 == 0) {
            for (var15 = 0; var15 < FirstCrystalCountStep.field_l[var5]; var15++) {
              NameCheckAndPixelEffects.field_i.draw(5 * var15 + 510, this.field_h + 64);
            }
          } else {
            FriendlyFirePenalty.field_l.drawString("?", 510, 15 + this.field_h + 64, 16760896, -1);
          }
        }
        if ((var6 & 4096) != 0) {
          LevelMenuRow.field_q.drawCentred(CampaignProgressRequest.field_i, 320, this.field_j, 8438015, -1);
        }
        if (CampaignAndOfflineSupport.isOfflinePlayActive(param0 - 110)) {
          FriendlyFirePenalty.field_l.drawCentred(SingleSequencePlayerAnimation.field_f, 320, this.field_e, 16760896, -1);
        }
        for (var10Lifetime2 = 0; var10Lifetime2 < this.field_d.length; var10Lifetime2++) {
          if (null != this.field_d[var10Lifetime2]) {
            stackIn_106_0 = this.field_d[var10Lifetime2];
            stackIn_107_1 = (var10Lifetime2 == this.field_b.field_c);
            if (this.field_b.field_c == var10Lifetime2) {
              stackIn_110_2 = 16777215;
            } else {
              stackIn_110_2 = 12640511;
            }
            ((MenuControl) (Object) stackIn_106_0).drawMenuControl(stackIn_107_1, stackIn_110_2, 1);
          }
        }
        return;
    }

    public static void clearStaticReferences(int param0) {
        field_i = null;
        field_m = null;
        if (param0 != -100) {
          field_i = (String) null;
        }
    }

    final boolean handleMenuAction(int param0) {
        if (this.field_b.field_c == 0 &&
          this.field_b.isClickOrConfirmRequested(true) &&
          CampaignAndOfflineSupport.isOfflinePlayActive(-70)) {
          this.field_s = true;
          return true;
        }
        if (this.field_b.field_c == 1 &&
          this.field_b.isClickOrConfirmRequested(true) &&
          this.field_t != null) {
          this.field_p = true;
          return true;
        }
        if (param0 <= 99) {
          this.field_s = true;
        }
        if (this.field_b.field_c != 2) {
          return false;
        }
        if (!this.field_b.isClickOrConfirmRequested(true)) {
          return false;
        }
        if (this.field_n &&
          DelayedIncomingPacket.field_l == 0 &&
          MusicPatch.field_h < PlayerExplosionAnimation.field_o) {
          this.field_r = true;
        } else {
          this.field_u = true;
        }
        return true;
    }

    private final int countAvailableGuestMenuEntries(byte param0) {
        int var3 = 0;
        int var2;
        int var4;
        var4 = CrazyCrystals.field_B;
        var2 = 0;
        if (param0 > -32) {
          this.handleMenuAction(10);
        }
        for (var3 = 0; var3 < 17; var3++) {
          if (this.isGuestMenuEntryAvailable(var3, (byte) -92)) {
            var2++;
          }
        }
        return var2;
    }

    private final void layoutGuestMenu(boolean param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        this.field_v = 100;
        var2 = 115;
        this.field_q = var2;
        if (!this.field_n) {
          var2 += 40;
        }
        var2 += 65;
        this.field_h = var2;
        var2 += 145;
        if (CampaignAndOfflineSupport.isOfflinePlayActive(-77)) {
          this.field_e = var2;
          var2 += 25;
        }
        var3 = StyledWidgetRenderer.field_s;
        if (this.field_n) {
          var3 = InteractiveWidget.field_y;
        }
        if ((4096 & var3) != 0) {
          this.field_j = var2;
          var2 += 20;
        }
        this.field_l = -3 + var2;
        var2 += 10;
        var4 = var2;
        if (CampaignAndOfflineSupport.isOfflinePlayActive(-121)) {
          var2 += 35;
        }
        var5 = var2;
        if (this.field_t != null) {
          var2 += 35;
        }
        var6 = var2;
        var2 += 20;
        if (param0) {
          return;
        }
        var7 = (-var2 + 480) / 2;
        this.field_h = this.field_h + var7;
        var4 = var4 + var7;
        this.field_v = this.field_v + var7;
        this.field_j = this.field_j + var7;
        this.field_q = this.field_q + var7;
        this.field_e = this.field_e + var7;
        var6 = var6 + var7;
        this.field_l = this.field_l + var7;
        var5 = var5 + var7;
        if (!this.field_n) {
          var8 = (-110 + this.field_v) / 2;
          this.field_v = 110;
          this.field_e = this.field_e - var8;
          this.field_j = this.field_j - var8;
          this.field_h = this.field_h - var8;
          this.field_q = this.field_q - var8;
        }
        this.field_d = new MenuControl[3];
        if (CampaignAndOfflineSupport.isOfflinePlayActive(-29)) {
          this.field_d[0] = (MenuControl) ((Object) new TextMenuButton(200, var4, 240, AccountServiceResult.field_a, 2));
        }
        if (null != this.field_t) {
          this.field_d[1] = (MenuControl) ((Object) new TextMenuButton(200, var5, 240, ArchivedSpriteDecoder.field_b, 2));
        }
        this.field_d[2] = (MenuControl) ((Object) new TextMenuButton(200, var6, 240, SpiderSpritesAndMenuText.field_a, 2));
        return;
    }

    final void updateMenu(boolean param0) {
        int var6 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var7;
        var7 = CrazyCrystals.field_B;
        if (this.field_u) {
          if (ByteStorage.field_a > 0) {
            ByteStorage.field_a = ByteStorage.field_a - 1;
          }
          if (0 == ByteStorage.field_a) {
            MouseInputHandler.field_b = (FrontendMenu) ((Object) this.field_g);
            this.field_g.restoreMenuSelection(this.field_b.field_i, -13880);
          }
          this.field_g.updateMenu(param0);
          return;
        }
        if (!this.field_n) {
          this.field_g.advanceMenuIntro(-96);
          this.field_g.advanceMenuHeaderBounce((byte) 65);
          this.field_g.retractMenuItems((byte) 20, 10);
        }
        boolean decompiledFrameRemainder0 = true;
        if (!this.field_p &&
          !this.field_r) {
          if (this.field_s) {
            if (0 < ByteStorage.field_a) {
              ByteStorage.field_a = ByteStorage.field_a - 1;
            }
            this.field_g.increaseBackgroundFade(2, 40, 180);
            if (this.field_g.field_f < 40) {
              return;
            }
            if (!this.field_k) {
              AccountDialogActions.openOfflineLoginAtStage(0);
              this.field_b.resetPointerSelection(-1, true, -1);
              this.field_k = true;
              return;
            }
            this.field_k = false;
            this.field_s = false;
            if (!CampaignAndOfflineSupport.isOfflinePlayActive(-46)) {
              this.layoutGuestMenu(false);
              if (this.field_t != null) {
                this.field_t.buildHighScoreCategoryMenu(136);
              }
            }
          }
          if (ByteStorage.field_a < 20) {
            ByteStorage.field_a = ByteStorage.field_a + 1;
          }
          this.field_g.decreaseBackgroundFade(-1);
          if (param0) {
            return;
          }
          do {
            if (!QueuedKeyboardEvents.pollKeyboardEvent(-26)) {
              this.updateHoveredMenuControl((byte) 95);
              if (0 != WallTile.field_v) {
                var2 = StyledWidgetRenderer.field_s;
                var3 = this.countAvailableGuestMenuEntries((byte) -117);
                var4 = 304 - var3 / 2 * 20 + 20;
                if (this.field_n) {
                  var2 = InteractiveWidget.field_y;
                  var4 = 324 - 20 * SpriteAndCanvasSupport.countSetBits(var2, (byte) -43);
                }
                var5 = this.field_q;
                for (var6 = 0; var6 < 17; var6++) {
                  if (this.isGuestMenuEntryAvailable(var6, (byte) -92) && (!this.field_n ||
                    (1 << var6 & var2) != 0)) {
                    if (LoadingScreenState.field_a >= var4 &&
                      LoadingScreenState.field_a < var4 + 32 &&
                      var5 <= ProfileDataRequest.field_h &&
                      ProfileDataRequest.field_h < 32 + var5) {
                      if (var6 != this.field_o) {
                        this.field_o = var6;
                      } else {
                        this.field_o = -1;
                      }
                    }
                    var4 += 40;
                    if (!this.field_n &&
                      var6 == -1 + var3 / 2) {
                      var5 += 40;
                      var4 = var4 - 40 * var3 / 2;
                    }
                  }
                }
                return;
              }
              return;
            }
            if (WallTile.field_q == 98) {
              while (true) {
                if (0 >= this.field_b.field_c) {
                  this.field_b.field_c = 3;
                }
                this.field_b.field_c = this.field_b.field_c - 1;
                if (null == this.field_d[this.field_b.field_c]) {
                  continue;
                }
                break;
              }
              this.field_b.field_i = false;
            }
            if (WallTile.field_q == 99) {
              while (true) {
                this.field_b.field_c = this.field_b.field_c + 1;
                if (3 <= this.field_b.field_c) {
                  this.field_b.field_c = 0;
                }
                if (this.field_d[this.field_b.field_c] == null) {
                  continue;
                }
                break;
              }
              this.field_b.field_i = false;
            }
            this.field_b.captureCurrentKey((byte) -124);
            if (this.handleMenuAction(112)) {
              return;
            }
          } while (WallTile.field_q != 13 &&
            !this.field_b.isClickOrConfirmRequested(true));
          this.field_b.field_i = false;
          if (null != this.field_t) {
            this.field_p = true;
            decompiledFrameRemainder0 = false;
          }
          else {
            if (this.field_n &&
              DelayedIncomingPacket.field_l == 0 &&
              MusicPatch.field_h < PlayerExplosionAnimation.field_o) {
              this.field_r = true;
              return;
            }
            this.field_u = true;
            return;
          }
        }
        if (decompiledFrameRemainder0) {
          if (ByteStorage.field_a > 0) {
            ByteStorage.field_a = ByteStorage.field_a - 1;
          }
          if (ByteStorage.field_a == 0) {
            if (!this.field_r) {
              MouseInputHandler.field_b = (FrontendMenu) ((Object) this.field_t);
              this.field_t.restoreMenuSelection(this.field_b.field_i, -13880);
              decompiledFrameRemainder0 = false;
            }
            else {
              MouseInputHandler.field_b = (FrontendMenu) ((Object) new MembershipBenefitsMenu(this.field_g, this.field_b.field_i));
            }
          }
          if (decompiledFrameRemainder0) {
            return;
          }
        }

    }

    GuestAccountMenu(HighscoreCategoryMenu param0, MainMenu param1, boolean param2) {
        super(3);
        this.field_o = -1;
        try {
          if (!(MouseInputHandler.field_b instanceof GuestAccountMenu)) {
            ByteStorage.field_a = 0;
          }
          this.field_g = param1;
          this.field_n = param2 ? true : false;
          this.field_t = param0;
          this.field_b.field_c = -1;
          this.layoutGuestMenu(false);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "vn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void openSupportPage(java.applet.Applet param0, byte param1) {
        try {
          java.net.URL var2 = null;
          int var3 = 0;
          RuntimeException stackIn_6_0 = null;
          StringBuilder stackIn_6_1 = null;
          String stackIn_7_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "tosupport.ws");
              var3 = 103 % ((-66 - param1) / 56);
              param0.getAppletContext().showDocument(BouncyBall.buildAppletNavigationUrl(param0, var2, (byte) 67), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_6_0 = var2_ref2;
            stackIn_6_1 = new StringBuilder().append("vn.E(");
            if (param0 == null) {
              stackIn_7_2 = "null";
            } else {
              stackIn_7_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final boolean isGuestMenuEntryAvailable(int param0, byte param1) {
        int discarded$0 = 0;
        if (param1 != -92) {
          discarded$0 = this.countAvailableGuestMenuEntries((byte) 0);
        }
        if ((StyledWidgetRenderer.field_s & 1 << param0) != 0) {
          return true;
        }
        if (StartupUiState.field_e[param0] == -1) {
          return true;
        }
        if (!AsyncUrlDownload.isClientFeatureEnabled(100, StartupUiState.field_e[param0])) {
          return false;
        }
        return true;
    }

    static {
        field_i = "Creating your account";
        field_m = "From Level";
    }
}
