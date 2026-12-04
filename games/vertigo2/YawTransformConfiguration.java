/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class YawTransformConfiguration {
    static String field_b;
    static UiPanel field_c;
    static String field_a;

    final static void setYawTransform(boolean param0, int param1) {
        int var2 = (-268435329 & param1) << 4;
        HuffmanCodec.field_e[3] = TriangleRasterizer.field_h[var2];
        if (param0) {
          HuffmanCodec.field_e[4] = 0;
          HuffmanCodec.field_e[5] = -TriangleRasterizer.field_j[var2];
          HuffmanCodec.field_e[7] = 65536;
          HuffmanCodec.field_e[6] = 0;
          HuffmanCodec.field_e[8] = 0;
          HuffmanCodec.field_e[9] = TriangleRasterizer.field_j[var2];
          HuffmanCodec.field_e[10] = 0;
          HuffmanCodec.field_e[11] = TriangleRasterizer.field_h[var2];
          return;
        }
    }

    public static void clearSharedDialogAndTextResources(int param0) {
        field_b = null;
        field_c = null;
        field_a = null;
        if (param0 != 4) {
          YawTransformConfiguration.setYawTransform(true, 15);
        }
    }

    static {
        field_b = "Send private message to <%0>";
        field_a = "Drawn";
    }
}
