/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipBenefitsScreen {
    static NineSliceFrame field_a;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 16777215) {
          MembershipBenefitsScreen.drawMembershipBenefitsScreen(122);
        }
    }

    final static void drawMembershipBenefitsScreen(int param0) {
        RgbSprite var1 = null;
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        RgbSprite var9 = null;
        int var10 = 0;
        RgbSprite var11 = null;
        RgbSprite var12 = null;
        String var14 = null;
        RgbSprite var16 = null;
        String var17 = null;
        int[] var28 = null;
        int[] var29 = null;
        int[] var30 = null;
        int[] var31 = null;
        int stackIn_51_0;
        int stackIn_51_1;
        int stackIn_51_2;
        int stackIn_51_3;
        int stackIn_52_4 = 0;
        int stackIn_56_0 = 0;
        int stackIn_56_1 = 0;
        boolean stackIn_57_2 = false;
        int stackIn_65_0 = 0;
        int stackIn_65_1 = 0;
        boolean stackIn_66_2 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var2Lifetime5;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var5Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var9_intLifetime1;
        int var9_intLifetime2;
        int var9_intLifetime3;
        var10 = CrazyCrystals.field_B;
        try {
          if (null != DraggableWidgetContainer.field_H &&
            DraggableWidgetContainer.field_H.ensureIndexLoaded((byte) 102) &&
            DraggableWidgetContainer.field_H.tryLoadGroupByName(-20402, "benefits") &&
            MusicPatchPcmStream.field_m != null &&
            MusicPatchPcmStream.field_m.ensureIndexLoaded((byte) 102) &&
            MusicPatchPcmStream.field_m.tryLoadGroupByName(-20402, "benefits")) {
            WhirlpoolLookupTables.field_d = ArchiveRequest.loadNamedRgbSprite("headline", DraggableWidgetContainer.field_H, 10, "benefits");
            AlternateUsernameLoginCredentials.field_q = ArchiveRequest.loadNamedRgbSprite("blurbpane", DraggableWidgetContainer.field_H, 10, "benefits");
            SecondCrystalCountStep.field_h = ArchiveRequest.loadNamedRgbSprite("button", DraggableWidgetContainer.field_H, 10, "benefits");
            EditableTextField.field_E = ArchiveRequest.loadNamedRgbSprite("signup_text", DraggableWidgetContainer.field_H, 10, "benefits");
            SingleSequencePlayerAnimation.field_g = ArchiveRequest.loadNamedRgbSprite("menu_text", DraggableWidgetContainer.field_H, 10, "benefits");
            CheckboxRenderer.field_a = ArchiveRequest.loadNamedRgbSprite("button_frame", DraggableWidgetContainer.field_H, 10, "benefits");
            DisplayNameSelectionPanel.field_H = ArchiveRequest.loadNamedRgbSprite("arrow", DraggableWidgetContainer.field_H, 10, "benefits");
            HuffmanDecoder.field_c = (BitmapFont) ((Object) HighScoreSubmission.loadNamedAlphaBitmapFont(MusicPatchPcmStream.field_m, 0, "large_font", DraggableWidgetContainer.field_H, "benefits"));
            SpiderRevealStep.field_k = (BitmapFont) ((Object) HighScoreSubmission.loadNamedAlphaBitmapFont(MusicPatchPcmStream.field_m, 0, "small_font", DraggableWidgetContainer.field_H, "benefits"));
            var28 = SoftwareRasterizer.field_i;
            var2 = SoftwareRasterizer.field_l;
            var3 = SoftwareRasterizer.field_d;
            SoftwareRasterizer.saveClip(SpriteGeometry.field_m);
            var11 = new RgbSprite(4 + DisplayNameSelectionPanel.field_H.field_l, 4 + DisplayNameSelectionPanel.field_H.field_u);
            var11.bindAsRenderTarget();
            DisplayNameSelectionPanel.field_H.drawGrayModulated(2, 2, UiWidget.field_n);
            RankingTableRequest.expandSpriteOutline(2, var11.field_u, 0, var11.field_l, var11, -46, 1, 0);
            DisplayNameSelectionPanel.field_H = var11;
            FullscreenNoticeType.field_a = DisplayNameSelectionPanel.field_H.copyMirroredHorizontally();
            var12 = new RgbSprite(195, 221);
            var6 = var12.field_l / 2;
            var12.bindAsRenderTarget();
            HuffmanDecoder.field_c.drawCentred(AgeValidator.substituteIndexedPlaceholders(new String[]{ScoreTallyStep.field_b}, SpiderAttackPlayerAnimation.field_i, 3), var6, 40, 16777215, -1);
            SpiderRevealStep.field_k.drawCentred(AgeValidator.substituteIndexedPlaceholders(new String[]{ScoreTallyStep.field_b}, ByteStorageAndMenuSupport.field_a, 3), var6, 60, 16777215, -1);
            HuffmanDecoder.field_c.drawCentred(AgeValidator.substituteIndexedPlaceholders(new String[]{SaveResultsAndMembershipSupport.field_b}, PlayerTileEntity.field_z, 3), var6, 110, 16777215, -1);
            SpiderRevealStep.field_k.drawCentred(AgeValidator.substituteIndexedPlaceholders(new String[]{SaveResultsAndMembershipSupport.field_b}, MirrorTile.field_s, 3), var6, 130, 16777215, -1);
            HuffmanDecoder.field_c.drawCentred(NanoFrameTimer.field_f, var6, 180, 16777215, -1);
            SpiderRevealStep.field_k.drawCentred(IntrusiveNode.field_c, var6, 200, 16777215, -1);
            RankingTableRequest.expandSpriteOutline(3, var12.field_u, 0, var12.field_l, var12, -35, 1, 0);
            AlternateUsernameLoginCredentials.field_q.bindAsRenderTarget();
            var12.draw(-AlternateUsernameLoginCredentials.field_q.field_v + 18, -AlternateUsernameLoginCredentials.field_q.field_t + 241);
            for (var7 = 0; var7 < LevelMusicCatalog.field_c.length; var7++) {
              NetworkArchiveRequest.field_v[var7].bindAsRenderTarget();
              SpiderRevealStep.field_k.drawParagraph(LevelMusicCatalog.field_c[var7], 3, 3, NetworkArchiveRequest.field_v[var7].field_l - 6, -6 + NetworkArchiveRequest.field_v[var7].field_u, UiWidget.field_n, -1, 1, 1, SpiderRevealStep.field_k.field_u + SpiderRevealStep.field_k.field_o);
              RankingTableRequest.expandSpriteOutline(3, NetworkArchiveRequest.field_v[var7].field_u, 0, NetworkArchiveRequest.field_v[var7].field_l, NetworkArchiveRequest.field_v[var7], -76, 1, 0);
            }
            LevelMusicCatalog.field_c = null;
            FloorTile.field_n = EditableTextField.field_E.copy();
            FloorTile.field_n.bindAsRenderTarget();
            NameCheckAndPixelEffects.recolorGreenDominantPixels(0, SoftwareRasterizer.field_l, -102, 64, 0, 2 * SoftwareRasterizer.field_d / 3);
            SoftwareRasterizer.setRasterBuffer(var28, var2, var3);
            SoftwareRasterizer.restoreClip(SpriteGeometry.field_m);
            DraggableWidgetContainer.field_H = null;
            CampaignLevel.field_a = (SecondCrystalCountStep.field_h.field_u - CheckboxRenderer.field_a.field_u) / 2 + 390;
            RadialSelectorWidget.field_F = 231 + (SecondCrystalCountStep.field_h.field_l - CheckboxRenderer.field_a.field_l) / 2;
            CipherPacketBuffer.field_q = 434 + (-CheckboxRenderer.field_a.field_l + SecondCrystalCountStep.field_h.field_l) / 2;
            ClientServicesAndAudioState.field_a = (-CheckboxRenderer.field_a.field_u + SecondCrystalCountStep.field_h.field_u) / 2 + 390;
          }
          if (ArchiveRequest.field_o == null) {
            return;
          }
          if (MouseInputHandler.field_c != null &&
            null != HuffmanDecoder.field_c) {
            var29 = SoftwareRasterizer.field_i;
            var2Lifetime1 = SoftwareRasterizer.field_l;
            var3Lifetime1 = SoftwareRasterizer.field_d;
            SoftwareRasterizer.saveClip(SpriteGeometry.field_m);
            var14 = AgeValidator.substituteIndexedPlaceholders(new String[]{FallingTileEntity.field_t[IntHashTable.field_d]}, Bzip2State.field_C, 3);
            var5 = HuffmanDecoder.field_c.maxLineWidth(var14, CheckboxIconRenderer.field_c);
            var6Lifetime1 = HuffmanDecoder.field_c.textHeight(var14, CheckboxIconRenderer.field_c, HuffmanDecoder.field_c.field_u + HuffmanDecoder.field_c.field_o);
            var7Lifetime1 = (CheckboxIconRenderer.field_c - var5) / 2 + SecondaryIntrusiveDeque.field_e;
            var8 = StyledWidgetRenderer.field_u + (-var6Lifetime1 + CampaignKeyRequest.field_h) / 2;
            var5 += 6;
            var7Lifetime1 -= 3;
            var8 -= 3;
            if (0 > var7Lifetime1) {
              var9_int = -var7Lifetime1;
              SecondaryIntrusiveDeque.field_e = SecondaryIntrusiveDeque.field_e + var9_int;
              QuickChatParameterType.field_f = QuickChatParameterType.field_f - var9_int;
              MouseInputHandler.field_c.field_v = MouseInputHandler.field_c.field_v + var9_int;
              var7Lifetime1 = var7Lifetime1 + var9_int;
              var5 = var5 + 2 * var9_int;
              MouseInputHandler.field_c.field_n = MouseInputHandler.field_c.field_n + 2 * var9_int;
            }
            var6Lifetime1 += 6;
            if (var5 + var7Lifetime1 > MouseInputHandler.field_c.field_n) {
              var9_intLifetime1 = var5 + (var7Lifetime1 - MouseInputHandler.field_c.field_n);
              var7Lifetime1 = var7Lifetime1 + var9_intLifetime1;
              MouseInputHandler.field_c.field_v = MouseInputHandler.field_c.field_v + var9_intLifetime1;
              var5 = var5 + var9_intLifetime1 * 2;
              MouseInputHandler.field_c.field_n = MouseInputHandler.field_c.field_n + var9_intLifetime1 * 2;
              QuickChatParameterType.field_f = QuickChatParameterType.field_f - var9_intLifetime1;
              SecondaryIntrusiveDeque.field_e = SecondaryIntrusiveDeque.field_e + var9_intLifetime1;
            }
            if (var8 < 0) {
              var9_intLifetime2 = -var8;
              var6Lifetime1 = var6Lifetime1 + var9_intLifetime2 * 2;
              var8 = var8 + var9_intLifetime2;
              MouseInputHandler.field_c.field_t = MouseInputHandler.field_c.field_t + var9_intLifetime2;
              MouseInputHandler.field_c.field_o = MouseInputHandler.field_c.field_o + var9_intLifetime2 * 2;
              ProgressDialog.field_U = ProgressDialog.field_U - var9_intLifetime2;
              StyledWidgetRenderer.field_u = StyledWidgetRenderer.field_u + var9_intLifetime2;
            }
            if (MouseInputHandler.field_c.field_o < var8 + var6Lifetime1) {
              var9_intLifetime3 = -MouseInputHandler.field_c.field_o + var8 + var6Lifetime1;
              ProgressDialog.field_U = ProgressDialog.field_U - var9_intLifetime3;
              MouseInputHandler.field_c.field_t = MouseInputHandler.field_c.field_t + var9_intLifetime3;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime3;
              var8 = var8 + var9_intLifetime3;
              StyledWidgetRenderer.field_u = StyledWidgetRenderer.field_u + var9_intLifetime3;
              MouseInputHandler.field_c.field_o = MouseInputHandler.field_c.field_o + var9_intLifetime3 * 2;
            }
            MouseInputHandler.field_c.normalizeCanvas();
            var9 = new RgbSprite(MouseInputHandler.field_c.field_n, MouseInputHandler.field_c.field_o);
            var9.bindAsRenderTarget();
            HuffmanDecoder.field_c.drawParagraph(var14, SecondaryIntrusiveDeque.field_e, StyledWidgetRenderer.field_u, CheckboxIconRenderer.field_c, CampaignKeyRequest.field_h, 16777215, -1, 1, 1, HuffmanDecoder.field_c.field_u + HuffmanDecoder.field_c.field_o);
            RankingTableRequest.expandSpriteOutline(3, var9.field_o, 0, var9.field_n, var9, -42, 1, 0);
            MouseInputHandler.field_c.bindAsRenderTarget();
            var9.draw(0, 0);
            PlayerElectrocutionAnimation.field_m = new RgbSprite(640, 480);
            PlayerElectrocutionAnimation.field_m.bindAsRenderTarget();
            MouseInputHandler.field_c.drawRotated((MouseInputHandler.field_c.field_n >> 1) + QuickChatParameterType.field_f, (MouseInputHandler.field_c.field_o >> 1) + ProgressDialog.field_U, DelayedGamePhase.field_f, 4096);
            MouseInputHandler.field_c = null;
            PlayerElectrocutionAnimation.field_m.trimTransparentBorders();
            SoftwareRasterizer.setRasterBuffer(var29, var2Lifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(SpriteGeometry.field_m);
          }
          if (null != BouncyBall.field_A &&
            SpiderRevealStep.field_k != null) {
            var30 = SoftwareRasterizer.field_i;
            var2Lifetime2 = SoftwareRasterizer.field_l;
            var3Lifetime2 = SoftwareRasterizer.field_d;
            SoftwareRasterizer.saveClip(SpriteGeometry.field_m);
            var16 = new RgbSprite(412, 43);
            var17 = AgeValidator.substituteIndexedPlaceholders(new String[]{BouncyBall.field_A}, TextMenuLabel.field_l, 3);
            BouncyBall.field_A = null;
            var16.bindAsRenderTarget();
            SpiderRevealStep.field_k.drawParagraph(var17, 3, 3, var16.field_l - 6, var16.field_u - 6, 16777215, -1, 0, 1, SpiderRevealStep.field_k.field_o + SpiderRevealStep.field_k.field_u);
            RankingTableRequest.expandSpriteOutline(3, var16.field_u, 0, var16.field_l, var16, -38, 1, 0);
            ArchiveRequest.field_o.bindAsRenderTarget();
            var16.draw(-ArchiveRequest.field_o.field_v + 199, -ArchiveRequest.field_o.field_t + 83);
            SoftwareRasterizer.setRasterBuffer(var30, var2Lifetime2, var3Lifetime2);
            SoftwareRasterizer.restoreClip(SpriteGeometry.field_m);
          }
          if (null != LoginMethodToken.field_b &&
            null != SpiderRevealStep.field_k) {
            var31 = SoftwareRasterizer.field_i;
            var2Lifetime3 = SoftwareRasterizer.field_l;
            var3Lifetime3 = SoftwareRasterizer.field_d;
            SoftwareRasterizer.saveClip(SpriteGeometry.field_m);
            var4 = 6 + SpiderRevealStep.field_k.maxLineWidth(SaveResultsAndMembershipSupport.field_d, 640);
            var5Lifetime1 = var4 + (LoginMethodToken.field_b.field_n + 20);
            var6Lifetime2 = -(var5Lifetime1 / 2) + 427;
            var7Lifetime2 = 20 + (var6Lifetime2 + LoginMethodToken.field_b.field_n);
            ArchiveRequest.field_o.bindAsRenderTarget();
            SpiderRevealStep.field_k.drawString(SaveResultsAndMembershipSupport.field_d, var7Lifetime2 - ArchiveRequest.field_o.field_v, -ArchiveRequest.field_o.field_t + 155 + SpiderRevealStep.field_k.field_o + SpiderRevealStep.field_k.field_u, 16777215, -1);
            RankingTableRequest.expandSpriteOutline(3, 50, 155 - ArchiveRequest.field_o.field_t, var4, ArchiveRequest.field_o, -91, 1, -ArchiveRequest.field_o.field_v + var7Lifetime2 - 4);
            var8Lifetime1 = 155 - ArchiveRequest.field_o.field_t - (-SpiderRevealStep.field_k.field_o + (LoginMethodToken.field_b.field_o - 3 - SpiderRevealStep.field_k.field_u)) / 2;
            LoginMethodToken.field_b.draw(var6Lifetime2 - ArchiveRequest.field_o.field_v, var8Lifetime1);
            SoftwareRasterizer.setRasterBuffer(var31, var2Lifetime3, var3Lifetime3);
            SoftwareRasterizer.restoreClip(SpriteGeometry.field_m);
            LoginMethodToken.field_b = null;
          }
          SoftwareRasterizer.saveClip(SpriteGeometry.field_m);
          SoftwareRasterizer.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, ScoreTallyStep.field_a, LoginCredentials.field_e);
          SoftwareRasterizer.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, ScoreTallyStep.field_a, LoginCredentials.field_e);
          if (null != WhirlpoolLookupTables.field_d) {
            WhirlpoolLookupTables.field_d.draw(0, 0);
          }
          if (AlternateUsernameLoginCredentials.field_q != null) {
            AlternateUsernameLoginCredentials.field_q.draw(0, 0);
          }
          if (param0 > -45) {
            field_a = (NineSliceFrame) null;
          }
          ArchiveRequest.field_o.draw(0, 0);
          if (null != PlayerElectrocutionAnimation.field_m) {
            PlayerElectrocutionAnimation.field_m.draw(0, 0);
          }
          if (SecondCrystalCountStep.field_h != null &&
            CheckboxRenderer.field_a != null) {
            SecondCrystalCountStep.field_h.draw(231, 390);
            var1 = EditableTextField.field_E;
            if (AwtRasterBuffer.field_f.field_c == 0) {
              var1 = FloorTile.field_n;
            }
            var1.draw(0, 0);
            stackIn_51_0 = 40;
            stackIn_51_1 = 40;
            stackIn_51_2 = 2047;
            stackIn_51_3 = LevelLostEntrancePhase.field_g;
            if (AwtRasterBuffer.field_f.field_c != 0) {
              stackIn_52_4 = 3;
            } else {
              stackIn_52_4 = 4;
            }
            var2Lifetime4 = stackIn_51_0 + (stackIn_51_1 * ProxyAuthenticationRequiredException.lookupFixedPointCosine(stackIn_51_2, stackIn_51_3 << stackIn_52_4) >> 16);
            if (var2Lifetime4 > 0) {
              SecondCrystalCountStep.field_h.drawAdditive(230, 389, var2Lifetime4);
              SecondCrystalCountStep.field_h.drawAdditive(232, 389, var2Lifetime4);
              SecondCrystalCountStep.field_h.drawAdditive(232, 391, var2Lifetime4);
              SecondCrystalCountStep.field_h.drawAdditive(230, 391, var2Lifetime4);
              var1.drawAdditive(1, 1, var2Lifetime4);
              var1.drawAdditive(-1, 1, var2Lifetime4);
              var1.drawAdditive(1, -1, var2Lifetime4);
              var1.drawAdditive(-1, -1, var2Lifetime4);
            }
            stackIn_56_0 = CampaignLevel.field_a;
            stackIn_56_1 = -1;
            stackIn_57_2 = (AwtRasterBuffer.field_f.field_c == 0);
            FallingTileEntity.drawMembershipButtonBackdrop(stackIn_56_0, stackIn_56_1, stackIn_57_2, RadialSelectorWidget.field_F);
          }
          if (null != SecondCrystalCountStep.field_h &&
            null != CheckboxRenderer.field_a) {
            SecondCrystalCountStep.field_h.draw(434, 390);
            SingleSequencePlayerAnimation.field_g.draw(0, 0);
            if (1 == AwtRasterBuffer.field_f.field_c) {
              NameCheckAndPixelEffects.recolorGreenDominantPixels(392, SecondCrystalCountStep.field_h.field_l - 4, -122, 64, 436, 7 * SecondCrystalCountStep.field_h.field_u / 12);
            }
            stackIn_65_0 = ClientServicesAndAudioState.field_a;
            stackIn_65_1 = -1;
            stackIn_66_2 = (AwtRasterBuffer.field_f.field_c == 1);
            FallingTileEntity.drawMembershipButtonBackdrop(stackIn_65_0, stackIn_65_1, stackIn_66_2, CipherPacketBuffer.field_q);
          }
          if (null != DisplayNameSelectionPanel.field_H) {
            var1_int = 357 - DisplayNameSelectionPanel.field_H.field_o / 2;
            DisplayNameSelectionPanel.field_H.draw(-DisplayNameSelectionPanel.field_H.field_n + 269, var1_int);
            FullscreenNoticeType.field_a.draw(586, var1_int);
            if (var1_int < IsaacRandom.field_h &&
              DisplayNameSelectionPanel.field_H.field_u + var1_int > IsaacRandom.field_h) {
              var2Lifetime5 = 40 + (40 * ProxyAuthenticationRequiredException.lookupFixedPointCosine(2047, LevelLostEntrancePhase.field_g << 4) >> 16);
              if (var2Lifetime5 <= 0) {
                AccountFormValue.drawMembershipScreenshotPreview(false);
                NetworkArchiveRequest.field_v[FrontendMenu.field_a].draw(269, 340);
                return;
              }
              if (ScoreModifierCountStep.field_i > 269 - DisplayNameSelectionPanel.field_H.field_l &&
                ScoreModifierCountStep.field_i < 269) {
                DisplayNameSelectionPanel.field_H.drawAdditive(269 - (DisplayNameSelectionPanel.field_H.field_n + 1), var1_int - 1, var2Lifetime5);
                DisplayNameSelectionPanel.field_H.drawAdditive(-DisplayNameSelectionPanel.field_H.field_n + 270, var1_int - 1, var2Lifetime5);
                DisplayNameSelectionPanel.field_H.drawAdditive(-1 + (269 - DisplayNameSelectionPanel.field_H.field_n), var1_int + 1, var2Lifetime5);
                DisplayNameSelectionPanel.field_H.drawAdditive(-DisplayNameSelectionPanel.field_H.field_n + 269 + 1, 1 + var1_int, var2Lifetime5);
              } else {
                if (586 < ScoreModifierCountStep.field_i &&
                  DisplayNameSelectionPanel.field_H.field_l + 586 > ScoreModifierCountStep.field_i) {
                  FullscreenNoticeType.field_a.drawAdditive(585, -1 + var1_int, var2Lifetime5);
                  FullscreenNoticeType.field_a.drawAdditive(587, -1 + var1_int, var2Lifetime5);
                  FullscreenNoticeType.field_a.drawAdditive(585, 1 + var1_int, var2Lifetime5);
                  FullscreenNoticeType.field_a.drawAdditive(587, 1 + var1_int, var2Lifetime5);
                }
              }
            }
          }
          AccountFormValue.drawMembershipScreenshotPreview(false);
          NetworkArchiveRequest.field_v[FrontendMenu.field_a].draw(269, 340);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1_ref), "la.A(" + param0 + ')');
        }
    }

    static {
    }
}
