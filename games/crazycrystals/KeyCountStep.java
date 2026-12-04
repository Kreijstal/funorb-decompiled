/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyCountStep extends KeyTallyStep {
    private int field_h;
    static String[] field_l;
    private int field_k;
    static byte[][] field_i;
    static QuickChatParameterType field_j;
    static String field_m;

    final void playQueuedTallySounds(byte param0) {
        TextLayout.field_d.playSampleWithPan(HoleTile.field_l, 100, this.field_h * KeyTile.field_m * 48, this.field_k / this.field_h);
        this.field_h = 0;
        this.field_k = 0;
        int var2 = 123 % ((param0 - 29) / 42);
    }

    final ScoreTallyStep nextTallyStep(byte param0) {
        if (param0 >= -127) {
          KeyCountStep.releaseBoardSoundPlayers(true);
        }
        return (ScoreTallyStep) ((Object) new SpiderCountStep());
    }

    final static RgbSprite[] createDecodedRgbOrArgbSprites(int param0) {
        int var2 = 0;
        int var6 = 0;
        int var7 = 0;
        RgbSprite[] var1;
        int var3;
        byte[] var5;
        int[] var6_ref_int__;
        int var8;
        byte[] var9;
        int[] var10;
        byte[] var12;
        int[] var13;
        byte[] var16;
        int[] var17;
        byte[] var21;
        int[] var22;
        var8 = CrazyCrystals.field_B;
        var1 = new RgbSprite[LoginCredentials.field_a];
        for (var2 = param0; var2 < LoginCredentials.field_a; var2++) {
          var3 = SessionMenuAndScoreState.field_c[var2] * PlayerExplosionAnimation.field_l[var2];
          var21 = DecodedSpritePixels.field_c[var2];
          if (!AccountFormValue.field_a[var2]) {
            var10 = new int[var3];
            var22 = var10;
            for (var6 = 0; var6 < var3; var6++) {
              var10[var6] = BouncyBall.field_z[SpiderWebTile.bitwiseAnd((int) var21[var6], 255)];
            }
            var1[var2] = new RgbSprite(SecondaryIntrusiveDeque.field_c, CloneableTileOverlay.field_o, PlayerExplosionAnimation.field_k[var2], MouseWheelInput.field_a[var2], PlayerExplosionAnimation.field_l[var2], SessionMenuAndScoreState.field_c[var2], var22);
          } else {
            var16 = PacketBuffer.field_g[var2];
            var12 = var16;
            var9 = var12;
            var5 = var9;
            var17 = new int[var3];
            var13 = var17;
            var6_ref_int__ = var13;
            for (var7 = 0; var7 < var3; var7++) {
              var6_ref_int__[var7] = MeshMaterial.bitwiseOr(BouncyBall.field_z[SpiderWebTile.bitwiseAnd((int) var21[var7], 255)], SpiderWebTile.bitwiseAnd((int) var16[var7], 255) << 24);
            }
            var1[var2] = (RgbSprite) ((Object) new ArgbSprite(SecondaryIntrusiveDeque.field_c, CloneableTileOverlay.field_o, PlayerExplosionAnimation.field_k[var2], MouseWheelInput.field_a[var2], PlayerExplosionAnimation.field_l[var2], SessionMenuAndScoreState.field_c[var2], var17));
          }
        }
        TextLinkRenderer.clearDecodedSpriteData(param0 ^ 2188450);
        return var1;
    }

    final static void releaseBoardSoundPlayers(boolean param0) {
        ArchiveProgressDisplay.field_f.applySpatialMix((byte) -116);
        ArchiveProgressDisplay.field_f = null;
        if (param0) {
          field_l = (String[]) null;
        }
        SecondaryNodeDeque.field_d.applySpatialMix((byte) -21);
        SecondaryNodeDeque.field_d = null;
        SocketConnector.field_a.applySpatialMix((byte) -87);
        SocketConnector.field_a = null;
        CrystalTile.field_p.applySpatialMix((byte) -96);
        CrystalTile.field_p = null;
        AccountCreationResultPanel.field_mb.applySpatialMix((byte) -54);
        AccountCreationResultPanel.field_mb = null;
        ValidationStatusWidget.field_M.applySpatialMix((byte) -98);
        ValidationStatusWidget.field_M = null;
        SurvivalBonus.field_k.applySpatialMix((byte) -43);
        SurvivalBonus.field_k = null;
    }

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        field_i = (byte[][]) null;
        field_m = null;
        field_j = null;
        if (param0 != 19) {
          field_j = (QuickChatParameterType) null;
        }
    }

    final void applyRemainingTallyPoints(boolean param0, int param1, int param2, int param3) {
        int var6 = CrazyCrystals.field_B;
        if (!param0) {
          field_j = (QuickChatParameterType) null;
        }
        param2 = param2 + param3;
        while (param2 > param3) {
          KeyTallyStep.field_g[param1] = KeyTallyStep.field_g[param1] + (4 > PlayerResultState.field_a[LaserBeamTile.field_n[param1]].field_c[param3] ? 50 : 100);
          param3++;
        }
    }

    KeyCountStep() {
        this.field_h = 0;
        this.field_k = 0;
    }

    final PuzzleTile createTallyDisplayTile(boolean param0, int param1, int param2, int param3, AnimatedScoreTallyPhase param4) {
        RuntimeException var6 = null;
        PuzzleTile stackIn_2_0 = null;
        int stackIn_6_0 = 0;
        PuzzleTile stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            stackIn_2_0 = (PuzzleTile) null;
            return stackIn_2_0;
          }
          this.field_k = this.field_k + param3;
          this.field_h = this.field_h + 1;
          stackIn_6_0 = (PlayerResultState.field_a[LaserBeamTile.field_n[param1]].field_c[param2] < 4) ? 50 : 100;
          RegistrationAgreementPane.addTallyScoreAndFloatingLabel(stackIn_6_0, (byte) 107, param1, param4);
          stackIn_7_0 = IsaacRandom.field_g;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("mn.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    static {
        field_l = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_i = new byte[1000][];
        field_j = new QuickChatParameterType(0, 2, 2, 1);
        field_m = "All Spiders";
    }
}
