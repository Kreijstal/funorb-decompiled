/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NamedRgbSpriteLoader {
    static String field_a;

    final static boolean passesPasswordRestrictions(String param0, byte param1, String param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ClientMetricsRequest.containsNonAsciiAlphanumeric(0, param2)) {
            return false;
          }
          if (MineMenuBackdrop.isRepeatedCharacterString(param2, (byte) 120)) {
            return false;
          }
          if (FrameTimer.hasInvalidPasswordLength(-123, param2)) {
            return false;
          }
          if (0 == param0.length()) {
            return true;
          }
          if (GamePacketInput.excludesTextAndItsReverse(param2, 0, param0)) {
            return false;
          }
          if (MineScoreAndPlayerAssets.containsTextOrReverseIgnoringUnderscores((byte) -33, param2, param0)) {
            return false;
          }
          if (DisplayNameSelectionPanel.containsNameOrReverseWithoutUnderscores(param0, param2, 14965)) {
            return false;
          }
          if (param1 <= -3) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_32_0 = var3;
          stackIn_32_1 = new StringBuilder().append("td.B(");
          if (param0 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          field_a = (String) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static Sprite[] loadNamedRgbSpriteFrames(String param0, ResourceArchive param1, String param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        Sprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param1.getGroupIdByName(-6, param2);
          if (param3 < 108) {
            field_a = (String) null;
          }
          var5 = param1.getFileIdByName(param0, var4_int, -91);
          stackIn_3_0 = AchievementQuery.loadRgbSpriteFramesById(var5, param1, var4_int, (byte) -7);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("td.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_a = "Loading levels";
    }
}
