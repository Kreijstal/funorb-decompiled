/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SpiltMilkEvent extends SpecialEvent {
    final static void reportClientError(int param0, String param1, Throwable param2) {
        try {
          PlatformTaskDispatcher stackIn_13_0;
          java.net.URL stackIn_13_1;
          java.net.URL stackIn_13_2;
          java.net.URL stackIn_13_3;
          StringBuilder stackIn_13_4;
          java.net.URL stackIn_14_1;
          java.net.URL stackIn_14_2;
          String stackIn_14_5;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          DataInputStream var5 = null;
          int var6 = 0;
          String var7 = null;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          var6 = BachelorFridge.field_y;
          try {
            var3 = "";
            if (param2 != null) {
              var3 = GasCloudAnimation.formatCompactExceptionTrace(96, param2);
            }
            if (param1 != null) {
              if (param2 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param1;
            }
            DamageTileEffect.logClientError((byte) -86, var3);
            var7 = BrickPatternOperator.replaceSubstringOccurrences(param0 - 19385, var3, ":", "%3a");
            var8 = BrickPatternOperator.replaceSubstringOccurrences(-19384, var7, "@", "%40");
            var9 = BrickPatternOperator.replaceSubstringOccurrences(param0 - 19385, var8, "&", "%26");
            var10 = BrickPatternOperator.replaceSubstringOccurrences(-19384, var9, "#", "%23");
            if (BoxBlurOperator.field_m == null) {
              return;
            }
            stackIn_13_0 = BufferedCacheFile.field_d;
            stackIn_13_1 = null;
            stackIn_13_2 = null;
            stackIn_13_3 = BoxBlurOperator.field_m.getCodeBase();
            stackIn_13_4 = new StringBuilder().append("clienterror.ws?c=").append(EliminatePlayerChange.field_p).append("&u=");
            if (null == UpdateConnectionMessages.field_b) {
              stackIn_14_1 = null;
              stackIn_14_2 = null;
              stackIn_14_5 = "" + ShuffleAnimation.field_v;
            } else {
              stackIn_14_1 = null;
              stackIn_14_2 = null;
              stackIn_14_5 = UpdateConnectionMessages.field_b;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_13_0).requestUrlStream(new java.net.URL(stackIn_13_3, ((StringBuilder) (Object) stackIn_13_4).append(stackIn_14_5).append("&v1=").append(PlatformTaskDispatcher.field_g).append("&v2=").append(PlatformTaskDispatcher.field_c).append("&e=").append(var10).toString()), param0 + 23);
            while (var4.status == 0) {
              DisplayNameSelectionPanel.sleepMillis(false, 1L);
            }
            if (param0 == var4.status) {
              var5 = (DataInputStream) (var4.result);
              var5.read();
              var5.close();
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void drawSinglePixelRectangleBorder(int param0, int param1, int param2, int param3, int param4, int param5) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int var6_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int[] var7 = null;
        int var8 = 0;
        Throwable var9 = null;
        var8 = BachelorFridge.field_y;
        try {
          if (param1 != 28850) {
            var9 = (Throwable) null;
            SpiltMilkEvent.reportClientError(70, (String) null, (Throwable) null);
          }
          incrementValue$0 = param5;
          param5++;
          TargetedAttackEvent.fillRasterSpan(param0, param3, ShapeRasterState.field_b[incrementValue$0], param1 ^ 28853, param4);
          incrementValue$1 = param2;
          param2--;
          TargetedAttackEvent.fillRasterSpan(param0, param3, ShapeRasterState.field_b[incrementValue$1], param1 - 28843, param4);
          for (var6_int = param5; param2 >= var6_int; var6_int++) {
            var7 = ShapeRasterState.field_b[var6_int];
            var7[param4] = param0;
            var7[param3] = param0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var6), "cv.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        AnimationNode stackIn_2_0 = null;
        SpiltMilkAnimation stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 5) {
            stackIn_4_0 = new SpiltMilkAnimation(param1, this);
            return (AnimationNode) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (AnimationNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("cv.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          this.applySpecialEventUpdates(param0, (byte) -2);
          int var3_int = -4 / ((param1 - 12) / 35);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "cv.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void refreshLobbyInterface(int param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = BachelorFridge.field_y;
        try {
          if (!StatusEffectInfo.hasActiveClientView(true)) {
            if (GameOptionValueList.field_c != null &&
              GameOptionValueList.field_c.field_f) {
              FridgeRoutePlanner.leaveFullscreen((byte) 112);
              BattleVictoryWarningAndAssets.field_e.showDialog((UiWidget) (new FullscreenStatusDialog(BattleVictoryWarningAndAssets.field_e, FridgeTutorialAndAssetState.field_m)), (byte) 93);
            }
            return;
          }
          BattleVictoryWarningAndAssets.field_e.processInput(true, MassPoisonEvent.field_q, RangeOperator.field_k, param0 + 6382);
          if (param0 != -1) {
            return;
          }
          BattleVictoryWarningAndAssets.field_e.advanceDialogs(0);
          while (ClientModeAndKeyboardState.pollKeyboardSnapshotEvent(127)) {
            BattleVictoryWarningAndAssets.field_e.processKeyInput(DefeatedCreatureEntry.field_j, (byte) 7, TileSpriteParticleAnimation.field_k);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "cv.C(" + param0 + ')');
        }
    }

    SpiltMilkEvent(int param0, CreatureRef param1) {
        super(param0, param1);
    }

    SpiltMilkEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.moveId = param0.readUnsignedShort((byte) 74);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (var2_int < 0) {
              return;
            }
            this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("cv.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
    }
}
