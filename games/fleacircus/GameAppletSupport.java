/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameAppletSupport {
    static ResourceArchive field_b;
    static char[] field_d;
    static RgbSprite field_a;
    static GameAppletShell field_c;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_a = null;
        field_b = null;
        if (param0 != 13480) {
          GameAppletSupport.clearStaticReferences(40);
        }
    }

    final static java.awt.Frame enterFullscreenFrame(int param0, int param1, int param2, PlatformTaskDispatcher param3, int param4, int param5) {
        int var8 = 0;
        Object stackIn_7_0 = null;
        Object stackIn_36_0 = null;
        java.awt.Frame stackIn_39_0 = null;
        java.awt.Frame stackIn_41_0 = null;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        DisplayMode[] var6 = null;
        RuntimeException var6_ref = null;
        int var7_int = 0;
        java.awt.Frame var7 = null;
        int var9 = 0;
        DisplayMode[] var10 = null;
        PlatformTask var11 = null;
        var9 = fleas.field_A ? 1 : 0;
        try {
          if (!param3.isFullscreenAvailable(107)) {
            return null;
          }
          if (param5 == 0) {
            var10 = ProgressDialog.enumerateDisplayModes(true, param3);
            var6 = var10;
            if (var6 == null) {
              stackIn_7_0 = null;
              return (java.awt.Frame) (stackIn_7_0);
            }
            var7_int = 0;
            for (var8 = 0; var8 < var10.length; var8++) {
              if (var10[var8].field_c == param4 &&
                param2 == var10[var8].field_a && ((0 == param1 ||
                var10[var8].field_j == param1) &&
                (var7_int == 0 ||
                !(param5 >= var10[var8].field_i)))) {
                param5 = var10[var8].field_i;
                var7_int = 1;
              }
            }
            if (var7_int == 0) {
              return null;
            }
          }
          var11 = param3.requestFullscreenEnter(param4, (byte) -50, param2, param5, param1);
          while (var11.status == 0) {
            PendingControlRequest.sleepMillis(10L, -88);
          }
          var7 = (java.awt.Frame) (var11.result);
          if (var7 == null) {
            return null;
          }
          if (var11.status == 2) {
            AchievementUnlockRequest.exitFullscreenFrame(param3, var7, (byte) 52);
            stackIn_36_0 = null;
            return (java.awt.Frame) (stackIn_36_0);
          }
          if (param0 == 18316) {
            stackIn_41_0 = var7;
            return stackIn_41_0;
          }
          stackIn_39_0 = (java.awt.Frame) null;
          return stackIn_39_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_44_0 = var6_ref;
          stackIn_44_1 = new StringBuilder().append("pf.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static int alignLengthToEightBytes(int param0, int param1) {
        int var2 = 0;
        if ((7 & param1) != 0) {
          var2 = -(7 & param1) + 8;
        }
        int var3 = param1 + var2;
        if (param0 > -65) {
          return -9;
        }
        return var3;
    }

    final static void showClientNotice(int param0, int param1, boolean param2) {
        int stackIn_29_0 = 0;
        int stackIn_32_0 = 0;
        String[] stackIn_39_0 = null;
        int stackIn_39_1 = 0;
        String stackIn_40_2 = null;
        String[] stackIn_44_0 = null;
        int stackIn_44_1 = 0;
        int stackIn_44_2 = 0;
        int stackIn_44_3 = 0;
        String stackIn_47_2 = null;
        int stackIn_90_0 = 0;
        String stackIn_90_1 = null;
        boolean stackIn_91_2 = false;
        int stackIn_115_0 = 0;
        int stackIn_116_1 = 0;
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
        var9 = fleas.field_A ? 1 : 0;
        try {
          IntrusiveDeque.field_a = param0;
          MarkerSlider.field_L = true;
          if (IntrusiveDeque.field_a == 0) {
            var3_int = AccountDialogState.wrapTextToWidth(ResourceArchive.field_o, PendingControlRequest.field_l, GameAudioResources.field_e, KeyboardSnapshotSupport.field_d, 1);
            var4 = var3_int + 3;
            NoticeActionState.field_c = new int[var4];
            ClientNoticeContent.field_d = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              NoticeActionState.field_c[var5] = -1;
            }
            ProxyAuthenticationRequiredException.field_e = new int[2];
            for (var5 = 0; var3_int > var5; var5++) {
              ClientNoticeContent.field_d[var5] = KeyboardSnapshotSupport.field_d[var5];
            }
            ClientNoticeContent.field_d[var4 - 3] = "";
            ClientNoticeContent.field_d[-2 + var4] = RadialSelectorWidget.field_M;
            NoticeActionState.field_c[var4 - 2] = 0;
            ProxyAuthenticationRequiredException.field_e[0] = 4;
            ClientNoticeContent.field_d[-1 + var4] = RichTextWidget.field_O;
            NoticeActionState.field_c[-1 + var4] = 1;
            ProxyAuthenticationRequiredException.field_e[1] = 5;
          } else if (IntrusiveDeque.field_a == 1) {
            var3_int = AccountDialogState.wrapTextToWidth(ResourceArchive.field_o, PendingControlRequest.field_l, GameAudioResources.field_e, KeyboardSnapshotSupport.field_d, 1);
            var4 = 2 + var3_int;
            ClientNoticeContent.field_d = new String[var4];
            NoticeActionState.field_c = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              NoticeActionState.field_c[var5] = -1;
            }
            ProxyAuthenticationRequiredException.field_e = new int[1];
            for (var5 = 0; var3_int > var5; var5++) {
              ClientNoticeContent.field_d[var5] = KeyboardSnapshotSupport.field_d[var5];
            }
            ClientNoticeContent.field_d[-2 + var4] = "";
            ClientNoticeContent.field_d[-1 + var4] = RichTextWidget.field_O;
            NoticeActionState.field_c[var4 - 1] = 0;
            ProxyAuthenticationRequiredException.field_e[0] = 5;
          } else if (IntrusiveDeque.field_a != 2) {
            if (IntrusiveDeque.field_a == 3) {
              if (!ReflectionCheckRequest.field_q.privilegedTasksEnabled) {
                var3_int = AccountDialogState.wrapTextToWidth(LoadingMessageSupport.field_b, PendingControlRequest.field_l, GameAudioResources.field_e, KeyboardSnapshotSupport.field_d, 1);
              } else {
                var3_int = AccountDialogState.wrapTextToWidth(QuickChatPhraseDefinition.field_x, PendingControlRequest.field_l, GameAudioResources.field_e, KeyboardSnapshotSupport.field_d, 1);
              }
              var4 = 2 + var3_int;
              NoticeActionState.field_c = new int[var4];
              ClientNoticeContent.field_d = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                NoticeActionState.field_c[var5] = -1;
              }
              ProxyAuthenticationRequiredException.field_e = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                ClientNoticeContent.field_d[var5] = KeyboardSnapshotSupport.field_d[var5];
              }
              ClientNoticeContent.field_d[-2 + var4] = "";
              ClientNoticeContent.field_d[var4 - 1] = RichTextWidget.field_O;
              NoticeActionState.field_c[-1 + var4] = 0;
              ProxyAuthenticationRequiredException.field_e[0] = 5;
            } else if (IntrusiveDeque.field_a == 4) {
              var3_int = AccountDialogState.wrapTextToWidth(HuffmanDecoder.field_c, PendingControlRequest.field_l, GameAudioResources.field_e, KeyboardSnapshotSupport.field_d, 1);
              var4 = var3_int + 2;
              ClientNoticeContent.field_d = new String[var4];
              NoticeActionState.field_c = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                NoticeActionState.field_c[var5] = -1;
              }
              ProxyAuthenticationRequiredException.field_e = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                ClientNoticeContent.field_d[var5] = KeyboardSnapshotSupport.field_d[var5];
              }
              ClientNoticeContent.field_d[-2 + var4] = "";
              ClientNoticeContent.field_d[-1 + var4] = RichTextWidget.field_O;
              NoticeActionState.field_c[-1 + var4] = 0;
              ProxyAuthenticationRequiredException.field_e[0] = 5;
            } else {
              if (IntrusiveDeque.field_a != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = AccountDialogState.wrapTextToWidth(TrigonometricLookupTables.field_a, PendingControlRequest.field_l, GameAudioResources.field_e, KeyboardSnapshotSupport.field_d, 1);
              var4 = var3_int + 3;
              NoticeActionState.field_c = new int[var4];
              ClientNoticeContent.field_d = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                NoticeActionState.field_c[var5] = -1;
              }
              ProxyAuthenticationRequiredException.field_e = new int[2];
              for (var5 = 0; var3_int > var5; var5++) {
                ClientNoticeContent.field_d[var5] = KeyboardSnapshotSupport.field_d[var5];
              }
              ClientNoticeContent.field_d[var4 - 3] = "";
              ClientNoticeContent.field_d[var4 - 2] = GameSubmissionPackets.field_a;
              NoticeActionState.field_c[var4 - 2] = 0;
              ProxyAuthenticationRequiredException.field_e[0] = 3;
              ClientNoticeContent.field_d[-1 + var4] = RichTextWidget.field_O;
              NoticeActionState.field_c[-1 + var4] = 1;
              ProxyAuthenticationRequiredException.field_e[1] = 5;
            }
          } else {
            var3_int = AccountDialogState.wrapTextToWidth(ModalDialog.substituteIndexedPlaceholders(WhirlpoolHasher.field_q, new String[]{"<br><%0><br>"}, true), PendingControlRequest.field_l, GameAudioResources.field_e, KeyboardSnapshotSupport.field_d, 1);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(KeyboardSnapshotSupport.field_d[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            RichTextLayout.field_o = new String[var4];
            ArrayBlockSupport.copyObjectRange(KeyboardSnapshotSupport.field_d, 0, RichTextLayout.field_o, 0, var4);
            LevelPreviewSupport.field_c = new String[var3_int - (var4 + 1)];
            ArrayBlockSupport.copyObjectRange(KeyboardSnapshotSupport.field_d, var4 + 1, LevelPreviewSupport.field_c, 0, -var4 + (var3_int - 1));
            var4 = -1;
            var3_int = AccountDialogState.wrapTextToWidth(ModalDialog.substituteIndexedPlaceholders(GameAppletShell.field_g, new String[]{"<br><%0><br>"}, true), PendingControlRequest.field_l, GameAudioResources.field_e, KeyboardSnapshotSupport.field_d, 1);
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(KeyboardSnapshotSupport.field_d[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            AppletCookieSupport.field_a = new String[var4];
            ArrayBlockSupport.copyObjectRange(KeyboardSnapshotSupport.field_d, 0, AppletCookieSupport.field_a, 0, var4);
            SecondaryNodeDequeIterator.field_g = new String[-1 - var4 + var3_int];
            ArrayBlockSupport.copyObjectRange(KeyboardSnapshotSupport.field_d, 1 + var4, SecondaryNodeDequeIterator.field_g, 0, -1 - var4 + var3_int);
            if (RichTextLayout.field_o.length >= AppletCookieSupport.field_a.length) {
              stackIn_29_0 = RichTextLayout.field_o.length;
            } else {
              stackIn_29_0 = AppletCookieSupport.field_a.length;
            }
            var5 = stackIn_29_0;
            if (SecondaryNodeDequeIterator.field_g.length <= LevelPreviewSupport.field_c.length) {
              stackIn_32_0 = LevelPreviewSupport.field_c.length;
            } else {
              stackIn_32_0 = SecondaryNodeDequeIterator.field_g.length;
            }
            var6 = stackIn_32_0;
            var7 = 7 + var5 + var6;
            ClientNoticeContent.field_d = new String[var7];
            NoticeActionState.field_c = new int[var7];
            for (var8 = 0; var7 > var8; var8++) {
              NoticeActionState.field_c[var8] = -1;
            }
            ProxyAuthenticationRequiredException.field_e = new int[2];
            NoticeActionState.field_c[1] = 0;
            ClientNoticeContent.field_d[1] = ConfirmedEmailAvailabilityValidator.field_p;
            ClientNoticeContent.field_d[0] = AwardListRequests.field_e;
            ClientNoticeContent.field_d[5] = "";
            NoticeActionState.field_c[3] = 1;
            ClientNoticeContent.field_d[2] = GameLoginRequestState.field_a;
            ClientNoticeContent.field_d[3] = SecondaryNodeDequeIterator.field_h;
            ProxyAuthenticationRequiredException.field_e[0] = 5;
            ProxyAuthenticationRequiredException.field_e[1] = 2;
            ClientNoticeContent.field_d[4] = MarkerSliderPainter.field_d;
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_39_0 = ClientNoticeContent.field_d;
              stackIn_39_1 = var8Lifetime2 + 6;
              if (-var5 + (AppletCookieSupport.field_a.length + var8Lifetime2) < 0) {
                stackIn_40_2 = "";
              } else {
                stackIn_40_2 = AppletCookieSupport.field_a[AppletCookieSupport.field_a.length + (var8Lifetime2 - var5)];
              }
              stackIn_39_0[stackIn_39_1] = stackIn_40_2;
            }
            ClientNoticeContent.field_d[6 + var5] = null;
            NoticeActionState.field_c[var5 + 6] = -2;
            for (var8Lifetime3 = 0; var6 > var8Lifetime3; var8Lifetime3++) {
              stackIn_44_0 = ClientNoticeContent.field_d;
              stackIn_44_1 = var5 + (7 + var8Lifetime3);
              stackIn_44_2 = ~var8Lifetime3;
              stackIn_44_3 = ~SecondaryNodeDequeIterator.field_g.length;
              if (stackIn_44_2 <= stackIn_44_3) {
                stackIn_47_2 = "";
              } else {
                stackIn_47_2 = SecondaryNodeDequeIterator.field_g[var8Lifetime3];
              }
              stackIn_44_0[stackIn_44_1] = stackIn_47_2;
            }
            LoginBufferState.field_h = CorrectedClock.correctedCurrentTimeMillis((byte) -52);
          }
          if (param1 != 1) {
            field_a = (RgbSprite) null;
          }
          TutorialAndNoticeDrawing.field_a.field_m = ProxyAuthenticationRequiredException.field_e.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < ClientNoticeContent.field_d.length; var4Lifetime1++) {
            stackIn_90_0 = 3;
            stackIn_90_1 = ClientNoticeContent.field_d[var4Lifetime1];
            stackIn_91_2 = !(NoticeActionState.field_c[var4Lifetime1] < 0);
            var5Lifetime1 = TerrainBackdropSprites.measureMenuTextWidth(stackIn_90_0, stackIn_90_1, stackIn_91_2);
            if (var5Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (IntrusiveDeque.field_a == 2) {
            var10 = RichTextLayout.field_o;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var5Lifetime2 < var10.length; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = TerrainBackdropSprites.measureMenuTextWidth(3, var11, false);
              if (var3_intLifetime1 < var7Lifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = LevelPreviewSupport.field_c;
            for (var5Lifetime2Lifetime1 = 0; var4_ref_String__Lifetime1.length > var5Lifetime2Lifetime1; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = TerrainBackdropSprites.measureMenuTextWidth(param1 ^ 2, var12, false);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          ProxyAuthenticationRequiredException.field_d = TutorialAndNoticeDrawing.field_a.field_m * (GrowableIntArray.field_c + FleaHorizontalMotionState.field_h << 1);
          DialogMessagePane.field_K = DiskCacheWorker.field_b + (var3_intLifetime1 - (var3_intLifetime1 >> 1));
          MidiPcmStream.field_M = -(var3_intLifetime1 >> 1) + DiskCacheWorker.field_b;
          for (var4Lifetime2 = 0; var4Lifetime2 < ClientNoticeContent.field_d.length; var4Lifetime2++) {
            stackIn_115_0 = ProxyAuthenticationRequiredException.field_d;
            if (0 > NoticeActionState.field_c[var4Lifetime2]) {
              stackIn_116_1 = IndexedSpriteState.field_f;
            } else {
              stackIn_116_1 = StatefulWidgetPainter.field_t;
            }
            ProxyAuthenticationRequiredException.field_d = stackIn_115_0 + stackIn_116_1;
          }
          GuestPlayConfirmationForm.field_H = IntrusiveDeque.field_f - (ProxyAuthenticationRequiredException.field_d >> 1);
          PendingControlRequest.field_j = new int[ClientNoticeContent.field_d.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = GuestPlayConfirmationForm.field_H;
          while (ClientNoticeContent.field_d.length > var4Lifetime3) {
            var6Lifetime1 = NoticeActionState.field_c[var4Lifetime3];
            if (var6Lifetime1 >= 0) {
              var7Lifetime2 = TerrainBackdropSprites.measureMenuTextWidth(3, ClientNoticeContent.field_d[var4Lifetime3], true);
              var5Lifetime3 = var5Lifetime3 + GrowableIntArray.field_c;
              var8Lifetime1 = DiskCacheWorker.field_b - (var7Lifetime2 >> 1);
              PendingControlRequest.field_j[var4Lifetime3] = new int[4];
              PendingControlRequest.field_j[var4Lifetime3][0] = -AccountRequestState.field_c + var8Lifetime1;
              PendingControlRequest.field_j[var4Lifetime3][1] = var5Lifetime3;
              PendingControlRequest.field_j[var4Lifetime3][2] = (AccountRequestState.field_c << 1) + var7Lifetime2;
              var5Lifetime3 = var5Lifetime3 + ((FleaHorizontalMotionState.field_h << 1) + (GrowableIntArray.field_c + StatefulWidgetPainter.field_t));
              PendingControlRequest.field_j[var4Lifetime3][3] = StatefulWidgetPainter.field_t + (FleaHorizontalMotionState.field_h << 1);
            } else {
              var5Lifetime3 = var5Lifetime3 + IndexedSpriteState.field_f;
            }
            var4Lifetime3++;
          }
          if (IntrusiveDeque.field_a == 2) {
            TutorialAndNoticeDrawing.field_a.initializeSelection(-1, -1, param2, -101);
          } else {
            TutorialAndNoticeDrawing.field_a.initializeSelection(AccountDialogSupport.findNoticeOptionAt(WeightedLruCache.field_f, LoginCredentials.field_b, 112), 0, param2, param1 - 85);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var3), "pf.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static ContextualRuntimeException wrapClientException(Throwable param0, String param1) {
        ContextualRuntimeException var2 = null;
        if (!(param0 instanceof ContextualRuntimeException)) {
          var2 = new ContextualRuntimeException(param0, param1);
        } else {
          var2 = (ContextualRuntimeException) ((Object) param0);
          var2.field_f = var2.field_f + ' ' + param1;
        }
        return var2;
    }

    static {
        field_d = new char[128];
        field_c = null;
    }
}
