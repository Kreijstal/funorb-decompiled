/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class DequeWidgetContainer extends UiComponent implements WidgetContainerMarker {
    static RgbSprite[] field_E;
    IntrusiveDeque field_C;
    static SpriteToggleButton field_A;
    static String field_D;
    static String[] field_B;

    DequeWidgetContainer(int param0, int param1, int param2, int param3, ComponentLayout param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.field_C = new IntrusiveDeque();
    }

    final boolean takeFocus(UiComponent param0, int param1) {
        IntrusiveDequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiComponent var4 = null;
        int var5 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = fleas.field_A ? 1 : 0;
        try {
          var3 = new IntrusiveDequeCursor(this.field_C);
          var4 = (UiComponent) (var3.beginForward(87));
          while (var4 != null) {
            if (var4.takeFocus(param0, -118)) {
              return true;
            }
            var4 = (UiComponent) (var3.nextForward(-6144));
          }
          if (param1 >= -26) {
            this.refreshChildLayouts((byte) -117);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("gj.A(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    final StringBuilder appendDebugTree(StringBuilder param0, Hashtable param1, int param2, int param3) {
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
          if (this.beginDebugTreeEntry(param1, -62, param0, param2)) {
            this.appendDebugProperties(param2, -37, param0, param1);
            this.appendChildDebugTrees(param0, param1, 0, param2);
          }
          if (param3 < -47) {
            stackIn_7_0 = (StringBuilder) (param0);
            return stackIn_7_0;
          }
          stackIn_5_0 = (StringBuilder) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("gj.S(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void blur(int param0) {
        int var4 = fleas.field_A ? 1 : 0;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_C);
        if (param0 != -1) {
          return;
        }
        UiComponent var3 = (UiComponent) (var2.beginForward(-74));
        while (var3 != null) {
          var3.blur(-1);
          var3 = (UiComponent) (var2.nextForward(-6144));
        }
    }

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshChildLayouts((byte) 84);
    }

    private final void refreshChildLayouts(byte param0) {
        int var4 = fleas.field_A ? 1 : 0;
        if (param0 != 84) {
          field_B = (String[]) null;
        }
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_C);
        UiComponent var3 = (UiComponent) (var2.beginForward(73));
        while (var3 != null) {
          var3.refreshLayout(false);
          var3 = (UiComponent) (var2.nextForward(-6144));
        }
    }

    final void pointerReleased(byte param0, UiComponent param1, int param2, int param3, int param4, int param5) {
        IntrusiveDequeCursor var7 = null;
        UiComponent var8 = null;
        int var9 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        var9 = fleas.field_A ? 1 : 0;
        try {
          var7 = new IntrusiveDequeCursor(this.field_C);
          var8 = (UiComponent) (var7.beginForward(-128));
          while (var8 != null) {
            if (var8.isLinked((byte) -54)) {
              var8.pointerReleased((byte) 5, param1, param2 + this.field_y, param3, param4, this.field_z + param5);
              var8 = (UiComponent) (var7.nextForward(-6144));
              continue;
            }
            break;
          }
          if (param0 != 5) {
            field_B = (String[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_10_0 = var7_ref;
          stackIn_10_1 = new StringBuilder().append("gj.R(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static String joinCharSequences(int param0, CharSequence[] param1) {
        RuntimeException var2 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 0) {
            stackIn_4_0 = QuickChatPhraseDefinition.joinTextRange(param1, 0, (byte) -108, param1.length);
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("gj.SA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final boolean pointerPressed(int param0, boolean param1, int param2, UiComponent param3, int param4, int param5, int param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiComponent var9 = null;
        int var10 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = fleas.field_A ? 1 : 0;
        try {
          if (!param1) {
            return false;
          }
          var8 = new IntrusiveDequeCursor(this.field_C);
          var9 = (UiComponent) (var8.beginForward(-75));
          while (var9 != null) {
            if (var9.isLinked((byte) -54)) {
              if (!var9.pointerPressed(param0 + this.field_z, true, param2, param3, param4, param5, param6 + this.field_y)) {
                var9 = (UiComponent) (var8.nextForward(-6144));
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
          stackIn_15_0 = var8_ref;
          stackIn_15_1 = new StringBuilder().append("gj.K(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final boolean focusNextChild(int param0, UiComponent param1) {
        RuntimeException var3 = null;
        UiComponent var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiComponent var6 = null;
        int var7 = 0;
        IntrusiveDequeCursor var8 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = fleas.field_A ? 1 : 0;
        try {
          if (this.field_C.isEmpty(-1092895903)) {
            return false;
          }
          if (param0 != 32) {
            field_A = (SpriteToggleButton) null;
          }
          var8 = new IntrusiveDequeCursor(this.field_C);
          var4 = (UiComponent) (var8.beginForward(106));
          while (var4 != null) {
            if (var4.isFocused(param0 - 31)) {
              var5 = new IntrusiveDequeCursor(this.field_C);
              var5.beginForwardAt((byte) -99, var4);
              var6 = (UiComponent) (var5.nextForward(-6144));
              while (var6 != null) {
                if (var6.takeFocus(param1, -108)) {
                  return true;
                }
                var6 = (UiComponent) (var5.nextForward(param0 ^ -6112));
              }
            }
            var4 = (UiComponent) (var8.nextForward(param0 ^ -6112));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_23_0 = var3;
          stackIn_23_1 = new StringBuilder().append("gj.BB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    final boolean handleWheel(int param0, UiComponent param1, int param2, int param3, int param4, int param5, int param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiComponent var9 = null;
        int var10 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = fleas.field_A ? 1 : 0;
        try {
          var8 = new IntrusiveDequeCursor(this.field_C);
          var9 = (UiComponent) (var8.beginForward(-62));
          while (var9 != null) {
            if (var9.isLinked((byte) -54)) {
              if (var9.isFocused(1) &&
                var9.handleWheel(param0, param1, param2, -31628, param4, param5, param6)) {
                return true;
              }
              var9 = (UiComponent) (var8.nextForward(-6144));
              continue;
            }
            break;
          }
          if (param3 == -31628) {
            return false;
          }
          field_A = (SpriteToggleButton) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_15_0 = var8_ref;
          stackIn_15_1 = new StringBuilder().append("gj.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_A = null;
        field_B = null;
        if (param0 >= -93) {
          return;
        }
        field_D = null;
        field_E = null;
    }

    final void addChild(UiComponent param0, byte param1) {
        try {
          this.field_C.addLast(false, param0);
          if (param1 >= -27) {
            this.getTooltipText(121);
          }
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "gj.TA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    void drawWidget(int param0, int param1, boolean param2, int param3) {
        int var7 = fleas.field_A ? 1 : 0;
        if (0 == param3 &&
          null != this.field_p) {
          this.field_p.paintWidget(-127, param1, true, (UiComponent) (this), param0);
        }
        IntrusiveDequeCursor var5 = new IntrusiveDequeCursor(this.field_C);
        if (!param2) {
          return;
        }
        UiComponent var6 = (UiComponent) (var5.beginBackward((byte) 106));
        while (var6 != null) {
          var6.drawWidget(param0 + this.field_z, param1 + this.field_y, true, param3);
          var6 = (UiComponent) (var5.nextBackward(true));
        }
    }

    boolean handleKey(int param0, int param1, UiComponent param2, char param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        UiComponent var8 = null;
        IntrusiveDequeCursor var9 = null;
        boolean stackIn_16_0 = false;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = fleas.field_A ? 1 : 0;
        try {
          var9 = new IntrusiveDequeCursor(this.field_C);
          var8 = (UiComponent) (var9.beginForward(102));
          while (var8 != null) {
            if (var8.isLinked((byte) -54)) {
              if (var8.isFocused(1) &&
                var8.handleKey(-2, param1, param2, param3)) {
                return true;
              }
              var8 = (UiComponent) (var9.nextForward(param0 - 6142));
              continue;
            }
            break;
          }
          if (param0 != -2) {
            return false;
          }
          var6 = param1;
          if (80 != var6) {
            return false;
          }
          if (!MidiPcmStream.field_H[81]) {
            stackIn_16_0 = this.focusNextChild(32, param2);
          } else {
            stackIn_16_0 = this.focusPreviousChild(param2, param0 ^ 28533);
          }
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_21_0 = var5;
          stackIn_21_1 = new StringBuilder().append("gj.N(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param3).append(')').toString());
        }
    }

    UiComponent getFocusedChild(int param0) {
        IntrusiveDequeCursor var2;
        UiComponent var3;
        int var4;
        var4 = fleas.field_A ? 1 : 0;
        var2 = new IntrusiveDequeCursor(this.field_C);
        if (param0 != -257) {
          return (UiComponent) null;
        }
        var3 = (UiComponent) (var2.beginForward(-119));
        while (var3 != null) {
          if (var3.isFocused(1)) {
            return var3;
          }
          var3 = (UiComponent) (var2.nextForward(param0 - 5887));
        }
        return null;
    }

    final boolean focusPreviousChild(UiComponent param0, int param1) {
        RuntimeException var3 = null;
        UiComponent var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiComponent var6 = null;
        int var7 = 0;
        IntrusiveDequeCursor var8 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = fleas.field_A ? 1 : 0;
        try {
          if (this.field_C.isEmpty(param1 ^ 1092889578)) {
            return false;
          }
          var8 = new IntrusiveDequeCursor(this.field_C);
          if (param1 != -28533) {
            this.refreshChildLayouts((byte) -72);
          }
          var4 = (UiComponent) (var8.beginBackward((byte) 106));
          while (var4 != null) {
            if (var4.isFocused(1)) {
              var5 = new IntrusiveDequeCursor(this.field_C);
              var5.beginBackwardAt((byte) -119, var4);
              var6 = (UiComponent) (var5.nextBackward(true));
              while (var6 != null) {
                if (var6.takeFocus(param0, -59)) {
                  return true;
                }
                var6 = (UiComponent) (var5.nextBackward(true));
              }
            }
            var4 = (UiComponent) (var8.nextBackward(true));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_23_0 = var3;
          stackIn_23_1 = new StringBuilder().append("gj.WA(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void appendChildDebugTrees(StringBuilder param0, Hashtable param1, int param2, int param3) {
        StringBuilder discarded$3 = null;
        int var7 = 0;
        StringBuilder discarded$4 = null;
        IntrusiveDequeCursor var5 = null;
        UiComponent var6 = null;
        int var8 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var8 = fleas.field_A ? 1 : 0;
        try {
          if (param2 != 0) {
            this.drawWidget(26, -83, true, -8);
          }
          var5 = new IntrusiveDequeCursor(this.field_C);
          var6 = (UiComponent) (var5.beginForward(param2 - 78));
          while (var6 != null) {
            discarded$3 = param0.append('\n');
            for (var7 = 0; var7 <= param3; var7++) {
              discarded$4 = param0.append(' ');
            }
            var6.appendDebugTree(param0, param1, param3 + 1, param2 ^ -82);
            var6 = (UiComponent) (var5.nextForward(-6144));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_12_0 = var5_ref;
          stackIn_12_1 = new StringBuilder().append("gj.AB(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final String getTooltipText(int param0) {
        String var4 = null;
        int var5 = fleas.field_A ? 1 : 0;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_C);
        UiComponent var3 = (UiComponent) (var2.beginForward(param0 ^ -127));
        while (var3 != null) {
          var4 = var3.getTooltipText(4);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiComponent) (var2.nextForward(-6144));
        }
        if (param0 == 4) {
          return null;
        }
        this.getTooltipText(49);
        return null;
    }

    final boolean isFocused(int param0) {
        if (param0 != 1) {
          field_D = (String) null;
        }
        return this.getFocusedChild(param0 ^ -258) != null ? true : false;
    }

    final int getMaximumRenderLayer(byte param0) {
        int var5 = 0;
        int var6 = fleas.field_A ? 1 : 0;
        int var2 = 0;
        IntrusiveDequeCursor var3 = new IntrusiveDequeCursor(this.field_C);
        UiComponent var4 = (UiComponent) (var3.beginForward(107));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer((byte) 8);
          if (var5 > var2) {
            var2 = var5;
          }
          var4 = (UiComponent) (var3.nextForward(-6144));
        }
        if (param0 != 8) {
          this.getTooltipText(-53);
        }
        return var2;
    }

    void updatePointer(int param0, int param1, UiComponent param2, byte param3) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var5 = null;
        UiComponent var6 = null;
        int var7 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = fleas.field_A ? 1 : 0;
        try {
          super.updatePointer(param0, param1, param2, (byte) -88);
          var5 = new IntrusiveDequeCursor(this.field_C);
          if (param3 > -85) {
            field_D = (String) null;
          }
          var6 = (UiComponent) (var5.beginForward(-67));
          while (var6 != null) {
            if (var6.isLinked((byte) -54)) {
              var6.updatePointer(this.field_z + param0, param1 + this.field_y, param2, (byte) -123);
              var6 = (UiComponent) (var5.nextForward(-6144));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("gj.I(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_D = "There are several different tiles in Flea Circus, each with a different effect. The effect is normally triggered when a flea touches the tile. Some tiles only work if a flea approaches from the side or top.";
        field_B = new String[]{"By rating", "By win percentage"};
    }
}
