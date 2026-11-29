/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreSubmissionQueue {
    static String field_b;
    static String field_c;
    static String field_a;

    final static HighscoreSubmission queueHighscoreSubmission(int param0, int param1, int param2, byte param3, int param4, int[] param5, int param6, int param7, int param8) {
        HighscoreSubmission var9 = null;
        RuntimeException var9_ref = null;
        HighscoreSubmission stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -66) {
            field_c = (String) null;
          }
          var9 = new HighscoreSubmission(param6, param1, param4, param7, param2, param0, param5);
          ArchiveLoadRequirement.field_k.addLast((byte) 91, var9);
          CanvasSupport.writeHighscoreSubmissionPacket(param3 - 20614, param8, var9);
          stackIn_3_0 = var9;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9_ref = decompiledCaughtException;
          stackIn_6_0 = var9_ref;
          stackIn_6_1 = new StringBuilder().append("tj.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        if (param0) {
          field_c = (String) null;
        }
    }

    static {
        field_b = "New obstacles to overcome: freezing water";
        field_c = "Superior aqualung: Extends time that can be spent underwater further.";
        field_a = "Ice bomb: Turns water into loose ice blocks and freezes ice blocks back onto the Super Volcano.";
    }
}
