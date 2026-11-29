/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuOrbAnimation {
    static GameMenuState field_f;
    private IsaacRandom field_l;
    private int[] field_i;
    private int[] field_c;
    static String field_a;
    static String field_h;
    private int field_e;
    private int[] field_m;
    private int[] field_n;
    static char field_k;
    private int field_o;
    static int[] field_j;
    private int[] field_d;
    private int field_g;
    private int[] field_b;

    private final void initializeOrbAnimation(byte param0) {
        int[] var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var5Lifetime1;
        var6 = OrbDefence.field_D ? 1 : 0;
        var2 = SoftwareRasterizer.field_b;
        var3 = SoftwareRasterizer.field_f;
        this.field_o = 0;
        this.field_m = new int[200];
        this.field_e = 0;
        if (param0 > -58) {
          MenuOrbAnimation.clearMenuAnimationReferences((byte) -52);
        }
        var4 = SoftwareRasterizer.field_l;
        this.field_d = new int[200];
        this.field_b = new int[200];
        this.field_g = 320;
        this.field_c = new int[200];
        this.field_l = new IsaacRandom(new int[]{1, 2, 3, 4, 5});
        this.field_i = new int[64];
        for (var5 = 0; var5 < 64; var5++) {
          this.field_i[var5] = 65537 * var5;
          if (var5 > 32) {
            this.field_i[var5] = ArchiveNetworkClient.bitwiseOr(this.field_i[var5], -8192 + 256 * var5);
          }
        }
        this.field_n = new int[32];
        for (var5Lifetime1 = 0; var5Lifetime1 < 16; var5Lifetime1++) {
          this.field_n[var5Lifetime1] = var5Lifetime1 * 262660;
          this.field_n[31 - var5Lifetime1] = var5Lifetime1 * 262660;
        }
        SoftwareRasterizer.field_f = var3;
        SoftwareRasterizer.field_b = var2;
        SoftwareRasterizer.field_l = var4;
        SoftwareRasterizer.resetClip();
    }

    final void drawOrbAnimation(boolean param0) {
        if (this.field_e >= 25) {
          this.drawOrbParticles((byte) -124, 25);
        } else {
          this.drawOrbParticles((byte) -119, 25 * TextHotspotBounds.field_f.field_e / 25);
        }
        if (!param0) {
          this.drawOrbParticles((byte) -53, -57);
        }
    }

    final static void queueReflectionCheckReplies(int param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var3 = OrbDefence.field_D ? 1 : 0;
        try {
          if (param0 != 192) {
            MenuOrbAnimation.clearMenuAnimationReferences((byte) 41);
          }
          var1 = GameOutputPacketState.field_b;
          while (LockedLevelAndStartupSupport.isPendingReflectionCheckReady(-1)) {
            var1.writeCipheredByte(8, -44);
            fieldTemp$0 = var1.position + 1;
            var1.position = var1.position + 1;
            var2 = fieldTemp$0;
            LogoRotationSupport.writeReflectionCheckReply((byte) 15, var1);
            GameOutputPacketState.field_b.backpatchByteLength((byte) 115, var1.position - var2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1_ref), "od.D(" + param0 + ')');
        }
    }

    public static void clearMenuAnimationReferences(byte param0) {
        if (param0 != -87) {
          MenuOrbAnimation.queueReflectionCheckReplies(31);
        }
        field_j = null;
        field_f = null;
        field_a = null;
        field_h = null;
    }

    private final void drawOrbParticles(byte param0, int param1) {
        int var10 = 0;
        int var3;
        int var4;
        int var6;
        int var8;
        int var11;
        int var5;
        int var7;
        int var9;
        var11 = OrbDefence.field_D ? 1 : 0;
        var3 = -120 + 2 * StrongCacheEntry.field_o;
        this.field_g = 75;
        if (ArchiveRequest.field_m == 3) {
          this.field_g = this.field_g + 370;
        }
        var4 = 108;
        SoftwareRasterizer.fillCircle(this.field_g, var3, var4 >> 1, 0);
        SoftwareRasterizer.drawCircleOutline(this.field_g, var3, var4 >> 1, 7798903);
        var6 = -102 / ((param0 + 55) / 63);
        for (var10 = 0; var10 < 200; var10++) {
          var8 = ((this.field_d[var10] >> 4) * (this.field_d[var10] >> 4) + (this.field_c[var10] >> 4) * (this.field_c[var10] >> 4)) / 3;
          if (var8 > 0) {
            var9 = var8 >> 4;
            var5 = (int)((double)(var4 * this.field_d[var10]) / Math.sqrt((double)(var8 * 3)));
            var7 = (int)((double)(var4 * this.field_c[var10]) / Math.sqrt((double)(var8 * 3)));
            if (param1 > 25) {
              var8 = var8 + (10 * param1 - 250);
              var9 = var9 + (-25 + param1);
            }
            if (var9 > 63) {
              var9 = 63;
            }
            SoftwareRasterizer.addRadialGlow((var5 >> 1) + (this.field_g << 4), (var3 << 4) + (var7 >> 1), var8 >> 2 >> 1, var9, this.field_i);
          }
        }
        SoftwareRasterizer.fillCircleAlpha(this.field_g, var3, var4 >> 1, 0, 50);
        SoftwareRasterizer.addRadialGlowClippedSpans(this.field_g << 4, var3 << 4, 2 + var4 << 4 >> 1, 192, this.field_n);
        if (param1 < 25) {
          SoftwareRasterizer.fillCircleAlpha(this.field_g, var3, 48, 0, 250 - 10 * param1);
        }
        SoftwareRasterizer.addRadialGlowClippedSpans(this.field_g << 4, var3 << 4, 2 + var4 << 4 >> 1, 192, this.field_n);
        SoftwareRasterizer.addRadialGlowClippedSpans(this.field_g << 4, var3 << 4, 2 + var4 << 4 >> 1, 192, this.field_n);
        SoftwareRasterizer.addRadialGlowClippedSpans(this.field_g << 4, var3 << 4, 2 + var4 << 4 >> 1, 192, this.field_n);
    }

    final void advanceOrbAnimation(int param0) {
        int var2;
        double var3;
        int var5;
        int var2Lifetime1;
        var5 = OrbDefence.field_D ? 1 : 0;
        if (MenuRasterAndAnimationSupport.isMenuOrbAnimationAbsent(52)) {
          return;
        }
        this.field_e = this.field_e + 1;
        if (param0 < 4) {
          this.field_m = (int[]) null;
        }
        for (var2 = 0; var2 < 200; var2++) {
          if (this.field_m[var2] > this.field_d[var2]) {
            this.field_d[var2] = this.field_d[var2] + 6;
          }
          if (this.field_d[var2] > this.field_m[var2]) {
            this.field_d[var2] = this.field_d[var2] - 3;
          }
          if (this.field_c[var2] < this.field_b[var2]) {
            this.field_c[var2] = this.field_c[var2] + 3;
          }
          if (this.field_b[var2] < this.field_c[var2]) {
            this.field_c[var2] = this.field_c[var2] - 6;
          }
        }
        var2Lifetime1 = 864 + this.field_l.nextInt(128) % 160;
        var3 = (double)(this.field_l.nextInt(128) % 214) + (double)(this.field_l.nextInt(128) % 100) * 0.01;
        this.field_m[this.field_o] = (int)((double)var2Lifetime1 * Math.sin(var3));
        this.field_b[this.field_o] = (int)((double)var2Lifetime1 * Math.cos(var3));
        this.field_o = this.field_o + 1;
        if (200 <= this.field_o) {
          this.field_o = 0;
        }
        return;
    }

    MenuOrbAnimation() {
        this.initializeOrbAnimation((byte) -116);
    }

    static {
        field_h = "This is a hidden Achievement";
        field_a = "PANICO";
    }
}
