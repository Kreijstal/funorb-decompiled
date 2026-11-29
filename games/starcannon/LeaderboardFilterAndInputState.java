/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LeaderboardFilterAndInputState {
    boolean field_e;
    static String[] field_b;
    static KeyboardInput field_c;
    String field_a;
    static volatile int field_d;
    String field_f;

    final static void initializeArchiveServices(int param0, int param1, PlatformTaskDispatcher param2, int param3, int param4, int param5, int param6, String param7, int param8) {
        try {
          AccountNameNormalization.field_b = param7;
          int var9_int = 22 / ((param4 + 10) / 56);
          LoginAccountCreationResources.field_b = param1;
          ResizableModalDialog.field_M = param6;
          ReflectionCheckRequest.field_s = param8;
          PowerOrbAndMembershipResources.field_e = param5;
          ContactListEntry.field_fb = param0;
          DirectByteStorage.field_f = param2;
          SecondaryNodeDequeIterator.field_b = param3;
          SecondaryNodeQueueWithCursor.field_b = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          ScoreSubmissionAndVictoryText.field_j = new DiskCacheWorker(param2);
          LoginScreenState.field_b = new ArchiveSourceManager(SecondaryNodeQueueWithCursor.field_b, ScoreSubmissionAndVictoryText.field_j);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "hj.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ',' + param8 + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        field_c = null;
        field_b = null;
        if (param0 >= -23) {
          field_d = -20;
        }
    }

    static {
        field_b = new String[]{"All scores", "My scores", "Best each"};
        field_d = -1;
        field_c = new KeyboardInput();
    }
}
