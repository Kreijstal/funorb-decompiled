/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientConnectionState {
    static java.security.SecureRandom field_d;
    static SecondaryNodeHashTable field_a;
    static String field_b;
    static int field_c;

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_b = null;
        if (param0 != -67) {
          return;
        }
        field_d = null;
    }

    final boolean hasReadyGameSocket(int param0) {
        if (param0 != 18544) {
          this.toString();
          if (this == MenuSelectionInput.field_m) {
            return true;
          }
          if (TintedButtonRenderer.field_s != this) {
            return SoftwareMesh.field_c == this ? true : false;
          }
          return true;
        }
        if (this == MenuSelectionInput.field_m) {
          return true;
        }
        if (TintedButtonRenderer.field_s == this) {
          return true;
        }
        if (SoftwareMesh.field_c != this) {
          return false;
        }
        return true;
    }

    static {
        field_b = "No highscores";
        field_c = 480;
    }
}
