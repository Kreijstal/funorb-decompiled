/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class Js5Transport {
    static String[] field_n;
    DualNodeDeque field_a;
    DualNodeDeque field_h;
    static QuickChatParameterKind field_p;
    static int field_i;
    static String field_e;
    DualNodeDeque field_m;
    DualNodeDeque field_b;
    PacketBuffer field_d;
    int field_l;
    long field_o;
    volatile int field_g;
    byte field_f;
    PacketBuffer field_c;
    volatile int field_k;
    NetworkArchiveRequest field_j;

    abstract boolean pollNetwork(int param0);

    final int getPriorityRequestCount(byte param0) {
        if (param0 == 0) {
          return this.field_a.size(param0 ^ -24088) + this.field_h.size(param0 ^ -24088);
        }
        this.isPriorityQueueFull(23);
        return this.field_a.size(param0 ^ -24088) + this.field_h.size(param0 ^ -24088);
    }

    abstract void attachSocket(Object param0, boolean param1, byte param2);

    public static void clearStaticReferences(byte param0) {
        field_p = null;
        int var1 = 10 / ((-1 - param0) / 37);
        field_n = null;
        field_e = null;
    }

    final boolean isPriorityQueueFull(int param0) {
        if (param0 == 20) {
          return 20 <= this.getPriorityRequestCount((byte) 0) ? true : false;
        }
        this.field_a = (DualNodeDeque) null;
        return 20 <= this.getPriorityRequestCount((byte) 0) ? true : false;
    }

    final NetworkArchiveRequest enqueueRequest(byte param0, int param1, boolean param2, byte param3, int param4) {
        NetworkArchiveRequest stackIn_3_0 = null;
        boolean stackIn_4_1 = false;
        NetworkArchiveRequest stackIn_15_0 = null;
        boolean stackIn_16_1 = false;
        long var6;
        NetworkArchiveRequest var8;
        var6 = ((long)param1 << 32) + (long)param4;
        var8 = new NetworkArchiveRequest();
        var8.field_l = var6;
        var8.field_y = param0;
        if (param3 == -51) {
          stackIn_15_0 = var8;
          stackIn_16_1 = (!param2) ? false : true;
          stackIn_15_0.field_w = stackIn_16_1;
        } else {
          this.resetAfterValidationFailure((byte) -94);
          stackIn_3_0 = var8;
          stackIn_4_1 = (!param2) ? false : true;
          stackIn_3_0.field_w = stackIn_4_1;
        }
        if (param2) {
          if (this.getPriorityRequestCount((byte) 0) >= 20) {
            throw new RuntimeException();
          }
          this.field_a.addLast((byte) 119, var8);
          return var8;
        }
        if (this.getPrefetchRequestCount(-6292) >= 20) {
          throw new RuntimeException();
        }
        this.field_m.addLast((byte) 121, var8);
        return var8;
    }

    abstract void resetAfterValidationFailure(byte param0);

    final boolean isPrefetchQueueFull(byte param0) {
        if (param0 > 100) {
          return this.getPrefetchRequestCount(-6292) >= 20 ? true : false;
        }
        this.close((byte) 57);
        return this.getPrefetchRequestCount(-6292) >= 20 ? true : false;
    }

    final int getPrefetchRequestCount(int param0) {
        if (param0 != -6292) {
          return -67;
        }
        return this.field_m.size(param0 ^ 18052) + this.field_b.size(-24088);
    }

    abstract void close(byte param0);

    Js5Transport() {
        this.field_a = new DualNodeDeque();
        this.field_h = new DualNodeDeque();
        this.field_m = new DualNodeDeque();
        this.field_b = new DualNodeDeque();
        this.field_d = new PacketBuffer(6);
        this.field_g = 0;
        this.field_k = 0;
        this.field_f = (byte) 0;
        this.field_c = new PacketBuffer(10);
    }

    static {
        field_e = "Open in popup window";
        field_i = 20;
        field_p = new QuickChatParameterKind(4, 1, 1, 1);
    }
}
