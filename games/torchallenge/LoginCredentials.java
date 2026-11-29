/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static ModalDialogHost field_b;
    static String[] field_a;

    final static boolean isBitSet(int param0, int param1, int param2) {
        if (param2 <= 112) {
          field_a = (String[]) null;
        }
        if (0 != (1 << param0 & param1)) {
          return true;
        }
        return false;
    }

    abstract void writeCredentials(PacketBuffer param0, int param1);

    final static void tickTransientEffectTimers(boolean param0) {
        int var1_int = 0;
        int var2 = 0;
        int[] dupTemp$1 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          for (var1_int = 0; 8 > var1_int; var1_int++) {
            for (var2 = 0; var2 < 3; var2++) {
              if (ClientTimingAndPlayback.field_c[var1_int][var2][4] > 0) {
                dupTemp$1 = ClientTimingAndPlayback.field_c[var1_int][var2];
                dupTemp$1[4] = dupTemp$1[4] - 1;
              }
            }
          }
          if (!param0) {
            field_b = (ModalDialogHost) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "t.J(" + param0 + ')');
        }
    }

    final static void initializeGameMenuLabels(int param0) {
        AsyncUrlDownload.field_c = new String[37][];
        AsyncUrlDownload.field_c[5] = new String[]{ImageProducerRasterBuffer.field_o};
        AsyncUrlDownload.field_c[13] = new String[]{LoopingSoundAndInputSupport.field_f};
        AsyncUrlDownload.field_c[14] = new String[]{LoginAndClientSupport.field_b};
        AsyncUrlDownload.field_c[7] = new String[]{ButtonSpriteRenderer.field_w};
        AsyncUrlDownload.field_c[15] = new String[]{AccountServiceResult.field_f};
        int var1 = 106 / ((31 - param0) / 53);
        AsyncUrlDownload.field_c[16] = new String[]{DualLinkNodeHashTable.field_b};
        AsyncUrlDownload.field_c[4] = new String[]{MouseWheelInput.field_b};
        AsyncUrlDownload.field_c[2] = new String[]{LoginAndHighscoreState.field_e};
        AsyncUrlDownload.field_c[6] = new String[]{ImageProducerRasterBuffer.field_o};
        AsyncUrlDownload.field_c[0] = new String[]{ModalDialogHost.field_M};
        AsyncUrlDownload.field_c[12] = new String[]{DequeWidgetContainer.field_H};
        AsyncUrlDownload.field_c[3] = new String[]{DebouncedFieldValidator.field_g};
        AsyncUrlDownload.field_c[1] = new String[]{SavedGameLoadRequest.field_i};
        AsyncUrlDownload.field_c[11] = new String[]{ResourceArchive.field_d};
        AsyncUrlDownload.field_c[17] = new String[]{GameOverlayController.field_e};
        AsyncUrlDownload.field_c[20] = new String[]{NoticeAndArchiveSupport.field_f, ContactAndAchievementSupport.field_q};
        AsyncUrlDownload.field_c[31] = new String[]{ReflectionCheckRequest.field_i, ShortValueRequest.field_n};
        AsyncUrlDownload.field_c[18] = new String[]{ClientClockAndInterfaceSupport.field_a};
        AsyncUrlDownload.field_c[19] = new String[]{DebouncedFieldValidator.field_d};
        AsyncUrlDownload.field_c[36] = new String[]{MenuAndAccountSupport.field_a};
        AsyncUrlDownload.field_c[29] = new String[]{LinkTextRenderer.field_a[1]};
        AsyncUrlDownload.field_c[30] = new String[]{LinkTextRenderer.field_a[2]};
        AsyncUrlDownload.field_c[28] = new String[]{LinkTextRenderer.field_a[0]};
        AsyncUrlDownload.field_c[10] = new String[]{MidiNoteMask.field_j[2]};
        AsyncUrlDownload.field_c[9] = new String[]{MidiNoteMask.field_j[1]};
        AsyncUrlDownload.field_c[8] = new String[]{MidiNoteMask.field_j[0]};
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        int var1 = -33 % ((-11 - param0) / 32);
    }

    abstract LoginCredentialKind getCredentialKind(boolean param0);

    final static String getQueuedAccountPagePath(int param0) {
        int var1 = -94 / ((46 - param0) / 33);
        return WidgetStyleProperties.field_P;
    }

    final static void advanceStartupIntroTick(int param0) {
        if (0 - RosterEntryAndVolumeSupport.field_h != IndexedSpriteState.field_c &&
          IndexedSpriteState.field_c == 250 - RosterEntryAndVolumeSupport.field_h) {
        }
        if (param0 != 3870) {
          return;
        }
        IndexedSpriteState.field_c = IndexedSpriteState.field_c + 1;
    }

    static {
        field_a = new String[]{"By rating", "By win percentage"};
    }
}
