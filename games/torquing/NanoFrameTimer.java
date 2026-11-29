/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NanoFrameTimer extends FrameTimer {
    static String field_m;
    private long field_g;
    private long[] field_f;
    private int field_l;
    static QuickChatParameterKind field_k;
    private long field_i;
    private int field_j;
    private long field_h;

    final void resetTiming(int param0) {
        this.field_g = 0L;
        if (this.field_h > this.field_i) {
          this.field_i = this.field_i + (-this.field_i + this.field_h);
        }
        if (param0 != 30752) {
          field_m = (String) null;
        }
    }

    private final long sampleElapsedNanos(byte param0) {
        int var8 = 0;
        int var9 = Torquing.field_u;
        long var2 = System.nanoTime();
        long var4 = -this.field_g + var2;
        if (param0 != 103) {
          return -4L;
        }
        this.field_g = var2;
        if (-5000000000L < var4 &&
          5000000000L > var4) {
          this.field_f[this.field_j] = var4;
          this.field_j = (this.field_j + 1) % 10;
          if (this.field_l < 1) {
            this.field_l = this.field_l + 1;
          }
        }
        long var6 = 0L;
        for (var8 = 1; this.field_l >= var8; var8++) {
          var6 = var6 + this.field_f[(10 + (this.field_j - var8)) % 10];
        }
        return var6 / (long)this.field_l;
    }

    final int advanceTicks(long param0, boolean param1) {
        int var4;
        int var5;
        var5 = Torquing.field_u;
        if (!param1) {
          return -63;
        }
        if (this.field_i < this.field_h) {
          this.field_g = this.field_g + (this.field_h - this.field_i);
          this.field_i = this.field_i + (-this.field_i + this.field_h);
          this.field_h = this.field_h + param0;
          return 1;
        }
        var4 = 0;
        do {
          this.field_h = this.field_h + param0;
          var4++;
        } while (var4 < 10 &&
          this.field_h < this.field_i);
        if (this.field_i > this.field_h) {
          this.field_h = this.field_i;
        }
        return var4;
    }

    final static void replaceActiveMusicPlayer(TrackerMusicPlayer param0, boolean param1, int param2) {
        if (param0 == null ||
          param0 == ClientMusicState.field_c) {
          return;
        }
        try {
          param0.setMasterVolume(VertexMesh.field_m * 64 / 160);
          if (param1) {
            param0.resetWhileDetached();
          }
          if (null != ClientMusicState.field_c) {
            TriangleShadowMask.field_e.removeOwnedListener(ClientMusicState.field_c);
          }
          ClientMusicState.field_c = param0;
          ShapeRasterState.field_b.flushAndMarkDrainCheck();
          if (param2 <= 117) {
            NanoFrameTimer.clearDeclaredStaticReferences(61);
          }
          TriangleShadowMask.field_e.addListener(ClientMusicState.field_c);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "np.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static boolean pollKeyEvent(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        boolean stackIn_8_0 = false;
        Throwable decompiledCaughtException = null;
        var1 = FrameTimer.field_b;
        synchronized (var1) {
          if (param0 != -13) {
            NanoFrameTimer.clearDeclaredStaticReferences(-95);
          }
          if (IntrusiveNode.field_g == WhirlpoolHasher.field_d) {
            return false;
          }
          UsernameLoginCredentials.field_f = ContactCandidateSupport.field_c[IntrusiveNode.field_g];
          ViewportSizingController.field_t = LoginPanel.field_H[IntrusiveNode.field_g];
          IntrusiveNode.field_g = 127 & 1 + IntrusiveNode.field_g;
          stackIn_8_0 = true;
        }
        return stackIn_8_0;
    }

    final static byte[] whirlpoolDigest(int param0, byte[] param1, int param2, int param3) {
        int var5_int = 0;
        byte[] var4 = null;
        RuntimeException var4_ref = null;
        WhirlpoolHasher var5 = null;
        byte[] var6 = null;
        int var7 = 0;
        byte[] var8 = null;
        byte[] stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Torquing.field_u;
        try {
          if (param0 > 0) {
            var8 = new byte[param2];
            var4 = var8;
            for (var5_int = 0; var5_int < param2; var5_int++) {
              var8[var5_int] = param1[var5_int + param0];
            }
          } else {
            var4 = param1;
          }
          if (param3 > -68) {
            field_m = (String) null;
          }
          var5 = new WhirlpoolHasher();
          var5.reset((byte) 0);
          var5.updateBits(var4, (long)(param2 * 8), (byte) 95);
          var6 = new byte[64];
          var5.finishDigest(0, var6, 128);
          stackIn_9_0 = var6;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_12_0 = var4_ref;
          stackIn_12_1 = new StringBuilder().append("np.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void setLoopingSample(int param0, int param1, int param2) {
        int var4;
        var4 = Torquing.field_u;
        if (param0 == -1) {
          if (null != Bzip2State.field_a) {
            SecondaryNodeDeque.removeClientSampleStream(Bzip2State.field_a, (byte) -101);
            Bzip2State.field_a = null;
          }
        } else {
          if (AccountTextFieldRenderer.field_r[param0] == null) {
            AccountTextFieldRenderer.field_r[param0] = PcmSampleStream.createForPlaybackRate(DisplayNameSelectionPanel.field_F[param0], 100, param2);
            AccountTextFieldRenderer.field_r[param0].setLoopCount(-1);
          }
          if (Bzip2State.field_a != AccountTextFieldRenderer.field_r[param0]) {
            if (null != Bzip2State.field_a) {
              SecondaryNodeDeque.removeClientSampleStream(Bzip2State.field_a, (byte) -103);
            }
            ChecksummedPayloadRequest.addClientSampleStream(AccountTextFieldRenderer.field_r[param0], true);
            Bzip2State.field_a = AccountTextFieldRenderer.field_r[param0];
          } else {
            AccountTextFieldRenderer.field_r[param0].setScaledVolume(param2);
          }
        }
        if (param1 != -32596) {
          field_m = (String) null;
        }
    }

    final long getDelayMillis(int param0) {
        if (param0 != 20520) {
          this.field_j = 53;
        }
        this.field_i = this.field_i + this.sampleElapsedNanos((byte) 103);
        if (this.field_i < this.field_h) {
          return (-this.field_i + this.field_h) / 1000000L;
        }
        return 0L;
    }

    NanoFrameTimer() {
        this.field_f = new long[10];
        this.field_j = 0;
        this.field_l = 1;
        this.field_g = 0L;
        this.field_i = 0L;
        this.field_h = 0L;
        this.field_i = System.nanoTime();
        this.field_h = System.nanoTime();
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_k = null;
        if (param0 != 0) {
          field_m = (String) null;
        }
        field_m = null;
    }

    static {
        field_k = new QuickChatParameterKind(1, 2, 2, 0);
    }
}
