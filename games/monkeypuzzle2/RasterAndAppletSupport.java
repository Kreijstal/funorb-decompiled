/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterAndAppletSupport {
    static FieldValidationState field_e;
    static int field_b;
    static PacketBuffer field_a;
    static String[] field_f;
    private static long[] field_c;
    static String field_d;

    final static void drawAdditiveLineGlow(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int[] param7) {
        int var16 = 0;
        int var8 = param2 - param0;
        int var9 = param3 - param1;
        int var10 = (int)Math.sqrt((double)(var8 * var8 + var9 * var9));
        int var11 = (int)(65536.0 / Math.sqrt((double)(var8 * var8 + var9 * var9)));
        int var16Lifetime1;
        var8 = var8 * var11;
        var9 = var9 * var11;
        int var12 = param0;
        int var13 = param1;
        int var14 = param2;
        int var15 = param3;
        if (var12 > var14) {
          var16 = var12;
          var12 = var14;
          var14 = var16;
        }
        if (var13 > var15) {
          var16Lifetime1 = var13;
          var13 = var15;
          var15 = var16Lifetime1;
        }
        var12 = var12 - param4;
        var13 = var13 - param4;
        var14 = var14 + param4;
        var15 = var15 + param4;
        if (var12 < SoftwareRasterizer.field_a) {
          var12 = SoftwareRasterizer.field_a;
        }
        if (var13 < SoftwareRasterizer.field_f) {
          var13 = SoftwareRasterizer.field_f;
        }
        if (var14 > SoftwareRasterizer.field_j) {
          var14 = SoftwareRasterizer.field_j;
        }
        if (var15 > SoftwareRasterizer.field_k) {
          var15 = SoftwareRasterizer.field_k;
        }
        DualLinkNode.field_h = 256 / param4;
        IndexedSpriteState.field_j = param6 * 128 / param4;
        ValidationStatusIcon.field_I = (var13 - param1) * var8;
        StartupLogoAndLoginSupport.field_e = (var13 - param1) * var9;
        IntrusiveNodeHashTable.field_h = (var12 - param0) * var8;
        Bzip2State.field_u = (var12 - param0) * var9;
        StatefulStyledWidget.field_u = param7;
        RasterAndAppletSupport.rasterizeAdditiveLineGlow(param0, param1, param4, param5, 0, 0, var10, SoftwareRasterizer.field_i, var13 * SoftwareRasterizer.field_h + var12, param6, var8, var9, var13 - var15, var12 - var14, SoftwareRasterizer.field_h - (var14 - var12));
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        if (param0 != -2355) {
          field_f = (String[]) null;
        }
        field_f = null;
        field_a = null;
        field_c = null;
        field_d = null;
    }

    private final static void rasterizeAdditiveLineGlow(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int[] param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14) {
        int stackIn_16_0 = 0;
        int stackIn_19_0 = 0;
        int var15;
        int var16;
        int var17;
        int var16Lifetime1;
        int var16Lifetime2;
        while (param12 < 0) {
          HighscoreRowAndEmailSupport.field_a = IntrusiveNodeHashTable.field_h;
          WhirlpoolHasher.field_c = Bzip2State.field_u;
          var15 = param13;
          while (var15 < 0) {
            param1 = WhirlpoolHasher.field_c - ValidationStatusIcon.field_I >> 16;
            if (param1 >= -param2 &&
              param1 <= param2) {
              param0 = HighscoreRowAndEmailSupport.field_a + StartupLogoAndLoginSupport.field_e >> 16;
              if (param0 >= -param2 &&
                param0 <= param6 + param2) {
                if (param0 >= param2) {
                  if (param0 <= param6 - param2) {
                    stackIn_16_0 = param9;
                  } else {
                    stackIn_16_0 = (param6 + param2 - param0) * IndexedSpriteState.field_j >> 8;
                  }
                } else {
                  stackIn_16_0 = (param0 + param2) * IndexedSpriteState.field_j >> 8;
                }
                param4 = stackIn_16_0;
                param5 = param1 * param4 * DualLinkNode.field_h >> 8;
                if (param5 < 0) {
                  stackIn_19_0 = StatefulStyledWidget.field_u[param4 + param5];
                } else {
                  stackIn_19_0 = StatefulStyledWidget.field_u[param4 - param5];
                }
                param1 = stackIn_19_0;
                var16 = (param1 & 16711935) * param3;
                param1 = (var16 & -16711936) + (param1 * param3 - var16 & 16711680) >>> 8;
                var16Lifetime1 = param7[param8];
                var17 = param1 + var16Lifetime1;
                param1 = (param1 & 16711935) + (var16Lifetime1 & 16711935);
                var16Lifetime2 = (param1 & 16777472) + (var17 - param1 & 65536);
                param7[param8] = var17 - var16Lifetime2 | var16Lifetime2 - (var16Lifetime2 >>> 8);
              }
            }
            var15++;
            param8++;
            HighscoreRowAndEmailSupport.field_a = HighscoreRowAndEmailSupport.field_a + param10;
            WhirlpoolHasher.field_c = WhirlpoolHasher.field_c + param11;
          }
          param8 = param8 + param14;
          param12++;
          ValidationStatusIcon.field_I = ValidationStatusIcon.field_I + param10;
          StartupLogoAndLoginSupport.field_e = StartupLogoAndLoginSupport.field_e + param11;
        }
    }

    final static void checkAppletUsernameParameter(java.applet.Applet param0, int param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        CharSequence var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            field_a = (PacketBuffer) null;
          }
          var2 = param0.getParameter("username");
          if (var2 != null) {
            var3 = (CharSequence) ((Object) var2);
            if (AccountNameEncodingAndStartupState.encodeBase37AccountName(37, var3) != 0L) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_8_0 = var2_ref;
          stackIn_8_1 = new StringBuilder().append("uc.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean isAsciiLetter(char param0, boolean param1) {
        int[] var3;
        boolean stackIn_10_0 = false;
        if (param1) {
          var3 = (int[]) null;
          RasterAndAppletSupport.drawAdditiveLineGlow(64, -115, 108, 7, 0, -16, -44, (int[]) null);
        }
        stackIn_10_0 = ((!(65 > param0) &&
          !(param0 > 90)) ||
          (!(97 > param0) &&
          !(param0 > 122)));
        return stackIn_10_0;
    }

    final static void handleSessionFlagClearPacket(int param0) {
        if (param0 <= 5) {
          RasterAndAppletSupport.isAsciiLetter('\026', false);
        }
        ModalDialog.field_B = false;
        MonkeyPuzzle2.field_D.readUnsignedByte((byte) 114);
    }

    static {
        int var2 = 0;
        int var3 = 0;
        long var0;
        field_b = 9;
        field_e = new FieldValidationState();
        field_a = new PacketBuffer(256);
        field_c = new long[256];
        field_f = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_d = "Unfortunately your configuration doesn't support fullscreen mode.";
        for (var2 = 0; var2 < 256; var2++) {
          var0 = (long)var2;
          for (var3 = 0; var3 < 8; var3++) {
            if (1L != (var0 & 1L)) {
              var0 = var0 >>> 1;
            } else {
              var0 = -3932672073523589310L ^ var0 >>> 1;
            }
          }
          field_c[var2] = var0;
        }
    }
}
