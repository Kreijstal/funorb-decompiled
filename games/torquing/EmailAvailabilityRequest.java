/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailAvailabilityRequest {
    private boolean field_f;
    static int[] field_b;
    static int field_d;
    static String field_h;
    static BufferedSocket field_a;
    static int[] field_e;
    private String field_c;
    private boolean field_g;

    final void complete(int param0, boolean param1) {
        int var3 = -77 / ((param0 - 29) / 42);
        this.field_f = true;
        this.field_g = param1 ? true : false;
    }

    public static void clearStaticReferences(int param0) {
        field_h = null;
        int var1 = -1 / ((-61 - param0) / 39);
        field_e = null;
        field_b = null;
        field_a = null;
    }

    final boolean isAvailable(int param0) {
        if (param0 != 484) {
          this.complete(36, true);
          return this.field_g;
        }
        return this.field_g;
    }

    final String getEmailAddress(byte param0) {
        if (param0 >= -93) {
          field_a = (BufferedSocket) null;
          return this.field_c;
        }
        return this.field_c;
    }

    final boolean isComplete(int param0) {
        if (param0 != 484) {
          return false;
        }
        return this.field_f;
    }

    EmailAvailabilityRequest(String param0) {
        this.field_f = false;
        this.field_g = false;
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "up.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new int[8192];
        field_h = "You have <%0> unread messages!";
        field_e = new int[]{413, 413, 529, 427, 451, 0, 484, 484, 484, 484, 384, 484};
    }
}
