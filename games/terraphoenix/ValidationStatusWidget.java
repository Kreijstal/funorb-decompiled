/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    private Sprite field_U;
    static IndexedSprite field_ab;
    private String field_V;
    static String field_S;
    private int field_W;
    static String field_Z;
    static String field_Y;
    static Sprite field_T;
    private FieldValidator field_X;

    final static void drawMembershipBenefitsPanel(int param0) {
        Sprite var1 = null;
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
        Sprite var9 = null;
        int var10 = 0;
        Sprite var11 = null;
        Sprite var12 = null;
        String var14 = null;
        Sprite var16 = null;
        int[] var27 = null;
        int[] var28 = null;
        int[] var29 = null;
        int[] var30 = null;
        int stackIn_51_0 = 0;
        int stackIn_51_1 = 0;
        int stackIn_51_2 = 0;
        int stackIn_52_3 = 0;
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
        var10 = Terraphoenix.field_V;
        try {
          if (param0 != 28418) {
            field_S = (String) null;
          }
          if (LoginDialogAndParagraphLayout.field_f != null &&
            LoginDialogAndParagraphLayout.field_f.ensureIndexLoaded(0) &&
            LoginDialogAndParagraphLayout.field_f.tryLoadGroupByName(-3, "benefits") &&
            null != ContactLookupAndConnectionTiming.field_d &&
            ContactLookupAndConnectionTiming.field_d.ensureIndexLoaded(param0 ^ 28418) &&
            ContactLookupAndConnectionTiming.field_d.tryLoadGroupByName(param0 ^ -28417, "benefits")) {
            AppletAndClientServices.field_a = IntrusiveNodeHashTable.loadNamedSprite("headline", "benefits", LoginDialogAndParagraphLayout.field_f, -1);
            NumericNameCredentials.field_m = IntrusiveNodeHashTable.loadNamedSprite("blurbpane", "benefits", LoginDialogAndParagraphLayout.field_f, -1);
            StartupMeshRenderer.field_e = IntrusiveNodeHashTable.loadNamedSprite("button", "benefits", LoginDialogAndParagraphLayout.field_f, -1);
            MidiNoteMask.field_p = IntrusiveNodeHashTable.loadNamedSprite("signup_text", "benefits", LoginDialogAndParagraphLayout.field_f, -1);
            ArmorSelection.field_d = IntrusiveNodeHashTable.loadNamedSprite("menu_text", "benefits", LoginDialogAndParagraphLayout.field_f, -1);
            IntrusiveNode.field_f = IntrusiveNodeHashTable.loadNamedSprite("button_frame", "benefits", LoginDialogAndParagraphLayout.field_f, -1);
            AccountConnectionState.field_a = IntrusiveNodeHashTable.loadNamedSprite("arrow", "benefits", LoginDialogAndParagraphLayout.field_f, -1);
            Archive.field_i = (BitmapFont) ((Object) ByteArrayPoolSupport.loadGameBitmapFontByName((byte) 94, ContactLookupAndConnectionTiming.field_d, "benefits", LoginDialogAndParagraphLayout.field_f, "large_font"));
            ClientScreenState.field_m = (BitmapFont) ((Object) ByteArrayPoolSupport.loadGameBitmapFontByName((byte) 94, ContactLookupAndConnectionTiming.field_d, "benefits", LoginDialogAndParagraphLayout.field_f, "small_font"));
            var27 = SoftwareRasterizer.field_i;
            var2 = SoftwareRasterizer.field_k;
            var3 = SoftwareRasterizer.field_j;
            SoftwareRasterizer.saveClip(HighscoreFilterAndRanking.field_a);
            var11 = new Sprite(4 + AccountConnectionState.field_a.field_r, 4 + AccountConnectionState.field_a.field_t);
            var11.bindAsRenderTarget();
            AccountConnectionState.field_a.drawGrayModulated(2, 2, IntegerRecordRequest.field_k);
            ArmourAssetsAndSpriteOutlines.expandSpriteOutline(var11, 0, var11.field_t, 93, 1, 0, 2, var11.field_r);
            AccountConnectionState.field_a = var11;
            BattleSpriteRasterizer.field_a = AccountConnectionState.field_a.copyMirroredHorizontally();
            var12 = new Sprite(195, 221);
            var6 = var12.field_r / 2;
            var12.bindAsRenderTarget();
            Archive.field_i.drawCentred(MessageKeys.substituteIndexedPlaceholders(new String[]{ToggleWidget.field_L}, param0 - 28419, ModalDialogHost.field_J), var6, 40, 16777215, -1);
            ClientScreenState.field_m.drawCentred(MessageKeys.substituteIndexedPlaceholders(new String[]{ToggleWidget.field_L}, -1, SquadMemberProfile.field_a), var6, 60, 16777215, -1);
            Archive.field_i.drawCentred(MessageKeys.substituteIndexedPlaceholders(new String[]{EmailFormatValidator.field_o}, -1, ArchiveProvider.field_b), var6, 110, 16777215, -1);
            ClientScreenState.field_m.drawCentred(MessageKeys.substituteIndexedPlaceholders(new String[]{EmailFormatValidator.field_o}, param0 - 28419, WidgetStyleLayer.field_j), var6, 130, 16777215, -1);
            Archive.field_i.drawCentred(StartupFrameRenderer.field_c, var6, 180, 16777215, -1);
            ClientScreenState.field_m.drawCentred(DirectByteStorage.field_k, var6, 200, 16777215, -1);
            ArmourAssetsAndSpriteOutlines.expandSpriteOutline(var12, 0, var12.field_t, param0 - 28307, 1, 0, 3, var12.field_r);
            NumericNameCredentials.field_m.bindAsRenderTarget();
            var12.draw(18 - NumericNameCredentials.field_m.field_p, 241 - NumericNameCredentials.field_m.field_v);
            for (var7 = 0; var7 < ProgressSubmission.field_j.length; var7++) {
              ArchiveLoadProgress.field_l[var7].bindAsRenderTarget();
              ClientScreenState.field_m.drawParagraph(ProgressSubmission.field_j[var7], 3, 3, -6 + ArchiveLoadProgress.field_l[var7].field_r, ArchiveLoadProgress.field_l[var7].field_t - 6, IntegerRecordRequest.field_k, -1, 1, 1, ClientScreenState.field_m.field_s + ClientScreenState.field_m.field_p);
              ArmourAssetsAndSpriteOutlines.expandSpriteOutline(ArchiveLoadProgress.field_l[var7], 0, ArchiveLoadProgress.field_l[var7].field_t, 69, 1, 0, 3, ArchiveLoadProgress.field_l[var7].field_r);
            }
            ProgressSubmission.field_j = null;
            Bzip2State.field_s = MidiNoteMask.field_p.copy();
            Bzip2State.field_s.bindAsRenderTarget();
            TextHotspotBounds.recolorGreenPixelsInClippedRegion(SoftwareRasterizer.field_k, (byte) -2, 2 * SoftwareRasterizer.field_j / 3, 0, 64, 0);
            SoftwareRasterizer.setRasterBuffer(var27, var2, var3);
            SoftwareRasterizer.restoreClip(HighscoreFilterAndRanking.field_a);
            StartupFrameRenderer.field_d = (-IntrusiveNode.field_f.field_t + StartupMeshRenderer.field_e.field_t) / 2 + 390;
            LoginDialogAndParagraphLayout.field_f = null;
            GameShell.field_C = (-IntrusiveNode.field_f.field_t + StartupMeshRenderer.field_e.field_t) / 2 + 390;
            DirectByteStorage.field_j = (StartupMeshRenderer.field_e.field_r - IntrusiveNode.field_f.field_r) / 2 + 434;
            WeightedObjectCache.field_i = 231 + (-IntrusiveNode.field_f.field_r + StartupMeshRenderer.field_e.field_r) / 2;
          }
          if (Archive.field_d == null) {
            return;
          }
          if (null != BattleIndicatorBuffer.field_e &&
            null != Archive.field_i) {
            var28 = SoftwareRasterizer.field_i;
            var2Lifetime1 = SoftwareRasterizer.field_k;
            var3Lifetime1 = SoftwareRasterizer.field_j;
            SoftwareRasterizer.saveClip(HighscoreFilterAndRanking.field_a);
            var14 = MessageKeys.substituteIndexedPlaceholders(new String[]{QuickChatPhraseRepository.field_b[EditableTextField.field_S]}, -1, HighscoreAndMembershipAssets.field_b);
            var5 = Archive.field_i.maxLineWidth(var14, ClientOverlayPaneRenderer.field_a);
            var6Lifetime1 = Archive.field_i.textHeight(var14, ClientOverlayPaneRenderer.field_a, Archive.field_i.field_s + Archive.field_i.field_p);
            var7Lifetime1 = StartupMeshRenderer.field_b + (ClientOverlayPaneRenderer.field_a - var5) / 2;
            var8 = (AccountDetailsValidation.field_a - var6Lifetime1) / 2 + StartupMesh.field_h;
            var7Lifetime1 -= 3;
            var5 += 6;
            if (var7Lifetime1 < 0) {
              var9_int = -var7Lifetime1;
              StartupMeshRenderer.field_b = StartupMeshRenderer.field_b + var9_int;
              EmailFormatValidator.field_q = EmailFormatValidator.field_q - var9_int;
              var7Lifetime1 = var7Lifetime1 + var9_int;
              BattleIndicatorBuffer.field_e.field_p = BattleIndicatorBuffer.field_e.field_p + var9_int;
              var5 = var5 + var9_int * 2;
              BattleIndicatorBuffer.field_e.field_q = BattleIndicatorBuffer.field_e.field_q + 2 * var9_int;
            }
            var8 -= 3;
            var6Lifetime1 += 6;
            if (var5 + var7Lifetime1 > BattleIndicatorBuffer.field_e.field_q) {
              var9_intLifetime1 = var5 + var7Lifetime1 - BattleIndicatorBuffer.field_e.field_q;
              var5 = var5 + 2 * var9_intLifetime1;
              EmailFormatValidator.field_q = EmailFormatValidator.field_q - var9_intLifetime1;
              StartupMeshRenderer.field_b = StartupMeshRenderer.field_b + var9_intLifetime1;
              var7Lifetime1 = var7Lifetime1 + var9_intLifetime1;
              BattleIndicatorBuffer.field_e.field_p = BattleIndicatorBuffer.field_e.field_p + var9_intLifetime1;
              BattleIndicatorBuffer.field_e.field_q = BattleIndicatorBuffer.field_e.field_q + var9_intLifetime1 * 2;
            }
            if (var8 < 0) {
              var9_intLifetime2 = -var8;
              StartupMesh.field_h = StartupMesh.field_h + var9_intLifetime2;
              BattleIndicatorBuffer.field_e.field_u = BattleIndicatorBuffer.field_e.field_u + var9_intLifetime2 * 2;
              TutorialController.field_h = TutorialController.field_h - var9_intLifetime2;
              var6Lifetime1 = var6Lifetime1 + var9_intLifetime2 * 2;
              BattleIndicatorBuffer.field_e.field_v = BattleIndicatorBuffer.field_e.field_v + var9_intLifetime2;
              var8 = var8 + var9_intLifetime2;
            }
            if (var8 + var6Lifetime1 > BattleIndicatorBuffer.field_e.field_u) {
              var9_intLifetime3 = -BattleIndicatorBuffer.field_e.field_u + (var6Lifetime1 + var8);
              var8 = var8 + var9_intLifetime3;
              BattleIndicatorBuffer.field_e.field_u = BattleIndicatorBuffer.field_e.field_u + var9_intLifetime3 * 2;
              StartupMesh.field_h = StartupMesh.field_h + var9_intLifetime3;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime3;
              BattleIndicatorBuffer.field_e.field_v = BattleIndicatorBuffer.field_e.field_v + var9_intLifetime3;
              TutorialController.field_h = TutorialController.field_h - var9_intLifetime3;
            }
            BattleIndicatorBuffer.field_e.normalizeCanvas();
            var9 = new Sprite(BattleIndicatorBuffer.field_e.field_q, BattleIndicatorBuffer.field_e.field_u);
            var9.bindAsRenderTarget();
            Archive.field_i.drawParagraph(var14, StartupMeshRenderer.field_b, StartupMesh.field_h, ClientOverlayPaneRenderer.field_a, AccountDetailsValidation.field_a, 16777215, -1, 1, 1, Archive.field_i.field_p + Archive.field_i.field_s);
            ArmourAssetsAndSpriteOutlines.expandSpriteOutline(var9, 0, var9.field_u, -86, 1, 0, 3, var9.field_q);
            BattleIndicatorBuffer.field_e.bindAsRenderTarget();
            var9.draw(0, 0);
            GameApplet.field_b = new Sprite(640, 480);
            GameApplet.field_b.bindAsRenderTarget();
            BattleIndicatorBuffer.field_e.drawRotated(EmailFormatValidator.field_q + (BattleIndicatorBuffer.field_e.field_q >> 1), TutorialController.field_h + (BattleIndicatorBuffer.field_e.field_u >> 1), ConfirmedEmailAvailabilityValidator.field_p, 4096);
            BattleIndicatorBuffer.field_e = null;
            GameApplet.field_b.trimTransparentBorders();
            SoftwareRasterizer.setRasterBuffer(var28, var2Lifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(HighscoreFilterAndRanking.field_a);
          }
          if (null != CampaignDataRequest.field_p &&
            null != ClientScreenState.field_m) {
            var29 = SoftwareRasterizer.field_i;
            var2Lifetime2 = SoftwareRasterizer.field_k;
            var3Lifetime2 = SoftwareRasterizer.field_j;
            SoftwareRasterizer.saveClip(HighscoreFilterAndRanking.field_a);
            var16 = new Sprite(412, 43);
            var5_ref_String = MessageKeys.substituteIndexedPlaceholders(new String[]{CampaignDataRequest.field_p}, param0 - 28419, AccountNameAvailabilityValidator.field_p);
            CampaignDataRequest.field_p = null;
            var16.bindAsRenderTarget();
            ClientScreenState.field_m.drawParagraph(var5_ref_String, 3, 3, -6 + var16.field_r, -6 + var16.field_t, 16777215, -1, 0, 1, ClientScreenState.field_m.field_s + ClientScreenState.field_m.field_p);
            ArmourAssetsAndSpriteOutlines.expandSpriteOutline(var16, 0, var16.field_t, -101, 1, 0, 3, var16.field_r);
            Archive.field_d.bindAsRenderTarget();
            var16.draw(199 - Archive.field_d.field_p, 83 - Archive.field_d.field_v);
            SoftwareRasterizer.setRasterBuffer(var29, var2Lifetime2, var3Lifetime2);
            SoftwareRasterizer.restoreClip(HighscoreFilterAndRanking.field_a);
          }
          if (ProgressSubmission.field_h != null &&
            ClientScreenState.field_m != null) {
            var30 = SoftwareRasterizer.field_i;
            var2Lifetime3 = SoftwareRasterizer.field_k;
            var3Lifetime3 = SoftwareRasterizer.field_j;
            SoftwareRasterizer.saveClip(HighscoreFilterAndRanking.field_a);
            var4 = ClientScreenState.field_m.maxLineWidth(MidiNoteMask.field_l, 640) + 6;
            var5Lifetime1 = 20 + (ProgressSubmission.field_h.field_q + var4);
            var6Lifetime2 = -(var5Lifetime1 / 2) + 427;
            var7Lifetime2 = var6Lifetime2 - (-ProgressSubmission.field_h.field_q - 20);
            Archive.field_d.bindAsRenderTarget();
            ClientScreenState.field_m.drawString(MidiNoteMask.field_l, var7Lifetime2 - Archive.field_d.field_p, ClientScreenState.field_m.field_p + 155 - (Archive.field_d.field_v - ClientScreenState.field_m.field_s), 16777215, -1);
            ArmourAssetsAndSpriteOutlines.expandSpriteOutline(Archive.field_d, -4 + var7Lifetime2 - Archive.field_d.field_p, 50, 58, 1, 155 - Archive.field_d.field_v, 3, var4);
            var8Lifetime1 = -Archive.field_d.field_v + (155 - (-ClientScreenState.field_m.field_p + (-ClientScreenState.field_m.field_s - 3 + ProgressSubmission.field_h.field_u)) / 2);
            ProgressSubmission.field_h.draw(var6Lifetime2 - Archive.field_d.field_p, var8Lifetime1);
            SoftwareRasterizer.setRasterBuffer(var30, var2Lifetime3, var3Lifetime3);
            SoftwareRasterizer.restoreClip(HighscoreFilterAndRanking.field_a);
            ProgressSubmission.field_h = null;
          }
          SoftwareRasterizer.saveClip(HighscoreFilterAndRanking.field_a);
          SoftwareRasterizer.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, PacketBuffer.field_h, SoundCache.field_b);
          SoftwareRasterizer.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, PacketBuffer.field_h, SoundCache.field_b);
          if (AppletAndClientServices.field_a != null) {
            AppletAndClientServices.field_a.draw(0, 0);
          }
          if (NumericNameCredentials.field_m != null) {
            NumericNameCredentials.field_m.draw(0, 0);
          }
          Archive.field_d.draw(0, 0);
          if (GameApplet.field_b != null) {
            GameApplet.field_b.draw(0, 0);
          }
          if (null != StartupMeshRenderer.field_e &&
            null != IntrusiveNode.field_f) {
            StartupMeshRenderer.field_e.draw(231, 390);
            var1 = MidiNoteMask.field_p;
            if (0 == ProgressMessageDialog.field_ob.field_h) {
              var1 = Bzip2State.field_s;
            }
            var1.draw(0, 0);
            stackIn_51_0 = 40;
            stackIn_51_1 = 2;
            stackIn_51_2 = ClientException.field_e;
            if (ProgressMessageDialog.field_ob.field_h != 0) {
              stackIn_52_3 = 3;
            } else {
              stackIn_52_3 = 4;
            }
            var2Lifetime4 = (stackIn_51_0 * MessageKeys.sampleMenuSineTable(stackIn_51_1, stackIn_51_2 << stackIn_52_3) >> 16) + 40;
            if (var2Lifetime4 > 0) {
              StartupMeshRenderer.field_e.drawAdditive(230, 389, var2Lifetime4);
              StartupMeshRenderer.field_e.drawAdditive(232, 389, var2Lifetime4);
              StartupMeshRenderer.field_e.drawAdditive(232, 391, var2Lifetime4);
              StartupMeshRenderer.field_e.drawAdditive(230, 391, var2Lifetime4);
              var1.drawAdditive(1, 1, var2Lifetime4);
              var1.drawAdditive(-1, 1, var2Lifetime4);
              var1.drawAdditive(1, -1, var2Lifetime4);
              var1.drawAdditive(-1, -1, var2Lifetime4);
            }
            stackIn_56_0 = StartupFrameRenderer.field_d;
            stackIn_56_1 = -106;
            stackIn_57_2 = (ProgressMessageDialog.field_ob.field_h == 0);
            NanoFrameTimer.drawBenefitsButtonFrameWithIntGuard(stackIn_56_0, stackIn_56_1, stackIn_57_2, WeightedObjectCache.field_i);
          }
          if (null != StartupMeshRenderer.field_e &&
            null != IntrusiveNode.field_f) {
            StartupMeshRenderer.field_e.draw(434, 390);
            ArmorSelection.field_d.draw(0, 0);
            if (1 == ProgressMessageDialog.field_ob.field_h) {
              TextHotspotBounds.recolorGreenPixelsInClippedRegion(StartupMeshRenderer.field_e.field_r - 4, (byte) 123, 7 * StartupMeshRenderer.field_e.field_t / 12, 436, 64, 392);
            }
            stackIn_65_0 = GameShell.field_C;
            stackIn_65_1 = -80;
            stackIn_66_2 = (ProgressMessageDialog.field_ob.field_h == 1);
            NanoFrameTimer.drawBenefitsButtonFrameWithIntGuard(stackIn_65_0, stackIn_65_1, stackIn_66_2, DirectByteStorage.field_j);
          }
          if (null != AccountConnectionState.field_a) {
            var1_int = 357 - AccountConnectionState.field_a.field_u / 2;
            AccountConnectionState.field_a.draw(-AccountConnectionState.field_a.field_q + 269, var1_int);
            BattleSpriteRasterizer.field_a.draw(586, var1_int);
            if (var1_int < MouseWheelInput.field_b &&
              MouseWheelInput.field_b < var1_int + AccountConnectionState.field_a.field_t) {
              var2Lifetime5 = (40 * MessageKeys.sampleMenuSineTable(2, ClientException.field_e << 4) >> 16) + 40;
              if (0 < var2Lifetime5) {
                if (DisplayMode.field_j > -AccountConnectionState.field_a.field_r + 269 &&
                  DisplayMode.field_j < 269) {
                  AccountConnectionState.field_a.drawAdditive(-1 + (-AccountConnectionState.field_a.field_q + 269), var1_int - 1, var2Lifetime5);
                  AccountConnectionState.field_a.drawAdditive(269 - AccountConnectionState.field_a.field_q + 1, -1 + var1_int, var2Lifetime5);
                  AccountConnectionState.field_a.drawAdditive(268 - AccountConnectionState.field_a.field_q, var1_int + 1, var2Lifetime5);
                  AccountConnectionState.field_a.drawAdditive(1 + (269 - AccountConnectionState.field_a.field_q), var1_int + 1, var2Lifetime5);
                } else {
                  if (DisplayMode.field_j > 586) {
                    if (DisplayMode.field_j >= AccountConnectionState.field_a.field_r + 586) {
                      GameScoreAndAchievements.drawBenefitsScreenshotPreview((byte) -85);
                      ArchiveLoadProgress.field_l[ProgressSubmission.field_q].draw(269, 340);
                      return;
                    }
                    BattleSpriteRasterizer.field_a.drawAdditive(585, -1 + var1_int, var2Lifetime5);
                    BattleSpriteRasterizer.field_a.drawAdditive(587, -1 + var1_int, var2Lifetime5);
                    BattleSpriteRasterizer.field_a.drawAdditive(585, 1 + var1_int, var2Lifetime5);
                    BattleSpriteRasterizer.field_a.drawAdditive(587, 1 + var1_int, var2Lifetime5);
                  }
                }
              }
            }
          }
          GameScoreAndAchievements.drawBenefitsScreenshotPreview((byte) -85);
          ArchiveLoadProgress.field_l[ProgressSubmission.field_q].draw(269, 340);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1_ref), "ki.A(" + param0 + ')');
        }
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, DequeCursor.getDefaultLabelPainter(60));
        try {
          this.field_X = param0;
          this.field_V = param1;
          this.setBounds(param3, (byte) 64, param4, param2, param5);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ki.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final boolean takeFocus(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= 2) {
            return false;
          }
          field_Y = (String) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ki.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final String getTooltipText(int param0) {
        if (param0 > 70) {
          return null;
        }
        ValidationStatusWidget.clearDeclaredStaticReferences((byte) -53);
        return null;
    }

    final void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        try {
          this.field_W = this.field_W + 1;
          super.updatePointer(param0, param1, param2, 95);
          if (param3 < 25) {
            field_Y = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ki.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        String var5;
        InputValidationStatus var6;
        TextWidgetRenderer var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        Sprite var14;
        Sprite var15;
        Sprite var16;
        InputValidationStatus var6Lifetime1;
        var13 = Terraphoenix.field_V;
        var6 = this.field_X.getValidationStatus(-16323);
        if (var6 != CheckboxHighlightRenderer.field_d &&
          var6 != EquipmentInstance.field_b) {
          var5 = this.field_X.getValidationMessage((byte) 124);
          if (var5 == null) {
            var5 = this.field_V;
          }
        } else {
          var5 = AchievementUpdateRequest.field_k;
        }
        if (!var5.equals(this.text)) {
          this.text = var5;
          this.rebuildHotspotBounds(true);
        }
        super.drawWidget(param0, -118, param2, param3);
        if (param1 >= -106) {
          field_S = (String) null;
        }
        var6Lifetime1 = this.field_X.getValidationStatus(-16323);
        var8 = (TextWidgetRenderer) ((Object) this.listener);
        var9 = param0 + this.x;
        var10 = var8.getTextOriginY((UiWidget) (this), param3, (byte) -72) + (var8.getTextLayout((UiWidget) (this), -19302).getLayoutHeight(5859) >> 1);
        if (CheckboxHighlightRenderer.field_d != var6Lifetime1 &&
          var6Lifetime1 != EquipmentInstance.field_b) {
          if (FullscreenNoticeType.field_d == var6Lifetime1) {
            var14 = AccountRequestState.field_c[2];
            var14.drawAdditive(var9, -(var14.field_t >> 1) + var10, 256);
          } else if (var6Lifetime1 == AppletAndClientServices.field_c) {
            var15 = AccountRequestState.field_c[1];
            var15.drawAdditive(var9, -(var15.field_t >> 1) + var10, 256);
          }
        } else {
          var16 = AccountRequestState.field_c[0];
          var11 = var16.field_q << 1;
          var12 = var16.field_u << 1;
          if (this.field_U != null &&
            this.field_U.field_r >= var11 &&
            this.field_U.field_t >= var12) {
            IntrusiveNodeHashTable.pushSpriteRenderTarget(1, this.field_U);
            SoftwareRasterizer.clearRaster();
          } else {
            this.field_U = new Sprite(var11, var12);
            IntrusiveNodeHashTable.pushSpriteRenderTarget(1, this.field_U);
          }
          var16.drawRotatedAbout(112, 144, var16.field_q << 4, var16.field_u << 4, -this.field_W << 10, 4096);
          MessageKeys.popRasterState(false);
          this.field_U.drawAdditive(-(var16.field_q >> 1) + var9, -var16.field_u + var10, 256);
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_S = null;
        field_Z = null;
        field_ab = null;
        field_Y = null;
        field_T = null;
        if (param0 >= -50) {
          field_S = (String) null;
        }
    }

    static {
        field_Y = "Enter a password for this account. Try to pick a strong password that can't easily be guessed.";
        field_S = "Loading fonts";
        field_Z = "Retrieve data and evacuate";
    }
}
