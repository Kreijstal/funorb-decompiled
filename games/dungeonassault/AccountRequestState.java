/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestState {
    static String field_a;

    final static void initializeGameAudioOutputs(boolean param0, CrossfadingMidiPcmStream param1, int param2, int param3, java.awt.Component param4, int param5, int param6, PlatformTaskDispatcher param7) {
        try {
          AudioOutput.configureAudio(param2, param0, 10);
          int var8_int = 6 % ((-86 - param5) / 39);
          DecodedSpritePixelBuffers.field_n = AudioOutput.createOutput(param7, param4, 0, param3);
          AchievementIconEntry.field_n = AudioOutput.createOutput(param7, param4, 1, param6);
          IntrusiveNodeHashTable.field_j = new PcmStreamMixer();
          DialogMessagePane.field_U = param6;
          AchievementIconEntry.field_n.setRootStream(IntrusiveNodeHashTable.field_j);
          FullscreenFocusCanvas.field_b = param1;
          FullscreenFocusCanvas.field_b.setVolume(DelegatingCanvas.field_d, 256);
          DecodedSpritePixelBuffers.field_n.setRootStream(FullscreenFocusCanvas.field_b);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "af.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 0) {
          field_a = (String) null;
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void clearScreenWipeTransition(byte param0) {
        int[] var4 = null;
        int[] var1 = null;
        int[] var5 = null;
        int var6 = 0;
        int var2 = 0;
        int var3 = DungeonAssault.field_K;
        int[] var1Lifetime1;
        int var2Lifetime1;
        if (DiskArchiveRequest.field_G == null) {
          return;
        }
        try {
          DiskArchiveRequest.field_G = null;
          RoomDetailsTooltip.field_f = 0;
          if (param0 < 5) {
            AccountRequestState.clearStaticReferences(37);
          }
          if (DungeonRoomDefinitions.field_f) {
            CurrentRaidView.field_e.releaseScreenResources();
            DungeonRoomDefinitions.field_f = false;
            QuickChatPhraseDefinition.field_A = false;
            CurrentRaidView.field_e = null;
          }
          if (IntrusiveNodeHashTable.field_a) {
            DualLinkNode.field_i = new IntrusiveDeque();
            var4 = FrameTimer.field_c;
            var1 = var4;
            for (var2 = 0; var2 < 8; var2++) {
              var4[var2] = 0;
            }
            var5 = GrowableIntArray.field_e;
            var1Lifetime1 = var5;
            var6 = 0;
            var2Lifetime1 = var6;
            while (var6 < 8) {
              var5[var6] = 0;
              var6++;
            }
            IntrusiveNodeHashTable.field_a = false;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "af.B(" + param0 + ')');
        }
    }

    static {
        field_a = "Monster";
    }
}
