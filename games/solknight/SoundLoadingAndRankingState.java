/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundLoadingAndRankingState {
    static String field_b;
    static String field_d;
    static int field_c;
    static int[] field_a;

    final static boolean decodeSpriteSheetFromArchive(int param0, int param1, int param2, Archive param3) {
        byte[] var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        byte[] var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = param3.getFile(param2, 12257, param1);
          var4 = var6;
          if (var6 == null) {
            return false;
          }
          var5 = -92 / ((param0 - 11) / 39);
          NameSuggestionsPanel.decodeIndexedSpriteSheet(0, var6);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_8_0 = var4_ref;
          stackIn_8_1 = new StringBuilder().append("l.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static void writeClientRecord(int param0, int param1, AchievementSubmissionQueueSupport param2) {
        BitPacketBuffer var3 = null;
        try {
          int var4 = 89 / ((-22 - param1) / 49);
          var3 = OutgoingPacketAndAccountPromptState.field_c;
          var3.writeCipheredByte(param0, -2147483648);
          var3.writeByte(109, param2.field_j);
          var3.writeShort(true, param2.field_i);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "l.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 95) {
          return;
        }
        field_d = null;
        field_b = null;
        field_a = null;
    }

    final static boolean containsNameOrReverseWithoutUnderscores(String param0, String param1, int param2) {
        String var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          if (param2 != 0) {
            field_d = (String) null;
          }
          param0 = SimpleModeAndTextSupport.replaceCharacter("", -30614, '_', param0);
          var3 = SharedWidgetThemeAndValidationText.reverseString(param2 + 21762, param0);
          stackIn_7_0 = (param1.indexOf(param0) != -1) || (param1.indexOf(var3) != -1);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("l.A(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void setMusicPlaybackVolume(byte param0, int param1) {
        int var2 = 0;
        int var2Lifetime1;
        PendingAchievementNotice.field_k = param1;
        if (null != NameSuggestionsPanel.field_I) {
          NameSuggestionsPanel.field_I.setMasterVolume(1349013231, param1);
        }
        if (null == AccountAndGameInputState.field_a) {
          var2 = 103 % ((param0 - 50) / 46);
          return;
        }
        AccountAndGameInputState.field_a.setVolume(-15705, param1);
        var2Lifetime1 = 103 % ((param0 - 50) / 46);
    }

    final static int getConfiguredTickRate(byte param0) {
        if (param0 <= 94) {
          return -103;
        }
        return (int)(1000000000L / KeyQueueAndTickInterval.field_a);
    }

    static {
        field_b = "Loading sound effects";
        field_d = "OVER <%0>";
    }
}
