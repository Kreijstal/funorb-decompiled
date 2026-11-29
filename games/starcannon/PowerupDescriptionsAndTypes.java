/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PowerupDescriptionsAndTypes {
    static IntrusiveDeque field_f;
    static BinaryBitmapFont field_b;
    static int field_e;
    static boolean field_a;
    static int field_d;
    static String field_c;

    final static PowerupType[] listPowerupTypes(int param0) {
        if (param0 == -23508) {
          return new PowerupType[]{ReflectionCheckRequest.field_m, NetworkGameClient.field_m, ModalDialog.field_D, IntrusiveNode.field_e, PowerOrbAndMembershipResources.field_a, IntHashTable.field_b, PowerupAndPendingRequests.field_a, Windows1252AndPowerupState.field_d, KeyboardInput.field_f, BrowserCookieAndGameResources.field_d, ViewportSizingController.field_j, DialogFrameAndLogoTiming.field_a, AsyncUrlDownload.field_i, AgeAndAchievementMenuResources.field_a};
        }
        return (PowerupType[]) null;
    }

    public static void clearPowerupSupportReferences(int param0) {
        field_f = null;
        field_c = null;
        field_b = null;
        if (param0 != -1) {
          PowerupDescriptionsAndTypes.listPowerupTypes(33);
        }
    }

    static {
        field_f = new IntrusiveDeque();
        field_e = -1;
        field_c = "EXTRA LIFE - Provides an extra rewind module to the Nova Ray as a backup if the shields fail.  Each module can only be used once though.";
    }
}
