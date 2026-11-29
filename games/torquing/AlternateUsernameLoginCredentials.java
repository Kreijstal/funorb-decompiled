/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateUsernameLoginCredentials extends UsernameLoginCredentials {
    static AccountConnectionPhase field_i;
    static java.applet.Applet field_g;
    static String field_j;
    static Sprite[] field_h;
    static IndexedSprite field_k;

    final static void increaseEffectsVolume(int param0) {
        if (param0 < 26) {
          field_j = (String) null;
          if (MenuBackdropState.field_c < 140) {
            DiagonalTileMaskTextureOperation.setEffectsVolume(false, 20 + MenuBackdropState.field_c);
            return;
          }
          DiagonalTileMaskTextureOperation.setEffectsVolume(false, 160);
          return;
        }
        if (MenuBackdropState.field_c < 140) {
          DiagonalTileMaskTextureOperation.setEffectsVolume(false, 20 + MenuBackdropState.field_c);
          return;
        }
        DiagonalTileMaskTextureOperation.setEffectsVolume(false, 160);
    }

    public static void clearDeclaredStaticReferences(boolean param0) {
        field_i = null;
        field_j = null;
        field_k = null;
        field_h = null;
        field_g = null;
        if (param0) {
          AlternateUsernameLoginCredentials.clearDeclaredStaticReferences(true);
        }
    }

    AlternateUsernameLoginCredentials(long param0, String param1) {
        super(param0, param1);
    }

    final LoginCredentialKind getCredentialKind(boolean param0) {
        if (param0) {
          field_j = (String) null;
          return MeshDataBase.field_d;
        }
        return MeshDataBase.field_d;
    }

    static {
        field_j = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
        field_i = new AccountConnectionPhase();
    }
}
