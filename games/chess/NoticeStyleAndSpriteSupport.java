/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NoticeStyleAndSpriteSupport {
    static String field_g;
    static String field_b;
    static long field_e;
    static FullscreenNoticeType field_a;
    static GameConnectionStage field_d;
    static RgbSprite[] field_c;
    static String field_f;

    final static IndexedSprite loadFirstIndexedSpriteById(int param0, int param1, int param2, ResourceArchive param3) {
        RuntimeException var4 = null;
        IndexedSprite stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!EmailFormatValidator.decodeSpriteSheetFromArchive(param2, param0, param3, (byte) 83)) {
            return null;
          }
          if (param1 != 3807) {
            field_b = (String) null;
          }
          stackIn_6_0 = QuickChatCacheSupport.takeFirstDecodedIndexedSprite(param1 ^ 3807);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("gi.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void configureNoticeFrameStyle(int param0, NineSlicePanelSprites param1, int param2, boolean param3, NineSlicePanelSprites param4, int param5) {
        try {
          MouseWheelInput.field_b = param5;
          if (param3) {
            NineSlicePanelSprites var7 = (NineSlicePanelSprites) null;
            NoticeStyleAndSpriteSupport.configureNoticeFrameStyle(-26, (NineSlicePanelSprites) null, 18, false, (NineSlicePanelSprites) null, 96);
          }
          IntrusiveNodeHashTable.field_i = param2;
          LobbyAndLogoSupport.field_b = param4;
          FullscreenAndMenuSupport.field_d = param1;
          ChessBoardAndScoreSupport.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "gi.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    public static void clearNoticeAndSpriteReferences(boolean param0) {
        field_f = null;
        if (param0) {
          field_g = null;
          field_a = null;
          field_c = null;
          field_b = null;
          field_d = null;
          return;
        }
        NineSlicePanelSprites var2 = (NineSlicePanelSprites) null;
        NoticeStyleAndSpriteSupport.configureNoticeFrameStyle(108, (NineSlicePanelSprites) null, -27, false, (NineSlicePanelSprites) null, -31);
        field_g = null;
        field_a = null;
        field_c = null;
        field_b = null;
        field_d = null;
    }

    static {
        field_b = "Please enter your date of birth to enable chat:";
        field_a = new FullscreenNoticeType();
        field_d = new GameConnectionStage();
        field_f = null;
    }
}
