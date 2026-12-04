/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FirstBattleTutorialLesson extends TutorialLesson {
    static int field_l;

    final static BattleUpdate decodeMoveEvent(PacketBuffer param0, int param1) {
        RuntimeException var2 = null;
        BattleUpdate stackIn_2_0 = null;
        MoveEvent stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 290) {
            stackIn_4_0 = new MoveEvent(param0);
            return (BattleUpdate) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (BattleUpdate) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ih.F(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final void resetLessonProgress(int param0) {
        this.hideTutorialTip((byte) 112);
        int var2 = 113 % ((59 - param0) / 33);
    }

    final static void beginSessionRecovery(int param0) {
        if (param0 == DirectionalCreatureParticleBurst.field_j) {
          ProceduralTextureMetadata.openAccountLoginDialog(true);
          DirectionalCreatureParticleBurst.field_j = 11;
          QuickChatPhraseArchive.field_b = true;
          return;
        }
        if (!FullHealAnimation.canEnterReconnectFlow(37)) {
          ProceduralTextureMetadata.openAccountLoginDialog(true);
          DirectionalCreatureParticleBurst.field_j = 11;
          QuickChatPhraseArchive.field_b = true;
          return;
        }
        QuickChatPhraseArchive.field_b = true;
    }

    final void handleTutorialEvent(int param0, byte param1) {
        PacketBuffer var4 = null;
        PacketBuffer var4Lifetime1;
        PacketBuffer var4Lifetime2;
        if (34 != param0) {
          if (param0 != 29) {
            if (param1 != 73) {
              var4 = (PacketBuffer) null;
              FirstBattleTutorialLesson.decodeMoveEvent((PacketBuffer) null, 104);
              return;
            }
            return;
          }
          ShieldSpecial.advanceFridgeTutorialLesson(param1 + 23548);
          ActiveBattleScreenState.field_c.field_h.endMatch(true, 0);
          ActiveBattleScreenState.field_c.showBattleResults(-60);
          if (param1 != 73) {
            var4Lifetime2 = (PacketBuffer) null;
            FirstBattleTutorialLesson.decodeMoveEvent((PacketBuffer) null, 104);
            return;
          }
          return;
        }
        this.hideTutorialTip((byte) 112);
        if (param1 == 73) {
          return;
        }
        var4Lifetime1 = (PacketBuffer) null;
        FirstBattleTutorialLesson.decodeMoveEvent((PacketBuffer) null, 104);
    }

    FirstBattleTutorialLesson() {
        super(false, new String[]{AttackUpAllEvent.field_q, PitHazardTutorialState.field_a, QuickChatLobbyMessages.field_l}, FishRainSpecial.field_r);
        this.field_c = new int[][]{new int[]{150, 300}, new int[]{150, 300}, new int[]{150, 290}};
    }

    final static void clearOpenClientDialogs(byte param0) {
        MembershipBenefitsAssets.dismissActiveChatContextMenu(67);
        HoveringStatusVisual.clearActiveAccountRequest((byte) 48);
        HslAdjustOperator.field_n = null;
        int var1 = 62 % ((58 - param0) / 40);
        OhNoAnimation.closeQuickChatMenu(-26);
    }

    final static void checkTutorialPacketGuard(int param0) {
        if (param0 != 15366) {
          field_l = 45;
        }
    }

    final void drawTutorialHighlights(byte param0) {
        if (param0 <= 103) {
          field_l = 125;
        }
    }

    static {
    }
}
