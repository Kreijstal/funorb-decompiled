/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArenaBoardLayout extends IntrusiveNode {
    int field_q;
    int[][] field_h;
    int field_f;
    private int field_n;
    int field_g;
    boolean field_i;
    private int[][][] field_p;
    BoardTile[][] field_o;
    private int field_j;
    int field_m;
    private int field_l;
    static String[] field_k;

    final int[][] getBoardCoordinateSet(int param0, int param1) {
        if (param1 >= -1) {
          return (int[][]) null;
        }
        return this.field_p[param0];
    }

    final static void updateLobbyPanelLayoutAndInput(boolean param0, int param1, int param2, int param3, int param4, int param5, boolean param6, boolean param7, boolean param8, boolean param9) {
        int var11;
        var11 = BachelorFridge.field_y;
        if (!param6 && (FullscreenFocusCanvas.field_b != SoftwareRasterizer.field_i ||
          StopFloodEffect.field_i != SoftwareRasterizer.field_c) && (SoftwareRasterizer.field_c == ProgressDialog.field_U.field_f &&
          SoftwareRasterizer.field_i == ProgressDialog.field_U.field_b)) {
          if (SnowAnimation.field_w != null) {
            BacteriumAnimation.layoutLobbyPanels(false, true);
          } else {
            if (null == EffectBatch.field_n) {
              ParticleRandomAndLobbyLayoutState.layoutLobbyMainPanel((byte) -6);
            } else {
              BacteriumAnimation.layoutLobbyPanels(true, true);
            }
          }
        }
        if (!param6) {
          ChargeAttackEvent.field_t = (-640 + FullscreenFocusCanvas.field_b) / 2;
        } else {
          ChargeAttackEvent.field_t = ColorizeOperator.field_n;
        }
        LobbyTimerAndSpriteDecodeState.advanceLobbyTransitions(param6, (byte) 81);
        if (CrossedSineBandsOperator.field_q > 0) {
          ColorGradientOperator.updateLobbyPrimaryControls(param9, 0, param4, param6);
        }
        VerticalScrollbar.field_yb.field_L = BattleEffectParticle.field_g.field_L;
        VerticalScrollbar.field_yb.field_N = param5;
        if (0 < CreatureActionPanelState.field_p) {
          MusicVolumeAndLocalizedStartupState.updateLobbyGameSetupPanel(true, param6, param4, param9);
        }
        if (FridgeFontState.field_m > 0) {
          CreaturePoseEffect.updateLobbyTabPanel(param0, param6, param9, param4, (byte) -51);
        }
        if (ArchiveProceduralTextureProvider.field_e &&
          SnowAnimation.field_w.field_Pb <= SnowAnimation.field_w.field_Rb) {
          LocalizedTextResources.field_m.field_wb.field_Z = GameFullNoticeState.field_i;
          CreatureMovementDefinition.field_o.field_u = false;
          MouseInputHandler.resetChildWidgetInputState((byte) -126, LocalizedTextResources.field_m.field_vb);
        } else {
          LocalizedTextResources.field_m.field_wb.field_Z = null;
          CreatureMovementDefinition.field_o.field_u = true;
          CreatureSpriteParticleEmitter.updateLobbyPlayerList(LocalizedTextResources.field_m, param4, 0, param8, param1);
        }
        GasCloudAnimation.updateLobbyRosterPanel(param7, param8, -6, param1, param2, param4, param3);
        CreatureSpriteParticleEmitter.updateLobbyPlayerList(SnowEvent.field_q, param4, 0, param8, param1);
        MoveEventAnimation.field_v = MoveEventAnimation.field_v + 1;
    }

    final static void drawDirectionalParticles(int param0, int param1, int param2, IntrusiveDeque param3, int param4, byte param5) {
        DirectionalBattleParticle var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        IntrusiveDeque var10 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6_ref = null;
        var9 = BachelorFridge.field_y;
        try {
          param4 += 8;
          param1 -= 32;
          var6 = (DirectionalBattleParticle) (param3.beginForward((byte) 90));
          if (param5 != -4) {
            var10 = (IntrusiveDeque) null;
            ArenaBoardLayout.drawDirectionalParticleSprites(44, -29, -91, (IntrusiveDeque) null, 24, -68);
          }
          var7 = 0;
          while (var6 != null) {
            var8 = (8357 * var6.field_i + var6.field_h * 326565 & 63) + (var6.field_o >> 1);
            if (var8 > 256) {
              var8 = 256;
            }
            var7++;
            QuarterWaveTrigTable.field_f[3 + (var7 & 3)].drawWithOpacity(param4 + (param2 * var6.field_i >> 16) - 32, param1 + (-(param2 * var6.field_q >> 16) - 34), var6.field_o << 1);
            var6 = (DirectionalBattleParticle) (param3.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_11_0 = var6_ref;
          stackIn_11_1 = new StringBuilder().append("lr.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final boolean matchesRequiredArenaLayoutConditions(int param0, int param1) {
        int var3;
        int var5;
        int var4;
        int var3Lifetime1;
        var5 = BachelorFridge.field_y;
        if (this.field_i) {
          return true;
        }
        for (var3 = 0; var3 < this.field_m; var3++) {
          if (param1 == 2) {
            if (this.field_h[var3][0] == -1) {
              return false;
            }
            if (-1 == this.field_h[var3][1]) {
              return false;
            }
          }
        }
        var3Lifetime1 = param0;
        scanLoop1: while (true) {
          if (var3Lifetime1 >= this.field_l) {
            return true;
          }
          var4 = 0;
          while (true) {
            if (this.field_n <= var4) {
              var3Lifetime1++;
              continue scanLoop1;
            }
            if (-1 != this.field_p[var3Lifetime1][var4][0] &&
              -1 != this.field_p[var3Lifetime1][var4][1]) {
              var4++;
              continue;
            }
            break;
          }
          break;
        }
        return false;
    }

    final static void drawDirectionalParticleSprites(int param0, int param1, int param2, IntrusiveDeque param3, int param4, int param5) {
        DirectionalBattleParticle var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6_ref = null;
        var9 = BachelorFridge.field_y;
        try {
          var6 = (DirectionalBattleParticle) (param3.beginForward((byte) 90));
          if (param4 != 265949093) {
            field_k = (String[]) null;
          }
          var7 = 0;
          while (var6 != null) {
            var8 = (var6.field_o >> 1) + (630 & 8357 * var6.field_i + var6.field_h * 326565);
            if (var8 > 256) {
              var8 = 256;
            }
            TutorialLesson.field_b[1 + (var7 & 1)].drawWithOpacity(-32 + param1 + (var6.field_i >> 4), -32 + (-2 + (var6.field_q >> 4) + param5) - (var6.field_h >> 5), 256 - ((var6.field_o << 2) + (var6.field_o << 1)));
            var6 = (DirectionalBattleParticle) (param3.nextForward(0));
            var7++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_11_0 = var6_ref;
          stackIn_11_1 = new StringBuilder().append("lr.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_k = null;
        if (param0 != 34) {
          ArenaBoardLayout.releaseStatics(54);
        }
    }

    ArenaBoardLayout(PacketBuffer param0) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var3Lifetime1;
        try {
          if (param0.readUnsignedByte(16711935) != 0) {
            param0.position = param0.position - 1;
            this.field_j = 2;
          } else {
            param0.readUnsignedByte(16711935);
            this.field_j = param0.readUnsignedByte(16711935);
          }
          this.field_f = param0.readUnsignedByte(16711935);
          this.field_q = param0.readUnsignedByte(16711935);
          this.field_o = new BoardTile[this.field_f][this.field_q];
          for (var2_int = 0; var2_int < this.field_f; var2_int++) {
            for (var3 = 0; this.field_q > var3; var3++) {
              this.field_o[var2_int][var3] = new BoardTile(param0.readUnsignedByte(16711935));
              this.field_o[var2_int][var3].field_a = param0.readByte(true);
            }
          }
          this.field_l = param0.readUnsignedByte(16711935);
          this.field_n = param0.readUnsignedByte(16711935);
          this.field_m = param0.readUnsignedByte(16711935);
          param0.readUnsignedByte(16711935);
          this.field_h = new int[this.field_m][2];
          for (var2_intLifetime1 = 0; this.field_m > var2_intLifetime1; var2_intLifetime1++) {
            this.field_h[var2_intLifetime1] = new int[]{param0.readByte(true), param0.readByte(true)};
          }
          this.field_p = new int[this.field_l][this.field_n][2];
          for (var2_intLifetime2 = 0; this.field_l > var2_intLifetime2; var2_intLifetime2++) {
            for (var3Lifetime1 = 0; this.field_n > var3Lifetime1; var3Lifetime1++) {
              this.field_p[var2_intLifetime2][var3Lifetime1] = new int[]{param0.readByte(true), param0.readByte(true)};
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("lr.<init>(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final boolean matchesArenaLayoutSelection(boolean param0, int param1, int param2, int param3, int param4) {
        if (this.field_i &&
          param0) {
          return true;
        }
        if (param0) {
          return false;
        }
        if (this.field_l < param1) {
          return false;
        }
        if (param4 != -2581) {
          IntrusiveDeque var7 = (IntrusiveDeque) null;
          ArenaBoardLayout.drawDirectionalParticles(-128, -48, 46, (IntrusiveDeque) null, -89, (byte) 122);
        }
        if (param3 > this.field_n) {
          return false;
        }
        if (param2 == this.field_j) {
          return true;
        }
        return false;
    }

    static {
    }
}
