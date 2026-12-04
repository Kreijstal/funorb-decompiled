/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MarkBattleTileChange extends BoardChange {
    private int field_q;
    static String field_p;
    static UiComponent field_n;
    static String field_o;
    private int field_m;

    final void applyToBattle(boolean param0, BattleState param1) {
        try {
          param1.tiles[this.field_q][this.field_m].field_m = true;
          if (param0) {
            PacketBuffer var4 = (PacketBuffer) null;
            this.writePayload((PacketBuffer) null, (byte) 17);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oca.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void writePayload(PacketBuffer param0, byte param1) {
        try {
          param0.writeByte(this.field_q, 0);
          param0.writeByte(this.field_m, 0);
          int var3_int = 118 % ((37 - param1) / 38);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oca.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void applyForAnimation(BoardChangeAnimation param0, int param1) {
        if (param1 > -2) {
          return;
        }
        try {
          param0.field_o.markTileWithRedEffect(30996, this.field_q, this.field_m);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oca.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 <= -20) {
          field_o = null;
          field_n = null;
          field_p = null;
          return;
        }
        MarkBattleTileChange.clearStaticReferences((byte) 63);
        field_o = null;
        field_n = null;
        field_p = null;
    }

    MarkBattleTileChange(int param0, int param1) {
        this.field_m = param1;
        this.field_q = param0;
        this.field_j = 1;
    }

    MarkBattleTileChange(PacketBuffer param0) {
        try {
          this.field_j = 1;
          this.field_q = param0.readUnsignedByte(16711935);
          this.field_m = param0.readUnsignedByte(16711935);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oca.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_o = "This option is restricted. Your rating is currently <%0>.<br>Can you achieve the qualifying rating of <%1>?";
    }
}
