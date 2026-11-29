/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FieldValidationStatus {
    static String field_b;
    static int field_c;
    static int field_a;
    static RgbSprite[] field_d;

    final static void initializeAccountInterface(ResourceArchive param0, int param1, boolean param2, ResourceArchive param3, ResourceArchive param4) {
        try {
          AccountFormAndClientSupport.field_a = StartupAssetAndAccountSupport.createEmailAvailabilityQuery("", -6728);
          AccountFormAndClientSupport.field_a.completeAvailabilityCheck(false, param1 + 64187);
          IntrusiveNode.loadCommonInterfaceAssets(param0, param1 ^ 122, param4, param3);
          QuickChatPhraseArchive.initializeAccountDialogs((byte) -81);
          RichTextWidget.field_S = PendingAccountFormState.field_a;
          ModalDialog.field_Q = PendingAccountFormState.field_a;
          if (param1 != 0) {
            field_d = (RgbSprite[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "fi.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void resetStaticState(byte param0) {
        field_d = null;
        field_b = null;
        if (param0 > -121) {
          field_a = -5;
        }
    }

    static {
        field_b = "Waiting for graphics";
        field_c = 0;
    }
}
