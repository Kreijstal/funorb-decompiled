/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NanoFrameTimer extends FrameTimer {
    private long[] field_i;
    private long field_m;
    private long field_p;
    private long field_h;
    static String field_j;
    private int field_o;
    static String field_n;
    private int field_l;
    static String field_k;

    private final long sampleElapsedNanos(byte param0) {
        int var9 = 0;
        int var10 = Confined.field_J ? 1 : 0;
        int var6 = -30 % ((-28 - param0) / 63);
        long var2 = System.nanoTime();
        long var4 = -this.field_h + var2;
        this.field_h = var2;
        if (var4 > -5000000000L &&
          5000000000L > var4) {
          this.field_i[this.field_o] = var4;
          this.field_o = (1 + this.field_o) % 10;
          if (this.field_l < 1) {
            this.field_l = this.field_l + 1;
          }
        }
        long var7 = 0L;
        for (var9 = 1; var9 <= this.field_l; var9++) {
          var7 = var7 + this.field_i[(10 + (this.field_o - var9)) % 10];
        }
        return var7 / (long)this.field_l;
    }

    final int advanceTicks(int param0, long param1) {
        int var4;
        int var5;
        var5 = Confined.field_J ? 1 : 0;
        if (param0 != -25) {
          return -74;
        }
        if (this.field_m < this.field_p) {
          this.field_h = this.field_h + (-this.field_m + this.field_p);
          this.field_m = this.field_m + (this.field_p - this.field_m);
          this.field_p = this.field_p + param1;
          return 1;
        }
        var4 = 0;
        do {
          this.field_p = this.field_p + param1;
          var4++;
        } while (var4 < 10 &&
          this.field_p < this.field_m);
        if (this.field_p < this.field_m) {
          this.field_p = this.field_m;
        }
        return var4;
    }

    final long getDelayMillis(int param0) {
        if (param0 != 10) {
          field_n = (String) null;
        }
        this.field_m = this.field_m + this.sampleElapsedNanos((byte) 105);
        if (this.field_m < this.field_p) {
          return (this.field_p - this.field_m) / 1000000L;
        }
        return 0L;
    }

    public static void clearStaticReferences(int param0) {
        field_j = null;
        field_n = null;
        int var1 = 23 % ((param0 - 49) / 55);
        field_k = null;
    }

    final static void openGameOverlayMenu(int param0, boolean param1, byte param2) {
        int stackIn_58_0 = 0;
        int stackIn_61_0 = 0;
        String[] stackIn_68_0 = null;
        int stackIn_68_1 = 0;
        String stackIn_69_2 = null;
        String[] stackIn_74_0 = null;
        int stackIn_74_1 = 0;
        String stackIn_75_2 = null;
        int stackIn_88_0 = 0;
        String stackIn_88_1 = null;
        boolean stackIn_89_2 = false;
        int stackIn_113_0 = 0;
        int stackIn_114_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var9 = Confined.field_J ? 1 : 0;
        try {
          FaceNormal.field_a = param0;
          AccountServiceResult.field_h = true;
          if (FaceNormal.field_a == 0) {
            var3_int = ClientTimeAndListSupport.wrapTextToBalancedLines(PlayerEnergyBolt.field_cb, 69, AccountNameDecodingSupport.field_c, AnimationArchiveAndDialogResources.field_e, CanvasHostSupport.field_a);
            var4 = 3 + var3_int;
            ByteArrayPoolSupport.field_c = new String[var4];
            LabeledWidgetContainer.field_T = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              LabeledWidgetContainer.field_T[var5] = -1;
            }
            ClusterMine.field_ab = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              ByteArrayPoolSupport.field_c[var5] = PlayerEnergyBolt.field_cb[var5];
            }
            ByteArrayPoolSupport.field_c[var4 - 3] = "";
            ByteArrayPoolSupport.field_c[-2 + var4] = DialogFrameAndTextSupport.field_e;
            LabeledWidgetContainer.field_T[var4 - 2] = 0;
            ClusterMine.field_ab[0] = 4;
            ByteArrayPoolSupport.field_c[var4 - 1] = DropTargetWidgetContainer.field_J;
            LabeledWidgetContainer.field_T[var4 - 1] = 1;
            ClusterMine.field_ab[1] = 5;
          } else if (FaceNormal.field_a == 1) {
            var3_int = ClientTimeAndListSupport.wrapTextToBalancedLines(PlayerEnergyBolt.field_cb, 21, AccountNameDecodingSupport.field_c, AnimationArchiveAndDialogResources.field_e, CanvasHostSupport.field_a);
            var4 = var3_int + 2;
            LabeledWidgetContainer.field_T = new int[var4];
            ByteArrayPoolSupport.field_c = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              LabeledWidgetContainer.field_T[var5] = -1;
            }
            ClusterMine.field_ab = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              ByteArrayPoolSupport.field_c[var5] = PlayerEnergyBolt.field_cb[var5];
            }
            ByteArrayPoolSupport.field_c[-2 + var4] = "";
            ByteArrayPoolSupport.field_c[var4 - 1] = DropTargetWidgetContainer.field_J;
            LabeledWidgetContainer.field_T[-1 + var4] = 0;
            ClusterMine.field_ab[0] = 5;
          } else if (FaceNormal.field_a != 2) {
            if (3 == FaceNormal.field_a) {
              if (AccountDialogState.field_d.privilegedTasksEnabled) {
                var3_int = ClientTimeAndListSupport.wrapTextToBalancedLines(PlayerEnergyBolt.field_cb, 106, ImageProducerRasterBuffer.field_n, AnimationArchiveAndDialogResources.field_e, CanvasHostSupport.field_a);
              } else {
                var3_int = ClientTimeAndListSupport.wrapTextToBalancedLines(PlayerEnergyBolt.field_cb, -113, IntrusiveNodeHashTable.field_d, AnimationArchiveAndDialogResources.field_e, CanvasHostSupport.field_a);
              }
              var4 = 2 + var3_int;
              LabeledWidgetContainer.field_T = new int[var4];
              ByteArrayPoolSupport.field_c = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                LabeledWidgetContainer.field_T[var5] = -1;
              }
              ClusterMine.field_ab = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                ByteArrayPoolSupport.field_c[var5] = PlayerEnergyBolt.field_cb[var5];
              }
              ByteArrayPoolSupport.field_c[var4 - 2] = "";
              ByteArrayPoolSupport.field_c[var4 - 1] = DropTargetWidgetContainer.field_J;
              LabeledWidgetContainer.field_T[var4 - 1] = 0;
              ClusterMine.field_ab[0] = 5;
            } else if (FaceNormal.field_a == 4) {
              var3_int = ClientTimeAndListSupport.wrapTextToBalancedLines(PlayerEnergyBolt.field_cb, 118, ProgressSubmissionRequest.field_s, AnimationArchiveAndDialogResources.field_e, CanvasHostSupport.field_a);
              var4 = 2 + var3_int;
              LabeledWidgetContainer.field_T = new int[var4];
              ByteArrayPoolSupport.field_c = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                LabeledWidgetContainer.field_T[var5] = -1;
              }
              ClusterMine.field_ab = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                ByteArrayPoolSupport.field_c[var5] = PlayerEnergyBolt.field_cb[var5];
              }
              ByteArrayPoolSupport.field_c[-2 + var4] = "";
              ByteArrayPoolSupport.field_c[-1 + var4] = DropTargetWidgetContainer.field_J;
              LabeledWidgetContainer.field_T[-1 + var4] = 0;
              ClusterMine.field_ab[0] = 5;
            } else {
              if (FaceNormal.field_a != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = ClientTimeAndListSupport.wrapTextToBalancedLines(PlayerEnergyBolt.field_cb, -120, StageDirector.field_A, AnimationArchiveAndDialogResources.field_e, CanvasHostSupport.field_a);
              var4 = 3 + var3_int;
              LabeledWidgetContainer.field_T = new int[var4];
              ByteArrayPoolSupport.field_c = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                LabeledWidgetContainer.field_T[var5] = -1;
              }
              ClusterMine.field_ab = new int[2];
              for (var5 = 0; var3_int > var5; var5++) {
                ByteArrayPoolSupport.field_c[var5] = PlayerEnergyBolt.field_cb[var5];
              }
              ByteArrayPoolSupport.field_c[var4 - 3] = "";
              ByteArrayPoolSupport.field_c[-2 + var4] = SecondaryNodeDequeIterator.field_a;
              LabeledWidgetContainer.field_T[-2 + var4] = 0;
              ClusterMine.field_ab[0] = 3;
              ByteArrayPoolSupport.field_c[-1 + var4] = DropTargetWidgetContainer.field_J;
              LabeledWidgetContainer.field_T[var4 - 1] = 1;
              ClusterMine.field_ab[1] = 5;
            }
          } else {
            var3_int = ClientTimeAndListSupport.wrapTextToBalancedLines(PlayerEnergyBolt.field_cb, 58, CheckboxRenderer.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, IndexedSpriteState.field_j, 1177), AnimationArchiveAndDialogResources.field_e, CanvasHostSupport.field_a);
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(PlayerEnergyBolt.field_cb[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            PacketAndLoadingSupport.field_d = new String[var4];
            ArrayBlockSupport.copyObjectRange(PlayerEnergyBolt.field_cb, 0, PacketAndLoadingSupport.field_d, 0, var4);
            EntityMotionSnapshot.field_d = new String[-var4 + var3_int - 1];
            ArrayBlockSupport.copyObjectRange(PlayerEnergyBolt.field_cb, 1 + var4, EntityMotionSnapshot.field_d, 0, -1 - var4 + var3_int);
            var3_int = ClientTimeAndListSupport.wrapTextToBalancedLines(PlayerEnergyBolt.field_cb, 112, CheckboxRenderer.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, AudioAndDisplayResourceSupport.field_d, 1177), AnimationArchiveAndDialogResources.field_e, CanvasHostSupport.field_a);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(PlayerEnergyBolt.field_cb[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            UiWidget.field_s = new String[var4];
            ArrayBlockSupport.copyObjectRange(PlayerEnergyBolt.field_cb, 0, UiWidget.field_s, 0, var4);
            ArchiveProvider.field_e = new String[-var4 + (var3_int - 1)];
            ArrayBlockSupport.copyObjectRange(PlayerEnergyBolt.field_cb, var4 + 1, ArchiveProvider.field_e, 0, -var4 + var3_int - 1);
            if (UiWidget.field_s.length > PacketAndLoadingSupport.field_d.length) {
              stackIn_58_0 = UiWidget.field_s.length;
            } else {
              stackIn_58_0 = PacketAndLoadingSupport.field_d.length;
            }
            var5 = stackIn_58_0;
            if (ArchiveProvider.field_e.length > EntityMotionSnapshot.field_d.length) {
              stackIn_61_0 = ArchiveProvider.field_e.length;
            } else {
              stackIn_61_0 = EntityMotionSnapshot.field_d.length;
            }
            var6 = stackIn_61_0;
            var7 = var5 + 7 + var6;
            LabeledWidgetContainer.field_T = new int[var7];
            ByteArrayPoolSupport.field_c = new String[var7];
            for (var8 = 0; var7 > var8; var8++) {
              LabeledWidgetContainer.field_T[var8] = -1;
            }
            ByteArrayPoolSupport.field_c[1] = AccountServiceResult.field_d;
            ClusterMine.field_ab = new int[2];
            LabeledWidgetContainer.field_T[1] = 0;
            ByteArrayPoolSupport.field_c[0] = StartupAndHudText.field_d;
            LabeledWidgetContainer.field_T[3] = 1;
            ClusterMine.field_ab[1] = 2;
            ByteArrayPoolSupport.field_c[2] = LightningArc.field_mb;
            ByteArrayPoolSupport.field_c[5] = "";
            ByteArrayPoolSupport.field_c[4] = LoginCredentials.field_c;
            ByteArrayPoolSupport.field_c[3] = PcmOutputWorker.field_i;
            ClusterMine.field_ab[0] = 5;
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_68_0 = ByteArrayPoolSupport.field_c;
              stackIn_68_1 = 6 + var8Lifetime2;
              if (var8Lifetime2 + (UiWidget.field_s.length - var5) < 0) {
                stackIn_69_2 = "";
              } else {
                stackIn_69_2 = UiWidget.field_s[-var5 + var8Lifetime2 + UiWidget.field_s.length];
              }
              stackIn_68_0[stackIn_68_1] = stackIn_69_2;
            }
            ByteArrayPoolSupport.field_c[var5 + 6] = null;
            LabeledWidgetContainer.field_T[6 + var5] = -2;
            for (var8Lifetime3 = 0; var6 > var8Lifetime3; var8Lifetime3++) {
              stackIn_74_0 = ByteArrayPoolSupport.field_c;
              stackIn_74_1 = var8Lifetime3 + (var5 + 7);
              if (ArchiveProvider.field_e.length <= var8Lifetime3) {
                stackIn_75_2 = "";
              } else {
                stackIn_75_2 = ArchiveProvider.field_e[var8Lifetime3];
              }
              stackIn_74_0[stackIn_74_1] = stackIn_75_2;
            }
            DequeWidgetContainer.field_M = ClientTimeAndListSupport.correctedCurrentTimeMillis(-3);
          }
          SkeletalAnimationRig.field_q.field_k = ClusterMine.field_ab.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; ByteArrayPoolSupport.field_c.length > var4Lifetime1; var4Lifetime1++) {
            stackIn_88_0 = -3;
            stackIn_88_1 = ByteArrayPoolSupport.field_c[var4Lifetime1];
            stackIn_89_2 = !(0 > LabeledWidgetContainer.field_T[var4Lifetime1]);
            var5Lifetime1 = PowerUpPickup.measureMenuTextWidth(stackIn_88_0, stackIn_88_1, stackIn_89_2);
            if (var3_intLifetime1 < var5Lifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (2 == FaceNormal.field_a) {
            var10 = PacketAndLoadingSupport.field_d;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var5Lifetime2 < var10.length; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = PowerUpPickup.measureMenuTextWidth(-3, var11, false);
              if (var3_intLifetime1 < var7Lifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = EntityMotionSnapshot.field_d;
            for (var5Lifetime2Lifetime1 = 0; var5Lifetime2Lifetime1 < var4_ref_String__Lifetime1.length; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = PowerUpPickup.measureMenuTextWidth(-3, var12, false);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          AccountCreationResultPanel.field_Eb = -(var3_intLifetime1 >> 1) + (var3_intLifetime1 + StandardContentDialog.field_vb);
          if (param2 >= -94) {
            return;
          }
          InputAndContactSupport.field_b = SkeletalAnimationRig.field_q.field_k * (SocketConnector.field_d + IndexedSpriteLoader.field_b << 1);
          StandardContentDialog.field_sb = -(var3_intLifetime1 >> 1) + StandardContentDialog.field_vb;
          for (var4Lifetime2 = 0; var4Lifetime2 < ByteArrayPoolSupport.field_c.length; var4Lifetime2++) {
            stackIn_113_0 = InputAndContactSupport.field_b;
            if (LabeledWidgetContainer.field_T[var4Lifetime2] < 0) {
              stackIn_114_1 = ChargeCannonProjectile.field_bb;
            } else {
              stackIn_114_1 = BasicMine.field_Z;
            }
            InputAndContactSupport.field_b = stackIn_113_0 + stackIn_114_1;
          }
          HudAndOverlayLayoutResources.field_c = BytePayloadReadRequest.field_q - (InputAndContactSupport.field_b >> 1);
          CachedArchiveSource.field_l = new int[ByteArrayPoolSupport.field_c.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = HudAndOverlayLayoutResources.field_c;
          while (var4Lifetime3 < ByteArrayPoolSupport.field_c.length) {
            var6Lifetime1 = LabeledWidgetContainer.field_T[var4Lifetime3];
            if (var6Lifetime1 < 0) {
              var5Lifetime3 = var5Lifetime3 + ChargeCannonProjectile.field_bb;
            } else {
              var7Lifetime2 = PowerUpPickup.measureMenuTextWidth(-3, ByteArrayPoolSupport.field_c[var4Lifetime3], true);
              var5Lifetime3 = var5Lifetime3 + IndexedSpriteLoader.field_b;
              var8Lifetime1 = StandardContentDialog.field_vb - (var7Lifetime2 >> 1);
              CachedArchiveSource.field_l[var4Lifetime3] = new int[4];
              CachedArchiveSource.field_l[var4Lifetime3][0] = var8Lifetime1 - GameEffectAndFrameSupport.field_g;
              CachedArchiveSource.field_l[var4Lifetime3][1] = var5Lifetime3;
              CachedArchiveSource.field_l[var4Lifetime3][2] = (GameEffectAndFrameSupport.field_g << 1) + var7Lifetime2;
              var5Lifetime3 = var5Lifetime3 + (BasicMine.field_Z + IndexedSpriteLoader.field_b + (SocketConnector.field_d << 1));
              CachedArchiveSource.field_l[var4Lifetime3][3] = (SocketConnector.field_d << 1) + BasicMine.field_Z;
            }
            var4Lifetime3++;
          }
          if (2 != FaceNormal.field_a) {
            SkeletalAnimationRig.field_q.initializeSelection(param1, 0, 0, MenuHitAndAudioSupport.findMenuActionAtPointer(0, IndexedSpriteState.field_l, RadialSelectorWidget.field_R));
          } else {
            SkeletalAnimationRig.field_q.initializeSelection(param1, 0, -1, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var3), "q.E(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    NanoFrameTimer() {
        this.field_i = new long[10];
        this.field_h = 0L;
        this.field_m = 0L;
        this.field_p = 0L;
        this.field_o = 0;
        this.field_l = 1;
        this.field_m = System.nanoTime();
        this.field_p = System.nanoTime();
    }

    final void resetTiming(byte param0) {
        this.field_h = 0L;
        if (this.field_p > this.field_m) {
          this.field_m = this.field_m + (-this.field_m + this.field_p);
        }
        if (param0 != 31) {
          this.resetTiming((byte) -34);
        }
    }

    static {
        field_n = "Extra life";
        field_k = "Or <col=FFFFFF>click on the game</col> for mouse control (see next page).";
    }
}
