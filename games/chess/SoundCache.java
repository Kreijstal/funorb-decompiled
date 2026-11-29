/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    private ResourceArchive field_f;
    static String field_e;
    private ResourceArchive field_a;
    static byte[] field_d;
    static LobbyWidget field_h;
    static int field_g;
    private IntrusiveNodeHashTable field_b;
    private IntrusiveNodeHashTable field_c;

    final PcmSample loadMusicSampleById(int param0, int[] param1, byte param2) {
        int var4_int = 0;
        RuntimeException var4 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_5_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = -64 / ((-8 - param2) / 36);
          if (this.field_f.getGroupCapacity(false) == 1) {
            stackIn_2_0 = this.loadMusicSample(param1, (byte) 12, param0, 0);
            return stackIn_2_0;
          }
          if (this.field_f.getFileCapacity((byte) -107, param0) != 1) {
            throw new RuntimeException();
          }
          stackIn_5_0 = this.loadMusicSample(param1, (byte) 12, 0, param0);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("fe.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        if (param0 < 100) {
          SoundCache.findMenuActionAt(-13, 48, 13);
        }
        field_h = null;
        field_d = null;
    }

    final PcmSample getMusicSampleByName(String param0, boolean param1, String param2) {
        RuntimeException var4 = null;
        java.applet.Applet var5 = null;
        PcmSample stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            var5 = (java.applet.Applet) null;
            SoundCache.openExternalUrl((String) null, false, (byte) 17, (java.applet.Applet) null);
          }
          stackIn_3_0 = this.loadMusicSampleByName(param2, 1, param0, (int[]) null);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("fe.F(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static int findMenuActionAt(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_10_0 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = Chess.field_G;
        try {
          if (param1 != 1) {
            field_e = (String) null;
          }
          var3_int = 0;
          var4 = ChessMatchStatsSubmission.field_j;
          while (var3_int < FramedTextWidgetRenderer.field_g.length) {
            var5 = VertexNormalAccumulator.field_k[var3_int];
            if (var5 >= 0) {
              var6 = SingleChildWidgetContainer.measureSelectedFontTextWidth(true, false, FramedTextWidgetRenderer.field_g[var3_int]);
              var4 = var4 + MouseWheelInput.field_b;
              var7 = SocketArchiveNetworkClient.field_C - (var6 >> 1);
              if (ContactListRow.isPointInsideRectangle(var4, -ChessBoardAndScoreSupport.field_d + var7, var6 + (ChessBoardAndScoreSupport.field_d << 1), param2, (IntrusiveNodeHashTable.field_i << 1) + LobbyOutputAndQuickChatSupport.field_c, param1 ^ 3, param0)) {
                stackIn_10_0 = var5;
                return stackIn_10_0;
              }
              var4 = var4 + (LobbyOutputAndQuickChatSupport.field_c + (IntrusiveNodeHashTable.field_i << 1) + MouseWheelInput.field_b);
            } else {
              var4 = var4 + HighscoreQuery.field_n;
            }
            var3_int++;
          }
          stackIn_14_0 = -1;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var3), "fe.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final PcmSample loadMusicSampleByName(String param0, int param1, String param2, int[] param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        Object stackIn_2_0 = null;
        PcmSample stackIn_5_0 = null;
        PcmSample stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = this.field_f.getGroupIdByName(param0, 0);
          if (0 > var5_int) {
            stackIn_2_0 = null;
            return (PcmSample) (stackIn_2_0);
          }
          if (param1 != 1) {
            stackIn_5_0 = (PcmSample) null;
            return stackIn_5_0;
          }
          var6 = this.field_f.getFileIdByName(param2, 7, var5_int);
          if (var6 < 0) {
            return null;
          }
          stackIn_10_0 = this.loadMusicSample(param3, (byte) 12, var6, var5_int);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("fe.G(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static void openExternalUrl(String param0, boolean param1, byte param2, java.applet.Applet param3) {
        try {
          int var4_int = 0;
          RuntimeException stackIn_10_0 = null;
          StringBuilder stackIn_10_1 = null;
          String stackIn_11_2 = null;
          StringBuilder stackIn_13_1 = null;
          String stackIn_14_2 = null;
          Throwable decompiledCaughtException = null;
          java.net.MalformedURLException var4 = null;
          RuntimeException var4_ref = null;
          try {
            if (PlatformTaskDispatcher.field_c.startsWith("win") &&
              MouseWheelInput.openHttpUrlOnWindows(param0, false)) {
              return;
            }
            try {
              param3.getAppletContext().showDocument(new java.net.URL(param0), "_blank");
            } catch (java.net.MalformedURLException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = (java.net.MalformedURLException) (Object) decompiledCaughtException;
              ClientErrorAndIgnoreListSupport.reportClientError((Throwable) null, (byte) -77, "MGR1: " + param0);
            }
            var4_int = -128 / ((63 - param2) / 40);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_10_0 = var4_ref;
            stackIn_10_1 = new StringBuilder().append("fe.E(");
            if (param0 == null) {
              stackIn_11_2 = "null";
            } else {
              stackIn_11_2 = "{...}";
            }
            stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_14_2 = "null";
            } else {
              stackIn_14_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final PcmSample getSoundEffectByName(String param0, String param1, int param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == -12983) {
            stackIn_4_0 = this.loadSoundEffectByName((int[]) null, param1, 21887, param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = (PcmSample) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("fe.H(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(')').toString());
        }
    }

    private final PcmSample loadMusicSample(int[] param0, byte param1, int param2, int param3) {
        PcmSample stackIn_2_0 = null;
        Object stackIn_13_0 = null;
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
          var5_int = param2 ^ ((536875007 & param3) << 4 | param3 >>> 12);
          var5_int = var5_int | param3 << 16;
          var6 = (long)var5_int ^ 4294967296L;
          var8 = (PcmSample) (this.field_c.findByKey(41, var6));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param0 != null &&
            param0[0] <= 0) {
            return null;
          }
          if (param1 != 12) {
            field_d = (byte[]) null;
          }
          var9 = (VorbisSample) (this.field_b.findByKey(-115, var6));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_f, param3, param2);
            if (var9 == null) {
              stackIn_13_0 = null;
              return (PcmSample) (stackIn_13_0);
            }
            this.field_b.put(param1 ^ -97, var6, var9);
          }
          var8Lifetime1 = var9.decodeToPcm(param0);
          if (var8Lifetime1 == null) {
            return null;
          }
          var9.unlink(param1 - 2205);
          this.field_c.put(param1 ^ -111, var6, var8Lifetime1);
          stackIn_19_0 = var8Lifetime1;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("fe.L(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final PcmSample loadSoundEffectByName(int[] param0, String param1, int param2, String param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        java.applet.Applet var7 = null;
        Object stackIn_2_0 = null;
        Object stackIn_7_0 = null;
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
          var5_int = this.field_a.getGroupIdByName(param1, 0);
          if (var5_int < 0) {
            stackIn_2_0 = null;
            return (PcmSample) (stackIn_2_0);
          }
          if (param2 != 21887) {
            var7 = (java.applet.Applet) null;
            SoundCache.openExternalUrl((String) null, false, (byte) -34, (java.applet.Applet) null);
          }
          var6 = this.field_a.getFileIdByName(param3, 7, var5_int);
          if (var6 >= 0) {
            stackIn_9_0 = this.loadSoundEffect(true, var6, var5_int, param0);
            return stackIn_9_0;
          }
          stackIn_7_0 = null;
          return (PcmSample) (stackIn_7_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("fe.D(");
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
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    private final PcmSample loadSoundEffect(boolean param0, int param1, int param2, int[] param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        PcmSample var10 = null;
        PcmSample stackIn_4_0 = null;
        Object stackIn_8_0 = null;
        Object stackIn_11_0 = null;
        PcmSample stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param1 ^ (param2 >>> 12 | param2 << 4 & 65524);
          var5_int = var5_int | param2 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_c.findByKey(92, var6));
          if (!param0) {
            SoundCache.findMenuActionAt(8, 56, 11);
          }
          if (var8 != null) {
            stackIn_4_0 = var8;
            return stackIn_4_0;
          }
          if (param3 != null &&
            param3[0] <= 0) {
            stackIn_8_0 = null;
            return (PcmSample) (stackIn_8_0);
          }
          var9 = SynthesizedSoundEffect.load(this.field_a, param2, param1);
          if (var9 == null) {
            stackIn_11_0 = null;
            return (PcmSample) (stackIn_11_0);
          }
          var10 = var9.toPcmSample();
          var8Lifetime1 = var10;
          this.field_c.put(29, var6, var8Lifetime1);
          if (param3 != null) {
            param3[0] = param3[0] - var10.field_m.length;
          }
          stackIn_15_0 = var8Lifetime1;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("fe.J(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static void sleepIgnoringInterrupts(long param0, int param1) {
        try {
          try {
            Thread.sleep(param0);
          } catch (InterruptedException interruptedException) {
          }
          if (param1 > -44) {
            SoundCache.clearStaticReferences((byte) -60);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final PcmSample loadSoundEffectById(int[] param0, int param1, int param2) {
        RuntimeException var4 = null;
        PcmSample stackIn_2_0 = null;
        PcmSample stackIn_7_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_a.getGroupCapacity(false) == 1) {
            stackIn_2_0 = this.loadSoundEffect(true, param1, 0, param0);
            return stackIn_2_0;
          }
          if (param2 != 968449200) {
            field_d = (byte[]) null;
          }
          if (1 != this.field_a.getFileCapacity((byte) -84, param1)) {
            throw new RuntimeException();
          }
          stackIn_7_0 = this.loadSoundEffect(true, 0, param1, param0);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_11_0 = var4;
          stackIn_11_1 = new StringBuilder().append("fe.A(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        this.field_b = new IntrusiveNodeHashTable(256);
        this.field_c = new IntrusiveNodeHashTable(256);
        try {
          this.field_a = param0;
          this.field_f = param1;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "fe.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = "We closed the connection because the game was left unattended for 20 minutes. Please feel free to reconnect immediately if you are there.";
    }
}
