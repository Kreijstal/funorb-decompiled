/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static int field_a;
    static String field_b;

    public static void clearStaticReferences(int param0) {
        int var1 = -3 % ((-38 - param0) / 59);
        field_b = null;
    }

    final static void clearGlobalInputListener(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        Throwable decompiledCaughtException = null;
        if (ModalDialogHost.field_J != null) {
          var1 = ModalDialogHost.field_J;
          synchronized (var1) {
            ModalDialogHost.field_J = null;
          }
        }
        if (param0 != -15) {
          field_b = (String) null;
        }
    }

    final static void clearSharedDialogReferences(int param0) {
        AccountValidationResult.field_f = null;
        if (param0 != 32) {
          return;
        }
        UiWidget.field_r = null;
    }

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    final static void increaseSoundVolumeStep(byte param0) {
        int var1 = 0;
        if (DialogLayoutAndTextState.field_a < 224) {
          var1 = DialogLayoutAndTextState.field_a % 32;
          AccountAndGameInputState.setSoundVolume((byte) -69, 32 + (DialogLayoutAndTextState.field_a - var1));
          if (param0 != -39) {
            ProxyAuthenticationRequiredException.clearSharedDialogReferences(-18);
            return;
          }
          return;
        }
        AccountAndGameInputState.setSoundVolume((byte) -103, 256);
        if (param0 != -39) {
          ProxyAuthenticationRequiredException.clearSharedDialogReferences(-18);
          return;
        }
    }

    static {
        field_b = "Age:";
    }
}
