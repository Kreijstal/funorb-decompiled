/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementQueueAndMenuFrameResources {
    static IntrusiveDeque field_a;
    static String[] field_c;
    static Sprite[] field_b;
    static String field_d;

    final static Object storeBytes(byte[] param0, byte param1, boolean param2) {
        DirectByteStorage var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        DirectByteStorage stackIn_8_0 = null;
        byte[] stackIn_11_0 = null;
        byte[] stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 7) {
            stackIn_2_0 = (Object) null;
            return stackIn_2_0;
          }
          if (param0 == null) {
            stackIn_5_0 = null;
            return stackIn_5_0;
          }
          if (param0.length > 136) {
            var3 = new DirectByteStorage();
            ((ByteStorage) ((Object) var3)).setBytes(0, param0);
            stackIn_8_0 = var3;
            return stackIn_8_0;
          }
          if (!param2) {
            stackIn_13_0 = (byte[]) (param0);
            return stackIn_13_0;
          }
          stackIn_11_0 = AsyncUrlDownload.copyBytes(123, param0);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("w.A(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_d = null;
        field_c = null;
        field_a = null;
        if (param0 != 53) {
          field_c = (String[]) null;
        }
    }

    final static void drawGouraudBlendedTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, int param15) {
        int var17;
        var17 = SolKnight.field_L ? 1 : 0;
        if (param0 < param13) {
          if (param13 < param15) {
            AccountReplyAndRasterState.rasterizeGouraudTriangleWithHalfBlend(param9, param5, param7, param8, param0, param12, 1517200784, param11, param15, param4, param1, param2, SoftwareRasterizer.field_f, param10, param3, param14, param13);
          } else {
            if (param0 >= param15) {
              AccountReplyAndRasterState.rasterizeGouraudTriangleWithHalfBlend(param1, param2, param8, param12, param15, param7, 1517200784, param3, param13, param9, param4, param10, SoftwareRasterizer.field_f, param5, param14, param11, param0);
            } else {
              AccountReplyAndRasterState.rasterizeGouraudTriangleWithHalfBlend(param9, param5, param7, param12, param0, param8, 1517200784, param14, param13, param1, param4, param10, SoftwareRasterizer.field_f, param2, param3, param11, param15);
            }
          }
        } else {
          if (param15 > param0) {
            AccountReplyAndRasterState.rasterizeGouraudTriangleWithHalfBlend(param4, param10, param12, param8, param13, param7, 1517200784, param3, param15, param9, param1, param2, SoftwareRasterizer.field_f, param5, param11, param14, param0);
          } else {
            if (param13 < param15) {
              AccountReplyAndRasterState.rasterizeGouraudTriangleWithHalfBlend(param4, param10, param12, param7, param13, param8, 1517200784, param14, param0, param1, param9, param5, SoftwareRasterizer.field_f, param2, param11, param3, param15);
            } else {
              AccountReplyAndRasterState.rasterizeGouraudTriangleWithHalfBlend(param1, param2, param8, param7, param15, param12, 1517200784, param11, param0, param4, param9, param5, SoftwareRasterizer.field_f, param10, param14, param3, param13);
            }
          }
        }
        if (param6 <= -13) {
          return;
        }
        AchievementQueueAndMenuFrameResources.clearStaticReferences((byte) 9);
    }

    static {
        field_a = new IntrusiveDeque();
        field_c = new String[16];
        field_d = "VICTORY<br>BONUS";
    }
}
