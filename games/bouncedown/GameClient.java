/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class GameClient extends AppletShell {
    String field_r;
    private int field_q;
    private int field_x;
    private long field_D;
    static IntrusiveDeque field_n;
    private boolean field_o;
    private boolean field_m;
    private int field_u;
    private int field_y;
    private int field_C;
    static long field_B;
    static String field_t;
    private boolean field_p;
    static int field_z;
    private int field_v;
    static String field_w;
    static int field_s;

    private final void enablePacketFive(byte param0) {
        if (param0 != 6) {
          this.field_m = false;
        }
        ImageProducerRasterBuffer.field_m[5] = true;
    }

    final void dispatchCommonPacket(int param0) {
        boolean stackIn_35_0 = false;
        int var2;
        ChatMessage var3;
        int var4;
        var4 = Bounce.field_N;
        var2 = RasterStateStack.field_d;
        if (64 > var2 &&
          ImageProducerRasterBuffer.field_m[var2]) {
          if (param0 != -4) {
            field_s = 15;
          }
          if (var2 == 0) {
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              DiskCacheWorker.handleLeaderboardResponsePacket(1);
            } else {
              if (var2 != 3) {
                if (var2 != 4) {
                  if (var2 != 5) {
                    if (var2 != 6) {
                      if (var2 != 7) {
                        if (var2 != 8) {
                          if (var2 == 16) {
                            AgeValidator.readLocalPlayerDisplayName((byte) -93);
                          } else {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                MarkerSliderWidget.readSocialListUpdate((byte) -94);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenBrowserUrlPacket((byte) 50);
                                return;
                              }
                              if (var2 == 18) {
                                Platform.handleClearLoginFlagPacket(param0 + 20);
                                return;
                              }
                              ValidatedTextField.reportClientError((Throwable) null, (byte) 100, "MGS1: " + ValidationStatusIcon.formatPacketDiagnostics(-112));
                              ClientConnectionSupport.closeGameConnection((byte) 18);
                              return;
                            }
                            stackIn_35_0 = (var2 == 12);
                            var3 = MarkerSliderRenderer.readChatMessage(stackIn_35_0, 3904);
                            RichTextWidget.appendUniqueChatMessage(param0 ^ 1, var3);
                          }
                        } else {
                          DraggableWidgetContainer.decodeAndQueueReflectionCheck(TaggedServerDataRequest.field_g, (byte) -125, LeaderboardQueries.field_d, DebouncedFieldValidator.field_e);
                        }
                      } else {
                        this.readSessionCookieUpdate((byte) 101);
                      }
                    } else {
                      LeaderboardSubmission.handleMultiplayerLeaderboardPacket(1);
                    }
                  } else {
                    AchievementStatusRequest.readAccountServiceResponse((byte) 120);
                  }
                } else {
                  ConfirmedEmailAvailabilityValidator.handleQueuedServerDataPacket(false);
                }
              } else {
                LabeledWidgetContainer.handleGameServiceResponsePacket(1790);
              }
            }
          } else {
            AwtRasterBuffer.consumeQueuedFourWordResponse((byte) 124);
          }
          return;
        }
        ValidatedTextField.reportClientError((Throwable) null, (byte) 100, "MGS2: " + ValidationStatusIcon.formatPacketDiagnostics(param0 ^ 108));
        ClientConnectionSupport.closeGameConnection((byte) 18);
    }

    private final void enableDefaultPacketHandlers(boolean param0, boolean param1) {
        ImageProducerRasterBuffer.field_m[0] = true;
        ImageProducerRasterBuffer.field_m[17] = true;
        ImageProducerRasterBuffer.field_m[8] = param1;
        ImageProducerRasterBuffer.field_m[18] = true;
        ImageProducerRasterBuffer.field_m[3] = true;
        ImageProducerRasterBuffer.field_m[7] = true;
        ImageProducerRasterBuffer.field_m[16] = true;
        if (param0) {
          field_B = 46L;
        }
    }

    private final void handleOpenBrowserUrlPacket(byte param0) {
        int var2 = TaggedServerDataRequest.field_g.readUnsignedByte((byte) -81);
        int var3 = (var2 & 1) != 0 ? 1 : 0;
        int var4 = LeaderboardQueries.field_d - 1;
        byte[] var5 = new byte[var4];
        TaggedServerDataRequest.field_g.readCipheredBytes(var4, 8, 0, var5);
        if (param0 <= 42) {
          this.setPacketOneEnabled(false);
        }
        AccountNameAvailabilityValidator.openExternalUrl(true, DiskCacheWorker.getActiveApplet(0), ClientResourceDecoders.decodeCp1252Bytes(0, var5), var3 != 0);
    }

    private final void enablePacketTwo(int param0) {
        ImageProducerRasterBuffer.field_m[2] = true;
        if (param0 != 0) {
          field_n = (IntrusiveDeque) null;
        }
    }

    final void serviceFramework(boolean param0, int param1) {
        int discarded$0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_98_0 = 0;
        String stackIn_98_1 = null;
        boolean stackIn_99_2 = false;
        boolean stackIn_102_3;
        int stackIn_132_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = Bounce.field_N;
        if (ViewportControllerSupport.field_b != null) {
          if (null == DialWidgetRenderer.field_f) {
            var6 = SocketConnector.getAppletHostContainer((byte) 126);
            var4 = var6.getSize();
            ViewportControllerSupport.field_b.setRequestedSize((byte) 13, var4.height, var4.width);
          }
          ViewportControllerSupport.field_b.updateViewport((byte) -84);
        }
        ProxySocketConnector.drainKeyboardEventsToFrameState(28282);
        LoginNameValue.captureMouseInput((byte) -91);
        if (!LoginPanel.shouldKeepAccountMenuOpen(-31077) &&
          ContentTransitionDialog.field_U != 11) {
          WhirlpoolHasher.updateLoadingDialogInput((byte) -65);
        }
        if (AgeValidator.field_k != null) {
          LobbyReconnectController.field_a = AgeValidator.field_k.pollRotation(-83);
        }
        if (AccountServiceResponseHandler.isAtAuthenticatedConnectionStage(-4)) {
          var3 = 1200 * AccountNameAvailabilityValidator.getTickRate(-118);
          if (this.field_o ||
            !(var3 >= FullscreenFocusCanvas.getKeyboardIdleTicks(31083)) &&
            !(var3 >= IterableNodeHashTable.getPointerIdleTicks((byte) 77))) {
            this.field_o = false;
            ClientConnectionSupport.closeGameConnection((byte) 18);
            LobbyReconnectController.returnToLobby(2);
            ConfirmedEmailAvailabilityValidator.showLoginFailure(PcmResampler.field_a, true, 2);
            Slime.evaluateDivisionGuard(-20);
            LoginRetryState.field_b = true;
            EmailFormatValidator.field_n = ClientClock.correctedCurrentTimeMillis(126) + 15000L;
          }
        }
        if (-1 == LeaderboardMenuState.field_e ||
          LeaderboardMenuState.field_e == 0) {
          stackIn_21_0 = (LeaderboardMenuState.field_e != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_21_0;
          LeaderboardMenuState.field_e = ArchiveNetworkStatus.pollArchiveNetworkStatus((byte) 96);
          if (var3Lifetime1 != 0 &&
            LeaderboardMenuState.field_e == 0 &&
            ContentTransitionDialog.field_U == 11 &&
            !SocketArchiveNetworkClient.shouldReconnectFromMenu(-11)) {
            StartupLogoRenderer.showPostLoginMenu(102);
          }
          if (LeaderboardMenuState.field_e != -1 &&
            0 != LeaderboardMenuState.field_e) {
            EmailFormatValidator.field_n = 15000L + ClientClock.correctedCurrentTimeMillis(-120);
          }
        }
        if (LeaderboardMenuState.field_e != -1 &&
          LeaderboardMenuState.field_e != 0) {
          if (LeaderboardQuery.field_k < 10) {
            if (LeaderboardMenuState.field_e == 3) {
              this.showErrorPage((byte) -119, "js5crc");
            } else {
              if (LeaderboardMenuState.field_e != 4) {
                if (LeaderboardMenuState.field_e == 2) {
                  this.showErrorPage((byte) -68, "js5connect_full");
                } else {
                  if (LeaderboardMenuState.field_e == 5) {
                    this.showErrorPage((byte) 114, "outofdate");
                  } else {
                    this.showErrorPage((byte) -60, "js5connect");
                  }
                }
              } else {
                this.showErrorPage((byte) 89, "js5io");
              }
            }
          } else {
            if (10 <= ContentTransitionDialog.field_U) {
              LobbyReconnectController.returnToLobby(2);
              if (LeaderboardMenuState.field_e == 3) {
                ConfirmedEmailAvailabilityValidator.showLoginFailure(StartupLogoResources.field_c, true, 256);
              } else {
                if (LeaderboardMenuState.field_e != 4) {
                  if (2 != LeaderboardMenuState.field_e) {
                    if (LeaderboardMenuState.field_e != 5) {
                      ConfirmedEmailAvailabilityValidator.showLoginFailure(ProgressDialog.field_O, true, 256);
                    } else {
                      ConfirmedEmailAvailabilityValidator.showLoginFailure(TextHotspotBounds.field_k, true, 5);
                    }
                  } else {
                    ConfirmedEmailAvailabilityValidator.showLoginFailure(LoginCredentialsFactory.field_e, true, 256);
                  }
                } else {
                  ConfirmedEmailAvailabilityValidator.showLoginFailure(StartupLogoResources.field_d, true, 256);
                }
              }
              LoginRetryState.field_b = true;
            }
          }
        }
        if ((LeaderboardMenuState.field_e != -1 &&
          0 != LeaderboardMenuState.field_e ||
          SocketArchiveNetworkClient.shouldReconnectFromMenu(-11)) &&
          EmailFormatValidator.field_n <= ClientClock.correctedCurrentTimeMillis(116)) {
          LoginRetryState.field_b = false;
          if (LeaderboardMenuState.field_e != -1 &&
            0 != LeaderboardMenuState.field_e) {
            LeaderboardMenuState.field_e = -1;
            IntrusiveDequeCursor.resetArchiveConnectionErrors(0);
          }
        }
        if (LeaderboardMenuState.field_e == 0 &&
          !SocketArchiveNetworkClient.shouldReconnectFromMenu(-11)) {
          ProxyAuthenticationRequiredException.field_a = false;
        }
        if (LeaderboardQuery.field_k == 0 &&
          ResourceArchive.ensureArchiveMasterIndexLoaded(116)) {
          LeaderboardQuery.field_k = 1;
        }
        if (1 == LeaderboardQuery.field_k) {
          if (Slime.field_a != 0) {
            FullscreenFocusCanvas.field_a = ClientClock.openStandardResourceArchive((byte) -76, DefaultTextWidgetRenderer.field_g);
          }
          WhirlpoolHasher.field_i = TaggedServerDataRequest.openResourceArchiveWithCacheOptions(QuickChatPhraseDefinition.field_n, false, 1, 0, true);
          LayeredWidgetStyle.field_b = TaggedServerDataRequest.openResourceArchiveWithCacheOptions(ContentTransitionDialog.field_Y, false, 1, 0, true);
          IntrusiveDequeCursor.field_e = TaggedServerDataRequest.openResourceArchiveWithCacheOptions(GameLoginHandshake.field_a, false, 1, 0, true);
          DelayedIncomingPacket.field_j = WhirlpoolHasher.field_i;
          LeaderboardQuery.field_k = 2;
        }
        if (LeaderboardQuery.field_k == 2) {
          if (FullscreenFocusCanvas.field_a != null &&
            FullscreenFocusCanvas.field_a.ensureIndexLoaded(-114)) {
            if (FullscreenFocusCanvas.field_a.hasGroupName("", (byte) -16)) {
              if (FullscreenFocusCanvas.field_a.tryLoadGroupByName("", false)) {
                ClientInterfaceTextResources.loadSharedInterfaceText((byte) -99, FullscreenFocusCanvas.field_a);
                FullscreenFocusCanvas.field_a = null;
                RichTextWidget.resetFrameTimingAndInputHistory((byte) -44);
              }
            } else {
              FullscreenFocusCanvas.field_a = null;
            }
          }
          if (null == FullscreenFocusCanvas.field_a) {
            LeaderboardQuery.field_k = 3;
          }
        }
        if (LeaderboardQuery.field_k == 3 &&
          LayeredButtonRenderer.areButtonAssetsReady(IntrusiveDequeCursor.field_e, LayeredWidgetStyle.field_b, (byte) -125, WhirlpoolHasher.field_i) &&
          ClientReadinessChecks.tryLoadAllArchiveGroups(IntrusiveDequeCursor.field_e, (byte) 106)) {
          EmailLoginCredentials.clearAwtFontAndImage(443111233);
          ViewportSizingController.clearStaticReferences(16);
          WhirlpoolHasher.field_e = false;
          IntrusiveDequeCursor.field_c = NodeHashTableIterator.field_d;
          ArchiveProvider.initializeLoginMenu(1, IntrusiveDequeCursor.field_e, WhirlpoolHasher.field_i, LayeredWidgetStyle.field_b, EditableTextField.field_B);
          if (FullscreenCanvasFactory.field_a ||
            BouncedownMenu.field_k != null) {
            stackIn_98_0 = 4;
            stackIn_98_1 = BouncedownMenu.field_k;
            stackIn_99_2 = !(FullscreenCanvasFactory.field_a);
            stackIn_102_3 = !(FullscreenCanvasFactory.field_a);
            ClientStartupResources.openLoginDialog(stackIn_98_0, stackIn_98_1, stackIn_99_2, stackIn_102_3);
          }
          if (PackedServerDataRequest.field_g) {
            PcmResampler.showPostLoginMessageAndQueueMenuAction((byte) -10);
          }
          if (LayeredWidgetStyle.field_k == null) {
            LayeredWidgetStyle.field_k = DequeWidgetContainer.getSharedPcmMixer(-126);
            ContentTransitionPhase.field_c = ViewportSizingController.getLogoIntroOffset(0);
          }
          CheckboxStyle.initializeStartupLogo(IntrusiveDequeCursor.field_e, ContentTransitionPhase.field_c, false, LayeredWidgetStyle.field_k);
          WhirlpoolHasher.field_i = null;
          IntrusiveDequeCursor.field_e = null;
          LayeredWidgetStyle.field_b = null;
          BoundedRandomAccessFile.checkAppletUsernameParameter((java.applet.Applet) (this), -122);
          RichTextWidget.resetFrameTimingAndInputHistory((byte) -44);
          LeaderboardQuery.field_k = 10;
        }
        if (LeaderboardQuery.field_k == 10) {
          if (0 != Slime.field_a) {
            AccountCreationResultPanel.field_pb = ClientClock.openStandardResourceArchive((byte) -76, FullscreenNoticeType.field_a);
          }
          LeaderboardQuery.field_k = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (LeaderboardQuery.field_k == 11) {
          if (null != AccountCreationResultPanel.field_pb && (!AccountCreationResultPanel.field_pb.ensureIndexLoaded(-121) ||
            !AccountCreationResultPanel.field_pb.tryLoadAllGroups((byte) -62))) {
            AgeValidator.setLoadingProgress(AgeValidator.formatArchiveLoadingMessage(BufferedSocket.field_p, AccountCreationResultPanel.field_pb, 130, CipherPacketBuffer.field_l), -66, 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            LeaderboardQuery.field_k = 12;
            ModalDialog.field_z = true;
          }
        }
        if (12 == LeaderboardQuery.field_k &&
          !ModalDialog.field_z) {
          LeaderboardQuery.field_k = 13;
        }
        if (LeaderboardQuery.field_k == 13) {
          var3Lifetime2 = 1;
          if (null != SocialListEntry.field_lb) {
            stackIn_132_0 = (!SocialListEntry.field_lb.pollArchivePrerequisites(0)) ? 0 : 1;
            var3Lifetime2 = stackIn_132_0;
            AgeValidator.setLoadingProgress(SocialListEntry.field_lb.field_d, -94, SocialListEntry.field_lb.field_g);
          }
          if (var3Lifetime2 != 0) {
            LeaderboardQuery.field_k = 20;
          }
        }
        if (param1 > -9) {
          discarded$0 = this.processAccountUiActions(true, false, false);
        }
        if (!param0 &&
          AwtRasterBuffer.field_f) {
          ContentTransitionDialog.detachCanvasInputListeners(MusicPatchEnvelope.field_h, (byte) 110);
          this.recreateAppletCanvas(12955);
          ClientMenuSupport.attachCanvasInputListeners(0, MusicPatchEnvelope.field_h);
        }
        if (ImageProducerRasterBuffer.field_m[8]) {
          MarkerSliderRenderer.writeReadyReflectionCheckResponses((byte) -17);
        }
    }

    private final void setPacketOneEnabled(boolean param0) {
        ImageProducerRasterBuffer.field_m[1] = param0;
    }

    final int attemptReconnect(int param0) {
        if (this.field_e) {
          return -1;
        }
        if (!SocketArchiveNetworkClient.shouldReconnectFromMenu(-11)) {
          return -1;
        }
        if (LoginRetryState.field_b) {
          return -1;
        }
        int var2 = GameLoginHandshake.pollGameLogin((byte) -37, this.field_C, LoginHandshakeStage.getLoginTextForState((byte) -112), ChatMessage.getLoginPassword(param0 - 50), this.field_p, true);
        if (var2 == -1) {
          return -1;
        }
        if (var2 == 0 ||
          var2 == 1) {
          if (ContentTransitionDialog.field_U == 11 &&
            LeaderboardMenuState.field_e == 0) {
            StartupLogoRenderer.showPostLoginMenu(param0 ^ 95);
          }
          return var2;
        }
        if (!AccountErrorFactory.field_b) {
          this.showErrorPage((byte) 93, "reconnect");
        }
        LobbyReconnectController.returnToLobby(2);
        ConfirmedEmailAvailabilityValidator.showLoginFailure(ImageProducerRasterBuffer.field_o, true, var2);
        LoginRetryState.field_b = true;
        EmailFormatValidator.field_n = 15000L + ClientClock.correctedCurrentTimeMillis(-61);
        if (param0 != 1) {
          this.field_o = true;
        }
        return var2;
    }

    private final void enablePacketHandler(int param0) {
        ImageProducerRasterBuffer.field_m[param0] = true;
    }

    final void configureIncomingPacketHandlers(boolean param0, boolean param1, int param2, boolean param3, boolean param4) {
        this.enableDefaultPacketHandlers(false, false);
        if (param3) {
          this.setPacketOneEnabled(true);
        }
        if (param0) {
          this.enablePacketTwo(0);
        }
        if (param4) {
          this.enablePacketHandler(param2 ^ 22418);
        }
        if (param1) {
          this.enablePacketFive((byte) 6);
        }
        if (param2 != 22422) {
          this.field_u = -90;
        }
    }

    final void initializeFramework(int param0, int param1, int param2, int param3, int param4, int param5, boolean param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        Slime.field_a = this.field_y;
        LoginScreenController.setLocalizedLoadingMessages(true, Slime.field_a);
        WhirlpoolHasher.initializeGameConnectionState(this.field_r, this.field_v, param6, this.field_D, this.field_u, this.field_m, 25342, 5000, this.field_x, this.field_q, param3, DebouncedFieldValidator.field_e, 5000, Slime.field_a);
        ClientStartupResources.initializeArchiveNetwork(param3, this.field_q, this.field_r, 0, this.field_v, Slime.field_a, DebouncedFieldValidator.field_e, this.field_u, this.field_x);
        PacketBuffer.initializeKeyCodeMappings(param5 - 8717);
        AgeValidator.field_k = AlternateUsernameLoginCredentials.createMouseWheelInput(0);
        ClientMenuSupport.attachCanvasInputListeners(0, MusicPatchEnvelope.field_h);
        FullscreenNoticeType.field_a = param0;
        QuickChatPhraseDefinition.field_n = param1;
        ContentTransitionDialog.field_Y = param4;
        DefaultTextWidgetRenderer.field_g = param7;
        if (param5 != 8764) {
          this.attemptReconnect(-50);
        }
        GameLoginHandshake.field_a = param2;
        this.initializePacketLengths((byte) 27);
        NineSliceSprite.clearActiveFeatureFlags(true);
    }

    private final void initializePacketLengths(byte param0) {
        CachedArchiveSource.field_n[6] = -2;
        CachedArchiveSource.field_n[4] = -1;
        CachedArchiveSource.field_n[10] = -1;
        CachedArchiveSource.field_n[2] = -2;
        CachedArchiveSource.field_n[9] = -1;
        if (param0 != 27) {
          this.initializePacketLengths((byte) 15);
        }
        CachedArchiveSource.field_n[8] = -2;
        CachedArchiveSource.field_n[13] = -1;
        CachedArchiveSource.field_n[16] = -1;
        CachedArchiveSource.field_n[12] = -1;
        CachedArchiveSource.field_n[11] = -1;
        CachedArchiveSource.field_n[1] = 16;
        CachedArchiveSource.field_n[18] = 1;
        CachedArchiveSource.field_n[7] = -1;
        CachedArchiveSource.field_n[17] = -1;
        CachedArchiveSource.field_n[3] = -1;
        CachedArchiveSource.field_n[5] = -1;
    }

    private final int processAccountUiActions(boolean param0, boolean param1, boolean param2) {
        try {
          String stackIn_29_0 = null;
          boolean stackIn_30_1 = false;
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
          var8 = Bounce.field_N;
          var4 = ToggleButton.pollAccountScreenAction(param2, Slime.field_a, 8786, LobbyReconnectController.field_a);
          if (0 == var4) {
            throw new IllegalStateException();
          }
          if (param1) {
            field_s = -61;
          }
          if (var4 == 1) {
            var5_int = ReflectionCheck.pollLoginCredentials(QuickChatPhraseDefinition.createLoginNameInput(32768), AwtRasterBuffer.createCurrentLoginIdentity(30923), (byte) 99);
            if (var5_int != -1) {
              AccountServiceResponseHandler.handleAccountServiceResponse(var5_int, LoginMenuResources.field_l, ImageProducerRasterBuffer.field_o, 255);
              LoginMenuResources.field_l = null;
              ImageProducerRasterBuffer.field_o = null;
            }
            var11 = ClientClock.consumeLoginResponseFlag(1);
            if (var11 != null) {
              FullscreenNoticeType.completePendingNameCheck(param1, var11.booleanValue());
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = LeaderboardQuery.pollAccountCreation(AchievementDescriptions.getLoginNameForAccountFlow(-102), CheckboxStyle.isEmailUpdatesOptedIn((byte) 48), BoundedRandomAccessFile.getAccountAge(1), LoginHandshakeStage.getLoginTextForState((byte) -128), 85, this.field_C, ChatMessage.getLoginPassword(-71));
            if (-1 != var5_intLifetime1) {
              BufferedRandomAccessFile.applyAccountCreationResponse((byte) -52, LoginMenuResources.field_l, var5_intLifetime1, ImageProducerRasterBuffer.field_o);
              LoginMenuResources.field_l = null;
              ImageProducerRasterBuffer.field_o = null;
            }
          }
          if (var4 == 3) {
            if (-1 != LeaderboardMenuState.field_e &&
              LeaderboardMenuState.field_e != 0) {
              LeaderboardMenuState.field_e = -1;
              IntrusiveDequeCursor.resetArchiveConnectionErrors(0);
            }
            if (param0) {
              LoginRetryState.field_b = false;
            } else {
              var5_intLifetime2 = GameLoginHandshake.pollGameLogin((byte) -37, this.field_C, LoginHandshakeStage.getLoginTextForState((byte) -108), ChatMessage.getLoginPassword(-95), this.field_p, false);
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  stackIn_29_0 = ImageProducerRasterBuffer.field_o;
                  stackIn_30_1 = (param1) ? false : true;
                  ConfirmedEmailAvailabilityValidator.showLoginFailure(stackIn_29_0, stackIn_30_1, var5_intLifetime2);
                  ImageProducerRasterBuffer.field_o = null;
                } else {
                  TextFieldValidator.field_h = ClientMenuSupport.field_b;
                  StartupLogoRenderer.showPostLoginMenu(101);
                  ContentTransitionDialog.field_U = 10;
                  AccountCreationController.field_c = false;
                }
              }
            }
          }
          if (4 == var4) {
            if (EditableTextField.field_B) {
              SocialListLookup.clearAppletSession(8192, DiskCacheWorker.getActiveApplet(0));
            } else {
              ContentTransitionDialog.field_U = 10;
              AccountCreationController.field_c = true;
            }
          }
          if (var4 == 5) {
            TextFieldStyle.openQuitPage(DiskCacheWorker.getActiveApplet(0), 6091);
          }
          if (var4 == 6 &&
            WhirlpoolHasher.field_e) {
            ContentTransitionDialog.field_U = 10;
          }
          if (7 == var4) {
            NameSuggestionsPanel.openServerList(DiskCacheWorker.getActiveApplet(0), 8192);
          }
          if (8 == var4) {
            SocialListLookup.clearAppletSession(8192, DiskCacheWorker.getActiveApplet(0));
          }
          if (var4 == 9) {
            LabeledWidgetContainer.openSupportPage((byte) -117, DiskCacheWorker.getActiveApplet(0));
          }
          if (var4 == 10) {
            ReflectionCheck.field_p.writeCipheredByte(true, 17);
          }
          if (11 == var4) {
            FullscreenNoticeType.reloadAppletPage(0, DiskCacheWorker.getActiveApplet(0));
          }
          if (var4 == 12) {
            ContentTransitionPhase.openAppletRelativePage(DiskCacheWorker.getActiveApplet(0), 24, ArchiveNetworkStatus.getPendingBrowserPage(-124));
          }
          if (var4 == 13) {
            try {
              if (Bzip2State.field_v == null) {
                Bzip2State.field_v = new AsyncAssetDownload(DebouncedFieldValidator.field_e, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (Bzip2State.field_v.pollDownloadComplete((byte) -53)) {
                var12 = Bzip2State.field_v.getDownloadResult(11951);
                if (var12 != null) {
                  var7 = ArchiveLoadStep.decodeCp1252String(0, -3789, var12.position, var12.payload);
                  MidiPcmStream.checkCountryListUpdateGuard((byte) 5, var7);
                } else {
                  var9 = (String) null;
                  MidiPcmStream.checkCountryListUpdateGuard((byte) -125, (String) null);
                }
                Bzip2State.field_v = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              ValidatedTextField.reportClientError((Throwable) ((Object) var5), (byte) 100, "S1");
              var10 = (String) null;
              MidiPcmStream.checkCountryListUpdateGuard((byte) -128, (String) null);
              Bzip2State.field_v = null;
            }
          }
          if (var4 == 15) {
            ContentTransitionDialog.field_U = 10;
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

    final int pollAccountUiActions(int param0, boolean param1) {
        if (param0 != -1) {
          return 113;
        }
        return this.processAccountUiActions(true, false, param1);
    }

    private final void readAppletParameters(int param0, int param1, byte param2, String param3, int param4) {
        int discarded$0 = 0;
        boolean stackIn_8_1 = false;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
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
            if (!this.allowAppletStartup(param2 ^ 20698)) {
              return;
            }
            this.field_r = this.getCodeBase().getHost();
            var6 = this.field_r.toLowerCase();
            stackIn_8_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_p = stackIn_8_1;
            this.field_v = Integer.parseInt(this.getParameter("gameport1"));
            this.field_x = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_q = Integer.parseInt(var7);
            }
            this.field_u = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_D = Long.parseLong(this.getParameter("instanceid"));
            this.field_m = this.getParameter("member").equals("yes");
            if (param2 != 52) {
              discarded$0 = this.processAccountUiActions(true, false, true);
            }
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_y = Integer.parseInt(var8);
            }
            if (this.field_y >= 5) {
              this.field_y = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_C = Integer.parseInt(var9);
            }
            PackedServerDataRequest.field_g = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(32, param3, param0, 102, this.field_u, param1, param4);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            ValidatedTextField.reportClientError((Throwable) ((Object) var6_ref), (byte) 100, (String) null);
            this.showErrorPage((byte) -124, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var6_ref2;
          stackIn_27_1 = new StringBuilder().append("kk.M(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param4).append(')').toString());
        }
    }

    final void startWithDefaultSize(int param0, byte param1, String param2) {
        if (param1 != 122) {
          return;
        }
        try {
          this.readAppletParameters(param0, 480, (byte) 52, param2, 640);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "kk.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_n = null;
        field_w = null;
        field_t = null;
        int var1 = -62 / ((param0 + 12) / 37);
    }

    private final void readSessionCookieUpdate(byte param0) {
        String var2 = ByteArrayPoolSupport.readInboundPacketString((byte) -54);
        LoginMethodPreference.updateSessionCookie(var2, DiskCacheWorker.getActiveApplet(0), (byte) 51);
        if (param0 <= 99) {
          this.pollAccountUiActions(-59, true);
        }
    }

    final void tickAccountUi(int param0) {
        int discarded$1 = 0;
        int discarded$2 = 0;
        int var3 = Bounce.field_N;
        if (AccountMenuAvailability.isAccountMenuAvailable((byte) -113)) {
          discarded$1 = this.processAccountUiActions(false, false, DialWidgetRenderer.field_f != null ? true : false);
        } else {
          if (LeaderboardQuery.field_k < 10) {
          } else {
            if (!ProxyAuthenticationRequiredException.isStartupLogoAnimationFinished(param0 ^ 250)) {
              BouncedownClientSupport.advanceLoginLogoAnimation((byte) -105);
            } else {
              if (0 != ContentTransitionDialog.field_U) {
                EmailLoginCredentials.updateDialogInput((byte) -76, LobbyReconnectController.field_a);
              } else {
                discarded$2 = this.processAccountUiActions(false, false, false);
              }
            }
          }
        }
        if (param0 != 0) {
          this.attemptReconnect(68);
        }
    }

    protected GameClient() {
    }

    static {
        field_n = new IntrusiveDeque();
        field_w = "No highscores";
        field_t = "This password is part of your Player Name, and would be easy to guess";
        field_s = 9;
    }
}
