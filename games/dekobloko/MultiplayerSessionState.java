/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MultiplayerSessionState extends HashNode {
    static boolean booleanState0042;
    static String stringState0163;
    static int[] integerArrayState0043;
    static String stringState0164;
    int integerState0218;
    byte[] byteArrayState0007;

    public static void clearStaticReferences(byte byteArgument1) {
        stringState0163 = null;
        if (byteArgument1 != -74) {
          MultiplayerSessionState.clearStaticReferences((byte) -12);
          stringState0164 = null;
          integerArrayState0043 = null;
          return;
        }
        stringState0164 = null;
        integerArrayState0043 = null;
    }

    private MultiplayerSessionState() throws Throwable {
        throw new Error();
    }

    static {
        stringState0163 = "Continue";
    }
}
