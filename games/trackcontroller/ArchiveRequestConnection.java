/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequestConnection {
    SecondaryNodeQueueWithCursor field_f;
    SecondaryNodeQueueWithCursor field_c;
    SecondaryNodeQueueWithCursor field_h;
    SecondaryNodeQueueWithCursor field_k;
    int field_d;
    long field_j;
    PacketBuffer field_g;
    volatile int field_b;
    byte field_i;
    PacketBuffer field_a;
    volatile int field_e;
    NetworkArchiveRequest field_l;

    final static int roundUpToMultipleOfEight(byte param0, int param1) {
        int var2 = -94 / ((55 - param0) / 54);
        int var3 = 0;
        if ((param1 & 7) != 0) {
          var3 = 8 - (7 & param1);
        }
        int var4 = param1 + var3;
        return var4;
    }

    abstract void resetAfterValidationFailure(byte param0);

    final int getPriorityRequestCount(byte param0) {
        if (param0 == 105) {
          return this.field_f.size((byte) -117) + this.field_c.size((byte) -79);
        }
        this.field_f = (SecondaryNodeQueueWithCursor) null;
        return this.field_f.size((byte) -117) + this.field_c.size((byte) -79);
    }

    abstract void close(byte param0);

    final int getPrefetchRequestCount(int param0) {
        if (param0 == 7) {
          return this.field_h.size((byte) -127) + this.field_k.size((byte) -57);
        }
        this.getPriorityRequestCount((byte) -121);
        return this.field_h.size((byte) -127) + this.field_k.size((byte) -57);
    }

    final boolean isPriorityQueueFull(int param0) {
        if (param0 != -18316) {
          return false;
        }
        return this.getPriorityRequestCount((byte) 105) >= 20 ? true : false;
    }

    abstract void attachSocket(byte param0, boolean param1, Object param2);

    abstract boolean pollNetwork(int param0);

    final NetworkArchiveRequest enqueueRequest(int param0, boolean param1, boolean param2, int param3, byte param4) {
        NetworkArchiveRequest stackIn_3_0 = null;
        boolean stackIn_4_1 = false;
        NetworkArchiveRequest stackIn_16_0 = null;
        boolean stackIn_17_1 = false;
        long var6;
        NetworkArchiveRequest var8;
        long var6Lifetime1;
        NetworkArchiveRequest var8Lifetime1;
        if (!param2) {
          var6 = (long)param3 + ((long)param0 << 32);
          var8 = new NetworkArchiveRequest();
          var8.field_m = var6;
          stackIn_16_0 = var8;
          stackIn_17_1 = (!param1) ? false : true;
          stackIn_16_0.field_q = stackIn_17_1;
          var8.field_B = param4;
          if (!param1) {
            if (20 <= this.getPrefetchRequestCount(7)) {
              throw new RuntimeException();
            }
            this.field_h.addLast(var8, true);
            return var8;
          }
          if (this.getPriorityRequestCount((byte) 105) >= 20) {
            throw new RuntimeException();
          }
          this.field_f.addLast(var8, true);
          return var8;
        }
        this.field_i = (byte) -39;
        var6Lifetime1 = (long)param3 + ((long)param0 << 32);
        var8Lifetime1 = new NetworkArchiveRequest();
        var8Lifetime1.field_m = var6Lifetime1;
        stackIn_3_0 = var8Lifetime1;
        stackIn_4_1 = (!param1) ? false : true;
        stackIn_3_0.field_q = stackIn_4_1;
        var8Lifetime1.field_B = param4;
        if (!param1) {
          if (20 <= this.getPrefetchRequestCount(7)) {
            throw new RuntimeException();
          }
          this.field_h.addLast(var8Lifetime1, true);
          return var8Lifetime1;
        }
        if (this.getPriorityRequestCount((byte) 105) >= 20) {
          throw new RuntimeException();
        }
        this.field_f.addLast(var8Lifetime1, true);
        return var8Lifetime1;
    }

    final boolean isPrefetchQueueFull(int param0) {
        if (param0 == -28419) {
          return this.getPrefetchRequestCount(7) >= 20 ? true : false;
        }
        this.field_b = 112;
        return this.getPrefetchRequestCount(7) >= 20 ? true : false;
    }

    ArchiveRequestConnection() {
        this.field_f = new SecondaryNodeQueueWithCursor();
        this.field_c = new SecondaryNodeQueueWithCursor();
        this.field_h = new SecondaryNodeQueueWithCursor();
        this.field_k = new SecondaryNodeQueueWithCursor();
        this.field_g = new PacketBuffer(6);
        this.field_e = 0;
        this.field_i = (byte) 0;
        this.field_b = 0;
        this.field_a = new PacketBuffer(10);
    }

    static {
    }
}
