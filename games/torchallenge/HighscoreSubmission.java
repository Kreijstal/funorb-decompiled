/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreSubmission extends IntrusiveNode {
    static IntrusiveDeque field_q;
    int field_o;
    int field_l;
    long field_x;
    int field_t;
    int field_s;
    int field_i;
    static String[] field_n;
    static Sprite[] field_p;
    int field_j;
    static ResourceArchive field_r;
    static EmailAvailabilityResult field_k;
    int[] field_w;
    int field_v;
    static String[] field_u;
    static TowerLevelSession field_m;
    static long field_y;

    public static void clearStaticReferences(int param0) {
        if (param0 == 65535) {
          field_p = null;
          field_q = null;
          field_n = null;
          field_r = null;
          field_k = null;
          field_u = null;
          field_m = null;
          return;
        }
        field_p = (Sprite[]) null;
        field_p = null;
        field_q = null;
        field_n = null;
        field_r = null;
        field_k = null;
        field_u = null;
        field_m = null;
    }

    final static void writeRankingQuery(byte param0, int param1, RankingQuery param2) {
        IsaacPacketBuffer var3 = null;
        try {
          var3 = TooltipAndWidgetTheme.field_s;
          var3.writeCipheredOpcode(25, param1);
          if (param0 <= 17) {
            RankingQuery var4 = (RankingQuery) null;
            HighscoreSubmission.writeRankingQuery((byte) -117, 1, (RankingQuery) null);
          }
          var3.writeByte(param2.field_k, (byte) 122);
          var3.writeByte(param2.field_m, (byte) 122);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ji.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    HighscoreSubmission(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        int fieldTemp$0 = 0;
        try {
          this.field_j = param5;
          this.field_v = param4;
          this.field_w = param6;
          this.field_i = param3;
          fieldTemp$0 = LoadingStatusAndSavePackets.field_a;
          LoadingStatusAndSavePackets.field_a = LoadingStatusAndSavePackets.field_a + 1;
          this.field_l = fieldTemp$0 & 65535;
          this.field_t = param1;
          this.field_o = param0;
          this.field_s = param2;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ji.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_u = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
        field_q = new IntrusiveDeque();
    }
}
