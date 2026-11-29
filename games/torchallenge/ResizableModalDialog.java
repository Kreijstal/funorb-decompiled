/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ResizableModalDialog extends ModalDialog {
    private int field_T;
    static TowerProjectionAndSpriteState field_Y;
    static int[] field_S;
    private int field_O;
    static int field_Z;
    private int field_U;
    private int field_Q;
    private int field_V;
    static int field_W;
    private int field_ab;
    static int[][][][] field_X;

    final static LevelProgressRequest requestLevelProgress(int param0, int param1, int param2, int param3) {
        LevelProgressRequest var4 = new LevelProgressRequest();
        var4.field_n = new int[param0];
        var4.field_j = param3;
        MatchingFieldValidator.field_q.addLast(var4, -104);
        RankingQuery.writeLevelProgressQuery(var4, param1 ^ 258, param2);
        if (param1 != 256) {
          ResizableModalDialog.drawGradientTextFieldFrame(-126, -115, -75, 79, 102);
        }
        return var4;
    }

    void drawDialogBackground(int param0, int param1, int param2) {
        int var4;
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
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime1;
        int var9Lifetime2;
        int var12Lifetime1;
        int var13Lifetime1;
        var16 = TorChallenge.field_F ? 1 : 0;
        SoftwareRasterizer.fillRectangleVerticalGradient(param2 + 6, 35 + param1, this.field_p - 12, -40 + this.field_l, 2105376, 0);
        if (param0 != 103) {
          field_S = (int[]) null;
        }
        var5 = 211;
        var4 = 35;
        var6 = 194;
        var7 = 0;
        var8 = param1;
        while (var4 > var7) {
          if (SoftwareRasterizer.field_k <= var8 &&
            var8 < SoftwareRasterizer.field_l) {
            var9 = var7 * (-var5 + var6) / var4 + var5;
            var10 = 0;
            var11 = this.field_p;
            if (var7 <= 20) {
              while (var10 <= 20) {
                var12 = (20 - var7) * (20 - var7) + (20 - var10) * (-var10 + 20);
                if (462 >= var12) {
                  if (var12 < 420) {
                    break;
                  }
                  var13 = (-var12 + 462) * var9 / 42;
                  var13 = var13 | (var13 << 16 | var13 << 8);
                  SoftwareRasterizer.pixels[var10 + var8 * SoftwareRasterizer.width + param2] = var13;
                }
                var10++;
              }
            }
            if (var7 <= 20) {
              var12Lifetime1 = var11;
              var11 -= 21;
              var13Lifetime1 = 0;
              while (var13Lifetime1 <= 20) {
                var14 = var13Lifetime1 * var13Lifetime1 + (20 - var7) * (-var7 + 20);
                if (var14 <= 462) {
                  if (420 > var14) {
                    var12Lifetime1 = var11 + 1;
                  } else {
                    var15 = (-var14 + 462) * var9 / 42;
                    var15 = var15 | (var15 << 8 | var15 << 16);
                    SoftwareRasterizer.pixels[var11 + (SoftwareRasterizer.width * var8 + param2)] = var15;
                  }
                  var13Lifetime1++;
                  var11++;
                  continue;
                }
                break;
              }
              var11 = var12Lifetime1;
            }
            var9 = var9 | (var9 << 16 | var9 << 8);
            SoftwareRasterizer.drawHorizontalLine(param2 + var10, var8, -var10 + var11, var9);
          }
          var7++;
          var8++;
        }
        var5Lifetime1 = 194;
        var6Lifetime1 = 169;
        var4Lifetime1 = 22;
        var7Lifetime1 = 0;
        var8Lifetime1 = param1 + 35;
        while (var4Lifetime1 > var7Lifetime1) {
          var9Lifetime1 = var5Lifetime1 + var7Lifetime1 * (var6Lifetime1 - var5Lifetime1) / var4Lifetime1;
          var9Lifetime1 = var9Lifetime1 | (var9Lifetime1 << 8 | var9Lifetime1 << 16);
          SoftwareRasterizer.drawHorizontalLine(param2, var8Lifetime1, 6, var9Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(this.field_p + param2 - 6, var8Lifetime1, 6, var9Lifetime1);
          var7Lifetime1++;
          var8Lifetime1++;
        }
        FieldValidationStatus.field_a.drawTransparent(-90 + (this.field_p + param2), 10 + param1);
        SecondaryNodeDeque.drawHorizontalThreeSlice(5 + param2, this.field_p - 10, param1 + 35, param0 ^ -30, SocketArchiveNetworkClient.field_s);
        SecondaryNodeDeque.drawHorizontalThreeSlice(param2, this.field_p, -22 + param1 + this.field_l, param0 ^ -30, AccountInputValue.field_e);
        var4Lifetime2 = this.field_l - 79;
        var6Lifetime2 = 127;
        var5Lifetime2 = 169;
        var7Lifetime2 = 0;
        var8Lifetime2 = param1 + 57;
        while (var7Lifetime2 < var4Lifetime2) {
          var9Lifetime2 = var7Lifetime2 * (var6Lifetime2 - var5Lifetime2) / var4Lifetime2 + var5Lifetime2;
          var9Lifetime2 = var9Lifetime2 | (var9Lifetime2 << 8 | var9Lifetime2 << 16);
          SoftwareRasterizer.drawHorizontalLine(param2, var8Lifetime2, 6, var9Lifetime2);
          SoftwareRasterizer.drawHorizontalLine(-6 + (param2 + this.field_p), var8Lifetime2, 6, var9Lifetime2);
          var7Lifetime2++;
          var8Lifetime2++;
        }
    }

    final static boolean isAchievementAvailableWithoutMembership(int param0, int param1) {
        if (param0 == 0) {
          return true;
        }
        if (1 == param0) {
          return true;
        }
        if (param1 == param0) {
          return true;
        }
        if (param0 == 8) {
          return true;
        }
        if (15 == param0) {
          return true;
        }
        if (16 == param0) {
          return true;
        }
        return false;
    }

    final static void drawStartupLogoSequence(int param0, int param1, int param2) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        ResourceArchive var9;
        int var6Lifetime1;
        int var7Lifetime1;
        var8 = TorChallenge.field_F ? 1 : 0;
        if (IndexedSpriteState.field_c < 0) {
          return;
        }
        var3 = param1 - 135;
        var4 = param0 - 35;
        var5 = 256;
        if (IndexedSpriteState.field_c < 75) {
          var5 = (IndexedSpriteState.field_c << 8) / 75;
        }
        if (IndexedSpriteState.field_c > 200) {
          var5 = (-IndexedSpriteState.field_c + 250 << 8) / 50;
        }
        FullscreenFocusCanvas.pushSpriteRasterTarget(123, NanoFrameTimer.field_t);
        TriangleRasterViewport.syncViewportToRasterClip();
        SoftwareRasterizer.clearRaster();
        AccountServiceResult.drawStartupLogoMeshes(3);
        if (256 > var5) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.width, SoftwareRasterizer.height, 0, -var5 + 256);
        }
        RasterStateAndInterfaceResources.popRasterState((byte) -9);
        if (param2 < 40) {
          var9 = (ResourceArchive) null;
          ResizableModalDialog.loadTrimmedNineSliceFramesByName((String) null, 32, (String) null, (ResourceArchive) null);
        }
        if (IndexedSpriteState.field_c >= 150) {
          AchievementAndSavedProgressSupport.field_a.drawTransparentWithOpacity(var3 + 15, var4 + 10, var5);
        } else {
          NanoFrameTimer.field_t.drawHalfSize(var3, var4);
        }
        var6 = -125 + IndexedSpriteState.field_c;
        if (var6 > 0 &&
          var6 < 50) {
          if (var6 < 20) {
            var7 = 256 * var6 / 20;
            AchievementPopupEntry.field_k.drawAdditiveWithIntensity(var3, var4, var7);
          } else {
            if (var6 >= 30) {
              var7 = (12800 - var6 * 256) / 20;
              AchievementPopupEntry.field_k.drawAdditiveWithIntensity(var3, var4, var7);
            } else {
              AchievementPopupEntry.field_k.drawAdditiveWithIntensity(var3, var4, 256);
            }
          }
        }
        var6Lifetime1 = -140 + IndexedSpriteState.field_c;
        if (0 < var6Lifetime1) {
          var7Lifetime1 = 256;
          if (var6Lifetime1 < 20) {
            var7Lifetime1 = var6Lifetime1 * 256 / 20;
          }
          WhirlpoolHasher.field_o.drawTransparentWithOpacity(15 + var3, var4 + 10, var5 * var7Lifetime1 >> 8);
        }
        return;
    }

    final static void showLoginDialog(boolean param0, byte param1, boolean param2, String param3) {
        LoginPanel.resetAccountFlow(126);
        LoginCredentials.field_b.closeAllDialogs(param1 + 8389929);
        if (param1 != -24) {
          return;
        }
        try {
          MidiPcmStream.field_O = new LoginPanel(TextLayout.field_b, (String) null, SavedGameLoadRequest.field_m, param2, param0);
          LabeledWidgetContainer.field_K = new StandardContentDialog(LoginCredentials.field_b, MidiPcmStream.field_O);
          LoginCredentials.field_b.showDialog((byte) 88, (UiComponent) (LabeledWidgetContainer.field_K));
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "v.QA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean scheduleGameReconnect(byte param0) {
        if (param0 != -105) {
          field_Z = 65;
        }
        return DelayedGamePacket.scheduleReconnectAndCheckState(param0 ^ -106);
    }

    boolean advanceDialogAnimation(int param0) {
        int var2 = 0;
        int var3 = 0;
        int fieldTemp$0 = 0;
        int var4 = 0;
        int var5 = 0;
        if (this.field_Q <= 0) {
        } else {
          var2 = this.field_ab;
          var3 = this.field_V;
          fieldTemp$0 = this.field_T + 1;
          this.field_T = this.field_T + 1;
          if (this.field_Q <= fieldTemp$0) {
            this.field_Q = 0;
            this.resizeCompleted(0);
          } else {
            var4 = this.field_T * (-this.field_T + 2 * this.field_Q);
            var5 = this.field_Q * this.field_Q;
            var2 = this.field_U + var4 * (-this.field_U + this.field_ab) / var5;
            var3 = this.field_O + (-this.field_O + this.field_V) * var4 / var5;
          }
          this.setCenteredSize(0, var3, var2);
        }
        if (param0 != 1) {
          PlatformTaskDispatcher var6 = (PlatformTaskDispatcher) null;
          ResizableModalDialog.openFullscreenFrame(-22, -2, 27, 60, (PlatformTaskDispatcher) null, 20);
        }
        return super.advanceDialogAnimation(1);
    }

    final static Sprite[] createSolidPanelSprites(int param0, int param1, int param2, int param3) {
        if (param1 < 66) {
          return (Sprite[]) null;
        }
        return TextFieldValidator.buildSolidColorNineSliceSprites(param0, param3, 1, param2, true);
    }

    final void resizeDialog(int param0, int param1, int param2, boolean param3) {
        if (param1 <= 0) {
          this.setCenteredSize(0, param0, param2);
          return;
        }
        if (param3) {
          return;
        }
        this.field_Q = param1;
        this.field_V = param0;
        this.field_O = this.field_l;
        this.field_T = 0;
        this.field_U = this.field_p;
        this.field_ab = param2;
    }

    boolean snapDialogAnimation(int param0) {
        if (param0 <= 83) {
          ResizableModalDialog.drawGradientTextFieldFrame(-11, -50, 45, -103, 85);
        }
        this.finishResize(true);
        return super.snapDialogAnimation(88);
    }

    ResizableModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(param0, param1, param2);
        this.field_T = 0;
        this.field_Q = 0;
    }

    final static Sprite[] loadTrimmedNineSliceFramesByName(String param0, int param1, String param2, ResourceArchive param3) {
        Sprite[] var4 = null;
        RuntimeException var4_ref = null;
        Sprite[] var5 = null;
        Sprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < 25) {
            ResizableModalDialog.drawStartupLogoSequence(-94, -6, -17);
          }
          var5 = SpriteLoader.loadSpriteFramesByName(-128, param0, param2, param3);
          var4 = var5;
          var5[3].fullHeight = var5[3].storedHeight;
          var5[1].fullWidth = var5[1].storedWidth;
          var5[7].fullWidth = var5[7].storedWidth;
          var5[5].fullHeight = var5[5].storedHeight;
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("v.IA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_X = (int[][][][]) null;
        field_S = null;
        field_Y = null;
    }

    final static void drawGradientTextFieldFrame(int param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          SoftwareRasterizer.drawHorizontalLine(param0, param3, param2 + 1, 10000536);
          SoftwareRasterizer.drawHorizontalLine(param0, param4 + param3, param2 + 1, param1);
          var5_int = 1;
          var6 = param4;
          if (SoftwareRasterizer.field_k > param3 + var5_int) {
            var5_int = -param3 + SoftwareRasterizer.field_k;
          }
          if (SoftwareRasterizer.field_l < param3 + var6) {
            var6 = SoftwareRasterizer.field_l - param3;
          }
          for (var7 = var5_int; var7 < var6; var7++) {
            var8 = 152 + var7 * 48 / param4;
            var9 = var8 << 8 | var8 << 16 | var8;
            SoftwareRasterizer.pixels[param0 + SoftwareRasterizer.width * (var7 + param3)] = var9;
            SoftwareRasterizer.pixels[param2 + SoftwareRasterizer.width * (param3 + var7) + param0] = var9;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var5), "v.LA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void prepareStartupLogoSequence(byte param0, PcmStreamMixer param1, int param2, ResourceArchive param3) {
        try {
          RosterEntryAndVolumeSupport.field_h = param2 * ClientTimingAndPlayback.getConfiguredTickRate(-128) / 1000;
          GameApplet.decodeStartupLogoAudio(0, param3);
          TowerLevelSession.loadStartupLogoMeshesAndMaterials(-2681, param3);
          SoundCache.splitSpriteIntoVerticalPanels(true, param3);
          AccountRegistrationPanel.initializeLogoShadingTable(-50);
          WhirlpoolHasher.buildStartupLogoGlowSprite((byte) 112);
          if (param0 != 127) {
            ResizableModalDialog.createSolidPanelSprites(30, -88, 66, -60);
          }
          IndexedSpriteState.field_c = 0 - RosterEntryAndVolumeSupport.field_h;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "v.FA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    void finishResize(boolean param0) {
        if (this.field_Q <= 0) {
          return;
        }
        if (!param0) {
          return;
        }
        this.setCenteredSize(0, this.field_V, this.field_ab);
        this.field_Q = 0;
        this.resizeCompleted(0);
    }

    final static java.awt.Frame openFullscreenFrame(int param0, int param1, int param2, int param3, PlatformTaskDispatcher param4, int param5) {
        int var9 = 0;
        Object stackIn_7_0 = null;
        Object stackIn_35_0 = null;
        java.awt.Frame stackIn_37_0 = null;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        DisplayMode[] var7 = null;
        int var8_int = 0;
        java.awt.Frame var8 = null;
        int var10 = 0;
        DisplayMode[] var11 = null;
        PlatformTask var12 = null;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          var6_int = -121 % ((param3 - 0) / 40);
          if (!param4.isFullscreenAvailable((byte) -96)) {
            return null;
          }
          if (param2 == 0) {
            var11 = RadialSelectorWidget.enumerateDisplayModes(-76, param4);
            var7 = var11;
            if (var7 == null) {
              stackIn_7_0 = null;
              return (java.awt.Frame) (stackIn_7_0);
            }
            var8_int = 0;
            for (var9 = 0; var9 < var11.length; var9++) {
              if (param5 == var11[var9].field_h &&
                param0 == var11[var9].field_d && ((0 == param1 ||
                param1 == var11[var9].field_c) &&
                (var8_int == 0 ||
                !(var11[var9].field_i <= param2)))) {
                param2 = var11[var9].field_i;
                var8_int = 1;
              }
            }
            if (var8_int == 0) {
              return null;
            }
          }
          var12 = param4.requestFullscreenEnter(param5, param0, param2, param1, -2);
          while (var12.status == 0) {
            LoadingDialogAndSpriteEffects.sleepMillis(127, 10L);
          }
          var8 = (java.awt.Frame) (var12.result);
          if (var8 == null) {
            return null;
          }
          if (var12.status != 2) {
            stackIn_37_0 = var8;
            return stackIn_37_0;
          }
          TextLayout.exitFullscreenAndDisposeFrame(param4, (byte) 103, var8);
          stackIn_35_0 = null;
          return (java.awt.Frame) (stackIn_35_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_40_0 = var6;
          stackIn_40_1 = new StringBuilder().append("v.JA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(',').append(param5).append(')').toString());
        }
    }

    final static int floorModByPositiveDivisor(int param0, int param1, int param2) {
        int var3 = param1 >> 31 & -1 + param2;
        if (param0 >= -70) {
          return -85;
        }
        return ((param1 >>> 31) + param1) % param2 + var3;
    }

    void resizeCompleted(int param0) {
        if (param0 != 0) {
          field_Y = (TowerProjectionAndSpriteState) null;
        }
    }

    static {
        field_S = new int[]{32, 31, 31};
        field_W = 4;
        field_Y = new TowerProjectionAndSpriteState();
        field_X = new int[][][][]{new int[][][]{new int[][]{new int[]{25, 50}}, new int[][]{new int[]{25, 50}, new int[]{175, 200}}, new int[][]{new int[]{25, 50}, new int[]{150, 175}}, new int[][]{new int[]{25, 50}, new int[]{150, 175}, new int[]{275, 300}}, new int[][]{new int[]{25, 50}}}, new int[][][]{new int[][]{new int[]{250, 275}}, new int[][]{new int[]{150, 175}, new int[]{250, 275}}, new int[][]{new int[]{125, 150}, new int[]{250, 275}}, new int[][]{new int[]{125, 150}, new int[]{250, 275}, new int[]{375, 400}}, new int[][]{new int[]{250, 275}}}};
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void showLoginDialogWithIntGuard(boolean param0, int param1, boolean param2, String param3) {
        LoginPanel.resetAccountFlow(126);
        LoginCredentials.field_b.closeAllDialogs(param1 + 8389929);
        if (param1 != -24) {
          return;
        }
        try {
          MidiPcmStream.field_O = new LoginPanel(TextLayout.field_b, (String) null, SavedGameLoadRequest.field_m, param2, param0);
          LabeledWidgetContainer.field_K = new StandardContentDialog(LoginCredentials.field_b, MidiPcmStream.field_O);
          LoginCredentials.field_b.showDialog((byte) 88, (UiComponent) (LabeledWidgetContainer.field_K));
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "v.QA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }
}
