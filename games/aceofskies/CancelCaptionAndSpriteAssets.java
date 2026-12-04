/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CancelCaptionAndSpriteAssets {
    static SpriteData[] brassButtonSpriteData;
    static String field_a;
    static SpriteData coinSpriteData;

    final static void releaseCanvasAndSessionResources(int param0) {
        if (param0 != -26317) {
          return;
        }
        FullscreenFocusNoticeAndAudioState.exitFullscreen(-32546);
        if (OpenGlFoamWaterReflectionEffect.field_f != null) {
          CanvasListenerRegistration.attachCanvasInputListeners(OpenGlFoamWaterReflectionEffect.field_f, 116);
          EndGameCaptionState.clearSharedInputHandler(0);
          SingleChildWidgetContainer.clearSharedMouseInputHandler(param0 ^ -26318);
          SectorCacheStore.closeClientArchiveServices(-18535);
          if (SessionConnectionState.hasActiveGameSocket(false)) {
            LegacyOpenGlCubeTexture.outgoingPacket.writeCipheredOpcode(54, 1);
            AccountServiceResult.flushOutgoingGamePackets(param0 + 26270, 0);
            ClientTimingAndSocketCleanupState.closeGameSocket(true);
            return;
          }
          ClientTimingAndSocketCleanupState.closeGameSocket(true);
          return;
        }
        EndGameCaptionState.clearSharedInputHandler(0);
        SingleChildWidgetContainer.clearSharedMouseInputHandler(param0 ^ -26318);
        SectorCacheStore.closeClientArchiveServices(-18535);
        if (!SessionConnectionState.hasActiveGameSocket(false)) {
          ClientTimingAndSocketCleanupState.closeGameSocket(true);
          return;
        }
        LegacyOpenGlCubeTexture.outgoingPacket.writeCipheredOpcode(54, 1);
        AccountServiceResult.flushOutgoingGamePackets(param0 + 26270, 0);
        ClientTimingAndSocketCleanupState.closeGameSocket(true);
    }

    final static boolean isValidDecimalInteger(int param0, CharSequence param1) {
        String stackIn_8_2 = null;
        try {
          if (param0 == 10) {
            boolean stackIn_4_0 = GlyphMask.isValidIntInRadix(true, 10, param1, (byte) -43);
            return stackIn_4_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var2;
          StringBuilder stackIn_7_1 = new StringBuilder().append("vl.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        brassButtonSpriteData = null;
        if (param0 != 8664) {
          return;
        }
        field_a = null;
        coinSpriteData = null;
    }

    static {
        field_a = "Cancel";
    }
}
