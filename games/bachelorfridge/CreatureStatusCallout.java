/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureStatusCallout extends AnimationNode {
    static boolean field_p;
    private String field_k;
    static String field_l;
    private int field_n;
    private CreatureActor field_o;
    static QuickChatParameterType field_j;
    private int field_m;

    private final void checkCreatureStatusCalloutGuard(int param0) {
        if (param0 != 7) {
          field_l = (String) null;
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 10) {
          return;
        }
        field_l = null;
        field_j = null;
    }

    final boolean isFinished(byte param0) {
        if (this.field_n == 0) {
          this.field_o.queueFloatingCreatureText(this.field_m, 97, this.field_k);
        }
        int var2 = 122 % ((param0 - 71) / 47);
        int fieldTemp$0 = this.field_n + 1;
        this.field_n = this.field_n + 1;
        if (fieldTemp$0 < this.getCalloutDuration(-12304)) {
          return false;
        }
        this.checkCreatureStatusCalloutGuard(7);
        return true;
    }

    private final int getCalloutDuration(int param0) {
        if (param0 != -12304) {
          this.isFinished((byte) 38);
          return 10;
        }
        return 10;
    }

    CreatureStatusCallout(CreatureActor param0, String param1, int param2) {
        try {
          this.field_k = param1;
          this.field_m = param2;
          this.field_o = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_l = "Asking to join <%0>'s game...";
        field_j = new QuickChatParameterType(7, 0, 1, 1);
    }
}
