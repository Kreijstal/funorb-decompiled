/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

abstract class WidgetWrapper extends UiWidget implements WidgetContainerMarker {
    static String field_E;
    static IntrusiveDeque field_D;
    UiWidget field_C;
    static volatile boolean field_F;

    final void appendChildDebugTree(int param0, Hashtable param1, int param2, StringBuilder param3) {
        StringBuilder discarded$12 = null;
        int var5_int = 0;
        StringBuilder discarded$14 = null;
        StringBuilder discarded$13 = null;
        RuntimeException var5 = null;
        int var6 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          discarded$12 = param3.append('\n');
          if (param0 != 1000) {
            return;
          }
          for (var5_int = 0; param2 >= var5_int; var5_int++) {
            discarded$14 = param3.append(' ');
          }
          if (null == this.field_C) {
            discarded$13 = param3.append("null");
            return;
          }
          this.field_C.appendDebugTree(param1, 1 + param2, (byte) -79, param3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("oh.WA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static Object storeBytes(boolean param0, boolean param1, byte[] param2) {
        DirectByteStorage var3 = null;
        RuntimeException var3_ref = null;
        DirectByteStorage stackIn_6_0 = null;
        Object stackIn_9_0 = null;
        byte[] stackIn_12_0 = null;
        byte[] stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == null) {
            return null;
          }
          if (136 < param2.length) {
            var3 = new DirectByteStorage();
            ((ByteStorage) ((Object) var3)).setBytes(param2, true);
            stackIn_6_0 = var3;
            return stackIn_6_0;
          }
          if (!param1) {
            stackIn_9_0 = (Object) null;
            return stackIn_9_0;
          }
          if (param0) {
            stackIn_14_0 = ColorImageRowCache.copyBytes(param2, (byte) 103);
            return stackIn_14_0;
          }
          stackIn_12_0 = (byte[]) (param2);
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("oh.LA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    UiWidget getFocusedChild(int param0) {
        UiWidget var2 = null;
        UiWidget var2Lifetime1;
        if (param0 != 15197) {
          field_D = (IntrusiveDeque) null;
          var2 = this.field_C;
          if (var2 == null) {
            return null;
          }
          if (var2.isFocused(68)) {
            return var2;
          }
          return null;
        }
        var2Lifetime1 = this.field_C;
        if (var2Lifetime1 == null) {
          return null;
        }
        if (var2Lifetime1.isFocused(68)) {
          return var2Lifetime1;
        }
        return null;
    }

    final static void drawPointerTooltip(String param0, boolean param1) {
        int var2_int = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        try {
          var2_int = PacketBuffer.field_n;
          var3 = MenuProjectionAndPointerState.field_d;
          if (param1) {
            field_D = (IntrusiveDeque) null;
          }
          var4 = AccountRequestState.field_b.field_z.lineCount(param0, 500);
          var5 = AccountRequestState.field_b.field_z.maxLineWidth(param0, 500) + 6;
          var6 = Archive.field_f * var4 + 2;
          var7 = TickMarkSlider.fitPopupHorizontalPosition(var5, 12, var2_int, 1);
          var8 = SocialListPane.fitPopupVerticalPosition(20, 0, var6, var3);
          SoftwareRasterizer.drawRectangleOutline(var7, var8, var5, var6, 0);
          SoftwareRasterizer.fillRectangle(1 + var7, var8 + 1, var5 - 2, var6 - 2, 16777088);
          AccountRequestState.field_b.field_z.drawParagraph(param0, var7 + 3, -AccountRequestState.field_b.field_z.field_z + (1 + (var8 + AppletNavigationSupport.field_b)), 500, 1000, 0, -1, 0, 0, Archive.field_f);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "oh.QA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 116) {
            field_F = true;
          }
          stackIn_6_0 = (this.field_C != null) && (this.field_C.takeFocus((byte) 116, param1));
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("oh.DA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final int getMaximumRenderLayer(byte param0) {
        if (param0 < -97) {
          return null == this.field_C ? 0 : this.field_C.getMaximumRenderLayer((byte) -105);
        }
        field_E = (String) null;
        return null == this.field_C ? 0 : this.field_C.getMaximumRenderLayer((byte) -105);
    }

    void updatePointer(byte param0, int param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        String var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          super.updatePointer((byte) 112, param1, param2, param3);
          if (param0 <= 6) {
            var6 = (String) null;
            WidgetWrapper.drawPointerTooltip((String) null, false);
          }
          if (null == this.field_C) {
            return;
          }
          this.field_C.updatePointer((byte) 14, this.x + param1, this.y + param2, param3);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("oh.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    void pointerReleased(UiWidget param0, byte param1, int param2, int param3, int param4, int param5) {
        RuntimeException var7 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 46) {
            return;
          }
          if (this.field_C == null) {
            return;
          }
          this.field_C.pointerReleased(param0, (byte) 46, param2 + this.x, param3 + this.y, param4, param5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_8_0 = var7;
          stackIn_8_1 = new StringBuilder().append("oh.HA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    String getTooltipText(boolean param0) {
        String var2 = super.getTooltipText(param0);
        if (this.field_C == null) {
          return var2;
        }
        String var3 = this.field_C.getTooltipText(false);
        if (var3 != null) {
          return var3;
        }
        return var2;
    }

    void drawWidget(boolean param0, int param1, int param2, int param3) {
        if (param1 == 0) {
          if (null == this.listener) {
            if (this.field_C == null) {
              if (!param0) {
                return;
              }
              field_D = (IntrusiveDeque) null;
              return;
            }
            this.field_C.drawWidget(param0, param1, this.x + param2, this.y + param3);
            if (param0) {
              field_D = (IntrusiveDeque) null;
              return;
            }
            return;
          }
          this.listener.paintWidget(true, param2, true, (UiWidget) (this), param3);
        }
        if (this.field_C != null) {
          this.field_C.drawWidget(param0, param1, this.x + param2, this.y + param3);
          if (!param0) {
            return;
          }
          field_D = (IntrusiveDeque) null;
          return;
        }
        if (!param0) {
          return;
        }
        field_D = (IntrusiveDeque) null;
    }

    void layoutChild(byte param0) {
        if (null != this.field_C) {
          this.field_C.refreshLayout(-63);
          if (param0 < 93) {
            this.getMaximumRenderLayer((byte) 67);
            return;
          }
          return;
        }
        if (param0 >= 93) {
          return;
        }
        this.getMaximumRenderLayer((byte) 67);
    }

    final void setBounds(boolean param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.layoutChild((byte) 96);
    }

    StringBuilder appendDebugTree(Hashtable param0, int param1, byte param2, StringBuilder param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_4_0 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(param3, -1, param1, param0)) {
            this.appendDebugProperties(param0, param3, true, param1);
            this.appendChildDebugTree(param2 ^ -935, param0, param1, param3);
          }
          if (param2 == -79) {
            stackIn_6_0 = (StringBuilder) (param3);
            return stackIn_6_0;
          }
          stackIn_4_0 = (StringBuilder) null;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("oh.FA(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final boolean isFocused(int param0) {
        if (param0 > 3) {
          return null != this.getFocusedChild(15197) ? true : false;
        }
        this.getMaximumRenderLayer((byte) 103);
        return null != this.getFocusedChild(15197) ? true : false;
    }

    boolean pointerPressed(int param0, int param1, int param2, UiWidget param3, int param4, byte param5, int param6) {
        RuntimeException var8 = null;
        UiWidget var9 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param5 >= -107) {
            var9 = (UiWidget) null;
            this.updatePointer((byte) -57, -98, -76, (UiWidget) null);
          }
          stackIn_6_0 = (this.field_C != null) && (this.field_C.pointerPressed(param0, param1 + this.x, this.y + param2, param3, param4, (byte) -116, param6));
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_9_0 = var8;
          stackIn_9_1 = new StringBuilder().append("oh.JA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final boolean handleWheel(int param0, int param1, int param2, int param3, int param4, byte param5, UiWidget param6) {
        int var8_int = 0;
        RuntimeException var8 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8_int = -119 % ((-87 - param5) / 35);
          stackIn_5_0 = (this.field_C != null) && (this.field_C.isFocused(48)) && (this.field_C.handleWheel(param0, param1, param2, param3, param4, (byte) 126, param6));
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_8_0 = var8;
          stackIn_8_1 = new StringBuilder().append("oh.NA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static IndexedSprite[] loadIndexedSpriteGroupByName(byte param0, String param1, String param2, Archive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        byte[] var6 = null;
        IndexedSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -39) {
            var6 = (byte[]) null;
            WidgetWrapper.storeBytes(true, true, (byte[]) null);
          }
          var4_int = param3.getGroupIdByName((byte) 123, param2);
          var5 = param3.getFileIdByName(var4_int, param1, 101);
          stackIn_3_0 = AnimatedMenuBackdrop.loadIndexedSpriteFramesById(var5, param3, var4_int, (byte) 120);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("oh.UA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    WidgetWrapper(int param0, int param1, int param2, int param3, WidgetListener param4, WidgetEventListener param5) {
        super(param0, param1, param2, param3, param4, param5);
    }

    private final boolean focusPreviousChild(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 21) {
            field_D = (IntrusiveDeque) null;
          }
          stackIn_7_0 = (this.field_C != null) && (!this.field_C.isFocused(38)) && (this.field_C.takeFocus((byte) 116, param1));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("oh.TA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final boolean handleKey(char param0, int param1, int param2, UiWidget param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_13_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != this.field_C &&
            this.field_C.isFocused(85) &&
            this.field_C.handleKey(param0, param1 + 0, param2, param3)) {
            return true;
          }
          if (param1 != 13) {
            return true;
          }
          var5_int = param2;
          if (var5_int != 80) {
            return false;
          }
          if (!UiPanel.field_eb[81]) {
            stackIn_13_0 = this.focusNextChild(param3, 16777088);
          } else {
            stackIn_13_0 = this.focusPreviousChild(78, param3);
          }
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("oh.M(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    private final boolean focusNextChild(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 16777088) {
            field_E = (String) null;
          }
          stackIn_7_0 = (null != this.field_C) && (!this.field_C.isFocused(param1 ^ 16777102)) && (this.field_C.takeFocus((byte) 116, param0));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("oh.PA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final void blur(byte param0) {
        if (param0 == 2) {
          if (null != this.field_C) {
            this.field_C.blur((byte) 2);
          }
          return;
        }
        this.drawWidget(true, -64, 58, -19);
        if (null != this.field_C) {
          this.field_C.blur((byte) 2);
        }
    }

    public static void clearWidgetWrapperResources(byte param0) {
        if (param0 < -95) {
          field_E = null;
          field_D = null;
          return;
        }
        String var2 = (String) null;
        WidgetWrapper.drawPointerTooltip((String) null, false);
        field_E = null;
        field_D = null;
    }

    static {
        field_E = "To report a player, click on the most suitable option from the Rules of Conduct. Please do not abuse this form.";
        field_F = false;
        field_D = new IntrusiveDeque();
    }
}
