/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmEmailLabelState {
    static EmailValidationError field_c;
    static String field_b;
    static int field_a;

    final static void enqueueAndSendResultSubmission(int param0, int param1, CircleSectorRasterizer param2) {
        try {
          if (param1 < 91) {
            field_a = -26;
          }
          IntrusiveDeque.field_d.addLast(param2, true);
          RageAnimation.writeQueuedResultSubmission(param0, param2, (byte) -48);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rm.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_b = null;
        field_c = null;
        if (param0 >= -93) {
          ConfirmEmailLabelState.releaseStatics(-6);
        }
    }

    static {
        field_c = new EmailValidationError();
        field_b = "Confirm Email:";
        field_a = 50;
    }
}
