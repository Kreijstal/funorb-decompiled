/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginNameTextState {
    final static void setPendingLoginNameText(String param0, int param1) {
        try {
          int var2_int = 6 / ((param1 + 73) / 51);
          MenuPainterAndFontLoadingState.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ei.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
    }
}
