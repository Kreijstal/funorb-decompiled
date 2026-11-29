/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatefulWidgetStyle extends DefaultTextWidgetRenderer {
    private WidgetAppearance field_v;
    static DefaultTextWidgetRenderer field_y;
    static PrimaryNodeDeque field_w;
    static FieldValidationStatus field_x;
    private WidgetAppearance[] field_B;
    static String field_u;
    static String field_z;

    public final void paintWidget(byte param0, int param1, boolean param2, UiWidget param3, int param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        WidgetAppearance var7 = null;
        WidgetAppearance var9 = null;
        InteractiveWidget var10 = null;
        WidgetAppearance var11 = null;
        WidgetAppearance var12 = null;
        WidgetAppearance var13 = null;
        WidgetAppearance var14 = null;
        try {
          if (!(param3 instanceof InteractiveWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param3);
          }
          var10 = (InteractiveWidget) (stackIn_3_0);
          TunnelMesh.pushAndIntersectRasterClip(param1 + param3.field_q, param3.field_F + (param1 + param3.field_q), param4 - (-param3.field_m - param3.field_z), param4 + param3.field_m, 14907);
          if (var10 != null) {
            param2 = param2 & var10.field_L;
          }
          var7 = this.field_B[0];
          this.field_v.resetAppearance(2585);
          var7.applyAppearanceOverrides(param4, this.field_v, param1, 2147483647, param3, this);
          if (param0 >= -97) {
            this.field_B = (WidgetAppearance[]) null;
          }
          if (var10 != null) {
            if (var10.field_O) {
              var11 = this.field_B[1];
              if (var11 != null) {
                var11.applyAppearanceOverrides(param4, this.field_v, param1, 2147483647, param3, this);
              }
            }
            if (var10.field_w) {
              var12 = this.field_B[3];
              if (var10.field_o != 0 &&
                var12 != null) {
                var12.applyAppearanceOverrides(param4, this.field_v, param1, 2147483647, param3, this);
              } else {
                var9 = this.field_B[2];
                if (var9 != null) {
                  var9.applyAppearanceOverrides(param4, this.field_v, param1, 2147483647, param3, this);
                }
              }
            }
          }
          if (param3.isFocused((byte) -125)) {
            var13 = this.field_B[5];
            if (var13 != null) {
              var13.applyAppearanceOverrides(param4, this.field_v, param1, 2147483647, param3, this);
            }
          }
          if (!param2) {
            var14 = this.field_B[4];
            if (var14 != null) {
              var14.applyAppearanceOverrides(param4, this.field_v, param1, 2147483647, param3, this);
            }
          }
          this.field_v.drawWidgetAppearance(param1, param4, param3, (byte) 100, this);
          StripedProgressWidget.popSpriteRasterTarget(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_34_0 = var6;
          stackIn_34_1 = new StringBuilder().append("qh.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param4).append(')').toString());
        }
    }

    final static GameMenuDialog createDisplayOptionsMenu(boolean param0, byte param1) {
        GameMenuOption var9 = null;
        GameMenuOption dupTemp$0 = null;
        GameMenuOption var5 = null;
        GameMenuOption var6 = null;
        GameMenuOption dupTemp$1 = null;
        GameMenuOption dupTemp$2 = null;
        GameMenuOption var11 = null;
        int var7 = Confined.field_J ? 1 : 0;
        RememberedLoginMethod.field_d = ProjectedSpriteSupport.field_c ? 1 : 0;
        GameMenuDialog var8 = new GameMenuDialog(7);
        GameMenuDialog var10 = var8;
        var10.field_b = 277;
        var10.field_s = 70;
        var10.field_c = 50;
        var10.field_k = 500;
        int var3 = 20 + var10.field_c + var10.field_b;
        if (!CachedArchiveSource.isGuestSessionActive(true)) {
          var10.addOption((byte) -83, new GameMenuOption(18, IntArrayReadRequest.field_s, WidgetAppearance.field_a));
          var10.addOption((byte) -84, new GameMenuOption(18, ProxyAuthenticationRequiredException.field_a, WidgetAppearance.field_a));
          var8.addOption((byte) -103, new GameMenuOption(19, DialogFrameAndHudResources.field_e[0], WidgetAppearance.field_a));
          var8.addOption((byte) -90, new GameMenuOption(19, DialogFrameAndHudResources.field_e[1], WidgetAppearance.field_a));
          var8.addOption((byte) -123, new GameMenuOption(19, DialogFrameAndHudResources.field_e[2], WidgetAppearance.field_a));
          var8.field_h[1].field_f = 200;
          var9 = var8.field_h[0];
          GameMenuOption var4 = var9;
          var9.field_f = 200;
          var8.field_h[0].field_j = -(var8.field_h[0].field_f / 2) + 200;
          dupTemp$0 = var8.field_h[1];
          dupTemp$0.field_b = var3;
          var8.field_h[0].field_b = var3;
          var8.field_h[1].field_j = -(var8.field_h[1].field_f / 2) + 440;
          var3 += 40;
          var5 = var8.field_h[2];
          var8.field_h[4].field_f = 145;
          var6 = var8.field_h[3];
          var6.field_f = 145;
          var5.field_f = 145;
          var8.field_h[2].field_j = 160 - var8.field_h[2].field_f / 2;
          var8.field_h[3].field_j = 320 - var8.field_h[3].field_f / 2;
          var8.field_h[4].field_j = -(var8.field_h[4].field_f / 2) + 480;
          dupTemp$1 = var8.field_h[4];
          dupTemp$1.field_b = var3;
          dupTemp$2 = var8.field_h[3];
          dupTemp$2.field_b = var3;
          var8.field_h[2].field_b = var3;
        } else {
          var11 = new GameMenuOption(16, ValidationStatusIcon.field_Q, WidgetAppearance.field_a);
          var11.field_b = var3;
          var11.field_j = -(var11.field_f / 2) + 320;
          var10.addOption((byte) -53, var11);
        }
        var3 += 40;
        GameMenuOption var12 = new GameMenuOption(14, ArchiveTimeoutAndEffectSupport.field_b, WidgetAppearance.field_a);
        var12.field_b = var3;
        if (param1 < 102) {
          return (GameMenuDialog) null;
        }
        var12.field_j = 320 - var12.field_f / 2;
        var10.addOption((byte) -60, var12);
        if (CachedArchiveSource.isGuestSessionActive(true)) {
          var10.initializeSelection(param0, 26206, 0);
        } else {
          var10.initializeSelection(param0, 26206, 2 + WingPod.field_W);
        }
        return var10;
    }

    public static void clearStaticReferences(int param0) {
        field_w = null;
        if (param0 <= 103) {
          field_x = (FieldValidationStatus) null;
        }
        field_u = null;
        field_z = null;
        field_x = null;
        field_y = null;
    }

    final void setSharedContentSprite(int param0, RgbSprite param1) {
        int var5 = 0;
        WidgetAppearance[] var3 = null;
        int var4 = 0;
        WidgetAppearance var6 = null;
        int var7 = 0;
        WidgetAppearance[] var8 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var7 = Confined.field_J ? 1 : 0;
        try {
          var4 = -100 % ((param0 - 1) / 59);
          var8 = this.field_B;
          var3 = var8;
          for (var5 = 0; var8.length > var5; var5++) {
            var6 = var8[var5];
            if (var6 != null) {
              var6.field_d = param1;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("qh.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void setSharedFrameSprites(byte param0, RgbSprite[] param1) {
        int var5 = 0;
        WidgetAppearance[] var3 = null;
        int var4 = 0;
        WidgetAppearance var6 = null;
        int var7 = 0;
        WidgetAppearance[] var8 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var7 = Confined.field_J ? 1 : 0;
        try {
          var8 = this.field_B;
          var3 = var8;
          var4 = -37 / ((param0 - 45) / 52);
          for (var5 = 0; var5 < var8.length; var5++) {
            var6 = var8[var5];
            if (var6 != null) {
              var6.field_g = param1;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("qh.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public StatefulWidgetStyle() {
        this.field_B = new WidgetAppearance[6];
        this.field_v = new WidgetAppearance();
        WidgetAppearance dupTemp$0 = new WidgetAppearance();
        this.field_B[0] = dupTemp$0;
        WidgetAppearance var1 = dupTemp$0;
        var1.resetAppearance(2585);
    }

    final static void exitFullscreenCanvas(int param0) {
        if (DialogFrameAndHudResources.field_d == null) {
          return;
        }
        if (param0 != 4) {
          StatefulWidgetStyle.clearStaticReferences(89);
        }
        CheckboxWidget.detachCanvasInputListeners(DialogFrameAndHudResources.field_d, param0 + 65);
        DialogFrameAndHudResources.field_d.exitFullscreen(-94, AccountDialogState.field_d);
        DialogFrameAndHudResources.field_d = null;
        if (null != BytePayloadWriteRequest.field_m) {
          BytePayloadWriteRequest.field_m.restoreWindowedSize((byte) -127);
        }
        AccountFormAndClientSupport.field_b.requestFocus();
    }

    private final void copyStateStylesTo(int param0, StatefulWidgetStyle param1, boolean param2) {
        int var4_int = 0;
        WidgetAppearance dupTemp$0 = null;
        WidgetAppearance stackIn_11_0 = null;
        boolean stackIn_11_1 = false;
        WidgetAppearance stackIn_12_2 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        WidgetAppearance var5 = null;
        WidgetAppearance var6 = null;
        int var7 = 0;
        WidgetAppearance var6Lifetime1;
        WidgetAppearance var6Lifetime2;
        var7 = Confined.field_J ? 1 : 0;
        try {
          super.copyStyleTo(false, param1);
          if (param0 != -29066) {
            StatefulWidgetStyle.clearStaticReferences(-13);
          }
          if (param2) {
            for (var4_int = 0; 6 > var4_int; var4_int++) {
              var5 = this.field_B[var4_int];
              var6 = var5;
              var6Lifetime1 = var5;
              if (var5 != null) {
                var6Lifetime2 = param1.field_B[var4_int];
                stackIn_11_0 = var5;
                stackIn_11_1 = false;
                if (var6Lifetime2 != null) {
                  stackIn_12_2 = var6Lifetime2;
                } else {
                  dupTemp$0 = new WidgetAppearance();
                  param1.field_B[var4_int] = dupTemp$0;
                  stackIn_12_2 = dupTemp$0;
                }
                ((WidgetAppearance) (Object) stackIn_11_0).copyAppearanceTo(stackIn_11_1, stackIn_12_2);
              } else {
                param1.field_B[var4_int] = null;
              }
            }
            return;
          }
          ArrayBlockSupport.copyObjectRange(this.field_B, 0, param1.field_B, 0, 6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("qh.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
        }
    }

    final WidgetAppearance createStateAppearance(int param0, int param1) {
        if (param1 > -34) {
          StatefulWidgetStyle.createDisplayOptionsMenu(true, (byte) 21);
        }
        WidgetAppearance dupTemp$0 = new WidgetAppearance();
        this.field_B[param0] = dupTemp$0;
        return dupTemp$0;
    }

    StatefulWidgetStyle(StatefulWidgetStyle param0, boolean param1) {
        this();
        try {
          param0.copyStateStylesTo(-29066, this, param1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "qh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void setStateFrameSprites(byte param0, RgbSprite[] param1, int param2) {
        int var4_int = 0;
        int var4_intLifetime1;
        try {
          var4_int = param2;
          if (null == this.field_B[var4_int]) {
            this.field_B[var4_int] = new WidgetAppearance();
          }
          this.field_B[param2].field_g = param1;
          var4_intLifetime1 = -53 % ((2 - param0) / 55);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "qh.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_x = new FieldValidationStatus();
        field_z = "Congratulations. #You have done well.";
        field_u = "Unpacking music";
    }
}
