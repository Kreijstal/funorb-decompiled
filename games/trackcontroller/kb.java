/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class kb {
    static QuickChatParameterType field_e;
    static PlatformTaskDispatcher field_d;
    static ProgressMessageDialog field_a;
    static boolean[] field_f;
    static int field_b;
    static String field_c;

    final static void a(boolean param0, int param1, int param2) {
        if (param0) {
          kb.a(true, -128, -84);
          if (MidiInstrumentEnvelope.field_b[param2] == null) {
            return;
          }
          if (MidiInstrumentEnvelope.field_b[param2].isLinked(10000536)) {
            fe.removeSoundEffectStream(MidiInstrumentEnvelope.field_b[param2], 2);
            SocketArchiveRequestConnection.a(TextLineMetrics.field_d[param1], NameSuggestionsPanel.field_G[param1], (byte) -116);
            return;
          }
          return;
        }
        if (MidiInstrumentEnvelope.field_b[param2] == null) {
          return;
        }
        if (MidiInstrumentEnvelope.field_b[param2].isLinked(10000536)) {
          fe.removeSoundEffectStream(MidiInstrumentEnvelope.field_b[param2], 2);
          SocketArchiveRequestConnection.a(TextLineMetrics.field_d[param1], NameSuggestionsPanel.field_G[param1], (byte) -116);
          return;
        }
    }

    public static void a(int param0) {
        field_f = null;
        if (param0 == 14) {
          field_e = null;
          field_a = null;
          field_d = null;
          field_c = null;
          return;
        }
        kb.a(false, 103, -81);
        field_e = null;
        field_a = null;
        field_d = null;
        field_c = null;
    }

    static {
        field_e = new QuickChatParameterType(14, 0, 4, 1);
        field_f = new boolean[64];
        field_c = "Not yet achieved";
    }
}
