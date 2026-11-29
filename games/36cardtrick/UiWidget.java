/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class UiWidget extends IntrusiveNode {
    static IntrusiveDeque field_g;
    String field_n;
    int field_m;
    String field_r;
    int field_l;
    boolean field_j;
    int field_x;
    int field_q;
    int field_h;
    static boolean field_w;
    static String field_p;
    int field_i;
    static String field_t;
    WidgetRenderer field_v;
    static String[] field_u;
    TextLayout field_s;
    WidgetEventListener field_k;
    int field_o;

    final boolean processPointerInput(byte param0, int param1, int param2, boolean param3) {
        int var5;
        DraggableWidgetContainer var6;
        int var7;
        var7 = Main.field_T;
        this.updatePointer(param2, param1, this, 3);
        var5 = this.isFocused(82) ? 1 : 0;
        if (!param3) {
          if (var5 != 0 &&
            LeaderboardDataRequest.field_h != 0) {
            this.blur((byte) 28);
          }
        } else {
          if (ButtonSpritesAndOverlayState.field_f != 0 &&
            var5 != 0) {
            this.handleWheel(param1, ButtonSpritesAndOverlayState.field_b, param2, AchievementQueueAndOverlayResources.field_e, ButtonSpritesAndOverlayState.field_f, -1, this);
          }
          if (LeaderboardDataRequest.field_h != 0) {
            if (this.pointerPressed(param1, param2, MouseInputHandler.field_a, param0 + 77, this, LeaderboardDataRequest.field_h, ResizableModalDialog.field_N)) {
              param3 = false;
            } else {
              if (var5 != 0) {
                this.blur((byte) 39);
              }
            }
          }
          if (DebouncedFieldValidator.field_c == 0 &&
            KeyQueueAndRankingState.field_c != 0) {
            this.pointerReleased(false, this, ButtonSpritesAndOverlayState.field_b, param1, param2, AchievementQueueAndOverlayResources.field_e);
            var6 = LoginAndSoundState.field_i;
            if (var6 != null) {
              if (var6.field_k instanceof WidgetDropListener) {
                ((WidgetDropListener) (var6.field_k)).widgetDropped((DropTargetWidgetContainer) null, 15254, var6);
              }
              LoginAndSoundState.field_i = null;
            }
          }
        }
        KeyQueueAndRankingState.field_c = DebouncedFieldValidator.field_c;
        AppletUrlAndChatText.updateHoverTooltip(this.getTooltipText((byte) -79), (byte) -111);
        if (param0 == -116) {
          return param3;
        }
        return false;
    }

    boolean isFocused(int param0) {
        if (param0 < 44) {
          field_g = (IntrusiveDeque) null;
          return false;
        }
        return false;
    }

    final boolean containsPointer(int param0, int param1, int param2, int param3, int param4) {
        int var6;
        boolean stackIn_6_0 = false;
        var6 = 12 / ((29 - param0) / 53);
        stackIn_6_0 = (param1 + this.field_o <= param3) && (param2 >= this.field_i + param4) && (this.field_h + this.field_o + param1 > param3) && (param4 - (-this.field_i - this.field_q) > param2);
        return stackIn_6_0;
    }

    public final String toString() {
        return this.appendDebugTree(new Hashtable(), false, 0, new StringBuilder()).toString();
    }

    boolean handleKey(char param0, byte param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < -99) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("lk.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        if (param2 == ~param3 &&
          this.field_v != null) {
          this.field_v.paintWidget(param0, this, param2 ^ -11448, param1, true);
        }
    }

    StringBuilder appendDebugTree(Hashtable param0, boolean param1, int param2, StringBuilder param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(param3, param2, param1, param0)) {
            this.appendDebugProperties(param0, (byte) -16, param3, param2);
          }
          stackIn_4_0 = (StringBuilder) (param3);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("lk.V(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    boolean pointerPressed(int param0, int param1, int param2, int param3, UiWidget param4, int param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 > -14) {
            this.blur((byte) -54);
          }
          if (!this.containsPointer(104, param0, param6, param2, param1)) {
            return false;
          }
          this.field_x = param5;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_8_0 = var8;
          stackIn_8_1 = new StringBuilder().append("lk.K(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        int var5_int = 0;
        int stackIn_3_0 = 0;
        int stackIn_6_1 = 0;
        boolean stackIn_10_1 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          var5_int = this.containsPointer(param3 - 31, param1, AchievementQueueAndOverlayResources.field_e, ButtonSpritesAndOverlayState.field_b, param0) ? 1 : 0;
          stackIn_3_0 = (var5_int != 0) ? 0 : 1;
          if (this.field_j) {
            stackIn_6_1 = 0;
          } else {
            stackIn_6_1 = 1;
          }
          if (stackIn_3_0 != stackIn_6_1) {
            stackIn_10_1 = (var5_int != 0);
            this.field_j = stackIn_10_1;
            if (null != this.field_k &&
              this.field_k instanceof WidgetHoverListener) {
              ((WidgetHoverListener) (this.field_k)).onWidgetHoverChanged(18686, var5_int != 0, this);
            }
          }
          if (param3 != 3) {
            this.getTooltipText((byte) -13);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("lk.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean beginDebugTreeEntry(StringBuilder param0, int param1, boolean param2, Hashtable param3) {
        StringBuilder discarded$1 = null;
        RuntimeException var5 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2) {
            this.handleKey('M', (byte) 53, -34, (UiWidget) null);
          }
          if (param3.containsKey(this)) {
            discarded$1 = param0.append("<circular [0x").append(Integer.toHexString(this.hashCode())).append("]>");
            return false;
          }
          param3.put(this, this);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("lk.Q(");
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
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final boolean processKeyInput(char param0, int param1, int param2) {
        if (param1 != 34) {
          this.field_v = (WidgetRenderer) null;
        }
        if (this.isFocused(83) &&
          this.handleKey(param0, (byte) -112, param2, this)) {
          return true;
        }
        int var4 = param2;
        if (var4 != 80) {
          return false;
        }
        return this.takeFocus(98, this);
    }

    final void refreshLayout(int param0) {
        this.setBounds(this.field_q, this.field_i, this.field_h, this.field_o, true);
        if (param0 != 26947) {
          this.pointerPressed(-106, 85, -20, -95, (UiWidget) null, 30, 45);
        }
    }

    final static IndexedSprite[] loadIndexedSpriteFramesByName(String param0, String param1, byte param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        IndexedSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param3.getGroupIdByName(18659, param1);
          var5 = param3.getFileIdByName(var4_int, param0, (byte) 7);
          if (param2 <= 4) {
            UiWidget.writeAppletSettingsCookie((java.applet.Applet) null, 118, (String) null);
          }
          stackIn_3_0 = FullscreenStatusDialog.loadIndexedSpriteFramesById(var5, param3, var4_int, 505437496);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("lk.W(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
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
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    void blur(byte param0) {
        if (param0 <= 27) {
          this.handleKey('j', (byte) -11, 35, (UiWidget) null);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        if (param0 != 0) {
          return;
        }
        field_u = null;
        field_t = null;
        field_p = null;
    }

    int getMaximumRenderLayer(int param0) {
        if (param0 != -1) {
          return 126;
        }
        return 0;
    }

    final static void writeAppletSettingsCookie(java.applet.Applet param0, int param1, String param2) {
        try {
          String var6 = null;
          String var5 = null;
          String var4 = null;
          String var7 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          String var5Lifetime5;
          String var5Lifetime6;
          try {
            LoginStatusAndMusicResources.field_a = param2;
            try {
              var6 = param0.getParameter("cookieprefix");
              var5 = var6;
              var5Lifetime1 = var6;
              var4 = param0.getParameter("cookiehost");
              var5Lifetime2 = var4;
              var5Lifetime3 = var4;
              var7 = var6 + "settings=" + param2 + "; version=1; path=/; domain=" + var4;
              var5Lifetime4 = var7;
              var5Lifetime5 = var7;
              if (param2.length() != param1) {
                var5Lifetime6 = var7 + "; Expires=" + MarkerSliderWidget.formatCookieExpiryDate(-117, 94608000000L + ClientClockAndStartupResources.correctedCurrentTimeMillis(105)) + "; Max-Age=" + 94608000L;
              } else {
                var5Lifetime6 = var7 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              JavaScriptBridge.evaluate(param0, "document.cookie=\"" + var5Lifetime6 + "\"", param1 ^ -12300);
            } catch (Throwable throwable) {
            }
            GuestPlayConfirmationForm.updateBrowserNavigationLinks(true, param0);
          } catch (RuntimeException runtimeException) {
            throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "lk.T(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    UiWidget(String param0, WidgetEventListener param1) {
        this(param0, SharedUiTheme.field_a.field_h, param1);
    }

    void pointerReleased(boolean param0, UiWidget param1, int param2, int param3, int param4, int param5) {
        try {
          this.field_x = 0;
          if (param0) {
            this.isFocused(97);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "lk.O(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    boolean handleWheel(int param0, int param1, int param2, int param3, int param4, int param5, UiWidget param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param5 == -1) {
            return false;
          }
          this.beginDebugTreeEntry((StringBuilder) null, -28, false, (Hashtable) null);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("lk.EA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    String getTooltipText(byte param0) {
        if (param0 != -79) {
          this.appendDebugTree((Hashtable) null, true, 102, (StringBuilder) null);
        }
        if (!this.field_j) {
          return null;
        }
        return this.field_n;
    }

    final void appendDebugProperties(Hashtable param0, byte param1, StringBuilder param2, int param3) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        StringBuilder discarded$5 = null;
        StringBuilder discarded$6 = null;
        StringBuilder discarded$7 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = Main.field_T;
        try {
          discarded$0 = param2.append(this.getClass().getName()).append("[0x").append(Integer.toHexString(this.hashCode())).append("] @").append(this.field_o).append(",").append(this.field_i).append(" ").append(this.field_h).append("x").append(this.field_q);
          if (null != this.field_r) {
            discarded$1 = param2.append(" text=\"").append(this.field_r).append('"');
          }
          if (param1 != -16) {
            return;
          }
          if (this.field_j) {
            discarded$2 = param2.append(" mouseover");
          }
          if (this.isFocused(86)) {
            discarded$3 = param2.append(" focused");
          }
          if (null != this.field_v) {
            discarded$4 = param2.append(" renderer=");
            if (this.field_v instanceof UiWidget) {
              param2 = this.appendDebugTree(param0, false, 1 + param3, param2);
            } else {
              discarded$5 = param2.append(this.field_v);
            }
          }
          if (this.field_k != null) {
            discarded$6 = param2.append(" listener=");
            if (!(this.field_k instanceof UiWidget)) {
              discarded$7 = param2.append(this.field_k);
            } else {
              param2 = this.appendDebugTree(param0, false, 1 + param3, param2);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("lk.FA(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(')').toString());
        }
    }

    void setBounds(int param0, int param1, int param2, int param3, boolean param4) {
        this.field_o = param3;
        this.field_i = param1;
        this.field_q = param0;
        this.field_h = param2;
        if (!param4) {
          this.field_q = -35;
        }
    }

    boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= 71) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("lk.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    protected UiWidget() {
        this.field_m = 0;
        this.field_l = 0;
    }

    UiWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        RuntimeException runtimeException = null;
        TextWidgetRenderer var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_m = 0;
        this.field_l = 0;
        try {
          this.field_r = param0;
          this.field_k = param2;
          this.field_v = param1;
          if (this.field_v instanceof TextWidgetRenderer) {
            var4 = (TextWidgetRenderer) ((Object) this.field_v);
            this.field_h = var4.getPreferredWidth(this, (byte) 59);
            this.field_q = var4.getPreferredHeight(-2, this);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("lk.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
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
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    UiWidget(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5) {
        this.field_m = 0;
        this.field_l = 0;
        try {
          this.field_q = param3;
          this.field_h = param2;
          this.field_o = param0;
          this.field_v = param4;
          this.field_i = param1;
          this.field_k = param5;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "lk.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawAllLayers(int param0, byte param1, int param2) {
        int var6_int = 0;
        int var7 = Main.field_T;
        int var4 = -127 / ((-39 - param1) / 62);
        int var5 = this.getMaximumRenderLayer(-1);
        for (var6_int = 0; var6_int <= var5; var6_int++) {
          this.drawWidget(param0, param2, -1, var6_int);
        }
        String var6 = NameSuggestionSupport.getActiveHoverTooltipText((byte) -108);
        if (var6 != null) {
          SharedUiTheme.field_a.drawTooltip(ConfirmedEmailAvailabilityValidator.field_k, (byte) -53, var6, ScoreAndDisplayNameResources.field_a);
        }
    }

    static {
        field_g = new IntrusiveDeque();
        field_p = "Connection lost. <%0>";
        field_t = "By clicking Create, you agree to the <%0><hotspot=0>Terms of Use</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
        field_u = new String[]{"Complete level<nbsp>1", "Complete level<nbsp>2", "Complete level<nbsp>3", "Complete level<nbsp>4", "Complete level<nbsp>5", "Complete a level with no more than 18<nbsp>misses", "Complete a level with no more than 12<nbsp>misses", "Complete a level with no more than 9<nbsp>misses", "Complete a level with 1:00 remaining", "Complete a level with 1:30 remaining", "Complete a level with 2:00 remaining", "Complete a level with 2:30 remaining", "Manage 3 hits in a row (not counting the last two of a<nbsp>level)", "Manage 4 hits in a row (not counting the last two of a<nbsp>level)", "Manage 5 hits in a row (not counting the last two of a<nbsp>level)"};
    }
}
