/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TowerPassageAndCombatState {
    static String field_d;
    static int[][] field_c;
    static int[] field_e;
    static int field_g;
    static boolean[][][] field_b;
    static String field_a;
    static Sprite field_f;

    final static void snapshotPointerInput(int param0) {
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = KeyboardAndLoginSupport.field_b;
        synchronized (var1) {
          DialogMessagePane.field_L = DialogMessagePane.field_L + 1;
          TowerSoundAndEffectState.field_e = IndexedSpriteState.field_h;
          ConfirmedEmailAvailabilityValidator.field_u = ProxyAuthenticationRequiredException.mouseX;
          MarkedSliderRenderer.field_d = PointerAndTowerProjectionSupport.mouseY;
          StripedProgressWidget.field_P = TextLayoutAndKeySprites.field_c;
          TextLayoutAndKeySprites.field_c = false;
          ArchiveNetworkClient.field_n = SoundEffectPlayback.field_o;
          GameOverlayController.field_a = DualLinkNodeHashTable.pressX;
          if (param0 != 30210) {
            TowerPassageAndCombatState.updateNearestRocketeerActivity(71, 118, (byte) -25, 29);
          }
          AgeValidator.field_m = FullscreenNoticeType.pressY;
          SoundEffectPlayback.field_o = 0;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = (int[][]) null;
        field_b = (boolean[][][]) null;
        field_e = null;
        if (param0 == -9386) {
          field_f = null;
          field_a = null;
          field_d = null;
          return;
        }
    }

    final static void updateNearestRocketeerActivity(int param0, int param1, byte param2, int param3) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        Object var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var8 = 0;
        LevelEntity var9 = null;
        LevelEntity var10 = null;
        LevelEntity var11 = null;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          var4 = null;
          var5 = -1;
          if (TowerEntityAndLevelState.field_g.length <= QuickChatPhrase.field_s) {
            QuickChatPhrase.field_s = -1;
          }
          if (QuickChatPhrase.field_s > 0) {
            var4 = TowerEntityAndLevelState.field_g[QuickChatPhrase.field_s];
          }
          if (param2 <= 87) {
            field_f = (Sprite) null;
          }
          if (var4 != null) {
            var5 = RankingQuery.getWeightedSquaredDistanceToPlayer(((LevelEntity) (var4)).x, param3, ((LevelEntity) (var4)).y, param1, (byte) 79);
          }
          for (var7 = 0; TowerEntityAndLevelState.field_g.length > var7; var7++) {
            if (null != TowerEntityAndLevelState.field_g[var7]) {
              var10 = TowerEntityAndLevelState.field_g[var7];
              var4 = var10;
              if (4 == var10.type) {
                var6 = RankingQuery.getWeightedSquaredDistanceToPlayer(var10.x, param3, var10.y, param1, (byte) 79);
                if (var6 >= 0 &&
                  var5 > var6 &&
                  0 < var5) {
                  var5 = var6;
                  QuickChatPhrase.field_s = var10.field_y;
                }
              }
            }
          }
          if (QuickChatPhrase.field_s < 0) {
            LoopingSoundAndInputSupport.stopPositionalSoundLoop(126);
            return;
          }
          if (!CheckboxWidget.field_Q) {
            if (TowerEntityAndLevelState.field_g.length <= QuickChatPhrase.field_s) {
              LoopingSoundAndInputSupport.stopPositionalSoundLoop(121);
              return;
            }
            var9 = TowerEntityAndLevelState.field_g[QuickChatPhrase.field_s];
            var11 = var9;
            if (var11 != null &&
              var11.type == 4) {
              RadialSelectorWidget.startPositionalSoundLoop(var11.field_y, var11.x, var11.y, param1, 1, var11.variant, param3, AccountRegistrationPanel.field_T[var9.type], true, param0);
              return;
            }
            LoopingSoundAndInputSupport.stopPositionalSoundLoop(122);
            return;
          }
          if (!CheckboxWidget.field_Q) {
            return;
          }
          if (TowerEntityAndLevelState.field_g.length <= QuickChatPhrase.field_s) {
            LoopingSoundAndInputSupport.stopPositionalSoundLoop(123);
            return;
          }
          var4 = TowerEntityAndLevelState.field_g[QuickChatPhrase.field_s];
          if (var4 != null &&
            ((LevelEntity) (var4)).type == 4) {
            AccountRegistrationPanel.repositionActiveSoundLoop(((LevelEntity) (var4)).x, AccountRegistrationPanel.field_T[((LevelEntity) (var4)).type], ((LevelEntity) (var4)).variant, 1, param0, ((LevelEntity) (var4)).field_y, ((LevelEntity) (var4)).y, param1, (byte) -72, param3);
            if (IntrusiveDequeCursor.field_g == 0) {
              LoopingSoundAndInputSupport.stopPositionalSoundLoop(121);
            }
            return;
          }
          LoopingSoundAndInputSupport.stopPositionalSoundLoop(122);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) (var4), "cb.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_b = new boolean[][][]{new boolean[][]{new boolean[]{false, true, true, true, true, false}, new boolean[]{false}, new boolean[]{false}, new boolean[]{true, true, true, true, true, true}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false}}, new boolean[][]{new boolean[]{false, true, true, true, true, false}, new boolean[]{false, true, true, true, true}, new boolean[]{true, true, true, true}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false, false, false, false, true, true, true}, new boolean[]{false}}, new boolean[][]{new boolean[]{true, true, true, true, true, false}, new boolean[]{false}, new boolean[]{false}, new boolean[]{false}, new boolean[]{true, true, false, true, true, true}, new boolean[]{false}, new boolean[]{false, false, false, true, true, true}}};
        field_d = "Members";
        field_g = -1;
        field_a = "Waiting for sound effects";
        field_f = null;
    }
}
