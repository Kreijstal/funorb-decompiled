/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuSelectionAndLevelParameters {
    static int[] field_b;
    static int currentScreenIndex;
    static int field_c;

    public static void clearStaticReferences(byte param0) {
        if (param0 > -93) {
          MenuSelectionAndLevelParameters.clearStaticReferences((byte) 57);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static void transitionToMusicTrack(int param0, byte param1, MusicTrack param2, int param3, boolean param4) {
        RuntimeException var5 = null;
        CrossfadingMidiPcmStream stackIn_2_0 = null;
        int stackIn_2_1 = 0;
        int stackIn_2_2 = 0;
        boolean stackIn_3_3 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          stackIn_2_0 = AccountAndGameInputState.field_a;
          stackIn_2_1 = param3;
          stackIn_2_2 = 0;
          stackIn_3_3 = !(param4);
          ((CrossfadingMidiPcmStream) (Object) stackIn_2_0).switchTrack(stackIn_2_1, stackIn_2_2, stackIn_3_3, param2, 1000000, param0);
          if (param1 == 101) {
            return;
          }
          currentScreenIndex = -108;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("kd.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_b = new int[]{48, 90, 96, 93, 124, 48, 48, 96};
        field_c = -1;
    }
}
