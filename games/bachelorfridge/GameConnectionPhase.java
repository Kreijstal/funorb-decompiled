/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameConnectionPhase {
    static String field_b;
    static BitmapFont field_a;

    final boolean hasSentLoginPacket(int param0) {
        if (param0 != 23716) {
          return false;
        }
        if (DisplayMode.field_c == this) {
          return true;
        }
        if (this == CreatureStatusVisual.field_f) {
          return true;
        }
        if (this != Crc32Table.field_a) {
          return false;
        }
        return true;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void releaseStatics(int param0) {
        field_a = null;
        field_b = null;
        int var1 = -94 / ((param0 - 69) / 47);
    }

    static {
    }
}
