/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntHashTable {
    static LoginMethodPreference field_c;
    private int[] field_a;
    static String field_b;

    final static void blitTintedRepeatingPattern(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int[] param8, int param9, int param10, int param11, int param12) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var13_int = 0;
        RuntimeException var13 = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var17Lifetime1;
        var18 = Main.field_T;
        try {
          param11 = (16711935 & param3 * (param11 & 16711935) >> 8) + ((16711925 & (param11 & 65280) * param3) >> 8);
          param3 = -param3 + 256;
          var13_int = param2;
          var14 = 37 % ((param4 + 19) / 61);
          var15 = -param0;
          while (true) {
            if (var15 >= 0) {
              return;
            }
            incrementValue$0 = param9;
            param9++;
            if (incrementValue$0 == param10) {
              param9 = 0;
              var15 = var15 + param12;
              param6 = param6 + param12 * SoftwareRasterizer.field_l;
              continue;
            }
            param2 = var13_int;
            var16 = -param7;
            while (var16 < 0) {
              incrementValue$1 = param2;
              param2++;
              if (~incrementValue$1 != ~param10) {
                var17 = param8[param6];
                if (param5 != var17) {
                  param8[param6] = ScoreRowDecoder.bitwiseAnd(param3 * ScoreRowDecoder.bitwiseAnd(var17, 65280) >> 8, 65280) + ScoreRowDecoder.bitwiseAnd(ScoreRowDecoder.bitwiseAnd(16711935, var17) * param3 >> 8, 16711935) + param11;
                }
                var16++;
                param6++;
                continue;
              }
              var17Lifetime1 = param12;
              if (var16 + param12 > 0) {
                var17Lifetime1 = -var16;
              }
              param6 = param6 + var17Lifetime1;
              param2 = 0;
              var16 = var16 + var17Lifetime1;
            }
            var15++;
            param6 = param6 + param1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var13 = decompiledCaughtException;
          stackIn_20_0 = var13;
          stackIn_20_1 = new StringBuilder().append("ke.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(')').toString());
        }
    }

    final int findIndex(byte param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = Main.field_T;
        if (param0 != -100) {
          return 73;
        }
        var3 = (this.field_a.length >> 1) - 1;
        var4 = var3 & param1;
        while (true) {
          var5 = this.field_a[var4 + (var4 + 1)];
          if (var5 == -1) {
            return -1;
          }
          if (this.field_a[var4 + var4] == param1) {
            return var5;
          }
          var4 = var3 & 1 + var4;
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -6) {
          field_c = (LoginMethodPreference) null;
        }
        field_b = null;
        field_c = null;
    }

    final static void writeAchievementUnlockSubmission(AchievementSubmission param0, int param1, int param2) {
        BitPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = NetworkArchiveRequest.field_r;
          var5.writeCipheredByte(param1, 0);
          var5.position = var5.position + 1;
          var4 = var5.position;
          if (param2 != 21719) {
            field_c = (LoginMethodPreference) null;
          }
          var5.writeByte(param2 ^ -28716, 1);
          var5.writeByte(param2 ^ -28716, param0.field_n);
          var5.writeByte(-9469, param0.field_l);
          var5.writeInt(-246, param0.field_j);
          var5.writeInt(-246, param0.field_i);
          var5.writeInt(-246, param0.field_p);
          var5.writeInt(-246, param0.field_h);
          var5.appendCrc32(var4, (byte) 5);
          var5.backpatchByteLength(-var4 + var5.position, param2 ^ 19366);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ke.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    IntHashTable(int[] param0) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3Lifetime1;
        try {
          var2_int = 1;
          while (var2_int <= (param0.length >> 1) + param0.length) {
            var2_int = var2_int << 1;
          }
          this.field_a = new int[var2_int + var2_int];
          for (var3 = 0; var2_int + var2_int > var3; var3++) {
            this.field_a[var3] = -1;
          }
          for (var3Lifetime1 = 0; var3Lifetime1 < param0.length; var3Lifetime1++) {
            var4 = param0[var3Lifetime1] & -1 + var2_int;
            while (-1 != this.field_a[var4 + var4 + 1]) {
              var4 = var2_int - 1 & var4 + 1;
            }
            this.field_a[var4 + var4] = param0[var3Lifetime1];
            this.field_a[var4 + (var4 + 1)] = var3Lifetime1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("ke.<init>(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
        field_c = new LoginMethodPreference("email");
        field_b = "Names should contain a maximum of 12 characters";
    }
}
