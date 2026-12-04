/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BitmapFontAndDateSupport {
    static String field_b;
    static int field_d;
    static boolean[][] field_c;
    static String field_a;

    final static CoverageBitmapFont loadBitmapFontById(int param0, int param1, int param2, Archive param3, Archive param4) {
        RuntimeException var5 = null;
        CoverageBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!SpriteSheetLoader.decodeSpriteSheetFromArchive(124, param0, param1, param3)) {
            return null;
          }
          if (param2 != -1) {
            BitmapFontAndDateSupport.isValidDayOfMonth(-31, 13, -101, -83);
          }
          stackIn_6_0 = VerticalGradientTextureFilter.createBitmapFontFromDecodedGlyphs(param4.getFile(param0, param1, (byte) -114), true);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("vg.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static boolean isValidDayOfMonth(int param0, int param1, int param2, int param3) {
        if (param0 != -4151) {
          BitmapFontAndDateSupport.isValidDayOfMonth(-8, 109, 103, -122);
          if (param1 < 0) {
            return false;
          }
          if (param1 > 11) {
            return false;
          }
          if (param2 < 1) {
            return false;
          }
          if (NodeHashTableIterator.getDaysInMonth(param1, param3, param0 - 24480) >= param2) {
            return true;
          }
          return false;
        }
        if (param1 < 0) {
          return false;
        }
        if (param1 > 11) {
          return false;
        }
        if (param2 < 1) {
          return false;
        }
        if (NodeHashTableIterator.getDaysInMonth(param1, param3, param0 - 24480) >= param2) {
          return true;
        }
        return false;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == 0) {
          field_c = (boolean[][]) null;
          field_b = null;
          field_a = null;
          return;
        }
        field_c = (boolean[][]) null;
        field_c = (boolean[][]) null;
        field_b = null;
        field_a = null;
    }

    static {
        field_b = "Create a free account to start using this feature";
        field_c = new boolean[][]{new boolean[]{true, false}, new boolean[]{false, false, false, false, false, false, false, false}, new boolean[]{false, false, false, true}};
        field_a = "Off";
    }
}
