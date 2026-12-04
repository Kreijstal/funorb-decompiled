/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameCheckStatus {
    static boolean field_a;
    static AccountRequestState field_b;

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          AccountNameCheckStatus.clearStartupRenderReferences(120);
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static void clearStartupRenderReferences(int param0) {
        KeyRevealStep.field_i = null;
        BombClearingBonus.field_h = null;
        if (param0 <= 79) {
          AccountNameCheckStatus.clearStaticReferences(true);
        }
    }

    static {
        field_a = true;
    }
}
