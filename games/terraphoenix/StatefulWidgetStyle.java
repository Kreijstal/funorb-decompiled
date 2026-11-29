/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatefulWidgetStyle extends DefaultTextWidgetRenderer {
    static LoginMethodCode field_s;
    private WidgetStyleLayer field_v;
    private WidgetStyleLayer[] field_A;
    static int[] field_B;
    static String field_z;
    static String field_u;
    static boolean field_x;
    static Sprite field_y;
    static Sprite[] field_w;
    static boolean field_t;

    public final void paintWidget(int param0, UiWidget param1, int param2, int param3, boolean param4) {
        UiWidget stackIn_5_0 = null;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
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
          if (param3 != -24381) {
            field_t = false;
          }
          if (param1 instanceof InteractiveWidget) {
            stackIn_5_0 = (UiWidget) (param1);
          } else {
            stackIn_5_0 = null;
          }
          var10 = (InteractiveWidget) (stackIn_5_0);
          TextFieldValidator.pushIntersectedRasterClip(param1.width + param1.x + param2, param0 + param1.y, 16105, param1.height + param1.y + param0, param1.x + param2);
          if (var10 != null) {
            param4 = param4 & var10.field_A;
          }
          var7 = this.field_A[0];
          this.field_v.resetStyleLayer(param3 ^ -24369);
          var7.applyWidgetStyleOverrides(param1, this.field_v, this, param0, (byte) -127, param2);
          if (var10 != null) {
            if (var10.field_C) {
              var11 = this.field_A[1];
              if (var11 != null) {
                var11.applyWidgetStyleOverrides(param1, this.field_v, this, param0, (byte) -128, param2);
              }
            }
            if (var10.field_s) {
              var12 = this.field_A[3];
              if (var10.field_j != 0 &&
                var12 != null) {
                var12.applyWidgetStyleOverrides(param1, this.field_v, this, param0, (byte) -126, param2);
              } else {
                var9 = this.field_A[2];
                if (var9 != null) {
                  var9.applyWidgetStyleOverrides(param1, this.field_v, this, param0, (byte) -126, param2);
                }
              }
            }
          }
          if (param1.isFocused(-111)) {
            var13 = this.field_A[5];
            if (var13 != null) {
              var13.applyWidgetStyleOverrides(param1, this.field_v, this, param0, (byte) -127, param2);
            }
          }
          if (!param4) {
            var14 = this.field_A[4];
            if (var14 != null) {
              var14.applyWidgetStyleOverrides(param1, this.field_v, this, param0, (byte) -127, param2);
            }
          }
          this.field_v.drawWidgetStyleLayer(param0, param1, param2, 1, this);
          MessageKeys.popRasterState(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_32_0 = var6;
          stackIn_32_1 = new StringBuilder().append("hf.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    StatefulWidgetStyle(StatefulWidgetStyle param0, boolean param1) {
        this();
        try {
          param0.copyWidgetStateStylesTo(param1, this, (byte) -126);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "hf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void setStateFrameSprites(int param0, int param1, Sprite[] param2) {
        int var4_int = 0;
        if (param0 != -26108) {
          return;
        }
        try {
          var4_int = param1;
          if (this.field_A[var4_int] == null) {
            this.field_A[var4_int] = new WidgetStyleLayer();
          }
          this.field_A[param1].field_b = param2;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "hf.DA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static AchievementProgressRequest queueAchievementProgressRequest(int param0, byte param1) {
        AchievementProgressRequest var2 = new AchievementProgressRequest();
        FrameTimer.field_g.addFirst(var2, -16611);
        InteractiveWidget.writeAchievementProgressRequest(param0, (byte) 126);
        int var3 = 116 % ((param1 + 59) / 35);
        return var2;
    }

    final void setSharedContentSprite(int param0, Sprite param1) {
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
        var6 = Terraphoenix.field_V;
        try {
          var7 = this.field_A;
          var3 = var7;
          for (var4 = param0; var7.length > var4; var4++) {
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
          stackIn_9_1 = new StringBuilder().append("hf.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static String getDisplayNameValidationError(CharSequence param0, byte param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -11) {
            var3 = (CharSequence) null;
            StatefulWidgetStyle.getDisplayNameValidationError((CharSequence) null, (byte) 93);
          }
          stackIn_3_0 = InputValidationStatus.getDisplayNameCharacterError(param0, (byte) -14, false);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("hf.GA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public StatefulWidgetStyle() {
        this.field_A = new WidgetStyleLayer[6];
        this.field_v = new WidgetStyleLayer();
        WidgetStyleLayer dupTemp$0 = new WidgetStyleLayer();
        this.field_A[0] = dupTemp$0;
        WidgetStyleLayer var1 = dupTemp$0;
        var1.resetStyleLayer(15);
    }

    public static void clearStaticReferences(byte param0) {
        field_z = null;
        field_u = null;
        field_s = null;
        field_w = null;
        field_y = null;
        field_B = null;
        int var1 = 40 / ((-66 - param0) / 44);
    }

    final void setSharedFrameSprites(Sprite[] param0, byte param1) {
        int var4 = 0;
        WidgetStyleLayer[] var3 = null;
        int var5 = 0;
        WidgetStyleLayer var6 = null;
        int var7 = 0;
        WidgetStyleLayer[] var8 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var7 = Terraphoenix.field_V;
        try {
          var8 = this.field_A;
          var3 = var8;
          var5 = -100 % ((param1 - 63) / 62);
          for (var4 = 0; var8.length > var4; var4++) {
            var6 = var8[var4];
            if (var6 != null) {
              var6.field_b = param0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("hf.FA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void copyWidgetStateStylesTo(boolean param0, StatefulWidgetStyle param1, byte param2) {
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
        WidgetStyleLayer var6Lifetime1;
        WidgetStyleLayer var6Lifetime2;
        var7 = Terraphoenix.field_V;
        try {
          super.copyStyleTo(param1, -111);
          if (param0) {
            for (var4_int = 0; var4_int < 6; var4_int++) {
              var5 = this.field_A[var4_int];
              var6 = var5;
              var6Lifetime1 = var5;
              if (var5 != null) {
                var6Lifetime2 = param1.field_A[var4_int];
                stackIn_9_0 = var5;
                stackIn_9_1 = -46;
                if (var6Lifetime2 != null) {
                  stackIn_10_2 = var6Lifetime2;
                } else {
                  dupTemp$0 = new WidgetStyleLayer();
                  param1.field_A[var4_int] = dupTemp$0;
                  stackIn_10_2 = dupTemp$0;
                }
                ((WidgetStyleLayer) (Object) stackIn_9_0).copyStyleLayerTo(stackIn_9_1, stackIn_10_2);
              } else {
                param1.field_A[var4_int] = null;
              }
            }
          } else {
            ArrayBlockSupport.copyObjectRange(this.field_A, 0, param1.field_A, 0, 6);
          }
          if (param2 > -113) {
            this.field_A = (WidgetStyleLayer[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("hf.CA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
        }
    }

    final WidgetStyleLayer createStateStyleLayer(int param0, int param1) {
        if (param1 != 3) {
          StatefulWidgetStyle.clearStaticReferences((byte) -125);
        }
        WidgetStyleLayer dupTemp$0 = new WidgetStyleLayer();
        this.field_A[param0] = dupTemp$0;
        return dupTemp$0;
    }

    static {
        field_s = new LoginMethodCode(2);
        field_u = "Reload game";
        field_t = true;
        field_z = "Not yet achieved";
    }
}
