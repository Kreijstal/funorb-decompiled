/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClearPendingPetAttackEffect extends EventEffect {
    static MenuSelectionState field_i;

    final void write(PacketBuffer param0, byte param1) {
        try {
          int var3_int = 73 % ((param1 - 34) / 58);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ic.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        try {
          param1.field_R = false;
          if (param2 != 12) {
            PcmSample var5 = (PcmSample) null;
            ClearPendingPetAttackEffect.playSoundEffectAtVolume(-10, (PcmSample) null, -60);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ic.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    ClearPendingPetAttackEffect() {
    }

    final static void updateTutorialAndBattleResults(int param0) {
        if (null != GameChatAndStarterMenuState.field_l &&
          EmailLoginLabelState.field_b) {
          GameChatAndStarterMenuState.field_l.updateBoardMessageInput(-47);
        }
        if (!MatchResultCreatureEntry.field_h[CreatureType.field_n].field_i) {
          ImageProducerRasterBuffer.field_h.field_c.updateComponentTreeInput(19842, true);
          if (ImageProducerRasterBuffer.field_h.field_c.field_R == 1) {
            ShieldSpecial.advanceFridgeTutorialLesson(23621);
            if (CreatureType.field_n == 10) {
              ActiveBattleScreenState.field_c.field_h.endMatch(true, 0);
              ActiveBattleScreenState.field_c.showBattleResults(-114);
            }
          }
        }
        if (param0 >= 28) {
          return;
        }
        ClearPendingPetAttackEffect.releaseStatics(true);
    }

    final static ActiveSoundEffect playSoundEffectAtVolume(int param0, PcmSample param1, int param2) {
        RuntimeException var3 = null;
        ActiveSoundEffect stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -31855) {
            field_i = (MenuSelectionState) null;
          }
          stackIn_3_0 = RatedGameAndSuddenDeathLabels.registerSoundEffectStream(PcmSampleStream.createForPlaybackRate(param1, 100, param0), (byte) -36);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ic.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void releaseStatics(boolean param0) {
        if (param0) {
          field_i = (MenuSelectionState) null;
          field_i = null;
          return;
        }
        field_i = null;
    }

    static {
    }
}
