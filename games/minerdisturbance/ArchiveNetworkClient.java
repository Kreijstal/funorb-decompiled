/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    SecondaryNodeQueue field_n;
    static int field_h;
    static String field_g;
    SecondaryNodeQueue field_i;
    static int field_f;
    SecondaryNodeQueue field_l;
    SecondaryNodeQueue field_m;
    int field_d;
    PacketBuffer field_k;
    long field_e;
    volatile int field_o;
    PacketBuffer field_a;
    byte field_b;
    volatile int field_j;
    NetworkArchiveRequest field_c;

    abstract void close(byte param0);

    abstract void attachSocket(Object param0, boolean param1, int param2);

    public static void resetStaticState(int param0) {
        field_g = null;
        if (param0 >= -11) {
          field_f = 16;
        }
    }

    final boolean isPrefetchQueueFull(byte param0) {
        if (param0 < -29) {
          return this.getPrefetchRequestCount(1461895584) >= 20 ? true : false;
        }
        this.isPrefetchQueueFull((byte) 86);
        return this.getPrefetchRequestCount(1461895584) >= 20 ? true : false;
    }

    final NetworkArchiveRequest enqueueRequest(byte param0, int param1, boolean param2, int param3, int param4) {
        long var6 = (long)param3 + ((long)param4 << 32);
        NetworkArchiveRequest var8 = new NetworkArchiveRequest();
        if (param1 != -21) {
          this.field_d = -79;
          var8.field_I = param0;
          var8.field_v = param2 ? true : false;
          var8.field_p = var6;
          if (param2) {
            if (!(this.getPriorityRequestCount(-11975) < 20)) {
              throw new RuntimeException();
            }
            this.field_n.addLast(var8, false);
          } else {
            if (!(20 > this.getPrefetchRequestCount(1461895584))) {
              throw new RuntimeException();
            }
            this.field_l.addLast(var8, false);
          }
          return var8;
        }
        var8.field_I = param0;
        var8.field_v = param2 ? true : false;
        var8.field_p = var6;
        if (param2) {
          if (!(this.getPriorityRequestCount(-11975) < 20)) {
            throw new RuntimeException();
          }
          this.field_n.addLast(var8, false);
        } else {
          if (!(20 > this.getPrefetchRequestCount(1461895584))) {
            throw new RuntimeException();
          }
          this.field_l.addLast(var8, false);
        }
        return var8;
    }

    final int getPrefetchRequestCount(int param0) {
        if (param0 != 1461895584) {
          return -16;
        }
        return this.field_l.size(-48) + this.field_m.size(param0 ^ 1461895675);
    }

    abstract void resetAfterValidationFailure(int param0);

    final int getPriorityRequestCount(int param0) {
        if (param0 == -11975) {
          return this.field_n.size(-69) + this.field_i.size(-63);
        }
        this.isPrefetchQueueFull((byte) 83);
        return this.field_n.size(-69) + this.field_i.size(-63);
    }

    final boolean isPriorityQueueFull(byte param0) {
        if (param0 == -111) {
          return 20 <= this.getPriorityRequestCount(-11975) ? true : false;
        }
        this.isPriorityQueueFull((byte) 74);
        return 20 <= this.getPriorityRequestCount(-11975) ? true : false;
    }

    abstract boolean pollNetwork(byte param0);

    ArchiveNetworkClient() {
        this.field_n = new SecondaryNodeQueue();
        this.field_i = new SecondaryNodeQueue();
        this.field_l = new SecondaryNodeQueue();
        this.field_m = new SecondaryNodeQueue();
        this.field_k = new PacketBuffer(6);
        this.field_o = 0;
        this.field_j = 0;
        this.field_b = (byte) 0;
        this.field_a = new PacketBuffer(10);
    }

    static {
        field_f = 50;
    }
}
