/*
 * Decompiled by CFR-JS 0.4.0.
 */
class RichTextWidget extends InteractiveWidget {
    private IntrusiveDeque field_D;
    private String[] field_E;
    static long field_C;
    private TextHotspotBounds field_F;

    RichTextWidget(String param0, WidgetRenderer param1) {
        super(param0, (WidgetEventListener) null);
        this.field_F = null;
        try {
          this.renderer = param1;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "rb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    boolean takeFocus(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("rb.JA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final void setBounds(byte param0, int param1, int param2, int param3, int param4) {
        int var6 = -124 % ((66 - param0) / 57);
        super.setBounds((byte) 125, param1, param2, param3, param4);
        this.rebuildHotspotBounds((byte) 125);
    }

    final void setTextBounds(byte param0, int param1, int param2, int param3) {
        if (param0 != 46) {
          return;
        }
        this.setBounds((byte) 124, param1, param3, ((TextWidgetRenderer) ((Object) this.renderer)).getPreferredHeight((UiWidget) (this), 2), param2);
    }

    final static String readSavedAppletSettings(int param0, java.applet.Applet param1) {
        try {
          int var6 = 0;
          String var3 = null;
          String var4 = null;
          String[] var5 = null;
          int var7 = 0;
          int var8 = 0;
          String var9 = null;
          String stackIn_3_0 = null;
          String stackIn_9_0 = null;
          String stackIn_16_0 = null;
          RuntimeException stackIn_19_0 = null;
          StringBuilder stackIn_19_1 = null;
          String stackIn_20_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          RuntimeException var2_ref = null;
          var8 = Torquing.field_u;
          try {
            try {
              var9 = param1.getParameter("cookieprefix");
              var3 = var9 + "settings";
              var4 = (String) (JavaScriptBridge.callWithoutArguments(param1, (byte) -85, "getcookies"));
              var5 = ToneCurveTextureOperation.splitStringOnCharacter(';', var4, 0);
              if (param0 > -102) {
                stackIn_3_0 = (String) null;
                return stackIn_3_0;
              }
              for (var6 = 0; var5.length > var6; var6++) {
                var7 = var5[var6].indexOf('=');
                if (var7 >= 0 &&
                  var5[var6].substring(0, var7).trim().equals(var3)) {
                  stackIn_9_0 = var5[var6].substring(1 + var7).trim();
                  return stackIn_9_0;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = decompiledCaughtException;
            }
            if (null == RandomLineTextureOperation.field_t) {
              return param1.getParameter("settings");
            }
            stackIn_16_0 = RandomLineTextureOperation.field_t;
            return stackIn_16_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_19_0 = var2_ref;
            stackIn_19_1 = new StringBuilder().append("rb.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_20_2 = "null";
            } else {
              stackIn_20_2 = "{...}";
            }
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final TextHotspotBounds findHotspotAt(int param0, boolean param1, int param2) {
        TextHotspotBounds var4;
        TextHotspotBounds var5;
        int var6;
        var6 = Torquing.field_u;
        if (param1) {
          this.field_F = (TextHotspotBounds) null;
        }
        var4 = (TextHotspotBounds) (this.field_D.beginBackward(0));
        while (var4 != null) {
          var5 = var4;
          while (var5 != null) {
            if (var5.field_m <= param0 &&
              param2 >= var5.field_p &&
              var5.field_m + var5.field_q > param0 &&
              param2 <= var5.field_n + var5.field_p) {
              return var4;
            }
            var5 = var5.field_k;
          }
          var4 = (TextHotspotBounds) (this.field_D.nextBackward(-24059));
        }
        return null;
    }

    void updatePointer(int param0, UiWidget param1, int param2, int param3) {
        int var6 = 0;
        int var7 = 0;
        try {
          super.updatePointer(71, param1, param2, param3);
          int var5_int = -86 % ((param0 + 28) / 43);
          this.field_F = null;
          if (this.field_s) {
            var6 = -this.x - param3 + NoisePermutationEntry.field_t;
            var7 = QuickChatParameterKind.field_e + (-param2 - this.y);
            this.field_F = this.findHotspotAt(var6, false, var7);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "rb.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    void drawWidget(int param0, byte param1, int param2, int param3) {
        int var7 = 0;
        int var8 = 0;
        super.drawWidget(param0, (byte) -44, param2, param3);
        if (0 != param0) {
          return;
        }
        TextWidgetRenderer var10 = (TextWidgetRenderer) ((Object) this.renderer);
        TextHotspotBounds var6 = this.field_F;
        if (var6 != null) {
          var7 = var10.getTextOriginX(2, param3, (UiWidget) (this));
          var8 = var10.getTextOriginY((UiWidget) (this), param2, -59);
          do {
            LoginMethod.drawClippedDottedRectangle(-2 + var7 + var6.field_m, 2 + var6.field_n, -2 + (var6.field_p + var8), 2, var6.field_q + 2);
            var6 = var6.field_k;
          } while (var6 != null);
        }
        if (param1 >= -7) {
          UiWidget var9 = (UiWidget) null;
          this.updatePointer(107, (UiWidget) null, -97, 84);
        }
    }

    final void setHotspotTooltip(int param0, byte param1, String param2) {
        int var5 = 0;
        String[] var4 = null;
        int var6 = 0;
        UiWidget var7 = null;
        String[] var8 = null;
        String[] var9 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        var6 = Torquing.field_u;
        try {
          if (this.field_E == null ||
            this.field_E.length <= param0) {
            var8 = new String[param0 + 1];
            var9 = var8;
            var4 = var9;
            if (this.field_E != null) {
              for (var5 = 0; this.field_E.length > var5; var5++) {
                var8[var5] = this.field_E[var5];
              }
            }
            this.field_E = var9;
          }
          this.field_E[param0] = param2;
          if (param1 >= -73) {
            var7 = (UiWidget) null;
            this.takeFocus((UiWidget) null, false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_15_0 = var4_ref;
          stackIn_15_1 = new StringBuilder().append("rb.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    String getTooltipText(int param0) {
        if (this.field_F == null) {
          return null;
        }
        if (null == this.field_E) {
          return null;
        }
        if (this.field_E.length <= this.field_F.field_j) {
          return null;
        }
        if (param0 != 0) {
          return (String) null;
        }
        return this.field_E[this.field_F.field_j];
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
        var17 = Torquing.field_u;
        this.field_D = new IntrusiveDeque();
        var2 = 0;
        var3 = (TextWidgetRenderer) ((Object) this.renderer);
        var4 = var3.getTextLayout((byte) 110, (UiWidget) (this));
        var5 = -116 / ((param0 - 76) / 41);
        while (true) {
          var6 = this.text.indexOf("<hotspot=", var2);
          if (var6 == -1) {
            return;
          }
          var8 = this.text.indexOf(">", var6);
          var7 = this.text.substring(9 + var6, var8);
          var8Lifetime1 = Integer.parseInt(var7);
          var2 = this.text.indexOf("</hotspot>", var6);
          var9 = var4.getLineIndexForTextOffset(var6, (byte) 110);
          var10 = var4.getLineIndexForTextOffset(var2, (byte) 110);
          var11 = null;
          for (var12 = var9; var12 <= var10; var12++) {
            var13 = var4.field_c[var12];
            if (~var9 != ~var12) {
              stackIn_7_0 = var13.field_b[0];
            } else {
              stackIn_7_0 = var4.getXForTextOffset(var6, (byte) -110);
            }
            var14 = stackIn_7_0;
            if (var10 == var12) {
              stackIn_12_0 = var4.getXForTextOffset(var2, (byte) -112);
            } else {
              if (var13 == null) {
                stackIn_12_0 = 0;
              } else {
                stackIn_12_0 = var13.field_b[-1 + var13.field_b.length];
              }
            }
            var15 = stackIn_12_0;
            var16 = new TextHotspotBounds(var8Lifetime1, var14, var13.field_c, -var14 + var15, Math.max(var3.getFontLineHeight(false), -var13.field_c + var13.field_a));
            if (var11 != null) {
              ((TextHotspotBounds) (var11)).field_k = var16;
            }
            var11 = var16;
            this.field_D.addFirst((byte) 54, var16);
          }
        }
    }

    final static ClientException wrapThrowable(Throwable cause, String context) {
        ClientException var2 = null;
        if (!(cause instanceof ClientException)) {
          var2 = new ClientException(cause, context);
        } else {
          var2 = (ClientException) ((Object) cause);
          var2.field_b = var2.field_b + ' ' + context;
        }
        return var2;
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        super.activateFromInput(param0, param1, param2 ^ 0, param3);
        if (param2 != -1) {
          return;
        }
        int var5 = -this.x + param3;
        int var6 = param1 - this.y;
        TextHotspotBounds var7 = this.findHotspotAt(var5, false, var6);
        if (var7 != null &&
          this.listener != null) {
          ((TextHotspotListener) ((Object) this.listener)).onTextHotspotActivated((byte) 124, param0, var7.field_j, this);
        }
    }

    static {
    }
}
