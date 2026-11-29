/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IncomingMessageAndDiscardPrompts {
    static int field_a;
    static String[] field_b;

    public static void clearDiscardPromptStrings(boolean param0) {
        if (param0) {
          IncomingMessageAndDiscardPrompts.readIncomingString(-48);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static String replaceAllOccurrences(String param0, String param1, String param2, int param3) {
        int var4 = 0;
        int var5 = Main.field_T;
        int var4Lifetime1;
        if (param3 < 82) {
          field_a = 88;
        } else {
          var4 = param0.indexOf(param1);
          while (var4 != -1) {
            param0 = param0.substring(0, var4) + param2 + param0.substring(param1.length() + var4);
            var4 = param0.indexOf(param1, var4 + param2.length());
          }
          return param0;
        }
        var4Lifetime1 = param0.indexOf(param1);
        while (var4Lifetime1 != -1) {
          param0 = param0.substring(0, var4Lifetime1) + param2 + param0.substring(param1.length() + var4Lifetime1);
          var4Lifetime1 = param0.indexOf(param1, var4Lifetime1 + param2.length());
        }
        return param0;
    }

    final static String readIncomingString(int param0) {
        if (param0 != -3871) {
          field_a = 86;
          return EmailFormatValidator.field_j.readString(false);
        }
        return EmailFormatValidator.field_j.readString(false);
    }

    static {
        field_a = -1;
        field_b = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
    }
}
