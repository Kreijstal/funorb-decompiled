/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    static int[] field_d;
    private ResourceArchive field_f;
    static String[] achievementDescriptions;
    private ResourceArchive field_c;
    private IntrusiveNodeHashTable field_a;
    private IntrusiveNodeHashTable field_e;

    private final PcmSample loadMusicSample(int param0, int param1, int[] param2, int param3) {
        PcmSample stackIn_3_0 = null;
        Object stackIn_7_0 = null;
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
          var5_int = (param1 << 4 & 65529 | param1 >>> 12) ^ param0;
          var5_int = var5_int | param1 << 16;
          var6 = (long)var5_int ^ 4294967296L;
          var8 = (PcmSample) (this.field_e.findByKey(var6, 0));
          if (var8 != null) {
            stackIn_3_0 = var8;
            return stackIn_3_0;
          }
          if (param2 != null &&
            param2[0] <= 0) {
            stackIn_7_0 = null;
            return (PcmSample) (stackIn_7_0);
          }
          var9 = (VorbisSample) (this.field_a.findByKey(var6, param3 - 79289964));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_f, param1, param0);
            if (var9 == null) {
              return null;
            }
            this.field_a.put(var6, (byte) -100, var9);
          }
          var8Lifetime1 = var9.decodeToPcm(param2);
          if (var8Lifetime1 == null) {
            return null;
          }
          if (param3 != 79289964) {
            achievementDescriptions = (String[]) null;
          }
          var9.unlink(5);
          this.field_e.put(var6, (byte) 74, var8Lifetime1);
          stackIn_19_0 = var8Lifetime1;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("bl.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void openBlankAccountLogin(int param0) {
        if (param0 != 858) {
          return;
        }
        SocketConnector.openAccountLoginPanel("", param0 ^ 815, (String) null);
    }

    final PcmSample loadMusicSampleById(int param0, int param1, int[] param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_5_0 = null;
        PcmSample stackIn_8_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (1 == this.field_f.getGroupCapacity(117)) {
            stackIn_2_0 = this.loadMusicSample(param1, 0, param2, 79289964);
            return stackIn_2_0;
          }
          if (param0 != 1673501264) {
            stackIn_5_0 = (PcmSample) null;
            return stackIn_5_0;
          }
          if (this.field_f.getFileCapacity(param1, (byte) 121) != 1) {
            throw new RuntimeException();
          }
          stackIn_8_0 = this.loadMusicSample(0, param1, param2, 79289964);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("bl.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final PcmSample loadSoundEffectById(int[] param0, int param1, byte param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_5_0 = null;
        PcmSample stackIn_9_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 17) {
            stackIn_2_0 = (PcmSample) null;
            return stackIn_2_0;
          }
          if (this.field_c.getGroupCapacity(param2 ^ 112) == 1) {
            stackIn_5_0 = this.loadSoundEffect(-94, param1, param0, 0);
            return stackIn_5_0;
          }
          if (this.field_c.getFileCapacity(param1, (byte) 101) != 1) {
            throw new RuntimeException();
          }
          stackIn_9_0 = this.loadSoundEffect(-48, 0, param0, param1);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("bl.B(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void resendQueuedServiceRequests(boolean param0, int param1) {
        RuntimeException var2 = null;
        int var3 = 0;
        QueuedServiceRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = Transmogrify.field_A ? 1 : 0;
        try {
          var4 = (QueuedServiceRequest) (ArchiveAndClientRequestSupport.field_e.beginForward((byte) -95));
          while (var4 != null) {
            BufferedSocket.writeQueuedServiceRequest((byte) 83, var4, param1);
            var4 = (QueuedServiceRequest) (ArchiveAndClientRequestSupport.field_e.nextForward(true));
          }
          if (!param0) {
            return;
          }
          field_d = (int[]) null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "bl.A(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 81) {
          return;
        }
        field_d = null;
        achievementDescriptions = null;
    }

    private final PcmSample loadSoundEffect(int param0, int param1, int[] param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        int var10 = 0;
        PcmSample var11 = null;
        PcmSample stackIn_2_0 = null;
        Object stackIn_9_0 = null;
        PcmSample stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param1 ^ (65533 & param3 << 4 | param3 >>> 12);
          var5_int = var5_int | param3 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_e.findByKey(var6, 0));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param2 != null &&
            param2[0] <= 0) {
            return null;
          }
          var9 = SynthesizedSoundEffect.load(this.field_c, param3, param1);
          if (var9 == null) {
            stackIn_9_0 = null;
            return (PcmSample) (stackIn_9_0);
          }
          var10 = -92 / ((48 - param0) / 34);
          var11 = var9.toPcmSample();
          var8Lifetime1 = var11;
          this.field_e.put(var6, (byte) 75, var8Lifetime1);
          if (param2 != null) {
            param2[0] = param2[0] - var11.field_l.length;
          }
          stackIn_14_0 = var8Lifetime1;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_17_0 = var5;
          stackIn_17_1 = new StringBuilder().append("bl.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        this.field_a = new IntrusiveNodeHashTable(256);
        this.field_e = new IntrusiveNodeHashTable(256);
        try {
          this.field_f = param1;
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "bl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = new int[8192];
        achievementDescriptions = new String[]{"Score 600+ points", "Score 1,000+ points", "Submit a 6+ letter word that uses exactly the same tiles as the previous word", "Submit a 9+ letter word that uses exactly the same tiles as the previous word", "Submit a word where every tile has already been used at least twice", "Submit a word where every tile has already been used at least three times", "Reuse any one consonant tile in every word", "Reuse any two consonant tiles in every word", "Submit a word of 10+ letters", "Submit a 12-letter word", "Extend a 4+ letter word by using every one of its tiles plus 3 new ones", "Submit a 100-point word", "Get a time bonus of 100+ points", "Get a time bonus of 150+ points", "Score 600+ points, including a time bonus of 100+", "Spell 'pumpkin', 'mummy', 'skeleton' or 'vampire'!"};
    }
}
