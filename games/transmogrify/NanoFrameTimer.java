/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NanoFrameTimer extends FrameTimer {
    private long field_d;
    private long field_f;
    private long field_l;
    private long[] field_n;
    private int field_j;
    private int field_m;
    static IntrusiveDeque field_o;
    static String[] field_k;
    static IndexedSprite[] field_h;
    static int[] field_g;
    static String field_e;
    static NineSliceSpriteRenderer field_i;
    static int field_p;

    private final long sampleElapsedNanos(int param0) {
        int var8 = 0;
        int var9 = Transmogrify.field_A ? 1 : 0;
        long var2 = System.nanoTime();
        if (param0 <= 97) {
          this.field_n = (long[]) null;
        }
        long var4 = var2 - this.field_l;
        this.field_l = var2;
        if (var4 > -5000000000L &&
          var4 < 5000000000L) {
          this.field_n[this.field_m] = var4;
          this.field_m = (this.field_m + 1) % 10;
          if (this.field_j < 1) {
            this.field_j = this.field_j + 1;
          }
        }
        long var6 = 0L;
        for (var8 = 1; var8 <= this.field_j; var8++) {
          var6 = var6 + this.field_n[(10 + (this.field_m - var8)) % 10];
        }
        return var6 / (long)this.field_j;
    }

    final static void processModalInputAndFocus(int param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = Transmogrify.field_A ? 1 : 0;
        try {
          if (AccountNameSuggestionText.hasOpenOverlayDialog(-12863)) {
            PendingAchievementProgressRequest.field_k.processPointerInput(AccountNameValidationResult.field_f, SliderRenderer.field_a, true, 4);
            PendingAchievementProgressRequest.field_k.advanceDialogs(param0 ^ param0);
            while (NamedSpriteLoader.pollKeyEvent(param0 ^ -121)) {
              PendingAchievementProgressRequest.field_k.processKeyInput(-81, GameSessionSummary.field_n, ClientExceptionFactory.field_d);
            }
            return;
          }
          if (null != StartupLogoCompositor.field_c &&
            StartupLogoCompositor.field_c.field_c) {
            GzipDecompressor.restoreWindowedDisplay(param0 + 3);
            PendingAchievementProgressRequest.field_k.showDialog((UiWidget) (new FullscreenStatusDialog(PendingAchievementProgressRequest.field_k, SingleChildWidgetContainer.field_w)), (byte) -71);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "kf.C(" + param0 + ')');
        }
    }

    final static void decodeSpriteGroup(byte[] param0, int param1) {
        byte dupTemp$1 = 0;
        byte dupTemp$0 = 0;
        int stackIn_29_0 = 0;
        int stackIn_30_1 = 0;
        int stackIn_44_0 = 0;
        int stackIn_45_1 = 0;
        RuntimeException stackIn_51_0 = null;
        StringBuilder stackIn_51_1 = null;
        String stackIn_52_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        byte[] var8 = null;
        byte[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        PacketBuffer var16 = null;
        PacketBuffer var17 = null;
        byte[] var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        int var5Lifetime1;
        var15 = Transmogrify.field_A ? 1 : 0;
        try {
          var16 = new PacketBuffer(param0);
          var17 = var16;
          var17.position = param0.length - 2;
          ArchiveProvider.field_b = var17.readUnsignedShort((byte) -126);
          DialogTransitionState.field_b = new int[ArchiveProvider.field_b];
          LongKeyObjectTable.field_e = new byte[ArchiveProvider.field_b][];
          FullscreenAndSoundFactories.field_b = new int[ArchiveProvider.field_b];
          BufferedSocket.field_j = new int[ArchiveProvider.field_b];
          Bzip2State.field_a = new int[ArchiveProvider.field_b];
          SpriteDecodeAndTextResources.field_e = new boolean[ArchiveProvider.field_b];
          Bzip2State.field_K = new byte[ArchiveProvider.field_b][];
          var17.position = param0.length - (7 + ArchiveProvider.field_b * 8);
          NetworkArchiveRequest.field_y = var17.readUnsignedShort((byte) -122);
          FullscreenStatusDialog.field_U = var17.readUnsignedShort((byte) -100);
          var3 = (var17.readUnsignedByte((byte) 102) & 255) + 1;
          for (var4 = 0; ArchiveProvider.field_b > var4; var4++) {
            BufferedSocket.field_j[var4] = var16.readUnsignedShort((byte) -93);
          }
          var4Lifetime1 = 0;
          var5 = 22 % ((param1 - 19) / 47);
          while (var4Lifetime1 < ArchiveProvider.field_b) {
            Bzip2State.field_a[var4Lifetime1] = var17.readUnsignedShort((byte) -118);
            var4Lifetime1++;
          }
          for (var4Lifetime2 = 0; ArchiveProvider.field_b > var4Lifetime2; var4Lifetime2++) {
            FullscreenAndSoundFactories.field_b[var4Lifetime2] = var17.readUnsignedShort((byte) -115);
          }
          for (var4Lifetime3 = 0; var4Lifetime3 < ArchiveProvider.field_b; var4Lifetime3++) {
            DialogTransitionState.field_b[var4Lifetime3] = var17.readUnsignedShort((byte) -112);
          }
          var17.position = -(3 * (-1 + var3)) + param0.length - 7 - ArchiveProvider.field_b * 8;
          EditableTextField.field_D = new int[var3];
          for (var4Lifetime4 = 1; var3 > var4Lifetime4; var4Lifetime4++) {
            EditableTextField.field_D[var4Lifetime4] = var17.readUnsignedMedium((byte) 124);
            if (0 == EditableTextField.field_D[var4Lifetime4]) {
              EditableTextField.field_D[var4Lifetime4] = 1;
            }
          }
          var17.position = 0;
          for (var4Lifetime5 = 0; var4Lifetime5 < ArchiveProvider.field_b; var4Lifetime5++) {
            var5Lifetime1 = FullscreenAndSoundFactories.field_b[var4Lifetime5];
            var6 = DialogTransitionState.field_b[var4Lifetime5];
            var7 = var6 * var5Lifetime1;
            var20 = new byte[var7];
            var18 = var20;
            var8 = var18;
            Bzip2State.field_K[var4Lifetime5] = var20;
            var21 = new byte[var7];
            var19 = var21;
            var9 = var19;
            LongKeyObjectTable.field_e[var4Lifetime5] = var21;
            var10 = 0;
            var11 = var17.readUnsignedByte((byte) 40);
            if ((var11 & 1) == 0) {
              for (var12 = 0; var12 < var7; var12++) {
                var8[var12] = var17.readByte(true);
              }
              if ((var11 & 2) != 0) {
                for (var12 = 0; var7 > var12; var12++) {
                  dupTemp$1 = var17.readByte(true);
                  var9[var12] = dupTemp$1;
                  var13 = dupTemp$1;
                  stackIn_29_0 = var10;
                  if (var13 == -1) {
                    stackIn_30_1 = 0;
                  } else {
                    stackIn_30_1 = 1;
                  }
                  var10 = stackIn_29_0 | stackIn_30_1;
                }
              }
            } else {
              for (var12 = 0; var12 < var5Lifetime1; var12++) {
                for (var13 = 0; var6 > var13; var13++) {
                  var8[var12 + var5Lifetime1 * var13] = var17.readByte(true);
                }
              }
              if ((var11 & 2) != 0) {
                for (var12 = 0; var5Lifetime1 > var12; var12++) {
                  for (var13 = 0; var13 < var6; var13++) {
                    dupTemp$0 = var17.readByte(true);
                    var9[var12 + var5Lifetime1 * var13] = dupTemp$0;
                    var14 = dupTemp$0;
                    stackIn_44_0 = var10;
                    if (var14 == -1) {
                      stackIn_45_1 = 0;
                    } else {
                      stackIn_45_1 = 1;
                    }
                    var10 = stackIn_44_0 | stackIn_45_1;
                  }
                }
              }
            }
            SpriteDecodeAndTextResources.field_e[var4Lifetime5] = var10 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_51_0 = var2;
          stackIn_51_1 = new StringBuilder().append("kf.D(");
          if (param0 == null) {
            stackIn_52_2 = "null";
          } else {
            stackIn_52_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_51_0), ((StringBuilder) (Object) stackIn_51_1).append(stackIn_52_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_e = null;
        field_h = null;
        int var1 = -87 / ((55 - param0) / 36);
        field_g = null;
        field_o = null;
        field_i = null;
        field_k = null;
    }

    final static void loadStartupLogoAudio(ResourceArchive param0, byte param1) {
        VorbisSample var2 = null;
        try {
          VorbisSample.decodeSetup(param0.getFileByName("", (byte) 95, "headers.packvorbis"));
          var2 = VorbisSample.loadByName(param0, "jagex logo2.packvorbis", "");
          if (param1 != -80) {
            ResourceArchive var3 = (ResourceArchive) null;
            NanoFrameTimer.loadStartupLogoAudio((ResourceArchive) null, (byte) 29);
          }
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "kf.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final int advanceTicks(long param0, int param1) {
        int var4;
        int var5;
        var5 = Transmogrify.field_A ? 1 : 0;
        if (param1 > -79) {
          field_i = (NineSliceSpriteRenderer) null;
        }
        if (this.field_d > this.field_f) {
          this.field_l = this.field_l + (this.field_d - this.field_f);
          this.field_f = this.field_f + (-this.field_f + this.field_d);
          this.field_d = this.field_d + param0;
          return 1;
        }
        var4 = 0;
        do {
          var4++;
          this.field_d = this.field_d + param0;
        } while (var4 < 10 &&
          this.field_d < this.field_f);
        if (this.field_d < this.field_f) {
          this.field_d = this.field_f;
        }
        return var4;
    }

    final long getDelayMillis(int param0) {
        this.field_f = this.field_f + this.sampleElapsedNanos(param0 + 125);
        if (param0 != 0) {
          field_i = (NineSliceSpriteRenderer) null;
        }
        if (this.field_d > this.field_f) {
          return (this.field_d - this.field_f) / 1000000L;
        }
        return 0L;
    }

    final void resetTiming(int param0) {
        if (this.field_f < this.field_d) {
          this.field_f = this.field_f + (-this.field_f + this.field_d);
        }
        this.field_l = (long)param0;
    }

    final static Sprite decodeSpriteFromPixelData(Sprite param0, boolean param1, byte param2) {
        int incrementValue$5 = 0;
        int incrementValue$4 = 0;
        int var17 = 0;
        int incrementValue$3 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        Sprite var16 = null;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int[] var25 = null;
        Sprite stackIn_23_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var10Lifetime1;
        int var10Lifetime2;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var21 = Transmogrify.field_A ? 1 : 0;
        try {
          param0.normalizeCanvas();
          var3_int = StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[0], (byte) -107);
          var4 = (var3_int & 252) >> 2;
          if (var4 > 0) {
            throw new IllegalArgumentException();
          }
          var5 = var3_int & 3;
          var6 = 1;
          var8 = -8 % ((param2 - 0) / 56);
          var7 = 0;
          var9 = 0;
          var10 = 1;
          while (var9 <= var5) {
            incrementValue$5 = var6;
            var6++;
            var7 = var10 * StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[incrementValue$5], (byte) -85) + var7;
            var9++;
            var10 = var10 * 255;
          }
          var25 = new int[var7];
          for (var10Lifetime1 = 0; var7 > var10Lifetime1; var10Lifetime1++) {
            var11 = 0;
            var12 = 0;
            var13 = 1;
            while (var12 < 4) {
              incrementValue$4 = var6;
              var6++;
              var11 = var13 * StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[incrementValue$4], (byte) -42) + var11;
              var12++;
              var13 = var13 * 255;
            }
            if (param1 &&
              0 == var11) {
              var11 = 16711935;
            }
            var25[var10Lifetime1] = var11;
          }
          var10Lifetime2 = 255 * StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[var6], (byte) -86) + StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[var6 + 1], (byte) -81);
          var6 += 2;
          var11Lifetime1 = 255 * StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[var6], (byte) -90) + StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[1 + var6], (byte) -41);
          var6 += 2;
          var12Lifetime1 = 255 * StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[var6], (byte) -92) + StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[1 + var6], (byte) -119);
          var6 += 2;
          var13Lifetime1 = StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[var6], (byte) -121) * 255 + StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[var6 + 1], (byte) -113);
          var6 += 2;
          var14 = 255 * StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[var6], (byte) -87) + StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[1 + var6], (byte) -60);
          var6 += 2;
          var15 = StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[var6], (byte) -128) * 255 + StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[var6 + 1], (byte) -113);
          var6 += 2;
          var16 = new Sprite(var14, var15);
          var16.field_l = var11Lifetime1;
          var16.field_u = var10Lifetime2;
          var16.field_r = var12Lifetime1;
          var16.field_s = var13Lifetime1;
          for (var17 = 0; var16.field_w.length > var17; var17++) {
            var18 = 0;
            var19 = 0;
            var20 = 1;
            while (var5 >= var19) {
              incrementValue$3 = var6;
              var6++;
              var18 = var20 * StartupLogoAndLoginPreferences.readPackedGreenBlueNibbles(param0.field_w[incrementValue$3], (byte) -108) + var18;
              var20 = var20 * 255;
              var19++;
            }
            var16.field_w[var17] = var25[var18];
          }
          stackIn_23_0 = var16;
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_26_0 = var3;
          stackIn_26_1 = new StringBuilder().append("kf.H(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    NanoFrameTimer() {
        this.field_f = 0L;
        this.field_d = 0L;
        this.field_j = 1;
        this.field_l = 0L;
        this.field_n = new long[10];
        this.field_m = 0;
        this.field_f = System.nanoTime();
        this.field_d = System.nanoTime();
    }

    static {
        field_k = new String[255];
        field_o = new IntrusiveDeque();
        field_g = new int[8192];
    }
}
