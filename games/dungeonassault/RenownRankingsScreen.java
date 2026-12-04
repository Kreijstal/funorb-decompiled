/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RenownRankingsScreen extends DungeonAssaultScreen {
    private FlickeringFlameEffect field_w;
    private RgbSprite field_u;
    static IntrusiveDeque field_s;
    private FlickeringFlameEffect field_r;
    static String field_x;
    private RgbSprite field_v;
    static String field_t;

    final void renderScreen(boolean param0) {
        int var2 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        DungeonWidget var7;
        DungeonWidget var8;
        int var3Lifetime1;
        var5 = DungeonAssault.field_K;
        super.renderScreen(param0);
        this.field_e.drawOpaque(0, 0);
        SoftwareRasterizer.setClip(41, 48, 599, 416);
        for (var2 = 41; var2 < 599; var2 = var2 + LogoMeshDecoder.field_c.field_E) {
          LogoMeshDecoder.field_c.drawOpaque(var2, 48);
        }
        SoftwareRasterizer.resetClip();
        this.drawRenownRankingsTable(117, 122);
        this.drawRankingsColumnHeaders(20, 84, 117);
        var8 = (DungeonWidget) (this.field_p.beginBackward(-24172));
        while (var8 != null) {
          var8.drawWidgetBackgroundAtOrigin(126);
          var8 = (DungeonWidget) (this.field_p.nextBackward(4));
        }
        ReflectionCheckRequest.field_m.draw(24, 383);
        ReflectionCheckRequest.field_m.drawFlippedHorizontal(560, 383);
        if (null != this.field_b) {
          this.field_b.renderDialogBackgroundBuffer((byte) -126);
        }
        RenownRankingsScreen.applyScreenLighting();
        this.field_r.advanceTorchFlame();
        this.field_w.advanceTorchFlame();
        var7 = (DungeonWidget) (this.field_p.beginBackward(-24172));
        while (var7 != null) {
          var7.drawWidgetAtHorizontalOffset(0);
          var7 = (DungeonWidget) (this.field_p.nextBackward(4));
        }
        if (CheckboxWidget.field_N >= 0 &&
          DeferredGamePacket.field_o > CheckboxWidget.field_N) {
          var3 = -RaidTargetSelectionState.field_a + CheckboxWidget.field_N;
          if (var3 >= 0 &&
            var3 < 10) {
            var4 = 121 + var3 * 24;
            this.drawHoveredRankingRow(432, CheckboxWidget.field_N, var4, WidgetTransitionPhase.field_d[var3]);
          }
        }
        this.drawRaidTargetRiskSummary(1);
        RaiderRecruitmentScreen.field_x.drawCentered(320, 25, 1699);
        if (null != this.field_b) {
          var6 = 0;
          var3Lifetime1 = var6;
          while (SoftwareRasterizer.field_b.length > var6) {
            SoftwareRasterizer.field_b[var6] = ChatMessageBuffer.bitwiseAnd(SoftwareRasterizer.field_b[var6], -50529028) >>> 2;
            var6++;
          }
          this.field_b.drawDialog(111);
        }
        if (ByteArrayPoolSupport.field_g) {
          EmailValidationError.drawTutorialOverlay(0);
        }
        InsetIconLabelRenderer.drawHoveredTooltipOverlay((byte) 125);
    }

    final void updateScreen(boolean param0) {
        int var4;
        int stackIn_24_0 = 0;
        int var2;
        FindDragonDialog var5;
        DungeonConfirmationDialog var6;
        var4 = DungeonAssault.field_K;
        super.updateScreen(param0);
        if (AccountNameAvailabilityValidator.field_s) {
          return;
        }
        if (!param0) {
          return;
        }
        while (ProxySocketConnector.pollKeyboardEvent((byte) 47)) {
          if (ProgressUpdateRequest.field_t == 13) {
            DungeonImageButton.switchDungeonScreen(RaidPresentationResources.field_Hb, 0, RaidPresentationResources.field_Hb, false);
            continue;
          }
          super.handleScreenKeyPress();
        }
        if (ByteArrayPoolSupport.field_g) {
          ArchiveLoadStep.updateTutorialPanelPositionAndButtons(0);
        }
        if (this.field_b != null &&
          this.field_b.field_d) {
          var2 = 0;
          if (!(this.field_b instanceof FindDragonDialog)) {
            if (this.field_b instanceof DungeonConfirmationDialog) {
              var6 = (DungeonConfirmationDialog) (this.field_b);
              stackIn_24_0 = (!var6.field_r) ? 0 : 1;
              var2 = stackIn_24_0;
            } else {
              if (!(this.field_b instanceof RaidPartySelectionDialog)) {
              }
            }
          } else {
            var5 = (FindDragonDialog) (this.field_b);
            if (var5.field_u != null) {
              AccountNameResponses.requestDragonSearch(var5.field_u.toString(), -109);
            }
          }
          this.field_b.disposeDialogWidgets(-123);
          this.field_b = null;
          if (var2 != 0) {
            this.field_b = (DungeonModalDialog) ((Object) new RaidPartySelectionDialog(RaiderSelectionWidget.field_Q, RaidRankingsQueue.field_j));
          }
        }
        this.handleRankingsScreenInput(5458);
    }

    final void initializeScreen(boolean param0) {
        int var3 = DungeonAssault.field_K;
        super.initializeScreen(param0);
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_e);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 0, (byte) 64);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 40, (byte) 75);
        ArchiveRequest.drawVerticalFrameStrip(432, true, 33, 114, 48);
        ArchiveRequest.drawVerticalFrameStrip(432, true, 599, 115, 48);
        ArchiveRequest.drawVerticalFrameStrip(32, true, 164, -54, 8);
        ArchiveRequest.drawVerticalFrameStrip(32, true, 468, 107, 8);
        ByteStorage.drawHorizontalFrameStrip(41, (byte) 63, 558, 416, true);
        this.drawRankingsColumnHeaders(40, 70, 117);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        RaidPartySelectionDialog.transitionMenuMusic((byte) 121, CipherPacketBuffer.field_u);
        DeferredGamePacket.field_o = 0;
        if (WidgetTransitionPhase.field_d == null) {
          WidgetTransitionPhase.field_d = new RenownRankingEntry[10];
        }
        DropTargetWidgetContainer.field_G = false;
        if (ScrollableWidgetContainer.isOfflineMode(true)) {
          DraggableWidgetContainer.requestDefaultRaidTargetRankings((byte) 100);
        } else {
          AccountNameResponses.requestDragonSearch(CrossfadingMidiPcmStream.field_u, -113);
        }
        this.field_r = new FlickeringFlameEffect(58, 394, 80, 160, 255, 197376, 240);
        this.field_w = new FlickeringFlameEffect(580, 394, 80, 160, 255, 197376, 240);
        this.createRankingScreenControls((byte) -111);
        this.setRankingScrollOffset((byte) -124, 0);
        if (!ScrollableWidgetContainer.isOfflineMode(true)) {
          DungeonRoomDefinitions.setClientOverlayMode(23, 11);
        } else {
          DungeonRoomDefinitions.setClientOverlayMode(22, 11);
        }
        EmailLoginCredentials.advanceDungeonProfileStage(1, (byte) -49);
    }

    private final void drawHoveredRankingRow(int param0, int param1, int param2, RenownRankingEntry param3) {
        int var5_int = 0;
        if (param3 == null) {
          return;
        }
        try {
          if (null == this.field_u) {
            this.buildHoveredRankingRowArtwork(param3, param0 ^ 461);
          }
          param2 = param2 + (24 - ChatMessage.field_b.field_H >> 1);
          this.field_u.drawAdditive(StartupArchiveIndex.field_b[0], param2, 64);
          var5_int = (int)((ProceduralTextureGenerator.sampleOctaveNoise1D(RaidActionResult.field_a) + 1.0) * 128.0);
          if (param0 != 432) {
            RenownRankingEntry var6 = (RenownRankingEntry) null;
            this.drawRankingTableRow(124, (byte) 59, (RenownRankingEntry) null, 121);
          }
          if (0 > var5_int) {
            var5_int = 0;
          }
          if (var5_int > 256) {
            var5_int = 256;
          }
          this.field_v.drawAdditive(StartupArchiveIndex.field_b[0], param2, var5_int);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "bg.U(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final int hitTestVisibleRankingRow(int param0, boolean param1, int param2) {
        int var4;
        if (param0 >= StartupArchiveIndex.field_b[0] &&
          StartupArchiveIndex.field_b[4] > param0) {
          if (!param1) {
            field_x = (String) null;
          }
          var4 = (-117 + param2 - 4) / 24;
          if (0 <= var4 &&
            var4 < 10) {
            return var4;
          }
          return -1;
        }
        return -1;
    }

    private final void drawRankedPlayerNameWithIndicators(int param0, int param1, int param2, RenownRankingEntry param3, int param4, int param5) {
        int var7_int = 0;
        int var8 = 0;
        String var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = DungeonAssault.field_K;
        try {
          var7_int = this.getRankingIndicatorCount(param3, (byte) -98);
          var8 = var7_int == 0 ? 0 : 10 + var7_int * 5;
          param4 = param4 - var8;
          var9 = GameRequestBuffers.formatPlayerTitleToWidth(ChatMessage.field_b, param3.field_j, param4, param3.field_g, 115);
          var10 = ChatMessage.field_b.stringWidth(var9);
          param1 = param1 - ((var10 >> 1) + 5);
          for (var11 = 0; var11 < var7_int; var11++) {
            WidgetTransitionPhase.field_f.draw(param1, -10 + param5);
            param1 += 5;
          }
          if (param2 <= 4) {
            RenownRankingEntry var13 = (RenownRankingEntry) null;
            this.drawRenownRankingsRow(-30, -105, (RenownRankingEntry) null, 82);
          }
          param1 += 15;
          ChatMessage.field_b.drawString(var9, param1, param5, param0, -1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "bg.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    private final int getRankingIndexAtPointer(int param0, int param1, int param2) {
        int var4 = this.hitTestVisibleRankingRow(param2, true, param1);
        if (var4 == -1) {
          return -1;
        }
        if (param0 > -72) {
          field_s = (IntrusiveDeque) null;
        }
        return RaidTargetSelectionState.field_a + var4;
    }

    private final void createRankingScreenControls(byte param0) {
        this.resetScreenWidgets();
        DungeonTutorialPages.field_g = ValidationStatusWidget.createLabeledMenuButton(-ClientSocialListSupport.field_i.field_y + 164 >> 1, 8 + (32 - ClientSocialListSupport.field_i.field_v >> 1), IntrusiveNode.field_c, ClientSocialListSupport.field_i, -62, TextLayout.field_d);
        WeightedCacheEntry.field_w = ValidationStatusWidget.createLabeledMenuButton(580 - ClientSocialListSupport.field_i.field_y, (-ClientSocialListSupport.field_i.field_v + 56 >> 1) + 424, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -52, GuestPlayConfirmationForm.field_Y);
        PasswordFieldRenderer.field_y = ValidationStatusWidget.createLabeledMenuButton(60, (-ClientSocialListSupport.field_i.field_v + 56 >> 1) + 424, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -61, Raider.field_l.toUpperCase());
        WeightedCacheEntry.field_w.field_w = false;
        PasswordFieldRenderer.field_y.field_w = !ScrollableWidgetContainer.isOfflineMode(true) ? true : false;
        int var2 = DeferredGamePacket.field_o - 10;
        if (var2 < 0) {
          var2 = 0;
        }
        DungeonSelectionWidgets.field_c = new VerticalScrollbar(552, 84, 0, 295, var2, RaidTargetSelectionState.field_a);
        this.field_p.addFirst(DungeonTutorialPages.field_g, false);
        this.field_p.addFirst(WeightedCacheEntry.field_w, false);
        this.field_p.addFirst(PasswordFieldRenderer.field_y, false);
        int var3 = -125 / ((param0 - 48) / 56);
        this.field_p.addFirst(DungeonSelectionWidgets.field_c, false);
    }

    private final void drawRankingsColumnHeaders(int param0, int param1, int param2) {
        int var5 = 0;
        int var4;
        String var6;
        int var7;
        int var8;
        int var9;
        int var10;
        var10 = DungeonAssault.field_K;
        var4 = param1 + ((DungeonOverviewScreen.field_v.field_H + param0 >> 1) + 2);
        if (param2 != 117) {
          return;
        }
        for (var5 = 0; var5 < CheckboxWidget.field_J.length; var5++) {
          var6 = CheckboxWidget.field_J[var5].toUpperCase();
          var7 = StartupArchiveIndex.field_b[var5 + 1] + StartupArchiveIndex.field_b[var5] >> 1;
          var8 = DungeonOverviewScreen.field_v.stringWidth(var6);
          if (var5 == 1 ||
            3 == var5) {
            var8 -= 18;
          }
          var9 = var7 - (var8 >> 1);
          if (2 == var5) {
            var9 -= 2;
          }
          DungeonOverviewScreen.field_v.drawString(var6, var9, var4, 16629550, -1);
          if (var5 == 1) {
            QueuedBinaryServiceSubmission.field_i[0].draw(-18 + var9, -12 + var4);
          }
          if (var5 == 3) {
            QueuedBinaryServiceSubmission.field_i[1].draw(-18 + var9, -12 + var4);
          }
        }
    }

    private final void drawRankingPlayerNameAndMarkers(int param0, int param1, int param2, byte param3, int param4, RenownRankingEntry param5, int param6) {
        String var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = DungeonAssault.field_K;
        int var8_int = this.getRankingIndicatorCount(param5, (byte) -119);
        int var9 = var8_int != 0 ? 10 + 5 * var8_int : 0;
        param1 = param1 - var9;
        if (param3 < 122) {
          return;
        }
        try {
          var10 = RaiderTypeImageButton.formatColoredPlayerTitleToWidth(ChatMessage.field_b, (byte) 44, param5.field_g, param5.field_j, param2, param1);
          var11 = ChatMessage.field_b.stringWidth(var10);
          param0 = param0 - ((var11 >> 1) + 5);
          for (var12 = 0; var12 < var8_int; var12++) {
            WidgetTransitionPhase.field_f.draw(param0, -10 + param4);
            param0 += 5;
          }
          param0 += 15;
          ChatMessage.field_b.drawString(var10, param0, param4, param6, -1);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "bg.J(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ')');
        }
    }

    private final void drawRenownRankingsTable(int param0, int param1) {
        int stackIn_8_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        var7 = DungeonAssault.field_K;
        MenuFrameState.field_a.draw(41, 48);
        for (var3 = 0; var3 < 4; var3++) {
          RenownRankingsScreen.blendFilledRectangleWithStoredAlpha(StartupArchiveIndex.field_b[var3], 85, -2 + (StartupArchiveIndex.field_b[1 + var3] - StartupArchiveIndex.field_b[var3]), 25, 0, 48, 128);
          RenownRankingsScreen.blendFilledRectangleWithStoredAlpha(StartupArchiveIndex.field_b[var3], 112, -2 - StartupArchiveIndex.field_b[var3] + StartupArchiveIndex.field_b[1 + var3], 256, 0, 48, 128);
        }
        if (!DropTargetWidgetContainer.field_G) {
          var3Lifetime1 = 4 + param0;
          if (DeferredGamePacket.field_o > 10 + RaidTargetSelectionState.field_a) {
            stackIn_8_0 = 10;
          } else {
            stackIn_8_0 = -RaidTargetSelectionState.field_a + DeferredGamePacket.field_o;
          }
          var4 = stackIn_8_0;
          for (var5 = 0; var4 > var5; var5++) {
            var6 = RaidTargetSelectionState.field_a + var5;
            if (var6 != MenuScreen.field_y) {
              this.drawRankingTableRow(var6, (byte) -79, WidgetTransitionPhase.field_d[var5], var3Lifetime1);
            }
            var3Lifetime1 += 24;
          }
          if (!(MenuScreen.field_y < 0) &&
            !(MenuScreen.field_y >= DeferredGamePacket.field_o)) {
            var5Lifetime1 = MenuScreen.field_y - RaidTargetSelectionState.field_a;
            if (var5Lifetime1 >= 0 &&
              var5Lifetime1 < 10) {
              var6Lifetime1 = 4 + (param0 + var5Lifetime1 * 24);
              this.drawRenownRankingsRow(var6Lifetime1, 48, WidgetTransitionPhase.field_d[var5Lifetime1], MenuScreen.field_y);
            }
          }
        } else {
          ChatMessage.field_b.drawCentred(DungeonRoomType.field_D, 320, 240, 16777215, -1);
        }
        if (param1 < 44) {
          return;
        }
        RenownRankingsScreen.drawInsetPanelShadow(66, 76, 507, 306, 256, 32, 8, 128);
    }

    private final void drawRenownRankingsRow(int param0, int param1, RenownRankingEntry param2, int param3) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int[] var6 = null;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        int var10 = 0;
        RgbSprite var11 = null;
        int var12 = 0;
        String var13 = null;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        var12 = DungeonAssault.field_K;
        try {
          var5_int = 8421616;
          var6 = new int[32];
          param0 += 2;
          for (var7 = 0; var7 < 32; var7++) {
            var8 = 32 + var7 * 1;
            var6[var7] = 65793 * var8;
          }
          for (var7Lifetime1 = 3; var7Lifetime1 < 24; var7Lifetime1++) {
            SoftwareRasterizer.drawHorizontalLineAlpha(66, param0 + var7Lifetime1, 490, 1285 * (-var7Lifetime1 + 24) + (14614528 - 131072 * var7Lifetime1), 128);
          }
          SoftwareRasterizer.drawHorizontalLine(66, 2 + param0, 490, 7895160);
          SoftwareRasterizer.drawHorizontalLine(66, 24 + param0, 490, 6771538);
          if (param1 != 48) {
            var13 = (String) null;
            this.handleRaidTargetSelectionReply(false, 22, -55, 111, 82, (String) null);
          }
          param0 -= 2;
          param0 = param0 + (ChatMessage.field_b.field_H + 24 >> 1);
          if (param2 != null) {
            ChatMessage.field_b.drawCentred(Integer.toString(param2.field_b + 1), StartupArchiveIndex.field_b[0] + StartupArchiveIndex.field_b[1] >> 1, param0, 16777215, -1);
            var7Lifetime2 = -StartupArchiveIndex.field_b[1] + (StartupArchiveIndex.field_b[2] - 5);
            var8Lifetime1 = StartupArchiveIndex.field_b[1] + StartupArchiveIndex.field_b[2] >> 1;
            this.drawRankingPlayerNameAndMarkers(var8Lifetime1, var7Lifetime2, 16777215, (byte) 126, param0, param2, var5_int);
            ChatMessage.field_b.drawCentred(DungeonRoomDefinitions.formatSignedTenths(param2.field_a, (byte) -121), StartupArchiveIndex.field_b[2] + StartupArchiveIndex.field_b[3] >> 1, param0, 16777215, -1);
            if (!param2.field_c.equals("")) {
              var9 = RaiderTypeImageButton.formatColoredPlayerTitleToWidth(ChatMessage.field_b, (byte) -111, param2.field_c, FullscreenFocusCanvas.field_c, 16777215, -StartupArchiveIndex.field_b[3] + (StartupArchiveIndex.field_b[4] - 25));
              var10 = StartupArchiveIndex.field_b[3] + 10;
              if (0 < param2.field_f) {
                var11 = QueuedBinaryServiceSubmission.field_i[0];
              } else {
                if (param2.field_f < 0) {
                  var11 = QueuedBinaryServiceSubmission.field_i[1];
                } else {
                  var11 = QueuedBinaryServiceSubmission.field_i[8];
                }
              }
              var11.draw(var10, param0 - ChatMessage.field_b.field_H);
              ChatMessage.field_b.drawString(var9, var10 + 20, param0, var5_int, -1);
            } else {
              ChatMessage.field_b.drawCentred("-", StartupArchiveIndex.field_b[3] + StartupArchiveIndex.field_b[4] >> 1, param0, 16777215, -1);
            }
          } else {
            ChatMessage.field_b.drawCentred(MouseWheelInput.field_c, StartupArchiveIndex.field_b[1] + StartupArchiveIndex.field_b[2] >> 1, param0, 16777215, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("bg.Q(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param3).append(')').toString());
        }
    }

    final void handleRaidTargetSelectionReply(boolean param0, int param1, int param2, int param3, int param4, String param5) {
        int var7_int = 0;
        String var8 = null;
        String var9 = null;
        int var10 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        var10 = DungeonAssault.field_K;
        try {
          if (param2 != 0) {
            return;
          }
          RaiderSelectionWidget.field_Q = param5;
          RaidRankingsQueue.field_j = param4;
          if (param0) {
            this.field_b = (DungeonModalDialog) ((Object) new DungeonConfirmationDialog(GuestPlayConfirmationForm.field_Y, DialogMessagePane.field_P, 0));
          } else {
            if (param1 == 0) {
              this.field_b = (DungeonModalDialog) ((Object) new RaidPartySelectionDialog(param5, param4));
            } else {
              var7_int = 25 * param1;
              if (var7_int > 100) {
                var7_int = 100;
              }
              var8 = var7_int + "%";
              var9 = StandardContentDialog.formatGameDateAndTime(param2 + 127, param3);
              this.field_b = (DungeonModalDialog) ((Object) new DungeonConfirmationDialog(GuestPlayConfirmationForm.field_Y, StandardContentDialog.substituteIndexedPlaceholders(new String[]{var8, var9}, ClientTooltipState.field_e, 30496), 0));
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_13_0 = var7;
          stackIn_13_1 = new StringBuilder().append("bg.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final int getRankingIndicatorCount(RenownRankingEntry param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -48) {
            this.drawRenownRankingsTable(-90, 71);
          }
          if (param0.field_h == 0) {
            stackIn_4_0 = 0;
            return stackIn_4_0;
          }
          var3_int = (20 * param0.field_h - 1) / DungeonProfileState.field_d.field_N + 1;
          stackIn_8_0 = (3 < var3_int) ? 3 : var3_int;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("bg.C(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void drawRaidTargetRiskSummary(int param0) {
        Object var2;
        int var3;
        int var4;
        String var5;
        int var6;
        double var7;
        int var10;
        String var11;
        String var12;
        int var3Lifetime1;
        var10 = DungeonAssault.field_K;
        var2 = null;
        if (0 <= MenuScreen.field_y &&
          DeferredGamePacket.field_o > MenuScreen.field_y) {
          var3 = -RaidTargetSelectionState.field_a + MenuScreen.field_y;
          if (var3 >= 0 &&
            10 > var3 &&
            WidgetTransitionPhase.field_d[var3] != null &&
            !SpriteAnimation.matchesLocalDisplayName(true, WidgetTransitionPhase.field_d[var3].field_i)) {
            var2 = WidgetTransitionPhase.field_d[var3];
          }
        }
        var3Lifetime1 = 430;
        var4 = DungeonProfileState.field_d.field_N / 40;
        var6 = 16777215;
        if (var2 != null) {
          var7 = FullscreenFocusCanvas.calculateRaidRatingAdjustment(0, (byte) -127, DungeonProfileState.field_d.field_N, ((RenownRankingEntry) (var2)).field_a);
          if (((RenownRankingEntry) (var2)).field_h > 0) {
            if (!(var7 > 0.0)) {
              var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{DungeonRoomDefinitions.formatSignedTenths(((RenownRankingEntry) (var2)).field_h, (byte) -114)}, DungeonMusicAndMenuResources.field_c, 30496);
            } else {
              var12 = DungeonRoomDefinitions.formatSignedTenths((int)(1000.0 * var7), (byte) -112);
              var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{DungeonRoomDefinitions.formatSignedTenths(((RenownRankingEntry) (var2)).field_h, (byte) -112), var12, DungeonRoomDefinitions.formatSignedTenths(var4, (byte) -109)}, IntHashTable.field_a, 30496);
            }
          } else {
            if (!(0.0 < var7)) {
              var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{DungeonRoomDefinitions.formatSignedTenths(var4, (byte) -102)}, DungeonTutorialPages.field_a, 30496);
            } else {
              var11 = DungeonRoomDefinitions.formatSignedTenths((int)(var7 * 1000.0), (byte) -118);
              var5 = StandardContentDialog.substituteIndexedPlaceholders(new String[]{var11, DungeonRoomDefinitions.formatSignedTenths(var4, (byte) -108)}, EmailLoginCredentials.field_l, 30496);
            }
          }
        } else {
          var5 = DungeonTileState.field_e;
        }
        DungeonOverviewScreen.field_v.drawParagraph(var5, 215, var3Lifetime1, 210, 45, var6, -1, param0, 1, DungeonOverviewScreen.field_v.field_H);
    }

    private final void buildHoveredRankingRowArtwork(RenownRankingEntry param0, int param1) {
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        BinaryBitmapFont var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        RgbSprite var6 = null;
        String var7 = null;
        int var8 = 0;
        RgbSprite var9 = null;
        int var10 = 0;
        BinaryBitmapFont var11 = null;
        var10 = DungeonAssault.field_K;
        try {
          if (param0 == null) {
            this.field_u = null;
            this.field_v = null;
            return;
          }
          if (param0.field_b != MenuScreen.field_y) {
          }
          var11 = ChatMessage.field_b;
          var3 = var11;
          var4 = -StartupArchiveIndex.field_b[0] + StartupArchiveIndex.field_b[4];
          var5 = ((BitmapFont) ((Object) var3)).field_E + ((BitmapFont) ((Object) var3)).field_H;
          var6 = new RgbSprite(var4, var5);
          NormalMappedRenderTargetStack.pushColorRenderTarget(var6);
          ((BitmapFont) ((Object) var3)).drawCentred(Integer.toString(param0.field_b + 1), -StartupArchiveIndex.field_b[0] + (StartupArchiveIndex.field_b[1] + StartupArchiveIndex.field_b[0] >> 1), ChatMessage.field_b.field_H, 12690143, -1);
          this.drawRankedPlayerNameWithIndicators(12690143, -StartupArchiveIndex.field_b[0] + (StartupArchiveIndex.field_b[2] + StartupArchiveIndex.field_b[1] >> 1), 120, param0, -5 + StartupArchiveIndex.field_b[2] - StartupArchiveIndex.field_b[1], ChatMessage.field_b.field_H);
          ((BitmapFont) ((Object) var3)).drawCentred(DungeonRoomDefinitions.formatSignedTenths(param0.field_a, (byte) -117), -StartupArchiveIndex.field_b[0] + (StartupArchiveIndex.field_b[2] + StartupArchiveIndex.field_b[3] >> 1), ChatMessage.field_b.field_H, 12690143, -1);
          if (!param0.field_c.equals("")) {
            var7 = RaiderTypeImageButton.formatColoredPlayerTitleToWidth(var3, (byte) 124, param0.field_c, FullscreenFocusCanvas.field_c, 12690143, -StartupArchiveIndex.field_b[3] + StartupArchiveIndex.field_b[4] - 25);
            var8 = 10 - StartupArchiveIndex.field_b[0] + StartupArchiveIndex.field_b[3];
            if (param0.field_f > 0) {
              var9 = QueuedBinaryServiceSubmission.field_i[0];
            } else {
              if (param0.field_f < 0) {
                var9 = QueuedBinaryServiceSubmission.field_i[1];
              } else {
                var9 = QueuedBinaryServiceSubmission.field_i[8];
              }
            }
            var9.draw(var8, 0);
            ((BitmapFont) ((Object) var3)).drawString(var7, var8 + 20, ((BitmapFont) ((Object) var3)).field_H, 12690143, -1);
          } else {
            ((BitmapFont) ((Object) var11)).drawCentred("-", (StartupArchiveIndex.field_b[4] + StartupArchiveIndex.field_b[3] >> 1) - StartupArchiveIndex.field_b[0], ChatMessage.field_b.field_H, 12690143, -1);
          }
          if (param1 <= 117) {
            return;
          }
          NormalMappedRenderTargetStack.restoreRenderTarget();
          this.field_u = CheckboxWidget.createColoredSpriteOutline(8, var6, 12690143, (byte) -38);
          this.field_v = CheckboxWidget.createColoredSpriteOutline(16, var6, 255, (byte) -74);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_21_0 = var3_ref;
          stackIn_21_1 = new StringBuilder().append("bg.G(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    final static ResourceArchive openGameResourceArchive(boolean param0, int param1, boolean param2, boolean param3, boolean param4) {
        if (param3) {
          field_t = (String) null;
        }
        return CachedResourceArchiveFactory.createCachedResourceArchive(param0, !param4 ? 0 : 1, param2, param1, 27847, false);
    }

    public static void clearStaticReferences(int param0) {
        field_x = null;
        field_t = null;
        field_s = null;
        if (param0 != 41) {
          RenownRankingsScreen.clearStaticReferences(-1);
        }
    }

    private final void setRankingScrollOffset(byte param0, int param1) {
        int var7 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int var8 = DungeonAssault.field_K;
        if (RaidTargetSelectionState.field_a == param1) {
          return;
        }
        if (param0 >= -96) {
          this.field_w = (FlickeringFlameEffect) null;
        }
        RenownRankingEntry[] var9 = new RenownRankingEntry[10];
        RenownRankingEntry[] var3 = var9;
        int var4 = 0;
        int var5 = RaidTargetSelectionState.field_a - param1;
        int var6 = 10;
        if (var5 < 0) {
          var6 = var6 + var5;
          var4 = var4 - var5;
          var5 = 0;
        }
        if (var5 + var6 > 10) {
          var6 = 10 - var5;
        }
        for (var7 = 0; var7 < var6; var7++) {
          incrementValue$0 = var5;
          var5++;
          incrementValue$1 = var4;
          var4++;
          var9[incrementValue$0] = WidgetTransitionPhase.field_d[incrementValue$1];
        }
        WidgetTransitionPhase.field_d = var3;
        KeyboardInput.field_f = param1;
        RaidTargetSelectionState.field_a = param1;
        if (DungeonSelectionWidgets.field_c != null) {
          DungeonSelectionWidgets.field_c.field_z = RaidTargetSelectionState.field_a;
          if (!(DungeonSelectionWidgets.field_c.field_z <= DungeonSelectionWidgets.field_c.field_C)) {
            DungeonSelectionWidgets.field_c.field_z = DungeonSelectionWidgets.field_c.field_C;
          }
        }
    }

    private final void drawRankingTableRow(int param0, byte param1, RenownRankingEntry param2, int param3) {
        int stackIn_4_0 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        int var10 = 0;
        RgbSprite var11 = null;
        int var12 = 0;
        var12 = DungeonAssault.field_K;
        try {
          stackIn_4_0 = (param0 == CheckboxWidget.field_N) ? 16760960 : 16777215;
          var5_int = stackIn_4_0;
          var6 = 3446736;
          param3 = param3 + (DungeonOverviewScreen.field_v.field_H + 24 >> 1);
          if (param1 > -37) {
            this.createRankingScreenControls((byte) 111);
          }
          if (param2 == null) {
            ChatMessage.field_b.drawCentred(Integer.toString(1 + param0), StartupArchiveIndex.field_b[0] + StartupArchiveIndex.field_b[1] >> 1, param3, var5_int, -1);
            ChatMessage.field_b.drawCentred(MouseWheelInput.field_c, StartupArchiveIndex.field_b[2] + StartupArchiveIndex.field_b[1] >> 1, param3, var5_int, -1);
          } else {
            ChatMessage.field_b.drawCentred(Integer.toString(1 + param2.field_b), StartupArchiveIndex.field_b[0] + StartupArchiveIndex.field_b[1] >> 1, param3, var5_int, -1);
            var7 = -5 + (-StartupArchiveIndex.field_b[1] + StartupArchiveIndex.field_b[2]);
            var8 = StartupArchiveIndex.field_b[1] + StartupArchiveIndex.field_b[2] >> 1;
            this.drawRankingPlayerNameAndMarkers(var8, var7, var5_int, (byte) 125, param3, param2, var6);
            ChatMessage.field_b.drawCentred(DungeonRoomDefinitions.formatSignedTenths(param2.field_a, (byte) -110), StartupArchiveIndex.field_b[3] + StartupArchiveIndex.field_b[2] >> 1, param3, var5_int, -1);
            if (0 < param2.field_c.length()) {
              var9 = RaiderTypeImageButton.formatColoredPlayerTitleToWidth(ChatMessage.field_b, (byte) -76, param2.field_c, FullscreenFocusCanvas.field_c, var5_int, -StartupArchiveIndex.field_b[3] + (StartupArchiveIndex.field_b[4] - 25));
              ChatMessage.field_b.stringWidth(var9);
              var10 = StartupArchiveIndex.field_b[3] + 10;
              if (param2.field_f > 0) {
                var11 = QueuedBinaryServiceSubmission.field_i[0];
              } else {
                if (param2.field_f >= 0) {
                  var11 = QueuedBinaryServiceSubmission.field_i[8];
                } else {
                  var11 = QueuedBinaryServiceSubmission.field_i[1];
                }
              }
              var11.draw(var10, param3 - ChatMessage.field_b.field_H);
              ChatMessage.field_b.drawString(var9, 20 + var10, param3, var6, -1);
            } else {
              ChatMessage.field_b.drawCentred("-", StartupArchiveIndex.field_b[4] + StartupArchiveIndex.field_b[3] >> 1, param3, var5_int, -1);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_19_0 = var5;
          stackIn_19_1 = new StringBuilder().append("bg.V(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(')').toString());
        }
    }

    RenownRankingsScreen() {
    }

    private final void handleRankingsScreenInput(int param0) {
        int var2;
        int var3;
        int var4;
        String var5;
        String var6;
        String var7;
        RenownRankingEntry var8;
        var4 = DungeonAssault.field_K;
        if (ByteArrayPoolSupport.field_g &&
          FieldValidationState.handleTutorialPanelInput((byte) -116)) {
          return;
        }
        if (super.dispatchModalOrPointerInput()) {
          return;
        }
        if (RaidTargetSelectionState.field_a != DungeonSelectionWidgets.field_c.field_z) {
          this.setRankingScrollOffset((byte) -104, DungeonSelectionWidgets.field_c.field_z);
          DraggableWidgetContainer.requestDefaultRaidTargetRankings((byte) 100);
        }
        var2 = this.getRankingIndexAtPointer(-73, SpriteAnimation.field_h, RaiderSelectionWidget.field_S);
        var3 = -1;
        if (ClientTooltipState.field_d == 1) {
          var3 = this.getRankingIndexAtPointer(-119, AchievementIconEntry.field_k, SoundCache.field_c);
        }
        if (DefaultTextWidgetRenderer.field_s == DungeonTutorialPages.field_g) {
          DungeonImageButton.switchDungeonScreen(Bzip2State.field_z, 0, 0, true);
        } else {
          if (DefaultTextWidgetRenderer.field_s != WeightedCacheEntry.field_w) {
            if (PasswordFieldRenderer.field_y == DefaultTextWidgetRenderer.field_s &&
              !ScrollableWidgetContainer.isOfflineMode(true)) {
              this.field_b = (DungeonModalDialog) ((Object) new FindDragonDialog(CrossfadingMidiPcmStream.field_u.toLowerCase()));
            }
          } else {
            if (ScrollableWidgetContainer.isOfflineMode(true)) {
              var5 = (String) null;
              throw new RuntimeException((String) null);
            }
            if (SpriteAnimation.matchesLocalDisplayName(true, TextTemplateBinding.field_b)) {
              var6 = (String) null;
              throw new RuntimeException((String) null);
            }
            if (null == DungeonProfileState.field_d) {
              var7 = (String) null;
              throw new RuntimeException((String) null);
            }
            if (!DungeonProfileState.field_d.field_H) {
              DungeonRoomType.field_B.writeCipheredByte((byte) -112, 58);
            }
            DungeonRoomType.requestNamedRaidTarget(TextTemplateBinding.field_b, 0);
          }
        }
        if (var2 != -1) {
          if (CheckboxWidget.field_N != var2) {
            this.buildHoveredRankingRowArtwork(WidgetTransitionPhase.field_d[var2 - RaidTargetSelectionState.field_a], 120);
          }
          CheckboxWidget.field_N = var2;
        }
        if (var3 != -1) {
          MenuScreen.field_y = var3;
          if (CheckboxWidget.field_N == MenuScreen.field_y) {
            this.buildHoveredRankingRowArtwork(WidgetTransitionPhase.field_d[-RaidTargetSelectionState.field_a + CheckboxWidget.field_N], 125);
          }
          ScreenPoint.updateSelectedRaidTarget((byte) -96);
        }
        if (var2 != -1 &&
          0 != CombatState.field_r) {
          DungeonSelectionWidgets.field_c.handleWidgetMouseWheel(1, CombatState.field_r);
        }
        if (param0 != 5458) {
          var8 = (RenownRankingEntry) null;
          this.buildHoveredRankingRowArtwork((RenownRankingEntry) null, -127);
        }
        return;
    }

    static {
        field_x = "Buy";
        field_s = new IntrusiveDeque();
        field_t = "Loading...";
    }
}
