/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DefaultSteeringModeState {
    static SteeringMode field_a;
    static int field_b;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 < 22) {
          DefaultSteeringModeState.clearStaticReferences(-14);
        }
    }

    static {
        field_z = "pd.A(";
        field_a = new SteeringMode();
    }
}
