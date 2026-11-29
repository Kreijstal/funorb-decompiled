/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class UiWidget extends IntrusiveNode {
    int field_t;
    static ClientProtocolPhaseAndLevelState field_o;
    String field_z;
    WidgetEventListener field_n;
    int field_j;
    String field_i;
    TextLayout field_h;
    int field_k;
    boolean field_v;
    int field_q;
    int field_u;
    static int field_l;
    static String field_s;
    int field_m;
    WidgetRenderer field_w;
    static String field_p;
    static String field_y;
    int field_x;
    static java.awt.Image field_r;

    boolean handleWheel(int param0, UiWidget param1, int param2, int param3, int param4, int param5, byte param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param6 > 33) {
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("rc.LA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        int var5_int = 0;
        int stackIn_4_0 = 0;
        int stackIn_5_1 = 0;
        boolean stackIn_9_1 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          var5_int = this.containsPointer(BufferedSocket.field_m, PacketBuffer.field_j, param0, param2, param1 - 18970) ? 1 : 0;
          if (param1 != 18874) {
            return;
          }
          stackIn_4_0 = var5_int;
          if (this.field_v) {
            stackIn_5_1 = 0;
          } else {
            stackIn_5_1 = 1;
          }
          if (stackIn_4_0 == stackIn_5_1) {
            stackIn_9_1 = (var5_int != 0);
            this.field_v = stackIn_9_1;
            if (null != this.field_n) {
              if (!(this.field_n instanceof WidgetHoverListener)) {
                return;
              }
              ((WidgetHoverListener) (this.field_n)).onWidgetHoverChanged(this, (byte) -121, var5_int != 0);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("rc.JA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public static void clearWidgetSupportReferences(int param0) {
        field_y = null;
        field_r = null;
        if (param0 == -24922) {
          field_p = null;
          field_s = null;
          field_o = null;
          return;
        }
        UiWidget.outlineSpriteRegion(32, 42, -124, -105, (Sprite) null, -64, 78, (byte) 43);
        field_p = null;
        field_s = null;
        field_o = null;
    }

    final void appendDebugProperties(StringBuilder param0, int param1, Hashtable param2, int param3) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        StringBuilder discarded$5 = null;
        StringBuilder discarded$6 = null;
        StringBuilder discarded$7 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = SolKnight.field_L ? 1 : 0;
        try {
          discarded$0 = param0.append(this.getClass().getName()).append("[0x").append(Integer.toHexString(this.hashCode())).append("] @").append(this.field_m).append(",").append(this.field_j).append(" ").append(this.field_t).append("x").append(this.field_x);
          if (null != this.field_i) {
            discarded$1 = param0.append(" text=\"").append(this.field_i).append('"');
          }
          if (this.field_v) {
            discarded$2 = param0.append(" mouseover");
          }
          if (this.isFocused(true)) {
            discarded$3 = param0.append(" focused");
          }
          if (this.field_w != null) {
            discarded$4 = param0.append(" renderer=");
            if (!(this.field_w instanceof UiWidget)) {
              discarded$5 = param0.append(this.field_w);
              if (var6 != 0) {
                param0 = this.appendDebugTree(-100, param2, param0, 1 + param3);
              }
            } else {
              param0 = this.appendDebugTree(-100, param2, param0, 1 + param3);
            }
          }
          if (this.field_n != null) {
            discarded$6 = param0.append(" listener=");
            if (!(this.field_n instanceof UiWidget)) {
              discarded$7 = param0.append(this.field_n);
              if (var6 != 0) {
                param0 = this.appendDebugTree(-57, param2, param0, 1 + param3);
              }
            } else {
              param0 = this.appendDebugTree(-57, param2, param0, 1 + param3);
            }
          }
          var5_int = 10 / ((param1 + 43) / 58);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_25_0 = var5;
          stackIn_25_1 = new StringBuilder().append("rc.DB(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param3).append(')').toString());
        }
    }

    void pointerReleased(int param0, int param1, UiWidget param2, int param3, int param4, int param5) {
        try {
          this.field_u = param1;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "rc.O(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    boolean handleKey(char param0, byte param1, int param2, UiWidget param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = 75 / ((param1 - 31) / 56);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("rc.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final static boolean isValidDisplayNameCandidate(int param0, CharSequence param1) {
        RuntimeException var2 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 85) {
            UiWidget.isValidDisplayNameCandidate(-41, (CharSequence) null);
          }
          stackIn_3_0 = DialogPhaseAndAppletAudioState.hasValidDisplayNameCharacters(false, param1, (byte) -123);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("rc.AB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final String toString() {
        return this.appendDebugTree(-43, new Hashtable(), new StringBuilder(), 0).toString();
    }

    boolean isFocused(boolean param0) {
        if (!param0) {
          field_r = (java.awt.Image) null;
          return false;
        }
        return false;
    }

    boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -1463) {
            return false;
          }
          this.field_w = (WidgetRenderer) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("rc.MA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final boolean processKeyInput(int param0, char param1, byte param2) {
        int var4 = 0;
        int var4Lifetime1;
        if (!this.isFocused(true)) {
          var4 = param0;
          if (var4 != 80) {
            var4 = 2 / ((23 - param2) / 52);
            return false;
          }
          return this.takeFocus(-1463, this);
        }
        if (this.handleKey(param1, (byte) -25, param0, this)) {
          return true;
        }
        var4Lifetime1 = param0;
        if (var4Lifetime1 != 80) {
          var4Lifetime1 = 2 / ((23 - param2) / 52);
          return false;
        }
        return this.takeFocus(-1463, this);
    }

    final boolean processPointerInput(int param0, int param1, boolean param2, int param3) {
        int var5;
        DraggableWidgetContainer var6;
        int var7;
        DraggableWidgetContainer var8;
        DraggableWidgetContainer var9;
        DraggableWidgetContainer var10;
        DraggableWidgetContainer var11;
        DraggableWidgetContainer var12;
        DraggableWidgetContainer var14;
        DraggableWidgetContainer var23;
        DraggableWidgetContainer var24;
        int var5Lifetime1;
        var7 = SolKnight.field_L ? 1 : 0;
        if (param0 == -1) {
          this.updatePointer(param3, 18874, param1, this);
          var5 = this.isFocused(true) ? 1 : 0;
          if (!param2) {
            if (var5 == 0) {
              ArchiveSourceManager.field_j = LoginCredentialType.field_c;
              RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
              return param2;
            }
            if (0 == MusicPatchNode.field_F) {
              ArchiveSourceManager.field_j = LoginCredentialType.field_c;
              RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
              return param2;
            }
            this.blur(0);
            if (var7 == 0) {
              ArchiveSourceManager.field_j = LoginCredentialType.field_c;
              RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
              return param2;
            }
          }
          if (0 != AgeValidator.field_n &&
            var5 != 0) {
            this.handleWheel(param3, this, param1, PacketBuffer.field_j, AgeValidator.field_n, BufferedSocket.field_m, (byte) 96);
            if (MusicPatchNode.field_F != 0) {
              if (this.pointerPressed(MusicPatchNode.field_F, param3, false, SpriteState.field_o, StandardContentDialog.field_gb, param1, this)) {
                param2 = false;
                if (var7 != 0) {
                  this.blur(0);
                }
              } else {
                this.blur(0);
              }
            }
            if (LoginCredentialType.field_c != 0) {
              ArchiveSourceManager.field_j = LoginCredentialType.field_c;
              RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
              return param2;
            }
            if (ArchiveSourceManager.field_j == 0) {
              ArchiveSourceManager.field_j = LoginCredentialType.field_c;
              RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
              return param2;
            }
            this.pointerReleased(BufferedSocket.field_m, 0, this, param1, PacketBuffer.field_j, param3);
            var8 = TextLayout.field_a;
            if (var8 != null) {
              if (var8.field_n instanceof WidgetDropListener) {
                ((WidgetDropListener) (var8.field_n)).widgetDropped((DropTargetWidgetContainer) null, -7935, var8);
              }
              TextLayout.field_a = null;
            }
            ArchiveSourceManager.field_j = LoginCredentialType.field_c;
            RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
            return param2;
          }
          regionExit1: {
            if (MusicPatchNode.field_F != 0) {
              if (this.pointerPressed(MusicPatchNode.field_F, param3, false, SpriteState.field_o, StandardContentDialog.field_gb, param1, this)) {
                param2 = false;
                if (var7 == 0) {
                  break regionExit1;
                }
              }
              if (var5 != 0) {
                this.blur(0);
              }
              if (LoginCredentialType.field_c != 0) {
                ArchiveSourceManager.field_j = LoginCredentialType.field_c;
                RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
                return param2;
              }
              if (ArchiveSourceManager.field_j == 0) {
                ArchiveSourceManager.field_j = LoginCredentialType.field_c;
                RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
                return param2;
              }
              this.pointerReleased(BufferedSocket.field_m, 0, this, param1, PacketBuffer.field_j, param3);
              var9 = TextLayout.field_a;
              if (var9 != null) {
                if (!(var9.field_n instanceof WidgetDropListener)) {
                  TextLayout.field_a = null;
                } else {
                  ((WidgetDropListener) (var9.field_n)).widgetDropped((DropTargetWidgetContainer) null, -7935, var9);
                  TextLayout.field_a = null;
                }
              }
              ArchiveSourceManager.field_j = LoginCredentialType.field_c;
              RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
              return param2;
            }
          }
          if (LoginCredentialType.field_c != 0) {
            ArchiveSourceManager.field_j = LoginCredentialType.field_c;
            RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
            return param2;
          }
          if (ArchiveSourceManager.field_j == 0) {
            ArchiveSourceManager.field_j = LoginCredentialType.field_c;
            RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
            return param2;
          }
          this.pointerReleased(BufferedSocket.field_m, 0, this, param1, PacketBuffer.field_j, param3);
          var10 = TextLayout.field_a;
          if (var10 != null) {
            if (var10.field_n instanceof WidgetDropListener) {
              ((WidgetDropListener) (var10.field_n)).widgetDropped((DropTargetWidgetContainer) null, -7935, var10);
            }
            TextLayout.field_a = null;
          }
          ArchiveSourceManager.field_j = LoginCredentialType.field_c;
          RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
          return param2;
        }
        this.containsPointer(118, 41, -10, 127, -68);
        this.updatePointer(param3, 18874, param1, this);
        var5Lifetime1 = this.isFocused(true) ? 1 : 0;
        if (!param2) {
          if (var5Lifetime1 == 0) {
            ArchiveSourceManager.field_j = LoginCredentialType.field_c;
            RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
            return param2;
          }
          if (0 == MusicPatchNode.field_F) {
            ArchiveSourceManager.field_j = LoginCredentialType.field_c;
            RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
            return param2;
          }
          this.blur(0);
          if (var7 == 0) {
            ArchiveSourceManager.field_j = LoginCredentialType.field_c;
            RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
            return param2;
          }
        }
        if (0 == AgeValidator.field_n) {
          regionExit2: {
            if (MusicPatchNode.field_F != 0) {
              if (this.pointerPressed(MusicPatchNode.field_F, param3, false, SpriteState.field_o, StandardContentDialog.field_gb, param1, this)) {
                param2 = false;
                if (var7 == 0) {
                  break regionExit2;
                }
              }
              if (var5Lifetime1 != 0) {
                this.blur(0);
                if (LoginCredentialType.field_c != 0) {
                  ArchiveSourceManager.field_j = LoginCredentialType.field_c;
                  RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
                  return param2;
                }
                if (ArchiveSourceManager.field_j == 0) {
                  ArchiveSourceManager.field_j = LoginCredentialType.field_c;
                  RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
                  return param2;
                }
                this.pointerReleased(BufferedSocket.field_m, 0, this, param1, PacketBuffer.field_j, param3);
                var11 = TextLayout.field_a;
                if (var11 == null) {
                  ArchiveSourceManager.field_j = LoginCredentialType.field_c;
                  RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
                  return param2;
                }
                if (!(var11.field_n instanceof WidgetDropListener)) {
                  TextLayout.field_a = null;
                  ArchiveSourceManager.field_j = LoginCredentialType.field_c;
                  RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
                  return param2;
                }
                ((WidgetDropListener) (var11.field_n)).widgetDropped((DropTargetWidgetContainer) null, -7935, var11);
                TextLayout.field_a = null;
                ArchiveSourceManager.field_j = LoginCredentialType.field_c;
                RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
                return param2;
              }
            }
          }
          if (LoginCredentialType.field_c != 0) {
            ArchiveSourceManager.field_j = LoginCredentialType.field_c;
            RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
            return param2;
          }
          if (ArchiveSourceManager.field_j == 0) {
            ArchiveSourceManager.field_j = LoginCredentialType.field_c;
            RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
            return param2;
          }
          this.pointerReleased(BufferedSocket.field_m, 0, this, param1, PacketBuffer.field_j, param3);
          var12 = TextLayout.field_a;
          if (var12 != null) {
            if (var12.field_n instanceof WidgetDropListener) {
              ((WidgetDropListener) (var12.field_n)).widgetDropped((DropTargetWidgetContainer) null, -7935, var12);
            }
            TextLayout.field_a = null;
          }
          ArchiveSourceManager.field_j = LoginCredentialType.field_c;
          RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
          return param2;
        }
        if (var5Lifetime1 != 0) {
          this.handleWheel(param3, this, param1, PacketBuffer.field_j, AgeValidator.field_n, BufferedSocket.field_m, (byte) 96);
          if (MusicPatchNode.field_F != 0) {
            if (this.pointerPressed(MusicPatchNode.field_F, param3, false, SpriteState.field_o, StandardContentDialog.field_gb, param1, this)) {
              param2 = false;
              if (var7 != 0) {
                this.blur(0);
              }
            } else {
              this.blur(0);
            }
          }
          if (LoginCredentialType.field_c != 0) {
            ArchiveSourceManager.field_j = LoginCredentialType.field_c;
            RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
            return param2;
          }
          if (ArchiveSourceManager.field_j == 0) {
            ArchiveSourceManager.field_j = LoginCredentialType.field_c;
            RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
            return param2;
          }
          this.pointerReleased(BufferedSocket.field_m, 0, this, param1, PacketBuffer.field_j, param3);
          var14 = TextLayout.field_a;
          var6 = var14;
          if (var14 != null) {
            if (var14.field_n instanceof WidgetDropListener) {
              ((WidgetDropListener) (var14.field_n)).widgetDropped((DropTargetWidgetContainer) null, -7935, var14);
            }
            TextLayout.field_a = null;
          }
          ArchiveSourceManager.field_j = LoginCredentialType.field_c;
          RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
          return param2;
        }
        if (MusicPatchNode.field_F != 0 &&
          this.pointerPressed(MusicPatchNode.field_F, param3, false, SpriteState.field_o, StandardContentDialog.field_gb, param1, this)) {
          param2 = false;
          if (var7 == 0) {
          }
        }
        if (LoginCredentialType.field_c != 0) {
          ArchiveSourceManager.field_j = LoginCredentialType.field_c;
          RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
          return param2;
        }
        if (ArchiveSourceManager.field_j == 0) {
          ArchiveSourceManager.field_j = LoginCredentialType.field_c;
          RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
          return param2;
        }
        this.pointerReleased(BufferedSocket.field_m, 0, this, param1, PacketBuffer.field_j, param3);
        var24 = TextLayout.field_a;
        if (var24 != null) {
          if (var24.field_n instanceof WidgetDropListener) {
            ((WidgetDropListener) (var24.field_n)).widgetDropped((DropTargetWidgetContainer) null, -7935, var24);
          }
          TextLayout.field_a = null;
        }
        ArchiveSourceManager.field_j = LoginCredentialType.field_c;
        RasterBuffer.updateTooltipState(125, this.getTooltipText((byte) 78));
        return param2;
    }

    void blur(int param0) {
        if (param0 != 0) {
          this.getMaximumRenderLayer(36);
        }
    }

    boolean pointerPressed(int param0, int param1, boolean param2, int param3, int param4, int param5, UiWidget param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2) {
            return true;
          }
          if (!this.containsPointer(param4, param3, param1, param5, -113)) {
            return false;
          }
          this.field_u = param0;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_9_0 = var8;
          stackIn_9_1 = new StringBuilder().append("rc.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    void drawWidget(int param0, int param1, int param2, int param3) {
        if (param1 != 0) {
          if (param3 == 0) {
            return;
          }
          this.drawWidget(-1, 35, -37, -9);
          return;
        }
        if (null == this.field_w) {
          if (param3 == 0) {
            return;
          }
          this.drawWidget(-1, 35, -37, -9);
          return;
        }
        this.field_w.paintWidget((byte) 124, param0, true, param2, this);
        if (param3 == 0) {
          return;
        }
        this.drawWidget(-1, 35, -37, -9);
    }

    String getTooltipText(byte param0) {
        if (param0 <= 14) {
          this.field_i = (String) null;
          if (this.field_v) {
            return this.field_z;
          }
          return null;
        }
        if (this.field_v) {
          return this.field_z;
        }
        return null;
    }

    int getMaximumRenderLayer(int param0) {
        int var2 = -86 / ((param0 - 17) / 43);
        return 0;
    }

    final void drawAllLayers(int param0, int param1, int param2) {
        int var4;
        int var5_int;
        String var5;
        int var6;
        var6 = SolKnight.field_L ? 1 : 0;
        if (param0 != 19550) {
          return;
        }
        var4 = this.getMaximumRenderLayer(-73);
        var5_int = 0;
        while (var5_int <= var4) {
          this.drawWidget(param2, var5_int, param1, 0);
          var5_int++;
          if (var6 == 0) {
            continue;
          }
          break;
        }
        var5 = ArchiveNetworkClient.getVisibleTooltip(true);
        if (var5 != null) {
          IndexedSpriteState.field_f.drawTooltip(20, MenuSelectionAndLevelParameters.field_c, SpriteBackedWidgetStyle.field_a, var5);
        }
    }

    StringBuilder appendDebugTree(int param0, Hashtable param1, StringBuilder param2, int param3) {
        RuntimeException var5 = null;
        StringBuilder stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.beginDebugTreeEntry(param2, -1, param1, param3)) {
            this.appendDebugProperties(param2, -108, param1, param3);
          }
          if (param0 >= -41) {
            this.drawWidget(38, -79, 40, 69);
          }
          stackIn_6_0 = (StringBuilder) (param2);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("rc.GA(").append(param0).append(',');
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
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    void setBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_m = param2;
        this.field_j = param4;
        this.field_t = param1;
        if (param3 == 0) {
          this.field_x = param0;
          return;
        }
        UiWidget.clearWidgetSupportReferences(-46);
        this.field_x = param0;
    }

    final void refreshLayout(int param0) {
        this.setBounds(this.field_x, this.field_t, this.field_m, 0, this.field_j);
        if (param0 != 1) {
          this.handleKey('�', (byte) -59, 25, (UiWidget) null);
        }
    }

    final static void outlineSpriteRegion(int param0, int param1, int param2, int param3, Sprite param4, int param5, int param6, byte param7) {
        int stackIn_38_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int var14 = 0;
        int[] var15 = null;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        Sprite var21 = null;
        int[] var23 = null;
        int[] var24 = null;
        int stackIn_38_0Lifetime1;
        var19 = SolKnight.field_L ? 1 : 0;
        try {
          if (SoftwareRasterizer.field_b > param1) {
            param0 = param0 - (SoftwareRasterizer.field_b - param1);
            param1 = SoftwareRasterizer.field_b;
          }
          if (param5 < SoftwareRasterizer.field_l) {
            param2 = param2 - (-param5 + SoftwareRasterizer.field_l);
            param5 = SoftwareRasterizer.field_l;
          }
          if (SoftwareRasterizer.field_k < param1 + param0) {
            param0 = -param1 + SoftwareRasterizer.field_k;
          }
          if (param2 + param5 > SoftwareRasterizer.field_e) {
            param2 = -param5 + SoftwareRasterizer.field_e;
          }
          if (param0 > 0 &&
            0 < param2) {
            var21 = param4.copy();
            var24 = SoftwareRasterizer.field_f;
            var10 = SoftwareRasterizer.field_a;
            var11 = SoftwareRasterizer.field_d;
            var23 = new int[4];
            SoftwareRasterizer.saveClip(var23);
            param4.bindAsRenderTarget();
            SoftwareRasterizer.intersectClip(var23[0], var23[1], var23[2], var23[3]);
            var13 = param4.field_p * param5 + param1;
            var14 = -param0 + param4.field_p;
            var15 = var21.field_v;
            if (param7 != 21) {
              field_p = (String) null;
            }
            var16 = param5;
            while (param2 + param5 > var16) {
              if (var19 != 0) {
                return;
              }
              var17 = param1;
              while (param0 + param1 > var17) {
                var18 = var15[var13];
                stackIn_38_0 = var18;
                if (stackIn_38_0 != 0 && (var17 > 0 &&
                  var15[-1 + var13] == 0 ||
                  var16 > 0 &&
                  var15[var13 - param4.field_p] == 0 ||
                  var17 < -1 + param4.field_p &&
                  var15[1 + var13] == 0 ||
                  !(var16 >= param4.field_t - 1) &&
                  var15[param4.field_p + var13] == 0)) {
                  SoftwareRasterizer.fillCircle(var17, var16, param3, param6);
                }
                var13++;
                var17++;
              }
              stackIn_38_0Lifetime1 = var13 + var14;
              var13 = stackIn_38_0Lifetime1;
              var16++;
            }
            var21.draw(-param4.field_s, -param4.field_n);
            SoftwareRasterizer.setRasterBuffer(var24, var10, var11);
            SoftwareRasterizer.restoreClip(var23);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_43_0 = var8;
          stackIn_43_1 = new StringBuilder().append("rc.TA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    final boolean containsPointer(int param0, int param1, int param2, int param3, int param4) {
        if (param4 >= -52) {
          return true;
        }
        if (this.field_m + param2 > param1) {
          return false;
        }
        if (param0 < this.field_j + param3) {
          return false;
        }
        if (this.field_t + this.field_m + param2 <= param1) {
          return false;
        }
        if (param0 < this.field_x + (param3 + this.field_j)) {
          return true;
        }
        return false;
    }

    UiWidget(String param0, WidgetEventListener param1) {
        this(param0, IndexedSpriteState.field_f.field_a, param1);
    }

    final boolean beginDebugTreeEntry(StringBuilder param0, int param1, Hashtable param2, int param3) {
        StringBuilder discarded$1 = null;
        RuntimeException var5 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -1) {
            this.takeFocus(37, (UiWidget) null);
          }
          if (param2.containsKey(this)) {
            discarded$1 = param0.append("<circular [0x").append(Integer.toHexString(this.hashCode())).append("]>");
            return false;
          }
          param2.put(this, this);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("rc.VA(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    protected UiWidget() {
        this.field_k = 0;
        this.field_q = 0;
    }

    UiWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        TextWidgetRenderer var4 = null;
        this.field_k = 0;
        this.field_q = 0;
        try {
          this.field_w = param1;
          this.field_n = param2;
          this.field_i = param0;
          if (this.field_w instanceof TextWidgetRenderer) {
            var4 = (TextWidgetRenderer) ((Object) this.field_w);
            this.field_t = var4.getPreferredWidth(true, this);
            this.field_x = var4.getPreferredHeight(this, -125);
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "rc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    UiWidget(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5) {
        this.field_k = 0;
        this.field_q = 0;
        try {
          this.field_x = param3;
          this.field_n = param5;
          this.field_j = param1;
          this.field_m = param0;
          this.field_t = param2;
          this.field_w = param4;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "rc.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_s = "Next Level";
        field_o = new ClientProtocolPhaseAndLevelState();
        field_p = "Creating your account";
        field_y = "Email: ";
    }
}
