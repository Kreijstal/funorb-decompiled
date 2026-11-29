/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NanoFrameTimer extends FrameTimer {
    private long field_j;
    static byte[] field_l;
    private long[] field_k;
    private int field_e;
    private long field_g;
    static ClientProtocolPhaseAndLevelState field_h;
    private long field_f;
    static int field_i;
    private int field_d;

    final long getDelayMillis(int param0) {
        this.field_f = this.field_f + this.sampleElapsedNanos(-5378);
        if (param0 <= 114) {
          return 98L;
        }
        if (this.field_g > this.field_f) {
          return (this.field_g - this.field_f) / 1000000L;
        }
        return 0L;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > -17) {
          field_h = (ClientProtocolPhaseAndLevelState) null;
        }
        field_l = null;
        field_h = null;
    }

    final void resetTiming(int param0) {
        if (this.field_f < this.field_g) {
          this.field_f = this.field_f + (-this.field_f + this.field_g);
        }
        if (param0 != -10158) {
          field_i = 31;
        }
        this.field_j = 0L;
    }

    final int advanceTicks(long param0, boolean param1) {
        int var4;
        int var5;
        var5 = SolKnight.field_L ? 1 : 0;
        if (!param1) {
          field_l = (byte[]) null;
        }
        if (this.field_f < this.field_g) {
          this.field_j = this.field_j + (this.field_g - this.field_f);
          this.field_f = this.field_f + (this.field_g - this.field_f);
          this.field_g = this.field_g + param0;
          return 1;
        }
        var4 = 0;
        do {
          var4++;
          this.field_g = this.field_g + param0;
        } while (var4 < 10 &&
          this.field_f > this.field_g);
        if (this.field_g < this.field_f) {
          this.field_g = this.field_f;
        }
        return var4;
    }

    private final long sampleElapsedNanos(int param0) {
        int var8 = 0;
        int var9 = SolKnight.field_L ? 1 : 0;
        if (param0 != -5378) {
          return 76L;
        }
        long var2 = System.nanoTime();
        long var4 = -this.field_j + var2;
        this.field_j = var2;
        if (var4 > -5000000000L &&
          var4 < 5000000000L) {
          this.field_k[this.field_e] = var4;
          if (this.field_d < 1) {
            this.field_d = this.field_d + 1;
          }
          this.field_e = (1 + this.field_e) % 10;
        }
        long var6 = 0L;
        for (var8 = 1; var8 <= this.field_d; var8++) {
          var6 = var6 + this.field_k[(-var8 + (this.field_e + 10)) % 10];
        }
        return var6 / (long)this.field_d;
    }

    NanoFrameTimer() {
        this.field_f = 0L;
        this.field_e = 0;
        this.field_k = new long[10];
        this.field_j = 0L;
        this.field_d = 1;
        this.field_g = 0L;
        this.field_f = System.nanoTime();
        this.field_g = System.nanoTime();
    }

    static {
        field_h = new ClientProtocolPhaseAndLevelState();
    }
}
