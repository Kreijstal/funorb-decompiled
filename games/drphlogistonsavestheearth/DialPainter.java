/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialPainter implements WidgetRenderer {
    private BitmapFont field_d;
    static int field_i;
    private int field_c;
    private int field_l;
    private int field_h;
    static int[] field_a;
    static boolean field_g;
    private int field_e;
    private int field_b;
    private int field_j;
    static int field_f;
    private int field_k;

    public static void resetStaticState(byte param0) {
        if (param0 > -84) {
          field_i = 80;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void updateOverlayDialogs(int param0) {
        RuntimeException var1 = null;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (!ImageProducerRasterBuffer.hasOpenOverlayDialog(0)) {
            if (null != ArchiveSourceManager.field_l &&
              ArchiveSourceManager.field_l.focusLost) {
              ClientDisplaySupport.exitFullscreen(6);
              SocialContact.field_S.showDialog((byte) -115, (UiWidget) (new FullscreenStatusDialog(SocialContact.field_S, ResourceLoadingStep.field_a)));
            }
            return;
          }
          SocialContact.field_S.processPointerInput(NameSuggestionsPanel.field_P, DisplayMode.field_f, true, 0);
          SocialContact.field_S.advanceDialogs(false);
          while (ClientFrameQueues.pollKeyboardEvent(-109)) {
            SocialContact.field_S.processKeyInput(AchievementArtwork.field_c, HighscoreDisplayName.field_g, 121);
          }
          if (param0 == 2) {
            return;
          }
          field_f = -12;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "lg.B(" + param0 + ')');
        }
    }

    final static int roundUpPowerOfTwo(int param0, int param1) {
        param1--;
        param1 = param1 | param1 >>> 1;
        param1 = param1 | param1 >>> 2;
        if (param0 == 2) {
          param1 = param1 | param1 >>> 4;
          param1 = param1 | param1 >>> 8;
          param1 = param1 | param1 >>> 16;
          return 1 + param1;
        }
        return -71;
    }

    public final void paintWidget(boolean param0, int param1, UiWidget param2, int param3, int param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        RadialSelectorWidget var14 = null;
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        try {
          if (param2 instanceof RadialSelectorWidget) {
            stackIn_3_0 = (UiWidget) (param2);
          } else {
            stackIn_3_0 = null;
          }
          var14 = (RadialSelectorWidget) (stackIn_3_0);
          if (var14 != null) {
          }
          SoftwareRasterizer.fillRectangle(param4 + param2.field_o, param3 + param2.field_m, param2.field_w, param2.field_k, this.field_e);
          var7 = var14.field_O + (param4 + param2.field_o);
          var8 = var14.field_S + param3 + param2.field_m;
          SoftwareRasterizer.fillCircle(var7, var8, var14.field_J, this.field_k);
          if (param1 < 94) {
            return;
          }
          if (var14.field_I != -1) {
            var9 = 3.141592653589793 * (double)var14.field_I * 2.0 / (double)var14.field_T;
            var11 = (int)(-Math.sin(var9) * (double)var14.field_J);
            var12 = (int)(Math.cos(var9) * (double)var14.field_J);
            SoftwareRasterizer.fillCircle(var7 + var11, var12 + var8, 1, this.field_c);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = 3.141592653589793 * (double)var14.field_N * 2.0 / (double)var14.field_T;
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var14.field_J);
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var14.field_J);
          SoftwareRasterizer.drawLine(var7, var8, var7 + var11Lifetime1, var8 + var12Lifetime1, 1);
          if (null == this.field_d) {
            return;
          }
          var13 = var14.field_J + (var14.field_O + this.field_j);
          this.field_d.drawParagraph(param2.field_p, var13 + param2.field_o + param4, this.field_l + (param3 + param2.field_m), param2.field_w - this.field_j - var13, -(this.field_j << 1) + param2.field_k, this.field_b, this.field_h, 1, 1, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("lg.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    DialPainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_e = param7;
          this.field_h = param4;
          this.field_j = param1;
          this.field_l = param2;
          this.field_k = param5;
          this.field_b = param3;
          this.field_c = param6;
          this.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "lg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
        field_g = false;
    }
}
