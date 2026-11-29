/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OverlayFontSetup {
    static java.awt.Image field_c;
    static BinaryBitmapFont field_a;
    static String field_b;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        if (param0 < 26) {
          OverlayFontSetup.clearStaticReferences((byte) 26);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static void configureOverlayFonts(BitmapFont param0, int param1, int param2, BitmapFont param3) {
        try {
          AchievementNotice.field_m = param2;
          LoginPacketAndOverlayResources.field_c = param3;
          GameKeyHandler.field_b = param0;
          TextFieldValidator.setOverlayAnchorPosition(false, SoftwareRasterizer.field_c / param1, SoftwareRasterizer.field_g / 2);
          WordSubmissionController.setOverlayFontMetrics(param0.field_D, param3.field_D, -47, param0.field_D + param0.field_t, param3.field_D + param3.field_t);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "hk.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static String buildCharacterFilledString(int param0, int param1, char param2) {
        int var4 = 0;
        int var5 = Transmogrify.field_A ? 1 : 0;
        char[] var6 = new char[param1];
        char[] var3 = var6;
        for (var4 = param0; param1 > var4; var4++) {
          var6[var4] = param2;
        }
        return new String(var6);
    }

    static {
        field_b = "Email address is unavailable";
    }
}
