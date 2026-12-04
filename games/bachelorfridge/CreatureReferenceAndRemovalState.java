/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureReferenceAndRemovalState {
    static AccountCreationPanel field_b;
    static String field_a;

    final static CreatureRef readPackedCreatureReference(PacketBuffer param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        CreatureRef stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= 1) {
            field_b = (AccountCreationPanel) null;
          }
          var2_int = param0.readUnsignedByte(16711935);
          if (255 == var2_int) {
            return null;
          }
          stackIn_6_0 = new CreatureRef(var2_int >> 5, var2_int & 31);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("qi.D(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_a = null;
        if (param0 != 10) {
          field_a = (String) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static void updateBattleReadyLabel(byte param0) {
        int var2 = BachelorFridge.field_y;
        if ((ActiveBattleScreenState.field_c.field_h.field_h & 1 << ActiveBattleScreenState.field_c.field_n) != 0) {
          ArenaBoardLayout.field_k[10] = ClampOperator.field_k;
          if (param0 < 27) {
            field_b = (AccountCreationPanel) null;
            return;
          }
          return;
        }
        if (0 == ActiveBattleScreenState.field_c.field_h.field_h) {
          ArenaBoardLayout.field_k[10] = SuperSpeedAllAnimation.field_w;
          if (param0 < 27) {
            field_b = (AccountCreationPanel) null;
            return;
          }
          return;
        }
        ArenaBoardLayout.field_k[10] = RandomBrickOperator.field_r;
        if (param0 >= 27) {
          return;
        }
        field_b = (AccountCreationPanel) null;
    }

    final static void clearSharedMouseListener(int param0) {
        Object var1 = null;
        Throwable var2 = null;
        PacketBuffer var3 = null;
        Throwable decompiledCaughtException = null;
        if (param0 != -1) {
          var3 = (PacketBuffer) null;
          CreatureReferenceAndRemovalState.readPackedCreatureReference((PacketBuffer) null, (byte) 14);
        }
        if (null == BacteriumTimedPoseAnimation.field_m) {
          return;
        }
        var1 = BacteriumTimedPoseAnimation.field_m;
        synchronized (var1) {
          BacteriumTimedPoseAnimation.field_m = null;
        }
    }

    static {
        field_a = "Are you sure you want to delete this creature?";
    }
}
