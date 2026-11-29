/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreSubmission extends IntrusiveNode {
    static String field_u;
    int field_g;
    int field_r;
    int field_m;
    int field_k;
    static volatile int field_p;
    static RgbSprite field_i;
    int field_n;
    static String field_s;
    int[] field_o;
    int field_t;
    static int field_l;
    static String field_j;
    int field_f;
    static BufferedRandomAccessFile field_q;
    long field_h;

    final static boolean isAllowedDisplayNameCharacter(char param0, int param1) {
        if (Character.isISOControl(param0)) {
          return false;
        }
        if (QuickChatPhraseLoader.isAsciiLetterOrDigit(false, param0)) {
          return true;
        }
        if (param1 != -22118) {
          field_l = -96;
          if (param0 == 45) {
            return true;
          }
          if (param0 == 160) {
            return true;
          }
          if (param0 == 32) {
            return true;
          }
          if (param0 != 95) {
            return false;
          }
          return true;
        }
        if (param0 == 45) {
          return true;
        }
        if (param0 == 160) {
          return true;
        }
        if (param0 == 32) {
          return true;
        }
        if (param0 != 95) {
          return false;
        }
        return true;
    }

    public static void clearStaticReferences(boolean param0) {
        field_j = null;
        field_q = null;
        field_u = null;
        if (!param0) {
          field_s = null;
          field_i = null;
          return;
        }
        HighscoreSubmission.clearStaticReferences(true);
        field_s = null;
        field_i = null;
    }

    HighscoreSubmission(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        int fieldTemp$0 = 0;
        try {
          this.field_k = param1;
          this.field_r = param5;
          fieldTemp$0 = GameOutputPacketState.field_a;
          GameOutputPacketState.field_a = GameOutputPacketState.field_a + 1;
          this.field_t = fieldTemp$0 & 65535;
          this.field_g = param0;
          this.field_o = param6;
          this.field_m = param3;
          this.field_f = param4;
          this.field_n = param2;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "vg.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_p = 0;
        field_u = "Waiting for sound effects";
        field_s = "Resume Game";
        field_j = "Please check if address is correct";
    }
}
