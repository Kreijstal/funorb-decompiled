/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardMappingSupport {
    static int field_d;
    static int field_b;
    static String[] field_a;
    static String field_c;

    final static void initializePunctuationKeyMappings(byte param0) {
        if (param0 <= -54) {
          hd.field_a[46] = 72;
          hd.field_a[93] = 43;
          hd.field_a[91] = 42;
          hd.field_a[520] = 59;
          hd.field_a[222] = 58;
          hd.field_a[192] = 28;
          hd.field_a[44] = 71;
          hd.field_a[45] = 26;
          hd.field_a[47] = 73;
          hd.field_a[92] = 74;
          hd.field_a[59] = 57;
          hd.field_a[61] = 27;
          return;
        }
        KeyboardMappingSupport.clearKeyboardMappingReferences(true);
        hd.field_a[46] = 72;
        hd.field_a[93] = 43;
        hd.field_a[91] = 42;
        hd.field_a[520] = 59;
        hd.field_a[222] = 58;
        hd.field_a[192] = 28;
        hd.field_a[44] = 71;
        hd.field_a[45] = 26;
        hd.field_a[47] = 73;
        hd.field_a[92] = 74;
        hd.field_a[59] = 57;
        hd.field_a[61] = 27;
    }

    public static void clearKeyboardMappingReferences(boolean param0) {
        field_c = null;
        field_a = null;
        if (param0) {
          KeyboardMappingSupport.initializePunctuationKeyMappings((byte) -70);
        }
    }

    static {
        field_c = "Use this alternative as your account name";
        field_a = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
    }
}
