/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureMovementDefinition extends MoveDefinition {
    static String field_n;
    static String field_p;
    static UiComponent field_o;
    static String field_m;

    public static void releaseStatics(boolean param0) {
        if (!param0) {
          return;
        }
        field_m = null;
        field_p = null;
        field_o = null;
        field_n = null;
    }

    CreatureMovementDefinition(int param0, int param1, int param2, String param3, String param4, int param5, int param6) {
        super(2, param0, param1, param2, param5, param6);
        try {
          this.description = param4;
          this.name = param3;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tv.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
        field_n = "View stats";
        field_p = "You need to play <%0> more rated games to unlock this option.";
        field_m = "Rating";
    }
}
