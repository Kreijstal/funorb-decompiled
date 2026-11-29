/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogInput {
    static int field_d;
    static int field_b;
    static String field_e;
    static String[] field_c;
    static String field_a;

    final static int pollAccountDialogInputResult(byte param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_7_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_15_0 = 0;
        int stackIn_18_0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_23_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = stellarshard.field_B;
        try {
          IsaacRandom.field_d.processPointerInput(true, (byte) -123, TextLinkRenderer.field_d, SectorCacheStore.field_c);
          IsaacRandom.field_d.advanceDialogs((byte) -127);
          while (PcmResampler.pollKeyboardEvent(123)) {
            IsaacRandom.field_d.processKeyInput(SectorCacheStore.field_f, AccountRequestState.field_b, true);
          }
          if (-1 != ByteArrayPoolSupport.field_a) {
            var1_int = ByteArrayPoolSupport.field_a;
            MeshDepthBuckets.setPendingAccountDialogAction(-1, (byte) -72);
            stackIn_7_0 = var1_int;
            return stackIn_7_0;
          }
          if (param0 >= -82) {
            field_d = -92;
          }
          if (ProgressMessageDialog.field_db) {
            stackIn_12_0 = 3;
            return stackIn_12_0;
          }
          if (AccountUiStep.field_a == DiskArchiveRequest.field_E) {
            stackIn_15_0 = 1;
            return stackIn_15_0;
          }
          if (!SecondaryNodeQueue.field_f.hasValidationResponse(true)) {
            stackIn_18_0 = 1;
            return stackIn_18_0;
          }
          if (AccountUiStep.field_a != IndexedSpriteState.field_l) {
            stackIn_23_0 = -1;
            return stackIn_23_0;
          }
          stackIn_21_0 = 2;
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "td.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        field_e = null;
        if (param0 != -17) {
          field_c = (String[]) null;
        }
    }

    static {
        field_b = 10;
        field_a = "Close";
        field_c = new String[]{null, "To store your progress, you<nbsp>must", "To store your score, you<nbsp>must", "To store your score and progress, you<nbsp>must", "To store your achievements, you<nbsp>must", "To store your achievements and progress, you<nbsp>must", "To store your achievements and score, you<nbsp>must", "To store your achievements, score and progress, you<nbsp>must"};
        field_e = "Laser";
    }
}
