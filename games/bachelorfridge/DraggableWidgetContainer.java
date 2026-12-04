/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class DraggableWidgetContainer extends WidgetWrapper {
    static int field_F;
    private int field_C;
    static InterfaceFrameSprites field_I;
    private int field_D;
    private boolean field_G;
    static int field_J;
    private int field_L;
    private boolean field_H;
    private int field_K;

    private DraggableWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetListener param5, UiWidget param6, boolean param7, boolean param8) {
        super(param0, param1, param2, param3, param4, param5);
        this.field_D = 2147483647;
        this.field_K = 2147483647;
        try {
          this.field_H = param7 ? true : false;
          this.child = param6;
          this.field_G = param8 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "raa.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ')');
        }
    }

    final boolean pointerPressed(int param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        int var8_int = 0;
        RuntimeException var8 = null;
        int stackIn_14_0 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -7375) {
            return true;
          }
          var8_int = super.pointerPressed(param0, param1 ^ 0, param2, param3, param4, param5, param6) ? 1 : 0;
          if (var8_int != 0 &&
            this.field_G) {
            return true;
          }
          if (!this.containsPointer(param6, param0, 0, param2, param4)) {
            stackIn_14_0 = var8_int;
            return stackIn_14_0 != 0;
          }
          if (param3 == 1) {
            this.field_L = -param4 + (-this.y + param6);
            WrappedAngleInterpolator.field_b = this;
            this.field_C = param0 - this.x - param2;
          }
          this.field_u = param3;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_17_0 = var8;
          stackIn_17_1 = new StringBuilder().append("raa.L(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param6).append(')').toString());
        }
    }

    final void pointerReleased(int param0, int param1, byte param2, UiWidget param3, int param4, int param5) {
        try {
          super.pointerReleased(param0, param1, param2, param3, param4, param5);
          this.field_u = 0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "raa.H(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static void showProgressStatusCaption(byte param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (param0 != 31) {
          DraggableWidgetContainer.showProgressStatusCaption((byte) 61);
          var1 = BoundedRandomAccessFile.field_e[LobbyPlayerPanelAndNoiseState.field_b];
          if (var1 != -1) {
            PizzaPartyAnimation.field_v = BoardChange.field_k[var1] + "...";
            IntHashTable.field_a = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
            return;
          }
          PizzaPartyAnimation.field_v = BoardChange.field_k[0] + "... " + PizzaArenaTheme.field_g;
          IntHashTable.field_a = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          return;
        }
        var1Lifetime1 = BoundedRandomAccessFile.field_e[LobbyPlayerPanelAndNoiseState.field_b];
        if (var1Lifetime1 != -1) {
          PizzaPartyAnimation.field_v = BoardChange.field_k[var1Lifetime1] + "...";
          IntHashTable.field_a = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          return;
        }
        PizzaPartyAnimation.field_v = BoardChange.field_k[0] + "... " + PizzaArenaTheme.field_g;
        IntHashTable.field_a = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
    }

    final StringBuilder appendDebugTree(Hashtable param0, int param1, byte param2, StringBuilder param3) {
        StringBuilder discarded$64 = null;
        StringBuilder discarded$65 = null;
        RuntimeException var5 = null;
        StringBuilder stackIn_2_0 = null;
        StringBuilder stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 < 20) {
            stackIn_2_0 = (StringBuilder) null;
            return stackIn_2_0;
          }
          if (this.beginDebugTreeEntry(param0, param1, param3, (byte) 98)) {
            this.appendDebugProperties(9, param0, param3, param1);
            this.appendChildDebugTree(param1, param0, param3, 121);
            discarded$64 = param3.append(" revert=").append(this.field_H);
            if (this.field_K != 2147483647 &&
              2147483647 != this.field_D) {
              discarded$65 = param3.append(" to ").append(this.field_K).append(',').append(this.field_D);
            }
          }
          stackIn_8_0 = (StringBuilder) (param3);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("raa.V(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final void layoutChild(int param0) {
        super.layoutChild(param0 ^ 0);
        this.child.setBounds(0, this.height, (byte) 59, this.width, 0);
        this.field_D = this.y;
        this.field_K = this.x;
        if (param0 != -81) {
          this.field_D = 118;
        }
    }

    final void updateMouseOver(int param0, int param1, UiWidget param2, int param3) {
        int stackIn_17_1 = 0;
        int stackIn_18_2 = 0;
        int stackIn_23_1 = 0;
        int stackIn_26_2 = 0;
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        try {
          if ((!(this.child instanceof InteractiveWidget) ||
            ((InteractiveWidget) (this.child)).field_z) &&
            this.field_u == 1) {
            var5_int = CreatureProfileDialog.field_p - (this.field_C + param0);
            var6 = -param1 + (PointerYAndBoardTileState.field_m - this.field_L);
            if (var5_int != this.x ||
              this.y != var6) {
              this.y = var6;
              this.x = var5_int;
              if (this.listener instanceof WidgetDragListener) {
                ((WidgetDragListener) (this.listener)).widgetDragged(param1, (byte) 118, param0, this);
              }
            }
          } else {
            if (this.field_H) {
              if (this.field_K != this.x) {
                var5_int = this.field_K - this.x;
                stackIn_17_1 = this.x;
                if (Math.abs(var5_int) > 2) {
                  stackIn_18_2 = var5_int >> 1;
                } else {
                  if (0 >= var5_int) {
                    stackIn_18_2 = -1;
                  } else {
                    stackIn_18_2 = 1;
                  }
                }
                this.x = stackIn_17_1 + stackIn_18_2;
              }
              if (this.field_D != this.y) {
                var5_int = -this.y + this.field_D;
                stackIn_23_1 = this.y;
                if (Math.abs(var5_int) <= 2) {
                  if (var5_int <= 0) {
                    stackIn_26_2 = -1;
                  } else {
                    stackIn_26_2 = 1;
                  }
                } else {
                  stackIn_26_2 = var5_int >> 1;
                }
                this.y = stackIn_23_1 + stackIn_26_2;
              }
            }
          }
          if (param3 != 20) {
            return;
          }
          super.updateMouseOver(param0, param1, param2, param3 + 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_33_0 = var5;
          stackIn_33_1 = new StringBuilder().append("raa.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 2) {
          return;
        }
        field_I = null;
    }

    static {
    }
}
