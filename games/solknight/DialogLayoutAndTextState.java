/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogLayoutAndTextState {
    static Archive field_b;
    static ClientProtocolPhaseAndLevelState field_f;
    static int field_e;
    static int field_a;
    static String field_d;
    static int field_c;

    public static void clearStaticReferences(boolean param0) {
        field_f = null;
        field_b = null;
        field_d = null;
        if (param0) {
          field_b = (Archive) null;
        }
    }

    final static Sprite rotateSpriteQuarterTurn(Sprite param0, int param1) {
        int var3 = 0;
        int var4 = 0;
        RuntimeException var2 = null;
        int var5 = 0;
        Sprite var6 = null;
        Sprite stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = SolKnight.field_L ? 1 : 0;
        try {
          var6 = new Sprite(param0.field_t, param0.field_p);
          var6.field_q = param0.field_r;
          var6.field_s = param0.field_q - param0.field_p - param0.field_n;
          var6.field_r = param0.field_q;
          var6.field_n = param0.field_s;
          for (var3 = param1; var3 < var6.field_t; var3++) {
            for (var4 = 0; var4 < var6.field_p; var4++) {
              var6.field_v[var6.field_p * var3 + var4] = param0.field_v[var3 + (param0.field_t - 1 - var4) * param0.field_p];
            }
          }
          stackIn_8_0 = var6;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("wc.B(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_f = new ClientProtocolPhaseAndLevelState();
        field_e = 480;
        field_a = 256;
        field_d = "More suggestions";
    }
}
