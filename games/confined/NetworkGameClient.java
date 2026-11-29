/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameAppletShell {
    static ResourceArchive field_r;
    private boolean field_m;
    private boolean field_x;
    private int field_A;
    private long field_s;
    static AccountConnectionPhase field_q;
    static long field_p;
    private int field_t;
    static int field_w;
    static int field_o;
    private int field_C;
    private boolean field_v;
    private int field_n;
    String field_y;
    private int field_B;
    static ResourceArchive field_u;
    private int field_z;

    private final void enablePacketFour(int param0) {
        AwtRasterBuffer.field_a[4] = true;
        if (param0 != 20129) {
          this.readSessionCookieUpdate(2);
        }
    }

    private final void enablePacketFive(byte param0) {
        int var2 = -114 / ((28 - param0) / 54);
        AwtRasterBuffer.field_a[5] = true;
    }

    private final void enablePacketOne(byte param0) {
        AwtRasterBuffer.field_a[1] = true;
        if (param0 >= -96) {
          this.field_z = 30;
        }
    }

    final int attemptReconnect(int param0) {
        int var2;
        if (this.field_e) {
          return -1;
        }
        if (!AccountReconnectAndClientResources.shouldReconnectAccount(28404)) {
          return -1;
        }
        if (AnimatedStoryPanel.field_l) {
          return -1;
        }
        if (param0 != -215) {
          this.attemptReconnect(63);
        }
        var2 = DynamicLight.pollLoginExchange(true, this.field_v, ViewportSizingController.getActiveLoginName(38), this.field_t, RankingAndClientResources.getAccountServiceIdentifier(param0 ^ -199), (byte) -91);
        if (var2 == -1) {
          return -1;
        }
        if (var2 != 0 &&
          var2 != 1) {
          if (!WeightedObjectCache.field_h) {
            this.showErrorPage("reconnect", false);
          }
          CursorNodeHashTable.enterAccountFailureDisplay(-4749);
          HuffmanDecoder.handleGameLoginResult(var2, (byte) -1, PasswordValidator.field_k);
          AnimatedStoryPanel.field_l = true;
          ClientException.field_e = ClientTimeAndListSupport.correctedCurrentTimeMillis(-3) + 15000L;
          return var2;
        }
        if (IntrusiveNode.field_e == 11 &&
          AnimationLoadingAndConnectionState.field_c == 0) {
          WingPod.handleConnectionProgressNotice(-31574);
        }
        return var2;
    }

    final void updateLoginFlow(byte param0) {
        int discarded$5 = 0;
        int discarded$6 = 0;
        int var2;
        int var3;
        boolean stackIn_3_1 = false;
        boolean stackIn_4_2 = false;
        int var2Lifetime1;
        boolean decompiledFrameRemainder0 = true;
        var3 = Confined.field_J ? 1 : 0;
        if (!ProjectedBeam.isAccountAndArchiveStartupReady(-14)) {
          if (ArchiveIndex.field_c < 10) {
            var2 = -4 % ((-48 - param0) / 60);
            decompiledFrameRemainder0 = false;
          }
          else {
            if (CachedTextureProvider.hasStartupLogoFinished((byte) 27)) {
              if (IntrusiveNode.field_e == 0) {
                discarded$5 = this.processAccountUiActions(false, false, (byte) -106);
              } else {
                IntArrayReadRequest.pollAccountUiAction(ExpandingPulseProjectile.field_cb, -1856653215);
              }
            } else {
              CheckboxWidget.advanceStartupLogoTick(0);
            }
          }
        } else {
          stackIn_3_1 = false;
          stackIn_4_2 = (DialogFrameAndHudResources.field_d != null);
          discarded$6 = this.processAccountUiActions(stackIn_3_1, stackIn_4_2, (byte) -122);
        }
        if (decompiledFrameRemainder0) {
          var2Lifetime1 = -4 % ((-48 - param0) / 60);
        }

    }

    final void serviceFramework(int param0, boolean param1) {
        int stackIn_25_0 = 0;
        boolean stackIn_100_0 = false;
        String stackIn_102_1 = null;
        int stackIn_102_2 = 0;
        boolean stackIn_103_3;
        int stackIn_131_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = Confined.field_J ? 1 : 0;
        if (null != BytePayloadWriteRequest.field_m) {
          if (null == DialogFrameAndHudResources.field_d) {
            var6 = CanvasHostSupport.getActiveCanvasHost((byte) -62);
            var4 = var6.getSize();
            BytePayloadWriteRequest.field_m.setRequestedSize(var4.width, (byte) 73, var4.height);
          }
          BytePayloadWriteRequest.field_m.updateViewport((byte) -44);
        }
        MatchingFieldValidator.applyQueuedKeyboardChanges((byte) -84);
        InputAndContactSupport.snapshotMouseInput(false);
        if (param0 != 110) {
          return;
        }
        if (!DequeWidgetContainer.shouldShowStartupProgress(15214) &&
          IntrusiveNode.field_e != 11) {
          FullscreenStatusDialog.processSystemDialogInput(15102);
        }
        if (null != PacketAndLoadingSupport.field_c) {
          ExpandingPulseProjectile.field_cb = PacketAndLoadingSupport.field_c.pollRotation(8);
        }
        if (ProxyAuthenticationRequiredException.isLoggedInConnectionActive(117)) {
          var3 = 1200 * KeyboardInput.getConfiguredTickRate(12398);
          if (this.field_m ||
            !(var3 >= WidgetStyleProperties.getTicksSinceKeyboardInput(0)) &&
            !(MouseIdleAndGameOverState.getTicksSinceMouseInput((byte) -58) <= var3)) {
            this.field_m = false;
            ProjectedBeam.closeAccountConnection(param0 ^ 6);
            CursorNodeHashTable.enterAccountFailureDisplay(-4749);
            HuffmanDecoder.handleGameLoginResult(2, (byte) -1, EmailLoginCredentials.field_g);
            TextLineMetrics.clearStaticReferences((byte) -4);
            AnimatedStoryPanel.field_l = true;
            ClientException.field_e = ClientTimeAndListSupport.correctedCurrentTimeMillis(-3) + 15000L;
          }
        }
        if (-1 == AnimationLoadingAndConnectionState.field_c ||
          AnimationLoadingAndConnectionState.field_c == 0) {
          stackIn_25_0 = (-1 != AnimationLoadingAndConnectionState.field_c) ? 0 : 1;
          var3Lifetime1 = stackIn_25_0;
          AnimationLoadingAndConnectionState.field_c = GameSession.pollLobbyConnection(18042);
          if (var3Lifetime1 != 0 &&
            AnimationLoadingAndConnectionState.field_c == 0 &&
            IntrusiveNode.field_e == 11 &&
            !AccountReconnectAndClientResources.shouldReconnectAccount(28404)) {
            WingPod.handleConnectionProgressNotice(-31574);
          }
          if (AnimationLoadingAndConnectionState.field_c != -1 &&
            AnimationLoadingAndConnectionState.field_c != 0) {
            ClientException.field_e = ClientTimeAndListSupport.correctedCurrentTimeMillis(-3) + 15000L;
          }
        }
        if (-1 != AnimationLoadingAndConnectionState.field_c &&
          0 != AnimationLoadingAndConnectionState.field_c) {
          if (10 > ArchiveIndex.field_c) {
            if (AnimationLoadingAndConnectionState.field_c != 3) {
              if (AnimationLoadingAndConnectionState.field_c != 4) {
                if (AnimationLoadingAndConnectionState.field_c != 2) {
                  if (5 != AnimationLoadingAndConnectionState.field_c) {
                    this.showErrorPage("js5connect", false);
                  } else {
                    this.showErrorPage("outofdate", false);
                  }
                } else {
                  this.showErrorPage("js5connect_full", false);
                }
              } else {
                this.showErrorPage("js5io", false);
              }
            } else {
              this.showErrorPage("js5crc", false);
            }
          } else {
            if (IntrusiveNode.field_e >= 10) {
              CursorNodeHashTable.enterAccountFailureDisplay(param0 ^ -4835);
              if (AnimationLoadingAndConnectionState.field_c == 3) {
                HuffmanDecoder.handleGameLoginResult(256, (byte) -1, FrameTimer.field_a);
              } else {
                if (AnimationLoadingAndConnectionState.field_c == 4) {
                  HuffmanDecoder.handleGameLoginResult(256, (byte) -1, ViewportSizingController.field_q);
                } else {
                  if (AnimationLoadingAndConnectionState.field_c == 2) {
                    HuffmanDecoder.handleGameLoginResult(256, (byte) -1, PacketAndLoadingSupport.field_a);
                  } else {
                    if (AnimationLoadingAndConnectionState.field_c != 5) {
                      HuffmanDecoder.handleGameLoginResult(256, (byte) -1, ArchiveLoadingStateAndAssets.field_e);
                    } else {
                      HuffmanDecoder.handleGameLoginResult(5, (byte) -1, AccountTextValue.field_d);
                    }
                  }
                }
              }
              AnimatedStoryPanel.field_l = true;
            }
          }
        }
        if ((AnimationLoadingAndConnectionState.field_c != -1 &&
          0 != AnimationLoadingAndConnectionState.field_c ||
          AccountReconnectAndClientResources.shouldReconnectAccount(28404)) &&
          ClientException.field_e <= ClientTimeAndListSupport.correctedCurrentTimeMillis(param0 - 113)) {
          AnimatedStoryPanel.field_l = false;
          if (AnimationLoadingAndConnectionState.field_c != -1 &&
            0 != AnimationLoadingAndConnectionState.field_c) {
            AnimationLoadingAndConnectionState.field_c = -1;
            StartupAssetAndAccountSupport.resetArchiveConnectionCounters((byte) -26);
          }
        }
        if (AnimationLoadingAndConnectionState.field_c == 0 &&
          !AccountReconnectAndClientResources.shouldReconnectAccount(28404)) {
          AlternateNameLoginCredentials.field_o = false;
        }
        if (ArchiveIndex.field_c == 0 &&
          ImageProducerRasterBuffer.pollArchiveMasterIndex((byte) 6)) {
          ArchiveIndex.field_c = 1;
        }
        if (ArchiveIndex.field_c == 1) {
          if (0 != DelayedServerPacket.field_m) {
            IntrusiveNodeHashTableIterator.field_f = MatchStatisticsRequest.openCachedArchiveById(LoginPacketMethod.field_h, -14245);
          }
          BossShip.field_Wb = NuclearMissile.createStartupResourceArchive(ProgressMarkerRequest.field_n, false, true, 1, true);
          field_r = NuclearMissile.createStartupResourceArchive(CanvasHostSupport.field_e, false, true, 1, true);
          EntityMotionSnapshot.field_k = NuclearMissile.createStartupResourceArchive(TunnelMesh.field_z, false, true, 1, true);
          ArchiveIndex.field_c = 2;
          SecondaryNodeHashTable.field_e = BossShip.field_Wb;
        }
        if (ArchiveIndex.field_c == 2) {
          if (null != IntrusiveNodeHashTableIterator.field_f &&
            IntrusiveNodeHashTableIterator.field_f.ensureIndexLoaded(0)) {
            if (IntrusiveNodeHashTableIterator.field_f.hasGroupName("", -4308)) {
              if (IntrusiveNodeHashTableIterator.field_f.tryLoadGroupByName("", 0)) {
                InterfaceTextAndLoadingSupport.loadSharedInterfaceText(param0 ^ 104, IntrusiveNodeHashTableIterator.field_f);
                IntrusiveNodeHashTableIterator.field_f = null;
                SingleChildWidgetContainer.resetFrameTiming(-4258);
              }
            } else {
              IntrusiveNodeHashTableIterator.field_f = null;
            }
          }
          if (null == IntrusiveNodeHashTableIterator.field_f) {
            ArchiveIndex.field_c = 3;
          }
        }
        if (ArchiveIndex.field_c == 3 &&
          TextHotspotBounds.areStartupUiAssetsReady(BossShip.field_Wb, EntityMotionSnapshot.field_k, field_r, param0 ^ 117) &&
          HighscoresRequest.tryLoadAllArchiveGroups(EntityMotionSnapshot.field_k, -1)) {
          GameMenuOption.releaseLoadingBarResources(param0 ^ -4585);
          QuickChatPhraseDefinition.clearStaticReferences(param0 - 228);
          ByteStorage.field_g = false;
          AccountDiagnosticsAndInterfaceResources.field_b = ClientException.field_d;
          FieldValidationStatus.initializeAccountInterface(EntityMotionSnapshot.field_k, 0, ArchiveLoadingStateAndAssets.field_d, BossShip.field_Wb, field_r);
          if (ArchiveLoadingProgress.field_d ||
            null != AccountNameAndButtonRenderer.field_v) {
            stackIn_100_0 = !(ArchiveLoadingProgress.field_d);
            stackIn_102_1 = AccountNameAndButtonRenderer.field_v;
            stackIn_102_2 = -120;
            stackIn_103_3 = !(ArchiveLoadingProgress.field_d);
            SpatialSoundSource.showLoginDialogWithIntGuard(stackIn_100_0, stackIn_102_1, stackIn_102_2, stackIn_103_3);
          }
          if (AccountRequestState.field_g) {
            GameMenuOption.continueAsGuest(param0 ^ 1849965388);
          }
          if (TunnelCamera.field_G == null) {
            TunnelCamera.field_G = SocketConnector.getStartupAudioService(21146);
            LabeledWidgetContainer.field_O = AccountNameDecodingSupport.getStartupLogoDelayMillis(58);
          }
          ProxySocketConnector.initializeStartupLogoResources((byte) 122, EntityMotionSnapshot.field_k, TunnelCamera.field_G, LabeledWidgetContainer.field_O);
          EntityMotionSnapshot.field_k = null;
          field_r = null;
          BossShip.field_Wb = null;
          ClientException.checkAppletUsernameParameter((java.applet.Applet) (this), 3);
          SingleChildWidgetContainer.resetFrameTiming(-4258);
          ArchiveIndex.field_c = 10;
        }
        if (ArchiveIndex.field_c == 10) {
          if (DelayedServerPacket.field_m != 0) {
            UiWidget.field_u = MatchStatisticsRequest.openCachedArchiveById(PlayerEnergyBolt.field_ib, param0 ^ -14283);
          }
          ArchiveIndex.field_c = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (ArchiveIndex.field_c == 11) {
          if (UiWidget.field_u != null && (!UiWidget.field_u.ensureIndexLoaded(param0 ^ 110) ||
            !UiWidget.field_u.tryLoadAllGroups(25057))) {
            PacketAndLoadingSupport.setLoadingStatus(ExplosionEffect.formatArchiveLoadStatus(UiWidget.field_u, DelayedServerPacket.field_s, -12, CheckboxRenderer.field_k), 10265, 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            ArchiveIndex.field_c = 12;
            DiskCacheWorker.field_d = true;
          }
        }
        if (ArchiveIndex.field_c == 12 &&
          !DiskCacheWorker.field_d) {
          ArchiveIndex.field_c = 13;
        }
        if (ArchiveIndex.field_c == 13) {
          var3Lifetime2 = 1;
          if (null != ReflectionCheckRequest.field_n) {
            stackIn_131_0 = (!ReflectionCheckRequest.field_n.pollRequiredArchives(-1)) ? 0 : 1;
            var3Lifetime2 = stackIn_131_0;
            PacketAndLoadingSupport.setLoadingStatus(ReflectionCheckRequest.field_n.field_e, 10265, ReflectionCheckRequest.field_n.field_g);
          }
          if (var3Lifetime2 != 0) {
            ArchiveIndex.field_c = 20;
          }
        }
        if (!param1 &&
          OverlayStateSupport.field_a) {
          CheckboxWidget.detachCanvasInputListeners(AccountFormAndClientSupport.field_b, 100);
          this.recreateGameCanvas(122);
          OverlayStateSupport.attachCanvasInputListeners(AccountFormAndClientSupport.field_b, (byte) -102);
        }
        if (AwtRasterBuffer.field_a[8]) {
          ProxySocketConnector.flushReflectionCheckReplies(false);
        }
    }

    final void startWithDefaultHeight(int param0, String param1, int param2) {
        try {
          this.readAppletParameters(param2, 480, param1, (byte) -83, param0);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "i.NA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void dispatchCommonPacket(int param0) {
        int stackIn_28_0 = 0;
        boolean stackIn_29_1 = false;
        int var2;
        IncomingChatMessage var3;
        int var4;
        var4 = Confined.field_J ? 1 : 0;
        var2 = Confined.field_F;
        if (64 > var2 &&
          AwtRasterBuffer.field_a[var2]) {
          if (var2 == 0) {
            return;
          }
          regionExit1: {
            switch (var2) {
              case 2:
                ServerResponseHandlers.handleHighscoreResponsePacket(-10964);
                break;
              case 3:
                ServerResponseHandlers.handleProgressRecordResponse((byte) 105);
                break;
              case 4:
                NineSliceFrame.handleIntegerRequestResponse((byte) 54);
                break;
              case 5:
                DropTargetWidgetContainer.handleBytePayloadResponse(0);
                break;
              case 7:
                this.readSessionCookieUpdate(31819);
                break;
              case 16:
                SliderRenderer.readLocalDisplayNamePacket(-22889);
                break;
              default:
                if (var2 != 11 &&
                  var2 != 12) {
                  switch (var2) {
                    case 13:
                      PacketBuffer.handleContactListUpdate((byte) -52);
                      break regionExit1;
                    case 17:
                      this.handleOpenBrowserPagePacket(false);
                      break regionExit1;
                    case 18:
                      ProgressSubmissionRequest.consumeProgressResponseByte(-52);
                      break regionExit1;
                    default:
                      ShockwaveBlast.reportClientError("MGS1: " + AccountDiagnosticsAndInterfaceResources.formatIncomingPacketDiagnostics(10), true, (Throwable) null);
                      ProjectedBeam.closeAccountConnection(124);
                      break regionExit1;
                  }
                }
                stackIn_28_0 = 1;
                stackIn_29_1 = (var2 == 12);
                var3 = EnemyEnergyBolt.readIncomingChatMessage(stackIn_28_0, stackIn_29_1);
                TunnelCamera.addChatMessageIfNew(false, var3);
                break;
              case 8:
                CheckboxRenderer.decodeAndQueueReflectionCheck(AccountDialogState.field_d, -85, QuickChatParameterType.field_c, EncodedNameLoginCredentials.field_i);
                break;
              case 6:
                MatchStatisticsRequest.handleMatchStatisticsResponse(0);
                break;
              case 1:
                CachedTextureProvider.consumeFourWordAccountReply(-251);
                break;
            }
          }
          if (param0 < 97) {
            field_w = 72;
          }
          return;
        }
        ShockwaveBlast.reportClientError("MGS2: " + AccountDiagnosticsAndInterfaceResources.formatIncomingPacketDiagnostics(10), true, (Throwable) null);
        ProjectedBeam.closeAccountConnection(118);
    }

    private final void initializePacketLengths(int param0) {
        StripedProgressWidget.field_M[9] = -1;
        StripedProgressWidget.field_M[13] = -1;
        StripedProgressWidget.field_M[7] = -1;
        StripedProgressWidget.field_M[17] = -1;
        StripedProgressWidget.field_M[6] = -2;
        StripedProgressWidget.field_M[12] = -1;
        StripedProgressWidget.field_M[2] = -2;
        StripedProgressWidget.field_M[10] = -1;
        StripedProgressWidget.field_M[8] = -2;
        StripedProgressWidget.field_M[11] = -1;
        StripedProgressWidget.field_M[5] = -1;
        StripedProgressWidget.field_M[4] = -1;
        StripedProgressWidget.field_M[16] = param0;
        StripedProgressWidget.field_M[3] = -1;
        StripedProgressWidget.field_M[18] = 1;
        StripedProgressWidget.field_M[1] = 16;
    }

    private final void enablePacketHandler(int param0) {
        AwtRasterBuffer.field_a[param0] = true;
    }

    private final void readAppletParameters(int param0, int param1, String param2, byte param3, int param4) {
        boolean stackIn_10_1 = false;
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
            if (!this.allowAppletStartup(true)) {
              return;
            }
            this.field_y = this.getCodeBase().getHost();
            if (param3 > -16) {
              return;
            }
            var6 = this.field_y.toLowerCase();
            stackIn_10_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_v = stackIn_10_1;
            this.field_A = Integer.parseInt(this.getParameter("gameport1"));
            this.field_B = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_n = Integer.parseInt(var7);
            }
            this.field_C = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_s = Long.parseLong(this.getParameter("instanceid"));
            this.field_x = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_z = Integer.parseInt(var8);
            }
            if (this.field_z >= 5) {
              this.field_z = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_t = Integer.parseInt(var9);
            }
            AccountRequestState.field_g = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(param1, this.field_C, param0, 69, param4, 32, param2);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            ShockwaveBlast.reportClientError((String) null, true, (Throwable) ((Object) var6_ref));
            this.showErrorPage("crash", false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_25_0 = var6_ref2;
          stackIn_25_1 = new StringBuilder().append("i.CA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void configureOptionalPacketHandlers(boolean param0, byte param1, boolean param2, boolean param3, boolean param4) {
        this.enableDefaultPacketHandlers(false, true);
        if (param1 != 111) {
          NetworkGameClient.clearAppletSharedReferences((byte) -64);
        }
        if (param0) {
          this.enablePacketOne((byte) -106);
        }
        if (param4) {
          this.enablePacketHandler(2);
        }
        if (param2) {
          this.enablePacketFour(20129);
        }
        if (param3) {
          this.enablePacketFive((byte) -35);
        }
    }

    public static void clearAppletSharedReferences(byte param0) {
        field_u = null;
        field_q = null;
        if (param0 <= 24) {
          NetworkGameClient.normalizeAccountNameCharacter('￁', (byte) 35);
        }
        field_r = null;
    }

    final void initializeFramework(byte param0, int param1, int param2, int param3, boolean param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        if (param0 != 19) {
          NetworkGameClient.clearAppletSharedReferences((byte) -65);
        }
        DelayedServerPacket.field_m = this.field_z;
        WhirlpoolHasher.selectLocalizedLoadingText(30177, DelayedServerPacket.field_m);
        DisplayMode.initializeGameConnectionState(this.field_C, this.field_y, 5000, DelayedServerPacket.field_m, param0 + 9718, this.field_x, AccountDialogState.field_d, this.field_n, param4, this.field_s, this.field_A, this.field_B, param1, 5000);
        ArchiveStartupSupport.initializeArchiveServices(this.field_A, this.field_n, 24774, this.field_B, DelayedServerPacket.field_m, this.field_C, AccountDialogState.field_d, this.field_y, param1);
        ProjectileRay.initializePunctuationKeyMappings(-66);
        PacketAndLoadingSupport.field_c = ValidationStatusIcon.createMouseWheelInput((byte) 110);
        OverlayStateSupport.attachCanvasInputListeners(AccountFormAndClientSupport.field_b, (byte) -118);
        TunnelMesh.field_z = param7;
        ProgressMarkerRequest.field_n = param6;
        LoginPacketMethod.field_h = param5;
        CanvasHostSupport.field_e = param3;
        PlayerEnergyBolt.field_ib = param2;
        this.initializePacketLengths(-1);
        WidgetStyleProperties.runWidgetStyleCleanupHook(-117);
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 != 30116) {
          this.enablePacketHandler(13);
        }
        return this.processAccountUiActions(true, param0, (byte) -127);
    }

    private final void readSessionCookieUpdate(int param0) {
        if (param0 != 31819) {
          return;
        }
        String var2 = BrowserRedirectPacketReader.readBrowserRedirectTarget(true);
        FullscreenNoticeType.writeAppletSessionCookie(EmailLoginCredentials.getActiveApplet(false), var2, -77);
    }

    final static char normalizeAccountNameCharacter(char param0, byte param1) {
        int var2;
        int var3;
        var3 = Confined.field_J ? 1 : 0;
        if (param1 > -7) {
          return '\020';
        }
        var2 = param0;
        if (32 == var2) {
          return '_';
        }
        if (var2 == 160) {
          return '_';
        }
        if (var2 == 95) {
          return '_';
        }
        if (45 == var2) {
          return '_';
        }
        if (var2 != 91) {
          if (var2 == 93) {
            return param0;
          }
          if (var2 != 35) {
            if (var2 != 224 &&
              var2 != 225) {
              if (var2 == 226) {
                return 'a';
              }
              if (var2 == 228) {
                return 'a';
              }
              if (227 == var2) {
                return 'a';
              }
              if (var2 != 192) {
                if (var2 == 193) {
                  return 'a';
                }
                if (194 != var2) {
                  if (var2 == 196) {
                    return 'a';
                  }
                  if (var2 != 195) {
                    if (var2 != 232) {
                      if (var2 == 233) {
                        return 'e';
                      }
                      if (var2 == 234) {
                        return 'e';
                      }
                      if (var2 == 235) {
                        return 'e';
                      }
                      if (var2 != 200 &&
                        var2 != 201) {
                        if (var2 == 202) {
                          return 'e';
                        }
                        if (var2 != 203) {
                          if (237 == var2) {
                            return 'i';
                          }
                          if (238 != var2) {
                            if (var2 == 239) {
                              return 'i';
                            }
                            if (var2 == 205) {
                              return 'i';
                            }
                            if (var2 != 206 &&
                              207 != var2) {
                              if (var2 != 242) {
                                if (243 == var2) {
                                  return 'o';
                                }
                                if (var2 == 244) {
                                  return 'o';
                                }
                                if (var2 == 246) {
                                  return 'o';
                                }
                                if (var2 != 245 &&
                                  var2 != 210) {
                                  if (var2 == 211) {
                                    return 'o';
                                  }
                                  if (212 == var2) {
                                    return 'o';
                                  }
                                  if (var2 == 214) {
                                    return 'o';
                                  }
                                  if (var2 == 213) {
                                    return 'o';
                                  }
                                  if (249 != var2) {
                                    if (var2 == 250) {
                                      return 'u';
                                    }
                                    if (var2 != 251 &&
                                      252 != var2 &&
                                      var2 != 217 &&
                                      218 != var2 &&
                                      var2 != 219 &&
                                      var2 != 220) {
                                      if (231 != var2 &&
                                        var2 != 199) {
                                        if (var2 != 255 &&
                                          376 != var2) {
                                          if (241 != var2 &&
                                            var2 != 209) {
                                            if (var2 != 223) {
                                              return Character.toLowerCase(param0);
                                            }
                                            return 'b';
                                          }
                                          return 'n';
                                        }
                                        return 'y';
                                      }
                                      return 'c';
                                    }
                                  }
                                  return 'u';
                                }
                              }
                              return 'o';
                            }
                          }
                          return 'i';
                        }
                      }
                    }
                    return 'e';
                  }
                }
              }
            }
            return 'a';
          }
        }
        return param0;
    }

    private final int processAccountUiActions(boolean param0, boolean param1, byte param2) {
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
          var8 = Confined.field_J ? 1 : 0;
          var4 = MatchStatisticsRequest.pollAccountDialogAction(param1, (byte) -111, DelayedServerPacket.field_m, ExpandingPulseProjectile.field_cb);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (1 == var4) {
            var5_int = DropTargetWidgetContainer.pollAccountDetailsValidation(ArchiveAndAccountStartup.getAccountNameRequestValue((byte) -115), ServerResponseHandlers.getAccountIdentifierRequestValue(97), (byte) -87);
            if (-1 != var5_int) {
              GameCanvas.handleAccountNameResponse(PasswordValidator.field_k, true, TextLayout.field_g, var5_int);
              PasswordValidator.field_k = null;
              TextLayout.field_g = null;
            }
            var11 = PlayerShip.consumeLoginResponseFlag((byte) 118);
            if (var11 != null) {
              AccountNameAndFrameSupport.completeEmailAvailabilityQuery(-72, var11.booleanValue());
            }
          }
          if (2 == var4) {
            var5_intLifetime1 = EnemyFighter.pollAccountCreation(RankingAndClientResources.getAccountServiceIdentifier(16), this.field_t, 28406, AccountNameAndFrameSupport.getAccountNameText(1), EmailValidationError.getAccountCreationPreferenceFlag(8), ViewportSizingController.getActiveLoginName(22), UnderlinedLinkRenderer.getAccountCreationAge(-1));
            if (var5_intLifetime1 != -1) {
              RasterStateSnapshot.publishAccountCreationResult(false, var5_intLifetime1, PasswordValidator.field_k, TextLayout.field_g);
              PasswordValidator.field_k = null;
              TextLayout.field_g = null;
            }
          }
          if (3 == var4) {
            if (AnimationLoadingAndConnectionState.field_c != -1 &&
              AnimationLoadingAndConnectionState.field_c != 0) {
              AnimationLoadingAndConnectionState.field_c = -1;
              StartupAssetAndAccountSupport.resetArchiveConnectionCounters((byte) -26);
            }
            if (!param0) {
              var5_intLifetime2 = DynamicLight.pollLoginExchange(false, this.field_v, ViewportSizingController.getActiveLoginName(-123), this.field_t, RankingAndClientResources.getAccountServiceIdentifier(16), (byte) -89);
              if (-1 != var5_intLifetime2) {
                if (var5_intLifetime2 != 0) {
                  HuffmanDecoder.handleGameLoginResult(var5_intLifetime2, (byte) -1, PasswordValidator.field_k);
                  PasswordValidator.field_k = null;
                } else {
                  field_p = DequeCursor.field_d;
                  WingPod.handleConnectionProgressNotice(-31574);
                  WhirlpoolHasher.field_j = false;
                  IntrusiveNode.field_e = 10;
                }
              }
            } else {
              AnimatedStoryPanel.field_l = false;
            }
          }
          if (var4 == 4) {
            if (!ArchiveLoadingStateAndAssets.field_d) {
              WhirlpoolHasher.field_j = true;
              IntrusiveNode.field_e = 10;
            } else {
              BytePayloadReadRequest.clearSessionAndReloadApplet(EmailLoginCredentials.getActiveApplet(false), (byte) 11);
            }
          }
          if (param2 >= -76) {
            NetworkGameClient.normalizeAccountNameCharacter('ﾵ', (byte) -116);
          }
          if (var4 == 5) {
            DialogMessagePane.openQuitPage(false, EmailLoginCredentials.getActiveApplet(false));
          }
          if (var4 == 6 &&
            ByteStorage.field_g) {
            IntrusiveNode.field_e = 10;
          }
          if (var4 == 7) {
            FullscreenNoticeType.openServerListPage(EmailLoginCredentials.getActiveApplet(false), true);
          }
          if (var4 == 8) {
            BytePayloadReadRequest.clearSessionAndReloadApplet(EmailLoginCredentials.getActiveApplet(false), (byte) 11);
          }
          if (9 == var4) {
            BytePayloadReadRequest.openSupportPage(-59, EmailLoginCredentials.getActiveApplet(false));
          }
          if (var4 == 10) {
            CursorNodeHashTable.field_a.writeCipheredByte(true, 17);
          }
          if (var4 == 11) {
            AlphaWidgetContainer.reloadAppletPage((byte) 102, EmailLoginCredentials.getActiveApplet(false));
          }
          if (var4 == 12) {
            DialWidgetRenderer.openAppletRelativePage(EmailLoginCredentials.getActiveApplet(false), 104, FullscreenNoticeType.getPendingAccountPageTarget((byte) -102));
          }
          if (var4 == 13) {
            try {
              if (KeyboardIdleAndMenuResources.field_e == null) {
                KeyboardIdleAndMenuResources.field_e = new AsyncUrlDownload(AccountDialogState.field_d, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (KeyboardIdleAndMenuResources.field_e.pollDownloadCompletion(1)) {
                var12 = KeyboardIdleAndMenuResources.field_e.getDownloadedPacket(-4);
                if (var12 == null) {
                  var9 = (String) null;
                  ArchiveProvider.ignoreCountryListResponse(13, (String) null);
                } else {
                  var7 = ProjectileRay.decodeCp1252String(var12.payload, var12.position, 0, 0);
                  ArchiveProvider.ignoreCountryListResponse(13, var7);
                }
                KeyboardIdleAndMenuResources.field_e = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              ShockwaveBlast.reportClientError("S1", true, (Throwable) ((Object) var5));
              var10 = (String) null;
              ArchiveProvider.ignoreCountryListResponse(13, (String) null);
              KeyboardIdleAndMenuResources.field_e = null;
            }
          }
          if (var4 == 15) {
            IntrusiveNode.field_e = 10;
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

    private final void handleOpenBrowserPagePacket(boolean param0) {
        int var2 = QuickChatParameterType.field_c.readUnsignedByte(32);
        int var3 = (var2 & 1) != 0 ? 1 : 0;
        int var4 = EncodedNameLoginCredentials.field_i - 1;
        byte[] var5 = new byte[var4];
        QuickChatParameterType.field_c.readCipheredBytes(var5, 0, var4, 0);
        AsyncUrlDownload.openExternalUrl(var3 != 0, EmailValidationError.decodeCp1252Bytes(0, var5), EmailLoginCredentials.getActiveApplet(param0), (byte) 73);
    }

    private final void enableDefaultPacketHandlers(boolean param0, boolean param1) {
        AwtRasterBuffer.field_a[8] = param0;
        AwtRasterBuffer.field_a[0] = param1;
        AwtRasterBuffer.field_a[16] = true;
        AwtRasterBuffer.field_a[18] = true;
        AwtRasterBuffer.field_a[17] = true;
        AwtRasterBuffer.field_a[7] = true;
        AwtRasterBuffer.field_a[3] = true;
    }

    protected NetworkGameClient() {
    }

    static {
        field_w = 0;
        field_q = new AccountConnectionPhase();
    }
}
