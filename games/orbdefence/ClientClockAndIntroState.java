/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientClockAndIntroState {
    static int[] field_a;
    static ClientNoticeText field_d;
    static int field_b;
    static volatile int field_c;

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        long var1 = System.currentTimeMillis();
        int var3 = 127 % ((43 - param0) / 60);
        if (TickSliderPainter.field_e <= var1) {
          TickSliderPainter.field_e = var1;
          return var1 + Bzip2State.field_F;
        }
        Bzip2State.field_F = Bzip2State.field_F + (TickSliderPainter.field_e - var1);
        TickSliderPainter.field_e = var1;
        return var1 + Bzip2State.field_F;
    }

    public static void resetStaticState(int param0) {
        field_a = null;
        if (param0 != -5046) {
          field_b = 20;
          field_d = null;
          return;
        }
        field_d = null;
    }

    final static void returnToLoginAfterGuestPlay(byte param0) {
        if (!PendingRankingRequest.field_k) {
          throw new IllegalStateException();
        }
        if (param0 > 7) {
          GuestLoginAndTutorialState.field_b = true;
          LoginDialogSupport.showLoginDialog(67, true);
          TextFieldValidator.field_k = 0;
          return;
        }
    }

    static {
        field_a = new int[128];
        field_d = new ClientNoticeText();
        field_c = 0;
    }
}
