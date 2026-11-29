/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    static String field_a;
    private IntrusiveNodeHashTable field_e;
    static SoundCache field_c;
    private ResourceArchive field_h;
    static IndexedSprite[] field_g;
    static byte[] field_b;
    private ResourceArchive field_d;
    private IntrusiveNodeHashTable field_f;

    final static void resetAccountDialogState(byte param0) {
        AppletSessionSupport.field_a = false;
        MouseWheelInput.field_c = false;
        TooltipAndWidgetTheme.setPendingDialogAction(-1, 11649);
        PendingReflectionCheck.field_h = DequeWidgetContainer.field_D;
        TextHotspotBounds.field_q = DequeWidgetContainer.field_D;
        if (param0 == -107) {
          return;
        }
        field_g = (IndexedSprite[]) null;
    }

    private final PcmSample loadMusicSample(int param0, int param1, int[] param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        PcmSample stackIn_5_0 = null;
        Object stackIn_18_0 = null;
        PcmSample stackIn_20_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = (param1 >>> 12 | (4095 & param1) << 4) ^ param0;
          var5_int = var5_int | param1 << 16;
          if (param3 >= -88) {
            SoundCache.resetAccountDialogState((byte) -46);
          }
          var6 = (long)var5_int ^ 4294967296L;
          var8 = (PcmSample) (this.field_f.findByKey(true, var6));
          if (var8 != null) {
            stackIn_5_0 = var8;
            return stackIn_5_0;
          }
          if (param2 != null &&
            0 >= param2[0]) {
            return null;
          }
          var9 = (VorbisSample) (this.field_e.findByKey(true, var6));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_h, param1, param0);
            if (var9 == null) {
              return null;
            }
            this.field_e.put(var9, var6, -1);
          }
          var8Lifetime1 = var9.decodeToPcm(param2);
          if (var8Lifetime1 == null) {
            stackIn_18_0 = null;
            return (PcmSample) (stackIn_18_0);
          }
          var9.unlink(-16175);
          this.field_f.put(var8Lifetime1, var6, -1);
          stackIn_20_0 = var8Lifetime1;
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("cf.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void initializeLogoRasterization(boolean param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param0) {
            field_g = (IndexedSprite[]) null;
          }
          RasterProjectionViewport.syncViewportToRasterClip();
          RankingQuery.field_m = 11;
          LogoSpecularTable.field_b = new int[260];
          for (var1_int = 0; 256 > var1_int; var1_int++) {
            var2 = 15.0;
            LogoSpecularTable.field_b[var1_int] = (int)(Math.pow((double)((float)var1_int / 256.0f), var2) * 255.0);
          }
          var5 = 256;
          var1_intLifetime1 = var5;
          while (var5 < LogoSpecularTable.field_b.length) {
            LogoSpecularTable.field_b[var5] = 255;
            var5++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "cf.E(" + param0 + ')');
        }
    }

    private final PcmSample loadSoundEffect(int param0, int param1, int[] param2, int param3) {
        PcmSample discarded$1 = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        int[] var10 = null;
        PcmSample var11 = null;
        PcmSample stackIn_2_0 = null;
        Object stackIn_8_0 = null;
        PcmSample stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param3 ^ (param0 >>> 12 | (param0 & 536875007) << 4);
          var5_int = var5_int | param0 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_f.findByKey(true, var6));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param1 != -609592560) {
            var10 = (int[]) null;
            discarded$1 = this.loadSoundEffect(-34, -12, (int[]) null, 51);
          }
          if (param2 != null &&
            param2[0] <= 0) {
            stackIn_8_0 = null;
            return (PcmSample) (stackIn_8_0);
          }
          var9 = SynthesizedSoundEffect.load(this.field_d, param0, param3);
          if (var9 == null) {
            return null;
          }
          var11 = var9.toPcmSample();
          var8Lifetime1 = var11;
          this.field_f.put(var8Lifetime1, var6, -1);
          if (param2 != null) {
            param2[0] = param2[0] - var11.field_i.length;
          }
          stackIn_16_0 = var8Lifetime1;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_19_0 = var5;
          stackIn_19_1 = new StringBuilder().append("cf.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_c = null;
        field_g = null;
        if (param0 > -60) {
          field_b = (byte[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final PcmSample loadMusicSampleById(int param0, int param1, int[] param2) {
        RuntimeException var4 = null;
        int[] var5 = null;
        PcmSample stackIn_5_0 = null;
        PcmSample stackIn_8_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 256) {
            var5 = (int[]) null;
            this.loadSoundEffectById((int[]) null, -91, -63);
          }
          if (this.field_h.getGroupCapacity(param0 - 16288) == 1) {
            stackIn_5_0 = this.loadMusicSample(param1, 0, param2, -106);
            return stackIn_5_0;
          }
          if (this.field_h.getFileCapacity(param1, (byte) 127) != 1) {
            throw new RuntimeException();
          }
          stackIn_8_0 = this.loadMusicSample(0, param1, param2, -93);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("cf.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        this.field_e = new IntrusiveNodeHashTable(256);
        this.field_f = new IntrusiveNodeHashTable(256);
        try {
          this.field_h = param1;
          this.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "cf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final PcmSample loadSoundEffectById(int[] param0, int param1, int param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_3_0 = null;
        PcmSample stackIn_7_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_d.getGroupCapacity(-16032) == 1) {
            stackIn_3_0 = this.loadSoundEffect(0, -609592560, param0, param1);
            return stackIn_3_0;
          }
          if (this.field_d.getFileCapacity(param1, (byte) 127) != param2) {
            throw new RuntimeException();
          }
          stackIn_7_0 = this.loadSoundEffect(param1, -609592560, param0, 0);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("cf.G(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_a = "Confirm Password: ";
    }
}
