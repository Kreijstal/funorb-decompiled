/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameAppletShell {
    private int field_F;
    static LoginIdentifierKind field_t;
    private int field_E;
    private int field_y;
    private int field_s;
    private boolean field_q;
    private boolean field_r;
    private int field_D;
    private int field_u;
    String field_w;
    private long field_z;
    static QuickChatParameterType field_H;
    static String field_C;
    static int[] field_v;
    static float loadingPercent;
    static int field_x;
    private boolean field_A;
    static int field_B;

    private final int processAccountUiActions(int param0, boolean param1, boolean param2) {
        try {
          int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
          int var4 = AccountDialogInputState.pollAccountDialogResult(AccountInputAndTooltipState.field_e, (byte) 72, param1, ClientInputSnapshot.field_e);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            int var5_int = ReflectionCheckRequest.pollAccountDetailsValidation(OpenGlPbuffer.snapshotLoginIdentifier((byte) -46), (byte) 127, LegacyOpenGlTexture1D.createActiveLoginLookupValue(123));
            if (-1 != var5_int) {
              OpenGlPbuffer.completeAccountCreation(param0 + 115, HardwareRenderSprite.field_m, var5_int, OpenGlWaterReflectionEffect.field_j);
              HardwareRenderSprite.field_m = null;
              OpenGlWaterReflectionEffect.field_j = null;
            }
            Boolean var11 = NetworkGameClient.takeAccountResult(122);
            if (var11 != null) {
              SmokeParticle.completeEmailAvailabilityCheck((byte) 77, var11.booleanValue());
            }
          }
          if (var4 == 2) {
            int var5_intLifetime1 = RendererStateSnapshot.pollAccountCreation(BufferElementType.getCurrentLoginIdentifier(4), param0 ^ 11, this.field_E, LoginIdentifierAndAudioState.getCurrentLoginEmailAddress(true), LoginPanel.shouldSendAccountEmailUpdates(-3), ClientWidgetTheme.getLoginPassword(-25752), FixedPointOrientationSupport.getRegistrationAge(false));
            if (-1 != var5_intLifetime1) {
              TextLayout.publishAccountCreationResult(OpenGlWaterReflectionEffect.field_j, var5_intLifetime1, HardwareRenderSprite.field_m, param0 + 26318);
              OpenGlWaterReflectionEffect.field_j = null;
              HardwareRenderSprite.field_m = null;
            }
          }
          if (var4 == 3) {
            if (-1 != RenderEffect.field_a &&
              0 != RenderEffect.field_a) {
              RenderEffect.field_a = -1;
              OpenGlFramebuffer.resetArchiveConnectionErrors(104);
            }
            if (param2) {
              BitmapFontMetrics.field_f = false;
            } else {
              int var5_intLifetime2 = ValidationStatusIcon.pollLoginHandshake(this.field_E, BufferElementType.getCurrentLoginIdentifier(4), 0, this.field_r, ClientWidgetTheme.getLoginPassword(-25752), false);
              if (var5_intLifetime2 != -1) {
                if (0 != var5_intLifetime2) {
                  DebouncedFieldValidator.handleLoginResponseCode(param0 ^ 118, var5_intLifetime2, HardwareRenderSprite.field_m);
                  HardwareRenderSprite.field_m = null;
                } else {
                  CipherPacketBuffer.field_o = OpenGlTextureCombineMode.field_b;
                  MusicPatchPcmStream.showConnectionProgressResult(param0 ^ 9);
                  SoundCache.field_d = 10;
                  QuickChatParameterTypes.field_b = false;
                }
              }
            }
          }
          if (4 == var4) {
            if (!ClientTimingAndSocketCleanupState.field_h) {
              SoundCache.field_d = 10;
              QuickChatParameterTypes.field_b = true;
            } else {
              BufferElementType.clearSessionAndReloadApplet(true, EditableTextField.getActiveApplet(117));
            }
          }
          if (var4 == 5) {
            AppletSessionCookieAndExit.openQuitPage((byte) -96, EditableTextField.getActiveApplet(119));
          }
          if (6 == var4 &&
            ConfirmPasswordLabelState.field_a) {
            SoundCache.field_d = 10;
          }
          if (var4 == 7) {
            HardwareMeshRenderer.openServerListPage(EditableTextField.getActiveApplet(param0 + 117), (byte) -104);
          }
          if (var4 == param0) {
            BufferElementType.clearSessionAndReloadApplet(true, EditableTextField.getActiveApplet(param0 ^ 114));
          }
          if (var4 == 9) {
            SoftwareFramebuffer.openSupportWebsite(61, EditableTextField.getActiveApplet(param0 + 119));
          }
          if (var4 == 10) {
            LegacyOpenGlCubeTexture.outgoingPacket.writeCipheredOpcode(100, 17);
          }
          if (var4 == 11) {
            DialogMessagePane.reloadAppletPage((byte) 124, EditableTextField.getActiveApplet(107));
          }
          if (var4 == 12) {
            LayeredWidgetStyle.openAppletRelativePage((byte) 103, ValidationStatusWidget.getPendingPolicyPagePath(-1903710079), EditableTextField.getActiveApplet(107));
          }
          if (var4 == 13) {
            try {
              if (null == ReflectionAndCountryListState.field_a) {
                ReflectionAndCountryListState.field_a = new JaggrabDownloader(AccountValidationOutcome.field_b, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (ReflectionAndCountryListState.field_a.pollDownloadCompletion((byte) 118)) {
                PacketBuffer var12 = ReflectionAndCountryListState.field_a.getDownloadedResponse(true);
                if (var12 != null) {
                  String var7 = SocketArchiveNetworkClient.decodeCp1252String(65, var12.position, 0, var12.payload);
                  FloatFramebufferEffect.ignoreCountryListResponse((byte) -121, var7);
                } else {
                  String var9 = (String) null;
                  FloatFramebufferEffect.ignoreCountryListResponse((byte) -117, (String) null);
                }
                ReflectionAndCountryListState.field_a = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              Throwable decompiledCaughtException = decompiledCaughtParameter0;
              Exception var5 = (Exception) (Object) decompiledCaughtException;
              ClientErrorAndReconnectState.reportClientException("S1", (byte) -52, (Throwable) ((Object) var5));
              String var10 = (String) null;
              FloatFramebufferEffect.ignoreCountryListResponse((byte) -112, (String) null);
              ReflectionAndCountryListState.field_a = null;
            }
          }
          if (15 == var4) {
            SoundCache.field_d = 10;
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

    final void startWithDefaultSize(byte param0, String param1, int param2) {
        try {
          this.readAppletParameters(640, true, param1, param2, 480);
          if (param0 != -60) {
            this.field_z = -63L;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ct.JA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private final void readSessionCookieUpdate(byte param0) {
        String var2 = PackedVertexAttributeLayout.readIncomingPacketText(111);
        AppletSessionCookieAndExit.writeAppletSessionCookie(var2, (byte) -108, EditableTextField.getActiveApplet(108));
        int var3 = 64 % ((56 - param0) / 61);
    }

    final void updateLoginFlow(int param0) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param0 != 4) {
          return;
        }
        if (QuickChatPhraseDefinition.hasReachedGameplayState((byte) 32)) {
          int stackIn_4_1 = 8;
          boolean stackIn_5_2 = (null != CheckboxPainter.field_a);
          int discarded$1 = this.processAccountUiActions(stackIn_4_1, stackIn_5_2, false);
        } else if (SectorCacheStore.field_c >= 10) {
          if (!LogoIntroAndResourceState.hasFinishedLogoIntro((byte) -5)) {
            HardwareRenderSprite.advanceStartupLogoFrame(param0 - 3);
          } else if (SoundCache.field_d == 0) {
            int discarded$0 = this.processAccountUiActions(8, false, false);
          } else {
            EndGameCaptionState.pollAndDiscardAccountDialogResult(AccountInputAndTooltipState.field_e, false);
          }
        }
    }

    private final void readAppletParameters(int param0, boolean param1, String param2, int param3, int param4) {
        String stackIn_24_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            if (!this.allowAppletStartup(param1)) {
              return;
            }
            this.field_w = this.getCodeBase().getHost();
            String var6 = this.field_w.toLowerCase();
            boolean stackIn_7_1 = (var6.equals("jagex.com")) || (var6.endsWith(".jagex.com"));
            this.field_r = stackIn_7_1;
            this.field_y = Integer.parseInt(this.getParameter("gameport1"));
            this.field_F = Integer.parseInt(this.getParameter("gameport2"));
            String var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_s = Integer.parseInt(var7);
            }
            this.field_u = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_z = Long.parseLong(this.getParameter("instanceid"));
            this.field_A = this.getParameter("member").equals("yes");
            String var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_D = Integer.parseInt(var8);
            }
            if (this.field_D >= 5) {
              this.field_D = 0;
            }
            String var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_E = Integer.parseInt(var9);
            }
            SimpleDisplayAndRendererFeatureState.field_b = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(param0, 0, param3, param2, this.field_u, param4, 32);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            Exception var6_ref = (Exception) (Object) decompiledCaughtException;
            String var10 = (String) null;
            ClientErrorAndReconnectState.reportClientException((String) null, (byte) -52, (Throwable) ((Object) var6_ref));
            this.showErrorPage(-107, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          RuntimeException var6_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          RuntimeException stackIn_23_0 = var6_ref2;
          StringBuilder stackIn_23_1 = new StringBuilder().append("ct.K(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void initializePacketLengths(int param0) {
        PointerListenerState.field_d[12] = -1;
        PointerListenerState.field_d[13] = -1;
        PointerListenerState.field_d[5] = -1;
        PointerListenerState.field_d[18] = 1;
        PointerListenerState.field_d[8] = -2;
        PointerListenerState.field_d[4] = -1;
        PointerListenerState.field_d[11] = -1;
        PointerListenerState.field_d[16] = -1;
        PointerListenerState.field_d[17] = -1;
        PointerListenerState.field_d[3] = -1;
        PointerListenerState.field_d[10] = -1;
        PointerListenerState.field_d[7] = -1;
        PointerListenerState.field_d[6] = -2;
        PointerListenerState.field_d[2] = -2;
        PointerListenerState.field_d[1] = 16;
        PointerListenerState.field_d[9] = param0;
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 > -21) {
          this.enableDefaultPacketHandlers(20, true);
        }
        return this.processAccountUiActions(8, param0, true);
    }

    final int reconnectAndResendRequests(int param0) {
        int var2 = this.attemptReconnect(-76);
        if (param0 != 16637) {
          return -117;
        }
        if (var2 == 0 ||
          1 == var2) {
          if (PasswordValidator.field_e[1]) {
            OpenGlShaderProgram.resendQueuedRequests((byte) -117, 2);
          }
          if (PasswordValidator.field_e[2]) {
            PackedVertexAttributeLayout.resendPendingHighscores(3, 0);
          }
          if (PasswordValidator.field_e[3]) {
            AchievementsAndPreviousLabels.resendQueuedAchievementRequests(4, (byte) -39);
          }
          if (PasswordValidator.field_e[4]) {
            FramebufferEffect.resendQueuedProgressAndIndexRequests((byte) 123, 5);
          }
          if (PasswordValidator.field_e[5]) {
            FullscreenFocusNoticeAndAudioState.resendQueuedBinaryRequests(6, 2048);
          }
          if (PasswordValidator.field_e[6]) {
            RendererStateSnapshot.resendQueuedRankingQueries((byte) 84, 7);
          }
          if (PasswordValidator.field_e[8]) {
            TooltipTimingAndCalendarState.resetReflectionCheckQueue(-72);
          }
        }
        return var2;
    }

    private final void enablePacketOne(int param0) {
        int var2 = 98 % ((-68 - param0) / 54);
        PasswordValidator.field_e[1] = true;
    }

    private final void enablePacketFour(int param0) {
        int var2 = 39 % ((-37 - param0) / 63);
        PasswordValidator.field_e[4] = true;
    }

    private final void readServerUrlNavigationPacket(int param0) {
        int var2 = IntKeyLookup.incomingPacket.readUnsignedByte(-53);
        if (param0 > -75) {
          this.enablePacketOne(-11);
        }
        boolean var3 = ((var2 & 1) != 0);
        int var4 = -1 + ArchiveRequest.field_s;
        byte[] var5 = new byte[var4];
        IntKeyLookup.incomingPacket.readCipheredBytes(var5, var4, 0, false);
        ExternalUrlLauncher.openExternalUrl(UiWidget.decodeCp1252Bytes(0, var5), EditableTextField.getActiveApplet(125), 14301, (var3));
    }

    private final int attemptReconnect(int param0) {
        if (param0 >= -35) {
          this.readSessionCookieUpdate((byte) 71);
        }
        if (this.field_e) {
          return -1;
        }
        if (!ContentTransitionDialog.shouldAttemptGameReconnect(27711)) {
          return -1;
        }
        if (BitmapFontMetrics.field_f) {
          return -1;
        }
        int var2 = ValidationStatusIcon.pollLoginHandshake(this.field_E, BufferElementType.getCurrentLoginIdentifier(4), 0, this.field_r, ClientWidgetTheme.getLoginPassword(-25752), true);
        if (var2 == -1) {
          return -1;
        }
        if (var2 != 0 &&
          var2 != 1) {
          if (!ClientErrorAndReconnectState.field_a) {
            this.showErrorPage(-103, "reconnect");
          }
          OpenGlScrollingTextureEffect.startReconnectFlow((byte) 124);
          DebouncedFieldValidator.handleLoginResponseCode(-2, var2, HardwareRenderSprite.field_m);
          BitmapFontMetrics.field_f = true;
          UnderlinedActionTextPainter.field_b = MonotonicClientClock.correctedCurrentTimeMillis(-76) + 15000L;
          return var2;
        }
        if (SoundCache.field_d == 11 &&
          RenderEffect.field_a == 0) {
          MusicPatchPcmStream.showConnectionProgressResult(1);
        }
        return var2;
    }

    private final void enableDefaultPacketHandlers(int param0, boolean param1) {
        PasswordValidator.field_e[8] = param1;
        PasswordValidator.field_e[17] = true;
        PasswordValidator.field_e[0] = true;
        PasswordValidator.field_e[3] = true;
        PasswordValidator.field_e[18] = true;
        if (param0 == -16342) {
          PasswordValidator.field_e[16] = true;
          PasswordValidator.field_e[7] = true;
          return;
        }
    }

    private final void initializeFramework(int param0, boolean param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        if (param6 != 12) {
          this.pollAccountUiActions(false, -10);
        }
        ClientInputSnapshot.field_e = this.field_D;
        DefaultTextWidgetRenderer.selectLocalizedLoadingText(ClientInputSnapshot.field_e, (byte) -44);
        ClientConnectionAndThemeState.initializeGameConnectionState(-31808, this.field_z, this.field_w, 5000, this.field_F, param1, this.field_A, 5000, ClientInputSnapshot.field_e, this.field_s, this.field_y, this.field_u, AccountValidationOutcome.field_b, param2);
        OpenGlMaterialEffect.initializeArchiveNetwork(this.field_F, this.field_w, this.field_y, param2, (byte) -36, AccountValidationOutcome.field_b, ClientInputSnapshot.field_e, this.field_u, this.field_s);
        VertexDataBuffer.initializePunctuationKeyMappings(-128);
        SteeringMode.field_c = StrongCacheReference.createMouseWheelInput(param6 + 8180);
        LoginIdentifierInput.detachCanvasInputListeners(OpenGlFoamWaterReflectionEffect.field_f, 42);
        SocketArchiveNetworkClient.field_r = param0;
        QuickChatParameterTypes.field_a = param7;
        LegacyOpenGlTexture1D.field_m = param5;
        SoftCacheReference.field_q = param3;
        LogoIntroAndResourceState.field_e = param4;
        this.initializePacketLengths(-1);
        StrongCacheReference.initializeMouseWheelAdapterGuard(34);
    }

    private final static Boolean takeAccountResult(int param0) {
        Boolean var1 = StrongCacheReference.field_r;
        if (param0 < 109) {
          NetworkGameClient.takeAccountResult(-116);
        }
        StrongCacheReference.field_r = null;
        return var1;
    }

    final void serviceFramework(boolean param0, byte param1) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (OpenGlTurbulenceVolume.field_s != null) {
          if (CheckboxPainter.field_a == null) {
            java.awt.Container var6 = MenuScreen.getActiveCanvasHost((byte) 127);
            java.awt.Dimension var4 = var6.getSize();
            OpenGlTurbulenceVolume.field_s.setRequestedSize(0, var4.width, var4.height);
          }
          OpenGlTurbulenceVolume.field_s.updateViewport(59);
        }
        Vector2.applyQueuedKeyboardChanges(0);
        ClientInputSnapshot.snapshotClientInput(92);
        if (!OpenGlRendererNativeHeap.shouldShowClientLoadingView(true) &&
          SoundCache.field_d != 11) {
          SoftCacheReference.pollFullscreenDialogInput((byte) 125);
        }
        if (null != SteeringMode.field_c) {
          AccountInputAndTooltipState.field_e = SteeringMode.field_c.pollRotation(12);
        }
        if (FlightMusicTrackBank.isGameConnectionEstablished(-128)) {
          int var3 = SectorCacheStore.getFrameRateLimit(101) * 1200;
          if (this.field_q ||
            !(var3 >= ClientInputSnapshot.getKeyboardIdleTicks(0)) &&
            !(OpenGlIndexBuffer.getMouseIdleTicks((byte) -37) <= var3)) {
            this.field_q = false;
            ClientTimingAndSocketCleanupState.closeGameSocket(true);
            OpenGlScrollingTextureEffect.startReconnectFlow((byte) -110);
            DebouncedFieldValidator.handleLoginResponseCode(11, 2, CommonUiArchiveAndFontState.field_b);
            OpenGlUnlitMaterialEffect.checkGameConnectionStateGuard(34066);
            BitmapFontMetrics.field_f = true;
            UnderlinedActionTextPainter.field_b = 15000L + MonotonicClientClock.correctedCurrentTimeMillis(-105);
          }
        }
        if (RenderEffect.field_a == -1 ||
          RenderEffect.field_a == 0) {
          boolean stackIn_24_0 = !(RenderEffect.field_a != -1);
          boolean var3Lifetime1 = stackIn_24_0;
          RenderEffect.field_a = SoftwareFramebuffer.pollJs5Connection(0);
          if (var3Lifetime1 &&
            0 == RenderEffect.field_a &&
            SoundCache.field_d == 11 &&
            !ContentTransitionDialog.shouldAttemptGameReconnect(27711)) {
            MusicPatchPcmStream.showConnectionProgressResult(1);
          }
          if (RenderEffect.field_a != -1 &&
            RenderEffect.field_a != 0) {
            UnderlinedActionTextPainter.field_b = 15000L + MonotonicClientClock.correctedCurrentTimeMillis(-100);
          }
        }
        if (RenderEffect.field_a != -1 &&
          RenderEffect.field_a != 0) {
          if (SectorCacheStore.field_c >= 10) {
            if (SoundCache.field_d >= 10) {
              OpenGlScrollingTextureEffect.startReconnectFlow((byte) 122);
              if (RenderEffect.field_a == 3) {
                DebouncedFieldValidator.handleLoginResponseCode(122, 256, PasswordValidator.field_f);
              } else if (RenderEffect.field_a == 4) {
                DebouncedFieldValidator.handleLoginResponseCode(6, 256, LayeredWidgetStyle.field_n);
              } else if (RenderEffect.field_a == 2) {
                DebouncedFieldValidator.handleLoginResponseCode(116, 256, Bullet.field_k);
              } else if (RenderEffect.field_a == 5) {
                DebouncedFieldValidator.handleLoginResponseCode(-102, 5, ClientUpdateNoticeState.field_b);
              } else {
                DebouncedFieldValidator.handleLoginResponseCode(-71, 256, FixedFunctionOpenGlTexture.field_g);
              }
              BitmapFontMetrics.field_f = true;
            }
          } else if (RenderEffect.field_a == 3) {
            this.showErrorPage(-116, "js5crc");
          } else if (RenderEffect.field_a == 4) {
            this.showErrorPage(-109, "js5io");
          } else if (RenderEffect.field_a == 2) {
            this.showErrorPage(-109, "js5connect_full");
          } else if (RenderEffect.field_a != 5) {
            this.showErrorPage(-109, "js5connect");
          } else {
            this.showErrorPage(-109, "outofdate");
          }
        }
        if ((RenderEffect.field_a != -1 &&
          0 != RenderEffect.field_a ||
          ContentTransitionDialog.shouldAttemptGameReconnect(27711)) &&
          UnderlinedActionTextPainter.field_b <= MonotonicClientClock.correctedCurrentTimeMillis(-119)) {
          BitmapFontMetrics.field_f = false;
          if (RenderEffect.field_a != -1 &&
            0 != RenderEffect.field_a) {
            RenderEffect.field_a = -1;
            OpenGlFramebuffer.resetArchiveConnectionErrors(100);
          }
        }
        if (0 == RenderEffect.field_a &&
          !ContentTransitionDialog.shouldAttemptGameReconnect(27711)) {
          EmailValidationError.field_a = false;
        }
        if (param1 < 76) {
          return;
        }
        if (0 == SectorCacheStore.field_c &&
          FlightGameAndAccountPacketState.pollMasterArchiveIndex(127)) {
          SectorCacheStore.field_c = 1;
        }
        if (SectorCacheStore.field_c == 1) {
          if (ClientInputSnapshot.field_e != 0) {
            OpenGlAnimatedDepthTextureEffect.field_h = GrowableIntArray.openMasterIndexArchive(-86, LegacyOpenGlTexture1D.field_m);
          }
          CommonUiArchiveAndFontState.field_a = OpenGlWaterReflectionEffect.createStartupResourceArchive(false, 1, true, false, LogoIntroAndResourceState.field_e);
          CommonUiArchiveAndFullscreenState.field_b = OpenGlWaterReflectionEffect.createStartupResourceArchive(false, 1, true, false, QuickChatParameterTypes.field_a);
          HardwareUnlitEffect.field_f = OpenGlWaterReflectionEffect.createStartupResourceArchive(false, 1, true, false, SoftCacheReference.field_q);
          CachedArchiveProvider.sharedFontMetricsArchive = CommonUiArchiveAndFullscreenState.field_b;
          SectorCacheStore.field_c = 2;
          DraggableWidgetContainer.sharedSpriteArchive = CommonUiArchiveAndFontState.field_a;
        }
        if (SectorCacheStore.field_c == 2) {
          if (OpenGlAnimatedDepthTextureEffect.field_h != null &&
            OpenGlAnimatedDepthTextureEffect.field_h.ensureIndexLoaded((byte) 104)) {
            if (!OpenGlAnimatedDepthTextureEffect.field_h.hasGroupName("", 116)) {
              OpenGlAnimatedDepthTextureEffect.field_h = null;
            } else if (OpenGlAnimatedDepthTextureEffect.field_h.tryLoadGroupByName("", -14012)) {
              MidiNoteMask.loadSharedInterfaceText((byte) -125, OpenGlAnimatedDepthTextureEffect.field_h);
              OpenGlAnimatedDepthTextureEffect.field_h = null;
              ClientTimingAndSocketCleanupState.resetFrameTiming(62);
            }
          }
          if (null == OpenGlAnimatedDepthTextureEffect.field_h) {
            SectorCacheStore.field_c = 3;
          }
        }
        if (3 == SectorCacheStore.field_c &&
          CommonUiReadiness.areStartupUiAssetsReady(CommonUiArchiveAndFullscreenState.field_b, HardwareUnlitEffect.field_f, CommonUiArchiveAndFontState.field_a, false) &&
          BufferedRandomAccessFile.tryLoadAllArchiveGroups((byte) 15, HardwareUnlitEffect.field_f)) {
          ArchiveIndex.clearStartupArtworkReferences(true);
          OpenGlClientVertexSource.checkClientServiceInitializationGuard(5665);
          ConfirmPasswordLabelState.field_a = false;
          AccountRequestState.loadingMessage = AccountNameAvailabilityValidator.field_e;
          OpenGlVertexBuffer.initializeAccountUiResources(false, CommonUiArchiveAndFullscreenState.field_b, CommonUiArchiveAndFontState.field_a, ClientTimingAndSocketCleanupState.field_h, HardwareUnlitEffect.field_f);
          if (OpenGlCubeTexture.field_i ||
            CachedArchiveProvider.field_k != null) {
            boolean stackIn_100_0 = !(OpenGlCubeTexture.field_i);
            String stackIn_102_1 = CachedArchiveProvider.field_k;
            boolean stackIn_103_2 = !(OpenGlCubeTexture.field_i);
            HardwareCubeTextureProvider.showLoginDialog(stackIn_100_0, stackIn_102_1, stackIn_103_2, (byte) -61);
          }
          if (SimpleDisplayAndRendererFeatureState.field_b) {
            FixedPointOrientationSupport.showLoadingPanel(109);
          }
          if (FixedFunctionOpenGlTexture.field_h == null) {
            FixedFunctionOpenGlTexture.field_h = RasterBuffer.getPcmMixer((byte) -101);
            TextLineMetrics.field_c = OpenGlFoamWaterReflectionEffect.getStartupAudioBufferMillis(15);
          }
          VertexDataBuffer.initializeStartupLogoResources(TextLineMetrics.field_c, 37, FixedFunctionOpenGlTexture.field_h, HardwareUnlitEffect.field_f);
          CommonUiArchiveAndFontState.field_a = null;
          CommonUiArchiveAndFullscreenState.field_b = null;
          HardwareUnlitEffect.field_f = null;
          WhirlpoolHasher.checkAppletUsernameParameter((java.applet.Applet) (this), 17337);
          ClientTimingAndSocketCleanupState.resetFrameTiming(67);
          SectorCacheStore.field_c = 10;
        }
        if (SectorCacheStore.field_c == 10) {
          if (ClientInputSnapshot.field_e != 0) {
            LoginCredentials.field_a = GrowableIntArray.openMasterIndexArchive(-92, SocketArchiveNetworkClient.field_r);
          }
          SectorCacheStore.field_c = 11;
        }
        if (SectorCacheStore.field_c == 11) {
          if (null != LoginCredentials.field_a && (!LoginCredentials.field_a.ensureIndexLoaded((byte) -88) ||
            !LoginCredentials.field_a.tryLoadAllGroups(0))) {
            PasswordValidator.setLoadingProgress(-82, 0.0f, Vector2.formatArchiveLoadingProgress(MusicAndSampleBankState.field_b, ModalDialog.field_w, LoginCredentials.field_a, 50));
            boolean decompiledFrameRemainder0 = false;
          }
          else {
            SectorCacheStore.field_c = 12;
            DialogMessagePane.field_t = true;
          }
        }
        if (SectorCacheStore.field_c == 12 &&
          !DialogMessagePane.field_t) {
          SectorCacheStore.field_c = 13;
        }
        if (SectorCacheStore.field_c == 13) {
          boolean var3Lifetime2 = true;
          if (null != DraggableWidgetContainer.field_y) {
            boolean stackIn_134_0 = !(!DraggableWidgetContainer.field_y.pollArchiveRequirements(-18738));
            var3Lifetime2 = stackIn_134_0;
            PasswordValidator.setLoadingProgress(-59, DraggableWidgetContainer.field_y.field_d, DraggableWidgetContainer.field_y.field_j);
          }
          if (var3Lifetime2) {
            SectorCacheStore.field_c = 20;
          }
        }
        if (!param0 &&
          TextureProviderBase.field_c) {
          CanvasListenerRegistration.attachCanvasInputListeners(OpenGlFoamWaterReflectionEffect.field_f, -69);
          this.replaceAppletCanvas(-14829);
          LoginIdentifierInput.detachCanvasInputListeners(OpenGlFoamWaterReflectionEffect.field_f, 37);
        }
        if (PasswordValidator.field_e[8]) {
          GzipInflater.flushReflectionCheckReplies(-114);
        }
    }

    final void initializeClientFramework(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this.initializeFramework(param4, false, param2, param3, param6, param5, param0 + 25, param1);
        if (param0 != -13) {
          this.readSessionCookieUpdate((byte) -88);
        }
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    private final void enablePacketTwo(byte param0) {
        if (param0 != 56) {
          this.field_D = -65;
        }
        PasswordValidator.field_e[2] = true;
    }

    final void configureOptionalPacketHandlers(byte param0, boolean param1, boolean param2, boolean param3, boolean param4) {
        this.enableDefaultPacketHandlers(param0 - 16404, false);
        if (param3) {
          this.enablePacketOne(param0 - 41);
        }
        if (param2) {
          this.enablePacketTwo((byte) 56);
        }
        if (param4) {
          this.enablePacketFour(67);
        }
        if (param1) {
          this.enablePacketFive(-11);
        }
        if (param0 != 62) {
          this.field_z = -91L;
        }
    }

    final void dispatchCommonPacket(byte param0) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        int var2 = TooltipTimingAndCalendarState.field_b;
        int var3 = -90 / ((param0 + 27) / 61);
        if (var2 < 64 &&
          PasswordValidator.field_e[var2]) {
          if (var2 == 0) {
            return;
          }
          if (var2 == 1) {
            ImageProducerCanvasImageBuffer.completeQueuedValueRequest(113);
          } else if (2 == var2) {
            LoginPanel.decodeHighscoreResponse((byte) 116);
          } else if (var2 == 3) {
            InstrumentEnvelope.readQueuedValueArrayResponse(120);
          } else if (var2 == 4) {
            DialogFontAndRenderState.readIndexedQueryResponse((byte) -26);
          } else if (var2 == 5) {
            MouseInputHandler.readBinaryPayloadResponse((byte) 126);
          } else if (var2 == 6) {
            LoginIdentifierKind.readRankingResponse(4);
          } else if (7 == var2) {
            this.readSessionCookieUpdate((byte) -94);
          } else if (var2 == 8) {
            HardwareTextureFallbackEffect.decodeAndQueueReflectionCheck(ArchiveRequest.field_s, IntKeyLookup.incomingPacket, false, AccountValidationOutcome.field_b);
          } else if (var2 == 16) {
            GameAppletShell.readLocalDisplayNamePacket(true);
          } else {
            if (var2 != 11 &&
              12 != var2) {
              if (13 == var2) {
                ContactUpdatesAndLoginState.handleContactListUpdate(-86);
                return;
              }
              if (17 == var2) {
                this.readServerUrlNavigationPacket(-105);
                return;
              }
              if (var2 == 18) {
                SingleChildWidgetContainer.readSessionFlagResetPacket(0);
                return;
              }
              ClientErrorAndReconnectState.reportClientException("MGS1: " + CipherPacketBuffer.describeIncomingPacket((byte) 65), (byte) -52, (Throwable) null);
              ClientTimingAndSocketCleanupState.closeGameSocket(true);
              return;
            }
            boolean stackIn_25_0 = (12 == var2);
            SavedGameEntry var4 = MusicPatchPcmStream.readRecentSessionRecord(stackIn_25_0, 1);
            RasterBuffer.addRecentSessionIfAbsent(0, var4);
          }
          return;
        }
        ClientErrorAndReconnectState.reportClientException("MGS2: " + CipherPacketBuffer.describeIncomingPacket((byte) 65), (byte) -52, (Throwable) null);
        ClientTimingAndSocketCleanupState.closeGameSocket(true);
    }

    public static void clearStaticReferences(int param0) {
        field_H = null;
        if (param0 != -12516) {
          field_t = (LoginIdentifierKind) null;
        }
        field_v = null;
        field_C = null;
        field_t = null;
    }

    private final void enablePacketFive(int param0) {
        if (param0 != -11) {
          int discarded$0 = this.attemptReconnect(-15);
        }
        PasswordValidator.field_e[5] = true;
    }

    protected NetworkGameClient() {
    }

    static {
        field_t = new LoginIdentifierKind("");
        field_H = new QuickChatParameterType(13, 0, 1, 0);
        field_B = 250;
        field_C = "Music: ";
    }
}
