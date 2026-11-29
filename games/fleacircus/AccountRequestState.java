/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestState {
    static QuickChatParameterType field_d;
    static MusicTrack field_b;
    static int field_c;
    static int field_e;
    static BitPacketBuffer field_a;

    final static void setOptionalLoginText(int param0, String param1) {
        if (param0 < 107) {
          return;
        }
        try {
          MusicPatch.field_p = param1;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ae.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void openLoginDialogWithMode(boolean param0, byte param1) {
        if (param1 < 86) {
          field_a = (BitPacketBuffer) null;
          WhirlpoolHasher.openLoginForm(param0, false, -96);
          return;
        }
        WhirlpoolHasher.openLoginForm(param0, false, -96);
    }

    public static void releaseStatics(byte param0) {
        field_d = null;
        field_b = null;
        int var1 = 12 / ((19 - param0) / 58);
        field_a = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_d = new QuickChatParameterType(2, 4, 4, 0);
    }
}
