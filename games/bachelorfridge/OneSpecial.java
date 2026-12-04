/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OneSpecial extends SpecialOrder {
    static String field_q;
    static Sprite field_r;
    static int[] field_p;
    static String field_s;

    OneSpecial(int param0, BattleCreature param1, CreatureRef param2) {
        super(param0, param1);
        try {
          this.field_j = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "qga.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final boolean trySpawnOnManhattanRing(BattleState param0, int param1, BattleCreature param2, OneEvent param3, byte param4, int param5, int param6) {
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        var9 = BachelorFridge.field_y;
        try {
          var8_int = 0;
          while (true) {
            if (param6 <= var8_int) {
              if (param4 == -90) {
                return false;
              }
              return false;
            }
            if (this.tryQueueCreatureSpawn(param1 - var8_int, param5 - param6 + var8_int, param2, true, param3, param0)) {
              return true;
            }
            if (this.tryQueueCreatureSpawn(param1 + var8_int, param6 + (param5 - var8_int), param2, true, param3, param0)) {
              return true;
            }
            if (this.tryQueueCreatureSpawn(-param6 + (param1 + var8_int), var8_int + param5, param2, true, param3, param0)) {
              return true;
            }
            if (!this.tryQueueCreatureSpawn(param1 + param6 - var8_int, -var8_int + param5, param2, true, param3, param0)) {
              var8_int++;
              continue;
            }
            break;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_25_0 = var8;
          stackIn_25_1 = new StringBuilder().append("qga.E(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',');
          if (param3 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    private final boolean canSpawnCreatureAt(BattleState param0, int param1, int param2, BattleCreature param3, int param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 < 0) {
            return false;
          }
          if (param2 >= param0.width) {
            return false;
          }
          if (param1 >= 0 &&
            param1 < param0.height) {
            if (!param3.canTraverseTerrain(param0.tiles[param2][param1].terrain, false)) {
              return false;
            }
            if (null != param0.tiles[param2][param1].occupant) {
              return false;
            }
            var6_int = 24 % ((-15 - param4) / 32);
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_20_0 = var6;
          stackIn_20_1 = new StringBuilder().append("qga.D(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param4).append(')').toString());
        }
    }

    private final boolean tryQueueCreatureSpawn(int param0, int param1, BattleCreature param2, boolean param3, OneEvent param4, BattleState param5) {
        RuntimeException var7 = null;
        BattleState var8 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.canSpawnCreatureAt(param5, param0, param1, param2, 79)) {
            return false;
          }
          if (!param3) {
            var8 = (BattleState) null;
            this.createEvent((BattleState) null, 4);
          }
          param4.effects.addLast(new MoveCreatureEffect(new CreatureRef(param2), param1, param0), param3);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_10_0 = var7;
          stackIn_10_1 = new StringBuilder().append("qga.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param5 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final CreatureEvent createEvent(BattleState param0, int param1) {
        boolean discarded$1 = false;
        RuntimeException var3 = null;
        OneEvent var4 = null;
        BattleCreature var5 = null;
        int var6 = 0;
        DamageEffect var7 = null;
        int var8 = 0;
        BattleCreature var9 = null;
        BattleCreature var10 = null;
        NoEffectSpecialEvent stackIn_7_0 = null;
        OneEvent stackIn_13_0 = null;
        OneEvent stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = BachelorFridge.field_y;
        try {
          var10 = this.creature.resolveCreature(77, param0);
          var4 = new OneEvent(this.moveId, new CreatureRef(var10));
          if (param1 != 3) {
            var9 = (BattleCreature) null;
            discarded$1 = this.canSpawnCreatureAt((BattleState) null, -99, -115, (BattleCreature) null, -106);
          }
          var5 = this.field_j.resolveCreature(79, param0);
          if (var5 != null &&
            !var5.isDown(param1 - 109)) {
            var6 = 1;
            while (true) {
              if (8 <= var6) {
                stackIn_16_0 = var4;
                return (CreatureEvent) ((Object) stackIn_16_0);
              }
              if (!this.trySpawnOnManhattanRing(param0, var10.tileY, var5, var4, (byte) -90, var10.tileX, var6)) {
                var6++;
                continue;
              }
              break;
            }
            var7 = new DamageEffect(this.field_j, false, 1, 20, 0);
            var4.effects.addLast(var7, true);
            stackIn_13_0 = var4;
            return (CreatureEvent) ((Object) stackIn_13_0);
          }
          stackIn_7_0 = new NoEffectSpecialEvent(new CreatureRef(var10));
          return (CreatureEvent) ((Object) stackIn_7_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_19_0 = var3;
          stackIn_19_1 = new StringBuilder().append("qga.A(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void releaseStatics(byte param0) {
        field_s = null;
        field_r = null;
        field_p = null;
        if (param0 >= -42) {
          field_r = (Sprite) null;
          field_q = null;
          return;
        }
        field_q = null;
    }

    static {
        field_q = "<%0> is not on your friend list.";
        field_s = "Delete";
        field_p = new int[]{50, 7, 7, 5, 6, 6, 6, 7, 6};
    }
}
