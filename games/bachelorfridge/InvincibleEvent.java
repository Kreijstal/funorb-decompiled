/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InvincibleEvent extends SpecialEvent {
    static int field_s;
    static boolean[] field_q;
    static Sprite field_r;

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        InvincibleAnimation stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            field_r = (Sprite) null;
          }
          stackIn_3_0 = new InvincibleAnimation(param1, this);
          return (AnimationNode) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("wga.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    InvincibleEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.moveId = param0.readUnsignedShort((byte) 99);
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
          stackIn_7_1 = new StringBuilder().append("wga.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    InvincibleEvent(int param0, CreatureRef param1) {
        super(param0, param1);
    }

    public static void releaseStatics(byte param0) {
        field_r = null;
        int var1 = 63 % ((param0 - 30) / 59);
        field_q = null;
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          int var3_int = 123 / ((param1 - 12) / 35);
          this.applySpecialEventUpdates(param0, (byte) -2);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wga.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static QuickChatParameterType[] getQuickChatParameterTypes(int param0) {
        if (param0 == 0) {
          return new QuickChatParameterType[]{MidiNote.field_i, DamageTileEffect.field_j, MoveCreatureEffect.field_k, HailEvent.field_u, Crc32Table.field_b, CreatureStatusCallout.field_j, ShapeRasterState.field_d, SingleButtonNoticeDialog.field_l, PetAttackEvent.field_r, SpiltMilkSpecial.field_p, BananarangSpecial.field_p, QuarterWaveTrigTable.field_d, MaskBlendOperator.field_l, FridgeFoodListState.field_a};
        }
        return (QuickChatParameterType[]) null;
    }

    static {
        field_q = new boolean[112];
        field_s = 0;
    }
}
