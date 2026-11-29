/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class WidgetContainer extends UiWidget implements WidgetContainerMarker {
    IntrusiveDeque field_C;
    static AccountConnectionPhase field_B;
    static String field_A;
    static SecondaryNodeHashTable field_z;
    static PcmStreamMixer field_E;
    static String field_D;

    final boolean isFocused(int param0) {
        if (param0 > -103) {
          return true;
        }
        return null != this.getFocusedChild((byte) -116) ? true : false;
    }

    private final void appendChildDebugTrees(Hashtable param0, int param1, StringBuilder param2, int param3) {
        StringBuilder discarded$3 = null;
        int var7 = 0;
        StringBuilder discarded$4 = null;
        UiWidget var6 = null;
        int var8 = 0;
        UiWidget var9 = null;
        DequeCursor var10 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var8 = Terraphoenix.field_V;
        try {
          var10 = new DequeCursor(this.field_C);
          var6 = (UiWidget) (var10.beginBackward((byte) -13));
          if (param1 != 81) {
            var9 = (UiWidget) null;
            this.takeFocus((byte) 44, (UiWidget) null);
          }
          while (var6 != null) {
            discarded$3 = param2.append('\n');
            for (var7 = 0; param3 >= var7; var7++) {
              discarded$4 = param2.append(' ');
            }
            var6.appendDebugTree(34, param2, param3 + 1, param0);
            var6 = (UiWidget) (var10.nextBackward(30));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("gb.BA(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean takeFocus(byte param0, UiWidget param1) {
        DequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        int var5 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Terraphoenix.field_V;
        try {
          var3 = new DequeCursor(this.field_C);
          var4 = (UiWidget) (var3.beginBackward((byte) -13));
          while (true) {
            if (var4 == null) {
              if (param0 >= 2) {
                return false;
              }
              field_A = (String) null;
              return false;
            }
            if (!var4.takeFocus((byte) 90, param1)) {
              var4 = (UiWidget) (var3.nextBackward(81));
              continue;
            }
            break;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("gb.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final void addChild(byte param0, UiWidget param1) {
        try {
          this.field_C.addFirst(param1, -16611);
          if (param0 != 95) {
            WidgetContainer.isAsciiDigit((byte) -55, 'ﾬ');
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "gb.W(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void writeHighscoreQuery(byte param0, HighscoreQuery param1, int param2) {
        BitPacketBuffer var3 = null;
        try {
          var3 = TextFieldValidator.field_l;
          var3.writeCipheredByte(-17410, param2);
          var3.writeByte(5, 3);
          if (param0 != 15) {
            field_A = (String) null;
          }
          var3.writeByte(0, param0 + 70);
          var3.writeShort(param0 ^ -1564407353, param1.field_s);
          var3.writeByte(param1.field_n, -103);
          var3.writeByte(param1.field_j, -102);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "gb.AA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void closeAccountConnection(int param0) {
        if (param0 != -17464) {
          field_z = (SecondaryNodeHashTable) null;
        }
        if (null != AccountConnectionState.field_e) {
          AccountConnectionState.field_e.close((byte) -126);
          AccountConnectionState.field_e = null;
        }
    }

    final int getMaximumRenderLayer(byte param0) {
        int var2;
        DequeCursor var3;
        UiWidget var4;
        int var5;
        int var6;
        var6 = Terraphoenix.field_V;
        var2 = 0;
        var3 = new DequeCursor(this.field_C);
        var4 = (UiWidget) (var3.beginBackward((byte) -13));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer((byte) 107);
          if (var5 > var2) {
            var2 = var5;
          }
          var4 = (UiWidget) (var3.nextBackward(76));
        }
        if (param0 < 23) {
          this.field_C = (IntrusiveDeque) null;
        }
        return var2;
    }

    final boolean pointerPressed(boolean param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        RuntimeException var8 = null;
        UiWidget var9 = null;
        int var10 = 0;
        DequeCursor var11 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = Terraphoenix.field_V;
        try {
          var11 = new DequeCursor(this.field_C);
          var9 = (UiWidget) (var11.beginBackward((byte) -13));
          while (var9 != null) {
            if (var9.isLinked((byte) -109)) {
              if (var9.pointerPressed(false, param1, param2 + this.y, param3 + this.x, param4, param5, param6)) {
                return true;
              }
              var9 = (UiWidget) (var11.nextBackward(102));
              continue;
            }
            break;
          }
          if (!param0) {
            return false;
          }
          field_D = (String) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_15_0 = var8;
          stackIn_15_1 = new StringBuilder().append("gb.U(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param6).append(')').toString());
        }
    }

    final void pointerReleased(int param0, int param1, int param2, int param3, int param4, UiWidget param5) {
        RuntimeException runtimeException = null;
        DequeCursor var7 = null;
        UiWidget var8 = null;
        int var9 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = Terraphoenix.field_V;
        try {
          var7 = new DequeCursor(this.field_C);
          if (param0 < 36) {
            this.getFocusedChild((byte) -50);
          }
          var8 = (UiWidget) (var7.beginBackward((byte) -13));
          while (var8 != null) {
            if (var8.isLinked((byte) -111)) {
              var8.pointerReleased(97, param1, this.y + param2, this.x + param3, param4, param5);
              var8 = (UiWidget) (var7.nextBackward(45));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("gb.HA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        RuntimeException runtimeException = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Terraphoenix.field_V;
        try {
          if (param3 <= 25) {
            field_z = (SecondaryNodeHashTable) null;
          }
          super.updatePointer(param0, param1, param2, 101);
          var5 = new DequeCursor(this.field_C);
          var6 = (UiWidget) (var5.beginBackward((byte) -13));
          while (var6 != null) {
            if (var6.isLinked((byte) -117)) {
              var6.updatePointer(param0, this.y + param1, this.x + param2, 73);
              var6 = (UiWidget) (var5.nextBackward(66));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("gb.B(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final StringBuilder appendDebugTree(int param0, StringBuilder param1, int param2, Hashtable param3) {
        RuntimeException var5 = null;
        UiWidget var6 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(param1, param3, param0 ^ -20, param2)) {
            this.appendDebugProperties(param3, param2, (byte) 27, param1);
            this.appendChildDebugTrees(param3, param0 + 47, param1, param2);
          }
          if (param0 != 34) {
            var6 = (UiWidget) null;
            this.handleKey('J', (UiWidget) null, -124, 44);
          }
          stackIn_6_0 = (StringBuilder) (param1);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("gb.KA(").append(param0).append(',');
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

    final static boolean containsPoint(int param0, int param1, int param2, byte param3, int param4, int param5, int param6) {
        boolean stackIn_8_0 = false;
        if (param3 != 76) {
          field_A = (String) null;
        }
        stackIn_8_0 = (param2 >= param0) && (param2 < param0 + param5) && (param1 <= param4) && (param4 < param6 + param1);
        return stackIn_8_0;
    }

    final static boolean isAsciiDigit(byte param0, char param1) {
        boolean stackIn_6_0 = false;
        if (param0 != 41) {
          WidgetContainer.scheduleOfflineLoginPanel(92, 99, -125);
        }
        stackIn_6_0 = (param1 >= 48) && (57 >= param1);
        return stackIn_6_0;
    }

    private final void refreshChildLayouts(boolean param0) {
        int var4 = Terraphoenix.field_V;
        if (param0) {
          field_D = (String) null;
        }
        DequeCursor var2 = new DequeCursor(this.field_C);
        UiWidget var3 = (UiWidget) (var2.beginBackward((byte) -13));
        while (var3 != null) {
          var3.refreshLayout(0);
          var3 = (UiWidget) (var2.nextBackward(85));
        }
    }

    final static void scheduleOfflineLoginPanel(int param0, int param1, int param2) {
        ClientScreenState.field_i = 15;
        GameLoginFlow.field_a = param2;
        LoginCredentials.field_g = param0;
        if (param1 != -25786) {
          WidgetContainer.isAsciiDigit((byte) -77, 'ￎ');
        }
    }

    final void setBounds(int param0, byte param1, int param2, int param3, int param4) {
        if (param1 < 45) {
          this.refreshChildLayouts(false);
        }
        super.setBounds(param0, (byte) 122, param2, param3, param4);
        this.refreshChildLayouts(false);
    }

    public static void clearStaticReferences(boolean param0) {
        field_B = null;
        field_z = null;
        field_E = null;
        field_A = null;
        if (param0) {
          return;
        }
        field_D = null;
    }

    final void blur(int param0) {
        int var4 = Terraphoenix.field_V;
        DequeCursor var2 = new DequeCursor(this.field_C);
        UiWidget var3 = (UiWidget) (var2.beginBackward((byte) -13));
        while (var3 != null) {
          var3.blur(-59);
          var3 = (UiWidget) (var2.nextBackward(101));
        }
        if (param0 >= 0) {
          this.getMaximumRenderLayer((byte) 24);
        }
    }

    final boolean handleWheel(UiWidget param0, int param1, int param2, int param3, int param4, int param5, byte param6) {
        DequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = Terraphoenix.field_V;
        try {
          if (param6 < 6) {
            field_D = (String) null;
          }
          var8 = new DequeCursor(this.field_C);
          var9 = (UiWidget) (var8.beginBackward((byte) -13));
          while (var9 != null) {
            if (var9.isLinked((byte) -59)) {
              if (var9.isFocused(-105) &&
                var9.handleWheel(param0, param1, param2, param3, param4, param5, (byte) 9)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextBackward(92));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_16_0 = var8_ref;
          stackIn_16_1 = new StringBuilder().append("gb.DB(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final boolean focusNextChild(UiWidget param0, byte param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        HighscoreQuery var8 = null;
        DequeCursor var9 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Terraphoenix.field_V;
        try {
          if (this.field_C.isEmpty((byte) -51)) {
            return false;
          }
          var9 = new DequeCursor(this.field_C);
          var4 = (UiWidget) (var9.beginBackward((byte) -13));
          while (var4 != null) {
            if (var4.isFocused(-126)) {
              var5 = new DequeCursor(this.field_C);
              var5.beginBackwardAt((byte) -113, (IntrusiveNode) (var4));
              var6 = (UiWidget) (var5.nextBackward(23));
              while (var6 != null) {
                if (!var6.takeFocus((byte) 52, param0)) {
                  var6 = (UiWidget) (var5.nextBackward(15));
                  continue;
                }
                return true;
              }
            }
            var4 = (UiWidget) (var9.nextBackward(112));
          }
          if (param1 < 77) {
            var8 = (HighscoreQuery) null;
            WidgetContainer.writeHighscoreQuery((byte) 71, (HighscoreQuery) null, 117);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("gb.V(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        int var7 = Terraphoenix.field_V;
        if (param2 == 0 &&
          this.listener != null) {
          this.listener.paintWidget(param3, (UiWidget) (this), param0, -24381, true);
        }
        DequeCursor var5 = new DequeCursor(this.field_C);
        if (param1 >= -106) {
          return;
        }
        UiWidget var6 = (UiWidget) (var5.beginForward(59));
        while (var6 != null) {
          var6.drawWidget(param0 + this.x, -128, param2, param3 + this.y);
          var6 = (UiWidget) (var5.nextForward(-119));
        }
    }

    WidgetContainer(int param0, int param1, int param2, int param3, WidgetActionListener param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.field_C = new IntrusiveDeque();
    }

    final boolean focusPreviousChild(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        DequeCursor var8 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Terraphoenix.field_V;
        try {
          if (param0 != 48) {
            this.isFocused(115);
          }
          if (this.field_C.isEmpty((byte) -75)) {
            return false;
          }
          var8 = new DequeCursor(this.field_C);
          var4 = (UiWidget) (var8.beginForward(81));
          while (var4 != null) {
            if (var4.isFocused(-109)) {
              var5 = new DequeCursor(this.field_C);
              var5.beginForwardAt(98, var4);
              var6 = (UiWidget) (var5.nextForward(-81));
              while (var6 != null) {
                if (!var6.takeFocus((byte) 35, param1)) {
                  var6 = (UiWidget) (var5.nextForward(-114));
                  continue;
                }
                return true;
              }
            }
            var4 = (UiWidget) (var8.nextForward(-111));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_21_0 = var3;
          stackIn_21_1 = new StringBuilder().append("gb.GA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    boolean handleKey(char param0, UiWidget param1, int param2, int param3) {
        RuntimeException var5 = null;
        UiWidget var6_ref_gl = null;
        int var6 = 0;
        int var7 = 0;
        DequeCursor var8 = null;
        boolean stackIn_16_0 = false;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Terraphoenix.field_V;
        try {
          var8 = new DequeCursor(this.field_C);
          var6_ref_gl = (UiWidget) (var8.beginBackward((byte) -13));
          if (param2 != 30) {
            return false;
          }
          while (var6_ref_gl != null) {
            if (var6_ref_gl.isLinked((byte) -61)) {
              if (var6_ref_gl.isFocused(-120) &&
                var6_ref_gl.handleKey(param0, param1, param2 ^ 0, param3)) {
                return true;
              }
              var6_ref_gl = (UiWidget) (var8.nextBackward(108));
              continue;
            }
            break;
          }
          var6 = param3;
          if (var6 != 80) {
            return false;
          }
          if (AsyncUrlDownload.field_e[81]) {
            stackIn_16_0 = this.focusPreviousChild(48, param1);
          } else {
            stackIn_16_0 = this.focusNextChild(param1, (byte) 88);
          }
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_19_0 = var5;
          stackIn_19_1 = new StringBuilder().append("gb.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final String getTooltipText(int param0) {
        DequeCursor var2;
        UiWidget var3;
        String var4;
        int var5;
        var5 = Terraphoenix.field_V;
        var2 = new DequeCursor(this.field_C);
        if (param0 < 70) {
          this.isFocused(-26);
        }
        var3 = (UiWidget) (var2.beginBackward((byte) -13));
        while (var3 != null) {
          var4 = var3.getTooltipText(71);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiWidget) (var2.nextBackward(32));
        }
        return null;
    }

    UiWidget getFocusedChild(byte param0) {
        int var4 = Terraphoenix.field_V;
        DequeCursor var2 = new DequeCursor(this.field_C);
        UiWidget var3 = (UiWidget) (var2.beginBackward((byte) -13));
        while (var3 != null) {
          if (var3.isFocused(-108)) {
            return var3;
          }
          var3 = (UiWidget) (var2.nextBackward(param0 ^ -10));
        }
        if (param0 == -116) {
          return null;
        }
        WidgetContainer.isAsciiDigit((byte) -118, 'ﾻ');
        return null;
    }

    static {
        field_A = "Creating a Jagex account is simple and free. Your account will remember your progress, highscores and achievements in every game. You can also use it to play some of our multiplayer games - and Jagex's other games!<br><br><col=2164A2>Please note - if you have a RuneScape account, you can click 'Go Back' and use your existing account to log in!</col>";
        field_D = "Login: ";
        field_B = new AccountConnectionPhase();
    }
}
