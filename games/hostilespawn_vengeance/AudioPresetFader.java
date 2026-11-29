/*
 * Decompiled by CFR-JS 0.4.0.
 */
class AudioPresetFader {
    static IntrusiveDeque field_p;
    static int field_e;
    private double field_l;
    private double field_i;
    private int field_o;
    VolumeRampingMidiPcmStream field_n;
    private long field_c;
    AudioChannelLevels[] field_g;
    static String field_b;
    static String field_d;
    static long field_a;
    static int field_q;
    private int field_j;
    static PendingScoreSubmission field_h;
    static String field_f;
    private int field_m;
    static String field_k;

    void updateFade(int param0) {
        if (param0 != -24) {
          return;
        }
        long var2 = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
        double var4 = this.field_i * (double)(-this.field_c + var2);
        this.field_c = var2;
        if (0.0 == var4) {
          return;
        }
        this.field_l = this.field_l + var4;
        if (!(var4 > 0.0)) {
          if ((double)this.field_m >= this.field_l) {
            this.field_l = (double)this.field_m;
            this.field_i = 0.0;
            return;
          }
          return;
        }
        if ((double)this.field_m <= this.field_l) {
          this.field_l = (double)this.field_m;
          this.field_i = 0.0;
          return;
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_f = null;
        field_d = null;
        field_h = null;
        field_b = null;
        field_p = null;
        if (param0) {
          return;
        }
        field_k = null;
    }

    final void fadeToDefaultPreset(int param0, int param1) {
        if (0.0 != this.field_l) {
          if (param1 == 8000) {
            this.field_m = 0;
            this.field_n.rampChannelVolumesOverMillis(this.getChannelLevelPreset(0, (byte) 55), param0, -1702);
            this.field_i = -this.field_l / (double)param0;
            return;
          }
          this.resetFade(97);
          this.field_m = 0;
          this.field_n.rampChannelVolumesOverMillis(this.getChannelLevelPreset(0, (byte) 55), param0, -1702);
          this.field_i = -this.field_l / (double)param0;
          return;
        }
        if (this.field_m == 0) {
          return;
        }
        if (param1 == 8000) {
          this.field_m = 0;
          this.field_n.rampChannelVolumesOverMillis(this.getChannelLevelPreset(0, (byte) 55), param0, -1702);
          this.field_i = -this.field_l / (double)param0;
          return;
        }
        this.resetFade(97);
        this.field_m = 0;
        this.field_n.rampChannelVolumesOverMillis(this.getChannelLevelPreset(0, (byte) 55), param0, -1702);
        this.field_i = -this.field_l / (double)param0;
    }

    void resetFade(int param0) {
        if (param0 != 256) {
          return;
        }
        this.field_l = 0.0;
        this.field_m = 0;
        this.field_i = 0.0;
    }

    final static void resetTooltipState(byte param0) {
        GameMenuController.field_k = false;
        MissionMapEditor.field_q = -1;
        ClientAwtAndPacketSupport.field_d = null;
        if (param0 < 84) {
          return;
        }
        Base37AccountNames.field_d = -1;
        HostileRevenantMissionScript.field_l = 0;
    }

    private final AudioChannelLevels getChannelLevelPreset(int param0, byte param1) {
        if (param1 != 55) {
          field_d = (String) null;
          return this.field_g[param0];
        }
        return this.field_g[param0];
    }

    AudioPresetFader(VolumeRampingMidiPcmStream param0, AudioChannelLevels[] param1) {
        this.field_o = 8000;
        this.field_c = 0L;
        this.field_j = 100;
        try {
          this.field_n = param0;
          this.field_g = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ch.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean fadeToPreset(int param0, byte param1) {
        double var3 = 0.0;
        int var5 = 0;
        double var3Lifetime1;
        int var5Lifetime1;
        if (param0 == this.field_m) {
          return false;
        }
        if (param1 >= 86) {
          this.field_m = param0;
          var3 = (double)this.field_m - this.field_l;
          var5 = var3 < 0.0 ? this.field_o : this.field_j;
          this.field_n.rampChannelVolumesOverMillis(this.getChannelLevelPreset(this.field_m, (byte) 55), var5, -1702);
          this.field_i = var3 / (double)var5;
          return true;
        }
        this.fadeToDefaultPreset(65, 114);
        this.field_m = param0;
        var3Lifetime1 = (double)this.field_m - this.field_l;
        var5Lifetime1 = var3Lifetime1 < 0.0 ? this.field_o : this.field_j;
        this.field_n.rampChannelVolumesOverMillis(this.getChannelLevelPreset(this.field_m, (byte) 55), var5Lifetime1, -1702);
        this.field_i = var3Lifetime1 / (double)var5Lifetime1;
        return true;
    }

    static {
        field_e = 500;
        field_p = new IntrusiveDeque();
        field_d = "Discard";
        field_b = "This door is locked. There must be another way through.";
        field_q = 0;
        field_a = 20000000L;
        field_k = "I wonder what this is for.";
        field_f = "This shuttle has been eviscerated by the alien goo. There's no way I can use it now.";
    }
}
