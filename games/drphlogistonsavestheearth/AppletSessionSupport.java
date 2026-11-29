/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletSessionSupport {
    static IndexedSprite field_e;
    static ClientConnectionPhase field_d;
    static ClientConnectionPhase field_b;
    static String[] field_f;
    static boolean field_a;
    static String[] field_c;

    final static void clearSessionCookieAndReload(int param0, java.applet.Applet param1) {
        try {
          if (param0 != -6988) {
            AppletSessionSupport.clearStaticReferences((byte) -81);
          }
          SocialContact.writeAppletSessionCookie(param1, -1, "");
          LevelActor.reloadAppletPage(63, param1);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "sg.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -57) {
          return;
        }
        field_b = null;
        field_d = null;
        field_c = null;
        field_f = null;
        field_e = null;
    }

    final static void requestAlternateLoginAction(boolean param0) {
        if (!param0) {
          AppletSessionSupport.clearStaticReferences((byte) 45);
          TooltipAndWidgetTheme.setPendingDialogAction(17, 11649);
          return;
        }
        TooltipAndWidgetTheme.setPendingDialogAction(17, 11649);
    }

    static {
        field_d = new ClientConnectionPhase();
        field_b = new ClientConnectionPhase();
        field_c = new String[]{null, "To store your progress, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score, you must log in or create a free account.#Alternatively, click <%0> to discard it and continue.", "To store your score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements and score, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue.", "To store your achievements, score and progress, you must log in or create a free account.#Alternatively, click <%0> to discard them and continue."};
    }
}
