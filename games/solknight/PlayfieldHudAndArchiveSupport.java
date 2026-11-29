/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayfieldHudAndArchiveSupport {
    static String field_a;
    static ArchiveSourceManager field_b;
    static long field_c;

    final static void drawPlayfieldAndHud(boolean param0, byte param1) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        Sprite var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        Archive var8 = null;
        int var2_intLifetime1;
        int var3Lifetime1;
        int var6Lifetime1;
        var7 = SolKnight.field_L ? 1 : 0;
        try {
          AccountAndGameInputState.drawPlanetAndPlayfieldBackground(FrameHistoryAndPlayfieldResources.field_e, 7);
          ClientClockAndMusicLoadingText.updateRegisteredDialogBounds(-76, BufferedSocket.field_m, PacketBuffer.field_j);
          if (!FrameHistoryAndPlayfieldResources.field_e &&
            PacketBuffer.field_j != -1) {
            MenuScreen.drawRedCursorMarker(PacketBuffer.field_j, BufferedSocket.field_m, 57);
          }
          if (ProxyAuthenticationRequiredException.field_a > 0 &&
            ComboAndFullscreenStatusState.field_j > 1) {
            if (EmailFormatValidator.field_n == null) {
              EmailFormatValidator.field_n = new Sprite(256, 1 + (BufferedSocket.field_b.field_F + BufferedSocket.field_b.field_s));
            }
            EmailFormatValidator.field_n.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            BufferedSocket.field_b.drawCentred(LoginPanel.substituteIndexedPlaceholders(ComboAndScoreRowState.field_m, new String[]{Integer.toString(ComboAndFullscreenStatusState.field_j)}, -63), 128, BufferedSocket.field_b.field_F, 16777215, 8421504);
            Bzip2State.field_e.setAsRasterTarget(true);
            EmailFormatValidator.field_n.drawRotatedScaled(ProxyAuthenticationRequiredException.field_a, 46, 107, 0, 125);
          }
          if (ProgressMessageDialog.field_ib > 0 &&
            ResultsAndAccountStatusState.field_e > 0) {
            if (EmailFormatValidator.field_n == null) {
              EmailFormatValidator.field_n = new Sprite(256, 1 + BufferedSocket.field_b.field_s + BufferedSocket.field_b.field_F);
            }
            EmailFormatValidator.field_n.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            BufferedSocket.field_b.drawCentred(LoginPanel.substituteIndexedPlaceholders(ArchiveIndex.field_p, new String[]{Integer.toString(ResultsAndAccountStatusState.field_e)}, -63), 128, BufferedSocket.field_b.field_F, 16777215, 8421504);
            Bzip2State.field_e.setAsRasterTarget(true);
            EmailFormatValidator.field_n.drawRotatedScaled(ProgressMessageDialog.field_ib, 46, 109, 0, 475);
          }
          if (LoginRetryAndKeyboardState.field_a > 0) {
            if (LoginRetryAndKeyboardState.field_a >= 500) {
              if (SectorCacheStore.field_h == 1) {
                BufferedSocket.field_b.drawCentred(ValidationStatusIcon.field_M, 320, 32, 16711680, 8421504);
              }
              if (2 == SectorCacheStore.field_h) {
                BufferedSocket.field_b.drawCentred(IterableNodeHashTable.field_a, 320, 32, 16776960, 8421504);
              }
            } else {
              if (1 == SectorCacheStore.field_h) {
                BufferedSocket.field_b.drawCentred(LoginPanel.substituteIndexedPlaceholders(ValidationStatusWidget.field_T, new String[]{Integer.toString(LoginRetryAndKeyboardState.field_a / 50)}, -63), 320, 32, 16711680, 8421504);
              }
              if (SectorCacheStore.field_h == 2) {
                BufferedSocket.field_b.drawCentred(LoginPanel.substituteIndexedPlaceholders(FullscreenAndAccountMenuResources.field_i, new String[]{Integer.toString(LoginRetryAndKeyboardState.field_a / 50)}, -63), 320, 32, 16776960, 8421504);
              }
            }
          }
          var2_int = 30 + SocketConnector.field_g.stringWidth(LoginPanel.substituteIndexedPlaceholders(DelegatingCanvas.field_a, new String[]{Integer.toString(100)}, -63));
          var3 = 30 + SocketConnector.field_g.stringWidth(LoginPanel.substituteIndexedPlaceholders(NameSuggestionAndLockedAchievementResources.field_b, new String[]{Integer.toString(1300)}, -63));
          if (var2_int < var3) {
            var2_int = var3;
          }
          var3Lifetime1 = 30 + SocketConnector.field_g.stringWidth(DebouncedFieldValidator.field_b);
          if (var3Lifetime1 > var2_int) {
            var2_int = var3Lifetime1;
          }
          DisplayMode.drawNineSliceFrame(var2_int + 15, 47, 0, GameApplet.field_f, 433, 2);
          SocketConnector.field_g.drawString(LoginPanel.substituteIndexedPlaceholders(DelegatingCanvas.field_a, new String[]{Integer.toString(FinalScoreAndPlayfieldState.field_k * 100 / GameKeyHandler.field_a[7])}, -63), 30, 467, 16777215, -1);
          if (-FinalScoreAndPlayfieldState.field_k + (GameKeyHandler.field_a[ClientProtocolPhaseAndLevelState.field_b] - ResultsAndAccountStatusState.field_f) > 0) {
            SocketConnector.field_g.drawString(LoginPanel.substituteIndexedPlaceholders(NameSuggestionAndLockedAchievementResources.field_b, new String[]{Integer.toString(-FinalScoreAndPlayfieldState.field_k + (GameKeyHandler.field_a[ClientProtocolPhaseAndLevelState.field_b] - ResultsAndAccountStatusState.field_f))}, -63), 30, 455, 16777215, -1);
          }
          if (-FinalScoreAndPlayfieldState.field_k + GameKeyHandler.field_a[ClientProtocolPhaseAndLevelState.field_b] - ResultsAndAccountStatusState.field_f <= 0) {
            SocketConnector.field_g.drawString(DebouncedFieldValidator.field_b, 30, 455, 16777215, -1);
          }
          var2_intLifetime1 = 74 + SocketConnector.field_g.stringWidth(field_a);
          var4 = PlayfieldAndMenuResources.field_b;
          var5 = 641 - var2_intLifetime1;
          SocketConnector.field_g.drawString(field_a, var5, 461, 16777215, -1);
          var5 = var5 + (SocketConnector.field_g.stringWidth(field_a) + 1);
          for (var6 = 0; InsetInputFieldRenderer.field_p > var6; var6++) {
            var4.drawScaledAveraged(var5, -(var4.field_r * 12 / var4.field_q) + 470, 12, var4.field_r * 12 / var4.field_q);
            var5 += 22;
          }
          if (param1 != -48) {
            var8 = (Archive) null;
            PlayfieldHudAndArchiveSupport.initializeAccountUi((Archive) null, true, (byte) -71, (Archive) null, (Archive) null);
          }
          DisplayMode.drawNineSliceFrame(var2_intLifetime1 + 15, 47, -15 + (640 - var2_intLifetime1), TextLineMetrics.field_d, 433, 2);
          if (0 < InsetInputFieldRenderer.field_p) {
            if (ResultsAndAccountStatusState.field_b < 50 &&
              ResultsAndAccountStatusState.field_e == 0) {
              BufferedSocket.field_b.drawCentred(FiringInstructions.field_a, 320, 33, 16777215, 1);
            }
            if (DialogLayoutAndTextState.field_c < 200) {
              var6Lifetime1 = 0;
              if (24 > DialogLayoutAndTextState.field_c) {
                var6Lifetime1 = var6Lifetime1 + 655360 * DialogLayoutAndTextState.field_c;
              } else {
                if (DialogLayoutAndTextState.field_c <= 175) {
                  var6Lifetime1 = 16711680;
                } else {
                  var6Lifetime1 = var6Lifetime1 + (-DialogLayoutAndTextState.field_c + 200) * 655360;
                }
              }
              if (DialogLayoutAndTextState.field_c < 50) {
                var6Lifetime1 = var6Lifetime1 + 1285 * DialogLayoutAndTextState.field_c;
              } else {
                if (DialogLayoutAndTextState.field_c < 150) {
                  var6Lifetime1 = var6Lifetime1 + 65535;
                } else {
                  var6Lifetime1 = var6Lifetime1 + 1285 * (-DialogLayoutAndTextState.field_c + 200);
                }
              }
              BufferedSocket.field_b.drawParagraph(LoginPanel.substituteIndexedPlaceholders(LevelIntroAndArchiveRecord.field_j, new String[]{ProgressMessageDialog.field_gb[ClientProtocolPhaseAndLevelState.field_b], Integer.toString(ClientProtocolPhaseAndLevelState.field_b + 1)}, -63), 0, 0, 640, 480, var6Lifetime1, -1, 1, 1, 24);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2), "d.B(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearPlayfieldSupportReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 > -96) {
          PlayfieldHudAndArchiveSupport.drawPlayfieldAndHud(false, (byte) -112);
        }
    }

    final static void initializeAccountUi(Archive param0, boolean param1, byte param2, Archive param3, Archive param4) {
        MenuPainterAndWeaponResources.field_h = AccountLinkButton.createAccountValidationResult("", false);
        MenuPainterAndWeaponResources.field_h.recordValidationResponse(false, (byte) -75);
        ProgressMessageDialog.loadSharedDialogArtwork(param0, false, param3, param4);
        if (param2 != -110) {
          return;
        }
        try {
          FullscreenAndScoreMenuState.initializeAccountDialogManager(-13408);
          ComboAndScoreRowState.field_o = MatchingFieldValidator.field_p;
          PacketBuffer.field_i = MatchingFieldValidator.field_p;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "d.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "Lives: ";
    }
}
