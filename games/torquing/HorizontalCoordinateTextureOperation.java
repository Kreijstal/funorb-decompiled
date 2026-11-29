/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HorizontalCoordinateTextureOperation extends TextureOperation {
    static EmailValidationError field_s;

    public static void clearStaticReferences(int param0) {
        field_s = null;
        if (param0 != 0) {
          field_s = (EmailValidationError) null;
        }
    }

    public HorizontalCoordinateTextureOperation() {
        super(0, true);
    }

    final int[] getMonochromeRow(byte param0, int param1) {
        if (param0 <= 86) {
          this.getMonochromeRow((byte) 88, -87);
          return IntrusiveNode.field_b;
        }
        return IntrusiveNode.field_b;
    }

    static {
        field_s = new EmailValidationError();
    }
}
