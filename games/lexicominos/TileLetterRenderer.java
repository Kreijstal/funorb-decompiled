/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TileLetterRenderer {
    static String field_c;
    static int field_b;
    static boolean field_a;
    static ResourceArchive field_d;

    final static void drawTileText(int param0, RgbSprite param1, int param2, int param3, String param4, int param5) {
        int var7 = 0;
        int var6_int = 0;
        int var8 = 0;
        int var9 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var9 = Lexicominos.field_L ? 1 : 0;
        try {
          var6_int = param4.length();
          for (var7 = param3; var6_int > var7; var7++) {
            var8 = param4.charAt(var7);
            if (var8 != 32) {
              PendingControlRequest.drawTileWithCenteredLetter(KeyboardInputHandler.field_a, param1, param0, param5, (byte) -98, SocialUpdateHandler.field_d, param2, (char) var8);
            }
            param2 = param2 + param1.field_p;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("eh.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 84 % ((param0 + 10) / 56);
        field_c = null;
        field_d = null;
    }

    final static void queueAchievementUnlock(PendingAchievementSubmission param0, int param1, byte param2) {
        if (param2 != -4) {
          return;
        }
        try {
          AchievementSubmissionQueue.field_a.addLast(param2 + 105, param0);
          PendingAchievementQuery.writeRequestPacketWithChecksum(param1, param0, 1);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "eh.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_c = "Connection lost - attempting to reconnect";
        field_a = false;
    }
}
