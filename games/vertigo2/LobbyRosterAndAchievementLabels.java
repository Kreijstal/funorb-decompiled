/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyRosterAndAchievementLabels {
    static Sprite[] field_a;
    static boolean field_c;
    static int field_e;
    static String field_d;
    static int field_b;

    public static void clearSpriteFramesAndCaption(int param0) {
        field_d = null;
        if (param0 != 26371) {
          LobbyRosterAndAchievementLabels.initializeLobbyActionCaptions((byte) 120);
          field_a = null;
          return;
        }
        field_a = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void initializeLobbyActionCaptions(byte param0) {
        AchievementLabelsAndKeyboardState.field_c = new String[ContextMenuWidget.field_Jb];
        AchievementLabelsAndKeyboardState.field_c[16] = FaceNormal.field_b;
        AchievementLabelsAndKeyboardState.field_c[21] = LabeledWidgetContainer.field_L;
        AchievementLabelsAndKeyboardState.field_c[17] = HighscoreAndChatSupport.field_b;
        AchievementLabelsAndKeyboardState.field_c[4] = GamePanelPresentation.field_a;
        AchievementLabelsAndKeyboardState.field_c[9] = SocketConnector.field_d;
        AchievementLabelsAndKeyboardState.field_c[19] = DropTargetWidgetContainer.field_M;
        AchievementLabelsAndKeyboardState.field_c[6] = BumpLightingTextureFilter.field_B;
        AchievementLabelsAndKeyboardState.field_c[18] = PlayerInputBatch.field_p;
        AchievementLabelsAndKeyboardState.field_c[11] = VerticalScrollbar.field_Sb;
        AchievementLabelsAndKeyboardState.field_c[5] = TextLayout.field_a;
        AchievementLabelsAndKeyboardState.field_c[7] = EmailFormatValidator.field_l;
        AchievementLabelsAndKeyboardState.field_c[param0] = SoftwareMesh.field_j;
        AchievementLabelsAndKeyboardState.field_c[15] = IncomingPlayerInputBatch.field_x;
        AchievementLabelsAndKeyboardState.field_c[20] = CurveTextureFilter.field_z;
    }

    static {
        field_c = true;
        field_d = "No players";
    }
}
