/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressQuery extends IntrusiveNode {
    static RgbSprite field_q;
    static boolean field_k;
    static ClientConnectionPhase field_n;
    int field_m;
    static IndexedSprite[] field_l;
    static int[][] field_o;
    static int field_r;
    static RgbSprite field_p;
    static String field_j;
    int field_h;
    static RgbSprite[] field_i;

    final static void fillTriangleHalfBlend(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param7 == 28183) {
          if (param5 < param3) {
            if (param4 > param3) {
              ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param5, (byte) -124, param2, param4, param0, param3, param1, param6, SoftwareRasterizer.field_l);
              return;
            }
            if (param4 <= param5) {
              ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param4, (byte) -124, param1, param3, param0, param5, param6, param2, SoftwareRasterizer.field_l);
              return;
            }
            ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param5, (byte) -124, param6, param3, param0, param4, param1, param2, SoftwareRasterizer.field_l);
            return;
          }
          if (param5 < param4) {
            ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param3, (byte) -124, param1, param4, param0, param5, param2, param6, SoftwareRasterizer.field_l);
            return;
          }
          if (param4 > param3) {
            ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param3, (byte) -124, param6, param5, param0, param4, param2, param1, SoftwareRasterizer.field_l);
            return;
          }
          ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param4, (byte) -124, param2, param5, param0, param3, param6, param1, SoftwareRasterizer.field_l);
          return;
        }
        field_l = (IndexedSprite[]) null;
        if (param5 < param3) {
          if (param4 > param3) {
            ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param5, (byte) -124, param2, param4, param0, param3, param1, param6, SoftwareRasterizer.field_l);
            return;
          }
          if (param4 <= param5) {
            ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param4, (byte) -124, param1, param3, param0, param5, param6, param2, SoftwareRasterizer.field_l);
            return;
          }
          ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param5, (byte) -124, param6, param3, param0, param4, param1, param2, SoftwareRasterizer.field_l);
          return;
        }
        if (param5 < param4) {
          ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param3, (byte) -124, param1, param4, param0, param5, param2, param6, SoftwareRasterizer.field_l);
          return;
        }
        if (param4 > param3) {
          ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param3, (byte) -124, param6, param5, param0, param4, param2, param1, SoftwareRasterizer.field_l);
          return;
        }
        ImageProducerRasterBuffer.rasterizeHalfBlendTriangle(param4, (byte) -124, param2, param5, param0, param3, param6, param1, SoftwareRasterizer.field_l);
    }

    public static void clearProgressQuerySupportReferences(byte param0) {
        field_q = null;
        field_j = null;
        field_o = (int[][]) null;
        field_l = null;
        field_i = null;
        field_n = null;
        if (param0 == -1) {
          field_p = null;
          return;
        }
        ProgressQuery.fillTriangleHalfBlend(100, 93, 101, 72, -52, -125, 28, -79);
        field_p = null;
    }

    final static BinaryBitmapFont loadBinaryBitmapFontByName(ResourceArchive param0, ResourceArchive param1, String param2, int param3, String param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        BinaryBitmapFont stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = param1.getGroupIdByName(param2, (byte) -114);
          var6 = -24 % ((param3 + 39) / 54);
          var7 = param1.getFileIdByName((byte) -105, param4, var5_int);
          stackIn_1_0 = ClientLookupTables.loadBinaryBitmapFontById(var5_int, var7, param1, param0, 15619);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("kc.A(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private ProgressQuery() throws Throwable {
        throw new Error();
    }

    static {
        field_k = false;
        field_n = new ClientConnectionPhase();
        field_o = new int[][]{new int[]{950, 950, 950, 1900, 1900, 1900, 1900, 2300}, new int[]{950}, new int[]{1250}, new int[]{1800, 1800, 1800}, new int[]{1400}, new int[]{800}, new int[]{1300, 1300, 1300}, new int[]{850}, new int[]{550}};
        field_j = "Fullscreen play is an option available to subscribing members only. For more details see the website.";
    }
}
