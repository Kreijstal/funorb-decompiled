/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatefulWidgetPainter extends DefaultTextWidgetRenderer {
    private WidgetStyleLayer[] field_s;
    static int field_t;
    static String field_q;
    private WidgetStyleLayer field_r;

    private final void copyStateStylesTo(boolean param0, StatefulWidgetPainter param1, byte param2) {
        int var4_int = 0;
        WidgetStyleLayer dupTemp$0 = null;
        WidgetStyleLayer stackIn_10_0 = null;
        WidgetStyleLayer stackIn_11_1 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        WidgetStyleLayer var5 = null;
        WidgetStyleLayer var6 = null;
        int var7 = 0;
        var7 = fleas.field_A ? 1 : 0;
        try {
          super.copyStyleTo(2, param1);
          if (param2 != 70) {
            return;
          }
          if (param0) {
            for (var4_int = 0; 6 > var4_int; var4_int++) {
              var5 = this.field_s[var4_int];
              if (var5 == null) {
                param1.field_s[var4_int] = null;
              } else {
                var6 = param1.field_s[var4_int];
                stackIn_10_0 = var5;
                if (var6 == null) {
                  dupTemp$0 = new WidgetStyleLayer();
                  param1.field_s[var4_int] = dupTemp$0;
                  stackIn_11_1 = dupTemp$0;
                } else {
                  stackIn_11_1 = var6;
                }
                ((WidgetStyleLayer) (Object) stackIn_10_0).copyStyleTo(stackIn_11_1, 33);
              }
            }
            return;
          }
          ArrayBlockSupport.copyObjectRange(this.field_s, 0, param1.field_s, 0, 6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("hb.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
        }
    }

    public final void paintWidget(int param0, int param1, boolean param2, UiComponent param3, int param4) {
        UiComponent stackIn_3_0 = null;
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        WidgetStyleLayer var7 = null;
        WidgetStyleLayer var9 = null;
        InteractiveWidget var10 = null;
        WidgetStyleLayer var11 = null;
        WidgetStyleLayer var12 = null;
        WidgetStyleLayer var13 = null;
        WidgetStyleLayer var14 = null;
        try {
          if (param3 instanceof InteractiveWidget) {
            stackIn_3_0 = (UiComponent) (param3);
          } else {
            stackIn_3_0 = null;
          }
          var10 = (InteractiveWidget) (stackIn_3_0);
          TextHotspotBounds.saveRasterStateAndIntersectClip((byte) -52, param1 + (param3.field_y + param3.field_u), param3.field_y + param1, param4 + (param3.field_z + param3.field_j), param4 + param3.field_z);
          if (var10 != null) {
            param2 = param2 & var10.field_D;
          }
          if (param0 > -36) {
            this.createStateStyle(3, 55);
          }
          var7 = this.field_s[0];
          this.field_r.resetStyle(0);
          var7.applyStyleOverrides(this.field_r, param4, param3, this, param1, -2);
          if (var10 != null) {
            if (var10.field_G) {
              var11 = this.field_s[1];
              if (var11 != null) {
                var11.applyStyleOverrides(this.field_r, param4, param3, this, param1, -2);
              }
            }
            if (var10.field_x) {
              var12 = this.field_s[3];
              if (0 != var10.field_v &&
                var12 != null) {
                var12.applyStyleOverrides(this.field_r, param4, param3, this, param1, -2);
              } else {
                var9 = this.field_s[2];
                if (var9 != null) {
                  var9.applyStyleOverrides(this.field_r, param4, param3, this, param1, -2);
                }
              }
            }
          }
          if (param3.isFocused(1)) {
            var13 = this.field_s[5];
            if (var13 != null) {
              var13.applyStyleOverrides(this.field_r, param4, param3, this, param1, -2);
            }
          }
          if (!param2) {
            var14 = this.field_s[4];
            if (var14 != null) {
              var14.applyStyleOverrides(this.field_r, param4, param3, this, param1, -2);
            }
          }
          this.field_r.drawWidgetAppearance(this, param3, 0, param4, param1);
          AwardListRequest.restoreSavedRasterState(-85);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_33_0 = var6;
          stackIn_33_1 = new StringBuilder().append("hb.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param4).append(')').toString());
        }
    }

    final void setFrameSpritesForState(RgbSprite[] param0, int param1, int param2) {
        int var4_int = 0;
        try {
          if (param1 > -27) {
            field_t = -122;
          }
          var4_int = param2;
          if (this.field_s[var4_int] == null) {
            this.field_s[var4_int] = new WidgetStyleLayer();
          }
          this.field_s[param2].field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "hb.M(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public StatefulWidgetPainter() {
        this.field_s = new WidgetStyleLayer[6];
        this.field_r = new WidgetStyleLayer();
        WidgetStyleLayer dupTemp$0 = new WidgetStyleLayer();
        this.field_s[0] = dupTemp$0;
        WidgetStyleLayer var1 = dupTemp$0;
        var1.resetStyle(0);
    }

    final WidgetStyleLayer createStateStyle(int param0, int param1) {
        if (param1 != -17562) {
          return (WidgetStyleLayer) null;
        }
        WidgetStyleLayer dupTemp$0 = new WidgetStyleLayer();
        this.field_s[param0] = dupTemp$0;
        return dupTemp$0;
    }

    StatefulWidgetPainter(StatefulWidgetPainter param0, boolean param1) {
        this();
        try {
          param0.copyStateStylesTo(param1, this, (byte) 70);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "hb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void setContentSpriteForStates(RgbSprite param0, int param1) {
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
        var6 = fleas.field_A ? 1 : 0;
        try {
          var7 = this.field_s;
          var3 = var7;
          for (var4 = param1; var4 < var7.length; var4++) {
            var5 = var7[var4];
            if (var5 != null) {
              var5.field_c = param0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("hb.P(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_q = null;
        int var1 = -65 / ((param0 + 36) / 56);
    }

    final void setFrameSpritesForAllStates(byte param0, RgbSprite[] param1) {
        int var4 = 0;
        WidgetStyleLayer[] var3 = null;
        WidgetStyleLayer var5 = null;
        int var6 = 0;
        WidgetStyleLayer[] var7 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = fleas.field_A ? 1 : 0;
        try {
          var7 = this.field_s;
          var3 = var7;
          for (var4 = 0; var4 < var7.length; var4++) {
            var5 = var7[var4];
            if (var5 != null) {
              var5.field_g = param1;
            }
          }
          if (param0 != 61) {
            this.createStateStyle(77, -61);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("hb.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static {
        field_q = "From only <%0>/month";
    }
}
