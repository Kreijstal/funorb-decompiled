/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MainMenu extends FrontendMenu {
    int field_f;
    private int field_l;
    private int[] field_t;
    static PcmSample field_h;
    static String field_p;
    private int field_q;
    static String field_j;
    private int[] field_e;
    private int field_u;
    static String field_k;
    private int field_g;
    private int field_m;
    private int field_r;
    static int[] field_o;
    static String field_n;
    private int field_i;
    private int[] field_s;

    final void advanceMenuIntro(int param0) {
        int var2_int = 0;
        MenuControl dupTemp$0 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = CrazyCrystals.field_B;
        try {
          if (param0 > -87) {
            return;
          }
          if (this.field_i < 195) {
            for (var2_int = 0; var2_int < 12; var2_int++) {
              if (this.field_i >= 60 + var2_int * 10 &&
                75 + 10 * var2_int > this.field_i) {
                dupTemp$0 = this.field_d[var2_int];
                dupTemp$0.field_a = dupTemp$0.field_a - 18;
              }
            }
            this.field_i = this.field_i + 1;
          }
          this.field_m = (this.field_m + 1) % SecondaryIntrusiveHashTable.field_i[0].length;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "re.M(" + param0 + ')');
        }
    }

    final void drawMenuItems(int param0, boolean param1) {
        int stackIn_16_0 = 0;
        MenuControl stackIn_20_0 = null;
        boolean stackIn_21_1 = false;
        int stackIn_26_0 = 0;
        int stackIn_30_0 = 0;
        int stackIn_34_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RgbSprite var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        var8 = CrazyCrystals.field_B;
        try {
          var3 = CachedArchiveSource.field_m;
          var4 = 106 - CachedArchiveSource.field_m.field_o;
          var3.draw(20, var4 + this.field_q);
          var5 = 56 + this.field_q;
          if (0 != SecondCrystalRevealStep.field_g &&
            DelayedGamePhase.field_h.equals("top")) {
            var5 = -8 + this.field_q;
          }
          SecondaryIntrusiveHashTable.field_i[0][this.field_m].drawScaled(-46 + (StartupUiState.field_c + 20), var5, 42, 63);
          SecondaryIntrusiveHashTable.field_i[0][this.field_m].drawScaled(AccountErrorAndReportState.field_b + 20 + 4, var5, 42, 63);
          if (param1) {
            MainMenu.clearMainMenuSharedResources((byte) 114);
          }
          for (var6 = 0; var6 < this.field_d.length; var6++) {
            if (~param0 != ~var6) {
              stackIn_16_0 = (var6 == this.field_b.field_c) ? 16777215 : 12640511;
              var7 = stackIn_16_0;
            } else {
              var7 = 16760896;
            }
            stackIn_20_0 = this.field_d[var6];
            stackIn_21_1 = (var6 == this.field_b.field_c);
            ((MenuControl) (Object) stackIn_20_0).drawMenuControl(stackIn_21_1, var7, 1);
          }
          stackIn_26_0 = (5 != this.field_b.field_c) ? 12640511 : 16777215;
          var6Lifetime1 = stackIn_26_0;
          this.drawVolumeIndicator(this.field_d[5], var6Lifetime1, KeyTile.field_m, true);
          stackIn_30_0 = (this.field_b.field_c == 6) ? 16777215 : 12640511;
          var6Lifetime2 = stackIn_30_0;
          this.drawVolumeIndicator(this.field_d[6], var6Lifetime2, StrongCacheEntry.field_r, true);
          stackIn_34_0 = (this.field_b.field_c == 7) ? 16777215 : 12640511;
          var6Lifetime3 = stackIn_34_0;
          if (MembershipBenefitsMenu.field_h >= 2 &&
            MouseInputHandler.field_b == this) {
            if (!AccountNameCheckStatus.field_a) {
              return;
            }
            LevelMenuRow.field_q.drawRightAligned(LevelBoardSetup.field_a, 635, 476, 16711680, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3_ref), "re.C(" + param0 + ',' + param1 + ')');
        }
    }

    final boolean handleMenuAction(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var3Lifetime1;
        var4 = CrazyCrystals.field_B;
        try {
          var2_int = this.field_b.field_c;
          if (var2_int >= 0 &&
            var2_int <= 4 &&
            this.field_b.isClickOrConfirmRequested(true)) {
            var3 = ClientSessionPacketSupport.field_c[var2_int];
            MouseInputHandler.field_b = (FrontendMenu) ((Object) new LevelSelectionMenu(this, var2_int, this.field_d[var2_int].field_d, var3));
            return true;
          }
          if (var2_int == 5 &&
            this.field_b.isLeftPressed(96) &&
            KeyTile.field_m > 0) {
            KeyTile.field_m = KeyTile.field_m - 8;
            if (KeyTile.field_m < 0) {
              KeyTile.field_m = 0;
            }
            TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, 96 * KeyTile.field_m, 8192);
          }
          if (var2_int == 5 &&
            this.field_b.isRightPressed(108) &&
            64 > KeyTile.field_m) {
            KeyTile.field_m = KeyTile.field_m + 8;
            if (64 < KeyTile.field_m) {
              KeyTile.field_m = 64;
            }
            TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, KeyTile.field_m * 96, 8192);
          }
          if (var2_int == 5 &&
            this.field_b.isHomePressed(true) &&
            KeyTile.field_m > 0) {
            KeyTile.field_m = 0;
          }
          if (var2_int == 5 &&
            this.field_b.isEndPressed(-19741) &&
            64 > KeyTile.field_m) {
            KeyTile.field_m = 64;
            TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, KeyTile.field_m * 96, 8192);
          }
          if (param0 < 99) {
            this.field_f = -116;
          }
          if ((var2_int == 5 ||
            var2_int == 6) &&
            this.field_b.isPointerHeld(-1)) {
            var3Lifetime1 = ScoreModifierCountStep.field_i - 6 + (-this.field_d[var2_int].field_a + (-9 - this.field_r));
            if (var3Lifetime1 >= 0) {
              if (64 < var3Lifetime1) {
                var3Lifetime1 = 64;
              }
            } else {
              var3Lifetime1 = 0;
            }
            if (var2_int == 5 && (var3Lifetime1 != KeyTile.field_m ||
              this.field_b.isClickOrConfirmRequested(true))) {
              KeyTile.field_m = var3Lifetime1;
              TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, KeyTile.field_m * 96, 8192);
            }
            if (var2_int == 6 &&
              var3Lifetime1 != StrongCacheEntry.field_r) {
              MostCrystalsBonus.setMusicVolume(-658435066, var3Lifetime1);
            }
          } else {
            if (5 == var2_int &&
              this.field_b.isClickOrConfirmRequested(true)) {
              TextLayout.field_d.playSampleWithPan(StyledWidgetRenderer.field_x[0], 100, 96 * KeyTile.field_m, 8192);
            }
          }
          if (var2_int == 6 &&
            this.field_b.isLeftPressed(96) &&
            0 < StrongCacheEntry.field_r) {
            MostCrystalsBonus.setMusicVolume(-658435066, -8 + StrongCacheEntry.field_r);
          }
          if (var2_int == 6 &&
            this.field_b.isRightPressed(77) &&
            StrongCacheEntry.field_r < 64) {
            MostCrystalsBonus.setMusicVolume(-658435066, 8 + StrongCacheEntry.field_r);
          }
          if (var2_int == 6 &&
            this.field_b.isHomePressed(true) &&
            StrongCacheEntry.field_r > 0) {
            MostCrystalsBonus.setMusicVolume(-658435066, 0);
          }
          if (var2_int == 6 &&
            this.field_b.isEndPressed(-19741) &&
            StrongCacheEntry.field_r < 64) {
            MostCrystalsBonus.setMusicVolume(-658435066, 64);
          }
          if (var2_int == 7 &&
            this.field_b.isClickOrConfirmRequested(true)) {
            BombTallyStep.toggleFullscreenMode(this.field_b.field_i, 0);
            this.field_b.resetPointerSelection(-1, true, -1);
            return true;
          }
          if (var2_int == 8 &&
            this.field_b.isClickOrConfirmRequested(true)) {
            MouseInputHandler.field_b = (FrontendMenu) ((Object) new HighscoreCategoryMenu(this, 8, MusicPatchEnvelope.field_h, 0, 70, false));
            return true;
          }
          if (var2_int == 9 &&
            this.field_b.isClickOrConfirmRequested(true)) {
            MouseInputHandler.field_b = (FrontendMenu) ((Object) new HighscoreCategoryMenu(this, 9, PlayerTileEntity.field_G, 1, 25, false));
            return true;
          }
          if (10 == var2_int &&
            this.field_b.isClickOrConfirmRequested(true)) {
            MouseInputHandler.field_b = (FrontendMenu) ((Object) new GuestAccountMenu((HighscoreCategoryMenu) null, this, false));
            return true;
          }
          if (var2_int == 11) {
            if (!this.field_b.isClickOrConfirmRequested(true)) {
              return false;
            }
            PlayerResultState.exitFullscreenMode(false);
            AnimatedScoreTallyPhase.openQuitPage(FirstTryBonus.getActiveApplet((byte) -20), 19);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "re.A(" + param0 + ')');
        }
    }

    final void drawMenu(int param0) {
        try {
          if (param0 != 8) {
            MainMenu.clearMainMenuSharedResources((byte) 102);
          }
          this.drawMenuBackground(79);
          this.drawMenuItems(-1, false);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "re.B(" + param0 + ')');
        }
    }

    private final void animateHighlightedItem(int param0, byte param1) {
        MenuControl dupTemp$0 = null;
        int var3_int = 0;
        MenuControl dupTemp$1 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = CrazyCrystals.field_B;
        try {
          if (param0 >= 0 &&
            this.field_t[param0] < 20) {
            this.field_t[param0] = this.field_t[param0] + 1;
            dupTemp$0 = this.field_d[param0];
            dupTemp$0.field_a = dupTemp$0.field_a - 14;
          }
          for (var3_int = 0; var3_int < 12; var3_int++) {
            if (~param0 != ~var3_int &&
              this.field_t[var3_int] > 0) {
              this.field_t[var3_int] = this.field_t[var3_int] - 1;
              dupTemp$1 = this.field_d[var3_int];
              dupTemp$1.field_a = dupTemp$1.field_a + 14;
            }
            this.field_d[var3_int].field_d = this.field_t[var3_int] * (-this.field_s[var3_int] + this.field_e[var3_int]) * this.field_t[var3_int] / 400 + this.field_s[var3_int];
          }
          if (param1 != -18) {
            field_k = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3), "re.P(" + param0 + ',' + param1 + ')');
        }
    }

    final void advanceMenuExit(int param0, int param1, int param2) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          this.retractMenuItems((byte) 20, -1);
          this.increaseBackgroundFade(param2, param1, 180);
          this.field_q = this.field_q - 10;
          this.field_g = 0;
          if (this.field_q < -200) {
            this.field_q = -200;
          }
          if (param0 > -113) {
            this.animateHighlightedItem(51, (byte) 114);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var4), "re.H(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void retractMenuItems(byte param0, int param1) {
        int var3_int = 0;
        MenuControl dupTemp$0 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = CrazyCrystals.field_B;
        try {
          if (this.field_l < 20) {
            this.field_l = this.field_l + 1;
            for (var3_int = 0; 12 > var3_int; var3_int++) {
              dupTemp$0 = this.field_d[var3_int];
              dupTemp$0.field_a = dupTemp$0.field_a + 14;
            }
          }
          this.animateHighlightedItem(param1, (byte) -18);
          if (param0 != 20) {
            this.handleMenuAction(-34);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3), "re.F(" + param0 + ',' + param1 + ')');
        }
    }

    final void increaseBackgroundFade(int param0, int param1, int param2) {
        if (param1 > this.field_f) {
          this.field_f = this.field_f + param0;
          if (param1 < this.field_f) {
            this.field_f = param1;
          }
        }
        if (param2 != 180) {
          return;
        }
        try {
          this.field_u = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "re.E(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void advanceMenuHeaderBounce(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (this.field_g < 13) {
            this.field_g = this.field_g + 1;
          }
          this.field_q = this.field_q + this.field_g;
          if (param0 < 46) {
            this.drawMenu(-112);
          }
          if (this.field_q >= 0) {
            this.field_q = 0;
            this.field_g = -this.field_g;
            this.field_g = this.field_g - (this.field_g >> 2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "re.J(" + param0 + ')');
        }
    }

    private final void drawVolumeIndicator(MenuControl param0, int param1, int param2, boolean param3) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param3) {
            this.drawMenuBackground(-68);
          }
          HighScoreTableRequest.drawVolumeTrack((byte) 61, 9 + (param0.field_a + this.field_r), param0.field_d, param2, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_7_0 = runtimeException;
          stackIn_7_1 = new StringBuilder().append("re.L(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean openHttpUrlOnWindows(boolean param0, String param1) {
        int var3 = 0;
        String var2 = null;
        Exception var2_ref = null;
        RuntimeException var2_ref2 = null;
        int var4 = 0;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        Throwable decompiledCaughtException = null;
        var4 = CrazyCrystals.field_B;
        try {
          try {
            if (!PlatformTaskDispatcher.field_u.startsWith("win")) {
              return false;
            }
            if (!param1.startsWith("http://") &&
              !param1.startsWith("https://")) {
              return false;
            }
            var2 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
            for (var3 = 0; var3 < param1.length(); var3++) {
              if (-1 == var2.indexOf((int) param1.charAt(var3))) {
                return false;
              }
            }
            if (param0) {
              MainMenu.clearMainMenuSharedResources((byte) -80);
            }
            Runtime.getRuntime().exec("cmd /c start \"j\" \"" + param1 + "\"");
            return true;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2_ref = (Exception) (Object) decompiledCaughtException;
            return false;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var2_ref2;
          stackIn_27_1 = new StringBuilder().append("re.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    public static void clearMainMenuSharedResources(byte param0) {
        try {
          field_k = null;
          field_p = null;
          field_h = null;
          field_o = null;
          field_j = null;
          field_n = null;
          int var1_int = 10 / ((param0 + 7) / 62);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "re.O(" + param0 + ')');
        }
    }

    private final void restoreMenuItems(int param0) {
        int var2_int = 0;
        MenuControl dupTemp$4 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = CrazyCrystals.field_B;
        try {
          if (param0 != 14) {
            field_n = (String) null;
          }
          if (this.field_l > 0) {
            this.field_l = this.field_l - 1;
            for (var2_int = 0; 12 > var2_int; var2_int++) {
              dupTemp$4 = this.field_d[var2_int];
              dupTemp$4.field_a = dupTemp$4.field_a - 14;
            }
          }
          this.animateHighlightedItem(-1, (byte) -18);
          this.decreaseBackgroundFade(-1);
          this.advanceMenuHeaderBounce((byte) 52);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "re.N(" + param0 + ')');
        }
    }

    final void updateMenu(boolean param0) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = CrazyCrystals.field_B;
        try {
          this.advanceMenuIntro(-114);
          this.restoreMenuItems(14);
          if (MembershipBenefitsMenu.field_h >= 2 &&
            MusicPatchEnvelope.field_k[12]) {
            for (var2_int = 0; var2_int < 5; var2_int++) {
              FrameTimer.field_b[var2_int] = ClientSessionPacketSupport.field_c[var2_int];
            }
            LevelBoardSetup.field_a = "All levels considered reached - free player restrictions may apply";
          }
          super.updateMenu(param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "re.D(" + param0 + ')');
        }
    }

    final void drawMenuBackground(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (0 < this.field_f) {
            QueuedKeyboardEvents.field_d.drawWithIntensity(0, 0, -((this.field_f << 7) / 20) + 256);
          } else {
            QueuedKeyboardEvents.field_d.drawOpaque(0, 0);
          }
          if (param0 < 11) {
            this.field_m = 118;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "re.G(" + param0 + ')');
        }
    }

    MainMenu() {
        super(12);
        int incrementValue$10 = 0;
        int incrementValue$11 = 0;
        int incrementValue$12 = 0;
        int incrementValue$13 = 0;
        int incrementValue$14 = 0;
        TextMenuButton dupTemp$15 = null;
        TextMenuButton dupTemp$16 = null;
        int incrementValue$17 = 0;
        int incrementValue$18 = 0;
        int incrementValue$19 = 0;
        int incrementValue$20 = 0;
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int[] var15 = null;
        int[] var16 = null;
        int var1_intLifetime1;
        int var1_intLifetime2;
        this.field_f = 0;
        this.field_q = -126;
        this.field_e = new int[12];
        this.field_t = new int[12];
        this.field_l = 0;
        this.field_g = 0;
        this.field_i = 0;
        this.field_s = new int[12];
        try {
          this.field_d = new MenuControl[12];
          var1_int = 0;
          var2 = 95;
          incrementValue$10 = var1_int;
          var1_int++;
          this.field_d[incrementValue$10] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, AsyncUrlDownload.field_n, 2));
          var2 += 26;
          var2 += 10;
          incrementValue$11 = var1_int;
          var1_int++;
          this.field_d[incrementValue$11] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, AccountFormValue.field_d, 2));
          var2 += 26;
          incrementValue$12 = var1_int;
          var1_int++;
          this.field_d[incrementValue$12] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, DebouncedFieldValidator.field_e, 2));
          var2 += 26;
          incrementValue$13 = var1_int;
          var1_int++;
          this.field_d[incrementValue$13] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, ResultScenePhase.field_c, 2));
          var2 += 26;
          incrementValue$14 = var1_int;
          var1_int++;
          this.field_d[incrementValue$14] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, WeightedLruCache.field_d, 2));
          var2 += 26;
          var2 += 10;
          var3 = FriendlyFirePenalty.field_l.stringWidth(EncodedNameLoginCredentials.field_m);
          var4 = FriendlyFirePenalty.field_l.stringWidth(MembershipOfferSupport.field_b);
          var5 = var3;
          if (var4 > var5) {
            var5 = var4;
          }
          this.field_r = (-79 + (var5 + 180)) / 2;
          this.field_d[var1_int] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, EncodedNameLoginCredentials.field_m, 0));
          var2 += 26;
          dupTemp$15 = (TextMenuButton) (this.field_d[var1_int]);
          dupTemp$15.field_k = dupTemp$15.field_k + (-var3 + this.field_r);
          var1_int++;
          this.field_d[var1_int] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, MembershipOfferSupport.field_b, 0));
          var2 += 26;
          dupTemp$16 = (TextMenuButton) (this.field_d[var1_int]);
          dupTemp$16.field_k = dupTemp$16.field_k + (-var4 + this.field_r);
          var1_int++;
          this.field_d[var1_int] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, ArchiveProgressDisplay.field_e, 2));
          var2 += 26;
          var1_int++;
          var2 += 10;
          incrementValue$17 = var1_int;
          var1_int++;
          this.field_d[incrementValue$17] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, MusicPatchEnvelope.field_h, 2));
          var2 += 26;
          incrementValue$18 = var1_int;
          var1_int++;
          this.field_d[incrementValue$18] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, PlayerTileEntity.field_G, 2));
          var2 += 26;
          var2 += 10;
          incrementValue$19 = var1_int;
          var1_int++;
          this.field_d[incrementValue$19] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, TextMenuLabel.field_n, 2));
          var2 += 26;
          var2 += 10;
          incrementValue$20 = var1_int;
          var1_int++;
          this.field_d[incrementValue$20] = (MenuControl) ((Object) new TextMenuButton(690, var2, 180, AccountRegistrationPanel.field_C, 2));
          var2 += 26;
          for (var1_intLifetime1 = 0; var1_intLifetime1 < 12; var1_intLifetime1++) {
            this.field_s[var1_intLifetime1] = this.field_d[var1_intLifetime1].field_d;
          }
          for (var1_intLifetime2 = 0; 5 > var1_intLifetime2; var1_intLifetime2++) {
            this.field_e[var1_intLifetime2] = 10;
          }
          var16 = this.field_e;
          var15 = this.field_e;
          this.field_e[10] = 78;
          var15[9] = 78;
          var16[8] = 78;
          SecondCrystalTallyStep.setBoardMusicTrack(128, "menu", (byte) 77);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "re.<init>()");
        }
    }

    final void decreaseBackgroundFade(int param0) {
        String var3 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (this.field_f > 0) {
            this.field_f = this.field_f - this.field_u;
            if (this.field_f < 0) {
              this.field_f = 0;
            }
          }
          if (param0 != -1) {
            var3 = (String) null;
            MainMenu.openHttpUrlOnWindows(true, (String) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "re.I(" + param0 + ')');
        }
    }

    static {
        field_o = new int[128];
        field_k = "Error connecting to server. Please try using a different server.";
        field_n = "Waiting for graphics";
        field_p = "Last Crystal";
    }
}
