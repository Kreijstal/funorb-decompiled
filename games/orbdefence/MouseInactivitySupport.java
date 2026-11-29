/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInactivitySupport {
    private static String field_z;

    final static int getTicksSinceMouseInput(int param0) {
        if (param0 != -16733) {
          return 8;
        }
        return HandshakeAndMouseInputState.field_d;
    }

    static {
        field_z = "pb.A(";
    }
}
