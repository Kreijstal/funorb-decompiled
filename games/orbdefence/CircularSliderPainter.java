/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CircularSliderPainter implements WidgetRenderer {
    private int field_m;
    private int field_d;
    private int field_b;
    private BitmapFont field_k;
    private int field_c;
    private int field_a;
    private int field_i;
    static MenuSelectionInput field_j;
    private int field_e;
    static IntrusiveDeque field_h;
    static RgbSprite[] field_g;
    static int field_f;
    static int field_l;

    public final void paintWidget(int param0, int param1, UiWidget param2, int param3, boolean param4) {
        RadialSelectorWidget var15 = null;
        int var7 = 0;
        int var8 = 0;
        int var13 = 0;
        double var9 = 0.0;
        int var11 = 0;
        int var12 = 0;
        double var9Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        try {
          var15 = param2 instanceof RadialSelectorWidget ? (RadialSelectorWidget) (param2) : null;
          SoftwareRasterizer.fillRectangle(param2.field_s + param1, param0 + param2.field_n, param2.field_m, param2.field_r, this.field_a);
          if (var15 == null) {
          }
          var7 = var15.field_H + param1 + param2.field_s;
          var8 = param2.field_n + param0 + var15.field_K;
          SoftwareRasterizer.fillCircle(var7, var8, var15.field_G, this.field_d);
          if (var15.field_L != -1) {
            var9 = 2.0 * ((double)var15.field_L * 3.141592653589793) / (double)var15.field_I;
            var11 = (int)(-Math.sin(var9) * (double)var15.field_G);
            var12 = (int)(Math.cos(var9) * (double)var15.field_G);
            SoftwareRasterizer.fillCircle(var7 + var11, var12 + var8, 1, this.field_i);
          }
          SoftwareRasterizer.fillCircle(var7, var8, 2, 1);
          var9Lifetime1 = 2.0 * (3.141592653589793 * (double)var15.field_J) / (double)var15.field_I;
          var11Lifetime1 = (int)(-Math.sin(var9Lifetime1) * (double)var15.field_G);
          if (param3 != -4394) {
            UiWidget var14 = (UiWidget) null;
            this.paintWidget(19, 76, (UiWidget) null, 43, true);
          }
          var12Lifetime1 = (int)(Math.cos(var9Lifetime1) * (double)var15.field_G);
          SoftwareRasterizer.drawLine(var7, var8, var7 + var11Lifetime1, var12Lifetime1 + var8, 1);
          if (null != this.field_k) {
            var13 = this.field_m + (var15.field_H + var15.field_G);
            this.field_k.drawParagraph(param2.field_l, param2.field_s + (param1 + var13), param0 + param2.field_n + this.field_b, param2.field_m - (var13 + this.field_m), param2.field_r - (this.field_m << 1), this.field_e, this.field_c, 1, 1, 0);
          }
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ab.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_j = null;
        if (param0) {
          field_h = (IntrusiveDeque) null;
          field_g = null;
          field_h = null;
          return;
        }
        field_g = null;
        field_h = null;
    }

    final static void snapshotKeyboardInput(int param0) {
        int var1_int = 0;
        Object var2 = null;
        int var3 = 0;
        int var5 = 0;
        Throwable decompiledCaughtException = null;
        RuntimeException var1 = null;
        var5 = OrbDefence.field_D ? 1 : 0;
        try {
          var1_int = -43 % ((-78 - param0) / 46);
          var2 = ArchiveLoadStage.field_b;
          synchronized (var2) {
            ProxySocketConnector.field_g = LoginPanel.field_H;
            ClientClockAndIntroState.field_c = ClientClockAndIntroState.field_c + 1;
            if (EmailFormatValidator.field_p < 0) {
              for (var3 = 0; 112 > var3; var3++) {
                IterableNodeHashTable.field_a[var3] = false;
              }
              EmailFormatValidator.field_p = DelegatingCanvas.field_b;
            } else {
              while (DelegatingCanvas.field_b != EmailFormatValidator.field_p) {
                var3 = BoundedRandomAccessFile.field_i[DelegatingCanvas.field_b];
                DelegatingCanvas.field_b = DelegatingCanvas.field_b + 1 & 127;
                if (0 <= var3) {
                  IterableNodeHashTable.field_a[var3] = true;
                  continue;
                }
                IterableNodeHashTable.field_a[~var3] = false;
              }
            }
            LoginPanel.field_H = KeyboardEventWriteCursor.field_a;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = (RuntimeException) (Object) decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "ab.B(" + param0 + ')');
        }
    }

    CircularSliderPainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_d = param5;
          this.field_c = param4;
          this.field_k = param0;
          this.field_b = param2;
          this.field_e = param3;
          this.field_m = param1;
          this.field_i = param6;
          this.field_a = param7;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ab.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    static {
        field_j = new MenuSelectionInput(1);
        field_h = new IntrusiveDeque();
        field_l = -1;
    }
}
