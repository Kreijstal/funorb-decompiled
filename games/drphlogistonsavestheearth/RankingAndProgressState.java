/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RankingAndProgressState {
    static BufferedRandomAccessFile[] field_d;
    static String field_b;
    static int[] field_i;
    static RgbSprite[][] field_a;
    static String field_h;
    static int field_g;
    static String field_c;
    static String field_e;
    static String field_f;

    final static void queueAndSendProgressUpdate(int param0, GameProgressUpdate param1, int param2) {
        try {
          if (param2 != -11659) {
            GameProgressUpdate var4 = (GameProgressUpdate) null;
            RankingAndProgressState.queueAndSendProgressUpdate(-11, (GameProgressUpdate) null, 100);
          }
          LevelProjectile.field_A.addLast(param1, 255);
          LogoSpecularTable.writeProgressUpdatePacket(-121, param1, param0);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "rc.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearRankingAndProgressReferences(int param0) {
        field_c = null;
        field_i = null;
        if (param0 == 2) {
          field_b = null;
          field_e = null;
          field_f = null;
          field_d = null;
          field_a = (RgbSprite[][]) null;
          field_h = null;
          return;
        }
        GameProgressUpdate var2 = (GameProgressUpdate) null;
        RankingAndProgressState.queueAndSendProgressUpdate(-111, (GameProgressUpdate) null, 118);
        field_b = null;
        field_e = null;
        field_f = null;
        field_d = null;
        field_a = (RgbSprite[][]) null;
        field_h = null;
    }

    static {
        field_b = "Log in";
        field_a = new RgbSprite[9][2];
        field_g = 0;
        field_h = "Unfortunately your configuration doesn't support fullscreen mode.";
        field_c = "Email: ";
        field_f = "Orb points: <%0>";
    }
}
