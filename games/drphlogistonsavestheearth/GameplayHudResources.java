/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameplayHudResources {
    static BufferedSocket field_a;
    static String field_b;
    static IndexedSprite field_c;

    final static void loadStartupFinalFrameSlices(int param0, ResourceArchive param1) {
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = 0;
        try {
          var2 = new RgbSprite(param1.getFileByName("final_frame.jpg", "", 24874), (java.awt.Component) ((Object) DiskCacheWorker.field_g));
          var3 = var2.field_y;
          var4 = var2.field_w;
          MouseInput.pushRasterState(true);
          KeyboardAndHudState.field_b = new RgbSprite(var3, 3 * var4 / 4);
          KeyboardAndHudState.field_b.bindAsRenderTarget();
          var2.drawOpaque(param0, 0);
          HighscoreTableRequest.field_s = new RgbSprite(var3, -KeyboardAndHudState.field_b.field_w + var4);
          HighscoreTableRequest.field_s.bindAsRenderTarget();
          var2.drawOpaque(0, -KeyboardAndHudState.field_b.field_w);
          HighscoreTableRequest.field_s.field_v = KeyboardAndHudState.field_b.field_w;
          SocketArchiveNetworkClient.popRasterState((byte) -99);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ea.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        if (param0 != 0) {
          field_b = (String) null;
        }
    }

    final static RgbSprite[] loadRgbSpriteFramesByName(String param0, String param1, int param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        RgbSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 0) {
            field_b = (String) null;
          }
          var4_int = param3.getGroupIdByName(param1, (byte) -115);
          var5 = param3.getFileIdByName((byte) -63, param0, var4_int);
          stackIn_3_0 = ClientPreferencesSupport.loadRgbOrArgbSpriteFramesById(var5, -13339, param3, var4_int);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("ea.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static boolean isFullscreenAvailable(PlatformTaskDispatcher param0, int param1) {
        RuntimeException var2 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 0) {
            stackIn_4_0 = param0.isFullscreenAvailable(param1 ^ -20);
            return stackIn_4_0;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ea.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_b = "Graphics: ";
    }
}
