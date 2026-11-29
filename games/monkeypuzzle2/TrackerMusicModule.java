/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TrackerMusicModule {
    static ArchiveNetworkClient field_n;
    PcmSample[] field_h;
    int[] field_k;
    int[] field_J;
    byte[][] field_L;
    static QuickChatParameterType field_E;
    int[] field_q;
    int[] field_a;
    int field_K;
    int field_e;
    int[] field_A;
    int field_f;
    int[] field_b;
    int[] field_C;
    int[] field_x;
    private int field_G;
    int[] field_c;
    private SoundCache field_i;
    int[][] field_t;
    static TrackerMusicModule field_M;
    int[][] field_y;
    private int[] field_p;
    int[] field_N;
    int[] field_B;
    int[][] field_z;
    int field_j;
    int[] field_H;
    int[] field_O;
    int[] field_g;
    int[] field_d;
    int[] field_v;
    int[] field_o;
    static int field_w;
    int[] field_m;
    int[] field_F;
    private int[] field_l;
    int[][] field_u;
    int[][] field_r;
    int field_s;
    private int field_D;
    static String field_I;

    public static void clearStaticReferences(int param0) {
        field_I = null;
        if (param0 != -24358) {
          TrackerMusicModule.readLocalDisplayName((byte) 12);
        }
        field_M = null;
        field_E = null;
        field_n = null;
    }

    final static void readLocalDisplayName(byte param0) {
        if (param0 < 62) {
          TrackerMusicModule.readLocalDisplayName((byte) 84);
        }
        HighscoreAndMeshSupport.field_e = MonkeyPuzzle2.field_D.readString(-1);
        CharSequence var2 = (CharSequence) ((Object) HighscoreAndMeshSupport.field_e);
        DiskCacheWorker.field_f = BoundedRandomAccessFile.normalizeAccountName((byte) 112, var2);
    }

    private final void loadPendingInstrumentSamples(int param0) {
        int var3 = 0;
        int var2;
        int var5;
        PcmSample var4;
        var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (this.field_i == null) {
          return;
        }
        var2 = 1;
        if (param0 != -1) {
          TrackerMusicModule.readLocalDisplayName((byte) -30);
        }
        for (var3 = 0; var3 < this.field_h.length; var3++) {
          if (this.field_h[var3] == null) {
            if (this.field_c[var3] >> 4 != 0) {
              var4 = this.field_i.getMusicSampleByGroup(this.field_p[var3], this.field_l[var3], true);
            } else {
              var4 = this.field_i.getSoundEffectByGroup(param0 - 18479, this.field_l[var3], this.field_p[var3]);
            }
            if (var4 == null) {
              var2 = 0;
            } else {
              this.field_c[var3] = BufferedRandomAccessFile.bitwiseAnd(this.field_c[var3], 15);
              this.field_h[var3] = var4;
            }
          }
        }
        if (var2 != 0) {
          this.field_i = null;
          this.field_l = null;
          this.field_p = null;
        }
    }

    TrackerMusicModule(PacketBuffer param0, SoundCache param1) {
        int var3_int = 0;
        int var4 = 0;
        int dupTemp$0 = 0;
        byte[] var16 = null;
        int var7 = 0;
        int dupTemp$1 = 0;
        int var9 = 0;
        int[] array$2 = null;
        int var10 = 0;
        int dupTemp$3 = 0;
        int localTemp$4 = 0;
        int[] array$5 = null;
        int dupTemp$6 = 0;
        int[] array$7 = null;
        int dupTemp$8 = 0;
        int localTemp$9 = 0;
        int[] array$10 = null;
        int dupTemp$11 = 0;
        int var5 = 0;
        int var6 = 0;
        int var8 = 0;
        int var11 = 0;
        int var4Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var11Lifetime4;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        int var6Lifetime1;
        int var8Lifetime1;
        int var4Lifetime1Lifetime1;
        int var4Lifetime1Lifetime2;
        int var4Lifetime1Lifetime3;
        int var4Lifetime1Lifetime4;
        try {
          this.field_i = param1;
          this.field_s = 1 + param0.readUnsignedByte((byte) 114);
          param0.readUnsignedByte((byte) 114);
          this.field_j = 1 + param0.readUnsignedByte((byte) 114);
          this.field_D = 1 + param0.readUnsignedByte((byte) 114);
          this.field_G = param0.readUnsignedByte((byte) 114) + 1;
          var3_int = param0.readUnsignedByte((byte) 114);
          this.field_e = 1 & var3_int;
          this.field_f = param0.readUnsignedByte((byte) 114);
          this.field_K = param0.readUnsignedByte((byte) 114);
          this.field_q = new int[this.field_s];
          var4 = 0;
          for (var5 = 0; this.field_s > var5; var5++) {
            dupTemp$0 = var4 + param0.readUnsignedByte((byte) 114);
            var4 = dupTemp$0;
            this.field_q[var5] = BufferedRandomAccessFile.bitwiseAnd(255, dupTemp$0);
          }
          this.field_L = new byte[256][];
          this.field_x = new int[256];
          ArrayBlockSupport.fillInts(this.field_x, 0, 256, 64);
          for (var5Lifetime1 = 0; var5Lifetime1 < 256; var5Lifetime1++) {
            this.field_L[var5Lifetime1] = HighscoreAndArchiveState.field_c;
          }
          for (var5Lifetime2 = 0; this.field_D > var5Lifetime2; var5Lifetime2++) {
            this.field_x[var5Lifetime2] = 1 + param0.readUnsignedByte((byte) 114);
            var6 = param0.readUnsignedShort(17277);
            var16 = new byte[var6];
            if (var6 > 0) {
              param0.readBytes(var16, var6, -121, 0);
              this.field_L[var5Lifetime2] = var16;
            }
          }
          this.field_r = new int[this.field_G][];
          this.field_H = new int[this.field_G];
          this.field_J = new int[this.field_G];
          this.field_y = new int[this.field_G][];
          this.field_t = new int[this.field_G][96];
          this.field_z = new int[this.field_G][];
          this.field_k = new int[this.field_G];
          this.field_C = new int[this.field_G];
          this.field_F = new int[this.field_G];
          this.field_d = new int[this.field_G];
          this.field_v = new int[this.field_G];
          this.field_b = new int[this.field_G];
          this.field_m = new int[this.field_G];
          this.field_u = new int[this.field_G][];
          var5Lifetime3 = param0.readUnsignedShort(17277);
          this.field_l = new int[var5Lifetime3];
          this.field_B = new int[var5Lifetime3];
          this.field_h = new PcmSample[var5Lifetime3];
          this.field_c = new int[var5Lifetime3];
          this.field_g = new int[var5Lifetime3];
          this.field_a = new int[var5Lifetime3];
          this.field_N = new int[var5Lifetime3];
          this.field_A = new int[var5Lifetime3];
          this.field_p = new int[var5Lifetime3];
          this.field_o = new int[var5Lifetime3];
          this.field_O = new int[var5Lifetime3];
          var5Lifetime4 = 0;
          for (var6Lifetime1 = 0; this.field_G > var6Lifetime1; var6Lifetime1++) {
            var7 = param0.readUnsignedByte((byte) 114);
            if (var7 > 0) {
              var4Lifetime1 = 0;
              for (var8 = 0; var8 < 96; var8++) {
                dupTemp$1 = var4Lifetime1 + param0.readUnsignedByte((byte) 114);
                var4Lifetime1 = dupTemp$1;
                this.field_t[var6Lifetime1][var8] = BufferedRandomAccessFile.bitwiseAnd(255, dupTemp$1) + var5Lifetime4;
              }
              this.field_d[var6Lifetime1] = param0.readUnsignedByte((byte) 114);
              var8Lifetime1 = param0.readUnsignedByte((byte) 114);
              this.field_k[var6Lifetime1] = param0.readUnsignedByte((byte) 114);
              this.field_b[var6Lifetime1] = param0.readUnsignedByte((byte) 114);
              this.field_H[var6Lifetime1] = this.field_b[var6Lifetime1] + param0.readUnsignedByte((byte) 114);
              this.field_J[var6Lifetime1] = param0.readUnsignedByte((byte) 114);
              var9 = param0.readUnsignedByte((byte) 114);
              this.field_F[var6Lifetime1] = param0.readUnsignedByte((byte) 114);
              this.field_C[var6Lifetime1] = param0.readUnsignedByte((byte) 114);
              this.field_v[var6Lifetime1] = this.field_C[var6Lifetime1] + param0.readUnsignedByte((byte) 114);
              var4Lifetime1Lifetime1 = 0;
              array$2 = new int[var8Lifetime1];
              this.field_y[var6Lifetime1] = array$2;
              var10 = 0;
              for (var11 = 0; var8Lifetime1 > var11; var11++) {
                dupTemp$3 = var10 + param0.readSignedSmart(-129);
                var10 = dupTemp$3;
                localTemp$4 = var4Lifetime1Lifetime1 + dupTemp$3;
                var4Lifetime1Lifetime1 = localTemp$4;
                this.field_y[var6Lifetime1][var11] = localTemp$4;
              }
              array$5 = new int[var8Lifetime1];
              this.field_u[var6Lifetime1] = array$5;
              var4Lifetime1Lifetime2 = 0;
              for (var11Lifetime1 = 0; var11Lifetime1 < var8Lifetime1; var11Lifetime1++) {
                dupTemp$6 = var4Lifetime1Lifetime2 + param0.readUnsignedByte((byte) 114);
                var4Lifetime1Lifetime2 = dupTemp$6;
                this.field_u[var6Lifetime1][var11Lifetime1] = BufferedRandomAccessFile.bitwiseAnd(255, dupTemp$6);
              }
              array$7 = new int[var9];
              this.field_r[var6Lifetime1] = array$7;
              var4Lifetime1Lifetime3 = 0;
              var10Lifetime1 = 0;
              for (var11Lifetime2 = 0; var11Lifetime2 < var9; var11Lifetime2++) {
                dupTemp$8 = var10Lifetime1 + param0.readSignedSmart(-129);
                var10Lifetime1 = dupTemp$8;
                localTemp$9 = var4Lifetime1Lifetime3 + dupTemp$8;
                var4Lifetime1Lifetime3 = localTemp$9;
                this.field_r[var6Lifetime1][var11Lifetime2] = localTemp$9;
              }
              var4Lifetime1Lifetime4 = 0;
              array$10 = new int[var9];
              this.field_z[var6Lifetime1] = array$10;
              for (var11Lifetime3 = 0; var9 > var11Lifetime3; var11Lifetime3++) {
                dupTemp$11 = var4Lifetime1Lifetime4 + param0.readUnsignedByte((byte) 114);
                var4Lifetime1Lifetime4 = dupTemp$11;
                this.field_z[var6Lifetime1][var11Lifetime3] = BufferedRandomAccessFile.bitwiseAnd(dupTemp$11, 255);
              }
              this.field_m[var6Lifetime1] = param0.readUnsignedShort(17277);
              for (var11Lifetime4 = 0; var11Lifetime4 < var7; var11Lifetime4++) {
                this.field_o[var5Lifetime4] = param0.readUnsignedMedium((byte) -127);
                this.field_B[var5Lifetime4] = param0.readUnsignedMedium((byte) 109);
                this.field_A[var5Lifetime4] = this.field_B[var5Lifetime4] + param0.readUnsignedMedium((byte) 86);
                this.field_a[var5Lifetime4] = param0.readUnsignedByte((byte) 114);
                this.field_g[var5Lifetime4] = param0.readByte(102);
                this.field_c[var5Lifetime4] = param0.readUnsignedByte((byte) 114);
                this.field_N[var5Lifetime4] = param0.readUnsignedByte((byte) 114);
                this.field_O[var5Lifetime4] = param0.readByte(28) - 1;
                this.field_l[var5Lifetime4] = param0.readUnsignedShort(17277);
                this.field_p[var5Lifetime4] = param0.readUnsignedShort(17277);
                var5Lifetime4++;
              }
            }
          }
          this.loadPendingInstrumentSamples(-1);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "lg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_E = new QuickChatParameterType(9, 0, 4, 1);
        field_I = "The tips are currently off.";
    }
}
