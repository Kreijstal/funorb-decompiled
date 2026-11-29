/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameAppletShell {
    private int field_x;
    static long field_t;
    private int field_y;
    private boolean field_n;
    static int[] field_A;
    private int field_m;
    String field_w;
    private boolean field_u;
    private int field_v;
    static String field_o;
    private int field_r;
    private long field_p;
    private int field_q;
    private boolean field_z;
    static int field_s;

    private final void enablePacketTwo(byte param0) {
        int var2 = -90 % ((27 - param0) / 58);
        TextFieldFrameRenderer.field_t[2] = true;
    }

    final void configureOptionalPacketHandlers(boolean param0, int param1, boolean param2, boolean param3, boolean param4, boolean param5, boolean param6) {
        this.enableDefaultPacketHandlers(true, (byte) 101);
        if (param1 != 10231) {
          String var9 = (String) null;
          this.readAppletParameters(true, -127, (String) null, -38, 34);
        }
        if (param4) {
          this.enablePacketOne(13);
        }
        if (param3) {
          this.enablePacketTwo((byte) -81);
        }
        if (param2) {
          this.enableAccountFlagsReplyPacket(param1 ^ 10227);
        }
        if (param5) {
          this.enableQueuedServiceReplyPacket(5);
        }
        if (param6) {
          this.enablePacketSix(18);
        }
        if (param0) {
          this.enablePacketsElevenToThirteen((byte) -62);
        }
    }

    public static void clearNetworkClientReferences(int param0) {
        field_o = null;
        if (param0 > -67) {
          NetworkGameClient.finishLobbyLoginDialog(14);
        }
        field_A = null;
    }

    final void dispatchCommonPacket(boolean param0) {
        int stackIn_30_0 = 0;
        boolean stackIn_31_1 = false;
        int var2;
        LobbyChatMessage var3;
        int var4;
        var4 = Chess.field_G;
        if (!param0) {
          return;
        }
        var2 = HorizontalSpriteSlider.field_B;
        if (var2 < 64 &&
          TextFieldFrameRenderer.field_t[var2]) {
          if (var2 == 0) {
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              TextFieldFrameRenderer.readHighscoreServiceResponse((byte) -45);
            } else {
              if (3 == var2) {
                ScrollableLobbyPanel.handleAchievementAcknowledgment(param0);
              } else {
                if (var2 != 4) {
                  if (var2 == 5) {
                    ViewportSizingController.readServiceResponse((byte) 84);
                  } else {
                    if (var2 != 6) {
                      if (var2 == 7) {
                        this.readSessionCookieUpdate((byte) -109);
                      } else {
                        if (var2 == 8) {
                          PendingProgressQuery.readAndQueueReflectionCheckRequest(StandardContentDialog.field_sb, true, GameConnectionStage.field_h, MatchingFieldValidator.field_l);
                        } else {
                          if (16 == var2) {
                            AccountServiceResult.readAccountDisplayName((byte) 49);
                          } else {
                            if (var2 != 11 &&
                              12 != var2) {
                              if (13 == var2) {
                                LobbyContactSupport.readContactRosterUpdate((byte) 115);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenExternalUrlPacket(-127);
                                return;
                              }
                              if (var2 == 18) {
                                ImageProducerRasterBuffer.readChatAvailabilityReply((byte) -121);
                                return;
                              }
                              ClientErrorAndIgnoreListSupport.reportClientError((Throwable) null, (byte) -77, "MGS1: " + DisplayMode.formatIncomingPacketDiagnostic((byte) -124));
                              ImageProducerRasterBuffer.closeLobbySocket(65280);
                              return;
                            }
                            stackIn_30_0 = 0;
                            stackIn_31_1 = (var2 == 12);
                            var3 = GameAppletShell.readLobbyChatMessage(stackIn_30_0, stackIn_31_1);
                            LobbyTabbedPanel.appendUniqueChatMessage((byte) 126, var3);
                          }
                        }
                      }
                    } else {
                      LobbyMenuAndLeaderboardState.readLeaderboardResponse(125);
                    }
                  }
                } else {
                  ProgressReplyAndPointerSupport.readProgressServiceReply(-243);
                }
              }
            }
          } else {
            LobbyContextMenuController.consumeLobbyRequestAcknowledgment((byte) 49);
          }
          return;
        }
        ClientErrorAndIgnoreListSupport.reportClientError((Throwable) null, (byte) -77, "MGS2: " + DisplayMode.formatIncomingPacketDiagnostic((byte) -125));
        ImageProducerRasterBuffer.closeLobbySocket(65280);
        return;
    }

    private final void enablePacketsElevenToThirteen(byte param0) {
        TextFieldFrameRenderer.field_t[13] = true;
        if (param0 != -62) {
          return;
        }
        TextFieldFrameRenderer.field_t[12] = true;
        TextFieldFrameRenderer.field_t[11] = true;
    }

    final int attemptReconnect(int param0) {
        int var2;
        if (this.field_g) {
          return -1;
        }
        if (!MultiMarkerSliderWidget.canAttemptLogin(param0 ^ 127)) {
          return -1;
        }
        if (ValidatedTextField.field_ab) {
          return -1;
        }
        var2 = DropTargetWidgetContainer.pollGameLoginRequest(this.field_y, true, ImageProducerRasterBuffer.getLoginPasswordText(1633075718), SocketArchiveNetworkClient.getLoginTextForState((byte) -99), (byte) 113, this.field_z);
        if (var2 == -1) {
          return -1;
        }
        if (param0 != var2 &&
          var2 != 1) {
          if (!TypeZeroEncodedNameCredentials.field_p) {
            this.showErrorPage("reconnect", -58);
          }
          LobbyContextMenuController.enterAccountProgressStage(12);
          IntrusiveDeque.handleGameLoginResult(var2, LoginBootstrapSupport.field_c, (byte) 85);
          ValidatedTextField.field_ab = true;
          DequeWidgetContainer.field_E = 15000L + ClientClockAndDisplaySupport.correctedCurrentTimeMillis(param0 + 2);
          return var2;
        }
        if (11 != StripedProgressWidget.field_Q) {
          return var2;
        }
        if (LobbyContextMenu.field_Lb != 0) {
          return var2;
        }
        NetworkGameClient.finishLobbyLoginDialog(param0 ^ -29025);
        return var2;
    }

    private final static void finishLobbyLoginDialog(int param0) {
        int var1 = 0;
        int var2 = Chess.field_G;
        if (param0 == -29025) {
          LobbyChatMenuState.field_g = null;
          LobbyContextMenu.field_Nb = false;
          if (SecondaryNodeHashTable.field_g) {
            ArchiveProvider.field_d.showConnectionFailure(24528);
          } else {
            var1 = FrameTimer.field_d;
            if (0 >= var1) {
            } else {
              if (var1 == 1) {
                LobbyChatMenuState.field_g = ResizableModalDialog.field_T;
              } else {
                LobbyChatMenuState.field_g = MatchingFieldValidator.substituteIndexedPlaceholders(ChatAndFontSupport.field_c, new String[]{Integer.toString(var1)}, (byte) -113);
              }
              LobbyChatMenuState.field_g = ConnectionStageAndAccountUiSupport.joinText((byte) 96, new CharSequence[]{(CharSequence) ((Object) LobbyChatMenuState.field_g), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) IterableNodeHashTable.field_a)});
            }
            ArchiveProvider.field_d.closeDialog((byte) -123);
            BirthDateValidator.showConnectionProgressDialog(127);
          }
          return;
        }
    }

    final void updateLoginFlow(int param0) {
        int discarded$1 = 0;
        int discarded$2 = 0;
        int var2;
        int var3;
        int stackIn_10_1 = 0;
        boolean stackIn_11_2 = false;
        int var2Lifetime1;
        boolean decompiledFrameRemainder0 = true;
        var3 = Chess.field_G;
        if (AccountCreationResultPanel.isAccountMenuAvailable(-60)) {
          stackIn_10_1 = 103;
          stackIn_11_2 = (null != StripedProgressWidget.field_R);
          discarded$1 = this.processAccountUiActions((byte) stackIn_10_1, stackIn_11_2, false);
        } else {
          if (10 > ClientLoadingAndRosterSupport.field_a) {
            var2 = -56 / ((param0 - 35) / 41);
            decompiledFrameRemainder0 = false;
          }
          else {
            if (!FieldValidationResult.isStartupLogoAnimationFinished((byte) -119)) {
              AccountPayloadAndStartupSupport.advanceStartupLogoAtCompletion(0);
            } else {
              if (0 == StripedProgressWidget.field_Q) {
                discarded$2 = this.processAccountUiActions((byte) 110, false, false);
              } else {
                LobbyContextMenu.processAccountDialogInput(ReflectionCheckRequest.field_p, (byte) -101);
              }
            }
          }
        }
        if (decompiledFrameRemainder0) {
          var2Lifetime1 = -56 / ((param0 - 35) / 41);
        }

    }

    private final void readAppletParameters(boolean param0, int param1, String param2, int param3, int param4) {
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
            if (!this.allowAppletStartup(48)) {
              return;
            }
            this.field_w = this.getCodeBase().getHost();
            var6 = this.field_w.toLowerCase();
            stackIn_8_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_z = stackIn_8_1;
            this.field_r = Integer.parseInt(this.getParameter("gameport1"));
            this.field_m = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_x = Integer.parseInt(var7);
            }
            this.field_q = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_p = Long.parseLong(this.getParameter("instanceid"));
            this.field_u = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_v = Integer.parseInt(var8);
            }
            if (this.field_v >= 5) {
              this.field_v = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_y = Integer.parseInt(var9);
            }
            if (!param0) {
              field_t = -94L;
            }
            RichTextWidget.field_X = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(param4, -117, param2, this.field_q, 32, param3, param1);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            ClientErrorAndIgnoreListSupport.reportClientError((Throwable) ((Object) var6_ref), (byte) -77, (String) null);
            this.showErrorPage("crash", -58);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_26_0 = var6_ref2;
          stackIn_26_1 = new StringBuilder().append("gb.FB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void initializePacketLengths(boolean param0) {
        if (param0) {
          field_t = 121L;
        }
        TypeZeroEncodedNameCredentials.field_r[12] = -1;
        TypeZeroEncodedNameCredentials.field_r[17] = -1;
        TypeZeroEncodedNameCredentials.field_r[2] = -2;
        TypeZeroEncodedNameCredentials.field_r[3] = -1;
        TypeZeroEncodedNameCredentials.field_r[11] = -1;
        TypeZeroEncodedNameCredentials.field_r[5] = -1;
        TypeZeroEncodedNameCredentials.field_r[6] = -2;
        TypeZeroEncodedNameCredentials.field_r[8] = -2;
        TypeZeroEncodedNameCredentials.field_r[10] = -1;
        TypeZeroEncodedNameCredentials.field_r[7] = -1;
        TypeZeroEncodedNameCredentials.field_r[18] = 1;
        TypeZeroEncodedNameCredentials.field_r[13] = -1;
        TypeZeroEncodedNameCredentials.field_r[16] = -1;
        TypeZeroEncodedNameCredentials.field_r[9] = -1;
        TypeZeroEncodedNameCredentials.field_r[1] = 16;
        TypeZeroEncodedNameCredentials.field_r[4] = -1;
    }

    private final void enableDefaultPacketHandlers(boolean param0, byte param1) {
        TextFieldFrameRenderer.field_t[18] = true;
        TextFieldFrameRenderer.field_t[7] = true;
        TextFieldFrameRenderer.field_t[0] = true;
        TextFieldFrameRenderer.field_t[17] = true;
        TextFieldFrameRenderer.field_t[3] = true;
        TextFieldFrameRenderer.field_t[16] = true;
        if (param1 < 92) {
          this.field_z = true;
        }
        TextFieldFrameRenderer.field_t[8] = param0;
    }

    private final static void clearStartupFontAndImageReferences(int param0) {
        QuickChatParameterAndSpriteSupport.field_f = null;
        ClientDisplaySupport.field_a = null;
        if (param0 != -5) {
          NetworkGameClient.finishLobbyLoginDialog(110);
        }
    }

    final int pollAccountUiActions(byte param0, boolean param1) {
        if (param0 != 68) {
          return 67;
        }
        return this.processAccountUiActions((byte) 96, param1, true);
    }

    private final void enableAccountFlagsReplyPacket(int param0) {
        TextFieldFrameRenderer.field_t[param0] = true;
    }

    private final void enablePacketSix(int param0) {
        TextFieldFrameRenderer.field_t[6] = true;
        if (param0 != 18) {
          this.serviceFramework(false, (byte) 11);
        }
    }

    final void startWithDefaultSize(int param0, int param1, String param2) {
        try {
          this.readAppletParameters(true, param1, param2, 640, 480);
          if (param0 != 16742) {
            String var5 = (String) null;
            this.startWithDefaultSize(110, -96, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "gb.BB(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void serviceFramework(boolean param0, byte param1) {
        int stackIn_22_0 = 0;
        boolean stackIn_101_0 = false;
        int stackIn_103_1 = 0;
        String stackIn_103_2 = null;
        boolean stackIn_104_3;
        int stackIn_134_0 = 0;
        int var3;
        java.awt.Dimension var4_ref_java_awt_Dimension;
        int var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var4Lifetime1;
        var5 = Chess.field_G;
        if (null != ProgressDialog.field_gb) {
          if (null == StripedProgressWidget.field_R) {
            var6 = FullscreenFocusCanvas.getActiveFrameOrAppletContainer((byte) -110);
            var4_ref_java_awt_Dimension = var6.getSize();
            ProgressDialog.field_gb.setRequestedSize(var4_ref_java_awt_Dimension.width, -83, var4_ref_java_awt_Dimension.height);
          }
          ProgressDialog.field_gb.updateViewport(0);
        }
        VertexNormalAccumulator.applyQueuedKeyboardChanges((byte) 12);
        ReflectionCheckRequest.snapshotPointerInput(true);
        if (!PasswordValidator.shouldRunAccountStartupTick(30065) &&
          11 != StripedProgressWidget.field_Q) {
          DialogMessagePane.processFullscreenDialogInput((byte) 114);
        }
        if (GuestPlayConfirmationForm.field_L != null) {
          ReflectionCheckRequest.field_p = GuestPlayConfirmationForm.field_L.pollRotation((byte) -91);
        }
        if (TextLayout.isLobbySocketAuthenticated(21549)) {
          var3 = MusicPatchNode.getClientTicksPerSecond(-31137) * 1200;
          if (this.field_n ||
            !(ValidationStatusWidget.getKeyboardIdleTicks((byte) -16) <= var3) &&
            !(var3 >= LobbySelectionState.getClientTickCount(true))) {
            this.field_n = false;
            ImageProducerRasterBuffer.closeLobbySocket(65280);
            LobbyContextMenuController.enterAccountProgressStage(12);
            IntrusiveDeque.handleGameLoginResult(2, SoundCache.field_e, (byte) 97);
            Bzip2State.onLoginConnectionLost((byte) -121);
            ValidatedTextField.field_ab = true;
            DequeWidgetContainer.field_E = 15000L + ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
          }
        }
        var3Lifetime1 = 117 % ((param1 - 65) / 32);
        if (LobbyContextMenu.field_Lb == -1 ||
          LobbyContextMenu.field_Lb == 0) {
          stackIn_22_0 = (-1 != LobbyContextMenu.field_Lb) ? 0 : 1;
          var4 = stackIn_22_0;
          LobbyContextMenu.field_Lb = AccountAndClientServiceSupport.pollArchiveServices((byte) -98);
          if (var4 != 0 &&
            LobbyContextMenu.field_Lb == 0 &&
            StripedProgressWidget.field_Q == 11 &&
            !MultiMarkerSliderWidget.canAttemptLogin(125)) {
            NetworkGameClient.finishLobbyLoginDialog(-29025);
          }
          if (-1 != LobbyContextMenu.field_Lb &&
            0 != LobbyContextMenu.field_Lb) {
            DequeWidgetContainer.field_E = 15000L + ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
          }
        }
        if (LobbyContextMenu.field_Lb != -1 &&
          LobbyContextMenu.field_Lb != 0) {
          if (10 > ClientLoadingAndRosterSupport.field_a) {
            if (LobbyContextMenu.field_Lb != 3) {
              if (4 == LobbyContextMenu.field_Lb) {
                this.showErrorPage("js5io", -58);
              } else {
                if (LobbyContextMenu.field_Lb == 2) {
                  this.showErrorPage("js5connect_full", -58);
                } else {
                  if (LobbyContextMenu.field_Lb != 5) {
                    this.showErrorPage("js5connect", -58);
                  } else {
                    this.showErrorPage("outofdate", -58);
                  }
                }
              }
            } else {
              this.showErrorPage("js5crc", -58);
            }
          } else {
            if (StripedProgressWidget.field_Q >= 10) {
              LobbyContextMenuController.enterAccountProgressStage(12);
              if (LobbyContextMenu.field_Lb == 3) {
                IntrusiveDeque.handleGameLoginResult(256, ArchiveErrorAndLobbyText.field_b, (byte) 109);
              } else {
                if (LobbyContextMenu.field_Lb == 4) {
                  IntrusiveDeque.handleGameLoginResult(256, InteractiveWidget.field_F, (byte) -49);
                } else {
                  if (LobbyContextMenu.field_Lb != 2) {
                    if (5 == LobbyContextMenu.field_Lb) {
                      IntrusiveDeque.handleGameLoginResult(5, AccountUiAndPackedDataSupport.field_a, (byte) -126);
                    } else {
                      IntrusiveDeque.handleGameLoginResult(256, ChatColorAndFrameSupport.field_d, (byte) -66);
                    }
                  } else {
                    IntrusiveDeque.handleGameLoginResult(256, SpriteDecodeAndDisplaySupport.field_h, (byte) 122);
                  }
                }
              }
              ValidatedTextField.field_ab = true;
            }
          }
        }
        if ((LobbyContextMenu.field_Lb != -1 &&
          LobbyContextMenu.field_Lb != 0 ||
          MultiMarkerSliderWidget.canAttemptLogin(121)) &&
          ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2) >= DequeWidgetContainer.field_E) {
          ValidatedTextField.field_ab = false;
          if (LobbyContextMenu.field_Lb != -1 &&
            0 != LobbyContextMenu.field_Lb) {
            LobbyContextMenu.field_Lb = -1;
            SpriteStateButton.resetArchiveConnectionFailureCounters(0);
          }
        }
        if (LobbyContextMenu.field_Lb == 0 &&
          !MultiMarkerSliderWidget.canAttemptLogin(121)) {
          ViewportSizingController.field_n = false;
        }
        if (0 == ClientLoadingAndRosterSupport.field_a &&
          LobbyActionAndArchiveSupport.pollArchiveMasterIndex(25331)) {
          ClientLoadingAndRosterSupport.field_a = 1;
        }
        if (ClientLoadingAndRosterSupport.field_a == 1) {
          if (RichTextWidget.field_V != 0) {
            LobbySessionSupport.field_c = BirthDateValidator.openGameResourceArchive(LobbyContextMenuController.field_c, (byte) 127);
          }
          ReflectionCheckRequest.field_m = AccountAndArchiveBootstrapSupport.openCachedResourceArchive(1, BitPacketBuffer.field_q, true, 935, false);
          Chess.field_B = AccountAndArchiveBootstrapSupport.openCachedResourceArchive(1, ChessBoardAndScoreSupport.field_b, true, 935, false);
          StartupArchiveAndPanelStyle.field_a = AccountAndArchiveBootstrapSupport.openCachedResourceArchive(1, MusicPatch.field_u, true, 935, false);
          DefaultWidgetThemeSupport.field_e = ReflectionCheckRequest.field_m;
          ByteStorage.field_b = Chess.field_B;
          ClientLoadingAndRosterSupport.field_a = 2;
        }
        if (ClientLoadingAndRosterSupport.field_a == 2) {
          if (null != LobbySessionSupport.field_c &&
            LobbySessionSupport.field_c.ensureIndexLoaded((byte) 124)) {
            if (!LobbySessionSupport.field_c.hasGroupName(4, "")) {
              LobbySessionSupport.field_c = null;
            } else {
              if (LobbySessionSupport.field_c.tryLoadGroupByName("", 100)) {
                FrameTimer.loadSharedInterfaceText(LobbySessionSupport.field_c, -44);
                LobbySessionSupport.field_c = null;
                SocketArchiveNetworkClient.resetFrameTiming(0);
              }
            }
          }
          if (null == LobbySessionSupport.field_c) {
            ClientLoadingAndRosterSupport.field_a = 3;
          }
        }
        if (ClientLoadingAndRosterSupport.field_a == 3 &&
          PcmOutputWorker.areCommonUiAssetsReady(ReflectionCheckRequest.field_m, 99, Chess.field_B, StartupArchiveAndPanelStyle.field_a) &&
          GrowableIntArray.tryLoadAllArchiveGroups(0, StartupArchiveAndPanelStyle.field_a)) {
          NetworkGameClient.clearStartupFontAndImageReferences(-5);
          StartupProgressSupport.runStartupProgressHook((byte) -119);
          LobbyOutputAndQuickChatSupport.field_e = false;
          NumericDateInputWidget.field_T = LobbyRosterAndInterfaceSupport.field_c;
          LoginBootstrapSupport.initializeLoginInterface(ReflectionCheckRequest.field_m, StartupArchiveAndPanelStyle.field_a, LobbyTableRow.field_Kb, 0, Chess.field_B);
          if (ModelResourceBase.field_e ||
            LabeledWidgetContainer.field_O != null) {
            stackIn_101_0 = !(ModelResourceBase.field_e);
            stackIn_103_1 = 2;
            stackIn_103_2 = LabeledWidgetContainer.field_O;
            stackIn_104_3 = !(ModelResourceBase.field_e);
            StatefulWidgetRenderer.showLoginDialog(stackIn_101_0, stackIn_103_1, stackIn_103_2, stackIn_104_3);
          }
          if (RichTextWidget.field_X) {
            BirthDateChatEnableForm.showSignedOutLobbyTransition(true);
          }
          if (LobbyAndAccountResources.field_f == null) {
            LobbyAndAccountResources.field_f = IsaacCipher.getSharedPcmMixer(-27212);
            LobbyChatMenuState.field_i = AccountUiAndPackedDataSupport.getStartupAudioDelayMillis((byte) 46);
          }
          NanoFrameTimer.initializeStartupLogoResources((byte) -127, LobbyAndAccountResources.field_f, LobbyChatMenuState.field_i, StartupArchiveAndPanelStyle.field_a);
          StartupArchiveAndPanelStyle.field_a = null;
          Chess.field_B = null;
          ReflectionCheckRequest.field_m = null;
          GrowableIntArray.checkAppletUsernameParameter((java.applet.Applet) (this), (byte) -43);
          SocketArchiveNetworkClient.resetFrameTiming(0);
          ClientLoadingAndRosterSupport.field_a = 10;
        }
        if (10 == ClientLoadingAndRosterSupport.field_a) {
          if (RichTextWidget.field_V != 0) {
            MidiNoteMask.field_o = BirthDateValidator.openGameResourceArchive(StripedProgressWidget.field_U, (byte) 127);
          }
          ClientLoadingAndRosterSupport.field_a = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (ClientLoadingAndRosterSupport.field_a == 11) {
          if (null != MidiNoteMask.field_o && (!MidiNoteMask.field_o.ensureIndexLoaded((byte) 123) ||
            !MidiNoteMask.field_o.tryLoadAllGroups((byte) -40))) {
            StatefulWidgetRenderer.setStartupLoadingStatus(-20, CachedArchiveSource.formatArchiveLoadingProgress(ChessBoardState.field_a, DialogMessagePane.field_T, MidiNoteMask.field_o, -123), 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            ClientLoadingAndRosterSupport.field_a = 12;
            LobbyFrameAndArchiveSupport.field_b = true;
          }
        }
        if (ClientLoadingAndRosterSupport.field_a == 12 &&
          !LobbyFrameAndArchiveSupport.field_b) {
          ClientLoadingAndRosterSupport.field_a = 13;
        }
        if (ClientLoadingAndRosterSupport.field_a == 13) {
          var4Lifetime1 = 1;
          if (null != WidgetTextLinkRenderer.field_c) {
            stackIn_134_0 = (!WidgetTextLinkRenderer.field_c.pollArchiveLoadingProgress(-1)) ? 0 : 1;
            var4Lifetime1 = stackIn_134_0;
            StatefulWidgetRenderer.setStartupLoadingStatus(-20, WidgetTextLinkRenderer.field_c.field_d, WidgetTextLinkRenderer.field_c.field_i);
          }
          if (var4Lifetime1 != 0) {
            ClientLoadingAndRosterSupport.field_a = 20;
          }
        }
        if (!param0 &&
          ArchiveLoadingTask.field_a) {
          IntrusiveNodeHashTable.detachCanvasInputListeners(DirectByteStorage.field_h, (byte) -114);
          this.recreateAppletCanvas((byte) 125);
          LobbyRosterAndInterfaceSupport.attachCanvasInputListeners(13369344, DirectByteStorage.field_h);
        }
        if (TextFieldFrameRenderer.field_t[8]) {
          ClientOverlayAndReplySupport.sendReadyReflectionCheckReplies(8);
        }
    }

    private final void readSessionCookieUpdate(byte param0) {
        String var2 = ClientAudioAndRenderSupport.readAppletSessionToken((byte) -54);
        if (param0 != -109) {
          this.field_n = true;
        }
        LobbySessionSupport.writeAppletSessionCookie((byte) 26, var2, ArrayWidgetContainer.getActiveApplet(param0 ^ -62));
    }

    final void initializeFramework(int param0, int param1, int param2, int param3, int param4, boolean param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        if (param6 != -4) {
          field_o = (String) null;
        }
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        RichTextWidget.field_V = this.field_v;
        LobbyAssetsAndRequests.selectLocalizedLoadingMessages(RichTextWidget.field_V, false);
        ValidationStatusIcon.initializeNetworkState(this.field_u, MatchingFieldValidator.field_l, this.field_w, RichTextWidget.field_V, this.field_r, 5000, this.field_x, this.field_p, (byte) -121, 5000, param5, this.field_m, param4, this.field_q);
        DebouncedFieldValidator.initializeAppletClientComponents(350, this.field_w, RichTextWidget.field_V, param4, this.field_r, MatchingFieldValidator.field_l, this.field_q, this.field_x, this.field_m);
        DateInputWidget.initializePunctuationKeyMappings((byte) 69);
        GuestPlayConfirmationForm.field_L = EmailSyntaxResult.createMouseWheelInput(param6 + 28);
        LobbyRosterAndInterfaceSupport.attachCanvasInputListeners(13369344, DirectByteStorage.field_h);
        BitPacketBuffer.field_q = param2;
        MusicPatch.field_u = param0;
        LobbyContextMenuController.field_c = param3;
        ChessBoardAndScoreSupport.field_b = param7;
        StripedProgressWidget.field_U = param1;
        this.initializePacketLengths(false);
        LoginCredentialType.runStartupMusicHook(false);
    }

    private final void enablePacketOne(int param0) {
        TextFieldFrameRenderer.field_t[1] = true;
        if (param0 != 13) {
          this.field_q = -85;
        }
    }

    private final int processAccountUiActions(byte param0, boolean param1, boolean param2) {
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
          var8 = Chess.field_G;
          if (param0 < 95) {
            return -100;
          }
          var4 = DebouncedFieldValidator.pollPendingAccountDialogAction((byte) 93, ReflectionCheckRequest.field_p, param1, RichTextWidget.field_V);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = AccountAndMenuSupport.pollAccountDetailsValidation(LeaderboardQuery.getAccountIdentifierRequestText(-12316), LoginBootstrapSupport.getLoginNameRequestText((byte) 117), true);
            if (var5_int != -1) {
              WeightedLruCache.handleAccountValidationReply(31689, var5_int, LoginBootstrapSupport.field_c, EmailSyntaxResult.field_b);
              EmailSyntaxResult.field_b = null;
              LoginBootstrapSupport.field_c = null;
            }
            var11 = FieldValidationResult.takePendingAccountValidationResult(-28850);
            if (var11 != null) {
              AudioAndLogoMaterialSupport.completeAccountNameCheck(-1, var11.booleanValue());
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = StatefulWidgetRenderer.pollAccountCreation(true, SocketArchiveNetworkClient.getLoginTextForState((byte) -126), this.field_y, WhirlpoolAndBrowserSupport.shouldSendAccountEmailUpdates(-5), DebouncedFieldValidator.getActiveAccountIdentifier(-127), Chess.getRegistrationAge(0), ImageProducerRasterBuffer.getLoginPasswordText(1633075718));
            if (var5_intLifetime1 != -1) {
              AccountAndLobbyOverlaySupport.completeAccountCreationRequest(EmailSyntaxResult.field_b, 255, var5_intLifetime1, LoginBootstrapSupport.field_c);
              LoginBootstrapSupport.field_c = null;
              EmailSyntaxResult.field_b = null;
            }
          }
          if (var4 == 3) {
            if (-1 != LobbyContextMenu.field_Lb &&
              LobbyContextMenu.field_Lb != 0) {
              LobbyContextMenu.field_Lb = -1;
              SpriteStateButton.resetArchiveConnectionFailureCounters(0);
            }
            if (param2) {
              ValidatedTextField.field_ab = false;
            } else {
              var5_intLifetime2 = DropTargetWidgetContainer.pollGameLoginRequest(this.field_y, false, ImageProducerRasterBuffer.getLoginPasswordText(1633075718), SocketArchiveNetworkClient.getLoginTextForState((byte) -119), (byte) 82, this.field_z);
              if (var5_intLifetime2 != -1) {
                if (0 != var5_intLifetime2) {
                  IntrusiveDeque.handleGameLoginResult(var5_intLifetime2, LoginBootstrapSupport.field_c, (byte) 81);
                  LoginBootstrapSupport.field_c = null;
                } else {
                  NoticeStyleAndSpriteSupport.field_e = MarkerSliderRenderer.field_i;
                  NetworkGameClient.finishLobbyLoginDialog(-29025);
                  DualLinkDeque.field_b = false;
                  StripedProgressWidget.field_Q = 10;
                }
              }
            }
          }
          if (var4 == 4) {
            if (!LobbyTableRow.field_Kb) {
              StripedProgressWidget.field_Q = 10;
              DualLinkDeque.field_b = true;
            } else {
              TextDecodingAndLobbyAssets.clearAppletSessionAndReload(ArrayWidgetContainer.getActiveApplet(81), -161);
            }
          }
          if (var4 == 5) {
            LobbyContextMenuController.openQuitPage(ArrayWidgetContainer.getActiveApplet(81), true);
          }
          if (6 == var4 &&
            LobbyOutputAndQuickChatSupport.field_e) {
            StripedProgressWidget.field_Q = 10;
          }
          if (var4 == 7) {
            ChessMatchStatsSubmission.openServerListPage(false, ArrayWidgetContainer.getActiveApplet(81));
          }
          if (var4 == 8) {
            TextDecodingAndLobbyAssets.clearAppletSessionAndReload(ArrayWidgetContainer.getActiveApplet(81), -161);
          }
          if (var4 == 9) {
            NineSlicePanelSprites.openSupportPage(126, ArrayWidgetContainer.getActiveApplet(81));
          }
          if (var4 == 10) {
            EditableTextField.field_U.writeCipheredByte(17, -93);
          }
          if (var4 == 11) {
            BrowserLoginMethod.reloadAppletPage((byte) -117, ArrayWidgetContainer.getActiveApplet(81));
          }
          if (12 == var4) {
            ChatTextAndNavigationSupport.openAppletRelativePage(ArrayWidgetContainer.getActiveApplet(81), (byte) 125, ChessMatchSession.getPendingAccountPagePath(115));
          }
          if (var4 == 13) {
            try {
              if (ToggleCheckboxWidget.field_M == null) {
                ToggleCheckboxWidget.field_M = new AsyncUrlDownload(MatchingFieldValidator.field_l, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (ToggleCheckboxWidget.field_M.pollDownloadCompletion(17)) {
                var12 = ToggleCheckboxWidget.field_M.getDownloadedResponse(-120);
                if (var12 != null) {
                  var7 = TextDecodingAndLobbyAssets.decodeCp1252String(var12.data, 0, -161, var12.position);
                  FullscreenStatusDialog.handleCountryListResponse(var7, (byte) 107);
                } else {
                  var9 = (String) null;
                  FullscreenStatusDialog.handleCountryListResponse((String) null, (byte) 36);
                }
                ToggleCheckboxWidget.field_M = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              ClientErrorAndIgnoreListSupport.reportClientError((Throwable) ((Object) var5), (byte) -77, "S1");
              var10 = (String) null;
              FullscreenStatusDialog.handleCountryListResponse((String) null, (byte) 30);
              ToggleCheckboxWidget.field_M = null;
            }
          }
          if (var4 == 15) {
            StripedProgressWidget.field_Q = 10;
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

    protected NetworkGameClient() {
    }

    private final void handleOpenExternalUrlPacket(int param0) {
        int var2 = GameConnectionStage.field_h.readUnsignedByte(-121);
        int var3 = 0 != (var2 & 1) ? 1 : 0;
        int var4 = -1 + StandardContentDialog.field_sb;
        byte[] var5 = new byte[var4];
        if (param0 >= -110) {
          this.field_p = 64L;
        }
        GameConnectionStage.field_h.readCipheredBytes(var4, var5, false, 0);
        SoundCache.openExternalUrl(DualLinkDeque.decodeCp1252Bytes(-29410, var5), var3 != 0, (byte) 16, ArrayWidgetContainer.getActiveApplet(81));
    }

    private final void enableQueuedServiceReplyPacket(int param0) {
        TextFieldFrameRenderer.field_t[param0] = true;
    }

    static {
        field_o = "Waiting for graphics";
    }
}
