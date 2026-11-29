/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameAppletShell {
    private boolean field_s;
    String field_n;
    private long field_x;
    private int field_p;
    private int field_l;
    static int field_y;
    private int field_m;
    private int field_r;
    static LoginProtocolState field_q;
    private int field_u;
    private int field_k;
    static byte[][] field_t;
    private boolean field_o;
    static String field_w;
    private boolean field_v;

    final static int recordArchiveConnectionFailure(int param0, int param1) {
        int var2;
        int var3;
        var3 = fleas.field_A ? 1 : 0;
        ArchiveConnectionState.field_r = 0;
        ResizableModalDialog.field_M = null;
        FireworkBurst.field_a = null;
        var2 = HighscorePlayerEntry.field_g;
        HighscorePlayerEntry.field_g = Cp1252BufferSupport.field_c;
        if (param1 != 5) {
          field_w = (String) null;
        }
        BufferedSocket.field_k.field_c = BufferedSocket.field_k.field_c + 1;
        if (51 == param0) {
          BufferedSocket.field_k.field_b = 2;
        } else {
          if (param0 == 50) {
            BufferedSocket.field_k.field_b = 5;
          } else {
            BufferedSocket.field_k.field_b = 1;
          }
        }
        Cp1252BufferSupport.field_c = var2;
        if (BufferedSocket.field_k.field_c >= 2 &&
          param0 == 51) {
          return 2;
        }
        if (BufferedSocket.field_k.field_c >= 2 &&
          param0 == 50) {
          return 5;
        }
        if (BufferedSocket.field_k.field_c < 4) {
          return -1;
        }
        return 1;
    }

    final void startWithDefaultSize(int param0, int param1, String param2) {
        try {
          if (param1 != 8) {
            this.field_n = (String) null;
          }
          this.readAppletParameters(480, param0, false, param2, 640);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "wb.TA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void serviceFramework(boolean param0, byte param1) {
        int stackIn_26_0 = 0;
        boolean stackIn_100_0 = false;
        boolean stackIn_103_1 = false;
        int stackIn_134_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = fleas.field_A ? 1 : 0;
        if (null != OutlinedTextPainter.field_r) {
          if (ResourceArchive.field_p == null) {
            var6 = AsyncUrlDownload.getActiveFrameOrAppletContainer((byte) 60);
            var4 = var6.getSize();
            OutlinedTextPainter.field_r.setRequestedSize(var4.width, 0, var4.height);
          }
          OutlinedTextPainter.field_r.updateViewport((byte) -37);
        }
        if (param1 <= 12) {
          this.field_n = (String) null;
        }
        KeyboardSnapshotSupport.snapshotKeyboardInput(-1);
        QuickChatPhraseDefinition.snapshotPointerInput(28003);
        if (!StartupScreenState.shouldShowStartupOrConnectionScreen((byte) -112) &&
          HighscoreSubmission.field_t != 11) {
          SectorCacheStore.processFullscreenDialogInput(-1);
        }
        if (StandardContentDialog.field_pb != null) {
          PendingControlRequestState.field_f = StandardContentDialog.field_pb.pollRotation(0);
        }
        if (DiskArchiveRequest.isGameSessionConnected(32391)) {
          var3 = DialogMessagePane.getTargetFrameRate((byte) 85) * 1200;
          if (this.field_v ||
            !(var3 >= BufferedSocket.getTicksSinceKeyboardInput(true)) &&
            !(BeveledMenuButton.getTicksSinceInput(-127) <= var3)) {
            this.field_v = false;
            BufferedRandomAccessFile.closeGameSocket(-28354);
            GrowableIntArray.enterConnectionLostState(false);
            BoundedRandomAccessFile.handleGameLoginResult(MenuControl.field_m, 2, 109);
            FireworkParticle.releaseFireworkParticleReferences((byte) -69);
            EmailLoginCredentials.field_j = true;
            AccountCreationResultPanel.field_sb = CorrectedClock.correctedCurrentTimeMillis((byte) -95) + 15000L;
          }
        }
        if (PendingBinarySubmission.field_j == -1 ||
          PendingBinarySubmission.field_j == 0) {
          stackIn_26_0 = (PendingBinarySubmission.field_j != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_26_0;
          PendingBinarySubmission.field_j = DelegatingCanvas.pollArchiveNetwork(82);
          if (var3Lifetime1 != 0 &&
            PendingBinarySubmission.field_j == 0 &&
            HighscoreSubmission.field_t == 11 &&
            !StripedProgressWidget.shouldPollGameLogin(10)) {
            ClientErrorFormatting.refreshLoginResultDialog((byte) -88);
          }
          if (PendingBinarySubmission.field_j != -1 &&
            PendingBinarySubmission.field_j != 0) {
            AccountCreationResultPanel.field_sb = 15000L + CorrectedClock.correctedCurrentTimeMillis((byte) -125);
          }
        }
        if (-1 != PendingBinarySubmission.field_j &&
          PendingBinarySubmission.field_j != 0) {
          if (MarkerSliderPainter.field_k >= 10) {
            if (HighscoreSubmission.field_t >= 10) {
              GrowableIntArray.enterConnectionLostState(false);
              if (3 != PendingBinarySubmission.field_j) {
                if (PendingBinarySubmission.field_j != 4) {
                  if (PendingBinarySubmission.field_j != 2) {
                    if (PendingBinarySubmission.field_j == 5) {
                      BoundedRandomAccessFile.handleGameLoginResult(TextFieldValidator.field_j, 5, 91);
                    } else {
                      BoundedRandomAccessFile.handleGameLoginResult(TintedButtonPainter.field_r, 256, 102);
                    }
                  } else {
                    BoundedRandomAccessFile.handleGameLoginResult(ArchiveNetworkClient.field_j, 256, 109);
                  }
                } else {
                  BoundedRandomAccessFile.handleGameLoginResult(HuffmanDecoder.field_b, 256, 104);
                }
              } else {
                BoundedRandomAccessFile.handleGameLoginResult(IterableNodeHashTable.field_c, 256, 102);
              }
              EmailLoginCredentials.field_j = true;
            }
          } else {
            if (PendingBinarySubmission.field_j != 3) {
              if (PendingBinarySubmission.field_j == 4) {
                this.showErrorPage(-6469, "js5io");
              } else {
                if (PendingBinarySubmission.field_j != 2) {
                  if (PendingBinarySubmission.field_j == 5) {
                    this.showErrorPage(-6469, "outofdate");
                  } else {
                    this.showErrorPage(-6469, "js5connect");
                  }
                } else {
                  this.showErrorPage(-6469, "js5connect_full");
                }
              }
            } else {
              this.showErrorPage(-6469, "js5crc");
            }
          }
        }
        if ((PendingBinarySubmission.field_j != -1 &&
          PendingBinarySubmission.field_j != 0 ||
          StripedProgressWidget.shouldPollGameLogin(10)) &&
          AccountCreationResultPanel.field_sb <= CorrectedClock.correctedCurrentTimeMillis((byte) -47)) {
          EmailLoginCredentials.field_j = false;
          if (PendingBinarySubmission.field_j != -1 &&
            PendingBinarySubmission.field_j != 0) {
            PendingBinarySubmission.field_j = -1;
            PendingControlRequest.resetArchiveConnectionFailureCounters(0);
          }
        }
        if (0 == PendingBinarySubmission.field_j &&
          !StripedProgressWidget.shouldPollGameLogin(10)) {
          EmailLoginCredentials.field_m = false;
        }
        if (MarkerSliderPainter.field_k == 0 &&
          MouseXState.loadArchiveMasterIndex((byte) 70)) {
          MarkerSliderPainter.field_k = 1;
        }
        if (MarkerSliderPainter.field_k == 1) {
          if (CachedArchiveSource.field_y != 0) {
            HighscorePlayerEntry.field_a = GameDataReplySupport.openGameResourceArchive(8192, TooltipState.field_a);
          }
          BoundedRandomAccessFile.field_d = RasterStateSnapshot.openConfiguredResourceArchive(1, 26, false, true, AwardListRequests.field_d);
          PendingBinarySubmission.field_l = RasterStateSnapshot.openConfiguredResourceArchive(1, 26, false, true, DialogMessagePane.field_M);
          LoginCredentials.field_d = RasterStateSnapshot.openConfiguredResourceArchive(1, 26, false, true, IntrusiveNode.field_f);
          GameAppletSupport.field_b = PendingBinarySubmission.field_l;
          MarkerSliderPainter.field_k = 2;
          LevelSelectionArtwork.field_a = BoundedRandomAccessFile.field_d;
        }
        if (MarkerSliderPainter.field_k == 2) {
          if (HighscorePlayerEntry.field_a != null &&
            HighscorePlayerEntry.field_a.ensureIndexLoaded((byte) -109)) {
            if (!HighscorePlayerEntry.field_a.hasGroupName("", 37)) {
              HighscorePlayerEntry.field_a = null;
            } else {
              if (HighscorePlayerEntry.field_a.tryLoadGroupByName("", -123)) {
                ValidationStatusIcon.loadSharedInterfaceText(HighscorePlayerEntry.field_a, -30);
                HighscorePlayerEntry.field_a = null;
                fleas.resetFrameTiming((byte) 76);
              }
            }
          }
          if (null == HighscorePlayerEntry.field_a) {
            MarkerSliderPainter.field_k = 3;
          }
        }
        if (MarkerSliderPainter.field_k == 3 &&
          MenuSelectionInput.areButtonAssetsReady(BoundedRandomAccessFile.field_d, PendingBinarySubmission.field_l, LoginCredentials.field_d, true) &&
          BoundedRandomAccessFile.tryLoadAllArchiveGroups(LoginCredentials.field_d, 0)) {
          SpriteSheetDecoder.clearStartupDialogPainterReferences((byte) -56);
          LoginBufferState.clearStaticReferences((byte) -63);
          DropTargetWidgetContainer.field_I = MouseWheelInput.field_a;
          IncomingPacketSupport.field_c = false;
          ContentTransitionDialog.initializeAccountInterface(LoginCredentials.field_d, PendingBinarySubmission.field_l, ViewportSizingController.field_m, (byte) 28, BoundedRandomAccessFile.field_d);
          if (ArchiveLoadProgress.field_i ||
            null != IntrusiveNodeHashTable.field_d) {
            stackIn_100_0 = !(ArchiveLoadProgress.field_i);
            stackIn_103_1 = !(ArchiveLoadProgress.field_i);
            IntHashTable.openLoginDialog(stackIn_100_0, stackIn_103_1, IntrusiveNodeHashTable.field_d, -22175);
          }
          if (TrigonometricLookupTables.field_j) {
            AccountCreationStage.beginGuestPlayWithProgressDialog(38);
          }
          if (null == BufferedSocket.field_g) {
            BufferedSocket.field_g = MusicPatch.getStartupPcmStreamMixer((byte) -95);
            StartupAudioTiming.field_a = SpriteToggleButton.getStartupAudioBufferMillis(24089);
          }
          RecentAwardUnlock.initializeStartupLogoAssets(-1, BufferedSocket.field_g, LoginCredentials.field_d, StartupAudioTiming.field_a);
          BoundedRandomAccessFile.field_d = null;
          PendingBinarySubmission.field_l = null;
          LoginCredentials.field_d = null;
          HighscoreSubmission.checkAppletUsernameParameter(false, (java.applet.Applet) (this));
          fleas.resetFrameTiming((byte) -127);
          MarkerSliderPainter.field_k = 10;
        }
        if (10 == MarkerSliderPainter.field_k) {
          if (CachedArchiveSource.field_y != 0) {
            TextLayout.field_a = GameDataReplySupport.openGameResourceArchive(8192, HighscoreTableRequest.field_s);
          }
          MarkerSliderPainter.field_k = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (MarkerSliderPainter.field_k == 11) {
          if (null != TextLayout.field_a && (!TextLayout.field_a.ensureIndexLoaded((byte) -113) ||
            !TextLayout.field_a.tryLoadAllGroups(-18))) {
            ResizableModalDialog.setStartupProgress(0.0f, WeightedCacheEntry.formatArchiveLoadingProgress(ChatMessage.field_a, AccountServiceResult.field_a, TextLayout.field_a, (byte) 13), true);
            decompiledFrameRemainder0 = false;
          }
          else {
            MarkerSlider.field_Q = true;
            MarkerSliderPainter.field_k = 12;
          }
        }
        if (MarkerSliderPainter.field_k == 12 &&
          !MarkerSlider.field_Q) {
          MarkerSliderPainter.field_k = 13;
        }
        if (MarkerSliderPainter.field_k == 13) {
          var3Lifetime2 = 1;
          if (FullscreenNoticeType.field_c != null) {
            stackIn_134_0 = (!FullscreenNoticeType.field_c.pollArchiveLoadSteps(0)) ? 0 : 1;
            var3Lifetime2 = stackIn_134_0;
            ResizableModalDialog.setStartupProgress(FullscreenNoticeType.field_c.field_k, FullscreenNoticeType.field_c.field_f, true);
          }
          if (var3Lifetime2 != 0) {
            MarkerSliderPainter.field_k = 20;
          }
        }
        if (!param0 &&
          ContextualRuntimeException.field_h) {
          IntrusiveNode.detachCanvasInputListeners((byte) -69, AppletCanvasState.field_e);
          this.recreateGameCanvas(122);
          QuickChatPhraseDefinition.attachCanvasInputListeners(0, AppletCanvasState.field_e);
        }
        if (StandardContentDialog.field_mb[8]) {
          ImageProducerRasterBuffer.queueReflectionCheckReplies((byte) -41);
        }
    }

    private final int attemptReconnect(int param0) {
        int var2;
        String var3;
        if (this.field_i) {
          return -1;
        }
        if (!StripedProgressWidget.shouldPollGameLogin(10)) {
          return -1;
        }
        if (param0 != 5000) {
          var3 = (String) null;
          this.startWithDefaultSize(102, 69, (String) null);
        }
        if (EmailLoginCredentials.field_j) {
          return -1;
        }
        var2 = GuestPlayConfirmationForm.pollLoginHandshake(this.field_s, ArchiveConnectionState.getLoginPasswordText(0), true, GuestProgressText.getAccountServiceIdentifier((byte) -55), this.field_k, -107);
        if (-1 == var2) {
          return -1;
        }
        if (var2 != 0 &&
          var2 != 1) {
          if (!CorrectedClock.field_e) {
            this.showErrorPage(-6469, "reconnect");
          }
          GrowableIntArray.enterConnectionLostState(false);
          BoundedRandomAccessFile.handleGameLoginResult(QuickChatParameterType.field_a, var2, param0 ^ 5115);
          EmailLoginCredentials.field_j = true;
          AccountCreationResultPanel.field_sb = CorrectedClock.correctedCurrentTimeMillis((byte) -53) + 15000L;
          return var2;
        }
        if (11 == HighscoreSubmission.field_t &&
          0 == PendingBinarySubmission.field_j) {
          ClientErrorFormatting.refreshLoginResultDialog((byte) -88);
        }
        return var2;
    }

    private final void initializePacketLengths(int param0) {
        TextLayout.field_b[10] = -1;
        TextLayout.field_b[7] = -1;
        TextLayout.field_b[3] = -1;
        TextLayout.field_b[13] = -1;
        TextLayout.field_b[2] = -2;
        TextLayout.field_b[9] = -1;
        TextLayout.field_b[11] = -1;
        TextLayout.field_b[4] = -1;
        TextLayout.field_b[17] = -1;
        TextLayout.field_b[6] = -2;
        TextLayout.field_b[1] = 16;
        if (param0 <= 52) {
          field_q = (LoginProtocolState) null;
        }
        TextLayout.field_b[18] = 1;
        TextLayout.field_b[8] = -2;
        TextLayout.field_b[12] = -1;
        TextLayout.field_b[5] = -1;
        TextLayout.field_b[16] = -1;
    }

    final void dispatchCommonPacket(int param0) {
        boolean stackIn_30_0 = false;
        int var2;
        ChatMessage var3;
        int var4;
        var4 = fleas.field_A ? 1 : 0;
        var2 = CanvasRasterSupport.field_a;
        if (param0 != -12) {
          this.enableDefaultPacketHandlers(false, -14);
        }
        if (var2 < 64 &&
          StandardContentDialog.field_mb[var2]) {
          if (var2 == 0) {
            return;
          }
          if (var2 == 1) {
            ByteArrayPoolSupport.handleControlRequestAcknowledgement(-45);
          } else {
            if (var2 != 2) {
              if (3 == var2) {
                AwardServiceSupport.handleAwardServiceResponse((byte) -36);
              } else {
                if (var2 == 4) {
                  TerrainBackdropSprites.handleLevelProgressResponse(param0 ^ 120);
                } else {
                  if (5 == var2) {
                    GameDataReplySupport.handleBinarySubmissionResponse(true);
                  } else {
                    if (var2 == 6) {
                      StrongCacheEntry.handleRankingResponsePacket((byte) 117);
                    } else {
                      if (var2 == 7) {
                        this.readSessionCookieUpdate(924);
                      } else {
                        if (8 == var2) {
                          PendingGameDataQuery.readReflectionCheckRequest(AccountRequestState.field_a, -3, SoundEffectPlayback.field_l, ReflectionCheckRequest.field_q);
                        } else {
                          if (16 != var2) {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (13 == var2) {
                                MarkerSliderPainter.handleContactListUpdate(-118);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenUrlPacket((byte) -70);
                                return;
                              }
                              if (var2 == 18) {
                                DelayedInboundPacket.handleLoginFlagClearPacket(-17288);
                                return;
                              }
                              OutgoingPacketState.reportClientError("MGS1: " + AccountCreationStage.formatPacketDiagnostic(true), (Throwable) null, 0);
                              BufferedRandomAccessFile.closeGameSocket(-28354);
                              return;
                            }
                            stackIn_30_0 = (12 == var2);
                            var3 = ChatMessage.readIncomingChatMessage(stackIn_30_0, param0 ^ -113);
                            ClientMusicAndChatSupport.appendUniqueChatMessage(var3, param0 + 12);
                          } else {
                            TextLineMetrics.readPlayerDisplayNameUpdate((byte) 15);
                          }
                        }
                      }
                    }
                  }
                }
              }
            } else {
              ProgressMessageDialog.handleHighscoreResponsePacket(param0 - 24009);
            }
          }
          return;
        }
        OutgoingPacketState.reportClientError("MGS2: " + AccountCreationStage.formatPacketDiagnostic(true), (Throwable) null, 0);
        BufferedRandomAccessFile.closeGameSocket(-28354);
    }

    final void updateLoginFlow(byte param0) {
        int discarded$6 = 0;
        int discarded$7 = 0;
        int var3;
        boolean stackIn_4_1 = false;
        int var2;
        var3 = fleas.field_A ? 1 : 0;
        if (!LevelBackgroundSprites.isClientReadyForGameplay(-118)) {
          if (MarkerSliderPainter.field_k >= 10) {
            if (!LoginMethodCookie.hasStartupLogoFinished(27415)) {
              StripedProgressWidget.advanceStartupLogoTick((byte) 35);
            } else {
              if (0 == HighscoreSubmission.field_t) {
                discarded$6 = this.processAccountUiActions(false, 0, false);
              } else {
                WidgetStyleLayer.pollAccountInterface(0, PendingControlRequestState.field_f);
              }
            }
          }
        } else {
          stackIn_4_1 = (ResourceArchive.field_p != null);
          discarded$7 = this.processAccountUiActions(stackIn_4_1, 0, false);
        }
        var2 = 114 / ((-58 - param0) / 63);
    }

    private final void readSessionCookieUpdate(int param0) {
        if (param0 != 924) {
          field_w = (String) null;
        }
        String var2 = SpriteGeometry.readIncomingPacketString(-15040);
        WeightedCacheEntry.writeAppletSessionCookie(50, var2, BoundedRandomAccessFile.getApplet((byte) -99));
    }

    private final void handleOpenUrlPacket(byte param0) {
        if (param0 != -70) {
          this.field_v = false;
        }
        int var2 = AccountRequestState.field_a.readUnsignedByte(false);
        int var3 = (1 & var2) != 0 ? 1 : 0;
        int var4 = -1 + SoundEffectPlayback.field_l;
        byte[] var5 = new byte[var4];
        AccountRequestState.field_a.readCipheredBytes(111, var4, 0, var5);
        LinkTextPainter.openExternalUrl(BoundedRandomAccessFile.getApplet((byte) -116), param0 ^ 110, Cp1252TextDecoder.decodeCp1252Bytes(0, var5), var3 != 0);
    }

    final void configureOptionalPacketHandlers(boolean param0, boolean param1, boolean param2, boolean param3, int param4) {
        this.enableDefaultPacketHandlers(false, -126);
        if (param1) {
          this.enablePacketOne((byte) -114);
        }
        if (param3) {
          this.enablePacketTwo((byte) -68);
        }
        if (param4 > -24) {
          this.enablePacketTwo((byte) -119);
        }
        if (param2) {
          this.enablePacketFour(91);
        }
        if (param0) {
          this.enablePacketFive(12405);
        }
    }

    private final void readAppletParameters(int param0, int param1, boolean param2, String param3, int param4) {
        boolean stackIn_8_1 = false;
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
        String var10 = null;
        try {
          try {
            if (!this.allowAppletStartup(true)) {
              return;
            }
            this.field_n = this.getCodeBase().getHost();
            var6 = this.field_n.toLowerCase();
            stackIn_8_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_s = stackIn_8_1;
            this.field_u = Integer.parseInt(this.getParameter("gameport1"));
            this.field_p = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_r = Integer.parseInt(var7);
            }
            this.field_l = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_x = Long.parseLong(this.getParameter("instanceid"));
            this.field_o = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_m = Integer.parseInt(var8);
            }
            if (this.field_m >= 5) {
              this.field_m = 0;
            }
            if (param2) {
              return;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_k = Integer.parseInt(var9);
            }
            TrigonometricLookupTables.field_j = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(param4, param1, param0, this.field_l, param3, 32, 3);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            OutgoingPacketState.reportClientError((String) null, (Throwable) ((Object) var6_ref), 0);
            this.showErrorPage(-6469, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_25_0 = var6_ref2;
          stackIn_25_1 = new StringBuilder().append("wb.PA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param4).append(')').toString());
        }
    }

    private final void enablePacketTwo(byte param0) {
        StandardContentDialog.field_mb[2] = true;
        if (param0 > -44) {
          field_y = -117;
        }
    }

    final void initializeFramework(int param0, int param1, int param2, boolean param3, int param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        CachedArchiveSource.field_y = this.field_m;
        ReconnectDialogSupport.selectLocalizedStartupMessages(10, CachedArchiveSource.field_y);
        MusicPatch.configureClientNetwork(22986, param2, CachedArchiveSource.field_y, param3, ReflectionCheckRequest.field_q, this.field_p, this.field_n, this.field_o, this.field_u, 5000, this.field_r, this.field_x, 5000, this.field_l);
        ResourceArchive.initializeArchiveNetworkServices(CachedArchiveSource.field_y, this.field_r, 8737, param2, this.field_u, this.field_n, this.field_p, this.field_l, ReflectionCheckRequest.field_q);
        BeveledMenuButton.initializePunctuationKeyMappings((byte) 32);
        StandardContentDialog.field_pb = ArchiveLoadProgress.createMouseWheelInput(-21814);
        QuickChatPhraseDefinition.attachCanvasInputListeners(0, AppletCanvasState.field_e);
        DialogMessagePane.field_M = param5;
        HighscoreTableRequest.field_s = param1;
        TooltipState.field_a = param0;
        if (param6 != 8) {
          field_w = (String) null;
        }
        AwardListRequests.field_d = param4;
        IntrusiveNode.field_f = param7;
        this.initializePacketLengths(90);
        AwardListRequest.clearStaticReferences(true);
    }

    private final void enablePacketOne(byte param0) {
        if (param0 >= -55) {
          this.field_r = 94;
        }
        StandardContentDialog.field_mb[1] = true;
    }

    final int reconnectAndResendRequests(boolean param0) {
        int var2;
        if (param0) {
          return -52;
        }
        var2 = this.attemptReconnect(5000);
        if (0 == var2 ||
          var2 == 1) {
          if (StandardContentDialog.field_mb[1]) {
            LevelSelectionList.resendPendingControlRequests(2, (byte) 110);
          }
          if (StandardContentDialog.field_mb[2]) {
            GameAudioResources.resendPendingHighscoreRequests(3, 0);
          }
          if (StandardContentDialog.field_mb[3]) {
            LoginPacketSupport.resendPendingAchievementUnlocks(-29250, 4);
          }
          if (StandardContentDialog.field_mb[4]) {
            BufferedSocket.resendPendingLevelProgressRequests(5, -1115925337);
          }
          if (StandardContentDialog.field_mb[5]) {
            Cp1252BufferSupport.resendPendingBinarySubmissions(-68, 6);
          }
          if (StandardContentDialog.field_mb[6]) {
            LabeledWidgetContainer.resendPendingRankingRequests(7, 960240129);
          }
          if (StandardContentDialog.field_mb[8]) {
            FleaHorizontalMotionState.initializeReflectionCheckQueue(119);
          }
        }
        return var2;
    }

    private final void enablePacketFour(int param0) {
        int var2 = -17 / ((param0 + 78) / 43);
        StandardContentDialog.field_mb[4] = true;
    }

    private final void enableDefaultPacketHandlers(boolean param0, int param1) {
        StandardContentDialog.field_mb[3] = true;
        if (param1 > -52) {
          return;
        }
        StandardContentDialog.field_mb[18] = true;
        StandardContentDialog.field_mb[8] = param0;
        StandardContentDialog.field_mb[7] = true;
        StandardContentDialog.field_mb[17] = true;
        StandardContentDialog.field_mb[16] = true;
        StandardContentDialog.field_mb[0] = true;
    }

    private final int processAccountUiActions(boolean param0, int param1, boolean param2) {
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
          var8 = fleas.field_A ? 1 : 0;
          var4 = GzipDecompressor.pollGuestAccountDialog(param0, CachedArchiveSource.field_y, 10, PendingControlRequestState.field_f);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = TrigonometricLookupTables.pollAccountDetailsValidation(AppletCanvasState.createSessionHandshakeValue(-125), param1 ^ 0, FullscreenNoticeType.createAccountNameHandshakeValue(64));
            if (var5_int != -1) {
              NetworkArchiveRequest.handleAccountValidationReply(QuickChatParameterType.field_a, var5_int, false, ArchiveLoadStep.field_e);
              ArchiveLoadStep.field_e = null;
              QuickChatParameterType.field_a = null;
            }
            var11 = FireworkEmitter.takeAccountNameCheckResult(true);
            if (var11 != null) {
              SpriteGeometry.completeAccountNameCheck(var11.booleanValue(), 105);
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = RichTextLayout.pollAccountCreation(this.field_k, PlayerDisplayNameState.getAccountCreationAge(param1 ^ 14638), ArchiveConnectionState.getLoginPasswordText(0), RetainedLoginText.getRetainedLoginText((byte) -8), (byte) -116, GuestProgressText.getAccountServiceIdentifier((byte) -55), LoginCredentialType.getAccountCreationCheckboxValue(param1 - 2477));
            if (-1 != var5_intLifetime1) {
              HuffmanDecoder.completeAccountCreationRequest(false, ArchiveLoadStep.field_e, var5_intLifetime1, QuickChatParameterType.field_a);
              ArchiveLoadStep.field_e = null;
              QuickChatParameterType.field_a = null;
            }
          }
          if (var4 == 3) {
            if (PendingBinarySubmission.field_j != -1 &&
              0 != PendingBinarySubmission.field_j) {
              PendingBinarySubmission.field_j = -1;
              PendingControlRequest.resetArchiveConnectionFailureCounters(0);
            }
            if (param2) {
              EmailLoginCredentials.field_j = false;
            } else {
              var5_intLifetime2 = GuestPlayConfirmationForm.pollLoginHandshake(this.field_s, ArchiveConnectionState.getLoginPasswordText(0), false, GuestProgressText.getAccountServiceIdentifier((byte) -55), this.field_k, -99);
              if (var5_intLifetime2 != -1) {
                if (0 != var5_intLifetime2) {
                  BoundedRandomAccessFile.handleGameLoginResult(QuickChatParameterType.field_a, var5_intLifetime2, 110);
                  QuickChatParameterType.field_a = null;
                } else {
                  ArchiveLoadProgress.field_c = QuickChatPhraseDefinition.field_w;
                  ClientErrorFormatting.refreshLoginResultDialog((byte) -88);
                  PcmResampler.field_f = false;
                  HighscoreSubmission.field_t = 10;
                }
              }
            }
          }
          if (var4 == 4) {
            if (!ViewportSizingController.field_m) {
              HighscoreSubmission.field_t = 10;
              PcmResampler.field_f = true;
            } else {
              AchievementUnlockRequest.clearSessionCookieAndReload((byte) -38, BoundedRandomAccessFile.getApplet((byte) -113));
            }
          }
          if (var4 == 5) {
            DisplayMode.openQuitPage(BoundedRandomAccessFile.getApplet((byte) -99), -60);
          }
          if (param1 != 0) {
            NetworkGameClient.clearAppletClientStaticReferences(-102);
          }
          if (var4 == 6 &&
            IncomingPacketSupport.field_c) {
            HighscoreSubmission.field_t = 10;
          }
          if (var4 == 7) {
            DelayedInboundPacket.openServerListPage(BoundedRandomAccessFile.getApplet((byte) -105), 7152);
          }
          if (8 == var4) {
            AchievementUnlockRequest.clearSessionCookieAndReload((byte) -38, BoundedRandomAccessFile.getApplet((byte) -94));
          }
          if (var4 == 9) {
            PendingControlRequestState.openSupportPage(-75, BoundedRandomAccessFile.getApplet((byte) -106));
          }
          if (var4 == 10) {
            OutgoingPacketState.field_b.writeCipheredByte(8, 17);
          }
          if (11 == var4) {
            TooltipState.reloadAppletPage(BoundedRandomAccessFile.getApplet((byte) -88), 10245);
          }
          if (12 == var4) {
            FleaPositionState.openAppletRelativeUrl(DiskArchiveRequest.getPendingLegalPagePath(-114), BoundedRandomAccessFile.getApplet((byte) -56), 0);
          }
          if (var4 == 13) {
            try {
              if (IntrusiveNode.field_g == null) {
                IntrusiveNode.field_g = new AsyncUrlDownload(ReflectionCheckRequest.field_q, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (IntrusiveNode.field_g.pollDownloadCompletion((byte) 79)) {
                var12 = IntrusiveNode.field_g.getDownloadedResponse(param1 + 86);
                if (var12 != null) {
                  var7 = Cp1252BufferSupport.decodeCp1252String(var12.position, 0, var12.payload, 0);
                  ArchiveNetworkClient.discardCountryListResponse(61, var7);
                } else {
                  var9 = (String) null;
                  ArchiveNetworkClient.discardCountryListResponse(61, (String) null);
                }
                IntrusiveNode.field_g = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              OutgoingPacketState.reportClientError("S1", (Throwable) ((Object) var5), 0);
              var10 = (String) null;
              ArchiveNetworkClient.discardCountryListResponse(61, (String) null);
              IntrusiveNode.field_g = null;
            }
          }
          if (var4 == 15) {
            HighscoreSubmission.field_t = 10;
          }
          if (16 == var4) {
            return 1;
          }
          if (var4 != 17) {
            return 0;
          }
          return 2;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void enablePacketFive(int param0) {
        if (param0 != 12405) {
          this.field_s = false;
        }
        StandardContentDialog.field_mb[5] = true;
    }

    final int pollAccountUiActions(byte param0, boolean param1) {
        if (param0 > -53) {
          return -128;
        }
        return this.processAccountUiActions(param1, 0, true);
    }

    public static void clearAppletClientStaticReferences(int param0) {
        field_q = null;
        field_t = (byte[][]) null;
        field_w = null;
        if (param0 != -1) {
          NetworkGameClient.drawFlatShadedTriangle(-80, -9, 33, (byte) 20, 49, 5, 89, -70);
        }
    }

    final static void drawFlatShadedTriangle(int param0, int param1, int param2, byte param3, int param4, int param5, int param6, int param7) {
        int var9;
        var9 = fleas.field_A ? 1 : 0;
        if (param3 != -39) {
          NetworkGameClient.drawFlatShadedTriangle(-108, 18, 34, (byte) -127, -110, -18, 7, 121);
        }
        if (param5 >= param1) {
          if (param5 < param2) {
            BoundedRandomAccessFile.rasterizeHalfBlendTriangle(param7, param1, SoftwareRasterizer.field_a, param0, param5, param4, param6, param2, (byte) -115);
          } else {
            if (param2 > param1) {
              BoundedRandomAccessFile.rasterizeHalfBlendTriangle(param7, param1, SoftwareRasterizer.field_a, param6, param2, param4, param0, param5, (byte) -115);
            } else {
              BoundedRandomAccessFile.rasterizeHalfBlendTriangle(param0, param2, SoftwareRasterizer.field_a, param6, param1, param4, param7, param5, (byte) -115);
            }
          }
        } else {
          if (param2 <= param1) {
            if (param2 <= param5) {
              BoundedRandomAccessFile.rasterizeHalfBlendTriangle(param0, param2, SoftwareRasterizer.field_a, param7, param5, param4, param6, param1, (byte) -115);
            } else {
              BoundedRandomAccessFile.rasterizeHalfBlendTriangle(param6, param5, SoftwareRasterizer.field_a, param7, param2, param4, param0, param1, (byte) -115);
            }
          } else {
            BoundedRandomAccessFile.rasterizeHalfBlendTriangle(param6, param5, SoftwareRasterizer.field_a, param0, param1, param4, param7, param2, (byte) -115);
          }
        }
    }

    protected NetworkGameClient() {
    }

    static {
        field_y = 10;
        field_q = new LoginProtocolState();
        field_w = "OVER <%0>";
    }
}
