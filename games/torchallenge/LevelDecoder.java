/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelDecoder {
    static String[] field_b;
    static String field_a;

    final static void clearDeclaredStaticReferences(int param0) {
        if (param0 >= -68) {
          field_a = (String) null;
        }
    }

    final static boolean isLoginReadinessCheckSatisfied(byte param0) {
        int var1 = -57 / ((param0 - 35) / 35);
        return true;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 3) {
          return;
        }
        field_b = null;
    }

    final synchronized static byte[] acquireByteArray(int param0, int param1) {
        int fieldTemp$3 = 0;
        int fieldTemp$4 = 0;
        int fieldTemp$5 = 0;
        int var2 = 0;
        int dupTemp$6 = 0;
        byte[][] arrayValue$7 = null;
        byte[] var2_ref_byte__;
        byte[] var3;
        byte[] var2_ref_byte__Lifetime1;
        byte[] var2_ref_byte__Lifetime2;
        if (~param0 == param1 &&
          ClientTimingAndPlayback.field_h > 0) {
          fieldTemp$3 = ClientTimingAndPlayback.field_h - 1;
          ClientTimingAndPlayback.field_h = ClientTimingAndPlayback.field_h - 1;
          var2_ref_byte__ = CachedArchiveSource.field_E[fieldTemp$3];
          CachedArchiveSource.field_E[ClientTimingAndPlayback.field_h] = null;
          return var2_ref_byte__;
        }
        if (param0 == 5000 &&
          0 < MarkerSliderWidget.field_P) {
          fieldTemp$4 = MarkerSliderWidget.field_P - 1;
          MarkerSliderWidget.field_P = MarkerSliderWidget.field_P - 1;
          var2_ref_byte__Lifetime1 = FrameTimingAndBossAssets.field_b[fieldTemp$4];
          FrameTimingAndBossAssets.field_b[MarkerSliderWidget.field_P] = null;
          return var2_ref_byte__Lifetime1;
        }
        if (param0 == 30000 &&
          0 < LocalizedClientText.field_c) {
          fieldTemp$5 = LocalizedClientText.field_c - 1;
          LocalizedClientText.field_c = LocalizedClientText.field_c - 1;
          var2_ref_byte__Lifetime2 = ViewportSizingController.field_j[fieldTemp$5];
          ViewportSizingController.field_j[LocalizedClientText.field_c] = null;
          return var2_ref_byte__Lifetime2;
        }
        if (null != TowerAndMenuAssets.field_i) {
          for (var2 = 0; var2 < ProgressDialog.field_gb.length; var2++) {
            if (param0 == ProgressDialog.field_gb[var2] &&
              TextFieldFrameRenderer.field_v[var2] > 0) {
              dupTemp$6 = TextFieldFrameRenderer.field_v[var2] - 1;
              arrayValue$7 = TowerAndMenuAssets.field_i[var2];
              TextFieldFrameRenderer.field_v[var2] = dupTemp$6;
              var3 = arrayValue$7[dupTemp$6];
              TowerAndMenuAssets.field_i[var2][TextFieldFrameRenderer.field_v[var2]] = null;
              return var3;
            }
          }
        }
        return new byte[param0];
    }

    final static void decodeLevelEntities(boolean param0, byte[] param1, int param2, boolean param3) {
        int incrementValue$1 = 0;
        int incrementValue$11 = 0;
        int[][] array$5 = null;
        int incrementValue$10 = 0;
        int var17 = 0;
        RuntimeException stackIn_80_0 = null;
        StringBuilder stackIn_80_1 = null;
        String stackIn_81_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        Object var16 = null;
        int var18 = 0;
        int var5Lifetime1;
        int var5Lifetime2;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var5Lifetime2Lifetime1;
        int var5Lifetime2Lifetime2;
        var18 = TorChallenge.field_F ? 1 : 0;
        try {
          ByteStorage.field_f = 0;
          BufferedSocket.field_p = null;
          if (param2 != 24233) {
            LevelDecoder.clearStaticReferences(-120);
          }
          var4_int = 0;
          LoginPanel.field_N = 0;
          var6 = 5;
          if (param0) {
            var7 = param1[var4_int++];
            if (var7 == 1) {
              incrementValue$1 = var4_int;
              var4_int++;
              TowerAndBossState.field_e = param1[incrementValue$1];
            }
          }
          var7Lifetime1 = param1[var4_int++];
          var5 = 0;
          while (6 > var5) {
            if ((var7Lifetime1 & 1 << var5) <= 0) {
              var5++;
              continue;
            }
            var5++;
            break;
          }
          if (var7Lifetime1 == 0) {
            var5Lifetime1 = 0;
          }
          var4_int++;
          for (var8 = 0; var8 < 64; var8++) {
            for (var9 = 0; var9 < SpriteAndPanelRenderSupport.field_i.field_a; var9++) {
              incrementValue$11 = var4_int;
              var4_int++;
              SingleChildWidgetContainer.field_E[var8][var9] = param1[incrementValue$11];
            }
          }
          if (param3) {
            var8Lifetime1 = param1[var4_int++];
            if (var8Lifetime1 < 0) {
              var8Lifetime1 = var8Lifetime1 + 256;
            }
            var9Lifetime1 = param1[var4_int++];
            if (var9Lifetime1 < 0) {
              var9Lifetime1 = 256 + var9Lifetime1;
            }
            var14 = 0;
            TowerEntityAndLevelState.field_g = new LevelEntity[(var8Lifetime1 << 8) + var9Lifetime1];
            if (ContentTransitionDialog.field_kb == null ||
              !(SpriteAndPanelRenderSupport.field_i.field_a < ContentTransitionDialog.field_kb[0].length)) {
              ContentTransitionDialog.field_kb = new int[64][][];
              for (var5Lifetime2 = 0; var5Lifetime2 < 64; var5Lifetime2++) {
                array$5 = new int[SpriteAndPanelRenderSupport.field_i.field_a][];
                ContentTransitionDialog.field_kb[var5Lifetime2] = array$5;
              }
            }
            var15 = TowerEntityAndLevelState.field_e * 5;
            var16 = null;
            DualLinkNode.field_m = 0;
            for (var5Lifetime2Lifetime1 = 0; var5Lifetime2Lifetime1 < TowerEntityAndLevelState.field_g.length; var5Lifetime2Lifetime1++) {
              var10 = param1[var4_int++];
              var11 = param1[var4_int++];
              var12 = param1[var4_int++];
              var13 = param1[var4_int++];
              TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1] = new LevelEntity(var11, var12, var10, var13);
              if (var10 == 28) {
                LevelSelectionAndSoundState.field_f = TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1];
              }
              if (var10 == 19) {
                incrementValue$10 = var4_int;
                var4_int++;
                TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1].field_hb = param1[incrementValue$10];
              }
              if (var10 == 8 ||
                var10 == 9 ||
                var10 == 10 ||
                var10 == 11) {
                LoginPanel.field_N = LoginPanel.field_N + 1;
              }
              if (TriangleMesh.isTileIndexedEnemyType(var10, param2 - 24234) && (6 != var10 ||
                var13 != 0 &&
                var13 != 2)) {
                ByteStorage.field_f = ByteStorage.field_f + 1;
              }
              TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1].field_y = var5Lifetime2Lifetime1;
              EnemyIndexAndChatSupport.indexEnemyAtTile(TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1], var5Lifetime2Lifetime1, 8);
              if (var10 == 0) {
                BufferedSocket.field_p = TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1];
              }
              if (15 == TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1].type) {
                MarkerSliderWidget.field_O[0][var14] = var12;
                MarkerSliderWidget.field_O[1][var14] = var5Lifetime2Lifetime1;
                TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1].variant = var15;
                if (0 < (GameProgressAndPlayerNameSupport.field_d[CommonInterfaceAssets.field_c][TowerEntityAndLevelState.field_e] & 1 << -(var6 * TowerEntityAndLevelState.field_e) + var15)) {
                  TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1].field_nb = true;
                  if (var15 == AgeValidator.field_n) {
                    var16 = TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1];
                    AgeValidator.field_n = -1;
                  }
                }
                RasterStateAndInterfaceResources.field_e[var15 - TowerEntityAndLevelState.field_e * 5] = TowerEntityAndLevelState.field_g[var5Lifetime2Lifetime1];
                var14++;
                var15++;
              }
              if (6 == var10) {
                DualLinkNode.field_m = DualLinkNode.field_m + 1;
              }
            }
            if (var16 != null &&
              null != BufferedSocket.field_p) {
              BufferedSocket.field_p.field_r = ((LevelEntity) (var16)).field_r;
              BufferedSocket.field_p.field_f = ((LevelEntity) (var16)).field_f;
            }
            ClientTimingAndPlayback.field_g = SpriteAndPanelRenderSupport.field_i;
            MusicPatchPcmStream.hasHelpPostEntity(0);
            ContactEntry.field_lb = 0;
            LevelProgressAndHelpState.field_a = 0;
            TowerPassageAndCombatState.field_c = new int[DualLinkNode.field_m][4];
            for (var5Lifetime2Lifetime2 = 0; DualLinkNode.field_m > var5Lifetime2Lifetime2; var5Lifetime2Lifetime2++) {
              for (var17 = 0; var17 < 4; var17++) {
                TowerPassageAndCombatState.field_c[var5Lifetime2Lifetime2][var17] = -1;
              }
            }
            TowerAndPanelRenderSupport.sortPairedIntArraysDescending(MarkerSliderWidget.field_O[0], MarkerSliderWidget.field_O[1], 0);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_80_0 = var4;
          stackIn_80_1 = new StringBuilder().append("mf.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_81_2 = "null";
          } else {
            stackIn_81_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_80_0), ((StringBuilder) (Object) stackIn_80_1).append(stackIn_81_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void initializeGameMenuPages(int param0) {
        int[] var17 = null;
        int[] var8 = null;
        int[] var4 = new int[]{5};
        int[] var15 = TextLayout.field_d[4];
        IntrusiveNode.defineMenuPageLayout(200, 440, var15[6] + var15[8], 61, var15[3], 4, var4);
        GameApplet.screens[4] = new GameScreen(4, MenuAndAccountSupport.field_e);
        int[] var16 = TextLayout.field_d[2];
        int[] var6 = new int[]{8, 9, 10, 5};
        IntrusiveNode.defineMenuPageLayout(var16[1], var16[2], var16[6] + var16[8], 74, var16[3], param0, var6);
        GameApplet.screens[2] = new GameScreen(2, MenuAndAccountSupport.field_e);
        if (0 < UiComponent.field_o &&
          ClientTimingAndPlayback.isPlatformFullscreenAvailable((byte) -119, ArchiveRequest.field_u)) {
          var17 = TextLayout.field_d[1];
          var8 = new int[]{1, 12, 13, 4, 31, 3, 7};
          IntrusiveNode.defineMenuPageLayout(var17[1], var17[2], var17[6] + var17[8], 118, var17[3], 1, var8);
          GameApplet.screens[1] = new GameScreen(1, MenuAndAccountSupport.field_e);
        }
        FullscreenNoticeType.field_b = -1;
    }

    static {
        field_b = new String[255];
    }
}
