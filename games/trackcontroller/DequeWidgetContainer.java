/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class DequeWidgetContainer extends UiWidget implements WidgetContainerMarker {
    IntrusiveDeque field_B;

    final StringBuilder appendDebugTree(boolean param0, Hashtable param1, StringBuilder param2, int param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_5_0 = null;
        StringBuilder stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry((byte) 122, param3, param2, param1)) {
            this.appendDebugProperties(34, param2, param3, param1);
            this.appendChildDebugTrees((byte) -62, param3, param1, param2);
          }
          if (!param0) {
            stackIn_7_0 = (StringBuilder) (param2);
            return stackIn_7_0;
          }
          stackIn_5_0 = (StringBuilder) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("td.BB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    DequeWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.field_B = new IntrusiveDeque();
    }

    final boolean focusPreviousChild(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        int var4 = 0;
        UiWidget var5 = null;
        IntrusiveDequeCursor var6 = null;
        UiWidget var7 = null;
        int var8 = 0;
        IntrusiveDequeCursor var9 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = TrackController.field_F ? 1 : 0;
        try {
          if (this.field_B.isEmpty(false)) {
            return false;
          }
          var9 = new IntrusiveDequeCursor(this.field_B);
          var4 = 61 % ((53 - param1) / 47);
          var5 = (UiWidget) (var9.last(53));
          while (var5 != null) {
            if (var5.isFocused(-118)) {
              var6 = new IntrusiveDequeCursor(this.field_B);
              var6.startBackwardAt(true, var5);
              var7 = (UiWidget) (var6.previous(-114));
              while (var7 != null) {
                if (var7.takeFocus((byte) -127, param0)) {
                  return true;
                }
                var7 = (UiWidget) (var6.previous(-128));
              }
            }
            var5 = (UiWidget) (var9.previous(-106));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_21_0 = var3;
          stackIn_21_1 = new StringBuilder().append("td.CC(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean focusNextChild(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        IntrusiveDequeCursor var8 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          if (this.field_B.isEmpty(false)) {
            return false;
          }
          var8 = new IntrusiveDequeCursor(this.field_B);
          var4 = (UiWidget) (var8.first(-47));
          while (var4 != null) {
            if (var4.isFocused(-92)) {
              var5 = new IntrusiveDequeCursor(this.field_B);
              var5.startForwardAt((byte) -37, var4);
              var6 = (UiWidget) (var5.next(37));
              while (var6 != null) {
                if (!var6.takeFocus((byte) -123, param0)) {
                  var6 = (UiWidget) (var5.next(37));
                  continue;
                }
                return true;
              }
            }
            var4 = (UiWidget) (var8.next(37));
          }
          if (param1) {
            return false;
          }
          this.field_B = (IntrusiveDeque) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("td.DC(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void refreshChildLayouts(int param0) {
        int var4 = TrackController.field_F ? 1 : 0;
        if (param0 != 0) {
          this.setBounds(67, 29, 21, 61, -112);
        }
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_B);
        UiWidget var3 = (UiWidget) (var2.first(120));
        while (var3 != null) {
          var3.refreshLayout(119);
          var3 = (UiWidget) (var2.next(param0 ^ 37));
        }
    }

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshChildLayouts(0);
    }

    final boolean handleWheel(int param0, int param1, int param2, int param3, int param4, UiWidget param5, byte param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = TrackController.field_F ? 1 : 0;
        try {
          var8 = new IntrusiveDequeCursor(this.field_B);
          var9 = (UiWidget) (var8.first(81));
          if (param6 != 127) {
            return false;
          }
          while (var9 != null) {
            if (var9.isLinked(param6 + 10000409)) {
              if (var9.isFocused(-85) &&
                var9.handleWheel(param0, param1, param2, param3, param4, param5, (byte) 127)) {
                return true;
              }
              var9 = (UiWidget) (var8.next(37));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_16_0 = var8_ref;
          stackIn_16_1 = new StringBuilder().append("td.PA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param6).append(')').toString());
        }
    }

    final boolean pointerPressed(UiWidget param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = TrackController.field_F ? 1 : 0;
        try {
          var8 = new IntrusiveDequeCursor(this.field_B);
          if (param4 != 0) {
            this.field_B = (IntrusiveDeque) null;
          }
          var9 = (UiWidget) (var8.first(-126));
          while (var9 != null) {
            if (var9.isLinked(10000536)) {
              if (!var9.pointerPressed(param0, param1, param2, param3, param4 ^ 0, param5 + this.field_p, this.field_m + param6)) {
                var9 = (UiWidget) (var8.next(37));
                continue;
              }
              return true;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_14_0 = var8_ref;
          stackIn_14_1 = new StringBuilder().append("td.R(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final int getMaximumRenderLayer(byte param0) {
        int var2;
        IntrusiveDequeCursor var3;
        UiWidget var4;
        int var5;
        int var6;
        var6 = TrackController.field_F ? 1 : 0;
        var2 = 0;
        var3 = new IntrusiveDequeCursor(this.field_B);
        var4 = (UiWidget) (var3.first(0));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer((byte) -14);
          if (var2 < var5) {
            var2 = var5;
          }
          var4 = (UiWidget) (var3.next(37));
        }
        if (param0 != -14) {
          this.drawWidget(123, 7, -116, -2);
        }
        return var2;
    }

    UiWidget getFocusedChild(byte param0) {
        int var4 = TrackController.field_F ? 1 : 0;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_B);
        UiWidget var3 = (UiWidget) (var2.first(124));
        while (var3 != null) {
          if (var3.isFocused(-94)) {
            return var3;
          }
          var3 = (UiWidget) (var2.next(37));
        }
        if (param0 < -124) {
          return null;
        }
        this.field_B = (IntrusiveDeque) null;
        return null;
    }

    final void addChild(boolean param0, UiWidget param1) {
        try {
          if (param0) {
            this.field_B = (IntrusiveDeque) null;
          }
          this.field_B.addLast((byte) -125, param1);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "td.EC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final String getTooltipText(int param0) {
        IntrusiveDequeCursor var2;
        UiWidget var3;
        String var4;
        int var5;
        UiWidget var6;
        var5 = TrackController.field_F ? 1 : 0;
        if (param0 != 0) {
          var6 = (UiWidget) null;
          this.pointerPressed((UiWidget) null, -92, 62, 7, -56, 58, -36);
        }
        var2 = new IntrusiveDequeCursor(this.field_B);
        var3 = (UiWidget) (var2.first(86));
        while (var3 != null) {
          var4 = var3.getTooltipText(0);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiWidget) (var2.next(param0 + 37));
        }
        return null;
    }

    final void pointerReleased(UiWidget param0, boolean param1, int param2, int param3, int param4, int param5) {
        IntrusiveDequeCursor var7 = null;
        UiWidget var8 = null;
        int var9 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        var9 = TrackController.field_F ? 1 : 0;
        try {
          var7 = new IntrusiveDequeCursor(this.field_B);
          var8 = (UiWidget) (var7.first(127));
          while (var8 != null) {
            if (var8.isLinked(10000536)) {
              var8.pointerReleased(param0, param1, param2, param3 + this.field_m, param4, param5 + this.field_p);
              var8 = (UiWidget) (var7.next(37));
              continue;
            }
            break;
          }
          if (param1) {
            this.blur(77);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_10_0 = var7_ref;
          stackIn_10_1 = new StringBuilder().append("td.GB(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void blur(int param0) {
        int var4 = TrackController.field_F ? 1 : 0;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_B);
        UiWidget var3 = (UiWidget) (var2.first(-58));
        while (var3 != null) {
          var3.blur(-24174);
          var3 = (UiWidget) (var2.next(param0 ^ -24137));
        }
        if (param0 != -24174) {
          this.setBounds(73, -81, 6, -13, -113);
        }
    }

    boolean handleKey(byte param0, char param1, UiWidget param2, int param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        UiWidget var9 = null;
        IntrusiveDequeCursor var10 = null;
        boolean stackIn_14_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = TrackController.field_F ? 1 : 0;
        try {
          var6 = -126 % ((17 - param0) / 51);
          var10 = new IntrusiveDequeCursor(this.field_B);
          var9 = (UiWidget) (var10.first(125));
          while (var9 != null) {
            if (var9.isLinked(10000536)) {
              if (var9.isFocused(-119) &&
                var9.handleKey((byte) 103, param1, param2, param3)) {
                return true;
              }
              var9 = (UiWidget) (var10.next(37));
              continue;
            }
            break;
          }
          var7 = param3;
          if (var7 != 80) {
            return false;
          }
          if (!MatchingFieldValidator.keyDown[81]) {
            stackIn_14_0 = this.focusNextChild(param2, true);
          } else {
            stackIn_14_0 = this.focusPreviousChild(param2, -27);
          }
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_17_0 = var5;
          stackIn_17_1 = new StringBuilder().append("td.GA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void appendChildDebugTrees(byte param0, int param1, Hashtable param2, StringBuilder param3) {
        StringBuilder discarded$3 = null;
        int var7 = 0;
        StringBuilder discarded$4 = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var8 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var8 = TrackController.field_F ? 1 : 0;
        try {
          if (param0 != -62) {
            this.field_B = (IntrusiveDeque) null;
          }
          var5 = new IntrusiveDequeCursor(this.field_B);
          var6 = (UiWidget) (var5.first(-99));
          while (var6 != null) {
            discarded$3 = param3.append('\n');
            for (var7 = 0; var7 <= param1; var7++) {
              discarded$4 = param3.append(' ');
            }
            var6.appendDebugTree(false, param2, param3, param1 + 1);
            var6 = (UiWidget) (var5.next(37));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_12_0 = var5_ref;
          stackIn_12_1 = new StringBuilder().append("td.FC(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        int var7 = TrackController.field_F ? 1 : 0;
        if (0 == param0 &&
          null != this.field_y) {
          this.field_y.paintWidget(-24969, (UiWidget) (this), param2, true, param1);
        }
        IntrusiveDequeCursor var5 = new IntrusiveDequeCursor(this.field_B);
        UiWidget var6 = (UiWidget) (var5.last(79));
        while (var6 != null) {
          var6.drawWidget(param0, this.field_p + param1, this.field_m + param2, 29221);
          var6 = (UiWidget) (var5.previous(param3 ^ -29291));
        }
        if (param3 != 29221) {
          this.field_B = (IntrusiveDeque) null;
        }
    }

    final boolean takeFocus(byte param0, UiWidget param1) {
        IntrusiveDequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        int var5 = 0;
        UiWidget var6 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = TrackController.field_F ? 1 : 0;
        try {
          var3 = new IntrusiveDequeCursor(this.field_B);
          var4 = (UiWidget) (var3.first(-122));
          if (param0 >= -104) {
            var6 = (UiWidget) null;
            this.addChild(false, (UiWidget) null);
          }
          while (true) {
            if (var4 == null) {
              return false;
            }
            if (!var4.takeFocus((byte) -114, param1)) {
              var4 = (UiWidget) (var3.next(37));
              continue;
            }
            break;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("td.QA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final boolean isFocused(int param0) {
        if (param0 > -83) {
          return true;
        }
        return this.getFocusedChild((byte) -127) != null ? true : false;
    }

    void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          super.updatePointer(param0, param1, param2, param3);
          var5 = new IntrusiveDequeCursor(this.field_B);
          var6 = (UiWidget) (var5.first(-66));
          while (var6 != null) {
            if (var6.isLinked(10000536)) {
              var6.updatePointer(param0 + this.field_m, this.field_p + param1, (byte) -124, param3);
              var6 = (UiWidget) (var5.next(param2 ^ -95));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("td.EA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    static {
    }
}
