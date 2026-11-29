/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxWidget extends InteractiveWidget {
    static int[] field_D;
    static int field_E;
    static int[] field_C;

    final static BinaryBitmapFont buildIndexedGlyphFont(IndexedSprite[] param0, int param1, byte[] param2) {
        int var8 = 0;
        BinaryBitmapFont stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var3 = null;
        RuntimeException var3_ref = null;
        int[] var4 = null;
        int[] var5 = null;
        int[] var6 = null;
        byte[][] var7 = null;
        int var9 = 0;
        java.math.BigInteger var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        int[] var13 = null;
        int[] var14 = null;
        int[] var15 = null;
        byte[][] var16 = null;
        int[] var17 = null;
        int[] var18 = null;
        int[] var19 = null;
        int[] var20 = null;
        byte[][] var21 = null;
        var9 = Torquing.field_u;
        try {
          if (param0.length != 256) {
            throw new IllegalArgumentException();
          }
          if (param1 != 256) {
            var10 = (java.math.BigInteger) null;
            CheckboxWidget.writeEncryptedLoginPayload((PacketBuffer) null, (java.math.BigInteger) null, (PacketBuffer) null, (java.math.BigInteger) null, -16);
          }
          var17 = new int[256];
          var12 = var17;
          var11 = var12;
          var3 = var11;
          var18 = new int[256];
          var13 = var18;
          var4 = var13;
          var19 = new int[256];
          var14 = var19;
          var5 = var14;
          var20 = new int[256];
          var15 = var20;
          var6 = var15;
          var21 = new byte[256][];
          var16 = var21;
          var7 = var16;
          for (var8 = 0; var8 < 256; var8++) {
            var11[var8] = param0[var8].field_a;
            var4[var8] = param0[var8].field_g;
            var5[var8] = param0[var8].field_c;
            var6[var8] = param0[var8].field_d;
            var7[var8] = param0[var8].field_l;
          }
          stackIn_9_0 = new BinaryBitmapFont(param2, var17, var18, var19, var20, var21);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("ok.A(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_C = null;
        int var1 = -2 % ((-58 - param0) / 38);
        field_D = null;
    }

    private CheckboxWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.renderer = IncomingPacketSupport.field_c.field_i;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ok.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void adjustHelpMenuRowHeight(byte param0) {
        if (param0 >= -81) {
          java.math.BigInteger var2 = (java.math.BigInteger) null;
          CheckboxWidget.writeEncryptedLoginPayload((PacketBuffer) null, (java.math.BigInteger) null, (PacketBuffer) null, (java.math.BigInteger) null, -34);
        }
        if (ImageProducerRasterBuffer.field_i == 3) {
          IntroAndMenuResources.field_c[4] = IntroAndMenuResources.field_c[4] - 5;
        }
    }

    final static void writeEncryptedLoginPayload(PacketBuffer param0, java.math.BigInteger param1, PacketBuffer param2, java.math.BigInteger param3, int param4) {
        try {
          if (param4 != -4) {
            CheckboxWidget.clearDeclaredStaticReferences(-30);
          }
          CachedTextureProvider.writeHybridEncryptedPayload((byte) 20, param2, param3, param1, param0.position, param0.payload, 0);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ok.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    CheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_A = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ok.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        this.field_A = !this.field_A ? true : false;
        super.activateFromInput(param0, param1, param2, param3);
    }

    private CheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, IncomingPacketSupport.field_c.field_k, param1);
        try {
          this.renderer = IncomingPacketSupport.field_c.field_i;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ok.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_E = 0;
        field_C = new int[]{157, 187, 393, 92, 10, 0, 388, 214, 388, 361, 413, 413};
        field_D = new int[8192];
    }
}
