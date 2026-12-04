/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

abstract class SingleChildWidgetContainer extends UiWidget implements WidgetContainerMarker {
    UiWidget field_s;
    static ScoreSubmission lastScoreSubmission;
    static int field_t;

    final static boolean hasVertexFlag16(int param0, int param1, int param2) {
        if (param0 != -7493) {
          return true;
        }
        return (param1 & 16) != 0 ? true : false;
    }

    SingleChildWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5) {
        super(param0, param1, param2, param3, param4, param5);
    }

    UiWidget getFocusedChild(int param0) {
        UiWidget var2 = this.field_s;
        if (param0 != 0) {
          java.awt.Canvas var3 = (java.awt.Canvas) null;
          SingleChildWidgetContainer.createSoftwareRenderer(6, (TextureProvider) null, (java.awt.Canvas) null, 19, -80);
        }
        if (var2 == null) {
          return null;
        }
        if (var2.isFocused(28660)) {
          return var2;
        }
        return null;
    }

    void drawWidget(byte param0, int param1, int param2, int param3) {
        if (param1 == 0 &&
          null != this.field_e) {
          this.field_e.paintWidget(true, -7592, param3, (UiWidget) (this), param2);
        }
        if (this.field_s != null) {
          this.field_s.drawWidget((byte) 104, param1, param2 + this.field_h, this.field_p + param3);
        }
        if (param0 <= 64) {
          field_t = 58;
        }
    }

    void layoutChild(byte param0) {
        int var2 = 111 / ((-13 - param0) / 50);
        if (this.field_s != null) {
          this.field_s.refreshLayout(false);
        }
    }

    final void blur(int param0) {
        if (param0 != 7398) {
          return;
        }
        if (null != this.field_s) {
          this.field_s.blur(7398);
        }
    }

    final void appendChildDebugTree(StringBuilder param0, Hashtable param1, byte param2, int param3) {
        String stackIn_12_2 = null;
        String stackIn_15_2 = null;
        int var6 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          StringBuilder discarded$11 = param0.append('\n');
          int var5_int = 0;
          if (param2 != -24) {
            this.drawWidget((byte) -47, 125, 23, 0);
          }
          while (var5_int <= param3) {
            StringBuilder discarded$13 = param0.append(' ');
            var5_int++;
          }
          if (null != this.field_s) {
            this.field_s.appendDebugTree(param0, 32462, 1 + param3, param1);
          } else {
            StringBuilder discarded$12 = param0.append("null");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_11_0 = var5;
          StringBuilder stackIn_11_1 = new StringBuilder().append("to.BA(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          StringBuilder stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean isFocused(int param0) {
        if (param0 != 28660) {
          return false;
        }
        return null != this.getFocusedChild(0) ? true : false;
    }

    void pointerReleased(int param0, int param1, int param2, int param3, UiWidget param4, byte param5) {
        String stackIn_8_2 = null;
        try {
          if (param5 != 91) {
            this.layoutChild((byte) -52);
          }
          if (this.field_s != null) {
            this.field_s.pointerReleased(param0 + this.field_p, this.field_h + param1, param2, param3, param4, (byte) 91);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var7;
          StringBuilder stackIn_7_1 = new StringBuilder().append("to.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param5).append(')').toString());
        }
    }

    final static void readSessionFlagResetPacket(int param0) {
        MusicPatchPcmStream.field_j = false;
        if (param0 != 0) {
          field_t = -91;
        }
        IntKeyLookup.incomingPacket.readUnsignedByte(param0 - 43);
    }

    final boolean handleKey(int param0, int param1, char param2, UiWidget param3) {
        boolean stackIn_11_0 = false;
        String stackIn_15_2 = null;
        try {
          if (this.field_s != null &&
            this.field_s.isFocused(28660) &&
            this.field_s.handleKey(-93, param1, param2, param3)) {
            return true;
          }
          int var5_int = 61 % ((-53 - param0) / 33);
          int var6 = param1;
          if (var6 != 80) {
            return false;
          }
          if (!FramePresentationException.heldKeys[81]) {
            stackIn_11_0 = this.focusNextChild(-98, param3);
          } else {
            stackIn_11_0 = this.focusPreviousChild((byte) -112, param3);
          }
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_14_0 = var5;
          StringBuilder stackIn_14_1 = new StringBuilder().append("to.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    void updatePointer(byte param0, UiWidget param1, int param2, int param3) {
        String stackIn_9_2 = null;
        try {
          super.updatePointer((byte) 117, param1, param2, param3);
          if (param0 <= 13) {
            return;
          }
          if (this.field_s != null) {
            this.field_s.updatePointer((byte) 50, param1, param2 + this.field_h, this.field_p + param3);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_8_0 = var5;
          StringBuilder stackIn_8_1 = new StringBuilder().append("to.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final boolean focusPreviousChild(byte param0, UiWidget param1) {
        String stackIn_11_2 = null;
        try {
          if (param0 >= -67) {
            field_t = 88;
          }
          boolean stackIn_7_0 = (null != this.field_s) && (!this.field_s.isFocused(28660)) && (this.field_s.takeFocus(param1, (byte) -42));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var3;
          StringBuilder stackIn_10_1 = new StringBuilder().append("to.EA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    String getTooltipText(byte param0) {
        if (param0 > -41) {
          Hashtable var4 = (Hashtable) null;
          this.appendDebugTree((StringBuilder) null, -79, 77, (Hashtable) null);
        }
        String var2 = super.getTooltipText((byte) -65);
        if (null != this.field_s) {
          String var3 = this.field_s.getTooltipText((byte) -117);
          if (var3 != null) {
            return var3;
          }
        }
        return var2;
    }

    boolean pointerPressed(int param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        String stackIn_10_2 = null;
        try {
          if (param0 != 34) {
            this.setBounds(-36, 37, 20, -53, (byte) -115);
          }
          boolean stackIn_6_0 = (this.field_s != null) && (this.field_s.pointerPressed(34, this.field_p + param1, param2, param3, this.field_h + param4, param5, param6));
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var8 = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var8;
          StringBuilder stackIn_9_1 = new StringBuilder().append("to.O(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param6).append(')').toString());
        }
    }

    final int getMaximumRenderLayer(int param0) {
        if (param0 != 0) {
          return -36;
        }
        return this.field_s != null ? this.field_s.getMaximumRenderLayer(0) : 0;
    }

    private final boolean focusNextChild(int param0, UiWidget param1) {
        String stackIn_11_2 = null;
        try {
          if (param0 >= -37) {
            lastScoreSubmission = (ScoreSubmission) null;
          }
          boolean stackIn_7_0 = (null != this.field_s) && (!this.field_s.isFocused(28660)) && (this.field_s.takeFocus(param1, (byte) -42));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var3;
          StringBuilder stackIn_10_1 = new StringBuilder().append("to.KA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static GraphicsRenderer createSoftwareRenderer(int param0, TextureProvider param1, java.awt.Canvas param2, int param3, int param4) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        try {
          if (param0 != 16) {
            SingleChildWidgetContainer.hasVertexFlag16(-16, -37, 49);
          }
          JavaSoftwareRenderer stackIn_3_0 = new JavaSoftwareRenderer(param2, param1, param4, param3);
          return (GraphicsRenderer) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var5;
          StringBuilder stackIn_6_1 = new StringBuilder().append("to.DA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        lastScoreSubmission = null;
        if (param0 != 0) {
          field_t = -14;
        }
    }

    final void setBounds(int param0, int param1, int param2, int param3, byte param4) {
        super.setBounds(param0, param1, param2, param3, (byte) 126);
        this.layoutChild((byte) -94);
        if (param4 < 122) {
          field_t = 94;
        }
    }

    final static void clearSharedMouseInputHandler(int param0) {
        Throwable decompiledCaughtException = null;
        if (null != PointerListenerState.field_b) {
          Object var1 = PointerListenerState.field_b;
          synchronized (var1) {
            PointerListenerState.field_b = null;
          }
        }
        if (param0 != 1) {
          field_t = 37;
        }
    }

    final boolean takeFocus(UiWidget param0, byte param1) {
        String stackIn_10_2 = null;
        try {
          if (param1 != -42) {
            UiWidget var4 = (UiWidget) null;
            this.updatePointer((byte) -27, (UiWidget) null, 12, -44);
          }
          boolean stackIn_6_0 = (null != this.field_s) && (this.field_s.takeFocus(param0, (byte) -42));
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_9_0 = var3;
          StringBuilder stackIn_9_1 = new StringBuilder().append("to.U(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean handleWheel(int param0, int param1, int param2, int param3, int param4, UiWidget param5, boolean param6) {
        String stackIn_11_2 = null;
        try {
          if (param6) {
            UiWidget var9 = (UiWidget) null;
            this.handleKey(-108, -17, '\022', (UiWidget) null);
          }
          boolean stackIn_7_0 = (null != this.field_s) && (this.field_s.isFocused(28660)) && (this.field_s.handleWheel(param0, param1, param2, param3, param4, param5, false));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var8 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var8;
          StringBuilder stackIn_10_1 = new StringBuilder().append("to.T(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param6).append(')').toString());
        }
    }

    StringBuilder appendDebugTree(StringBuilder param0, int param1, int param2, Hashtable param3) {
        String stackIn_11_2 = null;
        String stackIn_14_2 = null;
        try {
          if (param1 != 32462) {
            StringBuilder stackIn_2_0 = (StringBuilder) null;
            return stackIn_2_0;
          }
          if (this.beginDebugTreeEntry(param0, param2, false, param3)) {
            this.appendDebugProperties(param0, 0, param3, param2);
            this.appendChildDebugTree(param0, param3, (byte) -24, param2);
          }
          StringBuilder stackIn_7_0 = (StringBuilder) (param0);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var5;
          StringBuilder stackIn_10_1 = new StringBuilder().append("to.A(");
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

    static {
        lastScoreSubmission = null;
    }
}
