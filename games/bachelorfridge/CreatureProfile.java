/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class CreatureProfile extends IntrusiveNode {
    int[] field_m;
    Random field_p;
    IntrusiveDeque field_h;
    CreatureType field_o;
    int field_q;
    private int[] field_j;
    String field_n;
    private int field_l;
    int[] field_k;
    int field_f;
    static String field_r;
    boolean[] field_g;
    int field_i;

    final boolean hasEquippedMove(int param0, int param1) {
        int var4 = 0;
        int[] var3;
        int var5;
        int var6;
        int[] var7;
        var6 = BachelorFridge.field_y;
        if (param1 != 9) {
          this.field_f = -95;
        }
        var7 = this.field_m;
        var3 = var7;
        for (var4 = 0; var7.length > var4; var4++) {
          var5 = var7[var4];
          if (-1 != var5 &&
            param0 == this.field_o.field_g.field_b[var5]) {
            return true;
          }
        }
        return false;
    }

    final boolean containsMoveFromSlot(int param0, int param1, int[] param2) {
        int var5 = 0;
        int[] var4 = null;
        RuntimeException var4_ref = null;
        int var6 = 0;
        int var7 = 0;
        int[] var8 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = BachelorFridge.field_y;
        try {
          var8 = param2;
          var4 = var8;
          for (var5 = param1; var8.length > var5; var5++) {
            var6 = var8[var5];
            if (var6 != -1 &&
              this.field_o.field_g.field_b[var6] == param0) {
              return true;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_12_0 = var4_ref;
          stackIn_12_1 = new StringBuilder().append("rk.EB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final boolean hasUnlockedAbilityBranch(int param0, int param1) {
        int var4 = BachelorFridge.field_y;
        CreatureFoodSlotEntry var3 = (CreatureFoodSlotEntry) (this.field_h.beginForward((byte) 90));
        while (var3 != null) {
          if (~param1 == ~var3.field_i) {
            return true;
          }
          var3 = (CreatureFoodSlotEntry) (this.field_h.nextForward(0));
        }
        if (param0 != 8) {
          this.field_p = (Random) null;
        }
        return false;
    }

    final void clearAdvancedMoveSlots(byte param0, int param1) {
        int var4 = 0;
        int var3;
        int var5;
        var5 = BachelorFridge.field_y;
        if (0 < param1) {
          return;
        }
        var3 = 88 / ((-81 - param0) / 38);
        for (var4 = 0; this.field_m.length > var4; var4++) {
          if (this.field_m[var4] >= 6) {
            this.field_m[var4] = -1;
          }
        }
    }

    final int getMoveMaxRange(int param0, int param1) {
        BasicMoveDefinition var3;
        if (param0 != 87) {
          this.field_g = (boolean[]) null;
        }
        var3 = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-104, param1));
        if (var3.field_p != 4) {
          return var3.field_t;
        }
        if (this.hasEquippedMove(36, param0 - 78)) {
          return ((PassiveMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(87, 36))).field_r;
        }
        if (this.hasEquippedMove(35, 9)) {
          return ((PassiveMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(param0 ^ 12, 35))).field_r;
        }
        if (!this.hasEquippedMove(34, 9)) {
          return var3.field_t;
        }
        return ((PassiveMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-42, 34))).field_r;
    }

    void writeCreatureData(byte param0, PacketBuffer param1) {
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        CreatureFoodSlotEntry var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        MoveDefinition var7 = null;
        int var8 = 0;
        int var5Lifetime1;
        var6 = BachelorFridge.field_y;
        try {
          param1.writeByte(this.field_o.field_b, 0);
          param1.writeInt((int)this.key, -1615464796);
          param1.writeByte(0, 0);
          var3 = (CreatureFoodSlotEntry) (this.field_h.beginForward((byte) 90));
          if (param0 >= -21) {
            var7 = (MoveDefinition) null;
            this.getAttackDamageMultiplier((MoveDefinition) null, -19);
          }
          param1.writeByte(this.field_h.countWithOffset(0), 0);
          while (var3 != null) {
            param1.writeByte(var3.field_h.field_b, 0);
            param1.writeByte(var3.field_i, 0);
            var3 = (CreatureFoodSlotEntry) (this.field_h.nextForward(0));
          }
          var4 = 1;
          for (var5 = 0; var5 < 13; var5++) {
            if (this.field_g[var5]) {
              var4 = var4 | 1 << var5 + 1;
            }
          }
          param1.writeMedium(-1607631824, var4);
          var8 = 0;
          var5Lifetime1 = var8;
          while (var8 < 5) {
            param1.writeShort(this.field_m[var8], -124);
            var8++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("rk.AA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final double getAttackDamageMultiplier(MoveDefinition param0, int param1) {
        BasicMoveDefinition var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        double stackIn_2_0 = 0.0;
        int stackIn_8_0 = 0;
        double stackIn_9_0 = 0.0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0.kind != 1) {
            stackIn_2_0 = 1.0;
            return stackIn_2_0;
          }
          if (param1 != -5313) {
            CreatureProfile.releaseStatics((byte) 75);
          }
          var3 = (BasicMoveDefinition) (param0);
          stackIn_8_0 = (var3.canAffectLevitatingCreature(27863)) ? 3 : 2;
          var4 = stackIn_8_0;
          stackIn_9_0 = FridgeFoodItem.field_c[this.field_k[var4]] / 100.0;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("rk.RA(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    final static EventEffect readSetFriendlyEffect(int param0, PacketBuffer param1) {
        CreatureRef var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        SetFriendlyEffect stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = CreatureReferenceAndRemovalState.readPackedCreatureReference(param1, (byte) 104);
          if (param0 != 1) {
            field_r = (String) null;
          }
          var3 = param1.readUnsignedByte(16711935);
          stackIn_3_0 = new SetFriendlyEffect(var2, var3);
          return (EventEffect) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("rk.CB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    CreatureProfile(CreatureProfile param0) {
        this(param0.field_o);
        int discarded$0 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        CreatureFoodSlotEntry var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var5 = 0;
        int var3Lifetime1;
        try {
          this.field_n = param0.field_n;
          this.field_q = param0.field_q;
          this.field_h = new IntrusiveDeque();
          var2 = (CreatureFoodSlotEntry) (param0.field_h.beginForward((byte) 90));
          while (var2 != null) {
            this.field_h.addLast(var2.copyOptionSelection((byte) 68), true);
            this.field_g[var2.field_i * 3 - 2] = true;
            var2 = (CreatureFoodSlotEntry) (param0.field_h.nextForward(0));
          }
          ArrayOperations.copy(param0.field_g, 0, this.field_g, 0, this.field_g.length);
          this.field_j = new int[param0.field_j.length];
          for (var3 = 0; this.field_j.length > var3; var3++) {
            this.field_j[var3] = param0.field_j[var3];
          }
          this.field_m = new int[5];
          var5 = 0;
          var3Lifetime1 = var5;
          while (var5 < this.field_m.length) {
            this.field_m[var5] = param0.field_m[var5];
            var5++;
          }
          if (this.containsMoveFromSlot(84, 0, this.field_m)) {
            this.field_k[0] = this.field_k[0] + 1;
          }
          if (this.containsMoveFromSlot(85, 0, this.field_m)) {
            this.field_k[1] = this.field_k[1] + 1;
          }
          if (this.containsMoveFromSlot(86, 0, this.field_m)) {
            this.field_k[2] = this.field_k[2] + 1;
          }
          if (this.containsMoveFromSlot(87, 0, this.field_m)) {
            this.field_k[3] = this.field_k[3] + 1;
          }
          discarded$0 = this.storeUnusedProfileValue(0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_22_0 = var2_ref;
          stackIn_22_1 = new StringBuilder().append("rk.<init>(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    public final int hashCode() {
        int var1 = 1;
        var1 = 31 * var1 + this.field_q;
        var1 = 31 * var1 + (this.field_o != null ? this.field_o.hashCode() : 0);
        return var1;
    }

    private final void resetCreatureName(byte param0) {
        if (param0 >= -87) {
          MoveDefinition var3 = (MoveDefinition) null;
          this.getAttackDamageMultiplier((MoveDefinition) null, -23);
        }
        this.field_n = this.field_o.field_h;
    }

    final void readCreatureProfile(PacketBuffer param0, boolean param1) {
        boolean[] stackIn_8_0 = null;
        int stackIn_8_1 = 0;
        boolean stackIn_9_2 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var6Lifetime1;
        int var4Lifetime1;
        var7 = BachelorFridge.field_y;
        try {
          this.key = (long)param0.readInt(-50);
          param0.position = param0.position + 1;
          var3_int = param0.readUnsignedByte(16711935);
          this.field_h = new IntrusiveDeque();
          for (var4 = 0; var4 < var3_int; var4++) {
            this.field_h.addLast(new CreatureFoodSlotEntry(FoodDefinitionTableState.field_h[param0.readUnsignedByte(16711935)], param0.readUnsignedByte(16711935)), true);
          }
          var4Lifetime1 = param0.readUnsignedMedium(3);
          this.field_j = new int[MagnifierHoverSpriteState.countSetBits(param1, var4Lifetime1) + 1];
          this.field_j[1] = this.field_o.field_g.field_b[1];
          this.field_j[0] = this.field_o.field_g.field_b[0];
          var5 = 2;
          for (var6 = 0; var6 < 13; var6++) {
            stackIn_8_0 = this.field_g;
            stackIn_8_1 = var6;
            stackIn_9_2 = (MissileLaunchTileReveal.bitwiseAnd(var4Lifetime1, 1 << 1 + var6) == 1 << var6 + 1);
            stackIn_8_0[stackIn_8_1] = stackIn_9_2;
            if (this.field_g[var6]) {
              this.field_j[var5] = this.field_o.field_g.field_b[2 + var6];
              var5++;
            }
          }
          this.field_m = new int[5];
          for (var6Lifetime1 = 0; var6Lifetime1 < 5; var6Lifetime1++) {
            this.field_m[var6Lifetime1] = param0.readSignedShort((byte) -85);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("rk.QA(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    final CreatureSpriteRenderer createCreatureModel(byte param0) {
        int var6 = BachelorFridge.field_y;
        int[] var9 = new int[5];
        int[] var8 = var9;
        int[] var7 = var8;
        int[] var2 = var7;
        ArrayOperations.fillInts(var9, 0, 5, this.field_o.field_b);
        int[] var3 = BacteriumHorizontalSlideAnimation.field_l[this.field_h.countWithOffset(0)];
        if (param0 >= -8) {
          field_r = (String) null;
        }
        CreatureFoodSlotEntry var4 = (CreatureFoodSlotEntry) (this.field_h.beginForward((byte) 90));
        int var5 = 1;
        while (var4 != null) {
          var7[var5] = var4.field_h.field_b;
          var5++;
          var4 = (CreatureFoodSlotEntry) (this.field_h.nextForward(0));
        }
        return new CreatureSpriteRenderer(var7[var3[0]], var7[var3[1]], var7[var3[2]], var7[var3[3]], var7[var3[4]], var7[var3[5]], var7[var3[6]], var7[var3[7]], var7[var3[8]], var7[var3[9]], var7[var3[10]]);
    }

    final boolean tryUnlockAbilityWithFood(byte param0, CreatureTableEntry param1, int param2) {
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int[] var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int[] var10 = null;
        int[] var11 = null;
        int var5Lifetime1;
        var9 = BachelorFridge.field_y;
        try {
          var4_int = 1 + this.field_o.findUnlockBranchForFood(73, param1, this.field_g);
          var5 = 0;
          if (var4_int != 0) {
            if (var4_int > 1 &&
              param2 <= 0) {
              return false;
            }
            if (var4_int == 3 &&
              this.field_h.countWithOffset(0) < 1) {
              return false;
            }
            if (var4_int == 4 &&
              this.field_h.countWithOffset(0) < 2) {
              return false;
            }
            this.field_g[-2 + 3 * var4_int] = true;
            this.field_h.addLast(new CreatureFoodSlotEntry(param1, var4_int), true);
            var5Lifetime1 = 3 * var4_int;
            this.field_i = var5Lifetime1;
          } else {
            var5Lifetime1 = this.field_o.findAbilitySlotForFood(param1, 0, this.field_g);
            if (var5Lifetime1 == -1) {
              return false;
            }
            this.field_g[var5Lifetime1] = true;
            this.field_i = 2 + var5Lifetime1;
          }
          var11 = new int[1 + this.field_j.length];
          var10 = var11;
          var6 = var10;
          var7 = 0;
          var8 = -81 % ((-25 - param0) / 62);
          while (var7 < this.field_j.length) {
            var6[var7] = this.field_j[var7];
            var7++;
          }
          var6[var11.length - 1] = this.field_o.field_g.field_b[var5Lifetime1 + 2];
          this.field_j = var6;
          this.field_f = param1.field_b;
          Crc32Table.handleCurrentTutorialEvent(35, (byte) -106);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_30_0 = var4;
          stackIn_30_1 = new StringBuilder().append("rk.JB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void releaseStatics(byte param0) {
        field_r = null;
        if (param0 <= 92) {
          field_r = (String) null;
        }
    }

    final int getAttackShape(int param0, int param1) {
        BasicMoveDefinition var3;
        if (param0 <= 122) {
          this.field_j = (int[]) null;
        }
        var3 = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(114, param1));
        if (var3.field_p != 4) {
          return var3.field_r;
        }
        if (this.hasEquippedMove(53, 9)) {
          return ((PassiveMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-82, 53))).field_q;
        }
        return var3.field_r;
    }

    private final int storeUnusedProfileValue(int param0) {
        this.field_l = param0;
        return this.field_l;
    }

    public final boolean equals(Object param0) {
        CreatureProfile var2 = null;
        RuntimeException var2_ref = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == this) {
            return true;
          }
          if (param0 == null) {
            return false;
          }
          if (this.getClass() != param0.getClass()) {
            return false;
          }
          var2 = (CreatureProfile) (param0);
          if (var2.field_q != this.field_q) {
            return false;
          }
          if (this.field_o == null) {
            if (var2.field_o != null) {
              return false;
            }
          } else {
            if (!this.field_o.equals(var2.field_o)) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_26_0 = var2_ref;
          stackIn_26_1 = new StringBuilder().append("rk.equals(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    CreatureProfile(CreatureType param0) {
        int discarded$0 = 0;
        this.field_q = 1;
        this.field_j = new int[2];
        this.field_h = new IntrusiveDeque();
        this.field_g = new boolean[13];
        this.field_f = -1;
        try {
          this.field_o = param0;
          if (null == this.field_o) {
            throw new RuntimeException("You're not supposed to be able to breed random creatures any more!");
          }
          this.resetCreatureName((byte) -107);
          this.field_k = new int[4];
          ArrayOperations.copy(this.field_o.field_l, 0, this.field_k, 0, 4);
          this.field_p = new Random();
          this.field_j[1] = this.field_o.field_g.field_b[1];
          this.field_m = new int[5];
          this.field_j[0] = this.field_o.field_g.field_b[0];
          ArrayOperations.fillInts(this.field_m, 0, this.field_m.length, -1);
          this.field_m[0] = 0;
          this.field_m[1] = 1;
          discarded$0 = this.storeUnusedProfileValue(0);
          this.key = (long)DiveBomberAnimation.nextIntBelowBound(2147483647, this.field_p, -2147483648);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_r = "Reject <%0> from this game";
    }
}
