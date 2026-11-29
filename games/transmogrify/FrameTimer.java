/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FrameTimer {
    static byte[] field_c;
    static int field_a;
    static long field_b;

    abstract void resetTiming(int param0);

    abstract int advanceTicks(long param0, int param1);

    abstract long getDelayMillis(int param0);

    final int waitAndCountTicks(byte param0, long param1) {
        int var4 = 27 / ((-40 - param0) / 61);
        long var5 = this.getDelayMillis(0);
        if (var5 <= 0L) {
          return this.advanceTicks(param1, -122);
        }
        NineSliceSpriteRenderer.sleepMillis(var5, -114);
        return this.advanceTicks(param1, -122);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          field_c = (byte[]) null;
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static void rebuildAccountLoginDialog(int param0, boolean param1, String param2, boolean param3) {
        try {
          PendingServiceAcknowledgement.resetAccountDialogState((byte) -87);
          ResourceArchive.field_f.closeAllDialogs(31410);
          AppletLinksAndLoginPanel.field_a = new LoginPanel(ValidationStatusWidget.field_F, (String) null, AccountInputAndLoginState.field_d, param3, param1);
          LogoPoseCalculator.field_d = new StandardContentDialog(ResourceArchive.field_f, AppletLinksAndLoginPanel.field_a);
          ResourceArchive.field_f.showDialog((UiWidget) (LogoPoseCalculator.field_d), (byte) -71);
          int var4_int = 70 % ((param0 - 41) / 32);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "td.K(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void insertNodeBefore(IntrusiveNode param0, byte param1, IntrusiveNode param2) {
        try {
          if (param2.previous != null) {
            param2.unlink(5);
          }
          int var3_int = 8 % ((param1 - 51) / 40);
          param2.next = param0;
          param2.previous = param0.previous;
          param2.previous.next = param2;
          param2.next.previous = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "td.L(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
