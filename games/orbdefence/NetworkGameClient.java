/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameAppletShell {
    static int[] field_x;
    private boolean field_z;
    private int field_y;
    private int field_p;
    private int field_A;
    private static boolean field_v;
    private boolean field_r;
    static int field_u;
    private int field_o;
    String field_n;
    private int field_s;
    private int field_q;
    private long field_w;
    private boolean field_t;

    private final void enableCommonPacketHandlers(int param0, boolean param1) {
        ThreeSliceButtonPainter.field_w[16] = true;
        ThreeSliceButtonPainter.field_w[7] = true;
        ThreeSliceButtonPainter.field_w[3] = true;
        ThreeSliceButtonPainter.field_w[param0] = true;
        ThreeSliceButtonPainter.field_w[8] = param1;
        ThreeSliceButtonPainter.field_w[0] = true;
        ThreeSliceButtonPainter.field_w[17] = true;
    }

    private final void readSessionCookieUpdate(int param0) {
        String var2 = PendingIntegerLookup.readIncomingPacketString(-128);
        AppletSessionCookieSupport.writeAppletSessionCookie(AsyncUrlDownload.getActiveApplet((byte) -120), var2, false);
        int var3 = -120 / ((54 - param0) / 43);
    }

    private final void enablePacketTwo(int param0) {
        if (param0 != 3) {
          this.field_r = true;
        }
        ThreeSliceButtonPainter.field_w[2] = true;
    }

    final void initializeFramework(boolean param0, byte param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        java.awt.Frame var11 = new java.awt.Frame("Jagex");
        var11.pack();
        var11.dispose();
        this.setBackground(java.awt.Color.black);
        if (param1 <= 41) {
          String var10 = (String) null;
          this.startWithDefaultSize(114, (String) null, (byte) 126);
        }
        ArchiveRequest.field_m = this.field_A;
        EmailFormatValidator.selectLocalizedStartupMessages(ArchiveRequest.field_m, (byte) -108);
        DialogMessagePane.initializeGameConnectionState(this.field_n, 5000, this.field_t, this.field_s, param0, param7, this.field_q, 5000, this.field_p, this.field_w, ArchiveRequest.field_m, SpriteDecodeOffsetsAndPlatformState.field_c, this.field_y, 49);
        GameMenuState.initializeArchiveServices(ArchiveRequest.field_m, this.field_y, param7, this.field_n, (byte) 93, this.field_q, this.field_s, SpriteDecodeOffsetsAndPlatformState.field_c, this.field_p);
        SecondaryNodeHashTable.initializePunctuationKeyMappings(0);
        PendingValueRequest.field_i = CanvasRenderingSupport.createMouseWheelInput((byte) -112);
        StagedArchiveLoader.attachCanvasInputListeners(GameAppletShell.field_f, 59);
        UiWidget.field_p = param3;
        BufferedSocket.field_e = param5;
        ProgressDialog.field_Q = param6;
        ValidatedTextField.field_V = param4;
        HandshakeAndMouseInputState.field_b = param2;
        this.initializePacketLengths((byte) 56);
        GameConnectionPhase.resetFeatureFlags(103);
    }

    private final void handleOpenUrlPacket(int param0) {
        int var2 = NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
        int var3 = (1 & var2) != 0 ? 1 : 0;
        if (param0 >= -108) {
          this.readSessionCookieUpdate(-72);
        }
        int var4 = GameAppletShell.field_c - 1;
        byte[] var5 = new byte[var4];
        NetworkArchiveRequest.field_t.readCipheredBytes(-29, 0, var5, var4);
        AppletBrowserSupport.openExternalUrl(ProxyAuthenticationRequiredException.decodeCp1252Bytes(var5, -12465), var3 != 0, (byte) -94, AsyncUrlDownload.getActiveApplet((byte) -120));
    }

    final void startWithDefaultSize(int param0, String param1, byte param2) {
        try {
          int var4_int = 68 % ((-44 - param2) / 62);
          this.readAppletParameters(480, 73, 640, param1, param0);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ph.BA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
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
          Boolean var11 = null;
          PacketBuffer var12 = null;
          int var5_intLifetime1;
          int var5_intLifetime2;
          var8 = OrbDefence.field_D ? 1 : 0;
          var4 = GameConnectionPhase.pollAccountDialogInput(CheckboxWidget.field_K, ArchiveRequest.field_m, param2, (byte) -67);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = MusicPatch.pollAccountDetailsValidation(SharedInterfaceResources.createAccountNameLookupText(32018), PendingIntegerLookup.createAccountServiceLookupText((byte) -128), ~param1);
            if (var5_int != -1) {
              FullscreenNoticeType.applyAccountDetailsValidationReply(-35, ValidationStatusWidget.field_Y, SoundCache.field_e, var5_int);
              SoundCache.field_e = null;
              ValidationStatusWidget.field_Y = null;
            }
            var11 = SecondaryNodeHashTable.takeAccountNameCheckResult((byte) 126);
            if (var11 != null) {
              AccountInterfaceSupport.completeAccountNameCheck(var11.booleanValue(), 63);
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = AchievementNotification.pollAccountCreation(ClientResourceSupport.getAccountServiceIdentifier(-28), LoginPasswordSupport.getLoginPasswordText(param1 ^ -5), this.field_o, AccountDialogAndAgeSupport.getAccountCreationAge((byte) -105), KeyboardListener.getAccountLookupIdentifier(-42), 200, ValidationStatusIcon.getAccountRegistrationOptionFlag(989270945));
            if (-1 != var5_intLifetime1) {
              MeshMaterial.completeAccountCreationRequest(-111, var5_intLifetime1, SoundCache.field_e, ValidationStatusWidget.field_Y);
              ValidationStatusWidget.field_Y = null;
              SoundCache.field_e = null;
            }
          }
          if (param1 != -1) {
            this.field_w = 13L;
          }
          if (var4 == 3) {
            if (DualLinkNode.field_j != -1 &&
              DualLinkNode.field_j != 0) {
              DualLinkNode.field_j = -1;
              EmailLoginCredentials.resetArchiveSocketRetryCounters(param1 ^ -24061);
            }
            if (param0) {
              MeshMaterial.field_a = false;
            } else {
              var5_intLifetime2 = WhirlpoolHasher.pollGameLogin(this.field_z, this.field_o, param1 ^ 77, ClientResourceSupport.getAccountServiceIdentifier(param1 ^ 60), false, LoginPasswordSupport.getLoginPasswordText(4));
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  BitPacketBuffer.showLobbyDialog(ValidationStatusWidget.field_Y, (byte) -115, var5_intLifetime2);
                  ValidationStatusWidget.field_Y = null;
                } else {
                  DisplayNameSelectionPanel.field_F = GameSocketState.field_c;
                  ConnectionDialogSupport.handleConnectionResultDialog(false);
                  PendingRankingRequest.field_k = false;
                  TextFieldValidator.field_k = 10;
                }
              }
            }
          }
          if (var4 == 4) {
            if (DefaultTextWidgetRenderer.field_b) {
              ArchiveLoadStage.clearSessionAndReloadApplet(0, AsyncUrlDownload.getActiveApplet((byte) -120));
            } else {
              TextFieldValidator.field_k = 10;
              PendingRankingRequest.field_k = true;
            }
          }
          if (var4 == 5) {
            GameMenuPage.openQuitPage(param1 ^ 104, AsyncUrlDownload.getActiveApplet((byte) -120));
          }
          if (6 == var4 &&
            GuestLoginAndTutorialState.field_b) {
            TextFieldValidator.field_k = 10;
          }
          if (var4 == 7) {
            GameAppletShell.openServerListPage(AsyncUrlDownload.getActiveApplet((byte) -120), -6407);
          }
          if (var4 == 8) {
            ArchiveLoadStage.clearSessionAndReloadApplet(~param1, AsyncUrlDownload.getActiveApplet((byte) -120));
          }
          if (var4 == 9) {
            MembershipAndSupportLinks.openSupportPage(AsyncUrlDownload.getActiveApplet((byte) -120), 1);
          }
          if (var4 == 10) {
            GameOutputPacketState.field_b.writeCipheredByte(17, 89);
          }
          if (var4 == 11) {
            AccountModalState.reloadAppletPage(param1 + 12980, AsyncUrlDownload.getActiveApplet((byte) -120));
          }
          if (var4 == 12) {
            AlphaWidgetContainer.openAppletRelativePage(Bzip2State.getStartupStatusText(-103), (byte) 53, AsyncUrlDownload.getActiveApplet((byte) -120));
          }
          if (var4 == 13) {
            try {
              if (null == MenuSelectionInput.field_e) {
                MenuSelectionInput.field_e = new AsyncUrlDownload(SpriteDecodeOffsetsAndPlatformState.field_c, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (MenuSelectionInput.field_e.pollDownloadCompletion(param1 - 3)) {
                var12 = MenuSelectionInput.field_e.getDownloadedResponse(5);
                if (var12 == null) {
                  var9 = (String) null;
                  ClientNoticeText.discardCountryListResponse(-1, (String) null);
                } else {
                  var7 = GrowableIntArray.decodeCp1252String(var12.position, 0, 0, var12.payload);
                  ClientNoticeText.discardCountryListResponse(param1 + 0, var7);
                }
                MenuSelectionInput.field_e = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              MouseWheelInput.reportClientError((byte) -13, (Throwable) ((Object) var5), "S1");
              ClientNoticeText.discardCountryListResponse(param1 + 0, (String) null);
              MenuSelectionInput.field_e = null;
            }
          }
          if (var4 == 15) {
            TextFieldValidator.field_k = 10;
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

    private final void enablePacketFour(int param0) {
        ThreeSliceButtonPainter.field_w[4] = true;
        if (param0 != 18495) {
          this.field_z = false;
        }
    }

    private final void enablePacketOne(int param0) {
        if (param0 > -61) {
          this.field_y = 25;
        }
        ThreeSliceButtonPainter.field_w[1] = true;
    }

    final static void increaseSoundEffectsVolume(boolean param0) {
        int var1 = 0;
        if (TickSliderPainter.field_f >= 224) {
          GamePacketAndEffectsSupport.setSoundEffectsVolume(256, (byte) -118);
        } else {
          var1 = TickSliderPainter.field_f % 32;
          GamePacketAndEffectsSupport.setSoundEffectsVolume(-var1 + TickSliderPainter.field_f + 32, (byte) -127);
        }
        if (!param0) {
          field_x = (int[]) null;
        }
    }

    final void dispatchCommonPacket(byte param0) {
        int discarded$0 = 0;
        boolean stackIn_34_0 = false;
        int var2;
        ChatMessage var3;
        int var4;
        var4 = OrbDefence.field_D ? 1 : 0;
        var2 = CircularSliderPainter.field_l;
        if (var2 < 64 &&
          ThreeSliceButtonPainter.field_w[var2]) {
          if (param0 > -108) {
            discarded$0 = this.processAccountUiActions(false, 60, true);
          }
          if (var2 == 0) {
            return;
          }
          if (1 != var2) {
            if (2 == var2) {
              GameOutputPacketState.handleHighscoreResponsePacket((byte) 68);
            } else {
              if (var2 == 3) {
                DefencePlayerState.handleAchievementServiceReply(122);
              } else {
                if (var2 != 4) {
                  if (var2 != 5) {
                    if (var2 == 6) {
                      ArchiveLoadStage.handleRankingResponse(90);
                    } else {
                      if (var2 != 7) {
                        if (var2 != 8) {
                          if (16 != var2) {
                            if (11 != var2 &&
                              12 != var2) {
                              if (var2 == 13) {
                                WhirlpoolHasher.handleFriendListPacket(-48);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenUrlPacket(-119);
                                return;
                              }
                              if (var2 == 18) {
                                IterableNodeHashTable.clearConnectionFlagAndReadByte(117);
                                return;
                              }
                              MouseWheelInput.reportClientError((byte) -13, (Throwable) null, "MGS1: " + StatefulWidgetPainter.formatIncomingPacketDiagnostics(true));
                              GameSocketAndNoticeTextSupport.closeGameSocket(104);
                              return;
                            }
                            stackIn_34_0 = (var2 == 12);
                            var3 = QuickChatPhrase.readIncomingChatMessage(stackIn_34_0, (byte) -53);
                            MembershipBenefitsScreen.appendUniqueChatMessage(var3, (byte) 126);
                          } else {
                            WeightedLruCache.readUpdatedDisplayName(-122);
                          }
                        } else {
                          PendingIntegerLookup.decodeAndQueueReflectionCheck(NetworkArchiveRequest.field_t, GameAppletShell.field_c, -31, SpriteDecodeOffsetsAndPlatformState.field_c);
                        }
                      } else {
                        this.readSessionCookieUpdate(-22);
                      }
                    }
                  } else {
                    StandardContentDialog.handleBinarySubmissionResponse(false);
                  }
                } else {
                  LookupResponseEntry.handleLookupServiceResponse(554553416);
                }
              }
            }
          } else {
            StartupMeshAndSettingsSupport.handleValueAcknowledgement(-51);
          }
          return;
        }
        MouseWheelInput.reportClientError((byte) -13, (Throwable) null, "MGS2: " + StatefulWidgetPainter.formatIncomingPacketDiagnostics(true));
        GameSocketAndNoticeTextSupport.closeGameSocket(102);
    }

    private final void readAppletParameters(int param0, int param1, int param2, String param3, int param4) {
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
        int var9 = 0;
        String var10 = null;
        String var11 = null;
        try {
          try {
            if (!this.allowAppletStartup(1)) {
              return;
            }
            this.field_n = this.getCodeBase().getHost();
            var6 = this.field_n.toLowerCase();
            stackIn_8_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_z = stackIn_8_1;
            this.field_q = Integer.parseInt(this.getParameter("gameport1"));
            this.field_p = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_y = Integer.parseInt(var7);
            }
            this.field_s = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_w = Long.parseLong(this.getParameter("instanceid"));
            this.field_t = this.getParameter("member").equals("yes");
            var9 = 66 % ((param1 + 49) / 55);
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_A = Integer.parseInt(var8);
            }
            if (this.field_A >= 5) {
              this.field_A = 0;
            }
            var10 = this.getParameter("affid");
            if (var10 != null) {
              this.field_o = Integer.parseInt(var10);
            }
            field_v = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(-10291, this.field_s, param4, param2, param0, param3, 32);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var11 = (String) null;
            MouseWheelInput.reportClientError((byte) -13, (Throwable) ((Object) var6_ref), (String) null);
            this.showErrorPage(110, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_23_0 = var6_ref2;
          stackIn_23_1 = new StringBuilder().append("ph.GA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param4).append(')').toString());
        }
    }

    final int reconnectAndResendRequests(int param0) {
        int var2;
        if (param0 != 7) {
          return -15;
        }
        var2 = this.attemptReconnect(-10125);
        if (var2 == 0 ||
          var2 == 1) {
          if (ThreeSliceButtonPainter.field_w[1]) {
            ImageProducerRasterBuffer.resendPendingValueRequests((byte) -34, 2);
          }
          if (ThreeSliceButtonPainter.field_w[2]) {
            AccountServiceResult.resendHighscoreSubmissionsAndLeaderboardRequests(3, 7287);
          }
          if (ThreeSliceButtonPainter.field_w[3]) {
            ClientResourceSupport.resendPendingAchievementRequests(4, 113);
          }
          if (ThreeSliceButtonPainter.field_w[4]) {
            FrameClockAndArchiveSupport.resendPendingLookupRequests(5, (byte) 21);
          }
          if (ThreeSliceButtonPainter.field_w[5]) {
            MusicPatch.resendPendingServiceAndAwardRequests((byte) -74, 6);
          }
          if (ThreeSliceButtonPainter.field_w[6]) {
            QuickChatPhraseLoader.resendPendingRankingRequests(param0 + 15961, 7);
          }
          if (ThreeSliceButtonPainter.field_w[8]) {
            ThreeSliceButtonPainter.initializeReflectionCheckQueue(0);
          }
        }
        return var2;
    }

    final void serviceFramework(int param0, boolean param1) {
        int stackIn_23_0 = 0;
        String stackIn_103_0 = null;
        int stackIn_103_1 = 0;
        boolean stackIn_104_2 = false;
        boolean stackIn_107_3;
        int stackIn_135_0 = 0;
        int var3;
        java.awt.Dimension var4_ref_java_awt_Dimension;
        int var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = OrbDefence.field_D ? 1 : 0;
        if (null != StartupMeshesAndDisplayCapabilities.field_b) {
          if (PacketBuffer.field_k == null) {
            var6 = RegistrationAgreementPane.getFrameOrAppletContainer(4);
            var4_ref_java_awt_Dimension = var6.getSize();
            StartupMeshesAndDisplayCapabilities.field_b.setRequestedSize(14592, var4_ref_java_awt_Dimension.height, var4_ref_java_awt_Dimension.width);
          }
          StartupMeshesAndDisplayCapabilities.field_b.updateViewport((byte) 112);
        }
        CircularSliderPainter.snapshotKeyboardInput(-128);
        PacketBuffer.snapshotInputForFrame((byte) -107);
        if (!PasswordTextPainter.shouldShowStartupOrLogin((byte) -126) &&
          11 != TextFieldValidator.field_k) {
          HuffmanDecoder.processFullscreenDialogInput((byte) 109);
        }
        if (null != PendingValueRequest.field_i) {
          CheckboxWidget.field_K = PendingValueRequest.field_i.pollRotation(1);
        }
        if (GameSocketState.isGameSocketLoggedIn(23236)) {
          var3 = 1200 * PendingTurretShot.getTargetFrameRate((byte) 84);
          if (this.field_r ||
            !(var3 >= DefenceRun.getTicksSinceKeyboardInput((byte) 8)) &&
            !(var3 >= MouseInactivitySupport.getTicksSinceMouseInput(-16733))) {
            this.field_r = false;
            GameSocketAndNoticeTextSupport.closeGameSocket(111);
            ProxySocketConnector.enterConnectionLostState((byte) 42);
            BitPacketBuffer.showLobbyDialog(QuickChatPhrase.field_m, (byte) -79, 2);
            AppletBrowserSupport.checkClientGuardDivisor(-92);
            MeshMaterial.field_a = true;
            SharedInterfaceResources.field_c = 15000L + ClientClockAndIntroState.correctedCurrentTimeMillis(-103);
          }
        }
        if (-1 == DualLinkNode.field_j ||
          DualLinkNode.field_j == 0) {
          stackIn_23_0 = (-1 != DualLinkNode.field_j) ? 0 : 1;
          var3Lifetime1 = stackIn_23_0;
          DualLinkNode.field_j = ClientNetworkPump.pollArchiveNetwork((byte) 117);
          if (var3Lifetime1 != 0 &&
            DualLinkNode.field_j == 0 &&
            TextFieldValidator.field_k == 11 &&
            !ModalDialog.needsGameLogin(true)) {
            ConnectionDialogSupport.handleConnectionResultDialog(false);
          }
          if (-1 != DualLinkNode.field_j &&
            DualLinkNode.field_j != 0) {
            SharedInterfaceResources.field_c = ClientClockAndIntroState.correctedCurrentTimeMillis(123) + 15000L;
          }
        }
        if (-1 != DualLinkNode.field_j &&
          DualLinkNode.field_j != 0) {
          if (10 <= RasterStateSnapshot.field_n) {
            if (TextFieldValidator.field_k >= 10) {
              ProxySocketConnector.enterConnectionLostState((byte) -86);
              if (DualLinkNode.field_j != 3) {
                if (DualLinkNode.field_j == 4) {
                  BitPacketBuffer.showLobbyDialog(TilePathMinHeap.field_h, (byte) 109, 256);
                } else {
                  if (DualLinkNode.field_j == 2) {
                    BitPacketBuffer.showLobbyDialog(FrameClockAndArchiveSupport.field_a, (byte) -118, 256);
                  } else {
                    if (DualLinkNode.field_j != 5) {
                      BitPacketBuffer.showLobbyDialog(NodeHashTableIterator.field_h, (byte) 63, 256);
                    } else {
                      BitPacketBuffer.showLobbyDialog(WeightedCacheEntry.field_k, (byte) -82, 5);
                    }
                  }
                }
              } else {
                BitPacketBuffer.showLobbyDialog(DualLinkNode.field_i, (byte) -127, 256);
              }
              MeshMaterial.field_a = true;
            }
          } else {
            if (DualLinkNode.field_j != 3) {
              if (DualLinkNode.field_j != 4) {
                if (DualLinkNode.field_j != 2) {
                  if (5 != DualLinkNode.field_j) {
                    this.showErrorPage(119, "js5connect");
                  } else {
                    this.showErrorPage(99, "outofdate");
                  }
                } else {
                  this.showErrorPage(124, "js5connect_full");
                }
              } else {
                this.showErrorPage(125, "js5io");
              }
            } else {
              this.showErrorPage(101, "js5crc");
            }
          }
        }
        if ((-1 != DualLinkNode.field_j &&
          DualLinkNode.field_j != 0 ||
          ModalDialog.needsGameLogin(true)) &&
          ClientClockAndIntroState.correctedCurrentTimeMillis(-125) >= SharedInterfaceResources.field_c) {
          MeshMaterial.field_a = false;
          if (DualLinkNode.field_j != -1 &&
            0 != DualLinkNode.field_j) {
            DualLinkNode.field_j = -1;
            EmailLoginCredentials.resetArchiveSocketRetryCounters(24060);
          }
        }
        if (0 == DualLinkNode.field_j &&
          !ModalDialog.needsGameLogin(true)) {
          FixedPointCosineSupport.field_d = false;
        }
        if (RasterStateSnapshot.field_n == 0 &&
          LoginPacketSupport.tryLoadArchiveMasterIndex((byte) -2)) {
          RasterStateSnapshot.field_n = 1;
        }
        if (RasterStateSnapshot.field_n == 1) {
          if (ArchiveRequest.field_m != 0) {
            AccountNameAndContactState.field_a = GameArchiveAndDisplayNameSupport.openGameResourceArchive(BufferedSocket.field_e, -32585);
          }
          ChatMessage.field_g = GuestPlayConfirmationForm.createStartupResourceArchive(48, true, false, ValidatedTextField.field_V, 1);
          ClientResourceSupport.field_b = GuestPlayConfirmationForm.createStartupResourceArchive(48, true, false, ProgressDialog.field_Q, 1);
          DebouncedFieldValidator.field_b = GuestPlayConfirmationForm.createStartupResourceArchive(48, true, false, HandshakeAndMouseInputState.field_b, 1);
          TilePathCandidate.field_b = ChatMessage.field_g;
          RasterStateSnapshot.field_n = 2;
          GameAppletShell.field_d = ClientResourceSupport.field_b;
        }
        if (RasterStateSnapshot.field_n == 2) {
          if (null != AccountNameAndContactState.field_a &&
            AccountNameAndContactState.field_a.ensureIndexLoaded(-1)) {
            if (!AccountNameAndContactState.field_a.hasGroupName((byte) -84, "")) {
              AccountNameAndContactState.field_a = null;
            } else {
              if (AccountNameAndContactState.field_a.tryLoadGroupByName((byte) -61, "")) {
                SharedInterfaceResources.loadSharedInterfaceText((byte) 116, AccountNameAndContactState.field_a);
                AccountNameAndContactState.field_a = null;
                SoundCache.resetFrameTiming(42);
              }
            }
          }
          if (null == AccountNameAndContactState.field_a) {
            RasterStateSnapshot.field_n = 3;
          }
        }
        if (RasterStateSnapshot.field_n == 3 &&
          LogoRotationSupport.areStartupUiAssetsReady(1, ChatMessage.field_g, DebouncedFieldValidator.field_b, ClientResourceSupport.field_b) &&
          SpriteGeometry.tryLoadAllArchiveGroups(DebouncedFieldValidator.field_b, 26810)) {
          CachedArchiveSource.clearStartupResourceReferences(22176);
          IterableNodeHashTable.runStartupConnectionGuard(-96);
          GameConnectionPhase.field_e = AccountNameAndLevelPreviewSupport.field_c;
          GuestLoginAndTutorialState.field_b = false;
          HighscoreTable.initializeAccountUiAssets(ClientResourceSupport.field_b, (byte) 33, DebouncedFieldValidator.field_b, DefaultTextWidgetRenderer.field_b, ChatMessage.field_g);
          if (HighscoreTable.field_k ||
            null != LoginPacketSupport.field_b) {
            stackIn_103_0 = LoginPacketSupport.field_b;
            stackIn_103_1 = 33;
            stackIn_104_2 = !(HighscoreTable.field_k);
            stackIn_107_3 = !(HighscoreTable.field_k);
            GuestPlayConfirmationForm.showLoginDialogWithIntGuard(stackIn_103_0, stackIn_103_1, stackIn_104_2, stackIn_107_3);
          }
          if (field_v) {
            SingleChildWidgetContainer.resetDialogsAndQueueAccountAction(4);
          }
          if (null == CanvasRenderingSupport.field_a) {
            CanvasRenderingSupport.field_a = PendingIntegerLookup.getStartupPcmMixer(false);
            HuffmanDecoder.field_d = RichTextWidget.getAudioBufferDurationMillis(2);
          }
          TrackedSoundEffect.initializeStartupLogoAssets(CanvasRenderingSupport.field_a, DebouncedFieldValidator.field_b, HuffmanDecoder.field_d, 1000);
          ChatMessage.field_g = null;
          DebouncedFieldValidator.field_b = null;
          ClientResourceSupport.field_b = null;
          UiWidget.checkAppletUsernameParameter(127, (java.applet.Applet) (this));
          SoundCache.resetFrameTiming(99);
          RasterStateSnapshot.field_n = 10;
        }
        if (RasterStateSnapshot.field_n == 10) {
          if (ArchiveRequest.field_m != 0) {
            PasswordTextPainter.field_x = GameArchiveAndDisplayNameSupport.openGameResourceArchive(UiWidget.field_p, -32585);
          }
          RasterStateSnapshot.field_n = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (RasterStateSnapshot.field_n == 11) {
          if (null != PasswordTextPainter.field_x && (!PasswordTextPainter.field_x.ensureIndexLoaded(-1) ||
            !PasswordTextPainter.field_x.tryLoadAllGroups(7715))) {
            TilePathCandidate.setStartupProgressText(0.0f, FrameClockAndArchiveSupport.formatArchiveLoadingProgress(PasswordTextPainter.field_x, AccountNameValidationResult.field_e, CanvasRenderingSupport.field_b, (byte) 32), (byte) 105);
            decompiledFrameRemainder0 = false;
          }
          else {
            ChatAndAccountNameSupport.field_b = true;
            RasterStateSnapshot.field_n = 12;
          }
        }
        if (RasterStateSnapshot.field_n == 12 &&
          !ChatAndAccountNameSupport.field_b) {
          RasterStateSnapshot.field_n = 13;
        }
        var3Lifetime2 = 81 % ((55 - param0) / 43);
        if (RasterStateSnapshot.field_n == 13) {
          var4 = 1;
          if (AccountInterfaceSupport.field_b != null) {
            stackIn_135_0 = (!AccountInterfaceSupport.field_b.pollArchiveStages(false)) ? 0 : 1;
            var4 = stackIn_135_0;
            TilePathCandidate.setStartupProgressText(AccountInterfaceSupport.field_b.field_h, AccountInterfaceSupport.field_b.field_d, (byte) 106);
          }
          if (var4 != 0) {
            RasterStateSnapshot.field_n = 20;
          }
        }
        if (!param1 &&
          WhirlpoolHasher.field_a) {
          ContentTransitionDialog.detachCanvasInputListeners(GameAppletShell.field_f, 118);
          this.recreateGameCanvas(99);
          StagedArchiveLoader.attachCanvasInputListeners(GameAppletShell.field_f, -123);
        }
        if (ThreeSliceButtonPainter.field_w[8]) {
          MenuOrbAnimation.queueReflectionCheckReplies(192);
        }
    }

    private final void enablePacketFive(int param0) {
        int discarded$0 = 0;
        if (param0 != -2) {
          discarded$0 = this.attemptReconnect(122);
        }
        ThreeSliceButtonPainter.field_w[5] = true;
    }

    final void configureOptionalPacketHandlers(boolean param0, boolean param1, boolean param2, boolean param3, boolean param4) {
        this.enableCommonPacketHandlers(18, param3);
        if (param1) {
          this.enablePacketOne(-109);
        }
        if (param2) {
          this.enablePacketTwo(3);
        }
        if (param4) {
          this.enablePacketFour(18495);
        }
        if (param0) {
          this.enablePacketFive(-2);
        }
    }

    private final void initializePacketLengths(byte param0) {
        FriendLookupAndAwardSupport.field_b[13] = -1;
        FriendLookupAndAwardSupport.field_b[10] = -1;
        FriendLookupAndAwardSupport.field_b[8] = -2;
        FriendLookupAndAwardSupport.field_b[6] = -2;
        FriendLookupAndAwardSupport.field_b[1] = 16;
        FriendLookupAndAwardSupport.field_b[7] = -1;
        FriendLookupAndAwardSupport.field_b[5] = -1;
        FriendLookupAndAwardSupport.field_b[11] = -1;
        FriendLookupAndAwardSupport.field_b[17] = -1;
        if (param0 <= 26) {
          this.handleOpenUrlPacket(-120);
        }
        FriendLookupAndAwardSupport.field_b[2] = -2;
        FriendLookupAndAwardSupport.field_b[12] = -1;
        FriendLookupAndAwardSupport.field_b[3] = -1;
        FriendLookupAndAwardSupport.field_b[18] = 1;
        FriendLookupAndAwardSupport.field_b[9] = -1;
        FriendLookupAndAwardSupport.field_b[16] = -1;
        FriendLookupAndAwardSupport.field_b[4] = -1;
    }

    final int pollAccountUiActions(boolean param0, boolean param1) {
        if (param1) {
          return -18;
        }
        return this.processAccountUiActions(true, -1, param0);
    }

    final void advanceAccountAndLoadingFlow(boolean param0) {
        int discarded$4 = 0;
        int discarded$5 = 0;
        int var3;
        boolean stackIn_11_1 = false;
        int stackIn_11_2 = 0;
        Object stackIn_12_0;
        boolean stackIn_12_3;
        var3 = OrbDefence.field_D ? 1 : 0;
        if (param0) {
          this.field_y = 12;
        }
        if (GameReadinessSupport.isGameViewReady((byte) -123)) {
          stackIn_11_1 = false;
          stackIn_11_2 = -1;
          if (PacketBuffer.field_k == null) {
            stackIn_12_0 = this;
            stackIn_12_3 = false;
          } else {
            stackIn_12_0 = this;
            stackIn_12_3 = true;
          }
          discarded$4 = this.processAccountUiActions(stackIn_11_1, stackIn_11_2, stackIn_12_3);
        } else {
          if (10 <= RasterStateSnapshot.field_n) {
            if (AccountRegistrationPanel.hasStartupIntroFinished(-108)) {
              if (TextFieldValidator.field_k != 0) {
                EditableTextField.pollAccountDialogInput(false, CheckboxWidget.field_K);
              } else {
                discarded$5 = this.processAccountUiActions(false, -1, false);
              }
            } else {
              ConnectionDialogSupport.advanceStartupLogoTick(false);
            }
          }
        }
    }

    private final int attemptReconnect(int param0) {
        int var2;
        if (this.field_h) {
          return -1;
        }
        if (!ModalDialog.needsGameLogin(true)) {
          return -1;
        }
        if (MeshMaterial.field_a) {
          return -1;
        }
        var2 = WhirlpoolHasher.pollGameLogin(this.field_z, this.field_o, -114, ClientResourceSupport.getAccountServiceIdentifier(-70), true, LoginPasswordSupport.getLoginPasswordText(4));
        if (var2 == -1) {
          return -1;
        }
        if (var2 == 0) {
          if (TextFieldValidator.field_k == 11 &&
            DualLinkNode.field_j == 0) {
            ConnectionDialogSupport.handleConnectionResultDialog(false);
          }
        } else {
          if (1 == var2) {
            if (TextFieldValidator.field_k == 11 &&
              DualLinkNode.field_j == 0) {
              ConnectionDialogSupport.handleConnectionResultDialog(false);
            }
          } else {
            if (!StandardContentDialog.field_Y) {
              this.showErrorPage(111, "reconnect");
            }
            ProxySocketConnector.enterConnectionLostState((byte) -111);
            BitPacketBuffer.showLobbyDialog(ValidationStatusWidget.field_Y, (byte) -81, var2);
            MeshMaterial.field_a = true;
            if (param0 != -10125) {
              this.enablePacketFour(-13);
            }
            SharedInterfaceResources.field_c = ClientClockAndIntroState.correctedCurrentTimeMillis(param0 ^ 10203) + 15000L;
          }
        }
        return var2;
    }

    public static void clearStaticReferences(int param0) {
        int var1 = -4 % ((param0 - 1) / 49);
        field_x = null;
    }

    protected NetworkGameClient() {
    }

    static {
        field_x = new int[8192];
    }
}
