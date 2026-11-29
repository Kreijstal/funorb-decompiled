/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameApplet {
    private boolean field_x;
    private boolean field_o;
    private long field_y;
    private int field_q;
    static int field_s;
    static String field_t;
    String field_C;
    private int field_r;
    static FrameTimer field_u;
    private int field_v;
    private int field_D;
    static int field_w;
    private int field_A;
    private int field_z;
    private boolean field_p;

    final void updateStartupAndAccountUi(int param0) {
        int discarded$1 = 0;
        int discarded$3 = 0;
        int var3 = stellarshard.field_B;
        if (IntHashTable.isMainUiReady(25424)) {
          discarded$1 = this.processAccountUiActions(RichTextLayout.field_f != null ? true : false, false, true);
        } else {
          if (DiskCacheWorker.field_f >= 10) {
            if (!ClientInputTiming.hasStartupLogoFinished((byte) 82)) {
              EmailLoginCredentials.advanceStartupLogoAnimation(param0 ^ -241);
            } else {
              if (RankingRequestState.field_d == 0) {
                discarded$3 = this.processAccountUiActions(false, false, true);
              } else {
                GameConnectionSetup.processStartupAccountDialogInput(51, SessionDisplaySettings.field_b);
              }
            }
          }
        }
        if (param0 != -11) {
          this.enableDefaultPacketHandlers((byte) -116, true);
        }
    }

    final static IndexedSprite[] buildDecodedIndexedSpriteFrames(int param0) {
        int var2 = 0;
        int var3 = stellarshard.field_B;
        IndexedSprite[] var1 = new IndexedSprite[DualLinkHashTable.field_b];
        for (var2 = 0; DualLinkHashTable.field_b > var2; var2++) {
          var1[var2] = new IndexedSprite(StripedProgressWidget.field_G, AccountCreationActions.field_b, ArchiveGroupLoadingStatus.field_c[var2], RasterBuffer.field_c[var2], ArchiveLoadStep.field_b[var2], ClientClock.field_d[var2], ClientClock.field_b[var2], ObjectCacheEntry.field_w);
        }
        if (param0 == 1851) {
          ResizableModalDialog.clearSpriteDecoderScratch((byte) -118);
          return var1;
        }
        return (IndexedSprite[]) null;
    }

    private final void enablePacketTwo(boolean param0) {
        if (param0) {
          return;
        }
        CachedArchiveSource.field_x[2] = true;
    }

    private final void initializePacketLengths(int param0) {
        ByteStorage.field_e[3] = -1;
        ByteStorage.field_e[10] = -1;
        ByteStorage.field_e[7] = -1;
        ByteStorage.field_e[11] = -1;
        ByteStorage.field_e[4] = -1;
        ByteStorage.field_e[12] = -1;
        ByteStorage.field_e[17] = -1;
        ByteStorage.field_e[2] = -2;
        ByteStorage.field_e[16] = -1;
        ByteStorage.field_e[8] = -2;
        ByteStorage.field_e[9] = -1;
        ByteStorage.field_e[5] = -1;
        ByteStorage.field_e[6] = -2;
        if (param0 != 18) {
          String var3 = (String) null;
          this.startWithDefaultSize(-41, false, (String) null);
        }
        ByteStorage.field_e[13] = -1;
        ByteStorage.field_e[1] = 16;
        ByteStorage.field_e[18] = 1;
    }

    private final int processAccountUiActions(boolean param0, boolean param1, boolean param2) {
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
          var8 = stellarshard.field_B;
          if (!param2) {
            this.field_q = -96;
          }
          var4 = ProgressMessageDialog.pollAccountDialogAction(CheckboxRenderer.field_d, SessionDisplaySettings.field_b, param0, false);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = RewardAndProjectileSupport.pollAccountDetailsValidation(ResizableModalDialog.createPendingLoginIdentifier((byte) 118), -112, StartupLogoMesh.buildAccountNameLookupIdentifier(20));
            if (var5_int != -1) {
              GzipDecompressor.completeAccountNameCheck(NodeHashTableIterator.field_a, var5_int, (byte) -110, IndexedSpriteLoader.field_b);
              IndexedSpriteLoader.field_b = null;
              NodeHashTableIterator.field_a = null;
            }
            var11 = SocketArchiveNetworkClient.takeNameValidationResponse(-117);
            if (var11 != null) {
              TextLayout.setPendingAccountNameValidationResponse((byte) -122, var11.booleanValue());
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = GameEntity.pollAccountCreation(StatefulSpriteWidgetRenderer.getAccountLoginIdentifier(-5), LabeledWidgetContainer.isAccountUpdatesOptInSelected(false), param2, NetworkGameClient.getPendingAccountIdentifier(5), this.field_v, MeshFaceMaterial.getPendingAccountPassword((byte) 88), AccountCreationResultPanel.getPendingAccountAge((byte) 113));
            if (var5_intLifetime1 != -1) {
              SessionInputState.completeAccountCreationRequest(NodeHashTableIterator.field_a, IndexedSpriteLoader.field_b, var5_intLifetime1, (byte) 125);
              NodeHashTableIterator.field_a = null;
              IndexedSpriteLoader.field_b = null;
            }
          }
          if (3 == var4) {
            if (ModalDialogHost.field_F != -1 &&
              ModalDialogHost.field_F != 0) {
              ModalDialogHost.field_F = -1;
              ByteArrayPoolSupport.resetArchiveConnectionErrors(112);
            }
            if (!param1) {
              var5_intLifetime2 = SocketArchiveNetworkClient.pollGameLogin(MeshFaceMaterial.getPendingAccountPassword((byte) 97), this.field_v, this.field_x, StatefulSpriteWidgetRenderer.getAccountLoginIdentifier(-5), (byte) 74, false);
              if (var5_intLifetime2 != -1) {
                if (0 == var5_intLifetime2) {
                  SecondaryNodeQueue.field_b = WhirlpoolHasher.field_a;
                  SpriteBackedWidgetStyle.finishAccountRequest(127);
                  OverlayUiTheme.field_a = false;
                  RankingRequestState.field_d = 10;
                } else {
                  ContentTransitionDialog.showLoginResult(var5_intLifetime2, -8440, NodeHashTableIterator.field_a);
                  NodeHashTableIterator.field_a = null;
                }
              }
            } else {
              BufferedRandomAccessFile.field_m = false;
            }
          }
          if (4 == var4) {
            if (TextLineMetrics.field_f) {
              ResourceArchive.clearSessionAndReloadPage(EmailLoginCredentials.getActiveApplet((byte) -126), (byte) 123);
            } else {
              RankingRequestState.field_d = 10;
              OverlayUiTheme.field_a = true;
            }
          }
          if (5 == var4) {
            SliderRenderer.openQuitPage(false, EmailLoginCredentials.getActiveApplet((byte) -96));
          }
          if (var4 == 6 &&
            PcmResampler.field_d) {
            RankingRequestState.field_d = 10;
          }
          if (var4 == 7) {
            GameFontResources.openServerListPage((byte) 109, EmailLoginCredentials.getActiveApplet((byte) -17));
          }
          if (var4 == 8) {
            ResourceArchive.clearSessionAndReloadPage(EmailLoginCredentials.getActiveApplet((byte) -85), (byte) 123);
          }
          if (var4 == 9) {
            DropTargetWidgetContainer.openSupportPage((byte) 99, EmailLoginCredentials.getActiveApplet((byte) -101));
          }
          if (var4 == 10) {
            StandardContentDialog.field_fb.writeCipheredByte(17, 950);
          }
          if (11 == var4) {
            ArchiveProvider.reloadAppletPage(63, EmailLoginCredentials.getActiveApplet((byte) -7));
          }
          if (var4 == 12) {
            AppletPageLauncher.openAppletRelativePage(EmailLoginCredentials.getActiveApplet((byte) -125), IconCheckboxRenderer.getPendingExternalUrl(-940626896), 16729);
          }
          if (var4 == 13) {
            try {
              if (MembershipPreviewState.field_d == null) {
                MembershipPreviewState.field_d = new AsyncUrlDownload(DebouncedFieldValidator.field_d, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (MembershipPreviewState.field_d.pollDownloadCompletion(14709)) {
                var12 = MembershipPreviewState.field_d.getResponseBuffer(-4);
                if (var12 != null) {
                  var7 = AgeValidator.decodeCp1252String(var12.position, (byte) 97, 0, var12.payload);
                  PasswordFieldRenderer.discardCountryListResponse(7110, var7);
                } else {
                  var9 = (String) null;
                  PasswordFieldRenderer.discardCountryListResponse(7110, (String) null);
                }
                MembershipPreviewState.field_d = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              GameEntity.reportClientError(-123, "S1", (Throwable) ((Object) var5));
              var10 = (String) null;
              PasswordFieldRenderer.discardCountryListResponse(7110, (String) null);
              MembershipPreviewState.field_d = null;
            }
          }
          if (var4 == 15) {
            RankingRequestState.field_d = 10;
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

    private final void enableDefaultPacketHandlers(byte param0, boolean param1) {
        CachedArchiveSource.field_x[3] = true;
        CachedArchiveSource.field_x[8] = param1;
        CachedArchiveSource.field_x[16] = true;
        CachedArchiveSource.field_x[18] = true;
        CachedArchiveSource.field_x[0] = true;
        if (param0 < 126) {
          field_s = -20;
        }
        CachedArchiveSource.field_x[17] = true;
        CachedArchiveSource.field_x[7] = true;
    }

    final void initializeFramework(int param0, int param1, int param2, int param3, boolean param4, int param5, byte param6, int param7) {
        java.awt.Frame var11 = new java.awt.Frame("Jagex");
        var11.pack();
        var11.dispose();
        this.setBackground(java.awt.Color.black);
        CheckboxRenderer.field_d = this.field_q;
        SessionDisplaySettings.selectLocalizedStartupLabels(41, CheckboxRenderer.field_d);
        GameConnectionSetup.initializeGameConnectionState(5000, this.field_D, this.field_C, CheckboxRenderer.field_d, DebouncedFieldValidator.field_d, param5, 96, param4, this.field_y, 5000, this.field_A, this.field_z, this.field_r, this.field_o);
        DualLinkDeque.initializeArchiveServices(69, this.field_r, CheckboxRenderer.field_d, this.field_A, DebouncedFieldValidator.field_d, param5, this.field_C, this.field_z, this.field_D);
        KeyboardMappingSupport.initializePunctuationKeyMappings((byte) -62);
        ProxySocketConnectorFactory.field_c = ProgressMessageDialog.createMouseWheelInput(2113632);
        StripedProgressWidget.attachCanvasInputListeners(MenuSelectionState.field_j, (byte) 123);
        VertexNormal.field_b = param1;
        ProgressMessageDialog.field_hb = param3;
        ArchiveRequest.field_A = param0;
        ChatHistory.field_b = param2;
        int var10 = 11 / ((param6 - 30) / 36);
        AccountCreationActions.field_d = param7;
        this.initializePacketLengths(18);
        SliderRenderer.clearSessionFlags(-3);
    }

    final int pollAccountUiActions(int param0, boolean param1) {
        if (param0 != -25186) {
          this.field_q = 86;
        }
        return this.processAccountUiActions(param1, true, true);
    }

    private final void enablePacketFour(int param0) {
        if (param0 != 5978) {
          return;
        }
        CachedArchiveSource.field_x[4] = true;
    }

    private final void handleOpenUrlPacket(byte param0) {
        int var4 = 0;
        byte[] var5 = null;
        int var2 = EditableTextField.field_N.readUnsignedByte(4);
        int var3 = (1 & var2) != 0 ? 1 : 0;
        if (param0 == 108) {
          var4 = -1 + GamePacketState.field_b;
          var5 = new byte[var4];
          EditableTextField.field_N.readCipheredBytes(var5, true, 0, var4);
          AchievementUnlockRequest.openExternalUrl(EmailLoginCredentials.getActiveApplet((byte) -113), var3 != 0, GuestPlayConfirmationForm.decodeCp1252Bytes(param0 - 108, var5), (byte) 103);
          return;
        }
    }

    private final void enablePacketOne(byte param0) {
        int var2 = -75 / ((35 - param0) / 59);
        CachedArchiveSource.field_x[1] = true;
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 77 / ((param0 - 79) / 32);
        field_u = null;
        field_t = null;
    }

    final void startWithDefaultSize(int param0, boolean param1, String param2) {
        try {
          this.readAppletParameters(param0, 480, param2, 640, -7);
          if (!param1) {
            this.enablePacketTwo(false);
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "rb.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void serviceFramework(int param0, boolean param1) {
        int stackIn_24_0 = 0;
        boolean stackIn_100_0 = false;
        int stackIn_102_1 = 0;
        String stackIn_102_2 = null;
        boolean stackIn_103_3;
        int stackIn_133_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = stellarshard.field_B;
        if (null != TextHotspotBounds.field_m) {
          if (null == RichTextLayout.field_f) {
            var6 = AsyncUrlDownload.getWindowedGameContainer(true);
            var4 = var6.getSize();
            TextHotspotBounds.field_m.setRequestedSize((byte) 81, var4.width, var4.height);
          }
          TextHotspotBounds.field_m.updateViewport(0);
        }
        FrameTimer.applyQueuedKeyboardChanges(36);
        ValidationStatusIcon.snapshotPointerInput(256);
        if (!ByteArrayPoolSupport.shouldContinueClientStartup(-117) &&
          RankingRequestState.field_d != 11) {
          SpriteState.processOpenDialogInput((byte) -56);
        }
        if (null != ProxySocketConnectorFactory.field_c) {
          SessionDisplaySettings.field_b = ProxySocketConnectorFactory.field_c.pollRotation(-115);
        }
        if (ClientClock.isGameSessionConnected(12871)) {
          var3 = MatchingFieldValidator.getClientTickRate((byte) -21) * 1200;
          if (this.field_p ||
            !(IconCheckboxRenderer.getTicksSinceKeyboardInput(65280) <= var3) &&
            !(var3 >= ClientInputTiming.getTicksSincePointerInput(true))) {
            this.field_p = false;
            IntrusiveDeque.closeGameSocket(-2290);
            SessionInputState.requestAccountUiRefresh(4);
            ContentTransitionDialog.showLoginResult(2, -8440, CachedArchiveSource.field_p);
            FlightControlTextAndShipSprites.checkIdleDisconnectGuard((byte) -117);
            BufferedRandomAccessFile.field_m = true;
            ArchiveLoadStep.field_a = ClientClock.correctedCurrentTimeMillis((byte) -98) + 15000L;
          }
        }
        if (ModalDialogHost.field_F == -1 ||
          ModalDialogHost.field_F == 0) {
          stackIn_24_0 = (-1 != ModalDialogHost.field_F) ? 0 : 1;
          var3Lifetime1 = stackIn_24_0;
          ModalDialogHost.field_F = DelayedInboundPacket.pollArchiveServices(0);
          if (var3Lifetime1 != 0 &&
            ModalDialogHost.field_F == 0 &&
            RankingRequestState.field_d == 11 &&
            !PasswordFieldRenderer.canAttemptLogin(32525)) {
            SpriteBackedWidgetStyle.finishAccountRequest(111);
          }
          if (ModalDialogHost.field_F != -1 &&
            ModalDialogHost.field_F != 0) {
            ArchiveLoadStep.field_a = ClientClock.correctedCurrentTimeMillis((byte) -98) + 15000L;
          }
        }
        if (param0 <= 15) {
          field_t = (String) null;
        }
        if (-1 != ModalDialogHost.field_F &&
          ModalDialogHost.field_F != 0) {
          if (DiskCacheWorker.field_f < 10) {
            if (ModalDialogHost.field_F == 3) {
              this.showErrorPage(1, "js5crc");
            } else {
              if (4 == ModalDialogHost.field_F) {
                this.showErrorPage(1, "js5io");
              } else {
                if (2 == ModalDialogHost.field_F) {
                  this.showErrorPage(1, "js5connect_full");
                } else {
                  if (5 != ModalDialogHost.field_F) {
                    this.showErrorPage(1, "js5connect");
                  } else {
                    this.showErrorPage(1, "outofdate");
                  }
                }
              }
            }
          } else {
            if (RankingRequestState.field_d >= 10) {
              SessionInputState.requestAccountUiRefresh(4);
              if (ModalDialogHost.field_F == 3) {
                ContentTransitionDialog.showLoginResult(256, -8440, SecondaryNodeQueue.field_a);
              } else {
                if (ModalDialogHost.field_F == 4) {
                  ContentTransitionDialog.showLoginResult(256, -8440, KeyHandler.field_d);
                } else {
                  if (2 != ModalDialogHost.field_F) {
                    if (ModalDialogHost.field_F != 5) {
                      ContentTransitionDialog.showLoginResult(256, -8440, ModalDialog.field_B);
                    } else {
                      ContentTransitionDialog.showLoginResult(5, -8440, DualLinkNode.field_n);
                    }
                  } else {
                    ContentTransitionDialog.showLoginResult(256, -8440, MatchingFieldValidator.field_n);
                  }
                }
              }
              BufferedRandomAccessFile.field_m = true;
            }
          }
        }
        if ((ModalDialogHost.field_F != -1 &&
          ModalDialogHost.field_F != 0 ||
          PasswordFieldRenderer.canAttemptLogin(32525)) &&
          ClientClock.correctedCurrentTimeMillis((byte) -98) >= ArchiveLoadStep.field_a) {
          BufferedRandomAccessFile.field_m = false;
          if (ModalDialogHost.field_F != -1 &&
            ModalDialogHost.field_F != 0) {
            ModalDialogHost.field_F = -1;
            ByteArrayPoolSupport.resetArchiveConnectionErrors(88);
          }
        }
        if (ModalDialogHost.field_F == 0 &&
          !PasswordFieldRenderer.canAttemptLogin(32525)) {
          SpriteButtonRenderer.field_v = false;
        }
        if (0 == DiskCacheWorker.field_f &&
          AppletUrlContext.pollMasterArchiveIndex((byte) 49)) {
          DiskCacheWorker.field_f = 1;
        }
        if (DiskCacheWorker.field_f == 1) {
          if (CheckboxRenderer.field_d != 0) {
            StandardContentDialog.field_db = ContentTransitionDialog.openStartupArchive(1, ArchiveRequest.field_A);
          }
          TextFieldValidator.field_i = IndexedSpriteState.createStartupResourceArchive(1, 2, VertexNormal.field_b, false, true);
          ArchiveProvider.field_e = IndexedSpriteState.createStartupResourceArchive(1, 2, ProgressMessageDialog.field_hb, false, true);
          LoginIdentifier.field_g = IndexedSpriteState.createStartupResourceArchive(1, 2, ChatHistory.field_b, false, true);
          DiskCacheWorker.field_f = 2;
          IndexedSpriteLoader.field_a = TextFieldValidator.field_i;
          SpriteState.field_u = ArchiveProvider.field_e;
        }
        if (DiskCacheWorker.field_f == 2) {
          if (StandardContentDialog.field_db != null &&
            StandardContentDialog.field_db.ensureIndexLoaded((byte) -36)) {
            if (!StandardContentDialog.field_db.hasGroupName("", (byte) -116)) {
              StandardContentDialog.field_db = null;
            } else {
              if (StandardContentDialog.field_db.tryLoadGroupByName("", (byte) -109)) {
                WidgetContainer.loadSharedInterfaceText(StandardContentDialog.field_db, 1);
                StandardContentDialog.field_db = null;
                RichTextWidget.resetFrameTimingHistory(-33);
              }
            }
          }
          if (null == StandardContentDialog.field_db) {
            DiskCacheWorker.field_f = 3;
          }
        }
        if (DiskCacheWorker.field_f == 3 &&
          StartupUiState.areStartupUiAssetsReady(ArchiveProvider.field_e, LoginIdentifier.field_g, TextFieldValidator.field_i, (byte) -104) &&
          AccountUiStep.tryLoadAllArchiveGroups(LoginIdentifier.field_g, (byte) -126)) {
          GrowableIntArray.releaseStartupProgressDrawingResources(-114);
          SoundCache.checkSoundCacheStartupGuard(false);
          LoginIdentifier.field_i = RepeatedCharacterCheck.field_c;
          PcmResampler.field_d = false;
          WidgetThemeAndTooltipStyle.initializeAccountInterface(LoginIdentifier.field_g, TextFieldValidator.field_i, ArchiveProvider.field_e, TextLineMetrics.field_f, (byte) -88);
          if (AsyncUrlDownload.field_b ||
            null != IterableNodeHashTable.field_g) {
            stackIn_100_0 = !(AsyncUrlDownload.field_b);
            stackIn_102_1 = -1;
            stackIn_102_2 = IterableNodeHashTable.field_g;
            stackIn_103_3 = !(AsyncUrlDownload.field_b);
            IterableNodeHashTable.openLoginDialog(stackIn_100_0, stackIn_102_1, stackIn_102_2, stackIn_103_3);
          }
          if (FixedPointMath.field_a) {
            PcmResampler.showProgressAndOptionallyRequestGuestPlay(true);
          }
          if (StandardContentDialog.field_cb == null) {
            StandardContentDialog.field_cb = AchievementUnlockRequest.getStartupAudioMixer(75);
            AccountRegistrationPanel.field_L = NineSliceFrame.getStartupLogoLeadInMillis(1);
          }
          StartupAndAchievementQueries.initializeStartupLogoAnimation(LoginIdentifier.field_g, true, AccountRegistrationPanel.field_L, StandardContentDialog.field_cb);
          TextFieldValidator.field_i = null;
          ArchiveProvider.field_e = null;
          LoginIdentifier.field_g = null;
          AppletStartupMarker.checkAppletUsernameParameter((java.applet.Applet) (this), -106);
          RichTextWidget.resetFrameTimingHistory(-33);
          DiskCacheWorker.field_f = 10;
        }
        if (DiskCacheWorker.field_f == 10) {
          if (CheckboxRenderer.field_d != 0) {
            StrongObjectCacheEntry.field_G = ContentTransitionDialog.openStartupArchive(1, AccountCreationActions.field_d);
          }
          DiskCacheWorker.field_f = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (DiskCacheWorker.field_f == 11) {
          if (StrongObjectCacheEntry.field_G != null && (!StrongObjectCacheEntry.field_G.ensureIndexLoaded((byte) -36) ||
            !StrongObjectCacheEntry.field_G.tryLoadAllGroups((byte) -111))) {
            AccountPasswordRules.setStartupProgress((byte) -76, 0.0f, Quaternion.formatArchiveLoadingStatus(IconCheckboxRenderer.field_d, StrongObjectCacheEntry.field_G, RichTextWidget.field_I, 1));
            decompiledFrameRemainder0 = false;
          }
          else {
            DiskCacheWorker.field_f = 12;
            MenuSelectionState.field_h = true;
          }
        }
        if (DiskCacheWorker.field_f == 12 &&
          !MenuSelectionState.field_h) {
          DiskCacheWorker.field_f = 13;
        }
        if (DiskCacheWorker.field_f == 13) {
          var3Lifetime2 = 1;
          if (DelayedInboundPacket.field_n != null) {
            stackIn_133_0 = (!DelayedInboundPacket.field_n.pollArchiveLoadSteps(true)) ? 0 : 1;
            var3Lifetime2 = stackIn_133_0;
            AccountPasswordRules.setStartupProgress((byte) -83, DelayedInboundPacket.field_n.field_a, DelayedInboundPacket.field_n.field_g);
          }
          if (var3Lifetime2 != 0) {
            DiskCacheWorker.field_f = 20;
          }
        }
        if (!param1 &&
          ProxyAuthenticationRequiredException.field_d) {
          CheckboxWidget.detachCanvasInputListeners(-26621, MenuSelectionState.field_j);
          this.recreateGameCanvas(31178);
          StripedProgressWidget.attachCanvasInputListeners(MenuSelectionState.field_j, (byte) 118);
        }
        if (CachedArchiveSource.field_x[8]) {
          IndexedSpriteState.sendReadyReflectionCheckReplies(-10834);
        }
    }

    final static boolean containsTextOrReverse(String param0, int param1, String param2) {
        String var3 = null;
        boolean stackIn_14_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = LoginPanel.reverseString(param2, (byte) 110);
          if (-1 != param0.indexOf(param2)) {
            return true;
          }
          if (param0.indexOf(var3) != -1) {
            return true;
          }
          if (param1 >= -24) {
            NetworkGameClient.buildDecodedIndexedSpriteFrames(19);
          }
          stackIn_14_0 = (param0.startsWith(param2)) || (param0.startsWith(var3)) || (param0.endsWith(param2)) || (param0.endsWith(var3));
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("rb.W(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    private final void readSessionCookieUpdate(boolean param0) {
        int discarded$0 = 0;
        String var2 = WeightedObjectCache.readPendingBrowserUrl(-1);
        MouseHandler.writeAppletSessionCookie(EmailLoginCredentials.getActiveApplet((byte) -70), var2, (byte) 116);
        if (param0) {
          discarded$0 = this.processAccountUiActions(false, false, true);
        }
    }

    final static String getPendingAccountIdentifier(int param0) {
        if (AccountUiStep.field_a == IndexedSpriteState.field_l) {
          return DualLinkHashTable.field_a;
        }
        if (param0 != 5) {
          field_t = (String) null;
        }
        if (!SecondaryNodeQueue.field_f.hasValidationResponse(true)) {
          return SecondaryNodeQueue.field_f.getRequestedName(-112);
        }
        if (AccountUiStep.field_a == DiskArchiveRequest.field_E) {
          return SecondaryNodeQueue.field_f.getRequestedName(param0 - 122);
        }
        return FullscreenFocusCanvas.field_a;
    }

    private final void readAppletParameters(int param0, int param1, String param2, int param3, int param4) {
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
            if (!this.allowAppletStartup((byte) 93)) {
              return;
            }
            this.field_C = this.getCodeBase().getHost();
            var6 = this.field_C.toLowerCase();
            stackIn_8_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_x = stackIn_8_1;
            this.field_A = Integer.parseInt(this.getParameter("gameport1"));
            this.field_D = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_z = Integer.parseInt(var7);
            }
            this.field_r = Integer.parseInt(this.getParameter("gamecrc"));
            if (param4 != -7) {
              return;
            }
            this.field_y = Long.parseLong(this.getParameter("instanceid"));
            this.field_o = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_q = Integer.parseInt(var8);
            }
            if (this.field_q >= 5) {
              this.field_q = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_v = Integer.parseInt(var9);
            }
            FixedPointMath.field_a = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(32, param0, param1, this.field_r, param4 - 111, param3, param2);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            GameEntity.reportClientError(-105, (String) null, (Throwable) ((Object) var6_ref));
            this.showErrorPage(1, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_25_0 = var6_ref2;
          stackIn_25_1 = new StringBuilder().append("rb.EA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void dispatchCommonPacket(int param0) {
        boolean stackIn_32_0 = false;
        int var2;
        ChatMessage var3;
        int var4;
        var4 = stellarshard.field_B;
        var2 = TextHotspotBounds.field_t;
        if (var2 < 64 &&
          CachedArchiveSource.field_x[var2]) {
          if (param0 != 6476) {
            return;
          }
          if (var2 == 0) {
            return;
          }
          if (1 == var2) {
            LoginInterfaceSupport.handleRankingAcknowledgement(param0 + 18738);
          } else {
            if (var2 == 2) {
              HighscoreResponseHandler.handleHighscoreResponsePacket(-1);
            } else {
              if (var2 != 3) {
                if (var2 == 4) {
                  AsyncUrlDownload.handleAchievementAndProgressReply((byte) -125);
                } else {
                  if (5 == var2) {
                    PendingHighscoreSubmission.handleClientRecordAcknowledgement((byte) 84);
                  } else {
                    if (var2 != 6) {
                      if (var2 != 7) {
                        if (8 != var2) {
                          if (var2 == 16) {
                            GamePacketState.handleDisplayNameUpdate((byte) -121);
                          } else {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                StartupLogoMesh.handleContactListPacket((byte) 4);
                                return;
                              }
                              if (var2 == 17) {
                                this.handleOpenUrlPacket((byte) 108);
                                return;
                              }
                              if (var2 == 18) {
                                GzipDecompressor.handleAccountFlagClearPacket((byte) 51);
                                return;
                              }
                              GameEntity.reportClientError(-6, "MGS1: " + LoginMethodPreference.formatInboundPacketDebug((byte) -98), (Throwable) null);
                              IntrusiveDeque.closeGameSocket(-2290);
                              return;
                            }
                            stackIn_32_0 = (var2 == 12);
                            var3 = AlternateBase37LoginCredentials.readChatMessagePacket(stackIn_32_0, (byte) 92);
                            AccountFlowDefaults.appendUniqueChatMessage((byte) -54, var3);
                          }
                        } else {
                          ArchiveNetworkClient.decodeAndQueueReflectionCheck(EditableTextField.field_N, GamePacketState.field_b, DebouncedFieldValidator.field_d, 20);
                        }
                      } else {
                        this.readSessionCookieUpdate(false);
                      }
                    } else {
                      SliderRenderer.handleRankingListResponse(-88);
                    }
                  }
                }
              } else {
                AchievementNotification.handleProgressResponsePacket(116);
              }
            }
          }
          return;
        }
        GameEntity.reportClientError(86, "MGS2: " + LoginMethodPreference.formatInboundPacketDebug((byte) -118), (Throwable) null);
        IntrusiveDeque.closeGameSocket(-2290);
    }

    final void configureOptionalPacketHandlers(boolean param0, int param1, boolean param2, boolean param3, boolean param4) {
        this.enableDefaultPacketHandlers((byte) 127, false);
        if (param3) {
          this.enablePacketOne((byte) -110);
        }
        if (param4) {
          this.enablePacketTwo(false);
        }
        if (param0) {
          this.enablePacketFour(5978);
        }
        if (param2) {
          this.enablePacketFive((byte) 28);
        }
        if (param1 >= -70) {
          this.initializePacketLengths(-7);
        }
    }

    private final void enablePacketFive(byte param0) {
        if (param0 != 28) {
          return;
        }
        CachedArchiveSource.field_x[5] = true;
    }

    final int reconnectAndResendRequests(int param0) {
        int var2 = this.attemptReconnect(param0 + 15981);
        if (var2 == 0 ||
          var2 == 1) {
          if (CachedArchiveSource.field_x[1]) {
            DelayedInboundPacket.resendQueuedRankingRequests(2, param0 ^ 16064);
          }
          if (CachedArchiveSource.field_x[2]) {
            TextLayout.resendHighscoreSubmissionsAndRankingQueries((byte) -128, 3);
          }
          if (CachedArchiveSource.field_x[3]) {
            GuestPlayConfirmationForm.resendPendingProgressRequests(4, -91);
          }
          if (CachedArchiveSource.field_x[4]) {
            DebouncedFieldValidator.resendAchievementAndProgressRequests(5, 55);
          }
          if (CachedArchiveSource.field_x[5]) {
            LoginCredentialsFactory.resendQueuedSavedDataRequests(-96, 6);
          }
          if (CachedArchiveSource.field_x[6]) {
            GzipDecompressor.resendRankingListRequests(7, (byte) -105);
          }
          if (CachedArchiveSource.field_x[8]) {
            WhirlpoolHasher.resetReflectionCheckQueue((byte) 15);
          }
        }
        if (param0 != -16028) {
          this.field_o = false;
        }
        return var2;
    }

    private final int attemptReconnect(int param0) {
        int var2;
        if (this.field_g) {
          return -1;
        }
        if (!PasswordFieldRenderer.canAttemptLogin(32525)) {
          return -1;
        }
        if (BufferedRandomAccessFile.field_m) {
          return -1;
        }
        var2 = SocketArchiveNetworkClient.pollGameLogin(MeshFaceMaterial.getPendingAccountPassword((byte) 116), this.field_v, this.field_x, StatefulSpriteWidgetRenderer.getAccountLoginIdentifier(-5), (byte) 71, true);
        if (-1 == var2) {
          return -1;
        }
        if (param0 >= -36) {
          this.enablePacketOne((byte) 122);
        }
        if (0 != var2 &&
          var2 != 1) {
          if (!ResourceArchive.field_c) {
            this.showErrorPage(1, "reconnect");
          }
          SessionInputState.requestAccountUiRefresh(4);
          ContentTransitionDialog.showLoginResult(var2, -8440, NodeHashTableIterator.field_a);
          BufferedRandomAccessFile.field_m = true;
          ArchiveLoadStep.field_a = 15000L + ClientClock.correctedCurrentTimeMillis((byte) -98);
          return var2;
        }
        if (11 == RankingRequestState.field_d &&
          ModalDialogHost.field_F == 0) {
          SpriteBackedWidgetStyle.finishAccountRequest(-113);
        }
        return var2;
    }

    protected NetworkGameClient() {
    }

    static {
        field_t = "achievements to collect";
    }
}
