/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordFieldRenderer extends TextFieldFrameRenderer {
    static String field_L;
    static String field_N;
    static int field_H;
    static byte[][] field_K;
    static int field_M;
    static String field_J;
    static int field_I;

    PasswordFieldRenderer(int param0) {
        this(AccountUiAndPackedDataSupport.field_b, param0);
    }

    final String resolveDisplayText(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -29558) {
            field_J = (String) null;
          }
          stackIn_3_0 = FullscreenFocusCanvas.repeatCharacter((byte) 113, '*', param1.field_v.length());
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("hk.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_N = null;
        field_J = null;
        field_L = null;
        if (param0 != -42) {
          return;
        }
        field_K = (byte[][]) null;
    }

    final static RgbSprite[] createBorderedFrameSprites(int param0, int param1, int param2, int param3) {
        if (param1 == 1) {
          return LobbyAssetsAndRequests.createThreeColorFrameSprites(param2, 121, param3, 1, param0);
        }
        field_J = (String) null;
        return LobbyAssetsAndRequests.createThreeColorFrameSprites(param2, 121, param3, 1, param0);
    }

    private PasswordFieldRenderer(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    static {
        field_L = "This game is full.";
        field_N = "You have withdrawn your request to join.";
        field_J = "Offer unrated rematch";
        field_K = new byte[1000][];
        field_I = 640;
    }
}
