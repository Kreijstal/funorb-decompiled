/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LogoIntroAndResourceState extends IntrusiveNode {
    int field_m;
    static int field_e;
    int field_h;
    int field_i;
    int field_l;
    int field_n;
    static AccountRequestState field_j;
    static int field_g;
    static QuickChatPhraseArchive field_f;
    int field_k;

    final static boolean hasFinishedLogoIntro(byte param0) {
        if (param0 != -5) {
          return true;
        }
        return 250 < SoftwareRendererThreadContext.field_c ? true : false;
    }

    public static void resetStaticState(int param0) {
        field_j = null;
        if (param0 != 250) {
          field_e = -101;
          field_f = null;
          return;
        }
        field_f = null;
    }

    private LogoIntroAndResourceState() throws Throwable {
        throw new Error();
    }

    static {
        field_j = new AccountRequestState();
    }
}
