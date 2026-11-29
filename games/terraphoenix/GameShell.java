/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class GameShell extends GameApplet {
    private boolean field_r;
    private int field_A;
    private long field_t;
    private int field_o;
    private int field_x;
    private int field_B;
    private boolean field_s;
    static LoginMethodPreference field_u;
    private boolean field_q;
    static Sprite field_p;
    private int field_v;
    String field_w;
    static int field_C;
    private int field_z;
    static HighscoreQuery field_y;

    private final static boolean tryLoadStartupArchiveGroups(byte param0, Archive param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_1_0 = false;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -25 % ((param0 - 30) / 34);
          stackIn_1_0 = param1.tryLoadAllGroups((byte) -128);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("gf.VC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    private final void enablePacketOne(int param0) {
        WhirlpoolHasher.field_c[1] = true;
        if (param0 != 10001) {
          this.field_r = false;
        }
    }

    private final void enablePacketFive(byte param0) {
        WhirlpoolHasher.field_c[5] = true;
        if (param0 != -113) {
          this.enablePacketTwo(45);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -110) {
          field_y = (HighscoreQuery) null;
        }
        field_u = null;
        field_p = null;
        field_y = null;
    }

    private final void handleOpenBrowserPagePacket(byte param0) {
        int var2 = LevelEditor.field_j.readUnsignedByte(-16384);
        if (param0 != -118) {
          String var6 = (String) null;
          this.readAppletParameters(-109, -4, -25, (String) null, -60);
        }
        int var3 = 0 != (var2 & 1) ? 1 : 0;
        int var4 = IncomingPacketState.field_d - 1;
        byte[] var5 = new byte[var4];
        LevelEditor.field_j.readCipheredBytes(0, var5, var4, 0);
        PcmResampler.openExternalUrl(AppletAndClientServices.getHostApplet(false), var3 != 0, BrowserCookieSupport.decodeCp1252Bytes(0, var5), param0 + 118);
    }

    final int reconnectAndResendRequests(byte param0) {
        int var2;
        var2 = this.attemptReconnect((byte) 78);
        if (param0 != -13) {
          this.field_o = 117;
        }
        if (var2 == 0 ||
          1 == var2) {
          if (WhirlpoolHasher.field_c[1]) {
            PasswordFieldStyle.resendPendingLeaderboardRequests(48, 2);
          }
          if (WhirlpoolHasher.field_c[2]) {
            AccountConnectionPhase.resendHighscoreSubmissionsAndQueries(3, (byte) -74);
          }
          if (WhirlpoolHasher.field_c[3]) {
            IntrusiveNode.resendPendingAchievementRequests(20840, 4);
          }
          if (WhirlpoolHasher.field_c[4]) {
            CampaignDataRequest.resendPendingProgressRequests(5, -31890);
          }
          if (WhirlpoolHasher.field_c[5]) {
            NanoFrameTimer.resendPendingCampaignDataRequests(false, 6);
          }
          if (WhirlpoolHasher.field_c[6]) {
            HuffmanDecoder.resendPendingRankingRequests(-336, 7);
          }
          if (WhirlpoolHasher.field_c[8]) {
            BufferedRandomAccessFile.resetReflectionCheckQueue(param0 ^ -105);
          }
        }
        return var2;
    }

    private final int attemptReconnect(byte param0) {
        if (this.field_i) {
          return -1;
        }
        if (!FullscreenNoticeType.canAttemptAutomaticReconnect((byte) 65)) {
          return -1;
        }
        if (ContactListEntry.field_Gb) {
          return -1;
        }
        int var2 = GameLoginFlow.pollGameLogin(true, 29398, AgeValidator.getLoginPasswordText(false), RasterSnapshotPool.getActiveAccountName((byte) -47), this.field_o, this.field_r);
        if (var2 == -1) {
          return -1;
        }
        if (var2 == 0 ||
          1 == var2) {
          if (ContactListEntry.field_Jb == 11 &&
            IntrusiveDeque.field_f == 0) {
            CheckboxHighlightRenderer.handleConnectionResultDialog((byte) 95);
          }
          return var2;
        }
        if (!ArchiveRequest.field_r) {
          this.showErrorPage("reconnect", true);
        }
        UiWidget.advanceToAccountLoginStage((byte) 120);
        if (param0 != 78) {
          this.field_B = -50;
        }
        DequeCursor.showLoginResult(var2, AsyncUrlDownload.field_d, false);
        ContactListEntry.field_Gb = true;
        PasswordFieldStyle.field_z = 15000L + BrowserCookieSupport.correctedCurrentTimeMillis(1000);
        return var2;
    }

    final void initializeFramework(int param0, int param1, int param2, int param3, int param4, boolean param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        PasswordValidator.field_o = this.field_z;
        ClientSharedState.selectStartupLoadingMessages(PasswordValidator.field_o, param1 - 4993);
        ServiceLookupRequest.initializeGameConnectionState(this.field_A, this.field_s, this.field_v, param5, param1 - 4915, this.field_w, this.field_t, DirectByteStorage.field_l, 5000, param1, this.field_x, param6, PasswordValidator.field_o, this.field_B);
        MissionDebriefLabels.initializeArchiveServices(this.field_B, this.field_w, param6, this.field_A, this.field_v, PasswordValidator.field_o, 128, DirectByteStorage.field_l, this.field_x);
        PunctuationKeyMappings.initializePunctuationKeyMappings(false);
        LoginPrefillAndInputSupport.field_d = TutorialController.createMouseWheelInput(-3109);
        NameSuggestionsPanel.attachCanvasInputListeners((byte) 29, DisplayNameSelectionPanel.field_G);
        RadialSelectorRenderer.field_g = param7;
        AccountDetailsValidation.field_b = param4;
        WeightedCacheEntry.field_s = param2;
        TextLayout.field_d = param3;
        StartupLogoResources.field_b = param0;
        this.initializePacketLengths((byte) -95);
        ClientPaneSelection.resetGameFeatureFlags(93);
    }

    private final int processAccountUiActions(boolean param0, boolean param1, int param2) {
        try {
          Throwable decompiledCaughtException = null;
          int var4 = 0;
          int var5 = 0;
          Exception var6 = null;
          PacketBuffer var7 = null;
          String var8 = null;
          int var9 = 0;
          String var10 = null;
          String var11 = null;
          Boolean var12 = null;
          int var5Lifetime1;
          int var5Lifetime2;
          int var5Lifetime3;
          var9 = Terraphoenix.field_V;
          var4 = ClientSharedState.pollClientAccountUi(param0, RichTextWidget.field_P, PasswordValidator.field_o, 81);
          if (0 == var4) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5 = AccountDetailsValidation.pollAccountDetailsValidation(AccountFormAndCountryList.createAccountFormIdentifier(-32218), 41, IncomingPacketState.createActiveAccountIdentifier(true));
            if (var5 != -1) {
              AccountNameResponse.handleAccountNameResponse(AsyncUrlDownload.field_d, false, RasterBuffer.field_a, var5);
              RasterBuffer.field_a = null;
              AsyncUrlDownload.field_d = null;
            }
            var12 = RichTextLayout.takeAccountValidationReply((byte) 92);
            if (var12 != null) {
              DebouncedFieldValidator.applyAccountTextValidationResult(true, var12.booleanValue());
            }
          }
          if (var4 == 2) {
            var5Lifetime1 = BattleProjectile.pollAccountCreation(this.field_o, AgeValidator.getLoginPasswordText(false), LoginMethodCode.isAccountCreationOptionEnabled(-125), 3, GameAssetState.getAccountRequestParameter(-27737), SquadEquipmentScreen.getAccountFormName(3), RasterSnapshotPool.getActiveAccountName((byte) -47));
            if (var5Lifetime1 != -1) {
              AccountEmailAndRegistration.handleAccountCreationResult(var5Lifetime1, AsyncUrlDownload.field_d, RasterBuffer.field_a, -14);
              RasterBuffer.field_a = null;
              AsyncUrlDownload.field_d = null;
            }
          }
          if (3 == var4) {
            if (IntrusiveDeque.field_f != -1 &&
              IntrusiveDeque.field_f != 0) {
              IntrusiveDeque.field_f = -1;
              ArchiveLoadRequirement.resetArchiveConnectionErrors(3287);
            }
            if (param1) {
              ContactListEntry.field_Gb = false;
            } else {
              var5Lifetime2 = GameLoginFlow.pollGameLogin(false, 29398, AgeValidator.getLoginPasswordText(false), RasterSnapshotPool.getActiveAccountName((byte) -47), this.field_o, this.field_r);
              if (var5Lifetime2 != -1) {
                if (0 == var5Lifetime2) {
                  InstructionPanelArtwork.field_c = SpriteState.field_y;
                  CheckboxHighlightRenderer.handleConnectionResultDialog((byte) 95);
                  ResizableModalDialog.field_R = false;
                  ContactListEntry.field_Jb = 10;
                } else {
                  DequeCursor.showLoginResult(var5Lifetime2, AsyncUrlDownload.field_d, false);
                  AsyncUrlDownload.field_d = null;
                }
              }
            }
          }
          if (var4 == 4) {
            if (DelegatingCanvas.field_c) {
              SquadInventory.clearSessionAndReloadPage(AppletAndClientServices.getHostApplet(false), true);
            } else {
              ContactListEntry.field_Jb = 10;
              ResizableModalDialog.field_R = true;
            }
          }
          if (var4 == 5) {
            GrowableIntArray.openQuitPage(AppletAndClientServices.getHostApplet(false), 100);
          }
          var5Lifetime3 = -92 / ((1 - param2) / 40);
          if (var4 == 6 &&
            PunctuationKeyMappings.field_b) {
            ContactListEntry.field_Jb = 10;
          }
          if (7 == var4) {
            StrongCacheEntry.openServerListPage(AppletAndClientServices.getHostApplet(false), -65);
          }
          if (8 == var4) {
            SquadInventory.clearSessionAndReloadPage(AppletAndClientServices.getHostApplet(false), true);
          }
          if (var4 == 9) {
            MapTile.openSupportPage(23943, AppletAndClientServices.getHostApplet(false));
          }
          if (var4 == 10) {
            TextFieldValidator.field_l.writeCipheredByte(-17410, 17);
          }
          if (var4 == 11) {
            MapTile.reloadAppletPage(AppletAndClientServices.getHostApplet(false), -6242);
          }
          if (var4 == 12) {
            ClientOverlayPaneRenderer.openAppletRelativePage((byte) 122, EditableTextField.getRequestedPolicyPage((byte) -30), AppletAndClientServices.getHostApplet(false));
          }
          if (var4 == 13) {
            try {
              if (AccountFormAndCountryList.field_b == null) {
                AccountFormAndCountryList.field_b = new AsyncUrlDownload(DirectByteStorage.field_l, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (AccountFormAndCountryList.field_b.pollDownloadCompletion((byte) 116)) {
                var7 = AccountFormAndCountryList.field_b.getDownloadedResponse(-76);
                if (var7 == null) {
                  var10 = (String) null;
                  ProgressMessageDialog.onCountryListResponse((String) null, 3);
                } else {
                  var8 = SecondaryNodeDeque.decodeCp1252String((byte) -114, var7.payload, var7.position, 0);
                  ProgressMessageDialog.onCountryListResponse(var8, 3);
                }
                AccountFormAndCountryList.field_b = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = (Exception) (Object) decompiledCaughtException;
              WidgetStyleLayer.reportClientError((Throwable) ((Object) var6), "S1", 82);
              var11 = (String) null;
              ProgressMessageDialog.onCountryListResponse((String) null, 3);
              AccountFormAndCountryList.field_b = null;
            }
          }
          if (15 == var4) {
            ContactListEntry.field_Jb = 10;
          }
          if (var4 == 16) {
            return 1;
          }
          if (17 == var4) {
            return 2;
          }
          return 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void serviceFramework(int param0, boolean param1) {
        int stackIn_23_0 = 0;
        boolean stackIn_103_0 = false;
        int stackIn_105_1 = 0;
        boolean stackIn_106_2 = false;
        int stackIn_134_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        var5 = Terraphoenix.field_V;
        if (null != GameAssetState.field_b) {
          if (ClientSharedState.field_b == null) {
            var6 = FullscreenFocusCanvas.getWindowedCanvasContainer(113);
            var4 = var6.getSize();
            GameAssetState.field_b.setRequestedSize((byte) 63, var4.width, var4.height);
          }
          GameAssetState.field_b.updateViewport((byte) 92);
        }
        SecondaryNodeDeque.applyQueuedKeyboardChanges(1);
        GrowableIntArray.snapshotPointerInput(43);
        if (!NodeHashTableIterator.isIntroOrAccountScreenActive(-107) &&
          ContactListEntry.field_Jb != 11) {
          AccountDialogInput.updateAccountDialogInput(-8177);
        }
        if (LoginPrefillAndInputSupport.field_d != null) {
          RichTextWidget.field_P = LoginPrefillAndInputSupport.field_d.consumeWheelDelta(125);
        }
        if (DelayedGamePacket.isGameSessionConnected((byte) 66)) {
          var3 = 1200 * BitPacketBuffer.getTicksPerSecond((byte) -127);
          if (this.field_q ||
            !(var3 >= ResearchScreen.getDialogTop((byte) -5)) &&
            !(var3 >= GameLoginFlow.getDialogBottom(-127))) {
            this.field_q = false;
            WidgetContainer.closeAccountConnection(-17464);
            UiWidget.advanceToAccountLoginStage((byte) 127);
            DequeCursor.showLoginResult(2, DisplayNameSelectionPanel.field_F, false);
            ByteStorage.checkMenuAnimationGuard((byte) -107);
            ContactListEntry.field_Gb = true;
            PasswordFieldStyle.field_z = BrowserCookieSupport.correctedCurrentTimeMillis(1000) + 15000L;
          }
        }
        if (IntrusiveDeque.field_f == -1 ||
          IntrusiveDeque.field_f == 0) {
          stackIn_23_0 = (IntrusiveDeque.field_f != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_23_0;
          IntrusiveDeque.field_f = WeightedCacheEntry.pollArchiveSources(0);
          if (var3Lifetime1 != 0 &&
            IntrusiveDeque.field_f == 0 &&
            ContactListEntry.field_Jb == 11 &&
            !FullscreenNoticeType.canAttemptAutomaticReconnect((byte) 64)) {
            CheckboxHighlightRenderer.handleConnectionResultDialog((byte) 95);
          }
          if (-1 != IntrusiveDeque.field_f &&
            IntrusiveDeque.field_f != 0) {
            PasswordFieldStyle.field_z = 15000L + BrowserCookieSupport.correctedCurrentTimeMillis(1000);
          }
        }
        if (-1 != IntrusiveDeque.field_f &&
          IntrusiveDeque.field_f != 0) {
          if (LoginPanel.field_H >= 10) {
            if (10 <= ContactListEntry.field_Jb) {
              UiWidget.advanceToAccountLoginStage((byte) 118);
              if (IntrusiveDeque.field_f != 3) {
                if (IntrusiveDeque.field_f != 4) {
                  if (IntrusiveDeque.field_f != 2) {
                    if (IntrusiveDeque.field_f == 5) {
                      DequeCursor.showLoginResult(5, MusicPatchNode.field_x, false);
                    } else {
                      DequeCursor.showLoginResult(256, BufferedRandomAccessFile.field_f, false);
                    }
                  } else {
                    DequeCursor.showLoginResult(256, LabeledWidgetContainer.field_P, false);
                  }
                } else {
                  DequeCursor.showLoginResult(256, EquipmentCategoryLabels.field_a, false);
                }
              } else {
                DequeCursor.showLoginResult(256, AccountCreationResultPanel.field_ub, false);
              }
              ContactListEntry.field_Gb = true;
            }
          } else {
            if (IntrusiveDeque.field_f != 3) {
              if (IntrusiveDeque.field_f == 4) {
                this.showErrorPage("js5io", true);
              } else {
                if (IntrusiveDeque.field_f != 2) {
                  if (IntrusiveDeque.field_f == 5) {
                    this.showErrorPage("outofdate", true);
                  } else {
                    this.showErrorPage("js5connect", true);
                  }
                } else {
                  this.showErrorPage("js5connect_full", true);
                }
              }
            } else {
              this.showErrorPage("js5crc", true);
            }
          }
        }
        if ((IntrusiveDeque.field_f != -1 &&
          IntrusiveDeque.field_f != 0 ||
          FullscreenNoticeType.canAttemptAutomaticReconnect((byte) 91)) &&
          PasswordFieldStyle.field_z <= BrowserCookieSupport.correctedCurrentTimeMillis(1000)) {
          ContactListEntry.field_Gb = false;
          if (-1 != IntrusiveDeque.field_f &&
            IntrusiveDeque.field_f != 0) {
            IntrusiveDeque.field_f = -1;
            ArchiveLoadRequirement.resetArchiveConnectionErrors(3287);
          }
        }
        if (0 == IntrusiveDeque.field_f &&
          !FullscreenNoticeType.canAttemptAutomaticReconnect((byte) 106)) {
          SoundCache.field_f = false;
        }
        if (0 == LoginPanel.field_H &&
          SecondaryNodeHashTable.pollMasterArchiveIndex(-353)) {
          LoginPanel.field_H = 1;
        }
        if (LoginPanel.field_H == 1) {
          if (0 != PasswordValidator.field_o) {
            GameTextArchiveLoader.field_a = GameArchiveAndMembershipSupport.openGameAssetArchive(WeightedCacheEntry.field_s, -120);
          }
          AccountEmailAndRegistration.field_d = RichTextWidget.openStartupArchive(false, true, TextLayout.field_d, (byte) 62, 1);
          PasswordValidator.field_q = RichTextWidget.openStartupArchive(false, true, StartupLogoResources.field_b, (byte) 62, 1);
          ResearchScreen.field_g = RichTextWidget.openStartupArchive(false, true, RadialSelectorRenderer.field_g, (byte) 62, 1);
          LoginPanel.field_H = 2;
          TextFieldValidator.field_i = PasswordValidator.field_q;
          ByteStorage.field_d = AccountEmailAndRegistration.field_d;
        }
        if (LoginPanel.field_H == 2) {
          if (null != GameTextArchiveLoader.field_a &&
            GameTextArchiveLoader.field_a.ensureIndexLoaded(0)) {
            if (!GameTextArchiveLoader.field_a.hasGroupName(-1, "")) {
              GameTextArchiveLoader.field_a = null;
            } else {
              if (GameTextArchiveLoader.field_a.tryLoadGroupByName(-3, "")) {
                MessageKeys.loadSharedInterfaceText(3, GameTextArchiveLoader.field_a);
                GameTextArchiveLoader.field_a = null;
                CheckboxWidgetRenderer.resetFrameTimingHistory((byte) 47);
              }
            }
          }
          if (GameTextArchiveLoader.field_a == null) {
            LoginPanel.field_H = 3;
          }
        }
        if (LoginPanel.field_H == 3 &&
          NetworkArchiveRequest.areStartupUiAssetsReady(PasswordValidator.field_q, ResearchScreen.field_g, false, AccountEmailAndRegistration.field_d) &&
          GameShell.tryLoadStartupArchiveGroups((byte) 103, ResearchScreen.field_g)) {
          IntrusiveDeque.releaseStartupImageReferences(-119);
          DropTargetWidgetContainer.clearStaticReferences(-7958);
          TutorialController.field_e = TextHotspotBounds.field_k;
          PunctuationKeyMappings.field_b = false;
          NameSuggestionsPanel.initializeAccountInterface(ResearchScreen.field_g, DelegatingCanvas.field_c, PasswordValidator.field_q, AccountEmailAndRegistration.field_d, (byte) -22);
          if (CheckboxWidgetRenderer.field_j ||
            ClientArchiveResources.field_d != null) {
            stackIn_103_0 = !(CheckboxWidgetRenderer.field_j);
            stackIn_105_1 = 68;
            stackIn_106_2 = !(CheckboxWidgetRenderer.field_j);
            LoginDialogAndParagraphLayout.showLoginDialogWithIntGuard(stackIn_103_0, stackIn_105_1, stackIn_106_2, ClientArchiveResources.field_d);
          }
          if (EquipmentCatalog.field_a) {
            NineSliceFrame.showAccountProgressState(-128);
          }
          if (CheckboxHighlightRenderer.field_b == null) {
            CheckboxHighlightRenderer.field_b = TextFieldValidator.getSharedPcmMixer(-25177);
            HuffmanDecoder.field_d = LogoProjectionScratchState.getStartupLogoTimingParameter((byte) -110);
          }
          ArchiveLoadRequirement.initializeStartupLogo(ResearchScreen.field_g, -94, HuffmanDecoder.field_d, CheckboxHighlightRenderer.field_b);
          ResearchScreen.field_g = null;
          AccountEmailAndRegistration.field_d = null;
          PasswordValidator.field_q = null;
          LoginPanel.checkAppletUsernameParameter(-31312, (java.applet.Applet) (this));
          CheckboxWidgetRenderer.resetFrameTimingHistory((byte) 47);
          LoginPanel.field_H = 10;
        }
        if (10 == LoginPanel.field_H) {
          if (PasswordValidator.field_o != 0) {
            AccountEmailAndRegistration.field_b = GameArchiveAndMembershipSupport.openGameAssetArchive(AccountDetailsValidation.field_b, -117);
          }
          LoginPanel.field_H = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (LoginPanel.field_H == 11) {
          if (AccountEmailAndRegistration.field_b != null && (!AccountEmailAndRegistration.field_b.ensureIndexLoaded(0) ||
            !AccountEmailAndRegistration.field_b.tryLoadAllGroups((byte) -128))) {
            DualLinkNode.setLoadingProgress(ClientStartupAndLoginServices.formatArchiveLoadStatus(CampaignSaveQueue.field_e, AccountEmailAndRegistration.field_b, ProgressMessageDialog.field_hb, (byte) 123), (byte) 66, 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            QuickChatParameterType.field_d = true;
            LoginPanel.field_H = 12;
          }
        }
        if (LoginPanel.field_H == 12 &&
          !QuickChatParameterType.field_d) {
          LoginPanel.field_H = 13;
        }
        if (13 == LoginPanel.field_H) {
          var3Lifetime2 = 1;
          if (null != PasswordValidator.field_v) {
            stackIn_134_0 = (!PasswordValidator.field_v.pollArchiveRequirements(0)) ? 0 : 1;
            var3Lifetime2 = stackIn_134_0;
            DualLinkNode.setLoadingProgress(PasswordValidator.field_v.field_e, (byte) -128, PasswordValidator.field_v.field_c);
          }
          if (var3Lifetime2 != 0) {
            LoginPanel.field_H = 20;
          }
        }
        if (!param1 &&
          ClientNoticeSelectionState.field_h) {
          MissionResult.detachCanvasInputListeners(DisplayNameSelectionPanel.field_G, (byte) 112);
          this.recreateGameCanvas(0);
          NameSuggestionsPanel.attachCanvasInputListeners((byte) -128, DisplayNameSelectionPanel.field_G);
        }
        var3Lifetime3 = -108 / ((-17 - param0) / 32);
        if (WhirlpoolHasher.field_c[8]) {
          AppletAndClientServices.flushReadyReflectionReplies(81);
        }
    }

    private final void enablePacketTwo(int param0) {
        WhirlpoolHasher.field_c[2] = true;
        if (param0 != 8560) {
          field_y = (HighscoreQuery) null;
        }
    }

    final void configureOptionalPacketHandlers(boolean param0, boolean param1, int param2, boolean param3, boolean param4) {
        this.enableDefaultPacketHandlers((byte) -119, false);
        if (param0) {
          this.enablePacketOne(10001);
        }
        if (param3) {
          this.enablePacketTwo(8560);
        }
        if (param1) {
          this.enablePacketFour(1);
        }
        if (param4) {
          this.enablePacketFive((byte) -113);
        }
        if (param2 != 13) {
          this.configureOptionalPacketHandlers(true, true, 1, true, true);
        }
    }

    final int pollAccountUiActions(boolean param0, byte param1) {
        if (param1 != -50) {
          this.enablePacketOne(-92);
        }
        return this.processAccountUiActions(param0, true, 100);
    }

    final void dispatchCommonPacket(int param0) {
        boolean stackIn_32_0 = false;
        int var2;
        int var3;
        ChatMessage var4;
        int var5;
        var5 = Terraphoenix.field_V;
        var2 = WeightedObjectCache.field_b;
        var3 = -35 / ((param0 + 34) / 35);
        if (var2 < 64 &&
          WhirlpoolHasher.field_c[var2]) {
          if (var2 == 0) {
            return;
          }
          if (1 == var2) {
            MouseWheelInput.acknowledgeServiceLookup((byte) -127);
          } else {
            if (2 != var2) {
              if (var2 == 3) {
                RasterBuffer.readAchievementProgressReply((byte) 67);
              } else {
                if (4 != var2) {
                  if (var2 != 5) {
                    if (var2 != 6) {
                      if (var2 == 7) {
                        this.readSessionCookieUpdate((byte) -109);
                      } else {
                        if (var2 != 8) {
                          if (16 != var2) {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                StartupMesh.handleContactListPacket((byte) 127);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenBrowserPagePacket((byte) -118);
                                return;
                              }
                              if (18 == var2) {
                                AsyncUrlDownload.handleClientModeResetPacket(-80);
                                return;
                              }
                              WidgetStyleLayer.reportClientError((Throwable) null, "MGS1: " + BattleUnit.formatInboundPacketDiagnostic(-15465), -87);
                              WidgetContainer.closeAccountConnection(-17464);
                              return;
                            }
                            stackIn_32_0 = (12 == var2);
                            var4 = NineSliceFrame.decodeChatMessagePacket(stackIn_32_0, 0);
                            EquipmentCatalog.appendUniqueChatMessage(var4, (byte) -97);
                          } else {
                            Terraphoenix.readLocalDisplayNamePacket(320);
                          }
                        } else {
                          QuickChatMenu.readAndQueueReflectionCheckRequest((byte) 43, DirectByteStorage.field_l, LevelEditor.field_j, IncomingPacketState.field_d);
                        }
                      }
                    } else {
                      CampaignSaveQueue.handleRankingResponsePacket(0);
                    }
                  } else {
                    CampaignSaveResponseAndMusic.handleCampaignSaveResponse(true);
                  }
                } else {
                  DialogFadePhase.readIntegerRecordResponse(127);
                }
              }
            } else {
              BattleProjectile.handleHighscoreResponsePacket(127);
            }
          }
          return;
        }
        WidgetStyleLayer.reportClientError((Throwable) null, "MGS2: " + BattleUnit.formatInboundPacketDiagnostic(-15465), -109);
        WidgetContainer.closeAccountConnection(-17464);
    }

    private final void enableDefaultPacketHandlers(byte param0, boolean param1) {
        if (param0 != -119) {
          this.field_x = -3;
        }
        WhirlpoolHasher.field_c[7] = true;
        WhirlpoolHasher.field_c[18] = true;
        WhirlpoolHasher.field_c[0] = true;
        WhirlpoolHasher.field_c[3] = true;
        WhirlpoolHasher.field_c[16] = true;
        WhirlpoolHasher.field_c[8] = param1;
        WhirlpoolHasher.field_c[17] = true;
    }

    private final void readAppletParameters(int param0, int param1, int param2, String param3, int param4) {
        boolean stackIn_7_1 = false;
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
            if (!this.allowAppletStartup(true)) {
              return;
            }
            this.field_w = this.getCodeBase().getHost();
            var6 = this.field_w.toLowerCase();
            stackIn_7_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_r = stackIn_7_1;
            this.field_v = Integer.parseInt(this.getParameter("gameport1"));
            this.field_A = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_x = Integer.parseInt(var7);
            }
            this.field_B = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_t = Long.parseLong(this.getParameter("instanceid"));
            this.field_s = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_z = Integer.parseInt(var8);
            }
            if (this.field_z >= 5) {
              this.field_z = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_o = Integer.parseInt(var9);
            }
            if (param0 >= -39) {
              return;
            }
            EquipmentCatalog.field_a = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(param2, 50, 32, this.field_B, param4, param3, param1);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            WidgetStyleLayer.reportClientError((Throwable) ((Object) var6_ref), (String) null, 99);
            this.showErrorPage("crash", true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var6_ref2;
          stackIn_27_1 = new StringBuilder().append("gf.QC(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param4).append(')').toString());
        }
    }

    final void startWithDefaultSize(int param0, String param1, int param2) {
        try {
          this.readAppletParameters(-45, 480, param2, param1, 640);
          if (param0 > -61) {
            this.field_w = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "gf.WC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private final void initializePacketLengths(byte param0) {
        LevelMap.field_j[9] = -1;
        LevelMap.field_j[2] = -2;
        LevelMap.field_j[6] = -2;
        LevelMap.field_j[11] = -1;
        LevelMap.field_j[10] = -1;
        LevelMap.field_j[7] = -1;
        LevelMap.field_j[1] = 16;
        LevelMap.field_j[3] = -1;
        LevelMap.field_j[4] = -1;
        LevelMap.field_j[5] = -1;
        LevelMap.field_j[17] = -1;
        LevelMap.field_j[16] = -1;
        LevelMap.field_j[13] = -1;
        LevelMap.field_j[8] = -2;
        if (param0 >= -78) {
          field_y = (HighscoreQuery) null;
        }
        LevelMap.field_j[18] = 1;
        LevelMap.field_j[12] = -1;
    }

    private final void enablePacketFour(int param0) {
        WhirlpoolHasher.field_c[4] = true;
        if (param0 != 1) {
          this.field_o = -73;
        }
    }

    private final void readSessionCookieUpdate(byte param0) {
        if (param0 != -109) {
          return;
        }
        String var2 = GameAssetState.readGamePacketString(param0 ^ 14599);
        EquipmentCategoryLabels.writeAppletSessionCookie(var2, AppletAndClientServices.getHostApplet(false), param0 ^ 108);
    }

    final void updateLoginFlow(int param0) {
        int discarded$1 = 0;
        int discarded$3 = 0;
        int var3 = Terraphoenix.field_V;
        if (param0 != -20858) {
          return;
        }
        if (ReflectionCheckRequest.isMainUiReady(31996)) {
          discarded$1 = this.processAccountUiActions(null != ClientSharedState.field_b ? true : false, false, -65);
        } else {
          if (10 <= LoginPanel.field_H) {
            if (!StartupFrameRenderer.isStartupLogoAnimationFinished((byte) -126)) {
              PacketBuffer.advanceFinalStartupFrame(97);
            } else {
              if (ContactListEntry.field_Jb == 0) {
                discarded$3 = this.processAccountUiActions(false, false, -91);
              } else {
                BitPacketBuffer.pumpClientUi(3795, RichTextWidget.field_P);
              }
            }
          }
        }
    }

    protected GameShell() {
    }

    static {
        field_u = new LoginMethodPreference("usename");
    }
}
