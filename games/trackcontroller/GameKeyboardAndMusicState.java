/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameKeyboardAndMusicState {
    static Sprite[] field_e;
    static String field_a;
    static boolean field_f;
    static int field_d;
    static int[] field_b;
    static int field_c;

    public static void resetStaticState(int param0) {
        field_a = null;
        field_e = null;
        if (param0 != -1) {
          field_c = -1;
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static void changeMusicTrack(boolean param0, byte param1, int param2, MidiFile param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        Object var5 = null;
        Throwable var6 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          var4_int = -101 % ((param1 - 11) / 46);
          if (null != SocketArchiveRequestConnection.field_n) {
            ClientRasterAndDialogState.switchMidiScore(param0, param2, 1048576, 1000000, param3);
          }
          if (DraggableWidgetContainer.field_P == null) {
            return;
          }
          var5 = PrimaryAudioOutputState.field_b;
          synchronized (var5) {
            DraggableWidgetContainer.field_P.setChannelGain(param2, (byte) -113, -1);
            if (param3 == GameShell.field_n) {
              return;
            }
            DraggableWidgetContainer.field_P.stopPlayback(11795);
            PrimaryAudioOutputState.field_b.flushAndMarkDrainCheck();
            GameShell.field_n = param3;
            if (GameShell.field_n != null) {
              DraggableWidgetContainer.field_P.startMidiPlayback(GameShell.field_n, 14526, param0);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_18_0 = var4;
          stackIn_18_1 = new StringBuilder().append("kg.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    static {
        field_c = 480;
        field_b = new int[256];
    }
}
