/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextureCoordinateGenerationMode {
    static boolean field_a;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void startOverlayTransition(int param0, int param1, int param2) {
        DialogFontAndRenderState.field_c = param2;
        MenuTransitionAndNameHash.field_b = 1;
        if (param0 != 25368) {
          field_a = false;
          ModulateTextureOperationState.field_b = param1;
          return;
        }
        ModulateTextureOperationState.field_b = param1;
    }

    static {
    }
}
