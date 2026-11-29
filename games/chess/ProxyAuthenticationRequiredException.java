/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static QuickChatPhraseCache field_b;
    static FieldValidationResult field_a;
    static String field_c;

    public static void clearValidationAndQuickChatReferences(int param0) {
        field_c = null;
        field_b = null;
        field_a = null;
        if (param0 != 17) {
          ProxyAuthenticationRequiredException.queueExitToWebsite(76);
        }
    }

    final static void queueExitToWebsite(int param0) {
        if (param0 != -16586) {
          return;
        }
        ChessBoardState.setAccountDialogAction(false, 17);
    }

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    static {
        field_c = "Asking for or providing contact information";
        field_a = new FieldValidationResult();
    }
}
