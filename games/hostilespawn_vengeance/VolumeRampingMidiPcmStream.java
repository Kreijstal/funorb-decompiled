/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VolumeRampingMidiPcmStream extends MidiPcmStream {
    static String field_X;
    private boolean field_Z;
    static boolean[] field_Q;
    private int[] field_db;
    private AudioChannelLevels field_gb;
    static boolean[] field_cb;
    private int[] field_Y;
    private int field_W;
    static MissionCheckpointState field_ab;
    static int[] field_ib;
    static int[] field_U;
    static int[] field_bb;
    static String[][] field_fb;
    static java.lang.reflect.Method field_eb;
    static String field_V;
    static char[] field_hb;

    final static void playTrackAtVolume(MusicTrack param0, int param1, byte param2, boolean param3) {
        Object var4 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        Throwable decompiledCaughtException = null;
        Object var4_ref = null;
        RuntimeException var4_ref2 = null;
        try {
          if (StatefulWidgetRenderer.field_w != null) {
            MissionTrackAndProjectileSupport.switchMissionTrack(1048576, 14654, param0, param1, param3);
          }
          if (param2 != -105) {
            return;
          }
          if (EncodedNameCredentials.field_l != null) {
            var4_ref = PendingByteArrayRead.field_m;
            synchronized (var4_ref) {
              EncodedNameCredentials.field_l.setChannelVolumeScale(param1, -1, (byte) -77);
              if (param0 == MissionMap.field_t) {
                return;
              }
              EncodedNameCredentials.field_l.stopPlayback(param2 ^ -4580);
              PendingByteArrayRead.field_m.flushAndMarkDrainCheck();
              MissionMap.field_t = param0;
              if (null != MissionMap.field_t) {
                EncodedNameCredentials.field_l.playTrack(param3, (byte) 38, MissionMap.field_t);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_19_0 = var4_ref2;
          stackIn_19_1 = new StringBuilder().append("kh.FB(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final synchronized void setChannelVolumeScale(int param0, int param1, byte param2) {
        if (param1 == -1) {
          this.field_W = param0;
          return;
        }
        super.setChannelVolumeScale(param0, param1, (byte) -113);
        if (param2 >= -47) {
          MusicTrack var5 = (MusicTrack) null;
          VolumeRampingMidiPcmStream.playTrackAtVolume((MusicTrack) null, 55, (byte) -98, false);
        }
        this.field_db[param1] = param0 << 12;
    }

    private final synchronized void setChannelVolumeTarget(int param0, int param1, int param2, int param3) {
        this.field_Z = false;
        if (null == this.field_gb) {
          this.field_gb = new AudioChannelLevels();
        }
        this.field_gb.field_d[param0] = param3;
        int var5 = this.field_db[param0];
        int var6 = (this.field_gb.field_d[param0] << 12) - var5;
        int var7 = -97 % ((param2 - 58) / 42);
        int var8 = 0;
        int var9 = 0;
        if (0 > var6) {
          var9 = 1;
          var6 = -var6;
        }
        if (var6 > 0) {
          var8 = (1 + var6) / (1 + param1);
        }
        this.field_Y[param0] = var9 != 0 ? -var8 : var8;
    }

    final synchronized void mixInto(int[] param0, int param1, int param2) {
        int var6 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_1 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = HostileSpawn.field_I ? 1 : 0;
        try {
          var4_int = this.getMasterVolume(122);
          this.setMasterVolume((byte) -58, var4_int * this.field_W >> 8);
          super.mixInto(param0, param1, param2);
          if (!this.field_Z) {
            var5 = 1;
            for (var6 = 0; var6 < 16; var6++) {
              var7 = this.field_Y[var6];
              if (0 != var7) {
                this.field_db[var6] = this.field_db[var6] + var7 * param2;
                var8 = this.field_gb.field_d[var6];
                stackIn_9_0 = (var8 <= this.field_db[var6] >> 12) ? 0 : 1;
                if (var7 <= 0) {
                  stackIn_12_1 = 0;
                } else {
                  stackIn_12_1 = 1;
                }
                if ((stackIn_9_0 ^ stackIn_12_1) != 0) {
                  this.field_Y[var6] = 0;
                  this.field_db[var6] = var8 << 12;
                } else {
                  var5 = 0;
                }
                super.setChannelVolumeScale(this.field_db[var6] >> 12, var6, (byte) -53);
              }
            }
            if (var5 != 0) {
              this.field_Z = true;
            }
          }
          this.setMasterVolume((byte) 55, var4_int);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_24_0 = var4;
          stackIn_24_1 = new StringBuilder().append("kh.A(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final synchronized void rampChannelVolumesOverMillis(AudioChannelLevels param0, int param1, int param2) {
        int var4_int = 0;
        try {
          if (param2 != -1702) {
            MusicTrack var5 = (MusicTrack) null;
            this.startTrack(false, (byte) 48, false, (MusicTrack) null);
          }
          var4_int = param1 * AudioOutput.field_g / 1000;
          this.setChannelVolumeRamp(var4_int, -17, param0);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "kh.GB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final void resetChannelVolumeScales(int param0) {
        int var2 = 0;
        int var3 = HostileSpawn.field_I ? 1 : 0;
        for (var2 = 0; var2 < 16; var2++) {
          this.field_db[var2] = 1048576;
        }
        if (param0 != 381) {
          field_bb = (int[]) null;
        }
        super.setChannelVolumeScale(256, -1, (byte) -107);
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_ab = null;
        field_hb = null;
        field_eb = null;
        field_ib = null;
        field_fb = (String[][]) null;
        field_X = null;
        field_Q = null;
        field_cb = null;
        field_U = null;
        if (param0 > -29) {
          field_Q = (boolean[]) null;
        }
        field_V = null;
        field_bb = null;
    }

    public VolumeRampingMidiPcmStream() {
        this.field_db = new int[16];
        this.field_Y = new int[16];
        this.field_W = 256;
        this.resetChannelVolumeScales(381);
    }

    private final synchronized void setChannelVolumeRamp(int param0, int param1, AudioChannelLevels param2) {
        int var4_int = 0;
        int var5 = 0;
        MusicTrack var6 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = HostileSpawn.field_I ? 1 : 0;
        try {
          this.field_gb = param2;
          for (var4_int = 0; var4_int < 16; var4_int++) {
            this.setChannelVolumeTarget(var4_int, param0, param1 ^ -128, this.field_gb.field_d[var4_int]);
          }
          if (param1 != -17) {
            var6 = (MusicTrack) null;
            VolumeRampingMidiPcmStream.playTrackAtVolume((MusicTrack) null, -104, (byte) -19, false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("kh.EB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    VolumeRampingMidiPcmStream(MidiPcmStream param0) {
        super(param0);
        this.field_db = new int[16];
        this.field_Y = new int[16];
        this.field_W = 256;
        try {
          this.resetChannelVolumeScales(381);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "kh.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final synchronized void startTrack(boolean param0, byte param1, boolean param2, MusicTrack param3) {
        try {
          if (param1 < 123) {
            MusicTrack var6 = (MusicTrack) null;
            VolumeRampingMidiPcmStream.playTrackAtVolume((MusicTrack) null, -112, (byte) 83, true);
          }
          this.resetChannelVolumeScales(381);
          super.startTrack(param0, (byte) 125, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "kh.Q(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_X = "No highscores";
        field_Q = new boolean[8];
        field_cb = new boolean[field_Q.length];
        field_U = new int[]{1, 0};
        field_ib = new int[4];
        field_ab = new MissionCheckpointState();
        field_fb = new String[][]{new String[]{"Power Cut", "Control", "Self Destruct", "Entrance", "Destruction", "Security", "Infiltration", "The Hive", "Regicide", "Escape", ""}, new String[]{"Medical", "Lockdown", "Breach", "Infest Station", "Bridge", "Nightmare", "Invasion", "Torment", "Planet-side", "Hostile Revenant"}};
        field_hb = new char[]{(char)8364, (char)0, (char)8218, (char)402, (char)8222, (char)8230, (char)8224, (char)8225, (char)710, (char)8240, (char)352, (char)8249, (char)338, (char)0, (char)381, (char)0, (char)0, (char)8216, (char)8217, (char)8220, (char)8221, (char)8226, (char)8211, (char)8212, (char)732, (char)8482, (char)353, (char)8250, (char)339, (char)0, (char)382, (char)376};
        field_V = "You found a secret area! There are many areas that don't appear on your scans. Keep your eyes peeled.";
    }
}
