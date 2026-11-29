/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends DequeWidgetContainer {
    private ModalDialogHost field_L;
    static int[] field_N;
    static int field_J;
    static int field_M;
    boolean field_K;
    static String field_R;
    private int field_P;

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        if (this.field_P == 0) {
          return;
        }
        if (this.field_P >= 256) {
          if (param3 != 0) {
            return;
          }
          this.drawDialogBackground(103, this.field_i + param0, param1 + this.field_m);
          super.drawWidget(param0, param1, false, param3);
          return;
        }
        if (param2) {
          this.setCenteredSize(-50, 9, 119);
        }
        if (null == ConnectionAndVolumeSupport.field_a) {
          ConnectionAndVolumeSupport.field_a = new Sprite(this.field_p, this.field_l);
          FullscreenFocusCanvas.pushSpriteRasterTarget(-15, ConnectionAndVolumeSupport.field_a);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(103, 0, 0);
          super.drawWidget(-param0 - this.field_i, -this.field_m - param1, param2, param3);
          RasterStateAndInterfaceResources.popRasterState((byte) -9);
          ConnectionAndVolumeSupport.field_a.drawTransparentWithOpacity(param1 + this.field_m, this.field_i + param0, this.field_P);
          return;
        }
        if (this.field_p > ConnectionAndVolumeSupport.field_a.storedWidth) {
          ConnectionAndVolumeSupport.field_a = new Sprite(this.field_p, this.field_l);
          FullscreenFocusCanvas.pushSpriteRasterTarget(-15, ConnectionAndVolumeSupport.field_a);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(103, 0, 0);
          super.drawWidget(-param0 - this.field_i, -this.field_m - param1, param2, param3);
          RasterStateAndInterfaceResources.popRasterState((byte) -9);
          ConnectionAndVolumeSupport.field_a.drawTransparentWithOpacity(param1 + this.field_m, this.field_i + param0, this.field_P);
          return;
        }
        if (ConnectionAndVolumeSupport.field_a.storedHeight >= this.field_l) {
          FullscreenFocusCanvas.pushSpriteRasterTarget(-15, ConnectionAndVolumeSupport.field_a);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(103, 0, 0);
          super.drawWidget(-param0 - this.field_i, -this.field_m - param1, param2, param3);
          RasterStateAndInterfaceResources.popRasterState((byte) -9);
          ConnectionAndVolumeSupport.field_a.drawTransparentWithOpacity(param1 + this.field_m, this.field_i + param0, this.field_P);
          return;
        }
        ConnectionAndVolumeSupport.field_a = new Sprite(this.field_p, this.field_l);
        FullscreenFocusCanvas.pushSpriteRasterTarget(-15, ConnectionAndVolumeSupport.field_a);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(103, 0, 0);
        super.drawWidget(-param0 - this.field_i, -this.field_m - param1, param2, param3);
        RasterStateAndInterfaceResources.popRasterState((byte) -9);
        ConnectionAndVolumeSupport.field_a.drawTransparentWithOpacity(param1 + this.field_m, this.field_i + param0, this.field_P);
    }

    final void setCenteredSize(int param0, int param1, int param2) {
        if (param0 == 0) {
          this.setBounds((byte) 113, -param2 + TorChallenge.field_G >> 1, param1, param2, -param1 + NodeHashTableIterator.field_h >> 1);
          return;
        }
    }

    private final int getTargetAlpha(int param0) {
        if (param0 == 0) {
          return !this.field_K ? 0 : this == this.field_L.getTopOpenDialog((byte) 123) ? 256 : 0;
        }
        return 92;
    }

    final static void drawClippedTowerStrip(byte param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var7 = SocketConnector.field_l[param5][param2][1][0];
        int var8 = SocketConnector.field_l[param5][param2][1][1];
        SoftwareRasterizer.saveClip(HighscoreQuery.field_y);
        SoftwareRasterizer.intersectClip(var7, param6, var8, param4);
        AsyncUrlDownload.field_e[param1][param2].drawOpaque(var7, param6);
        if (param0 < 105) {
          ModalDialog.clearDeclaredStaticReferences(-8);
        } else {
          SoftwareRasterizer.restoreClip(HighscoreQuery.field_y);
          return;
        }
        SoftwareRasterizer.restoreClip(HighscoreQuery.field_y);
    }

    abstract void drawDialogBackground(int param0, int param1, int param2);

    public static void clearDeclaredStaticReferences(int param0) {
        field_N = null;
        field_R = null;
        if (param0 != 0) {
          field_R = (String) null;
        }
    }

    final UiComponent getFocusedChild(byte param0) {
        UiComponent var2 = super.getFocusedChild(param0);
        if (var2 != null) {
          return var2;
        }
        return (UiComponent) (this);
    }

    boolean snapDialogAnimation(int param0) {
        if (param0 < 83) {
          this.advanceDialogAnimation(-66);
          this.field_P = this.getTargetAlpha(0);
          if (this.field_P != 0) {
            return false;
          }
          if (!this.field_K) {
            return true;
          }
          return false;
        }
        this.field_P = this.getTargetAlpha(0);
        if (this.field_P != 0) {
          return false;
        }
        if (!this.field_K) {
          return true;
        }
        return false;
    }

    boolean advanceDialogAnimation(int param0) {
        boolean stackIn_10_0 = false;
        boolean stackIn_19_0 = false;
        boolean stackIn_29_0 = false;
        boolean stackIn_38_0 = false;
        int var2;
        int var3;
        var2 = this.getTargetAlpha(0);
        var3 = var2 - this.field_P;
        if (var3 > 0) {
          this.field_P = this.field_P + (-1 + (var3 + 8)) / 8;
          if (var3 >= 0) {
            if (param0 != 1) {
              return false;
            }
            if (0 != this.field_P) {
              return false;
            }
            if (var2 != 0) {
              return false;
            }
            stackIn_10_0 = !(this.field_K);
            return stackIn_10_0;
          }
          this.field_P = this.field_P + (-16 + var3 + 1) / 16;
          if (param0 != 1) {
            return false;
          }
          stackIn_19_0 = (0 == this.field_P) && (var2 == 0) && (!this.field_K);
          return stackIn_19_0;
        }
        if (var3 >= 0) {
          if (param0 != 1) {
            return false;
          }
          stackIn_38_0 = (0 == this.field_P) && (var2 == 0) && (!this.field_K);
          return stackIn_38_0;
        }
        this.field_P = this.field_P + (-16 + var3 + 1) / 16;
        if (param0 != 1) {
          return false;
        }
        stackIn_29_0 = (0 == this.field_P) && (var2 == 0) && (!this.field_K);
        return stackIn_29_0;
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(TorChallenge.field_G - param1 >> 1, NodeHashTableIterator.field_h - param2 >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_P = 0;
          this.field_L = param0;
          this.field_K = false;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "b.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_N = new int[]{0, 0, 0, 0, 0, 1};
        field_M = 0;
        field_R = "Back";
    }
}
