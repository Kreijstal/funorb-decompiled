/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class InteractiveWidget extends UiWidget {
    private boolean field_F;
    static RgbSprite field_D;
    static int[] field_H;
    boolean field_E;
    private boolean field_B;
    static RgbSprite field_z;
    static int field_C;
    boolean field_A;
    static int[] field_G;

    final static String getVisibleTooltipText(int param0) {
        if (param0 != -1) {
          field_D = (RgbSprite) null;
          if (TextLayout.field_c) {
            return null;
          }
          if (EmailLoginCredentials.field_l < BufferedSocket.field_c) {
            return null;
          }
          if (!(EmailLoginCredentials.field_l >= AchievementSubmission.field_j + BufferedSocket.field_c)) {
            return TextButtonPainter.field_C;
          }
          return null;
        }
        if (TextLayout.field_c) {
          return null;
        }
        if (EmailLoginCredentials.field_l < BufferedSocket.field_c) {
          return null;
        }
        if (!(EmailLoginCredentials.field_l >= AchievementSubmission.field_j + BufferedSocket.field_c)) {
          return TextButtonPainter.field_C;
        }
        return null;
    }

    InteractiveWidget(String param0, WidgetEventListener param1) {
        this(param0, MutableModelMesh.field_Q.field_b, param1);
    }

    final void blur(byte param0) {
        int var2 = 71 % ((param0 + 10) / 51);
        if (!this.field_F) {
          return;
        }
        this.field_F = false;
        if (null == this.field_u) {
          return;
        }
        if (!(this.field_u instanceof WidgetFocusListener)) {
          return;
        }
        ((WidgetFocusListener) (this.field_u)).onWidgetFocusChanged((UiWidget) (this), this.field_F, false);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 7966) {
          return;
        }
        field_D = null;
        field_G = null;
        field_H = null;
        field_z = null;
    }

    void updatePointer(UiWidget param0, int param1, int param2, byte param3) {
        RuntimeException var5 = null;
        UiWidget var6 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          super.updatePointer(param0, param1, param2, (byte) -128);
          if (this.field_y != 0 &&
            LoginPacketMethod.field_a != this.field_y) {
            if (this.containsPointer(param2, param1, false, ParticleTrail.field_c, ClientPreferencesSupport.field_g) &&
              LoginPacketMethod.field_a == 0) {
              this.activateFromInput(this.field_y, 26982, -param2 + ClientPreferencesSupport.field_g, ParticleTrail.field_c - param1);
            }
            this.pointerReleased(param1, param2, ClientPreferencesSupport.field_g, param0, ParticleTrail.field_c, false);
          }
          if (param3 < -127) {
            return;
          }
          var6 = (UiWidget) null;
          this.pointerReleased(-47, 85, 6, (UiWidget) null, -99, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("hf.I(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    InteractiveWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        this.field_E = true;
        this.field_B = true;
        this.field_F = false;
    }

    final void pointerReleased(int param0, int param1, int param2, UiWidget param3, int param4, boolean param5) {
        if (param5) {
          return;
        }
        try {
          if (null != this.field_u &&
            this.field_u instanceof WidgetPointerListener) {
            ((WidgetPointerListener) (this.field_u)).onWidgetPointerReleased(param2, param4, param0, 17437, this, param1);
          }
          this.field_y = 0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "hf.D(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    boolean takeFocus(boolean param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.field_E) {
            return false;
          }
          if (!this.field_B) {
            return false;
          }
          param1.blur((byte) 122);
          if (param0) {
            this.activateFromInput(5, -103, -59, -102);
          }
          this.field_F = true;
          if (null != this.field_u &&
            this.field_u instanceof WidgetFocusListener) {
            ((WidgetFocusListener) (this.field_u)).onWidgetFocusChanged((UiWidget) (this), this.field_F, false);
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("hf.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    void activateFromInput(int param0, int param1, int param2, int param3) {
        UiWidget var6 = null;
        UiWidget var6Lifetime1;
        if (null != this.field_u) {
          if (!(this.field_u instanceof WidgetActivationListener)) {
            if (param1 != 26982) {
              var6 = (UiWidget) null;
              this.updatePointer((UiWidget) null, -40, 15, (byte) 63);
              return;
            }
            return;
          }
          ((WidgetActivationListener) (this.field_u)).onWidgetActivated(param2, param3, true, this, param0);
        }
        if (param1 == 26982) {
          return;
        }
        var6Lifetime1 = (UiWidget) null;
        this.updatePointer((UiWidget) null, -40, 15, (byte) 63);
    }

    final boolean isFocused(boolean param0) {
        if (!param0) {
          InteractiveWidget.clearDeclaredStaticReferences(-19);
          return this.field_F;
        }
        return this.field_F;
    }

    boolean handleKey(int param0, char param1, UiWidget param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.isFocused(true) && (param0 == 84 ||
            param0 == 83)) {
            this.activateFromInput(1, 26982, -1, -1);
            return true;
          }
          if (param3 >= 63) {
            return false;
          }
          InteractiveWidget.getVisibleTooltipText(37);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("hf.BA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    boolean pointerPressed(int param0, UiWidget param1, int param2, byte param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_E &&
            this.containsPointer(param6, param5, false, param4, param0)) {
            this.takeFocus(false, param1);
            this.field_y = param2;
            if (this.field_u != null) {
              if (!(this.field_u instanceof WidgetPointerListener)) {
                return true;
              }
              ((WidgetPointerListener) (this.field_u)).onWidgetPointerPressed(param0, param6, 5708, param2, param5, param4, this);
            }
            return true;
          }
          if (param3 < 113) {
            field_H = (int[]) null;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_14_0 = var8;
          stackIn_14_1 = new StringBuilder().append("hf.JA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    protected InteractiveWidget() {
        this.field_E = true;
        this.field_B = true;
        this.field_F = false;
        this.field_l = MutableModelMesh.field_Q.field_a;
    }

    final StringBuilder appendDebugTree(int param0, Hashtable param1, StringBuilder param2, int param3) {
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        RuntimeException var5 = null;
        StringBuilder stackIn_2_0 = null;
        StringBuilder stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -10612) {
            stackIn_2_0 = (StringBuilder) null;
            return stackIn_2_0;
          }
          if (this.beginDebugTreeEntry(param1, param2, param0, 101)) {
            this.appendDebugProperties(param2, (byte) 89, param0, param1);
            if (this.field_A) {
              discarded$2 = param2.append(" active");
            }
            if (!this.field_E) {
              discarded$3 = param2.append(" disabled");
            }
          }
          stackIn_9_0 = (StringBuilder) (param2);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("hf.WA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_H = new int[]{0, 50, 50, 50, 50, 50, 150, 30, 50, 140, 70, -1, 50, 50};
        field_G = new int[8192];
    }
}
