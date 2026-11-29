/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PunctuationKeyMappings {
    static boolean field_b;
    static int field_a;
    private static String field_z;

    final static void initializePunctuationKeyMappings(boolean param0) {
        KeyboardState.field_a[61] = 27;
        KeyboardState.field_a[47] = 73;
        KeyboardState.field_a[45] = 26;
        KeyboardState.field_a[93] = 43;
        KeyboardState.field_a[520] = 59;
        if (!param0) {
          KeyboardState.field_a[222] = 58;
          KeyboardState.field_a[192] = 28;
          KeyboardState.field_a[44] = 71;
          KeyboardState.field_a[46] = 72;
          KeyboardState.field_a[59] = 57;
          KeyboardState.field_a[91] = 42;
          KeyboardState.field_a[92] = 74;
          return;
        }
        PunctuationKeyMappings.initializePunctuationKeyMappings(true);
        KeyboardState.field_a[222] = 58;
        KeyboardState.field_a[192] = 28;
        KeyboardState.field_a[44] = 71;
        KeyboardState.field_a[46] = 72;
        KeyboardState.field_a[59] = 57;
        KeyboardState.field_a[91] = 42;
        KeyboardState.field_a[92] = 74;
    }

    static {
        field_z = "wd.A(";
    }
}
