/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class DequeWidgetContainer extends UiWidget implements WidgetContainerMarker {
    static String[][] field_D;
    static int field_E;
    static IndexedSprite[] field_F;
    static MineDepthProfile[][] field_H;
    IntrusiveDeque field_G;

    boolean handleKey(char param0, UiWidget param1, byte param2, int param3) {
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        UiWidget var8 = null;
        IntrusiveDequeCursor var9 = null;
        boolean stackIn_15_0 = false;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = MinerDisturbance.field_ab;
        try {
          var9 = new IntrusiveDequeCursor(this.field_G);
          var8 = (UiWidget) (var9.first(param2 - 19785));
          while (var8 != null) {
            if (var8.isLinked(123)) {
              if (var8.isFocused(param2 - 5) &&
                var8.handleKey(param0, param1, (byte) -79, param3)) {
                return true;
              }
              var8 = (UiWidget) (var9.next(12537));
              continue;
            }
            break;
          }
          if (param2 != -79) {
            this.field_G = (IntrusiveDeque) null;
          }
          var6 = param3;
          if (var6 != 80) {
            return false;
          }
          if (GuestPlayConfirmationForm.field_O[81]) {
            stackIn_15_0 = this.focusPreviousChild(param1, param2 ^ -79);
          } else {
            stackIn_15_0 = this.focusNextChild(param1, (byte) 12);
          }
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("kn.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static String getPendingAccountPagePath(int param0) {
        if (param0 != 0) {
          field_F = (IndexedSprite[]) null;
        }
        return ProxyAuthenticationRequiredException.field_b;
    }

    void drawWidget(byte param0, int param1, int param2, int param3) {
        int var7 = MinerDisturbance.field_ab;
        if (param3 == 0 &&
          null != this.field_A) {
          this.field_A.paintWidget(param0 + 12084, param1, (UiWidget) (this), param2, true);
        }
        IntrusiveDequeCursor var9 = new IntrusiveDequeCursor(this.field_G);
        if (param0 != 4) {
          UiWidget var8 = (UiWidget) null;
          this.handleWheel(53, -89, 49, -8, (byte) -101, (UiWidget) null, 25);
        }
        UiWidget var6 = (UiWidget) (var9.last(true));
        while (var6 != null) {
          var6.drawWidget((byte) 4, this.field_u + param1, this.field_t + param2, param3);
          var6 = (UiWidget) (var9.previous(-119));
        }
    }

    final String getTooltipText(int param0) {
        IntrusiveDequeCursor var2;
        UiWidget var3;
        String var4;
        int var5;
        var5 = MinerDisturbance.field_ab;
        var2 = new IntrusiveDequeCursor(this.field_G);
        if (param0 != -27867) {
          return (String) null;
        }
        var3 = (UiWidget) (var2.first(-19864));
        while (var3 != null) {
          var4 = var3.getTooltipText(-27867);
          if (var4 != null) {
            return var4;
          }
          var3 = (UiWidget) (var2.next(12537));
        }
        return null;
    }

    final void pointerReleased(int param0, int param1, int param2, int param3, UiWidget param4, int param5) {
        IntrusiveDequeCursor var7 = null;
        UiWidget var8 = null;
        int var9 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        var9 = MinerDisturbance.field_ab;
        try {
          var7 = new IntrusiveDequeCursor(this.field_G);
          var8 = (UiWidget) (var7.first(-19864));
          while (var8 != null) {
            if (var8.isLinked(param5 + 127)) {
              var8.pointerReleased(param0 + this.field_u, param1, param2, param3 + this.field_t, param4, param5 + 0);
              var8 = (UiWidget) (var7.next(12537));
              continue;
            }
            break;
          }
          if (param5 != 0) {
            field_D = (String[][]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_10_0 = var7_ref;
          stackIn_10_1 = new StringBuilder().append("kn.LA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param5).append(')').toString());
        }
    }

    final boolean focusNextChild(UiWidget param0, byte param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        IntrusiveDequeCursor var8 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = MinerDisturbance.field_ab;
        try {
          if (this.field_G.isEmpty((byte) 108)) {
            return false;
          }
          var8 = new IntrusiveDequeCursor(this.field_G);
          if (param1 != 12) {
            field_F = (IndexedSprite[]) null;
          }
          var4 = (UiWidget) (var8.first(-19864));
          while (var4 != null) {
            if (var4.isFocused(45)) {
              var5 = new IntrusiveDequeCursor(this.field_G);
              var5.beginForwardAt(var4, (byte) 92);
              var6 = (UiWidget) (var5.next(12537));
              while (var6 != null) {
                if (var6.takeFocus(param0, 121)) {
                  return true;
                }
                var6 = (UiWidget) (var5.next(param1 + 12525));
              }
            }
            var4 = (UiWidget) (var8.next(12537));
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_21_0 = var3;
          stackIn_21_1 = new StringBuilder().append("kn.VB(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean takeFocus(UiWidget param0, int param1) {
        IntrusiveDequeCursor var3 = null;
        RuntimeException var3_ref = null;
        UiWidget var4 = null;
        int var5 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = MinerDisturbance.field_ab;
        try {
          var3 = new IntrusiveDequeCursor(this.field_G);
          if (param1 < 119) {
            return false;
          }
          var4 = (UiWidget) (var3.first(-19864));
          while (true) {
            if (var4 == null) {
              return false;
            }
            if (!var4.takeFocus(param0, 126)) {
              var4 = (UiWidget) (var3.next(12537));
              continue;
            }
            break;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("kn.UA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        RuntimeException runtimeException = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = MinerDisturbance.field_ab;
        try {
          super.updatePointer(param0, param1, (byte) 110, param3);
          if (param2 <= 49) {
            return;
          }
          var5 = new IntrusiveDequeCursor(this.field_G);
          var6 = (UiWidget) (var5.first(-19864));
          while (var6 != null) {
            if (var6.isLinked(123)) {
              var6.updatePointer(this.field_t + param0, this.field_u + param1, (byte) 90, param3);
              var6 = (UiWidget) (var5.next(12537));
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("kn.V(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    private final void appendChildDebugTrees(byte param0, Hashtable param1, int param2, StringBuilder param3) {
        StringBuilder discarded$3 = null;
        int var7 = 0;
        StringBuilder discarded$4 = null;
        UiWidget var6 = null;
        int var8 = 0;
        java.applet.Applet var9 = null;
        IntrusiveDequeCursor var10 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var8 = MinerDisturbance.field_ab;
        try {
          var10 = new IntrusiveDequeCursor(this.field_G);
          if (param0 != -84) {
            var9 = (java.applet.Applet) null;
            DequeWidgetContainer.getCookieValue((String) null, (byte) -102, (java.applet.Applet) null);
          }
          var6 = (UiWidget) (var10.first(-19864));
          while (var6 != null) {
            discarded$3 = param3.append('\n');
            for (var7 = 0; var7 <= param2; var7++) {
              discarded$4 = param3.append(' ');
            }
            var6.appendDebugTree((byte) -70, param1, 1 + param2, param3);
            var6 = (UiWidget) (var10.next(12537));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("kn.PB(").append(param0).append(',');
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
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static void appendUniqueChatMessage(ChatHistoryEntry param0, byte param1) {
        int var2_int = 0;
        ChatHistoryEntry var3 = null;
        int var4 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var2_intLifetime1;
        var4 = MinerDisturbance.field_ab;
        try {
          if (null == param0.field_e) {
            return;
          }
          if (param0.field_f != 0 ||
            param0.field_d != 0) {
            for (var2_int = 0; var2_int < PacketBuffer.field_p; var2_int++) {
              var3 = GamePacketInput.field_a[var2_int];
              if (var3.field_g == 2 &&
                param0.field_f == var3.field_f &&
                param0.field_d == var3.field_d) {
                return;
              }
            }
          }
          if (null != param0.field_a) {
          }
          MouseInputHandler.appendBoundedChatHistory(param0, 14288);
          var2_intLifetime1 = 69 % ((param1 - 11) / 53);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("kn.WB(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final int getMaximumRenderLayer(byte param0) {
        int var5 = 0;
        int var6 = MinerDisturbance.field_ab;
        int var2 = 0;
        IntrusiveDequeCursor var3 = new IntrusiveDequeCursor(this.field_G);
        if (param0 > -88) {
          field_E = -9;
        }
        UiWidget var4 = (UiWidget) (var3.first(-19864));
        while (var4 != null) {
          var5 = var4.getMaximumRenderLayer((byte) -120);
          if (var2 < var5) {
            var2 = var5;
          }
          var4 = (UiWidget) (var3.next(12537));
        }
        return var2;
    }

    final boolean handleWheel(int param0, int param1, int param2, int param3, byte param4, UiWidget param5, int param6) {
        IntrusiveDequeCursor var8 = null;
        RuntimeException var8_ref = null;
        UiWidget var9 = null;
        int var10 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = MinerDisturbance.field_ab;
        try {
          var8 = new IntrusiveDequeCursor(this.field_G);
          var9 = (UiWidget) (var8.first(-19864));
          while (var9 != null) {
            if (var9.isLinked(126)) {
              if (var9.isFocused(35) &&
                var9.handleWheel(param0, param1, param2, param3, (byte) -100, param5, param6)) {
                return true;
              }
              var9 = (UiWidget) (var8.next(12537));
              continue;
            }
            break;
          }
          if (param4 <= -53) {
            return false;
          }
          this.field_G = (IntrusiveDeque) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8_ref = decompiledCaughtException;
          stackIn_15_0 = var8_ref;
          stackIn_15_1 = new StringBuilder().append("kn.NA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param6).append(')').toString());
        }
    }

    final void blur(int param0) {
        int var4 = MinerDisturbance.field_ab;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_G);
        if (param0 != 4966) {
          StringBuilder var5 = (StringBuilder) null;
          this.appendDebugTree((byte) 55, (Hashtable) null, -74, (StringBuilder) null);
        }
        UiWidget var3 = (UiWidget) (var2.first(-19864));
        while (var3 != null) {
          var3.blur(4966);
          var3 = (UiWidget) (var2.next(12537));
        }
    }

    DequeWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4) {
        super(param0, param1, param2, param3, param4, (WidgetEventListener) null);
        this.field_G = new IntrusiveDeque();
    }

    final static void clearAppletSession(int param0, java.applet.Applet param1) {
        if (param0 != 13569) {
          return;
        }
        try {
          PlaceEffluviumOreEditorTool.writeAppletSessionCookie("", param1, (byte) -3);
          MarkerSlider.reloadAppletPage(param1, 30433);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "kn.SB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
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
        var10 = MinerDisturbance.field_ab;
        try {
          var11 = new IntrusiveDequeCursor(this.field_G);
          var9 = (UiWidget) (var11.first(-19864));
          while (var9 != null) {
            if (var9.isLinked(param2 + 124)) {
              if (!var9.pointerPressed(param0, param1 + this.field_t, 0, param3, param4, param5, this.field_u + param6)) {
                var9 = (UiWidget) (var11.next(12537));
                continue;
              }
              return true;
            }
            break;
          }
          if (param2 == 0) {
            return false;
          }
          field_D = (String[][]) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_14_0 = var8;
          stackIn_14_1 = new StringBuilder().append("kn.RA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param6).append(')').toString());
        }
    }

    final static String getCookieValue(String param0, byte param1, java.applet.Applet param2) {
        try {
          int var5 = 0;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          String stackIn_9_0 = null;
          Object stackIn_14_0 = null;
          RuntimeException stackIn_17_0 = null;
          StringBuilder stackIn_17_1 = null;
          String stackIn_18_2 = null;
          StringBuilder stackIn_20_1 = null;
          String stackIn_21_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3_ref = null;
          RuntimeException var3_ref2 = null;
          var7 = MinerDisturbance.field_ab;
          try {
            try {
              var3 = (String) (JavaScriptBridge.callWithoutArguments((byte) 18, "getcookies", param2));
              var4 = ClientTextAndRasterSupport.splitOnCharacter(';', true, var3);
              if (param1 != 114) {
                field_D = (String[][]) null;
              }
              for (var5 = 0; var5 < var4.length; var5++) {
                var6 = var4[var5].indexOf('=');
                if (0 <= var6 &&
                  var4[var5].substring(0, var6).trim().equals(param0)) {
                  stackIn_9_0 = var4[var5].substring(1 + var6).trim();
                  return stackIn_9_0;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3_ref = decompiledCaughtException;
            }
            stackIn_14_0 = null;
            return (String) (stackIn_14_0);
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_17_0 = var3_ref2;
            stackIn_17_1 = new StringBuilder().append("kn.NB(");
            if (param0 == null) {
              stackIn_18_2 = "null";
            } else {
              stackIn_18_2 = "{...}";
            }
            stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_21_2 = "null";
            } else {
              stackIn_21_2 = "{...}";
            }
            throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        if (param1 >= -33) {
          UiWidget var7 = (UiWidget) null;
          this.handleWheel(62, -126, -100, 75, (byte) -107, (UiWidget) null, 81);
        }
        super.setBounds(param0, -49, param2, param3, param4);
        this.refreshChildLayouts((byte) -48);
    }

    final boolean focusPreviousChild(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        IntrusiveDequeCursor var5 = null;
        UiWidget var6 = null;
        int var7 = 0;
        UiWidget var8 = null;
        IntrusiveDequeCursor var9 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = MinerDisturbance.field_ab;
        try {
          if (this.field_G.isEmpty((byte) 125)) {
            return false;
          }
          var9 = new IntrusiveDequeCursor(this.field_G);
          var4 = (UiWidget) (var9.last(true));
          while (var4 != null) {
            if (var4.isFocused(-118)) {
              var5 = new IntrusiveDequeCursor(this.field_G);
              var5.beginBackwardAt(false, var4);
              var6 = (UiWidget) (var5.previous(-126));
              while (var6 != null) {
                if (var6.takeFocus(param0, 122)) {
                  return true;
                }
                var6 = (UiWidget) (var5.previous(-120));
              }
            }
            var4 = (UiWidget) (var9.previous(param1 ^ -122));
          }
          if (param1 == 0) {
            return false;
          }
          var8 = (UiWidget) null;
          this.takeFocus((UiWidget) null, -17);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_21_0 = var3;
          stackIn_21_1 = new StringBuilder().append("kn.OB(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -15) {
          return;
        }
        field_H = (MineDepthProfile[][]) null;
        field_F = null;
        field_D = (String[][]) null;
    }

    UiWidget getFocusedChild(int param0) {
        IntrusiveDequeCursor var2;
        UiWidget var3;
        int var4;
        StringBuilder var5;
        var4 = MinerDisturbance.field_ab;
        var2 = new IntrusiveDequeCursor(this.field_G);
        if (param0 <= 107) {
          var5 = (StringBuilder) null;
          this.appendDebugTree((byte) 113, (Hashtable) null, 33, (StringBuilder) null);
        }
        var3 = (UiWidget) (var2.first(-19864));
        while (var3 != null) {
          if (var3.isFocused(-98)) {
            return var3;
          }
          var3 = (UiWidget) (var2.next(12537));
        }
        return null;
    }

    final StringBuilder appendDebugTree(byte param0, Hashtable param1, int param2, StringBuilder param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(param3, true, param2, param1)) {
            this.appendDebugProperties(param1, param3, 34, param2);
            this.appendChildDebugTrees((byte) -84, param1, param2, param3);
          }
          if (param0 != -70) {
            this.setBounds(28, -25, -97, -63, -17);
          }
          stackIn_5_0 = (StringBuilder) (param3);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("kn.SA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final boolean isFocused(int param0) {
        int var2 = 65 % ((-33 - param0) / 45);
        return null != this.getFocusedChild(127) ? true : false;
    }

    private final void refreshChildLayouts(byte param0) {
        int var5 = MinerDisturbance.field_ab;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_G);
        UiWidget var3 = (UiWidget) (var2.first(-19864));
        int var4 = 72 / ((param0 - 8) / 56);
        while (var3 != null) {
          var3.refreshLayout(-5257);
          var3 = (UiWidget) (var2.next(12537));
        }
    }

    final void addChild(int param0, UiWidget param1) {
        if (param0 != -1) {
          return;
        }
        try {
          this.field_G.addLast((byte) -126, param1);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "kn.TB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_H = new MineDepthProfile[2][];
        field_D = new String[][]{new String[]{"For basic mining, hold the <img=18> to get set, then press the arrow keys in the direction you want to mine. Check the instructions page for more complex control methods."}};
    }
}
