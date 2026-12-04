/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class DequeWidgetContainer extends UiWidget implements WidgetContainerMarker {
    static QuickChatParameterType field_x;
    static String field_u;
    IntrusiveDeque field_v;
    static Random field_w;
    static String field_y;

    final boolean focusPreviousChild(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        IntrusiveDequeIterator var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        IntrusiveDequeIterator var8 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = CrazyCrystals.field_B;
        try {
          if (this.field_v.isEmpty(-16497)) {
            return false;
          }
          var8 = new IntrusiveDequeIterator(this.field_v);
          if (param0 >= -50) {
            return true;
          }
          var4 = (UiWidget) (var8.beginBackward(100));
          while (var4 != null) {
            if (var4.isFocused(-126)) {
              var5 = new IntrusiveDequeIterator(this.field_v);
              var5.beginBackwardAt(var4, 200);
              var6 = (UiWidget) (var5.nextBackward(-43));
              while (var6 != null) {
                if (var6.takeFocus(true, param1)) {
                  return true;
                }
                var6 = (UiWidget) (var5.nextBackward(-90));
              }
            }
            var4 = (UiWidget) (var8.nextBackward(124));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_23_0 = var3;
          stackIn_23_1 = new StringBuilder().append("og.BB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    UiWidget getFocusedChild(boolean param0) {
        IntrusiveDequeIterator var2;
        UiWidget var3;
        int var4;
        var4 = CrazyCrystals.field_B;
        if (param0) {
          field_u = (String) null;
        }
        var2 = new IntrusiveDequeIterator(this.field_v);
        var3 = (UiWidget) (var2.beginForward((byte) 83));
        while (var3 != null) {
          if (var3.isFocused(-114)) {
            return var3;
          }
          var3 = (UiWidget) (var2.nextForward(108));
        }
        return null;
    }

    final boolean focusNextChild(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        IntrusiveDequeIterator var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        UiWidget var8 = null;
        IntrusiveDequeIterator var9 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = CrazyCrystals.field_B;
        try {
          if (this.field_v.isEmpty(-16497)) {
            return false;
          }
          var9 = new IntrusiveDequeIterator(this.field_v);
          var4 = (UiWidget) (var9.beginForward((byte) 120));
          if (param1 != -25911) {
            var8 = (UiWidget) null;
            this.handleWheel(60, 5, (UiWidget) null, 34, 14, 16, -17);
          }
          while (var4 != null) {
            if (var4.isFocused(param1 + 25789)) {
              var5 = new IntrusiveDequeIterator(this.field_v);
              var5.beginForwardAt((byte) 58, var4);
              var6 = (UiWidget) (var5.nextForward(param1 ^ -25952));
              while (var6 != null) {
                if (var6.takeFocus(true, param0)) {
                  return true;
                }
                var6 = (UiWidget) (var5.nextForward(118));
              }
            }
            var4 = (UiWidget) (var9.nextForward(param1 ^ 25974));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("og.EB(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    boolean handleKey(int param0, int param1, UiWidget param2, char param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        UiWidget var8 = null;
        IntrusiveDequeIterator var9 = null;
        boolean stackIn_16_0 = false;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = CrazyCrystals.field_B;
        try {
          if (param1 != 19279) {
            field_y = (String) null;
          }
          var9 = new IntrusiveDequeIterator(this.field_v);
          var8 = (UiWidget) (var9.beginForward((byte) 32));
          while (var8 != null) {
            if (var8.isLinked(-72)) {
              if (var8.isFocused(-123) &&
                var8.handleKey(param0, param1 + 0, param2, param3)) {
                return true;
              }
              var8 = (UiWidget) (var9.nextForward(106));
              continue;
            }
            break;
          }
          var6 = param0;
          if (80 != var6) {
            return false;
          }
          if (MusicPatchEnvelope.field_k[81]) {
            stackIn_16_0 = this.focusPreviousChild((byte) -57, param2);
          } else {
            stackIn_16_0 = this.focusNextChild(param2, -25911);
          }
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_21_0 = var5;
          stackIn_21_1 = new StringBuilder().append("og.AA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param3).append(')').toString());
        }
    }

    final static int hitTestMembershipButton(int param0, int param1, int param2) {
        if (CheckboxRenderer.field_a == null) {
          return -1;
        }
        if (RadialSelectorWidget.field_F <= param2 && RadialSelectorWidget.field_F + CheckboxRenderer.field_a.field_l > param2 && CampaignLevel.field_a <= param1 &&
          !(CheckboxRenderer.field_a.field_u + CampaignLevel.field_a <= param1)) {
          return 0;
        }
        if (param0 != 0) {
          DequeWidgetContainer.clearDeclaredStaticReferences(124);
        }
        if (CipherPacketBuffer.field_q <= param2 && CipherPacketBuffer.field_q + CheckboxRenderer.field_a.field_l > param2 && param1 >= ClientServicesAndAudioState.field_a &&
          !(ClientServicesAndAudioState.field_a + CheckboxRenderer.field_a.field_u <= param1)) {
          return 1;
        }
        return -1;
    }

    final void blur(byte param0) {
        int var4 = CrazyCrystals.field_B;
        IntrusiveDequeIterator var2 = new IntrusiveDequeIterator(this.field_v);
        UiWidget var3 = (UiWidget) (var2.beginForward((byte) 88));
        while (var3 != null) {
          var3.blur((byte) -93);
          var3 = (UiWidget) (var2.nextForward(-34));
        }
        if (param0 >= -84) {
          field_y = (String) null;
        }
    }

    final String getTooltipText(byte param0) {
        IntrusiveDequeIterator var2;
        UiWidget var3;
        String var4;
        int var5;
        var5 = CrazyCrystals.field_B;
        var2 = new IntrusiveDequeIterator(this.field_v);
        var3 = (UiWidget) (var2.beginForward((byte) 112));
        if (param0 >= -23) {
          return (String) null;
        }
        while (var3 != null) {
          var4 = var3.getTooltipText((byte) -110);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiWidget) (var2.nextForward(-2));
        }
        return null;
    }

    private final void refreshChildLayouts(byte param0) {
        int var4 = CrazyCrystals.field_B;
        if (param0 <= 31) {
          field_w = (Random) null;
        }
        IntrusiveDequeIterator var2 = new IntrusiveDequeIterator(this.field_v);
        UiWidget var3 = (UiWidget) (var2.beginForward((byte) 63));
        while (var3 != null) {
          var3.refreshLayout(-102);
          var3 = (UiWidget) (var2.nextForward(-81));
        }
    }

    void drawWidget(int param0, byte param1, int param2, int param3) {
        int var7 = CrazyCrystals.field_B;
        if (0 == param3 &&
          null != this.field_i) {
          this.field_i.paintWidget(param0, false, param2, (UiWidget) (this), true);
        }
        IntrusiveDequeIterator var5 = new IntrusiveDequeIterator(this.field_v);
        if (param1 > -12) {
          return;
        }
        UiWidget var6 = (UiWidget) (var5.beginBackward(9));
        while (var6 != null) {
          var6.drawWidget(param0 + this.field_j, (byte) -69, param2 + this.field_r, param3);
          var6 = (UiWidget) (var5.nextBackward(-31));
        }
    }

    final boolean isFocused(int param0) {
        if (param0 >= -107) {
          this.setBounds(-54, -99, 76, -102, (byte) -121);
        }
        return this.getFocusedChild(false) != null ? true : false;
    }

    final void addChild(UiWidget param0, int param1) {
        try {
          int var3_int = -34 % ((-70 - param1) / 41);
          this.field_v.addLast(0, param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "og.DB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        RuntimeException runtimeException = null;
        IntrusiveDequeIterator var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = CrazyCrystals.field_B;
        try {
          super.updatePointer(param0, 11, param2, param3);
          var5 = new IntrusiveDequeIterator(this.field_v);
          var7 = -15 % ((param1 + 50) / 59);
          var6 = (UiWidget) (var5.beginForward((byte) 32));
          while (var6 != null) {
            if (var6.isLinked(120)) {
              var6.updatePointer(param0, -124, this.field_j + param2, param3 + this.field_r);
              var6 = (UiWidget) (var5.nextForward(-118));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("og.N(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void appendChildDebugTrees(int param0, Hashtable param1, byte param2, StringBuilder param3) {
        StringBuilder discarded$3 = null;
        int var7 = 0;
        StringBuilder discarded$4 = null;
        IntrusiveDequeIterator var5 = null;
        UiWidget var6 = null;
        int var8 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var8 = CrazyCrystals.field_B;
        try {
          var5 = new IntrusiveDequeIterator(this.field_v);
          var6 = (UiWidget) (var5.beginForward(param2));
          while (var6 != null) {
            discarded$3 = param3.append('\n');
            for (var7 = 0; param0 >= var7; var7++) {
              discarded$4 = param3.append(' ');
            }
            var6.appendDebugTree(1 + param0, param2 ^ -34, param1, param3);
            var6 = (UiWidget) (var5.nextForward(103));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_10_0 = var5_ref;
          stackIn_10_1 = new StringBuilder().append("og.CB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final boolean takeFocus(boolean param0, UiWidget param1) {
        IntrusiveDequeIterator var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        int var5 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = CrazyCrystals.field_B;
        try {
          var3 = new IntrusiveDequeIterator(this.field_v);
          var4 = (UiWidget) (var3.beginForward((byte) 34));
          if (!param0) {
            field_x = (QuickChatParameterType) null;
          }
          while (true) {
            if (var4 == null) {
              return false;
            }
            if (!var4.takeFocus(true, param1)) {
              var4 = (UiWidget) (var3.nextForward(-13));
              continue;
            }
            break;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("og.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void setBounds(int param0, int param1, int param2, int param3, byte param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshChildLayouts((byte) 56);
    }

    DequeWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.field_v = new IntrusiveDeque();
    }

    final void pointerReleased(int param0, int param1, int param2, int param3, UiWidget param4, int param5) {
        RuntimeException runtimeException = null;
        IntrusiveDequeIterator var7 = null;
        UiWidget var8 = null;
        int var9 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = CrazyCrystals.field_B;
        try {
          var7 = new IntrusiveDequeIterator(this.field_v);
          var8 = (UiWidget) (var7.beginForward((byte) 89));
          if (param5 != 0) {
            return;
          }
          while (var8 != null) {
            if (var8.isLinked(-94)) {
              var8.pointerReleased(param0, param1 + this.field_j, this.field_r + param2, param3, param4, 0);
              var8 = (UiWidget) (var7.nextForward(param5 ^ 3));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_9_0 = runtimeException;
          stackIn_9_1 = new StringBuilder().append("og.PA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param5).append(')').toString());
        }
    }

    final boolean pointerPressed(int param0, int param1, UiWidget param2, boolean param3, int param4, int param5, int param6) {
        IntrusiveDequeIterator var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = CrazyCrystals.field_B;
        try {
          if (param3) {
            field_y = (String) null;
          }
          var8 = new IntrusiveDequeIterator(this.field_v);
          var9 = (UiWidget) (var8.beginForward((byte) 72));
          while (var9 != null) {
            if (var9.isLinked(110)) {
              if (var9.pointerPressed(this.field_r + param0, param1, param2, param3, param4 + this.field_j, param5, param6)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextForward(-22));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_15_0 = var8_ref;
          stackIn_15_1 = new StringBuilder().append("og.KA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final boolean handleWheel(int param0, int param1, UiWidget param2, int param3, int param4, int param5, int param6) {
        IntrusiveDequeIterator var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = CrazyCrystals.field_B;
        try {
          var8 = new IntrusiveDequeIterator(this.field_v);
          if (param0 != 1) {
            return false;
          }
          var9 = (UiWidget) (var8.beginForward((byte) 112));
          while (var9 != null) {
            if (var9.isLinked(param0 - 62)) {
              if (var9.isFocused(param0 ^ -128) &&
                var9.handleWheel(1, param1, param2, param3, param4, param5, param6)) {
                return true;
              }
              var9 = (UiWidget) (var8.nextForward(-103));
              continue;
            }
            break;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_16_0 = var8_ref;
          stackIn_16_1 = new StringBuilder().append("og.FB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final StringBuilder appendDebugTree(int param0, int param1, Hashtable param2, StringBuilder param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(0, param0, param3, param2)) {
            this.appendDebugProperties(param0, (byte) 126, param3, param2);
            this.appendChildDebugTrees(param0, param2, (byte) 81, param3);
          }
          if (param1 >= -85) {
            field_y = (String) null;
          }
          stackIn_6_0 = (StringBuilder) (param3);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("og.MA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_u = null;
        field_w = null;
        field_y = null;
        field_x = null;
        if (param0 != 697) {
          field_y = (String) null;
        }
    }

    final int getMaximumRenderLayer(byte param0) {
        int var5 = 0;
        int var6 = CrazyCrystals.field_B;
        int var2 = 0;
        IntrusiveDequeIterator var3 = new IntrusiveDequeIterator(this.field_v);
        if (param0 <= 30) {
          this.field_v = (IntrusiveDeque) null;
        }
        UiWidget var4 = (UiWidget) (var3.beginForward((byte) 80));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer((byte) 76);
          if (var5 > var2) {
            var2 = var5;
          }
          var4 = (UiWidget) (var3.nextForward(-46));
        }
        return var2;
    }

    static {
        field_x = new QuickChatParameterType(1, 2, 2, 0);
        field_u = "All Balls";
        field_w = new Random();
        field_y = "All Bombs";
    }
}
