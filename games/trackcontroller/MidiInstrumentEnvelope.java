/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MidiInstrumentEnvelope {
    int field_f;
    static int field_e;
    static String field_d;
    int field_g;
    int field_a;
    int field_h;
    int field_k;
    byte[] field_i;
    static PcmSampleStream[] field_b;
    int field_l;
    byte[] field_c;
    int field_j;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        int var1 = -113 % ((param0 + 9) / 60);
        field_d = null;
    }

    final static String repeatCharacter(int param0, char param1, byte param2) {
        char[] var6 = null;
        int var4 = 0;
        int var5 = TrackController.field_F ? 1 : 0;
        if (param2 == 20) {
          var6 = new char[param0];
          char[] var3 = var6;
          for (var4 = 0; param0 > var4; var4++) {
            var6[var4] = param1;
          }
          return new String(var6);
        }
        return (String) null;
    }

    final static void configureSharedChoiceFrames(int param0, NineSliceFrame param1, int param2, int param3, int param4, NineSliceFrame param5) {
        try {
          AlternateBase37LoginCredentials.field_f = param0;
          FullscreenNoticeType.field_a = param5;
          int var6_int = 43 % ((49 - param3) / 32);
          SecondaryNodeQueueWithCursor.field_c = param4;
          NineSliceFrame.field_e = param2;
          LoginCredentialKind.field_c = param1;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "uh.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final static int integerPower(int param0, byte param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_8_0 = 0;
        int stackIn_12_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          var3_int = 1;
          while (param0 > 1) {
            if ((1 & param0) != 0) {
              var3_int = var3_int * param2;
            }
            param2 = param2 * param2;
            param0 = param0 >> 1;
          }
          if (param0 == 1) {
            stackIn_8_0 = var3_int * param2;
            return stackIn_8_0;
          }
          if (param1 < 15) {
            MidiInstrumentEnvelope.integerPower(4, (byte) 36, 66);
          }
          stackIn_12_0 = var3_int;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var3), "uh.C(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_d = "to return to the normal view.";
        field_b = new PcmSampleStream[13];
    }
}
