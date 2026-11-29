/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailLoginCredentials extends LoginCredentials {
    private String field_a;
    private String field_b;
    static volatile boolean field_c;
    static FullscreenNoticeType field_d;
    static String field_e;

    public static void resetStaticState(int param0) {
        field_d = null;
        if (param0 >= -24) {
          field_c = true;
          field_e = null;
          return;
        }
        field_e = null;
    }

    final LoginCredentialKind getCredentialKind(int param0) {
        if (param0 != 10277) {
          this.field_a = (String) null;
          return CrossCheckboxPainter.field_b;
        }
        return CrossCheckboxPainter.field_b;
    }

    EmailLoginCredentials(String param0, String param1) {
        try {
          this.field_a = param1;
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "hh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void resetArchiveSocketRetryCounters(int param0) {
        AchievementNotification.field_h.field_b = 0;
        if (param0 != 24060) {
          EmailLoginCredentials.resetArchiveSocketRetryCounters(-57);
          AchievementNotification.field_h.field_n = 0;
          return;
        }
        AchievementNotification.field_h.field_n = 0;
    }

    final void writeCredentialPayload(PacketBuffer param0, int param1) {
        try {
          param0.writePrefixedString(false, this.field_b);
          if (param1 != 27557) {
            PacketBuffer var4 = (PacketBuffer) null;
            this.writeCredentialPayload((PacketBuffer) null, 15);
          }
          param0.writeBase38String((byte) -127, this.field_a);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "hh.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_c = true;
        field_d = new FullscreenNoticeType();
        field_e = "MY HISCORES";
    }
}
