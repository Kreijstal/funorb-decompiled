/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    static UiComponent field_a;
    static String field_c;
    static int field_d;
    private java.util.zip.Inflater field_e;
    static Sprite field_b;
    static int field_f;

    final static boolean handleChatComposerTextKey(int param0, int param1, int param2) {
        StringBuilder discarded$0 = null;
        int var3;
        String var4_ref_String;
        int var4;
        int var5;
        String var7;
        int var9;
        int var10;
        int var11;
        String var12;
        String var13;
        String var15;
        String var16;
        String var17;
        String var23;
        String var24;
        String var25;
        String var26;
        String var30;
        String var31;
        String var32;
        String var33;
        String var34;
        String var35;
        String var36;
        String var37;
        String var38;
        String var39;
        String var40;
        String var41;
        Object var42;
        Object var43;
        Object var44;
        Object var45;
        Object var46;
        Object var47;
        Object var48;
        CharSequence var49;
        CharSequence var50;
        CharSequence var51;
        CharSequence var52;
        CharSequence var53;
        int var5Lifetime1;
        String var7Lifetime1;
        String var23Lifetime1;
        String var23Lifetime2;
        String var23Lifetime3;
        String var26Lifetime1;
        String var26Lifetime2;
        String var26Lifetime3;
        String var26Lifetime4;
        String var26Lifetime5;
        String var26Lifetime6;
        String var7Lifetime2;
        String var7Lifetime1Lifetime1;
        String var7Lifetime1Lifetime2;
        String var7Lifetime1Lifetime3;
        String var7Lifetime1Lifetime4;
        String var7Lifetime1Lifetime5;
        String var7Lifetime1Lifetime6;
        String var23Lifetime3Lifetime1;
        String var23Lifetime3Lifetime2;
        String var26Lifetime6Lifetime1;
        String var26Lifetime6Lifetime2;
        String var26Lifetime6Lifetime3;
        var42 = null;
        var43 = null;
        var44 = null;
        var45 = null;
        var46 = null;
        var47 = null;
        var48 = null;
        var11 = BachelorFridge.field_y;
        var3 = 1;
        if (!WidgetTheme.field_l &&
          IconButtonMenuScreen.field_h == null) {
          var3 = 0;
        }
        if (0 == ChatComposerState.field_d &&
          null != EffectBatch.field_n) {
          var3 = 0;
        }
        if (ChatComposerState.field_d == 2 &&
          !PrivateChatRecipientState.canUsePrivateChat(-19229)) {
          var3 = 0;
        }
        if (param1 != 1) {
          return false;
        }
        if (84 == TileSpriteParticleAnimation.field_k) {
          if (var3 != 0) {
            if (BoardChange.field_g.length() > 0) {
              var4_ref_String = BoardChange.field_g.toString();
              var7 = var4_ref_String;
              var7Lifetime2 = var4_ref_String;
              if (TileFlameBorderAnimation.containsCurrentPasswordIgnoringCase(var4_ref_String, -1)) {
                var13 = (String) null;
                var12 = (String) null;
                ModalDialog.appendLobbyChatEntry((String) null, 0, 125, (String) null, ChatPasswordWarningState.field_b, 2);
                ModalDialog.appendLobbyChatEntry((String) null, 0, param1 + 124, (String) null, SequentialTileHighlight.field_n, 2);
                if (var11 != 0) {
                  var5 = ChatComposerState.field_d;
                  if (var5 == 0 &&
                    SnowAnimation.field_w != null) {
                    var5 = 1;
                  }
                  if (AccountRequestState.getChatFilterForChannel(var5, 26291) != 2) {
                    PetAttackSpecial.writeChatMessageRequest(-1, ChatComposerState.field_d, param1 + 108, var4_ref_String, AlternateUsernameCredentials.field_k, param0);
                  } else {
                    HomingMissileEvent.updateChatFilterSetting(116, var5, param2, 1);
                    PetAttackSpecial.writeChatMessageRequest(-1, ChatComposerState.field_d, param1 + 108, var4_ref_String, AlternateUsernameCredentials.field_k, param0);
                  }
                }
              } else {
                var5 = ChatComposerState.field_d;
                if (var5 == 0 &&
                  SnowAnimation.field_w != null) {
                  var5 = 1;
                }
                if (AccountRequestState.getChatFilterForChannel(var5, 26291) != 2) {
                  PetAttackSpecial.writeChatMessageRequest(-1, ChatComposerState.field_d, param1 + 108, var4_ref_String, AlternateUsernameCredentials.field_k, param0);
                } else {
                  HomingMissileEvent.updateChatFilterSetting(116, var5, param2, 1);
                  PetAttackSpecial.writeChatMessageRequest(-1, ChatComposerState.field_d, param1 + 108, var4_ref_String, AlternateUsernameCredentials.field_k, param0);
                }
              }
            }
            ClamsEvent.resetChatInputMode(param1 ^ -128);
            if (var11 == 0) {
              return true;
            }
          }
          if (ChatComposerState.field_d == 0) {
            return true;
          }
          ClamsEvent.resetChatInputMode(-111);
          return true;
        }
        if (85 == TileSpriteParticleAnimation.field_k) {
          if (var3 == 0) {
            return true;
          }
          if (0 >= BoardChange.field_g.length()) {
            return true;
          }
          SleepSpecial.resizeBuilderWithPadding(BoardChange.field_g, param1 ^ 5, BoardChange.field_g.length() - 1, ' ');
          return true;
        }
        var4 = DefeatedCreatureEntry.field_j;
        if (!CreaturePartAnimationSequence.isAcceptedTextInputCharacter((char) var4, 376)) {
          return false;
        }
        if (var3 == 0) {
          return true;
        }
        if (BoardChange.field_g.length() >= 80) {
          return true;
        }
        regionExit1: {
          discarded$0 = BoardChange.field_g.append((char) var4);
          var5Lifetime1 = 485;
          var16 = CreatureViewerTutorialLesson.field_l;
          var23 = var16;
          var26 = var23;
          var7Lifetime1 = var26;
          var26Lifetime1 = var16;
          var7Lifetime1Lifetime1 = var26Lifetime1;
          var15 = DisplacementOperator.prefixChatRankIcon(param1 - 128, var16);
          var23Lifetime1 = var15;
          var26Lifetime2 = var23Lifetime1;
          var7Lifetime1Lifetime2 = var26Lifetime2;
          var26Lifetime3 = var15;
          var7Lifetime1Lifetime3 = var26Lifetime3;
          var17 = var15;
          var23Lifetime2 = var17;
          var26Lifetime4 = var23Lifetime2;
          var7Lifetime1Lifetime4 = var26Lifetime4;
          var26Lifetime5 = var17;
          var7Lifetime1Lifetime5 = var26Lifetime5;
          if (ChatComposerState.field_d != 2) {
            var7Lifetime1Lifetime6 = "";
            var26Lifetime6 = var7Lifetime1Lifetime6;
            var23Lifetime3 = var26Lifetime6;
            var26Lifetime6Lifetime1 = var23Lifetime3;
            var7Lifetime1Lifetime6 = var26Lifetime6Lifetime1;
            var7Lifetime1Lifetime6 = var26Lifetime6Lifetime1;
            var23Lifetime3Lifetime1 = var7Lifetime1Lifetime6;
            var26Lifetime6Lifetime2 = var23Lifetime3Lifetime1;
            var7Lifetime1Lifetime6 = var26Lifetime6Lifetime2;
            if (ChatComposerState.field_d != 0) {
              var23Lifetime3Lifetime2 = var7Lifetime1Lifetime6 + var17 + ": ";
              var26Lifetime6Lifetime3 = var23Lifetime3Lifetime2;
              var7Lifetime1Lifetime6 = var26Lifetime6Lifetime3;
              var26Lifetime6Lifetime3 = var23Lifetime3Lifetime2;
              var7Lifetime1Lifetime6 = var26Lifetime6Lifetime3;
              var5Lifetime1 = var5Lifetime1 - PerlinNoiseOperator.field_r.stringWidth(var23Lifetime3Lifetime2);
              if (var11 != 0) {
                var49 = (CharSequence) ((Object) AlternateUsernameCredentials.field_k);
                var24 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{PacketBuffer.formatBase37DisplayName(var49, 7995)}, EliminateBattleTeamChange.field_q);
                var26Lifetime6Lifetime3 = var24;
                var7Lifetime1Lifetime6 = var26Lifetime6Lifetime3;
                var26Lifetime6Lifetime3 = var24;
                var7Lifetime1Lifetime6 = var26Lifetime6Lifetime3;
                var25 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var15}, ColorKeyOperator.field_n);
                var26Lifetime6Lifetime3 = var25;
                var7Lifetime1Lifetime6 = var26Lifetime6Lifetime3;
                var26Lifetime6Lifetime3 = var25;
                var7Lifetime1Lifetime6 = var26Lifetime6Lifetime3;
                var26Lifetime6Lifetime3 = var7Lifetime1Lifetime6;
                var7Lifetime1Lifetime6 = var26Lifetime6Lifetime3;
                var9 = PerlinNoiseOperator.field_r.stringWidth(var24);
                var10 = PerlinNoiseOperator.field_r.stringWidth(var25);
                if (var10 >= var9) {
                  var5Lifetime1 = var5Lifetime1 - var10;
                }
                var5Lifetime1 = var5Lifetime1 - var9;
              }
              break regionExit1;
            }
            if (null == SnowAnimation.field_w) {
              if (!ResizableModalDialog.field_O) {
                if (SnowAnimation.field_w == null) {
                  var30 = var7Lifetime1Lifetime6 + var17 + ": ";
                  var7Lifetime1Lifetime6 = var30;
                  var7Lifetime1Lifetime6 = var30;
                  var5Lifetime1 = var5Lifetime1 - PerlinNoiseOperator.field_r.stringWidth(var30);
                  if (var11 != 0) {
                    var50 = (CharSequence) ((Object) AlternateUsernameCredentials.field_k);
                    var31 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{PacketBuffer.formatBase37DisplayName(var50, 7995)}, EliminateBattleTeamChange.field_q);
                    var7Lifetime1Lifetime6 = var31;
                    var7Lifetime1Lifetime6 = var31;
                    var32 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var15}, ColorKeyOperator.field_n);
                    var7Lifetime1Lifetime6 = var32;
                    var7Lifetime1Lifetime6 = var32;
                    var9 = PerlinNoiseOperator.field_r.stringWidth(var31);
                    var10 = PerlinNoiseOperator.field_r.stringWidth(var32);
                    if (var10 >= var9) {
                      var5Lifetime1 = var5Lifetime1 - var10;
                    }
                    var5Lifetime1 = var5Lifetime1 - var9;
                  }
                  if (var5Lifetime1 < PerlinNoiseOperator.field_r.stringWidth(BoardChange.field_g.toString())) {
                    SleepSpecial.resizeBuilderWithPadding(BoardChange.field_g, 4, -1 + BoardChange.field_g.length(), ' ');
                  }
                  return true;
                }
                if (ColorGradientOperator.field_k &&
                  null != QuickChatCategoryDefinition.field_n) {
                  var7Lifetime1Lifetime6 = "[" + QuickChatCategoryDefinition.field_n + "] ";
                  if (var11 != 0) {
                    var7Lifetime1Lifetime6 = "[" + FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{SnowAnimation.field_w.field_Jb}, HomingMissileSpecial.field_r) + "] ";
                  }
                } else {
                  var7Lifetime1Lifetime6 = "[" + FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{SnowAnimation.field_w.field_Jb}, HomingMissileSpecial.field_r) + "] ";
                }
                var33 = var7Lifetime1Lifetime6 + var17 + ": ";
                var5Lifetime1 = var5Lifetime1 - PerlinNoiseOperator.field_r.stringWidth(var33);
                if (var11 != 0) {
                  var51 = (CharSequence) ((Object) AlternateUsernameCredentials.field_k);
                  var34 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{PacketBuffer.formatBase37DisplayName(var51, 7995)}, EliminateBattleTeamChange.field_q);
                  var35 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var15}, ColorKeyOperator.field_n);
                  var9 = PerlinNoiseOperator.field_r.stringWidth(var34);
                  var10 = PerlinNoiseOperator.field_r.stringWidth(var35);
                  if (var10 >= var9) {
                    var5Lifetime1 = var5Lifetime1 - var10;
                  }
                  var5Lifetime1 = var5Lifetime1 - var9;
                }
                break regionExit1;
              }
              var7Lifetime1Lifetime6 = "[" + FlyEvent.field_r + "] ";
            }
            if (SnowAnimation.field_w == null) {
              var36 = var7Lifetime1Lifetime6 + var17 + ": ";
              var7Lifetime1Lifetime6 = var36;
              var7Lifetime1Lifetime6 = var36;
              var5Lifetime1 = var5Lifetime1 - PerlinNoiseOperator.field_r.stringWidth(var36);
              if (var11 != 0) {
                var52 = (CharSequence) ((Object) AlternateUsernameCredentials.field_k);
                var37 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{PacketBuffer.formatBase37DisplayName(var52, 7995)}, EliminateBattleTeamChange.field_q);
                var7Lifetime1Lifetime6 = var37;
                var7Lifetime1Lifetime6 = var37;
                var38 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var15}, ColorKeyOperator.field_n);
                var7Lifetime1Lifetime6 = var38;
                var7Lifetime1Lifetime6 = var38;
                var9 = PerlinNoiseOperator.field_r.stringWidth(var37);
                var10 = PerlinNoiseOperator.field_r.stringWidth(var38);
                if (var10 >= var9) {
                  var5Lifetime1 = var5Lifetime1 - var10;
                }
                var5Lifetime1 = var5Lifetime1 - var9;
              }
              break regionExit1;
            }
            if (ColorGradientOperator.field_k &&
              null != QuickChatCategoryDefinition.field_n) {
              var7Lifetime1Lifetime6 = "[" + QuickChatCategoryDefinition.field_n + "] ";
              if (var11 != 0) {
                var7Lifetime1Lifetime6 = "[" + FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{SnowAnimation.field_w.field_Jb}, HomingMissileSpecial.field_r) + "] ";
              }
            } else {
              var7Lifetime1Lifetime6 = "[" + FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{SnowAnimation.field_w.field_Jb}, HomingMissileSpecial.field_r) + "] ";
            }
            var39 = var7Lifetime1Lifetime6 + var17 + ": ";
            var5Lifetime1 = var5Lifetime1 - PerlinNoiseOperator.field_r.stringWidth(var39);
            if (var11 != 0) {
              var53 = (CharSequence) ((Object) AlternateUsernameCredentials.field_k);
              var40 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{PacketBuffer.formatBase37DisplayName(var53, 7995)}, EliminateBattleTeamChange.field_q);
              var41 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var15}, ColorKeyOperator.field_n);
              var9 = PerlinNoiseOperator.field_r.stringWidth(var40);
              var10 = PerlinNoiseOperator.field_r.stringWidth(var41);
              if (var10 >= var9) {
                var5Lifetime1 = var5Lifetime1 - var10;
                var5Lifetime1 = var5Lifetime1 - var9;
              } else {
                var5Lifetime1 = var5Lifetime1 - var9;
              }
            }
          } else {
            var53 = (CharSequence) ((Object) AlternateUsernameCredentials.field_k);
            var40 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{PacketBuffer.formatBase37DisplayName(var53, 7995)}, EliminateBattleTeamChange.field_q);
            var41 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{var15}, ColorKeyOperator.field_n);
            var9 = PerlinNoiseOperator.field_r.stringWidth(var40);
            var10 = PerlinNoiseOperator.field_r.stringWidth(var41);
            if (var10 >= var9) {
              var5Lifetime1 = var5Lifetime1 - var10;
              if (var11 != 0) {
                var5Lifetime1 = var5Lifetime1 - var9;
              }
            } else {
              var5Lifetime1 = var5Lifetime1 - var9;
            }
          }
        }
        if (var5Lifetime1 >= PerlinNoiseOperator.field_r.stringWidth(BoardChange.field_g.toString())) {
          return true;
        }
        SleepSpecial.resizeBuilderWithPadding(BoardChange.field_g, 4, -1 + BoardChange.field_g.length(), ' ');
        return true;
    }

    public GzipDecompressor() {
        this(-1, 1000000, 1000000);
    }

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    final static String formatLobbyPlayerStatusMessage(String param0, int param1, int param2) {
        String stackIn_3_0 = null;
        String stackIn_7_0 = null;
        String stackIn_10_0 = null;
        String stackIn_13_0 = null;
        String stackIn_16_0 = null;
        String stackIn_22_0 = null;
        String stackIn_25_0 = null;
        String stackIn_28_0 = null;
        String stackIn_31_0 = null;
        String stackIn_34_0 = null;
        String stackIn_38_0 = null;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1 == 1) {
            stackIn_3_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, DisableEvent.field_r);
            return stackIn_3_0;
          }
          if (param1 == 2) {
            stackIn_7_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, HuffmanCodec.field_e);
            return stackIn_7_0;
          }
          if (param1 == 3) {
            stackIn_10_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, BoardTile.field_c);
            return stackIn_10_0;
          }
          if (param1 == 4) {
            stackIn_13_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, GameClock.field_b);
            return stackIn_13_0;
          }
          if (param1 == 5) {
            stackIn_16_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, CubicBezierCurve.field_c);
            return stackIn_16_0;
          }
          if (param2 != -1) {
            field_a = (UiComponent) null;
          }
          if (param1 == 6) {
            stackIn_22_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, LobbyConnectionMessages.field_s);
            return stackIn_22_0;
          }
          if (param1 == 7) {
            stackIn_25_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, AttackOrder.field_i);
            return stackIn_25_0;
          }
          if (param1 == 8) {
            stackIn_28_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, NanoGameClock.field_j);
            return stackIn_28_0;
          }
          if (param1 == 11) {
            stackIn_31_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, DamagePopupAnimation.field_o);
            return stackIn_31_0;
          }
          if (param1 == 12) {
            stackIn_34_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, AirstrikeProjectileAnimation.field_x);
            return stackIn_34_0;
          }
          if (13 != param1) {
            return null;
          }
          stackIn_38_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, PcmOutputWorker.field_a);
          return stackIn_38_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_42_0 = var3;
          stackIn_42_1 = new StringBuilder().append("vaa.A(");
          if (param0 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_b = null;
        field_c = null;
        if (param0 != -1) {
          return;
        }
        field_a = null;
    }

    final void decompress(PacketBuffer param0, byte[] param1, int param2) {
        try {
          Exception exception = null;
          RuntimeException runtimeException = null;
          RuntimeException stackIn_14_0 = null;
          StringBuilder stackIn_14_1 = null;
          String stackIn_15_2 = null;
          StringBuilder stackIn_17_1 = null;
          String stackIn_18_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (31 == param0.payload[param0.position] &&
              param0.payload[param0.position + 1] == -117) {
              if (this.field_e == null) {
                this.field_e = new java.util.zip.Inflater(true);
              }
              try {
                this.field_e.setInput(param0.payload, 10 + param0.position, param0.payload.length - 8 + (-param0.position + param2));
                this.field_e.inflate(param1);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                exception = (Exception) (Object) decompiledCaughtException;
                this.field_e.reset();
                throw new RuntimeException("");
              }
              this.field_e.reset();
              return;
            }
            throw new RuntimeException("");
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            runtimeException = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_14_0 = runtimeException;
            stackIn_14_1 = new StringBuilder().append("vaa.C(");
            if (param0 == null) {
              stackIn_15_2 = "null";
            } else {
              stackIn_15_2 = "{...}";
            }
            stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
            if (param1 == null) {
              stackIn_18_2 = "null";
            } else {
              stackIn_18_2 = "{...}";
            }
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_c = "Solicitation";
        field_f = -1;
    }
}
