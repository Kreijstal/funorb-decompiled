/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveNodeHashTable {
    private IntrusiveNode field_i;
    private IntrusiveNode[] field_h;
    static String field_e;
    private int field_n;
    static int field_k;
    private IntrusiveNode field_d;
    private int field_g;
    static String field_f;
    static int field_c;
    static PacketBuffer field_b;
    static PcmStreamMixer field_j;
    static boolean field_a;
    static int[] field_m;
    static int field_l;

    final static void drawRaidStatIconAndValue(int param0, int param1, int param2, RgbSprite param3, int param4, int param5) {
        try {
          param3.draw(param4, param5);
          DungeonOverviewScreen.field_v.drawString(Integer.toString(param0), 20 + param4, (param3.field_v + ChatMessage.field_b.field_H >> 1) + param5, param2, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "wa.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    final IntrusiveNode findByKey(long param0, int param1) {
        IntrusiveNode var4;
        IntrusiveNode var5;
        int var6;
        IntrusiveNode var4Lifetime1;
        IntrusiveNode var5Lifetime1;
        var6 = DungeonAssault.field_K;
        if (param1 == 8) {
          var4 = this.field_h[(int)((long)(-1 + this.field_n) & param0)];
          this.field_d = var4.previous;
          while (true) {
            if (this.field_d == var4) {
              this.field_d = null;
              return null;
            }
            if (~this.field_d.key != ~param0) {
              this.field_d = this.field_d.previous;
              continue;
            }
            break;
          }
          var5 = this.field_d;
          this.field_d = this.field_d.previous;
          return var5;
        }
        field_b = (PacketBuffer) null;
        var4Lifetime1 = this.field_h[(int)((long)(-1 + this.field_n) & param0)];
        this.field_d = var4Lifetime1.previous;
        while (true) {
          if (this.field_d == var4Lifetime1) {
            this.field_d = null;
            return null;
          }
          if (~this.field_d.key != ~param0) {
            this.field_d = this.field_d.previous;
            continue;
          }
          break;
        }
        var5Lifetime1 = this.field_d;
        this.field_d = this.field_d.previous;
        return var5Lifetime1;
    }

    final IntrusiveNode first(boolean param0) {
        if (!param0) {
          field_l = -108;
          this.field_g = 0;
          return this.next(4318);
        }
        this.field_g = 0;
        return this.next(4318);
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_m = null;
        field_j = null;
        if (param0 != 23413) {
          RgbSprite var2 = (RgbSprite) null;
          IntrusiveNodeHashTable.setMembershipGameLogo(-5, (RgbSprite) null);
          field_f = null;
          field_e = null;
          return;
        }
        field_f = null;
        field_e = null;
    }

    final static void setMembershipGameLogo(int param0, RgbSprite param1) {
        try {
          if (param0 < 116) {
            field_m = (int[]) null;
          }
          WhirlpoolHasher.field_b = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "wa.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static int[] createEightSlotWorkArray(int param0) {
        if (param0 != -1) {
          IntrusiveNodeHashTable.createEightSlotWorkArray(20);
          return new int[8];
        }
        return new int[8];
    }

    final IntrusiveNode next(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int var3;
        IntrusiveNode var4;
        IntrusiveNode var7;
        IntrusiveNode var8;
        var3 = DungeonAssault.field_K;
        if (0 >= this.field_g) {
          if (param0 != 4318) {
            return (IntrusiveNode) null;
          }
          do {
            if (this.field_g >= this.field_n) {
              return null;
            }
            fieldTemp$0 = this.field_g;
            this.field_g = this.field_g + 1;
            var8 = this.field_h[fieldTemp$0].previous;
          } while (this.field_h[this.field_g - 1] == var8);
          this.field_i = var8.previous;
          return var8;
        }
        if (this.field_h[this.field_g - 1] != this.field_i) {
          var7 = this.field_i;
          this.field_i = var7.previous;
          return var7;
        }
        if (param0 != 4318) {
          return (IntrusiveNode) null;
        }
        do {
          if (this.field_g >= this.field_n) {
            return null;
          }
          fieldTemp$1 = this.field_g;
          this.field_g = this.field_g + 1;
          var4 = this.field_h[fieldTemp$1].previous;
        } while (this.field_h[this.field_g - 1] == var4);
        this.field_i = var4.previous;
        return var4;
    }

    final void put(IntrusiveNode param0, int param1, long param2) {
        IntrusiveNode var5 = null;
        try {
          if (null != param0.next) {
            param0.unlink(false);
          }
          var5 = this.field_h[(int)(param2 & (long)(this.field_n - 1))];
          param0.next = var5.next;
          param0.previous = var5;
          param0.next.previous = param0;
          if (param1 != 12460) {
            field_e = (String) null;
          }
          param0.previous.next = param0;
          param0.key = param2;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "wa.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    IntrusiveNodeHashTable(int param0) {
        int var2 = 0;
        IntrusiveNode dupTemp$1 = null;
        IntrusiveNode var3;
        this.field_g = 0;
        this.field_h = new IntrusiveNode[param0];
        this.field_n = param0;
        for (var2 = 0; var2 < param0; var2++) {
          dupTemp$1 = new IntrusiveNode();
          var3 = dupTemp$1;
          this.field_h[var2] = dupTemp$1;
          var3.next = var3;
          var3.previous = var3;
        }
    }

    static {
        field_e = "Account created successfully!";
        field_f = "You have never raided a dungeon.";
        field_k = 5;
        field_c = -1;
    }
}
