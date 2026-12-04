/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StickyEvent extends SpecialEvent {
    int field_r;
    int field_q;

    StickyEvent(int param0, CreatureRef param1) {
        super(param0, param1);
    }

    StickyEvent(PacketBuffer param0) {
        super(param0);
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = BachelorFridge.field_y;
        try {
          this.moveId = param0.readUnsignedShort((byte) 111);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (var2_int >= 0) {
              this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
              if (var3 != 0) {
                return;
              }
              continue;
            }
            break;
          }
          this.field_r = param0.readUnsignedByte(16711935);
          this.field_q = param0.readUnsignedByte(16711935);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_12_0 = runtimeException;
          stackIn_12_1 = new StringBuilder().append("u.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final int[][] createStickyAreaPattern(byte param0) {
        int[][] var2 = null;
        RuntimeException var2_ref = null;
        int[][] stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new int[17][17];
          var2[6][7] = 1;
          var2[5][8] = 1;
          var2[6][8] = 1;
          var2[6][9] = 1;
          var2[7][6] = 1;
          var2[7][7] = 1;
          var2[8][5] = 1;
          var2[8][7] = 1;
          var2[7][9] = 1;
          var2[8][6] = 1;
          var2[7][10] = 1;
          var2[7][8] = 1;
          var2[8][11] = 1;
          var2[9][6] = 1;
          var2[8][9] = 1;
          var2[8][8] = 1;
          if (param0 != -18) {
            StickyEvent.pollLengthPrefixedAccountPacket((byte) -106);
          }
          var2[9][7] = 1;
          var2[8][10] = 1;
          var2[9][10] = 1;
          var2[9][8] = 1;
          var2[10][7] = 1;
          var2[9][9] = 1;
          var2[10][8] = 1;
          var2[10][9] = 1;
          var2[11][8] = 1;
          stackIn_4_0 = var2;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "u.C(" + param0 + ')');
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        StickyAnimation stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            this.createStickyAreaPattern((byte) 21);
          }
          stackIn_4_0 = new StickyAnimation(param1, this);
          return (AnimationNode) ((Object) stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("u.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static void loadSharedInterfaceText(boolean param0, ResourceArchive param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2618_0;
            StringBuilder stackIn_2618_1;
            String stackIn_2619_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            int var4;
            boolean param0;
            ResourceArchive param1;
            boolean finished;
            ClientTextLoader(boolean initialParam0, ResourceArchive initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2618_0 = null;
                this.stackIn_2618_1 = null;
                this.stackIn_2619_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
                this.var4 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                ManifestFileEntry.field_h = param1;
                var2 = LocalizedTextResources.readNamedClientText(17602, "loginm3");
                if (var2 != null) {
                  BoardTileShadowSprites.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loginm2");
                if (null != var2) {
                  BacteriumVerticalSlideAnimation.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loginm1");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "idlemessage20min");
                if (null != var2) {
                  RestoreBaseTileFlags.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "error_js5crc");
                if (null != var2) {
                  TileFlameBorderAnimation.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "error_js5io");
                if (null != var2) {
                  PerlinNoiseOperator.field_u = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "error_js5connect_full");
                if (var2 != null) {
                  OneEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "error_js5connect");
                if (var2 != null) {
                  CreaturePartTransform.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_gameupdated");
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_unable");
                if (null != var2) {
                  AccountNameSuggestionsAndClanText.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_ineligible");
                if (var2 != null) {
                  InterfaceFrameSprites.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "usernameprompt");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "passwordprompt");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "andagainprompt");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ticketing_read");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ticketing_ignore");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ticketing_oneunread");
                if (null != var2) {
                  ClientCanvasLayoutState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ticketing_xunread");
                if (null != var2) {
                  NoEffectSpecialAnimation.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ticketing_gotowebsite");
                if (null != var2) {
                  DualLinkNode.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ticketing_waitingformessages");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_on");
                if (var2 != null) {
                  UiWidget.field_x = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_friends");
                if (null != var2) {
                  StripedProgressWidget.field_K = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_off");
                if (null != var2) {
                  PlaceCreatureEffect.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_lobby");
                if (null != var2) {
                  FlyEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_public");
                if (var2 != null) {
                  LobbyGameRosterEntry.field_Vb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_ignore");
                if (null != var2) {
                  HailEvent.field_v = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_tips");
                if (var2 != null) {
                  ArenaBasicsTutorialLesson.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_game");
                if (null != var2) {
                  WidgetWrapper.field_B = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_private");
                if (var2 != null) {
                  CurvePoint.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_entered_game");
                if (null != var2) {
                  DisableEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_joined_your_game");
                if (var2 != null) {
                  HuffmanCodec.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_entered_other_game");
                if (var2 != null) {
                  BoardTile.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_left_lobby");
                if (null != var2) {
                  GameClock.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_lost_con");
                if (null != var2) {
                  CubicBezierCurve.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_cannot_join_full");
                if (null != var2) {
                  LobbyConnectionMessages.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_cannot_join_inprogress");
                if (null != var2) {
                  AttackOrder.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_declined_invite");
                if (var2 != null) {
                  NanoGameClock.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_withdrew_request");
                if (var2 != null) {
                  DamagePopupAnimation.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_removed");
                if (null != var2) {
                  AirstrikeProjectileAnimation.field_x = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_x_dropped_out");
                if (null != var2) {
                  PcmOutputWorker.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_entered_other_game");
                if (null != var2) {
                  InterfaceFrameSprites.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_game_is_full");
                if (var2 != null) {
                  QuarterWaveTrigTable.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_game_has_started");
                if (null != var2) {
                  GameStartedAndIgnoreListState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_you_declined_invite");
                if (null != var2) {
                  DelegatingCanvas.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_invite_withdrawn");
                if (var2 != null) {
                  SetTileTerrainEffect.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_request_declined");
                if (null != var2) {
                  DeclinedJoinRequestState.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_request_withdrawn");
                if (var2 != null) {
                  CreaturePartAnimationPose.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_all_players_have_left");
                if (null != var2) {
                  ClamsSpecial.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_lobby_name");
                if (var2 != null) {
                  DelayedGamePacket.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_lobby_rating");
                if (null != var2) {
                  CreatureMovementDefinition.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_lobby_friend_add");
                if (null != var2) {
                  BananarangAnimation.field_A = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_lobby_friend_rm");
                if (null != var2) {
                  ClampOperator.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_lobby_name_add");
                if (var2 != null) {
                  ClamsAnimation.field_z = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_lobby_name_rm");
                if (null != var2) {
                  SleepEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_lobby_location");
                if (null != var2) {
                  BomberTileDropAnimation.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gamelist_all_games");
                if (null != var2) {
                  IceTrayTopSpriteState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gamelist_status");
                if (var2 != null) {
                  MoveDefinition.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gamelist_owner");
                if (null != var2) {
                  EliminateBattleTeamChange.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gamelist_players");
                if (var2 != null) {
                  DreamsAnimation.field_z = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gamelist_avg_rating");
                if (null != var2) {
                  LobbyRatingAndInvitePrompts.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gamelist_options");
                if (var2 != null) {
                  LoginCredentials.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gamelist_elapsed_time");
                if (var2 != null) {
                  BattleCameraPanAnimation.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_play_rated");
                if (var2 != null) {
                  RatedGameAndNextLabels.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_create_unrated");
                if (var2 != null) {
                  CreatureAttackAnimation.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_options");
                if (var2 != null) {
                  IterableDualLinkDeque.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_options_whocanjoin");
                if (var2 != null) {
                  BitPacketBuffer.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_options_players");
                if (var2 != null) {
                  QueuedByteAndShortPacket.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_options_dontmind");
                if (null != var2) {
                  WhirlpoolDigest.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_options_allow_spectate");
                if (var2 != null) {
                  SauceOfFlameSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_options_ratedgametype");
                if (var2 != null) {
                  MassPoisonAnimation.field_w = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "yes");
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "no");
                if (var2 != null) {
                  MartyrDefeatAnimation.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_invite_players");
                if (null != var2) {
                  VerticalGradientOperator.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "close");
                if (null != var2) {
                  HomingMissileEvent.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "add_x_to_friends");
                if (var2 != null) {
                  ClippedThickRectangleRasterizer.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "add_x_to_ignore");
                if (null != var2) {
                  TargetedAttackEvent.field_v = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rm_x_from_friends");
                if (null != var2) {
                  BirthDateValidator.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rm_x_from_ignore");
                if (null != var2) {
                  MandelbrotOperator.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "send_pm_to_x");
                if (null != var2) {
                  DirectionalCreatureParticleBurst.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "send_qc_to_x");
                if (var2 != null) {
                  FridgeRoutePlanner.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "send_pm");
                if (var2 != null) {
                  StandardTextFieldPainter.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "invite_accept_xs_game");
                if (var2 != null) {
                  WidgetTheme.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "invite_decline_xs_game");
                if (var2 != null) {
                  QuickChatCategoryArchive.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "join_xs_game");
                if (null != var2) {
                  ChangeAllCreaturesHealthEffect.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "join_request_xs_game");
                if (null != var2) {
                  LobbyJoinActionState.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "join_withdraw_request_xs_game");
                if (var2 != null) {
                  MidiNote.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gameopt_kick_x_from_this_game");
                if (var2 != null) {
                  FlyCaptureAnimation.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gameopt_withdraw_invite_to_x");
                if (null != var2) {
                  HailAnimation.field_w = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gameopt_accept_x_into_game");
                if (null != var2) {
                  BattleState.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gameopt_reject_x_from_game");
                if (var2 != null) {
                  CreatureProfile.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_gameopt_invite_x_to_game");
                if (null != var2) {
                  FloatingNotice.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "report_x_for_abuse");
                if (null != var2) {
                  LoginPacketKind.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unable_to_send_message_password_a");
                if (null != var2) {
                  ChatPasswordWarningState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unable_to_send_message_password_b");
                if (null != var2) {
                  SequentialTileHighlight.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_lobby_show_all");
                if (var2 != null) {
                  MonochromeRowCache.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_lobby_friends_only");
                if (null != var2) {
                  ChatVisibilityState.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_lobby_friends");
                if (var2 != null) {
                  GameOptionButton.field_wb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_lobby_hide");
                if (null != var2) {
                  BirthDateChatEnableForm.field_D = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_game_show_all");
                if (var2 != null) {
                  IntrusiveDeque.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_game_friends_only");
                if (null != var2) {
                  RatedMatchSetupPanel.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_game_friends");
                if (null != var2) {
                  GameChatAndStarterMenuState.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_game_hide");
                if (null != var2) {
                  GasCloudAnimation.field_B = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_pm_show_all");
                if (var2 != null) {
                  DateInputWidget.field_H = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_pm_friends_only");
                if (var2 != null) {
                  FoodBasketItemList.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_pm_friends");
                if (null != var2) {
                  AttackUpAllEvent.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mu_chat_invisible_and_silent_mode");
                if (null != var2) {
                  CreatureFoodSlotEntry.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "you_have_been_removed_from_xs_game");
                if (var2 != null) {
                  MouseInputHandler.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "your_rating_is_x");
                if (var2 != null) {
                  RageSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "you_are_on_x_server");
                if (var2 != null) {
                  FoodBasketWidgetState.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rated_game");
                if (var2 != null) {
                  RatedGameAndSuddenDeathLabels.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unrated_game");
                if (null != var2) {
                  UnratedGameLabelState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rated_game_tips");
                if (null != var2) {
                  ShieldEvent.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "searching_for_opponent_singular");
                if (null != var2) {
                  WeaveOperator.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "searching_for_opponents_plural");
                if (var2 != null) {
                  QuickChatPhraseArchive.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "find_opponent_singular");
                if (null != var2) {
                  ReflectionCheckRequest.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "find_opponents_plural");
                if (null != var2) {
                  ResetTileSweepTimer.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rated_game_tips_setup_singular");
                if (var2 != null) {
                  RatedMatchSetupPanel.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rated_game_tips_setup_plural");
                if (var2 != null) {
                  AttackUpAllEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waiting_to_start_hint");
                if (null != var2) {
                  FullscreenNoticeType.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "your_game");
                if (var2 != null) {
                  AccountCreationResultPanel.field_lb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "game_full");
                if (null != var2) {
                  GameFullNoticeState.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "join_requests_one");
                if (var2 != null) {
                  FridgePlayerProfile.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "join_requests_many");
                if (var2 != null) {
                  CreatureProfileDialog.field_y = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "xs_game");
                if (var2 != null) {
                  HomingMissileSpecial.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waiting_for_x_to_start_game");
                if (null != var2) {
                  LeaderboardQueryResult.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "game_options_changed");
                if (var2 != null) {
                  CreaturePoseAnimation.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "players_x_of_y");
                if (null != var2) {
                  CreaturePartTransform.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "message_lobby");
                if (var2 != null) {
                  LobbyMessageActionState.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_lobby");
                if (null != var2) {
                  QuickChatLobbyMessages.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "message_game");
                if (null != var2) {
                  ShapeRasterizerOperator.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "message_team");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_game");
                if (null != var2) {
                  PackedCreatureMesh.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "kick");
                if (null != var2) {
                  FullHealSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "inviting_x");
                if (null != var2) {
                  TimedAreaAttackAnimation.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "x_wants_to_join");
                if (null != var2) {
                  HailSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "accept");
                if (null != var2) {
                  LobbyAcceptActionState.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reject");
                if (var2 != null) {
                  MemberAccessMessages.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "invite");
                if (null != var2) {
                  SpriteState.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "status_concluded");
                if (null != var2) {
                  InterfaceFontState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "status_spectate");
                if (null != var2) {
                  LobbySpectateAndArchiveState.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "status_playing");
                if (null != var2) {
                  TileSpriteParticleAnimation.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "status_join");
                if (null != var2) {
                  BattleEffectParticle.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "status_private");
                if (null != var2) {
                  SpriteTileOperator.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "status_full");
                if (var2 != null) {
                  BoardTileType.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "players_in_game");
                if (null != var2) {
                  CreaturePartTransform.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "you_are_invited_to_xs_game");
                if (null != var2) {
                  MusicPatch.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "asking_to_join_xs_game");
                if (var2 != null) {
                  CreatureStatusCallout.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "who_can_join");
                if (null != var2) {
                  CreaturePoseAnimation.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "you_can_join");
                if (var2 != null) {
                  LobbyTabPanel.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "you_can_ask_to_join");
                if (null != var2) {
                  ShoppingBagTutorialLesson.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "you_cannot_join_in_progress");
                if (null != var2) {
                  RestoreBaseTileFlags.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "you_can_spectate");
                if (var2 != null) {
                  StatusEffectInfo.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "you_can_not_spectate");
                if (null != var2) {
                  SpectatorListState.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "spectate_xs_game");
                if (var2 != null) {
                  ClamsEvent.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hide_players_in_xs_game");
                if (var2 != null) {
                  TwoAxisScrollPane.field_wb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "show_players_in_xs_game");
                if (var2 != null) {
                  BevelOperator.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "connecting_to_friend_server_twoline");
                if (var2 != null) {
                  DamagePopupAnimation.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading");
                if (var2 != null) {
                  LobbyPlayerEntry.field_Ab = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "offline");
                if (null != var2) {
                  HomingMissileAnimation.field_y = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "multiconst_invite_only");
                if (null != var2) {
                  ClampOperator.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "multiconst_clan");
                if (null != var2) {
                  AccountNameSuggestionsAndClanText.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "multiconst_friends");
                if (var2 != null) {
                  FullscreenFocusCanvas.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "multiconst_similar_rating");
                if (var2 != null) {
                  BacteriumAnimation.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "multiconst_open");
                if (null != var2) {
                  OneEvent.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "no_options_available");
                if (var2 != null) {
                  TargetedAttackEvent.field_u = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reportabuse");
                if (null != var2) {
                  ReportAbuseLabelAndAssets.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "presstabtochat");
                if (null != var2) {
                  FoodBasketWidgetState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pressf10toquickchat");
                if (var2 != null) {
                  ContentTransitionDialog.field_eb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "dob_chatdisabled");
                if (var2 != null) {
                  CreatureStatusEffectEntry.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "dob_enterforchat");
                if (var2 != null) {
                  DreamsAnimation.field_y = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "tab_hidechattemporarily");
                if (var2 != null) {
                  FlySpecial.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "esc_cancelprivatemessage");
                if (null != var2) {
                  NanoGameClock.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "esc_cancelthisline");
                if (var2 != null) {
                  ClearTileFlagEffect.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "privatequickchat_from_x");
                if (null != var2) {
                  ColorKeyOperator.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "privatequickchat_to_x");
                if (var2 != null) {
                  EliminateBattleTeamChange.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "privatechat_blankarea_explanation");
                if (null != var2) {
                  PrivateMessagePreviewExplanation.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "publicchat_unavailable_ratedgame");
                if (var2 != null) {
                  IndexedBattleSoundAction.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "privatechat_friend_offline");
                if (var2 != null) {
                  NumericDateInputWidget.field_O = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "privatechat_friend_notlisted");
                if (var2 != null) {
                  ResetSpecial.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "chatviewscrolledup");
                if (null != var2) {
                  ClampOperator.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "thisisrunescapeclan");
                if (var2 != null) {
                  BacteriumVerticalSlideAnimation.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "thisisrunescapeclan_notowner");
                if (var2 != null) {
                  WelcomeTutorialLesson.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "runescapeclan");
                if (var2 != null) {
                  ClanLabelAndArtworkState.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rated_membersonly");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_membersonly");
                if (null != var2) {
                  LoginPanel.field_N = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_1moreratedgame");
                if (var2 != null) {
                  CurveOperator.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_moreratedgames");
                if (null != var2) {
                  CreatureMovementDefinition.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_needrating");
                if (var2 != null) {
                  MarkBattleTileChange.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_unratedonly");
                if (var2 != null) {
                  LoginIdentifierType.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_notunlocked");
                if (var2 != null) {
                  MoveEvent.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_cannotbecombined1");
                if (null != var2) {
                  SplitEvent.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_cannotbecombined2");
                if (null != var2) {
                  TileSpriteParticleAnimation.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_playernotmember");
                if (var2 != null) {
                  DualLinkDeque.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_younotmember");
                if (var2 != null) {
                  ShieldSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_playerneedsrating");
                if (var2 != null) {
                  IntrusiveNode.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_youneedrating");
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_playerneedsratedgames");
                if (var2 != null) {
                  ArenaTileAndRatedAccessState.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_youneedratedgames");
                if (null != var2) {
                  TextureCubicCurve.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_playerneeds1ratedgame");
                if (null != var2) {
                  UiComponent.field_C = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_youneed1ratedgame");
                if (var2 != null) {
                  SpiltMilkAnimation.field_w = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_playerhasntunlocked");
                if (var2 != null) {
                  VoronoiNoiseOperator.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_youhaventunlocked");
                if (null != var2) {
                  BirthDateValidator.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_trychanging1");
                if (var2 != null) {
                  TimedCreaturePoseAnimation.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_trychanging2");
                if (var2 != null) {
                  TileTargetIndicator.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_needchanging1");
                if (null != var2) {
                  LobbyDialogFrameState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_needchanging2");
                if (null != var2) {
                  NoEffectSpecialAnimation.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_mightchange");
                if (var2 != null) {
                  RangeOperator.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_playersdontqualify");
                if (null != var2) {
                  BattleSpriteParticle.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_playersdontqualify_selectgametab");
                if (var2 != null) {
                  AccountNameValidation.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_unselectedoptions");
                if (var2 != null) {
                  LinkTextWidget.field_H = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_pleaseselectoption1");
                if (var2 != null) {
                  EdgeDetectOperator.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_pleaseselectoption2");
                if (null != var2) {
                  TileOperator.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_badnumplayers");
                if (var2 != null) {
                  CreatureRef.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_inviteplayers_or_trychanging1");
                if (null != var2) {
                  LobbyInvitationMessages.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_inviteplayers_or_trychanging2");
                if (var2 != null) {
                  LobbyRatingAndInvitePrompts.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_novalidcombos");
                if (null != var2) {
                  BoardActionSequence.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameopt_pleasetrychanging");
                if (null != var2) {
                  BoardChange.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ra_title");
                if (var2 != null) {
                  ReportAbusePanel.field_D = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ra_mutethisplayer");
                if (var2 != null) {
                  FlySpecial.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ra_suggestmute");
                if (null != var2) {
                  ArrayWidgetContainer.field_z = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ra_intro");
                if (var2 != null) {
                  ReportTextField.field_D = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ra_intro_no_name");
                if (var2 != null) {
                  InsanoSauceSpecial.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                var2 = LocalizedTextResources.readNamedClientText(17602, "ra_explanation");
                if (null != var2) {
                  ReportRulesAndMenuArtworkState.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_pillar_0");
                if (null != var2) {
                  FoodItemPacketAndAudioSupport.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_0_0");
                if (var2 != null) {
                  ProceduralTextureGraph.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_0_1");
                if (var2 != null) {
                  ArenaIntroductionTutorialLesson.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_0_2");
                if (null != var2) {
                  CranberryEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_0_3");
                if (null != var2) {
                  BuffVendorEvent.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_0_4");
                if (var2 != null) {
                  FridgeFoodGroup.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_0_5");
                if (null != var2) {
                  ByteStorage.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_pillar_1");
                if (var2 != null) {
                  RageAnimation.field_y = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_1_0");
                if (null != var2) {
                  PetAttackEvent.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_1_1");
                if (var2 != null) {
                  GzipDecompressor.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_1_2");
                if (null != var2) {
                  FridgeInterface.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_1_3");
                if (var2 != null) {
                  HailSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_1_4");
                if (null != var2) {
                  DisableSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_pillar_2");
                if (null != var2) {
                  WhirlpoolDigest.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_2_0");
                if (null != var2) {
                  FloodAnimation.field_y = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_2_1");
                if (null != var2) {
                  StartupUiAndReportTextState.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rule_2_2");
                if (null != var2) {
                  RaiseSpecial.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "createafreeaccount");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "cancel");
                if (null != var2) {
                  QuickChatAndRetryState.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pleaselogintoplay");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pleaselogin");
                if (var2 != null) {
                  AxisScrollbar.field_Ib = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pleaselogin_member");
                if (null != var2) {
                  MemberAccessMessages.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "invaliduserorpass");
                if (null != var2) {
                  TeleportSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pleasetryagain");
                if (var2 != null) {
                  RetryMessageAndSearchFilterState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pleasereenterpass");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "playfreeversion");
                if (null != var2) {
                  SpecialMoveDefinition.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reloadgame");
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "toserverlist");
                if (var2 != null) {
                  MonochromeRowCache.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "tocustomersupport");
                if (null != var2) {
                  IterableNodeHashTable.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "changedisplayname");
                if (var2 != null) {
                  AccountServiceResult.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "returntohomepage");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "justplay");
                if (var2 != null) {
                  ArchiveProvider.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "justplay_excl");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login");
                if (var2 != null) {
                  RichTextLayout.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "goback");
                if (var2 != null) {
                  SuperSpeedAllAnimation.field_x = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "otheroptions");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "proceed");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "connectingtoserver");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pleasewait");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "logging_in");
                if (null != var2) {
                  LoginBrowserState.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "backtoerror");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pleasecheckinternet");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "attemptingtoreconnect");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "connectionlost_reconnecting");
                if (var2 != null) {
                  RaiseEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "connectionlost_withreason");
                if (var2 != null) {
                  LobbyRosterPanel.field_Cb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "passwordverificationrequired");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "invalidpass");
                if (var2 != null) {
                  ClamsSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "retry");
                if (null != var2) {
                  QuickChatAndRetryState.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "back");
                if (var2 != null) {
                  AchievementsMenu.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "exitfullscreenmode");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quittowebsite");
                if (var2 != null) {
                  ContentTransitionDialog.field_ab = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "connectionrestored");
                if (null != var2) {
                  LobbyConnectionMessages.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "warning_ifyouquit");
                if (var2 != null) {
                  IterableNodeHashTable.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "warning_ifyouquitorleavepage");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "resubscribe_withoutlosing_fs");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "resubscribe_withoutlosing");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "customersupport_withoutlosing_fs");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "customersupport_withoutlosing");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "js5help_withoutlosing_fs");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "js5help_withoutlosing");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "checkinternet_withoutlosing_fs");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "checkinternet_withoutlosing");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_intro");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_sameaccounttip_unnamed");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "dateofbirthprompt");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fetchingcountrylist");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "countryprompt");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "countrylisterror");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "theonlypersonalquestions");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_submittingdata");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "check");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_pleasechooseausername");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_usernameblurb");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "checkingavailability");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "checking");
                if (null != var2) {
                  FlyCaptureFollowupAnimation.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_namealreadytaken");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_sameaccounttip_named");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_nosuggestions");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alternativelygoback");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_available");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_willnowshowtermsandconditions");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fetchingterms");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "termserror");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_iagree");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_idisagree");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_pleasescrolldowntoaccept");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_linkaddress");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "openinpopupwindow");
                if (var2 != null) {
                  DuplicateFriendMessageState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create");
                if (null != var2) {
                  ShoppingBagTutorialLesson.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_pleasechooseapassword");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_passwordblurb");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_nevergivepassword");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "creatingyouraccount");
                if (var2 != null) {
                  SocketConnector.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_youmustaccept");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_passwordsdifferent");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_success");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "day");
                if (var2 != null) {
                  JaggrabDownloader.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "month");
                if (null != var2) {
                  BirthMonthSelector.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "year");
                if (null != var2) {
                  MouldyFoodIconState.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,0");
                if (var2 != null) {
                  ContentTransitionDialog.field_cb[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,1");
                if (var2 != null) {
                  ContentTransitionDialog.field_cb[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,2");
                if (null != var2) {
                  ContentTransitionDialog.field_cb[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,3");
                if (null != var2) {
                  ContentTransitionDialog.field_cb[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,4");
                if (null != var2) {
                  ContentTransitionDialog.field_cb[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,5");
                if (var2 != null) {
                  ContentTransitionDialog.field_cb[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,6");
                if (var2 != null) {
                  ContentTransitionDialog.field_cb[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,7");
                if (null != var2) {
                  ContentTransitionDialog.field_cb[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,8");
                if (var2 != null) {
                  ContentTransitionDialog.field_cb[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,9");
                if (null != var2) {
                  ContentTransitionDialog.field_cb[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,10");
                if (var2 != null) {
                  ContentTransitionDialog.field_cb[10] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "monthnames,11");
                if (null != var2) {
                  ContentTransitionDialog.field_cb[11] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_welcome");
                if (null != var2) {
                  FullHealEvent.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_u13_welcome");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_createanaccount");
                if (null != var2) {
                  MouseWheelInput.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_username");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_displayname");
                if (null != var2) {
                  DreamsAnimation.field_v = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_password");
                if (null != var2) {
                  MassPoisonSpecial.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_password_confirm");
                if (var2 != null) {
                  AccountConfirmationAndInputState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_email");
                if (var2 != null) {
                  EmailLoginLabelState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_email_confirm");
                if (null != var2) {
                  ConfirmEmailLabelState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_age");
                if (null != var2) {
                  ResourceArchive.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_u13_email");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_u13_email_confirm");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_dob");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_country");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alternatives_header");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alternatives_select");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_suggestions");
                if (null != var2) {
                  AccountNameSuggestionsAndClanText.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_more_suggestions");
                if (null != var2) {
                  ScavengerSpecial.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_select_alternative");
                if (null != var2) {
                  PassiveMoveDefinition.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_optin_news");
                if (var2 != null) {
                  FridgeFoodIconWidget.field_vb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_agreeterms");
                if (var2 != null) {
                  ZombiesAnimation.field_x = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_u13terms");
                if (null != var2) {
                  BacteriumHorizontalStepAnimation.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_username_email");
                if (var2 != null) {
                  LoginLabelAndSoundState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_username");
                if (null != var2) {
                  IntegerValueNode.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_email");
                if (null != var2) {
                  FoodBasketIconWidget.field_zb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_username_tooltip");
                if (var2 != null) {
                  TargetedAttackAnimation.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_password_tooltip");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_login_tooltip");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_create_tooltip");
                if (var2 != null) {
                  ArchiveLoadingProgress.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_justplay_tooltip");
                if (null != var2) {
                  CreatureSpriteRenderer.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_back_tooltip");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_no_displayname");
                if (var2 != null) {
                  AccountServiceResult.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_username_tooltip");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_username_hint");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_displayname_tooltip");
                if (var2 != null) {
                  FloodAnimation.field_z = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_displayname_hint");
                if (null != var2) {
                  FridgeInterface.field_u = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_password_tooltip");
                if (var2 != null) {
                  UiWidget.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_password_hint");
                if (var2 != null) {
                  BacteriumHorizontalSlideAnimation.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_password_confirm_tooltip");
                if (var2 != null) {
                  PasswordConfirmationAndNameIndex.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_email_tooltip");
                if (var2 != null) {
                  MoveEventAnimation.field_w = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_email_confirm_tooltip");
                if (var2 != null) {
                  Bzip2State.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_age_tooltip");
                if (null != var2) {
                  ColorizeOperator.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_optin_news_tooltip");
                if (null != var2) {
                  EmailUpdateMessages.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_u13_email_tooltip");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_u13_email_confirm_tooltip");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_dob_tooltip");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_country_tooltip");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_optin_tooltip");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_continue");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_username_unavailable");
                if (null != var2) {
                  FullHealAnimation.field_A = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_username_available");
                if (var2 != null) {
                  CreaturePoseInterpolator.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_namelength");
                if (null != var2) {
                  StartupTextFontState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_namechars");
                if (null != var2) {
                  TileEffectAnimation.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_nameleadingspace");
                if (var2 != null) {
                  FlirtEvent.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_doublespace");
                if (null != var2) {
                  NamedPalettedFontLoader.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_passchars");
                if (var2 != null) {
                  DateInputWidget.field_D = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_passrepeated");
                if (null != var2) {
                  HorizontalGradientOperator.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_passlength");
                if (var2 != null) {
                  AirstrikeAnimation.field_E = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_passcontainsname");
                if (null != var2) {
                  BuffVendorEvent.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_passcontainsemail");
                if (var2 != null) {
                  PasswordEmailWarningState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_passcontainsname_partial");
                if (null != var2) {
                  LinkWidgetRenderer.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_checkname");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_invalidemail");
                if (var2 != null) {
                  ScoringTileFlash.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_email_unavailable");
                if (var2 != null) {
                  CranberrySpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_invaliddate");
                if (var2 != null) {
                  FishRainSpecial.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_invalidage");
                if (null != var2) {
                  BacteriumHorizontalSlideAnimation.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_yearrange");
                if (null != var2) {
                  TextureShape.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_alert_mismatch");
                if (var2 != null) {
                  LobbyRosterPacketHandler.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_passwordvalid");
                if (var2 != null) {
                  FlySpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_emailvalid");
                if (var2 != null) {
                  Bzip2State.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "create_account_success");
                if (var2 != null) {
                  DefeatedCreatureEntry.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "invalid_name");
                if (var2 != null) {
                  CreatureProfileDialog.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "cannot_add_yourself");
                if (null != var2) {
                  WrappedAngleInterpolator.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unable_to_add_friend");
                if (null != var2) {
                  ShapeRasterizerOperator.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unable_to_add_ignore");
                if (var2 != null) {
                  DreamsEvent.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unable_to_delete_friend");
                if (var2 != null) {
                  MenuAndFriendRemovalState.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unable_to_delete_ignore");
                if (var2 != null) {
                  BattleParticle.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "friendlistfull");
                if (null != var2) {
                  MultiplayerAccessMessages.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "friendlistdupe");
                if (null != var2) {
                  DuplicateFriendMessageState.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "friendnotfound");
                if (var2 != null) {
                  OneSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ignorelistfull");
                if (null != var2) {
                  HoveringStatusVisual.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ignorelistdupe");
                if (null != var2) {
                  ByteStorage.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ignorenotfound");
                if (null != var2) {
                  GameStartedAndIgnoreListState.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "removeignorefirst");
                if (null != var2) {
                  ArenaIntroductionTutorialLesson.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "removefriendfirst");
                if (null != var2) {
                  MembershipBenefitsCaptionState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "enterfriend_add");
                if (null != var2) {
                  ColoredTilePulseEffect.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "enterfriend_del");
                if (var2 != null) {
                  GameStartedAndIgnoreListState.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "enterignore_add");
                if (null != var2) {
                  SuperSpeedAllSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "enterignore_del");
                if (var2 != null) {
                  TextureSampleOperator.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "text_removed_from_game");
                if (null != var2) {
                  GameAppletShell.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "text_lobby_pleaselogin_free");
                if (null != var2) {
                  MultiplayerAccessMessages.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "opengl");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "sse");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "purejava");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_graphics");
                if (null != var2) {
                  TileEffect.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_models");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_fonts");
                if (var2 != null) {
                  LoadingBackdropAndFoodLabels.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_soundeffects");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_music");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_instruments");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_levels");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_extradata");
                if (var2 != null) {
                  AirstrikeSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_languages");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_textures");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "waitingfor_animations");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_graphics");
                if (var2 != null) {
                  FoodBasketItemList.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_models");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_fonts");
                if (null != var2) {
                  BevelOperator.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_soundeffects");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_music");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_instruments");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_levels");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_extradata");
                if (null != var2) {
                  SetFriendlyEffect.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_languages");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_textures");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "loading_animations");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unpacking_graphics");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unpacking_models");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unpacking_soundeffects");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unpacking_music");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unpacking_levels");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unpacking_languages");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unpacking_animations");
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unpacking_toolkit");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "instructions");
                if (null != var2) {
                  InstructionsCaptionState.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "tutorial");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "playtutorial");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "sound_colon");
                if (null != var2) {
                  HomingMissileSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "music_colon");
                if (var2 != null) {
                  BananarangSpecial.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fullscreen");
                if (var2 != null) {
                  GasCloudEvent.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "screensize");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "highscores");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rankings");
                if (null != var2) {
                  WelcomeTutorialLesson.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "achievements");
                if (var2 != null) {
                  InvertOperator.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "achievementsthisgame");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "achievementsthissession");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "watchintroduction");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quit");
                if (var2 != null) {
                  WidgetWrapper.field_y = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "login_createaccount");
                if (var2 != null) {
                  SuperSpeedAnimation.field_x = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "tohighscores");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "returntomainmenu");
                if (null != var2) {
                  BattleVictoryWarningAndAssets.field_f = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "returntopausemenu");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "returntooptionsmenu_notpaused");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mainmenu");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pausemenu");
                if (null != var2) {
                  BananarangAnimation.field_E = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "optionsmenu_notpaused");
                if (var2 != null) {
                  MassPoisonSpecial.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "menu");
                if (null != var2) {
                  MenuAndFriendRemovalState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "selectlevel");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "nextlevel");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "startgame");
                if (var2 != null) {
                  SplitEvent.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "newgame");
                if (null != var2) {
                  CreatureBounceAnimation.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "resumegame");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "resumetutorial");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "skip");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "skiptutorial");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "skipending");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "restartlevel");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "endtest");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "endgame");
                if (var2 != null) {
                  WeightedCacheEntry.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "endtutorial");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ok");
                if (null != var2) {
                  LeaderboardQueryResult.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "on");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "off");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "previous");
                if (var2 != null) {
                  BagpipeSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "prev");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "next");
                if (null != var2) {
                  RatedGameAndNextLabels.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_colon");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hotseatmultiplayer");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "entermultiplayerlobby");
                if (null != var2) {
                  BoundedRandomAccessFile.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "singleplayergame");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "returntogame");
                if (var2 != null) {
                  QuickChatPhraseArchive.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "endgameresign");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "offerdraw");
                if (var2 != null) {
                  SuperSpeedAllAnimation.field_w = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "canceldraw");
                if (var2 != null) {
                  ClampOperator.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "acceptdraw");
                if (null != var2) {
                  RandomBrickOperator.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "resign");
                if (null != var2) {
                  EffectBatchAnimation.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "returntolobby");
                if (var2 != null) {
                  ArmPetAttackEffect.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "cont");
                if (var2 != null) {
                  ShapeRasterState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "continue_spectating");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "messages");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_fastest");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_medium");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_best");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_directx");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_opengl");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_java");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_quality_high");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_quality_low");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_mode");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_quality");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mode");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quality");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "keys");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "objective");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "currentobjective");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pressescforpausemenu");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pressescforpausemenuortoskiptutorial");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pressescforoptionsmenu_doesntpause");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pressescforoptionsmenu_doesntpause_short");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "powerups");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "latestlevel_suffix");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unreachedlevel_name");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unreachedlevel_cannotplayreason");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unreachedlevel_cannotplayreason_shorter");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unreachedworld_cannotplayreason");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "memberslevel_name");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "memberslevel_cannotplayreason");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "membersworld_cannotplayreason");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unreachedlevel_createtip");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unreachedlevel_createtip_line1");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unreachedlevel_createtip_line2");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "unreachedlevel_logintip");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "memberslevel_logintip");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "displayname_none");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "levelxofy1");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "levelxofy2");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "levelxofy");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ingame_level");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mouseoveranicon");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "notyetachieved");
                if (var2 != null) {
                  QuarterWaveTrigTable.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "achieved");
                if (var2 != null) {
                  DualLinkNode.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "orbpoints");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "orbcoins");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "orbpoints_colon");
                if (var2 != null) {
                  IceTrayTopSpriteState.field_a = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "orbcoins_colon");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "achieved_colon_description");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "secretachievement");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "no_highscores");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_name");
                if (var2 != null) {
                  BuffVendorAnimation.field_z = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_level");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_fromlevel");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_tolevel");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_score");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_end");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "ingame_score");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "score_colon");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_leavegame");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_offerrematch");
                if (null != var2) {
                  TileFlameBorderAnimation.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_offerrematch_unrated");
                if (null != var2) {
                  IntrusiveDequeCursor.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_acceptrematch");
                if (null != var2) {
                  EliminateBattleTeamChange.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_acceptrematch_unrated");
                if (var2 != null) {
                  IterableNodeHashTable.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_cancelrematch");
                if (null != var2) {
                  IncomingSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_cancelrematch_unrated");
                if (null != var2) {
                  BoxShadowSpriteState.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_rematchnewgame");
                if (null != var2) {
                  MissileLaunchTileReveal.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_rematchnewgame_unrated");
                if (null != var2) {
                  ShapeRasterizerOperator.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_x_wantstodraw");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_x_offersrematch");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_x_offersrematch_unrated");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_youofferrematch");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_youofferrematch_unrated");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_youofferdraw");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_youresigned");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_youresigned_rematch");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_x_hasresignedandleft");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_x_hasresigned_rematch");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_x_hasresigned");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_x_hasleft");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_x_haswon");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_youhavewon");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_gamedrawn");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_timeremaining");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_x_turn");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_yourturn");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "gameover");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_hidechat");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_showchat_nounread");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_showchat_unread1");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mp_showchat_unread2");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "click_to_quickchat");
                if (param0) {
                  StickyEvent.loadSharedInterfaceText(true, (ResourceArchive) null);
                }
                if (var2 != null) {
                  LineNoiseOperator.field_m = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "autorespond");
                if (null != var2) {
                  VerticalGradientOperator.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_help");
                if (null != var2) {
                  PizzaPartySpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_help_title");
                if (null != var2) {
                  BacteriumVerticalSlideAnimation.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_help,0");
                if (var2 != null) {
                  MenuSelectionState.field_d[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_help,1");
                if (null != var2) {
                  MenuSelectionState.field_d[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_help,2");
                if (null != var2) {
                  MenuSelectionState.field_d[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_help,3");
                if (var2 != null) {
                  MenuSelectionState.field_d[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_help,4");
                if (null != var2) {
                  MenuSelectionState.field_d[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_help,5");
                if (null != var2) {
                  MenuSelectionState.field_d[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_keys,0");
                if (var2 != null) {
                  LoginExtraTextState.field_l[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_keys,1");
                if (var2 != null) {
                  LoginExtraTextState.field_l[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_keys,2");
                if (var2 != null) {
                  LoginExtraTextState.field_l[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_keys,3");
                if (var2 != null) {
                  LoginExtraTextState.field_l[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_keys,4");
                if (null != var2) {
                  LoginExtraTextState.field_l[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "quickchat_shortcut_keys,5");
                if (var2 != null) {
                  LoginExtraTextState.field_l[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "keychar_the_character_under_questionmark");
                if (var2 != null) {
                  DirectionalCreatureSpriteReveal.field_l = AttackEvent.decodeCp1252Byte(var2[0], (byte) -80);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rating_noratings");
                if (null != var2) {
                  QuickChatLobbyMessages.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rating_rating");
                if (var2 != null) {
                  BananarangSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rating_played");
                if (var2 != null) {
                  IntPoint.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rating_won");
                if (var2 != null) {
                  EliminatePlayerChange.field_n = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rating_lost");
                if (var2 != null) {
                  FridgeStainPlacement.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rating_drawn");
                if (null != var2) {
                  LevitateSpecial.field_q = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "benefits_fullscreen");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "benefits_noadverts");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "benefits_price");
                if (null != var2) {
                  Crc32Table.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "members_expansion_benefits,0");
                if (null != var2) {
                  ArenaIntroductionTutorialLesson.field_n[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "members_expansion_benefits,1");
                if (var2 != null) {
                  ArenaIntroductionTutorialLesson.field_n[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "members_expansion_benefits,2");
                if (var2 != null) {
                  ArenaIntroductionTutorialLesson.field_n[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "members_expansion_price_top");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "members_expansion_price_bottom");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_lost_seq,0");
                if (null != var2) {
                  SoundCache.field_e[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_lost_seq,1");
                if (var2 != null) {
                  SoundCache.field_e[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_lost_seq,2");
                if (var2 != null) {
                  SoundCache.field_e[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_lost_seq,3");
                if (var2 != null) {
                  SoundCache.field_e[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_lost");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_restored");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_please_check");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_wait");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_retry");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_resume");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_or");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_exitfs");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_exitfs_quit");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_quit");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_check_fs");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "reconnect_check_nonfs");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_accept_beforeaccept");
                if (var2 != null) {
                  AirstrikeEvent.field_s = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_button_accept");
                if (null != var2) {
                  StampedeSpecial.field_r = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_accept_afteraccept");
                if (var2 != null) {
                  BattleUpdate.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_button_cancel");
                if (var2 != null) {
                  LoginIdentifierType.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_accept_aftercancel");
                if (var2 != null) {
                  GameAppletShell.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_accept_countdown_sing");
                if (var2 != null) {
                  TextLayout.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_accept_countdown_pl");
                if (var2 != null) {
                  BattleResultsTutorialLesson.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_nonmember");
                if (null != var2) {
                  ChatInputPrompt.field_wb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_button_close");
                if (null != var2) {
                  EmailUpdateMessages.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_button_members");
                if (var2 != null) {
                  IsaacRandom.field_h = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_unavailable");
                if (null != var2) {
                  EliminatePlayerChange.field_o = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_unavailable_try_signed_applet");
                if (null != var2) {
                  LineNoiseOperator.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_focus");
                if (var2 != null) {
                  PlaceCreatureEffect.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_focus_or_resolution");
                if (var2 != null) {
                  ProxySocketConnector.field_e = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_timeout");
                if (var2 != null) {
                  BoxBlurOperator.field_l = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "fs_button_tryagain");
                if (null != var2) {
                  DiveBomberSpecial.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_ui_fs_countdown");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mb_caption_title");
                if (null != var2) {
                  MembershipBenefitsCaptionState.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mb_including_gamename");
                if (var2 != null) {
                  FoodBasketIconWidget.field_wb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mb_full_access_1");
                if (var2 != null) {
                  LevitateAnimation.field_x = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mb_full_access_2");
                if (null != var2) {
                  BacteriumLandingAnimation.field_k = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mb_achievement_count_1");
                if (var2 != null) {
                  NoEffectSpecialAnimation.field_p = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mb_achievement_count_2");
                if (var2 != null) {
                  FloatingNotice.field_i = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mb_exclusive_1");
                if (var2 != null) {
                  MatchingFieldValidator.field_g = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mb_exclusive_2");
                if (var2 != null) {
                  LobbyPlayerEntry.field_Lb = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "me_extra_benefits");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_friend_tip");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_friend_tip_multi");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_mode_name,0");
                if (null != var2) {
                  DebouncedFieldValidator.field_a[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_mode_name,1");
                if (var2 != null) {
                  DebouncedFieldValidator.field_a[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "hs_mode_name,2");
                if (var2 != null) {
                  DebouncedFieldValidator.field_a[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rating_mode_name,0");
                if (var2 != null) {
                  FoodItemPacketAndAudioSupport.field_b[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rating_mode_name,1");
                if (var2 != null) {
                  FoodItemPacketAndAudioSupport.field_b[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rating_mode_long_name,0");
                if (var2 != null) {
                  DirectionalCreatureSpriteReveal.field_i[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "rating_mode_long_name,1");
                if (null != var2) {
                  DirectionalCreatureSpriteReveal.field_i[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_config_fixed_size");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_config_resizable");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_config_fullscreen");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_config_done");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_config_apply");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_config_title");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_config_instruction");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "graphics_config_need_memory");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "pleasewait_dotdotdot");
                if (null != var2) {
                  QuickChatMenuRoot.field_b = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "serviceunavailable");
                if (var2 != null) {
                  ViewportSizingController.field_d = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "createtouse");
                if (var2 != null) {
                  BirthDateChatEnableForm.field_E = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "achievementsoffline");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "warning");
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "DEFAULT_PLAYER_NAME");
                if (null != var2) {
                  NetworkArchiveRequest.field_t = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin1");
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin2,1");
                if (null != var2) {
                  AlternateUsernameCredentials.field_h[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin2,2");
                if (null != var2) {
                  AlternateUsernameCredentials.field_h[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin2,3");
                if (var2 != null) {
                  AlternateUsernameCredentials.field_h[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin2,4");
                if (null != var2) {
                  AlternateUsernameCredentials.field_h[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin2,5");
                if (null != var2) {
                  AlternateUsernameCredentials.field_h[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin2,6");
                if (null != var2) {
                  AlternateUsernameCredentials.field_h[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin2,7");
                if (null != var2) {
                  AlternateUsernameCredentials.field_h[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin3,1");
                if (null != var2) {
                  GasCloudAnimation.field_v[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin3,2");
                if (var2 != null) {
                  GasCloudAnimation.field_v[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin3,3");
                if (null != var2) {
                  GasCloudAnimation.field_v[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin3,4");
                if (null != var2) {
                  GasCloudAnimation.field_v[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin3,5");
                if (null != var2) {
                  GasCloudAnimation.field_v[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin3,6");
                if (var2 != null) {
                  GasCloudAnimation.field_v[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin3,7");
                if (var2 != null) {
                  GasCloudAnimation.field_v[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "discard");
                if (null != var2) {
                  CreaturePartAnimationPose.field_c = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin4,1");
                if (null != var2) {
                  AnimationNode.field_g[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin4,2");
                if (null != var2) {
                  AnimationNode.field_g[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin4,3");
                if (var2 != null) {
                  AnimationNode.field_g[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin4,4");
                if (var2 != null) {
                  AnimationNode.field_g[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin4,5");
                if (null != var2) {
                  AnimationNode.field_g[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin4,6");
                if (null != var2) {
                  AnimationNode.field_g[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin4,7");
                if (var2 != null) {
                  AnimationNode.field_g[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin_notloggedin");
                if (null != var2) {
                  TextureLine.field_j = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin_alternate,1");
                if (null != var2) {
                  HailSpecial.field_r[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin_alternate,2");
                if (var2 != null) {
                  HailSpecial.field_r[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin_alternate,3");
                if (null != var2) {
                  HailSpecial.field_r[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin_alternate,4");
                if (null != var2) {
                  HailSpecial.field_r[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin_alternate,5");
                if (null != var2) {
                  HailSpecial.field_r[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin_alternate,6");
                if (var2 != null) {
                  HailSpecial.field_r[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "mustlogin_alternate,7");
                if (null != var2) {
                  HailSpecial.field_r[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,0");
                if (null != var2) {
                  SpectatorListState.field_m[0] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,1");
                if (var2 != null) {
                  SpectatorListState.field_m[1] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,2");
                if (var2 != null) {
                  SpectatorListState.field_m[2] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,3");
                if (var2 != null) {
                  SpectatorListState.field_m[3] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,4");
                if (var2 != null) {
                  SpectatorListState.field_m[4] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,5");
                if (null != var2) {
                  SpectatorListState.field_m[5] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,6");
                if (null != var2) {
                  SpectatorListState.field_m[6] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,7");
                if (null != var2) {
                  SpectatorListState.field_m[7] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,8");
                if (var2 != null) {
                  SpectatorListState.field_m[8] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,9");
                if (null != var2) {
                  SpectatorListState.field_m[9] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,10");
                if (var2 != null) {
                  SpectatorListState.field_m[10] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,11");
                if (var2 != null) {
                  SpectatorListState.field_m[11] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, param0);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "subscription_cost_monthly,12");
                if (var2 != null) {
                  SpectatorListState.field_m[12] = ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                var2 = LocalizedTextResources.readNamedClientText(17602, "sentence_separator");
                if (null != var2) {
                  ChangeCreatureStatOrHealthEffect.decodeArchiveTextBytes(var2, false);
                }
                ManifestFileEntry.field_h = null;
            }
            void run() {
                var3 = BachelorFridge.field_y;
                try {
                  loadLoginLobbyAndChatText();
                  if (finished) return;
                  loadAccountFormsAndLoadingText();
                  if (finished) return;
                  loadMatchDisplayAndMembershipText();
                  if (finished) return;
                  loadLoginPromptsAndSubscriptionText();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2618_0 = (RuntimeException) (var2_ref);
                  stackIn_2618_1 = new StringBuilder().append("u.D(").append(param0).append(',');
                  if (param1 == null) {
                    stackIn_2619_2 = "null";
                  } else {
                    stackIn_2619_2 = "{...}";
                  }
                  throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_2618_0), ((StringBuilder) (Object) stackIn_2618_1).append(stackIn_2619_2).append(')').toString());
                }
                if (var3 != 0) {
                  var4 = GameAppletShell.field_a;
                  var4++;
                  GameAppletShell.field_a = var4;
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final static boolean pollLengthPrefixedAccountPacket(byte param0) {
        RuntimeException var1 = null;
        boolean stackIn_20_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -67) {
            StickyEvent.pollLengthPrefixedAccountPacket((byte) 53);
          }
          if (-1 == CartoonExplosionAnimation.field_f) {
            if (!CreatureEvent.pollIncomingBytes(1, 0)) {
              return false;
            }
            CartoonExplosionAnimation.field_f = BrickPatternOperator.field_m.readUnsignedByte(16711935);
            BrickPatternOperator.field_m.position = 0;
          }
          if (CartoonExplosionAnimation.field_f == -2) {
            if (!CreatureEvent.pollIncomingBytes(2, param0 + 67)) {
              return false;
            }
            CartoonExplosionAnimation.field_f = BrickPatternOperator.field_m.readUnsignedShort((byte) 84);
            BrickPatternOperator.field_m.position = 0;
          }
          stackIn_20_0 = CreatureEvent.pollIncomingBytes(CartoonExplosionAnimation.field_f, 0);
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "u.B(" + param0 + ')');
        }
    }

    final void writeEventData(byte param0, PacketBuffer param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -12) {
            return;
          }
          super.writeEventData((byte) -26, param1);
          param1.writeByte(this.field_r, 0);
          param1.writeByte(this.field_q, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_7_0 = runtimeException;
          stackIn_7_1 = new StringBuilder().append("u.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        RuntimeException runtimeException = null;
        int var3_int = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 16 / ((12 - param1) / 35);
          this.creature.resolveCreature(19, param0);
          param0.applyTerrainToTileMask(0, this.field_r, this.field_q, true, this.createStickyAreaPattern((byte) -18), 30);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("u.E(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
