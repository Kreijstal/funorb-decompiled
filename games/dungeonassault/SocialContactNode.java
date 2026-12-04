/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SocialContactNode extends WidgetTreeNode {
    static SpriteAnimation field_Lb;
    String field_Nb;
    static String field_Mb;
    String field_Hb;
    static RgbSprite field_Kb;
    static PackedBitSet field_Jb;
    int field_Ib;
    static String[] field_Gb;

    final static void drawTutorialMessagePage(int param0, TutorialMessagePage param1, int param2, int param3) {
        int var7 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        String[] var5 = null;
        String[] var6 = null;
        String var8 = null;
        int var9 = 0;
        var9 = DungeonAssault.field_K;
        try {
          if (param1 == null) {
            return;
          }
          var4_int = param2;
          if (null != param1.field_b) {
            IntrusiveNode.field_c.drawParagraph(param1.field_b, param3 + 3, var4_int, 194, 0, 0, -1, 1, 0, IntrusiveNode.field_c.field_H);
            var4_int = var4_int + param1.field_g;
            var4_int += 7;
            SoftwareRasterizer.drawHorizontalLine(param3, var4_int, 200, 0);
            var4_int += 5;
          }
          var5 = DialControlRenderer.wrapTextToWidthLimits(param1.field_f, new int[]{194}, -65, ChatMessage.field_b);
          var4_int = var4_int + (param0 + ChatMessage.field_b.field_H);
          var6 = var5;
          for (var7 = 0; var7 < var6.length; var7++) {
            var8 = var6[var7];
            ChatMessage.field_b.drawString(var8, param3 + 3, var4_int, 0, -1);
            var4_int = var4_int + ChatMessage.field_b.field_H;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("bo.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    SocialContactNode() {
        super(0L, (WidgetTreeNode) null);
    }

    final static void initializeStartupResourceArchives(int param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (PacketBuffer.field_k != null) {
          PacketBuffer.loadGameInterfaceText(PacketBuffer.field_k, false);
          PacketBuffer.field_k = null;
          QuickChatPhraseDefinition.resetFrameTimingHistory(0);
          SecondaryNodeDequeIterator.field_i = MidiNoteMask.openStandardResourceArchive(3, (byte) 34);
          DungeonMusicAndMenuResources.field_e = MidiNoteMask.openStandardResourceArchive(4, (byte) 34);
          RaiderSelectionWidget.field_Z = RenownRankingsScreen.openGameResourceArchive(true, 9, false, false, true);
          DungeonWidgetContainer.field_A = MidiNoteMask.openStandardResourceArchive(10, (byte) 34);
          ImageProducerRasterBuffer.field_p = RenownRankingsScreen.openGameResourceArchive(true, 11, false, false, true);
          SpriteDecodeBufferCleanup.field_a = RenownRankingsScreen.openGameResourceArchive(true, 12, false, false, true);
          GuestPlayConfirmationForm.field_W = MidiNoteMask.openStandardResourceArchive(13, (byte) 34);
          DualLinkNode.field_r = MidiNoteMask.openStandardResourceArchive(14, (byte) 34);
          AsyncUrlDownload.field_k = MidiNoteMask.openStandardResourceArchive(15, (byte) 34);
          ArchiveLoadStep.field_t = MidiNoteMask.openStandardResourceArchive(16, (byte) 34);
          MatchingFieldValidator.field_s = new ArchiveLoadQueue(75);
          var1 = -17 / ((3 - param0) / 44);
          MatchingFieldValidator.field_s.queueNamedArchiveGroup(AnimatedTooltipDisplay.field_w, "basic", SpriteFrameSkin.field_c, StripedProgressWidget.field_I, -108);
          MatchingFieldValidator.field_s.queueNamedArchiveGroup(AnimatedTooltipDisplay.field_w, "lobby", SpriteFrameSkin.field_c, StripedProgressWidget.field_I, -110);
          MatchingFieldValidator.field_s.queueNamedArchiveGroup(AnimatedTooltipDisplay.field_w, "lobby", SpriteFrameSkin.field_c, DungeonRoomDefinitions.field_c, -83);
          MatchingFieldValidator.field_s.queueWholeArchive(SpriteFrameSkin.field_c, 237, AnimatedTooltipDisplay.field_w, RaiderSelectionWidget.field_Z);
          MatchingFieldValidator.field_s.queueWholeArchive(SpriteFrameSkin.field_c, 237, AnimatedTooltipDisplay.field_w, SpriteDecodeBufferCleanup.field_a);
          MatchingFieldValidator.field_s.queueWholeArchive(StripedProgressWidget.field_L, 237, ChatMessageBuffer.field_b, ImageProducerRasterBuffer.field_p);
          MatchingFieldValidator.field_s.queueNamedArchiveGroup(ClientSoundAndTextSupport.field_c, "roman20", ModalDialog.field_L, StripedProgressWidget.field_I, -109);
          MatchingFieldValidator.field_s.queueNamedArchiveGroup(ClientSoundAndTextSupport.field_c, "roman20", ModalDialog.field_L, DungeonRoomDefinitions.field_c, -101);
          MatchingFieldValidator.field_s.queueNamedArchiveGroup(ClientSoundAndTextSupport.field_c, "roman12", ModalDialog.field_L, StripedProgressWidget.field_I, -93);
          MatchingFieldValidator.field_s.queueNamedArchiveGroup(ClientSoundAndTextSupport.field_c, "roman12", ModalDialog.field_L, DungeonRoomDefinitions.field_c, -128);
          MatchingFieldValidator.field_s.queueWholeArchive(ModalDialog.field_L, 237, ClientSoundAndTextSupport.field_c, DungeonWidgetContainer.field_A);
          MatchingFieldValidator.field_s.queueWholeArchive(LoginDialogState.field_h, 237, StableScreenAssets.field_k, GuestPlayConfirmationForm.field_W);
          MatchingFieldValidator.field_s.queueWholeArchive(LoginDialogState.field_h, 237, StableScreenAssets.field_k, DualLinkNode.field_r);
          MatchingFieldValidator.field_s.queueWholeArchive(SecondaryNodeDequeIterator.field_f, 237, LabeledWidgetContainer.field_P, AsyncUrlDownload.field_k);
          MatchingFieldValidator.field_s.queueWholeArchive(SecondaryNodeDequeIterator.field_f, 237, LabeledWidgetContainer.field_P, ArchiveLoadStep.field_t);
          MatchingFieldValidator.field_s.queueWholeArchive(NanoFrameTimer.field_m, 237, ProgressLookupRequest.field_m, SecondaryNodeDequeIterator.field_i);
          MatchingFieldValidator.field_s.queueWholeArchive(NanoFrameTimer.field_m, 237, ProgressLookupRequest.field_m, DungeonMusicAndMenuResources.field_e);
          return;
        }
        SecondaryNodeDequeIterator.field_i = MidiNoteMask.openStandardResourceArchive(3, (byte) 34);
        DungeonMusicAndMenuResources.field_e = MidiNoteMask.openStandardResourceArchive(4, (byte) 34);
        RaiderSelectionWidget.field_Z = RenownRankingsScreen.openGameResourceArchive(true, 9, false, false, true);
        DungeonWidgetContainer.field_A = MidiNoteMask.openStandardResourceArchive(10, (byte) 34);
        ImageProducerRasterBuffer.field_p = RenownRankingsScreen.openGameResourceArchive(true, 11, false, false, true);
        SpriteDecodeBufferCleanup.field_a = RenownRankingsScreen.openGameResourceArchive(true, 12, false, false, true);
        GuestPlayConfirmationForm.field_W = MidiNoteMask.openStandardResourceArchive(13, (byte) 34);
        DualLinkNode.field_r = MidiNoteMask.openStandardResourceArchive(14, (byte) 34);
        AsyncUrlDownload.field_k = MidiNoteMask.openStandardResourceArchive(15, (byte) 34);
        ArchiveLoadStep.field_t = MidiNoteMask.openStandardResourceArchive(16, (byte) 34);
        MatchingFieldValidator.field_s = new ArchiveLoadQueue(75);
        var1Lifetime1 = -17 / ((3 - param0) / 44);
        MatchingFieldValidator.field_s.queueNamedArchiveGroup(AnimatedTooltipDisplay.field_w, "basic", SpriteFrameSkin.field_c, StripedProgressWidget.field_I, -108);
        MatchingFieldValidator.field_s.queueNamedArchiveGroup(AnimatedTooltipDisplay.field_w, "lobby", SpriteFrameSkin.field_c, StripedProgressWidget.field_I, -110);
        MatchingFieldValidator.field_s.queueNamedArchiveGroup(AnimatedTooltipDisplay.field_w, "lobby", SpriteFrameSkin.field_c, DungeonRoomDefinitions.field_c, -83);
        MatchingFieldValidator.field_s.queueWholeArchive(SpriteFrameSkin.field_c, 237, AnimatedTooltipDisplay.field_w, RaiderSelectionWidget.field_Z);
        MatchingFieldValidator.field_s.queueWholeArchive(SpriteFrameSkin.field_c, 237, AnimatedTooltipDisplay.field_w, SpriteDecodeBufferCleanup.field_a);
        MatchingFieldValidator.field_s.queueWholeArchive(StripedProgressWidget.field_L, 237, ChatMessageBuffer.field_b, ImageProducerRasterBuffer.field_p);
        MatchingFieldValidator.field_s.queueNamedArchiveGroup(ClientSoundAndTextSupport.field_c, "roman20", ModalDialog.field_L, StripedProgressWidget.field_I, -109);
        MatchingFieldValidator.field_s.queueNamedArchiveGroup(ClientSoundAndTextSupport.field_c, "roman20", ModalDialog.field_L, DungeonRoomDefinitions.field_c, -101);
        MatchingFieldValidator.field_s.queueNamedArchiveGroup(ClientSoundAndTextSupport.field_c, "roman12", ModalDialog.field_L, StripedProgressWidget.field_I, -93);
        MatchingFieldValidator.field_s.queueNamedArchiveGroup(ClientSoundAndTextSupport.field_c, "roman12", ModalDialog.field_L, DungeonRoomDefinitions.field_c, -128);
        MatchingFieldValidator.field_s.queueWholeArchive(ModalDialog.field_L, 237, ClientSoundAndTextSupport.field_c, DungeonWidgetContainer.field_A);
        MatchingFieldValidator.field_s.queueWholeArchive(LoginDialogState.field_h, 237, StableScreenAssets.field_k, GuestPlayConfirmationForm.field_W);
        MatchingFieldValidator.field_s.queueWholeArchive(LoginDialogState.field_h, 237, StableScreenAssets.field_k, DualLinkNode.field_r);
        MatchingFieldValidator.field_s.queueWholeArchive(SecondaryNodeDequeIterator.field_f, 237, LabeledWidgetContainer.field_P, AsyncUrlDownload.field_k);
        MatchingFieldValidator.field_s.queueWholeArchive(SecondaryNodeDequeIterator.field_f, 237, LabeledWidgetContainer.field_P, ArchiveLoadStep.field_t);
        MatchingFieldValidator.field_s.queueWholeArchive(NanoFrameTimer.field_m, 237, ProgressLookupRequest.field_m, SecondaryNodeDequeIterator.field_i);
        MatchingFieldValidator.field_s.queueWholeArchive(NanoFrameTimer.field_m, 237, ProgressLookupRequest.field_m, DungeonMusicAndMenuResources.field_e);
    }

    public static void clearStaticReferences(byte param0) {
        field_Lb = null;
        field_Mb = null;
        field_Kb = null;
        if (param0 != -36) {
          field_Jb = (PackedBitSet) null;
          field_Gb = null;
          field_Jb = null;
          return;
        }
        field_Gb = null;
        field_Jb = null;
    }

    final static void initializeAccountMenuScreens(int param0) {
        TextFieldRenderer.defineMenuScreenActions((byte) 86, 8, QuickChatPhraseRepository.field_e);
        if (param0 != 1) {
          field_Gb = (String[]) null;
          if (FixedPointVector3.usesStandardClientDisplay(false)) {
            return;
          }
          TextFieldRenderer.defineMenuScreenActions((byte) 37, 1, NetworkGameClient.field_B);
          return;
        }
        if (!FixedPointVector3.usesStandardClientDisplay(false)) {
          TextFieldRenderer.defineMenuScreenActions((byte) 37, 1, NetworkGameClient.field_B);
          return;
        }
    }

    static {
        field_Mb = "Zealot";
        field_Gb = new String[]{"Harden Raider", "The <%0> imbues another raider with the resilience of oak, doubling their <%defence> in the next room. (Single use)"};
    }
}
