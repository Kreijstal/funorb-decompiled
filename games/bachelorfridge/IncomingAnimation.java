/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IncomingAnimation extends EventAnimation {
    private int field_C;
    private ActorAnimation field_y;
    private TileTargetIndicator field_x;
    static MusicTrack field_z;
    private Sprite field_D;
    private FirstDecodedSpriteFactory field_w;
    static IndexedSprite[] field_v;
    private int field_B;
    private IncomingEvent field_E;
    private int field_A;

    final static void registerThirdCategoryMoveDefinition(int param0, int param1, int param2, int param3, int param4, int param5, String param6, String param7, int param8) {
        try {
          WhirlpoolDigest.field_e[VerticalGradientOperator.field_m] = (MoveDefinition) ((Object) new PassiveMoveDefinition(param1, param4, param0, param6, param7, param3, param5, param8));
          if (param2 != 12635) {
            IncomingAnimation.layoutSlidingLobbyControls(-58);
          }
          VerticalGradientOperator.field_m = VerticalGradientOperator.field_m + 1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "pm.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + (param7 != null ? "{...}" : "null") + ',' + param8 + ')');
        }
    }

    IncomingAnimation(BattleScreen param0, IncomingEvent param1) {
        super(param0, param1);
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        try {
          this.field_E = param1;
          this.field_w = ArchiveClientPollState.field_a;
          this.field_l = 75;
          this.field_D = StripedProgressWidget.field_F.toRgbSprite();
          var3_int = this.screen.field_h.width;
          var4 = this.screen.field_h.height;
          var5 = DiveBomberAnimation.nextIntBelowBound(4, BattleSoundAndDisarmState.field_a, -2147483648);
          if (var5 != 0) {
            if (var5 != 1) {
              if (var5 == 2) {
                this.field_B = var3_int + 3;
                this.field_C = -3 + DiveBomberAnimation.nextIntBelowBound(6 + var4 - 2, BattleSoundAndDisarmState.field_a, -2147483648) + 1;
              } else {
                this.field_B = DiveBomberAnimation.nextIntBelowBound(4 + var3_int, BattleSoundAndDisarmState.field_a, -2147483648) - 3 + 1;
                this.field_C = -3;
              }
            } else {
              this.field_B = DiveBomberAnimation.nextIntBelowBound(5 + var3_int, BattleSoundAndDisarmState.field_a, -2147483648) - 2;
              this.field_C = 3 + var4;
            }
          } else {
            this.field_B = -3;
            this.field_C = DiveBomberAnimation.nextIntBelowBound(-1 + var4 + 6, BattleSoundAndDisarmState.field_a, -2147483648) - 3;
          }
          this.field_y = this.field_m;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("pm.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int var2;
        if (this.field_y.isLinked((byte) -106)) {
          return false;
        }
        if (this.field_w == ArchiveClientPollState.field_a) {
          this.field_x = new TileTargetIndicator(this.screen, this.field_E.field_s, this.field_E.field_r);
          this.field_x.attachTileEffect(0);
          this.field_y = new ActorAnimation(this.screen, this.field_E.field_s, this.field_E.field_r);
          this.addChild(27799, this.field_y);
          this.field_w = LobbyListAndActionState.field_i;
          return false;
        }
        if (LobbyListAndActionState.field_i == this.field_w) {
          this.field_y = new ActorAnimation(this.screen, this.field_B, this.field_C);
          this.field_y.field_p = false;
          this.addChild(27799, this.field_y);
          this.field_w = TargetedAttackEvent.field_x;
          return false;
        }
        if (this.field_l == 65 &&
          TargetedAttackEvent.field_x == this.field_w) {
          MartyrAnimation.playIndexedSoundEffect(30, (byte) 127);
        }
        fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (0 <= fieldTemp$0) {
          return false;
        }
        if (TargetedAttackEvent.field_x == this.field_w) {
          this.field_y = new ActorAnimation(this.screen, this.field_E.field_s, this.field_E.field_r);
          this.addChild(27799, this.field_y);
          this.field_l = 30;
          this.field_w = TutorialLesson.field_g;
          return false;
        }
        if (TutorialLesson.field_g == this.field_w) {
          this.field_x.markTargetIndicatorComplete(-26450);
          this.field_w = SplitAnimation.field_w;
          MusicPatchPcmStream.playBattleSampleWithGain(256, -1, 29);
        }
        if (LoginCredentialsAndAppletState.field_e.length <= this.field_A) {
          this.applyIncomingActorAnimation(-73);
          return true;
        }
        fieldTemp$1 = this.field_A;
        this.field_A = this.field_A + 1;
        this.placeIncomingImpactEffects(fieldTemp$1, true);
        this.field_l = this.field_l + 30;
        var2 = 89 % ((param0 - 71) / 47);
        return false;
    }

    public static void releaseStatics(int param0) {
        if (param0 >= -25) {
          return;
        }
        field_v = null;
        field_z = null;
    }

    private final void applyIncomingActorAnimation(int param0) {
        this.field_E.apply(this.screen.field_h, false);
        if (param0 >= -22) {
          String var3 = (String) null;
          IncomingAnimation.registerThirdCategoryMoveDefinition(20, 100, 70, 26, 13, -84, (String) null, (String) null, -119);
        }
    }

    private final void placeIncomingImpactEffects(int param0, boolean param1) {
        int var8 = 0;
        int var9 = 0;
        int stackIn_21_0 = 0;
        int stackIn_24_1 = 0;
        int var4;
        int var5;
        CreatureActor var6;
        int var7;
        int var10;
        int var11;
        int var12;
        Object var13;
        int var14;
        BattleState var15;
        var14 = BachelorFridge.field_y;
        var15 = this.screen.field_h;
        var4 = var15.width;
        if (!param1) {
          this.field_D = (Sprite) null;
        }
        var5 = var15.height;
        var6 = this.field_E.creature.resolveCreatureView(-27449, this.screen);
        var7 = ValidatedTextField.field_M[param0];
        for (var8 = -3; var8 <= 3; var8++) {
          for (var9 = -3; var9 <= 3; var9++) {
            var10 = this.field_E.field_t + var8;
            var11 = this.field_E.field_q + var9;
            if (0 <= var10 &&
              var4 > var10 &&
              0 <= var11 &&
              var5 > var11) {
              if (var9 < 0) {
                stackIn_21_0 = -var9;
              } else {
                stackIn_21_0 = var9;
              }
              if (var8 >= 0) {
                stackIn_24_1 = var8;
              } else {
                stackIn_24_1 = -var8;
              }
              var12 = stackIn_21_0 + stackIn_24_1;
              if (param0 == var12) {
                if (var12 != 0) {
                  var13 = new ColoredTilePulseEffect(this.screen, var10, var11, var7);
                } else {
                  var13 = new CartoonExplosionAnimation(this.screen, var10, var11);
                }
                ((TileEffect) (var13)).attachTileEffect(0);
                this.applyMatchingBattleEventAnimations(var10, var11, var6, 0);
              }
            }
          }
        }
    }

    final void drawBattleAnimation(int param0) {
        IntPoint var7 = null;
        IntPoint var5 = null;
        IntPoint var6 = null;
        int var2 = 0;
        int var4 = BachelorFridge.field_y;
        if (param0 > -10) {
          this.field_C = 66;
        }
        if (LobbyListAndActionState.field_i == this.field_w) {
          var5 = this.screen.field_s.getTileScreenPosition(this.field_C, (byte) -117, this.field_B);
          this.field_D.drawVerticalFlip(var5.field_c, var5.field_a);
        } else {
          if (TargetedAttackEvent.field_x == this.field_w) {
            var6 = this.screen.field_s.getTileScreenPosition(this.field_C, (byte) 80, this.field_B);
            var2 = (-this.field_l + 75) * (-this.field_l + 75) * 400 / 5625;
            this.field_D.drawVerticalFlip(var6.field_c, var6.field_a - var2);
          } else {
            if (TutorialLesson.field_g == this.field_w) {
              var7 = this.screen.field_s.getTileScreenPosition(this.field_E.field_q, (byte) -126, this.field_E.field_t);
              var2 = this.field_l * 400 / 30;
              this.field_D.draw(var7.field_c, var7.field_a - (var2 + this.field_D.field_o) + 60);
            }
          }
        }
    }

    final static void layoutSlidingLobbyControls(int param0) {
        int var1 = (FullscreenFocusCanvas.field_b - 640) / 2;
        int var2 = FridgeInterface.field_b * FridgeInterface.field_b;
        int var3 = var2 - CrossedSineBandsOperator.field_q * CrossedSineBandsOperator.field_q;
        MoveInfoPanel.field_e.setBounds(-94 + (-120 + SoftwareRasterizer.field_c), param0 ^ 31336, 199, -(param0 * var3 / var2) + var1, 90);
        FullHealSpecial.field_r.setBounds(-4 + (SoftwareRasterizer.field_c - 120), 31407, 438, 438 * var3 / var2 + 202 + var1, 0);
    }

    static {
    }
}
