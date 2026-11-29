/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ByteStorage {
    static int field_a;
    static Sprite field_b;

    final static void drawRiverBorder(int param0) {
        DisplayMode.field_d[TextLayout.field_a].drawOpaque(param0, 0);
    }

    final static String getLocalDisplayName(int param0) {
        if (param0 != 10367) {
          field_a = -49;
          if (null == HighscoreAndMeshSupport.field_e) {
            return "";
          }
          return HighscoreAndMeshSupport.field_e;
        }
        if (null == HighscoreAndMeshSupport.field_e) {
          return "";
        }
        return HighscoreAndMeshSupport.field_e;
    }

    abstract byte[] getBytes(int param0);

    abstract void setBytes(int param0, byte[] param1);

    public static void clearStaticReferences(int param0) {
        field_b = null;
        int var1 = -110 % ((-24 - param0) / 53);
    }

    static {
        field_a = 0;
    }
}
