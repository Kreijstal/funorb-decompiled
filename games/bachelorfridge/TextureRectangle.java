/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextureRectangle extends TextureShape {
    private int field_k;
    private int field_m;
    static int[] field_h;
    static java.lang.reflect.Constructor field_g;
    static ResourceArchive field_j;
    static java.lang.reflect.Method field_n;
    private int field_i;
    private int field_l;

    TextureRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        super(param4, param5, param6);
        this.field_k = param1;
        this.field_l = param3;
        this.field_m = param0;
        this.field_i = param2;
    }

    final void drawFillOnly(int param0, int param1, int param2) {
        int var4 = 106 % ((14 - param1) / 62);
        int var5 = this.field_m * param0 >> 12;
        int var6 = param0 * this.field_i >> 12;
        int var7 = param2 * this.field_k >> 12;
        int var8 = param2 * this.field_l >> 12;
        QueuedByteAndShortPacket.handlePointerOutsideInteractionBounds(0, var6, this.field_a, var7, var5, var8);
    }

    public static void releaseStatics(int param0) {
        field_h = null;
        field_n = null;
        field_g = null;
        if (param0 >= -125) {
          field_g = (java.lang.reflect.Constructor) null;
          field_j = null;
          return;
        }
        field_j = null;
    }

    final void drawFillAndStroke(byte param0, int param1, int param2) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        if (param0 <= -70) {
          var4 = param2 * this.field_m >> 12;
          var5 = this.field_i * param2 >> 12;
          var6 = param1 * this.field_k >> 12;
          var7 = param1 * this.field_l >> 12;
          EllipseOutlineRasterizer.drawEllipseOutline(var5, var4, this.field_e, this.field_a, var7, (byte) 88, var6, this.field_f);
          return;
        }
    }

    final void drawStrokeOnly(int param0, int param1, int param2) {
        int var7 = 0;
        int var4 = param0 * this.field_m >> 12;
        int var5 = this.field_i * param0 >> 12;
        int var6 = this.field_k * param2 >> 12;
        if (param1 == -25222) {
          var7 = this.field_l * param2 >> 12;
          HslAdjustOperator.drawRectangleBorder(var5, 1, this.field_e, var6, var7, var4, this.field_f);
          return;
        }
    }

    static {
        initializeSoftReferenceReflection();
    }

    private static void initializeSoftReferenceReflection() {
        Throwable decompiledCaughtException = null;
        Class var0 = null;
        ClassNotFoundException var0_ref = null;
        NoSuchMethodException var0_ref2 = null;
        Class[] var1 = null;
        Class var2 = null;
        field_h = new int[24];
        try {
          var2 = Class.forName("java.lang.ref.SoftReference");
          var0 = var2;
          field_g = var2.getConstructor(new Class[]{Object.class});
          var1 = (Class[]) null;
          field_n = var0.getMethod("get", (Class[]) null);
          return;
        } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var0_ref = (ClassNotFoundException) (Object) decompiledCaughtException;
          field_g = null;
          return;
        } catch (java.lang.NoSuchMethodException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var0_ref2 = (NoSuchMethodException) (Object) decompiledCaughtException;
          field_g = null;
          return;
        }
    }
}
