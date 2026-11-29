/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LogoProjectionScratchState {
    static String field_b;
    static int[] field_a;

    public static void clearStaticReferences(int param0) {
        int var1 = 67 / ((5 - param0) / 61);
        field_a = null;
        field_b = null;
    }

    final static int getStartupLogoTimingParameter(byte param0) {
        int var1 = -38 % ((-67 - param0) / 41);
        return SecondaryNodeDeque.field_e;
    }

    static {
        field_a = new int[8192];
        field_b = "Exit debriefing";
    }
}
