/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class NetworkGameClient extends GameApplet {
    String field_u;
    private int field_v;
    private int field_w;
    static String field_k;
    private long field_l;
    private int field_n;
    private int field_q;
    private int field_p;
    private boolean field_r;
    private boolean field_s;
    private boolean field_t;
    private int field_x;
    static PowerupType field_m;
    static int field_o;

    final int reconnectAndResendRequests(byte param0) {
        int var2;
        var2 = this.attemptReconnect(125);
        if (param0 != 58) {
          return -33;
        }
        if (var2 == 0 ||
          var2 == 1) {
          if (RadialSelectorWidget.field_D[1]) {
            ArchiveProvider.resendPendingShortValueRequests(57, 2);
          }
          if (RadialSelectorWidget.field_D[2]) {
            PowerupAndPendingRequests.resendQueuedGameDataRequests(3, param0 - 106);
          }
          if (RadialSelectorWidget.field_D[3]) {
            CheckBoxWidget.resendPendingAchievementRequests((byte) -89, 4);
          }
          if (RadialSelectorWidget.field_D[4]) {
            LoginFieldRenderer.resendPendingIntValueRequests(5, 8100);
          }
          if (RadialSelectorWidget.field_D[5]) {
            AccountNameAvailabilityValidator.resendSavedDataRequests(6, (byte) -66);
          }
          if (RadialSelectorWidget.field_D[6]) {
            AccountRegistrationPanel.resendPendingRankingRequests(param0 ^ -1101, 7);
          }
          if (RadialSelectorWidget.field_D[8]) {
            ClientExceptionSupport.resetReflectionCheckQueue((byte) 38);
          }
        }
        return var2;
    }

    final static boolean pollIncomingPacketBytes(int param0, int param1) {
        try {
          int var2_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          if (param1 <= RichTextLayout.field_p.position) {
            return true;
          }
          if (StartupAndTriangleRenderingSupport.field_b == null) {
            return false;
          }
          try {
            var2_int = StartupAndTriangleRenderingSupport.field_b.availableBytes(118);
            if (param0 <= 122) {
              field_o = 68;
            }
            if (var2_int > 0) {
              if (var2_int > -RichTextLayout.field_p.position + param1) {
                var2_int = -RichTextLayout.field_p.position + param1;
              }
              StartupAndTriangleRenderingSupport.field_b.readFully(RichTextLayout.field_p.position, 32498, var2_int, RichTextLayout.field_p.payload);
              ArchiveRequest.field_p = ClientClockAndFramePresentation.correctedCurrentTimeMillis(115);
              RichTextLayout.field_p.position = RichTextLayout.field_p.position + var2_int;
              if (param1 > RichTextLayout.field_p.position) {
                return false;
              }
              RichTextLayout.field_p.position = 0;
              return true;
            }
            if (var2_int >= 0 &&
              LoginDialogAndElapsedTime.getElapsedStartupMillis((byte) -71) <= 30000L) {
              return false;
            }
            SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
          }
          return false;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        if (param0 != 39) {
          field_k = (String) null;
        }
        field_m = null;
    }

    private final void initializePacketLengths(int param0) {
        LoginCredentialType.field_k[5] = -1;
        LoginCredentialType.field_k[10] = -1;
        LoginCredentialType.field_k[1] = 16;
        LoginCredentialType.field_k[8] = -2;
        LoginCredentialType.field_k[9] = -1;
        LoginCredentialType.field_k[6] = -2;
        LoginCredentialType.field_k[11] = -1;
        LoginCredentialType.field_k[12] = -1;
        LoginCredentialType.field_k[18] = 1;
        LoginCredentialType.field_k[16] = -1;
        LoginCredentialType.field_k[3] = -1;
        LoginCredentialType.field_k[13] = -1;
        LoginCredentialType.field_k[7] = -1;
        if (param0 < -14) {
          LoginCredentialType.field_k[2] = -2;
          LoginCredentialType.field_k[17] = -1;
          LoginCredentialType.field_k[4] = -1;
          return;
        }
    }

    final static void openExternalUrl(boolean param0, String param1, int param2, java.applet.Applet param3) {
        try {
          RuntimeException stackIn_10_0 = null;
          StringBuilder stackIn_10_1 = null;
          String stackIn_11_2 = null;
          StringBuilder stackIn_13_1 = null;
          String stackIn_14_2 = null;
          Throwable decompiledCaughtException = null;
          java.net.MalformedURLException var4 = null;
          RuntimeException var4_ref = null;
          try {
            if (PlatformTaskDispatcher.field_r.startsWith("win") &&
              SliderWidget.openHttpUrlOnWindows(param1, (byte) -54)) {
              return;
            }
            try {
              param3.getAppletContext().showDocument(new java.net.URL(param1), "_blank");
              if (param2 != 64) {
                NetworkGameClient.pollMasterArchiveIndex(-67);
              }
            } catch (java.net.MalformedURLException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = (java.net.MalformedURLException) (Object) decompiledCaughtException;
              ClientErrorReportingAndSignupText.reportClientError((Throwable) null, "MGR1: " + param1, (byte) 94);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_10_0 = var4_ref;
            stackIn_10_1 = new StringBuilder().append("ag.FB(").append(param0).append(',');
            if (param1 == null) {
              stackIn_11_2 = "null";
            } else {
              stackIn_11_2 = "{...}";
            }
            stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_14_2 = "null";
            } else {
              stackIn_14_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void readSessionCookieUpdate(byte param0) {
        int var2 = 24 / ((param0 - 58) / 42);
        String var3 = IntrusiveNode.readSessionCookiePacketValue(1);
        DelegatingCanvas.writeAppletSessionCookie(0, var3, DelayedPacketAndLoginHelpers.getActiveApplet(110));
    }

    private final static boolean pollMasterArchiveIndex(int param0) {
        if (param0 != -28050) {
          return false;
        }
        return LoginScreenState.field_b.loadMasterIndex(-6);
    }

    final void dispatchCommonPacket(boolean param0) {
        int stackIn_30_0 = 0;
        boolean stackIn_31_1 = false;
        int var2;
        ChatRecordAndNameSuggestionText var3;
        int var4;
        var4 = StarCannon.field_A;
        var2 = SocketArchiveNetworkClient.field_t;
        if (64 > var2 &&
          RadialSelectorWidget.field_D[var2]) {
          if (!param0) {
            return;
          }
          if (var2 == 0) {
            return;
          }
          if (var2 == 1) {
            DiskCacheWorker.acknowledgeQueuedShortRequest((byte) -57);
          } else {
            if (var2 != 2) {
              if (var2 == 3) {
                DequeWidgetContainer.handleAchievementResponsePacket(-96);
              } else {
                if (var2 == 4) {
                  HyperlinkRendererAndOfferParameters.handleIntRecordReply((byte) -101);
                } else {
                  if (var2 == 5) {
                    EventQueueAndGameDataSupport.handleSavedDataResponse((byte) -107);
                  } else {
                    if (var2 == 6) {
                      BoundedRandomAccessFile.handleLeaderboardRankingPacket((byte) -104);
                    } else {
                      if (var2 != 7) {
                        if (8 != var2) {
                          if (var2 == 16) {
                            ArchiveFactoryAndPlayerNameState.readServerDisplayName(12000);
                          } else {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                DequeWidgetContainer.handleContactUpdatePacket((byte) 78);
                                return;
                              }
                              if (17 == var2) {
                                this.handleOpenUrlPacket((byte) 74);
                                return;
                              }
                              if (var2 == 18) {
                                InheritableWidgetStyle.handleSessionFlagClearPacket(0);
                                return;
                              }
                              ClientErrorReportingAndSignupText.reportClientError((Throwable) null, "MGS1: " + SocketConnector.formatIncomingPacketDiagnostic(46), (byte) 108);
                              SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
                              return;
                            }
                            stackIn_30_0 = 13607;
                            stackIn_31_1 = (var2 == 12);
                            var3 = IncomingChatAndAccountDialog.readIncomingChatRecord(stackIn_30_0, stackIn_31_1);
                            FullscreenFocusCanvas.appendUniqueChatMessage(var3, (byte) -89);
                          }
                        } else {
                          MouseInput.decodeAndQueueReflectionCheck(SpriteBackedWidgetStyle.field_g, RichTextLayout.field_p, LogoMeshAndSoftwareDrawing.field_e, false);
                        }
                      } else {
                        this.readSessionCookieUpdate((byte) -47);
                      }
                    }
                  }
                }
              }
            } else {
              ArchiveIndex.handleLeaderboardResponsePacket(70);
            }
          }
          return;
        }
        ClientErrorReportingAndSignupText.reportClientError((Throwable) null, "MGS2: " + SocketConnector.formatIncomingPacketDiagnostic(-62), (byte) 84);
        SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
    }

    final void serviceFramework(boolean param0, int param1) {
        int stackIn_23_0 = 0;
        String stackIn_104_0 = null;
        boolean stackIn_105_1 = false;
        int stackIn_107_2 = 0;
        boolean stackIn_108_3;
        int stackIn_138_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = StarCannon.field_A;
        if (null != NameSuggestionsPanel.field_B) {
          if (null == MenuSelectionInput.field_a) {
            var6 = EmailValidationAndDialogState.getActiveCanvasContainer((byte) 120);
            var4 = var6.getSize();
            NameSuggestionsPanel.field_B.setRequestedSize(118, var4.width, var4.height);
          }
          NameSuggestionsPanel.field_B.updateViewport((byte) 44);
        }
        KeyboardAndBackdropState.applyQueuedKeyboardChanges(119);
        PulseLaserAndInputState.snapshotPointerInput(true);
        if (!ProxyAuthenticationRequiredException.shouldShowClientLoadingView(param1 + 5) &&
          LoginScreenState.field_a != 11) {
          PowerupAndPendingRequests.updateSecondaryDialogInput((byte) -100);
        }
        if (ContentTransitionDialog.field_eb != null) {
          MusicTrackData.field_I = ContentTransitionDialog.field_eb.pollRotation((byte) -107);
        }
        if (DialogFrameAndLogoTiming.isGameSessionConnected((byte) 57)) {
          var3 = 1200 * GameTitleAndFullscreenText.getConfiguredTickRate(-75);
          if (this.field_t ||
            !(var3 >= PcmOutputWorker.getGameSocketIdleCount((byte) -33)) &&
            !(var3 >= SolidSpriteFactoryAndAppletState.getPendingRequestTickCount(-79))) {
            this.field_t = false;
            SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
            SecondaryNodeDequeIterator.transitionToLeaderboardLoginStage(-121);
            AccountFeedbackMessages.showAccountOutcome(AccountSessionAndAchievementIconState.field_e, 2, (byte) -77);
            ArchiveSourceManager.onGameSocketTimeout(0);
            FrameTimer.field_h = true;
            HyperlinkRendererAndOfferParameters.field_a = 15000L + ClientClockAndFramePresentation.correctedCurrentTimeMillis(56);
          }
        }
        if (AccountValidationResult.field_j == -1 ||
          AccountValidationResult.field_j == 0) {
          stackIn_23_0 = (AccountValidationResult.field_j != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_23_0;
          AccountValidationResult.field_j = PlayfieldEntity.pollArchiveDownloadState(~param1);
          if (var3Lifetime1 != 0 &&
            AccountValidationResult.field_j == 0 &&
            11 == LoginScreenState.field_a &&
            !RichTextLayout.isOnlineLoginStageDisconnected((byte) -91)) {
            StatefulWidgetTheme.finishConnectionAttempt((byte) 14);
          }
          if (-1 != AccountValidationResult.field_j &&
            AccountValidationResult.field_j != 0) {
            HyperlinkRendererAndOfferParameters.field_a = 15000L + ClientClockAndFramePresentation.correctedCurrentTimeMillis(105);
          }
        }
        if (AccountValidationResult.field_j != param1 &&
          0 != AccountValidationResult.field_j) {
          if (IntrusiveDeque.field_d < 10) {
            if (AccountValidationResult.field_j != 3) {
              if (AccountValidationResult.field_j != 4) {
                if (AccountValidationResult.field_j == 2) {
                  this.showErrorPage("js5connect_full", false);
                } else {
                  if (AccountValidationResult.field_j != 5) {
                    this.showErrorPage("js5connect", false);
                  } else {
                    this.showErrorPage("outofdate", false);
                  }
                }
              } else {
                this.showErrorPage("js5io", false);
              }
            } else {
              this.showErrorPage("js5crc", false);
            }
          } else {
            if (LoginScreenState.field_a >= 10) {
              SecondaryNodeDequeIterator.transitionToLeaderboardLoginStage(-107);
              if (AccountValidationResult.field_j == 3) {
                AccountFeedbackMessages.showAccountOutcome(SecondaryNodeDequeIterator.field_g, 256, (byte) -77);
              } else {
                if (4 == AccountValidationResult.field_j) {
                  AccountFeedbackMessages.showAccountOutcome(PlayfieldEffect.field_m, 256, (byte) -77);
                } else {
                  if (AccountValidationResult.field_j == 2) {
                    AccountFeedbackMessages.showAccountOutcome(RegistrationAndArchiveErrorText.field_d, 256, (byte) -77);
                  } else {
                    if (AccountValidationResult.field_j == 5) {
                      AccountFeedbackMessages.showAccountOutcome(WeightedCacheEntry.field_n, 5, (byte) -77);
                    } else {
                      AccountFeedbackMessages.showAccountOutcome(ReflectionReplyAndUiResources.field_g, 256, (byte) -77);
                    }
                  }
                }
              }
              FrameTimer.field_h = true;
            }
          }
        }
        if ((AccountValidationResult.field_j != -1 &&
          AccountValidationResult.field_j != 0 ||
          RichTextLayout.isOnlineLoginStageDisconnected((byte) -91)) &&
          ClientClockAndFramePresentation.correctedCurrentTimeMillis(param1 ^ -59) >= HyperlinkRendererAndOfferParameters.field_a) {
          FrameTimer.field_h = false;
          if (AccountValidationResult.field_j != -1 &&
            AccountValidationResult.field_j != 0) {
            AccountValidationResult.field_j = -1;
            RegistrationAndArchiveErrorText.resetArchiveConnectionErrors(-30294);
          }
        }
        if (0 == AccountValidationResult.field_j &&
          !RichTextLayout.isOnlineLoginStageDisconnected((byte) -91)) {
          CommonUiAndMeshRenderingSupport.field_a = false;
        }
        if (IntrusiveDeque.field_d == 0 &&
          NetworkGameClient.pollMasterArchiveIndex(-28050)) {
          IntrusiveDeque.field_d = 1;
        }
        if (IntrusiveDeque.field_d == 1) {
          if (InstructionsAndAchievementResources.field_b != 0) {
            MeshMaterial.field_b = HuffmanDecoder.openGameAssetArchive(false, IntrusiveNode.field_c);
          }
          PlayfieldEntity.field_y = BufferedSocket.createConfiguredArchive(1, true, false, BossMusicAndConnectionState.field_a, (byte) 104);
          Bzip2State.field_k = BufferedSocket.createConfiguredArchive(1, true, false, SecondaryNodeDequeIterator.field_j, (byte) 104);
          SpriteAlignmentAndEntityQueue.field_b = BufferedSocket.createConfiguredArchive(1, true, false, WeaponInstructionsAndLoginMethod.field_c, (byte) 103);
          FrameTimer.field_f = PlayfieldEntity.field_y;
          IntrusiveDeque.field_d = 2;
          ProgressDialog.field_eb = Bzip2State.field_k;
        }
        if (IntrusiveDeque.field_d == 2) {
          if (MeshMaterial.field_b != null &&
            MeshMaterial.field_b.ensureIndexLoaded((byte) 95)) {
            if (MeshMaterial.field_b.hasGroupName(-20955, "")) {
              if (MeshMaterial.field_b.tryLoadGroupByName("", param1 ^ 9882)) {
                ArchiveNetworkClient.loadSharedInterfaceText((byte) 63, MeshMaterial.field_b);
                MeshMaterial.field_b = null;
                ModalDialogHost.resetFrameTimingHistory(32);
              }
            } else {
              MeshMaterial.field_b = null;
            }
          }
          if (null == MeshMaterial.field_b) {
            IntrusiveDeque.field_d = 3;
          }
        }
        if (IntrusiveDeque.field_d == 3 &&
          CommonUiAndMeshRenderingSupport.areStartupUiAssetsReady(SpriteAlignmentAndEntityQueue.field_b, Bzip2State.field_k, (byte) 107, PlayfieldEntity.field_y) &&
          ValidationStatusWidget.tryLoadAllArchiveGroups(SpriteAlignmentAndEntityQueue.field_b, -206)) {
          RotarySelectorRenderer.releaseSpriteDecoderMetadata((byte) -64);
          ValidationStatusIcon.clearStaticReferences((byte) 109);
          PowerupType.field_b = ValidationStatusWidget.field_J;
          FullscreenNoticeResources.field_t = false;
          StarCannon.initializeAccountInterface(SpriteAlignmentAndEntityQueue.field_b, QuickChatHelpAndProjection.field_i, -20169, PlayfieldEntity.field_y, Bzip2State.field_k);
          if (FullscreenStatusDialog.field_X ||
            AccountValidationResult.field_g != null) {
            stackIn_104_0 = AccountValidationResult.field_g;
            stackIn_105_1 = !(FullscreenStatusDialog.field_X);
            stackIn_107_2 = 0;
            stackIn_108_3 = !(FullscreenStatusDialog.field_X);
            FullscreenNoticeType.showAccountLoginPanel(stackIn_104_0, stackIn_105_1, stackIn_107_2, stackIn_108_3);
          }
          if (PasswordValidator.field_l) {
            PasswordErrorAndFrameResources.showAccountConnectionProgress((byte) -64);
          }
          if (DualLinkNode.field_l == null) {
            DualLinkNode.field_l = BaseMenuWidgetStyle.getStartupPcmMixer(param1 - 60);
            LoadingTextAndAchievementArtwork.field_e = SpriteState.getStartupLogoTimingOffset(true);
          }
          LoginDialogAndElapsedTime.initializeStartupLogo(DualLinkNode.field_l, param1 + 1, LoadingTextAndAchievementArtwork.field_e, SpriteAlignmentAndEntityQueue.field_b);
          PlayfieldEntity.field_y = null;
          SpriteAlignmentAndEntityQueue.field_b = null;
          Bzip2State.field_k = null;
          PacketBuffer.checkAppletUsernameParameter((java.applet.Applet) (this), 65);
          ModalDialogHost.resetFrameTimingHistory(param1 ^ -33);
          IntrusiveDeque.field_d = 10;
        }
        if (10 == IntrusiveDeque.field_d) {
          if (InstructionsAndAchievementResources.field_b != 0) {
            ChatRecordAndNameSuggestionText.field_g = HuffmanDecoder.openGameAssetArchive(false, PowerupDescriptionsAndTypes.field_d);
          }
          IntrusiveDeque.field_d = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (IntrusiveDeque.field_d == 11) {
          if (null != ChatRecordAndNameSuggestionText.field_g && (!ChatRecordAndNameSuggestionText.field_g.ensureIndexLoaded((byte) 101) ||
            !ChatRecordAndNameSuggestionText.field_g.tryLoadAllGroups(param1 + 29742))) {
            LoginIdentifier.setLoadingProgress(MeshVertexData.formatArchiveLoadingProgress(ChatRecordAndNameSuggestionText.field_g, HuffmanDecoder.field_e, MeshVertexData.field_L, (byte) -116), param1 ^ 13922, 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            IntrusiveDeque.field_d = 12;
            StripedProgressWidget.field_E = true;
          }
        }
        if (IntrusiveDeque.field_d == 12 &&
          !StripedProgressWidget.field_E) {
          IntrusiveDeque.field_d = 13;
        }
        if (IntrusiveDeque.field_d == 13) {
          var3Lifetime2 = 1;
          if (null != MeshVertexData.field_t) {
            stackIn_138_0 = (!MeshVertexData.field_t.advanceArchiveLoadingSequence((byte) 15)) ? 0 : 1;
            var3Lifetime2 = stackIn_138_0;
            LoginIdentifier.setLoadingProgress(MeshVertexData.field_t.field_h, -13923, MeshVertexData.field_t.field_i);
          }
          if (var3Lifetime2 != 0) {
            IntrusiveDeque.field_d = 20;
          }
        }
        if (!param0 &&
          RegistrationAgreementPane.field_E) {
          AchievementUnlockNotice.detachCanvasInputListeners(DialogMessagePane.field_E, false);
          this.replaceGameCanvas(-128);
          CanvasAndAudioSetup.attachCanvasInputListeners(true, DialogMessagePane.field_E);
        }
        if (RadialSelectorWidget.field_D[8]) {
          ChatRecordAndNameSuggestionText.writeReadyReflectionCheckResponses((byte) 10);
        }
    }

    final int pollAccountUiActions(int param0, boolean param1) {
        if (param0 != 17) {
          this.field_p = 0;
        }
        return this.processAccountUiActions(param0 ^ 26, true, param1);
    }

    private final void enablePacketTypeOne(byte param0) {
        RadialSelectorWidget.field_D[1] = true;
        if (param0 != -6) {
          this.updateLoginFlow((byte) 11);
        }
    }

    final void initializeFramework(int param0, int param1, int param2, int param3, boolean param4, int param5, boolean param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        InstructionsAndAchievementResources.field_b = this.field_n;
        SecondaryNodeQueueWithCursor.selectLocalizedLoadingMessages(InstructionsAndAchievementResources.field_b, param4);
        ProxyAuthenticationRequiredException.initializeGameConnectionState(this.field_u, InstructionsAndAchievementResources.field_b, 5000, LogoMeshAndSoftwareDrawing.field_e, param6, 22692, this.field_l, this.field_s, this.field_w, this.field_v, this.field_p, 5000, param0, this.field_q);
        LeaderboardFilterAndInputState.initializeArchiveServices(InstructionsAndAchievementResources.field_b, this.field_p, LogoMeshAndSoftwareDrawing.field_e, this.field_q, 78, this.field_w, param0, this.field_u, this.field_v);
        AccountCreationPhaseAndText.initializePunctuationKeyMappings(4039);
        ContentTransitionDialog.field_eb = GameTitleAndFullscreenText.createMouseWheelInput(5220);
        CanvasAndAudioSetup.attachCanvasInputListeners(true, DialogMessagePane.field_E);
        IntrusiveNode.field_c = param7;
        WeaponInstructionsAndLoginMethod.field_c = param1;
        PowerupDescriptionsAndTypes.field_d = param3;
        BossMusicAndConnectionState.field_a = param2;
        SecondaryNodeDequeIterator.field_j = param5;
        this.initializePacketLengths(-102);
        ValidatedTextField.onClientServicesInitialized(126);
    }

    private final void enablePacketTypeTwo(int param0) {
        int discarded$0 = 0;
        RadialSelectorWidget.field_D[2] = true;
        if (param0 != -1) {
          discarded$0 = this.attemptReconnect(-8);
        }
    }

    private final int processAccountUiActions(int param0, boolean param1, boolean param2) {
        try {
          Throwable decompiledCaughtException = null;
          int var4 = 0;
          int var5_int = 0;
          Exception var5 = null;
          String var7 = null;
          String var8 = null;
          Boolean var9 = null;
          PacketBuffer var10 = null;
          int var5_intLifetime1;
          int var5_intLifetime2;
          var4 = StripedProgressWidget.pollLoginUiAction(MusicTrackData.field_I, param2, InstructionsAndAchievementResources.field_b, (byte) 121);
          if (0 == var4) {
            throw new IllegalStateException();
          }
          if (1 == var4) {
            var5_int = AccountCreationResultPanel.pollAccountDetailsValidation((byte) -49, DiskArchiveRequest.buildPendingValidationDisplayName((byte) 10), AccountServiceResult.buildAccountValidationIdentifier(-1006263007));
            if (var5_int != -1) {
              AlphaWidgetContainer.applyAccountValidationReply(-111, UiWidget.field_r, ProgressMessageDialog.field_nb, var5_int);
              UiWidget.field_r = null;
              ProgressMessageDialog.field_nb = null;
            }
            var9 = ByteStorage.takePendingLoginBooleanReply((byte) 95);
            if (var9 != null) {
              BufferedSocket.recordAccountValidationResponse(var9.booleanValue(), (byte) 122);
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = FrameTimer.pollAccountCreationRequest(ByteStorage.isAccountCreationCheckboxSelected((byte) 123), this.field_x, QuickChatPhraseDefinition.getCurrentLoginIdentifier(111), ClientErrorReportingAndSignupText.getLoginPasswordText((byte) 96), FullscreenCountdownAndTooltipState.getRequestedAccountAge((byte) -18), AccountIdentifierAndBytePoolState.getRequestedAccountDisplayName(29084), (byte) -3);
            if (var5_intLifetime1 != -1) {
              LoadingTextAndDialogState.handleAccountCreationReply(var5_intLifetime1, ProgressMessageDialog.field_nb, UiWidget.field_r, (byte) 70);
              ProgressMessageDialog.field_nb = null;
              UiWidget.field_r = null;
            }
          }
          if (var4 == 3) {
            if (AccountValidationResult.field_j != -1 &&
              AccountValidationResult.field_j != 0) {
              AccountValidationResult.field_j = -1;
              RegistrationAndArchiveErrorText.resetArchiveConnectionErrors(-30294);
            }
            if (param1) {
              FrameTimer.field_h = false;
            } else {
              var5_intLifetime2 = FullscreenFocusCanvas.pollGameLoginRequest(ClientErrorReportingAndSignupText.getLoginPasswordText((byte) 117), this.field_r, this.field_x, false, -1, QuickChatPhraseDefinition.getCurrentLoginIdentifier(9));
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  AccountFeedbackMessages.showAccountOutcome(UiWidget.field_r, var5_intLifetime2, (byte) -77);
                  UiWidget.field_r = null;
                } else {
                  IndexedSpriteState.field_j = BoundedRandomAccessFile.field_a;
                  StatefulWidgetTheme.finishConnectionAttempt((byte) 14);
                  LoginScreenState.field_a = 10;
                  NodeHashTableWithCursor.field_c = false;
                }
              }
            }
          }
          if (var4 == 4) {
            if (QuickChatHelpAndProjection.field_i) {
              DirectByteStorage.clearSessionCookieAndReload(18065, DelayedPacketAndLoginHelpers.getActiveApplet(105));
            } else {
              NodeHashTableWithCursor.field_c = true;
              LoginScreenState.field_a = 10;
            }
          }
          if (var4 == 5) {
            TextLineMetrics.openQuitPage(DelayedPacketAndLoginHelpers.getActiveApplet(91), 337033697);
          }
          if (6 == var4 &&
            FullscreenNoticeResources.field_t) {
            LoginScreenState.field_a = 10;
          }
          if (7 == var4) {
            DequeWidgetContainer.openServerListPage(DelayedPacketAndLoginHelpers.getActiveApplet(param0 ^ 80), 32);
          }
          if (var4 == 8) {
            DirectByteStorage.clearSessionCookieAndReload(18065, DelayedPacketAndLoginHelpers.getActiveApplet(104));
          }
          if (9 == var4) {
            ValidationStatusWidget.openSupportPage(DelayedPacketAndLoginHelpers.getActiveApplet(99), param0 ^ -31162);
          }
          if (var4 == 10) {
            PlayfieldEffect.field_b.writeCipheredByte((byte) 73, 17);
          }
          if (param0 == var4) {
            LoginAccountCreationResources.reloadAppletPage(DelayedPacketAndLoginHelpers.getActiveApplet(86), 0);
          }
          if (12 == var4) {
            DiskCacheWorker.openRelativeBrowserPage(DebouncedFieldValidator.getPendingBrowserNavigationPath((byte) 114), DelayedPacketAndLoginHelpers.getActiveApplet(115), param0 + 91);
          }
          if (var4 == 13) {
            try {
              if (null == LoadingTextAndDialogState.field_b) {
                LoadingTextAndDialogState.field_b = new AsyncUrlDownload(LogoMeshAndSoftwareDrawing.field_e, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (LoadingTextAndDialogState.field_b.pollDownloadCompletion((byte) -127)) {
                var10 = LoadingTextAndDialogState.field_b.getDownloadedResponse((byte) 60);
                if (var10 != null) {
                  var7 = ReflectionCheckRequest.decodeCp1252String(0, 107, var10.payload, var10.position);
                  SliderTrackRenderer.onCountryListResponse(var7, param0 - 11);
                } else {
                  var8 = (String) null;
                  SliderTrackRenderer.onCountryListResponse((String) null, 0);
                }
                LoadingTextAndDialogState.field_b = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              ClientErrorReportingAndSignupText.reportClientError((Throwable) ((Object) var5), "S1", (byte) 111);
              SliderTrackRenderer.onCountryListResponse((String) null, param0 - 11);
              LoadingTextAndDialogState.field_b = null;
            }
          }
          if (var4 == 15) {
            LoginScreenState.field_a = 10;
          }
          if (16 == var4) {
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

    final static void showDefaultLoginDialog(int param0) {
        LoginDialogAndElapsedTime.replaceLoginDialog((String) null, "", (byte) 92);
        if (param0 != -1108) {
          NetworkGameClient.showDefaultLoginDialog(-89);
        }
    }

    private final void enablePacketTypeFour(int param0) {
        int var2 = 28 % ((param0 + 8) / 35);
        RadialSelectorWidget.field_D[4] = true;
    }

    final void updateLoginFlow(byte param0) {
        int discarded$33 = 0;
        int discarded$34 = 0;
        int var3;
        int stackIn_9_1 = 0;
        boolean stackIn_9_2 = false;
        Object stackIn_10_0;
        boolean stackIn_10_3;
        var3 = StarCannon.field_A;
        if (NodeHashTableWithCursor.isLoadingViewReady((byte) -21)) {
          stackIn_9_1 = 11;
          stackIn_9_2 = false;
          if (MenuSelectionInput.field_a == null) {
            stackIn_10_0 = this;
            stackIn_10_3 = false;
          } else {
            stackIn_10_0 = this;
            stackIn_10_3 = true;
          }
          discarded$33 = this.processAccountUiActions(stackIn_9_1, stackIn_9_2, stackIn_10_3);
        } else {
          if (IntrusiveDeque.field_d >= 10) {
            if (!StartupAndTriangleRenderingSupport.isStartupLogoAnimationFinished(-35)) {
              DebouncedFieldValidator.advanceStartupLogoTick(1);
            } else {
              if (LoginScreenState.field_a != 0) {
                IndexedSpriteState.updateAccountDialogInput(MusicTrackData.field_I, 150);
              } else {
                discarded$34 = this.processAccountUiActions(11, false, false);
              }
            }
          }
        }
        if (param0 > -20) {
          this.initializePacketLengths(66);
        }
    }

    private final void enableCommonPacketTypes(boolean param0, int param1) {
        RadialSelectorWidget.field_D[16] = true;
        RadialSelectorWidget.field_D[7] = true;
        RadialSelectorWidget.field_D[18] = true;
        RadialSelectorWidget.field_D[8] = param0;
        RadialSelectorWidget.field_D[17] = true;
        RadialSelectorWidget.field_D[3] = true;
        RadialSelectorWidget.field_D[param1] = true;
    }

    final void configurePacketTypes(boolean param0, boolean param1, boolean param2, boolean param3, int param4) {
        this.enableCommonPacketTypes(false, 0);
        if (param0) {
          this.enablePacketTypeOne((byte) -6);
        }
        if (param3) {
          this.enablePacketTypeTwo(-1);
        }
        if (param1) {
          this.enablePacketTypeFour(-57);
        }
        if (param4 == -752) {
          if (param2) {
            this.enablePacketTypeFive(98);
          }
          return;
        }
    }

    final void startWithDefaultSize(int param0, int param1, String param2) {
        if (param0 != -15028) {
          return;
        }
        try {
          this.readAppletParameters(param1, param2, 480, 640, (byte) -25);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ag.IA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final int attemptReconnect(int param0) {
        int var2;
        int var3;
        if (this.field_b) {
          return -1;
        }
        if (!RichTextLayout.isOnlineLoginStageDisconnected((byte) -91)) {
          return -1;
        }
        if (FrameTimer.field_h) {
          return -1;
        }
        var2 = FullscreenFocusCanvas.pollGameLoginRequest(ClientErrorReportingAndSignupText.getLoginPasswordText((byte) 108), this.field_r, this.field_x, true, -1, QuickChatPhraseDefinition.getCurrentLoginIdentifier(114));
        if (var2 == -1) {
          return -1;
        }
        if (0 != var2 &&
          1 != var2) {
          if (!DefaultTextWidgetRenderer.field_p) {
            this.showErrorPage("reconnect", false);
          }
          SecondaryNodeDequeIterator.transitionToLeaderboardLoginStage(-88);
          var3 = 77 / ((param0 - 63) / 62);
          AccountFeedbackMessages.showAccountOutcome(UiWidget.field_r, var2, (byte) -77);
          FrameTimer.field_h = true;
          HyperlinkRendererAndOfferParameters.field_a = ClientClockAndFramePresentation.correctedCurrentTimeMillis(103) + 15000L;
          return var2;
        }
        if (LoginScreenState.field_a == 11 &&
          AccountValidationResult.field_j == 0) {
          StatefulWidgetTheme.finishConnectionAttempt((byte) 14);
        }
        return var2;
    }

    private final void handleOpenUrlPacket(byte param0) {
        int var2 = RichTextLayout.field_p.readUnsignedByte(7909);
        if (param0 < 20) {
          this.enableCommonPacketTypes(true, -88);
        }
        int var3 = (1 & var2) != 0 ? 1 : 0;
        int var4 = SpriteBackedWidgetStyle.field_g - 1;
        byte[] var5 = new byte[var4];
        RichTextLayout.field_p.readCipheredBytes(var4, (byte) -54, var5, 0);
        NetworkGameClient.openExternalUrl(var3 != 0, DualLinkNode.decodeCp1252Bytes(127, var5), 64, DelayedPacketAndLoginHelpers.getActiveApplet(126));
    }

    private final void readAppletParameters(int param0, String param1, int param2, int param3, byte param4) {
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
            if (!this.allowAppletStartup(57)) {
              return;
            }
            this.field_u = this.getCodeBase().getHost();
            var6 = this.field_u.toLowerCase();
            stackIn_7_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_r = stackIn_7_1;
            this.field_v = Integer.parseInt(this.getParameter("gameport1"));
            this.field_q = Integer.parseInt(this.getParameter("gameport2"));
            if (param4 != -25) {
              this.field_n = 113;
            }
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_p = Integer.parseInt(var7);
            }
            this.field_w = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_l = Long.parseLong(this.getParameter("instanceid"));
            this.field_s = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_n = Integer.parseInt(var8);
            }
            if (this.field_n >= 5) {
              this.field_n = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_x = Integer.parseInt(var9);
            }
            PasswordValidator.field_l = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet((byte) 126, param1, this.field_w, 32, param2, param3, param0);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            ClientErrorReportingAndSignupText.reportClientError((Throwable) ((Object) var6_ref), (String) null, (byte) 100);
            this.showErrorPage("crash", false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_26_0 = var6_ref2;
          stackIn_26_1 = new StringBuilder().append("ag.PA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    protected NetworkGameClient() {
    }

    private final void enablePacketTypeFive(int param0) {
        RadialSelectorWidget.field_D[5] = true;
        if (param0 <= 97) {
          this.field_q = -96;
        }
    }

    static {
        field_k = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
        field_m = new PowerupType(1, 2, 2, 0);
    }
}
