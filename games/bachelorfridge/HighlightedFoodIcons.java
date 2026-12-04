/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighlightedFoodIcons {
    static Sprite[] field_a;

    public static void clearHighlightedFoodIcons(int param0) {
        if (param0 != 12653) {
          return;
        }
        try {
          field_a = null;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gr.B(" + param0 + ')');
        }
    }

    final static String updateChatComposition(int param0) {
        String stackIn_58_0 = null;
        Object stackIn_100_0 = null;
        RuntimeException decompiledCaughtException = null;
        Object var1 = null;
        Object var2 = null;
        String var3 = null;
        String var4 = null;
        String var5 = null;
        int var6 = 0;
        int var7 = 0;
        String var8 = null;
        int var9 = 0;
        int var10 = 0;
        var10 = BachelorFridge.field_y;
        try {
          var1 = null;
          var2 = null;
          if (ChatComposerState.field_d == 0 &&
            null != EffectBatch.field_n) {
            var2 = IndexedBattleSoundAction.field_l;
          }
          if (param0 != 2) {
            field_a = (Sprite[]) null;
          }
          if (ChatComposerState.field_d == 2 &&
            !PrivateChatRecipientState.canUsePrivateChat(-19229)) {
            if (!BirthDateValidator.isPlayerOnFriendList(3, MoveEvent.field_s)) {
              var2 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{AlternateUsernameCredentials.field_k}, ResetSpecial.field_r);
              if (var10 != 0) {
                var2 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{AlternateUsernameCredentials.field_k}, NumericDateInputWidget.field_O);
              }
            } else {
              var2 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{AlternateUsernameCredentials.field_k}, NumericDateInputWidget.field_O);
            }
            if (MoveOrder.field_k) {
              ModalDialog.appendLobbyChatEntry((String) null, 0, param0 + 115, (String) null, (String) (var2), 2);
              BoardChangeBatch.closeQuickChatIfOpen(-1);
            }
          }
          if (null == var2 &&
            !WidgetTheme.field_l &&
            null == IconButtonMenuScreen.field_h) {
            var2 = ClampOperator.field_l;
          }
          if (var2 != null) {
            EventEffect.setChatHeaderText(SlowAllAnimation.field_w, param0 + 3, (String) (var2), 0, (String) null);
          } else {
            var3 = CreatureViewerTutorialLesson.field_l;
            var3 = DisplacementOperator.prefixChatRankIcon(-123, var3);
            var4 = "";
            var5 = "|";
            var6 = ChatComposerState.field_d;
            var7 = 0;
            if (var6 == 2) {
              var4 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{AlternateUsernameCredentials.field_k}, EliminateBattleTeamChange.field_q);
              var8 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var3}, ColorKeyOperator.field_n);
              var7 = -485 + (DisableSpecial.field_r.field_sb + HailAnimation.field_A.field_sb + PerlinNoiseOperator.field_r.stringWidth(var8) - PerlinNoiseOperator.field_r.stringWidth(var4));
              if (var7 < 0) {
                var7 = 0;
              }
            } else {
              if (var6 == 0) {
                if (SnowAnimation.field_w == null &&
                  ResizableModalDialog.field_O) {
                  var4 = "[" + FlyEvent.field_r + "] ";
                }
                if (null != SnowAnimation.field_w) {
                  var6 = 1;
                  if (!ColorGradientOperator.field_k ||
                    null == QuickChatCategoryDefinition.field_n) {
                    var4 = "[" + FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{SnowAnimation.field_w.field_Jb}, HomingMissileSpecial.field_r) + "] ";
                    if (var10 != 0) {
                      var4 = "[" + QuickChatCategoryDefinition.field_n + "] ";
                    }
                  } else {
                    var4 = "[" + QuickChatCategoryDefinition.field_n + "] ";
                  }
                }
              }
              if (SnowEvent.hasPreviousChatPanel(param0 ^ -1373)) {
                stackIn_58_0 = ": ";
              } else {
                stackIn_58_0 = "<img=3>: ";
              }
              var8 = stackIn_58_0;
              var4 = var4 + var3 + var8;
              if (!AlphaWidgetContainer.field_I) {
                if (ToggleBoxPainter.field_j) {
                  var5 = "";
                  var4 = "<col=999999>" + var4 + LineNoiseOperator.field_m + "</col>";
                  if (var10 != 0) {
                    var5 = "";
                    var4 = "<col=999999>" + var4 + CreatureStatusEffectEntry.field_h + "</col>";
                  }
                }
              } else {
                var5 = "";
                var4 = "<col=999999>" + var4 + CreatureStatusEffectEntry.field_h + "</col>";
              }
              var9 = PerlinNoiseOperator.field_r.stringWidth(var4);
              if (!SnowEvent.hasPreviousChatPanel(param0 - 1377)) {
                if (HailAnimation.field_A.field_T &&
                  -HailAnimation.field_A.field_D + CreatureProfileDialog.field_p < var9) {
                  if (AlphaWidgetContainer.field_I) {
                    var1 = "Broken!";
                  } else {
                    var1 = LineNoiseOperator.field_m;
                  }
                }
                if (0 != HailAnimation.field_A.field_R &&
                  var9 > HailAnimation.field_A.field_nb &&
                  !AlphaWidgetContainer.field_I) {
                  HomingMissileEvent.resetChatComposer(param0 ^ 127);
                }
              }
            }
            EventEffect.setChatHeaderText(HazmatEvent.field_u[var6], 5, var4 + BitmapFont.escapeMarkup(BoardChange.field_g.toString()), var7, var5);
            if (!CreatureSpriteRenderer.field_q) {
              DisableSpecial.field_r.field_T = false;
            }
            if (DisableSpecial.field_r.field_T) {
              var1 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var3, AlternateUsernameCredentials.field_k}, PrivateMessagePreviewExplanation.field_a);
            }
          }
          stackIn_100_0 = var1;
          return (String) (stackIn_100_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) (var1), "gr.A(" + param0 + ')');
        }
    }

    static {
    }
}
