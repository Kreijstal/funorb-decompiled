/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientProtocolPhaseAndLevelState {
    static String[] field_c;
    static String field_e;
    static BitmapFont field_f;
    static ThreePieceFrameSprites field_d;
    static String[] field_a;
    static int field_b;

    final static AppletInputAndLoginRandomState queueAchievementStatusRequest(int param0, byte param1) {
        AppletInputAndLoginRandomState var2 = new AppletInputAndLoginRandomState();
        ReconnectAndVictoryState.field_a.addFirst(var2, -7044);
        if (param1 >= 66) {
          WeightedObjectCache.writeAchievementStatusRequest(2, param0);
          return var2;
        }
        ClientProtocolPhaseAndLevelState.clearStaticReferences((byte) 96);
        WeightedObjectCache.writeAchievementStatusRequest(2, param0);
        return var2;
    }

    final static void drawMenuBackdropWithMovingHighlight(int param0, int param1, boolean param2, int param3) {
        int var4;
        if (param0 >= -5) {
          return;
        }
        GameApplet.field_j.draw(param1, param3);
        if (!param2) {
          return;
        }
        var4 = ArchiveSource.field_a % GameApplet.field_j.field_p * 2;
        if (var4 >= GameApplet.field_j.field_p) {
          var4 = -var4 - (-GameApplet.field_j.field_p - GameApplet.field_j.field_p);
        }
        if (var4 < 10) {
          var4 = 10;
        } else {
          if (var4 > -40 + GameApplet.field_j.field_p) {
            var4 = GameApplet.field_j.field_p - 40;
          }
        }
        WeaponAndMusicMenuLabels.drawClippedSpriteGlow(param1, GameApplet.field_j, 30, (byte) 118, 0, param3, var4, 0, 80);
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_a = null;
        if (param0 == 15) {
          field_e = null;
          field_d = null;
          field_c = null;
          return;
        }
        field_d = (ThreePieceFrameSprites) null;
        field_e = null;
        field_d = null;
        field_c = null;
    }

    final static int lookupSineByAngleIndex(int param0, boolean param1) {
        if (param1) {
          ClientProtocolPhaseAndLevelState.clearStaticReferences((byte) -33);
          return RasterProjectionTables.field_c[2047 & param0];
        }
        return RasterProjectionTables.field_c[2047 & param0];
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void initializeMenuLabels(byte param0) {
        if (AlphaWidgetContainer.field_I != null) {
          return;
        }
        AlphaWidgetContainer.field_I = new String[20];
        AlphaWidgetContainer.field_I[3] = SocketArchiveNetworkClient.field_q;
        AlphaWidgetContainer.field_I[4] = FullscreenAndAccountMenuResources.field_d;
        AlphaWidgetContainer.field_I[5] = PlayfieldAndMenuResources.field_f;
        AlphaWidgetContainer.field_I[2] = HighscoreMenuResources.field_d;
        AlphaWidgetContainer.field_I[1] = ProgressDialog.field_T;
        AlphaWidgetContainer.field_I[15] = StripedProgressWidget.field_L;
        AlphaWidgetContainer.field_I[0] = FullscreenNoticeType.field_e;
        AlphaWidgetContainer.field_I[11] = FullscreenTimeoutAndFrameRate.field_a;
        AlphaWidgetContainer.field_I[13] = WeaponAndMusicMenuLabels.field_a;
        AlphaWidgetContainer.field_I[7] = RegistrationAgreementPane.field_F;
        AlphaWidgetContainer.field_I[16] = FullscreenAndScoreMenuState.field_b;
        AlphaWidgetContainer.field_I[6] = PlayfieldAndMenuResources.field_f;
        AlphaWidgetContainer.field_I[12] = AlternateUsernameLoginCredentials.field_f;
        AlphaWidgetContainer.field_I[14] = RegistrationAndAchievementState.field_a;
        AlphaWidgetContainer.field_I[17] = UiWidget.field_s;
        AlphaWidgetContainer.field_I[10] = ContentTransitionDialog.field_X[2];
        AlphaWidgetContainer.field_I[18] = AccountAndGameInputState.field_g;
        if (param0 < -101) {
          AlphaWidgetContainer.field_I[9] = ContentTransitionDialog.field_X[1];
          AlphaWidgetContainer.field_I[8] = ContentTransitionDialog.field_X[0];
          return;
        }
        field_c = (String[]) null;
        AlphaWidgetContainer.field_I[9] = ContentTransitionDialog.field_X[1];
        AlphaWidgetContainer.field_I[8] = ContentTransitionDialog.field_X[0];
    }

    final boolean permitsGameConnection(int param0) {
        if (param0 != 80) {
          return false;
        }
        if (UiWidget.field_o == this) {
          return true;
        }
        if (NanoFrameTimer.field_h == this) {
          return true;
        }
        if (this != InheritableWidgetStyle.field_Y) {
          return false;
        }
        return true;
    }

    static {
        field_e = "Passwords can only contain letters and numbers";
        field_a = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
    }
}
