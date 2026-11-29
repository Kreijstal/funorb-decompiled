/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SessionGameApplet extends GameApplet {
    private long field_v;
    private int field_u;
    private int field_n;
    static int field_l;
    static ResourceArchive field_y;
    String field_q;
    private int field_w;
    private int field_s;
    private static AsyncUrlDownload field_m;
    private boolean field_r;
    private boolean field_t;
    private int field_o;
    private int field_p;
    private boolean field_x;

    final void dispatchCommonPacket(int param0) {
        boolean stackIn_28_0 = false;
        int var2;
        GameSessionSummary var3;
        int var4;
        var4 = Transmogrify.field_A ? 1 : 0;
        if (param0 > -70) {
          return;
        }
        var2 = DebouncedFieldValidator.field_e;
        if (var2 < 64 &&
          RasterClipAndTutorialResources.field_e[var2]) {
          if (var2 == 0) {
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              MenuTheme.handleLeaderboardResponsePacket(16);
            } else {
              if (var2 == 3) {
                MidiPcmStream.handleAchievementServiceReply(false);
              } else {
                if (var2 == 4) {
                  PendingAchievementSubmission.handleAchievementServiceResponse(1);
                } else {
                  if (var2 != 5) {
                    if (var2 == 6) {
                      GameScenarioRepository.handleLeaderboardRankingPacket((byte) 116);
                    } else {
                      if (var2 != 7) {
                        if (8 != var2) {
                          if (var2 != 16) {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                ProxySocketConnector.handleContactUpdatePacket((byte) -7);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenUrlPacket((byte) 98);
                                return;
                              }
                              if (var2 == 18) {
                                EditableTextField.handleSessionFlagResetPacket(82);
                                return;
                              }
                              ClientErrorReporter.reportClientError((Throwable) null, -110, "MGS1: " + ProgressMessageDialog.formatGamePacketDiagnostics(48));
                              NamedSpriteLoader.closeGameConnection(1);
                              return;
                            }
                            stackIn_28_0 = (var2 == 12);
                            var3 = GameSessionPacketDecoder.decodeGameSessionPacket(stackIn_28_0, (byte) 9);
                            RichTextLayout.addRecentSessionIfAbsent(var3, 16);
                          } else {
                            OverlayTextAndClientControls.applyPlayerNamePacket((byte) 98);
                          }
                        } else {
                          TileLayoutAndRequestSupport.queueReflectionCheckPacket(DisplayNameAndMenuLayout.field_a, ClientClockAndArchiveSupport.field_b, -22635, WordLanguage.field_l);
                        }
                      } else {
                        this.readSessionCookieUpdate((byte) -125);
                      }
                    }
                  } else {
                    SecondaryNodeDequeIterator.handleQueuedServiceAcknowledgement(4);
                  }
                }
              }
            }
          } else {
            QueuedPayloadRequest.handleServiceRequestAcknowledgement(0);
          }
          return;
        }
        ClientErrorReporter.reportClientError((Throwable) null, 73, "MGS2: " + ProgressMessageDialog.formatGamePacketDiagnostics(48));
        NamedSpriteLoader.closeGameConnection(1);
        return;
    }

    private final int attemptReconnect(byte param0) {
        int var2;
        if (this.field_j) {
          return -1;
        }
        if (!ValidatedTextField.canAttemptAutomaticReconnect(false)) {
          return -1;
        }
        if (CheckboxRenderer.field_p) {
          return -1;
        }
        var2 = GameScenarioRepository.advanceGameLoginHandshake(this.field_n, 56, CountdownAndDialogAssets.getPendingLoginSecret((byte) 102), this.field_x, true, DiskCacheWorker.getAccountLoginStatusMessage(param0 ^ -73));
        if (var2 == -1) {
          return -1;
        }
        if (var2 != 0 &&
          1 != var2) {
          if (!AccountRequestState.field_b) {
            this.showErrorPage((byte) -95, "reconnect");
          }
          AccountAndLoadingPrompts.refreshLoginScreenState(-11);
          AppletSessionCookieWriter.showLoginFailure(var2, -89, Transmogrify.field_B);
          CheckboxRenderer.field_p = true;
          QuickChatAndAccountPrompts.field_b = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) + 15000L;
          if (param0 == 54) {
            return var2;
          }
          return -107;
        }
        if (AlphaWidgetContainer.field_y == 11 &&
          LoginPacketAndOverlayResources.field_a == 0) {
          BoundedRandomAccessFile.showPostLoginMessage(-4690);
        }
        return var2;
    }

    final void updateLoginFlow(boolean param0) {
        int discarded$6 = 0;
        int discarded$7 = 0;
        int var3;
        int stackIn_5_1 = 0;
        boolean stackIn_6_2 = false;
        var3 = Transmogrify.field_A ? 1 : 0;
        if (param0) {
          this.updateLoginFlow(false);
        }
        if (!DialRenderer.isGameViewReady(-47)) {
          if (ResizableModalDialog.field_L >= 10) {
            if (!StatefulWidgetStyle.isStartupLogoAnimationFinished(true)) {
              StartupLogoAndLoginPreferences.advanceStartupLogoFrame((byte) 94);
            } else {
              if (AlphaWidgetContainer.field_y == 0) {
                discarded$6 = this.processAccountUiActions(2625, false, false);
              } else {
                BufferedSocket.pollAccountDialogInput(true, StartupLogoRenderer.field_a);
              }
            }
          }
        } else {
          stackIn_5_1 = 2625;
          stackIn_6_2 = (StartupLogoCompositor.field_c != null);
          discarded$7 = this.processAccountUiActions(stackIn_5_1, stackIn_6_2, false);
        }
    }

    final void initializeFramework(int param0, int param1, int param2, int param3, int param4, int param5, boolean param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        NodeHashTableIterator.field_f = this.field_o;
        QueuedServiceRequest.selectLocalizedStartupMessages(1856642, NodeHashTableIterator.field_f);
        TextLineMetrics.initializeGameConnectionState(this.field_p, 5000, this.field_u, this.field_v, ClientClockAndArchiveSupport.field_b, this.field_w, 5000, this.field_r, param2, this.field_q, param6, 64, NodeHashTableIterator.field_f, this.field_s);
        TextFieldValidator.initializeArchiveLoadingServices(this.field_s, this.field_u, 50, this.field_q, param2, this.field_w, this.field_p, NodeHashTableIterator.field_f, ClientClockAndArchiveSupport.field_b);
        DialWidget.mapPunctuationKeys((byte) -42);
        StartupLogoAndLoginPreferences.field_a = MusicPatchEnvelope.createMouseWheelInput(1);
        RasterBuffer.attachCanvasInputListeners(AchievementNotice.field_k, 13861);
        StartupMenuSupport.field_a = param4;
        SoundPlaybackAndDrawingState.field_a = param5;
        ArchiveNetworkClient.field_q = param3;
        EmailValidationError.field_d = param0;
        BoundedRandomAccessFile.field_d = param7;
        this.initializePacketLengths(true);
        StandardContentDialog.setStartupFeatureMask(param1 ^ param1);
    }

    final void startWithDefaultSize(String param0, boolean param1, int param2) {
        try {
          if (param1) {
            this.field_x = true;
          }
          this.readAppletParameters(480, param2, 640, param0, -19492);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ig.BA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void enableDefaultPacketHandlers(int param0, boolean param1) {
        RasterClipAndTutorialResources.field_e[17] = true;
        if (param0 <= 27) {
          String var4 = (String) null;
          this.startWithDefaultSize((String) null, true, -8);
        }
        RasterClipAndTutorialResources.field_e[8] = param1;
        RasterClipAndTutorialResources.field_e[16] = true;
        RasterClipAndTutorialResources.field_e[7] = true;
        RasterClipAndTutorialResources.field_e[3] = true;
        RasterClipAndTutorialResources.field_e[0] = true;
        RasterClipAndTutorialResources.field_e[18] = true;
    }

    final static boolean canParseIntInRadix(int param0, boolean param1, boolean param2, CharSequence param3) {
        int var8 = 0;
        int stackIn_37_0 = 0;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = Transmogrify.field_A ? 1 : 0;
        try {
          if (2 <= param0 &&
            param0 <= 36) {
            var4_int = 0;
            var5 = param1 ? 1 : 0;
            var6 = 0;
            var7 = param3.length();
            for (var8 = 0; var8 < var7; var8++) {
              boolean decompiledFrameRemainder0 = true;
              var9 = param3.charAt(var8);
              if ((var8 == 0) &&
                (45 == var9)) {
                var4_int = 1;
                decompiledFrameRemainder0 = false;
              }
              if ((decompiledFrameRemainder0) && (var8 != 0 || (43 != var9 ||
                !param2))) {
                if (var9 >= 48 &&
                  57 >= var9) {
                  var9 -= 48;
                } else if (65 <= var9 &&
                  var9 <= 90) {
                  var9 -= 55;
                } else if (var9 >= 97 &&
                  var9 <= 122) {
                  var9 -= 87;
                } else {
                  return false;
                }
                if (param0 <= var9) {
                  return false;
                }
                if (var4_int != 0) {
                  var9 = -var9;
                }
                var10 = var9 + var6 * param0;
                if (var6 != var10 / param0) {
                  return false;
                }
                var5 = 1;
                var6 = var10;
              }
            }
            stackIn_37_0 = var5;
            return stackIn_37_0 != 0;
          }
          throw new IllegalArgumentException("" + param0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_40_0 = var4;
          stackIn_40_1 = new StringBuilder().append("ig.TA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(')').toString());
        }
    }

    private final void enablePacketTwo(byte param0) {
        if (param0 != 59) {
          return;
        }
        RasterClipAndTutorialResources.field_e[2] = true;
    }

    final int reconnectAndResendRequests(byte param0) {
        int discarded$1 = 0;
        int var2;
        if (param0 != 102) {
          discarded$1 = this.attemptReconnect((byte) -124);
        }
        var2 = this.attemptReconnect((byte) 54);
        if (var2 == 0 ||
          var2 == 1) {
          if (RasterClipAndTutorialResources.field_e[1]) {
            SoundCache.resendQueuedServiceRequests(false, 2);
          }
          if (RasterClipAndTutorialResources.field_e[2]) {
            DynamicTextParameterType.resendQueuedScoreRequests(3, false);
          }
          if (RasterClipAndTutorialResources.field_e[3]) {
            ImageProducerRasterBuffer.resendQueuedAchievementRequests((byte) -98, 4);
          }
          if (RasterClipAndTutorialResources.field_e[4]) {
            GameSubmissionSupport.flushPendingGameSubmissions(false, 5);
          }
          if (RasterClipAndTutorialResources.field_e[5]) {
            TileLayoutAndRequestSupport.resendPendingGameRequests(-44, 6);
          }
          if (RasterClipAndTutorialResources.field_e[6]) {
            GamePacketSupport.resendLeaderboardQueries(7, (byte) -124);
          }
          if (RasterClipAndTutorialResources.field_e[8]) {
            ValidationStatusWidget.resetReflectionCheckQueue(-74);
          }
        }
        return var2;
    }

    private final void readAppletParameters(int param0, int param1, int param2, String param3, int param4) {
        boolean stackIn_7_1 = false;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        Throwable decompiledCaughtException = null;
        String var6 = null;
        Exception var6_ref = null;
        RuntimeException var6_ref2 = null;
        String var7 = null;
        String var8 = null;
        String var9 = null;
        try {
          try {
            if (!this.allowAppletStartup((byte) 125)) {
              return;
            }
            this.field_q = this.getCodeBase().getHost();
            var6 = this.field_q.toLowerCase();
            stackIn_7_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_x = stackIn_7_1;
            this.field_s = Integer.parseInt(this.getParameter("gameport1"));
            this.field_p = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_u = Integer.parseInt(var7);
            }
            this.field_w = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_v = Long.parseLong(this.getParameter("instanceid"));
            this.field_r = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_o = Integer.parseInt(var8);
            }
            if (this.field_o >= 5) {
              this.field_o = 0;
            }
            if (param4 != -19492) {
              this.field_p = 33;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_n = Integer.parseInt(var9);
            }
            ProxySocketConnector.field_h = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet((byte) 79, param0, param3, this.field_w, param1, 32, param2);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            ClientErrorReporter.reportClientError((Throwable) ((Object) var6_ref), param4 + 19370, (String) null);
            this.showErrorPage((byte) -123, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_24_0 = var6_ref2;
          stackIn_24_1 = new StringBuilder().append("ig.OA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param4).append(')').toString());
        }
    }

    private final void enablePacketFive(int param0) {
        if (param0 != -15038) {
          this.enableDefaultPacketHandlers(-59, false);
        }
        RasterClipAndTutorialResources.field_e[5] = true;
    }

    final void serviceFramework(int param0, boolean param1) {
        int stackIn_24_0 = 0;
        int stackIn_103_0 = 0;
        boolean stackIn_104_1 = false;
        String stackIn_106_2 = null;
        boolean stackIn_107_3;
        int stackIn_138_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = Transmogrify.field_A ? 1 : 0;
        if (GameMenuScreen.field_b != null) {
          if (null == StartupLogoCompositor.field_c) {
            var6 = DelegatingCanvas.getActiveFrameOrAppletContainer(param0 - 28270);
            var4 = var6.getSize();
            GameMenuScreen.field_b.setRequestedSize(var4.height, var4.width, 123);
          }
          GameMenuScreen.field_b.updateViewport(0);
        }
        MenuPageLayouts.applyQueuedKeyChanges(true);
        IterableNodeHashTable.snapshotPointerInputForFrame((byte) 126);
        if (param0 != 10017) {
          this.field_p = -31;
        }
        if (!StartupMenuSupport.shouldKeepAccountMenuOpen(70) &&
          11 != AlphaWidgetContainer.field_y) {
          NanoFrameTimer.processModalInputAndFocus(param0 ^ 10019);
        }
        if (null != StartupLogoAndLoginPreferences.field_a) {
          StartupLogoRenderer.field_a = StartupLogoAndLoginPreferences.field_a.pollRotation(-126);
        }
        if (ClientAppletAndStartupResources.isFullscreenStatusSessionConnected(true)) {
          var3 = 1200 * CheckboxRenderer.getTargetFramesPerSecond(-70);
          if (this.field_t ||
            !(ConnectionErrorAndDialogLayout.getKeyboardIdleTicks((byte) -20) <= var3) &&
            !(var3 >= UiWidget.getLoginWaitTicks(param0 ^ -30510))) {
            this.field_t = false;
            NamedSpriteLoader.closeGameConnection(1);
            AccountAndLoadingPrompts.refreshLoginScreenState(-11);
            AppletSessionCookieWriter.showLoginFailure(2, 88, IndexedSpriteState.field_a);
            IndexedSpriteState.clearDeclaredStaticReferences(true);
            CheckboxRenderer.field_p = true;
            QuickChatAndAccountPrompts.field_b = 15000L + ClientClockAndArchiveSupport.correctedCurrentTimeMillis(param0 - 10017);
          }
        }
        if (LoginPacketAndOverlayResources.field_a == -1 ||
          LoginPacketAndOverlayResources.field_a == 0) {
          stackIn_24_0 = (-1 != LoginPacketAndOverlayResources.field_a) ? 0 : 1;
          var3Lifetime1 = stackIn_24_0;
          LoginPacketAndOverlayResources.field_a = WhirlpoolHasher.pollArchiveStartupStatus((byte) -6);
          if (var3Lifetime1 != 0 &&
            LoginPacketAndOverlayResources.field_a == 0 &&
            AlphaWidgetContainer.field_y == 11 &&
            !ValidatedTextField.canAttemptAutomaticReconnect(false)) {
            BoundedRandomAccessFile.showPostLoginMessage(-4690);
          }
          if (LoginPacketAndOverlayResources.field_a != -1 &&
            LoginPacketAndOverlayResources.field_a != 0) {
            QuickChatAndAccountPrompts.field_b = 15000L + ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
          }
        }
        if (LoginPacketAndOverlayResources.field_a != -1 &&
          LoginPacketAndOverlayResources.field_a != 0) {
          if (ResizableModalDialog.field_L >= 10) {
            if (10 <= AlphaWidgetContainer.field_y) {
              AccountAndLoadingPrompts.refreshLoginScreenState(-11);
              if (3 == LoginPacketAndOverlayResources.field_a) {
                AppletSessionCookieWriter.showLoginFailure(256, -102, OverlayTextAndClientControls.field_e);
              } else {
                if (LoginPacketAndOverlayResources.field_a == 4) {
                  AppletSessionCookieWriter.showLoginFailure(256, 39, ConnectionErrorAndDialogLayout.field_b);
                } else {
                  if (2 != LoginPacketAndOverlayResources.field_a) {
                    if (5 != LoginPacketAndOverlayResources.field_a) {
                      AppletSessionCookieWriter.showLoginFailure(256, -89, BitPacketBuffer.field_o);
                    } else {
                      AppletSessionCookieWriter.showLoginFailure(5, -115, LeaderboardPlayerEntry.field_g);
                    }
                  } else {
                    AppletSessionCookieWriter.showLoginFailure(256, param0 - 10103, StartupLogoCompositor.field_b);
                  }
                }
              }
              CheckboxRenderer.field_p = true;
            }
          } else {
            if (3 != LoginPacketAndOverlayResources.field_a) {
              if (LoginPacketAndOverlayResources.field_a == 4) {
                this.showErrorPage((byte) -122, "js5io");
              } else {
                if (2 != LoginPacketAndOverlayResources.field_a) {
                  if (5 == LoginPacketAndOverlayResources.field_a) {
                    this.showErrorPage((byte) -117, "outofdate");
                  } else {
                    this.showErrorPage((byte) -102, "js5connect");
                  }
                } else {
                  this.showErrorPage((byte) -100, "js5connect_full");
                }
              }
            } else {
              this.showErrorPage((byte) -127, "js5crc");
            }
          }
        }
        if ((LoginPacketAndOverlayResources.field_a != -1 &&
          0 != LoginPacketAndOverlayResources.field_a ||
          ValidatedTextField.canAttemptAutomaticReconnect(false)) &&
          ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) >= QuickChatAndAccountPrompts.field_b) {
          CheckboxRenderer.field_p = false;
          if (-1 != LoginPacketAndOverlayResources.field_a &&
            0 != LoginPacketAndOverlayResources.field_a) {
            LoginPacketAndOverlayResources.field_a = -1;
            DequeWidgetContainer.resetArchiveConnectionFailureCounters(0);
          }
        }
        if (LoginPacketAndOverlayResources.field_a == 0 &&
          !ValidatedTextField.canAttemptAutomaticReconnect(false)) {
          DropTargetWidgetContainer.field_A = false;
        }
        if (0 == ResizableModalDialog.field_L &&
          LetterTile.isMasterIndexReady(31)) {
          ResizableModalDialog.field_L = 1;
        }
        if (ResizableModalDialog.field_L == 1) {
          if (NodeHashTableIterator.field_f != 0) {
            LoginFieldValue.field_a = MatchingFieldValidator.openGameArchive((byte) -82, ArchiveNetworkClient.field_q);
          }
          RasterBuffer.field_c = SocketConnector.openStartupArchive(true, (byte) 77, 1, SoundPlaybackAndDrawingState.field_a, false);
          CheckboxRenderer.field_e = SocketConnector.openStartupArchive(true, (byte) 77, 1, EmailValidationError.field_d, false);
          DelayedPcmStream.field_n = SocketConnector.openStartupArchive(true, (byte) 77, 1, StartupMenuSupport.field_a, false);
          AccountNameAvailabilityValidator.field_k = RasterBuffer.field_c;
          ResizableModalDialog.field_L = 2;
          field_y = CheckboxRenderer.field_e;
        }
        if (2 == ResizableModalDialog.field_L) {
          if (null != LoginFieldValue.field_a &&
            LoginFieldValue.field_a.ensureIndexLoaded((byte) -117)) {
            if (LoginFieldValue.field_a.hasGroupName((byte) -120, "")) {
              if (LoginFieldValue.field_a.tryLoadGroupByName((byte) 117, "")) {
                ContextualRuntimeException.loadSharedInterfaceText(7, LoginFieldValue.field_a);
                LoginFieldValue.field_a = null;
                ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
              }
            } else {
              LoginFieldValue.field_a = null;
            }
          }
          if (null == LoginFieldValue.field_a) {
            ResizableModalDialog.field_L = 3;
          }
        }
        if (ResizableModalDialog.field_L == 3 &&
          StartupUiAssetGate.areStartupUiAssetsReady(DelayedPcmStream.field_n, true, RasterBuffer.field_c, CheckboxRenderer.field_e) &&
          GzipDecompressor.tryLoadStartupArchiveGroups(DelayedPcmStream.field_n, (byte) -109)) {
          BufferedSocket.clearCachedAccountImages(0);
          AccountRegistrationPanel.clearStaticReferences(121);
          PasswordValidator.field_n = false;
          ViewportSizingController.field_n = TileRack.field_a;
          QueuedServiceRequest.initializeStartupInterface(DelayedPcmStream.field_n, CheckboxRenderer.field_e, RasterBuffer.field_c, MidiNoteMask.field_g, (byte) 122);
          if (BoundedRandomAccessFile.field_b ||
            null != AccountInputAndLoginState.field_h) {
            stackIn_103_0 = 5;
            stackIn_104_1 = !(BoundedRandomAccessFile.field_b);
            stackIn_106_2 = AccountInputAndLoginState.field_h;
            stackIn_107_3 = !(BoundedRandomAccessFile.field_b);
            FrameTimer.rebuildAccountLoginDialog(stackIn_103_0, stackIn_104_1, stackIn_106_2, stackIn_107_3);
          }
          if (ProxySocketConnector.field_h) {
            StartupResourceLoader.showPostLoginDialogWithAction(4);
          }
          if (null == WeightedLruCache.field_d) {
            WeightedLruCache.field_d = LoginMethod.getSoundEffectMixer((byte) 91);
            SocketArchiveNetworkClient.field_u = LoginFieldValue.getAudioBufferDurationMillis(param0 ^ 10017);
          }
          WordDictionary.initializeStartupLogo(WeightedLruCache.field_d, SocketArchiveNetworkClient.field_u, 22313, DelayedPcmStream.field_n);
          CheckboxRenderer.field_e = null;
          RasterBuffer.field_c = null;
          DelayedPcmStream.field_n = null;
          QueuedPayloadRequest.checkAppletUsernameParameter((java.applet.Applet) (this), (byte) -112);
          ArchiveIndex.resetFrameTimingAndInputHistory(-6491);
          ResizableModalDialog.field_L = 10;
        }
        if (10 == ResizableModalDialog.field_L) {
          if (NodeHashTableIterator.field_f != 0) {
            LoginCredentialType.field_d = MatchingFieldValidator.openGameArchive((byte) -82, BoundedRandomAccessFile.field_d);
          }
          ResizableModalDialog.field_L = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (ResizableModalDialog.field_L == 11) {
          if (null != LoginCredentialType.field_d && (!LoginCredentialType.field_d.ensureIndexLoaded((byte) -122) ||
            !LoginCredentialType.field_d.tryLoadAllGroups(32031))) {
            LoadingProgressState.setLoadingProgress((byte) -122, 0.0f, StartupLogoAndArchiveText.getArchiveLoadingText(ByteStorage.field_c, SoundPlaybackNode.field_h, LoginCredentialType.field_d, true));
            decompiledFrameRemainder0 = false;
          }
          else {
            ResizableModalDialog.field_L = 12;
            IntrusiveNode.field_a = true;
          }
        }
        if (12 == ResizableModalDialog.field_L &&
          !IntrusiveNode.field_a) {
          ResizableModalDialog.field_L = 13;
        }
        if (13 == ResizableModalDialog.field_L) {
          var3Lifetime2 = 1;
          if (null != LoginMethod.field_c) {
            stackIn_138_0 = (!LoginMethod.field_c.pollResourceLoading(param0 ^ 10020)) ? 0 : 1;
            var3Lifetime2 = stackIn_138_0;
            LoadingProgressState.setLoadingProgress((byte) -125, LoginMethod.field_c.field_c, LoginMethod.field_c.field_a);
          }
          if (var3Lifetime2 != 0) {
            ResizableModalDialog.field_L = 20;
          }
        }
        if (!param1 &&
          TintedButtonSprites.field_c) {
          AchievementNotice.detachCanvasInputListeners(AchievementNotice.field_k, (byte) 111);
          this.recreateGameCanvas(false);
          RasterBuffer.attachCanvasInputListeners(AchievementNotice.field_k, param0 + 3844);
        }
        if (RasterClipAndTutorialResources.field_e[8]) {
          Transmogrify.queueReflectionCheckReplies(param0 ^ 10050);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_y = null;
        field_m = null;
        int var1 = -128 % ((param0 - 21) / 35);
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 < 73) {
          this.pollAccountUiActions(false, -89);
        }
        return this.processAccountUiActions(2625, param0, true);
    }

    private final void enablePacketOne(int param0) {
        RasterClipAndTutorialResources.field_e[1] = true;
        if (param0 != -21646) {
          this.pollAccountUiActions(true, -82);
        }
    }

    private final int processAccountUiActions(int param0, boolean param1, boolean param2) {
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
          var8 = Transmogrify.field_A ? 1 : 0;
          var4 = TintedButtonSprites.pollLoginDialogAction(NodeHashTableIterator.field_f, param1, StartupLogoRenderer.field_a, true);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = ConfirmedEmailAvailabilityValidator.advanceLoginExchangeForCredentials(CachedArchiveSource.getStoredLoginFieldValue(70), ReflectionCheckRequest.createCurrentLoginFieldValue(-45), (byte) -113);
            if (var5_int != -1) {
              PendingServiceAcknowledgement.handleAccountCreationResult(DialWidget.field_F, (byte) 89, Transmogrify.field_B, var5_int);
              Transmogrify.field_B = null;
              DialWidget.field_F = null;
            }
            var11 = RichTextWidget.takePendingServerBooleanResult(true);
            if (var11 != null) {
              DisplayNameValidationCallback.applyNameValidationResult(var11.booleanValue(), -24522);
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = ProxySocketConnector.advanceAccountLogin(this.field_n, RichTextWidget.getLoginNameForDialog(44), CountdownAndDialogAssets.getPendingLoginSecret((byte) 102), 2, DialogTransitionState.getLoginAccountAge((byte) -124), ArchiveIndex.isRegistrationEmailOptInEnabled(param0 ^ 2616), DiskCacheWorker.getAccountLoginStatusMessage(76));
            if (var5_intLifetime1 != -1) {
              ArchiveIndex.handleAccountServiceResponse(var5_intLifetime1, (byte) 33, Transmogrify.field_B, DialWidget.field_F);
              Transmogrify.field_B = null;
              DialWidget.field_F = null;
            }
          }
          if (3 == var4) {
            if (LoginPacketAndOverlayResources.field_a != -1 &&
              LoginPacketAndOverlayResources.field_a != 0) {
              LoginPacketAndOverlayResources.field_a = -1;
              DequeWidgetContainer.resetArchiveConnectionFailureCounters(0);
            }
            if (param2) {
              CheckboxRenderer.field_p = false;
            } else {
              var5_intLifetime2 = GameScenarioRepository.advanceGameLoginHandshake(this.field_n, -122, CountdownAndDialogAssets.getPendingLoginSecret((byte) 102), this.field_x, false, DiskCacheWorker.getAccountLoginStatusMessage(param0 ^ -2582));
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  AppletSessionCookieWriter.showLoginFailure(var5_intLifetime2, param0 ^ -2617, Transmogrify.field_B);
                  Transmogrify.field_B = null;
                } else {
                  PendingAchievementProgressRequest.field_i = EmailLoginCredentials.field_j;
                  BoundedRandomAccessFile.showPostLoginMessage(-4690);
                  AlphaWidgetContainer.field_y = 10;
                  RegistrationAgreementPane.field_x = false;
                }
              }
            }
          }
          if (4 == var4) {
            if (!MidiNoteMask.field_g) {
              RegistrationAgreementPane.field_x = true;
              AlphaWidgetContainer.field_y = 10;
            } else {
              StatefulWidgetStyle.clearAppletSession((byte) 3, AppletHostLookup.getActiveApplet(75));
            }
          }
          if (param0 != 2625) {
            this.enableDefaultPacketHandlers(-119, false);
          }
          if (var4 == 5) {
            DraggableWidgetContainer.openAppletQuitPage((byte) -98, AppletHostLookup.getActiveApplet(74));
          }
          if (var4 == 6 &&
            PasswordValidator.field_n) {
            AlphaWidgetContainer.field_y = 10;
          }
          if (7 == var4) {
            OverlayTextAndClientControls.openServerListPage(0, AppletHostLookup.getActiveApplet(param0 - 2534));
          }
          if (8 == var4) {
            StatefulWidgetStyle.clearAppletSession((byte) 3, AppletHostLookup.getActiveApplet(111));
          }
          if (var4 == 9) {
            AppletNavigationAndCookies.openSupportPage((byte) -67, AppletHostLookup.getActiveApplet(87));
          }
          if (var4 == 10) {
            LoginPanel.field_D.writeCipheredByte(false, 17);
          }
          if (var4 == 11) {
            TextLineMetrics.reloadAppletPage(AppletHostLookup.getActiveApplet(param0 ^ 2581), param0 + 27569);
          }
          if (12 == var4) {
            RasterStateSnapshot.openAppletRelativePage(AppletHostLookup.getActiveApplet(109), 6, OverlayTextAndLoginSupport.getCurrentDialogMessage(param0 ^ 2625));
          }
          if (var4 == 13) {
            try {
              if (null == field_m) {
                field_m = new AsyncUrlDownload(ClientClockAndArchiveSupport.field_b, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (field_m.pollDownload(0)) {
                var12 = field_m.getDownloadedBuffer(113);
                if (var12 != null) {
                  var7 = SpriteDecodeAndTextResources.decodeCp1252String(0, param0 + 13298, var12.position, var12.payload);
                  PasswordValidator.clearPasswordValidatorStaticsWhenGuarded((byte) -120, var7);
                } else {
                  var9 = (String) null;
                  PasswordValidator.clearPasswordValidatorStaticsWhenGuarded((byte) -118, (String) null);
                }
                field_m = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              ClientErrorReporter.reportClientError((Throwable) ((Object) var5), -117, "S1");
              var10 = (String) null;
              PasswordValidator.clearPasswordValidatorStaticsWhenGuarded((byte) -123, (String) null);
              field_m = null;
            }
          }
          if (var4 == 15) {
            AlphaWidgetContainer.field_y = 10;
          }
          if (var4 == 16) {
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

    private final void enablePacketFour(byte param0) {
        RasterClipAndTutorialResources.field_e[4] = true;
        if (param0 != -36) {
          this.field_t = false;
        }
    }

    private final void readSessionCookieUpdate(byte param0) {
        String var2 = Transmogrify.readIncomingString(72);
        AppletSessionCookieWriter.writeAppletSessionCookie(AppletHostLookup.getActiveApplet(109), (byte) -119, var2);
        if (param0 > -105) {
          this.enablePacketTwo((byte) -48);
        }
    }

    protected SessionGameApplet() {
    }

    private final void handleOpenUrlPacket(byte param0) {
        if (param0 < 62) {
          this.field_w = 125;
        }
        int var2 = WordLanguage.field_l.readUnsignedByte((byte) 110);
        int var3 = (var2 & 1) != 0 ? 1 : 0;
        int var4 = DisplayNameAndMenuLayout.field_a - 1;
        byte[] var5 = new byte[var4];
        WordLanguage.field_l.readCipheredBytes(var5, var4, 0, 18570);
        ViewportSizingController.openExternalUrl((byte) 68, AppletHostLookup.getActiveApplet(127), var3 != 0, GameSubmissionSupport.decodeCp1252Bytes(106, var5));
    }

    final void configureOptionalPacketHandlers(boolean param0, boolean param1, boolean param2, boolean param3, byte param4) {
        this.enableDefaultPacketHandlers(84, false);
        if (param3) {
          this.enablePacketOne(-21646);
        }
        if (param0) {
          this.enablePacketTwo((byte) 59);
        }
        if (param4 != 9) {
          return;
        }
        if (param1) {
          this.enablePacketFour((byte) -36);
        }
        if (param2) {
          this.enablePacketFive(-15038);
        }
    }

    private final void initializePacketLengths(boolean param0) {
        TextLinkRenderer.field_c[9] = -1;
        TextLinkRenderer.field_c[17] = -1;
        TextLinkRenderer.field_c[5] = -1;
        TextLinkRenderer.field_c[2] = -2;
        TextLinkRenderer.field_c[1] = 16;
        TextLinkRenderer.field_c[7] = -1;
        TextLinkRenderer.field_c[4] = -1;
        TextLinkRenderer.field_c[18] = 1;
        TextLinkRenderer.field_c[13] = -1;
        TextLinkRenderer.field_c[12] = -1;
        if (!param0) {
          return;
        }
        TextLinkRenderer.field_c[6] = -2;
        TextLinkRenderer.field_c[8] = -2;
        TextLinkRenderer.field_c[3] = -1;
        TextLinkRenderer.field_c[11] = -1;
        TextLinkRenderer.field_c[10] = -1;
        TextLinkRenderer.field_c[16] = -1;
    }

    static {
    }
}
