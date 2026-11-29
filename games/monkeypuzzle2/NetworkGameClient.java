/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameApplet {
    String field_u;
    private boolean field_t;
    static char[] field_s;
    private int field_r;
    private int field_o;
    private boolean field_q;
    private int field_v;
    private long field_w;
    private boolean field_y;
    static int[] field_B;
    static long field_z;
    private int field_x;
    private int field_p;
    private int field_n;

    private final void initializePacketLengths(int param0) {
        GameMenuAndGuestPlaySupport.field_c[8] = -2;
        GameMenuAndGuestPlaySupport.field_c[5] = -1;
        GameMenuAndGuestPlaySupport.field_c[2] = -2;
        GameMenuAndGuestPlaySupport.field_c[4] = -1;
        if (param0 >= -48) {
          this.pollAccountUiActions(true, 104);
        }
        GameMenuAndGuestPlaySupport.field_c[12] = -1;
        GameMenuAndGuestPlaySupport.field_c[7] = -1;
        GameMenuAndGuestPlaySupport.field_c[13] = -1;
        GameMenuAndGuestPlaySupport.field_c[1] = 16;
        GameMenuAndGuestPlaySupport.field_c[11] = -1;
        GameMenuAndGuestPlaySupport.field_c[10] = -1;
        GameMenuAndGuestPlaySupport.field_c[9] = -1;
        GameMenuAndGuestPlaySupport.field_c[16] = -1;
        GameMenuAndGuestPlaySupport.field_c[6] = -2;
        GameMenuAndGuestPlaySupport.field_c[17] = -1;
        GameMenuAndGuestPlaySupport.field_c[3] = -1;
        GameMenuAndGuestPlaySupport.field_c[18] = 1;
    }

    public static void clearStaticReferences(byte param0) {
        field_B = null;
        int var1 = 73 / ((param0 - 41) / 55);
        field_s = null;
    }

    final static EmailValidationError rejectNumericEmailDomainSuffix(String param0, int param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        EmailValidationError stackIn_3_0 = null;
        EmailValidationError stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param1 != 5000) {
            stackIn_3_0 = (EmailValidationError) null;
            return stackIn_3_0;
          }
          var2_int = param0.length();
          for (var3 = 0; var2_int > var3; var3++) {
            var4 = param0.charAt(var3);
            if (var4 < 48) {
              return null;
            }
            if (57 < var4) {
              return null;
            }
          }
          stackIn_13_0 = SharedInterfaceAssets.field_c;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("bi.R(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    final int reconnectAndResendRequests(int param0) {
        int var2;
        var2 = this.attemptReconnect(param0 ^ 8214);
        if (var2 == 0 ||
          1 == var2) {
          if (DisplayMode.field_k[1]) {
            CheckboxPainter.resendPendingShortValueWrites(2, param0 ^ 1198);
          }
          if (DisplayMode.field_k[2]) {
            CircularSelectorPainter.resendPendingHighscoreRequests(3, 126);
          }
          if (DisplayMode.field_k[3]) {
            HighscoreSubmission.resendPendingProgressWrites(4, param0 + 2);
          }
          if (DisplayMode.field_k[4]) {
            LoginPanel.resendPendingIntegerRecordOperations(false, 5);
          }
          if (DisplayMode.field_k[5]) {
            ArchiveIndex.resendPendingBytePayloadRequests(6, true);
          }
          if (DisplayMode.field_k[6]) {
            ImageProducerRasterBuffer.resendPendingPlayerStatsRequests(7, (byte) 63);
          }
          if (DisplayMode.field_k[8]) {
            PasswordValidator.resetReflectionCheckQueue((byte) -98);
          }
        }
        if (param0 != 3) {
          this.field_w = -33L;
        }
        return var2;
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 != 4) {
          this.enableDefaultPacketHandlers(34, true);
        }
        return this.processAccountUiActions(true, true, param0);
    }

    private final void enablePacketFour(boolean param0) {
        DisplayMode.field_k[4] = true;
        if (param0) {
          field_s = (char[]) null;
        }
    }

    private final void enablePacketTwo(byte param0) {
        DisplayMode.field_k[2] = true;
        if (param0 > -79) {
          this.field_u = (String) null;
        }
    }

    final static boolean hasValidAccountNameStructure(CharSequence param0, int param1, boolean param2) {
        int var6 = 0;
        RuntimeException stackIn_38_0 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param0 == null) {
            return false;
          }
          var3_int = param0.length();
          if (var3_int >= 1 &&
            var3_int <= 12) {
            var4 = BoundedRandomAccessFile.normalizeAccountName((byte) 100, param0);
            if (param1 != 20558) {
              field_B = (int[]) null;
            }
            if (var4 == null) {
              return false;
            }
            if (var4.length() < 1) {
              return false;
            }
            if (!GameMenuAndGuestPlaySupport.isAccountNameSeparator(-121, var4.charAt(0)) &&
              !GameMenuAndGuestPlaySupport.isAccountNameSeparator(-77, var4.charAt(var4.length() - 1))) {
              var5 = 0;
              for (var6 = 0; var6 < param0.length(); var6++) {
                var7 = param0.charAt(var6);
                if (GameMenuAndGuestPlaySupport.isAccountNameSeparator(-113, (char) var7)) {
                  var5++;
                } else {
                  var5 = 0;
                }
                if (var5 >= 2 &&
                  !param2) {
                  return false;
                }
              }
              if (var5 <= 0) {
                return true;
              }
              return false;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_38_0 = var3;
          stackIn_38_1 = new StringBuilder().append("bi.P(");
          if (param0 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void enableDefaultPacketHandlers(int param0, boolean param1) {
        DisplayMode.field_k[18] = true;
        DisplayMode.field_k[7] = true;
        DisplayMode.field_k[8] = param1;
        DisplayMode.field_k[16] = true;
        if (param0 != -2) {
          return;
        }
        DisplayMode.field_k[3] = true;
        DisplayMode.field_k[17] = true;
        DisplayMode.field_k[0] = true;
    }

    final void configureOptionalPacketHandlers(boolean param0, int param1, boolean param2, boolean param3, boolean param4) {
        if (param1 != 4472) {
          return;
        }
        this.enableDefaultPacketHandlers(-2, false);
        if (param0) {
          this.enablePacketOne(19887);
        }
        if (param2) {
          this.enablePacketTwo((byte) -121);
        }
        if (param3) {
          this.enablePacketFour(false);
        }
        if (param4) {
          this.enablePacketFive(9);
        }
    }

    private final void readSessionCookieUpdate(byte param0) {
        int var3 = 83 / ((param0 - 76) / 33);
        String var2 = SharedInterfaceAssets.readIncomingSessionCookie((byte) -110);
        BytePayloadRequest.writeAppletSessionCookie(var2, (byte) -5, WidgetStyleProperties.getActiveApplet(false));
    }

    final void updateLoginFlow(int param0) {
        int discarded$1 = 0;
        int discarded$3 = 0;
        int var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (param0 != 250) {
          return;
        }
        if (ValidationStatusWidget.isGameViewReady(false)) {
          discarded$1 = this.processAccountUiActions(false, true, null != AwtRasterBuffer.field_f ? true : false);
        } else {
          if (SliderPainter.field_a < 10) {
          } else {
            if (!RasterBufferAndIntroSupport.hasStartupIntroFinished(true)) {
              StatefulStyledWidget.advanceStartupLogoTickIfGuarded((byte) 99);
            } else {
              if (ProgressMarkerRequest.field_g == 0) {
                discarded$3 = this.processAccountUiActions(false, true, false);
              } else {
                CacheValueEntry.pollAccountDialogInput(-21342, DirectByteStorage.field_d);
              }
            }
          }
        }
    }

    private final void readAppletParameters(int param0, int param1, String param2, boolean param3, int param4) {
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
        String var10 = null;
        try {
          try {
            if (!this.allowAppletStartup((byte) -66)) {
              return;
            }
            this.field_u = this.getCodeBase().getHost();
            var6 = this.field_u.toLowerCase();
            stackIn_7_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_y = stackIn_7_1;
            if (!param3) {
              this.updateLoginFlow(-89);
            }
            this.field_r = Integer.parseInt(this.getParameter("gameport1"));
            this.field_x = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_v = Integer.parseInt(var7);
            }
            this.field_p = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_w = Long.parseLong(this.getParameter("instanceid"));
            this.field_t = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_o = Integer.parseInt(var8);
            }
            if (this.field_o >= 5) {
              this.field_o = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_n = Integer.parseInt(var9);
            }
            StrongCacheValueEntry.field_o = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(param0, param4, this.field_p, param1, 32, param2, (byte) -48);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            GameMenuPage.reportClientError((String) null, (byte) 110, (Throwable) ((Object) var6_ref));
            this.showErrorPage((byte) 87, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_24_0 = var6_ref2;
          stackIn_24_1 = new StringBuilder().append("bi.V(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void serviceFramework(byte param0, boolean param1) {
        int stackIn_27_0 = 0;
        boolean stackIn_110_0 = false;
        int stackIn_112_1 = 0;
        boolean stackIn_113_2 = false;
        int stackIn_143_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (VineAndMenuLayoutSupport.field_a != null) {
          if (AwtRasterBuffer.field_f == null) {
            var6 = MenuButtonPainter.getActiveHostContainer(true);
            var4 = var6.getSize();
            VineAndMenuLayoutSupport.field_a.setRequestedSize(-124, var4.width, var4.height);
          }
          VineAndMenuLayoutSupport.field_a.updateViewport(param0 ^ -73);
        }
        LoginCredentials.applyQueuedKeyboardChanges((byte) 93);
        CircularSelectorPainter.snapshotPointerInput(param0 - 99);
        if (!TextFieldValidator.shouldDrawStartupFrame(-106) &&
          ProgressMarkerRequest.field_g != 11) {
          RememberedLoginMethod.pollClientDialogInput(110);
        }
        if (DisplayNameSelectionPanel.field_A != null) {
          DirectByteStorage.field_d = DisplayNameSelectionPanel.field_A.pollRotation(true);
        }
        if (param0 != 99) {
          this.field_v = -121;
        }
        if (GameSocketAndFontSupport.isGameSessionConnected(false)) {
          var3 = 1200 * NineSliceFrame.getClientTickRate(0);
          if (this.field_q ||
            !(var3 >= AsyncUrlDownload.getKeyboardIdleTicks(125)) &&
            !(var3 >= ModalDialog.getMouseIdleTicks(1))) {
            this.field_q = false;
            PacketBuffer.closeGameSocket(-1);
            ConnectionAndSpriteSupport.enterConnectionLostState((byte) 108);
            ContentTransitionDialog.handleGameLoginResult((byte) -46, 2, IterableNodeHashTable.field_b);
            ClientException.setFallbackRegistrationAgeOnGuardMismatch(0);
            DiscreteSliderWidget.field_J = true;
            ProgressMessageDialog.field_ab = 15000L + ClientClockAndRandomSupport.correctedCurrentTimeMillis(0);
          }
        }
        if (TextHotspotBounds.field_m == -1 ||
          TextHotspotBounds.field_m == 0) {
          stackIn_27_0 = (TextHotspotBounds.field_m != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_27_0;
          TextHotspotBounds.field_m = ArchivePollingAndRegistrationSupport.pollArchiveNetwork((byte) -93);
          if (var3Lifetime1 != 0 &&
            TextHotspotBounds.field_m == 0 &&
            11 == ProgressMarkerRequest.field_g &&
            !SessionAndAudioSupport.isOnlineGameSessionActive(true)) {
            CircularSelectorPainter.handleConnectionResultDialog(false);
          }
          if (TextHotspotBounds.field_m != -1 &&
            TextHotspotBounds.field_m != 0) {
            ProgressMessageDialog.field_ab = ClientClockAndRandomSupport.correctedCurrentTimeMillis(param0 - 99) + 15000L;
          }
        }
        if (TextHotspotBounds.field_m != -1 &&
          0 != TextHotspotBounds.field_m) {
          if (SliderPainter.field_a < 10) {
            if (TextHotspotBounds.field_m != 3) {
              if (TextHotspotBounds.field_m != 4) {
                if (TextHotspotBounds.field_m != 2) {
                  if (TextHotspotBounds.field_m != 5) {
                    this.showErrorPage((byte) 105, "js5connect");
                  } else {
                    this.showErrorPage((byte) 58, "outofdate");
                  }
                } else {
                  this.showErrorPage((byte) 82, "js5connect_full");
                }
              } else {
                this.showErrorPage((byte) 123, "js5io");
              }
            } else {
              this.showErrorPage((byte) 62, "js5crc");
            }
          } else {
            if (10 <= ProgressMarkerRequest.field_g) {
              ConnectionAndSpriteSupport.enterConnectionLostState((byte) 92);
              if (TextHotspotBounds.field_m == 3) {
                ContentTransitionDialog.handleGameLoginResult((byte) -46, 256, LoginPanel.field_A);
              } else {
                if (TextHotspotBounds.field_m != 4) {
                  if (TextHotspotBounds.field_m != 2) {
                    if (5 != TextHotspotBounds.field_m) {
                      ContentTransitionDialog.handleGameLoginResult((byte) -46, 256, ShortValueWriteRequest.field_h);
                    } else {
                      ContentTransitionDialog.handleGameLoginResult((byte) -46, 5, ArchiveShutdownAndResponseSupport.field_b);
                    }
                  } else {
                    ContentTransitionDialog.handleGameLoginResult((byte) -46, 256, AccountDialogAndFishSupport.field_a);
                  }
                } else {
                  ContentTransitionDialog.handleGameLoginResult((byte) -46, 256, ProxySocketConnector.field_c);
                }
              }
              DiscreteSliderWidget.field_J = true;
            }
          }
        }
        if ((TextHotspotBounds.field_m != -1 &&
          0 != TextHotspotBounds.field_m ||
          SessionAndAudioSupport.isOnlineGameSessionActive(true)) &&
          ClientClockAndRandomSupport.correctedCurrentTimeMillis(param0 - 99) >= ProgressMessageDialog.field_ab) {
          DiscreteSliderWidget.field_J = false;
          if (-1 != TextHotspotBounds.field_m &&
            TextHotspotBounds.field_m != 0) {
            TextHotspotBounds.field_m = -1;
            PcmOutputWorker.resetArchiveFailureState(64);
          }
        }
        if (TextHotspotBounds.field_m == 0 &&
          !SessionAndAudioSupport.isOnlineGameSessionActive(true)) {
          SharedInterfaceAssets.field_e = false;
        }
        if (SliderPainter.field_a == 0 &&
          ArchiveIndexAndRegistrationSupport.loadArchiveMasterIndex(false)) {
          SliderPainter.field_a = 1;
        }
        if (SliderPainter.field_a == 1) {
          if (ClientNoticeTextResources.field_h != 0) {
            ClientStartupAndDialogSupport.field_a = IsaacRandom.openCachedArchiveById(-107, BoundedRandomAccessFile.field_g);
          }
          RadialSelectorWidget.field_B = CacheValueEntry.openStartupResourceArchive(false, 1, true, PasswordPolicySupport.field_c, (byte) 125);
          DebouncedFieldValidator.field_a = CacheValueEntry.openStartupResourceArchive(false, 1, true, SecondaryNodeDequeIterator.field_e, (byte) -118);
          WidgetStyleProperties.field_m = CacheValueEntry.openStartupResourceArchive(false, 1, true, EmailFormatValidator.field_q, (byte) -51);
          SliderPainter.field_a = 2;
          TextFieldValidator.field_j = RadialSelectorWidget.field_B;
          GameAssetsAndSpriteSupport.field_a = DebouncedFieldValidator.field_a;
        }
        if (SliderPainter.field_a == 2) {
          if (ClientStartupAndDialogSupport.field_a != null &&
            ClientStartupAndDialogSupport.field_a.ensureIndexLoaded(73)) {
            if (!ClientStartupAndDialogSupport.field_a.hasGroupName("", (byte) -111)) {
              ClientStartupAndDialogSupport.field_a = null;
            } else {
              if (ClientStartupAndDialogSupport.field_a.tryLoadGroupByName(0, "")) {
                AppletAndLocalizedTextSupport.loadSharedInterfaceText(2, ClientStartupAndDialogSupport.field_a);
                ClientStartupAndDialogSupport.field_a = null;
                ViewportSizingController.resetFrameTiming((byte) 119);
              }
            }
          }
          if (ClientStartupAndDialogSupport.field_a == null) {
            SliderPainter.field_a = 3;
          }
        }
        if (SliderPainter.field_a == 3 &&
          HighscoreSubmissionAndStartupSupport.areStartupUiAssetsReady(RadialSelectorWidget.field_B, DebouncedFieldValidator.field_a, WidgetStyleProperties.field_m, (byte) 104) &&
          SocketConnector.tryLoadAllArchiveGroups(WidgetStyleProperties.field_m, (byte) 39)) {
          LabeledCheckboxPainter.releaseStartupProgressGraphics(false);
          StartupStatusAndSpriteResources.checkStartupResourceGuard(param0 ^ -25469);
          ConnectionAndSpriteSupport.field_c = false;
          TextLineMetrics.field_d = NoticeAndStartupArtwork.field_h;
          UnderlinedLinkPainter.initializeAccountInterface(RadialSelectorWidget.field_B, AchievementQueueAndSpriteState.field_c, DebouncedFieldValidator.field_a, param0 + 3249773, WidgetStyleProperties.field_m);
          if (AccountNameEncodingAndStartupState.field_d ||
            FullscreenNoticeType.field_d != null) {
            stackIn_110_0 = !(AccountNameEncodingAndStartupState.field_d);
            stackIn_112_1 = 98;
            stackIn_113_2 = !(AccountNameEncodingAndStartupState.field_d);
            LoginDialogAndPreviewState.showLoginDialogWithIntGuard(stackIn_110_0, stackIn_112_1, stackIn_113_2, FullscreenNoticeType.field_d);
          }
          if (StrongCacheValueEntry.field_o) {
            PuzzlePieceConnection.showProgressAndEnterGuestPlay(true);
          }
          if (null == TooltipAndWidgetTheme.field_e) {
            TooltipAndWidgetTheme.field_e = SecondaryNodeHashTable.getSharedPcmMixer(false);
            SocketArchiveNetworkClient.field_p = DomainValidationAndNoticeSupport.getStartupLogoDelayMillis(param0 ^ -100);
          }
          GameApplet.loadStartupLogoResources(TooltipAndWidgetTheme.field_e, (byte) 111, WidgetStyleProperties.field_m, SocketArchiveNetworkClient.field_p);
          WidgetStyleProperties.field_m = null;
          RadialSelectorWidget.field_B = null;
          DebouncedFieldValidator.field_a = null;
          RasterAndAppletSupport.checkAppletUsernameParameter((java.applet.Applet) (this), 0);
          ViewportSizingController.resetFrameTiming((byte) 112);
          SliderPainter.field_a = 10;
        }
        if (SliderPainter.field_a == 10) {
          if (ClientNoticeTextResources.field_h != 0) {
            BufferedRandomAccessFile.field_j = IsaacRandom.openCachedArchiveById(-102, FullscreenFocusCanvas.field_e);
          }
          SliderPainter.field_a = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (SliderPainter.field_a == 11) {
          if (BufferedRandomAccessFile.field_j != null && (!BufferedRandomAccessFile.field_j.ensureIndexLoaded(-124) ||
            !BufferedRandomAccessFile.field_j.tryLoadAllGroups(0))) {
            ResourceArchive.setLoadingStatus(ClientStartupAndDialogSupport.formatArchiveLoadingStatus(BufferedRandomAccessFile.field_j, IntrusiveNode.field_b, KeyboardInputHandler.field_a, 0), param0 ^ -24150, 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            SliderPainter.field_a = 12;
            BoundedRandomAccessFile.field_d = true;
          }
        }
        if (SliderPainter.field_a == 12 &&
          !BoundedRandomAccessFile.field_d) {
          SliderPainter.field_a = 13;
        }
        if (13 == SliderPainter.field_a) {
          var3Lifetime2 = 1;
          if (GuestPlayConfirmationForm.field_C != null) {
            stackIn_143_0 = (!GuestPlayConfirmationForm.field_C.pollRequiredArchives(28296)) ? 0 : 1;
            var3Lifetime2 = stackIn_143_0;
            ResourceArchive.setLoadingStatus(GuestPlayConfirmationForm.field_C.field_g, -24119, GuestPlayConfirmationForm.field_C.field_b);
          }
          if (var3Lifetime2 != 0) {
            SliderPainter.field_a = 20;
          }
        }
        if (!param1 &&
          AccountFormTextValue.field_c) {
          ValidationStatusIcon.detachCanvasInputListeners(IntHashTable.field_e, (byte) -115);
          this.recreateGameCanvas(false);
          CanvasInputAndNoticeSupport.attachCanvasInputListeners(20, IntHashTable.field_e);
        }
        if (DisplayMode.field_k[8]) {
          PointerAndAppletSupport.flushReflectionCheckReplies(param0 - 91);
        }
    }

    final void startWithDefaultSize(int param0, int param1, String param2) {
        try {
          this.readAppletParameters(param0, 480, param2, true, 640);
          if (param1 < 124) {
            this.field_o = 99;
          }
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "bi.O(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final void enablePacketFive(int param0) {
        if (param0 != 9) {
          return;
        }
        DisplayMode.field_k[5] = true;
    }

    final static boolean readBooleanByte(byte param0, PacketBuffer param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 18 / ((46 - param0) / 57);
          var3 = param1.readUnsignedByte((byte) 114);
          stackIn_3_0 = (var3 == 1) ? 1 : 0;
          var4 = stackIn_3_0;
          stackIn_4_0 = var4;
          return stackIn_4_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("bi.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final void initializeFramework(int param0, int param1, int param2, int param3, int param4, boolean param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        if (param4 != -25172) {
          this.field_x = -97;
        }
        ClientNoticeTextResources.field_h = this.field_o;
        AccountCreationResultPanel.initializeLocalizedStartupLabels(3860, ClientNoticeTextResources.field_h);
        ModalDialogHost.configureClientNetwork(ClientNoticeTextResources.field_h, this.field_x, this.field_t, 5000, param0, this.field_p, this.field_u, this.field_w, param5, 5000, this.field_v, (byte) -111, this.field_r, TextAccountCredentials.field_k);
        WidgetStyleProperties.initializeArchiveServices(TextAccountCredentials.field_k, this.field_u, this.field_x, ClientNoticeTextResources.field_h, this.field_r, param0, this.field_p, this.field_v, -2045);
        ModelMesh.initializePunctuationKeyMappings(92);
        DisplayNameSelectionPanel.field_A = ConnectionAndSpriteSupport.createMouseWheelInput(param4 + 25427);
        CanvasInputAndNoticeSupport.attachCanvasInputListeners(20, IntHashTable.field_e);
        BoundedRandomAccessFile.field_g = param3;
        FullscreenFocusCanvas.field_e = param1;
        SecondaryNodeDequeIterator.field_e = param7;
        EmailFormatValidator.field_q = param6;
        PasswordPolicySupport.field_c = param2;
        this.initializePacketLengths(param4 ^ 25184);
        DistortionFalloffTables.checkClientStartupGuard(75);
    }

    final void dispatchCommonPacket(int param0) {
        boolean stackIn_32_0 = false;
        int var2;
        ChatMessage var3;
        int var4;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        var2 = RadixParsingAndLoginState.field_a;
        if (var2 < 64 &&
          DisplayMode.field_k[var2]) {
          if (param0 != -28710) {
            this.initializePacketLengths(-13);
          }
          if (0 == var2) {
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              HighscoreAndAccountResponseSupport.handleHighscoreResponsePacket(-79);
            } else {
              if (var2 == 3) {
                AccountNameAvailabilityValidator.handleIntegerRecordResponse(true);
              } else {
                if (4 == var2) {
                  IntegerRecordResponseSupport.handleIntegerRecordResponse((byte) 8);
                } else {
                  if (var2 == 5) {
                    ArchiveShutdownAndResponseSupport.handleBytePayloadResponse(false);
                  } else {
                    if (var2 != 6) {
                      if (var2 == 7) {
                        this.readSessionCookieUpdate((byte) 115);
                      } else {
                        if (8 != var2) {
                          if (var2 != 16) {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                ModalDialog.handleContactListUpdate(78);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenBrowserPagePacket(15);
                                return;
                              }
                              if (var2 == 18) {
                                RasterAndAppletSupport.handleSessionFlagClearPacket(62);
                                return;
                              }
                              GameMenuPage.reportClientError("MGS1: " + IndexedSpriteState.formatIncomingPacketDiagnostic((byte) -49), (byte) 120, (Throwable) null);
                              PacketBuffer.closeGameSocket(-1);
                              return;
                            }
                            stackIn_32_0 = (var2 == 12);
                            var3 = DiskArchiveRequest.readChatMessage(stackIn_32_0, 0);
                            RememberedLoginMethod.appendUniqueChatMessage(var3, (byte) 20);
                          } else {
                            TrackerMusicModule.readLocalDisplayName((byte) 122);
                          }
                        } else {
                          ActiveSoundEffect.decodeAndQueueReflectionCheck(MonkeyPuzzle2.field_D, TextAccountCredentials.field_k, -1, TextAccountCredentials.field_f);
                        }
                      }
                    } else {
                      PlayerStatsRequest.handlePlayerStatsResponse((byte) -106);
                    }
                  }
                }
              }
            }
          } else {
            ButtonWidget.acknowledgeShortValueWrite(-118);
          }
          return;
        }
        GameMenuPage.reportClientError("MGS2: " + IndexedSpriteState.formatIncomingPacketDiagnostic((byte) -38), (byte) 66, (Throwable) null);
        PacketBuffer.closeGameSocket(param0 + 28709);
    }

    private final int attemptReconnect(int param0) {
        if (this.field_l) {
          return -1;
        }
        if (!SessionAndAudioSupport.isOnlineGameSessionActive(true)) {
          return -1;
        }
        if (DiscreteSliderWidget.field_J) {
          return -1;
        }
        if (param0 != 8213) {
          this.field_p = -31;
        }
        int var2 = ResourceArchive.pollLoginHandshake(this.field_n, 650, this.field_y, true, BytePayloadRequest.getActiveAccountPassword(0), GuestPlayConfirmationForm.getActiveAccountName((byte) -56));
        if (var2 == -1) {
          return -1;
        }
        if (0 == var2 ||
          var2 == 1) {
          if (ProgressMarkerRequest.field_g == 11 &&
            TextHotspotBounds.field_m == 0) {
            CircularSelectorPainter.handleConnectionResultDialog(false);
          }
          return var2;
        }
        if (!SecondaryNodeDequeIterator.field_a) {
          this.showErrorPage((byte) 77, "reconnect");
        }
        ConnectionAndSpriteSupport.enterConnectionLostState((byte) 3);
        ContentTransitionDialog.handleGameLoginResult((byte) -46, var2, ImageProducerRasterBuffer.field_n);
        DiscreteSliderWidget.field_J = true;
        ProgressMessageDialog.field_ab = ClientClockAndRandomSupport.correctedCurrentTimeMillis(0) + 15000L;
        return var2;
    }

    private final void handleOpenBrowserPagePacket(int param0) {
        if (param0 <= 10) {
          return;
        }
        int var2 = MonkeyPuzzle2.field_D.readUnsignedByte((byte) 114);
        int var3 = 0 != (1 & var2) ? 1 : 0;
        int var4 = TextAccountCredentials.field_f - 1;
        byte[] var5 = new byte[var4];
        MonkeyPuzzle2.field_D.readCipheredBytes((byte) 118, 0, var4, var5);
        BoundedRandomAccessFile.openExternalUrl(var3 != 0, 12430, WidgetStyleProperties.getActiveApplet(false), TextLineMetrics.decodeCp1252Bytes(var5, (byte) -49));
    }

    private final int processAccountUiActions(boolean param0, boolean param1, boolean param2) {
        try {
          boolean stackIn_38_0 = false;
          boolean stackIn_39_1 = false;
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
          var8 = MonkeyPuzzle2.field_F ? 1 : 0;
          var4 = MenuSelectionController.pollAccountDialogInput(ClientNoticeTextResources.field_h, param2, -128, DirectByteStorage.field_d);
          if (!param1) {
            NetworkGameClient.clearStaticReferences((byte) -64);
          }
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = GamePacketBuffer.pollAccountDetailsValidation(-7468, DiscreteSliderWidget.getEmailQueryState(111), NodeHashTableIterator.getDisplayNameLookupState((byte) 112));
            if (var5_int != -1) {
              HighscoreAndAccountResponseSupport.applyAccountNameLookupResult(ImageProducerRasterBuffer.field_n, (byte) 121, var5_int, NameSuggestionsPanel.field_E);
              ImageProducerRasterBuffer.field_n = null;
              NameSuggestionsPanel.field_E = null;
            }
            var11 = FieldValidationState.takeEmailAvailabilityResponse(55);
            if (var11 != null) {
              HighscoreRowAndEmailSupport.completeEmailQuery(0, var11.booleanValue());
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = ByteArrayPoolSupport.pollAccountCreation(VineAndMenuLayoutSupport.getAccountRegistrationOption((byte) 78), ArchiveIndexAndRegistrationSupport.getRegistrationAge(12035), BytePayloadRequest.getActiveAccountPassword(0), GuestPlayConfirmationForm.getActiveAccountName((byte) -56), true, this.field_n, BoundedRandomAccessFile.getActiveAccountEmail((byte) -69));
            if (var5_intLifetime1 != -1) {
              RadialSelectorWidget.handleAccountCreationResponse(NameSuggestionsPanel.field_E, ImageProducerRasterBuffer.field_n, -27967, var5_intLifetime1);
              NameSuggestionsPanel.field_E = null;
              ImageProducerRasterBuffer.field_n = null;
            }
          }
          if (var4 == 3) {
            if (TextHotspotBounds.field_m != -1 &&
              TextHotspotBounds.field_m != 0) {
              TextHotspotBounds.field_m = -1;
              PcmOutputWorker.resetArchiveFailureState(95);
            }
            if (!param0) {
              var5_intLifetime2 = ResourceArchive.pollLoginHandshake(this.field_n, 650, this.field_y, false, BytePayloadRequest.getActiveAccountPassword(0), GuestPlayConfirmationForm.getActiveAccountName((byte) -56));
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 != 0) {
                  ContentTransitionDialog.handleGameLoginResult((byte) -46, var5_intLifetime2, ImageProducerRasterBuffer.field_n);
                  ImageProducerRasterBuffer.field_n = null;
                } else {
                  MouseWheelInput.field_b = ProxySocketConnector.field_f;
                  CircularSelectorPainter.handleConnectionResultDialog(false);
                  ProgressMessageDialog.field_db = false;
                  ProgressMarkerRequest.field_g = 10;
                }
              }
            } else {
              DiscreteSliderWidget.field_J = false;
            }
          }
          if (4 == var4) {
            if (AchievementQueueAndSpriteState.field_c) {
              ResourceArchive.clearSessionAndReloadPage(WidgetStyleProperties.getActiveApplet(!param1), true);
            } else {
              ProgressMessageDialog.field_db = true;
              ProgressMarkerRequest.field_g = 10;
            }
          }
          if (var4 == 5) {
            stackIn_38_0 = true;
            stackIn_39_1 = (param1) ? false : true;
            MenuButtonPainter.openQuitPage(stackIn_38_0, WidgetStyleProperties.getActiveApplet(stackIn_39_1));
          }
          if (var4 == 6 &&
            ConnectionAndSpriteSupport.field_c) {
            ProgressMarkerRequest.field_g = 10;
          }
          if (7 == var4) {
            TextLayout.openServerListPage(-126, WidgetStyleProperties.getActiveApplet(false));
          }
          if (var4 == 8) {
            ResourceArchive.clearSessionAndReloadPage(WidgetStyleProperties.getActiveApplet(false), true);
          }
          if (var4 == 9) {
            PlayerStatsRequest.openSupportPage((byte) -79, WidgetStyleProperties.getActiveApplet(false));
          }
          if (var4 == 10) {
            SectorCacheStore.field_c.writeCipheredByte(true, 17);
          }
          if (var4 == 11) {
            Bzip2State.reloadAppletPage(WidgetStyleProperties.getActiveApplet(false), -120);
          }
          if (12 == var4) {
            ProgressMarkerRequest.openAppletRelativePage(WidgetStyleProperties.getActiveApplet(false), (byte) 91, IntrusiveDeque.getQueuedAccountPage(true));
          }
          if (13 == var4) {
            try {
              if (null == ClientStartupAndDialogSupport.field_e) {
                ClientStartupAndDialogSupport.field_e = new AsyncUrlDownload(TextAccountCredentials.field_k, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (ClientStartupAndDialogSupport.field_e.pollDownloadCompletion(90)) {
                var12 = ClientStartupAndDialogSupport.field_e.getDownloadedResponse(18);
                if (var12 != null) {
                  var7 = ArchiveShutdownAndResponseSupport.decodeCp1252String(var12.payload, var12.position, 78, 0);
                  PuzzlePiece.checkClientMessageGuard(-125, var7);
                } else {
                  var9 = (String) null;
                  PuzzlePiece.checkClientMessageGuard(44, (String) null);
                }
                ClientStartupAndDialogSupport.field_e = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              GameMenuPage.reportClientError("S1", (byte) 67, (Throwable) ((Object) var5));
              var10 = (String) null;
              PuzzlePiece.checkClientMessageGuard(67, (String) null);
              ClientStartupAndDialogSupport.field_e = null;
            }
          }
          if (var4 == 15) {
            ProgressMarkerRequest.field_g = 10;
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

    private final void enablePacketOne(int param0) {
        if (param0 != 19887) {
          this.readSessionCookieUpdate((byte) 17);
        }
        DisplayMode.field_k[1] = true;
    }

    protected NetworkGameClient() {
    }

    static {
        field_s = new char[]{(char)32, (char)160, (char)95, (char)45, (char)224, (char)225, (char)226, (char)228, (char)227, (char)192, (char)193, (char)194, (char)196, (char)195, (char)232, (char)233, (char)234, (char)235, (char)200, (char)201, (char)202, (char)203, (char)237, (char)238, (char)239, (char)205, (char)206, (char)207, (char)242, (char)243, (char)244, (char)246, (char)245, (char)210, (char)211, (char)212, (char)214, (char)213, (char)249, (char)250, (char)251, (char)252, (char)217, (char)218, (char)219, (char)220, (char)231, (char)199, (char)255, (char)376, (char)241, (char)209, (char)223};
    }
}
