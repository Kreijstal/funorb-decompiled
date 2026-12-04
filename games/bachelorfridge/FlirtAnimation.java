/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FlirtAnimation extends EventAnimation {
    private ActorAnimation field_v;
    static LoginIdentifierType field_x;
    private FlirtEvent field_w;
    static boolean field_y;

    final static void showRemovedFromLobbyNotice(int param0) {
        String var2 = null;
        if (WhirlpoolDigest.field_b != null) {
          var2 = WhirlpoolDigest.field_b;
          String var1 = var2;
          LeaderboardRequestAndNoticeState.showStatusMessageDialog(FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var2}, MouseInputHandler.field_a), param0 ^ 9943);
          WhirlpoolDigest.field_b = null;
        }
        if (param0 != 9941) {
          field_y = false;
          return;
        }
    }

    final boolean isFinished(byte param0) {
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        if (this.field_v.isLinked((byte) -106)) {
          return false;
        }
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 >= 0) {
          if (75 != this.field_l) {
            return false;
          }
          MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 18);
          this.applyFlirtEventAnimations(-1);
          return false;
        }
        int var2 = 100 % ((71 - param0) / 47);
        this.checkFlirtAnimationGuard((byte) 28);
        return true;
    }

    final static boolean canPollAccountLoginFlow(int param0) {
        if (param0 != 11154) {
          FlirtAnimation.canPollAccountLoginFlow(122);
          if (DirectionalCreatureParticleBurst.field_j < 10) {
            return false;
          }
          if (!ChatPasswordWarningState.field_c) {
            return !BattleParticle.isLobbyConnectionReady(0) ? true : false;
          }
          return false;
        }
        if (DirectionalCreatureParticleBurst.field_j < 10) {
          return false;
        }
        if (!ChatPasswordWarningState.field_c) {
          return !BattleParticle.isLobbyConnectionReady(0) ? true : false;
        }
        return false;
    }

    final static String getVisibleTooltipText(int param0) {
        if (AnimatedSpriteParticle.field_r) {
          if (param0 != 75) {
            field_x = (LoginIdentifierType) null;
            return null;
          }
          return null;
        }
        if (BacteriumAnimation.field_i > MoveEvent.field_o) {
          if (param0 != 75) {
            field_x = (LoginIdentifierType) null;
            return null;
          }
          return null;
        }
        if (MoveEvent.field_o < BacteriumAnimation.field_i + MoveDefinition.field_i) {
          return LoginCredentialsAndAppletState.field_g;
        }
        if (param0 != 75) {
          field_x = (LoginIdentifierType) null;
          return null;
        }
        return null;
    }

    private final void checkFlirtAnimationGuard(byte param0) {
        if (param0 >= 7) {
          return;
        }
        FlirtAnimation.canPollAccountLoginFlow(-7);
    }

    public static void resetStaticState(byte param0) {
        field_x = null;
        if (param0 < -116) {
          return;
        }
        field_y = true;
    }

    final static void leaveBattleForLobby(byte param0) {
        ActiveBattleScreenState.field_c = null;
        UiComponent.field_fb = null;
        OhNoEvent.clearBattleDialogResources(34);
        LeaderboardAndTutorialState.field_b = true;
        MatchResultCreatureEntry.field_f = false;
        OrbitingCreatureHighlight.field_h = true;
        ClientModeAndKeyboardState.field_m = -3;
        if (param0 < -64) {
          FreezerAssetLoader.loadFreezerAssets((byte) -44, IterableNodeHashTable.field_a);
          LobbyChatEntry.field_f = new FridgeInterface(CreatureViewerTutorialLesson.field_l);
          RatedQueueAndKeyboardState.switchBattleMusic(0, -1);
          LobbyDialogFrameState.playLobbyInterfaceSound(0);
          return;
        }
    }

    private final void applyFlirtEventAnimations(int param0) {
        EventEffect var3;
        OrbitingCreatureHighlight var5;
        int var6;
        BattleCreature var7;
        CreatureActor var8;
        var6 = BachelorFridge.field_y;
        var7 = this.field_w.creature.resolveCreature(param0 ^ -113, this.screen.field_h);
        if (var7.isDown(param0 - 104)) {
          return;
        }
        var3 = (EventEffect) (this.field_w.effects.beginForward((byte) 90));
        CreaturePartAnimationReference.findMoveDefinitionById(116, this.field_w.moveId);
        if (param0 != -1) {
          return;
        }
        while (var3 != null) {
          if (var3 instanceof SetFriendlyEffect) {
            var8 = var3.target.resolveCreatureView(param0 ^ 27448, this.screen);
            var8.playAnimation(-1, 6);
            var5 = new OrbitingCreatureHighlight(this.screen, var8.field_s.tileX, var8.field_s.tileY, this.field_w.creature.resolveCreatureView(-27449, this.screen));
            ((TileEffect) ((Object) var5)).attachTileEffect(0);
          }
          var3.apply(var7, this.screen.field_h, 12);
          var3 = (EventEffect) (this.field_w.effects.nextForward(0));
        }
    }

    FlirtAnimation(BattleScreen param0, FlirtEvent param1) {
        super(param0, param1);
        try {
          this.field_w = param1;
          CreaturePartAnimationReference.findMoveDefinitionById(105, this.field_w.moveId);
          this.field_v = new ActorAnimation(this.screen, this.field_w.field_s.resolveCreatureView(-27449, this.screen));
          this.addChild(27799, this.field_v);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "er.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void writePackedCreatureReference(CreatureRef param0, int param1, PacketBuffer param2) {
        if (param1 < 105) {
          return;
        }
        if (param0 == null) {
          param2.writeByte(-1, 0);
          return;
        }
        try {
          param2.writeByte(param0.field_f | param0.field_g << 5, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "er.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_x = new LoginIdentifierType("usename");
    }
}
