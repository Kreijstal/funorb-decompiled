/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    static int[] field_b;
    private IntrusiveNodeHashTable field_d;
    private ResourceArchive field_a;
    private ResourceArchive field_e;
    private IntrusiveNodeHashTable field_c;

    private final PcmSample loadSoundEffect(int[] param0, int param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SoundEffect var9 = null;
        int[] var10 = null;
        PcmSample var11 = null;
        PcmSample stackIn_4_0 = null;
        Object stackIn_8_0 = null;
        PcmSample stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param1 ^ (param3 << 4 & 65521 | param3 >>> 12);
          var5_int = var5_int | param3 << 16;
          if (param2 != 4164) {
            var10 = (int[]) null;
            this.loadMusicSampleById(-93, (int[]) null, true);
          }
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_c.findByKey(var6, (byte) 109));
          if (var8 != null) {
            stackIn_4_0 = var8;
            return stackIn_4_0;
          }
          if (param0 != null &&
            param0[0] <= 0) {
            stackIn_8_0 = null;
            return (PcmSample) (stackIn_8_0);
          }
          var9 = SoundEffect.load(this.field_a, param3, param1);
          if (var9 == null) {
            return null;
          }
          var11 = var9.toPcmSample();
          var8Lifetime1 = var11;
          this.field_c.put(var8Lifetime1, (byte) -126, var6);
          if (param0 != null) {
            param0[0] = param0[0] - var11.field_i.length;
          }
          stackIn_15_0 = var8Lifetime1;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("ja.D(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void pushRasterState(byte param0) {
        RasterState var1 = (RasterState) (PendingLookupQuery.field_k.removeLast(31334));
        if (var1 == null) {
          var1 = new RasterState();
        }
        var1.captureRasterState(SoftwareRasterizer.field_b, SoftwareRasterizer.field_e, 0, SoftwareRasterizer.field_a, SoftwareRasterizer.field_c, SoftwareRasterizer.field_f, SoftwareRasterizer.field_h, SoftwareRasterizer.field_g);
        if (param0 < -110) {
          PendingAchievementSubmission.field_m.addLast(103, var1);
          return;
        }
        SoundCache.shouldSendAccountPassword(112);
        PendingAchievementSubmission.field_m.addLast(103, var1);
    }

    final static boolean shouldSendAccountPassword(int param0) {
        if (param0 == -2116060060) {
          return !HuffmanCodec.field_c.hasValidationResult(12) ? true : false;
        }
        field_b = (int[]) null;
        return !HuffmanCodec.field_c.hasValidationResult(12) ? true : false;
    }

    final PcmSample loadSoundEffectById(int param0, int[] param1, int param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_6_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (1 == this.field_a.getGroupCapacity(param0 + 21)) {
            stackIn_2_0 = this.loadSoundEffect(param1, param2, 4164, 0);
            return stackIn_2_0;
          }
          if (this.field_a.getFileCapacity((byte) 119, param2) == 1) {
            stackIn_6_0 = this.loadSoundEffect(param1, 0, 4164, param2);
            return stackIn_6_0;
          }
          if (param0 != -1) {
            field_b = (int[]) null;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("ja.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(')').toString());
        }
    }

    private final PcmSample loadMusicSampleByName(byte param0, String param1, int[] param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_3_0 = null;
        PcmSample stackIn_6_0 = null;
        PcmSample stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_e.hasGroupName("", (byte) -127)) {
            stackIn_3_0 = this.loadMusicSampleByName("", param2, param0 + 7135, param1);
            return stackIn_3_0;
          }
          if (param0 == -92) {
            stackIn_8_0 = this.loadMusicSampleByName(param1, param2, 7043, "");
            return stackIn_8_0;
          }
          stackIn_6_0 = (PcmSample) null;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("ja.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 != -36) {
          SoundCache.shouldSendAccountPassword(-28);
        }
    }

    final PcmSample loadMusicSampleById(int param0, int[] param1, boolean param2) {
        PcmSample discarded$1 = null;
        RuntimeException var4 = null;
        int[] var5 = null;
        PcmSample stackIn_4_0 = null;
        PcmSample stackIn_8_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param2) {
            var5 = (int[]) null;
            discarded$1 = this.loadMusicSampleByName((byte) -35, (String) null, (int[]) null);
          }
          if (1 == this.field_e.getGroupCapacity(27)) {
            stackIn_4_0 = this.loadMusicSample(param0, 0, (byte) -6, param1);
            return stackIn_4_0;
          }
          if (this.field_e.getFileCapacity((byte) -95, param0) != 1) {
            throw new RuntimeException();
          }
          stackIn_8_0 = this.loadMusicSample(0, param0, (byte) -6, param1);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("ja.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(')').toString());
        }
    }

    private final PcmSample loadMusicSampleByName(String param0, int[] param1, int param2, String param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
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
          if (param2 != 7043) {
            this.field_e = (ResourceArchive) null;
          }
          var5_int = this.field_e.getGroupIdByName(param0, (byte) -89);
          if (var5_int < 0) {
            return null;
          }
          var6 = this.field_e.getFileIdByName(param3, param2 - 35007, var5_int);
          if (var6 < 0) {
            return null;
          }
          stackIn_9_0 = this.loadMusicSample(var6, var5_int, (byte) -6, param1);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("ja.C(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    private final PcmSample loadMusicSample(int param0, int param1, byte param2, int[] param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_15_0 = null;
        PcmSample stackIn_20_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = ((-268431361 & param1) << 4 | param1 >>> 12) ^ param0;
          var5_int = var5_int | param1 << 16;
          var6 = 4294967296L ^ (long)var5_int;
          var8 = (PcmSample) (this.field_c.findByKey(var6, (byte) 118));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param3 != null &&
            param3[0] <= 0) {
            return null;
          }
          var9 = (VorbisSample) (this.field_d.findByKey(var6, (byte) 122));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_e, param1, param0);
            if (var9 == null) {
              return null;
            }
            this.field_d.put(var9, (byte) -102, var6);
          }
          var8Lifetime1 = var9.decodeToPcm(param3);
          if (param2 != -6) {
            stackIn_15_0 = (PcmSample) null;
            return stackIn_15_0;
          }
          if (var8Lifetime1 == null) {
            return null;
          }
          var9.unlink((byte) -125);
          this.field_c.put(var8Lifetime1, (byte) -57, var6);
          stackIn_20_0 = var8Lifetime1;
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("ja.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    final PcmSample getMusicSampleByName(byte param0, String param1) {
        RuntimeException var3 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -80) {
            stackIn_4_0 = this.loadMusicSampleByName((byte) -92, param1, (int[]) null);
            return stackIn_4_0;
          }
          stackIn_2_0 = (PcmSample) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ja.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        this.field_d = new IntrusiveNodeHashTable(256);
        this.field_c = new IntrusiveNodeHashTable(256);
        try {
          this.field_a = param0;
          this.field_e = param1;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "ja.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new int[]{100, 2, 1, 6, 3, 4, 5, 7, 8, 9, 10, 11, 12, 13, 4, 5, 20};
    }
}
