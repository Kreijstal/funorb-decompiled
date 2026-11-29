/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenCountdownAndTooltipState extends IntrusiveNode {
    int field_m;
    int field_h;
    static int field_n;
    static int field_l;
    int field_i;
    int field_g;
    int field_k;
    int field_f;
    static String field_j;

    final static int getRequestedAccountAge(byte param0) {
        if (param0 != -18) {
          FullscreenCountdownAndTooltipState.resetTooltipState(-106);
          return AccountValidationResult.field_a;
        }
        return AccountValidationResult.field_a;
    }

    final static void resetTooltipState(int param0) {
        ArchiveProvider.field_c = -1;
        if (param0 != 11199) {
          return;
        }
        AgeValidator.field_m = 0;
        RotarySelectorRenderer.field_h = false;
        Windows1252AndPowerupState.field_a = -1;
        AccountSessionAndAchievementIconState.field_c = null;
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 57 / ((69 - param0) / 54);
        field_j = null;
    }

    private FullscreenCountdownAndTooltipState() throws Throwable {
        throw new Error();
    }

    static int bitwiseXor(int param0, int param1) {
        return param0 ^ param1;
    }

    static {
        field_n = -1;
        field_j = "If you do nothing the game will revert to normal view in <%0> seconds.";
    }
}
