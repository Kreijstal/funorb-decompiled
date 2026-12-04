/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameAudioAndLoadingImageState {
    static java.awt.Image field_d;
    static SoundCache loadingSoundCache;
    static BlendFactorAndModelDecodeSupport field_a;
    static PcmStreamMixer pcmMixer;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        pcmMixer = null;
        int var1 = -119 % ((param0 + 44) / 62);
        field_d = null;
        loadingSoundCache = null;
    }

    final static String getClientResourceLoadingMessage(int param0) {
        if (2 > SectorCacheStore.field_c) {
          return SpriteWidthAndTextureCoordinateState.field_a;
        }
        if (OpenGlAnimatedDepthTextureEffect.field_h != null) {
          if (!OpenGlAnimatedDepthTextureEffect.field_h.ensureIndexLoaded((byte) 94)) {
            return ModalDialog.field_w;
          }
          return MusicAndSampleBankState.field_b;
        }
        if (!CommonUiArchiveAndFontState.field_a.ensureIndexLoaded((byte) 86)) {
          return TextLineMetrics.field_j;
        }
        if (!CommonUiArchiveAndFontState.field_a.tryLoadGroupByName("commonui", -14012)) {
          return HardwareQuadBuffers.field_b + " - " + CommonUiArchiveAndFontState.field_a.getGroupLoadPercentByName("commonui", (byte) -79) + "%";
        }
        if (!CommonUiArchiveAndFullscreenState.field_b.ensureIndexLoaded((byte) -21)) {
          return OpenGlAnimatedTextureProgramEffect.field_g;
        }
        if (!CommonUiArchiveAndFullscreenState.field_b.tryLoadGroupByName("commonui", -14012)) {
          return QuickChatParameterTypes.field_c + " - " + CommonUiArchiveAndFullscreenState.field_b.getGroupLoadPercentByName("commonui", (byte) -79) + "%";
        }
        if (!HardwareUnlitEffect.field_f.ensureIndexLoaded((byte) 106)) {
          return Bzip2State.field_I;
        }
        if (param0 >= -88) {
          GameAudioAndLoadingImageState.clearStaticReferences(82);
        }
        if (!HardwareUnlitEffect.field_f.tryLoadAllGroups(0)) {
          return RenderStateStack.field_g + " - " + HardwareUnlitEffect.field_f.getArchiveLoadPercent(-82) + "%";
        }
        return QuickChatPhraseDefinition.field_r;
    }

    static {
        field_a = new BlendFactorAndModelDecodeSupport();
    }
}
