/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundPlaybackAndDrawingState {
    static int[] field_c;
    static int[] field_d;
    static int field_a;
    static int field_b;

    final static SoundPlaybackNode registerSoundEffectPlayback(PcmSampleStream param0, int param1) {
        SoundPlaybackNode var2 = null;
        RuntimeException var2_ref = null;
        PcmSampleStream var3 = null;
        SoundPlaybackNode stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 4) {
            var3 = (PcmSampleStream) null;
            SoundPlaybackAndDrawingState.registerSoundEffectPlayback((PcmSampleStream) null, -1);
          }
          var2 = new SoundPlaybackNode(param0, param0);
          AccountInputAndLoginState.field_f.addLast(var2, param1 ^ -112);
          DisplayNameAndTextResources.field_a.addChildStream(param0);
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("ic.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        if (param0 != 1) {
          field_c = (int[]) null;
        }
    }

    final static int positiveRemainder(int param0, byte param1, int param2) {
        int var3 = 0;
        int var3Lifetime1;
        if (param1 < -18) {
          var3 = param2 >> 31 & param0 - 1;
          return var3 + ((param2 >>> 31) + param2) % param0;
        }
        field_c = (int[]) null;
        var3Lifetime1 = param2 >> 31 & param0 - 1;
        return var3Lifetime1 + ((param2 >>> 31) + param2) % param0;
    }

    static {
        field_d = new int[4];
        field_c = new int[256];
    }
}
