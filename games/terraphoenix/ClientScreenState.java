/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientScreenState extends IntrusiveNode {
    int field_o;
    static String field_h;
    static int field_j;
    static int field_n;
    int field_k;
    static boolean field_l;
    static int field_i;
    static BitmapFont field_m;

    final static boolean isSavedLoginAvailable(boolean param0) {
        if (!param0) {
          ClientScreenState.isAllowedDisplayNameCharacter('ﾠ', (byte) 38);
        }
        return ArchiveSourceManager.field_b;
    }

    final static boolean isAllowedDisplayNameCharacter(char param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        char[] var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        char[] var7 = null;
        RuntimeException decompiledCaughtException = null;
        char[] var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = Terraphoenix.field_V;
        try {
          if (Character.isISOControl(param0)) {
            return false;
          }
          if (AccountServiceResult.isAsciiLetterOrDigit(72, param0)) {
            return true;
          }
          var2_int = -42 % ((param1 - 27) / 40);
          var7 = NodeHashTableIterator.field_a;
          var3 = var7;
          for (var4 = 0; var7.length > var4; var4++) {
            var5 = var7[var4];
            if (var5 == param0) {
              return true;
            }
          }
          var3Lifetime1 = MissionResult.field_a;
          for (var4Lifetime1 = 0; var3Lifetime1.length > var4Lifetime1; var4Lifetime1++) {
            var5Lifetime1 = var3Lifetime1[var4Lifetime1];
            if (param0 == var5Lifetime1) {
              return true;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "ja.A(" + param0 + ',' + param1 + ')');
        }
    }

    final static void pushRasterState(byte param0) {
        RasterStateSnapshot var1 = (RasterStateSnapshot) (RasterSnapshotPool.field_a.removeFirst((byte) 105));
        int var2 = 53 % ((5 - param0) / 43);
        if (var1 == null) {
          var1 = new RasterStateSnapshot();
        }
        var1.captureRasterState(SoftwareRasterizer.field_b, SoftwareRasterizer.field_i, SoftwareRasterizer.field_f, SoftwareRasterizer.field_k, SoftwareRasterizer.field_d, SoftwareRasterizer.field_c, 83, SoftwareRasterizer.field_j);
        SquadEquipmentScreen.field_i.addFirst(var1, -16611);
    }

    final static void configureClientNotice(int param0, boolean param1, int param2) {
        int stackIn_58_0 = 0;
        int stackIn_61_0 = 0;
        String[] stackIn_68_0 = null;
        int stackIn_68_1 = 0;
        String stackIn_69_2 = null;
        String[] stackIn_73_0 = null;
        int stackIn_73_1 = 0;
        int stackIn_73_2 = 0;
        int stackIn_73_3 = 0;
        String stackIn_76_2 = null;
        int stackIn_89_0 = 0;
        boolean stackIn_90_1 = false;
        int stackIn_112_0 = 0;
        int stackIn_113_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        String[] var5_ref_String__ = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        String[] var11 = null;
        String var12 = null;
        String var13 = null;
        String[] var5_ref_String__Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var7Lifetime1;
        int var9Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime2;
        int var9Lifetime3;
        int var6Lifetime2Lifetime1;
        int var8Lifetime1Lifetime1;
        var10 = Terraphoenix.field_V;
        try {
          AppletAndClientServices.field_d = true;
          var3_int = -105 % ((72 - param0) / 48);
          MissionDebriefLabels.field_e = param2;
          if (0 == MissionDebriefLabels.field_e) {
            var4 = DebouncedFieldValidator.wrapNoticeText(DelegatingCanvas.field_d, SoundCache.field_h, -3, ModalDialog.field_F, ResearchScreen.field_c);
            var5 = var4 + 3;
            HighscoreFilterAndRanking.field_d = new String[var5];
            RadialSelectorRenderer.field_a = new int[var5];
            for (var6 = 0; var6 < var5; var6++) {
              RadialSelectorRenderer.field_a[var6] = -1;
            }
            ViewportSizingController.field_l = new int[2];
            for (var6 = 0; var4 > var6; var6++) {
              HighscoreFilterAndRanking.field_d[var6] = ModalDialog.field_F[var6];
            }
            HighscoreFilterAndRanking.field_d[var5 - 3] = "";
            HighscoreFilterAndRanking.field_d[var5 - 2] = BufferedRandomAccessFile.field_g;
            RadialSelectorRenderer.field_a[-2 + var5] = 0;
            ViewportSizingController.field_l[0] = 4;
            HighscoreFilterAndRanking.field_d[var5 - 1] = RasterBuffer.field_e;
            RadialSelectorRenderer.field_a[var5 - 1] = 1;
            ViewportSizingController.field_l[1] = 5;
          } else if (MissionDebriefLabels.field_e == 1) {
            var4 = DebouncedFieldValidator.wrapNoticeText(DelegatingCanvas.field_d, SoundCache.field_h, -3, ModalDialog.field_F, ResearchScreen.field_c);
            var5 = 2 + var4;
            RadialSelectorRenderer.field_a = new int[var5];
            HighscoreFilterAndRanking.field_d = new String[var5];
            for (var6 = 0; var5 > var6; var6++) {
              RadialSelectorRenderer.field_a[var6] = -1;
            }
            ViewportSizingController.field_l = new int[1];
            for (var6 = 0; var4 > var6; var6++) {
              HighscoreFilterAndRanking.field_d[var6] = ModalDialog.field_F[var6];
            }
            HighscoreFilterAndRanking.field_d[-2 + var5] = "";
            HighscoreFilterAndRanking.field_d[var5 - 1] = RasterBuffer.field_e;
            RadialSelectorRenderer.field_a[-1 + var5] = 0;
            ViewportSizingController.field_l[0] = 5;
          } else if (2 != MissionDebriefLabels.field_e) {
            if (3 == MissionDebriefLabels.field_e) {
              if (DirectByteStorage.field_l.privilegedTasksEnabled) {
                var4 = DebouncedFieldValidator.wrapNoticeText(SecondaryNodeDeque.field_d, SoundCache.field_h, -3, ModalDialog.field_F, ResearchScreen.field_c);
              } else {
                var4 = DebouncedFieldValidator.wrapNoticeText(DelayedGamePacket.field_h, SoundCache.field_h, -3, ModalDialog.field_F, ResearchScreen.field_c);
              }
              var5 = 2 + var4;
              HighscoreFilterAndRanking.field_d = new String[var5];
              RadialSelectorRenderer.field_a = new int[var5];
              for (var6 = 0; var6 < var5; var6++) {
                RadialSelectorRenderer.field_a[var6] = -1;
              }
              ViewportSizingController.field_l = new int[1];
              for (var6 = 0; var6 < var4; var6++) {
                HighscoreFilterAndRanking.field_d[var6] = ModalDialog.field_F[var6];
              }
              HighscoreFilterAndRanking.field_d[var5 - 2] = "";
              HighscoreFilterAndRanking.field_d[-1 + var5] = RasterBuffer.field_e;
              RadialSelectorRenderer.field_a[var5 - 1] = 0;
              ViewportSizingController.field_l[0] = 5;
            } else if (MissionDebriefLabels.field_e == 4) {
              var4 = DebouncedFieldValidator.wrapNoticeText(CachedArchiveSource.field_i, SoundCache.field_h, -3, ModalDialog.field_F, ResearchScreen.field_c);
              var5 = var4 + 2;
              RadialSelectorRenderer.field_a = new int[var5];
              HighscoreFilterAndRanking.field_d = new String[var5];
              for (var6 = 0; var5 > var6; var6++) {
                RadialSelectorRenderer.field_a[var6] = -1;
              }
              ViewportSizingController.field_l = new int[1];
              for (var6 = 0; var6 < var4; var6++) {
                HighscoreFilterAndRanking.field_d[var6] = ModalDialog.field_F[var6];
              }
              HighscoreFilterAndRanking.field_d[var5 - 2] = "";
              HighscoreFilterAndRanking.field_d[-1 + var5] = RasterBuffer.field_e;
              RadialSelectorRenderer.field_a[-1 + var5] = 0;
              ViewportSizingController.field_l[0] = 5;
            } else {
              if (5 != MissionDebriefLabels.field_e) {
                throw new IllegalArgumentException();
              }
              var4 = DebouncedFieldValidator.wrapNoticeText(GameArchiveAndMembershipSupport.field_a, SoundCache.field_h, -3, ModalDialog.field_F, ResearchScreen.field_c);
              var5 = 3 + var4;
              HighscoreFilterAndRanking.field_d = new String[var5];
              RadialSelectorRenderer.field_a = new int[var5];
              for (var6 = 0; var6 < var5; var6++) {
                RadialSelectorRenderer.field_a[var6] = -1;
              }
              ViewportSizingController.field_l = new int[2];
              for (var6 = 0; var6 < var4; var6++) {
                HighscoreFilterAndRanking.field_d[var6] = ModalDialog.field_F[var6];
              }
              HighscoreFilterAndRanking.field_d[var5 - 3] = "";
              HighscoreFilterAndRanking.field_d[-2 + var5] = LevelEditor.field_h;
              RadialSelectorRenderer.field_a[var5 - 2] = 0;
              ViewportSizingController.field_l[0] = 3;
              HighscoreFilterAndRanking.field_d[-1 + var5] = RasterBuffer.field_e;
              RadialSelectorRenderer.field_a[var5 - 1] = 1;
              ViewportSizingController.field_l[1] = 5;
            }
          } else {
            var4 = DebouncedFieldValidator.wrapNoticeText(MessageKeys.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, -1, DropTargetWidgetContainer.field_H), SoundCache.field_h, -3, ModalDialog.field_F, ResearchScreen.field_c);
            var5 = -1;
            for (var6 = 0; var4 > var6; var6++) {
              if (!"<%0>".equals(ModalDialog.field_F[var6])) {
                continue;
              }
              var5 = var6;
              break;
            }
            if (var5 == -1) {
              throw new IllegalStateException();
            }
            AccountNameAvailabilityValidator.field_r = new String[var5];
            ArrayBlockSupport.copyObjectRange(ModalDialog.field_F, 0, AccountNameAvailabilityValidator.field_r, 0, var5);
            CheckboxHighlightRenderer.field_c = new String[-1 + (var4 - var5)];
            ArrayBlockSupport.copyObjectRange(ModalDialog.field_F, 1 + var5, CheckboxHighlightRenderer.field_c, 0, -1 + var4 - var5);
            var4 = DebouncedFieldValidator.wrapNoticeText(MessageKeys.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, -1, GameLoginFlow.field_b), SoundCache.field_h, -3, ModalDialog.field_F, ResearchScreen.field_c);
            var5 = -1;
            for (var6 = 0; var4 > var6; var6++) {
              if (!"<%0>".equals(ModalDialog.field_F[var6])) {
                continue;
              }
              var5 = var6;
              break;
            }
            if (var5 == -1) {
              throw new IllegalStateException();
            }
            ArchiveIndex.field_c = new String[var5];
            ArrayBlockSupport.copyObjectRange(ModalDialog.field_F, 0, ArchiveIndex.field_c, 0, var5);
            TextValidationResult.field_d = new String[-1 + var4 - var5];
            ArrayBlockSupport.copyObjectRange(ModalDialog.field_F, var5 + 1, TextValidationResult.field_d, 0, -var5 + (var4 - 1));
            if (AccountNameAvailabilityValidator.field_r.length >= ArchiveIndex.field_c.length) {
              stackIn_58_0 = AccountNameAvailabilityValidator.field_r.length;
            } else {
              stackIn_58_0 = ArchiveIndex.field_c.length;
            }
            var6 = stackIn_58_0;
            if (TextValidationResult.field_d.length > CheckboxHighlightRenderer.field_c.length) {
              stackIn_61_0 = TextValidationResult.field_d.length;
            } else {
              stackIn_61_0 = CheckboxHighlightRenderer.field_c.length;
            }
            var7 = stackIn_61_0;
            var8 = 7 + var6 + var7;
            HighscoreFilterAndRanking.field_d = new String[var8];
            RadialSelectorRenderer.field_a = new int[var8];
            for (var9 = 0; var8 > var9; var9++) {
              RadialSelectorRenderer.field_a[var9] = -1;
            }
            HighscoreFilterAndRanking.field_d[0] = BattleIndicatorBuffer.field_c;
            ViewportSizingController.field_l = new int[2];
            HighscoreFilterAndRanking.field_d[1] = BattleUnit.field_o;
            RadialSelectorRenderer.field_a[1] = 0;
            RadialSelectorRenderer.field_a[3] = 1;
            HighscoreFilterAndRanking.field_d[5] = "";
            ViewportSizingController.field_l[1] = 2;
            HighscoreFilterAndRanking.field_d[4] = ProxySocketConnector.field_h;
            HighscoreFilterAndRanking.field_d[3] = ContactListEntry.field_Ob;
            HighscoreFilterAndRanking.field_d[2] = SquadMemberProfile.field_l;
            ViewportSizingController.field_l[0] = 5;
            for (var9Lifetime2 = 0; var9Lifetime2 < var6; var9Lifetime2++) {
              stackIn_68_0 = HighscoreFilterAndRanking.field_d;
              stackIn_68_1 = 6 + var9Lifetime2;
              if (0 <= ArchiveIndex.field_c.length + var9Lifetime2 - var6) {
                stackIn_69_2 = ArchiveIndex.field_c[ArchiveIndex.field_c.length + var9Lifetime2 - var6];
              } else {
                stackIn_69_2 = "";
              }
              stackIn_68_0[stackIn_68_1] = stackIn_69_2;
            }
            HighscoreFilterAndRanking.field_d[6 + var6] = null;
            RadialSelectorRenderer.field_a[var6 + 6] = -2;
            for (var9Lifetime3 = 0; var7 > var9Lifetime3; var9Lifetime3++) {
              stackIn_73_0 = HighscoreFilterAndRanking.field_d;
              stackIn_73_1 = var6 + 7 + var9Lifetime3;
              stackIn_73_2 = ~var9Lifetime3;
              stackIn_73_3 = ~TextValidationResult.field_d.length;
              if (stackIn_73_2 <= stackIn_73_3) {
                stackIn_76_2 = "";
              } else {
                stackIn_76_2 = TextValidationResult.field_d[var9Lifetime3];
              }
              stackIn_73_0[stackIn_73_1] = stackIn_76_2;
            }
            DropTargetWidgetContainer.field_I = BrowserCookieSupport.correctedCurrentTimeMillis(1000);
          }
          ClientNoticeSelectionState.field_i.field_g = ViewportSizingController.field_l.length;
          var4Lifetime1 = 0;
          for (var5Lifetime1 = 0; HighscoreFilterAndRanking.field_d.length > var5Lifetime1; var5Lifetime1++) {
            stackIn_89_0 = 87;
            stackIn_90_1 = !(0 > RadialSelectorRenderer.field_a[var5Lifetime1]);
            var6Lifetime1 = ArchiveLoadRequirement.measureSelectedFontTextWidthWithIntGuard(stackIn_89_0, stackIn_90_1, HighscoreFilterAndRanking.field_d[var5Lifetime1]);
            if (var4Lifetime1 < var6Lifetime1) {
              var4Lifetime1 = var6Lifetime1;
            }
          }
          if (2 == MissionDebriefLabels.field_e) {
            var11 = AccountNameAvailabilityValidator.field_r;
            var5_ref_String__ = var11;
            for (var6Lifetime2 = 0; var11.length > var6Lifetime2; var6Lifetime2++) {
              var12 = var11[var6Lifetime2];
              var8Lifetime1 = ArchiveLoadRequirement.measureSelectedFontTextWidthWithIntGuard(87, false, var12);
              if (var8Lifetime1 > var4Lifetime1) {
                var4Lifetime1 = var8Lifetime1;
              }
            }
            var5_ref_String__Lifetime1 = CheckboxHighlightRenderer.field_c;
            for (var6Lifetime2Lifetime1 = 0; var6Lifetime2Lifetime1 < var5_ref_String__Lifetime1.length; var6Lifetime2Lifetime1++) {
              var13 = var5_ref_String__Lifetime1[var6Lifetime2Lifetime1];
              var8Lifetime1Lifetime1 = ArchiveLoadRequirement.measureSelectedFontTextWidthWithIntGuard(87, false, var13);
              if (var4Lifetime1 < var8Lifetime1Lifetime1) {
                var4Lifetime1 = var8Lifetime1Lifetime1;
              }
            }
          }
          ProgressSubmission.field_o = HighscoreQuery.field_r - (var4Lifetime1 >> 1);
          ProxySocketConnector.field_g = -(var4Lifetime1 >> 1) + (var4Lifetime1 + HighscoreQuery.field_r);
          BufferedRandomAccessFile.field_e = (ChatMessage.field_b + FullscreenStatusDialog.field_ab << 1) * ClientNoticeSelectionState.field_i.field_g;
          for (var5Lifetime2 = 0; var5Lifetime2 < HighscoreFilterAndRanking.field_d.length; var5Lifetime2++) {
            stackIn_112_0 = BufferedRandomAccessFile.field_e;
            if (0 > RadialSelectorRenderer.field_a[var5Lifetime2]) {
              stackIn_113_1 = DelegatingCanvas.field_b;
            } else {
              stackIn_113_1 = StartupMeshRenderer.field_d;
            }
            BufferedRandomAccessFile.field_e = stackIn_112_0 + stackIn_113_1;
          }
          CampaignDataRequest.field_m = -(BufferedRandomAccessFile.field_e >> 1) + DiskArchiveRequest.field_E;
          BrowserCookieSupport.field_d = new int[HighscoreFilterAndRanking.field_d.length][];
          var5Lifetime3 = 0;
          var6Lifetime3 = CampaignDataRequest.field_m;
          while (HighscoreFilterAndRanking.field_d.length > var5Lifetime3) {
            var7Lifetime1 = RadialSelectorRenderer.field_a[var5Lifetime3];
            if (var7Lifetime1 >= 0) {
              var8Lifetime2 = ArchiveLoadRequirement.measureSelectedFontTextWidthWithIntGuard(87, true, HighscoreFilterAndRanking.field_d[var5Lifetime3]);
              var9Lifetime1 = -(var8Lifetime2 >> 1) + HighscoreQuery.field_r;
              var6Lifetime3 = var6Lifetime3 + FullscreenStatusDialog.field_ab;
              BrowserCookieSupport.field_d[var5Lifetime3] = new int[4];
              BrowserCookieSupport.field_d[var5Lifetime3][0] = -BattleIndicator.field_j + var9Lifetime1;
              BrowserCookieSupport.field_d[var5Lifetime3][1] = var6Lifetime3;
              BrowserCookieSupport.field_d[var5Lifetime3][2] = var8Lifetime2 + (BattleIndicator.field_j << 1);
              var6Lifetime3 = var6Lifetime3 + (StartupMeshRenderer.field_d + ((ChatMessage.field_b << 1) + FullscreenStatusDialog.field_ab));
              BrowserCookieSupport.field_d[var5Lifetime3][3] = (ChatMessage.field_b << 1) + StartupMeshRenderer.field_d;
            } else {
              var6Lifetime3 = var6Lifetime3 + DelegatingCanvas.field_b;
            }
            var5Lifetime3++;
          }
          if (MissionDebriefLabels.field_e == 2) {
            ClientNoticeSelectionState.field_i.initializeMenuSelection(-1, param1, -1, -85);
          } else {
            ClientNoticeSelectionState.field_i.initializeMenuSelection(0, param1, ArchiveLoadRequirement.findNoticeMenuItemAt(-93, MouseWheelInput.field_b, DisplayMode.field_j), -85);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var3), "ja.E(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private ClientScreenState() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 3) {
          return;
        }
        field_m = null;
        field_h = null;
    }

    static {
        field_h = "Open options screen";
        field_l = false;
        field_i = 8;
    }
}
