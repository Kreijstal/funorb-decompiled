/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BirthDateChatEnableForm extends ArrayWidgetContainer implements WidgetActionListener {
    private InteractiveWidget field_C;
    static String field_D;
    static UiComponent field_H;
    private NumericDateInputWidget field_G;
    static String field_E;

    final void layoutChildren(int param0) {
        int var2 = 250;
        if (param0 == -11409) {
          this.field_G.setBounds(-var2 + this.width >> 1, 25, (byte) 59, 140, -25 + (this.height + 20) >> 1);
          this.field_C.setBounds(140 + ((this.width - var2 >> 1) + 10), 30, (byte) 59, 100, 2 + (20 + this.height - 30 >> 1));
          return;
        }
        field_E = (String) null;
        this.field_G.setBounds(-var2 + this.width >> 1, 25, (byte) 59, 140, -25 + (this.height + 20) >> 1);
        this.field_C.setBounds(140 + ((this.width - var2 >> 1) + 10), 30, (byte) 59, 100, 2 + (20 + this.height - 30 >> 1));
    }

    BirthDateChatEnableForm(int param0, int param1, int param2, int param3) {
        super(param0, param1, param2, param3, (WidgetRenderer) null);
        this.field_G = new NumericDateInputWidget(new StandardTextFieldPainter(10000536), LoginIdentifierType.field_d, 0, 0, 140, 25);
        this.field_G.setDateValidator(new BirthDateValidator(), (byte) 112);
        this.field_C = new InteractiveWidget(ShapeRasterState.field_a, (WidgetListener) (this));
        this.field_B = new UiWidget[]{(UiWidget) ((Object) this.field_G), (UiWidget) ((Object) this.field_C)};
        this.field_C.renderer = (WidgetRenderer) ((Object) new ThreePieceButtonRenderer());
        this.refreshLayout(6);
    }

    final void updateMouseOver(int param0, int param1, UiWidget param2, int param3) {
        try {
          super.updateMouseOver(param0, param1, param2, param3);
          this.field_C.field_z = this.field_G.getFieldValidator(16728128).getValidationStatus(-19704) == PasswordMaskedTextRenderer.field_u ? true : false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "d.O(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, int param2, byte param3, int param4) {
        if (this.field_G.getFieldValidator(16728128).getValidationStatus(-19704) != PasswordMaskedTextRenderer.field_u) {
          return;
        }
        if (param3 <= 50) {
          return;
        }
        try {
          FishRainEvent.sendDateOfBirthVerification((byte) 103, this.field_G.getYear(-1), this.field_G.getMonthIndex((byte) 31), this.field_G.getDay((byte) 47));
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "d.AA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void draw(byte param0, int param1, int param2, int param3) {
        super.draw((byte) 121, param1, param2, param3);
        LoginBrowserState.field_l.drawText(DreamsAnimation.field_y, this.x + (param3 + 4), param1 - (-this.y + (-LoginBrowserState.field_l.field_u - 4)), 16777215, -1);
        int var5 = -15 % ((-20 - param0) / 54);
    }

    public static void releaseStatics(byte param0) {
        field_E = null;
        field_H = null;
        field_D = null;
        if (param0 != 7) {
          field_E = (String) null;
        }
    }

    static {
        field_D = "Hide lobby chat";
        field_E = "Create a free account to start using this feature";
    }
}
