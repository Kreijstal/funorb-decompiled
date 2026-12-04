/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GreenTileParticleEffect extends TileEffect {
    private IntrusiveDeque field_g;
    static IndexedSprite field_h;
    private int field_f;
    static IndexedSprite field_i;

    public static void releaseStatics(int param0) {
        field_i = null;
        field_h = null;
        if (param0 <= 93) {
          field_i = (IndexedSprite) null;
        }
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          field_h = (IndexedSprite) null;
        }
    }

    final static void drawClientStartupFrame(int param0, java.awt.Canvas param1, boolean param2) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        java.awt.Canvas var5 = null;
        var4 = BachelorFridge.field_y;
        try {
          if (SuperSpeedAllEvent.field_r >= 10) {
            if (!CreatureActor.hasStartupAnimationElapsed((byte) 27)) {
              SoftwareRasterizer.clear();
              IndentedTextBuilder.drawStartupLogoAnimation(240, false, 320);
              IncomingEvent.drawRasterToCanvas(0, -83, param1, 0);
            } else {
              if (0 == DirectionalCreatureParticleBurst.field_j) {
                LobbyMenuButtonStyleState.drawDialogOverlay(0, param2, false);
                IncomingEvent.drawRasterToCanvas(0, -76, param1, 0);
              } else {
                MaskBlendOperator.paintClientProgressScreen(param1, -128);
              }
            }
          } else {
            var3_int = 0;
            if (ValidationStatusWidget.field_K) {
              ValidationStatusWidget.field_K = false;
              var3_int = 1;
            }
            SlidingFoodIcon.drawStartupProgressBar(DiveBomberAnimation.getStartupLoadingMessage(param0 - 10284), ArenaBasicsTutorialLesson.field_o, MatchResultAnimation.getAccountAssetsLoadingPercent(false), var3_int != 0, 3);
          }
          if (param0 != 0) {
            var5 = (java.awt.Canvas) null;
            GreenTileParticleEffect.drawClientStartupFrame(-46, (java.awt.Canvas) null, false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("bn.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    GreenTileParticleEffect(BattleScreen param0, int param1, int param2) {
        super(param0, param1, param2);
        try {
          this.field_f = 128;
          this.field_g = new IntrusiveDeque();
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        if (param1 != 0) {
          this.drawTileEffectOverlay(34, true, 68);
        }
        BattleEffectParticle.drawHealingParticles(this.field_g, 65280, param2, (byte) 118, 10, param0);
    }

    final static Sprite loadFirstColorSprite(ResourceArchive param0, byte param1, int param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        Object stackIn_2_0 = null;
        Sprite stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!MidiNoteMask.decodeArchivedSpriteSheet(param3, param2, -30744, param0)) {
            stackIn_2_0 = null;
            return (Sprite) (stackIn_2_0);
          }
          var4_int = -101 / ((-66 - param1) / 41);
          stackIn_4_0 = LobbyTimerAndSpriteDecodeState.buildFirstDecodedColorSprite(true);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("bn.D(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean advanceTileEffect(int param0) {
        int var2 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        BattleEffectParticle var9;
        int var10;
        java.awt.Canvas var11;
        var10 = BachelorFridge.field_y;
        int fieldTemp$0 = this.field_f - 1;
        this.field_f = this.field_f - 1;
        if (fieldTemp$0 == 0) {
          return true;
        }
        if (127 >= this.field_f &&
          64 <= this.field_f) {
          for (var2 = 0; var2 < 1; var2++) {
            var3 = this.field_f;
            var3 += 16;
            var4 = DiveBomberAnimation.nextIntBelowBound(96, this.field_e.field_h.field_w, -2147483648);
            var5 = DiveBomberAnimation.nextIntBelowBound(48, this.field_e.field_h.field_w, -2147483648);
            DiveBomberAnimation.nextIntBelowBound(50, this.field_e.field_h.field_w, -2147483648);
            var6 = 128 + var4;
            var7 = 64 + var5;
            var8 = (int)(Math.sin((double)var3 * 300.0) * 100.0) * 0;
            var9 = new BattleEffectParticle(var6, var8, var7, DiveBomberAnimation.nextIntBelowBound(3, this.field_e.field_h.field_w, -2147483648));
            DiveBomberAnimation.nextIntBelowBound(3, this.field_e.field_h.field_w, -2147483648);
            DiveBomberAnimation.nextIntBelowBound(5000, this.field_e.field_h.field_w, -2147483648);
            var9.field_o = (double)(-DiveBomberAnimation.nextIntBelowBound(2, this.field_e.field_h.field_w, -2147483648) - 1);
            var9.field_n = 64;
            var9.field_h = -1;
            this.field_g.addLast(var9, true);
          }
        }
        CurvePoint.advanceFoodParticleMotion(this.field_g, this.field_f, this.field_e.field_h.field_w, 75);
        if (param0 < 21) {
          var11 = (java.awt.Canvas) null;
          GreenTileParticleEffect.drawClientStartupFrame(101, (java.awt.Canvas) null, false);
        }
        return false;
    }

    static {
    }
}
