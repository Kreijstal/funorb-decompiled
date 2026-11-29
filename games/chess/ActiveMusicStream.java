/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ActiveMusicStream extends IntrusiveNode {
    static LobbyWidget field_j;
    IntrusiveNode field_n;
    PcmSampleStream field_k;
    int field_o;
    static String field_l;
    static int field_m;

    final static boolean isValidCalendarDay(int param0, int param1, int param2, int param3) {
        if (param1 < 0) {
          return false;
        }
        if (param1 > 11) {
          return false;
        }
        if (param2 != -25042) {
          ActiveMusicStream.isValidCalendarDay(-77, 46, -60, -41);
          if (param0 < 1) {
            return false;
          }
          if (UiWidget.getDaysInMonth(param3, param1, param2 ^ -16806) >= param0) {
            return true;
          }
          return false;
        }
        if (param0 < 1) {
          return false;
        }
        if (UiWidget.getDaysInMonth(param3, param1, param2 ^ -16806) >= param0) {
          return true;
        }
        return false;
    }

    public static void clearActiveMusicStreamSupportReferences(int param0) {
        field_j = null;
        field_l = null;
        if (param0 != -2) {
          ActiveMusicStream.isValidCalendarDay(125, 104, 87, -12);
        }
    }

    ActiveMusicStream(PcmSampleStream param0, IntrusiveNode param1) {
        try {
          this.field_k = param0;
          this.field_o = param0.getTargetVolume();
          this.field_n = param1;
          this.field_k.setVolume(this.field_o * AlphaWidgetContainer.field_S / 80);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "tn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_l = "Add friend";
    }
}
