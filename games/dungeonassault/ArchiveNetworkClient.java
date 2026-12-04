/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static ResourceArchive field_b;
    static String[] field_t;
    static String field_f;
    static String field_r;
    static String[] field_l;
    static String field_q;
    static java.awt.Image field_e;
    static String[] field_k;
    DualLinkDeque field_g;
    DualLinkDeque field_p;
    DualLinkDeque field_d;
    DualLinkDeque field_s;
    int field_a;
    PacketBuffer field_o;
    long field_n;
    volatile int field_h;
    volatile int field_c;
    PacketBuffer field_m;
    byte field_j;
    NetworkArchiveRequest field_i;

    public static void clearStaticReferences(byte param0) {
        field_q = null;
        field_b = null;
        field_k = null;
        field_t = null;
        field_e = null;
        field_f = null;
        if (param0 == 127) {
          field_r = null;
          field_l = null;
          return;
        }
        field_k = (String[]) null;
        field_r = null;
        field_l = null;
    }

    final static RgbSprite[] createOnePixelBorderFrame(int param0, boolean param1, int param2, int param3) {
        if (param1) {
          return (RgbSprite[]) null;
        }
        return QueuedAchievementQuery.createSolidNineSliceSprites(param3, param0, 25, param2, 1);
    }

    abstract void close(int param0);

    final boolean isPrefetchQueueFull(int param0) {
        if (param0 == 20) {
          return 20 <= this.getPrefetchRequestCount(param0 + 0) ? true : false;
        }
        this.field_d = (DualLinkDeque) null;
        return 20 <= this.getPrefetchRequestCount(param0 + 0) ? true : false;
    }

    abstract void attachSocket(Object param0, boolean param1, byte param2);

    abstract void resetAfterValidationFailure(int param0);

    abstract boolean pollNetwork(byte param0);

    final int getPriorityRequestCount(int param0) {
        if (param0 == 20) {
          return this.field_g.size((byte) 53) + this.field_p.size((byte) 53);
        }
        this.field_a = 69;
        return this.field_g.size((byte) 53) + this.field_p.size((byte) 53);
    }

    final boolean isPriorityQueueFull(int param0) {
        if (param0 != -21431) {
          return true;
        }
        return 20 <= this.getPriorityRequestCount(param0 ^ -21411) ? true : false;
    }

    final int getPrefetchRequestCount(int param0) {
        if (param0 == 20) {
          return this.field_d.size((byte) 53) + this.field_s.size((byte) 53);
        }
        this.isPrefetchQueueFull(38);
        return this.field_d.size((byte) 53) + this.field_s.size((byte) 53);
    }

    final NetworkArchiveRequest enqueueRequest(boolean param0, int param1, byte param2, int param3, byte param4) {
        long var6 = (long)param3 + ((long)param1 << 32);
        NetworkArchiveRequest var8 = new NetworkArchiveRequest();
        var8.field_E = param2;
        var8.field_o = var6;
        var8.field_B = param0 ? true : false;
        if (!param0) {
          if (!(this.getPrefetchRequestCount(20) < 20)) {
            throw new RuntimeException();
          }
          this.field_d.addLast(var8, -32711);
        } else {
          if (this.getPriorityRequestCount(20) >= 20) {
            throw new RuntimeException();
          }
          this.field_g.addLast(var8, -32711);
        }
        if (param4 > 65) {
          return var8;
        }
        field_t = (String[]) null;
        return var8;
    }

    ArchiveNetworkClient() {
        this.field_g = new DualLinkDeque();
        this.field_p = new DualLinkDeque();
        this.field_d = new DualLinkDeque();
        this.field_s = new DualLinkDeque();
        this.field_o = new PacketBuffer(6);
        this.field_j = (byte) 0;
        this.field_h = 0;
        this.field_c = 0;
        this.field_m = new PacketBuffer(10);
    }

    static {
        field_f = null;
        field_r = "Select a raider to enchant with additional Sneak";
        field_q = "RESULT";
        field_l = new String[]{"Offering", "Sacrifice an orc or goblin to negate death or incapacity. (Multiple use)"};
        field_k = new String[]{"Raid a dungeon using only goblins", "Raid a dungeon using only orcs", "Complete 1 raid", "Complete 5 raids", "Complete 10 raids", "Complete 20 raids", "Complete 5 raids in succession", "Complete a raid without any raider being incapacitated or killed", "Defend your dungeon from 1 raid", "Defend your dungeon from 5 raids", "Defend your dungeon from 10 raids", "Defend your dungeon from 20 raids", "Kill 50% of the raiders raiding your dungeon", "Kill 100% of the raiders raiding your dungeon", "Successfully raid and clear all rooms including entrances in a dungeon where the dragon has more than 4,500 Renown", "Reach 7,000 Renown", "Successfully raid a dragon after failing it previously", "Lose 4 raiders when a dragon wakes", "Collect a bounty from 5 dungeons consecutively", "Successfully complete 500 raids", "Successfully defend your dungeon from 250 attacks", "Successfully steal over 2000 gold from a player in one raid", "Achieve all of the 'Dragon's...' Achievements", "Successfully complete 1000 raids", "Successfully defend your dungeon from 500 attacks", "Reach 10,000 Renown", "Defend your dungeon with traps worth over 3000 Treasure", "Defend your dungeon with monsters worth over 3000 Treasure", "Successfully steal a dragon's gold with a 90% or higher chance of waking it", "Successfully steal over 5000 gold from a player in one raid", "Charge at least 20 Orbs of Mastery at the same time", "Successfully complete 2000 raids", "Successfully defend your dungeon from 1000 attacks", "Reach 20,000 Renown", "Successfully raid the same dragon 3 times consecutively", "Steal an Orb of Power", "Successfully steal a dragon's gold twice consecutively, with an 80% or higher chance of waking it", "Collect a bounty from a dragon with at least 15,000 Renown, successfully stealing its gold with a 90% or higher chance of waking it, using only raiders available while charging an orb without any of them being killed or incapacitated", "Collect all the titles", "Steal 1000 gold from the player who last raided you", "Hold 20,000 Treasure at once", "Have earned a total of 1,000,000 Treasure", "Never go more than 7 days without raiding a dungeon throughout a whole year", "Achieve a top 200 place among the Dragons of Renown", "Achieve a top 30 place among the Dragons of Renown", "Achieve a top 10 place among the Dragons of Renown"};
        field_t = new String[]{"Trap", "<%highlight>This room contains a trap!</col> A <%trap>, such as <%lastroom>, will usually have high <%snare> and <%detect>, with low or no <%attack> or <%defence>."};
    }
}
