/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelCompletionUpdate extends IntrusiveNode {
    int field_j;
    int field_s;
    int field_o;
    int field_m;
    static QuickChatParameterKind field_r;
    static EmailAvailabilityRequest field_q;
    static int field_p;
    int field_n;
    int field_k;
    static String[] field_l;

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        field_r = null;
        if (param0 < 79) {
          return;
        }
        field_q = null;
    }

    final static void detachMouseInput(int param0, java.awt.Component param1) {
        try {
          param1.removeMouseListener(Cp1252ExtensionTable.field_b);
          param1.removeMouseMotionListener(Cp1252ExtensionTable.field_b);
          param1.removeFocusListener(Cp1252ExtensionTable.field_b);
          SliderScaleRenderer.field_f = 0;
          if (param0 > -53) {
            field_r = (QuickChatParameterKind) null;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "qk.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawMenuOverlayWithFrame(int param0, int param1, Sprite[] param2, byte param3) {
        try {
          QuickChatPhrase.field_x = new NineSliceSprite(param2);
          if (param3 != -4) {
            field_l = (String[]) null;
          }
          AccountServiceResult.field_h = param0;
          StripePatternTextureOperation.field_y = param1;
          InheritedWidgetStyle.drawMenuOverlayBackdrop((byte) 109);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "qk.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    LevelCompletionUpdate(int param0, int param1, int param2, int param3, int param4, int param5) {
        this.field_k = param0;
        this.field_j = param5;
        this.field_n = param2;
        this.field_s = param4;
        this.field_o = param1;
        this.field_m = param3;
    }

    static {
        field_p = 100;
        field_r = new QuickChatParameterKind(11, 0, 1, 2);
        field_l = new String[]{"Move back to the previous menu level.", "Return to the top level of the menu.", "Auto-respond to the last thing in your chat window.", "Open the Quick Chat menu.", "Repeat the last thing you said.", "Close the Quick Chat menu."};
    }
}
