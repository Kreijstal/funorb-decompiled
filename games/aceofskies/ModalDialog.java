/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends DequeWidgetContainer {
    private ModalDialogHost field_u;
    private int field_t;
    boolean field_z;
    static AircraftDefinition field_y;
    static QuickChatParameterType field_v;
    static String field_w;
    static EmailAvailabilityRequest field_x;

    public static void clearStaticReferences(byte param0) {
        field_v = null;
        field_x = null;
        field_y = null;
        field_w = null;
        if (param0 != -76) {
          field_y = (AircraftDefinition) null;
        }
    }

    final void setCenteredSize(int param0, byte param1, int param2) {
        this.setBounds(param2, PasswordEmailWarningState.field_c - param0 >> 1, TitleFontSpriteDataState.field_d - param2 >> 1, param0, (byte) 124);
        if (param1 != 29) {
          this.drawDialogBackground(true, 82, -19);
        }
    }

    abstract void drawDialogBackground(boolean param0, int param1, int param2);

    private final int getTargetAlpha(byte param0) {
        if (param0 != 76) {
          field_y = (AircraftDefinition) null;
        }
        return this.field_z ? this == this.field_u.getTopOpenDialog((byte) -112) ? 256 : 0 : 0;
    }

    boolean snapDialogAnimation(int param0) {
        this.field_t = this.getTargetAlpha((byte) 76);
        int var2 = 105 / ((20 - param0) / 62);
        boolean stackIn_4_0 = (this.field_t == 0) && (!this.field_z);
        return stackIn_4_0;
    }

    final void drawWidget(byte param0, int param1, int param2, int param3) {
        if (this.field_t == 0) {
          return;
        }
        if (this.field_t >= 256) {
          if (param1 != 0) {
            return;
          }
          this.drawDialogBackground(false, this.field_p + param3, param2 + this.field_h);
          super.drawWidget((byte) 94, param1, param2, param3);
          return;
        }
        if (null == CloudSpriteAndClientFlagState.field_b ||
          !(CloudSpriteAndClientFlagState.field_b.width >= this.field_q) ||
          !(CloudSpriteAndClientFlagState.field_b.height >= this.field_n)) {
          CloudSpriteAndClientFlagState.field_b = new Sprite(this.field_q, this.field_n);
        }
        ProxySocketConnector.bindSpriteAsRasterTarget(CloudSpriteAndClientFlagState.field_b, -14492);
        SoftwareRasterizer.clearFramebuffer();
        this.drawDialogBackground(false, 0, 0);
        super.drawWidget((byte) 87, param1, -this.field_h - param2, -this.field_p - param3);
        FramedTextFieldPainter.popSoftwareRasterState(2765);
        CloudSpriteAndClientFlagState.field_b.drawWithOpacity(param3 + this.field_p, param2 + this.field_h, this.field_t);
        if (param0 <= 64) {
          this.drawDialogBackground(true, -76, 79);
        }
    }

    ModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(PasswordEmailWarningState.field_c - param1 >> 1, TitleFontSpriteDataState.field_d - param2 >> 1, param1, param2, (WidgetRenderer) null);
        try {
          this.field_t = 0;
          this.field_u = param0;
          this.field_z = false;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gm.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static long getElapsedClientMillis(int param0) {
        if (param0 != -1) {
          ModalDialog.clearStaticReferences((byte) -17);
        }
        return -BalancedNoticeTextWrapper.field_b + MonotonicClientClock.correctedCurrentTimeMillis(param0 - 91);
    }

    boolean advanceDialogAnimation(int param0) {
        int var2 = this.getTargetAlpha((byte) 76);
        int var3 = -this.field_t + var2;
        if (var3 > 0) {
          this.field_t = this.field_t + (-1 + (var3 + 8)) / 8;
        }
        if (param0 != 11) {
          return false;
        }
        if (var3 < 0) {
          this.field_t = this.field_t + (1 + var3 - 16) / 16;
        }
        boolean stackIn_12_0 = (0 == this.field_t) && (var2 == 0) && (!this.field_z);
        return stackIn_12_0;
    }

    final UiWidget getFocusedChild(int param0) {
        UiWidget var2 = super.getFocusedChild(param0 + param0);
        if (var2 != null) {
          return var2;
        }
        return (UiWidget) (this);
    }

    static {
        field_y = new AircraftDefinition(1.6, 5, 10, 100, 5, 5.0, 7.0, 32, 1);
        field_v = new QuickChatParameterType(0, 2, 2, 1);
    }
}
