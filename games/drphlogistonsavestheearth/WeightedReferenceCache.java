/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedReferenceCache {
    private SecondaryNodeDeque field_b;
    static int field_h;
    private int field_g;
    static boolean field_d;
    static String[] field_i;
    static int[] field_f;
    private IterableNodeHashTable field_e;
    static ProgressMessageDialog field_a;
    private int field_c;
    static String field_j;

    public static void clearCacheAndDialogStatics(byte param0) {
        field_f = null;
        field_j = null;
        field_a = null;
        if (param0 >= -51) {
          WeightedReferenceCache.collectGameSpriteFrameSets(false);
          field_i = null;
          return;
        }
        field_i = null;
    }

    private final void unlinkCacheEntryAndRestoreWeight(int param0, WeightedCacheEntry param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -1) {
            field_h = -6;
          }
          if (param1 == null) {
            return;
          }
          param1.unlink(-16175);
          param1.unlinkSecondary(64);
          this.field_c = this.field_c + param1.field_w;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("ol.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final void putUnitWeight(Object param0, long param1, int param2) {
        try {
          this.putWeightedEntry(param1, 1, (byte) -94, param0);
          if (param2 <= 98) {
            Object var6 = (Object) null;
            this.putWeightedEntry(-70L, 90, (byte) 66, (Object) null);
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ol.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void collectGameSpriteFrameSets(boolean param0) {
        int var2 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        GuestPlayConfirmationForm.field_Q = new IndexedSprite[][]{TitleScreenResources.field_a, PowerUpPickup.field_u, LabeledWidgetContainer.field_S, ImageProducerRasterBuffer.field_n, StartupProgressPainter.field_c, NetworkArchiveRequest.field_Q, PacketBuffer.field_i, NameSuggestionsPanel.field_M, StartupProgressState.field_b, RasterHighlightSupport.field_b, FullscreenStatusDialog.field_lb, PasswordValidator.field_s, AccountNameEncoding.field_a, MenuArtworkSupport.field_a, CheckboxWidget.field_I, BoundedRandomAccessFile.field_c, ArchiveProvider.field_a, LoginMethod.field_c, GuestPlayConfirmationForm.field_R, MaskedTextFieldPainter.field_y, WeightedCacheEntry.field_u, PcmResampler.field_b, AgeValidator.field_q, DequeWidgetContainer.field_z, MarkerSliderWidget.field_Q, GameMenuPage.field_d, AccountLoginSupport.field_c, MusicPatchEnvelope.field_h, StandardContentDialog.field_vb, NanoFrameTimer.field_j, SectorCacheStore.field_f, EmailAvailabilityQuery.field_b, IndexedSpriteFrameLoader.field_d, LoginPacketMethod.field_b, GameResourceArchive.field_e, ClientDisplaySupport.field_e, HyperlinkPainter.field_b, ResourceLoadingStep.field_j, HighscoreSubmissionRequest.field_t, ArchiveProvider.field_f, PcmResampler.field_f, WhirlpoolHasher.field_d, AccountAndArchiveServices.field_c, MouseWheelInput.field_g, DropTargetWidgetContainer.field_H, LoginCredentials.field_a, IndexedSpriteLoader.field_b, MouseWheelInput.field_a, DequeWidgetContainer.field_B[0], DequeWidgetContainer.field_B[1], DequeWidgetContainer.field_B[2], GameProgressUpdate.field_n[0], GameProgressUpdate.field_n[1], GameProgressUpdate.field_n[2], FrameTimer.field_a, DelimiterTextSupport.field_a, TitleScreenResources.field_c[0], TitleScreenResources.field_c[1], TitleScreenResources.field_c[2], Base37TextSupport.field_e[0], Base37TextSupport.field_e[1], ResizableModalDialog.field_bb, TooltipAndWidgetTheme.field_m, HighscoreDisplayName.field_f, GameLoginPacketSupport.field_b, AccountLoginSupport.field_a, WeightedCacheEntry.field_u, NetworkArchiveRequest.field_L, ResizableModalDialog.field_Y, DequeWidgetContainer.field_z, MarkerSliderWidget.field_Q, SoundCache.field_g, AccountLoginSupport.field_c, MusicPatchEnvelope.field_h, StandardContentDialog.field_vb, TextFieldValidator.field_k, IndexedSpriteFrameLoader.field_e};
        ClientOverlayState.field_c = new IndexedSprite[][]{TitleScreenResources.field_a, PowerUpPickup.field_u, LabeledWidgetContainer.field_S, ImageProducerRasterBuffer.field_n, StartupProgressPainter.field_c, NetworkArchiveRequest.field_Q, PacketBuffer.field_i, NameSuggestionsPanel.field_M, StartupProgressState.field_b, RasterHighlightSupport.field_b, FullscreenStatusDialog.field_lb, PasswordValidator.field_s, ImageProducerRasterBuffer.field_k, LevelSession.field_db, LevelDefinition.field_e, BoundedRandomAccessFile.field_c, ArchiveProvider.field_a, LoginMethod.field_c, GuestPlayConfirmationForm.field_R, ArchiveSourceManager.field_f, DisplayNameSelectionPanel.field_L, LevelDefinition.field_f, ValidatedTextField.field_U, LevelActor.field_v, UiWidget.field_h, PunctuationKeyMappings.field_a, AsyncUrlDownload.field_e, NameSuggestionsPanel.field_Q, GouraudRasterizer.field_e, MatchingFieldValidator.field_s, AccountFormSupport.field_c, EmailAvailabilityQuery.field_b, IndexedSpriteFrameLoader.field_d, LoginPacketMethod.field_b, GameResourceArchive.field_e, ClientDisplaySupport.field_e, DeferredGamePacket.field_m, ResourceLoadingStep.field_j, HighscoreSubmissionRequest.field_t, ArchiveProvider.field_f, PcmResampler.field_f, WhirlpoolHasher.field_d, AccountAndArchiveServices.field_c, MouseWheelInput.field_g, DropTargetWidgetContainer.field_H, LoginPanel.field_O, IndexedSpriteLoader.field_b, BeveledTextFieldPainter.field_w, DequeWidgetContainer.field_B[0], DequeWidgetContainer.field_B[1], DequeWidgetContainer.field_B[2], GameProgressUpdate.field_n[0], GameProgressUpdate.field_n[1], GameProgressUpdate.field_n[2], ProgressQuery.field_l, IsaacRandom.field_d, WidgetStyle.field_M[0], WidgetStyle.field_M[1], WidgetStyle.field_M[2], CommonInterfaceResources.field_b[0], CommonInterfaceResources.field_b[1], ResizableModalDialog.field_bb, TooltipAndWidgetTheme.field_m, HighscoreDisplayName.field_f, GameLoginPacketSupport.field_b, ImageProducerRasterBuffer.field_m, StartupProgressState.field_c, DisplayNameValidation.field_c, RasterStateSnapshot.field_l, ClientLookupTables.field_g, LevelArchiveSupport.field_g, LoginCredentials.field_c, QuickChatPhrase.field_y, NanoFrameTimer.field_d, RasterStateSnapshot.field_t, ActCompletionArtwork.field_c, UsernameLoginCredentials.field_m};
        ClientConnectionPhase.field_h = new int[]{0, -1, 2, 3, 4, 5, -1, -1, -1, -1, -1, 10, 11, 12, 13, 18, 15, 16, 17, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 11, -1, 18, 2, 26, -1, 15, 2, 28, 28, -1, 2, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 11, 13, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        if (param0) {
          field_j = (String) null;
          ResourceArchive.field_g = new IndexedSprite[][]{TitleScreenResources.field_a, PowerUpPickup.field_u, LabeledWidgetContainer.field_S, ImageProducerRasterBuffer.field_n, StartupProgressPainter.field_c, NetworkArchiveRequest.field_Q, PacketBuffer.field_i, NameSuggestionsPanel.field_M, StartupProgressState.field_b, RasterHighlightSupport.field_b, FullscreenStatusDialog.field_lb, PasswordValidator.field_s, AccountNameEncoding.field_a, MenuArtworkSupport.field_a, CheckboxWidget.field_I, BoundedRandomAccessFile.field_c, ArchiveProvider.field_a, LoginMethod.field_c, GuestPlayConfirmationForm.field_R, DequeCursor.field_f, LoginMethod.field_d, KeyboardListenerRemoval.field_b, IntHashTable.field_e, MaskedTextFieldPainter.field_z, AccountCreationResultPanel.field_Cb, ValidationStatusIcon.field_L, GrowableIntArray.field_c, ByteArrayPoolSupport.field_a, StrongCacheEntry.field_A, NodeHashTableIterator.field_i, NodeHashTableIterator.field_h, EmailAvailabilityQuery.field_b, IndexedSpriteFrameLoader.field_d, LoginPacketMethod.field_b, GameResourceArchive.field_e, ClientDisplaySupport.field_e, AccountRequestState.field_a, ResourceLoadingStep.field_j, HighscoreSubmissionRequest.field_t, ArchiveProvider.field_f, PcmResampler.field_f, WhirlpoolHasher.field_d, AccountAndArchiveServices.field_c, MouseWheelInput.field_g, SingleChildWidgetContainer.field_G, LoginCredentials.field_a, IndexedSpriteLoader.field_b, MouseWheelInput.field_a, DequeWidgetContainer.field_B[0], DequeWidgetContainer.field_B[1], DequeWidgetContainer.field_B[2], GameProgressUpdate.field_n[0], GameProgressUpdate.field_n[1], GameProgressUpdate.field_n[2], FrameTimer.field_a, DelimiterTextSupport.field_a, TitleScreenResources.field_c[0], TitleScreenResources.field_c[1], TitleScreenResources.field_c[2], Base37TextSupport.field_e[0], Base37TextSupport.field_e[1], IntHashTable.field_g, ValidatedTextField.field_W, ClientSocketSupport.field_f, ParticleTrail.field_k, IntrusiveNode.field_d, PendingReflectionCheck.field_q, ResizableModalDialog.field_V, QuickChatPhraseRepository.field_g, ArchiveSourceManager.field_k, GameClientShell.field_x, OutgoingClientTraffic.field_a, AccountServiceResult.field_c, ParticleTrail.field_d, DrPhlogistonSavesTheEarth.field_G, RichTextWidget.field_S, MatchingFieldValidator.field_p};
          return;
        }
        ResourceArchive.field_g = new IndexedSprite[][]{TitleScreenResources.field_a, PowerUpPickup.field_u, LabeledWidgetContainer.field_S, ImageProducerRasterBuffer.field_n, StartupProgressPainter.field_c, NetworkArchiveRequest.field_Q, PacketBuffer.field_i, NameSuggestionsPanel.field_M, StartupProgressState.field_b, RasterHighlightSupport.field_b, FullscreenStatusDialog.field_lb, PasswordValidator.field_s, AccountNameEncoding.field_a, MenuArtworkSupport.field_a, CheckboxWidget.field_I, BoundedRandomAccessFile.field_c, ArchiveProvider.field_a, LoginMethod.field_c, GuestPlayConfirmationForm.field_R, DequeCursor.field_f, LoginMethod.field_d, KeyboardListenerRemoval.field_b, IntHashTable.field_e, MaskedTextFieldPainter.field_z, AccountCreationResultPanel.field_Cb, ValidationStatusIcon.field_L, GrowableIntArray.field_c, ByteArrayPoolSupport.field_a, StrongCacheEntry.field_A, NodeHashTableIterator.field_i, NodeHashTableIterator.field_h, EmailAvailabilityQuery.field_b, IndexedSpriteFrameLoader.field_d, LoginPacketMethod.field_b, GameResourceArchive.field_e, ClientDisplaySupport.field_e, AccountRequestState.field_a, ResourceLoadingStep.field_j, HighscoreSubmissionRequest.field_t, ArchiveProvider.field_f, PcmResampler.field_f, WhirlpoolHasher.field_d, AccountAndArchiveServices.field_c, MouseWheelInput.field_g, SingleChildWidgetContainer.field_G, LoginCredentials.field_a, IndexedSpriteLoader.field_b, MouseWheelInput.field_a, DequeWidgetContainer.field_B[0], DequeWidgetContainer.field_B[1], DequeWidgetContainer.field_B[2], GameProgressUpdate.field_n[0], GameProgressUpdate.field_n[1], GameProgressUpdate.field_n[2], FrameTimer.field_a, DelimiterTextSupport.field_a, TitleScreenResources.field_c[0], TitleScreenResources.field_c[1], TitleScreenResources.field_c[2], Base37TextSupport.field_e[0], Base37TextSupport.field_e[1], IntHashTable.field_g, ValidatedTextField.field_W, ClientSocketSupport.field_f, ParticleTrail.field_k, IntrusiveNode.field_d, PendingReflectionCheck.field_q, ResizableModalDialog.field_V, QuickChatPhraseRepository.field_g, ArchiveSourceManager.field_k, GameClientShell.field_x, OutgoingClientTraffic.field_a, AccountServiceResult.field_c, ParticleTrail.field_d, DrPhlogistonSavesTheEarth.field_G, RichTextWidget.field_S, MatchingFieldValidator.field_p};
    }

    final Object getAndTouchEntry(boolean param0, long param1) {
        StrongCacheEntry var6 = null;
        WeightedCacheEntry var7 = (WeightedCacheEntry) (this.field_e.get(param1, -1));
        if (var7 == null) {
          return null;
        }
        Object var5 = var7.getReferent((byte) 77);
        if (var5 == null) {
          var7.unlink(-16175);
          var7.unlinkSecondary(64);
          this.field_c = this.field_c + var7.field_w;
          return null;
        }
        if (param0) {
          if (!var7.isSoftReference((byte) 28)) {
            this.field_b.addLast(var7, (byte) -100);
            var7.secondaryKey = 0L;
          } else {
            var6 = new StrongCacheEntry(var5, var7.field_w);
            this.field_e.put(var7.key, var6, 46);
            this.field_b.addLast(var6, (byte) -76);
            ((WeightedCacheEntry) ((Object) var6)).secondaryKey = 0L;
            var7.unlink(-16175);
            var7.unlinkSecondary(64);
          }
          return var5;
        }
        return (Object) null;
    }

    private final void putWeightedEntry(long param0, int param1, byte param2, Object param3) {
        WeightedCacheEntry var6 = null;
        StrongCacheEntry var6_ref = null;
        int var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param1 > this.field_g) {
            throw new IllegalStateException();
          }
          this.removeEntryByKey(-1, param0);
          if (param2 > -35) {
            WeightedReferenceCache.clearCacheAndDialogStatics((byte) 110);
          }
          this.field_c = this.field_c - param1;
          while (0 > this.field_c) {
            var6 = (WeightedCacheEntry) (this.field_b.removeFirst(false));
            this.unlinkCacheEntryAndRestoreWeight(-1, var6);
          }
          var6_ref = new StrongCacheEntry(param3, param1);
          this.field_e.put(param0, var6_ref, 39);
          this.field_b.addLast(var6_ref, (byte) -40);
          ((WeightedCacheEntry) ((Object) var6_ref)).secondaryKey = 0L;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ol.C(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final void removeEntryByKey(int param0, long param1) {
        WeightedCacheEntry var4 = (WeightedCacheEntry) (this.field_e.get(param1, param0));
        this.unlinkCacheEntryAndRestoreWeight(param0 ^ 0, var4);
    }

    private WeightedReferenceCache() throws Throwable {
        throw new Error();
    }

    static {
        field_d = false;
        field_i = new String[]{"Use the arrow keys to move", "Use the 'SPACE' key to fire", "Use 'SHIFT' key or the 'Z', 'X', 'C' keys to switch weapons", "Hold the 'CTRL' key to charge the Verne Cannon", "Release the 'CTRL' key to fire the Verne Cannon", "The bombs won't work in space but, fortunately, I have finished installing rockets! You can select them with the 'SHIFT' or 'V' key."};
    }
}
