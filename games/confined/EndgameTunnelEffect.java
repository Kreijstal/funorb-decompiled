/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EndgameTunnelEffect {
    static ResourceArchive field_a;
    static PcmSample field_h;
    static byte[][] field_i;
    static String field_b;
    static String field_d;
    private GameSession field_c;
    private TunnelStarfield field_g;
    private double[] field_f;
    private int field_e;

    final void tickEndgameTunnelEffect(int param0) {
        this.field_c.field_m.field_Y = this.field_c.field_m.field_Y + 0.002;
        if (this.field_c.field_m.field_Y > 1.0) {
          this.field_c.field_m.field_Y = 1.0;
        }
        int var2 = 53 / ((param0 + 47) / 52);
        if (this.field_c.field_x.field_a > 1) {
          return;
        }
        if (this.field_e < 512) {
          this.field_e = this.field_e + 1;
        } else {
          this.field_c.field_B.field_jb.writeRotationMatrix((byte) 85, this.field_f);
          this.field_g.advanceTunnelStars(26214, this.field_f, 0.000009765625 * (double)this.field_e);
          return;
        }
        this.field_c.field_B.field_jb.writeRotationMatrix((byte) 85, this.field_f);
        this.field_g.advanceTunnelStars(26214, this.field_f, 0.000009765625 * (double)this.field_e);
    }

    public static void clearEndgameEffectStatics(int param0) {
        field_a = null;
        if (param0 == 1) {
          field_d = null;
          field_i = (byte[][]) null;
          field_b = null;
          field_h = null;
          return;
        }
        EndgameTunnelEffect.showAccountNameInLoginPanel(21);
        field_d = null;
        field_i = (byte[][]) null;
        field_b = null;
        field_h = null;
    }

    final static void showAccountNameInLoginPanel(int param0) {
        CachedArchiveSource.showLoginFormWithPrefill(param0 ^ 18996, EnemyFighter.field_Jb, (String) null);
        if (param0 != -18997) {
          field_h = (PcmSample) null;
        }
    }

    final void drawEndgameTunnelEffect(int param0) {
        int var2 = 0;
        double var3 = 0.0;
        int var2Lifetime1;
        double var3Lifetime1;
        if (param0 <= -55) {
          var2 = (int)(this.field_c.attenuateBrightnessThroughShockwave((byte) 81, 256.0) + 0.5);
          if (this.field_e == 0) {
            this.field_g.drawTunnelStarPoints((byte) -121, var2, this.field_c.field_m);
          } else {
            var3 = 0.000009765625 * (double)this.field_e;
            this.field_g.drawTunnelStarStreaks(var2, this.field_f[9] * var3, this.field_f[10] * var3, var3 * this.field_f[11], this.field_c.field_m, -1212126616);
          }
          return;
        }
        this.field_g = (TunnelStarfield) null;
        var2Lifetime1 = (int)(this.field_c.attenuateBrightnessThroughShockwave((byte) 81, 256.0) + 0.5);
        if (this.field_e == 0) {
          this.field_g.drawTunnelStarPoints((byte) -121, var2Lifetime1, this.field_c.field_m);
        } else {
          var3Lifetime1 = 0.000009765625 * (double)this.field_e;
          this.field_g.drawTunnelStarStreaks(var2Lifetime1, this.field_f[9] * var3Lifetime1, this.field_f[10] * var3Lifetime1, var3Lifetime1 * this.field_f[11], this.field_c.field_m, -1212126616);
        }
    }

    EndgameTunnelEffect(GameSession param0) {
        this.field_g = new TunnelStarfield();
        this.field_f = new double[12];
        this.field_e = 0;
        try {
          this.field_c = param0;
          param0.field_M = true;
          StartupLogoMesh.field_f = new AnimatedStoryPanel(100);
          KeyboardInput.field_f = 0;
          DelegatingCanvas.field_a = true;
          DelayedServerPacket.field_u = AccountRequestState.field_e;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "un.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = "Waiting for models";
        field_d = "Creating your account";
    }
}
