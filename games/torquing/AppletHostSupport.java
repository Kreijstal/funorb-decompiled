/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AppletHostSupport {
    static DraggableWidgetContainer field_d;
    static boolean[] field_e;
    static int[] field_g;
    static int field_c;
    static ResourceArchive field_a;
    static boolean field_f;
    static int field_b;

    final static java.awt.Container getActiveCanvasHost(int param0) {
        if (null != TextureMetadata.field_b) {
          return (java.awt.Container) ((Object) TextureMetadata.field_b);
        }
        if (param0 != 20) {
          field_d = (DraggableWidgetContainer) null;
        }
        return (java.awt.Container) ((Object) AppletContextSupport.getCurrentApplet(9));
    }

    final static String normalizeRegistrationPassword(CharSequence param0, int param1) {
        int var4 = 0;
        int var2_int = 0;
        char[] var3 = null;
        int var5 = 0;
        int var6 = 0;
        char[] var7 = null;
        char[] var8 = null;
        String stackIn_21_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var6 = Torquing.field_u;
        try {
          var2_int = param0.length();
          if (param1 < 97) {
            field_d = (DraggableWidgetContainer) null;
          }
          if (var2_int > 20) {
            var2_int = 20;
          }
          var8 = new char[var2_int];
          var7 = var8;
          var3 = var7;
          for (var4 = 0; var4 < var2_int; var4++) {
            var5 = param0.charAt(var4);
            if (var5 >= 65 &&
              var5 <= 90) {
              var3[var4] = (char)(var5 + 32);
            } else if ((var5 < 97 ||
              var5 > 122) &&
              (var5 < 48 ||
              var5 > 57)) {
              var3[var4] = (char)95;
            } else {
              var3[var4] = (char)var5;
            }
          }
          stackIn_21_0 = new String(var8);
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("lp.A(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    final static int[] createPitchYawTransform(int param0, boolean param1, int param2) {
        int var3 = IncomingPacketSupport.sampleFixedPointSine((byte) 127, param0);
        int var4 = SocketConnector.sampleFixedPointCosine(2048, param0);
        int var5 = IncomingPacketSupport.sampleFixedPointSine((byte) 127, param2);
        int var6 = SocketConnector.sampleFixedPointCosine(2048, param2);
        int var7 = (int)((long)var3 * (long)var5 >> 16);
        int var8 = (int)((long)var3 * (long)var6 >> 16);
        if (param1) {
          AppletHostSupport.getActiveCanvasHost(25);
        }
        int var9 = (int)((long)var5 * (long)var4 >> 16);
        int var10 = (int)((long)var6 * (long)var4 >> 16);
        return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          AppletHostSupport.getActiveCanvasHost(67);
        }
        field_e = null;
        field_a = null;
        field_g = null;
        field_d = null;
    }

    static {
        field_c = -2147483648;
        field_b = 0;
    }
}
