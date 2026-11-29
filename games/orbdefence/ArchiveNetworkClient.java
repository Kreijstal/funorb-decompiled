/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static String field_i;
    static FrameTimer field_g;
    static SecondaryNodeHashTable field_c;
    SecondaryNodeDeque field_d;
    static String field_o;
    SecondaryNodeDeque field_p;
    SecondaryNodeDeque field_k;
    SecondaryNodeDeque field_f;
    int field_e;
    PacketBuffer field_l;
    long field_j;
    volatile int field_b;
    PacketBuffer field_m;
    volatile int field_n;
    byte field_h;
    NetworkArchiveRequest field_a;

    abstract void close(int param0);

    final boolean isPriorityQueueFull(int param0) {
        if (param0 >= -4) {
          return true;
        }
        return this.getPriorityRequestCount(-119) >= 20 ? true : false;
    }

    final boolean isPrefetchQueueFull(boolean param0) {
        if (param0) {
          return false;
        }
        return this.getPrefetchRequestCount(89) >= 20 ? true : false;
    }

    final int getPriorityRequestCount(int param0) {
        if (param0 > -112) {
          return 126;
        }
        return this.field_d.size((byte) -4) + this.field_p.size((byte) -4);
    }

    abstract boolean pollNetwork(int param0);

    static int bitwiseOr(int param0, int param1) {
        return param0 | param1;
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_i = null;
        field_o = null;
        if (param0 != 1) {
          return;
        }
        field_c = null;
    }

    final static int bitLength(boolean param0, int param1) {
        int var2;
        int var2Lifetime1;
        if (param1 == 0) {
          return 0;
        }
        if (param1 > 0) {
          var2 = 1;
          if (param1 > 65535) {
            param1 = param1 >> 16;
            var2 += 16;
          }
          if (param1 > 255) {
            var2 += 8;
            param1 = param1 >> 8;
          }
          if (15 < param1) {
            param1 = param1 >> 4;
            var2 += 4;
          }
          if (3 < param1) {
            param1 = param1 >> 2;
            var2 += 2;
          }
          if (param1 > 1) {
            param1 = param1 >> 1;
            var2++;
          }
          return var2;
        }
        var2Lifetime1 = 2;
        if (param0) {
          return -68;
        }
        if (param1 < -65536) {
          param1 = param1 >> 16;
          var2Lifetime1 += 16;
        }
        if (param1 < -256) {
          param1 = param1 >> 8;
          var2Lifetime1 += 8;
        }
        if (-16 > param1) {
          param1 = param1 >> 4;
          var2Lifetime1 += 4;
        }
        if (param1 < -4) {
          var2Lifetime1 += 2;
          param1 = param1 >> 2;
        }
        if (param1 < -2) {
          param1 = param1 >> 1;
          var2Lifetime1++;
        }
        return var2Lifetime1;
    }

    abstract void attachSocket(Object param0, int param1, boolean param2);

    final NetworkArchiveRequest enqueueRequest(int param0, int param1, boolean param2, int param3, byte param4) {
        long var6 = (long)param1 + ((long)param3 << 32);
        NetworkArchiveRequest var8 = new NetworkArchiveRequest();
        var8.field_n = param2 ? true : false;
        if (param0 != 15937) {
          return (NetworkArchiveRequest) null;
        }
        var8.field_h = var6;
        var8.field_s = param4;
        if (param2) {
          if (20 <= this.getPriorityRequestCount(-119)) {
            throw new RuntimeException();
          }
          this.field_d.addLast(-62, var8);
        } else {
          if (!(this.getPrefetchRequestCount(109) < 20)) {
            throw new RuntimeException();
          }
          this.field_k.addLast(-50, var8);
        }
        return var8;
    }

    abstract void resetAfterValidationFailure(int param0);

    final int getPrefetchRequestCount(int param0) {
        if (param0 < 43) {
          return 118;
        }
        return this.field_k.size((byte) -4) + this.field_f.size((byte) -4);
    }

    ArchiveNetworkClient() {
        this.field_d = new SecondaryNodeDeque();
        this.field_p = new SecondaryNodeDeque();
        this.field_k = new SecondaryNodeDeque();
        this.field_f = new SecondaryNodeDeque();
        this.field_l = new PacketBuffer(6);
        this.field_b = 0;
        this.field_h = (byte) 0;
        this.field_n = 0;
        this.field_m = new PacketBuffer(10);
    }

    static {
        field_i = "Waiting for extra data";
        field_o = "Try again";
    }
}
