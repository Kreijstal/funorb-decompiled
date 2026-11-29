/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class GameClientBase extends GameApplet {
    private int field_D;
    private boolean field_A;
    static int[] field_y;
    static String field_z;
    private int field_v;
    static String field_r;
    private boolean field_t;
    private int field_C;
    String field_w;
    private int field_s;
    private long field_q;
    private int field_x;
    private boolean field_B;
    private int field_u;

    private final void setAccountPacketHandlerEnabled(boolean param0) {
        NoticeTextAndSoundState.field_a[1] = param0;
    }

    final static boolean isOfflineMode(int param0) {
        if (param0 >= -64) {
          field_z = (String) null;
        }
        return ResourceArchive.field_q;
    }

    private final void initializePacketLengths(int param0) {
        InterfaceAndGamePacketState.field_h[8] = -2;
        InterfaceAndGamePacketState.field_h[16] = -1;
        InterfaceAndGamePacketState.field_h[17] = -1;
        InterfaceAndGamePacketState.field_h[5] = -1;
        InterfaceAndGamePacketState.field_h[9] = -1;
        InterfaceAndGamePacketState.field_h[13] = -1;
        InterfaceAndGamePacketState.field_h[11] = -1;
        InterfaceAndGamePacketState.field_h[18] = 1;
        InterfaceAndGamePacketState.field_h[7] = -1;
        InterfaceAndGamePacketState.field_h[2] = -2;
        InterfaceAndGamePacketState.field_h[4] = -1;
        InterfaceAndGamePacketState.field_h[1] = 16;
        InterfaceAndGamePacketState.field_h[3] = -1;
        InterfaceAndGamePacketState.field_h[10] = -1;
        if (param0 != 256) {
          this.updateLoginFlow(-16);
        }
        InterfaceAndGamePacketState.field_h[6] = -2;
        InterfaceAndGamePacketState.field_h[12] = -1;
    }

    public static void clearArchiveAndStatusResources(int param0) {
        if (param0 <= 90) {
          GameClientBase.isOfflineMode(-54);
        }
        field_y = null;
        field_r = null;
        field_z = null;
    }

    final void serviceFramework(int param0, boolean param1) {
        int stackIn_23_0 = 0;
        boolean stackIn_102_0 = false;
        int stackIn_104_1 = 0;
        boolean stackIn_105_2 = false;
        int stackIn_136_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = TorChallenge.field_F ? 1 : 0;
        if (null != ArchiveIndex.field_h) {
          if (null == AppletAndFullscreenState.field_d) {
            var6 = SecondaryNodeDeque.getEmbeddedGameContainer(4);
            var4 = var6.getSize();
            ArchiveIndex.field_h.setRequestedSize(var4.width, 122, var4.height);
          }
          ArchiveIndex.field_h.updateViewport(2);
        }
        KeyboardAndLoginSupport.consumeKeyboardQueue(-11);
        TowerPassageAndCombatState.snapshotPointerInput(30210);
        if (!CheckboxWidget.shouldDrawStartupScreen((byte) 99) &&
          11 != WidgetStyleLayer.field_c) {
          SecondaryNodeDeque.processGameDialogInput(false);
        }
        if (AccountServiceResult.field_l != null) {
          MarkerSliderWidget.field_X = AccountServiceResult.field_l.pollRotation((byte) 29);
        }
        if (AchievementAndSavedProgressSupport.isGameSocketLoggedIn(4)) {
          var3 = ClientTimingAndPlayback.getConfiguredTickRate(-118) * 1200;
          if (this.field_t ||
            !(MusicPatchPcmStream.getKeyboardIdleTicks(-35) <= var3) &&
            !(FullscreenNoticeType.getMouseIdleTicks(-10365) <= var3)) {
            this.field_t = false;
            GameSocketAndScoreSupport.closeGameSocket(-126);
            ConfirmedEmailAvailabilityValidator.enterReconnectState(10);
            KeyboardAndLoginSupport.handleGameLoginResult(-1, 2, TowerSoundAndEffectState.field_a);
            GameApplet.onGameSocketIdleTimeout(-13);
            EditableTextField.field_Z = true;
            HighscoreSubmission.field_y = 15000L + ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
          }
        }
        if (TowerProjectionSetup.field_b == -1 ||
          TowerProjectionSetup.field_b == 0) {
          stackIn_23_0 = (-1 != TowerProjectionSetup.field_b) ? 0 : 1;
          var3Lifetime1 = stackIn_23_0;
          TowerProjectionSetup.field_b = NanoFrameTimer.pollArchiveConnections(0);
          if (var3Lifetime1 != 0 &&
            TowerProjectionSetup.field_b == 0 &&
            WidgetStyleLayer.field_c == 11 &&
            !ConnectionAndVolumeSupport.shouldReconnectGameSocket(-26375)) {
            CheckboxRenderer.showConnectionFailure(112);
          }
          if (-1 != TowerProjectionSetup.field_b &&
            TowerProjectionSetup.field_b != 0) {
            HighscoreSubmission.field_y = 15000L + ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
          }
        }
        if (-1 != TowerProjectionSetup.field_b &&
          TowerProjectionSetup.field_b != 0) {
          if (NameSuggestionsPanel.field_K < 10) {
            if (3 == TowerProjectionSetup.field_b) {
              this.redirectToErrorPage((byte) -105, "js5crc");
            } else {
              if (TowerProjectionSetup.field_b != 4) {
                if (TowerProjectionSetup.field_b != 2) {
                  if (TowerProjectionSetup.field_b != 5) {
                    this.redirectToErrorPage((byte) -99, "js5connect");
                  } else {
                    this.redirectToErrorPage((byte) -126, "outofdate");
                  }
                } else {
                  this.redirectToErrorPage((byte) -108, "js5connect_full");
                }
              } else {
                this.redirectToErrorPage((byte) -111, "js5io");
              }
            }
          } else {
            if (WidgetStyleLayer.field_c >= 10) {
              ConfirmedEmailAvailabilityValidator.enterReconnectState(10);
              if (TowerProjectionSetup.field_b != 3) {
                if (TowerProjectionSetup.field_b == 4) {
                  KeyboardAndLoginSupport.handleGameLoginResult(-1, 256, RadialSelectorWidget.field_R);
                } else {
                  if (2 == TowerProjectionSetup.field_b) {
                    KeyboardAndLoginSupport.handleGameLoginResult(-1, 256, EmailValidationError.field_b);
                  } else {
                    if (TowerProjectionSetup.field_b != 5) {
                      KeyboardAndLoginSupport.handleGameLoginResult(-1, 256, LevelResultSubmission.field_r);
                    } else {
                      KeyboardAndLoginSupport.handleGameLoginResult(-1, 5, AccountInputValue.field_d);
                    }
                  }
                }
              } else {
                KeyboardAndLoginSupport.handleGameLoginResult(-1, 256, Bzip2State.field_y);
              }
              EditableTextField.field_Z = true;
            }
          }
        }
        if ((TowerProjectionSetup.field_b != -1 &&
          TowerProjectionSetup.field_b != 0 ||
          ConnectionAndVolumeSupport.shouldReconnectGameSocket(-26375)) &&
          HighscoreSubmission.field_y <= ClientTimingAndPlayback.correctedCurrentTimeMillis(256)) {
          EditableTextField.field_Z = false;
          if (TowerProjectionSetup.field_b != -1 &&
            TowerProjectionSetup.field_b != 0) {
            TowerProjectionSetup.field_b = -1;
            LoginAndClientSupport.resetArchiveConnectionErrors(-113);
          }
        }
        if (TowerProjectionSetup.field_b == 0 &&
          !ConnectionAndVolumeSupport.shouldReconnectGameSocket(-26375)) {
          AmbientSoundController.field_d = false;
        }
        if (NameSuggestionsPanel.field_K == 0 &&
          AchievementPopupEntry.loadArchiveMasterIndex(-1)) {
          NameSuggestionsPanel.field_K = 1;
        }
        if (1 == NameSuggestionsPanel.field_K) {
          if (EnemyIndexAndChatSupport.field_b != 0) {
            FieldValidationStatus.field_f = ProgressDialog.openCachedGameArchive(FieldValidationStatus.field_c, -1);
          }
          IntrusiveDeque.field_a = ProxySocketConnector.openArchiveWithCacheOptions(false, 1, 88, LoginAndHighscoreState.field_a, true);
          MatchingFieldValidator.field_p = ProxySocketConnector.openArchiveWithCacheOptions(false, 1, -116, RegistrationAgreementPane.field_P, true);
          FrameTimer.field_b = ProxySocketConnector.openArchiveWithCacheOptions(false, 1, -20, ReflectionCheckRequest.field_w, true);
          AccountAndRankingSupport.field_f = IntrusiveDeque.field_a;
          FullscreenFocusCanvas.field_g = MatchingFieldValidator.field_p;
          NameSuggestionsPanel.field_K = 2;
        }
        if (NameSuggestionsPanel.field_K == 2) {
          if (FieldValidationStatus.field_f != null &&
            FieldValidationStatus.field_f.ensureIndexLoaded(-7957)) {
            if (FieldValidationStatus.field_f.hasGroupName((byte) -39, "")) {
              if (FieldValidationStatus.field_f.tryLoadGroupByName(5, "")) {
                LocalizedClientText.loadSharedInterfaceText(-3798, FieldValidationStatus.field_f);
                FieldValidationStatus.field_f = null;
                ClientTimingAndPacketState.resetFrameTiming(104);
              }
            } else {
              FieldValidationStatus.field_f = null;
            }
          }
          if (FieldValidationStatus.field_f == null) {
            NameSuggestionsPanel.field_K = 3;
          }
        }
        if (NameSuggestionsPanel.field_K == 3 &&
          EmailAndAppletSupport.areStartupUiAssetsReady(MatchingFieldValidator.field_p, FrameTimer.field_b, (byte) -100, IntrusiveDeque.field_a) &&
          SpriteDecodeAndPreviewSupport.tryLoadAllArchiveGroups(30, FrameTimer.field_b)) {
          TowerAndPanelRenderSupport.clearStartupRenderReferences(76);
          LoadingStatusAndSavePackets.runClientStartupHook(0);
          LoadingStatusAndSavePackets.field_b = BufferedSocket.field_m;
          TowerAndBossState.field_g = false;
          ValidatedTextField.initializeAccountInterface(IntrusiveDeque.field_a, (byte) -23, LoginPanel.field_S, FrameTimer.field_b, MatchingFieldValidator.field_p);
          if (InterfaceAndGamePacketState.field_j ||
            LevelEntity.field_bb != null) {
            stackIn_102_0 = !(InterfaceAndGamePacketState.field_j);
            stackIn_104_1 = -24;
            stackIn_105_2 = !(InterfaceAndGamePacketState.field_j);
            ResizableModalDialog.showLoginDialogWithIntGuard(stackIn_102_0, stackIn_104_1, stackIn_105_2, LevelEntity.field_bb);
          }
          if (ViewportSizingController.field_h) {
            AchievementAndSavedProgressSupport.showOfflineTransitionProgress((byte) -116);
          }
          if (null == ShortValueRequest.field_k) {
            ShortValueRequest.field_k = IntrusiveDeque.getSharedPcmMixer(-944);
            DisplayMode.field_a = ArchiveAndInterfaceSupport.getAudioBufferDurationMillis(38);
          }
          ResizableModalDialog.prepareStartupLogoSequence((byte) 127, ShortValueRequest.field_k, DisplayMode.field_a, FrameTimer.field_b);
          FrameTimer.field_b = null;
          MatchingFieldValidator.field_p = null;
          IntrusiveDeque.field_a = null;
          HuffmanDecoder.checkAppletUsernameParameter((java.applet.Applet) (this), -109);
          ClientTimingAndPacketState.resetFrameTiming(127);
          NameSuggestionsPanel.field_K = 10;
        }
        if (NameSuggestionsPanel.field_K == 10) {
          if (EnemyIndexAndChatSupport.field_b != 0) {
            ClientException.field_e = ProgressDialog.openCachedGameArchive(EmailLoginCredentials.field_j, -1);
          }
          NameSuggestionsPanel.field_K = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (NameSuggestionsPanel.field_K == 11) {
          if (ClientException.field_e != null && (!ClientException.field_e.ensureIndexLoaded(-7957) ||
            !ClientException.field_e.tryLoadAllGroups((byte) 79))) {
            AssetAndAccountSupport.setLoadingProgress(ValidationStatusIcon.formatArchiveLoadingProgress(ClientTimingAndPlayback.field_f, ClientException.field_e, LoopingSoundAndInputSupport.field_g, 256), (byte) -125, 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            NameSuggestionsPanel.field_K = 12;
            LevelProgressRequest.field_k = true;
          }
        }
        if (12 == NameSuggestionsPanel.field_K &&
          !LevelProgressRequest.field_k) {
          NameSuggestionsPanel.field_K = 13;
        }
        if (NameSuggestionsPanel.field_K == 13) {
          var3Lifetime2 = 1;
          if (RankingAndTowerRenderState.field_h != null) {
            stackIn_136_0 = (!RankingAndTowerRenderState.field_h.pollArchiveRequirements(0)) ? 0 : 1;
            var3Lifetime2 = stackIn_136_0;
            AssetAndAccountSupport.setLoadingProgress(RankingAndTowerRenderState.field_h.field_c, (byte) -125, RankingAndTowerRenderState.field_h.field_d);
          }
          if (var3Lifetime2 != 0) {
            NameSuggestionsPanel.field_K = 20;
          }
        }
        if (!param1 &&
          LoadingStatusAndSavePackets.field_c) {
          BufferedCacheFile.detachCanvasInputListeners((byte) -104, LabeledWidgetContainer.field_P);
          this.recreateGameCanvas(-72);
          SpriteLoader.attachCanvasInputListeners(LabeledWidgetContainer.field_P, false);
        }
        if (NoticeTextAndSoundState.field_a[8]) {
          TextFieldValidator.writePendingReflectionReplies(102);
        }
        if (param0 >= -74) {
          this.field_v = -55;
        }
    }

    private final void enablePacketFour(byte param0) {
        NoticeTextAndSoundState.field_a[4] = true;
        if (param0 != 87) {
          this.dispatchCommonPacket(-128);
        }
    }

    final void configureGamePacketHandlers(boolean param0, boolean param1, boolean param2, boolean param3, boolean param4) {
        this.enableDefaultPacketHandlers(32457, param4);
        if (param1) {
          this.setAccountPacketHandlerEnabled(!param4 ? true : false);
        }
        if (param3) {
          this.enablePacketTwo(-95);
        }
        if (param2) {
          this.enablePacketFour((byte) 87);
        }
        if (param0) {
          this.enablePacketFive((byte) -115);
        }
    }

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    final void dispatchCommonPacket(int param0) {
        boolean stackIn_33_0 = false;
        int var2;
        ReceivedChatMessage var3;
        int var4;
        var4 = TorChallenge.field_F ? 1 : 0;
        var2 = TowerPassageAndCombatState.field_g;
        if (param0 != 5000) {
          return;
        }
        if (64 > var2 &&
          NoticeTextAndSoundState.field_a[var2]) {
          if (var2 == 0) {
            return;
          }
          if (var2 == 1) {
            QuickChatPhrase.readShortValueResponse(108);
          } else {
            if (2 == var2) {
              CheckboxWidget.readHighscoreResponse((byte) -117);
            } else {
              if (var2 == 3) {
                SectorCacheStore.readAchievementResponse((byte) -64);
              } else {
                if (var2 != 4) {
                  if (var2 != 5) {
                    if (var2 != 6) {
                      if (var2 == 7) {
                        this.readSessionCookieUpdate(17);
                      } else {
                        if (var2 != 8) {
                          if (var2 != 16) {
                            if (11 != var2 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                ContactAndAchievementSupport.handleContactListPacket(param0 ^ 5116);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenUrlPacket(param0 ^ -15709);
                                return;
                              }
                              if (var2 == 18) {
                                SpriteAndPanelRenderSupport.clearLoginResponseFlagFromPacket((byte) -44);
                                return;
                              }
                              WhirlpoolHasher.reportClientError("MGS1: " + PacketDiagnostics.formatIncomingPacketDiagnostics(-13299), (Throwable) null, (byte) -52);
                              GameSocketAndScoreSupport.closeGameSocket(param0 - 5101);
                              return;
                            }
                            stackIn_33_0 = (var2 == 12);
                            var3 = ArchiveSourceManager.decodeIncomingChatMessage(stackIn_33_0, true);
                            EnemyIndexAndChatSupport.handleIncomingChatMessage(param0 ^ 5001, var3);
                          } else {
                            GameProgressAndPlayerNameSupport.readLocalDisplayName((byte) 7);
                          }
                        } else {
                          LabeledWidgetContainer.readAndQueueReflectionCheckRequest(PcmOutputWorker.field_i, (byte) 121, ArchiveRequest.field_u, ClientTimingAndPacketState.field_b);
                        }
                      }
                    } else {
                      AccountAndRankingSupport.readRankingResponse(5427);
                    }
                  } else {
                    NetworkArchiveRequest.readSavedGameResponse(-123);
                  }
                } else {
                  LevelProgressAndHelpState.readLevelProgressResponse(260);
                }
              }
            }
          }
          return;
        }
        WhirlpoolHasher.reportClientError("MGS2: " + PacketDiagnostics.formatIncomingPacketDiagnostics(-13299), (Throwable) null, (byte) -98);
        GameSocketAndScoreSupport.closeGameSocket(-111);
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 <= 114) {
          this.enablePacketFive((byte) -102);
        }
        return this.processAccountUiActions(true, (byte) -42, param0);
    }

    private final void enableDefaultPacketHandlers(int param0, boolean param1) {
        NoticeTextAndSoundState.field_a[7] = true;
        NoticeTextAndSoundState.field_a[3] = true;
        NoticeTextAndSoundState.field_a[8] = param1;
        NoticeTextAndSoundState.field_a[17] = true;
        NoticeTextAndSoundState.field_a[0] = true;
        NoticeTextAndSoundState.field_a[16] = true;
        if (param0 != 32457) {
          this.enablePacketTwo(-9);
        }
        NoticeTextAndSoundState.field_a[18] = true;
    }

    final void initializeFramework(boolean param0, int param1, int param2, int param3, boolean param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        EnemyIndexAndChatSupport.field_b = this.field_v;
        AchievementSubmission.selectLocalizedLoadingMessages(EnemyIndexAndChatSupport.field_b, (byte) 121);
        FieldValidationStatus.initializeGameConnectionState(this.field_u, 5000, this.field_B, this.field_C, param4, 5000, this.field_D, this.field_x, this.field_w, EnemyIndexAndChatSupport.field_b, this.field_q, param0, param7, ArchiveRequest.field_u);
        GzipDecoder.initializeArchiveServices(7, this.field_w, this.field_D, this.field_u, this.field_C, EnemyIndexAndChatSupport.field_b, this.field_x, param7, ArchiveRequest.field_u);
        EmailLoginCredentials.initializePunctuationKeyMappings(-79);
        AccountServiceResult.field_l = EditableTextField.createMouseWheelInput((byte) 96);
        SpriteLoader.attachCanvasInputListeners(LabeledWidgetContainer.field_P, param0);
        EmailLoginCredentials.field_j = param3;
        ReflectionCheckRequest.field_w = param1;
        FieldValidationStatus.field_c = param5;
        LoginAndHighscoreState.field_a = param6;
        RegistrationAgreementPane.field_P = param2;
        this.initializePacketLengths(256);
        DisplayMode.resetGameFeatureFlags((byte) 123);
    }

    final void startWithDefaultSize(byte param0, int param1, String param2) {
        try {
          this.readAppletParameters(param2, (byte) -125, 480, 640, param1);
          if (param0 != 58) {
            this.field_s = 28;
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "d.HA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final int attemptReconnect(int param0) {
        if (this.field_g) {
          return -1;
        }
        if (!ConnectionAndVolumeSupport.shouldReconnectGameSocket(-26375)) {
          return -1;
        }
        if (EditableTextField.field_Z) {
          return -1;
        }
        int var2 = PacketBuffer.pollGameLogin(this.field_A, true, this.field_s, LoginAndHighscoreState.getActiveLoginPassword((byte) 127), ModalDialogHost.getLoginIdentifier(param0 ^ -7321), false);
        if (-1 == var2) {
          return -1;
        }
        if (0 == var2 ||
          var2 == 1) {
          if (WidgetStyleLayer.field_c == 11 &&
            0 == TowerProjectionSetup.field_b) {
            CheckboxRenderer.showConnectionFailure(122);
          }
          return var2;
        }
        if (!FullscreenNoticeType.field_i) {
          this.redirectToErrorPage((byte) -108, "reconnect");
        }
        ConfirmedEmailAvailabilityValidator.enterReconnectState(10);
        KeyboardAndLoginSupport.handleGameLoginResult(-1, var2, SecondaryNodeDequeIterator.field_c);
        if (param0 == -7407) {
          EditableTextField.field_Z = true;
          HighscoreSubmission.field_y = 15000L + ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
          return var2;
        }
        return 79;
    }

    private final void handleOpenUrlPacket(int param0) {
        int var2 = ClientTimingAndPacketState.field_b.readUnsignedByte(param0 ^ 11943);
        if (param0 != -11989) {
          field_y = (int[]) null;
        }
        int var3 = (var2 & 1) != 0 ? 1 : 0;
        int var4 = -1 + PcmOutputWorker.field_i;
        byte[] var5 = new byte[var4];
        ClientTimingAndPacketState.field_b.readCipheredBytes(-25038, var4, 0, var5);
        SoundCache.openExternalUrl(AppletAndFullscreenState.getActiveApplet(12476), var3 != 0, -127, StrongCacheEntry.decodeCp1252Bytes(18990, var5));
    }

    private final int processAccountUiActions(boolean param0, byte param1, boolean param2) {
        try {
          Throwable decompiledCaughtException = null;
          int var4 = 0;
          int var5_int = 0;
          Exception var5 = null;
          String var7 = null;
          int var8 = 0;
          String var9 = null;
          Boolean var10 = null;
          PacketBuffer var11 = null;
          int var5_intLifetime1;
          int var5_intLifetime2;
          var8 = TorChallenge.field_F ? 1 : 0;
          var4 = ContactAndAchievementSupport.pollAccountUiAction(EnemyIndexAndChatSupport.field_b, -2, param2, MarkerSliderWidget.field_X);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = SingleChildWidgetContainer.pollAccountDetailsValidation(ConfirmedEmailAvailabilityValidator.getAccountEmailState(2), MenuAndAccountSupport.getLoginIdentifierState(true), (byte) -47);
            if (-1 != var5_int) {
              GrowableIntArray.completeAccountValidationRequest(var5_int, SecondaryNodeDequeIterator.field_c, false, TowerSceneRenderer.field_d);
              TowerSceneRenderer.field_d = null;
              SecondaryNodeDequeIterator.field_c = null;
            }
            var10 = DiskArchiveRequest.takeAccountValidationReply((byte) -48);
            if (var10 != null) {
              MenuAndAccountSupport.applyEmailAvailabilityReply(var10.booleanValue(), (byte) 86);
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = TorChallenge.pollAccountCreationWithTextInputs(EmailFormatValidator.getAccountEmailInput(-24044), GzipDecoder.getRegistrationFormOption((byte) 83), -20031, this.field_s, ModalDialogHost.getLoginIdentifier(127), LoginAndHighscoreState.getActiveLoginPassword((byte) 126), PreviewAndSpriteDecodeState.getRegistrationAge(0));
            if (var5_intLifetime1 != -1) {
              ClientClockAndInterfaceSupport.completeAccountCreationRequest(0, var5_intLifetime1, TowerSceneRenderer.field_d, SecondaryNodeDequeIterator.field_c);
              SecondaryNodeDequeIterator.field_c = null;
              TowerSceneRenderer.field_d = null;
            }
          }
          if (3 == var4) {
            if (TowerProjectionSetup.field_b != -1 &&
              TowerProjectionSetup.field_b != 0) {
              TowerProjectionSetup.field_b = -1;
              LoginAndClientSupport.resetArchiveConnectionErrors(-122);
            }
            if (!param0) {
              var5_intLifetime2 = PacketBuffer.pollGameLogin(this.field_A, false, this.field_s, LoginAndHighscoreState.getActiveLoginPassword((byte) 126), ModalDialogHost.getLoginIdentifier(122), false);
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  KeyboardAndLoginSupport.handleGameLoginResult(-1, var5_intLifetime2, SecondaryNodeDequeIterator.field_c);
                  SecondaryNodeDequeIterator.field_c = null;
                } else {
                  WeightedLruCache.field_a = IsaacRandom.field_j;
                  CheckboxRenderer.showConnectionFailure(111);
                  WidgetStyleLayer.field_c = 10;
                  ResourceArchive.field_q = false;
                }
              }
            } else {
              EditableTextField.field_Z = false;
            }
          }
          if (var4 == 4) {
            if (LoginPanel.field_S) {
              EmailAndAppletSupport.clearSessionAndReloadApplet((byte) 119, AppletAndFullscreenState.getActiveApplet(12476));
            } else {
              ResourceArchive.field_q = true;
              WidgetStyleLayer.field_c = 10;
            }
          }
          if (var4 == 5) {
            AccountServiceResult.openQuitPage((byte) -93, AppletAndFullscreenState.getActiveApplet(param1 ^ -12438));
          }
          if (var4 == 6 &&
            TowerAndBossState.field_g) {
            WidgetStyleLayer.field_c = 10;
          }
          if (param1 != -42) {
            this.updateLoginFlow(123);
          }
          if (var4 == 7) {
            GzipDecoder.openServerList(AppletAndFullscreenState.getActiveApplet(12476), 101);
          }
          if (var4 == 8) {
            EmailAndAppletSupport.clearSessionAndReloadApplet((byte) 126, AppletAndFullscreenState.getActiveApplet(12476));
          }
          if (var4 == 9) {
            SocketConnector.openSupportPage(AppletAndFullscreenState.getActiveApplet(12476), 17);
          }
          if (var4 == 10) {
            TooltipAndWidgetTheme.field_s.writeCipheredOpcode(25, 17);
          }
          if (11 == var4) {
            StripedProgressWidget.reloadAppletPage((byte) 56, AppletAndFullscreenState.getActiveApplet(12476));
          }
          if (var4 == 12) {
            GameSocketAndScoreSupport.openAppletRelativePage(LoginCredentials.getQueuedAccountPagePath(84), AppletAndFullscreenState.getActiveApplet(12476), (byte) 43);
          }
          if (var4 == 13) {
            try {
              if (LevelProgressRequest.field_o == null) {
                LevelProgressRequest.field_o = new AsyncUrlDownload(ArchiveRequest.field_u, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (LevelProgressRequest.field_o.pollDownloadCompletion(true)) {
                var11 = LevelProgressRequest.field_o.getDownloadedResponse(120);
                if (var11 == null) {
                  LogoMeshMaterial.handleCountryListResponse((String) null, param1 - 84);
                } else {
                  var7 = ArchiveLoadProgress.decodeCp1252String(var11.position, 0, var11.payload, (byte) 8);
                  LogoMeshMaterial.handleCountryListResponse(var7, -122);
                }
                LevelProgressRequest.field_o = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              WhirlpoolHasher.reportClientError("S1", (Throwable) ((Object) var5), (byte) -63);
              var9 = (String) null;
              LogoMeshMaterial.handleCountryListResponse((String) null, -94);
              LevelProgressRequest.field_o = null;
            }
          }
          if (var4 == 15) {
            WidgetStyleLayer.field_c = 10;
          }
          if (var4 == 16) {
            return 1;
          }
          if (var4 == 17) {
            return 2;
          }
          return 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void enablePacketFive(byte param0) {
        NoticeTextAndSoundState.field_a[5] = true;
        if (param0 > -109) {
          this.serviceFramework(-122, true);
        }
    }

    private final void readAppletParameters(String param0, byte param1, int param2, int param3, int param4) {
        boolean stackIn_8_1 = false;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        Throwable decompiledCaughtException = null;
        String var6 = null;
        Exception var6_ref = null;
        RuntimeException var6_ref2 = null;
        String var7 = null;
        String var8 = null;
        String var9 = null;
        String var10 = null;
        try {
          try {
            if (!this.allowAppletStartup((byte) 124)) {
              return;
            }
            this.field_w = this.getCodeBase().getHost();
            var6 = this.field_w.toLowerCase();
            stackIn_8_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_A = stackIn_8_1;
            this.field_C = Integer.parseInt(this.getParameter("gameport1"));
            this.field_D = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_x = Integer.parseInt(var7);
            }
            this.field_u = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_q = Long.parseLong(this.getParameter("instanceid"));
            this.field_B = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_v = Integer.parseInt(var8);
            }
            if (this.field_v >= 5) {
              this.field_v = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_s = Integer.parseInt(var9);
            }
            ViewportSizingController.field_h = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            if (param1 > -87) {
              this.pollAccountUiActions(true, 43);
            }
            this.startApplet(param2, param0, 25, param3, 32, this.field_u, param4);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            WhirlpoolHasher.reportClientError((String) null, (Throwable) ((Object) var6_ref), (byte) -52);
            this.redirectToErrorPage((byte) -122, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_26_0 = var6_ref2;
          stackIn_26_1 = new StringBuilder().append("d.PA(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void updateLoginFlow(int param0) {
        int discarded$1 = 0;
        int discarded$2 = 0;
        int var3;
        boolean stackIn_9_1 = false;
        int stackIn_9_2 = 0;
        Object stackIn_10_0;
        boolean stackIn_10_3;
        var3 = TorChallenge.field_F ? 1 : 0;
        if (GuestPlayConfirmationForm.isMainUiReady((byte) -123)) {
          stackIn_9_1 = false;
          stackIn_9_2 = -42;
          if (AppletAndFullscreenState.field_d == null) {
            stackIn_10_0 = this;
            stackIn_10_3 = false;
          } else {
            stackIn_10_0 = this;
            stackIn_10_3 = true;
          }
          discarded$1 = this.processAccountUiActions(stackIn_9_1, (byte) stackIn_9_2, stackIn_10_3);
        } else {
          if (NameSuggestionsPanel.field_K >= 10) {
            if (!SavedGameUpdate.hasStartupIntroFinished(50)) {
              LoginCredentials.advanceStartupIntroTick(3870);
            } else {
              if (0 == WidgetStyleLayer.field_c) {
                discarded$2 = this.processAccountUiActions(false, (byte) -42, false);
              } else {
                CheckboxRenderer.processAccountDialogInput(MarkerSliderWidget.field_X, -65);
              }
            }
          }
        }
        if (param0 <= 54) {
          this.field_v = 10;
        }
    }

    private final void readSessionCookieUpdate(int param0) {
        if (param0 != 17) {
          return;
        }
        String var2 = PcmOutputWorker.readStringFromPacketBuffer(6);
        IsaacPacketBuffer.writeAppletSessionCookie(var2, 8, AppletAndFullscreenState.getActiveApplet(param0 ^ 12461));
    }

    private final void enablePacketTwo(int param0) {
        NoticeTextAndSoundState.field_a[2] = true;
        if (param0 >= -80) {
          this.field_B = false;
        }
    }

    final int reconnectAndResendRequests(byte param0) {
        if (param0 != 110) {
          this.reconnectAndResendRequests((byte) 66);
        }
        int var2 = this.attemptReconnect(-7407);
        if (var2 == 0 ||
          var2 == 1) {
          if (NoticeTextAndSoundState.field_a[1]) {
            EmailAvailabilityResult.resendPendingShortValueRequests(2, param0 - 140);
          }
          if (NoticeTextAndSoundState.field_a[2]) {
            ArchiveLoadRequirement.resendPendingHighscorePackets(3, 103);
          }
          if (NoticeTextAndSoundState.field_a[3]) {
            LoginPanel.resendPendingAchievementPackets(4, false);
          }
          if (NoticeTextAndSoundState.field_a[4]) {
            TowerProjectionSetup.resendPendingLevelProgressPackets((byte) -86, 5);
          }
          if (NoticeTextAndSoundState.field_a[5]) {
            StripedProgressWidget.resendPendingSavedGamePackets(-26445, 6);
          }
          if (NoticeTextAndSoundState.field_a[6]) {
            SoundEffectPlayback.resendPendingRankingQueries(param0 - 111, 7);
          }
          if (NoticeTextAndSoundState.field_a[8]) {
            SavedGameUpdate.initializeBenefitsPanelState((byte) -110);
          }
        }
        return var2;
    }

    protected GameClientBase() {
    }

    static {
        field_z = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
        field_y = new int[]{0, 0};
        field_r = "Please check if address is correct";
    }
}
