/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IndexedBattleSoundAction extends AnimationNode {
    private int field_k;
    static String field_l;
    private int field_j;

    final static LobbyChatEntry rebuildChatHistoryRows(int param0, byte param1, int param2, int param3) {
        boolean stackIn_46_0 = false;
        boolean stackIn_68_0 = false;
        boolean stackIn_75_0 = false;
        boolean stackIn_83_0 = false;
        boolean stackIn_87_0 = false;
        boolean stackIn_96_0 = false;
        boolean stackIn_100_0 = false;
        boolean stackIn_107_0 = false;
        boolean stackIn_111_0 = false;
        boolean stackIn_119_0 = false;
        boolean stackIn_123_0 = false;
        boolean stackIn_130_0 = false;
        boolean stackIn_134_0 = false;
        Object var4;
        int var5;
        int var6;
        int var7;
        int var8;
        LobbyChatEntry var8_ref_gs;
        int var9;
        int var10_int;
        String var10;
        String var11;
        int var12;
        int var13;
        ResourceArchive var14;
        LobbyChatEntry var15;
        LobbyChatEntry var16;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var9Lifetime4;
        int var9Lifetime5;
        int var8Lifetime3;
        int var9Lifetime3Lifetime1;
        var13 = BachelorFridge.field_y;
        var4 = null;
        AccountRequestState.field_b.field_vb.children.clear(102);
        var5 = 0;
        var6 = 0;
        for (var7 = -1 + CreatureArtworkAndCatalogState.field_n; 0 <= var7; var7--) {
          var8_ref_gs = LobbyChatHistoryState.field_k[var7];
          var9 = 0;
          if (!AlphaWidgetContainer.field_I &&
            ProceduralTextureGraph.field_t > var5) {
            var10_int = AccountRequestState.getChatFilterForChannel(var8_ref_gs.field_p, 26291);
            if (var10_int <= var8_ref_gs.getChatDisplayPriority((byte) 122) && (var8_ref_gs.field_i ||
              !DisableAnimation.isPlayerIgnored((byte) 5, var8_ref_gs.field_g))) {
              var9 = 1;
            }
          }
          if (var9 == 0) {
            var8_ref_gs.field_h = null;
          } else {
            var5++;
            if (null == var8_ref_gs.field_h ||
              BoardTile.field_e) {
              if (null == var8_ref_gs.field_h) {
                DualLinkNodeHashTable.field_b = DualLinkNodeHashTable.field_b + 1;
              }
              var10 = DirectionalCreatureParticleTrail.formatChatMessagePrefix(var8_ref_gs, (byte) -118);
              var11 = var10 + BitmapFont.escapeMarkup(var8_ref_gs.field_n);
              var12 = WidgetRenderStyle.getChatMessageColor(false, var8_ref_gs);
              var8_ref_gs.field_h = new UiComponent(0L, BacteriumTimedPoseAnimation.field_l, var11);
              var8_ref_gs.field_h.field_jb = PerlinNoiseOperator.field_r;
              var6 = var6 + param3;
              var8_ref_gs.field_h.field_ab = ((BacteriumTimedPoseAnimation.field_l.field_ab & 16711422) >> 1) + var12 - (var12 >> 1 & 8355711);
              var8_ref_gs.field_h.field_gb = var12;
              var8_ref_gs.field_h.field_G = var12 + (-((16711423 & var12) >> 1) + (8355711 & BacteriumTimedPoseAnimation.field_l.field_G >> 1));
            }
          }
        }
        if (param1 != 114) {
          var14 = (ResourceArchive) null;
          IndexedBattleSoundAction.loadFridgeViewBackdrop(-40, (ResourceArchive) null);
          var7Lifetime1 = 0;
          for (var8 = 0; CreatureArtworkAndCatalogState.field_n > var8; var8++) {
            var15 = LobbyChatHistoryState.field_k[var8];
            if (null != var15.field_h) {
              AccountRequestState.field_b.field_vb.addChildComponent(-1, var15.field_h);
              var15.field_h.setBounds(param3, 31407, var15.field_h.measurePreferredWidth(-1), param2, var7Lifetime1);
              if (0 != var15.field_h.field_R) {
                var4 = var15;
              }
              var7Lifetime1 = var7Lifetime1 + param3;
            }
          }
          var8Lifetime3 = var6 - (var7Lifetime1 - AccountRequestState.field_b.field_vb.field_p - AccountRequestState.field_b.field_vb.field_hb);
          AccountRequestState.field_b.field_vb.field_rb = AccountRequestState.field_b.field_vb.field_rb + var8Lifetime3;
          AccountRequestState.field_b.field_vb.field_p = AccountRequestState.field_b.field_vb.field_p - var8Lifetime3;
          if (BoardTile.field_e) {
            AccountRequestState.field_b.field_vb.field_p = var7Lifetime1;
          }
          if (BoardTile.field_e) {
            AccountRequestState.field_b.field_vb.field_I = 0;
            BoardTile.field_e = false;
            WidgetTheme.field_l = true;
            AccountRequestState.field_b.field_vb.field_rb = -AccountRequestState.field_b.field_vb.field_p + AccountRequestState.field_b.field_wb.field_p;
          }
          AccountRequestState.field_b.field_vb.field_hb = -AccountRequestState.field_b.field_vb.field_p + var7Lifetime1;
          if (CreatureSpriteRenderer.field_q &&
            IconButtonMenuScreen.field_h != null) {
            WidgetTheme.field_l = true;
          }
          var9Lifetime1 = -AccountRequestState.field_b.field_vb.field_hb - (AccountRequestState.field_b.field_vb.field_p - AccountRequestState.field_b.field_wb.field_p);
          if (WidgetTheme.field_l) {
            AccountRequestState.field_b.field_vb.field_I = var9Lifetime1 - AccountRequestState.field_b.field_vb.field_rb;
          }
          AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
          stackIn_46_0 = (var9Lifetime1 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
          WidgetTheme.field_l = stackIn_46_0;
          return (LobbyChatEntry) (var4);
        }
        var7Lifetime2 = 0;
        for (var8Lifetime1 = 0; CreatureArtworkAndCatalogState.field_n > var8Lifetime1; var8Lifetime1++) {
          var16 = LobbyChatHistoryState.field_k[var8Lifetime1];
          if (null != var16.field_h) {
            AccountRequestState.field_b.field_vb.addChildComponent(-1, var16.field_h);
            var16.field_h.setBounds(param3, 31407, var16.field_h.measurePreferredWidth(-1), param2, var7Lifetime2);
            if (0 != var16.field_h.field_R) {
              var4 = var16;
            }
            var7Lifetime2 = var7Lifetime2 + param3;
          }
        }
        var8Lifetime2 = var6 - (var7Lifetime2 - AccountRequestState.field_b.field_vb.field_p - AccountRequestState.field_b.field_vb.field_hb);
        AccountRequestState.field_b.field_vb.field_rb = AccountRequestState.field_b.field_vb.field_rb + var8Lifetime2;
        AccountRequestState.field_b.field_vb.field_p = AccountRequestState.field_b.field_vb.field_p - var8Lifetime2;
        if (BoardTile.field_e) {
          AccountRequestState.field_b.field_vb.field_p = var7Lifetime2;
          if (!BoardTile.field_e) {
            AccountRequestState.field_b.field_vb.field_hb = -AccountRequestState.field_b.field_vb.field_p + var7Lifetime2;
            if (CreatureSpriteRenderer.field_q &&
              IconButtonMenuScreen.field_h != null) {
              WidgetTheme.field_l = true;
            }
            var9Lifetime2 = -AccountRequestState.field_b.field_vb.field_hb - (AccountRequestState.field_b.field_vb.field_p - AccountRequestState.field_b.field_wb.field_p);
            if (WidgetTheme.field_l) {
              AccountRequestState.field_b.field_vb.field_I = var9Lifetime2 - AccountRequestState.field_b.field_vb.field_rb;
            }
            AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
            stackIn_68_0 = (var9Lifetime2 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
            WidgetTheme.field_l = stackIn_68_0;
          } else {
            AccountRequestState.field_b.field_vb.field_I = 0;
            BoardTile.field_e = false;
            WidgetTheme.field_l = true;
            AccountRequestState.field_b.field_vb.field_rb = -AccountRequestState.field_b.field_vb.field_p + AccountRequestState.field_b.field_wb.field_p;
            AccountRequestState.field_b.field_vb.field_hb = -AccountRequestState.field_b.field_vb.field_p + var7Lifetime2;
            if (!CreatureSpriteRenderer.field_q) {
              var9Lifetime2 = -AccountRequestState.field_b.field_vb.field_hb - (AccountRequestState.field_b.field_vb.field_p - AccountRequestState.field_b.field_wb.field_p);
              if (WidgetTheme.field_l) {
                AccountRequestState.field_b.field_vb.field_I = var9Lifetime2 - AccountRequestState.field_b.field_vb.field_rb;
              }
              AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
              stackIn_75_0 = (var9Lifetime2 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
              WidgetTheme.field_l = stackIn_75_0;
            } else {
              if (IconButtonMenuScreen.field_h != null) {
                WidgetTheme.field_l = true;
              }
              var9Lifetime2 = -AccountRequestState.field_b.field_vb.field_hb - (AccountRequestState.field_b.field_vb.field_p - AccountRequestState.field_b.field_wb.field_p);
              if (!WidgetTheme.field_l) {
                AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
                stackIn_83_0 = (var9Lifetime2 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
                WidgetTheme.field_l = stackIn_83_0;
              } else {
                AccountRequestState.field_b.field_vb.field_I = var9Lifetime2 - AccountRequestState.field_b.field_vb.field_rb;
                AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
                stackIn_87_0 = (var9Lifetime2 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
                WidgetTheme.field_l = stackIn_87_0;
              }
            }
          }
          return (LobbyChatEntry) (var4);
        }
        if (!BoardTile.field_e) {
          AccountRequestState.field_b.field_vb.field_hb = -AccountRequestState.field_b.field_vb.field_p + var7Lifetime2;
          if (CreatureSpriteRenderer.field_q) {
            if (IconButtonMenuScreen.field_h == null) {
              var9Lifetime3 = -AccountRequestState.field_b.field_vb.field_hb - (AccountRequestState.field_b.field_vb.field_p - AccountRequestState.field_b.field_wb.field_p);
              if (!WidgetTheme.field_l) {
                AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
                stackIn_119_0 = (var9Lifetime3 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
                WidgetTheme.field_l = stackIn_119_0;
              } else {
                AccountRequestState.field_b.field_vb.field_I = var9Lifetime3 - AccountRequestState.field_b.field_vb.field_rb;
                AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
                stackIn_123_0 = (var9Lifetime3 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
                WidgetTheme.field_l = stackIn_123_0;
              }
              return (LobbyChatEntry) (var4);
            }
            WidgetTheme.field_l = true;
          }
          var9Lifetime3Lifetime1 = -AccountRequestState.field_b.field_vb.field_hb - (AccountRequestState.field_b.field_vb.field_p - AccountRequestState.field_b.field_wb.field_p);
          if (!WidgetTheme.field_l) {
            AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
            stackIn_130_0 = (var9Lifetime3Lifetime1 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
            WidgetTheme.field_l = stackIn_130_0;
          } else {
            AccountRequestState.field_b.field_vb.field_I = var9Lifetime3Lifetime1 - AccountRequestState.field_b.field_vb.field_rb;
            AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
            stackIn_134_0 = (var9Lifetime3Lifetime1 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
            WidgetTheme.field_l = stackIn_134_0;
          }
          return (LobbyChatEntry) (var4);
        }
        AccountRequestState.field_b.field_vb.field_I = 0;
        BoardTile.field_e = false;
        WidgetTheme.field_l = true;
        AccountRequestState.field_b.field_vb.field_rb = -AccountRequestState.field_b.field_vb.field_p + AccountRequestState.field_b.field_wb.field_p;
        AccountRequestState.field_b.field_vb.field_hb = -AccountRequestState.field_b.field_vb.field_p + var7Lifetime2;
        if (CreatureSpriteRenderer.field_q) {
          if (IconButtonMenuScreen.field_h == null) {
            var9Lifetime4 = -AccountRequestState.field_b.field_vb.field_hb - (AccountRequestState.field_b.field_vb.field_p - AccountRequestState.field_b.field_wb.field_p);
            if (!WidgetTheme.field_l) {
              AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
              stackIn_96_0 = (var9Lifetime4 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
              WidgetTheme.field_l = stackIn_96_0;
            } else {
              AccountRequestState.field_b.field_vb.field_I = var9Lifetime4 - AccountRequestState.field_b.field_vb.field_rb;
              AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
              stackIn_100_0 = (var9Lifetime4 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
              WidgetTheme.field_l = stackIn_100_0;
            }
            return (LobbyChatEntry) (var4);
          }
          WidgetTheme.field_l = true;
        }
        var9Lifetime5 = -AccountRequestState.field_b.field_vb.field_hb - (AccountRequestState.field_b.field_vb.field_p - AccountRequestState.field_b.field_wb.field_p);
        if (!WidgetTheme.field_l) {
          AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
          stackIn_107_0 = (var9Lifetime5 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
          WidgetTheme.field_l = stackIn_107_0;
        } else {
          AccountRequestState.field_b.field_vb.field_I = var9Lifetime5 - AccountRequestState.field_b.field_vb.field_rb;
          AccountRequestState.field_b.updateVerticalScrollPosition(true, 0, param3, param0 * param3 * 2);
          stackIn_111_0 = (var9Lifetime5 == AccountRequestState.field_b.field_vb.field_I + AccountRequestState.field_b.field_vb.field_rb);
          WidgetTheme.field_l = stackIn_111_0;
        }
        return (LobbyChatEntry) (var4);
    }

    final boolean isFinished(byte param0) {
        MusicPatchPcmStream.playBattleSampleWithGain(this.field_j, -1, this.field_k);
        int var2 = 27 % ((71 - param0) / 47);
        return true;
    }

    public static void clearRatedMatchChatNotice(int param0) {
        field_l = null;
        if (param0 != -15434) {
          ResourceArchive var2 = (ResourceArchive) null;
          IndexedBattleSoundAction.loadFridgeViewBackdrop(-126, (ResourceArchive) null);
        }
    }

    final static void createFoodListViewport(int param0) {
        FridgeFoodListState.field_b.setBounds(100 * FridgeCreature.field_q[BananarangAnimation.field_Q].field_d, 31407, 400, 105, 350);
        if (param0 > 6) {
          RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
          RasterBuffer.field_d.layoutTwoAxisScrollPane(0, 155, false, 19, 298, 20, 406);
          return;
        }
        field_l = (String) null;
        RasterBuffer.field_d = new TwoAxisScrollPane("foodlist", FridgeFoodListState.field_b, ScoringTileFlash.field_j, MenuAndFriendRemovalState.field_e);
        RasterBuffer.field_d.layoutTwoAxisScrollPane(0, 155, false, 19, 298, 20, 406);
    }

    final static void loadFridgeViewBackdrop(int param0, ResourceArchive param1) {
        try {
          AdvanceTimedTileStage.field_p = param1.getFileByName((byte) 123, "minimal/fridge-view-bg.jpg", "");
          DirectByteStorage.field_j = new Sprite(AdvanceTimedTileStage.field_p, (java.awt.Component) ((Object) TBomberAnimation.field_y));
          if (param0 != -1638641311) {
            IndexedBattleSoundAction.createFoodListViewport(-98);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "iu.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    IndexedBattleSoundAction(int param0) {
        this.field_j = 96;
        this.field_k = param0;
    }

    IndexedBattleSoundAction(int param0, int param1) {
        this.field_j = param1;
        this.field_k = param0;
    }

    static {
        field_l = "Public chat is unavailable while setting up a rated game.";
    }
}
