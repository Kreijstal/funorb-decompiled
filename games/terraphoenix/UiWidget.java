/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class UiWidget extends IntrusiveNode {
    WidgetActionListener listener;
    static String field_t;
    int field_j;
    int field_y;
    static int field_k;
    static int field_m;
    TextLayout field_q;
    boolean field_s;
    static String field_h;
    static String field_i;
    int height;
    String field_x;
    int width;
    WidgetEventListener field_r;
    int y;
    int field_v;
    int x;
    String text;

    final static TextValidationResult createAccountTextValidation(String param0, int param1) {
        RuntimeException var2 = null;
        TextValidationResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 20) {
            UiWidget.resetStaticState(true);
          }
          stackIn_3_0 = new TextValidationResult(param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("gl.MB(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    UiWidget(String param0, WidgetEventListener param1) {
        this(param0, FrameTimer.field_c.field_t, param1);
    }

    boolean pointerPressed(boolean param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.containsPointer(param3, param2, param0, param6, param1)) {
            this.field_j = param4;
          }
          if (!param0) {
            return false;
          }
          this.containsPointer(46, -85, true, 48, 3);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_8_0 = var8;
          stackIn_8_1 = new StringBuilder().append("gl.U(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param6).append(')').toString());
        }
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        if (param1 > -106) {
          this.setBounds(65, (byte) -102, 18, -45, 98);
          if (0 != param2) {
            return;
          }
          if (this.listener != null) {
            this.listener.paintWidget(param3, this, param0, -24381, true);
            return;
          }
          return;
        }
        if (0 != param2) {
          return;
        }
        if (this.listener != null) {
          this.listener.paintWidget(param3, this, param0, -24381, true);
          return;
        }
    }

    boolean isFocused(int param0) {
        if (param0 > -103) {
          field_t = (String) null;
          return false;
        }
        return false;
    }

    String getTooltipText(int param0) {
        if (param0 < 70) {
          String var3 = (String) null;
          UiWidget.createAccountTextValidation((String) null, 49);
          if (this.field_s) {
            return this.field_x;
          }
          return null;
        }
        if (this.field_s) {
          return this.field_x;
        }
        return null;
    }

    boolean handleKey(char param0, UiWidget param1, int param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == 30) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("gl.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    StringBuilder appendDebugTree(int param0, StringBuilder param1, int param2, Hashtable param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 34) {
            field_i = (String) null;
          }
          if (this.beginDebugTreeEntry(param1, param3, -48, param2)) {
            this.appendDebugProperties(param3, param2, (byte) 27, param1);
          }
          stackIn_6_0 = (StringBuilder) (param1);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("gl.KA(").append(param0).append(',');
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

    void blur(int param0) {
        if (param0 > 0) {
          this.height = 83;
        }
    }

    public static void resetStaticState(boolean param0) {
        field_i = null;
        if (!param0) {
          field_k = 105;
          field_t = null;
          field_h = null;
          return;
        }
        field_t = null;
        field_h = null;
    }

    final boolean beginDebugTreeEntry(StringBuilder param0, Hashtable param1, int param2, int param3) {
        StringBuilder discarded$1 = null;
        RuntimeException var5 = null;
        Hashtable var6 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 >= -29) {
            var6 = (Hashtable) null;
            this.beginDebugTreeEntry((StringBuilder) null, (Hashtable) null, -39, -117);
          }
          if (param1.containsKey(this)) {
            discarded$1 = param0.append("<circular [0x").append(Integer.toHexString(this.hashCode())).append("]>");
            return false;
          }
          param1.put(this, this);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("gl.PB(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        UiWidget var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > 2) {
            return false;
          }
          var4 = (UiWidget) null;
          this.handleWheel((UiWidget) null, -124, 106, 49, -92, 11, (byte) 17);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("gl.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final boolean processPointerInput(boolean param0, int param1, int param2, int param3) {
        int var5;
        int var7;
        DraggableWidgetContainer var8;
        DraggableWidgetContainer var9;
        DraggableWidgetContainer var10;
        DraggableWidgetContainer var11;
        DraggableWidgetContainer var12;
        var7 = Terraphoenix.field_V;
        this.updatePointer(this, param2, param1, 85);
        if (param3 < 111) {
          return true;
        }
        var5 = this.isFocused(-113) ? 1 : 0;
        if (!param0) {
          if (var5 != 0 &&
            DiskArchiveRequest.field_I != 0) {
            this.blur(-31);
          }
          GameAssetState.field_k = EquipmentInstance.field_f;
          RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
          return param0;
        }
        if (RichTextWidget.field_P == 0) {
          regionExit1: {
            if (DiskArchiveRequest.field_I != 0) {
              if (this.pointerPressed(false, AccountFormLabels.field_c, param2, param1, DiskArchiveRequest.field_I, this, StartupMeshRenderer.field_c)) {
                param0 = false;
                if (var7 == 0) {
                  break regionExit1;
                }
              }
              if (var5 != 0) {
                this.blur(-23);
                if (EquipmentInstance.field_f == 0 &&
                  0 != GameAssetState.field_k) {
                  this.pointerReleased(79, DisplayMode.field_j, param2, param1, MouseWheelInput.field_b, this);
                  var8 = SpriteState.field_w;
                  if (var8 != null) {
                    if (!(var8.field_r instanceof WidgetDropListener)) {
                      SpriteState.field_w = null;
                    } else {
                      ((WidgetDropListener) (var8.field_r)).widgetDropped((DropTargetWidgetContainer) null, var8, 98);
                      SpriteState.field_w = null;
                    }
                  }
                  if (var7 != 0 &&
                    DiskArchiveRequest.field_I != 0) {
                    this.blur(-31);
                  }
                }
                GameAssetState.field_k = EquipmentInstance.field_f;
                RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
                return param0;
              }
            }
          }
          if (EquipmentInstance.field_f != 0) {
            GameAssetState.field_k = EquipmentInstance.field_f;
            RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
            return param0;
          }
          if (0 == GameAssetState.field_k) {
            GameAssetState.field_k = EquipmentInstance.field_f;
            RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
            return param0;
          }
          this.pointerReleased(79, DisplayMode.field_j, param2, param1, MouseWheelInput.field_b, this);
          var9 = SpriteState.field_w;
          if (var9 != null) {
            if (var9.field_r instanceof WidgetDropListener) {
              ((WidgetDropListener) (var9.field_r)).widgetDropped((DropTargetWidgetContainer) null, var9, 98);
            }
            SpriteState.field_w = null;
          }
          if (var7 != 0 &&
            var5 != 0 &&
            DiskArchiveRequest.field_I != 0) {
            this.blur(-31);
          }
          GameAssetState.field_k = EquipmentInstance.field_f;
          RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
          return param0;
        }
        if (var5 != 0) {
          this.handleWheel(this, param1, RichTextWidget.field_P, DisplayMode.field_j, param2, MouseWheelInput.field_b, (byte) 37);
          if (DiskArchiveRequest.field_I != 0) {
            if (this.pointerPressed(false, AccountFormLabels.field_c, param2, param1, DiskArchiveRequest.field_I, this, StartupMeshRenderer.field_c)) {
              param0 = false;
              if (var7 != 0) {
                this.blur(-23);
              }
            } else {
              this.blur(-23);
            }
          }
          if (EquipmentInstance.field_f != 0) {
            GameAssetState.field_k = EquipmentInstance.field_f;
            RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
            return param0;
          }
          if (0 == GameAssetState.field_k) {
            GameAssetState.field_k = EquipmentInstance.field_f;
            RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
            return param0;
          }
          this.pointerReleased(79, DisplayMode.field_j, param2, param1, MouseWheelInput.field_b, this);
          var12 = SpriteState.field_w;
          if (var12 != null) {
            if (var12.field_r instanceof WidgetDropListener) {
              ((WidgetDropListener) (var12.field_r)).widgetDropped((DropTargetWidgetContainer) null, var12, 98);
            }
            SpriteState.field_w = null;
          }
          if (var7 != 0 &&
            DiskArchiveRequest.field_I != 0) {
            this.blur(-31);
          }
          GameAssetState.field_k = EquipmentInstance.field_f;
          RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
          return param0;
        }
        if (DiskArchiveRequest.field_I != 0 &&
          this.pointerPressed(false, AccountFormLabels.field_c, param2, param1, DiskArchiveRequest.field_I, this, StartupMeshRenderer.field_c)) {
          param0 = false;
          if (var7 == 0) {
          }
        }
        if (EquipmentInstance.field_f != 0) {
          GameAssetState.field_k = EquipmentInstance.field_f;
          RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
          return param0;
        }
        if (0 == GameAssetState.field_k) {
          GameAssetState.field_k = EquipmentInstance.field_f;
          RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
          return param0;
        }
        this.pointerReleased(79, DisplayMode.field_j, param2, param1, MouseWheelInput.field_b, this);
        var11 = SpriteState.field_w;
        if (var11 != null) {
          if (var11.field_r instanceof WidgetDropListener) {
            ((WidgetDropListener) (var11.field_r)).widgetDropped((DropTargetWidgetContainer) null, var11, 98);
          }
          SpriteState.field_w = null;
        }
        if (var7 != 0 &&
          var5 != 0 &&
          DiskArchiveRequest.field_I != 0) {
          this.blur(-31);
        }
        GameAssetState.field_k = EquipmentInstance.field_f;
        RandomAccessCacheFile.updateTooltipState((byte) 16, this.getTooltipText(105));
        return param0;
    }

    void setBounds(int param0, byte param1, int param2, int param3, int param4) {
        this.width = param2;
        if (param1 <= 45) {
          return;
        }
        this.x = param3;
        this.y = param0;
        this.height = param4;
    }

    void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        int var5_int = 0;
        int stackIn_4_0 = 0;
        int stackIn_5_1 = 0;
        boolean stackIn_10_1 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param3 < 25) {
            return;
          }
          var5_int = this.containsPointer(param2, param1, false, MouseWheelInput.field_b, DisplayMode.field_j) ? 1 : 0;
          stackIn_4_0 = var5_int;
          if (this.field_s) {
            stackIn_5_1 = 0;
          } else {
            stackIn_5_1 = 1;
          }
          if (stackIn_4_0 == stackIn_5_1) {
            stackIn_10_1 = (var5_int != 0);
            this.field_s = stackIn_10_1;
            if (this.field_r != null &&
              this.field_r instanceof WidgetHoverListener) {
              ((WidgetHoverListener) (this.field_r)).onWidgetHoverChanged(true, var5_int != 0, this);
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("gl.B(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    void pointerReleased(int param0, int param1, int param2, int param3, int param4, UiWidget param5) {
        try {
          this.field_j = 0;
          if (param0 < 36) {
            this.isFocused(18);
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "gl.HA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    int getMaximumRenderLayer(byte param0) {
        if (param0 < 23) {
          UiWidget.resetStaticState(false);
          return 0;
        }
        return 0;
    }

    final boolean processKeyInput(int param0, char param1, byte param2) {
        int var4 = 0;
        int var5 = 0;
        int var4Lifetime1;
        int var5Lifetime1;
        if (this.isFocused(-115)) {
          if (this.handleKey(param1, this, 30, param0)) {
            return true;
          }
          var4 = -56 % ((param2 + 62) / 48);
          var5 = param0;
          if (var5 == 80) {
            return this.takeFocus((byte) 98, this);
          }
          return false;
        }
        var4Lifetime1 = -56 % ((param2 + 62) / 48);
        var5Lifetime1 = param0;
        if (var5Lifetime1 == 80) {
          return this.takeFocus((byte) 98, this);
        }
        return false;
    }

    public final String toString() {
        return this.appendDebugTree(34, new StringBuilder(), 0, new Hashtable()).toString();
    }

    final void refreshLayout(int param0) {
        if (param0 == 0) {
          this.setBounds(this.y, (byte) 92, this.width, this.x, this.height);
          return;
        }
        this.field_j = -18;
        this.setBounds(this.y, (byte) 92, this.width, this.x, this.height);
    }

    final void appendDebugProperties(Hashtable param0, int param1, byte param2, StringBuilder param3) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        StringBuilder discarded$5 = null;
        StringBuilder discarded$6 = null;
        StringBuilder discarded$7 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = Terraphoenix.field_V;
        try {
          discarded$0 = param3.append(this.getClass().getName()).append("[0x").append(Integer.toHexString(this.hashCode())).append("] @").append(this.x).append(",").append(this.y).append(" ").append(this.width).append("x").append(this.height);
          if (null != this.text) {
            discarded$1 = param3.append(" text=\"").append(this.text).append('"');
          }
          if (this.field_s) {
            discarded$2 = param3.append(" mouseover");
          }
          if (this.isFocused(-118)) {
            discarded$3 = param3.append(" focused");
          }
          if (param2 != 27) {
            this.setBounds(15, (byte) 16, 121, -54, 36);
          }
          if (this.listener != null) {
            discarded$4 = param3.append(" renderer=");
            if (!(this.listener instanceof UiWidget)) {
              discarded$5 = param3.append(this.listener);
              if (var6 != 0) {
                param3 = this.appendDebugTree(34, param3, 1 + param1, param0);
              }
            } else {
              param3 = this.appendDebugTree(34, param3, 1 + param1, param0);
            }
          }
          if (null != this.field_r) {
            discarded$6 = param3.append(" listener=");
            if (!(this.field_r instanceof UiWidget)) {
              discarded$7 = param3.append(this.field_r);
              if (var6 != 0) {
                param3 = this.appendDebugTree(34, param3, param1 + 1, param0);
              }
            } else {
              param3 = this.appendDebugTree(34, param3, param1 + 1, param0);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_27_0 = var5;
          stackIn_27_1 = new StringBuilder().append("gl.QB(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    final void drawAllLayers(byte param0, int param1, int param2) {
        int var4;
        int var5_int;
        String var5;
        int var6;
        var6 = Terraphoenix.field_V;
        if (param0 <= -18) {
          var4 = this.getMaximumRenderLayer((byte) 107);
          var5_int = 0;
          while (var4 >= var5_int) {
            this.drawWidget(param1, -116, var5_int, param2);
            var5_int++;
            if (var6 == 0) {
              continue;
            }
            break;
          }
        } else {
          field_m = -77;
          var4 = this.getMaximumRenderLayer((byte) 107);
          var5_int = 0;
          while (var4 >= var5_int) {
            this.drawWidget(param1, -116, var5_int, param2);
            var5_int++;
            if (var6 == 0) {
              continue;
            }
            break;
          }
        }
        var5 = AlternateNumericNameCredentials.getVisibleTooltipText(19290);
        if (var5 == null) {
          return;
        }
        FrameTimer.field_c.drawTooltip(EquipmentCategoryLabels.field_b, var5, CheckboxWidgetRenderer.field_m, 4473924);
    }

    final static void advanceToAccountLoginStage(byte param0) {
        if (ContactListEntry.field_Jb == 10) {
          SavedAccountLogin.openSavedAccountLogin(8468);
          ContactListEntry.field_Jb = 11;
        } else {
          if (!TextNameCredentials.isServerSelectionBypassed((byte) -108)) {
            SavedAccountLogin.openSavedAccountLogin(8468);
            ContactListEntry.field_Jb = 11;
          }
        }
        SoundCache.field_f = true;
        if (param0 > 107) {
          return;
        }
        UiWidget.advanceToAccountLoginStage((byte) -35);
    }

    final boolean containsPointer(int param0, int param1, boolean param2, int param3, int param4) {
        boolean stackIn_18_0 = false;
        String var7;
        if (param2) {
          var7 = (String) null;
          UiWidget.createAccountTextValidation((String) null, -102);
          if (param0 + this.x > param4) {
            return false;
          }
          if (param1 + this.y > param3) {
            return false;
          }
          if (param4 >= this.x + (param0 + this.width)) {
            return false;
          }
          if (param3 >= param1 + this.y + this.height) {
            return false;
          }
          return true;
        }
        if (param0 + this.x > param4) {
          return false;
        }
        if (param1 + this.y > param3) {
          return false;
        }
        stackIn_18_0 = (param4 < this.x + (param0 + this.width)) && (param3 < param1 + this.y + this.height);
        return stackIn_18_0;
    }

    boolean handleWheel(UiWidget param0, int param1, int param2, int param3, int param4, int param5, byte param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param6 > 6) {
            return false;
          }
          this.processKeyInput(-57, '�', (byte) 35);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("gl.DB(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    protected UiWidget() {
        this.field_y = 0;
        this.field_v = 0;
    }

    UiWidget(String param0, WidgetActionListener param1, WidgetEventListener param2) {
        TextWidgetRenderer var4 = null;
        this.field_y = 0;
        this.field_v = 0;
        try {
          this.text = param0;
          this.field_r = param2;
          this.listener = param1;
          if (this.listener instanceof TextWidgetRenderer) {
            var4 = (TextWidgetRenderer) ((Object) this.listener);
            this.width = var4.getPreferredWidth(this, (byte) 102);
            this.height = var4.getPreferredHeight(this, (byte) 116);
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "gl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    UiWidget(int param0, int param1, int param2, int param3, WidgetActionListener param4, WidgetEventListener param5) {
        this.field_y = 0;
        this.field_v = 0;
        try {
          this.height = param3;
          this.x = param0;
          this.field_r = param5;
          this.width = param2;
          this.listener = param4;
          this.y = param1;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "gl.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = 0;
        field_h = "and activate autofire mode";
        field_i = "Difficulty: Easy";
        field_m = 20;
        field_t = "Saving the game will overwrite your previously saved game.";
    }
}
