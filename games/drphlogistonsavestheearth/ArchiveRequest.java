/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualLinkNode {
    boolean field_E;
    static int[] field_B;
    boolean field_y;
    volatile boolean field_u;
    static MenuSelectionInput field_w;
    static IndexedSprite field_D;
    static QuickChatParameterType field_z;
    static AwtRasterBuffer field_C;
    static int field_A;
    static RgbSprite field_x;
    static int field_v;

    final static boolean isAsciiDigit(char param0, boolean param1) {
        if (!param1) {
          field_C = (AwtRasterBuffer) null;
          if (param0 < 48) {
            return false;
          }
          if (param0 <= 57) {
            return true;
          }
          return false;
        }
        if (param0 < 48) {
          return false;
        }
        if (param0 <= 57) {
          return true;
        }
        return false;
    }

    abstract int getProgressPercent(int param0);

    abstract byte[] getData(int param0);

    public static void clearDeclaredStaticReferences(int param0) {
        field_x = null;
        field_w = null;
        field_B = null;
        field_C = null;
        field_D = null;
        if (param0 <= 8) {
          return;
        }
        field_z = null;
    }

    ArchiveRequest() {
        this.field_u = true;
    }

    static {
        field_B = new int[]{16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16711680, 16711680, 16711680, 65535, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 65280, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215, 16777215};
        field_z = new QuickChatParameterType(13, 0, 1, 0);
        field_A = 65;
    }
}
