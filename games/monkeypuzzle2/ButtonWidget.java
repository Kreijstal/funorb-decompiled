/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class ButtonWidget extends UiWidget {
    boolean field_w;
    private boolean field_A;
    private boolean field_x;
    boolean field_u;
    static IntrusiveDeque field_v;
    static String field_y;
    static BitmapFont field_z;

    final void blur(int param0) {
        if (param0 != 13104) {
          UiWidget var3 = (UiWidget) null;
          this.pointerPressed(-78, 95, 39, 80, (UiWidget) null, -32, 69);
          if (!this.field_A) {
            return;
          }
          this.field_A = false;
          if (this.field_o == null) {
            return;
          }
          if (!(this.field_o instanceof WidgetFocusListener)) {
            return;
          }
          ((WidgetFocusListener) (this.field_o)).onWidgetFocusChanged(false, (UiWidget) (this), this.field_A);
          return;
        }
        if (!this.field_A) {
          return;
        }
        this.field_A = false;
        if (this.field_o == null) {
          return;
        }
        if (!(this.field_o instanceof WidgetFocusListener)) {
          return;
        }
        ((WidgetFocusListener) (this.field_o)).onWidgetFocusChanged(false, (UiWidget) (this), this.field_A);
    }

    boolean pointerPressed(int param0, int param1, int param2, int param3, UiWidget param4, int param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_w &&
            this.containsPointer(param1, param0, param6, param5, (byte) 45)) {
            this.takeFocus(param4, false);
            this.field_t = param2;
            if (this.field_o != null) {
              if (!(this.field_o instanceof WidgetPointerListener)) {
                return true;
              }
              ((WidgetPointerListener) (this.field_o)).onWidgetPointerPressed(param6, param1, -29446, param2, param5, this, param0);
            }
            return true;
          }
          if (param3 != -1625) {
            this.field_A = false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_15_0 = var8;
          stackIn_15_1 = new StringBuilder().append("t.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    ButtonWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        this.field_w = true;
        this.field_A = false;
        this.field_x = true;
    }

    final boolean isFocused(byte param0) {
        if (param0 < 38) {
          return false;
        }
        return this.field_A;
    }

    ButtonWidget(String param0, WidgetEventListener param1) {
        this(param0, GzipDecompressor.field_b.field_i, param1);
    }

    void updatePointer(UiWidget param0, int param1, int param2, byte param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          super.updatePointer(param0, param1, param2, (byte) -48);
          if (this.field_t != 0 &&
            this.field_t != SecondaryNodeDeque.field_a) {
            if (this.containsPointer(PointerAndAppletSupport.field_a, param1, param2, HighscoreAndAccountResponseSupport.field_a, (byte) 45) &&
              0 == SecondaryNodeDeque.field_a) {
              this.activateFromInput(-93, PointerAndAppletSupport.field_a - param2, -param1 + HighscoreAndAccountResponseSupport.field_a, this.field_t);
            }
            this.pointerReleased(param1, PointerAndAppletSupport.field_a, param0, HighscoreAndAccountResponseSupport.field_a, 0, param2);
          }
          if (param3 < -13) {
            return;
          }
          this.field_u = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("t.E(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final StringBuilder appendDebugTree(boolean param0, StringBuilder param1, Hashtable param2, int param3) {
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        RuntimeException var5 = null;
        StringBuilder stackIn_8_0 = null;
        StringBuilder stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(param2, (byte) -125, param3, param1)) {
            this.appendDebugProperties(param2, param3, param1, -108);
            if (this.field_u) {
              discarded$2 = param1.append(" active");
            }
            if (!this.field_w) {
              discarded$3 = param1.append(" disabled");
            }
          }
          if (!param0) {
            stackIn_10_0 = (StringBuilder) (param1);
            return stackIn_10_0;
          }
          stackIn_8_0 = (StringBuilder) null;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("t.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(')').toString());
        }
    }

    void activateFromInput(int param0, int param1, int param2, int param3) {
        if (param0 > -23) {
          UiWidget var6 = (UiWidget) null;
          this.updatePointer((UiWidget) null, 14, 64, (byte) 66);
          if (null == this.field_o) {
            return;
          }
          if (this.field_o instanceof WidgetActivationListener) {
            ((WidgetActivationListener) (this.field_o)).onWidgetActivated(param2, param3, param1, 7, this);
            return;
          }
          return;
        }
        if (null == this.field_o) {
          return;
        }
        if (this.field_o instanceof WidgetActivationListener) {
          ((WidgetActivationListener) (this.field_o)).onWidgetActivated(param2, param3, param1, 7, this);
          return;
        }
    }

    final void pointerReleased(int param0, int param1, UiWidget param2, int param3, int param4, int param5) {
        try {
          if (this.field_o != null &&
            this.field_o instanceof WidgetPointerListener) {
            ((WidgetPointerListener) (this.field_o)).onWidgetPointerReleased((byte) -14, param0, param1, param5, param3, this);
          }
          this.field_t = param4;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "t.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static void acknowledgeShortValueWrite(int param0) {
        GamePacketBuffer var3 = null;
        ShortValueWriteRequest var1 = (ShortValueWriteRequest) (CanvasInputAndNoticeSupport.field_a.beginBackward((byte) -117));
        int var2 = -29 % ((-53 - param0) / 58);
        if (var1 != null) {
          var3 = MonkeyPuzzle2.field_D;
          var3.readInt(-86);
          var3.readInt(126);
          var3.readInt(-46);
          var3.readInt(127);
          var1.unlink(-19822);
          return;
        }
        PacketBuffer.closeGameSocket(-1);
    }

    public static void clearButtonStatics(int param0) {
        field_v = null;
        field_z = null;
        field_y = null;
        if (param0 > -26) {
          ButtonWidget.acknowledgeShortValueWrite(28);
        }
    }

    boolean handleKey(UiWidget param0, char param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.isFocused((byte) 96) && (param2 == 84 ||
            param2 == 83)) {
            this.activateFromInput(-64, -1, -1, 1);
            return true;
          }
          var5_int = 58 % ((param3 - 37) / 50);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("t.V(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    boolean takeFocus(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_w &&
            this.field_x) {
            if (param1) {
              this.blur(-62);
            }
            param0.blur(13104);
            this.field_A = true;
            if (this.field_o != null) {
              if (!(this.field_o instanceof WidgetFocusListener)) {
                return true;
              }
              ((WidgetFocusListener) (this.field_o)).onWidgetFocusChanged(false, (UiWidget) (this), this.field_A);
            }
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("t.AA(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    protected ButtonWidget() {
        this.field_w = true;
        this.field_A = false;
        this.field_x = true;
        this.field_h = GzipDecompressor.field_b.field_g;
    }

    static {
        field_v = new IntrusiveDeque();
        field_y = "Waiting for sound effects";
    }
}
