/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends WidgetContainer {
    private int field_I;
    static String field_D;
    static Asteroid[] field_G;
    private ModalDialogHost field_E;
    static String field_F;
    boolean field_J;
    static String field_H;

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(-param1 + FullscreenAndAccountMenuResources.field_f >> 1, -param2 + DialogLayoutAndTextState.field_e >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_J = false;
          this.field_I = 0;
          this.field_E = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "kf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    boolean snapDialogAnimation(byte param0) {
        if (param0 != 124) {
          field_H = (String) null;
          this.field_I = this.getTargetAlpha((byte) 11);
          if (this.field_I != 0) {
            return false;
          }
          if (!this.field_J) {
            return true;
          }
          return false;
        }
        this.field_I = this.getTargetAlpha((byte) 11);
        if (this.field_I != 0) {
          return false;
        }
        if (!this.field_J) {
          return true;
        }
        return false;
    }

    final static void pushIntersectedRasterClip(byte param0, int param1, int param2, int param3, int param4) {
        ByteArrayPoolSupport.pushRasterState((byte) 91);
        if (param0 == 97) {
          SoftwareRasterizer.intersectClip(param1, param2, param3, param4);
          return;
        }
        field_G = (Asteroid[]) null;
        SoftwareRasterizer.intersectClip(param1, param2, param3, param4);
    }

    final void setCenteredSize(int param0, int param1, int param2) {
        this.setBounds(param2, param0, FullscreenAndAccountMenuResources.field_f - param0 >> 1, 0, -param2 + DialogLayoutAndTextState.field_e >> 1);
        if (param1 != -2038584927) {
          String[] var5 = (String[]) null;
          ModalDialog.publishAccountNameSuggestions(-72, (String[]) null);
        }
    }

    abstract void drawDialogBackground(int param0, byte param1, int param2);

    boolean advanceDialogAnimation(int param0) {
        boolean stackIn_11_0 = false;
        boolean stackIn_20_0 = false;
        boolean stackIn_32_0 = false;
        boolean stackIn_38_0 = false;
        int var2;
        int var3;
        int var2Lifetime1;
        int var3Lifetime1;
        if (param0 != 1784) {
          ModalDialog.pushIntersectedRasterClip((byte) -47, 114, 13, 107, 118);
          var2 = this.getTargetAlpha((byte) -104);
          var3 = -this.field_I + var2;
          if (var3 > 0) {
            this.field_I = this.field_I + (8 + var3 - 1) / 8;
          }
          if (0 <= var3) {
            if (this.field_I != 0) {
              return false;
            }
            if (var2 != 0) {
              return false;
            }
            stackIn_11_0 = !(this.field_J);
            return stackIn_11_0;
          }
          this.field_I = this.field_I + (-16 + var3 + 1) / 16;
          if (this.field_I != 0) {
            return false;
          }
          if (var2 != 0) {
            return false;
          }
          stackIn_20_0 = !(this.field_J);
          return stackIn_20_0;
        }
        var2Lifetime1 = this.getTargetAlpha((byte) -104);
        var3Lifetime1 = -this.field_I + var2Lifetime1;
        if (var3Lifetime1 > 0) {
          this.field_I = this.field_I + (8 + var3Lifetime1 - 1) / 8;
        }
        if (0 <= var3Lifetime1) {
          stackIn_32_0 = (this.field_I == 0) && (var2Lifetime1 == 0) && (!this.field_J);
          return stackIn_32_0;
        }
        this.field_I = this.field_I + (-16 + var3Lifetime1 + 1) / 16;
        stackIn_38_0 = (this.field_I == 0) && (var2Lifetime1 == 0) && (!this.field_J);
        return stackIn_38_0;
    }

    final static void publishAccountNameSuggestions(int param0, String[] param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 1) {
            return;
          }
          if (RegistrationAndAchievementState.field_d != null) {
            RegistrationAndAchievementState.field_d.field_G.setNameSuggestions(20870, param1);
          }
          if (null == TextLabelFramePainter.field_d) {
            return;
          }
          TextLabelFramePainter.field_d.field_F.setNameSuggestions(20870, param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("kf.WB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    private final int getTargetAlpha(byte param0) {
        int var2 = 98 / ((-50 - param0) / 54);
        return !this.field_J ? 0 : this.field_E.getTopOpenDialog((byte) 109) == this ? 256 : 0;
    }

    final UiWidget getFocusedChild(byte param0) {
        UiWidget var2 = super.getFocusedChild(param0);
        if (var2 != null) {
          return var2;
        }
        return (UiWidget) (this);
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (this.field_I == 0) {
          return;
        }
        if (256 <= this.field_I) {
          if (param1 == 0) {
            this.drawDialogBackground(this.field_m + param2, (byte) 55, this.field_j + param0);
            super.drawWidget(param0, param1, param2, param3 ^ 0);
            return;
          }
          return;
        }
        if (InheritableWidgetStyle.field_x == null) {
          InheritableWidgetStyle.field_x = new Sprite(this.field_t, this.field_x);
          AgeValidator.pushRasterTargetForSprite(-100, InheritableWidgetStyle.field_x);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(param3, (byte) 94, 0);
          super.drawWidget(-this.field_j - param0, param1, -this.field_m - param2, 0);
          MidiPcmStream.popRasterState(4096);
          InheritableWidgetStyle.field_x.drawWithOpacity(this.field_m + param2, this.field_j + param0, this.field_I);
          return;
        }
        if (InheritableWidgetStyle.field_x.field_p < this.field_t) {
          InheritableWidgetStyle.field_x = new Sprite(this.field_t, this.field_x);
          AgeValidator.pushRasterTargetForSprite(-100, InheritableWidgetStyle.field_x);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(param3, (byte) 94, 0);
          super.drawWidget(-this.field_j - param0, param1, -this.field_m - param2, 0);
          MidiPcmStream.popRasterState(4096);
          InheritableWidgetStyle.field_x.drawWithOpacity(this.field_m + param2, this.field_j + param0, this.field_I);
          return;
        }
        if (InheritableWidgetStyle.field_x.field_t < this.field_x) {
          InheritableWidgetStyle.field_x = new Sprite(this.field_t, this.field_x);
          AgeValidator.pushRasterTargetForSprite(-100, InheritableWidgetStyle.field_x);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(param3, (byte) 94, 0);
          super.drawWidget(-this.field_j - param0, param1, -this.field_m - param2, 0);
          MidiPcmStream.popRasterState(4096);
          InheritableWidgetStyle.field_x.drawWithOpacity(this.field_m + param2, this.field_j + param0, this.field_I);
          return;
        }
        AgeValidator.pushRasterTargetForSprite(-100, InheritableWidgetStyle.field_x);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(param3, (byte) 94, 0);
        super.drawWidget(-this.field_j - param0, param1, -this.field_m - param2, 0);
        MidiPcmStream.popRasterState(4096);
        InheritableWidgetStyle.field_x.drawWithOpacity(this.field_m + param2, this.field_j + param0, this.field_I);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_G = null;
        field_F = null;
        if (param0 >= 16) {
          field_H = null;
          field_D = null;
          return;
        }
        field_D = (String) null;
        field_H = null;
        field_D = null;
    }

    static {
        field_H = "Username: ";
        field_F = "Return to game";
    }
}
