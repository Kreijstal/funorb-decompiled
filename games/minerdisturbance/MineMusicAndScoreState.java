/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MineMusicAndScoreState {
    static String field_c;
    static String field_b;
    static MidiPcmStream field_a;

    final static void initializePunctuationKeyMappings(byte param0) {
        HintAndKeyboardSupport.field_d[93] = 43;
        if (param0 > 103) {
          HintAndKeyboardSupport.field_d[91] = 42;
          HintAndKeyboardSupport.field_d[44] = 71;
          HintAndKeyboardSupport.field_d[47] = 73;
          HintAndKeyboardSupport.field_d[92] = 74;
          HintAndKeyboardSupport.field_d[45] = 26;
          HintAndKeyboardSupport.field_d[59] = 57;
          HintAndKeyboardSupport.field_d[520] = 59;
          HintAndKeyboardSupport.field_d[222] = 58;
          HintAndKeyboardSupport.field_d[192] = 28;
          HintAndKeyboardSupport.field_d[46] = 72;
          HintAndKeyboardSupport.field_d[61] = 27;
          return;
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        if (!param0) {
          MineMusicAndScoreState.clearStaticReferences(true);
        }
    }

    final static void showProgressDialogAndPostAction(byte param0) {
        SoftwareMesh.showProgressDialog(69);
        if (param0 > -44) {
          field_b = (String) null;
          AlphaWidgetContainer.setAccountDialogAction(4, 3);
          return;
        }
        AlphaWidgetContainer.setAccountDialogAction(4, 3);
    }

    static {
        field_c = "FINAL SCORE: <%0>";
    }
}
