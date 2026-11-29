/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuText {
    static int field_a;
    static String field_b;

    final static void initializeMenuLabels(byte param0) {
        IntrusiveDeque.field_c[15] = LoginCredentialKind.field_d;
        IntrusiveDeque.field_c[17] = IntHashTable.field_d;
        IntrusiveDeque.field_c[2] = ConfirmedEmailAvailabilityValidator.field_r;
        IntrusiveDeque.field_c[25] = ModalDialogHost.field_J;
        IntrusiveDeque.field_c[9] = ButtonWidget.field_H;
        IntrusiveDeque.field_c[5] = ChatMessageRecord.field_j;
        IntrusiveDeque.field_c[11] = LoginCredentialKind.field_d;
        IntrusiveDeque.field_c[18] = IntHashTable.field_d;
        IntrusiveDeque.field_c[1] = SliderWidgetRenderer.field_h;
        IntrusiveDeque.field_c[20] = WidgetThemeAndTooltipStyle.field_i;
        IntrusiveDeque.field_c[12] = null;
        IntrusiveDeque.field_c[8] = ButtonWidget.field_H;
        IntrusiveDeque.field_c[26] = LeaderboardPlayerName.field_a;
        IntrusiveDeque.field_c[22] = AccountNameAvailabilityValidator.field_n;
        IntrusiveDeque.field_c[7] = ButtonWidget.field_H;
        IntrusiveDeque.field_c[6] = ButtonWidget.field_H;
        if (param0 == -46) {
          IntrusiveDeque.field_c[21] = AccountNameAvailabilityValidator.field_n;
          IntrusiveDeque.field_c[14] = LoginCredentialKind.field_d;
          IntrusiveDeque.field_c[13] = ValidationStatusIcon.field_K;
          IntrusiveDeque.field_c[4] = DraggableWidgetContainer.field_R;
          IntrusiveDeque.field_c[19] = IntrusiveNode.field_a;
          IntrusiveDeque.field_c[3] = AccountNameValidationFactory.field_b;
          IntrusiveDeque.field_c[27] = ProxyAuthenticationRequiredException.field_a;
          IntrusiveDeque.field_c[10] = LoginCredentialKind.field_d;
          IntrusiveDeque.field_c[0] = SliderWidgetRenderer.field_h;
          IntrusiveDeque.field_c[24] = AccountCreationResultPanel.field_qb;
          IntrusiveDeque.field_c[23] = RotatedTrackSpriteFrames.field_f;
          IntrusiveDeque.field_c[16] = EmailValidationResult.field_c;
          NodeHashTable.field_i = PlayerNameAndScoreState.field_e;
          GzipDecompressor.field_a = IsaacRandom.field_h + StrongObjectCacheEntry.field_s + ".";
          IntrusiveDeque.field_c[5] = ChatMessageRecord.field_j;
          OverlayAndLoadingStatus.field_b = LeaderboardPlayerName.field_g + StrongObjectCacheEntry.field_s + ".";
          return;
        }
        GameMenuText.initializeMenuLabels((byte) -99);
        IntrusiveDeque.field_c[21] = AccountNameAvailabilityValidator.field_n;
        IntrusiveDeque.field_c[14] = LoginCredentialKind.field_d;
        IntrusiveDeque.field_c[13] = ValidationStatusIcon.field_K;
        IntrusiveDeque.field_c[4] = DraggableWidgetContainer.field_R;
        IntrusiveDeque.field_c[19] = IntrusiveNode.field_a;
        IntrusiveDeque.field_c[3] = AccountNameValidationFactory.field_b;
        IntrusiveDeque.field_c[27] = ProxyAuthenticationRequiredException.field_a;
        IntrusiveDeque.field_c[10] = LoginCredentialKind.field_d;
        IntrusiveDeque.field_c[0] = SliderWidgetRenderer.field_h;
        IntrusiveDeque.field_c[24] = AccountCreationResultPanel.field_qb;
        IntrusiveDeque.field_c[23] = RotatedTrackSpriteFrames.field_f;
        IntrusiveDeque.field_c[16] = EmailValidationResult.field_c;
        NodeHashTable.field_i = PlayerNameAndScoreState.field_e;
        GzipDecompressor.field_a = IsaacRandom.field_h + StrongObjectCacheEntry.field_s + ".";
        IntrusiveDeque.field_c[5] = ChatMessageRecord.field_j;
        OverlayAndLoadingStatus.field_b = LeaderboardPlayerName.field_g + StrongObjectCacheEntry.field_s + ".";
    }

    public static void clearQuickChatClassReference(byte param0) {
        field_b = null;
        if (param0 <= 13) {
          GameMenuText.initializeMenuLabels((byte) 109);
        }
    }

    static {
        field_a = -1;
    }
}
