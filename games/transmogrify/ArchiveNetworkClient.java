/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static DialogTransitionState field_r;
    static String field_o;
    SecondaryLinkDeque field_c;
    SecondaryLinkDeque field_h;
    static int field_j;
    SecondaryLinkDeque field_a;
    static int field_q;
    static String field_d;
    static int field_f;
    SecondaryLinkDeque field_n;
    long field_l;
    int field_b;
    PacketBuffer field_i;
    byte field_m;
    PacketBuffer field_g;
    volatile int field_k;
    volatile int field_p;
    NetworkArchiveRequest field_e;

    abstract void resetAfterValidationFailure(int param0);

    abstract void attachSocket(boolean param0, Object param1, int param2);

    final int getPriorityRequestCount(byte param0) {
        int var2 = -4 % ((param0 - 10) / 39);
        return this.field_c.countNodes((byte) 16) + this.field_h.countNodes((byte) 16);
    }

    final int getPrefetchRequestCount(int param0) {
        if (param0 == -10236) {
          return this.field_a.countNodes((byte) 16) + this.field_n.countNodes((byte) 16);
        }
        this.pollNetwork((byte) -50);
        return this.field_a.countNodes((byte) 16) + this.field_n.countNodes((byte) 16);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == -21) {
          field_d = null;
          field_o = null;
          field_r = null;
          return;
        }
        MidiPcmStream var2 = (MidiPcmStream) null;
        ArchiveNetworkClient.initializeGameAudio((java.awt.Component) null, 16, -39, (PlatformTaskDispatcher) null, (MidiPcmStream) null, true);
        field_d = null;
        field_o = null;
        field_r = null;
    }

    final boolean isPriorityQueueFull(int param0) {
        if (param0 == 6) {
          return this.getPriorityRequestCount((byte) 72) >= 20 ? true : false;
        }
        field_q = -40;
        return this.getPriorityRequestCount((byte) 72) >= 20 ? true : false;
    }

    final static void initializeGameAudio(java.awt.Component param0, int param1, int param2, PlatformTaskDispatcher param3, MidiPcmStream param4, boolean param5) {
        try {
          DequeWidgetContainer.initializeAudioOutputs(param0, param1, 22290, param4, param5, param1, param3, 1024);
          if (param2 != -21) {
            field_q = 117;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "uh.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    final NetworkArchiveRequest enqueueRequest(int param0, boolean param1, boolean param2, byte param3, int param4) {
        NetworkArchiveRequest stackIn_2_0 = null;
        boolean stackIn_3_1 = false;
        long var6;
        NetworkArchiveRequest var8;
        MidiPcmStream var9;
        var6 = (long)param4 + ((long)param0 << 32);
        var8 = new NetworkArchiveRequest();
        var8.field_z = param3;
        stackIn_2_0 = var8;
        stackIn_3_1 = (!param2) ? false : true;
        stackIn_2_0.field_p = stackIn_3_1;
        if (!param1) {
          var8.field_j = var6;
          if (param2) {
            if (this.getPriorityRequestCount((byte) -110) >= 20) {
              throw new RuntimeException();
            }
            this.field_c.addLast((byte) -128, var8);
            return var8;
          }
          if (this.getPrefetchRequestCount(-10236) >= 20) {
            throw new RuntimeException();
          }
          this.field_a.addLast((byte) -128, var8);
          return var8;
        }
        var9 = (MidiPcmStream) null;
        ArchiveNetworkClient.initializeGameAudio((java.awt.Component) null, -79, 112, (PlatformTaskDispatcher) null, (MidiPcmStream) null, false);
        var8.field_j = var6;
        if (param2) {
          if (this.getPriorityRequestCount((byte) -110) >= 20) {
            throw new RuntimeException();
          }
          this.field_c.addLast((byte) -128, var8);
          return var8;
        }
        if (this.getPrefetchRequestCount(-10236) >= 20) {
          throw new RuntimeException();
        }
        this.field_a.addLast((byte) -128, var8);
        return var8;
    }

    final boolean isPrefetchQueueFull(byte param0) {
        if (param0 < 68) {
          return true;
        }
        return this.getPrefetchRequestCount(-10236) >= 20 ? true : false;
    }

    abstract void close(int param0);

    abstract boolean pollNetwork(byte param0);

    ArchiveNetworkClient() {
        this.field_c = new SecondaryLinkDeque();
        this.field_h = new SecondaryLinkDeque();
        this.field_a = new SecondaryLinkDeque();
        this.field_n = new SecondaryLinkDeque();
        this.field_i = new PacketBuffer(6);
        this.field_m = (byte) 0;
        this.field_p = 0;
        this.field_k = 0;
        this.field_g = new PacketBuffer(10);
    }

    static {
        field_o = "Please send me news and updates (I can unsubscribe at any time)";
        field_r = new DialogTransitionState();
        field_d = "You have <%0> unread messages!";
    }
}
