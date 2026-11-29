/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountTimeoutAndPooledRecords {
    static long field_c;
    static String field_b;
    static IntrusiveDeque field_a;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -26497) {
          return;
        }
        field_b = null;
    }

    final static int pollAccountDialogResult(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_17_0 = 0;
        int stackIn_20_0 = 0;
        int stackIn_22_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = SolKnight.field_L ? 1 : 0;
        try {
          var1_int = 75 / ((param0 - 8) / 49);
          AccountControlsAndOrbCoinResources.field_b.processPointerInput(-1, DropTargetWidgetContainer.field_K, true, MidiNoteMask.field_l);
          AccountControlsAndOrbCoinResources.field_b.advanceDialogs(false);
          while (DelegatingCanvas.pollKeyboardEvent((byte) -56)) {
            AccountControlsAndOrbCoinResources.field_b.processKeyInput(MatchingFieldValidator.field_n, KeyQueueAndTickInterval.field_d, (byte) -48);
          }
          if (LevelResultsAndNameSuggestionResources.field_b != -1) {
            var2 = LevelResultsAndNameSuggestionResources.field_b;
            PlayfieldAndMenuResources.setAccountDialogResult(-1, true);
            stackIn_7_0 = var2;
            return stackIn_7_0;
          }
          if (AccountValidationResult.field_b) {
            stackIn_10_0 = 3;
            return stackIn_10_0;
          }
          if (ContentTransitionDialog.field_Z == PacketBuffer.field_i) {
            stackIn_13_0 = 1;
            return stackIn_13_0;
          }
          if (!MenuPainterAndWeaponResources.field_h.hasValidationResponse(false)) {
            stackIn_17_0 = 1;
            return stackIn_17_0;
          }
          if (ComboAndScoreRowState.field_o != ContentTransitionDialog.field_Z) {
            stackIn_22_0 = -1;
            return stackIn_22_0;
          }
          stackIn_20_0 = 2;
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1), "cj.B(" + param0 + ')');
        }
    }

    static {
        field_b = "Accept";
        field_a = new IntrusiveDeque();
    }
}
