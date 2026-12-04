/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerResultState {
    static String field_d;
    static PlayerLevelStatistics[] field_a;
    static RgbSprite[] field_b;
    static String[] field_c;

    final static void exitFullscreenMode(boolean param0) {
        if (param0) {
          field_b = (RgbSprite[]) null;
          if (RegistrationAgreementPane.field_E != null) {
            PlayerTileEntity.detachCanvasInputListeners(-75, RegistrationAgreementPane.field_E);
            RegistrationAgreementPane.field_E.exitFullscreen(ResultScene.field_a, (byte) -92);
            RegistrationAgreementPane.field_E = null;
            return;
          }
          return;
        }
        if (RegistrationAgreementPane.field_E == null) {
          return;
        }
        PlayerTileEntity.detachCanvasInputListeners(-75, RegistrationAgreementPane.field_E);
        RegistrationAgreementPane.field_E.exitFullscreen(ResultScene.field_a, (byte) -92);
        RegistrationAgreementPane.field_E = null;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_d = null;
        field_b = null;
        field_c = null;
        if (param0 != -3591) {
          PlayerResultState.clearStaticReferences(18);
        }
    }

    static {
        field_d = "Tile variations: ";
        field_c = new String[]{"Green Player", "Pink Player", "Blue Player"};
    }
}
