/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CenterCameraOnMinerAction implements MineEditorAction {
    static java.applet.Applet field_d;
    static String field_a;
    static SoftwareMesh[] field_b;
    static ArchiveNetworkClient field_c;

    public final String getEditorActionLabel(byte param0) {
        int var2 = -82 % ((-33 - param0) / 62);
        return "Scroll Camera to Player";
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_d = null;
        field_b = null;
        field_c = null;
        if (param0 < 87) {
          field_c = (ArchiveNetworkClient) null;
        }
    }

    public final void activateEditorAction(boolean param0) {
        if (param0) {
          CenterCameraOnMinerAction.clearStaticReferences(-107);
          ClientException.field_d = 0;
          MembershipExpansionPanel.field_i = true;
          return;
        }
        ClientException.field_d = 0;
        MembershipExpansionPanel.field_i = true;
    }

    final static Boolean takeEmailAvailabilityResponse(int param0) {
        int var2 = 10 % ((param0 - 16) / 60);
        Boolean var1 = IsaacRandom.field_a;
        IsaacRandom.field_a = null;
        return var1;
    }

    static {
        field_a = "Press <img=20> to close.";
    }
}
