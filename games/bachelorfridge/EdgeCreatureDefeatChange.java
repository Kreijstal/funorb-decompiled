/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EdgeCreatureDefeatChange extends BoardChange {
    static Sprite[] field_m;
    CreatureRef field_n;

    EdgeCreatureDefeatChange(PacketBuffer param0) {
        this(CreatureReferenceAndRemovalState.readPackedCreatureReference(param0, (byte) 9));
    }

    final void writePayload(PacketBuffer param0, byte param1) {
        try {
          FlirtAnimation.writePackedCreatureReference(this.field_n, 108, param0);
          int var3_int = -18 / ((param1 - 37) / 38);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ns.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_m = null;
        if (param0 != -11) {
          EdgeCreatureDefeatChange.releaseStatics(-52);
        }
    }

    final void applyToBattle(boolean param0, BattleState param1) {
        BattleCreature var3 = this.field_n.resolveCreature(107, param1);
        if (var3 == null) {
          return;
        }
        try {
          var3.removeDefeatedCreatureFromTile(-106);
          var3.field_A = param0 ? true : false;
          param1.field_R = false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ns.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void showAccountDialogResult(String param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ImageProducerRasterBuffer.field_j = false;
          ChatVisibilityState.field_b = false;
          if (AccountDialogAndTextJoinState.field_b != null &&
            AccountDialogAndTextJoinState.field_b.field_C) {
            if (param2 == 8) {
              param2 = 2;
              if (!CreaturePartTransform.field_i) {
                param0 = TeleportSpecial.field_q;
              } else {
                param0 = ClamsSpecial.field_q;
              }
              FridgeScreen.field_e.setAccountAndClearPassword(-113, IncomingSpecial.field_p);
            }
            var3_int = 1;
            if (param2 == 10) {
              var3_int = 0;
              QuickChatAndRetryState.showLoginRetryPanel((byte) -106);
            }
            if (var3_int != 0) {
              if (ImageProducerRasterBuffer.field_j) {
                param0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param0}, LobbyRosterPanel.field_Cb);
              }
              if (UiComponent.field_s) {
                param0 = RetryMessageAndSearchFilterState.field_a;
              }
              AccountDialogAndTextJoinState.field_b.showResult(param2, param0, true);
            }
            if (param2 != 256 &&
              param2 != 10 &&
              !CreaturePartTransform.field_i) {
              FridgeScreen.field_e.clearCredentials(false);
            }
          }
          if (param1 == -11) {
            return;
          }
          var4 = (String) null;
          EdgeCreatureDefeatChange.showAccountDialogResult((String) null, 125, 54);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_26_0 = var3;
          stackIn_26_1 = new StringBuilder().append("ns.D(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    EdgeCreatureDefeatChange(CreatureRef param0) {
        try {
          this.field_j = 8;
          this.field_n = param0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ns.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void applyForAnimation(BoardChangeAnimation param0, int param1) {
        try {
          param0.addChild(27799, new FlyCaptureAnimation(param0.field_o, this));
          if (param1 > -2) {
            BattleState var4 = (BattleState) null;
            this.applyToBattle(false, (BattleState) null);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ns.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
    }
}
