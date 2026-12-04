/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoopingGameSoundController {
    static ToggleOptionWidget field_a;

    final static void startLoopingSampleIfInactive(int param0, int param1) {
        if (!KaleidoscopeTextureFilter.field_z[param0]) {
          ResizableModalDialog.addSampleToSoundMixer(KaleidoscopeTextureFilter.field_B[param0], -84);
          KaleidoscopeTextureFilter.field_z[param0] = true;
          if (param1 < 58) {
            LoopingGameSoundController.startLoopingSampleIfInactive(116, -22);
            return;
          }
          return;
        }
        if (param1 >= 58) {
          return;
        }
        LoopingGameSoundController.startLoopingSampleIfInactive(116, -22);
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_a = null;
    }

    static {
    }
}
