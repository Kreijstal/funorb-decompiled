/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StopFloodEffect extends EventEffect {
    static int field_i;
    static AccountRequestState field_j;
    static int field_k;

    StopFloodEffect() {
    }

    final void write(PacketBuffer param0, byte param1) {
        try {
          int var3_int = 91 % ((34 - param1) / 58);
          super.write(param0, (byte) 126);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "kq.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -91) {
          StopFloodEffect.clearStaticReferences((byte) -84);
          field_j = null;
          return;
        }
        field_j = null;
    }

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        try {
          param1.field_l = false;
          if (param2 != 12) {
            PacketBuffer var5 = (PacketBuffer) null;
            this.write((PacketBuffer) null, (byte) 108);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "kq.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_j = new AccountRequestState();
        field_k = 0;
    }
}
