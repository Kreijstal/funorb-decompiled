/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatefulWidgetStyle extends DefaultTextWidgetRenderer {
    static int field_y;
    private WidgetStyleLayer[] field_v;
    static String field_t;
    static String field_u;
    static int field_B;
    private WidgetStyleLayer field_x;
    static RgbSprite[] field_z;
    static String field_w;
    static int field_A;

    public static void clearStaticReferences(byte param0) {
        field_z = null;
        field_u = null;
        field_w = null;
        if (param0 <= 69) {
          field_t = (String) null;
        }
        field_t = null;
    }

    final void setSharedFrameSprites(int param0, RgbSprite[] param1) {
        int var4 = 0;
        WidgetStyleLayer[] var3 = null;
        WidgetStyleLayer var5 = null;
        int var6 = 0;
        WidgetStyleLayer[] var7 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var7 = this.field_v;
          var3 = var7;
          for (var4 = param0; var4 < var7.length; var4++) {
            var5 = var7[var4];
            if (var5 != null) {
              var5.field_c = param1;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("ch.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void resetMenuAndDialogState(int param0) {
        ClientOverlayState.field_e = false;
        ViewportSizingController.field_h = null;
        if (param0 != 3) {
          field_B = 33;
        }
        MidiNoteMask.field_i = null;
        PcmResampler.field_d = null;
        UsernameLoginCredentials.field_i = null;
    }

    public StatefulWidgetStyle() {
        this.field_v = new WidgetStyleLayer[6];
        this.field_x = new WidgetStyleLayer();
        WidgetStyleLayer dupTemp$0 = new WidgetStyleLayer();
        this.field_v[0] = dupTemp$0;
        WidgetStyleLayer var1 = dupTemp$0;
        var1.resetStyle(0);
    }

    final void setFrameSpritesForState(RgbSprite[] param0, int param1, int param2) {
        int var4_int = 0;
        try {
          var4_int = param1;
          if (this.field_v[var4_int] == null) {
            this.field_v[var4_int] = new WidgetStyleLayer();
          }
          if (param2 < 116) {
            field_t = (String) null;
          }
          this.field_v[param1].field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ch.BA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    StatefulWidgetStyle(StatefulWidgetStyle param0, boolean param1) {
        this();
        try {
          param0.copyStateStylesTo(this, param1, 28905);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ch.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final WidgetStyleLayer createAppearanceForState(byte param0, int param1) {
        if (param0 <= 54) {
          this.field_v = (WidgetStyleLayer[]) null;
        }
        WidgetStyleLayer dupTemp$0 = new WidgetStyleLayer();
        this.field_v[param1] = dupTemp$0;
        return dupTemp$0;
    }

    final void setSharedContentSprite(int param0, RgbSprite param1) {
        int var4 = 0;
        WidgetStyleLayer[] var3 = null;
        WidgetStyleLayer var5 = null;
        int var6 = 0;
        StatefulWidgetStyle var7 = null;
        WidgetStyleLayer[] var8 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var8 = this.field_v;
          var3 = var8;
          if (param0 != -32680) {
            var7 = (StatefulWidgetStyle) null;
            this.copyStateStylesTo((StatefulWidgetStyle) null, false, 11);
          }
          for (var4 = 0; var8.length > var4; var4++) {
            var5 = var8[var4];
            if (var5 != null) {
              var5.field_e = param1;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("ch.CA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public final void paintWidget(boolean param0, int param1, UiWidget param2, int param3, int param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        WidgetStyleLayer var7 = null;
        WidgetStyleLayer var9 = null;
        RgbSprite[] var10 = null;
        InteractiveWidget var11 = null;
        WidgetStyleLayer var12 = null;
        WidgetStyleLayer var13 = null;
        WidgetStyleLayer var14 = null;
        WidgetStyleLayer var15 = null;
        try {
          if (param2 instanceof InteractiveWidget) {
            stackIn_3_0 = (UiWidget) (param2);
          } else {
            stackIn_3_0 = null;
          }
          var11 = (InteractiveWidget) (stackIn_3_0);
          PowerUpPickup.setWidgetRasterClip(param3 + param2.field_m, param2.field_m + (param3 + param2.field_k), (byte) 16, param4 + param2.field_o + param2.field_w, param4 + param2.field_o);
          if (var11 != null) {
            param0 = param0 & var11.field_E;
          }
          var7 = this.field_v[0];
          this.field_x.resetStyle(0);
          var7.applyStyleOverrides(param4, this, true, param3, param2, this.field_x);
          if (var11 != null) {
            if (var11.field_A) {
              var12 = this.field_v[1];
              if (var12 != null) {
                var12.applyStyleOverrides(param4, this, true, param3, param2, this.field_x);
              }
            }
            if (var11.field_n) {
              var13 = this.field_v[3];
              if (var11.field_y != 0 &&
                var13 != null) {
                var13.applyStyleOverrides(param4, this, true, param3, param2, this.field_x);
              } else {
                var9 = this.field_v[2];
                if (var9 != null) {
                  var9.applyStyleOverrides(param4, this, true, param3, param2, this.field_x);
                }
              }
            }
          }
          if (param2.isFocused(true)) {
            var14 = this.field_v[5];
            if (var14 != null) {
              var14.applyStyleOverrides(param4, this, true, param3, param2, this.field_x);
            }
          }
          if (!param0) {
            var15 = this.field_v[4];
            if (var15 != null) {
              var15.applyStyleOverrides(param4, this, true, param3, param2, this.field_x);
            }
          }
          this.field_x.drawWidgetStyleLayer(this, param2, true, param3, param4);
          if (param1 <= 94) {
            var10 = (RgbSprite[]) null;
            this.setFrameSpritesForState((RgbSprite[]) null, -43, 125);
          }
          SocketArchiveNetworkClient.popRasterState((byte) -110);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_31_0 = var6;
          stackIn_31_1 = new StringBuilder().append("ch.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void copyStateStylesTo(StatefulWidgetStyle param0, boolean param1, int param2) {
        int var4_int = 0;
        WidgetStyleLayer dupTemp$0 = null;
        WidgetStyleLayer stackIn_9_0 = null;
        int stackIn_9_1 = 0;
        WidgetStyleLayer stackIn_10_2 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        WidgetStyleLayer var5 = null;
        WidgetStyleLayer var6 = null;
        int var7 = 0;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          super.copyStyleTo(param0, 117);
          if (param2 != 28905) {
            return;
          }
          if (param1) {
            for (var4_int = 0; var4_int < 6; var4_int++) {
              var5 = this.field_v[var4_int];
              if (var5 == null) {
                param0.field_v[var4_int] = null;
              } else {
                var6 = param0.field_v[var4_int];
                stackIn_9_0 = var5;
                stackIn_9_1 = -7;
                if (var6 == null) {
                  dupTemp$0 = new WidgetStyleLayer();
                  param0.field_v[var4_int] = dupTemp$0;
                  stackIn_10_2 = dupTemp$0;
                } else {
                  stackIn_10_2 = var6;
                }
                ((WidgetStyleLayer) (Object) stackIn_9_0).copyStyleTo((byte) stackIn_9_1, stackIn_10_2);
              }
            }
            return;
          }
          ArrayBlockSupport.copyObjectRange(this.field_v, 0, param0.field_v, 0, 6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("ch.DA(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_t = "Suggested names: ";
        field_u = "Type your password again to make sure it's correct";
        field_w = "Select weapon";
    }
}
