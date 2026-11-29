/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NanoFrameTimer extends FrameTimer {
    private int field_o;
    private long field_p;
    private int field_s;
    private long field_r;
    static Sprite field_t;
    private long field_i;
    private long[] field_q;
    static int[] field_m;
    static String field_j;
    static boolean field_l;
    static Boolean field_k;
    static String field_n;

    final static void decodePackedVisibilityModes(int param0, int param1) {
        int var2 = -81 % ((param0 - 24) / 63);
        AchievementAndSoundSupport.field_b = param1 >> 4 & 3;
        if (!(2 >= AchievementAndSoundSupport.field_b)) {
          AchievementAndSoundSupport.field_b = 2;
        }
        BufferedSocket.field_j = param1 >> 2 & 3;
        ShortValueRequest.field_i = param1 & 3;
        if (BufferedSocket.field_j <= 2) {
          if (!(ShortValueRequest.field_i <= 2)) {
            ShortValueRequest.field_i = 2;
          }
          return;
        }
        BufferedSocket.field_j = 2;
        if (!(ShortValueRequest.field_i <= 2)) {
          ShortValueRequest.field_i = 2;
        }
    }

    final long getDelayMillis(int param0) {
        int var2 = 24 / ((55 - param0) / 61);
        this.field_i = this.field_i + this.sampleElapsedNanos(122);
        if (this.field_p <= this.field_i) {
          return 0L;
        }
        return (this.field_p - this.field_i) / 1000000L;
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        field_j = null;
        field_n = null;
        if (param0 != 126) {
          return;
        }
        field_t = null;
        field_m = null;
    }

    final static void stopMusicTrack(int param0) {
        AccountInputValue.switchToMusicTrack(param0 ^ 120, (MusicTrack) null);
        if (param0 != 1) {
          field_k = (Boolean) null;
        }
    }

    private final long sampleElapsedNanos(int param0) {
        long var6 = 0L;
        int var8 = 0;
        int var9 = TorChallenge.field_F ? 1 : 0;
        long var6Lifetime1;
        long var6Lifetime2;
        int var8Lifetime1;
        int var8Lifetime2;
        if (param0 <= 108) {
          return 3L;
        }
        long var2 = System.nanoTime();
        long var4 = var2 - this.field_r;
        this.field_r = var2;
        if (var4 <= -5000000000L) {
          var6 = 0L;
          for (var8 = 1; this.field_s >= var8; var8++) {
            var6 = var6 + this.field_q[(this.field_o - var8 + 10) % 10];
          }
          return var6 / (long)this.field_s;
        }
        if (5000000000L > var4) {
          this.field_q[this.field_o] = var4;
          if (1 > this.field_s) {
            this.field_s = this.field_s + 1;
          }
          this.field_o = (1 + this.field_o) % 10;
          var6Lifetime1 = 0L;
          for (var8Lifetime1 = 1; this.field_s >= var8Lifetime1; var8Lifetime1++) {
            var6Lifetime1 = var6Lifetime1 + this.field_q[(this.field_o - var8Lifetime1 + 10) % 10];
          }
          return var6Lifetime1 / (long)this.field_s;
        }
        var6Lifetime2 = 0L;
        for (var8Lifetime2 = 1; this.field_s >= var8Lifetime2; var8Lifetime2++) {
          var6Lifetime2 = var6Lifetime2 + this.field_q[(this.field_o - var8Lifetime2 + 10) % 10];
        }
        return var6Lifetime2 / (long)this.field_s;
    }

    final int advanceTicks(long param0, int param1) {
        int var4;
        int var5;
        var5 = TorChallenge.field_F ? 1 : 0;
        if (param1 != 28) {
          return 101;
        }
        if (this.field_i < this.field_p) {
          this.field_r = this.field_r + (this.field_p - this.field_i);
          this.field_i = this.field_i + (-this.field_i + this.field_p);
          this.field_p = this.field_p + param0;
          return 1;
        }
        var4 = 0;
        do {
          var4++;
          this.field_p = this.field_p + param0;
        } while (var4 < 10 &&
          this.field_p < this.field_i);
        if (this.field_i > this.field_p) {
          this.field_p = this.field_i;
        }
        return var4;
    }

    final static int pollArchiveConnections(int param0) {
        if (param0 != 0) {
          NanoFrameTimer.pollArchiveConnections(0);
          NoticeAndArchiveSupport.field_i.pollArchiveSources((byte) -120);
          if (!ArchiveAndInterfaceSupport.field_d.pollNetwork(-59)) {
            return RichTextWidget.pollArchiveConnection((byte) 35);
          }
          return 0;
        }
        NoticeAndArchiveSupport.field_i.pollArchiveSources((byte) -120);
        if (!ArchiveAndInterfaceSupport.field_d.pollNetwork(-59)) {
          return RichTextWidget.pollArchiveConnection((byte) 35);
        }
        return 0;
    }

    final void resetTiming(int param0) {
        if (param0 != 65280) {
          NanoFrameTimer.decodePackedVisibilityModes(-25, -91);
          if (this.field_i < this.field_p) {
            this.field_i = this.field_i + (this.field_p - this.field_i);
            this.field_r = 0L;
            return;
          }
          this.field_r = 0L;
          return;
        }
        if (this.field_i >= this.field_p) {
          this.field_r = 0L;
          return;
        }
        this.field_i = this.field_i + (this.field_p - this.field_i);
        this.field_r = 0L;
    }

    NanoFrameTimer() {
        this.field_p = 0L;
        this.field_r = 0L;
        this.field_s = 1;
        this.field_o = 0;
        this.field_i = 0L;
        this.field_q = new long[10];
        this.field_i = System.nanoTime();
        this.field_p = System.nanoTime();
    }

    static {
        field_m = new int[16];
        field_t = new Sprite(540, 140);
        field_j = "Visit the Account Management section on the main site to view.";
        field_l = false;
        field_n = "Password: ";
    }
}
