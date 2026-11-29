/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogResizeStage {
    static DialogTransitionStage field_a;
    static String field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != -23641) {
          return;
        }
        field_a = null;
    }

    static {
        field_z = "o.A(";
        field_b = "Quit to website";
        field_a = new DialogTransitionStage();
    }
}
