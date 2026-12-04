/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameAppletShell {
    String field_u;
    private boolean field_t;
    private boolean field_r;
    static ProfileDataRequest field_p;
    private int field_x;
    private boolean field_q;
    private long field_n;
    static int field_l;
    static FullscreenNoticeType field_w;
    static String field_m;
    private int field_s;
    private int field_z;
    static String[] field_y;
    private int field_A;
    private int field_v;
    private int field_o;

    private final void enableDefaultPacketHandlers(boolean param0, int param1) {
        GameChatMessage.field_i[3] = true;
        GameChatMessage.field_i[18] = true;
        if (param1 != 28427) {
          return;
        }
        GameChatMessage.field_i[17] = true;
        GameChatMessage.field_i[16] = true;
        GameChatMessage.field_i[0] = true;
        GameChatMessage.field_i[8] = param0;
        GameChatMessage.field_i[7] = true;
    }

    private final void enablePacketOne(int param0) {
        GameChatMessage.field_i[1] = true;
        if (param0 != 26528) {
          this.readSessionCookieUpdate(-94);
        }
    }

    final void dispatchCommonPacket(int param0) {
        int stackIn_26_0 = 0;
        boolean stackIn_27_1 = false;
        int var2;
        GameChatMessage var3;
        int var4;
        var4 = CrazyCrystals.field_B;
        if (param0 >= -116) {
          this.configureOptionalPacketHandlers(false, true, false, false, -110);
        }
        var2 = FullscreenNoticeType.field_b;
        if (var2 < 64 &&
          GameChatMessage.field_i[var2]) {
          if (var2 == 0) {
            return;
          }
          if (var2 != 1) {
            if (var2 != 2) {
              if (3 != var2) {
                if (4 != var2) {
                  if (var2 == 5) {
                    ArchiveSourceManager.readServiceReply(-128);
                  } else {
                    if (var2 != 6) {
                      if (var2 == 7) {
                        this.readSessionCookieUpdate(-8);
                      } else {
                        if (var2 == 8) {
                          WhirlpoolHasher.decodeAndQueueReflectionCheck(ConfirmedEmailAvailabilityValidator.field_n, AccountDialogActions.field_b, -126, ResultScene.field_a);
                        } else {
                          if (var2 == 16) {
                            NetworkArchiveRequest.readServerDisplayName(-1266);
                          } else {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (13 == var2) {
                                SocketArchiveNetworkClient.readContactListUpdate(false);
                                return;
                              }
                              if (var2 == 17) {
                                this.openUrlFromInboundPacket(7808);
                                return;
                              }
                              if (var2 == 18) {
                                FriendlyFirePenalty.readAccountResponseAndClearFlag(480);
                                return;
                              }
                              ClientErrorReporter.reportClientError((Throwable) null, "MGS1: " + IntrusiveNodeHashTable.formatIncomingPacketDiagnostics(-1815), 21862);
                              GameLoginHandshake.closeGameSocket(4);
                              return;
                            }
                            stackIn_26_0 = 16;
                            stackIn_27_1 = (var2 == 12);
                            var3 = LevelLostEntrancePhase.decodeGameChatMessage(stackIn_26_0, stackIn_27_1);
                            LaserHubTile.queuePuzzleLaunch(-1, var3);
                          }
                        }
                      }
                    } else {
                      RasterStateSnapshot.readRankingResponse(-1);
                    }
                  }
                } else {
                  SpiderWebTile.handleCampaignProgressReply((byte) 52);
                }
              } else {
                FirstTryBonus.readAchievementAndProgressResponse(15295);
              }
            } else {
              LaserBeamTile.readHighScoreResponse((byte) 109);
            }
          } else {
            WeightedCacheEntry.readCampaignKeyResponse(-16);
          }
          return;
        }
        ClientErrorReporter.reportClientError((Throwable) null, "MGS2: " + IntrusiveNodeHashTable.formatIncomingPacketDiagnostics(-1815), 21862);
        GameLoginHandshake.closeGameSocket(4);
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
          String var10 = null;
          Boolean var11 = null;
          PacketBuffer var12 = null;
          int var5_intLifetime1;
          int var5_intLifetime2;
          var8 = CrazyCrystals.field_B;
          var4 = MenuOverlay.pollLobbySelection(param2, (byte) 63, CheckboxWidget.field_H, SecondCrystalRevealStep.field_g);
          if (param1 != -94) {
            this.field_x = 76;
          }
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = UiWidget.pollAccountLookupRequest(BouncyBall.getCurrentAccountNameValue(26500), param1 + 194, AccountFormValue.getSecondaryAccountFormValue(param1 + 459));
            if (-1 != var5_int) {
              PuzzleTile.setAccountResponseMessage((byte) 125, ScoreTallyRevealPhase.field_o, MainMenu.field_j, var5_int);
              ScoreTallyRevealPhase.field_o = null;
              MainMenu.field_j = null;
            }
            var11 = AccountFlowAndDeathAnimationSupport.takeAccountLookupResult(-23387);
            if (var11 != null) {
              LaserTraceCursor.publishAccountValidationResult((byte) -34, var11.booleanValue());
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = AccountFlowAndDeathAnimationSupport.pollAccountCreation(TextLineMetrics.getAccountCreationOption((byte) 78), (byte) 126, this.field_x, BallRevealStep.getLoginIdentifierForAccountFlow(70), TallyAnimationData.getAccountCreationAge(6), AccountLoginText.getLoginTextForAccountFlow((byte) -29), HighScoreSubmission.getLoginPassword(5));
            if (var5_intLifetime1 != -1) {
              LevelLostScene.setLoginResponseMessage(-13405, ScoreTallyRevealPhase.field_o, var5_intLifetime1, MainMenu.field_j);
              MainMenu.field_j = null;
              ScoreTallyRevealPhase.field_o = null;
            }
          }
          if (3 == var4) {
            if (-1 != LabeledWidgetContainer.field_E &&
              LabeledWidgetContainer.field_E != 0) {
              LabeledWidgetContainer.field_E = -1;
              StickyBall.resetArchiveConnectionRetryCounters((byte) -70);
            }
            if (param0) {
              LevelMenuRow.field_r = false;
            } else {
              var5_intLifetime2 = GameLoginHandshake.pollGameLoginHandshake(HighScoreSubmission.getLoginPassword(param1 ^ -89), false, AccountLoginText.getLoginTextForAccountFlow((byte) -29), this.field_x, false, this.field_t);
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  LoginResultAndFriendLookup.handleGameLoginResult(MainMenu.field_j, var5_intLifetime2, -257);
                  MainMenu.field_j = null;
                } else {
                  IndexedSpriteState.field_h = FriendlyFirePenalty.field_h;
                  MouseInputHandler.handleLoginConnectionResult((byte) 63);
                  BoundedRandomAccessFile.field_c = false;
                  HighScoreSubmission.field_s = 10;
                }
              }
            }
          }
          if (4 == var4) {
            if (!ByteStorageAndMenuSupport.field_d) {
              BoundedRandomAccessFile.field_c = true;
              HighScoreSubmission.field_s = 10;
            } else {
              ProgressDialog.clearAppletSessionAndRefresh((byte) -1, FirstTryBonus.getActiveApplet((byte) -20));
            }
          }
          if (var4 == 5) {
            AnimatedScoreTallyPhase.openQuitPage(FirstTryBonus.getActiveApplet((byte) -20), 19);
          }
          if (var4 == 6 &&
            DialogMessagePane.field_z) {
            HighScoreSubmission.field_s = 10;
          }
          if (var4 == 7) {
            ArchivedSpriteDecoder.openServerListPage(FirstTryBonus.getActiveApplet((byte) -20), 2);
          }
          if (var4 == 8) {
            ProgressDialog.clearAppletSessionAndRefresh((byte) -1, FirstTryBonus.getActiveApplet((byte) -20));
          }
          if (var4 == 9) {
            GuestAccountMenu.openSupportPage(FirstTryBonus.getActiveApplet((byte) -20), (byte) 87);
          }
          if (10 == var4) {
            HighScoreNameEntry.field_f.writeCipheredByte(param1 + 102, 17);
          }
          if (var4 == 11) {
            LastCrystalBonus.reloadAppletPage(param1 ^ -94, FirstTryBonus.getActiveApplet((byte) -20));
          }
          if (12 == var4) {
            AppletNavigation.openAppletRelativePage(31251, Bzip2State.getPendingAppletNavigationPath((byte) -114), FirstTryBonus.getActiveApplet((byte) -20));
          }
          if (var4 == 13) {
            try {
              if (ClientSessionPacketSupport.field_e == null) {
                ClientSessionPacketSupport.field_e = new AsyncUrlDownload(ResultScene.field_a, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (ClientSessionPacketSupport.field_e.pollDownloadCompletion(0)) {
                var12 = ClientSessionPacketSupport.field_e.getDownloadedResponse((byte) -111);
                if (var12 == null) {
                  var9 = (String) null;
                  SpiderSpritesAndMenuText.ignoreCountryListResponse((String) null, 48);
                } else {
                  var7 = BombCountStep.decodeCp1252String((byte) 11, var12.payload, 0, var12.position);
                  SpiderSpritesAndMenuText.ignoreCountryListResponse(var7, 48);
                }
                ClientSessionPacketSupport.field_e = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              ClientErrorReporter.reportClientError((Throwable) ((Object) var5), "S1", param1 + 21956);
              var10 = (String) null;
              SpiderSpritesAndMenuText.ignoreCountryListResponse((String) null, 48);
              ClientSessionPacketSupport.field_e = null;
            }
          }
          if (var4 == 15) {
            HighScoreSubmission.field_s = 10;
          }
          if (var4 == 16) {
            return 1;
          }
          if (17 != var4) {
            return 0;
          }
          return 2;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearNetworkClientSharedReferences(byte param0) {
        if (param0 < 3) {
          NetworkGameClient.alignLengthToEightBytes((byte) -108, 100);
        }
        field_w = null;
        field_y = null;
        field_m = null;
        field_p = null;
    }

    final void initializeFramework(int param0, int param1, byte param2, boolean param3, int param4, int param5, int param6, int param7) {
        java.awt.Frame var11 = new java.awt.Frame("Jagex");
        var11.pack();
        var11.dispose();
        this.setBackground(java.awt.Color.black);
        SecondCrystalRevealStep.field_g = this.field_o;
        AlphaWidgetContainer.selectLocalizedLoadingMessages(SecondCrystalRevealStep.field_g, -127);
        LastCrystalBonus.initializeGameConnectionState((byte) -106, param3, this.field_A, ResultScene.field_a, 5000, param7, 5000, this.field_n, this.field_v, SecondCrystalRevealStep.field_g, this.field_u, this.field_r, this.field_z, this.field_s);
        ScoreTallyStep.initializeArchiveNetworkServices(this.field_A, ResultScene.field_a, param7, this.field_s, 1843275042, this.field_v, this.field_u, this.field_z, SecondCrystalRevealStep.field_g);
        DelayedGamePhase.initializePunctuationKeyMappings(-25281);
        TextLinkRenderer.field_g = UiWidget.createMouseWheelInput(1);
        SpriteAndCanvasSupport.detachCanvasInputListeners(DialogMessagePane.field_D, true);
        OffsetEntityTile.field_q = param1;
        HighScoreNameEntry.field_b = param5;
        ChatHistoryAndTallySupport.field_b = param6;
        TileScoreTallyStep.field_e = param0;
        MenuControl.field_e = param4;
        this.initializePacketLengths(false);
        SpiderAttackPlayerAnimation.clearClientFeatureFlags((byte) 107);
        int var10 = -98 % ((-48 - param2) / 38);
    }

    private final void openUrlFromInboundPacket(int param0) {
        if (param0 != 7808) {
          this.field_n = -14L;
        }
        int var2 = ConfirmedEmailAvailabilityValidator.field_n.readUnsignedByte(255);
        int var3 = 0 != (1 & var2) ? 1 : 0;
        int var4 = -1 + AccountDialogActions.field_b;
        byte[] var5 = new byte[var4];
        ConfirmedEmailAvailabilityValidator.field_n.readCipheredBytes(var4, 0, 29712, var5);
        SurvivalBonus.openExternalUrl(var3 != 0, EncodedNameLoginCredentials.decodeCp1252Text((byte) -70, var5), FirstTryBonus.getActiveApplet((byte) -20), (byte) -17);
    }

    private final void readAppletParameters(int param0, int param1, String param2, int param3, byte param4) {
        boolean stackIn_8_1 = false;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        Throwable decompiledCaughtException = null;
        String var6 = null;
        Exception var6_ref = null;
        RuntimeException var6_ref2 = null;
        String var7 = null;
        String var8 = null;
        String var9 = null;
        int var10 = 0;
        String var11 = null;
        try {
          try {
            if (!this.allowAppletStartup(112)) {
              return;
            }
            this.field_u = this.getCodeBase().getHost();
            var6 = this.field_u.toLowerCase();
            stackIn_8_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_t = stackIn_8_1;
            this.field_A = Integer.parseInt(this.getParameter("gameport1"));
            this.field_s = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_v = Integer.parseInt(var7);
            }
            this.field_z = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_n = Long.parseLong(this.getParameter("instanceid"));
            this.field_r = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_o = Integer.parseInt(var8);
            }
            if (this.field_o >= 5) {
              this.field_o = 0;
            }
            var9 = this.getParameter("affid");
            var10 = 59 % ((param4 + 65) / 52);
            if (var9 != null) {
              this.field_x = Integer.parseInt(var9);
            }
            PacketBuffer.field_j = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet((byte) 118, 32, param3, param2, this.field_z, param1, param0);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var11 = (String) null;
            ClientErrorReporter.reportClientError((Throwable) ((Object) var6_ref), (String) null, 21862);
            this.showErrorPage(0, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_23_0 = var6_ref2;
          stackIn_23_1 = new StringBuilder().append("eb.DA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void initializePacketLengths(boolean param0) {
        AsyncUrlDownload.field_c[16] = -1;
        AsyncUrlDownload.field_c[18] = 1;
        AsyncUrlDownload.field_c[5] = -1;
        AsyncUrlDownload.field_c[8] = -2;
        AsyncUrlDownload.field_c[11] = -1;
        AsyncUrlDownload.field_c[3] = -1;
        AsyncUrlDownload.field_c[13] = -1;
        AsyncUrlDownload.field_c[10] = -1;
        if (param0) {
          return;
        }
        AsyncUrlDownload.field_c[2] = -2;
        AsyncUrlDownload.field_c[17] = -1;
        AsyncUrlDownload.field_c[9] = -1;
        AsyncUrlDownload.field_c[12] = -1;
        AsyncUrlDownload.field_c[7] = -1;
        AsyncUrlDownload.field_c[1] = 16;
        AsyncUrlDownload.field_c[6] = -2;
        AsyncUrlDownload.field_c[4] = -1;
    }

    private final void setHighScoreResponsesEnabled(boolean param0) {
        GameChatMessage.field_i[2] = param0;
    }

    final int attemptReconnect(int param0) {
        if (this.field_b) {
          return -1;
        }
        if (!BoundedRandomAccessFile.canAttemptAutomaticReconnect(-11)) {
          return -1;
        }
        if (LevelMenuRow.field_r) {
          return -1;
        }
        int var2 = GameLoginHandshake.pollGameLoginHandshake(HighScoreSubmission.getLoginPassword(5), false, AccountLoginText.getLoginTextForAccountFlow((byte) -29), this.field_x, true, this.field_t);
        if (param0 == var2) {
          return -1;
        }
        if (var2 == 0 ||
          1 == var2) {
          if (HighScoreSubmission.field_s == 11 &&
            LabeledWidgetContainer.field_E == 0) {
            MouseInputHandler.handleLoginConnectionResult((byte) 63);
          }
          return var2;
        }
        if (!MusicPatchPcmStream.field_j) {
          this.showErrorPage(0, "reconnect");
        }
        OffsetSparkBurstOverlay.beginReconnectLoginStage((byte) -127);
        LoginResultAndFriendLookup.handleGameLoginResult(MainMenu.field_j, var2, -257);
        LevelMenuRow.field_r = true;
        CachedArchiveSource.field_e = ClientClockSupport.correctedCurrentTimeMillis((byte) 88) + 15000L;
        return var2;
    }

    final void configureOptionalPacketHandlers(boolean param0, boolean param1, boolean param2, boolean param3, int param4) {
        if (param4 != -1) {
          this.field_x = -85;
        }
        this.enableDefaultPacketHandlers(false, 28427);
        if (param0) {
          this.enablePacketOne(26528);
        }
        if (param2) {
          this.setHighScoreResponsesEnabled(true);
        }
        if (param3) {
          this.enablePacketFour((byte) -84);
        }
        if (param1) {
          this.enablePacketFive((byte) 19);
        }
    }

    private final void enablePacketFour(byte param0) {
        GameChatMessage.field_i[4] = true;
        if (param0 > -64) {
          this.enablePacketOne(-114);
        }
    }

    final void serviceFramework(boolean param0, int param1) {
        int stackIn_25_0 = 0;
        boolean stackIn_103_0 = false;
        boolean stackIn_106_1 = false;
        int stackIn_138_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        String var6;
        java.awt.Container var7;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = CrazyCrystals.field_B;
        if (NameCheckAndPixelEffects.field_f != null) {
          if (RegistrationAgreementPane.field_E == null) {
            var7 = ReflectionCheckRequest.getAppletContainer(0);
            var4 = var7.getSize();
            NameCheckAndPixelEffects.field_f.setRequestedSize(var4.height, (byte) 56, var4.width);
          }
          NameCheckAndPixelEffects.field_f.updateViewport(true);
        }
        KeyboardFrameStateSupport.applyQueuedKeyboardChanges((byte) -124);
        ArchiveLoadTask.snapshotPointerInputForFrame((byte) 64);
        if (!TallyExplosionOverlay.shouldDrawStartupScreen((byte) -14) &&
          HighScoreSubmission.field_s != 11) {
          ConfirmedEmailAvailabilityValidator.updateFullscreenDialogs(3);
        }
        if (TextLinkRenderer.field_g != null) {
          CheckboxWidget.field_H = TextLinkRenderer.field_g.pollRotation(false);
        }
        if (CheckboxWidget.isGameSocketLoggedIn(param1 - 15000)) {
          var3 = AdvanceLevelAfterTallyPhase.getClientTickRate((byte) 24) * 1200;
          if (this.field_q ||
            !(var3 >= Spider.getKeyboardFrameCounter((byte) 125)) &&
            !(var3 >= DisplayMode.getTicksSinceMouseInput(false))) {
            this.field_q = false;
            GameLoginHandshake.closeGameSocket(4);
            OffsetSparkBurstOverlay.beginReconnectLoginStage((byte) -128);
            LoginResultAndFriendLookup.handleGameLoginResult(RasterStateSupport.field_a, 2, -257);
            AccountErrorAndReportState.clearStaticReferences(20);
            LevelMenuRow.field_r = true;
            CachedArchiveSource.field_e = 15000L + ClientClockSupport.correctedCurrentTimeMillis((byte) 107);
          }
        }
        if (-1 == LabeledWidgetContainer.field_E ||
          LabeledWidgetContainer.field_E == 0) {
          stackIn_25_0 = (LabeledWidgetContainer.field_E != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_25_0;
          LabeledWidgetContainer.field_E = CampaignKeyRequest.pollArchiveStartupStatus((byte) -98);
          if (var3Lifetime1 != 0 &&
            LabeledWidgetContainer.field_E == 0 &&
            HighScoreSubmission.field_s == 11 &&
            !BoundedRandomAccessFile.canAttemptAutomaticReconnect(-11)) {
            MouseInputHandler.handleLoginConnectionResult((byte) 63);
          }
          if (LabeledWidgetContainer.field_E != -1 &&
            LabeledWidgetContainer.field_E != 0) {
            CachedArchiveSource.field_e = ClientClockSupport.correctedCurrentTimeMillis((byte) -65) + 15000L;
          }
        }
        if (-1 != LabeledWidgetContainer.field_E &&
          0 != LabeledWidgetContainer.field_E) {
          if (FirstCrystalCountStep.field_j < 10) {
            if (LabeledWidgetContainer.field_E == 3) {
              this.showErrorPage(0, "js5crc");
            } else {
              if (LabeledWidgetContainer.field_E == 4) {
                this.showErrorPage(param1 ^ 15000, "js5io");
              } else {
                if (LabeledWidgetContainer.field_E == 2) {
                  this.showErrorPage(param1 - 15000, "js5connect_full");
                } else {
                  if (LabeledWidgetContainer.field_E != 5) {
                    this.showErrorPage(0, "js5connect");
                  } else {
                    this.showErrorPage(0, "outofdate");
                  }
                }
              }
            }
          } else {
            if (HighScoreSubmission.field_s >= 10) {
              OffsetSparkBurstOverlay.beginReconnectLoginStage((byte) -127);
              if (LabeledWidgetContainer.field_E == 3) {
                LoginResultAndFriendLookup.handleGameLoginResult(ArchivedSpriteDecoder.field_a, 256, -257);
              } else {
                if (LabeledWidgetContainer.field_E != 4) {
                  if (LabeledWidgetContainer.field_E != 2) {
                    if (LabeledWidgetContainer.field_E == 5) {
                      LoginResultAndFriendLookup.handleGameLoginResult(TeleportParticleOverlay.field_o, 5, param1 - 15257);
                    } else {
                      LoginResultAndFriendLookup.handleGameLoginResult(AgeValidator.field_j, 256, -257);
                    }
                  } else {
                    LoginResultAndFriendLookup.handleGameLoginResult(KeyboardFrameStateSupport.field_a, 256, -257);
                  }
                } else {
                  LoginResultAndFriendLookup.handleGameLoginResult(Bomb.field_C, 256, param1 - 15257);
                }
              }
              LevelMenuRow.field_r = true;
            }
          }
        }
        if ((LabeledWidgetContainer.field_E != -1 &&
          LabeledWidgetContainer.field_E != 0 ||
          BoundedRandomAccessFile.canAttemptAutomaticReconnect(-11)) &&
          CachedArchiveSource.field_e <= ClientClockSupport.correctedCurrentTimeMillis((byte) -86)) {
          LevelMenuRow.field_r = false;
          if (LabeledWidgetContainer.field_E != -1 &&
            LabeledWidgetContainer.field_E != 0) {
            LabeledWidgetContainer.field_E = -1;
            StickyBall.resetArchiveConnectionRetryCounters((byte) -60);
          }
        }
        if (LabeledWidgetContainer.field_E == 0 &&
          !BoundedRandomAccessFile.canAttemptAutomaticReconnect(param1 - 15011)) {
          BallTallyStep.field_f = false;
        }
        if (FirstCrystalCountStep.field_j == 0 &&
          ArchiveSourceManager.isArchiveMasterIndexReady((byte) -56)) {
          FirstCrystalCountStep.field_j = 1;
        }
        if (FirstCrystalCountStep.field_j == 1) {
          if (SecondCrystalRevealStep.field_g != 0) {
            SecondaryNodeDeque.field_e = Spider.openDiscardingResourceArchive(ChatHistoryAndTallySupport.field_b, -96);
          }
          MembershipBenefitsMenu.field_k = HoleTile.openArchiveWithCacheOptions(false, true, HighScoreNameEntry.field_b, 1, param1 - 14988);
          TextLinkRenderer.field_c = HoleTile.openArchiveWithCacheOptions(false, true, OffsetEntityTile.field_q, 1, 12);
          FullscreenFocusCanvas.field_a = HoleTile.openArchiveWithCacheOptions(false, true, TileScoreTallyStep.field_e, 1, param1 - 14988);
          InheritableUiStyle.field_ab = MembershipBenefitsMenu.field_k;
          FirstCrystalCountStep.field_j = 2;
          ClientClockSupport.field_a = TextLinkRenderer.field_c;
        }
        if (FirstCrystalCountStep.field_j == 2) {
          if (SecondaryNodeDeque.field_e != null &&
            SecondaryNodeDeque.field_e.ensureIndexLoaded((byte) 102)) {
            if (!SecondaryNodeDeque.field_e.hasGroupName("", -93)) {
              SecondaryNodeDeque.field_e = null;
            } else {
              if (SecondaryNodeDeque.field_e.tryLoadGroupByName(-20402, "")) {
                ByteStorage.loadSharedInterfaceText(SecondaryNodeDeque.field_e, param1 ^ -15041);
                SecondaryNodeDeque.field_e = null;
                SecondaryIntrusiveHashTable.resetFrameTimingHistory(106);
              }
            }
          }
          if (null == SecondaryNodeDeque.field_e) {
            FirstCrystalCountStep.field_j = 3;
          }
        }
        if (FirstCrystalCountStep.field_j == 3 &&
          MirrorTile.areStartupUiAssetsReady(MembershipBenefitsMenu.field_k, TextLinkRenderer.field_c, false, FullscreenFocusCanvas.field_a) &&
          ModelMesh.isArchiveReady(FullscreenFocusCanvas.field_a, -38)) {
          AccountNameCheckStatus.clearStartupRenderReferences(param1 ^ 15099);
          HighscoreCategoryMenu.checkHighScoreMenuGuard(29537);
          DialogMessagePane.field_z = false;
          AnimatedScoreTallyPhase.field_i = ArchiveProgressDisplay.field_b;
          GameCanvas.initializeAccountInterface((byte) -106, FullscreenFocusCanvas.field_a, ByteStorageAndMenuSupport.field_d, TextLinkRenderer.field_c, MembershipBenefitsMenu.field_k);
          if (BallCountStep.field_j ||
            HighScoreNameEntry.field_h != null) {
            stackIn_103_0 = !(BallCountStep.field_j);
            stackIn_106_1 = !(BallCountStep.field_j);
            EncodedNameLoginCredentials.rebuildAccountLoginDialog(stackIn_103_0, stackIn_106_1, HighScoreNameEntry.field_h, true);
          }
          if (PacketBuffer.field_j) {
            LevelMusicCatalog.showConnectionProgressForMenuAction(4);
          }
          if (SpatialSoundEffect.field_e == null) {
            SpatialSoundEffect.field_e = BombClearingBonus.getSharedPcmMixer(-29513);
            TextLayout.field_a = SafeTile.getAccountCreationAge((byte) 112);
          }
          SpatialSoundEffect.initializeStartupLogoAnimation(SpatialSoundEffect.field_e, 0, FullscreenFocusCanvas.field_a, TextLayout.field_a);
          MembershipBenefitsMenu.field_k = null;
          FullscreenFocusCanvas.field_a = null;
          TextLinkRenderer.field_c = null;
          MembershipBenefitsMenu.checkAppletUsernameParameter((java.applet.Applet) (this), (byte) 126);
          SecondaryIntrusiveHashTable.resetFrameTimingHistory(param1 ^ 15078);
          FirstCrystalCountStep.field_j = 10;
        }
        if (param1 != 15000) {
          var6 = (String) null;
          this.startWithDefaultSize(58, (String) null, 3);
        }
        if (FirstCrystalCountStep.field_j == 10) {
          if (0 != SecondCrystalRevealStep.field_g) {
            HighScoreTableRequest.field_f = Spider.openDiscardingResourceArchive(MenuControl.field_e, param1 - 15113);
          }
          FirstCrystalCountStep.field_j = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (FirstCrystalCountStep.field_j == 11) {
          if (null != HighScoreTableRequest.field_f && (!HighScoreTableRequest.field_f.ensureIndexLoaded((byte) 102) ||
            !HighScoreTableRequest.field_f.tryLoadAllGroups(false))) {
            StartupProgressState.setStartupLoadingStatus(0.0f, CheckboxRenderer.formatArchiveLoadingStatus(127, ModelMesh.field_h, HighScoreTableRequest.field_f, QueuedKeyboardEvents.field_a), false);
            decompiledFrameRemainder0 = false;
          }
          else {
            FirstCrystalCountStep.field_j = 12;
            RankingTableRequest.field_g = true;
          }
        }
        if (FirstCrystalCountStep.field_j == 12 &&
          !RankingTableRequest.field_g) {
          FirstCrystalCountStep.field_j = 13;
        }
        if (FirstCrystalCountStep.field_j == 13) {
          var3Lifetime2 = 1;
          if (SecondCrystalRevealStep.field_k != null) {
            stackIn_138_0 = (!SecondCrystalRevealStep.field_k.pollArchiveLoads(param1 ^ 15000)) ? 0 : 1;
            var3Lifetime2 = stackIn_138_0;
            StartupProgressState.setStartupLoadingStatus(SecondCrystalRevealStep.field_k.field_b, SecondCrystalRevealStep.field_k.field_l, false);
          }
          if (var3Lifetime2 != 0) {
            FirstCrystalCountStep.field_j = 20;
          }
        }
        if (!param0 &&
          PlayerElectrocutionAnimation.field_f) {
          PlayerTileEntity.detachCanvasInputListeners(-101, DialogMessagePane.field_D);
          this.recreateGameCanvas(-109);
          SpriteAndCanvasSupport.detachCanvasInputListeners(DialogMessagePane.field_D, true);
        }
        if (GameChatMessage.field_i[8]) {
          FirstCrystalTallyStep.queueReflectionCheckReplies(0);
        }
    }

    final static int alignLengthToEightBytes(byte param0, int param1) {
        int var2 = 0;
        if (param0 != -113) {
          NetworkGameClient.alignLengthToEightBytes((byte) 10, -72);
        }
        if ((param1 & 7) != 0) {
          var2 = 8 - (param1 & 7);
        }
        int var3 = param1 + var2;
        return var3;
    }

    final void startWithDefaultSize(int param0, String param1, int param2) {
        try {
          this.readAppletParameters(640, 480, param1, param2, (byte) -121);
          if (param0 != -1) {
            field_w = (FullscreenNoticeType) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "eb.S(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void updateLoginFlow(int param0) {
        int discarded$21 = 0;
        int discarded$22 = 0;
        int var3;
        boolean stackIn_3_1 = false;
        int stackIn_3_2 = 0;
        Object stackIn_4_0;
        boolean stackIn_4_3;
        var3 = CrazyCrystals.field_B;
        if (!StartupUiState.isStartupUiReady(param0 ^ 6572)) {
          if (FirstCrystalCountStep.field_j >= 10) {
            if (!SparkBurstTileOverlay.hasStartupLogoIntroElapsed(250)) {
              AccountLoginText.advanceStartupLogoFrame((byte) -82);
            } else {
              if (HighScoreSubmission.field_s != 0) {
                ReflectionCheckRequest.pollPendingAccountDialogInput(CheckboxWidget.field_H, -109);
              } else {
                discarded$21 = this.processAccountUiActions(false, (byte) -94, false);
              }
            }
          }
        } else {
          stackIn_3_1 = false;
          stackIn_3_2 = -94;
          if (RegistrationAgreementPane.field_E == null) {
            stackIn_4_0 = this;
            stackIn_4_3 = false;
          } else {
            stackIn_4_0 = this;
            stackIn_4_3 = true;
          }
          discarded$22 = this.processAccountUiActions(stackIn_3_1, (byte) stackIn_3_2, stackIn_4_3);
        }
        if (param0 != 6579) {
          this.field_A = 59;
        }
    }

    private final void readSessionCookieUpdate(int param0) {
        String var2 = EmailFormatValidator.readSessionCookieValue(false);
        if (param0 != -8) {
          field_m = (String) null;
        }
        AppletCookieAndAchievementAssets.writeAppletSessionCookie(FirstTryBonus.getActiveApplet((byte) -20), (byte) 125, var2);
    }

    final int pollAccountUiActions(int param0, boolean param1) {
        if (param0 <= 32) {
          this.field_n = 3L;
        }
        return this.processAccountUiActions(true, (byte) -94, param1);
    }

    protected NetworkGameClient() {
    }

    private final void enablePacketFive(byte param0) {
        if (param0 != 19) {
          this.initializeFramework(95, -14, (byte) -45, true, -26, 9, 15, 104);
        }
        GameChatMessage.field_i[5] = true;
    }

    static {
        field_w = new FullscreenNoticeType();
        field_y = new String[16];
        field_m = "Laser Hub";
    }
}
