/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    SecondaryLinkDeque field_g;
    SecondaryLinkDeque field_h;
    SecondaryLinkDeque field_a;
    SecondaryLinkDeque field_e;
    PacketBuffer field_c;
    long field_d;
    int field_k;
    volatile int field_l;
    volatile int field_b;
    byte field_f;
    PacketBuffer field_i;
    NetworkArchiveRequest field_j;

    abstract void resetAfterValidationFailure(byte param0);

    final static void loadStartupLogoJingle(int param0, ResourceArchive param1) {
        VorbisSample var2 = null;
        try {
          VorbisSample.decodeSetup(param1.getFileByName((byte) 7, "", "headers.packvorbis"));
          var2 = VorbisSample.loadByName(param1, "jagex logo2.packvorbis", "");
          int var3 = -108 / ((param0 + 29) / 58);
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ch.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    abstract void attachSocket(Object param0, boolean param1, boolean param2);

    final int getPrefetchRequestCount(int param0) {
        if (param0 == -21040) {
          return this.field_a.countNodes(1) + this.field_e.countNodes(1);
        }
        this.close(85);
        return this.field_a.countNodes(1) + this.field_e.countNodes(1);
    }

    final boolean isPriorityQueueFull(boolean param0) {
        if (!param0) {
          return this.getPriorityRequestCount((byte) 72) >= 20 ? true : false;
        }
        this.enqueueRequest(true, -13, 58, (byte) 80, 74);
        return this.getPriorityRequestCount((byte) 72) >= 20 ? true : false;
    }

    abstract void close(int param0);

    abstract boolean pollNetwork(byte param0);

    final NetworkArchiveRequest enqueueRequest(boolean param0, int param1, int param2, byte param3, int param4) {
        long var6 = ((long)param4 << 32) + (long)param2;
        if (param1 != -1640279264) {
          return (NetworkArchiveRequest) null;
        }
        NetworkArchiveRequest var8 = new NetworkArchiveRequest();
        var8.field_o = param0 ? true : false;
        var8.field_j = var6;
        var8.field_u = param3;
        if (!param0) {
          if (!(this.getPrefetchRequestCount(param1 ^ 1640300272) < 20)) {
            throw new RuntimeException();
          }
          this.field_a.addLast((byte) -78, var8);
        } else {
          if (this.getPriorityRequestCount((byte) 107) < 20) {
            this.field_g.addLast((byte) -75, var8);
            return var8;
          }
          throw new RuntimeException();
        }
        return var8;
    }

    final int getPriorityRequestCount(byte param0) {
        int var2 = -71 / ((30 - param0) / 40);
        return this.field_g.countNodes(1) + this.field_h.countNodes(1);
    }

    final boolean isPrefetchQueueFull(int param0) {
        int var2 = 49 % ((param0 - 8) / 43);
        return 20 <= this.getPrefetchRequestCount(-21040) ? true : false;
    }

    ArchiveNetworkClient() {
        this.field_g = new SecondaryLinkDeque();
        this.field_h = new SecondaryLinkDeque();
        this.field_a = new SecondaryLinkDeque();
        this.field_e = new SecondaryLinkDeque();
        this.field_c = new PacketBuffer(6);
        this.field_b = 0;
        this.field_l = 0;
        this.field_f = (byte) 0;
        this.field_i = new PacketBuffer(10);
    }

    static {
    }
}
