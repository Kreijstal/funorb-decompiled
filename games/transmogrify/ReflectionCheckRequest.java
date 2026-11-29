/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReflectionCheckRequest extends IntrusiveNode {
    static int field_n;
    int field_p;
    byte[][][] field_g;
    int[] field_j;
    int[] field_h;
    PlatformTask[] field_o;
    static String[] field_l;
    PlatformTask[] field_m;
    int[] field_k;
    static int[] field_q;
    int field_i;

    final static LoginFieldValue createCurrentLoginFieldValue(int param0) {
        if (param0 <= 0) {
          return new LoginFieldValue(RichTextWidget.getLoginNameForDialog(23), AccountNameAndEmailValidation.isAccountNameValidationPending((byte) -76));
        }
        field_n = -53;
        return new LoginFieldValue(RichTextWidget.getLoginNameForDialog(23), AccountNameAndEmailValidation.isAccountNameValidationPending((byte) -76));
    }

    public static void clearStaticReferences(int param0) {
        field_q = null;
        if (param0 != 2) {
          return;
        }
        field_l = null;
    }

    final static void setPendingDialogAction(int param0, int param1) {
        GameSessionSummary.field_e = param1;
        if (param0 < 104) {
          ReflectionCheckRequest.getOverlayContentHeight((byte) -122);
        }
    }

    final static int getOverlayContentHeight(byte param0) {
        if (param0 != 101) {
          field_l = (String[]) null;
          return DisplayNameAndSessionState.field_d;
        }
        return DisplayNameAndSessionState.field_d;
    }

    ReflectionCheckRequest() {
    }

    static {
        field_n = 2;
        field_l = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
    }
}
