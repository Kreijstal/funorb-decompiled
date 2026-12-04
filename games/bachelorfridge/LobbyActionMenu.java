/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyActionMenu extends UiComponent {
    private int field_vb;
    private int[] field_Hb;
    private UiComponent field_Fb;
    private int field_Ab;
    private LobbyOptionWidget[] field_Gb;
    private int field_yb;
    private int field_Eb;
    private UiComponent field_Cb;
    static StatusEffectInfo[] field_zb;
    private int field_Bb;
    private Sprite[] field_Db;
    private int field_wb;
    private int field_xb;

    public static void releaseStatics(int param0) {
        if (param0 != 1) {
          return;
        }
        field_zb = null;
    }

    final void addTextAction(String param0, boolean param1, int param2) {
        try {
          this.field_Gb[this.field_yb] = new LobbyOptionWidget(0L, (UiComponent) null, (UiComponent) null, this.field_Cb, (Sprite) null, param0);
          this.field_Gb[this.field_yb].field_A = this.field_Db;
          this.field_Gb[this.field_yb].field_qb = param1 ? true : false;
          this.field_Gb[this.field_yb].field_Y = 1;
          this.addChildComponent(-1, this.field_Gb[this.field_yb]);
          this.field_Hb[this.field_yb] = param2;
          this.field_yb = this.field_yb + 1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "pna.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void drawClippedLine(int param0, int param1, int param2, int param3, int param4, int param5) {
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        var14 = BachelorFridge.field_y;
        if (param2 != 0) {
          return;
        }
        var6 = param3 - param4;
        var7 = -param5 + param0;
        if (var6 == 0) {
          if (var7 != 0) {
            ArchiveLoadingStep.drawClippedHorizontalLine(param0, param4, param5, param2 + 76, param1);
          }
          return;
        }
        if (var7 == 0) {
          CreatureOrder.fillClippedHorizontalRasterSpan(param1, param4, (byte) -20, param5, param3);
          return;
        }
        var12 = (var7 << 12) / var6;
        var13 = -(param4 * var12 >> 12) + param5;
        if (param4 < DualLinkNode.field_l) {
          var10 = (var12 * DualLinkNode.field_l >> 12) + var13;
          var8 = DualLinkNode.field_l;
        } else {
          if (SnowAnimation.field_x >= param4) {
            var8 = param4;
            var10 = param5;
          } else {
            var8 = SnowAnimation.field_x;
            var10 = (SnowAnimation.field_x * var12 >> 12) + var13;
          }
        }
        if (param3 >= DualLinkNode.field_l) {
          if (param3 > SnowAnimation.field_x) {
            var9 = SnowAnimation.field_x;
            var11 = var13 + (var12 * SnowAnimation.field_x >> 12);
          } else {
            var9 = param3;
            var11 = param0;
          }
        } else {
          var11 = var13 + (var12 * DualLinkNode.field_l >> 12);
          var9 = DualLinkNode.field_l;
        }
        if (SpriteTileOperator.field_q > var10) {
          var10 = SpriteTileOperator.field_q;
          var8 = (SpriteTileOperator.field_q - var13 << 12) / var12;
        } else {
          if (GreenCreatureParticleBurst.field_n < var10) {
            var8 = (GreenCreatureParticleBurst.field_n - var13 << 12) / var12;
            var10 = GreenCreatureParticleBurst.field_n;
          }
        }
        if (var11 < SpriteTileOperator.field_q) {
          var11 = SpriteTileOperator.field_q;
          var9 = (SpriteTileOperator.field_q - var13 << 12) / var12;
        } else {
          if (var11 > GreenCreatureParticleBurst.field_n) {
            var9 = (GreenCreatureParticleBurst.field_n - var13 << 12) / var12;
            var11 = GreenCreatureParticleBurst.field_n;
          }
        }
        FoodItemPacketAndAudioSupport.drawRasterLine(var10, param1, -116, var9, var11, var8);
        return;
    }

    final static void configureLobbyScreens(Sprite[][] param0, int param1, ResourceArchive param2, int param3, String[] param4, byte[] param5, byte[] param6, String[][] param7, String[] param8, boolean param9, int param10, String[] param11, Sprite[][] param12, int[] param13, String[][] param14) {
        LobbyOptionWidget[] array$0 = null;
        LobbyOptionWidget[] array$1 = null;
        LobbyOptionWidget[] array$2 = null;
        int var19 = 0;
        UiComponent stackIn_8_0;
        UiComponent stackIn_8_1;
        long stackIn_8_2;
        UiComponent stackIn_8_3;
        UiComponent stackIn_9_0 = null;
        UiComponent stackIn_9_1 = null;
        String stackIn_9_4 = null;
        RuntimeException stackIn_79_0 = null;
        StringBuilder stackIn_79_1 = null;
        String stackIn_80_2 = null;
        StringBuilder stackIn_82_1 = null;
        String stackIn_83_2 = null;
        StringBuilder stackIn_85_1 = null;
        String stackIn_86_2 = null;
        StringBuilder stackIn_88_1 = null;
        String stackIn_89_2 = null;
        StringBuilder stackIn_91_1 = null;
        String stackIn_92_2 = null;
        StringBuilder stackIn_94_1 = null;
        String stackIn_95_2 = null;
        StringBuilder stackIn_97_1 = null;
        String stackIn_98_2 = null;
        StringBuilder stackIn_100_1 = null;
        String stackIn_101_2 = null;
        StringBuilder stackIn_103_1 = null;
        String stackIn_104_2 = null;
        StringBuilder stackIn_106_1 = null;
        String stackIn_107_2 = null;
        StringBuilder stackIn_109_1 = null;
        String stackIn_110_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var15 = null;
        UiComponent var16 = null;
        int var17_int = 0;
        UiComponent var17 = null;
        int var18 = 0;
        Object var19_ref = null;
        Object var20 = null;
        int var21 = 0;
        UiComponent var23 = null;
        UiComponent var24 = null;
        int var18Lifetime1;
        int var18Lifetime2;
        int var17_intLifetime1;
        int var17_intLifetime2;
        int var17_intLifetime3;
        int var17_intLifetime4;
        var21 = BachelorFridge.field_y;
        try {
          ClientSurfaceAndLobbyLabels.field_k = param8;
          ParticleLaunchAndGameOptions.field_a = param6;
          ArchiveLoadingProgress.field_c = param13;
          IndentedTextBuilder.field_e = param0;
          CartoonExplosionAnimation.field_g = param5;
          BattleSpriteParticle.field_u = param1;
          ScavengerSpecial.field_s = param10;
          FridgeFoodInstructionText.field_p = param11;
          BattleParticle.field_f = param4;
          if (!param9) {
            return;
          }
          LobbyGameRosterEntry.field_Xb = param12;
          LobbyOptionAndEffectSprites.field_a = param14;
          ChatComposerState.field_c = param7;
          DirectionalCreatureParticleSweep.field_r = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "gameprivacy", param2, -89);
          AxisScrollbar.field_Db = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "ratedgame", param2, -81);
          GasCloudAnimation.field_H = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "opentome", param2, -78);
          EffectBatch.field_k = CubicBezierCurve.loadRgbSpriteFramesByName("lobby", "allowspectators", param2, -72);
          QuickChatCategoryArchive.field_d = new String[5];
          QuickChatCategoryArchive.field_d[0] = ClampOperator.field_m;
          QuickChatCategoryArchive.field_d[4] = OneEvent.field_s;
          QuickChatCategoryArchive.field_d[2] = FullscreenFocusCanvas.field_c;
          QuickChatCategoryArchive.field_d[3] = BacteriumAnimation.field_h;
          QuickChatCategoryArchive.field_d[1] = AccountNameSuggestionsAndClanText.field_d;
          CreatureMovementDefinition.field_o = new UiComponent(0L, (UiComponent) null);
          MembershipBenefitsCaptionState.field_a = new UiComponent(0L, EliminateBattleTeamChange.field_m, DelayedGamePacket.field_j);
          MarkBattleTileChange.field_n = new UiComponent(0L, GameConnectionBootstrap.field_a, CreatureMovementDefinition.field_m);
          LocalizedTextResources.field_m = new VerticalScrollPane(0L, new UiComponent(0L, (UiComponent) null), MatchResultBattleUpdate.field_k, MoveEventAnimation.field_y);
          CreatureMovementDefinition.field_o.addChildComponent(-1, MembershipBenefitsCaptionState.field_a);
          if (IntrusiveDeque.field_c) {
            CreatureMovementDefinition.field_o.addChildComponent(-1, MarkBattleTileChange.field_n);
          }
          CreatureMovementDefinition.field_o.addChildComponent(-1, LocalizedTextResources.field_m);
          LocalizedTextResources.field_m.field_wb.inheritComponentStyle(CreatureArtworkAndCatalogState.field_m, 11);
          LocalizedTextResources.field_m.field_wb.field_Y = 1;
          var23 = LocalizedTextResources.field_m.field_wb;
          var24 = var23;
          var24.field_N = 1;
          ArenaBasicsTutorialLesson.field_m = new UiComponent(0L, CreatureArtworkAndCatalogState.field_m);
          ArenaBasicsTutorialLesson.field_m.field_N = 1;
          LobbyAcceptActionState.field_g = new UiComponent(0L, LobbyEntryStyleAndIconState.field_a, BattleVictoryWarningAndAssets.field_f.toUpperCase());
          BoardTile.field_f = new UiComponent(0L, LobbyJoinActionState.field_o, IceTrayTopSpriteState.field_b.toUpperCase());
          SocialContactListRow.field_yb = new UiComponent(0L, SlowAllAnimation.field_v);
          MartyrDefeatAnimation.field_m = new UiComponent(0L, EliminateBattleTeamChange.field_m, MoveDefinition.field_e);
          ShieldTileAnimation.field_i = new UiComponent(0L, DisableAnimation.field_z, EliminateBattleTeamChange.field_n);
          ScavengerSpecial.field_q = new UiComponent(0L, DisableAnimation.field_z, DreamsAnimation.field_z);
          SplitSpecial.field_p = new UiComponent(0L, DisableAnimation.field_z, LobbyRatingAndInvitePrompts.field_a);
          ModalDialog.field_F = new UiComponent(0L, DisableAnimation.field_z, LoginCredentials.field_b);
          TextLinkRegion.field_l = new UiComponent(0L, GameConnectionBootstrap.field_a, BattleCameraPanAnimation.field_s);
          LobbyJoinActionState.field_n = new VerticalScrollPane(0L, new UiComponent(0L, (UiComponent) null), MatchResultBattleUpdate.field_k, MoveEventAnimation.field_y);
          RatedGameButtonState.field_a = new UiComponent(0L, TextureShape.field_b, RatedGameAndNextLabels.field_d.toUpperCase());
          RatedGameButtonState.field_a.field_u = IntrusiveDeque.field_c;
          stackIn_8_0 = null;
          stackIn_8_1 = null;
          stackIn_8_2 = 0L;
          stackIn_8_3 = TextureShape.field_b;
          if (!IntrusiveDeque.field_c) {
            stackIn_9_0 = null;
            stackIn_9_1 = null;
            stackIn_9_4 = CreatureBounceAnimation.field_o;
          } else {
            stackIn_9_0 = null;
            stackIn_9_1 = null;
            stackIn_9_4 = CreatureAttackAnimation.field_m;
          }
          BagpipeAnimation.field_y = new UiComponent(stackIn_8_2, stackIn_8_3, ((String) (Object) stackIn_9_4).toUpperCase());
          FullHealSpecial.field_r = new UiComponent(0L, (UiComponent) null);
          FullHealSpecial.field_r.addChildComponent(-1, BoardTile.field_f);
          FullHealSpecial.field_r.addChildComponent(-1, SocialContactListRow.field_yb);
          SocialContactListRow.field_yb.addChildComponent(-1, MartyrDefeatAnimation.field_m);
          SocialContactListRow.field_yb.addChildComponent(-1, ShieldTileAnimation.field_i);
          SocialContactListRow.field_yb.addChildComponent(-1, ScavengerSpecial.field_q);
          if (IntrusiveDeque.field_c) {
            SocialContactListRow.field_yb.addChildComponent(-1, SplitSpecial.field_p);
          }
          SocialContactListRow.field_yb.addChildComponent(-1, ModalDialog.field_F);
          SocialContactListRow.field_yb.addChildComponent(-1, TextLinkRegion.field_l);
          SocialContactListRow.field_yb.addChildComponent(-1, LobbyJoinActionState.field_n);
          if (IntrusiveDeque.field_c) {
            FullHealSpecial.field_r.addChildComponent(-1, RatedGameButtonState.field_a);
          }
          FullHealSpecial.field_r.addChildComponent(-1, BagpipeAnimation.field_y);
          RaiseSpecial.field_q = new UiComponent(0L, CreatureArtworkAndCatalogState.field_m);
          RaiseSpecial.field_q.field_Y = 0;
          RaiseSpecial.field_q.field_N = 1;
          BacteriumHorizontalStepAnimation.field_l = new UiComponent(0L, LoginRetryGate.field_l, LeaderboardQueryResult.field_m.toUpperCase());
          StartupStatusTranslations.field_n = new UiComponent(0L, BoundedRandomAccessFile.field_d);
          StartupStatusTranslations.field_n.addChildComponent(-1, RaiseSpecial.field_q);
          StartupStatusTranslations.field_n.addChildComponent(-1, BacteriumHorizontalStepAnimation.field_l);
          MusicVolumeAndLocalizedStartupState.field_b = new UiComponent(0L, MatchResultBattleUpdate.field_k);
          MusicVolumeAndLocalizedStartupState.field_b.inheritComponentStyle(CreatureArtworkAndCatalogState.field_m, 58);
          var16 = MusicVolumeAndLocalizedStartupState.field_b;
          MusicVolumeAndLocalizedStartupState.field_b.field_Y = 1;
          var16.field_N = 1;
          ByteStorage.field_f = new UiComponent(0L, (UiComponent) null);
          StampedeSpecial.field_t = new UiComponent(0L, CreatureArtworkAndCatalogState.field_m);
          StampedeSpecial.field_t.field_N = 1;
          FlirtEvent.field_t = new UiComponent(0L, EliminateBattleTeamChange.field_m, DelayedGamePacket.field_j);
          DirectionalCreatureParticleSweep.field_q = new UiComponent(0L, GameConnectionBootstrap.field_a, CreatureMovementDefinition.field_m);
          SnowEvent.field_q = new VerticalScrollPane(0L, new UiComponent(0L, (UiComponent) null), MatchResultBattleUpdate.field_k, MoveEventAnimation.field_y);
          ByteStorage.field_f.addChildComponent(-1, StampedeSpecial.field_t);
          ByteStorage.field_f.addChildComponent(-1, FlirtEvent.field_t);
          if (IntrusiveDeque.field_c) {
            ByteStorage.field_f.addChildComponent(-1, DirectionalCreatureParticleSweep.field_q);
          }
          ByteStorage.field_f.addChildComponent(-1, SnowEvent.field_q);
          IndexedGameOptionWidget.field_wb = new UiComponent(0L, LobbyEntryStyleAndIconState.field_a, ArmPetAttackEffect.field_i.toUpperCase());
          GzipDecompressor.field_a = new UiComponent(0L, LobbyJoinActionState.field_o);
          ArchiveNetworkClient.field_i = new UiComponent(0L, SlowAllAnimation.field_v);
          CreaturePoseEffect.field_j = new UiComponent(0L, LobbyMenuButtonStyleState.field_a, IterableDualLinkDeque.field_c.toUpperCase());
          LinkWidgetRenderer.field_b = new UiComponent[param3 + 4];
          PointerYAndBoardTileState.field_n = new LobbyOptionWidget[4 + param3][];
          LinkWidgetRenderer.field_b[0] = new UiComponent(0L, AchievementsMenu.field_n, BitPacketBuffer.field_k);
          PointerYAndBoardTileState.field_n[0] = new LobbyOptionWidget[6];
          for (var17_int = 0; var17_int < 5; var17_int++) {
            PointerYAndBoardTileState.field_n[0][var17_int + 1] = new LobbyOptionWidget(0L, HailEvent.field_r, (UiComponent) null, DefeatedCreatureEntry.field_k, DirectionalCreatureParticleSweep.field_r[var17_int], QuickChatCategoryArchive.field_d[var17_int]);
          }
          if (ArchiveLoadingProgress.field_c.length >= 2) {
            LinkWidgetRenderer.field_b[1] = new UiComponent(0L, AchievementsMenu.field_n, QueuedByteAndShortPacket.field_j);
            array$0 = new LobbyOptionWidget[ArchiveLoadingProgress.field_c.length + 1];
            PointerYAndBoardTileState.field_n[1] = array$0;
            PointerYAndBoardTileState.field_n[1][0] = new LobbyOptionWidget(0L, HailEvent.field_r, (UiComponent) null, DefeatedCreatureEntry.field_k, (Sprite) null, WhirlpoolDigest.field_j);
            for (var17_intLifetime1 = 0; ArchiveLoadingProgress.field_c.length > var17_intLifetime1; var17_intLifetime1++) {
              PointerYAndBoardTileState.field_n[1][1 + var17_intLifetime1] = new LobbyOptionWidget(0L, HailEvent.field_r, (UiComponent) null, DefeatedCreatureEntry.field_k, (Sprite) null, Integer.toString(ArchiveLoadingProgress.field_c[var17_intLifetime1]));
            }
          }
          LinkWidgetRenderer.field_b[2] = new UiComponent(0L, AchievementsMenu.field_n, SauceOfFlameSpecial.field_q);
          PointerYAndBoardTileState.field_n[2] = new LobbyOptionWidget[]{new LobbyOptionWidget(0L, HailEvent.field_r, (UiComponent) null, DefeatedCreatureEntry.field_k, (Sprite) null, WhirlpoolDigest.field_j), new LobbyOptionWidget(0L, HailEvent.field_r, (UiComponent) null, DefeatedCreatureEntry.field_k, EffectBatch.field_k[0], MartyrDefeatAnimation.field_l), new LobbyOptionWidget(0L, HailEvent.field_r, (UiComponent) null, DefeatedCreatureEntry.field_k, EffectBatch.field_k[1], ReportRulesAndMenuArtworkState.field_l)};
          if (BattleSpriteParticle.field_u > 1) {
            LinkWidgetRenderer.field_b[3] = new UiComponent(0L, AchievementsMenu.field_n, MassPoisonAnimation.field_w);
            array$1 = new LobbyOptionWidget[1 + BattleSpriteParticle.field_u];
            PointerYAndBoardTileState.field_n[3] = array$1;
            PointerYAndBoardTileState.field_n[3][0] = new LobbyOptionWidget(0L, HailEvent.field_r, (UiComponent) null, DefeatedCreatureEntry.field_k, (Sprite) null, WhirlpoolDigest.field_j);
            for (var17_intLifetime2 = 0; var17_intLifetime2 < BattleSpriteParticle.field_u; var17_intLifetime2++) {
              PointerYAndBoardTileState.field_n[3][var17_intLifetime2 + 1] = new LobbyOptionWidget(0L, HailEvent.field_r, (UiComponent) null, DefeatedCreatureEntry.field_k, (Sprite) null, BattleParticle.field_f[var17_intLifetime2]);
            }
          }
          for (var17_intLifetime3 = 0; var17_intLifetime3 < param3; var17_intLifetime3++) {
            LinkWidgetRenderer.field_b[4 + var17_intLifetime3] = new UiComponent(0L, AchievementsMenu.field_n, ClientSurfaceAndLobbyLabels.field_k[var17_intLifetime3]);
            array$2 = new LobbyOptionWidget[1 + MissileLaunchTileReveal.bitwiseAnd(255, (int) CartoonExplosionAnimation.field_g[var17_intLifetime3])];
            PointerYAndBoardTileState.field_n[var17_intLifetime3 + 4] = array$2;
            PointerYAndBoardTileState.field_n[4 + var17_intLifetime3][0] = new LobbyOptionWidget(0L, HailEvent.field_r, (UiComponent) null, DefeatedCreatureEntry.field_k, (Sprite) null, WhirlpoolDigest.field_j);
            for (var18 = 0; var18 < (CartoonExplosionAnimation.field_g[var17_intLifetime3] & 255); var18++) {
              if (IndentedTextBuilder.field_e == null) {
                var19_ref = null;
              } else {
                if (IndentedTextBuilder.field_e[var17_intLifetime3] == null) {
                  var19_ref = null;
                } else {
                  var19_ref = IndentedTextBuilder.field_e[var17_intLifetime3][var18];
                }
              }
              if (null == LobbyOptionAndEffectSprites.field_a) {
                var20 = null;
              } else {
                if (LobbyOptionAndEffectSprites.field_a[var17_intLifetime3] == null) {
                  var20 = null;
                } else {
                  var20 = LobbyOptionAndEffectSprites.field_a[var17_intLifetime3][var18];
                }
              }
              PointerYAndBoardTileState.field_n[var17_intLifetime3 + 4][var18 + 1] = new LobbyOptionWidget(0L, HailEvent.field_r, (UiComponent) null, DefeatedCreatureEntry.field_k, (Sprite) (var19_ref), (String) (var20));
            }
          }
          for (var17_intLifetime4 = 0; var17_intLifetime4 < param3 + 4; var17_intLifetime4++) {
            if (LinkWidgetRenderer.field_b[var17_intLifetime4] != null) {
              LinkWidgetRenderer.field_b[var17_intLifetime4].field_B = 11;
            }
            if (PointerYAndBoardTileState.field_n[var17_intLifetime4] != null) {
              for (var18Lifetime1 = 0; PointerYAndBoardTileState.field_n[var17_intLifetime4].length > var18Lifetime1; var18Lifetime1++) {
                if (null != PointerYAndBoardTileState.field_n[var17_intLifetime4][var18Lifetime1] &&
                  null != PointerYAndBoardTileState.field_n[var17_intLifetime4][var18Lifetime1].field_vb) {
                  PointerYAndBoardTileState.field_n[var17_intLifetime4][var18Lifetime1].field_vb.field_B = 11;
                }
              }
            }
          }
          PlayerContextMenu.field_i = new UiComponent(0L, TextureShape.field_b);
          PlaceCreatureEffect.field_j = new UiComponent(0L, TextureShape.field_b);
          VerticalScrollbar.field_yb = new UiComponent(0L, BattleEffectParticle.field_g);
          VerticalScrollbar.field_yb.inheritComponentStyle(CreatureArtworkAndCatalogState.field_m, 16);
          var17 = VerticalScrollbar.field_yb;
          VerticalScrollbar.field_yb.field_Y = 1;
          var17.field_N = 1;
          CreatureFoodSlotEntry.field_g = new UiComponent(0L, (UiComponent) null);
          CreatureFoodSlotEntry.field_g.addChildComponent(-1, GzipDecompressor.field_a);
          CreatureFoodSlotEntry.field_g.addChildComponent(-1, ArchiveNetworkClient.field_i);
          ArchiveNetworkClient.field_i.addChildComponent(-1, CreaturePoseEffect.field_j);
          for (var18Lifetime2 = 0; var18Lifetime2 < 4 + param3; var18Lifetime2++) {
            if ((var18Lifetime2 != 1 ||
              !(ArchiveLoadingProgress.field_c.length < 2)) && (var18Lifetime2 != 3 ||
              !(BattleSpriteParticle.field_u <= 1))) {
              ArchiveNetworkClient.field_i.addChildComponent(-1, LinkWidgetRenderer.field_b[var18Lifetime2]);
              for (var19 = 0; PointerYAndBoardTileState.field_n[var18Lifetime2].length > var19; var19++) {
                if (null != PointerYAndBoardTileState.field_n[var18Lifetime2][var19]) {
                  ArchiveNetworkClient.field_i.addChildComponent(-1, PointerYAndBoardTileState.field_n[var18Lifetime2][var19]);
                }
              }
            }
          }
          CreatureFoodSlotEntry.field_g.addChildComponent(-1, PlayerContextMenu.field_i);
          CreatureFoodSlotEntry.field_g.addChildComponent(-1, PlaceCreatureEffect.field_j);
          CreatureFoodSlotEntry.field_g.addChildComponent(-1, VerticalScrollbar.field_yb);
          FridgeInterface.field_f = new UiComponent(0L, FridgeFoodListState.field_c, VerticalGradientOperator.field_l.toUpperCase());
          FloatingNotice.field_h = new UiComponent(0L, LoginRetryGate.field_l, HomingMissileEvent.field_t.toUpperCase());
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var15 = decompiledCaughtException;
          stackIn_79_0 = var15;
          stackIn_79_1 = new StringBuilder().append("pna.CA(");
          if (param0 == null) {
            stackIn_80_2 = "null";
          } else {
            stackIn_80_2 = "{...}";
          }
          stackIn_82_1 = ((StringBuilder) (Object) stackIn_79_1).append(stackIn_80_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_83_2 = "null";
          } else {
            stackIn_83_2 = "{...}";
          }
          stackIn_85_1 = ((StringBuilder) (Object) stackIn_82_1).append(stackIn_83_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_86_2 = "null";
          } else {
            stackIn_86_2 = "{...}";
          }
          stackIn_88_1 = ((StringBuilder) (Object) stackIn_85_1).append(stackIn_86_2).append(',');
          if (param5 == null) {
            stackIn_89_2 = "null";
          } else {
            stackIn_89_2 = "{...}";
          }
          stackIn_91_1 = ((StringBuilder) (Object) stackIn_88_1).append(stackIn_89_2).append(',');
          if (param6 == null) {
            stackIn_92_2 = "null";
          } else {
            stackIn_92_2 = "{...}";
          }
          stackIn_94_1 = ((StringBuilder) (Object) stackIn_91_1).append(stackIn_92_2).append(',');
          if (param7 == null) {
            stackIn_95_2 = "null";
          } else {
            stackIn_95_2 = "{...}";
          }
          stackIn_97_1 = ((StringBuilder) (Object) stackIn_94_1).append(stackIn_95_2).append(',');
          if (param8 == null) {
            stackIn_98_2 = "null";
          } else {
            stackIn_98_2 = "{...}";
          }
          stackIn_100_1 = ((StringBuilder) (Object) stackIn_97_1).append(stackIn_98_2).append(',').append(param9).append(',').append(param10).append(',');
          if (param11 == null) {
            stackIn_101_2 = "null";
          } else {
            stackIn_101_2 = "{...}";
          }
          stackIn_103_1 = ((StringBuilder) (Object) stackIn_100_1).append(stackIn_101_2).append(',');
          if (param12 == null) {
            stackIn_104_2 = "null";
          } else {
            stackIn_104_2 = "{...}";
          }
          stackIn_106_1 = ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(',');
          if (param13 == null) {
            stackIn_107_2 = "null";
          } else {
            stackIn_107_2 = "{...}";
          }
          stackIn_109_1 = ((StringBuilder) (Object) stackIn_106_1).append(stackIn_107_2).append(',');
          if (param14 == null) {
            stackIn_110_2 = "null";
          } else {
            stackIn_110_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_79_0), ((StringBuilder) (Object) stackIn_109_1).append(stackIn_110_2).append(')').toString());
        }
    }

    LobbyActionMenu(LobbyActionMenu param0) {
        this(param0, param0.field_Db, param0.field_Fb, param0.field_Cb, param0.field_Eb, param0.field_xb, param0.field_vb, param0.field_Bb, param0.field_wb);
    }

    LobbyActionMenu(UiComponent param0, Sprite[] param1, UiComponent param2, UiComponent param3, int param4, int param5, int param6, int param7, int param8) {
        super(0L, param0);
        this.field_Hb = new int[256];
        this.field_Ab = -2;
        this.field_Gb = new LobbyOptionWidget[256];
        try {
          this.field_Fb = param2;
          this.field_Eb = param4;
          this.field_Db = param1;
          this.field_Cb = param3;
          this.field_Bb = param7;
          this.field_xb = param5;
          this.field_wb = param8;
          this.field_vb = param6;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "pna.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    final void layoutActionMenu(int param0, boolean param1, int param2, int param3, int param4) {
        int var10 = 0;
        int var6;
        int var7;
        int var8;
        int var9;
        int var11;
        int var7Lifetime1;
        int var8Lifetime1;
        var11 = BachelorFridge.field_y;
        if (this.field_yb == 0) {
          this.field_Gb[this.field_yb] = new LobbyOptionWidget(0L, (UiComponent) null, (UiComponent) null, this.field_Fb, (Sprite) null, TargetedAttackEvent.field_u);
          this.field_Gb[this.field_yb].field_Y = 1;
          this.addChildComponent(-1, this.field_Gb[this.field_yb]);
          this.field_Hb[this.field_yb] = -1;
          this.field_yb = this.field_yb + 1;
        }
        var6 = 0;
        for (var7 = 0; this.field_yb > var7; var7++) {
          var8 = this.field_Gb[var7].measureRowWidth(120, this.field_vb, this.field_xb);
          if (var8 > var6) {
            var6 = var8;
          }
        }
        var6 = var6 + this.field_Eb * 2;
        var7Lifetime1 = this.field_Bb + this.field_wb * this.field_yb + this.field_Bb;
        var8Lifetime1 = ResetAnimation.clampHorizontalPanelPosition(param0, var6, param2, -21264);
        if (param1) {
          this.layoutActionMenu(-23, true, -68, 36, -73);
        }
        var9 = TextureLine.clampVerticalPanelPosition(var7Lifetime1, param4, (byte) 119, param3);
        this.setBounds(var7Lifetime1, 31407, var6, var8Lifetime1, var9);
        for (var10 = 0; var10 < this.field_yb; var10++) {
          this.field_Gb[var10].layoutOptionRow(var6 - 2 * this.field_Eb, this.field_xb, this.field_wb, this.field_Eb, this.field_vb, (byte) -123, var10 * this.field_wb + this.field_Bb);
        }
    }

    final int pollSelectedAction(boolean param0, int param1) {
        int var3 = 0;
        int var4 = BachelorFridge.field_y;
        this.updateComponentTreeInput(19842, param0);
        if (!param0) {
          return -2;
        }
        for (var3 = 0; var3 < this.field_yb; var3++) {
          if (this.field_Gb[var3].field_R != 0) {
            return this.field_Hb[var3];
          }
        }
        if (param1 < 67) {
          this.field_Db = (Sprite[]) null;
        }
        if (FoodListSelectionState.field_c != 0) {
          return -1;
        }
        return this.field_Ab;
    }

    final void addIconAction(byte param0, String param1, Sprite param2, int param3) {
        try {
          this.field_Gb[this.field_yb] = new LobbyOptionWidget(0L, (UiComponent) null, (UiComponent) null, this.field_Cb, param2, param1);
          this.field_Gb[this.field_yb].field_A = this.field_Db;
          if (param0 < 8) {
            this.layoutActionMenu(63, false, -121, 19, -117);
          }
          this.field_Gb[this.field_yb].field_qb = true;
          this.field_Gb[this.field_yb].field_Y = 1;
          this.addChildComponent(-1, this.field_Gb[this.field_yb]);
          this.field_Hb[this.field_yb] = param3;
          this.field_yb = this.field_yb + 1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "pna.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final boolean cancelOnEscape(int param0) {
        if (this.field_Ab != -2) {
          return false;
        }
        if (13 == TileSpriteParticleAnimation.field_k) {
          this.field_Ab = -1;
        }
        if (param0 != 0) {
          LobbyActionMenu.configureLobbyScreens((Sprite[][]) null, -30, (ResourceArchive) null, -6, (String[]) null, (byte[]) null, (byte[]) null, (String[][]) null, (String[]) null, true, 101, (String[]) null, (Sprite[][]) null, (int[]) null, (String[][]) null);
        }
        return true;
    }

    static {
        field_zb = new StatusEffectInfo[55];
    }
}
