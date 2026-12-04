/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class WidgetContainer extends UiWidget implements WidgetContainerMarker {
    static Random field_z;
    static String[] field_B;
    IntrusiveDeque children;
    static ResourceArchive field_y;

    void setBounds(int param0, int param1, byte param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshChildLayouts(param2 ^ -104);
    }

    private final void refreshChildLayouts(int param0) {
        int var4 = BachelorFridge.field_y;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.children);
        UiWidget var5 = (UiWidget) (var2.beginForward((byte) 86));
        while (var5 != null) {
          var5.refreshLayout(6);
          var5 = (UiWidget) (var2.nextForward((byte) 0));
        }
        int var3 = -30 % ((param0 + 8) / 57);
    }

    void draw(byte param0, int param1, int param2, int param3) {
        int var8 = BachelorFridge.field_y;
        int var5 = 123 / ((-20 - param0) / 54);
        if (param2 == 0 &&
          this.renderer != null) {
          this.renderer.paintWidget(param3, (UiWidget) (this), 32679, param1, true);
        }
        IntrusiveDequeCursor var6 = new IntrusiveDequeCursor(this.children);
        UiWidget var7 = (UiWidget) (var6.beginBackward((byte) 120));
        while (var7 != null) {
          var7.draw((byte) -104, param1 + this.y, param2, this.x + param3);
          var7 = (UiWidget) (var6.nextBackward((byte) -124));
        }
    }

    private final void appendChildDebugTrees(int param0, Hashtable param1, StringBuilder param2, byte param3) {
        StringBuilder discarded$2 = null;
        int var7 = 0;
        StringBuilder discarded$3 = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var8 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var8 = BachelorFridge.field_y;
        try {
          var5 = new IntrusiveDequeCursor(this.children);
          var6 = (UiWidget) (var5.beginForward((byte) 40));
          while (var6 != null) {
            discarded$2 = param2.append('\n');
            for (var7 = 0; param0 >= var7; var7++) {
              discarded$3 = param2.append(' ');
            }
            var6.appendDebugTree(param1, 1 + param0, (byte) 113, param2);
            var6 = (UiWidget) (var5.nextForward((byte) 0));
          }
          if (param3 > -77) {
            field_z = (Random) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_12_0 = var5_ref;
          stackIn_12_1 = new StringBuilder().append("vd.CB(").append(param0).append(',');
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
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean tryLoadAllArchiveGroups(byte param0, ResourceArchive param1) {
        RuntimeException var2 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 89) {
            field_z = (Random) null;
          }
          stackIn_3_0 = param1.tryLoadAllGroups((byte) 107);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("vd.BB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void updateGammaLookupTable(double param0, int param1) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int[] stackIn_9_0 = null;
        int stackIn_9_1 = 0;
        int stackIn_10_2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var5 = BachelorFridge.field_y;
        try {
          if (param1 != 81) {
            field_z = (Random) null;
          }
          if (DualLinkDeque.field_e != param0) {
            for (var3_int = 0; var3_int < 256; var3_int++) {
              var4 = (int)(255.0 * Math.pow((double)var3_int / 255.0, param0));
              stackIn_9_0 = ChatComposerAndPacketNode.field_f;
              stackIn_9_1 = var3_int;
              if (var4 > 255) {
                stackIn_10_2 = 255;
              } else {
                stackIn_10_2 = var4;
              }
              stackIn_9_0[stackIn_9_1] = stackIn_10_2;
            }
            DualLinkDeque.field_e = param0;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "vd.SA(" + param0 + ',' + param1 + ')');
        }
    }

    final static void updateReportAbuseDialog(byte param0, boolean param1, int param2) {
        int var3 = 0;
        int var4 = 0;
        if (null != HslAdjustOperator.field_n) {
          var3 = HslAdjustOperator.field_n.updateAndPollReportAction(param1, true);
          if (var3 != -2) {
            if (var3 != -1) {
              var4 = HslAdjustOperator.field_n.isReportDetailsPanelExpanded(0) ? 1 : 0;
              MiniCreatureStatsPanel.sendPlayerReport(param2, (byte) 75, HslAdjustOperator.field_n.getReportedPlayerName((byte) 82), var3, var4 != 0, HslAdjustOperator.field_n.field_Eb);
            }
            HslAdjustOperator.field_n = null;
            MembershipBenefitsAssets.dismissActiveChatContextMenu(-121);
          }
        }
        if (param0 != -35) {
          WidgetContainer.updateReportAbuseDialog((byte) 62, true, 65);
        }
    }

    UiWidget getFocusedChild(int param0) {
        IntrusiveDequeCursor var2;
        UiWidget var3;
        int var4;
        ResourceArchive var5;
        var4 = BachelorFridge.field_y;
        var2 = new IntrusiveDequeCursor(this.children);
        if (param0 >= -26) {
          var5 = (ResourceArchive) null;
          WidgetContainer.tryLoadAllArchiveGroups((byte) 113, (ResourceArchive) null);
        }
        var3 = (UiWidget) (var2.beginForward((byte) 106));
        while (var3 != null) {
          if (var3.isFocused(1023)) {
            return var3;
          }
          var3 = (UiWidget) (var2.nextForward((byte) 0));
        }
        return null;
    }

    final boolean acquireFocus(UiWidget param0, int param1) {
        IntrusiveDequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        int var5 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = BachelorFridge.field_y;
        try {
          var3 = new IntrusiveDequeCursor(this.children);
          if (param1 > -78) {
            this.getTooltip((byte) -5);
          }
          var4 = (UiWidget) (var3.beginForward((byte) -117));
          while (var4 != null) {
            if (var4.acquireFocus(param0, -117)) {
              return true;
            }
            var4 = (UiWidget) (var3.nextForward((byte) 0));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("vd.W(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean focusPreviousChild(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        UiWidget var8 = null;
        IntrusiveDequeCursor var9 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = BachelorFridge.field_y;
        try {
          if (this.children.isEmpty(12917)) {
            return false;
          }
          var9 = new IntrusiveDequeCursor(this.children);
          if (param0 >= -121) {
            var8 = (UiWidget) null;
            this.pointerPressed(-33, -39, 54, -107, -45, (UiWidget) null, -22);
          }
          var4 = (UiWidget) (var9.beginBackward((byte) 121));
          while (var4 != null) {
            if (var4.isFocused(1023)) {
              var5 = new IntrusiveDequeCursor(this.children);
              var5.beginBackwardFrom(var4, (byte) -86);
              var6 = (UiWidget) (var5.nextBackward((byte) -124));
              while (var6 != null) {
                if (var6.acquireFocus(param1, -112)) {
                  return true;
                }
                var6 = (UiWidget) (var5.nextBackward((byte) -124));
              }
            }
            var4 = (UiWidget) (var9.nextBackward((byte) -124));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_22_0 = var3;
          stackIn_22_1 = new StringBuilder().append("vd.WA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final boolean pointerPressed(int param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        RuntimeException var8 = null;
        UiWidget var9 = null;
        int var10 = 0;
        IntrusiveDequeCursor var11 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = BachelorFridge.field_y;
        try {
          var11 = new IntrusiveDequeCursor(this.children);
          if (param1 != -7375) {
            this.setBounds(78, -90, (byte) 87, -47, 82);
          }
          var9 = (UiWidget) (var11.beginForward((byte) -103));
          while (var9 != null) {
            if (var9.isLinked((byte) -106)) {
              if (!var9.pointerPressed(param0, -7375, param2 + this.x, param3, param4 + this.y, param5, param6)) {
                var9 = (UiWidget) (var11.nextForward((byte) 0));
                continue;
              }
              return true;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_14_0 = var8;
          stackIn_14_1 = new StringBuilder().append("vd.L(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param6).append(')').toString());
        }
    }

    boolean handleKey(int param0, int param1, char param2, UiWidget param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        UiWidget var8 = null;
        IntrusiveDequeCursor var9 = null;
        boolean stackIn_16_0 = false;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = BachelorFridge.field_y;
        try {
          var9 = new IntrusiveDequeCursor(this.children);
          var8 = (UiWidget) (var9.beginForward((byte) -109));
          while (var8 != null) {
            if (var8.isLinked((byte) -106)) {
              if (var8.isFocused(1023) &&
                var8.handleKey(10, param1, param2, param3)) {
                return true;
              }
              var8 = (UiWidget) (var9.nextForward((byte) 0));
              continue;
            }
            break;
          }
          if (param0 != 10) {
            field_y = (ResourceArchive) null;
          }
          var6 = param1;
          if (var6 != 80) {
            return false;
          }
          if (InvincibleEvent.field_q[81]) {
            stackIn_16_0 = this.focusPreviousChild(-128, param3);
          } else {
            stackIn_16_0 = this.focusNextChild(param3, 1);
          }
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_19_0 = var5;
          stackIn_19_1 = new StringBuilder().append("vd.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    void updateMouseOver(int param0, int param1, UiWidget param2, int param3) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = BachelorFridge.field_y;
        try {
          super.updateMouseOver(param0, param1, param2, param3);
          var5 = new IntrusiveDequeCursor(this.children);
          var6 = (UiWidget) (var5.beginForward((byte) 14));
          while (var6 != null) {
            if (var6.isLinked((byte) -106)) {
              var6.updateMouseOver(param0 + this.x, param1 + this.y, param2, 20);
              var6 = (UiWidget) (var5.nextForward((byte) 0));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("vd.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    final StringBuilder appendDebugTree(Hashtable param0, int param1, byte param2, StringBuilder param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 < 20) {
            field_z = (Random) null;
          }
          if (this.beginDebugTreeEntry(param0, param1, param3, (byte) 122)) {
            this.appendDebugProperties(9, param0, param3, param1);
            this.appendChildDebugTrees(param1, param0, param3, (byte) -108);
          }
          stackIn_6_0 = (StringBuilder) (param3);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("vd.V(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final boolean handleWheel(int param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = BachelorFridge.field_y;
        try {
          var8 = new IntrusiveDequeCursor(this.children);
          var9 = (UiWidget) (var8.beginForward((byte) 127));
          while (var9 != null) {
            if (var9.isLinked((byte) -106)) {
              if (var9.isFocused(1023) &&
                var9.handleWheel(param0, 13, param2, param3, param4, param5, param6)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextForward((byte) 0));
              continue;
            }
            break;
          }
          if (param1 == 13) {
            return false;
          }
          field_y = (ResourceArchive) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_15_0 = var8_ref;
          stackIn_15_1 = new StringBuilder().append("vd.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param6).append(')').toString());
        }
    }

    String getTooltip(byte param0) {
        IntrusiveDequeCursor var2;
        UiWidget var3;
        String var4;
        int var5;
        StringBuilder var6;
        var5 = BachelorFridge.field_y;
        var2 = new IntrusiveDequeCursor(this.children);
        if (param0 != 16) {
          var6 = (StringBuilder) null;
          this.appendChildDebugTrees(-68, (Hashtable) null, (StringBuilder) null, (byte) -17);
        }
        var3 = (UiWidget) (var2.beginForward((byte) -122));
        while (var3 != null) {
          var4 = var3.getTooltip((byte) 16);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiWidget) (var2.nextForward((byte) 0));
        }
        return null;
    }

    final void addChild(UiWidget param0, int param1) {
        try {
          this.children.addLast(param0, true);
          int var3_int = 69 % ((param1 + 70) / 50);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vd.OA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final boolean isFocused(int param0) {
        if (param0 != 1023) {
          this.getMaximumRenderLayer(-75);
        }
        return this.getFocusedChild(-29) != null ? true : false;
    }

    WidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4, (WidgetListener) null);
        this.children = new IntrusiveDeque();
    }

    final boolean focusNextChild(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        IntrusiveDequeCursor var8 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = BachelorFridge.field_y;
        try {
          if (this.children.isEmpty(12917)) {
            return false;
          }
          if (param1 != 1) {
            return false;
          }
          var8 = new IntrusiveDequeCursor(this.children);
          var4 = (UiWidget) (var8.beginForward((byte) 30));
          while (var4 != null) {
            if (var4.isFocused(1023)) {
              var5 = new IntrusiveDequeCursor(this.children);
              var5.beginForwardFrom(param1 + 5999, var4);
              var6 = (UiWidget) (var5.nextForward((byte) 0));
              while (var6 != null) {
                if (var6.acquireFocus(param0, -123)) {
                  return true;
                }
                var6 = (UiWidget) (var5.nextForward((byte) 0));
              }
            }
            var4 = (UiWidget) (var8.nextForward((byte) 0));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_23_0 = var3;
          stackIn_23_1 = new StringBuilder().append("vd.RA(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_z = null;
        if (param0 != 20742) {
          WidgetContainer.releaseStatics(-83);
        }
        field_y = null;
        field_B = null;
    }

    final int getMaximumRenderLayer(int param0) {
        int var5 = 0;
        int var6 = BachelorFridge.field_y;
        int var2 = 0;
        if (param0 >= -3) {
          this.children = (IntrusiveDeque) null;
        }
        IntrusiveDequeCursor var3 = new IntrusiveDequeCursor(this.children);
        UiWidget var4 = (UiWidget) (var3.beginForward((byte) 36));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer(-61);
          if (var5 > var2) {
            var2 = var5;
          }
          var4 = (UiWidget) (var3.nextForward((byte) 0));
        }
        return var2;
    }

    final void pointerReleased(int param0, int param1, byte param2, UiWidget param3, int param4, int param5) {
        IntrusiveDequeCursor var7 = null;
        UiWidget var8 = null;
        int var9 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        var9 = BachelorFridge.field_y;
        try {
          var7 = new IntrusiveDequeCursor(this.children);
          var8 = (UiWidget) (var7.beginForward((byte) -128));
          while (var8 != null) {
            if (var8.isLinked((byte) -106)) {
              var8.pointerReleased(param0 + this.x, param1, (byte) -101, param3, param4, param5 + this.y);
              var8 = (UiWidget) (var7.nextForward((byte) 0));
              continue;
            }
            break;
          }
          if (param2 != -101) {
            this.isFocused(50);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_10_0 = var7_ref;
          stackIn_10_1 = new StringBuilder().append("vd.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void blur(int param0) {
        int var4 = BachelorFridge.field_y;
        if (param0 != 31) {
          field_y = (ResourceArchive) null;
        }
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.children);
        UiWidget var3 = (UiWidget) (var2.beginForward((byte) 79));
        while (var3 != null) {
          var3.blur(31);
          var3 = (UiWidget) (var2.nextForward((byte) 0));
        }
    }

    static {
        field_z = new Random();
    }
}
