/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupAndAchievementQueries {
    static int field_a;

    final static PendingProgressReply queueAchievementQuery(int param0, int param1) {
        PendingProgressReply var2 = null;
        if (param0 == -5094) {
          var2 = new PendingProgressReply();
          ValidatedTextField.field_W.addLast(-112, var2);
          IndexedSpriteSheetLoader.writeAchievementProgressQuery(param1, (byte) -59);
          return var2;
        }
        return (PendingProgressReply) null;
    }

    final static void initializeStartupLogoAnimation(ResourceArchive param0, boolean param1, int param2, PcmStreamMixer param3) {
        try {
          StatefulSpriteWidgetRenderer.field_p = param2 * MatchingFieldValidator.getClientTickRate((byte) -106) / 1000;
          AchievementRecorder.decodeStartupLogoSound(param0, 23987);
          EditableTextField.loadStartupLogoMeshesAndMaterials(36, param0);
          StartupFrameResources.loadStartupFinalFrameSlices(param0, 3);
          if (!param1) {
            field_a = 106;
          }
          TextFieldValidator.initializeLogoRasterization(25536);
          LoginHandshakeStage.buildStartupLogoGlowSprite((byte) -84);
          StartupUiState.field_d = 0 - StatefulSpriteWidgetRenderer.field_p;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ab.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = 500;
    }
}
