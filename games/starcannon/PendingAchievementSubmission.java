/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingAchievementSubmission extends IntrusiveNode {
    private int field_h;
    private int field_j;
    private int field_k;
    private int field_l;
    private int field_i;
    private int field_f;
    static String field_g;

    final static void writeAchievementSubmission(int param0, int param1, PendingAchievementSubmission param2) {
        BitPacketBuffer var6 = null;
        int var4 = 0;
        try {
          var6 = PlayfieldEffect.field_b;
          var6.writeCipheredByte((byte) 52, param1);
          var6.position = var6.position + 1;
          var4 = var6.position;
          var6.writeByte(1, -84);
          var6.writeByte(param2.field_f, -60);
          var6.writeByte(param2.field_l, -114);
          var6.writeInt((byte) -114, param2.field_i);
          int var5 = 122 % ((40 - param0) / 43);
          var6.writeInt((byte) -107, param2.field_h);
          var6.writeInt((byte) -93, param2.field_k);
          var6.writeInt((byte) -118, param2.field_j);
          var6.appendCrc32((byte) -101, var4);
          var6.backpatchByteLength(var6.position - var4, 31700);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "hb.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static Sprite[] loadRgbSpriteFramesByName(int param0, String param1, ResourceArchive param2, String param3) {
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
          if (param0 != -990) {
            field_g = (String) null;
          }
          var4_int = param2.getGroupIdByName(param1, false);
          var5 = param2.getFileIdByName(param3, true, var4_int);
          stackIn_3_0 = AccountCreationPhaseAndText.loadRgbSpriteFramesById(9, var4_int, param2, var5);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("hb.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    PendingAchievementSubmission(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_i = param2;
        this.field_h = param3;
        this.field_j = param5;
        this.field_k = param4;
        this.field_l = param1;
        this.field_f = param0;
    }

    final static void drawHalfBlendedRgbSpan(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int[] param7, int param8, int param9) {
        int[] var17 = null;
        int[] var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = StarCannon.field_A;
        try {
          while (true) {
            param6--;
            if (param6 < 0) {
              break;
            }
            var17 = param7;
            var10 = var17;
            var11 = param1;
            var12 = param8;
            var13 = param4;
            var14 = param3;
            var15 = 8355711 & var17[var11] >> 1;
            var10[var11] = var15 + StatefulWidgetTheme.bitwiseAnd(var12 >> 1, 16711680) + ((StatefulWidgetTheme.bitwiseAnd(var13, 33423790) >> 9) + (StatefulWidgetTheme.bitwiseAnd(var14, 33500947) >> 17));
            param3 = param3 + param0;
            param1++;
            param8 = param8 + param2;
            param4 = param4 + param9;
          }
          int var10_int = -101 % ((param5 - 31) / 36);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "hb.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ',' + param8 + ',' + param9 + ')');
        }
    }

    public static void clearAchievementStaticReferences(int param0) {
        field_g = null;
        if (param0 != 9681) {
          PendingAchievementSubmission var2 = (PendingAchievementSubmission) null;
          PendingAchievementSubmission.writeAchievementSubmission(6, 30, (PendingAchievementSubmission) null);
        }
    }

    static {
        field_g = "ENGINES - Power up these to increase the Nova Ray's dodging ability.";
    }
}
