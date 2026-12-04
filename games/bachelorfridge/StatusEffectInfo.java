/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatusEffectInfo {
    int field_i;
    private int field_b;
    static String field_h;
    static ArenaBoardLayout[] field_g;
    static int field_c;
    static int field_a;
    static Sprite field_f;
    String name;
    String description;

    final static void refreshActiveClientScreen(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        int[] var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        int[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int[] var7 = null;
        int[] var8 = null;
        int[] var9 = null;
        int[] var10 = null;
        int[] var1Lifetime1;
        int var2Lifetime1;
        var3 = BachelorFridge.field_y;
        try {
          if (OhNoEvent.field_s == ClientModeAndKeyboardState.field_m) {
            return;
          }
          if (GameClock.isNonnegativeScreenId(OhNoEvent.field_s, 124)) {
            LevitateSpecial.field_p[OhNoEvent.field_s].onMenuExit(-5);
          }
          RisingBeamAnimation.selectMusicForClientState((byte) 22, ClientModeAndKeyboardState.field_m);
          OhNoEvent.field_s = ClientModeAndKeyboardState.field_m;
          TimedAreaAttackAnimation.field_w = OrbitingCreatureHighlight.field_h;
          SplitAnimation.field_v = 0;
          if (ClientModeAndKeyboardState.field_m != 1 &&
            ClientModeAndKeyboardState.field_m != -3) {
            OneEvent.setHoveredFoodIconIndex(0, -114);
          }
          if (!param0) {
            field_h = (String) null;
          }
          if (ByteStorage.field_b) {
            ByteStorage.field_b = false;
            LobbyChatEntry.field_f = null;
            ActiveBattleScreenState.field_c = null;
            UiComponent.field_fb = null;
            BananarangAnimation.releaseBattleSpriteBanks(17035);
            OhNoEvent.clearBattleDialogResources(34);
          }
          if (BattleSoundAndArtworkState.field_c) {
            AirstrikeEvent.field_q = new IntrusiveDeque();
            var9 = ZombiesSpecial.field_q;
            var7 = var9;
            var4 = var7;
            var1 = var4;
            for (var2 = 0; var2 < 8; var2++) {
              var9[var2] = 0;
            }
            var10 = TextureLine.field_i;
            var8 = var10;
            var5 = var8;
            var1Lifetime1 = var5;
            var6 = 0;
            var2Lifetime1 = var6;
            while (var6 < 8) {
              var10[var6] = 0;
              var6++;
            }
            BattleSoundAndArtworkState.field_c = false;
          }
          if (LabeledWidgetContainer.field_D) {
            FirstBattleTutorialLesson.clearOpenClientDialogs((byte) -109);
            FlirtEvent.clearLobbyState(46);
            DualLinkNode.clearSocialLists(106);
            LabeledWidgetContainer.field_D = false;
          }
          if (OhNoEvent.field_s == 12) {
            AirstrikeEvent.stopActiveMenuSounds(-89);
          } else {
            if (OhNoEvent.field_s == 0) {
              AirstrikeEvent.stopActiveMenuSounds(-89);
            } else {
              if (OhNoEvent.field_s == -2) {
                AirstrikeEvent.stopActiveMenuSounds(-89);
              }
            }
          }
          if (OhNoEvent.field_s != 0 &&
            ClientModeAndKeyboardState.field_m == -3 &&
            OhNoEvent.field_s != 12) {
            FreezerAssetLoader.loadFreezerAssets((byte) -44, IterableNodeHashTable.field_a);
            return;
          }
          if (ClientModeAndKeyboardState.field_m == -1) {
            TargetedAttackEvent.loadSharedStatisticsPanelAssets(true, IterableNodeHashTable.field_a);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref), "rs.D(" + param0 + ')');
        }
    }

    final static boolean hasActiveClientView(boolean param0) {
        boolean stackIn_6_0 = false;
        if (!param0) {
          return true;
        }
        stackIn_6_0 = (null != BattleVictoryWarningAndAssets.field_e) && (null != BattleVictoryWarningAndAssets.field_e.getTopOpenDialog(0));
        return stackIn_6_0;
    }

    final static ResourceArchive createClientResourceArchive(int param0, boolean param1, int param2, boolean param3, int param4) {
        if (param2 != 0) {
          StatusEffectInfo.refreshActiveClientScreen(false);
        }
        return CachedResourceArchiveFactory.createCachedResourceArchive(param3, 2097152, false, param0, param1, param4);
    }

    public static void releaseStatics(int param0) {
        field_f = null;
        if (param0 != 2) {
          StatusEffectInfo.hasActiveClientView(true);
        }
        field_g = null;
        field_h = null;
    }

    StatusEffectInfo(int param0, int param1) {
        this.field_i = param1;
        this.field_b = param0;
        this.name = CreatureStatusEffectEntry.field_g[this.field_b];
        this.description = HoveringStatusVisual.field_k[this.field_b];
    }

    static {
        field_h = "You can spectate this game";
    }
}
