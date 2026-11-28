/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class UiWidget extends IntrusiveNode {
    String field_q;
    TextLayout field_l;
    int field_i;
    int field_u;
    static EmailValidationError field_t;
    WidgetRenderer field_j;
    int field_v;
    int field_m;
    int field_r;
    WidgetEventListener field_n;
    static Boolean field_p;
    static String field_s;
    boolean field_g;
    int field_o;
    int field_k;
    String field_h;

    void setBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_k = param2;
        this.field_r = param3;
        this.field_i = param4;
        this.field_m = param0;
        if (param1 != 80) {
          this.field_r = -53;
        }
    }

    void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        int var5_int = 0;
        boolean stackIn_4_1 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          var5_int = this.containsPointer(DialogMessagePane.field_C, 0, param2, param1, StripedProgressWidget.field_y) ? 1 : 0;
          if (var5_int != (this.field_g ? 1 : 0)) {
            stackIn_4_1 = (var5_int != 0);
            this.field_g = stackIn_4_1;
            if (null != this.field_n &&
              this.field_n instanceof WidgetHoverListener) {
              ((WidgetHoverListener) (this.field_n)).onWidgetHoverChanged(-124, var5_int != 0, this);
            }
          }
          if (param0 != -1) {
            this.field_g = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("lk.P(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    StringBuilder appendDebugTree(int param0, boolean param1, Hashtable param2, StringBuilder param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_4_0 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(param2, param3, (byte) 14, param0)) {
            this.appendDebugProperties(param0, param3, param2, 32362);
          }
          if (param1) {
            stackIn_6_0 = (StringBuilder) (param3);
            return stackIn_6_0;
          }
          stackIn_4_0 = (StringBuilder) null;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("lk.HA(").append(param0).append(',').append(param1).append(',');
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
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    int getMaximumRenderLayer(int param0) {
        if (param0 != 0) {
          this.field_k = -2;
          return 0;
        }
        return 0;
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        if (param0 == 0) {
          if (this.field_j == null) {
            if (param2 < 33) {
              this.field_l = (TextLayout) null;
              return;
            }
            return;
          }
          this.field_j.paintWidget(param1, this, (byte) -127, true, param3);
        }
        if (param2 >= 33) {
          return;
        }
        this.field_l = (TextLayout) null;
    }

    final void appendDebugProperties(int param0, StringBuilder param1, Hashtable param2, int param3) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        StringBuilder discarded$5 = null;
        StringBuilder discarded$6 = null;
        StringBuilder discarded$7 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = Bounce.field_N;
        try {
          discarded$0 = param1.append(this.getClass().getName()).append("[0x").append(Integer.toHexString(this.hashCode())).append("] @").append(this.field_r).append(",").append(this.field_i).append(" ").append(this.field_k).append("x").append(this.field_m);
          if (this.field_h != null) {
            discarded$1 = param1.append(" text=\"").append(this.field_h).append('"');
          }
          if (this.field_g) {
            discarded$2 = param1.append(" mouseover");
          }
          if (this.isFocused(param3 - 32361)) {
            discarded$3 = param1.append(" focused");
          }
          if (param3 != 32362) {
            this.containsPointer(-89, 94, 115, -98, -13);
          }
          if (this.field_j != null) {
            discarded$4 = param1.append(" renderer=");
            if (this.field_j instanceof UiWidget) {
              param1 = this.appendDebugTree(1 + param0, true, param2, param1);
              if (var6 != 0) {
                discarded$5 = param1.append(this.field_j);
              }
            } else {
              discarded$5 = param1.append(this.field_j);
            }
          }
          if (null != this.field_n) {
            discarded$6 = param1.append(" listener=");
            if (this.field_n instanceof UiWidget) {
              param1 = this.appendDebugTree(1 + param0, true, param2, param1);
              if (var6 == 0) {
                return;
              }
            }
            discarded$7 = param1.append(this.field_n);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("lk.OB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param3).append(')').toString());
        }
    }

    UiWidget(String param0, WidgetEventListener param1) {
        this(param0, SpriteGeometry.field_m.field_c, param1);
    }

    void pointerReleased(int param0, int param1, UiWidget param2, int param3, int param4, int param5) {
        try {
          if (param4 != 34) {
            this.field_q = (String) null;
          }
          this.field_u = 0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "lk.MA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    String getTooltipText(int param0) {
        if (param0 == 0) {
          return !this.field_g ? null : this.field_q;
        }
        this.isFocused(15);
        return !this.field_g ? null : this.field_q;
    }

    boolean pointerPressed(int param0, UiWidget param1, int param2, int param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 != 28455) {
            this.isFocused(-128);
          }
          if (!this.containsPointer(param3, 0, param6, param2, param5)) {
            return false;
          }
          this.field_u = param0;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_8_0 = var8;
          stackIn_8_1 = new StringBuilder().append("lk.IA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final boolean processPointerInput(int param0, boolean param1, boolean param2, int param3) {
        int var5;
        int var7;
        DraggableWidgetContainer var8;
        DraggableWidgetContainer var9;
        DraggableWidgetContainer var10;
        DraggableWidgetContainer var11;
        var7 = Bounce.field_N;
        this.updatePointer(-1, param0, param3, this);
        var5 = this.isFocused(1) ? 1 : 0;
        if (!param2) {
          if (var5 != 0 &&
            SectorCacheStore.field_e != 0) {
            this.blur((byte) 114);
            if (var7 != 0) {
              if (0 != LobbyReconnectController.field_a) {
                this.handleWheel(param0, StripedProgressWidget.field_y, LobbyReconnectController.field_a, DialogMessagePane.field_C, param3, this, true);
              }
              if (SectorCacheStore.field_e != 0) {
                if (!this.pointerPressed(SectorCacheStore.field_e, this, param0, AppletClientReference.field_a, 28455, ClientStartupResources.field_a, param3)) {
                  this.blur((byte) 114);
                }
                param2 = false;
              }
              if (0 == RasterStateSnapshot.field_m &&
                0 != MarkerSliderWidget.field_B) {
                this.pointerReleased(StripedProgressWidget.field_y, param0, this, param3, 34, DialogMessagePane.field_C);
                var8 = NameSuggestionsPanel.field_A;
                if (var8 != null) {
                  if (var8.field_n instanceof WidgetDropListener) {
                    ((WidgetDropListener) (var8.field_n)).widgetDropped(var8, (byte) 109, (DropTargetWidgetContainer) null);
                  }
                  NameSuggestionsPanel.field_A = null;
                }
              }
            }
          }
        } else {
          if (0 != LobbyReconnectController.field_a) {
            if (var5 == 0) {
              if (SectorCacheStore.field_e != 0 &&
                this.pointerPressed(SectorCacheStore.field_e, this, param0, AppletClientReference.field_a, 28455, ClientStartupResources.field_a, param3)) {
                param2 = false;
              }
              if (0 != RasterStateSnapshot.field_m) {
                MarkerSliderWidget.field_B = RasterStateSnapshot.field_m;
                if (!param1) {
                  return false;
                }
                ResourceArchive.updateTooltipState(73, this.getTooltipText(0));
                return param2;
              }
              if (0 == MarkerSliderWidget.field_B) {
                MarkerSliderWidget.field_B = RasterStateSnapshot.field_m;
                if (!param1) {
                  return false;
                }
                ResourceArchive.updateTooltipState(73, this.getTooltipText(0));
                return param2;
              }
              this.pointerReleased(StripedProgressWidget.field_y, param0, this, param3, 34, DialogMessagePane.field_C);
              var9 = NameSuggestionsPanel.field_A;
              if (var9 != null) {
                if (var9.field_n instanceof WidgetDropListener) {
                  ((WidgetDropListener) (var9.field_n)).widgetDropped(var9, (byte) 109, (DropTargetWidgetContainer) null);
                }
                NameSuggestionsPanel.field_A = null;
              }
              MarkerSliderWidget.field_B = RasterStateSnapshot.field_m;
              if (!param1) {
                return false;
              }
              ResourceArchive.updateTooltipState(73, this.getTooltipText(0));
              return param2;
            }
            this.handleWheel(param0, StripedProgressWidget.field_y, LobbyReconnectController.field_a, DialogMessagePane.field_C, param3, this, true);
          }
          if (SectorCacheStore.field_e != 0) {
            if (this.pointerPressed(SectorCacheStore.field_e, this, param0, AppletClientReference.field_a, 28455, ClientStartupResources.field_a, param3)) {
              param2 = false;
            } else {
              if (var5 != 0) {
                this.blur((byte) 114);
                if (var7 != 0) {
                  param2 = false;
                  if (0 == RasterStateSnapshot.field_m &&
                    0 != MarkerSliderWidget.field_B) {
                    this.pointerReleased(StripedProgressWidget.field_y, param0, this, param3, 34, DialogMessagePane.field_C);
                    var10 = NameSuggestionsPanel.field_A;
                    if (var10 != null) {
                      if (var10.field_n instanceof WidgetDropListener) {
                        ((WidgetDropListener) (var10.field_n)).widgetDropped(var10, (byte) 109, (DropTargetWidgetContainer) null);
                      }
                      NameSuggestionsPanel.field_A = null;
                    }
                    MarkerSliderWidget.field_B = RasterStateSnapshot.field_m;
                    if (!param1) {
                      return false;
                    }
                    ResourceArchive.updateTooltipState(73, this.getTooltipText(0));
                    return param2;
                  }
                  MarkerSliderWidget.field_B = RasterStateSnapshot.field_m;
                  if (!param1) {
                    return false;
                  }
                  ResourceArchive.updateTooltipState(73, this.getTooltipText(0));
                  return param2;
                }
              }
            }
          }
          if (0 == RasterStateSnapshot.field_m &&
            0 != MarkerSliderWidget.field_B) {
            this.pointerReleased(StripedProgressWidget.field_y, param0, this, param3, 34, DialogMessagePane.field_C);
            var11 = NameSuggestionsPanel.field_A;
            if (var11 != null) {
              if (var11.field_n instanceof WidgetDropListener) {
                ((WidgetDropListener) (var11.field_n)).widgetDropped(var11, (byte) 109, (DropTargetWidgetContainer) null);
              }
              NameSuggestionsPanel.field_A = null;
            }
            MarkerSliderWidget.field_B = RasterStateSnapshot.field_m;
            if (!param1) {
              return false;
            }
            ResourceArchive.updateTooltipState(73, this.getTooltipText(0));
            return param2;
          }
        }
        MarkerSliderWidget.field_B = RasterStateSnapshot.field_m;
        if (!param1) {
          return false;
        }
        ResourceArchive.updateTooltipState(73, this.getTooltipText(0));
        return param2;
    }

    final boolean processKeyInput(byte param0, int param1, char param2) {
        int var4 = 0;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        if (!this.isFocused(1)) {
          if (param0 > -72) {
            this.processKeyInput((byte) -98, -66, '￺');
            var4 = param1;
            if (80 != var4) {
              return false;
            }
            return this.takeFocus(this, false);
          }
          var4Lifetime3 = param1;
          if (80 != var4Lifetime3) {
            return false;
          }
          return this.takeFocus(this, false);
        }
        if (this.handleKey(this, param2, param1, -14565)) {
          return true;
        }
        if (param0 > -72) {
          this.processKeyInput((byte) -98, -66, '￺');
          var4Lifetime1 = param1;
          if (80 != var4Lifetime1) {
            return false;
          }
          return this.takeFocus(this, false);
        }
        var4Lifetime2 = param1;
        if (80 != var4Lifetime2) {
          return false;
        }
        return this.takeFocus(this, false);
    }

    final void refreshLayout(int param0) {
        this.setBounds(this.field_m, param0 - 11133, this.field_k, this.field_r, this.field_i);
        if (param0 != 11213) {
          this.appendDebugTree(69, false, (Hashtable) null, (StringBuilder) null);
        }
    }

    final void drawAllLayers(int param0, int param1, int param2) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        String var7 = null;
        String var8 = null;
        String var9 = null;
        String var10 = null;
        String var11 = null;
        var6 = Bounce.field_N;
        var4 = this.getMaximumRenderLayer(0);
        var5 = 0;
        while (true) {
          if (var4 < var5) {
            if (param2 <= -28) {
              var11 = AppletNavigation.getTimedChatNotice(-1);
              if (var11 != null) {
                SpriteGeometry.field_m.drawTooltip(AsyncAssetDownload.field_b, var11, ContentTransitionDialog.field_Z, true);
              }
              return;
            }
            this.appendDebugProperties(88, (StringBuilder) null, (Hashtable) null, -53);
            var10 = AppletNavigation.getTimedChatNotice(-1);
            if (var10 != null) {
              SpriteGeometry.field_m.drawTooltip(AsyncAssetDownload.field_b, var10, ContentTransitionDialog.field_Z, true);
            }
            return;
          }
          this.drawWidget(var5, param0, 85, param1);
          var5++;
          if (var6 != 0) {
            var7 = AppletNavigation.getTimedChatNotice(-1);
            if (var7 != null) {
              SpriteGeometry.field_m.drawTooltip(AsyncAssetDownload.field_b, var7, ContentTransitionDialog.field_Z, true);
            }
            return;
          }
        }
    }

    boolean isFocused(int param0) {
        if (param0 != 1) {
          this.blur((byte) -37);
          return false;
        }
        return false;
    }

    final boolean beginDebugTreeEntry(Hashtable param0, StringBuilder param1, byte param2, int param3) {
        StringBuilder discarded$1 = null;
        RuntimeException var5 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 14) {
            this.appendDebugTree(-119, false, (Hashtable) null, (StringBuilder) null);
          }
          if (!param0.containsKey(this)) {
            param0.put(this, this);
            return true;
          }
          discarded$1 = param1.append("<circular [0x").append(Integer.toHexString(this.hashCode())).append("]>");
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("lk.PB(");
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
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_s = null;
        int var1 = 30 / ((param0 + 5) / 58);
        field_t = null;
        field_p = null;
    }

    boolean takeFocus(UiWidget param0, boolean param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            this.drawAllLayers(8, 111, 24);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("lk.PA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    boolean handleWheel(int param0, int param1, int param2, int param3, int param4, UiWidget param5, boolean param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param6) {
            UiWidget.clearDeclaredStaticReferences((byte) -10);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("lk.GB(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param6).append(')').toString());
        }
    }

    public final String toString() {
        return this.appendDebugTree(0, true, new Hashtable(), new StringBuilder()).toString();
    }

    final boolean containsPointer(int param0, int param1, int param2, int param3, int param4) {
        if (param1 != 0) {
          return false;
        }
        if (param0 < this.field_r + param3) {
          return false;
        }
        if (param2 + this.field_i > param4) {
          return false;
        }
        if (param0 >= param3 + this.field_r + this.field_k) {
          return false;
        }
        if (param4 < this.field_m + param2 + this.field_i) {
          return true;
        }
        return false;
    }

    boolean handleKey(UiWidget param0, char param1, int param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 == -14565) {
            return false;
          }
          this.field_n = (WidgetEventListener) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("lk.E(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    void blur(byte param0) {
        if (param0 < 80) {
          this.field_j = (WidgetRenderer) null;
        }
    }

    protected UiWidget() {
        this.field_v = 0;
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
        this.field_v = 0;
        this.field_o = 0;
        try {
          this.field_h = param0;
          this.field_n = param2;
          this.field_j = param1;
          if (this.field_j instanceof TextWidgetRenderer) {
            var4 = (TextWidgetRenderer) ((Object) this.field_j);
            this.field_k = var4.getPreferredWidth(-79925823, this);
            this.field_m = var4.getPreferredHeight(this, 1);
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
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    UiWidget(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5) {
        this.field_v = 0;
        this.field_o = 0;
        try {
          this.field_k = param2;
          this.field_j = param4;
          this.field_r = param0;
          this.field_m = param3;
          this.field_n = param5;
          this.field_i = param1;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "lk.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_t = new EmailValidationError();
        field_s = "Password is valid";
    }
}
