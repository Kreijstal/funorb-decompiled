/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class NetworkGameClient extends GameAppletShell {
    private boolean field_z;
    private boolean field_r;
    private int field_p;
    static RgbSprite field_s;
    static long field_y;
    private int field_v;
    static int field_u;
    String field_o;
    private int field_m;
    private int field_t;
    static long field_n;
    private int field_A;
    private boolean field_w;
    private int field_q;
    private long field_x;

    final static void readFilePrefix(byte param0, byte[] param1, File param2, int param3) throws IOException {
        DataInputStream var4 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        Throwable decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        EOFException var5 = null;
        try {
          var4 = new DataInputStream((InputStream) ((Object) new BufferedInputStream((InputStream) ((Object) new FileInputStream(param2)))));
          if (param0 >= -107) {
            return;
          }
          try {
            var4.readFully(param1, 0, param3);
          } catch (java.io.EOFException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var5 = (EOFException) (Object) decompiledCaughtException;
          }
          var4.close();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_9_0 = var4_ref;
          stackIn_9_1 = new StringBuilder().append("d.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void setPacketTwoEnabled(boolean param0) {
        AccountRegistrationPanel.field_O[2] = param0;
    }

    public static void clearStaticReferences(byte param0) {
        field_s = null;
        int var1 = -80 % ((-65 - param0) / 37);
    }

    final void initializeFramework(int param0, boolean param1, int param2, int param3, int param4, boolean param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        if (!param5) {
          MissionSelectAndCp1252Support.field_c = this.field_t;
          TextIdentifierCredentials.initializeLocalizedStartupLabels(-29828, MissionSelectAndCp1252Support.field_c);
          PendingBinarySubmission.initializeGameConnectionState(param3, param1, GamePacketDiagnostics.field_b, this.field_v, 5000, this.field_q, MissionSelectAndCp1252Support.field_c, 5000, this.field_m, this.field_x, this.field_o, -40, this.field_p, this.field_z);
          OverlayMenuAndArchiveSetup.initializeArchiveServices(MissionSelectAndCp1252Support.field_c, this.field_v, GamePacketDiagnostics.field_b, this.field_p, this.field_o, this.field_q, this.field_m, param3, -1);
          CachedArchiveSource.initializePunctuationKeyMappings(-2);
          TickedSliderRenderer.field_b = LinkTextWidgetRenderer.createMouseWheelInput((byte) -55);
          CanvasInputAndScoreSubmissionSupport.attachCanvasInputListeners(GameAppletShell.field_h, 0);
          PcmResampler.field_i = param6;
          Bzip2State.field_e = param4;
          TickedSliderWidget.field_P = param7;
          AccountValidationError.field_d = param2;
          EncodedNameCredentials.field_k = param0;
          this.initializePacketLengths(12);
          HudTextAndScoreLookupSupport.clearDeclaredStaticReferences(-21931);
          return;
        }
    }

    private final void readSessionCookieUpdate(int param0) {
        String var2 = MissionMusicAndPacketState.readIncomingPacketString((byte) 99);
        if (param0 != -1431) {
          field_y = 69L;
        }
        EntityMovementAndScoreRequests.writeAppletSessionCookie(var2, BufferedRandomAccessFile.getActiveApplet(-1), (byte) 85);
    }

    final int attemptReconnect(byte param0) {
        if (this.field_i) {
          return -1;
        }
        if (!EditableTextField.canProcessAccountUi(false)) {
          return -1;
        }
        if (ReflectionCheckPacketReader.field_d) {
          return -1;
        }
        int var2 = BoundedRandomAccessFile.pollGameLoginHandshake(true, this.field_A, this.field_r, -109, SpriteGeometry.getAccountLoginIdentifier(750938499), ActiveMissionAndAudioState.getActiveAccountIdentifier(-1));
        if (-1 == var2) {
          return -1;
        }
        if (var2 == 0 ||
          var2 == 1) {
          if (11 == RememberedLoginMethod.field_c &&
            DraggableWidgetContainer.field_H == 0) {
            StripedProgressWidget.showAccountConnectionResult((byte) -90);
          }
          return var2;
        }
        if (!WidgetTheme.field_b) {
          this.showErrorPage(3904, "reconnect");
        }
        if (param0 != -75) {
          this.field_t = 120;
        }
        MenuWidgetNode.updateAccountProgressScreen(true);
        TextIdentifierCredentials.showLoginResult(var2, PasswordTextWidgetRenderer.field_x, (byte) 65);
        ReflectionCheckPacketReader.field_d = true;
        DiskCacheWorker.field_c = 15000L + CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
        return var2;
    }

    private final void enableDefaultPacketHandlers(boolean param0, byte param1) {
        if (param1 == 30) {
          AccountRegistrationPanel.field_O[18] = true;
          AccountRegistrationPanel.field_O[0] = true;
          AccountRegistrationPanel.field_O[17] = true;
          AccountRegistrationPanel.field_O[16] = true;
          AccountRegistrationPanel.field_O[8] = param0;
          AccountRegistrationPanel.field_O[7] = true;
          AccountRegistrationPanel.field_O[3] = true;
          return;
        }
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 != -1) {
          return -52;
        }
        return this.processAccountUiActions(true, -1, param0);
    }

    private final void enablePacketOne(int param0) {
        if (param0 != 24293) {
          field_s = (RgbSprite) null;
        }
        AccountRegistrationPanel.field_O[1] = true;
    }

    private final void readBrowserMessagePacket(int param0) {
        int var2 = AsyncUrlDownload.field_g.readUnsignedByte(32270);
        int var3 = param0 != (1 & var2) ? 1 : 0;
        int var4 = -1 + PendingScoreSubmission.field_q;
        byte[] var5 = new byte[var4];
        AsyncUrlDownload.field_g.readCipheredBytes(0, var4, var5, (byte) 82);
        ArchiveIndex.openExternalUrl(BufferedRandomAccessFile.getActiveApplet(-1), PcmResampler.decodeCp1252Bytes(125, var5), (byte) -97, var3 != 0);
    }

    private final void readAppletParameters(int param0, String param1, int param2, int param3, byte param4) {
        boolean stackIn_9_1 = false;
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
            if (!this.allowAppletStartup(-64)) {
              return;
            }
            this.field_o = this.getCodeBase().getHost();
            var6 = this.field_o.toLowerCase();
            if (param4 > -21) {
              this.pollAccountUiActions(true, 87);
            }
            stackIn_9_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_r = stackIn_9_1;
            this.field_v = Integer.parseInt(this.getParameter("gameport1"));
            this.field_m = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_q = Integer.parseInt(var7);
            }
            this.field_p = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_x = Long.parseLong(this.getParameter("instanceid"));
            this.field_z = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_t = Integer.parseInt(var8);
            }
            if (this.field_t >= 5) {
              this.field_t = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_A = Integer.parseInt(var9);
            }
            SecondaryNodeDequeIterator.field_b = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(param3, param2, 32, (byte) 121, param0, param1, this.field_p);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            PendingHighscoreLookup.reportClientError((byte) -120, (String) null, (Throwable) ((Object) var6_ref));
            this.showErrorPage(3904, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_26_0 = var6_ref2;
          stackIn_26_1 = new StringBuilder().append("d.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void configureGamePacketHandlers(boolean param0, byte param1, boolean param2, boolean param3, boolean param4) {
        this.enableDefaultPacketHandlers(false, (byte) 30);
        if (param3) {
          this.enablePacketOne(24293);
        }
        int var6 = 82 % ((-26 - param1) / 38);
        if (param2) {
          this.setPacketTwoEnabled(true);
        }
        if (param0) {
          this.enablePacketFour((byte) -56);
        }
        if (param4) {
          this.enablePacketFive((byte) 97);
        }
    }

    private final void enablePacketFive(byte param0) {
        AccountRegistrationPanel.field_O[5] = true;
        if (param0 != 97) {
          NetworkGameClient.clearStaticReferences((byte) -39);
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
          Boolean var10 = null;
          PacketBuffer var11 = null;
          int var5_intLifetime1;
          int var5_intLifetime2;
          var8 = HostileSpawn.field_I ? 1 : 0;
          var4 = ContactListEntry.pollAccountScreen(AccountValidationError.field_c, 118, MissionSelectAndCp1252Support.field_c, param2);
          if (param1 == ~var4) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = InfestStationMissionScript.pollAccountLookup(TextIdentifierCredentials.buildEmailLookupIdentifier(false), SecondaryNodeDequeIterator.buildAccountNameLookupIdentifier(-109), 29280);
            if (-1 != var5_int) {
              QuickChatPhraseDefinition.handleAccountCreationResponse(CanvasInputAndScoreSubmissionSupport.field_a, PasswordTextWidgetRenderer.field_x, 0, var5_int);
              CanvasInputAndScoreSubmissionSupport.field_a = null;
              PasswordTextWidgetRenderer.field_x = null;
            }
            var10 = VerticalScrollbar.getEmailAvailabilityReply(-11401);
            if (var10 != null) {
              RichTextWidget.completeEmailAvailabilityRequest(75, var10.booleanValue());
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = VerticalScrollbar.pollAccountCreation(CursorNodeHashTable.getCurrentEmailIdentifier((byte) 93), this.field_A, CheckboxWidget.getRegistrationUpdatesOptIn(-1), ActiveMissionAndAudioState.getActiveAccountIdentifier(-1), SecondaryNodeDequeIterator.getRegistrationAge(param1 - 125), (byte) -8, SpriteGeometry.getAccountLoginIdentifier(param1 ^ -750938500));
            if (var5_intLifetime1 != -1) {
              WidgetStyleLayer.showAccountCreationResult(26991, PasswordTextWidgetRenderer.field_x, CanvasInputAndScoreSubmissionSupport.field_a, var5_intLifetime1);
              PasswordTextWidgetRenderer.field_x = null;
              CanvasInputAndScoreSubmissionSupport.field_a = null;
            }
          }
          if (var4 == 3) {
            if (DraggableWidgetContainer.field_H != -1 &&
              DraggableWidgetContainer.field_H != 0) {
              DraggableWidgetContainer.field_H = -1;
              NanoFrameTimer.resetAccountConnectionRetries(true);
            }
            if (param0) {
              ReflectionCheckPacketReader.field_d = false;
            } else {
              var5_intLifetime2 = BoundedRandomAccessFile.pollGameLoginHandshake(false, this.field_A, this.field_r, -124, SpriteGeometry.getAccountLoginIdentifier(750938499), ActiveMissionAndAudioState.getActiveAccountIdentifier(-1));
              if (var5_intLifetime2 != -1) {
                if (0 != var5_intLifetime2) {
                  TextIdentifierCredentials.showLoginResult(var5_intLifetime2, PasswordTextWidgetRenderer.field_x, (byte) 51);
                  PasswordTextWidgetRenderer.field_x = null;
                } else {
                  AccountCreationResultPanel.field_yb = LoginPanelAndScoreState.field_d;
                  StripedProgressWidget.showAccountConnectionResult((byte) -86);
                  DirectByteStorage.field_k = false;
                  RememberedLoginMethod.field_c = 10;
                }
              }
            }
          }
          if (var4 == 4) {
            if (ArchiveIndex.field_g) {
              BitWidthAndAppletSessionSupport.clearAppletSessionAndReload(BufferedRandomAccessFile.getActiveApplet(-1), 2429);
            } else {
              DirectByteStorage.field_k = true;
              RememberedLoginMethod.field_c = 10;
            }
          }
          if (var4 == 5) {
            StartupLogoAndProgressDisplay.openQuitPage(param1 ^ -64, BufferedRandomAccessFile.getActiveApplet(-1));
          }
          if (6 == var4 &&
            EmailFormatValidator.field_r) {
            RememberedLoginMethod.field_c = 10;
          }
          if (var4 == 7) {
            PendingByteArrayRead.openServerListPage(BufferedRandomAccessFile.getActiveApplet(param1 + 0), (byte) 41);
          }
          if (var4 == 8) {
            BitWidthAndAppletSessionSupport.clearAppletSessionAndReload(BufferedRandomAccessFile.getActiveApplet(-1), 2429);
          }
          if (9 == var4) {
            BufferedSocket.openSupportPage(BufferedRandomAccessFile.getActiveApplet(-1), 200);
          }
          if (var4 == 10) {
            AccountRequestIdentifier.field_b.writeCipheredByte(19319, 17);
          }
          if (var4 == 11) {
            TormentMissionScript.reloadAppletPage((byte) -98, BufferedRandomAccessFile.getActiveApplet(-1));
          }
          if (var4 == 12) {
            StandardContentDialog.openAppletRelativePage(-320, QuickChatPhraseDefinition.getRequestedAccountPage(param1 + 71), BufferedRandomAccessFile.getActiveApplet(-1));
          }
          if (var4 == 13) {
            try {
              if (ClientAwtAndPacketSupport.field_c == null) {
                ClientAwtAndPacketSupport.field_c = new AsyncUrlDownload(GamePacketDiagnostics.field_b, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (ClientAwtAndPacketSupport.field_c.pollDownloadCompletion(24)) {
                var11 = ClientAwtAndPacketSupport.field_c.getDownloadedResponse((byte) 124);
                if (var11 == null) {
                  ValidationStatusIcon.onCountryListResponse((String) null, param1 ^ 10602);
                } else {
                  var7 = PasswordValidator.decodeCp1252String(var11.field_n, 0, (byte) -120, var11.field_i);
                  ValidationStatusIcon.onCountryListResponse(var7, -10603);
                }
                ClientAwtAndPacketSupport.field_c = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              PendingHighscoreLookup.reportClientError((byte) -117, "S1", (Throwable) ((Object) var5));
              var9 = (String) null;
              ValidationStatusIcon.onCountryListResponse((String) null, -10603);
              ClientAwtAndPacketSupport.field_c = null;
            }
          }
          if (15 == var4) {
            RememberedLoginMethod.field_c = 10;
          }
          if (16 == var4) {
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
        int discarded$1 = 0;
        int discarded$2 = 0;
        int var3 = HostileSpawn.field_I ? 1 : 0;
        if (MidiNoteMask.isStartupPastInitialLoading(-95)) {
          discarded$1 = this.processAccountUiActions(false, param0 ^ 12751, ImageProducerRasterBuffer.field_q != null ? true : false);
        } else {
          if (AxisScrollbar.field_Kb < 10) {
          } else {
            if (!ArchiveProvider.hasStartupIntroFinished(27301)) {
              TileLightingAndSpriteDecoding.advanceStartupLogoTimer(true);
            } else {
              if (0 != RememberedLoginMethod.field_c) {
                AccountValidationAndPacketSupport.updateAccountScreenInput((byte) 112, AccountValidationError.field_c);
              } else {
                discarded$2 = this.processAccountUiActions(false, param0 + 12751, false);
              }
            }
          }
        }
        if (param0 != -12752) {
          this.readBrowserMessagePacket(-31);
        }
    }

    final void dispatchCommonPacket(byte param0) {
        boolean stackIn_22_0 = false;
        boolean stackIn_23_1 = false;
        int var2;
        int var3;
        AccountSessionSnapshot var4;
        int var5;
        var5 = HostileSpawn.field_I ? 1 : 0;
        var2 = 102 % ((45 - param0) / 58);
        var3 = ImageProducerRasterBuffer.field_k;
        if (var3 < 64 &&
          AccountRegistrationPanel.field_O[var3]) {
          if (0 == var3) {
            return;
          }
          if (var3 == 1) {
            TriangleRasterizer.readPendingRequestAcknowledgement(-4309);
          } else {
            if (var3 != 2) {
              if (var3 == 3) {
                AccountServicePacketHandlers.readAchievementAndIntegerArrayReply(-20785);
              } else {
                if (var3 == 4) {
                  RichTextLayout.readIntegerRecordResponse((byte) 65);
                } else {
                  if (var3 != 5) {
                    if (var3 == 6) {
                      IntHashTable.readLeaderboardRankingResponse(1);
                    } else {
                      if (var3 == 7) {
                        this.readSessionCookieUpdate(-1431);
                      } else {
                        if (var3 != 8) {
                          if (var3 == 16) {
                            AchievementNotification.readPlayerDisplayName((byte) 118);
                          } else {
                            if (var3 != 11 &&
                              var3 != 12) {
                              if (var3 == 13) {
                                GridPoint.readSocialListUpdate((byte) 102);
                                return;
                              }
                              if (17 == var3) {
                                this.readBrowserMessagePacket(0);
                                return;
                              }
                              if (18 == var3) {
                                DiskCacheWorker.readChatAvailabilityReply((byte) -6);
                                return;
                              }
                              PendingHighscoreLookup.reportClientError((byte) -121, "MGS1: " + GamePacketDiagnostics.formatGamePacketDiagnostics((byte) -123), (Throwable) null);
                              MenuWidget.closeGameConnection((byte) 81);
                              return;
                            }
                            stackIn_22_0 = true;
                            stackIn_23_1 = (var3 == 12);
                            var4 = BinarySubmissionAndPickupResources.readChatMessage(stackIn_22_0, stackIn_23_1);
                            TextLayout.appendUniqueChatMessage(var4, true);
                          }
                        } else {
                          ReflectionCheckPacketReader.readReflectionCheckRequest(29821, AsyncUrlDownload.field_g, GamePacketDiagnostics.field_b, PendingScoreSubmission.field_q);
                        }
                      }
                    }
                  } else {
                    HuffmanDecoder.readDataRequestResponse(2);
                  }
                }
              }
            } else {
              PacketBuffer.readHighscoreResponse(64);
            }
          }
          return;
        }
        PendingHighscoreLookup.reportClientError((byte) -122, "MGS2: " + GamePacketDiagnostics.formatGamePacketDiagnostics((byte) -125), (Throwable) null);
        MenuWidget.closeGameConnection((byte) 77);
    }

    private final void initializePacketLengths(int param0) {
        ReflectionCheckRequest.field_l[11] = -1;
        ReflectionCheckRequest.field_l[3] = -1;
        ReflectionCheckRequest.field_l[param0] = -1;
        ReflectionCheckRequest.field_l[8] = -2;
        ReflectionCheckRequest.field_l[18] = 1;
        ReflectionCheckRequest.field_l[1] = 16;
        ReflectionCheckRequest.field_l[16] = -1;
        ReflectionCheckRequest.field_l[17] = -1;
        ReflectionCheckRequest.field_l[7] = -1;
        ReflectionCheckRequest.field_l[2] = -2;
        ReflectionCheckRequest.field_l[9] = -1;
        ReflectionCheckRequest.field_l[10] = -1;
        ReflectionCheckRequest.field_l[13] = -1;
        ReflectionCheckRequest.field_l[4] = -1;
        ReflectionCheckRequest.field_l[6] = -2;
        ReflectionCheckRequest.field_l[5] = -1;
    }

    final void serviceFramework(boolean param0, int param1) {
        int stackIn_23_0 = 0;
        boolean stackIn_102_0 = false;
        boolean stackIn_105_1 = false;
        int stackIn_136_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = HostileSpawn.field_I ? 1 : 0;
        if (ViewportSizingState.field_c != null) {
          if (null == ImageProducerRasterBuffer.field_q) {
            var6 = SpriteLoadingAndHighscoreSupport.getAppletContainer((byte) -31);
            var4 = var6.getSize();
            ViewportSizingState.field_c.setRequestedSize(var4.height, 1, var4.width);
          }
          ViewportSizingState.field_c.updateViewport(true);
        }
        RasterAndKeyboardOperations.publishKeyboardState(-113);
        GameAppletShell.snapshotMouseInput(false);
        if (!ScoreLookupAndRoutefindingState.shouldShowStartupProgress((byte) -97) &&
          11 != RememberedLoginMethod.field_c) {
          CheckboxWidget.processFullscreenDialogInput(param1 - 9769);
        }
        if (null != TickedSliderRenderer.field_b) {
          AccountValidationError.field_c = TickedSliderRenderer.field_b.pollRotation((byte) 60);
        }
        if (ConnectionAndRoutefindingState.isGameConnectionEstablished(50)) {
          var3 = 1200 * RasterAndMixerState.getConfiguredTickRate((byte) -63);
          if (this.field_w ||
            !(ProxySocketFactory.getKeyboardIdleTicks(9) <= var3) &&
            !(AccountNameAndAchievementSupport.getMouseSnapshotCount(36) <= var3)) {
            this.field_w = false;
            MenuWidget.closeGameConnection((byte) 68);
            MenuWidgetNode.updateAccountProgressScreen(true);
            TextIdentifierCredentials.showLoginResult(2, CheckboxWidget.field_G, (byte) 110);
            PositionalAmbientSoundLoop.resetClipLeftOnGuardMismatch((byte) 111);
            ReflectionCheckPacketReader.field_d = true;
            DiskCacheWorker.field_c = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80) + 15000L;
          }
        }
        if (DraggableWidgetContainer.field_H == -1 ||
          0 == DraggableWidgetContainer.field_H) {
          stackIn_23_0 = (DraggableWidgetContainer.field_H != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_23_0;
          DraggableWidgetContainer.field_H = AccountCreationProgress.pollAccountCreationProgress(param1 ^ 9768);
          if (var3Lifetime1 != 0 &&
            DraggableWidgetContainer.field_H == 0 &&
            RememberedLoginMethod.field_c == 11 &&
            !EditableTextField.canProcessAccountUi(false)) {
            StripedProgressWidget.showAccountConnectionResult((byte) -104);
          }
          if (-1 != DraggableWidgetContainer.field_H &&
            DraggableWidgetContainer.field_H != 0) {
            DiskCacheWorker.field_c = 15000L + CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
          }
        }
        if (DraggableWidgetContainer.field_H != -1 &&
          0 != DraggableWidgetContainer.field_H) {
          if (AxisScrollbar.field_Kb >= 10) {
            if (RememberedLoginMethod.field_c >= 10) {
              MenuWidgetNode.updateAccountProgressScreen(true);
              if (3 != DraggableWidgetContainer.field_H) {
                if (4 != DraggableWidgetContainer.field_H) {
                  if (2 != DraggableWidgetContainer.field_H) {
                    if (DraggableWidgetContainer.field_H == 5) {
                      TextIdentifierCredentials.showLoginResult(5, ConfirmedEmailAvailabilityValidator.field_q, (byte) 83);
                    } else {
                      TextIdentifierCredentials.showLoginResult(256, TrackedSoundNode.field_m, (byte) 48);
                    }
                  } else {
                    TextIdentifierCredentials.showLoginResult(256, KeyboardInput.field_g, (byte) 84);
                  }
                } else {
                  TextIdentifierCredentials.showLoginResult(256, CrossfadingMidiPcmStream.field_A, (byte) 48);
                }
              } else {
                TextIdentifierCredentials.showLoginResult(256, ArchiveChecksumErrorResources.field_b, (byte) 110);
              }
              ReflectionCheckPacketReader.field_d = true;
            }
          } else {
            if (DraggableWidgetContainer.field_H != 3) {
              if (DraggableWidgetContainer.field_H == 4) {
                this.showErrorPage(3904, "js5io");
              } else {
                if (DraggableWidgetContainer.field_H != 2) {
                  if (5 == DraggableWidgetContainer.field_H) {
                    this.showErrorPage(3904, "outofdate");
                  } else {
                    this.showErrorPage(3904, "js5connect");
                  }
                } else {
                  this.showErrorPage(3904, "js5connect_full");
                }
              }
            } else {
              this.showErrorPage(3904, "js5crc");
            }
          }
        }
        if (param1 != 9768) {
          this.initializeFramework(7, true, -106, -37, -90, true, 83, 74);
        }
        if ((DraggableWidgetContainer.field_H != -1 &&
          DraggableWidgetContainer.field_H != 0 ||
          EditableTextField.canProcessAccountUi(false)) &&
          CorrectedClientClock.correctedCurrentTimeMillis((byte) 80) >= DiskCacheWorker.field_c) {
          ReflectionCheckPacketReader.field_d = false;
          if (DraggableWidgetContainer.field_H != -1 &&
            DraggableWidgetContainer.field_H != 0) {
            DraggableWidgetContainer.field_H = -1;
            NanoFrameTimer.resetAccountConnectionRetries(true);
          }
        }
        if (DraggableWidgetContainer.field_H == 0 &&
          !EditableTextField.canProcessAccountUi(false)) {
          LogoMeshDecoder.field_d = false;
        }
        if (AxisScrollbar.field_Kb == 0 &&
          SpriteLoadingAndHighscoreSupport.pollArchiveMasterIndex(32)) {
          AxisScrollbar.field_Kb = 1;
        }
        if (AxisScrollbar.field_Kb == 1) {
          if (MissionSelectAndCp1252Support.field_c != 0) {
            GameCanvas.field_d = SceneryObject.openGameplayResourceArchive(1, TickedSliderWidget.field_P);
          }
          ModalDialogUiState.field_c = ByteStorage.openStartupResourceArchive(param1 ^ 9811, Bzip2State.field_e, true, false, 1);
          RichTextLayout.field_m = ByteStorage.openStartupResourceArchive(96, EncodedNameCredentials.field_k, true, false, 1);
          AccountValidationError.field_b = ByteStorage.openStartupResourceArchive(114, PcmResampler.field_i, true, false, 1);
          IncomingGamePacketReader.field_a = ModalDialogUiState.field_c;
          ResourceArchive.field_a = RichTextLayout.field_m;
          AxisScrollbar.field_Kb = 2;
        }
        if (AxisScrollbar.field_Kb == 2) {
          if (GameCanvas.field_d != null &&
            GameCanvas.field_d.ensureIndexLoaded(-15879)) {
            if (GameCanvas.field_d.hasGroupName("", (byte) 124)) {
              if (GameCanvas.field_d.tryLoadGroupByName(param1 ^ -14784, "")) {
                MusicPatchPcmStream.loadSharedInterfaceText(param1 - 9839, GameCanvas.field_d);
                GameCanvas.field_d = null;
                MissionScript.resetGameTiming(param1 ^ 14668);
              }
            } else {
              GameCanvas.field_d = null;
            }
          }
          if (GameCanvas.field_d == null) {
            AxisScrollbar.field_Kb = 3;
          }
        }
        if (AxisScrollbar.field_Kb == 3 &&
          LoginCredentials.areStartupUiAssetsReady(AccountValidationError.field_b, RichTextLayout.field_m, ModalDialogUiState.field_c, param1 - 9768) &&
          FullscreenStatusDialog.tryLoadAllArchiveGroups(-95, AccountValidationError.field_b)) {
          GzipDecompressor.releaseStartupProgressGraphics(1);
          EntityTypeAndRenderSupport.clearDeclaredStaticReferences(-30074);
          HighscorePlayerNameEntry.field_c = Base37AccountNames.field_e;
          EmailFormatValidator.field_r = false;
          PowerLinkedEntitySupport.initializeAccountFormResources(ArchiveIndex.field_g, AccountValidationError.field_b, ModalDialogUiState.field_c, 12789, RichTextLayout.field_m);
          if (SoundCache.field_d ||
            LinkTextWidgetRenderer.field_d != null) {
            stackIn_102_0 = !(SoundCache.field_d);
            stackIn_105_1 = !(SoundCache.field_d);
            QuickChatPhraseArchive.openAccountLoginPanel(stackIn_102_0, stackIn_105_1, -1, LinkTextWidgetRenderer.field_d);
          }
          if (SecondaryNodeDequeIterator.field_b) {
            MouseInput.openLoginWorkflow(-1);
          }
          if (ByteArrayPoolSupport.field_c == null) {
            ByteArrayPoolSupport.field_c = ValidationStatusIcon.getSharedPcmMixer((byte) -98);
            GameCanvas.field_b = PendingByteArrayRead.getConfiguredAudioBufferSize(1);
          }
          PcmResampler.initializeStartupLogoAnimation(GameCanvas.field_b, AccountValidationError.field_b, param1 - 9887, ByteArrayPoolSupport.field_c);
          RichTextLayout.field_m = null;
          ModalDialogUiState.field_c = null;
          AccountValidationError.field_b = null;
          FieldValidationStatus.checkAppletUsernameParameter((byte) -113, (java.applet.Applet) (this));
          MissionScript.resetGameTiming(8036);
          AxisScrollbar.field_Kb = 10;
        }
        if (AxisScrollbar.field_Kb == 10) {
          if (0 != MissionSelectAndCp1252Support.field_c) {
            EncodedNameCredentials.field_m = SceneryObject.openGameplayResourceArchive(param1 ^ 9769, AccountValidationError.field_d);
          }
          AxisScrollbar.field_Kb = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (11 == AxisScrollbar.field_Kb) {
          if (EncodedNameCredentials.field_m != null && (!EncodedNameCredentials.field_m.ensureIndexLoaded(-15879) ||
            !EncodedNameCredentials.field_m.tryLoadAllGroups(param1 - 9768))) {
            StartupProgressAndMeshMaterials.setStartupProgress(param1 ^ 9788, DirectByteStorage.formatArchiveLoadProgress(StartupCanvasAndEntityShadows.field_b, EncodedNameCredentials.field_m, LogoMeshMaterial.field_j, (byte) -69), 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            AxisScrollbar.field_Kb = 12;
            PendingIntegerArrayRequest.field_m = true;
          }
        }
        if (AxisScrollbar.field_Kb == 12 &&
          !PendingIntegerArrayRequest.field_m) {
          AxisScrollbar.field_Kb = 13;
        }
        if (AxisScrollbar.field_Kb == 13) {
          var3Lifetime2 = 1;
          if (BridgeMissionScript.field_i != null) {
            stackIn_136_0 = (!BridgeMissionScript.field_i.pollStartupResourcesLoaded((byte) -52)) ? 0 : 1;
            var3Lifetime2 = stackIn_136_0;
            StartupProgressAndMeshMaterials.setStartupProgress(20, BridgeMissionScript.field_i.field_b, BridgeMissionScript.field_i.field_f);
          }
          if (var3Lifetime2 != 0) {
            AxisScrollbar.field_Kb = 20;
          }
        }
        if (!param0 &&
          SocketArchiveNetworkClient.field_s) {
          MissionTextPrompt.attachCanvasInputListeners(82, GameAppletShell.field_h);
          this.recreateGameCanvas(-67);
          CanvasInputAndScoreSubmissionSupport.attachCanvasInputListeners(GameAppletShell.field_h, 0);
        }
        if (AccountRegistrationPanel.field_O[8]) {
          TypeZeroEncodedNameCredentials.writeReadyReflectionReplies(8);
        }
    }

    private final void enablePacketFour(byte param0) {
        int var2 = -70 % ((param0 - 45) / 41);
        AccountRegistrationPanel.field_O[4] = true;
    }

    final void initializeGameApplet(String param0, int param1, int param2) {
        try {
          this.readAppletParameters(param2, param0, 640, param1, (byte) -55);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "d.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    protected NetworkGameClient() {
    }

    static {
        field_u = 0;
    }
}
