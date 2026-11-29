/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayfieldAndMenuResources {
    static String field_f;
    static Sprite[] field_d;
    static EmailValidationError field_a;
    static Sprite field_b;
    static String field_e;
    static String field_c;
    static int field_g;

    public static void clearPlayfieldMenuResources(int param0) {
        field_c = null;
        field_e = null;
        field_b = null;
        if (param0 <= -49) {
          field_a = null;
          field_f = null;
          field_d = null;
          return;
        }
        LevelIntroAndArchiveRecord var2 = (LevelIntroAndArchiveRecord) null;
        PlayfieldAndMenuResources.writeProgressDataRequest(118, (LevelIntroAndArchiveRecord) null, (byte) 50);
        field_a = null;
        field_f = null;
        field_d = null;
    }

    final static void writeProgressDataRequest(int param0, LevelIntroAndArchiveRecord param1, byte param2) {
        BitPacketBuffer var3 = null;
        try {
          var3 = OutgoingPacketAndAccountPromptState.field_c;
          var3.writeCipheredByte(param0, -2147483648);
          if (param2 < 76) {
            field_g = -128;
          }
          var3.writeByte(78, 2);
          var3.writeByte(5, 0);
          var3.writeByte(-125, param1.field_k);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "h.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void initializeMenuScreens(byte param0) {
        NetworkGameClient.field_s[3] = new int[]{5};
        MenuScreensAndTextLoading.screens[3] = new MenuScreen(3);
        LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(37, new int[]{8, 9, 10, 5}, 468, (byte) 15, 0, 2, 30);
        MenuScreensAndTextLoading.screens[2] = new MenuScreen(2);
        int var1 = 113 % ((7 - param0) / 60);
        if (ComboAndFullscreenStatusState.field_l <= 0) {
          return;
        }
        if (DiskArchiveRequest.isPlatformFullscreenAvailable((byte) -124, DialogPhaseAndAppletAudioState.field_c)) {
          LevelIntroAndArchiveRecord.configureMenuItemsAndLayout(32, new int[]{1, 12, 13, 4, 3, 7}, 288, (byte) -127, 149, 1, 50);
          MenuScreensAndTextLoading.screens[1] = new MenuScreen(1);
          return;
        }
    }

    final static void setAccountDialogResult(int param0, boolean param1) {
        if (!param1) {
          field_b = (Sprite) null;
          LevelResultsAndNameSuggestionResources.field_b = param0;
          return;
        }
        LevelResultsAndNameSuggestionResources.field_b = param0;
    }

    static {
        field_f = "Menu";
        field_a = new EmailValidationError();
        field_c = "Fire: Left mouse button";
        field_e = "Please send me news and updates (I can unsubscribe at any time)";
    }
}
