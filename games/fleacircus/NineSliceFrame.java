/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceFrame {
    static int field_b;
    private RgbSprite[] field_a;

    final void draw(int param0, int param1, int param2, int param3, int param4) {
        RegistrationAgreementPane.drawNineSliceFrame(param4, this.field_a, 96, param0, param3, param2);
        if (param1 != 0) {
          field_b = 91;
        }
    }

    final static void showOnlineLoginFromOfflineMode(int param0) {
        if (!PcmResampler.field_f) {
          throw new IllegalStateException();
        }
        IncomingPacketSupport.field_c = true;
        AccountRequestState.openLoginDialogWithMode(true, (byte) 119);
        if (param0 == 500) {
          HighscoreSubmission.field_t = 0;
          return;
        }
        field_b = 26;
        HighscoreSubmission.field_t = 0;
    }

    NineSliceFrame(RgbSprite[] param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "qc.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = 500;
    }
}
