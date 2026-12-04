/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FunOrbClient extends GameApplet {
    private boolean booleanState0007;
    private int integerState0055;
    private int integerState0056;
    private int integerState0057;
    private int integerState0058;
    private int integerState0059;
    private boolean booleanState0008;
    private int integerState0060;
    private long longState0002;
    String stringState0042;
    private boolean booleanState0009;

    private final void enablePacketFive(byte byteArgument1) {
        try {
          PasswordValidator.booleanArrayState0010[5] = true;
          if (byteArgument1 <= 62) {
            this.longState0002 = -10L;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bd.GA(" + byteArgument1 + ')');
        }
    }

    private final void enablePacketSix(int integerArgument1) {
        try {
          PasswordValidator.booleanArrayState0010[6] = true;
          if (integerArgument1 != -1) {
            this.readSessionCookieUpdate(-42);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bd.EA(" + integerArgument1 + ')');
        }
    }

    private final int processAccountUiActions(boolean booleanArgument1, int integerArgument2, boolean booleanArgument3) {
        try {
          int stackIntegerLocal1 = 0;
          int stackIntegerLocal2 = 0;
          int stackIntegerLocal3 = 0;
          Throwable caughtExceptionLocal4 = null;
          int integerLocal5 = 0;
          RuntimeException runtimeExceptionLocal6 = null;
          int integerLocal7 = 0;
          int integerLocal8 = 0;
          Exception exceptionLocal9 = null;
          String stringLocal10 = null;
          int integerLocal11 = 0;
          String stringLocal12 = null;
          String stringLocal13 = null;
          Boolean booleanLocal14 = null;
          PacketBuffer packetBufferLocal15 = null;
          int integerLocal16;
          int integerLocal17;
          integerLocal11 = DekoBlokoClient.obfuscationControl ? 1 : 0;
          try {
            integerLocal5 = -3 % ((6 - integerArgument2) / 36);
            integerLocal7 = Js5ArchiveManager.pollAccountDialogAction(255, AgeValidator.integerState0360, booleanArgument1, HuffmanCodec.integerState0353);
            if (integerLocal7 == 0) {
              throw new IllegalStateException();
            }
            if (integerLocal7 == 1) {
              integerLocal8 = QuickChatPhraseArchive.pollAccountDetailsValidation(SoundAndChatReportSupport.createDisplayNameValidationField((byte) -89), EmailLoginCredentials.createEmailValidationField((byte) -117), 125);
              if (-1 != integerLocal8) {
                BirthDateValidator.handleAccountCreationResponse(EditableTextField.stringState0483, StandardContentDialog.stringArrayState0030, integerLocal8, -677);
                EditableTextField.stringState0483 = null;
                StandardContentDialog.stringArrayState0030 = null;
              }
              booleanLocal14 = LoginResponseAndMatchAssets.consumePendingLoginResponseFlag(24994);
              if (booleanLocal14 != null) {
                TextHotspotBounds.recordAccountValidationResponse(booleanLocal14.booleanValue(), false);
              }
            }
            if (integerLocal7 == 2) {
              integerLocal16 = NodeDequeCursor.pollAccountCreation(AccountRequestAndQuickChatSupport.getPasswordForAccountRequest(2), QuickChatPhraseArchive.getRegistrationAgeInput((byte) -97), GameMenuAndAccountSupport.getEmailForAccountRequest(116), AccountNameState.getDisplayNameForAccountRequest(-48), 0, this.integerState0056, QuickChatPhraseArchive.shouldSendAccountNewsUpdates(1));
              if (integerLocal16 != -1) {
                EmailValidationError.storeAccountCreationResponse(StandardContentDialog.stringArrayState0030, integerLocal16, EditableTextField.stringState0483, 0);
                EditableTextField.stringState0483 = null;
                StandardContentDialog.stringArrayState0030 = null;
              }
            }
            if (3 == integerLocal7) {
              if (LobbyListPane.integerState0722 != -1 &&
                LobbyListPane.integerState0722 != 0) {
                LobbyListPane.integerState0722 = -1;
                WidgetStateStyle.resetArchiveConnectionFailureState((byte) -115);
              }
              if (!booleanArgument3) {
                integerLocal17 = WidgetStateStyle.pollGameLoginRequest(AccountNameState.getDisplayNameForAccountRequest(-48), this.booleanState0008, AccountRequestAndQuickChatSupport.getPasswordForAccountRequest(2), (byte) 55, this.integerState0056, false);
                if (-1 != integerLocal17) {
                  if (integerLocal17 != 0) {
                    ArchiveNetworkClient.handleLoginResponse(EditableTextField.stringState0483, 0, integerLocal17);
                    EditableTextField.stringState0483 = null;
                  } else {
                    StrongObjectCacheEntry.longState0049 = GameAssets.longState0046;
                    KeyboardInputHandler.finishAccountRequestAndShowProgress(1);
                    ClientTextAndPackedDataSupport.booleanState0194 = false;
                    StartupScreenshotAndLobbySupport.integerState0269 = 10;
                  }
                }
              } else {
                ArchiveProvider.booleanState0126 = false;
              }
            }
            if (integerLocal7 == 4) {
              if (!UiComponent.booleanState0017) {
                ClientTextAndPackedDataSupport.booleanState0194 = true;
                StartupScreenshotAndLobbySupport.integerState0269 = 10;
              } else {
                DualNode.clearSessionCookieAndReload(DraggableWidgetContainer.getActiveApplet(25144), (byte) -57);
              }
            }
            if (integerLocal7 == 5) {
              TextHotspotBounds.openQuitPage((byte) -17, DraggableWidgetContainer.getActiveApplet(25144));
            }
            if (integerLocal7 == 6 &&
              RichTextWidget.booleanState0152) {
              StartupScreenshotAndLobbySupport.integerState0269 = 10;
            }
            if (integerLocal7 == 7) {
              AchievementSubmission.openServerListPage((byte) 96, DraggableWidgetContainer.getActiveApplet(25144));
            }
            if (8 == integerLocal7) {
              DualNode.clearSessionCookieAndReload(DraggableWidgetContainer.getActiveApplet(25144), (byte) -57);
            }
            if (9 == integerLocal7) {
              HashNode.openSupportPage(-114, DraggableWidgetContainer.getActiveApplet(25144));
            }
            if (10 == integerLocal7) {
              SocketFactory.cipherPacketBufferState0002.writeCipheredByte(17, -4);
            }
            if (integerLocal7 == 11) {
              LobbyContactRow.reloadAppletPage(DraggableWidgetContainer.getActiveApplet(25144), 30307);
            }
            if (integerLocal7 == 12) {
              AppletPageNavigation.openAppletRelativePage(ReturnedShapeUpdate.getPendingBrowserPage(-30185), -88, DraggableWidgetContainer.getActiveApplet(25144));
            }
            if (13 == integerLocal7) {
              try {
                if (VertexMesh.networkSupport008State0001 == null) {
                  VertexMesh.networkSupport008State0001 = new AsyncUrlDownload(GzipDecompressor.platformServiceState0003, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
                }
                if (VertexMesh.networkSupport008State0001.pollDownloadCompletion(-125)) {
                  packetBufferLocal15 = VertexMesh.networkSupport008State0001.getDownloadedResponse(false);
                  if (packetBufferLocal15 != null) {
                    stringLocal10 = ModelDecodingAndLobbyLabels.decodeCp1252(packetBufferLocal15.payload, 0, 0, packetBufferLocal15.position);
                    ContextualClientException.onCountryListResponse(stringLocal10, (byte) 45);
                  } else {
                    stringLocal12 = (String) null;
                    ContextualClientException.onCountryListResponse((String) null, (byte) 45);
                  }
                  VertexMesh.networkSupport008State0001 = null;
                }
              } catch (java.lang.Exception caughtParameterLocal18) {
                caughtExceptionLocal4 = caughtParameterLocal18;
                exceptionLocal9 = (Exception) (Object) caughtExceptionLocal4;
                NetworkArchiveRequestManager.reportClientError((Throwable) ((Object) exceptionLocal9), 16408, "S1");
                stringLocal13 = (String) null;
                ContextualClientException.onCountryListResponse((String) null, (byte) 45);
                VertexMesh.networkSupport008State0001 = null;
              }
            }
            if (integerLocal7 == 15) {
              StartupScreenshotAndLobbySupport.integerState0269 = 10;
            }
            if (integerLocal7 == 16) {
              stackIntegerLocal1 = 1;
              return stackIntegerLocal1;
            }
            if (17 != integerLocal7) {
              stackIntegerLocal3 = 0;
              return stackIntegerLocal3;
            }
            stackIntegerLocal2 = 2;
            return stackIntegerLocal2;
          } catch (java.lang.RuntimeException caughtParameterLocal19) {
            caughtExceptionLocal4 = caughtParameterLocal19;
            runtimeExceptionLocal6 = (RuntimeException) (Object) caughtExceptionLocal4;
            throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal6), "bd.HA(" + booleanArgument1 + ',' + integerArgument2 + ',' + booleanArgument3 + ')');
          }
        } catch (RuntimeException | Error uncheckedExceptionLocal20) {
          throw uncheckedExceptionLocal20;
        } catch (Throwable checkedExceptionLocal21) {
          throw new RuntimeException(checkedExceptionLocal21);
        }
    }

    private final void readSessionCookieUpdate(int integerArgument1) {
        String stringLocal1 = null;
        RuntimeException caughtExceptionLocal2 = null;
        RuntimeException runtimeExceptionLocal3 = null;
        try {
          stringLocal1 = MusicTrack.readSessionCookieValue(integerArgument1 ^ -12040);
          AppletSessionCookie.writeAppletSessionCookie(DraggableWidgetContainer.getActiveApplet(25144), -1, stringLocal1);
          if (integerArgument1 != 0) {
            this.dispatchCommonPacket((byte) 100);
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal4) {
          caughtExceptionLocal2 = caughtParameterLocal4;
          runtimeExceptionLocal3 = caughtExceptionLocal2;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal3), "bd.QA(" + integerArgument1 + ')');
        }
    }

    final void updateLoginFlow(int integerArgument1) {
        int discarded$0 = 0;
        int discarded$1 = 0;
        int integerLocal3 = 0;
        boolean stackBooleanLocal4 = false;
        RuntimeException caughtExceptionLocal5 = null;
        RuntimeException runtimeExceptionLocal6 = null;
        integerLocal3 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (integerArgument1 != 10) {
            return;
          }
          if (ResizableModalDialog.isMainInterfaceReady((byte) 124)) {
            stackBooleanLocal4 = (null != MultiplayerRankingTable.fullscreenCanvasState0001);
            discarded$0 = this.processAccountUiActions(stackBooleanLocal4, -41, false);
          } else {
            if (ContentTransitionDialog.integerState0091 >= 10) {
              if (!CheckboxWidget.hasStartupLogoIntroElapsed(480)) {
                StrongObjectCacheEntry.advanceStartupLogoTick((byte) -70);
                return;
              }
              if (StartupScreenshotAndLobbySupport.integerState0269 == 0) {
                discarded$1 = this.processAccountUiActions(false, -104, false);
                return;
              }
              FullscreenCanvas.updateAccountDialogInput(HuffmanCodec.integerState0353, (byte) -101);
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal7) {
          caughtExceptionLocal5 = caughtParameterLocal7;
          runtimeExceptionLocal6 = caughtExceptionLocal5;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal6), "bd.MA(" + integerArgument1 + ')');
        }
    }

    private final void enablePacketsElevenToThirteen(byte byteArgument1) {
        try {
          PasswordValidator.booleanArrayState0010[13] = true;
          PasswordValidator.booleanArrayState0010[12] = true;
          PasswordValidator.booleanArrayState0010[11] = true;
          if (byteArgument1 != 13) {
            this.integerState0056 = -26;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bd.KA(" + byteArgument1 + ')');
        }
    }

    final void serviceFramework(boolean booleanArgument1, int integerArgument2) {
        int stackIntegerLocal1 = 0;
        int stackIntegerLocal2 = 0;
        int stackIntegerLocal3 = 0;
        int stackIntegerLocal4 = 0;
        String stackStringLocal5 = null;
        int stackIntegerLocal6;
        boolean stackBooleanLocal7;
        int stackIntegerLocal8 = 0;
        RuntimeException caughtExceptionLocal9 = null;
        int integerLocal10 = 0;
        RuntimeException runtimeExceptionLocal11 = null;
        java.awt.Dimension dimensionLocal12 = null;
        int integerLocal13 = 0;
        java.awt.Container containerLocal14 = null;
        int integerLocal15;
        int integerLocal16;
        integerLocal13 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (AccountAndLobbyLabels.displayModeControllerState0001 != null) {
            if (null == MultiplayerRankingTable.fullscreenCanvasState0001) {
              containerLocal14 = TextFieldValidator.getActiveCanvasContainer((byte) 126);
              dimensionLocal12 = containerLocal14.getSize();
              AccountAndLobbyLabels.displayModeControllerState0001.setRequestedSize(dimensionLocal12.width, false, dimensionLocal12.height);
            }
            AccountAndLobbyLabels.displayModeControllerState0001.updateSize(false);
          }
          SoftwareFramebuffer.drainKeyboardEventsToFrameState(19012);
          FullscreenCanvas.snapshotMouseInput(-2);
          if (!AccountValidationRequest.shouldDrawStartupSequence((byte) -35) &&
            StartupScreenshotAndLobbySupport.integerState0269 != 11) {
            MenuEffectsAndRankingRequests.processFullscreenDialogInput(-52);
          }
          if (null != LobbyOptionAndOverlaySupport.mouseWheelInputState0001) {
            HuffmanCodec.integerState0353 = LobbyOptionAndOverlaySupport.mouseWheelInputState0001.pollWheelRotation(60);
          }
          if (NodeHashTable.isGameSessionConnected(-12851)) {
            integerLocal10 = KeyboardInputHandler.getTickRate((byte) -74) * 1200;
            if (this.booleanState0009 ||
              !(integerLocal10 >= UiTextAndColourSupport.getTicksSinceKeyboardInput((byte) -108)) &&
              !(integerLocal10 >= Js5ArchiveManager.getTicksSinceMouseInput((byte) -40))) {
              this.booleanState0009 = false;
              NodeHashTable.closeGameSocket(79);
              LoginCredentialKind.advanceToAccountLoginStage(false);
              ArchiveNetworkClient.handleLoginResponse(HighscoreTableRequests.stringState0035, integerArgument2 ^ -11, 2);
              EmailValidationError.clearStaticReferences((byte) 84);
              ArchiveProvider.booleanState0126 = true;
              PlayerBoardUpdateQueue.longState0026 = ClientInputAndArtworkState.correctedCurrentTimeMillis(integerArgument2 + 15) + 15000L;
            }
          }
          if (LobbyListPane.integerState0722 == -1 ||
            LobbyListPane.integerState0722 == 0) {
            stackIntegerLocal1 = (LobbyListPane.integerState0722 == -1) ? 1 : 0;
            integerLocal15 = stackIntegerLocal1;
            LobbyListPane.integerState0722 = FullscreenStatusDialog.pollArchiveNetwork(102);
            if (integerLocal15 != 0 &&
              LobbyListPane.integerState0722 == 0 &&
              StartupScreenshotAndLobbySupport.integerState0269 == 11 &&
              !RichTextLayout.canAttemptAccountReconnect((byte) -57)) {
              KeyboardInputHandler.finishAccountRequestAndShowProgress(1);
            }
            if (-1 != LobbyListPane.integerState0722 &&
              LobbyListPane.integerState0722 != 0) {
              PlayerBoardUpdateQueue.longState0026 = ClientInputAndArtworkState.correctedCurrentTimeMillis(4) + 15000L;
            }
          }
          if (LobbyListPane.integerState0722 != -1 &&
            LobbyListPane.integerState0722 != 0) {
            if (ContentTransitionDialog.integerState0091 < 10) {
              if (LobbyListPane.integerState0722 == 3) {
                this.showErrorPage(true, "js5crc");
              } else {
                if (4 == LobbyListPane.integerState0722) {
                  this.showErrorPage(true, "js5io");
                } else {
                  if (LobbyListPane.integerState0722 != 2) {
                    if (LobbyListPane.integerState0722 == 5) {
                      this.showErrorPage(true, "outofdate");
                    } else {
                      this.showErrorPage(true, "js5connect");
                    }
                  } else {
                    this.showErrorPage(true, "js5connect_full");
                  }
                }
              }
            } else {
              if (StartupScreenshotAndLobbySupport.integerState0269 >= 10) {
                LoginCredentialKind.advanceToAccountLoginStage(false);
                if (LobbyListPane.integerState0722 == 3) {
                  ArchiveNetworkClient.handleLoginResponse(ChatHistoryState.stringState0249, 0, 256);
                } else {
                  if (4 == LobbyListPane.integerState0722) {
                    ArchiveNetworkClient.handleLoginResponse(ClientNoticeAndOverlaySupport.stringState0549, integerArgument2 + 11, 256);
                  } else {
                    if (2 == LobbyListPane.integerState0722) {
                      ArchiveNetworkClient.handleLoginResponse(GameTextResources.stringState0298, 0, 256);
                    } else {
                      if (LobbyListPane.integerState0722 != 5) {
                        ArchiveNetworkClient.handleLoginResponse(ComponentContainer.stringState0307, 0, 256);
                      } else {
                        ArchiveNetworkClient.handleLoginResponse(RootInterfaceState.stringState0018, integerArgument2 + 11, 5);
                      }
                    }
                  }
                }
                ArchiveProvider.booleanState0126 = true;
              }
            }
          }
          if ((LobbyListPane.integerState0722 != -1 &&
            LobbyListPane.integerState0722 != 0 ||
            RichTextLayout.canAttemptAccountReconnect((byte) -112)) &&
            ClientInputAndArtworkState.correctedCurrentTimeMillis(4) >= PlayerBoardUpdateQueue.longState0026) {
            ArchiveProvider.booleanState0126 = false;
            if (LobbyListPane.integerState0722 != -1 &&
              0 != LobbyListPane.integerState0722) {
              LobbyListPane.integerState0722 = -1;
              WidgetStateStyle.resetArchiveConnectionFailureState((byte) -116);
            }
          }
          if (LobbyListPane.integerState0722 == 0 &&
            !RichTextLayout.canAttemptAccountReconnect((byte) -112)) {
            AccountRegistrationPanel.booleanState0185 = false;
          }
          if (ContentTransitionDialog.integerState0091 == 0 &&
            TextLineMetrics.pollMasterArchiveIndexReady(48)) {
            ContentTransitionDialog.integerState0091 = 1;
          }
          if (ContentTransitionDialog.integerState0091 == 1) {
            if (0 != AgeValidator.integerState0360) {
              NodeDeque.resourceArchiveState0025 = VertexMesh.openGameResourceArchive(PopupLayoutAndChatInputSupport.integerState0856, 34);
            }
            MenuSelectionInput.resourceArchiveState0021 = AccountRegistrationPanel.openClientResourceArchive(1, integerArgument2 + 131, false, true, TileSpriteRenderer.integerState0112);
            PcmPlayerService.resourceArchiveState0020 = AccountRegistrationPanel.openClientResourceArchive(1, 127, false, true, DefaultTextWidgetRenderer.integerState0014);
            StandardContentDialog.resourceArchiveState0016 = AccountRegistrationPanel.openClientResourceArchive(1, 113, false, true, ReturnedShape.integerState0697);
            RootInterfaceState.resourceArchiveState0002 = MenuSelectionInput.resourceArchiveState0021;
            ContentTransitionDialog.integerState0091 = 2;
            GameSession.resourceArchiveState0019 = PcmPlayerService.resourceArchiveState0020;
          }
          if (ContentTransitionDialog.integerState0091 == 2) {
            if (NodeDeque.resourceArchiveState0025 != null &&
              NodeDeque.resourceArchiveState0025.ensureIndexLoaded((byte) 121)) {
              if (NodeDeque.resourceArchiveState0025.hasGroupName("", integerArgument2 ^ -11)) {
                if (NodeDeque.resourceArchiveState0025.tryLoadGroupByName("", (byte) -94)) {
                  TranslatedUiText.loadSharedInterfaceText(NodeDeque.resourceArchiveState0025, (byte) 117);
                  NodeDeque.resourceArchiveState0025 = null;
                  NodeDeque.resetClientFrameTiming(true);
                }
              } else {
                NodeDeque.resourceArchiveState0025 = null;
              }
            }
            if (NodeDeque.resourceArchiveState0025 == null) {
              ContentTransitionDialog.integerState0091 = 3;
            }
          }
          if (3 == ContentTransitionDialog.integerState0091 &&
            AccountValidationRequest.areStartupUiAssetsReady(MenuSelectionInput.resourceArchiveState0021, PcmPlayerService.resourceArchiveState0020, -21, StandardContentDialog.resourceArchiveState0016) &&
            DebouncedFieldValidator.tryLoadAllArchiveGroups(StandardContentDialog.resourceArchiveState0016, -2147483648)) {
            BoardArtworkAndLabels.clearCachedLoadingImage(-8621);
            VerticalScrollPane.checkAccountUnlockResetGuard((byte) 112);
            RichTextWidget.booleanState0152 = false;
            LoginPanel.stringState0227 = SoftwareFramebuffer.stringState0616;
            DraggableWidgetContainer.initializeAccountInterface(MenuSelectionInput.resourceArchiveState0021, StandardContentDialog.resourceArchiveState0016, (byte) 76, UiComponent.booleanState0017, PcmPlayerService.resourceArchiveState0020);
            if (SoundAndChatReportSupport.booleanState0054 ||
              null != AchievementPopupEntry.stringState0584) {
              stackIntegerLocal2 = (SoundAndChatReportSupport.booleanState0054) ? 0 : 1;
              stackIntegerLocal3 = stackIntegerLocal2;
              stackIntegerLocal4 = -86;
              stackStringLocal5 = AchievementPopupEntry.stringState0584;
              if (SoundAndChatReportSupport.booleanState0054) {
                stackIntegerLocal6 = stackIntegerLocal3;
                stackBooleanLocal7 = false;
              } else {
                stackIntegerLocal6 = stackIntegerLocal2;
                stackBooleanLocal7 = true;
              }
              AccountDialogAndChatSupport.openLoginDialogWithIntegerArgument(stackIntegerLocal6 != 0, stackIntegerLocal4, stackStringLocal5, stackBooleanLocal7);
            }
            if (LobbyLabelsAndMode.booleanState0131) {
              EditableTextField.showProgressAndQueueOptionalGuestAction(false);
            }
            if (null == MouseWheelInput.pcmStreamMixerState0002) {
              MouseWheelInput.pcmStreamMixerState0002 = TextHotspotBounds.getSharedPcmMixer(15000);
              RichTextLayout.integerState0161 = ArchiveContainerDecoder.getStartupAnimationDelay(1);
            }
            ChatAndAccountState.initializeStartupLogoAnimation(StandardContentDialog.resourceArchiveState0016, RichTextLayout.integerState0161, MouseWheelInput.pcmStreamMixerState0002, 20350);
            MenuSelectionInput.resourceArchiveState0021 = null;
            PcmPlayerService.resourceArchiveState0020 = null;
            StandardContentDialog.resourceArchiveState0016 = null;
            NodeDequeCursor.checkAppletUsernameParameter((java.applet.Applet) (this), false);
            NodeDeque.resetClientFrameTiming(true);
            ContentTransitionDialog.integerState0091 = 10;
          }
          if (~ContentTransitionDialog.integerState0091 == integerArgument2) {
            if (0 != AgeValidator.integerState0360) {
              UsernameLoginCredentials.resourceArchiveState0027 = VertexMesh.openGameResourceArchive(InterfaceGeometryAndChatSupport.integerState0262, 112);
            }
            ContentTransitionDialog.integerState0091 = 11;
          }
          boolean frameRemainderLocal17 = true;
          if (ContentTransitionDialog.integerState0091 == 11) {
            if (null != UsernameLoginCredentials.resourceArchiveState0027 && (!UsernameLoginCredentials.resourceArchiveState0027.ensureIndexLoaded((byte) 121) ||
              !UsernameLoginCredentials.resourceArchiveState0027.tryLoadAllGroups(false))) {
              RichTextWidget.setStartupProgress(0.0f, -78, ArchiveIndex.formatArchiveLoadingProgress(UsernameLoginCredentials.resourceArchiveState0027, ClientStartupRouteState.stringState0174, true, GameBoardSet.stringState0137));
              frameRemainderLocal17 = false;
            }
            else {
              ContentTransitionDialog.integerState0091 = 12;
              ArchiveProvider.booleanState0127 = true;
            }
          }
          if (12 == ContentTransitionDialog.integerState0091 &&
            !ArchiveProvider.booleanState0127) {
            ContentTransitionDialog.integerState0091 = 13;
          }
          if (ContentTransitionDialog.integerState0091 == 13) {
            integerLocal16 = 1;
            if (GameAssets.mixedSupport014State0001 != null) {
              stackIntegerLocal8 = (!GameAssets.mixedSupport014State0001.pollArchiveLoads(-57)) ? 0 : 1;
              integerLocal16 = stackIntegerLocal8;
              RichTextWidget.setStartupProgress(GameAssets.mixedSupport014State0001.floatState0001, integerArgument2 + 82, GameAssets.mixedSupport014State0001.stringState0068);
            }
            if (integerLocal16 != 0) {
              ContentTransitionDialog.integerState0091 = 20;
            }
          }
          if (!booleanArgument1 &&
            LoginCredentials.booleanState0086) {
            LobbyPlayerRow.detachCanvasKeyboardMouseAndWheelInput(false, AchievementsAndQuickChatState.canvasState0001);
            this.recreateAppletCanvas((byte) -91);
            ChatMessage.attachCanvasKeyboardMouseAndWheelInput(AchievementsAndQuickChatState.canvasState0001, (byte) -97);
          }
          if (PasswordValidator.booleanArrayState0010[8]) {
            GameMenuOption.flushReadyReflectionReplies(integerArgument2 - 82);
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal18) {
          caughtExceptionLocal9 = caughtParameterLocal18;
          runtimeExceptionLocal11 = caughtExceptionLocal9;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal11), "bd.RA(" + booleanArgument1 + ',' + integerArgument2 + ')');
        }
    }

    final int pollAccountAndSessionDialogs(boolean booleanArgument1, byte byteArgument2) {
        RuntimeException runtimeExceptionLocal1 = null;
        int stackIntegerLocal2 = 0;
        RuntimeException caughtExceptionLocal3 = null;
        try {
          if (byteArgument2 != 102) {
            this.booleanState0007 = false;
          }
          stackIntegerLocal2 = this.processAccountUiActions(booleanArgument1, byteArgument2 ^ -124, true);
          return stackIntegerLocal2;
        } catch (java.lang.RuntimeException caughtParameterLocal4) {
          caughtExceptionLocal3 = caughtParameterLocal4;
          runtimeExceptionLocal1 = caughtExceptionLocal3;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal1), "bd.NA(" + booleanArgument1 + ',' + byteArgument2 + ')');
        }
    }

    final void dispatchCommonPacket(byte byteArgument1) {
        int stackIntegerLocal1 = 0;
        boolean stackBooleanLocal2 = false;
        RuntimeException caughtExceptionLocal3 = null;
        int integerLocal4 = 0;
        RuntimeException runtimeExceptionLocal5 = null;
        ChatMessage mixedSupport056Local6 = null;
        int integerLocal7 = 0;
        integerLocal7 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (byteArgument1 < 115) {
            this.updateLoginFlow(-60);
          }
          integerLocal4 = HashNode.integerState0070;
          if (integerLocal4 < 64 &&
            PasswordValidator.booleanArrayState0010[integerLocal4]) {
            if (integerLocal4 == 0) {
              return;
            }
            if (integerLocal4 != 1) {
              if (2 != integerLocal4) {
                if (integerLocal4 == 3) {
                  DelegatingCanvas.handleAchievementServiceReply(69);
                } else {
                  if (integerLocal4 != 4) {
                    if (5 == integerLocal4) {
                      LobbyPacketAndAccountSupport.readPendingServiceResponse(14750);
                    } else {
                      if (integerLocal4 != 6) {
                        if (7 != integerLocal4) {
                          if (integerLocal4 == 8) {
                            ProgressDialog.readReflectionCheckRequest(QuickChatPhraseArchive.integerState0759, GzipDecompressor.platformServiceState0003, 4210752, LabeledWidgetContainer.cipherPacketBufferState0001);
                          } else {
                            if (integerLocal4 == 16) {
                              TextFieldValidator.readCurrentDisplayName(140);
                            } else {
                              if (integerLocal4 != 11 &&
                                integerLocal4 != 12) {
                                if (13 == integerLocal4) {
                                  ArrayWidgetContainer.readSocialListUpdate(false);
                                  return;
                                }
                                if (17 == integerLocal4) {
                                  this.readBrowserNavigationPacket(-33);
                                  return;
                                }
                                if (integerLocal4 == 18) {
                                  Js5ArchiveManager.readQuickChatOnlyLobbyFlag(27721);
                                  return;
                                }
                                NetworkArchiveRequestManager.reportClientError((Throwable) null, 16408, "MGS1: " + BufferedSocket.formatInboundPacketDiagnostic((byte) 52));
                                NodeHashTable.closeGameSocket(65);
                                return;
                              }
                              stackIntegerLocal1 = 0;
                              stackBooleanLocal2 = (integerLocal4 == 12);
                              mixedSupport056Local6 = AchievementSubmission.readChatMessagePacket(stackIntegerLocal1, stackBooleanLocal2);
                              MultiplayerRankingTable.appendUniqueChatMessage(mixedSupport056Local6, true);
                            }
                          }
                        } else {
                          this.readSessionCookieUpdate(0);
                        }
                      } else {
                        MultiplayerRankingResponses.readMultiplayerRankingResponse((byte) 112);
                      }
                    }
                  } else {
                    NodeHashTableIterator.readLevelProgressResponse((byte) 53);
                  }
                }
              } else {
                GameMenuPanel.readHighscoreResponse((byte) 48);
              }
            } else {
              StrongObjectCacheEntry.readLookupAcknowledgement((byte) -21);
            }
            return;
          }
          NetworkArchiveRequestManager.reportClientError((Throwable) null, 16408, "MGS2: " + BufferedSocket.formatInboundPacketDiagnostic((byte) 127));
          NodeHashTable.closeGameSocket(119);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal8) {
          caughtExceptionLocal3 = caughtParameterLocal8;
          runtimeExceptionLocal5 = caughtExceptionLocal3;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal5), "bd.W(" + byteArgument1 + ')');
        }
    }

    private final void enablePacketFour(byte byteArgument1) {
        try {
          PasswordValidator.booleanArrayState0010[4] = true;
          if (byteArgument1 != -25) {
            this.integerState0059 = 127;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bd.AA(" + byteArgument1 + ')');
        }
    }

    final void startWithDefaultSize(int integerArgument1, int integerArgument2, String stringArgument3) {
        RuntimeException runtimeException = null;
        RuntimeException stackRuntimeExceptionLocal2 = null;
        StringBuilder stackStringBuilderLocal3 = null;
        String stackStringLocal4 = null;
        RuntimeException caughtExceptionLocal5 = null;
        try {
          if (integerArgument1 != -2990) {
            this.stringState0042 = (String) null;
          }
          this.readAppletParameters(integerArgument2, false, 480, 640, stringArgument3);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal6) {
          caughtExceptionLocal5 = caughtParameterLocal6;
          runtimeException = caughtExceptionLocal5;
          stackRuntimeExceptionLocal2 = runtimeException;
          stackStringBuilderLocal3 = new StringBuilder().append("bd.UA(").append(integerArgument1).append(',').append(integerArgument2).append(',');
          if (stringArgument3 == null) {
            stackStringLocal4 = "null";
          } else {
            stackStringLocal4 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal2), ((StringBuilder) (Object) stackStringBuilderLocal3).append(stackStringLocal4).append(')').toString());
        }
    }

    private final void enableDefaultPacketHandlers(int integerArgument1, boolean booleanArgument2) {
        try {
          if (integerArgument1 < 70) {
            this.stringState0042 = (String) null;
          }
          PasswordValidator.booleanArrayState0010[0] = true;
          PasswordValidator.booleanArrayState0010[17] = true;
          PasswordValidator.booleanArrayState0010[16] = true;
          PasswordValidator.booleanArrayState0010[7] = true;
          PasswordValidator.booleanArrayState0010[8] = booleanArgument2;
          PasswordValidator.booleanArrayState0010[18] = true;
          PasswordValidator.booleanArrayState0010[3] = true;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bd.SA(" + integerArgument1 + ',' + booleanArgument2 + ')');
        }
    }

    private final int attemptReconnect(int integerArgument1) {
        int stackIntegerLocal1 = 0;
        int stackIntegerLocal2 = 0;
        int stackIntegerLocal3 = 0;
        int stackIntegerLocal4 = 0;
        int stackIntegerLocal5 = 0;
        int stackIntegerLocal6 = 0;
        RuntimeException caughtExceptionLocal7 = null;
        int integerLocal8 = 0;
        RuntimeException runtimeExceptionLocal9 = null;
        try {
          if (this.booleanState0071) {
            stackIntegerLocal1 = -1;
            return stackIntegerLocal1;
          }
          if (!RichTextLayout.canAttemptAccountReconnect((byte) -38)) {
            stackIntegerLocal2 = -1;
            return stackIntegerLocal2;
          }
          if (ArchiveProvider.booleanState0126) {
            stackIntegerLocal3 = -1;
            return stackIntegerLocal3;
          }
          integerLocal8 = WidgetStateStyle.pollGameLoginRequest(AccountNameState.getDisplayNameForAccountRequest(integerArgument1 - 68), this.booleanState0008, AccountRequestAndQuickChatSupport.getPasswordForAccountRequest(2), (byte) 55, this.integerState0056, true);
          if (-1 == integerLocal8) {
            stackIntegerLocal4 = -1;
            return stackIntegerLocal4;
          }
          if (0 != integerLocal8 &&
            integerLocal8 != 1) {
            if (!GzipDecompressor.booleanState0102) {
              this.showErrorPage(true, "reconnect");
            }
            LoginCredentialKind.advanceToAccountLoginStage(false);
            ArchiveNetworkClient.handleLoginResponse(EditableTextField.stringState0483, integerArgument1 ^ integerArgument1, integerLocal8);
            ArchiveProvider.booleanState0126 = true;
            PlayerBoardUpdateQueue.longState0026 = 15000L + ClientInputAndArtworkState.correctedCurrentTimeMillis(4);
            stackIntegerLocal6 = integerLocal8;
            return stackIntegerLocal6;
          }
          if (StartupScreenshotAndLobbySupport.integerState0269 == 11 &&
            LobbyListPane.integerState0722 == 0) {
            KeyboardInputHandler.finishAccountRequestAndShowProgress(1);
          }
          stackIntegerLocal5 = integerLocal8;
          return stackIntegerLocal5;
        } catch (java.lang.RuntimeException caughtParameterLocal10) {
          caughtExceptionLocal7 = caughtParameterLocal10;
          runtimeExceptionLocal9 = caughtExceptionLocal7;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal9), "bd.PA(" + integerArgument1 + ')');
        }
    }

    final static void setTargetFrameRate(int integerArgument1, int integerArgument2) {
        if (integerArgument2 != -27096) {
          return;
        }
        try {
          MultiplayerRankingResponses.longState0051 = 1000000000L / (long)integerArgument1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bd.CA(" + integerArgument1 + ',' + integerArgument2 + ')');
        }
    }

    final void initializeFramework(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4, int integerArgument5, int integerArgument6, int integerArgument7, boolean booleanArgument8) {
        java.awt.Frame frameLocal1 = new java.awt.Frame("Jagex");
        frameLocal1.pack();
        frameLocal1.dispose();
        this.setBackground(java.awt.Color.black);
        if (integerArgument2 <= 2) {
          return;
        }
        try {
          AgeValidator.integerState0360 = this.integerState0060;
          Sprite.selectLocalizedStartupMessages(AgeValidator.integerState0360, true);
          LobbyConnectionAndDisplaySupport.initializeGameConnectionState(integerArgument3, this.integerState0055, GzipDecompressor.platformServiceState0003, 5000, 5000, this.longState0002, AgeValidator.integerState0360, booleanArgument8, this.integerState0059, this.integerState0058, this.booleanState0007, true, this.integerState0057, this.stringState0042);
          UiComponent.initializeArchiveNetwork(this.integerState0058, this.integerState0055, AgeValidator.integerState0360, integerArgument3, this.integerState0057, this.stringState0042, GzipDecompressor.platformServiceState0003, 0, this.integerState0059);
          GameBoardSet.initializePunctuationKeyMappings(120);
          LobbyOptionAndOverlaySupport.mouseWheelInputState0001 = ResizableModalDialog.createMouseWheelInput(-22);
          ChatMessage.attachCanvasKeyboardMouseAndWheelInput(AchievementsAndQuickChatState.canvasState0001, (byte) -71);
          InterfaceGeometryAndChatSupport.integerState0262 = integerArgument1;
          DefaultTextWidgetRenderer.integerState0014 = integerArgument7;
          PopupLayoutAndChatInputSupport.integerState0856 = integerArgument4;
          TileSpriteRenderer.integerState0112 = integerArgument5;
          ReturnedShape.integerState0697 = integerArgument6;
          this.initializePacketLengths(true);
          AsyncUrlDownload.checkLocalizedTextLoadGuard((byte) 13);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bd.TA(" + integerArgument1 + ',' + integerArgument2 + ',' + integerArgument3 + ',' + integerArgument4 + ',' + integerArgument5 + ',' + integerArgument6 + ',' + integerArgument7 + ',' + booleanArgument8 + ')');
        }
    }

    private final void enablePacketOne(int integerArgument1) {
        try {
          PasswordValidator.booleanArrayState0010[1] = true;
          if (integerArgument1 != -1) {
            this.integerState0060 = 49;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bd.IA(" + integerArgument1 + ')');
        }
    }

    final void configureOptionalPacketHandlers(boolean booleanArgument1, boolean booleanArgument2, boolean booleanArgument3, boolean booleanArgument4, boolean booleanArgument5, boolean booleanArgument6, boolean booleanArgument7) {
        RuntimeException caughtExceptionLocal1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        try {
          this.enableDefaultPacketHandlers(77, true);
          if (booleanArgument1) {
            this.enablePacketOne(-1);
          }
          if (booleanArgument3) {
            this.enablePacketTwo(7);
          }
          if (booleanArgument4) {
            return;
          }
          if (booleanArgument6) {
            this.enablePacketFour((byte) -25);
          }
          if (booleanArgument7) {
            this.enablePacketFive((byte) 87);
          }
          if (booleanArgument5) {
            this.enablePacketSix(-1);
          }
          if (booleanArgument2) {
            this.enablePacketsElevenToThirteen((byte) 13);
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal3) {
          caughtExceptionLocal1 = caughtParameterLocal3;
          runtimeExceptionLocal2 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "bd.JA(" + booleanArgument1 + ',' + booleanArgument2 + ',' + booleanArgument3 + ',' + booleanArgument4 + ',' + booleanArgument5 + ',' + booleanArgument6 + ',' + booleanArgument7 + ')');
        }
    }

    private final void readAppletParameters(int integerArgument1, boolean booleanArgument2, int integerArgument3, int integerArgument4, String stringArgument5) {
        boolean stackBooleanLocal1 = false;
        Object stackObjectLocal2;
        String stackStringLocal3;
        int stackIntegerLocal4;
        int stackIntegerLocal5;
        Object stackObjectLocal6;
        boolean stackBooleanLocal7;
        boolean stackBooleanLocal8 = false;
        RuntimeException stackRuntimeExceptionLocal9 = null;
        StringBuilder stackStringBuilderLocal10 = null;
        String stackStringLocal11 = null;
        Throwable caughtExceptionLocal12 = null;
        String stringLocal13 = null;
        Exception exceptionLocal14 = null;
        RuntimeException runtimeExceptionLocal15 = null;
        String stringLocal16 = null;
        String stringLocal17 = null;
        String stringLocal18 = null;
        String stringLocal19 = null;
        try {
          try {
            if (!this.allowAppletStartup((byte) -29)) {
              return;
            }
            this.stringState0042 = this.getCodeBase().getHost();
            stringLocal13 = this.stringState0042.toLowerCase();
            stackBooleanLocal1 = (stringLocal13.equals("jagex.com")) || (stringLocal13.endsWith(".jagex.com"));
            this.booleanState0008 = stackBooleanLocal1;
            this.integerState0057 = Integer.parseInt(this.getParameter("gameport1"));
            this.integerState0058 = Integer.parseInt(this.getParameter("gameport2"));
            stringLocal16 = this.getParameter("servernum");
            if (stringLocal16 != null) {
              this.integerState0059 = Integer.parseInt(stringLocal16);
            }
            this.integerState0055 = Integer.parseInt(this.getParameter("gamecrc"));
            this.longState0002 = Long.parseLong(this.getParameter("instanceid"));
            this.booleanState0007 = this.getParameter("member").equals("yes");
            stringLocal17 = this.getParameter("lang");
            if (stringLocal17 != null) {
              this.integerState0060 = Integer.parseInt(stringLocal17);
            }
            if (5 <= this.integerState0060) {
              this.integerState0060 = 0;
            }
            stringLocal18 = this.getParameter("affid");
            if (stringLocal18 != null) {
              this.integerState0056 = Integer.parseInt(stringLocal18);
            }
            LobbyLabelsAndMode.booleanState0131 = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            if (booleanArgument2) {
              return;
            }
            stackObjectLocal2 = this;
            stackStringLocal3 = (String) (stringArgument5);
            stackIntegerLocal4 = 32;
            stackIntegerLocal5 = integerArgument1;
            if (booleanArgument2) {
              stackObjectLocal6 = this;
              stackBooleanLocal7 = false;
            } else {
              stackObjectLocal6 = this;
              stackBooleanLocal7 = true;
            }
            this.startApplet(stackStringLocal3, stackIntegerLocal4, stackIntegerLocal5, stackBooleanLocal7, integerArgument3, integerArgument4, this.integerState0055);
          } catch (java.lang.Exception caughtParameterLocal20) {
            caughtExceptionLocal12 = caughtParameterLocal20;
            exceptionLocal14 = (Exception) (Object) caughtExceptionLocal12;
            stringLocal19 = (String) null;
            NetworkArchiveRequestManager.reportClientError((Throwable) ((Object) exceptionLocal14), 16408, (String) null);
            stackBooleanLocal8 = !(booleanArgument2);
            this.showErrorPage(stackBooleanLocal8, "crash");
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal21) {
          caughtExceptionLocal12 = caughtParameterLocal21;
          runtimeExceptionLocal15 = (RuntimeException) (Object) caughtExceptionLocal12;
          stackRuntimeExceptionLocal9 = runtimeExceptionLocal15;
          stackStringBuilderLocal10 = new StringBuilder().append("bd.VA(").append(integerArgument1).append(',').append(booleanArgument2).append(',').append(integerArgument3).append(',').append(integerArgument4).append(',');
          if (stringArgument5 == null) {
            stackStringLocal11 = "null";
          } else {
            stackStringLocal11 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal9), ((StringBuilder) (Object) stackStringBuilderLocal10).append(stackStringLocal11).append(')').toString());
        }
    }

    final static boolean allowsClientStartupToContinue(byte byteArgument1) {
        RuntimeException caughtExceptionLocal1 = null;
        int integerLocal2 = 0;
        RuntimeException runtimeExceptionLocal3 = null;
        try {
          integerLocal2 = -5 % ((byteArgument1 + 47) / 44);
          return true;
        } catch (java.lang.RuntimeException caughtParameterLocal4) {
          caughtExceptionLocal1 = caughtParameterLocal4;
          runtimeExceptionLocal3 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal3), "bd.OA(" + byteArgument1 + ')');
        }
    }

    private final void readBrowserNavigationPacket(int integerArgument1) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        int stackIntegerLocal3 = 0;
        RuntimeException caughtExceptionLocal4 = null;
        RuntimeException runtimeExceptionLocal5 = null;
        int integerLocal6 = 0;
        int integerLocal7 = 0;
        byte[] byteArrayLocal8 = null;
        try {
          integerLocal2 = 105 / ((integerArgument1 - 27) / 38);
          integerLocal1 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -124);
          stackIntegerLocal3 = ((integerLocal1 & 1) == 0) ? 0 : 1;
          integerLocal6 = stackIntegerLocal3;
          integerLocal7 = QuickChatPhraseArchive.integerState0759 - 1;
          byteArrayLocal8 = new byte[integerLocal7];
          LabeledWidgetContainer.cipherPacketBufferState0001.readCipheredBytes(-67, byteArrayLocal8, integerLocal7, 0);
          WidgetThemeAndTooltipRenderer.openExternalUrl((byte) 84, MarkerSliderPainter.decodeCp1252Bytes(byteArrayLocal8, 2), integerLocal6 != 0, DraggableWidgetContainer.getActiveApplet(25144));
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal9) {
          caughtExceptionLocal4 = caughtParameterLocal9;
          runtimeExceptionLocal5 = caughtExceptionLocal4;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal5), "bd.FA(" + integerArgument1 + ')');
        }
    }

    private final void enablePacketTwo(int integerArgument1) {
        if (integerArgument1 != 7) {
          return;
        }
        try {
          PasswordValidator.booleanArrayState0010[2] = true;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bd.DA(" + integerArgument1 + ')');
        }
    }

    final int reconnectAndResendRequests(byte byteArgument1) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        int stackIntegerLocal3 = 0;
        RuntimeException caughtExceptionLocal4 = null;
        try {
          integerLocal1 = this.attemptReconnect(-1);
          if (byteArgument1 <= 122) {
            this.integerState0058 = -122;
          }
          if (0 == integerLocal1 ||
            integerLocal1 == 1) {
            if (PasswordValidator.booleanArrayState0010[1]) {
              ProgressDialog.resendPendingLookupRequests(-20494, 2);
            }
            if (PasswordValidator.booleanArrayState0010[2]) {
              SecondaryNodeDequeIterator.resendPendingHighscoreRequests(-111, 3);
            }
            if (PasswordValidator.booleanArrayState0010[3]) {
              ArchiveProvider.resendAchievementAndUnlockRequests(false, 4);
            }
            if (PasswordValidator.booleanArrayState0010[4]) {
              QuickChatAndWidgetSupport.resendPendingLevelProgressRequests(3, 5);
            }
            if (PasswordValidator.booleanArrayState0010[5]) {
              HashNode.resendPendingAchievementRequests(6, -120);
            }
            if (PasswordValidator.booleanArrayState0010[6]) {
              CheckboxWidget.resendPendingRankingRequests(640, 7);
            }
            if (PasswordValidator.booleanArrayState0010[8]) {
              EmailDomainLabelValidator.resetReflectionCheckQueue((byte) -112);
            }
          }
          stackIntegerLocal3 = integerLocal1;
          return stackIntegerLocal3;
        } catch (java.lang.RuntimeException caughtParameterLocal5) {
          caughtExceptionLocal4 = caughtParameterLocal5;
          runtimeExceptionLocal2 = caughtExceptionLocal4;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "bd.BA(" + byteArgument1 + ')');
        }
    }

    private final void initializePacketLengths(boolean booleanArgument1) {
        ByteStorage.integerArrayState0158[18] = 1;
        ByteStorage.integerArrayState0158[4] = -1;
        ByteStorage.integerArrayState0158[13] = -1;
        ByteStorage.integerArrayState0158[8] = -2;
        ByteStorage.integerArrayState0158[2] = -2;
        ByteStorage.integerArrayState0158[1] = 16;
        if (!booleanArgument1) {
          return;
        }
        try {
          ByteStorage.integerArrayState0158[11] = -1;
          ByteStorage.integerArrayState0158[7] = -1;
          ByteStorage.integerArrayState0158[3] = -1;
          ByteStorage.integerArrayState0158[6] = -2;
          ByteStorage.integerArrayState0158[9] = -1;
          ByteStorage.integerArrayState0158[5] = -1;
          ByteStorage.integerArrayState0158[17] = -1;
          ByteStorage.integerArrayState0158[12] = -1;
          ByteStorage.integerArrayState0158[10] = -1;
          ByteStorage.integerArrayState0158[16] = -1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bd.LA(" + booleanArgument1 + ')');
        }
    }

    protected FunOrbClient() {
    }

    static {
    }
}
