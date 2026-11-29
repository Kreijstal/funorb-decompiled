/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IsaacRandom {
    static String field_d;
    static int field_b;
    private int field_a;
    static String field_m;
    static String[] field_f;
    static int field_j;
    private int[] field_e;
    private int[] field_l;
    private int field_c;
    static byte[][][] field_h;
    static int[] field_i;
    private int field_g;
    private int field_k;

    final static void submitLoginCredentials(boolean param0, String param1, String param2) {
        try {
          DiskCacheWorker.beginLoginWithCredentials(param2, param0, param1, (byte) 50);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "pc.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final void generateResults(int param0) {
        int var2 = 0;
        int dupTemp$1 = 0;
        int dupTemp$2 = 0;
        int var3;
        int var4;
        int var5;
        var5 = fleas.field_A ? 1 : 0;
        int fieldTemp$0 = this.field_a + 1;
        this.field_a = this.field_a + 1;
        this.field_k = this.field_k + fieldTemp$0;
        if (param0 != 2) {
          this.field_e = (int[]) null;
        }
        for (var2 = 0; var2 < 256; var2++) {
          var3 = this.field_l[var2];
          if ((2 & var2) == 0) {
            if (0 != (1 & var2)) {
              this.field_g = this.field_g ^ this.field_g >>> 6;
            } else {
              this.field_g = this.field_g ^ this.field_g << 13;
            }
          } else {
            if (0 != (var2 & 1)) {
              this.field_g = this.field_g ^ this.field_g >>> 16;
            } else {
              this.field_g = this.field_g ^ this.field_g << 2;
            }
          }
          this.field_g = this.field_g + this.field_l[255 & var2 + 128];
          dupTemp$1 = this.field_k + (this.field_l[KeyboardSnapshotSupport.bitwiseAnd(var3 >> 2, 255)] + this.field_g);
          var4 = dupTemp$1;
          this.field_l[var2] = dupTemp$1;
          dupTemp$2 = this.field_l[KeyboardSnapshotSupport.bitwiseAnd(var4 >> 8 >> 2, 255)] + var3;
          this.field_k = dupTemp$2;
          this.field_e[var2] = dupTemp$2;
        }
    }

    private final void initializeState(byte param0) {
        int var2 = 0;
        int var11 = fleas.field_A ? 1 : 0;
        int var4 = -1640531527;
        int var8 = -1640531527;
        int var7 = -1640531527;
        int var9 = -1640531527;
        int var6 = -1640531527;
        int var10 = -1640531527;
        int var3 = -1640531527;
        int var5 = -1640531527;
        int var2Lifetime1;
        int var2Lifetime2;
        for (var2 = 0; var2 < 4; var2++) {
          var3 = var3 ^ var4 << 11;
          var4 = var4 + var5;
          var6 = var6 + var3;
          var4 = var4 ^ var5 >>> 2;
          var5 = var5 + var6;
          var7 = var7 + var4;
          var5 = var5 ^ var6 << 8;
          var6 = var6 + var7;
          var8 = var8 + var5;
          var6 = var6 ^ var7 >>> 16;
          var7 = var7 + var8;
          var9 = var9 + var6;
          var7 = var7 ^ var8 << 10;
          var10 = var10 + var7;
          var8 = var8 + var9;
          var8 = var8 ^ var9 >>> 4;
          var3 = var3 + var8;
          var9 = var9 + var10;
          var9 = var9 ^ var10 << 8;
          var4 = var4 + var9;
          var10 = var10 + var3;
          var10 = var10 ^ var3 >>> 9;
          var3 = var3 + var4;
          var5 = var5 + var10;
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < 256; var2Lifetime1 += 8) {
          var10 = var10 + this.field_e[var2Lifetime1 + 7];
          var3 = var3 + this.field_e[var2Lifetime1];
          var5 = var5 + this.field_e[var2Lifetime1 + 2];
          var9 = var9 + this.field_e[var2Lifetime1 + 6];
          var8 = var8 + this.field_e[var2Lifetime1 + 5];
          var6 = var6 + this.field_e[3 + var2Lifetime1];
          var7 = var7 + this.field_e[var2Lifetime1 + 4];
          var4 = var4 + this.field_e[var2Lifetime1 + 1];
          var3 = var3 ^ var4 << 11;
          var6 = var6 + var3;
          var4 = var4 + var5;
          var4 = var4 ^ var5 >>> 2;
          var7 = var7 + var4;
          var5 = var5 + var6;
          var5 = var5 ^ var6 << 8;
          var8 = var8 + var5;
          var6 = var6 + var7;
          var6 = var6 ^ var7 >>> 16;
          var7 = var7 + var8;
          var9 = var9 + var6;
          var7 = var7 ^ var8 << 10;
          var10 = var10 + var7;
          var8 = var8 + var9;
          var8 = var8 ^ var9 >>> 4;
          var3 = var3 + var8;
          var9 = var9 + var10;
          var9 = var9 ^ var10 << 8;
          var10 = var10 + var3;
          var4 = var4 + var9;
          var10 = var10 ^ var3 >>> 9;
          var5 = var5 + var10;
          var3 = var3 + var4;
          this.field_l[var2Lifetime1] = var3;
          this.field_l[var2Lifetime1 + 1] = var4;
          this.field_l[2 + var2Lifetime1] = var5;
          this.field_l[var2Lifetime1 + 3] = var6;
          this.field_l[4 + var2Lifetime1] = var7;
          this.field_l[5 + var2Lifetime1] = var8;
          this.field_l[6 + var2Lifetime1] = var9;
          this.field_l[var2Lifetime1 + 7] = var10;
        }
        for (var2Lifetime2 = 0; 256 > var2Lifetime2; var2Lifetime2 += 8) {
          var10 = var10 + this.field_l[7 + var2Lifetime2];
          var6 = var6 + this.field_l[var2Lifetime2 + 3];
          var9 = var9 + this.field_l[var2Lifetime2 + 6];
          var8 = var8 + this.field_l[5 + var2Lifetime2];
          var4 = var4 + this.field_l[1 + var2Lifetime2];
          var3 = var3 + this.field_l[var2Lifetime2];
          var5 = var5 + this.field_l[var2Lifetime2 + 2];
          var7 = var7 + this.field_l[var2Lifetime2 + 4];
          var3 = var3 ^ var4 << 11;
          var4 = var4 + var5;
          var6 = var6 + var3;
          var4 = var4 ^ var5 >>> 2;
          var7 = var7 + var4;
          var5 = var5 + var6;
          var5 = var5 ^ var6 << 8;
          var6 = var6 + var7;
          var8 = var8 + var5;
          var6 = var6 ^ var7 >>> 16;
          var7 = var7 + var8;
          var9 = var9 + var6;
          var7 = var7 ^ var8 << 10;
          var8 = var8 + var9;
          var10 = var10 + var7;
          var8 = var8 ^ var9 >>> 4;
          var9 = var9 + var10;
          var3 = var3 + var8;
          var9 = var9 ^ var10 << 8;
          var4 = var4 + var9;
          var10 = var10 + var3;
          var10 = var10 ^ var3 >>> 9;
          var5 = var5 + var10;
          var3 = var3 + var4;
          this.field_l[var2Lifetime2] = var3;
          this.field_l[1 + var2Lifetime2] = var4;
          this.field_l[var2Lifetime2 + 2] = var5;
          this.field_l[3 + var2Lifetime2] = var6;
          this.field_l[var2Lifetime2 + 4] = var7;
          this.field_l[var2Lifetime2 + 5] = var8;
          this.field_l[6 + var2Lifetime2] = var9;
          this.field_l[7 + var2Lifetime2] = var10;
        }
        this.generateResults(2);
        this.field_c = 256;
        if (param0 != -125) {
          this.nextInt(-54);
        }
    }

    final static boolean hasProgressToSave(boolean param0) {
        String var2;
        boolean stackIn_9_0 = false;
        if (!param0) {
          var2 = (String) null;
          IsaacRandom.submitLoginCredentials(false, (String) null, (String) null);
        }
        stackIn_9_0 = (MenuControl.field_b != 0) || (fleas.field_L != 0) || (LevelUnlockState.field_a[1] != 0) || (LevelUnlockState.field_a[0] != 0);
        return stackIn_9_0;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_f = null;
        field_i = null;
        field_m = null;
        field_h = (byte[][][]) null;
        int var1 = -53 / ((-72 - param0) / 43);
    }

    final int nextInt(int param0) {
        if (param0 != 995108848) {
          field_m = (String) null;
        }
        if (this.field_c == 0) {
          this.generateResults(2);
          this.field_c = 256;
        }
        int fieldTemp$0 = this.field_c - 1;
        this.field_c = this.field_c - 1;
        return this.field_e[fieldTemp$0];
    }

    IsaacRandom(int[] param0) {
        int var2_int = 0;
        try {
          this.field_e = new int[256];
          this.field_l = new int[256];
          for (var2_int = 0; param0.length > var2_int; var2_int++) {
            this.field_e[var2_int] = param0[var2_int];
          }
          this.initializeState((byte) -125);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "pc.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_m = "Create a free account to store your progress.";
        field_i = new int[8192];
        field_d = "Achievements";
    }
}
