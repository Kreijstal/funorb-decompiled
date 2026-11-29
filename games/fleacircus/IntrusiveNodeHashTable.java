/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveNodeHashTable {
    private int field_h;
    static int[] field_k;
    private IntrusiveNode field_i;
    private int field_e;
    static String field_c;
    static QuickChatParameterType field_b;
    private IntrusiveNode[] field_g;
    static String field_f;
    static String field_d;
    private IntrusiveNode field_a;
    static int field_j;

    final IntrusiveNode next(byte param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int var3;
        IntrusiveNode var4;
        IntrusiveNode var5;
        IntrusiveNode var8;
        var3 = fleas.field_A ? 1 : 0;
        if (this.field_e <= 0) {
          do {
            if (this.field_e >= this.field_h) {
              if (param0 > 89) {
                return null;
              }
              this.field_h = 63;
              return null;
            }
            fieldTemp$1 = this.field_e;
            this.field_e = this.field_e + 1;
            var4 = this.field_g[fieldTemp$1].field_h;
          } while (this.field_g[-1 + this.field_e] == var4);
          this.field_a = var4.field_h;
          return var4;
        }
        if (this.field_a != this.field_g[this.field_e - 1]) {
          var8 = this.field_a;
          this.field_a = var8.field_h;
          return var8;
        }
        do {
          if (this.field_e >= this.field_h) {
            if (param0 > 89) {
              return null;
            }
            this.field_h = 63;
            return null;
          }
          fieldTemp$0 = this.field_e;
          this.field_e = this.field_e + 1;
          var5 = this.field_g[fieldTemp$0].field_h;
        } while (this.field_g[-1 + this.field_e] == var5);
        this.field_a = var5.field_h;
        return var5;
    }

    final static LoginMethodCookie[] getLoginIdentifierTypes(byte param0) {
        if (param0 == -116) {
          return new LoginMethodCookie[]{LabeledWidgetContainer.field_F, LoginPacketSupport.field_b, SecondaryNodeQueue.field_a};
        }
        field_j = 101;
        return new LoginMethodCookie[]{LabeledWidgetContainer.field_F, LoginPacketSupport.field_b, SecondaryNodeQueue.field_a};
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= 69) {
          field_d = null;
          field_b = null;
          field_k = null;
          field_c = null;
          field_f = null;
          return;
        }
        field_b = (QuickChatParameterType) null;
        field_d = null;
        field_b = null;
        field_k = null;
        field_c = null;
        field_f = null;
    }

    final IntrusiveNode first(boolean param0) {
        this.field_e = 0;
        if (!param0) {
          return (IntrusiveNode) null;
        }
        return this.next((byte) 102);
    }

    final IntrusiveNode findByKey(long param0, int param1) {
        IntrusiveNode var4;
        IntrusiveNode var5;
        int var6;
        IntrusiveNode var5Lifetime1;
        var6 = fleas.field_A ? 1 : 0;
        var4 = this.field_g[(int)((long)(-1 + this.field_h) & param0)];
        if (param1 == -1110) {
          this.field_i = var4.field_h;
          while (true) {
            if (this.field_i == var4) {
              this.field_i = null;
              return null;
            }
            if (this.field_i.field_c != param0) {
              this.field_i = this.field_i.field_h;
              continue;
            }
            break;
          }
          var5 = this.field_i;
          this.field_i = this.field_i.field_h;
          return var5;
        }
        IntrusiveNodeHashTable.clearStaticReferences((byte) 98);
        this.field_i = var4.field_h;
        while (true) {
          if (this.field_i == var4) {
            this.field_i = null;
            return null;
          }
          if (this.field_i.field_c != param0) {
            this.field_i = this.field_i.field_h;
            continue;
          }
          break;
        }
        var5Lifetime1 = this.field_i;
        this.field_i = this.field_i.field_h;
        return var5Lifetime1;
    }

    IntrusiveNodeHashTable(int param0) {
        int var2 = 0;
        IntrusiveNode dupTemp$1 = null;
        IntrusiveNode var3;
        this.field_e = 0;
        this.field_g = new IntrusiveNode[param0];
        this.field_h = param0;
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$1 = new IntrusiveNode();
          var3 = dupTemp$1;
          this.field_g[var2] = dupTemp$1;
          var3.field_h = var3;
          var3.field_a = var3;
        }
    }

    final void put(IntrusiveNode param0, boolean param1, long param2) {
        IntrusiveNode var5 = null;
        try {
          if (param0.field_a != null) {
            param0.unlink(-1);
          }
          if (!param1) {
            this.put((IntrusiveNode) null, true, 11L);
          }
          var5 = this.field_g[(int)(param2 & (long)(this.field_h - 1))];
          param0.field_h = var5;
          param0.field_a = var5.field_a;
          param0.field_a.field_h = param0;
          param0.field_h.field_a = param0;
          param0.field_c = param2;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "hc.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_c = "<%0>Bomb:<%1> when hit by a flea, the bomb explodes, destroying itself and the eight surrounding tiles. No fleas are harmed.";
        field_f = "There are three different types of tile you can place to help the fleas escape:";
        field_b = new QuickChatParameterType(9, 0, 4, 1);
        field_j = -1;
    }
}
