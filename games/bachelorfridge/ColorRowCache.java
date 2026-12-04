/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ColorRowCache {
    private int field_i;
    private int field_j;
    private int[][][] field_c;
    private FoodDefinitionTableState[] field_e;
    private int field_h;
    static GameConnectionPhase field_a;
    private IntrusiveDeque field_f;
    private int field_g;
    static int field_d;
    boolean field_b;

    final void clearColorRows(boolean param0) {
        int var2 = 0;
        int var3 = BachelorFridge.field_y;
        if (param0) {
          ColorRowCache.releaseStatics(-90);
        }
        for (var2 = 0; this.field_i > var2; var2++) {
          this.field_c[var2][0] = null;
          this.field_c[var2][1] = null;
          this.field_c[var2][2] = null;
          this.field_c[var2] = (int[][]) null;
        }
        this.field_c = (int[][][]) null;
        this.field_e = null;
        this.field_f.clear(70);
        this.field_f = null;
    }

    final static void advanceLobbyInterfaceTimers(byte param0) {
        if (param0 != -116) {
          return;
        }
        SlidingFoodIcon.tickChatPanelTransition((byte) 117);
        CreatureArtworkAndCatalogState.decrementLobbyTransitionTimers(-10901);
    }

    final static void clearSharedDrawingContexts(byte param0) {
        if (param0 != -15) {
          field_a = (GameConnectionPhase) null;
        }
        if (null != BoardChangeBatch.field_l) {
          BoardChangeBatch.field_l.dispose();
        }
        if (null != CreatureFeedingTutorialLesson.field_m) {
          CreatureFeedingTutorialLesson.field_m.dispose();
        }
    }

    public static void releaseStatics(int param0) {
        int var1 = 21 % ((81 - param0) / 37);
        field_a = null;
    }

    final static void fillClippedBorderedEllipse(int param0, int param1, byte param2, int param3, int param4, int param5, int param6, int param7) {
        int stackIn_10_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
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
        int var39 = 0;
        int var40 = 0;
        int var41 = 0;
        int var42 = 0;
        int var43 = 0;
        int var44 = 0;
        int var45 = 0;
        int var47 = 0;
        int[] var57 = null;
        int[] var58 = null;
        int[] var59 = null;
        int var40Lifetime1;
        int var41Lifetime1;
        int var42Lifetime1;
        int var43Lifetime1;
        var47 = BachelorFridge.field_y;
        try {
          var8_int = 0;
          var9 = param3;
          var10 = 0;
          var11 = -param0 + param7;
          var12 = -param0 + param3;
          var13 = param7 * param7;
          var14 = param3 * param3;
          var15 = var11 * var11;
          var16 = var12 * var12;
          var17 = var14 << 1;
          var18 = var13 << 1;
          var19 = var16 << 1;
          var20 = var15 << 1;
          var21 = param3 << 1;
          var22 = var12 << 1;
          var23 = (-var21 + 1) * var13 + var17;
          var24 = var14 - (-1 + var21) * var18;
          if (param2 > -74) {
            return;
          }
          var25 = (-var22 + 1) * var15 + var19;
          var26 = var16 - var20 * (var22 - 1);
          var27 = var13 << 2;
          var28 = var14 << 2;
          var29 = var15 << 2;
          var30 = var16 << 2;
          var31 = 3 * var17;
          var32 = var18 * (-3 + var21);
          var33 = var19 * 3;
          var34 = (var22 - 3) * var20;
          var35 = var28;
          var36 = (param3 - 1) * var27;
          var37 = var30;
          var38 = (var12 - 1) * var29;
          if (SpriteTileOperator.field_q <= param5 &&
            param5 <= GreenCreatureParticleBurst.field_n) {
            var57 = ShapeRasterState.field_b[param5];
            var40 = IntHashTable.clampToRange(DualLinkNode.field_l, -param7 + param6, SnowAnimation.field_x, 0);
            var41 = IntHashTable.clampToRange(DualLinkNode.field_l, param6 + param7, SnowAnimation.field_x, 0);
            var42 = IntHashTable.clampToRange(DualLinkNode.field_l, param6 - var11, SnowAnimation.field_x, 0);
            var43 = IntHashTable.clampToRange(DualLinkNode.field_l, param6 + var11, SnowAnimation.field_x, 0);
            TargetedAttackEvent.fillRasterSpan(param1, var40, var57, 7, var42);
            TargetedAttackEvent.fillRasterSpan(param4, var42, var57, 7, var43);
            TargetedAttackEvent.fillRasterSpan(param1, var43, var57, 7, var41);
          }
          while (true) {
            if (0 >= var9) {
              return;
            }
            stackIn_10_0 = (var12 < var9) ? 0 : 1;
            var39 = stackIn_10_0;
            if (var23 < 0) {
              while (0 > var23) {
                var23 = var23 + var31;
                var24 = var24 + var35;
                var31 = var31 + var28;
                var35 = var35 + var28;
                var8_int++;
              }
            }
            if (var39 != 0) {
              if (var25 < 0) {
                while (var25 < 0) {
                  var25 = var25 + var33;
                  var26 = var26 + var37;
                  var33 = var33 + var30;
                  var10++;
                  var37 = var37 + var30;
                }
              }
              if (var26 < 0) {
                var25 = var25 + var33;
                var26 = var26 + var37;
                var33 = var33 + var30;
                var37 = var37 + var30;
                var10++;
              }
              var25 = var25 - var38;
              var26 = var26 - var34;
              var34 = var34 - var29;
              var38 = var38 - var29;
            }
            if (var24 < 0) {
              var23 = var23 + var31;
              var24 = var24 + var35;
              var35 = var35 + var28;
              var8_int++;
              var31 = var31 + var28;
            }
            var24 = var24 - var32;
            var23 = var23 - var36;
            var36 = var36 - var27;
            var9--;
            var32 = var32 - var27;
            var40Lifetime1 = -var9 + param5;
            var41Lifetime1 = param5 + var9;
            if (var41Lifetime1 < SpriteTileOperator.field_q) {
              continue;
            }
            if (GreenCreatureParticleBurst.field_n < var40Lifetime1) {
              continue;
            }
            var42Lifetime1 = IntHashTable.clampToRange(DualLinkNode.field_l, param6 + var8_int, SnowAnimation.field_x, 0);
            var43Lifetime1 = IntHashTable.clampToRange(DualLinkNode.field_l, -var8_int + param6, SnowAnimation.field_x, 0);
            if (var39 == 0) {
              if (var40Lifetime1 >= SpriteTileOperator.field_q) {
                TargetedAttackEvent.fillRasterSpan(param1, var43Lifetime1, ShapeRasterState.field_b[var40Lifetime1], 7, var42Lifetime1);
              }
              if (GreenCreatureParticleBurst.field_n < var41Lifetime1) {
                continue;
              }
              TargetedAttackEvent.fillRasterSpan(param1, var43Lifetime1, ShapeRasterState.field_b[var41Lifetime1], 7, var42Lifetime1);
              continue;
            }
            var44 = IntHashTable.clampToRange(DualLinkNode.field_l, var10 + param6, SnowAnimation.field_x, 0);
            var45 = IntHashTable.clampToRange(DualLinkNode.field_l, param6 - var10, SnowAnimation.field_x, 0);
            if (SpriteTileOperator.field_q <= var40Lifetime1) {
              var58 = ShapeRasterState.field_b[var40Lifetime1];
              TargetedAttackEvent.fillRasterSpan(param1, var43Lifetime1, var58, 7, var45);
              TargetedAttackEvent.fillRasterSpan(param4, var45, var58, 7, var44);
              TargetedAttackEvent.fillRasterSpan(param1, var44, var58, 7, var42Lifetime1);
            }
            if (GreenCreatureParticleBurst.field_n < var41Lifetime1) {
              continue;
            }
            var59 = ShapeRasterState.field_b[var41Lifetime1];
            TargetedAttackEvent.fillRasterSpan(param1, var43Lifetime1, var59, 7, var45);
            TargetedAttackEvent.fillRasterSpan(param4, var45, var59, 7, var44);
            TargetedAttackEvent.fillRasterSpan(param1, var44, var59, 7, var42Lifetime1);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var8), "eia.G(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final int[][][] getAllColorRows(int param0) {
        int var3 = 0;
        int var4 = BachelorFridge.field_y;
        if (this.field_i != this.field_h) {
          throw new RuntimeException("Can only retrieve a full image cache");
        }
        int var2 = -67 / ((param0 + 35) / 46);
        for (var3 = 0; var3 < this.field_i; var3++) {
          this.field_e[var3] = CreatureHitFlashAnimation.field_g;
        }
        return this.field_c;
    }

    final int[][] getColorRow(int param0, int param1) {
        boolean stackIn_7_1 = false;
        boolean stackIn_18_1 = false;
        FoodDefinitionTableState var3;
        FoodDefinitionTableState var4;
        int var5;
        FoodDefinitionTableState var4Lifetime1;
        FoodDefinitionTableState var4Lifetime2;
        var5 = BachelorFridge.field_y;
        if (param1 != -858) {
          return (int[][]) null;
        }
        if (this.field_h == this.field_i) {
          stackIn_18_1 = (this.field_e[param0] == null);
          this.field_b = stackIn_18_1;
          this.field_e[param0] = CreatureHitFlashAnimation.field_g;
          return this.field_c[param0];
        }
        if (this.field_i == 1) {
          stackIn_7_1 = (this.field_j != param0);
          this.field_b = stackIn_7_1;
          this.field_j = param0;
          return this.field_c[0];
        }
        var3 = this.field_e[param0];
        var4 = var3;
        var4Lifetime1 = var3;
        if (var3 == null) {
          this.field_b = true;
          if (this.field_g < this.field_i) {
            var3 = new FoodDefinitionTableState(param0, this.field_g);
            this.field_g = this.field_g + 1;
          } else {
            var4Lifetime2 = (FoodDefinitionTableState) (this.field_f.beginBackward(param1 + 864));
            var3 = new FoodDefinitionTableState(param0, var4Lifetime2.field_g);
            this.field_e[var4Lifetime2.field_k] = null;
            var4Lifetime2.unlink(false);
          }
          this.field_e[param0] = var3;
        } else {
          this.field_b = false;
        }
        this.field_f.addFirst(-52, var3);
        return this.field_c[var3.field_g];
    }

    ColorRowCache(int param0, int param1, int param2) {
        this.field_g = 0;
        this.field_j = -1;
        this.field_f = new IntrusiveDeque();
        this.field_b = false;
        this.field_i = param0;
        this.field_h = param1;
        this.field_e = new FoodDefinitionTableState[this.field_h];
        this.field_c = new int[this.field_i][3][param2];
    }

    static {
    }
}
