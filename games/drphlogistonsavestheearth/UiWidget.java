/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class UiWidget extends IntrusiveNode {
    TextLayout field_s;
    int field_t;
    int field_y;
    int field_k;
    String field_v;
    int field_m;
    static int field_i;
    WidgetEventListener field_u;
    int field_w;
    static String field_x;
    int field_o;
    int field_q;
    static int[] field_r;
    WidgetRenderer field_l;
    String field_p;
    static SecondaryNodeHashTable field_j;
    static IndexedSprite[] field_h;
    boolean field_n;

    final boolean beginDebugTreeEntry(Hashtable param0, StringBuilder param1, int param2, int param3) {
        StringBuilder discarded$1 = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = -8 % ((param3 + 11) / 48);
          if (!param0.containsKey(this)) {
            param0.put(this, this);
            return true;
          }
          discarded$1 = param1.append("<circular [0x").append(Integer.toHexString(this.hashCode())).append("]>");
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("vg.QB(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    boolean handleKey(int param0, char param1, UiWidget param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 > 63) {
            return false;
          }
          this.isFocused(false);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("vg.BA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(')').toString());
        }
    }

    boolean handleWheel(int param0, int param1, byte param2, int param3, UiWidget param4, int param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 >= 43) {
            return false;
          }
          this.field_u = (WidgetEventListener) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("vg.AB(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final void drawAllLayers(int param0, int param1, int param2) {
        int var4;
        int var5_int;
        String var5;
        int var6;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var4 = this.getMaximumRenderLayer(3);
        var5_int = param1;
        while (var4 >= var5_int) {
          this.drawWidget(param0, var5_int, (byte) -21, param2);
          var5_int++;
          if (var6 == 0) {
            continue;
          }
          break;
        }
        var5 = InteractiveWidget.getVisibleTooltipText(~param1);
        if (var5 == null) {
          return;
        }
        MutableModelMesh.field_Q.drawTooltip(DraggableWidgetContainer.field_Q, var5, -126, GuestSessionSupport.field_e);
    }

    void setBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_o = param2;
        this.field_w = param4;
        this.field_k = param1;
        this.field_m = param0;
        if (param3 != 16535) {
          UiWidget var7 = (UiWidget) null;
          this.pointerReleased(125, -80, 21, (UiWidget) null, -78, false);
          return;
        }
    }

    final static void clearMeshFaceBucketCounts(byte param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param0 != 103) {
            field_x = (String) null;
          }
          var5 = ConnectionTimingSupport.field_w;
          var1 = var5;
          var2 = 0;
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            if (var4 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1_ref), "vg.OB(" + param0 + ')');
        }
    }

    boolean takeFocus(boolean param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            return false;
          }
          this.field_v = (String) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("vg.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static EmailValidationError rejectNumericDomainSuffix(byte param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Object stackIn_9_0 = null;
        EmailValidationError stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param0 >= -97) {
            field_x = (String) null;
          }
          var2_int = param1.length();
          var3 = 0;
          while (var3 < var2_int) {
            var4 = param1.charAt(var3);
            if (48 > var4) {
              return null;
            }
            if (var4 > 57) {
              stackIn_9_0 = null;
              return (EmailValidationError) (stackIn_9_0);
            }
            var3++;
            if (var5 == 0) {
              continue;
            }
            break;
          }
          stackIn_12_0 = LabeledWidgetContainer.field_H;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("vg.IB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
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
        DraggableWidgetContainer var15;
        DraggableWidgetContainer var16;
        DraggableWidgetContainer var17;
        DraggableWidgetContainer var6Lifetime1;
        DraggableWidgetContainer var6Lifetime2;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        this.updatePointer(this, param0, param1, (byte) -128);
        var5 = this.isFocused(true) ? 1 : 0;
        if (!param2) {
          if (var5 != 0 &&
            LevelArchiveSupport.field_f != 0) {
            this.blur((byte) 61);
          }
          ClientPacketSupport.field_a = LoginPacketMethod.field_a;
          AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
          return param2;
        }
        if (ProgressMessageDialog.field_sb == 0) {
          if (0 == LevelArchiveSupport.field_f) {
            if (LoginPacketMethod.field_a == 0 &&
              ClientPacketSupport.field_a != 0) {
              this.pointerReleased(param0, param1, ClientPreferencesSupport.field_g, this, ParticleTrail.field_c, false);
              var8 = GuestSessionSupport.field_b;
              if (var8 != null) {
                if (var8.field_u instanceof WidgetDropListener) {
                  ((WidgetDropListener) (var8.field_u)).widgetDropped((byte) 70, var8, (DropTargetWidgetContainer) null);
                }
                GuestSessionSupport.field_b = null;
              }
              if (var7 != 0 &&
                var5 != 0 &&
                LevelArchiveSupport.field_f != 0) {
                this.blur((byte) 61);
              }
            }
            ClientPacketSupport.field_a = LoginPacketMethod.field_a;
            AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
            return param2;
          }
          regionExit1: {
            if (this.pointerPressed(RegistrationAgreementPane.field_R, this, LevelArchiveSupport.field_f, (byte) 115, FullscreenStatusDialog.field_gb, param0, param1)) {
              param2 = false;
              if (var7 == 0) {
                break regionExit1;
              }
            }
            if (var5 != 0) {
              this.blur((byte) 117);
              if (LoginPacketMethod.field_a == 0 &&
                ClientPacketSupport.field_a != 0) {
                this.pointerReleased(param0, param1, ClientPreferencesSupport.field_g, this, ParticleTrail.field_c, false);
                var9 = GuestSessionSupport.field_b;
                if (var9 != null) {
                  if (var9.field_u instanceof WidgetDropListener) {
                    ((WidgetDropListener) (var9.field_u)).widgetDropped((byte) 70, var9, (DropTargetWidgetContainer) null);
                  }
                  GuestSessionSupport.field_b = null;
                }
                if (var7 != 0 &&
                  LevelArchiveSupport.field_f != 0) {
                  this.blur((byte) 61);
                }
              }
              ClientPacketSupport.field_a = LoginPacketMethod.field_a;
              AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
              return param2;
            }
          }
          if (LoginPacketMethod.field_a != 0) {
            ClientPacketSupport.field_a = LoginPacketMethod.field_a;
            AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
            return param2;
          }
          if (ClientPacketSupport.field_a == 0) {
            ClientPacketSupport.field_a = LoginPacketMethod.field_a;
            AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
            return param2;
          }
          this.pointerReleased(param0, param1, ClientPreferencesSupport.field_g, this, ParticleTrail.field_c, false);
          var10 = GuestSessionSupport.field_b;
          if (var10 != null) {
            if (var10.field_u instanceof WidgetDropListener) {
              ((WidgetDropListener) (var10.field_u)).widgetDropped((byte) 70, var10, (DropTargetWidgetContainer) null);
            }
            GuestSessionSupport.field_b = null;
          }
          if (var7 != 0 &&
            var5 != 0 &&
            LevelArchiveSupport.field_f != 0) {
            this.blur((byte) 61);
          }
          ClientPacketSupport.field_a = LoginPacketMethod.field_a;
          AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
          return param2;
        }
        if (var5 != 0) {
          this.handleWheel(ParticleTrail.field_c, ClientPreferencesSupport.field_g, (byte) 89, ProgressMessageDialog.field_sb, this, param1, param0);
          if (0 == LevelArchiveSupport.field_f) {
            if (LoginPacketMethod.field_a == 0 &&
              ClientPacketSupport.field_a != 0) {
              this.pointerReleased(param0, param1, ClientPreferencesSupport.field_g, this, ParticleTrail.field_c, false);
              var15 = GuestSessionSupport.field_b;
              var6 = var15;
              if (var15 != null) {
                if (var15.field_u instanceof WidgetDropListener) {
                  ((WidgetDropListener) (var15.field_u)).widgetDropped((byte) 70, var15, (DropTargetWidgetContainer) null);
                }
                GuestSessionSupport.field_b = null;
              }
              if (var7 != 0 &&
                LevelArchiveSupport.field_f != 0) {
                this.blur((byte) 61);
              }
            }
            ClientPacketSupport.field_a = LoginPacketMethod.field_a;
            AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
            return param2;
          }
          regionExit2: {
            if (this.pointerPressed(RegistrationAgreementPane.field_R, this, LevelArchiveSupport.field_f, (byte) 115, FullscreenStatusDialog.field_gb, param0, param1)) {
              param2 = false;
              if (var7 == 0) {
                break regionExit2;
              }
            }
            this.blur((byte) 117);
            if (LoginPacketMethod.field_a == 0 &&
              ClientPacketSupport.field_a != 0) {
              this.pointerReleased(param0, param1, ClientPreferencesSupport.field_g, this, ParticleTrail.field_c, false);
              var16 = GuestSessionSupport.field_b;
              var6Lifetime1 = var16;
              if (var16 != null) {
                if (var16.field_u instanceof WidgetDropListener) {
                  ((WidgetDropListener) (var16.field_u)).widgetDropped((byte) 70, var16, (DropTargetWidgetContainer) null);
                }
                GuestSessionSupport.field_b = null;
              }
              if (var7 != 0 &&
                LevelArchiveSupport.field_f != 0) {
                this.blur((byte) 61);
              }
            }
            ClientPacketSupport.field_a = LoginPacketMethod.field_a;
            AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
            return param2;
          }
          if (LoginPacketMethod.field_a != 0) {
            ClientPacketSupport.field_a = LoginPacketMethod.field_a;
            AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
            return param2;
          }
          if (ClientPacketSupport.field_a == 0) {
            ClientPacketSupport.field_a = LoginPacketMethod.field_a;
            AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
            return param2;
          }
          this.pointerReleased(param0, param1, ClientPreferencesSupport.field_g, this, ParticleTrail.field_c, false);
          var17 = GuestSessionSupport.field_b;
          var6Lifetime2 = var17;
          if (var17 != null) {
            if (var17.field_u instanceof WidgetDropListener) {
              ((WidgetDropListener) (var17.field_u)).widgetDropped((byte) 70, var17, (DropTargetWidgetContainer) null);
            }
            GuestSessionSupport.field_b = null;
          }
          if (var7 != 0 &&
            LevelArchiveSupport.field_f != 0) {
            this.blur((byte) 61);
          }
          ClientPacketSupport.field_a = LoginPacketMethod.field_a;
          AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
          return param2;
        }
        if (0 == LevelArchiveSupport.field_f) {
          if (LoginPacketMethod.field_a == 0 &&
            ClientPacketSupport.field_a != 0) {
            this.pointerReleased(param0, param1, ClientPreferencesSupport.field_g, this, ParticleTrail.field_c, false);
            var11 = GuestSessionSupport.field_b;
            if (var11 != null) {
              if (var11.field_u instanceof WidgetDropListener) {
                ((WidgetDropListener) (var11.field_u)).widgetDropped((byte) 70, var11, (DropTargetWidgetContainer) null);
              }
              GuestSessionSupport.field_b = null;
            }
            if (var7 != 0 &&
              var5 != 0 &&
              LevelArchiveSupport.field_f != 0) {
              this.blur((byte) 61);
            }
          }
          ClientPacketSupport.field_a = LoginPacketMethod.field_a;
          AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
          return param2;
        }
        if (this.pointerPressed(RegistrationAgreementPane.field_R, this, LevelArchiveSupport.field_f, (byte) 115, FullscreenStatusDialog.field_gb, param0, param1)) {
          param2 = false;
          if (var7 == 0) {
            if (LoginPacketMethod.field_a != 0) {
              ClientPacketSupport.field_a = LoginPacketMethod.field_a;
              AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
              return param2;
            }
            if (ClientPacketSupport.field_a == 0) {
              ClientPacketSupport.field_a = LoginPacketMethod.field_a;
              AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
              return param2;
            }
            this.pointerReleased(param0, param1, ClientPreferencesSupport.field_g, this, ParticleTrail.field_c, false);
            var14 = GuestSessionSupport.field_b;
            if (var14 != null) {
              if (var14.field_u instanceof WidgetDropListener) {
                ((WidgetDropListener) (var14.field_u)).widgetDropped((byte) 70, var14, (DropTargetWidgetContainer) null);
              }
              GuestSessionSupport.field_b = null;
            }
            if (var7 != 0 &&
              var5 != 0 &&
              LevelArchiveSupport.field_f != 0) {
              this.blur((byte) 61);
            }
            ClientPacketSupport.field_a = LoginPacketMethod.field_a;
            AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
            return param2;
          }
        }
        if (LoginPacketMethod.field_a != 0) {
          ClientPacketSupport.field_a = LoginPacketMethod.field_a;
          AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
          return param2;
        }
        if (ClientPacketSupport.field_a == 0) {
          ClientPacketSupport.field_a = LoginPacketMethod.field_a;
          AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
          return param2;
        }
        this.pointerReleased(param0, param1, ClientPreferencesSupport.field_g, this, ParticleTrail.field_c, false);
        var12 = GuestSessionSupport.field_b;
        if (var12 != null) {
          if (var12.field_u instanceof WidgetDropListener) {
            ((WidgetDropListener) (var12.field_u)).widgetDropped((byte) 70, var12, (DropTargetWidgetContainer) null);
          }
          GuestSessionSupport.field_b = null;
        }
        if (var7 != 0 &&
          var5 != 0 &&
          LevelArchiveSupport.field_f != 0) {
          this.blur((byte) 61);
        }
        ClientPacketSupport.field_a = LoginPacketMethod.field_a;
        AgeValidator.updateTooltipState(this.getTooltipText(param3 ^ -125), param3 ^ param3);
        return param2;
    }

    final boolean containsPointer(int param0, int param1, boolean param2, int param3, int param4) {
        if (param2) {
          return true;
        }
        if (param1 + this.field_o > param3) {
          return false;
        }
        if (param4 < param0 + this.field_m) {
          return false;
        }
        if (param3 >= this.field_o + param1 + this.field_w) {
          return false;
        }
        if (this.field_k + this.field_m + param0 > param4) {
          return true;
        }
        return false;
    }

    boolean pointerPressed(int param0, UiWidget param1, int param2, byte param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.containsPointer(param6, param5, false, param4, param0)) {
            this.field_y = param2;
          }
          if (param3 >= 113) {
            return false;
          }
          this.field_k = -92;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_8_0 = var8;
          stackIn_8_1 = new StringBuilder().append("vg.JA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final boolean processKeyInput(int param0, char param1, int param2) {
        int var4 = 0;
        int var4Lifetime1;
        if (!this.isFocused(true)) {
          if (param2 <= 31) {
            return false;
          }
          var4 = param0;
          if (var4 != 80) {
            return false;
          }
          return this.takeFocus(false, this);
        }
        if (this.handleKey(param0, param1, this, 84)) {
          return true;
        }
        if (param2 <= 31) {
          return false;
        }
        var4Lifetime1 = param0;
        if (var4Lifetime1 != 80) {
          return false;
        }
        return this.takeFocus(false, this);
    }

    final static HighscoreSubmissionRequest queueAndSendScoreSubmission(boolean param0, int param1, int param2, int param3, int param4, int param5, int param6, int[] param7, int param8) {
        HighscoreSubmissionRequest var9 = null;
        RuntimeException var9_ref = null;
        HighscoreSubmissionRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            field_j = (SecondaryNodeHashTable) null;
          }
          var9 = new HighscoreSubmissionRequest(param8, param5, param2, param6, param1, param4, param7);
          LevelProjectile.field_h.addLast(var9, 255);
          DirectByteStorage.writeHighscoreSubmissionPacket(param3, var9, -121);
          stackIn_3_0 = var9;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9_ref = decompiledCaughtException;
          stackIn_6_0 = var9_ref;
          stackIn_6_1 = new StringBuilder().append("vg.KB(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param8).append(')').toString());
        }
    }

    UiWidget(String param0, WidgetEventListener param1) {
        this(param0, MutableModelMesh.field_Q.field_i, param1);
    }

    final void refreshLayout(byte param0) {
        this.setBounds(this.field_m, this.field_k, this.field_o, 16535, this.field_w);
        if (param0 <= 11) {
          this.getTooltipText(37);
          return;
        }
    }

    void pointerReleased(int param0, int param1, int param2, UiWidget param3, int param4, boolean param5) {
        try {
          this.field_y = 0;
          if (param5) {
            this.field_q = 115;
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "vg.D(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    String getTooltipText(int param0) {
        if (param0 >= -39) {
          return (String) null;
        }
        return !this.field_n ? null : this.field_v;
    }

    final static void queueReadyReflectionCheckReplies(byte param0) {
        int fieldTemp$0 = 0;
        int stackIn_5_0 = 0;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var1 = WhirlpoolHasher.field_p;
          if (param0 <= 45) {
            return;
          }
          stackIn_5_0 = 99;
          while (ParticleTrail.hasReadyReflectionCheck(stackIn_5_0)) {
            var1.writeCipheredByte(8, -18392);
            fieldTemp$0 = var1.position + 1;
            var1.position = var1.position + 1;
            var2 = fieldTemp$0;
            CheckboxWidget.writeReflectionCheckResults((byte) -95, var1);
            WhirlpoolHasher.field_p.backpatchByteLength(-var2 + var1.position, (byte) 87);
            if (var3 != 0) {
              return;
            }
            stackIn_5_0 = 99;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1_ref), "vg.JB(" + param0 + ')');
        }
    }

    void drawWidget(int param0, int param1, byte param2, int param3) {
        StringBuilder var6 = null;
        StringBuilder var6Lifetime1;
        if (param1 == 0) {
          if (this.field_l == null) {
            if (param2 != -21) {
              var6 = (StringBuilder) null;
              this.appendDebugTree(15, (Hashtable) null, (StringBuilder) null, 118);
              return;
            }
            return;
          }
          this.field_l.paintWidget(true, 117, this, param3, param0);
        }
        if (param2 != -21) {
          var6Lifetime1 = (StringBuilder) null;
          this.appendDebugTree(15, (Hashtable) null, (StringBuilder) null, 118);
          return;
        }
    }

    final void appendDebugProperties(StringBuilder param0, byte param1, int param2, Hashtable param3) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        StringBuilder discarded$3 = null;
        StringBuilder discarded$4 = null;
        StringBuilder discarded$5 = null;
        StringBuilder discarded$6 = null;
        StringBuilder discarded$7 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        UiWidget var7 = null;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          discarded$0 = param0.append(this.getClass().getName()).append("[0x").append(Integer.toHexString(this.hashCode())).append("] @").append(this.field_o).append(",").append(this.field_m).append(" ").append(this.field_w).append("x").append(this.field_k);
          if (this.field_p != null) {
            discarded$1 = param0.append(" text=\"").append(this.field_p).append('"');
          }
          if (this.field_n) {
            discarded$2 = param0.append(" mouseover");
          }
          if (this.isFocused(true)) {
            discarded$3 = param0.append(" focused");
          }
          if (this.field_l != null) {
            discarded$4 = param0.append(" renderer=");
            if (!(this.field_l instanceof UiWidget)) {
              discarded$5 = param0.append(this.field_l);
              if (var6 != 0) {
                param0 = this.appendDebugTree(param2 + 1, param3, param0, -10612);
              }
            } else {
              param0 = this.appendDebugTree(param2 + 1, param3, param0, -10612);
            }
          }
          if (null != this.field_u) {
            discarded$6 = param0.append(" listener=");
            if (this.field_u instanceof UiWidget) {
              param0 = this.appendDebugTree(1 + param2, param3, param0, -10612);
              if (var6 != 0) {
                discarded$7 = param0.append(this.field_u);
              }
            } else {
              discarded$7 = param0.append(this.field_u);
            }
          }
          if (param1 != 89) {
            var7 = (UiWidget) null;
            this.pointerReleased(45, 110, 39, (UiWidget) null, 34, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_24_0 = var5;
          stackIn_24_1 = new StringBuilder().append("vg.LB(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    boolean isFocused(boolean param0) {
        if (!param0) {
          this.field_k = -58;
          return false;
        }
        return false;
    }

    public final String toString() {
        return this.appendDebugTree(0, new Hashtable(), new StringBuilder(), -10612).toString();
    }

    StringBuilder appendDebugTree(int param0, Hashtable param1, StringBuilder param2, int param3) {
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
          if (this.beginDebugTreeEntry(param1, param2, param0, param3 + 10725)) {
            this.appendDebugProperties(param2, (byte) 89, param0, param1);
          }
          if (param3 == -10612) {
            stackIn_6_0 = (StringBuilder) (param2);
            return stackIn_6_0;
          }
          stackIn_4_0 = (StringBuilder) null;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("vg.WA(").append(param0).append(',');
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
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(')').toString());
        }
    }

    void updatePointer(UiWidget param0, int param1, int param2, byte param3) {
        int var5_int = 0;
        String var6 = null;
        int stackIn_5_0 = 0;
        int stackIn_8_1 = 0;
        boolean stackIn_13_1 = false;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          var5_int = this.containsPointer(param2, param1, false, ParticleTrail.field_c, ClientPreferencesSupport.field_g) ? 1 : 0;
          if (param3 > -127) {
            var6 = (String) null;
            UiWidget.rejectNumericDomainSuffix((byte) -123, (String) null);
          }
          stackIn_5_0 = (this.field_n) ? 0 : 1;
          if (var5_int != 0) {
            stackIn_8_1 = 0;
          } else {
            stackIn_8_1 = 1;
          }
          if (stackIn_5_0 != stackIn_8_1) {
            stackIn_13_1 = (var5_int != 0);
            this.field_n = stackIn_13_1;
            if (this.field_u != null &&
              this.field_u instanceof WidgetHoverListener) {
              ((WidgetHoverListener) (this.field_u)).onWidgetHoverChanged(this, var5_int != 0, (byte) -117);
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_19_0 = var5;
          stackIn_19_1 = new StringBuilder().append("vg.I(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    int getMaximumRenderLayer(int param0) {
        if (param0 != 3) {
          this.field_v = (String) null;
          return 0;
        }
        return 0;
    }

    final static void loadStartupLogoMeshes(ResourceArchive param0, boolean param1) {
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        MutableModelMesh var5 = null;
        int[] var6 = null;
        int var7 = 0;
        BitPacketBuffer var8 = null;
        BitPacketBuffer var9 = null;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param1) {
            return;
          }
          var8 = new BitPacketBuffer(param0.getFileByName("logo.fo3d", "", 24874));
          var9 = var8;
          var3 = var9.readUnsignedByte(31760);
          var9.beginBitAccess((byte) 65);
          MaskedTextFieldPainter.field_B = FrameTimer.readStartupMeshMaterials(103, var9);
          FullscreenFocusCanvas.field_b = new int[var3][];
          GouraudRasterizer.field_c = new MutableModelMesh[var3];
          var4 = 0;
          do {
            if (var3 <= var4) {
              var9.endBitAccess(-124);
              break;
            }
            GouraudRasterizer.field_c[var4] = MarkerSliderWidget.readPackedTriangleMesh(var8, (byte) 105);
            var4++;
          } while (var7 == 0);
          var4 = 0;
          while (var4 < var3) {
            var5 = GouraudRasterizer.field_c[var4];
            var5.scaleVertices(6, 6, 6, (byte) -65, 1);
            var5.computeMeshBoundsIfNeeded(32767);
            var6 = new int[]{var5.field_I + var5.field_s >> 1, var5.field_N + var5.field_d >> 1, var5.field_j + var5.field_C >> 1};
            FullscreenFocusCanvas.field_b[var4] = var6;
            var5.translateVertices(-var6[0], -var6[2], 0, -var6[1]);
            var4++;
            if (var7 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("vg.MB(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_j = null;
        field_r = null;
        field_x = null;
        field_h = null;
        int var1 = 10 % ((param0 + 2) / 56);
    }

    protected UiWidget() {
        this.field_t = 0;
        this.field_q = 0;
    }

    void blur(byte param0) {
        int var2 = -54 % ((-10 - param0) / 51);
    }

    UiWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        TextWidgetRenderer var4 = null;
        this.field_t = 0;
        this.field_q = 0;
        try {
          this.field_u = param2;
          this.field_p = param0;
          this.field_l = param1;
          if (this.field_l instanceof TextWidgetRenderer) {
            var4 = (TextWidgetRenderer) ((Object) this.field_l);
            this.field_w = var4.getPreferredWidth((byte) 48, this);
            this.field_k = var4.getPreferredHeight(170, this);
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "vg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    UiWidget(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5) {
        this.field_t = 0;
        this.field_q = 0;
        try {
          this.field_w = param2;
          this.field_m = param1;
          this.field_o = param0;
          this.field_u = param5;
          this.field_l = param4;
          this.field_k = param3;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "vg.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_x = "This password is part of your Player Name, and would be easy to guess";
        field_r = new int[]{3, 2, 3, 3, 3, 0, -1, 0, -1, -1, -1, 8, -1, 5, 5, 5, 5, 8, 8, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, -1, -1, 2, 3, 3, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 3, 0, 0, 0, 0, 0, 0};
    }
}
