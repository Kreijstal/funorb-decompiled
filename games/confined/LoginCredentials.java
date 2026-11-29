/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static int field_e;
    static int[] field_b;
    static String field_c;
    static RgbSprite[] field_d;
    static int field_a;
    static String[] field_f;

    final static RgbSprite[] createThinBorderNineSlice(int param0, int param1, int param2, byte param3, int param4) {
        if (param3 == 2) {
          return CheckboxWidget.createBeveledNineSlice(3, 1, param0, param1, param2, 1, param4, 1, (byte) -97);
        }
        field_b = (int[]) null;
        return CheckboxWidget.createBeveledNineSlice(3, 1, param0, param1, param2, 1, param4, 1, (byte) -97);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 == -64) {
          field_d = null;
          field_c = null;
          field_b = null;
          field_f = null;
          return;
        }
        field_b = (int[]) null;
        field_d = null;
        field_c = null;
        field_b = null;
        field_f = null;
    }

    abstract LoginPacketMethod getLoginMethod(byte param0);

    abstract void writeCredentials(PacketBuffer param0, byte param1);

    static {
        field_c = "to return to the normal view.";
        field_a = 20;
        field_f = new String[255];
    }
}
