/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateAccountIdCredentials extends AccountIdCredentials {
    static String field_o;
    static DraggableWidgetContainer field_n;
    static byte[] field_m;
    static long field_l;

    final static Sprite buildFirstDecodedRgbSprite(int param0) {
        int var4_int = 0;
        Sprite var4 = null;
        int var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var1 = StandardContentDialog.field_ab[0] * SpriteDecodeAndCanvasSupport.field_c[0];
        byte[] var2 = GameSocketAndFontSupport.field_b[0];
        int[] var3 = new int[var1];
        if (param0 >= 55) {
          for (var4_int = 0; var1 > var4_int; var4_int++) {
            var3[var4_int] = LoginCredentialKind.field_d[BufferedRandomAccessFile.bitwiseAnd(255, (int) var2[var4_int])];
          }
          var4 = new Sprite(ByteArrayPoolSupport.field_d, LoginNoticeAndSpriteState.field_a, ValidatedTextField.field_P[0], AchievementQueueAndSpriteState.field_b[0], SpriteDecodeAndCanvasSupport.field_c[0], StandardContentDialog.field_ab[0], var3);
          VineDistanceConstraint.clearDecodedSpriteBuffers(-112);
          return var4;
        }
        return (Sprite) null;
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -74 / ((73 - param0) / 39);
        field_o = null;
        field_n = null;
        field_m = null;
    }

    final LoginCredentialKind getCredentialKind(boolean param0) {
        if (param0) {
          field_o = (String) null;
          return SignInPromptTextSupport.field_e;
        }
        return SignInPromptTextSupport.field_e;
    }

    AlternateAccountIdCredentials(long param0, String param1) {
        super(param0, param1);
    }

    final static StringBuilder resizeBuilderWithPadding(StringBuilder param0, int param1, int param2, char param3) {
        int var5 = 0;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var6 = 0;
        StringBuilder stackIn_3_0 = null;
        StringBuilder stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var4_int = param0.length();
          param0.setLength(param1);
          if (param2 > -22) {
            stackIn_3_0 = (StringBuilder) null;
            return stackIn_3_0;
          }
          for (var5 = var4_int; param1 > var5; var5++) {
            param0.setCharAt(var5, param3);
          }
          stackIn_8_0 = (StringBuilder) (param0);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("od.A(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_o = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
        field_m = new byte[520];
    }
}
