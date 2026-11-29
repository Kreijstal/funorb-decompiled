/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IsaacRandom {
    private int field_k;
    private int[] field_f;
    private int[] field_h;
    private int field_a;
    private int field_c;
    private int field_j;
    static IndexedSprite[] field_i;
    static IntrusiveDeque field_b;
    static Sprite field_d;
    static char[] field_g;
    static String field_e;

    final static AccountServiceResult pollAccountCreationResult(int param0) {
        if (ComboAndScoreRowState.field_o == MatchingFieldValidator.field_p) {
          throw new IllegalStateException();
        }
        if (ComboAndScoreRowState.field_o == Archive.field_d) {
          ComboAndScoreRowState.field_o = MatchingFieldValidator.field_p;
          return AlternateUsernameLoginCredentials.field_j;
        }
        if (param0 >= 14) {
          return null;
        }
        field_g = (char[]) null;
        return null;
    }

    private final void generateResults(int param0) {
        int var2 = 0;
        int dupTemp$1 = 0;
        int dupTemp$2 = 0;
        int var3;
        int var4;
        int var5;
        var5 = SolKnight.field_L ? 1 : 0;
        int fieldTemp$0 = this.field_a + 1;
        this.field_a = this.field_a + 1;
        this.field_j = this.field_j + fieldTemp$0;
        if (param0 != 12009) {
          this.field_k = 0;
        }
        for (var2 = 0; var2 < 256; var2++) {
          var3 = this.field_h[var2];
          if (0 != (2 & var2)) {
            if ((1 & var2) != 0) {
              this.field_c = this.field_c ^ this.field_c >>> 16;
            } else {
              this.field_c = this.field_c ^ this.field_c << 2;
            }
          } else {
            if ((1 & var2) == 0) {
              this.field_c = this.field_c ^ this.field_c << 13;
            } else {
              this.field_c = this.field_c ^ this.field_c >>> 6;
            }
          }
          this.field_c = this.field_c + this.field_h[var2 + 128 & 255];
          dupTemp$1 = this.field_j + this.field_c + this.field_h[WhirlpoolHasher.bitwiseAnd(1020, var3) >> 2];
          var4 = dupTemp$1;
          this.field_h[var2] = dupTemp$1;
          dupTemp$2 = this.field_h[WhirlpoolHasher.bitwiseAnd(var4 >> 8, 1020) >> 2] + var3;
          this.field_j = dupTemp$2;
          this.field_f[var2] = dupTemp$2;
        }
    }

    final int nextInt(byte param0) {
        int var2 = 58 % ((66 - param0) / 35);
        if (this.field_k == 0) {
          this.generateResults(12009);
          this.field_k = 256;
        }
        int fieldTemp$0 = this.field_k - 1;
        this.field_k = this.field_k - 1;
        return this.field_f[fieldTemp$0];
    }

    IsaacRandom(int[] param0) {
        int var2_int = 0;
        try {
          this.field_h = new int[256];
          this.field_f = new int[256];
          for (var2_int = 0; param0.length > var2_int; var2_int++) {
            this.field_f[var2_int] = param0[var2_int];
          }
          this.initializeState(93);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "r.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static Archive createStartupResourceArchive(int param0, int param1) {
        if (param1 <= 71) {
          return (Archive) null;
        }
        return NetworkGameClient.createResourceArchive(2097152, param0, 1, false, true, false);
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_d = null;
        int var1 = 121 % ((-28 - param0) / 52);
        field_b = null;
        field_e = null;
        field_i = null;
    }

    private final void initializeState(int param0) {
        int var2 = 0;
        int var11 = SolKnight.field_L ? 1 : 0;
        int var10 = -1640531527;
        int var4 = -1640531527;
        int var8 = -1640531527;
        int var5 = -1640531527;
        int var6 = -1640531527;
        int var7 = -1640531527;
        int var3 = -1640531527;
        int var9 = -1640531527;
        int var2Lifetime1;
        int var2Lifetime2;
        for (var2 = 0; var2 < 4; var2++) {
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
          var9 = var9 + var6;
          var7 = var7 + var8;
          var7 = var7 ^ var8 << 10;
          var8 = var8 + var9;
          var10 = var10 + var7;
          var8 = var8 ^ var9 >>> 4;
          var3 = var3 + var8;
          var9 = var9 + var10;
          var9 = var9 ^ var10 << 8;
          var10 = var10 + var3;
          var4 = var4 + var9;
          var10 = var10 ^ var3 >>> 9;
          var5 = var5 + var10;
          var3 = var3 + var4;
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < 256; var2Lifetime1 += 8) {
          var5 = var5 + this.field_f[var2Lifetime1 + 2];
          var10 = var10 + this.field_f[var2Lifetime1 + 7];
          var8 = var8 + this.field_f[var2Lifetime1 + 5];
          var7 = var7 + this.field_f[var2Lifetime1 + 4];
          var6 = var6 + this.field_f[var2Lifetime1 + 3];
          var9 = var9 + this.field_f[6 + var2Lifetime1];
          var4 = var4 + this.field_f[1 + var2Lifetime1];
          var3 = var3 + this.field_f[var2Lifetime1];
          var3 = var3 ^ var4 << 11;
          var6 = var6 + var3;
          var4 = var4 + var5;
          var4 = var4 ^ var5 >>> 2;
          var7 = var7 + var4;
          var5 = var5 + var6;
          var5 = var5 ^ var6 << 8;
          var6 = var6 + var7;
          var8 = var8 + var5;
          var6 = var6 ^ var7 >>> 16;
          var9 = var9 + var6;
          var7 = var7 + var8;
          var7 = var7 ^ var8 << 10;
          var8 = var8 + var9;
          var10 = var10 + var7;
          var8 = var8 ^ var9 >>> 4;
          var3 = var3 + var8;
          var9 = var9 + var10;
          var9 = var9 ^ var10 << 8;
          var4 = var4 + var9;
          var10 = var10 + var3;
          var10 = var10 ^ var3 >>> 9;
          var5 = var5 + var10;
          var3 = var3 + var4;
          this.field_h[var2Lifetime1] = var3;
          this.field_h[1 + var2Lifetime1] = var4;
          this.field_h[var2Lifetime1 + 2] = var5;
          this.field_h[3 + var2Lifetime1] = var6;
          this.field_h[var2Lifetime1 + 4] = var7;
          this.field_h[5 + var2Lifetime1] = var8;
          this.field_h[6 + var2Lifetime1] = var9;
          this.field_h[7 + var2Lifetime1] = var10;
        }
        var2Lifetime2 = 0;
        if (param0 <= 38) {
          this.initializeState(-101);
        }
        while (256 > var2Lifetime2) {
          var10 = var10 + this.field_h[7 + var2Lifetime2];
          var5 = var5 + this.field_h[2 + var2Lifetime2];
          var4 = var4 + this.field_h[1 + var2Lifetime2];
          var7 = var7 + this.field_h[4 + var2Lifetime2];
          var8 = var8 + this.field_h[5 + var2Lifetime2];
          var6 = var6 + this.field_h[3 + var2Lifetime2];
          var3 = var3 + this.field_h[var2Lifetime2];
          var9 = var9 + this.field_h[var2Lifetime2 + 6];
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
          var9 = var9 + var6;
          var7 = var7 + var8;
          var7 = var7 ^ var8 << 10;
          var10 = var10 + var7;
          var8 = var8 + var9;
          var8 = var8 ^ var9 >>> 4;
          var9 = var9 + var10;
          var3 = var3 + var8;
          var9 = var9 ^ var10 << 8;
          var10 = var10 + var3;
          var4 = var4 + var9;
          var10 = var10 ^ var3 >>> 9;
          var3 = var3 + var4;
          var5 = var5 + var10;
          this.field_h[var2Lifetime2] = var3;
          this.field_h[var2Lifetime2 + 1] = var4;
          this.field_h[var2Lifetime2 + 2] = var5;
          this.field_h[3 + var2Lifetime2] = var6;
          this.field_h[4 + var2Lifetime2] = var7;
          this.field_h[5 + var2Lifetime2] = var8;
          this.field_h[6 + var2Lifetime2] = var9;
          this.field_h[var2Lifetime2 + 7] = var10;
          var2Lifetime2 += 8;
        }
        this.generateResults(12009);
        this.field_k = 256;
    }

    final static void initializeStartupLogoAnimation(Archive param0, int param1, int param2, PcmStreamMixer param3) {
        try {
          TextFieldValidator.field_i = param1 * SoundLoadingAndRankingState.getConfiguredTickRate((byte) 96) / 1000;
          DiskCacheWorker.loadStartupLogoJingle(26197, param0);
          InputFieldPainterAndLoginFactory.loadStartupLogoMeshesAndMaterials(param0, param2 ^ -89);
          InteractiveWidget.loadStartupFinalFrameSlices(param2 + 2, param0);
          ProxySocketConnector.initializeLogoGammaTable(param2 ^ param2);
          ViewportSizingController.renderClientLogo((byte) 28);
          BufferedSocket.field_h = 0 - TextFieldValidator.field_i;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "r.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new IntrusiveDeque();
        field_e = "Waiting for graphics";
        field_g = new char[128];
    }
}
