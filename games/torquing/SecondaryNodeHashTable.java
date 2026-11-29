/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryNodeHashTable {
    static int[] field_a;
    static int[] field_b;
    private DualLinkNode field_f;
    private int field_e;
    private DualLinkNode[] field_c;
    private long field_d;

    final DualLinkNode findNextByKey(int param0) {
        DualLinkNode var2;
        DualLinkNode var3;
        int var4;
        var4 = Torquing.field_u;
        if (null == this.field_f) {
          return null;
        }
        var2 = this.field_c[(int)(this.field_d & (long)(this.field_e + param0))];
        while (true) {
          if (this.field_f == var2) {
            this.field_f = null;
            return null;
          }
          if (this.field_f.field_l != this.field_d) {
            this.field_f = this.field_f.field_p;
            continue;
          }
          break;
        }
        var3 = this.field_f;
        this.field_f = this.field_f.field_p;
        return var3;
    }

    final DualLinkNode get(long param0, int param1) {
        DualLinkNode var4;
        int var5_int;
        DualLinkNode var5;
        int var6;
        var6 = Torquing.field_u;
        this.field_d = param0;
        var4 = this.field_c[(int)(param0 & (long)(this.field_e - 1))];
        this.field_f = var4.field_p;
        while (true) {
          if (var4 == this.field_f) {
            var5_int = -54 / ((24 - param1) / 36);
            this.field_f = null;
            return null;
          }
          if (param0 != this.field_f.field_l) {
            this.field_f = this.field_f.field_p;
            continue;
          }
          break;
        }
        var5 = this.field_f;
        this.field_f = this.field_f.field_p;
        return var5;
    }

    final void put(DualLinkNode param0, long param1, int param2) {
        DualLinkNode var5 = null;
        try {
          if (param2 != 0) {
            this.get(-67L, 6);
          }
          if (param0.field_j != null) {
            param0.unlinkSecondary(0);
          }
          var5 = this.field_c[(int)((long)(-1 + this.field_e) & param1)];
          param0.field_p = var5;
          param0.field_j = var5.field_j;
          param0.field_j.field_p = param0;
          param0.field_p.field_j = param0;
          param0.field_l = param1;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "uk.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static boolean hasSingleBitSetOrZero(boolean param0, int param1) {
        if (!param0) {
          return param1 == (-param1 & param1) ? true : false;
        }
        field_b = (int[]) null;
        return param1 == (-param1 & param1) ? true : false;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 != 0) {
          field_b = (int[]) null;
        }
    }

    SecondaryNodeHashTable(int param0) {
        int var2 = 0;
        DualLinkNode dupTemp$0 = null;
        DualLinkNode var3 = null;
        this.field_c = new DualLinkNode[param0];
        this.field_e = param0;
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$0 = new DualLinkNode();
          var3 = dupTemp$0;
          this.field_c[var2] = dupTemp$0;
          var3.field_p = var3;
          var3.field_j = var3;
        }
    }

    static {
        field_b = new int[256];
    }
}
