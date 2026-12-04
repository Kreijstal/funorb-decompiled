/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveDequeIterator {
    static MouseInputHandler field_b;
    private IntrusiveNode field_h;
    private IntrusiveDeque field_g;
    static SpatialSoundEffect field_f;
    static String field_c;
    static int field_e;
    static PuzzleTile[][] field_d;
    static int[] field_a;

    final IntrusiveNode beginForward(byte param0) {
        IntrusiveNode var2 = this.field_g.sentinel.field_b;
        if (param0 <= 27) {
          IntrusiveNode var3 = (IntrusiveNode) null;
          this.beginForwardAt((byte) 51, (IntrusiveNode) null);
          if (this.field_g.sentinel == var2) {
            this.field_h = null;
            return null;
          }
          this.field_h = var2.field_b;
          return var2;
        }
        if (this.field_g.sentinel == var2) {
          this.field_h = null;
          return null;
        }
        this.field_h = var2.field_b;
        return var2;
    }

    final IntrusiveNode beginForwardAt(byte param0, IntrusiveNode param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_8_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            var3 = this.field_g.sentinel.field_b;
          } else {
            var3 = param1;
          }
          if (param0 <= 36) {
            IntrusiveDequeIterator.clearStaticReferences(-1);
          }
          if (this.field_g.sentinel == var3) {
            this.field_h = null;
            stackIn_8_0 = null;
            return (IntrusiveNode) (stackIn_8_0);
          }
          this.field_h = var3.field_b;
          stackIn_10_0 = var3;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("tm.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final IntrusiveNode nextBackward(int param0) {
        IntrusiveNode var2 = this.field_h;
        if (var2 == this.field_g.sentinel) {
          this.field_h = null;
          return null;
        }
        int var3 = 94 / ((34 - param0) / 47);
        this.field_h = var2.field_d;
        return var2;
    }

    final IntrusiveNode beginBackwardAt(IntrusiveNode param0, int param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_5_0 = null;
        IntrusiveNode stackIn_8_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            var3 = this.field_g.sentinel.field_d;
          } else {
            var3 = param0;
          }
          if (var3 == this.field_g.sentinel) {
            this.field_h = null;
            stackIn_5_0 = null;
            return (IntrusiveNode) (stackIn_5_0);
          }
          this.field_h = var3.field_d;
          if (param1 == 200) {
            stackIn_10_0 = var3;
            return stackIn_10_0;
          }
          stackIn_8_0 = (IntrusiveNode) null;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("tm.C(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = (PuzzleTile[][]) null;
        field_f = null;
        field_a = null;
        if (param0 != -11909) {
          return;
        }
        field_b = null;
    }

    final static int sampleFixedPointCosine(int param0, int param1) {
        int stackIn_5_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_19_0 = 0;
        if (param1 == 500) {
          param0 = param0 & 8191;
          if (param0 >= 4096) {
            if (param0 >= 6144) {
              stackIn_19_0 = FadeOutTallyBoardPhase.field_h[-6144 + param0];
            } else {
              stackIn_19_0 = -FadeOutTallyBoardPhase.field_h[6144 - param0];
            }
            return stackIn_19_0;
          }
          if (param0 < 2048) {
            stackIn_15_0 = FadeOutTallyBoardPhase.field_h[-param0 + 2048];
          } else {
            stackIn_15_0 = -FadeOutTallyBoardPhase.field_h[param0 - 2048];
          }
          return stackIn_15_0;
        }
        field_b = (MouseInputHandler) null;
        param0 = param0 & 8191;
        if (param0 >= 4096) {
          if (param0 >= 6144) {
            stackIn_9_0 = FadeOutTallyBoardPhase.field_h[-6144 + param0];
          } else {
            stackIn_9_0 = -FadeOutTallyBoardPhase.field_h[6144 - param0];
          }
          return stackIn_9_0;
        }
        if (param0 < 2048) {
          stackIn_5_0 = FadeOutTallyBoardPhase.field_h[-param0 + 2048];
        } else {
          stackIn_5_0 = -FadeOutTallyBoardPhase.field_h[param0 - 2048];
        }
        return stackIn_5_0;
    }

    final IntrusiveNode beginBackward(int param0) {
        IntrusiveNode var2 = this.field_g.sentinel.field_d;
        if (param0 <= 8) {
          field_a = (int[]) null;
          if (var2 != this.field_g.sentinel) {
            this.field_h = var2.field_d;
            return var2;
          }
          this.field_h = null;
          return null;
        }
        if (var2 != this.field_g.sentinel) {
          this.field_h = var2.field_d;
          return var2;
        }
        this.field_h = null;
        return null;
    }

    final static void a(int param0, int param1, int param2, RgbSprite[] param3, int param4, byte param5) {
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = CrazyCrystals.field_B;
        try {
          if (param5 != 89) {
            IntrusiveDequeIterator.clearStaticReferences(-52);
          }
          if (param3 != null &&
            param4 > 0) {
            var6_int = param3[0].field_n;
            var7 = param3[2].field_n;
            var8 = param3[1].field_n;
            param3[0].drawTintedGray(param0, param2, param1);
            param3[2].drawTintedGray(-var7 + param4 + param0, param2, param1);
            SoftwareRasterizer.saveClip(ArchiveNetworkClient.field_b);
            SoftwareRasterizer.intersectClip(var6_int + param0, param2, param4 + (param0 - var7), param3[1].field_o + param2);
            var9 = var6_int + param0;
            var10 = -var7 + (param4 + param0);
            for (param0 = var9; var10 > param0; param0 = param0 + var8) {
              param3[1].drawTintedGray(param0, param2, param1);
            }
            SoftwareRasterizer.restoreClip(ArchiveNetworkClient.field_b);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("tm.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final IntrusiveNode nextForward(int param0) {
        int var3 = 109 / ((52 - param0) / 43);
        IntrusiveNode var2 = this.field_h;
        if (var2 == this.field_g.sentinel) {
          this.field_h = null;
          return null;
        }
        this.field_h = var2.field_b;
        return var2;
    }

    IntrusiveDequeIterator(IntrusiveDeque param0) {
        try {
          this.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "tm.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new MouseInputHandler();
        field_a = new int[]{100, 200, 300, 500, 1000, 100, 300, 500, 100, 200, 500, 1000, 500, 200, 500, 1000, 100};
        field_c = "The account name you use to access RuneScape and other Jagex.com games";
    }
}
