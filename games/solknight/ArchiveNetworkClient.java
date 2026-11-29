/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static IntrusiveDeque field_f;
    static Sprite field_g;
    ArchiveRequestDeque field_m;
    ArchiveRequestDeque field_i;
    ArchiveRequestDeque field_d;
    ArchiveRequestDeque field_k;
    long field_b;
    int field_j;
    PacketBuffer field_e;
    byte field_n;
    volatile int field_c;
    PacketBuffer field_h;
    volatile int field_l;
    NetworkArchiveRequest field_a;

    abstract void resetAfterValidationFailure(byte param0);

    abstract void attachSocket(boolean param0, byte param1, Object param2);

    abstract void close(byte param0);

    final int getPrefetchRequestCount(int param0) {
        int var2 = -5 % ((param0 + 88) / 37);
        return this.field_d.size(-29749) + this.field_k.size(-29749);
    }

    final static String getVisibleTooltip(boolean param0) {
        if (!param0) {
          field_g = (Sprite) null;
          if (NetworkGameClient.field_u) {
            return null;
          }
          if (AppletSessionAndPoolState.field_d < GzipDecompressor.field_e) {
            return null;
          }
          if (AppletSessionAndPoolState.field_d < GzipDecompressor.field_e + AsteroidSpritesAndRegistrationHints.field_l) {
            return StandardContentDialog.field_ib;
          }
          return null;
        }
        if (NetworkGameClient.field_u) {
          return null;
        }
        if (AppletSessionAndPoolState.field_d < GzipDecompressor.field_e) {
          return null;
        }
        if (AppletSessionAndPoolState.field_d < GzipDecompressor.field_e + AsteroidSpritesAndRegistrationHints.field_l) {
          return StandardContentDialog.field_ib;
        }
        return null;
    }

    abstract boolean pollNetwork(byte param0);

    final NetworkArchiveRequest enqueueRequest(int param0, boolean param1, int param2, int param3, byte param4) {
        NetworkArchiveRequest stackIn_2_0 = null;
        boolean stackIn_3_1 = false;
        long var6;
        NetworkArchiveRequest var8;
        var6 = (long)param2 + ((long)param0 << 32);
        var8 = new NetworkArchiveRequest();
        var8.secondaryKey = var6;
        stackIn_2_0 = var8;
        stackIn_3_1 = (!param1) ? false : true;
        stackIn_2_0.field_r = stackIn_3_1;
        var8.field_y = param4;
        if (param3 != 437409504) {
          this.pollNetwork((byte) -77);
        }
        if (!param1) {
          if (this.getPrefetchRequestCount(125) >= 20) {
            throw new RuntimeException();
          }
          this.field_d.addFirst(var8, param3 - 437409504);
          return var8;
        }
        if (this.getPriorityRequestCount(false) >= 20) {
          throw new RuntimeException();
        }
        this.field_m.addFirst(var8, 0);
        return var8;
    }

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        if (param0 != 0) {
          field_g = (Sprite) null;
          field_f = null;
          return;
        }
        field_f = null;
    }

    final boolean isPrefetchQueueFull(int param0) {
        if (param0 != -5868) {
          return true;
        }
        return this.getPrefetchRequestCount(-49) >= 20 ? true : false;
    }

    final boolean isPriorityQueueFull(int param0) {
        if (param0 == -21) {
          return 20 <= this.getPriorityRequestCount(false) ? true : false;
        }
        this.field_m = (ArchiveRequestDeque) null;
        return 20 <= this.getPriorityRequestCount(false) ? true : false;
    }

    final int getPriorityRequestCount(boolean param0) {
        if (!param0) {
          return this.field_m.size(-29749) + this.field_i.size(-29749);
        }
        this.close((byte) -33);
        return this.field_m.size(-29749) + this.field_i.size(-29749);
    }

    ArchiveNetworkClient() {
        this.field_m = new ArchiveRequestDeque();
        this.field_i = new ArchiveRequestDeque();
        this.field_d = new ArchiveRequestDeque();
        this.field_k = new ArchiveRequestDeque();
        this.field_e = new PacketBuffer(6);
        this.field_n = (byte) 0;
        this.field_l = 0;
        this.field_c = 0;
        this.field_h = new PacketBuffer(10);
    }

    static {
    }
}
