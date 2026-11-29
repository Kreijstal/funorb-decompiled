/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClusterMine extends DampedProjectile {
    static String field_Z;
    static RgbSprite[] field_U;
    static RgbSprite[] field_db;
    static PrimaryNodeDeque field_bb;
    static int[] field_ab;
    static String field_cb;

    final static EmailAvailabilityQuery getOrRefreshEmailValidation(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        EmailAvailabilityQuery stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AccountFormAndClientSupport.field_a.isAvailabilityCheckComplete(17237) &&
            !param1.equals(AccountFormAndClientSupport.field_a.getEmailAddress(55))) {
            AccountFormAndClientSupport.field_a = StartupAssetAndAccountSupport.createEmailAvailabilityQuery(param1, -6728);
          }
          var2_int = -64 % ((38 - param0) / 61);
          stackIn_4_0 = AccountFormAndClientSupport.field_a;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("uc.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final void handleDestruction(int param0) {
        int var2 = 0;
        int var3 = Confined.field_J ? 1 : 0;
        int var2Lifetime1;
        if (param0 != 26402) {
          ClusterMine.clearDeclaredStaticReferences(103);
        } else {
          this.spawnExplosionEffect((byte) 112, NineSliceFrame.field_a, 1.5);
          this.collectNearestTargets(AccountNameAvailabilityValidator.field_k, false);
          for (var2 = 0; var2 < 5; var2++) {
            ClientTimeAndListSupport.insertNodeBefore((IntrusiveNode) (this), 0, new ClusterMissileShell(this.field_A, (MovingTunnelEntity) (this), this.field_S, AccountNameAvailabilityValidator.field_k[var2]));
          }
          return;
        }
        this.spawnExplosionEffect((byte) 112, NineSliceFrame.field_a, 1.5);
        this.collectNearestTargets(AccountNameAvailabilityValidator.field_k, false);
        for (var2Lifetime1 = 0; var2Lifetime1 < 5; var2Lifetime1++) {
          ClientTimeAndListSupport.insertNodeBefore((IntrusiveNode) (this), 0, new ClusterMissileShell(this.field_A, (MovingTunnelEntity) (this), this.field_S, AccountNameAvailabilityValidator.field_k[var2Lifetime1]));
        }
    }

    final void drawInTunnel(PrimaryNodeDeque param0, double param1, int param2, TunnelCamera param3, DynamicLight param4) {
        if (this.field_N) {
          return;
        }
        try {
          this.drawLitEntityModel(DiskArchiveRequest.field_A, this.field_S, param4, (byte) 64, param1, param0, param3, 128);
          if (param2 >= -5) {
            this.handleDestruction(118);
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "uc.QA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    ClusterMine(GameSession param0, MovingTunnelEntity param1, Quaternion param2) {
        super(param0, param1, param2, 0.2, 0.03, 16.0);
        try {
          AudioAndDisplayResourceSupport.playEntitySoundEffect(NuclearMissile.field_eb, 96, param1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "uc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_ab = null;
        field_U = null;
        field_db = null;
        field_cb = null;
        field_Z = null;
        field_bb = null;
        if (param0 >= -124) {
          field_db = (RgbSprite[]) null;
        }
    }

    static {
        field_Z = "NORMAL";
        field_bb = new PrimaryNodeDeque();
        field_cb = "Waiting for music";
    }
}
