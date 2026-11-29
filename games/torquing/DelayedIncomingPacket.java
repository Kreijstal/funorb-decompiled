/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedIncomingPacket extends IntrusiveNode {
    long field_n;
    int field_j;
    static String field_l;
    static String field_m;
    byte[] field_k;

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        field_m = null;
        if (param0 != 64) {
          DelayedIncomingPacket.clearStaticReferences((byte) -51);
          return;
        }
    }

    final static void fillUnclippedBorderedEllipse(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var8_int = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int var34 = 0;
        int var35 = 0;
        int var36 = 0;
        int var37 = 0;
        int var38 = 0;
        int[] var39 = null;
        int var40 = 0;
        int var41 = 0;
        int var42 = 0;
        int var43 = 0;
        int var44 = 0;
        int var45 = 0;
        int var46 = 0;
        int var47 = 0;
        int[] var48 = null;
        int[] var49 = null;
        int stackIn_8_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        var47 = Torquing.field_u;
        try {
          var8_int = 0;
          var9 = param7;
          var10 = 0;
          var11 = param3 - param5;
          var12 = param7 - param5;
          var13 = param3 * param3;
          if (param6 >= -51) {
            return;
          }
          var14 = param7 * param7;
          var15 = var11 * var11;
          var16 = var12 * var12;
          var17 = var14 << 1;
          var18 = var13 << 1;
          var19 = var16 << 1;
          var20 = var15 << 1;
          var21 = param7 << 1;
          var22 = var12 << 1;
          var23 = var17 + var13 * (1 - var21);
          var24 = -((var21 - 1) * var18) + var14;
          var25 = var15 * (1 - var22) + var19;
          var26 = var16 - var20 * (-1 + var22);
          var27 = var13 << 2;
          var28 = var14 << 2;
          var29 = var15 << 2;
          var30 = var16 << 2;
          var31 = var17 * 3;
          var32 = var18 * (-3 + var21);
          var33 = 3 * var19;
          var34 = var20 * (-3 + var22);
          var35 = var28;
          var36 = (param7 - 1) * var27;
          var37 = var30;
          var38 = (var12 - 1) * var29;
          var49 = ShapeRasterState.field_a[param4];
          var48 = var49;
          var39 = var48;
          IndexedSpriteLayer.fillShapeSpan(param2 - param3, (byte) 60, param1, var39, -var11 + param2);
          IndexedSpriteLayer.fillShapeSpan(param2 - var11, (byte) 110, param0, var49, var11 + param2);
          IndexedSpriteLayer.fillShapeSpan(var11 + param2, (byte) -10, param1, var49, param3 + param2);
          while (var9 > 0) {
            stackIn_8_0 = (var12 < var9) ? 0 : 1;
            var40 = stackIn_8_0;
            if (var40 != 0) {
              if (var25 < 0) {
                while (0 > var25) {
                  var26 = var26 + var37;
                  var25 = var25 + var33;
                  var33 = var33 + var30;
                  var37 = var37 + var30;
                  var10++;
                }
              }
              if (0 > var26) {
                var26 = var26 + var37;
                var25 = var25 + var33;
                var37 = var37 + var30;
                var10++;
                var33 = var33 + var30;
              }
              var25 = var25 - var38;
              var26 = var26 - var34;
              var34 = var34 - var29;
              var38 = var38 - var29;
            }
            if (var23 < 0) {
              while (0 > var23) {
                var24 = var24 + var35;
                var23 = var23 + var31;
                var8_int++;
                var35 = var35 + var28;
                var31 = var31 + var28;
              }
            }
            if (0 > var24) {
              var24 = var24 + var35;
              var23 = var23 + var31;
              var31 = var31 + var28;
              var35 = var35 + var28;
              var8_int++;
            }
            var24 = var24 - var32;
            var23 = var23 - var36;
            var9--;
            var32 = var32 - var27;
            var36 = var36 - var27;
            var41 = -var9 + param4;
            var42 = param4 + var9;
            var43 = param2 + var8_int;
            var44 = -var8_int + param2;
            if (var40 == 0) {
              IndexedSpriteLayer.fillShapeSpan(var44, (byte) 87, param1, ShapeRasterState.field_a[var41], var43);
              IndexedSpriteLayer.fillShapeSpan(var44, (byte) -124, param1, ShapeRasterState.field_a[var42], var43);
              continue;
            }
            var45 = param2 + var10;
            var46 = param2 - var10;
            IndexedSpriteLayer.fillShapeSpan(var44, (byte) 88, param1, ShapeRasterState.field_a[var41], var46);
            IndexedSpriteLayer.fillShapeSpan(var46, (byte) -117, param0, ShapeRasterState.field_a[var41], var45);
            IndexedSpriteLayer.fillShapeSpan(var45, (byte) -106, param1, ShapeRasterState.field_a[var41], var43);
            IndexedSpriteLayer.fillShapeSpan(var44, (byte) 41, param1, ShapeRasterState.field_a[var42], var46);
            IndexedSpriteLayer.fillShapeSpan(var46, (byte) 19, param0, ShapeRasterState.field_a[var42], var45);
            IndexedSpriteLayer.fillShapeSpan(var45, (byte) -125, param1, ShapeRasterState.field_a[var42], var43);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var8), "ai.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    DelayedIncomingPacket(long param0, int param1, byte[] param2) {
        try {
          this.field_k = param2;
          this.field_j = param1;
          this.field_n = param0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ai.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_l = "Use this alternative as your account name";
        field_m = "BEST EACH";
    }
}
