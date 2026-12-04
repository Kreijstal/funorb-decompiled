/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LevelSelectionMenu extends FrontendMenu {
    private double field_h;
    private boolean field_f;
    private MainMenu field_n;
    private int field_o;
    private int field_m;
    private boolean field_l;
    private boolean field_q;
    private int field_s;
    private int field_g;
    private int field_e;
    private boolean field_k;
    private int field_i;
    private int field_r;
    private PuzzleTile[][] field_p;
    private int field_j;

    private final void moveSelectionBeforeHiddenRange(int param0) {
        int discarded$0 = 0;
        int var2;
        if (this.field_r != 1) {
          return;
        }
        var2 = this.field_s + 1;
        if (DelayedIncomingPacket.field_l == 0) {
          if (this.field_e >= var2 &&
            this.field_g > this.field_e) {
            this.field_e = var2 - 1;
          }
          if (this.field_g + 1 > var2) {
            var2 = 1 + this.field_g;
          }
        }
        if (this.field_e >= var2 &&
          this.field_e < 20) {
          this.field_e = var2 - 1;
        }
        if (var2 < 22) {
          var2 = 22;
        }
        if (this.field_e >= var2 &&
          this.field_e < 40) {
          this.field_e = var2 - 1;
        }
        if (param0 > -19) {
          discarded$0 = this.getMaximumLevelScroll((byte) -122);
        }
        if (var2 < 42) {
          var2 = 42;
        }
        if (var2 <= this.field_e &&
          60 > this.field_e) {
          this.field_e = -1 + var2;
        }
        return;
    }

    private final int getLevelRowY(int param0, int param1) {
        int var5 = 0;
        int var3 = param0;
        int var4 = this.field_m;
        var3 = var3 + this.getLevelRowIndexAdjustment(param0, 20);
        var4 = var4 + this.getLevelRowIndexAdjustment(this.field_m, 20);
        int var6 = 74 % ((42 - param1) / 54);
        if (var4 > 13) {
          var5 = -(20 * this.field_j) + 230;
        } else {
          var5 = 230 - 10 * var4;
        }
        return var5 + var3 * 20;
    }

    private final int getMaximumLevelScroll(byte param0) {
        int var3 = -16 / ((-24 - param0) / 37);
        int var2 = -7 + this.field_m;
        var2 = var2 + this.getLevelRowIndexAdjustment(this.field_m, 20);
        return var2;
    }

    private final boolean canStartLevel(int param0, int param1) {
        if (param0 < this.field_s) {
          return true;
        }
        if (param1 <= 1) {
          return false;
        }
        if (this.field_r == 1) {
          if (param0 == 20) {
            return true;
          }
          if (40 == param0) {
            return true;
          }
        }
        return false;
    }

    LevelSelectionMenu(MainMenu param0, int param1, int param2, int param3) {
        super(param3 + 5);
        this.field_o = -1;
        try {
          if (!(MouseInputHandler.field_b instanceof LevelSelectionMenu)) {
            StripedProgressWidget.field_x = 0;
          }
          this.field_m = param3;
          this.field_n = param0;
          this.field_r = param1;
          this.rebuildLevelList(false);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "da.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final int getCollapsedLevelRangeEnd(int param0, int param1) {
        int discarded$0 = 0;
        if (this.field_r != 1) {
          return param1;
        }
        int var3 = param1;
        int var4 = 1 + this.field_s;
        if (0 == DelayedIncomingPacket.field_l) {
          if (var4 - 1 == param1) {
            var3 = -1 + this.field_g;
          }
          if (var4 < 1 + this.field_g) {
            var4 = 1 + this.field_g;
          }
        }
        if (param1 == var4 - 1) {
          var3 = 19;
        }
        if (var4 < 22) {
          var4 = 22;
        }
        if (var4 - 1 == param1) {
          var3 = 39;
        }
        if (var4 < 42) {
          var4 = 42;
        }
        if (param1 == -1 + var4) {
          var3 = 59;
        }
        if (param1 > var3) {
          var3 = param1;
        }
        if (param0 < 101) {
          discarded$0 = this.getLevelRowIndexAdjustment(24, 119);
        }
        return var3;
    }

    private final String formatLevelRowNumber(String param0, int param1, int param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        String stackIn_5_0 = null;
        String stackIn_8_0 = null;
        String stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 20) {
            this.field_n = (MainMenu) null;
          }
          if (this.field_r != 1) {
            stackIn_5_0 = (String) (param0);
            return stackIn_5_0;
          }
          var4_int = this.getCollapsedLevelRangeEnd(118, param1);
          if (param1 == var4_int) {
            stackIn_10_0 = (String) (param0);
            return stackIn_10_0;
          }
          stackIn_8_0 = param1 + 1 + "-" + (1 + var4_int) + ". ";
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("da.W(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean rankingEntryPrecedes(int param0, byte param1, boolean param2, int param3) {
        int var4;
        int var5;
        int var6;
        if (!param2) {
          if (PlayerSparkBurstAnimation.field_g[param3] > PlayerSparkBurstAnimation.field_g[param0]) {
            return true;
          }
          if (PlayerSparkBurstAnimation.field_g[param3] < PlayerSparkBurstAnimation.field_g[param0]) {
            return false;
          }
          if (TextMenuButton.field_l[param0] < TextMenuButton.field_l[param3]) {
            return true;
          }
          if (TextMenuButton.field_l[param3] < TextMenuButton.field_l[param0]) {
            return false;
          }
        } else {
          if (TextMenuButton.field_l[param3] > TextMenuButton.field_l[param0]) {
            return true;
          }
          if (TextMenuButton.field_l[param3] < TextMenuButton.field_l[param0]) {
            return false;
          }
          if (PlayerSparkBurstAnimation.field_g[param0] < PlayerSparkBurstAnimation.field_g[param3]) {
            return true;
          }
          if (PlayerSparkBurstAnimation.field_g[param3] < PlayerSparkBurstAnimation.field_g[param0]) {
            return false;
          }
        }
        var4 = MusicPatch.field_l[param0] + BufferedSocket.field_i[param0] + StickyBall.field_u[param0];
        var5 = StickyBall.field_u[param3] + BufferedSocket.field_i[param3] + MusicPatch.field_l[param3];
        if (var4 < var5) {
          return true;
        }
        var6 = 84 / ((-14 - param1) / 55);
        if (var4 > var5) {
          return false;
        }
        return !(param3 <= param0);
    }

    final void drawMenu(int param0) {
        MainMenu stackIn_6_0 = null;
        int stackIn_7_1 = 0;
        int var2;
        PuzzleTile[][] var3;
        String var3_ref;
        double var4;
        String var4_ref_String;
        int var5;
        String var6;
        String var7;
        int var8;
        int var9;
        int var10;
        PuzzleTile[][] var11;
        var10 = CrazyCrystals.field_B;
        if (this.field_f &&
          StripedProgressWidget.field_x < 20) {
          this.field_n.drawMenuBackground(122);
          this.drawLevelListBackdrop(-47);
        } else {
          if (this.field_n.field_f > 0) {
            this.field_n.drawMenuBackground(48);
            this.drawLevelListBackdrop(param0 ^ 121);
          } else {
            this.field_n.drawMenuBackground(18);
            this.drawLevelListBackdrop(param0 + 112);
            stackIn_6_0 = this.field_n;
            if (this.field_k) {
              stackIn_7_1 = -1;
            } else {
              stackIn_7_1 = this.field_r;
            }
            ((MainMenu) (Object) stackIn_6_0).drawMenuItems(stackIn_7_1, false);
          }
        }
        var2 = StripedProgressWidget.field_x * (336 * StripedProgressWidget.field_x) / 400 - 16;
        IndexedSpriteState.drawTranslucentMenuBackdrop(23, PasswordValidator.field_o, 122, 336, (byte) -71, 16 + var2);
        if (var2 < 0) {
          var2 = 0;
        }
        SoftwareRasterizer.setClip(31, 130, 31 + var2, 450);
        if (param0 != 8) {
          return;
        }
        this.updateLevelPreview(true);
        if (this.field_e >= 0 &&
          this.canStartLevel(this.field_e, 59)) {
          var11 = this.field_p;
          var3 = var11;
          var4 = this.field_h;
          DraggableWidgetContainer.drawBoardTiles(false, var3, 320, 320, var4 * (double)var11.length, 31, var4, 130, (byte) -32, (double)var11[0].length * var4);
          if (this.field_e > this.field_i) {
            var6 = AgeValidator.substituteIndexedPlaceholders(new String[]{((LevelMenuRow) (this.field_d[this.field_e])).field_p}, ValidationStatusWidget.field_J, 3);
            var7 = Bomb.field_E;
            var8 = 20 * FriendlyFirePenalty.field_l.lineCount(var6, 304);
            var9 = FriendlyFirePenalty.field_l.lineCount(var7, 304) * 20;
            SoftwareRasterizer.fillRectangleAlpha(31, 130, 320, var8, 0, 192);
            SoftwareRasterizer.drawHorizontalLineAlpha(31, var8 + 130, 320, 0, 160);
            SoftwareRasterizer.drawHorizontalLineAlpha(31, 130 + (var8 + 1), 320, 0, 128);
            SoftwareRasterizer.drawHorizontalLineAlpha(31, 130 + var8 + 2, 320, 0, 96);
            SoftwareRasterizer.drawHorizontalLineAlpha(31, 3 + var8 + 130, 320, 0, 64);
            SoftwareRasterizer.drawHorizontalLineAlpha(31, var8 + 134, 320, 0, 32);
            SoftwareRasterizer.drawHorizontalLineAlpha(31, -5 - var9 + 450, 320, 0, 32);
            SoftwareRasterizer.drawHorizontalLineAlpha(31, -var9 + 446, 320, 0, 64);
            SoftwareRasterizer.drawHorizontalLineAlpha(31, 450 + (-var9 - 3), 320, 0, 96);
            SoftwareRasterizer.drawHorizontalLineAlpha(31, 448 - var9, 320, 0, 128);
            SoftwareRasterizer.drawHorizontalLineAlpha(31, -1 + (450 - var9), 320, 0, 160);
            SoftwareRasterizer.fillRectangleAlpha(31, -var9 + 450, 320, var9, 0, 192);
            FriendlyFirePenalty.field_l.drawParagraph(var6, 39, 132, 304, 316, 16777215, -1, 1, 0, 20);
            FriendlyFirePenalty.field_l.drawParagraph(var7, 39, 132, 304, 316, 16777215, -1, 1, 2, 20);
          }
        } else {
          SoftwareRasterizer.fillRectangleAlpha(31, 130, 320, 320, 0, 192);
          if (this.field_e >= 0) {
            if (this.field_e >= this.field_g) {
              if (this.getCollapsedLevelRangeEnd(param0 + 112, this.field_e) == this.field_e) {
                var3_ref = LevelMenuRow.field_u;
              } else {
                var3_ref = MirrorTile.field_t;
              }
              var5 = 16760896;
              var4_ref_String = ArchiveProgressDisplay.field_c;
            } else {
              var5 = 8438015;
              if (this.getCollapsedLevelRangeEnd(118, this.field_e) != this.field_e) {
                var3_ref = LoginMethodToken.field_a;
              } else {
                var3_ref = FriendlyFirePenalty.field_k;
              }
              var4_ref_String = AccountErrorAndReportState.field_d + "<br>" + AppletNavigation.field_a + "<br>" + TextLineMetrics.field_a;
              var3_ref = var4_ref_String;
              var3_ref = var4_ref_String;
            }
            if (CampaignAndOfflineSupport.isOfflinePlayActive(-106)) {
              var3_ref = var3_ref + "<br><br>" + var4_ref_String;
            }
            FriendlyFirePenalty.field_l.drawParagraph(var3_ref, 39, 130, 304, 320, var5, -1, 1, 1, 20);
          }
        }
        SoftwareRasterizer.resetClip();
        if (StripedProgressWidget.field_x == 20) {
          FriendlyFirePenalty.field_l.drawRightAligned(WeightedLruCache.field_b, 611, 54, 16777215, -1);
          SoftwareRasterizer.fillRectangle(383, 60, 228, 2, 12640511);
          this.drawLevelListItems(this.field_m, 22370, this.field_d.length);
        }
    }

    private final void updateLevelPreview(boolean param0) {
        int var10;
        CampaignLevel var3;
        PuzzleTile[][] var4;
        int var5;
        double var6;
        int var8;
        int var9;
        Vector var11;
        var10 = CrazyCrystals.field_B;
        if (this.field_o != this.field_e) {
          if (0 <= this.field_e &&
            this.canStartLevel(this.field_e, 56)) {
            var11 = ModalDialogHost.field_z[this.field_r];
            var3 = (CampaignLevel) (var11.elementAt(this.field_e));
            var4 = var3.field_b;
            var5 = var4[0].length;
            if (var4.length > var5) {
              var5 = var4.length;
            }
            var6 = 160.0 / (double)var5;
            this.field_h = var6;
            var8 = 0;
            var9 = 0;
            if (var4.length < var4[0].length) {
              var9 = (var4[0].length - (var4.length - 1)) / 2;
            } else {
              if (var4.length > var4[0].length) {
                var8 = (-var4[0].length + var4.length + 1) / 2;
              }
            }
            this.field_p = CipherPacketBuffer.copyPuzzleTilesWithBorder(var9, true, var8, 82, var4);
          } else {
            this.field_p = (PuzzleTile[][]) null;
          }
          this.field_o = this.field_e;
        }
        if (!param0) {
          this.field_q = false;
        }
    }

    private final void drawLevelListBackdrop(int param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var2Lifetime1;
        var6 = CrazyCrystals.field_B;
        for (var2 = 0; 480 > var2; var2++) {
          var3 = var2 - 350;
          var4 = -var2 + 130;
          if (var4 > var3) {
            var3 = var4;
          }
          var5 = 256 - 256 * var3 / 50;
          if (0 <= var5) {
            if (var5 > 256) {
              var5 = 256;
            }
            SoftwareRasterizer.drawHorizontalLineAlpha(371, var2, 260, 0, var5 * StripedProgressWidget.field_x / 40);
          }
        }
        if (StripedProgressWidget.field_x == 20) {
          this.drawLevelListItems(0, 22370, this.field_m);
        }
        var2Lifetime1 = -56 / ((32 - param0) / 59);
    }

    final boolean handleMenuAction(int param0) {
        if (param0 <= 99) {
          this.field_f = false;
        }
        if (this.field_b.field_c >= 0 &&
          this.field_m > this.field_b.field_c &&
          this.field_b.isClickOrConfirmRequested(true)) {
          this.field_e = this.field_b.field_c;
          this.scrollToSelectedLevel(24902);
          return true;
        }
        if (this.field_b.field_c == this.field_m &&
          this.field_b.isClickOrConfirmRequested(true) &&
          this.field_e >= 0 &&
          this.canStartLevel(this.field_e, 117)) {
          this.field_f = true;
          return true;
        }
        if (this.field_m + 1 == this.field_b.field_c &&
          this.field_b.isClickOrConfirmRequested(true) &&
          CampaignAndOfflineSupport.isOfflinePlayActive(-123)) {
          this.field_l = true;
          return true;
        }
        if (2 + this.field_m == this.field_b.field_c &&
          this.field_b.isClickOrConfirmRequested(true)) {
          this.field_k = true;
          return true;
        }
        if (this.field_b.field_c == 3 + this.field_m &&
          this.field_b.isActivationRequested(96) &&
          this.field_j > 6) {
          this.field_j = this.field_j - 1;
        }
        if (this.field_b.field_c == 4 + this.field_m &&
          this.field_b.isActivationRequested(96) &&
          this.field_j < this.getMaximumLevelScroll((byte) 98)) {
          this.field_j = this.field_j + 1;
          return false;
        }
        return false;
    }

    private final int getLevelRowIndexAdjustment(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        var6 = CrazyCrystals.field_B;
        if (this.field_r != 1) {
          return 0;
        }
        var3 = 1;
        if (param0 >= 20) {
          var3 += 2;
        }
        if (param0 >= 40) {
          var3 += 2;
        }
        if (this.field_i >= 60 &&
          param0 >= 60) {
          var3 += 2;
        }
        var4 = this.field_s + 1;
        if (DelayedIncomingPacket.field_l == 0) {
          var5 = this.field_g - var4;
          if (var5 >= 0) {
            if (this.field_g > param0) {
              if (param0 >= var4) {
                return -1000;
              }
            } else {
              var3 = var3 - var5;
            }
          }
          if (var4 < 1 + this.field_g) {
            var4 = 1 + this.field_g;
          }
        }
        var5Lifetime1 = -var4 + param1;
        if (var5Lifetime1 >= 0) {
          if (20 <= param0) {
            var3 = var3 - var5Lifetime1;
          } else {
            if (param0 >= var4) {
              return -1000;
            }
          }
        }
        if (var4 < 22) {
          var4 = 22;
        }
        var5Lifetime2 = 40 - var4;
        if (var5Lifetime2 >= 0) {
          if (param0 < 40) {
            if (var4 <= param0) {
              return -1000;
            }
          } else {
            var3 = var3 - var5Lifetime2;
          }
        }
        if (var4 < 42) {
          var4 = 42;
        }
        var5Lifetime3 = 60 - var4;
        if (var5Lifetime3 >= 0) {
          if (param0 < 60) {
            if (param0 >= var4) {
              return -1000;
            }
          } else {
            var3 = var3 - var5Lifetime3;
          }
        }
        var5Lifetime4 = -60 + this.field_m;
        if (this.field_i < 60) {
          if (this.field_m <= param0) {
            var3 = var3 - var5Lifetime4;
          } else {
            if (60 <= param0) {
              return -1000;
            }
          }
        }
        return var3;
    }

    private final void scrollToSelectedLevel(int param0) {
        boolean discarded$0 = false;
        if (this.isLevelRowHidden(this.field_e, -1)) {
          return;
        }
        if (param0 != 24902) {
          discarded$0 = this.canStartLevel(72, 53);
        }
        this.field_j = this.field_e;
        this.field_j = this.field_j + this.getLevelRowIndexAdjustment(this.field_e, param0 - 24882);
        this.clampLevelScroll(17832);
    }

    final static int updateMembershipSlides(boolean param0, boolean param1) {
        int stackIn_59_0 = 0;
        int stackIn_62_0 = 0;
        int stackIn_69_0 = 0;
        int stackIn_73_0 = 0;
        int stackIn_77_0 = 0;
        int stackIn_79_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = CrazyCrystals.field_B;
        try {
          CheckboxIconRenderer.field_b = CheckboxIconRenderer.field_b + 65536;
          while (65536 <= TileOverlay.multiplyFixed16(CheckboxIconRenderer.field_b, 160, ByteArrayPoolSupport.field_a)) {
            CheckboxIconRenderer.field_b = CheckboxIconRenderer.field_b - ByteArrayPoolSupport.field_a;
            LevelLostEntrancePhase.field_g = LevelLostEntrancePhase.field_g + 1;
          }
          var2_int = -1;
          if (!param1) {
            LevelSelectionMenu.updateMembershipSlides(false, true);
          }
          if (PlayerFallIntoHoleAnimation.field_f != null) {
            var2_int = PlayerFallIntoHoleAnimation.field_f.length;
          } else {
            if (NetworkArchiveRequest.field_v != null) {
              var2_int = NetworkArchiveRequest.field_v.length;
            }
          }
          if (var2_int != -1) {
            boolean decompiledFrameRemainder0 = true;
            if (ByteArrayPoolSupport.field_c > LoginMethodToken.field_f) {
              LoginMethodToken.field_f = LoginMethodToken.field_f + 1;
              if (LoginMethodToken.field_f > ByteArrayPoolSupport.field_b && (null == PlayerFallIntoHoleAnimation.field_f ||
                null == PlayerFallIntoHoleAnimation.field_f[FrontendMenu.field_a])) {
                LoginMethodToken.field_f = LoginMethodToken.field_f - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (ByteArrayPoolSupport.field_c <= LoginMethodToken.field_f &&
                  null == PlayerFallIntoHoleAnimation.field_f[(1 + FrontendMenu.field_a) % var2_int]) {
                  LoginMethodToken.field_f = LoginMethodToken.field_f - 1;
                }
              }
            }
            if (LoginMethodToken.field_f >= ByteArrayPoolSupport.field_c) {
              SpiderTallyStep.field_f = FrontendMenu.field_a;
              if (!TintedFrameButtonRenderer.field_t) {
                FrontendMenu.field_a = FrontendMenu.field_a - 1;
                if (0 > FrontendMenu.field_a) {
                  FrontendMenu.field_a = FrontendMenu.field_a + var2_int;
                }
              } else {
                FrontendMenu.field_a = FrontendMenu.field_a + 1;
                if (FrontendMenu.field_a >= var2_int) {
                  FrontendMenu.field_a = FrontendMenu.field_a - var2_int;
                }
              }
              LoginMethodToken.field_f = LoginMethodToken.field_f - ByteArrayPoolSupport.field_c;
            }
            if (LoginMethodToken.field_f > ByteArrayPoolSupport.field_b) {
              TintedFrameButtonRenderer.field_t = true;
            }
          }
          if (DisplayNameSelectionPanel.field_H != null) {
            var3 = 357 - DisplayNameSelectionPanel.field_H.field_o / 2;
            var4 = 0;
            if (WallTile.field_v != 0 &&
              var3 < ProfileDataRequest.field_h &&
              var3 + DisplayNameSelectionPanel.field_H.field_u > ProfileDataRequest.field_h) {
              if (LoadingScreenState.field_a > 269 - DisplayNameSelectionPanel.field_H.field_l &&
                269 > LoadingScreenState.field_a) {
                var4 = 1;
                TintedFrameButtonRenderer.field_t = false;
                LoginMethodToken.field_f = ByteArrayPoolSupport.field_c;
              }
              if (LoadingScreenState.field_a > 586 &&
                DisplayNameSelectionPanel.field_H.field_l + 586 > LoadingScreenState.field_a) {
                var4 = 1;
                TintedFrameButtonRenderer.field_t = true;
                LoginMethodToken.field_f = ByteArrayPoolSupport.field_c;
              }
            }
            if (var4 == 0 &&
              ByteArrayPoolSupport.field_b < LoginMethodToken.field_f &&
              var3 < IsaacRandom.field_h &&
              IsaacRandom.field_h < DisplayNameSelectionPanel.field_H.field_u + var3) {
              if (-DisplayNameSelectionPanel.field_H.field_l + 269 < ScoreModifierCountStep.field_i &&
                ScoreModifierCountStep.field_i < 269) {
                LoginMethodToken.field_f = ByteArrayPoolSupport.field_b;
              }
              if (ScoreModifierCountStep.field_i > 586 &&
                ScoreModifierCountStep.field_i < 586 + DisplayNameSelectionPanel.field_H.field_l) {
                LoginMethodToken.field_f = ByteArrayPoolSupport.field_b;
              }
            }
          }
          if (param0) {
            AwtRasterBuffer.field_f.updatePointerSelection(0, DequeWidgetContainer.hitTestMembershipButton(0, ProfileDataRequest.field_h, LoadingScreenState.field_a), DequeWidgetContainer.hitTestMembershipButton(0, IsaacRandom.field_h, ScoreModifierCountStep.field_i));
            if (AwtRasterBuffer.field_f.isClickOrConfirmRequested(true)) {
              if (0 == AwtRasterBuffer.field_f.field_c) {
                stackIn_59_0 = 3;
                return stackIn_59_0;
              }
              if (AwtRasterBuffer.field_f.field_c == 1) {
                stackIn_62_0 = 2;
                return stackIn_62_0;
              }
            }
            while (QueuedKeyboardEvents.pollKeyboardEvent(-83)) {
              AwtRasterBuffer.field_f.handleArrowNavigation(0, (byte) 104);
              if (AwtRasterBuffer.field_f.isClickOrConfirmRequested(true)) {
                if (AwtRasterBuffer.field_f.field_c == 0) {
                  stackIn_69_0 = 3;
                  return stackIn_69_0;
                }
                if (AwtRasterBuffer.field_f.field_c == 1) {
                  stackIn_73_0 = 1;
                  return stackIn_73_0;
                }
              }
              if (WallTile.field_q != 13) {
                continue;
              }
              stackIn_77_0 = 1;
              return stackIn_77_0;
            }
          }
          stackIn_79_0 = 0;
          return stackIn_79_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "da.AA(" + param0 + ',' + param1 + ')');
        }
    }

    final void updateMenu(boolean param0) {
        int discarded$0 = 0;
        MenuControl dupTemp$1 = null;
        MenuControl dupTemp$2 = null;
        int stackIn_41_1 = 0;
        int stackIn_59_1 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var4Lifetime1;
        var6 = CrazyCrystals.field_B;
        if (this.field_k) {
          if (StripedProgressWidget.field_x > 0) {
            StripedProgressWidget.field_x = StripedProgressWidget.field_x - 1;
          }
          if (StripedProgressWidget.field_x == 0) {
            MouseInputHandler.field_b = (FrontendMenu) ((Object) this.field_n);
            this.field_n.restoreMenuSelection(this.field_b.field_i, -13880);
          }
          this.field_n.updateMenu(param0);
          return;
        }
        this.field_n.advanceMenuIntro(-116);
        this.field_n.advanceMenuHeaderBounce((byte) 111);
        this.field_n.retractMenuItems((byte) 20, this.field_r);
        if (this.field_f) {
          if (StripedProgressWidget.field_x > 0) {
            StripedProgressWidget.field_x = StripedProgressWidget.field_x - 1;
          }
          if (0 == StripedProgressWidget.field_x) {
            FirstCrystalTallyStep.startSelectedLevel((byte) 26, this.field_r, this.field_e);
          }
          return;
        }
        if (this.field_l) {
          if (0 < StripedProgressWidget.field_x) {
            StripedProgressWidget.field_x = StripedProgressWidget.field_x - 1;
          }
          this.field_n.increaseBackgroundFade(2, 40, 180);
          if (40 > this.field_n.field_f) {
            return;
          }
          if (!this.field_q) {
            AccountDialogActions.openOfflineLoginAtStage(0);
            this.field_b.resetPointerSelection(-1, true, -1);
            this.field_q = true;
            return;
          }
          this.field_q = false;
          this.field_l = false;
          if (!CampaignAndOfflineSupport.isOfflinePlayActive(-71)) {
            this.rebuildLevelList(false);
          }
        }
        if (StripedProgressWidget.field_x < 20) {
          StripedProgressWidget.field_x = StripedProgressWidget.field_x + 1;
        }
        this.field_n.decreaseBackgroundFade(-1);
        if (!this.field_b.isPointerHeld(-1)) {
          this.field_j = this.field_j + 3 * CheckboxWidget.field_H;
          this.clampLevelScroll(17832);
          while (QueuedKeyboardEvents.pollKeyboardEvent(-35)) {
            if (WallTile.field_q == 80) {
              if (this.field_m > this.field_b.field_c &&
                this.field_e >= 0) {
                if (0 <= this.field_e &&
                  this.canStartLevel(this.field_e, 32)) {
                  this.field_b.field_c = this.field_m;
                } else if (CampaignAndOfflineSupport.isOfflinePlayActive(-69)) {
                  this.field_b.field_c = 1 + this.field_m;
                } else {
                  this.field_b.field_c = 2 + this.field_m;
                }
              } else {
                if (this.field_e < 0) {
                  if (this.field_s <= this.field_i) {
                    stackIn_41_1 = 0;
                  } else {
                    stackIn_41_1 = this.field_i;
                  }
                  this.field_e = stackIn_41_1;
                }
                this.scrollToSelectedLevel(24902);
                this.field_b.field_c = this.field_e;
              }
              this.field_b.field_i = false;
            }
            if (WallTile.field_q == 96) {
              while (true) {
                if (this.field_b.field_c != this.field_m + 2) {
                  if (this.field_b.field_c == this.field_m + 1) {
                    this.field_b.field_c = this.field_m;
                  } else {
                    if (this.field_e < 0) {
                      if (this.field_s > this.field_i) {
                        stackIn_59_1 = this.field_i;
                      } else {
                        stackIn_59_1 = 0;
                      }
                      this.field_e = stackIn_59_1;
                    }
                    this.scrollToSelectedLevel(24902);
                    this.field_b.field_c = this.field_e;
                  }
                } else {
                  this.field_b.field_c = this.field_m + 1;
                }
                if (this.field_m == this.field_b.field_c) {
                  if (this.field_e < 0) {
                    continue;
                  }
                  if (!this.canStartLevel(this.field_e, 65)) {
                    continue;
                  }
                }
                if (this.field_m + 1 == this.field_b.field_c &&
                  !CampaignAndOfflineSupport.isOfflinePlayActive(-123)) {
                  continue;
                }
                break;
              }
              this.field_b.field_i = false;
            }
            if (WallTile.field_q == 97) {
              while (true) {
                if (this.field_b.field_c != this.field_m) {
                  if (this.field_m + 1 != this.field_b.field_c) {
                    if (this.field_m + 2 != this.field_b.field_c) {
                      this.field_b.field_c = this.field_m;
                    }
                  } else {
                    this.field_b.field_c = 2 + this.field_m;
                  }
                } else {
                  this.field_b.field_c = this.field_m + 1;
                }
                if (this.field_m == this.field_b.field_c) {
                  if (0 > this.field_e) {
                    continue;
                  }
                  if (!this.canStartLevel(this.field_e, 8)) {
                    continue;
                  }
                }
                if (this.field_m + 1 == this.field_b.field_c &&
                  !CampaignAndOfflineSupport.isOfflinePlayActive(-115)) {
                  continue;
                }
                break;
              }
              this.field_b.field_i = false;
            }
            if (WallTile.field_q == 98) {
              while (true) {
                if (2 + this.field_m != this.field_b.field_c) {
                  if (this.field_b.field_c != this.field_m + 1) {
                    if (this.field_b.field_c == this.field_m) {
                      if (this.field_e < 0) {
                        this.field_e = -1 + this.field_m;
                      }
                      this.scrollToSelectedLevel(24902);
                      this.field_b.field_c = this.field_e;
                    } else {
                      if (0 < this.field_e) {
                        this.field_e = this.field_e - 1;
                        this.scrollToSelectedLevel(24902);
                        this.field_b.field_c = this.field_e;
                      } else {
                        this.field_b.field_c = 2 + this.field_m;
                        this.field_e = -1;
                      }
                    }
                  } else {
                    this.field_b.field_c = this.field_m;
                  }
                } else {
                  this.field_b.field_c = 1 + this.field_m;
                }
                if (this.field_m == this.field_b.field_c) {
                  if (this.field_e < 0) {
                    continue;
                  }
                  if (!this.canStartLevel(this.field_e, 20)) {
                    continue;
                  }
                }
                if (this.field_b.field_c == this.field_m + 1 &&
                  !CampaignAndOfflineSupport.isOfflinePlayActive(-93)) {
                  continue;
                }
                if (this.isLevelRowHidden(this.field_b.field_c, -1)) {
                  continue;
                }
                break;
              }
              this.field_b.field_i = false;
            }
            if (99 == WallTile.field_q) {
              while (true) {
                if (this.field_b.field_c == this.field_m) {
                  this.field_b.field_c = this.field_m + 1;
                } else {
                  if (this.field_b.field_c != this.field_m + 1) {
                    if (this.field_b.field_c != 2 + this.field_m ||
                      this.field_e < 0) {
                      if (this.field_e < this.field_m - 1) {
                        this.field_e = this.field_e + 1;
                        this.scrollToSelectedLevel(24902);
                        this.field_b.field_c = this.field_e;
                      } else {
                        this.field_b.field_c = this.field_m;
                        this.field_e = -1;
                      }
                    }
                  } else {
                    this.field_b.field_c = this.field_m + 2;
                  }
                }
                if (this.field_b.field_c == this.field_m) {
                  if (this.field_e < 0) {
                    continue;
                  }
                  if (!this.canStartLevel(this.field_e, 23)) {
                    continue;
                  }
                }
                if (this.field_b.field_c == 1 + this.field_m &&
                  !CampaignAndOfflineSupport.isOfflinePlayActive(-46)) {
                  continue;
                }
                if (this.isLevelRowHidden(this.field_b.field_c, -1)) {
                  continue;
                }
                break;
              }
              this.field_b.field_i = false;
            }
            if (WallTile.field_q == 104) {
              if (this.field_e < 0) {
                this.field_e = this.field_j;
              }
              this.field_e = this.field_e - 7;
              if (this.field_e < 0) {
                this.field_e = 0;
              }
              this.moveSelectionBeforeHiddenRange(-62);
              this.scrollToSelectedLevel(24902);
              this.field_b.field_i = false;
              this.field_b.field_c = this.field_e;
            }
            if (WallTile.field_q == 105) {
              if (0 > this.field_e) {
                this.field_e = this.field_j;
              }
              this.field_e = this.field_e + 7;
              if (-1 + this.field_m < this.field_e) {
                this.field_e = -1 + this.field_m;
              }
              this.moveSelectionPastHiddenRange(-101);
              this.scrollToSelectedLevel(24902);
              this.field_b.field_c = this.field_e;
              this.field_b.field_i = false;
            }
            if (WallTile.field_q == 102) {
              this.field_e = 0;
              this.scrollToSelectedLevel(24902);
              this.field_b.field_i = false;
              this.field_b.field_c = this.field_e;
            }
            if (103 == WallTile.field_q) {
              this.field_e = this.field_m - 1;
              this.moveSelectionPastHiddenRange(116);
              this.scrollToSelectedLevel(24902);
              this.field_b.field_c = this.field_e;
              this.field_b.field_i = false;
            }
            if (WallTile.field_q == 84 ||
              83 == WallTile.field_q) {
              this.field_b.field_i = false;
              if (this.field_m + 1 == this.field_b.field_c &&
                CampaignAndOfflineSupport.isOfflinePlayActive(-52)) {
                this.field_l = true;
                return;
              }
              if (this.field_b.field_c == this.field_m + 2) {
                this.field_k = true;
                return;
              }
              if (this.field_e >= 0 &&
                this.canStartLevel(this.field_e, 119)) {
                this.field_f = true;
                return;
              }
            }
            if (WallTile.field_q != 13) {
              continue;
            }
            this.field_b.field_i = false;
            this.field_k = true;
            return;
          }
        }
        var2 = -1;
        var3 = -1;
        for (var4 = 0; this.field_d.length > var4; var4++) {
          if (this.field_d[var4] != null && (var4 != this.field_m ||
            0 <= this.field_e &&
            this.canStartLevel(this.field_e, 46))) {
            if (this.field_d[var4].containsCurrentPointer(0)) {
              var2 = var4;
            }
            if (this.field_d[var4].containsLastClickPosition(-85)) {
              var3 = var4;
            }
          }
        }
        this.field_b.updatePointerSelection(0, var3, var2);
        if (this.handleMenuAction(117)) {
          return;
        }
        var7 = 0;
        var4Lifetime1 = var7;
        if (param0) {
          discarded$0 = this.getMaximumLevelScroll((byte) 35);
        }
        while (this.field_m > var7) {
          var5 = this.getLevelRowY(var7, -19);
          if (var5 < this.field_d[var7].field_d) {
            dupTemp$1 = this.field_d[var7];
            dupTemp$1.field_d = dupTemp$1.field_d + (var5 - this.field_d[var7].field_d >> 3);
          } else {
            dupTemp$2 = this.field_d[var7];
            dupTemp$2.field_d = dupTemp$2.field_d - (-var5 + this.field_d[var7].field_d >> 3);
          }
          var7++;
        }
        return;
    }

    final static void showLoginFormWithPrefill(String param0, int param1, String param2) {
        if (SectorCacheStore.field_a != null) {
          SectorCacheStore.field_a.closeDialog((byte) -18);
        }
        GameConnectionStage.field_b = new LoginPanel(param0, param2, false, true, true);
        if (param1 <= 57) {
          return;
        }
        try {
          MouseWheelInput.field_d.replaceContent((UiWidget) (GameConnectionStage.field_b), (byte) -50);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "da.L(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final boolean isLevelRowHidden(int param0, int param1) {
        if (this.field_r != 1) {
          return false;
        }
        if (param1 != -1) {
          this.field_g = 94;
        }
        int var3 = 1 + this.field_s;
        if (DelayedIncomingPacket.field_l == 0) {
          if (param0 >= var3 &&
            this.field_g > param0) {
            return true;
          }
          if (1 + this.field_g > var3) {
            var3 = 1 + this.field_g;
          }
        }
        if (var3 <= param0 &&
          20 > param0) {
          return true;
        }
        if (var3 < 22) {
          var3 = 22;
        }
        if (param0 >= var3 &&
          param0 < 40) {
          return true;
        }
        if (42 > var3) {
          var3 = 42;
        }
        if (var3 <= param0 &&
          param0 < 60) {
          return true;
        }
        if (60 > this.field_i &&
          param0 >= 60) {
          if (param0 >= this.field_m) {
            return false;
          }
          return true;
        }
        return false;
    }

    private final void moveSelectionPastHiddenRange(int param0) {
        int var2;
        int var3;
        if (this.field_r != 1) {
          return;
        }
        var2 = 1 + this.field_s;
        if (DelayedIncomingPacket.field_l == 0) {
          if (var2 <= this.field_e &&
            this.field_e < this.field_g) {
            this.field_e = this.field_g;
          }
          if (var2 < this.field_g + 1) {
            var2 = 1 + this.field_g;
          }
        }
        if (var2 <= this.field_e &&
          this.field_e < 20) {
          this.field_e = 20;
        }
        if (var2 < 22) {
          var2 = 22;
        }
        if (this.field_e >= var2 &&
          this.field_e < 40) {
          this.field_e = 40;
        }
        var3 = 91 / ((-10 - param0) / 48);
        if (var2 < 42) {
          var2 = 42;
        }
        if (this.field_i < 60) {
          if (var2 <= this.field_e &&
            this.field_e < this.field_m) {
            this.field_e = -1 + var2;
            return;
          }
        } else {
          if (this.field_e < var2) {
            return;
          }
          if (this.field_e < 60) {
            this.field_e = 60;
            return;
          }
        }
        return;
    }

    private final void rebuildLevelList(boolean param0) {
        int var3 = 0;
        int stackIn_12_1 = 0;
        String var4;
        String var6;
        Object var7;
        int var8;
        Vector var9;
        CampaignLevel var10;
        String var11;
        String var12;
        Object var7Lifetime1;
        Object var7Lifetime2;
        Object var7Lifetime3;
        Object var7Lifetime4;
        Object var7Lifetime5;
        Object var7Lifetime6;
        var8 = CrazyCrystals.field_B;
        this.field_p = (PuzzleTile[][]) null;
        this.field_g = 0;
        this.field_o = -1;
        if (ModalDialogHost.field_z[this.field_r] != null) {
          this.field_g = ModalDialogHost.field_z[this.field_r].size();
        }
        this.field_i = FrameTimer.field_b[this.field_r];
        if (this.field_r == 1 &&
          DelayedIncomingPacket.field_l == 0) {
          this.field_g = 15;
        }
        this.field_s = 1 + this.field_i;
        if (this.field_s > this.field_g) {
          this.field_s = this.field_g;
        }
        if (this.field_i < this.field_s) {
          stackIn_12_1 = this.field_i;
        } else {
          stackIn_12_1 = 0;
        }
        this.field_e = stackIn_12_1;
        this.scrollToSelectedLevel(24902);
        this.field_b.field_c = -1;
        var9 = ModalDialogHost.field_z[this.field_r];
        this.field_d = new MenuControl[5 + this.field_m];
        for (var3 = 0; this.field_m > var3; var3++) {
          var4 = AdvanceLevelAfterTallyPhase.field_h;
          if (this.canStartLevel(var3, 4)) {
            var10 = (CampaignLevel) (var9.elementAt(var3));
            var11 = var10.field_e;
            var4 = var11;
            var4 = var11;
            var4 = var11;
            if (this.field_i == var3) {
              var4 = var11 + DiskArchiveRequest.field_r;
            }
            if (this.field_i < var3) {
              var4 = var4 + RasterStateSnapshot.field_n;
            }
          }
          if (var3 >= this.field_g && (1 != this.field_r ||
            var3 != 20 &&
            var3 != 40)) {
            var4 = IntrusiveNodeHashTable.field_d;
            var7 = var4;
            var7Lifetime6 = var4;
          }
          var12 = 1 + var3 + ". ";
          var7Lifetime1 = var12;
          var7Lifetime2 = var12;
          var6 = this.formatLevelRowNumber(var12, var3, 20);
          var7Lifetime3 = var6;
          var7Lifetime4 = var6;
          var7Lifetime5 = null;
          if (this.field_r == 1) {
            if (var3 == 0) {
              var7Lifetime5 = CipherPacketBuffer.field_t[0];
            }
            if (var3 == 20) {
              var7Lifetime5 = CipherPacketBuffer.field_t[1];
            }
            if (var3 == 40) {
              var7Lifetime5 = CipherPacketBuffer.field_t[2];
            }
            if (var3 == 60) {
              var7Lifetime5 = CipherPacketBuffer.field_t[3];
            }
          }
          this.field_d[var3] = (MenuControl) ((Object) new LevelMenuRow(-FriendlyFirePenalty.field_l.stringWidth(var12) + 410, this.getLevelRowY(var3, -15), var6 + var4, 0, (String) (var7Lifetime5)));
        }
        if (CampaignAndOfflineSupport.isOfflinePlayActive(-98)) {
          this.field_d[this.field_m] = (MenuControl) ((Object) new TextMenuButton(380, 398, 240, TextMenuButton.field_m, 2));
          this.field_d[1 + this.field_m] = (MenuControl) ((Object) new TextMenuButton(380, 424, 240, AccountServiceResult.field_a, 2));
        } else {
          this.field_d[this.field_m] = (MenuControl) ((Object) new TextMenuButton(380, 424, 240, TextMenuButton.field_m, 2));
        }
        this.field_d[2 + this.field_m] = (MenuControl) ((Object) new TextMenuButton(380, 450, 240, SpiderSpritesAndMenuText.field_a, 2));
        this.field_d[this.field_m + 3] = (MenuControl) ((Object) new ScrollArrowButton(600, 200, 30, 30, param0));
        this.field_d[4 + this.field_m] = (MenuControl) ((Object) new ScrollArrowButton(600, 250, 30, 30, true));
    }

    private final void drawLevelListItems(int param0, int param1, int param2) {
        int var4 = 0;
        MenuControl stackIn_44_0 = null;
        boolean stackIn_45_1 = false;
        int var5;
        int var6;
        var6 = CrazyCrystals.field_B;
        if (param1 != 22370) {
          this.clampLevelScroll(-89);
        }
        for (var4 = param0; var4 < param2; var4++) {
          if (null != this.field_d[var4] && ((this.field_m != var4 ||
            this.field_e >= 0 &&
            this.canStartLevel(this.field_e, 42)) &&
            (var4 != this.field_m + 3 ||
            13 < this.field_m &&
            6 < this.field_j) &&
            (var4 != 4 + this.field_m ||
            this.field_m > 13 &&
            !(this.field_j >= this.getMaximumLevelScroll((byte) -90))))) {
            var5 = 8438015;
            if (this.field_m <= var4) {
              var5 = 12640511;
            }
            if (var4 >= this.field_g &&
              this.field_m > var4 && (this.field_r != 1 ||
              20 != var4 &&
              var4 != 40)) {
              var5 = 16760896;
            }
            if (var4 == this.field_b.field_c ||
              var4 == this.field_e) {
              var5 = 16777215;
            }
            stackIn_44_0 = this.field_d[var4];
            stackIn_45_1 = (16777215 == var5);
            ((MenuControl) (Object) stackIn_44_0).drawMenuControl(stackIn_45_1, var5, 1);
          }
        }
    }

    private final void clampLevelScroll(int param0) {
        int var2;
        var2 = this.getMaximumLevelScroll((byte) -99);
        if (this.field_j < 6) {
          this.field_j = 6;
        } else {
          if (var2 < this.field_j) {
            this.field_j = var2;
          }
        }
        if (param0 != 17832) {
          this.updateMenu(true);
        }
    }

    static {
    }
}
