/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatefulWidgetTheme extends DefaultTextWidgetRenderer {
    static String[] field_s;
    private SpriteBackedWidgetStyle field_w;
    static int[] field_q;
    static Sprite field_p;
    private SpriteBackedWidgetStyle[] field_t;
    static PcmPlayerService field_r;
    static String field_u;
    static int field_v;

    final void setSharedContentSprite(byte param0, Sprite param1) {
        int var5 = 0;
        SpriteBackedWidgetStyle[] var3 = null;
        int var4 = 0;
        SpriteBackedWidgetStyle var6 = null;
        int var7 = 0;
        SpriteBackedWidgetStyle[] var8 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var7 = SolKnight.field_L ? 1 : 0;
        try {
          var4 = 12 / ((param0 - 14) / 55);
          var8 = this.field_t;
          var3 = var8;
          for (var5 = 0; var8.length > var5; var5++) {
            var6 = var8[var5];
            if (var6 != null) {
              var6.field_k = param1;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("ql.CA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public final void paintWidget(byte param0, int param1, boolean param2, int param3, UiWidget param4) {
        UiWidget stackIn_5_0 = null;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        SpriteBackedWidgetStyle var7 = null;
        SpriteBackedWidgetStyle var9 = null;
        InteractiveWidget var10 = null;
        SpriteBackedWidgetStyle var11 = null;
        SpriteBackedWidgetStyle var12 = null;
        SpriteBackedWidgetStyle var13 = null;
        SpriteBackedWidgetStyle var14 = null;
        try {
          if (param0 < 113) {
            return;
          }
          if (param4 instanceof InteractiveWidget) {
            stackIn_5_0 = (UiWidget) (param4);
          } else {
            stackIn_5_0 = null;
          }
          var10 = (InteractiveWidget) (stackIn_5_0);
          ModalDialog.pushIntersectedRasterClip((byte) 97, param3 + param4.field_m, param1 + param4.field_j, param3 + param4.field_m + param4.field_t, param4.field_x + (param4.field_j + param1));
          if (var10 != null) {
            param2 = param2 & var10.field_B;
          }
          var7 = this.field_t[0];
          this.field_w.resetStyleValues(36);
          var7.applyStyleOverrides(this.field_w, param3, param4, -2147483648, param1, this);
          if (var10 != null) {
            if (var10.field_F) {
              var11 = this.field_t[1];
              if (var11 != null) {
                var11.applyStyleOverrides(this.field_w, param3, param4, -2147483648, param1, this);
              }
            }
            if (var10.field_v) {
              var12 = this.field_t[3];
              if (var10.field_u != 0 &&
                var12 != null) {
                var12.applyStyleOverrides(this.field_w, param3, param4, -2147483648, param1, this);
              } else {
                var9 = this.field_t[2];
                if (var9 != null) {
                  var9.applyStyleOverrides(this.field_w, param3, param4, -2147483648, param1, this);
                }
              }
            }
          }
          if (param4.isFocused(true)) {
            var13 = this.field_t[5];
            if (var13 != null) {
              var13.applyStyleOverrides(this.field_w, param3, param4, -2147483648, param1, this);
            }
          }
          if (!param2) {
            var14 = this.field_t[4];
            if (var14 != null) {
              var14.applyStyleOverrides(this.field_w, param3, param4, -2147483648, param1, this);
            }
          }
          this.field_w.paintWidgetStyle(108, param1, param3, this, param4);
          MidiPcmStream.popRasterState(4096);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_32_0 = var6;
          stackIn_32_1 = new StringBuilder().append("ql.T(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    final SpriteBackedWidgetStyle createStateStyle(byte param0, int param1) {
        if (param0 > -37) {
          return (SpriteBackedWidgetStyle) null;
        }
        SpriteBackedWidgetStyle dupTemp$0 = new SpriteBackedWidgetStyle();
        this.field_t[param1] = dupTemp$0;
        return dupTemp$0;
    }

    private final void copyStatefulStyleTo(StatefulWidgetTheme param0, boolean param1, int param2) {
        int var4_int = 0;
        SpriteBackedWidgetStyle dupTemp$0 = null;
        SpriteBackedWidgetStyle stackIn_8_0 = null;
        SpriteBackedWidgetStyle stackIn_9_1 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        SpriteBackedWidgetStyle var5 = null;
        SpriteBackedWidgetStyle var6 = null;
        int var7 = 0;
        Sprite[] var8 = null;
        var7 = SolKnight.field_L ? 1 : 0;
        try {
          super.copyStyleTo(param0, 6935);
          if (param1) {
            for (var4_int = 0; var4_int < 6; var4_int++) {
              var5 = this.field_t[var4_int];
              if (var5 == null) {
                param0.field_t[var4_int] = null;
              } else {
                var6 = param0.field_t[var4_int];
                stackIn_8_0 = var5;
                if (var6 == null) {
                  dupTemp$0 = new SpriteBackedWidgetStyle();
                  param0.field_t[var4_int] = dupTemp$0;
                  stackIn_9_1 = dupTemp$0;
                } else {
                  stackIn_9_1 = var6;
                }
                ((SpriteBackedWidgetStyle) (Object) stackIn_8_0).copyStyleTo(stackIn_9_1, 2);
              }
            }
          } else {
            ArrayBlockSupport.copyObjectRange(this.field_t, 0, param0.field_t, 0, 6);
          }
          if (param2 != 30089) {
            var8 = (Sprite[]) null;
            this.setSharedFrameSprites((byte) 62, (Sprite[]) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("ql.W(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void setSharedFrameSprites(byte param0, Sprite[] param1) {
        int var5 = 0;
        SpriteBackedWidgetStyle[] var3 = null;
        int var4 = 0;
        SpriteBackedWidgetStyle var6 = null;
        int var7 = 0;
        SpriteBackedWidgetStyle[] var8 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var7 = SolKnight.field_L ? 1 : 0;
        try {
          var8 = this.field_t;
          var3 = var8;
          var4 = -51 % ((param0 + 26) / 48);
          for (var5 = 0; var8.length > var5; var5++) {
            var6 = var8[var5];
            if (var6 != null) {
              var6.field_j = param1;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("ql.BA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_r = null;
        field_q = null;
        field_p = null;
        if (param0 != 1) {
          return;
        }
        field_s = null;
        field_u = null;
    }

    public StatefulWidgetTheme() {
        this.field_t = new SpriteBackedWidgetStyle[6];
        this.field_w = new SpriteBackedWidgetStyle();
        SpriteBackedWidgetStyle dupTemp$0 = new SpriteBackedWidgetStyle();
        this.field_t[0] = dupTemp$0;
        SpriteBackedWidgetStyle var1 = dupTemp$0;
        var1.resetStyleValues(36);
    }

    final static void showAccountProgressDialog(int param0) {
        AccountControlsAndOrbCoinResources.field_b.closeAllDialogs(1);
        if (EmailValidationError.field_b == null) {
          EmailValidationError.field_b = new ProgressDialog(AccountControlsAndOrbCoinResources.field_b, WeightedObjectCache.field_a);
        }
        AccountControlsAndOrbCoinResources.field_b.showDialog(EmailValidationError.field_b, -120);
        if (param0 != 18962) {
          field_p = (Sprite) null;
        }
    }

    final void setStateFrameSprites(byte param0, int param1, Sprite[] param2) {
        int var4_int = 0;
        if (param0 != -60) {
          return;
        }
        try {
          var4_int = param1;
          if (null == this.field_t[var4_int]) {
            this.field_t[var4_int] = new SpriteBackedWidgetStyle();
          }
          this.field_t[param1].field_j = param2;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ql.DA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    StatefulWidgetTheme(StatefulWidgetTheme param0, boolean param1) {
        this();
        try {
          param0.copyStatefulStyleTo(this, param1, 30089);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ql.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_s = new String[]{"Exciting new weapons", "Fullscreen mode", "No adverts"};
        field_q = new int[4];
        field_u = "Enter the name you'd prefer. This is the name displayed to other players.";
        field_v = -1;
    }
}
