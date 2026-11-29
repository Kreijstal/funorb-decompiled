/*
 * Decompiled by CFR-JS 0.4.0.
 */
class RichTextWidget extends InteractiveWidget {
    static PalettedBitmapFont field_A;
    private String[] field_D;
    private TextHotspotBounds field_B;
    private IntrusiveDeque field_E;
    static IntrusiveDeque field_C;

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(-109, param1, param2, param3, param4);
        this.rebuildHotspotBounds(-91);
        int var6 = 112 / ((param0 + 29) / 53);
    }

    final void setHotspotTooltip(String param0, int param1, int param2) {
        int var5 = 0;
        RuntimeException runtimeException = null;
        String[] var4 = null;
        int var6 = 0;
        String[] var7 = null;
        String[] var8 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Transmogrify.field_A ? 1 : 0;
        try {
          if (this.field_D == null ||
            param2 >= this.field_D.length) {
            var7 = new String[1 + param2];
            var8 = var7;
            var4 = var8;
            if (this.field_D != null) {
              for (var5 = 0; var5 < this.field_D.length; var5++) {
                var7[var5] = this.field_D[var5];
              }
            }
            this.field_D = var8;
          }
          if (param1 != 0) {
            this.rebuildHotspotBounds(48);
          }
          this.field_D[param2] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_16_0 = runtimeException;
          stackIn_16_1 = new StringBuilder().append("le.W(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    boolean takeFocus(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= -11) {
            return false;
          }
          field_A = (PalettedBitmapFont) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("le.M(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final void rebuildHotspotBounds(int param0) {
        int var11 = 0;
        int stackIn_9_0 = 0;
        int stackIn_14_0 = 0;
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
        var16 = Transmogrify.field_A ? 1 : 0;
        this.field_E = new IntrusiveDeque();
        if (param0 > -39) {
          return;
        }
        var2 = 0;
        var3 = (TextWidgetRenderer) ((Object) this.field_q);
        var4 = var3.getTextLayout((UiWidget) (this), -2);
        while (true) {
          var5 = this.field_k.indexOf("<hotspot=", var2);
          if (var5 == -1) {
            return;
          }
          var7 = this.field_k.indexOf(">", var5);
          var6 = this.field_k.substring(var5 + 9, var7);
          var7Lifetime1 = Integer.parseInt(var6);
          var2 = this.field_k.indexOf("</hotspot>", var5);
          var8 = var4.getLineIndexForTextOffset(-1, var5);
          var9 = var4.getLineIndexForTextOffset(-1, var2);
          var10 = null;
          for (var11 = var8; var11 <= var9; var11++) {
            var12 = var4.field_b[var11];
            if (~var11 != ~var8) {
              stackIn_9_0 = var12.field_g[0];
            } else {
              stackIn_9_0 = var4.getXForTextOffset(0, var5);
            }
            var13 = stackIn_9_0;
            if (var11 != var9) {
              if (var12 == null) {
                stackIn_14_0 = 0;
              } else {
                stackIn_14_0 = var12.field_g[var12.field_g.length - 1];
              }
            } else {
              stackIn_14_0 = var4.getXForTextOffset(0, var2);
            }
            var14 = stackIn_14_0;
            var15 = new TextHotspotBounds(var7Lifetime1, var13, var12.field_a, var14 - var13, Math.max(var3.getFontLineHeight(true), -var12.field_a + var12.field_f));
            if (var10 != null) {
              ((TextHotspotBounds) (var10)).field_s = var15;
            }
            this.field_E.addLast(var15, -105);
            var10 = var15;
          }
        }
    }

    final void activateFromInput(byte param0, int param1, int param2, int param3) {
        super.activateFromInput((byte) -127, param1, param2, param3);
        int var5 = -this.field_p + param3;
        int var6 = param1 - this.field_n;
        int var7 = -35 / ((50 - param0) / 45);
        TextHotspotBounds var8 = this.findHotspotAt(var6, (byte) -5, var5);
        if (var8 != null &&
          null != this.field_m) {
          ((TextHotspotListener) ((Object) this.field_m)).onTextHotspotActivated(param2, 2818, var8.field_n, this);
        }
    }

    private final TextHotspotBounds findHotspotAt(int param0, byte param1, int param2) {
        TextHotspotBounds var5 = null;
        int var6 = Transmogrify.field_A ? 1 : 0;
        TextHotspotBounds var4 = (TextHotspotBounds) (this.field_E.beginForward((byte) -95));
        while (var4 != null) {
          var5 = var4;
          while (var5 != null) {
            if (param2 >= var5.field_i &&
              (param0 >= var5.field_h && var5.field_q + var5.field_i > param2 && var5.field_h + var5.field_o >= param0)) {
              return var4;
            }
            var5 = var5.field_s;
          }
          var4 = (TextHotspotBounds) (this.field_E.nextForward(true));
        }
        if (param1 == -5) {
          return null;
        }
        return (TextHotspotBounds) null;
    }

    final static Boolean takePendingServerBooleanResult(boolean param0) {
        if (!param0) {
          field_A = (PalettedBitmapFont) null;
        }
        Boolean var1 = ClientExceptionFactory.field_f;
        ClientExceptionFactory.field_f = null;
        return var1;
    }

    void updatePointer(int param0, byte param1, UiWidget param2, int param3) {
        int var5_int = 0;
        int var6 = 0;
        try {
          super.updatePointer(param0, param1, param2, param3);
          this.field_B = null;
          if (this.field_g) {
            var5_int = -this.field_p + PacketBuffer.field_j - param3;
            var6 = -this.field_n + (SecondaryLinkDeque.field_a - param0);
            this.field_B = this.findHotspotAt(var6, (byte) -5, var5_int);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "le.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    String getTooltipText(int param0) {
        if (this.field_B == null) {
          return null;
        }
        if (null == this.field_D) {
          return null;
        }
        if (this.field_B.field_n >= this.field_D.length) {
          return null;
        }
        if (param0 != 4) {
          this.drawWidget(-19, 125, -68, (byte) 31);
        }
        return this.field_D[this.field_B.field_n];
    }

    final static String getLoginNameForDialog(int param0) {
        if (ArchiveRequest.field_v == DisplayNameAndTextResources.field_d) {
          return DirectByteStorage.field_g;
        }
        if (!CacheEntry.field_l.hasValidationResult(-26753)) {
          return CacheEntry.field_l.getRequestedName((byte) 85);
        }
        if (IntHashTable.field_a == DisplayNameAndTextResources.field_d) {
          return CacheEntry.field_l.getRequestedName((byte) -85);
        }
        int var1 = 25 % ((-59 - param0) / 35);
        return ValidationStatusWidget.field_F;
    }

    public static void clearStaticReferences(int param0) {
        field_A = null;
        if (param0 != -1) {
          field_C = (IntrusiveDeque) null;
        }
        field_C = null;
    }

    final void setTextBounds(int param0, int param1, int param2, int param3) {
        this.setBounds(26, param3, param0, param1, ((TextWidgetRenderer) ((Object) this.field_q)).getPreferredHeight((UiWidget) (this), 228));
        if (param2 != -1) {
          field_C = (IntrusiveDeque) null;
        }
    }

    RichTextWidget(String param0, WidgetRenderer param1) {
        super(param0, (WidgetEventListener) null);
        this.field_B = null;
        try {
          this.field_q = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "le.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    void drawWidget(int param0, int param1, int param2, byte param3) {
        int var8 = 0;
        int var9 = 0;
        super.drawWidget(param0, param1, param2, (byte) -31);
        if (param2 != 0) {
          return;
        }
        int var6 = 13 % ((param3 - 77) / 34);
        TextWidgetRenderer var10 = (TextWidgetRenderer) ((Object) this.field_q);
        TextHotspotBounds var7 = this.field_B;
        if (var7 != null) {
          var8 = var10.getTextOriginX(9112, (UiWidget) (this), param0);
          var9 = var10.getTextOriginY((UiWidget) (this), 62, param1);
          do {
            DualLinkNode.drawClippedDottedRectangle(2 + var7.field_q, var7.field_i + (var8 - 2), -2 + var9 + var7.field_h, (byte) -120, var7.field_o + 2);
            var7 = var7.field_s;
          } while (var7 != null);
        }
    }

    static {
    }
}
