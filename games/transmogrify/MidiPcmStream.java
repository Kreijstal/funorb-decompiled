/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class MidiPcmStream extends PcmStream {
    private int[] field_y;
    private int[] field_r;
    private MusicPatchNode[][] field_l;
    private int[] field_p;
    private int[] field_H;
    static int field_q;
    static int field_R;
    private int field_w;
    private int[] field_G;
    private int[] field_M;
    private MidiFileReader field_I;
    int[] field_D;
    private IntrusiveNodeHashTable field_Q;
    private int[] field_o;
    private int[] field_K;
    int[] field_P;
    private int[] field_F;
    private int[] field_t;
    private int[] field_N;
    static String field_L;
    private MusicPatchNode[][] field_u;
    int[] field_v;
    private int[] field_C;
    private int field_B;
    private int[] field_z;
    private int field_J;
    private boolean field_A;
    private long field_s;
    private MusicPatchPcmStream field_m;
    private long field_O;
    private int field_n;
    private boolean field_k;
    private int field_E;
    private MusicTrack field_x;

    final synchronized boolean prepareTrackSamples(int param0, boolean param1, SoundCache param2, MusicTrack param3, ResourceArchive param4) {
        int stackIn_21_0 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        Object var7 = null;
        MidiNoteMask var8 = null;
        int var9 = 0;
        MusicPatch var10 = null;
        int var11 = 0;
        var11 = Transmogrify.field_A ? 1 : 0;
        try {
          param3.buildPatchUsage();
          if (param1) {
            return false;
          }
          var6_int = 1;
          var7 = null;
          if (param0 > 0) {
            var7 = new int[]{param0};
          }
          var8 = (MidiNoteMask) (param3.field_h.first(1000));
          while (var8 != null) {
            var9 = (int)var8.key;
            var10 = (MusicPatch) (this.field_Q.findByKey((long)var9, 0));
            if (var10 == null) {
              var10 = EmailLoginCredentials.loadMusicPatch(var9, 270, param4);
              if (var10 != null) {
                this.field_Q.put((long)var9, (byte) -66, var10);
              } else {
                var6_int = 0;
              }
            }
            if (var10 != null &&
              !var10.prepareSamples(param2, (int[]) (var7), -1, var8.field_h)) {
              var6_int = 0;
            }
            var8 = (MidiNoteMask) (param3.field_h.next(110));
          }
          if (var6_int != 0) {
            param3.releasePatchUsage();
          }
          stackIn_21_0 = var6_int;
          return stackIn_21_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_24_0 = var6;
          stackIn_24_1 = new StringBuilder().append("lc.O(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param3 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param4 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    final synchronized void playTrack(int param0, boolean param1, MusicTrack param2) {
        try {
          this.startTrack(param1, param2, true, (byte) -81);
          int var4_int = -58 / ((65 - param0) / 58);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "lc.SA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final synchronized void stopPlayback(int param0) {
        this.clearMidiPlayback((byte) 112, true);
        if (param0 != 16) {
          this.field_O = -106L;
        }
    }

    final synchronized void mixInto(int[] param0, int param1, int param2) {
        int var4_int = 0;
        long var5 = 0L;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          if (this.field_I.hasMidiData()) {
            var4_int = this.field_w * this.field_I.field_h / AudioOutput.field_p;
            while (true) {
              var5 = (long)param2 * (long)var4_int + this.field_O;
              if (-var5 + this.field_s >= 0L) {
                this.field_O = var5;
                break;
              }
              var7 = (int)((this.field_s + (-this.field_O + ((long)var4_int - 1L))) / (long)var4_int);
              this.field_O = this.field_O + (long)var4_int * (long)var7;
              this.field_m.mixInto(param0, param1, var7);
              param1 = param1 + var7;
              param2 = param2 - var7;
              this.advanceMidiEvents(false);
              if (this.field_I.hasMidiData()) {
                continue;
              }
              this.field_m.mixInto(param0, param1, param2);
              return;
            }
          }
          this.field_m.mixInto(param0, param1, param2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("lc.K(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void handleMidiMessage(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var6Lifetime4;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var8Lifetime1;
        int var5Lifetime3Lifetime1;
        int var5Lifetime3Lifetime2;
        int var6Lifetime3Lifetime1;
        int var6Lifetime3Lifetime2;
        var9 = Transmogrify.field_A ? 1 : 0;
        var3 = -117 % ((param0 + 62) / 44);
        var4 = 240 & param1;
        if (var4 == 128) {
          var5 = param1 & 15;
          var6 = (32651 & param1) >> 8;
          var7 = (8373600 & param1) >> 16;
          this.noteOff(0, var7, var6, var5);
          return;
        }
        if (144 == var4) {
          var5Lifetime1 = 15 & param1;
          var6Lifetime1 = (32665 & param1) >> 8;
          var7Lifetime1 = (8354010 & param1) >> 16;
          if (var7Lifetime1 > 0) {
            this.noteOn(var5Lifetime1, var6Lifetime1, var7Lifetime1, -106);
          } else {
            this.noteOff(0, 64, var6Lifetime1, var5Lifetime1);
          }
          return;
        }
        if (160 == var4) {
          var5Lifetime2 = param1 & 15;
          var6Lifetime2 = param1 >> 8 & 127;
          var7Lifetime2 = 127 & param1 >> 16;
          this.onPolyPressure(8373600, var5Lifetime2, var7Lifetime2, var6Lifetime2);
          return;
        }
        if (176 != var4) {
          if (var4 == 192) {
            var5Lifetime3 = param1 & 15;
            var6Lifetime3 = 127 & param1 >> 8;
            this.setProgram(this.field_K[var5Lifetime3] + var6Lifetime3, var5Lifetime3, 122);
            return;
          }
          if (var4 == 208) {
            var5Lifetime3Lifetime1 = param1 & 15;
            var6Lifetime3Lifetime1 = 127 & param1 >> 8;
            this.onChannelPressure(var5Lifetime3Lifetime1, 872, var6Lifetime3Lifetime1);
            return;
          }
          if (224 == var4) {
            var5Lifetime3Lifetime2 = 15 & param1;
            var6Lifetime3Lifetime2 = (param1 >> 9 & 16256) + ((param1 & 32603) >> 8);
            this.setPitchWheel(var5Lifetime3Lifetime2, var6Lifetime3Lifetime2, -106);
            return;
          }
          var4 = param1 & 255;
          if (var4 != 255) {
            return;
          }
          this.resetPlaybackChannels(false, true);
          return;
        }
        var5Lifetime4 = 15 & param1;
        var6Lifetime4 = (32739 & param1) >> 8;
        var7Lifetime3 = (8326702 & param1) >> 16;
        if (var6Lifetime4 == 0) {
          this.field_K[var5Lifetime4] = (var7Lifetime3 << 14) + GameMenuScreen.bitwiseAnd(-2080769, this.field_K[var5Lifetime4]);
        }
        if (var6Lifetime4 == 32) {
          this.field_K[var5Lifetime4] = GameMenuScreen.bitwiseAnd(-16257, this.field_K[var5Lifetime4]) + (var7Lifetime3 << 7);
        }
        if (1 == var6Lifetime4) {
          this.field_p[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_p[var5Lifetime4], -16257) + (var7Lifetime3 << 7);
        }
        if (var6Lifetime4 == 33) {
          this.field_p[var5Lifetime4] = GameMenuScreen.bitwiseAnd(-128, this.field_p[var5Lifetime4]) + var7Lifetime3;
        }
        if (5 == var6Lifetime4) {
          this.field_y[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_y[var5Lifetime4], -16257) + (var7Lifetime3 << 7);
        }
        if (var6Lifetime4 == 37) {
          this.field_y[var5Lifetime4] = GameMenuScreen.bitwiseAnd(-128, this.field_y[var5Lifetime4]) + var7Lifetime3;
        }
        if (7 == var6Lifetime4) {
          this.field_z[var5Lifetime4] = (var7Lifetime3 << 7) + GameMenuScreen.bitwiseAnd(this.field_z[var5Lifetime4], -16257);
        }
        if (39 == var6Lifetime4) {
          this.field_z[var5Lifetime4] = var7Lifetime3 + GameMenuScreen.bitwiseAnd(this.field_z[var5Lifetime4], -128);
        }
        if (var6Lifetime4 == 10) {
          this.field_N[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_N[var5Lifetime4], -16257) + (var7Lifetime3 << 7);
        }
        if (var6Lifetime4 == 42) {
          this.field_N[var5Lifetime4] = GameMenuScreen.bitwiseAnd(-128, this.field_N[var5Lifetime4]) + var7Lifetime3;
        }
        if (11 == var6Lifetime4) {
          this.field_C[var5Lifetime4] = (var7Lifetime3 << 7) + GameMenuScreen.bitwiseAnd(this.field_C[var5Lifetime4], -16257);
        }
        if (var6Lifetime4 == 43) {
          this.field_C[var5Lifetime4] = var7Lifetime3 + GameMenuScreen.bitwiseAnd(-128, this.field_C[var5Lifetime4]);
        }
        if (var6Lifetime4 == 64) {
          if (var7Lifetime3 >= 64) {
            this.field_v[var5Lifetime4] = DiskArchiveRequest.bitwiseOr(this.field_v[var5Lifetime4], 1);
          } else {
            this.field_v[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_v[var5Lifetime4], -2);
          }
        }
        if (var6Lifetime4 == 65) {
          if (var7Lifetime3 >= 64) {
            this.field_v[var5Lifetime4] = DiskArchiveRequest.bitwiseOr(this.field_v[var5Lifetime4], 2);
          } else {
            this.releaseUnmappedVoices(-60, var5Lifetime4);
            this.field_v[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_v[var5Lifetime4], -3);
          }
        }
        if (var6Lifetime4 == 99) {
          this.field_o[var5Lifetime4] = GameMenuScreen.bitwiseAnd(127, this.field_o[var5Lifetime4]) + (var7Lifetime3 << 7);
        }
        if (var6Lifetime4 == 98) {
          this.field_o[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_o[var5Lifetime4], 16256) + var7Lifetime3;
        }
        if (var6Lifetime4 == 101) {
          this.field_o[var5Lifetime4] = GameMenuScreen.bitwiseAnd(127, this.field_o[var5Lifetime4]) + 16384 + (var7Lifetime3 << 7);
        }
        if (100 == var6Lifetime4) {
          this.field_o[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_o[var5Lifetime4], 16256) + (16384 + var7Lifetime3);
        }
        if (120 == var6Lifetime4) {
          this.removeChannelVoices(var5Lifetime4, (byte) 102);
        }
        if (var6Lifetime4 == 121) {
          this.resetChannel(var5Lifetime4, (byte) 59);
        }
        if (123 == var6Lifetime4) {
          this.allNotesOff(-107, var5Lifetime4);
        }
        if (var6Lifetime4 == 6) {
          var8 = this.field_o[var5Lifetime4];
          if (var8 == 16384) {
            this.field_F[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_F[var5Lifetime4], -16257) + (var7Lifetime3 << 7);
          }
        }
        if (38 == var6Lifetime4) {
          var8Lifetime1 = this.field_o[var5Lifetime4];
          if (var8Lifetime1 == 16384) {
            this.field_F[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_F[var5Lifetime4], -128) + var7Lifetime3;
          }
        }
        if (16 == var6Lifetime4) {
          this.field_P[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_P[var5Lifetime4], -16257) + (var7Lifetime3 << 7);
        }
        if (var6Lifetime4 == 48) {
          this.field_P[var5Lifetime4] = GameMenuScreen.bitwiseAnd(-128, this.field_P[var5Lifetime4]) + var7Lifetime3;
        }
        if (var6Lifetime4 == 81) {
          if (64 > var7Lifetime3) {
            this.resetChannelVoicePhases(var5Lifetime4, 42);
            this.field_v[var5Lifetime4] = GameMenuScreen.bitwiseAnd(this.field_v[var5Lifetime4], -5);
          } else {
            this.field_v[var5Lifetime4] = DiskArchiveRequest.bitwiseOr(this.field_v[var5Lifetime4], 4);
          }
        }
        if (var6Lifetime4 == 17) {
          this.setRetriggerRate(var5Lifetime4, false, (this.field_t[var5Lifetime4] & -16257) + (var7Lifetime3 << 7));
        }
        if (var6Lifetime4 != 49) {
          return;
        }
        this.setRetriggerRate(var5Lifetime4, false, (-128 & this.field_t[var5Lifetime4]) + var7Lifetime3);
    }

    private final void setDefaultProgram(int param0, int param1, int param2) {
        this.field_G[param2] = param1;
        this.field_K[param2] = GameMenuScreen.bitwiseAnd(param1, -128);
        this.setProgram(param1, param2, 73);
        if (param0 != 14731) {
          this.firstChildStream();
        }
    }

    public static void resetStaticState(int param0) {
        field_L = null;
        if (param0 > -24) {
          field_q = -58;
        }
    }

    private final int computeNotePan(MusicPatchNode param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 1135851910) {
            this.allNotesOff(-62, 28);
          }
          var3_int = this.field_N[param0.field_u];
          if (var3_int < 8192) {
            stackIn_6_0 = var3_int * param0.field_k + 32 >> 6;
            return stackIn_6_0;
          }
          stackIn_4_0 = 16384 - ((128 - param0.field_k) * (-var3_int + 16384) + 32 >> 6);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("lc.LA(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void handleAchievementServiceReply(boolean param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        BitPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var9 = null;
        int[] var10 = null;
        AchievementNotice var11 = null;
        BitPacketBuffer var12 = null;
        int[] var13 = null;
        GameLoadRequest var14 = null;
        GameLoadRequest var15 = null;
        int[] var16 = null;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          var12 = WordLanguage.field_l;
          if (param0) {
            field_L = (String) null;
          }
          var2 = var12.readUnsignedByte((byte) 27);
          if (var2 == 0) {
            var10 = StandardContentDialog.allocateServiceResultValues(false);
            var16 = var10;
            var13 = var16;
            var3 = var13;
            var9 = var10;
            var4 = var9;
            var5 = var12;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte((byte) 48);
            for (var7 = 0; var6 > var7; var7++) {
              var9[var7] = ((PacketBuffer) ((Object) var5)).readInt((byte) -124);
            }
            var14 = (GameLoadRequest) (LabeledWidgetContainer.field_G.beginForward((byte) -95));
            if (var14 == null) {
              NamedSpriteLoader.closeGameConnection(1);
              return;
            }
            var14.field_i = true;
            var14.field_k = var16[0];
            var14.field_g = var3;
            var14.unlink(5);
            return;
          }
          if (var2 == 1) {
            var11 = (AchievementNotice) (ArchiveRequest.field_r.beginForward((byte) -95));
            if (var11 == null) {
              NamedSpriteLoader.closeGameConnection(1);
              return;
            }
            var11.unlink(5);
          } else {
            if (var2 == 2) {
              var15 = (GameLoadRequest) (LabeledWidgetContainer.field_G.beginForward((byte) -95));
              if (var15 == null) {
                NamedSpriteLoader.closeGameConnection(1);
                return;
              }
              var15.field_g = StandardContentDialog.allocateServiceResultValues(false);
              var15.field_k = var15.field_g[0];
              var15.field_i = true;
              var15.unlink(5);
            } else {
              ClientErrorReporter.reportClientError((Throwable) null, 63, "A1: " + ProgressMessageDialog.formatGamePacketDiagnostics(48));
              NamedSpriteLoader.closeGameConnection(1);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "lc.FA(" + param0 + ')');
        }
    }

    final synchronized PcmStream nextChildStream() {
        return null;
    }

    private final void setRetriggerRate(int param0, boolean param1, int param2) {
        this.field_t[param0] = param2;
        this.field_D[param0] = (int)(2097152.0 * Math.pow(2.0, 0.00054931640625 * (double)param2) + 0.5);
        if (param1) {
          MusicPatchNode var5 = (MusicPatchNode) null;
          this.isVoiceInactive(101, (MusicPatchNode) null);
        }
    }

    private final void resetChannelVoicePhases(int param0, int param1) {
        MusicPatchNode var3 = null;
        int var4 = Transmogrify.field_A ? 1 : 0;
        if (0 != (4 & this.field_v[param0])) {
          var3 = (MusicPatchNode) (this.field_m.field_q.beginForward((byte) -95));
          while (var3 != null) {
            if (~param0 == ~var3.field_u) {
              var3.field_n = 0;
            }
            var3 = (MusicPatchNode) (this.field_m.field_q.nextForward(true));
          }
        }
        if (param1 < 12) {
          this.setRetriggerRate(-119, false, -13);
        }
    }

    private final void allNotesOff(int param0, int param1) {
        MusicPatchNode var3;
        int var4;
        int var5;
        var5 = Transmogrify.field_A ? 1 : 0;
        var3 = (MusicPatchNode) (this.field_m.field_q.beginForward((byte) -95));
        var4 = -103 / ((-19 - param0) / 37);
        while (var3 != null) {
          if ((param1 < 0 ||
            param1 == var3.field_u) &&
            var3.field_p < 0) {
            this.field_u[var3.field_u][var3.field_i] = null;
            var3.field_p = 0;
          }
          var3 = (MusicPatchNode) (this.field_m.field_q.nextForward(true));
        }
    }

    final synchronized void releasePatchSampleIds(boolean param0) {
        int var3 = Transmogrify.field_A ? 1 : 0;
        if (!param0) {
          return;
        }
        MusicPatch var4 = (MusicPatch) (this.field_Q.first(1000));
        while (var4 != null) {
          var4.releaseSampleIds(75);
          var4 = (MusicPatch) (this.field_Q.next(44));
        }
    }

    private final void onPolyPressure(int param0, int param1, int param2, int param3) {
        if (param0 != 8373600) {
          this.clearMidiPlayback((byte) 42, false);
        }
    }

    private final void removeChannelVoices(int param0, byte param1) {
        int var3;
        MusicPatchNode var4;
        int var5;
        var5 = Transmogrify.field_A ? 1 : 0;
        var3 = -100 / ((param1 + 68) / 44);
        var4 = (MusicPatchNode) (this.field_m.field_q.beginForward((byte) -95));
        while (var4 != null) {
          if (param0 < 0 ||
            var4.field_u == param0) {
            if (var4.field_y != null) {
              var4.field_y.fadeOutAndUnlink(AudioOutput.field_p / 100);
              if (var4.field_y.hasRemainingRampFrames()) {
                this.field_m.field_m.addChildStream(var4.field_y);
              }
              var4.releaseReferences(false);
            }
            if (var4.field_p < 0) {
              this.field_u[var4.field_u][var4.field_i] = null;
            }
            var4.unlink(5);
          }
          var4 = (MusicPatchNode) (this.field_m.field_q.nextForward(true));
        }
    }

    private final void resetPlaybackChannels(boolean param0, boolean param1) {
        int var3 = 0;
        int var4 = Transmogrify.field_A ? 1 : 0;
        int var3Lifetime1;
        if (!param1) {
          this.allNotesOff(69, -1);
        } else {
          this.removeChannelVoices(-1, (byte) -115);
        }
        this.resetChannel(-1, (byte) 48);
        for (var3 = 0; var3 < 16; var3++) {
          this.field_H[var3] = this.field_G[var3];
        }
        if (param0) {
          this.onChannelPressure(-49, -104, 66);
        }
        int var5 = 0;
        var3Lifetime1 = var5;
        while (var5 < 16) {
          this.field_K[var5] = GameMenuScreen.bitwiseAnd(this.field_G[var5], -128);
          var5++;
        }
    }

    private final void resetChannel(int param0, byte param1) {
        int var4;
        var4 = Transmogrify.field_A ? 1 : 0;
        if (param0 < 0) {
          for (param0 = 0; param0 < 16; param0++) {
            this.resetChannel(param0, (byte) 76);
          }
        } else {
          this.field_z[param0] = 12800;
          this.field_N[param0] = 8192;
          this.field_C[param0] = 16383;
          this.field_M[param0] = 8192;
          this.field_p[param0] = 0;
          this.field_y[param0] = 8192;
          if (param1 < 44) {
            this.setPitchWheel(-32, 71, 26);
          }
          this.releaseUnmappedVoices(-60, param0);
          this.resetChannelVoicePhases(param0, 79);
          this.field_v[param0] = 0;
          this.field_o[param0] = 32767;
          this.field_F[param0] = 256;
          this.field_P[param0] = 0;
          this.setRetriggerRate(param0, false, 8192);
        }
    }

    final void applySampleOffset(boolean param0, boolean param1, MusicPatchNode param2) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          var4_int = param2.field_t.field_l.length;
          if (param1 &&
            param2.field_t.field_i) {
            var6 = -param2.field_t.field_k + (var4_int + var4_int);
            var4_int = var4_int << 8;
            var5 = (int)((long)this.field_P[param2.field_u] * (long)var6 >> 6);
            if (var5 >= var4_int) {
              param2.field_y.setReversePlayback(true);
              var5 = -var5 + var4_int + var4_int - 1;
            }
          } else {
            var5 = (int)((long)this.field_P[param2.field_u] * (long)var4_int >> 6);
          }
          param2.field_y.setSamplePositionFixed(var5);
          if (param0) {
            this.field_s = 117L;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("lc.TA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final synchronized PcmStream firstChildStream() {
        return (PcmStream) ((Object) this.field_m);
    }

    private final void onChannelPressure(int param0, int param1, int param2) {
        if (param1 != 872) {
          this.field_N = (int[]) null;
        }
    }

    private final int computeNoteVolume(MusicPatchNode param0, byte param1) {
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        MusicPatchEnvelope var9 = null;
        MusicPatchEnvelope var10 = null;
        int stackIn_3_0 = 0;
        int stackIn_21_0 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        try {
          if (this.field_r[param0.field_u] == 0) {
            stackIn_3_0 = 0;
            return stackIn_3_0;
          }
          if (param1 != -77) {
            this.skipFrames(7);
          }
          var9 = param0.field_s;
          var10 = var9;
          var4 = 4096 + this.field_C[param0.field_u] * this.field_z[param0.field_u] >> 13;
          var4 = 16384 + var4 * var4 >> 15;
          var4 = param0.field_B * var4 + 16384 >> 15;
          var4 = 128 + var4 * this.field_B >> 8;
          var4 = 128 + this.field_r[param0.field_u] * var4 >> 8;
          if (var10.field_k > 0) {
            var4 = (int)((double)var4 * Math.pow(0.5, (double)param0.field_z * 0.00001953125 * (double)var10.field_k) + 0.5);
          }
          if (var10.field_g != null) {
            var5 = param0.field_m;
            var6 = var10.field_g[param0.field_q + 1];
            if (param0.field_q < var10.field_g.length - 2) {
              var7 = var9.field_g[param0.field_q] << 8 & 65280;
              var8 = (var10.field_g[2 + param0.field_q] & 255) << 8;
              var6 = var6 + (-var7 + var5) * (-var6 + var10.field_g[3 + param0.field_q]) / (-var7 + var8);
            }
            var4 = var6 * var4 + 32 >> 6;
          }
          if (param0.field_p > 0 &&
            var10.field_c != null) {
            var5Lifetime1 = param0.field_p;
            var6Lifetime1 = var10.field_c[1 + param0.field_w];
            if (param0.field_w < var10.field_c.length - 2) {
              var7Lifetime1 = (var9.field_c[param0.field_w] & 255) << 8;
              var8Lifetime1 = (var10.field_c[param0.field_w + 2] & 255) << 8;
              var6Lifetime1 = var6Lifetime1 + (var10.field_c[param0.field_w + 3] - var6Lifetime1) * (var5Lifetime1 - var7Lifetime1) / (var8Lifetime1 - var7Lifetime1);
            }
            var4 = var4 * var6Lifetime1 + 32 >> 6;
          }
          stackIn_21_0 = var4;
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_24_0 = var3;
          stackIn_24_1 = new StringBuilder().append("lc.T(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    final synchronized int getSchedulingCost() {
        return 0;
    }

    final synchronized void setMidiStreamVolume(boolean param0, int param1) {
        if (!param0) {
          this.field_B = 32;
        }
        this.field_w = param1;
    }

    private final void releaseUnmappedVoices(int param0, int param1) {
        MusicPatchNode var3;
        int var4;
        var4 = Transmogrify.field_A ? 1 : 0;
        if (param0 != -60) {
          this.field_F = (int[]) null;
        }
        if (0 != (this.field_v[param1] & 2)) {
          var3 = (MusicPatchNode) (this.field_m.field_q.beginForward((byte) -95));
          while (var3 != null) {
            if (param1 == var3.field_u) {
              if (null != this.field_u[param1][var3.field_i]) {
                var3 = (MusicPatchNode) (this.field_m.field_q.nextForward(true));
                continue;
              }
              if (var3.field_p < 0) {
                var3.field_p = 0;
              }
            }
            var3 = (MusicPatchNode) (this.field_m.field_q.nextForward(true));
          }
        }
    }

    private final void noteOff(int param0, int param1, int param2, int param3) {
        MusicPatchNode var6 = null;
        int var7 = Transmogrify.field_A ? 1 : 0;
        MusicPatchNode var8 = this.field_u[param3][param2];
        if (var8 == null) {
          return;
        }
        this.field_u[param3][param2] = null;
        if (param0 == (this.field_v[param3] & 2)) {
          var8.field_p = 0;
        } else {
          var6 = (MusicPatchNode) (this.field_m.field_q.beginForward((byte) -95));
          while (var6 != null) {
            if (var6.field_u == var8.field_u && var6.field_p < 0 &&
              var6 != var8) {
              var8.field_p = 0;
              break;
            }
            var6 = (MusicPatchNode) (this.field_m.field_q.nextForward(true));
          }
        }
    }

    private final int computeNoteSampleStep(MusicPatchNode param0, byte param1) {
        int stackIn_12_0 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        MusicPatchEnvelope var4 = null;
        int var5 = 0;
        int var6 = 0;
        double var7 = 0.0;
        BitPacketBuffer var9 = null;
        int var5Lifetime1;
        try {
          var3_int = param0.field_C + (param0.field_v * param0.field_x >> 12);
          var3_int = var3_int + ((this.field_M[param0.field_u] - 8192) * this.field_F[param0.field_u] >> 12);
          if (param1 < 82) {
            var9 = (BitPacketBuffer) null;
            MidiPcmStream.writeReadyReflectionCheckResults((byte) 127, (BitPacketBuffer) null);
          }
          var4 = param0.field_s;
          if (var4.field_a > 0 && (!(var4.field_e <= 0) ||
            this.field_p[param0.field_u] > 0)) {
            var5 = var4.field_e << 2;
            var6 = var4.field_i << 1;
            if (param0.field_o < var6) {
              var5 = var5 * param0.field_o / var6;
            }
            var5 = var5 + (this.field_p[param0.field_u] >> 7);
            var7 = Math.sin((double)(param0.field_l & 511) * 0.01227184630308513);
            var3_int = var3_int + (int)(var7 * (double)var5);
          }
          var5Lifetime1 = (int)((double)(256 * param0.field_t.field_h) * Math.pow(2.0, 0.0003255208333333333 * (double)var3_int) / (double)AudioOutput.field_p + 0.5);
          stackIn_12_0 = (1 > var5Lifetime1) ? 1 : var5Lifetime1;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("lc.I(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final synchronized boolean isMidiReady(byte param0) {
        if (param0 > -25) {
          return true;
        }
        return this.field_I.hasMidiData();
    }

    final static void writeReadyReflectionCheckResults(byte param0, BitPacketBuffer param1) {
        try {
          int var6 = 0;
          int var11_int = 0;
          RuntimeException stackIn_67_0 = null;
          StringBuilder stackIn_67_1 = null;
          String stackIn_68_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var2 = null;
          int var3 = 0;
          int var4 = 0;
          int var5 = 0;
          int var7_int = 0;
          ClassNotFoundException var7 = null;
          InvalidClassException var7_ref = null;
          StreamCorruptedException var7_ref2 = null;
          OptionalDataException var7_ref3 = null;
          IllegalAccessException var7_ref4 = null;
          IllegalArgumentException var7_ref5 = null;
          java.lang.reflect.InvocationTargetException var7_ref6 = null;
          SecurityException var7_ref7 = null;
          IOException var7_ref8 = null;
          NullPointerException var7_ref9 = null;
          Exception var7_ref10 = null;
          Throwable var7_ref11 = null;
          int var9 = 0;
          Object[] var10 = null;
          Object var11 = null;
          ObjectInputStream var12 = null;
          int var13 = 0;
          ReflectionCheckRequest var14 = null;
          Object var16 = null;
          Object var17 = null;
          java.lang.reflect.Field var17_ref = null;
          ReflectionCheckRequest var18 = null;
          Object var19 = null;
          java.lang.reflect.Field var20 = null;
          Object var22 = null;
          Object var23 = null;
          byte[][] var26 = null;
          java.lang.reflect.Field var27 = null;
          java.lang.reflect.Field var28 = null;
          java.lang.reflect.Method var29 = null;
          java.lang.reflect.Method var30 = null;
          int var9Lifetime1;
          var19 = null;
          var17 = null;
          var16 = null;
          var22 = null;
          var23 = null;
          var13 = Transmogrify.field_A ? 1 : 0;
          try {
            var14 = (ReflectionCheckRequest) (SecondaryNodeDequeIterator.field_f.beginForward((byte) -95));
            var18 = var14;
            if (var18 == null) {
              return;
            }
            var3 = 0;
            for (var4 = 0; var4 < var18.field_p; var4++) {
              if (var14.field_m[var4] != null) {
                if (var14.field_m[var4].status == 2) {
                  var14.field_k[var4] = -5;
                }
                if (var14.field_m[var4].status == 0) {
                  var3 = 1;
                }
              }
              if (var14.field_o[var4] != null) {
                if (var14.field_o[var4].status == 2) {
                  var14.field_k[var4] = -6;
                }
                if (var14.field_o[var4].status == 0) {
                  var3 = 1;
                }
              }
            }
            if (var3 != 0) {
              return;
            }
            var4 = param1.position;
            param1.writeInt(-109, var18.field_i);
            var5 = 117 % ((param0 - 0) / 44);
            for (var6 = 0; var18.field_p > var6; var6++) {
              if (0 != var18.field_k[var6]) {
                param1.writeByte(6389, var18.field_k[var6]);
              } else {
                try {
                  var7_int = var18.field_j[var6];
                  if (0 != var7_int) {
                    if (var7_int != 1) {
                      if (var7_int == 2) {
                        var28 = (java.lang.reflect.Field) (var18.field_m[var6].result);
                        var9 = var28.getModifiers();
                        param1.writeByte(6389, 0);
                        param1.writeInt(-107, var9);
                      }
                    } else {
                      var17_ref = (java.lang.reflect.Field) (var18.field_m[var6].result);
                      var20 = var17_ref;
                      var20.setInt((Object) null, var18.field_h[var6]);
                      param1.writeByte(6389, 0);
                    }
                  } else {
                    var27 = (java.lang.reflect.Field) (var18.field_m[var6].result);
                    var9 = var27.getInt((Object) null);
                    param1.writeByte(6389, 0);
                    param1.writeInt(-119, var9);
                  }
                  if (var7_int == 3) {
                    var29 = (java.lang.reflect.Method) (var18.field_o[var6].result);
                    var26 = var18.field_g[var6];
                    var10 = new Object[var26.length];
                    for (var11_int = 0; var26.length > var11_int; var11_int++) {
                      var12 = new ObjectInputStream((InputStream) ((Object) new ByteArrayInputStream(var26[var11_int])));
                      var10[var11_int] = var12.readObject();
                    }
                    var11 = var29.invoke((Object) null, var10);
                    if (var11 == null) {
                      param1.writeByte(6389, 0);
                    } else if (var11 instanceof Number) {
                      param1.writeByte(6389, 1);
                      param1.writeLong(1908720528, ((Number) (var11)).longValue());
                    } else if (!(var11 instanceof String)) {
                      param1.writeByte(6389, 4);
                    } else {
                      param1.writeByte(6389, 2);
                      param1.writeString(-110, (String) (var11));
                    }
                  } else {
                    if (4 == var7_int) {
                      var30 = (java.lang.reflect.Method) (var18.field_o[var6].result);
                      var9Lifetime1 = var30.getModifiers();
                      param1.writeByte(6389, 0);
                      param1.writeInt(-107, var9Lifetime1);
                    }
                  }
                } catch (java.lang.ClassNotFoundException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var7 = (ClassNotFoundException) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -10);
                } catch (java.io.InvalidClassException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var7_ref = (InvalidClassException) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -11);
                } catch (java.io.StreamCorruptedException decompiledCaughtParameter2) {
                  decompiledCaughtException = decompiledCaughtParameter2;
                  var7_ref2 = (StreamCorruptedException) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -12);
                } catch (java.io.OptionalDataException decompiledCaughtParameter3) {
                  decompiledCaughtException = decompiledCaughtParameter3;
                  var7_ref3 = (OptionalDataException) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -13);
                } catch (java.lang.IllegalAccessException decompiledCaughtParameter4) {
                  decompiledCaughtException = decompiledCaughtParameter4;
                  var7_ref4 = (IllegalAccessException) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -14);
                } catch (java.lang.IllegalArgumentException decompiledCaughtParameter5) {
                  decompiledCaughtException = decompiledCaughtParameter5;
                  var7_ref5 = (IllegalArgumentException) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -15);
                } catch (java.lang.reflect.InvocationTargetException decompiledCaughtParameter6) {
                  decompiledCaughtException = decompiledCaughtParameter6;
                  var7_ref6 = (java.lang.reflect.InvocationTargetException) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -16);
                } catch (java.lang.SecurityException decompiledCaughtParameter7) {
                  decompiledCaughtException = decompiledCaughtParameter7;
                  var7_ref7 = (SecurityException) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -17);
                } catch (java.io.IOException decompiledCaughtParameter8) {
                  decompiledCaughtException = decompiledCaughtParameter8;
                  var7_ref8 = (IOException) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -18);
                } catch (java.lang.NullPointerException decompiledCaughtParameter9) {
                  decompiledCaughtException = decompiledCaughtParameter9;
                  var7_ref9 = (NullPointerException) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -19);
                } catch (java.lang.Exception decompiledCaughtParameter10) {
                  decompiledCaughtException = decompiledCaughtParameter10;
                  var7_ref10 = (Exception) (Object) decompiledCaughtException;
                  param1.writeByte(6389, -20);
                } catch (java.lang.Throwable decompiledCaughtParameter11) {
                  decompiledCaughtException = decompiledCaughtParameter11;
                  var7_ref11 = decompiledCaughtException;
                  param1.writeByte(6389, -21);
                }
              }
            }
            param1.appendCrc32(var4, -1323322296);
            var18.unlink(5);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter12) {
            decompiledCaughtException = decompiledCaughtParameter12;
            var2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_67_0 = var2;
            stackIn_67_1 = new StringBuilder().append("lc.S(").append(param0).append(',');
            if (param1 == null) {
              stackIn_68_2 = "null";
            } else {
              stackIn_68_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_67_0), ((StringBuilder) (Object) stackIn_67_1).append(stackIn_68_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void setProgram(int param0, int param1, int param2) {
        int var4 = 0;
        int var5 = Transmogrify.field_A ? 1 : 0;
        if (param2 < 64) {
          MusicTrack var6 = (MusicTrack) null;
          this.startTrack(false, (MusicTrack) null, true, (byte) 16);
        }
        if (this.field_H[param1] != param0) {
          this.field_H[param1] = param0;
          for (var4 = 0; var4 < 128; var4++) {
            this.field_l[param1][var4] = null;
          }
        }
    }

    private final void noteOn(int param0, int param1, int param2, int param3) {
        boolean stackIn_19_1 = false;
        boolean stackIn_20_2 = false;
        MusicPatchNode var5;
        int var6_int;
        PcmSample var6;
        MusicPatchNode var7;
        MusicPatchNode var8;
        int var9;
        MusicPatch var10;
        MusicPatch var11;
        var9 = Transmogrify.field_A ? 1 : 0;
        this.noteOff(0, 64, param1, param0);
        if ((2 & this.field_v[param0]) != 0) {
          var5 = (MusicPatchNode) (this.field_m.field_q.beginBackward(-10231));
          while (var5 != null) {
            if (param0 == var5.field_u &&
              0 > var5.field_p) {
              this.field_u[param0][var5.field_i] = null;
              this.field_u[param0][param1] = var5;
              var6_int = var5.field_C + (var5.field_x * var5.field_v >> 12);
              var5.field_C = var5.field_C + (-var5.field_i + param1 << 8);
              var5.field_x = 4096;
              var5.field_v = -var5.field_C + var6_int;
              var5.field_i = param1;
              return;
            }
            var5 = (MusicPatchNode) (this.field_m.field_q.nextBackward(-33));
          }
        }
        var10 = (MusicPatch) (this.field_Q.findByKey((long)this.field_H[param0], 0));
        var11 = var10;
        if (var11 == null) {
          return;
        }
        if (param3 >= -76) {
          this.stopPlayback(-47);
        }
        var6 = var10.field_j[param1];
        if (var6 == null) {
          return;
        }
        var7 = new MusicPatchNode();
        var7.field_u = param0;
        var7.field_t = var6;
        var7.field_h = var10;
        var7.field_s = var10.field_m[param1];
        var7.field_j = var10.field_g[param1];
        var7.field_i = param1;
        var7.field_B = var10.field_n[param1] * param2 * (param2 * var11.field_h) + 1024 >> 11;
        var7.field_k = var10.field_p[param1] & 255;
        var7.field_C = (param1 << 8) - (32767 & var10.field_k[param1]);
        var7.field_m = 0;
        var7.field_w = 0;
        var7.field_q = 0;
        var7.field_p = -1;
        var7.field_z = 0;
        if (this.field_P[param0] == 0) {
          var7.field_y = PcmSampleStream.createForSampleStep(var6, this.computeNoteSampleStep(var7, (byte) 106), this.computeNoteVolume(var7, (byte) -77), this.computeNotePan(var7, 1135851910));
        } else {
          var7.field_y = PcmSampleStream.createForSampleStep(var6, this.computeNoteSampleStep(var7, (byte) 123), 0, this.computeNotePan(var7, 1135851910));
          stackIn_19_1 = false;
          stackIn_20_2 = !(var10.field_k[param1] >= 0);
          this.applySampleOffset(stackIn_19_1, stackIn_20_2, var7);
        }
        if (var10.field_k[param1] < 0) {
          var7.field_y.setLoopCount(-1);
        }
        if (0 <= var7.field_j) {
          var8 = this.field_l[param0][var7.field_j];
          if (var8 != null &&
            var8.field_p < 0) {
            this.field_u[param0][var8.field_i] = null;
            var8.field_p = 0;
          }
          this.field_l[param0][var7.field_j] = var7;
        }
        this.field_m.field_q.addLast(var7, -107);
        this.field_u[param0][param1] = var7;
        return;
    }

    private final synchronized void clearMidiPlayback(byte param0, boolean param1) {
        this.field_I.release();
        this.field_x = null;
        int var3 = 14 / ((param0 - 11) / 49);
        this.resetPlaybackChannels(false, param1);
    }

    final boolean updateVoice(byte param0, int param1, int param2, int[] param3, MusicPatchNode param4) {
        RuntimeException stackIn_66_0 = null;
        StringBuilder stackIn_66_1 = null;
        String stackIn_67_2 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        MusicPatchEnvelope var7 = null;
        int var8 = 0;
        double var9 = 0.0;
        int var11 = 0;
        var11 = Transmogrify.field_A ? 1 : 0;
        try {
          param4.field_r = AudioOutput.field_p / 100;
          if (0 <= param4.field_p && (param4.field_y == null ||
            param4.field_y.isSamplePositionOutOfRange())) {
            param4.releaseReferences(false);
            param4.unlink(5);
            if (param4.field_j > 0 &&
              param4 == this.field_l[param4.field_u][param4.field_j]) {
              this.field_l[param4.field_u][param4.field_j] = null;
              return true;
            }
            return true;
          }
          var6_int = param4.field_x;
          if (var6_int > 0) {
            var6_int = var6_int - (int)(0.5 + Math.pow(2.0, (double)this.field_y[param4.field_u] * 0.0004921259842519685) * 16.0);
            if (var6_int < 0) {
              var6_int = 0;
            }
            param4.field_x = var6_int;
          }
          param4.field_y.setSampleStepMagnitude(this.computeNoteSampleStep(param4, (byte) 94));
          if (param0 < 116) {
            return true;
          }
          var7 = param4.field_s;
          var8 = 0;
          param4.field_l = param4.field_l + var7.field_a;
          param4.field_o = param4.field_o + 1;
          var9 = 0.000005086263020833333 * (double)((-60 + param4.field_i << 8) + (param4.field_v * param4.field_x >> 12));
          if (var7.field_k > 0) {
            if (var7.field_b <= 0) {
              param4.field_z = param4.field_z + 128;
            } else {
              param4.field_z = param4.field_z + (int)(128.0 * Math.pow(2.0, var9 * (double)var7.field_b) + 0.5);
            }
            if (param4.field_z * var7.field_k >= 819200) {
              var8 = 1;
            }
          }
          if (var7.field_g != null) {
            if (var7.field_f <= 0) {
              param4.field_m = param4.field_m + 128;
            } else {
              param4.field_m = param4.field_m + (int)(128.0 * Math.pow(2.0, var9 * (double)var7.field_f) + 0.5);
            }
            while (param4.field_q < var7.field_g.length - 2) {
              if (param4.field_m > (255 & var7.field_g[2 + param4.field_q]) << 8) {
                param4.field_q = param4.field_q + 2;
                continue;
              }
              break;
            }
            if (param4.field_q == var7.field_g.length - 2 &&
              var7.field_g[param4.field_q + 1] == 0) {
              var8 = 1;
            }
          }
          if (param4.field_p >= 0 &&
            null != var7.field_c &&
            (1 & this.field_v[param4.field_u]) == 0 && (!(0 <= param4.field_j) ||
            this.field_l[param4.field_u][param4.field_j] != param4)) {
            if (var7.field_d <= 0) {
              param4.field_p = param4.field_p + 128;
            } else {
              param4.field_p = param4.field_p + (int)(128.0 * Math.pow(2.0, var9 * (double)var7.field_d) + 0.5);
            }
            while (var7.field_c.length - 2 > param4.field_w) {
              if (param4.field_p > (255 & var7.field_c[2 + param4.field_w]) << 8) {
                param4.field_w = param4.field_w + 2;
                continue;
              }
              break;
            }
            if (param4.field_w == var7.field_c.length - 2) {
              var8 = 1;
            }
          }
          if (var8 == 0) {
            param4.field_y.rampVolumeAndPan(param4.field_r, this.computeNoteVolume(param4, (byte) -77), this.computeNotePan(param4, 1135851910));
            return false;
          }
          param4.field_y.fadeOutAndUnlink(param4.field_r);
          if (param3 == null) {
            param4.field_y.skipFrames(param2);
          } else {
            param4.field_y.mixInto(param3, param1, param2);
          }
          if (param4.field_y.hasRemainingRampFrames()) {
            this.field_m.field_m.addChildStream(param4.field_y);
          }
          param4.releaseReferences(false);
          if (param4.field_p >= 0) {
            param4.unlink(5);
            if (param4.field_j > 0 &&
              this.field_l[param4.field_u][param4.field_j] == param4) {
              this.field_l[param4.field_u][param4.field_j] = null;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_66_0 = var6;
          stackIn_66_1 = new StringBuilder().append("lc.GA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_67_2 = "null";
          } else {
            stackIn_67_2 = "{...}";
          }
          stackIn_69_1 = ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',');
          if (param4 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_66_0), ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(')').toString());
        }
    }

    private final synchronized void startTrack(boolean param0, MusicTrack param1, boolean param2, byte param3) {
        int var6 = 0;
        int var7 = Transmogrify.field_A ? 1 : 0;
        this.clearMidiPlayback((byte) -100, param2);
        this.field_I.parse(param1.field_g);
        this.field_A = param0 ? true : false;
        this.field_O = 0L;
        int var5_int = this.field_I.trackCount();
        if (param3 != -81) {
          return;
        }
        try {
          for (var6 = 0; var6 < var5_int; var6++) {
            this.field_I.seekTrack(var6);
            this.field_I.readDelta(var6);
            this.field_I.saveTrackPosition(var6);
          }
          this.field_n = this.field_I.nextTrack();
          this.field_J = this.field_I.field_a[this.field_n];
          this.field_s = this.field_I.tickTime(this.field_J);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "lc.RA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final synchronized void setChannelGain(int param0, int param1, int param2) {
        int var4 = 0;
        int var5;
        var5 = Transmogrify.field_A ? 1 : 0;
        if (param2 != 0) {
          return;
        }
        if (param0 < 0) {
          for (var4 = 0; var4 < 16; var4++) {
            this.field_r[var4] = param1;
          }
        } else {
          this.field_r[param0] = param1;
        }
    }

    final synchronized void setMasterVolume(byte param0, int param1) {
        if (param0 <= 99) {
          this.field_G = (int[]) null;
        }
        this.field_B = param1;
    }

    final boolean isVoiceInactive(int param0, MusicPatchNode param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 7) {
            this.setDefaultProgram(85, -70, 31);
          }
          if (param1.field_y != null) {
            return false;
          }
          if (0 <= param1.field_p) {
            param1.unlink(5);
            if (0 < param1.field_j &&
              param1 == this.field_l[param1.field_u][param1.field_j]) {
              this.field_l[param1.field_u][param1.field_j] = null;
              return true;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("lc.JA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final synchronized void skipFrames(int param0) {
        int var2;
        long var3;
        int var5;
        int var6;
        var6 = Transmogrify.field_A ? 1 : 0;
        if (this.field_I.hasMidiData()) {
          var2 = this.field_w * this.field_I.field_h / AudioOutput.field_p;
          while (true) {
            var3 = (long)param0 * (long)var2 + this.field_O;
            if (0L <= -var3 + this.field_s) {
              this.field_O = var3;
              break;
            }
            var5 = (int)((-1L + (this.field_s - this.field_O) + (long)var2) / (long)var2);
            this.field_O = this.field_O + (long)var5 * (long)var2;
            param0 = param0 - var5;
            this.field_m.skipFrames(var5);
            this.advanceMidiEvents(false);
            if (!this.field_I.hasMidiData()) {
              break;
            }
          }
        }
        this.field_m.skipFrames(param0);
    }

    private final void setPitchWheel(int param0, int param1, int param2) {
        int var4 = 83 / ((-33 - param2) / 63);
        this.field_M[param0] = param1;
    }

    private final void advanceMidiEvents(boolean param0) {
        int stackIn_22_0 = 0;
        int stackIn_22_1 = 0;
        int var2;
        int var3;
        long var4;
        int var6;
        int var7;
        var7 = Transmogrify.field_A ? 1 : 0;
        if (param0) {
          return;
        }
        var2 = this.field_n;
        var3 = this.field_J;
        var4 = this.field_s;
        if (this.field_x != null &&
          this.field_E == var3) {
          this.startTrack(this.field_A, this.field_x, this.field_k, (byte) -81);
          this.advanceMidiEvents(param0);
          return;
        }
        while (true) {
          if (this.field_J != var3) {
            this.field_n = var2;
            this.field_s = var4;
            this.field_J = var3;
            if (null != this.field_x) {
              stackIn_22_0 = this.field_E;
              stackIn_22_1 = var3;
              if (stackIn_22_0 < stackIn_22_1) {
                this.field_J = this.field_E;
                this.field_n = -1;
                this.field_s = this.field_I.tickTime(this.field_J);
              }
            }
            return;
          }
          while (~var3 == ~this.field_I.field_a[var2]) {
            this.field_I.seekTrack(var2);
            var6 = this.field_I.readMessage(var2);
            if (var6 != 1) {
              if (0 != (128 & var6)) {
                this.handleMidiMessage(-106, var6);
              }
              this.field_I.readDelta(var2);
              this.field_I.saveTrackPosition(var2);
              continue;
            }
            this.field_I.markTrackDone();
            this.field_I.saveTrackPosition(var2);
            if (this.field_I.isDone()) {
              if (null != this.field_x) {
                this.playTrack(-73, this.field_A, this.field_x);
                this.advanceMidiEvents(param0);
                return;
              }
              if (this.field_A &&
                var3 != 0) {
                this.field_I.reset(var4);
              } else {
                this.resetPlaybackChannels(false, true);
                this.field_I.release();
                return;
              }
            }
            break;
          }
          var2 = this.field_I.nextTrack();
          var3 = this.field_I.field_a[var2];
          var4 = this.field_I.tickTime(var3);
        }
    }

    final synchronized void setChannelProgram(int param0, int param1, int param2) {
        if (param2 != -23780) {
          return;
        }
        this.setDefaultProgram(14731, param0, param1);
    }

    public MidiPcmStream() {
        this.field_y = new int[16];
        this.field_H = new int[16];
        this.field_l = new MusicPatchNode[16][128];
        this.field_p = new int[16];
        this.field_r = new int[16];
        this.field_M = new int[16];
        this.field_w = 1000000;
        this.field_G = new int[16];
        this.field_o = new int[16];
        this.field_t = new int[16];
        this.field_P = new int[16];
        this.field_D = new int[16];
        this.field_u = new MusicPatchNode[16][128];
        this.field_C = new int[16];
        this.field_B = 256;
        this.field_v = new int[16];
        this.field_F = new int[16];
        this.field_K = new int[16];
        this.field_N = new int[16];
        this.field_z = new int[16];
        this.field_I = new MidiFileReader();
        this.field_m = new MusicPatchPcmStream(this);
        this.field_Q = new IntrusiveNodeHashTable(128);
        this.setChannelGain(-1, 256, 0);
        this.resetPlaybackChannels(false, true);
    }

    static {
        field_L = "Return to game";
    }
}
