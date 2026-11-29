/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PunctuationKeyMappings {
    static String field_b;
    static String field_d;
    static IndexedSprite[] field_a;
    static IndexedSprite[] field_c;

    final static void initializePunctuationKeyMappings(int param0) {
        DisplayNameValidation.field_d[93] = 43;
        DisplayNameValidation.field_d[91] = 42;
        DisplayNameValidation.field_d[59] = 57;
        DisplayNameValidation.field_d[92] = 74;
        DisplayNameValidation.field_d[45] = 26;
        if (param0 == -12747) {
          DisplayNameValidation.field_d[47] = 73;
          DisplayNameValidation.field_d[222] = 58;
          DisplayNameValidation.field_d[520] = 59;
          DisplayNameValidation.field_d[192] = 28;
          DisplayNameValidation.field_d[44] = 71;
          DisplayNameValidation.field_d[61] = 27;
          DisplayNameValidation.field_d[46] = 72;
          return;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_b = null;
        if (param0 != -20) {
          return;
        }
        field_a = null;
        field_d = null;
    }

    static {
        field_b = "This password contains repeated characters, and would be easy to guess";
        field_d = "From only <%0>/month";
        field_c = new IndexedSprite[1];
    }
}
