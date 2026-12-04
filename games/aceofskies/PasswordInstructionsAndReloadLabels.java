/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordInstructionsAndReloadLabels {
    static int field_d;
    static String field_b;
    static String field_a;
    static int field_c;

    final static boolean requiresTextureCoordinateBufferCopy(int param0, int param1, int param2) {
        if (param0 > 16) {
          return ScoreSubmission.hasMaterialAndVertexLayoutFlags(0, param2, param1) & (HighscoreNameEntry.hasEitherVertexFlagGroup(param1, 544, param2) | ((param1 & 8192) != 0 ? true : false) | BufferedRandomAccessFile.hasExtendedVertexFlagOrOverride(param2, false, param1));
        }
        field_a = (String) null;
        return ScoreSubmission.hasMaterialAndVertexLayoutFlags(0, param2, param1) & (HighscoreNameEntry.hasEitherVertexFlagGroup(param1, 544, param2) | ((param1 & 8192) != 0 ? true : false) | BufferedRandomAccessFile.hasExtendedVertexFlagOrOverride(param2, false, param1));
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_a = null;
        if (param0 >= -95) {
          PasswordInstructionsAndReloadLabels.clearStaticReferences((byte) -52);
        }
    }

    private PasswordInstructionsAndReloadLabels() throws Throwable {
        throw new Error();
    }

    static {
        field_b = "Enter a password for this account. Try to pick a strong password that can't easily be guessed.";
        field_c = 0;
        field_a = "Reload game";
    }
}
