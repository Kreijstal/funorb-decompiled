/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipBenefitsScreen {
    static RgbSprite field_b;
    static String field_c;
    static LoginDialogSupport field_a;
    static int[] field_d;

    final static void drawMembershipBenefitsScreen(int param0) {
        int stackIn_49_0 = 0;
        int stackIn_49_1 = 0;
        int stackIn_50_2 = 0;
        int stackIn_55_0 = 0;
        int stackIn_55_1 = 0;
        boolean stackIn_56_2 = false;
        int stackIn_64_0 = 0;
        int stackIn_64_1 = 0;
        boolean stackIn_65_2 = false;
        RuntimeException decompiledCaughtException = null;
        RgbSprite var1 = null;
        int var1_int = 0;
        RuntimeException var1_ref = null;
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
        var10 = OrbDefence.field_D ? 1 : 0;
        try {
          if (null != WorldParticle.field_g &&
            WorldParticle.field_g.ensureIndexLoaded(-1) &&
            WorldParticle.field_g.tryLoadGroupByName((byte) 70, "benefits") &&
            null != WidgetStyleProperties.field_q &&
            WidgetStyleProperties.field_q.ensureIndexLoaded(param0 - 242) &&
            WidgetStyleProperties.field_q.tryLoadGroupByName((byte) -100, "benefits")) {
            HighscoreSubmission.field_i = LoginCredentialKind.loadFirstBitmapSpriteByName(WorldParticle.field_g, "headline", -114, "benefits");
            HandshakeAndMouseInputState.field_e = LoginCredentialKind.loadFirstBitmapSpriteByName(WorldParticle.field_g, "blurbpane", -63, "benefits");
            MembershipArtworkSupport.field_a = LoginCredentialKind.loadFirstBitmapSpriteByName(WorldParticle.field_g, "button", -53, "benefits");
            MenuPageTransitionSupport.field_b = LoginCredentialKind.loadFirstBitmapSpriteByName(WorldParticle.field_g, "signup_text", param0 - 143, "benefits");
            ArchiveIndex.field_e = LoginCredentialKind.loadFirstBitmapSpriteByName(WorldParticle.field_g, "menu_text", -109, "benefits");
            WidgetTheme.field_n = LoginCredentialKind.loadFirstBitmapSpriteByName(WorldParticle.field_g, "button_frame", -76, "benefits");
            field_b = LoginCredentialKind.loadFirstBitmapSpriteByName(WorldParticle.field_g, "arrow", param0 - 201, "benefits");
            MidiPcmStream.field_m = (BitmapFont) ((Object) ConfirmedEmailAvailabilityValidator.loadBinaryBitmapFontByName("large_font", "benefits", -121, WidgetStyleProperties.field_q, WorldParticle.field_g));
            MusicPatchEnvelope.field_a = (BitmapFont) ((Object) ConfirmedEmailAvailabilityValidator.loadBinaryBitmapFontByName("small_font", "benefits", -114, WidgetStyleProperties.field_q, WorldParticle.field_g));
            var28 = SoftwareRasterizer.field_b;
            var2 = SoftwareRasterizer.field_f;
            var3 = SoftwareRasterizer.field_l;
            SoftwareRasterizer.saveClip(MenuPageTransitionSupport.field_e);
            var11 = new RgbSprite(4 + field_b.field_o, 4 + field_b.field_k);
            var11.bindAsRenderTarget();
            field_b.drawGrayModulated(2, 2, NodeHashTableIterator.field_d);
            ProgressDialog.expandSpriteOutline(2, var11.field_k, var11, var11.field_o, 1, 0, (byte) 91, 0);
            field_b = var11;
            SavedAchievementState.field_a = field_b.copyMirroredHorizontally();
            var12 = new RgbSprite(195, 221);
            var6 = var12.field_o / 2;
            var12.bindAsRenderTarget();
            MidiPcmStream.field_m.drawCentred(CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{AccountNameAndContactState.field_c}, AccountServiceResult.field_a), var6, 40, 16777215, -1);
            MusicPatchEnvelope.field_a.drawCentred(CrossfadingMidiPcmStream.substituteIndexedPlaceholders(param0 ^ -415993744, new String[]{AccountNameAndContactState.field_c}, ReflectionCheckRequest.field_p), var6, 60, 16777215, -1);
            MidiPcmStream.field_m.drawCentred(CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{NodeHashTableIterator.field_a}, FullscreenFocusCanvas.field_g), var6, 110, 16777215, -1);
            MusicPatchEnvelope.field_a.drawCentred(CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{NodeHashTableIterator.field_a}, FriendListAndLoginState.field_b), var6, 130, 16777215, -1);
            MidiPcmStream.field_m.drawCentred(FriendLookupAndAwardSupport.field_d, var6, 180, 16777215, -1);
            MusicPatchEnvelope.field_a.drawCentred(DropTargetWidgetContainer.field_E, var6, 200, 16777215, -1);
            ProgressDialog.expandSpriteOutline(3, var12.field_k, var12, var12.field_o, 1, 0, (byte) 98, 0);
            HandshakeAndMouseInputState.field_e.bindAsRenderTarget();
            var12.draw(18 - HandshakeAndMouseInputState.field_e.field_p, -HandshakeAndMouseInputState.field_e.field_u + 241);
            for (var7 = 0; ActiveCanvasSupport.field_c.length > var7; var7++) {
              SecondaryNodeDeque.field_e[var7].bindAsRenderTarget();
              MusicPatchEnvelope.field_a.drawParagraph(ActiveCanvasSupport.field_c[var7], 3, 3, SecondaryNodeDeque.field_e[var7].field_o - 6, SecondaryNodeDeque.field_e[var7].field_k - 6, NodeHashTableIterator.field_d, -1, 1, 1, MusicPatchEnvelope.field_a.field_B + MusicPatchEnvelope.field_a.field_H);
              ProgressDialog.expandSpriteOutline(3, SecondaryNodeDeque.field_e[var7].field_k, SecondaryNodeDeque.field_e[var7], SecondaryNodeDeque.field_e[var7].field_o, 1, 0, (byte) 61, 0);
            }
            ActiveCanvasSupport.field_c = null;
            AppletBrowserSupport.field_c = MenuPageTransitionSupport.field_b.copy();
            AppletBrowserSupport.field_c.bindAsRenderTarget();
            RasterColorAndConnectionSupport.recolorGreenDominantPixels(SoftwareRasterizer.field_f, 103, 64, 0, 0, 2 * SoftwareRasterizer.field_l / 3);
            SoftwareRasterizer.setRasterBuffer(var28, var2, var3);
            SoftwareRasterizer.restoreClip(MenuPageTransitionSupport.field_e);
            WeightedLruCache.field_d = (-WidgetTheme.field_n.field_o + MembershipArtworkSupport.field_a.field_o) / 2 + 231;
            AccountNameAndSpriteSupport.field_c = (MembershipArtworkSupport.field_a.field_k - WidgetTheme.field_n.field_k) / 2 + 390;
            GamePacketAndEffectsSupport.field_a = (MembershipArtworkSupport.field_a.field_o - WidgetTheme.field_n.field_o) / 2 + 434;
            WorldParticle.field_g = null;
            MatchingFieldValidator.field_q = 390 + (-WidgetTheme.field_n.field_k + MembershipArtworkSupport.field_a.field_k) / 2;
          }
          if (null == TimedIncomingPacket.field_l) {
            return;
          }
          if (NineSliceFrame.field_b != null &&
            MidiPcmStream.field_m != null) {
            var29 = SoftwareRasterizer.field_b;
            var2Lifetime1 = SoftwareRasterizer.field_f;
            var3Lifetime1 = SoftwareRasterizer.field_l;
            SoftwareRasterizer.saveClip(MenuPageTransitionSupport.field_e);
            var14 = CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{ClientNoticeText.field_b[MenuSelectionInput.field_j]}, BitPacketBuffer.field_n);
            var5 = MidiPcmStream.field_m.maxLineWidth(var14, HighscoreSubmission.field_l);
            var6Lifetime1 = MidiPcmStream.field_m.textHeight(var14, HighscoreSubmission.field_l, MidiPcmStream.field_m.field_H + MidiPcmStream.field_m.field_B);
            var7Lifetime1 = (HighscoreSubmission.field_l - var5) / 2 + PendingTurretShot.field_f;
            var5 += 6;
            var7Lifetime1 -= 3;
            var8 = (PendingLookupUpdate.field_m - var6Lifetime1) / 2 + GuestLoginAndTutorialState.field_d;
            var6Lifetime1 += 6;
            if (0 > var7Lifetime1) {
              var9_int = -var7Lifetime1;
              NineSliceFrame.field_b.field_p = NineSliceFrame.field_b.field_p + var9_int;
              var7Lifetime1 = var7Lifetime1 + var9_int;
              FriendListAndLoginState.field_c = FriendListAndLoginState.field_c - var9_int;
              var5 = var5 + var9_int * 2;
              PendingTurretShot.field_f = PendingTurretShot.field_f + var9_int;
              NineSliceFrame.field_b.field_s = NineSliceFrame.field_b.field_s + var9_int * 2;
            }
            var8 -= 3;
            if (NineSliceFrame.field_b.field_s < var5 + var7Lifetime1) {
              var9_intLifetime1 = var5 + (var7Lifetime1 - NineSliceFrame.field_b.field_s);
              var5 = var5 + var9_intLifetime1 * 2;
              var7Lifetime1 = var7Lifetime1 + var9_intLifetime1;
              FriendListAndLoginState.field_c = FriendListAndLoginState.field_c - var9_intLifetime1;
              NineSliceFrame.field_b.field_p = NineSliceFrame.field_b.field_p + var9_intLifetime1;
              NineSliceFrame.field_b.field_s = NineSliceFrame.field_b.field_s + 2 * var9_intLifetime1;
              PendingTurretShot.field_f = PendingTurretShot.field_f + var9_intLifetime1;
            }
            if (var8 < 0) {
              var9_intLifetime2 = -var8;
              var8 = var8 + var9_intLifetime2;
              NineSliceFrame.field_b.field_u = NineSliceFrame.field_b.field_u + var9_intLifetime2;
              RasterColorAndConnectionSupport.field_a = RasterColorAndConnectionSupport.field_a - var9_intLifetime2;
              var6Lifetime1 = var6Lifetime1 + var9_intLifetime2 * 2;
              GuestLoginAndTutorialState.field_d = GuestLoginAndTutorialState.field_d + var9_intLifetime2;
              NineSliceFrame.field_b.field_t = NineSliceFrame.field_b.field_t + var9_intLifetime2 * 2;
            }
            if (NineSliceFrame.field_b.field_t < var6Lifetime1 + var8) {
              var9_intLifetime3 = var6Lifetime1 + var8 - NineSliceFrame.field_b.field_t;
              RasterColorAndConnectionSupport.field_a = RasterColorAndConnectionSupport.field_a - var9_intLifetime3;
              NineSliceFrame.field_b.field_u = NineSliceFrame.field_b.field_u + var9_intLifetime3;
              NineSliceFrame.field_b.field_t = NineSliceFrame.field_b.field_t + var9_intLifetime3 * 2;
              GuestLoginAndTutorialState.field_d = GuestLoginAndTutorialState.field_d + var9_intLifetime3;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime3;
              var8 = var8 + var9_intLifetime3;
            }
            NineSliceFrame.field_b.normalizeCanvas();
            var9 = new RgbSprite(NineSliceFrame.field_b.field_s, NineSliceFrame.field_b.field_t);
            var9.bindAsRenderTarget();
            MidiPcmStream.field_m.drawParagraph(var14, PendingTurretShot.field_f, GuestLoginAndTutorialState.field_d, HighscoreSubmission.field_l, PendingLookupUpdate.field_m, 16777215, -1, 1, 1, MidiPcmStream.field_m.field_H + MidiPcmStream.field_m.field_B);
            ProgressDialog.expandSpriteOutline(3, var9.field_t, var9, var9.field_s, 1, 0, (byte) 88, 0);
            NineSliceFrame.field_b.bindAsRenderTarget();
            var9.draw(0, 0);
            DualLinkDeque.field_b = new RgbSprite(640, 480);
            DualLinkDeque.field_b.bindAsRenderTarget();
            NineSliceFrame.field_b.drawRotated(FriendListAndLoginState.field_c + (NineSliceFrame.field_b.field_s >> 1), (NineSliceFrame.field_b.field_t >> 1) + RasterColorAndConnectionSupport.field_a, QuickChatParameterType.field_c, 4096);
            NineSliceFrame.field_b = null;
            DualLinkDeque.field_b.trimTransparentBorders();
            SoftwareRasterizer.setRasterBuffer(var29, var2Lifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(MenuPageTransitionSupport.field_e);
          }
          if (UiWidget.field_k != null &&
            MusicPatchEnvelope.field_a != null) {
            var30 = SoftwareRasterizer.field_b;
            var2Lifetime2 = SoftwareRasterizer.field_f;
            var3Lifetime2 = SoftwareRasterizer.field_l;
            SoftwareRasterizer.saveClip(MenuPageTransitionSupport.field_e);
            var16 = new RgbSprite(412, 43);
            var17 = CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{UiWidget.field_k}, ValidatedTextField.field_U);
            UiWidget.field_k = null;
            var16.bindAsRenderTarget();
            MusicPatchEnvelope.field_a.drawParagraph(var17, 3, 3, var16.field_o - 6, -6 + var16.field_k, 16777215, -1, 0, 1, MusicPatchEnvelope.field_a.field_B + MusicPatchEnvelope.field_a.field_H);
            ProgressDialog.expandSpriteOutline(3, var16.field_k, var16, var16.field_o, 1, 0, (byte) 55, 0);
            TimedIncomingPacket.field_l.bindAsRenderTarget();
            var16.draw(199 - TimedIncomingPacket.field_l.field_p, 83 - TimedIncomingPacket.field_l.field_u);
            SoftwareRasterizer.setRasterBuffer(var30, var2Lifetime2, var3Lifetime2);
            SoftwareRasterizer.restoreClip(MenuPageTransitionSupport.field_e);
          }
          if (StrongCacheEntry.field_w != null &&
            null != MusicPatchEnvelope.field_a) {
            var31 = SoftwareRasterizer.field_b;
            var2Lifetime3 = SoftwareRasterizer.field_f;
            var3Lifetime3 = SoftwareRasterizer.field_l;
            SoftwareRasterizer.saveClip(MenuPageTransitionSupport.field_e);
            var4 = MusicPatchEnvelope.field_a.maxLineWidth(FrameTimer.field_b, 640) + 6;
            var5Lifetime1 = 20 + (var4 + StrongCacheEntry.field_w.field_s);
            var6Lifetime2 = -(var5Lifetime1 / 2) + 427;
            var7Lifetime2 = StrongCacheEntry.field_w.field_s + (var6Lifetime2 + 20);
            TimedIncomingPacket.field_l.bindAsRenderTarget();
            MusicPatchEnvelope.field_a.drawString(FrameTimer.field_b, var7Lifetime2 - TimedIncomingPacket.field_l.field_p, MusicPatchEnvelope.field_a.field_B + 155 - (TimedIncomingPacket.field_l.field_u - MusicPatchEnvelope.field_a.field_H), 16777215, -1);
            ProgressDialog.expandSpriteOutline(3, 50, TimedIncomingPacket.field_l, var4, 1, -TimedIncomingPacket.field_l.field_p + (var7Lifetime2 - 4), (byte) 64, 155 - TimedIncomingPacket.field_l.field_u);
            var8Lifetime1 = -TimedIncomingPacket.field_l.field_u + (155 - (-MusicPatchEnvelope.field_a.field_B - MusicPatchEnvelope.field_a.field_H - 3 + StrongCacheEntry.field_w.field_t) / 2);
            StrongCacheEntry.field_w.draw(-TimedIncomingPacket.field_l.field_p + var6Lifetime2, var8Lifetime1);
            SoftwareRasterizer.setRasterBuffer(var31, var2Lifetime3, var3Lifetime3);
            SoftwareRasterizer.restoreClip(MenuPageTransitionSupport.field_e);
            StrongCacheEntry.field_w = null;
          }
          SoftwareRasterizer.saveClip(MenuPageTransitionSupport.field_e);
          SoftwareRasterizer.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, LoginPasswordSupport.field_a, ArchiveIndex.field_t);
          SoftwareRasterizer.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, LoginPasswordSupport.field_a, ArchiveIndex.field_t);
          if (HighscoreSubmission.field_i != null) {
            HighscoreSubmission.field_i.draw(0, 0);
          }
          if (HandshakeAndMouseInputState.field_e != null) {
            HandshakeAndMouseInputState.field_e.draw(0, 0);
          }
          TimedIncomingPacket.field_l.draw(0, 0);
          if (null != DualLinkDeque.field_b) {
            DualLinkDeque.field_b.draw(0, 0);
          }
          if (param0 != 241) {
            field_b = (RgbSprite) null;
          }
          if (MembershipArtworkSupport.field_a != null &&
            WidgetTheme.field_n != null) {
            MembershipArtworkSupport.field_a.draw(231, 390);
            var1 = MenuPageTransitionSupport.field_b;
            if (ArchiveRequest.field_k.field_h == 0) {
              var1 = AppletBrowserSupport.field_c;
            }
            var1.draw(0, 0);
            stackIn_49_0 = 40;
            stackIn_49_1 = GzipDecompressor.field_c;
            if (0 != ArchiveRequest.field_k.field_h) {
              stackIn_50_2 = 3;
            } else {
              stackIn_50_2 = 4;
            }
            var2Lifetime4 = stackIn_49_0 + (MembershipBenefitsScreen.lookupFixedPointSine(stackIn_49_1 << stackIn_50_2, 2047) * 40 >> 16);
            if (var2Lifetime4 > 0) {
              MembershipArtworkSupport.field_a.drawAdditive(230, 389, var2Lifetime4);
              MembershipArtworkSupport.field_a.drawAdditive(232, 389, var2Lifetime4);
              MembershipArtworkSupport.field_a.drawAdditive(232, 391, var2Lifetime4);
              MembershipArtworkSupport.field_a.drawAdditive(230, 391, var2Lifetime4);
              var1.drawAdditive(1, 1, var2Lifetime4);
              var1.drawAdditive(-1, 1, var2Lifetime4);
              var1.drawAdditive(1, -1, var2Lifetime4);
              var1.drawAdditive(-1, -1, var2Lifetime4);
            }
            stackIn_55_0 = 8;
            stackIn_55_1 = AccountNameAndSpriteSupport.field_c;
            stackIn_56_2 = (ArchiveRequest.field_k.field_h == 0);
            RasterBuffer.drawBenefitsButtonFrameWithIntGuard(stackIn_55_0, stackIn_55_1, stackIn_56_2, WeightedLruCache.field_d);
          }
          if (null != MembershipArtworkSupport.field_a &&
            WidgetTheme.field_n != null) {
            MembershipArtworkSupport.field_a.draw(434, 390);
            ArchiveIndex.field_e.draw(0, 0);
            if (ArchiveRequest.field_k.field_h == 1) {
              RasterColorAndConnectionSupport.recolorGreenDominantPixels(-4 + MembershipArtworkSupport.field_a.field_o, param0 - 155, 64, 392, 436, 7 * MembershipArtworkSupport.field_a.field_k / 12);
            }
            stackIn_64_0 = 8;
            stackIn_64_1 = MatchingFieldValidator.field_q;
            stackIn_65_2 = (ArchiveRequest.field_k.field_h == 1);
            RasterBuffer.drawBenefitsButtonFrameWithIntGuard(stackIn_64_0, stackIn_64_1, stackIn_65_2, GamePacketAndEffectsSupport.field_a);
          }
          if (null != field_b) {
            var1_int = 357 - field_b.field_t / 2;
            field_b.draw(269 - field_b.field_s, var1_int);
            SavedAchievementState.field_a.draw(586, var1_int);
            if (DiskCacheWorker.field_d > var1_int &&
              DiskCacheWorker.field_d < field_b.field_k + var1_int) {
              var2Lifetime5 = (40 * MembershipBenefitsScreen.lookupFixedPointSine(GzipDecompressor.field_c << 4, 2047) >> 16) + 40;
              if (var2Lifetime5 > 0) {
                if (269 - field_b.field_o < AccountNameAndSpriteSupport.field_a &&
                  269 > AccountNameAndSpriteSupport.field_a) {
                  field_b.drawAdditive(269 - (field_b.field_s + 1), var1_int - 1, var2Lifetime5);
                  field_b.drawAdditive(-field_b.field_s + 270, var1_int - 1, var2Lifetime5);
                  field_b.drawAdditive(-field_b.field_s + 269 - 1, 1 + var1_int, var2Lifetime5);
                  field_b.drawAdditive(269 - (field_b.field_s - 1), var1_int + 1, var2Lifetime5);
                } else {
                  if (AccountNameAndSpriteSupport.field_a > 586) {
                    if (AccountNameAndSpriteSupport.field_a >= field_b.field_o + 586) {
                      MembershipScreenshotPreview.drawMembershipScreenshotPreview(-463);
                      SecondaryNodeDeque.field_e[Turret.field_m].draw(269, 340);
                      return;
                    }
                    SavedAchievementState.field_a.drawAdditive(585, var1_int - 1, var2Lifetime5);
                    SavedAchievementState.field_a.drawAdditive(587, var1_int - 1, var2Lifetime5);
                    SavedAchievementState.field_a.drawAdditive(585, 1 + var1_int, var2Lifetime5);
                    SavedAchievementState.field_a.drawAdditive(587, 1 + var1_int, var2Lifetime5);
                  }
                }
              }
            }
          }
          MembershipScreenshotPreview.drawMembershipScreenshotPreview(-463);
          SecondaryNodeDeque.field_e[Turret.field_m].draw(269, 340);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1_ref), "fm.C(" + param0 + ')');
        }
    }

    final static Object storeBytes(byte[] param0, int param1, boolean param2) {
        DirectByteStorage var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_2_0 = null;
        DirectByteStorage stackIn_6_0 = null;
        byte[] stackIn_11_0 = null;
        byte[] stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            stackIn_2_0 = null;
            return stackIn_2_0;
          }
          if (param0.length > 136) {
            var3 = new DirectByteStorage();
            ((ByteStorage) ((Object) var3)).setBytes(110, param0);
            stackIn_6_0 = var3;
            return stackIn_6_0;
          }
          if (param1 != 3) {
            field_d = (int[]) null;
          }
          if (param2) {
            stackIn_13_0 = GuestPlayState.copyBytes(param0, (byte) 118);
            return stackIn_13_0;
          }
          stackIn_11_0 = (byte[]) (param0);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("fm.F(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void appendUniqueChatMessage(ChatMessage param0, byte param1) {
        int var3 = 0;
        int var2_int = 0;
        ChatMessage var4 = null;
        int var5 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var5 = OrbDefence.field_D ? 1 : 0;
        try {
          if (null == param0.field_k) {
            return;
          }
          var2_int = -3 % ((param1 - 27) / 44);
          if (param0.field_c != 0 ||
            0 != param0.field_f) {
            for (var3 = 0; var3 < BoundedRandomAccessFile.field_b; var3++) {
              var4 = ViewportSizingController.field_d[var3];
              if (var4.field_d == 2 &&
                param0.field_c == var4.field_c &&
                param0.field_f == var4.field_f) {
                return;
              }
            }
          }
          if (param0.field_i != null) {
          }
          IndexedSpriteState.appendBoundedChatHistory(param0, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("fm.A(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    private final static int lookupFixedPointSine(int param0, int param1) {
        if (param1 != 2047) {
          field_d = (int[]) null;
        }
        return TriangleRasterizerState.field_f[param0 & 2047];
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_a = null;
        if (param0 != -64) {
          field_c = (String) null;
        }
        field_d = null;
        field_b = null;
    }

    final static boolean containsPointInRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        boolean stackIn_8_0 = false;
        if (param4 < 85) {
          MembershipBenefitsScreen.lookupFixedPointSine(-62, -45);
        }
        stackIn_8_0 = (param5 >= param2) && (param2 + param3 > param5) && (param0 <= param1) && (param1 < param6 + param0);
        return stackIn_8_0;
    }

    static {
        field_a = new LoginDialogSupport();
        field_d = new int[8192];
    }
}
