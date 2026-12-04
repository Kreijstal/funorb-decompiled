/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static int field_g;
    static int field_l;
    static boolean field_o;
    SecondaryIntrusiveDeque field_m;
    static int[] field_b;
    SecondaryIntrusiveDeque field_f;
    SecondaryIntrusiveDeque field_k;
    SecondaryIntrusiveDeque field_a;
    PacketBuffer field_n;
    int field_c;
    long field_e;
    PacketBuffer field_i;
    volatile int field_j;
    byte field_d;
    volatile int field_p;
    NetworkArchiveRequest field_h;

    abstract void attachSocket(boolean param0, Object param1, boolean param2);

    final int getPrefetchRequestCount(int param0) {
        if (param0 != 20) {
          return -98;
        }
        return this.field_k.countWithOffset(0) + this.field_a.countWithOffset(param0 ^ 20);
    }

    public static void resetStaticState(int param0) {
        field_b = null;
        if (param0 != 12554) {
          field_l = -115;
        }
    }

    abstract void resetAfterValidationFailure(int param0);

    abstract boolean pollNetwork(byte param0);

    final boolean isPriorityQueueFull(byte param0) {
        if (param0 < -34) {
          return 20 <= this.getPriorityRequestCount(20) ? true : false;
        }
        this.getPriorityRequestCount(123);
        return 20 <= this.getPriorityRequestCount(20) ? true : false;
    }

    final int getPriorityRequestCount(int param0) {
        if (param0 == 20) {
          return this.field_m.countWithOffset(param0 - 20) + this.field_f.countWithOffset(0);
        }
        Object var3 = (Object) null;
        this.attachSocket(true, (Object) null, false);
        return this.field_m.countWithOffset(param0 - 20) + this.field_f.countWithOffset(0);
    }

    final NetworkArchiveRequest enqueueRequest(boolean param0, int param1, int param2, int param3, byte param4) {
        NetworkArchiveRequest stackIn_3_0 = null;
        boolean stackIn_4_1 = false;
        NetworkArchiveRequest stackIn_16_0 = null;
        boolean stackIn_17_1 = false;
        long var6;
        NetworkArchiveRequest var8;
        Object var9;
        long var6Lifetime1;
        NetworkArchiveRequest var8Lifetime1;
        if (param1 == 18303) {
          var6 = (long)param2 + ((long)param3 << 32);
          var8 = new NetworkArchiveRequest();
          var8.field_u = param4;
          var8.field_k = var6;
          stackIn_16_0 = var8;
          stackIn_17_1 = (!param0) ? false : true;
          stackIn_16_0.field_q = stackIn_17_1;
          if (param0) {
            if (20 <= this.getPriorityRequestCount(param1 ^ 18283)) {
              throw new RuntimeException();
            }
            this.field_m.addLast((byte) 110, var8);
          } else {
            if (this.getPrefetchRequestCount(20) >= 20) {
              throw new RuntimeException();
            }
            this.field_k.addLast((byte) 100, var8);
          }
          return var8;
        }
        var9 = (Object) null;
        this.attachSocket(true, (Object) null, false);
        var6Lifetime1 = (long)param2 + ((long)param3 << 32);
        var8Lifetime1 = new NetworkArchiveRequest();
        var8Lifetime1.field_u = param4;
        var8Lifetime1.field_k = var6Lifetime1;
        stackIn_3_0 = var8Lifetime1;
        stackIn_4_1 = (!param0) ? false : true;
        stackIn_3_0.field_q = stackIn_4_1;
        if (param0) {
          if (20 <= this.getPriorityRequestCount(param1 ^ 18283)) {
            throw new RuntimeException();
          }
          this.field_m.addLast((byte) 110, var8Lifetime1);
        } else {
          if (this.getPrefetchRequestCount(20) >= 20) {
            throw new RuntimeException();
          }
          this.field_k.addLast((byte) 100, var8Lifetime1);
        }
        return var8Lifetime1;
    }

    abstract void close(byte param0);

    final boolean isPrefetchQueueFull(int param0) {
        if (param0 == -21) {
          return this.getPrefetchRequestCount(20) >= 20 ? true : false;
        }
        this.field_i = (PacketBuffer) null;
        return this.getPrefetchRequestCount(20) >= 20 ? true : false;
    }

    ArchiveNetworkClient() {
        this.field_m = new SecondaryIntrusiveDeque();
        this.field_f = new SecondaryIntrusiveDeque();
        this.field_k = new SecondaryIntrusiveDeque();
        this.field_a = new SecondaryIntrusiveDeque();
        this.field_n = new PacketBuffer(6);
        this.field_j = 0;
        this.field_d = (byte) 0;
        this.field_p = 0;
        this.field_i = new PacketBuffer(10);
    }

    static {
        field_b = new int[4];
    }
}
