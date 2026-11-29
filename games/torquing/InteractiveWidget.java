/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class InteractiveWidget extends UiWidget {
    static java.applet.Applet field_B;
    private boolean field_y;
    boolean field_x;
    boolean field_A;
    private boolean field_z;

    boolean handleKey(int param0, UiWidget param1, char param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.isFocused(2) && (param0 == 84 ||
            param0 == 83)) {
            this.activateFromInput(1, -1, -1, -1);
            return true;
          }
          var5_int = 124 / ((-33 - param3) / 57);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("lg.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean isFocused(int param0) {
        if (param0 != 2) {
          this.isFocused(63);
          return this.field_z;
        }
        return this.field_z;
    }

    final void blur(byte param0) {
        if (!this.field_z) {
          if (param0 >= 89) {
            return;
          }
          this.blur((byte) 22);
          return;
        }
        this.field_z = false;
        if (null == this.listener) {
          if (param0 >= 89) {
            return;
          }
          this.blur((byte) 22);
          return;
        }
        if (this.listener instanceof WidgetFocusListener) {
          ((WidgetFocusListener) (this.listener)).onWidgetFocusChanged(14381, this.field_z, (UiWidget) (this));
          if (param0 >= 89) {
            return;
          }
          this.blur((byte) 22);
          return;
        }
        if (param0 >= 89) {
          return;
        }
        this.blur((byte) 22);
    }

    InteractiveWidget(String param0, WidgetEventListener param1) {
        this(param0, IncomingPacketSupport.field_c.field_k, param1);
    }

    InteractiveWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        this.field_y = true;
        this.field_z = false;
        this.field_x = true;
    }

    void activateFromInput(int param0, int param1, int param2, int param3) {
        if (param2 != -1) {
          Hashtable var6 = (Hashtable) null;
          this.appendDebugTree((StringBuilder) null, (byte) -119, (Hashtable) null, -87);
          if (null != this.listener) {
            if (this.listener instanceof WidgetActivationListener) {
              ((WidgetActivationListener) (this.listener)).onWidgetActivated((byte) -116, this, param0, param1, param3);
            }
            return;
          }
          return;
        }
        if (null == this.listener) {
          return;
        }
        if (this.listener instanceof WidgetActivationListener) {
          ((WidgetActivationListener) (this.listener)).onWidgetActivated((byte) -116, this, param0, param1, param3);
          return;
        }
    }

    boolean takeFocus(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_x &&
            this.field_y) {
            param0.blur((byte) 91);
            this.field_z = true;
            if (null != this.listener &&
              this.listener instanceof WidgetFocusListener) {
              ((WidgetFocusListener) (this.listener)).onWidgetFocusChanged(14381, this.field_z, (UiWidget) (this));
            }
            if (param1) {
              var4 = (UiWidget) null;
              this.pointerReleased(93, 79, 114, (byte) -114, (UiWidget) null, -45);
            }
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_14_0 = var3;
          stackIn_14_1 = new StringBuilder().append("lg.JA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    final void pointerReleased(int param0, int param1, int param2, byte param3, UiWidget param4, int param5) {
        try {
          if (this.listener != null &&
            this.listener instanceof WidgetPointerListener) {
            ((WidgetPointerListener) (this.listener)).onWidgetPointerReleased(param1, this, param2, param5, param0, -710);
          }
          if (param3 < 109) {
            UiWidget var8 = (UiWidget) null;
            this.takeFocus((UiWidget) null, true);
          }
          this.field_l = 0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "lg.N(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    final static void enterReconnectLoginStage(int param0) {
        if (CachedTextureProvider.field_i == 10) {
          LoginCredentialKind.beginReconnectLogin(114);
          CachedTextureProvider.field_i = 11;
        } else {
          if (!ShapeRasterTextureOperation.isSessionStartupGateOpen((byte) 124)) {
            LoginCredentialKind.beginReconnectLogin(114);
            CachedTextureProvider.field_i = 11;
          }
        }
        MenuScreen.field_g = true;
        if (param0 < -98) {
          return;
        }
        field_B = (java.applet.Applet) null;
    }

    void updatePointer(int param0, UiWidget param1, int param2, int param3) {
        try {
          super.updatePointer(120, param1, param2, param3);
          int var5_int = 5 % ((param0 + 28) / 43);
          if (this.field_l != 0 &&
            this.field_l != MouseInputHandler.field_d) {
            if (this.containsPointer(QuickChatParameterKind.field_e, NoisePermutationEntry.field_t, param3, param2, 119) &&
              MouseInputHandler.field_d == 0) {
              this.activateFromInput(this.field_l, -param2 + QuickChatParameterKind.field_e, -1, NoisePermutationEntry.field_t - param3);
            }
            this.pointerReleased(param2, param3, NoisePermutationEntry.field_t, (byte) 120, param1, QuickChatParameterKind.field_e);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "lg.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_B = null;
        if (param0 < 2) {
          field_B = (java.applet.Applet) null;
        }
    }

    boolean pointerPressed(int param0, int param1, int param2, int param3, int param4, UiWidget param5, byte param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_x &&
            this.containsPointer(param3, param4, param1, param2, 81)) {
            this.takeFocus(param5, false);
            this.field_l = param0;
            if (null != this.listener &&
              this.listener instanceof WidgetPointerListener) {
              ((WidgetPointerListener) (this.listener)).onWidgetPointerPressed(param0, param4, param3, param2, this, -78, param1);
            }
            return true;
          }
          if (param6 > 5) {
            return false;
          }
          this.field_A = false;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_14_0 = var8;
          stackIn_14_1 = new StringBuilder().append("lg.KA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param6).append(')').toString());
        }
    }

    final static EmailValidationError validateEmailAddress(String param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        String var4 = null;
        int var5 = 0;
        EmailValidationError var6 = null;
        EmailValidationError stackIn_4_0 = null;
        EmailValidationError stackIn_7_0 = null;
        EmailValidationError stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null &&
            param0.length() != 0) {
            var2_int = param0.indexOf('@');
            if (-1 == var2_int) {
              stackIn_7_0 = CheckboxRenderer.field_l;
              return stackIn_7_0;
            }
            var3 = param0.substring(0, var2_int);
            var4 = param0.substring(1 + var2_int);
            var5 = 15 / ((param1 - 64) / 33);
            var6 = ColorCacheRow.validateEmailLocalPart(var3, (byte) -10);
            if (var6 == null) {
              return SoundCache.validateEmailDomain((byte) -97, var4);
            }
            stackIn_11_0 = var6;
            return stackIn_11_0;
          }
          stackIn_4_0 = NineSliceSpriteSupport.field_c;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("lg.J(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    final StringBuilder appendDebugTree(StringBuilder param0, byte param1, Hashtable param2, int param3) {
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        RuntimeException var5 = null;
        StringBuilder stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 117) {
            this.field_y = false;
          }
          if (this.beginDebugTreeEntry(-31866, param0, param2, param3)) {
            this.appendDebugProperties(param0, param3, true, param2);
            if (this.field_A) {
              discarded$2 = param0.append(" active");
            }
            if (!this.field_x) {
              discarded$3 = param0.append(" disabled");
            }
          }
          stackIn_10_0 = (StringBuilder) (param0);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("lg.O(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(')').toString());
        }
    }

    protected InteractiveWidget() {
        this.field_y = true;
        this.field_z = false;
        this.field_x = true;
        this.renderer = IncomingPacketSupport.field_c.field_a;
    }

    static {
    }
}
