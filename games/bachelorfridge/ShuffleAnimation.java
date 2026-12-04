/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ShuffleAnimation extends EventAnimation {
    static long field_v;
    private boolean field_y;
    private ShuffleEvent field_x;
    private CreatureActor[] field_z;
    private boolean field_w;

    final boolean isFinished(byte param0) {
        int var2;
        int var4;
        CreatureActor var5;
        int var6;
        CreatureActor[] var7;
        int var8;
        CreatureActor[] var9;
        CreatureActor var10;
        CreatureActor var11;
        int var2Lifetime1;
        int var2Lifetime2;
        int var4Lifetime1;
        var6 = BachelorFridge.field_y;
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        if (this.field_y) {
          if (!this.field_w) {
            this.field_w = true;
            TextFieldValidator.playCreatureSound((byte) 122, 60);
          }
          var2 = 1;
          var9 = this.field_z;
          for (var4 = 0; var4 < var9.length; var4++) {
            var10 = var9[var4];
            var10.field_p = var10.field_p + 2;
            if (var10.field_p < 256) {
              var2 = 0;
            } else {
              var10.field_p = 256;
            }
          }
          if (var2 == 0) {
            return false;
          }
          this.resetShuffledCreatureAnimationProgress(0);
          return true;
        }
        if (!this.field_w) {
          this.field_w = true;
          TextFieldValidator.playCreatureSound((byte) -96, 60);
        }
        var2Lifetime1 = 1;
        var7 = this.field_z;
        var8 = 0;
        var4Lifetime1 = var8;
        while (var8 < var7.length) {
          var11 = var7[var8];
          var5 = var11;
          var11.field_p = var11.field_p + 2;
          if (0 <= var11.field_p) {
            var5.field_p = 0;
          } else {
            var2Lifetime1 = 0;
          }
          var8++;
        }
        if (var2Lifetime1 == 0) {
          return false;
        }
        this.applyShuffleTileEntries(2147483647);
        var2Lifetime2 = 108 % ((71 - param0) / 47);
        return false;
    }

    private final void resetShuffledCreatureAnimationProgress(int param0) {
        int var3 = 0;
        CreatureActor var4 = null;
        int var5 = BachelorFridge.field_y;
        CreatureActor[] var6 = this.field_z;
        CreatureActor[] var2 = var6;
        for (var3 = param0; var6.length > var3; var3++) {
          var4 = var6[var3];
          var4.field_p = 0;
        }
    }

    ShuffleAnimation(BattleScreen param0, ShuffleEvent param1) {
        super(param0, param1);
        int var3_int = 0;
        PlaceCreatureEffect var4 = null;
        int var5 = 0;
        int var7 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var5Lifetime1;
        this.field_w = false;
        try {
          this.field_x = param1;
          var3_int = this.field_x.effects.countWithOffset(0);
          this.field_z = new CreatureActor[var3_int];
          var4 = (PlaceCreatureEffect) (this.field_x.effects.beginForward((byte) 90));
          var5 = 0;
          var7 = 0;
          var5Lifetime1 = var7;
          while (var4 != null) {
            this.field_z[var7] = var4.target.resolveCreatureView(-27449, this.screen);
            this.field_z[var7].field_p = -256;
            var4 = (PlaceCreatureEffect) (this.field_x.effects.nextForward(0));
            var7++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("om.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void openChatMessageContextMenu(LobbyChatEntry param0, byte param1) {
        int stackIn_3_0 = 0;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        BattleState var5 = null;
        PlayerContextMenu var6 = null;
        String var7 = null;
        PlayerContextMenu var8 = null;
        String var9 = null;
        PlayerContextMenu var10 = null;
        String var11 = null;
        PlayerContextMenu var12 = null;
        String var13 = null;
        PlayerContextMenu var14 = null;
        try {
          if (1 == param0.field_p) {
            stackIn_3_0 = param0.field_d;
          } else {
            stackIn_3_0 = 0;
          }
          SleepEvent.openPlayerContextMenu(stackIn_3_0, (int[]) null, param0.field_a, param0.field_e, param0.field_g, param0.field_p, -113, (VerticalScrollPane) null, param0.field_h);
          if (param0.field_p == 0 &&
            !CreaturePartAnimationSequence.isDefaultChatComposerActive(-75) &&
            SnowAnimation.field_w == null &&
            EffectBatch.field_n == null) {
            if (!ToggleBoxPainter.field_j) {
              var6 = NetworkGameClient.field_u;
              var7 = LobbyMessageActionState.field_j;
              var6.field_a.addTextAction(var7, true, 14);
            }
            var8 = NetworkGameClient.field_u;
            var9 = QuickChatLobbyMessages.field_f;
            var8.field_a.addTextAction(var9, true, 20);
          }
          if (param0.field_p == 1 &&
            !CreaturePartAnimationSequence.isDefaultChatComposerActive(125) &&
            null != SnowAnimation.field_w &&
            param0.field_d == SnowAnimation.field_w.getLobbyGameId((byte) -106)) {
            if (!ToggleBoxPainter.field_j) {
              var10 = NetworkGameClient.field_u;
              var11 = ShapeRasterizerOperator.field_k;
              var10.field_a.addTextAction(var11, true, 14);
            }
            var12 = NetworkGameClient.field_u;
            var13 = PackedCreatureMesh.field_k;
            var12.field_a.addTextAction(var13, true, 20);
          }
          NetworkGameClient.field_u.addLobbyInvitationActions(true);
          NetworkGameClient.field_u.addCurrentGamePlayerActions(114, false);
          NetworkGameClient.field_u.addPlayerListAndReplyActions(param0.field_o, (byte) -127, param0.field_p);
          NetworkGameClient.field_u.addReportPlayerAction(21654);
          NetworkGameClient.field_u.addChatVisibilityActions(-120, param0);
          var14 = NetworkGameClient.field_u;
          var3 = PointerXState.field_a;
          var4 = QuickChatCategoryDefinition.field_r;
          var14.field_a.layoutActionMenu(0, false, var3, 0, var4);
          if (param1 > -43) {
            var5 = (BattleState) null;
            ShuffleAnimation.findValidChargeDistance(45, (byte) 61, 72, false, 85, (BattleCreature) null, 59, (BattleState) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_26_0 = var2;
          stackIn_26_1 = new StringBuilder().append("om.B(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void applyShuffleTileEntries(int param0) {
        CreatureActor var4 = null;
        int var5 = BachelorFridge.field_y;
        BattleCreature var2 = this.field_x.creature.resolveCreature(107, this.screen.field_h);
        if (var2.isDown(param0 - 2147483560)) {
          return;
        }
        if (param0 != 2147483647) {
          this.applyShuffleTileEntries(-47);
        }
        PlaceCreatureEffect var3 = (PlaceCreatureEffect) (this.field_x.effects.beginForward((byte) 90));
        while (var3 != null) {
          var4 = var3.target.resolveCreatureView(param0 ^ -2147456200, this.screen);
          var4.field_s.tileY = var3.field_m;
          var4.field_s.tileX = var3.field_l;
          this.screen.applyCreatureTileEntry(var4, (CreatureActor) null, true);
          var3 = (PlaceCreatureEffect) (this.field_x.effects.nextForward(0));
        }
        this.field_w = false;
        this.field_y = true;
    }

    final static DefaultWidgetRenderer getOrCreateChatComposerRenderer(boolean param0) {
        if (null == ChatComposerState.field_e) {
          ChatComposerState.field_e = new DefaultWidgetRenderer(LoginBrowserState.field_l, 20, 0, 0, 0, 11579568, -1, 0, 0, LoginBrowserState.field_l.field_u, -1, 2147483647, true);
        }
        if (param0) {
          return (DefaultWidgetRenderer) null;
        }
        return ChatComposerState.field_e;
    }

    final static int findValidChargeDistance(int param0, byte param1, int param2, boolean param3, int param4, BattleCreature param5, int param6, BattleState param7) {
        int stackIn_32_0 = 0;
        RuntimeException stackIn_35_0 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        Object var10 = null;
        int var11 = 0;
        int var12 = 0;
        LobbyChatEntry var13 = null;
        var12 = BachelorFridge.field_y;
        try {
          var8_int = 0;
          var9 = 1;
          scanLoop1: while (true) {
            if (param4 >= var9) {
              var10 = null;
              var11 = param0;
              if (var11 != 2) {
                if (var11 == 1) {
                  if (-var9 + param2 >= 0) {
                    var10 = param7.tiles[param6][-var9 + param2];
                  }
                } else {
                  if (4 == var11) {
                    if (param7.width > var9 + param6) {
                      var10 = param7.tiles[param6 + var9][param2];
                    }
                  } else {
                    if (var11 == 3 &&
                      var9 + param2 < param7.height) {
                      var10 = param7.tiles[param6][var9 + param2];
                    }
                  }
                }
              } else {
                if (param6 - var9 >= 0) {
                  var10 = param7.tiles[-var9 + param6][param2];
                }
              }
              if (var10 != null &&
                param5.canTraverseTerrain(((BoardTile) (var10)).terrain, false)) {
                if (((BoardTile) (var10)).occupant == null) {
                  var8_int = var9;
                } else {
                  if (param3) {
                    break scanLoop1;
                  }
                }
                var9++;
                continue;
              }
            }
            break;
          }
          if (param1 <= 11) {
            var13 = (LobbyChatEntry) null;
            ShuffleAnimation.openChatMessageContextMenu((LobbyChatEntry) null, (byte) -115);
          }
          stackIn_32_0 = var8_int;
          return stackIn_32_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_35_0 = var8;
          stackIn_35_1 = new StringBuilder().append("om.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          stackIn_38_1 = ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_35_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(')').toString());
        }
    }

    static {
    }
}
