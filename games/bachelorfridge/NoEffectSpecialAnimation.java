/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NoEffectSpecialAnimation extends AnimationNode {
    static char[] field_r;
    static int[] field_s;
    static String field_j;
    private int field_m;
    private ActorAnimation field_q;
    private BattleScreen field_o;
    private CreatureActor field_n;
    static String field_l;
    static String[] field_k;
    static String field_p;

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = 0;
        if (!this.field_q.isLinked((byte) -106)) {
          int var2 = -46 / ((param0 - 71) / 47);
          fieldTemp$0 = this.field_m - 1;
          this.field_m = this.field_m - 1;
          return fieldTemp$0 <= 0 ? true : false;
        }
        return false;
    }

    NoEffectSpecialAnimation(BattleScreen param0, NoEffectSpecialEvent param1) {
        try {
          this.field_o = param0;
          this.field_n = param1.creature.resolveCreatureView(-27449, this.field_o);
          this.field_q = new ActorAnimation(this.field_o, this.field_n);
          this.addChild(27799, this.field_q);
          this.field_n.queueFloatingCreatureText(16761024, 65, ShuffleSpecial.field_q);
          this.field_m = 100;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ra.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 == 11919) {
          field_k = null;
          field_j = null;
          field_r = null;
          field_s = null;
          field_l = null;
          field_p = null;
          return;
        }
        field_p = (String) null;
        field_k = null;
        field_j = null;
        field_r = null;
        field_s = null;
        field_l = null;
        field_p = null;
    }

    static {
        field_j = "You have <%0> unread messages!";
        field_l = "The following settings need to be changed:  ";
        field_s = new int[8192];
        field_p = "OVER <%0>";
        field_k = new String[]{"special", "range", "attack", "hp", "move"};
        field_r = new char[]{(char)91, (char)93, (char)35};
    }
}
