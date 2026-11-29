/*
 * Decompiled by CFR-JS 0.4.0.
 */
class RichTextWidget extends InteractiveWidget {
    private String[] field_G;
    private IntrusiveDeque field_H;
    static int field_F;
    private TextHotspotBounds field_K;
    static LoginCredentialKind field_J;
    static String field_I;

    String getTooltipText(int param0) {
        if (this.field_K == null) {
          return null;
        }
        if (this.field_G == null) {
          return null;
        }
        if (param0 != 3690) {
          UiWidget var3 = (UiWidget) null;
          this.takeFocus(86, (UiWidget) null);
        }
        if (this.field_K.field_l >= this.field_G.length) {
          return null;
        }
        return this.field_G[this.field_K.field_l];
    }

    final void setTextBounds(int param0, byte param1, int param2, int param3) {
        this.setBounds(param0, param2, param3, ((TextWidgetRenderer) ((Object) this.field_u)).getPreferredHeight((UiWidget) (this), 28361), 23987);
        if (param1 != -11) {
          CharSequence var6 = (CharSequence) null;
          RichTextWidget.canParseDecimalInt((byte) -126, (CharSequence) null);
        }
    }

    private final TextHotspotBounds findHotspotAt(int param0, int param1, int param2) {
        TextHotspotBounds var5 = null;
        int var6 = stellarshard.field_B;
        TextHotspotBounds var4 = (TextHotspotBounds) (this.field_H.beginForward(-127));
        while (var4 != null) {
          var5 = var4;
          while (var5 != null) {
            if (var5.field_s <= param0 &&
              (var5.field_r <= param2 && var5.field_n + var5.field_s > param0) &&
              !(param2 > var5.field_o + var5.field_r)) {
              return var4;
            }
            var5 = var5.field_p;
          }
          var4 = (TextHotspotBounds) (this.field_H.nextForward((byte) -76));
        }
        if (param1 < -122) {
          return null;
        }
        return (TextHotspotBounds) null;
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        if (param3 < 39) {
          this.drawWidget(125, (byte) -86, 89, 28);
        }
        super.activateFromInput(param0, param1, param2, 84);
        int var5 = param1 - this.field_w;
        int var6 = param0 - this.field_k;
        TextHotspotBounds var7 = this.findHotspotAt(var5, -124, var6);
        if (var7 != null &&
          this.field_v != null) {
          ((TextHotspotListener) ((Object) this.field_v)).onTextHotspotActivated(var7.field_l, -2, this, param2);
        }
    }

    final static boolean canParseDecimalInt(byte param0, CharSequence param1) {
        RuntimeException var2 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 19) {
            stackIn_4_0 = LoginHandshakeStage.canParseIntInRadix(-123, true, 10, param1);
            return stackIn_4_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("rg.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void resetFrameTimingHistory(int param0) {
        int var1_int = 0;
        int var2 = stellarshard.field_B;
        int var1_intLifetime1;
        NetworkGameClient.field_u.resetTiming((byte) -115);
        if (param0 != -33) {
          return;
        }
        try {
          for (var1_int = 0; 32 > var1_int; var1_int++) {
            TextFieldRenderer.field_t[var1_int] = 0L;
          }
          for (var1_intLifetime1 = 0; var1_intLifetime1 < 32; var1_intLifetime1++) {
            FrameTimingHistory.field_c[var1_intLifetime1] = 0L;
          }
          GrowableIntArray.field_c = 0;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "rg.I(" + param0 + ')');
        }
    }

