/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SteeringMode {
    static MouseWheelInput field_c;
    static TaggedUiOptionAndLogoState field_a;
    static SpriteData[][] aircraftSpriteData;
    static volatile int field_e;
    static String field_b;

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        field_a = null;
        aircraftSpriteData = (SpriteData[][]) null;
        if (param0) {
          return;
        }
        field_b = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_e = 0;
        field_a = new TaggedUiOptionAndLogoState(3);
        field_b = "Create a free Account";
    }
}
