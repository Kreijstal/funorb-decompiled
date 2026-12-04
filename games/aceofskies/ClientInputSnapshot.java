/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientInputSnapshot {
    static byte[][] field_d;
    static java.applet.Applet field_c;
    static int field_e;
    static int field_a;
    static String field_b;

    final static void snapshotClientInput(int param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = PointerListenerState.field_b;
        synchronized (var1) {
          HardwareNormalCubeMapEffect.field_g = HardwareNormalCubeMapEffect.field_g + 1;
          RendererContextState.heldMouseButton = AccountNameAvailabilityValidator.field_g;
          EndGameCaptionState.field_b = PointerAndTextureVariantState.field_a;
          HardwareUnlitEffect.field_g = TurbulenceNoiseVolume.field_m;
          MatchingFieldValidator.pointerMoved = OpenGlDisplayListBlock.field_b;
          OpenGlDisplayListBlock.field_b = false;
          OpenGlShaderObject.pressedMouseButton = InstructionsCaptionAndCounter.field_b;
          PasswordInstructionsAndReloadLabels.field_c = CommonUiAssetLoader.field_a;
          AppletCookieAndAudioGroupSupport.field_a = SteeringMode.field_e;
          InstructionsCaptionAndCounter.field_b = 0;
          int var2 = -26 / ((param0 - 11) / 61);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        int var1 = 5 % ((-54 - param0) / 58);
        field_d = (byte[][]) null;
        field_c = null;
    }

    final static int getKeyboardIdleTicks(int param0) {
        if (param0 != 0) {
          ClientInputSnapshot.getKeyboardIdleTicks(-21);
          return CacheReference.field_n;
        }
        return CacheReference.field_n;
    }

    static {
        field_d = new byte[50][];
        field_a = 0;
    }
}
