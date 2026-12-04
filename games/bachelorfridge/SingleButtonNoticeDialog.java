/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SingleButtonNoticeDialog extends FramedMessageDialog {
    static int field_i;
    static QuickChatParameterType field_l;
    static UiComponent field_k;
    static String[] field_h;
    static int field_j;

    private final void rebuildNoticeCloseButton(byte param0) {
        if (param0 == -51) {
          this.field_a.children = null;
          this.addDialogButton(BananarangSpecial.field_s, 40, param0 ^ 4571, 72, 334, 366);
          return;
        }
    }

    public static void releaseStatics(byte param0) {
        field_l = null;
        field_h = null;
        if (param0 <= 29) {
          field_l = (QuickChatParameterType) null;
          field_k = null;
          return;
        }
        field_k = null;
    }

    final void drawNoticeDialog(byte param0) {
        NoEffectSpecialEvent.field_r.draw(this.field_g, this.field_f);
        int var2 = -107 / ((param0 + 54) / 47);
        SoftwareRasterizer.fillRoundedRectangleAlpha(40 + this.field_g, this.field_f + 20, -110 + this.field_d, -30 + this.field_c, 20, 65793, 64);
        ColorizeOperator.drawOffsetParagraphLayers(1, 14, 300, 16777215, 16 + this.field_f, 300, 65793, true, this.field_b, 0, this.field_g + 54);
        EventAnimation.field_r.draw(350, 330);
        BacteriumVerticalStepAnimation.drawCenteredShadowedCaption(356, (byte) -112, 402, 16777215, BananarangSpecial.field_s, 65793);
    }

    SingleButtonNoticeDialog(int param0, int param1, int param2, int param3, String param4) {
        super(param0, param1, param2, param3, 0, param4);
        try {
          this.rebuildNoticeCloseButton((byte) -51);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "mj.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_i = 3;
        field_l = new QuickChatParameterType(9, 0, 4, 1);
    }
}
