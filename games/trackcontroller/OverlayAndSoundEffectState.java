/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OverlayAndSoundEffectState {
    static boolean field_a;
    static IntrusiveDeque field_c;
    static String field_b;

    final static void setOverlayCenter(int param0, int param1, int param2) {
        ViewportSizingController.field_q = param0;
        if (param1 > -100) {
          OverlayAndSoundEffectState.setOverlayCenter(119, 19, 124);
          GuestPlayConfirmationForm.field_F = param2;
          return;
        }
        GuestPlayConfirmationForm.field_F = param2;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        int var1 = -100 % ((param0 + 51) / 40);
        field_b = null;
    }

    static {
        field_c = null;
        field_a = false;
        field_b = "Do the same for this block.";
    }
}
