/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatParameterType {
    int field_c;
    int field_d;
    static LoginProtocolState field_b;
    static String field_g;
    static String field_a;
    static String field_f;
    static char[] field_e;

    final static void resetLoginDialogState(int param0) {
        SectorCacheStore.field_c = false;
        MouseWheelInput.field_d = false;
        CachedArchiveSource.queueAccountInterfaceAction((byte) -105, -1);
        if (param0 == -55) {
          WeightedCacheEntry.field_v = LevelProgressUpdate.field_l;
          StandardContentDialog.field_kb = LevelProgressUpdate.field_l;
          return;
        }
        field_b = (LoginProtocolState) null;
        WeightedCacheEntry.field_v = LevelProgressUpdate.field_l;
        StandardContentDialog.field_kb = LevelProgressUpdate.field_l;
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_a = null;
        int var1 = 90 % ((param0 + 20) / 57);
        field_f = null;
        field_g = null;
        field_b = null;
    }

    QuickChatParameterType(int param0, int param1, int param2, int param3) {
        this.field_c = param3;
        this.field_d = param0;
    }

    final static SoundEffectPlayback startPcmSamplePlayback(byte param0, PcmSample param1, int param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        SoundEffectPlayback stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = -79 % ((25 - param0) / 61);
          stackIn_1_0 = ChatMessage.registerSoundEffectPlayback((byte) 20, RawPcmStream.createForPlaybackRate(param1, param2, param3));
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("fh.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = new LoginProtocolState();
        field_f = "<%0>Exit:<%1> This is your goal. Get your fleas here to complete the level.";
        field_e = new char[]{(char)8364, (char)0, (char)8218, (char)402, (char)8222, (char)8230, (char)8224, (char)8225, (char)710, (char)8240, (char)352, (char)8249, (char)338, (char)0, (char)381, (char)0, (char)0, (char)8216, (char)8217, (char)8220, (char)8221, (char)8226, (char)8211, (char)8212, (char)732, (char)8482, (char)353, (char)8250, (char)339, (char)0, (char)382, (char)376};
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static SoundEffectPlayback startPcmSamplePlaybackWithIntGuard(int param0, PcmSample param1, int param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        SoundEffectPlayback stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = -79 % ((25 - param0) / 61);
          stackIn_1_0 = ChatMessage.registerSoundEffectPlayback((byte) 20, RawPcmStream.createForPlaybackRate(param1, param2, param3));
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_4_0 = var4;
          stackIn_4_1 = new StringBuilder().append("fh.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }
}
