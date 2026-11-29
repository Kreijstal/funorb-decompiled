/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HintAndKeyboardSupport {
    static int[] field_d;
    static boolean field_b;
    static int field_e;
    static boolean field_c;
    static String field_a;

    final static boolean hasSeenMineHint(int param0, int param1, byte param2) {
        if (param2 != 68) {
          HintAndKeyboardSupport.hasSeenMineHint(9, -76, (byte) 7);
          if (null == GrowableIntArray.field_j) {
            if (null != GrowableIntArray.field_j) {
              return false;
            }
            if (PlaceMythEditorTool.field_c.hasSeenHint(param0, param1, (byte) -120)) {
              return true;
            }
            return false;
          }
          if (GrowableIntArray.field_j.hasSeenHint(param0, param1, (byte) -66)) {
            return true;
          }
          if (null != GrowableIntArray.field_j) {
            return false;
          }
          if (PlaceMythEditorTool.field_c.hasSeenHint(param0, param1, (byte) -120)) {
            return true;
          }
          return false;
        }
        if (null != GrowableIntArray.field_j) {
          if (GrowableIntArray.field_j.hasSeenHint(param0, param1, (byte) -66)) {
            return true;
          }
          if (null != GrowableIntArray.field_j) {
            return false;
          }
          if (PlaceMythEditorTool.field_c.hasSeenHint(param0, param1, (byte) -120)) {
            return true;
          }
          return false;
        }
        if (null != GrowableIntArray.field_j) {
          return false;
        }
        if (PlaceMythEditorTool.field_c.hasSeenHint(param0, param1, (byte) -120)) {
          return true;
        }
        return false;
    }

    final static int bitLength(int param0, int param1) {
        int var2;
        if (param1 != -31479) {
          return -39;
        }
        var2 = 0;
        if (0 > param0) {
          var2 += 16;
          param0 = param0 >>> 16;
        } else {
          if (param0 >= 65536) {
            var2 += 16;
            param0 = param0 >>> 16;
          }
        }
        if (256 <= param0) {
          param0 = param0 >>> 8;
          var2 += 8;
        }
        if (param0 >= 16) {
          param0 = param0 >>> 4;
          var2 += 4;
        }
        if (param0 >= 4) {
          param0 = param0 >>> 2;
          var2 += 2;
        }
        if (param0 >= 1) {
          param0 = param0 >>> 1;
          var2++;
        }
        return var2 + param0;
    }

    public static void clearHintAndKeyboardReferences(byte param0) {
        field_a = null;
        field_d = null;
        if (param0 != 109) {
          HintAndKeyboardSupport.hasSeenMineHint(-41, -22, (byte) -35);
        }
    }

    static {
        field_d = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, 85, 80, 84, -1, 91, -1, -1, -1, 81, 82, 86, -1, -1, -1, -1, -1, -1, -1, -1, 13, -1, -1, -1, -1, 83, 104, 105, 103, 102, 96, 98, 97, 99, -1, -1, -1, -1, -1, -1, -1, 25, 16, 17, 18, 19, 20, 21, 22, 23, 24, -1, -1, -1, -1, -1, -1, -1, 48, 68, 66, 50, 34, 51, 52, 53, 39, 54, 55, 56, 70, 69, 40, 41, 32, 35, 49, 36, 38, 67, 33, 65, 37, 64, -1, -1, -1, -1, -1, 228, 231, 227, 233, 224, 219, 225, 230, 226, 232, 89, 87, -1, 88, 229, 90, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, -1, -1, -1, 101, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 100, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        field_c = false;
        field_e = 32;
        field_a = "Unfortunately we are unable to create an account for you at this time.";
    }
}
