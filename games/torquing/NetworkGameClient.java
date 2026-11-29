/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameApplet {
    private int field_k;
    private int field_r;
    private boolean field_o;
    private boolean field_n;
    private long field_s;
    private int field_q;
    private int field_p;
    private int field_l;
    String field_i;
    private int field_m;
    private boolean field_j;

    final void initializeClientServices(int param0, int param1, boolean param2, int param3, int param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        if (param3 >= -24) {
          return;
        }
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        ImageProducerRasterBuffer.field_i = this.field_k;
        AccountNameAvailabilityValidator.setStartupLocaleText((byte) 52, ImageProducerRasterBuffer.field_i);
        GameConnectionSetup.initializeGameConnectionState(this.field_l, this.field_o, this.field_i, param0, ImageProducerRasterBuffer.field_i, 5000, this.field_r, ArchiveRequest.field_u, param2, this.field_p, 0, this.field_s, 5000, this.field_m);
        ByteArrayPoolSupport.initializeArchiveNetwork(-1, ImageProducerRasterBuffer.field_i, this.field_r, this.field_m, ArchiveRequest.field_u, this.field_l, this.field_i, this.field_p, param0);
        VoronoiTextureOperation.initializePunctuationKeyMappings(-125);
        SlopeMagnitudeTextureOperation.field_u = ResourceArchive.createMouseWheelInput(26);
        Bzip2State.detachCanvasInputListeners(QuickChatParameterKind.field_d, (byte) -125);
        HashNoiseTextureOperation.field_w = param6;
        TooltipPanel.field_p = param1;
        TextFieldValidator.field_k = param5;
        FullscreenExitSupport.field_b = param4;
        MonochromeRowCache.field_g = param7;
        this.initializePacketLengths(11);
        SliderScaleRenderer.resetGameFeatureFlags(-117);
    }

    private final static void consumeKeyboardQueue(int param0) {
        Object var1 = null;
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = Torquing.field_u;
        try {
          var1 = FrameTimer.field_b;
          synchronized (var1) {
            IntrusiveNode.field_g = WhirlpoolHasher.field_d;
            ConstantColorTextureOperation.field_w = ConstantColorTextureOperation.field_w + 1;
            if (0 > MandelbrotTextureOperation.field_y) {
              for (var2 = 0; var2 < 112; var2++) {
                FullscreenStatusDialog.field_P[var2] = false;
              }
              MandelbrotTextureOperation.field_y = NoisePermutationEntry.field_w;
            } else {
              while (NoisePermutationEntry.field_w != MandelbrotTextureOperation.field_y) {
                var2 = BufferedSocket.field_i[NoisePermutationEntry.field_w];
                NoisePermutationEntry.field_w = 127 & NoisePermutationEntry.field_w + 1;
                if (var2 >= 0) {
                  FullscreenStatusDialog.field_P[var2] = true;
                  continue;
                }
                FullscreenStatusDialog.field_P[~var2] = false;
              }
            }
            WhirlpoolHasher.field_d = IsaacCipher.field_d;
          }
          if (param0 > -26) {
            NetworkGameClient.consumeKeyboardQueue(67);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1_ref), "tg.R(" + param0 + ')');
        }
    }

    final void updateClientServices(byte param0, boolean param1) {
        int stackIn_22_0 = 0;
        boolean stackIn_100_0 = false;
        String stackIn_102_1 = null;
        boolean stackIn_103_2 = false;
        int stackIn_133_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = Torquing.field_u;
        if (AccountRegistrationPanel.field_D != null) {
          if (TranslucentSpriteLayer.field_i == null) {
            var6 = AppletHostSupport.getActiveCanvasHost(20);
            var4 = var6.getSize();
            AccountRegistrationPanel.field_D.setRequestedSize(var4.width, false, var4.height);
          }
          AccountRegistrationPanel.field_D.updateViewport((byte) -110);
        }
        NetworkGameClient.consumeKeyboardQueue(param0 ^ -104);
        ProxySocketConnector.snapshotPointerInput(24417);
        if (!DisplayMode.shouldShowStartupLoadingView(param0 ^ -24) &&
          11 != CachedTextureProvider.field_i) {
          AccountNameCharacterRules.pollLoadingDialogInput((byte) 75);
        }
        if (SlopeMagnitudeTextureOperation.field_u != null) {
          AccountIdentifierState.field_g = SlopeMagnitudeTextureOperation.field_u.pollRotation(0);
        }
        if (PacketReceiveState.isGameSessionConnected(16158)) {
          var3 = NoisePermutationEntry.getTargetFramesPerSecond((byte) 57) * 1200;
          if (this.field_n ||
            !(var3 >= QuickChatParameterKind.getKeyboardIdleTicks(124)) &&
            !(var3 >= NetworkArchiveRequest.getPointerIdleTicks((byte) -97))) {
            this.field_n = false;
            TrackerModuleArchiveAccess.closeAccountSocket(true);
            InteractiveWidget.enterReconnectLoginStage(-101);
            DialogHostState.showAccountDialogResult(2, QuickChatPhraseCache.field_b, 2);
            FullscreenFocusCanvas.onReconnectStarted(false);
            RgbSpriteFrameLoader.field_a = true;
            DualLinkNode.field_k = ClientClock.correctedCurrentTimeMillis(-1) + 15000L;
          }
        }
        if (DraggableWidgetContainer.field_J == -1 ||
          DraggableWidgetContainer.field_J == 0) {
          stackIn_22_0 = (DraggableWidgetContainer.field_J != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_22_0;
          DraggableWidgetContainer.field_J = TextureMetadata.pollArchiveServices(0);
          if (var3Lifetime1 != 0 &&
            0 == DraggableWidgetContainer.field_J &&
            CachedTextureProvider.field_i == 11 &&
            !ClientRasterState.shouldPollDisconnectedDialog((byte) 38)) {
            TriangleContactSupport.finishAccountDialog((byte) -72);
          }
          if (DraggableWidgetContainer.field_J != -1 &&
            DraggableWidgetContainer.field_J != 0) {
            DualLinkNode.field_k = ClientClock.correctedCurrentTimeMillis(-1) + 15000L;
          }
        }
        if (DraggableWidgetContainer.field_J != -1 &&
          0 != DraggableWidgetContainer.field_J) {
          if (HashNoiseTextureOperation.field_x < 10) {
            if (DraggableWidgetContainer.field_J == 3) {
              this.showErrorPage(10, "js5crc");
            } else {
              if (DraggableWidgetContainer.field_J == 4) {
                this.showErrorPage(param0 - 13, "js5io");
              } else {
                if (2 != DraggableWidgetContainer.field_J) {
                  if (DraggableWidgetContainer.field_J != 5) {
                    this.showErrorPage(10, "js5connect");
                  } else {
                    this.showErrorPage(10, "outofdate");
                  }
                } else {
                  this.showErrorPage(10, "js5connect_full");
                }
              }
            }
          } else {
            if (CachedTextureProvider.field_i >= 10) {
              InteractiveWidget.enterReconnectLoginStage(param0 ^ -107);
              if (DraggableWidgetContainer.field_J != 3) {
                if (DraggableWidgetContainer.field_J == 4) {
                  DialogHostState.showAccountDialogResult(256, AccountDialogResources.field_a, 2);
                } else {
                  if (DraggableWidgetContainer.field_J == 2) {
                    DialogHostState.showAccountDialogResult(256, AccountNameCharacterRules.field_b, param0 - 21);
                  } else {
                    if (DraggableWidgetContainer.field_J != 5) {
                      DialogHostState.showAccountDialogResult(256, MenuTransitionSupport.field_b, 2);
                    } else {
                      DialogHostState.showAccountDialogResult(5, UsernameLoginCredentials.field_d, 2);
                    }
                  }
                }
              } else {
                DialogHostState.showAccountDialogResult(256, HighscoreTableRequest.field_r, param0 ^ 21);
              }
              RgbSpriteFrameLoader.field_a = true;
            }
          }
        }
        if ((-1 != DraggableWidgetContainer.field_J &&
          DraggableWidgetContainer.field_J != 0 ||
          ClientRasterState.shouldPollDisconnectedDialog((byte) 38)) &&
          DualLinkNode.field_k <= ClientClock.correctedCurrentTimeMillis(-1)) {
          RgbSpriteFrameLoader.field_a = false;
          if (DraggableWidgetContainer.field_J != -1 &&
            DraggableWidgetContainer.field_J != 0) {
            DraggableWidgetContainer.field_J = -1;
            FootballSkinMesh.resetArchiveConnectionErrors((byte) 106);
          }
        }
        if (DraggableWidgetContainer.field_J == 0 &&
          !ClientRasterState.shouldPollDisconnectedDialog((byte) 38)) {
          MenuScreen.field_g = false;
        }
        if (HashNoiseTextureOperation.field_x == 0 &&
          FloatingLevelText.pollArchiveMasterIndex(-80)) {
          HashNoiseTextureOperation.field_x = 1;
        }
        if (1 == HashNoiseTextureOperation.field_x) {
          if (ImageProducerRasterBuffer.field_i != 0) {
            UnderlinedTextRenderer.field_f = PlayerBall.openIndexedResourceArchive(-27646, HashNoiseTextureOperation.field_w);
          }
          AppletHostSupport.field_a = WavePatternTextureOperation.openClientResourceArchive(true, 1, (byte) -125, MonochromeRowCache.field_g, false);
          CrossGradientTextureOperation.field_v = WavePatternTextureOperation.openClientResourceArchive(true, 1, (byte) -84, FullscreenExitSupport.field_b, false);
          DottedFocusRenderer.field_a = WavePatternTextureOperation.openClientResourceArchive(true, 1, (byte) -65, TextFieldValidator.field_k, false);
          UsernameLoginCredentials.field_b = CrossGradientTextureOperation.field_v;
          ArchiveLoadStage.field_d = AppletHostSupport.field_a;
          HashNoiseTextureOperation.field_x = 2;
        }
        if (HashNoiseTextureOperation.field_x == 2) {
          if (null != UnderlinedTextRenderer.field_f &&
            UnderlinedTextRenderer.field_f.ensureIndexLoaded(-12749)) {
            if (!UnderlinedTextRenderer.field_f.hasGroupName((byte) -58, "")) {
              UnderlinedTextRenderer.field_f = null;
            } else {
              if (UnderlinedTextRenderer.field_f.tryLoadGroupByName(true, "")) {
                SocketJs5Transport.loadSharedInterfaceText(7, UnderlinedTextRenderer.field_f);
                UnderlinedTextRenderer.field_f = null;
                LruNodeCache.resetFrameTimingHistory(param0 ^ 6648);
              }
            }
          }
          if (null == UnderlinedTextRenderer.field_f) {
            HashNoiseTextureOperation.field_x = 3;
          }
        }
        if (HashNoiseTextureOperation.field_x == 3 &&
          SpriteSampleTextureOperation.areStartupUiAssetsReady((byte) 54, AppletHostSupport.field_a, DottedFocusRenderer.field_a, CrossGradientTextureOperation.field_v) &&
          ArchiveConnectionSupport.isArchiveFullyAvailable(true, DottedFocusRenderer.field_a)) {
          TextureSampleOperation.clearStartupFontAndImageReferences(-8431868);
          ClientRasterState.buildDisconnectedGameHelpText(true);
          OutlinedBitmapFontFactory.field_b = MenuScreenState.field_e;
          RasterStateSupport.field_c = false;
          ArchiveIndex.initializeAccountInterface(SocketConnector.field_b, AppletHostSupport.field_a, 0, DottedFocusRenderer.field_a, CrossGradientTextureOperation.field_v);
          if (AccountNameCharacterRules.field_a ||
            null != MenuScreenState.field_c) {
            stackIn_100_0 = !(AccountNameCharacterRules.field_a);
            stackIn_102_1 = MenuScreenState.field_c;
            stackIn_103_2 = !(AccountNameCharacterRules.field_a);
            IntHashTable.showLoginForm(stackIn_100_0, stackIn_102_1, stackIn_103_2, param0 ^ 4818);
          }
          if (LongArrayPoolEntry.field_n) {
            LevelEntity.closeValidationAndSetDialogMode((byte) 90);
          }
          if (DottedFocusRenderer.field_d == null) {
            DottedFocusRenderer.field_d = RandomBlockTextureOperation.getStartupPcmMixer(true);
            StandardContentDialog.field_Z = MenuScreenInitializer.getStartupLogoDelayMillis(24852);
          }
          LogoIntroResources.initializeLogoIntro(StandardContentDialog.field_Z, false, DottedFocusRenderer.field_d, DottedFocusRenderer.field_a);
          CrossGradientTextureOperation.field_v = null;
          DottedFocusRenderer.field_a = null;
          AppletHostSupport.field_a = null;
          HuffmanDecoder.checkAppletUsernameParameter((java.applet.Applet) (this), 0);
          LruNodeCache.resetFrameTimingHistory(6639);
          HashNoiseTextureOperation.field_x = 10;
        }
        if (HashNoiseTextureOperation.field_x == 10) {
          if (0 != ImageProducerRasterBuffer.field_i) {
            RandomLineTextureOperation.field_z = PlayerBall.openIndexedResourceArchive(-27646, TooltipPanel.field_p);
          }
          HashNoiseTextureOperation.field_x = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (HashNoiseTextureOperation.field_x == 11) {
          if (null != RandomLineTextureOperation.field_z && (!RandomLineTextureOperation.field_z.ensureIndexLoaded(-12749) ||
            !RandomLineTextureOperation.field_z.tryLoadAllGroups(-19375))) {
            IsaacPacketBuffer.setStartupProgress(0.0f, -84, AccountNameAvailabilityValidator.formatArchiveLoadingProgress(Torquing.field_w, RandomLineTextureOperation.field_z, DelegatingCanvas.field_b, (byte) 78));
            decompiledFrameRemainder0 = false;
          }
          else {
            HashNoiseTextureOperation.field_x = 12;
            InheritedWidgetStyle.field_F = true;
          }
        }
        if (HashNoiseTextureOperation.field_x == 12 &&
          !InheritedWidgetStyle.field_F) {
          HashNoiseTextureOperation.field_x = 13;
        }
        if (HashNoiseTextureOperation.field_x == 13) {
          var3Lifetime2 = 1;
          if (null != ClippedEllipseRasterizer.field_c) {
            stackIn_133_0 = (!ClippedEllipseRasterizer.field_c.pollArchiveLoadStages(param0 ^ 23)) ? 0 : 1;
            var3Lifetime2 = stackIn_133_0;
            IsaacPacketBuffer.setStartupProgress(ClippedEllipseRasterizer.field_c.field_l, 75, ClippedEllipseRasterizer.field_c.field_h);
          }
          if (var3Lifetime2 != 0) {
            HashNoiseTextureOperation.field_x = 20;
          }
        }
        if (!param1 &&
          HashNoiseTextureOperation.field_v) {
          SpriteSheetDecoder.detachCanvasInputHandlers(-101, QuickChatParameterKind.field_d);
          this.rebuildGameCanvas(false);
          Bzip2State.detachCanvasInputListeners(QuickChatParameterKind.field_d, (byte) -118);
        }
        if (FullscreenNoticeType.field_d[8]) {
          ScaledVectorShape.queueReflectionCheckReplies(8);
        }
        if (param0 != 23) {
          this.field_k = 113;
        }
    }

    private final void initializePacketLengths(int param0) {
        ArchiveRequest.field_s[6] = -2;
        ArchiveRequest.field_s[7] = -1;
        ArchiveRequest.field_s[17] = -1;
        ArchiveRequest.field_s[4] = -1;
        ArchiveRequest.field_s[16] = -1;
        ArchiveRequest.field_s[2] = -2;
        ArchiveRequest.field_s[8] = -2;
        ArchiveRequest.field_s[13] = -1;
        ArchiveRequest.field_s[1] = 16;
        ArchiveRequest.field_s[3] = -1;
        ArchiveRequest.field_s[10] = -1;
        ArchiveRequest.field_s[param0] = -1;
        ArchiveRequest.field_s[5] = -1;
        ArchiveRequest.field_s[12] = -1;
        ArchiveRequest.field_s[9] = -1;
        ArchiveRequest.field_s[18] = 1;
    }

    private final void readSessionCookieUpdate(byte param0) {
        String var2 = ContactCandidateSupport.readPendingBrowserUrl(124);
        ContactCandidateSupport.writeAppletSessionCookie(var2, true, AppletContextSupport.getCurrentApplet(param0 - 81));
        if (param0 != 90) {
          this.openUrlFromInboundPacket(30);
        }
    }

    private final void enablePacketOne(int param0) {
        FullscreenNoticeType.field_d[1] = true;
        if (param0 != 0) {
          String var3 = (String) null;
          this.startAppletClient(43, (String) null, -13);
        }
    }

    final void dispatchCommonPacket(byte param0) {
        int stackIn_29_0 = 0;
        boolean stackIn_30_1 = false;
        int var2;
        int var3;
        ChatMessage var4;
        int var5;
        var5 = Torquing.field_u;
        var2 = AchievementUnlockState.field_e;
        var3 = -51 / ((param0 - 4) / 53);
        if (64 > var2 &&
          FullscreenNoticeType.field_d[var2]) {
          if (var2 == 0) {
            return;
          }
          if (1 != var2) {
            if (2 == var2) {
              AccountNameAvailabilityValidator.readHighscoreTableResponse(-30593);
            } else {
              if (3 == var2) {
                ClientMusicState.readAchievementResponse(27912);
              } else {
                if (var2 == 4) {
                  NormalMapTextureOperation.readLevelProgressResponse(99);
                } else {
                  if (var2 != 5) {
                    if (6 != var2) {
                      if (var2 != 7) {
                        if (var2 == 8) {
                          AchievementStateRequest.decodeReflectionCheckRequest(ArchiveRequest.field_u, PacketReceiveState.field_a, ScaledVectorShape.field_d, (byte) -126);
                        } else {
                          if (var2 == 16) {
                            TriangleShadowMask.readAndNormalizeAccountName(1);
                          } else {
                            if (11 != var2 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                DialWidgetRenderer.readContactRosterUpdate((byte) 123);
                                return;
                              }
                              if (var2 == 17) {
                                this.openUrlFromInboundPacket(1);
                                return;
                              }
                              if (18 == var2) {
                                UrlRequest.readAccountStatusNotice((byte) 60);
                                return;
                              }
                              ArchiveClientState.reportClientError("MGS1: " + ArchiveSource.formatInboundPacketDiagnostics(-1), (Throwable) null, -9958);
                              TrackerModuleArchiveAccess.closeAccountSocket(true);
                              return;
                            }
                            stackIn_29_0 = -11936;
                            stackIn_30_1 = (var2 == 12);
                            var4 = MeshDataBase.readChatMessage(stackIn_29_0, stackIn_30_1);
                            ClientException.appendUniqueChatMessage(false, var4);
                          }
                        }
                      } else {
                        this.readSessionCookieUpdate((byte) 90);
                      }
                    } else {
                      StrongCacheEntry.readRankingResponse((byte) 50);
                    }
                  } else {
                    PasswordValidator.readGameServiceResponse(10078);
                  }
                }
              }
            }
          } else {
            TooltipPanel.readArchiveFileKeyResponse(-109);
          }
          return;
        }
        ArchiveClientState.reportClientError("MGS2: " + ArchiveSource.formatInboundPacketDiagnostics(-1), (Throwable) null, -9958);
        TrackerModuleArchiveAccess.closeAccountSocket(true);
    }

    private final void enablePacketTwo(int param0) {
        FullscreenNoticeType.field_d[2] = true;
        if (param0 != 24500) {
          this.pollAccountUiActions(false, 7);
        }
    }

    private final void enableDefaultPacketHandlers(boolean param0, byte param1) {
        FullscreenNoticeType.field_d[7] = true;
        FullscreenNoticeType.field_d[16] = true;
        if (param1 > -90) {
          return;
        }
        FullscreenNoticeType.field_d[8] = param0;
        FullscreenNoticeType.field_d[17] = true;
        FullscreenNoticeType.field_d[0] = true;
        FullscreenNoticeType.field_d[18] = true;
        FullscreenNoticeType.field_d[3] = true;
    }

    final int reconnectAndResendRequests(int param0) {
        int var2;
        int var3;
        var2 = -125 / ((param0 - 70) / 47);
        var3 = this.pollLoginConnection(-93);
        if (0 == var3 ||
          1 == var3) {
          if (FullscreenNoticeType.field_d[1]) {
            StripedProgressWidget.resendArchiveFileKeyRequests(2, -8190);
          }
          if (FullscreenNoticeType.field_d[2]) {
            HighscoreRetrySupport.resendHighscoreRequests((byte) -45, 3);
          }
          if (FullscreenNoticeType.field_d[3]) {
            DirectByteStorage.resendPendingAchievementRequests(4, 0);
          }
          if (FullscreenNoticeType.field_d[4]) {
            ClientClock.resendLevelProgressRequests((byte) -128, 5);
          }
          if (FullscreenNoticeType.field_d[5]) {
            DropTargetWidgetContainer.resendPendingGameServiceRequests(true, 6);
          }
          if (FullscreenNoticeType.field_d[6]) {
            AchievementUnlockState.resendRankingRequests(7, -21386);
          }
          if (FullscreenNoticeType.field_d[8]) {
            MeshSlotEffect.resetMouseInputQueue(112);
          }
        }
        return var3;
    }

    private final void openUrlFromInboundPacket(int param0) {
        int var2 = ScaledVectorShape.field_d.readUnsignedByte((byte) -101);
        int var3 = (param0 & var2) != 0 ? 1 : 0;
        int var4 = -1 + PacketReceiveState.field_a;
        byte[] var5 = new byte[var4];
        ScaledVectorShape.field_d.readCipheredBytes(0, param0 + 7, var5, var4);
        ClippedEllipseRasterizer.openExternalUrl(var3 != 0, SecondaryNodeDeque.decodeCp1252(var5, false), AppletContextSupport.getCurrentApplet(9), 3);
    }

    private final void enablePacketFive(byte param0) {
        if (param0 != 84) {
          this.field_l = -57;
        }
        FullscreenNoticeType.field_d[5] = true;
    }

    final void startAppletClient(int param0, String param1, int param2) {
        try {
          this.readAppletConfigurationAndStart((byte) 88, param0, 480, 640, param1);
          int var4_int = 56 % ((28 - param2) / 53);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "tg.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 > -85) {
          this.enablePacketHandler(93);
        }
        return this.processAccountUiActions(param0, true, true);
    }

    private final int pollLoginConnection(int param0) {
        if (this.field_e) {
          return -1;
        }
        if (!ClientRasterState.shouldPollDisconnectedDialog((byte) 38)) {
          return -1;
        }
        if (param0 > -68) {
          return 107;
        }
        if (RgbSpriteFrameLoader.field_a) {
          return -1;
        }
        int var2 = IntHashTable.pollGameLogin(DialogMessagePane.getAccountPassword(17543), AccountRegistrationPanel.getLoginIdentifierText(20), (byte) 27, true, this.field_j, this.field_q);
        if (var2 == -1) {
          return -1;
        }
        if (var2 == 0 ||
          var2 == 1) {
          if (CachedTextureProvider.field_i == 11 &&
            DraggableWidgetContainer.field_J == 0) {
            TriangleContactSupport.finishAccountDialog((byte) -95);
          }
          return var2;
        }
        if (!TorquingTextResources.field_c) {
          this.showErrorPage(10, "reconnect");
        }
        InteractiveWidget.enterReconnectLoginStage(-128);
        DialogHostState.showAccountDialogResult(var2, ColorToGrayscaleTextureOperation.field_u, 2);
        RgbSpriteFrameLoader.field_a = true;
        DualLinkNode.field_k = 15000L + ClientClock.correctedCurrentTimeMillis(-1);
        return var2;
    }

    private final void enablePacketHandler(int param0) {
        FullscreenNoticeType.field_d[param0] = true;
    }

    final void updateLoginFlow(int param0) {
        int discarded$4 = 0;
        int discarded$5 = 0;
        int var3;
        boolean stackIn_11_1 = false;
        var3 = Torquing.field_u;
        if (ResourceArchive.isClientStartupReady(true)) {
          stackIn_11_1 = (TranslucentSpriteLayer.field_i != null);
          discarded$4 = this.processAccountUiActions(stackIn_11_1, false, true);
        } else {
          if (HashNoiseTextureOperation.field_x >= 10) {
            if (ColorToGrayscaleTextureOperation.hasStartupLogoFinished(-115)) {
              if (CachedTextureProvider.field_i != 0) {
                RandomAccessCacheFile.pumpAccountDialogInput(-16513, AccountIdentifierState.field_g);
              } else {
                discarded$5 = this.processAccountUiActions(false, false, true);
              }
            } else {
              ArchiveConnectionSupport.advanceStartupLogoFrame((byte) -3);
            }
          }
        }
        if (param0 < 0) {
          this.field_j = false;
        }
    }

    final void configurePacketHandlers(boolean param0, boolean param1, boolean param2, boolean param3, boolean param4) {
        this.enableDefaultPacketHandlers(param4, (byte) -116);
        if (param3) {
          this.enablePacketOne(0);
        }
        if (param2) {
          this.enablePacketTwo(24500);
        }
        if (param0) {
          this.enablePacketHandler(4);
        }
        if (param1) {
          this.enablePacketFive((byte) 84);
        }
    }

    private final void readAppletConfigurationAndStart(byte param0, int param1, int param2, int param3, String param4) {
        boolean stackIn_9_1 = false;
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
          if (param0 < 80) {
            this.field_q = -47;
          }
          try {
            if (!this.allowAppletStartup(false)) {
              return;
            }
            this.field_i = this.getCodeBase().getHost();
            var6 = this.field_i.toLowerCase();
            stackIn_9_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_j = stackIn_9_1;
            this.field_p = Integer.parseInt(this.getParameter("gameport1"));
            this.field_m = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_l = Integer.parseInt(var7);
            }
            this.field_r = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_s = Long.parseLong(this.getParameter("instanceid"));
            this.field_o = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_k = Integer.parseInt(var8);
            }
            if (this.field_k >= 5) {
              this.field_k = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_q = Integer.parseInt(var9);
            }
            LongArrayPoolEntry.field_n = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(this.field_r, 121, param4, param2, param3, 32, param1);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            ArchiveClientState.reportClientError((String) null, (Throwable) ((Object) var6_ref), -9958);
            this.showErrorPage(10, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_24_0 = var6_ref2;
          stackIn_24_1 = new StringBuilder().append("tg.P(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    private final int processAccountUiActions(boolean param0, boolean param1, boolean param2) {
        try {
          boolean stackIn_6_0 = false;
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
          var8 = Torquing.field_u;
          var4 = IntHashTable.pollAccountAction(AccountIdentifierState.field_g, ImageProducerRasterBuffer.field_i, param0, 32);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            stackIn_6_0 = !param2;
            var5_int = TextLayout.pollAccountDetailsValidation(MandelbrotTextureOperation.getRegistrationLoginIdentifier(stackIn_6_0), (byte) 75, StripePatternTextureOperation.getRegistrationEmailIdentifier(-118));
            if (-1 != var5_int) {
              SlopeMagnitudeTextureOperation.handleNameAvailabilityResult(var5_int, Model.field_n, (byte) -94, ColorToGrayscaleTextureOperation.field_u);
              Model.field_n = null;
              ColorToGrayscaleTextureOperation.field_u = null;
            }
            var11 = ShapeRasterState.takeAccountResponseFlag(-112);
            if (var11 != null) {
              DirectionalLightingTextureOperation.applyAccountIdentifierResponseFlag(-2, var11.booleanValue());
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = TextureSampleOperation.pollNewAccountRegistration(ProceduralTextureGraph.getAccountCreationConsent(-19), -124, DialogMessagePane.getAccountPassword(17543), VertexMesh.getActiveAccountIdentifier((byte) -87), this.field_q, ChatFilterCounts.getAccountCreationAge(false), AccountRegistrationPanel.getLoginIdentifierText(20));
            if (var5_intLifetime1 != -1) {
              RgbSpriteFrameLoader.setAccountCreationResponse(-5006, ColorToGrayscaleTextureOperation.field_u, Model.field_n, var5_intLifetime1);
              ColorToGrayscaleTextureOperation.field_u = null;
              Model.field_n = null;
            }
          }
          if (3 == var4) {
            if (DraggableWidgetContainer.field_J != -1 &&
              0 != DraggableWidgetContainer.field_J) {
              DraggableWidgetContainer.field_J = -1;
              FootballSkinMesh.resetArchiveConnectionErrors((byte) 106);
            }
            if (!param1) {
              var5_intLifetime2 = IntHashTable.pollGameLogin(DialogMessagePane.getAccountPassword(17543), AccountRegistrationPanel.getLoginIdentifierText(20), (byte) 27, false, this.field_j, this.field_q);
              if (-1 != var5_intLifetime2) {
                if (var5_intLifetime2 != 0) {
                  DialogHostState.showAccountDialogResult(var5_intLifetime2, ColorToGrayscaleTextureOperation.field_u, 2);
                  ColorToGrayscaleTextureOperation.field_u = null;
                } else {
                  TextFieldValidator.field_f = ShapeRasterState.field_e;
                  TriangleContactSupport.finishAccountDialog((byte) -106);
                  DottedFocusRenderer.field_h = false;
                  CachedTextureProvider.field_i = 10;
                }
              }
            } else {
              RgbSpriteFrameLoader.field_a = false;
            }
          }
          if (var4 == 4) {
            if (!SocketConnector.field_b) {
              CachedTextureProvider.field_i = 10;
              DottedFocusRenderer.field_h = true;
            } else {
              LoginCredentials.clearSessionCookieAndReload(AppletContextSupport.getCurrentApplet(9), (byte) 108);
            }
          }
          if (var4 == 5) {
            LevelProgressRequestState.openQuitPage(AppletContextSupport.getCurrentApplet(9), -20);
          }
          if (var4 == 6 &&
            RasterStateSupport.field_c) {
            CachedTextureProvider.field_i = 10;
          }
          if (var4 == 7) {
            MonochromeRowCache.openServerListPage(AppletContextSupport.getCurrentApplet(9), -65);
          }
          if (!param2) {
            this.field_r = 12;
          }
          if (8 == var4) {
            LoginCredentials.clearSessionCookieAndReload(AppletContextSupport.getCurrentApplet(9), (byte) 108);
          }
          if (var4 == 9) {
            LevelRun.openSupportPage(AppletContextSupport.getCurrentApplet(9), (byte) -126);
          }
          if (var4 == 10) {
            OutgoingPacketState.field_d.writeCipheredOpcode(120, 17);
          }
          if (var4 == 11) {
            LoginCredentialKind.reloadAppletPage(25530, AppletContextSupport.getCurrentApplet(9));
          }
          if (12 == var4) {
            MouseInputHandler.openAppletRelativePage(0, IncomingPacketSupport.getRequestedPolicyPage(2048), AppletContextSupport.getCurrentApplet(9));
          }
          if (var4 == 13) {
            try {
              if (null == ValidationStatusIcon.field_G) {
                ValidationStatusIcon.field_G = new UrlRequest(ArchiveRequest.field_u, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (ValidationStatusIcon.field_G.pollDownloadCompletion(3)) {
                var12 = ValidationStatusIcon.field_G.getDownloadedResponse(true);
                if (var12 == null) {
                  var9 = (String) null;
                  WidgetContainer.handleCountryListResponse((String) null, (byte) -126);
                } else {
                  var7 = GameApplet.decodeCp1252String(var12.position, true, 0, var12.payload);
                  WidgetContainer.handleCountryListResponse(var7, (byte) -84);
                }
                ValidationStatusIcon.field_G = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              ArchiveClientState.reportClientError("S1", (Throwable) ((Object) var5), -9958);
              var10 = (String) null;
              WidgetContainer.handleCountryListResponse((String) null, (byte) -87);
              ValidationStatusIcon.field_G = null;
            }
          }
          if (var4 == 15) {
            CachedTextureProvider.field_i = 10;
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

    protected NetworkGameClient() {
    }

    static {
    }
}
