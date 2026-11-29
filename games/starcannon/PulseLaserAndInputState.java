/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PulseLaserAndInputState {
    static String field_e;
    static int field_b;
    static boolean field_d;
    static PcmSample[] field_c;
    static Sprite[] field_a;

    public static void clearStaticReferences(byte param0) {
        if (param0 <= -102) {
          field_c = null;
          field_e = null;
          field_a = null;
          return;
        }
        field_c = (PcmSample[]) null;
        field_c = null;
        field_e = null;
        field_a = null;
    }

    final static void snapshotPointerInput(boolean param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = UsernameAndConfirmationResources.field_d;
        synchronized (var1) {
          ScoreMilestoneState.field_g = ScoreMilestoneState.field_g + 1;
          NameValidationAndMenuSelection.field_b = DualLinkNode.field_i;
          AgeAndAchievementMenuResources.field_d = LeaderboardFilterAndInputState.field_d;
          PowerupGuideAndOverlaySupport.field_c = LoginAccountCreationResources.field_a;
          SectorCacheStore.field_d = FullscreenStatusDialog.field_Y;
          FullscreenStatusDialog.field_Y = false;
          LoginDialogAndElapsedTime.field_a = ScoreAndInputEventState.field_c;
          if (!param0) {
            field_e = (String) null;
          }
          LoginPanel.field_B = ChatRecordAndNameSuggestionText.field_j;
          ResizableModalDialog.field_Q = TextHotspotBounds.field_f;
          ScoreAndInputEventState.field_c = 0;
        }
    }

    static {
        field_e = "PULSE LASER - Switches the Nova Ray to use the wide spread of the pulse laser.";
        field_d = false;
    }
}