    final void setHotspotTooltip(String param0, int param1, int param2) {
        int var5 = 0;
        RuntimeException runtimeException = null;
        String[] var4 = null;
        int var6 = 0;
        String[] var7 = null;
        String[] var8 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = stellarshard.field_B;
        try {
          if (null == this.field_G ||
            param1 >= this.field_G.length) {
            var7 = new String[1 + param1];
            var8 = var7;
            var4 = var8;
            if (this.field_G != null) {
              for (var5 = 0; this.field_G.length > var5; var5++) {
                var7[var5] = this.field_G[var5];
              }
            }
            this.field_G = var8;
          }
          if (param2 != 1) {
            return;
          }
          this.field_G[param1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_15_0 = runtimeException;
          stackIn_15_1 = new StringBuilder().append("rg.K(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -2147483648) {
            this.setTextBounds(-88, (byte) -84, -22, 108);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("rg.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    RichTextWidget(String param0, WidgetRenderer param1) {
        super(param0, (WidgetEventListener) null);
        this.field_K = null;
        try {
          this.field_u = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "rg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.rebuildHotspotBounds((byte) 66);
    }

    void drawWidget(int param0, byte param1, int param2, int param3) {
        int var7 = 0;
        int var8 = 0;
        super.drawWidget(param0, param1, param2, param3);
        if (param0 != 0) {
          return;
        }
        TextWidgetRenderer var9 = (TextWidgetRenderer) ((Object) this.field_u);
        TextHotspotBounds var6 = this.field_K;
        if (var6 == null) {
        } else {
          var7 = var9.getTextOriginX(param1 ^ -57, (UiWidget) (this), param3);
          var8 = var9.getTextOriginY((byte) -2, (UiWidget) (this), param2);
          do {
            ProxySocketConnectorFactory.drawClippedDottedRectangle(-2 + var7 + var6.field_s, (byte) 105, var6.field_n + 2, 2 + var6.field_o, -2 + (var8 + var6.field_r));
            var6 = var6.field_p;
          } while (var6 != null);
        }
    }

    final void rebuildHotspotBounds(byte param0) {
        int var12 = 0;
        int stackIn_7_0 = 0;
        int stackIn_12_0 = 0;
        int var2;
        TextWidgetRenderer var3;
        TextLayout var4;
        int var5;
        int var6;
        String var7;
        int var8;
        int var9;
        int var10;
        Object var11;
        TextLineMetrics var13;
        int var14;
        int var15;
        TextHotspotBounds var16;
        int var17;
        int var8Lifetime1;
        var17 = stellarshard.field_B;
        this.field_H = new IntrusiveDeque();
        var2 = 0;
        var3 = (TextWidgetRenderer) ((Object) this.field_u);
        var5 = -101 / ((param0 + 30) / 33);
        var4 = var3.getTextLayout((UiWidget) (this), (byte) 94);
        while (true) {
          var6 = this.field_m.indexOf("<hotspot=", var2);
          if (var6 == -1) {
            return;
          }
          var8 = this.field_m.indexOf(">", var6);
          var7 = this.field_m.substring(var6 + 9, var8);
          var8Lifetime1 = Integer.parseInt(var7);
          var2 = this.field_m.indexOf("</hotspot>", var6);
          var9 = var4.getLineIndexForTextOffset(48, var6);
          var10 = var4.getLineIndexForTextOffset(113, var2);
          var11 = null;
          for (var12 = var9; var10 >= var12; var12++) {
            var13 = var4.field_a[var12];
            if (~var12 == ~var9) {
              stackIn_7_0 = var4.getXForTextOffset(var6, 26);
            } else {
              stackIn_7_0 = var13.field_a[0];
            }
            var14 = stackIn_7_0;
            if (var10 != var12) {
              if (var13 != null) {
                stackIn_12_0 = var13.field_a[var13.field_a.length - 1];
              } else {
                stackIn_12_0 = 0;
              }
            } else {
              stackIn_12_0 = var4.getXForTextOffset(var2, -127);
            }
            var15 = stackIn_12_0;
            var16 = new TextHotspotBounds(var8Lifetime1, var14, var13.field_b, -var14 + var15, Math.max(var3.getFontLineHeight((byte) -73), var13.field_c - var13.field_b));
            if (var11 != null) {
              ((TextHotspotBounds) (var11)).field_p = var16;
            }
            var11 = var16;
            this.field_H.addLast(-71, var16);
          }
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_J = null;
        field_I = null;
        if (!param0) {
          field_J = (LoginCredentialKind) null;
        }
    }

    void updatePointer(int param0, boolean param1, int param2, UiWidget param3) {
        int var5_int = 0;
        int var6 = 0;
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_K = null;
          if (this.field_q) {
            var5_int = -this.field_w - param2 + StartupUiState.field_e;
            var6 = -param0 + KeyHandler.field_a - this.field_k;
            this.field_K = this.findHotspotAt(var5_int, -127, var6);
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "rg.N(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        Quaternion discarded$0 = new Quaternion();
        field_J = new LoginCredentialKind(0);
    }
}
