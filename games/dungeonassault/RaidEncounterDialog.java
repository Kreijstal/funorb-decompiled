/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaidEncounterDialog extends DungeonModalDialog {
    static int field_E;
    DungeonRaidScreen field_w;
    private DungeonTileState field_F;
    static FieldValidationState field_A;
    private boolean field_s;
    private int field_H;
    private int field_r;
    int field_q;
    boolean field_t;
    private RgbSprite field_m;
    private Raider field_n;
    private String field_D;
    private MultiStateSpriteButton field_z;
    private SpriteAnimationPlayer field_p;
    int field_B;
    private RgbSprite field_y;
    private RgbSprite field_o;
    private int field_C;
    static String field_v;
    private boolean field_u;
    private RgbSprite field_I;
    private boolean field_x;

    final static void recordRankingsRow(int param0, byte param1, int param2, int param3, int param4, int param5) {
        DialogMessagePane.field_Q[SoundCache.field_d] = param0;
        WhirlpoolHasher.field_k[SoundCache.field_d] = SoundCache.field_d;
        SavedRasterState.field_t[SoundCache.field_d] = param5;
        if (!(param5 <= SectorCacheStore.field_d)) {
          OverlayActionState.field_d = param5;
        }
        if (param1 >= -48) {
          RaidEncounterDialog.recordRankingsRow(113, (byte) -124, -63, 82, 80, 14);
        }
        if (!(param5 >= DungeonGridDimensions.field_e)) {
          SingleChildWidgetContainer.field_B = param5;
        }
        DungeonMaskArtwork.field_d[SoundCache.field_d] = param2;
        IntrusiveNodeHashTable.field_m[SoundCache.field_d] = param3;
        CrossfadingMidiPcmStream.field_w[SoundCache.field_d] = param4;
        int var6 = param4 + param2 + param3;
        int var7 = var6 == 0 ? 0 : 1000 * param2 / var6;
        TextHotspotBounds.field_n[SoundCache.field_d] = var7;
        if (!(var7 >= SingleChildWidgetContainer.field_B)) {
          SingleChildWidgetContainer.field_B = var7;
        }
        SoundCache.field_d = SoundCache.field_d + 1;
        if (var7 > OverlayActionState.field_d) {
          OverlayActionState.field_d = var7;
        }
    }

    final void advanceDialogAnimation(byte param0) {
        int var2 = 87 % ((-34 - param0) / 57);
        super.advanceDialogAnimation((byte) -113);
        this.field_C = this.field_C + 1;
        if (this.field_C == 100) {
          this.playEncounterOutcomeAnimation(126);
        }
        if (this.field_C == 115) {
          this.playEncounterOutcomeSound(true);
        }
        this.field_p.advanceAnimation((byte) 109, 20);
    }

    final void processDialogPointerInput(boolean param0) {
        super.processDialogPointerInput(param0);
        if (this.field_z == DefaultTextWidgetRenderer.field_s) {
          if (this.field_C < 100) {
            this.field_C = 100;
            this.playEncounterOutcomeAnimation(127);
          } else {
            if (this.field_C > 175) {
              this.field_d = true;
              if (null != this.field_n.field_n.field_e) {
                this.field_n.field_n.field_e.clearAnimationFrameCaches((byte) -19);
              }
              if (null != this.field_n.field_n.field_t) {
                this.field_n.field_n.field_t.clearAnimationFrameCaches((byte) -19);
              }
              if (null != this.field_n.field_n.field_v) {
                this.field_n.field_n.field_v.clearAnimationFrameCaches((byte) -19);
              }
              System.gc();
              this.field_w.applyRoomEncounterOutcome(this.field_B, this.field_q, this.field_t, -1);
            }
          }
        }
    }

    public static void clearStaticReferences(int param0) {
        field_v = null;
        if (param0 != 4296) {
          RaidEncounterDialog.clearStaticReferences(-11);
        }
        field_A = null;
    }

    private final void playEncounterOutcomeAnimation(int param0) {
        this.field_p.startAnimation(ConfirmedEmailAvailabilityValidator.field_n, this.field_x ? this.field_n.field_n.field_t : this.field_n.field_n.field_v, -10872);
        if (param0 <= 124) {
          return;
        }
        if (this.field_x) {
          RaidMusicPlayback.transitionMusicWithVolume(1024, HorizontalScrollbar.field_B, false, true);
        }
        if (this.field_x) {
          TriangleMesh.advanceTutorialForEvent(-13716, this.field_z, 10);
        } else {
          if (this.field_F.field_h.field_g != 3) {
            TriangleMesh.advanceTutorialForEvent(-13716, this.field_z, 11);
          }
        }
    }

    final void buildDialogBackground(byte param0) {
        int var3_int = 0;
        int var9 = DungeonAssault.field_K;
        int[] var10 = new int[64];
        int[] var2 = var10;
        for (var3_int = 0; var3_int < 64; var3_int++) {
          var10[var3_int] = ClientSoundAndTextSupport.bitwiseOr(-2147483648, 1579032 + 65793 * var3_int);
        }
        RgbSprite var3 = ProceduralTextureGenerator.buildNoiseTexture(-32 + this.field_a, this.field_i - 28, var10, 16, 8, 0.125);
        int[] var4 = ProceduralTextureGenerator.buildNoiseNormalMap(-32 + this.field_a, this.field_i - 28, 0.125);
        RgbSprite var5 = new RgbSprite(0, 0);
        var5.field_v = -28 + this.field_i;
        var5.field_y = -32 + this.field_a;
        var5.field_B = var4;
        NormalMappedSprite var6 = new NormalMappedSprite(var3, var5);
        RgbSprite var7 = new RgbSprite(this.field_a, this.field_i);
        RgbSprite var8 = new RgbSprite(this.field_a, this.field_i);
        this.field_l = new NormalMappedSprite(var7, var8);
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_l);
        var6.drawOpaque(16, 16);
        if (param0 != 37) {
          this.advanceDialogAnimation((byte) -26);
        }
        DungeonAssaultScreen.drawInsetPanelShadow(23, 13, this.field_a - 46, -34 + this.field_i, 256, 32, 8, 128);
        DecodedSpriteMetrics.drawVerticalFrameTrim(this.field_i - 26, 16, 14, 1, 2, 1);
        DecodedSpriteMetrics.drawVerticalFrameTrim(-26 + this.field_i, -24 + this.field_a, 14, 1, param0 - 35, 1);
        RaidTargetSelectionState.drawTiledHorizontalFrame(-16 + this.field_a, 2, -14561, 2, 8, 0);
        RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, param0 ^ -14534, 2, 0, 6);
        RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, param0 - 14598, 2, 0, 54);
        RaidTargetSelectionState.drawTiledHorizontalFrame(-16 + this.field_a, 2, -14561, 2, 8, -16 + this.field_i);
        RaidTargetSelectionState.drawTiledHorizontalFrame(this.field_a, 2, param0 ^ -14534, 2, 0, -22 + this.field_i);
        DecodedSpriteMetrics.drawVerticalFrameTrim(40, 80, 14, 1, 2, 1);
        DecodedSpriteMetrics.drawVerticalFrameTrim(40, -88 + this.field_a, 14, 1, 2, 1);
        ReflectionCheckRequest.field_m.draw(8, 21);
        ReflectionCheckRequest.field_m.drawFlippedHorizontal(-63 + this.field_a, 21);
        QuickChatParameterType.field_e.drawFlippedVertical(23, this.field_i - 38);
        QuickChatParameterType.field_e.drawFlippedBothAxes(-39 + this.field_a, -38 + this.field_i);
        SingleChildWidgetContainer.drawCenteredTexturedTitle(ArchiveNetworkClient.field_q, RegistrationAgreementPane.field_M, this.field_a >> 1, param0 + 1917623580, 14 + (IntrusiveNode.field_c.field_H + 36 >> 1), IntrusiveNode.field_c);
        NormalMappedRenderTargetStack.restoreRenderTarget();
    }

    RaidEncounterDialog(Raider param0, DungeonTileState param1, boolean param2, String param3) {
        super(350, 400);
        boolean stackIn_4_1 = false;
        boolean stackIn_7_1 = false;
        boolean stackIn_10_1 = false;
        String stackIn_16_0 = null;
        int stackIn_19_0 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        String[] var6 = null;
        int var7 = 0;
        int var8 = 0;
        String[] var9 = null;
        String var9_ref = null;
        int var10 = 0;
        String var11 = null;
        String[] var13 = null;
        String var14 = null;
        int var7Lifetime1;
        int var10Lifetime1;
        try {
          this.field_F = param1;
          this.field_D = param3;
          this.field_n = param0;
          stackIn_4_1 = (param2);
          this.field_x = stackIn_4_1;
          this.field_C = 0;
          this.field_r = DraggableWidgetContainer.nextDungeonRandomInt(0, 4);
          DecodedSpritePixelBuffers.getEncounterVariantOffset((byte) 15, this.field_r);
          this.field_H = DraggableWidgetContainer.nextDungeonRandomInt(0, 4);
          DecodedSpritePixelBuffers.getEncounterVariantOffset((byte) 15, this.field_H);
          stackIn_7_1 = (0 == DraggableWidgetContainer.nextDungeonRandomInt(0, 2));
          this.field_s = stackIn_7_1;
          stackIn_10_1 = (DraggableWidgetContainer.nextDungeonRandomInt(0, 2) == 0);
          this.field_u = stackIn_10_1;
          this.field_p = new SpriteAnimationPlayer(this.field_n.field_n.field_e);
          this.field_z = ValidationStatusWidget.createLabeledMenuButton((this.field_a - ClientSocialListSupport.field_i.field_y >> 1) + this.field_k, this.field_i + this.field_j - ClientSocialListSupport.field_i.field_v, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -75, RaiderSelectionWidget.field_X);
          this.field_f.addFirst(this.field_z, false);
          var5_int = this.field_a - 64;
          var6 = DialControlRenderer.wrapTextToWidthLimits(this.field_D, new int[]{var5_int}, -105, ChatMessage.field_b);
          var7 = var6.length * ChatMessage.field_b.field_H + ChatMessage.field_b.field_E;
          NormalMappedRenderTargetStack.saveRenderTarget();
          this.field_m = new RgbSprite(var5_int, var7);
          this.field_m.bindAsRenderTarget();
          var8 = ChatMessage.field_b.field_H;
          var13 = var6;
          var9 = var13;
          for (var10 = 0; var13.length > var10; var10++) {
            var11 = var13[var10];
            ChatMessage.field_b.drawCentred(var11, var5_int >> 1, var8, 16777215, -1);
            var8 = var8 + ChatMessage.field_b.field_H;
          }
          this.field_o = new RgbSprite(var5_int + 4, 4 + var7);
          this.field_o.bindAsRenderTarget();
          this.field_m.drawSilhouette(2, 2, 12690143);
          SoftwareRasterizer.blurRectangle(2, 2, 0, 0, 4 + var5_int, 4 + var7);
          if (!this.field_x) {
            stackIn_16_0 = MusicPatchNode.field_n;
          } else {
            stackIn_16_0 = DungeonRoomType.field_h;
          }
          var14 = stackIn_16_0;
          var9_ref = var14;
          stackIn_19_0 = (this.field_x) ? 16744448 : 8421504;
          var10Lifetime1 = stackIn_19_0;
          var5_int = IntrusiveNode.field_c.stringWidth(var14);
          var7Lifetime1 = IntrusiveNode.field_c.field_E + IntrusiveNode.field_c.field_H;
          this.field_y = new RgbSprite(var5_int, var7Lifetime1);
          this.field_y.bindAsRenderTarget();
          IntrusiveNode.field_c.drawString(var14, 0, IntrusiveNode.field_c.field_H, var10Lifetime1, -1);
          this.field_I = CheckboxWidget.createColoredSpriteOutline(16, this.field_y, var10Lifetime1, (byte) 100);
          this.field_y.addOutline(65793);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          DungeonImageButton.playDungeonSoundEffect(64, ClientFrameRateCounter.field_b);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("oc.<init>(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(')').toString());
        }
    }

    private final void playEncounterOutcomeSound(boolean param0) {
        if (!param0) {
          this.advanceDialogAnimation((byte) 56);
        }
        if (!this.field_x) {
          if (this.field_n.field_n.field_g != null) {
            DungeonImageButton.playDungeonSoundEffect(64, this.field_n.field_n.field_g);
          }
        } else {
          if (this.field_n.field_n.field_p != null) {
            DungeonImageButton.playDungeonSoundEffect(64, this.field_n.field_n.field_p);
          }
        }
    }

    final void drawDialog(int param0) {
        int var9_int = 0;
        double var2;
        double var4;
        int var6;
        int[] var8;
        Object var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var17;
        int var18;
        RgbSprite var19;
        RgbSprite var20;
        int var6Lifetime1;
        var18 = DungeonAssault.field_K;
        super.drawDialog(105);
        var2 = Math.log(0.02) * -0.005;
        var4 = 0.5 / var2;
        var6 = (int)(-0.5 + var4 * (1.0 - Math.exp(-var2 * (double)this.field_C)) + (double)this.field_r);
        var6 = var6 % ContentTransitionDialog.field_ib.field_c;
        if (this.field_s) {
          var6 = -1 + (ContentTransitionDialog.field_ib.field_c - var6);
        }
        var19 = ContentTransitionDialog.field_ib.getScaledAnimationFrame(108, var6, 108, 0);
        if (var19 != null) {
          var19.drawOpaque(10, 57);
        }
        var6Lifetime1 = (int)(-0.5 + (1.0 - Math.exp(-var2 * (double)this.field_C)) * var4 + (double)this.field_H);
        var6Lifetime1 = var6Lifetime1 % ContentTransitionDialog.field_ib.field_c;
        if (this.field_u) {
          var6Lifetime1 = ContentTransitionDialog.field_ib.field_c + (-1 - var6Lifetime1);
        }
        var20 = ContentTransitionDialog.field_ib.getScaledAnimationFrame(108, var6Lifetime1, 108, 0);
        if (var20 != null) {
          var20.drawOpaque(518, 57);
        }
        var8 = new int[64];
        for (var9_int = 0; var9_int < 64; var9_int++) {
          var8[var9_int] = ClientSoundAndTextSupport.bitwiseOr(65793 * (24 + var9_int), -2147483648);
        }
        var9 = null;
        if (this.field_C < 250) {
          var9 = ProceduralTextureGenerator.buildNoiseTextureSlice(224, 224, this.field_C, var8, 32, 24, 0.03125);
        }
        var10 = (this.field_a - 216 >> 1) + this.field_k;
        var11 = this.field_j + 80;
        var12 = this.field_k + (-this.field_o.field_y + this.field_a >> 1);
        var13 = 79 % ((41 - param0) / 63);
        var14 = 230 + (var11 + (60 - this.field_o.field_v >> 1));
        SoftwareRasterizer.fillRectangle(-8 + var10, var11 - 8, 232, 232, 0);
        ClientSecureRandomState.drawBeveledPanelBorder(4, 224, (byte) 108, var10 - 4, 224, DialogMessagePane.field_S, var11 - 4);
        if (this.field_C >= 100) {
          this.field_p.drawAnimation(216, var11, (byte) 102, var10, 216);
          if (this.field_C >= 250) {
            var15 = var10 + (-this.field_y.field_y + 216 >> 1);
            var16 = var11 + 208 - this.field_y.field_v;
            this.field_I.drawAdditive(var15, var16, 256);
            this.field_y.draw(var15, var16);
          } else {
            var15 = 192 - 192 * (-100 + this.field_C) / 150;
            ((RgbSprite) (var9)).drawWithOpacity(var10 - 4, var11 - 4, var15);
            var15 = (this.field_C - 100 << 8) / 150;
            var16 = var10 + (216 - this.field_y.field_y >> 1);
            var17 = var11 + (-this.field_y.field_v + 208);
            this.field_I.drawAdditive(var16, var17, var15);
            this.field_y.drawWithOpacity(var16, var17, var15);
          }
          if (175 > this.field_C) {
            this.field_o.drawAdditive(-2 + var12, -2 + var14, (this.field_C * 256 - 25600) / 75);
          } else {
            if (this.field_C >= 250) {
              this.field_m.drawAdditive(var12, var14, 256);
            } else {
              this.field_o.drawAdditive(var12 - 2, var14 - 2, -((256 * (this.field_C - 100) - 19200) / 75) + 256);
              this.field_m.drawAdditive(var12, var14, (this.field_C - 100 - 150 - 75) * 256 / 75);
            }
          }
        } else {
          this.field_p.drawAnimation(216, var11, (byte) 102, var10, 216);
          ((RgbSprite) (var9)).drawWithOpacity(-4 + var10, -4 + var11, 192);
        }
    }

    static {
        field_E = -1;
        field_A = new FieldValidationState();
        field_v = "You are charging 1 Orb of Mastery!";
    }
}
