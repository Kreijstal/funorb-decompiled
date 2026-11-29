/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientException extends RuntimeException {
    static String field_c;
    Throwable field_a;
    String field_b;

    final static AccountServiceResult pollAccountCreationResult(byte param0) {
        if (AlternateUsernameLoginCredentials.field_k == DualLinkNode.field_k) {
          throw new IllegalStateException();
        }
        if (LoginCredentialType.field_f == DualLinkNode.field_k) {
          DualLinkNode.field_k = AlternateUsernameLoginCredentials.field_k;
          return MouseWheelSource.field_a;
        }
        if (param0 != -92) {
          return (AccountServiceResult) null;
        }
        return null;
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 <= 40) {
          ClientException.getOverlayContentWidth(78);
        }
    }

    ClientException(Throwable param0, String param1) {
        this.field_b = param1;
        this.field_a = param0;
    }

    final static int getOverlayContentWidth(int param0) {
        if (param0 != 6940) {
          field_c = (String) null;
          return -WeaponInstructionsAndLoginMethod.field_g + LastLoginAndArchiveState.field_d;
        }
        return -WeaponInstructionsAndLoginMethod.field_g + LastLoginAndArchiveState.field_d;
    }

    static {
    }
}
