/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static int field_c;
    static NineSliceFrame field_a;
    static String field_b;

    final static void serviceAudioAndPruneStreams(byte param0) {
        TrackedSoundEffect var1 = null;
        int var2 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          StandardContentDialog.field_sb.serviceOutput();
          ModalDialogHost.field_J.serviceOutput();
          HighscoreTableRequest.field_k = HighscoreTableRequest.field_k - 1;
          if (param0 < 4) {
            field_c = -62;
          }
          if (HighscoreTableRequest.field_k == 0) {
            HighscoreTableRequest.field_k = 200;
            var1 = (TrackedSoundEffect) (GuestPlayConfirmationForm.field_O.beginForward(-11151));
            while (var1 != null) {
              if (!var1.field_o.isLinked(-1387)) {
                var1.unlink(-16175);
              }
              var1 = (TrackedSoundEffect) (GuestPlayConfirmationForm.field_O.nextForward(0));
            }
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ia.D(" + param0 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != 27174) {
          FullscreenNoticeType.serviceAudioAndPruneStreams((byte) 30);
        }
    }

    final static void snapshotPointerInputForFrame(int param0) {
        int var2 = 0;
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = DequeWidgetContainer.field_G;
        synchronized (var1) {
          LoginPacketMethod.field_a = ProgressDialog.field_mb;
          ClientFrameQueues.field_e = ClientFrameQueues.field_e + 1;
          ParticleTrail.field_c = ConfirmedEmailAvailabilityValidator.field_q;
          ClientPreferencesSupport.field_g = BeveledTextFieldPainter.field_u;
          var2 = -96 / ((27 - param0) / 56);
          ArchiveSourceManager.field_o = UsernameLoginCredentials.field_j;
          UsernameLoginCredentials.field_j = false;
          LevelArchiveSupport.field_f = GameProgressQuery.field_h;
          FullscreenStatusDialog.field_gb = RasterHighlightSupport.field_d;
          RegistrationAgreementPane.field_R = AchievementNotification.field_j;
          GameProgressQuery.field_h = 0;
        }
    }

    final static void configurePopupMenuFrame(NineSliceFrame param0, int param1, int param2, int param3) {
        ArchiveSourceManager.field_h = param2;
        ScriptFontResources.field_a = param0;
        if (param1 != 0) {
          return;
        }
        try {
          AchievementArtwork.field_d = param3;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ia.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_b = "Waiting for extra data";
    }
}
