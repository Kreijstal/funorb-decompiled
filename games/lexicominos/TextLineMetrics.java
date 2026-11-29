/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextLineMetrics {
    int[] field_a;
    int field_c;
    static QuickChatParameterType field_b;
    int field_d;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 != 88) {
          field_b = (QuickChatParameterType) null;
        }
    }

    final int findNearestCharacterIndex(int param0, byte param1) {
        int var3 = 0;
        int var4;
        var4 = Lexicominos.field_L ? 1 : 0;
        if (param1 != -100) {
          this.field_c = -22;
        }
        if (this.field_a == null) {
          return 0;
        }
        if (this.field_a.length == 0) {
          return 0;
        }
        for (var3 = 1; var3 < this.field_a.length; var3++) {
          if (param0 < this.field_a[var3] + this.field_a[-1 + var3] >> 1) {
            return var3 - 1;
          }
        }
        return -1 + this.field_a.length;
    }

    final int getRightX(byte param0) {
        int stackIn_6_0 = 0;
        if (param0 <= 23) {
          this.field_c = 50;
        }
        if (null != this.field_a &&
          this.field_a.length != 0) {
          stackIn_6_0 = this.field_a[this.field_a.length - 1];
        } else {
          stackIn_6_0 = 0;
        }
        return stackIn_6_0;
    }

    TextLineMetrics(int param0, int param1, int param2) {
        this.field_a = new int[param2 + 1];
        this.field_d = param0;
        this.field_c = param1;
    }

    static {
        field_b = new QuickChatParameterType(8, 0, 4, 1);
    }
}
