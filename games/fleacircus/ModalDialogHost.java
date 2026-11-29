/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ModalDialogHost extends SingleChildWidgetContainer {
    static RgbSprite field_E;
    static VolumeSlider field_G;
    static String field_H;
    private IntrusiveDeque field_I;
    static int[] field_F;

    final static void saveClientRandomSeed(byte param0) {
        try {
          if (FleaHorizontalMotionState.field_d != null) {
            try {
              FleaHorizontalMotionState.field_d.seek(-107, 0L);
              FleaHorizontalMotionState.field_d.write(AccountRequestState.field_a.position, AccountRequestState.field_a.payload, 24, (byte) -23);
            } catch (Exception exception) {
            }
          }
          if (param0 >= -9) {
            return;
          }
          AccountRequestState.field_a.position = AccountRequestState.field_a.position + 24;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public ModalDialogHost() {
        super(0, 0, HighscoreTableRequest.field_m, AccountRegistrationPanel.field_Q, (ComponentLayout) null, (WidgetEventListener) null);
        this.field_I = new IntrusiveDeque();
    }

    final void advanceDialogs(boolean param0) {
        int var4 = fleas.field_A ? 1 : 0;
        if (!param0) {
          this.field_I = (IntrusiveDeque) null;
        }
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_I);
        ModalDialog var3 = (ModalDialog) (var2.beginForward(78));
        while (var3 != null) {
          if (var3.advanceDialogAnimation(-71)) {
            var3.unlink(-1);
          }
          var3 = (ModalDialog) (var2.nextForward(-6144));
        }
        this.field_A = (UiComponent) ((Object) this.getTopOpenDialog(-75));
    }

    final void closeAllDialogs(int param0) {
        int var4 = fleas.field_A ? 1 : 0;
        if (param0 >= -55) {
          field_G = (VolumeSlider) null;
        }
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_I);
        ModalDialog var3 = (ModalDialog) (var2.beginForward(84));
        while (var3 != null) {
          var3.field_G = false;
          var3 = (ModalDialog) (var2.nextForward(-6144));
        }
        this.field_A = null;
    }

    final void snapAndPruneDialogs(int param0) {
        int var4 = fleas.field_A ? 1 : 0;
        if (param0 >= -54) {
          this.advanceDialogs(false);
        }
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_I);
        ModalDialog var3 = (ModalDialog) (var2.beginForward(120));
        while (var3 != null) {
          if (var3.snapDialogAnimation(112)) {
            var3.unlink(-1);
          }
          var3 = (ModalDialog) (var2.nextForward(-6144));
        }
    }

    final ModalDialog getTopOpenDialog(int param0) {
        int var2;
        IntrusiveDequeCursor var3;
        ModalDialog var4;
        int var5;
        var5 = fleas.field_A ? 1 : 0;
        var2 = 112 % ((-10 - param0) / 51);
        var3 = new IntrusiveDequeCursor(this.field_I);
        var4 = (ModalDialog) (var3.beginForward(127));
        while (var4 != null) {
          if (var4.field_G) {
            return var4;
          }
          var4 = (ModalDialog) (var3.nextForward(-6144));
        }
        return null;
    }

    final void showDialog(UiComponent param0, byte param1) {
        ModalDialog var3 = null;
        try {
          if (!(param0 instanceof ModalDialog)) {
            throw new IllegalArgumentException();
          }
          var3 = (ModalDialog) (param0);
          this.field_I.addFirst(true, var3);
          if (param1 != -35) {
            field_G = (VolumeSlider) null;
          }
          var3.field_G = true;
          var3.takeFocus((UiComponent) (this), -53);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "f.NA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_E = null;
        if (param0 != -7409) {
          field_G = (VolumeSlider) null;
        }
        field_G = null;
        field_F = null;
        field_H = null;
    }

    final UiComponent getFocusedChild(int param0) {
        IntrusiveDequeCursor var2;
        ModalDialog var3;
        int var4;
        var4 = fleas.field_A ? 1 : 0;
        var2 = new IntrusiveDequeCursor(this.field_I);
        var3 = (ModalDialog) (var2.beginForward(-59));
        if (param0 != 0) {
          field_E = (RgbSprite) null;
        }
        while (var3 != null) {
          if (var3.field_G) {
            return var3.getFocusedChild(-257);
          }
          var3 = (ModalDialog) (var2.nextForward(-6144));
        }
        return null;
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        int var7 = fleas.field_A ? 1 : 0;
        if (null != this.field_p) {
          this.field_p.paintWidget(-117, param1, true, (UiComponent) (this), param0);
        }
        IntrusiveDequeCursor var5 = new IntrusiveDequeCursor(this.field_I);
        UiComponent var6 = (UiComponent) (var5.beginBackward((byte) 106));
        while (var6 != null) {
          var6.drawWidget(this.field_z + param0, this.field_y + param1, true, param3);
          var6 = (UiComponent) (var5.nextBackward(true));
        }
        if (!param2) {
          ModalDialogHost.releaseDeclaredStaticReferences(69);
        }
    }

    static {
        field_H = "Unpacking graphics";
        field_F = new int[10];
    }
}
