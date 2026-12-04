/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuScreen {
    private MenuInputState input;
    static IntrusiveDeque field_g;
    private int screenId;
    private int pendingClickX;
    private int pendingClickY;
    private int previousActionId;
    private int selectedAchievementId;
    private int soundPreviewCooldown;
    static String[] field_f;

    private final String formatGroupedInteger(int value, boolean obfuscationGuard) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (!obfuscationGuard) {
          boolean discarded$1 = this.isItemEnabled(-107, (byte) -6);
        }
        String var3 = "";
        while (value >= 1000) {
          int var4 = value % 1000;
          String var6 = var4 + var3;
          value = value / 1000;
          if (var4 < 10) {
            var3 = IntrusiveDeque.thousandsSeparator + "00" + var6;
            continue;
          }
          if (var4 >= 100) {
            var3 = IntrusiveDeque.thousandsSeparator + var6;
            continue;
          }
          var3 = IntrusiveDeque.thousandsSeparator + "0" + var6;
        }
        return value + var3;
    }

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        field_f = null;
        if (param0 < 82) {
          MenuScreen.clearStaticReferences((byte) 16);
        }
    }

    private final void drawSkinnedProgressBar(int param0, int param1, int param2, GraphicsRenderer param3, int param4, byte param5) {
        int var10 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          param1 = param1 * param4 >> 8;
          int var7_int = 15;
          param3.fillRectAlpha(10, param1 + 1, 8 + param2, -5782, -861274112, param0 - 2);
          param0 = param0 - var7_int;
          param4 = param4 + (var7_int << 1);
          CipherPacketBuffer.brassSliderSprites[0].draw(param0, param2);
          CipherPacketBuffer.brassSliderSprites[2].draw(-CipherPacketBuffer.brassSliderSprites[2].getFullWidth() + (param0 + param4), param2);
          RenderStateStack var8 = HardwareVertexLayout.getRendererStateSnapshot(param3, true);
          param4 = param4 + param0 - CipherPacketBuffer.brassSliderSprites[2].getFullWidth();
          int var9 = param0;
          param0 = param0 + CipherPacketBuffer.brassSliderSprites[0].getFullWidth();
          var8.pushClip(param4, param0, CipherPacketBuffer.brassSliderSprites[2].getFullHeight() + param2, param2, 126);
          while (param4 > param0) {
            CipherPacketBuffer.brassSliderSprites[1].draw(param0, param2);
            param0 = param0 + CipherPacketBuffer.brassSliderSprites[1].getFullWidth();
          }
          if (param5 >= -11) {
            this.handleNavigationKey(-86);
          }
          var8.popRenderState(true);
          CipherPacketBuffer.brassSliderSprites[3].draw(var9 + param1, param2);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nk.M(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    private final int getItemTop(int itemIndex, boolean obfuscationGuard) {
        if (this.screenId == 2 &&
          !RadialSelectorWidget.isOfflineEntrySelected(true)) {
          if (3 > itemIndex) {
            return -6 + OpenGlAnimatedTextureProgramEffect.menuTop[this.screenId];
          }
          return -6 + (OpenGlAnimatedTextureProgramEffect.menuTop[this.screenId] + ProgressMessageDialog.menuRowSpacing[this.screenId]);
        }
        if (2 == this.screenId &&
          RadialSelectorWidget.isOfflineEntrySelected(true)) {
          return -6 + (ProgressMessageDialog.menuRowSpacing[this.screenId] * itemIndex + OpenGlAnimatedTextureProgramEffect.menuTop[this.screenId]);
        }
        if (3 == this.screenId) {
          return OpenGlAnimatedTextureProgramEffect.menuTop[this.screenId] - 32;
        }
        if (4 != this.screenId &&
          this.screenId != 5) {
          if (!obfuscationGuard) {
            this.handleAction(true, -26, -69);
          }
          return ProgressMessageDialog.menuRowSpacing[this.screenId] * itemIndex + OpenGlAnimatedTextureProgramEffect.menuTop[this.screenId];
        }
        if (OpenGlBuffer.menuActions[this.screenId].length > 1) {
          return 382 + itemIndex * (12 + ProgressMessageDialog.menuRowSpacing[this.screenId]) - 4;
        }
        return -4 + (ProgressMessageDialog.menuRowSpacing[this.screenId] * itemIndex + 430);
    }

    private final void drawItem(int verticalOffset, int itemIndex, int obfuscationGuard, boolean selected, GraphicsRenderer renderer) {
        int stackIn_12_0 = 0;
        boolean stackIn_19_4 = false;
        Object stackIn_22_0;
        boolean stackIn_22_5;
        String stackIn_31_2 = null;
        int var16 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var6_int = verticalOffset + this.getItemTop(itemIndex, true);
          int var7 = this.getItemLeft(itemIndex, 200);
          int discarded$0 = this.getItemRight(obfuscationGuard + 116, itemIndex);
          int var8 = OpenGlBuffer.menuActions[this.screenId][itemIndex];
          String var9 = VertexDataBuffer.menuActionLabels[var8];
          if (var9 == null) {
            var9 = "ERROR: missing text";
          }
          int var10 = this.getItemRight(118, itemIndex) - var7;
          int discarded$1 = this.getItemHeight(true, itemIndex);
          int stackIn_6_0 = (!selected) ? -12046068 : -7247318;
          int var11 = stackIn_6_0;
          int var12 = -16;
          if (var8 != 12 &&
            var8 != 13) {
            if (20 != var8 &&
              var8 != 21) {
              this.drawHorizontalPanelStrip(var6_int, renderer, obfuscationGuard ^ -103, var10, var7);
            } else {
              Object stackIn_18_0 = this;
              int stackIn_18_1 = var10;
              int stackIn_18_2 = var7;
              GraphicsRenderer stackIn_18_3 = (GraphicsRenderer) (renderer);
              stackIn_19_4 = !(var8 != 20);
              Object stackIn_21_0 = this;
              if (OpenGlNormalMapGenerator.highscoreMode != 0) {
                stackIn_22_0 = this;
                stackIn_22_5 = false;
              } else {
                stackIn_22_0 = this;
                stackIn_22_5 = true;
              }
              this.drawHorizontalPanelBorder(stackIn_18_1, stackIn_18_2, stackIn_18_3, ((stackIn_19_4 ^ stackIn_22_5)), var6_int, 24063);
            }
            ContactUpdatesAndLoginState.bigGameFont.drawCenteredText(obfuscationGuard + 95, var11, -1, (var12 >> 1) + (var6_int + GameAudioAndFullscreenSupport.bigFontMetrics.maxAscent + 11), (var10 >> 1) + var7, var9.toLowerCase());
          } else {
            this.drawHorizontalPanelStrip(var6_int, renderer, -86, var10, var7);
            int var13 = FullscreenStatusDialog.field_K + 137;
            var7 -= 8;
            int var14 = var7 + (-var13 + var10 >> 1);
            ContactUpdatesAndLoginState.bigGameFont.drawRightAlignedText(var9.toLowerCase(), var11, -1, (var10 >> 1) + (var7 - 15), 11 + ((var12 >> 1) + (GameAudioAndFullscreenSupport.bigFontMetrics.maxAscent + var6_int)), (byte) 92);
            var14 = var14 + (16 + FullscreenStatusDialog.field_K);
            if (var8 != 12) {
              stackIn_12_0 = RendererManager.field_c;
            } else {
              stackIn_12_0 = ScorchSpriteDataState.field_a;
            }
            int var15 = stackIn_12_0;
            this.drawSkinnedProgressBar(var14, var15, 3 + var6_int, renderer, 130, (byte) -55);
          }
          if (obfuscationGuard != 4) {
            field_f = (String[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6 = decompiledCaughtException;
          RuntimeException stackIn_30_0 = var6;
          StringBuilder stackIn_30_1 = new StringBuilder().append("nk.K(").append(verticalOffset).append(',').append(itemIndex).append(',').append(obfuscationGuard).append(',').append(selected).append(',');
          if (renderer == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    private final int findItemAt(int obfuscationGuard, int pointerX, int pointerY) {
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (obfuscationGuard > -56) {
          return 82;
        }
        for (int var4 = 0; OpenGlBuffer.menuActions[this.screenId].length > var4; var4++) {
          int var5 = this.getItemTop(var4, true);
          if (this.isItemEnabled(var4, (byte) -17) &&
            pointerX >= this.getItemLeft(var4, 200) &&
            this.getItemRight(123, var4) > pointerX &&
            var5 <= pointerY &&
            pointerY < var5 + this.getItemHeight(true, var4)) {
            return var4;
          }
        }
        return -1;
    }

    private final void drawHighscores(int obfuscationGuard, int verticalOffset) {
        String stackIn_39_0 = null;
        String var12Lifetime1;
        int var28 = AceOfSkies.obfuscationControl ? 1 : 0;
        GraphicsRenderer var30 = FlightSession.rendererManager.getActiveRenderer((byte) 90);
        int var4 = 0;
        if (obfuscationGuard != -9621) {
          field_f = (String[]) null;
        }
        int var5 = -1;
        int var6 = -16777216;
        int var7 = 120;
        int var8 = 108 + verticalOffset;
        int var9 = 400;
        int var10 = 280;
        if (2 == ClientInputSnapshot.field_e) {
          var7 -= 10;
          var9 += 20;
        }
        if (ClientInputSnapshot.field_e == 3) {
          var9 += 20;
          var7 -= 10;
        }
        this.drawTiledPopupFrame(40 + var10, (byte) 86, var7 - 20, 40 + var9, var30, -20 + var8);
        String var11 = MenuCaptionState.field_a;
        if (AchievementSubmission.highscoreView == 1) {
          var11 = OpenGlRenderer.field_zc;
        }
        if (2 == AchievementSubmission.highscoreView) {
          var11 = TextHotspotBounds.field_l;
          String var12 = var11;
          String var12Lifetime3 = var11;
        }
        regionExit1: {
          this.drawCenteredPopupText(verticalOffset, (byte) -122, var11);
          if (!RadialSelectorWidget.isOfflineEntrySelected(true)) {
            if (null == PerlinNoiseGenerator.activeHighscoreQuery) {
              PerlinNoiseGenerator.activeHighscoreQuery = TextFieldValidator.requestHighscores((byte) 127, 3, 10, 1, OpenGlNormalMapGenerator.highscoreMode);
            }
            HighscoreQuery var13_ref_uc = PerlinNoiseGenerator.activeHighscoreQuery;
            if (var13_ref_uc.completed) {
              if (null != var13_ref_uc.namesByView) {
                var12Lifetime1 = IndexedSpriteState.field_g;
                String[] var14 = var13_ref_uc.namesByView[AchievementSubmission.highscoreView];
                int[] var35 = var13_ref_uc.valuesByView[AchievementSubmission.highscoreView];
                int var16 = ArchiveLoadingProgress.findSubmittedScoreRow(var13_ref_uc, (byte) 113, AchievementSubmission.highscoreView, SingleChildWidgetContainer.lastScoreSubmission);
                GameAudioAndFullscreenSupport.bigFontMetrics.measureTextWidth((byte) 94, "10. ");
                int var17 = verticalOffset + (AlphaWidgetContainer.gameFontMetrics.maxAscent + 140);
                int var18 = 310;
                var17 -= 20;
                int var19 = 128;
                int var20 = 512;
                int var21 = var5;
                PacketBuffer.gameFont.drawText(var21, -1, 20 + var19, SoundCache.field_f, 18731, var17);
                PacketBuffer.gameFont.drawCenteredText(101, var21, -1, var17, var18 + (var20 - 320) / 4, RendererTransform.field_a);
                PacketBuffer.gameFont.drawRightAlignedText(OpenGlVolumeTextureData.field_c, var21, -1, var20, var17, (byte) 92);
                var17 += 20;
                int var29 = 0;
                int var4Lifetime1 = var29;
                while (var29 < 10) {
                  int var19Lifetime1 = 128;
                  int var20Lifetime1 = 512;
                  if (var14[var29] != null) {
                    int var21Lifetime1 = -12046068;
                    int var22_int = var35[var29] / 100;
                    int var21Lifetime1Lifetime1 = -2250240;
                    int var23_int = var35[var29] % 100;
                    String var24 = var14[var29];
                    if (var16 == var29) {
                      var30.fillRectAlpha(16, var20Lifetime1 + (20 - var19Lifetime1), -12 + var17, obfuscationGuard ^ 13057, -7247318, var19Lifetime1 - 10);
                      var21Lifetime1Lifetime1 = -256;
                    }
                    PacketBuffer.gameFont.drawText(var5, var5, -1 + (20 + var19Lifetime1), var24, 18731, var17);
                    String var25 = var29 + 1 + ". ";
                    PacketBuffer.gameFont.drawText(var6, var6, 20 + var19Lifetime1, var24, obfuscationGuard ^ -27840, -1 + var17);
                    PacketBuffer.gameFont.drawText(var21Lifetime1Lifetime1, -1, var19Lifetime1 + 20, var24, obfuscationGuard + 28352, var17);
                    PacketBuffer.gameFont.drawRightAlignedText(var25, var5, var5, 20 + (var19Lifetime1 - 1), var17, (byte) 92);
                    PacketBuffer.gameFont.drawRightAlignedText(var25, var6, var6, var19Lifetime1 + 20, -1 + var17, (byte) 92);
                    PacketBuffer.gameFont.drawRightAlignedText(var25, var21Lifetime1Lifetime1, -1, 20 + var19Lifetime1, var17, (byte) 92);
                    String var26 = this.formatGroupedInteger(var22_int, true);
                    PacketBuffer.gameFont.drawRightAlignedText(var26, var5, var5, var20Lifetime1 - 1, var17, (byte) 92);
                    PacketBuffer.gameFont.drawRightAlignedText(var26, var6, var6, var20Lifetime1, var17 - 1, (byte) 92);
                    PacketBuffer.gameFont.drawRightAlignedText(var26, var21Lifetime1Lifetime1, -1, var20Lifetime1, var17, (byte) 92);
                    String var27 = Integer.toString(var23_int) + "%";
                    PacketBuffer.gameFont.drawCenteredText(121, var5, var5, var17, -1 + ((var19Lifetime1 + var20Lifetime1 >> 1) + 35), var27);
                    PacketBuffer.gameFont.drawCenteredText(obfuscationGuard ^ -9704, var6, var6, -1 + var17, (var19Lifetime1 + var20Lifetime1 >> 1) + 35, var27);
                    var12Lifetime1 = "";
                    PacketBuffer.gameFont.drawCenteredText(124, var21Lifetime1Lifetime1, -1, var17, 35 + (var19Lifetime1 + var20Lifetime1 >> 1), var27);
                  }
                  var17 += 20;
                  var29++;
                }
                if (FlightGameAndAccountPacketState.flightSession != null &&
                  !(FlightGameAndAccountPacketState.flightSession.finalScore <= 0) &&
                  var16 == -1) {
                  int var19Lifetime2 = 128;
                  int var20Lifetime2 = 512;
                  var30.fillRectAlpha(16, 20 + var20Lifetime2 - var19Lifetime2, var17 - 12, -5782, -7247318, var19Lifetime2 - 10);
                  int var21Lifetime2 = -256;
                  PacketBuffer.gameFont.drawText(var5, var5, 19 + var19Lifetime2, PasswordEmailWarningState.playerDisplayName, 18731, var17);
                  PacketBuffer.gameFont.drawText(var6, var6, 20 + var19Lifetime2, PasswordEmailWarningState.playerDisplayName, 18731, -1 + var17);
                  PacketBuffer.gameFont.drawText(var21Lifetime2, -1, 20 + var19Lifetime2, PasswordEmailWarningState.playerDisplayName, 18731, var17);
                  String var22 = this.formatGroupedInteger(FlightGameAndAccountPacketState.flightSession.finalScore, true);
                  PacketBuffer.gameFont.drawRightAlignedText(var22, var5, var5, -1 + var20Lifetime2, var17, (byte) 92);
                  PacketBuffer.gameFont.drawRightAlignedText(var22, var6, var6, var20Lifetime2, -1 + var17, (byte) 92);
                  PacketBuffer.gameFont.drawRightAlignedText(var22, var21Lifetime2, -1, var20Lifetime2, var17, (byte) 92);
                  String var23 = Integer.toString(FlightGameAndAccountPacketState.flightSession.finalAccuracyPercent) + "%";
                  PacketBuffer.gameFont.drawCenteredText(121, var5, var5, var17, -1 + (var20Lifetime2 + var19Lifetime2 >> 1) + 35, var23);
                  PacketBuffer.gameFont.drawCenteredText(obfuscationGuard + 9746, var6, var6, var17 - 1, 35 + (var19Lifetime2 + var20Lifetime2 >> 1), var23);
                  PacketBuffer.gameFont.drawCenteredText(111, var21Lifetime2, -1, var17, (var20Lifetime2 + var19Lifetime2 >> 1) + 35, var23);
                }
                break regionExit1;
              }
              var12Lifetime1 = MaskedPasswordFieldPainter.field_t;
            } else {
              var12Lifetime1 = QuickChatPhraseDefinition.field_r;
            }
          } else {
            var12Lifetime1 = IndexedSpriteState.field_g;
          }
        }
        int var13 = GameAudioAndFullscreenSupport.bigFontMetrics.maxAscent + (verticalOffset + 140 + 100);
        PacketBuffer.gameFont.drawCenteredText(117, var5, -1, var13, 320, var12Lifetime1);
        if (!RadialSelectorWidget.isOfflineEntrySelected(true)) {
          stackIn_39_0 = BoundedRandomAccessFile.field_f;
        } else {
          stackIn_39_0 = InstructionsAndAccountPromptText.field_c;
        }
        String var32 = stackIn_39_0;
        String var12Lifetime2 = var32;
        PacketBuffer.gameFont.drawCenteredText(113, var5, -1, 220 + verticalOffset - (-140 - AlphaWidgetContainer.gameFontMetrics.maxAscent), 320, var32);
    }

    private final boolean isItemEnabled(int itemIndex, byte obfuscationGuard) {
        if (this.screenId == 3) {
          if (0 == itemIndex &&
            0 == RichTextWidget.instructionPage) {
            return false;
          }
          if (itemIndex == 2 &&
            RichTextWidget.instructionPage == -1 + OpenGlShaderProgram.field_a.length) {
            return false;
          }
        }
        if (obfuscationGuard != -17) {
          return false;
        }
        if (this.screenId == 2) {
          if (!(2 > PasswordInstructionsAndReloadLabels.field_d)) {
            return true;
          }
          if ((itemIndex == 5 || itemIndex == 3) &&
            !MonotonicClientClock.field_a) {
            return false;
          }
        }
        return true;
    }

    final static java.awt.Container getActiveCanvasHost(byte param0) {
        if (null != OpenGlDisplayListBlock.field_d) {
          return (java.awt.Container) ((Object) OpenGlDisplayListBlock.field_d);
        }
        if (param0 < 126) {
          String var2 = (String) null;
          MenuScreen.compileOpenGlAssemblyProgram((byte) 67, -122, (OpenGlRenderer) null, (String) null);
        }
        return (java.awt.Container) ((Object) EditableTextField.getActiveApplet(118));
    }

    final void open(boolean pointerSelection, int obfuscationGuard) {
        int var3 = 0;
        if (this.screenId == 0 &&
          this.input.selectedIndex != -1) {
          var3 = this.input.selectedIndex;
        }
        if (obfuscationGuard != 1) {
          return;
        }
        if (this.screenId == 1 &&
          -1 != this.input.selectedIndex &&
          HardwareMeshRenderer.activeMenuId != -1) {
          var3 = this.input.selectedIndex;
        }
        if (this.screenId == 3) {
          var3 = 2;
        }
        this.input.resetSelection(pointerSelection, this.findItemAt(obfuscationGuard - 77, EndGameCaptionState.field_b, HardwareUnlitEffect.field_g), 0, var3);
        this.selectedAchievementId = -1;
    }

    private final void drawTiledPopupFrame(int param0, byte param1, int param2, int param3, GraphicsRenderer param4, int param5) {
        int var15 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          RenderStateStack var16 = HardwareVertexLayout.getRendererStateSnapshot(param4, true);
          var16.pushClip(param3 + (param2 - 5), 5 + param2, -5 + (param5 + param0), param5 + 5, -71);
          for (int var8 = 0; var8 < param0 - 10; var8 = var8 + FixedCapacityNodeCache.woodenTileSprite.getFullHeight()) {
            FixedCapacityNodeCache.woodenTileSprite.drawScaledPlain(param2 + 5, var8 + (param5 + 5), -10 + param3, FixedCapacityNodeCache.woodenTileSprite.getFullHeight());
          }
          var16.popRenderState(true);
          GraphicsRenderer var9 = param4;
          int var10 = param2;
          int var11 = param5;
          int var12 = param3;
          if (param1 != 86) {
            this.handleNavigationKey(-92);
          }
          int var13 = param0;
          RenderSprite[] var14 = AlternateNumericLoginCredentials.brassFrameSprites;
          ReflectionAndCountryListState.drawNineSliceFrame(var11, 0, var10, 1, 1, var12, var13, var9, (byte) 104, var14);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nk.G(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    private final void handleAction(boolean pointerSelection, int obfuscationGuard, int itemIndex) {
        int stackIn_128_2 = 0;
        int var6;
        int var7;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        int var4 = OpenGlBuffer.menuActions[this.screenId][itemIndex];
        if (this.input.isActivated((byte) 125)) {
          EditableTextField.createSoundPlayback((byte) -70, FixedPointNoiseVolumeGenerator.field_a);
        } else if (var4 != this.previousActionId) {
          this.previousActionId = var4;
          EditableTextField.createSoundPlayback((byte) -70, HuffmanDecodeTree.field_b);
        }
        if (obfuscationGuard != 3) {
          return;
        }
        {
          int var5 = var4;
          switch (var5) {
            case 0: {
                if (this.input.isActivated((byte) 84)) {
                  FlightGameAndAccountPacketState.flightSession.startGame(101, false);
                  Bullet.requestMenu((byte) -96, -1, pointerSelection);
                  TextLineMetrics.returnMenuId = this.screenId;
                }
              }
              break;

            case 1:
              if (this.input.isActivated((byte) 114)) {
                Bullet.requestMenu((byte) 33, -1, pointerSelection);
                FlightGameAndAccountPacketState.flightSession.resumeGame(-112);
                TextLineMetrics.returnMenuId = 0;
              }
              break;
            case 16:
              if (this.input.isActivated((byte) 120)) {
                Bullet.requestMenu((byte) -117, 0, pointerSelection);
                NativeResourceNodeBase.field_n = 0;
                DraggableWidgetContainer.field_D = 0;
                HardwareTextureCache.field_c.clear(268435455);
              }
              break;
            case 14:
              if (this.input.isActivated((byte) 127)) {
                Bullet.requestMenu((byte) 98, 4, pointerSelection);
                TextLineMetrics.returnMenuId = this.screenId;
              }
              break;
            case 3:
              if (this.input.isActivated((byte) 82)) {
                RichTextWidget.instructionPage = 0;
                Bullet.requestMenu((byte) -94, 3, pointerSelection);
                TextLineMetrics.returnMenuId = this.screenId;
              }
              break;
            case 6:
              if (this.input.isActivated((byte) 104)) {
                Bullet.requestMenu((byte) -80, TextLineMetrics.returnMenuId, pointerSelection);
              }
              break;
            case 12:
              if (this.input.isHomePressed(55)) {
                FixedFunctionOpenGlTexture.setSoundEffectVolume(0, (byte) -117);
                AppletCookieAndAudioGroupSupport.playRandomSoundEffect(OpenGlVolumeTextureData.field_b[3], 110);
              }
              if (this.input.isEndPressed(-99)) {
                FixedFunctionOpenGlTexture.setSoundEffectVolume(256, (byte) 59);
                AppletCookieAndAudioGroupSupport.playRandomSoundEffect(OpenGlVolumeTextureData.field_b[3], obfuscationGuard ^ -10);
              }
              if (this.input.isLeftPressed(-78)) {
                NativeResourceNodeBase.decreaseSoundEffectsVolume(obfuscationGuard - 14601);
                AppletCookieAndAudioGroupSupport.playRandomSoundEffect(OpenGlVolumeTextureData.field_b[3], 70);
              }
              if (this.input.isRightPressed((byte) -102)) {
                AccountRequestState.increaseSoundEffectsVolume((byte) -2);
                AppletCookieAndAudioGroupSupport.playRandomSoundEffect(OpenGlVolumeTextureData.field_b[3], -126);
              }
              if (this.input.isPointerHeld((byte) 98)) {
                var5 = 137 + FullscreenStatusDialog.field_K;
                var6 = (this.getItemLeft(itemIndex, obfuscationGuard + 197) + this.getItemRight(obfuscationGuard + 121, itemIndex) - var5 >> 1) + FullscreenStatusDialog.field_K + 8;
                var7 = EndGameCaptionState.field_b - var6 << 1;
                if (var7 <= 0) {
                  FixedFunctionOpenGlTexture.setSoundEffectVolume(0, (byte) 70);
                } else if (256 <= var7) {
                  FixedFunctionOpenGlTexture.setSoundEffectVolume(256, (byte) -114);
                } else {
                  FixedFunctionOpenGlTexture.setSoundEffectVolume(var7, (byte) -123);
                }
                if (!(this.soundPreviewCooldown > 0)) {
                  AppletCookieAndAudioGroupSupport.playRandomSoundEffect(OpenGlVolumeTextureData.field_b[3], 81);
                  this.soundPreviewCooldown = 10;
                }
              }
              break;
            case 13:
              if (this.input.isHomePressed(obfuscationGuard + 50)) {
                LoginIdentifierAndAudioState.setMusicVolume((byte) 43, 0);
              }
              if (this.input.isEndPressed(-39)) {
                LoginIdentifierAndAudioState.setMusicVolume((byte) 43, 256);
              }
              if (this.input.isLeftPressed(obfuscationGuard - 11)) {
                ToggleBoxPainter.decreaseMusicVolume(100);
              }
              if (this.input.isRightPressed((byte) -102)) {
                OpenGlNormalCubeMapEffect.increaseMusicVolume((byte) -118);
              }
              if (this.input.isPointerHeld((byte) 119)) {
                var5 = 128 + FullscreenStatusDialog.field_K + 9;
                var6 = (-var5 + this.getItemLeft(itemIndex, 200) + this.getItemRight(obfuscationGuard ^ 124, itemIndex) >> 1) - (-FullscreenStatusDialog.field_K - 8);
                var7 = EndGameCaptionState.field_b - var6 << 1;
                if (var7 <= 0) {
                  LoginIdentifierAndAudioState.setMusicVolume((byte) 43, 0);
                } else if (var7 < 256) {
                  LoginIdentifierAndAudioState.setMusicVolume((byte) 43, var7);
                } else {
                  LoginIdentifierAndAudioState.setMusicVolume((byte) 43, 256);
                }
              }
              break;
            case 4:
              if (!this.input.isActivated((byte) 126)) {
                break;
              }
              if (CheckboxPainter.field_a != null) {
                FullscreenFocusNoticeAndAudioState.exitFullscreen(-32546);
                break;
              }
              PerlinNoiseGenerator.updateFullscreenDisplayMode((byte) -103, pointerSelection);
              break;
            case 8:
              if (!this.input.isActivated((byte) 124)) {
                break;
              }
              AchievementSubmission.highscoreView = 0;
              break;
            case 9:
              if (!this.input.isActivated((byte) 88)) {
                break;
              }
              AchievementSubmission.highscoreView = 1;
              break;
            case 10:
              if (!this.input.isActivated((byte) 87)) {
                break;
              }
              AchievementSubmission.highscoreView = 2;
              break;
            case 15:
              if (this.input.isActivated((byte) 97)) {
                if (this.screenId != 4 &&
                  this.screenId != 2) {
                  if (this.screenId != 6) {
                    break;
                  }
                  int stackIn_127_0 = obfuscationGuard + 25365;
                  int stackIn_127_1 = 6;
                  stackIn_128_2 = (0 == NativeResourceNodeBase.field_n) ? (2) : (5);
                  TextureCoordinateGenerationMode.startOverlayTransition(stackIn_127_0, stackIn_127_1, stackIn_128_2);
                  break;
                }
                TextureCoordinateGenerationMode.startOverlayTransition(25368, this.screenId, this.screenId);
              }
              break;
            case 11:
              if (!this.input.isActivated((byte) 113)) {
                break;
              }
              if (CheckboxPainter.field_a != null) {
                FullscreenFocusNoticeAndAudioState.exitFullscreen(-32546);
              }
              AppletSessionCookieAndExit.openQuitPage((byte) -56, EditableTextField.getActiveApplet(obfuscationGuard + 106));
              break;
            case 20:
              if (!this.input.isActivated((byte) 106)) {
                break;
              }
              PerlinNoiseGenerator.activeHighscoreQuery = null;
              OpenGlNormalMapGenerator.highscoreMode = 1;
              break;
            default:
              break;
            case 21:
              if (this.input.isActivated((byte) 110)) {
                OpenGlNormalMapGenerator.highscoreMode = 0;
                PerlinNoiseGenerator.activeHighscoreQuery = null;
              }
              break;
            case 17:
              if (this.input.isActivated((byte) 112) &&
                this.isItemEnabled(itemIndex, (byte) -17)) {
                RichTextWidget.instructionPage = RichTextWidget.instructionPage + 1;
                if (this.isItemEnabled(itemIndex, (byte) -17)) {
                  break;
                }
                this.input.selectedIndex = 0;
              }
              break;
            case 18:
              if (this.input.isActivated((byte) 101)) {
                if (!this.isItemEnabled(itemIndex, (byte) -17)) {
                  break;
                }
                RichTextWidget.instructionPage = RichTextWidget.instructionPage - 1;
                if (!this.isItemEnabled(itemIndex, (byte) -17)) {
                  this.input.selectedIndex = 2;
                }
              }
              break;
            case 7:
              if (this.input.isActivated((byte) 82)) {
                FlightGameAndAccountPacketState.flightSession.finishGame(pointerSelection, false, 100);
              }
              break;
            case 2:
              if (this.input.isActivated((byte) 98)) {
                Bullet.requestMenu((byte) 90, 2, pointerSelection);
              }
              break;
            case 5:
              if (this.input.isActivated((byte) 86)) {
                Bullet.requestMenu((byte) 115, 0, pointerSelection);
              }
              break;
            case 22:
              if (this.input.isActivated((byte) 81)) {
                Bullet.requestMenu((byte) 122, 7, pointerSelection);
                TextLineMetrics.returnMenuId = 0;
              }
              break;
            case 19:
              if (this.input.isActivated((byte) 104)) {
                FlightGameAndAccountPacketState.flightSession.startGame(61, true);
                Bullet.requestMenu((byte) 78, -1, pointerSelection);
                TextLineMetrics.returnMenuId = this.screenId;
              }
              break;
          }
        }
    }

    private final int getItemLeft(int itemIndex, int obfuscationGuard) {
        if (obfuscationGuard != 200) {
          int discarded$1 = this.getItemHeight(false, -104);
        }
        if (this.screenId == 2 &&
          !RadialSelectorWidget.isOfflineEntrySelected(true)) {
          return MusicAndSampleBankState.menuLeft[this.screenId] + 200 * (itemIndex % 3);
        }
        if (this.screenId == 2 &&
          RadialSelectorWidget.isOfflineEntrySelected(true)) {
          return MusicAndSampleBankState.menuLeft[this.screenId] - 100;
        }
        if (this.screenId == 3) {
          return 200 * itemIndex + 20;
        }
        if (this.screenId != 4 &&
          5 != this.screenId) {
          return MusicAndSampleBankState.menuLeft[this.screenId];
        }
        return 120;
    }

    private final void drawHorizontalPanelBorder(int param0, int param1, GraphicsRenderer param2, boolean param3, int param4, int param5) {
        String stackIn_13_2 = null;
        int var9 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param5 != 24063) {
            return;
          }
          SoftCacheReference.brassButtonSprites[0].draw(param1, param4);
          SoftCacheReference.brassButtonSprites[2].draw(-SoftCacheReference.brassButtonSprites[2].getFullWidth() + (param0 + param1), param4);
          RenderStateStack var11 = HardwareVertexLayout.getRendererStateSnapshot(param2, true);
          RenderStateStack var12 = var11;
          int var8 = param0 + param1 - SoftCacheReference.brassButtonSprites[2].getFullWidth();
          param1 = param1 + SoftCacheReference.brassButtonSprites[0].getFullWidth();
          var12.pushClip(var8, param1, param4 + SoftCacheReference.brassButtonSprites[2].getFullHeight(), param4, 102);
          while (var8 > param1) {
            SoftCacheReference.brassButtonSprites[1].draw(param1, param4);
            param1 = param1 + SoftCacheReference.brassButtonSprites[1].getFullWidth();
          }
          var12.popRenderState(true);
          SocketConnector.levelRingSprites[21].drawScaledPlain(param1 + 3, 9 + param4, 16, 16);
          SocketConnector.levelRingSprites[21].drawScaledPlain(-param0 + (20 + param1), 9 + param4, 16, 16);
          HighscoreQuery.powerBulbSprites[0].drawScaledPlain(param1 + 3, 9 + param4, 16, 16);
          HighscoreQuery.powerBulbSprites[0].drawScaledPlain(-param0 + param1 + 20, 9 + param4, 16, 16);
          if (param3) {
            HighscoreQuery.powerBulbSprites[1].drawBlended(-15 + param1, -12 + param4, 1, 0, 2);
            HighscoreQuery.powerBulbSprites[1].drawBlended(-param0 + param1 + 1, -12 + param4, 1, 0, 2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_12_0 = var7;
          StringBuilder stackIn_12_1 = new StringBuilder().append("nk.AA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void advanceMenu(int obfuscationGuard) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (LoginIdentifierInput.field_f < 100) {
          LoginIdentifierInput.field_f = LoginIdentifierInput.field_f + 1;
        }
        if (this.soundPreviewCooldown > 0) {
          this.soundPreviewCooldown = this.soundPreviewCooldown - 1;
        }
        while (NameSuggestionsPanel.pollKeyboardEvent((byte) -126)) {
          if (OpenGlAnimatedTextureProgramEffect.lastKeyCode == 50 &&
            FramePresentationException.heldKeys[81] &&
            PasswordInstructionsAndReloadLabels.field_d >= 2) {
            RendererStateSnapshot.field_b = RendererStateSnapshot.field_b ^ true;
          }
          if (OpenGlAnimatedTextureProgramEffect.lastKeyCode != 13) {
            this.handleNavigationKey(obfuscationGuard + 29185);
            if (this.input.selectedIndex == -1) {
              continue;
            }
            this.handleAction(false, 3, this.input.selectedIndex);
            continue;
          }
          if (1 == this.screenId) {
            Bullet.requestMenu((byte) -126, -1, false);
            FlightGameAndAccountPacketState.flightSession.resumeGame(obfuscationGuard ^ 24995);
            TextLineMetrics.returnMenuId = 0;
            continue;
          }
          if (this.screenId == 6) {
            continue;
          }
          Bullet.requestMenu((byte) 37, TextLineMetrics.returnMenuId, false);
        }
        if (obfuscationGuard != -25039) {
          this.pendingClickX = 31;
        }
        this.input.updatePointer(this.findItemAt(-66, PasswordInstructionsAndReloadLabels.field_c, AppletCookieAndAudioGroupSupport.field_a), this.findItemAt(obfuscationGuard + 24945, EndGameCaptionState.field_b, HardwareUnlitEffect.field_g), -24702);
        if (this.input.selectedIndex != -1) {
          this.handleAction(true, 3, this.input.selectedIndex);
        }
        if (OpenGlShaderObject.pressedMouseButton != 0) {
          this.pendingClickX = PasswordInstructionsAndReloadLabels.field_c;
          this.pendingClickY = AppletCookieAndAudioGroupSupport.field_a;
        }
    }

    private final int getItemHeight(boolean obfuscationGuard, int itemIndex) {
        if (!obfuscationGuard) {
          return 39;
        }
        return 30;
    }

    final static WidgetMenuEntryAndDisplayState compileOpenGlAssemblyProgram(byte param0, int param1, OpenGlRenderer param2, String param3) {
        String stackIn_10_2 = null;
        String stackIn_13_2 = null;
        try {
          int var4_int = jaggl.OpenGL.glGenProgramARB();
          jaggl.OpenGL.glBindProgramARB(param1, var4_int);
          jaggl.OpenGL.glProgramStringARB(param1, 34933, param3);
          jaggl.OpenGL.glGetIntegerv(34379, OpenGlRectangleTexture.field_m, 0);
          if (param0 <= 22) {
            MenuScreen.showGameOverlay((byte) -82, 1, false);
          }
          if (OpenGlRectangleTexture.field_m[0] == -1) {
            jaggl.OpenGL.glBindProgramARB(param1, 0);
            WidgetMenuEntryAndDisplayState stackIn_6_0 = new WidgetMenuEntryAndDisplayState(param2, param1, var4_int);
            return stackIn_6_0;
          }
          jaggl.OpenGL.glBindProgramARB(param1, 0);
          Object stackIn_4_0 = null;
          return (WidgetMenuEntryAndDisplayState) (stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var4;
          StringBuilder stackIn_9_1 = new StringBuilder().append("nk.R(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          StringBuilder stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void decodeMenuResources(byte obfuscationGuard, ResourceArchive spriteArchive, ResourceArchive fontMetricsArchive) {
        try {
          ClientConnectionAndThemeState.field_a = MouseWheelInput.loadRgbSpriteFramesByName((byte) 3, spriteArchive, "", "frame");
          ResizableModalDialog.field_F = MouseWheelInput.loadRgbSpriteFramesByName((byte) 3, spriteArchive, "", "button_raised");
          DualLinkNode.field_h = MouseWheelInput.loadRgbSpriteFramesByName((byte) 3, spriteArchive, "", "button_frame");
          RenderStateStack.menuBitmapFont = (BitmapFont) ((Object) HighscoreNameEntry.loadNamedMonochromeFont(spriteArchive, "b12", "", fontMetricsArchive, obfuscationGuard ^ -48));
          if (obfuscationGuard != -56) {
            field_g = (IntrusiveDeque) null;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nk.S(" + obfuscationGuard + ',' + (spriteArchive != null ? "{...}" : "null") + ',' + (fontMetricsArchive != null ? "{...}" : "null") + ')');
        }
    }

    private final void drawTintedPopupFrame(int param0, GraphicsRenderer param1, int param2, int param3, int param4, int param5, int param6) {
        int var17 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          RenderStateStack var18 = HardwareVertexLayout.getRendererStateSnapshot(param1, true);
          var18.pushClip(-5 + (param3 + param2), 5 + param2, param5 + param4 - 5, param4 + 5, -21);
          for (int var9 = 0; param5 - 10 > var9; var9 = var9 + FixedCapacityNodeCache.woodenTileSprite.getFullHeight()) {
            FixedCapacityNodeCache.woodenTileSprite.drawScaled(5 + param2, param4 + var9 + 5, -10 + param3, FixedCapacityNodeCache.woodenTileSprite.getFullHeight(), 2, param6, 0);
          }
          var18.popRenderState(true);
          GraphicsRenderer var10 = param1;
          int var11 = param2;
          int var12 = param4;
          int var13 = param3;
          int var14 = param5;
          int var16 = -25 % ((-20 - param0) / 40);
          RenderSprite[] var15 = AlternateNumericLoginCredentials.brassFrameSprites;
          ReflectionAndCountryListState.drawNineSliceFrame(var12, 0, var11, 1, 1, var13, var14, var10, (byte) 98, var15);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nk.W(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final void drawMenu(int verticalOffset, GraphicsRenderer renderer, int obfuscationGuard) {
        Object stackIn_55_0;
        boolean stackIn_55_4;
        String stackIn_63_2 = null;
        int var10 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var4_int = 25;
          int var5 = 12;
          if (this.screenId == 0 ||
            1 == this.screenId ||
            this.screenId == 7) {
            this.drawTiledPopupFrame(ProgressMessageDialog.menuRowSpacing[this.screenId] * OpenGlBuffer.menuActions[this.screenId].length + 2 * var5, (byte) 86, -var4_int + MusicAndSampleBankState.menuLeft[this.screenId], ClientException.menuRight[this.screenId] - (MusicAndSampleBankState.menuLeft[this.screenId] - var4_int * 2), renderer, OpenGlAnimatedTextureProgramEffect.menuTop[this.screenId] + (-var5 + verticalOffset));
          }
          boolean stackIn_9_0 = !(PasswordInstructionsAndReloadLabels.field_d < 2);
          boolean var6 = stackIn_9_0;
          if (obfuscationGuard != -4) {
            this.pendingClickY = -36;
          }
          if (this.screenId == 1) {
            this.drawCenteredPopupText(verticalOffset, (byte) 81, CommonUiAssetLoader.field_c);
          } else if (this.screenId == 7) {
            this.drawCenteredPopupText(verticalOffset, (byte) -89, OpenGlWaterReflectionEffect.field_m);
          } else if (this.screenId == 2) {
            this.drawHighscores(-9621, verticalOffset);
          } else if (this.screenId == 3) {
            this.drawInstructions(197427713, verticalOffset);
          } else if (this.screenId == 4) {
            this.drawAchievements(false, verticalOffset, obfuscationGuard - 123);
          } else if (this.screenId == 5) {
            this.drawAchievements(true, verticalOffset, obfuscationGuard - 120);
          } else if (this.screenId == 6) {
            OpenGlAnimatedTextureProgramEffect.menuTop[this.screenId] = 230;
            int var7 = verticalOffset - 40 + (GameAudioAndFullscreenSupport.bigFontMetrics.maxAscent + 200);
            int var8 = 255;
            int var9 = GameAudioAndFullscreenSupport.bigFontMetrics.maxDescent + GameAudioAndFullscreenSupport.bigFontMetrics.field_a + 4;
            PacketBuffer.gameFont.drawCenteredText(112, var8 << 24 | 16777215, -1, var7, 320, FixedPointNoiseVolumeGenerator.field_i);
            RendererBitmapFont stackIn_23_0 = PacketBuffer.gameFont;
            int stackIn_23_1 = 126;
            int stackIn_23_2 = var8 << 24 | 16777215;
            int stackIn_23_3 = -1;
            int stackIn_23_4 = var7 + var9;
            int stackIn_23_5 = 320;
            boolean stackIn_24_6 = (NativeResourceNodeBase.field_n != 0);
            boolean stackIn_26_7 = true;
            boolean stackIn_27_8 = (0 != TextureProviderBase.score);
            ((RendererBitmapFont) (Object) stackIn_23_0).drawCenteredText(stackIn_23_1, stackIn_23_2, stackIn_23_3, stackIn_23_4, stackIn_23_5, BlendFactorAndModelDecodeSupport.getUnsavedResultsDiscardPrompt(stackIn_24_6, stackIn_26_7, stackIn_27_8, false));
            RendererBitmapFont stackIn_29_0 = PacketBuffer.gameFont;
            int stackIn_29_1 = obfuscationGuard + 121;
            int stackIn_29_2 = 16777215 | var8 << 24;
            int stackIn_29_3 = -1;
            int stackIn_29_4 = 30 + var7 + var9 * 5;
            int stackIn_29_5 = 320;
            boolean stackIn_30_6 = (NativeResourceNodeBase.field_n != 0);
            int stackIn_32_7 = 121;
            boolean stackIn_33_8 = (TextureProviderBase.score != 0);
            ((RendererBitmapFont) (Object) stackIn_29_0).drawCenteredText(stackIn_29_1, stackIn_29_2, stackIn_29_3, stackIn_29_4, stackIn_29_5, OpenGlFoamWaterReflectionEffect.getAlternativeButtonPromptPrefixWithIntGuard(stackIn_30_6, stackIn_32_7, stackIn_33_8, false));
            RendererBitmapFont stackIn_35_0 = PacketBuffer.gameFont;
            int stackIn_35_1 = 119;
            int stackIn_35_2 = 16777215 | var8 << 24;
            int stackIn_35_3 = -1;
            int stackIn_35_4 = 60 + (var9 * 8 + var7);
            int stackIn_35_5 = 320;
            int stackIn_35_6 = -93;
            boolean stackIn_36_7 = (NativeResourceNodeBase.field_n != 0);
            boolean stackIn_39_8 = (TextureProviderBase.score != 0);
            ((RendererBitmapFont) (Object) stackIn_35_0).drawCenteredText(stackIn_35_1, stackIn_35_2, stackIn_35_3, stackIn_35_4, stackIn_35_5, ReflectionCheckQueueAndPalette.getDiscardResultsPromptSuffixWithIntGuard(stackIn_35_6, stackIn_36_7, stackIn_39_8, false));
          }
          if (!var6 ||
            !FramePresentationException.heldKeys[70] &&
            !FramePresentationException.heldKeys[69]) {
            for (int var7Lifetime1 = 0; this.input.itemCount > var7Lifetime1; var7Lifetime1++) {
              if (this.isItemEnabled(var7Lifetime1, (byte) -17)) {
                Object stackIn_54_0 = this;
                int stackIn_54_1 = verticalOffset;
                int stackIn_54_2 = var7Lifetime1;
                int stackIn_54_3 = 4;
                if (var7Lifetime1 != this.input.selectedIndex) {
                  stackIn_55_0 = this;
                  stackIn_55_4 = false;
                } else {
                  stackIn_55_0 = this;
                  stackIn_55_4 = true;
                }
                this.drawItem(stackIn_54_1, stackIn_54_2, stackIn_54_3, stackIn_55_4, renderer);
              }
            }
          }
          if (this.screenId == 0) {
            AccountNameAvailabilityValidator.titleImage.draw(44, 30 + verticalOffset);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_62_0 = var4;
          StringBuilder stackIn_62_1 = new StringBuilder().append("nk.D(").append(verticalOffset).append(',');
          if (renderer == null) {
            stackIn_63_2 = "null";
          } else {
            stackIn_63_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_62_0), ((StringBuilder) (Object) stackIn_62_1).append(stackIn_63_2).append(',').append(obfuscationGuard).append(')').toString());
        }
    }

    private final void drawAchievements(boolean alternateView, int verticalOffset, int obfuscationGuard) {
        int stackIn_7_0 = 0;
        RenderSprite var19_ref_pa;
        int var23 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (obfuscationGuard >= -121) {
          GraphicsRenderer var24 = (GraphicsRenderer) null;
          this.drawItem(-106, 49, 71, false, (GraphicsRenderer) null);
        }
        GraphicsRenderer var25 = FlightSession.rendererManager.getActiveRenderer((byte) 84);
        int var5 = -1;
        int var6 = 0;
        int var7 = 50;
        int var8 = verticalOffset + 108;
        int var9 = 540;
        int var10 = 312;
        this.drawTiledPopupFrame(var10, (byte) 86, var7, var9, var25, var8);
        String var11 = OpenGlIndexBuffer.field_p;
        if (alternateView) {
          var11 = NumericLoginCredentials.field_d;
        }
        this.drawCenteredPopupText(verticalOffset, (byte) 75, var11);
        boolean[] var12 = new boolean[]{false, false, false, false, false, false, false, false, false};
        boolean[] var13 = new boolean[]{false, false, false, false, false, false, true, true, true};
        boolean[] var14 = new boolean[]{false, false, false, false, false, false, true, true, true};
        int var7Lifetime1 = 75;
        int var15 = verticalOffset + 127;
        if (!alternateView) {
          stackIn_7_0 = DraggableWidgetContainer.field_D;
        } else {
          stackIn_7_0 = NativeResourceNodeBase.field_n;
        }
        int var16 = stackIn_7_0;
        int var17 = -1;
        for (int var18 = 0; -1 + SoftwareFramebuffer.field_a.length > var18; var18++) {
          regionExit1: {
            Object var19_ref = null;
            if ((var16 & 1 << var18) != 0) {
              var19_ref_pa = GlyphMask.achievementSprites[var18];
            } else {
              if (alternateView) {
                break regionExit1;
              }
              if (var14[var18]) {
                break regionExit1;
              }
              if (SimpleDisplayAndRendererFeatureState.field_a <= 0 &&
                var12[var18]) {
                var19_ref_pa = ClientUpdateNoticeState.lockedSprite;
              } else {
                var19_ref_pa = InstrumentEnvelope.unachievedSprite;
              }
            }
            int var20 = var7Lifetime1;
            int var21 = var15;
            if (var20 <= EndGameCaptionState.field_b &&
              var20 + 48 >= EndGameCaptionState.field_b &&
              HardwareUnlitEffect.field_g >= var21 &&
              HardwareUnlitEffect.field_g <= var21 + 48) {
              HighscoreQuery.powerBulbSprites[1].drawScaled(-28 + var20, var21 - 30, 108, 108, 0, 2004318071, 2);
              var17 = var18;
            }
            if (this.selectedAchievementId == var18) {
              HighscoreQuery.powerBulbSprites[1].drawScaled(-28 + var20, -30 + var21, 108, 108, 1, 0, 2);
            }
            var19_ref_pa.drawScaled(var20, var21, 48, 48, 0, var5, 1);
            if (this.pendingClickX >= var20 &&
              this.pendingClickX <= 48 + var20 &&
              var21 <= this.pendingClickY &&
              var21 + 48 >= this.pendingClickY) {
              this.pendingClickX = -1;
              if (this.selectedAchievementId != var18) {
                this.selectedAchievementId = var18;
              } else {
                this.selectedAchievementId = -1;
              }
            }
            if (!var14[var18]) {
              var7Lifetime1 += 55;
            } else if ((1 << var18 & var16) != 0) {
              var7Lifetime1 += 55;
            }
          }
        }
        if (verticalOffset != 0) {
          var17 = -1;
        }
        if (0 <= this.selectedAchievementId) {
          var17 = this.selectedAchievementId;
        }
        if (-1 == var17) {
          int var18Lifetime1 = verticalOffset + 264;
          PacketBuffer.gameFont.drawCenteredText(96, var5, -1, var18Lifetime1, 320, FramedTextFieldPainter.field_q);
          PacketBuffer.gameFont.drawCenteredText(126, var5, -1, var18Lifetime1 + (GameAudioAndFullscreenSupport.bigFontMetrics.maxAscent * 3 >> 1), 320, ViewportSizingController.field_g);
          if (RadialSelectorWidget.isOfflineEntrySelected(true)) {
            PacketBuffer.gameFont.drawCenteredText(112, var5, -1, var18Lifetime1 + 6 * GameAudioAndFullscreenSupport.bigFontMetrics.maxAscent, 320, InstructionsAndAccountPromptText.field_c);
          }
        } else {
          int var7Lifetime2 = 470;
          int var15Lifetime1 = verticalOffset + 220;
          PacketBuffer.gameFont.drawCenteredText(101, -5622785, -16777216, var15Lifetime1, var7Lifetime2, OpenGlDynamicVertexResources.field_c);
          var15Lifetime1 += 24;
          String var18_ref_String = Integer.toString(100 * LegacyOpenGlWaterTextureBank.field_f[var17]);
          if (var13[var17] &&
            (1 << var17 & var16) == 0) {
            var18_ref_String = PasswordValidator.field_g;
          }
          PacketBuffer.gameFont.drawCenteredText(124, var5, var6, var15Lifetime1, var7Lifetime2, var18_ref_String);
          int var15Lifetime1Lifetime1 = 280 + verticalOffset;
          int var7Lifetime2Lifetime1 = 470;
          PacketBuffer.gameFont.drawCenteredText(127, -5622785, -16777216, var15Lifetime1Lifetime1, var7Lifetime2Lifetime1, OpenGlWaterReflectionEffect.field_e);
          if (var13[var17] &&
            0 == (1 << var17 & var16)) {
            var15Lifetime1Lifetime1 += 32;
            PacketBuffer.gameFont.drawCenteredText(111, -1, -16777216, var15Lifetime1Lifetime1, var7Lifetime2Lifetime1, var18_ref_String);
          } else {
            var7Lifetime2Lifetime1 = var7Lifetime2Lifetime1 - ((LegacyOpenGlWaterTextureBank.field_f[var17] - 1) * RidgedNoiseVolume.coinSprite.getFullWidth() / 6 + RidgedNoiseVolume.coinSprite.getFullWidth() / 2 >> 2);
            for (int var19 = 0; LegacyOpenGlWaterTextureBank.field_f[var17] > var19; var19++) {
              RidgedNoiseVolume.coinSprite.drawScaledPlain(var7Lifetime2Lifetime1, 12 + var15Lifetime1Lifetime1, 32, 32);
              var7Lifetime2Lifetime1 = var7Lifetime2Lifetime1 + (RidgedNoiseVolume.coinSprite.getFullWidth() / 3 >> 2);
            }
          }
          boolean stackIn_65_0 = !(0 == (var16 & 1 << var17));
          boolean var19Lifetime1 = stackIn_65_0;
          int var7Lifetime2Lifetime2 = 170;
          int var15Lifetime1Lifetime2 = 220 + verticalOffset;
          if (var19Lifetime1) {
            PacketBuffer.gameFont.drawCenteredText(111, -14483644, var6, var15Lifetime1Lifetime2, var7Lifetime2Lifetime2, RenderEffect.field_d);
          } else {
            PacketBuffer.gameFont.drawCenteredText(114, -56764, var6, var15Lifetime1Lifetime2, var7Lifetime2Lifetime2, SocketConnector.field_b);
          }
          int var20Lifetime1 = 160;
          String var18_ref_StringLifetime1 = AchievementDescriptionsAndLogoMeshes.field_b[var17];
          var15Lifetime1Lifetime2 += 10;
          if (var13[var17] &&
            (var16 & 1 << var17) == 0) {
            var18_ref_StringLifetime1 = NodeHashTableIterator.field_c;
          }
          PacketBuffer.gameFont.drawParagraph(0, -(var20Lifetime1 / 2) + var7Lifetime2Lifetime2, var5, true, var6, 1, 8 + var15Lifetime1Lifetime2, AlphaWidgetContainer.gameFontMetrics.maxAscent, 0, (RenderSprite[]) null, (GlyphMask) null, 0, (int[]) null, var20Lifetime1, 480, var18_ref_StringLifetime1);
          int var7Lifetime2Lifetime3 = 320;
          int var15Lifetime1Lifetime3 = 350 + verticalOffset;
          PacketBuffer.gameFont.drawCenteredText(118, var5, var6, var15Lifetime1Lifetime3, var7Lifetime2Lifetime3, SoftwareFramebuffer.field_a[var17]);
          int var21Lifetime1 = verticalOffset + 200;
          if (var19Lifetime1) {
            GlyphMask.achievementSprites[var17].drawBlended(256, var21Lifetime1, 0, var5, 1);
          } else if (SimpleDisplayAndRendererFeatureState.field_a <= 0 &&
            var12[var17]) {
            ClientUpdateNoticeState.lockedSprite.drawBlended(256, var21Lifetime1, 0, var5, 1);
          } else {
            InstrumentEnvelope.unachievedSprite.drawBlended(256, var21Lifetime1, 0, var5, 1);
          }
          int var22 = 360 + verticalOffset;
          if (RadialSelectorWidget.isOfflineEntrySelected(true) ||
            alternateView) {
            var22 -= 20;
          }
          PacketBuffer.gameFont.drawCenteredText(123, var5, -1, var22 + (GameAudioAndFullscreenSupport.bigFontMetrics.maxAscent * 3 >> 1), 320, ViewportSizingController.field_g);
        }
    }

    final static int getInterfaceLoadingPercent(byte param0) {
        if (SectorCacheStore.field_c < 2) {
          return 0;
        }
        if (param0 != 68) {
          return 56;
        }
        if (0 != ClientInputSnapshot.field_e) {
          if (OpenGlAnimatedDepthTextureEffect.field_h != null) {
            if (!OpenGlAnimatedDepthTextureEffect.field_h.ensureIndexLoaded((byte) -105)) {
              return 14;
            }
            if (!OpenGlAnimatedDepthTextureEffect.field_h.hasGroupName("", param0 - 168)) {
              return 29;
            }
            if (!OpenGlAnimatedDepthTextureEffect.field_h.tryLoadGroupByName("", -14012)) {
              return 29;
            }
          }
          if (!CommonUiArchiveAndFontState.field_a.ensureIndexLoaded((byte) 83)) {
            return 43;
          }
          if (!CommonUiArchiveAndFontState.field_a.tryLoadGroupByName("commonui", param0 - 14080)) {
            return 57;
          }
          if (!CommonUiArchiveAndFullscreenState.field_b.ensureIndexLoaded((byte) 89)) {
            return 71;
          }
          if (!CommonUiArchiveAndFullscreenState.field_b.tryLoadGroupByName("commonui", -14012)) {
            return 80;
          }
          if (!HardwareUnlitEffect.field_f.ensureIndexLoaded((byte) -13)) {
            return 82;
          }
          if (!HardwareUnlitEffect.field_f.tryLoadAllGroups(param0 - 68)) {
            return 86;
          }
        } else {
          if (!CommonUiArchiveAndFontState.field_a.ensureIndexLoaded((byte) 82)) {
            return 20;
          }
          if (!CommonUiArchiveAndFontState.field_a.tryLoadGroupByName("commonui", -14012)) {
            return 40;
          }
          if (!CommonUiArchiveAndFullscreenState.field_b.ensureIndexLoaded((byte) 93)) {
            return 50;
          }
          if (!CommonUiArchiveAndFullscreenState.field_b.tryLoadGroupByName("commonui", param0 - 14080)) {
            return 60;
          }
          if (!HardwareUnlitEffect.field_f.ensureIndexLoaded((byte) -63)) {
            return 70;
          }
          if (!HardwareUnlitEffect.field_f.tryLoadAllGroups(0)) {
            return 80;
          }
        }
        return 100;
    }

    private final void drawInstructions(int obfuscationGuard, int verticalOffset) {
        int stackIn_20_4;
        int var15 = AceOfSkies.obfuscationControl ? 1 : 0;
        GraphicsRenderer var16 = FlightSession.rendererManager.getActiveRenderer((byte) 77);
        int var4 = -1;
        int var5 = 50;
        int var6 = 90 + verticalOffset;
        int var7 = 540;
        if (obfuscationGuard != 197427713) {
          this.previousActionId = 4;
        }
        int var8 = 284;
        this.drawTiledPopupFrame(40 + var8, (byte) 86, -20 + var5, var7 + 40, var16, var6 - 20);
        this.drawCenteredPopupText(verticalOffset, (byte) 76, InstructionsAndAccountPromptText.field_b);
        int var9 = 20;
        String[] var10 = new String[50];
        int[] var18 = new int[SoftwareDepthBuffer.keySprites.length];
        int[] var17 = var18;
        int[] var11 = var17;
        for (int var12_int = 0; var12_int < SoftwareDepthBuffer.keySprites.length; var12_int++) {
          var18[var12_int] = 10;
        }
        int[] var12 = new int[50];
        for (int var13 = 0; var13 < 50; var13++) {
          var12[var13] = -24 + var7;
          if (RichTextWidget.instructionPage == 5) {
            var12[var13] = var12[var13] - 64;
          }
        }
        int var13Lifetime1 = AlphaWidgetContainer.gameFontMetrics.wrapText(-102, SoftwareDepthBuffer.keySprites, var12, var10, TextSubstitutionAndClockState.substituteIndexedPlaceholders(OpenGlShaderProgram.field_a[RichTextWidget.instructionPage], 120, new String[]{"          "}));
        for (int var14 = 0; var14 < var13Lifetime1; var14++) {
          if (!var10[var14].startsWith("<b>")) {
            RendererBitmapFont stackIn_19_0 = PacketBuffer.gameFont;
            int stackIn_19_1 = var4;
            int stackIn_19_2 = 0;
            RenderSprite[] stackIn_19_3 = SoftwareDepthBuffer.keySprites;
            stackIn_20_4 = (RichTextWidget.instructionPage != 5) ? (0) : (64);
            ((RendererBitmapFont) (Object) stackIn_19_0).drawTextWithImages(stackIn_19_1, stackIn_19_2, stackIn_19_3, stackIn_20_4 + (12 + var5), 0, var10[var14], var6 + var8 / 2 + var9 * (var14 - var13Lifetime1 / 2), var18);
          } else {
            ContactUpdatesAndLoginState.bigGameFont.drawTextWithImages(var4, 0, SoftwareDepthBuffer.keySprites, var5 + 12, 0, var10[var14], var9 * (var14 - var13Lifetime1 / 2) + (10 - (-var6 - var8 / 2)), var18);
          }
        }
        ContactUpdatesAndLoginState.bigGameFont.drawRightAlignedTextWithImages(0, var4, var11, (byte) -110, -10 + (var8 + var6), OpenGlClientVertexSource.formatPageCounter(OpenGlShaderProgram.field_a.length, 1 + RichTextWidget.instructionPage, (byte) 66), var7 + var5 - 10, SoftwareDepthBuffer.keySprites);
    }

    final static void showGameOverlay(byte param0, int param1, boolean param2) {
        int stackIn_65_0 = 0;
        int stackIn_68_0 = 0;
        String stackIn_76_2 = null;
        String stackIn_83_2 = null;
        int stackIn_116_1 = 0;
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var9 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          OpenGlRenderbuffer.field_r = true;
          SeededGradientNoiseSampler.field_c = param1;
          if (SeededGradientNoiseSampler.field_c == 0) {
            var3_int = BalancedNoticeTextWrapper.wrapBalancedNoticeText(FixedCapacityNodeCache.field_g, StandardContentDialog.field_V, BlendFactorAndModelDecodeSupport.field_b, -3, AccountInputAndTooltipState.field_c);
            var4 = 3 + var3_int;
            OpenGlReflectionCubeMapEffect.field_g = new String[var4];
            PlayerNameLengthWarningState.field_a = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              PlayerNameLengthWarningState.field_a[var5] = -1;
            }
            DisplayMode.field_g = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              OpenGlReflectionCubeMapEffect.field_g[var5] = BlendFactorAndModelDecodeSupport.field_b[var5];
            }
            OpenGlReflectionCubeMapEffect.field_g[var4 - 3] = "";
            OpenGlReflectionCubeMapEffect.field_g[-2 + var4] = NativeLibraryArchiveAndMembershipState.field_a;
            PlayerNameLengthWarningState.field_a[-2 + var4] = 0;
            DisplayMode.field_g[0] = 4;
            OpenGlReflectionCubeMapEffect.field_g[-1 + var4] = OpenGlReflectionCubeMapEffect.field_e;
            PlayerNameLengthWarningState.field_a[-1 + var4] = 1;
            DisplayMode.field_g[1] = 5;
          } else if (SeededGradientNoiseSampler.field_c == 1) {
            var3_int = BalancedNoticeTextWrapper.wrapBalancedNoticeText(FixedCapacityNodeCache.field_g, StandardContentDialog.field_V, BlendFactorAndModelDecodeSupport.field_b, -3, AccountInputAndTooltipState.field_c);
            var4 = 2 + var3_int;
            OpenGlReflectionCubeMapEffect.field_g = new String[var4];
            PlayerNameLengthWarningState.field_a = new int[var4];
            for (var5 = 0; var4 > var5; var5++) {
              PlayerNameLengthWarningState.field_a[var5] = -1;
            }
            DisplayMode.field_g = new int[1];
            for (var5 = 0; var3_int > var5; var5++) {
              OpenGlReflectionCubeMapEffect.field_g[var5] = BlendFactorAndModelDecodeSupport.field_b[var5];
            }
            OpenGlReflectionCubeMapEffect.field_g[var4 - 2] = "";
            OpenGlReflectionCubeMapEffect.field_g[-1 + var4] = OpenGlReflectionCubeMapEffect.field_e;
            PlayerNameLengthWarningState.field_a[var4 - 1] = 0;
            DisplayMode.field_g[0] = 5;
          } else if (SeededGradientNoiseSampler.field_c != 2) {
            if (SeededGradientNoiseSampler.field_c == 3) {
              if (AccountValidationOutcome.field_b.privilegedTasksEnabled) {
                var3_int = BalancedNoticeTextWrapper.wrapBalancedNoticeText(FixedCapacityNodeCache.field_g, SocketConnector.field_c, BlendFactorAndModelDecodeSupport.field_b, -3, AccountInputAndTooltipState.field_c);
              } else {
                var3_int = BalancedNoticeTextWrapper.wrapBalancedNoticeText(FixedCapacityNodeCache.field_g, FullscreenUnavailableAndAccountState.field_h, BlendFactorAndModelDecodeSupport.field_b, -3, AccountInputAndTooltipState.field_c);
              }
              var4 = var3_int + 2;
              OpenGlReflectionCubeMapEffect.field_g = new String[var4];
              PlayerNameLengthWarningState.field_a = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                PlayerNameLengthWarningState.field_a[var5] = -1;
              }
              DisplayMode.field_g = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                OpenGlReflectionCubeMapEffect.field_g[var5] = BlendFactorAndModelDecodeSupport.field_b[var5];
              }
              OpenGlReflectionCubeMapEffect.field_g[var4 - 2] = "";
              OpenGlReflectionCubeMapEffect.field_g[var4 - 1] = OpenGlReflectionCubeMapEffect.field_e;
              PlayerNameLengthWarningState.field_a[var4 - 1] = 0;
              DisplayMode.field_g[0] = 5;
            } else if (4 == SeededGradientNoiseSampler.field_c) {
              var3_int = BalancedNoticeTextWrapper.wrapBalancedNoticeText(FixedCapacityNodeCache.field_g, FullscreenFocusNoticeAndAudioState.field_b, BlendFactorAndModelDecodeSupport.field_b, -3, AccountInputAndTooltipState.field_c);
              var4 = 2 + var3_int;
              PlayerNameLengthWarningState.field_a = new int[var4];
              OpenGlReflectionCubeMapEffect.field_g = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                PlayerNameLengthWarningState.field_a[var5] = -1;
              }
              DisplayMode.field_g = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                OpenGlReflectionCubeMapEffect.field_g[var5] = BlendFactorAndModelDecodeSupport.field_b[var5];
              }
              OpenGlReflectionCubeMapEffect.field_g[-2 + var4] = "";
              OpenGlReflectionCubeMapEffect.field_g[-1 + var4] = OpenGlReflectionCubeMapEffect.field_e;
              PlayerNameLengthWarningState.field_a[var4 - 1] = 0;
              DisplayMode.field_g[0] = 5;
            } else {
              if (SeededGradientNoiseSampler.field_c != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = BalancedNoticeTextWrapper.wrapBalancedNoticeText(FixedCapacityNodeCache.field_g, FullscreenTimeoutNoticeState.field_c, BlendFactorAndModelDecodeSupport.field_b, -3, AccountInputAndTooltipState.field_c);
              var4 = 3 + var3_int;
              PlayerNameLengthWarningState.field_a = new int[var4];
              OpenGlReflectionCubeMapEffect.field_g = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                PlayerNameLengthWarningState.field_a[var5] = -1;
              }
              DisplayMode.field_g = new int[2];
              for (var5 = 0; var5 < var3_int; var5++) {
                OpenGlReflectionCubeMapEffect.field_g[var5] = BlendFactorAndModelDecodeSupport.field_b[var5];
              }
              OpenGlReflectionCubeMapEffect.field_g[-3 + var4] = "";
              OpenGlReflectionCubeMapEffect.field_g[var4 - 2] = ToggleBoxPainter.field_a;
              PlayerNameLengthWarningState.field_a[var4 - 2] = 0;
              DisplayMode.field_g[0] = 3;
              OpenGlReflectionCubeMapEffect.field_g[var4 - 1] = OpenGlReflectionCubeMapEffect.field_e;
              PlayerNameLengthWarningState.field_a[var4 - 1] = 1;
              DisplayMode.field_g[1] = 5;
            }
          } else {
            var3_int = BalancedNoticeTextWrapper.wrapBalancedNoticeText(FixedCapacityNodeCache.field_g, TextSubstitutionAndClockState.substituteIndexedPlaceholders(OpenGlAnimatedDepthTextureEffect.field_i, 123, new String[]{"<br><%0><br>"}), BlendFactorAndModelDecodeSupport.field_b, -3, AccountInputAndTooltipState.field_c);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(BlendFactorAndModelDecodeSupport.field_b[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            SecondaryKeyHashTable.field_a = new String[var4];
            ArrayBlockSupport.copyObjectRange(BlendFactorAndModelDecodeSupport.field_b, 0, SecondaryKeyHashTable.field_a, 0, var4);
            JaggrabDownloader.field_b = new String[-var4 + (var3_int - 1)];
            ArrayBlockSupport.copyObjectRange(BlendFactorAndModelDecodeSupport.field_b, 1 + var4, JaggrabDownloader.field_b, 0, -1 - var4 + var3_int);
            var3_int = BalancedNoticeTextWrapper.wrapBalancedNoticeText(FixedCapacityNodeCache.field_g, TextSubstitutionAndClockState.substituteIndexedPlaceholders(InstrumentEnvelope.field_d, 105, new String[]{"<br><%0><br>"}), BlendFactorAndModelDecodeSupport.field_b, -3, AccountInputAndTooltipState.field_c);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(BlendFactorAndModelDecodeSupport.field_b[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            RadialSelectorWidget.field_z = new String[var4];
            ArrayBlockSupport.copyObjectRange(BlendFactorAndModelDecodeSupport.field_b, 0, RadialSelectorWidget.field_z, 0, var4);
            NetworkArchiveRequest.field_v = new String[-1 + var3_int - var4];
            ArrayBlockSupport.copyObjectRange(BlendFactorAndModelDecodeSupport.field_b, var4 + 1, NetworkArchiveRequest.field_v, 0, -1 + var3_int - var4);
            if (SecondaryKeyHashTable.field_a.length >= RadialSelectorWidget.field_z.length) {
              stackIn_65_0 = SecondaryKeyHashTable.field_a.length;
            } else {
              stackIn_65_0 = RadialSelectorWidget.field_z.length;
            }
            var5 = stackIn_65_0;
            if (NetworkArchiveRequest.field_v.length <= JaggrabDownloader.field_b.length) {
              stackIn_68_0 = JaggrabDownloader.field_b.length;
            } else {
              stackIn_68_0 = NetworkArchiveRequest.field_v.length;
            }
            int var6 = stackIn_68_0;
            int var7 = 7 + var5 + var6;
            OpenGlReflectionCubeMapEffect.field_g = new String[var7];
            PlayerNameLengthWarningState.field_a = new int[var7];
            for (int var8 = 0; var7 > var8; var8++) {
              PlayerNameLengthWarningState.field_a[var8] = -1;
            }
            OpenGlReflectionCubeMapEffect.field_g[1] = VertexDataBuffer.field_n;
            OpenGlReflectionCubeMapEffect.field_g[0] = MouseWheelInput.field_b;
            DisplayMode.field_g = new int[2];
            PlayerNameLengthWarningState.field_a[1] = 0;
            DisplayMode.field_g[1] = 2;
            OpenGlReflectionCubeMapEffect.field_g[5] = "";
            DisplayMode.field_g[0] = 5;
            PlayerNameLengthWarningState.field_a[3] = 1;
            OpenGlReflectionCubeMapEffect.field_g[2] = DiskCacheWorker.field_a;
            OpenGlReflectionCubeMapEffect.field_g[4] = DebouncedFieldValidator.field_b;
            OpenGlReflectionCubeMapEffect.field_g[3] = CancelCaptionAndSpriteAssets.field_a;
            for (int var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              String[] stackIn_75_0 = OpenGlReflectionCubeMapEffect.field_g;
              int stackIn_75_1 = 6 + var8Lifetime2;
              if (-var5 + (RadialSelectorWidget.field_z.length + var8Lifetime2) < 0) {
                stackIn_76_2 = "";
              } else {
                stackIn_76_2 = RadialSelectorWidget.field_z[-var5 + (var8Lifetime2 + RadialSelectorWidget.field_z.length)];
              }
              stackIn_75_0[stackIn_75_1] = stackIn_76_2;
            }
            OpenGlReflectionCubeMapEffect.field_g[6 + var5] = null;
            PlayerNameLengthWarningState.field_a[var5 + 6] = -2;
            for (int var8Lifetime3 = 0; var8Lifetime3 < var6; var8Lifetime3++) {
              String[] stackIn_80_0 = OpenGlReflectionCubeMapEffect.field_g;
              int stackIn_80_1 = var5 + (7 + var8Lifetime3);
              int stackIn_80_2 = ~NetworkArchiveRequest.field_v.length;
              int stackIn_80_3 = ~var8Lifetime3;
              if (stackIn_80_2 >= stackIn_80_3) {
                stackIn_83_2 = "";
              } else {
                stackIn_83_2 = NetworkArchiveRequest.field_v[var8Lifetime3];
              }
              stackIn_80_0[stackIn_80_1] = stackIn_83_2;
            }
            PacketBuffer.field_e = MonotonicClientClock.correctedCurrentTimeMillis(-115);
          }
          MenuInputAndCaptionState.field_b.itemCount = DisplayMode.field_g.length;
          if (param0 != -119) {
            return;
          }
          int var3_intLifetime1 = 0;
          for (int var4Lifetime1 = 0; var4Lifetime1 < OpenGlReflectionCubeMapEffect.field_g.length; var4Lifetime1++) {
            boolean stackIn_91_0 = true;
            String stackIn_91_1 = OpenGlReflectionCubeMapEffect.field_g[var4Lifetime1];
            boolean stackIn_92_2 = !(PlayerNameLengthWarningState.field_a[var4Lifetime1] < 0);
            int var5Lifetime1 = IntrusiveDeque.measureOverlayText(stackIn_91_0, stackIn_91_1, stackIn_92_2);
            if (var3_intLifetime1 < var5Lifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (SeededGradientNoiseSampler.field_c == 2) {
            String[] var10 = SecondaryKeyHashTable.field_a;
            String[] var4_ref_String__ = var10;
            for (int var5Lifetime2 = 0; var5Lifetime2 < var10.length; var5Lifetime2++) {
              String var11 = var10[var5Lifetime2];
              int var7Lifetime1 = IntrusiveDeque.measureOverlayText(true, var11, false);
              if (var7Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            String[] var4_ref_String__Lifetime1 = JaggrabDownloader.field_b;
            for (int var5Lifetime2Lifetime1 = 0; var5Lifetime2Lifetime1 < var4_ref_String__Lifetime1.length; var5Lifetime2Lifetime1++) {
              String var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              int var7Lifetime1Lifetime1 = IntrusiveDeque.measureOverlayText(true, var12, false);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          SoftwareDepthBuffer.field_c = TooltipCenterXState.field_a - (var3_intLifetime1 >> 1);
          OpenGlIndexBuffer.field_q = (TextLayout.field_a + OpenGlTextureCombineMode.field_c << 1) * MenuInputAndCaptionState.field_b.itemCount;
          SessionConnectionState.field_a = -(var3_intLifetime1 >> 1) + (TooltipCenterXState.field_a + var3_intLifetime1);
          for (int var4Lifetime2 = 0; var4Lifetime2 < OpenGlReflectionCubeMapEffect.field_g.length; var4Lifetime2++) {
            int stackIn_115_0 = OpenGlIndexBuffer.field_q;
            if (0 > PlayerNameLengthWarningState.field_a[var4Lifetime2]) {
              stackIn_116_1 = LoginPanel.field_u;
            } else {
              stackIn_116_1 = FramePresentationException.field_h;
            }
            OpenGlIndexBuffer.field_q = stackIn_115_0 + stackIn_116_1;
          }
          AccountValidationOutcome.field_a = -(OpenGlIndexBuffer.field_q >> 1) + Aircraft.field_o;
          OpenGlEffectTextureData.field_b = new int[OpenGlReflectionCubeMapEffect.field_g.length][];
          int var4Lifetime3 = 0;
          int var5Lifetime3 = AccountValidationOutcome.field_a;
          while (OpenGlReflectionCubeMapEffect.field_g.length > var4Lifetime3) {
            int var6Lifetime1 = PlayerNameLengthWarningState.field_a[var4Lifetime3];
            if (var6Lifetime1 >= 0) {
              int var7Lifetime2 = IntrusiveDeque.measureOverlayText(true, OpenGlReflectionCubeMapEffect.field_g[var4Lifetime3], true);
              int var8Lifetime1 = -(var7Lifetime2 >> 1) + TooltipCenterXState.field_a;
              var5Lifetime3 = var5Lifetime3 + TextLayout.field_a;
              OpenGlEffectTextureData.field_b[var4Lifetime3] = new int[4];
              OpenGlEffectTextureData.field_b[var4Lifetime3][0] = var8Lifetime1 - ProceduralTextureNode.field_g;
              OpenGlEffectTextureData.field_b[var4Lifetime3][1] = var5Lifetime3;
              OpenGlEffectTextureData.field_b[var4Lifetime3][2] = var7Lifetime2 + (ProceduralTextureNode.field_g << 1);
              var5Lifetime3 = var5Lifetime3 + (FramePresentationException.field_h + (OpenGlTextureCombineMode.field_c << 1) + TextLayout.field_a);
              OpenGlEffectTextureData.field_b[var4Lifetime3][3] = FramePresentationException.field_h + (OpenGlTextureCombineMode.field_c << 1);
            } else {
              var5Lifetime3 = var5Lifetime3 + LoginPanel.field_u;
            }
            var4Lifetime3++;
          }
          if (SeededGradientNoiseSampler.field_c == 2) {
            MenuInputAndCaptionState.field_b.resetSelection(param2, -1, 0, -1);
          } else {
            MenuInputAndCaptionState.field_b.resetSelection(param2, OpenGlScrollingTextureEffect.findNoticeOptionAtPoint((byte) -80, EndGameCaptionState.field_b, HardwareUnlitEffect.field_g), 0, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var3), "nk.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void drawCenteredPopupText(int param0, byte param1, String param2) {
        try {
          int var4_int = 104 % ((param1 - 5) / 54);
          int var5 = 90 + ImageProducerRasterBuffer.titleFontMetrics.measureTextWidth((byte) 94, param2);
          this.drawTintedPopupFrame(82, FlightSession.rendererManager.getActiveRenderer((byte) 75), -(var5 >> 1) + 320, var5, param0 + 26, 60, 1442840524);
          GameAudioAndFullscreenSupport.titleFont.drawCenteredText(111, -12046068, -1, 67 + param0, 320, param2);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nk.V(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final void drawHorizontalPanelStrip(int param0, GraphicsRenderer param1, int param2, int param3, int param4) {
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          SoftCacheReference.brassButtonSprites[0].draw(param4, param0);
          SoftCacheReference.brassButtonSprites[2].draw(-SoftCacheReference.brassButtonSprites[2].getFullWidth() + (param4 + param3), param0);
          RenderStateStack var10 = HardwareVertexLayout.getRendererStateSnapshot(param1, true);
          RenderStateStack var11 = var10;
          param3 = param4 + param3 - SoftCacheReference.brassButtonSprites[2].getFullWidth();
          param4 = param4 + SoftCacheReference.brassButtonSprites[0].getFullWidth();
          var11.pushClip(param3, param4, param0 + SoftCacheReference.brassButtonSprites[2].getFullHeight(), param0, 120);
          while (param4 < param3) {
            SoftCacheReference.brassButtonSprites[1].draw(param4, param0);
            param4 = param4 + SoftCacheReference.brassButtonSprites[1].getFullWidth();
          }
          var11.popRenderState(true);
          int var7 = -128 % ((param2 + 32) / 50);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nk.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    MenuScreen(int screenId) {
        this.pendingClickX = -1;
        this.selectedAchievementId = -1;
        this.screenId = screenId;
        this.input = new MenuInputState(OpenGlBuffer.menuActions[screenId].length);
    }

    private final void handleNavigationKey(int obfuscationGuard) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (this.screenId == 2 &&
          !RadialSelectorWidget.isOfflineEntrySelected(true)) {
          if (!MonotonicClientClock.field_a &&
            PasswordInstructionsAndReloadLabels.field_d < 2) {
            if (OpenGlAnimatedTextureProgramEffect.lastKeyCode == 96) {
              if (this.input.selectedIndex >= 0 &&
                this.input.selectedIndex != 4) {
                if (this.input.selectedIndex == 0) {
                  this.input.setSelectedIndex((byte) -102, 2);
                } else if (this.input.selectedIndex != 4) {
                  this.input.setSelectedIndex((byte) -125, this.input.selectedIndex - 1);
                }
                boolean decompiledFrameRemainder1 = false;
              }
              else {
                this.input.setSelectedIndex((byte) -101, 0);
              }
            }
            if (OpenGlAnimatedTextureProgramEffect.lastKeyCode == 97) {
              if (this.input.selectedIndex >= 0 &&
                this.input.selectedIndex != 4) {
                if (this.input.selectedIndex < 2) {
                  this.input.setSelectedIndex((byte) -100, 1 + this.input.selectedIndex);
                } else if (this.input.selectedIndex == 2) {
                  this.input.setSelectedIndex((byte) -102, 0);
                }
                boolean decompiledFrameRemainder0 = false;
              }
              else {
                this.input.setSelectedIndex((byte) -128, 2);
              }
            }
            if (99 == OpenGlAnimatedTextureProgramEffect.lastKeyCode) {
              if (0 <= this.input.selectedIndex &&
                this.input.selectedIndex <= 2) {
                this.input.setSelectedIndex((byte) -119, 4);
              } else {
                this.input.setSelectedIndex((byte) -122, AchievementSubmission.highscoreView);
              }
            }
            if (OpenGlAnimatedTextureProgramEffect.lastKeyCode == 98) {
              if (this.input.selectedIndex == 4) {
                this.input.setSelectedIndex((byte) -108, AchievementSubmission.highscoreView);
              } else {
                this.input.setSelectedIndex((byte) -100, 4);
              }
            }
            this.input.captureKey((byte) 126);
            return;
          }
          if (OpenGlAnimatedTextureProgramEffect.lastKeyCode == 96) {
            if (this.input.selectedIndex < 0) {
              this.input.setSelectedIndex((byte) -117, 3);
            } else {
              this.input.setSelectedIndex((byte) -101, MouseWheelInput.floorMod((byte) -60, 3, this.input.selectedIndex - 1) + this.input.selectedIndex / 3 * 3);
            }
          }
          if (OpenGlAnimatedTextureProgramEffect.lastKeyCode == 97) {
            if (this.input.selectedIndex < 0) {
              this.input.setSelectedIndex((byte) -114, 5);
            }
            if (this.input.selectedIndex < 0) {
              this.input.setSelectedIndex((byte) -107, 4);
            }
            this.input.setSelectedIndex((byte) -126, MouseWheelInput.floorMod((byte) -98, 3, 1 + this.input.selectedIndex) + this.input.selectedIndex / 3 * 3);
          }
          if (99 == OpenGlAnimatedTextureProgramEffect.lastKeyCode) {
            if (this.input.selectedIndex < 0) {
              this.input.setSelectedIndex((byte) -99, 1);
            }
            if (this.input.selectedIndex < 0) {
              this.input.setSelectedIndex((byte) -121, 4);
            }
            this.input.setSelectedIndex((byte) -113, MouseWheelInput.floorMod((byte) 118, 6, this.input.selectedIndex + 3));
          }
          if (OpenGlAnimatedTextureProgramEffect.lastKeyCode == 98) {
            if (0 > this.input.selectedIndex) {
              this.input.setSelectedIndex((byte) -121, 4);
            }
            if (this.input.selectedIndex < 0) {
              this.input.setSelectedIndex((byte) -100, 4);
            }
            this.input.setSelectedIndex((byte) -101, MouseWheelInput.floorMod((byte) -78, 6, -3 + this.input.selectedIndex));
          }
          this.input.captureKey((byte) 124);
          return;
        }
        if (this.screenId == 3) {
          this.input.handleHorizontalKey((byte) -74);
          if (OpenGlAnimatedTextureProgramEffect.lastKeyCode != 96 &&
            OpenGlAnimatedTextureProgramEffect.lastKeyCode != 97) {
            return;
          }
          while (!this.isItemEnabled(this.input.selectedIndex, (byte) -17)) {
            this.input.handleHorizontalKey((byte) -85);
          }
          return;
        }
        this.input.handleVerticalKey(true);
        if (obfuscationGuard != 4146) {
          int discarded$0 = this.getItemLeft(-33, 41);
        }
        if (OpenGlAnimatedTextureProgramEffect.lastKeyCode == 98 ||
          OpenGlAnimatedTextureProgramEffect.lastKeyCode == 99) {
          while (!this.isItemEnabled(this.input.selectedIndex, (byte) -17)) {
            this.input.handleVerticalKey(true);
          }
        }
    }

    private final int getItemRight(int obfuscationGuard, int itemIndex) {
        if (this.screenId == 2 &&
          !RadialSelectorWidget.isOfflineEntrySelected(true)) {
          return 180 + this.getItemLeft(itemIndex, 200);
        }
        if (this.screenId == 2 &&
          RadialSelectorWidget.isOfflineEntrySelected(true)) {
          return 100 + ClientException.menuRight[this.screenId];
        }
        if (this.screenId == 3) {
          return this.getItemLeft(itemIndex, 200) + 200;
        }
        if (obfuscationGuard <= 108) {
          GraphicsRenderer var4 = (GraphicsRenderer) null;
          this.drawItem(31, -24, -94, false, (GraphicsRenderer) null);
        }
        if (this.screenId == 4 ||
          5 == this.screenId) {
          return this.getItemLeft(itemIndex, 200) + 400;
        }
        return ClientException.menuRight[this.screenId];
    }

    static {
        field_f = new String[]{"Showing by rating", "Showing by win percentage"};
        field_g = new IntrusiveDeque();
    }
}
