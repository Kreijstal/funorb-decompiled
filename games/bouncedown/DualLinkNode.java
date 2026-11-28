/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DualLinkNode extends IntrusiveNode {
    DualLinkNode field_l;
    static java.security.SecureRandom field_g;
    static RgbSprite[] field_h;
    DualLinkNode field_i;
    long field_j;
    static LoginMethodPreference field_k;

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        if (param0 != 115) {
          field_h = (RgbSprite[]) null;
          field_k = null;
          field_h = null;
          return;
        }
        field_k = null;
        field_h = null;
    }

    final void unlinkSecondary(int param0) {
        if (this.field_i != null) {
          int var2 = -31 % ((param0 + 57) / 61);
          this.field_i.field_l = this.field_l;
          this.field_l.field_i = this.field_i;
          this.field_i = null;
          this.field_l = null;
          return;
        }
    }

    protected DualLinkNode() {
    }

    static {
        field_k = new LoginMethodPreference("");
    }
}
