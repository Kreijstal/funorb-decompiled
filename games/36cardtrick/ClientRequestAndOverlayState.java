/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientRequestAndOverlayState {
    static QuickChatDynamicCommand field_a;
    static int field_e;
    static AchievementProgressRequest field_d;
    static ClientProtocolPhase field_b;
    static int field_c;

    final static void configureOverlayFrameStyle(int param0, NineSliceFrame param1, byte param2, int param3) {
        try {
          AchievementSubmission.field_k = param0;
          if (param2 != -106) {
            field_b = (ClientProtocolPhase) null;
          }
          AchievementQueueAndOverlayResources.field_f = param1;
          ButtonSpritesAndOverlayState.field_d = param3;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ra.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_b = null;
        field_d = null;
        if (param0 != 250) {
          field_e = 70;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_e = 250;
        field_a = new QuickChatDynamicCommand(12, 0, 1, 0);
        field_c = 0;
    }
}
