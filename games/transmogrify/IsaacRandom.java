/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IsaacRandom {
    static Sprite field_f;
    static int[] field_c;
    private int[] field_j;
    private int field_i;
    private int field_d;
    private int[] field_e;
    private int field_g;
    private int field_a;
    static int field_b;
    static int field_h;

    final static void submitEligibleScore(boolean param0) {
        if (!param0) {
          return;
        }
        if (TextLayoutAndTileSupport.totalScore <= 0) {
          FullscreenNoticeType.field_c = null;
          return;
        }
        if (TintedButtonSprites.field_d) {
          FullscreenNoticeType.field_c = null;
          return;
        }
        if (ArchiveSourceManager.field_b) {
          FullscreenNoticeType.field_c = null;
          return;
        }
        if (IntrusiveDeque.isInteractiveLoginEnabled((byte) 92)) {
          FullscreenNoticeType.field_c = null;
          return;
        }
        if (ArchiveRequest.field_t != null) {
          FullscreenNoticeType.field_c = null;
          return;
        }
        ArchiveRequest.field_t = IntrusiveDequeIterator.queueAndSendScoreSubmission(DecodedSpritePixels.field_b, 36, new int[]{(TextLayoutAndTileSupport.totalScore << 6) + MouseInputHandler.field_c.field_o}, 3, QuickChatAndAccountPrompts.field_e, EmailFormatValidator.field_n, 65506, 29, DirectByteStorage.field_j);
        FullscreenNoticeType.field_c = null;
    }

    private final void generateResults(int param0) {
        int var2 = 0;
        int dupTemp$1 = 0;
        int dupTemp$2 = 0;
        int var3;
        int var4;
        int var5;
        var5 = Transmogrify.field_A ? 1 : 0;
        int fieldTemp$0 = this.field_i + 1;
        this.field_i = this.field_i + 1;
        this.field_g = this.field_g + fieldTemp$0;
        for (var2 = param0; 256 > var2; var2++) {
          var3 = this.field_j[var2];
          if ((2 & var2) == 0) {
            if ((var2 & 1) == 0) {
              this.field_d = this.field_d ^ this.field_d << 13;
            } else {
              this.field_d = this.field_d ^ this.field_d >>> 6;
            }
          } else {
            if (0 == (var2 & 1)) {
              this.field_d = this.field_d ^ this.field_d << 2;
            } else {
              this.field_d = this.field_d ^ this.field_d >>> 16;
            }
          }
          this.field_d = this.field_d + this.field_j[255 & var2 + 128];
          dupTemp$1 = this.field_d + this.field_j[GameMenuScreen.bitwiseAnd(1020, var3) >> 2] + this.field_g;
          var4 = dupTemp$1;
          this.field_j[var2] = dupTemp$1;
          dupTemp$2 = var3 + this.field_j[GameMenuScreen.bitwiseAnd(var4 >> 8 >> 2, 255)];
          this.field_g = dupTemp$2;
          this.field_e[var2] = dupTemp$2;
        }
    }

    final int nextInt(int param0) {
        int fieldTemp$0 = 0;
        int var2 = 0;
        int var2Lifetime1;
        if (this.field_a != 0) {
          var2 = -39 / ((11 - param0) / 54);
          fieldTemp$0 = this.field_a - 1;
          this.field_a = this.field_a - 1;
          return this.field_e[fieldTemp$0];
        }
        this.generateResults(0);
        this.field_a = 256;
        var2Lifetime1 = -39 / ((11 - param0) / 54);
        int fieldTemp$1 = this.field_a - 1;
        this.field_a = this.field_a - 1;
        return this.field_e[fieldTemp$1];
    }

    IsaacRandom(int[] param0) {
        int var2_int = 0;
        try {
          this.field_e = new int[256];
          this.field_j = new int[256];
          for (var2_int = 0; param0.length > var2_int; var2_int++) {
            this.field_e[var2_int] = param0[var2_int];
          }
          this.initializeState(true);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ug.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 94) {
          field_f = (Sprite) null;
          field_c = null;
          field_f = null;
          return;
        }
        field_c = null;
        field_f = null;
    }

    private final void initializeState(boolean param0) {
        int var2 = 0;
        int var11 = Transmogrify.field_A ? 1 : 0;
        int var2Lifetime1;
        int var2Lifetime2;
        if (!param0) {
          return;
        }
        int var3 = -1640531527;
        int var7 = -1640531527;
        int var4 = -1640531527;
        int var6 = -1640531527;
        int var8 = -1640531527;
        int var10 = -1640531527;
        int var9 = -1640531527;
        int var5 = -1640531527;
        for (var2 = 0; 4 > var2; var2++) {
          var3 = var3 ^ var4 << 11;
          var4 = var4 + var5;
          var6 = var6 + var3;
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
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < 256; var2Lifetime1 += 8) {
          var6 = var6 + this.field_e[3 + var2Lifetime1];
          var9 = var9 + this.field_e[var2Lifetime1 + 6];
          var8 = var8 + this.field_e[var2Lifetime1 + 5];
          var7 = var7 + this.field_e[4 + var2Lifetime1];
          var5 = var5 + this.field_e[2 + var2Lifetime1];
          var10 = var10 + this.field_e[7 + var2Lifetime1];
          var4 = var4 + this.field_e[1 + var2Lifetime1];
          var3 = var3 + this.field_e[var2Lifetime1];
          var3 = var3 ^ var4 << 11;
          var6 = var6 + var3;
          var4 = var4 + var5;
          var4 = var4 ^ var5 >>> 2;
          var5 = var5 + var6;
          var7 = var7 + var4;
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
          var5 = var5 + var10;
          var3 = var3 + var4;
          this.field_j[var2Lifetime1] = var3;
          this.field_j[var2Lifetime1 + 1] = var4;
          this.field_j[var2Lifetime1 + 2] = var5;
          this.field_j[3 + var2Lifetime1] = var6;
          this.field_j[4 + var2Lifetime1] = var7;
          this.field_j[var2Lifetime1 + 5] = var8;
          this.field_j[var2Lifetime1 + 6] = var9;
          this.field_j[7 + var2Lifetime1] = var10;
        }
        for (var2Lifetime2 = 0; var2Lifetime2 < 256; var2Lifetime2 += 8) {
          var4 = var4 + this.field_j[1 + var2Lifetime2];
          var10 = var10 + this.field_j[var2Lifetime2 + 7];
          var7 = var7 + this.field_j[var2Lifetime2 + 4];
          var3 = var3 + this.field_j[var2Lifetime2];
          var9 = var9 + this.field_j[6 + var2Lifetime2];
          var8 = var8 + this.field_j[5 + var2Lifetime2];
          var5 = var5 + this.field_j[var2Lifetime2 + 2];
          var6 = var6 + this.field_j[var2Lifetime2 + 3];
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
          this.field_j[var2Lifetime2] = var3;
          this.field_j[1 + var2Lifetime2] = var4;
          this.field_j[2 + var2Lifetime2] = var5;
          this.field_j[3 + var2Lifetime2] = var6;
          this.field_j[var2Lifetime2 + 4] = var7;
          this.field_j[var2Lifetime2 + 5] = var8;
          this.field_j[6 + var2Lifetime2] = var9;
          this.field_j[7 + var2Lifetime2] = var10;
        }
        this.generateResults(0);
        this.field_a = 256;
    }

    static {
        field_f = new Sprite(540, 140);
        field_h = 0;
    }
}
