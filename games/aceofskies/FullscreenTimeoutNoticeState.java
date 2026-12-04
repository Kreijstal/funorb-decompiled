/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenTimeoutNoticeState {
    static String field_c;
    static int[] field_b;
    static int field_a;

    public static void clearFullscreenTimeoutSharedReferences(int param0) {
        field_b = null;
        if (param0 == 8192) {
          field_c = null;
          return;
        }
        ResourceArchive var2 = (ResourceArchive) null;
        FullscreenTimeoutNoticeState.loadIndexedSpriteFramesById(-26, -63, -63, (ResourceArchive) null);
        field_c = null;
    }

    final static boolean isLoginStartupAllowed(int param0) {
        if (param0 > -10) {
          FullscreenTimeoutNoticeState.clearFullscreenTimeoutSharedReferences(119);
          return true;
        }
        return true;
    }

    final static IndexedSprite[] loadIndexedSpriteFramesById(int param0, int param1, int param2, ResourceArchive param3) {
        String stackIn_8_2 = null;
        try {
          if (!GuestPlayConfirmationForm.decodeArchivedSpriteSheet(param3, (byte) -127, param2, param1)) {
            Object stackIn_2_0 = null;
            return (IndexedSprite[]) (stackIn_2_0);
          }
          int var4_int = -91 / ((34 - param0) / 38);
          IndexedSprite[] stackIn_4_0 = GameAudioAndFullscreenSupport.buildDecodedIndexedSpriteFrames(-125);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var4;
          StringBuilder stackIn_7_1 = new StringBuilder().append("ur.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_c = "Fullscreen mode was cancelled after a delay of 10 seconds. If you were unable to accept fullscreen mode during this time, there may be a problem with your configuration. You could try restarting your browser and trying again.";
        field_b = new int[8192];
    }
}
