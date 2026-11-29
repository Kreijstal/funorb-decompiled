/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class ButtonWidget extends UiWidget {
    static boolean field_F;
    private boolean field_D;
    boolean field_G;
    private boolean field_C;
    boolean field_B;
    static String field_E;
    static String field_H;

    final boolean isFocused(int param0) {
        if (param0 > -83) {
          this.field_C = true;
          return this.field_D;
        }
        return this.field_D;
    }

    boolean handleKey(byte param0, char param1, UiWidget param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.isFocused(-87) && (84 == param3 ||
            param3 == 83)) {
            this.activate(-1, -1, 0, 1);
            return true;
          }
          var5_int = 38 / ((17 - param0) / 51);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("rh.GA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    void activate(int param0, int param1, int param2, int param3) {
        if (param2 != 0) {
          this.field_D = false;
          if (this.field_l != null) {
            if (this.field_l instanceof ButtonListener) {
              ((ButtonListener) (this.field_l)).onWidgetActivated(this, param3, param0, param1, -27322);
            }
            return;
          }
          return;
        }
        if (this.field_l == null) {
          return;
        }
        if (this.field_l instanceof ButtonListener) {
          ((ButtonListener) (this.field_l)).onWidgetActivated(this, param3, param0, param1, -27322);
          return;
        }
    }

    ButtonWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        this.field_D = false;
        this.field_C = true;
        this.field_B = true;
    }

    boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_B &&
            this.field_C) {
            param1.blur(-24174);
            this.field_D = true;
            if (param0 > -104) {
              var4 = (UiWidget) null;
              this.pointerPressed((UiWidget) null, 111, -49, 100, -115, 115, 9);
            }
            if (this.field_l != null) {
              if (!(this.field_l instanceof WidgetFocusListener)) {
                return true;
              }
              ((WidgetFocusListener) (this.field_l)).onWidgetFocusChanged(11477, (UiWidget) (this), this.field_D);
            }
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("rh.QA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public static void clearButtonWidgetReferences(int param0) {
        field_H = null;
        if (param0 < -108) {
          field_E = null;
          return;
        }
        String var2 = (String) null;
        ButtonWidget.containsTextOrReverseAfterRemovingUnderscores(31, (String) null, (String) null);
        field_E = null;
    }

    final static void checkAppletUsernameParameter(java.applet.Applet param0, byte param1) {
        RuntimeException runtimeException = null;
        String var2 = null;
        CharSequence var3 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = param0.getParameter("username");
          if (var2 != null) {
            var3 = (CharSequence) ((Object) var2);
            if (0L != WeightedObjectCacheEntry.encodeBase37AccountName((byte) -84, var3)) {
              if (param1 != 33) {
                field_E = (String) null;
              }
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_9_0 = runtimeException;
          stackIn_9_1 = new StringBuilder().append("rh.KA(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean containsTextOrReverseAfterRemovingUnderscores(int param0, String param1, String param2) {
        String var3 = null;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          param1 = DebouncedFieldValidator.replaceCharacter('_', (byte) -31, "", param1);
          if (param0 != 19438) {
            return true;
          }
          var3 = TextLayout.reverseString(22479, param2);
          stackIn_8_0 = (-1 != param1.indexOf(param2)) || (param1.indexOf(var3) != -1);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("rh.IA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    boolean pointerPressed(UiWidget param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 != 0) {
            return false;
          }
          if (!this.field_B) {
            return false;
          }
          if (!this.containsPointer(param5, param6, param2, false, param1)) {
            return false;
          }
          this.takeFocus((byte) -118, param0);
          this.field_r = param3;
          if (this.field_l != null &&
            this.field_l instanceof WidgetPointerListener) {
            ((WidgetPointerListener) (this.field_l)).onWidgetPointerPressed(param2, param6, param5, param1, param3, -2278, this);
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_16_0 = var8;
          stackIn_16_1 = new StringBuilder().append("rh.R(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final void blur(int param0) {
        if (!this.field_D) {
          if (param0 == -24174) {
            return;
          }
          this.field_D = false;
          return;
        }
        this.field_D = false;
        if (this.field_l == null) {
          if (param0 == -24174) {
            return;
          }
          this.field_D = false;
          return;
        }
        if (!(this.field_l instanceof WidgetFocusListener)) {
          if (param0 == -24174) {
            return;
          }
          this.field_D = false;
          return;
        }
        ((WidgetFocusListener) (this.field_l)).onWidgetFocusChanged(11477, (UiWidget) (this), this.field_D);
        if (param0 == -24174) {
          return;
        }
        this.field_D = false;
    }

    void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        try {
          super.updatePointer(param0, param1, param2, param3);
          if (this.field_r != 0) {
            if (this.field_r == SecondaryNodeDeque.mouseButton) {
              return;
            }
            if (this.containsPointer(param1, param0, MouseXAndInputSupport.mouseX, false, MouseYAndWeekdayNames.mouseY) &&
              0 == SecondaryNodeDeque.mouseButton) {
              this.activate(-param0 + MouseYAndWeekdayNames.mouseY, -param1 + MouseXAndInputSupport.mouseX, 0, this.field_r);
            }
            this.pointerReleased(param3, false, MouseYAndWeekdayNames.mouseY, param0, MouseXAndInputSupport.mouseX, param1);
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "rh.EA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final StringBuilder appendDebugTree(boolean param0, Hashtable param1, StringBuilder param2, int param3) {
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
          if (param0) {
            this.field_G = true;
          }
          if (this.beginDebugTreeEntry((byte) 116, param3, param2, param1)) {
            this.appendDebugProperties(34, param2, param3, param1);
            if (this.field_G) {
              discarded$2 = param2.append(" active");
            }
            if (!this.field_B) {
              discarded$3 = param2.append(" disabled");
            }
          }
          stackIn_10_0 = (StringBuilder) (param2);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("rh.BB(").append(param0).append(',');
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
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(')').toString());
        }
    }

    ButtonWidget(String param0, WidgetEventListener param1) {
        this(param0, EditableTextField.field_O.field_h, param1);
    }

    final void pointerReleased(UiWidget param0, boolean param1, int param2, int param3, int param4, int param5) {
        if (param1) {
          return;
        }
        try {
          if (this.field_l != null &&
            this.field_l instanceof WidgetPointerListener) {
            ((WidgetPointerListener) (this.field_l)).onWidgetPointerReleased(param3, param2, param5, this, param4, param1);
          }
          this.field_r = 0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "rh.GB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    protected ButtonWidget() {
        this.field_D = false;
        this.field_C = true;
        this.field_B = true;
        this.field_y = EditableTextField.field_O.field_g;
    }

    static {
        field_F = false;
        field_H = "Instructions";
        field_E = "Next Level";
    }
}
