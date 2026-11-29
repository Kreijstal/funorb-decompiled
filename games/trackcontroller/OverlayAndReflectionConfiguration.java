/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OverlayAndReflectionConfiguration {
    static int[] field_a;

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        if (!param0) {
          field_a = (int[]) null;
        }
    }

    final static void setOverlayRowGeometry(int param0, int param1, int param2, int param3, int param4) {
        if (param2 < -28) {
          QuickChatParameterLookup.field_a = param3;
          FrameTimingAndBoardControlState.field_h = param0;
          ArchiveIndex.field_m = param1;
          PendingProgressSubmission.field_l = param4;
          return;
        }
        field_a = (int[]) null;
        QuickChatParameterLookup.field_a = param3;
        FrameTimingAndBoardControlState.field_h = param0;
        ArchiveIndex.field_m = param1;
        PendingProgressSubmission.field_l = param4;
    }

    final static void resetReflectionCheckQueue(int param0) {
        IndexedSoundEffects.field_a = new IntrusiveDeque();
        if (param0 > -47) {
          field_a = (int[]) null;
        }
    }

    static {
    }
}
