/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginCredentialKind {
    int field_a;
    static int[] field_b;
    static String[][] field_g;
    static String field_f;
    static EmailValidationError field_d;
    static int field_e;
    static IntrusiveDeque field_c;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void clearSpriteDecodeBuffers(byte param0) {
        MusicPatchEnvelope.field_e = null;
        QuickChatParameterType.field_d = null;
        int var1 = 25 % ((-35 - param0) / 32);
        EmailLoginCredentials.field_e = null;
        SavedDataReadRequest.field_p = null;
        SpriteDecodeWidths.field_b = null;
        ClientException.field_b = (byte[][]) null;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        int var1 = -94 % ((param0 - 50) / 62);
        field_d = null;
        field_g = (String[][]) null;
        field_f = null;
        field_b = null;
    }

    LoginCredentialKind(int param0) {
        this.field_a = param0;
    }

    static {
        int var2 = 0;
        int var0;
        int var1;
        int var3;
        int var4;
        int var5;
        int var6;
        double var7;
        field_b = new int[36864];
        var0 = 96;
        var1 = 96;
        for (var2 = 0; var2 < field_b.length; var2++) {
          var3 = var2 / 192;
          var4 = -(192 * var3) + var2;
          var5 = var4 - var0;
          var6 = var3 - var1;
          var7 = 255.0 - 255.0 * Math.sqrt((double)(var6 * var6 + var5 * var5)) / (double)var0;
          field_b[var2] = (int)(0.5 + var7);
          if (field_b[var2] < 0) {
            field_b[var2] = 0;
          }
        }
        field_g = new String[][]{new String[]{"Oh dear, the seismograph had a little spike there. Too many of those and this volcano might just blow. Of course, that won't matter if you can get out in time! Keep an eye on your seismograph: it will give you a good idea of how stable the volcano is."}};
        field_f = "Loading extra data";
        field_e = 64;
        field_d = new EmailValidationError();
        field_c = new IntrusiveDeque();
    }
}
