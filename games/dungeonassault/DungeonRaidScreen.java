/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class DungeonRaidScreen extends DungeonAssaultScreen {
    static String[] field_A;
    private boolean field_w;
    static RgbSprite field_S;
    CombatState field_Y;
    static String field_F;
    static String field_V;
    private int field_H;
    private ButtonSelectionGroup field_M;
    private int field_I;
    private int[] field_P;
    private MultiStateSpriteButton field_O;
    private int field_s;
    private int field_u;
    private String field_E;
    private Raider field_y;
    private boolean field_v;
    private int field_C;
    private RaiderSelectionWidget[] field_z;
    private String field_W;
    private int[] field_U;
    private boolean field_Q;
    private MultiStateSpriteButton field_N;
    private MultiStateSpriteButton field_r;
    private TexturedTitleSprite field_x;
    private IntrusiveDeque field_B;
    private int field_G;
    private MultiStateSpriteButton field_J;
    private DungeonViewport field_R;
    private IntrusiveDeque field_T;
    private MultiStateSpriteButton field_t;
    PcmSampleStream field_D;
    private int field_X;
    PcmSampleStream field_L;
    private MultiStateSpriteButton field_K;

    final void requestHoardTreasureTheft(int param0, int param1) {
        if (this.field_w) {
          if (!this.tryStartRaidActionCooldown(26)) {
            return;
          }
          DungeonRoomType.field_B.writeCipheredByte((byte) -97, 69);
          DungeonRoomType.field_B.writeShort(param0, -94);
          return;
        }
        RaidActionResult var3 = this.field_Y.resolveHoardGoldTheft(this.field_Y.field_o, DungeonProfileState.field_d.field_N, param1 ^ 18900, param0, this.field_Y.field_y);
        var3.field_c.position = 0;
        if (param1 != 69) {
          this.field_E = (String) null;
        }
        this.applyHoardRaidResponse(true, var3.field_c, param1 + 53);
    }

    private final void beginRaiderAbility(byte param0, Raider param1) {
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        PacketBuffer var4 = null;
        int var5 = 0;
        int var6 = 0;
        var6 = DungeonAssault.field_K;
        try {
          var3_int = param1.field_n.field_s;
          this.field_I = -1;
          this.field_G = -1;
          var5 = 23 % ((param0 + 15) / 45);
          this.field_y = param1;
          var4 = new PacketBuffer(1);
          var4.writeByte(6, param1.field_j);
          if (LayeredWidgetTreeNode.field_lc != var3_int &&
            var3_int != LayeredWidgetTreeNode.field_Gb &&
            LayeredWidgetTreeNode.field_Wb != var3_int &&
            var3_int != LayeredWidgetTreeNode.field_Pb) {
            if (var3_int == LayeredWidgetTreeNode.field_fc) {
              this.setRaidMessage(QueuedAchievementQuery.field_i, -8963);
              return;
            }
            if (LayeredWidgetTreeNode.field_Jb == var3_int) {
              this.setRaidMessage(ArchiveNetworkClient.field_r, -8963);
              return;
            }
            if (LayeredWidgetTreeNode.field_pc == var3_int) {
              this.setRaidMessage(QueuedGameServiceRequest.field_i, -8963);
              return;
            }
            if (var3_int == LayeredWidgetTreeNode.field_Mb) {
              this.setRaidMessage(RaidActionResult.field_b, -8963);
              return;
            }
            if (LayeredWidgetTreeNode.field_dc != var3_int &&
              LayeredWidgetTreeNode.field_Nb != var3_int) {
              if (LayeredWidgetTreeNode.field_nc == var3_int) {
                this.setRaidMessage(NetworkArchiveRequest.field_F, -8963);
                return;
              }
              if (LayeredWidgetTreeNode.field_Ib == var3_int) {
                this.setRaidMessage(GameRequestBuffers.field_g, -8963);
                return;
              }
              if (var3_int == LayeredWidgetTreeNode.field_Zb) {
                this.setRaidMessage(WeightedCacheEntry.field_D, -8963);
                return;
              }
              if (var3_int == LayeredWidgetTreeNode.field_Lb) {
                this.setRaidMessage(RaidRankingsQueue.field_c, -8963);
                return;
              }
              if (var3_int == LayeredWidgetTreeNode.field_Ub) {
                this.setRaidMessage(MarkerSliderWidget.field_P, -8963);
                this.field_b = (DungeonModalDialog) ((Object) new DungeonStatAllocationDialog(param1.field_n.field_F.toUpperCase(), param1.field_e + param1.field_g, param1.field_n.field_m, param1.field_e));
                return;
              }
              this.field_y = null;
              this.refreshRaidPhaseMessage(27989);
              return;
            }
            this.setRaidMessage(StableScreenAssets.field_c, -8963);
            return;
          }
          this.playRaiderActionSound(param1, true);
          this.submitRaiderAbility(var4, 114);
          this.field_y = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_32_0 = var3;
          stackIn_32_1 = new StringBuilder().append("go.IC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    final static void serviceAudioAndPruneFinishedSounds(byte param0) {
        SoundEffectHandle var1 = null;
        int var2 = DungeonAssault.field_K;
        SoundEffectHandle var1Lifetime1;
        try {
          if (param0 != 14) {
            field_A = (String[]) null;
          }
          DecodedSpritePixelBuffers.field_n.serviceOutput();
          AchievementIconEntry.field_n.serviceOutput();
          IsometricDungeonViewport.field_r = IsometricDungeonViewport.field_r - 1;
          if (IsometricDungeonViewport.field_r == 0) {
            IsometricDungeonViewport.field_r = 200;
            var1 = (SoundEffectHandle) (IntroSequenceScreen.field_v.beginBackward(-24172));
            while (var1 != null) {
              if (!var1.field_o.isLinked(-62)) {
                var1.unlink(false);
              }
              var1 = (SoundEffectHandle) (IntroSequenceScreen.field_v.nextBackward(param0 ^ 10));
            }
            if (DraggableWidgetContainer.field_F != null) {
              var1Lifetime1 = (SoundEffectHandle) (DraggableWidgetContainer.field_F.beginBackward(-24172));
              while (var1Lifetime1 != null) {
                if (!var1Lifetime1.field_o.isLinked(-67)) {
                  var1Lifetime1.unlink(false);
                }
                var1Lifetime1 = (SoundEffectHandle) (DraggableWidgetContainer.field_F.nextBackward(4));
              }
            }
          }
          if (null != LayeredWidgetTreeNode.field_Xb &&
            !LayeredWidgetTreeNode.field_Xb.isMidiReady((byte) -124)) {
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "go.JC(" + param0 + ')');
        }
    }

    private final void playRoomActivation(byte param0, DungeonTileState param1) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 < 16) {
            this.field_y = (Raider) null;
          }
          if (null != param1.field_h.field_u) {
            param1.field_c.playOnceThenIdle(29, param1.field_h.field_u);
          }
          if (null != param1.field_h.field_x) {
            DungeonImageButton.playDungeonSoundEffect(64, param1.field_h.field_x);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("go.AC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final void initializeScreen(boolean param0) {
        RaidMusicPlayback.transitionMusicWithVolume(64, RaidPresentationResources.field_Lb, true, true);
    }

    final void createRaidBoardView(byte param0) {
        if (!DungeonViewSettings.field_Lb) {
          this.field_R = (DungeonViewport) ((Object) new IsometricDungeonViewport(this, 320, 210));
        } else {
          this.field_R = (DungeonViewport) ((Object) new OverheadDungeonViewport(this, 320, 240));
        }
        int var2 = 43 / ((param0 + 18) / 47);
    }

    private final void submitCombatStrategy(int param0, int param1) {
        int var7 = 0;
        int var9;
        int stackIn_27_0 = 0;
        RaidActionResult stackIn_31_0 = null;
        int var3;
        int var4;
        int var5_int;
        RaidActionResult var5;
        Raider[] var6;
        Raider var8;
        var9 = DungeonAssault.field_K;
        if (this.field_w) {
          if (!this.tryStartRaidActionCooldown(6)) {
            return;
          }
          if (param1 == 2) {
            DungeonRoomType.field_B.writeCipheredByte((byte) -117, 67);
          } else {
            if (param1 == 1) {
              DungeonRoomType.field_B.writeCipheredByte((byte) -125, 66);
            } else {
              DungeonRoomType.field_B.writeCipheredByte((byte) -124, 65);
            }
          }
          return;
        }
        var3 = this.field_Y.field_B;
        var4 = 0;
        if (param0 > -102) {
          this.field_s = 112;
        }
        if (ByteArrayPoolSupport.field_g) {
          var5_int = 0;
          var6 = this.field_Y.field_A;
          for (var7 = 0; var6.length > var7; var7++) {
            var8 = var6[var7];
            if (var8 != null &&
              (var8.field_o & 6) == 0) {
              var5_int++;
            }
          }
          stackIn_27_0 = (1 != var5_int) ? 0 : 1;
          var4 = stackIn_27_0;
        }
        if (var4 == 0) {
          stackIn_31_0 = this.field_Y.resolveTargetRoomAction((byte) 121, param1);
        } else {
          stackIn_31_0 = this.field_Y.resolveSingleRaiderRoomAction(-94, param1);
        }
        var5 = stackIn_31_0;
        var5.field_c.position = 0;
        this.showRoomEncounterResult(true, var5.field_c, var3, 4743);
        return;
    }

    private final void revealRaidEntranceAndShowSetup(int param0) {
        if (!this.field_Y.field_p.isBitSet(24, (byte) 115)) {
          this.resetDungeonTileAnimation(false, 24);
        }
        this.field_Y.enterDungeonRoom(this.field_Y.field_u, true, 24);
        this.field_Y.setCombatMode(false, 64);
        int var2 = 72 / ((param0 - 17) / 53);
        this.setRaidMessage(SocketConnector.field_c, -8963);
        this.field_b = (DungeonModalDialog) ((Object) new RaidSetupAndResultsDialog(this));
    }

    public static void clearRaidScreenGlobals(int param0) {
        field_A = null;
        field_F = null;
        if (param0 != 10) {
          DungeonRaidScreen.serviceAudioAndPruneFinishedSounds((byte) -114);
        }
        field_V = null;
        field_S = null;
    }

    private final void playTileActionEffects(DungeonTileState param0, int param1) {
        try {
          if (param0.field_h.field_m != null) {
            param0.field_c.startAnimation(RaidRankingsQueue.field_h, param0.field_h.field_m, -10872);
          }
          if (null != param0.field_h.field_p) {
            DungeonImageButton.playDungeonSoundEffect(64, param0.field_h.field_p);
          }
          int var3_int = 51 % ((param1 + 47) / 49);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "go.UB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void buildRaidBackground(boolean param0) {
        int var2_int = 0;
        int var3 = 0;
        Raider[] var2;
        Raider var4;
        int var5;
        Raider[] var6;
        var5 = DungeonAssault.field_K;
        super.initializeScreen(param0);
        ArchiveLoadStep.clearDungeonAnimationFrameCaches((byte) 98);
        for (var2_int = 0; var2_int < 6; var2_int++) {
          DungeonWidgetContainer.field_I[var2_int] = 110 - ChatMessage.field_b.field_H * (var2_int * 4) / 3;
        }
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_e);
        DungeonRaidScreen.tintPanelWithRadialLight(this.field_e, 0, 0, 640, 480, 320, 240);
        PasswordValidator.drawShadedRaidPanel(82, 82, 398, 336, 152);
        PasswordValidator.drawShadedRaidPanel(118, 72, 408, 185, 0);
        PasswordValidator.drawShadedRaidPanel(57, 72, 408, 185, 455);
        ArchiveRequest.drawVerticalFrameStrip(32, true, 164, 106, 8);
        ArchiveRequest.drawVerticalFrameStrip(32, true, 468, 115, 8);
        ArchiveRequest.drawVerticalFrameStrip(352, true, 32, -39, 48);
        ArchiveRequest.drawVerticalFrameStrip(352, true, 600, 103, 48);
        ArchiveSourceManager.tileSpriteInClippedRectangle((byte) -99, 352, 48, WidgetStyle.field_b, 0, 32);
        ArchiveSourceManager.tileSpriteInClippedRectangle((byte) -113, 352, 48, WidgetStyle.field_b, 608, 32);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 0, (byte) 118);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 40, (byte) 65);
        RaidTargetSelectionState.drawTiledHorizontalFrame(200, 2, -14561, 0, 0, 400);
        RaidTargetSelectionState.drawTiledHorizontalFrame(200, 0, -14561, 2, 440, 400);
        RaidTargetSelectionState.drawTiledHorizontalFrame(360, 2, -14561, 2, 140, 390);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(17, 185, 72, 408);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(111, 447, 72, 408);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(76, 144, 2, 398);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(-99, 488, 2, 398);
        DungeonTooltip.drawTextPanelBackdrop((byte) -1, 40, 552, 100, 60);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        FlickeringFlameEffect discarded$2 = new FlickeringFlameEffect(191, 345, 80, 160, 16711680, 768, 249);
        FlickeringFlameEffect discarded$3 = new FlickeringFlameEffect(449, 345, 80, 160, 16711680, 768, 249);
        this.createRaidBoardView((byte) 57);
        var6 = this.field_Y.field_A;
        var2 = var6;
        for (var3 = 0; var6.length > var3; var3++) {
          var4 = var6[var3];
          if (var4 != null) {
            var4.field_b = new SpriteAnimationPlayer(var4.field_n.field_e);
            if ((var4.field_o & 6) != 0) {
              var4.field_b.field_e = 0;
              var4.field_b.field_k = ConfirmedEmailAvailabilityValidator.field_n;
            }
          }
        }
    }

    private final void playRaiderActionSound(Raider param0, boolean param1) {
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (null != param0.field_n.field_a) {
            DungeonImageButton.playDungeonSoundEffect(64, param0.field_n.field_a);
          }
          if (!param1) {
            this.field_B = (IntrusiveDeque) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("go.QB(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void updateRaidEndState(byte param0) {
        RaidSetupAndResultsDialog var3 = null;
        DungeonGridDimensions.stopActiveMusicPlayback(-107);
        int var2 = -56 % ((-42 - param0) / 52);
        if (this.field_Y.field_g == 1) {
          RaidMusicPlayback.transitionMusicWithVolume(1048576, ProgressLookupRequest.field_o, false, true);
        } else {
          if (this.field_Y.field_g == 4 ||
            this.field_Y.field_g == 3) {
            DungeonImageButton.playDungeonSoundEffect(64, ConnectionStage.field_d);
            var3 = new RaidSetupAndResultsDialog(this);
            var3.showRaidDefeat(2);
            this.field_b = (DungeonModalDialog) ((Object) var3);
          }
          RaidMusicPlayback.transitionMusicWithVolume(1048576, ArchiveIndex.field_b, false, true);
        }
    }

    private final void refreshRaidPresentation(int param0) {
        int var4_int = 0;
        int var5 = 0;
        int var2;
        Raider[] var3_ref_hb__;
        int var3;
        Raider[] var4;
        Raider var5_ref_hb;
        Raider var6;
        int[] var7;
        int var8;
        var8 = DungeonAssault.field_K;
        if (param0 < 86) {
          this.updateRaidEndState((byte) -9);
        }
        this.field_R.rebuildDungeonRaster(-20827);
        if (this.field_Y.field_k == 128) {
          this.updateRaidEndState((byte) -94);
        }
        if (ByteArrayPoolSupport.field_g) {
          var2 = 0;
          var3_ref_hb__ = this.field_Y.field_A;
          for (var4_int = 0; var4_int < var3_ref_hb__.length; var4_int++) {
            var5_ref_hb = var3_ref_hb__[var4_int];
            if (this.field_Y.canUseRaiderAbility(0, var5_ref_hb)) {
              var2 = var2 | 1 << var5_ref_hb.field_j;
            }
          }
          if (0 != (~DiskCacheWorker.field_d & var2)) {
            DungeonRoomDefinitions.setClientOverlayMode(15, 11);
          }
          DiskCacheWorker.field_d = var2;
          var3 = 0;
          var4 = this.field_Y.field_A;
          for (var5 = 0; var4.length > var5; var5++) {
            var6 = var4[var5];
            if (var6 != null) {
              var7 = ArchiveProvider.field_a[var6.field_j];
              if (var6.field_e != var7[0] ||
                var7[1] != var6.field_g ||
                var6.field_f != var7[2] ||
                var6.field_k != var7[3]) {
                var3 = 1;
                var7[3] = var6.field_n.field_o;
                var7[2] = var6.field_n.field_b;
                var7[0] = var6.field_n.field_m;
                var7[1] = var6.field_n.field_r;
              }
            }
          }
          if (var3 != 0 &&
            DungeonAssetInitialization.field_c != 11) {
            DungeonRoomDefinitions.setClientOverlayMode(16, 11);
          }
        }
        this.refreshRaidControlTooltips(-77);
        this.refreshRaiderAndRoomIndicators(false);
    }

    private final void playRaiderDefeatAnimation(int param0, boolean param1, Raider param2) {
        SpriteAnimationPlayer stackIn_2_0 = null;
        int stackIn_3_1 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          stackIn_2_0 = param2.field_b;
          if (!param1) {
            stackIn_3_1 = ModalDialog.field_M;
          } else {
            stackIn_3_1 = RaidRankingsQueue.field_h;
          }
          ((SpriteAnimationPlayer) (Object) stackIn_2_0).startAnimation(stackIn_3_1, param2.field_n.field_v, -10872);
          if (null != param2.field_n.field_g) {
            DungeonImageButton.playDungeonSoundEffect(64, param2.field_n.field_g);
          }
          if (param0 != 0) {
            DungeonRaidScreen.clearRaidScreenGlobals(-1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("go.HC(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    private final void advanceRaidAnimations(int param0) {
        int var3_int = 0;
        int var2 = 0;
        Raider var4;
        int var5;
        Raider[] var6;
        DungeonTileState var3;
        var5 = DungeonAssault.field_K;
        this.field_R.advanceTileAnimations(-30876);
        if (0 < this.field_X) {
          this.field_X = this.field_X - 1;
        }
        var6 = this.field_Y.field_A;
        for (var3_int = 0; var3_int < var6.length; var3_int++) {
          var4 = var6[var3_int];
          if (var4 != null) {
            var4.field_b.advanceAnimation((byte) 109, 20);
            if ((4 & var4.field_o) != 0 &&
              ConfirmedEmailAvailabilityValidator.field_n == var4.field_b.field_k) {
              var4.field_b.startAnimation(StableScreenAssets.field_b, TextTemplateBinding.field_c, -10872);
              var4.field_b.field_e = 0;
            }
            var4.field_b.field_e = var4.field_b.field_e + 1;
          }
        }
        if (param0 >= -123) {
          return;
        }
        for (var2 = 0; var2 < 49; var2++) {
          var3 = this.field_Y.field_h[var2];
          if (var3 != null &&
            null != var3.field_c) {
            var3.field_c.advanceAnimation((byte) 109, 20);
          }
        }
        return;
    }

    private final void applyRaiderMovementResponse(byte param0, PacketBuffer param1, boolean param2) {
        Raider stackIn_4_0 = null;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        Raider var6 = null;
        DungeonTileState var7 = null;
        int var8_int = 0;
        String var8 = null;
        int var9 = 0;
        int var10 = 0;
        DungeonTileState var11 = null;
        DungeonTileState var12 = null;
        String var13 = null;
        String var8Lifetime1;
        String var8Lifetime2;
        var10 = DungeonAssault.field_K;
        try {
          var4_int = param1.readUnsignedByte(true);
          var5 = param1.readUnsignedByte(true);
          if (-1 == var5) {
            stackIn_4_0 = null;
          } else {
            stackIn_4_0 = this.field_Y.field_A[var5];
          }
          var6 = stackIn_4_0;
          var7 = this.field_Y.field_h[var4_int];
          if (!param2) {
            var11 = ArchiveLoadStep.decodeDungeonRoomState(true, param1, false);
            var12 = var11;
            var7 = var12;
            this.field_Y.field_h[var4_int] = var11;
            var12.field_c = new SpriteAnimationPlayer(var12.field_h.field_d);
            var8_int = param1.readUnsignedByte(true);
            this.revealRoomConnections(var8_int, -31959, var4_int);
          }
          if (!this.field_Y.field_p.isBitSet(var4_int, (byte) 77)) {
            this.resetDungeonTileAnimation(false, var4_int);
          }
          var13 = var7.field_h.field_z.toUpperCase();
          var8 = var13;
          var8Lifetime1 = var13;
          var8Lifetime2 = var13;
          if (param0 != -110) {
            DungeonRaidScreen.formatTimestamp(117L, -45);
          }
          var9 = -1;
          if (2 != var7.field_h.field_g) {
            if (var7.field_h.field_g == 1) {
              var9 = 2188106;
            } else {
              if (3 == var7.field_h.field_g) {
                var9 = 42962;
              }
            }
          } else {
            var9 = 16711680;
          }
          if (var9 != -1) {
            var8Lifetime2 = "<col=" + Integer.toString(var9, 16) + ">" + var13 + "</col>";
          }
          ModalDialog.field_K.setTemplateVariable(var8Lifetime2, -114, "lastroom");
          this.field_R.clearTileHighlight(2985);
          if (var7.field_h.field_g == 2) {
            TriangleMesh.advanceTutorialForEvent(param0 ^ 13822, this.field_N, 6);
            this.field_R.startTileHighlight(-9398, 16711935, var4_int);
          } else {
            if (var7.field_h.field_g != 1) {
              if (var7.field_h.field_g == 3) {
                TriangleMesh.advanceTutorialForEvent(param0 - 13606, this.field_N, 9);
                this.field_R.startTileHighlight(param0 - 9288, 8421631, var4_int);
              } else {
                if (var7.field_a != 2) {
                  if (var7.field_a != 0) {
                    if (var7.field_a == 3) {
                      TriangleMesh.advanceTutorialForEvent(param0 - 13606, this.field_z[0], 1);
                    }
                  } else {
                    DungeonRoomDefinitions.setClientOverlayMode(3, param0 + 121);
                  }
                } else {
                  TriangleMesh.advanceTutorialForEvent(-13716, this.field_K, 14);
                }
              }
            } else {
              TriangleMesh.advanceTutorialForEvent(-13716, this.field_N, 8);
              this.field_R.startTileHighlight(-9398, 65280, var4_int);
            }
          }
          this.field_Y.enterDungeonRoom(var6, true, var4_int);
          if (!this.field_Y.field_j.isBitSet(var4_int, (byte) 89)) {
            this.playRoomEntryFeedback(var7, 89);
          }
          if (this.field_Y.field_k != 8) {
            if (this.field_Y.field_k == 16) {
              this.setRaidMessage(TutorialScrollResources.field_d, -8963);
              this.refreshRaidControlTooltips(-110);
              this.refreshRaiderAndRoomIndicators(false);
            }
          } else {
            if (null != this.field_Y.field_u) {
              this.setRaidMessage(WidgetStyle.field_g, -8963);
            } else {
              this.setRaidMessage(NodeHashTableIterator.field_b, -8963);
            }
            this.refreshRaidPresentation(103);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_42_0 = var4;
          stackIn_42_1 = new StringBuilder().append("go.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void checkRaidPanelTimingGuard(int param0) {
        if (null == this.field_y) {
          return;
        }
        int var2 = -90 % ((-38 - param0) / 62);
    }

    final void updateScreen(boolean param0) {
        int var3 = 0;
        RaiderSelectionWidget stackIn_33_0 = null;
        boolean stackIn_34_1 = false;
        MultiStateSpriteButton stackIn_39_0 = null;
        boolean stackIn_40_1 = false;
        MultiStateSpriteButton stackIn_43_0 = null;
        boolean stackIn_45_1 = false;
        MultiStateSpriteButton stackIn_49_0 = null;
        boolean stackIn_50_1 = false;
        MultiStateSpriteButton stackIn_53_0 = null;
        boolean stackIn_54_1 = false;
        boolean stackIn_62_1 = false;
        boolean stackIn_67_1 = false;
        RaiderSelectionWidget[] var2;
        PacketBuffer var3_ref_ec;
        RaiderSelectionWidget var4;
        int var5;
        RaiderSelectionWidget[] var6;
        DungeonStatAllocationDialog var7;
        var5 = DungeonAssault.field_K;
        super.updateScreen(param0);
        if (0 < this.field_H) {
          this.field_H = this.field_H - 1;
        }
        if (param0) {
          this.updateRaidAmbientAudio(true, 251569954);
        }
        this.advanceRaidAnimations(-127);
        if (param0) {
          this.processRaidPointerInput(2);
          if (ByteArrayPoolSupport.field_g) {
            ArchiveLoadStep.updateTutorialPanelPositionAndButtons(0);
          }
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.field_E != null) {
          decompiledFrameRemainder0 = !(this.field_E.equals(this.field_W));
        } else {
          decompiledFrameRemainder0 = (null != this.field_W);
        }
        if (decompiledFrameRemainder0) {
          this.renderRaidMessagePanel((byte) -93);
        }
        if (this.field_b != null &&
          this.field_b.field_d) {
          if (this.field_b instanceof RaidSetupAndResultsDialog) {
            this.field_b.disposeDialogWidgets(-123);
            AchievementIconEntry.applyMenuChoiceAction(11, -1, true, -62);
          } else {
            if (this.field_b instanceof DungeonStatAllocationDialog) {
              var7 = (DungeonStatAllocationDialog) (this.field_b);
              if (var7.field_s) {
                var3_ref_ec = new PacketBuffer(3);
                this.field_y.field_g = -var7.field_o + var7.field_n;
                this.field_y.field_e = var7.field_o;
                var3_ref_ec.writeByte(6, this.field_y.field_j);
                var3_ref_ec.writeByte(6, this.field_y.field_e);
                var3_ref_ec.writeByte(6, this.field_y.field_g);
                this.playRaiderActionSound(this.field_y, true);
                this.submitRaiderAbility(var3_ref_ec, 118);
              }
            }
          }
          this.field_b.disposeDialogWidgets(-124);
          this.field_b = null;
        }
        var6 = this.field_z;
        var2 = var6;
        for (var3 = 0; var3 < var6.length; var3++) {
          var4 = var6[var3];
          if (var4 != null) {
            boolean decompiledFrameRemainder2 = true;
            stackIn_33_0 = var4;
            if ((6 & var4.field_V.field_o) == 0 && (this.field_Y.field_k == 8 ||
              this.field_Y.field_k == 4)) {
              stackIn_34_1 = true;
              decompiledFrameRemainder2 = false;
            }
            else {
              stackIn_34_1 = false;
            }
            stackIn_33_0.field_Y = stackIn_34_1;
          }
        }
        stackIn_39_0 = this.field_O;
        stackIn_40_1 = (this.field_Y.field_u != null) && (this.field_Y.canUseRaiderAbility(0, this.field_Y.field_u));
        stackIn_39_0.field_w = stackIn_40_1;
        stackIn_43_0 = this.field_N;
        stackIn_45_1 = (this.field_Y.field_k == 16) || (32 == this.field_Y.field_k);
        stackIn_43_0.field_w = stackIn_45_1;
        stackIn_49_0 = this.field_r;
        stackIn_50_1 = (this.field_Y.field_k == 16) && (this.field_Y.field_h[this.field_Y.field_B].field_h.field_g == 2) && (!this.field_Y.field_h[this.field_Y.field_B].field_h.hasRoomModifier((byte) -45, 15));
        stackIn_49_0.field_w = stackIn_50_1;
        stackIn_53_0 = this.field_t;
        stackIn_54_1 = (16 == this.field_Y.field_k) && (this.field_Y.field_h[this.field_Y.field_B].field_h.field_g == 2);
        boolean decompiledFrameRemainder1 = true;
        stackIn_53_0.field_w = stackIn_54_1;
        if ((this.field_Y.field_u == null ||
          (6 & this.field_Y.field_u.field_o) != 0) && (this.field_Y.field_k != 4 ||
          !ByteArrayPoolSupport.field_g)) {
          stackIn_62_1 = true;
          decompiledFrameRemainder1 = false;
        }
        else {
          stackIn_62_1 = false;
        }
        this.field_v = stackIn_62_1;
        stackIn_67_1 = (this.field_Y.field_k == 16) || (this.field_Y.field_k == 32);
        this.field_Q = stackIn_67_1;
    }

    private final void playRoomEntryFeedback(DungeonTileState param0, int param1) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0.field_h != null &&
            null != param0.field_h.field_a) {
            DungeonImageButton.playDungeonSoundEffect(64, param0.field_h.field_a);
          }
          this.refreshRaidMusic((byte) -128);
          if (param1 < 32) {
            this.resetDungeonTileAnimation(false, -116);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("go.K(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void processRaidPointerInput(int param0) {
        int stackIn_65_0 = 0;
        int stackIn_108_0 = 0;
        DungeonTileState stackIn_115_0 = null;
        boolean stackIn_130_0 = false;
        Object var2;
        int var3;
        int var4;
        DungeonTileState var4_ref_ai;
        StatusEffectIndicator[] var4_ref_wb__;
        DungeonTooltip var5;
        DungeonTileState var5_ref;
        int var5_int;
        int var6_int;
        StatusEffectIndicator[] var6;
        int var7_int;
        Object var7;
        int var8;
        int var9_int;
        DungeonRoomType var9;
        int var10;
        int var11;
        StatusEffectIndicator var12_ref_wb;
        int var12;
        int var13;
        StatusEffectIndicator var14;
        int var15;
        IntrusiveDeque var16;
        StatusEffectIndicator[] var17;
        Raider var18;
        DungeonTileState var19;
        DungeonRoomType var20;
        Object var21;
        DungeonTileState var21_ref;
        int var4Lifetime1;
        int var4Lifetime2;
        int var8Lifetime1;
        int var9_intLifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        StatusEffectIndicator var14Lifetime1;
        StatusEffectIndicator var14Lifetime2;
        var21 = null;
        var15 = DungeonAssault.field_K;
        this.field_s = -1;
        if (AccountNameAvailabilityValidator.isAccountOverlayPending(true)) {
          var16 = (IntrusiveDeque) null;
          WeightedLruCache.processWidgetPointerInput((IntrusiveDeque) null, true);
          return;
        }
        if (ByteArrayPoolSupport.field_g &&
          FieldValidationState.handleTutorialPanelInput((byte) -76)) {
          return;
        }
        if (super.dispatchModalOrPointerInput()) {
          return;
        }
        if (param0 != 2) {
          return;
        }
        var2 = null;
        var3 = -1;
        if (ClientTooltipState.field_d == 1) {
          var3 = this.field_R.getTileIndexAtPosition(SoundCache.field_c, 19091, AchievementIconEntry.field_k);
          if (-1 != var3) {
            this.field_u = var3;
          }
        }
        this.field_s = this.field_R.getTileIndexAtPosition(RaiderSelectionWidget.field_S, param0 + 19089, SpriteAnimation.field_h);
        if (DefaultTextWidgetRenderer.field_s != null) {
          if (this.field_J == DefaultTextWidgetRenderer.field_s) {
            DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, param0 - 2, 1, false);
          }
          if (this.field_K == DefaultTextWidgetRenderer.field_s) {
            AchievementIconEntry.applyMenuChoiceAction(11, -1, true, -23);
          }
          if (this.field_N == DefaultTextWidgetRenderer.field_s) {
            if (this.field_Y.field_k != 16) {
              if (32 == this.field_Y.field_k) {
                this.resumeRaidAfterEncounter(param0 ^ 70);
              }
            } else {
              this.submitCombatStrategy(-124, 0);
            }
          }
          if (this.field_r == DefaultTextWidgetRenderer.field_s) {
            if (this.field_Y.field_k == 16) {
              this.submitCombatStrategy(param0 ^ -119, 1);
            } else {
              if (this.field_Y.field_k == 32) {
                this.resumeRaidAfterEncounter(68);
              }
            }
          }
          if (this.field_t == DefaultTextWidgetRenderer.field_s &&
            this.field_Y.field_k == 16) {
            this.submitCombatStrategy(-117, 2);
          }
          if (this.field_O == DefaultTextWidgetRenderer.field_s &&
            null != this.field_Y.field_u &&
            this.field_Y.canUseRaiderAbility(param0 - 2, this.field_Y.field_u)) {
            this.beginRaiderAbility((byte) -94, this.field_Y.field_u);
          }
          if (DefaultTextWidgetRenderer.field_s instanceof RaiderSelectionWidget) {
            var18 = ((RaiderSelectionWidget) (DefaultTextWidgetRenderer.field_s)).field_V;
            var2 = var18;
            if (this.field_y == null &&
              var18 != null && (this.field_Y.field_k != 4 ||
              !ByteArrayPoolSupport.field_g) && (var18.field_o & 6) == 0 && (this.field_Y.field_k == 8 ||
              this.field_Y.field_k == 4)) {
              this.selectActiveRaider((byte) 119, var18);
              this.setRaidMessage(WidgetStyle.field_g, param0 - 8965);
              this.refreshRaidPresentation(param0 ^ 94);
              DungeonRoomDefinitions.setClientOverlayMode(2, 11);
            }
          }
        }
        if (this.field_y == null &&
          var3 != -1) {
          var4 = 0;
          if (this.field_Y.field_k == 4) {
            var4 = 1;
          }
          if (8 == this.field_Y.field_k) {
            if (null != this.field_Y.field_u) {
              stackIn_65_0 = ((6 & this.field_Y.field_u.field_o) == 0) ? 1 : 0;
            } else {
              stackIn_65_0 = 0;
            }
            var4 = stackIn_65_0;
          }
          if (var4 != 0 &&
            this.field_Y.isTileSelectable(var3, 27747)) {
            this.requestRaiderMovement(this.field_Y.field_u, var3, (byte) 123);
          } else {
            this.field_X = 125;
          }
        }
        if (this.field_y != null) {
          this.targetRaiderAbility(this.field_y, (Raider) (var2), var3, (byte) -115);
        }
        if (-1 != this.field_s) {
          var19 = this.field_Y.field_h[this.field_s];
          var4_ref_ai = var19;
          if (var4_ref_ai != AccountCreationResultPanel.field_Pb) {
            if (!this.field_Y.field_p.isBitSet(this.field_s, (byte) 105) &&
              this.field_s != 24) {
              var20 = DungeonRoomDefinitions.field_i[1];
              AccountNameAvailabilityValidator.field_u = (DungeonTooltip) ((Object) new TextTooltip(var20.field_z.toUpperCase(), var20.field_t, var20.field_z));
            } else {
              AccountNameAvailabilityValidator.field_u = (DungeonTooltip) ((Object) new RoomDetailsTooltip(this.field_Y, var19));
            }
            AccountCreationResultPanel.field_Pb = var4_ref_ai;
          }
          BoundedRandomSupport.setCurrentTooltipContent(AccountNameAvailabilityValidator.field_u, 95);
        }
        if (FixedPointCosineLookup.isPointerInsideRectangle(false, 10, 112, 112, 57) &&
          this.field_Y.field_u != null) {
          var17 = this.field_Y.field_u.field_i;
          var4_ref_wb__ = var17;
          var5 = this.field_z[this.field_Y.field_u.field_j].field_n;
          var6_int = 7;
          if (var4_ref_wb__ != null) {
            var7_int = 104;
            var8 = 151;
            var9_int = var7_int;
            var10 = var8;
            var11 = 0;
            while (var17.length > var11) {
              var12_ref_wb = var17[var11];
              var14 = var12_ref_wb;
              var14Lifetime2 = var12_ref_wb;
              if (FixedPointCosineLookup.isPointerInsideRectangle(false, var9_int, 12, 12, var10)) {
                var5 = var12_ref_wb.getTooltip();
              }
              var9_int -= 16;
              var11++;
              if (var11 % var6_int != 0) {
                continue;
              }
              var9_int = var7_int - 18;
              var10 -= 16;
            }
          }
          BoundedRandomSupport.setCurrentTooltipContent(var5, 95);
        }
        for (var4Lifetime1 = 0; var4Lifetime1 < 4; var4Lifetime1++) {
          var5_int = 126;
          if (FixedPointCosineLookup.isPointerInsideRectangle(false, 50, 16, var5_int, 16 * var4Lifetime1 + 320)) {
            BoundedRandomSupport.setCurrentTooltipContent(InstructionsScreen.field_r[var4Lifetime1], 95);
          }
          if (FixedPointCosineLookup.isPointerInsideRectangle(false, -var5_int + 590, 16, var5_int, 320 + 16 * var4Lifetime1)) {
            BoundedRandomSupport.setCurrentTooltipContent(SpriteGeometry.field_F[var4Lifetime1], 95);
          }
        }
        if (0 <= this.field_u &&
          this.field_Y.field_p.isBitSet(this.field_u, (byte) 73)) {
          stackIn_108_0 = this.field_u;
        } else {
          stackIn_108_0 = -1;
        }
        var4Lifetime2 = stackIn_108_0;
        if (var4Lifetime2 == -1 &&
          this.field_Y.field_B >= 0) {
          var4Lifetime2 = this.field_Y.field_B;
        }
        if (var4Lifetime2 < 0) {
          stackIn_115_0 = (DungeonTileState) null;
        } else {
          stackIn_115_0 = this.field_Y.field_h[var4Lifetime2];
        }
        var21_ref = stackIn_115_0;
        var5_ref = var21_ref;
        if (FixedPointCosineLookup.isPointerInsideRectangle(false, 518, 112, 112, 57) &&
          var21_ref != null) {
          var6 = var21_ref.field_f;
          var7 = null;
          var8Lifetime1 = 7;
          if (var6 != null) {
            var9_intLifetime1 = 612;
            var10Lifetime1 = 151;
            var11Lifetime1 = var9_intLifetime1;
            var12 = var10Lifetime1;
            var13 = 0;
            while (var13 < var6.length) {
              var14Lifetime1 = var6[var13];
              if (FixedPointCosineLookup.isPointerInsideRectangle(false, var11Lifetime1, 12, 12, var12)) {
                var7 = var14Lifetime1.getTooltip();
              }
              var11Lifetime1 -= 16;
              var13++;
              if (var13 % var8Lifetime1 != 0) {
                continue;
              }
              var12 -= 16;
              var11Lifetime1 = var9_intLifetime1 - 18;
            }
          }
          if (var7 == null) {
            if (AccountCreationResultPanel.field_Pb != var21_ref) {
              stackIn_130_0 = this.field_Y.field_p.isBitSet(var4Lifetime2, (byte) 105);
              if (!stackIn_130_0 &&
                24 != var4Lifetime2) {
                var9 = DungeonRoomDefinitions.field_i[1];
                AccountNameAvailabilityValidator.field_u = (DungeonTooltip) ((Object) new TextTooltip(var9.field_z.toUpperCase(), var9.field_t, var9.field_z));
                AccountCreationResultPanel.field_Pb = var21_ref;
                var7 = AccountNameAvailabilityValidator.field_u;
                BoundedRandomSupport.setCurrentTooltipContent((DungeonTooltip) (var7), 95);
                return;
              }
              AccountNameAvailabilityValidator.field_u = (DungeonTooltip) ((Object) new RoomDetailsTooltip(this.field_Y, var21_ref));
              AccountCreationResultPanel.field_Pb = var21_ref;
              var7 = AccountNameAvailabilityValidator.field_u;
              BoundedRandomSupport.setCurrentTooltipContent((DungeonTooltip) (var7), 95);
              return;
            }
            var7 = AccountNameAvailabilityValidator.field_u;
          }
          BoundedRandomSupport.setCurrentTooltipContent((DungeonTooltip) (var7), 95);
        }
        return;
    }

    private final void applyRaiderAbilityResponse(int param0, PacketBuffer param1, boolean param2) {
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        Raider var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8_int = 0;
        DungeonTileState var8 = null;
        DungeonTileState var9_ref_ai = null;
        int var9 = 0;
        int var10 = 0;
        DungeonTileState var11 = null;
        int var12 = 0;
        int var13 = 0;
        PacketBuffer var14 = null;
        Raider var15 = null;
        Raider var16 = null;
        Raider var17 = null;
        var13 = DungeonAssault.field_K;
        try {
          this.field_y = null;
          var15 = this.field_Y.field_A[param1.readUnsignedByte(true)];
          var4 = var15;
          if (param0 != -67) {
            var14 = (PacketBuffer) null;
            this.showRoomEncounterResult(false, (PacketBuffer) null, 48, 11);
          }
          var5 = var15.field_n.field_s;
          if (var5 != LayeredWidgetTreeNode.field_dc &&
            var5 != LayeredWidgetTreeNode.field_Nb) {
            if (var5 == LayeredWidgetTreeNode.field_Lb) {
              var6 = param1.position;
              var7 = param1.readUnsignedByte(true);
              var8_int = param1.readUnsignedByte(true);
              if (!param2) {
                var9_ref_ai = ArchiveLoadStep.decodeDungeonRoomState(true, param1, false);
                var9_ref_ai.field_c = new SpriteAnimationPlayer(var9_ref_ai.field_h.field_d);
                var10 = param1.readUnsignedByte(true);
                var11 = ArchiveLoadStep.decodeDungeonRoomState(true, param1, false);
                var11.field_c = new SpriteAnimationPlayer(var11.field_h.field_d);
                var12 = param1.readUnsignedByte(true);
                this.field_Y.field_h[var7] = var9_ref_ai;
                this.field_Y.field_h[var8_int] = var11;
                this.revealRoomConnections(var10, -31959, var7);
                this.revealRoomConnections(var12, -31959, var8_int);
              }
              if (!this.field_Y.field_p.isBitSet(var7, (byte) 71)) {
                this.resetDungeonTileAnimation(false, var7);
              }
              if (!this.field_Y.field_p.isBitSet(var8_int, (byte) 83)) {
                this.resetDungeonTileAnimation(false, var8_int);
              }
              ArchiveSourceManager.playRandomSoundEffect(param0 ^ -67, Bzip2State.field_q);
              param1.position = var6;
            } else if (var5 != LayeredWidgetTreeNode.field_nc &&
              LayeredWidgetTreeNode.field_Ib != var5 &&
              var5 != LayeredWidgetTreeNode.field_Zb) {
              if (var5 == LayeredWidgetTreeNode.field_Mb) {
                var6 = param1.position;
                var16 = this.field_Y.field_A[param1.readUnsignedByte(true)];
                var16.field_b.startAnimation(ModalDialog.field_M, var16.field_n.field_t, -10872);
                param1.position = var6;
              } else if (var5 == LayeredWidgetTreeNode.field_lc ||
                var5 == LayeredWidgetTreeNode.field_Gb) {
                this.playRaiderVictoryAnimation(param0 ^ -71, this.field_Y.field_u);
                this.playTileActionEffects(this.field_Y.field_h[this.field_Y.field_B], -113);
              }
            } else {
              var6 = param1.position;
              var17 = this.field_Y.field_A[param1.readUnsignedByte(true)];
              var17.field_b.startAnimation(RaidRankingsQueue.field_h, var17.field_n.field_l, -10872);
              param1.position = var6;
              if (null != var17.field_n.field_g) {
                DungeonImageButton.playDungeonSoundEffect(64, var17.field_n.field_g);
              }
              var4.field_b = new SpriteAnimationPlayer(var15.field_n.field_e, var15.field_n.field_t, ModalDialog.field_M);
            }
          } else {
            var6 = param1.position;
            var7 = param1.readUnsignedByte(true);
            if (!param2) {
              var8 = ArchiveLoadStep.decodeDungeonRoomState(true, param1, false);
              var8.field_c = new SpriteAnimationPlayer(var8.field_h.field_d);
              var9 = param1.readUnsignedByte(true);
              this.field_Y.field_h[var7] = var8;
              this.revealRoomConnections(var9, -31959, var7);
            }
            if (!this.field_Y.field_p.isBitSet(var7, (byte) 93)) {
              this.resetDungeonTileAnimation(false, var7);
            }
            if (LayeredWidgetTreeNode.field_dc == var5) {
              ArchiveSourceManager.playRandomSoundEffect(0, Bzip2State.field_q);
            }
            param1.position = var6;
          }
          this.field_Y.applyRaiderAbility(var15, param1, 118);
          this.refreshRaiderAndRoomIndicators(false);
          if (var5 != LayeredWidgetTreeNode.field_lc &&
            LayeredWidgetTreeNode.field_Gb != var5) {
            return;
          }
          this.field_R.rebuildDungeonRaster(-20827);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_44_0 = var4_ref;
          stackIn_44_1 = new StringBuilder().append("go.NC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void initializeRaidEffects(int param0) {
        int var2 = 0;
        int var3 = DungeonAssault.field_K;
        this.field_U = new int[32];
        for (var2 = 0; 32 > var2; var2++) {
          this.field_U[var2] = DraggableWidgetContainer.nextDungeonRandomInt(0, 4);
        }
        this.field_P = new int[4];
        if (param0 != 7872) {
          DungeonRaidScreen.formatTimestamp(117L, 85);
        }
        this.field_B = new IntrusiveDeque();
        this.field_T = new IntrusiveDeque();
        this.field_D = PcmSampleStream.createForSampleStepWithScaledVolume(MembershipBenefitsResources.field_b.field_e, 256, 0);
        this.field_L = PcmSampleStream.createForSampleStepWithScaledVolume(TextTemplateBinding.field_f.field_e, 256, 0);
        this.field_D.setLoopCount(-1);
        this.field_L.setLoopCount(-1);
        TextLayout.registerSoundEffectStream(this.field_D, 0);
        TextLayout.registerSoundEffectStream(this.field_L, 0);
        RaidMusicPlayback.transitionMusicWithVolume(64, RaidPresentationResources.field_Lb, true, true);
    }

    private final void playRaiderDeathAnimation(Raider param0, int param1) {
        try {
          param0.field_b.startAnimation(RaidRankingsQueue.field_h, param0.field_n.field_l, -10872);
          if (param0.field_n.field_g != null) {
            DungeonImageButton.playDungeonSoundEffect(64, param0.field_n.field_g);
          }
          if (param1 > -120) {
            String var4 = (String) null;
            this.setRaidMessage((String) null, 98);
          }
          DungeonRoomDefinitions.setClientOverlayMode(13, 11);
          this.field_R.startRoomTransition((byte) -77);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "go.T(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void handleScreenKeyPress() {
        DungeonTileState dupTemp$0 = null;
        int var1;
        int var2;
        int var3_int;
        DungeonTileState var3;
        int var4;
        int var1Lifetime1;
        int var2Lifetime1;
        var4 = DungeonAssault.field_K;
        if (13 == ProgressUpdateRequest.field_t) {
          DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 1, false);
        } else {
          if (DualLinkNode.field_k) {
            if (this.field_Y.field_u != null &&
              !SpriteFrameSkin.field_e[82] &&
              !this.field_w) {
              var1 = this.field_Y.field_u.field_j;
              var2 = this.field_Y.field_u.field_c;
              var3_int = var2;
              if (ProgressUpdateRequest.field_t != 27) {
                if (ProgressUpdateRequest.field_t == 26) {
                  var3_int = (var2 + 34) % 35;
                  if (var3_int == 0) {
                    var3_int = 34;
                  }
                }
              } else {
                var3_int = (1 + var2) % 35;
                if (var3_int == 0) {
                  var3_int++;
                }
              }
              if (var2 != var3_int) {
                this.field_Y.field_A[var1] = new Raider(var1, var3_int);
                this.field_Y.field_A[var1].field_b = new SpriteAnimationPlayer(this.field_Y.field_A[var1].field_n.field_e);
                this.selectActiveRaider((byte) 47, this.field_Y.field_A[var1]);
              }
            }
            if (this.field_u != -1 &&
              SpriteFrameSkin.field_e[82] &&
              !this.field_w) {
              var1Lifetime1 = this.field_Y.field_h[this.field_u].field_a;
              var2Lifetime1 = var1Lifetime1;
              this.field_Y.field_p.setBit(this.field_u, -96);
              this.resetDungeonTileAnimation(false, this.field_u);
              if (ProgressUpdateRequest.field_t == 27) {
                var2Lifetime1 = (var1Lifetime1 + 1) % 38;
              } else {
                if (ProgressUpdateRequest.field_t == 26) {
                  var2Lifetime1 = (var1Lifetime1 + 37) % 38;
                }
              }
              if (var1Lifetime1 != var2Lifetime1) {
                dupTemp$0 = new DungeonTileState(var2Lifetime1);
                this.field_Y.field_h[this.field_u] = dupTemp$0;
                var3 = dupTemp$0;
                this.field_Y.field_j.clearBit(this.field_u, 31);
                this.playRoomEntryFeedback(var3, 76);
                var3.field_c = new SpriteAnimationPlayer(var3.field_h.field_d);
              }
            }
            if (ProgressUpdateRequest.field_t == 9) {
              DualLinkNode.initializeTutorialMessagePages(-72);
            }
          }
          super.handleScreenKeyPress();
        }
    }

    private final void playRaiderSelectionAnimationIfIdle(int param0, Raider param1) {
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 != 2) {
            return;
          }
          if (param1.field_b.field_n == param1.field_b.field_i) {
            param1.field_b.playOnceThenIdle(126, param1.field_n.field_u);
            if (null == param1.field_n.field_p) {
              return;
            }
            DungeonImageButton.playDungeonSoundEffect(64, param1.field_n.field_p);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("go.SC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    private final boolean tryStartRaidActionCooldown(int param0) {
        if (this.field_H > 0) {
          return false;
        }
        this.field_H = 50;
        if (param0 <= 2) {
          this.field_E = (String) null;
          return true;
        }
        return true;
    }

    final int applyHoardRaidCasualties(int param0, int param1) {
        int var4 = 0;
        int var3;
        int var5;
        var5 = DungeonAssault.field_K;
        this.setRaidMessage(LogoMeshMaterial.field_e, -8963);
        if (param0 != 1) {
          field_F = (String) null;
        }
        DungeonImageButton.playDungeonSoundEffect(64, ConnectionStage.field_d);
        var3 = 0;
        for (var4 = 0; var4 < 4; var4++) {
          if ((param1 & 1 << var4) != 0) {
            this.field_Y.applyDragonFireToRaider(120, this.field_Y.field_A[var4]);
            if (0 == (4 & this.field_Y.field_A[var4].field_o)) {
              if ((this.field_Y.field_A[var4].field_o & 2) != 0) {
                this.playRaiderDefeatAnimation(0, true, this.field_Y.field_A[var4]);
              }
            } else {
              this.playRaiderDeathAnimation(this.field_Y.field_A[var4], -126);
              var3 = var3 | 1 << var4;
            }
          }
        }
        this.updateRaidEndState((byte) -118);
        return var3;
    }

    private final void targetRaiderAbility(Raider param0, Raider param1, int param2, byte param3) {
        int stackIn_32_0 = 0;
        int stackIn_51_0 = 0;
        RuntimeException stackIn_71_0 = null;
        StringBuilder stackIn_71_1 = null;
        String stackIn_72_2 = null;
        StringBuilder stackIn_74_1 = null;
        String stackIn_75_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        PacketBuffer var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var8Lifetime1;
        int var8Lifetime2;
        try {
          if (ClientTooltipState.field_d == 2) {
            this.field_y = null;
            this.refreshRaidPhaseMessage(27989);
            return;
          }
          var5_int = param0.field_n.field_s;
          var6 = new PacketBuffer(3);
          var7 = 0;
          var6.writeByte(6, param0.field_j);
          if ((LayeredWidgetTreeNode.field_dc == var5_int ||
            var5_int == LayeredWidgetTreeNode.field_Nb) && (this.field_G == -1 &&
            this.field_Y.isTileSelectable(param2, 27747) &&
            param2 != 24)) {
            this.field_G = param2;
            var7 = 1;
            var6.writeByte(6, this.field_G);
          }
          if ((LayeredWidgetTreeNode.field_nc == var5_int ||
            LayeredWidgetTreeNode.field_Ib == var5_int) && (this.field_G == -1 &&
            param1 != null &&
            (6 & param1.field_o) == 0)) {
            if (0 != param1.field_n.field_z) {
              if ((LayeredWidgetTreeNode.field_Ib == var5_int) &&
                (param1.field_n.field_z == 1)) {
                this.field_G = param1.field_j;
                var6.writeByte(6, this.field_G);
                var7 = 1;
              }
            } else {
              this.field_G = param1.field_j;
              var6.writeByte(6, this.field_G);
              var7 = 1;
            }
          }
          if (LayeredWidgetTreeNode.field_fc == var5_int ||
            var5_int == LayeredWidgetTreeNode.field_Jb ||
            var5_int == LayeredWidgetTreeNode.field_pc) {
            if (LayeredWidgetTreeNode.field_fc != var5_int) {
              stackIn_32_0 = (var5_int == LayeredWidgetTreeNode.field_Jb) ? 2 : 4;
            } else {
              stackIn_32_0 = 1;
            }
            var8 = stackIn_32_0;
            if (param1 != null &&
              (6 & param1.field_o) == 0 &&
              (param1.field_d & var8) == 0) {
              this.field_G = param1.field_j;
              var6.writeByte(6, this.field_G);
              var7 = 1;
            }
          }
          if (LayeredWidgetTreeNode.field_Zb == var5_int &&
            this.field_G == -1 &&
            param1 != null &&
            this.field_y != param1 &&
            (param1.field_o & 6) == 0) {
            this.field_G = param1.field_j;
            var7 = 1;
            var6.writeByte(6, this.field_G);
          }
          if (var5_int == LayeredWidgetTreeNode.field_Lb) {
            if (param2 != -1) {
              stackIn_51_0 = (param2 != this.field_G) ? 1 : 0;
            } else {
              stackIn_51_0 = 0;
            }
            var8Lifetime1 = stackIn_51_0;
            if (var8Lifetime1 != 0 &&
              !this.field_Y.field_p.isBitSet(param2, (byte) 78) &&
              param2 != 24) {
              if (this.field_G != -1) {
                this.field_I = param2;
                var6.writeByte(6, this.field_G);
                var7 = 1;
                var6.writeByte(6, this.field_I);
              } else {
                this.field_G = param2;
              }
            }
          }
          var8Lifetime2 = 109 % ((-55 - param3) / 35);
          if (var5_int == LayeredWidgetTreeNode.field_Mb &&
            param1 != null &&
            (4 & param1.field_o) != 0 &&
            param1.field_g > 0) {
            this.field_G = param1.field_j;
            var7 = 1;
            var6.writeByte(6, this.field_G);
          }
          if (var7 != 0) {
            this.playRaiderActionSound(param0, true);
            this.submitRaiderAbility(var6, 110);
            this.refreshRaidPhaseMessage(27989);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_71_0 = var5;
          stackIn_71_1 = new StringBuilder().append("go.TC(");
          if (param0 == null) {
            stackIn_72_2 = "null";
          } else {
            stackIn_72_2 = "{...}";
          }
          stackIn_74_1 = ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(',');
          if (param1 == null) {
            stackIn_75_2 = "null";
          } else {
            stackIn_75_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_71_0), ((StringBuilder) (Object) stackIn_74_1).append(stackIn_75_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void selectActiveRaider(byte param0, Raider param1) {
        String[] var3 = null;
        String var4 = null;
        String[] var5 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          this.field_Y.field_u = param1;
          this.playRaiderSelectionAnimationIfIdle(2, param1);
          MenuSelectionInput.field_a = DialControlRenderer.wrapTextToWidthLimits(this.field_Y.field_u.field_n.field_F.toUpperCase(), DungeonWidgetContainer.field_I, -73, ChatMessage.field_b);
          if (this.field_Y.field_u.field_n.field_s != -1) {
            var5 = this.field_Y.field_u.field_n.field_d;
            var3 = var5;
            var4 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{this.field_Y.field_u.field_n.field_F.toUpperCase()}, "<col=178B8B><%0></col>", 30496);
            this.field_O.field_n = (DungeonTooltip) ((Object) new TextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{var5[0]}, PasswordValidator.field_m, 30496), StandardContentDialog.substituteIndexedPlaceholders(new String[]{var4}, var5[1], 30496)));
          }
          if (param0 <= 27) {
            this.field_w = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("go.BA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final void requestRaiderMovement(Raider param0, int param1, byte param2) {
        PacketBuffer stackIn_16_0 = null;
        int stackIn_16_1 = 0;
        int stackIn_17_2 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        PacketBuffer var5 = null;
        try {
          if (param0 == null &&
            this.field_Y.field_k == 4) {
            param0 = this.field_Y.field_A[0];
          }
          if (!this.field_Y.field_p.isBitSet(param1, (byte) 89)) {
            ArchiveSourceManager.playRandomSoundEffect(0, Bzip2State.field_q);
          }
          if (this.field_w) {
            if (!this.tryStartRaidActionCooldown(51)) {
              return;
            }
            DungeonRoomType.field_B.writeCipheredByte((byte) -101, 63);
            DungeonRoomType.field_B.writeByte(6, param1);
            DungeonRoomType.field_B.writeByte(6, param0.field_j);
            return;
          }
          var5 = new PacketBuffer(2);
          var5.writeByte(6, param1);
          if (param2 <= 6) {
            this.field_L = (PcmSampleStream) null;
          }
          stackIn_16_0 = var5;
          stackIn_16_1 = 6;
          if (param0 == null) {
            stackIn_17_2 = -1;
          } else {
            stackIn_17_2 = param0.field_j;
          }
          ((PacketBuffer) (Object) stackIn_16_0).writeByte(stackIn_16_1, stackIn_17_2);
          var5.position = 0;
          this.applyRaiderMovementResponse((byte) -110, var5, true);
          if (this.field_Y.field_h[this.field_Y.field_B].field_a == 2) {
            if (!ByteArrayPoolSupport.field_g) {
              this.revealRaidEntranceAndShowSetup(94);
            } else {
              DungeonRoomDefinitions.setClientOverlayMode(17, 11);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_24_0 = var4;
          stackIn_24_1 = new StringBuilder().append("go.J(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void renderRaidMessagePanel(byte param0) {
        int var9 = 0;
        String var10 = null;
        int var11 = DungeonAssault.field_K;
        this.field_E = this.field_W;
        NormalMappedRenderTargetStack.saveRenderTarget();
        int var2 = -40 + this.field_q.field_b;
        String[] var3 = DialControlRenderer.wrapTextToWidthLimits(this.field_W, new int[]{var2}, -103, ChatMessage.field_b);
        int var4 = var3.length;
        int var5 = ChatMessage.field_b.field_E + ChatMessage.field_b.field_H * var4;
        int var6 = ChatMessage.field_b.field_H;
        RgbSprite var7 = new RgbSprite(var2, var5);
        if (param0 > -62) {
          Raider var12 = (Raider) null;
          this.targetRaiderAbility((Raider) null, (Raider) null, 123, (byte) -100);
        }
        var7.bindAsRenderTarget();
        String[] var8 = var3;
        for (var9 = 0; var8.length > var9; var9++) {
          var10 = var8[var9];
          ChatMessage.field_b.drawCentred(var10, var2 >> 1, var6, 16777215, -1);
          var6 = var6 + ChatMessage.field_b.field_H;
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
        this.field_q.showTooltipSprite(var7, 0, true, 116, -var7.field_v + this.field_q.field_y >> 1);
    }

    private final void revealRoomConnections(int param0, int param1, int param2) {
        if (param1 != -31959) {
          this.releaseScreenResources();
        }
        if ((param0 & 1) != 0) {
          this.field_Y.field_v.setBit(-1 + (param2 - param2 / 7), param1 + 31854);
        }
        if ((2 & param0) != 0) {
          this.field_Y.field_v.setBit(param2 - param2 / 7, param1 ^ 31920);
        }
        if ((4 & param0) != 0) {
          this.field_Y.field_v.setBit(param2 + 35, param1 + 31884);
        }
        if ((8 & param0) != 0) {
          this.field_Y.field_v.setBit(42 + param2, param1 + 31894);
        }
    }

    final void releaseScreenResources() {
        super.releaseScreenResources();
        SectorCacheStore.detachSoundEffectStream(this.field_D, -28711);
        SectorCacheStore.detachSoundEffectStream(this.field_L, -28711);
        AccountCreationResultPanel.field_Pb = null;
        this.field_R = null;
        AccountNameAvailabilityValidator.field_u = null;
        System.gc();
    }

    private final void resetDungeonTileAnimation(boolean param0, int param1) {
        DungeonTileState var3 = this.field_Y.field_h[param1];
        var3.field_c = new SpriteAnimationPlayer(var3.field_h.field_d);
        this.field_R.prepareTileEffectSprites(15122, param1);
        if (param0) {
          this.field_r = (MultiStateSpriteButton) null;
        }
    }

    final void applyRoomEncounterOutcome(int param0, int param1, boolean param2, int param3) {
        boolean discarded$0 = false;
        DungeonTileState stackIn_2_0 = null;
        boolean stackIn_3_1 = false;
        int stackIn_8_0 = 0;
        int stackIn_40_0 = 0;
        int stackIn_43_0 = 0;
        DungeonTileState stackIn_101_0 = null;
        boolean stackIn_102_1 = false;
        int var6;
        Raider var7;
        int var8;
        Raider[] var9_ref_hb__;
        int var9;
        int var10;
        Raider var11_ref_hb;
        int var11;
        int var12;
        DungeonTileState var13;
        var12 = DungeonAssault.field_K;
        var13 = this.field_Y.field_h[param1];
        var6 = 0;
        var7 = this.field_Y.field_u;
        var8 = var13.field_i ? 1 : 0;
        stackIn_2_0 = var13;
        stackIn_3_1 = ((param0 & 2048) == 0) ? false : true;
        boolean decompiledFrameRemainder0 = true;
        boolean decompiledFrameCompleted1 = true;
        boolean decompiledFrameCompleted0 = true;
        stackIn_2_0.field_i = stackIn_3_1;
        if (1 == var13.field_h.field_g) {
          if (param0 != 36864) {
            if (!param2) {
              this.field_Y.applyRoomEntryDetectionEffects(param1, true, -12331);
            }
            if (param0 != 20480) {
              this.playRoomActivation((byte) 76, var13);
              if (!param2) {
                this.field_Y.applyRoomTriggerDetectionEffects(true, 118, param1);
              }
              if (0 != (param0 & 2048)) {
                this.playRaiderDeathAnimation(var7, param3 - 127);
              } else {
                this.playRaiderDefeatAnimation(0, true, var7);
              }
            } else {
              this.playTileActionEffects(var13, 2);
            }
          } else {
            this.playTileActionEffects(var13, 76);
            this.playRaiderVictoryAnimation(4, var7);
          }
        } else {
          if (var13.field_h.field_g == 2) {
            stackIn_8_0 = ((param0 & 32768) == 0) ? 0 : 1;
            var6 = stackIn_8_0;
            if (var13.field_h.hasRoomModifier((byte) -108, 7) &&
              var6 != 0) {
              this.field_Y.setRaidOutcome(32768, 3);
              this.playRoomActivation((byte) 27, var13);
              var9_ref_hb__ = this.field_Y.field_A;
              for (var10 = 0; var9_ref_hb__.length > var10; var10++) {
                var11_ref_hb = var9_ref_hb__[var10];
                if (var11_ref_hb != null) {
                  this.playRaiderDefeatAnimation(0, true, var11_ref_hb);
                }
              }
              this.updateRaidEndState((byte) -96);
              this.refreshRaidPresentation(92);
              return;
            }
            if ((16384 & param0) != 0 &&
              !param2) {
              this.field_Y.applyRoomEntryDetectionEffects(param1, true, -12331);
            }
            if (0 == (16384 & param0) &&
              var6 != 0) {
            }
            if (var13.field_h.hasRoomModifier((byte) -52, 3) &&
              0 == (16384 & param0)) {
              if ((param0 & 4096) != 0) {
                this.playTileActionEffects(var13, param3 ^ -87);
              } else {
                this.playRoomActivation((byte) 78, var13);
                if (!param2) {
                  this.field_Y.applyRoomTriggerDetectionEffects(true, param3 ^ -126, param1);
                }
                if ((param0 & 2048) == 0) {
                  this.playRaiderDefeatAnimation(param3 + 1, true, var7);
                } else {
                  this.playRaiderDeathAnimation(var7, -123);
                }
              }
            } else {
              if (var13.field_h.hasRoomModifier((byte) -65, 15) &&
                (16384 & param0) == 0) {
                this.field_Y.moveCurrentTileToTarget(-100);
                this.field_Y.setCombatMode(false, 32);
                this.field_Y.setCombatMode(false, 8);
                this.refreshRaidPresentation(param3 ^ -121);
                return;
              }
              stackIn_40_0 = (0 == (param0 & 8192)) ? 0 : 1;
              var9 = stackIn_40_0;
              stackIn_43_0 = ((param0 & 4096) == 0) ? 0 : 1;
              var10 = stackIn_43_0;
              var11 = 7 & param0;
              do {
                var11--;
                if (var9 != 0) {
                  if (var6 != 0) {
                    if (var11 <= 0 &&
                      var10 != 0) {
                      decompiledFrameCompleted1 = false;
                      break;
                    }
                  } else {
                    if (var11 <= 0 &&
                      var10 != 0) {
                      this.playRaiderVictoryAnimation(4, var7);
                      this.playTileActionEffects(var13, 57);
                      decompiledFrameCompleted0 = false;
                      break;
                    }
                  }
                }
                var9 = 1;
              } while (var11 != 0 ||
                var10 != 0);
              if ((decompiledFrameCompleted1) &&
                (decompiledFrameCompleted0)) {
                this.playRoomActivation((byte) 117, var13);
                if ((param0 & 2048) != 0) {
                  this.playRaiderDeathAnimation(var7, -128);
                } else {
                  this.playRaiderDefeatAnimation(0, true, var7);
                }
              }
            }
            if (decompiledFrameCompleted1) {
              decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
            }
          }
          if ((decompiledFrameRemainder0) &&
            (decompiledFrameCompleted1) &&
            (decompiledFrameCompleted0) &&
            (var13.field_h.field_g == 3)) {
            if (var13.field_h.hasRoomModifier((byte) -119, 10)) {
              if (param0 == 36864) {
                this.playRaiderVictoryAnimation(param3 ^ -5, var7);
                this.playTileActionEffects(var13, param3 + 5);
              } else {
                if (!param2) {
                  this.field_Y.applyRoomTriggerDetectionEffects(true, 113, param1);
                }
                this.playRaiderDefeatAnimation(~param3, false, var7);
                this.playRoomActivation((byte) 85, var13);
              }
            } else {
              if (param0 != 36864) {
                if (!param2) {
                  this.field_Y.applyRoomEntryDetectionEffects(param1, true, -12331);
                }
                this.playRaiderDefeatAnimation(0, false, var7);
                this.playRoomActivation((byte) 117, var13);
              } else {
                this.playRaiderVictoryAnimation(param3 ^ -5, var7);
                this.playTileActionEffects(var13, param3 ^ 100);
              }
            }
          }
        }
        if (!param2) {
          if (var13.field_h.hasRoomModifier((byte) -72, 13)) {
            this.field_Y.clearTargetRoomAndAdvance(false);
          }
          if ((param0 & 4096) == 0) {
            this.field_Y.resolveFailedRoomAction(param3 ^ -109);
          } else {
            if (var6 != 0) {
              this.field_Y.resetTargetToCurrentTile(param3 ^ 7);
            } else {
              this.field_Y.clearTargetRoomAndAdvance(false);
            }
          }
        }
        if (param3 != -1) {
          discarded$0 = this.tryStartRaidActionCooldown(-79);
        }
        stackIn_101_0 = var13;
        stackIn_102_1 = (var8 == 0) ? false : true;
        stackIn_101_0.field_i = stackIn_102_1;
        this.refreshRaidPresentation(101);
    }

    final void renderScreen(boolean param0) {
        DungeonTileState stackIn_16_0 = null;
        int stackIn_24_0 = 0;
        int stackIn_25_1 = 0;
        int stackIn_30_0 = 0;
        int stackIn_31_1 = 0;
        DungeonViewport stackIn_58_0 = null;
        boolean stackIn_60_1 = false;
        int stackIn_75_0 = 0;
        int stackIn_85_0 = 0;
        int var2;
        String[] var3;
        DungeonTileState var3_ref;
        int var4;
        String var5_ref_String;
        int var5;
        String[] var6_ref_String__;
        int var6;
        int var7;
        String var8_ref_String;
        int var8;
        int var9;
        int var10;
        int var11;
        Raider var12;
        SpriteAnimationPlayer var13;
        String[] var14;
        DungeonWidget var15;
        DungeonTileState var16;
        int var2Lifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var6Lifetime1;
        int var7Lifetime1;
        int var6Lifetime2;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var7Lifetime1Lifetime1;
        DungeonWidget var15Lifetime1;
        var11 = DungeonAssault.field_K;
        super.renderScreen(param0);
        this.field_e.drawOpaque(0, 0);
        if (null == this.field_Y) {
          return;
        }
        if (null != this.field_Y.field_u) {
          DungeonRaidScreen.drawRaiderPreview(10, 57, this.field_Y.field_u);
          var2 = 85;
          var14 = MenuSelectionInput.field_a;
          var3 = var14;
          for (var4 = 0; var4 < var14.length; var4++) {
            var5_ref_String = var14[var4];
            ChatMessage.field_b.drawString(var5_ref_String, 140, var2, 16777215, -1);
            var2 = var2 + ChatMessage.field_b.field_H;
          }
        } else {
          var12 = (Raider) null;
          DungeonRaidScreen.drawRaiderPreview(10, 57, (Raider) null);
        }
        DungeonRaidScreen.drawRaiderStatBars(50, 320, this.field_Y.field_u, this.field_Y.field_i);
        var2Lifetime1 = this.field_Y.field_B;
        if ((var2Lifetime1 == -1 ||
          this.field_Y.field_q == var2Lifetime1) && (this.field_s != -1 &&
          this.field_Y.field_p.isBitSet(this.field_s, (byte) 69))) {
          var2Lifetime1 = this.field_s;
        }
        if (var2Lifetime1 >= 0) {
          stackIn_16_0 = this.field_Y.field_h[var2Lifetime1];
        } else {
          stackIn_16_0 = null;
        }
        var16 = stackIn_16_0;
        var3_ref = var16;
        var4Lifetime1 = 0;
        if ((1 & this.field_Y.field_t) != 0) {
          var4Lifetime1 = 1;
        }
        if (null != this.field_Y.field_u &&
          (this.field_Y.field_u.field_d & 4) != 0) {
          var4Lifetime1 = 1;
        }
        stackIn_24_0 = var4Lifetime1;
        stackIn_25_1 = (this.field_Y.field_B != var2Lifetime1) ? 0 : 1;
        var4Lifetime2 = stackIn_24_0 & stackIn_25_1;
        if (var16 != null &&
          var16.field_h != null) {
          stackIn_30_0 = var4Lifetime2;
          stackIn_31_1 = (var16.field_h.field_g != 2) ? 0 : 1;
          var4Lifetime2 = stackIn_30_0 & stackIn_31_1;
        }
        if (var16 != null) {
          DungeonRaidScreen.drawDungeonTilePreview(518, 57, var16);
          if (var16 != DungeonRoomType.field_n) {
            ColoredTextLineSupport.field_b = DialControlRenderer.wrapTextToWidthLimits(var16.field_h.field_z.toUpperCase(), DungeonWidgetContainer.field_I, -122, ChatMessage.field_b);
            DungeonRoomType.field_n = var16;
          }
          var5 = 85;
          var6_ref_String__ = ColoredTextLineSupport.field_b;
          for (var7 = 0; var6_ref_String__.length > var7; var7++) {
            var8_ref_String = var6_ref_String__[var7];
            ChatMessage.field_b.drawRightAligned(var8_ref_String, 500, var5, 16777215, -1);
            var5 = var5 + ChatMessage.field_b.field_H;
          }
        } else {
          var13 = (SpriteAnimationPlayer) null;
          DungeonRaidScreen.drawFramedSpriteAnimation(518, 57, (SpriteAnimationPlayer) null, DialogMessagePane.field_V);
        }
        DungeonRaidScreen.drawDungeonTileStatBars(590, 320, var16, var4Lifetime2 != 0, this.field_Y.field_i);
        var15 = (DungeonWidget) (this.field_p.beginBackward(-24172));
        while (var15 != null) {
          var15.drawWidgetBackgroundAtOrigin(65);
          var15 = (DungeonWidget) (this.field_p.nextBackward(4));
        }
        QuickChatParameterType.field_e.drawFlippedVertical(172, -QuickChatParameterType.field_e.field_b + 40);
        QuickChatParameterType.field_e.drawFlippedBothAxes(468 - QuickChatParameterType.field_e.field_d, 40 - QuickChatParameterType.field_e.field_b);
        if (null != this.field_x) {
          this.field_x.drawCentered(320, 24, 1699);
        }
        this.field_R.drawDungeon((byte) -55);
        this.checkRaidPanelTimingGuard(-114);
        if (this.field_b != null) {
          this.field_b.renderDialogBackgroundBuffer((byte) -110);
        }
        DungeonRaidScreen.applyScreenLighting();
        this.field_q.drawTooltipTransition((byte) -21);
        if (this.field_b == null) {
          if (this.field_Y.field_k == 4 ||
            null != this.field_Y.field_u &&
            0 == (this.field_Y.field_u.field_o & 6) &&
            (this.field_Y.field_k == 32 ||
            8 == this.field_Y.field_k)) {
            stackIn_58_0 = this.field_R;
            stackIn_60_1 = !(this.field_w) || (0 == this.field_H);
            ((DungeonViewport) (Object) stackIn_58_0).drawDungeonActionOverlay(stackIn_60_1, -1723, this.field_X);
          }
          this.field_R.drawTileHighlight(true);
        }
        var15Lifetime1 = (DungeonWidget) (this.field_p.beginBackward(-24172));
        while (var15Lifetime1 != null) {
          var15Lifetime1.drawWidgetAtHorizontalOffset(0);
          var15Lifetime1 = (DungeonWidget) (this.field_p.nextBackward(4));
        }
        if (!this.field_w ||
          this.field_H == 0) {
          if (this.field_Q) {
            var6 = this.field_N.field_t;
            var7Lifetime1 = this.field_N.field_i;
            var8 = this.field_O.field_t - (-this.field_O.field_q + var6);
            var9 = this.field_N.field_x;
            if (null == GzipDecompressor.field_e) {
              GzipDecompressor.field_e = DungeonMaskArtwork.createGradientHighlightFrame(16744448, 4 + var9, 8, 4 + var8, (byte) 112);
            }
            if (this.field_X % 30 >= 15) {
              PacketBuffer.drawClippedTintedMask(var7Lifetime1 - 2, var6 - 2, (byte) -93, GzipDecompressor.field_e, 16711680, 256);
            } else {
              if (this.field_X <= 0) {
                stackIn_75_0 = (int)((1.0 + Math.cos((double)((float)RaidActionResult.field_a / 10.0f))) * 64.0) + 128;
              } else {
                stackIn_75_0 = 256;
              }
              var10 = stackIn_75_0;
              GzipDecompressor.field_e.drawAdditive(-2 + var6, var7Lifetime1 - 2, var10);
            }
          }
          if (this.field_v) {
            var6Lifetime2 = this.field_z[0].field_t;
            var7Lifetime1Lifetime1 = this.field_z[0].field_i;
            var8Lifetime1 = 166;
            var9Lifetime1 = this.field_z[0].field_x;
            if (SpriteGeometry.field_z == null) {
              SpriteGeometry.field_z = DungeonMaskArtwork.createGradientHighlightFrame(16744448, 4 + var9Lifetime1, 8, var8Lifetime1 + 4, (byte) 115);
            }
            if (15 <= this.field_X % 30) {
              PacketBuffer.drawClippedTintedMask(-2 + var7Lifetime1Lifetime1, -2 + var6Lifetime2, (byte) -96, SpriteGeometry.field_z, 16711680, 256);
            } else {
              if (this.field_X <= 0) {
                stackIn_85_0 = (int)(64.0 * (Math.cos((double)((float)RaidActionResult.field_a / 10.0f)) + 1.0)) + 128;
              } else {
                stackIn_85_0 = 256;
              }
              var10Lifetime1 = stackIn_85_0;
              SpriteGeometry.field_z.drawAdditive(var6Lifetime2 - 2, var7Lifetime1Lifetime1 - 2, var10Lifetime1);
            }
          }
        }
        if (this.field_b != null) {
          for (var6Lifetime1 = 0; var6Lifetime1 < SoftwareRasterizer.field_b.length; var6Lifetime1++) {
            SoftwareRasterizer.field_b[var6Lifetime1] = ChatMessageBuffer.bitwiseAnd(SoftwareRasterizer.field_b[var6Lifetime1] >>> 2, 1061109567);
          }
          this.field_b.drawDialog(-61);
        }
        if (ByteArrayPoolSupport.field_g) {
          EmailValidationError.drawTutorialOverlay(0);
        }
        if (RaiderSelectionWidget.field_S != -1) {
          if (!this.drawRaidAbilityTargetCursor(true)) {
          }
          InsetIconLabelRenderer.drawHoveredTooltipOverlay((byte) 17);
        }
        if (DualLinkNode.field_k &&
          0 < this.field_H) {
          IntrusiveNode.field_c.drawRightAligned(Integer.toString(this.field_H), 630, IntrusiveNode.field_c.field_H + 10, 16777215, -1);
        }
        return;
    }

    final void leaveRaidScreen(int param0, boolean param1) {
        int var3;
        int var4;
        DungeonTileState var5;
        int stackIn_15_0 = 0;
        int stackIn_19_0 = 0;
        var4 = DungeonAssault.field_K;
        if (this.field_w) {
          DungeonRoomType.field_B.writeCipheredByte((byte) -101, 62);
          if (QuickChatPhraseDefinition.field_A) {
            return;
          }
        }
        if (param0 != 17158) {
          var5 = (DungeonTileState) null;
          this.playRoomEntryFeedback((DungeonTileState) null, 46);
        }
        if (ByteArrayPoolSupport.field_g &&
          DungeonAssetInitialization.field_c == 17) {
          DungeonImageButton.switchDungeonScreen(0, param0 ^ 17158, 4, param1);
        } else {
          if (DungeonTooltip.hasNonzeroOption(param0 ^ -17159, GrowableIntArray.field_e)) {
            var3 = param1 ? 1 : 0;
            stackIn_19_0 = (FixedPointVector3.usesStandardClientDisplay(false)) ? 12 : 0;
            DungeonImageButton.switchDungeonScreen(stackIn_19_0, 0, 9, var3 != 0);
          } else {
            if (!FixedPointVector3.usesStandardClientDisplay(false)) {
              var3 = param1 ? 1 : 0;
              stackIn_15_0 = (FixedPointVector3.usesStandardClientDisplay(false)) ? 12 : 0;
              DungeonImageButton.switchDungeonScreen(stackIn_15_0, param0 ^ 17158, 0, var3 != 0);
            } else {
              DungeonImageButton.switchDungeonScreen(0, 0, 12, param1);
            }
          }
        }
    }

    final void refreshRaidMusic(byte param0) {
        DungeonTileState var3 = null;
        int var2 = 0;
        if (this.field_Y.field_B != -1) {
          var3 = this.field_Y.field_h[this.field_Y.field_B];
          var2 = var3.field_p + var3.field_g > 8 ? 1 : 0;
        }
        if (var2 == 0) {
          RaidMusicPlayback.transitionMusicWithVolume(64, RaidPresentationResources.field_Lb, true, true);
        } else {
          RaidMusicPlayback.transitionMusicWithVolume(64, DungeonRoomDefinitions.field_d, true, true);
        }
        if (param0 > -126) {
          this.resetDungeonTileAnimation(true, 28);
        }
    }

    final void updateRaidAmbientAudio(boolean param0, int param1) {
        int var9 = 0;
        int stackIn_12_0 = 0;
        int stackIn_12_1 = 0;
        int stackIn_33_0 = 0;
        int stackIn_33_1 = 0;
        int var3_int;
        DungeonSoundEffectPlayback var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var10;
        PacketBuffer var11;
        int var12;
        DungeonSoundEffectPlayback var3Lifetime1;
        var10 = DungeonAssault.field_K;
        if (!param0) {
          var12 = 0;
          var3_int = var12;
          while (var12 < 4) {
            stackIn_33_0 = 0;
            stackIn_33_1 = this.field_P[var12];
            if (stackIn_33_0 < stackIn_33_1) {
              this.field_P[var12] = this.field_P[var12] - 1;
            }
            var12++;
          }
          if (this.field_P[2] > 0 &&
            0 == DraggableWidgetContainer.nextDungeonRandomInt(0, 100)) {
            this.field_B.addFirst(ArchiveSourceManager.playRandomSoundEffect(0, AnimatedTooltipDisplay.field_v), false);
          }
        } else if (this.field_Y.field_q != -1) {
          var3_int = this.field_Y.field_q / 7;
          var4 = this.field_Y.field_q % 7;
          var5 = 4 * (1 + var3_int >> 1) + (1 + var4 >> 1);
          var6 = 4 * (var3_int >> 1) + 16 + (var4 >> 1);
          var7 = this.field_U[var5];
          var8 = this.field_U[var6];
          for (var9 = 0; var9 < 4; var9++) {
            stackIn_12_0 = ~var9;
            stackIn_12_1 = ~var7;
            if (stackIn_12_0 != stackIn_12_1 &&
              var8 != var9) {
              if (0 < this.field_P[var9]) {
                this.field_P[var9] = this.field_P[var9] - 1;
              }
            } else {
              if (256 > this.field_P[var9]) {
                this.field_P[var9] = this.field_P[var9] + 1;
              }
            }
          }
          if (this.field_P[2] > 0 &&
            0 == DraggableWidgetContainer.nextDungeonRandomInt(0, 100)) {
            this.field_B.addFirst(ArchiveSourceManager.playRandomSoundEffect(0, AnimatedTooltipDisplay.field_v), false);
          }
        } else {
          if (this.field_P[2] > 0 &&
            0 == DraggableWidgetContainer.nextDungeonRandomInt(0, 100)) {
            this.field_B.addFirst(ArchiveSourceManager.playRandomSoundEffect(0, AnimatedTooltipDisplay.field_v), false);
          }
        }
        if (this.field_P[3] > 0 &&
          DraggableWidgetContainer.nextDungeonRandomInt(0, 100) == 0) {
          this.field_T.addFirst(ArchiveSourceManager.playRandomSoundEffect(param1 - 251569954, RaiderTypeDefinitions.field_c), false);
        }
        this.field_D.setScaledVolume(SoundEffectVolumeSettings.field_d * (MembershipBenefitsResources.field_b.field_a * this.field_P[0]) / 96 >> 8);
        this.field_L.setScaledVolume(this.field_P[1] * (TextTemplateBinding.field_f.field_a * SoundEffectVolumeSettings.field_d) / 96 >> 8);
        var3 = (DungeonSoundEffectPlayback) (this.field_B.beginBackward(param1 - 251594126));
        if (param1 != 251569954) {
          var11 = (PacketBuffer) null;
          this.applyHoardRaidResponse(false, (PacketBuffer) null, 74);
        }
        while (var3 != null) {
          var3.field_k.setEffectVolume(var3.field_p * this.field_P[2] >> 2, param1 ^ 251569970);
          var3 = (DungeonSoundEffectPlayback) (this.field_B.nextBackward(4));
        }
        var3Lifetime1 = (DungeonSoundEffectPlayback) (this.field_T.beginBackward(param1 ^ -251590986));
        while (var3Lifetime1 != null) {
          var3Lifetime1.field_k.setEffectVolume(var3Lifetime1.field_p * this.field_P[3] >> 2, -111);
          var3Lifetime1 = (DungeonSoundEffectPlayback) (this.field_T.nextBackward(4));
        }
    }

    private final void clearRaidActionCooldown(boolean param0) {
        if (param0) {
          return;
        }
        this.field_H = 0;
    }

    private final boolean drawRaidAbilityTargetCursor(boolean param0) {
        int stackIn_23_0 = 0;
        int stackIn_41_0 = 0;
        int stackIn_57_0 = 0;
        int stackIn_60_0 = 0;
        int stackIn_61_1 = 0;
        int stackIn_64_0 = 0;
        int stackIn_65_1 = 0;
        Object var2;
        int var3;
        ScreenPoint var4_ref_gg;
        int var4;
        int var5;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime1Lifetime1;
        var5 = DungeonAssault.field_K;
        if (null == this.field_y) {
          return false;
        }
        var2 = null;
        if (ProgressDialog.field_ob instanceof RaiderSelectionWidget) {
          var2 = ((RaiderSelectionWidget) (ProgressDialog.field_ob)).field_V;
        }
        var3 = this.field_y.field_n.field_s;
        if (!param0) {
          return true;
        }
        if (LayeredWidgetTreeNode.field_Lb == var3 &&
          this.field_G != -1) {
          var4_ref_gg = this.field_R.getTileScreenPosition(this.field_G, -15390);
          AchievementScreenEffects.field_d[0].draw(-(AchievementScreenEffects.field_d[0].field_E >> 1) + var4_ref_gg.field_f, -(AchievementScreenEffects.field_d[0].field_G >> 1) + var4_ref_gg.field_b);
        }
        if (this.field_s != -1) {
          if ((LayeredWidgetTreeNode.field_dc == var3 ||
            var3 == LayeredWidgetTreeNode.field_Nb) &&
            -1 == this.field_G) {
            if (this.field_Y.isTileSelectable(this.field_s, 27747)) {
              stackIn_23_0 = (this.field_s != 24) ? 1 : 0;
            } else {
              stackIn_23_0 = 0;
            }
            var4 = stackIn_23_0;
            if (var4 != 0 &&
              this.field_Y.field_p.isBitSet(this.field_s, (byte) 66)) {
              var4 = 0;
            }
            if (var4 != 0) {
              AchievementScreenEffects.field_d[0].draw(RaiderSelectionWidget.field_S - 16, SpriteAnimation.field_h - 16);
            } else {
              AchievementScreenEffects.field_d[1].draw(RaiderSelectionWidget.field_S - 16, SpriteAnimation.field_h - 16);
            }
            return true;
          }
          if (LayeredWidgetTreeNode.field_Lb == var3 &&
            this.field_I == -1) {
            if (this.field_s != -1) {
              if (this.field_s != this.field_G) {
                stackIn_41_0 = (this.field_s != 24) ? 1 : 0;
              } else {
                stackIn_41_0 = 0;
              }
            } else {
              stackIn_41_0 = 0;
            }
            var4Lifetime2 = stackIn_41_0;
            if (var4Lifetime2 != 0 &&
              this.field_Y.field_p.isBitSet(this.field_s, (byte) 72)) {
              var4Lifetime2 = 0;
            }
            if (var4Lifetime2 == 0) {
              AchievementScreenEffects.field_d[1].draw(RaiderSelectionWidget.field_S - 16, SpriteAnimation.field_h - 16);
            } else {
              AchievementScreenEffects.field_d[0].draw(-16 + RaiderSelectionWidget.field_S, -16 + SpriteAnimation.field_h);
            }
            return true;
          }
        }
        if (var2 != null) {
          if ((var3 == LayeredWidgetTreeNode.field_nc ||
            var3 == LayeredWidgetTreeNode.field_Ib) &&
            -1 == this.field_G) {
            stackIn_57_0 = (0 != ((Raider) (var2)).field_n.field_z) ? 0 : 1;
            var4Lifetime1 = stackIn_57_0;
            if (LayeredWidgetTreeNode.field_Ib == var3) {
              stackIn_60_0 = var4Lifetime1;
              if (((Raider) (var2)).field_n.field_z != 1) {
                stackIn_61_1 = 0;
              } else {
                stackIn_61_1 = 1;
              }
              var4Lifetime1 = stackIn_60_0 | stackIn_61_1;
            }
            stackIn_64_0 = var4Lifetime1;
            if (0 != (6 & ((Raider) (var2)).field_o)) {
              stackIn_65_1 = 0;
            } else {
              stackIn_65_1 = 1;
            }
            var4Lifetime1Lifetime1 = stackIn_64_0 & stackIn_65_1;
            if (var4Lifetime1Lifetime1 == 0) {
              GlowingOrbAnimation.field_e[1].draw(-16 + RaiderSelectionWidget.field_S, -16 + SpriteAnimation.field_h);
            } else {
              GlowingOrbAnimation.field_e[0].draw(-16 + RaiderSelectionWidget.field_S, SpriteAnimation.field_h - 16);
            }
            return true;
          }
          if (var3 == LayeredWidgetTreeNode.field_Mb &&
            this.field_G == -1) {
            if ((((Raider) (var2)).field_o & 4) != 0 &&
              ((Raider) (var2)).field_g > 0) {
              AccountNameAvailabilityValidator.field_r.draw(RaiderSelectionWidget.field_S - 16, SpriteAnimation.field_h - 16);
            } else {
              AccountNameAvailabilityValidator.field_r.drawSilhouette(-16 + RaiderSelectionWidget.field_S, SpriteAnimation.field_h - 16, 4210752);
            }
            return true;
          }
          if (var3 == LayeredWidgetTreeNode.field_Zb &&
            this.field_G == -1 &&
            RaiderSelectionWidget.field_S != -1) {
            if (var2 != this.field_y &&
              (((Raider) (var2)).field_o & 6) == 0) {
              GlowingOrbAnimation.field_e[0].draw(-16 + RaiderSelectionWidget.field_S, -16 + SpriteAnimation.field_h);
            } else {
              GlowingOrbAnimation.field_e[1].draw(RaiderSelectionWidget.field_S - 16, -16 + SpriteAnimation.field_h);
            }
            return true;
          }
        }
        return false;
    }

    final boolean handleRaidPacket(int param0) {
        CipherPacketBuffer var2 = IntHashTable.field_c;
        if (IncomingGamePacketState.field_c == 59) {
          this.clearRaidActionCooldown(false);
          this.applyRaiderMovementResponse((byte) -110, (PacketBuffer) (var2), false);
          return true;
        }
        if (IncomingGamePacketState.field_c == 66) {
          this.clearRaidActionCooldown(false);
          this.showRoomEncounterResult(false, var2, this.field_Y.field_B, 4743);
          return true;
        }
        if (IncomingGamePacketState.field_c == 65) {
          this.clearRaidActionCooldown(false);
          this.applyRaiderAbilityResponse(-67, var2, false);
          return true;
        }
        if (IncomingGamePacketState.field_c == 70) {
          this.clearRaidActionCooldown(false);
          this.field_Y.setCombatMode(false, 8);
          return true;
        }
        if (IncomingGamePacketState.field_c == 67) {
          this.clearRaidActionCooldown(false);
          this.field_Y.field_o = ((PacketBuffer) ((Object) var2)).readUnsignedMedium(-118);
          this.field_Y.field_y = ((PacketBuffer) ((Object) var2)).readUnsignedMedium(-97);
          this.field_Y.field_l = ((PacketBuffer) ((Object) var2)).readUnsignedMedium(-119);
          this.revealRaidEntranceAndShowSetup(104);
          return true;
        }
        if (IncomingGamePacketState.field_c == 68) {
          this.clearRaidActionCooldown(false);
          this.applyHoardRaidResponse(false, var2, -33);
          return true;
        }
        if (param0 != 0) {
          this.field_H = 90;
          return false;
        }
        return false;
    }

    final void announceStolenTreasure(byte param0) {
        this.setRaidMessage(StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(this.field_C)}, ProgressDialog.field_qb, 30496), -8963);
        if (param0 >= -107) {
          DungeonRaidScreen.serviceAudioAndPruneFinishedSounds((byte) 51);
        }
        DungeonImageButton.playDungeonSoundEffect(64, EmailFormatValidator.field_n);
        this.updateRaidEndState((byte) -119);
    }

    private final void playRaiderVictoryAnimation(int param0, Raider param1) {
        try {
          param1.field_b.playOnceThenIdle(95, param1.field_n.field_t);
          if (param0 != 4) {
            this.field_N = (MultiStateSpriteButton) null;
          }
          RaidMusicPlayback.transitionMusicWithVolume(64, RaidPresentationResources.field_Lb, true, true);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "go.VC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static String formatTimestamp(long param0, int param1) {
        TextLayout.field_a.setTime(new Date(param0));
        int var3 = TextLayout.field_a.get(7);
        int var4 = TextLayout.field_a.get(5);
        int var5 = TextLayout.field_a.get(2);
        int var6 = TextLayout.field_a.get(1);
        int var8 = 66 % ((param1 + 54) / 54);
        int var7 = TextLayout.field_a.get(11);
        int var9 = TextLayout.field_a.get(12);
        int var10 = TextLayout.field_a.get(13);
        return AsyncUrlDownload.field_e[var3 - 1] + ", " + var4 / 10 + var4 % 10 + "-" + MultiStateSpriteButton.field_F[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var9 / 10 + var9 % 10 + ":" + var10 / 10 + var10 % 10 + " GMT";
    }

    private final void refreshRaidControlTooltips(int param0) {
        DungeonTileState stackIn_8_0 = null;
        String[] var2;
        DungeonTileState var2_ref;
        String var3_ref_String;
        int var3;
        int var4;
        String[] var5;
        DungeonTileState var6;
        var4 = DungeonAssault.field_K;
        if (null != this.field_Y.field_u &&
          this.field_Y.field_u.field_n.field_s != -1) {
          var5 = this.field_Y.field_u.field_n.field_d;
          var2 = var5;
          var3_ref_String = StandardContentDialog.substituteIndexedPlaceholders(new String[]{this.field_Y.field_u.field_n.field_F.toUpperCase()}, "<col=178B8B><%0></col>", 30496);
          this.field_O.field_n = (DungeonTooltip) ((Object) new TextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{var5[0]}, PasswordValidator.field_m, 30496), StandardContentDialog.substituteIndexedPlaceholders(new String[]{var3_ref_String}, var5[1], 30496)));
        } else {
          this.field_O.field_n = null;
        }
        if (this.field_Y.field_B != -1) {
          stackIn_8_0 = this.field_Y.field_h[this.field_Y.field_B];
        } else {
          stackIn_8_0 = null;
        }
        var6 = stackIn_8_0;
        var2_ref = var6;
        if (var2_ref != null) {
          if (var6.field_h.field_g != 1) {
            if (3 != var6.field_h.field_g) {
              if (!var6.field_h.hasRoomModifier((byte) -123, 15)) {
                this.field_N.field_n = (DungeonTooltip) ((Object) new TextTooltip(LoginPanel.field_L, AchievementIconEntry.field_l, NameSuggestionsPanel.field_Q));
              } else {
                this.field_N.field_n = (DungeonTooltip) ((Object) new TextTooltip(LoginPanel.field_L, IntegerListNode.field_k, NameSuggestionsPanel.field_Q));
              }
            } else {
              this.field_N.field_n = (DungeonTooltip) ((Object) new TextTooltip(RaiderTypeImageButton.field_S, GameAppletShell.field_k, CheckboxWidget.field_I));
            }
          } else {
            this.field_N.field_n = (DungeonTooltip) ((Object) new TextTooltip(RaidTargetSelectionState.field_b, DungeonTileState.field_d, PasswordValidator.field_o));
          }
        }
        this.field_r.field_n = (DungeonTooltip) ((Object) new TextTooltip(ClientWidgetTheme.field_b, RaidActionResult.field_f, MainMenuTitleArtwork.field_e));
        this.field_t.field_n = (DungeonTooltip) ((Object) new TextTooltip(ArchiveProvider.field_d, MarkerSliderWidget.field_I, DecodedSpriteMetrics.field_b));
        var3 = 14 / ((9 - param0) / 56);
        if (32 == this.field_Y.field_k) {
          this.field_N.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StrongCacheEntry.field_H));
        }
    }

    private final void submitRaiderAbility(PacketBuffer param0, int param1) {
        if (this.field_w) {
          if (!this.tryStartRaidActionCooldown(56)) {
            return;
          }
          DungeonRoomType.field_B.writeCipheredByte((byte) -114, 64);
          DungeonRoomType.field_B.writeByte(6, param0.position);
          DungeonRoomType.field_B.writeBytes(param0.payload, 1, param0.position, 0);
          return;
        }
        try {
          if (param1 < 106) {
            this.renderScreen(false);
          }
          param0.position = 0;
          this.applyRaiderAbilityResponse(-67, param0, true);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "go.UC(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    DungeonRaidScreen(boolean param0, CombatState param1, DungeonRaidScreen param2) {
        this(param0, param1);
        try {
          if (DungeonViewSettings.field_Lb) {
            this.field_R = (DungeonViewport) ((Object) new OverheadDungeonViewport(this, 320, 240));
          } else {
            if (param2.field_R instanceof IsometricDungeonViewport) {
              this.field_R = (DungeonViewport) ((Object) new IsometricDungeonViewport(this, (IsometricDungeonViewport) (param2.field_R)));
            } else {
              this.field_R = (DungeonViewport) ((Object) new IsometricDungeonViewport(this, 320, 210));
            }
          }
          this.field_P = param2.field_P;
          this.field_L = param2.field_L;
          this.field_T = param2.field_T;
          this.field_B = param2.field_B;
          this.field_D = param2.field_D;
          this.field_U = param2.field_U;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "go.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    private final void applyHoardRaidResponse(boolean param0, PacketBuffer param1, int param2) {
        RaidSetupAndResultsDialog dupTemp$3 = null;
        int var4_int = 0;
        int var5 = 0;
        RaidSetupAndResultsDialog var6 = null;
        int var7 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var7 = DungeonAssault.field_K;
        try {
          var4_int = 18 % ((71 - param2) / 49);
          this.field_C = param1.readUnsignedShort(0);
          var5 = param1.readUnsignedByte(true);
          if (this.field_b instanceof RaidSetupAndResultsDialog) {
            var6 = (RaidSetupAndResultsDialog) (this.field_b);
          } else {
            dupTemp$3 = new RaidSetupAndResultsDialog(this);
            var6 = dupTemp$3;
            this.field_b = (DungeonModalDialog) ((Object) dupTemp$3);
          }
          if (var5 != 0) {
            if (!param0) {
              this.field_Y.setRaidOutcome(32768, 2);
            }
            var6.startTreasureAnimationWithCasualties(15 & var5, this.field_C, (byte) 1);
          } else {
            if (!param0) {
              this.field_Y.setRaidOutcome(32768, 1);
            }
            var6.startTreasureAnimationWithoutCasualties((byte) 101, this.field_C);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("go.W(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void refreshRaiderAndRoomIndicators(boolean param0) {
        int var3_int = 0;
        int var2 = 0;
        Raider var4_ref_hb;
        int var5;
        Raider[] var6;
        int stackIn_22_0 = 0;
        int stackIn_23_1 = 0;
        int stackIn_25_0 = 0;
        int stackIn_26_1 = 0;
        DungeonTileState var3;
        int var4;
        int var4Lifetime1;
        int var4Lifetime2;
        var5 = DungeonAssault.field_K;
        var6 = this.field_Y.field_A;
        for (var3_int = 0; var6.length > var3_int; var3_int++) {
          var4_ref_hb = var6[var3_int];
          if (var4_ref_hb != null) {
            var4_ref_hb.field_i = DungeonRaidScreen.buildRaiderStatusIndicators(var4_ref_hb, this.field_Y.field_i);
          }
        }
        if (param0) {
          this.field_W = (String) null;
        }
        for (var2 = 0; 49 > var2; var2++) {
          var3 = this.field_Y.field_h[var2];
          if (var3 != null) {
            var4 = 0;
            if (0 != (1 & this.field_Y.field_t)) {
              var4 = 1;
            }
            if (this.field_Y.field_u != null &&
              0 != (4 & this.field_Y.field_u.field_d)) {
              var4 = 1;
            }
            stackIn_22_0 = var4;
            if (this.field_Y.field_B != var2) {
              stackIn_23_1 = 0;
            } else {
              stackIn_23_1 = 1;
            }
            var4Lifetime1 = stackIn_22_0 & stackIn_23_1;
            stackIn_25_0 = var4Lifetime1;
            if (var3.field_h.field_g != 2) {
              stackIn_26_1 = 0;
            } else {
              stackIn_26_1 = 1;
            }
            var4Lifetime2 = stackIn_25_0 & stackIn_26_1;
            var3.field_f = DungeonRaidScreen.createRoomStatAndStatusIndicators(var3, this.field_Y.field_j.isBitSet(var2, (byte) 79), var4Lifetime2 != 0, this.field_Y.field_i);
          }
        }
    }

    private final void resumeRaidAfterEncounter(int param0) {
        if (this.field_w) {
          if (!this.tryStartRaidActionCooldown(105)) {
            return;
          }
          DungeonRoomType.field_B.writeCipheredByte((byte) -78, 68);
          return;
        }
        this.field_Y.setCombatMode(false, 8);
        if (param0 != 68) {
          Raider var3 = (Raider) null;
          this.targetRaiderAbility((Raider) null, (Raider) null, -76, (byte) -21);
        }
    }

    private final void setRaidMessage(String param0, int param1) {
        try {
          if (param1 != -8963) {
            this.field_U = (int[]) null;
          }
          this.field_W = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "go.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void buildRaidControls(int param0) {
        int var4 = 0;
        int var2;
        int var3;
        int var5;
        TexturedTitleSprite stackIn_13_1 = null;
        var5 = DungeonAssault.field_K;
        if (param0 != 18014) {
          return;
        }
        this.resetScreenWidgets();
        var2 = -DungeonRoomDefinitions.field_g[0].field_v + 888 >> 1;
        this.field_r = SocialListConnectionState.createRaidActionSpriteButton(var2, (byte) -115, DungeonRoomDefinitions.field_g[0], 506);
        this.field_N = SocialListConnectionState.createRaidActionSpriteButton(var2, (byte) -123, DungeonRoomDefinitions.field_g[1], 464);
        this.field_t = SocialListConnectionState.createRaidActionSpriteButton(var2, (byte) -125, DungeonRoomDefinitions.field_g[2], 548);
        this.field_O = SocialListConnectionState.createRaidActionSpriteButton(var2, (byte) -114, DungeonRoomDefinitions.field_g[3], 590);
        this.field_J = ValidationStatusWidget.createLabeledMenuButton(-ClientSocialListSupport.field_i.field_y + 164 >> 1, (32 - ClientSocialListSupport.field_i.field_v >> 1) + 8, IntrusiveNode.field_c, ClientSocialListSupport.field_i, param0 - 18125, TextLayout.field_d);
        this.field_K = ValidationStatusWidget.createLabeledMenuButton(476 + (-ClientSocialListSupport.field_i.field_y + 164 >> 1), 8 + (32 - ClientSocialListSupport.field_i.field_v >> 1), IntrusiveNode.field_c, ClientSocialListSupport.field_i, -109, FullscreenNoticeType.field_a);
        var3 = 424;
        this.field_M = new ButtonSelectionGroup(false);
        this.field_z = new RaiderSelectionWidget[4];
        for (var4 = 0; 4 > var4; var4++) {
          if (null != this.field_Y.field_A[var4]) {
            this.field_z[var4] = new RaiderSelectionWidget(this.field_Y, this.field_Y.field_A[var4], 10 + 42 * var4, var3);
            this.field_M.addButtonToGroup((DungeonImageButton) (this.field_z[var4]), (byte) -20);
            this.field_p.addFirst(this.field_z[var4], false);
          }
        }
        this.field_p.addFirst(this.field_r, false);
        this.field_p.addFirst(this.field_N, false);
        this.field_p.addFirst(this.field_t, false);
        this.field_p.addFirst(this.field_O, false);
        this.field_p.addFirst(this.field_J, false);
        this.field_p.addFirst(this.field_K, false);
        if (null == this.field_Y.field_f) {
          stackIn_13_1 = null;
        } else {
          stackIn_13_1 = new TexturedTitleSprite(IntrusiveNode.field_c, this.field_Y.field_f, MasteryOrbTheme.field_c);
        }
        this.field_x = stackIn_13_1;
        this.field_q = new AnimatedTooltipDisplay(180, 401, 280, 79);
        this.renderRaidMessagePanel((byte) -70);
    }

    private final void showRoomEncounterResult(boolean param0, PacketBuffer param1, int param2, int param3) {
        int stackIn_17_0 = 0;
        int stackIn_41_0 = 0;
        int stackIn_44_0 = 0;
        Object stackIn_95_0 = null;
        boolean stackIn_96_1 = false;
        RuntimeException stackIn_100_0 = null;
        StringBuilder stackIn_100_1 = null;
        String stackIn_101_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        DungeonTileState var6 = null;
        Raider var7 = null;
        int var8 = 0;
        Object var9 = null;
        String var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        String var18 = null;
        String var19 = null;
        String var20 = null;
        String var18Lifetime1;
        String var18Lifetime2;
        int var8Lifetime1;
        var17 = DungeonAssault.field_K;
        try {
          var5_int = param1.readUnsignedShort(param3 - 4743);
          if (param3 != 4743) {
            field_V = (String) null;
          }
          boolean decompiledFrameRemainder0 = true;
          boolean decompiledFrameCompleted2 = true;
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameCompleted0 = true;
          var6 = this.field_Y.field_h[param2];
          var7 = this.field_Y.field_u;
          var8 = 0;
          if (var6.field_h.field_g == 1) {
            if (36864 != var5_int) {
              if (20480 == var5_int) {
                var9 = new RaidEncounterDialog(var7, var6, true, RememberedLoginMethod.field_d);
              } else {
                if (0 != (var5_int & 2048)) {
                  var9 = new RaidEncounterDialog(var7, var6, false, AchievementSubmissionSupport.field_a);
                } else {
                  var9 = new RaidEncounterDialog(var7, var6, false, GrowableIntArray.field_c);
                }
              }
            } else {
              var9 = new RaidEncounterDialog(var7, var6, true, UsernameLoginCredentials.field_l);
            }
          } else {
            if (2 == var6.field_h.field_g) {
              stackIn_17_0 = ((var5_int & 32768) == 0) ? 0 : 1;
              var8Lifetime1 = stackIn_17_0;
              if (var6.field_h.hasRoomModifier((byte) -54, 7) &&
                var8Lifetime1 != 0) {
                var9 = new RaidEncounterDialog(var7, var6, false, StandardContentDialog.substituteIndexedPlaceholders(new String[]{var6.field_h.field_z}, DirectByteStorage.field_i, 30496));
                decompiledFrameRemainder0 = false;
              }
              else {
                if ((16384 & var5_int) != 0 &&
                  !param0) {
                  this.field_Y.applyRoomEntryDetectionEffects(param2, true, param3 - 17074);
                }
                if ((16384 & var5_int) == 0 &&
                  var8Lifetime1 == 0) {
                  var10 = RaidActionResult.field_h;
                } else {
                  var10 = CachedResourceArchiveFactory.field_d;
                }
                if ((1024 & var5_int) != 0 &&
                  var7.field_n.hasAbility(LayeredWidgetTreeNode.field_jc, -120)) {
                  var10 = var10 + " <col=FF8000>" + StandardContentDialog.substituteIndexedPlaceholders(new String[]{var7.field_n.field_F}, GuestPlayConfirmationForm.field_N, 30496) + "</col> ";
                  var18 = var10;
                  var10 = var18;
                  var18Lifetime2 = var10;
                  var10 = var18Lifetime2;
                }
                if (var6.field_h.hasRoomModifier((byte) -74, 3) &&
                  (var5_int & 16384) == 0) {
                  if ((4096 & var5_int) != 0) {
                    var9 = new RaidEncounterDialog(var7, var6, true, var10 + " " + RaiderDetailsTooltip.field_e);
                  } else {
                    if ((var5_int & 2048) == 0) {
                      var9 = new RaidEncounterDialog(var7, var6, false, var10 + " " + GrowableIntArray.field_c);
                    } else {
                      var9 = new RaidEncounterDialog(var7, var6, false, var10 + " " + AchievementSubmissionSupport.field_a);
                    }
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  if (var6.field_h.hasRoomModifier((byte) -107, 15) &&
                    0 == (16384 & var5_int)) {
                    var9 = new RaidEncounterDialog(var7, var6, true, var10 + " " + DungeonRoomPreviewState.field_d);
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    stackIn_41_0 = ((var5_int & 8192) == 0) ? 0 : 1;
                    var11 = stackIn_41_0;
                    stackIn_44_0 = (0 == (4096 & var5_int)) ? 0 : 1;
                    var12 = stackIn_44_0;
                    var13 = 7 & var5_int;
                    var14 = -1;
                    if (0 != (var5_int & 1024) &&
                      var7.field_n.hasAbility(LayeredWidgetTreeNode.field_mc, 89)) {
                      var14 = ModalDialogHost.nextDungeonRandomIntInRange(-1 + var13, false, 1);
                    }
                    var15 = -1;
                    if ((512 & var5_int) != 0) {
                      if (var6.field_h.hasRoomModifier((byte) -83, 17)) {
                        var16 = 1;
                        if (var12 == 0) {
                          var16 = 0;
                        }
                        var15 = ModalDialogHost.nextDungeonRandomIntInRange(-1 + var13, false, var16);
                        var13--;
                      } else {
                        var13--;
                      }
                    } else {
                      var13--;
                    }
                    while (true) {
                      if (var11 != 0) {
                        if (var8Lifetime1 != 0) {
                          var19 = var10 + " " + HighscoreLookupRequest.field_m;
                          var10 = var19;
                          if (var13 <= 0 &&
                            var12 != 0) {
                            var9 = new RaidEncounterDialog(var7, var6, true, var19 + " " + RegistrationAgreementPane.field_K);
                            decompiledFrameCompleted2 = false;
                            break;
                          }
                        } else {
                          var18Lifetime1 = var10 + " " + AccountNameResponses.field_c;
                          var10 = var18Lifetime1;
                          if (var15 == var13) {
                            var10 = var18Lifetime1 + " <col=FF8000>" + StandardContentDialog.substituteIndexedPlaceholders(new String[]{var6.field_h.field_z}, IterableNodeHashTable.field_h, 30496) + "</col>";
                          }
                          if (var13 == 0 &&
                            var12 != 0) {
                            var9 = new RaidEncounterDialog(var7, var6, true, var10 + " " + IsometricDungeonViewport.field_p);
                            decompiledFrameCompleted1 = false;
                            break;
                          }
                        }
                      }
                      var20 = var10 + " " + RaiderTypeImageButton.field_R;
                      var10 = var20;
                      var11 = 1;
                      if (var13 == var14) {
                        var10 = var20 + " <col=FF8000>" + StandardContentDialog.substituteIndexedPlaceholders(new String[]{var7.field_n.field_F}, DungeonTutorialPages.field_e, param3 ^ 26023) + "</col>";
                      }
                      if (var13 <= 0 &&
                        var12 == 0) {
                        var9 = new RaidEncounterDialog(var7, var6, false, var10 + " " + RaiderDefinition.field_i);
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      var13--;
                    }
                  }
                }
              }
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted2) &&
              (decompiledFrameCompleted1) &&
              (decompiledFrameCompleted0)) {
              if (var6.field_h.field_g == 3) {
                if (var6.field_h.hasRoomModifier((byte) -122, 10)) {
                  if (var5_int == 36864) {
                    var9 = new RaidEncounterDialog(var7, var6, true, DungeonWidgetContainer.field_G);
                  } else {
                    var9 = new RaidEncounterDialog(var7, var6, false, StartupRenderingSupport.field_a);
                  }
                } else {
                  if (var5_int != 36864) {
                    var9 = new RaidEncounterDialog(var7, var6, false, ResourceArchive.field_b);
                  } else {
                    var9 = new RaidEncounterDialog(var7, var6, true, AwtRasterBuffer.field_c);
                  }
                }
              } else {
                var9 = null;
              }
            }
          }
          if (var9 != null) {
            if (this.field_b != null) {
              this.field_b.disposeDialogWidgets(-117);
              this.field_b = null;
            }
            stackIn_95_0 = var9;
            stackIn_96_1 = (param0);
            ((RaidEncounterDialog) (stackIn_95_0)).field_t = stackIn_96_1;
            ((RaidEncounterDialog) (var9)).field_B = var5_int;
            this.field_b = (DungeonModalDialog) (var9);
            ((RaidEncounterDialog) (var9)).field_w = this;
            ((RaidEncounterDialog) (var9)).field_q = param2;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_100_0 = var5;
          stackIn_100_1 = new StringBuilder().append("go.GC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_101_2 = "null";
          } else {
            stackIn_101_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_100_0), ((StringBuilder) (Object) stackIn_100_1).append(stackIn_101_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void refreshRaidPhaseMessage(int param0) {
        int var3;
        var3 = DungeonAssault.field_K;
        if (param0 != 27989) {
          this.field_E = (String) null;
        }
        if (4 != this.field_Y.field_k) {
          if (this.field_Y.field_k != 8) {
            if (this.field_Y.field_k == 16) {
              this.setRaidMessage(TutorialScrollResources.field_d, -8963);
            } else {
              if (this.field_Y.field_k == 32) {
                this.setRaidMessage(DiskArchiveRequest.field_E, -8963);
              }
            }
          } else {
            if (this.field_Y.field_u != null) {
              this.setRaidMessage(WidgetStyle.field_g, -8963);
            } else {
              this.setRaidMessage(NodeHashTableIterator.field_b, param0 ^ -20056);
            }
          }
        } else {
          this.setRaidMessage(DropTargetWidgetContainer.field_I, param0 - 36952);
        }
    }

    DungeonRaidScreen(boolean param0, CombatState param1) {
        PlainTextTooltip dupTemp$1 = null;
        PlainTextTooltip dupTemp$2 = null;
        boolean stackIn_4_1 = false;
        RuntimeException stackIn_37_0 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var3 = null;
        int var3_int = 0;
        RuntimeException var3_ref = null;
        int var4 = 0;
        Raider[] var4_ref_hb__ = null;
        int var5 = 0;
        int[] var6 = null;
        Raider var6_ref = null;
        int[] var8 = null;
        int[] var9 = null;
        Raider[] var10 = null;
        Raider var11 = null;
        int[] var12 = null;
        Raider[] var13 = null;
        DungeonTileState var14 = null;
        int[] var15 = null;
        int[] var16 = null;
        IntrusiveDeque discarded$0 = new IntrusiveDeque();
        Raider[] var4_ref_hb__Lifetime1;
        Raider var6_refLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        this.field_v = true;
        this.field_y = null;
        this.field_Q = true;
        this.field_W = DropTargetWidgetContainer.field_I;
        this.field_X = 0;
        try {
          stackIn_4_1 = (param0);
          this.field_w = stackIn_4_1;
          var15 = GrowableIntArray.field_e;
          var9 = var15;
          var8 = var9;
          var3 = var8;
          for (var4 = 0; 8 > var4; var4++) {
            var15[var4] = 0;
          }
          this.field_Y = param1;
          this.refreshRaidPhaseMessage(27989);
          this.buildRaidBackground(false);
          this.initializeRaidEffects(7872);
          this.buildRaidControls(18014);
          if (ByteArrayPoolSupport.field_g) {
            DiskCacheWorker.field_d = 0;
            ArchiveProvider.field_a = new int[this.field_Y.field_A.length][];
            var10 = this.field_Y.field_A;
            for (var4Lifetime1 = 0; var10.length > var4Lifetime1; var4Lifetime1++) {
              var11 = var10[var4Lifetime1];
              if (var11 != null) {
                var16 = new int[4];
                var12 = var16;
                var6 = var12;
                var6[1] = var11.field_n.field_r;
                var6[0] = var11.field_n.field_m;
                var6[2] = var11.field_n.field_b;
                var6[3] = var11.field_n.field_o;
                ArchiveProvider.field_a[var11.field_j] = var16;
              }
            }
            TextTemplateVariables.showTutorialStep(60, 0);
          }
          this.refreshRaiderAndRoomIndicators(false);
          if (null == InstructionsScreen.field_r) {
            SpriteGeometry.field_F = new DungeonTooltip[4];
            InstructionsScreen.field_r = new DungeonTooltip[4];
            dupTemp$1 = new PlainTextTooltip(InteractiveWidget.field_H.lookupTemplateVariable("attack", -53));
            SpriteGeometry.field_F[0] = (DungeonTooltip) ((Object) dupTemp$1);
            InstructionsScreen.field_r[0] = (DungeonTooltip) ((Object) dupTemp$1);
            dupTemp$2 = new PlainTextTooltip(InteractiveWidget.field_H.lookupTemplateVariable("defence", -126));
            SpriteGeometry.field_F[1] = (DungeonTooltip) ((Object) dupTemp$2);
            InstructionsScreen.field_r[1] = (DungeonTooltip) ((Object) dupTemp$2);
            InstructionsScreen.field_r[2] = (DungeonTooltip) ((Object) new PlainTextTooltip(InteractiveWidget.field_H.lookupTemplateVariable("dodge", -96)));
            InstructionsScreen.field_r[3] = (DungeonTooltip) ((Object) new PlainTextTooltip(InteractiveWidget.field_H.lookupTemplateVariable("sneak", -48)));
            SpriteGeometry.field_F[2] = (DungeonTooltip) ((Object) new PlainTextTooltip(InteractiveWidget.field_H.lookupTemplateVariable("snare", -115)));
            SpriteGeometry.field_F[3] = (DungeonTooltip) ((Object) new PlainTextTooltip(InteractiveWidget.field_H.lookupTemplateVariable("detect", -89)));
          }
          var3_int = 0;
          var13 = this.field_Y.field_A;
          var4_ref_hb__ = var13;
          for (var5 = 0; var5 < var13.length; var5++) {
            var6_ref = var13[var5];
            if (null != var6_ref) {
              var3_int++;
            }
          }
          if (var3_int == 1) {
            var4_ref_hb__Lifetime1 = this.field_Y.field_A;
            for (var5Lifetime1 = 0; var5Lifetime1 < var4_ref_hb__Lifetime1.length; var5Lifetime1++) {
              var6_refLifetime1 = var4_ref_hb__Lifetime1[var5Lifetime1];
              if (null != var6_refLifetime1) {
                this.field_Y.field_u = var6_refLifetime1;
              }
            }
          }
          if (this.field_Y.field_u != null) {
            this.selectActiveRaider((byte) 70, this.field_Y.field_u);
          }
          for (var4Lifetime2 = 0; var4Lifetime2 < 49; var4Lifetime2++) {
            if (this.field_Y.field_p.isBitSet(var4Lifetime2, (byte) 96)) {
              var14 = this.field_Y.field_h[var4Lifetime2];
              var14.field_c = new SpriteAnimationPlayer(var14.field_h.field_d);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_37_0 = var3_ref;
          stackIn_37_1 = new StringBuilder().append("go.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_37_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(')').toString());
        }
    }

    static {
        field_F = "Pit";
        field_V = "TOP DOWN";
    }
}
