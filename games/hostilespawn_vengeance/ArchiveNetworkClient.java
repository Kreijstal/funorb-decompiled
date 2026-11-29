/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static IntrusiveDeque field_g;
    DualLinkNodeDeque field_b;
    DualLinkNodeDeque field_j;
    static String field_o;
    static String field_n;
    static AccountConnectionPhase field_q;
    DualLinkNodeDeque field_l;
    static ResourceArchive field_h;
    DualLinkNodeDeque field_a;
    int field_f;
    long field_c;
    PacketBuffer field_m;
    volatile int field_k;
    volatile int field_e;
    byte field_r;
    static RgbSprite field_d;
    PacketBuffer field_i;
    NetworkArchiveRequest field_p;

    final NetworkArchiveRequest enqueueRequest(byte param0, int param1, int param2, int param3, boolean param4) {
        long var6 = 0L;
        NetworkArchiveRequest var8 = null;
        NetworkArchiveRequest var8Lifetime1;
        long var6Lifetime1;
        if (param3 != -18986) {
          ArchiveNetworkClient.tryAcquireSoundEffectCooldown((byte) -61);
          var6 = (long)param2 + ((long)param1 << 32);
          var8 = new NetworkArchiveRequest();
          var8.field_h = var6;
          var8.field_w = param4 ? true : false;
          var8.field_B = param0;
          if (!param4) {
            if (!(this.getPrefetchRequestCount((byte) -34) < 20)) {
              throw new RuntimeException();
            }
            this.field_l.addLast(var8, -128);
          } else {
            if (!(this.getPriorityRequestCount((byte) 122) < 20)) {
              throw new RuntimeException();
            }
            this.field_b.addLast(var8, 90);
          }
          return var8;
        }
        var6Lifetime1 = (long)param2 + ((long)param1 << 32);
        var8Lifetime1 = new NetworkArchiveRequest();
        var8Lifetime1.field_h = var6Lifetime1;
        var8Lifetime1.field_w = param4 ? true : false;
        var8Lifetime1.field_B = param0;
        if (!param4) {
          if (!(this.getPrefetchRequestCount((byte) -34) < 20)) {
            throw new RuntimeException();
          }
          this.field_l.addLast(var8Lifetime1, -128);
        } else {
          if (!(this.getPriorityRequestCount((byte) 122) < 20)) {
            throw new RuntimeException();
          }
          this.field_b.addLast(var8Lifetime1, 90);
        }
        return var8Lifetime1;
    }

    final int getPriorityRequestCount(byte param0) {
        if (param0 != 122) {
          return -95;
        }
        return this.field_b.size((byte) 66) + this.field_j.size((byte) 74);
    }

    abstract void attachSocket(boolean param0, byte param1, Object param2);

    final boolean isPrefetchQueueFull(int param0) {
        if (param0 == 5) {
          return this.getPrefetchRequestCount((byte) -34) >= 20 ? true : false;
        }
        this.isPrefetchQueueFull(-16);
        return this.getPrefetchRequestCount((byte) -34) >= 20 ? true : false;
    }

    abstract void resetAfterValidationFailure(int param0);

    final static Object storeBytes(boolean param0, byte[] param1, int param2) {
        DirectByteStorage var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_2_0 = null;
        DirectByteStorage stackIn_5_0 = null;
        Object stackIn_8_0 = null;
        byte[] stackIn_11_0 = null;
        byte[] stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            stackIn_2_0 = null;
            return stackIn_2_0;
          }
          if (param1.length > 136) {
            var3 = new DirectByteStorage();
            ((ByteStorage) ((Object) var3)).setBytes(24, param1);
            stackIn_5_0 = var3;
            return stackIn_5_0;
          }
          if (param2 <= 104) {
            stackIn_8_0 = (Object) null;
            return stackIn_8_0;
          }
          if (param0) {
            stackIn_13_0 = StartupLogoAndProgressDisplay.copyBytes(109, param1);
            return stackIn_13_0;
          }
          stackIn_11_0 = (byte[]) (param1);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("ej.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    abstract void close(byte param0);

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_o = null;
        field_n = null;
        field_q = null;
        field_h = null;
        if (param0 != -21742) {
          return;
        }
        field_d = null;
    }

    final static boolean tryAcquireSoundEffectCooldown(byte param0) {
        if (!(MissionMapEditor.field_u < 20)) {
          return false;
        }
        MissionMapEditor.field_u = MissionMapEditor.field_u + ((int)(5.0 * Math.random()) + 20);
        if (param0 >= 46) {
          return true;
        }
        field_d = (RgbSprite) null;
        return true;
    }

    final int getPrefetchRequestCount(byte param0) {
        if (param0 == -34) {
          return this.field_l.size((byte) 93) + this.field_a.size((byte) 39);
        }
        ArchiveNetworkClient.tryAcquireSoundEffectCooldown((byte) -13);
        return this.field_l.size((byte) 93) + this.field_a.size((byte) 39);
    }

    abstract boolean pollNetwork(int param0);

    final boolean isPriorityQueueFull(int param0) {
        if (param0 != 20) {
          return true;
        }
        return 20 <= this.getPriorityRequestCount((byte) 122) ? true : false;
    }

    ArchiveNetworkClient() {
        this.field_b = new DualLinkNodeDeque();
        this.field_j = new DualLinkNodeDeque();
        this.field_l = new DualLinkNodeDeque();
        this.field_a = new DualLinkNodeDeque();
        this.field_m = new PacketBuffer(6);
        this.field_k = 0;
        this.field_e = 0;
        this.field_r = (byte) 0;
        this.field_i = new PacketBuffer(10);
    }

    static {
        field_g = null;
        field_o = "Menu";
        field_n = "Just play";
        field_q = new AccountConnectionPhase();
    }
}
