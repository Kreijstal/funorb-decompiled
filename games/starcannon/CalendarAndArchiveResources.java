/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CalendarAndArchiveResources {
    static ResourceArchive field_a;
    static String[] field_b;

    final static void snapAccountDialogsAndFreezeProgress(int param0) {
        if (null != ArchiveProvider.field_b) {
          ArchiveProvider.field_b.snapAndPruneDialogs(param0 - 21975);
          if (param0 != 21975) {
            CalendarAndArchiveResources.snapAccountDialogsAndFreezeProgress(99);
            if (null != GrowableIntArray.field_f) {
              GrowableIntArray.field_f.freezeNormalProgressAnimation(260);
            }
            FullscreenCountdownAndTooltipState.resetTooltipState(11199);
            return;
          }
          if (null != GrowableIntArray.field_f) {
            GrowableIntArray.field_f.freezeNormalProgressAnimation(260);
          }
          FullscreenCountdownAndTooltipState.resetTooltipState(11199);
          return;
        }
        if (param0 == 21975) {
          if (null != GrowableIntArray.field_f) {
            GrowableIntArray.field_f.freezeNormalProgressAnimation(260);
          }
          FullscreenCountdownAndTooltipState.resetTooltipState(11199);
          return;
        }
        CalendarAndArchiveResources.snapAccountDialogsAndFreezeProgress(99);
        if (null != GrowableIntArray.field_f) {
          GrowableIntArray.field_f.freezeNormalProgressAnimation(260);
        }
        FullscreenCountdownAndTooltipState.resetTooltipState(11199);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -12837) {
          return;
        }
        field_b = null;
        field_a = null;
    }

    static {
        field_b = new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
    }
}
