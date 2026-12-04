/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyMatchSetupSupport {
    static boolean booleanState0118;
    static String stringState0355;
    static SceneWidget sceneWidgetState0087;
    static int[] integerArrayState0165;
    static String[] stringArrayState0024;

    final static void updateLobbyMatchSetup(int integerArgument1, boolean booleanArgument2, boolean booleanArgument3, boolean booleanArgument4, int integerArgument5) {
        SceneWidget stackSceneWidgetLocal1 = null;
        boolean stackBooleanLocal2 = false;
        int stackIntegerLocal3 = 0;
        int stackIntegerLocal4 = 0;
        int stackIntegerLocal5 = 0;
        int stackIntegerLocal6 = 0;
        int stackIntegerLocal7 = 0;
        int stackIntegerLocal8 = 0;
        int stackIntegerLocal9 = 0;
        boolean stackBooleanLocal10 = false;
        int stackIntegerLocal11 = 0;
        boolean stackBooleanLocal12 = false;
        int stackIntegerLocal13 = 0;
        SceneWidget stackSceneWidgetLocal14 = null;
        boolean stackBooleanLocal15 = false;
        boolean stackBooleanLocal16 = false;
        SceneWidget stackSceneWidgetLocal17 = null;
        boolean stackBooleanLocal18 = false;
        boolean stackBooleanLocal19 = false;
        SceneWidget stackSceneWidgetLocal20 = null;
        boolean stackBooleanLocal21 = false;
        boolean stackBooleanLocal22 = false;
        RuntimeException caughtExceptionLocal23 = null;
        boolean stackOut_80_0;
        boolean stackOut_134_0;
        RuntimeException runtimeExceptionLocal26 = null;
        SceneWidget sceneWidgetLocal27 = null;
        SceneWidget sceneWidgetLocal28 = null;
        SceneWidget sceneWidgetLocal29 = null;
        int integerLocal30 = 0;
        String stringLocal31 = null;
        String stringLocal32 = null;
        int integerLocal33 = 0;
        int integerLocal34 = 0;
        Object objectLocal35 = null;
        int integerLocal36 = 0;
        int[] integerArrayLocal37 = null;
        int integerLocal38 = 0;
        String stringLocal39 = null;
        int integerLocal40 = 0;
        String stringLocal41 = null;
        int integerLocal42 = 0;
        int integerLocal43 = 0;
        int integerLocal44 = 0;
        NodeDeque nodeDequeLocal45 = null;
        Object objectLocal46 = null;
        int integerLocal47 = 0;
        LobbyPlayerRow sceneWidgetPart012Local48 = null;
        int integerLocal49 = 0;
        int[] integerArrayLocal50 = null;
        SceneWidget sceneWidgetLocal51 = null;
        int[] integerArrayLocal52 = null;
        String stringLocal53 = null;
        int[] integerArrayLocal54 = null;
        SceneWidget sceneWidgetLocal55 = null;
        int stackIntegerLocal56;
        int stackIntegerLocal57;
        int stackIntegerLocal58;
        int integerLocal59;
        int integerLocal60;
        objectLocal46 = null;
        integerLocal49 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (integerArgument1 != 0) {
            LobbyMatchSetupSupport.clearStaticReferences(-82);
          }
          BirthDateValidator.layoutSlidingLobbyRoomPanels(MatchOptionsAndSpecialTileArt.integerState0778, integerArgument1 + 101);
          if (AccountValidationResult.sceneWidgetPart013State0001 != null) {
            ComponentDecorator.sceneWidgetState0078.booleanState0212 = true;
            sceneWidgetLocal51 = MenuEffectsAndRankingRequests.sceneWidgetState0030;
            sceneWidgetLocal55 = sceneWidgetLocal51;
            MenuEffectsAndRankingRequests.sceneWidgetState0030.integerState0915 = 0;
            sceneWidgetLocal55.integerState0896 = 0;
            sceneWidgetLocal27 = MusicTrackPlayback.sceneWidgetState0091;
            MusicTrackPlayback.sceneWidgetState0091.integerState0915 = 0;
            sceneWidgetLocal27.integerState0896 = 0;
            sceneWidgetLocal28 = MatchOptionsAndSpecialTileArt.sceneWidgetState0117;
            MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0915 = 0;
            sceneWidgetLocal28.integerState0896 = 0;
            if (QuickChatMenu.isLocalPlayerGameHost(true)) {
              UiTextAndColourSupport.sceneWidgetState0033.stringState0598 = StartupFrameRenderer.stringState0278.toUpperCase();
              integerLocal30 = (2 + AsyncUrlDownload.sceneWidgetState0093.integerState0896) / 2;
              MenuEffectsAndRankingRequests.sceneWidgetState0030.setBoundsAndResetScroll(-2 + integerLocal30, 0, AsyncUrlDownload.sceneWidgetState0093.integerState0915 - 40, 40, 0);
              if (AccountValidationResult.sceneWidgetPart013State0001.integerState0840 > AccountValidationResult.sceneWidgetPart013State0001.integerState0843) {
                MenuEffectsAndRankingRequests.sceneWidgetState0030.stringState0598 = RichTextLayout.stringState0133.toUpperCase();
                MenuEffectsAndRankingRequests.sceneWidgetState0030.booleanState0212 = true;
                if (integerLocal49 != 0) {
                  MenuEffectsAndRankingRequests.sceneWidgetState0030.stringState0598 = StartupArchiveLoadQueue.stringState0066.toUpperCase();
                  MenuEffectsAndRankingRequests.sceneWidgetState0030.booleanState0212 = false;
                }
              } else {
                MenuEffectsAndRankingRequests.sceneWidgetState0030.stringState0598 = StartupArchiveLoadQueue.stringState0066.toUpperCase();
                MenuEffectsAndRankingRequests.sceneWidgetState0030.booleanState0212 = false;
              }
              MenuEffectsAndRankingRequests.sceneWidgetState0030.rgbSpriteArrayState0033 = ContactListState.sceneWidgetState0015.rgbSpriteArrayState0033;
              if (LobbyMenuAndAudioState.integerState0113 > 0) {
                if (LobbyMenuAndAudioState.integerState0113 != 1) {
                  stringLocal32 = NodeHashTableIterator.substituteIndexedPlaceholders(122, UiTextAndColourSupport.stringState0183, new String[]{Integer.toString(LobbyMenuAndAudioState.integerState0113)});
                  if (integerLocal49 != 0) {
                    stringLocal32 = GameMenuOption.stringState0141;
                  }
                } else {
                  stringLocal32 = GameMenuOption.stringState0141;
                }
                MenuEffectsAndRankingRequests.sceneWidgetState0030.stringState0598 = MenuEffectsAndRankingRequests.sceneWidgetState0030.stringState0598 + "<br>" + stringLocal32;
                if ((ArrayWidgetContainer.integerState0552 & 16) == 0 &&
                  !NanoFrameTimer.booleanState0028) {
                  MenuEffectsAndRankingRequests.sceneWidgetState0030.rgbSpriteArrayState0033 = ContactListState.sceneWidgetState0015.rgbSpriteArrayState0035;
                }
              }
              MusicTrackPlayback.sceneWidgetState0091.setBoundsAndResetScroll(-integerLocal30 + AsyncUrlDownload.sceneWidgetState0093.integerState0896, 0, -40 + AsyncUrlDownload.sceneWidgetState0093.integerState0915, 40, integerLocal30);
              MusicTrackPlayback.sceneWidgetState0091.stringState0598 = LobbyGameAndFriendState.stringState0342.toUpperCase();
              stackSceneWidgetLocal1 = MusicTrackPlayback.sceneWidgetState0091;
              stackBooleanLocal2 = (booleanArgument2) && (SceneWidgetNode.longState0023 == 0L);
              stackSceneWidgetLocal1.booleanState0212 = stackBooleanLocal2;
              sceneWidgetLocal29 = MusicTrackPlayback.sceneWidgetState0091;
              integerLocal33 = 2;
              if (null != StatefulWidgetPainter.integerArrayArrayState0004) {
                if (null == SceneWidgetNode.byteArrayState0012) {
                  NodeDequeCursor.booleanArrayState0009 = new boolean[LobbyConnectionAndDisplaySupport.integerState0336];
                  SceneWidgetNode.byteArrayState0012 = new byte[LobbyConnectionAndDisplaySupport.integerState0336];
                }
                integerLocal34 = 0;
                do {
                  if (!(LobbyConnectionAndDisplaySupport.integerState0336 > integerLocal34)) {
                    integerLocal33 = 0;
                    break;
                  }
                  NodeDequeCursor.booleanArrayState0009[integerLocal34] = false;
                  integerLocal34++;
                } while (integerLocal49 == 0);
                scanLoop1: while (true) {
                  if (2 > integerLocal33) {
                    integerLocal34 = 0;
                    stackIntegerLocal9 = 0;
                    if (integerLocal49 != 0) {
                      break scanLoop1;
                    }
                    integerLocal36 = stackIntegerLocal9;
                    while (true) {
                      stackIntegerLocal3 = integerLocal36;
                      stackIntegerLocal4 = StatefulWidgetPainter.integerArrayArrayState0004.length;
                      if (stackIntegerLocal3 < stackIntegerLocal4) {
                        integerArrayLocal54 = StatefulWidgetPainter.integerArrayArrayState0004[integerLocal36];
                        integerArrayLocal52 = integerArrayLocal54;
                        integerArrayLocal50 = integerArrayLocal52;
                        integerArrayLocal37 = integerArrayLocal50;
                        stackIntegerLocal8 = 0;
                        integerLocal40 = stackIntegerLocal8;
                        scanLoop2: while (true) {
                          if (integerArrayLocal54.length > integerLocal40) {
                            integerLocal42 = integerArrayLocal54[integerLocal40];
                            integerLocal43 = integerArrayLocal50[1 + integerLocal40];
                            stackIntegerLocal6 = integerLocal42;
                            stackIntegerLocal7 = -1;
                            if (stackIntegerLocal6 == stackIntegerLocal7) {
                              if (integerLocal33 == 0) {
                                stackIntegerLocal5 = AccountValidationResult.sceneWidgetPart013State0001.integerState0840;
                              } else {
                                stackIntegerLocal5 = AccountValidationResult.sceneWidgetPart013State0001.integerState0843;
                              }
                              integerLocal44 = stackIntegerLocal5;
                              if (integerLocal43 != integerLocal44 &&
                                integerLocal49 == 0) {
                                break scanLoop2;
                              }
                            } else {
                              if (integerLocal43 != (255 & AccountValidationResult.sceneWidgetPart013State0001.byteArrayState0032[integerLocal42]) &&
                                integerLocal49 == 0) {
                                break scanLoop2;
                              }
                            }
                            integerLocal40 += 2;
                            continue;
                          }
                          integerLocal34 = 1;
                          integerLocal40 = -1;
                          integerLocal42 = 0;
                          while (true) {
                            stackIntegerLocal56 = ~integerLocal42;
                            stackIntegerLocal57 = ~integerArrayLocal54.length;
                            if (stackIntegerLocal56 <= stackIntegerLocal57) {
                              break;
                            }
                            integerLocal43 = integerArrayLocal54[integerLocal42];
                            stackIntegerLocal3 = ~integerLocal40;
                            stackIntegerLocal4 = ~integerLocal43;
                            if (stackIntegerLocal3 > stackIntegerLocal4) {
                              integerLocal40 = integerLocal43;
                            }
                            integerLocal42 += 2;
                          }
                          NodeDequeCursor.booleanArrayState0009[integerLocal40] = true;
                          break;
                        }
                        integerLocal36++;
                        continue;
                      }
                      break;
                    }
                    stackIntegerLocal58 = integerLocal34;
                    if (stackIntegerLocal58 == 0 ||
                      integerLocal49 != 0) {
                      integerLocal33++;
                      continue;
                    }
                  }
                  stackIntegerLocal9 = PasswordValidator.integerState0776;
                  break;
                }
                if (stackIntegerLocal9 >= 2 &&
                  InterfaceSpriteThemeBuilder.booleanArrayState0002[12]) {
                  integerLocal33 = 2;
                }
              }
              boolean frameRemainderLocal61 = true;
              if (integerLocal33 < 2) {
                MusicTrackPlayback.sceneWidgetState0091.booleanState0212 = false;
                frameRemainderLocal61 = !(!MusicTrackPlayback.sceneWidgetState0091.booleanState0211);
                if (frameRemainderLocal61) {
                  objectLocal35 = null;
                  integerLocal36 = 0;
                  integerLocal38 = 0;
                  while (true) {
                    if (LobbyConnectionAndDisplaySupport.integerState0336 > integerLocal38) {
                      stackOut_80_0 = NodeDequeCursor.booleanArrayState0009[integerLocal38];
                      stackIntegerLocal11 = stackOut_80_0 ? 1 : 0;
                      stackBooleanLocal10 = stackOut_80_0;
                      if (integerLocal49 == 0) {
                        if (stackBooleanLocal10) {
                          stringLocal53 = "<col=A00000>" + AccountFieldStatusIndicator.stringArrayState0026[integerLocal38] + "</col>";
                          if (objectLocal35 == null) {
                            objectLocal35 = stringLocal53;
                          } else {
                            integerLocal36 = 1;
                            objectLocal35 = (String) (objectLocal35) + ", " + stringLocal53;
                          }
                        }
                        integerLocal38++;
                        continue;
                      }
                    } else {
                      stackIntegerLocal11 = integerLocal33;
                    }
                    break;
                  }
                  if (stackIntegerLocal11 != 0) {
                    stringLocal39 = ClientThemeSetup.stringState0047;
                    boolean sharedTailLocal62 = (integerLocal36 == 0);
                    if (!sharedTailLocal62) {
                      stringLocal41 = StartupFrameRenderer.stringState0280 + (String) (objectLocal35);
                      sharedTailLocal62 = (integerLocal49 != 0);
                    }
                    if (sharedTailLocal62) {
                      stringLocal41 = NodeHashTableIterator.substituteIndexedPlaceholders(119, DirectByteStorage.stringState0187, new String[]{(String) (objectLocal35)});
                    }
                  } else {
                    stringLocal39 = MenuBackgroundState.stringState0235;
                    if (integerLocal36 == 0) {
                      stringLocal41 = NodeHashTableIterator.substituteIndexedPlaceholders(82, ChatAndSpriteSupport.stringState0090, new String[]{(String) (objectLocal35)});
                      if (integerLocal49 != 0) {
                        stringLocal41 = BirthDateChatEnableForm.stringState0348 + (String) (objectLocal35);
                      }
                    } else {
                      stringLocal41 = BirthDateChatEnableForm.stringState0348 + (String) (objectLocal35);
                    }
                  }
                  PlayerMenuAndTooltipSupport.stringState0515 = "<col=A00000>" + stringLocal39 + "<br>" + stringLocal41;
                }
              }
              if ((frameRemainderLocal61) && (!(integerLocal33 < 2) || integerLocal49 != 0) && (null != StartupArchiveLoadQueue.booleanArrayArrayState0001 ||
                AbuseReportPanel.integerArrayArrayState0017 != null ||
                ClientInputAndArtworkState.integerArrayArrayState0012 != null ||
                AccountFlowStage.integerArrayArrayState0003 != null)) {
                integerLocal34 = 0;
                integerLocal36 = 0;
                integerLocal59 = 0;
                integerLocal40 = 0;
                integerLocal42 = 0;
                integerLocal43 = 0;
                boolean naturalLoopExitLocal63 = false;
                while (!(naturalLoopExitLocal63 = (!(integerLocal43 < LobbyConnectionAndDisplaySupport.integerState0336)))) {
                  integerLocal44 = AccountValidationResult.sceneWidgetPart013State0001.byteArrayState0032[integerLocal43] & 255;
                  if (integerLocal49 == 0) {
                    if (StartupArchiveLoadQueue.booleanArrayArrayState0001 != null &&
                      StartupArchiveLoadQueue.booleanArrayArrayState0001[integerLocal43] != null &&
                      StartupArchiveLoadQueue.booleanArrayArrayState0001[integerLocal43][integerLocal44]) {
                      integerLocal34 = 1;
                    }
                    if (null != AbuseReportPanel.integerArrayArrayState0017 &&
                      null != AbuseReportPanel.integerArrayArrayState0017[integerLocal43]) {
                      integerLocal47 = AbuseReportPanel.integerArrayArrayState0017[integerLocal43][integerLocal44];
                      if (integerLocal47 > integerLocal59) {
                        integerLocal59 = integerLocal47;
                      }
                      if (integerLocal47 != 0 &&
                        !LobbyOptionAndOverlaySupport.booleanState0191) {
                        integerLocal34 = 1;
                      }
                    }
                    if (ClientInputAndArtworkState.integerArrayArrayState0012 != null &&
                      ClientInputAndArtworkState.integerArrayArrayState0012[integerLocal43] != null) {
                      integerLocal60 = ClientInputAndArtworkState.integerArrayArrayState0012[integerLocal43][integerLocal44];
                      if (integerLocal60 != 0 &&
                        !LobbyOptionAndOverlaySupport.booleanState0191) {
                        integerLocal34 = 1;
                      }
                      if (integerLocal60 > integerLocal40) {
                        integerLocal40 = integerLocal60;
                      }
                    }
                    if (null != AccountFlowStage.integerArrayArrayState0003 &&
                      AccountFlowStage.integerArrayArrayState0003[integerLocal43] != null) {
                      integerLocal42 = integerLocal42 | AccountFlowStage.integerArrayArrayState0003[integerLocal43][integerLocal44];
                    }
                    integerLocal43++;
                    continue;
                  }
                  break;
                }
                if (naturalLoopExitLocal63) {
                  integerLocal43 = 0;
                }
                nodeDequeLocal45 = ValidationStatus.sceneWidgetPart008State0006.sceneWidgetState0090.nodeDequeState0034;
                sceneWidgetPart012Local48 = (LobbyPlayerRow) (nodeDequeLocal45.beginBackward((byte) 83));
                scanLoop3: while (true) {
                  boolean frameRemainderLocal64 = true;
                  if (sceneWidgetPart012Local48 != null) {
                    stackOut_134_0 = sceneWidgetPart012Local48.isPlayerRowUnlinked((byte) 68);
                    stackIntegerLocal13 = stackOut_134_0 ? 1 : 0;
                    stackBooleanLocal12 = stackOut_134_0;
                    if (integerLocal49 != 0) {
                      break scanLoop3;
                    }
                    if (!stackBooleanLocal12 ||
                      integerLocal49 != 0) {
                      if (integerLocal34 != 0 &&
                        !sceneWidgetPart012Local48.booleanState0186) {
                        integerLocal43 = 1;
                        frameRemainderLocal64 = false;
                      }
                      else {
                        if (sceneWidgetPart012Local48.integerState0781 < integerLocal59) {
                          integerLocal43 = 1;
                          frameRemainderLocal64 = false;
                        }
                        else {
                          if (sceneWidgetPart012Local48.integerState0784 < integerLocal40) {
                            integerLocal43 = 1;
                            frameRemainderLocal64 = false;
                          }
                          else {
                            if ((integerLocal42 & ~sceneWidgetPart012Local48.integerState0782) > 0) {
                              integerLocal43 = 1;
                              frameRemainderLocal64 = false;
                            }
                            else {
                              if (integerLocal36 != 0) {
                                integerLocal43 = 1;
                                frameRemainderLocal64 = false;
                              }
                            }
                          }
                        }
                      }
                    }
                    if (frameRemainderLocal64) {
                      sceneWidgetPart012Local48 = (LobbyPlayerRow) (nodeDequeLocal45.nextBackward(true));
                      continue;
                    }
                  }
                  stackIntegerLocal13 = PasswordValidator.integerState0776;
                  break;
                }
                if (stackIntegerLocal13 >= 2 &&
                  InterfaceSpriteThemeBuilder.booleanArrayState0002[12]) {
                  integerLocal43 = 0;
                }
                if (integerLocal43 != 0) {
                  MusicTrackPlayback.sceneWidgetState0091.booleanState0212 = false;
                  if (MusicTrackPlayback.sceneWidgetState0091.booleanState0211) {
                    if (0 != PcmResampler.mixedSupport006State0002.sceneWidgetPart011State0001.integerState0773) {
                      PlayerMenuAndTooltipSupport.stringState0515 = NodeHashTableIterator.substituteIndexedPlaceholders(94, EmailFormatValidator.stringState0257, new String[]{ChatVisibilityAndOptionSupport.stringState0152});
                      if (integerLocal49 != 0) {
                        PlayerMenuAndTooltipSupport.stringState0515 = MusicTrack.stringState0561;
                      }
                    } else {
                      PlayerMenuAndTooltipSupport.stringState0515 = MusicTrack.stringState0561;
                    }
                  }
                }
              }
              if (integerLocal49 != 0) {
                stringLocal31 = AccountValidationResult.sceneWidgetPart013State0001.stringState0585;
                UiTextAndColourSupport.sceneWidgetState0033.stringState0598 = NodeHashTableIterator.substituteIndexedPlaceholders(101, BoundedRandomAccessFile.stringState0232, new String[]{stringLocal31}).toUpperCase();
                MatchOptionsAndSpecialTileArt.sceneWidgetState0117.setBoundsAndResetScroll(AsyncUrlDownload.sceneWidgetState0093.integerState0896, integerArgument1 ^ 0, AsyncUrlDownload.sceneWidgetState0093.integerState0915 - 40, 40, 0);
                MatchOptionsAndSpecialTileArt.sceneWidgetState0117.stringState0598 = NodeHashTableIterator.substituteIndexedPlaceholders(116, LocalPlayerAndMenuState.stringState0210, new String[]{stringLocal31});
                sceneWidgetLocal29 = MatchOptionsAndSpecialTileArt.sceneWidgetState0117;
              }
            } else {
              stringLocal31 = AccountValidationResult.sceneWidgetPart013State0001.stringState0585;
              UiTextAndColourSupport.sceneWidgetState0033.stringState0598 = NodeHashTableIterator.substituteIndexedPlaceholders(101, BoundedRandomAccessFile.stringState0232, new String[]{stringLocal31}).toUpperCase();
              MatchOptionsAndSpecialTileArt.sceneWidgetState0117.setBoundsAndResetScroll(AsyncUrlDownload.sceneWidgetState0093.integerState0896, integerArgument1 ^ 0, AsyncUrlDownload.sceneWidgetState0093.integerState0915 - 40, 40, 0);
              MatchOptionsAndSpecialTileArt.sceneWidgetState0117.stringState0598 = NodeHashTableIterator.substituteIndexedPlaceholders(116, LocalPlayerAndMenuState.stringState0210, new String[]{stringLocal31});
              sceneWidgetLocal29 = MatchOptionsAndSpecialTileArt.sceneWidgetState0117;
            }
            if (SceneWidgetNode.longState0023 != 0L) {
              integerLocal30 = (int)(SceneWidgetNode.longState0023 - ClientInputAndArtworkState.correctedCurrentTimeMillis(4));
              integerLocal30 = (999 + integerLocal30) / 1000;
              if (integerLocal30 < 1) {
                integerLocal30 = 1;
              }
              sceneWidgetLocal29.stringState0598 = NodeHashTableIterator.substituteIndexedPlaceholders(119, TextLayout.stringState0082, new String[]{Integer.toString(integerLocal30)});
            }
            LoginPanel.sceneWidgetState0048.stringState0598 = NodeHashTableIterator.substituteIndexedPlaceholders(101, LevelProgressStateRequest.stringState0491, new String[]{Integer.toString(AccountValidationResult.sceneWidgetPart013State0001.integerState0843), Integer.toString(AccountValidationResult.sceneWidgetPart013State0001.integerState0840)});
          }
          stackSceneWidgetLocal14 = IsaacRandom.sceneWidgetState0023;
          stackBooleanLocal15 = false;
          stackBooleanLocal16 = (booleanArgument3) && (!booleanArgument4) && (!NanoFrameTimer.booleanState0028);
          ((SceneWidget) (Object) stackSceneWidgetLocal14).updateWidgetTreeInput(stackBooleanLocal15, stackBooleanLocal16);
          stackSceneWidgetLocal17 = AsyncUrlDownload.sceneWidgetState0093;
          stackBooleanLocal18 = false;
          stackBooleanLocal19 = (booleanArgument3) && (!booleanArgument4) && (!NanoFrameTimer.booleanState0028);
          ((SceneWidget) (Object) stackSceneWidgetLocal17).updateWidgetTreeInput(stackBooleanLocal18, stackBooleanLocal19);
          stackSceneWidgetLocal20 = (SceneWidget) (sceneWidgetState0087);
          stackBooleanLocal21 = false;
          stackBooleanLocal22 = (booleanArgument3) && (!booleanArgument4) && (NanoFrameTimer.booleanState0028);
          ((SceneWidget) (Object) stackSceneWidgetLocal20).updateWidgetTreeInput(stackBooleanLocal21, stackBooleanLocal22);
          PcmResampler.mixedSupport006State0002.sceneWidgetPart011State0001.updateTabSelection(false);
          if (AccountValidationResult.sceneWidgetPart013State0001 != null) {
            if (ComponentDecorator.sceneWidgetState0078.integerState0891 != 0) {
              RegistrationAgreementPane.sendLobbyGameCommand(integerArgument1 ^ 9, integerArgument5, AccountValidationResult.sceneWidgetPart013State0001.getRoomId(-76));
            }
            if (MusicTrackPlayback.sceneWidgetState0091.integerState0891 != 0) {
              ChatHistorySupport.booleanState0064 = true;
            }
            if (MenuEffectsAndRankingRequests.sceneWidgetState0030.integerState0891 != 0) {
              NanoFrameTimer.booleanState0028 = true;
            }
            if (GameSession.sceneWidgetState0099.integerState0891 != 0) {
              NanoFrameTimer.booleanState0028 = false;
            }
            LobbyGameAndFriendState.updateRoomOptionControls(AccountValidationResult.sceneWidgetPart013State0001, false, integerArgument5, (byte) -126);
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal65) {
          caughtExceptionLocal23 = caughtParameterLocal65;
          runtimeExceptionLocal26 = caughtExceptionLocal23;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal26), "mn.C(" + integerArgument1 + ',' + booleanArgument2 + ',' + booleanArgument3 + ',' + booleanArgument4 + ',' + integerArgument5 + ')');
        }
    }

    final static void sendLobbyPlayerSecondaryAction(boolean booleanArgument1, long longArgument2, int integerArgument3) {
        CipherPacketBuffer cipherPacketBufferLocal1 = SocketFactory.cipherPacketBufferState0002;
        cipherPacketBufferLocal1.writeCipheredByte(integerArgument3, -4);
        cipherPacketBufferLocal1.position = cipherPacketBufferLocal1.position + 1;
        int integerLocal2 = cipherPacketBufferLocal1.position;
        cipherPacketBufferLocal1.writeByte(true, 7);
        cipherPacketBufferLocal1.writeLong(longArgument2, (byte) 0);
        cipherPacketBufferLocal1.writeLengthByte(-integerLocal2 + cipherPacketBufferLocal1.position, booleanArgument1);
    }

    public static void clearStaticReferences(int integerArgument1) {
        sceneWidgetState0087 = null;
        if (integerArgument1 >= -113) {
          return;
        }
        integerArrayState0165 = null;
        stringArrayState0024 = null;
        stringState0355 = null;
    }

    static {
        stringState0355 = "Return to game";
        stringArrayState0024 = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
        integerArrayState0165 = new int[]{40, 30, 24, 19, 15, 12, 9, 6, 4, 2, 0};
    }
}
