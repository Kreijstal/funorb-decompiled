/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameCheck {
    static BitmapFont field_d;
    private boolean field_c;
    private String field_b;
    private boolean field_a;

    public static void clearStaticReferences(byte param0) {
        if (param0 != 84) {
          AccountNameCheck.clearStaticReferences((byte) 97);
          field_d = null;
          return;
        }
        field_d = null;
    }

    final boolean isComplete(int param0) {
        if (param0 > -16) {
          this.field_b = (String) null;
          return this.field_c;
        }
        return this.field_c;
    }

    final String getCheckedName(int param0) {
        if (param0 != -16955) {
          return (String) null;
        }
        return this.field_b;
    }

    final void complete(boolean param0, int param1) {
        if (param1 != 10518) {
          return;
        }
        this.field_a = param0 ? true : false;
        this.field_c = true;
    }

    final boolean isAccepted(int param0) {
        if (param0 != 27937) {
          this.field_b = (String) null;
          return this.field_a;
        }
        return this.field_a;
    }

    AccountNameCheck(String param0) {
        this.field_c = false;
        this.field_a = false;
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ve.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
