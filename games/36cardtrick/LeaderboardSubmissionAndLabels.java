/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardSubmissionAndLabels {
    static String field_b;
    static String field_c;
    static String field_a;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        field_c = null;
        if (param0 != 8450) {
          field_a = (String) null;
        }
    }

    final static void detachKeyboardListeners(byte param0, java.awt.Component param1) {
        try {
          param1.removeKeyListener(KeyboardAndLeaderboardState.field_d);
          param1.removeFocusListener(KeyboardAndLeaderboardState.field_d);
          AccountCreationResultPanel.field_rb = -1;
          if (param0 > -87) {
            field_a = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "pk.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static PendingScoreSubmission queueLeaderboardSubmission(int param0, int[] param1, int param2, int param3, int param4, int param5, int param6, byte param7, int param8) {
        PendingScoreSubmission var9 = null;
        RuntimeException var9_ref = null;
        PendingScoreSubmission stackIn_2_0 = null;
        PendingScoreSubmission stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var9 = new PendingScoreSubmission(param0, param3, param6, param4, param5, param2, param1);
          if (param7 <= 50) {
            stackIn_2_0 = (PendingScoreSubmission) null;
            return stackIn_2_0;
          }
          PendingScoreSubmissions.field_b.addLast(var9, 27362);
          ContactListEntry.writeHighscoreSubmission(var9, 3298, param8);
          stackIn_4_0 = var9;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9_ref = decompiledCaughtException;
          stackIn_7_0 = var9_ref;
          stackIn_7_1 = new StringBuilder().append("pk.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    static {
        field_b = "Achieved";
        field_c = "Player names can be up to 12 letters, numbers and underscores";
        field_a = null;
    }
}
