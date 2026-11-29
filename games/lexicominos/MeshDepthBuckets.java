/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshDepthBuckets {
    static boolean field_d;
    static int[] field_b;
    static FullscreenNoticeType field_a;
    static int field_c;

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    final static void drawHalfBlendedFlatTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9 = Lexicominos.field_L ? 1 : 0;
        if (param5 >= -25) {
          return;
        }
        if (param2 <= param7) {
          if (param4 > param7) {
            HalfBlendTriangleRasterizer.rasterizeHalfBlendedFlatTriangle((byte) 74, param6, SoftwareRasterizer.field_b, param0, param1, param2, param4, param3, param7);
            return;
          }
          if (param4 > param2) {
            HalfBlendTriangleRasterizer.rasterizeHalfBlendedFlatTriangle((byte) 113, param1, SoftwareRasterizer.field_b, param0, param6, param2, param7, param3, param4);
            return;
          }
          HalfBlendTriangleRasterizer.rasterizeHalfBlendedFlatTriangle((byte) 91, param1, SoftwareRasterizer.field_b, param0, param3, param4, param7, param6, param2);
          return;
        }
        if (param2 < param4) {
          HalfBlendTriangleRasterizer.rasterizeHalfBlendedFlatTriangle((byte) 113, param6, SoftwareRasterizer.field_b, param0, param3, param7, param4, param1, param2);
          return;
        }
        if (param7 >= param4) {
          HalfBlendTriangleRasterizer.rasterizeHalfBlendedFlatTriangle((byte) 106, param3, SoftwareRasterizer.field_b, param0, param1, param4, param2, param6, param7);
          return;
        }
        HalfBlendTriangleRasterizer.rasterizeHalfBlendedFlatTriangle((byte) 106, param3, SoftwareRasterizer.field_b, param0, param6, param7, param2, param1, param4);
    }

    public static void resetStaticState(byte param0) {
        field_b = null;
        field_a = null;
        if (param0 != 105) {
          field_d = true;
        }
    }

    final static String formatArchiveGroupProgressById(byte param0, ResourceArchive param1, String param2, int param3, String param4) {
        RuntimeException var5 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 100) {
            field_a = (FullscreenNoticeType) null;
          }
          if (!param1.ensureIndexLoaded(127)) {
            stackIn_5_0 = (String) (param4);
            return stackIn_5_0;
          }
          stackIn_7_0 = param2 + " - " + param1.getGroupLoadPercent((byte) -102, param3) + "%";
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("qg.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
        field_d = true;
        field_b = new int[1024];
        field_a = new FullscreenNoticeType();
    }
}
