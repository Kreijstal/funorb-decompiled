/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClippedThickRectangleRasterizer {
    static String field_a;

    final static void drawClippedThickRectangleBorder(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var7_int = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var17 = 0;
        int[] var21 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int var15Lifetime1;
        int var15Lifetime2;
        var17 = BachelorFridge.field_y;
        try {
          var11 = IntHashTable.clampToRange(SpriteTileOperator.field_q, param5, GreenCreatureParticleBurst.field_n, param3 - 14040);
          var12 = IntHashTable.clampToRange(SpriteTileOperator.field_q, param4, GreenCreatureParticleBurst.field_n, 0);
          var13 = IntHashTable.clampToRange(DualLinkNode.field_l, param2, SnowAnimation.field_x, 0);
          var14 = IntHashTable.clampToRange(DualLinkNode.field_l, param1, SnowAnimation.field_x, param3 ^ param3);
          var7_int = IntHashTable.clampToRange(SpriteTileOperator.field_q, param5 + param6, GreenCreatureParticleBurst.field_n, 0);
          var8 = IntHashTable.clampToRange(SpriteTileOperator.field_q, param4 - param6, GreenCreatureParticleBurst.field_n, 0);
          for (var15 = var11; var15 < var7_int; var15++) {
            TargetedAttackEvent.fillRasterSpan(param0, var13, ShapeRasterState.field_b[var15], 7, var14);
          }
          for (var15Lifetime1 = var12; var15Lifetime1 > var8; var15Lifetime1--) {
            TargetedAttackEvent.fillRasterSpan(param0, var13, ShapeRasterState.field_b[var15Lifetime1], param3 ^ 14047, var14);
          }
          var9 = IntHashTable.clampToRange(DualLinkNode.field_l, param6 + param2, SnowAnimation.field_x, 0);
          var10 = IntHashTable.clampToRange(DualLinkNode.field_l, -param6 + param1, SnowAnimation.field_x, 0);
          for (var15Lifetime2 = var7_int; var15Lifetime2 <= var8; var15Lifetime2++) {
            var21 = ShapeRasterState.field_b[var15Lifetime2];
            TargetedAttackEvent.fillRasterSpan(param0, var13, var21, 7, var9);
            TargetedAttackEvent.fillRasterSpan(param0, var10, var21, 7, var14);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var7), "faa.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    public static void releaseStatics(byte param0) {
        field_a = null;
        int var1 = -26 / ((89 - param0) / 36);
    }

    static {
        field_a = "Add <%0> to friend list";
    }
}
