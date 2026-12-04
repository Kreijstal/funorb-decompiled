/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class UiWidget extends IntrusiveNode {
    int field_l;
    TextLayout field_m;
    WidgetRenderer field_e;
    int field_q;
    boolean field_g;
    String field_k;
    int field_i;
    String field_f;
    WidgetEventListener field_o;
    int field_n;
    int field_h;
    int field_p;
    int field_j;

    void pointerReleased(int param0, int param1, int param2, int param3, UiWidget param4, byte param5) {
        try {
          this.field_i = 0;
          if (param5 != 91) {
            this.getTooltipText((byte) 76);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ea.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    StringBuilder appendDebugTree(StringBuilder param0, int param1, int param2, Hashtable param3) {
        String stackIn_10_2 = null;
        String stackIn_13_2 = null;
        try {
          if (param1 != 32462) {
            this.containsPointer(-29, -8, 103, 5, 81);
          }
          if (this.beginDebugTreeEntry(param0, param2, false, param3)) {
            this.appendDebugProperties(param0, 0, param3, param2);
          }
          StringBuilder stackIn_6_0 = (StringBuilder) (param0);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var5;
          StringBuilder stackIn_9_1 = new StringBuilder().append("ea.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          StringBuilder stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final boolean beginDebugTreeEntry(StringBuilder param0, int param1, boolean param2, Hashtable param3) {
        String stackIn_11_2 = null;
        String stackIn_14_2 = null;
        try {
          if (param2) {
            return true;
          }
          if (param3.containsKey(this)) {
            StringBuilder discarded$1 = param0.append("<circular [0x").append(Integer.toHexString(this.hashCode())).append("]>");
            return false;
          }
          param3.put(this, this);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var5;
          StringBuilder stackIn_10_1 = new StringBuilder().append("ea.L(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          StringBuilder stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    void blur(int param0) {
        if (param0 != 7398) {
          this.processPointerInput(75, true, 115, true);
        }
    }

    final boolean containsPointer(int param0, int param1, int param2, int param3, int param4) {
        if (param2 >= -17) {
          this.field_p = -80;
          if (param4 < this.field_p + param3) {
            return false;
          }
          if (param0 < this.field_h + param1) {
            return false;
          }
          if (this.field_p + (param3 + this.field_q) <= param4) {
            return false;
          }
          if (param0 >= this.field_h + param1 + this.field_n) {
            return false;
          }
          return true;
        }
        if (param4 < this.field_p + param3) {
          return false;
        }
        if (param0 < this.field_h + param1) {
          return false;
        }
        boolean stackIn_18_0 = (this.field_p + (param3 + this.field_q) > param4) && (param0 < this.field_h + param1 + this.field_n);
        return stackIn_18_0;
    }

    int getMaximumRenderLayer(int param0) {
        if (param0 != 0) {
          this.field_q = -15;
          return 0;
        }
        return 0;
    }

    UiWidget(String param0, WidgetEventListener param1) {
        this(param0, ArchiveRequest.field_n.field_k, param1);
    }

    boolean takeFocus(UiWidget param0, byte param1) {
        String stackIn_7_2 = null;
        try {
          if (param1 == -42) {
            return false;
          }
          this.field_e = (WidgetRenderer) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var3;
          StringBuilder stackIn_6_1 = new StringBuilder().append("ea.U(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    boolean pointerPressed(int param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        String stackIn_11_2 = null;
        try {
          if (this.containsPointer(param6, param4, -68, param1, param2)) {
            this.field_i = param3;
          }
          if (param0 == 34) {
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var8 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var8;
          StringBuilder stackIn_10_1 = new StringBuilder().append("ea.O(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param6).append(')').toString());
        }
    }

    final void drawAllLayers(int param0, int param1, int param2) {
        boolean var6 = (AceOfSkies.obfuscationControl);
        int var4 = this.getMaximumRenderLayer(param1 + param1);
        int var5_int = 0;
        while (var5_int <= var4) {
          this.drawWidget((byte) 81, var5_int, param2, param0);
          var5_int++;
          if (!var6) {
            continue;
          }
          break;
        }
        String var5 = PasswordValidator.getVisibleTooltipText((byte) -125);
        if (var5 != null) {
          ArchiveRequest.field_n.drawTooltip(10066329, var5, SpriteState.field_o, AccountTermsNoticeState.field_c);
        }
    }

    final static String decodeCp1252Bytes(int param0, byte[] param1) {
        String stackIn_8_2 = null;
        try {
          if (param0 == 0) {
            String stackIn_4_0 = SocketArchiveNetworkClient.decodeCp1252String(51, param1.length, 0, param1);
            return stackIn_4_0;
          }
          String stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var2;
          StringBuilder stackIn_7_1 = new StringBuilder().append("ea.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    void updatePointer(byte param0, UiWidget param1, int param2, int param3) {
        int stackIn_5_1 = 0;
        String stackIn_17_2 = null;
        try {
          boolean var5_int = (this.containsPointer(HardwareUnlitEffect.field_g, param2, -98, param3, EndGameCaptionState.field_b));
          if (param0 <= 13) {
            this.processPointerInput(117, true, 91, true);
          }
          boolean stackIn_4_0 = this.field_g;
          stackIn_5_1 = ((var5_int)) ? (0) : (1);
          if ((stackIn_4_0 ? 1 : 0) == stackIn_5_1) {
            boolean stackIn_10_1 = ((var5_int));
            this.field_g = stackIn_10_1;
            if (this.field_o != null &&
              this.field_o instanceof WidgetHoverListener) {
              ((WidgetHoverListener) (this.field_o)).onWidgetHoverChanged(this, (byte) -58, (var5_int));
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_16_0 = var5;
          StringBuilder stackIn_16_1 = new StringBuilder().append("ea.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    void drawWidget(byte param0, int param1, int param2, int param3) {
        if (param1 != 0) {
          if (param0 > 64) {
            return;
          }
          this.field_p = 100;
          return;
        }
        if (null == this.field_e) {
          if (param0 > 64) {
            return;
          }
          this.field_p = 100;
          return;
        }
        this.field_e.paintWidget(true, -7592, param3, this, param2);
        if (param0 > 64) {
          return;
        }
        this.field_p = 100;
    }

    final void refreshLayout(boolean param0) {
        this.setBounds(this.field_n, this.field_p, this.field_h, this.field_q, (byte) 126);
        if (param0) {
          this.field_f = (String) null;
        }
    }

    void setBounds(int param0, int param1, int param2, int param3, byte param4) {
        this.field_q = param3;
        this.field_n = param0;
        this.field_h = param2;
        if (param4 <= 122) {
          return;
        }
        this.field_p = param1;
    }

    public final String toString() {
        return this.appendDebugTree(new StringBuilder(), 32462, 0, new Hashtable()).toString();
    }

    final void appendDebugProperties(StringBuilder param0, int param1, Hashtable param2, int param3) {
        String stackIn_23_2 = null;
        String stackIn_26_2 = null;
        try {
          StringBuilder discarded$0 = param0.append(this.getClass().getName()).append("[0x").append(Integer.toHexString(this.hashCode())).append("] @").append(this.field_p).append(",").append(this.field_h).append(" ").append(this.field_q).append("x").append(this.field_n);
          if (this.field_f != null) {
            StringBuilder discarded$1 = param0.append(" text=\"").append(this.field_f).append('"');
          }
          if (this.field_g) {
            StringBuilder discarded$2 = param0.append(" mouseover");
          }
          if (this.isFocused(28660)) {
            StringBuilder discarded$3 = param0.append(" focused");
          }
          if (param1 != 0) {
            this.field_m = (TextLayout) null;
          }
          if (this.field_e != null) {
            StringBuilder discarded$4 = param0.append(" renderer=");
            if (!(this.field_e instanceof UiWidget)) {
              StringBuilder discarded$5 = param0.append(this.field_e);
            } else {
              param0 = this.appendDebugTree(param0, param1 + 32462, 1 + param3, param2);
            }
          }
          if (null != this.field_o) {
            StringBuilder discarded$6 = param0.append(" listener=");
            if (!(this.field_o instanceof UiWidget)) {
              StringBuilder discarded$7 = param0.append(this.field_o);
            } else {
              param0 = this.appendDebugTree(param0, 32462, 1 + param3, param2);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_22_0 = var5;
          StringBuilder stackIn_22_1 = new StringBuilder().append("ea.K(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          StringBuilder stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param3).append(')').toString());
        }
    }

    boolean isFocused(int param0) {
        if (param0 != 28660) {
          this.field_p = -18;
          return false;
        }
        return false;
    }

    String getTooltipText(byte param0) {
        if (param0 > -41) {
          return (String) null;
        }
        return !this.field_g ? null : this.field_k;
    }

    final boolean processPointerInput(int param0, boolean param1, int param2, boolean param3) {
        Object stackIn_50_0;
        Object stackIn_50_6;
        boolean stackIn_50_7;
        this.updatePointer((byte) 68, this, param0, param2);
        if (!param1) {
          return true;
        }
        boolean var5 = (this.isFocused(28660));
        if (!param3) {
          if (var5 &&
            OpenGlShaderObject.pressedMouseButton != 0) {
            this.blur(7398);
          }
          QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
          TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
          return param3;
        }
        if (AccountInputAndTooltipState.field_e == 0) {
          if (OpenGlShaderObject.pressedMouseButton == 0) {
            if (RendererContextState.heldMouseButton != 0) {
              QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
              TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
              return param3;
            }
            if (QueuedGameValueRequest.field_g == 0) {
              QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
              TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
              return param3;
            }
            this.pointerReleased(param2, param0, HardwareUnlitEffect.field_g, EndGameCaptionState.field_b, this, (byte) 91);
            DraggableWidgetContainer var7 = ActiveWidgetDragState.field_a;
            if (var7 != null) {
              if (var7.field_o instanceof WidgetDropListener) {
                ((WidgetDropListener) (var7.field_o)).widgetDropped(var7, -16073, (DropTargetWidgetContainer) null);
              }
              ActiveWidgetDragState.field_a = null;
            }
            QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
            TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
            return param3;
          }
          if (this.pointerPressed(34, param2, PasswordInstructionsAndReloadLabels.field_c, OpenGlShaderObject.pressedMouseButton, param0, this, AppletCookieAndAudioGroupSupport.field_a)) {
            param3 = false;
          } else if (var5) {
            this.blur(7398);
            if (RendererContextState.heldMouseButton != 0) {
              QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
              TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
              return param3;
            }
            if (QueuedGameValueRequest.field_g == 0) {
              QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
              TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
              return param3;
            }
            this.pointerReleased(param2, param0, HardwareUnlitEffect.field_g, EndGameCaptionState.field_b, this, (byte) 91);
            DraggableWidgetContainer var8 = ActiveWidgetDragState.field_a;
            if (var8 != null) {
              if (var8.field_o instanceof WidgetDropListener) {
                ((WidgetDropListener) (var8.field_o)).widgetDropped(var8, -16073, (DropTargetWidgetContainer) null);
              }
              ActiveWidgetDragState.field_a = null;
            }
            QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
            TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
            return param3;
          }
          if (RendererContextState.heldMouseButton != 0) {
            QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
            TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
            return param3;
          }
          if (QueuedGameValueRequest.field_g == 0) {
            QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
            TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
            return param3;
          }
          this.pointerReleased(param2, param0, HardwareUnlitEffect.field_g, EndGameCaptionState.field_b, this, (byte) 91);
          DraggableWidgetContainer var9 = ActiveWidgetDragState.field_a;
          DraggableWidgetContainer var6 = var9;
          if (var9 != null) {
            if (var9.field_o instanceof WidgetDropListener) {
              ((WidgetDropListener) (var9.field_o)).widgetDropped(var9, -16073, (DropTargetWidgetContainer) null);
            }
            ActiveWidgetDragState.field_a = null;
          }
          QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
          TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
          return param3;
        }
        if (var5) {
          Object stackIn_49_0 = this;
          int stackIn_49_1 = HardwareUnlitEffect.field_g;
          int stackIn_49_2 = EndGameCaptionState.field_b;
          int stackIn_49_3 = AccountInputAndTooltipState.field_e;
          int stackIn_49_4 = param2;
          int stackIn_49_5 = param0;
          Object stackIn_49_6 = this;
          if (param1) {
            stackIn_50_0 = this;
            stackIn_50_6 = this;
            stackIn_50_7 = false;
          } else {
            stackIn_50_0 = this;
            stackIn_50_6 = this;
            stackIn_50_7 = true;
          }
          this.handleWheel(stackIn_49_1, stackIn_49_2, stackIn_49_3, stackIn_49_4, stackIn_49_5, this, stackIn_50_7);
        }
        if (OpenGlShaderObject.pressedMouseButton == 0) {
          if (RendererContextState.heldMouseButton != 0) {
            QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
            TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
            return param3;
          }
          if (QueuedGameValueRequest.field_g == 0) {
            QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
            TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
            return param3;
          }
          this.pointerReleased(param2, param0, HardwareUnlitEffect.field_g, EndGameCaptionState.field_b, this, (byte) 91);
          DraggableWidgetContainer var10 = ActiveWidgetDragState.field_a;
          DraggableWidgetContainer var6Lifetime1 = var10;
          if (var10 != null) {
            if (var10.field_o instanceof WidgetDropListener) {
              ((WidgetDropListener) (var10.field_o)).widgetDropped(var10, -16073, (DropTargetWidgetContainer) null);
            }
            ActiveWidgetDragState.field_a = null;
          }
          QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
          TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
          return param3;
        }
        if (this.pointerPressed(34, param2, PasswordInstructionsAndReloadLabels.field_c, OpenGlShaderObject.pressedMouseButton, param0, this, AppletCookieAndAudioGroupSupport.field_a)) {
          param3 = false;
        } else if (var5) {
          this.blur(7398);
          if (RendererContextState.heldMouseButton != 0) {
            QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
            TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
            return param3;
          }
          if (QueuedGameValueRequest.field_g == 0) {
            QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
            TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
            return param3;
          }
          this.pointerReleased(param2, param0, HardwareUnlitEffect.field_g, EndGameCaptionState.field_b, this, (byte) 91);
          DraggableWidgetContainer var12 = ActiveWidgetDragState.field_a;
          if (var12 != null) {
            if (var12.field_o instanceof WidgetDropListener) {
              ((WidgetDropListener) (var12.field_o)).widgetDropped(var12, -16073, (DropTargetWidgetContainer) null);
            }
            ActiveWidgetDragState.field_a = null;
          }
          QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
          TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
          return param3;
        }
        if (RendererContextState.heldMouseButton != 0) {
          QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
          TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
          return param3;
        }
        if (QueuedGameValueRequest.field_g == 0) {
          QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
          TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
          return param3;
        }
        this.pointerReleased(param2, param0, HardwareUnlitEffect.field_g, EndGameCaptionState.field_b, this, (byte) 91);
        DraggableWidgetContainer var13 = ActiveWidgetDragState.field_a;
        if (var13 != null) {
          if (var13.field_o instanceof WidgetDropListener) {
            ((WidgetDropListener) (var13.field_o)).widgetDropped(var13, -16073, (DropTargetWidgetContainer) null);
          }
          ActiveWidgetDragState.field_a = null;
        }
        QueuedGameValueRequest.field_g = RendererContextState.heldMouseButton;
        TooltipTimingAndCalendarState.updateTooltipState(-6939, this.getTooltipText((byte) -123));
        return param3;
    }

    final boolean processKeyInput(int param0, char param1, int param2) {
        if (this.isFocused(28660)) {
          if (this.handleKey(-115, param2, param1, this)) {
            return true;
          }
          if (param0 > 40) {
            int var4 = param2;
            if (var4 == 80) {
              return this.takeFocus(this, (byte) -42);
            }
            return false;
          }
          this.field_l = 17;
          int var4Lifetime3 = param2;
          if (var4Lifetime3 == 80) {
            return this.takeFocus(this, (byte) -42);
          }
          return false;
        }
        if (param0 <= 40) {
          this.field_l = 17;
          int var4Lifetime1 = param2;
          if (var4Lifetime1 == 80) {
            return this.takeFocus(this, (byte) -42);
          }
          return false;
        }
        int var4Lifetime2 = param2;
        if (var4Lifetime2 == 80) {
          return this.takeFocus(this, (byte) -42);
        }
        return false;
    }

    boolean handleWheel(int param0, int param1, int param2, int param3, int param4, UiWidget param5, boolean param6) {
        String stackIn_7_2 = null;
        try {
          if (!param6) {
            return false;
          }
          this.getTooltipText((byte) 58);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var8 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var8;
          StringBuilder stackIn_6_1 = new StringBuilder().append("ea.T(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param6).append(')').toString());
        }
    }

    boolean handleKey(int param0, int param1, char param2, UiWidget param3) {
        String stackIn_5_2 = null;
        try {
          int var5_int = 43 / ((-53 - param0) / 33);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_4_0 = var5;
          StringBuilder stackIn_4_1 = new StringBuilder().append("ea.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    protected UiWidget() {
        this.field_l = 0;
        this.field_j = 0;
    }

    UiWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        String stackIn_13_2 = null;
        this.field_l = 0;
        this.field_j = 0;
        try {
          this.field_e = param1;
          this.field_o = param2;
          this.field_f = param0;
          if (this.field_e instanceof TextWidgetRenderer) {
            TextWidgetRenderer var4 = (TextWidgetRenderer) ((Object) this.field_e);
            this.field_q = var4.getPreferredWidth(this, 124);
            this.field_n = var4.getPreferredHeight(2147483647, this);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_6_0 = runtimeException;
          StringBuilder stackIn_6_1 = new StringBuilder().append("ea.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          StringBuilder stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    UiWidget(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5) {
        this.field_l = 0;
        this.field_j = 0;
        try {
          this.field_q = param2;
          this.field_p = param0;
          this.field_e = param4;
          this.field_n = param3;
          this.field_o = param5;
          this.field_h = param1;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ea.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
