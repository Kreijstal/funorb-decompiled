/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class DequeWidgetContainer extends UiComponent implements WidgetContainerMarker {
    static Sprite[] field_C;
    IntrusiveDeque field_F;
    static int field_D;
    static IntrusiveDeque field_B;
    static String field_E;
    static String field_H;
    static int field_A;
    static int field_G;
    static boolean[] field_I;

    final boolean takeFocus(UiComponent param0, int param1) {
        IntrusiveDequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiComponent var4 = null;
        int var5 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = TorChallenge.field_F ? 1 : 0;
        try {
          var3 = new IntrusiveDequeCursor(this.field_F);
          var4 = (UiComponent) (var3.beginForward(param1));
          while (true) {
            if (var4 == null) {
              return false;
            }
            if (!var4.takeFocus(param0, 0)) {
              var4 = (UiComponent) (var3.nextForward(false));
              continue;
            }
            break;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("kj.RA(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    void drawWidget(int param0, int param1, boolean param2, int param3) {
        int var7 = TorChallenge.field_F ? 1 : 0;
        if (0 == param3 &&
          this.field_q != null) {
          this.field_q.paintWidget((UiComponent) (this), param0, param1, (byte) 97, true);
        }
        IntrusiveDequeCursor var5 = new IntrusiveDequeCursor(this.field_F);
        UiComponent var6 = (UiComponent) (var5.beginBackward(-48));
        while (var6 != null) {
          var6.drawWidget(this.field_i + param0, param1 + this.field_m, false, param3);
          var6 = (UiComponent) (var5.nextBackward((byte) -13));
        }
        if (param2) {
          field_E = (String) null;
        }
    }

    final static boolean pollKeyboardEvent(byte param0) {
        Object var1 = null;
        int var2 = 0;
        Throwable var3 = null;
        boolean stackIn_6_0 = false;
        Throwable decompiledCaughtException = null;
        var1 = ClientClockAndInterfaceSupport.field_d;
        synchronized (var1) {
          if (ConfirmedEmailAvailabilityValidator.field_n == DisplayMode.field_f) {
            return false;
          }
          ModalDialog.field_J = CrossfadingMidiPcmStream.field_C[DisplayMode.field_f];
          CachedArchiveSource.field_m = AchievementStateRequest.field_k[DisplayMode.field_f];
          DisplayMode.field_f = DisplayMode.field_f + 1 & 127;
          var2 = 93 % ((param0 - 48) / 46);
          stackIn_6_0 = true;
        }
        return stackIn_6_0;
    }

    final StringBuilder appendDebugTree(Hashtable param0, int param1, StringBuilder param2, boolean param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(param0, param1, -125, param2)) {
            this.appendDebugProperties(param2, 127, param0, param1);
            this.appendChildDebugTrees(param0, param2, param1, 127);
          }
          if (!param3) {
            DequeWidgetContainer.resetStaticState(7);
          }
          stackIn_6_0 = (StringBuilder) (param2);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("kj.W(");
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
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    final int getMaximumRenderLayer(int param0) {
        int var5 = 0;
        int var6 = TorChallenge.field_F ? 1 : 0;
        int var2 = 0;
        if (param0 != -15000) {
          return 36;
        }
        IntrusiveDequeCursor var3 = new IntrusiveDequeCursor(this.field_F);
        UiComponent var4 = (UiComponent) (var3.beginForward(0));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer(-15000);
          if (var2 < var5) {
            var2 = var5;
          }
          var4 = (UiComponent) (var3.nextForward(false));
        }
        return var2;
    }

    DequeWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.field_F = new IntrusiveDeque();
    }

    final boolean focusNextChild(int param0, UiComponent param1) {
        RuntimeException var3 = null;
        UiComponent var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiComponent var6 = null;
        int var7 = 0;
        StringBuilder var8 = null;
        IntrusiveDequeCursor var9 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 < 70) {
            var8 = (StringBuilder) null;
            this.appendDebugTree((Hashtable) null, -30, (StringBuilder) null, true);
          }
          if (this.field_F.isEmpty(-127)) {
            return false;
          }
          var9 = new IntrusiveDequeCursor(this.field_F);
          var4 = (UiComponent) (var9.beginForward(0));
          while (var4 != null) {
            if (var4.isFocused(94)) {
              var5 = new IntrusiveDequeCursor(this.field_F);
              var5.beginForwardAt(var4, -117);
              var6 = (UiComponent) (var5.nextForward(false));
              while (var6 != null) {
                if (!var6.takeFocus(param1, 0)) {
                  var6 = (UiComponent) (var5.nextForward(false));
                  continue;
                }
                return true;
              }
            }
            var4 = (UiComponent) (var9.nextForward(false));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("kj.DC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final String getTooltipText(boolean param0) {
        IntrusiveDequeCursor var2;
        UiComponent var3;
        String var4;
        int var5;
        var5 = TorChallenge.field_F ? 1 : 0;
        var2 = new IntrusiveDequeCursor(this.field_F);
        if (param0) {
          field_D = -74;
        }
        var3 = (UiComponent) (var2.beginForward(0));
        while (var3 != null) {
          var4 = var3.getTooltipText(param0);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiComponent) (var2.nextForward(false));
        }
        return null;
    }

    final void pointerReleased(int param0, byte param1, UiComponent param2, int param3, int param4, int param5) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var7 = null;
        UiComponent var8_ref_ee = null;
        int var8 = 0;
        int var9 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          var7 = new IntrusiveDequeCursor(this.field_F);
          var8_ref_ee = (UiComponent) (var7.beginForward(0));
          while (var8_ref_ee != null) {
            if (var8_ref_ee.isLinked(11163)) {
              var8_ref_ee.pointerReleased(this.field_i + param0, (byte) 31, param2, param3 + this.field_m, param4, param5);
              var8_ref_ee = (UiComponent) (var7.nextForward(false));
              continue;
            }
            break;
          }
          var8 = -88 % ((-29 - param1) / 39);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_9_0 = runtimeException;
          stackIn_9_1 = new StringBuilder().append("kj.Q(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final boolean isFocused(int param0) {
        if (param0 <= 76) {
          return true;
        }
        return null != this.getFocusedChild((byte) 107) ? true : false;
    }

    final static void attachMouseListeners(byte param0, java.awt.Component param1) {
        try {
          param1.addMouseListener(KeyboardAndLoginSupport.field_b);
          param1.addMouseMotionListener(KeyboardAndLoginSupport.field_b);
          param1.addFocusListener(KeyboardAndLoginSupport.field_b);
          int var2_int = -85 % ((param0 + 48) / 57);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "kj.CC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void appendChildDebugTrees(Hashtable param0, StringBuilder param1, int param2, int param3) {
        StringBuilder discarded$2 = null;
        int var7 = 0;
        StringBuilder discarded$3 = null;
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
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          var5 = new IntrusiveDequeCursor(this.field_F);
          var6 = (UiComponent) (var5.beginForward(0));
          while (var6 != null) {
            discarded$2 = param1.append('\n');
            for (var7 = 0; var7 <= param2; var7++) {
              discarded$3 = param1.append(' ');
            }
            var6.appendDebugTree(param0, param2 + 1, param1, true);
            var6 = (UiComponent) (var5.nextForward(false));
          }
          if (param3 != 127) {
            field_A = 9;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_12_0 = var5_ref;
          stackIn_12_1 = new StringBuilder().append("kj.VB(");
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
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    UiComponent getFocusedChild(byte param0) {
        IntrusiveDequeCursor var2;
        UiComponent var3;
        int var4;
        var4 = TorChallenge.field_F ? 1 : 0;
        var2 = new IntrusiveDequeCursor(this.field_F);
        if (param0 != 107) {
          return (UiComponent) null;
        }
        var3 = (UiComponent) (var2.beginForward(0));
        while (var3 != null) {
          if (var3.isFocused(109)) {
            return var3;
          }
          var3 = (UiComponent) (var2.nextForward(false));
        }
        return null;
    }

    final void addChild(int param0, UiComponent param1) {
        try {
          this.field_F.addLast(param1, param0 - 128);
          if (param0 != 0) {
            StringBuilder var4 = (StringBuilder) null;
            this.appendDebugTree((Hashtable) null, 58, (StringBuilder) null, true);
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "kj.AC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void setBounds(byte param0, int param1, int param2, int param3, int param4) {
        if (param0 < 100) {
          field_H = (String) null;
        }
        super.setBounds((byte) 126, param1, param2, param3, param4);
        this.refreshChildLayouts((byte) 112);
    }

    boolean handleKey(int param0, char param1, byte param2, UiComponent param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        UiComponent var8 = null;
        IntrusiveDequeCursor var9 = null;
        boolean stackIn_15_0 = false;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          var9 = new IntrusiveDequeCursor(this.field_F);
          var8 = (UiComponent) (var9.beginForward(0));
          while (var8 != null) {
            if (var8.isLinked(11163)) {
              if (var8.isFocused(80) &&
                var8.handleKey(param0, param1, (byte) 73, param3)) {
                return true;
              }
              var8 = (UiComponent) (var9.nextForward(false));
              continue;
            }
            break;
          }
          var6 = param0;
          if (var6 == 80) {
            if (IntrusiveDequeCursor.field_c[81]) {
              stackIn_15_0 = this.focusPreviousChild(param3, (byte) -16);
            } else {
              stackIn_15_0 = this.focusNextChild(89, param3);
            }
            return stackIn_15_0;
          }
          if (param2 >= 9) {
            return false;
          }
          field_E = (String) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("kj.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final boolean handleWheel(int param0, int param1, int param2, int param3, UiComponent param4, int param5, int param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiComponent var9 = null;
        int var10 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          var8 = new IntrusiveDequeCursor(this.field_F);
          var9 = (UiComponent) (var8.beginForward(param0));
          while (var9 != null) {
            if (var9.isLinked(11163)) {
              if (var9.isFocused(103) &&
                var9.handleWheel(param0 ^ 0, param1, param2, param3, param4, param5, param6)) {
                return true;
              }
              var9 = (UiComponent) (var8.nextForward(false));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_13_0 = var8_ref;
          stackIn_13_1 = new StringBuilder().append("kj.BB(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    void updatePointer(UiComponent param0, int param1, byte param2, int param3) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var5 = null;
        UiComponent var6 = null;
        int var7 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param2 > -97) {
            this.drawWidget(58, 106, true, -8);
          }
          super.updatePointer(param0, param1, (byte) -100, param3);
          var5 = new IntrusiveDequeCursor(this.field_F);
          var6 = (UiComponent) (var5.beginForward(0));
          while (var6 != null) {
            if (var6.isLinked(11163)) {
              var6.updatePointer(param0, this.field_m + param1, (byte) -111, param3 + this.field_i);
              var6 = (UiComponent) (var5.nextForward(false));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("kj.U(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void blur(int param0) {
        int var4 = TorChallenge.field_F ? 1 : 0;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_F);
        if (param0 != 6064) {
          return;
        }
        UiComponent var3 = (UiComponent) (var2.beginForward(0));
        while (var3 != null) {
          var3.blur(6064);
          var3 = (UiComponent) (var2.nextForward(false));
        }
    }

    private final void refreshChildLayouts(byte param0) {
        int var4 = TorChallenge.field_F ? 1 : 0;
        if (param0 != 112) {
          UiComponent var5 = (UiComponent) null;
          this.focusNextChild(20, (UiComponent) null);
        }
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_F);
        UiComponent var3 = (UiComponent) (var2.beginForward(param0 - 112));
        while (var3 != null) {
          var3.refreshLayout((byte) 113);
          var3 = (UiComponent) (var2.nextForward(false));
        }
    }

    final boolean pointerPressed(int param0, int param1, int param2, int param3, int param4, int param5, UiComponent param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiComponent var9 = null;
        int var10 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          var8 = new IntrusiveDequeCursor(this.field_F);
          if (param2 != -81) {
            return false;
          }
          var9 = (UiComponent) (var8.beginForward(0));
          while (var9 != null) {
            if (var9.isLinked(11163)) {
              if (var9.pointerPressed(param0, param1, -81, param3 + this.field_i, this.field_m + param4, param5, param6)) {
                return true;
              }
              var9 = (UiComponent) (var8.nextForward(false));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_16_0 = var8_ref;
          stackIn_16_1 = new StringBuilder().append("kj.CA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final boolean focusPreviousChild(UiComponent param0, byte param1) {
        RuntimeException var3 = null;
        UiComponent var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiComponent var6 = null;
        int var7 = 0;
        UiComponent var8 = null;
        IntrusiveDequeCursor var9 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (this.field_F.isEmpty(param1 ^ 116)) {
            return false;
          }
          var9 = new IntrusiveDequeCursor(this.field_F);
          if (param1 != -16) {
            var8 = (UiComponent) null;
            this.pointerReleased(-35, (byte) -17, (UiComponent) null, 41, 16, 15);
          }
          var4 = (UiComponent) (var9.beginBackward(-108));
          while (var4 != null) {
            if (var4.isFocused(110)) {
              var5 = new IntrusiveDequeCursor(this.field_F);
              var5.beginBackwardAt(var4, -61);
              var6 = (UiComponent) (var5.nextBackward((byte) -13));
              while (var6 != null) {
                if (var6.takeFocus(param0, 0)) {
                  return true;
                }
                var6 = (UiComponent) (var5.nextBackward((byte) -13));
              }
            }
            var4 = (UiComponent) (var9.nextBackward((byte) -13));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_22_0 = var3;
          stackIn_22_1 = new StringBuilder().append("kj.BC(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
        }
    }

    final static int parseSignedIntInRadix(byte param0, CharSequence param1, int param2) {
        RuntimeException var3 = null;
        CharSequence var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 74) {
            var4 = (CharSequence) null;
            DequeWidgetContainer.parseSignedIntInRadix((byte) 70, (CharSequence) null, 37);
          }
          stackIn_3_0 = EmailAvailabilityResult.parseIntInRadix((byte) 86, true, param2, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("kj.EC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_H = null;
        field_I = null;
        field_E = null;
        field_C = null;
        if (param0 != -10365) {
          field_D = 8;
        }
        field_B = null;
    }

    static {
        field_D = 0;
        field_B = new IntrusiveDeque();
        field_G = -1;
        field_I = new boolean[6];
        field_H = "Sound: ";
        field_A = -1;
        field_E = "Return to game";
    }
}
