/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailValidationError {
    static int[] field_a;
    static String field_b;

    final static HighScoreTableRequest getOrRequestHighScoreTable(int param0, int param1, int param2, int param3, int param4) {
        Object var5;
        HighScoreTableRequest var5_ref;
        int var6;
        HighScoreTableRequest var7;
        HighScoreTableRequest var8;
        HighScoreTableRequest var5_refLifetime1;
        HighScoreTableRequest var5_refLifetime2;
        var5 = null;
        var6 = CrazyCrystals.field_B;
        if (param1 >= 114) {
          var5_ref = (HighScoreTableRequest) (RasterStateSupport.field_d.beginForward(32073));
          while (var5_ref != null) {
            if (param0 == var5_ref.field_g) {
              return var5_ref;
            }
            var5_ref = (HighScoreTableRequest) (RasterStateSupport.field_d.nextForward(false));
          }
          var7 = new HighScoreTableRequest();
          var7.field_j = param4;
          var7.field_h = param3;
          var7.field_g = param0;
          RasterStateSupport.field_d.addLast(0, var7);
          BufferedSocket.writeHighScoreTableRequest(var7, param2, false);
          return var7;
        }
        field_b = (String) null;
        var5_refLifetime1 = (HighScoreTableRequest) (RasterStateSupport.field_d.beginForward(32073));
        while (var5_refLifetime1 != null) {
          if (param0 == var5_refLifetime1.field_g) {
            return var5_refLifetime1;
          }
          var5_refLifetime1 = (HighScoreTableRequest) (RasterStateSupport.field_d.nextForward(false));
        }
        var8 = new HighScoreTableRequest();
        var5_refLifetime2 = var8;
        var8.field_j = param4;
        var8.field_h = param3;
        var8.field_g = param0;
        RasterStateSupport.field_d.addLast(0, var8);
        BufferedSocket.writeHighScoreTableRequest(var8, param2, false);
        return var8;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_b = null;
        if (param0 < 102) {
          EmailValidationError.clearStaticReferences((byte) 44);
        }
    }

    static {
        field_a = new int[8192];
        field_b = "Push the rock to kill this spider.";
    }
}
