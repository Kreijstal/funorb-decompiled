/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    static int[] field_c;
    private IntrusiveNodeHashTable field_f;
    static PlatformTaskDispatcher field_a;
    private ResourceArchive field_d;
    private ResourceArchive field_e;
    private IntrusiveNodeHashTable field_g;
    static int[][][] field_b;

    final static void playGameSoundEffect(int param0, int param1) {
        PcmSample var2 = null;
        int var3 = 0;
        PcmSample var2Lifetime1;
        int var3Lifetime1;
        if (0 > param1) {
          return;
        }
        if (param1 >= 13) {
          return;
        }
        if (param0 == 12604) {
          var2 = LevelSelectionAndSoundState.field_h[param1];
          var3 = MusicPatchEnvelope.field_g[param1];
          ClientTimingAndPlayback.playSoundEffectAtRate(param0 - 12732, var2, var3);
          return;
        }
        field_c = (int[]) null;
        var2Lifetime1 = LevelSelectionAndSoundState.field_h[param1];
        var3Lifetime1 = MusicPatchEnvelope.field_g[param1];
        ClientTimingAndPlayback.playSoundEffectAtRate(param0 - 12732, var2Lifetime1, var3Lifetime1);
    }

    public static void clearStaticReferences(int param0) {
        field_b = (int[][][]) null;
        field_a = null;
        if (param0 != -26193) {
          SoundCache.requireDefaultTimingValue((byte) 11, 88);
          field_c = null;
          return;
        }
        field_c = null;
    }

    private final PcmSample loadSoundEffect(int param0, int[] param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        int[] var10 = null;
        PcmSample var11 = null;
        PcmSample stackIn_5_0 = null;
        Object stackIn_9_0 = null;
        PcmSample stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          if (param0 != 0) {
            var10 = (int[]) null;
            this.loadMusicSampleById(74, -112, (int[]) null);
          }
          var5_int = (param3 << 4 & 65533 | param3 >>> 12) ^ param2;
          var5_int = var5_int | param3 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_g.findByKey((byte) 97, var6));
          if (var8 != null) {
            stackIn_5_0 = var8;
            return stackIn_5_0;
          }
          if (param1 != null &&
            0 >= param1[0]) {
            stackIn_9_0 = null;
            return (PcmSample) (stackIn_9_0);
          }
          var9 = SynthesizedSoundEffect.load(this.field_d, param3, param2);
          if (var9 == null) {
            return null;
          }
          var11 = var9.toPcmSample();
          var8Lifetime1 = var11;
          this.field_g.put(106, var8Lifetime1, var6);
          if (param1 != null) {
            param1[0] = param1[0] - var11.field_k.length;
          }
          stackIn_16_0 = var8Lifetime1;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_19_0 = var5;
          stackIn_19_1 = new StringBuilder().append("u.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final PcmSample loadMusicSampleById(int param0, int param1, int[] param2) {
        RuntimeException var4 = null;
        int[] var5 = null;
        PcmSample stackIn_4_0 = null;
        PcmSample stackIn_7_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 85) {
            var5 = (int[]) null;
            this.loadSoundEffectById(108, (int[]) null, -71);
          }
          if (this.field_e.getGroupCapacity((byte) 52) == 1) {
            stackIn_4_0 = this.loadMusicSample((byte) 113, param2, param1, 0);
            return stackIn_4_0;
          }
          if (this.field_e.getFileCapacity(param1, -89) != 1) {
            throw new RuntimeException();
          }
          stackIn_7_0 = this.loadMusicSample((byte) 119, param2, 0, param1);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("u.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final PcmSample loadSoundEffectById(int param0, int[] param1, int param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_3_0 = null;
        PcmSample stackIn_8_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_d.getGroupCapacity((byte) 52) == 1) {
            stackIn_3_0 = this.loadSoundEffect(0, param1, param2, 0);
            return stackIn_3_0;
          }
          if (param0 != -1) {
            SoundCache.playGameSoundEffect(-35, -112);
          }
          if (this.field_d.getFileCapacity(param2, -77) != 1) {
            throw new RuntimeException();
          }
          stackIn_8_0 = this.loadSoundEffect(0, param1, 0, param2);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("u.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void splitSpriteIntoVerticalPanels(boolean param0, ResourceArchive param1) {
        Sprite var2 = new Sprite(param1.getFileByName(-2, "", "final_frame.jpg"), (java.awt.Component) ((Object) LabeledWidgetContainer.field_P));
        int var3 = var2.storedWidth;
        int var4 = var2.storedHeight;
        BufferedSocket.pushRasterState((byte) 66);
        AchievementAndSavedProgressSupport.field_a = new Sprite(var3, 3 * var4 / 4);
        AchievementAndSavedProgressSupport.field_a.bindAsRenderTarget();
        var2.drawOpaque(0, 0);
        WhirlpoolHasher.field_o = new Sprite(var3, var4 - AchievementAndSavedProgressSupport.field_a.storedHeight);
        WhirlpoolHasher.field_o.bindAsRenderTarget();
        var2.drawOpaque(0, -AchievementAndSavedProgressSupport.field_a.storedHeight);
        if (!param0) {
          return;
        }
        try {
          WhirlpoolHasher.field_o.offsetY = AchievementAndSavedProgressSupport.field_a.storedHeight;
          RasterStateAndInterfaceResources.popRasterState((byte) -9);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "u.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void openExternalUrl(java.applet.Applet param0, boolean param1, int param2, String param3) {
        try {
          java.net.MalformedURLException var4 = null;
          RuntimeException var4_ref = null;
          RuntimeException stackIn_11_0 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          StringBuilder stackIn_14_1 = null;
          String stackIn_15_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (PlatformTaskDispatcher.field_a.startsWith("win") &&
              ClientTimingAndPlayback.openHttpUrlOnWindows(param3, true)) {
              return;
            }
            if (param2 >= -56) {
              field_b = (int[][][]) null;
            }
            try {
              param0.getAppletContext().showDocument(new java.net.URL(param3), "_blank");
              return;
            } catch (java.net.MalformedURLException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = (java.net.MalformedURLException) (Object) decompiledCaughtException;
              WhirlpoolHasher.reportClientError("MGR1: " + param3, (Throwable) null, (byte) -90);
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_11_0 = var4_ref;
            stackIn_11_1 = new StringBuilder().append("u.B(");
            if (param0 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_15_2 = "null";
            } else {
              stackIn_15_2 = "{...}";
            }
            throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        this.field_f = new IntrusiveNodeHashTable(256);
        this.field_g = new IntrusiveNodeHashTable(256);
        try {
          this.field_d = param0;
          this.field_e = param1;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "u.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final PcmSample loadMusicSample(byte param0, int[] param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_5_0 = null;
        Object stackIn_9_0 = null;
        Object stackIn_14_0 = null;
        Object stackIn_18_0 = null;
        PcmSample stackIn_20_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param2 ^ (param3 >>> 12 | (param3 & -268431361) << 4);
          if (param0 <= 109) {
            stackIn_2_0 = (PcmSample) null;
            return stackIn_2_0;
          }
          var5_int = var5_int | param3 << 16;
          var6 = 4294967296L ^ (long)var5_int;
          var8 = (PcmSample) (this.field_g.findByKey((byte) 89, var6));
          if (var8 != null) {
            stackIn_5_0 = var8;
            return stackIn_5_0;
          }
          if (param1 != null &&
            0 >= param1[0]) {
            stackIn_9_0 = null;
            return (PcmSample) (stackIn_9_0);
          }
          var9 = (VorbisSample) (this.field_f.findByKey((byte) 100, var6));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_e, param3, param2);
            if (var9 == null) {
              stackIn_14_0 = null;
              return (PcmSample) (stackIn_14_0);
            }
            this.field_f.put(-101, var9, var6);
          }
          var8Lifetime1 = var9.decodeToPcm(param1);
          if (var8Lifetime1 == null) {
            stackIn_18_0 = null;
            return (PcmSample) (stackIn_18_0);
          }
          var9.unlink(true);
          this.field_g.put(-98, var8Lifetime1, var6);
          stackIn_20_0 = var8Lifetime1;
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("u.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void requireDefaultTimingValue(byte param0, int param1) {
        if (50 != param1) {
          throw new IllegalArgumentException();
        }
        int var2 = -73 / ((10 - param0) / 41);
    }

    static {
        field_c = new int[]{0, 200, 450};
        field_b = new int[][][]{new int[][]{new int[]{-1, -1, -1, 6, -1, -1}, new int[]{-1}, new int[]{-1}, new int[]{-1, -1, -1, 6, -1, -1}, new int[]{-1}, new int[]{-1}, new int[]{-1}}, new int[][]{new int[]{-1, -1, -1, 6, -1, -1}, new int[]{-1, -1, 6, -1, -1}, new int[]{-1, 6, -1, -1}, new int[]{-1}, new int[]{-1}, new int[]{-1, -1, -1, -1, -1, 6, -1}, new int[]{-1}}, new int[][]{new int[]{-1, -1, -1, -1, 6, -1}, new int[]{-1}, new int[]{-1}, new int[]{-1}, new int[]{-1, -1, -1, -1, -1, -1, 6}, new int[]{-1}, new int[]{-1, -1, -1, -1, -1, 6}}};
    }
}
