/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class UsernameAndConfirmationResources {
    static String field_b;
    static MouseInput field_d;
    static String field_c;
    static int[] field_a;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        int var1 = -125 / ((-73 - param0) / 44);
        field_d = null;
        field_b = null;
    }

    final static void clearSpriteDecodeBuffers(byte param0) {
        DialogFrameAndLogoTiming.field_d = null;
        CheckBoxWidget.field_C = null;
        FullscreenAndMenuSpriteState.field_c = (byte[][]) null;
        int var1 = 4 % ((param0 - 27) / 33);
        ModalDialog.field_H = null;
        AsyncUrlDownload.field_d = null;
        ArchiveDataAndUnreadMessageState.field_g = null;
    }

    final static void configureInterfaceThemeFromFrameSprites(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, BitmapFont param11, int param12, Sprite[] param13, int param14, int param15, Sprite[] param16, Sprite[] param17, BitmapFont param18, int param19, int param20) {
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        BitmapFont var22 = null;
        try {
          ClientErrorReportingAndSignupText.configureInterfaceTheme(param14, param18, param5, param11, param0, new HighscoreAndBackdropResources(param17), param10, param8, param9, param7, new HighscoreAndBackdropResources(param16), param2, new HighscoreAndBackdropResources(param13), (byte) -11, param4, param12, param1, param6, param15, param20, param19);
          if (param3 != 31944) {
            var22 = (BitmapFont) null;
            UsernameAndConfirmationResources.configureInterfaceThemeFromFrameSprites(99, 83, 77, -44, -89, -63, -125, 91, -84, -62, 14, (BitmapFont) null, 39, (Sprite[]) null, 86, -46, (Sprite[]) null, (Sprite[]) null, (BitmapFont) null, -10, -23);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_5_0 = var21;
          stackIn_5_1 = new StringBuilder().append("rc.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',');
          if (param11 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_8_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param12).append(',');
          if (param13 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param14).append(',').append(param15).append(',');
          if (param16 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param17 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param18 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    static {
        field_b = "OK";
        field_d = new MouseInput();
        field_c = "Username: ";
        field_a = new int[8192];
    }
}
