/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DualLinkNode extends IntrusiveNode {
    static CoverageBitmapFont field_r;
    DualLinkNode field_q;
    long field_p;
    static String field_o;
    static volatile int field_n;
    DualLinkNode field_t;
    static MusicTrack field_s;

    final void unlinkSecondary(byte param0) {
        if (param0 > -90) {
          field_s = (MusicTrack) null;
          if (null != this.field_q) {
            this.field_q.field_t = this.field_t;
            this.field_t.field_q = this.field_q;
            this.field_q = null;
            this.field_t = null;
            return;
          }
          return;
        }
        if (null != this.field_q) {
          this.field_q.field_t = this.field_t;
          this.field_t.field_q = this.field_q;
          this.field_q = null;
          this.field_t = null;
          return;
        }
    }

    final static EmailAvailabilityQuery createEmailAvailabilityQuery(int param0, String param1) {
        RuntimeException var2 = null;
        EmailAvailabilityQuery stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -10218) {
            DualLinkNode.suspendTrackedMineSounds(-101);
          }
          stackIn_3_0 = new EmailAvailabilityQuery(param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("al.HA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_r = null;
        field_s = null;
        if (param0 != -483) {
          field_r = (CoverageBitmapFont) null;
          field_o = null;
          return;
        }
        field_o = null;
    }

    final static void suspendTrackedMineSounds(int param0) {
        int var1_int = 0;
        int var2 = 0;
        String var3 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = MinerDisturbance.field_ab;
        try {
          if (param0 <= 72) {
            var3 = (String) null;
            DualLinkNode.createEmailAvailabilityQuery(-123, (String) null);
          }
          for (var1_int = 0; var1_int < 25; var1_int++) {
            if (MineDebrisParticle.field_t[var1_int] != null) {
              if (MineDebrisParticle.field_t[var1_int].isSamplePositionOutOfRange()) {
                MineDebrisParticle.field_t[var1_int] = null;
              } else {
                MineMenuInitialization.removeSoundEffectFromMixer(MineDebrisParticle.field_t[var1_int], (byte) -113);
              }
            }
            if (ReflectionCheckRequest.field_u[var1_int] != null) {
              if (ReflectionCheckRequest.field_u[var1_int].isSamplePositionOutOfRange()) {
                ReflectionCheckRequest.field_u[var1_int] = null;
              } else {
                MineMenuInitialization.removeSoundEffectFromMixer(ReflectionCheckRequest.field_u[var1_int], (byte) -54);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "al.GA(" + param0 + ')');
        }
    }

    protected DualLinkNode() {
    }

    static {
        field_n = 0;
        field_o = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
    }
}
