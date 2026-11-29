/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BenefitsScreenResources {
    static String field_e;
    static String field_g;
    static int field_c;
    static boolean field_f;
    static AccountCreationPhaseAndText field_a;
    static Sprite[] field_b;
    static String[] field_d;

    final static void drawMembershipBenefitsScreen(int param0) {
        int stackIn_48_0 = 0;
        int stackIn_48_1 = 0;
        int stackIn_49_2 = 0;
        int stackIn_53_0 = 0;
        boolean stackIn_54_1 = false;
        int stackIn_61_0 = 0;
        boolean stackIn_62_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        Sprite var2_ref_hl = null;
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
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var3Lifetime4;
        int var3Lifetime5;
        int var5Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var9_intLifetime1;
        int var9_intLifetime2;
        int var9_intLifetime3;
        var10 = StarCannon.field_A;
        try {
          if (CalendarAndArchiveResources.field_a != null &&
            CalendarAndArchiveResources.field_a.ensureIndexLoaded((byte) 106) &&
            CalendarAndArchiveResources.field_a.tryLoadGroupByName("benefits", -9883) &&
            null != AccountRequestState.field_a &&
            AccountRequestState.field_a.ensureIndexLoaded((byte) 110) &&
            AccountRequestState.field_a.tryLoadGroupByName("benefits", -9883)) {
            DelayedPcmStream.field_k = DequeWidgetContainer.loadNamedSprite("benefits", 32, "headline", CalendarAndArchiveResources.field_a);
            ConfirmedEmailAvailabilityValidator.field_q = DequeWidgetContainer.loadNamedSprite("benefits", 86, "blurbpane", CalendarAndArchiveResources.field_a);
            PasswordHintAndPopupResources.field_a = DequeWidgetContainer.loadNamedSprite("benefits", 106, "button", CalendarAndArchiveResources.field_a);
            PendingHighscoreSubmission.field_f = DequeWidgetContainer.loadNamedSprite("benefits", 17, "signup_text", CalendarAndArchiveResources.field_a);
            SpriteState.field_z = DequeWidgetContainer.loadNamedSprite("benefits", 71, "menu_text", CalendarAndArchiveResources.field_a);
            KeyboardInput.field_c = DequeWidgetContainer.loadNamedSprite("benefits", 32, "button_frame", CalendarAndArchiveResources.field_a);
            AccountCreationPhaseAndText.field_b = DequeWidgetContainer.loadNamedSprite("benefits", 123, "arrow", CalendarAndArchiveResources.field_a);
            HighscoreAndBackdropResources.field_b = (BitmapFont) ((Object) UsernameLoginCredentials.loadBitmapFontByName("benefits", CalendarAndArchiveResources.field_a, "large_font", -1, AccountRequestState.field_a));
            QuickChatHelpAndProjection.field_d = (BitmapFont) ((Object) UsernameLoginCredentials.loadBitmapFontByName("benefits", CalendarAndArchiveResources.field_a, "small_font", -1, AccountRequestState.field_a));
            var28 = SoftwareRasterizer.field_a;
            var2 = SoftwareRasterizer.field_j;
            var3 = SoftwareRasterizer.field_f;
            SoftwareRasterizer.saveClip(GameTitleAndFullscreenText.field_b);
            var11 = new Sprite(4 + AccountCreationPhaseAndText.field_b.field_u, 4 + AccountCreationPhaseAndText.field_b.field_v);
            var11.bindAsRenderTarget();
            AccountCreationPhaseAndText.field_b.drawGrayModulated(2, 2, ByteArrayPoolSupport.field_c);
            LoginCredentials.expandSpriteOutline(0, 0, 2, var11.field_v, false, 1, var11, var11.field_u);
            AccountCreationPhaseAndText.field_b = var11;
            LoginIdentifier.field_b = AccountCreationPhaseAndText.field_b.copyMirroredHorizontally();
            var12 = new Sprite(195, 221);
            var6 = var12.field_u / 2;
            var12.bindAsRenderTarget();
            HighscoreAndBackdropResources.field_b.drawCentred(ChatRecordAndNameSuggestionText.substituteIndexedPlaceholders(NetworkArchiveRequest.field_x, -103, new String[]{CachedArchiveSource.field_q}), var6, 40, 16777215, -1);
            QuickChatHelpAndProjection.field_d.drawCentred(ChatRecordAndNameSuggestionText.substituteIndexedPlaceholders(AppletWindowAndBenefitsState.field_c, 118, new String[]{CachedArchiveSource.field_q}), var6, 60, 16777215, -1);
            HighscoreAndBackdropResources.field_b.drawCentred(ChatRecordAndNameSuggestionText.substituteIndexedPlaceholders(DequeWidgetContainer.field_t, 118, new String[]{ClientException.field_c}), var6, 110, 16777215, -1);
            QuickChatHelpAndProjection.field_d.drawCentred(ChatRecordAndNameSuggestionText.substituteIndexedPlaceholders(InstructionsAndAchievementResources.field_a, -15, new String[]{ClientException.field_c}), var6, 130, 16777215, -1);
            HighscoreAndBackdropResources.field_b.drawCentred(PulsePowerAndExclusiveText.field_a, var6, 180, 16777215, -1);
            QuickChatHelpAndProjection.field_d.drawCentred(RegistrationAndArchiveErrorText.field_a, var6, 200, 16777215, -1);
            LoginCredentials.expandSpriteOutline(0, 0, 3, var12.field_v, false, 1, var12, var12.field_u);
            ConfirmedEmailAvailabilityValidator.field_q.bindAsRenderTarget();
            var12.draw(18 - ConfirmedEmailAvailabilityValidator.field_q.field_w, -ConfirmedEmailAvailabilityValidator.field_q.field_y + 241);
            for (var7 = 0; var7 < ReflectionCheckRequest.field_t.length; var7++) {
              ValidationStatusWidget.field_I[var7].bindAsRenderTarget();
              QuickChatHelpAndProjection.field_d.drawParagraph(ReflectionCheckRequest.field_t[var7], 3, 3, ValidationStatusWidget.field_I[var7].field_u - 6, ValidationStatusWidget.field_I[var7].field_v - 6, ByteArrayPoolSupport.field_c, -1, 1, 1, QuickChatHelpAndProjection.field_d.field_p + QuickChatHelpAndProjection.field_d.field_q);
              LoginCredentials.expandSpriteOutline(0, 0, 3, ValidationStatusWidget.field_I[var7].field_v, false, 1, ValidationStatusWidget.field_I[var7], ValidationStatusWidget.field_I[var7].field_u);
            }
            ReflectionCheckRequest.field_t = null;
            SecondaryNodeQueueWithCursor.field_a = PendingHighscoreSubmission.field_f.copy();
            SecondaryNodeQueueWithCursor.field_a.bindAsRenderTarget();
            ReflectionReplyAndUiResources.retintGreenRasterPixels(0, SoftwareRasterizer.field_j, 2 * SoftwareRasterizer.field_f / 3, 0, 64, true);
            SoftwareRasterizer.setRasterBuffer(var28, var2, var3);
            SoftwareRasterizer.restoreClip(GameTitleAndFullscreenText.field_b);
            CanvasAndAudioSetup.field_d = (-KeyboardInput.field_c.field_v + PasswordHintAndPopupResources.field_a.field_v) / 2 + 390;
            TextLineMetrics.field_f = (-KeyboardInput.field_c.field_u + PasswordHintAndPopupResources.field_a.field_u) / 2 + 231;
            CalendarAndArchiveResources.field_a = null;
            TextFieldValidator.field_e = (-KeyboardInput.field_c.field_u + PasswordHintAndPopupResources.field_a.field_u) / 2 + 434;
            ProgressDialog.field_Z = (-KeyboardInput.field_c.field_v + PasswordHintAndPopupResources.field_a.field_v) / 2 + 390;
          }
          if (IntrusiveDequeIterator.field_c == null) {
            return;
          }
          if (PendingHighscoreSubmission.field_l != null &&
            null != HighscoreAndBackdropResources.field_b) {
            var29 = SoftwareRasterizer.field_a;
            var2Lifetime1 = SoftwareRasterizer.field_j;
            var3Lifetime1 = SoftwareRasterizer.field_f;
            SoftwareRasterizer.saveClip(GameTitleAndFullscreenText.field_b);
            var14 = ChatRecordAndNameSuggestionText.substituteIndexedPlaceholders(AccountMenuAndOfferState.field_a, 114, new String[]{ResizableModalDialog.field_N[DialogFrameAndLogoTiming.field_c]});
            var5 = HighscoreAndBackdropResources.field_b.maxLineWidth(var14, AccountNameAvailabilityValidator.field_k);
            var6Lifetime1 = HighscoreAndBackdropResources.field_b.textHeight(var14, AccountNameAvailabilityValidator.field_k, HighscoreAndBackdropResources.field_b.field_p + HighscoreAndBackdropResources.field_b.field_q);
            var7Lifetime1 = BoundedRandomAccessFile.field_f + (AccountNameAvailabilityValidator.field_k - var5) / 2;
            var5 += 6;
            var7Lifetime1 -= 3;
            var8 = ResourceArchive.field_e + (BufferedRandomAccessFile.field_p - var6Lifetime1) / 2;
            var6Lifetime1 += 6;
            if (var7Lifetime1 < 0) {
              var9_int = -var7Lifetime1;
              StatefulWidgetTheme.field_v = StatefulWidgetTheme.field_v - var9_int;
              PendingHighscoreSubmission.field_l.field_x = PendingHighscoreSubmission.field_l.field_x + var9_int * 2;
              PendingHighscoreSubmission.field_l.field_w = PendingHighscoreSubmission.field_l.field_w + var9_int;
              BoundedRandomAccessFile.field_f = BoundedRandomAccessFile.field_f + var9_int;
              var5 = var5 + var9_int * 2;
              var7Lifetime1 = var7Lifetime1 + var9_int;
            }
            var8 -= 3;
            if (var5 + var7Lifetime1 > PendingHighscoreSubmission.field_l.field_x) {
              var9_intLifetime1 = var7Lifetime1 + var5 - PendingHighscoreSubmission.field_l.field_x;
              var5 = var5 + var9_intLifetime1 * 2;
              BoundedRandomAccessFile.field_f = BoundedRandomAccessFile.field_f + var9_intLifetime1;
              StatefulWidgetTheme.field_v = StatefulWidgetTheme.field_v - var9_intLifetime1;
              var7Lifetime1 = var7Lifetime1 + var9_intLifetime1;
              PendingHighscoreSubmission.field_l.field_w = PendingHighscoreSubmission.field_l.field_w + var9_intLifetime1;
              PendingHighscoreSubmission.field_l.field_x = PendingHighscoreSubmission.field_l.field_x + var9_intLifetime1 * 2;
            }
            if (var8 < 0) {
              var9_intLifetime2 = -var8;
              ResourceArchive.field_e = ResourceArchive.field_e + var9_intLifetime2;
              PendingHighscoreSubmission.field_l.field_y = PendingHighscoreSubmission.field_l.field_y + var9_intLifetime2;
              var8 = var8 + var9_intLifetime2;
              PendingHighscoreSubmission.field_l.field_q = PendingHighscoreSubmission.field_l.field_q + 2 * var9_intLifetime2;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime2;
              HighscoreAndBackdropResources.field_e = HighscoreAndBackdropResources.field_e - var9_intLifetime2;
            }
            if (PendingHighscoreSubmission.field_l.field_q < var8 + var6Lifetime1) {
              var9_intLifetime3 = -PendingHighscoreSubmission.field_l.field_q + var6Lifetime1 + var8;
              var8 = var8 + var9_intLifetime3;
              var6Lifetime1 = var6Lifetime1 + var9_intLifetime3 * 2;
              PendingHighscoreSubmission.field_l.field_y = PendingHighscoreSubmission.field_l.field_y + var9_intLifetime3;
              PendingHighscoreSubmission.field_l.field_q = PendingHighscoreSubmission.field_l.field_q + 2 * var9_intLifetime3;
              ResourceArchive.field_e = ResourceArchive.field_e + var9_intLifetime3;
              HighscoreAndBackdropResources.field_e = HighscoreAndBackdropResources.field_e - var9_intLifetime3;
            }
            PendingHighscoreSubmission.field_l.normalizeCanvas();
            var9 = new Sprite(PendingHighscoreSubmission.field_l.field_x, PendingHighscoreSubmission.field_l.field_q);
            var9.bindAsRenderTarget();
            HighscoreAndBackdropResources.field_b.drawParagraph(var14, BoundedRandomAccessFile.field_f, ResourceArchive.field_e, AccountNameAvailabilityValidator.field_k, BufferedRandomAccessFile.field_p, 16777215, -1, 1, 1, HighscoreAndBackdropResources.field_b.field_q + HighscoreAndBackdropResources.field_b.field_p);
            LoginCredentials.expandSpriteOutline(0, 0, 3, var9.field_q, false, 1, var9, var9.field_x);
            PendingHighscoreSubmission.field_l.bindAsRenderTarget();
            var9.draw(0, 0);
            MusicTrackData.field_N = new Sprite(640, 480);
            MusicTrackData.field_N.bindAsRenderTarget();
            PendingHighscoreSubmission.field_l.drawRotated((PendingHighscoreSubmission.field_l.field_x >> 1) + StatefulWidgetTheme.field_v, (PendingHighscoreSubmission.field_l.field_q >> 1) + HighscoreAndBackdropResources.field_e, ArchiveNetworkClient.field_h, 4096);
            PendingHighscoreSubmission.field_l = null;
            MusicTrackData.field_N.trimTransparentBorders();
            SoftwareRasterizer.setRasterBuffer(var29, var2Lifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(GameTitleAndFullscreenText.field_b);
          }
          if (ArchiveRequest.field_q != null &&
            null != QuickChatHelpAndProjection.field_d) {
            var30 = SoftwareRasterizer.field_a;
            var2Lifetime2 = SoftwareRasterizer.field_j;
            var3Lifetime2 = SoftwareRasterizer.field_f;
            SoftwareRasterizer.saveClip(GameTitleAndFullscreenText.field_b);
            var16 = new Sprite(412, 43);
            var17 = ChatRecordAndNameSuggestionText.substituteIndexedPlaceholders(SecondaryNodeQueueWithCursor.field_f, -115, new String[]{ArchiveRequest.field_q});
            ArchiveRequest.field_q = null;
            var16.bindAsRenderTarget();
            QuickChatHelpAndProjection.field_d.drawParagraph(var17, 3, 3, var16.field_u - 6, var16.field_v - 6, 16777215, -1, 0, 1, QuickChatHelpAndProjection.field_d.field_q + QuickChatHelpAndProjection.field_d.field_p);
            LoginCredentials.expandSpriteOutline(0, 0, 3, var16.field_v, false, 1, var16, var16.field_u);
            IntrusiveDequeIterator.field_c.bindAsRenderTarget();
            var16.draw(-IntrusiveDequeIterator.field_c.field_w + 199, 83 - IntrusiveDequeIterator.field_c.field_y);
            SoftwareRasterizer.setRasterBuffer(var30, var2Lifetime2, var3Lifetime2);
            SoftwareRasterizer.restoreClip(GameTitleAndFullscreenText.field_b);
          }
          if (null != SoundCache.field_e &&
            null != QuickChatHelpAndProjection.field_d) {
            var31 = SoftwareRasterizer.field_a;
            var2Lifetime3 = SoftwareRasterizer.field_j;
            var3Lifetime3 = SoftwareRasterizer.field_f;
            SoftwareRasterizer.saveClip(GameTitleAndFullscreenText.field_b);
            var4 = QuickChatHelpAndProjection.field_d.maxLineWidth(RichTextLayout.field_t, 640) + 6;
            var5Lifetime1 = 20 + (SoundCache.field_e.field_x + var4);
            var6Lifetime2 = 427 - var5Lifetime1 / 2;
            var7Lifetime2 = 20 + (var6Lifetime2 + SoundCache.field_e.field_x);
            IntrusiveDequeIterator.field_c.bindAsRenderTarget();
            QuickChatHelpAndProjection.field_d.drawString(RichTextLayout.field_t, -IntrusiveDequeIterator.field_c.field_w + var7Lifetime2, QuickChatHelpAndProjection.field_d.field_q + QuickChatHelpAndProjection.field_d.field_p + (155 - IntrusiveDequeIterator.field_c.field_y), 16777215, -1);
            LoginCredentials.expandSpriteOutline(-4 + (var7Lifetime2 - IntrusiveDequeIterator.field_c.field_w), 155 - IntrusiveDequeIterator.field_c.field_y, 3, 50, false, 1, IntrusiveDequeIterator.field_c, var4);
            var8Lifetime1 = 155 - (IntrusiveDequeIterator.field_c.field_y + (-QuickChatHelpAndProjection.field_d.field_q + (SoundCache.field_e.field_q + (-3 - QuickChatHelpAndProjection.field_d.field_p))) / 2);
            SoundCache.field_e.draw(var6Lifetime2 - IntrusiveDequeIterator.field_c.field_w, var8Lifetime1);
            SoftwareRasterizer.setRasterBuffer(var31, var2Lifetime3, var3Lifetime3);
            SoftwareRasterizer.restoreClip(GameTitleAndFullscreenText.field_b);
            SoundCache.field_e = null;
          }
          SoftwareRasterizer.saveClip(GameTitleAndFullscreenText.field_b);
          SoftwareRasterizer.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, DisplayMode.field_l, TextLineMetrics.field_i);
          SoftwareRasterizer.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, DisplayMode.field_l, TextLineMetrics.field_i);
          var1_int = -21 % ((param0 - 30) / 35);
          if (DelayedPcmStream.field_k != null) {
            DelayedPcmStream.field_k.draw(0, 0);
          }
          if (null != ConfirmedEmailAvailabilityValidator.field_q) {
            ConfirmedEmailAvailabilityValidator.field_q.draw(0, 0);
          }
          IntrusiveDequeIterator.field_c.draw(0, 0);
          if (null != MusicTrackData.field_N) {
            MusicTrackData.field_N.draw(0, 0);
          }
          if (PasswordHintAndPopupResources.field_a != null &&
            null != KeyboardInput.field_c) {
            PasswordHintAndPopupResources.field_a.draw(231, 390);
            var2_ref_hl = PendingHighscoreSubmission.field_f;
            if (0 == EventQueueAndGameDataSupport.field_a.field_k) {
              var2_ref_hl = SecondaryNodeQueueWithCursor.field_a;
            }
            var2_ref_hl.draw(0, 0);
            stackIn_48_0 = 40;
            stackIn_48_1 = Bzip2State.field_a;
            if (EventQueueAndGameDataSupport.field_a.field_k != 0) {
              stackIn_49_2 = 3;
            } else {
              stackIn_49_2 = 4;
            }
            var3Lifetime4 = (stackIn_48_0 * ArchiveProvider.sinFixed2048(stackIn_48_1 << stackIn_49_2, 2047) >> 16) + 40;
            if (var3Lifetime4 > 0) {
              PasswordHintAndPopupResources.field_a.drawAdditive(230, 389, var3Lifetime4);
              PasswordHintAndPopupResources.field_a.drawAdditive(232, 389, var3Lifetime4);
              PasswordHintAndPopupResources.field_a.drawAdditive(232, 391, var3Lifetime4);
              PasswordHintAndPopupResources.field_a.drawAdditive(230, 391, var3Lifetime4);
              var2_ref_hl.drawAdditive(1, 1, var3Lifetime4);
              var2_ref_hl.drawAdditive(-1, 1, var3Lifetime4);
              var2_ref_hl.drawAdditive(1, -1, var3Lifetime4);
              var2_ref_hl.drawAdditive(-1, -1, var3Lifetime4);
            }
            stackIn_53_0 = 112;
            stackIn_54_1 = (0 == EventQueueAndGameDataSupport.field_a.field_k);
            StartupAndTriangleRenderingSupport.drawBenefitsButtonFrameWithIntGuard(stackIn_53_0, stackIn_54_1, TextLineMetrics.field_f, ProgressDialog.field_Z);
          }
          if (PasswordHintAndPopupResources.field_a != null &&
            null != KeyboardInput.field_c) {
            PasswordHintAndPopupResources.field_a.draw(434, 390);
            SpriteState.field_z.draw(0, 0);
            if (EventQueueAndGameDataSupport.field_a.field_k == 1) {
              ReflectionReplyAndUiResources.retintGreenRasterPixels(392, -4 + PasswordHintAndPopupResources.field_a.field_u, 7 * PasswordHintAndPopupResources.field_a.field_v / 12, 436, 64, true);
            }
            stackIn_61_0 = 112;
            stackIn_62_1 = (EventQueueAndGameDataSupport.field_a.field_k == 1);
            StartupAndTriangleRenderingSupport.drawBenefitsButtonFrameWithIntGuard(stackIn_61_0, stackIn_62_1, TextFieldValidator.field_e, CanvasAndAudioSetup.field_d);
          }
          if (AccountCreationPhaseAndText.field_b != null) {
            var2Lifetime4 = -(AccountCreationPhaseAndText.field_b.field_q / 2) + 357;
            AccountCreationPhaseAndText.field_b.draw(-AccountCreationPhaseAndText.field_b.field_x + 269, var2Lifetime4);
            LoginIdentifier.field_b.draw(586, var2Lifetime4);
            if (var2Lifetime4 < PowerupGuideAndOverlaySupport.field_c &&
              AccountCreationPhaseAndText.field_b.field_v + var2Lifetime4 > PowerupGuideAndOverlaySupport.field_c) {
              var3Lifetime5 = (ArchiveProvider.sinFixed2048(Bzip2State.field_a << 4, 2047) * 40 >> 16) + 40;
              if (0 < var3Lifetime5) {
                if (269 - AccountCreationPhaseAndText.field_b.field_u < AgeAndAchievementMenuResources.field_d &&
                  AgeAndAchievementMenuResources.field_d < 269) {
                  AccountCreationPhaseAndText.field_b.drawAdditive(-1 + (-AccountCreationPhaseAndText.field_b.field_x + 269), var2Lifetime4 - 1, var3Lifetime5);
                  AccountCreationPhaseAndText.field_b.drawAdditive(1 + (269 - AccountCreationPhaseAndText.field_b.field_x), -1 + var2Lifetime4, var3Lifetime5);
                  AccountCreationPhaseAndText.field_b.drawAdditive(-AccountCreationPhaseAndText.field_b.field_x + 268, var2Lifetime4 + 1, var3Lifetime5);
                  AccountCreationPhaseAndText.field_b.drawAdditive(269 - AccountCreationPhaseAndText.field_b.field_x + 1, var2Lifetime4 + 1, var3Lifetime5);
                } else {
                  if (AgeAndAchievementMenuResources.field_d > 586 &&
                    AccountCreationPhaseAndText.field_b.field_u + 586 > AgeAndAchievementMenuResources.field_d) {
                    LoginIdentifier.field_b.drawAdditive(585, var2Lifetime4 - 1, var3Lifetime5);
                    LoginIdentifier.field_b.drawAdditive(587, var2Lifetime4 - 1, var3Lifetime5);
                    LoginIdentifier.field_b.drawAdditive(585, var2Lifetime4 + 1, var3Lifetime5);
                    LoginIdentifier.field_b.drawAdditive(587, 1 + var2Lifetime4, var3Lifetime5);
                  }
                }
              }
            }
            RichTextWidget.drawBenefitsScreenshotPreview(-67);
            ValidationStatusWidget.field_I[NetworkGameClient.field_o].draw(269, 340);
          } else {
            RichTextWidget.drawBenefitsScreenshotPreview(-67);
            ValidationStatusWidget.field_I[NetworkGameClient.field_o].draw(269, 340);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "eb.B(" + param0 + ')');
        }
    }

    public static void clearBenefitsAndRegistrationText(boolean param0) {
        field_e = null;
        field_g = null;
        field_b = null;
        if (!param0) {
          BenefitsScreenResources.drawMembershipBenefitsScreen(-99);
        }
        field_d = null;
        field_a = null;
    }

    static {
        field_g = "Passwords must be between 5 and 20 characters long";
        field_b = new Sprite[14];
        field_e = "ESC    Pause and Options";
        field_d = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        field_a = new AccountCreationPhaseAndText();
    }
}
