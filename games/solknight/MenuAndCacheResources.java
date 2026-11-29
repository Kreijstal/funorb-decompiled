/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class MenuAndCacheResources {
    static int field_b;
    static IntrusiveDeque field_a;
    static byte[][] field_e;
    static String field_f;
    static int field_d;
    static BufferedCacheFile field_c;

    final static void startLoginWithCredentials(String param0, boolean param1, String param2, boolean param3) {
        try {
          if (param1) {
            field_d = 99;
          }
          SoundCache.field_h = param2;
          DualLinkNode.field_j = param0;
          FullscreenStatusDialog.showAccountProgressDialog(param3, NetworkGameClient.field_p, -119);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "hc.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        if (param0 != 25850) {
          field_c = (BufferedCacheFile) null;
        }
        field_e = (byte[][]) null;
        field_f = null;
    }

    final static void showGameOverlay(boolean param0, boolean param1, int param2) {
        int stackIn_64_0 = 0;
        int stackIn_67_0 = 0;
        String[] stackIn_74_0 = null;
        int stackIn_74_1 = 0;
        String stackIn_75_2 = null;
        String[] stackIn_80_0 = null;
        int stackIn_80_1 = 0;
        String stackIn_81_2 = null;
        String stackIn_87_0 = null;
        boolean stackIn_88_1 = false;
        int stackIn_110_0 = 0;
        int stackIn_111_1 = 0;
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
        var9 = SolKnight.field_L ? 1 : 0;
        try {
          AlphaWidgetContainer.field_M = param2;
          FullscreenFocusCanvas.field_d = true;
          if (AlphaWidgetContainer.field_M == 0) {
            var3_int = DialogTextMetricsAndLoginReply.wrapBalancedText((byte) 3, FullscreenAndScoreMenuState.field_e, LabeledWidgetContainer.field_H, SingleChildWidgetContainer.field_A, AchievementQueueAndMenuFrameResources.field_c);
            var4 = var3_int + 3;
            ImageProducerRasterBuffer.field_l = new int[var4];
            MenuTextAndArchiveResponseState.field_d = new String[var4];
            for (var5 = 0; var4 > var5; var5++) {
              ImageProducerRasterBuffer.field_l[var5] = -1;
            }
            ByteArrayPoolSupport.field_b = new int[2];
            for (var5 = 0; var5 < var3_int; var5++) {
              MenuTextAndArchiveResponseState.field_d[var5] = AchievementQueueAndMenuFrameResources.field_c[var5];
            }
            MenuTextAndArchiveResponseState.field_d[-3 + var4] = "";
            MenuTextAndArchiveResponseState.field_d[-2 + var4] = RadialSelectorWidget.field_J;
            ImageProducerRasterBuffer.field_l[-2 + var4] = 0;
            ByteArrayPoolSupport.field_b[0] = 4;
            MenuTextAndArchiveResponseState.field_d[var4 - 1] = TextLineMetrics.field_a;
            ImageProducerRasterBuffer.field_l[-1 + var4] = 1;
            ByteArrayPoolSupport.field_b[1] = 5;
          } else if (AlphaWidgetContainer.field_M == 1) {
            var3_int = DialogTextMetricsAndLoginReply.wrapBalancedText((byte) 3, FullscreenAndScoreMenuState.field_e, LabeledWidgetContainer.field_H, SingleChildWidgetContainer.field_A, AchievementQueueAndMenuFrameResources.field_c);
            var4 = 2 + var3_int;
            ImageProducerRasterBuffer.field_l = new int[var4];
            MenuTextAndArchiveResponseState.field_d = new String[var4];
            for (var5 = 0; var4 > var5; var5++) {
              ImageProducerRasterBuffer.field_l[var5] = -1;
            }
            ByteArrayPoolSupport.field_b = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              MenuTextAndArchiveResponseState.field_d[var5] = AchievementQueueAndMenuFrameResources.field_c[var5];
            }
            MenuTextAndArchiveResponseState.field_d[-2 + var4] = "";
            MenuTextAndArchiveResponseState.field_d[var4 - 1] = TextLineMetrics.field_a;
            ImageProducerRasterBuffer.field_l[-1 + var4] = 0;
            ByteArrayPoolSupport.field_b[0] = 5;
          } else if (AlphaWidgetContainer.field_M != 2) {
            if (3 == AlphaWidgetContainer.field_M) {
              if (!DialogPhaseAndAppletAudioState.field_c.privilegedTasksEnabled) {
                var3_int = DialogTextMetricsAndLoginReply.wrapBalancedText((byte) 3, NetworkArchiveRequest.field_x, LabeledWidgetContainer.field_H, SingleChildWidgetContainer.field_A, AchievementQueueAndMenuFrameResources.field_c);
              } else {
                var3_int = DialogTextMetricsAndLoginReply.wrapBalancedText((byte) 3, ActionLinkButton.field_K, LabeledWidgetContainer.field_H, SingleChildWidgetContainer.field_A, AchievementQueueAndMenuFrameResources.field_c);
              }
              var4 = 2 + var3_int;
              MenuTextAndArchiveResponseState.field_d = new String[var4];
              ImageProducerRasterBuffer.field_l = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                ImageProducerRasterBuffer.field_l[var5] = -1;
              }
              ByteArrayPoolSupport.field_b = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                MenuTextAndArchiveResponseState.field_d[var5] = AchievementQueueAndMenuFrameResources.field_c[var5];
              }
              MenuTextAndArchiveResponseState.field_d[var4 - 2] = "";
              MenuTextAndArchiveResponseState.field_d[var4 - 1] = TextLineMetrics.field_a;
              ImageProducerRasterBuffer.field_l[-1 + var4] = 0;
              ByteArrayPoolSupport.field_b[0] = 5;
            } else if (4 == AlphaWidgetContainer.field_M) {
              var3_int = DialogTextMetricsAndLoginReply.wrapBalancedText((byte) 3, FullscreenAndPlanetResources.field_c, LabeledWidgetContainer.field_H, SingleChildWidgetContainer.field_A, AchievementQueueAndMenuFrameResources.field_c);
              var4 = 2 + var3_int;
              ImageProducerRasterBuffer.field_l = new int[var4];
              MenuTextAndArchiveResponseState.field_d = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                ImageProducerRasterBuffer.field_l[var5] = -1;
              }
              ByteArrayPoolSupport.field_b = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                MenuTextAndArchiveResponseState.field_d[var5] = AchievementQueueAndMenuFrameResources.field_c[var5];
              }
              MenuTextAndArchiveResponseState.field_d[var4 - 2] = "";
              MenuTextAndArchiveResponseState.field_d[-1 + var4] = TextLineMetrics.field_a;
              ImageProducerRasterBuffer.field_l[var4 - 1] = 0;
              ByteArrayPoolSupport.field_b[0] = 5;
            } else {
              if (5 != AlphaWidgetContainer.field_M) {
                throw new IllegalArgumentException();
              }
              var3_int = DialogTextMetricsAndLoginReply.wrapBalancedText((byte) 3, FullscreenTimeoutAndFrameRate.field_b, LabeledWidgetContainer.field_H, SingleChildWidgetContainer.field_A, AchievementQueueAndMenuFrameResources.field_c);
              var4 = 3 + var3_int;
              ImageProducerRasterBuffer.field_l = new int[var4];
              MenuTextAndArchiveResponseState.field_d = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                ImageProducerRasterBuffer.field_l[var5] = -1;
              }
              ByteArrayPoolSupport.field_b = new int[2];
              for (var5 = 0; var5 < var3_int; var5++) {
                MenuTextAndArchiveResponseState.field_d[var5] = AchievementQueueAndMenuFrameResources.field_c[var5];
              }
              MenuTextAndArchiveResponseState.field_d[var4 - 3] = "";
              MenuTextAndArchiveResponseState.field_d[var4 - 2] = LoginRetryAndKeyboardState.field_c;
              ImageProducerRasterBuffer.field_l[var4 - 2] = 0;
              ByteArrayPoolSupport.field_b[0] = 3;
              MenuTextAndArchiveResponseState.field_d[-1 + var4] = TextLineMetrics.field_a;
              ImageProducerRasterBuffer.field_l[var4 - 1] = 1;
              ByteArrayPoolSupport.field_b[1] = 5;
            }
          } else {
            var3_int = DialogTextMetricsAndLoginReply.wrapBalancedText((byte) 3, LoginPanel.substituteIndexedPlaceholders(AccountRequestState.field_f, new String[]{"<br><%0><br>"}, -63), LabeledWidgetContainer.field_H, SingleChildWidgetContainer.field_A, AchievementQueueAndMenuFrameResources.field_c);
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(AchievementQueueAndMenuFrameResources.field_c[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            FullscreenAndPlanetResources.field_b = new String[var4];
            ArrayBlockSupport.copyObjectRange(AchievementQueueAndMenuFrameResources.field_c, 0, FullscreenAndPlanetResources.field_b, 0, var4);
            PendingScoreSubmission.field_h = new String[-1 + (var3_int - var4)];
            ArrayBlockSupport.copyObjectRange(AchievementQueueAndMenuFrameResources.field_c, var4 + 1, PendingScoreSubmission.field_h, 0, -var4 + (var3_int - 1));
            var3_int = DialogTextMetricsAndLoginReply.wrapBalancedText((byte) 3, LoginPanel.substituteIndexedPlaceholders(FullscreenAndScoreMenuState.field_f, new String[]{"<br><%0><br>"}, -63), LabeledWidgetContainer.field_H, SingleChildWidgetContainer.field_A, AchievementQueueAndMenuFrameResources.field_c);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(AchievementQueueAndMenuFrameResources.field_c[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            ModalDialogHost.field_I = new String[var4];
            ArrayBlockSupport.copyObjectRange(AchievementQueueAndMenuFrameResources.field_c, 0, ModalDialogHost.field_I, 0, var4);
            ConfirmedEmailAvailabilityValidator.field_o = new String[-1 - var4 + var3_int];
            ArrayBlockSupport.copyObjectRange(AchievementQueueAndMenuFrameResources.field_c, var4 + 1, ConfirmedEmailAvailabilityValidator.field_o, 0, var3_int - var4 - 1);
            if (ModalDialogHost.field_I.length <= FullscreenAndPlanetResources.field_b.length) {
              stackIn_64_0 = FullscreenAndPlanetResources.field_b.length;
            } else {
              stackIn_64_0 = ModalDialogHost.field_I.length;
            }
            var5 = stackIn_64_0;
            if (ConfirmedEmailAvailabilityValidator.field_o.length > PendingScoreSubmission.field_h.length) {
              stackIn_67_0 = ConfirmedEmailAvailabilityValidator.field_o.length;
            } else {
              stackIn_67_0 = PendingScoreSubmission.field_h.length;
            }
            var6 = stackIn_67_0;
            var7 = 7 + (var5 + var6);
            ImageProducerRasterBuffer.field_l = new int[var7];
            MenuTextAndArchiveResponseState.field_d = new String[var7];
            for (var8 = 0; var8 < var7; var8++) {
              ImageProducerRasterBuffer.field_l[var8] = -1;
            }
            ImageProducerRasterBuffer.field_l[1] = 0;
            MenuTextAndArchiveResponseState.field_d[0] = SingleChildWidgetContainer.field_D;
            ByteArrayPoolSupport.field_b = new int[2];
            MenuTextAndArchiveResponseState.field_d[1] = AccountTimeoutAndPooledRecords.field_b;
            ByteArrayPoolSupport.field_b[0] = 5;
            ByteArrayPoolSupport.field_b[1] = 2;
            MenuTextAndArchiveResponseState.field_d[4] = CachedArchiveSource.field_r;
            MenuTextAndArchiveResponseState.field_d[2] = ArchiveIndex.field_n;
            ImageProducerRasterBuffer.field_l[3] = 1;
            MenuTextAndArchiveResponseState.field_d[5] = "";
            MenuTextAndArchiveResponseState.field_d[3] = ProxySocketConnector.field_j;
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_74_0 = MenuTextAndArchiveResponseState.field_d;
              stackIn_74_1 = 6 + var8Lifetime2;
              if (ModalDialogHost.field_I.length + var8Lifetime2 - var5 >= 0) {
                stackIn_75_2 = ModalDialogHost.field_I[var8Lifetime2 + ModalDialogHost.field_I.length - var5];
              } else {
                stackIn_75_2 = "";
              }
              stackIn_74_0[stackIn_74_1] = stackIn_75_2;
            }
            MenuTextAndArchiveResponseState.field_d[6 + var5] = null;
            ImageProducerRasterBuffer.field_l[6 + var5] = -2;
            for (var8Lifetime3 = 0; var8Lifetime3 < var6; var8Lifetime3++) {
              stackIn_80_0 = MenuTextAndArchiveResponseState.field_d;
              stackIn_80_1 = 7 - (-var5 - var8Lifetime3);
              if (ConfirmedEmailAvailabilityValidator.field_o.length > var8Lifetime3) {
                stackIn_81_2 = ConfirmedEmailAvailabilityValidator.field_o[var8Lifetime3];
              } else {
                stackIn_81_2 = "";
              }
              stackIn_80_0[stackIn_80_1] = stackIn_81_2;
            }
            LoginRetryAndKeyboardState.field_f = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
          }
          DraggableWidgetContainer.field_K.field_g = ByteArrayPoolSupport.field_b.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < MenuTextAndArchiveResponseState.field_d.length; var4Lifetime1++) {
            stackIn_87_0 = MenuTextAndArchiveResponseState.field_d[var4Lifetime1];
            stackIn_88_1 = !(ImageProducerRasterBuffer.field_l[var4Lifetime1] < 0);
            var5Lifetime1 = LogoSpriteAndProjectionState.measureMenuTextWidth(stackIn_87_0, stackIn_88_1, (byte) 99);
            if (var5Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (AlphaWidgetContainer.field_M == 2) {
            var10 = FullscreenAndPlanetResources.field_b;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var10.length > var5Lifetime2; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = LogoSpriteAndProjectionState.measureMenuTextWidth(var11, false, (byte) 99);
              if (var3_intLifetime1 < var7Lifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = PendingScoreSubmission.field_h;
            for (var5Lifetime2Lifetime1 = 0; var4_ref_String__Lifetime1.length > var5Lifetime2Lifetime1; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = LogoSpriteAndProjectionState.measureMenuTextWidth(var12, false, (byte) 99);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          ValidationStatusWidget.field_ab = PcmOutputWorker.field_d - (var3_intLifetime1 >> 1);
          GameApplet.field_h = PcmOutputWorker.field_d + var3_intLifetime1 - (var3_intLifetime1 >> 1);
          WeightedObjectCache.field_d = (MusicPatchEnvelope.field_l + EditableTextField.field_N << 1) * DraggableWidgetContainer.field_K.field_g;
          for (var4Lifetime2 = 0; MenuTextAndArchiveResponseState.field_d.length > var4Lifetime2; var4Lifetime2++) {
            stackIn_110_0 = WeightedObjectCache.field_d;
            if (ImageProducerRasterBuffer.field_l[var4Lifetime2] < 0) {
              stackIn_111_1 = RegistrationTextAndFrameState.field_i;
            } else {
              stackIn_111_1 = AccountMenuPainter.field_c;
            }
            WeightedObjectCache.field_d = stackIn_110_0 + stackIn_111_1;
          }
          DropTargetWidgetContainer.field_J = -(WeightedObjectCache.field_d >> 1) + RichTextLayout.field_m;
          FullscreenAndAccountMenuResources.field_j = new int[MenuTextAndArchiveResponseState.field_d.length][];
          var4Lifetime3 = 0;
          if (!param1) {
            field_c = (BufferedCacheFile) null;
          }
          var5Lifetime3 = DropTargetWidgetContainer.field_J;
          while (var4Lifetime3 < MenuTextAndArchiveResponseState.field_d.length) {
            var6Lifetime1 = ImageProducerRasterBuffer.field_l[var4Lifetime3];
            if (var6Lifetime1 < 0) {
              var5Lifetime3 = var5Lifetime3 + RegistrationTextAndFrameState.field_i;
            } else {
              var7Lifetime2 = LogoSpriteAndProjectionState.measureMenuTextWidth(MenuTextAndArchiveResponseState.field_d[var4Lifetime3], true, (byte) 99);
              var5Lifetime3 = var5Lifetime3 + EditableTextField.field_N;
              var8Lifetime1 = -(var7Lifetime2 >> 1) + PcmOutputWorker.field_d;
              FullscreenAndAccountMenuResources.field_j[var4Lifetime3] = new int[4];
              FullscreenAndAccountMenuResources.field_j[var4Lifetime3][0] = var8Lifetime1 - PendingAchievementSubmission.field_i;
              FullscreenAndAccountMenuResources.field_j[var4Lifetime3][1] = var5Lifetime3;
              FullscreenAndAccountMenuResources.field_j[var4Lifetime3][2] = (PendingAchievementSubmission.field_i << 1) + var7Lifetime2;
              FullscreenAndAccountMenuResources.field_j[var4Lifetime3][3] = (MusicPatchEnvelope.field_l << 1) + AccountMenuPainter.field_c;
              var5Lifetime3 = var5Lifetime3 + (AccountMenuPainter.field_c + EditableTextField.field_N + (MusicPatchEnvelope.field_l << 1));
            }
            var4Lifetime3++;
          }
          if (AlphaWidgetContainer.field_M == 2) {
            DraggableWidgetContainer.field_K.resetSelectionMode(param0, -1, -1, 125);
          } else {
            DraggableWidgetContainer.field_K.resetSelectionMode(param0, 0, RegistrationTextAndFrameState.hitTestOverlayChoices(PacketBuffer.field_j, 1691746689, BufferedSocket.field_m), 122);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var3), "hc.D(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static String formatCookieExpiryDate(long param0, int param1) {
        RasterBuffer.field_f.setTime(new Date(param0));
        int var3 = RasterBuffer.field_f.get(7);
        int var4 = RasterBuffer.field_f.get(5);
        if (param1 != -31289) {
          MenuAndCacheResources.formatCookieExpiryDate(85L, -27);
        }
        int var5 = RasterBuffer.field_f.get(2);
        int var6 = RasterBuffer.field_f.get(1);
        int var7 = RasterBuffer.field_f.get(11);
        int var8 = RasterBuffer.field_f.get(12);
        int var9 = RasterBuffer.field_f.get(13);
        return AsyncUrlDownload.field_j[var3 - 1] + ", " + var4 / 10 + var4 % 10 + "-" + TextHotspotBounds.field_h[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var8 / 10 + var8 % 10 + ":" + var9 / 10 + var9 % 10 + " GMT";
    }

    static {
        field_a = new IntrusiveDeque();
        field_e = new byte[250][];
        field_f = "Achieved";
    }
}
