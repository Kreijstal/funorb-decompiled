/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class InteractiveWidget extends UiWidget {
    static volatile int field_F;
    static String[] field_J;
    static String field_E;
    static String field_G;
    static String field_B;
    static int field_D;
    static int field_I;
    private boolean field_z;
    private boolean field_H;
    boolean field_A;
    boolean field_C;

    boolean handleKey(char param0, UiWidget param1, int param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 30) {
            this.field_H = true;
          }
          if (this.isFocused(-105) && (84 == param3 ||
            param3 == 83)) {
            this.activateFromInput(-1, 1, (byte) -2, -1);
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("eb.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean isFocused(int param0) {
        if (param0 >= -103) {
          return false;
        }
        return this.field_H;
    }

    final static void writeAchievementProgressRequest(int param0, byte param1) {
        int var3 = 79 % ((param1 - 80) / 44);
        BitPacketBuffer var2 = TextFieldValidator.field_l;
        var2.writeCipheredByte(-17410, param0);
        var2.writeByte(1, -106);
        var2.writeByte(2, 73);
    }

    void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        try {
          super.updatePointer(param0, param1, param2, 108);
          if (param3 < 25) {
            UiWidget var6 = (UiWidget) null;
            this.takeFocus((byte) -51, (UiWidget) null);
          }
          if (this.field_j != 0 &&
            this.field_j != EquipmentInstance.field_f) {
            if (this.containsPointer(param2, param1, false, MouseWheelInput.field_b, DisplayMode.field_j) &&
              EquipmentInstance.field_f == 0) {
              this.activateFromInput(MouseWheelInput.field_b - param1, this.field_j, (byte) -2, DisplayMode.field_j - param2);
            }
            this.pointerReleased(110, DisplayMode.field_j, param1, param2, MouseWheelInput.field_b, param0);
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "eb.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -53) {
          return;
        }
        field_B = null;
        field_E = null;
        field_G = null;
        field_J = null;
    }

    boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_A &&
            this.field_z) {
            if (param0 <= 2) {
              return true;
            }
            param1.blur(-80);
            this.field_H = true;
            if (null != this.field_r) {
              if (!(this.field_r instanceof WidgetFocusListener)) {
                return true;
              }
              ((WidgetFocusListener) (this.field_r)).onWidgetFocusChanged(true, (UiWidget) (this), this.field_H);
            }
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("eb.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final void blur(int param0) {
        if (param0 >= 0) {
          UiWidget var3 = (UiWidget) null;
          this.updatePointer((UiWidget) null, 7, -73, -28);
          if (!this.field_H) {
            return;
          }
          this.field_H = false;
          if (null == this.field_r) {
            return;
          }
          if (!(this.field_r instanceof WidgetFocusListener)) {
            return;
          }
          ((WidgetFocusListener) (this.field_r)).onWidgetFocusChanged(true, (UiWidget) (this), this.field_H);
          return;
        }
        if (!this.field_H) {
          return;
        }
        this.field_H = false;
        if (null == this.field_r) {
          return;
        }
        if (!(this.field_r instanceof WidgetFocusListener)) {
          return;
        }
        ((WidgetFocusListener) (this.field_r)).onWidgetFocusChanged(true, (UiWidget) (this), this.field_H);
    }

    boolean pointerPressed(boolean param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_A &&
            this.containsPointer(param3, param2, false, param6, param1)) {
            this.takeFocus((byte) 11, param5);
            this.field_j = param4;
            if (this.field_r != null &&
              this.field_r instanceof WidgetPointerListener) {
              ((WidgetPointerListener) (this.field_r)).onWidgetPointerPressed(param2, this, param4, param1, param3, -32751, param6);
            }
            return true;
          }
          if (!param0) {
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_15_0 = var8;
          stackIn_15_1 = new StringBuilder().append("eb.U(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param6).append(')').toString());
        }
    }

    final static void writeRankingRequest(ClientScreenState param0, int param1, int param2) {
        BitPacketBuffer var3 = TextFieldValidator.field_l;
        if (param1 != 0) {
          return;
        }
        try {
          var3.writeCipheredByte(-17410, param2);
          var3.writeByte(param0.field_o, -90);
          var3.writeByte(param0.field_k, 38);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "eb.NA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    InteractiveWidget(String param0, WidgetActionListener param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        this.field_H = false;
        this.field_z = true;
        this.field_A = true;
    }

    InteractiveWidget(String param0, WidgetEventListener param1) {
        this(param0, FrameTimer.field_c.field_n, param1);
    }

    final StringBuilder appendDebugTree(int param0, StringBuilder param1, int param2, Hashtable param3) {
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        RuntimeException var5 = null;
        UiWidget var6 = null;
        StringBuilder stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 34) {
            var6 = (UiWidget) null;
            this.takeFocus((byte) 48, (UiWidget) null);
          }
          if (this.beginDebugTreeEntry(param1, param3, -110, param2)) {
            this.appendDebugProperties(param3, param2, (byte) 27, param1);
            if (this.field_C) {
              discarded$2 = param1.append(" active");
            }
            if (!this.field_A) {
              discarded$3 = param1.append(" disabled");
            }
          }
          stackIn_9_0 = (StringBuilder) (param1);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("eb.KA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final void pointerReleased(int param0, int param1, int param2, int param3, int param4, UiWidget param5) {
        try {
          if (null != this.field_r &&
            this.field_r instanceof WidgetPointerListener) {
            ((WidgetPointerListener) (this.field_r)).onWidgetPointerReleased(param3, param1, -110, param4, param2, this);
          }
          if (param0 < 36) {
            UiWidget var8 = (UiWidget) null;
            this.handleKey('￐', (UiWidget) null, 48, -89);
          }
          this.field_j = 0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "eb.HA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    protected InteractiveWidget() {
        this.field_H = false;
        this.field_z = true;
        this.field_A = true;
        this.listener = FrameTimer.field_c.field_e;
    }

    void activateFromInput(int param0, int param1, byte param2, int param3) {
        if (this.field_r == null) {
          if (param2 == -2) {
            return;
          }
          this.activateFromInput(-10, 84, (byte) 118, 88);
          return;
        }
        if (!(this.field_r instanceof WidgetActivationListener)) {
          if (param2 == -2) {
            return;
          }
          this.activateFromInput(-10, 84, (byte) 118, 88);
          return;
        }
        ((WidgetActivationListener) (this.field_r)).onWidgetActivated(this, param3, param1, param0, -87);
        if (param2 == -2) {
          return;
        }
        this.activateFromInput(-10, 84, (byte) 118, 88);
    }

    static {
        field_F = 0;
        field_E = "Password: ";
        field_J = new String[]{"Get a soldier to 90% accuracy", "Get a soldier to 90 health points", "Get a soldier to 10 kills", "Get a soldier to 25 kills", "Progress a soldier to captain", "Complete a mission after ACT I with no injuries", "Complete a mission after ACT I just using grenades", "Complete a mission after ACT I using high explosive weapons only (not grenades)", "Complete a mission after ACT I using just pistols", "Complete ACT I", "Complete ACT II", "Complete ACT III", "Complete ACT IV", "Complete the game using no researched technology", "Complete the game without recruiting any new soldiers on normal difficulty", "Complete the game on hard difficulty", "Defeat the zombie hordes within the city during the Hallowe'en holiday"};
        field_G = "Select mission";
    }
}
