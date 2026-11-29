/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class WidgetContainer extends UiWidget implements WidgetContainerMarker {
    static int field_z;
    static String field_A;
    IntrusiveDeque children;
    static int field_x;

    final static void handleCountryListResponse(String param0, byte param1) {
        try {
          if (param1 >= -71) {
            field_x = 53;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "hn.CB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void appendChildDebugTrees(StringBuilder param0, int param1, Hashtable param2, byte param3) {
        StringBuilder discarded$3 = null;
        int var7 = 0;
        StringBuilder discarded$4 = null;
        UiWidget var6 = null;
        int var8 = 0;
        UiWidget var9 = null;
        IntrusiveDequeCursor var10 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var8 = Torquing.field_u;
        try {
          if (param3 <= 55) {
            var9 = (UiWidget) null;
            this.handleWheel(-19, false, 4, -101, (UiWidget) null, 68, 32);
          }
          var10 = new IntrusiveDequeCursor(this.children);
          var6 = (UiWidget) (var10.beginBackward((byte) 106));
          while (var6 != null) {
            discarded$3 = param0.append('\n');
            for (var7 = 0; var7 <= param1; var7++) {
              discarded$4 = param0.append(' ');
            }
            var6.appendDebugTree(param0, (byte) 117, param2, 1 + param1);
            var6 = (UiWidget) (var10.nextBackward(true));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("hn.AB(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean handleWheel(int param0, boolean param1, int param2, int param3, UiWidget param4, int param5, int param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = Torquing.field_u;
        try {
          var8 = new IntrusiveDequeCursor(this.children);
          if (param1) {
            return true;
          }
          var9 = (UiWidget) (var8.beginBackward((byte) 124));
          while (var9 != null) {
            if (var9.isLinked(17)) {
              if (var9.isFocused(2) &&
                var9.handleWheel(param0, false, param2, param3, param4, param5, param6)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextBackward(true));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_17_0 = var8_ref;
          stackIn_17_1 = new StringBuilder().append("hn.IA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    void drawWidget(int param0, byte param1, int param2, int param3) {
        int var7 = Torquing.field_u;
        if (param1 > -7) {
          field_z = -92;
        }
        if (0 == param0 &&
          this.renderer != null) {
          this.renderer.paintWidget(127, param2, param3, true, (UiWidget) (this));
        }
        IntrusiveDequeCursor var5 = new IntrusiveDequeCursor(this.children);
        UiWidget var6 = (UiWidget) (var5.beginForward(17514));
        while (var6 != null) {
          var6.drawWidget(param0, (byte) -107, this.y + param2, param3 + this.x);
          var6 = (UiWidget) (var5.nextForward(true));
        }
    }

    final void addChild(UiWidget param0, int param1) {
        try {
          this.children.addFirst((byte) 54, param0);
          if (param1 != -6938) {
            this.drawWidget(69, (byte) -75, 83, -7);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "hn.JB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void refreshChildLayouts(boolean param0) {
        int var4 = Torquing.field_u;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.children);
        if (!param0) {
          field_z = 36;
        }
        UiWidget var3 = (UiWidget) (var2.beginBackward((byte) 66));
        while (var3 != null) {
          var3.refreshLayout((byte) 88);
          var3 = (UiWidget) (var2.nextBackward(true));
        }
    }

    final void pointerReleased(int param0, int param1, int param2, byte param3, UiWidget param4, int param5) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var7 = null;
        UiWidget var8 = null;
        int var9 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = Torquing.field_u;
        try {
          var7 = new IntrusiveDequeCursor(this.children);
          if (param3 <= 109) {
            this.children = (IntrusiveDeque) null;
          }
          var8 = (UiWidget) (var7.beginBackward((byte) 110));
          while (var8 != null) {
            if (var8.isLinked(17)) {
              var8.pointerReleased(this.y + param0, this.x + param1, param2, (byte) 116, param4, param5);
              var8 = (UiWidget) (var7.nextBackward(true));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("hn.N(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param5).append(')').toString());
        }
    }

    final StringBuilder appendDebugTree(StringBuilder param0, byte param1, Hashtable param2, int param3) {
        RuntimeException var5 = null;
        UiWidget var6 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 117) {
            var6 = (UiWidget) null;
            this.pointerPressed(-99, -92, -99, -25, -38, (UiWidget) null, (byte) 51);
          }
          if (this.beginDebugTreeEntry(-31866, param0, param2, param3)) {
            this.appendDebugProperties(param0, param3, true, param2);
            this.appendChildDebugTrees(param0, param3, param2, (byte) 114);
          }
          stackIn_6_0 = (StringBuilder) (param0);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("hn.O(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean focusNextChild(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        IntrusiveDequeCursor var8 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Torquing.field_u;
        try {
          if (this.children.isEmpty(-93)) {
            return false;
          }
          var8 = new IntrusiveDequeCursor(this.children);
          var4 = (UiWidget) (var8.beginBackward((byte) 84));
          if (param1 != -9928) {
            field_z = 67;
          }
          while (var4 != null) {
            if (var4.isFocused(2)) {
              var5 = new IntrusiveDequeCursor(this.children);
              var5.beginBackwardAt(param1 + 23699, var4);
              var6 = (UiWidget) (var5.nextBackward(true));
              while (var6 != null) {
                if (var6.takeFocus(param0, false)) {
                  return true;
                }
                var6 = (UiWidget) (var5.nextBackward(true));
              }
            }
            var4 = (UiWidget) (var8.nextBackward(true));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_21_0 = var3;
          stackIn_21_1 = new StringBuilder().append("hn.EB(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getTooltipText(int param0) {
        IntrusiveDequeCursor var2;
        UiWidget var3;
        String var4;
        int var5;
        var5 = Torquing.field_u;
        var2 = new IntrusiveDequeCursor(this.children);
        var3 = (UiWidget) (var2.beginBackward((byte) 63));
        if (param0 != 0) {
          field_A = (String) null;
        }
        while (var3 != null) {
          var4 = var3.getTooltipText(0);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiWidget) (var2.nextBackward(true));
        }
        return null;
    }

    final boolean focusPreviousChild(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        int var5 = 0;
        IntrusiveDequeCursor var6 = null;
        UiWidget var7 = null;
        int var8 = 0;
        IntrusiveDequeCursor var9 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Torquing.field_u;
        try {
          if (this.children.isEmpty(-102)) {
            return false;
          }
          var9 = new IntrusiveDequeCursor(this.children);
          var5 = -124 / ((param0 + 40) / 51);
          var4 = (UiWidget) (var9.beginForward(17514));
          while (var4 != null) {
            if (var4.isFocused(2)) {
              var6 = new IntrusiveDequeCursor(this.children);
              var6.beginForwardAt(var4, -27392);
              var7 = (UiWidget) (var6.nextForward(true));
              while (var7 != null) {
                if (!var7.takeFocus(param1, false)) {
                  var7 = (UiWidget) (var6.nextForward(true));
                  continue;
                }
                return true;
              }
            }
            var4 = (UiWidget) (var9.nextForward(true));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("hn.DB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final int getMaximumRenderLayer(byte param0) {
        int var5 = 0;
        int var6 = Torquing.field_u;
        int var2 = 0;
        IntrusiveDequeCursor var3 = new IntrusiveDequeCursor(this.children);
        if (param0 != 28) {
          return -77;
        }
        UiWidget var4 = (UiWidget) (var3.beginBackward((byte) 126));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer((byte) 28);
          if (var5 > var2) {
            var2 = var5;
          }
          var4 = (UiWidget) (var3.nextBackward(true));
        }
        return var2;
    }

    void updatePointer(int param0, UiWidget param1, int param2, int param3) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var5 = null;
        int var6 = 0;
        UiWidget var7 = null;
        int var8 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Torquing.field_u;
        try {
          super.updatePointer(-123, param1, param2, param3);
          var6 = -74 % ((param0 + 28) / 43);
          var5 = new IntrusiveDequeCursor(this.children);
          var7 = (UiWidget) (var5.beginBackward((byte) 29));
          while (var7 != null) {
            if (var7.isLinked(17)) {
              var7.updatePointer(113, param1, this.y + param2, this.x + param3);
              var7 = (UiWidget) (var5.nextBackward(true));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("hn.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void blur(byte param0) {
        int var4 = Torquing.field_u;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.children);
        if (param0 < 89) {
          this.children = (IntrusiveDeque) null;
        }
        UiWidget var3 = (UiWidget) (var2.beginBackward((byte) 84));
        while (var3 != null) {
          var3.blur((byte) 92);
          var3 = (UiWidget) (var2.nextBackward(true));
        }
    }

    final boolean isFocused(int param0) {
        if (param0 != 2) {
          this.getTooltipText(57);
        }
        return this.getFocusedChild(0) != null ? true : false;
    }

    final void setBounds(byte param0, int param1, int param2, int param3, int param4) {
        super.setBounds((byte) 6, param1, param2, param3, param4);
        int var6 = -94 % ((param0 - 66) / 57);
        this.refreshChildLayouts(true);
    }

    WidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.children = new IntrusiveDeque();
    }

    UiWidget getFocusedChild(int param0) {
        int var4 = Torquing.field_u;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.children);
        UiWidget var3 = (UiWidget) (var2.beginBackward((byte) 49));
        while (var3 != null) {
          if (var3.isFocused(2)) {
            return var3;
          }
          var3 = (UiWidget) (var2.nextBackward(true));
        }
        if (param0 == 0) {
          return null;
        }
        this.getTooltipText(19);
        return null;
    }

    final boolean pointerPressed(int param0, int param1, int param2, int param3, int param4, UiWidget param5, byte param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = Torquing.field_u;
        try {
          var8 = new IntrusiveDequeCursor(this.children);
          if (param6 <= 5) {
            WidgetContainer.clearWidgetContainerText((byte) 79);
          }
          var9 = (UiWidget) (var8.beginBackward((byte) 122));
          while (var9 != null) {
            if (var9.isLinked(17)) {
              if (var9.pointerPressed(param0, param1 + this.x, this.y + param2, param3, param4, param5, (byte) 58)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextBackward(true));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_15_0 = var8_ref;
          stackIn_15_1 = new StringBuilder().append("hn.KA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param6).append(')').toString());
        }
    }

    final boolean takeFocus(UiWidget param0, boolean param1) {
        IntrusiveDequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        int var5 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Torquing.field_u;
        try {
          var3 = new IntrusiveDequeCursor(this.children);
          if (param1) {
            field_A = (String) null;
          }
          var4 = (UiWidget) (var3.beginBackward((byte) 83));
          while (true) {
            if (var4 == null) {
              return false;
            }
            if (!var4.takeFocus(param0, false)) {
              var4 = (UiWidget) (var3.nextBackward(true));
              continue;
            }
            break;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("hn.JA(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearWidgetContainerText(byte param0) {
        if (param0 != 2) {
          String var2 = (String) null;
          WidgetContainer.handleCountryListResponse((String) null, (byte) -33);
        }
        field_A = null;
    }

    boolean handleKey(int param0, UiWidget param1, char param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        IntrusiveDequeCursor var6 = null;
        int var7 = 0;
        int var8 = 0;
        UiWidget var9 = null;
        boolean stackIn_13_0 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Torquing.field_u;
        try {
          var5_int = -43 % ((param3 + 33) / 57);
          var6 = new IntrusiveDequeCursor(this.children);
          var9 = (UiWidget) (var6.beginBackward((byte) 125));
          while (var9 != null) {
            if (var9.isLinked(17)) {
              if (var9.isFocused(2) &&
                var9.handleKey(param0, param1, param2, 41)) {
                return true;
              }
              var9 = (UiWidget) (var6.nextBackward(true));
              continue;
            }
            break;
          }
          var7 = param0;
          if (var7 != 80) {
            return false;
          }
          if (FullscreenStatusDialog.field_P[81]) {
            stackIn_13_0 = this.focusPreviousChild((byte) -125, param1);
          } else {
            stackIn_13_0 = this.focusNextChild(param1, -9928);
          }
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("hn.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_A = "Loading sound effects";
    }
}
