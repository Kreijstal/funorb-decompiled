/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class BachelorFridge extends NetworkGameClient {
    private boolean field_x;
    public static int field_y;

    private final void updateGameAndMenuState(boolean param0, byte param1) {
        int fieldTemp$0 = 0;
        boolean stackIn_112_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = field_y;
        try {
          boolean decompiledFrameRemainder2 = true;
          if (~GreenCreatureParticleBurst.field_l == ~GreenCreatureParticleBurst.field_k) {
            boolean decompiledFrameRemainder1 = true;
            if (!PendingFoodItemCount.field_f) {
              FullscreenNoticeType.initializeShuffledProgressMessageOrder(75);
              PendingFoodItemCount.field_f = this.loadGameAssets((byte) -120);
              if ((PendingFoodItemCount.field_f) &&
                (decompiledFrameRemainder1 = (CreatureBounceAnimation.field_m == null))) {
                if (!AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
                  BuffVendorEvent.writeInitialSessionRequest((byte) -123);
                  decompiledFrameRemainder1 = (var8 != 0);
                }
                if (decompiledFrameRemainder1) {
                  ReportReasonDialog.initializeFridgePlayerProfile((byte) 67);
                  decompiledFrameRemainder1 = (var8 != 0);
                }
              }
              if (decompiledFrameRemainder1) {
                return;
              }
            }
            boolean decompiledFrameCompleted0 = true;
            boolean decompiledFrameCompleted2 = true;
            boolean decompiledFrameCompleted1 = true;
            boolean decompiledFrameRemainder0 = true;
            var3_int = 0;
            var4 = 0;
            if (!param0) {
              if (ClientModeAndKeyboardState.field_m == OhNoEvent.field_s) {
                if (-1 != OhNoEvent.field_s) {
                  if (OhNoEvent.field_s != -3) {
                    if ((OhNoEvent.field_s != -2) &&
                      (decompiledFrameRemainder0 = !(!GameClock.isNonnegativeScreenId(OhNoEvent.field_s, 124)))) {
                      LevitateSpecial.field_p[OhNoEvent.field_s].updateMenu(8456);
                      decompiledFrameRemainder0 = (var8 != 0);
                    }
                    if (decompiledFrameRemainder0) {
                      var3_int = 1;
                      decompiledFrameRemainder0 = (var8 != 0);
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    LobbyChatEntry.field_f.tickFridgeInterface(false, true);
                    while (ClientModeAndKeyboardState.pollKeyboardSnapshotEvent(127)) {
                      LobbyChatEntry.field_f.requestFridgeTransitionWhenReady((byte) 94);
                      if (var8 != 0) {
                        decompiledFrameCompleted2 = false;
                        break;
                      }
                    }
                    decompiledFrameRemainder0 = !(decompiledFrameCompleted2);
                  }
                }
                if ((decompiledFrameRemainder0) &&
                  (decompiledFrameCompleted2)) {
                  if (!AccountConfirmationAndInputState.field_b) {
                    ActiveBattleScreenState.field_c.updateBattle(true, false);
                    while (ClientModeAndKeyboardState.pollKeyboardSnapshotEvent(127)) {
                      ActiveBattleScreenState.field_c.handleBattleKeyPress(480);
                      if (var8 != 0) {
                        decompiledFrameCompleted1 = false;
                        break;
                      }
                    }
                    decompiledFrameRemainder0 = !(decompiledFrameCompleted1);
                  }
                  if ((decompiledFrameRemainder0) &&
                    (decompiledFrameCompleted1)) {
                    var4 = 1;
                    var3_int = 1;
                    if ((var8 != 0) &&
                      (this.advanceScreenTransition((byte) -55))) {
                      StatusEffectInfo.refreshActiveClientScreen(true);
                    }
                  }
                }
              } else {
                if (this.advanceScreenTransition((byte) -55)) {
                  StatusEffectInfo.refreshActiveClientScreen(true);
                }
              }
            }
            if ((decompiledFrameCompleted2) && (decompiledFrameCompleted1) && (AccountConfirmationAndInputState.field_b &&
              !SliderTickRenderer.field_h &&
              !WeightedObjectCache.field_a)) {
              if (PasswordSubstringAndLoginState.field_d &&
                CreatureSpriteRenderer.field_q) {
                var3_int = 0;
              }
              ColorFillOperator.updateLobbyUiPanels((byte) 122, var3_int != 0);
              if (DirectionalCreatureSpriteReveal.field_n) {
                UiComponent.field_fb.updateBattle(var4 != 0, false);
              }
              if (PasswordSubstringAndLoginState.field_d &&
                ActiveBattleScreenState.field_c != null) {
                ContentTransitionDialog.drawLobbyChatPanel(var4 != 0, 180, 320, 110);
                ActiveBattleScreenState.field_c.updateBattle(var4 != 0, false);
              }
              while (ClientModeAndKeyboardState.pollKeyboardSnapshotEvent(127)) {
                if (UiWidget.field_g) {
                  if (!PasswordSubstringAndLoginState.field_d) {
                    FridgeControlsTutorialLesson.handleInterfaceKeyPress(13, 15, false, 12);
                  } else {
                    if (HomingMissileAnimation.handleChatKeyInput(12, 13, 15, (byte) -125)) {
                      continue;
                    }
                  }
                }
                if (null != UiComponent.field_fb &&
                  DirectionalCreatureSpriteReveal.field_n) {
                  UiComponent.field_fb.handleBattleKeyPress(480);
                }
                if (null == ActiveBattleScreenState.field_c) {
                  continue;
                }
                stackIn_112_0 = PasswordSubstringAndLoginState.field_d;
                if (var8 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (!stackIn_112_0) {
                  continue;
                }
                ActiveBattleScreenState.field_c.handleBattleKeyPress(480);
              }
            }
            if (decompiledFrameCompleted0) {
              stackIn_112_0 = AccountConfirmationAndInputState.field_b;
            }
            if (!stackIn_112_0) {
              ColorRowCache.advanceLobbyInterfaceTimers((byte) -116);
            }
            if (!UiWidget.field_g) {
              if (!(0 >= HazmatEvent.field_q)) {
                HazmatEvent.field_q = HazmatEvent.field_q - 1;
                if ((var8 != 0) &&
                  (FridgeInterface.field_b > HazmatEvent.field_q)) {
                  HazmatEvent.field_q = HazmatEvent.field_q + 1;
                }
              }
            } else {
              if (FridgeInterface.field_b > HazmatEvent.field_q) {
                HazmatEvent.field_q = HazmatEvent.field_q + 1;
              }
            }
            var5 = FridgeInterface.field_b * FridgeInterface.field_b;
            var6 = var5 - HazmatEvent.field_q * HazmatEvent.field_q;
            var7 = 360 + 120 * var6 / var5;
            SliderTickRenderer.updateStartupPanelLayout(-14305, var7);
            if (FridgeRouteNode.field_f.beginForward((byte) 90) != null) {
              fieldTemp$0 = BasicMoveDefinition.field_v + 1;
              BasicMoveDefinition.field_v = BasicMoveDefinition.field_v + 1;
              if (fieldTemp$0 == 335) {
                BasicMoveDefinition.field_v = 0;
                FridgeRouteNode.field_f.removeFirst(false);
              }
            }
            decompiledFrameRemainder2 = (var8 != 0);
          }
          if (decompiledFrameRemainder2) {
            if (DreamsEvent.field_s != GreenCreatureParticleBurst.field_k) {
              if (HailAnimation.field_x != GreenCreatureParticleBurst.field_k) {
                StampedeAnimation.field_A = StampedeAnimation.field_A - 1;
                decompiledFrameRemainder2 = (0 == StampedeAnimation.field_A);
                if (decompiledFrameRemainder2) {
                  GreenCreatureParticleBurst.field_k = GreenCreatureParticleBurst.field_l;
                  decompiledFrameRemainder2 = (var8 != 0);
                }
              }
              if (decompiledFrameRemainder2) {
                if (!AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
                  CreatureBounceAnimation.field_m = null;
                  BuffVendorEvent.writeInitialSessionRequest((byte) -125);
                  SuperSpeedAllSpecial.clearGuestLoginPromptFlag(-122);
                  ClientModeAndKeyboardState.field_m = ActorAnimation.field_l;
                  if (LabeledWidgetContainer.field_L) {
                    AccountDialogAndTextJoinState.resetAccountDialogTheme(false, false);
                  }
                  if (SuperSpeedEvent.field_r) {
                    FramedMessageDialog.switchClientScreenMode(true, -4, false);
                  }
                  if (GameClock.isNonnegativeScreenId(ClientModeAndKeyboardState.field_m, 127)) {
                    StatusEffectInfo.refreshActiveClientScreen(true);
                  }
                }
                GreenCreatureParticleBurst.field_k = SingleButtonNoticeDialog.field_i;
                decompiledFrameRemainder2 = (var8 != 0);
              }
            }
            if (decompiledFrameRemainder2) {
              StampedeAnimation.field_A = StampedeAnimation.field_A + 1;
              if (StampedeAnimation.field_A == 16) {
                if (LabeledWidgetContainer.field_L) {
                  ManifestFileEntry.reopenLoginAfterBackAction((byte) -41);
                  if (var8 != 0) {
                    PasswordValidator.requestLobbyLoginScreen(false);
                  }
                } else {
                  PasswordValidator.requestLobbyLoginScreen(false);
                }
                GreenCreatureParticleBurst.field_k = HailAnimation.field_x;
              }
            }
          }
          if (14 != ClientModeAndKeyboardState.field_m) {
          }
          if (-4 == ClientModeAndKeyboardState.field_m) {
            StandardContentDialog.field_fb.writeCipheredByte(9, (byte) 118);
            SliderTickRenderer.field_h = true;
            ClientModeAndKeyboardState.field_m = OhNoEvent.field_s;
            HazmatEvent.field_q = FridgeInterface.field_b;
          }
          if (param1 < 86) {
            return;
          }
          if (ClientModeAndKeyboardState.field_m == -5) {
            ChargeAttackAnimation.writeLeaveLobbyGameRequest(11, SnowAnimation.field_w.getLobbyGameId((byte) -62), 1);
            ClientModeAndKeyboardState.field_m = OhNoEvent.field_s;
            WeightedObjectCache.field_a = true;
          }
          MusicPatchPcmStream.readLocalDisplayNameUpdate(20757);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "BachelorFridge.E(" + param0 + ',' + param1 + ')');
        }
    }

    private final boolean advanceScreenTransition(byte param0) {
        int fieldTemp$1 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_25_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -55) {
            this.field_x = false;
          }
          var2_int = 32;
          if (OhNoEvent.field_s == 0 &&
            -3 == ClientModeAndKeyboardState.field_m) {
            var2_int = 64;
            LobbyChatEntry.field_f.tickFridgeInterface(false, false);
          }
          if (null != LobbyChatEntry.field_f && (-3 == OhNoEvent.field_s ||
            1 == OhNoEvent.field_s) && ClientModeAndKeyboardState.field_m == 0) {
            var2_int = 64;
            LobbyChatEntry.field_f.tickFridgeInterface(false, false);
          }
          fieldTemp$1 = SplitAnimation.field_v + 1;
          SplitAnimation.field_v = SplitAnimation.field_v + 1;
          stackIn_25_0 = !(var2_int >= fieldTemp$1);
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "BachelorFridge.G(" + param0 + ')');
        }
    }

    private final void setLoadingProgress(float param0, boolean param1) {
        try {
          ShieldSpecial.field_r = param0;
          if (!param1) {
            this.draw((byte) 111);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "BachelorFridge.I(" + param0 + ',' + param1 + ')');
        }
    }

    final void draw(byte param0) {
        int stackIn_69_0 = 0;
        boolean stackIn_70_1 = false;
        RuntimeException decompiledCaughtException = null;
        java.awt.Canvas var2 = null;
        RuntimeException var2_ref = null;
        IntegerValueNode var3 = null;
        int var3_int = 0;
        Runtime var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var4Lifetime1;
        var6 = field_y;
        try {
          var2 = WeightedObjectCache.getActiveGameCanvas(109);
          if (LoginRetryGate.isLoginRetryDeferred(83)) {
            GreenTileParticleEffect.drawClientStartupFrame(0, var2, DirectionalCreatureSpriteReveal.isGameCanvasFocusedOrFullscreen(-16103));
            return;
          }
          if (!ZombiesSpecial.field_r) {
            MaskBlendOperator.paintClientProgressScreen(var2, -128);
            return;
          }
          if (!BattleUpdate.hasPendingAccountNavigation(true)) {
            ArenaBasicsTutorialLesson.setLoadingStatus(SetFriendlyEffect.field_i, 100.0f, 116);
            MaskBlendOperator.paintClientProgressScreen(var2, -128);
            return;
          }
          boolean decompiledFrameRemainder0 = true;
          if (!PendingFoodItemCount.field_f) {
            ClamsEvent.drawFridgeBackdropAndControls(117);
            decompiledFrameRemainder0 = (var6 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (ClientModeAndKeyboardState.field_m != OhNoEvent.field_s) {
              this.drawScreenTransition((byte) 103);
              if (var6 != 0) {
                HomingMissilePhase.drawClientModeOverlays(true, OhNoEvent.field_s, TimedAreaAttackAnimation.field_w, (byte) 46);
              }
            } else {
              HomingMissilePhase.drawClientModeOverlays(true, OhNoEvent.field_s, TimedAreaAttackAnimation.field_w, (byte) 46);
            }
            if (!TimedAreaAttackAnimation.field_w ||
              !OrbitingCreatureHighlight.field_h) {
              IntegerValueNode.refreshLobbyInputWidgets(BacteriumHorizontalStepAnimation.canHandleFocusedGameInput(11), 62);
            }
            var3 = (IntegerValueNode) (FridgeRouteNode.field_f.beginForward((byte) 90));
            if (var3 != null) {
              var5 = BasicMoveDefinition.field_v;
              if (80 <= var5) {
                if (var5 >= 230) {
                  var4 = -(var5 / 2) + 123;
                  if (var6 != 0) {
                    var4 = 8;
                    var4 = var5 / 2 - 32;
                  }
                } else {
                  var4 = 8;
                  if (var6 != 0) {
                    var4 = var5 / 2 - 32;
                  }
                }
              } else {
                var4 = var5 / 2 - 32;
              }
              SoftwareRasterizer.fillRoundedRectangleAlpha(4, 8 + var4, LinkTextWidget.field_D.stringWidth(EventEffect.field_g[var3.field_h]) + 56, LinkTextWidget.field_D.field_B + LinkTextWidget.field_D.field_u, 5, 0, 128);
              AchievementArtworkAndStatusEffects.field_a[var3.field_h].drawQuarterSize(8, var4);
              LinkTextWidget.field_D.drawText(EventEffect.field_g[var3.field_h], 48, -2 + (8 + var4) + LinkTextWidget.field_D.field_u, 12320512, -1);
            }
            if (PasswordSubstringAndLoginState.isMenuOverlayVisible(23864)) {
              SoftwareRasterizer.darkenRectangle(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c);
              DirectByteStorage.configureSpriteMenuFrame(-101, NumericDateInputWidget.field_J[0].field_p, NumericDateInputWidget.field_J[0].field_q, NumericDateInputWidget.field_J);
            }
            if (LobbyFrameSpriteFactory.isGuestLoginPromptActive((byte) -125) &&
              !PasswordSubstringAndLoginState.isMenuOverlayVisible(23864) &&
              !MatchStatisticsAccumulator.scheduleSessionReconnect(15000)) {
              SoftwareRasterizer.darkenRectangle(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c);
              RageSpecial.configureMembershipChoiceFrames(NumericDateInputWidget.field_J[0].field_q, NumericDateInputWidget.field_J, (byte) 15, NumericDateInputWidget.field_J[0].field_p);
            }
          }
          if (param0 < 1) {
            this.field_x = true;
          }
          if (!PasswordSubstringAndLoginState.isMenuOverlayVisible(23864) &&
            MatchStatisticsAccumulator.scheduleSessionReconnect(15000)) {
            stackIn_69_0 = -1;
            if (null != GameOptionValueList.field_c) {
              stackIn_70_1 = true;
            } else {
              stackIn_70_1 = SetMoveSlotCooldownEffect.field_i;
            }
            SetFriendlyEffect.drawModalOverlayWithIntGuard(stackIn_69_0, stackIn_70_1);
          }
          if (GreenCreatureParticleBurst.field_l != GreenCreatureParticleBurst.field_k) {
            var3_int = StampedeAnimation.field_A * 256 / 16;
            if (var3_int > 0) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c, 0, var3_int);
            }
          }
          if (LinkTextWidget.field_D != null &&
            BananarangSpecial.field_r >= 2) {
            var3_ref = Runtime.getRuntime();
            var4Lifetime1 = (int)(var3_ref.totalMemory() - var3_ref.freeMemory()) >> 10;
            LinkTextWidget.field_D.drawText(MonochromeRowCache.field_i + " fps; " + var4Lifetime1 + "KiB", 20, 20, 16777215, 0);
          }
          if (PendingFoodItemCount.field_f &&
            CreatureProfileDialog.field_p != -1 &&
            -1 != PointerYAndBoardTileState.field_m) {
            TextLayout.field_c[FoodBasketIconWidget.field_vb].draw(CreatureProfileDialog.field_p - TextLayout.field_c[FoodBasketIconWidget.field_vb].field_t, PointerYAndBoardTileState.field_m - TextLayout.field_c[FoodBasketIconWidget.field_vb].field_u);
          }
          IncomingEvent.drawRasterToCanvas(0, -106, var2, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "BachelorFridge.B(" + param0 + ')');
        }
    }

    private final void openGameArchives(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != MenuAndFriendRemovalState.field_c) {
            LinkTextWidget.loadGameInterfaceText((byte) 54, MenuAndFriendRemovalState.field_c);
            MenuAndFriendRemovalState.field_c = null;
            TimedSpriteParticle.resetFrameTimingAndHistory(32);
          }
          FloatingTileNumberEffect.field_h = StackedReportNoticeWidget.createStartupResourceArchive(param0 + 98, 3);
          TextureRectangle.field_j = DiveBomberSpecial.createClientResourceArchive(5, false, false, -78, false);
          BoardTile.field_b = StackedReportNoticeWidget.createStartupResourceArchive(-94, 6);
          HomingMissileAnimation.field_w = StackedReportNoticeWidget.createStartupResourceArchive(param0 + 103, 7);
          FullHealAnimation.field_B = StackedReportNoticeWidget.createStartupResourceArchive(param0 + 96, 8);
          RemoveDefeatedCreatureEffect.field_l = StackedReportNoticeWidget.createStartupResourceArchive(param0 ^ 73, 9);
          JaggrabDownloader.field_m = StackedReportNoticeWidget.createStartupResourceArchive(param0 ^ 52, 10);
          RemoveDefeatedCreatureEffect.field_k = StackedReportNoticeWidget.createStartupResourceArchive(83, param0);
          SleepingStatusVisual.field_i = StackedReportNoticeWidget.createStartupResourceArchive(103, 12);
          MonochromeRowCache.field_j = StackedReportNoticeWidget.createStartupResourceArchive(-60, 13);
          LoginCredentials.field_d = DiveBomberSpecial.createClientResourceArchive(14, false, false, 114, false);
          LoginPacketKind.field_f = StackedReportNoticeWidget.createStartupResourceArchive(107, 15);
          FridgeControlsTutorialLesson.field_l = StackedReportNoticeWidget.createStartupResourceArchive(-127, 16);
          WidgetContainer.field_y = StackedReportNoticeWidget.createStartupResourceArchive(80, 17);
          FoodDefinitionTableState.field_j = StackedReportNoticeWidget.createStartupResourceArchive(68, 18);
          ContentTransitionDialog.field_U = StackedReportNoticeWidget.createStartupResourceArchive(69, 19);
          DuplicateFriendMessageState.initializeCanvasAudioOutput(TBomberAnimation.field_y, (byte) 120, DiveBomberEvent.field_r);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "BachelorFridge.N(" + param0 + ')');
        }
    }

    final void onShutdown(int param0) {
        boolean discarded$1 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 != 76) {
            discarded$1 = this.loadGameAssets((byte) 56);
          }
          ColorRowCache.clearSharedDrawingContexts((byte) -15);
          if (GameOptionValueList.field_c != null) {
            FridgeRoutePlanner.leaveFullscreen((byte) 116);
          }
          MeshFaceNormal.shutdownAppletServices(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "BachelorFridge.A(" + param0 + ')');
        }
    }

    private final void setArchiveLoadingProgress(ResourceArchive param0, byte param1, float param2, float param3) {
        RuntimeException runtimeException = null;
        int var5_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ShieldSpecial.field_r = (float)param0.getLoadPercent(true) * (-param2 + param3) / 100.0f + param2;
          var5_int = 12 % ((param1 - 57) / 48);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("BachelorFridge.F(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public BachelorFridge() {
        this.field_x = false;
    }

    public final void init() {
        try {
          this.startWithDefaultSize(-8771, "bachelorfridge", 21);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "BachelorFridge.init()");
        }
    }

    private final void setArchiveGroupLoadingProgress(float param0, ResourceArchive param1, float param2, int param3, String param4) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ShieldSpecial.field_r = (param2 - param0) * (float)param1.getGroupLoadPercentByName(0, param4) / 100.0f + param0;
          if (param3 > -109) {
            this.field_x = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("BachelorFridge.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    private final boolean loadBootstrapAssets(byte param0) {
        BinaryBitmapFont dupTemp$0 = null;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        IndexedSprite[] var3 = null;
        try {
          boolean decompiledFrameRemainder0 = true;
          IndexedSpriteState.initializeLocalizedMenuLabels(25);
          if (!this.field_x) {
            if (TextureRectangle.field_j.ensureIndexLoaded(param0 - 7) &&
              TextureRectangle.field_j.tryLoadGroupByName("minimal", 20637)) {
              if ((BoardTile.field_b.ensureIndexLoaded(0) &&
                BoardTile.field_b.tryLoadGroupByName("minimal", 20637)) &&
                (decompiledFrameRemainder0 = (!(SleepingStatusVisual.field_i.ensureIndexLoaded(param0 ^ 7)) ||
                !(SleepingStatusVisual.field_i.tryLoadAllGroups((byte) 95))))) {
                ArenaBasicsTutorialLesson.setLoadingStatus(MassPoisonEvent.formatArchiveLoadStatus(SleepingStatusVisual.field_i, (byte) -57, TileEffect.field_a, FoodBasketItemList.field_b), 80.0f, 115);
                return false;
              }
              if (decompiledFrameRemainder0) {
                ArenaBasicsTutorialLesson.setLoadingStatus(EliminatePlayerChange.formatArchiveGroupProgress(TextureRectangle.field_j, TileEffect.field_a, (byte) -12, "minimal", FoodBasketItemList.field_b), 75.0f, param0 + 111);
                return false;
              }
            }
            if (decompiledFrameRemainder0) {
              ArenaBasicsTutorialLesson.setLoadingStatus(EliminatePlayerChange.formatArchiveGroupProgress(TextureRectangle.field_j, TileEffect.field_a, (byte) -12, "minimal", FoodBasketItemList.field_b), 75.0f, 118);
              return false;
            }
          }
          this.field_x = true;
          var2 = BoardTile.field_b.getFileByName((byte) 123, "smallfont", "minimal");
          var3 = RageSpecial.loadIndexedSpriteFramesByName(param0 ^ 29612, "minimal", "smallfont", TextureRectangle.field_j);
          dupTemp$0 = RasterBuffer.buildCoverageFontFromIndexedGlyphs(var3, var2, 0);
          LinkTextWidget.field_D = dupTemp$0;
          TileCaptureFlash.field_g = dupTemp$0;
          WidgetWrapper.field_z = InstructionsCaptionState.buildOutlinedCoverageFont(var2, -8659, var3);
          EmbossOperator.field_n = LineNoiseOperator.buildRoundedOutlinePalettedFont(var2, 1, false, var3, 0, 0);
          EmbossOperator.field_n.field_M = FontColorPalette.field_c;
          IndexedBattleSoundAction.loadFridgeViewBackdrop(-1638641311, SleepingStatusVisual.field_i);
          ArchiveLoadingProgress.loadMinimalStartupSprites(124, TextureRectangle.field_j);
          if (param0 != 7) {
            this.field_x = true;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "BachelorFridge.H(" + param0 + ')');
        }
    }

    final void releaseGame(int param0) {
        GameKeyHandler.releaseStatics(0);
        NamedPalettedFontLoader.releaseStatics(86);
        QuickChatMenuRoot.releaseStatics(-15135);
        IncomingGamePacketState.releaseStatics(false);
        GameStartedAndIgnoreListState.releaseStatics(-96);
        ReportAbuseLabelAndAssets.releaseStatics(24173);
        TriangleRasterizer.releaseStatics();
        CachedRasterTextureProvider.releaseStatics(true);
        IntegerValueNode.releaseStatics(125);
        IntrusiveDeque.resetStaticState(7);
        ArchiveDiskCacheWorkerState.releaseStatics((byte) -123);
        AchievementArtworkAndStatusEffects.clearStaticReferences((byte) 16);
        BattleScreen.releaseStatics(-1);
        FridgeInterface.releaseStatics((byte) -128);
        StartupUiAndReportTextState.releaseStatics(12745);
        LobbyEntryStyleAndIconState.releaseStatics(-119);
        StartupArchiveState.releaseStatics(0);
        FridgeDoorArtworkAndPackedState.releaseStatics((byte) 63);
        ArchiveNetworkClient.clearArchiveClientSharedAssets((byte) -87);
        ArchiveSourceManager.releaseStatics(92);
        BufferedCacheFile.releaseStatics(-203);
        BufferedSocket.releaseStatics(96);
        ResourceArchive.releaseStatics(-19779);
        AccountNameSuggestionsAndClanText.clearLocalizationSharedReferences(-32341);
        ActiveBattleScreenState.clearStaticReferences((byte) -75);
        BagAndTileDropSprites.releaseStatics((byte) -44);
        GameAppletShell.clearAppletStrings(-12132);
        BattleResultsMenu.clearStaticReferences((byte) -39);
        ArenaTheme.releaseStatics((byte) -60);
        SoftwareRasterizer.releaseRasterStorage();
        HighlightedFoodIcons.clearHighlightedFoodIcons(12653);
        AudioOutput.releaseStatics();
        SoundCache.releaseStatics((byte) -122);
        LeaderboardAndTutorialState.resetStaticState(-31824);
        NetworkGameClient.clearStaticReferences((byte) 109);
        ClientException.releaseStatics(101);
        JaggrabDownloader.releaseStatics((byte) -84);
        MouseInputHandler.releaseStatics(0);
        MouseWheelInput.releaseStatics((byte) -33);
        BitmapFont.releaseStatics();
        GameConnectionBootstrap.releaseStatics((byte) -62);
        PacketBuffer.clearStaticReferences((byte) -19);
        MonotonicClientClock.releaseClockStatics(true);
        PasswordEmailWarningState.resetStaticState((byte) 106);
        AppletContainerAndAudioProviderState.releaseStatics(7130);
        DuplicateFriendMessageState.releaseStatics((byte) -91);
        FridgeItemGridPositions.clearStaticReferences((byte) 40);
        FisticuffsModeAssets.releaseStatics((byte) -125);
        MemberAccessMessages.releaseStatics((byte) -66);
        LobbyChatEntry.releaseStatics(0);
        LobbyDialogFrameState.releaseStatics(-22089);
        ChatDisplayGroupCounts.releaseStatics((byte) 51);
        GameClock.releaseStatics(0);
        RasterBuffer.releaseStatics(0);
        ArchiveLoadingProgress.releaseStatics(124);
        FullscreenFocusCanvas.clearFullscreenCanvasSharedAssets((byte) 36);
        ViewportSizingController.releaseStatics((byte) 93);
        GameMenuScreen.releaseStatics(true);
        UpdateConnectionMessages.releaseStatics(-47);
        FridgePlayerProfile.clearPlayerProfileResources(9072);
        IntrusiveNode.releaseStatics((byte) 127);
        TileClipScratch.clearStaticReferences((byte) -97);
        MenuSelectionState.releaseStatics((byte) 89);
        InterfaceFrameSprites.releaseStatics((byte) -127);
        TileFlameAndSharedArtwork.releaseStatics(-3681);
        StartupTextFontState.releaseStatics(-7778);
        FridgeControlIconState.clearOverlaySprite(2);
        KeyboardSnapshotUpdater.clearStaticReferences((byte) 97);
        UiComponent.clearStaticReferences((byte) -110);
        LobbyGameRosterEntry.releaseStatics((byte) 110);
        LobbyPlayerEntry.releaseStatics(0);
        PasswordConfirmationAndNameIndex.releaseStatics(false);
        ArchiveIndex.releaseStatics(-67);
        GzipDecompressor.releaseStatics(-1);
        ArchiveProvider.releaseStatics(8192);
        CartoonExplosionSprites.releaseStatics(-90);
        DualLinkNode.releaseStatics((byte) 114);
        MembershipBenefitsPriceSpriteState.releaseStatics((byte) 120);
        ModalDialogHost.releaseStatics((byte) 104);
        AccountCreationResultPanel.releaseStatics(10462);
        ProgressDialog.releaseStatics(8405024);
        StandardContentDialog.releaseStatics(33);
        ReportAbusePanel.clearReportPanelResources(26727);
        LoginPanel.releaseStatics(31826);
        AccountRequestField.releaseStatics(-1);
        WidgetTheme.releaseStatics(23312);
        QuarterWaveTrigTable.releaseStatics(69);
        ArenaBoardLayout.releaseStatics(34);
        InterfaceFontState.releaseStatics(-8270);
        RasterClipScratch.clearRasterClipScratch(0);
        RatedGameAndSuddenDeathLabels.releaseStatics(97);
        ArenaOverlaySpriteAndLabelState.releaseStatics(53);
        LoadingBackdropAndFoodLabels.releaseStatics(12836);
        CreaturePartAnimationSequence.releaseStatics((byte) -127);
        BitPacketBuffer.releaseStatics(-6199);
        CreatureProfile.releaseStatics((byte) 114);
        ShapeRasterState.releaseStatics((byte) -114);
        MenuAndFriendRemovalState.releaseStatics(-18307);
        FridgeFoodItem.releaseStatics(119);
        FridgeCreature.releaseStatics(false);
        BattleSoundAndDisarmState.clearClientRandomAndAssets((byte) 113);
        ArchiveProceduralTextureProvider.releaseStatics(66);
        FixedCapacityNodeCache.releaseStatics(-117);
        ProceduralTextureMetadata.releaseStatics(-5377);
        ProceduralTextureGraph.resetStaticState(-29639);
        SpriteState.releaseStatics(98);
        ClanLabelAndArtworkState.clearStaticReferences((byte) -104);
        RatedGameButtonState.releaseStatics(30317);
        EmailUpdateMessages.releaseStatics(-84);
        VerticalScrollbar.releaseStatics(-41);
        LobbyActionMenu.releaseStatics(1);
        LobbyRosterPanel.releaseStatics(7576);
        PlayerContextMenu.releaseStatics((byte) 38);
        ReportReasonDialog.releaseStatics(87);
        LobbyRatingAndInvitePrompts.clearLobbySettingLabels(14124);
        SmallInterfaceFontState.clearStaticReferences((byte) 32);
        LobbyTabPanel.releaseStatics((byte) -52);
        MembershipBenefitsCaptionState.releaseStatics(6220);
        QuickChatParameterIndex.releaseStatics(470);
        MagnifierHoverSpriteState.releaseStatics((byte) -101);
        ModelMesh.releaseStatics();
        LobbyPlayerPanelAndNoiseState.releaseStatics(-52);
        HuffmanCodec.releaseStatics(4);
        FoodListSelectionState.resetStaticState(123);
        AchievementsMenu.releaseStatics((byte) -101);
        CreatureSpriteRenderer.releaseStatics((byte) 126);
        BoundedRandomAccessFile.releaseStatics(false);
        LobbyInvitationMessages.releaseStatics(-29584);
        GameSocketState.releaseStatics(false);
        FridgeFoodListState.releaseStatics(15);
        MoveIconNames.releaseStatics(-19100);
        LoginPacketKind.releaseStatics(-96);
        LoginCredentials.releaseStatics(false);
        LobbyGameCreationState.releaseStatics(-114);
        IsaacRandom.clearIsaacClassSharedAssets((byte) -73);
        PitHazardTutorialState.releaseStatics((byte) -124);
        FridgeScreen.releaseStatics((byte) -120);
        ChatComposerAndPacketNode.clearSharedChatComposerScratch(30862);
        UnratedGameLabelState.releaseStatics((byte) 24);
        BirthDateChatEnableForm.releaseStatics((byte) 7);
        BattleState.clearStaticReferences((byte) 53);
        LobbyListAndActionState.releaseStatics(56);
        BattleVictoryWarningAndAssets.releaseStatics((byte) -120);
        ArchiveClientPollState.clearStaticReferences((byte) 62);
        BattleScreenBase.releaseStatics(false);
        BoardTile.releaseStatics(788454);
        BoxShadowSpriteState.releaseStatics((byte) 121);
        TransformedCreatureSpriteBank.releaseStatics((byte) 96);
        LobbySpectateAndArchiveState.releaseStatics((byte) 123);
        LobbyMessageActionState.releaseStatics((byte) -77);
        TileEffect.releaseStatics((byte) -110);
        PasswordSubstringAndLoginState.releaseStatics(10530);
        IntPoint.releaseStatics(76);
        MoveInfoPanel.releaseStatics(-621);
        CreatureDetailsPanel.releaseStatics(false);
        BattleSessionController.releaseStatics((byte) -59);
        CreatureActor.releaseStatics(false);
        CreatureProfileDialog.releaseStatics(1);
        EmailLoginLabelState.releaseStatics(-9);
        SocketArchiveNetworkClient.releaseStatics(false);
        DualLinkDeque.releaseStatics(-1);
        NetworkArchiveRequest.releaseStatics(97);
        SectorCacheStore.clearSectorCacheSharedAssets(255);
        DiskCacheRequest.releaseStatics(103);
        CachedArchiveSource.releaseStatics(12);
        MeshFacePriorityScratch.releaseStatics((byte) 127);
        FreezerPadlockSprite.releaseStatics((byte) -106);
        ArchiveRequest.releaseStatics(true);
        CurryArenaTheme.releaseStatics(50);
        PizzaArenaTheme.releaseStatics(35);
        MidiNote.resetStaticState((byte) 73);
        MidiFileReader.releaseStatics();
        MusicPatchPcmStream.releaseStatics((byte) -90);
        PcmOutputWorker.releaseStatics((byte) 94);
        ConfirmEmailLabelState.releaseStatics(-101);
        EmailFieldCaptureState.releaseStatics(3);
        BoardChangeBatch.releaseStatics(false);
        BoardChange.releaseStatics((byte) 107);
        EventEffect.clearEventEffectSharedReference((byte) -75);
        MatchResultCreatureEntry.releaseStatics((byte) -79);
        MatchResultBattleUpdate.releaseStatics((byte) 97);
        EffectBatch.releaseStatics(-4);
        PlayerRoster.releaseStatics(-102);
        MatchStatisticsAccumulator.releaseStatics(2);
        AppletPopupFrameState.clearStaticReferences((byte) -45);
        IndentedTextBuilder.releaseStatics(-62);
        TutorialLesson.releaseStatics(true);
        BattleParticle.releaseStatics((byte) -96);
        FloatingNotice.releaseStatics(488250252);
        CreatureEvent.releaseStatics(-225);
        FridgeFoodInstructionText.releaseStatics(28075);
        PolygonScanlineRasterizer.releaseStatics();
        CreatureReferenceAndRemovalState.releaseStatics(10);
        FoodShopPanel.releaseStatics(true);
        MiniCreatureStatsPanel.releaseStatics(0);
        PrivateMessagePreviewExplanation.releaseStatics(-85);
        BacteriumAnimation.releaseStatics(-15565);
        AxisScrollbar.releaseStatics(2);
        TwoAxisScrollPane.releaseStatics(0);
        SlidingFoodIcon.releaseStatics(1);
        SmallFoodCategoryIcons.releaseStatics(213);
        SocketConnector.releaseStatics(1);
        ProxyAuthenticationRequiredException.releaseStatics(-10132);
        WhirlpoolDigest.releaseStatics(107);
        IntHashTable.resetStaticState(21592);
        ByteStorage.releaseStatics(76);
        Bzip2Decoder.releaseStatics();
        Bzip2State.releaseStatics(98);
        CreatureReadyMessageState.releaseStatics(0);
        FoodItemPacketAndAudioSupport.releaseStatics(false);
        QuickChatMenu.releaseStatics(20038);
        QuickChatCategoryArchive.clearQuickChatArchiveStatics((byte) -122);
        QuickChatPhraseArchive.resetStaticState(-24);
        QuickChatCategoryDefinition.releaseStatics(127);
        DelegatingCanvas.releaseStatics(true);
        LobbyMenuButtonStyleState.releaseStatics(true);
        MidiNoteMask.releaseStatics((byte) -124);
        MusicPatch.clearMusicPatchSharedAssets(123);
        MusicPatchEnvelope.releaseStatics(2);
        SynthInstrument.releaseStatics();
        VorbisSample.releaseStatics();
        VorbisFloor.releaseStatics();
        AccountConfirmationAndInputState.releaseStatics(-123);
        FullscreenStatusDialog.releaseStatics(-22799);
        DefaultWidgetRenderer.releaseStatics((byte) -124);
        BattleSoundAndArtworkState.releaseStatics(22309);
        PackedCreatureMesh.releaseStatics(0);
        FoodBasketItemList.releaseStatics(24166);
        ParticleLaunchAndGameOptions.releaseStatics(-60);
        ChatVisibilityState.releaseStatics((byte) -79);
        FoodCategoryAndSoundBarAssets.releaseStatics(-118);
        IceTrayTopSpriteState.releaseStatics((byte) 91);
        ReflectionCheckRequest.releaseStatics(-2779);
        ByteArrayPoolSupport.releaseStatics(0);
        BoardTileShadowSprites.releaseStatics((byte) 87);
        ToggleBoxPainter.releaseStatics((byte) -78);
        WidgetStyle.clearWidgetStyleSharedAssets(1);
        RadialSelectorPainter.releaseStatics(1);
        TextLayout.releaseStatics(0);
        UiWidget.clearWidgetSharedAssets(1023);
        WidgetWrapper.releaseStatics(-81);
        ResizableModalDialog.resetStaticState(true);
        ModalDialog.releaseStatics(-99);
        WidgetContainer.releaseStatics(20742);
        IntrusiveDequeCursor.releaseStatics(7);
        ChatComposerState.releaseStatics(false);
        ClientCanvasLayoutState.releaseStatics((byte) -119);
        QuickChatPhraseDefinition.resetStaticState(-3);
        WeightedObjectCache.releaseStatics(true);
        NanoGameClock.releaseStatics(42);
        ImageProducerRasterBuffer.releaseStatics((byte) 81);
        DisplayMode.clearStaticReferences((byte) -68);
        IconButtonMenuScreen.releaseIconMenuStatics((byte) -97);
        LabeledWidgetContainer.clearStaticReferences((byte) -111);
        ValidatedTextField.clearValidatedTextFieldSharedAssets(-9063);
        TextInputWidget.releaseStatics((byte) -127);
        ContentTransitionDialog.releaseStatics(114);
        StripedProgressWidget.resetStaticState(1);
        NameSuggestionsPanel.resetStaticState(0);
        LinkTextWidget.clearLinkWidgetSharedAssets(true);
        ValidationStatusWidget.clearStaticReferences((byte) -127);
        ReportTextField.releaseStatics(14213);
        FontColorPalette.releaseStatics(true);
        MeshObject.clearSharedMeshReference((byte) 93);
        MeshFaceNormal.releaseStatics(1);
        MusicVolumeAndLocalizedStartupState.resetStaticState((byte) 127);
        ColorRowCache.releaseStatics(124);
        MonochromeRowCache.releaseStatics(-96);
        SpriteSampleOperator.releaseStatics(124);
        TextureSampleOperator.releaseStatics(-1);
        ChatPasswordWarningState.releaseStatics(3);
        ChatInputPrompt.releaseStatics(116);
        FoodBasketWidgetState.releaseStatics(4096);
        LobbyOptionAndEffectSprites.releaseStatics(true);
        ClippedThickRectangleRasterizer.releaseStatics((byte) -113);
        BirthDateValidator.releaseStatics(-44);
        NumericDateInputWidget.releaseStatics(-30829);
        ArrayWidgetContainer.releaseStatics(71);
        DateInputWidget.releaseStatics((byte) -92);
        FoodBasketInterface.clearStaticReferences((byte) 0);
        MembershipBenefitsArchiveState.releaseStatics(3);
        LobbyRosterPacketHandler.clearEntryMismatchMessage(0);
        FreezerAssetLoader.releaseStatics(false);
        CloseButtonSpriteState.releaseStatics(-29205);
        CreatureStatusVisual.clearStaticReferences((byte) 113);
        AccountDialogAndTextJoinState.releaseStatics((byte) -47);
        SpectatorListState.releaseStatics(-124);
        CreatureActionPanelState.resetStaticState(true);
        CreatureArtworkAndCatalogState.releaseStatics(-5232);
        DeclinedJoinRequestState.releaseStatics(false);
        ArchiveSocketHandshakeState.releaseStatics(-1182);
        LocalizedTextResources.releaseStatics(2753);
        InstructionsCaptionState.clearInstructionsCaption((byte) 63);
        PointerYAndBoardTileState.resetStaticState((byte) -49);
        CreatureTypeCatalogAndRowStyle.releaseStatics(-91);
        MessageMenuActionCodes.clearStaticReferences((byte) -66);
        FridgeDirtLevelState.releaseStatics(1);
        RasterClipAndTileIconState.releaseStatics(0);
        MembershipBenefitsAssets.releaseStatics((byte) -53);
        ReportRulesAndMenuArtworkState.releaseStatics(106);
        FridgeFontState.resetStaticState(-14190);
        FridgeViewProgressState.releaseStatics(-107);
        LoginBrowserState.releaseStatics(32586);
        StartupStatusTranslations.releaseStatics(2630);
        ModalDialogSoundState.clearStaticReferences((byte) 52);
        RatedQueueAndKeyboardState.releaseStatics((byte) -125);
        ClientModeAndKeyboardState.releaseStatics((byte) 114);
        MultiplayerAccessMessages.clearStaticReferences((byte) 119);
        LoginLabelAndSoundState.releaseStatics((byte) -121);
        PrivateChatRecipientState.releaseStatics(false);
        MembershipAccentColorState.releaseStatics((byte) 60);
        FridgeTutorialAndAssetState.clearFridgeInstructionSharedImages(-1);
        GameChatAndStarterMenuState.releaseStatics(102);
        LoginExtraTextState.releaseStatics((byte) 123);
        LobbyConnectionMessages.clearStaticReferences((byte) 3);
        LoginRetryGate.releaseStatics(-103);
        EquipmentRequirementAndFriendIndexState.clearStaticReferences((byte) -106);
        EllipseOutlineRasterizer.releaseStatics(11178);
        LobbyGameLogoState.releaseStatics(-110);
        EmailDomainAndSampleSupport.releaseStatics((byte) -123);
        LobbyJoinActionState.releaseStatics(0);
        BattleStatisticsColumnLabels.releaseStatics(64);
        HorizontalGradientOperator.releaseStatics((byte) -12);
        VerticalGradientOperator.resetStaticState(-33);
        BrickPatternOperator.releaseStatics(0);
        BoxBlurOperator.releaseStatics(false);
        ClampOperator.releaseStatics(0);
        BlendModeOperator.releaseStatics((byte) 20);
        CurveOperator.releaseStatics(103);
        ColorGradientOperator.releaseStatics(-15840);
        ColorizeOperator.releaseStatics(110);
        WaveformOperator.releaseStatics(-61);
        WhiteNoiseOperator.releaseStatics(false);
        BevelOperator.releaseStatics(4096);
        VoronoiNoiseOperator.releaseStatics((byte) -93);
        WeaveOperator.releaseStatics(-124);
        HslAdjustOperator.releaseStatics(19564);
        SpriteTileOperator.clearTileSpriteAndCaption((byte) 86);
        TileOperator.releaseStatics(108);
        MaskBlendOperator.releaseStatics(true);
        InvertOperator.releaseStatics(-2);
        KaleidoscopeOperator.releaseStatics(106);
        GrayscaleOperator.releaseStatics(0);
        ColorKeyOperator.releaseStatics(1);
        StripeOperator.releaseStatics(122);
        RandomBrickOperator.releaseStatics(-118);
        ShapeRasterizerOperator.releaseStatics((byte) -118);
        RangeOperator.releaseStatics(false);
        MandelbrotOperator.clearStaticReferences((byte) -116);
        EmbossOperator.clearEmbossOperatorSharedAssets((byte) 121);
        NormalMapOperator.releaseStatics((byte) -106);
        PerlinNoiseOperator.releaseStatics(true);
        DamageAmountLabelState.releaseStatics(-454605656);
        EdgeDetectOperator.releaseStatics(89);
        CrossedSineBandsOperator.releaseStatics((byte) -128);
        LineNoiseOperator.releaseStatics(-98);
        ProxySocketConnector.releaseStatics((byte) -100);
        DirectByteStorage.clearFridgeViewBackdrop((byte) -62);
        IterableNodeHashTable.releaseStatics(-1);
        IterableDualLinkDeque.releaseStatics(-124);
        WeightedCacheEntry.releaseStatics(false);
        SoundFilter.releaseStatics();
        RichTextLayout.releaseStatics(-15298);
        DraggableWidgetContainer.releaseStatics(2);
        DropTargetWidgetContainer.releaseStatics(-124);
        QuickChatParameterType.releaseStatics(8192);
        StrongWeightedCacheEntry.releaseStatics(-8333);
        Crc32Table.releaseStatics(false);
        RetryMessageAndSearchFilterState.releaseStatics(-1);
        BirthMonthSelector.releaseStatics((byte) -44);
        MouldyFoodIconState.releaseStatics(-64);
        if (param0 <= 49) {
          return;
        }
        try {
          LoginCredentialsAndAppletState.releaseStatics(-5);
          QueuedByteAndShortPacket.releaseStatics(-22615);
          LeaderboardQueryResult.releaseStatics(18072);
          ActiveSoundEffect.releaseStatics((byte) 67);
          ThreePieceButtonRenderer.releaseStatics(16777215);
          LinkWidgetRenderer.resetStaticState(-8155);
          StandardTextFieldPainter.releaseStatics((byte) 115);
          PasswordMaskedTextRenderer.releaseStatics(-75);
          FrameAndConfirmButtonPainter.clearSoftwareMeshSharedData(65);
          AlphaWidgetContainer.clearAlphaWidgetSharedAssets(2);
          LoginBufferAndProfileNoticeState.clearLoginPacketScratchBuffer(true);
          SocialContactListRow.releaseStatics(18178);
          ArchiveLoadingStep.releaseStatics(54);
          ClientSurfaceAndLobbyLabels.releaseStatics(-1);
          AccountNameValidation.clearStaticReferences((byte) 103);
          GameConnectionPhase.releaseStatics(-127);
          DelayedGamePacket.clearPacketAndNameResources(122);
          AccountRequestState.releaseStatics(9680);
          AccountServiceResult.releaseStatics(0);
          ManifestFileEntry.releaseStatics((byte) -73);
          FridgeLevelManifest.releaseStatics(true);
          RatedGameAndNextLabels.releaseStatics(-28415);
          GameOptionValueList.releaseStatics(15238);
          BoardTileType.clearStaticReferences((byte) 124);
          StatusEffectInfo.releaseStatics(2);
          FridgeFoodGroup.releaseStatics((byte) 80);
          MoveDefinition.releaseStatics(-256);
          BasicMoveDefinition.clearStaticReferences((byte) -107);
          CreatureMovementDefinition.releaseStatics(true);
          SpecialMoveDefinition.resetStaticState(1);
          PassiveMoveDefinition.releaseStatics(16763049);
          CreaturePartTransform.releaseStatics(17733);
          CreaturePartAnimationPose.releaseStatics(false);
          CurvePoint.clearCurvePointSharedResources(true);
          CubicBezierCurve.clearBezierCurveSharedReference(25354);
          WrappedAngleInterpolator.releaseStatics(65536);
          CreaturePoseInterpolator.releaseStatics(true);
          CreatureFoodSlotEntry.releaseStatics(82);
          FridgeRouteNode.releaseStatics(false);
          LobbyAcceptActionState.releaseStatics(-57);
          FridgeRoutePlanner.clearRoutePlannerSharedAssets(-4);
          PendingFoodItemCount.releaseStatics(-118);
          FoodBasketIconWidget.releaseStatics(-127);
          FridgeFoodListTile.releaseStatics((byte) 20);
          SavedRasterState.releaseStatics((byte) 22);
          InterfaceSpriteBounds.releaseStatics(1900);
          LoginIdentifierType.releaseStatics(true);
          EncodedUsernameCredentials.releaseStatics((byte) -91);
          AlternateUsernameCredentials.clearStaticReferences((byte) -124);
          EmailLoginCredentials.releaseStatics(0);
          FridgeStainPlacement.releaseStatics(true);
          CreatureRef.releaseStatics((byte) -115);
          AnimationNode.releaseStatics(5849);
          BoardActionSequence.clearDeclaredStaticReferences(111);
          BattleUpdate.releaseStatics(-51);
          MovementAnimation.releaseStatics(true);
          MoveEventAnimation.releaseStatics(28766);
          ActorAnimation.clearStaticReferences((byte) -41);
          BattleCameraPanAnimation.releaseStatics((byte) 70);
          TileEffectAnimation.clearStaticReferences((byte) 9);
          CreatureStatusCallout.releaseStatics(10);
          TimedCreaturePoseAnimation.releaseStatics((byte) 106);
          IndexedBattleSoundAction.clearRatedMatchChatNotice(-15434);
          MoveOrder.releaseStatics(false);
          MoveEvent.releaseStatics(15);
          SpecialOrder.clearSpecialOrderSharedAssets(false);
          SpecialEvent.clearCreaturePartAnimationCache(15);
          NoEffectSpecialEvent.releaseStatics(16776);
          EventAnimation.releaseStatics((byte) 127);
          NoEffectSpecialAnimation.releaseStatics(11919);
          AttackOrder.clearStaticReferences((byte) -74);
          MartyrDefeatAnimation.releaseStatics(false);
          DamagePopupAnimation.releaseStatics(8);
          TimedAreaAttackAnimation.releaseStatics((byte) -103);
          CreatureAttackAnimation.clearCreatureAttackSharedText((byte) 126);
          BattleEffectParticle.clearBattleEffectParticleSharedAssets((byte) -108);
          FloatingTileNumberEffect.clearBootstrapWidgetReference(false);
          OrbitingCreatureHighlight.releaseStatics(10371);
          ColoredTilePulseEffect.releaseStatics((byte) -113);
          ScoringTileFlash.releaseStatics(123);
          TileCaptureFlash.releaseStatics((byte) 126);
          TileSpriteRevealEffect.releaseStatics(60);
          CreatureHitFlashAnimation.releaseStatics(117);
          RisingBeamAnimation.releaseStatics((byte) -36);
          ShieldTileAnimation.resetStaticState(false);
          RisingTileIconEffect.releaseStatics(256);
          RisingStatusIconEffect.resetStaticState(-24);
          CartoonExplosionAnimation.releaseStatics(false);
          BattleSpriteParticle.resetStaticState((byte) -102);
          TileParticleBurst.resetStaticState(-111);
          GreenTileParticleEffect.releaseStatics(109);
          ArenaTileAndRatedAccessState.releaseStatics(false);
          GameFullNoticeState.releaseStatics(126);
          TileFlameBorderAnimation.releaseStatics(16);
          IndexedGameOptionWidget.releaseStatics(false);
          GameOptionButton.releaseStatics(false);
          SingleButtonNoticeDialog.releaseStatics((byte) 87);
          CreatureRemovalConfirmationDialog.clearCreatureDialogResources(350);
          BoardChangeAnimation.releaseStatics(1);
          EliminateBattleTeamChange.releaseStatics(1314859432);
          EliminatePlayerChange.releaseStatics(0);
          MarkBattleTileChange.clearStaticReferences((byte) -122);
          RestoreOriginalTileChange.releaseStatics(-111);
          SetBoardTileTimers.releaseStatics(-1);
          BoardTileChangeSequence.releaseStatics((byte) -47);
          DetonateTimedTileChange.releaseStatics(80);
          AdvanceTimedTileStage.releaseStatics((byte) -80);
          ResetTileSweepTimer.releaseStatics(5);
          RestoreBaseTileFlags.releaseStatics(-10744);
          EdgeCreatureDefeatChange.releaseStatics(-11);
          DamageEffect.releaseStatics(-124);
          ChangeHealthAndStatusEffect.releaseStatics((byte) 42);
          ChangeCreatureStatOrHealthEffect.clearCreatureChangeEffectSharedAssets(5);
          PlaceCreatureEffect.releaseStatics((byte) 85);
          MoveCreatureEffect.releaseStatics((byte) -13);
          SetFriendlyEffect.releaseStatics((byte) 29);
          DisableMoveSlotEffect.releaseStatics((byte) 80);
          DamageTileEffect.releaseStatics((byte) 116);
          SetTileTerrainEffect.releaseStatics((byte) 3);
          ClearTileFlagEffect.releaseStatics(101);
          ChangeAllCreaturesHealthEffect.clearStaticReferences((byte) -7);
          ArmPetAttackEffect.releaseStatics((byte) -78);
          RemoveDefeatedCreatureEffect.releaseStatics((byte) 25);
          ClearPendingPetAttackEffect.releaseStatics(false);
          StopFloodEffect.clearStaticReferences((byte) -91);
          SetMoveSlotCooldownEffect.releaseStatics(-23401);
          CreaturePoseEffect.clearCreaturePoseSharedAssets(-15947);
          ConsumeCreatureRemainsEffect.clearStaticReferences((byte) 116);
          CreaturePoseAnimation.releaseStatics((byte) -115);
          DefeatedCreatureEntry.releaseStatics(1097);
          EffectBatchAnimation.releaseStatics(24831);
          LevitateSpecial.clearStaticReferences((byte) -72);
          LevitateEvent.releaseStatics(false);
          LevitateAnimation.releaseStatics(32);
          HoveringStatusVisual.clearSharedStatusLabels(-20330);
          WelcomeTutorialLesson.clearWelcomeLessonResources((byte) -74);
          FridgeControlsTutorialLesson.releaseStatics(10046);
          FridgeFoodTutorialLesson.releaseStatics(-46);
          ShoppingBagTutorialLesson.releaseStatics(-114);
          CreatureFeedingTutorialLesson.releaseStatics(false);
          CreatureViewerTutorialLesson.releaseStatics(-30518);
          ArenaIntroductionTutorialLesson.resetStaticState(-18);
          ArenaBasicsTutorialLesson.releaseStatics(-35);
          ArenaCombatTutorialLesson.clearArenaTutorialSharedAssets((byte) -106);
          BattleResultsTutorialLesson.releaseStatics(-31258);
          DirectionalBattleParticle.releaseStatics(-12847);
          GreenCreatureParticleBurst.releaseStatics(true);
          DirectionalCreatureParticleBurst.releaseStatics((byte) 79);
          DirectionalCreatureParticleSweep.resetStaticState(-8696);
          DirectionalCreatureSpriteReveal.clearCreatureRevealResources(4177);
          TargetedAttackEvent.clearStaticReferences((byte) 92);
          TargetedAttackAnimation.releaseStatics((byte) -45);
          HailSpecial.clearHailSpecialSharedAssets((byte) -74);
          HailEvent.clearStaticReferences((byte) 20);
          HailAnimation.releaseStatics(-128);
          LobbyChatHistoryState.releaseStatics((byte) 80);
          TileDamageParticleCloud.releaseStatics((byte) -126);
          FridgeGridCell.releaseStatics(4);
          CreatureStatusEffectEntry.clearStatusEffectLabels(36);
          FridgeFoodIconWidget.releaseStatics(1);
          BacteriumHorizontalStepAnimation.releaseStatics(-50);
          BacteriumHorizontalSlideAnimation.releaseStatics((byte) 10);
          BacteriumVerticalSlideAnimation.releaseStatics((byte) 81);
          BacteriumVerticalStepAnimation.resetStaticState(false);
          BacteriumLandingAnimation.releaseStatics(-83);
          TimedCreatureActionAnimation.releaseStatics(300);
          BacteriumTimedPoseAnimation.releaseStatics((byte) -102);
          BacteriumFoodContactAnimation.releaseStatics(-93);
          BacteriumBubbleAnimation.releaseStatics((byte) 106);
          FullscreenNoticeType.releaseStatics((byte) -93);
          LeaderboardRequestAndNoticeState.clearLeaderboardQueueAndAssets(0);
          QuickChatLobbyMessages.releaseStatics(4096);
          MeshProjectionScratch.releaseStatics(101);
          QuickChatAndRetryState.releaseStatics(false);
          TextLineMetrics.clearStaticReferences((byte) 93);
          AccountNameAvailabilityValidator.releaseStatics((byte) 84);
          PasswordValidator.releaseStatics(22753);
          EmailFormatValidator.clearEmailValidationLabel((byte) -24);
          ConfirmedEmailAvailabilityValidator.releaseStatics(99);
          AgeValidator.clearAgeValidatorSharedText(-111);
          MatchingFieldValidator.releaseStatics(-98);
          ParticleRandomAndLobbyLayoutState.releaseStatics((byte) 110);
          TextLinkRegion.releaseStatics((byte) -127);
          DebouncedFieldValidator.releaseStatics(-106);
          FoodDefinitionTableState.releaseStatics(-8668);
          NoisePermutationCacheEntry.releaseStatics(6144);
          PetAttackEvent.clearStaticReferences((byte) -89);
          PetAttackAnimation.releaseStatics((byte) -35);
          FlyCaptureAnimation.releaseStatics(-3);
          FlyCaptureFollowupAnimation.releaseStatics(0);
          FloodAnimation.releaseStatics(32);
          SequentialTileHighlight.releaseStatics((byte) -119);
          SnowEvent.releaseStatics((byte) 52);
          SnowAnimation.releaseStatics(-124);
          SuperSpeedSpecial.releaseStatics(1);
          SuperSpeedEvent.resetStaticState(-17509);
          SuperSpeedAnimation.clearStaticReferences((byte) 72);
          SleepSpecial.releaseStatics(true);
          SleepEvent.releaseStatics((byte) 125);
          SleepAnimation.releaseStatics(0);
          SleepingStatusVisual.releaseStatics(127);
          ShieldSpecial.releaseStatics(-36);
          ShieldEvent.releaseStatics(-1);
          ShieldAnimation.releaseStatics((byte) 121);
          RaiseSpecial.releaseStatics(-125);
          RaiseEvent.releaseStatics(-72);
          RaiseAnimation.releaseStatics((byte) 65);
          DiveBomberSpecial.releaseStatics(80);
          DiveBomberEvent.releaseStatics((byte) -67);
          DiveBomberAnimation.releaseStatics(119);
          MartyrEvent.releaseStatics((byte) 110);
          MartyrAnimation.resetStaticState(2);
          IncomingSpecial.clearIncomingEffectSharedAssets(-19353);
          IncomingAnimation.releaseStatics(-38);
          TileTargetIndicator.releaseStatics((byte) 108);
          SpiltMilkSpecial.releaseStatics((byte) 45);
          SpiltMilkAnimation.releaseStatics(25);
          DreamsEvent.resetStaticState(-17811);
          DreamsAnimation.clearDreamsAnimationSharedAssets(-13837);
          SlowAllEvent.releaseStatics(-1);
          SlowAllAnimation.clearSlowAllSharedReference((byte) 123);
          InsanoSauceSpecial.releaseStatics(-1452);
          InsanoSauceAnimation.releaseStatics(false);
          SuperSpeedAllSpecial.releaseStatics((byte) 98);
          SuperSpeedAllAnimation.releaseStatics(4);
          ShuffleSpecial.releaseStatics((byte) -91);
          ShuffleEvent.releaseStatics(false);
          FullHealSpecial.resetStaticState(true);
          FullHealEvent.clearFullHealSharedAssets(false);
          FullHealAnimation.releaseStatics((byte) 21);
          InvincibleSpecial.releaseStatics(true);
          InvincibleEvent.releaseStatics((byte) -69);
          InvincibleAnimation.releaseStatics((byte) 39);
          ClamsSpecial.releaseStatics(-14431);
          ClamsEvent.releaseStatics(true);
          ClamsAnimation.releaseStatics(-1111);
          DisableSpecial.releaseStatics(true);
          DisableEvent.resetStaticState((byte) -113);
          DisableAnimation.releaseStatics(-61);
          FishRainSpecial.releaseStatics((byte) -48);
          FishRainEvent.releaseStatics(9);
          TileSpriteParticleAnimation.releaseStatics(false);
          MassPoisonSpecial.releaseStatics(95);
          MassPoisonAnimation.releaseStatics(-36);
          ZombiesSpecial.releaseStatics((byte) 113);
          ZombiesEvent.clearStaticReferences((byte) -102);
          ZombiesAnimation.releaseStatics(-26);
          FlySpecial.clearFlySpecialSharedAssets(false);
          FlyEvent.resetStaticState(-23353);
          TBomberEvent.clearBomberEventSharedReference(2);
          TBomberAnimation.clearGameCanvasReference((byte) -87);
          BomberTileDropAnimation.clearBomberTileDropSharedAssets(35);
          StickyAnimation.clearStaticReferences((byte) -75);
          FlirtEvent.releaseStatics(-98);
          FlirtAnimation.resetStaticState((byte) -120);
          HomingMissileSpecial.releaseStatics((byte) 127);
          HomingMissileEvent.releaseStatics((byte) 49);
          HomingMissilePhase.releaseStatics(0);
          HomingMissileAnimation.clearMissileAndGraphicsResources((byte) -95);
          MissileLaunchTileReveal.releaseStatics(false);
          BananarangSpecial.releaseStatics(-116);
          BananarangEvent.releaseStatics(119);
          BananarangAnimation.releaseStatics(-122);
          StampedeSpecial.releaseStatics(78);
          StampedeEvent.releaseStatics((byte) -85);
          StampedeAnimation.releaseStatics(25280);
          CreatureBounceAnimation.releaseStatics(-62);
          ScavengerSpecial.releaseStatics(1687);
          ScavengerEvent.releaseStatics(-103);
          ScavengerAnimation.releaseStatics(101);
          AttackUpAllEvent.clearAttackBuffSharedAssets(19691);
          AttackUpAllAnimation.releaseStatics((byte) 119);
          SauceOfFlameSpecial.releaseStatics(false);
          SauceOfFlameEvent.releaseStatics((byte) -113);
          SauceOfFlameAnimation.releaseStatics((byte) 26);
          SplitSpecial.clearSharedSplitWidget((byte) -96);
          SplitEvent.clearStaticReferences((byte) -119);
          SplitAnimation.resetStaticState(false);
          CranberrySpecial.releaseStatics(-4);
          CranberryEvent.releaseStatics((byte) -36);
          CranberryAnimation.clearCranberryAnimationSprites(121);
          RatedMatchSetupPanel.clearRatedMatchSetupCaptions(22533);
          BuffVendorSpecial.releaseStatics(0);
          BuffVendorEvent.releaseStatics(100);
          BuffVendorAnimation.releaseStatics(false);
          HazmatSpecial.clearStaticReferences((byte) 126);
          HazmatEvent.releaseStatics(-100);
          HazmatAnimation.releaseStatics(75);
          BagpipeSpecial.releaseStatics(14);
          BagpipeAnimation.clearStaticReferences((byte) -3);
          CreatureSpriteParticleEmitter.releaseStatics(0);
          AnimatedSpriteParticle.resetStaticState(5910);
          ResetSpecial.releaseStatics(0);
          ResetAnimation.clearResetAnimationResources(-6887);
          TeleportSpecial.releaseStatics(0);
          TeleportAnimation.releaseStatics(4);
          AirstrikeSpecial.releaseStatics(-26857);
          AirstrikeEvent.releaseStatics(false);
          AirstrikeAnimation.clearAirstrikeSharedAssets(0);
          AirstrikeProjectileAnimation.releaseStatics(-13421);
          PizzaPartySpecial.releaseStatics(-115);
          PizzaPartyAnimation.releaseStatics(0);
          OhNoAnimation.releaseStatics(-1);
          RefreshingSpecial.releaseStatics(0);
          RefreshingAnimation.clearRefreshingAnimationSharedReference(-1);
          RageSpecial.clearRageEffectSharedAssets(42);
          RageEvent.releaseStatics(0);
          RageAnimation.clearRageAnimationSharedAssets(1);
          GasCloudSpecial.clearStaticReferences((byte) -107);
          GasCloudEvent.releaseStatics((byte) 84);
          GasCloudAnimation.releaseStatics((byte) -40);
          TemporaryTileEffectAndLobbyState.releaseStatics(0);
          OneSpecial.releaseStatics((byte) -87);
          OneEvent.resetStaticState((byte) -118);
          OneAnimation.releaseStatics(false);
          ChargeAttackEvent.releaseStatics((byte) 120);
          TextureShape.clearTextureShapeSharedAssets((byte) -128);
          TextureLine.clearTextureLineSharedAssets(-20804);
          TextureCubicCurve.releaseStatics((byte) -122);
          TextureRectangle.releaseStatics(-126);
          TextureEllipse.releaseStatics(-127);
          EmailValidationError.releaseStatics((byte) -84);
          this.field_r = null;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "BachelorFridge.D(" + param0 + ')');
        }
    }

    private final void drawScreenTransition(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (OhNoEvent.field_s == 0 &&
            ClientModeAndKeyboardState.field_m == -3) {
            QueuedByteAndShortPacket.layoutSlidingLobbyOverlay(SplitAnimation.field_v << 2, 16777215);
            return;
          }
          if (LobbyChatEntry.field_f != null && (OhNoEvent.field_s == -3 ||
            OhNoEvent.field_s == 1) && ClientModeAndKeyboardState.field_m == 0) {
            QueuedByteAndShortPacket.layoutSlidingLobbyOverlay(-(SplitAnimation.field_v << 2) + 256, 16777215);
            return;
          }
          if (param0 < 26) {
            return;
          }
          if (16 <= SplitAnimation.field_v) {
            HomingMissilePhase.drawClientModeOverlays(false, ClientModeAndKeyboardState.field_m, OrbitingCreatureHighlight.field_h, (byte) 47);
            DiagonalTransitionRenderer.drawDotsFromBottomRight(3959817, -SplitAnimation.field_v + 32);
            if (field_y == 0) {
              return;
            }
          }
          HomingMissilePhase.drawClientModeOverlays(false, OhNoEvent.field_s, TimedAreaAttackAnimation.field_w, (byte) 61);
          DiagonalTransitionRenderer.drawDotsFromTopLeft(3959817, SplitAnimation.field_v);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "BachelorFridge.M(" + param0 + ')');
        }
    }

    private final boolean loadGameAssets(byte param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        IndexedSprite[] var3 = null;
        Sprite[][] var4 = null;
        Sprite[][] var5 = null;
        int var6_int = 0;
        String[][] var6 = null;
        int var7 = 0;
        byte[] var2Lifetime1;
        byte[] var2Lifetime2;
        IndexedSprite[] var3Lifetime1;
        IndexedSprite[] var3Lifetime2;
        var7 = field_y;
        try {
          BoardActionSequence.clearStaticReferences(5);
          IndexedSpriteState.initializeLocalizedMenuLabels(25);
          if (HomingMissileAnimation.field_w != null) {
            if (ScavengerSpecial.field_p.ensureIndexLoaded(0) &&
              ScavengerSpecial.field_p.tryLoadGroupByName("basic", 20637)) {
              StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 0);
              if (ScavengerSpecial.field_p.ensureIndexLoaded(0) &&
                ScavengerSpecial.field_p.tryLoadGroupByName("lobby", 20637)) {
                StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 1);
                if (ClamsSpecial.field_p.ensureIndexLoaded(0) &&
                  ClamsSpecial.field_p.tryLoadGroupByName("lobby", 20637)) {
                  StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 2);
                  if (HomingMissileAnimation.field_w.ensureIndexLoaded(0) &&
                    HomingMissileAnimation.field_w.tryLoadAllGroups((byte) 120)) {
                    StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 3);
                    if (FullHealAnimation.field_B.ensureIndexLoaded(0) &&
                      FullHealAnimation.field_B.tryLoadAllGroups((byte) 105)) {
                      StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 4);
                      if (RemoveDefeatedCreatureEffect.field_l.ensureIndexLoaded(0) &&
                        RemoveDefeatedCreatureEffect.field_l.tryLoadAllGroups((byte) 113)) {
                        StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 5);
                        if (JaggrabDownloader.field_m.ensureIndexLoaded(0) &&
                          JaggrabDownloader.field_m.tryLoadAllGroups((byte) 120)) {
                          StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 6);
                          if (TextureRectangle.field_j.ensureIndexLoaded(0) &&
                            TextureRectangle.field_j.tryLoadGroupByName("basic", 20637)) {
                            StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 7);
                            if (TextureRectangle.field_j.ensureIndexLoaded(0) &&
                              TextureRectangle.field_j.tryLoadGroupByName("bacteria_components", 20637)) {
                              StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 8);
                              if (BoardTile.field_b.ensureIndexLoaded(0) &&
                                BoardTile.field_b.tryLoadGroupByName("basic", 20637)) {
                                StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 9);
                                if (SleepingStatusVisual.field_i.ensureIndexLoaded(0) &&
                                  SleepingStatusVisual.field_i.tryLoadAllGroups((byte) 123)) {
                                  StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 10);
                                  if (ContentTransitionDialog.field_U.ensureIndexLoaded(0) &&
                                    ContentTransitionDialog.field_U.tryLoadAllGroups((byte) 106)) {
                                    StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 11);
                                    if (WidgetContainer.field_y.ensureIndexLoaded(0) &&
                                      WidgetContainer.field_y.tryLoadAllGroups((byte) 115)) {
                                      StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 12);
                                      if (FoodDefinitionTableState.field_j.ensureIndexLoaded(0) &&
                                        FoodDefinitionTableState.field_j.tryLoadAllGroups((byte) 118)) {
                                        StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 13);
                                        if (MonochromeRowCache.field_j.ensureIndexLoaded(0) &&
                                          MonochromeRowCache.field_j.tryLoadAllGroups((byte) 104)) {
                                          StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 14);
                                          if (FloatingTileNumberEffect.field_h.ensureIndexLoaded(0) &&
                                            FloatingTileNumberEffect.field_h.tryLoadAllGroups((byte) 120)) {
                                            StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 15);
                                            if (LoginCredentials.field_d.ensureIndexLoaded(0) &&
                                              LoginCredentials.field_d.tryLoadAllGroups((byte) 113)) {
                                              StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 16);
                                              if (LoginPacketKind.field_f.ensureIndexLoaded(0) &&
                                                LoginPacketKind.field_f.tryLoadAllGroups((byte) 100)) {
                                                StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 17);
                                                if (FridgeControlsTutorialLesson.field_l.ensureIndexLoaded(0) &&
                                                  FridgeControlsTutorialLesson.field_l.tryLoadAllGroups((byte) 99)) {
                                                  StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 18);
                                                  if (RemoveDefeatedCreatureEffect.field_k.ensureIndexLoaded(0) &&
                                                    RemoveDefeatedCreatureEffect.field_k.tryLoadAllGroups((byte) 101)) {
                                                    StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 19);
                                                    SlowAllSpecial.refreshDialogAndFridgeState(108);
                                                    this.setLoadingProgress(78.5999984741211f, true);
                                                    this.draw((byte) 50);
                                                    StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 20);
                                                    LobbySpectateAndArchiveState.initializeArchiveServices(JaggrabDownloader.field_m, RemoveDefeatedCreatureEffect.field_l, -21201, HomingMissileAnimation.field_w, FullHealAnimation.field_B);
                                                    FoodItemPacketAndAudioSupport.setClampedAudioVolume(230, (byte) 108);
                                                    BattleSoundLoader.loadBattleSoundSamples(34);
                                                    HomingMissileAnimation.field_w = null;
                                                    this.setLoadingProgress(81.0999984741211f, true);
                                                    StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 21);
                                                    return false;
                                                  }
                                                  this.setArchiveLoadingProgress(RemoveDefeatedCreatureEffect.field_k, (byte) -6, 78.5f, 78.5999984741211f);
                                                  return false;
                                                }
                                                this.setArchiveLoadingProgress(FridgeControlsTutorialLesson.field_l, (byte) 110, 78.0999984741211f, 78.5f);
                                                return false;
                                              }
                                              this.setArchiveLoadingProgress(LoginPacketKind.field_f, (byte) -62, 78.0f, 78.0999984741211f);
                                              return false;
                                            }
                                            this.setArchiveLoadingProgress(LoginCredentials.field_d, (byte) 110, 60.79999923706055f, 78.0f);
                                            return false;
                                          }
                                          this.setArchiveLoadingProgress(FloatingTileNumberEffect.field_h, (byte) -7, 60.70000076293945f, 60.79999923706055f);
                                          return false;
                                        }
                                        this.setArchiveLoadingProgress(MonochromeRowCache.field_j, (byte) -108, 60.5f, 60.70000076293945f);
                                        return false;
                                      }
                                      this.setArchiveLoadingProgress(FoodDefinitionTableState.field_j, (byte) -121, 60.400001525878906f, 60.5f);
                                      return false;
                                    }
                                    this.setArchiveLoadingProgress(WidgetContainer.field_y, (byte) 109, 60.29999923706055f, 60.400001525878906f);
                                    return false;
                                  }
                                  this.setArchiveLoadingProgress(ContentTransitionDialog.field_U, (byte) 120, 60.0f, 60.29999923706055f);
                                  return false;
                                }
                                this.setArchiveLoadingProgress(SleepingStatusVisual.field_i, (byte) 127, 60.0f, 60.0f);
                                return false;
                              }
                              this.setArchiveGroupLoadingProgress(59.79999923706055f, BoardTile.field_b, 60.0f, -113, "basic");
                              return false;
                            }
                            this.setArchiveGroupLoadingProgress(55.5f, TextureRectangle.field_j, 59.79999923706055f, -119, "bacteria_components");
                            return false;
                          }
                          this.setArchiveGroupLoadingProgress(25.399999618530273f, TextureRectangle.field_j, 55.5f, -121, "basic");
                          return false;
                        }
                        this.setArchiveLoadingProgress(JaggrabDownloader.field_m, (byte) 115, 23.299999237060547f, 25.399999618530273f);
                        return false;
                      }
                      this.setArchiveLoadingProgress(RemoveDefeatedCreatureEffect.field_l, (byte) -100, 23.299999237060547f, 23.299999237060547f);
                      return false;
                    }
                    this.setArchiveLoadingProgress(FullHealAnimation.field_B, (byte) -91, 0.8999999761581421f, 23.299999237060547f);
                    return false;
                  }
                  this.setArchiveLoadingProgress(HomingMissileAnimation.field_w, (byte) -102, 0.6000000238418579f, 0.8999999761581421f);
                  return false;
                }
                this.setArchiveGroupLoadingProgress(0.5f, ClamsSpecial.field_p, 0.6000000238418579f, -119, "lobby");
                return false;
              }
              this.setArchiveGroupLoadingProgress(0.20000000298023224f, ScavengerSpecial.field_p, 0.5f, -115, "lobby");
              return false;
            }
            this.setArchiveGroupLoadingProgress(0.0f, ScavengerSpecial.field_p, 0.20000000298023224f, -116, "basic");
            return false;
          }
          this.setLoadingProgress(84.5999984741211f, true);
          StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 22);
          if (null != LoginPacketKind.field_f) {
            ChargeAttackEvent.loadArenaLayoutManifest(LoginPacketKind.field_f, 15);
            LoginPacketKind.field_f = null;
            return false;
          }
          this.setLoadingProgress(84.9000015258789f, true);
          StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 23);
          if (FridgeControlsTutorialLesson.field_l != null) {
            RisingStatusIconEffect.initializeChatInterfaceAssets(-64);
            FlySpecial.loadMoveAndCreatureCatalogs(FridgeControlsTutorialLesson.field_l, (byte) 2);
            CranberryAnimation.initializeBattleDefinitions(0);
            FridgeControlsTutorialLesson.field_l = null;
          }
          this.setLoadingProgress(85.30000305175781f, true);
          StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 24);
          if (null != FullHealAnimation.field_B) {
            this.draw((byte) 100);
            FullHealAnimation.field_B = null;
            TimedSpriteParticle.resetFrameTimingAndHistory(32);
            return false;
          }
          this.setLoadingProgress(85.9000015258789f, true);
          StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 25);
          if (null != JaggrabDownloader.field_m) {
            this.draw((byte) 125);
            if (SlidingFoodIcon.loadStartupMusicTracks(18)) {
              JaggrabDownloader.field_m = null;
            }
            TimedSpriteParticle.resetFrameTimingAndHistory(32);
            return false;
          }
          this.setLoadingProgress(94.0999984741211f, true);
          StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 26);
          if (LoginCredentials.field_d != null) {
            BufferedSocket.allocateFridgeModelCache(true, LoginCredentials.field_d);
            LoginCredentials.field_d = null;
            return false;
          }
          this.setLoadingProgress(94.30000305175781f, true);
          StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 27);
          if (null == BoardTile.field_b) {
            this.setLoadingProgress(99.0f, true);
            StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 30);
            if (null != SleepingStatusVisual.field_i) {
              SliderTickRenderer.loadFridgeInstructionArtwork(SleepingStatusVisual.field_i, true);
              SleepingStatusVisual.field_i = null;
              return false;
            }
            this.setLoadingProgress(99.30000305175781f, true);
            StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 31);
            if (MonochromeRowCache.field_j != null) {
              EliminateBattleTeamChange.loadFridgeModel(-167571320, MonochromeRowCache.field_j);
              MonochromeRowCache.field_j = null;
              return false;
            }
            this.setLoadingProgress(99.5999984741211f, true);
            StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 32);
            if (FloatingTileNumberEffect.field_h != null) {
              FridgeLevelManifest.setChatHuffmanCodec((byte) 18, new HuffmanCodec(FloatingTileNumberEffect.field_h.getFileByName((byte) 123, "huffman", "")));
              FloatingTileNumberEffect.field_h = null;
              TimedSpriteParticle.resetFrameTimingAndHistory(32);
              return false;
            }
            this.setLoadingProgress(99.69999694824219f, true);
            StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 33);
            DamagePopupAnimation.measureAudioOptionLabelWidth((byte) -19);
            NoisePermutationCacheEntry.initializeStartupMeshScene(-128);
            DiveBomberEvent.field_r.requestCursorVisibility((java.awt.Component) ((Object) TBomberAnimation.field_y), false, 123);
            var2_int = 0;
            if (param0 >= -117) {
              return false;
            }
            do {
              if (var2_int >= 16) {
                OhNoEvent.field_s = 0;
                ClientModeAndKeyboardState.field_m = 0;
                InterfaceFontState.setTargetFrameRate(50, -14350);
                EmailUpdateMessages.playClientMusicTrack(26219, HazmatSpecial.field_p);
                TimedSpriteParticle.resetFrameTimingAndHistory(32);
                StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(0, 34);
                CreatureOverlayEffect.checkCreatureOverlaySetupGuard(false);
                break;
              }
              LevitateSpecial.field_p[var2_int] = ClamsSpecial.createClientScreenController(19341, var2_int);
              var2_int++;
            } while (var7 == 0);
            return true;
          }
          this.draw((byte) 3);
          var2 = BoardTile.field_b.getFileByName((byte) 123, "menufont", "basic");
          var3 = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "menufont", TextureRectangle.field_j);
          LobbyJoinActionState.readRgbPalette(2, var2, 256);
          ActorAnimation.field_u = RaiseEvent.buildAntialiasedFontFromIndexedGlyphs(4676, var3, var2);
          SmallInterfaceFontState.field_c = LineNoiseOperator.buildRoundedOutlinePalettedFont(var2, 2, false, var3, 0, 0);
          SmallInterfaceFontState.field_c.field_M = FontColorPalette.field_c;
          FridgeFontState.field_l = NamedPalettedFontLoader.loadNamedPalettedBitmapFont("basic", (byte) 110, TextureRectangle.field_j, "fridgefont", BoardTile.field_b);
          TBomberEvent.installClientFont(3, FridgeFontState.field_l);
          DiveBomberAnimation.field_w = NamedPalettedFontLoader.loadNamedPalettedBitmapFont("basic", (byte) 124, TextureRectangle.field_j, "smallfridgefont", BoardTile.field_b);
          EliminateBattleTeamChange.allocateCaptionScratchSprites(DiveBomberAnimation.field_w, 1);
          TileEffectAnimation.field_j = new String[2][2];
          DiveBomberAnimation.field_w.wrapText(BattleCameraPanAnimation.field_l[0], new int[]{60}, TileEffectAnimation.field_j[0]);
          DiveBomberAnimation.field_w.wrapText(BattleCameraPanAnimation.field_l[1], new int[]{60}, TileEffectAnimation.field_j[1]);
          var2Lifetime1 = BoardTile.field_b.getFileByName((byte) 123, "tinyfont", "basic");
          var3Lifetime1 = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "tinyfont", TextureRectangle.field_j);
          CreatureActor.field_h = AlphaWidgetContainer.buildOutlinedPalettedFont(16777215, (byte) 107, var3Lifetime1, 65793, var2Lifetime1);
          CreatureActor.field_h.field_M = ChargeAttackEvent.field_w;
          HslAdjustOperator.field_k = RaiseEvent.buildAntialiasedFontFromIndexedGlyphs(4676, var3Lifetime1, var2Lifetime1);
          MidiNoteMask.field_g = ClamsSpecial.loadNamedArchiveResource("midfont", TextureRectangle.field_j, -50, "basic", BoardTile.field_b);
          var2Lifetime2 = BoardTile.field_b.getFileByName((byte) 123, "arenafont", "basic");
          var3Lifetime2 = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "arenafont", TextureRectangle.field_j);
          AnimatedSpriteParticle.field_t = AlphaWidgetContainer.buildOutlinedPalettedFont(16777215, (byte) 107, var3Lifetime2, 65793, var2Lifetime2);
          AnimatedSpriteParticle.field_t.field_M = ChargeAttackEvent.field_w;
          BattleCameraPanAnimation.loadCreaturePartAndUiSprites(TextureRectangle.field_j, false);
          ReportReasonDialog.field_zb = SpriteTileOperator.loadTrimmedNineSliceFramesByName((byte) -127, TextureRectangle.field_j, "basic", "generic_frame");
          NumericDateInputWidget.field_J = SpriteTileOperator.loadTrimmedNineSliceFramesByName((byte) -123, TextureRectangle.field_j, "basic", "generic_frame");
          AchievementArtworkAndStatusEffects.field_a = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(TextureRectangle.field_j, -8845, "basic", "achievements_large");
          FridgeFoodIconWidget.field_yb = BoardMessagePanel.loadFirstRgbSpriteByName("basic", ScavengerSpecial.field_p, 71, "unachieved");
          InvertOperator.field_l = BoardMessagePanel.loadFirstRgbSpriteByName("basic", ScavengerSpecial.field_p, 84, "orbcoin");
          FullHealSpecial.padSpriteToFourPixelAlignment((byte) -33, FridgeFoodIconWidget.field_yb);
          FullHealSpecial.padSpriteToFourPixelAlignment((byte) -33, InvertOperator.field_l);
          TriangleRasterizer.setTextureProvider(new CachedRasterTextureProvider(WidgetContainer.field_y, FoodDefinitionTableState.field_j, ContentTransitionDialog.field_U, 32, false));
          SleepSpecial.field_p = new Sprite(32, 32);
          SleepSpecial.field_p.bindAsRenderTarget();
          InvertOperator.field_l.drawScaledAveraged(0, 0, 32, 32);
          ProgressDialog.field_U.setAsRasterTarget((byte) -97);
          InvertOperator.field_l = null;
          var4 = new Sprite[1 + FreezerAssetLoader.field_o.length][];
          var5 = new Sprite[1 + FreezerAssetLoader.field_o.length][];
          var6_int = 0;
          while (FreezerAssetLoader.field_o.length > var6_int) {
            if (null != FreezerAssetLoader.field_o[var6_int]) {
              var4[var6_int] = CubicBezierCurve.loadRgbSpriteFramesByName("basic", FreezerAssetLoader.field_o[var6_int], TextureRectangle.field_j, -113);
              var5[var6_int] = null;
              if (var7 != 0) {
                var4[var6_int] = null;
                var5[var6_int] = null;
              }
            } else {
              var4[var6_int] = null;
              var5[var6_int] = null;
            }
            var6_int++;
            if (var7 == 0) {
              continue;
            }
            break;
          }
          var6 = CreatureSpriteRenderer.field_y;
          FridgeTutorialAndAssetState.configureLobbyInterfaceResources(InsanoSauceAnimation.field_y, -1, ScavengerSpecial.field_p, CreatureSpriteRenderer.field_y, ShapeRasterState.field_c, TileCaptureFlash.field_j, FrameAndConfirmButtonPainter.field_b, 4, RemoveDefeatedCreatureEffect.field_k, ClamsSpecial.field_p, var6, var4, true, var5, 5);
          LobbyGameLogoState.field_l = BoardMessagePanel.loadFirstRgbSpriteByName("basic", TextureRectangle.field_j, -99, "lobby_game_logo");
          LobbyEntryStyleAndIconState.initializeLobbyChatHistory(200, (byte) -89);
          SpecialEvent.setClientResourceArchives(-114, ScavengerSpecial.field_p, ClamsSpecial.field_p);
          BagpipeAnimation.initializeMembershipOffer(0, FridgeRoutePlanner.field_n, 0, 16777215, 0, (java.applet.Applet) (this));
          TextureRectangle.field_j = null;
          BoardTile.field_b = null;
          ClamsSpecial.field_p = null;
          TimedSpriteParticle.resetFrameTimingAndHistory(32);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "BachelorFridge.J(" + param0 + ')');
        }
    }

    final void update(byte param0) {
        int stackIn_11_1 = 0;
        boolean stackIn_12_2 = false;
        boolean stackIn_74_1 = false;
        boolean stackIn_120_0 = false;
        int stackIn_223_0 = 0;
        int stackIn_223_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        CircleSectorRasterizer var3_ref_cfa = null;
        int[] var3_ref_int__ = null;
        int[] var4_ref_int__ = null;
        int var4 = 0;
        ChatComposerAndPacketNode[] var4_ref_jna__ = null;
        BitPacketBuffer var5_ref_pf = null;
        int[] var5_ref_int__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = field_y;
        try {
          GasCloudAnimation.getClientInputTick(30);
          FridgeFoodInstructionText.field_l = FridgeCreature.getInputTickCount(-93);
          if (null != GameOptionValueList.field_c &&
            GameOptionValueList.field_c.field_f) {
            FridgeRoutePlanner.leaveFullscreen((byte) 108);
            BananarangSpecial.refreshLobbyPopupIfVisible(4);
          }
          stackIn_11_1 = -30;
          stackIn_12_2 = (null != GameOptionValueList.field_c);
          this.serviceFramework(stackIn_11_1, stackIn_12_2);
          if (QuarterWaveTrigTable.field_a) {
            this.openGameArchives(11);
            QuarterWaveTrigTable.field_a = false;
          }
          ResourceArchive.field_b = ResourceArchive.field_b + 1;
          var2_int = 89 % ((40 - param0) / 49);
          if (LoginRetryGate.isLoginRetryDeferred(63)) {
            if (!SnowAnimation.field_z) {
              DiveBomberEvent.field_r.requestCursorVisibility((java.awt.Component) ((Object) TBomberAnimation.field_y), true, 124);
              SnowAnimation.field_z = true;
            }
            this.updateLoginFlow(10);
            if (LoginRetryGate.isLoginRetryDeferred(106)) {
              return;
            }
          }
          if (ZombiesSpecial.field_r && (OrbitingCreatureHighlight.field_i != TBomberAnimation.field_y ||
            SnowAnimation.field_z)) {
            DiveBomberEvent.field_r.requestCursorVisibility((java.awt.Component) ((Object) TBomberAnimation.field_y), false, 124);
            OrbitingCreatureHighlight.field_i = TBomberAnimation.field_y;
            SnowAnimation.field_z = false;
          }
          boolean decompiledFrameRemainder0 = true;
          if (ZombiesSpecial.field_r) {
            if (!BattleUpdate.hasPendingAccountNavigation(true)) {
              DelayedGamePacket.pollAccountStateRefresh((byte) -117);
              decompiledFrameRemainder0 = (var8 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (PasswordSubstringAndLoginState.isMenuOverlayVisible(23864)) {
                if (GreenCreatureParticleBurst.field_k == GreenCreatureParticleBurst.field_l) {
                  var3 = PlayerRoster.pollMenuAction(true);
                  switch (var3) {
                    case 2:
                      FridgeRoutePlanner.leaveFullscreen((byte) 109);
                    default:
                      break;
                    case 4:
                      LabeledWidgetContainer.field_L = true;
                      LeaderboardAndTutorialState.setClientTransitionTarget(0, MemberAccessMessages.field_a, false);
                      if (var8 == 0) {
                        break;
                      }
                    case 3:
                      AccountDialogAndTextJoinState.resetAccountDialogTheme(true, false);
                      break;
                  }
                  this.updateGameAndMenuState(true, (byte) 91);
                  decompiledFrameRemainder0 = (var8 != 0);
                }
                if (decompiledFrameRemainder0) {
                  this.updateGameAndMenuState(false, (byte) 93);
                  decompiledFrameRemainder0 = (var8 != 0);
                }
              }
              if (decompiledFrameRemainder0) {
                if (MatchStatisticsAccumulator.scheduleSessionReconnect(15000)) {
                  stackIn_74_1 = (GameOptionValueList.field_c != null);
                  var3 = this.pollAccountUiActions(stackIn_74_1, -48);
                  if (1 == var3 ||
                    var3 == 2) {
                    if (null != GameOptionValueList.field_c) {
                      FridgeRoutePlanner.leaveFullscreen((byte) 118);
                    }
                    if (var3 == 2) {
                      ArmPetAttackEffect.openQuitPage((java.applet.Applet) (this), 59);
                    }
                  }
                  this.updateGameAndMenuState(true, (byte) 115);
                  decompiledFrameRemainder0 = (var8 != 0);
                }
                if (decompiledFrameRemainder0) {
                  if (LobbyFrameSpriteFactory.isGuestLoginPromptActive((byte) -99)) {
                    if (GreenCreatureParticleBurst.field_l == GreenCreatureParticleBurst.field_k) {
                      var3 = CreaturePoseAnimation.pollMenuSelection(2);
                      if (var3 == 1) {
                        SuperSpeedEvent.field_r = true;
                        LeaderboardAndTutorialState.setClientTransitionTarget(0, AxisScrollbar.field_Ib, false);
                      }
                      this.updateGameAndMenuState(true, (byte) 126);
                      decompiledFrameRemainder0 = (var8 != 0);
                    }
                    if (decompiledFrameRemainder0) {
                      this.updateGameAndMenuState(false, (byte) 98);
                      if (var8 != 0) {
                        this.updateGameAndMenuState(false, (byte) 125);
                        TileParticleBurst.pollAndDiscardAccountDialogAction((byte) -118, GameStartedAndIgnoreListState.field_a);
                        if (this.loadBootstrapAssets((byte) 7)) {
                          ZombiesSpecial.field_r = true;
                        }
                      }
                    }
                  } else {
                    this.updateGameAndMenuState(false, (byte) 125);
                    if (var8 != 0) {
                      TileParticleBurst.pollAndDiscardAccountDialogAction((byte) -118, GameStartedAndIgnoreListState.field_a);
                      if (this.loadBootstrapAssets((byte) 7)) {
                        ZombiesSpecial.field_r = true;
                      }
                    }
                  }
                }
              }
            }
          } else {
            TileParticleBurst.pollAndDiscardAccountDialogAction((byte) -118, GameStartedAndIgnoreListState.field_a);
            if (this.loadBootstrapAssets((byte) 7)) {
              ZombiesSpecial.field_r = true;
            }
          }
          regionExit1: {
            boolean decompiledFrameCompleted0 = true;
            if (!AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
              while (true) {
                var3_ref_cfa = (CircleSectorRasterizer) (AirstrikeEvent.field_q.removeFirst(false));
                if (var3_ref_cfa == null) {
                  break;
                }
                ConfirmEmailLabelState.enqueueAndSendResultSubmission(4, 122, var3_ref_cfa);
                if (var8 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
            }
            if (decompiledFrameCompleted0) {
              while (true) {
                stackIn_120_0 = HorizontalGradientOperator.pollIncomingGamePacket((byte) 122, GameKeyHandler.field_b);
                if (stackIn_120_0) {
                  stackIn_223_0 = IncomingGamePacketState.field_a;
                  stackIn_223_1 = 9;
                  if (var8 == 0) {
                    if (stackIn_223_0 == stackIn_223_1) {
                      StatusEffectInfo.refreshActiveClientScreen(true);
                      SliderTickRenderer.field_h = false;
                      ClientModeAndKeyboardState.field_m = 10;
                      LevitateEvent.field_s = BrickPatternOperator.field_m.readString(-84);
                      continue;
                    }
                    if (IncomingGamePacketState.field_a == 14) {
                      StatusEffectInfo.refreshActiveClientScreen(true);
                      BattleScreenBase.initializeLobbyCollections(150, WeightedCacheEntry.roundUpPowerOfTwo(-58, 4), WeightedCacheEntry.roundUpPowerOfTwo(-51, 2000), 0, TileCaptureFlash.field_j, InsanoSauceAnimation.field_y.length, TimedSpriteParticle.getIgnorePanelContent((byte) -104), StickySpecial.getContactsListWidget(true), 1024, NetworkGameClient.getLobbyGameListContent(96));
                      MusicPatch.initializeSocialListContainers(TextLayout.getLobbyContentWidget(31185), -83, TileCaptureFlash.getSocialPanelContentWidget(-31068));
                      UiWidget.field_g = true;
                      AccountConfirmationAndInputState.field_b = true;
                      SliderTickRenderer.field_h = false;
                      ClientModeAndKeyboardState.field_m = -2;
                      RisingBeamAnimation.selectMusicForClientState((byte) 22, ClientModeAndKeyboardState.field_m);
                      AirstrikeEvent.stopActiveMenuSounds(-91);
                      continue;
                    }
                    if (IncomingGamePacketState.field_a == 15) {
                      if (AccountConfirmationAndInputState.field_b) {
                        StatusEffectInfo.refreshActiveClientScreen(true);
                        FirstBattleTutorialLesson.clearOpenClientDialogs((byte) -83);
                        BattleCameraPanAnimation.clearChatHistory(13042);
                        if (FridgeViewProgressState.field_c == -3) {
                          TileEffect.startFridgeTutorialSession((byte) -88);
                          FridgeViewProgressState.field_c = 0;
                        } else {
                          PasswordSubstringAndLoginState.field_d = false;
                          DirectionalCreatureSpriteReveal.field_n = false;
                          ClientModeAndKeyboardState.field_m = 0;
                          OrbitingCreatureHighlight.field_h = false;
                          ByteStorage.field_b = true;
                          LabeledWidgetContainer.field_D = true;
                        }
                        AccountConfirmationAndInputState.field_b = false;
                        ArchiveIndex.resetFridgeTransitionState(-128);
                      }
                      WeightedObjectCache.field_a = false;
                      SliderTickRenderer.field_h = false;
                      continue;
                    }
                    if (10 == IncomingGamePacketState.field_a &&
                      AccountConfirmationAndInputState.field_b) {
                      LobbyRosterPacketHandler.readLobbyRosterPacket(-7);
                      continue;
                    }
                    if (68 == IncomingGamePacketState.field_a) {
                      var3_ref_int__ = TextLayout.createEightWordStateArray((byte) 124);
                      var4_ref_int__ = var3_ref_int__;
                      var5_ref_pf = BrickPatternOperator.field_m;
                      var6 = ((PacketBuffer) ((Object) var5_ref_pf)).readUnsignedByte(16711935);
                      var7 = 0;
                      while (var6 > var7) {
                        var4_ref_int__[var7] = ((PacketBuffer) ((Object) var5_ref_pf)).readInt(-111);
                        var7++;
                      }
                      var4_ref_int__ = var3_ref_int__;
                      var5_ref_int__ = ZombiesSpecial.field_q;
                      var6 = 0;
                      while (var6 < 8) {
                        var4_ref_int__[var6] = MissileLaunchTileReveal.bitwiseAnd(var4_ref_int__[var6], ~var5_ref_int__[var6]);
                        var6++;
                      }
                      if (GameSocketState.field_a) {
                        var4 = 0;
                        while (!(EventEffect.field_g.length <= var4)) {
                          stackIn_120_0 = FridgeViewProgressState.isPackedBitSet(var4, (byte) -66, var3_ref_int__);
                          if (stackIn_120_0) {
                            FridgeRouteNode.field_f.addLast(new IntegerValueNode(var4), true);
                          }
                          var4++;
                        }
                      }
                      var4_ref_int__ = ZombiesSpecial.field_q;
                      var5_ref_int__ = var3_ref_int__;
                      var6 = 0;
                      while (var6 < 8) {
                        var4_ref_int__[var6] = MassPoisonSpecial.bitwiseOr(var4_ref_int__[var6], var5_ref_int__[var6]);
                        var6++;
                      }
                      var4_ref_int__ = TextureLine.field_i;
                      var5_ref_int__ = var3_ref_int__;
                      var6 = 0;
                      while (var6 < 8) {
                        var4_ref_int__[var6] = MassPoisonSpecial.bitwiseOr(var4_ref_int__[var6], var5_ref_int__[var6]);
                        var6++;
                      }
                      continue;
                    }
                    if (69 == IncomingGamePacketState.field_a) {
                      if (!PendingFoodItemCount.field_f) {
                        continue;
                      }
                      CreatureBounceAnimation.field_m = new FridgePlayerProfile(BrickPatternOperator.field_m);
                      LobbyPlayerPanelAndNoiseState.updateFridgeProfileAvailabilityFlags(CreatureBounceAnimation.field_m, (byte) 125);
                      FridgeDirtLevelState.field_m = BrickPatternOperator.field_m.readUnsignedShort((byte) 65);
                      continue;
                    }
                    if (IncomingGamePacketState.field_a == 76) {
                      BrickPatternOperator.field_m.readUnsignedMedium(3);
                      BrickPatternOperator.field_m.readUnsignedMedium(3);
                      var3 = BrickPatternOperator.field_m.readUnsignedByte(16711935);
                      var4_ref_jna__ = new ChatComposerAndPacketNode[var3];
                      var5 = 0;
                      while (var5 < var3) {
                        var4_ref_jna__[var5] = TeleportEvent.readPacketNode(BrickPatternOperator.field_m, true);
                        var5++;
                      }
                      continue;
                    }
                    if (IncomingGamePacketState.field_a == 59) {
                      if (PasswordSubstringAndLoginState.field_d ||
                        DirectionalCreatureSpriteReveal.field_n) {
                        StatusEffectInfo.refreshActiveClientScreen(true);
                        PasswordSubstringAndLoginState.field_d = false;
                        DualLinkNodeHashTable.field_b = 0;
                        DirectionalCreatureSpriteReveal.field_n = false;
                        ClientModeAndKeyboardState.field_m = -2;
                        UiWidget.field_g = true;
                        OrbitingCreatureHighlight.field_h = false;
                        ByteStorage.field_b = true;
                        ArchiveIndex.resetFridgeTransitionState(-128);
                      }
                      WeightedObjectCache.field_a = false;
                      continue;
                    }
                    if (FullscreenNoticeType.handleFridgeStatePackets((byte) -102)) {
                      continue;
                    }
                    if (CrossedSineBandsOperator.handleBattleStatePacket(-124)) {
                      continue;
                    }
                    this.dispatchCommonPacket(true);
                    continue;
                  }
                } else {
                  stackIn_223_0 = 0;
                  stackIn_223_1 = 96;
                }
                ConfirmedEmailAvailabilityValidator.flushOutgoingAccountPackets(stackIn_223_0, stackIn_223_1);
                break;
              }
            }
          }
          if (UiWidget.field_g) {
            DualLinkNodeHashTable.field_b = 0;
          }
          if (FlirtAnimation.canPollAccountLoginFlow(11154)) {
            var3 = this.reconnectAndResendRequests(-127);
            if (0 == var3 ||
              var3 == 1) {
              if (1 == var3) {
                SliderTickRenderer.field_h = true;
                WeightedObjectCache.field_a = true;
              }
              if (1 != var3 ||
                var8 != 0) {
                if (OhNoEvent.field_s != -3 &&
                  OhNoEvent.field_s != 12) {
                  if (AccountConfirmationAndInputState.field_b) {
                    ByteStorage.field_b = true;
                    LabeledWidgetContainer.field_D = true;
                    OrbitingCreatureHighlight.field_h = false;
                    if (!PasswordSubstringAndLoginState.field_d) {
                      FramedMessageDialog.switchClientScreenMode(true, 0, false);
                      if (var8 != 0) {
                        LevitateEvent.field_s = GameAppletShell.field_f;
                        MatchingFieldValidator.selectClientScreen(2, 10, 0, false);
                      }
                    } else {
                      LevitateEvent.field_s = GameAppletShell.field_f;
                      MatchingFieldValidator.selectClientScreen(2, 10, 0, false);
                    }
                    StatusEffectInfo.refreshActiveClientScreen(true);
                    LevitateSpecial.field_p[OhNoEvent.field_s].onMenuEnter(false, 32);
                    AccountConfirmationAndInputState.field_b = false;
                    DirectionalCreatureSpriteReveal.field_n = false;
                    PasswordSubstringAndLoginState.field_d = false;
                    ArchiveIndex.resetFridgeTransitionState(-128);
                    if (var8 != 0) {
                      ByteStorage.field_b = true;
                      OrbitingCreatureHighlight.field_h = false;
                      FramedMessageDialog.switchClientScreenMode(true, 0, false);
                    }
                  }
                } else {
                  ByteStorage.field_b = true;
                  OrbitingCreatureHighlight.field_h = false;
                  FramedMessageDialog.switchClientScreenMode(true, 0, false);
                }
                SliderTickRenderer.field_h = false;
                WeightedObjectCache.field_a = false;
              }}
            var4 = 0;
            if (2 == var3) {
              var4 = 1;
            }
            if (LobbyChatEntry.field_f != null ||
              AccountConfirmationAndInputState.field_b ||
              SliderTickRenderer.field_h ||
              WeightedObjectCache.field_a) {
              var4 = 1;
            }
            if (!FlirtAnimation.canPollAccountLoginFlow(11154)) {
              var4 = 0;
            }
            if (var4 != 0) {
              FirstBattleTutorialLesson.beginSessionRecovery(10);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "BachelorFridge.C(" + param0 + ')');
        }
    }

    final void initialize(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.initializeFramework(70, 4, 0, 1, false, false, 2, 20);
          LobbyTimerAndSpriteDecodeState.field_a = 16711935;
          QuickChatCategoryDefinition.field_t = 2603264;
          CreatureHitFlashAnimation.field_f = 16777215;
          ScavengerSpecial.field_v = 2603264;
          NanoGameClock.field_c = 16711935;
          QuickChatPhraseArchive.field_f = 16777215;
          this.configureOptionalPacketHandlers(false, (byte) 62, true, true, false, false, false);
          GameKeyHandler.field_b[64] = 1;
          GameKeyHandler.field_b[63] = 1;
          GameKeyHandler.field_b[57] = -2;
          GameKeyHandler.field_b[79] = -2;
          GameKeyHandler.field_b[9] = -1;
          GameKeyHandler.field_b[58] = -2;
          GameKeyHandler.field_b[61] = 4;
          GameKeyHandler.field_b[84] = 1;
          GameKeyHandler.field_b[65] = 1;
          if (param0 < 50) {
            this.field_x = true;
          }
          GameKeyHandler.field_b[66] = 1;
          GameKeyHandler.field_b[69] = -2;
          GameKeyHandler.field_b[60] = 7;
          GameKeyHandler.field_b[68] = -1;
          GameKeyHandler.field_b[78] = -2;
          GameKeyHandler.field_b[70] = 8;
          GameKeyHandler.field_b[73] = -2;
          GameKeyHandler.field_b[62] = -1;
          GameKeyHandler.field_b[67] = 1;
          GameKeyHandler.field_b[82] = -2;
          GameKeyHandler.field_b[59] = 0;
          GameKeyHandler.field_b[10] = -1;
          GameKeyHandler.field_b[80] = -2;
          GameKeyHandler.field_b[76] = -2;
          GameKeyHandler.field_b[75] = 2;
          GameKeyHandler.field_b[74] = -2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "BachelorFridge.K(" + param0 + ')');
        }
    }

    static {
    }
}
