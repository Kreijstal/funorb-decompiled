/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveAndAccountStartup {
    static RgbSprite[] field_b;
    static String field_a;

    final static void queueStartupResourceArchives(boolean param0) {
        if (null != UiWidget.field_u) {
          RichTextLayout.loadLocalizedGameText(!param0 ? true : false, UiWidget.field_u);
          UiWidget.field_u = null;
          SingleChildWidgetContainer.resetFrameTiming(-4258);
        }
        ExplosionEffect.field_N = MatchStatisticsRequest.openCachedArchiveById(1, -14245);
        GameCanvas.field_a = MatchStatisticsRequest.openCachedArchiveById(2, -14245);
        NetworkGameClient.field_u = MatchStatisticsRequest.openCachedArchiveById(3, -14245);
        PasswordValidator.field_j = MatchStatisticsRequest.openCachedArchiveById(4, -14245);
        ProgressPromptAndTextSupport.field_d = MatchStatisticsRequest.openCachedArchiveById(5, -14245);
        EditableTextField.field_U = MatchStatisticsRequest.openCachedArchiveById(12, -14245);
        StrongCacheEntry.field_C = MatchStatisticsRequest.openCachedArchiveById(6, -14245);
        GameEffectAndFrameSupport.field_b = MatchStatisticsRequest.openCachedArchiveById(7, -14245);
        AccountCreationResultPanel.field_Bb = MatchStatisticsRequest.openCachedArchiveById(8, -14245);
        PrimaryNodeDeque.field_b = MatchStatisticsRequest.openCachedArchiveById(9, -14245);
        ReflectionCheckRequest.field_n = new ArchiveLoadingProgress(50);
        ReflectionCheckRequest.field_n.addNamedArchiveGroup(param0, FieldValidationStatus.field_b, ByteArrayPoolSupport.field_a, SecondaryNodeHashTable.field_e, "basic");
        ReflectionCheckRequest.field_n.addWholeArchive((byte) -6, ExplosionEffect.field_N, EndgameTunnelEffect.field_b, NameSuggestionsPanel.field_P);
        ReflectionCheckRequest.field_n.addWholeArchive((byte) -6, GameCanvas.field_a, ArchiveLoadingStateAndAssets.field_f, DualLinkNode.field_n);
        ReflectionCheckRequest.field_n.addWholeArchive((byte) -6, NetworkGameClient.field_u, ArchiveLoadingStateAndAssets.field_f, DualLinkNode.field_n);
        ReflectionCheckRequest.field_n.addWholeArchive((byte) -6, PasswordValidator.field_j, ArchiveLoadingStateAndAssets.field_f, DualLinkNode.field_n);
        ReflectionCheckRequest.field_n.addWholeArchive((byte) -6, ProgressPromptAndTextSupport.field_d, FieldValidationStatus.field_b, ByteArrayPoolSupport.field_a);
        ReflectionCheckRequest.field_n.addWholeArchive((byte) -6, EditableTextField.field_U, SecondaryNodeHashTable.field_a, ByteStorage.field_d);
        ReflectionCheckRequest.field_n.addWholeArchive((byte) -6, StrongCacheEntry.field_C, PrimaryNodeDeque.field_g, TrackerModule.field_x);
        ReflectionCheckRequest.field_n.addWholeArchive((byte) -6, GameEffectAndFrameSupport.field_b, TextLineMetrics.field_g, BasicMine.field_U);
        ReflectionCheckRequest.field_n.addWholeArchive((byte) -6, AccountCreationResultPanel.field_Bb, TextLineMetrics.field_g, BasicMine.field_U);
        ReflectionCheckRequest.field_n.addWholeArchive((byte) -6, PrimaryNodeDeque.field_b, ClusterMine.field_cb, ResizableModalDialog.field_bb);
    }

    final static AccountTextValue getAccountNameRequestValue(byte param0) {
        int var1 = 106 % ((-44 - param0) / 58);
        return new AccountTextValue(AccountNameAndFrameSupport.getAccountNameText(1), CheckboxWidget.isEmailAvailabilityCheckPending((byte) -69));
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 6) {
          return;
        }
        field_b = null;
    }

    final static void openLoginDialog(byte param0, boolean param1) {
        if (param0 >= -98) {
          field_a = (String) null;
          GrowableIntArray.showLoginDialog(-78, param1, false);
          return;
        }
        GrowableIntArray.showLoginDialog(-78, param1, false);
    }

    static {
        field_a = "Retry";
    }
}
