/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    DualLinkNodeDeque field_c;
    static int[][] field_a;
    static String field_e;
    static int field_n;
    DualLinkNodeDeque field_l;
    static int field_r;
    static String field_m;
    DualLinkNodeDeque field_k;
    static boolean field_q;
    DualLinkNodeDeque field_i;
    int field_g;
    long field_j;
    PacketBuffer field_d;
    volatile int field_b;
    PacketBuffer field_o;
    byte field_f;
    volatile int field_h;
    NetworkArchiveRequest field_p;

    abstract void attachSocket(boolean param0, Object param1, byte param2);

    final boolean isPrefetchQueueFull(boolean param0) {
        if (!param0) {
          return false;
        }
        return 20 <= this.getPrefetchRequestCount((byte) 99) ? true : false;
    }

    abstract void resetAfterValidationFailure(int param0);

    final static String getDiscardResultsPromptEnding(boolean param0, boolean param1, boolean param2, boolean param3) {
        int var4 = 0;
        if (param2) {
          var4 += 4;
          if (param1) {
            var4 += 2;
          }
          if (!param3) {
            if (!param0) {
              return ContactAndAchievementSupport.field_s[var4];
            }
            return (String) null;
          }
          var4++;
          if (!param0) {
            return ContactAndAchievementSupport.field_s[var4];
          }
          return (String) null;
        }
        if (param1) {
          var4 += 2;
        }
        if (param3) {
          var4++;
          if (!param0) {
            return ContactAndAchievementSupport.field_s[var4];
          }
          return (String) null;
        }
        if (!param0) {
          return ContactAndAchievementSupport.field_s[var4];
        }
        return (String) null;
    }

    final int getPrefetchRequestCount(byte param0) {
        if (param0 == 99) {
          return this.field_k.size(true) + this.field_i.size(true);
        }
        ArchiveNetworkClient.resetStaticState(50);
        return this.field_k.size(true) + this.field_i.size(true);
    }

    final int getPriorityRequestCount(byte param0) {
        if (param0 > 74) {
          return this.field_c.size(true) + this.field_l.size(true);
        }
        ArchiveNetworkClient.resetStaticState(93);
        return this.field_c.size(true) + this.field_l.size(true);
    }

    final NetworkArchiveRequest enqueueRequest(boolean param0, int param1, int param2, byte param3, int param4) {
        NetworkArchiveRequest stackIn_3_0 = null;
        boolean stackIn_4_1 = false;
        NetworkArchiveRequest stackIn_15_0 = null;
        boolean stackIn_16_1 = false;
        long var6;
        NetworkArchiveRequest var8;
        long var6Lifetime1;
        NetworkArchiveRequest var8Lifetime1;
        if (param4 > 30) {
          var6 = ((long)param1 << 32) + (long)param2;
          var8 = new NetworkArchiveRequest();
          stackIn_15_0 = var8;
          stackIn_16_1 = (!param0) ? false : true;
          stackIn_15_0.field_s = stackIn_16_1;
          var8.field_F = param3;
          var8.field_l = var6;
          if (param0) {
            if (this.getPriorityRequestCount((byte) 114) >= 20) {
              throw new RuntimeException();
            }
            this.field_c.addLast(var8, 3329);
            return var8;
          }
          if (this.getPrefetchRequestCount((byte) 99) >= 20) {
            throw new RuntimeException();
          }
          this.field_k.addLast(var8, 3329);
          return var8;
        }
        field_r = -38;
        var6Lifetime1 = ((long)param1 << 32) + (long)param2;
        var8Lifetime1 = new NetworkArchiveRequest();
        stackIn_3_0 = var8Lifetime1;
        stackIn_4_1 = (!param0) ? false : true;
        stackIn_3_0.field_s = stackIn_4_1;
        var8Lifetime1.field_F = param3;
        var8Lifetime1.field_l = var6Lifetime1;
        if (param0) {
          if (this.getPriorityRequestCount((byte) 114) >= 20) {
            throw new RuntimeException();
          }
          this.field_c.addLast(var8Lifetime1, 3329);
          return var8Lifetime1;
        }
        if (this.getPrefetchRequestCount((byte) 99) >= 20) {
          throw new RuntimeException();
        }
        this.field_k.addLast(var8Lifetime1, 3329);
        return var8Lifetime1;
    }

    public static void resetStaticState(int param0) {
        field_m = null;
        field_e = null;
        field_a = (int[][]) null;
        if (param0 != 0) {
          field_n = -48;
        }
    }

    abstract void close(int param0);

    final boolean isPriorityQueueFull(byte param0) {
        if (param0 == 100) {
          return this.getPriorityRequestCount((byte) 116) >= 20 ? true : false;
        }
        this.pollNetwork(41);
        return this.getPriorityRequestCount((byte) 116) >= 20 ? true : false;
    }

    final static String getHelpPostText(int param0, byte param1, int param2) {
        String[] var4 = null;
        String var3 = null;
        if (null == DualLinkNodeHashTable.field_h[param0][param2]) {
          var4 = new String[]{LevelProgressAndHelpState.field_d, Integer.toString(param2)};
          var3 = AccountInputValue.joinAllText(122, (CharSequence[]) ((Object) var4));
        } else {
          var3 = DualLinkNodeHashTable.field_h[param0][param2];
        }
        if (param1 == 109) {
          return var3;
        }
        field_a = (int[][]) null;
        return var3;
    }

    abstract boolean pollNetwork(int param0);

    ArchiveNetworkClient() {
        this.field_c = new DualLinkNodeDeque();
        this.field_l = new DualLinkNodeDeque();
        this.field_k = new DualLinkNodeDeque();
        this.field_i = new DualLinkNodeDeque();
        this.field_d = new PacketBuffer(6);
        this.field_f = (byte) 0;
        this.field_h = 0;
        this.field_b = 0;
        this.field_o = new PacketBuffer(10);
    }

    static {
        field_a = new int[25][2];
        field_n = 0;
        field_e = "Unpacking graphics";
        field_q = false;
    }
}
