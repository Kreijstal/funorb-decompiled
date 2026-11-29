/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MainMenuSpriteAndAccountReset {
    static Sprite field_a;

    final static void serviceAudioAndPruneSoundStreams(int param0) {
        FinalScoreAndPlayfieldState var1 = null;
        int var2 = 0;
        boolean stackIn_20_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        FinalScoreAndPlayfieldState var1Lifetime1;
        var2 = SolKnight.field_L ? 1 : 0;
        try {
          RichTextWidget.field_P.serviceOutput();
          StatefulWidgetTheme.field_r.serviceOutput();
          EditableTextField.field_M = EditableTextField.field_M - 1;
          if (param0 != 200) {
            MainMenuSpriteAndAccountReset.clearSharedMenuSprite((byte) -48);
          }
          if (EditableTextField.field_M == 0) {
            EditableTextField.field_M = 200;
            var1 = (FinalScoreAndPlayfieldState) (RegistrationTextAndFrameState.field_j.beginBackward((byte) 51));
            while (var1 != null) {
              if (!var1.field_m.isLinked(false)) {
                var1.unlink(param0 ^ 194);
              }
              var1 = (FinalScoreAndPlayfieldState) (RegistrationTextAndFrameState.field_j.nextBackward(-105));
            }
            if (null != PendingAchievementNotice.field_j) {
              var1Lifetime1 = (FinalScoreAndPlayfieldState) (PendingAchievementNotice.field_j.beginBackward((byte) 51));
              while (var1Lifetime1 != null) {
                if (!var1Lifetime1.field_m.isLinked(false)) {
                  var1Lifetime1.unlink(10);
                }
                var1Lifetime1 = (FinalScoreAndPlayfieldState) (PendingAchievementNotice.field_j.nextBackward(-46));
              }
            }
          }
          if (null != NameSuggestionsPanel.field_I) {
            stackIn_20_0 = NameSuggestionsPanel.field_I.isMidiReady(144);
            if (!stackIn_20_0) {
              FullscreenCanvasState.field_j = null;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1_ref), "ja.A(" + param0 + ')');
        }
    }

    final static void setMenuTextOffsets(int param0, int param1, byte param2) {
        if (param2 != -41) {
          return;
        }
        StatefulWidgetTheme.field_v = param0;
        TextArchiveAndMouseSupport.field_b = param1;
    }

    public static void clearSharedMenuSprite(byte param0) {
        field_a = null;
        if (param0 != -43) {
          MainMenuSpriteAndAccountReset.serviceAudioAndPruneSoundStreams(70);
        }
    }

    final static void clearMeshFaceDepthBuckets(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = SolKnight.field_L ? 1 : 0;
        try {
          var5 = DiskArchiveRequest.field_t;
          var1 = var5;
          var2 = param0;
          var3 = var5.length;
          while (var2 < var3) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1_ref), "ja.D(" + param0 + ')');
        }
    }

    static {
    }
}
