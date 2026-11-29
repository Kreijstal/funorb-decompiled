/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static String field_g;
    static boolean field_d;
    static ModalDialogHost field_b;
    static IntrusiveDeque field_a;
    static Sprite[] field_e;
    static PcmStreamMixer field_f;
    static int field_c;

    abstract byte[] takeGroupData(int param0, boolean param1);

    final static int sinFixed2048(int param0, int param1) {
        if (param1 != 2047) {
          field_f = (PcmStreamMixer) null;
          return RasterProjectionTables.field_b[param0 & 2047];
        }
        return RasterProjectionTables.field_b[param0 & 2047];
    }

    public static void clearArchiveProviderReferences(byte param0) {
        field_f = null;
        if (param0 == 13) {
          field_b = null;
          field_g = null;
          field_a = null;
          field_e = null;
          return;
        }
        ArchiveProvider.sinFixed2048(-127, 29);
        field_b = null;
        field_g = null;
        field_a = null;
        field_e = null;
    }

    final static void resendPendingShortValueRequests(int param0, int param1) {
        RuntimeException var2 = null;
        int var3 = 0;
        ReflectionReplyAndUiResources var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = StarCannon.field_A;
        try {
          var4 = (ReflectionReplyAndUiResources) (PowerupDescriptionsAndTypes.field_f.beginForward(-3905));
          while (var4 != null) {
            UtcCalendarAndPacketHelpers.writeShortValueRequest(param1, 121, var4);
            var4 = (ReflectionReplyAndUiResources) (PowerupDescriptionsAndTypes.field_f.nextForward(-16913));
          }
          if (param0 > 32) {
            return;
          }
          field_d = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "ti.B(" + param0 + ',' + param1 + ')');
        }
    }

    abstract int getGroupRequestProgressPercent(int param0, boolean param1);

    abstract ArchiveIndex loadIndex(byte param0);

    static {
        field_g = "Connection timed out. Please try using a different server.";
        field_d = false;
        field_c = -1;
    }
}
