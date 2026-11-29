/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveDequeCursor {
    static int field_c;
    private IntrusiveNode field_a;
    private IntrusiveDeque field_b;

    final static void setSlideshowTiming(int param0, int param1) {
        ByteStorage.field_c = param0 * 100 / 150;
        ByteStorage.field_g = param0 * 400 / 150;
        int var2 = 115 % ((-69 - param1) / 53);
        ByteStorage.field_b = (param0 << 16) / 150;
    }

    final IntrusiveNode beginForward(int param0) {
        IntrusiveNode var2 = this.field_b.sentinel.field_h;
        int var3 = -111 / ((-1 - param0) / 58);
        if (this.field_b.sentinel == var2) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2.field_h;
        return var2;
    }

    final IntrusiveNode beginForwardAt(byte param0, IntrusiveNode param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        Object stackIn_5_0 = null;
        IntrusiveNode stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = -117 % ((param0 - 66) / 60);
          if (param1 != null) {
            var3 = param1;
          } else {
            var3 = this.field_b.sentinel.field_h;
          }
          if (this.field_b.sentinel != var3) {
            this.field_a = var3.field_h;
            stackIn_7_0 = var3;
            return stackIn_7_0;
          }
          this.field_a = null;
          stackIn_5_0 = null;
          return (IntrusiveNode) (stackIn_5_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("we.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final IntrusiveNode beginBackward(byte param0) {
        IntrusiveNode var2 = this.field_b.sentinel.field_a;
        if (this.field_b.sentinel == var2) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2.field_a;
        if (param0 == 106) {
          return var2;
        }
        this.nextBackward(true);
        return var2;
    }

    final static void saveCurrentRasterState(int param0) {
        RasterStateSnapshot var1 = (RasterStateSnapshot) (NetworkArchiveRequest.field_z.removeLast((byte) -60));
        if (var1 == null) {
          var1 = new RasterStateSnapshot();
        }
        var1.captureRasterState(3, SoftwareRasterizer.field_a, SoftwareRasterizer.field_l, SoftwareRasterizer.field_k, SoftwareRasterizer.field_h, SoftwareRasterizer.field_i, SoftwareRasterizer.field_b, SoftwareRasterizer.field_d);
        ReflectionCheckRequest.field_t.addLast(false, var1);
        if (param0 < -56) {
          return;
        }
        field_c = 106;
    }

    final IntrusiveNode nextForward(int param0) {
        IntrusiveNode var2 = this.field_a;
        if (this.field_b.sentinel == var2) {
          this.field_a = null;
          return null;
        }
        if (param0 == -6144) {
          this.field_a = var2.field_h;
          return var2;
        }
        this.field_a = (IntrusiveNode) null;
        this.field_a = var2.field_h;
        return var2;
    }

    final IntrusiveNode beginBackwardAt(byte param0, IntrusiveNode param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_8_0 = null;
        IntrusiveNode stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != null) {
            var3 = param1;
          } else {
            var3 = this.field_b.sentinel.field_a;
          }
          if (param0 >= -107) {
            this.field_a = (IntrusiveNode) null;
          }
          if (this.field_b.sentinel == var3) {
            this.field_a = null;
            stackIn_8_0 = null;
            return (IntrusiveNode) (stackIn_8_0);
          }
          this.field_a = var3.field_a;
          stackIn_10_0 = var3;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("we.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final IntrusiveNode nextBackward(boolean param0) {
        IntrusiveNode var2 = null;
        IntrusiveNode var2Lifetime1;
        if (!param0) {
          this.field_b = (IntrusiveDeque) null;
          var2 = this.field_a;
          if (var2 == this.field_b.sentinel) {
            this.field_a = null;
            return null;
          }
          this.field_a = var2.field_a;
          return var2;
        }
        var2Lifetime1 = this.field_a;
        if (var2Lifetime1 == this.field_b.sentinel) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2Lifetime1.field_a;
        return var2Lifetime1;
    }

    final static int lookupFixedPointCosine8192(byte param0, int param1) {
        int var2 = 71 / ((param0 - 0) / 55);
        param1 = param1 & 8191;
        if (4096 > param1) {
          return param1 < 2048 ? SingleChildWidgetContainer.field_D[-param1 + 2048] : -SingleChildWidgetContainer.field_D[param1 - 2048];
        }
        return param1 < 6144 ? -SingleChildWidgetContainer.field_D[-param1 + 6144] : SingleChildWidgetContainer.field_D[param1 - 6144];
    }

    IntrusiveDequeCursor(IntrusiveDeque param0) {
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "we.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = 0;
    }
}
