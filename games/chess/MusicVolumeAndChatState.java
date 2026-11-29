/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicVolumeAndChatState {
    static boolean field_c;
    static String field_d;
    static int field_e;
    static QuickChatParameterType field_b;
    static String field_a;

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_a = null;
        if (param0 >= -103) {
          return;
        }
        field_b = null;
    }

    final static void setMusicVolume(int param0, byte param1) {
        ActiveMusicStream var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = Chess.field_G;
        try {
          AlphaWidgetContainer.field_S = param0;
          FramedTextWidgetRenderer.field_a.setMasterVolume(AlphaWidgetContainer.field_S * 64 / 80, (byte) -100);
          var2 = (ActiveMusicStream) (AchievementNotification.field_n.beginBackward(-18110));
          while (var2 != null) {
            if (!var2.field_n.isLinked(20478)) {
              var2.unlink(-2193);
            } else {
              var2.field_k.setVolume(AlphaWidgetContainer.field_S * var2.field_o / 80);
            }
            var2 = (ActiveMusicStream) (AchievementNotification.field_n.nextBackward((byte) -119));
          }
          if (param1 >= 80) {
            return;
          }
          MusicVolumeAndChatState.setMusicVolume(-1, (byte) 64);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2_ref), "an.A(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_d = "To play a multiplayer game, please log in or create a free account.";
        field_c = false;
        field_b = new QuickChatParameterType(6, 0, 4, 2);
    }
}
