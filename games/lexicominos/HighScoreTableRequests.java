/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighScoreTableRequests {
    static int field_a;
    private static String field_z;

    final static HighScoreTable getOrRequestHighScoreTable(int param0, int param1, int param2, int param3, int param4) {
        HighScoreTable var5;
        int var6;
        HighScoreTable var5Lifetime1;
        var6 = Lexicominos.field_L ? 1 : 0;
        if (param1 > -55) {
          return (HighScoreTable) null;
        }
        var5 = (HighScoreTable) (CachedArchiveFactory.field_b.beginForward(true));
        while (var5 != null) {
          if (param4 == var5.field_h) {
            return var5;
          }
          var5 = (HighScoreTable) (CachedArchiveFactory.field_b.nextForward(2));
        }
        var5Lifetime1 = new HighScoreTable();
        var5Lifetime1.field_h = param4;
        var5Lifetime1.field_m = param0;
        var5Lifetime1.field_o = param2;
        CachedArchiveFactory.field_b.addLast(116, var5Lifetime1);
        CrossfadingMidiPcmStream.writeHighScoreTableRequest(var5Lifetime1, (byte) -121, param3);
        return var5Lifetime1;
    }

    static {
        field_z = "ud.A(";
        field_a = 0;
    }
}
