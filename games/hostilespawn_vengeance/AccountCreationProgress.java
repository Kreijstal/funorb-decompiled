/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationProgress {
    static String field_a;

    final static int pollAccountCreationProgress(int param0) {
        if (param0 != 0) {
          field_a = (String) null;
          AccountHandshakeAndMissionMusic.field_a.pollArchiveSources(param0 ^ -11);
          if (EditableTextField.field_N.pollNetwork(-95)) {
            return 0;
          }
          return AccountHandshakeAndMissionMusic.pollAccountSocketHandshake(true);
        }
        AccountHandshakeAndMissionMusic.field_a.pollArchiveSources(param0 ^ -11);
        if (EditableTextField.field_N.pollNetwork(-95)) {
          return 0;
        }
        return AccountHandshakeAndMissionMusic.pollAccountSocketHandshake(true);
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -33 / ((-41 - param0) / 48);
        field_a = null;
    }

    static {
        field_a = "Creating your account";
    }
}
