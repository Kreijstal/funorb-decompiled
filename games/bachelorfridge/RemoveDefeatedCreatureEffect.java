/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RemoveDefeatedCreatureEffect extends EventEffect {
    static java.awt.Frame field_j;
    static Sprite field_m;
    static ResourceArchive field_l;
    static WidgetTheme field_i;
    static ResourceArchive field_k;

    RemoveDefeatedCreatureEffect(CreatureRef param0) {
        try {
          this.target = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fda.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static String[] splitOnCharacter(int param0, char param1, String param2) {
        int var7 = 0;
        int incrementValue$1 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        String[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        CharSequence var10 = null;
        String[] stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = BachelorFridge.field_y;
        try {
          if (param0 != -1) {
            RemoveDefeatedCreatureEffect.pollAccountUiActions(-55);
          }
          var10 = (CharSequence) ((Object) param2);
          var3_int = AccountCreationResultPanel.countCharacterOccurrences(var10, param1, 50);
          var4 = new String[var3_int + 1];
          var5 = 0;
          var6 = 0;
          for (var7 = 0; var7 < var3_int; var7++) {
            for (var8 = var6; param1 != param2.charAt(var8); var8++) {
            }
            incrementValue$1 = var5;
            var5++;
            var4[incrementValue$1] = param2.substring(var6, var8);
            var6 = 1 + var8;
          }
          var4[var3_int] = param2.substring(var6);
          stackIn_10_0 = var4;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("fda.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static int getTargetFrameRate(int param0) {
        if (param0 != 0) {
          LobbyChatEntry var2 = (LobbyChatEntry) null;
          RemoveDefeatedCreatureEffect.appendUniqueChatMessage((LobbyChatEntry) null, 109);
        }
        return (int)(1000000000L / TextureEllipse.field_h);
    }

    final static int pollAccountUiActions(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_6_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_17_0 = 0;
        int stackIn_20_0 = 0;
        int stackIn_24_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = BachelorFridge.field_y;
        try {
          DirectionalCreatureSpriteReveal.field_m.processInput(true, LoginIdentifierType.field_e, RichTextLayout.field_q, param0 ^ 6380);
          DirectionalCreatureSpriteReveal.field_m.advanceDialogs(0);
          while (ClientModeAndKeyboardState.pollKeyboardSnapshotEvent(127)) {
            DirectionalCreatureSpriteReveal.field_m.processKeyInput(DefeatedCreatureEntry.field_j, (byte) 7, TileSpriteParticleAnimation.field_k);
          }
          if (TBomberEvent.field_r != -1) {
            var1_int = TBomberEvent.field_r;
            FridgeDirtLevelState.queueAccountUiAction(-1, param0 + 8191);
            stackIn_6_0 = var1_int;
            return stackIn_6_0;
          }
          if (ChatVisibilityState.field_b) {
            stackIn_10_0 = 3;
            return stackIn_10_0;
          }
          if (StopFloodEffect.field_j == ReportAbusePanel.field_G) {
            stackIn_14_0 = 1;
            return stackIn_14_0;
          }
          if (!DirectionalCreatureParticleSweep.field_m.hasValidationResponse(false)) {
            stackIn_17_0 = 1;
            return stackIn_17_0;
          }
          if (param0 != 1) {
            stackIn_20_0 = -103;
            return stackIn_20_0;
          }
          if (StopFloodEffect.field_j != FridgeScreen.field_p) {
            return -1;
          }
          stackIn_24_0 = 2;
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "fda.D(" + param0 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        if (param0 != 25) {
          field_j = (java.awt.Frame) null;
        }
        field_m = null;
        field_l = null;
        field_i = null;
        field_k = null;
        field_j = null;
    }

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        BattleCreature var4 = this.target.resolveCreature(103, param1);
        if (var4 == null) {
          return;
        }
        try {
          var4.field_A = false;
          var4.removeDefeatedCreatureFromTile(param2 ^ -98);
          if (param2 != 12) {
            field_l = (ResourceArchive) null;
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fda.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void write(PacketBuffer param0, byte param1) {
        try {
          FlirtAnimation.writePackedCreatureReference(this.target, 109, param0);
          int var3_int = -94 % ((param1 - 34) / 58);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fda.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void appendUniqueChatMessage(LobbyChatEntry param0, int param1) {
        int var2_int = 0;
        LobbyChatEntry var3 = null;
        int var4 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = BachelorFridge.field_y;
        try {
          if (param0.field_n == null) {
            return;
          }
          if (param1 != 3100) {
            return;
          }
          if (param0.field_m != 0 ||
            param0.field_j != 0) {
            for (var2_int = 0; var2_int < CreatureArtworkAndCatalogState.field_n; var2_int++) {
              var3 = LobbyChatHistoryState.field_k[var2_int];
              if (var3.field_p == 2 &&
                var3.field_m == param0.field_m &&
                var3.field_j == param0.field_j) {
                return;
              }
            }
          }
          if (param0.field_o != null) {
            MissileLaunchTileReveal.field_l = param0.field_g;
            BattleStatisticsColumnLabels.field_d = param0.field_p;
            ArchiveProceduralTextureProvider.field_g = param0.field_a;
            MartyrDefeatAnimation.field_p = param0.field_o;
          }
          CranberrySpecial.appendChatHistory((byte) -100, param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_23_0 = var2;
          stackIn_23_1 = new StringBuilder().append("fda.G(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
