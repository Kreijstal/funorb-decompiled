/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementAndSoundSupport {
    static AccountRequestState field_c;
    static int[] field_a;
    static int field_e;
    static int field_b;
    static int field_d;

    public static void clearSharedMenuAndAudioReferences(byte param0) {
        if (param0 != 113) {
          AchievementAndSoundSupport.playCharacterSoundCue(false, 103, -66);
          field_c = null;
          field_a = null;
          return;
        }
        field_c = null;
        field_a = null;
    }

    final static void writeAchievementSubmission(int param0, AchievementSubmission param1, int param2) {
        IsaacPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = TooltipAndWidgetTheme.field_s;
          var5.writeCipheredOpcode(25, param2);
          var5.position = var5.position + 1;
          if (param0 >= -125) {
            field_a = (int[]) null;
          }
          var4 = var5.position;
          var5.writeByte(1, (byte) 122);
          var5.writeByte(param1.field_n, (byte) 122);
          var5.writeByte(param1.field_m, (byte) 122);
          var5.writeInt(param1.field_k, false);
          var5.writeInt(param1.field_l, false);
          var5.writeInt(param1.field_o, false);
          var5.writeInt(param1.field_q, false);
          var5.appendCrc32(var4, 14430);
          var5.patchByteLength(var5.position - var4, -127);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "mg.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static AccountServiceResult createAccountErrorResult(byte param0, String param1, int param2) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        AchievementSubmission var4 = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 12) {
            var4 = (AchievementSubmission) null;
            AchievementAndSoundSupport.writeAchievementSubmission(34, (AchievementSubmission) null, -58);
          }
          var3 = new AccountServiceResult(false);
          var3.message = param1;
          var3.statusCode = param2;
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("mg.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void playCharacterSoundCue(boolean param0, int param1, int param2) {
        int var4 = 0;
        PcmSample var3 = ReceivedChatMessage.field_c[param2][param1];
        int var4Lifetime1;
        if (param0) {
          var4 = ReceivedChatMessage.field_d[param1][param2];
          ClientTimingAndPlayback.playSoundEffectAtRate(-123, var3, var4);
          return;
        }
        AchievementAndSoundSupport.playCharacterSoundCue(true, -93, -2);
        var4Lifetime1 = ReceivedChatMessage.field_d[param1][param2];
        ClientTimingAndPlayback.playSoundEffectAtRate(-123, var3, var4Lifetime1);
    }

    static {
        field_a = new int[]{0, 0};
        field_c = new AccountRequestState();
    }
}
