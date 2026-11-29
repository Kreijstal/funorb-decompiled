/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SliderTrackRenderer implements WidgetRenderer {
    private BitmapFont field_h;
    static MeshVertexData[] field_g;
    private int field_e;
    private int field_c;
    private int field_f;
    static long field_b;
    private int field_j;
    static String field_d;
    private int field_a;
    private int field_i;

    final static void onCountryListResponse(String param0, int param1) {
        try {
          if (param1 != 0) {
            SliderTrackRenderer.clearStaticReferences(-63);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ci.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void paintWidget(int param0, boolean param1, int param2, int param3, UiWidget param4) {
        int var11 = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var12 = 0;
        SliderWidget var13 = null;
        UiWidget stackIn_4_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var12 = StarCannon.field_A;
        try {
          if (!(param4 instanceof SliderWidget)) {
            stackIn_4_0 = null;
          } else {
            stackIn_4_0 = (UiWidget) (param4);
          }
          var13 = (SliderWidget) (stackIn_4_0);
          SoftwareRasterizer.fillRectangle(param4.field_s + param0, param4.field_j + param3, param4.field_i, param4.field_f, this.field_a);
          var7 = 14 / ((2 - param2) / 54);
          if (var13 == null) {
          }
          var8 = param4.field_i - 2 * var13.field_G;
          var9 = param4.field_s + (param0 + var13.field_G);
          var10 = param3 - (-param4.field_j - var13.field_A);
          SoftwareRasterizer.drawLine(var9, var10, var8 + var9, var10, this.field_f);
          for (var11 = -1 + var13.getSliderTickCount((byte) 114); var11 >= 0; var11--) {
            SoftwareRasterizer.fillCircle(var13.getSliderTickPosition(2, var11) * var8 / var13.getSliderRange(-32242) + var9, var10, this.field_i, this.field_c);
          }
          if (null == this.field_h) {
            return;
          }
          this.field_h.drawCentred(var13.field_k, var8 / 2 + var9, this.field_h.field_x + var10 + var13.field_A, this.field_j, this.field_e);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("ci.L(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static void drawStartupProgressBar(int param0, java.awt.Color param1, String param2, boolean param3, int param4) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var5 = null;
        RuntimeException var5_ref = null;
        Exception var6 = null;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        java.awt.Graphics var10 = null;
        java.awt.Graphics var11 = null;
        try {
          try {
            var10 = DialogMessagePane.field_E.getGraphics();
            if (null == IsaacRandom.field_c) {
              IsaacRandom.field_c = new java.awt.Font("Helvetica", 1, 13);
            }
            if (param4 != -27746) {
              var9 = (String) null;
              SliderTrackRenderer.drawStartupProgressBar(9, (java.awt.Color) null, (String) null, true, -93);
            }
            if (param3) {
              var10.setColor(java.awt.Color.black);
              var10.fillRect(0, 0, ArchiveNetworkClient.field_n, DiskCacheWorker.field_d);
            }
            if (param1 == null) {
              param1 = new java.awt.Color(140, 17, 17);
            }
            try {
              if (TextLineMetrics.field_h == null) {
                TextLineMetrics.field_h = DialogMessagePane.field_E.createImage(304, 34);
              }
              var11 = TextLineMetrics.field_h.getGraphics();
              var11.setColor(param1);
              var11.drawRect(0, 0, 303, 33);
              var11.fillRect(2, 2, 3 * param0, 30);
              var11.setColor(java.awt.Color.black);
              var11.drawRect(1, 1, 301, 31);
              var11.fillRect(2 + 3 * param0, 2, 300 - param0 * 3, 30);
              var11.setFont(IsaacRandom.field_c);
              var11.setColor(java.awt.Color.white);
              var11.drawString(param2, (-(param2.length() * 6) + 304) / 2, 22);
              var10.drawImage(TextLineMetrics.field_h, -152 + ArchiveNetworkClient.field_n / 2, -18 + DiskCacheWorker.field_d / 2, (java.awt.image.ImageObserver) null);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = (Exception) (Object) decompiledCaughtException;
              var7 = -152 + ArchiveNetworkClient.field_n / 2;
              var8 = DiskCacheWorker.field_d / 2 - 18;
              var10.setColor(param1);
              var10.drawRect(var7, var8, 303, 33);
              var10.fillRect(var7 + 2, var8 + 2, param0 * 3, 30);
              var10.setColor(java.awt.Color.black);
              var10.drawRect(1 + var7, var8 + 1, 301, 31);
              var10.fillRect(2 + var7 + 3 * param0, 2 + var8, -(param0 * 3) + 300, 30);
              var10.setFont(IsaacRandom.field_c);
              var10.setColor(java.awt.Color.white);
              var10.drawString(param2, var7 + (304 - param2.length() * 6) / 2, 22 + var8);
            }
            if (DelegatingCanvas.field_a == null) {
              return;
            }
            var10.setFont(IsaacRandom.field_c);
            var10.setColor(java.awt.Color.white);
            var10.drawString(DelegatingCanvas.field_a, ArchiveNetworkClient.field_n / 2 - DelegatingCanvas.field_a.length() * 6 / 2, -26 + DiskCacheWorker.field_d / 2);
            return;
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5 = (Exception) (Object) decompiledCaughtException;
            DialogMessagePane.field_E.repaint();
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_23_0 = var5_ref;
          stackIn_23_1 = new StringBuilder().append("ci.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 > -114) {
          SliderTrackRenderer.clearStaticReferences(47);
          field_g = null;
          return;
        }
        field_g = null;
    }

    SliderTrackRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_i = param5;
          this.field_h = param0;
          this.field_a = param4;
          this.field_c = param6;
          this.field_j = param1;
          this.field_f = param3;
          this.field_e = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ci.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
        field_b = 0L;
        field_d = "More suggestions";
    }
}
