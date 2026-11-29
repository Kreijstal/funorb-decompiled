/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryNodeHashTable {
    private long field_e;
    static int[] field_b;
    private DualLinkNode field_d;
    static int field_a;
    static String field_h;
    private int field_g;
    static int[] field_f;
    private DualLinkNode[] field_c;

    final DualLinkNode findFirstByKey(long param0, int param1) {
        DualLinkNode var4;
        DualLinkNode var5;
        int var6;
        var6 = fleas.field_A ? 1 : 0;
        if (param1 != 16571) {
          return (DualLinkNode) null;
        }
        this.field_e = param0;
        var4 = this.field_c[(int)((long)(-1 + this.field_g) & param0)];
        this.field_d = var4.field_p;
        while (true) {
          if (var4 == this.field_d) {
            this.field_d = null;
            return null;
          }
          if (this.field_d.field_j != param0) {
            this.field_d = this.field_d.field_p;
            continue;
          }
          break;
        }
        var5 = this.field_d;
        this.field_d = this.field_d.field_p;
        return var5;
    }

    final DualLinkNode findNextByKey(int param0) {
        DualLinkNode var2;
        DualLinkNode var3;
        int var4;
        DualLinkNode var3Lifetime1;
        var4 = fleas.field_A ? 1 : 0;
        if (this.field_d == null) {
          return null;
        }
        var2 = this.field_c[(int)(this.field_e & (long)(this.field_g - 1))];
        if (param0 <= -60) {
          while (true) {
            if (var2 == this.field_d) {
              this.field_d = null;
              return null;
            }
            if (~this.field_d.field_j != ~this.field_e) {
              this.field_d = this.field_d.field_p;
              continue;
            }
            break;
          }
          var3 = this.field_d;
          this.field_d = this.field_d.field_p;
          return var3;
        }
        field_a = -114;
        while (true) {
          if (var2 == this.field_d) {
            this.field_d = null;
            return null;
          }
          if (~this.field_d.field_j != ~this.field_e) {
            this.field_d = this.field_d.field_p;
            continue;
          }
          break;
        }
        var3Lifetime1 = this.field_d;
        this.field_d = this.field_d.field_p;
        return var3Lifetime1;
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_h = null;
        field_b = null;
        if (param0 == 0) {
          return;
        }
        field_h = (String) null;
    }

    SecondaryNodeHashTable(int param0) {
        int var2 = 0;
        DualLinkNode dupTemp$1 = null;
        DualLinkNode var3;
        this.field_c = new DualLinkNode[param0];
        this.field_g = param0;
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$1 = new DualLinkNode();
          var3 = dupTemp$1;
          this.field_c[var2] = dupTemp$1;
          var3.field_m = var3;
          var3.field_p = var3;
        }
    }

    final void put(DualLinkNode param0, int param1, long param2) {
        DualLinkNode var5 = null;
        try {
          if (null != param0.field_m) {
            param0.unlinkSecondary(param1 ^ -103);
          }
          var5 = this.field_c[(int)((long)(param1 + this.field_g) & param2)];
          param0.field_m = var5.field_m;
          param0.field_p = var5;
          param0.field_m.field_p = param0;
          param0.field_p.field_m = param0;
          param0.field_j = param2;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "qk.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_b = new int[128];
        field_a = 0;
        field_f = new int[8192];
        field_h = "Create a free Account";
    }
}
