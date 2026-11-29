/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ShieldSirenAndHelpText {
    static PcmSample field_a;
    static String field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != -10619) {
          ShieldSirenAndHelpText.clearStaticReferences(-62);
        }
    }

    static {
        field_z = "aj.A(";
        field_b = "<col=FFFFFF>Power-up attractor:</col> awarded on every level and every boss from Level 7 onwards, but when you collect one, there will be no more for three levels.";
    }
}
