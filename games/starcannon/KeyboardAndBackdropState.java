/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardAndBackdropState {
    static Sprite field_a;
    static boolean field_b;
    static int[] field_c;

    final static void applyQueuedKeyboardChanges(int param0) {
        Object var1 = null;
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1_ref = null;
        var4 = StarCannon.field_A;
        try {
          var1 = LeaderboardFilterAndInputState.field_c;
          synchronized (var1) {
            AlphaWidgetContainer.field_D = AlphaWidgetContainer.field_D + 1;
            BrowserCookieAndGameResources.field_b = ClientErrorReportingAndSignupText.field_b;
            if (QuickChatHelpAndProjection.field_c < 0) {
              for (var2 = 0; var2 < 112; var2++) {
                GameTitleAndFullscreenText.field_c[var2] = false;
              }
              QuickChatHelpAndProjection.field_c = SignupAndLowGraphicsResources.field_a;
            } else {
              while (SignupAndLowGraphicsResources.field_a != QuickChatHelpAndProjection.field_c) {
                var2 = RichTextWidget.field_A[SignupAndLowGraphicsResources.field_a];
                SignupAndLowGraphicsResources.field_a = 127 & 1 + SignupAndLowGraphicsResources.field_a;
                if (var2 < 0) {
                  GameTitleAndFullscreenText.field_c[~var2] = false;
                  continue;
                }
                GameTitleAndFullscreenText.field_c[var2] = true;
              }
            }
            ClientErrorReportingAndSignupText.field_b = AccountFeedbackMessages.field_b;
          }
          var1_int = -111 % ((param0 - 35) / 57);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1_ref), "bi.A(" + param0 + ')');
        }
    }

    public static void clearBackdropSupportReferences(int param0) {
        if (param0 != 0) {
          KeyboardAndBackdropState.applyQueuedKeyboardChanges(-10);
        }
        field_c = null;
        field_a = null;
    }

    static {
        field_a = new Sprite(640, 480);
        field_c = new int[8];
    }
}
