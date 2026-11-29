/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountAndGameInputState {
    static String field_g;
    static int[] field_i;
    static int field_f;
    static DialogPhaseAndAppletAudioState field_j;
    static MouseWheelInput field_d;
    static ProgressMessageDialog field_e;
    static String field_h;
    static int field_c;
    static CrossfadingMidiPcmStream field_a;
    static String field_b;

    final static void setSoundVolume(byte param0, int param1) {
        FinalScoreAndPlayfieldState var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        FinalScoreAndPlayfieldState var2Lifetime1;
        var3 = SolKnight.field_L ? 1 : 0;
        try {
          DialogLayoutAndTextState.field_a = param1;
          var2 = (FinalScoreAndPlayfieldState) (RegistrationTextAndFrameState.field_j.beginBackward((byte) 51));
          while (var2 != null) {
            if (var2.field_m.isLinked(false)) {
              var2.field_h.setVolume(DialogLayoutAndTextState.field_a * var2.field_l + 128 >> 8);
            } else {
              var2.unlink(10);
            }
            var2 = (FinalScoreAndPlayfieldState) (RegistrationTextAndFrameState.field_j.nextBackward(-78));
          }
          if (param0 >= -48) {
            AccountAndGameInputState.drawPlanetAndPlayfieldBackground(false, -78);
          }
          if (PendingAchievementNotice.field_j != null) {
            var2Lifetime1 = (FinalScoreAndPlayfieldState) (PendingAchievementNotice.field_j.beginBackward((byte) 51));
            while (var2Lifetime1 != null) {
              if (!var2Lifetime1.field_m.isLinked(false)) {
                var2Lifetime1.unlink(10);
              } else {
                var2Lifetime1.field_h.setVolume(DialogLayoutAndTextState.field_a * var2Lifetime1.field_l + 128 >> 8);
              }
              var2Lifetime1 = (FinalScoreAndPlayfieldState) (PendingAchievementNotice.field_j.nextBackward(-33));
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2_ref), "ah.F(" + param0 + ',' + param1 + ')');
        }
    }

    final static void setMenuTitleSprite(Sprite param0, boolean param1) {
        try {
          if (param1) {
            field_i = (int[]) null;
          }
          EmailFormatValidator.field_j = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ah.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(boolean param0) {
        field_d = null;
        field_i = null;
        field_a = null;
        field_b = null;
        field_g = null;
        field_e = null;
        field_h = null;
        field_j = null;
        if (!param0) {
          Sprite var2 = (Sprite) null;
          AccountAndGameInputState.setMenuTitleSprite((Sprite) null, false);
        }
    }

    final static void drawPlanetAndPlayfieldBackground(boolean param0, int param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var4Lifetime1;
        var6 = SolKnight.field_L ? 1 : 0;
        var2 = -ArchiveSource.field_c + 320;
        var3 = -SingleChildWidgetContainer.field_E + (-SocketArchiveNetworkClient.field_p[ClientProtocolPhaseAndLevelState.field_b] + 720);
        if (param0) {
          var4 = MenuSelectionAndLevelParameters.field_b[ClientProtocolPhaseAndLevelState.field_b];
          if (ClientProtocolPhaseAndLevelState.field_b == 1) {
            var4 = var4 * 3 / 4;
          }
          if (ClientProtocolPhaseAndLevelState.field_b == 2) {
            var4 = 3 * var4 / 4;
          }
          if (3 == ClientProtocolPhaseAndLevelState.field_b) {
            var4 = var4 * 2 / 4;
          }
          if (4 == ClientProtocolPhaseAndLevelState.field_b) {
            var4 = 2 * var4 / 4;
          }
          GrowableIntArray.field_d.drawScaled(-var4 + var2, var3 - var4 + RegistrationAndAchievementState.field_c, 2 * var4, var4 * 2);
          if (RegistrationAndAchievementState.field_c > 10) {
            BufferedSocket.field_b.drawCentred(NameValidationAndGameOverResources.field_a, 320, 240, 16711680, -1);
          }
          if (param1 == 7) {
            return;
          }
          AccountAndGameInputState.submitHighscoreIfNeeded(true);
          return;
        }
        if (DirectByteStorage.field_d != 0 &&
          DirectByteStorage.field_d % 10 >= 5) {
          FullscreenAndPlanetResources.field_e[ClientProtocolPhaseAndLevelState.field_b].drawSilhouette(var2 - FullscreenAndPlanetResources.field_e[ClientProtocolPhaseAndLevelState.field_b].field_q / 2, var3 - FullscreenAndPlanetResources.field_e[ClientProtocolPhaseAndLevelState.field_b].field_r / 2, 16777215);
        } else {
          FullscreenAndPlanetResources.field_e[ClientProtocolPhaseAndLevelState.field_b].drawRotatedScaled(128, var3, 90, 0, var2);
        }
        var4Lifetime1 = ClientProtocolPhaseAndLevelState.field_b << 3;
        var5 = -1;
        if (ClientProtocolPhaseAndLevelState.field_b == 0) {
          var5 = 7 - (1 + LoginCredentialType.field_b) / 2;
        }
        if (ClientProtocolPhaseAndLevelState.field_b == 1) {
          var5 = 7 - (1 + LoginCredentialType.field_b) / 2;
          var4Lifetime1 = 16;
        }
        if (ClientProtocolPhaseAndLevelState.field_b == 2) {
          var4Lifetime1 = 8;
          var5 = 7 - (LoginCredentialType.field_b + 1) / 2;
        }
        if (ClientProtocolPhaseAndLevelState.field_b == 3) {
          var5 = -((LoginCredentialType.field_b + 5) / 6) + 7;
        }
        if (4 == ClientProtocolPhaseAndLevelState.field_b) {
          if (6 > LoginCredentialType.field_b) {
            var5 = 5 - LoginCredentialType.field_b;
            if (ClientProtocolPhaseAndLevelState.field_b == 5) {
              var5 = 7 - LoginCredentialType.field_b;
            }
            if (ClientProtocolPhaseAndLevelState.field_b == 6) {
              var5 = 4;
              if (LoginCredentialType.field_b > 5) {
                var5 = 3;
              }
              if (LoginCredentialType.field_b > 10) {
                var5 = 2;
              }
              if (LoginCredentialType.field_b > 15) {
                var5 = 1;
              }
              if (LoginCredentialType.field_b > 20) {
                var5 = 0;
              }
              if (LoginCredentialType.field_b > 40) {
                var5 = 7;
                if (LoginCredentialType.field_b % 10 > 2) {
                  var5 = 6;
                }
                if (LoginCredentialType.field_b % 10 > 5) {
                  var5 = 5;
                }
              }
            }
            if (ClientProtocolPhaseAndLevelState.field_b == 7) {
              var5 = 0;
              if (LoginCredentialType.field_b > 0) {
                var5 = LoginCredentialType.field_b / 2 % 2 + 6;
              }
              if (LoginCredentialType.field_b > 50) {
                var5 = 5;
              }
              if (LoginCredentialType.field_b > 75) {
                var5 = 4;
              }
              if (LoginCredentialType.field_b > 100) {
                var5 = 3;
              }
              if (LoginCredentialType.field_b > 125) {
                var5 = 2;
              }
              if (LoginCredentialType.field_b > 150) {
                var5 = 1;
              }
            }
            if (var5 < 0) {
              var5 = 0;
            }
            if (var5 > 7) {
              var5 = 7;
            }
            MenuPainterAndWeaponResources.field_e[var4Lifetime1 + var5].drawRotatedScaled(128, -SingleChildWidgetContainer.field_E + ProgressMessageDialog.field_sb, 119, InheritableWidgetStyle.field_t, 320 + (-ArchiveSource.field_c + FrameTimer.field_b));
            if (param1 != 7) {
              AccountAndGameInputState.submitHighscoreIfNeeded(true);
            }
            return;
          }
          var5 = -LoginCredentialType.field_b + 13;
        }
        if (ClientProtocolPhaseAndLevelState.field_b == 5) {
          var5 = 7 - LoginCredentialType.field_b;
        }
        if (ClientProtocolPhaseAndLevelState.field_b == 6) {
          var5 = 4;
          if (LoginCredentialType.field_b > 5) {
            var5 = 3;
          }
          if (LoginCredentialType.field_b > 10) {
            var5 = 2;
          }
          if (LoginCredentialType.field_b > 15) {
            var5 = 1;
          }
          if (LoginCredentialType.field_b > 20) {
            var5 = 0;
          }
          if (LoginCredentialType.field_b > 40) {
            var5 = 7;
            if (LoginCredentialType.field_b % 10 > 2) {
              var5 = 6;
            }
            if (LoginCredentialType.field_b % 10 > 5) {
              var5 = 5;
            }
          }
        }
        if (ClientProtocolPhaseAndLevelState.field_b == 7) {
          var5 = 0;
          if (LoginCredentialType.field_b > 0) {
            var5 = LoginCredentialType.field_b / 2 % 2 + 6;
          }
          if (LoginCredentialType.field_b > 50) {
            var5 = 5;
          }
          if (LoginCredentialType.field_b > 75) {
            var5 = 4;
          }
          if (LoginCredentialType.field_b > 100) {
            var5 = 3;
          }
          if (LoginCredentialType.field_b > 125) {
            var5 = 2;
          }
          if (LoginCredentialType.field_b > 150) {
            var5 = 1;
          }
        }
        if (var5 < 0) {
          var5 = 0;
        }
        if (var5 > 7) {
          var5 = 7;
        }
        MenuPainterAndWeaponResources.field_e[var4Lifetime1 + var5].drawRotatedScaled(128, -SingleChildWidgetContainer.field_E + ProgressMessageDialog.field_sb, 119, InheritableWidgetStyle.field_t, 320 + (-ArchiveSource.field_c + FrameTimer.field_b));
        if (param1 == 7) {
          return;
        }
        AccountAndGameInputState.submitHighscoreIfNeeded(true);
        return;
    }

    final static void writeHighscoreSubmission(boolean param0, int param1, PendingScoreSubmission param2) {
        BitPacketBuffer var7 = null;
        BitPacketBuffer var8 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = SolKnight.field_L ? 1 : 0;
        try {
          var7 = OutgoingPacketAndAccountPromptState.field_c;
          var8 = var7;
          var8.writeCipheredByte(param1, -2147483648);
          var8.position = var8.position + 1;
          var4 = var8.position;
          var8.writeByte(-118, 1);
          var8.writeShort(true, param2.field_u);
          var8.writeShort(true, param2.field_m);
          var8.writeShort(true, param2.field_p);
          var8.writeInt(param2.field_k, false);
          var8.writeInt(param2.field_j, false);
          var8.writeInt(param2.field_t, false);
          var8.writeInt(param2.field_q, param0);
          var8.writeByte(-105, param2.field_r.length);
          for (var5 = 0; param2.field_r.length > var5; var5++) {
            var7.writeInt(param2.field_r[var5], false);
          }
          var8.appendCrc32(true, var4);
          var8.backpatchByteLength(1, -var4 + var8.position);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ah.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static int roundUpToMultipleOfEight(int param0, byte param1) {
        int var2 = 0;
        int var3 = 0;
        int var2Lifetime1;
        int var3Lifetime1;
        if (param1 < -110) {
          var2 = 0;
          if ((param0 & 7) != 0) {
            var2 = 8 - (7 & param0);
          }
          var3 = param0 + var2;
          return var3;
        }
        AccountAndGameInputState.roundUpToMultipleOfEight(-61, (byte) -98);
        var2Lifetime1 = 0;
        if ((param0 & 7) != 0) {
          var2Lifetime1 = 8 - (7 & param0);
        }
        var3Lifetime1 = param0 + var2Lifetime1;
        return var3Lifetime1;
    }

    final static void submitHighscoreIfNeeded(boolean param0) {
        if (!param0) {
          return;
        }
        if (ResultsAndAccountStatusState.field_e <= 0) {
          return;
        }
        if (ImageProducerRasterBuffer.field_n) {
          return;
        }
        if (SectorCacheStore.field_b == null) {
          SectorCacheStore.field_b = StrongCacheEntry.queueAndSendHighscoreSubmission(SectorCacheStore.field_i, 15, new int[]{100 * FinalScoreAndPlayfieldState.field_k / GameKeyHandler.field_a[7] + 101 * ResultsAndAccountStatusState.field_e}, 65520, 3, ClientRequestAndFrameState.field_h, (byte) -115, NetworkArchiveRequest.field_t, ResultsAndAccountStatusState.field_e);
          return;
        }
    }

    static {
        field_i = new int[10];
        field_g = "Continue";
        field_j = new DialogPhaseAndAppletAudioState();
        field_h = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
        field_b = "Names can only contain letters, numbers, spaces and underscores";
    }
}
