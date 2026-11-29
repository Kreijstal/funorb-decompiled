/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginProtocolState {
    static boolean field_a;
    static boolean field_b;
    static int[] field_c;

    final static void drawMembershipBenefitsScreen(int param0) {
        RuntimeException runtimeException = null;
        RgbSprite var1 = null;
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        String var5_ref_String = null;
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
        int[] var27 = null;
        int[] var28 = null;
        int[] var29 = null;
        int[] var30 = null;
        int stackIn_46_0;
        int stackIn_46_1;
        boolean stackIn_46_2;
        int stackIn_46_3;
        int stackIn_47_4 = 0;
        int stackIn_52_0 = 0;
        int stackIn_52_1 = 0;
        int stackIn_52_2 = 0;
        boolean stackIn_53_3;
        int stackIn_61_0 = 0;
        int stackIn_61_1 = 0;
        int stackIn_61_2 = 0;
        boolean stackIn_62_3;
        RuntimeException decompiledCaughtException = null;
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
        var10 = fleas.field_A ? 1 : 0;
        try {
          if (null != MembershipAssets.field_b &&
            MembershipAssets.field_b.ensureIndexLoaded((byte) -121) &&
            MembershipAssets.field_b.tryLoadGroupByName("benefits", -127) &&
            null != SecondaryNodeDeque.field_b &&
            SecondaryNodeDeque.field_b.ensureIndexLoaded((byte) -122) &&
            SecondaryNodeDeque.field_b.tryLoadGroupByName("benefits", -114)) {
            FireworkEmitter.field_b = TutorialHintText.loadFirstBitmapSpriteByName(252, MembershipAssets.field_b, "benefits", "headline");
            LoginMethodCookie.field_b = TutorialHintText.loadFirstBitmapSpriteByName(252, MembershipAssets.field_b, "benefits", "blurbpane");
            GameScoreTracker.field_c = TutorialHintText.loadFirstBitmapSpriteByName(252, MembershipAssets.field_b, "benefits", "button");
            ChatMessage.field_f = TutorialHintText.loadFirstBitmapSpriteByName(252, MembershipAssets.field_b, "benefits", "signup_text");
            LoginBufferState.field_c = TutorialHintText.loadFirstBitmapSpriteByName(252, MembershipAssets.field_b, "benefits", "menu_text");
            TooltipState.field_b = TutorialHintText.loadFirstBitmapSpriteByName(252, MembershipAssets.field_b, "benefits", "button_frame");
            MouseWheelInput.field_f = TutorialHintText.loadFirstBitmapSpriteByName(252, MembershipAssets.field_b, "benefits", "arrow");
            LevelProgressUpdate.field_k = (BitmapFont) ((Object) MembershipAssets.loadBinaryBitmapFontByName("benefits", MembershipAssets.field_b, "large_font", SecondaryNodeDeque.field_b, 32));
            DropTargetWidgetContainer.field_H = (BitmapFont) ((Object) MembershipAssets.loadBinaryBitmapFontByName("benefits", MembershipAssets.field_b, "small_font", SecondaryNodeDeque.field_b, 32));
            var27 = SoftwareRasterizer.field_a;
            var2 = SoftwareRasterizer.field_d;
            var3 = SoftwareRasterizer.field_k;
            SoftwareRasterizer.saveClip(Cp1252TextDecoder.field_c);
            var11 = new RgbSprite(4 + MouseWheelInput.field_f.field_w, 4 + MouseWheelInput.field_f.field_t);
            var11.bindAsRenderTarget();
            MouseWheelInput.field_f.drawGrayModulated(2, 2, SecondaryNodeDequeIterator.field_e);
            AlternateUsernameLoginCredentials.expandSpriteOutline(0, var11, var11.field_w, var11.field_t, 1, -122, 2, 0);
            MouseWheelInput.field_f = var11;
            TextHotspotBounds.field_o = MouseWheelInput.field_f.copyMirroredHorizontally();
            var12 = new RgbSprite(195, 221);
            var6 = var12.field_w / 2;
            var12.bindAsRenderTarget();
            LevelProgressUpdate.field_k.drawCentred(ModalDialog.substituteIndexedPlaceholders(IterableNodeHashTable.field_b, new String[]{TextLineMetrics.field_e}, true), var6, 40, 16777215, -1);
            DropTargetWidgetContainer.field_H.drawCentred(ModalDialog.substituteIndexedPlaceholders(ResizableModalDialog.field_Y, new String[]{TextLineMetrics.field_e}, true), var6, 60, 16777215, -1);
            LevelProgressUpdate.field_k.drawCentred(ModalDialog.substituteIndexedPlaceholders(NetworkGameClient.field_w, new String[]{GrowableIntArray.field_i}, true), var6, 110, 16777215, -1);
            DropTargetWidgetContainer.field_H.drawCentred(ModalDialog.substituteIndexedPlaceholders(CorrectedClock.field_i, new String[]{GrowableIntArray.field_i}, true), var6, 130, 16777215, -1);
            LevelProgressUpdate.field_k.drawCentred(MidiPcmStream.field_N, var6, 180, 16777215, -1);
            DropTargetWidgetContainer.field_H.drawCentred(Cp1252BufferSupport.field_b, var6, 200, 16777215, -1);
            AlternateUsernameLoginCredentials.expandSpriteOutline(0, var12, var12.field_w, var12.field_t, 1, -68, 3, 0);
            LoginMethodCookie.field_b.bindAsRenderTarget();
            var12.draw(-LoginMethodCookie.field_b.field_q + 18, 241 - LoginMethodCookie.field_b.field_v);
            for (var7 = 0; var7 < BeveledMenuButton.field_u.length; var7++) {
              ArchiveLoadProgress.field_h[var7].bindAsRenderTarget();
              DropTargetWidgetContainer.field_H.drawParagraph(BeveledMenuButton.field_u[var7], 3, 3, -6 + ArchiveLoadProgress.field_h[var7].field_w, -6 + ArchiveLoadProgress.field_h[var7].field_t, SecondaryNodeDequeIterator.field_e, -1, 1, 1, DropTargetWidgetContainer.field_H.field_H + DropTargetWidgetContainer.field_H.field_K);
              AlternateUsernameLoginCredentials.expandSpriteOutline(0, ArchiveLoadProgress.field_h[var7], ArchiveLoadProgress.field_h[var7].field_w, ArchiveLoadProgress.field_h[var7].field_t, 1, -121, 3, 0);
            }
            BeveledMenuButton.field_u = null;
            PendingGameDataQuery.field_i = ChatMessage.field_f.copy();
            PendingGameDataQuery.field_i.bindAsRenderTarget();
            FireworkBurst.tintGreenPixelsAmber(0, 64, SoftwareRasterizer.field_d, 0, SoftwareRasterizer.field_k * 2 / 3, 1067);
            SoftwareRasterizer.setRasterBuffer(var27, var2, var3);
            SoftwareRasterizer.restoreClip(Cp1252TextDecoder.field_c);
            MembershipAssets.field_b = null;
            GzipDecompressor.field_e = (GameScoreTracker.field_c.field_t - TooltipState.field_b.field_t) / 2 + 390;
            PasswordTextPainter.field_w = (GameScoreTracker.field_c.field_w - TooltipState.field_b.field_w) / 2 + 434;
            DelayedInboundPacket.field_l = (-TooltipState.field_b.field_w + GameScoreTracker.field_c.field_w) / 2 + 231;
            EmailLoginCredentials.field_o = 390 + (GameScoreTracker.field_c.field_t - TooltipState.field_b.field_t) / 2;
          }
          if (null == GameAppletShell.field_b) {
            return;
          }
          if (GameAudioResources.field_g != null &&
            null != LevelProgressUpdate.field_k) {
            var28 = SoftwareRasterizer.field_a;
            var2Lifetime1 = SoftwareRasterizer.field_d;
            var3Lifetime1 = SoftwareRasterizer.field_k;
            SoftwareRasterizer.saveClip(Cp1252TextDecoder.field_c);
            var14 = ModalDialog.substituteIndexedPlaceholders(StatefulWidgetPainter.field_q, new String[]{SoundCache.field_g[FriendNameIndex.field_d]}, true);
            var5 = LevelProgressUpdate.field_k.maxLineWidth(var14, WhirlpoolHasher.field_m);
            var6Lifetime1 = LevelProgressUpdate.field_k.textHeight(var14, WhirlpoolHasher.field_m, LevelProgressUpdate.field_k.field_K + LevelProgressUpdate.field_k.field_H);
            var7Lifetime1 = MidiPcmStream.field_V + (WhirlpoolHasher.field_m - var5) / 2;
            var5 += 6;
            var8 = (-var6Lifetime1 + HighscoreSubmission.field_l) / 2 + IterableNodeHashTable.field_i;
            var7Lifetime1 -= 3;
            var6Lifetime1 += 6;
            if (0 > var7Lifetime1) {
              var9_int = -var7Lifetime1;
              GameAudioResources.field_g.field_x = GameAudioResources.field_g.field_x + var9_int * 2;
              GameAudioResources.field_g.field_q = GameAudioResources.field_g.field_q + var9_int;
              var7Lifetime1 = var7Lifetime1 + var9_int;
              MidiPcmStream.field_V = MidiPcmStream.field_V + var9_int;
              var5 = var5 + var9_int * 2;
              QuickChatPhraseDefinition.field_q = QuickChatPhraseDefinition.field_q - var9_int;
            }
            var8 -= 3;
            if (GameAudioResources.field_g.field_x < var5 + var7Lifetime1) {
              var9_intLifetime1 = -GameAudioResources.field_g.field_x + var5 + var7Lifetime1;
              MidiPcmStream.field_V = MidiPcmStream.field_V + var9_intLifetime1;
              GameAudioResources.field_g.field_x = GameAudioResources.field_g.field_x + 2 * var9_intLifetime1;
              var5 = var5 + var9_intLifetime1 * 2;
              var7Lifetime1 = var7Lifetime1 + var9_intLifetime1;
              QuickChatPhraseDefinition.field_q = QuickChatPhraseDefinition.field_q - var9_intLifetime1;
              GameAudioResources.field_g.field_q = GameAudioResources.field_g.field_q + var9_intLifetime1;
            }
            if (var8 < 0) {
              var9_intLifetime2 = -var8;
              GameAudioResources.field_g.field_r = GameAudioResources.field_g.field_r + var9_intLifetime2 * 2;
              GameAudioResources.field_g.field_v = GameAudioResources.field_g.field_v + var9_intLifetime2;
              GameMenuController.field_d = GameMenuController.field_d - var9_intLifetime2;
              IterableNodeHashTable.field_i = IterableNodeHashTable.field_i + var9_intLifetime2;
              var6Lifetime1 = var6Lifetime1 + var9_intLifetime2 * 2;
              var8 = var8 + var9_intLifetime2;
            }
            if (GameAudioResources.field_g.field_r < var8 + var6Lifetime1) {
              var9_intLifetime3 = var6Lifetime1 + (var8 - GameAudioResources.field_g.field_r);
              GameAudioResources.field_g.field_v = GameAudioResources.field_g.field_v + var9_intLifetime3;
              var6Lifetime1 = var6Lifetime1 + var9_intLifetime3 * 2;
              var8 = var8 + var9_intLifetime3;
              GameMenuController.field_d = GameMenuController.field_d - var9_intLifetime3;
              IterableNodeHashTable.field_i = IterableNodeHashTable.field_i + var9_intLifetime3;
              GameAudioResources.field_g.field_r = GameAudioResources.field_g.field_r + var9_intLifetime3 * 2;
            }
            GameAudioResources.field_g.normalizeCanvas();
            var9 = new RgbSprite(GameAudioResources.field_g.field_x, GameAudioResources.field_g.field_r);
            var9.bindAsRenderTarget();
            LevelProgressUpdate.field_k.drawParagraph(var14, MidiPcmStream.field_V, IterableNodeHashTable.field_i, WhirlpoolHasher.field_m, HighscoreSubmission.field_l, 16777215, -1, 1, 1, LevelProgressUpdate.field_k.field_H + LevelProgressUpdate.field_k.field_K);
            AlternateUsernameLoginCredentials.expandSpriteOutline(0, var9, var9.field_x, var9.field_r, 1, -14, 3, 0);
            GameAudioResources.field_g.bindAsRenderTarget();
            var9.draw(0, 0);
            ArchiveSourceManager.field_f = new RgbSprite(640, 480);
            ArchiveSourceManager.field_f.bindAsRenderTarget();
            GameAudioResources.field_g.drawRotated(QuickChatPhraseDefinition.field_q + (GameAudioResources.field_g.field_x >> 1), (GameAudioResources.field_g.field_r >> 1) + GameMenuController.field_d, LevelDefinition.field_d, 4096);
            GameAudioResources.field_g = null;
            ArchiveSourceManager.field_f.trimTransparentBorders();
            SoftwareRasterizer.setRasterBuffer(var28, var2Lifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(Cp1252TextDecoder.field_c);
          }
          if (DualLinkNode.field_k != null &&
            DropTargetWidgetContainer.field_H != null) {
            var29 = SoftwareRasterizer.field_a;
            var2Lifetime2 = SoftwareRasterizer.field_d;
            var3Lifetime2 = SoftwareRasterizer.field_k;
            SoftwareRasterizer.saveClip(Cp1252TextDecoder.field_c);
            var16 = new RgbSprite(412, 43);
            var5_ref_String = ModalDialog.substituteIndexedPlaceholders(NetworkArchiveRequest.field_B, new String[]{DualLinkNode.field_k}, true);
            DualLinkNode.field_k = null;
            var16.bindAsRenderTarget();
            DropTargetWidgetContainer.field_H.drawParagraph(var5_ref_String, 3, 3, var16.field_w - 6, var16.field_t - 6, 16777215, -1, 0, 1, DropTargetWidgetContainer.field_H.field_H + DropTargetWidgetContainer.field_H.field_K);
            AlternateUsernameLoginCredentials.expandSpriteOutline(0, var16, var16.field_w, var16.field_t, 1, -27, 3, 0);
            GameAppletShell.field_b.bindAsRenderTarget();
            var16.draw(199 - GameAppletShell.field_b.field_q, 83 - GameAppletShell.field_b.field_v);
            SoftwareRasterizer.setRasterBuffer(var29, var2Lifetime2, var3Lifetime2);
            SoftwareRasterizer.restoreClip(Cp1252TextDecoder.field_c);
          }
          if (ArchiveRequest.field_s != null &&
            DropTargetWidgetContainer.field_H != null) {
            var30 = SoftwareRasterizer.field_a;
            var2Lifetime3 = SoftwareRasterizer.field_d;
            var3Lifetime3 = SoftwareRasterizer.field_k;
            SoftwareRasterizer.saveClip(Cp1252TextDecoder.field_c);
            var4 = DropTargetWidgetContainer.field_H.maxLineWidth(ContextualRuntimeException.field_d, 640) + 6;
            var5Lifetime1 = var4 + ArchiveRequest.field_s.field_x + 20;
            var6Lifetime2 = -(var5Lifetime1 / 2) + 427;
            var7Lifetime2 = 20 + (ArchiveRequest.field_s.field_x + var6Lifetime2);
            GameAppletShell.field_b.bindAsRenderTarget();
            DropTargetWidgetContainer.field_H.drawString(ContextualRuntimeException.field_d, -GameAppletShell.field_b.field_q + var7Lifetime2, DropTargetWidgetContainer.field_H.field_K + DropTargetWidgetContainer.field_H.field_H + (-GameAppletShell.field_b.field_v + 155), 16777215, -1);
            AlternateUsernameLoginCredentials.expandSpriteOutline(-GameAppletShell.field_b.field_q + (var7Lifetime2 - 4), GameAppletShell.field_b, var4, 50, 1, -90, 3, 155 - GameAppletShell.field_b.field_v);
            var8Lifetime1 = -((-DropTargetWidgetContainer.field_H.field_K + (-DropTargetWidgetContainer.field_H.field_H - 3) + ArchiveRequest.field_s.field_r) / 2) + 155 - GameAppletShell.field_b.field_v;
            ArchiveRequest.field_s.draw(var6Lifetime2 - GameAppletShell.field_b.field_q, var8Lifetime1);
            SoftwareRasterizer.setRasterBuffer(var30, var2Lifetime3, var3Lifetime3);
            SoftwareRasterizer.restoreClip(Cp1252TextDecoder.field_c);
            ArchiveRequest.field_s = null;
          }
          SoftwareRasterizer.saveClip(Cp1252TextDecoder.field_c);
          SoftwareRasterizer.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, LevelProgressRequest.field_j, GameAudioResources.field_i);
          SoftwareRasterizer.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, LevelProgressRequest.field_j, GameAudioResources.field_i);
          if (null != FireworkEmitter.field_b) {
            FireworkEmitter.field_b.draw(0, 0);
          }
          if (LoginMethodCookie.field_b != null) {
            LoginMethodCookie.field_b.draw(0, 0);
          }
          GameAppletShell.field_b.draw(0, 0);
          if (null != ArchiveSourceManager.field_f) {
            ArchiveSourceManager.field_f.draw(0, 0);
          }
          if (null != GameScoreTracker.field_c &&
            TooltipState.field_b != null) {
            GameScoreTracker.field_c.draw(231, 390);
            var1 = ChatMessage.field_f;
            if (LoginPanel.field_G.field_k == 0) {
              var1 = PendingGameDataQuery.field_i;
            }
            var1.draw(0, 0);
            stackIn_46_0 = 40;
            stackIn_46_1 = 40;
            stackIn_46_2 = false;
            stackIn_46_3 = SecondaryNodeQueue.field_b;
            if (LoginPanel.field_G.field_k != 0) {
              stackIn_47_4 = 3;
            } else {
              stackIn_47_4 = 4;
            }
            var2Lifetime4 = stackIn_46_0 + (stackIn_46_1 * WidgetTheme.lookupFixedPointSine(stackIn_46_2, stackIn_46_3 << stackIn_47_4) >> 16);
            if (var2Lifetime4 > 0) {
              GameScoreTracker.field_c.drawAdditive(230, 389, var2Lifetime4);
              GameScoreTracker.field_c.drawAdditive(232, 389, var2Lifetime4);
              GameScoreTracker.field_c.drawAdditive(232, 391, var2Lifetime4);
              GameScoreTracker.field_c.drawAdditive(230, 391, var2Lifetime4);
              var1.drawAdditive(1, 1, var2Lifetime4);
              var1.drawAdditive(-1, 1, var2Lifetime4);
              var1.drawAdditive(1, -1, var2Lifetime4);
              var1.drawAdditive(-1, -1, var2Lifetime4);
            }
            stackIn_52_0 = -40;
            stackIn_52_1 = GzipDecompressor.field_e;
            stackIn_52_2 = DelayedInboundPacket.field_l;
            stackIn_53_3 = (LoginPanel.field_G.field_k == 0);
            BufferedRandomAccessFile.drawMembershipButton(stackIn_52_0, stackIn_52_1, stackIn_52_2, stackIn_53_3);
          }
          if (null != GameScoreTracker.field_c &&
            null != TooltipState.field_b) {
            GameScoreTracker.field_c.draw(434, 390);
            LoginBufferState.field_c.draw(0, 0);
            if (LoginPanel.field_G.field_k == 1) {
              FireworkBurst.tintGreenPixelsAmber(392, 64, GameScoreTracker.field_c.field_w - 4, 436, 7 * GameScoreTracker.field_c.field_t / 12, 1067);
            }
            stackIn_61_0 = -40;
            stackIn_61_1 = EmailLoginCredentials.field_o;
            stackIn_61_2 = PasswordTextPainter.field_w;
            stackIn_62_3 = (LoginPanel.field_G.field_k == 1);
            BufferedRandomAccessFile.drawMembershipButton(stackIn_61_0, stackIn_61_1, stackIn_61_2, stackIn_62_3);
          }
          if (MouseWheelInput.field_f != null) {
            var1_int = 357 - MouseWheelInput.field_f.field_r / 2;
            MouseWheelInput.field_f.draw(-MouseWheelInput.field_f.field_x + 269, var1_int);
            TextHotspotBounds.field_o.draw(586, var1_int);
            if (LoginCredentials.field_b > var1_int &&
              LoginCredentials.field_b < MouseWheelInput.field_f.field_t + var1_int) {
              var2Lifetime5 = (40 * WidgetTheme.lookupFixedPointSine(false, SecondaryNodeQueue.field_b << 4) >> 16) + 40;
              if (var2Lifetime5 > 0) {
                if (269 - MouseWheelInput.field_f.field_w < WeightedLruCache.field_f &&
                  WeightedLruCache.field_f < 269) {
                  MouseWheelInput.field_f.drawAdditive(269 - (MouseWheelInput.field_f.field_x + 1), var1_int - 1, var2Lifetime5);
                  MouseWheelInput.field_f.drawAdditive(1 + (-MouseWheelInput.field_f.field_x + 269), -1 + var1_int, var2Lifetime5);
                  MouseWheelInput.field_f.drawAdditive(-MouseWheelInput.field_f.field_x + 268, 1 + var1_int, var2Lifetime5);
                  MouseWheelInput.field_f.drawAdditive(1 + (-MouseWheelInput.field_f.field_x + 269), var1_int + 1, var2Lifetime5);
                } else {
                  if (WeightedLruCache.field_f > 586 &&
                    WeightedLruCache.field_f < 586 + MouseWheelInput.field_f.field_w) {
                    TextHotspotBounds.field_o.drawAdditive(585, var1_int - 1, var2Lifetime5);
                    TextHotspotBounds.field_o.drawAdditive(587, var1_int - 1, var2Lifetime5);
                    TextHotspotBounds.field_o.drawAdditive(585, 1 + var1_int, var2Lifetime5);
                    TextHotspotBounds.field_o.drawAdditive(587, 1 + var1_int, var2Lifetime5);
                  }
                }
              }
            }
          }
          HighscorePlayerEntry.drawBenefitsScreenshotPreview(198);
          if (param0 > -110) {
            return;
          }
          ArchiveLoadProgress.field_h[LevelProgressUpdate.field_o].draw(269, 340);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ed.E(" + param0 + ')');
        }
    }

    final static AwardListRequest requestSavedAwards(int param0, int param1) {
        AwardListRequest var2 = new AwardListRequest();
        if (param0 != 16777215) {
          LoginProtocolState.drawMembershipBenefitsScreen(18);
        }
        EmailLoginCredentials.field_i.addLast(false, var2);
        AwardListRequests.writeAwardListRequest(param1, 1);
        return var2;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 20760) {
          LoginProtocolState.clearStaticReferences(124);
        }
        field_c = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final boolean acceptsGameConnectionTraffic(int param0) {
        boolean stackIn_8_0 = false;
        if (param0 != 0) {
          return false;
        }
        stackIn_8_0 = (this == ArchiveRequest.field_w) || (this == HighscoreTableRequest.field_r) || (this == QuickChatParameterType.field_b);
        return stackIn_8_0;
    }

    final static void loadStartupFinalFrameSlices(ResourceArchive param0, byte param1) {
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = 0;
        try {
          var2 = new RgbSprite(param0.getFileByName(0, "", "final_frame.jpg"), (java.awt.Component) ((Object) AppletCanvasState.field_e));
          var3 = var2.field_w;
          var4 = var2.field_t;
          IntrusiveDequeCursor.saveCurrentRasterState(-66);
          MenuSelectionInput.field_e = new RgbSprite(var3, 3 * var4 / 4);
          MenuSelectionInput.field_e.bindAsRenderTarget();
          var2.drawOpaque(0, 0);
          FleaHorizontalMotionState.field_f = new RgbSprite(var3, -MenuSelectionInput.field_e.field_t + var4);
          FleaHorizontalMotionState.field_f.bindAsRenderTarget();
          var2.drawOpaque(0, -MenuSelectionInput.field_e.field_t);
          if (param1 >= -27) {
            field_b = false;
          }
          FleaHorizontalMotionState.field_f.field_v = MenuSelectionInput.field_e.field_t;
          AwardListRequest.restoreSavedRasterState(-100);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ed.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_c = new int[1024];
    }
}
