/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NetworkArchiveRequest extends ArchiveRequest {
    int field_C;
    static ClientConnectionState field_w;
    PacketBuffer field_B;
    static int field_y;
    byte field_z;
    static IntrusiveDeque field_A;
    static int[] field_x;

    final byte[] getData(int param0) {
        if (param0 != 256) {
          NetworkArchiveRequest.queueLeaderboardRequestIfAbsent(-53, (byte) -56, 97, -54, -113);
          if (this.field_m) {
            throw new RuntimeException();
          }
          if (this.field_B.position >= this.field_B.payload.length - this.field_z) {
            return this.field_B.payload;
          }
          throw new RuntimeException();
        }
        if (this.field_m) {
          throw new RuntimeException();
        }
        if (this.field_B.position >= this.field_B.payload.length - this.field_z) {
          return this.field_B.payload;
        }
        throw new RuntimeException();
    }

    public static void clearStaticReferences(int param0) {
        field_x = null;
        if (param0 <= 121) {
          NetworkArchiveRequest.clearStaticReferences(-12);
          field_w = null;
          field_A = null;
          return;
        }
        field_w = null;
        field_A = null;
    }

    final int getProgressPercent(int param0) {
        if (param0 != 0) {
          return 39;
        }
        if (this.field_B == null) {
          return 0;
        }
        return this.field_B.position * 100 / (-this.field_z + this.field_B.payload.length);
    }

    final static LeaderboardRequest queueLeaderboardRequestIfAbsent(int param0, byte param1, int param2, int param3, int param4) {
        LeaderboardRequest var5;
        int var6;
        int var7;
        LeaderboardRequest var5Lifetime1;
        var7 = Transmogrify.field_A ? 1 : 0;
        var5 = (LeaderboardRequest) (ArchiveAndClientRequestSupport.field_a.beginForward((byte) -95));
        while (var5 != null) {
          if (~param0 == ~var5.field_j) {
            return var5;
          }
          var5 = (LeaderboardRequest) (ArchiveAndClientRequestSupport.field_a.nextForward(true));
        }
        var5Lifetime1 = new LeaderboardRequest();
        var6 = -119 / ((32 - param1) / 36);
        var5Lifetime1.field_n = param4;
        var5Lifetime1.field_j = param0;
        var5Lifetime1.field_h = param3;
        ArchiveAndClientRequestSupport.field_a.addLast(var5Lifetime1, -84);
        LoginCredentialType.writeLeaderboardRequest(param2, var5Lifetime1, -31995);
        return var5Lifetime1;
    }

    NetworkArchiveRequest() {
    }

    static {
        int var0 = 0;
        field_w = new ClientConnectionState();
        field_A = new IntrusiveDeque();
        field_x = new int[256];
        for (var0 = 0; var0 < 256; var0++) {
          field_x[var0] = GameMenuScreen.bitwiseAnd(var0 * 143, -2063532288) << 8;
          field_x[var0] = DiskArchiveRequest.bitwiseOr(field_x[var0], GameMenuScreen.bitwiseAnd(65280, 191 * var0));
          field_x[var0] = DiskArchiveRequest.bitwiseOr(field_x[var0], var0);
        }
    }
}
