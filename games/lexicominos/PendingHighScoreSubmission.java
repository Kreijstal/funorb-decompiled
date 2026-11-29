/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingHighScoreSubmission extends IntrusiveNode {
    int field_j;
    int field_l;
    int[] field_m;
    long field_h;
    int field_k;
    static String field_p;
    static RgbSprite field_n;
    static int field_r;
    int field_o;
    int field_s;
    int field_q;
    int field_i;

    final static EmailValidationError validateEmailDomainLabel(int param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        int var4 = 0;
        int var5 = 0;
        EmailValidationError stackIn_4_0 = null;
        EmailValidationError stackIn_7_0 = null;
        EmailValidationError stackIn_16_0 = null;
        EmailValidationError stackIn_20_0 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var5 = Lexicominos.field_L ? 1 : 0;
        try {
          var2_int = param1.length();
          if (var2_int == 0) {
            stackIn_4_0 = UiWidget.field_k;
            return stackIn_4_0;
          }
          if (param0 < var2_int) {
            stackIn_7_0 = PendingAchievementQuery.field_l;
            return stackIn_7_0;
          }
          for (var3 = 0; var2_int > var3; var3++) {
            var4 = param1.charAt(var3);
            if (var4 == 45) {
              if (0 == var3 ||
                var3 == -1 + var2_int) {
                stackIn_16_0 = QuickChatPhraseLoader.field_a;
                return stackIn_16_0;
              }
            } else {
              if (-1 == NetworkArchiveRequest.field_y.indexOf(var4)) {
                stackIn_20_0 = QuickChatPhraseLoader.field_a;
                return stackIn_20_0;
              }
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("nc.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 67 % ((param0 - 1) / 43);
        field_p = null;
        field_n = null;
    }

    PendingHighScoreSubmission(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        int fieldTemp$0 = 0;
        try {
          this.field_q = param3;
          this.field_s = param5;
          fieldTemp$0 = MidiPcmStream.field_B;
          MidiPcmStream.field_B = MidiPcmStream.field_B + 1;
          this.field_j = fieldTemp$0 & 65535;
          this.field_i = param2;
          this.field_o = param4;
          this.field_m = param6;
          this.field_l = param1;
          this.field_k = param0;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "nc.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_p = null;
    }
}
