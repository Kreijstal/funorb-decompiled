/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    static int field_d;
    private IntrusiveNodeHashTable field_e;
    static LobbyRosterAndAchievementLabels field_g;
    static BitPacketBuffer field_f;
    private Archive field_h;
    private Archive field_b;
    static long field_a;
    private IntrusiveNodeHashTable field_c;

    final static String getUnsavedResultsDiscardPromptSuffix(boolean param0, int param1, boolean param2, boolean param3) {
        int var4;
        var4 = 0;
        if (param0) {
          var4 += 4;
        }
        if (param2) {
          var4 += 2;
        }
        if (param3) {
          var4++;
        }
        if (param1 == 1342181375) {
          return EmailLocalPartValidation.field_t[var4];
        }
        field_g = (LobbyRosterAndAchievementLabels) null;
        return EmailLocalPartValidation.field_t[var4];
    }

    final static void openLoginForGuestSession(int param0) {
        if (LobbyRosterAndAchievementLabels.field_c) {
          LabeledWidgetContainer.field_O = true;
          BufferedSocket.showLoginPanelForSession((byte) 52, true);
          int var1 = 39 % ((param0 - 88) / 32);
          PendingConnectionRequest.field_w = 0;
          return;
        }
        throw new IllegalStateException();
    }

    final static boolean readBitFlag(BitPacketBuffer param0, int param1) {
        RuntimeException var2 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -31980) {
            field_g = (LobbyRosterAndAchievementLabels) null;
          }
          stackIn_5_0 = (param0.readBits((byte) -109, 1) == 1);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("id.H(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final PcmSample loadSoundEffectById(boolean param0, int[] param1, int param2) {
        PcmSample discarded$1 = null;
        RuntimeException var4 = null;
        int[] var5 = null;
        PcmSample stackIn_3_0 = null;
        PcmSample stackIn_7_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_b.getGroupCapacity(-1) == 1) {
            stackIn_3_0 = this.loadSoundEffect(param1, 120, param2, 0);
            return stackIn_3_0;
          }
          if (1 == this.field_b.getFileCapacity(param2, (byte) -73)) {
            stackIn_7_0 = this.loadSoundEffect(param1, 124, 0, param2);
            return stackIn_7_0;
          }
          if (param0) {
            var5 = (int[]) null;
            discarded$1 = this.loadSoundEffect((int[]) null, 126, -12, -30);
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("id.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    final static int addScaledTriangle(int param0, short param1, short param2, Model param3, boolean param4, short param5) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int stackIn_2_0 = 0;
        byte stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = param3.field_p[param1] + param3.field_p[param5] >> 1;
          var7 = param3.field_D[param1] + param3.field_D[param5] >> 1;
          var8 = param3.field_i[param1] + param3.field_i[param5] >> 1;
          param2 = (short)param3.findOrAddVertex(var6_int + (param3.field_p[param2] - var6_int) * 64 / (-param0 + 64), var7 + 64 * (param3.field_D[param2] - var7) / (64 - param0), var8 + 64 * (-var8 + param3.field_i[param2]) / (64 - param0));
          param1 = (short)param3.findOrAddVertex(var6_int + (-var6_int + param3.field_p[param1]) * 64 / (-param0 + 64), var7 + 64 * (param3.field_D[param1] - var7) / (-param0 + 64), var8 + (-var8 + param3.field_i[param1]) * 64 / (-param0 + 64));
          if (param4) {
            stackIn_2_0 = -5;
            return stackIn_2_0;
          }
          param5 = (short)param3.findOrAddVertex(var6_int + 64 * (param3.field_p[param5] - var6_int) / (-param0 + 64), var7 + (-var7 + param3.field_D[param5]) * 64 / (-param0 + 64), var8 + 64 * (-var8 + param3.field_i[param5]) / (64 - param0));
          stackIn_4_0 = param3.addTextureTriangle(param2, param1, param5);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_7_0 = var6;
          stackIn_7_1 = new StringBuilder().append("id.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        if (param0 != 76) {
          field_g = (LobbyRosterAndAchievementLabels) null;
          field_g = null;
          return;
        }
        field_g = null;
    }

    final PcmSample loadMusicSampleById(int[] param0, int param1, int param2) {
        PcmSample discarded$1 = null;
        RuntimeException var4 = null;
        int[] var5 = null;
        PcmSample stackIn_3_0 = null;
        PcmSample stackIn_6_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_h.getGroupCapacity(-1) == 1) {
            stackIn_3_0 = this.loadMusicSample(param0, 0, -127, param2);
            return stackIn_3_0;
          }
          if (this.field_h.getFileCapacity(param2, (byte) -94) == 1) {
            stackIn_6_0 = this.loadMusicSample(param0, param2, -128, 0);
            return stackIn_6_0;
          }
          if (param1 != 64) {
            var5 = (int[]) null;
            discarded$1 = this.loadSoundEffect((int[]) null, -38, -61, 48);
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_12_0 = var4;
          stackIn_12_1 = new StringBuilder().append("id.B(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final PcmSample loadSoundEffect(int[] param0, int param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        PcmSample var10 = null;
        PcmSample stackIn_5_0 = null;
        Object stackIn_9_0 = null;
        PcmSample stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = (param3 >>> 12 | (param3 & 1342181375) << 4) ^ param2;
          var5_int = var5_int | param3 << 16;
          if (param1 <= 119) {
            this.field_e = (IntrusiveNodeHashTable) null;
          }
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_c.findByKey(var6, (byte) 64));
          if (var8 != null) {
            stackIn_5_0 = var8;
            return stackIn_5_0;
          }
          if (param0 != null &&
            param0[0] <= 0) {
            stackIn_9_0 = null;
            return (PcmSample) (stackIn_9_0);
          }
          var9 = SynthesizedSoundEffect.load(this.field_b, param3, param2);
          if (var9 == null) {
            return null;
          }
          var10 = var9.toPcmSample();
          var8Lifetime1 = var10;
          this.field_c.put(var8Lifetime1, var6, false);
          if (param0 != null) {
            param0[0] = param0[0] - var10.samples.length;
          }
          stackIn_17_0 = var8Lifetime1;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("id.J(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static FullscreenFocusCanvas createFullscreenFocusCanvas(int param0, int param1, byte param2, int param3, PlatformTaskDispatcher param4, int param5) {
        java.awt.Frame var6 = null;
        RuntimeException var6_ref = null;
        FullscreenFocusCanvas var7 = null;
        java.awt.Frame var8 = null;
        FullscreenFocusCanvas stackIn_2_0 = null;
        FullscreenFocusCanvas stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 94) {
            stackIn_2_0 = (FullscreenFocusCanvas) null;
            return stackIn_2_0;
          }
          var8 = ReflectionCheckRequest.enterFullscreenFrame(param5, param1, param0, param4, param3, 54);
          var6 = var8;
          if (var8 == null) {
            return null;
          }
          var7 = new FullscreenFocusCanvas();
          var7.field_c = var8;
          var7.field_c.add((java.awt.Component) ((Object) var7));
          var7.setBounds(0, 0, param3, param5);
          var7.addFocusListener(var7);
          var7.requestFocus();
          stackIn_7_0 = var7;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_10_0 = var6_ref;
          stackIn_10_1 = new StringBuilder().append("id.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param5).append(')').toString());
        }
    }

    private final PcmSample loadMusicSample(int[] param0, int param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        PcmSample stackIn_5_0 = null;
        Object stackIn_9_0 = null;
        PcmSample stackIn_20_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = (param1 >>> 12 | (-1879044097 & param1) << 4) ^ param3;
          var5_int = var5_int | param1 << 16;
          if (param2 > -125) {
            field_a = 53L;
          }
          var6 = 4294967296L ^ (long)var5_int;
          var8 = (PcmSample) (this.field_c.findByKey(var6, (byte) 64));
          if (var8 != null) {
            stackIn_5_0 = var8;
            return stackIn_5_0;
          }
          if (param0 != null &&
            param0[0] <= 0) {
            stackIn_9_0 = null;
            return (PcmSample) (stackIn_9_0);
          }
          var9 = (VorbisSample) (this.field_e.findByKey(var6, (byte) 64));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_h, param1, param3);
            if (var9 == null) {
              return null;
            }
            this.field_e.put(var9, var6, false);
          }
          var8Lifetime1 = var9.decodeToPcm(param0);
          if (var8Lifetime1 == null) {
            return null;
          }
          var9.unlink(2);
          this.field_c.put(var8Lifetime1, var6, false);
          stackIn_20_0 = var8Lifetime1;
          return stackIn_20_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("id.I(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    SoundCache(Archive param0, Archive param1) {
        this.field_e = new IntrusiveNodeHashTable(256);
        this.field_c = new IntrusiveNodeHashTable(256);
        try {
          this.field_b = param0;
          this.field_h = param1;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "id.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = new LobbyRosterAndAchievementLabels();
    }
}
