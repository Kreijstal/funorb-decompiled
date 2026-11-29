/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TriangleMesh {
    short[] field_M;
    short[] field_s;
    static String field_o;
    static RgbSprite field_C;
    short field_w;
    short[] field_t;
    int field_m;
    short[] field_F;
    int field_b;
    short[] field_P;
    short[] field_Q;
    int[] field_d;
    int[] field_G;
    short[] field_n;
    short[] field_q;
    int[] field_v;
    short[] field_D;
    int[] field_O;
    static BeveledMenuButton field_y;
    short[] field_i;
    private boolean field_a;
    int[] field_z;
    int field_k;
    short field_p;
    short[] field_K;
    byte field_h;
    int[] field_g;
    short[] field_f;
    static int[] field_R;
    int[] field_c;
    short[] field_l;
    int[] field_L;
    int field_A;
    int[] field_I;
    int field_B;
    short[] field_N;
    short[] field_E;
    short[] field_u;
    short[] field_x;
    int field_e;
    short field_j;
    byte[] field_J;
    static String field_H;
    short[] field_r;

    public static void clearStaticReferences(int param0) {
        int var1 = 55 % ((param0 - 9) / 40);
        field_H = null;
        field_C = null;
        field_R = null;
        field_o = null;
        field_y = null;
    }

    final void ensureVertexBounds(int param0) {
        int var8 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var9;
        int var10;
        int var11;
        int var12;
        var12 = fleas.field_A ? 1 : 0;
        if (this.field_a) {
          return;
        }
        this.field_a = true;
        var2 = 32767;
        var3 = 32767;
        var4 = 32767;
        var5 = -32768;
        var6 = -32768;
        var7 = -32768;
        for (var8 = 0; var8 < this.field_w; var8++) {
          var9 = this.field_n[var8];
          var10 = this.field_f[var8];
          if (var5 < var9) {
            var5 = var9;
          }
          if (var10 < var3) {
            var3 = var10;
          }
          if (var6 < var10) {
            var6 = var10;
          }
          if (var2 > var9) {
            var2 = var9;
          }
          var11 = this.field_P[var8];
          if (var11 > var7) {
            var7 = var11;
          }
          if (var11 < var4) {
            var4 = var11;
          }
        }
        if (param0 != -23443) {
          this.field_K = (short[]) null;
        }
        this.field_A = var4;
        this.field_e = var3;
        this.field_k = var6;
        this.field_B = var5;
        this.field_b = var7;
        this.field_m = var2;
    }

    final void scaleVertices(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = fleas.field_A ? 1 : 0;
        for (var6 = param4; var6 < this.field_w; var6++) {
          this.field_n[var6] = (short)(this.field_n[var6] * param0 / param1);
          this.field_f[var6] = (short)(param3 * this.field_f[var6] / param1);
          this.field_P[var6] = (short)(this.field_P[var6] * param2 / param1);
        }
        this.invalidateVertexBounds(78);
    }

    final void translateVertices(int param0, int param1, int param2, byte param3) {
        int var7 = fleas.field_A ? 1 : 0;
        int var5 = 0;
        int var6 = 15 % ((param3 + 11) / 63);
        while (var5 < this.field_w) {
          this.field_n[var5] = (short)(this.field_n[var5] + param1);
          this.field_f[var5] = (short)(this.field_f[var5] + param0);
          this.field_P[var5] = (short)(this.field_P[var5] + param2);
          var5++;
        }
        this.invalidateVertexBounds(87);
    }

    private final void invalidateVertexBounds(int param0) {
        if (param0 <= 27) {
          this.field_q = (short[]) null;
        }
        this.field_a = false;
    }

    final static int updateMembershipSlides(int param0, boolean param1) {
        int stackIn_59_0 = 0;
        int stackIn_64_0 = 0;
        int stackIn_67_0 = 0;
        int stackIn_70_0 = 0;
        int stackIn_74_0 = 0;
        int stackIn_77_0 = 0;
        int stackIn_80_0 = 0;
        int stackIn_82_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = fleas.field_A ? 1 : 0;
        try {
          MarkerSliderPainter.field_g = MarkerSliderPainter.field_g + 65536;
          while (LevelSelectionArtwork.multiplyFixedPoint16(ByteStorage.field_b, MarkerSliderPainter.field_g, (byte) -17) >= 65536) {
            MarkerSliderPainter.field_g = MarkerSliderPainter.field_g - ByteStorage.field_b;
            SecondaryNodeQueue.field_b = SecondaryNodeQueue.field_b + 1;
          }
          var2_int = -1;
          if (WhirlpoolHasher.field_k == null) {
            if (ArchiveLoadProgress.field_h != null) {
              var2_int = ArchiveLoadProgress.field_h.length;
            }
          } else {
            var2_int = WhirlpoolHasher.field_k.length;
          }
          if (var2_int != -1) {
            boolean decompiledFrameRemainder0 = true;
            if (BufferedSocket.field_i < ByteStorage.field_g) {
              BufferedSocket.field_i = BufferedSocket.field_i + 1;
              if (BufferedSocket.field_i > ByteStorage.field_c && (null == WhirlpoolHasher.field_k ||
                null == WhirlpoolHasher.field_k[LevelProgressUpdate.field_o])) {
                BufferedSocket.field_i = BufferedSocket.field_i - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (BufferedSocket.field_i >= ByteStorage.field_g &&
                  null == WhirlpoolHasher.field_k[(1 + LevelProgressUpdate.field_o) % var2_int]) {
                  BufferedSocket.field_i = BufferedSocket.field_i - 1;
                }
              }
            }
            if (BufferedSocket.field_i >= ByteStorage.field_g) {
              GameMenuController.field_a = LevelProgressUpdate.field_o;
              if (SecondaryNodeDequeIterator.field_i) {
                LevelProgressUpdate.field_o = LevelProgressUpdate.field_o + 1;
                if (var2_int <= LevelProgressUpdate.field_o) {
                  LevelProgressUpdate.field_o = LevelProgressUpdate.field_o - var2_int;
                }
              } else {
                LevelProgressUpdate.field_o = LevelProgressUpdate.field_o - 1;
                if (LevelProgressUpdate.field_o < 0) {
                  LevelProgressUpdate.field_o = LevelProgressUpdate.field_o + var2_int;
                }
              }
              BufferedSocket.field_i = BufferedSocket.field_i - ByteStorage.field_g;
            }
            if (BufferedSocket.field_i > ByteStorage.field_c) {
              SecondaryNodeDequeIterator.field_i = true;
            }
          }
          if (null != MouseWheelInput.field_f) {
            var3 = -(MouseWheelInput.field_f.field_r / 2) + 357;
            var4 = 0;
            if (ProxySocketConnector.field_r != 0 &&
              var3 < EmailValidationError.field_e &&
              var3 + MouseWheelInput.field_f.field_t > EmailValidationError.field_e) {
              if (269 - MouseWheelInput.field_f.field_w < GameAudioResources.field_d &&
                GameAudioResources.field_d < 269) {
                BufferedSocket.field_i = ByteStorage.field_g;
                var4 = 1;
                SecondaryNodeDequeIterator.field_i = false;
              }
              if (GameAudioResources.field_d > 586 &&
                GameAudioResources.field_d < MouseWheelInput.field_f.field_w + 586) {
                SecondaryNodeDequeIterator.field_i = true;
                var4 = 1;
                BufferedSocket.field_i = ByteStorage.field_g;
              }
            }
            if (var4 == 0 &&
              ByteStorage.field_c < BufferedSocket.field_i &&
              var3 < LoginCredentials.field_b &&
              LoginCredentials.field_b < MouseWheelInput.field_f.field_t + var3) {
              if (WeightedLruCache.field_f > 269 - MouseWheelInput.field_f.field_w &&
                WeightedLruCache.field_f < 269) {
                BufferedSocket.field_i = ByteStorage.field_c;
              }
              if (WeightedLruCache.field_f > 586 &&
                WeightedLruCache.field_f < MouseWheelInput.field_f.field_w + 586) {
                BufferedSocket.field_i = ByteStorage.field_c;
              }
            }
          }
          if (param0 <= 3) {
            stackIn_59_0 = 107;
            return stackIn_59_0;
          }
          if (param1) {
            LoginPanel.field_G.updatePointerSelection(109, ProxyAuthenticationRequiredException.findMembershipButtonAt(EmailValidationError.field_e, false, GameAudioResources.field_d), ProxyAuthenticationRequiredException.findMembershipButtonAt(LoginCredentials.field_b, false, WeightedLruCache.field_f));
            if (LoginPanel.field_G.isActivationRequested(-78)) {
              if (LoginPanel.field_G.field_k == 0) {
                stackIn_64_0 = 3;
                return stackIn_64_0;
              }
              if (1 == LoginPanel.field_G.field_k) {
                stackIn_67_0 = 2;
                return stackIn_67_0;
              }
            }
            stackIn_70_0 = -97;
            while (SecondaryNodeDeque.pollKeyboardEvent(stackIn_70_0)) {
              LoginPanel.field_G.handleArrowNavigation(0, true);
              if (LoginPanel.field_G.isActivationRequested(107)) {
                if (LoginPanel.field_G.field_k == 0) {
                  stackIn_74_0 = 3;
                  return stackIn_74_0;
                }
                if (LoginPanel.field_G.field_k == 1) {
                  stackIn_77_0 = 1;
                  return stackIn_77_0;
                }
              }
              if (FireworkParticle.field_a != 13) {
                stackIn_70_0 = -97;
                continue;
              }
              stackIn_80_0 = 1;
              return stackIn_80_0;
            }
          }
          stackIn_82_0 = 0;
          return stackIn_82_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2), "si.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static int reverseLowBits(int param0, byte param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_5_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var5 = fleas.field_A ? 1 : 0;
        try {
          var4 = -14 / ((param1 - 2) / 51);
          var3_int = 0;
          while (0 < param0) {
            var3_int = 1 & param2 | var3_int << 1;
            param0--;
            param2 = param2 >>> 1;
          }
          stackIn_5_0 = var3_int;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var3), "si.D(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    TriangleMesh() {
        this.field_a = false;
        this.field_h = (byte) 0;
    }

    static {
        field_R = new int[4];
        field_H = "<%0>Spring:<%1> Fleas standing on these are bounced up until they hit something.";
        field_o = "<%0>Blocks:<%1> fleas can walk on these, but can't climb up the sides.";
    }
}
