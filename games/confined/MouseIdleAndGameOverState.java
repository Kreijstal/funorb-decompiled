/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseIdleAndGameOverState {
    static int field_a;
    static int field_c;
    static String field_b;

    final static int getTicksSinceMouseInput(byte param0) {
        if (param0 != -58) {
          MouseIdleAndGameOverState.clearStaticReferences(9);
          return ExplosionEffect.field_L;
        }
        return ExplosionEffect.field_L;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 < 31) {
          field_b = (String) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_a = 0;
        field_c = 480;
        field_b = "GAME OVER";
    }
}
