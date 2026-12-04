/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyRosterAndAchievementLabels {
    static Sprite[] field_a;
    static boolean field_c;
    static int field_e;
    static String field_d;
    static int field_b;

    public static void a(int param0) {
        field_d = null;
        if (param0 != 26371) {
          LobbyRosterAndAchievementLabels.a((byte) 120);
          field_a = null;
          return;
        }
        field_a = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void a(byte param0) {
        wj.field_c = new String[kq.field_Jb];
        wj.field_c[16] = g.field_b;
        wj.field_c[21] = LabeledWidgetContainer.field_L;
        wj.field_c[17] = mm.field_b;
        wj.field_c[4] = ok.field_a;
        wj.field_c[9] = SocketConnector.field_d;
        wj.field_c[19] = DropTargetWidgetContainer.field_M;
        wj.field_c[6] = hm.field_B;
        wj.field_c[18] = bo.field_p;
        wj.field_c[11] = ie.field_Sb;
        wj.field_c[5] = TextLayout.field_a;
        wj.field_c[7] = EmailFormatValidator.field_l;
        wj.field_c[param0] = jp.field_j;
        wj.field_c[15] = pp.field_x;
        wj.field_c[20] = hr.field_z;
    }

    static {
        field_c = true;
        field_d = "No players";
    }
}
