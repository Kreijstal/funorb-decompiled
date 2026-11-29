/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreSubmissionRequest extends IntrusiveNode {
    int field_m;
    static IndexedSprite[] field_t;
    int field_i;
    static String field_q;
    int field_s;
    static String field_p;
    int field_o;
    static int field_r;
    static int field_k;
    int[] field_l;
    int field_h;
    int field_u;
    int field_j;
    long field_n;

    final static void setActiveAppletStartupMarker(boolean param0) {
        EmailLoginCredentials.setAppletStartupMarker((byte) 123, AppletAccess.getActiveApplet(-100));
        if (param0) {
          field_t = (IndexedSprite[]) null;
        }
    }

    final static void drawMembershipBenefitsPage(int param0) {
        int stackIn_51_0 = 0;
        int stackIn_51_1 = 0;
        int stackIn_51_2 = 0;
        int stackIn_52_3 = 0;
        boolean stackIn_58_0 = false;
        boolean stackIn_67_0 = false;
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
        var10 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (null != ArchiveContainerDecoder.field_a &&
            ArchiveContainerDecoder.field_a.ensureIndexLoaded(0) &&
            ArchiveContainerDecoder.field_a.tryLoadGroupByName(param0 ^ -11140, "benefits") &&
            null != ResourceLoadingProgress.field_g &&
            ResourceLoadingProgress.field_g.ensureIndexLoaded(0) &&
            ResourceLoadingProgress.field_g.tryLoadGroupByName(param0 ^ -11140, "benefits")) {
            DelegatingCanvas.field_c = ProxyAuthenticationRequiredException.loadRgbSpriteByName("benefits", ArchiveContainerDecoder.field_a, "headline", true);
            StartupProgressPainter.field_d = ProxyAuthenticationRequiredException.loadRgbSpriteByName("benefits", ArchiveContainerDecoder.field_a, "blurbpane", true);
            GouraudRasterizer.field_b = ProxyAuthenticationRequiredException.loadRgbSpriteByName("benefits", ArchiveContainerDecoder.field_a, "button", true);
            ClientSocketSupport.field_d = ProxyAuthenticationRequiredException.loadRgbSpriteByName("benefits", ArchiveContainerDecoder.field_a, "signup_text", true);
            WhirlpoolHasher.field_f = ProxyAuthenticationRequiredException.loadRgbSpriteByName("benefits", ArchiveContainerDecoder.field_a, "menu_text", true);
            DualLinkNode.field_r = ProxyAuthenticationRequiredException.loadRgbSpriteByName("benefits", ArchiveContainerDecoder.field_a, "button_frame", true);
            ByteArrayPoolSupport.field_c = ProxyAuthenticationRequiredException.loadRgbSpriteByName("benefits", ArchiveContainerDecoder.field_a, "arrow", true);
            MembershipTextResources.field_a = (BitmapFont) ((Object) ProgressQuery.loadBinaryBitmapFontByName(ResourceLoadingProgress.field_g, ArchiveContainerDecoder.field_a, "benefits", 125, "large_font"));
            ByteArrayPoolSupport.field_f = (BitmapFont) ((Object) ProgressQuery.loadBinaryBitmapFontByName(ResourceLoadingProgress.field_g, ArchiveContainerDecoder.field_a, "benefits", 64, "small_font"));
            var28 = SoftwareRasterizer.field_l;
            var2 = SoftwareRasterizer.field_k;
            var3 = SoftwareRasterizer.field_c;
            SoftwareRasterizer.saveClip(AlienBackgroundArtwork.field_d);
            var11 = new RgbSprite(ByteArrayPoolSupport.field_c.field_y + 4, 4 + ByteArrayPoolSupport.field_c.field_w);
            var11.bindAsRenderTarget();
            ByteArrayPoolSupport.field_c.drawGrayModulated(2, 2, DequeCursor.field_e);
            Cp1252TextSupport.expandSpriteOutline(var11.field_y, 2, 0, var11.field_w, 1, 0, 0, var11);
            ByteArrayPoolSupport.field_c = var11;
            ArchiveRequest.field_x = ByteArrayPoolSupport.field_c.copyMirroredHorizontally();
            var12 = new RgbSprite(195, 221);
            var6 = var12.field_y / 2;
            var12.bindAsRenderTarget();
            MembershipTextResources.field_a.drawCentred(AccountCredentialValue.substituteIndexedPlaceholders(5044, MutableModelMesh.field_g, new String[]{DebouncedFieldValidator.field_f}), var6, 40, 16777215, -1);
            ByteArrayPoolSupport.field_f.drawCentred(AccountCredentialValue.substituteIndexedPlaceholders(5044, RasterStateSnapshot.field_p, new String[]{DebouncedFieldValidator.field_f}), var6, 60, 16777215, -1);
            MembershipTextResources.field_a.drawCentred(AccountCredentialValue.substituteIndexedPlaceholders(param0 ^ -14537, NineSliceFrame.field_a, new String[]{DisplayMode.field_d}), var6, 110, 16777215, -1);
            ByteArrayPoolSupport.field_f.drawCentred(AccountCredentialValue.substituteIndexedPlaceholders(param0 ^ -14537, IsaacRandom.field_g, new String[]{DisplayMode.field_d}), var6, 130, 16777215, -1);
            MembershipTextResources.field_a.drawCentred(PendingReflectionCheck.field_k, var6, 180, 16777215, -1);
            ByteArrayPoolSupport.field_f.drawCentred(AppletAccess.field_c, var6, 200, 16777215, -1);
            Cp1252TextSupport.expandSpriteOutline(var12.field_y, 3, 0, var12.field_w, 1, 0, 0, var12);
            StartupProgressPainter.field_d.bindAsRenderTarget();
            var12.draw(18 - StartupProgressPainter.field_d.field_D, -StartupProgressPainter.field_d.field_v + 241);
            for (var7 = 0; var7 < EmailAddressValidator.field_b.length; var7++) {
              ByteStorage.field_c[var7].bindAsRenderTarget();
              ByteArrayPoolSupport.field_f.drawParagraph(EmailAddressValidator.field_b[var7], 3, 3, -6 + ByteStorage.field_c[var7].field_y, ByteStorage.field_c[var7].field_w - 6, DequeCursor.field_e, -1, 1, 1, ByteArrayPoolSupport.field_f.field_x + ByteArrayPoolSupport.field_f.field_S);
              Cp1252TextSupport.expandSpriteOutline(ByteStorage.field_c[var7].field_y, 3, 0, ByteStorage.field_c[var7].field_w, 1, 0, 0, ByteStorage.field_c[var7]);
            }
            EmailAddressValidator.field_b = null;
            GameMenuLayout.field_c = ClientSocketSupport.field_d.copy();
            GameMenuLayout.field_c.bindAsRenderTarget();
            TextHotspotBounds.recolorGreenPixelsInRegion(2 * SoftwareRasterizer.field_c / 3, SoftwareRasterizer.field_k, 0, 64, (byte) 104, 0);
            SoftwareRasterizer.setRasterBuffer(var28, var2, var3);
            SoftwareRasterizer.restoreClip(AlienBackgroundArtwork.field_d);
            StatefulWidgetStyle.field_A = (GouraudRasterizer.field_b.field_y - DualLinkNode.field_r.field_y) / 2 + 434;
            ProxySocketConnector.field_o = 231 + (-DualLinkNode.field_r.field_y + GouraudRasterizer.field_b.field_y) / 2;
            ArchiveContainerDecoder.field_a = null;
            AccountRegistrationPanel.field_N = 390 + (GouraudRasterizer.field_b.field_w - DualLinkNode.field_r.field_w) / 2;
            KeyboardListenerRemoval.field_c = 390 + (GouraudRasterizer.field_b.field_w - DualLinkNode.field_r.field_w) / 2;
          }
          if (null == InteractiveWidget.field_D) {
            return;
          }
          if (InteractiveWidget.field_z != null &&
            MembershipTextResources.field_a != null) {
            var29 = SoftwareRasterizer.field_l;
            var2Lifetime1 = SoftwareRasterizer.field_k;
            var3Lifetime1 = SoftwareRasterizer.field_c;
            SoftwareRasterizer.saveClip(AlienBackgroundArtwork.field_d);
            var14 = AccountCredentialValue.substituteIndexedPlaceholders(5044, PunctuationKeyMappings.field_d, new String[]{ProxySocketConnector.field_p[MembershipBenefitsState.field_a]});
            var5 = MembershipTextResources.field_a.maxLineWidth(var14, ResizableModalDialog.field_db);
            var6Lifetime1 = MembershipTextResources.field_a.textHeight(var14, ResizableModalDialog.field_db, MembershipTextResources.field_a.field_S + MembershipTextResources.field_a.field_x);
            var7Lifetime1 = (ResizableModalDialog.field_db - var5) / 2 + KeyboardInput.field_a;
            var5 += 6;
            var7Lifetime1 -= 3;
            var8 = TitleScreenResources.field_e + (-var6Lifetime1 + ClientDisplaySupport.field_d) / 2;
            if (var7Lifetime1 < 0) {
              var9_int = -var7Lifetime1;
              var5 = var5 + 2 * var9_int;
              var7Lifetime1 = var7Lifetime1 + var9_int;
              InteractiveWidget.field_z.field_z = InteractiveWidget.field_z.field_z + var9_int * 2;
              KeyboardInput.field_a = KeyboardInput.field_a + var9_int;
              StripedProgressWidget.field_B = StripedProgressWidget.field_B - var9_int;
              InteractiveWidget.field_z.field_D = InteractiveWidget.field_z.field_D + var9_int;
            }
            var8 -= 3;
            var6Lifetime1 += 6;
            if (var7Lifetime1 + var5 > InteractiveWidget.field_z.field_z) {
              var9_intLifetime1 = var5 + (var7Lifetime1 - InteractiveWidget.field_z.field_z);
              var7Lifetime1 = var7Lifetime1 + var9_intLifetime1;
              InteractiveWidget.field_z.field_D = InteractiveWidget.field_z.field_D + var9_intLifetime1;
              InteractiveWidget.field_z.field_z = InteractiveWidget.field_z.field_z + var9_intLifetime1 * 2;
              KeyboardInput.field_a = KeyboardInput.field_a + var9_intLifetime1;
              var5 = var5 + var9_intLifetime1 * 2;
              StripedProgressWidget.field_B = StripedProgressWidget.field_B - var9_intLifetime1;
            }
            if (var8 < 0) {
              var9_intLifetime2 = -var8;
              TitleScreenResources.field_e = TitleScreenResources.field_e + var9_intLifetime2;
              QuickChatPhraseRepository.field_a = QuickChatPhraseRepository.field_a - var9_intLifetime2;
              var8 = var8 + var9_intLifetime2;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime2;
              InteractiveWidget.field_z.field_v = InteractiveWidget.field_z.field_v + var9_intLifetime2;
              InteractiveWidget.field_z.field_C = InteractiveWidget.field_z.field_C + 2 * var9_intLifetime2;
            }
            if (InteractiveWidget.field_z.field_C < var8 + var6Lifetime1) {
              var9_intLifetime3 = var6Lifetime1 + (var8 - InteractiveWidget.field_z.field_C);
              QuickChatPhraseRepository.field_a = QuickChatPhraseRepository.field_a - var9_intLifetime3;
              var8 = var8 + var9_intLifetime3;
              TitleScreenResources.field_e = TitleScreenResources.field_e + var9_intLifetime3;
              InteractiveWidget.field_z.field_C = InteractiveWidget.field_z.field_C + var9_intLifetime3 * 2;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime3;
              InteractiveWidget.field_z.field_v = InteractiveWidget.field_z.field_v + var9_intLifetime3;
            }
            InteractiveWidget.field_z.normalizeCanvas();
            var9 = new RgbSprite(InteractiveWidget.field_z.field_z, InteractiveWidget.field_z.field_C);
            var9.bindAsRenderTarget();
            MembershipTextResources.field_a.drawParagraph(var14, KeyboardInput.field_a, TitleScreenResources.field_e, ResizableModalDialog.field_db, ClientDisplaySupport.field_d, 16777215, -1, 1, 1, MembershipTextResources.field_a.field_x + MembershipTextResources.field_a.field_S);
            Cp1252TextSupport.expandSpriteOutline(var9.field_z, 3, 0, var9.field_C, 1, 0, 0, var9);
            InteractiveWidget.field_z.bindAsRenderTarget();
            var9.draw(0, 0);
            RichTextWidget.field_L = new RgbSprite(640, 480);
            RichTextWidget.field_L.bindAsRenderTarget();
            InteractiveWidget.field_z.drawRotated(StripedProgressWidget.field_B + (InteractiveWidget.field_z.field_z >> 1), (InteractiveWidget.field_z.field_C >> 1) + QuickChatPhraseRepository.field_a, PowerUpPickup.field_l, 4096);
            InteractiveWidget.field_z = null;
            RichTextWidget.field_L.trimTransparentBorders();
            SoftwareRasterizer.setRasterBuffer(var29, var2Lifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(AlienBackgroundArtwork.field_d);
          }
          if (param0 != -11133) {
            field_r = 6;
          }
          if (ArchiveSourceManager.field_b != null &&
            null != ByteArrayPoolSupport.field_f) {
            var30 = SoftwareRasterizer.field_l;
            var2Lifetime2 = SoftwareRasterizer.field_k;
            var3Lifetime2 = SoftwareRasterizer.field_c;
            SoftwareRasterizer.saveClip(AlienBackgroundArtwork.field_d);
            var16 = new RgbSprite(412, 43);
            var17 = AccountCredentialValue.substituteIndexedPlaceholders(5044, PendingIndexedRequest.field_i, new String[]{ArchiveSourceManager.field_b});
            ArchiveSourceManager.field_b = null;
            var16.bindAsRenderTarget();
            ByteArrayPoolSupport.field_f.drawParagraph(var17, 3, 3, -6 + var16.field_y, var16.field_w - 6, 16777215, -1, 0, 1, ByteArrayPoolSupport.field_f.field_S + ByteArrayPoolSupport.field_f.field_x);
            Cp1252TextSupport.expandSpriteOutline(var16.field_y, 3, 0, var16.field_w, 1, 0, 0, var16);
            InteractiveWidget.field_D.bindAsRenderTarget();
            var16.draw(-InteractiveWidget.field_D.field_D + 199, -InteractiveWidget.field_D.field_v + 83);
            SoftwareRasterizer.setRasterBuffer(var30, var2Lifetime2, var3Lifetime2);
            SoftwareRasterizer.restoreClip(AlienBackgroundArtwork.field_d);
          }
          if (null != QuickChatParameterType.field_e &&
            null != ByteArrayPoolSupport.field_f) {
            var31 = SoftwareRasterizer.field_l;
            var2Lifetime3 = SoftwareRasterizer.field_k;
            var3Lifetime3 = SoftwareRasterizer.field_c;
            SoftwareRasterizer.saveClip(AlienBackgroundArtwork.field_d);
            var4 = ByteArrayPoolSupport.field_f.maxLineWidth(StartupMeshMaterial.field_b, 640) + 6;
            var5Lifetime1 = 20 + var4 + QuickChatParameterType.field_e.field_z;
            var6Lifetime2 = 427 - var5Lifetime1 / 2;
            var7Lifetime2 = var6Lifetime2 - (-QuickChatParameterType.field_e.field_z - 20);
            InteractiveWidget.field_D.bindAsRenderTarget();
            ByteArrayPoolSupport.field_f.drawString(StartupMeshMaterial.field_b, -InteractiveWidget.field_D.field_D + var7Lifetime2, ByteArrayPoolSupport.field_f.field_S + (ByteArrayPoolSupport.field_f.field_x - InteractiveWidget.field_D.field_v + 155), 16777215, -1);
            Cp1252TextSupport.expandSpriteOutline(var4, 3, 0, 50, 1, -InteractiveWidget.field_D.field_v + 155, var7Lifetime2 + (-InteractiveWidget.field_D.field_D - 4), InteractiveWidget.field_D);
            var8Lifetime1 = -((-ByteArrayPoolSupport.field_f.field_S - ByteArrayPoolSupport.field_f.field_x + (QuickChatParameterType.field_e.field_C - 3)) / 2) - InteractiveWidget.field_D.field_v + 155;
            QuickChatParameterType.field_e.draw(var6Lifetime2 - InteractiveWidget.field_D.field_D, var8Lifetime1);
            SoftwareRasterizer.setRasterBuffer(var31, var2Lifetime3, var3Lifetime3);
            SoftwareRasterizer.restoreClip(AlienBackgroundArtwork.field_d);
            QuickChatParameterType.field_e = null;
          }
          SoftwareRasterizer.saveClip(AlienBackgroundArtwork.field_d);
          SoftwareRasterizer.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, IntHashTable.field_d, TextLayout.field_d);
          SoftwareRasterizer.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, IntHashTable.field_d, TextLayout.field_d);
          if (null != DelegatingCanvas.field_c) {
            DelegatingCanvas.field_c.draw(0, 0);
          }
          if (StartupProgressPainter.field_d != null) {
            StartupProgressPainter.field_d.draw(0, 0);
          }
          InteractiveWidget.field_D.draw(0, 0);
          if (null != RichTextWidget.field_L) {
            RichTextWidget.field_L.draw(0, 0);
          }
          if (GouraudRasterizer.field_b != null &&
            null != DualLinkNode.field_r) {
            GouraudRasterizer.field_b.draw(231, 390);
            var1 = ClientSocketSupport.field_d;
            if (ArchiveRequest.field_w.field_f == 0) {
              var1 = GameMenuLayout.field_c;
            }
            var1.draw(0, 0);
            stackIn_51_0 = 40;
            stackIn_51_1 = 0;
            stackIn_51_2 = ModalDialogHost.field_L;
            if (ArchiveRequest.field_w.field_f == 0) {
              stackIn_52_3 = 4;
            } else {
              stackIn_52_3 = 3;
            }
            var2Lifetime4 = stackIn_51_0 + (ModalDialogHost.sampleFixedPointSine(stackIn_51_1, stackIn_51_2 << stackIn_52_3) * 40 >> 16);
            if (var2Lifetime4 > 0) {
              GouraudRasterizer.field_b.drawAdditive(230, 389, var2Lifetime4);
              GouraudRasterizer.field_b.drawAdditive(232, 389, var2Lifetime4);
              GouraudRasterizer.field_b.drawAdditive(232, 391, var2Lifetime4);
              GouraudRasterizer.field_b.drawAdditive(230, 391, var2Lifetime4);
              var1.drawAdditive(1, 1, var2Lifetime4);
              var1.drawAdditive(-1, 1, var2Lifetime4);
              var1.drawAdditive(1, -1, var2Lifetime4);
              var1.drawAdditive(-1, -1, var2Lifetime4);
            }
            stackIn_58_0 = (ArchiveRequest.field_w.field_f == 0);
            OutgoingClientTraffic.drawMembershipButtonHighlight(stackIn_58_0, KeyboardListenerRemoval.field_c, ProxySocketConnector.field_o, true);
          }
          if (null != GouraudRasterizer.field_b &&
            DualLinkNode.field_r != null) {
            GouraudRasterizer.field_b.draw(434, 390);
            WhirlpoolHasher.field_f.draw(0, 0);
            if (ArchiveRequest.field_w.field_f == 1) {
              TextHotspotBounds.recolorGreenPixelsInRegion(7 * GouraudRasterizer.field_b.field_w / 12, -4 + GouraudRasterizer.field_b.field_y, 392, 64, (byte) -73, 436);
            }
            stackIn_67_0 = (1 == ArchiveRequest.field_w.field_f);
            OutgoingClientTraffic.drawMembershipButtonHighlight(stackIn_67_0, AccountRegistrationPanel.field_N, StatefulWidgetStyle.field_A, true);
          }
          if (ByteArrayPoolSupport.field_c != null) {
            var1_int = -(ByteArrayPoolSupport.field_c.field_C / 2) + 357;
            ByteArrayPoolSupport.field_c.draw(-ByteArrayPoolSupport.field_c.field_z + 269, var1_int);
            ArchiveRequest.field_x.draw(586, var1_int);
            if (ClientPreferencesSupport.field_g > var1_int &&
              var1_int + ByteArrayPoolSupport.field_c.field_w > ClientPreferencesSupport.field_g) {
              var2Lifetime5 = 40 + (ModalDialogHost.sampleFixedPointSine(0, ModalDialogHost.field_L << 4) * 40 >> 16);
              if (var2Lifetime5 <= 0) {
                ArchiveProvider.drawMembershipScreenshotPreview(139);
                ByteStorage.field_c[MusicPatch.field_k].draw(269, 340);
                return;
              }
              if (ParticleTrail.field_c > -ByteArrayPoolSupport.field_c.field_y + 269 &&
                ParticleTrail.field_c < 269) {
                ByteArrayPoolSupport.field_c.drawAdditive(-1 + (269 - ByteArrayPoolSupport.field_c.field_z), -1 + var1_int, var2Lifetime5);
                ByteArrayPoolSupport.field_c.drawAdditive(270 - ByteArrayPoolSupport.field_c.field_z, var1_int - 1, var2Lifetime5);
                ByteArrayPoolSupport.field_c.drawAdditive(-1 + (269 - ByteArrayPoolSupport.field_c.field_z), var1_int + 1, var2Lifetime5);
                ByteArrayPoolSupport.field_c.drawAdditive(-ByteArrayPoolSupport.field_c.field_z + 270, 1 + var1_int, var2Lifetime5);
              } else {
                if (ParticleTrail.field_c > 586 &&
                  ByteArrayPoolSupport.field_c.field_y + 586 > ParticleTrail.field_c) {
                  ArchiveRequest.field_x.drawAdditive(585, -1 + var1_int, var2Lifetime5);
                  ArchiveRequest.field_x.drawAdditive(587, var1_int - 1, var2Lifetime5);
                  ArchiveRequest.field_x.drawAdditive(585, 1 + var1_int, var2Lifetime5);
                  ArchiveRequest.field_x.drawAdditive(587, var1_int + 1, var2Lifetime5);
                }
              }
            }
          }
          ArchiveProvider.drawMembershipScreenshotPreview(139);
          ByteStorage.field_c[MusicPatch.field_k].draw(269, 340);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1_ref), "bg.D(" + param0 + ')');
        }
    }

    public static void resetStaticState(byte param0) {
        field_p = null;
        if (param0 != 102) {
          field_k = 75;
        }
        field_t = null;
        field_q = null;
    }

    final static HighscoreTableRequest requestHighscoreTable(int param0, int param1, int param2, byte param3, int param4) {
        int var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param3 > -104) {
          return (HighscoreTableRequest) null;
        }
        HighscoreTableRequest var5 = (HighscoreTableRequest) (AchievementSubmission.field_i.beginForward(-11151));
        while (var5 != null) {
          if (~param1 == ~var5.field_i) {
            return var5;
          }
          var5 = (HighscoreTableRequest) (AchievementSubmission.field_i.nextForward(0));
        }
        var5 = new HighscoreTableRequest();
        var5.field_i = param1;
        var5.field_h = param0;
        var5.field_m = param4;
        AchievementSubmission.field_i.addLast(var5, 255);
        LevelArchiveSupport.writeHighscoreTableRequestPacket(param2, (byte) -79, var5);
        return var5;
    }

    HighscoreSubmissionRequest(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        int fieldTemp$0 = 0;
        try {
          this.field_o = param2;
          this.field_s = param3;
          this.field_j = param4;
          this.field_u = param0;
          this.field_l = param6;
          this.field_m = param1;
          fieldTemp$0 = UiWidget.field_i;
          UiWidget.field_i = UiWidget.field_i + 1;
          this.field_i = 65535 & fieldTemp$0;
          this.field_h = param5;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "bg.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_p = "Highscores";
    }
}
