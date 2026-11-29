/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChessPieceAndFontSupport {
    static String field_e;
    static NineSlicePanelSprites field_b;
    static QuickChatParameterType field_d;
    static int field_c;
    static RgbSprite field_h;
    static LobbyWidget[] field_i;
    static SoftwareModelMesh[] field_f;
    static int field_g;
    static String field_a;

    public static void clearStaticReferences(int param0) {
        field_h = null;
        field_d = null;
        field_a = null;
        if (param0 <= -43) {
          field_b = null;
          field_f = null;
          field_i = null;
          field_e = null;
          return;
        }
    }

    final static BinaryBitmapFont loadBitmapFontById(int param0, ResourceArchive param1, int param2, int param3, ResourceArchive param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        BinaryBitmapFont stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!EmailFormatValidator.decodeSpriteSheetFromArchive(param3, param0, param4, (byte) 83)) {
            return null;
          }
          var5_int = 9 % ((param2 - 19) / 53);
          stackIn_4_0 = AccountAndArchiveBootstrapSupport.createBitmapFontFromDecodedGlyphs(-1, param1.getFile(param3, param0, 5847));
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("ig.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    static {
        field_e = "Accept unrated rematch";
        field_c = 5;
        field_f = new SoftwareModelMesh[7];
        field_a = "<%0> has resigned.";
        field_d = new QuickChatParameterType(1, 2, 2, 0);
    }
}
