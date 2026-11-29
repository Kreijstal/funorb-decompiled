/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryNodeHashTable {
    private DualLinkNode field_c;
    private DualLinkNode[] field_b;
    static String field_e;
    static String field_a;
    private long field_f;
    private int field_d;

    final void put(int param0, DualLinkNode param1, long param2) {
        DualLinkNode var5 = null;
        try {
          if (param1.field_g != null) {
            param1.unlinkSecondary(-1);
          }
          var5 = this.field_b[(int)((long)(param0 + this.field_d) & param2)];
          param1.field_f = var5;
          param1.field_g = var5.field_g;
          param1.field_g.field_f = param1;
          param1.field_h = param2;
          param1.field_f.field_g = param1;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "k.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void initializePunctuationKeyMappings(int param0) {
        WhirlpoolLookupTables.field_a[61] = 27;
        WhirlpoolLookupTables.field_a[92] = 74;
        WhirlpoolLookupTables.field_a[91] = 42;
        WhirlpoolLookupTables.field_a[93] = 43;
        WhirlpoolLookupTables.field_a[44] = 71;
        WhirlpoolLookupTables.field_a[45] = 26;
        if (param0 != 0) {
          SecondaryNodeHashTable.takeAccountNameCheckResult((byte) 21);
          WhirlpoolLookupTables.field_a[520] = 59;
          WhirlpoolLookupTables.field_a[222] = 58;
          WhirlpoolLookupTables.field_a[192] = 28;
          WhirlpoolLookupTables.field_a[59] = 57;
          WhirlpoolLookupTables.field_a[47] = 73;
          WhirlpoolLookupTables.field_a[46] = 72;
          return;
        }
        WhirlpoolLookupTables.field_a[520] = 59;
        WhirlpoolLookupTables.field_a[222] = 58;
        WhirlpoolLookupTables.field_a[192] = 28;
        WhirlpoolLookupTables.field_a[59] = 57;
        WhirlpoolLookupTables.field_a[47] = 73;
        WhirlpoolLookupTables.field_a[46] = 72;
    }

    final static Boolean takeAccountNameCheckResult(byte param0) {
        int var1 = 112 / ((50 - param0) / 52);
        Boolean var2 = CrossCheckboxPainter.field_h;
        CrossCheckboxPainter.field_h = null;
        return var2;
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_e = null;
        if (param0 <= -77) {
          return;
        }
        SecondaryNodeHashTable.clearStaticReferences((byte) -75);
    }

    final DualLinkNode findNextByKey(byte param0) {
        DualLinkNode var2 = null;
        DualLinkNode var3 = null;
        int var4 = OrbDefence.field_D ? 1 : 0;
        DualLinkNode var2Lifetime1;
        DualLinkNode var3Lifetime1;
        if (null == this.field_c) {
          return null;
        }
        if (param0 >= -9) {
          SecondaryNodeHashTable.clearStaticReferences((byte) -31);
          var2 = this.field_b[(int)(this.field_f & (long)(-1 + this.field_d))];
          while (this.field_c != var2) {
            if (this.field_c.field_h == this.field_f) {
              var3 = this.field_c;
              this.field_c = this.field_c.field_f;
              return var3;
            }
            this.field_c = this.field_c.field_f;
          }
          this.field_c = null;
          return null;
        }
        var2Lifetime1 = this.field_b[(int)(this.field_f & (long)(-1 + this.field_d))];
        while (this.field_c != var2Lifetime1) {
          if (this.field_c.field_h == this.field_f) {
            var3Lifetime1 = this.field_c;
            this.field_c = this.field_c.field_f;
            return var3Lifetime1;
          }
          this.field_c = this.field_c.field_f;
        }
        this.field_c = null;
        return null;
    }

    final DualLinkNode findByKey(byte param0, long param1) {
        DualLinkNode var5 = null;
        int var6 = OrbDefence.field_D ? 1 : 0;
        DualLinkNode var5Lifetime1;
        this.field_f = param1;
        DualLinkNode var4 = this.field_b[(int)(param1 & (long)(-1 + this.field_d))];
        this.field_c = var4.field_f;
        if (param0 > 97) {
          while (this.field_c != var4) {
            if (~this.field_c.field_h == ~param1) {
              var5 = this.field_c;
              this.field_c = this.field_c.field_f;
              return var5;
            }
            this.field_c = this.field_c.field_f;
          }
          this.field_c = null;
          return null;
        }
        field_a = (String) null;
        while (this.field_c != var4) {
          if (~this.field_c.field_h == ~param1) {
            var5Lifetime1 = this.field_c;
            this.field_c = this.field_c.field_f;
            return var5Lifetime1;
          }
          this.field_c = this.field_c.field_f;
        }
        this.field_c = null;
        return null;
    }

    SecondaryNodeHashTable(int param0) {
        int var2 = 0;
        DualLinkNode dupTemp$1 = null;
        DualLinkNode var3;
        this.field_b = new DualLinkNode[param0];
        this.field_d = param0;
        for (var2 = 0; var2 < param0; var2++) {
          dupTemp$1 = new DualLinkNode();
          var3 = dupTemp$1;
          this.field_b[var2] = dupTemp$1;
          var3.field_g = var3;
          var3.field_f = var3;
        }
    }

    static {
        field_e = "start members game";
        field_a = "SNEAKO";
    }
}
