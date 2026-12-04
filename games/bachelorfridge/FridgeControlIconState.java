/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeControlIconState {
    static IndexedSprite field_a;

    public static void clearOverlaySprite(int param0) {
        field_a = null;
        if (param0 != 2) {
          FridgeControlIconState.resetPointerInteraction(false, (byte) 68);
        }
    }

    final static void resetPointerInteraction(boolean param0, byte param1) {
        FirstBattleTutorialLesson.field_l = 0;
        DreamsAnimation.field_A = LoginPanel.field_E;
        ArenaTheme.field_f = 0;
        InvincibleEvent.field_s = 0;
        if (param1 < -41) {
          ClearPendingPetAttackEffect.field_i = new MenuSelectionState(2);
          ClearPendingPetAttackEffect.field_i.initializeMenuSelection(param0, 91, EquipmentRequirementAndFriendIndexState.findMembershipButtonAt(PointerYAndBoardTileState.field_m, CreatureProfileDialog.field_p, false), -1);
          return;
        }
        field_a = (IndexedSprite) null;
        ClearPendingPetAttackEffect.field_i = new MenuSelectionState(2);
        ClearPendingPetAttackEffect.field_i.initializeMenuSelection(param0, 91, EquipmentRequirementAndFriendIndexState.findMembershipButtonAt(PointerYAndBoardTileState.field_m, CreatureProfileDialog.field_p, false), -1);
    }

    static {
    }
}
