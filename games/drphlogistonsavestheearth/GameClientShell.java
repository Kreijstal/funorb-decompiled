/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class GameClientShell extends GameAppletShell {
    private int field_m;
    String field_z;
    static String field_s;
    private int field_n;
    static BitmapFont field_o;
    private int field_u;
    private boolean field_r;
    private int field_v;
    private static int field_q;
    private long field_w;
    static String field_B;
    private int field_p;
    static IndexedSprite[] field_x;
    private boolean field_y;
    private boolean field_t;
    private int field_A;

    final void serviceFramework(boolean param0, int param1) {
        int stackIn_25_0 = 0;
        String stackIn_101_0 = null;
        boolean stackIn_102_1 = false;
        boolean stackIn_105_2 = false;
        int stackIn_134_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (null != DraggableWidgetContainer.field_V) {
          if (null == ArchiveSourceManager.field_l) {
            var6 = MatchingFieldValidator.getAppletContainer(false);
            var4 = var6.getSize();
            DraggableWidgetContainer.field_V.setRequestedSize(var4.height, var4.width, 2);
          }
          DraggableWidgetContainer.field_V.updateViewport((byte) 123);
        }
        GameAppletShell.snapshotKeyboardInputForFrame((byte) -81);
        FullscreenNoticeType.snapshotPointerInputForFrame(-116);
        if (!ArchiveIndex.shouldContinueStartup(false) &&
          ClientDisplaySupport.field_b != 11) {
          DialPainter.updateOverlayDialogs(2);
        }
        if (param1 < 34) {
          this.field_p = -105;
        }
        if (ByteArrayPoolSupport.field_e != null) {
          ProgressMessageDialog.field_sb = ByteArrayPoolSupport.field_e.pollRotation(0);
        }
        if (DiskCacheWorker.isGameSocketConnected(64)) {
          var3 = 1200 * AccountNameAvailabilityValidator.getConfiguredTickRate((byte) 9);
          if (this.field_r ||
            !(MatchingFieldValidator.getKeyboardIdleTicks(false) <= var3) &&
            !(var3 >= ValidatedTextField.getMouseIdleTicks(12484))) {
            this.field_r = false;
            ClientSocketSupport.closeClientSocket((byte) 126);
            MusicPatchPcmStream.showLoginAfterConnectionReset(11);
            AlphaWidgetContainer.showLoginResult(EmailFormatValidator.field_u, 2, 120);
            AchievementNotification.applyMouseYResetGuard(115);
            EmailLoginCredentials.field_j = true;
            BalancedTextWrapper.field_a = InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false) + 15000L;
          }
        }
        if (LevelArchiveSupport.field_d == -1 ||
          LevelArchiveSupport.field_d == 0) {
          stackIn_25_0 = (-1 != LevelArchiveSupport.field_d) ? 0 : 1;
          var3Lifetime1 = stackIn_25_0;
          LevelArchiveSupport.field_d = MaskedTextFieldPainter.pollArchiveConnection(-106);
          if (var3Lifetime1 != 0 &&
            0 == LevelArchiveSupport.field_d &&
            11 == ClientDisplaySupport.field_b &&
            !ResourceLoadingProgress.canAttemptAutomaticReconnect(-11)) {
            WeightedCacheEntry.handleConnectionProgressNotice(true);
          }
          if (LevelArchiveSupport.field_d != -1 &&
            LevelArchiveSupport.field_d != 0) {
            BalancedTextWrapper.field_a = 15000L + InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false);
          }
        }
        if (LevelArchiveSupport.field_d != -1 &&
          LevelArchiveSupport.field_d != 0) {
          if (10 > SocketConnector.field_f) {
            if (3 == LevelArchiveSupport.field_d) {
              this.showErrorPage(-51, "js5crc");
            } else {
              if (LevelArchiveSupport.field_d == 4) {
                this.showErrorPage(-51, "js5io");
              } else {
                if (LevelArchiveSupport.field_d != 2) {
                  if (LevelArchiveSupport.field_d == 5) {
                    this.showErrorPage(-51, "outofdate");
                  } else {
                    this.showErrorPage(-51, "js5connect");
                  }
                } else {
                  this.showErrorPage(-51, "js5connect_full");
                }
              }
            }
          } else {
            if (10 <= ClientDisplaySupport.field_b) {
              MusicPatchPcmStream.showLoginAfterConnectionReset(11);
              if (LevelArchiveSupport.field_d != 3) {
                if (4 == LevelArchiveSupport.field_d) {
                  AlphaWidgetContainer.showLoginResult(MidiPcmStream.field_p, 256, 102);
                } else {
                  if (LevelArchiveSupport.field_d != 2) {
                    if (LevelArchiveSupport.field_d != 5) {
                      AlphaWidgetContainer.showLoginResult(LoginPacketMethod.field_f, 256, 68);
                    } else {
                      AlphaWidgetContainer.showLoginResult(ValidationStatusIcon.field_K, 5, 105);
                    }
                  } else {
                    AlphaWidgetContainer.showLoginResult(ArchiveContainerDecoder.field_d, 256, 75);
                  }
                }
              } else {
                AlphaWidgetContainer.showLoginResult(IntrusiveDeque.field_e, 256, 66);
              }
              EmailLoginCredentials.field_j = true;
            }
          }
        }
        if ((-1 != LevelArchiveSupport.field_d &&
          0 != LevelArchiveSupport.field_d ||
          ResourceLoadingProgress.canAttemptAutomaticReconnect(-11)) &&
          InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false) >= BalancedTextWrapper.field_a) {
          EmailLoginCredentials.field_j = false;
          if (LevelArchiveSupport.field_d != -1 &&
            LevelArchiveSupport.field_d != 0) {
            LevelArchiveSupport.field_d = -1;
            ArchiveSourceManager.resetArchiveNetworkState((byte) 112);
          }
        }
        if (LevelArchiveSupport.field_d == 0 &&
          !ResourceLoadingProgress.canAttemptAutomaticReconnect(-11)) {
          EditableTextField.field_S = false;
        }
        if (0 == SocketConnector.field_f &&
          MenuArtworkSupport.ensureArchiveMasterIndexLoaded(-98)) {
          SocketConnector.field_f = 1;
        }
        if (SocketConnector.field_f == 1) {
          if (0 != ClientPreferencesSupport.field_c) {
            DiskArchiveRequest.field_I = ClientResourceFactories.createGameArchive(3, MembershipTextResources.field_d);
          }
          AccountCreationResultPanel.field_Jb = UsernameLoginCredentials.createStartupArchive(false, true, CheckboxPainter.field_q, 1, 8);
          ResourceLoadingProgress.field_i = UsernameLoginCredentials.createStartupArchive(false, true, field_q, 1, 8);
          MusicPatch.field_t = UsernameLoginCredentials.createStartupArchive(false, true, NameSuggestionsPanel.field_O, 1, 8);
          SingleChildWidgetContainer.field_E = ResourceLoadingProgress.field_i;
          SocketConnector.field_f = 2;
          TitleScreenResources.field_b = AccountCreationResultPanel.field_Jb;
        }
        if (SocketConnector.field_f == 2) {
          if (null != DiskArchiveRequest.field_I &&
            DiskArchiveRequest.field_I.ensureIndexLoaded(0)) {
            if (DiskArchiveRequest.field_I.hasGroupName((byte) 12, "")) {
              if (DiskArchiveRequest.field_I.tryLoadGroupByName(255, "")) {
                NameSuggestionsPanel.loadSharedInterfaceText(7, DiskArchiveRequest.field_I);
                DiskArchiveRequest.field_I = null;
                IterableNodeHashTable.resetFrameTimingAndInputHistory((byte) 86);
              }
            } else {
              DiskArchiveRequest.field_I = null;
            }
          }
          if (DiskArchiveRequest.field_I == null) {
            SocketConnector.field_f = 3;
          }
        }
        if (SocketConnector.field_f == 3 &&
          PasswordValidator.areStartupUiAssetsReady(MusicPatch.field_t, (byte) -91, ResourceLoadingProgress.field_i, AccountCreationResultPanel.field_Jb) &&
          DisplayNameSupport.tryLoadAllArchiveGroups((byte) 64, MusicPatch.field_t)) {
          MaskedTextFieldPainter.releaseStartupRasterResources((byte) 94);
          ValidationIndicatorPainter.releaseValidationPainterResources(false);
          DequeCursor.field_d = AlienBackgroundArtwork.field_e;
          ValidationStatusIcon.field_M = false;
          WeightedCacheEntry.initializeAccountFormResources(-80, ResourceLoadingProgress.field_i, MusicPatch.field_t, AccountCreationResultPanel.field_Jb, ModalDialog.field_N);
          if (TickMarkSliderPainter.field_l ||
            null != CheckboxPainter.field_b) {
            stackIn_101_0 = CheckboxPainter.field_b;
            stackIn_102_1 = !(TickMarkSliderPainter.field_l);
            stackIn_105_2 = !(TickMarkSliderPainter.field_l);
            AccountLoginSupport.showAccountLoginDialog(stackIn_101_0, stackIn_102_1, stackIn_105_2, 10);
          }
          if (TextLayout.field_b) {
            ProxySocketConnector.requestGuestLoginWithProgressDialog((byte) -87);
          }
          if (QuickChatPhraseRepository.field_b == null) {
            QuickChatPhraseRepository.field_b = QuickChatPhrase.getSharedAudioMixer(-29132);
            IndexedSpriteState.field_j = QuickChatPhraseRepository.getLogoTimingOffset(-1);
          }
          StartupLogoSupport.initializeStartupLogoAnimation(QuickChatPhraseRepository.field_b, (byte) -88, IndexedSpriteState.field_j, MusicPatch.field_t);
          ResourceLoadingProgress.field_i = null;
          MusicPatch.field_t = null;
          AccountCreationResultPanel.field_Jb = null;
          DirectByteStorage.checkAppletUsernameParameter(79, (java.applet.Applet) (this));
          IterableNodeHashTable.resetFrameTimingAndInputHistory((byte) 86);
          SocketConnector.field_f = 10;
        }
        if (10 == SocketConnector.field_f) {
          if (ClientPreferencesSupport.field_c != 0) {
            ArchiveSourceManager.field_m = ClientResourceFactories.createGameArchive(3, Cp1252TextSupport.field_f);
          }
          SocketConnector.field_f = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (SocketConnector.field_f == 11) {
          if (ArchiveSourceManager.field_m != null && (!ArchiveSourceManager.field_m.ensureIndexLoaded(0) ||
            !ArchiveSourceManager.field_m.tryLoadAllGroups((byte) 126))) {
            StartupProgressState.setLoadingProgress(EditableTextField.formatArchiveLoadStatus(TextLineMetrics.field_d, ArchiveSourceManager.field_m, 27867, LabeledWidgetContainer.field_J), -125, 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            RadialSelectorWidget.field_Q = true;
            SocketConnector.field_f = 12;
          }
        }
        if (12 == SocketConnector.field_f &&
          !RadialSelectorWidget.field_Q) {
          SocketConnector.field_f = 13;
        }
        if (SocketConnector.field_f == 13) {
          var3Lifetime2 = 1;
          if (null != PendingIndexedRequest.field_k) {
            stackIn_134_0 = (!PendingIndexedRequest.field_k.pollResourceLoading(-11255)) ? 0 : 1;
            var3Lifetime2 = stackIn_134_0;
            StartupProgressState.setLoadingProgress(PendingIndexedRequest.field_k.field_h, -111, PendingIndexedRequest.field_k.field_a);
          }
          if (var3Lifetime2 != 0) {
            SocketConnector.field_f = 20;
          }
        }
        if (!param0 &&
          ValidationStatusWidget.field_U) {
          CheckboxPainter.detachCanvasInputListeners(-5, DiskCacheWorker.field_g);
          this.rebuildGameCanvas(118);
          StartupMeshMaterial.attachCanvasInputListeners(DiskCacheWorker.field_g, (byte) 95);
        }
        if (AgeValidator.field_p[8]) {
          UiWidget.queueReadyReflectionCheckReplies((byte) 75);
        }
    }

    final void initializeFramework(int param0, int param1, boolean param2, int param3, int param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        ClientPreferencesSupport.field_c = this.field_n;
        NameSuggestionsPanel.selectStartupLoadingMessages((byte) 119, ClientPreferencesSupport.field_c);
        DelegatingCanvas.initializeGameConnectionState(this.field_t, this.field_A, (byte) 34, this.field_v, 5000, ResourceLoadingProgress.field_d, ClientPreferencesSupport.field_c, 5000, this.field_z, this.field_m, this.field_p, param2, this.field_w, param1);
        AccountAndArchiveServices.initializeArchiveServices(this.field_v, param1, ClientPreferencesSupport.field_c, this.field_m, this.field_z, this.field_p, ResourceLoadingProgress.field_d, this.field_A, 111);
        PunctuationKeyMappings.initializePunctuationKeyMappings(param3 ^ -11603);
        ByteArrayPoolSupport.field_e = HighscoreTableRequest.createMouseWheelInput((byte) 65);
        StartupMeshMaterial.attachCanvasInputListeners(DiskCacheWorker.field_g, (byte) 71);
        MembershipTextResources.field_d = param7;
        Cp1252TextSupport.field_f = param6;
        if (param3 != 7320) {
          this.field_m = -76;
        }
        NameSuggestionsPanel.field_O = param5;
        CheckboxPainter.field_q = param4;
        field_q = param0;
        this.initializePacketLengths(param3 ^ -7321);
        LevelActor.clearActorReferenceWhenGuarded(param3 ^ 7192);
    }

    private final void readSessionCookieUpdate(int param0) {
        if (param0 >= -106) {
          field_o = (BitmapFont) null;
        }
        String var2 = ResizableModalDialog.readSessionCookieValue(false);
        SocialContact.writeAppletSessionCookie(AppletAccess.getActiveApplet(-102), -1, var2);
    }

    private final void enablePacketFour(int param0) {
        if (param0 != -5721) {
          this.dispatchCommonPacket(false);
        }
        AgeValidator.field_p[4] = true;
    }

    final int attemptReconnect(boolean param0) {
        int var2;
        if (this.field_c) {
          return -1;
        }
        if (!ResourceLoadingProgress.canAttemptAutomaticReconnect(-11)) {
          return -1;
        }
        if (EmailLoginCredentials.field_j) {
          return -1;
        }
        var2 = GameProgressQuery.pollGameLogin(this.field_u, -50, true, DisplayMode.getLoginPasswordText(false), IntrusiveDeque.getCurrentLoginIdentifier(-61), this.field_y);
        if (var2 == -1) {
          return -1;
        }
        if (var2 != 0 &&
          var2 != 1) {
          if (!GuestSessionSupport.field_a) {
            this.showErrorPage(-51, "reconnect");
          }
          MusicPatchPcmStream.showLoginAfterConnectionReset(11);
          AlphaWidgetContainer.showLoginResult(MusicPatchNode.field_p, var2, 105);
          EmailLoginCredentials.field_j = true;
          BalancedTextWrapper.field_a = 15000L + InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(param0);
          return var2;
        }
        if (ClientDisplaySupport.field_b != 11) {
          return var2;
        }
        if (LevelArchiveSupport.field_d != 0) {
          return var2;
        }
        WeightedCacheEntry.handleConnectionProgressNotice(true);
        return var2;
    }

    private final void enablePacketOne(byte param0) {
        if (param0 >= -71) {
          return;
        }
        AgeValidator.field_p[1] = true;
    }

    public static void clearStaticReferences(int param0) {
        field_o = null;
        if (param0 != 26395) {
          return;
        }
        field_x = null;
        field_B = null;
        field_s = null;
    }

    final static BinaryBitmapFont createBinaryBitmapFontFromDecodedGlyphs(byte param0, byte[] param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        Object stackIn_2_0 = null;
        BinaryBitmapFont stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            stackIn_2_0 = null;
            return (BinaryBitmapFont) (stackIn_2_0);
          }
          var3 = 42 % ((18 - param0) / 48);
          var2 = new BinaryBitmapFont(param1, ArchiveIndex.field_i, EmailValidationError.field_b, LevelProjectile.field_o, RichTextWidget.field_J, AccountCredentialValue.field_e);
          Bzip2State.clearDecodedSpriteWorkspace((byte) -21);
          stackIn_4_0 = var2;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_7_0 = var2_ref;
          stackIn_7_1 = new StringBuilder().append("sl.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final void initializePacketLengths(int param0) {
        EmailValidationError.field_a[17] = -1;
        EmailValidationError.field_a[13] = -1;
        EmailValidationError.field_a[12] = param0;
        EmailValidationError.field_a[3] = -1;
        EmailValidationError.field_a[5] = -1;
        EmailValidationError.field_a[8] = -2;
        EmailValidationError.field_a[7] = -1;
        EmailValidationError.field_a[1] = 16;
        EmailValidationError.field_a[18] = 1;
        EmailValidationError.field_a[2] = -2;
        EmailValidationError.field_a[11] = -1;
        EmailValidationError.field_a[10] = -1;
        EmailValidationError.field_a[4] = -1;
        EmailValidationError.field_a[16] = -1;
        EmailValidationError.field_a[6] = -2;
        EmailValidationError.field_a[9] = -1;
    }

    final void dispatchCommonPacket(boolean param0) {
        boolean stackIn_29_0 = false;
        int var2;
        ChatMessage var3;
        int var4;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (!param0) {
          this.attemptReconnect(true);
        }
        var2 = StartupProgressPainter.field_b;
        if (var2 < 64 &&
          AgeValidator.field_p[var2]) {
          if (0 == var2) {
            return;
          }
          if (var2 == 1) {
            ClientDisplaySupport.discardProgressQueryReply((byte) 59);
          } else {
            if (var2 != 2) {
              if (3 != var2) {
                if (var2 != 4) {
                  if (var2 != 5) {
                    if (var2 != 6) {
                      if (var2 != 7) {
                        if (var2 != 8) {
                          if (var2 == 16) {
                            MusicPatchPcmStream.readCurrentDisplayName(11);
                          } else {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (13 == var2) {
                                InterfaceThemeAndRosterSupport.handleContactRosterPacket(1);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenBrowserPagePacket(28586);
                                return;
                              }
                              if (var2 == 18) {
                                PendingReflectionCheck.clearLoginOptionFromPacket((byte) -127);
                                return;
                              }
                              ArchiveNetworkClient.reportClientError((Throwable) null, "MGS1: " + ClientResourceFactories.formatInboundPacketDiagnostic(-64), 10);
                              ClientSocketSupport.closeClientSocket((byte) 126);
                              return;
                            }
                            stackIn_29_0 = (var2 == 12);
                            var3 = AlphaWidgetContainer.readIncomingChatRecord(stackIn_29_0, -120);
                            NineSliceFrame.appendUniqueChatMessage(var3, -15980);
                          }
                        } else {
                          StripedProgressWidget.readAndQueueReflectionCheckRequest((byte) 109, LabeledWidgetContainer.field_N, ResourceLoadingProgress.field_d, LevelProjectile.field_C);
                        }
                      } else {
                        this.readSessionCookieUpdate(-115);
                      }
                    } else {
                      TickMarkSliderPainter.handleRankingResponsePacket((byte) 124);
                    }
                  } else {
                    IsaacRandom.handlePendingPayloadReply(4);
                  }
                } else {
                  HyperlinkPainter.handleProgressLoadOrUpdateReply(-31114);
                }
              } else {
                LabeledWidgetContainer.handleGameProgressReply(-3);
              }
            } else {
              TooltipAndWidgetTheme.handleHighscoreResponsePacket((byte) -4);
            }
          }
          return;
        }
        ArchiveNetworkClient.reportClientError((Throwable) null, "MGS2: " + ClientResourceFactories.formatInboundPacketDiagnostic(-77), 10);
        ClientSocketSupport.closeClientSocket((byte) 126);
    }

    private final void readAppletParameters(String param0, int param1, int param2, int param3, int param4) {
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
        try {
          try {
            if (!this.allowAppletStartup(-125)) {
              return;
            }
            this.field_z = this.getCodeBase().getHost();
            var6 = this.field_z.toLowerCase();
            stackIn_8_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_y = stackIn_8_1;
            this.field_v = Integer.parseInt(this.getParameter("gameport1"));
            this.field_p = Integer.parseInt(this.getParameter("gameport2"));
            if (param3 != -5375) {
              return;
            }
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_A = Integer.parseInt(var7);
            }
            this.field_m = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_w = Long.parseLong(this.getParameter("instanceid"));
            this.field_t = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_n = Integer.parseInt(var8);
            }
            if (this.field_n >= 5) {
              this.field_n = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_u = Integer.parseInt(var9);
            }
            TextLayout.field_b = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(-4, param1, this.field_m, 32, param2, param0, param4);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            ArchiveNetworkClient.reportClientError((Throwable) ((Object) var6_ref), (String) null, param3 + 5385);
            this.showErrorPage(param3 ^ 5324, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var6_ref2;
          stackIn_27_1 = new StringBuilder().append("sl.H(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final int pollAccountUiActions(int param0, boolean param1) {
        int discarded$0 = 0;
        if (param0 != 5017) {
          discarded$0 = this.processAccountUiActions(false, true, 12);
        }
        return this.processAccountUiActions(param1, true, 10);
    }

    private final void enableDefaultPacketHandlers(byte param0, boolean param1) {
        int var3 = 111 / ((22 - param0) / 38);
        AgeValidator.field_p[7] = true;
        AgeValidator.field_p[3] = true;
        AgeValidator.field_p[17] = true;
        AgeValidator.field_p[16] = true;
        AgeValidator.field_p[18] = true;
        AgeValidator.field_p[0] = true;
        AgeValidator.field_p[8] = param1;
    }

    final void updateLoginFlow(int param0) {
        int discarded$0 = 0;
        int discarded$1 = 0;
        boolean stackIn_5_1 = false;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 >= -111) {
          return;
        }
        if (!ProgressPacketAndFixedPointSupport.isClientAndArchiveStartupReady(13)) {
          if (SocketConnector.field_f >= 10) {
            if (!StartupPresentation.hasStartupLogoFinished((byte) -81)) {
              QuickChatParameterType.advanceStartupLogoFrame(0);
            } else {
              if (ClientDisplaySupport.field_b != 0) {
                StartupLogoSupport.pollAccountDialog(ProgressMessageDialog.field_sb, 1);
              } else {
                discarded$0 = this.processAccountUiActions(false, false, 10);
              }
            }
          }
        } else {
          stackIn_5_1 = (null != ArchiveSourceManager.field_l);
          discarded$1 = this.processAccountUiActions(stackIn_5_1, false, 10);
        }
    }

    final void startWithDefaultSize(int param0, String param1, byte param2) {
        try {
          this.readAppletParameters(param1, param0, 480, param2 - 5387, 640);
          if (param2 != 12) {
            this.field_r = true;
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "sl.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private final void enablePacketFive(byte param0) {
        AgeValidator.field_p[5] = true;
        int var2 = -91 / ((param0 - 58) / 49);
    }

    private final void enablePacketTwo(byte param0) {
        if (param0 != 72) {
          return;
        }
        AgeValidator.field_p[2] = true;
    }

    private final void handleOpenBrowserPagePacket(int param0) {
        int var2 = LabeledWidgetContainer.field_N.readUnsignedByte(31760);
        if (param0 != 28586) {
          byte[] var6 = (byte[]) null;
          GameClientShell.createBinaryBitmapFontFromDecodedGlyphs((byte) 74, (byte[]) null);
        }
        int var3 = (1 & var2) != 0 ? 1 : 0;
        int var4 = LevelProjectile.field_C - 1;
        byte[] var5 = new byte[var4];
        LabeledWidgetContainer.field_N.readCipheredBytes(var4, 0, var5, (byte) -118);
        LoginPanel.openExternalUrl(BeveledTextFieldPainter.decodeCp1252Bytes((byte) 127, var5), var3 != 0, AppletAccess.getActiveApplet(89), (byte) 9);
    }

    final void configureOptionalPacketHandlers(boolean param0, boolean param1, boolean param2, boolean param3, int param4) {
        this.enableDefaultPacketHandlers((byte) 82, false);
        if (param2) {
          this.enablePacketOne((byte) -99);
        }
        if (param3) {
          this.enablePacketTwo((byte) 72);
        }
        if (param4 != -6) {
          field_B = (String) null;
        }
        if (param0) {
          this.enablePacketFour(-5721);
        }
        if (param1) {
          this.enablePacketFive((byte) -59);
        }
    }

    private final int processAccountUiActions(boolean param0, boolean param1, int param2) {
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
          var8 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
          var4 = CursorBackedSecondaryDeque.pollAccountDialogAction(ClientPreferencesSupport.field_c, param0, -1980693983, ProgressMessageDialog.field_sb);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = MouseWheelInput.pollAccountDetailsValidation(AchievementNotification.getEmailCredential(36), SocialContact.getAccountNameCredential((byte) -21), (byte) -85);
            if (var5_int != -1) {
              GrowableIntArray.handleAccountValidationReply(var5_int, LevelImpactEffect.field_m, MusicPatchNode.field_p, 105);
              MusicPatchNode.field_p = null;
              LevelImpactEffect.field_m = null;
            }
            var11 = OutgoingClientTraffic.takeEmailAvailabilityResult(-11);
            if (var11 != null) {
              ConfirmedEmailAvailabilityValidator.applyEmailAvailabilityResult(-1, var11.booleanValue());
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = CheckboxPainter.pollAccountCreationRequest(-60, DisplayMode.getLoginPasswordText(false), this.field_u, MatchingFieldValidator.getCurrentEmailIdentifier((byte) 127), MidiPcmStream.getAccountCreationAge(109), IntrusiveDeque.getCurrentLoginIdentifier(-51), ImageProducerRasterBuffer.getSignupOptionFlag(true));
            if (var5_intLifetime1 != -1) {
              WeightedCacheEntry.completeAccountCreationRequest(var5_intLifetime1, MusicPatchNode.field_p, (byte) 117, LevelImpactEffect.field_m);
              MusicPatchNode.field_p = null;
              LevelImpactEffect.field_m = null;
            }
          }
          if (var4 == 3) {
            if (LevelArchiveSupport.field_d != -1 &&
              LevelArchiveSupport.field_d != 0) {
              LevelArchiveSupport.field_d = -1;
              ArchiveSourceManager.resetArchiveNetworkState((byte) 101);
            }
            if (param1) {
              EmailLoginCredentials.field_j = false;
            } else {
              var5_intLifetime2 = GameProgressQuery.pollGameLogin(this.field_u, -73, false, DisplayMode.getLoginPasswordText(false), IntrusiveDeque.getCurrentLoginIdentifier(89), this.field_y);
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  AlphaWidgetContainer.showLoginResult(MusicPatchNode.field_p, var5_intLifetime2, 79);
                  MusicPatchNode.field_p = null;
                } else {
                  TooltipAndWidgetTheme.field_l = GameMenuPage.field_b;
                  WeightedCacheEntry.handleConnectionProgressNotice(true);
                  LevelProjectile.field_G = false;
                  ClientDisplaySupport.field_b = 10;
                }
              }
            }
          }
          if (4 == var4) {
            if (!ModalDialog.field_N) {
              ClientDisplaySupport.field_b = 10;
              LevelProjectile.field_G = true;
            } else {
              AppletSessionSupport.clearSessionCookieAndReload(param2 - 6998, AppletAccess.getActiveApplet(-71));
            }
          }
          if (var4 == 5) {
            DrPhlogistonSavesTheEarth.openQuitPage(AppletAccess.getActiveApplet(120), param2 ^ -127);
          }
          if (var4 == 6 &&
            ValidationStatusIcon.field_M) {
            ClientDisplaySupport.field_b = 10;
          }
          if (var4 == 7) {
            TextFieldValidator.openServerListPage(false, AppletAccess.getActiveApplet(param2 ^ 101));
          }
          if (var4 == 8) {
            AppletSessionSupport.clearSessionCookieAndReload(-6988, AppletAccess.getActiveApplet(param2 ^ 99));
          }
          if (var4 == 9) {
            ClientResourceFactories.openSupportPage(AppletAccess.getActiveApplet(param2 + 107), 75);
          }
          if (var4 == 10) {
            WhirlpoolHasher.field_p.writeCipheredByte(17, -18392);
          }
          if (var4 == 11) {
            LevelActor.reloadAppletPage(63, AppletAccess.getActiveApplet(param2 - 75));
          }
          if (var4 == 12) {
            GuestPlayConfirmationForm.openAppletRelativePage(-76, SecondaryNodeHashTable.getPendingAccountPagePath(22812), AppletAccess.getActiveApplet(param2 ^ 110));
          }
          if (13 == var4) {
            try {
              if (ClientResourceFactories.field_e == null) {
                ClientResourceFactories.field_e = new AsyncUrlDownload(ResourceLoadingProgress.field_d, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (ClientResourceFactories.field_e.pollDownloadCompletion(1)) {
                var12 = ClientResourceFactories.field_e.getDownloadedResponse((byte) 127);
                if (var12 == null) {
                  var9 = (String) null;
                  ScriptFontResources.handleCountryListResponse((String) null, true);
                } else {
                  var7 = Cp1252TextSupport.decodeCp1252String(var12.position, (byte) 79, var12.payload, 0);
                  ScriptFontResources.handleCountryListResponse(var7, true);
                }
                ClientResourceFactories.field_e = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              ArchiveNetworkClient.reportClientError((Throwable) ((Object) var5), "S1", param2 ^ 0);
              var10 = (String) null;
              ScriptFontResources.handleCountryListResponse((String) null, true);
              ClientResourceFactories.field_e = null;
            }
          }
          if (var4 == 15) {
            ClientDisplaySupport.field_b = 10;
          }
          if (var4 == 16) {
            return 1;
          }
          if (17 == var4) {
            return 2;
          }
          if (param2 == 10) {
            return 0;
          }
          field_q = -3;
          return 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    protected GameClientShell() {
    }

    static {
        field_s = "Unpacking sound effects";
        field_B = "to return to the normal view.";
    }
}
