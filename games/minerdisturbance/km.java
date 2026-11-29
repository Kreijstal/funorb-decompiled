/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class km {
    static String field_c;
    static String field_b;
    static MidiPcmStream field_a;

    final static void initializePunctuationKeyMappings(byte param0) {
        d.field_d[93] = 43;
        if (param0 > 103) {
          d.field_d[91] = 42;
          d.field_d[44] = 71;
          d.field_d[47] = 73;
          d.field_d[92] = 74;
          d.field_d[45] = 26;
          d.field_d[59] = 57;
          d.field_d[520] = 59;
          d.field_d[222] = 58;
          d.field_d[192] = 28;
          d.field_d[46] = 72;
          d.field_d[61] = 27;
          return;
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        if (!param0) {
          km.clearStaticReferences(true);
        }
    }

    final static void a(byte param0) {
        SoftwareMesh.showProgressDialog(69);
        if (param0 > -44) {
          field_b = (String) null;
          AlphaWidgetContainer.a(4, 3);
          return;
        }
        AlphaWidgetContainer.a(4, 3);
    }

    static {
        field_c = "FINAL SCORE: <%0>";
    }
}
