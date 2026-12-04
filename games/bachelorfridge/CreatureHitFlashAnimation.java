/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureHitFlashAnimation extends TileEffect {
    private Sprite field_j;
    private int field_h;
    private Sprite field_m;
    static UiComponent field_k;
    static int field_f;
    static int field_l;
    private CreatureSpriteRenderer field_i;
    static FoodDefinitionTableState field_g;

    final static boolean readBooleanBit(byte param0, BitPacketBuffer param1) {
        RuntimeException var2 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -75) {
            stackIn_6_0 = (param1.readBits(1, (byte) -72) == 1);
            return stackIn_6_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("fa.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void drawClippedLobbyPanel(boolean param0, int param1) {
        UiComponent stackIn_7_0 = null;
        boolean stackIn_8_1 = false;
        UiComponent stackIn_11_0 = null;
        boolean stackIn_12_1 = false;
        UiComponent stackIn_21_0 = null;
        boolean stackIn_22_1 = false;
        UiComponent stackIn_25_0 = null;
        boolean stackIn_26_1 = false;
        UiComponent stackIn_36_0 = null;
        boolean stackIn_37_1 = false;
        UiComponent stackIn_40_0 = null;
        boolean stackIn_41_1 = false;
        BitPacketBuffer var3;
        BitPacketBuffer var3Lifetime1;
        DirectionalCreatureParticleTrail.pushAndIntersectRasterClip(640 + SoftwareRasterizer.field_i >> 1, (byte) 106, 0, SoftwareRasterizer.field_i - 640 >> 1, SoftwareRasterizer.field_c);
        if (0 < CrossedSineBandsOperator.field_q) {
          if (LobbyGameLogoState.field_l != null) {
            LobbyGameLogoState.field_l.drawOpaque(MoveInfoPanel.field_e.field_kb, 0);
          }
          stackIn_7_0 = MoveInfoPanel.field_e;
          stackIn_8_1 = (param0) && (!TileSpriteRevealEffect.field_j);
          ((UiComponent) (Object) stackIn_7_0).drawComponentTree(stackIn_8_1, 7802);
          stackIn_11_0 = FullHealSpecial.field_r;
          stackIn_12_1 = (param0) && (!TileSpriteRevealEffect.field_j);
          ((UiComponent) (Object) stackIn_11_0).drawComponentTree(stackIn_12_1, 7802);
        }
        if (CreatureActionPanelState.field_p > 0) {
          if (LobbyGameLogoState.field_l != null) {
            LobbyGameLogoState.field_l.drawOpaque(DisableMoveSlotEffect.field_i.field_kb, 0);
          }
          stackIn_36_0 = DisableMoveSlotEffect.field_i;
          stackIn_37_1 = (param0) && (!ArchiveProceduralTextureProvider.field_e);
          ((UiComponent) (Object) stackIn_36_0).drawComponentTree(stackIn_37_1, 7802);
          stackIn_40_0 = CreatureFoodSlotEntry.field_g;
          stackIn_41_1 = (param0) && (!ArchiveProceduralTextureProvider.field_e);
          ((UiComponent) (Object) stackIn_40_0).drawComponentTree(stackIn_41_1, 7802);
        } else {
          if (0 < FridgeFontState.field_m) {
            if (LobbyGameLogoState.field_l != null) {
              LobbyGameLogoState.field_l.drawOpaque(DisableMoveSlotEffect.field_i.field_kb, 0);
            }
            stackIn_21_0 = DisableMoveSlotEffect.field_i;
            stackIn_22_1 = (param0) && (!ArchiveProceduralTextureProvider.field_e);
            ((UiComponent) (Object) stackIn_21_0).drawComponentTree(stackIn_22_1, 7802);
            stackIn_25_0 = CreatureFoodSlotEntry.field_g;
            stackIn_26_1 = (param0) && (!ArchiveProceduralTextureProvider.field_e);
            ((UiComponent) (Object) stackIn_25_0).drawComponentTree(stackIn_26_1, 7802);
            StartupArchiveState.restoreRasterState(122);
            if (param1 == 26443) {
              return;
            }
            var3 = (BitPacketBuffer) null;
            CreatureHitFlashAnimation.readBooleanBit((byte) 74, (BitPacketBuffer) null);
            return;
          }
        }
        StartupArchiveState.restoreRasterState(122);
        if (param1 == 26443) {
          return;
        }
        var3Lifetime1 = (BitPacketBuffer) null;
        CreatureHitFlashAnimation.readBooleanBit((byte) 74, (BitPacketBuffer) null);
    }

    CreatureHitFlashAnimation(BattleScreen param0, int param1, int param2, CreatureSpriteRenderer param3) {
        super(param0, param1, param2);
        try {
          this.field_i = param3;
          this.field_m = new Sprite(AlternateUsernameCredentials.field_i.field_q, AlternateUsernameCredentials.field_i.field_p);
          this.field_j = new Sprite(128, 64);
          ScoringTileFlash.pushSpriteRasterTarget(0, this.field_j);
          param0.field_s.field_p.drawGrayRampTinted(0, 0, 16711680);
          StartupArchiveState.restoreRasterState(107);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "fa.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        int var1 = -10 / ((35 - param0) / 63);
        field_k = null;
        field_g = null;
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        int var4 = (int)((-Math.cos((double)(this.field_h * 4) * 3.141592653589793 / 50.0) + 1.0) * 64.0);
        super.drawTileEffectUnderlay(param0, param1, param2);
        this.field_j.drawWithOpacity(param2, param0, var4);
    }

    final boolean advanceTileEffect(int param0) {
        int fieldTemp$0 = this.field_h + 1;
        this.field_h = this.field_h + 1;
        if (fieldTemp$0 >= 50) {
          return true;
        }
        if (param0 > 21) {
          return false;
        }
        return true;
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        this.field_i.composeAndGetAnimatedSprite(86);
        if (this.field_i.field_x) {
          AlternateUsernameCredentials.field_i.flipHorizontal();
        }
        this.field_m.bindAsRenderTarget();
        SoftwareRasterizer.clear();
        AlternateUsernameCredentials.field_i.drawSilhouette(0, 0, 16711680);
        ProgressDialog.field_U.setAsRasterTarget((byte) 127);
        this.field_m.drawScaledAlpha(param2 + 9, -90 + param0, this.field_m.field_q >> 1, this.field_m.field_p >> 1, (int)((1.0 - Math.cos(3.141592653589793 * (double)(8 * this.field_h) / 50.0)) * 64.0));
        if (param1) {
          return;
        }
        this.drawTileEffectUnderlay(102, 113, -38);
    }

    static {
        field_g = new FoodDefinitionTableState(0, 0);
    }
}
