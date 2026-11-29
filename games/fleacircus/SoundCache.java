/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    private ResourceArchive field_b;
    static RgbSprite[] field_h;
    private ResourceArchive field_d;
    static String[] field_g;
    static int field_c;
    private IntrusiveNodeHashTable field_e;
    static int[] field_a;
    private IntrusiveNodeHashTable field_f;

    final PcmSample loadMusicSampleById(int param0, boolean param1, int[] param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_3_0 = null;
        PcmSample stackIn_9_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_b.getGroupCapacity((byte) -111) == 1) {
            stackIn_3_0 = this.loadMusicSample(0, param0, (byte) 85, param2);
            return stackIn_3_0;
          }
          if (!param1) {
            field_c = 28;
          }
          if (this.field_b.getFileCapacity(param0, (byte) -105) != 1) {
            throw new RuntimeException();
          }
          stackIn_9_0 = this.loadMusicSample(param0, 0, (byte) 79, param2);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("ng.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final PcmSample loadSoundEffect(int param0, int param1, int[] param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        PcmSample var10 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_6_0 = null;
        PcmSample stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          if (param3 <= 7) {
            stackIn_2_0 = (PcmSample) null;
            return stackIn_2_0;
          }
          var5_int = (param1 >>> 12 | (-1879044097 & param1) << 4) ^ param0;
          var5_int = var5_int | param1 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_f.findByKey(var6, -1110));
          if (var8 != null) {
            stackIn_6_0 = var8;
            return stackIn_6_0;
          }
          if (param2 != null &&
            param2[0] <= 0) {
            return null;
          }
          var9 = SynthesizedSoundEffect.load(this.field_d, param1, param0);
          if (var9 == null) {
            return null;
          }
          var10 = var9.toPcmSample();
          var8Lifetime1 = var10;
          this.field_f.put(var8Lifetime1, true, var6);
          if (param2 != null) {
            param2[0] = param2[0] - var10.field_l.length;
          }
          stackIn_17_0 = var8Lifetime1;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("ng.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean matchesLocalDisplayName(String param0, byte param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 7) {
            return false;
          }
          var3 = (CharSequence) ((Object) param0);
          stackIn_4_0 = LocalPlayerNameState.field_a.equals(AppletCookieSupport.normalizeAccountName(98, var3));
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ng.D(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final PcmSample loadSoundEffectById(int[] param0, int param1, int param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_3_0 = null;
        PcmSample stackIn_6_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_d.getGroupCapacity((byte) 60) == 1) {
            stackIn_3_0 = this.loadSoundEffect(param1, 0, param0, 95);
            return stackIn_3_0;
          }
          if (1 == this.field_d.getFileCapacity(param1, (byte) -116)) {
            stackIn_6_0 = this.loadSoundEffect(0, param1, param0, param2 ^ 29055);
            return stackIn_6_0;
          }
          if (param2 != 29037) {
            SoundCache.clearStaticReferences(-126);
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("ng.E(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_h = null;
        field_a = null;
        field_g = null;
        if (param0 != 0) {
          SoundCache.clearStaticReferences(110);
        }
    }

    private final PcmSample loadMusicSample(int param0, int param1, byte param2, int[] param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        PcmSample stackIn_2_0 = null;
        Object stackIn_17_0 = null;
        PcmSample stackIn_19_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = ((-1879044097 & param0) << 4 | param0 >>> 12) ^ param1;
          var5_int = var5_int | param0 << 16;
          var6 = (long)var5_int ^ 4294967296L;
          var8 = (PcmSample) (this.field_f.findByKey(var6, -1110));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param3 != null &&
            param3[0] <= 0) {
            return null;
          }
          if (param2 < 59) {
            field_c = 19;
          }
          var9 = (VorbisSample) (this.field_e.findByKey(var6, -1110));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_b, param0, param1);
            if (var9 == null) {
              return null;
            }
            this.field_e.put(var9, true, var6);
          }
          var8Lifetime1 = var9.decodeToPcm(param3);
          if (var8Lifetime1 == null) {
            stackIn_17_0 = null;
            return (PcmSample) (stackIn_17_0);
          }
          var9.unlink(-1);
          this.field_f.put(var8Lifetime1, true, var6);
          stackIn_19_0 = var8Lifetime1;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("ng.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        this.field_e = new IntrusiveNodeHashTable(256);
        this.field_f = new IntrusiveNodeHashTable(256);
        try {
          this.field_d = param0;
          this.field_b = param1;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ng.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = new String[]{"£3.20", "€4.25", "US$ 5.00", "Can$ 4.95", "Aus$ 6.50", "Krn 29.95", "", "Rp 160", "Rng 17.95", "NZ$ 7.95", "SG$ 6.95", "Krn 44.95", "R$ 7,00"};
        field_a = new int[4];
    }
}
