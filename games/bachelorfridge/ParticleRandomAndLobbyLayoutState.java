/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ParticleRandomAndLobbyLayoutState {
    static int field_b;
    static Random field_a;

    final static void layoutLobbyMainPanel(byte param0) {
        int var2 = 0;
        int var3 = 0;
        StopFloodEffect.field_i = SoftwareRasterizer.field_c;
        FullscreenFocusCanvas.field_b = SoftwareRasterizer.field_i;
        IncomingAnimation.layoutSlidingLobbyControls(199);
        ChangeHealthAndStatusEffect.field_j.layoutLobbyTabPanel(0, -42 + MoveInfoPanel.field_e.field_p, 0, MoveInfoPanel.field_e.field_sb, (byte) 59);
        ArenaBasicsTutorialLesson.field_m.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, SetMoveSlotCooldownEffect.field_m.field_sb, 0, 0);
        int var1 = 2 + LeaderboardRequestAndNoticeState.field_h;
        CreatureMovementDefinition.field_o.setBounds(SetMoveSlotCooldownEffect.field_m.field_p - (IntrusiveDeque.field_c ? var1 : 0), 31407, SetMoveSlotCooldownEffect.field_m.field_sb, 0, IntrusiveDeque.field_c ? var1 : 0);
        RageEvent.layoutLobbyRosterScrollPane(0);
        LobbyAcceptActionState.field_g.setBounds(40, 31407, MoveInfoPanel.field_e.field_sb, 0, -40 + MoveInfoPanel.field_e.field_p);
        BoardTile.field_f.setBounds(30, 31407, FullHealSpecial.field_r.field_sb, 0, 0);
        SocialContactListRow.field_yb.setBounds(FullHealSpecial.field_r.field_p - 72, param0 + 31413, FullHealSpecial.field_r.field_sb, 0, 30);
        MartyrDefeatAnimation.field_m.setBounds(30, 31407, 68, 5, 5);
        if (param0 == -6) {
          ShieldTileAnimation.field_i.setBounds(30, param0 + 31413, 78, 75, 5);
          ScavengerSpecial.field_q.setBounds(30, param0 ^ -31403, 48, 155, 5);
          SplitSpecial.field_p.setBounds(30, 31407, 48, 205, 5);
          var2 = IntrusiveDeque.field_c ? 250 : 200;
          ModalDialog.field_F.setBounds(30, param0 + 31413, -var2 + 363, var2 + 5, 5);
          TextLinkRegion.field_l.setBounds(30, 31407, -370 + FullHealSpecial.field_r.field_sb - 5, 370, 5);
          LobbyJoinActionState.field_n.layoutVerticalScrollPane((byte) -58, -10 + (SocialContactListRow.field_yb.field_p - 32), 5, 37, -5 + (SocialContactListRow.field_yb.field_sb - 5), TextureCubicCurve.field_j, 2);
          var3 = (FullHealSpecial.field_r.field_sb + 2) / 2;
          RatedGameButtonState.field_a.setBounds(40, 31407, -2 + var3, 0, -40 + FullHealSpecial.field_r.field_p);
          if (!IntrusiveDeque.field_c) {
            var3 = 0;
          }
          BagpipeAnimation.field_y.setBounds(40, 31407, -var3 + FullHealSpecial.field_r.field_sb, var3, FullHealSpecial.field_r.field_p - 40);
          return;
        }
    }

    public static void releaseStatics(byte param0) {
        if (param0 <= 72) {
          return;
        }
        field_a = null;
    }

    final static boolean submitChatComposerMessage(int param0, byte param1, int param2) {
        String var5 = null;
        int var3 = null != EffectBatch.field_n ? 1 : 0;
        int var4 = -114 % ((20 - param1) / 63);
        String var5Lifetime1;
        String var5Lifetime2;
        if (TileSpriteParticleAnimation.field_k == 9) {
          if (!PasswordConfirmationAndNameIndex.canOpenQuickChatOptions(MissileLaunchTileReveal.field_l, (byte) -126, ArchiveProceduralTextureProvider.field_g, BattleStatisticsColumnLabels.field_d, MartyrDefeatAnimation.field_p)) {
            if (TileSpriteParticleAnimation.field_k == 10) {
              if (var3 == 0) {
                HomingMissileEvent.resetChatComposer(116);
                return true;
              }
              return false;
            }
            if (11 != TileSpriteParticleAnimation.field_k) {
              return false;
            }
            if (!PasswordValidator.field_g) {
              return false;
            }
            if (EmailFormatValidator.field_h != 2) {
              if (EmailFormatValidator.field_h == 2) {
                if (!IntrusiveDequeCursor.allowRateLimitedChatAction(7)) {
                  return true;
                }
                var5 = (String) null;
                PetAttackSpecial.writeChatMessageRequest(ChatInputPrompt.field_vb, EmailFormatValidator.field_h, 52, (String) null, StripeOperator.field_l, param2);
                return true;
              }
              if (var3 == 0) {
                if (IntrusiveDequeCursor.allowRateLimitedChatAction(7)) {
                  var5 = (String) null;
                  PetAttackSpecial.writeChatMessageRequest(ChatInputPrompt.field_vb, EmailFormatValidator.field_h, 52, (String) null, StripeOperator.field_l, param2);
                  return true;
                }
                return true;
              }
              return false;
            }
            if (ChatVisibilityState.isAvailableChatContact(StripeOperator.field_l, PitHazardTutorialState.field_b, 83)) {
              if (EmailFormatValidator.field_h != 2 &&
                var3 != 0) {
                return false;
              }
              if (IntrusiveDequeCursor.allowRateLimitedChatAction(7)) {
                var5Lifetime2 = (String) null;
                PetAttackSpecial.writeChatMessageRequest(ChatInputPrompt.field_vb, EmailFormatValidator.field_h, 52, (String) null, StripeOperator.field_l, param2);
                return true;
              }
              return true;
            }
            return false;
          }
          if (BattleStatisticsColumnLabels.field_d != 2) {
            if (var3 == 0) {
              return NoEffectSpecialEvent.openQuickChatOptions(MartyrDefeatAnimation.field_p, ArchiveProceduralTextureProvider.field_g, BattleStatisticsColumnLabels.field_d, false, MissileLaunchTileReveal.field_l);
            }
            return false;
          }
          return NoEffectSpecialEvent.openQuickChatOptions(MartyrDefeatAnimation.field_p, ArchiveProceduralTextureProvider.field_g, BattleStatisticsColumnLabels.field_d, false, MissileLaunchTileReveal.field_l);
        }
        if (TileSpriteParticleAnimation.field_k == 10) {
          if (var3 != 0) {
            return false;
          }
          HomingMissileEvent.resetChatComposer(116);
          return true;
        }
        if (11 == TileSpriteParticleAnimation.field_k &&
          PasswordValidator.field_g) {
          if (EmailFormatValidator.field_h == 2 &&
            !ChatVisibilityState.isAvailableChatContact(StripeOperator.field_l, PitHazardTutorialState.field_b, 83)) {
            return false;
          }
          if (EmailFormatValidator.field_h != 2 &&
            var3 != 0) {
            return false;
          }
          if (IntrusiveDequeCursor.allowRateLimitedChatAction(7)) {
            var5Lifetime1 = (String) null;
            PetAttackSpecial.writeChatMessageRequest(ChatInputPrompt.field_vb, EmailFormatValidator.field_h, 52, (String) null, StripeOperator.field_l, param2);
            return true;
          }
          return true;
        }
        return false;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = 1;
        field_a = new Random();
    }
}
