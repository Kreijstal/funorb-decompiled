/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureFoodSlotEntry extends IntrusiveNode {
    static UiComponent field_g;
    static String field_f;
    int field_i;
    CreatureTableEntry field_h;
    static IndexedSprite[] field_j;

    public static void releaseStatics(int param0) {
        field_j = null;
        field_g = null;
        if (param0 < 70) {
          return;
        }
        field_f = null;
    }

    final CreatureFoodSlotEntry copyOptionSelection(byte param0) {
        if (param0 > 45) {
          return new CreatureFoodSlotEntry(this.field_h, this.field_i);
        }
        field_j = (IndexedSprite[]) null;
        return new CreatureFoodSlotEntry(this.field_h, this.field_i);
    }

    final static int highestSetBitMask(int param0, int param1) {
        int var2 = 0;
        if (param0 > 25) {
          var2 = param1 >>> 1;
          var2 = var2 | var2 >>> 1;
          var2 = var2 | var2 >>> 2;
          var2 = var2 | var2 >>> 4;
          var2 = var2 | var2 >>> 8;
          var2 = var2 | var2 >>> 16;
          return ~var2 & param1;
        }
        return -114;
    }

    CreatureFoodSlotEntry(CreatureTableEntry param0, int param1) {
        try {
          this.field_i = param1;
          this.field_h = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ho.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_f = "Hide private chat and appear offline to friends";
    }
}
