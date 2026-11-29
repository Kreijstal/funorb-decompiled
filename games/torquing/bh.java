/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class bh {
    static int field_b;
    static AccountRequestState field_a;
    static IntrusiveDeque field_c;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        if (param0 > -23) {
          bh.clearStaticReferences(-35);
        }
    }

    final static void a(int param0, byte param1, int param2, int param3) {
        if (param1 == 23) {
          TooltipPanel.field_c = param3;
          cc.field_c = param0;
          TriangleContactSupport.field_l = param2;
          return;
        }
        bh.a(60, (byte) 96, -89, -108);
        TooltipPanel.field_c = param3;
        cc.field_c = param0;
        TriangleContactSupport.field_l = param2;
    }

    static {
        field_c = new IntrusiveDeque();
    }
}
