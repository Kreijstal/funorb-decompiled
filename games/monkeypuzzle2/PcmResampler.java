/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmResampler {
    static int field_b;
    private int field_g;
    private int[][] field_e;
    static QuickChatParameterType field_d;
    private int field_f;
    static int field_a;
    static int field_c;

    public static void clearStaticReferences(byte param0) {
        int var1 = -60 % ((0 - param0) / 62);
        field_d = null;
    }

    final int scaleRate(int param0, int param1) {
        if (this.field_e != null) {
          param0 = (int)((long)this.field_g * (long)param0 / (long)this.field_f);
        }
        if (param1 >= -70) {
          byte[] var4 = (byte[]) null;
          this.resampleBytes(true, (byte[]) null);
        }
        return param0;
    }

    final static Sprite[] buildDecodedRgbSpriteFrames(boolean param0) {
        int var2 = 0;
        int var3 = 0;
        byte[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        Sprite[] var1 = new Sprite[DisplayMode.field_c];
        for (var2 = 0; var2 < DisplayMode.field_c; var2++) {
          var3 = StandardContentDialog.field_ab[var2] * SpriteDecodeAndCanvasSupport.field_c[var2];
          var4 = GameSocketAndFontSupport.field_b[var2];
          var5 = new int[var3];
          for (var6 = 0; var3 > var6; var6++) {
            var5[var6] = LoginCredentialKind.field_d[BufferedRandomAccessFile.bitwiseAnd((int) var4[var6], 255)];
          }
          var1[var2] = new Sprite(ByteArrayPoolSupport.field_d, LoginNoticeAndSpriteState.field_a, ValidatedTextField.field_P[var2], AchievementQueueAndSpriteState.field_b[var2], SpriteDecodeAndCanvasSupport.field_c[var2], StandardContentDialog.field_ab[var2], var5);
        }
        VineDistanceConstraint.clearDecodedSpriteBuffers(-85);
        if (!param0) {
          return (Sprite[]) null;
        }
        return var1;
    }

    final int scalePosition(int param0, byte param1) {
        if (null != this.field_e) {
          param0 = 6 + (int)((long)this.field_g * (long)param0 / (long)this.field_f);
        }
        if (param1 <= 20) {
          field_b = -31;
        }
        return param0;
    }

    final byte[] resampleBytes(boolean param0, byte[] param1) {
        byte[] stackIn_19_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var10 = 0;
        int var11 = 0;
        byte[] var12 = null;
        int var13 = 0;
        int[] var15 = null;
        int[] var17 = null;
        int[] var19 = null;
        int var7Lifetime1;
        int var8Lifetime1;
        int var10Lifetime1;
        var11 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param0) {
            var12 = (byte[]) null;
            this.resampleBytes(false, (byte[]) null);
          }
          if (null != this.field_e) {
            var3_int = 14 + (int)((long)this.field_g * (long)param1.length / (long)this.field_f);
            var17 = new int[var3_int];
            var15 = var17;
            var4 = var15;
            var5 = 0;
            var6 = 0;
            for (var7 = 0; var7 < param1.length; var7++) {
              var8 = param1[var7];
              var19 = this.field_e[var6];
              for (var10 = 0; var10 < 14; var10++) {
                var4[var10 + var5] = var4[var10 + var5] + var8 * var19[var10];
              }
              var6 = var6 + this.field_g;
              var10Lifetime1 = var6 / this.field_f;
              var6 = var6 - this.field_f * var10Lifetime1;
              var5 = var5 + var10Lifetime1;
            }
            param1 = new byte[var3_int];
            var13 = 0;
            var7Lifetime1 = var13;
            while (var3_int > var13) {
              var8Lifetime1 = 32768 + var17[var13] >> 16;
              if (var8Lifetime1 < -128) {
                param1[var13] = (byte)-128;
              } else {
                if (127 < var8Lifetime1) {
                  param1[var13] = (byte)127;
                } else {
                  param1[var13] = (byte)var8Lifetime1;
                }
              }
              var13++;
            }
          }
          stackIn_19_0 = (byte[]) (param1);
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_22_0 = var3;
          stackIn_22_1 = new StringBuilder().append("o.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static void attachMouseListeners(java.awt.Component param0, boolean param1) {
        if (!param1) {
          return;
        }
        try {
          param0.addMouseListener(UiWidget.field_n);
          param0.addMouseMotionListener(UiWidget.field_n);
          param0.addFocusListener(UiWidget.field_n);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "o.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static HighscoreTableRequest getOrRequestHighscoreTable(int param0, int param1, int param2, int param3, int param4) {
        int var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        HighscoreTableRequest var5 = (HighscoreTableRequest) (AsyncUrlDownload.field_d.beginBackward((byte) -117));
        int var6 = -26 / ((11 - param4) / 54);
        while (var5 != null) {
          if (~param0 == ~var5.field_k) {
            return var5;
          }
          var5 = (HighscoreTableRequest) (AsyncUrlDownload.field_d.nextBackward((byte) 63));
        }
        var5 = new HighscoreTableRequest();
        var5.field_e = param3;
        var5.field_h = param1;
        var5.field_k = param0;
        AsyncUrlDownload.field_d.addFirst(-8212, var5);
        RankingAndMusicSupport.writeHighscoreTableRequest(-95, param2, var5);
        return var5;
    }

    final static byte[] readLocalizedGameTextBytes(byte param0, String param1) {
        RuntimeException var2 = null;
        byte[] stackIn_2_0 = null;
        byte[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 76) {
            stackIn_4_0 = SectorCacheStore.field_b.getFileByName(param1, "", 62);
            return stackIn_4_0;
          }
          stackIn_2_0 = (byte[]) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("o.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    PcmResampler(int param0, int param1) {
        int var4 = 0;
        int var3;
        int[] var5;
        double var6;
        int var8;
        int var9;
        double var10;
        double var12;
        double var14;
        if (param1 == param0) {
          return;
        }
        var3 = LogoMeshMaterial.greatestCommonDivisor(param0, param1, 0);
        param1 = param1 / var3;
        param0 = param0 / var3;
        this.field_g = param1;
        this.field_f = param0;
        this.field_e = new int[param0][14];
        for (var4 = 0; var4 < param0; var4++) {
          var5 = this.field_e[var4];
          var6 = (double)var4 / (double)param0 + 6.0;
          var8 = (int)Math.floor(1.0 + (var6 - 7.0));
          if (var8 < 0) {
            var8 = 0;
          }
          var9 = (int)Math.ceil(var6 + 7.0);
          if (var9 > 14) {
            var9 = 14;
          }
          var10 = (double)param1 / (double)param0;
          while (var9 > var8) {
            var12 = ((double)var8 - var6) * 3.141592653589793;
            var14 = var10;
            if (-0.0001 > var12 ||
              var12 > 0.0001) {
              var14 = var14 * (Math.sin(var12) / var12);
            }
            var14 = var14 * (0.46 * Math.cos(0.2243994752564138 * (-var6 + (double)var8)) + 0.54);
            var5[var8] = (int)Math.floor(0.5 + var14 * 65536.0);
            var8++;
          }
        }
        return;
    }

    static {
        field_b = 0;
        field_d = new QuickChatParameterType(10, 2, 2, 0);
    }
}
