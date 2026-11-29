/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelView extends LevelGrid {
    private boolean field_q;
    private int field_G;
    static int field_z;
    static int field_v;
    private int field_D;
    private int field_u;
    static BitPacketBuffer field_C;
    private int field_s;
    private int field_F;
    static LoginPanel field_y;
    private short[][] field_B;
    static String field_r;
    static String field_w;
    static String[] field_t;
    private IntrusiveDeque field_x;
    private boolean field_E;
    private int field_A;
    private TrackAnimationParticle field_p;

    final void drawAnimatedLevelView(boolean param0) {
        int var2 = 0;
        int var3 = TrackController.field_F ? 1 : 0;
        CachedArchiveSource.field_x = param0 ? true : false;
        super.drawGrid(false, 1000, param0);
        this.field_p = ClientException.drawTrackAnimationSprite(this.field_s, this.field_E, -257, this.field_a + 26 * this.field_D, this.field_G, this.field_F, this.field_u * 26 + this.field_f, this.tileFlags[this.field_u][this.field_D]);
        if (this.tickCount >= this.field_A) {
          if (this.field_p != null) {
            this.field_x.addFirst(this.field_p, (byte) -78);
          }
          var2 = MenuLevelViews.field_e.nextInt() & 16777215;
          this.field_A = this.tickCount + 8 + EmailLoginCredentials.countSetBits(var2, -1);
        }
        TrackAnimationParticle var4 = (TrackAnimationParticle) (this.field_x.first(2));
        while (var4 != null) {
          var4.drawTrackAnimationParticle(18132);
          var4 = (TrackAnimationParticle) (this.field_x.next(10));
        }
    }

    final static void blitTiledRaster(int param0, int param1, int param2, int param3, byte param4, int[] param5, int param6, int[] param7, int param8, int param9, int param10, int param11) {
        int var14 = 0;
        int var15 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var12_int = 0;
        RuntimeException var12 = null;
        int var13 = 0;
        int var16 = 0;
        int[] var17 = null;
        var16 = TrackController.field_F ? 1 : 0;
        try {
          var12_int = param11 * param1;
          var13 = param9;
          if (param4 != -64) {
            var17 = (int[]) null;
            LevelView.blitTiledRaster(-30, -95, 92, -104, (byte) 105, (int[]) null, 27, (int[]) null, -25, 18, -33, 60);
          }
          for (var14 = -param2; var14 < 0; var14++) {
            for (var15 = -param6; var15 < 0; var15++) {
              param5[param0++] = param7[param10++];
              param9++;
              if (param1 == param9) {
                param10 = param10 - param1;
                param9 = 0;
              }
            }
            param0 = param0 + param8;
            param10 = param10 + (-param9 + var13 + param1);
            param9 = var13;
            param3++;
            if (param3 == param11) {
              param3 = 0;
              param10 = param10 - var12_int;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12 = decompiledCaughtException;
          stackIn_19_0 = var12;
          stackIn_19_1 = new StringBuilder().append("ra.N(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(')').toString());
        }
    }

    final static BinaryBitmapFont createBitmapFontFromDecodedGlyphs(int param0, byte[] param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            stackIn_2_0 = null;
            return (BinaryBitmapFont) (stackIn_2_0);
          }
          var2 = new BinaryBitmapFont(param1, PlayerNameAndScoreState.field_f, OverlayAndReflectionConfiguration.field_a, PendingAchievementSubmission.field_p, AccountNameValidationResult.field_f, SliderWidget.field_M);
          if (param0 != -502) {
            field_v = 93;
          }
          HuffmanTextDecoder.clearSpriteDecodeBuffers(126);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("ra.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_w = null;
        field_t = null;
        if (param0 >= -64) {
          field_r = (String) null;
        }
        field_y = null;
        field_r = null;
        field_C = null;
    }

    LevelView(byte[][] param0, int[][] param1, int[][] param2, int param3, int param4, boolean param5) {
        super(param5, param3, param4);
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        this.field_q = true;
        this.field_E = true;
        this.field_x = new IntrusiveDeque();
        try {
          this.setGrids(param1, (byte) 50, param2, param0);
          this.field_B = new short[param0.length][param0[0].length];
          var7_int = 0;
          scanLoop1: while (true) {
            if (var7_int >= param1.length) {
              return;
            }
            var8 = 0;
            while (true) {
              if (var8 >= param1[var7_int].length) {
                var7_int++;
                continue scanLoop1;
              }
              if ((64 & param1[var7_int][var8]) == 0) {
                var8++;
                continue;
              }
              break;
            }
            break;
          }
          this.field_D = var8;
          this.field_u = var7_int;
          this.tileFlags[var7_int][var8] = CheckmarkCheckboxRenderer.bitwiseXor(64, param1[var7_int][var8]);
          this.field_F = OverlayAndLoadingStatus.getPreferredTrackConnection((byte) -56, this.tileFlags[var7_int][var8]);
          this.field_s = TrackConnectionMasks.resolveTrackConnectionMask(this.tileFlags[var7_int][var8], -1932340400, this.field_F);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_13_0 = var7;
          stackIn_13_1 = new StringBuilder().append("ra.<init>(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    private final void chooseTrackExitDirection(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var9 = TrackController.field_F ? 1 : 0;
        if (param3 > -39) {
          this.drawAnimatedLevelView(false);
        }
        int var8 = TrackConnectionMasks.field_a[this.tileFlags[this.field_u][this.field_D]] & (param6 | param4 | param1);
        var8 = this.selectTrackExitMask(var8, this.field_D, 16384, this.field_u);
        if (param4 == var8) {
          this.field_s = param2;
        } else {
          if (param6 == var8) {
            this.field_s = param5;
          } else {
            if (param1 == var8) {
              this.field_s = param0;
            } else {
              this.field_q = false;
            }
          }
        }
    }

    LevelView(LevelData param0, int param1, int param2) {
        this(param0.floorKind, param0.tileFlags, param0.targetLayout, param1, param2, true);
    }

    final void randomizeTrackJunctionChoices(byte param0) {
        int var3 = 0;
        short[] var4 = null;
        int var5 = 0;
        int var6 = TrackController.field_F ? 1 : 0;
        short[][] var2 = this.field_B;
        if (param0 <= 42) {
          return;
        }
        for (var3 = 0; var2.length > var3; var3++) {
          var4 = var2[var3];
          for (var5 = 0; var4.length > var5; var5++) {
            var4[var5] = (short)MenuLevelViews.field_e.nextInt();
          }
        }
    }

    final void tick(boolean param0, int param1) {
        int fieldTemp$0 = 0;
        boolean stackIn_17_1 = false;
        boolean stackIn_48_1 = false;
        int var3;
        int var4;
        TrackAnimationParticle var5;
        var4 = TrackController.field_F ? 1 : 0;
        super.tick(param0, 101);
        if (param1 < 72) {
          return;
        }
        var5 = (TrackAnimationParticle) (this.field_x.first(2));
        while (var5 != null) {
          if (!var5.advanceParticleAnimation(0)) {
            var5.unlink(-26);
          }
          var5 = (TrackAnimationParticle) (this.field_x.next(10));
        }
        if (!this.field_q) {
          return;
        }
        fieldTemp$0 = this.field_G + 1;
        this.field_G = this.field_G + 1;
        if (13 == fieldTemp$0) {
          this.field_G = -13;
          if (this.tileFlags[this.field_u][this.field_D] == 24 &&
            256 == this.field_F) {
            this.field_F = 512;
            stackIn_17_1 = !(this.field_E);
            this.field_E = stackIn_17_1;
            this.field_s = 4096;
            return;
          }
          if (this.tileFlags[this.field_u][this.field_D] == 25 &&
            this.field_F == 128) {
            this.field_s = 2048;
            this.field_F = 1024;
            stackIn_48_1 = !(this.field_E);
            this.field_E = stackIn_48_1;
            return;
          }
          if ((this.field_s != 4096 ||
            this.field_D != 0) &&
            (this.field_s != 8192 ||
            -1 + this.floorKind[0].length != this.field_D) &&
            (16384 != this.field_s ||
            0 != this.field_u) &&
            (this.field_s != 2048 ||
            this.field_u != this.floorKind.length - 1)) {
            var3 = this.field_s;
            if (var3 == 4096) {
              this.field_F = 512;
              this.field_D = this.field_D - 1;
              this.chooseTrackExitDirection(2048, 8, 4096, -41, 1, 16384, 32);
              return;
            }
            if (var3 == 8192) {
              this.field_D = this.field_D + 1;
              this.field_F = 256;
              this.chooseTrackExitDirection(2048, 4, 8192, -48, 1, 16384, 16);
              return;
            }
            if (16384 == var3) {
              this.field_u = this.field_u - 1;
              this.field_F = 128;
              this.chooseTrackExitDirection(8192, 8, 16384, -123, 2, 4096, 4);
              return;
            }
            if (var3 != 2048) {
              return;
            }
            this.field_F = 1024;
            this.field_u = this.field_u + 1;
            this.chooseTrackExitDirection(8192, 32, 2048, -66, 2, 4096, 16);
            return;
          }
          this.field_G = 13;
          this.field_q = false;
          return;
        }
        return;
    }

    private final int selectTrackExitMask(int param0, int param1, int param2, int param3) {
        int incrementValue$0 = 0;
        int stackIn_25_0 = 0;
        int stackIn_27_0 = 0;
        int stackIn_28_1 = 0;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        byte[] var12;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        var11 = TrackController.field_F ? 1 : 0;
        var5 = EmailLoginCredentials.countSetBits(param0, -1);
        if (var5 < 2) {
          return param0;
        }
        if (var5 > 2) {
          var6 = (int)(Math.random() * (double)var5);
          for (var7 = 0; var7 < 32; var7++) {
            if ((1 & param0) == 1) {
              incrementValue$0 = var6;
              var6--;
              if (incrementValue$0 == 0) {
                return 1 << var7;
              }
            }
            param0 = param0 >> 1;
          }
        }
        var6Lifetime1 = -1;
        var7Lifetime1 = -1;
        var8 = 0;
        scanLoop1: while (true) {
          if (var8 < 32) {
            if (1 == (param0 & 1)) {
              if (var7Lifetime1 != -1) {
                var6Lifetime1 = var8;
                break scanLoop1;
              }
              var7Lifetime1 = var8;
            }
            param0 = param0 >> 1;
            var8++;
            continue;
          }
          break;
        }
        if (param2 != 16384) {
          var12 = (byte[]) null;
          LevelView.createBitmapFontFromDecodedGlyphs(-59, (byte[]) null);
        }
        var8Lifetime1 = (-var7Lifetime1 + 9) * var7Lifetime1 / 2 + (var6Lifetime1 - 1);
        var9 = 1 << var8Lifetime1;
        stackIn_25_0 = ((var9 & this.field_B[param3][param1]) == 0) ? 0 : 1;
        var10 = stackIn_25_0;
        this.field_B[param3][param1] = (short)CheckmarkCheckboxRenderer.bitwiseXor((int) this.field_B[param3][param1], var9);
        stackIn_27_0 = 1;
        if (var10 != 0) {
          stackIn_28_1 = var6Lifetime1;
        } else {
          stackIn_28_1 = var7Lifetime1;
        }
        return stackIn_27_0 << stackIn_28_1;
    }

    static {
        field_v = -1;
        field_r = "Level ";
        field_w = "Waiting for extra data";
        field_t = new String[]{"Connection lost - attempting to reconnect", "Connection lost - attempting to reconnect.", "Connection lost - attempting to reconnect..", "Connection lost - attempting to reconnect..."};
    }
}
