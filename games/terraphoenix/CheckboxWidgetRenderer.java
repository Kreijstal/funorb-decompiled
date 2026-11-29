/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxWidgetRenderer implements WidgetActionListener {
    private int field_a;
    private int field_e;
    private int field_l;
    static boolean field_j;
    private BitmapFont field_h;
    private int field_b;
    private int field_p;
    private int field_i;
    private int field_c;
    static int field_m;
    private int field_d;
    private int field_g;
    private int field_f;
    static int field_o;
    static FrameTimer field_k;
    private int field_q;
    static String field_n;

    public final void paintWidget(int param0, UiWidget param1, int param2, int param3, boolean param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        ToggleWidget var11 = null;
        try {
          if (!(param1 instanceof ToggleWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param1);
          }
          var11 = (ToggleWidget) (stackIn_3_0);
          if (var11 != null) {
            param4 = param4 & var11.field_A;
          }
          var7 = 5592405;
          if (param3 != -24381) {
            return;
          }
          if (param4) {
            var7 = 16777215;
          }
          SoftwareRasterizer.fillRectangle(param1.x + param2, param1.y + param0, param1.width, param1.height, this.field_q);
          var8 = param1.x + (param2 + this.field_g);
          var9 = this.field_l + (param1.y + param0);
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_i, this.field_e, 5592405);
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_i, this.field_e, var7);
          if (var11.field_C) {
            SoftwareRasterizer.drawLine(var8, var9, var8 + this.field_i, var9 + this.field_e, 1);
            SoftwareRasterizer.drawLine(this.field_i + var8, var9, var8, var9 + this.field_e, 1);
          }
          if (this.field_h != null) {
            var10 = this.field_i + this.field_g + this.field_a;
            this.field_h.drawParagraph(param1.text, param1.x + param2 + var10, this.field_b + (param0 + param1.y), param1.width - this.field_a - var10, param1.height - (this.field_a << 1), this.field_p, this.field_f, this.field_c, this.field_d, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_18_0 = var6;
          stackIn_18_1 = new StringBuilder().append("ea.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static boolean canUseAdaptiveSize(int param0) {
        if (param0 != -20512) {
          return false;
        }
        if (GameAssetState.field_b == null) {
          return false;
        }
        if (!GameAssetState.field_b.canUseAdaptiveSize(7468)) {
          return false;
        }
        return true;
    }

    final static void writeEncryptedCredentialPayload(java.math.BigInteger param0, PacketBuffer param1, int param2, java.math.BigInteger param3, PacketBuffer param4) {
        try {
          AccountNameAvailabilityValidator.writeEncryptedCredentialBlock(param2, param4, (byte) -75, param3, param0, param1.position, param1.payload);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ea.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resetFrameTimingHistory(byte param0) {
        int var1_int = 0;
        int var2 = Terraphoenix.field_V;
        int var1_intLifetime1;
        try {
          field_k.resetTiming(0);
          for (var1_int = 0; var1_int < 32; var1_int++) {
            ArchiveLoadRequirement.field_f[var1_int] = 0L;
          }
          if (param0 != 47) {
            field_j = true;
          }
          for (var1_intLifetime1 = 0; var1_intLifetime1 < 32; var1_intLifetime1++) {
            MouseWheelInput.field_d[var1_intLifetime1] = 0L;
          }
          ArchiveLoadRequirement.field_d = 0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ea.D(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_k = null;
        field_n = null;
        if (!param0) {
          field_k = (FrameTimer) null;
        }
    }

    CheckboxWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_c = 1;
        this.field_d = 1;
        try {
          this.field_e = param7;
          this.field_l = param6;
          this.field_i = param8;
          this.field_q = param9;
          this.field_h = param0;
          this.field_f = param4;
          this.field_b = param2;
          this.field_a = param1;
          this.field_p = param3;
          this.field_g = param5;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ea.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_m = -1;
        field_j = false;
        field_o = 0;
    }
}
