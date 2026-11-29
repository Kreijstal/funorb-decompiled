/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OverlayMenuAndArchiveSetup {
    static int field_e;
    static RgbSprite[] field_a;
    static RgbSprite field_b;
    static String field_c;
    static int field_d;

    final static void showOverlayMenu(int param0, int param1, boolean param2) {
        int stackIn_65_0 = 0;
        int stackIn_68_0 = 0;
        String[] stackIn_75_0 = null;
        int stackIn_75_1 = 0;
        String stackIn_76_2 = null;
        String[] stackIn_81_0 = null;
        int stackIn_81_1 = 0;
        String stackIn_82_2 = null;
        int stackIn_88_0 = 0;
        boolean stackIn_89_1 = false;
        int stackIn_112_0 = 0;
        int stackIn_113_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var9 = HostileSpawn.field_I ? 1 : 0;
        try {
          TextInputField.field_U = true;
          MenuSelectionInput.field_e = param1;
          if (MenuSelectionInput.field_e == 0) {
            var3_int = RememberedLoginMethod.wrapMenuText(GamePacketDiagnostics.field_c, GameMenuInputDispatcher.field_a, 113, WeightedCacheEntry.field_u, PendingIntegerRecordUpdate.field_p);
            var4 = var3_int + 3;
            FullscreenNoticeType.field_b = new int[var4];
            ByteArrayPoolSupport.field_d = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              FullscreenNoticeType.field_b[var5] = -1;
            }
            FullscreenFocusCanvas.field_k = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              ByteArrayPoolSupport.field_d[var5] = GamePacketDiagnostics.field_c[var5];
            }
            ByteArrayPoolSupport.field_d[-3 + var4] = "";
            ByteArrayPoolSupport.field_d[var4 - 2] = AchievementPagesAndMeshScratch.field_c;
            FullscreenNoticeType.field_b[var4 - 2] = 0;
            FullscreenFocusCanvas.field_k[0] = 4;
            ByteArrayPoolSupport.field_d[var4 - 1] = IsaacGenerator.field_n;
            FullscreenNoticeType.field_b[var4 - 1] = 1;
            FullscreenFocusCanvas.field_k[1] = 5;
          } else if (MenuSelectionInput.field_e == 1) {
            var3_int = RememberedLoginMethod.wrapMenuText(GamePacketDiagnostics.field_c, GameMenuInputDispatcher.field_a, 105, WeightedCacheEntry.field_u, PendingIntegerRecordUpdate.field_p);
            var4 = var3_int + 2;
            ByteArrayPoolSupport.field_d = new String[var4];
            FullscreenNoticeType.field_b = new int[var4];
            for (var5 = 0; var4 > var5; var5++) {
              FullscreenNoticeType.field_b[var5] = -1;
            }
            FullscreenFocusCanvas.field_k = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              ByteArrayPoolSupport.field_d[var5] = GamePacketDiagnostics.field_c[var5];
            }
            ByteArrayPoolSupport.field_d[-2 + var4] = "";
            ByteArrayPoolSupport.field_d[var4 - 1] = IsaacGenerator.field_n;
            FullscreenNoticeType.field_b[-1 + var4] = 0;
            FullscreenFocusCanvas.field_k[0] = 5;
          } else if (2 != MenuSelectionInput.field_e) {
            if (MenuSelectionInput.field_e == 3) {
              if (GamePacketDiagnostics.field_b.privilegedTasksEnabled) {
                var3_int = RememberedLoginMethod.wrapMenuText(GamePacketDiagnostics.field_c, GameMenuInputDispatcher.field_a, 98, WeightedCacheEntry.field_u, ClientContextException.field_e);
              } else {
                var3_int = RememberedLoginMethod.wrapMenuText(GamePacketDiagnostics.field_c, GameMenuInputDispatcher.field_a, 50, WeightedCacheEntry.field_u, MissionMusicFader.field_z);
              }
              var4 = var3_int + 2;
              ByteArrayPoolSupport.field_d = new String[var4];
              FullscreenNoticeType.field_b = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                FullscreenNoticeType.field_b[var5] = -1;
              }
              FullscreenFocusCanvas.field_k = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                ByteArrayPoolSupport.field_d[var5] = GamePacketDiagnostics.field_c[var5];
              }
              ByteArrayPoolSupport.field_d[-2 + var4] = "";
              ByteArrayPoolSupport.field_d[var4 - 1] = IsaacGenerator.field_n;
              FullscreenNoticeType.field_b[-1 + var4] = 0;
              FullscreenFocusCanvas.field_k[0] = 5;
            } else if (4 == MenuSelectionInput.field_e) {
              var3_int = RememberedLoginMethod.wrapMenuText(GamePacketDiagnostics.field_c, GameMenuInputDispatcher.field_a, param0 ^ 119, WeightedCacheEntry.field_u, StatefulWidgetRenderer.field_y);
              var4 = 2 + var3_int;
              FullscreenNoticeType.field_b = new int[var4];
              ByteArrayPoolSupport.field_d = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                FullscreenNoticeType.field_b[var5] = -1;
              }
              FullscreenFocusCanvas.field_k = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                ByteArrayPoolSupport.field_d[var5] = GamePacketDiagnostics.field_c[var5];
              }
              ByteArrayPoolSupport.field_d[var4 - 2] = "";
              ByteArrayPoolSupport.field_d[var4 - 1] = IsaacGenerator.field_n;
              FullscreenNoticeType.field_b[-1 + var4] = 0;
              FullscreenFocusCanvas.field_k[0] = 5;
            } else {
              if (5 != MenuSelectionInput.field_e) {
                throw new IllegalArgumentException();
              }
              var3_int = RememberedLoginMethod.wrapMenuText(GamePacketDiagnostics.field_c, GameMenuInputDispatcher.field_a, 62, WeightedCacheEntry.field_u, InteractiveWidget.field_y);
              var4 = 3 + var3_int;
              ByteArrayPoolSupport.field_d = new String[var4];
              FullscreenNoticeType.field_b = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                FullscreenNoticeType.field_b[var5] = -1;
              }
              FullscreenFocusCanvas.field_k = new int[2];
              for (var5 = 0; var3_int > var5; var5++) {
                ByteArrayPoolSupport.field_d[var5] = GamePacketDiagnostics.field_c[var5];
              }
              ByteArrayPoolSupport.field_d[var4 - 3] = "";
              ByteArrayPoolSupport.field_d[var4 - 2] = field_c;
              FullscreenNoticeType.field_b[-2 + var4] = 0;
              FullscreenFocusCanvas.field_k[0] = 3;
              ByteArrayPoolSupport.field_d[-1 + var4] = IsaacGenerator.field_n;
              FullscreenNoticeType.field_b[var4 - 1] = 1;
              FullscreenFocusCanvas.field_k[1] = 5;
            }
          } else {
            var3_int = RememberedLoginMethod.wrapMenuText(GamePacketDiagnostics.field_c, GameMenuInputDispatcher.field_a, 53, WeightedCacheEntry.field_u, AccountTextAndPasswordRules.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, param0 + 108, ImageProducerRasterBuffer.field_l));
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(GamePacketDiagnostics.field_c[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            EmailFormatValidator.field_o = new String[var4];
            ArrayBlockSupport.copyObjectRange(GamePacketDiagnostics.field_c, 0, EmailFormatValidator.field_o, 0, var4);
            WorldObject.field_k = new String[-1 - var4 + var3_int];
            ArrayBlockSupport.copyObjectRange(GamePacketDiagnostics.field_c, 1 + var4, WorldObject.field_k, 0, -var4 + (var3_int - 1));
            var3_int = RememberedLoginMethod.wrapMenuText(GamePacketDiagnostics.field_c, GameMenuInputDispatcher.field_a, param0 ^ 102, WeightedCacheEntry.field_u, AccountTextAndPasswordRules.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, param0 ^ 70, MeshFaceBucketsAndSoundEffects.field_d));
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(GamePacketDiagnostics.field_c[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            ModalDialogHost.field_D = new String[var4];
            ArrayBlockSupport.copyObjectRange(GamePacketDiagnostics.field_c, 0, ModalDialogHost.field_D, 0, var4);
            EncodedNameCredentials.field_j = new String[var3_int - var4 - 1];
            ArrayBlockSupport.copyObjectRange(GamePacketDiagnostics.field_c, 1 + var4, EncodedNameCredentials.field_j, 0, -var4 + var3_int - 1);
            if (EmailFormatValidator.field_o.length >= ModalDialogHost.field_D.length) {
              stackIn_65_0 = EmailFormatValidator.field_o.length;
            } else {
              stackIn_65_0 = ModalDialogHost.field_D.length;
            }
            var5 = stackIn_65_0;
            if (WorldObject.field_k.length < EncodedNameCredentials.field_j.length) {
              stackIn_68_0 = EncodedNameCredentials.field_j.length;
            } else {
              stackIn_68_0 = WorldObject.field_k.length;
            }
            var6 = stackIn_68_0;
            var7 = var6 + (var5 + 7);
            FullscreenNoticeType.field_b = new int[var7];
            ByteArrayPoolSupport.field_d = new String[var7];
            for (var8 = 0; var8 < var7; var8++) {
              FullscreenNoticeType.field_b[var8] = -1;
            }
            ByteArrayPoolSupport.field_d[1] = ValidationStatusWidget.field_X;
            FullscreenNoticeType.field_b[1] = 0;
            FullscreenFocusCanvas.field_k = new int[2];
            ByteArrayPoolSupport.field_d[0] = ArchiveSourceManager.field_e;
            ByteArrayPoolSupport.field_d[2] = LeaderboardRankingState.field_d;
            FullscreenFocusCanvas.field_k[0] = 5;
            FullscreenFocusCanvas.field_k[1] = 2;
            ByteArrayPoolSupport.field_d[4] = BreachMissionScript.field_f;
            FullscreenNoticeType.field_b[3] = 1;
            ByteArrayPoolSupport.field_d[5] = "";
            ByteArrayPoolSupport.field_d[3] = AsyncUrlDownload.field_i;
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_75_0 = ByteArrayPoolSupport.field_d;
              stackIn_75_1 = 6 + var8Lifetime2;
              if (ModalDialogHost.field_D.length + (var8Lifetime2 - var5) < 0) {
                stackIn_76_2 = "";
              } else {
                stackIn_76_2 = ModalDialogHost.field_D[ModalDialogHost.field_D.length + (var8Lifetime2 - var5)];
              }
              stackIn_75_0[stackIn_75_1] = stackIn_76_2;
            }
            ByteArrayPoolSupport.field_d[6 + var5] = null;
            FullscreenNoticeType.field_b[6 + var5] = -2;
            for (var8Lifetime3 = 0; var8Lifetime3 < var6; var8Lifetime3++) {
              stackIn_81_0 = ByteArrayPoolSupport.field_d;
              stackIn_81_1 = var8Lifetime3 + 7 + var5;
              if (EncodedNameCredentials.field_j.length <= var8Lifetime3) {
                stackIn_82_2 = "";
              } else {
                stackIn_82_2 = EncodedNameCredentials.field_j[var8Lifetime3];
              }
              stackIn_81_0[stackIn_81_1] = stackIn_82_2;
            }
            VerticalScrollbar.field_Rb = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
          }
          NameSuggestionsPanel.field_F.field_b = FullscreenFocusCanvas.field_k.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < ByteArrayPoolSupport.field_d.length; var4Lifetime1++) {
            stackIn_88_0 = 110;
            stackIn_89_1 = !(FullscreenNoticeType.field_b[var4Lifetime1] < 0);
            var5Lifetime1 = ResizableModalDialog.measureMenuTextWidth(stackIn_88_0, stackIn_89_1, ByteArrayPoolSupport.field_d[var4Lifetime1]);
            if (var3_intLifetime1 < var5Lifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (MenuSelectionInput.field_e == 2) {
            var10 = EmailFormatValidator.field_o;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var5Lifetime2 < var10.length; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = ResizableModalDialog.measureMenuTextWidth(86, false, var11);
              if (var3_intLifetime1 < var7Lifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = WorldObject.field_k;
            for (var5Lifetime2Lifetime1 = 0; var4_ref_String__Lifetime1.length > var5Lifetime2Lifetime1; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = ResizableModalDialog.measureMenuTextWidth(115, false, var12);
              if (var3_intLifetime1 < var7Lifetime1Lifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          RoutefindingAndMeshBuckets.field_d = -(var3_intLifetime1 >> 1) + (BinarySubmissionAndPickupResources.field_c + var3_intLifetime1);
          CredentialPayloadWriter.field_f = -(var3_intLifetime1 >> 1) + BinarySubmissionAndPickupResources.field_c;
          ArchiveIndex.field_m = (ProxyAuthenticationRequiredException.field_b + PendingServerRequest.field_l << 1) * NameSuggestionsPanel.field_F.field_b;
          for (var4Lifetime2 = 0; var4Lifetime2 < ByteArrayPoolSupport.field_d.length; var4Lifetime2++) {
            stackIn_112_0 = ArchiveIndex.field_m;
            if (FullscreenNoticeType.field_b[var4Lifetime2] < 0) {
              stackIn_113_1 = MouseWheelInput.field_d;
            } else {
              stackIn_113_1 = RasterAndMixerState.field_d;
            }
            ArchiveIndex.field_m = stackIn_112_0 + stackIn_113_1;
          }
          if (param0 != 5) {
            OverlayMenuAndArchiveSetup.clearStaticReferences(36);
          }
          AccountRequestIdentifier.field_g = -(ArchiveIndex.field_m >> 1) + PositionalAmbientSoundLoop.field_l;
          ActiveMissionAndAudioState.field_e = new int[ByteArrayPoolSupport.field_d.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = AccountRequestIdentifier.field_g;
          while (var4Lifetime3 < ByteArrayPoolSupport.field_d.length) {
            var6Lifetime1 = FullscreenNoticeType.field_b[var4Lifetime3];
            if (0 > var6Lifetime1) {
              var5Lifetime3 = var5Lifetime3 + MouseWheelInput.field_d;
            } else {
              var7Lifetime2 = ResizableModalDialog.measureMenuTextWidth(103, true, ByteArrayPoolSupport.field_d[var4Lifetime3]);
              var5Lifetime3 = var5Lifetime3 + PendingServerRequest.field_l;
              var8Lifetime1 = -(var7Lifetime2 >> 1) + BinarySubmissionAndPickupResources.field_c;
              ActiveMissionAndAudioState.field_e[var4Lifetime3] = new int[4];
              ActiveMissionAndAudioState.field_e[var4Lifetime3][0] = -PendingScoreSubmission.field_l + var8Lifetime1;
              ActiveMissionAndAudioState.field_e[var4Lifetime3][1] = var5Lifetime3;
              ActiveMissionAndAudioState.field_e[var4Lifetime3][2] = (PendingScoreSubmission.field_l << 1) + var7Lifetime2;
              var5Lifetime3 = var5Lifetime3 + (RasterAndMixerState.field_d + (PendingServerRequest.field_l + (ProxyAuthenticationRequiredException.field_b << 1)));
              ActiveMissionAndAudioState.field_e[var4Lifetime3][3] = (ProxyAuthenticationRequiredException.field_b << 1) + RasterAndMixerState.field_d;
            }
            var4Lifetime3++;
          }
          if (2 == MenuSelectionInput.field_e) {
            NameSuggestionsPanel.field_F.initializeSelection(param2, 0, -1, -1);
          } else {
            NameSuggestionsPanel.field_F.initializeSelection(param2, 0, PanelTextWidgetRenderer.findSessionOptionAtPoint(2, MousePositionAndCp1252Input.field_c, CachedArchiveSource.field_m), 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var3), "hh.C(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void initializeArchiveServices(int param0, int param1, PlatformTaskDispatcher param2, int param3, String param4, int param5, int param6, int param7, int param8) {
        try {
          CorrectedClientClock.field_a = param6;
          AccountServiceResult.field_k = param2;
          AccountRequestState.field_a = param4;
          if (param8 != -1) {
            OverlayMenuAndArchiveSetup.clearStaticReferences(114);
          }
          RichTextLayout.field_p = param1;
          ProxyAuthenticationRequiredException.field_c = param7;
          ByteStorage.field_a = param0;
          RegistrationAndIntegerParsing.field_a = param3;
          TextHotspotBounds.field_s = param5;
          EditableTextField.field_N = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          GameCanvas.field_c = new DiskCacheWorker(param2);
          AccountHandshakeAndMissionMusic.field_a = new ArchiveSourceManager(EditableTextField.field_N, GameCanvas.field_c);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "hh.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    final static void advanceTimedExplosive(boolean param0, WorldObject param1, int[] param2) {
        int var8_int = 0;
        int stackIn_30_0 = 0;
        WorldObject stackIn_101_0 = null;
        boolean stackIn_102_1 = false;
        RuntimeException stackIn_115_0 = null;
        StringBuilder stackIn_115_1 = null;
        String stackIn_116_2 = null;
        StringBuilder stackIn_118_1 = null;
        String stackIn_119_2 = null;
        RuntimeException decompiledCaughtException = null;
        double var3_double = 0.0;
        RuntimeException var3 = null;
        double var5 = 0.0;
        int var7 = 0;
        double var8 = 0.0;
        int var9 = 0;
        int var10 = 0;
        int var11_int = 0;
        WorldEntity var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var10Lifetime1;
        int var11_intLifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var13Lifetime2;
        int var10Lifetime2;
        var14 = HostileSpawn.field_I ? 1 : 0;
        try {
          var3_double = param1.field_c;
          var5 = 0.0;
          if (param1.field_e < 90) {
            var5 = (double)(90 - param1.field_e) / 150.0;
          }
          if (param0) {
            field_d = -42;
          }
          var7 = TextHotspotBounds.field_m[0].field_j.getClampedTileIndex(-4);
          for (var8_int = 0; var8_int < 10; var8_int++) {
            regionExit1: {
              param1.field_l.offsetAlongHeading(var5, param1.field_c, 127);
              param1.normalizeGridCoordinates(8573);
              var9 = param1.field_j.getClampedTileIndex(-4);
              if (var7 != var9 && (2 == param2[var9] ||
                param2[var9] == 4 ||
                param2[var9] == 3)) {
                param1.field_l.offsetAlongHeading(-var5, param1.field_c, 114);
                param1.normalizeGridCoordinates(8573);
                var10 = 0;
                var11_int = 0;
                if (64.0 <= param1.field_c &&
                  param1.field_c <= 192.0) {
                  var10Lifetime2 = var9 - AccountSessionSnapshot.field_a.field_d;
                } else {
                  var10Lifetime2 = AccountSessionSnapshot.field_a.field_d + var9;
                }
                if (param1.field_c >= 128.0) {
                  var11_intLifetime1 = -1 + var9;
                } else {
                  var11_intLifetime1 = var9 + 1;
                }
                var10Lifetime2 = param2[var10Lifetime2];
                var11_intLifetime1 = param2[var11_intLifetime1];
                if (param1.field_c > 32.0 &&
                  96.0 > param1.field_c) {
                  stackIn_30_0 = 1;
                } else {
                  if (160.0 < param1.field_c) {
                    stackIn_30_0 = (param1.field_c < 224.0) ? 1 : 0;
                  } else {
                    stackIn_30_0 = 0;
                  }
                }
                var12 = stackIn_30_0;
                if (var12 != 0 &&
                  var11_intLifetime1 != 2 &&
                  4 != var11_intLifetime1 &&
                  var11_intLifetime1 != 3) {
                  param1.field_c = -param1.field_c + 256.0;
                } else {
                  if (2 != var10Lifetime2 &&
                    var10Lifetime2 != 4 &&
                    3 != var10Lifetime2) {
                    param1.field_c = 128.0 - param1.field_c;
                    if (!(!(0.0 > param1.field_c))) {
                      param1.field_c = param1.field_c + 256.0;
                    }
                    break regionExit1;
                  }
                  if (var12 == 0 &&
                    var11_intLifetime1 != 2 &&
                    var11_intLifetime1 != 4 &&
                    var11_intLifetime1 != 3) {
                    param1.field_c = -param1.field_c + 256.0;
                  }
                }
              }
            }
            if (param1.field_e < 90) {
              for (var10Lifetime1 = 0; ProxySocketFactory.field_j > var10Lifetime1; var10Lifetime1++) {
                boolean decompiledFrameRemainder0 = true;
                var11 = TextHotspotBounds.field_m[var10Lifetime1];
                var12Lifetime1 = 0;
                if (var11 != null &&
                  var11.field_b) {
                  var13 = var11.field_j.getClampedTileIndex(-4);
                  if (var9 != var13 &&
                    var13 - 1 != var9 &&
                    var9 != -AccountSessionSnapshot.field_a.field_d + var13 &&
                    var9 != var13 - 1 - AccountSessionSnapshot.field_a.field_d) {
                    if (((var11.field_i == 8 ||
                      27 == var11.field_i)) && ((var9 == -2 + (var13 - AccountSessionSnapshot.field_a.field_d) ||
                      var9 == var13 - 2 * AccountSessionSnapshot.field_a.field_d - 1))) {
                      var12Lifetime1 = 1;
                    }
                  } else {
                    var12Lifetime1 = 1;
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  if (var11 != null &&
                    DropTargetWidgetContainer.isDoorOrBarrierTileType(var11.field_i, 1) &&
                    0 != var11.field_h) {
                    var13Lifetime1 = var11.field_j.getClampedTileIndex(-4);
                    if (var13Lifetime1 == var9) {
                      var12Lifetime1 = 1;
                    } else {
                      if (DiskArchiveRequest.isDoorSegmentType(var11.field_i, true)) {
                        if ((var9 == -AccountSessionSnapshot.field_a.field_d + var13Lifetime1)) {
                          var12Lifetime1 = 1;
                        }
                      } else {
                        if ((var13Lifetime1 + 1 == var9)) {
                          var12Lifetime1 = 1;
                        }
                      }
                    }
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    if (20 == var11.field_i) {
                      var13Lifetime2 = var11.field_j.getClampedTileIndex(-4);
                      if (var9 == var13Lifetime2 ||
                        -AccountSessionSnapshot.field_a.field_d + var13Lifetime2 == var9 ||
                        var9 == AccountSessionSnapshot.field_a.field_d + var13Lifetime2) {
                        var12Lifetime1 = 1;
                      }
                    }
                  }
                }
                if (var12Lifetime1 != 0) {
                  param1.field_e = 90;
                  break;
                }
              }
            }
          }
          if (!(256.0 <= param1.field_c)) {
            if (param1.field_c < 0.0) {
              param1.field_c = param1.field_c + 256.0;
            }
          } else {
            param1.field_c = param1.field_c - 256.0;
          }
          var8 = param1.field_c - var3_double;
          if (!(0.0 > var8)) {
            if (256.0 <= var8) {
              var8 = var8 - 256.0;
            }
          } else {
            var8 = var8 + 256.0;
          }
          param1.field_e = param1.field_e + 1;
          if (var8 > 64.0 &&
            var8 < 192.0) {
            stackIn_101_0 = (WorldObject) (param1);
            stackIn_102_1 = !(param1.field_f);
            stackIn_101_0.field_f = stackIn_102_1;
          }
          if (param1.field_e > 100) {
            CredentialPayloadWriter.applyNearbyPlayerKnockback((byte) 64, param1);
            if (param1.field_i == 27) {
              LogoMeshMaterial.spawnRadialEffects(30, param1.field_j, true, 48, param1.field_l, 28);
            }
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_c = (double)(int)(Math.random() * 256.0);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_j.copyCoordinatesFrom((byte) 46, param1.field_j);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.copyFrom(param1.field_l, -28860);
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_e = 0;
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_h = 1;
            AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_i = 12;
            LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
            LogoMeshMaterial.spawnRadialEffects(-1, param1.field_j, true, 32, param1.field_l, 35);
            param1.field_i = -1;
            if (PendingByteArrayRead.field_l == 1) {
              if (!ArchiveNetworkClient.tryAcquireSoundEffectCooldown((byte) 116)) {
                return;
              }
              RasterAndMixerState.field_c.playSample(TickCounterAndSoundEffects.field_a[0], 50, EncodedNameCredentials.field_i);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_115_0 = var3;
          stackIn_115_1 = new StringBuilder().append("hh.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_116_2 = "null";
          } else {
            stackIn_116_2 = "{...}";
          }
          stackIn_118_1 = ((StringBuilder) (Object) stackIn_115_1).append(stackIn_116_2).append(',');
          if (param2 == null) {
            stackIn_119_2 = "null";
          } else {
            stackIn_119_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_115_0), ((StringBuilder) (Object) stackIn_118_1).append(stackIn_119_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          field_a = (RgbSprite[]) null;
        }
        field_c = null;
        field_a = null;
        field_b = null;
    }

    static {
        field_a = new RgbSprite[4];
        field_c = "Try again";
    }
}
