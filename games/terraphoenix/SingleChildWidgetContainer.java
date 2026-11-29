/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

abstract class SingleChildWidgetContainer extends UiWidget implements WidgetContainerMarker {
    static String field_E;
    UiWidget field_F;
    static Sprite[] field_G;
    static String field_B;
    static int field_D;
    static PacketBuffer field_z;
    static String[] field_C;

    String getTooltipText(int param0) {
        String var3 = null;
        if (param0 <= 70) {
          field_D = 117;
        }
        String var2 = super.getTooltipText(125);
        if (null != this.field_F) {
          var3 = this.field_F.getTooltipText(119);
          if (var3 != null) {
            return var3;
          }
        }
        return var2;
    }

    void layoutChild(int param0) {
        if (null != this.field_F) {
          this.field_F.refreshLayout(0);
        }
        if (param0 != 0) {
          field_D = 14;
        }
    }

    SingleChildWidgetContainer(int param0, int param1, int param2, int param3, WidgetActionListener param4, WidgetEventListener param5) {
        super(param0, param1, param2, param3, param4, param5);
    }

    final void setBounds(int param0, byte param1, int param2, int param3, int param4) {
        if (param1 < 45) {
          UiWidget var7 = (UiWidget) null;
          this.takeFocus((byte) -18, (UiWidget) null);
        }
        super.setBounds(param0, (byte) 72, param2, param3, param4);
        this.layoutChild(0);
    }

    UiWidget getFocusedChild(byte param0) {
        if (param0 != 82) {
          return (UiWidget) null;
        }
        UiWidget var2 = this.field_F;
        if (var2 == null) {
          return null;
        }
        if (!var2.isFocused(-116)) {
          return null;
        }
        return var2;
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        if (param2 == 0 &&
          null != this.listener) {
          this.listener.paintWidget(param3, (UiWidget) (this), param0, -24381, true);
        }
        if (null != this.field_F) {
          this.field_F.drawWidget(this.x + param0, -124, param2, this.y + param3);
        }
        if (param1 >= -106) {
          this.setBounds(25, (byte) -75, -102, -86, -98);
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_z = null;
        field_B = null;
        field_E = null;
        field_G = null;
        field_C = null;
        if (param0 <= 32) {
          SingleChildWidgetContainer.clearDeclaredStaticReferences((byte) -46);
        }
    }

    final boolean isFocused(int param0) {
        if (param0 > -103) {
          UiWidget var3 = (UiWidget) null;
          this.takeFocus((byte) -109, (UiWidget) null);
        }
        return null != this.getFocusedChild((byte) 82) ? true : false;
    }

    private final boolean focusPreviousChild(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 45) {
            return false;
          }
          stackIn_8_0 = (this.field_F != null) && (!this.field_F.isFocused(-125)) && (this.field_F.takeFocus((byte) 76, param1));
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("jc.EB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        super.updatePointer(param0, param1, param2, 75);
        if (param3 <= 25) {
          return;
        }
        try {
          if (null != this.field_F) {
            this.field_F.updatePointer(param0, param1 + this.y, this.x + param2, 57);
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "jc.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    void pointerReleased(int param0, int param1, int param2, int param3, int param4, UiWidget param5) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        try {
          if (param0 < 36) {
            field_E = (String) null;
          }
          if (null != this.field_F) {
            this.field_F.pointerReleased(47, param1, this.y + param2, param3 + this.x, param4, param5);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_8_0 = var7;
          stackIn_8_1 = new StringBuilder().append("jc.HA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final int getMaximumRenderLayer(byte param0) {
        if (param0 < 23) {
          field_C = (String[]) null;
        }
        return this.field_F == null ? 0 : this.field_F.getMaximumRenderLayer((byte) 93);
    }

    final boolean handleKey(char param0, UiWidget param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_13_0 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_F != null &&
            this.field_F.isFocused(param2 ^ -100) &&
            this.field_F.handleKey(param0, param1, 30, param3)) {
            return true;
          }
          if (param2 != 30) {
            return false;
          }
          var5_int = param3;
          if (80 != var5_int) {
            return false;
          }
          if (AsyncUrlDownload.field_e[81]) {
            stackIn_13_0 = this.focusPreviousChild(param2 + 87, param1);
          } else {
            stackIn_13_0 = this.focusNextChild(param1, 0);
          }
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("jc.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final boolean focusNextChild(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            this.setBounds(-84, (byte) -45, -88, 119, -105);
          }
          stackIn_7_0 = (null != this.field_F) && (!this.field_F.isFocused(-109)) && (this.field_F.takeFocus((byte) 48, param0));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("jc.CB(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final void blur(int param0) {
        if (param0 >= 0) {
          field_G = (Sprite[]) null;
        }
        if (this.field_F != null) {
          this.field_F.blur(-87);
        }
    }

    final void appendChildDebugTree(StringBuilder param0, Hashtable param1, int param2, int param3) {
        StringBuilder discarded$4 = null;
        int var5_int = 0;
        StringBuilder discarded$6 = null;
        StringBuilder discarded$5 = null;
        int var6 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = Terraphoenix.field_V;
        try {
          discarded$4 = param0.append('\n');
          for (var5_int = param3; var5_int <= param2; var5_int++) {
            discarded$6 = param0.append(' ');
          }
          if (null == this.field_F) {
            discarded$5 = param0.append("null");
          } else {
            this.field_F.appendDebugTree(34, param0, param2 + 1, param1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("jc.BB(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    boolean pointerPressed(boolean param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        RuntimeException var8 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            return false;
          }
          stackIn_7_0 = (null != this.field_F) && (this.field_F.pointerPressed(false, param1, this.y + param2, param3 + this.x, param4, param5, param6));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_10_0 = var8;
          stackIn_10_1 = new StringBuilder().append("jc.U(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param6).append(')').toString());
        }
    }

    final boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 2) {
            return true;
          }
          stackIn_7_0 = (null != this.field_F) && (this.field_F.takeFocus((byte) 120, param1));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("jc.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final boolean handleWheel(UiWidget param0, int param1, int param2, int param3, int param4, int param5, byte param6) {
        RuntimeException var8 = null;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param6 < 6) {
            return false;
          }
          stackIn_8_0 = (this.field_F != null) && (this.field_F.isFocused(-120)) && (this.field_F.handleWheel(param0, param1, param2, param3, param4, param5, (byte) 69));
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_11_0 = var8;
          stackIn_11_1 = new StringBuilder().append("jc.DB(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    StringBuilder appendDebugTree(int param0, StringBuilder param1, int param2, Hashtable param3) {
        RuntimeException var5 = null;
        Hashtable var6 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 34) {
            var6 = (Hashtable) null;
            this.appendChildDebugTree((StringBuilder) null, (Hashtable) null, -47, -58);
          }
          if (this.beginDebugTreeEntry(param1, param3, -88, param2)) {
            this.appendDebugProperties(param3, param2, (byte) 27, param1);
            this.appendChildDebugTree(param1, param3, param2, param0 - 34);
          }
          stackIn_6_0 = (StringBuilder) (param1);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("jc.KA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    static {
        field_B = "Click to continue";
        field_C = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
        field_E = "Your scientists need more alien resources to continue their research. Recover alien equipment to gain access to more topics.";
    }
}
