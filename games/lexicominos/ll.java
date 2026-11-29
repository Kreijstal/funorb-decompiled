/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ll {
    private ResourceArchive field_d;
    private WeightedLruCache field_g;
    static tf field_a;
    static int field_f;
    private ResourceArchive field_b;
    static String[] field_c;
    static String[] field_e;

    final me a(int param0, int param1) {
        me var3;
        byte[] var4;
        me var5;
        var3 = (me) (this.field_g.get((long)param1, 0));
        if (var3 != null) {
          return var3;
        }
        if (32768 > param1) {
          var4 = this.field_d.getFile(1, -27493, param1);
        } else {
          var4 = this.field_b.getFile(1, param0 ^ -48, 32767 & param1);
        }
        var5 = new me();
        if (param0 != 27467) {
          this.a(-98, 88);
        }
        if (var4 != null) {
          var5.a(new PacketBuffer(var4), 0);
        }
        if (param1 >= 32768) {
          var5.d((byte) -80);
        }
        this.field_g.putWithUnitWeight(var5, -25253, (long)param1);
        return var5;
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != 114) {
          ll.clearStaticReferences((byte) -124);
          field_c = null;
          field_e = null;
          return;
        }
        field_c = null;
        field_e = null;
    }

    private ll() throws Throwable {
        throw new Error();
    }

    static {
        field_c = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
        field_a = new tf();
        field_e = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
    }
}
