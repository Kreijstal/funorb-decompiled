/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class WidgetContainer extends UiWidget implements WidgetContainerMarker {
    static QuickChatParameterType field_z;
    IntrusiveDeque field_y;
    static QuickChatParameterType field_A;

    WidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.field_y = new IntrusiveDeque();
    }

    void drawWidget(int param0, byte param1, int param2, int param3) {
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var7 = stellarshard.field_B;
        try {
          if (param0 == 0 &&
            this.field_u != null) {
            this.field_u.paintWidget(true, param3, param2, (UiWidget) (this), 4549);
          }
          var5 = new IntrusiveDequeCursor(this.field_y);
          var6 = (UiWidget) (var5.last((byte) -83));
          while (var6 != null) {
            var6.drawWidget(param0, (byte) -57, param2 + this.field_k, param3 + this.field_w);
            var6 = (UiWidget) (var5.previous(-49));
            if (var7 != 0) {
              return;
            }
          }
          if (param1 != -57) {
            this.pointerReleased(106, 53, (UiWidget) null, -90, -41, -21);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var5_ref), "g.L(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final boolean isFocused(int param0) {
        RuntimeException var2 = null;
        boolean stackIn_7_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            this.handleWheel(-54, 114, (UiWidget) null, 10, -60, -113, 115);
          }
          stackIn_7_0 = (null != this.getFocusedChild((byte) -45));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "g.R(" + param0 + ')');
        }
    }

    final void pointerReleased(int param0, int param1, UiWidget param2, int param3, int param4, int param5) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var7 = null;
        int var8 = 0;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = stellarshard.field_B;
        try {
          var8 = 42 % ((param1 + 50) / 57);
          var7 = new IntrusiveDequeCursor(this.field_y);
          var9 = (UiWidget) (var7.first((byte) 122));
          while (var9 != null) {
            if (var9.isLinked(48)) {
              var9.pointerReleased(param0, 97, param2, this.field_w + param3, param4 + this.field_k, param5);
              var9 = (UiWidget) (var7.next(true));
              if (var10 == 0) {
                continue;
              }
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_9_0 = runtimeException;
          stackIn_9_1 = new StringBuilder().append("g.U(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final boolean takeFocus(int param0, UiWidget param1) {
        IntrusiveDequeCursor var3 = null;
        UiWidget var4 = null;
        int var5 = 0;
        boolean stackIn_7_0 = false;
        boolean stackIn_15_0 = false;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_6_0;
        RuntimeException var3_ref = null;
        var5 = stellarshard.field_B;
        try {
          var3 = new IntrusiveDequeCursor(this.field_y);
          if (param0 != -2147483648) {
            this.field_y = (IntrusiveDeque) null;
          }
          var4 = (UiWidget) (var3.first((byte) 120));
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (null == var4))) {
            stackOut_6_0 = var4.takeFocus(-2147483648, param1);
            stackIn_15_0 = stackOut_6_0;
            stackIn_7_0 = stackOut_6_0;
            if (var5 == 0) {
              if (stackIn_7_0) {
                return true;
              }
              var4 = (UiWidget) (var3.next(true));
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_15_0 = false;
          }
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("g.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    void updatePointer(int param0, boolean param1, int param2, UiWidget param3) {
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var7 = stellarshard.field_B;
        try {
          super.updatePointer(param0, param1, param2, param3);
          if (param1) {
            this.refreshChildLayouts(111);
          }
          var5 = new IntrusiveDequeCursor(this.field_y);
          var6 = (UiWidget) (var5.first((byte) 126));
          while (null != var6) {
            if (var6.isLinked(48)) {
              var6.updatePointer(this.field_k + param0, false, param2 + this.field_w, param3);
              var6 = (UiWidget) (var5.next(true));
              if (var7 == 0) {
                continue;
              }
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_12_0 = var5_ref;
          stackIn_12_1 = new StringBuilder().append("g.N(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    UiWidget getFocusedChild(byte param0) {
        IntrusiveDequeCursor var2 = null;
        RuntimeException var2_ref = null;
        UiWidget var3 = null;
        int var4 = 0;
        UiWidget stackIn_7_0 = null;
        Object stackIn_10_0 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = stellarshard.field_B;
        try {
          var2 = new IntrusiveDequeCursor(this.field_y);
          var3 = (UiWidget) (var2.first((byte) 123));
          if (param0 != -45) {
            this.focusNextChild((UiWidget) null, (byte) 114);
          }
          while (var3 != null) {
            if (var3.isFocused(0)) {
              stackIn_7_0 = var3;
              return stackIn_7_0;
            }
            var3 = (UiWidget) (var2.next(true));
            if (var4 == 0) {
              continue;
            }
            break;
          }
          stackIn_10_0 = null;
          return (UiWidget) (stackIn_10_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2_ref), "g.BB(" + param0 + ')');
        }
    }

    final boolean handleWheel(int param0, int param1, UiWidget param2, int param3, int param4, int param5, int param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        boolean stackIn_4_0 = false;
        int stackIn_19_0 = 0;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_3_0;
        var10 = stellarshard.field_B;
        try {
          var8 = new IntrusiveDequeCursor(this.field_y);
          var9 = (UiWidget) (var8.first((byte) 125));
          scanLoop1: while (true) {
            if (var9 != null) {
              stackOut_3_0 = var9.isLinked(48);
              stackIn_19_0 = stackOut_3_0 ? 1 : 0;
              stackIn_4_0 = stackOut_3_0;
              if (var10 != 0) {
                break scanLoop1;
              }
              if (stackIn_4_0) {
                if (var9.isFocused(0) &&
                  var9.handleWheel(param0, param1, param2, param3, 90, param5, param6)) {
                  return true;
                }
                var9 = (UiWidget) (var8.next(true));
                continue;
              }
            }
            stackIn_19_0 = param4;
            break;
          }
          if (stackIn_19_0 < 30) {
            WidgetContainer.loadSharedInterfaceText((ResourceArchive) null, 14);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_27_0 = var8_ref;
          stackIn_27_1 = new StringBuilder().append("g.DA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final StringBuilder appendDebugTree(int param0, boolean param1, StringBuilder param2, Hashtable param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_7_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry((byte) 111, param3, param2, param0)) {
            this.appendDebugProperties((byte) 92, param0, param2, param3);
            this.appendChildDebugTrees(param0, (byte) 126, param2, param3);
          }
          if (param1) {
            field_A = (QuickChatParameterType) null;
          }
          stackIn_7_0 = (StringBuilder) (param2);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("g.T(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    boolean handleKey(int param0, int param1, char param2, UiWidget param3) {
        IntrusiveDequeCursor var5 = null;
        RuntimeException var5_ref = null;
        UiWidget var6_ref_rj = null;
        int var6 = 0;
        int var7 = 0;
        boolean stackIn_7_0 = false;
        int stackIn_22_0 = 0;
        boolean stackIn_29_0 = false;
        RuntimeException stackIn_35_0 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_6_0;
        var7 = stellarshard.field_B;
        try {
          var5 = new IntrusiveDequeCursor(this.field_y);
          if (param0 != 29657) {
            this.getMaximumRenderLayer(true);
          }
          var6_ref_rj = (UiWidget) (var5.first((byte) 119));
          scanLoop1: while (true) {
            if (var6_ref_rj != null) {
              stackOut_6_0 = var6_ref_rj.isLinked(48);
              stackIn_22_0 = stackOut_6_0 ? 1 : 0;
              stackIn_7_0 = stackOut_6_0;
              if (var7 != 0) {
                break scanLoop1;
              }
              if (stackIn_7_0) {
                if (var6_ref_rj.isFocused(0) &&
                  var6_ref_rj.handleKey(29657, param1, param2, param3)) {
                  return true;
                }
                var6_ref_rj = (UiWidget) (var5.next(true));
                continue;
              }
            }
            stackIn_22_0 = param1;
            break;
          }
          var6 = stackIn_22_0;
          if (var6 != 80) {
            return false;
          }
          if (!WidgetStyleProperties.field_jb[81]) {
            stackIn_29_0 = this.focusNextChild(param3, (byte) 88);
          } else {
            stackIn_29_0 = this.focusPreviousChild(param3, -8666);
          }
          return stackIn_29_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_35_0 = var5_ref;
          stackIn_35_1 = new StringBuilder().append("g.Q(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_35_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(')').toString());
        }
    }

    final boolean pointerPressed(UiWidget param0, int param1, int param2, int param3, int param4, byte param5, int param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        boolean stackIn_7_0 = false;
        boolean stackIn_17_0 = false;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_6_0;
        var10 = stellarshard.field_B;
        try {
          if (param5 <= 24) {
            return false;
          }
          var8 = new IntrusiveDequeCursor(this.field_y);
          var9 = (UiWidget) (var8.first((byte) 117));
          scanLoop1: while (true) {
            if (var9 != null) {
              stackOut_6_0 = var9.isLinked(48);
              stackIn_17_0 = stackOut_6_0;
              stackIn_7_0 = stackOut_6_0;
              if (var10 != 0) {
                break scanLoop1;
              }
              if (stackIn_7_0) {
                if (var9.pointerPressed(param0, param1, param2, param3, this.field_w + param4, (byte) 59, param6 + this.field_k)) {
                  return true;
                }
                var9 = (UiWidget) (var8.next(true));
                continue;
              }
            }
            stackIn_17_0 = false;
            break;
          }
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_21_0 = var8_ref;
          stackIn_21_1 = new StringBuilder().append("g.P(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    private final void refreshChildLayouts(int param0) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var2 = null;
        UiWidget var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = stellarshard.field_B;
        try {
          var2 = new IntrusiveDequeCursor(this.field_y);
          var3 = (UiWidget) (var2.first((byte) 115));
          while (null != var3) {
            var3.refreshLayout(0);
            var3 = (UiWidget) (var2.next(true));
            if (var4 != 0) {
              return;
            }
          }
          if (param0 > -33) {
            WidgetContainer.clearContainerSupportReferences((byte) 66);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "g.AB(" + param0 + ')');
        }
    }

    final boolean focusNextChild(UiWidget param0, byte param1) {
        IntrusiveDequeCursor var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        UiWidget var5 = null;
        IntrusiveDequeCursor var6 = null;
        UiWidget var7 = null;
        int var8 = 0;
        boolean stackIn_9_0 = false;
        boolean stackIn_15_0 = false;
        boolean stackIn_23_0 = false;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_8_0;
        boolean stackOut_14_0;
        var8 = stellarshard.field_B;
        try {
          if (this.field_y.isEmpty(0)) {
            return false;
          }
          var4 = 73 / ((param1 - 17) / 38);
          var3 = new IntrusiveDequeCursor(this.field_y);
          var5 = (UiWidget) (var3.first((byte) 125));
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var5 == null))) {
            stackOut_8_0 = var5.isFocused(0);
            stackIn_23_0 = stackOut_8_0;
            stackIn_9_0 = stackOut_8_0;
            if (var8 == 0) {
              if (stackIn_9_0) {
                var6 = new IntrusiveDequeCursor(this.field_y);
                var6.startForwardAt(4993, var5);
                var7 = (UiWidget) (var6.next(true));
                while (var7 != null) {
                  stackOut_14_0 = var7.takeFocus(-2147483648, param0);
                  stackIn_23_0 = stackOut_14_0;
                  stackIn_15_0 = stackOut_14_0;
                  if (stackIn_15_0) {
                    return true;
                  }
                  var7 = (UiWidget) (var6.next(true));
                }
              }
              var5 = (UiWidget) (var3.next(true));
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_23_0 = false;
          }
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_27_0 = var3_ref;
          stackIn_27_1 = new StringBuilder().append("g.CB(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void loadSharedInterfaceText(ResourceArchive param0, int param1) {
        class ClientTextLoader {
            RuntimeException stackIn_2617_0;
            StringBuilder stackIn_2617_1;
            String stackIn_2618_2;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            ResourceArchive param0;
            int param1;
            boolean finished;
            ClientTextLoader(ResourceArchive initialParam0, int initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2617_0 = null;
                this.stackIn_2617_1 = null;
                this.stackIn_2618_2 = null;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                StripedProgressWidget.field_y = param0;
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 99, "loginm3");
                if (null != var2) {
                  AchievementRecorder.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(105, "loginm2");
                if (null != var2) {
                  AccountValidationStatus.field_h = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 106, "loginm1");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "idlemessage20min");
                if (null != var2) {
                  CachedArchiveSource.field_p = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 101, "error_js5crc");
                if (var2 != null) {
                  SecondaryNodeQueue.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "error_js5io");
                if (var2 != null) {
                  KeyHandler.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(99, "error_js5connect_full");
                if (null != var2) {
                  MatchingFieldValidator.field_n = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(103, "error_js5connect");
                if (null != var2) {
                  ModalDialog.field_B = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(85, "login_gameupdated");
                if (var2 != null) {
                  DualLinkNode.field_n = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "create_unable");
                if (null != var2) {
                  StandardContentDialog.field_eb = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(105, "create_ineligible");
                if (var2 != null) {
                  ArchiveRequest.field_r = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "usernameprompt");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 121, "passwordprompt");
                if (param1 != 1) {
                  finished = true; return;
                }
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "andagainprompt");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(109, "ticketing_read");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 87, "ticketing_ignore");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 105, "ticketing_oneunread");
                if (var2 != null) {
                  DisplayNameSelectionPanel.field_C = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 123, "ticketing_xunread");
                if (var2 != null) {
                  MouseHandler.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 109, "ticketing_gotowebsite");
                if (null != var2) {
                  SocketConnector.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "ticketing_waitingformessages");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "mu_chat_on");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "mu_chat_friends");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "mu_chat_off");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "mu_chat_lobby");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 91, "mu_chat_public");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "mu_chat_ignore");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 102, "mu_chat_tips");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(121, "mu_chat_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "mu_chat_private");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 114, "mu_x_entered_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "mu_x_joined_your_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(88, "mu_x_entered_other_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 102, "mu_x_left_lobby");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "mu_x_lost_con");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "mu_x_cannot_join_full");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(89, "mu_x_cannot_join_inprogress");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "mu_x_declined_invite");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 116, "mu_x_withdrew_request");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "mu_x_removed");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "mu_x_dropped_out");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "mu_entered_other_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "mu_game_is_full");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "mu_game_has_started");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "mu_you_declined_invite");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 84, "mu_invite_withdrawn");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "mu_request_declined");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "mu_request_withdrawn");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "mu_all_players_have_left");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "mu_lobby_name");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "mu_lobby_rating");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "mu_lobby_friend_add");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "mu_lobby_friend_rm");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(109, "mu_lobby_name_add");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "mu_lobby_name_rm");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "mu_lobby_location");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(85, "mu_gamelist_all_games");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(125, "mu_gamelist_status");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "mu_gamelist_owner");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "mu_gamelist_players");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 104, "mu_gamelist_avg_rating");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "mu_gamelist_options");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(105, "mu_gamelist_elapsed_time");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "mu_play_rated");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "mu_create_unrated");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "mu_options");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 110, "mu_options_whocanjoin");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(103, "mu_options_players");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(100, "mu_options_dontmind");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "mu_options_allow_spectate");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "mu_options_ratedgametype");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 120, "yes");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(85, "no");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 86, "mu_invite_players");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "close");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "add_x_to_friends");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(100, "add_x_to_ignore");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "rm_x_from_friends");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "rm_x_from_ignore");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "send_pm_to_x");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "send_qc_to_x");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 88, "send_pm");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 100, "invite_accept_xs_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "invite_decline_xs_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 98, "join_xs_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 105, "join_request_xs_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(85, "join_withdraw_request_xs_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "mu_gameopt_kick_x_from_this_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "mu_gameopt_withdraw_invite_to_x");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "mu_gameopt_accept_x_into_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "mu_gameopt_reject_x_from_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 106, "mu_gameopt_invite_x_to_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "report_x_for_abuse");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "unable_to_send_message_password_a");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 126, "unable_to_send_message_password_b");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "mu_chat_lobby_show_all");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "mu_chat_lobby_friends_only");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "mu_chat_lobby_friends");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "mu_chat_lobby_hide");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "mu_chat_game_show_all");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(88, "mu_chat_game_friends_only");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "mu_chat_game_friends");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "mu_chat_game_hide");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "mu_chat_pm_show_all");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "mu_chat_pm_friends_only");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 89, "mu_chat_pm_friends");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "mu_chat_invisible_and_silent_mode");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 87, "you_have_been_removed_from_xs_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 125, "your_rating_is_x");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "you_are_on_x_server");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "rated_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "unrated_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "rated_game_tips");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(99, "searching_for_opponent_singular");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 122, "searching_for_opponents_plural");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 93, "find_opponent_singular");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "find_opponents_plural");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "rated_game_tips_setup_singular");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "rated_game_tips_setup_plural");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 107, "waiting_to_start_hint");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "your_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "game_full");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "join_requests_one");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(89, "join_requests_many");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 113, "xs_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 100, "waiting_for_x_to_start_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(125, "game_options_changed");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 99, "players_x_of_y");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(103, "message_lobby");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "quickchat_lobby");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 110, "message_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 94, "message_team");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "quickchat_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 87, "kick");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 115, "inviting_x");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "x_wants_to_join");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "accept");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "reject");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 96, "invite");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(100, "status_concluded");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(100, "status_spectate");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "status_playing");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "status_join");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(89, "status_private");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "status_full");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "players_in_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "you_are_invited_to_xs_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "asking_to_join_xs_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "who_can_join");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 125, "you_can_join");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "you_can_ask_to_join");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "you_cannot_join_in_progress");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "you_can_spectate");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 121, "you_can_not_spectate");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "spectate_xs_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "hide_players_in_xs_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "show_players_in_xs_game");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 101, "connecting_to_friend_server_twoline");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "loading");
                if (var2 != null) {
                  RepeatedCharacterCheck.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(123, "offline");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 124, "multiconst_invite_only");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "multiconst_clan");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 115, "multiconst_friends");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 126, "multiconst_similar_rating");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(85, "multiconst_open");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(105, "no_options_available");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "reportabuse");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "presstabtochat");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "pressf10toquickchat");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "dob_chatdisabled");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 115, "dob_enterforchat");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 110, "tab_hidechattemporarily");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "esc_cancelprivatemessage");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "esc_cancelthisline");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(88, "privatequickchat_from_x");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "privatequickchat_to_x");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 113, "privatechat_blankarea_explanation");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "publicchat_unavailable_ratedgame");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 100, "privatechat_friend_offline");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "privatechat_friend_notlisted");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 107, "chatviewscrolledup");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 101, "thisisrunescapeclan");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 94, "thisisrunescapeclan_notowner");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "runescapeclan");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "rated_membersonly");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 114, "gameopt_membersonly");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "gameopt_1moreratedgame");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "gameopt_moreratedgames");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "gameopt_needrating");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "gameopt_unratedonly");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 121, "gameopt_notunlocked");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "gameopt_cannotbecombined1");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "gameopt_cannotbecombined2");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "gameopt_playernotmember");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "gameopt_younotmember");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "gameopt_playerneedsrating");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "gameopt_youneedrating");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "gameopt_playerneedsratedgames");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "gameopt_youneedratedgames");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 86, "gameopt_playerneeds1ratedgame");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "gameopt_youneed1ratedgame");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(88, "gameopt_playerhasntunlocked");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(125, "gameopt_youhaventunlocked");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "gameopt_trychanging1");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "gameopt_trychanging2");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 125, "gameopt_needchanging1");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "gameopt_needchanging2");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "gameopt_mightchange");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "gameopt_playersdontqualify");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "gameopt_playersdontqualify_selectgametab");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "gameopt_unselectedoptions");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "gameopt_pleaseselectoption1");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(109, "gameopt_pleaseselectoption2");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "gameopt_badnumplayers");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 124, "gameopt_inviteplayers_or_trychanging1");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(105, "gameopt_inviteplayers_or_trychanging2");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "gameopt_novalidcombos");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "gameopt_pleasetrychanging");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "ra_title");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "ra_mutethisplayer");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 92, "ra_suggestmute");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(89, "ra_intro");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 119, "ra_intro_no_name");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "ra_explanation");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(123, "rule_pillar_0");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "rule_0_0");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "rule_0_1");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "rule_0_2");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "rule_0_3");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "rule_0_4");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 122, "rule_0_5");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "rule_pillar_1");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(99, "rule_1_0");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 122, "rule_1_1");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 112, "rule_1_2");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(125, "rule_1_3");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 124, "rule_1_4");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "rule_pillar_2");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 118, "rule_2_0");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(109, "rule_2_1");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 113, "rule_2_2");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "createafreeaccount");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 120, "cancel");
                if (null != var2) {
                  CheckboxRenderer.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "pleaselogintoplay");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "pleaselogin");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 126, "pleaselogin_member");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "invaliduserorpass");
                if (null != var2) {
                  HuffmanTextDecoder.field_f = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(105, "pleasetryagain");
                if (var2 != null) {
                  RegistrationAgreementPane.field_E = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 99, "pleasereenterpass");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "playfreeversion");
                if (var2 != null) {
                  MouseHandlerCleanup.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "reloadgame");
                if (var2 != null) {
                  ObjectCacheEntry.field_s = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "toserverlist");
                if (null != var2) {
                  ClientInputTiming.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "tocustomersupport");
                if (var2 != null) {
                  DisplayMode.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "changedisplayname");
                if (null != var2) {
                  RankingRequestState.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "returntohomepage");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "justplay");
                if (var2 != null) {
                  IndexedSpriteState.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "justplay_excl");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "login");
                if (null != var2) {
                  IntrusiveDeque.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "goback");
                if (null != var2) {
                  ProxySocketConnector.field_h = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "otheroptions");
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 126, "proceed");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "connectingtoserver");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(109, "pleasewait");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "logging_in");
                if (var2 != null) {
                  NameSuggestionsPanel.field_H = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "reconnect");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "backtoerror");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "pleasecheckinternet");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "attemptingtoreconnect");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "connectionlost_reconnecting");
                if (var2 != null) {
                  ArchiveGroupLoadingStatus.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 99, "connectionlost_withreason");
                if (null != var2) {
                  AlphaWidgetContainer.field_F = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "passwordverificationrequired");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "invalidpass");
                if (null != var2) {
                  FrameTimingHistory.field_g = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 127, "retry");
                if (null != var2) {
                  EmailFormatValidator.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "back");
                if (null != var2) {
                  AccountNameValidationResult.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 102, "exitfullscreenmode");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "quittowebsite");
                if (null != var2) {
                  CachedArchiveSource.field_z = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 92, "connectionrestored");
                if (var2 != null) {
                  BoundedRandomAccessFile.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 106, "warning_ifyouquit");
                if (var2 != null) {
                  AchievementUnlockRequest.field_q = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "warning_ifyouquitorleavepage");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "resubscribe_withoutlosing_fs");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 113, "resubscribe_withoutlosing");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "customersupport_withoutlosing_fs");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "customersupport_withoutlosing");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 107, "js5help_withoutlosing_fs");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "js5help_withoutlosing");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "checkinternet_withoutlosing_fs");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "checkinternet_withoutlosing");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(123, "create_intro");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "create_sameaccounttip_unnamed");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "dateofbirthprompt");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "fetchingcountrylist");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(85, "countryprompt");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "countrylisterror");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "theonlypersonalquestions");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 126, "create_submittingdata");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 102, "check");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "create_pleasechooseausername");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 127, "create_usernameblurb");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 106, "checkingavailability");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "checking");
                if (null != var2) {
                  ModalDialog.field_D = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 95, "create_namealreadytaken");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(105, "create_sameaccounttip_named");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "create_nosuggestions");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "create_alternativelygoback");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 114, "create_available");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "create_willnowshowtermsandconditions");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "fetchingterms");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 107, "termserror");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "create_iagree");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "create_idisagree");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(121, "create_pleasescrolldowntoaccept");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(110, "create_linkaddress");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(99, "openinpopupwindow");
                if (var2 != null) {
                  StartupUiState.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "create");
                if (var2 != null) {
                  PendingRankingListRequest.field_k = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 116, "create_pleasechooseapassword");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 99, "create_passwordblurb");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "create_nevergivepassword");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "creatingyouraccount");
                if (null != var2) {
                  IntHashTable.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "create_youmustaccept");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "create_passwordsdifferent");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "create_success");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(125, "day");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 106, "month");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 119, "year");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 90, "monthnames,0");
                if (null != var2) {
                  KeyCodeMap.field_c[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "monthnames,1");
                if (var2 != null) {
                  KeyCodeMap.field_c[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 106, "monthnames,2");
                if (var2 != null) {
                  KeyCodeMap.field_c[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "monthnames,3");
                if (null != var2) {
                  KeyCodeMap.field_c[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "monthnames,4");
                if (null != var2) {
                  KeyCodeMap.field_c[4] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "monthnames,5");
                if (null != var2) {
                  KeyCodeMap.field_c[5] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 92, "monthnames,6");
                if (null != var2) {
                  KeyCodeMap.field_c[6] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "monthnames,7");
                if (var2 != null) {
                  KeyCodeMap.field_c[7] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "monthnames,8");
                if (var2 != null) {
                  KeyCodeMap.field_c[8] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 123, "monthnames,9");
                if (var2 != null) {
                  KeyCodeMap.field_c[9] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 107, "monthnames,10");
                if (var2 != null) {
                  KeyCodeMap.field_c[10] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "monthnames,11");
                if (var2 != null) {
                  KeyCodeMap.field_c[11] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(103, "create_welcome");
                if (null != var2) {
                  TooltipState.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(85, "create_u13_welcome");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "create_createanaccount");
                if (null != var2) {
                  SoundCache.field_g = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "create_username");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 106, "create_displayname");
                if (null != var2) {
                  WidgetStyleProperties.field_I = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "create_password");
                if (null != var2) {
                  LoginHandshakeStage.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(88, "create_password_confirm");
                if (var2 != null) {
                  PendingRankingListRequest.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 119, "create_email");
                if (var2 != null) {
                  ClientShutdown.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(99, "create_email_confirm");
                if (null != var2) {
                  LocalizedTextAndPacketSupport.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "create_age");
                if (var2 != null) {
                  ChatHistory.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "create_u13_email");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 119, "create_u13_email_confirm");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 111, "create_dob");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "create_country");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "create_alternatives_header");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "create_alternatives_select");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 127, "create_suggestions");
                if (null != var2) {
                  DebouncedFieldValidator.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "create_more_suggestions");
                if (null != var2) {
                  MenuAndResultText.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(100, "create_select_alternative");
                if (var2 != null) {
                  KeyboardMappingSupport.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "create_optin_news");
                if (null != var2) {
                  PendingHighscoreSubmission.field_o = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "create_agreeterms");
                if (null != var2) {
                  PendingRankingTableRequest.field_v = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "create_u13terms");
                if (var2 != null) {
                  ChatMessage.field_s = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 119, "login_username_email");
                if (null != var2) {
                  StartupFrameResources.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 113, "login_username");
                if (null != var2) {
                  SecondaryNodeQueue.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "login_email");
                if (null != var2) {
                  HuffmanTextDecoder.field_h = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "login_username_tooltip");
                if (null != var2) {
                  StartupFrameResources.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "login_password_tooltip");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "login_login_tooltip");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "login_create_tooltip");
                if (var2 != null) {
                  DelegatingCanvas.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 124, "login_justplay_tooltip");
                if (null != var2) {
                  LoginCredentialKind.field_f = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(103, "login_back_tooltip");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 84, "login_no_displayname");
                if (null != var2) {
                  FaceNormal.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "create_username_tooltip");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 127, "create_username_hint");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "create_displayname_tooltip");
                if (var2 != null) {
                  IndexedSpriteLoader.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 110, "create_displayname_hint");
                if (null != var2) {
                  VertexNormal.field_h = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 126, "create_password_tooltip");
                if (var2 != null) {
                  ClientException.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 105, "create_password_hint");
                if (var2 != null) {
                  PendingRankingRequest.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "create_password_confirm_tooltip");
                if (var2 != null) {
                  ClientRecordNode.field_t = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 88, "create_email_tooltip");
                if (var2 != null) {
                  AchievementUnlockRequest.field_r = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 92, "create_email_confirm_tooltip");
                if (var2 != null) {
                  MenuRowController.field_m = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 89, "create_age_tooltip");
                if (null != var2) {
                  WidgetStyleProperties.field_B = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 100, "create_optin_news_tooltip");
                if (var2 != null) {
                  FrameTimer.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 103, "create_u13_email_tooltip");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 127, "create_u13_email_confirm_tooltip");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 112, "create_dob_tooltip");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "create_country_tooltip");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "create_optin_tooltip");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "create_continue");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "create_username_unavailable");
                if (var2 != null) {
                  ViewportSizingController.field_p = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 112, "create_username_available");
                if (var2 != null) {
                  MeshDepthBuckets.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(121, "create_alert_namelength");
                if (var2 != null) {
                  OverlayUiTheme.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 104, "create_alert_namechars");
                if (var2 != null) {
                  GameSocketState.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "create_alert_nameleadingspace");
                if (var2 != null) {
                  ViewportSizingController.field_h = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "create_alert_doublespace");
                if (var2 != null) {
                  ClientShutdown.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 123, "create_alert_passchars");
                if (var2 != null) {
                  SessionInputState.field_f = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 90, "create_alert_passrepeated");
                if (null != var2) {
                  LoginInterfaceSupport.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 120, "create_alert_passlength");
                if (null != var2) {
                  FixedPointMath.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(100, "create_alert_passcontainsname");
                if (null != var2) {
                  DialogMessagePane.field_D = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "create_alert_passcontainsemail");
                if (null != var2) {
                  DiskArchiveRequest.field_H = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "create_alert_passcontainsname_partial");
                if (null != var2) {
                  AccountNameAvailabilityValidator.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "create_alert_checkname");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 90, "create_alert_invalidemail");
                if (null != var2) {
                  DualLinkDequeIterator.field_g = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 111, "create_alert_email_unavailable");
                if (null != var2) {
                  WeightedObjectCache.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "create_alert_invaliddate");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "create_alert_invalidage");
                if (null != var2) {
                  DisplayMode.field_g = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(99, "create_alert_yearrange");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "create_alert_mismatch");
                if (null != var2) {
                  PasswordValidator.field_o = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 91, "create_passwordvalid");
                if (null != var2) {
                  StartupFrameResources.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "create_emailvalid");
                if (var2 != null) {
                  FullscreenFrameFactory.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(100, "create_account_success");
                if (null != var2) {
                  IndexedSpriteSheetDecoder.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 102, "invalid_name");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 108, "cannot_add_yourself");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "unable_to_add_friend");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "unable_to_add_ignore");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "unable_to_delete_friend");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 98, "unable_to_delete_ignore");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 98, "friendlistfull");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "friendlistdupe");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 106, "friendnotfound");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "ignorelistfull");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "ignorelistdupe");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "ignorenotfound");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "removeignorefirst");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "removefriendfirst");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "enterfriend_add");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "enterfriend_del");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "enterignore_add");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "enterignore_del");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 110, "text_removed_from_game");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "text_lobby_pleaselogin_free");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "opengl");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 95, "sse");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "purejava");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "waitingfor_graphics");
                if (var2 != null) {
                  AccountTextCharacterCheck.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 95, "waitingfor_models");
                if (var2 != null) {
                  PendingProgressReply.field_o = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "waitingfor_fonts");
                if (var2 != null) {
                  IndexedSpriteSheetDecoder.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(125, "waitingfor_soundeffects");
                if (var2 != null) {
                  SavedRasterState.field_o = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "waitingfor_music");
                if (var2 != null) {
                  PcmResampler.field_f = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(109, "waitingfor_instruments");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "waitingfor_levels");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "waitingfor_extradata");
                if (var2 != null) {
                  MembershipOfferBackdrop.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 107, "waitingfor_languages");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "waitingfor_textures");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 105, "waitingfor_animations");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(109, "loading_graphics");
                if (var2 != null) {
                  LoginIdentifier.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "loading_models");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(125, "loading_fonts");
                if (null != var2) {
                  PendingByteArrayRequest.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 122, "loading_soundeffects");
                if (var2 != null) {
                  WidgetThemeAndTooltipStyle.field_k = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(110, "loading_music");
                if (var2 != null) {
                  MenuSelectionState.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "loading_instruments");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "loading_levels");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 113, "loading_extradata");
                if (var2 != null) {
                  DisplayNameSelectionPanel.field_B = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 107, "loading_languages");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "loading_textures");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 110, "loading_animations");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "unpacking_graphics");
                if (null != var2) {
                  LoginCredentialKind.field_g = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(125, "unpacking_models");
                if (null != var2) {
                  MatchingFieldValidator.field_k = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "unpacking_soundeffects");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "unpacking_music");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "unpacking_levels");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 104, "unpacking_languages");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "unpacking_animations");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "unpacking_toolkit");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 123, "instructions");
                if (var2 != null) {
                  InteractiveWidget.field_C = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 98, "tutorial");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(88, "playtutorial");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "sound_colon");
                if (null != var2) {
                  ProjectileAndImpactEffect.field_h = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "music_colon");
                if (var2 != null) {
                  DropTargetWidgetContainer.field_D = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "fullscreen");
                if (var2 != null) {
                  MenuAndResultText.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "screensize");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "highscores");
                if (var2 != null) {
                  PendingRankingListRequest.field_r = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "rankings");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 90, "achievements");
                if (null != var2) {
                  SocketConnector.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "achievementsthisgame");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(99, "achievementsthissession");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(123, "watchintroduction");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 105, "quit");
                if (null != var2) {
                  PasswordFieldRenderer.field_x = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 111, "login_createaccount");
                if (null != var2) {
                  ContentTransitionDialog.field_T = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "tohighscores");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "returntomainmenu");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 102, "returntopausemenu");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(110, "returntooptionsmenu_notpaused");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 109, "mainmenu");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "pausemenu");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 89, "optionsmenu_notpaused");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "menu");
                if (var2 != null) {
                  QuickChatParameterType.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(125, "selectlevel");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "nextlevel");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(105, "startgame");
                if (null != var2) {
                  DiskCacheWorker.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "newgame");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(88, "resumegame");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 89, "resumetutorial");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 110, "skip");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "skiptutorial");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "skipending");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "restartlevel");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "endtest");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 121, "endgame");
                if (var2 != null) {
                  AgeValidator.field_n = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 95, "endtutorial");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(88, "ok");
                if (null != var2) {
                  AccountDialogState.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 119, "on");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 126, "off");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "previous");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 98, "prev");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(103, "next");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "graphics_colon");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(110, "hotseatmultiplayer");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 114, "entermultiplayerlobby");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 119, "singleplayergame");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "returntogame");
                if (null != var2) {
                  TextFieldRenderer.field_q = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 111, "endgameresign");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "offerdraw");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 93, "canceldraw");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "acceptdraw");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 118, "resign");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 110, "returntolobby");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 92, "cont");
                if (null != var2) {
                  StatefulSpriteWidgetRenderer.field_q = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(100, "continue_spectating");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "messages");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "graphics_fastest");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(103, "graphics_medium");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(123, "graphics_best");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "graphics_directx");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "graphics_opengl");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "graphics_java");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "graphics_quality_high");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(103, "graphics_quality_low");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 89, "graphics_mode");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "graphics_quality");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "mode");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 113, "quality");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 85, "keys");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 126, "objective");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "currentobjective");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "pressescforpausemenu");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(89, "pressescforpausemenuortoskiptutorial");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "pressescforoptionsmenu_doesntpause");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 88, "pressescforoptionsmenu_doesntpause_short");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "powerups");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "latestlevel_suffix");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 115, "unreachedlevel_name");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "unreachedlevel_cannotplayreason");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "unreachedlevel_cannotplayreason_shorter");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(107, "unreachedworld_cannotplayreason");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "memberslevel_name");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "memberslevel_cannotplayreason");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 114, "membersworld_cannotplayreason");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "unreachedlevel_createtip");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "unreachedlevel_createtip_line1");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(99, "unreachedlevel_createtip_line2");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(99, "unreachedlevel_logintip");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "memberslevel_logintip");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "displayname_none");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "levelxofy1");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "levelxofy2");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "levelxofy");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "ingame_level");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "mouseoveranicon");
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "notyetachieved");
                if (null != var2) {
                  ResourceDataSupport.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(121, "achieved");
                if (var2 != null) {
                  AccountCreationResultPanel.field_ob = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 109, "orbpoints");
                if (null != var2) {
                  CheckboxRenderer.field_h = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "orbcoins");
                if (null != var2) {
                  HuffmanTextDecoder.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "orbpoints_colon");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 105, "orbcoins_colon");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(121, "achieved_colon_description");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "secretachievement");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "no_highscores");
                if (var2 != null) {
                  RichTextLayout.field_p = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "hs_name");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 89, "hs_level");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "hs_fromlevel");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "hs_tolevel");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "hs_score");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 86, "hs_end");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "ingame_score");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 90, "score_colon");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 122, "mp_leavegame");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "mp_offerrematch");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "mp_offerrematch_unrated");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "mp_acceptrematch");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "mp_acceptrematch_unrated");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "mp_cancelrematch");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 117, "mp_cancelrematch_unrated");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 94, "mp_rematchnewgame");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "mp_rematchnewgame_unrated");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "mp_x_wantstodraw");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(110, "mp_x_offersrematch");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "mp_x_offersrematch_unrated");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "mp_youofferrematch");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 94, "mp_youofferrematch_unrated");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "mp_youofferdraw");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "mp_youresigned");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "mp_youresigned_rematch");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 87, "mp_x_hasresignedandleft");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "mp_x_hasresigned_rematch");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 117, "mp_x_hasresigned");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "mp_x_hasleft");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(119, "mp_x_haswon");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 88, "mp_youhavewon");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "mp_gamedrawn");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(110, "mp_timeremaining");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 105, "mp_x_turn");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "mp_yourturn");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "gameover");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "mp_hidechat");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 121, "mp_showchat_nounread");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "mp_showchat_unread1");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(121, "mp_showchat_unread2");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 125, "click_to_quickchat");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(110, "autorespond");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "quickchat_help");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "quickchat_help_title");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(106, "quickchat_shortcut_help,0");
                if (null != var2) {
                  BoundedRandomAccessFile.field_f[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "quickchat_shortcut_help,1");
                if (var2 != null) {
                  BoundedRandomAccessFile.field_f[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "quickchat_shortcut_help,2");
                if (null != var2) {
                  BoundedRandomAccessFile.field_f[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "quickchat_shortcut_help,3");
                if (var2 != null) {
                  BoundedRandomAccessFile.field_f[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 1), var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "quickchat_shortcut_help,4");
                if (null != var2) {
                  BoundedRandomAccessFile.field_f[4] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "quickchat_shortcut_help,5");
                if (null != var2) {
                  BoundedRandomAccessFile.field_f[5] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 107, "quickchat_shortcut_keys,0");
                if (var2 != null) {
                  MembershipScreenshotPreview.field_a[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 84, "quickchat_shortcut_keys,1");
                if (var2 != null) {
                  MembershipScreenshotPreview.field_a[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 1), var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "quickchat_shortcut_keys,2");
                if (null != var2) {
                  MembershipScreenshotPreview.field_a[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "quickchat_shortcut_keys,3");
                if (var2 != null) {
                  MembershipScreenshotPreview.field_a[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "quickchat_shortcut_keys,4");
                if (var2 != null) {
                  MembershipScreenshotPreview.field_a[4] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(123, "quickchat_shortcut_keys,5");
                if (null != var2) {
                  MembershipScreenshotPreview.field_a[5] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "keychar_the_character_under_questionmark");
                if (null != var2) {
                  ChatHistory.decodeCp1252Byte(-128, var2[0]);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "rating_noratings");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 84, "rating_rating");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(121, "rating_played");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "rating_won");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "rating_lost");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "rating_drawn");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 112, "benefits_fullscreen");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "benefits_noadverts");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "benefits_price");
                if (var2 != null) {
                  AchievementRecorder.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "members_expansion_benefits,0");
                if (var2 != null) {
                  StrongObjectCacheEntry.field_x[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "members_expansion_benefits,1");
                if (var2 != null) {
                  StrongObjectCacheEntry.field_x[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "members_expansion_benefits,2");
                if (null != var2) {
                  StrongObjectCacheEntry.field_x[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "members_expansion_price_top");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "members_expansion_price_bottom");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "reconnect_lost_seq,0");
                if (null != var2) {
                  WeightedObjectCache.field_e[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "reconnect_lost_seq,1");
                if (var2 != null) {
                  WeightedObjectCache.field_e[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 123, "reconnect_lost_seq,2");
                if (var2 != null) {
                  WeightedObjectCache.field_e[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 106, "reconnect_lost_seq,3");
                if (var2 != null) {
                  WeightedObjectCache.field_e[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "reconnect_lost");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(101, "reconnect_restored");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(110, "reconnect_please_check");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(123, "reconnect_wait");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "reconnect_retry");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "reconnect_resume");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "reconnect_or");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "reconnect_exitfs");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "reconnect_exitfs_quit");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "reconnect_quit");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(89, "reconnect_check_fs");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "reconnect_check_nonfs");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "fs_accept_beforeaccept");
                if (var2 != null) {
                  AlphaWidgetContainer.field_B = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "fs_button_accept");
                if (var2 != null) {
                  LoginIdentifier.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "fs_accept_afteraccept");
                if (var2 != null) {
                  ProjectileAndImpactEffect.field_i = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(85, "fs_button_cancel");
                if (var2 != null) {
                  ArchiveProvider.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(88, "fs_accept_aftercancel");
                if (var2 != null) {
                  MembershipOfferUi.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "fs_accept_countdown_sing");
                if (var2 != null) {
                  PendingByteArrayRequest.field_q = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "fs_accept_countdown_pl");
                if (var2 != null) {
                  DraggableWidgetContainer.field_K = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "fs_nonmember");
                if (null != var2) {
                  ValidationStatusIcon.field_G = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "fs_button_close");
                if (var2 != null) {
                  AccountDialogInput.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "fs_button_members");
                if (null != var2) {
                  AgeValidator.field_l = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 109, "fs_unavailable");
                if (null != var2) {
                  ModalDialogHost.field_E = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "fs_unavailable_try_signed_applet");
                if (var2 != null) {
                  StrongObjectCacheEntry.field_D = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 125, "fs_focus");
                if (var2 != null) {
                  MeshFaceMaterial.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "fs_focus_or_resolution");
                if (null != var2) {
                  DraggableWidgetContainer.field_B = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "fs_timeout");
                if (var2 != null) {
                  SliderRenderer.field_k = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "fs_button_tryagain");
                if (var2 != null) {
                  CipheredBitPacketBuffer.field_v = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(123, "graphics_ui_fs_countdown");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(89, "mb_caption_title");
                if (null != var2) {
                  QuickChatParameterType.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(97, "mb_including_gamename");
                if (var2 != null) {
                  ClientException.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "mb_full_access_1");
                if (null != var2) {
                  NetworkArchiveRequest.field_E = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(91, "mb_full_access_2");
                if (var2 != null) {
                  MenuAndResultText.field_c = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(94, "mb_achievement_count_1");
                if (null != var2) {
                  ChatHistory.field_a = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "mb_achievement_count_2");
                if (var2 != null) {
                  NetworkGameClient.field_t = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "mb_exclusive_1");
                if (var2 != null) {
                  FlightControlTextAndShipSprites.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 92, "mb_exclusive_2");
                if (var2 != null) {
                  SocketConnector.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "me_extra_benefits");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(99, "hs_friend_tip");
                if (null != var2) {
                  RegistrationAgreementPane.field_C = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(121, "hs_friend_tip_multi");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(110, "hs_mode_name,0");
                if (var2 != null) {
                  QuickChatPhrase.field_w[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "hs_mode_name,1");
                if (null != var2) {
                  QuickChatPhrase.field_w[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 120, "hs_mode_name,2");
                if (null != var2) {
                  QuickChatPhrase.field_w[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(111, "rating_mode_name,0");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_c[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(96, "rating_mode_name,1");
                if (var2 != null) {
                  IntrusiveDequeCursor.field_c[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 106, "rating_mode_long_name,0");
                if (var2 != null) {
                  RankingRequestState.field_a[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "rating_mode_long_name,1");
                if (var2 != null) {
                  RankingRequestState.field_a[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "graphics_config_fixed_size");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "graphics_config_resizable");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 100, "graphics_config_fullscreen");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "graphics_config_done");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 97, "graphics_config_apply");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "graphics_config_title");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "graphics_config_instruction");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "graphics_config_need_memory");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "pleasewait_dotdotdot");
                if (var2 != null) {
                  ContentTransitionDialog.field_W = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "serviceunavailable");
                if (null != var2) {
                  MenuRowController.field_d = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 105, "createtouse");
                if (var2 != null) {
                  AchievementRecorder.field_e = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "achievementsoffline");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 ^ 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "warning");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(122, "DEFAULT_PLAYER_NAME");
                if (null != var2) {
                  Bzip2State.field_k = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "mustlogin1");
                if (var2 != null) {
                  GameFontResources.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "mustlogin2,1");
                if (var2 != null) {
                  AccountDialogInput.field_c[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 1), var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(93, "mustlogin2,2");
                if (null != var2) {
                  AccountDialogInput.field_c[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "mustlogin2,3");
                if (null != var2) {
                  AccountDialogInput.field_c[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(112, "mustlogin2,4");
                if (null != var2) {
                  AccountDialogInput.field_c[4] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(92, "mustlogin2,5");
                if (var2 != null) {
                  AccountDialogInput.field_c[5] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "mustlogin2,6");
                if (null != var2) {
                  AccountDialogInput.field_c[6] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 1), var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(114, "mustlogin2,7");
                if (var2 != null) {
                  AccountDialogInput.field_c[7] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 1), var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "mustlogin3,1");
                if (var2 != null) {
                  KeyboardMappingSupport.field_a[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(104, "mustlogin3,2");
                if (var2 != null) {
                  KeyboardMappingSupport.field_a[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "mustlogin3,3");
                if (null != var2) {
                  KeyboardMappingSupport.field_a[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(105, "mustlogin3,4");
                if (var2 != null) {
                  KeyboardMappingSupport.field_a[4] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "mustlogin3,5");
                if (var2 != null) {
                  KeyboardMappingSupport.field_a[5] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 1), var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 94, "mustlogin3,6");
                if (var2 != null) {
                  KeyboardMappingSupport.field_a[6] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(127, "mustlogin3,7");
                if (var2 != null) {
                  KeyboardMappingSupport.field_a[7] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 97, "discard");
                if (null != var2) {
                  GameConnectionSetup.field_b = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(87, "mustlogin4,1");
                if (var2 != null) {
                  ImageProducerRasterBuffer.field_h[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(105, "mustlogin4,2");
                if (null != var2) {
                  ImageProducerRasterBuffer.field_h[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 1), var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(108, "mustlogin4,3");
                if (var2 != null) {
                  ImageProducerRasterBuffer.field_h[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(95, "mustlogin4,4");
                if (null != var2) {
                  ImageProducerRasterBuffer.field_h[4] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(100, "mustlogin4,5");
                if (null != var2) {
                  ImageProducerRasterBuffer.field_h[5] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 1), var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(124, "mustlogin4,6");
                if (null != var2) {
                  ImageProducerRasterBuffer.field_h[6] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "mustlogin4,7");
                if (var2 != null) {
                  ImageProducerRasterBuffer.field_h[7] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(113, "mustlogin_notloggedin");
                if (var2 != null) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(116, "mustlogin_alternate,1");
                if (null != var2) {
                  FrameTimer.field_a[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 113, "mustlogin_alternate,2");
                if (var2 != null) {
                  FrameTimer.field_a[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 112, "mustlogin_alternate,3");
                if (var2 != null) {
                  FrameTimer.field_a[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(118, "mustlogin_alternate,4");
                if (null != var2) {
                  FrameTimer.field_a[4] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(115, "mustlogin_alternate,5");
                if (var2 != null) {
                  FrameTimer.field_a[5] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(98, "mustlogin_alternate,6");
                if (null != var2) {
                  FrameTimer.field_a[6] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 1), var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(86, "mustlogin_alternate,7");
                if (var2 != null) {
                  FrameTimer.field_a[7] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 120, "subscription_cost_monthly,0");
                if (null != var2) {
                  IterableNodeHashTable.field_a[0] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 86, "subscription_cost_monthly,1");
                if (null != var2) {
                  IterableNodeHashTable.field_a[1] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(109, "subscription_cost_monthly,2");
                if (var2 != null) {
                  IterableNodeHashTable.field_a[2] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 101, "subscription_cost_monthly,3");
                if (var2 != null) {
                  IterableNodeHashTable.field_a[3] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 89, "subscription_cost_monthly,4");
                if (var2 != null) {
                  IterableNodeHashTable.field_a[4] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(100, "subscription_cost_monthly,5");
                if (var2 != null) {
                  IterableNodeHashTable.field_a[5] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(120, "subscription_cost_monthly,6");
                if (null != var2) {
                  IterableNodeHashTable.field_a[6] = GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(126, "subscription_cost_monthly,7");
                if (var2 != null) {
                  IterableNodeHashTable.field_a[7] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(125, "subscription_cost_monthly,8");
                if (null != var2) {
                  IterableNodeHashTable.field_a[8] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(117, "subscription_cost_monthly,9");
                if (null != var2) {
                  IterableNodeHashTable.field_a[9] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 ^ 86, "subscription_cost_monthly,10");
                if (var2 != null) {
                  IterableNodeHashTable.field_a[10] = GuestPlayConfirmationForm.decodeCp1252Bytes(ClientClock.bitwiseXor(param1, 1), var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(102, "subscription_cost_monthly,11");
                if (null != var2) {
                  IterableNodeHashTable.field_a[11] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(param1 + 88, "subscription_cost_monthly,12");
                if (null != var2) {
                  IterableNodeHashTable.field_a[12] = GuestPlayConfirmationForm.decodeCp1252Bytes(0, var2);
                }
                var2 = LocalizedTextAndPacketSupport.readNamedGameTextBytes(90, "sentence_separator");
                if (null != var2) {
                  GuestPlayConfirmationForm.decodeCp1252Bytes(param1 - 1, var2);
                }
                StripedProgressWidget.field_y = null;
                finished = true; return;
            }
            void run() {
                try {
                  loadLoginLobbyAndChatText();
                  if (finished) return;
                  loadAccountFormsAndLoadingText();
                  if (finished) return;
                  loadMatchDisplayAndMembershipText();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2617_0 = (RuntimeException) (var2_ref);
                  stackIn_2617_1 = new StringBuilder().append("g.UA(");
                  if (param0 == null) {
                    stackIn_2618_2 = "null";
                  } else {
                    stackIn_2618_2 = "{...}";
                  }
                  throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_2617_0), ((StringBuilder) (Object) stackIn_2617_1).append(stackIn_2618_2).append(',').append(param1).append(')').toString());
                }
            }
        }
        ClientTextLoader decompiledBody = new ClientTextLoader(param0, param1);
        decompiledBody.run();
    }

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4 ^ 0);
        if (param4 != 23987) {
          return;
        }
        try {
          this.refreshChildLayouts(param4 ^ -24025);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "g.CA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final void appendChildDebugTrees(int param0, byte param1, StringBuilder param2, Hashtable param3) {
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        int var8 = 0;
        int stackIn_13_0 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = stellarshard.field_B;
        try {
          var5 = new IntrusiveDequeCursor(this.field_y);
          var6 = (UiWidget) (var5.first((byte) 115));
          scanLoop1: while (true) {
            if (null != var6) {
              discarded$2 = param2.append('\n');
              stackIn_13_0 = 0;
              if (var8 != 0) {
                break scanLoop1;
              }
              var7 = stackIn_13_0;
              while (var7 <= param0) {
                discarded$3 = param2.append(' ');
                var7++;
              }
              var6.appendDebugTree(param0 + 1, false, param2, param3);
              var6 = (UiWidget) (var5.next(true));
              continue scanLoop1;
            }
            stackIn_13_0 = param1;
            break;
          }
          if (stackIn_13_0 <= 111) {
            this.pointerReleased(62, 110, (UiWidget) null, -48, -92, -28);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_20_0 = runtimeException;
          stackIn_20_1 = new StringBuilder().append("g.SA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final void blur(boolean param0) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var2 = null;
        UiWidget var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = stellarshard.field_B;
        try {
          var2 = new IntrusiveDequeCursor(this.field_y);
          if (!param0) {
            this.handleWheel(-114, -125, (UiWidget) null, -28, 57, -83, 71);
          }
          var3 = (UiWidget) (var2.first((byte) 120));
          while (var3 != null) {
            var3.blur(true);
            var3 = (UiWidget) (var2.next(true));
            if (var4 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "g.V(" + param0 + ')');
        }
    }

    final String getTooltipText(int param0) {
        IntrusiveDequeCursor var2 = null;
        RuntimeException var2_ref = null;
        UiWidget var3 = null;
        String var4 = null;
        int var5 = 0;
        String stackIn_11_0 = null;
        Object stackIn_14_0 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = stellarshard.field_B;
        try {
          if (param0 != 3690) {
            field_z = (QuickChatParameterType) null;
          }
          var2 = new IntrusiveDequeCursor(this.field_y);
          var3 = (UiWidget) (var2.first((byte) 122));
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var3 == null))) {
            var4 = var3.getTooltipText(param0 ^ 0);
            stackIn_14_0 = null;
            if (var5 == 0) {
              if (stackIn_14_0 != var4) {
                stackIn_11_0 = var4;
                return stackIn_11_0;
              }
              var3 = (UiWidget) (var2.next(true));
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_14_0 = null;
          }
          return (String) (stackIn_14_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2_ref), "g.O(" + param0 + ')');
        }
    }

    final void addChild(int param0, UiWidget param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_y.addLast(-48, param1);
          if (param0 != 4) {
            this.field_y = (IntrusiveDeque) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("g.TA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final boolean focusPreviousChild(UiWidget param0, int param1) {
        IntrusiveDequeCursor var3 = null;
        UiWidget var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        boolean stackIn_10_0 = false;
        boolean stackIn_19_0 = false;
        boolean stackIn_28_0 = false;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_9_0;
        boolean stackOut_18_0;
        RuntimeException var3_ref = null;
        var7 = stellarshard.field_B;
        try {
          if (param1 != -8666) {
            this.getFocusedChild((byte) -111);
          }
          if (this.field_y.isEmpty(0)) {
            return false;
          }
          var3 = new IntrusiveDequeCursor(this.field_y);
          var4 = (UiWidget) (var3.last((byte) -120));
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var4 == null))) {
            stackOut_9_0 = var4.isFocused(0);
            stackIn_28_0 = stackOut_9_0;
            stackIn_10_0 = stackOut_9_0;
            if (var7 == 0) {
              if (stackIn_10_0) {
                var5 = new IntrusiveDequeCursor(this.field_y);
                var5.startBackwardAt(-25888, var4);
                var6 = (UiWidget) (var5.previous(69));
                while (var6 != null) {
                  stackOut_18_0 = var6.takeFocus(-2147483648, param0);
                  stackIn_28_0 = stackOut_18_0;
                  stackIn_19_0 = stackOut_18_0;
                  if (stackIn_19_0) {
                    return true;
                  }
                  var6 = (UiWidget) (var5.previous(106));
                }
              }
              var4 = (UiWidget) (var3.previous(103));
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_28_0 = false;
          }
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_32_0 = var3_ref;
          stackIn_32_1 = new StringBuilder().append("g.WA(");
          if (param0 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearContainerSupportReferences(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_A = null;
          if (param0 <= 105) {
            field_A = (QuickChatParameterType) null;
          }
          field_z = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "g.VA(" + param0 + ')');
        }
    }

    final int getMaximumRenderLayer(boolean param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        IntrusiveDequeCursor var3 = null;
        UiWidget var4 = null;
        int var5 = 0;
        int var6 = 0;
        int stackIn_3_0 = 0;
        IntrusiveDequeCursor stackIn_14_0 = null;
        boolean stackIn_15_1 = false;
        int stackIn_17_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var6 = stellarshard.field_B;
        try {
          if (param0) {
            stackIn_3_0 = -32;
            return stackIn_3_0;
          }
          var2_int = 0;
          var3 = new IntrusiveDequeCursor(this.field_y);
          var4 = (UiWidget) (var3.first((byte) 116));
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var4 == null))) {
            var5 = var4.getMaximumRenderLayer(false);
            stackIn_17_0 = ~var2_int;
            if (var6 == 0) {
              if (stackIn_17_0 > ~var5) {
                var2_int = var5;
              }
              stackIn_14_0 = var3;
              stackIn_15_1 = !(param0);
              var4 = (UiWidget) (((IntrusiveDequeCursor) (Object) stackIn_14_0).next(stackIn_15_1));
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_17_0 = var2_int;
          }
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "g.NA(" + param0 + ')');
        }
    }

    static {
        field_z = new QuickChatParameterType(4, 1, 1, 1);
        field_A = new QuickChatParameterType(6, 0, 4, 2);
    }
}
