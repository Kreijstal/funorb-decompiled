/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoftwareRendererThreadContext {
    private JavaSoftwareRenderer field_b;
    static int field_c;
    Runnable field_a;
    SoftwareRasterScratch field_d;
    private int[] field_e;

    final static int smoothNoiseCoordinate(int param0, int param1) {
        if (param1 == -1) {
          int var2 = (param0 * param0 >> 12) * param0 >> 12;
          int var3 = -61440 + param0 * 6;
          int var4 = (param0 * var3 >> 12) + 40960;
          return var4 * var2 >> 12;
        }
        field_c = 2;
        int var2Lifetime1 = (param0 * param0 >> 12) * param0 >> 12;
        int var3Lifetime1 = -61440 + param0 * 6;
        int var4Lifetime1 = (param0 * var3Lifetime1 >> 12) + 40960;
        return var4Lifetime1 * var2Lifetime1 >> 12;
    }

    final void setContextOwner(Runnable param0, int param1) {
        try {
          this.field_a = param0;
          if (param1 != 6) {
            SoftwareRendererThreadContext.smoothNoiseCoordinate(-108, 56);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "it.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void resetContextRasterScratch(boolean param0) {
        this.field_d = new SoftwareRasterScratch(this.field_b, this);
        if (param0) {
          SoftwareRendererThreadContext.smoothNoiseCoordinate(11, -13);
        }
    }

    SoftwareRendererThreadContext(JavaSoftwareRenderer param0) {
        String stackIn_8_2 = null;
        LoginCaptionsAndSpriteLoader discarded$11 = new LoginCaptionsAndSpriteLoader();
        try {
          this.field_b = param0;
          this.field_d = new SoftwareRasterScratch(param0, this);
          SoftwareRendererSlotCapacity discarded$12 = new SoftwareRendererSlotCapacity(this.field_b);
          SoftwareRendererSlotCapacity discarded$13 = new SoftwareRendererSlotCapacity(this.field_b);
          SoftwareRendererSlotCapacity discarded$14 = new SoftwareRendererSlotCapacity(this.field_b);
          SoftwareRendererSlotCapacity discarded$15 = new SoftwareRendererSlotCapacity(this.field_b);
          SoftwareRendererSlotCapacity discarded$16 = new SoftwareRendererSlotCapacity(this.field_b);
          SoftwareRendererSlotCapacity discarded$17 = new SoftwareRendererSlotCapacity(this.field_b);
          SoftwareRendererSlotCapacity discarded$18 = new SoftwareRendererSlotCapacity(this.field_b);
          SoftwareRendererSlotCapacity discarded$19 = new SoftwareRendererSlotCapacity(this.field_b);
          SoftwareRendererSlotCapacity discarded$20 = new SoftwareRendererSlotCapacity(this.field_b);
          SoftwareRendererSlotCapacity discarded$21 = new SoftwareRendererSlotCapacity(this.field_b);
          this.field_e = new int[SoftwareRendererSlotCapacity.field_b];
          for (int var2_int = 0; SoftwareRendererSlotCapacity.field_b > var2_int; var2_int++) {
            this.field_e[var2_int] = -1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var2;
          StringBuilder stackIn_7_1 = new StringBuilder().append("it.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
    }
}
