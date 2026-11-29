/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class GameShell extends GameApplet {
    private int field_A;
    private long field_w;
    String field_t;
    private int field_q;
    static byte[][] field_z;
    private int field_u;
    static MidiFile field_n;
    static volatile int pressY;
    private boolean field_r;
    private boolean field_v;
    private boolean field_s;
    private int field_p;
    private int field_B;
    static int[] field_y;
    private int field_o;

    final void dispatchCommonPacket(byte param0) {
        boolean stackIn_29_0 = false;
        int var2;
        int var3;
        ChatMessageRecord var4;
        int var5;
        var5 = TrackController.field_F ? 1 : 0;
        var2 = InboundPacketAndTextSupport.field_c;
        if (var2 < 64 &&
          GamePacketAndLoginState.field_f[var2]) {
          var3 = 110 / ((param0 + 31) / 51);
          if (var2 == 0) {
            return;
          }
          if (var2 == 1) {
            WidgetThemeAndTooltipStyle.acknowledgeQueuedValueRequest(1);
          } else {
            if (var2 == 2) {
              LeaderboardAndDisplayNameSupport.handleLeaderboardResponsePacket(-3570);
            } else {
              if (var2 != 3) {
                if (var2 != 4) {
                  if (var2 == 5) {
                    MouseInputHandler.handleSavedDataResponse((byte) -107);
                  } else {
                    if (6 == var2) {
                      RankingResponseHandler.handleRankingResponsePacket((byte) -126);
                    } else {
                      if (var2 == 7) {
                        this.readSessionCookieUpdate(3);
                      } else {
                        if (8 != var2) {
                          if (var2 == 16) {
                            DisplayNameSelectionPanel.readLocalDisplayNamePacket(0);
                          } else {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                SecondaryNodeDequeIterator.handleContactListPacket(128);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenUrlPacket(-6);
                                return;
                              }
                              if (var2 == 18) {
                                AccountCreationResultPanel.clearLoginNotificationFlag((byte) -83);
                                return;
                              }
                              WeightedObjectCache.reportClientError((Throwable) null, 0, "MGS1: " + SoundCache.formatInboundPacketDebug(100));
                              GameKeyHandler.closeGameSocket((byte) 119);
                              return;
                            }
                            stackIn_29_0 = (var2 == 12);
                            var4 = StandardContentDialog.readChatMessagePacket(stackIn_29_0, 21552);
                            ChatHistoryUpdates.appendUniqueChatMessage(var4, true);
                          }
                        } else {
                          LoginMethod.decodeAndQueueReflectionCheck(0, ConfirmedEmailAvailabilityValidator.field_o, ClientPlatformState.field_c, HyperlinkRenderer.field_a);
                        }
                      }
                    }
                  }
                } else {
                  GameScreenMenuLayout.handleProgressResponsePacket((byte) -53);
                }
              } else {
                AchievementResponsesAndAudioSettings.handleAchievementResponsePacket(-107);
              }
            }
          }
          return;
        }
        WeightedObjectCache.reportClientError((Throwable) null, 0, "MGS2: " + SoundCache.formatInboundPacketDebug(90));
        GameKeyHandler.closeGameSocket((byte) 123);
    }

    private final void enableValueAcknowledgements(int param0) {
        if (param0 < 110) {
          this.field_p = 94;
        }
        GamePacketAndLoginState.field_f[1] = true;
    }

    private final void enableCommonPacketTypes(boolean param0, int param1) {
        GamePacketAndLoginState.field_f[3] = true;
        GamePacketAndLoginState.field_f[param1] = true;
        GamePacketAndLoginState.field_f[8] = param0;
        GamePacketAndLoginState.field_f[7] = true;
        GamePacketAndLoginState.field_f[0] = true;
        GamePacketAndLoginState.field_f[17] = true;
        GamePacketAndLoginState.field_f[16] = true;
    }

    private final void enableLeaderboardResponses(byte param0) {
        GamePacketAndLoginState.field_f[2] = true;
        if (param0 >= -52) {
          this.configureGamePacketTypes(111, true, true, true, true);
        }
    }

    final void startWithDefaultSize(byte param0, String param1, int param2) {
        try {
          this.readAppletParameters(480, param2, 640, 16813, param1);
          if (param0 >= -64) {
            GameShell.clearGameShellReferences(-86);
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ch.V(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final int reconnectAndResendRequests(byte param0) {
        int var2;
        if (param0 < 81) {
          this.field_q = 70;
        }
        var2 = this.attemptReconnect(-80);
        if (var2 == 0 ||
          1 == var2) {
          if (GamePacketAndLoginState.field_f[1]) {
            ByteArrayPoolSupport.resendPendingValueRequests(-101, 2);
          }
          if (GamePacketAndLoginState.field_f[2]) {
            DisplayModeAndClientState.resendPendingLeaderboardRequests(3, 0);
          }
          if (GamePacketAndLoginState.field_f[3]) {
            EmailFormatValidator.resendPendingAchievementRequests(-30422, 4);
          }
          if (GamePacketAndLoginState.field_f[4]) {
            ProgressRequestQueue.resendPendingProgressRequests(5, (byte) 40);
          }
          if (GamePacketAndLoginState.field_f[5]) {
            DualLinkNode.resendPendingByteArrayWrites(4, 6);
          }
          if (GamePacketAndLoginState.field_f[6]) {
            NineSliceFramePainter.resendPendingBytePairRequests(7, 7);
          }
          if (GamePacketAndLoginState.field_f[8]) {
            OverlayAndReflectionConfiguration.resetReflectionCheckQueue(-114);
          }
        }
        return var2;
    }

    private final void handleOpenUrlPacket(int param0) {
        int var2 = HyperlinkRenderer.field_a.readUnsignedByte(16383);
        int var3 = (var2 & 1) != 0 ? 1 : 0;
        if (param0 != -6) {
          this.pollAccountUiActions(true, 26);
        }
        int var4 = ConfirmedEmailAvailabilityValidator.field_o - 1;
        byte[] var5 = new byte[var4];
        HyperlinkRenderer.field_a.readCipheredBytes(var4, false, 0, var5);
        GameScreenState.openExternalUrl(var3 != 0, Cp1252AndAccountSupport.decodeCp1252Bytes(32200, var5), CachedArchiveSource.getActiveApplet((byte) 77), (byte) -25);
    }

    final void configureGamePacketTypes(int param0, boolean param1, boolean param2, boolean param3, boolean param4) {
        this.enableCommonPacketTypes(false, param0 ^ -19);
        if (param0 != -1) {
          this.field_q = 52;
        }
        if (param2) {
          this.enableValueAcknowledgements(113);
        }
        if (param1) {
          this.enableLeaderboardResponses((byte) -86);
        }
        if (param4) {
          this.enableProgressResponses((byte) -111);
        }
        if (param3) {
          this.enableSavedDataResponses((byte) 100);
        }
    }

    private final void initializePacketLengths(int param0) {
        if (param0 == -9165) {
          GameKeyboardAndMusicState.field_b[6] = -2;
          GameKeyboardAndMusicState.field_b[12] = -1;
          GameKeyboardAndMusicState.field_b[10] = -1;
          GameKeyboardAndMusicState.field_b[16] = -1;
          GameKeyboardAndMusicState.field_b[2] = -2;
          GameKeyboardAndMusicState.field_b[7] = -1;
          GameKeyboardAndMusicState.field_b[9] = -1;
          GameKeyboardAndMusicState.field_b[17] = -1;
          GameKeyboardAndMusicState.field_b[4] = -1;
          GameKeyboardAndMusicState.field_b[5] = -1;
          GameKeyboardAndMusicState.field_b[18] = 1;
          GameKeyboardAndMusicState.field_b[11] = -1;
          GameKeyboardAndMusicState.field_b[3] = -1;
          GameKeyboardAndMusicState.field_b[8] = -2;
          GameKeyboardAndMusicState.field_b[13] = -1;
          GameKeyboardAndMusicState.field_b[1] = 16;
          return;
        }
    }

    private final void readSessionCookieUpdate(int param0) {
        String var2 = PendingHighscoreSubmission.readSessionCookiePacketValue((byte) 107);
        AchievementResponsesAndAudioSettings.writeAppletSessionCookie(CachedArchiveSource.getActiveApplet((byte) 77), 1263, var2);
        if (param0 != 3) {
          this.initializeFramework(false, -56, 125, -69, 16, (byte) -87, 69, 98);
        }
    }

    final void updateLoginFlow(int param0) {
        int discarded$0 = 0;
        int discarded$1 = 0;
        boolean stackIn_11_1 = false;
        boolean stackIn_11_2 = false;
        Object stackIn_12_0;
        boolean stackIn_12_3;
        int var3;
        var3 = TrackController.field_F ? 1 : 0;
        if (param0 >= -90) {
          return;
        }
        if (DefaultTextWidgetRenderer.isMainUiReady(1)) {
          stackIn_11_1 = true;
          stackIn_11_2 = false;
          if (AccountCreationResultPanel.field_rb == null) {
            stackIn_12_0 = this;
            stackIn_12_3 = false;
          } else {
            stackIn_12_0 = this;
            stackIn_12_3 = true;
          }
          discarded$0 = this.processAccountUiActions(stackIn_11_1, stackIn_11_2, stackIn_12_3);
        } else {
          if (AlphaWidgetContainer.field_I >= 10) {
            if (!DefaultTextWidgetRenderer.isStartupLogoAnimationFinished(false)) {
              PendingReflectionCheck.advanceStartupLogoTick(250);
            } else {
              if (0 == LoginPanel.field_N) {
                discarded$1 = this.processAccountUiActions(true, false, false);
              } else {
                CameraDepthAndAccountState.pollAccountDialogInput((byte) -105, NodeHashTableIterator.field_c);
              }
            }
          }
        }
    }

    private final void readAppletParameters(int param0, int param1, int param2, int param3, String param4) {
        boolean stackIn_9_1 = false;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        Throwable decompiledCaughtException = null;
        String var6 = null;
        Exception var6_ref = null;
        RuntimeException var6_ref2 = null;
        String var7 = null;
        String var8 = null;
        String var9 = null;
        try {
          try {
            if (!this.allowAppletStartup((byte) 60)) {
              return;
            }
            if (param3 != 16813) {
              this.field_q = -89;
            }
            this.field_t = this.getCodeBase().getHost();
            var6 = this.field_t.toLowerCase();
            stackIn_9_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_v = stackIn_9_1;
            this.field_u = Integer.parseInt(this.getParameter("gameport1"));
            this.field_p = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_o = Integer.parseInt(var7);
            }
            this.field_q = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_w = Long.parseLong(this.getParameter("instanceid"));
            this.field_r = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_A = Integer.parseInt(var8);
            }
            if (this.field_A >= 5) {
              this.field_A = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_B = Integer.parseInt(var9);
            }
            ClientAudioAndAccountSetup.field_a = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(32, param1, this.field_q, param4, param2, param0, param3 ^ 16807);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            WeightedObjectCache.reportClientError((Throwable) ((Object) var6_ref), param3 ^ 16813, (String) null);
            this.showErrorPage("crash", (byte) 100);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_25_0 = var6_ref2;
          stackIn_25_1 = new StringBuilder().append("ch.O(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 < 78) {
          this.field_r = false;
        }
        return this.processAccountUiActions(true, true, param0);
    }

    private final int processAccountUiActions(boolean param0, boolean param1, boolean param2) {
        try {
          boolean stackIn_7_0 = false;
          int stackIn_16_0 = 0;
          boolean stackIn_16_1 = false;
          boolean stackIn_17_2 = false;
          Throwable decompiledCaughtException = null;
          int var4 = 0;
          int var5_int = 0;
          Exception var5 = null;
          String var7 = null;
          int var8 = 0;
          String var9 = null;
          String var10 = null;
          Boolean var11 = null;
          PacketBuffer var12 = null;
          int var5_intLifetime1;
          int var5_intLifetime2;
          var8 = TrackController.field_F ? 1 : 0;
          var4 = ValidatedTextField.pollAccountDialogAction(ModalDialog.field_F, NodeHashTableIterator.field_c, (byte) 95, param2);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            stackIn_7_0 = !param0;
            var5_int = Cp1252AndAccountSupport.pollAccountDetailsValidation(NamedRgbSpriteLoader.buildAccountNameLookupIdentifier(stackIn_7_0), (byte) -49, PendingAchievementQuery.buildAccountValidationIdentifier(93));
            if (var5_int != -1) {
              CheckboxButton.handleAccountValidationResult(AccountValidationAndDecoderState.field_a, var5_int, TextHotspotBounds.field_t, (byte) 105);
              TextHotspotBounds.field_t = null;
              AccountValidationAndDecoderState.field_a = null;
            }
            var11 = RichTextWidget.takeAccountResponseFlag(2);
            if (var11 != null) {
              HalfBlendRgbTriangleRasterizer.applyAccountValidationResponse(var11.booleanValue(), true);
            }
          }
          if (var4 == 2) {
            stackIn_16_0 = this.field_B;
            stackIn_16_1 = GuestPlayConfirmationForm.getPendingRegistrationOptIn(-4409);
            stackIn_17_2 = (param0) ? false : true;
            var5_intLifetime1 = GameServiceMode.pollAccountCreation(stackIn_16_0, stackIn_16_1, SliderWidget.getLoginPasswordText(stackIn_17_2), GameApplet.getAccountNameForValidation(6), EmailFormatValidator.getLoginIdentifierText(0), LevelCatalog.getPendingRegistrationAge((byte) -119), 0);
            if (var5_intLifetime1 != -1) {
              AlphaWidgetContainer.handleAccountCreationResponse(TextHotspotBounds.field_t, AccountValidationAndDecoderState.field_a, var5_intLifetime1, (byte) 113);
              TextHotspotBounds.field_t = null;
              AccountValidationAndDecoderState.field_a = null;
            }
          }
          if (var4 == 3) {
            if (-1 != LevelCatalog.field_c &&
              LevelCatalog.field_c != 0) {
              LevelCatalog.field_c = -1;
              ClientAudioAndAccountSetup.resetArchiveConnectionErrors(true);
            }
            if (!param1) {
              var5_intLifetime2 = SocketArchiveRequestConnection.pollGameLogin(this.field_v, false, EmailFormatValidator.getLoginIdentifierText(0), SliderWidget.getLoginPasswordText(false), 113, this.field_B);
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  AccountNameAvailabilityValidator.handleGameLoginResult(-114, var5_intLifetime2, TextHotspotBounds.field_t);
                  TextHotspotBounds.field_t = null;
                } else {
                  TextHotspotBounds.field_p = ClientException.field_e;
                  ActiveLevel.finishAccountRequest(-45);
                  LoginPanel.field_N = 10;
                  RegistrationAgreementPane.field_D = false;
                }
              }
            } else {
              PcmSoundEffectVolumeEntry.field_i = false;
            }
          }
          if (var4 == 4) {
            if (PackedTrackCellDirection.field_i) {
              LeaderboardRequestAndAccountSupport.clearAppletSessionCookie(0, CachedArchiveSource.getActiveApplet((byte) 77));
            } else {
              RegistrationAgreementPane.field_D = true;
              LoginPanel.field_N = 10;
            }
          }
          if (5 == var4) {
            AccountNameAvailabilityValidator.openQuitPage(CachedArchiveSource.getActiveApplet((byte) 77), (byte) -9);
          }
          if (var4 == 6 &&
            BufferedSocket.field_d) {
            LoginPanel.field_N = 10;
          }
          if (var4 == 7) {
            GrowableIntArray.openServerListPage(!param0, CachedArchiveSource.getActiveApplet((byte) 77));
          }
          if (var4 == 8) {
            LeaderboardRequestAndAccountSupport.clearAppletSessionCookie(0, CachedArchiveSource.getActiveApplet((byte) 77));
          }
          if (var4 == 9) {
            CheckmarkCheckboxRenderer.openSupportPage(-9969, CachedArchiveSource.getActiveApplet((byte) 77));
          }
          if (var4 == 10) {
            LevelView.field_C.writeCipheredByte(17, 7);
          }
          if (var4 == 11) {
            ChatMessageRecord.reloadAppletPage(CachedArchiveSource.getActiveApplet((byte) 77), -1);
          }
          if (var4 == 12) {
            RankingResponseHandler.openAppletRelativePage(GameStringTable.getPendingAccountPagePath(true), CachedArchiveSource.getActiveApplet((byte) 77), -104);
          }
          if (13 == var4) {
            try {
              if (null == MenuLevelViews.field_c) {
                MenuLevelViews.field_c = new AsyncUrlDownload(ClientPlatformState.field_c, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (MenuLevelViews.field_c.pollDownloadCompletion((byte) 77)) {
                var12 = MenuLevelViews.field_c.getDownloadedResponse(-5);
                if (var12 == null) {
                  var9 = (String) null;
                  LoginCredentials.onCountryListResponse((String) null, (byte) 110);
                } else {
                  var7 = PlayerNameAndScoreState.decodeCp1252String(0, -129, var12.payload, var12.position);
                  LoginCredentials.onCountryListResponse(var7, (byte) 92);
                }
                MenuLevelViews.field_c = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              WeightedObjectCache.reportClientError((Throwable) ((Object) var5), 0, "S1");
              var10 = (String) null;
              LoginCredentials.onCountryListResponse((String) null, (byte) 42);
              MenuLevelViews.field_c = null;
            }
          }
          if (!param0) {
            this.dispatchCommonPacket((byte) -20);
          }
          if (var4 == 15) {
            LoginPanel.field_N = 10;
          }
          if (var4 == 16) {
            return 1;
          }
          if (17 == var4) {
            return 2;
          }
          return 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final int attemptReconnect(int param0) {
        int var2;
        int var3;
        if (this.field_e) {
          return -1;
        }
        if (!IntrusiveNode.isGameSessionConnected(96)) {
          return -1;
        }
        if (PcmSoundEffectVolumeEntry.field_i) {
          return -1;
        }
        var2 = SocketArchiveRequestConnection.pollGameLogin(this.field_v, true, EmailFormatValidator.getLoginIdentifierText(0), SliderWidget.getLoginPasswordText(false), 78, this.field_B);
        if (var2 == -1) {
          return -1;
        }
        if (var2 != 0 &&
          1 != var2) {
          if (!PlayerNameAndScoreState.field_a) {
            this.showErrorPage("reconnect", (byte) 100);
          }
          var3 = 8 % ((param0 + 14) / 33);
          SecondaryNodeDequeIterator.beginReconnectFlow(-28717);
          AccountNameAvailabilityValidator.handleGameLoginResult(-100, var2, TextHotspotBounds.field_t);
          PcmSoundEffectVolumeEntry.field_i = true;
          ProgressDialog.field_eb = ChatHistoryUpdates.correctedCurrentTimeMillis(false) + 15000L;
          return var2;
        }
        if (LoginPanel.field_N != 11) {
          return var2;
        }
        if (LevelCatalog.field_c != 0) {
          return var2;
        }
        ActiveLevel.finishAccountRequest(-128);
        return var2;
    }

    final static void restoreRasterState(int param0) {
        SavedRasterState var1 = (SavedRasterState) (RichTextLayout.field_j.removeLast((byte) -82));
        if (var1 != null) {
          int var2 = -73 % ((-24 - param0) / 38);
          SoftwareRasterizer.setRasterBuffer(var1.field_l, var1.field_j, var1.field_n);
          SoftwareRasterizer.setClip(var1.field_q, var1.field_m, var1.field_k, var1.field_i);
          var1.field_l = null;
          CachedArchiveSource.field_q.addLast((byte) -111, var1);
          return;
        }
        throw new IllegalStateException();
    }

    final void serviceFramework(byte param0, boolean param1) {
        int stackIn_24_0 = 0;
        String stackIn_100_0 = null;
        boolean stackIn_101_1 = false;
        boolean stackIn_104_2 = false;
        int stackIn_135_0 = 0;
        int var3;
        java.awt.Container var4_ref_java_awt_Container;
        int var4;
        java.awt.Dimension var5;
        int var6;
        int var4Lifetime1;
        int var4Lifetime2;
        var6 = TrackController.field_F ? 1 : 0;
        var3 = 110 % ((param0 + 46) / 32);
        if (AsyncRequest.field_u != null) {
          if (AccountCreationResultPanel.field_rb == null) {
            var4_ref_java_awt_Container = PacketBuffer.getActiveAppletContainer((byte) -128);
            var5 = var4_ref_java_awt_Container.getSize();
            AsyncRequest.field_u.setRequestedSize(0, var5.width, var5.height);
          }
          AsyncRequest.field_u.updateViewport(true);
        }
        QuickChatPhraseDefinition.publishKeyState(16473);
        AlternateBase37LoginCredentials.publishInputState((byte) 66);
        if (!IterableNodeHashTable.shouldContinueClientStartup(-107) &&
          LoginPanel.field_N != 11) {
          AccountRegistrationPanel.pollGameModalInput(123);
        }
        if (null != WidgetThemeAndTooltipStyle.field_l) {
          NodeHashTableIterator.field_c = WidgetThemeAndTooltipStyle.field_l.pollRotation(86);
        }
        if (RotarySelectorRenderer.isGameSessionConnected(3100)) {
          var4 = BufferedCacheFile.getConfiguredTickRate(-14496) * 1200;
          if (this.field_s ||
            !(GameScreen.getDialogBottom((byte) -29) <= var4) &&
            !(InboundPacketAndTextSupport.getPendingRequestTickCount(0) <= var4)) {
            this.field_s = false;
            GameKeyHandler.closeGameSocket((byte) 112);
            SecondaryNodeDequeIterator.beginReconnectFlow(-28717);
            AccountNameAvailabilityValidator.handleGameLoginResult(-93, 2, PackedTrackCellDirection.field_k);
            QuickChatParameterLookup.checkQuickChatInitializationGuard(9888);
            PcmSoundEffectVolumeEntry.field_i = true;
            ProgressDialog.field_eb = 15000L + ChatHistoryUpdates.correctedCurrentTimeMillis(false);
          }
        }
        if (-1 == LevelCatalog.field_c ||
          0 == LevelCatalog.field_c) {
          stackIn_24_0 = (-1 != LevelCatalog.field_c) ? 0 : 1;
          var4Lifetime1 = stackIn_24_0;
          LevelCatalog.field_c = ClientException.pollArchiveConnection((byte) 104);
          if (var4Lifetime1 != 0 &&
            LevelCatalog.field_c == 0 &&
            LoginPanel.field_N == 11 &&
            !IntrusiveNode.isGameSessionConnected(76)) {
            ActiveLevel.finishAccountRequest(-96);
          }
          if (LevelCatalog.field_c != -1 &&
            LevelCatalog.field_c != 0) {
            ProgressDialog.field_eb = 15000L + ChatHistoryUpdates.correctedCurrentTimeMillis(false);
          }
        }
        if (LevelCatalog.field_c != -1 &&
          LevelCatalog.field_c != 0) {
          if (AlphaWidgetContainer.field_I >= 10) {
            if (LoginPanel.field_N >= 10) {
              SecondaryNodeDequeIterator.beginReconnectFlow(-28717);
              if (LevelCatalog.field_c != 3) {
                if (LevelCatalog.field_c != 4) {
                  if (2 != LevelCatalog.field_c) {
                    if (LevelCatalog.field_c != 5) {
                      AccountNameAvailabilityValidator.handleGameLoginResult(-107, 256, RichTextWidget.field_J);
                    } else {
                      AccountNameAvailabilityValidator.handleGameLoginResult(-91, 5, CommonInterfaceAssets.field_a);
                    }
                  } else {
                    AccountNameAvailabilityValidator.handleGameLoginResult(-71, 256, ResizableModalDialog.field_I);
                  }
                } else {
                  AccountNameAvailabilityValidator.handleGameLoginResult(-76, 256, ProxySocketConnector.field_f);
                }
              } else {
                AccountNameAvailabilityValidator.handleGameLoginResult(-80, 256, DisplayNameSelectionPanel.field_G);
              }
              PcmSoundEffectVolumeEntry.field_i = true;
            }
          } else {
            if (3 != LevelCatalog.field_c) {
              if (LevelCatalog.field_c == 4) {
                this.showErrorPage("js5io", (byte) 100);
              } else {
                if (2 != LevelCatalog.field_c) {
                  if (5 == LevelCatalog.field_c) {
                    this.showErrorPage("outofdate", (byte) 100);
                  } else {
                    this.showErrorPage("js5connect", (byte) 100);
                  }
                } else {
                  this.showErrorPage("js5connect_full", (byte) 100);
                }
              }
            } else {
              this.showErrorPage("js5crc", (byte) 100);
            }
          }
        }
        if ((LevelCatalog.field_c != -1 &&
          0 != LevelCatalog.field_c ||
          IntrusiveNode.isGameSessionConnected(124)) &&
          ProgressDialog.field_eb <= ChatHistoryUpdates.correctedCurrentTimeMillis(false)) {
          PcmSoundEffectVolumeEntry.field_i = false;
          if (-1 != LevelCatalog.field_c &&
            LevelCatalog.field_c != 0) {
            LevelCatalog.field_c = -1;
            ClientAudioAndAccountSetup.resetArchiveConnectionErrors(true);
          }
        }
        if (LevelCatalog.field_c == 0 &&
          !IntrusiveNode.isGameSessionConnected(38)) {
          GrowableIntArray.field_i = false;
        }
        if (AlphaWidgetContainer.field_I == 0 &&
          HighlightedTextWidgetRenderer.pollMasterArchiveIndex((byte) 55)) {
          AlphaWidgetContainer.field_I = 1;
        }
        if (AlphaWidgetContainer.field_I == 1) {
          if (ModalDialog.field_F != 0) {
            HuffmanTextDecoder.field_b = GameScreenMenuLayout.openGameResourceArchive(EmailAndRasterSupport.field_a, (byte) -70);
          }
          PendingByteArrayWrite.field_i = WeightedObjectCacheEntry.createConfiguredArchive(MeshMaterial.field_c, 98, false, 1, true);
          MidiVoice.field_x = WeightedObjectCacheEntry.createConfiguredArchive(DisplayModeAndClientState.field_b, 98, false, 1, true);
          SingleChildWidgetContainer.field_G = WeightedObjectCacheEntry.createConfiguredArchive(InterfaceFontAndSpriteResources.field_b, 98, false, 1, true);
          StartupProgressPainter.field_b = MidiVoice.field_x;
          RichTextWidget.field_L = PendingByteArrayWrite.field_i;
          AlphaWidgetContainer.field_I = 2;
        }
        if (AlphaWidgetContainer.field_I == 2) {
          if (null != HuffmanTextDecoder.field_b &&
            HuffmanTextDecoder.field_b.ensureIndexLoaded(-25)) {
            if (HuffmanTextDecoder.field_b.hasGroupName("", (byte) -125)) {
              if (HuffmanTextDecoder.field_b.tryLoadGroupByName("", (byte) -3)) {
                GuestPlayConfirmationForm.loadSharedInterfaceText((byte) -114, HuffmanTextDecoder.field_b);
                HuffmanTextDecoder.field_b = null;
                SpriteBackedWidgetStyle.resetFrameTimingHistory(83);
              }
            } else {
              HuffmanTextDecoder.field_b = null;
            }
          }
          if (HuffmanTextDecoder.field_b == null) {
            AlphaWidgetContainer.field_I = 3;
          }
        }
        if (AlphaWidgetContainer.field_I == 3 &&
          EmailFormatValidator.areStartupUiAssetsReady(PendingByteArrayWrite.field_i, MidiVoice.field_x, (byte) -112, SingleChildWidgetContainer.field_G) &&
          RasterBuffer.tryLoadAllArchiveGroups(-25, SingleChildWidgetContainer.field_G)) {
          AccountServiceResult.clearLoadingBarResources((byte) -98);
          LevelGrid.checkResetGuard((byte) -51);
          SpriteBackedWidgetStyle.field_k = LevelCatalog.field_a;
          BufferedSocket.field_d = false;
          IntHashTable.initializeAccountInterface(PackedTrackCellDirection.field_i, PendingByteArrayWrite.field_i, MidiVoice.field_x, SingleChildWidgetContainer.field_G, -28484);
          if (StripedProgressWidget.field_B ||
            null != ArchiveLoadingProgress.field_h) {
            stackIn_100_0 = ArchiveLoadingProgress.field_h;
            stackIn_101_1 = !(StripedProgressWidget.field_B);
            stackIn_104_2 = !(StripedProgressWidget.field_B);
            ClientAudioAndAccountSetup.openAccountForm(stackIn_100_0, stackIn_101_1, stackIn_104_2, 0);
          }
          if (ClientAudioAndAccountSetup.field_a) {
            MouseXAndInputSupport.showProgressDialogAndSetAction(4);
          }
          if (null == MatchingFieldValidator.field_n) {
            MatchingFieldValidator.field_n = ResizableModalDialog.getSoundEffectsMixer(11782);
            MidiInstrumentEnvelope.field_e = CanvasInputAndProgressSupport.getAudioBufferDurationMillis(-12364);
          }
          SingleChildWidgetContainer.initializeStartupLogoAnimation(MatchingFieldValidator.field_n, MidiInstrumentEnvelope.field_e, (byte) 52, SingleChildWidgetContainer.field_G);
          SingleChildWidgetContainer.field_G = null;
          MidiVoice.field_x = null;
          PendingByteArrayWrite.field_i = null;
          ButtonWidget.checkAppletUsernameParameter((java.applet.Applet) (this), (byte) 33);
          SpriteBackedWidgetStyle.resetFrameTimingHistory(-80);
          AlphaWidgetContainer.field_I = 10;
        }
        if (10 == AlphaWidgetContainer.field_I) {
          if (ModalDialog.field_F != 0) {
            CheckboxButton.field_I = GameScreenMenuLayout.openGameResourceArchive(SecondaryNodeDeque.field_b, (byte) -74);
          }
          AlphaWidgetContainer.field_I = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (AlphaWidgetContainer.field_I == 11) {
          if (null != CheckboxButton.field_I && (!CheckboxButton.field_I.ensureIndexLoaded(-47) ||
            !CheckboxButton.field_I.tryLoadAllGroups((byte) 48))) {
            OverlayAndLoadingStatus.setLoadingStatus(128, 0.0f, InheritableWidgetStyle.formatArchiveLoadingProgress(ArchiveIndex.field_t, CheckboxButton.field_I, 2147483647, ClientAudioAndAccountSetup.field_c));
            decompiledFrameRemainder0 = false;
          }
          else {
            LeaderboardPlayerName.field_e = true;
            AlphaWidgetContainer.field_I = 12;
          }
        }
        if (AlphaWidgetContainer.field_I == 12 &&
          !LeaderboardPlayerName.field_e) {
          AlphaWidgetContainer.field_I = 13;
        }
        if (13 == AlphaWidgetContainer.field_I) {
          var4Lifetime2 = 1;
          if (FrameTimer.field_b != null) {
            stackIn_135_0 = (!FrameTimer.field_b.pollArchiveLoadingStages(true)) ? 0 : 1;
            var4Lifetime2 = stackIn_135_0;
            OverlayAndLoadingStatus.setLoadingStatus(128, FrameTimer.field_b.field_i, FrameTimer.field_b.field_a);
          }
          if (var4Lifetime2 != 0) {
            AlphaWidgetContainer.field_I = 20;
          }
        }
        if (!param1 &&
          RotatedTrackSpriteFrames.field_c) {
          CanvasInputAndProgressSupport.detachCanvasInputListeners(-32652, QuickChatPhraseCache.field_f);
          this.replaceGameCanvas(-80);
          DelegatingCanvas.attachCanvasInputListeners(true, QuickChatPhraseCache.field_f);
        }
        if (GamePacketAndLoginState.field_f[8]) {
          ChatMessageRecord.writeReadyReflectionCheckResponses(true);
        }
    }

    private final void enableProgressResponses(byte param0) {
        GamePacketAndLoginState.field_f[4] = true;
        int var2 = 37 % ((-49 - param0) / 56);
    }

    final void initializeFramework(boolean param0, int param1, int param2, int param3, int param4, byte param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        ModalDialog.field_F = this.field_A;
        HalfBlendRgbTriangleRasterizer.selectLocalizedClientMessages(ModalDialog.field_F, (byte) -29);
        if (param5 != 3) {
          this.field_u = 81;
        }
        GameConnectionSetup.initializeGameConnectionState(this.field_t, this.field_w, this.field_p, param3, 5000, this.field_o, this.field_u, 5000, true, ClientPlatformState.field_c, param0, ModalDialog.field_F, this.field_q, this.field_r);
        FrameTimer.initializeArchiveServices(this.field_u, ClientPlatformState.field_c, ModalDialog.field_F, this.field_q, this.field_t, this.field_o, param3, 101, this.field_p);
        MouseXAndInputSupport.configureClientKeyCodeTable(false);
        WidgetThemeAndTooltipStyle.field_l = LogoMaterialsAndBase37Alphabet.createMouseWheelInput(124);
        DelegatingCanvas.attachCanvasInputListeners(true, QuickChatPhraseCache.field_f);
        DisplayModeAndClientState.field_b = param4;
        MeshMaterial.field_c = param1;
        InterfaceFontAndSpriteResources.field_b = param6;
        SecondaryNodeDeque.field_b = param2;
        EmailAndRasterSupport.field_a = param7;
        this.initializePacketLengths(param5 - 9168);
        PendingAchievementQuery.clearClientFeatureFlags(-31574);
    }

    public static void clearGameShellReferences(int param0) {
        field_n = null;
        if (param0 != -8511) {
          GameShell.restoreRasterState(-32);
        }
        field_z = (byte[][]) null;
        field_y = null;
    }

    private final void enableSavedDataResponses(byte param0) {
        GamePacketAndLoginState.field_f[5] = true;
        if (param0 < 94) {
          this.field_t = (String) null;
        }
    }

    protected GameShell() {
    }

    static {
        pressY = 0;
        field_z = new byte[250][];
        field_y = new int[8192];
    }
}
