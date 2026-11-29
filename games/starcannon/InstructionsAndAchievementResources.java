/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InstructionsAndAchievementResources {
    static int field_b;
    static String field_c;
    static String field_a;

    final static void reopenLeaderboardLoginPanel(int param0) {
        if (!ModalDialogHost.field_x) {
          throw new IllegalStateException();
        }
        if (null != StripedProgressWidget.field_G) {
          StripedProgressWidget.field_G.closeDialog(-125);
        }
        String var1 = SecondaryNodeDequeIterator.getAccountIdentifierWithFallback(param0 ^ 32013);
        EmailValidationAndDialogState.field_c = new LoginPanel(var1, (String) null, true, false, false);
        ArchiveProvider.field_b.showDialog((byte) 86, (UiWidget) (CachedArchiveSource.field_h));
        CachedArchiveSource.field_h.replaceContent(param0 ^ 12814, EmailValidationAndDialogState.field_c);
        if (param0 == 32083) {
          CachedArchiveSource.field_h.finishResize(-125);
          return;
        }
        InstructionsAndAchievementResources.clearStaticReferences(-60);
        CachedArchiveSource.field_h.finishResize(-125);
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        if (param0 > -87) {
          field_c = (String) null;
        }
    }

    static {
        field_c = "Instructions";
        field_a = "achievements to collect";
    }
}
