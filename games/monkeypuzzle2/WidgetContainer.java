/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class WidgetContainer extends UiWidget implements WidgetContainerMarker {
    static int[] field_w;
    static String field_y;
    IntrusiveDeque field_u;
    static IntrusiveDeque field_v;
    static ModelMesh[] field_x;

    final void blur(int param0) {
        int var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        DequeCursor var2 = new DequeCursor(this.field_u);
        UiWidget var3 = (UiWidget) (var2.beginBackward((byte) -37));
        if (param0 != 13104) {
          this.blur(53);
        }
        while (var3 != null) {
          var3.blur(13104);
          var3 = (UiWidget) (var2.nextBackward(true));
        }
    }

    final int getMaximumRenderLayer(int param0) {
        int var5 = 0;
        int var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var2 = param0;
        DequeCursor var3 = new DequeCursor(this.field_u);
        UiWidget var4 = (UiWidget) (var3.beginBackward((byte) -37));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer(0);
          if (var2 < var5) {
            var2 = var5;
          }
          var4 = (UiWidget) (var3.nextBackward(true));
        }
        return var2;
    }

    final boolean takeFocus(UiWidget param0, boolean param1) {
        DequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        int var5 = 0;
        DequeCursor stackIn_12_0 = null;
        boolean stackIn_13_1 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var3 = new DequeCursor(this.field_u);
          if (param1) {
            return false;
          }
          var4 = (UiWidget) (var3.beginBackward((byte) -37));
          while (var4 != null) {
            if (var4.takeFocus(param0, false)) {
              return true;
            }
            stackIn_12_0 = var3;
            stackIn_13_1 = !(param1);
            var4 = (UiWidget) (((DequeCursor) (Object) stackIn_12_0).nextBackward(stackIn_13_1));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("ua.AA(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshChildLayouts((byte) 96);
    }

    final void addChild(byte param0, UiWidget param1) {
        if (param0 >= -17) {
          return;
        }
        try {
          this.field_u.addFirst(-8212, param1);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ua.SB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    void updatePointer(UiWidget param0, int param1, int param2, byte param3) {
        RuntimeException runtimeException = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          super.updatePointer(param0, param1, param2, (byte) -103);
          var5 = new DequeCursor(this.field_u);
          var6 = (UiWidget) (var5.beginBackward((byte) -37));
          if (param3 >= -13) {
            field_v = (IntrusiveDeque) null;
          }
          while (var6 != null) {
            if (var6.isLinked(-3548)) {
              var6.updatePointer(param0, param1 + this.field_e, param2 + this.field_r, (byte) -64);
              var6 = (UiWidget) (var5.nextBackward(true));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_9_0 = runtimeException;
          stackIn_9_1 = new StringBuilder().append("ua.E(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void playCoconutFallSound(int param0) {
        if (param0 < 81) {
          field_w = (int[]) null;
        }
        if (ChatMessage.field_d != null &&
          !ChatMessage.field_d.isSamplePositionOutOfRange()) {
          return;
        }
        ChatMessage.field_d = PcmSampleStream.createForPlaybackRate(AchievementNoticeAndErrorSupport.field_h[6], 100, 96);
        FieldValidationState.queueSoundSamplePlayback((byte) 35, ChatMessage.field_d);
    }

    private final void appendChildDebugTrees(Hashtable param0, int param1, StringBuilder param2, int param3) {
        StringBuilder discarded$2 = null;
        int var7 = 0;
        StringBuilder discarded$3 = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var8 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var8 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var5 = new DequeCursor(this.field_u);
          var6 = (UiWidget) (var5.beginBackward((byte) -37));
          while (var6 != null) {
            discarded$2 = param2.append('\n');
            for (var7 = 0; var7 <= param1; var7++) {
              discarded$3 = param2.append(' ');
            }
            var6.appendDebugTree(false, param2, param0, 1 + param1);
            var6 = (UiWidget) (var5.nextBackward(true));
          }
          if (param3 != 13467) {
            field_w = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_12_0 = var5_ref;
          stackIn_12_1 = new StringBuilder().append("ua.WB(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    boolean handleKey(UiWidget param0, char param1, int param2, int param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        UiWidget var7 = null;
        int var8 = 0;
        DequeCursor var9 = null;
        boolean stackIn_14_0 = false;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6Lifetime1;
        var8 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var9 = new DequeCursor(this.field_u);
          var6 = -77 % ((param3 - 37) / 50);
          var7 = (UiWidget) (var9.beginBackward((byte) -37));
          while (var7 != null) {
            if (var7.isLinked(-3548)) {
              if (var7.isFocused((byte) 103) &&
                var7.handleKey(param0, param1, param2, 124)) {
                return true;
              }
              var7 = (UiWidget) (var9.nextBackward(true));
              continue;
            }
            break;
          }
          var6Lifetime1 = param2;
          if (80 != var6Lifetime1) {
            return false;
          }
          if (!DualLinkNodeDeque.field_c[81]) {
            stackIn_14_0 = this.focusNextChild(param0, false);
          } else {
            stackIn_14_0 = this.focusPreviousChild((byte) 119, param0);
          }
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_19_0 = var5;
          stackIn_19_1 = new StringBuilder().append("ua.V(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        int var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (param1 == 0 &&
          this.field_h != null) {
          this.field_h.paintWidget(true, (UiWidget) (this), param2, param3, 69);
        }
        DequeCursor var5 = new DequeCursor(this.field_u);
        UiWidget var6 = (UiWidget) (var5.beginForward((byte) -102));
        while (var6 != null) {
          var6.drawWidget(param0 ^ 0, param1, this.field_e + param2, param3 + this.field_r);
          var6 = (UiWidget) (var5.nextForward(param0 - 3733));
        }
        if (param0 != 30) {
          this.isFocused((byte) 23);
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_w = null;
        field_v = null;
        field_y = null;
        if (param0 != 0) {
          return;
        }
        field_x = null;
    }

    final String getTooltipText(byte param0) {
        String var4 = null;
        int var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        DequeCursor var2 = new DequeCursor(this.field_u);
        UiWidget var3 = (UiWidget) (var2.beginBackward((byte) -37));
        while (var3 != null) {
          var4 = var3.getTooltipText((byte) 54);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiWidget) (var2.nextBackward(true));
        }
        if (param0 == 54) {
          return null;
        }
        this.drawWidget(89, -46, 124, -95);
        return null;
    }

    private final void refreshChildLayouts(byte param0) {
        int var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        DequeCursor var2 = new DequeCursor(this.field_u);
        if (param0 < 80) {
          this.isFocused((byte) -67);
        }
        UiWidget var3 = (UiWidget) (var2.beginBackward((byte) -37));
        while (var3 != null) {
          var3.refreshLayout(-1);
          var3 = (UiWidget) (var2.nextBackward(true));
        }
    }

    final boolean pointerPressed(int param0, int param1, int param2, int param3, UiWidget param4, int param5, int param6) {
        DequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var8 = new DequeCursor(this.field_u);
          if (param3 != -1625) {
            WidgetContainer.clearDeclaredStaticReferences(-119);
          }
          var9 = (UiWidget) (var8.beginBackward((byte) -37));
          while (var9 != null) {
            if (var9.isLinked(-3548)) {
              if (!var9.pointerPressed(param0 + this.field_e, param1, param2, -1625, param4, param5, param6 + this.field_r)) {
                var9 = (UiWidget) (var8.nextBackward(true));
                continue;
              }
              return true;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_14_0 = var8_ref;
          stackIn_14_1 = new StringBuilder().append("ua.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final void pointerReleased(int param0, int param1, UiWidget param2, int param3, int param4, int param5) {
        DequeCursor var7 = null;
        UiWidget var8 = null;
        int var9 = 0;
        UiWidget var10 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        var9 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var7 = new DequeCursor(this.field_u);
          var8 = (UiWidget) (var7.beginBackward((byte) -37));
          while (var8 != null) {
            if (var8.isLinked(-3548)) {
              var8.pointerReleased(this.field_e + param0, param1, param2, param3, 0, param5 + this.field_r);
              var8 = (UiWidget) (var7.nextBackward(true));
              continue;
            }
            break;
          }
          if (param4 != 0) {
            var10 = (UiWidget) null;
            this.pointerReleased(122, 7, (UiWidget) null, -60, 25, -69);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_10_0 = var7_ref;
          stackIn_10_1 = new StringBuilder().append("ua.I(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final boolean isFocused(byte param0) {
        if (param0 < 38) {
          this.getTooltipText((byte) 92);
        }
        return null != this.getFocusedChild(true) ? true : false;
    }

    UiWidget getFocusedChild(boolean param0) {
        DequeCursor var2;
        UiWidget var3;
        int var4;
        UiWidget var5;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        var2 = new DequeCursor(this.field_u);
        if (!param0) {
          var5 = (UiWidget) null;
          this.focusPreviousChild((byte) -39, (UiWidget) null);
        }
        var3 = (UiWidget) (var2.beginBackward((byte) -37));
        while (var3 != null) {
          if (var3.isFocused((byte) 40)) {
            return var3;
          }
          var3 = (UiWidget) (var2.nextBackward(param0));
        }
        return null;
    }

    final boolean handleWheel(int param0, UiWidget param1, int param2, int param3, int param4, int param5, int param6) {
        DequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param6 >= -109) {
            return false;
          }
          var8 = new DequeCursor(this.field_u);
          var9 = (UiWidget) (var8.beginBackward((byte) -37));
          while (var9 != null) {
            if (var9.isLinked(-3548)) {
              if (var9.isFocused((byte) 87) &&
                var9.handleWheel(param0, param1, param2, param3, param4, param5, -119)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextBackward(true));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_17_0 = var8_ref;
          stackIn_17_1 = new StringBuilder().append("ua.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final boolean focusNextChild(UiWidget param0, boolean param1) {
        DequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param1) {
            return true;
          }
          if (this.field_u.isEmpty(11253)) {
            return false;
          }
          var3 = new DequeCursor(this.field_u);
          var4 = (UiWidget) (var3.beginBackward((byte) -37));
          while (var4 != null) {
            if (var4.isFocused((byte) 122)) {
              var5 = new DequeCursor(this.field_u);
              var5.beginBackwardAt((byte) -127, (IntrusiveNode) (var4));
              var6 = (UiWidget) (var5.nextBackward(true));
              while (var6 != null) {
                if (var6.takeFocus(param0, false)) {
                  return true;
                }
                var6 = (UiWidget) (var5.nextBackward(true));
              }
            }
            var4 = (UiWidget) (var3.nextBackward(true));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_23_0 = var3_ref;
          stackIn_23_1 = new StringBuilder().append("ua.TB(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    final StringBuilder appendDebugTree(boolean param0, StringBuilder param1, Hashtable param2, int param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(param2, (byte) -127, param3, param1)) {
            this.appendDebugProperties(param2, param3, param1, -113);
            this.appendChildDebugTrees(param2, param3, param1, 13467);
          }
          if (param0) {
            this.setBounds(118, 103, -77, 34, 51);
          }
          stackIn_6_0 = (StringBuilder) (param1);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("ua.T(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    WidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.field_u = new IntrusiveDeque();
    }

    final boolean focusPreviousChild(byte param0, UiWidget param1) {
        DequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        DequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (this.field_u.isEmpty(11253)) {
            return false;
          }
          var3 = new DequeCursor(this.field_u);
          if (param0 <= 54) {
            return false;
          }
          var4 = (UiWidget) (var3.beginForward((byte) -96));
          while (var4 != null) {
            if (var4.isFocused((byte) 116)) {
              var5 = new DequeCursor(this.field_u);
              var5.beginForwardAt(-11121, var4);
              var6 = (UiWidget) (var5.nextForward(-3703));
              while (var6 != null) {
                if (!var6.takeFocus(param1, false)) {
                  var6 = (UiWidget) (var5.nextForward(-3703));
                  continue;
                }
                return true;
              }
            }
            var4 = (UiWidget) (var3.nextForward(-3703));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_22_0 = var3_ref;
          stackIn_22_1 = new StringBuilder().append("ua.RB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    static {
        int var0 = 0;
        field_y = "to keep fullscreen or";
        field_w = new int[5];
        for (var0 = 0; field_w.length > var0; var0++) {
          if (0 == var0) {
            field_w[var0] = var0 * 20 + 20 << 8;
          } else {
            field_w[var0] = 51 * var0 + 51 << 8;
          }
          if (var0 > 2) {
            field_w[var0] = LoginDialogAndPreviewState.bitwiseOr(field_w[var0], 22 * (-2 + var0) << 16);
          }
        }
        field_v = new IntrusiveDeque();
    }
}
