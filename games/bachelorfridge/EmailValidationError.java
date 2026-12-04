/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailValidationError {
    static GameConnectionPhase field_c;
    static String[] field_b;
    static CreatureActor[] field_a;

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void releaseStatics(byte param0) {
        if (param0 == -84) {
          field_a = null;
          field_b = null;
          field_c = null;
          return;
        }
        field_a = (CreatureActor[]) null;
        field_a = null;
        field_b = null;
        field_c = null;
    }

    static {
        field_b = new String[]{"Bakery", "Dairy", "Drinks", "Fish", "Fruit n Veg", "Meat", "Misc", "Ready Meal"};
        field_c = new GameConnectionPhase();
    }
}
