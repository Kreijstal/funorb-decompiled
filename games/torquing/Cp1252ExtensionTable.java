/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Cp1252ExtensionTable {
    static int[] field_d;
    static MouseInputHandler field_b;
    static AccountConnectionPhase field_a;
    static char[] field_c;

    final static void drawClippedShapeHorizontalLine(int param0, int param1, int param2, int param3, int param4) {
        if (param4 >= 88) {
          if (Bzip2State.field_q <= param2 &&
            param2 <= LevelCompletionUpdate.field_p) {
            param3 = ModalDialogHost.clampInt(VoronoiTextureOperation.field_z, RasterBuffer.field_e, param3, 111);
            param0 = ModalDialogHost.clampInt(VoronoiTextureOperation.field_z, RasterBuffer.field_e, param0, 96);
            NineSliceSpriteSupport.drawShapeHorizontalLine((byte) -111, param0, param2, param3, param1);
          }
          return;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        if (param0 != 3) {
          return;
        }
        field_d = null;
        field_a = null;
    }

    static {
        field_d = new int[]{1, 2, 3, 5, 2, 3, 5, 10, 1, 1, 2, 3, 5, 10, 2, 3, 4};
        field_b = new MouseInputHandler();
        field_c = new char[]{(char)8364, (char)0, (char)8218, (char)402, (char)8222, (char)8230, (char)8224, (char)8225, (char)710, (char)8240, (char)352, (char)8249, (char)338, (char)0, (char)381, (char)0, (char)0, (char)8216, (char)8217, (char)8220, (char)8221, (char)8226, (char)8211, (char)8212, (char)732, (char)8482, (char)353, (char)8250, (char)339, (char)0, (char)382, (char)376};
    }
}
