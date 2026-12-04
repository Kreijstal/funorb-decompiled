/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameAppletShell {
    static PlayerContextMenu field_u;
    private int field_t;
    private int field_l;
    private int field_m;
    private boolean field_s;
    private int field_p;
    private int field_k;
    private boolean field_n;
    private long field_w;
    static String field_q;
    private boolean field_o;
    private int field_v;
    String field_r;

    public static void clearStaticReferences(byte param0) {
        field_q = null;
        field_u = null;
        if (param0 <= 97) {
          field_u = (PlayerContextMenu) null;
        }
    }

    private final void readAppletParameters(int param0, int param1, int param2, int param3, String param4) {
        boolean stackIn_8_1 = false;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var6 = null;
        RuntimeException var6_ref = null;
        String var7 = null;
        String var8 = null;
        String var9 = null;
        String var10 = null;
        String var11 = null;
        String var12 = null;
        try {
          try {
            if (!this.allowAppletStartup((byte) 105)) {
              return;
            }
            this.field_r = this.getCodeBase().getHost();
            var12 = this.field_r.toLowerCase();
            stackIn_8_1 = (var12.equals("jagex.com")) || (var12.endsWith(".jagex.com"));
            this.field_o = stackIn_8_1;
            this.field_l = Integer.parseInt(this.getParameter("gameport1"));
            this.field_k = Integer.parseInt(this.getParameter("gameport2"));
            if (param3 != 11127) {
              var10 = (String) null;
              this.readAppletParameters(39, -37, -125, 68, (String) null);
            }
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_v = Integer.parseInt(var7);
            }
            this.field_t = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_w = Long.parseLong(this.getParameter("instanceid"));
            this.field_n = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_m = Integer.parseInt(var8);
            }
            if (this.field_m >= 5) {
              this.field_m = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_p = Integer.parseInt(var9);
            }
            TimedAreaAttackAnimation.field_s = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(param4, this.field_t, 32, (byte) -119, param0, param1, param2);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (Exception) (Object) decompiledCaughtException;
            var11 = (String) null;
            SpiltMilkEvent.reportClientError(1, (String) null, (Throwable) ((Object) var6));
            this.showErrorPage("crash", (byte) -48);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_25_0 = var6_ref;
          stackIn_25_1 = new StringBuilder().append("ms.MA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    private final int attemptReconnect(int param0) {
        int var2;
        String var3;
        if (this.field_g) {
          return -1;
        }
        if (param0 != 11) {
          var3 = (String) null;
          this.readAppletParameters(-35, 117, 41, -64, (String) null);
        }
        if (!FlirtAnimation.canPollAccountLoginFlow(11154)) {
          return -1;
        }
        if (ViewportSizingController.field_l) {
          return -1;
        }
        var2 = AccountLoginExchange.pollGameLoginHandshake(this.field_o, QuickChatPhraseArchive.getLoginPassword(true), 28, true, StatisticsBoundsAndArchiveErrors.getAccountCredentialIdentifier(true), this.field_p);
        if (var2 == -1) {
          return -1;
        }
        if (var2 == 0) {
          if (11 == DirectionalCreatureParticleBurst.field_j &&
            AttackUpAllAnimation.field_x == 0) {
            BacteriumVerticalStepAnimation.showAccountConnectionResult(118);
          }
        } else {
          if (1 == var2) {
            if (11 == DirectionalCreatureParticleBurst.field_j &&
              AttackUpAllAnimation.field_x == 0) {
              BacteriumVerticalStepAnimation.showAccountConnectionResult(118);
            }
          } else {
            if (!CreatureSpriteRenderer.field_f) {
              this.showErrorPage("reconnect", (byte) -48);
            }
            FirstBattleTutorialLesson.beginSessionRecovery(param0 ^ 1);
            EdgeCreatureDefeatChange.showAccountDialogResult(CreatureSpriteParticleEmitter.field_m, -11, var2);
            ViewportSizingController.field_l = true;
            StandardContentDialog.field_hb = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) + 15000L;
          }
        }
        return var2;
    }

    private final void enablePacketOne(byte param0) {
        if (param0 != 0) {
          this.pollAccountUiActions(true, -29);
        }
        SocketArchiveNetworkClient.field_p[1] = true;
    }

    final void serviceFramework(int param0, boolean param1) {
        int stackIn_24_0 = 0;
        int stackIn_103_0 = 0;
        boolean stackIn_104_1 = false;
        boolean stackIn_107_2 = false;
        int stackIn_140_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = BachelorFridge.field_y;
        if (null != CloseButtonSpriteState.field_l) {
          if (null == GameOptionValueList.field_c) {
            var6 = AppletContainerAndAudioProviderState.getActiveCanvasHost(-1334);
            var4 = var6.getSize();
            CloseButtonSpriteState.field_l.setRequestedSize(false, var4.width, var4.height);
          }
          CloseButtonSpriteState.field_l.updateViewport((byte) 106);
        }
        KeyboardSnapshotUpdater.updateKeyboardSnapshot(116);
        WidgetTheme.snapshotPointerInput((byte) 117);
        if (!LoginRetryGate.isLoginRetryDeferred(94) &&
          11 != DirectionalCreatureParticleBurst.field_j) {
          SpiltMilkEvent.refreshLobbyInterface(-1);
        }
        if (null != ByteArrayPoolSupport.field_c) {
          GameStartedAndIgnoreListState.field_a = ByteArrayPoolSupport.field_c.pollRotation((byte) -127);
        }
        if (BattleParticle.isLobbyConnectionReady(0)) {
          var3 = 1200 * RemoveDefeatedCreatureEffect.getTargetFrameRate(0);
          if (this.field_s ||
            !(GasCloudAnimation.getClientInputTick(30) <= var3) &&
            !(var3 >= FridgeCreature.getInputTickCount(-124))) {
            this.field_s = false;
            GameStartedAndIgnoreListState.closeAccountTransport((byte) -65);
            FirstBattleTutorialLesson.beginSessionRecovery(10);
            EdgeCreatureDefeatChange.showAccountDialogResult(RestoreBaseTileFlags.field_m, -11, 2);
            MusicPatch.checkStartupProgressGuard((byte) -69);
            ViewportSizingController.field_l = true;
            StandardContentDialog.field_hb = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) + 15000L;
          }
        }
        if (AttackUpAllAnimation.field_x == -1 ||
          0 == AttackUpAllAnimation.field_x) {
          stackIn_24_0 = (-1 != AttackUpAllAnimation.field_x) ? 0 : 1;
          var3Lifetime1 = stackIn_24_0;
          AttackUpAllAnimation.field_x = ArchiveClientPollState.pollArchiveConnection((byte) 72);
          if (var3Lifetime1 != 0 &&
            AttackUpAllAnimation.field_x == 0 &&
            DirectionalCreatureParticleBurst.field_j == 11 &&
            !FlirtAnimation.canPollAccountLoginFlow(11154)) {
            BacteriumVerticalStepAnimation.showAccountConnectionResult(121);
          }
          if (AttackUpAllAnimation.field_x != -1 &&
            AttackUpAllAnimation.field_x != 0) {
            StandardContentDialog.field_hb = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) + 15000L;
          }
        }
        if (-1 != AttackUpAllAnimation.field_x &&
          AttackUpAllAnimation.field_x != 0) {
          if (SuperSpeedAllEvent.field_r < 10) {
            if (AttackUpAllAnimation.field_x == 3) {
              this.showErrorPage("js5crc", (byte) -48);
            } else {
              if (AttackUpAllAnimation.field_x == 4) {
                this.showErrorPage("js5io", (byte) -48);
              } else {
                if (AttackUpAllAnimation.field_x == 2) {
                  this.showErrorPage("js5connect_full", (byte) -48);
                } else {
                  if (AttackUpAllAnimation.field_x != 5) {
                    this.showErrorPage("js5connect", (byte) -48);
                  } else {
                    this.showErrorPage("outofdate", (byte) -48);
                  }
                }
              }
            }
          } else {
            if (10 <= DirectionalCreatureParticleBurst.field_j) {
              FirstBattleTutorialLesson.beginSessionRecovery(10);
              if (3 != AttackUpAllAnimation.field_x) {
                if (AttackUpAllAnimation.field_x == 4) {
                  EdgeCreatureDefeatChange.showAccountDialogResult(PerlinNoiseOperator.field_u, -11, 256);
                } else {
                  if (AttackUpAllAnimation.field_x == 2) {
                    EdgeCreatureDefeatChange.showAccountDialogResult(OneEvent.field_r, -11, 256);
                  } else {
                    if (AttackUpAllAnimation.field_x != 5) {
                      EdgeCreatureDefeatChange.showAccountDialogResult(CreaturePartTransform.field_g, -11, 256);
                    } else {
                      EdgeCreatureDefeatChange.showAccountDialogResult(SocketArchiveNetworkClient.field_o, -11, 5);
                    }
                  }
                }
              } else {
                EdgeCreatureDefeatChange.showAccountDialogResult(TileFlameBorderAnimation.field_i, -11, 256);
              }
              ViewportSizingController.field_l = true;
            }
          }
        }
        if ((AttackUpAllAnimation.field_x != -1 &&
          AttackUpAllAnimation.field_x != 0 ||
          FlirtAnimation.canPollAccountLoginFlow(11154)) &&
          MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) >= StandardContentDialog.field_hb) {
          ViewportSizingController.field_l = false;
          if (-1 != AttackUpAllAnimation.field_x &&
            0 != AttackUpAllAnimation.field_x) {
            AttackUpAllAnimation.field_x = -1;
            StatisticsBoundsAndArchiveErrors.resetArchiveConnectionErrors(false);
          }
        }
        if (AttackUpAllAnimation.field_x == 0 &&
          !FlirtAnimation.canPollAccountLoginFlow(11154)) {
          QuickChatPhraseArchive.field_b = false;
        }
        if (SuperSpeedAllEvent.field_r == 0 &&
          UnratedGameLabelState.pollMasterArchiveIndex(109)) {
          SuperSpeedAllEvent.field_r = 1;
        }
        if (1 == SuperSpeedAllEvent.field_r) {
          if (0 != SetMoveSlotCooldownEffect.field_k) {
            DirectionalBattleParticle.field_s = StackedReportNoticeWidget.createStartupResourceArchive(68, OneAnimation.field_z);
          }
          Bzip2State.field_B = StatusEffectInfo.createClientResourceArchive(1, false, 0, true, OneEvent.field_q);
          AdvanceTimedTileStage.field_n = StatusEffectInfo.createClientResourceArchive(1, false, 0, true, SingleButtonNoticeDialog.field_j);
          FullscreenStatusDialog.field_T = StatusEffectInfo.createClientResourceArchive(1, false, 0, true, GzipDecompressor.field_d);
          SuperSpeedAllEvent.field_r = 2;
          ClamsSpecial.field_p = AdvanceTimedTileStage.field_n;
          ScavengerSpecial.field_p = Bzip2State.field_B;
        }
        if (SuperSpeedAllEvent.field_r == 2) {
          if (DirectionalBattleParticle.field_s != null &&
            DirectionalBattleParticle.field_s.ensureIndexLoaded(0)) {
            if (!DirectionalBattleParticle.field_s.hasGroupName("", false)) {
              DirectionalBattleParticle.field_s = null;
            } else {
              if (DirectionalBattleParticle.field_s.tryLoadGroupByName("", 20637)) {
                StickyEvent.loadSharedInterfaceText(false, DirectionalBattleParticle.field_s);
                DirectionalBattleParticle.field_s = null;
                TimedSpriteParticle.resetFrameTimingAndHistory(32);
              }
            }
          }
          if (DirectionalBattleParticle.field_s == null) {
            SuperSpeedAllEvent.field_r = 3;
          }
        }
        if (3 == SuperSpeedAllEvent.field_r &&
          StartupUiAndReportTextState.areStartupUiAssetsReady(AdvanceTimedTileStage.field_n, Bzip2State.field_B, FullscreenStatusDialog.field_T, 76) &&
          WidgetContainer.tryLoadAllArchiveGroups((byte) 89, FullscreenStatusDialog.field_T)) {
          MusicVolumeAndLocalizedStartupState.clearStartupTextReferences(48);
          DirectionalCreatureParticleSweep.checkClientStartupGuard(-124);
          ChangeHealthAndStatusEffect.field_i = false;
          MassPoisonSpecial.field_p = LobbyPlayerEntry.field_Ab;
          SauceOfFlameAnimation.initializeLobbyClientResources(PasswordSubstringAndLoginState.field_c, -12472, FullscreenStatusDialog.field_T, Bzip2State.field_B, AdvanceTimedTileStage.field_n);
          if (FloodSpecial.field_p ||
            RisingTileIconEffect.field_i != null) {
            stackIn_103_0 = -6;
            stackIn_104_1 = !(FloodSpecial.field_p);
            stackIn_107_2 = !(FloodSpecial.field_p);
            BacteriumFoodContactAnimation.showLoginDialogWithIntGuard(stackIn_103_0, stackIn_104_1, stackIn_107_2, RisingTileIconEffect.field_i);
          }
          if (TimedAreaAttackAnimation.field_s) {
            SuperSpeedAllAnimation.showClientMessagePanel((byte) 88);
          }
          if (null == DefeatedCreatureEntry.field_l) {
            DefeatedCreatureEntry.field_l = CreaturePartKeyframe.getGameAudioMixer(0);
            StripedProgressWidget.field_E = SocketConnector.getEffectsBufferDurationMillis(1);
          }
          DropTargetWidgetContainer.initializeStartupLogoAnimation(StripedProgressWidget.field_E, DefeatedCreatureEntry.field_l, FullscreenStatusDialog.field_T, false);
          FullscreenStatusDialog.field_T = null;
          Bzip2State.field_B = null;
          AdvanceTimedTileStage.field_n = null;
          CreatureReadyMessageState.checkAppletUsernameParameter(19007, (java.applet.Applet) (this));
          TimedSpriteParticle.resetFrameTimingAndHistory(32);
          SuperSpeedAllEvent.field_r = 10;
        }
        if (10 == SuperSpeedAllEvent.field_r) {
          if (SetMoveSlotCooldownEffect.field_k != 0) {
            MenuAndFriendRemovalState.field_c = StackedReportNoticeWidget.createStartupResourceArchive(124, LoginCredentialsAndAppletState.field_c);
          }
          SuperSpeedAllEvent.field_r = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (SuperSpeedAllEvent.field_r == 11) {
          if (MenuAndFriendRemovalState.field_c != null && (!MenuAndFriendRemovalState.field_c.ensureIndexLoaded(0) ||
            !MenuAndFriendRemovalState.field_c.tryLoadAllGroups((byte) 99))) {
            ArenaBasicsTutorialLesson.setLoadingStatus(MassPoisonEvent.formatArchiveLoadStatus(MenuAndFriendRemovalState.field_c, (byte) -57, OneAnimation.field_G, TextureCubicCurve.field_q), 0.0f, 120);
            decompiledFrameRemainder0 = false;
          }
          else {
            SuperSpeedAllEvent.field_r = 12;
            QuarterWaveTrigTable.field_a = true;
          }
        }
        if (SuperSpeedAllEvent.field_r == 12 &&
          !QuarterWaveTrigTable.field_a) {
          SuperSpeedAllEvent.field_r = 13;
        }
        if (param0 > -12) {
          this.handleOpenUrlPacket(10);
        }
        if (SuperSpeedAllEvent.field_r == 13) {
          var3Lifetime2 = 1;
          if (null != HailSpecial.field_t) {
            stackIn_140_0 = (!HailSpecial.field_t.pollArchiveLoadingSteps((byte) 49)) ? 0 : 1;
            var3Lifetime2 = stackIn_140_0;
            ArenaBasicsTutorialLesson.setLoadingStatus(HailSpecial.field_t.field_d, HailSpecial.field_t.field_b, 115);
          }
          if (var3Lifetime2 != 0) {
            SuperSpeedAllEvent.field_r = 20;
          }
        }
        if (!param1 &&
          StackedReportNoticeWidget.field_vb) {
          WidgetStyle.detachCanvasInputListeners((byte) 70, TBomberAnimation.field_y);
          this.createCanvas(44);
          PrivateMessagePreviewExplanation.attachCanvasInputListeners(TBomberAnimation.field_y, (byte) 106);
        }
        if (SocketArchiveNetworkClient.field_p[8]) {
          NetworkArchiveRequest.queueReflectionCheckReplies(8);
        }
    }

    private final void readSessionCookieUpdate(int param0) {
        String var2 = SlowAllEvent.readIncomingPacketString(-45);
        if (param0 != -1) {
          return;
        }
        BoxBlurOperator.writeAppletSessionCookie(var2, param0 - 103, CreatureFeedingTutorialLesson.getActiveClientApplet(param0 - 31767));
    }

    final static UiComponent getLobbyGameListContent(int param0) {
        if (param0 < 48) {
          return (UiComponent) null;
        }
        return RatedGameButtonState.getLobbyGameListContent(true);
    }

    final void dispatchCommonPacket(boolean param0) {
        int stackIn_31_0 = 0;
        boolean stackIn_32_1 = false;
        int var2;
        LobbyChatEntry var3;
        int var4;
        var4 = BachelorFridge.field_y;
        var2 = IncomingGamePacketState.field_a;
        if (64 > var2 &&
          SocketArchiveNetworkClient.field_p[var2]) {
          if (0 == var2) {
            return;
          }
          regionExit1: {
            switch (var2) {
              case 7:
                this.readSessionCookieUpdate(-1);
                break;
              case 8:
                CreaturePartKeyframe.decodeAndQueueReflectionCheck(CartoonExplosionAnimation.field_f, BrickPatternOperator.field_m, DiveBomberEvent.field_r, true);
                break;
              case 16:
                MusicPatchPcmStream.readLocalDisplayName(-1048576);
                break;
              default:
                if (var2 != 11 &&
                  var2 != 12) {
                  switch (var2) {
                    case 13:
                      SnowSpecial.readFriendListUpdate((byte) -111);
                      break regionExit1;
                    case 17:
                      this.handleOpenUrlPacket(10);
                      break regionExit1;
                    case 18:
                      LobbyTimerAndSpriteDecodeState.readChatAvailabilityFlags(118);
                      break regionExit1;
                    default:
                      SpiltMilkEvent.reportClientError(1, "MGS1: " + CreatureFeedingTutorialLesson.formatIncomingPacketDiagnostics((byte) -113), (Throwable) null);
                      GameStartedAndIgnoreListState.closeAccountTransport((byte) -72);
                      break regionExit1;
                  }
                }
                stackIn_31_0 = -10183;
                stackIn_32_1 = (var2 == 12);
                var3 = RadialSelectorPainter.readIncomingChatRecord(stackIn_31_0, stackIn_32_1);
                RemoveDefeatedCreatureEffect.appendUniqueChatMessage(var3, 3100);
                break;
              case 6:
                FridgeGridCell.readLeaderboardResponse((byte) 116);
                break;
              case 5:
                NetworkArchiveRequest.handleCommonPacketFive(-63);
                break;
              case 4:
                InsanoSauceSpecial.handleCommonPacketFour(-64);
                break;
              case 3:
                DateInputWidget.handleAchievementResponsePacket(-71);
                break;
              case 2:
                FridgeScreen.handleHighScoreResponse((byte) -60);
                break;
              case 1:
                LobbyJoinActionState.readQueuedLookupResponse(-84);
                break;
            }
          }
          if (!param0) {
            this.field_s = true;
          }
          return;
        }
        SpiltMilkEvent.reportClientError(1, "MGS2: " + CreatureFeedingTutorialLesson.formatIncomingPacketDiagnostics((byte) -96), (Throwable) null);
        GameStartedAndIgnoreListState.closeAccountTransport((byte) -70);
    }

    final void configureOptionalPacketHandlers(boolean param0, byte param1, boolean param2, boolean param3, boolean param4, boolean param5, boolean param6) {
        this.enableDefaultPacketHandlers(true, true);
        if (param6) {
          this.enablePacketOne((byte) 0);
        }
        if (param0) {
          this.enablePacketTwo(-108);
        }
        if (param4) {
          this.enablePacketHandler(4);
        }
        if (param5) {
          this.enablePacketFive(-25800);
        }
        if (param1 != 62) {
          this.field_l = -78;
        }
        if (param3) {
          this.enablePacketSix(123);
        }
        if (param2) {
          this.enablePacketsElevenToThirteen(-2);
        }
    }

    private final void enablePacketHandler(int param0) {
        SocketArchiveNetworkClient.field_p[param0] = true;
    }

    private final void enablePacketsElevenToThirteen(int param0) {
        if (param0 != -2) {
          return;
        }
        SocketArchiveNetworkClient.field_p[13] = true;
        SocketArchiveNetworkClient.field_p[12] = true;
        SocketArchiveNetworkClient.field_p[11] = true;
    }

    private final int processAccountUiActions(boolean param0, int param1, boolean param2) {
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
          var9 = BachelorFridge.field_y;
          var4 = RaiseAnimation.pollAccountDialogAction(8192, GameStartedAndIgnoreListState.field_a, SetMoveSlotCooldownEffect.field_k, param0);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5 = LoginPanelAndFoodTableLoader.pollAccountIdentifierValidation(DiveBomberAnimation.createLoginNameAndPasswordPair(52), false, EmailFieldCaptureState.captureEmailValidationField(-22));
            if (var5 != -1) {
              MoveDefinition.applyAccountDetailsValidationReply(WidgetContainer.field_B, var5, 4, CreatureSpriteParticleEmitter.field_m);
              WidgetContainer.field_B = null;
              CreatureSpriteParticleEmitter.field_m = null;
            }
            var12 = RefreshingAnimation.takeAccountNameCheckResult(true);
            if (var12 != null) {
              SlowAllAnimation.applyValidationResponse((byte) -64, var12.booleanValue());
            }
          }
          if (var4 == 2) {
            var5Lifetime1 = CurvePoint.pollAccountCreation(SlidingFoodIcon.getPendingRegistrationAge((byte) -89), (byte) 53, StatisticsBoundsAndArchiveErrors.getAccountCredentialIdentifier(true), QuickChatCategoryDefinition.getAccountCreationCheckboxValue(-24457), AccountNameAvailabilityValidator.getLoginIdentifierForCurrentFlow(21240), this.field_p, QuickChatPhraseArchive.getLoginPassword(true));
            if (var5Lifetime1 != -1) {
              PetAttackAnimation.publishAccountCreationResult(true, var5Lifetime1, CreatureSpriteParticleEmitter.field_m, WidgetContainer.field_B);
              CreatureSpriteParticleEmitter.field_m = null;
              WidgetContainer.field_B = null;
            }
          }
          if (var4 == 3) {
            if (-1 != AttackUpAllAnimation.field_x &&
              0 != AttackUpAllAnimation.field_x) {
              AttackUpAllAnimation.field_x = -1;
              StatisticsBoundsAndArchiveErrors.resetArchiveConnectionErrors(false);
            }
            if (!param2) {
              var5Lifetime2 = AccountLoginExchange.pollGameLoginHandshake(this.field_o, QuickChatPhraseArchive.getLoginPassword(true), 5, false, StatisticsBoundsAndArchiveErrors.getAccountCredentialIdentifier(true), this.field_p);
              if (var5Lifetime2 != -1) {
                if (var5Lifetime2 != 0) {
                  EdgeCreatureDefeatChange.showAccountDialogResult(CreatureSpriteParticleEmitter.field_m, -11, var5Lifetime2);
                  CreatureSpriteParticleEmitter.field_m = null;
                } else {
                  ShuffleAnimation.field_v = DefaultWidgetRenderer.field_a;
                  BacteriumVerticalStepAnimation.showAccountConnectionResult(-122);
                  ChatPasswordWarningState.field_c = false;
                  DirectionalCreatureParticleBurst.field_j = 10;
                }
              }
            } else {
              ViewportSizingController.field_l = false;
            }
          }
          if (var4 == 4) {
            if (PasswordSubstringAndLoginState.field_c) {
              ShoppingBagTutorialLesson.clearSessionAndReloadApplet(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), -99);
            } else {
              DirectionalCreatureParticleBurst.field_j = 10;
              ChatPasswordWarningState.field_c = true;
            }
          }
          if (var4 == 5) {
            ArmPetAttackEffect.openQuitPage(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), 56);
          }
          if (var4 == 6 &&
            ChangeHealthAndStatusEffect.field_i) {
            DirectionalCreatureParticleBurst.field_j = 10;
          }
          if (var4 == 7) {
            ProceduralTextureMetadata.openServerListPage(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), false);
          }
          if (var4 == 8) {
            ShoppingBagTutorialLesson.clearSessionAndReloadApplet(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), -80);
          }
          if (var4 == 9) {
            SlidingFoodIcon.openSupportPage(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), -17672);
          }
          if (var4 == 10) {
            StandardContentDialog.field_fb.writeCipheredByte(17, (byte) 127);
          }
          if (var4 == 11) {
            NetworkArchiveRequest.reloadAppletPage(CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), -61);
          }
          if (var4 == 12) {
            ChatVisibilityState.openAppletRelativePage((byte) 127, CreatureBounceAnimation.getPendingAccountPagePath(320), CreatureFeedingTutorialLesson.getActiveClientApplet(-31768));
          }
          var5Lifetime3 = 110 / ((-1 - param1) / 57);
          if (var4 == 13) {
            try {
              if (FoodListSelectionState.field_d == null) {
                FoodListSelectionState.field_d = new JaggrabDownloader(DiveBomberEvent.field_r, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (FoodListSelectionState.field_d.pollDownloadCompletion((byte) 126)) {
                var7 = FoodListSelectionState.field_d.getDownloadedResponse(-11514);
                if (var7 == null) {
                  var10 = (String) null;
                  EventAnimation.discardCountryListResponse(-1, (String) null);
                } else {
                  var8 = RandomBrickOperator.decodeCp1252String(0, var7.payload, (byte) 104, var7.position);
                  EventAnimation.discardCountryListResponse(-1, var8);
                }
                FoodListSelectionState.field_d = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = (Exception) (Object) decompiledCaughtException;
              SpiltMilkEvent.reportClientError(1, "S1", (Throwable) ((Object) var6));
              var11 = (String) null;
              EventAnimation.discardCountryListResponse(-1, (String) null);
              FoodListSelectionState.field_d = null;
            }
          }
          if (var4 == 15) {
            DirectionalCreatureParticleBurst.field_j = 10;
          }
          if (16 == var4) {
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

    private final void enablePacketSix(int param0) {
        SocketArchiveNetworkClient.field_p[6] = true;
        if (param0 <= 80) {
          this.dispatchCommonPacket(true);
        }
    }

    final int reconnectAndResendRequests(int param0) {
        int var2 = this.attemptReconnect(11);
        if (var2 == 0 ||
          var2 == 1) {
          if (SocketArchiveNetworkClient.field_p[1]) {
            RetryMessageAndSearchFilterState.sendQueuedByteAndShortPackets(-85, 2);
          }
          if (SocketArchiveNetworkClient.field_p[2]) {
            BoardChangeAnimation.resendQueuedHighscoreSubmissions(3, 1);
          }
          if (SocketArchiveNetworkClient.field_p[3]) {
            LeaderboardRequestAndNoticeState.resendQueuedResultAndChatRequests(35, 4);
          }
          if (SocketArchiveNetworkClient.field_p[4]) {
            WidgetRenderStyle.sendPendingClientRecords(5, -16482);
          }
          if (SocketArchiveNetworkClient.field_p[5]) {
            HomingMissileEvent.resendQueuedPayloadRequests(-60, 6);
          }
          if (SocketArchiveNetworkClient.field_p[6]) {
            ResourceArchive.resendLeaderboardRequests((byte) 75, 7);
          }
          if (SocketArchiveNetworkClient.field_p[8]) {
            OneEvent.resetReflectionCheckQueue(true);
          }
        }
        if (param0 < -61) {
          return var2;
        }
        return -92;
    }

    private final void enableDefaultPacketHandlers(boolean param0, boolean param1) {
        SocketArchiveNetworkClient.field_p[3] = true;
        SocketArchiveNetworkClient.field_p[0] = true;
        SocketArchiveNetworkClient.field_p[18] = param1;
        SocketArchiveNetworkClient.field_p[8] = param0;
        SocketArchiveNetworkClient.field_p[17] = true;
        SocketArchiveNetworkClient.field_p[16] = true;
        SocketArchiveNetworkClient.field_p[7] = true;
    }

    private final void initializePacketLengths(byte param0) {
        GameKeyHandler.field_b[18] = 1;
        GameKeyHandler.field_b[17] = -1;
        GameKeyHandler.field_b[6] = -2;
        GameKeyHandler.field_b[8] = -2;
        GameKeyHandler.field_b[1] = 16;
        GameKeyHandler.field_b[11] = -1;
        GameKeyHandler.field_b[10] = -1;
        GameKeyHandler.field_b[7] = -1;
        GameKeyHandler.field_b[16] = -1;
        if (param0 == -115) {
          GameKeyHandler.field_b[5] = -1;
          GameKeyHandler.field_b[2] = -2;
          GameKeyHandler.field_b[12] = -1;
          GameKeyHandler.field_b[9] = -1;
          GameKeyHandler.field_b[13] = -1;
          GameKeyHandler.field_b[3] = -1;
          GameKeyHandler.field_b[4] = -1;
          return;
        }
    }

    private final void handleOpenUrlPacket(int param0) {
        int discarded$0 = 0;
        int var2 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
        int var3 = (1 & var2) != 0 ? 1 : 0;
        int var4 = CartoonExplosionAnimation.field_f - 1;
        byte[] var5 = new byte[var4];
        BrickPatternOperator.field_m.readCipheredBytes(var5, var4, 0, param0 - 31918);
        DirectionalCreatureSpriteReveal.openExternalUrl(var3 != 0, CreatureFeedingTutorialLesson.getActiveClientApplet(-31768), ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var5, false), 38);
        if (param0 != 10) {
          discarded$0 = this.processAccountUiActions(false, 81, false);
        }
    }

    private final void enablePacketFive(int param0) {
        if (param0 != -25800) {
          this.field_k = -74;
        }
        SocketArchiveNetworkClient.field_p[5] = true;
    }

    protected NetworkGameClient() {
    }

    final void initializeFramework(int param0, int param1, int param2, int param3, boolean param4, boolean param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        SetMoveSlotCooldownEffect.field_k = this.field_m;
        MusicVolumeAndLocalizedStartupState.selectLocalizedStartupStatusMessages(SetMoveSlotCooldownEffect.field_k, (byte) 78);
        GameConnectionBootstrap.initializeGameConnectionState(this.field_w, this.field_v, 5000, param0, param5, this.field_n, 5000, 64, DiveBomberEvent.field_r, this.field_k, SetMoveSlotCooldownEffect.field_k, this.field_r, this.field_t, this.field_l);
        QuickChatCategoryArchive.initializeArchiveNetwork(param0, this.field_r, -1456477592, this.field_k, this.field_l, DiveBomberEvent.field_r, SetMoveSlotCooldownEffect.field_k, this.field_v, this.field_t);
        DualLinkNodeHashTable.initializePunctuationKeyMappings((byte) 69);
        ByteArrayPoolSupport.field_c = ChangeCreatureStatOrHealthEffect.createMouseWheelInput(-5368);
        PrivateMessagePreviewExplanation.attachCanvasInputListeners(TBomberAnimation.field_y, (byte) 76);
        SingleButtonNoticeDialog.field_j = param6;
        if (param4) {
          this.enablePacketFive(62);
        }
        OneAnimation.field_z = param2;
        LoginCredentialsAndAppletState.field_c = param1;
        GzipDecompressor.field_d = param7;
        OneEvent.field_q = param3;
        this.initializePacketLengths((byte) -115);
        FirstBattleTutorialLesson.checkTutorialPacketGuard(15366);
    }

    final void startWithDefaultSize(int param0, String param1, int param2) {
        try {
          if (param0 != -8771) {
            this.field_w = -116L;
          }
          this.readAppletParameters(640, param2, 480, param0 + 19898, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ms.NA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void updateLoginFlow(int param0) {
        int discarded$7 = 0;
        int discarded$8 = 0;
        int discarded$9 = 0;
        int var3;
        boolean stackIn_10_1 = false;
        var3 = BachelorFridge.field_y;
        if (CubicBezierCurve.canAccessAccountMenu((byte) 110)) {
          stackIn_10_1 = (GameOptionValueList.field_c != null);
          discarded$7 = this.processAccountUiActions(stackIn_10_1, -89, false);
        } else {
          if (SuperSpeedAllEvent.field_r >= 10) {
            if (CreatureActor.hasStartupAnimationElapsed((byte) 38)) {
              if (DirectionalCreatureParticleBurst.field_j != 0) {
                TileParticleBurst.pollAndDiscardAccountDialogAction((byte) -118, GameStartedAndIgnoreListState.field_a);
              } else {
                discarded$8 = this.processAccountUiActions(false, 113, false);
              }
            } else {
              LobbyInterfaceBootstrap.advanceStartupLogoFrame((byte) -34);
            }
          }
        }
        if (param0 != 10) {
          discarded$9 = this.attemptReconnect(18);
        }
    }

    final int pollAccountUiActions(boolean param0, int param1) {
        if (param1 > -14) {
          String var4 = (String) null;
          this.startWithDefaultSize(-85, (String) null, -60);
        }
        return this.processAccountUiActions(param0, 76, true);
    }

    private final void enablePacketTwo(int param0) {
        int discarded$0 = 0;
        SocketArchiveNetworkClient.field_p[2] = true;
        if (param0 > -107) {
          discarded$0 = this.attemptReconnect(108);
        }
    }

    static {
        field_q = "End Phase";
    }
}
