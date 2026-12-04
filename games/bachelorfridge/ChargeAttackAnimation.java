/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChargeAttackAnimation extends CreatureAttackAnimation {
    private BattleScreen field_p;
    private ChargeAttackEvent field_q;
    static int field_o;

    final void finishAttackAnimation(int param0) {
        if (param0 < 16) {
          ChargeAttackAnimation.writeLeaveLobbyGameRequest(-101, 125, -52);
        }
    }

    final static void writeLeaveLobbyGameRequest(int param0, int param1, int param2) {
        BitPacketBuffer var3 = null;
        if (param2 == 1) {
          var3 = StandardContentDialog.field_fb;
          var3.writeCipheredByte(param0, (byte) 99);
          var3.writeByte(3, 0);
          var3.writeByte(9, 0);
          var3.writeShort(param1, -127);
          return;
        }
    }

    ChargeAttackAnimation(BattleScreen param0, ChargeAttackEvent param1) {
        super(param0, param1);
        CreatureActor var3 = null;
        CreatureActor var5 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          this.field_p = param0;
          this.field_q = param1;
          var5 = this.field_q.creature.resolveCreatureView(-27449, this.field_p);
          var3 = var5;
          if (var5.field_s.isDown(-84)) {
            return;
          }
          var5.field_s.applyMoveCooldown(this.field_q.moveId, (byte) -106);
          var5.playAnimation(-1, 1);
          if (this.field_q.field_r) {
            var5.queueFloatingCreatureText(16777152, 14, BattleSoundAndDisarmState.field_c);
          } else {
            if (!this.field_q.field_n) {
              CreaturePartAnimationReference.findMoveDefinitionById(109, this.field_q.moveId);
              this.highlightAttackArea(-120);
            } else {
              var5.queueFloatingCreatureText(16761024, 110, PerlinNoiseOperator.field_o);
            }
          }
          this.addChild(27799, new MoveEventAnimation(this.field_p, this.field_q.creature, this.field_q.moveId, this.field_q.field_q, this.field_q.field_v, false));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("rja.<init>(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
    }
}
