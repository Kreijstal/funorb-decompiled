/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class UiWidget extends IntrusiveNode {
    String field_n;
    WidgetEventListener field_l;
    int field_A;
    int field_u;
    String field_s;
    boolean field_q;
    static PacketBuffer field_w;
    int field_m;
    WidgetRenderer field_y;
    int field_p;
    static String[] field_i;
    int field_o;
    static Sprite field_t;
    int field_r;
    static Sprite[] field_z;
    static String field_v;
    int field_x;
    TextLayout field_k;
    static IndexedSprite[] field_j;

    final static byte[] decompressArchiveContainer(int param0, byte[] param1) {
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        byte[] var5_ref_byte__ = null;
        int var5 = 0;
        byte[] var6 = null;
        PacketBuffer var9 = null;
        byte[] stackIn_7_0 = null;
        byte[] stackIn_10_0 = null;
        byte[] stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        Throwable decompiledCaughtException = null;
        Object var7 = null;
        try {
          var9 = new PacketBuffer(param1);
          var3 = var9.readUnsignedByte(16383);
          var4 = var9.readInt((byte) 113);
          if (0 <= var4 && (MenuLevelViews.field_b == 0 ||
            !(var4 > MenuLevelViews.field_b))) {
            if (param0 > -115) {
              stackIn_7_0 = (byte[]) null;
              return stackIn_7_0;
            }
            if (var3 == 0) {
              var5_ref_byte__ = new byte[var4];
              var9.readBytes(96, var5_ref_byte__, 0, var4);
              stackIn_10_0 = var5_ref_byte__;
              return stackIn_10_0;
            }
            var5 = var9.readInt((byte) 113);
            if (0 <= var5 && (MenuLevelViews.field_b == 0 ||
              !(MenuLevelViews.field_b < var5))) {
              var6 = new byte[var5];
              if (1 == var3) {
                Bzip2Decompressor.decompress(var6, var5, param1, var4, 9);
              } else {
                var7 = QuickChatMenuResources.field_b;
                synchronized (var7) {
                  QuickChatMenuResources.field_b.decompress((byte) 28, var6, var9);
                }
              }
              stackIn_24_0 = var6;
              return stackIn_24_0;
            }
            throw new RuntimeException();
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("al.AB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    void blur(int param0) {
        if (param0 != -24174) {
          field_v = (String) null;
        }
    }

    void setBounds(int param0, int param1, int param2, int param3, int param4) {
        if (param1 != -3050) {
          this.getMaximumRenderLayer((byte) -123);
        }
        this.field_p = param4;
        this.field_m = param2;
        this.field_x = param3;
        this.field_u = param0;
    }

    UiWidget(String param0, WidgetEventListener param1) {
        this(param0, EditableTextField.field_O.field_k, param1);
    }

    final void refreshLayout(int param0) {
        if (param0 < 33) {
          return;
        }
        this.setBounds(this.field_u, -3050, this.field_m, this.field_x, this.field_p);
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        if (param3 != 29221) {
          this.processPointerInput(38, false, true, 115);
        }
        if (param0 == 0 &&
          null != this.field_y) {
          this.field_y.paintWidget(-24969, this, param2, true, param1);
        }
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    final boolean processPointerInput(int param0, boolean param1, boolean param2, int param3) {
        int var5;
        DraggableWidgetContainer var6;
        int var7;
        var7 = TrackController.field_F ? 1 : 0;
        this.updatePointer(param3, param0, (byte) -124, this);
        var5 = this.isFocused(-96) ? 1 : 0;
        if (param2) {
          this.field_n = (String) null;
        }
        if (param1) {
          if (NodeHashTableIterator.field_c != 0 &&
            var5 != 0) {
            this.handleWheel(MouseXAndInputSupport.mouseX, param3, NodeHashTableIterator.field_c, param0, MouseYAndWeekdayNames.mouseY, this, (byte) 127);
          }
          if (InboundPacketAndTextSupport.clickButton != 0) {
            if (!this.pointerPressed(this, ArchiveSourceManager.clickY, ContentTransitionDialog.clickX, InboundPacketAndTextSupport.clickButton, 0, param0, param3)) {
              if (var5 != 0) {
                this.blur(-24174);
              }
            } else {
              param1 = false;
            }
          }
          if (0 == SecondaryNodeDeque.mouseButton &&
            EmailLoginCredentials.field_h != 0) {
            this.pointerReleased(this, false, MouseYAndWeekdayNames.mouseY, param3, MouseXAndInputSupport.mouseX, param0);
            var6 = DisplayModeAndClientState.field_e;
            if (var6 != null) {
              if (var6.field_l instanceof WidgetDropListener) {
                ((WidgetDropListener) (var6.field_l)).widgetDropped(var6, (DropTargetWidgetContainer) null, 21277);
              }
              DisplayModeAndClientState.field_e = null;
            }
          }
        } else {
          if (var5 != 0 &&
            InboundPacketAndTextSupport.clickButton != 0) {
            this.blur(-24174);
          }
        }
        EmailLoginCredentials.field_h = SecondaryNodeDeque.mouseButton;
        PendingHighscoreSubmission.updateTooltipState((byte) -127, this.getTooltipText(0));
        return param1;
    }

    final boolean beginDebugTreeEntry(byte param0, int param1, StringBuilder param2, Hashtable param3) {
        StringBuilder discarded$1 = null;
        RuntimeException var5 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 114) {
            return false;
          }
          if (param3.containsKey(this)) {
            discarded$1 = param2.append("<circular [0x").append(Integer.toHexString(this.hashCode())).append("]>");
            return false;
          }
          param3.put(this, this);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("al.VA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    boolean isFocused(int param0) {
        if (param0 >= -83) {
          this.getMaximumRenderLayer((byte) 69);
          return false;
        }
        return false;
    }

    boolean handleWheel(int param0, int param1, int param2, int param3, int param4, UiWidget param5, byte param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param6 == 127) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("al.PA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param6).append(')').toString());
        }
    }

    final boolean containsPointer(int param0, int param1, int param2, boolean param3, int param4) {
        boolean stackIn_8_0 = false;
        if (param3) {
          this.field_A = -82;
        }
        stackIn_8_0 = (param0 + this.field_p <= param2) && (param4 >= param1 + this.field_m) && (this.field_p + param0 + this.field_x > param2) && (param1 + this.field_m + this.field_u > param4);
        return stackIn_8_0;
    }

    void updatePointer(int param0, int param1, byte param2, UiWidget param3) {
        int var5_int = 0;
        boolean stackIn_7_1 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param2 != -124) {
            return;
          }
          var5_int = this.containsPointer(param1, param0, MouseXAndInputSupport.mouseX, false, MouseYAndWeekdayNames.mouseY) ? 1 : 0;
          if (var5_int != (this.field_q ? 1 : 0)) {
            stackIn_7_1 = (var5_int != 0);
            this.field_q = stackIn_7_1;
            if (this.field_l != null) {
              if (!(this.field_l instanceof WidgetHoverListener)) {
                return;
              }
              ((WidgetHoverListener) (this.field_l)).onWidgetHoverChanged(-11809, this, var5_int != 0);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("al.EA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final void appendDebugProperties(int param0, StringBuilder param1, int param2, Hashtable param3) {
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
        var6 = TrackController.field_F ? 1 : 0;
        try {
          discarded$0 = param1.append(this.getClass().getName()).append("[0x").append(Integer.toHexString(this.hashCode())).append("] @").append(this.field_p).append(",").append(this.field_m).append(" ").append(this.field_x).append("x").append(this.field_u);
          if (this.field_s != null) {
            discarded$1 = param1.append(" text=\"").append(this.field_s).append('"');
          }
          if (this.field_q) {
            discarded$2 = param1.append(" mouseover");
          }
          if (this.isFocused(-113)) {
            discarded$3 = param1.append(" focused");
          }
          if (null != this.field_y) {
            discarded$4 = param1.append(" renderer=");
            if (this.field_y instanceof UiWidget) {
              param1 = this.appendDebugTree(false, param3, param1, 1 + param2);
            } else {
              discarded$5 = param1.append(this.field_y);
            }
          }
          if (param0 != 34) {
            field_t = (Sprite) null;
          }
          if (this.field_l != null) {
            discarded$6 = param1.append(" listener=");
            if (!(this.field_l instanceof UiWidget)) {
              discarded$7 = param1.append(this.field_l);
              return;
            }
            param1 = this.appendDebugTree(false, param3, param1, 1 + param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("al.DB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(')').toString());
        }
    }

    final boolean processKeyInput(char param0, int param1, int param2) {
        if (this.isFocused(-122) &&
          this.handleKey((byte) 78, param0, this, param2)) {
          return true;
        }
        int var4 = param2;
        if (var4 == 80) {
          return this.takeFocus((byte) -123, this);
        }
        if (param1 != 3931) {
          this.getTooltipText(-29);
          return false;
        }
        return false;
    }

    void pointerReleased(UiWidget param0, boolean param1, int param2, int param3, int param4, int param5) {
        try {
          this.field_r = 0;
          if (param1) {
            this.field_o = 76;
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "al.GB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static void drawHalfBlendedColorSpan(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6, int param7, int param8, int param9) {
        int[] var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        byte[] var17 = null;
        int[] var18 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10_ref = null;
        var16 = TrackController.field_F ? 1 : 0;
        try {
          if (param7 != -1) {
            var17 = (byte[]) null;
            UiWidget.decompressArchiveContainer(103, (byte[]) null);
          }
          while (true) {
            param1--;
            if (param1 < 0) {
              return;
            }
            var18 = param6;
            var10 = var18;
            var11 = param8;
            var12 = param2;
            var13 = param9;
            var14 = param3;
            var15 = 8355711 & var18[var11] >> 1;
            var10[var11] = var15 + ((RandomAccessCacheFile.bitwiseAnd(var14, 33501438) >> 17) + RandomAccessCacheFile.bitwiseAnd(65280, var13 >> 9)) + RandomAccessCacheFile.bitwiseAnd(16711680, var12 >> 1);
            param8++;
            param9 = param9 + param4;
            param2 = param2 + param5;
            param3 = param3 + param0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10_ref = decompiledCaughtException;
          stackIn_8_0 = var10_ref;
          stackIn_8_1 = new StringBuilder().append("al.FB(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    final void drawAllLayers(int param0, int param1, int param2) {
        int var5_int = 0;
        int var6 = TrackController.field_F ? 1 : 0;
        int var4 = this.getMaximumRenderLayer((byte) -14);
        for (var5_int = param0; var5_int <= var4; var5_int++) {
          this.drawWidget(var5_int, param1, param2, 29221);
        }
        String var5 = ChatHistoryUpdates.getHoveredTooltipText(32);
        if (var5 != null) {
          EditableTextField.field_O.drawTooltip((byte) -86, CanvasInputAndProgressSupport.field_j, PendingHighscoreSubmission.field_m, var5);
        }
    }

    public final String toString() {
        return this.appendDebugTree(false, new Hashtable(), new StringBuilder(), 0).toString();
    }

    boolean pointerPressed(UiWidget param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        byte[] var9 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 != 0) {
            var9 = (byte[]) null;
            UiWidget.decompressArchiveContainer(85, (byte[]) null);
          }
          if (!this.containsPointer(param5, param6, param2, false, param1)) {
            return false;
          }
          this.field_r = param3;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_8_0 = var8;
          stackIn_8_1 = new StringBuilder().append("al.R(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    StringBuilder appendDebugTree(boolean param0, Hashtable param1, StringBuilder param2, int param3) {
        RuntimeException var5 = null;
        UiWidget var6 = null;
        StringBuilder stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry((byte) 121, param3, param2, param1)) {
            this.appendDebugProperties(34, param2, param3, param1);
          }
          if (param0) {
            var6 = (UiWidget) null;
            this.handleKey((byte) -107, 'ﾔ', (UiWidget) null, 124);
          }
          stackIn_5_0 = (StringBuilder) (param2);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("al.BB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(')').toString());
        }
    }

    String getTooltipText(int param0) {
        if (param0 != 0) {
          this.field_m = 111;
        }
        return !this.field_q ? null : this.field_n;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_j = null;
        field_t = null;
        if (param0 > -30) {
          UiWidget.clearDeclaredStaticReferences(17);
        }
        field_w = null;
        field_v = null;
        field_z = null;
        field_i = null;
    }

    boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < -104) {
            return false;
          }
          this.field_u = 109;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("al.QA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    int getMaximumRenderLayer(byte param0) {
        if (param0 != -14) {
          return -70;
        }
        return 0;
    }

    boolean handleKey(byte param0, char param1, UiWidget param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = 45 % ((17 - param0) / 51);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("al.GA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param3).append(')').toString());
        }
    }

    protected UiWidget() {
        this.field_A = 0;
        this.field_o = 0;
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
        this.field_A = 0;
        this.field_o = 0;
        try {
          this.field_s = param0;
          this.field_l = param2;
          this.field_y = param1;
          if (this.field_y instanceof TextWidgetRenderer) {
            var4 = (TextWidgetRenderer) ((Object) this.field_y);
            this.field_x = var4.getPreferredWidth(false, this);
            this.field_u = var4.getPreferredHeight(89, this);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("al.<init>(");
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
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    UiWidget(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5) {
        this.field_A = 0;
        this.field_o = 0;
        try {
          this.field_l = param5;
          this.field_m = param1;
          this.field_y = param4;
          this.field_p = param0;
          this.field_u = param3;
          this.field_x = param2;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "al.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_v = "Go Back";
        field_i = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
    }
}
