/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    private ResourceArchive field_h;
    static int field_b;
    static int field_a;
    private ResourceArchive field_c;
    static int field_d;
    private IntrusiveNodeHashTable field_g;
    static String[] field_e;
    private IntrusiveNodeHashTable field_f;

    final PcmSample getSoundEffectByGroup(int param0, int param1, int param2) {
        if (param0 == -18480) {
          return this.loadSoundEffect((byte) -108, param2, (int[]) null, param1);
        }
        this.field_f = (IntrusiveNodeHashTable) null;
        return this.loadSoundEffect((byte) -108, param2, (int[]) null, param1);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > -58) {
          return;
        }
        field_e = null;
    }

    private final PcmSample loadSoundEffectByName(int param0, int[] param1, String param2) {
        PcmSample discarded$1 = null;
        RuntimeException var4 = null;
        String var5 = null;
        PcmSample stackIn_3_0 = null;
        PcmSample stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_c.hasGroupName("", (byte) 8)) {
            stackIn_3_0 = this.loadSoundEffectByName(1620678500, "", param1, param2);
            return stackIn_3_0;
          }
          if (param0 != 24002) {
            var5 = (String) null;
            discarded$1 = this.loadSoundEffectByName(-78, (int[]) null, (String) null);
          }
          stackIn_7_0 = this.loadSoundEffectByName(1620678500, param2, param1, "");
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("ud.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final PcmSample loadSoundEffect(byte param0, int param1, int[] param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        int var10 = 0;
        PcmSample var11 = null;
        PcmSample stackIn_3_0 = null;
        Object stackIn_10_0 = null;
        PcmSample stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = (param3 >>> 12 | param3 << 4 & 65528) ^ param1;
          var5_int = var5_int | param3 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_f.findByKey((byte) 125, var6));
          if (var8 != null) {
            stackIn_3_0 = var8;
            return stackIn_3_0;
          }
          if (param2 != null &&
            0 >= param2[0]) {
            return null;
          }
          var9 = SynthesizedSoundEffect.load(this.field_c, param3, param1);
          if (var9 == null) {
            stackIn_10_0 = null;
            return (PcmSample) (stackIn_10_0);
          }
          var11 = var9.toPcmSample();
          var8Lifetime1 = var11;
          this.field_f.put(var8Lifetime1, var6, (byte) -36);
          if (param2 != null) {
            param2[0] = param2[0] - var11.field_j.length;
          }
          var10 = 23 % ((-33 - param0) / 40);
          stackIn_14_0 = var8Lifetime1;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_17_0 = var5;
          stackIn_17_1 = new StringBuilder().append("ud.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    final PcmSample getSoundEffectByName(String param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        PcmSample stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 127 / ((param1 - 41) / 53);
          stackIn_1_0 = this.loadSoundEffectByName(24002, (int[]) null, param0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("ud.A(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    final PcmSample getMusicSampleByGroup(int param0, int param1, boolean param2) {
        if (param2) {
          return this.loadMusicSample((int[]) null, 34, param0, param1);
        }
        this.getMusicSampleByGroup(-109, -44, false);
        return this.loadMusicSample((int[]) null, 34, param0, param1);
    }

    final static void showLoginWithRegistrationCredentials(int param0) {
        PcmOutputWorker.showLoginDialogWithCredentials(true, -125, ClientRasterAndVectorSupport.field_c, LevelArchiveAndAudioSupport.field_b);
        RegistrationAgreementPane.field_F = true;
        if (param0 < 42) {
          field_a = 104;
        }
    }

    private final PcmSample loadMusicSample(int[] param0, int param1, int param2, int param3) {
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_19_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = (param3 << 4 & 65526 | param3 >>> 12) ^ param2;
          var5_int = var5_int | param3 << 16;
          var6 = 4294967296L ^ (long)var5_int;
          var8 = (PcmSample) (this.field_f.findByKey((byte) 114, var6));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param0 != null &&
            0 >= param0[0]) {
            return null;
          }
          if (param1 <= 7) {
            this.field_c = (ResourceArchive) null;
          }
          var9 = (VorbisSample) (this.field_g.findByKey((byte) 127, var6));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_h, param3, param2);
            if (var9 == null) {
              return null;
            }
            this.field_g.put(var9, var6, (byte) -36);
          }
          var8Lifetime1 = var9.decodeToPcm(param0);
          if (var8Lifetime1 == null) {
            return null;
          }
          var9.unlink(-19822);
          this.field_f.put(var8Lifetime1, var6, (byte) -36);
          stackIn_19_0 = var8Lifetime1;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("ud.H(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final PcmSample loadSoundEffectByName(int param0, String param1, int[] param2, String param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        Object stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        PcmSample stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = this.field_c.getGroupIdByName(param1, (byte) -105);
          if (var5_int < 0) {
            stackIn_2_0 = null;
            return (PcmSample) (stackIn_2_0);
          }
          var6 = this.field_c.getFileIdByName(param3, var5_int, -28459);
          if (var6 < 0) {
            stackIn_5_0 = null;
            return (PcmSample) (stackIn_5_0);
          }
          if (param0 != 1620678500) {
            this.field_f = (IntrusiveNodeHashTable) null;
          }
          stackIn_9_0 = this.loadSoundEffect((byte) 13, var6, param2, var5_int);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("ud.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        this.field_g = new IntrusiveNodeHashTable(256);
        this.field_f = new IntrusiveNodeHashTable(256);
        try {
          this.field_h = param1;
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ud.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = 500;
    }
}
