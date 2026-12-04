/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelRestartAndClientServices {
    static DiskCacheWorker field_a;
    static IntrusiveDeque field_b;
    static String field_c;

    final static void restartCurrentLevel(boolean param0, boolean param1) {
        if (null != ModalDialog.field_D) {
          ModalDialog.field_D.disposeResultScene(-1);
          ModalDialog.field_D = null;
        }
        BallClearingBonus.field_j = TextLineMetrics.field_c;
        ScrollArrowButton.field_j = ContactSortAndLevelState.field_c;
        ArchiveNetworkClient.field_l = AccountNameAvailabilityValidator.field_k;
        LoginMethodToken.field_g = LoginPanel.field_I;
        LevelProgressUpdate.field_h = AdvanceLevelAfterTallyPhase.field_e;
        WeightedLruCache.field_a = ValidationStatusIcon.field_F;
        SaveResultsAndMembershipSupport.field_a = CheckboxRenderer.field_g;
        SessionMenuAndScoreState.field_j = NameSuggestionsPanel.field_F;
        LevelBoardSetup.resetAndStartCurrentLevel(-94, param0, false);
        FrontendMenu.field_c = param1 ? true : false;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -21017) {
          return;
        }
        field_b = null;
        field_c = null;
    }

    static {
        field_b = new IntrusiveDeque();
        field_c = "Click on the hole!";
    }
}
