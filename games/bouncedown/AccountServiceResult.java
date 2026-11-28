/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    String[] suggestions;
    boolean success;
    static String field_b;
    static String field_e;
    int statusCode;
    String message;
    boolean field_a;

    public static void clearAccountFormText(byte param0) {
        field_b = null;
        if (param0 > -31) {
          AccountServiceResult.markCurrentAppletStartup((byte) 118);
          field_e = null;
          return;
        }
        field_e = null;
    }

    final static void markCurrentAppletStartup(byte param0) {
        StartupLogoRenderer.setAppletStartupMarker((byte) -118, DiskCacheWorker.getActiveApplet(0));
        if (param0 >= -60) {
          field_e = (String) null;
        }
    }

    final static void submitLoginCredentials(int param0, String param1, String param2) {
        try {
          MarkerSliderWidget.startLoginWithCredentials(param2, false, param1, 0);
          if (param0 != -8742) {
            AccountServiceResult.clearAccountFormText((byte) -58);
          }
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "rg.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    static {
        field_b = "Enter a password for this account. Try to pick a strong password that can't easily be guessed.";
        field_e = "Go Back";
    }
}
