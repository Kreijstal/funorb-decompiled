/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestState {
    static int field_a;
    static long field_b;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void configureNoticeFrameStyle(int param0, NineSliceFrame param1, int param2, int param3) {
        try {
          TallyExplosionOverlay.field_t = param3;
          MembershipBenefitsScreen.field_a = param1;
          if (param2 != 250) {
            NineSliceFrame var5 = (NineSliceFrame) null;
            AccountRequestState.configureNoticeFrameStyle(-59, (NineSliceFrame) null, -43, 103);
          }
          PlayerLevelStatistics.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "u.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_a = 250;
    }
}
