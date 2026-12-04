/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetStyle extends DefaultWidgetRenderer {
    private WidgetRenderStyle[] field_u;
    private WidgetRenderStyle field_y;
    static int[] field_x;
    static IntrusiveDeque field_t;
    static UiComponent field_v;
    static Sprite[] field_w;

    WidgetStyle(WidgetStyle param0, boolean param1) {
        this();
        try {
          param0.copyStylesTo(this, (byte) 110, param1);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void setStateNineSliceSprites(int param0, int param1, Sprite[] param2) {
        int var4_int = 0;
        try {
          var4_int = param0;
          if (param1 <= 62) {
            field_t = (IntrusiveDeque) null;
          }
          if (null == this.field_u[var4_int]) {
            this.field_u[var4_int] = new WidgetRenderStyle();
          }
          this.field_u[param0].field_c = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wd.GA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public final void paintWidget(int param0, UiWidget param1, int param2, int param3, boolean param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        WidgetRenderStyle var7 = null;
        WidgetRenderStyle var9 = null;
        InteractiveWidget var10 = null;
        WidgetRenderStyle var11 = null;
        WidgetRenderStyle var12 = null;
        WidgetRenderStyle var13 = null;
        WidgetRenderStyle var14 = null;
        try {
          if (!(param1 instanceof InteractiveWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param1);
          }
          var10 = (InteractiveWidget) (stackIn_3_0);
          DirectionalCreatureParticleTrail.pushAndIntersectRasterClip(param0 + param1.x + param1.width, (byte) 110, param3 + param1.y, param0 + param1.x, param1.height + param3 + param1.y);
          if (var10 != null) {
            param4 = param4 & var10.field_z;
          }
          var7 = this.field_u[0];
          if (param2 != 32679) {
            return;
          }
          this.field_y.resetStyle(11);
          var7.applyStyleTo(this, param0, param1, (byte) -105, this.field_y, param3);
          if (var10 != null) {
            if (var10.field_B) {
              var11 = this.field_u[1];
              if (var11 != null) {
                var11.applyStyleTo(this, param0, param1, (byte) -58, this.field_y, param3);
              }
            }
            if (var10.mouseOver) {
              var12 = this.field_u[3];
              if (var10.field_u != 0 &&
                var12 != null) {
                var12.applyStyleTo(this, param0, param1, (byte) -60, this.field_y, param3);
              } else {
                var9 = this.field_u[2];
                if (var9 != null) {
                  var9.applyStyleTo(this, param0, param1, (byte) -58, this.field_y, param3);
                }
              }
            }
          }
          if (param1.isFocused(1023)) {
            var13 = this.field_u[5];
            if (var13 != null) {
              var13.applyStyleTo(this, param0, param1, (byte) -124, this.field_y, param3);
            }
          }
          if (!param4) {
            var14 = this.field_u[4];
            if (var14 != null) {
              var14.applyStyleTo(this, param0, param1, (byte) 74, this.field_y, param3);
            }
          }
          this.field_y.drawStyledWidget(param3, this, param1, param2 - 32752, param0);
          StartupArchiveState.restoreRasterState(83);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_30_0 = var6;
          stackIn_30_1 = new StringBuilder().append("wd.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final WidgetRenderStyle createStateStyle(int param0, byte param1) {
        if (param1 != 78) {
          java.awt.Canvas var4 = (java.awt.Canvas) null;
          WidgetStyle.detachCanvasInputListeners((byte) -9, (java.awt.Canvas) null);
        }
        WidgetRenderStyle dupTemp$0 = new WidgetRenderStyle();
        this.field_u[param0] = dupTemp$0;
        return dupTemp$0;
    }

    public static void clearWidgetStyleSharedAssets(int param0) {
        field_w = null;
        field_x = null;
        field_v = null;
        field_t = null;
        if (param0 != 1) {
          java.math.BigInteger var2 = (java.math.BigInteger) null;
          WidgetStyle.writeEncryptedAccountRequest((java.math.BigInteger) null, (byte) 93, (PacketBuffer) null, (PacketBuffer) null, (java.math.BigInteger) null);
        }
    }

    private final void copyStylesTo(WidgetStyle param0, byte param1, boolean param2) {
        int var5 = 0;
        WidgetRenderStyle dupTemp$0 = null;
        WidgetRenderStyle stackIn_7_0 = null;
        int stackIn_7_1 = 0;
        WidgetRenderStyle stackIn_8_2 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        WidgetRenderStyle var6 = null;
        WidgetRenderStyle var7 = null;
        int var8 = 0;
        var8 = BachelorFridge.field_y;
        try {
          var4_int = 99 / ((param1 - 76) / 34);
          super.copyStyleTo(-85, param0);
          if (param2) {
            for (var5 = 0; var5 < 6; var5++) {
              var6 = this.field_u[var5];
              if (var6 == null) {
                param0.field_u[var5] = null;
              } else {
                var7 = param0.field_u[var5];
                stackIn_7_0 = var6;
                stackIn_7_1 = 8;
                if (var7 == null) {
                  dupTemp$0 = new WidgetRenderStyle();
                  param0.field_u[var5] = dupTemp$0;
                  stackIn_8_2 = dupTemp$0;
                } else {
                  stackIn_8_2 = var7;
                }
                ((WidgetRenderStyle) (Object) stackIn_7_0).copyStyleTo(stackIn_7_1, stackIn_8_2);
              }
            }
            return;
          }
          ArrayOperations.copy(this.field_u, 0, param0.field_u, 0, 6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("wd.DA(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void setSpriteForAllStates(Sprite param0, int param1) {
        int var4 = 0;
        WidgetRenderStyle[] var3 = null;
        WidgetRenderStyle var5 = null;
        int var6 = 0;
        WidgetRenderStyle[] var7 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = BachelorFridge.field_y;
        try {
          if (param1 >= -73) {
            field_t = (IntrusiveDeque) null;
          }
          var7 = this.field_u;
          var3 = var7;
          for (var4 = 0; var4 < var7.length; var4++) {
            var5 = var7[var4];
            if (var5 != null) {
              var5.field_g = param0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("wd.D(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    public WidgetStyle() {
        this.field_u = new WidgetRenderStyle[6];
        this.field_y = new WidgetRenderStyle();
        WidgetRenderStyle dupTemp$0 = new WidgetRenderStyle();
        this.field_u[0] = dupTemp$0;
        WidgetRenderStyle var1 = dupTemp$0;
        var1.resetStyle(11);
    }

    final static void writeEncryptedAccountRequest(java.math.BigInteger param0, byte param1, PacketBuffer param2, PacketBuffer param3, java.math.BigInteger param4) {
        try {
          EmbossOperator.writeEncryptedAccountPayload((byte) -68, 0, param0, param4, param2, param3.payload, param3.position);
          if (param1 >= -50) {
            WidgetStyle.clearWidgetStyleSharedAssets(36);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wd.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final void setNineSliceSpritesForAllStates(byte param0, Sprite[] param1) {
        int var4 = 0;
        WidgetRenderStyle[] var3 = null;
        WidgetRenderStyle var5 = null;
        int var6 = 0;
        java.awt.Canvas var7 = null;
        WidgetRenderStyle[] var8 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = BachelorFridge.field_y;
        try {
          var8 = this.field_u;
          var3 = var8;
          for (var4 = 0; var4 < var8.length; var4++) {
            var5 = var8[var4];
            if (var5 != null) {
              var5.field_c = param1;
            }
          }
          if (param0 != 95) {
            var7 = (java.awt.Canvas) null;
            WidgetStyle.detachCanvasInputListeners((byte) -81, (java.awt.Canvas) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("wd.CA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static void detachCanvasInputListeners(byte param0, java.awt.Canvas param1) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          AlphaWidgetContainer.detachKeyboardListeners((byte) -67, (java.awt.Component) ((Object) param1));
          DisplayNameSelectionPanel.detachMouseListeners(-99, (java.awt.Component) ((Object) param1));
          if (param0 != 70) {
            field_w = (Sprite[]) null;
          }
          if (ByteArrayPoolSupport.field_c != null) {
            ByteArrayPoolSupport.field_c.detach((java.awt.Component) ((Object) param1), true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("wd.FA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    static {
        field_x = new int[128];
        field_t = new IntrusiveDeque();
    }
}
