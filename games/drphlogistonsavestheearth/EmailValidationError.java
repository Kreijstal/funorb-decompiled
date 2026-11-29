/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailValidationError {
    static ProgressLoadRequest field_c;
    static ParticleTrail[][] field_h;
    static String field_f;
    static int field_e;
    static int[] field_a;
    static IndexedSprite field_g;
    static int[] field_b;
    static String field_d;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_b = null;
        field_h = (ParticleTrail[][]) null;
        field_f = null;
        if (param0 == 2823) {
          field_c = null;
          field_a = null;
          field_g = null;
          return;
        }
        EmailValidationError.clearStaticReferences(-117);
        field_c = null;
        field_a = null;
        field_g = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_h = new ParticleTrail[2][20];
        field_a = new int[256];
        field_f = "Cancel";
        field_d = "Difficulty: ";
        field_c = null;
    }
}
