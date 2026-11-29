/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelArchiveAndAudioSupport {
    static int[] field_d;
    static String field_b;
    static int field_a;
    static boolean field_c;

    final static void initializeLevelArchive(byte param0, ResourceArchive param1) {
        try {
          NodeHashTableIterator.field_d = param1;
          SocialContactEntry.loadPuzzleLevel(IterableNodeHashTable.field_c, (byte) -58);
          if (param0 != -121) {
            field_c = false;
          }
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "v.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void initializeGameAudioOutputs(int param0, boolean param1, int param2, PlatformTaskDispatcher param3, java.awt.Component param4) {
        try {
          AudioOutput.configureAudio(param0, param1, 10);
          ValidationStatusIcon.field_B = AudioOutput.createOutput(param3, param4, 1, param2);
          GameApplet.field_k = AudioOutput.createOutput(param3, param4, 0, 22050);
          SoundEffectsAndAccountTextSupport.field_c = new PcmStreamMixer();
          ValidationStatusIcon.field_B.setRootStream(SoundEffectsAndAccountTextSupport.field_c);
          ReflectionCheckRequest.field_p = new PcmStreamMixer();
          GameApplet.field_k.setRootStream(ReflectionCheckRequest.field_p);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "v.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        field_b = null;
        if (param0) {
          field_d = (int[]) null;
        }
    }

    static {
        field_d = new int[8192];
    }
}
