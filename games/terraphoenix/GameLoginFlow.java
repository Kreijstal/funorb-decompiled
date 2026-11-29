/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameLoginFlow {
    static String field_e;
    static GzipDecompressor field_c;
    static int field_a;
    static String field_d;
    static String field_b;
    static String field_f;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_b = null;
        field_d = null;
        if (param0 <= 2) {
          return;
        }
        field_e = null;
        field_f = null;
    }

    final static void tryEnterFullscreen(int param0, boolean param1) {
        int var2;
        int var3;
        var3 = Terraphoenix.field_V;
        if (IntegerRecordRequest.field_o <= 0) {
          var2 = (ClientPaneSelection.isOfflineInterfaceActive(-25704)) ? 0 : 1;
        } else {
          if (null == GameAssetState.field_b) {
            ClientSharedState.field_b = MouseWheelInput.createFullscreenCanvas(480, 640, 0, 0, (byte) 112, DirectByteStorage.field_l);
          } else {
            ClientSharedState.field_b = GameAssetState.field_b.enterFullscreen(0);
            AccountConnectionState.notifyBrowserOfWindowResize(2, 12);
          }
          if (null != ClientSharedState.field_b) {
            NameSuggestionsPanel.attachCanvasInputListeners((byte) -114, ClientSharedState.field_b);
            var2 = 2;
          } else {
            var2 = 3;
          }
        }
        if (GameAssetState.field_b == null &&
          StatefulWidgetStyle.field_t) {
          ClientScreenState.configureClientNotice(param0 ^ 124, param1, var2);
        }
        if (param0 != 2) {
          GameLoginFlow.tryEnterFullscreen(8, true);
        }
    }

    final static int pollGameLogin(boolean param0, int param1, String param2, String param3, int param4, boolean param5) {
        try {
          int stackIn_6_0 = 0;
          int stackIn_32_0 = 0;
          boolean stackIn_45_0 = false;
          boolean stackIn_48_0 = false;
          int stackIn_76_0 = 0;
          int stackIn_85_0 = 0;
          int stackIn_87_0 = 0;
          int stackIn_95_0 = 0;
          int stackIn_97_0 = 0;
          RuntimeException stackIn_100_0 = null;
          StringBuilder stackIn_100_1 = null;
          String stackIn_101_2 = null;
          StringBuilder stackIn_103_1 = null;
          String stackIn_104_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          String var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          String var10 = null;
          CharSequence var11 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          var9 = Terraphoenix.field_V;
          try {
            if (AccountConnectionState.field_e == null &&
              !AgeValidator.pollAccountSocketConnection(param0, (byte) 117)) {
              stackIn_6_0 = -1;
              return stackIn_6_0;
            }
            if (GameArchiveAndMembershipSupport.field_e == GameScoreAndAchievements.field_a) {
              if (param0) {
                var10 = (String) null;
                NameSuggestionsPanel.field_K = NetworkArchiveRequest.createLoginCredentials(SpriteState.field_y, false, -95, param2, (String) null);
              } else {
                NameSuggestionsPanel.field_K = ServiceLookupRequest.createLoginCredentialsFromText(-1, param3, false, param2);
              }
              TextFieldValidator.field_l.position = 0;
              TextFieldValidator.field_l.writeByte(14, 28);
              TextFieldValidator.field_l.writeByte(NameSuggestionsPanel.field_K.getLoginMethod(0).field_c, -115);
              IntHashTable.flushGameConnectionOutput(-1, 0);
              GameScoreAndAchievements.field_a = StartupLogoAndShieldArtwork.field_c;
            }
            if (param1 != 29398) {
              GameLoginFlow.getDialogBottom(-111);
            }
            if (GameScoreAndAchievements.field_a == StartupLogoAndShieldArtwork.field_c &&
              FrameTimer.tryReadGameConnectionBytes(-113, 1)) {
              var6_int = LevelEditor.field_j.readUnsignedByte(-16384);
              LevelEditor.field_j.position = 0;
              if (0 != var6_int) {
                WeightedObjectCache.field_b = var6_int;
                GameScoreAndAchievements.field_a = AccountCreationAndTokenLogin.field_c;
                IncomingPacketState.field_d = -1;
              } else {
                GameScoreAndAchievements.field_a = DraggableWidgetContainer.field_J;
              }
            }
            if (GameScoreAndAchievements.field_a == DraggableWidgetContainer.field_J &&
              FrameTimer.tryReadGameConnectionBytes(-110, 8)) {
              BattleControlTooltips.field_c = LevelEditor.field_j.readLong((byte) 78);
              LevelEditor.field_j.position = 0;
              GameLoginAndNoticeSupport.writeGameLoginPacket(param0, param4, 1, NameSuggestionsPanel.field_K, param5);
              GameScoreAndAchievements.field_a = DebouncedFieldValidator.field_b;
            }
            boolean decompiledFrameRemainder0 = true;
            if (GameScoreAndAchievements.field_a == DebouncedFieldValidator.field_b &&
              FrameTimer.tryReadGameConnectionBytes(-115, 1)) {
              var6_intLifetime1 = LevelEditor.field_j.readUnsignedByte(param1 - 45782);
              AccountRequestState.field_e = null;
              WeightedObjectCache.field_b = var6_intLifetime1;
              LevelEditor.field_j.position = 0;
              if (var6_intLifetime1 != 0 &&
                1 != var6_intLifetime1) {
                if (var6_intLifetime1 != 8) {
                  GameScoreAndAchievements.field_a = AccountCreationAndTokenLogin.field_c;
                  IncomingPacketState.field_d = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  WidgetContainer.closeAccountConnection(-17464);
                  RichTextWidget.field_Q = false;
                  stackIn_32_0 = var6_intLifetime1;
                  return stackIn_32_0;
                }
              }
              if (decompiledFrameRemainder0) {
                GameScoreAndAchievements.field_a = WidgetContainer.field_B;
                IncomingPacketState.field_d = -1;
              }
            }
            if (WidgetContainer.field_B == GameScoreAndAchievements.field_a &&
              LoginMethodCode.pollLengthPrefixedGamePacket((byte) -61)) {
              SpriteState.field_y = LevelEditor.field_j.readLong((byte) 78);
              AccountFormLabels.field_e = LevelEditor.field_j.readUnsignedByte(-16384);
              LevelEditor.field_j.readUnsignedByte(param1 ^ -19754);
              IntegerRecordRequest.field_o = LevelEditor.field_j.readUnsignedShort(param1 - 54976);
              var6 = LevelEditor.field_j.readNullableString(param1 ^ -1915102434);
              var7 = LevelEditor.field_j.readUnsignedByte(param1 ^ -19754);
              if (0 != (var7 & 1)) {
                DiskCacheWorker.storeClientRandomSeed(96);
              }
              if (!param0) {
                stackIn_45_0 = ((4 & var7) != 0);
                ProgressMessageDialog.field_gb = stackIn_45_0;
                stackIn_48_0 = (0 != (8 & var7));
                TooltipTheme.field_g = stackIn_48_0;
                if (!TooltipTheme.field_g) {
                }
              }
              if (StatefulWidgetStyle.field_x) {
                LevelEditor.field_j.readUnsignedByte(-16384);
                LevelEditor.field_j.readUnsignedByte(-16384);
                LevelEditor.field_j.readInt((byte) -107);
                LoginMethodPreference.field_g = LevelEditor.field_j.readUnsignedShort(param1 ^ -4416);
                BattleUnit.field_O = new byte[LoginMethodPreference.field_g];
                for (var8 = 0; LoginMethodPreference.field_g > var8; var8++) {
                  BattleUnit.field_O[var8] = LevelEditor.field_j.readByte(2);
                }
              }
              CheckboxHighlightRenderer.field_f = LevelEditor.field_j.readString(-1);
              var11 = (CharSequence) ((Object) CheckboxHighlightRenderer.field_f);
              IntrusiveDeque.field_e = StripedProgressWidget.normalizeDisplayName((byte) 2, var11);
              MouseInputHandler.field_b = LevelEditor.field_j.readUnsignedByte(-16384);
              GameScoreAndAchievements.field_a = EquipmentCatalog.field_g;
              if (NameSuggestionsPanel.field_K.getLoginMethod(0) != DialogFadePhase.field_a) {
                if (NameSuggestionsPanel.field_K.getLoginMethod(param1 ^ 29398) == StatefulWidgetStyle.field_s) {
                  GameShell.field_u.rememberLoginMethod(AppletAndClientServices.getHostApplet(false), (byte) 117);
                }
              } else {
                RasterBuffer.field_g.rememberLoginMethod(AppletAndClientServices.getHostApplet(false), (byte) 117);
              }
              RichTextWidget.field_Q = false;
              if (var6 != null) {
                MissionResult.writeAppletSettingsCookie(var6, (byte) 3, AppletAndClientServices.getHostApplet(false));
              }
              if (0 >= IntegerRecordRequest.field_o &&
                !ProgressMessageDialog.field_gb) {
                try {
                  JavaScriptBridge.callWithoutArguments((byte) -128, "unzap", AppletAndClientServices.getHostApplet(false));
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(AppletAndClientServices.getHostApplet(false), "zap", new Object[]{FullscreenStatusDialog.decodeBase37DisplayName(SpriteState.field_y, param1 - 41780)}, 10056);
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (IntegerRecordRequest.field_o > 0) {
                DelegatingCanvas.field_c = true;
              }
              TextFieldValidator.field_l.setCipherSeed(GameAssetState.field_g, 16888);
              for (var8Lifetime1 = 0; 4 > var8Lifetime1; var8Lifetime1++) {
                GameAssetState.field_g[var8Lifetime1] = GameAssetState.field_g[var8Lifetime1] + 50;
              }
              LevelEditor.field_j.setCipherSeed(GameAssetState.field_g, 16888);
              stackIn_76_0 = WeightedObjectCache.field_b;
              return stackIn_76_0;
            }
            if (AccountCreationAndTokenLogin.field_c == GameScoreAndAchievements.field_a &&
              LoginMethodCode.pollLengthPrefixedGamePacket((byte) -39)) {
              WidgetContainer.closeAccountConnection(-17464);
              if (WeightedObjectCache.field_b == 7 &&
                !RichTextWidget.field_Q) {
                RichTextWidget.field_Q = true;
                stackIn_87_0 = -1;
                return stackIn_87_0;
              }
              if (7 == WeightedObjectCache.field_b) {
                WeightedObjectCache.field_b = 3;
              }
              AsyncUrlDownload.field_d = LevelEditor.field_j.readString(-1);
              RichTextWidget.field_Q = false;
              stackIn_85_0 = WeightedObjectCache.field_b;
              return stackIn_85_0;
            }
            if (null == AccountConnectionState.field_e) {
              if (RichTextWidget.field_Q) {
                if (30000L >= IterableNodeHashTable.getGameConnectionElapsedMillis(1)) {
                  AsyncUrlDownload.field_d = RegistrationAgreementPane.field_I;
                } else {
                  AsyncUrlDownload.field_d = WeightedObjectCache.field_f;
                }
                RichTextWidget.field_Q = false;
                stackIn_95_0 = 3;
                return stackIn_95_0;
              }
              var6_intLifetime2 = MidiNoteMask.field_i;
              MidiNoteMask.field_i = EnemyUnitDefinition.field_f;
              EnemyUnitDefinition.field_f = var6_intLifetime2;
              RichTextWidget.field_Q = true;
            }
            stackIn_97_0 = -1;
            return stackIn_97_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_100_0 = var6_ref;
            stackIn_100_1 = new StringBuilder().append("wj.A(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_101_2 = "null";
            } else {
              stackIn_101_2 = "{...}";
            }
            stackIn_103_1 = ((StringBuilder) (Object) stackIn_100_1).append(stackIn_101_2).append(',');
            if (param3 == null) {
              stackIn_104_2 = "null";
            } else {
              stackIn_104_2 = "{...}";
            }
            throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_100_0), ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(',').append(param4).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    final static int getDialogBottom(int param0) {
        if (param0 >= -17) {
          field_c = (GzipDecompressor) null;
        }
        return BeveledTextFieldStyle.field_t;
    }

    static {
        field_e = "Mission ";
        field_b = "If you do nothing the game will revert to normal view in <%0> seconds.";
        field_d = "Sergeant ";
        field_f = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
        field_c = new GzipDecompressor();
    }
}
