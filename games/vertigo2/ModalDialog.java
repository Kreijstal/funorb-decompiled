/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends WidgetContainer {
    boolean field_I;
    private ModalDialogHost field_H;
    static int field_E;
    static boolean field_J;
    private int field_G;
    static int field_F;

    final static void disposeAudioOutputs(int param0) {
        if (null != MatchResultsRequest.field_r) {
          MatchResultsRequest.field_r.dispose();
          if (null != SpriteWidthsAndLobbySetup.field_d) {
            SpriteWidthsAndLobbySetup.field_d.dispose();
          }
          if (param0 != 8) {
            ModalDialog.notifyAppletResize(false, 116);
            return;
          }
          return;
        }
        if (null != SpriteWidthsAndLobbySetup.field_d) {
          SpriteWidthsAndLobbySetup.field_d.dispose();
        }
        if (param0 == 8) {
          return;
        }
        ModalDialog.notifyAppletResize(false, 116);
    }

    abstract void drawDialogBackground(byte param0, int param1, int param2);

    final void drawWidget(boolean param0, int param1, int param2, int param3) {
        if (this.field_G == 0) {
          return;
        }
        if (this.field_G >= 256) {
          if (param1 != 0) {
            return;
          }
          this.drawDialogBackground((byte) -128, this.x + param2, this.y + param3);
          super.drawWidget(param0, param1, param2, param3);
          return;
        }
        if (SlopeMagnitudeTextureFilter.field_C == null) {
          SlopeMagnitudeTextureFilter.field_C = new Sprite(this.width, this.height);
          TextLineMetrics.bindSpriteAsRasterTarget(SlopeMagnitudeTextureFilter.field_C, (byte) -94);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground((byte) -128, 0, 0);
          super.drawWidget(param0, param1, -this.x - param2, -this.y - param3);
          LobbyAndRasterUtilities.restoreRasterState(-28558);
          SlopeMagnitudeTextureFilter.field_C.drawWithOpacity(this.x + param2, this.y + param3, this.field_G);
          return;
        }
        if (this.width > SlopeMagnitudeTextureFilter.field_C.field_y) {
          SlopeMagnitudeTextureFilter.field_C = new Sprite(this.width, this.height);
          TextLineMetrics.bindSpriteAsRasterTarget(SlopeMagnitudeTextureFilter.field_C, (byte) -94);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground((byte) -128, 0, 0);
          super.drawWidget(param0, param1, -this.x - param2, -this.y - param3);
          LobbyAndRasterUtilities.restoreRasterState(-28558);
          SlopeMagnitudeTextureFilter.field_C.drawWithOpacity(this.x + param2, this.y + param3, this.field_G);
          return;
        }
        if (this.height > SlopeMagnitudeTextureFilter.field_C.field_t) {
          SlopeMagnitudeTextureFilter.field_C = new Sprite(this.width, this.height);
          TextLineMetrics.bindSpriteAsRasterTarget(SlopeMagnitudeTextureFilter.field_C, (byte) -94);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground((byte) -128, 0, 0);
          super.drawWidget(param0, param1, -this.x - param2, -this.y - param3);
          LobbyAndRasterUtilities.restoreRasterState(-28558);
          SlopeMagnitudeTextureFilter.field_C.drawWithOpacity(this.x + param2, this.y + param3, this.field_G);
          return;
        }
        TextLineMetrics.bindSpriteAsRasterTarget(SlopeMagnitudeTextureFilter.field_C, (byte) -94);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground((byte) -128, 0, 0);
        super.drawWidget(param0, param1, -this.x - param2, -this.y - param3);
        LobbyAndRasterUtilities.restoreRasterState(-28558);
        SlopeMagnitudeTextureFilter.field_C.drawWithOpacity(this.x + param2, this.y + param3, this.field_G);
    }

    private final int getTargetAlpha(int param0) {
        if (param0 < -117) {
          return this.field_I ? this != this.field_H.getTopOpenDialog(0) ? 0 : 256 : 0;
        }
        this.field_I = false;
        return this.field_I ? this != this.field_H.getTopOpenDialog(0) ? 0 : 256 : 0;
    }

    final static void notifyAppletResize(boolean param0, int param1) {
        try {
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          if (param0) {
            ModalDialog.disposeAudioOutputs(-53);
          }
          try {
            JavaScriptBridge.callWithArguments((byte) 49, "resizing", LoginPanel.getActiveApplet((byte) 71), new Object[]{new Integer(param1)});
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    boolean advanceDialogAnimation(int param0) {
        boolean stackIn_13_0 = false;
        boolean stackIn_25_0 = false;
        int var2;
        int var3;
        var2 = this.getTargetAlpha(-125);
        var3 = -this.field_G + var2;
        if (var3 > 0) {
          this.field_G = this.field_G + (8 + (var3 - 1)) / 8;
        }
        if (param0 == 17) {
          if (var3 < 0) {
            this.field_G = this.field_G + (-16 + var3 + 1) / 16;
          }
          if (this.field_G != 0) {
            return false;
          }
          if (0 != var2) {
            return false;
          }
          stackIn_25_0 = !(this.field_I);
          return stackIn_25_0;
        }
        this.drawDialogBackground((byte) 65, 57, 65);
        if (var3 < 0) {
          this.field_G = this.field_G + (-16 + var3 + 1) / 16;
        }
        if (this.field_G != 0) {
          return false;
        }
        if (0 != var2) {
          return false;
        }
        stackIn_13_0 = !(this.field_I);
        return stackIn_13_0;
    }

    boolean snapDialogAnimation(int param0) {
        if (param0 != -1) {
          return false;
        }
        this.field_G = this.getTargetAlpha(-126);
        if (this.field_G != 0) {
          return false;
        }
        if (!this.field_I) {
          return true;
        }
        return false;
    }

    final void setCenteredSize(int param0, int param1, int param2) {
        if (param0 == -1535749535) {
          this.setBounds(false, ClientRuntimeState.field_m - param1 >> 1, BufferedRandomAccessFile.field_h - param2 >> 1, param2, param1);
          return;
        }
        ModalDialog.disposeAudioOutputs(-40);
        this.setBounds(false, ClientRuntimeState.field_m - param1 >> 1, BufferedRandomAccessFile.field_h - param2 >> 1, param2, param1);
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(-param1 + ClientRuntimeState.field_m >> 1, -param2 + BufferedRandomAccessFile.field_h >> 1, param1, param2, (WidgetListener) null);
        try {
          this.field_I = false;
          this.field_H = param0;
          this.field_G = 0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "nm.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final UiWidget getFocusedChild(boolean param0) {
        UiWidget var2 = super.getFocusedChild(param0);
        if (var2 != null) {
          return var2;
        }
        return (UiWidget) (this);
    }

    static {
        field_J = false;
        field_F = -1;
    }
}
