/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FriendListAndLoginState {
    static String field_b;
    static SecondaryNodeHashTable field_a;
    static int field_c;

    final static boolean isGuestOrMembershipUnavailable(byte param0) {
        if (param0 != 123) {
          return true;
        }
        if (GuestPlayState.isGuestPlay((byte) 111)) {
          return true;
        }
        if (StartupMeshAndSettingsSupport.field_b > 0) {
          return false;
        }
        return true;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -27) {
          FriendListAndLoginState.clearStaticReferences((byte) -109);
          field_b = null;
          field_a = null;
          return;
        }
        field_b = null;
        field_a = null;
    }

    static {
        field_b = "achievements to collect";
    }
}
