/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatefulWidgetRenderer extends DefaultTextWidgetRenderer {
    static IntrusiveDeque field_t;
    private WidgetAppearance[] field_w;
    static String field_z;
    private WidgetAppearance field_y;
    static IntrusiveDeque field_v;
    static Sprite field_x;
    static int field_u;
    static String field_s;

    final void setContentSpriteForAllStates(byte param0, Sprite param1) {
        int var4 = 0;
        WidgetAppearance[] var3 = null;
        WidgetAppearance var5 = null;
        int var6 = 0;
        StatefulWidgetRenderer var7 = null;
        WidgetAppearance[] var8 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = MinerDisturbance.field_ab;
        try {
          var8 = this.field_w;
          var3 = var8;
          if (param0 <= 67) {
            var7 = (StatefulWidgetRenderer) null;
            this.copyRendererStylesTo(false, (byte) -94, (StatefulWidgetRenderer) null);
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
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("on.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final void copyRendererStylesTo(boolean param0, byte param1, StatefulWidgetRenderer param2) {
        int var4_int = 0;
        WidgetAppearance dupTemp$0 = null;
        WidgetAppearance stackIn_10_0 = null;
        WidgetAppearance stackIn_11_1 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        WidgetAppearance var5 = null;
        WidgetAppearance var6 = null;
        int var7 = 0;
        WidgetAppearance var6Lifetime1;
        WidgetAppearance var6Lifetime2;
        var7 = MinerDisturbance.field_ab;
        try {
          super.copyStyleTo(-3, param2);
          if (param1 != 36) {
            return;
          }
          if (!param0) {
            ArrayBlockSupport.copyObjectRange(this.field_w, 0, param2.field_w, 0, 6);
            return;
          }
          for (var4_int = 0; var4_int < 6; var4_int++) {
            var5 = this.field_w[var4_int];
            var6 = var5;
            var6Lifetime1 = var5;
            if (var5 != null) {
              var6Lifetime2 = param2.field_w[var4_int];
              stackIn_10_0 = var5;
              if (var6Lifetime2 != null) {
                stackIn_11_1 = var6Lifetime2;
              } else {
                dupTemp$0 = new WidgetAppearance();
                param2.field_w[var4_int] = dupTemp$0;
                stackIn_11_1 = dupTemp$0;
              }
              ((WidgetAppearance) (Object) stackIn_10_0).copyAppearanceTo(stackIn_11_1, (byte) -123);
            } else {
              param2.field_w[var4_int] = null;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_18_0 = var4;
          stackIn_18_1 = new StringBuilder().append("on.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public StatefulWidgetRenderer() {
        this.field_w = new WidgetAppearance[6];
        this.field_y = new WidgetAppearance();
        WidgetAppearance dupTemp$0 = new WidgetAppearance();
        this.field_w[0] = dupTemp$0;
        WidgetAppearance var1 = dupTemp$0;
        var1.resetAppearance(-1);
    }

    public final void paintWidget(int param0, int param1, UiWidget param2, int param3, boolean param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        WidgetAppearance var7 = null;
        WidgetAppearance var9 = null;
        InteractiveWidget var10 = null;
        WidgetAppearance var11 = null;
        WidgetAppearance var12 = null;
        WidgetAppearance var13 = null;
        WidgetAppearance var14 = null;
        try {
          if (!(param2 instanceof InteractiveWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param2);
          }
          var10 = (InteractiveWidget) (stackIn_3_0);
          ResizableModalDialog.pushIntersectedRasterClip(param2.field_t + param3, param2.field_u + param1, (byte) 8, param2.field_u + param1 + param2.field_v, param3 + param2.field_t + param2.field_q);
          if (param0 != 12088) {
            this.field_y = (WidgetAppearance) null;
          }
          if (var10 != null) {
            param4 = param4 & var10.field_E;
          }
          var7 = this.field_w[0];
          this.field_y.resetAppearance(-1);
          var7.applyAppearanceOverrides(param0 ^ 6185, param2, this, this.field_y, param3, param1);
          if (var10 != null) {
            if (var10.field_H) {
              var11 = this.field_w[1];
              if (var11 != null) {
                var11.applyAppearanceOverrides(14097, param2, this, this.field_y, param3, param1);
              }
            }
            if (var10.field_x) {
              var12 = this.field_w[3];
              if (var10.field_w != 0 &&
                var12 != null) {
                var12.applyAppearanceOverrides(14097, param2, this, this.field_y, param3, param1);
              } else {
                var9 = this.field_w[2];
                if (var9 != null) {
                  var9.applyAppearanceOverrides(14097, param2, this, this.field_y, param3, param1);
                }
              }
            }
          }
          if (param2.isFocused(param0 - 12188)) {
            var13 = this.field_w[5];
            if (var13 != null) {
              var13.applyAppearanceOverrides(14097, param2, this, this.field_y, param3, param1);
            }
          }
          if (!param4) {
            var14 = this.field_w[4];
            if (var14 != null) {
              var14.applyAppearanceOverrides(param0 + 2009, param2, this, this.field_y, param3, param1);
            }
          }
          this.field_y.drawWidgetAppearance(param1, param2, this, param3, 100);
          PlaceEffluviumOreEditorTool.popRasterTarget(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_33_0 = var6;
          stackIn_33_1 = new StringBuilder().append("on.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void setFrameSpritesForState(int param0, Sprite[] param1, byte param2) {
        int var4_int = 0;
        try {
          var4_int = param0;
          if (this.field_w[var4_int] == null) {
            this.field_w[var4_int] = new WidgetAppearance();
          }
          if (param2 != 24) {
            field_z = (String) null;
          }
          this.field_w[param0].field_d = param1;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "on.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void setFrameSpritesForAllStates(Sprite[] param0, boolean param1) {
        int var4 = 0;
        WidgetAppearance[] var3 = null;
        WidgetAppearance var5 = null;
        int var6 = 0;
        WidgetAppearance[] var7 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = MinerDisturbance.field_ab;
        try {
          if (!param1) {
            field_x = (Sprite) null;
          }
          var7 = this.field_w;
          var3 = var7;
          for (var4 = 0; var7.length > var4; var4++) {
            var5 = var7[var4];
            if (var5 != null) {
              var5.field_d = param0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("on.D(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_z = null;
        field_t = null;
        field_x = null;
        field_v = null;
        field_s = null;
        if (param0 >= -49) {
          field_v = (IntrusiveDeque) null;
        }
    }

    final WidgetAppearance createStateAppearance(byte param0, int param1) {
        WidgetAppearance dupTemp$0 = null;
        if (param0 < -96) {
          dupTemp$0 = new WidgetAppearance();
          this.field_w[param1] = dupTemp$0;
          return dupTemp$0;
        }
        StatefulWidgetRenderer.clearDeclaredStaticReferences(-8);
        WidgetAppearance dupTemp$1 = new WidgetAppearance();
        this.field_w[param1] = dupTemp$1;
        return dupTemp$1;
    }

    StatefulWidgetRenderer(StatefulWidgetRenderer param0, boolean param1) {
        this();
        try {
          param0.copyRendererStylesTo(param1, (byte) 36, this);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "on.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_t = new IntrusiveDeque();
        field_z = "Become a member to get this expansion and...";
        field_v = new IntrusiveDeque();
        field_s = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled, or try a different resolution.";
    }
}
