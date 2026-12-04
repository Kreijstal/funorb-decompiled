/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PrimitiveTopology {
    static int[][] field_a;

    final static int getBaseTextureFormat(int param0, int param1) {
        if (param0 == 6407) {
          return 6407;
        }
        if (34843 == param0) {
          return 6407;
        }
        if (param0 == 34837) {
          return 6407;
        }
        if (param0 == 6408) {
          return 6408;
        }
        if (param0 == 34842) {
          return 6408;
        }
        if (34836 == param0) {
          return 6408;
        }
        if (param0 != 6406 &&
          34844 != param0) {
          if (param1 != -16445) {
            return -31;
          }
          if (6409 != param0 &&
            param0 != 34846) {
            if (param0 == 6410) {
              return 6410;
            }
            if (34847 == param0) {
              return 6410;
            }
            if (param0 == 6402) {
              return 6402;
            }
            throw new IllegalArgumentException("");
          }
          return 6409;
        }
        return 6406;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearTopologySharedData(int param0) {
        if (param0 != -6411) {
          PrimitiveTopology.getBaseTextureFormat(-120, -128);
          field_a = (int[][]) null;
          return;
        }
        field_a = (int[][]) null;
    }

    static {
    }
}
