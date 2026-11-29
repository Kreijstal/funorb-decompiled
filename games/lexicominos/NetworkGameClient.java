/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameAppletShell {
    private int field_A;
    private int field_r;
    static int field_z;
    private int field_s;
    private int field_q;
    private int field_u;
    private int field_D;
    static String field_C;
    private boolean field_x;
    private boolean field_y;
    private boolean field_w;
    String field_B;
    private long field_v;
    static String field_t;

    final void initializeFramework(int param0, int param1, boolean param2, int param3, int param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        DebouncedFieldValidator.field_e = this.field_u;
        AppletRuntimeResources.selectLocalizedLoadingMessages(14221, DebouncedFieldValidator.field_e);
        ClientConnectionSetup.initializeGameConnectionState(this.field_v, AppletRuntimeResources.field_a, this.field_q, 0, param2, param7, DebouncedFieldValidator.field_e, this.field_s, param4, this.field_D, this.field_B, 5000, this.field_r, this.field_x);
        ProgressDialog.initializeArchiveServices(this.field_D, this.field_s, DebouncedFieldValidator.field_e, AppletRuntimeResources.field_a, this.field_r, (byte) -92, param7, this.field_q, this.field_B);
        ValidationStatusWidget.configureClientKeyCodeTable(false);
        NanoFrameTimer.field_c = DisplayModeController.createMouseWheelInput(115);
        FallingLetterPiece.attachCanvasInputListeners(CachedArchiveSource.field_y, (byte) 76);
        BitPacketBuffer.field_m = param6;
        BoundedRandomAccessFile.field_d = param0;
        QuickChatPhraseLoader.field_f = param1;
        TileDropComponent.field_l = param3;
        ViewportSizingController.field_e = param5;
        this.initializePacketLengths(7);
        NodeHashTableIterator.clearStaticReferences(0);
    }

    private final void readSessionCookieUpdate(int param0) {
        String var2 = RegistrationAgreementPane.readServerMessageText(0);
        if (param0 != 16) {
          this.field_w = true;
        }
        ConnectedGameState.writeAppletSessionCookie(true, RichTextLayout.getHostApplet(-14047), var2);
    }

    private final void enableGameRequestResponses(int param0) {
        TileDropComponent.field_o[4] = true;
        if (param0 >= -25) {
          this.enableControlAcknowledgments(-103);
        }
    }

    private final void enableHighScoreResponses(int param0) {
        TileDropComponent.field_o[2] = true;
        if (param0 != -1) {
          this.field_r = -84;
        }
    }

    private final void enableCommonPacketTypes(int param0, boolean param1) {
        TileDropComponent.field_o[17] = true;
        TileDropComponent.field_o[0] = true;
        TileDropComponent.field_o[18] = true;
        TileDropComponent.field_o[7] = true;
        TileDropComponent.field_o[8] = param1;
        TileDropComponent.field_o[16] = true;
        TileDropComponent.field_o[param0] = true;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 89) {
          NetworkGameClient.clearStaticReferences((byte) -5);
        }
        field_t = null;
        field_C = null;
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 >= -51) {
          this.field_u = 35;
        }
        return this.processAccountUiActions(true, 0, param0);
    }

    final void updateLoginFlow(byte param0) {
        int discarded$1 = 0;
        int discarded$3 = 0;
        int discarded$4 = 0;
        int var3 = Lexicominos.field_L ? 1 : 0;
        if (FallingLetterPiece.isMainUiReady(118)) {
          discarded$1 = this.processAccountUiActions(false, 0, null != LitMeshRenderer.field_b ? true : false);
        } else {
          if (10 > PacketBuffer.field_i) {
          } else {
            if (!SliderWidgetPainter.hasStartupLogoIntroElapsed(23440)) {
              IntrusiveDequeCursor.advanceStartupLogoTick(-108);
            } else {
              if (IntrusiveDequeCursor.field_g == 0) {
                discarded$3 = this.processAccountUiActions(false, 0, false);
              } else {
                NamedFontLoader.processAccountDialogInput(FloatingScoreLabel.field_l, true);
              }
            }
          }
        }
        if (param0 < 4) {
          discarded$4 = this.processAccountUiActions(true, 79, false);
        }
    }

    private final void initializePacketLengths(int param0) {
        GamePacketLengthTable.field_f[5] = -1;
        GamePacketLengthTable.field_f[12] = -1;
        GamePacketLengthTable.field_f[8] = -2;
        GamePacketLengthTable.field_f[3] = -1;
        GamePacketLengthTable.field_f[1] = 16;
        GamePacketLengthTable.field_f[16] = -1;
        GamePacketLengthTable.field_f[13] = -1;
        GamePacketLengthTable.field_f[2] = -2;
        GamePacketLengthTable.field_f[6] = -2;
        GamePacketLengthTable.field_f[18] = 1;
        GamePacketLengthTable.field_f[4] = -1;
        GamePacketLengthTable.field_f[17] = -1;
        GamePacketLengthTable.field_f[11] = -1;
        GamePacketLengthTable.field_f[9] = -1;
        GamePacketLengthTable.field_f[param0] = -1;
        GamePacketLengthTable.field_f[10] = -1;
    }

    final void serviceFramework(boolean param0, int param1) {
        int stackIn_25_0 = 0;
        String stackIn_102_0 = null;
        boolean stackIn_103_1 = false;
        boolean stackIn_106_2 = false;
        int stackIn_138_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = Lexicominos.field_L ? 1 : 0;
        if (null != MouseInputHandler.field_a) {
          if (LitMeshRenderer.field_b == null) {
            var6 = AppletCanvasSupport.getClientContainer(-88);
            var4 = var6.getSize();
            MouseInputHandler.field_a.setRequestedSize(var4.height, (byte) -65, var4.width);
          }
          MouseInputHandler.field_a.updateViewport(-1);
        }
        AccountCreationResultPanel.pollKeyboardInputState(param1 ^ 6);
        WeightedLruCache.snapshotPointerInput((byte) -21);
        if (!StatefulSpriteWidgetStyle.shouldContinueClientStartup(param1 ^ 24920) &&
          IntrusiveDequeCursor.field_g != 11) {
          MusicPatchPcmStream.pollGameModalInput((byte) 22);
        }
        if (null != NanoFrameTimer.field_c) {
          FloatingScoreLabel.field_l = NanoFrameTimer.field_c.pollRotation(82);
        }
        if (IntegerDequeNode.isGameConnectionEstablished(false)) {
          var3 = ValidatedTextField.getConfiguredTickRate(param1 - 127) * 1200;
          if (this.field_w ||
            !(SecondaryNodeDequeIterator.getKeyboardSnapshotCount(-28617) <= var3) &&
            !(var3 >= ClientTimingSupport.getReconnectInputThreshold(30448))) {
            this.field_w = false;
            ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-125);
            AlphaWidgetContainer.requestReconnectOverlay((byte) 93);
            FieldValidationState.showAccountLoginResult(2, (byte) -128, RichTextLayout.field_i);
            DropTargetWidgetContainer.checkReconnectGuard(57);
            MusicPatchPcmStream.field_o = true;
            PendingIntArrayQuery.field_i = ClientTimingSupport.correctedCurrentTimeMillis(0) + 15000L;
          }
        }
        if (PendingHighScoreSubmission.field_r == -1 ||
          PendingHighScoreSubmission.field_r == 0) {
          stackIn_25_0 = (PendingHighScoreSubmission.field_r != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_25_0;
          PendingHighScoreSubmission.field_r = BoundedRandomAccessFile.pollStartupNetwork((byte) 105);
          if (var3Lifetime1 != 0 &&
            0 == PendingHighScoreSubmission.field_r &&
            IntrusiveDequeCursor.field_g == 11 &&
            !HighScoreNameEntry.shouldReconnectGameSocket((byte) 117)) {
            ArchiveNetworkClient.finishAccountConnectionAttempt((byte) 50);
          }
          if (-1 != PendingHighScoreSubmission.field_r &&
            0 != PendingHighScoreSubmission.field_r) {
            PendingIntArrayQuery.field_i = ClientTimingSupport.correctedCurrentTimeMillis(0) + 15000L;
          }
        }
        if (PendingHighScoreSubmission.field_r != -1 &&
          PendingHighScoreSubmission.field_r != 0) {
          if (PacketBuffer.field_i < 10) {
            if (3 == PendingHighScoreSubmission.field_r) {
              this.showErrorPage("js5crc", 78);
            } else {
              if (PendingHighScoreSubmission.field_r != 4) {
                if (2 == PendingHighScoreSubmission.field_r) {
                  this.showErrorPage("js5connect_full", 118);
                } else {
                  if (PendingHighScoreSubmission.field_r == 5) {
                    this.showErrorPage("outofdate", 90);
                  } else {
                    this.showErrorPage("js5connect", 80);
                  }
                }
              } else {
                this.showErrorPage("js5io", param1 ^ -113);
              }
            }
          } else {
            if (IntrusiveDequeCursor.field_g >= 10) {
              AlphaWidgetContainer.requestReconnectOverlay((byte) 103);
              if (PendingHighScoreSubmission.field_r == 3) {
                FieldValidationState.showAccountLoginResult(256, (byte) -98, GuestPlayConfirmationForm.field_H);
              } else {
                if (PendingHighScoreSubmission.field_r != 4) {
                  if (PendingHighScoreSubmission.field_r == 2) {
                    FieldValidationState.showAccountLoginResult(256, (byte) -93, DialWidgetPainter.field_b);
                  } else {
                    if (PendingHighScoreSubmission.field_r != 5) {
                      FieldValidationState.showAccountLoginResult(256, (byte) 111, ArchiveIndex.field_g);
                    } else {
                      FieldValidationState.showAccountLoginResult(5, (byte) 96, DebouncedFieldValidator.field_f);
                    }
                  }
                } else {
                  FieldValidationState.showAccountLoginResult(256, (byte) -114, AppletCanvasSupport.field_b);
                }
              }
              MusicPatchPcmStream.field_o = true;
            }
          }
        }
        if ((PendingHighScoreSubmission.field_r != -1 &&
          PendingHighScoreSubmission.field_r != 0 ||
          HighScoreNameEntry.shouldReconnectGameSocket((byte) -24)) &&
          PendingIntArrayQuery.field_i <= ClientTimingSupport.correctedCurrentTimeMillis(0)) {
          MusicPatchPcmStream.field_o = false;
          if (PendingHighScoreSubmission.field_r != -1 &&
            PendingHighScoreSubmission.field_r != 0) {
            PendingHighScoreSubmission.field_r = -1;
            ArchiveRequest.resetAccountServiceRetryState((byte) 13);
          }
        }
        if (PendingHighScoreSubmission.field_r == 0 &&
          !HighScoreNameEntry.shouldReconnectGameSocket((byte) 112)) {
          WidgetThemeAndTooltipStyle.field_i = false;
        }
        if (~PacketBuffer.field_i == param1 &&
          FloatingScoreLabel.pollMasterArchiveIndex((byte) -53)) {
          PacketBuffer.field_i = 1;
        }
        if (1 == PacketBuffer.field_i) {
          if (DebouncedFieldValidator.field_e != 0) {
            TileLetterRenderer.field_d = WordBoardDictionary.openStartupResourceArchive(false, BitPacketBuffer.field_m);
          }
          DisplayMode.field_h = ValidatedTextField.openStartupResourceArchive(true, (byte) -98, false, ViewportSizingController.field_e, 1);
          GzipDecompressor.field_a = ValidatedTextField.openStartupResourceArchive(true, (byte) -15, false, TileDropComponent.field_l, 1);
          ReflectionCheckReplyWriter.field_d = ValidatedTextField.openStartupResourceArchive(true, (byte) -37, false, QuickChatPhraseLoader.field_f, 1);
          PacketBuffer.field_i = 2;
          ConnectedGameState.field_d = GzipDecompressor.field_a;
          BitPacketBuffer.field_p = DisplayMode.field_h;
        }
        if (PacketBuffer.field_i == 2) {
          if (TileLetterRenderer.field_d != null &&
            TileLetterRenderer.field_d.ensureIndexLoaded(92)) {
            if (!TileLetterRenderer.field_d.hasGroupName("", (byte) -114)) {
              TileLetterRenderer.field_d = null;
            } else {
              if (TileLetterRenderer.field_d.tryLoadGroupByName("", 10762)) {
                LoginCredentials.loadSharedInterfaceText(-119, TileLetterRenderer.field_d);
                TileLetterRenderer.field_d = null;
                SectorCacheStore.resetFrameTiming(5);
              }
            }
          }
          if (null == TileLetterRenderer.field_d) {
            PacketBuffer.field_i = 3;
          }
        }
        if (PacketBuffer.field_i == 3 &&
          ValidatedTextField.areStartupUiAssetsReady(ReflectionCheckReplyWriter.field_d, DisplayMode.field_h, GzipDecompressor.field_a, (byte) 127) &&
          FullscreenFrameSupport.tryLoadAllArchiveGroups(ReflectionCheckReplyWriter.field_d, -109)) {
          HuffmanCodec.clearStartupFontReferences(0);
          SingleChildWidgetContainer.runAccountStartupHook(0);
          AccountCreationResultPanel.field_tb = false;
          PendingLookupQuery.field_j = ArchiveContainerDecoder.field_a;
          Base37LoginCredentials.initializeAccountInterface(MidiPcmStream.field_F, DisplayMode.field_h, (byte) 40, ReflectionCheckReplyWriter.field_d, GzipDecompressor.field_a);
          if (AccountRequestState.field_e ||
            null != FieldValidationState.field_c) {
            stackIn_102_0 = FieldValidationState.field_c;
            stackIn_103_1 = !(AccountRequestState.field_e);
            stackIn_106_2 = !(AccountRequestState.field_e);
            DialogTransitionPhase.openLoginPanelDialog(stackIn_102_0, stackIn_103_1, stackIn_106_2, param1 + 14636);
          }
          if (Lexicominos.field_M) {
            WidgetStyleProperties.showProgressDialogWithResult(4);
          }
          if (null == ClientRuntimeException.field_b) {
            ClientRuntimeException.field_b = CheckboxLabelPainter.getAudioMixer(12898);
            AppletRuntimeResources.field_c = InteractiveWidget.getLogoAnimationDuration(0);
          }
          NodeHashTableIterator.prepareStartupLogoAnimation(ReflectionCheckReplyWriter.field_d, param1 ^ 0, ClientRuntimeException.field_b, AppletRuntimeResources.field_c);
          GzipDecompressor.field_a = null;
          DisplayMode.field_h = null;
          ReflectionCheckReplyWriter.field_d = null;
          PendingIntArrayQuery.checkAppletUsernameParameter(-116, (java.applet.Applet) (this));
          SectorCacheStore.resetFrameTiming(5);
          PacketBuffer.field_i = 10;
        }
        if (PacketBuffer.field_i == 10) {
          if (DebouncedFieldValidator.field_e != 0) {
            ModalDialogHost.field_C = WordBoardDictionary.openStartupResourceArchive(false, BoundedRandomAccessFile.field_d);
          }
          PacketBuffer.field_i = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (11 == PacketBuffer.field_i) {
          if (null != ModalDialogHost.field_C && (!ModalDialogHost.field_C.ensureIndexLoaded(param1 - 104) ||
            !ModalDialogHost.field_C.tryLoadAllGroups((byte) 60))) {
            ModalDialog.setStartupProgressText(16, MouseWheelInput.formatArchiveLoadingProgress((byte) 126, FullscreenFrameSupport.field_a, DisplayMode.field_c, ModalDialogHost.field_C), 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            PacketBuffer.field_i = 12;
            LocalizedStartupState.field_e = true;
          }
        }
        if (PacketBuffer.field_i == 12 &&
          !LocalizedStartupState.field_e) {
          PacketBuffer.field_i = 13;
        }
        if (PacketBuffer.field_i == 13) {
          var3Lifetime2 = 1;
          if (FloatingScoreLabel.field_i != null) {
            stackIn_138_0 = (!FloatingScoreLabel.field_i.pollArchiveLoadSteps(-71)) ? 0 : 1;
            var3Lifetime2 = stackIn_138_0;
            ModalDialog.setStartupProgressText(param1 + 17, FloatingScoreLabel.field_i.field_f, FloatingScoreLabel.field_i.field_c);
          }
          if (var3Lifetime2 != 0) {
            PacketBuffer.field_i = 20;
          }
        }
        if (!param0 &&
          EditableTextField.field_O) {
          AppletCanvasSupport.detachCanvasInputListeners(CachedArchiveSource.field_y, 160);
          this.recreateGameCanvas(param1 ^ -468);
          FallingLetterPiece.attachCanvasInputListeners(CachedArchiveSource.field_y, (byte) 105);
        }
        if (TileDropComponent.field_o[8]) {
          ProgressDialog.sendReadyReflectionCheckReplies(true);
        }
    }

    final int reconnectAndResendRequests(int param0) {
        int var2;
        var2 = this.attemptReconnect((byte) -127);
        if (param0 != 6) {
          this.updateLoginFlow((byte) -85);
        }
        if (var2 == 0 ||
          var2 == 1) {
          if (TileDropComponent.field_o[1]) {
            DirectByteStorage.resendQueuedControlRequests((byte) 77, 2);
          }
          if (TileDropComponent.field_o[2]) {
            MatchingFieldValidator.resendPendingHighScoreRequests(3, (byte) -39);
          }
          if (TileDropComponent.field_o[3]) {
            PendingGameQueryQueue.resendPendingAchievementRequests(false, 4);
          }
          if (TileDropComponent.field_o[4]) {
            MidiPcmStream.resendPendingGameRequests(5, -2212);
          }
          if (TileDropComponent.field_o[5]) {
            IntegerDequeNode.resendQueuedLookupRequests(6, -4584);
          }
          if (TileDropComponent.field_o[6]) {
            WidgetStateStyle.resendQueuedLookupRequests(7, param0 - 7);
          }
          if (TileDropComponent.field_o[8]) {
            ArchiveSourceManager.initializePendingChecksQueue((byte) 92);
          }
        }
        return var2;
    }

    private final void readAppletParameters(String param0, int param1, int param2, byte param3, int param4) {
        boolean stackIn_10_1 = false;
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
            if (!this.allowAppletStartup(-7257)) {
              return;
            }
            if (param3 != 62) {
              this.field_B = (String) null;
            }
            this.field_B = this.getCodeBase().getHost();
            var6 = this.field_B.toLowerCase();
            stackIn_10_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_y = stackIn_10_1;
            this.field_D = Integer.parseInt(this.getParameter("gameport1"));
            this.field_q = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_s = Integer.parseInt(var7);
            }
            this.field_r = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_v = Long.parseLong(this.getParameter("instanceid"));
            this.field_x = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_u = Integer.parseInt(var8);
            }
            if (this.field_u >= 5) {
              this.field_u = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_A = Integer.parseInt(var9);
            }
            Lexicominos.field_M = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(this.field_r, param2, param4, param1, param3 ^ 92, 32, param0);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            HyperlinkWidgetPainter.reportClientError((String) null, (Throwable) ((Object) var6_ref), 1);
            this.showErrorPage("crash", 92);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_26_0 = var6_ref2;
          stackIn_26_1 = new StringBuilder().append("nk.GA(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final int attemptReconnect(byte param0) {
        int var2;
        if (this.field_g) {
          return -1;
        }
        if (!HighScoreNameEntry.shouldReconnectGameSocket((byte) 83)) {
          return -1;
        }
        if (MusicPatchPcmStream.field_o) {
          return -1;
        }
        var2 = TextLayout.pollGameLoginHandshake(IntHashTable.getAccountPassword(1), (byte) -25, this.field_y, true, ClientStateMarker.getCurrentAccountIdentifier(false), this.field_A);
        if (param0 >= -85) {
          this.field_s = -83;
        }
        if (var2 == -1) {
          return -1;
        }
        if (var2 != 0 &&
          var2 != 1) {
          if (!ByteStorage.field_c) {
            this.showErrorPage("reconnect", 89);
          }
          AlphaWidgetContainer.requestReconnectOverlay((byte) 83);
          FieldValidationState.showAccountLoginResult(var2, (byte) 99, MusicPatch.field_p);
          MusicPatchPcmStream.field_o = true;
          PendingIntArrayQuery.field_i = ClientTimingSupport.correctedCurrentTimeMillis(0) + 15000L;
          return var2;
        }
        if (IntrusiveDequeCursor.field_g != 11) {
          return var2;
        }
        if (PendingHighScoreSubmission.field_r != 0) {
          return var2;
        }
        ArchiveNetworkClient.finishAccountConnectionAttempt((byte) 50);
        return var2;
    }

    final void startWithDefaultSize(int param0, String param1, byte param2) {
        try {
          this.readAppletParameters(param1, 480, param0, (byte) 62, 640);
          if (param2 >= -82) {
            this.field_y = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "nk.FA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void configureEnabledPacketTypes(boolean param0, boolean param1, boolean param2, byte param3, boolean param4) {
        this.enableCommonPacketTypes(3, false);
        if (param0) {
          this.enableControlAcknowledgments(-74);
        }
        if (param2) {
          this.enableHighScoreResponses(-1);
        }
        if (param4) {
          this.enableGameRequestResponses(-67);
        }
        if (param1) {
          this.enableAuxiliaryRequestResponses((byte) -47);
        }
        int var6 = -104 % ((param3 - 77) / 34);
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
          var8 = Lexicominos.field_L ? 1 : 0;
          var4 = ArchiveContainerDecoder.pollAccountMenuAction(DebouncedFieldValidator.field_e, param2, param1 + param1, FloatingScoreLabel.field_l);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (1 == var4) {
            var5_int = SingleChildWidgetContainer.pollAccountDetailsValidation(0, Base37LoginCredentials.createAccountEmailRequestValue(85), ChatPacketDecoder.createIdentifierRequestValue(false));
            if (var5_int != -1) {
              AccountServiceResult.handleAccountValidationReply(105, var5_int, MusicPatch.field_p, WordBoard.field_S);
              MusicPatch.field_p = null;
              WordBoard.field_S = null;
            }
            var11 = ModalDialog.takeAccountValidationResult((byte) -117);
            if (var11 != null) {
              PendingIntArrayQuery.setLoginIdentifierValidationResult(var11.booleanValue(), 0);
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = CachedArchiveFactory.pollAccountCreation(this.field_A, ClientStateMarker.getCurrentAccountIdentifier(false), IntHashTable.getAccountPassword(param1 ^ 1), TextLayout.getAccountEmailInput(25594), EmailValidationError.isAccountEmailUpdatesEnabled((byte) -101), 103, EmailLoginCredentials.getAccountAgeYears(true));
            if (var5_intLifetime1 != -1) {
              ByteStorage.completeAccountCreationRequest(var5_intLifetime1, -6258, MusicPatch.field_p, WordBoard.field_S);
              WordBoard.field_S = null;
              MusicPatch.field_p = null;
            }
          }
          if (var4 == 3) {
            if (PendingHighScoreSubmission.field_r != -1 &&
              0 != PendingHighScoreSubmission.field_r) {
              PendingHighScoreSubmission.field_r = -1;
              ArchiveRequest.resetAccountServiceRetryState((byte) 86);
            }
            if (!param0) {
              var5_intLifetime2 = TextLayout.pollGameLoginHandshake(IntHashTable.getAccountPassword(1), (byte) -25, this.field_y, false, ClientStateMarker.getCurrentAccountIdentifier(false), this.field_A);
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  FieldValidationState.showAccountLoginResult(var5_intLifetime2, (byte) 58, MusicPatch.field_p);
                  MusicPatch.field_p = null;
                } else {
                  HighScoreNameEntry.field_a = MusicPatchEnvelope.field_f;
                  ArchiveNetworkClient.finishAccountConnectionAttempt((byte) 50);
                  IntrusiveDequeCursor.field_g = 10;
                  MeshDepthBuckets.field_d = false;
                }
              }
            } else {
              MusicPatchPcmStream.field_o = false;
            }
          }
          if (4 == var4) {
            if (MidiPcmStream.field_F) {
              ClientRasterPresenter.clearSessionCookieAndReload(RichTextLayout.getHostApplet(-14047), (byte) 125);
            } else {
              IntrusiveDequeCursor.field_g = 10;
              MeshDepthBuckets.field_d = true;
            }
          }
          if (var4 == 5) {
            BufferedSocket.openQuitPage(0, RichTextLayout.getHostApplet(param1 ^ -14047));
          }
          if (var4 == 6 &&
            AccountCreationResultPanel.field_tb) {
            IntrusiveDequeCursor.field_g = 10;
          }
          if (7 == var4) {
            TypedCommandBuffer.openServerListPage(RichTextLayout.getHostApplet(-14047), 12);
          }
          if (var4 == 8) {
            ClientRasterPresenter.clearSessionCookieAndReload(RichTextLayout.getHostApplet(-14047), (byte) 123);
          }
          if (var4 == 9) {
            LoginIdentifier.openSupportPage(RichTextLayout.getHostApplet(-14047), true);
          }
          if (var4 == 10) {
            SpriteGeometry.field_q.writeCipheredByte(17, 0);
          }
          if (var4 == 11) {
            ClientTimingSupport.reloadAppletPage(20104, RichTextLayout.getHostApplet(-14047));
          }
          if (12 == var4) {
            ReflectionCheckRequest.openAppletRelativePage(WidgetStyleBase.getPendingAccountPagePath(32), -120, RichTextLayout.getHostApplet(param1 - 14047));
          }
          if (13 == var4) {
            try {
              if (MatchingFieldValidator.field_m == null) {
                MatchingFieldValidator.field_m = new AsyncUrlDownload(AppletRuntimeResources.field_a, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (MatchingFieldValidator.field_m.pollDownloadCompletion(74)) {
                var12 = MatchingFieldValidator.field_m.getDownloadedResponse((byte) -65);
                if (var12 != null) {
                  var7 = NetworkArchiveRequest.decodeCp1252String(var12.position, var12.payload, (byte) 16, 0);
                  ArchiveProvider.handleCountryListResponse(var7, (byte) 110);
                } else {
                  var9 = (String) null;
                  ArchiveProvider.handleCountryListResponse((String) null, (byte) 122);
                }
                MatchingFieldValidator.field_m = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              HyperlinkWidgetPainter.reportClientError("S1", (Throwable) ((Object) var5), 1);
              var10 = (String) null;
              ArchiveProvider.handleCountryListResponse((String) null, (byte) 118);
              MatchingFieldValidator.field_m = null;
            }
          }
          if (15 == var4) {
            IntrusiveDequeCursor.field_g = 10;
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

    private final void enableControlAcknowledgments(int param0) {
        TileDropComponent.field_o[1] = true;
        int var2 = 65 % ((62 - param0) / 33);
    }

    protected NetworkGameClient() {
    }

    final void dispatchCommonPacket(int param0) {
        int stackIn_30_0 = 0;
        boolean stackIn_31_1 = false;
        int var2;
        ChatMessage var3;
        int var4;
        var4 = Lexicominos.field_L ? 1 : 0;
        if (param0 != -6721) {
          return;
        }
        var2 = ArchiveSourceManager.field_d;
        if (var2 < 64 &&
          TileDropComponent.field_o[var2]) {
          if (var2 == 0) {
            return;
          }
          if (var2 == 1) {
            DialogTransitionPhase.handleControlAcknowledgment(false);
          } else {
            if (2 == var2) {
              MidiPcmStream.handleHighScoreResponse(0);
            } else {
              if (var2 == 3) {
                QuickChatPhrase.handleAchievementResponse(false);
              } else {
                if (var2 != 4) {
                  if (var2 == 5) {
                    ArchiveSourceManager.handleLookupResponse(1);
                  } else {
                    if (var2 == 6) {
                      BufferedSocket.handleRankingResponse(param0 ^ -6708);
                    } else {
                      if (var2 != 7) {
                        if (8 != var2) {
                          if (var2 == 16) {
                            InteractiveWidget.handleDisplayNameUpdate(-1);
                          } else {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (13 == var2) {
                                SocialUpdateHandler.handleSocialUpdatePacket(15);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenUrlPacket(126);
                                return;
                              }
                              if (var2 == 18) {
                                NodeHashTableIterator.handleLoginCapabilityReset((byte) -117);
                                return;
                              }
                              HyperlinkWidgetPainter.reportClientError("MGS1: " + StandardContentDialog.formatGamePacketDiagnostics(param0 ^ 6689), (Throwable) null, 1);
                              ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-118);
                              return;
                            }
                            stackIn_30_0 = 0;
                            stackIn_31_1 = (var2 == 12);
                            var3 = ChatPacketDecoder.decodeIncomingChatMessage(stackIn_30_0, stackIn_31_1);
                            TileDropComponent.appendUniqueChatMessage(var3, param0 + 6833);
                          }
                        } else {
                          BufferedSocket.queueReflectionCheckRequest((byte) -127, EmailLoginCredentials.field_c, IntroAnimationDecoder.field_a, AppletRuntimeResources.field_a);
                        }
                      } else {
                        this.readSessionCookieUpdate(16);
                      }
                    }
                  }
                } else {
                  AccountCreationResultPanel.handleGameRequestResponse((byte) -124);
                }
              }
            }
          }
          return;
        }
        HyperlinkWidgetPainter.reportClientError("MGS2: " + StandardContentDialog.formatGamePacketDiagnostics(param0 + 6632), (Throwable) null, param0 + 6722);
        ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-79);
        return;
    }

    private final void handleOpenUrlPacket(int param0) {
        int var4 = 0;
        byte[] var5 = null;
        int var2 = IntroAnimationDecoder.field_a.readUnsignedByte(true);
        int var3 = 0 != (var2 & 1) ? 1 : 0;
        if (param0 > 125) {
          var4 = -1 + EmailLoginCredentials.field_c;
          var5 = new byte[var4];
          IntroAnimationDecoder.field_a.readCipheredBytes(var4, 0, 55, var5);
          LoginMethod.openExternalUrl(var3 != 0, true, AccountTextSupport.decodeCp1252Bytes((byte) -55, var5), RichTextLayout.getHostApplet(-14047));
          return;
        }
    }

    private final void enableAuxiliaryRequestResponses(byte param0) {
        if (param0 != -47) {
          return;
        }
        TileDropComponent.field_o[5] = true;
    }

    static {
        field_z = 0;
        field_C = "Player names can be up to 12 letters, numbers and underscores";
        field_t = "Connection timed out. Please try using a different server.";
    }
}
