/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolSupport {
    private static int[] field_a;
    static int[] field_b;

    final static void drawSpriteWithHorizontalAlphaGradient(int param0, int param1, int param2, int param3, int param4, Sprite param5) {
        int incrementValue$0 = 0;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var15Lifetime1;
        int var15Lifetime2;
        int var15Lifetime3;
        try {
          var6_int = (param1 - param0 << 8) / param5.field_q;
          var7 = param5.field_s * var6_int + (param0 << 8);
          param4 = param4 + param5.field_n;
          param2 = param2 + param5.field_s;
          var8 = 70 % ((param3 + 32) / 52);
          var9 = param4 * SoftwareRasterizer.field_a + param2;
          var10 = 0;
          var11 = param5.field_t;
          var12 = param5.field_p;
          var13 = SoftwareRasterizer.field_a - var12;
          if (param4 < SoftwareRasterizer.field_l) {
            var15 = SoftwareRasterizer.field_l - param4;
            var11 = var11 - var15;
            var10 = var10 + var15 * var12;
            param4 = SoftwareRasterizer.field_l;
            var9 = var9 + var15 * SoftwareRasterizer.field_a;
          }
          var14 = 0;
          if (SoftwareRasterizer.field_b > param2) {
            var15Lifetime1 = -param2 + SoftwareRasterizer.field_b;
            var9 = var9 + var15Lifetime1;
            var14 = var14 + var15Lifetime1;
            var10 = var10 + var15Lifetime1;
            var13 = var13 + var15Lifetime1;
            var7 = var7 + var6_int * var15Lifetime1;
            var12 = var12 - var15Lifetime1;
            param2 = SoftwareRasterizer.field_b;
          }
          if (param4 + var11 > SoftwareRasterizer.field_e) {
            var11 = var11 - (param4 - (-var11 + SoftwareRasterizer.field_e));
          }
          if (var12 + param2 > SoftwareRasterizer.field_k) {
            var15Lifetime2 = param2 + (var12 - SoftwareRasterizer.field_k);
            var13 = var13 + var15Lifetime2;
            var14 = var14 + var15Lifetime2;
            var12 = var12 - var15Lifetime2;
          }
          if (var12 > 0 &&
            var11 > 0) {
            for (param4 = -var11; 0 > param4; param4++) {
              var15Lifetime3 = var7;
              for (param2 = -var12; param2 < 0; param2++) {
                var16 = var15Lifetime3 >> 8;
                var15Lifetime3 = var15Lifetime3 + var6_int;
                var17 = -var16 + 256;
                if (var16 >= 0) {
                  incrementValue$0 = var10;
                  var10++;
                  var18 = param5.field_v[incrementValue$0];
                  if (var18 != 0) {
                    if (255 >= var16) {
                      var19 = SoftwareRasterizer.field_f[var9];
                      var20 = (16711935 & var19) * var17 + var16 * (16711935 & var18) >> 8 & 16711935;
                      SoftwareRasterizer.field_f[var9] = WhirlpoolHasher.bitwiseAnd(WhirlpoolHasher.bitwiseAnd(var19, 65280) * var17 + WhirlpoolHasher.bitwiseAnd(var18, 65280) * var16 >> 8, 65280) + var20;
                    } else {
                      SoftwareRasterizer.field_f[var9] = var18;
                    }
                  }
                  var9++;
                } else {
                  var9++;
                  var10++;
                }
              }
              var10 = var10 + var14;
              var9 = var9 + var13;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_31_0 = var6;
          stackIn_31_1 = new StringBuilder().append("fl.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(')').toString());
        }
    }

    final synchronized static byte[] acquireByteArray(int param0, int param1) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int var2 = 0;
        int dupTemp$3 = 0;
        byte[][] arrayValue$4 = null;
        byte[] var2_ref_byte__;
        byte[] var3;
        Sprite var4;
        byte[] var2_ref_byte__Lifetime1;
        byte[] var2_ref_byte__Lifetime2;
        if (param0 == 100 &&
          AppletSessionAndPoolState.field_e > 0) {
          fieldTemp$0 = AppletSessionAndPoolState.field_e - 1;
          AppletSessionAndPoolState.field_e = AppletSessionAndPoolState.field_e - 1;
          var2_ref_byte__ = FullscreenNoticeType.field_g[fieldTemp$0];
          FullscreenNoticeType.field_g[AppletSessionAndPoolState.field_e] = null;
          return var2_ref_byte__;
        }
        if (param0 == 5000 &&
          0 < FullscreenStatusDialog.field_V) {
          fieldTemp$1 = FullscreenStatusDialog.field_V - 1;
          FullscreenStatusDialog.field_V = FullscreenStatusDialog.field_V - 1;
          var2_ref_byte__Lifetime1 = MenuAndCacheResources.field_e[fieldTemp$1];
          MenuAndCacheResources.field_e[FullscreenStatusDialog.field_V] = null;
          return var2_ref_byte__Lifetime1;
        }
        if (param1 != -1) {
          var4 = (Sprite) null;
          ByteArrayPoolSupport.drawSpriteWithHorizontalAlphaGradient(40, -45, 42, 86, 61, (Sprite) null);
        }
        if (30000 == param0 &&
          AccountServiceAndBytePoolSupport.field_c > 0) {
          fieldTemp$2 = AccountServiceAndBytePoolSupport.field_c - 1;
          AccountServiceAndBytePoolSupport.field_c = AccountServiceAndBytePoolSupport.field_c - 1;
          var2_ref_byte__Lifetime2 = AccountRequestState.field_d[fieldTemp$2];
          AccountRequestState.field_d[AccountServiceAndBytePoolSupport.field_c] = null;
          return var2_ref_byte__Lifetime2;
        }
        if (NameValidationAndGameOverResources.field_d != null) {
          for (var2 = 0; var2 < AccountServiceAndBytePoolSupport.field_i.length; var2++) {
            if (AccountServiceAndBytePoolSupport.field_i[var2] == param0 &&
              AgeValidator.field_l[var2] > 0) {
              dupTemp$3 = AgeValidator.field_l[var2] - 1;
              arrayValue$4 = NameValidationAndGameOverResources.field_d[var2];
              AgeValidator.field_l[var2] = dupTemp$3;
              var3 = arrayValue$4[dupTemp$3];
              NameValidationAndGameOverResources.field_d[var2][AgeValidator.field_l[var2]] = null;
              return var3;
            }
          }
        }
        return new byte[param0];
    }

    final static void pushRasterState(byte param0) {
        if (param0 != 91) {
          ByteArrayPoolSupport.acquireByteArray(112, -6);
        }
        PooledRasterState var1 = (PooledRasterState) (RegistrationTextAndFrameState.field_a.removeFirst((byte) 86));
        if (var1 == null) {
          var1 = new PooledRasterState();
        }
        var1.captureRasterState(SoftwareRasterizer.field_b, SoftwareRasterizer.field_k, SoftwareRasterizer.field_a, (byte) 86, SoftwareRasterizer.field_f, SoftwareRasterizer.field_e, SoftwareRasterizer.field_l, SoftwareRasterizer.field_d);
        AccountTimeoutAndPooledRecords.field_a.addFirst(var1, param0 - 7135);
    }

    public static void clearBytePoolReferences(byte param0) {
        if (param0 != -108) {
          Sprite var2 = (Sprite) null;
          ByteArrayPoolSupport.drawSpriteWithHorizontalAlphaGradient(88, 111, 27, -112, 11, (Sprite) null);
        }
        field_a = null;
        field_b = null;
    }

    static {
        int var0 = 0;
        long var4 = 0L;
        long var6 = 0L;
        int var3 = 0;
        int var2 = 0;
        int var1 = 0;
        field_a = new int[98304];
        for (var0 = 92682; var0 >= 46341; var0--) {
          var4 = (long)(-1 + (var0 << 1));
          var6 = (long)((var0 << 1) + 1);
          var3 = (int)(-32768L + (var6 * var6 >> 18));
          var2 = (int)((var4 * var4 >> 18) - 32768L);
          if (field_a.length <= var3) {
            var3 = field_a.length - 1;
          }
          for (var1 = 0 > var2 ? 0 : var2; var1 <= var3; var1++) {
            field_a[var1] = var0;
          }
        }
    }
}
