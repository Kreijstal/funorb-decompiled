/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class FishRainSpecial extends SpecialOrder {
    static String field_q;
    static String field_r;
    static int field_t;
    static String field_s;
    static int[] field_p;

    FishRainSpecial(int param0, BattleCreature param1, int param2, int param3) {
        super(param0, param1);
        try {
          this.field_n = param3;
          this.field_k = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "eb.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final CreatureEvent createEvent(BattleState param0, int param1) {
        int var12 = 0;
        CreatureEvent stackIn_3_0 = null;
        FishRainEvent stackIn_34_0 = null;
        RuntimeException stackIn_37_0 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        FishRainEvent var4 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int var14 = 0;
        BoardTile var15 = null;
        BattleCreature var16 = null;
        DamageEffect var17 = null;
        int var18 = 0;
        BattleCreature var19 = null;
        int[][] var23 = null;
        var18 = BachelorFridge.field_y;
        try {
          var19 = this.creature.resolveCreature(21, param0);
          var4 = new FishRainEvent(this.moveId, new CreatureRef(var19));
          var4.field_q = this.field_k;
          var4.field_s = this.field_n;
          var23 = var4.createFishRainAreaPattern(6);
          var6 = 17;
          var7 = 17;
          var8 = var6 - 1 >> 1;
          var9 = -1 + var7 >> 1;
          var10 = 0;
          var11 = 0;
          if (param1 != 3) {
            stackIn_3_0 = (CreatureEvent) null;
            return stackIn_3_0;
          }
          while (var11 < var6) {
            for (var12 = 0; var12 < var7; var12++) {
              if (1 == var23[var11][var12]) {
                var13 = -var8 - (-var11 - this.field_k);
                var14 = -var9 - (-var12 - this.field_n);
                if (var13 >= 0 &&
                  param0.width > var13 &&
                  var14 >= 0 &&
                  var14 < param0.height) {
                  var15 = param0.tiles[var13][var14];
                  var16 = var15.occupant;
                  if (6 > var10 &&
                    5 >= DiveBomberAnimation.nextIntBelowBound(10, param0.field_w, param1 + 2147483645)) {
                    if (var16 != null) {
                      var17 = new DamageEffect(new CreatureRef(var16), false, 1, 30, 12);
                      var4.effects.addLast(var17, true);
                    }
                    var4.field_t[var10][0] = var13;
                    var4.field_t[var10][1] = var14;
                    var10++;
                  }
                }
              }
            }
            var11++;
          }
          stackIn_34_0 = var4;
          return (CreatureEvent) ((Object) stackIn_34_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_37_0 = var3;
          stackIn_37_1 = new StringBuilder().append("eb.A(");
          if (param0 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_37_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawFridgeFoodList(boolean param0, int param1) {
        int var2_int = 0;
        BinaryBitmapFont stackIn_15_0;
        String stackIn_15_1;
        int stackIn_15_2;
        int stackIn_15_3;
        int stackIn_16_4 = 0;
        RuntimeException decompiledCaughtException = null;
        FoodBasketIconWidget var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        String var4 = null;
        String var5 = null;
        var3 = BachelorFridge.field_y;
        try {
          ZombiesEvent.field_q.drawOpaque(0, 0);
          for (var2_int = 0; 8 > var2_int; var2_int++) {
            RasterClipAndTileIconState.field_l.draw(14 + var2_int * 77, 89);
            if (DiskCacheRequest.field_s[var2_int].field_T ||
              BananarangAnimation.field_Q - 1 == var2_int) {
              InvincibleSpecial.field_p.draw(77 * var2_int + 14, 89);
            }
            FlySpecial.field_p[var2_int].draw(77 * var2_int + 36, 91);
          }
          RasterBuffer.field_d.drawComponentTree(true, 7802);
          TileCaptureFlash.field_g.drawText(SnowEvent.field_t, 22, 146, 16370176, -1);
          WidgetWrapper.field_z.drawText(SnowEvent.field_t, 22, 146, 65793, -1);
          if (CreatureBounceAnimation.field_m.field_a >= ArenaBasicsTutorialLesson.field_n) {
            FridgeControlIconState.field_a.draw(48 + IntrusiveNode.field_a.field_kb, 4 + IntrusiveNode.field_a.field_rb);
            if (IntrusiveNode.field_a.field_T) {
              GreenTileParticleEffect.field_h.draw(48 + IntrusiveNode.field_a.field_kb, IntrusiveNode.field_a.field_rb + 4);
            }
          } else {
            WidgetWrapper.field_z.drawCentred(GasCloudSpecial.field_r, IntrusiveNode.field_a.field_kb + (IntrusiveNode.field_a.field_sb >> 1), 4 + IntrusiveNode.field_a.field_rb + (IntrusiveNode.field_a.field_p >> 1), 16204, -1);
            TileCaptureFlash.field_g.drawCentred(GasCloudSpecial.field_r, IntrusiveNode.field_a.field_kb + (IntrusiveNode.field_a.field_sb >> 1), 4 + ((IntrusiveNode.field_a.field_p >> 1) + IntrusiveNode.field_a.field_rb), 16777215, -1);
          }
          stackIn_15_0 = TileCaptureFlash.field_g;
          stackIn_15_1 = SetBoardTileTimers.field_n;
          stackIn_15_2 = 530;
          stackIn_15_3 = 446;
          if (!CrossedSineBandsOperator.field_l.field_T) {
            stackIn_16_4 = 16777215;
          } else {
            stackIn_16_4 = 16699649;
          }
          ((BinaryBitmapFont) (Object) stackIn_15_0).drawCentred(stackIn_15_1, stackIn_15_2, stackIn_15_3, stackIn_16_4, -1);
          WidgetWrapper.field_z.drawCentred(SetBoardTileTimers.field_n, 530, 446, 16204, -1);
          BacteriumHorizontalSlideAnimation.field_q.drawComponentTree(true, param1 + 7766);
          if (null != FoodBasketWidgetState.field_b.children) {
            SoftwareRasterizer.setClip(BacteriumHorizontalSlideAnimation.field_q.field_kb, BacteriumHorizontalSlideAnimation.field_q.field_rb, BacteriumHorizontalSlideAnimation.field_q.field_sb + BacteriumHorizontalSlideAnimation.field_q.field_kb, BacteriumHorizontalSlideAnimation.field_q.field_p + BacteriumHorizontalSlideAnimation.field_q.field_rb);
            var2 = (FoodBasketIconWidget) (FoodBasketWidgetState.field_b.children.beginForward((byte) 90));
            while (var2 != null) {
              TileCaptureFlash.field_g.drawText(Integer.toString(var2.field_yb.field_g), BacteriumHorizontalSlideAnimation.field_q.field_kb - (-var2.field_kb - 28), FoodBasketWidgetState.field_b.field_rb + 32 + (BacteriumHorizontalSlideAnimation.field_q.field_rb + var2.field_rb), 16777215, -1);
              WidgetWrapper.field_z.drawText(Integer.toString(var2.field_yb.field_g), 28 + var2.field_kb + BacteriumHorizontalSlideAnimation.field_q.field_kb, FoodBasketWidgetState.field_b.field_rb + (32 + (var2.field_rb + BacteriumHorizontalSlideAnimation.field_q.field_rb)), 65793, -1);
              var2 = (FoodBasketIconWidget) (FoodBasketWidgetState.field_b.children.nextForward(0));
            }
            SoftwareRasterizer.resetClip();
          }
          TileCaptureFlash.field_g.drawText(AgeValidator.field_g, 452, 306, 65793, -1);
          var4 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{EmailFieldCaptureState.formatLocalizedFixedPointNumber((byte) -118, 2, (long)ArenaBasicsTutorialLesson.field_n, SetMoveSlotCooldownEffect.field_k, true)}, TimedAreaAttackAnimation.field_u);
          TileCaptureFlash.field_g.drawRightAligned(var4, 600, 306, 16699649, -1);
          WidgetWrapper.field_z.drawRightAligned(var4, 600, 306, 65793, -1);
          TileCaptureFlash.field_g.drawText(GameMenuScreen.field_c, 452, 400, 65793, -1);
          if (param1 != 36) {
            field_q = (String) null;
          }
          var5 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{EmailFieldCaptureState.formatLocalizedFixedPointNumber((byte) -120, 2, (long)CreatureBounceAnimation.field_m.field_a, SetMoveSlotCooldownEffect.field_k, true)}, TimedAreaAttackAnimation.field_u);
          TileCaptureFlash.field_g.drawRightAligned(var5, 600, 400, 16699649, -1);
          WidgetWrapper.field_z.drawRightAligned(var5, 600, 400, 65793, -1);
          ClamsAnimation.field_y.draw(412, 161);
          DefaultWidgetRenderer.field_b.draw(412, 441);
          ClamsAnimation.field_y.draw(598, 166);
          DefaultWidgetRenderer.field_b.draw(598, 271);
          if (!PasswordEmailWarningState.isTutorialAdvanceUnblocked(true)) {
            DiveBomberAnimation.drawCurrentTutorialHighlights(true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2_ref), "eb.C(" + param0 + ',' + param1 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        field_s = null;
        field_q = null;
        if (param0 > -23) {
          FishRainSpecial.drawFridgeFoodList(false, -54);
        }
        field_r = null;
        field_p = null;
    }

    static {
        field_q = "Turn <%0> / <%1>";
        field_r = "Try out your first battle! If you wish to skip this section, click here.  <br><col=BBFF00> Next</col>";
        field_s = "Invalid date";
        field_p = new int[8192];
    }
}
