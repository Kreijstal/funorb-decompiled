/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchingFieldValidator extends TextFieldValidator {
    private TextInputWidget field_h;
    static String field_g;
    static IndexedSprite[] field_k;
    static String field_i;
    static boolean field_j;

    public static void releaseStatics(int param0) {
        field_k = null;
        if (param0 > -95) {
          return;
        }
        field_g = null;
        field_i = null;
    }

    final static void selectClientScreen(int param0, int param1, int param2, boolean param3) {
        if (ClientModeAndKeyboardState.field_m == param1) {
          return;
        }
        ClientModeAndKeyboardState.field_m = param1;
        DirectionalCreatureParticleSweep.field_o = param2;
        SplitAnimation.field_v = 0;
        if (!GameClock.isNonnegativeScreenId(ClientModeAndKeyboardState.field_m, 120)) {
          boolean decompiledFrameRemainder0 = true;
          if (OhNoEvent.field_s == 0) {
            if (ClientModeAndKeyboardState.field_m != -3) {
              if (ClientModeAndKeyboardState.field_m != 7) {
                if (ClientModeAndKeyboardState.field_m == 8) {
                  DirectionalCreatureParticleSweep.field_o = 0;
                }
              } else {
                DirectionalCreatureParticleSweep.field_o = 0;
              }
              if ((~OhNoEvent.field_s == param0 ||
                OhNoEvent.field_s == 1) &&
                ClientModeAndKeyboardState.field_m == 0) {
                LeaderboardAndTutorialState.field_b = false;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              MatchResultCreatureEntry.field_f = false;
              LeaderboardAndTutorialState.field_b = true;
            }
          }
          if (decompiledFrameRemainder0) {
            if (ClientModeAndKeyboardState.field_m == 7) {
              DirectionalCreatureParticleSweep.field_o = 0;
              if ((~OhNoEvent.field_s == param0 ||
                OhNoEvent.field_s == 1) && ClientModeAndKeyboardState.field_m == 0) {
                LeaderboardAndTutorialState.field_b = false;
              }
            } else {
              if (ClientModeAndKeyboardState.field_m != 8) {
                if ((~OhNoEvent.field_s == param0 ||
                  OhNoEvent.field_s == 1) &&
                  ClientModeAndKeyboardState.field_m == 0) {
                  LeaderboardAndTutorialState.field_b = false;
                }
              } else {
                DirectionalCreatureParticleSweep.field_o = 0;
                if ((~OhNoEvent.field_s == param0 ||
                  OhNoEvent.field_s == 1) && ClientModeAndKeyboardState.field_m == 0) {
                  LeaderboardAndTutorialState.field_b = false;
                }
              }
            }
          }
        } else {
          LevitateSpecial.field_p[ClientModeAndKeyboardState.field_m].onMenuEnter(param3, 32);
          if (ClientModeAndKeyboardState.field_m == 11) {
            FridgeControlIconState.resetPointerInteraction(param3, (byte) -77);
          }
          if (OhNoEvent.field_s == 0) {
            if (ClientModeAndKeyboardState.field_m != -3) {
              if (ClientModeAndKeyboardState.field_m != 7) {
                if (ClientModeAndKeyboardState.field_m == 8) {
                  DirectionalCreatureParticleSweep.field_o = 0;
                }
              } else {
                DirectionalCreatureParticleSweep.field_o = 0;
              }
              if (~OhNoEvent.field_s == param0) {
                if (ClientModeAndKeyboardState.field_m == 0) {
                  LeaderboardAndTutorialState.field_b = false;
                }
              } else {
                if (OhNoEvent.field_s == 1 &&
                  ClientModeAndKeyboardState.field_m == 0) {
                  LeaderboardAndTutorialState.field_b = false;
                }
              }
              if (1 == ClientModeAndKeyboardState.field_m) {
                OrbitingCreatureHighlight.field_h = true;
              }
              return;
            }
            MatchResultCreatureEntry.field_f = false;
            LeaderboardAndTutorialState.field_b = true;
          }
          if (ClientModeAndKeyboardState.field_m == 7) {
            DirectionalCreatureParticleSweep.field_o = 0;
          } else {
            if (ClientModeAndKeyboardState.field_m == 8) {
              DirectionalCreatureParticleSweep.field_o = 0;
            }
          }
          if (~OhNoEvent.field_s == param0) {
            if (ClientModeAndKeyboardState.field_m == 0) {
              LeaderboardAndTutorialState.field_b = false;
            }
          } else {
            if (OhNoEvent.field_s == 1 &&
              ClientModeAndKeyboardState.field_m == 0) {
              LeaderboardAndTutorialState.field_b = false;
            }
          }
        }
        if (1 == ClientModeAndKeyboardState.field_m) {
          OrbitingCreatureHighlight.field_h = true;
        }
    }

    final static void layoutSharedChatPanel(int param0, int param1, int param2, int param3, int param4, int param5) {
        int var12 = 0;
        int var6_int = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int var14 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7Lifetime1;
        var14 = BachelorFridge.field_y;
        try {
          var6_int = param1 + 8 + (487 + param5 + 8);
          DefaultWidgetRenderer.field_d.setBounds(SoundCache.field_a.field_p - 6, 31407, -6 + var6_int, 3, 3);
          var7 = DefaultWidgetRenderer.field_d.field_p - 5;
          ResetAnimation.field_w.setBounds(param3, 31407, 2 + param1 - (-485 - param5), 5, -param3 + var7);
          HailAnimation.field_A.setBounds(param3, 31407, -DisableSpecial.field_r.field_sb + (ResetAnimation.field_w.field_sb - param1), param1, 0);
          var7 = var7 - (param3 + 2);
          DisableSpecial.field_r.setBounds(param3, 31407, DisableSpecial.field_r.field_sb, param1 + HailAnimation.field_A.field_sb, 0);
          AccountRequestState.field_b.layoutVerticalScrollPane((byte) -58, -5 + var7, 5, 5, param5 + 2 + 485 + param1, param5, 2);
          if (BirthMonthSelector.field_d != null) {
            BirthMonthSelector.field_d.setBounds(AccountRequestState.field_b.field_kb, AccountRequestState.field_b.field_p, (byte) 59, AccountRequestState.field_b.field_sb, AccountRequestState.field_b.field_rb);
          }
          var8 = -var6_int - param1 + SoundCache.field_a.field_sb;
          var9 = var8 / 2;
          var10 = param0 + var9 + param1;
          var11 = 0;
          for (var12 = 0; 6 > var12; var12++) {
            if (var12 >= 5 ||
              null != FridgeTutorialAndAssetState.field_l[var12]) {
              var13 = (-6 + SoundCache.field_a.field_p + 2) * var11 / (ArchiveIndex.field_k + 1) + 3;
              var11++;
              var7Lifetime1 = -var13 + (3 + ((2 + (-6 + SoundCache.field_a.field_p)) * var11 / (ArchiveIndex.field_k + 1) - 2));
              if (var12 < 5) {
                FridgeTutorialAndAssetState.field_l[var12].setBounds(var7Lifetime1, 31407, var8, var6_int, var13);
                TimedCreaturePoseAnimation.field_o[var12].setBounds(var7Lifetime1, 31407, var9 - param1, param1, 0);
                PasswordValidator.field_i[var12].setBounds(-param2 + var7Lifetime1 - param2, 31407, param0, var9, param2);
                ArenaIntroductionTutorialLesson.field_m[var12].setBounds(var7Lifetime1 + (-param2 - param2), 31407, var8 - param1 - var10, var10, param2);
              } else {
                FullscreenFocusCanvas.field_a.setBounds(var7Lifetime1, 31407, var8, var6_int, var13);
              }
            }
          }
          if (param4 >= -87) {
            field_j = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var6), "hb.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final InputValidationResult getValidationStatus(String param0, boolean param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        InputValidationResult stackIn_2_0 = null;
        InputValidationResult stackIn_8_0 = null;
        InputValidationResult stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            stackIn_2_0 = (InputValidationResult) null;
            return stackIn_2_0;
          }
          if (this.field_h instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_h)).getFieldValidator(16728128);
            if (var3 != null &&
              var3.getValidationStatus(-19704) != PasswordMaskedTextRenderer.field_u) {
              stackIn_8_0 = FoodShopPanel.field_f;
              return stackIn_8_0;
            }
          }
          if (param0.equals(this.field_h.text)) {
            stackIn_12_0 = PasswordMaskedTextRenderer.field_u;
          } else {
            stackIn_12_0 = FoodShopPanel.field_f;
          }
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("hb.C(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getValidationMessage(byte param0, String param1) {
        FieldValidator var3 = null;
        int var3_int = 0;
        RuntimeException var3_ref = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        String stackIn_12_0 = null;
        Object stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_h instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_h)).getFieldValidator(16728128);
            if (var3 != null) {
              if (var3.getValidationStatus(-19704) == PasswordMaskedTextRenderer.field_u &&
                !param1.equals(this.field_h.text)) {
                stackIn_6_0 = LobbyRosterPacketHandler.field_l;
                return stackIn_6_0;
              }
              stackIn_8_0 = var3.getValidationMessage((byte) 36);
              return stackIn_8_0;
            }
          }
          if (!param1.equals(this.field_h.text)) {
            stackIn_12_0 = LobbyRosterPacketHandler.field_l;
            return stackIn_12_0;
          }
          var3_int = 117 / ((param0 + 8) / 45);
          stackIn_14_0 = null;
          return (String) (stackIn_14_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("hb.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    MatchingFieldValidator(TextInputWidget param0, TextInputWidget param1) {
        super(param0);
        try {
          this.field_h = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = "EXCLUSIVE";
        field_i = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        field_j = false;
    }
}
