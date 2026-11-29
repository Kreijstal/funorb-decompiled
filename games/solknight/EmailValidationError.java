/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailValidationError {
    static FullscreenNoticeType field_c;
    static String field_d;
    static String field_a;
    static ProgressDialog field_b;

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 >= -43) {
          return;
        }
        field_d = null;
        field_c = null;
        field_a = null;
    }

    final static void decreaseSoundVolumeStep(int param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (DialogLayoutAndTextState.field_a <= 32) {
          AccountAndGameInputState.setSoundVolume((byte) -102, 0);
        } else {
          var1 = DialogLayoutAndTextState.field_a % 32;
          if (var1 == 0) {
            var1 = 32;
          }
          AccountAndGameInputState.setSoundVolume((byte) -68, -var1 + DialogLayoutAndTextState.field_a);
        }
        var1Lifetime1 = 57 % ((param0 + 18) / 58);
    }

    static {
        field_d = "That name is not available";
        field_a = "Connection restored.";
        field_c = new FullscreenNoticeType();
    }
}
