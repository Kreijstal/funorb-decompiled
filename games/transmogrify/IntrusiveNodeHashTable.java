/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveNodeHashTable {
    private int field_d;
    private int field_f;
    private IntrusiveNode[] field_e;
    private IntrusiveNode field_b;
    private IntrusiveNode field_a;
    static boolean field_c;

    final IntrusiveNode next(int param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int var2;
        int var3;
        IntrusiveNode var4;
        IntrusiveNode var5;
        IntrusiveNode var8;
        var3 = Transmogrify.field_A ? 1 : 0;
        if (this.field_f <= 0) {
          do {
            if (this.field_d <= this.field_f) {
              var2 = 6 % ((-26 - param0) / 58);
              return null;
            }
            fieldTemp$1 = this.field_f;
            this.field_f = this.field_f + 1;
            var4 = this.field_e[fieldTemp$1].next;
          } while (this.field_e[this.field_f - 1] == var4);
          this.field_a = var4.next;
          return var4;
        }
        if (this.field_a != this.field_e[this.field_f - 1]) {
          var8 = this.field_a;
          this.field_a = var8.next;
          return var8;
        }
        do {
          if (this.field_d <= this.field_f) {
            var2 = 6 % ((-26 - param0) / 58);
            return null;
          }
          fieldTemp$0 = this.field_f;
          this.field_f = this.field_f + 1;
          var5 = this.field_e[fieldTemp$0].next;
        } while (this.field_e[this.field_f - 1] == var5);
        this.field_a = var5.next;
        return var5;
    }

    final IntrusiveNode findByKey(long param0, int param1) {
        IntrusiveNode var5 = null;
        int var6 = Transmogrify.field_A ? 1 : 0;
        IntrusiveNode var4 = this.field_e[(int)((long)(-1 + this.field_d) & param0)];
        this.field_b = var4.next;
        while (this.field_b != var4) {
          if (~this.field_b.key == ~param0) {
            var5 = this.field_b;
            this.field_b = this.field_b.next;
            return var5;
          }
          this.field_b = this.field_b.next;
        }
        this.field_b = null;
        if (param1 != 0) {
          IntrusiveNode var7 = (IntrusiveNode) null;
          this.put(28L, (byte) 9, (IntrusiveNode) null);
          return null;
        }
        return null;
    }

    final IntrusiveNode first(int param0) {
        if (param0 == 1000) {
          this.field_f = 0;
          return this.next(71);
        }
        PcmStream var3 = (PcmStream) null;
        IntrusiveNodeHashTable.createDelayedPcmStream((PcmStream) null, 122, -2);
        this.field_f = 0;
        return this.next(71);
    }

    final void put(long param0, byte param1, IntrusiveNode param2) {
        IntrusiveNode var5 = null;
        try {
          if (null != param2.previous) {
            param2.unlink(5);
          }
          var5 = this.field_e[(int)(param0 & (long)(-1 + this.field_d))];
          param2.next = var5;
          int var6 = 70 / ((3 - param1) / 58);
          param2.previous = var5.previous;
          param2.previous.next = param2;
          param2.next.previous = param2;
          param2.key = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "fl.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static DelayedPcmStream createDelayedPcmStream(PcmStream param0, int param1, int param2) {
        RuntimeException var3 = null;
        DelayedPcmStream stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -11039) {
            field_c = true;
          }
          stackIn_3_0 = new DelayedPcmStream(param0, param2 * AudioOutput.field_p / 1000);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("fl.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    IntrusiveNodeHashTable(int param0) {
        int var2 = 0;
        IntrusiveNode dupTemp$1 = null;
        IntrusiveNode var3;
        this.field_f = 0;
        this.field_e = new IntrusiveNode[param0];
        this.field_d = param0;
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$1 = new IntrusiveNode();
          var3 = dupTemp$1;
          this.field_e[var2] = dupTemp$1;
          var3.next = var3;
          var3.previous = var3;
        }
    }

    static {
    }
}
