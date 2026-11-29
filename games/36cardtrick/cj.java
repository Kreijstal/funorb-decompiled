/*
 * Decompiled by CFR-JS 0.4.0.
 */
class cj extends DualLinkNode {
    static String field_k;
    static String field_m;
    static int[] field_l;

    cj() {
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        field_l = null;
        if (param0 != 110) {
          return;
        }
        field_m = null;
    }

    final static void initializeAccountUiResources(ResourceArchive param0, boolean param1, ResourceArchive param2, ResourceArchive param3, int param4) {
        try {
          NameSuggestionSupport.field_a = AccountServiceResult.createAccountNameValidationResult(false, "");
          NameSuggestionSupport.field_a.setValidationResult(16511, false);
          CommonUiResources.loadCommonUiResources(param2, param3, param0, -25188);
          we.initializeDialogHost(0);
          if (param4 < 125) {
            cj.clearStaticReferences((byte) 57);
          }
          ResizableModalDialog.field_P = GuestPlayConfirmationForm.field_F;
          DirectByteArrayStore.field_d = GuestPlayConfirmationForm.field_F;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "cj.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    static {
        field_m = "Cancel";
    }
}
