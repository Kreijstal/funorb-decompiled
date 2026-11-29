/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceFrame {
    static int field_f;
    private RgbSprite[] field_b;
    static int[] field_e;
    static String field_a;
    static Boolean field_d;
    static String field_c;

    public static void clearStaticReferences(int param0) {
        int var1 = -3 / ((25 - param0) / 51);
        field_e = null;
        field_c = null;
        field_a = null;
        field_d = null;
    }

    final static void applyPackedSocialOptions(int param0, byte param1) {
        IntrusiveNode.field_a = (param0 & 52) >> 4;
        LabeledWidgetContainer.field_K = param0 >> 2 & 3;
        if (IntrusiveNode.field_a > 2) {
          IntrusiveNode.field_a = 2;
          MenuSelectionInput.field_b = 3 & param0;
          if (!(LabeledWidgetContainer.field_K <= 2)) {
            LabeledWidgetContainer.field_K = 2;
          }
          if (MenuSelectionInput.field_b <= 2) {
            if (param1 == 63) {
              return;
            }
            NineSliceFrame.clearStaticReferences(44);
            return;
          }
          MenuSelectionInput.field_b = 2;
          if (param1 != 63) {
            NineSliceFrame.clearStaticReferences(44);
            return;
          }
          return;
        }
        MenuSelectionInput.field_b = 3 & param0;
        if (!(LabeledWidgetContainer.field_K <= 2)) {
          LabeledWidgetContainer.field_K = 2;
        }
        if (MenuSelectionInput.field_b > 2) {
          MenuSelectionInput.field_b = 2;
          if (param1 == 63) {
            return;
          }
          NineSliceFrame.clearStaticReferences(44);
          return;
        }
        if (param1 == 63) {
          return;
        }
        NineSliceFrame.clearStaticReferences(44);
    }

    final void drawFrame(int param0, int param1, int param2, int param3, int param4) {
        if (param4 == -1160208572) {
          ViewportSizingController.drawNineSlice(param3, param1, this.field_b, param2, param0, (byte) 107);
          return;
        }
        field_d = (Boolean) null;
        ViewportSizingController.drawNineSlice(param3, param1, this.field_b, param2, param0, (byte) 107);
    }

    NineSliceFrame(RgbSprite[] param0) {
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "wh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = new int[8192];
        field_c = "Names can only contain letters, numbers, spaces and underscores";
        field_a = "Names should contain a maximum of 12 characters";
    }
}
