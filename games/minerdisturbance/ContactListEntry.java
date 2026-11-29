/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactListEntry extends WidgetStyleProperties {
    String field_nb;
    static int field_pb;
    static int field_sb;
    static IntrusiveDeque field_qb;
    static volatile boolean field_rb;
    int field_tb;
    String field_ob;

    public static void clearStaticReferences(byte param0) {
        if (param0 != -30) {
          return;
        }
        field_qb = null;
    }

    final static FullscreenFocusCanvas createFullscreenFocusCanvas(byte param0, int param1, int param2, int param3, int param4, PlatformTaskDispatcher param5) {
        java.awt.Frame var6 = null;
        RuntimeException var6_ref = null;
        FullscreenFocusCanvas var7 = null;
        java.awt.Frame var8 = null;
        FullscreenFocusCanvas stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        FullscreenFocusCanvas stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = DisplaySupport.tryEnterFullscreenMode((byte) 72, param4, param1, param3, param5, param2);
          var6 = var8;
          if (param0 >= -70) {
            stackIn_2_0 = (FullscreenFocusCanvas) null;
            return stackIn_2_0;
          }
          if (var8 == null) {
            stackIn_5_0 = null;
            return (FullscreenFocusCanvas) (stackIn_5_0);
          }
          var7 = new FullscreenFocusCanvas();
          var7.field_d = var8;
          var7.field_d.add((java.awt.Component) ((Object) var7));
          var7.setBounds(0, 0, param1, param3);
          var7.addFocusListener(var7);
          var7.requestFocus();
          stackIn_7_0 = var7;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_10_0 = var6_ref;
          stackIn_10_1 = new StringBuilder().append("pe.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void initializeGameAudioOutputs(PlatformTaskDispatcher param0, int param1, int param2, byte param3, boolean param4, java.awt.Component param5, MidiPcmStream param6, int param7) {
        try {
          AudioOutput.configureAudio(param7, param4, 10);
          RankingQuery.field_o = AudioOutput.createOutput(param0, param5, 0, param1);
          GamePacketInput.field_b = AudioOutput.createOutput(param0, param5, 1, param2);
          ArchiveLoadRequirement.field_f = new PcmStreamMixer();
          RankingQuery.field_p = param2 * 1000 / param7;
          GamePacketInput.field_b.setRootStream(ArchiveLoadRequirement.field_f);
          MineMusicAndScoreState.field_a = param6;
          MineMusicAndScoreState.field_a.setMasterVolume((byte) -127, NetworkArchiveRequest.field_J);
          RankingQuery.field_o.setRootStream(MineMusicAndScoreState.field_a);
          int var8_int = -122 % ((param3 + 69) / 50);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "pe.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ')');
        }
    }

    ContactListEntry() {
        super(0L, (WidgetStyleProperties) null);
    }

    static {
        field_pb = 0;
        field_rb = true;
    }
}
