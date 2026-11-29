/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameAppletShell {
    private int field_o;
    private boolean field_x;
    private int field_t;
    static Sprite[] field_w;
    private int field_r;
    String field_s;
    static ResourceArchive field_q;
    static String[][] field_n;
    private int field_B;
    private int field_A;
    static String field_v;
    private boolean field_p;
    private boolean field_z;
    private long field_u;
    private int field_y;

    private final void enablePacketTwo(int param0) {
        LabeledCheckboxRenderer.field_b[2] = true;
        if (param0 != -9859) {
          this.field_s = (String) null;
        }
    }

    final void configureGamePacketHandlers(boolean param0, byte param1, boolean param2, boolean param3, boolean param4) {
        this.enableDefaultPacketHandlers(false, false);
        if (param0) {
          this.enablePacketHandler(1);
        }
        if (param2) {
          this.enablePacketTwo(-9859);
        }
        int var6 = 107 / ((param1 - 27) / 46);
        if (param4) {
          this.enablePacketFour(22810);
        }
        if (param3) {
          this.enablePacketFive(110);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_w = null;
        field_q = null;
        field_v = null;
        field_n = (String[][]) null;
        if (param0 < 48) {
          field_q = (ResourceArchive) null;
        }
    }

    final int reconnectAndResendRequests(byte param0) {
        int var2;
        AccountTextInput var3;
        var2 = this.attemptReconnect((byte) 86);
        if (var2 == 0 ||
          var2 == 1) {
          if (LabeledCheckboxRenderer.field_b[1]) {
            MouseInputHandler.resendClientMetricsRequests(-1, 2);
          }
          if (LabeledCheckboxRenderer.field_b[2]) {
            WidgetAppearance.resendHighscoreSubmissionsAndQueries((byte) -52, 3);
          }
          if (LabeledCheckboxRenderer.field_b[3]) {
            GuestPlayConfirmationForm.resendPendingAchievementRequests(4, (byte) -125);
          }
          if (LabeledCheckboxRenderer.field_b[4]) {
            DialogTransitionStage.resendProgressRecordRequests(5, 21121);
          }
          if (LabeledCheckboxRenderer.field_b[5]) {
            KeyboardInputHandler.resendPendingSavedDataPackets(85, 6);
          }
          if (LabeledCheckboxRenderer.field_b[6]) {
            ArchiveIndex.resendRankingQueries((byte) -69, 7);
          }
          if (LabeledCheckboxRenderer.field_b[8]) {
            IndexedSpriteState.initializeReflectionCheckQueue(-124);
          }
        }
        if (param0 > -103) {
          var3 = (AccountTextInput) null;
          NetworkGameClient.pollAccountDetailsValidation((byte) -21, (AccountTextInput) null, (AccountTextInput) null);
        }
        return var2;
    }

    private final void initializePacketLengths(boolean param0) {
        MineAudioAndAssetSupport.field_g[2] = -2;
        MineAudioAndAssetSupport.field_g[4] = -1;
        MineAudioAndAssetSupport.field_g[5] = -1;
        MineAudioAndAssetSupport.field_g[12] = -1;
        MineAudioAndAssetSupport.field_g[18] = 1;
        MineAudioAndAssetSupport.field_g[1] = 16;
        MineAudioAndAssetSupport.field_g[7] = -1;
        MineAudioAndAssetSupport.field_g[16] = -1;
        MineAudioAndAssetSupport.field_g[11] = -1;
        MineAudioAndAssetSupport.field_g[3] = -1;
        MineAudioAndAssetSupport.field_g[6] = -2;
        MineAudioAndAssetSupport.field_g[8] = -2;
        MineAudioAndAssetSupport.field_g[13] = -1;
        MineAudioAndAssetSupport.field_g[9] = -1;
        MineAudioAndAssetSupport.field_g[17] = -1;
        if (param0) {
          this.field_z = false;
        }
        MineAudioAndAssetSupport.field_g[10] = -1;
    }

    final void serviceFramework(boolean param0, int param1) {
        int stackIn_23_0 = 0;
        int stackIn_96_0 = 0;
        boolean stackIn_97_1 = false;
        String stackIn_99_2 = null;
        boolean stackIn_100_3;
        int stackIn_130_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = MinerDisturbance.field_ab;
        if (CachedArchiveSource.field_o != null) {
          if (MineMenuInitialization.field_d == null) {
            var6 = IntHashTable.getAppletContainer(24255);
            var4 = var6.getSize();
            CachedArchiveSource.field_o.setRequestedSize(false, var4.height, var4.width);
          }
          CachedArchiveSource.field_o.updateViewport(565);
        }
        PlaceSilverOreEditorTool.applyQueuedKeyboardChanges(114);
        EmailFormatValidator.snapshotPointerInput(10525);
        if (!PlaceBouldersEditorTool.shouldDrawStartupFrame((byte) 120) &&
          ClientStartupState.field_b != 11) {
          ModalDialogHost.processOverlayDialogInput((byte) 22);
        }
        if (null != AccountTextInput.field_e) {
          AchievementQuery.field_n = AccountTextInput.field_e.pollRotation((byte) -124);
        }
        if (MusicPatchPcmStream.isGameSocketLoggedIn((byte) -110)) {
          var3 = ViewportSizingController.getTickRate((byte) -116) * 1200;
          if (this.field_z ||
            !(LabeledCheckboxRenderer.getKeyboardTickCount(24) <= var3) &&
            !(var3 >= LoadingTextAndAccountLabels.getTicksSinceMouseInput(-4440))) {
            this.field_z = false;
            ClientConnectionSupport.closeGameConnection(-75);
            ClientStartupSupport.enterInteractiveLoginStage((byte) -96);
            IntHashTable.showLoginResult(true, ClearRockEditorTool.field_a, 2);
            AlphaWidgetContainer.checkIdleLogoutDialogGuard((byte) -62);
            HighscoreAndContactSupport.field_e = true;
            PcmOutputWorker.field_f = 15000L + MonotonicClientClock.correctedCurrentTimeMillis((byte) -58);
          }
        }
        if (param1 != 18808) {
          return;
        }
        if (PlaceGoldOreEditorTool.field_f == -1 ||
          PlaceGoldOreEditorTool.field_f == 0) {
          stackIn_23_0 = (PlaceGoldOreEditorTool.field_f != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_23_0;
          PlaceGoldOreEditorTool.field_f = ClientConnectionSupport.pollArchiveNetwork((byte) -115);
          if (var3Lifetime1 != 0 &&
            0 == PlaceGoldOreEditorTool.field_f &&
            ClientStartupState.field_b == 11 &&
            !AwtRasterBuffer.canAttemptAutomaticReconnect(82)) {
            MinerMarket.showMenuAfterConnectionChange(-78);
          }
          if (PlaceGoldOreEditorTool.field_f != -1 &&
            0 != PlaceGoldOreEditorTool.field_f) {
            PcmOutputWorker.field_f = MonotonicClientClock.correctedCurrentTimeMillis((byte) -52) + 15000L;
          }
        }
        if (PlaceGoldOreEditorTool.field_f != -1 &&
          PlaceGoldOreEditorTool.field_f != 0) {
          if (10 <= SavedDataReadRequest.field_u) {
            if (ClientStartupState.field_b >= 10) {
              ClientStartupSupport.enterInteractiveLoginStage((byte) -110);
              if (PlaceGoldOreEditorTool.field_f == 3) {
                IntHashTable.showLoginResult(true, ResizableModalDialog.field_N, 256);
              } else {
                if (PlaceGoldOreEditorTool.field_f == 4) {
                  IntHashTable.showLoginResult(true, AccountConnectionResources.field_e, 256);
                } else {
                  if (PlaceGoldOreEditorTool.field_f == 2) {
                    IntHashTable.showLoginResult(true, MusicPatchEnvelope.field_k, 256);
                  } else {
                    if (PlaceGoldOreEditorTool.field_f != 5) {
                      IntHashTable.showLoginResult(true, IncomingGamePacketState.field_b, 256);
                    } else {
                      IntHashTable.showLoginResult(true, AppletStartupSupport.field_e, 5);
                    }
                  }
                }
              }
              HighscoreAndContactSupport.field_e = true;
            }
          } else {
            if (PlaceGoldOreEditorTool.field_f == 3) {
              this.showErrorPage((byte) -18, "js5crc");
            } else {
              if (PlaceGoldOreEditorTool.field_f != 4) {
                if (PlaceGoldOreEditorTool.field_f == 2) {
                  this.showErrorPage((byte) 120, "js5connect_full");
                } else {
                  if (PlaceGoldOreEditorTool.field_f == 5) {
                    this.showErrorPage((byte) -125, "outofdate");
                  } else {
                    this.showErrorPage((byte) -128, "js5connect");
                  }
                }
              } else {
                this.showErrorPage((byte) -29, "js5io");
              }
            }
          }
        }
        if ((-1 != PlaceGoldOreEditorTool.field_f &&
          PlaceGoldOreEditorTool.field_f != 0 ||
          AwtRasterBuffer.canAttemptAutomaticReconnect(106)) &&
          MonotonicClientClock.correctedCurrentTimeMillis((byte) -15) >= PcmOutputWorker.field_f) {
          HighscoreAndContactSupport.field_e = false;
          if (PlaceGoldOreEditorTool.field_f != -1 &&
            PlaceGoldOreEditorTool.field_f != 0) {
            PlaceGoldOreEditorTool.field_f = -1;
            MineDepthProfile.resetArchiveNetworkReadOffsets(-78);
          }
        }
        if (PlaceGoldOreEditorTool.field_f == 0 &&
          !AwtRasterBuffer.canAttemptAutomaticReconnect(param1 - 18752)) {
          HuffmanDecoder.field_a = false;
        }
        if (SavedDataReadRequest.field_u == 0 &&
          OutgoingGamePacketState.isMasterArchiveIndexReady((byte) 107)) {
          SavedDataReadRequest.field_u = 1;
        }
        if (SavedDataReadRequest.field_u == 1) {
          if (AccountFormState.field_c != 0) {
            PacketBuffer.field_r = TextHotspotBounds.openCachedResourceArchive(1, RadialSelectorWidget.field_Q);
          }
          ArchiveLoadRequirement.field_i = ClientStartupSupport.openStartupArchive(true, DelimitedTextRecord.field_p, false, 1, true);
          SoftwareMesh.field_r = ClientStartupSupport.openStartupArchive(true, DropTargetWidgetContainer.field_N, false, 1, true);
          StrongCacheValueEntry.field_C = ClientStartupSupport.openStartupArchive(true, IntHashTable.field_c, false, 1, true);
          RadialSelectorWidget.field_P = SoftwareMesh.field_r;
          SavedDataReadRequest.field_u = 2;
          field_q = ArchiveLoadRequirement.field_i;
        }
        if (SavedDataReadRequest.field_u == 2) {
          if (null != PacketBuffer.field_r &&
            PacketBuffer.field_r.ensureIndexLoaded((byte) 83)) {
            if (PacketBuffer.field_r.hasGroupName(false, "")) {
              if (PacketBuffer.field_r.tryLoadGroupByName(false, "")) {
                ToggleEndGameScreenAction.loadSharedInterfaceText(9259, PacketBuffer.field_r);
                PacketBuffer.field_r = null;
                ResizableModalDialog.resetFrameTimingHistory(4462);
              }
            } else {
              PacketBuffer.field_r = null;
            }
          }
          if (null == PacketBuffer.field_r) {
            SavedDataReadRequest.field_u = 3;
          }
        }
        if (3 == SavedDataReadRequest.field_u &&
          DefaultTextWidgetRenderer.areStartupUiAssetsReady(SoftwareMesh.field_r, 4, ArchiveLoadRequirement.field_i, StrongCacheValueEntry.field_C) &&
          ClientStartupSupport.tryLoadStartupArchiveGroups(StrongCacheValueEntry.field_C, (byte) 124)) {
          FullscreenStatusDialog.clearStartupLoadingBarResources((byte) 123);
          ArchiveRequest.guardProgressReplyDispatch(-1719110238);
          ResourceArchive.field_c = BufferedSocket.field_e;
          IntegerArrayQuery.field_q = false;
          RankingQuery.initializeStartupInterface(PlaceBonesEditorTool.field_e, ArchiveLoadRequirement.field_i, 43, StrongCacheValueEntry.field_C, SoftwareMesh.field_r);
          if (UnderlinedLinkRenderer.field_e ||
            null != RichTextLayout.field_q) {
            stackIn_96_0 = param1 + 1123;
            stackIn_97_1 = !(UnderlinedLinkRenderer.field_e);
            stackIn_99_2 = RichTextLayout.field_q;
            stackIn_100_3 = !(UnderlinedLinkRenderer.field_e);
            LoginDialogSupport.openLoginPanelDialog(stackIn_96_0, stackIn_97_1, stackIn_99_2, stackIn_100_3);
          }
          if (AccountRequestState.field_d) {
            MineMusicAndScoreState.showProgressDialogAndPostAction((byte) -69);
          }
          if (ArchiveLoadRequirement.field_o == null) {
            ArchiveLoadRequirement.field_o = IntHashTable.getStartupAudioController(param1 - 17950);
            MineHintPopup.field_I = ModalDialogHost.getStartupAudioFrameDuration((byte) -67);
          }
          MineIntroAndHintSupport.loadStartupIntroAssets((byte) 104, StrongCacheValueEntry.field_C, ArchiveLoadRequirement.field_o, MineHintPopup.field_I);
          SoftwareMesh.field_r = null;
          ArchiveLoadRequirement.field_i = null;
          StrongCacheValueEntry.field_C = null;
          DisplayMode.checkAppletUsernameParameter(true, (java.applet.Applet) (this));
          ResizableModalDialog.resetFrameTimingHistory(param1 ^ 22550);
          SavedDataReadRequest.field_u = 10;
        }
        if (SavedDataReadRequest.field_u == 10) {
          if (AccountFormState.field_c != 0) {
            ClientStartupState.field_c = TextHotspotBounds.openCachedResourceArchive(1, TextLineMetrics.field_f);
          }
          SavedDataReadRequest.field_u = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (SavedDataReadRequest.field_u == 11) {
          if (ClientStartupState.field_c != null && (!ClientStartupState.field_c.ensureIndexLoaded((byte) 84) ||
            !ClientStartupState.field_c.tryLoadAllGroups(-1))) {
            LoadingStatusDisplay.setStartupProgress(true, ValidationStatusIcon.formatArchiveLoadingProgress(MineAudioAndAssetSupport.field_d, ProxySocketConnector.field_g, false, ClientStartupState.field_c), 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            MouseWheelInput.field_a = true;
            SavedDataReadRequest.field_u = 12;
          }
        }
        if (SavedDataReadRequest.field_u == 12 &&
          !MouseWheelInput.field_a) {
          SavedDataReadRequest.field_u = 13;
        }
        if (SavedDataReadRequest.field_u == 13) {
          var3Lifetime2 = 1;
          if (null != DialWidgetRenderer.field_d) {
            stackIn_130_0 = (!DialWidgetRenderer.field_d.pollArchiveRequirements(true)) ? 0 : 1;
            var3Lifetime2 = stackIn_130_0;
            LoadingStatusDisplay.setStartupProgress(true, DialWidgetRenderer.field_d.field_g, DialWidgetRenderer.field_d.field_c);
          }
          if (var3Lifetime2 != 0) {
            SavedDataReadRequest.field_u = 20;
          }
        }
        if (!param0 &&
          SessionTransitionSupport.field_a) {
          AwtRasterBuffer.detachCanvasInputListeners(GameCanvasState.field_c, 0);
          this.recreateGameCanvas(-111);
          CanvasSupport.attachCanvasInputListeners((byte) -13, GameCanvasState.field_c);
        }
        if (LabeledCheckboxRenderer.field_b[8]) {
          AchievementPopupEntry.queueReflectionCheckReplies(param1 + 5875);
        }
    }

    private final void enablePacketFive(int param0) {
        LabeledCheckboxRenderer.field_b[5] = true;
        if (param0 <= 104) {
          this.initializeFramework(false, -107, (byte) 111, 87, 84, 120, -94, -19);
        }
    }

    private final int attemptReconnect(byte param0) {
        int var2;
        if (param0 <= 67) {
          return -114;
        }
        if (this.field_i) {
          return -1;
        }
        if (!AwtRasterBuffer.canAttemptAutomaticReconnect(101)) {
          return -1;
        }
        if (HighscoreAndContactSupport.field_e) {
          return -1;
        }
        var2 = PlaceIronOreEditorTool.pollGameLoginHandshake(this.field_A, false, this.field_p, QuickChatPhrase.getAccountNameForCurrentFlow((byte) 119), true, ClientSoundAndShortcutSupport.getAccountPasswordForCurrentFlow((byte) -42));
        if (var2 == -1) {
          return -1;
        }
        if (var2 != 0 &&
          var2 != 1) {
          if (!RichTextWidget.field_M) {
            this.showErrorPage((byte) -120, "reconnect");
          }
          ClientStartupSupport.enterInteractiveLoginStage((byte) -33);
          IntHashTable.showLoginResult(true, TextLayout.field_g, var2);
          HighscoreAndContactSupport.field_e = true;
          PcmOutputWorker.field_f = 15000L + MonotonicClientClock.correctedCurrentTimeMillis((byte) -89);
          return var2;
        }
        if (11 == ClientStartupState.field_b &&
          PlaceGoldOreEditorTool.field_f == 0) {
          MinerMarket.showMenuAfterConnectionChange(-73);
        }
        return var2;
    }

    final void startWithDefaultSize(String param0, int param1, int param2) {
        try {
          this.readAppletParameters(param0, param1, 640, 480, param2 ^ 6576);
          if (param2 != -6622) {
            this.field_x = false;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ob.R(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void enablePacketHandler(int param0) {
        LabeledCheckboxRenderer.field_b[param0] = true;
    }

    private final void enablePacketFour(int param0) {
        if (param0 != 22810) {
          this.field_B = -24;
        }
        LabeledCheckboxRenderer.field_b[4] = true;
    }

    private final void readAppletParameters(String param0, int param1, int param2, int param3, int param4) {
        boolean stackIn_9_1 = false;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        Throwable decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        String var7 = null;
        Exception var7_ref = null;
        String var8 = null;
        String var9 = null;
        String var10 = null;
        String var11 = null;
        try {
          var6_int = -94 % ((param4 - 70) / 39);
          try {
            if (!this.allowAppletStartup((byte) -50)) {
              return;
            }
            this.field_s = this.getCodeBase().getHost();
            var7 = this.field_s.toLowerCase();
            stackIn_9_1 = (var7.equals("jagex.com")) || (var7.endsWith(".jagex.com"));
            this.field_p = stackIn_9_1;
            this.field_y = Integer.parseInt(this.getParameter("gameport1"));
            this.field_o = Integer.parseInt(this.getParameter("gameport2"));
            var8 = this.getParameter("servernum");
            if (var8 != null) {
              this.field_t = Integer.parseInt(var8);
            }
            this.field_B = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_u = Long.parseLong(this.getParameter("instanceid"));
            this.field_x = this.getParameter("member").equals("yes");
            var9 = this.getParameter("lang");
            if (var9 != null) {
              this.field_r = Integer.parseInt(var9);
            }
            if (this.field_r >= 5) {
              this.field_r = 0;
            }
            var10 = this.getParameter("affid");
            if (var10 != null) {
              this.field_A = Integer.parseInt(var10);
            }
            AccountRequestState.field_d = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(param2, param1, this.field_B, 3, param0, param3, 32);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var7_ref = (Exception) (Object) decompiledCaughtException;
            var11 = (String) null;
            MidiPcmStream.reportClientError((Throwable) ((Object) var7_ref), 1, (String) null);
            this.showErrorPage((byte) -125, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_25_0 = var6;
          stackIn_25_1 = new StringBuilder().append("ob.V(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void handleOpenUrlPacket(int param0) {
        int var2 = IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
        int var3 = (1 & var2) != 0 ? 1 : 0;
        int var4 = PlaceRockEditorTool.field_d - 1;
        byte[] var5 = new byte[var4];
        IncomingGamePacketState.field_a.readCipheredBytes(var5, 113, var4, param0);
        Bzip2State.openExternalUrl(RichTextLayout.getActiveApplet(-98), FullscreenStatusDialog.decodeCp1252Bytes(var5, 88), 11050, var3 != 0);
    }

    final static boolean isGameConnectionReady(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 != -1) {
          field_q = (ResourceArchive) null;
        }
        stackIn_6_0 = (AwtRasterBuffer.field_i != null) && (GuestPlayConfirmationForm.field_Q.hasReadyGameSocket(param0 ^ -18545));
        return stackIn_6_0;
    }

    private final void enableDefaultPacketHandlers(boolean param0, boolean param1) {
        LabeledCheckboxRenderer.field_b[3] = true;
        LabeledCheckboxRenderer.field_b[16] = true;
        LabeledCheckboxRenderer.field_b[8] = param0;
        LabeledCheckboxRenderer.field_b[18] = true;
        if (param1) {
          this.field_o = 34;
        }
        LabeledCheckboxRenderer.field_b[7] = true;
        LabeledCheckboxRenderer.field_b[17] = true;
        LabeledCheckboxRenderer.field_b[0] = true;
    }

    final void updateLoginFlow(int param0) {
        int discarded$1 = 0;
        int discarded$2 = 0;
        int var3 = MinerDisturbance.field_ab;
        if (ClientMetricsRequest.isMainUiReady(-11)) {
          discarded$1 = this.processAccountUiActions(true, false, MineMenuInitialization.field_d != null ? true : false);
        } else {
          if (10 <= SavedDataReadRequest.field_u) {
            if (!UiWidget.hasStartupIntroFinished(param0 ^ -94)) {
              AccountServiceResult.advanceStartupIntroFrame(127);
            } else {
              if (ClientStartupState.field_b != 0) {
                ProgressRecordSubmission.processAccountDialogInput(AchievementQuery.field_n, (byte) -109);
              } else {
                discarded$2 = this.processAccountUiActions(true, false, false);
              }
            }
          }
        }
        if (param0 != 10) {
          this.enableDefaultPacketHandlers(true, true);
        }
    }

    private final void readSessionCookieUpdate(int param0) {
        String var2 = NanoFrameTimer.readIncomingPacketString((byte) -124);
        PlaceEffluviumOreEditorTool.writeAppletSessionCookie(var2, RichTextLayout.getActiveApplet(-116), (byte) -15);
        if (param0 != -18) {
          this.reconnectAndResendRequests((byte) 99);
        }
    }

    final void initializeFramework(boolean param0, int param1, byte param2, int param3, int param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        if (param2 != -121) {
          this.updateLoginFlow(-25);
        }
        this.setBackground(java.awt.Color.black);
        AccountFormState.field_c = this.field_r;
        ConfirmedEmailAvailabilityValidator.selectLocalizedLoadingMessages(122, AccountFormState.field_c);
        DialWidgetRenderer.initializeGameConnectionState(ClientPlatformState.field_a, this.field_t, this.field_B, param1, this.field_y, this.field_u, this.field_o, this.field_s, this.field_x, 5000, true, param0, 5000, AccountFormState.field_c);
        MineGridAndClientState.initializeAppletClientComponents(this.field_t, ClientPlatformState.field_a, AccountFormState.field_c, this.field_s, this.field_o, param1, 20, this.field_B, this.field_y);
        MineMusicAndScoreState.initializePunctuationKeyMappings((byte) 109);
        AccountTextInput.field_e = StrongCacheValueEntry.createMouseWheelInput((byte) 119);
        CanvasSupport.attachCanvasInputListeners((byte) -13, GameCanvasState.field_c);
        DropTargetWidgetContainer.field_N = param5;
        IntHashTable.field_c = param7;
        DelimitedTextRecord.field_p = param4;
        TextLineMetrics.field_f = param6;
        RadialSelectorWidget.field_Q = param3;
        this.initializePacketLengths(false);
        MouseWheelInput.clearSessionFeatureFlags(true);
    }

    private final int processAccountUiActions(boolean param0, boolean param1, boolean param2) {
        try {
          String stackIn_63_0 = null;
          boolean stackIn_64_1 = false;
          Object stackIn_69_0 = null;
          boolean stackIn_70_1 = false;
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
          var8 = MinerDisturbance.field_ab;
          var4 = ResourceArchive.pollAccountScreen(AchievementQuery.field_n, AccountFormState.field_c, param2, 65);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = NetworkGameClient.pollAccountDetailsValidation((byte) 112, IsaacRandom.getLoginIdentifierPrefill(15), UiWidget.getAccountNameInput(0));
            if (-1 != var5_int) {
              ImageProducerRasterBuffer.completeAccountNameCheck(-21614, TextLayout.field_g, var5_int, FillOilEditorTool.field_i);
              TextLayout.field_g = null;
              FillOilEditorTool.field_i = null;
            }
            var10 = CenterCameraOnMinerAction.takeEmailAvailabilityResponse(103);
            if (var10 != null) {
              SingleChildWidgetContainer.completePendingEmailAvailabilityQuery((byte) 17, var10.booleanValue());
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = MineDebrisParticle.pollAccountCreation(DisplayNameSelectionPanel.getCurrentLoginIdentifier(-124), SessionTransitionSupport.getAccountCreationOptIn(true), AccountDialogHostState.getPendingRegistrationAge((byte) -95), QuickChatPhrase.getAccountNameForCurrentFlow((byte) 123), ClientSoundAndShortcutSupport.getAccountPasswordForCurrentFlow((byte) 63), this.field_A, -14543);
            if (-1 != var5_intLifetime1) {
              NetworkArchiveRequest.completeAccountCreationRequest(TextLayout.field_g, FillOilEditorTool.field_i, (byte) -98, var5_intLifetime1);
              TextLayout.field_g = null;
              FillOilEditorTool.field_i = null;
            }
          }
          if (var4 == 3) {
            if (PlaceGoldOreEditorTool.field_f != -1 &&
              PlaceGoldOreEditorTool.field_f != 0) {
              PlaceGoldOreEditorTool.field_f = -1;
              MineDepthProfile.resetArchiveNetworkReadOffsets(-93);
            }
            if (param1) {
              HighscoreAndContactSupport.field_e = false;
            } else {
              var5_intLifetime2 = PlaceIronOreEditorTool.pollGameLoginHandshake(this.field_A, false, this.field_p, QuickChatPhrase.getAccountNameForCurrentFlow((byte) 127), false, ClientSoundAndShortcutSupport.getAccountPasswordForCurrentFlow((byte) 126));
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  IntHashTable.showLoginResult(true, TextLayout.field_g, var5_intLifetime2);
                  TextLayout.field_g = null;
                } else {
                  DelayedGamePacket.field_n = MarkerSlider.field_Q;
                  MinerMarket.showMenuAfterConnectionChange(-100);
                  SecondaryNodeDeque.field_b = false;
                  ClientStartupState.field_b = 10;
                }
              }
            }
          }
          if (var4 == 4) {
            if (!PlaceBonesEditorTool.field_e) {
              SecondaryNodeDeque.field_b = true;
              ClientStartupState.field_b = 10;
            } else {
              DequeWidgetContainer.clearAppletSession(13569, RichTextLayout.getActiveApplet(-89));
            }
          }
          if (5 == var4) {
            SocketArchiveNetworkClient.openQuitPage(13, RichTextLayout.getActiveApplet(-84));
          }
          if (var4 == 6 &&
            IntegerArrayQuery.field_q) {
            ClientStartupState.field_b = 10;
          }
          if (var4 == 7) {
            IntrusiveNodeHashTable.openServerListPage((byte) -114, RichTextLayout.getActiveApplet(-112));
          }
          if (var4 == 8) {
            DequeWidgetContainer.clearAppletSession(13569, RichTextLayout.getActiveApplet(-112));
          }
          if (var4 == 9) {
            ClientSocketRequestState.openSupportPage(RichTextLayout.getActiveApplet(-77), (byte) -27);
          }
          if (var4 == 10) {
            OutgoingGamePacketState.field_c.writeCipheredByte((byte) -51, 17);
          }
          if (var4 == 11) {
            MarkerSlider.reloadAppletPage(RichTextLayout.getActiveApplet(-108), 30433);
          }
          if (!param0) {
            return 19;
          }
          if (12 == var4) {
            ContentTransitionDialog.openAppletRelativePage(RichTextLayout.getActiveApplet(-86), 68, DequeWidgetContainer.getPendingAccountPagePath(0));
          }
          if (13 == var4) {
            try {
              if (null == SavedDataWriteRequest.field_u) {
                SavedDataWriteRequest.field_u = new AsyncUrlDownload(ClientPlatformState.field_a, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (SavedDataWriteRequest.field_u.pollDownloadCompletion((byte) 105)) {
                var11 = SavedDataWriteRequest.field_u.getDownloadedResponse(0);
                if (var11 != null) {
                  var7 = TitleMusicAndTextSupport.decodeCp1252String((byte) 31, var11.position, var11.payload, 0);
                  stackIn_63_0 = var7;
                  stackIn_64_1 = !(param0);
                  DialogMessagePane.handleCountryListResponse(stackIn_63_0, stackIn_64_1);
                } else {
                  var9 = (String) null;
                  DialogMessagePane.handleCountryListResponse((String) null, false);
                }
                SavedDataWriteRequest.field_u = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              MidiPcmStream.reportClientError((Throwable) ((Object) var5), 1, "S1");
              stackIn_69_0 = null;
              stackIn_70_1 = !(param0);
              DialogMessagePane.handleCountryListResponse((String) (stackIn_69_0), stackIn_70_1);
              SavedDataWriteRequest.field_u = null;
            }
          }
          if (var4 == 15) {
            ClientStartupState.field_b = 10;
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

    final void dispatchCommonPacket(int param0) {
        boolean stackIn_32_0 = false;
        int var2;
        ChatHistoryEntry var3;
        int var4;
        var4 = MinerDisturbance.field_ab;
        var2 = AlphaWidgetContainer.field_K;
        if (param0 < 21) {
          this.readSessionCookieUpdate(49);
        }
        if (var2 < 64 &&
          LabeledCheckboxRenderer.field_b[var2]) {
          if (var2 == 0) {
            return;
          }
          if (var2 == 1) {
            ClientSocketRequestState.handleClientMetricsReply(22288);
          } else {
            if (var2 == 2) {
              DelimitedTextRecord.readHighscoreResponse(0);
            } else {
              if (3 != var2) {
                if (var2 == 4) {
                  ArchiveRequest.handleProgressRecordReply((byte) -67);
                } else {
                  if (var2 != 5) {
                    if (var2 == 6) {
                      DelayedGamePacket.handleRankingResponse((byte) -105);
                    } else {
                      if (var2 != 7) {
                        if (var2 != 8) {
                          if (16 == var2) {
                            LoginCredentials.readAndNormalizeAccountIdentifier((byte) -125);
                          } else {
                            if (var2 != 11 &&
                              12 != var2) {
                              if (var2 == 13) {
                                TextFieldValidator.handleContactRosterPacket(false);
                                return;
                              }
                              if (17 == var2) {
                                this.handleOpenUrlPacket(0);
                                return;
                              }
                              if (18 == var2) {
                                SoundCache.handleSessionFlagResetPacket(true);
                                return;
                              }
                              MidiPcmStream.reportClientError((Throwable) null, 1, "MGS1: " + ArchiveLoadRequirement.formatInboundPacketDebug((byte) 86));
                              ClientConnectionSupport.closeGameConnection(-106);
                              return;
                            }
                            stackIn_32_0 = (12 == var2);
                            var3 = PlaceGoldOreEditorTool.readIncomingChatRecord(stackIn_32_0, -2);
                            DequeWidgetContainer.appendUniqueChatMessage(var3, (byte) -51);
                          }
                        } else {
                          MineMenuRenderSupport.readReflectionCheckRequest(ClientPlatformState.field_a, IncomingGamePacketState.field_a, PlaceRockEditorTool.field_d, true);
                        }
                      } else {
                        this.readSessionCookieUpdate(-18);
                      }
                    }
                  } else {
                    ClientTextAndRasterSupport.handleSavedDataReply(115);
                  }
                }
              } else {
                AchievementQuery.handleAchievementResponse(-15003);
              }
            }
          }
          return;
        }
        MidiPcmStream.reportClientError((Throwable) null, 1, "MGS2: " + ArchiveLoadRequirement.formatInboundPacketDebug((byte) 57));
        ClientConnectionSupport.closeGameConnection(-74);
    }

    private final static int pollAccountDetailsValidation(byte param0, AccountTextInput param1, AccountTextInput param2) {
        RuntimeException var3 = null;
        String var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 112) {
            field_v = (String) null;
          }
          var4 = (String) null;
          stackIn_3_0 = PcmOutputWorker.pollAccountServiceRequest(0, -45, false, 0, param1, (String) null, param2);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ob.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final int pollAccountUiActions(boolean param0, boolean param1) {
        if (!param1) {
          this.field_r = -75;
        }
        return this.processAccountUiActions(true, true, param0);
    }

    protected NetworkGameClient() {
    }

    static {
        field_v = "Breathe toxic gas as if it were air; the essential purchase for any effluvium miner. Without this, you'll start to choke in seconds.";
        field_n = new String[][]{null, new String[]{"What a wonderful example of the common killer pinniped. On dry land, it's quite slow, but once in the water it's an awe-inspiring predator. It remains vulnerable to explosions, being frozen and being crushed by ice."}};
    }
}
