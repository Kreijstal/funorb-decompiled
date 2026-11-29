/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveDeque {
    static int field_b;
    static ResourceArchive field_a;
    static int field_f;
    static String[] field_d;
    IntrusiveNode sentinel;
    private IntrusiveNode cursor;

    final IntrusiveNode pollFirst(byte param0) {
        int var2 = 46 / ((param0 + 1) / 60);
        IntrusiveNode var3 = this.sentinel.next;
        if (var3 != this.sentinel) {
          var3.unlink(true);
          return var3;
        }
        return null;
    }

    final IntrusiveNode next(int param0) {
        IntrusiveNode var2 = this.cursor;
        if (var2 != this.sentinel) {
          if (param0 != -270) {
            field_b = 98;
          }
          this.cursor = var2.next;
          return var2;
        }
        this.cursor = null;
        return null;
    }

    final void addLast(IntrusiveNode param0, int param1) {
        try {
          if (param0.previous != null) {
            param0.unlink(true);
          }
          param0.previous = this.sentinel.previous;
          param0.next = this.sentinel;
          if (param1 > -34) {
            field_f = 42;
          }
          param0.previous.next = param0;
          param0.next.previous = param0;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "sl.N(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_d = null;
        field_a = null;
        if (param0 != 25840) {
          field_b = 58;
        }
    }

    final IntrusiveNode first(byte param0) {
        int var3 = 29 / ((52 - param0) / 51);
        IntrusiveNode var2 = this.sentinel.next;
        if (var2 != this.sentinel) {
          this.cursor = var2.next;
          return var2;
        }
        this.cursor = null;
        return null;
    }

    final static void drawMembershipBenefits(boolean param0) {
        Sprite var1 = null;
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        Sprite var9 = null;
        int var10 = 0;
        Sprite var11 = null;
        Sprite var12 = null;
        String var14 = null;
        Sprite var16 = null;
        String var17 = null;
        int[] var28 = null;
        int[] var29 = null;
        int[] var30 = null;
        int[] var31 = null;
        int stackIn_52_0 = 0;
        int stackIn_52_1 = 0;
        int stackIn_52_2 = 0;
        int stackIn_53_3 = 0;
        boolean stackIn_59_0 = false;
        boolean stackIn_68_0 = false;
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
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0) {
            IntrusiveDeque.setTooltipAnchorPosition(92, 123, -107);
          }
          if (IterableNodeHashTable.field_c != null &&
            IterableNodeHashTable.field_c.ensureIndexLoaded(-7957) &&
            IterableNodeHashTable.field_c.tryLoadGroupByName(5, "benefits") &&
            null != QuickChatPhraseArchive.field_a &&
            QuickChatPhraseArchive.field_a.ensureIndexLoaded(-7957) &&
            QuickChatPhraseArchive.field_a.tryLoadGroupByName(5, "benefits")) {
            IntrusiveNode.field_b = ContactEntry.loadRgbSpriteByName("benefits", "headline", IterableNodeHashTable.field_c, 0);
            LinkTextRenderer.field_e = ContactEntry.loadRgbSpriteByName("benefits", "blurbpane", IterableNodeHashTable.field_c, 0);
            NodeHashTableIterator.field_b = ContactEntry.loadRgbSpriteByName("benefits", "button", IterableNodeHashTable.field_c, 0);
            GzipDecoder.field_b = ContactEntry.loadRgbSpriteByName("benefits", "signup_text", IterableNodeHashTable.field_c, 0);
            SocketConnector.field_h = ContactEntry.loadRgbSpriteByName("benefits", "menu_text", IterableNodeHashTable.field_c, 0);
            BenefitsAndTileCollisionState.field_e = ContactEntry.loadRgbSpriteByName("benefits", "button_frame", IterableNodeHashTable.field_c, 0);
            BenefitsAndLoginState.field_e = ContactEntry.loadRgbSpriteByName("benefits", "arrow", IterableNodeHashTable.field_c, 0);
            ValidationStatusIcon.field_R = (BitmapFont) ((Object) FullscreenFocusCanvas.loadBitmapFontByArchiveName(IterableNodeHashTable.field_c, QuickChatPhraseArchive.field_a, "benefits", "large_font", false));
            StripedProgressWidget.field_G = (BitmapFont) ((Object) FullscreenFocusCanvas.loadBitmapFontByArchiveName(IterableNodeHashTable.field_c, QuickChatPhraseArchive.field_a, "benefits", "small_font", false));
            var28 = SoftwareRasterizer.pixels;
            var2 = SoftwareRasterizer.width;
            var3 = SoftwareRasterizer.height;
            SoftwareRasterizer.saveClip(PacketDiagnostics.field_c);
            var11 = new Sprite(4 + BenefitsAndLoginState.field_e.storedWidth, BenefitsAndLoginState.field_e.storedHeight + 4);
            var11.bindAsRenderTarget();
            BenefitsAndLoginState.field_e.drawTinted(2, 2, EmailAvailabilityResult.field_h);
            GuestPlayConfirmationForm.expandSpriteOutline(var11.storedWidth, 0, 4, var11.storedHeight, 2, var11, 0, 1);
            BenefitsAndLoginState.field_e = var11;
            ValidationStatusWidget.field_ab = BenefitsAndLoginState.field_e.copyMirroredHorizontally();
            var12 = new Sprite(195, 221);
            var6 = var12.storedWidth / 2;
            var12.bindAsRenderTarget();
            ValidationStatusIcon.field_R.drawCentred(ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{WidgetStyleProperties.field_db}, 0, ReflectionCheckRequest.field_v), var6, 40, 16777215, -1);
            StripedProgressWidget.field_G.drawCentred(ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{WidgetStyleProperties.field_db}, 0, FrameTimer.field_d), var6, 60, 16777215, -1);
            ValidationStatusIcon.field_R.drawCentred(ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{LevelEntity.field_J}, 0, ConfirmedEmailAvailabilityValidator.field_t), var6, 110, 16777215, -1);
            StripedProgressWidget.field_G.drawCentred(ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{LevelEntity.field_J}, 0, CachedArchiveSource.field_n), var6, 130, 16777215, -1);
            ValidationStatusIcon.field_R.drawCentred(BenefitsAndTileCollisionState.field_m, var6, 180, 16777215, -1);
            StripedProgressWidget.field_G.drawCentred(IntHashTable.field_b, var6, 200, 16777215, -1);
            GuestPlayConfirmationForm.expandSpriteOutline(var12.storedWidth, 0, 4, var12.storedHeight, 3, var12, 0, 1);
            LinkTextRenderer.field_e.bindAsRenderTarget();
            var12.drawTransparent(-LinkTextRenderer.field_e.offsetX + 18, -LinkTextRenderer.field_e.offsetY + 241);
            for (var7 = 0; LoginMethodPreference.field_g.length > var7; var7++) {
              SecondaryNodeDeque.field_i[var7].bindAsRenderTarget();
              StripedProgressWidget.field_G.drawParagraph(LoginMethodPreference.field_g[var7], 3, 3, SecondaryNodeDeque.field_i[var7].storedWidth - 6, SecondaryNodeDeque.field_i[var7].storedHeight - 6, EmailAvailabilityResult.field_h, -1, 1, 1, StripedProgressWidget.field_G.field_x + StripedProgressWidget.field_G.field_K);
              GuestPlayConfirmationForm.expandSpriteOutline(SecondaryNodeDeque.field_i[var7].storedWidth, 0, 4, SecondaryNodeDeque.field_i[var7].storedHeight, 3, SecondaryNodeDeque.field_i[var7], 0, 1);
            }
            LoginMethodPreference.field_g = null;
            AccountRegistrationPanel.field_R = GzipDecoder.field_b.copy();
            AccountRegistrationPanel.field_R.bindAsRenderTarget();
            DualLinkNodeDeque.recolorGreenDominantPixels(SoftwareRasterizer.width, 2 * SoftwareRasterizer.height / 3, 64, 4, 0, 0);
            SoftwareRasterizer.setTarget(var28, var2, var3);
            SoftwareRasterizer.restoreClip(PacketDiagnostics.field_c);
            DualLinkNodeDeque.field_a = 390 + (-BenefitsAndTileCollisionState.field_e.storedHeight + NodeHashTableIterator.field_b.storedHeight) / 2;
            RankingAndTowerRenderState.field_b = (NodeHashTableIterator.field_b.storedWidth - BenefitsAndTileCollisionState.field_e.storedWidth) / 2 + 231;
            IterableNodeHashTable.field_c = null;
            BenefitsAndVictoryAssets.field_e = (-BenefitsAndTileCollisionState.field_e.storedWidth + NodeHashTableIterator.field_b.storedWidth) / 2 + 434;
            TowerEntityRenderState.field_i = 390 + (NodeHashTableIterator.field_b.storedHeight - BenefitsAndTileCollisionState.field_e.storedHeight) / 2;
          }
          if (ResourceArchive.field_f == null) {
            return;
          }
          if (RosterEntryAndVolumeSupport.field_d != null &&
            ValidationStatusIcon.field_R != null) {
            var29 = SoftwareRasterizer.pixels;
            var2Lifetime1 = SoftwareRasterizer.width;
            var3Lifetime1 = SoftwareRasterizer.height;
            SoftwareRasterizer.saveClip(PacketDiagnostics.field_c);
            var14 = ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{FrameTimingAndBossAssets.field_g[CachedArchiveSource.field_A]}, 0, ClientException.field_f);
            var5 = ValidationStatusIcon.field_R.maxLineWidth(var14, IterableNodeHashTable.field_f);
            var6Lifetime1 = ValidationStatusIcon.field_R.textHeight(var14, IterableNodeHashTable.field_f, ValidationStatusIcon.field_R.field_K + ValidationStatusIcon.field_R.field_x);
            var7Lifetime1 = (IterableNodeHashTable.field_f - var5) / 2 + ModalDialogHost.field_J;
            var5 += 6;
            var7Lifetime1 -= 3;
            var8 = RosterEntryAndVolumeSupport.field_k + (GameProgressAndPlayerNameSupport.field_b - var6Lifetime1) / 2;
            if (var7Lifetime1 < 0) {
              var9_int = -var7Lifetime1;
              RosterEntryAndVolumeSupport.field_d.fullWidth = RosterEntryAndVolumeSupport.field_d.fullWidth + var9_int * 2;
              RosterEntryAndVolumeSupport.field_d.offsetX = RosterEntryAndVolumeSupport.field_d.offsetX + var9_int;
              var7Lifetime1 = var7Lifetime1 + var9_int;
              var5 = var5 + var9_int * 2;
              ModalDialogHost.field_J = ModalDialogHost.field_J + var9_int;
              MenuSelectionInput.field_f = MenuSelectionInput.field_f - var9_int;
            }
            var8 -= 3;
            var6Lifetime1 += 6;
            if (RosterEntryAndVolumeSupport.field_d.fullWidth < var5 + var7Lifetime1) {
              var9_intLifetime1 = -RosterEntryAndVolumeSupport.field_d.fullWidth + (var5 + var7Lifetime1);
              MenuSelectionInput.field_f = MenuSelectionInput.field_f - var9_intLifetime1;
              RosterEntryAndVolumeSupport.field_d.fullWidth = RosterEntryAndVolumeSupport.field_d.fullWidth + 2 * var9_intLifetime1;
              var7Lifetime1 = var7Lifetime1 + var9_intLifetime1;
              ModalDialogHost.field_J = ModalDialogHost.field_J + var9_intLifetime1;
              RosterEntryAndVolumeSupport.field_d.offsetX = RosterEntryAndVolumeSupport.field_d.offsetX + var9_intLifetime1;
              var5 = var5 + var9_intLifetime1 * 2;
            }
            if (var8 < 0) {
              var9_intLifetime2 = -var8;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime2;
              RosterEntryAndVolumeSupport.field_d.offsetY = RosterEntryAndVolumeSupport.field_d.offsetY + var9_intLifetime2;
              RosterEntryAndVolumeSupport.field_d.fullHeight = RosterEntryAndVolumeSupport.field_d.fullHeight + var9_intLifetime2 * 2;
              RosterEntryAndVolumeSupport.field_k = RosterEntryAndVolumeSupport.field_k + var9_intLifetime2;
              var8 = var8 + var9_intLifetime2;
              PasswordValidator.field_t = PasswordValidator.field_t - var9_intLifetime2;
            }
            if (RosterEntryAndVolumeSupport.field_d.fullHeight < var6Lifetime1 + var8) {
              var9_intLifetime3 = var8 + (var6Lifetime1 - RosterEntryAndVolumeSupport.field_d.fullHeight);
              RosterEntryAndVolumeSupport.field_d.offsetY = RosterEntryAndVolumeSupport.field_d.offsetY + var9_intLifetime3;
              RosterEntryAndVolumeSupport.field_d.fullHeight = RosterEntryAndVolumeSupport.field_d.fullHeight + 2 * var9_intLifetime3;
              var8 = var8 + var9_intLifetime3;
              PasswordValidator.field_t = PasswordValidator.field_t - var9_intLifetime3;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime3;
              RosterEntryAndVolumeSupport.field_k = RosterEntryAndVolumeSupport.field_k + var9_intLifetime3;
            }
            RosterEntryAndVolumeSupport.field_d.normalizeCanvas();
            var9 = new Sprite(RosterEntryAndVolumeSupport.field_d.fullWidth, RosterEntryAndVolumeSupport.field_d.fullHeight);
            var9.bindAsRenderTarget();
            ValidationStatusIcon.field_R.drawParagraph(var14, ModalDialogHost.field_J, RosterEntryAndVolumeSupport.field_k, IterableNodeHashTable.field_f, GameProgressAndPlayerNameSupport.field_b, 16777215, -1, 1, 1, ValidationStatusIcon.field_R.field_x + ValidationStatusIcon.field_R.field_K);
            GuestPlayConfirmationForm.expandSpriteOutline(var9.fullWidth, 0, 4, var9.fullHeight, 3, var9, 0, 1);
            RosterEntryAndVolumeSupport.field_d.bindAsRenderTarget();
            var9.drawTransparent(0, 0);
            GameConnectionState.field_c = new Sprite(640, 480);
            GameConnectionState.field_c.bindAsRenderTarget();
            RosterEntryAndVolumeSupport.field_d.drawRotated(MenuSelectionInput.field_f + (RosterEntryAndVolumeSupport.field_d.fullWidth >> 1), (RosterEntryAndVolumeSupport.field_d.fullHeight >> 1) + PasswordValidator.field_t, ImageProducerRasterBuffer.field_u, 4096);
            RosterEntryAndVolumeSupport.field_d = null;
            GameConnectionState.field_c.trimTransparentBorders();
            SoftwareRasterizer.setTarget(var29, var2Lifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(PacketDiagnostics.field_c);
          }
          if (null != TextHotspotBounds.field_l &&
            StripedProgressWidget.field_G != null) {
            var30 = SoftwareRasterizer.pixels;
            var2Lifetime2 = SoftwareRasterizer.width;
            var3Lifetime2 = SoftwareRasterizer.height;
            SoftwareRasterizer.saveClip(PacketDiagnostics.field_c);
            var16 = new Sprite(412, 43);
            var17 = ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{TextHotspotBounds.field_l}, 0, DualLinkNode.field_n);
            TextHotspotBounds.field_l = null;
            var16.bindAsRenderTarget();
            StripedProgressWidget.field_G.drawParagraph(var17, 3, 3, var16.storedWidth - 6, var16.storedHeight - 6, 16777215, -1, 0, 1, StripedProgressWidget.field_G.field_K + StripedProgressWidget.field_G.field_x);
            GuestPlayConfirmationForm.expandSpriteOutline(var16.storedWidth, 0, 4, var16.storedHeight, 3, var16, 0, 1);
            ResourceArchive.field_f.bindAsRenderTarget();
            var16.drawTransparent(199 - ResourceArchive.field_f.offsetX, 83 - ResourceArchive.field_f.offsetY);
            SoftwareRasterizer.setTarget(var30, var2Lifetime2, var3Lifetime2);
            SoftwareRasterizer.restoreClip(PacketDiagnostics.field_c);
          }
          if (ProxySocketConnector.field_m != null &&
            null != StripedProgressWidget.field_G) {
            var31 = SoftwareRasterizer.pixels;
            var2Lifetime3 = SoftwareRasterizer.width;
            var3Lifetime3 = SoftwareRasterizer.height;
            SoftwareRasterizer.saveClip(PacketDiagnostics.field_c);
            var4 = StripedProgressWidget.field_G.maxLineWidth(ImageProducerRasterBuffer.field_r, 640) + 6;
            var5Lifetime1 = var4 + (ProxySocketConnector.field_m.fullWidth + 20);
            var6Lifetime2 = -(var5Lifetime1 / 2) + 427;
            var7Lifetime2 = 20 + (var6Lifetime2 + ProxySocketConnector.field_m.fullWidth);
            ResourceArchive.field_f.bindAsRenderTarget();
            StripedProgressWidget.field_G.drawString(ImageProducerRasterBuffer.field_r, -ResourceArchive.field_f.offsetX + var7Lifetime2, StripedProgressWidget.field_G.field_x + (155 - ResourceArchive.field_f.offsetY + StripedProgressWidget.field_G.field_K), 16777215, -1);
            GuestPlayConfirmationForm.expandSpriteOutline(var4, -ResourceArchive.field_f.offsetX + (var7Lifetime2 - 4), 4, 50, 3, ResourceArchive.field_f, -ResourceArchive.field_f.offsetY + 155, 1);
            var8Lifetime1 = -((ProxySocketConnector.field_m.fullHeight - (3 + StripedProgressWidget.field_G.field_x + StripedProgressWidget.field_G.field_K)) / 2) + (-ResourceArchive.field_f.offsetY + 155);
            ProxySocketConnector.field_m.drawTransparent(var6Lifetime2 - ResourceArchive.field_f.offsetX, var8Lifetime1);
            SoftwareRasterizer.setTarget(var31, var2Lifetime3, var3Lifetime3);
            SoftwareRasterizer.restoreClip(PacketDiagnostics.field_c);
            ProxySocketConnector.field_m = null;
          }
          SoftwareRasterizer.saveClip(PacketDiagnostics.field_c);
          SoftwareRasterizer.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, MatchingFieldValidator.field_u, TowerEntityAndLevelState.field_c);
          SoftwareRasterizer.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, MatchingFieldValidator.field_u, TowerEntityAndLevelState.field_c);
          if (IntrusiveNode.field_b != null) {
            IntrusiveNode.field_b.drawTransparent(0, 0);
          }
          if (null != LinkTextRenderer.field_e) {
            LinkTextRenderer.field_e.drawTransparent(0, 0);
          }
          ResourceArchive.field_f.drawTransparent(0, 0);
          if (GameConnectionState.field_c != null) {
            GameConnectionState.field_c.drawTransparent(0, 0);
          }
          if (null != NodeHashTableIterator.field_b &&
            null != BenefitsAndTileCollisionState.field_e) {
            NodeHashTableIterator.field_b.drawTransparent(231, 390);
            var1 = GzipDecoder.field_b;
            if (0 == ByteStorage.field_c.field_j) {
              var1 = AccountRegistrationPanel.field_R;
            }
            var1.drawTransparent(0, 0);
            stackIn_52_0 = 40;
            stackIn_52_1 = 124;
            stackIn_52_2 = BenefitsAndTileCollisionState.field_h;
            if (ByteStorage.field_c.field_j != 0) {
              stackIn_53_3 = 3;
            } else {
              stackIn_53_3 = 4;
            }
            var2Lifetime4 = (stackIn_52_0 * StatefulWidgetStyle.lookupFixedPointSineWithIntGuard(stackIn_52_1, stackIn_52_2 << stackIn_53_3) >> 16) + 40;
            if (var2Lifetime4 > 0) {
              NodeHashTableIterator.field_b.drawAdditiveWithIntensity(230, 389, var2Lifetime4);
              NodeHashTableIterator.field_b.drawAdditiveWithIntensity(232, 389, var2Lifetime4);
              NodeHashTableIterator.field_b.drawAdditiveWithIntensity(232, 391, var2Lifetime4);
              NodeHashTableIterator.field_b.drawAdditiveWithIntensity(230, 391, var2Lifetime4);
              var1.drawAdditiveWithIntensity(1, 1, var2Lifetime4);
              var1.drawAdditiveWithIntensity(-1, 1, var2Lifetime4);
              var1.drawAdditiveWithIntensity(1, -1, var2Lifetime4);
              var1.drawAdditiveWithIntensity(-1, -1, var2Lifetime4);
            }
            stackIn_59_0 = (ByteStorage.field_c.field_j == 0);
            BenefitsButtonHighlight.drawBenefitsButtonWithHighlight(stackIn_59_0, 5106, TowerEntityRenderState.field_i, RankingAndTowerRenderState.field_b);
          }
          if (null != NodeHashTableIterator.field_b &&
            BenefitsAndTileCollisionState.field_e != null) {
            NodeHashTableIterator.field_b.drawTransparent(434, 390);
            SocketConnector.field_h.drawTransparent(0, 0);
            if (ByteStorage.field_c.field_j == 1) {
              DualLinkNodeDeque.recolorGreenDominantPixels(NodeHashTableIterator.field_b.storedWidth - 4, 7 * NodeHashTableIterator.field_b.storedHeight / 12, 64, 4, 436, 392);
            }
            stackIn_68_0 = (1 == ByteStorage.field_c.field_j);
            BenefitsButtonHighlight.drawBenefitsButtonWithHighlight(stackIn_68_0, 5106, DualLinkNodeDeque.field_a, BenefitsAndVictoryAssets.field_e);
          }
          if (BenefitsAndLoginState.field_e != null) {
            var1_int = 357 - BenefitsAndLoginState.field_e.fullHeight / 2;
            BenefitsAndLoginState.field_e.drawTransparent(-BenefitsAndLoginState.field_e.fullWidth + 269, var1_int);
            ValidationStatusWidget.field_ab.drawTransparent(586, var1_int);
            if (var1_int < MarkedSliderRenderer.field_d &&
              MarkedSliderRenderer.field_d < BenefitsAndLoginState.field_e.storedHeight + var1_int) {
              var2Lifetime5 = (StatefulWidgetStyle.lookupFixedPointSineWithIntGuard(5, BenefitsAndTileCollisionState.field_h << 4) * 40 >> 16) + 40;
              if (var2Lifetime5 > 0) {
                if (-BenefitsAndLoginState.field_e.storedWidth + 269 < ConfirmedEmailAvailabilityValidator.field_u &&
                  ConfirmedEmailAvailabilityValidator.field_u < 269) {
                  BenefitsAndLoginState.field_e.drawAdditiveWithIntensity(269 + (-BenefitsAndLoginState.field_e.fullWidth - 1), -1 + var1_int, var2Lifetime5);
                  BenefitsAndLoginState.field_e.drawAdditiveWithIntensity(1 - BenefitsAndLoginState.field_e.fullWidth + 269, -1 + var1_int, var2Lifetime5);
                  BenefitsAndLoginState.field_e.drawAdditiveWithIntensity(268 - BenefitsAndLoginState.field_e.fullWidth, 1 + var1_int, var2Lifetime5);
                  BenefitsAndLoginState.field_e.drawAdditiveWithIntensity(1 + (-BenefitsAndLoginState.field_e.fullWidth + 269), var1_int + 1, var2Lifetime5);
                } else {
                  if (586 < ConfirmedEmailAvailabilityValidator.field_u &&
                    ConfirmedEmailAvailabilityValidator.field_u < BenefitsAndLoginState.field_e.storedWidth + 586) {
                    ValidationStatusWidget.field_ab.drawAdditiveWithIntensity(585, var1_int - 1, var2Lifetime5);
                    ValidationStatusWidget.field_ab.drawAdditiveWithIntensity(587, var1_int - 1, var2Lifetime5);
                    ValidationStatusWidget.field_ab.drawAdditiveWithIntensity(585, 1 + var1_int, var2Lifetime5);
                    ValidationStatusWidget.field_ab.drawAdditiveWithIntensity(587, 1 + var1_int, var2Lifetime5);
                  }
                }
              }
            }
            DualLinkNode.drawBenefitsScreenshotPreview(-128);
            SecondaryNodeDeque.field_i[DirectByteStorage.field_j].drawTransparent(269, 340);
          } else {
            DualLinkNode.drawBenefitsScreenshotPreview(-128);
            SecondaryNodeDeque.field_i[DirectByteStorage.field_j].drawTransparent(269, 340);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1_ref), "sl.F(" + param0 + ')');
        }
    }

    final static PcmStreamMixer getSharedPcmMixer(int param0) {
        if (param0 != -944) {
          return (PcmStreamMixer) null;
        }
        return GameKeyHandler.field_a;
    }

    final IntrusiveNode last(byte param0) {
        if (param0 != 65) {
          this.pollLast((byte) 1);
        }
        IntrusiveNode var2 = this.sentinel.previous;
        if (this.sentinel != var2) {
          this.cursor = var2.previous;
          return var2;
        }
        this.cursor = null;
        return null;
    }

    final void clear(int param0) {
        IntrusiveNode var2;
        int var3;
        var3 = TorChallenge.field_F ? 1 : 0;
        while (true) {
          var2 = this.sentinel.next;
          if (var2 != this.sentinel) {
            var2.unlink(true);
            continue;
          }
          break;
        }
        this.cursor = null;
        if (param0 != -14341) {
          field_a = (ResourceArchive) null;
        }
        return;
    }

    final boolean isEmpty(int param0) {
        if (param0 > -113) {
          return false;
        }
        return this.sentinel == this.sentinel.next ? true : false;
    }

    final static boolean isArenaLaneAboveRow(int param0, int param1, int param2, int param3) {
        int var4;
        int var5;
        int var6;
        int stackIn_13_0 = 0;
        int stackIn_22_0 = 0;
        if (param2 == -1) {
          return false;
        }
        var4 = -1 & param2 >> 16;
        param2 = param2 & 65535;
        if (var4 >= 0) {
          if (var4 <= 1) {
            if (param2 >= 0) {
              stackIn_13_0 = (param2 < 3) ? 1 : 0;
            } else {
              stackIn_13_0 = 0;
            }
          } else {
            stackIn_13_0 = 0;
          }
        } else {
          stackIn_13_0 = 0;
        }
        var5 = stackIn_13_0;
        if (param3 != -22981) {
          IntrusiveDeque.drawMembershipBenefits(false);
        }
        if (var5 == 0) {
          return false;
        }
        if (param1 == var4) {
          stackIn_22_0 = (param2 > param0) ? 1 : 0;
        } else {
          stackIn_22_0 = 0;
        }
        var6 = stackIn_22_0;
        return var6 != 0;
    }

    final IntrusiveNode pollLast(byte param0) {
        IntrusiveNode var2 = this.sentinel.previous;
        if (var2 != this.sentinel) {
          if (param0 >= -103) {
            IntrusiveDeque.drawMembershipBenefits(false);
          }
          var2.unlink(true);
          return var2;
        }
        return null;
    }

    final static void setTooltipAnchorPosition(int param0, int param1, int param2) {
        LoopingSoundAndInputSupport.field_b = param1;
        if (param2 != -6665) {
          field_d = (String[]) null;
        }
        DequeWidgetContainer.field_G = param0;
    }

    final void addFirst(byte param0, IntrusiveNode param1) {
        try {
          if (param0 < 76) {
            this.last((byte) 15);
          }
          if (param1.previous != null) {
            param1.unlink(true);
          }
          param1.previous = this.sentinel;
          param1.next = this.sentinel.next;
          param1.previous.next = param1;
          param1.next.previous = param1;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "sl.J(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final IntrusiveNode previous(byte param0) {
        IntrusiveNode var2 = this.cursor;
        if (var2 == this.sentinel) {
          this.cursor = null;
          return null;
        }
        int var3 = 91 % ((param0 + 42) / 61);
        this.cursor = var2.previous;
        return var2;
    }

    public IntrusiveDeque() {
        this.sentinel = new IntrusiveNode();
        this.sentinel.next = this.sentinel;
        this.sentinel.previous = this.sentinel;
    }

    static {
        field_d = new String[]{"Score and multiplier.", "Collected seals. Ordered from left to right by location on tower from bottom to top.", "Life force. The small growing hit point turns into a new hit point for every 5 seals that you collect.", "Lives remaining."};
        field_b = 0;
    }
}
