/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    boolean field_d;
    static String field_a;
    String message;
    static String field_g;
    String[] suggestions;
    int statusCode;
    boolean success;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -28342) {
          return;
        }
        field_g = null;
    }

    final static void resendHighscoreSubmissionsAndLeaderboardRequests(int param0, int param1) {
        RuntimeException var2 = null;
        int var3 = 0;
        HighscoreSubmission var4 = null;
        HighscoreTable var5 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = OrbDefence.field_D ? 1 : 0;
        try {
          var4 = (HighscoreSubmission) (ValidationStatusWidget.field_X.beginForward((byte) -45));
          while (var4 != null) {
            ProxyAuthenticationRequiredException.writeHighscoreSubmission(true, param0, var4);
            var4 = (HighscoreSubmission) (ValidationStatusWidget.field_X.nextForward(param1 ^ 7970));
          }
          var5 = (HighscoreTable) (BufferedSocket.field_b.beginForward((byte) 123));
          while (var5 != null) {
            BitPacketBuffer.writeLeaderboardRequest(var5, param0, -49);
            var5 = (HighscoreTable) (BufferedSocket.field_b.nextForward(param1 ^ 7970));
          }
          if (param1 == 7287) {
            return;
          }
          field_a = (String) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var2), "qj.A(" + param0 + ',' + param1 + ')');
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    static {
        field_a = "FULL ACCESS";
        field_g = "Next";
    }
}
