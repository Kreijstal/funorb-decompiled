/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class GameShell extends GameApplet {
    static String field_B;
    String field_u;
    static SecondaryNodeHashTable field_l;
    private boolean field_n;
    private boolean field_t;
    static int field_x;
    private int field_w;
    private int field_o;
    private long field_y;
    private int field_s;
    private int field_p;
    static int field_z;
    private boolean field_r;
    private int field_A;
    private int field_v;
    static String field_q;
    static String field_m;

    private final void enablePacketOne(byte param0) {
        if (param0 <= 30) {
          this.enablePacketTwo(64);
        }
        EmailAndPasswordLoginRequest.field_h[1] = true;
    }

    final void serviceFramework(boolean param0, int param1) {
        int stackIn_24_0 = 0;
        String stackIn_102_0 = null;
        boolean stackIn_103_1 = false;
        int stackIn_105_2 = 0;
        boolean stackIn_106_3;
        int stackIn_135_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = Vertigo2.field_L ? 1 : 0;
        if (null != DiskCacheWorker.field_m) {
          if (null == CellularNoiseTextureFilter.field_L) {
            var6 = CrossfadingMidiPcmStream.getCanvasHostContainer((byte) 87);
            var4 = var6.getSize();
            DiskCacheWorker.field_m.setRequestedSize(~param1, var4.height, var4.width);
          }
          DiskCacheWorker.field_m.updateViewport(16671);
        }
        StripePatternTextureFilter.snapshotKeyboardInput((byte) 124);
        MouseSnapshotSupport.snapshotMouseInput(false);
        if (!FullscreenAndNameEntrySupport.shouldShowStartupScreen(121) &&
          11 != PendingConnectionRequest.field_w) {
          RangeMaskTextureFilter.updateFullscreenInputNotice((byte) -6);
        }
        if (null != StartupProgressTracker.field_g) {
          QuickChatCategoryArchive.field_h = StartupProgressTracker.field_g.pollRotation(100);
        }
        if (AccountCreationResultPanel.isGameConnectionInActiveState(param1 + 85)) {
          var3 = 1200 * IterableNodeHashTable.getTargetFrameRate(true);
          if (this.field_t ||
            !(TextureDrawingPrimitive.getKeyboardIdleTicks((byte) 29) <= var3) &&
            !(PlayerAvatarRenderer.getMouseIdleTicks((byte) -122) <= var3)) {
            this.field_t = false;
            TileTextureFilter.closeGameServiceSocket((byte) 85);
            DomainValidationStatus.beginConnectionRecovery(param1 + 16);
            StrongCacheEntry.showLoginResponseNotice((byte) 102, TextFieldStyle.field_A, 2);
            FlipTextureFilter.checkStartupFlagGuard(1);
            ValidatedTextField.field_R = true;
            ProxySocketConnector.field_j = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(124) + 15000L;
          }
        }
        if (param1 != -6) {
          this.enablePacketFour((byte) -42);
        }
        if (GameplayScreen.field_f == -1 ||
          0 == GameplayScreen.field_f) {
          stackIn_24_0 = (GameplayScreen.field_f != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_24_0;
          GameplayScreen.field_f = SectorCacheStore.pollClientStartupServices(32);
          if (var3Lifetime1 != 0 &&
            GameplayScreen.field_f == 0 &&
            11 == PendingConnectionRequest.field_w &&
            !DefaultTextWidgetRenderer.canAttemptLogin((byte) -81)) {
            ThreeSliceButtonStyle.closeLoginProgressNotice((byte) 117);
          }
          if (-1 != GameplayScreen.field_f &&
            GameplayScreen.field_f != 0) {
            ProxySocketConnector.field_j = 15000L + SpriteArchiveAndClientClock.correctedCurrentTimeMillis(90);
          }
        }
        if (GameplayScreen.field_f != -1 &&
          0 != GameplayScreen.field_f) {
          if (10 <= WeightedCacheEntry.field_A) {
            if (PendingConnectionRequest.field_w >= 10) {
              DomainValidationStatus.beginConnectionRecovery(10);
              if (3 != GameplayScreen.field_f) {
                if (GameplayScreen.field_f == 4) {
                  StrongCacheEntry.showLoginResponseNotice((byte) 102, WavePatternTextureFilter.field_E, 256);
                } else {
                  if (GameplayScreen.field_f == 2) {
                    StrongCacheEntry.showLoginResponseNotice((byte) 102, LoginMethodPreference.field_d, 256);
                  } else {
                    if (GameplayScreen.field_f != 5) {
                      StrongCacheEntry.showLoginResponseNotice((byte) 102, PasswordFieldStyle.field_C, 256);
                    } else {
                      StrongCacheEntry.showLoginResponseNotice((byte) 102, AbuseReportDialog.field_Pb, 5);
                    }
                  }
                }
              } else {
                StrongCacheEntry.showLoginResponseNotice((byte) 102, ArchiveProvider.field_c, 256);
              }
              ValidatedTextField.field_R = true;
            }
          } else {
            if (GameplayScreen.field_f == 3) {
              this.showErrorPage(0, "js5crc");
            } else {
              if (GameplayScreen.field_f != 4) {
                if (GameplayScreen.field_f != 2) {
                  if (GameplayScreen.field_f != 5) {
                    this.showErrorPage(0, "js5connect");
                  } else {
                    this.showErrorPage(0, "outofdate");
                  }
                } else {
                  this.showErrorPage(0, "js5connect_full");
                }
              } else {
                this.showErrorPage(param1 ^ -6, "js5io");
              }
            }
          }
        }
        if ((-1 != GameplayScreen.field_f &&
          GameplayScreen.field_f != 0 ||
          DefaultTextWidgetRenderer.canAttemptLogin((byte) -81)) &&
          SpriteArchiveAndClientClock.correctedCurrentTimeMillis(98) >= ProxySocketConnector.field_j) {
          ValidatedTextField.field_R = false;
          if (GameplayScreen.field_f != -1 &&
            GameplayScreen.field_f != 0) {
            GameplayScreen.field_f = -1;
            CrossfadingMidiPcmStream.resetServiceProbeResult(-1);
          }
        }
        if (GameplayScreen.field_f == 0 &&
          !DefaultTextWidgetRenderer.canAttemptLogin((byte) -81)) {
          DiskArchiveRequest.field_E = false;
        }
        if (WeightedCacheEntry.field_A == 0 &&
          MedalTimeAndNameStatus.pollMasterArchiveIndex(1)) {
          WeightedCacheEntry.field_A = 1;
        }
        if (WeightedCacheEntry.field_A == 1) {
          if (0 != QuickChatHelpPanel.field_Lb) {
            WeightedCacheEntry.field_B = BufferedSocket.openClientResourceArchive(FixedPointTrigAndRasterSupport.field_f, 125);
          }
          HuffmanCodec.field_b = FrameTimer.openClientResourceArchive(NineSliceFrame.field_d, false, true, false, 1);
          FixedCapacityNodeCache.field_e = FrameTimer.openClientResourceArchive(DialogMessagePane.field_F, false, true, false, 1);
          CheckboxSpriteStyle.field_b = FrameTimer.openClientResourceArchive(AccountRegistrationPanel.field_G, false, true, false, 1);
          WeightedCacheEntry.field_A = 2;
          DropTargetWidgetContainer.field_G = FixedCapacityNodeCache.field_e;
          TextFieldStyle.field_y = HuffmanCodec.field_b;
        }
        if (WeightedCacheEntry.field_A == 2) {
          if (null != WeightedCacheEntry.field_B &&
            WeightedCacheEntry.field_B.ensureIndexLoaded(0)) {
            if (!WeightedCacheEntry.field_B.hasGroupName("", param1 + 5)) {
              WeightedCacheEntry.field_B = null;
            } else {
              if (WeightedCacheEntry.field_B.tryLoadGroupByName("", 0)) {
                PasswordValidator.loadSharedInterfaceText(0, WeightedCacheEntry.field_B);
                WeightedCacheEntry.field_B = null;
                BoxBlurTextureFilter.resetClientTickTiming((byte) -67);
              }
            }
          }
          if (WeightedCacheEntry.field_B == null) {
            WeightedCacheEntry.field_A = 3;
          }
        }
        if (WeightedCacheEntry.field_A == 3 &&
          PacketDelayAndLobbyResources.areStartupUiAssetsReady(-95, FixedCapacityNodeCache.field_e, HuffmanCodec.field_b, CheckboxSpriteStyle.field_b) &&
          IrregularBrickTextureFilter.tryLoadAllArchiveGroups(CheckboxSpriteStyle.field_b, (byte) 119)) {
          PlayerAvatarRenderer.releaseStartupFontAndImage(-1);
          HighscoreSummaryRow.clearStaticReferencesIfRequested(2147483647);
          LabeledWidgetContainer.field_O = false;
          IntrusiveNode.field_h = StatefulWidgetRenderer.field_t;
          StripedProgressWidget.initializeAccountInterfaceAssets(CheckboxSpriteStyle.field_b, EllipseTexturePrimitive.field_i, (byte) -7, HuffmanCodec.field_b, FixedCapacityNodeCache.field_e);
          if (MeshRasterAndLobbyResources.field_f ||
            null != MouseWheelInput.field_f) {
            stackIn_102_0 = MouseWheelInput.field_f;
            stackIn_103_1 = !(MeshRasterAndLobbyResources.field_f);
            stackIn_105_2 = 65536;
            stackIn_106_3 = !(MeshRasterAndLobbyResources.field_f);
            RotationQuaternion.openLoginDialog(stackIn_102_0, stackIn_103_1, stackIn_105_2, stackIn_106_3);
          }
          if (GameMenuScreen.field_d) {
            AlphaWidgetContainer.showConnectingAccountDialog(0);
          }
          if (StrongCacheEntry.field_E == null) {
            StrongCacheEntry.field_E = PlayerNameAndMenuSupport.getSharedPcmMixer(param1 + 130);
            AccountRequestState.field_c = UiWidget.getAudioBufferDurationMillis(param1 + 12349);
          }
          DiskCacheWorker.initializeStartupLogoResources(StrongCacheEntry.field_E, param1 + 1513245, AccountRequestState.field_c, CheckboxSpriteStyle.field_b);
          FixedCapacityNodeCache.field_e = null;
          HuffmanCodec.field_b = null;
          CheckboxSpriteStyle.field_b = null;
          LoginMethodPreference.checkAppletUsernameParameter(false, (java.applet.Applet) (this));
          BoxBlurTextureFilter.resetClientTickTiming((byte) -68);
          WeightedCacheEntry.field_A = 10;
        }
        if (10 == WeightedCacheEntry.field_A) {
          if (QuickChatHelpPanel.field_Lb != 0) {
            IntrusiveDequeCursor.field_c = BufferedSocket.openClientResourceArchive(MatchingFieldValidator.field_s, 123);
          }
          WeightedCacheEntry.field_A = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (11 == WeightedCacheEntry.field_A) {
          if (IntrusiveDequeCursor.field_c != null && (!IntrusiveDequeCursor.field_c.ensureIndexLoaded(0) ||
            !IntrusiveDequeCursor.field_c.tryLoadAllGroups((byte) -112))) {
            ProxySocketConnector.setClientLoadingProgress(false, 0.0f, ProgressDialog.formatArchiveLoadingProgress(IntrusiveDequeCursor.field_c, NormalMapTextureFilter.field_A, LoginDialogState.field_a, 274));
            decompiledFrameRemainder0 = false;
          }
          else {
            WeightedCacheEntry.field_A = 12;
            QuickChatAndRotationSupport.field_c = true;
          }
        }
        if (WeightedCacheEntry.field_A == 12 &&
          !QuickChatAndRotationSupport.field_c) {
          WeightedCacheEntry.field_A = 13;
        }
        if (WeightedCacheEntry.field_A == 13) {
          var3Lifetime2 = 1;
          if (GameHelpAndAccountText.field_d != null) {
            stackIn_135_0 = (!GameHelpAndAccountText.field_d.pollStartupResourceStages(-21493)) ? 0 : 1;
            var3Lifetime2 = stackIn_135_0;
            ProxySocketConnector.setClientLoadingProgress(false, GameHelpAndAccountText.field_d.field_j, GameHelpAndAccountText.field_d.field_h);
          }
          if (var3Lifetime2 != 0) {
            WeightedCacheEntry.field_A = 20;
          }
        }
        if (!param0 &&
          WidgetWrapper.field_F) {
          Vertigo2.detachCanvasInputListeners(DisplayNameSelectionPanel.field_F, (byte) -35);
          this.recreateGameCanvas((byte) -57);
          CanvasInputAndMusicPatchSupport.attachCanvasInputListeners(DisplayNameSelectionPanel.field_F, -8228);
        }
        if (EmailAndPasswordLoginRequest.field_h[8]) {
          ScrollableListLayout.sendReadyReflectionCheckReplies(119);
        }
    }

    final void startWithDefaultSize(int param0, int param1, String param2) {
        try {
          int var4_int = 119 / ((55 - param1) / 45);
          this.readAppletParameters(480, param0, false, param2, 640);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "kd.WA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final void enablePacketsElevenToThirteen(int param0) {
        if (param0 != 30624) {
          field_l = (SecondaryNodeHashTable) null;
        }
        EmailAndPasswordLoginRequest.field_h[11] = true;
        EmailAndPasswordLoginRequest.field_h[13] = true;
        EmailAndPasswordLoginRequest.field_h[12] = true;
    }

    private final int processAccountUiActions(boolean param0, byte param1, boolean param2) {
        try {
          Throwable decompiledCaughtException = null;
          int var4 = 0;
          int var5 = 0;
          Exception var6 = null;
          PacketBuffer var7 = null;
          String var8 = null;
          int var9 = 0;
          String var10 = null;
          String var11 = null;
          Boolean var12 = null;
          int var5Lifetime1;
          int var5Lifetime2;
          int var5Lifetime3;
          var9 = Vertigo2.field_L ? 1 : 0;
          var4 = JaggrabClient.pollLoginPanelAction(QuickChatHelpPanel.field_Lb, QuickChatCategoryArchive.field_h, param2, 10000);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (1 == var4) {
            var5 = IntrusiveNodeHashTable.pollAccountDetailsValidation(RegistrationAndRespawnUi.getAccountFieldSubmission(false), VerticalScrollbar.createCurrentLoginIdentifier(20), (byte) -126);
            if (-1 != var5) {
              ClampTextureFilter.applyAccountNameValidationReply(AgeValidator.field_m, IconLabelWidget.field_Kb, var5, 0);
              IconLabelWidget.field_Kb = null;
              AgeValidator.field_m = null;
            }
            var12 = PlayerContextMenuResources.takePendingAccountCheckResult(-599);
            if (var12 != null) {
              TiledSpriteTextureFilter.setValidationResultFromFlag(var12.booleanValue(), true);
            }
          }
          if (var4 == 2) {
            var5Lifetime1 = AccountCreationSupport.pollAccountCreationWithTextInputs(ChatHistoryAndClientUi.getActiveLoginPassword((byte) 86), -1, this.field_v, HorizontalGradientTextureFilter.getAccountCreationDateValue(0), CurveTextureFilter.getLoginFormAccountName(-121), LoginDialogState.getCurrentLoginIdentifier(-1), MusicPatchPcmStream.getAccountCreationCheckboxValue((byte) 74));
            if (var5Lifetime1 != -1) {
              AccountResponseAndPendingRequests.setAccountCreationResponse(-14, AgeValidator.field_m, IconLabelWidget.field_Kb, var5Lifetime1);
              AgeValidator.field_m = null;
              IconLabelWidget.field_Kb = null;
            }
          }
          if (var4 == 3) {
            if (GameplayScreen.field_f != -1 &&
              GameplayScreen.field_f != 0) {
              GameplayScreen.field_f = -1;
              CrossfadingMidiPcmStream.resetServiceProbeResult(-1);
            }
            if (param0) {
              ValidatedTextField.field_R = false;
            } else {
              var5Lifetime2 = ByteStorage.pollAccountLoginProtocol(24429, this.field_r, ChatHistoryAndClientUi.getActiveLoginPassword((byte) 86), CurveTextureFilter.getLoginFormAccountName(-91), this.field_v, false);
              if (var5Lifetime2 != -1) {
                if (0 != var5Lifetime2) {
                  StrongCacheEntry.showLoginResponseNotice((byte) 102, IconLabelWidget.field_Kb, var5Lifetime2);
                  IconLabelWidget.field_Kb = null;
                } else {
                  RangeMaskTextureFilter.field_F = ChatMessage.field_p;
                  ThreeSliceButtonStyle.closeLoginProgressNotice((byte) 117);
                  LobbyRosterAndAchievementLabels.field_c = false;
                  PendingConnectionRequest.field_w = 10;
                }
              }
            }
          }
          if (var4 == 4) {
            if (EllipseTexturePrimitive.field_i) {
              LobbyTabLayout.clearSessionCookieAndReload(LoginPanel.getActiveApplet((byte) 105), (byte) 80);
            } else {
              PendingConnectionRequest.field_w = 10;
              LobbyRosterAndAchievementLabels.field_c = true;
            }
          }
          if (5 == var4) {
            MedalTimeAndNameStatus.openQuitPage(LoginPanel.getActiveApplet((byte) -75), -63);
          }
          if (6 == var4 &&
            LabeledWidgetContainer.field_O) {
            PendingConnectionRequest.field_w = 10;
          }
          var5Lifetime3 = -70 % ((param1 + 33) / 63);
          if (var4 == 7) {
            IndexedSpriteState.openServerListPage(LoginPanel.getActiveApplet((byte) -97), (byte) -16);
          }
          if (var4 == 8) {
            LobbyTabLayout.clearSessionCookieAndReload(LoginPanel.getActiveApplet((byte) -93), (byte) 80);
          }
          if (var4 == 9) {
            AccountNameAndModeSupport.openSupportPage(LoginPanel.getActiveApplet((byte) -103), (byte) -126);
          }
          if (var4 == 10) {
            LobbyRoom.field_Wb.writeCipheredByte(17, 127);
          }
          if (var4 == 11) {
            MusicTransitionSupport.reloadAppletPage(LoginPanel.getActiveApplet((byte) -95), 1000000);
          }
          if (var4 == 12) {
            SamplePlaybackEntry.openAppletNavigationPage(SectorCacheStore.getPendingAppletUrl(0), true, LoginPanel.getActiveApplet((byte) 68));
          }
          if (var4 == 13) {
            try {
              if (null == LobbyTabAndPlayerListState.field_d) {
                LobbyTabAndPlayerListState.field_d = new JaggrabClient(ClientRuntimeState.field_s, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (LobbyTabAndPlayerListState.field_d.pollDownloadCompletion(-1)) {
                var7 = LobbyTabAndPlayerListState.field_d.getDownloadedPacket(-4);
                if (var7 != null) {
                  var8 = LobbyInitializationAndMath.decodeCp1252String(32, var7.payload, 0, var7.position);
                  PasswordFieldStyle.handleCountryListDownloadResult(var8, (byte) -125);
                } else {
                  var10 = (String) null;
                  PasswordFieldStyle.handleCountryListDownloadResult((String) null, (byte) 120);
                }
                LobbyTabAndPlayerListState.field_d = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = (Exception) (Object) decompiledCaughtException;
              HuffmanCodec.reportClientError((Throwable) ((Object) var6), "S1", 0);
              var11 = (String) null;
              PasswordFieldStyle.handleCountryListDownloadResult((String) null, (byte) -39);
              LobbyTabAndPlayerListState.field_d = null;
            }
          }
          if (var4 == 15) {
            PendingConnectionRequest.field_w = 10;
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

    final void updateLoginFlow(int param0) {
        int discarded$5 = 0;
        int discarded$6 = 0;
        int var3;
        boolean stackIn_12_1 = false;
        int stackIn_12_2 = 0;
        Object stackIn_13_0;
        boolean stackIn_13_3;
        var3 = Vertigo2.field_L ? 1 : 0;
        if (param0 > -72) {
          this.field_o = 1;
        }
        if (ArchiveNetworkClient.isClientStartupReady((byte) -116)) {
          stackIn_12_1 = false;
          stackIn_12_2 = -115;
          if (null == CellularNoiseTextureFilter.field_L) {
            stackIn_13_0 = this;
            stackIn_13_3 = false;
          } else {
            stackIn_13_0 = this;
            stackIn_13_3 = true;
          }
          discarded$5 = this.processAccountUiActions(stackIn_12_1, (byte) stackIn_12_2, stackIn_13_3);
        } else {
          if (10 <= WeightedCacheEntry.field_A) {
            if (NanoFrameTimer.isStartupLogoAnimationFinished((byte) 107)) {
              if (0 != PendingConnectionRequest.field_w) {
                UiWidget.pollLoginPanelInput((byte) -80, QuickChatCategoryArchive.field_h);
              } else {
                discarded$6 = this.processAccountUiActions(false, (byte) 116, false);
              }
            } else {
              ByteArrayPoolSupport.advanceStartupLogoAnimation(-86);
            }
          }
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_m = null;
        field_l = null;
        field_q = null;
        if (!param0) {
          GameShell.clearStaticReferences(false);
        }
        field_B = null;
    }

    private final void initializePacketLengths(int param0) {
        GamePanelPresentation.field_d[6] = -2;
        GamePanelPresentation.field_d[12] = -1;
        GamePanelPresentation.field_d[17] = -1;
        int var2 = 79 % ((57 - param0) / 55);
        GamePanelPresentation.field_d[13] = -1;
        GamePanelPresentation.field_d[1] = 16;
        GamePanelPresentation.field_d[5] = -1;
        GamePanelPresentation.field_d[2] = -2;
        GamePanelPresentation.field_d[18] = 1;
        GamePanelPresentation.field_d[4] = -1;
        GamePanelPresentation.field_d[3] = -1;
        GamePanelPresentation.field_d[11] = -1;
        GamePanelPresentation.field_d[8] = -2;
        GamePanelPresentation.field_d[9] = -1;
        GamePanelPresentation.field_d[10] = -1;
        GamePanelPresentation.field_d[16] = -1;
        GamePanelPresentation.field_d[7] = -1;
    }

    final void initializeFramework(int param0, int param1, int param2, int param3, boolean param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        QuickChatHelpPanel.field_Lb = this.field_A;
        IntrusiveNode.selectLocalizedLoadingMessages(true, QuickChatHelpPanel.field_Lb);
        RangeMaskTextureFilter.configureClientNetwork(this.field_y, this.field_w, 5000, ClientRuntimeState.field_s, QuickChatHelpPanel.field_Lb, this.field_s, this.field_p, param7, this.field_n, this.field_o, param4, this.field_u, 5000, 6);
        CampaignScoreSubmission.initializeArchiveNetwork(QuickChatHelpPanel.field_Lb, this.field_s, this.field_p, this.field_u, this.field_o, param7, ClientRuntimeState.field_s, this.field_w, (byte) 112);
        StatefulWidgetRenderer.initializePunctuationKeyMappings(1);
        StartupProgressTracker.field_g = CrossPatternTextureFilter.createMouseWheelInput(0);
        CanvasInputAndMusicPatchSupport.attachCanvasInputListeners(DisplayNameSelectionPanel.field_F, -8228);
        DialogMessagePane.field_F = param6;
        AccountRegistrationPanel.field_G = param2;
        NineSliceFrame.field_d = param3;
        MatchingFieldValidator.field_s = param0;
        FixedPointTrigAndRasterSupport.field_f = param1;
        if (param5 != -16) {
          return;
        }
        this.initializePacketLengths(param5 - 7);
        WeightedObjectCache.clearAccountFeatureFlags(8537);
    }

    private final void enablePacketFour(byte param0) {
        int var2 = -68 / ((param0 - 48) / 40);
        EmailAndPasswordLoginRequest.field_h[4] = true;
    }

    final void dispatchCommonPacket(int param0) {
        boolean stackIn_27_0 = false;
        int var2;
        ChatMessage var3;
        int var4;
        var4 = Vertigo2.field_L ? 1 : 0;
        if (param0 >= -60) {
          return;
        }
        var2 = SpriteSheetDecoder.field_f;
        if (64 > var2 &&
          EmailAndPasswordLoginRequest.field_h[var2]) {
          if (0 == var2) {
            return;
          }
          if (1 == var2) {
            FaceNormal.consumeQueuedResponseAcknowledgement(false);
          } else {
            if (var2 != 2) {
              if (var2 == 3) {
                ChatInputAndLoginNotice.readCampaignProgressReply((byte) -118);
              } else {
                if (4 == var2) {
                  GameHelpAndAccountText.readProgressAndScoreAcknowledgement(-104);
                } else {
                  if (var2 == 5) {
                    ServerReplyDispatcher.dispatchServerReply((byte) -99);
                  } else {
                    if (var2 != 6) {
                      if (7 != var2) {
                        if (var2 != 8) {
                          if (var2 == 16) {
                            AccountNameAvailabilityValidator.readLocalDisplayNameUpdate(3);
                          } else {
                            if (11 != var2 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                InteractiveWidget.readSocialListUpdate(46);
                                return;
                              }
                              if (var2 == 17) {
                                this.readExternalPageRequest(-1);
                                return;
                              }
                              if (var2 == 18) {
                                IntHashTable.readChatPermissionUpdate((byte) 111);
                                return;
                              }
                              HuffmanCodec.reportClientError((Throwable) null, "MGS1: " + RotationQuaternion.formatIncomingPacketDiagnostics(115), 0);
                              TileTextureFilter.closeGameServiceSocket((byte) 127);
                              return;
                            }
                            stackIn_27_0 = (12 == var2);
                            var3 = CrossPatternTextureFilter.decodeIncomingChatMessage(stackIn_27_0, (byte) 52);
                            SelectiveColorScaleTextureFilter.handleIncomingChatMessage(false, var3);
                          }
                        } else {
                          DualLinkNode.decodeAndQueueReflectionCheck(ClientRuntimeState.field_s, -121, SoundCache.field_f, LobbyLayoutAndPacketState.field_b);
                        }
                      } else {
                        this.readSessionCookieUpdate((byte) -117);
                      }
                    } else {
                      AccountNameLoginRequest.readMatchResultBreakdownReply(4);
                    }
                  }
                }
              }
            } else {
              SocialListPane.decodeLeaderboardResponse(0);
            }
          }
          return;
        }
        HuffmanCodec.reportClientError((Throwable) null, "MGS2: " + RotationQuaternion.formatIncomingPacketDiagnostics(117), 0);
        TileTextureFilter.closeGameServiceSocket((byte) -52);
        return;
    }

    private final void readAppletParameters(int param0, int param1, boolean param2, String param3, int param4) {
        boolean stackIn_7_1 = false;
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
            if (!this.allowAppletStartup(-83)) {
              return;
            }
            this.field_u = this.getCodeBase().getHost();
            var6 = this.field_u.toLowerCase();
            stackIn_7_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_r = stackIn_7_1;
            this.field_p = Integer.parseInt(this.getParameter("gameport1"));
            this.field_s = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_o = Integer.parseInt(var7);
            }
            this.field_w = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_y = Long.parseLong(this.getParameter("instanceid"));
            this.field_n = this.getParameter("member").equals("yes");
            if (param2) {
              field_B = (String) null;
            }
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_A = Integer.parseInt(var8);
            }
            if (this.field_A >= 5) {
              this.field_A = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_v = Integer.parseInt(var9);
            }
            GameMenuScreen.field_d = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(32, 77, param1, this.field_w, param0, param4, param3);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            HuffmanCodec.reportClientError((Throwable) ((Object) var6_ref), (String) null, 0);
            this.showErrorPage(0, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_26_0 = var6_ref2;
          stackIn_26_1 = new StringBuilder().append("kd.EB(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param4).append(')').toString());
        }
    }

    private final void readExternalPageRequest(int param0) {
        int var2 = SoundCache.field_f.readUnsignedByte(-11);
        int var3 = (1 & var2) != 0 ? 1 : 0;
        int var4 = param0 + LobbyLayoutAndPacketState.field_b;
        byte[] var5 = new byte[var4];
        SoundCache.field_f.readCipheredBytes((byte) 82, var4, var5, 0);
        AppletNavigationSupport.openAppletBrowserUrl(ChatHistoryAndClientUi.decodeCp1252Bytes(0, var5), param0 + 16012, var3 != 0, LoginPanel.getActiveApplet((byte) 81));
    }

    final int reconnectAndResendRequests(byte param0) {
        int var2;
        if (param0 > -124) {
          this.enablePacketsElevenToThirteen(58);
        }
        var2 = this.attemptReconnect(-71);
        if (var2 == 0 ||
          var2 == 1) {
          if (EmailAndPasswordLoginRequest.field_h[1]) {
            ChatHistoryAndClientUi.resendQueuedValuePairRequests(-124, 2);
          }
          if (EmailAndPasswordLoginRequest.field_h[2]) {
            CurveTextureFilter.resendQueuedHighscoresAndRankQueries(3, true);
          }
          if (EmailAndPasswordLoginRequest.field_h[3]) {
            PcmOutputWorker.resendQueuedCampaignProgress(4, 2);
          }
          if (EmailAndPasswordLoginRequest.field_h[4]) {
            ChatHistoryAndClientUi.resendPendingValueRequests((byte) -102, 5);
          }
          if (EmailAndPasswordLoginRequest.field_h[5]) {
            CrossPatternTextureFilter.resendPendingConnectionRequests(6, -2);
          }
          if (EmailAndPasswordLoginRequest.field_h[6]) {
            AccountResponseAndPendingRequests.resendPendingMatchResultRequests(-5996, 7);
          }
          if (EmailAndPasswordLoginRequest.field_h[8]) {
            GameTextAndContactActions.resetReflectionCheckQueue(true);
          }
        }
        return var2;
    }

    private final void readSessionCookieUpdate(byte param0) {
        String var2 = ChatPanelAndBackButtonResources.readRequestedUrl(127);
        SpriteTextureMeshRenderer.writeAppletSessionCookie(LoginPanel.getActiveApplet((byte) 77), -2112, var2);
        if (param0 >= -104) {
          this.reconnectAndResendRequests((byte) 8);
        }
    }

    private final void enablePacketHandler(int param0) {
        EmailAndPasswordLoginRequest.field_h[param0] = true;
    }

    protected GameShell() {
    }

    private final void enableDefaultPacketHandlers(boolean param0, int param1) {
        EmailAndPasswordLoginRequest.field_h[16] = true;
        EmailAndPasswordLoginRequest.field_h[17] = true;
        EmailAndPasswordLoginRequest.field_h[7] = true;
        EmailAndPasswordLoginRequest.field_h[8] = param0;
        EmailAndPasswordLoginRequest.field_h[3] = true;
        if (param1 != 2594) {
          this.field_t = true;
        }
        EmailAndPasswordLoginRequest.field_h[0] = true;
        EmailAndPasswordLoginRequest.field_h[18] = true;
    }

    final static boolean hasCompletedReflectionCheck(int param0) {
        int var2 = 0;
        ReflectionCheckRequest var1 = null;
        RuntimeException var1_ref = null;
        int var3 = 0;
        ReflectionCheckRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 != 7) {
            GameShell.clearStaticReferences(false);
          }
          var4 = (ReflectionCheckRequest) (LabeledWidgetContainer.field_N.beginBackward((byte) 100));
          var1 = var4;
          if (var1 == null) {
            return false;
          }
          for (var2 = 0; var2 < var1.field_n; var2++) {
            if (var4.field_t[var2] != null &&
              var4.field_t[var2].status == 0) {
              return false;
            }
            if (null != var4.field_w[var2] &&
              0 == var4.field_w[var2].status) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1_ref), "kd.BB(" + param0 + ')');
        }
    }

    private final void enablePacketFive(byte param0) {
        EmailAndPasswordLoginRequest.field_h[5] = true;
        if (param0 > -118) {
          this.field_v = -21;
        }
    }

    final void configureOptionalPacketHandlers(boolean param0, boolean param1, boolean param2, boolean param3, boolean param4, boolean param5, boolean param6) {
        this.enableDefaultPacketHandlers(true, 2594);
        if (param4) {
          this.enablePacketOne((byte) 115);
        }
        if (param3) {
          this.enablePacketTwo(15000);
        }
        if (param2) {
          this.enablePacketFour((byte) 94);
        }
        if (param5) {
          this.enablePacketFive((byte) -123);
        }
        if (param1) {
          this.field_A = -32;
        }
        if (param6) {
          this.enablePacketHandler(6);
        }
        if (param0) {
          this.enablePacketsElevenToThirteen(30624);
        }
    }

    private final void enablePacketTwo(int param0) {
        EmailAndPasswordLoginRequest.field_h[2] = true;
        if (param0 != 15000) {
          GameShell.clearStaticReferences(false);
        }
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 < 57) {
          this.reconnectAndResendRequests((byte) -69);
        }
        return this.processAccountUiActions(true, (byte) -99, param0);
    }

    private final int attemptReconnect(int param0) {
        if (this.field_f) {
          return -1;
        }
        if (!DefaultTextWidgetRenderer.canAttemptLogin((byte) -81)) {
          return -1;
        }
        if (ValidatedTextField.field_R) {
          return -1;
        }
        int var2 = ByteStorage.pollAccountLoginProtocol(24429, this.field_r, ChatHistoryAndClientUi.getActiveLoginPassword((byte) 86), CurveTextureFilter.getLoginFormAccountName(-95), this.field_v, true);
        if (var2 == -1) {
          return -1;
        }
        if (var2 == 0 ||
          var2 == 1) {
          if (11 == PendingConnectionRequest.field_w &&
            GameplayScreen.field_f == 0) {
            ThreeSliceButtonStyle.closeLoginProgressNotice((byte) 117);
          }
          return var2;
        }
        if (!MusicPatchEnvelope.field_k) {
          this.showErrorPage(0, "reconnect");
        }
        if (param0 > -48) {
          this.field_v = -93;
        }
        DomainValidationStatus.beginConnectionRecovery(10);
        StrongCacheEntry.showLoginResponseNotice((byte) 102, IconLabelWidget.field_Kb, var2);
        ValidatedTextField.field_R = true;
        ProxySocketConnector.field_j = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(74) + 15000L;
        return var2;
    }

    static {
        field_B = "Set up new unrated game";
        field_q = "Player Name: ";
        field_m = "<%0> has resigned and left.";
    }
}
