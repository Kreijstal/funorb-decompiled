/*
 * Decompiled by CFR-JS 0.4.0.
 */
class RichTextWidget extends ButtonWidget {
    static String field_J;
    private String[] field_M;
    static String[] field_O;
    static String field_K;
    private IntrusiveDeque field_I;
    static Archive field_L;
    private TextHotspotBounds field_N;

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1 + 0, param2, param3, param4);
        if (param1 != -3050) {
          field_O = (String[]) null;
        }
        this.rebuildHotspotBounds(true);
    }

    public static void clearRichTextWidgetReferences(boolean param0) {
        if (param0) {
          RichTextWidget.takeAccountResponseFlag(40);
        }
        field_L = null;
        field_O = null;
        field_J = null;
        field_K = null;
    }

    final static Boolean takeAccountResponseFlag(int param0) {
        Boolean var1 = SpriteBackedWidgetStyle.field_c;
        SpriteBackedWidgetStyle.field_c = null;
        if (param0 != 2) {
          field_J = (String) null;
        }
        return var1;
    }

    final void rebuildHotspotBounds(boolean param0) {
        int var11 = 0;
        int stackIn_10_0 = 0;
        int stackIn_15_0 = 0;
        int var2;
        TextWidgetRenderer var3;
        TextLayout var4;
        int var5;
        String var6;
        int var7;
        int var8;
        int var9;
        Object var10;
        TextLineMetrics var12;
        int var13;
        int var14;
        TextHotspotBounds var15;
        int var16;
        int var7Lifetime1;
        var16 = TrackController.field_F ? 1 : 0;
        this.field_I = new IntrusiveDeque();
        var2 = 0;
        var3 = (TextWidgetRenderer) ((Object) this.field_y);
        if (!param0) {
          return;
        }
        var4 = var3.getTextLayout((byte) 96, (UiWidget) (this));
        while (true) {
          var5 = this.field_s.indexOf("<hotspot=", var2);
          if (var5 == -1) {
            return;
          }
          var7 = this.field_s.indexOf(">", var5);
          var6 = this.field_s.substring(var5 + 9, var7);
          var7Lifetime1 = Integer.parseInt(var6);
          var2 = this.field_s.indexOf("</hotspot>", var5);
          var8 = var4.getLineIndexForTextOffset(var5, (byte) -36);
          var9 = var4.getLineIndexForTextOffset(var2, (byte) -36);
          var10 = null;
          for (var11 = var8; var9 >= var11; var11++) {
            var12 = var4.field_b[var11];
            if (~var8 == ~var11) {
              stackIn_10_0 = var4.getXForTextOffset((byte) 111, var5);
            } else {
              stackIn_10_0 = var12.field_b[0];
            }
            var13 = stackIn_10_0;
            if (var11 != var9) {
              if (var12 == null) {
                stackIn_15_0 = 0;
              } else {
                stackIn_15_0 = var12.field_b[var12.field_b.length - 1];
              }
            } else {
              stackIn_15_0 = var4.getXForTextOffset((byte) 111, var2);
            }
            var14 = stackIn_15_0;
            var15 = new TextHotspotBounds(var7Lifetime1, var13, var12.field_c, var14 - var13, Math.max(var3.getFontLineHeight((byte) 46), var12.field_f - var12.field_c));
            if (var10 != null) {
              ((TextHotspotBounds) (var10)).field_j = var15;
            }
            this.field_I.addLast((byte) -121, var15);
            var10 = var15;
          }
        }
    }

    String getTooltipText(int param0) {
        if (null == this.field_N) {
          return null;
        }
        if (null == this.field_M) {
          return null;
        }
        if (param0 != 0) {
          this.setTextBounds(-54, (byte) 36, -103, -82);
        }
        if (this.field_N.field_q >= this.field_M.length) {
          return null;
        }
        return this.field_M[this.field_N.field_q];
    }

    final void activate(int param0, int param1, int param2, int param3) {
        super.activate(param0, param1, param2 + param2, param3);
        int var5 = param1 - this.field_p;
        int var6 = param0 - this.field_m;
        TextHotspotBounds var7 = this.findHotspotAt(var5, var6, 9);
        if (var7 != null &&
          this.field_l != null) {
          ((TextHotspotListener) ((Object) this.field_l)).onTextHotspotActivated(this, var7.field_q, param3, 1);
        }
    }

    RichTextWidget(String param0, WidgetRenderer param1) {
        super(param0, (WidgetEventListener) null);
        this.field_N = null;
        try {
          this.field_y = param1;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "el.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final TextHotspotBounds findHotspotAt(int param0, int param1, int param2) {
        TextHotspotBounds var4;
        TextHotspotBounds var5;
        int var6;
        var6 = TrackController.field_F ? 1 : 0;
        if (param2 != 9) {
          field_O = (String[]) null;
        }
        var4 = (TextHotspotBounds) (this.field_I.first(param2 ^ 11));
        while (var4 != null) {
          var5 = var4;
          while (var5 != null) {
            if (var5.field_n <= param0 &&
              var5.field_r <= param1 &&
              param0 < var5.field_k + var5.field_n &&
              var5.field_r + var5.field_m >= param1) {
              return var4;
            }
            var5 = var5.field_j;
          }
          var4 = (TextHotspotBounds) (this.field_I.next(10));
        }
        return null;
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        int var7 = 0;
        int var8 = 0;
        super.drawWidget(param0, param1, param2, param3);
        if (param0 != 0) {
          return;
        }
        TextWidgetRenderer var5 = (TextWidgetRenderer) ((Object) this.field_y);
        TextHotspotBounds var6 = this.field_N;
        if (var6 != null) {
          var7 = var5.getTextOriginX(param1, (UiWidget) (this), 0);
          var8 = var5.getTextOriginY((UiWidget) (this), -62, param2);
          do {
            BufferedSocket.drawClippedDottedRectangle(var6.field_m + 2, -28846, 2 + var6.field_k, var8 - (-var6.field_r + 2), -2 + (var7 + var6.field_n));
            var6 = var6.field_j;
          } while (var6 != null);
        }
    }

    final void setTextBounds(int param0, byte param1, int param2, int param3) {
        if (param1 != -44) {
          return;
        }
        this.setBounds(((TextWidgetRenderer) ((Object) this.field_y)).getPreferredHeight(103, (UiWidget) (this)), -3050, param0, param2, param3);
    }

    boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= -104) {
            return false;
          }
          this.field_I = (IntrusiveDeque) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("el.QA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        int var5_int = 0;
        int var6 = 0;
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_N = null;
          if (this.field_q) {
            var5_int = MouseXAndInputSupport.mouseX - (param1 + this.field_p);
            var6 = -this.field_m + (MouseYAndWeekdayNames.mouseY - param0);
            this.field_N = this.findHotspotAt(var5_int, var6, param2 + 133);
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "el.EA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final void setHotspotTooltip(byte param0, String param1, int param2) {
        String[] var5 = null;
        int var6 = 0;
        int var7 = TrackController.field_F ? 1 : 0;
        try {
          int var4_int = 118 % ((param0 + 2) / 52);
          if (null == this.field_M ||
            this.field_M.length <= param2) {
            var5 = new String[1 + param2];
            if (null != this.field_M) {
              for (var6 = 0; var6 < this.field_M.length; var6++) {
                var5[var6] = this.field_M[var6];
              }
            }
            this.field_M = var5;
          }
          this.field_M[param2] = param1;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "el.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_J = "Unable to connect to the data server. Please check any firewall you are using.";
        field_K = "Suggested names: ";
    }
}
