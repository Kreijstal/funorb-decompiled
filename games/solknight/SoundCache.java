/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    static FullscreenAndScoreMenuState field_f;
    private IntrusiveNodeHashTable field_j;
    private Archive field_a;
    private Archive field_c;
    static Archive field_e;
    static boolean field_g;
    private IntrusiveNodeHashTable field_i;
    static String field_h;
    static int field_d;
    static int field_b;

    private final PcmSample loadSoundEffect(int[] param0, int param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        PcmSample var10 = null;
        PcmSample stackIn_2_0 = null;
        Object stackIn_6_0 = null;
        PcmSample stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param3 ^ (param2 >>> 12 | 65533 & param2 << 4);
          var5_int = var5_int | param2 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_i.findByKey(true, var6));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param0 != null &&
            param0[0] <= 0) {
            stackIn_6_0 = null;
            return (PcmSample) (stackIn_6_0);
          }
          if (param1 != 1264444880) {
            this.field_c = (Archive) null;
          }
          var9 = SynthesizedSoundEffect.load(this.field_a, param2, param3);
          if (var9 == null) {
            return null;
          }
          var10 = var9.toPcmSample();
          var8Lifetime1 = var10;
          this.field_i.put((byte) 76, var8Lifetime1, var6);
          if (param0 != null) {
            param0[0] = param0[0] - var10.field_i.length;
          }
          stackIn_15_0 = var8Lifetime1;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("me.C(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_h = null;
        if (param0 != 56) {
          return;
        }
        field_e = null;
        field_f = null;
    }

    final PcmSample loadMusicSampleById(int[] param0, int param1, int param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_6_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (~this.field_c.getGroupCapacity((byte) 89) == param1) {
            stackIn_2_0 = this.loadMusicSample(0, param2, param0, (byte) -77);
            return stackIn_2_0;
          }
          if (this.field_c.getFileCapacity(126, param2) != 1) {
            throw new RuntimeException();
          }
          stackIn_6_0 = this.loadMusicSample(param2, 0, param0, (byte) -107);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("me.A(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final PcmSample loadMusicSample(int param0, int param1, int[] param2, byte param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        PcmSample stackIn_2_0 = null;
        Object stackIn_6_0 = null;
        PcmSample stackIn_17_0 = null;
        PcmSample stackIn_19_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param1 ^ (65524 & param0 << 4 | param0 >>> 12);
          var5_int = var5_int | param0 << 16;
          var6 = (long)var5_int ^ 4294967296L;
          var8 = (PcmSample) (this.field_i.findByKey(true, var6));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param2 != null &&
            param2[0] <= 0) {
            stackIn_6_0 = null;
            return (PcmSample) (stackIn_6_0);
          }
          var9 = (VorbisSample) (this.field_j.findByKey(true, var6));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_c, param0, param1);
            if (var9 == null) {
              return null;
            }
            this.field_j.put((byte) 113, var9, var6);
          }
          var8Lifetime1 = var9.decodeToPcm(param2);
          if (var8Lifetime1 == null) {
            return null;
          }
          var9.unlink(10);
          if (param3 > -52) {
            stackIn_17_0 = (PcmSample) null;
            return stackIn_17_0;
          }
          this.field_i.put((byte) 40, var8Lifetime1, var6);
          stackIn_19_0 = var8Lifetime1;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("me.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void unlockScoreMilestoneAchievements(boolean param0) {
        if (ResultsAndAccountStatusState.field_e >= 10000) {
          RichTextLayout.recordAchievementUnlock(255, (byte) 89, 0);
        }
        if (param0) {
          field_g = true;
        }
        if (ResultsAndAccountStatusState.field_e >= 20000) {
          RichTextLayout.recordAchievementUnlock(254, (byte) 89, 1);
        }
        if (ResultsAndAccountStatusState.field_e >= 30000) {
          RichTextLayout.recordAchievementUnlock(253, (byte) 89, 2);
        }
        if (ResultsAndAccountStatusState.field_e >= 40000) {
          RichTextLayout.recordAchievementUnlock(252, (byte) 89, 3);
        }
        if (50000 <= ResultsAndAccountStatusState.field_e) {
          RichTextLayout.recordAchievementUnlock(251, (byte) 89, 4);
        }
    }

    final PcmSample loadSoundEffectById(int param0, int param1, int[] param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_5_0 = null;
        PcmSample stackIn_8_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            field_b = 6;
          }
          if (1 == this.field_a.getGroupCapacity((byte) 105)) {
            stackIn_5_0 = this.loadSoundEffect(param2, 1264444880, 0, param1);
            return stackIn_5_0;
          }
          if (this.field_a.getFileCapacity(12, param1) != 1) {
            throw new RuntimeException();
          }
          stackIn_8_0 = this.loadSoundEffect(param2, 1264444880, param1, 0);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("me.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    SoundCache(Archive param0, Archive param1) {
        this.field_j = new IntrusiveNodeHashTable(256);
        this.field_i = new IntrusiveNodeHashTable(256);
        try {
          this.field_c = param1;
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "me.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_f = new FullscreenAndScoreMenuState(9, 0, 4, 1);
    }
}
