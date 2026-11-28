/*
 * Decompiled by CFR-JS 0.4.0.
 */
class RichTextWidget extends InteractiveWidget {
    static AccountRequestState field_F;
    static String field_B;
    private TextHotspotBounds field_E;
    static PlatformTaskDispatcher field_G;
    private IntrusiveDeque field_C;
    private String[] field_D;

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.rebuildHotspotBounds(0);
    }

    final void rebuildHotspotBounds(int param0) {
        int var11 = 0;
        int stackIn_8_0 = 0;
        int stackIn_13_0 = 0;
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
        var16 = Bounce.field_N;
        this.field_C = new IntrusiveDeque();
        var2 = 0;
        var3 = (TextWidgetRenderer) ((Object) this.field_j);
        var4 = var3.getTextLayout((UiWidget) (this), param0);
        while (true) {
          var5 = this.field_h.indexOf("<hotspot=", var2);
          if (-1 == var5) {
            return;
          }
          var7 = this.field_h.indexOf(">", var5);
          var6 = this.field_h.substring(9 + var5, var7);
          var7Lifetime1 = Integer.parseInt(var6);
          var2 = this.field_h.indexOf("</hotspot>", var5);
          var8 = var4.getLineIndexForTextOffset(var5, 0);
          var9 = var4.getLineIndexForTextOffset(var2, param0 ^ 0);
          var10 = null;
          for (var11 = var8; var9 >= var11; var11++) {
            var12 = var4.field_a[var11];
            if (var11 == var8) {
              stackIn_8_0 = var4.getXForTextOffset(var5, param0 + 116);
            } else {
              stackIn_8_0 = var12.field_a[0];
            }
            var13 = stackIn_8_0;
            if (var9 == var11) {
              stackIn_13_0 = var4.getXForTextOffset(var2, 105);
            } else {
              if (var12 == null) {
                stackIn_13_0 = 0;
              } else {
                stackIn_13_0 = var12.field_a[var12.field_a.length - 1];
              }
            }
            var14 = stackIn_13_0;
            var15 = new TextHotspotBounds(var7Lifetime1, var13, var12.field_f, var14 - var13, Math.max(var3.getFontLineHeight(57), -var12.field_f + var12.field_b));
            if (var10 != null) {
              ((TextHotspotBounds) (var10)).field_n = var15;
            }
            var10 = var15;
            this.field_C.addLast(1, var15);
          }
        }
    }

    final void activateFromInput(int param0, int param1, byte param2, int param3) {
        super.activateFromInput(param0, param1, (byte) -119, param3);
        int var5 = param1 - this.field_r;
        if (param2 > -77) {
          return;
        }
        int var6 = param0 - this.field_i;
        TextHotspotBounds var7 = this.findHotspotAt(1, var5, var6);
        if (var7 != null &&
          this.field_n != null) {
          ((TextHotspotListener) ((Object) this.field_n)).onTextHotspotActivated(this, (byte) 125, param3, var7.field_q);
        }
    }

    final static boolean isLeaderboardMenuOpen(byte param0) {
        int var1 = 53 % ((param0 - 57) / 53);
        return IntrusiveDequeCursor.field_f;
    }

    final static void appendUniqueChatMessage(int param0, ChatMessage param1) {
        int var2_int = 0;
        ChatMessage var3 = null;
        int var4 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = Bounce.field_N;
        try {
          if (param0 != -3) {
            RichTextWidget.resetFrameTimingAndInputHistory((byte) -57);
          }
          if (null == param1.field_i) {
            return;
          }
          if (param1.field_a != 0 ||
            param1.field_k != 0) {
            for (var2_int = 0; NineSliceSprite.field_c > var2_int; var2_int++) {
              var3 = ProgressMessageDialog.field_cb[var2_int];
              if (var3.field_h == 2 &&
                param1.field_a == var3.field_a &&
                var3.field_k == param1.field_k) {
                return;
              }
            }
          }
          if (null != param1.field_f) {
          }
          ClientMenuSupport.appendChatMessageWithCategoryLimit(-54, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("vc.TA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        int var7 = 0;
        int var8 = 0;
        super.drawWidget(param0, param1, 116, param3);
        if (param0 != 0) {
          return;
        }
        if (param2 <= 33) {
          ChatMessage var9 = (ChatMessage) null;
          RichTextWidget.appendUniqueChatMessage(-55, (ChatMessage) null);
        }
        TextWidgetRenderer var10 = (TextWidgetRenderer) ((Object) this.field_j);
        TextHotspotBounds var6 = this.field_E;
        if (var6 != null) {
          var7 = var10.getTextOriginX(param3, -116, (UiWidget) (this));
          var8 = var10.getTextOriginY(param1, (UiWidget) (this), (byte) 51);
          do {
            DebouncedFieldValidator.drawDottedWhiteRectangle(-2 + var6.field_h + var7, 2 + var6.field_r, var6.field_i + 2, var8 + var6.field_l - 2, 14677);
            var6 = var6.field_n;
          } while (var6 != null);
        }
    }

    final void setHotspotTooltip(String param0, int param1, byte param2) {
        int var5 = 0;
        RuntimeException runtimeException = null;
        String[] var4 = null;
        int var4_int = 0;
        int var6 = 0;
        String[] var7 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Bounce.field_N;
        try {
          if (this.field_D == null ||
            this.field_D.length <= param1) {
            var7 = new String[param1 + 1];
            var4 = var7;
            if (this.field_D != null) {
              for (var5 = 0; var5 < this.field_D.length; var5++) {
                var7[var5] = this.field_D[var5];
              }
            }
            this.field_D = var4;
          }
          this.field_D[param1] = param0;
          var4_int = -91 % ((param2 + 10) / 39);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_13_0 = runtimeException;
          stackIn_13_1 = new StringBuilder().append("vc.OA(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void setTextBounds(int param0, byte param1, int param2, int param3) {
        this.setBounds(((TextWidgetRenderer) ((Object) this.field_j)).getPreferredHeight((UiWidget) (this), 1), 80, param3, param2, param0);
        if (param1 != -65) {
          RichTextWidget.clearStaticReferences((byte) 8);
        }
    }

    final static void resetFrameTimingAndInputHistory(byte param0) {
        int var1_int = 0;
        int var2 = Bounce.field_N;
        int var1_intLifetime1;
        ToggleButton.field_D.resetTiming(false);
        if (param0 != -44) {
          return;
        }
        try {
          for (var1_int = 0; var1_int < 32; var1_int++) {
            ClientMenuSupport.field_d[var1_int] = 0L;
          }
          for (var1_intLifetime1 = 0; var1_intLifetime1 < 32; var1_intLifetime1++) {
            GzipDecompressor.field_a[var1_intLifetime1] = 0L;
          }
          LoadingTextLabels.field_c = 0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "vc.SA(" + param0 + ')');
        }
    }

    void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_E = null;
          if (this.field_g) {
            var5_int = -param1 + DialogMessagePane.field_C - this.field_r;
            var6 = -this.field_i + (-param2 + StripedProgressWidget.field_y);
            this.field_E = this.findHotspotAt(1, var5_int, var6);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("vc.P(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    boolean takeFocus(UiWidget param0, boolean param1) {
        TextHotspotBounds discarded$1 = null;
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            return false;
          }
          discarded$1 = this.findHotspotAt(-72, 14, -4);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("vc.PA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    String getTooltipText(int param0) {
        if (this.field_E == null) {
          return null;
        }
        if (null == this.field_D) {
          return null;
        }
        if (param0 != 0) {
          return (String) null;
        }
        if (this.field_D.length <= this.field_E.field_q) {
          return null;
        }
        return this.field_D[this.field_E.field_q];
    }

    private final TextHotspotBounds findHotspotAt(int param0, int param1, int param2) {
        TextHotspotBounds var4;
        TextHotspotBounds var5;
        int var6;
        var6 = Bounce.field_N;
        var4 = (TextHotspotBounds) (this.field_C.beginForward((byte) -57));
        if (param0 != 1) {
          field_G = (PlatformTaskDispatcher) null;
        }
        while (var4 != null) {
          var5 = var4;
          while (var5 != null) {
            if (param1 >= var5.field_h &&
              param2 >= var5.field_l &&
              param1 < var5.field_i + var5.field_h &&
              var5.field_r + var5.field_l >= param2) {
              return var4;
            }
            var5 = var5.field_n;
          }
          var4 = (TextHotspotBounds) (this.field_C.nextForward((byte) -59));
        }
        return null;
    }

    RichTextWidget(String param0, WidgetRenderer param1) {
        super(param0, (WidgetEventListener) null);
        this.field_E = null;
        try {
          this.field_j = param1;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "vc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_B = null;
        field_F = null;
        if (param0 != -6) {
          return;
        }
        field_G = null;
    }

    static {
        field_B = "Loading fonts";
    }
}
