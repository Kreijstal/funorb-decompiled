/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends DequeWidgetContainer {
    static QuickChatParameterType field_C;
    static int field_F;
    boolean field_E;
    private ModalDialogHost field_D;
    private int field_G;

    boolean snapDialogAnimation(int param0) {
        if (param0 != 0) {
          PacketBuffer var3 = (PacketBuffer) null;
          ModalDialog.writeUpdateServerHandshake(47, (PacketBuffer) null, -39, 90, -67);
          this.field_G = this.getTargetAlpha(127);
          if (0 != this.field_G) {
            return false;
          }
          if (!this.field_E) {
            return true;
          }
          return false;
        }
        this.field_G = this.getTargetAlpha(127);
        if (0 != this.field_G) {
          return false;
        }
        if (!this.field_E) {
          return true;
        }
        return false;
    }

    final static void writeUpdateServerHandshake(int param0, PacketBuffer param1, int param2, int param3, int param4) {
        try {
          param1.writeByte(12, (byte) -69);
          param1.writeShort(param2, (byte) -123);
          param1.writeShort(param3, (byte) -120);
          param1.writeShort(param0, (byte) -119);
          param1.writeByte(param4, (byte) -59);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "hl.SB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void showGuestPlayConfirmation(int param0) {
        if (param0 == -1217366687) {
          GameApplet.field_g.replaceContent(new GuestPlayConfirmationForm(), param0 ^ 1217366722);
          return;
        }
        ModalDialog.releaseDeclaredStaticReferences(-40);
        GameApplet.field_g.replaceContent(new GuestPlayConfirmationForm(), param0 ^ 1217366722);
    }

    private final int getTargetAlpha(int param0) {
        if (param0 > 126) {
          return !this.field_E ? 0 : this != this.field_D.getTopOpenDialog(-6121) ? 0 : 256;
        }
        field_C = (QuickChatParameterType) null;
        return !this.field_E ? 0 : this != this.field_D.getTopOpenDialog(-6121) ? 0 : 256;
    }

    abstract void drawDialogBackground(int param0, int param1, int param2);

    final UiWidget getFocusedChild(byte param0) {
        if (param0 > -124) {
          return (UiWidget) null;
        }
        UiWidget var2 = super.getFocusedChild((byte) -125);
        if (var2 != null) {
          return var2;
        }
        return (UiWidget) (this);
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(-param1 + PendingBytePairRequest.field_j >> 1, -param2 + GameKeyboardAndMusicState.field_c >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_E = false;
          this.field_D = param0;
          this.field_G = 0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "hl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void stopIndexedSoundEffect(int param0, int param1) {
        if (param1 != 0) {
          return;
        }
        if (null == MidiInstrumentEnvelope.field_b[param0]) {
          return;
        }
        if (MidiInstrumentEnvelope.field_b[param0].isLinked(param1 ^ 10000536)) {
          RotarySelectionButton.removeSoundEffectStream(MidiInstrumentEnvelope.field_b[param0], 2);
          return;
        }
    }

    final void setCenteredSize(int param0, byte param1, int param2) {
        if (param1 < -51) {
          this.setBounds(param2, -3050, GameKeyboardAndMusicState.field_c - param2 >> 1, param0, -param0 + PendingBytePairRequest.field_j >> 1);
          return;
        }
        ModalDialog.releaseDeclaredStaticReferences(54);
        this.setBounds(param2, -3050, GameKeyboardAndMusicState.field_c - param2 >> 1, param0, -param0 + PendingBytePairRequest.field_j >> 1);
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (this.field_G == 0) {
          return;
        }
        if (this.field_G >= 256) {
          if (param0 == 0) {
            this.drawDialogBackground(this.field_p + param1, param3 ^ 29233, param2 + this.field_m);
            super.drawWidget(param0, param1, param2, 29221);
            return;
          }
          return;
        }
        if (CachedArchiveSource.field_p == null) {
          CachedArchiveSource.field_p = new Sprite(this.field_x, this.field_u);
          SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) -116, CachedArchiveSource.field_p);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, 20, 0);
          super.drawWidget(param0, -param1 - this.field_p, -param2 - this.field_m, param3);
          GameShell.restoreRasterState(119);
          CachedArchiveSource.field_p.drawTransparentWithOpacity(param1 + this.field_p, param2 + this.field_m, this.field_G);
          return;
        }
        if (this.field_x > CachedArchiveSource.field_p.field_t) {
          CachedArchiveSource.field_p = new Sprite(this.field_x, this.field_u);
          SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) -116, CachedArchiveSource.field_p);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, 20, 0);
          super.drawWidget(param0, -param1 - this.field_p, -param2 - this.field_m, param3);
          GameShell.restoreRasterState(119);
          CachedArchiveSource.field_p.drawTransparentWithOpacity(param1 + this.field_p, param2 + this.field_m, this.field_G);
          return;
        }
        if (this.field_u > CachedArchiveSource.field_p.field_q) {
          CachedArchiveSource.field_p = new Sprite(this.field_x, this.field_u);
          SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) -116, CachedArchiveSource.field_p);
          SoftwareRasterizer.clearRaster();
          this.drawDialogBackground(0, 20, 0);
          super.drawWidget(param0, -param1 - this.field_p, -param2 - this.field_m, param3);
          GameShell.restoreRasterState(119);
          CachedArchiveSource.field_p.drawTransparentWithOpacity(param1 + this.field_p, param2 + this.field_m, this.field_G);
          return;
        }
        SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) -116, CachedArchiveSource.field_p);
        SoftwareRasterizer.clearRaster();
        this.drawDialogBackground(0, 20, 0);
        super.drawWidget(param0, -param1 - this.field_p, -param2 - this.field_m, param3);
        GameShell.restoreRasterState(119);
        CachedArchiveSource.field_p.drawTransparentWithOpacity(param1 + this.field_p, param2 + this.field_m, this.field_G);
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_C = null;
        int var1 = -64 / ((param0 - 19) / 59);
    }

    boolean advanceDialogAnimation(int param0) {
        int var2 = this.getTargetAlpha(127);
        int var3 = var2 - this.field_G;
        if (0 < var3) {
          this.field_G = this.field_G + (var3 + 7) / 8;
        }
        if (param0 >= -18) {
          this.field_E = false;
          if (var3 < 0) {
            this.field_G = this.field_G + (-16 + var3 + 1) / 16;
          }
          if (this.field_G != 0) {
            return false;
          }
          if (var2 == 0) {
            return !this.field_E ? true : false;
          }
          return false;
        }
        if (var3 < 0) {
          this.field_G = this.field_G + (-16 + var3 + 1) / 16;
        }
        if (this.field_G != 0) {
          return false;
        }
        if (var2 == 0) {
          return !this.field_E ? true : false;
        }
        return false;
    }

    static {
        field_C = new QuickChatParameterType(0, 2, 2, 1);
    }
}
