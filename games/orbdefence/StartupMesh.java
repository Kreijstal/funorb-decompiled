/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupMesh {
    int[] field_b;
    int[] field_f;
    short field_u;
    int[] field_I;
    int field_z;
    int field_v;
    byte[] field_t;
    static String field_k;
    int[] field_L;
    short[] field_Q;
    short field_c;
    short[] field_h;
    short[] field_x;
    short[] field_s;
    short[] field_H;
    int[] field_g;
    short[] field_n;
    short[] field_e;
    int[] field_A;
    static int[] field_D;
    int[] field_r;
    short[] field_l;
    short field_w;
    static String field_p;
    static RgbSprite[] field_C;
    short[] field_y;
    int field_F;
    short[] field_N;
    int field_d;
    short[] field_M;
    int field_J;
    short[] field_a;
    short[] field_B;
    short[] field_q;
    short[] field_G;
    int[] field_E;
    short[] field_i;
    short[] field_R;
    short[] field_K;
    int[] field_j;
    static int[] field_o;
    byte field_m;
    private boolean field_O;
    int field_P;

    final static int updateMembershipSlides(boolean param0, boolean param1) {
        int stackIn_3_0 = 0;
        int stackIn_60_0 = 0;
        int stackIn_64_0 = 0;
        int stackIn_71_0 = 0;
        int stackIn_75_0 = 0;
        int stackIn_79_0 = 0;
        int stackIn_81_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = OrbDefence.field_D ? 1 : 0;
        try {
          if (param1) {
            stackIn_3_0 = -2;
            return stackIn_3_0;
          }
          SpriteGeometry.field_n = SpriteGeometry.field_n + 65536;
          while (ActiveCanvasSupport.multiplyFixedPoint16(ChatMessage.field_a, 723204176, SpriteGeometry.field_n) >= 65536) {
            GzipDecompressor.field_c = GzipDecompressor.field_c + 1;
            SpriteGeometry.field_n = SpriteGeometry.field_n - ChatMessage.field_a;
          }
          var2_int = -1;
          if (null == TextLayout.field_b) {
            if (null != SecondaryNodeDeque.field_e) {
              var2_int = SecondaryNodeDeque.field_e.length;
            }
          } else {
            var2_int = TextLayout.field_b.length;
          }
          if (var2_int != -1) {
            boolean decompiledFrameRemainder0 = true;
            if (LabeledWidgetContainer.field_A < ChatMessage.field_o) {
              LabeledWidgetContainer.field_A = LabeledWidgetContainer.field_A + 1;
              if (LabeledWidgetContainer.field_A > ChatMessage.field_b && (null == TextLayout.field_b ||
                TextLayout.field_b[Turret.field_m] == null)) {
                LabeledWidgetContainer.field_A = LabeledWidgetContainer.field_A - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (ChatMessage.field_o <= LabeledWidgetContainer.field_A &&
                  null == TextLayout.field_b[(1 + Turret.field_m) % var2_int]) {
                  LabeledWidgetContainer.field_A = LabeledWidgetContainer.field_A - 1;
                }
              }
            }
            if (LabeledWidgetContainer.field_A >= ChatMessage.field_o) {
              MidiPcmStream.field_u = Turret.field_m;
              if (!ClientNetworkPump.field_b) {
                Turret.field_m = Turret.field_m - 1;
                if (Turret.field_m < 0) {
                  Turret.field_m = Turret.field_m + var2_int;
                }
              } else {
                Turret.field_m = Turret.field_m + 1;
                if (Turret.field_m >= var2_int) {
                  Turret.field_m = Turret.field_m - var2_int;
                }
              }
              LabeledWidgetContainer.field_A = LabeledWidgetContainer.field_A - ChatMessage.field_o;
            }
            if (ChatMessage.field_b < LabeledWidgetContainer.field_A) {
              ClientNetworkPump.field_b = true;
            }
          }
          if (null != MembershipBenefitsScreen.field_b) {
            var3 = 357 - MembershipBenefitsScreen.field_b.field_t / 2;
            var4 = 0;
            if (ChatAndAccountNameSupport.field_e != 0 &&
              MeshProjectionSupport.field_c > var3 &&
              MeshProjectionSupport.field_c < MembershipBenefitsScreen.field_b.field_k + var3) {
              if (269 - MembershipBenefitsScreen.field_b.field_o < AccountCreationResultPanel.field_fb &&
                AccountCreationResultPanel.field_fb < 269) {
                LabeledWidgetContainer.field_A = ChatMessage.field_o;
                ClientNetworkPump.field_b = false;
                var4 = 1;
              }
              if (AccountCreationResultPanel.field_fb > 586 &&
                MembershipBenefitsScreen.field_b.field_o + 586 > AccountCreationResultPanel.field_fb) {
                LabeledWidgetContainer.field_A = ChatMessage.field_o;
                ClientNetworkPump.field_b = true;
                var4 = 1;
              }
            }
            if (var4 == 0 &&
              LabeledWidgetContainer.field_A > ChatMessage.field_b &&
              DiskCacheWorker.field_d > var3 &&
              MembershipBenefitsScreen.field_b.field_k + var3 > DiskCacheWorker.field_d) {
              if (AccountNameAndSpriteSupport.field_a > 269 - MembershipBenefitsScreen.field_b.field_o &&
                AccountNameAndSpriteSupport.field_a < 269) {
                LabeledWidgetContainer.field_A = ChatMessage.field_b;
              }
              if (AccountNameAndSpriteSupport.field_a > 586 &&
                MembershipBenefitsScreen.field_b.field_o + 586 > AccountNameAndSpriteSupport.field_a) {
                LabeledWidgetContainer.field_A = ChatMessage.field_b;
              }
            }
          }
          if (param0) {
            ArchiveRequest.field_k.updatePointerSelection(MembershipAndSupportLinks.findMembershipButtonAt(24316, AccountCreationResultPanel.field_fb, MeshProjectionSupport.field_c), -1, MembershipAndSupportLinks.findMembershipButtonAt(24316, AccountNameAndSpriteSupport.field_a, DiskCacheWorker.field_d));
            if (ArchiveRequest.field_k.isActivationRequested((byte) -1)) {
              if (ArchiveRequest.field_k.field_h == 0) {
                stackIn_60_0 = 3;
                return stackIn_60_0;
              }
              if (ArchiveRequest.field_k.field_h == 1) {
                stackIn_64_0 = 2;
                return stackIn_64_0;
              }
            }
            while (WeightedCacheEntry.pollKeyboardEvent(32722)) {
              ArchiveRequest.field_k.handleArrowNavigation(27163, 0);
              if (ArchiveRequest.field_k.isActivationRequested((byte) -1)) {
                if (ArchiveRequest.field_k.field_h == 0) {
                  stackIn_71_0 = 3;
                  return stackIn_71_0;
                }
                if (ArchiveRequest.field_k.field_h == 1) {
                  stackIn_75_0 = 1;
                  return stackIn_75_0;
                }
              }
              if (13 != RegistrationAgreementPane.field_K) {
                continue;
              }
              stackIn_79_0 = 1;
              return stackIn_79_0;
            }
          }
          stackIn_81_0 = 0;
          return stackIn_81_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var2), "wd.E(" + param0 + ',' + param1 + ')');
        }
    }

    private final void invalidateMeshBounds(byte param0) {
        this.field_O = false;
        if (param0 > -41) {
          this.field_F = 88;
        }
    }

    final static FullscreenFocusCanvas createFullscreenCanvas(int param0, byte param1, int param2, int param3, PlatformTaskDispatcher param4, int param5) {
        java.awt.Frame var6 = null;
        RuntimeException var6_ref = null;
        FullscreenFocusCanvas var7 = null;
        PlatformTaskDispatcher var8 = null;
        java.awt.Frame var9 = null;
        FullscreenFocusCanvas stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var9 = FullscreenAndDialogSupport.openFullscreenFrame(param5, param2, param3, -1, param0, param4);
          var6 = var9;
          if (param1 <= 34) {
            var8 = (PlatformTaskDispatcher) null;
            StartupMesh.createFullscreenCanvas(23, (byte) -51, 117, 29, (PlatformTaskDispatcher) null, -42);
          }
          if (var9 == null) {
            return null;
          }
          var7 = new FullscreenFocusCanvas();
          var7.field_c = var9;
          var7.field_c.add((java.awt.Component) ((Object) var7));
          var7.setBounds(0, 0, param5, param0);
          var7.addFocusListener(var7);
          var7.requestFocus();
          stackIn_6_0 = var7;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_9_0 = var6_ref;
          stackIn_9_1 = new StringBuilder().append("wd.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param5).append(')').toString());
        }
    }

    final void scaleVertices(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = OrbDefence.field_D ? 1 : 0;
        for (var6 = 0; var6 < this.field_c; var6++) {
          this.field_R[var6] = (short)(this.field_R[var6] * param1 / param4);
          this.field_x[var6] = (short)(param2 * this.field_x[var6] / param4);
          this.field_Q[var6] = (short)(param3 * this.field_Q[var6] / param4);
        }
        this.invalidateMeshBounds((byte) -77);
        if (param0 != 3940) {
          this.field_v = -12;
        }
    }

    final void translateVertices(byte param0, int param1, int param2, int param3) {
        int var5 = 0;
        int var6 = OrbDefence.field_D ? 1 : 0;
        for (var5 = 0; this.field_c > var5; var5++) {
          this.field_R[var5] = (short)(this.field_R[var5] + param3);
          this.field_x[var5] = (short)(this.field_x[var5] + param1);
          this.field_Q[var5] = (short)(this.field_Q[var5] + param2);
        }
        if (param0 != 7) {
          this.field_P = 39;
        }
        this.invalidateMeshBounds((byte) -64);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 63) {
          return;
        }
        field_k = null;
        field_D = null;
        field_C = null;
        field_o = null;
        field_p = null;
    }

    final void computeMeshBoundsIfNeeded(int param0) {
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
        var12 = OrbDefence.field_D ? 1 : 0;
        if (this.field_O) {
          return;
        }
        this.field_O = true;
        var2 = 32767;
        var3 = 32767;
        var4 = 32767;
        var5 = -32768;
        var6 = -32768;
        if (param0 != 2) {
          this.field_f = (int[]) null;
        }
        var7 = -32768;
        for (var8 = 0; this.field_c > var8; var8++) {
          var9 = this.field_R[var8];
          var10 = this.field_x[var8];
          var11 = this.field_Q[var8];
          if (var5 < var9) {
            var5 = var9;
          }
          if (var9 < var2) {
            var2 = var9;
          }
          if (var10 < var3) {
            var3 = var10;
          }
          if (var10 > var6) {
            var6 = var10;
          }
          if (var11 > var7) {
            var7 = var11;
          }
          if (var11 < var4) {
            var4 = var11;
          }
        }
        this.field_v = var4;
        this.field_z = var7;
        this.field_F = var6;
        this.field_P = var2;
        this.field_J = var3;
        this.field_d = var5;
    }

    StartupMesh() {
        this.field_m = (byte) 0;
        this.field_O = false;
    }

    static {
        field_k = "Username: ";
        field_D = new int[]{2, 1, 2, 5, 3, 3, 3, 5, 10, 1, 1, 2, 2, 1, 2, 5, 10, 1, 2, 2, 2, 5, 2, 1};
        field_o = new int[9];
    }
}
