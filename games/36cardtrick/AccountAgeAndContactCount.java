/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountAgeAndContactCount {
    static int field_c;
    static char[] field_a;
    static int field_b;

    public static void clearStaticReferences(int param0) {
        if (param0 != 93) {
          return;
        }
        field_a = null;
    }

    final static void settleAccountDialogTransitions(int param0) {
        int var1 = 106 % ((param0 + 19) / 61);
        EmailFormatValidator.snapAccountDialogsAndResetTooltip((byte) -88);
    }

    final static void discardCountryListResponse(int param0, String param1) {
        try {
          if (param0 != 564) {
            field_a = (char[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ok.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = new char[]{(char)91, (char)93, (char)35};
    }
}
