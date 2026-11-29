/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedLruCache {
    static int field_b;
    static int field_d;
    static String field_e;
    private int field_a;
    private DualLinkDeque field_c;
    static String field_h;
    static String[] field_g;
    private IterableNodeHashTable field_i;
    private int field_f;

    private final void removeEntry(WeightedCacheEntry param0, int param1) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1 != 0) {
            field_g = (String[]) null;
          }
          if (param0 != null) {
            param0.unlink(57);
            param0.unlinkSecondary(-1);
            this.field_f = this.field_f + param0.field_m;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("gb.H(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void putWeightedValue(int param0, Object param1, int param2, long param3) {
        WeightedCacheEntry var6 = null;
        StrongCacheEntry var6_ref = null;
        int var7 = OrbDefence.field_D ? 1 : 0;
        try {
          if (this.field_a < param2) {
            throw new IllegalStateException();
          }
          this.removeValueByKey(2, param3);
          this.field_f = this.field_f - param2;
          while (this.field_f < 0) {
            var6 = (WeightedCacheEntry) (this.field_c.removeFirst(-39));
            this.removeEntry(var6, param0 ^ 0);
          }
          var6_ref = new StrongCacheEntry(param1, param2);
          this.field_i.put(var6_ref, param0 - 124, param3);
          this.field_c.addLast(var6_ref, 21693);
          ((WeightedCacheEntry) ((Object) var6_ref)).field_h = (long)param0;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "gb.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final Object getCachedValue(long param0, int param1) {
        StrongCacheEntry var6 = null;
        WeightedCacheEntry var7 = (WeightedCacheEntry) (this.field_i.get(param0, param1 - 1));
        if (var7 == null) {
          return null;
        }
        Object var5 = var7.getValue(param1);
        if (var5 == null) {
          var7.unlink(57);
          var7.unlinkSecondary(-1);
          this.field_f = this.field_f + var7.field_m;
          return null;
        }
        if (var7.isSoftReference(param1 ^ 9)) {
          var6 = new StrongCacheEntry(var5, var7.field_m);
          this.field_i.put(var6, -128, var7.field_d);
          this.field_c.addLast(var6, 21693);
          ((WeightedCacheEntry) ((Object) var6)).field_h = 0L;
          var7.unlink(57);
          var7.unlinkSecondary(-1);
        } else {
          this.field_c.addLast(var7, 21693);
          var7.field_h = 0L;
        }
        return var5;
    }

    private final void removeValueByKey(int param0, long param1) {
        WeightedCacheEntry var4 = (WeightedCacheEntry) (this.field_i.get(param1, -1));
        if (param0 != 2) {
          this.field_c = (DualLinkDeque) null;
        }
        this.removeEntry(var4, 0);
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_h = null;
        if (param0 != 2867) {
          WeightedLruCache.readUpdatedDisplayName(-52);
        }
        field_e = null;
    }

    final static void showClientNotice(boolean param0, int param1, boolean param2) {
        boolean stackIn_4_0 = false;
        int stackIn_33_0 = 0;
        int stackIn_36_0 = 0;
        String[] stackIn_43_0 = null;
        int stackIn_43_1 = 0;
        String stackIn_44_2 = null;
        String[] stackIn_48_0 = null;
        int stackIn_48_1 = 0;
        int stackIn_48_2 = 0;
        int stackIn_48_3 = 0;
        String stackIn_51_2 = null;
        boolean stackIn_93_0 = false;
        int stackIn_116_0 = 0;
        int stackIn_117_1 = 0;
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
        var9 = OrbDefence.field_D ? 1 : 0;
        try {
          AchievementNotification.field_m = param1;
          stackIn_4_0 = param0;
          StandardContentDialog.field_db = stackIn_4_0;
          if (AchievementNotification.field_m == 0) {
            var3_int = GameSocketAndNoticeTextSupport.wrapBalancedNoticeText(ClientFontResources.field_a, DequeWidgetContainer.field_y, ClientNoticeText.field_c, EditableTextField.field_I, -60);
            var4 = var3_int + 3;
            FullscreenFocusCanvas.field_d = new String[var4];
            DraggableWidgetContainer.field_B = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              DraggableWidgetContainer.field_B[var5] = -1;
            }
            FullscreenStatusDialog.field_O = new int[2];
            for (var5 = 0; var5 < var3_int; var5++) {
              FullscreenFocusCanvas.field_d[var5] = ClientNoticeText.field_c[var5];
            }
            FullscreenFocusCanvas.field_d[-3 + var4] = "";
            FullscreenFocusCanvas.field_d[-2 + var4] = GameSocketState.field_f;
            DraggableWidgetContainer.field_B[-2 + var4] = 0;
            FullscreenStatusDialog.field_O[0] = 4;
            FullscreenFocusCanvas.field_d[-1 + var4] = GameSocketAndNoticeTextSupport.field_d;
            DraggableWidgetContainer.field_B[var4 - 1] = 1;
            FullscreenStatusDialog.field_O[1] = 5;
          } else if (AchievementNotification.field_m == 1) {
            var3_int = GameSocketAndNoticeTextSupport.wrapBalancedNoticeText(ClientFontResources.field_a, DequeWidgetContainer.field_y, ClientNoticeText.field_c, EditableTextField.field_I, -77);
            var4 = var3_int + 2;
            FullscreenFocusCanvas.field_d = new String[var4];
            DraggableWidgetContainer.field_B = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              DraggableWidgetContainer.field_B[var5] = -1;
            }
            FullscreenStatusDialog.field_O = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              FullscreenFocusCanvas.field_d[var5] = ClientNoticeText.field_c[var5];
            }
            FullscreenFocusCanvas.field_d[-2 + var4] = "";
            FullscreenFocusCanvas.field_d[var4 - 1] = GameSocketAndNoticeTextSupport.field_d;
            DraggableWidgetContainer.field_B[-1 + var4] = 0;
            FullscreenStatusDialog.field_O[0] = 5;
          } else if (AchievementNotification.field_m != 2) {
            if (3 == AchievementNotification.field_m) {
              if (SpriteDecodeOffsetsAndPlatformState.field_c.privilegedTasksEnabled) {
                var3_int = GameSocketAndNoticeTextSupport.wrapBalancedNoticeText(ClientFontResources.field_a, ClientResourceSupport.field_c, ClientNoticeText.field_c, EditableTextField.field_I, -62);
              } else {
                var3_int = GameSocketAndNoticeTextSupport.wrapBalancedNoticeText(ClientFontResources.field_a, StripedProgressWidget.field_C, ClientNoticeText.field_c, EditableTextField.field_I, -98);
              }
              var4 = 2 + var3_int;
              FullscreenFocusCanvas.field_d = new String[var4];
              DraggableWidgetContainer.field_B = new int[var4];
              for (var5 = 0; var4 > var5; var5++) {
                DraggableWidgetContainer.field_B[var5] = -1;
              }
              FullscreenStatusDialog.field_O = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                FullscreenFocusCanvas.field_d[var5] = ClientNoticeText.field_c[var5];
              }
              FullscreenFocusCanvas.field_d[var4 - 2] = "";
              FullscreenFocusCanvas.field_d[var4 - 1] = GameSocketAndNoticeTextSupport.field_d;
              DraggableWidgetContainer.field_B[-1 + var4] = 0;
              FullscreenStatusDialog.field_O[0] = 5;
            } else if (4 == AchievementNotification.field_m) {
              var3_int = GameSocketAndNoticeTextSupport.wrapBalancedNoticeText(ClientFontResources.field_a, FocusedCheckboxPainter.field_a, ClientNoticeText.field_c, EditableTextField.field_I, -89);
              var4 = var3_int + 2;
              FullscreenFocusCanvas.field_d = new String[var4];
              DraggableWidgetContainer.field_B = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                DraggableWidgetContainer.field_B[var5] = -1;
              }
              FullscreenStatusDialog.field_O = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                FullscreenFocusCanvas.field_d[var5] = ClientNoticeText.field_c[var5];
              }
              FullscreenFocusCanvas.field_d[-2 + var4] = "";
              FullscreenFocusCanvas.field_d[-1 + var4] = GameSocketAndNoticeTextSupport.field_d;
              DraggableWidgetContainer.field_B[var4 - 1] = 0;
              FullscreenStatusDialog.field_O[0] = 5;
            } else {
              if (AchievementNotification.field_m != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = GameSocketAndNoticeTextSupport.wrapBalancedNoticeText(ClientFontResources.field_a, AppletSessionCookieSupport.field_a, ClientNoticeText.field_c, EditableTextField.field_I, -52);
              var4 = var3_int + 3;
              DraggableWidgetContainer.field_B = new int[var4];
              FullscreenFocusCanvas.field_d = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                DraggableWidgetContainer.field_B[var5] = -1;
              }
              FullscreenStatusDialog.field_O = new int[2];
              for (var5 = 0; var5 < var3_int; var5++) {
                FullscreenFocusCanvas.field_d[var5] = ClientNoticeText.field_c[var5];
              }
              FullscreenFocusCanvas.field_d[var4 - 3] = "";
              FullscreenFocusCanvas.field_d[var4 - 2] = ArchiveNetworkClient.field_o;
              DraggableWidgetContainer.field_B[-2 + var4] = 0;
              FullscreenStatusDialog.field_O[0] = 3;
              FullscreenFocusCanvas.field_d[var4 - 1] = GameSocketAndNoticeTextSupport.field_d;
              DraggableWidgetContainer.field_B[-1 + var4] = 1;
              FullscreenStatusDialog.field_O[1] = 5;
            }
          } else {
            var3_int = GameSocketAndNoticeTextSupport.wrapBalancedNoticeText(ClientFontResources.field_a, CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{"<br><%0><br>"}, MidiNoteMask.field_f), ClientNoticeText.field_c, EditableTextField.field_I, -105);
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(ClientNoticeText.field_c[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            UiWidget.field_o = new String[var4];
            ArrayBlockSupport.copyObjectRange(ClientNoticeText.field_c, 0, UiWidget.field_o, 0, var4);
            AccountNameAvailabilityValidator.field_t = new String[var3_int - var4 - 1];
            ArrayBlockSupport.copyObjectRange(ClientNoticeText.field_c, 1 + var4, AccountNameAvailabilityValidator.field_t, 0, var3_int + (-var4 - 1));
            var4 = -1;
            var3_int = GameSocketAndNoticeTextSupport.wrapBalancedNoticeText(ClientFontResources.field_a, CrossfadingMidiPcmStream.substituteIndexedPlaceholders(-415993727, new String[]{"<br><%0><br>"}, GameArchiveAndDisplayNameSupport.field_c), ClientNoticeText.field_c, EditableTextField.field_I, -108);
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(ClientNoticeText.field_c[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            ClientInputAndNoticeResources.field_e = new String[var4];
            ArrayBlockSupport.copyObjectRange(ClientNoticeText.field_c, 0, ClientInputAndNoticeResources.field_e, 0, var4);
            StatefulWidgetPainter.field_u = new String[-1 + var3_int - var4];
            ArrayBlockSupport.copyObjectRange(ClientNoticeText.field_c, var4 + 1, StatefulWidgetPainter.field_u, 0, -1 + (-var4 + var3_int));
            if (ClientInputAndNoticeResources.field_e.length <= UiWidget.field_o.length) {
              stackIn_33_0 = UiWidget.field_o.length;
            } else {
              stackIn_33_0 = ClientInputAndNoticeResources.field_e.length;
            }
            var5 = stackIn_33_0;
            if (StatefulWidgetPainter.field_u.length > AccountNameAvailabilityValidator.field_t.length) {
              stackIn_36_0 = StatefulWidgetPainter.field_u.length;
            } else {
              stackIn_36_0 = AccountNameAvailabilityValidator.field_t.length;
            }
            var6 = stackIn_36_0;
            var7 = var6 + (var5 + 7);
            DraggableWidgetContainer.field_B = new int[var7];
            FullscreenFocusCanvas.field_d = new String[var7];
            for (var8 = 0; var7 > var8; var8++) {
              DraggableWidgetContainer.field_B[var8] = -1;
            }
            FullscreenFocusCanvas.field_d[0] = WidgetStyleLayer.field_g;
            DraggableWidgetContainer.field_B[1] = 0;
            FullscreenFocusCanvas.field_d[1] = StrongCacheEntry.field_s;
            FullscreenStatusDialog.field_O = new int[2];
            FullscreenFocusCanvas.field_d[3] = PendingValueRequest.field_k;
            DraggableWidgetContainer.field_B[3] = 1;
            FullscreenFocusCanvas.field_d[4] = RichTextWidget.field_J;
            FullscreenFocusCanvas.field_d[2] = UsernameLoginCredentials.field_a;
            FullscreenStatusDialog.field_O[1] = 2;
            FullscreenStatusDialog.field_O[0] = 5;
            FullscreenFocusCanvas.field_d[5] = "";
            for (var8Lifetime2 = 0; var8Lifetime2 < var5; var8Lifetime2++) {
              stackIn_43_0 = FullscreenFocusCanvas.field_d;
              stackIn_43_1 = var8Lifetime2 + 6;
              if (0 <= ClientInputAndNoticeResources.field_e.length + (var8Lifetime2 - var5)) {
                stackIn_44_2 = ClientInputAndNoticeResources.field_e[var8Lifetime2 + ClientInputAndNoticeResources.field_e.length - var5];
              } else {
                stackIn_44_2 = "";
              }
              stackIn_43_0[stackIn_43_1] = stackIn_44_2;
            }
            FullscreenFocusCanvas.field_d[var5 + 6] = null;
            DraggableWidgetContainer.field_B[6 + var5] = -2;
            for (var8Lifetime3 = 0; var8Lifetime3 < var6; var8Lifetime3++) {
              stackIn_48_0 = FullscreenFocusCanvas.field_d;
              stackIn_48_1 = 7 + var5 + var8Lifetime3;
              stackIn_48_2 = StatefulWidgetPainter.field_u.length;
              stackIn_48_3 = var8Lifetime3;
              if (stackIn_48_2 > stackIn_48_3) {
                stackIn_51_2 = StatefulWidgetPainter.field_u[var8Lifetime3];
              } else {
                stackIn_51_2 = "";
              }
              stackIn_48_0[stackIn_48_1] = stackIn_51_2;
            }
            ClientResourceSupport.field_a = ClientClockAndIntroState.correctedCurrentTimeMillis(111);
          }
          CircularSliderPainter.field_j.field_i = FullscreenStatusDialog.field_O.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < FullscreenFocusCanvas.field_d.length; var4Lifetime1++) {
            stackIn_93_0 = !(DraggableWidgetContainer.field_B[var4Lifetime1] < 0);
            var5Lifetime1 = AccountNameAndMenuTextSupport.measureMenuTextWidth(stackIn_93_0, FullscreenFocusCanvas.field_d[var4Lifetime1], 0);
            if (var3_intLifetime1 < var5Lifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (AchievementNotification.field_m == 2) {
            var10 = UiWidget.field_o;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var5Lifetime2 < var10.length; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = AccountNameAndMenuTextSupport.measureMenuTextWidth(false, var11, 0);
              if (var3_intLifetime1 < var7Lifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = AccountNameAvailabilityValidator.field_t;
            for (var5Lifetime2Lifetime1 = 0; var4_ref_String__Lifetime1.length > var5Lifetime2Lifetime1; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = AccountNameAndMenuTextSupport.measureMenuTextWidth(false, var12, 0);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          AchievementSubmission.field_o = -(var3_intLifetime1 >> 1) + ClientInputAndNoticeResources.field_c;
          StrongCacheEntry.field_q = -(var3_intLifetime1 >> 1) + (ClientInputAndNoticeResources.field_c + var3_intLifetime1);
          AccountRegistrationPanel.field_C = (FullscreenStatusDialog.field_N + DualLinkDequeIterator.field_b << 1) * CircularSliderPainter.field_j.field_i;
          for (var4Lifetime2 = 0; var4Lifetime2 < FullscreenFocusCanvas.field_d.length; var4Lifetime2++) {
            stackIn_116_0 = AccountRegistrationPanel.field_C;
            if (DraggableWidgetContainer.field_B[var4Lifetime2] >= 0) {
              stackIn_117_1 = DisplayNameSelectionPanel.field_D;
            } else {
              stackIn_117_1 = PendingRankingRequest.field_j;
            }
            AccountRegistrationPanel.field_C = stackIn_116_0 + stackIn_117_1;
          }
          AccountInterfaceSupport.field_h = WidgetStyleProperties.field_T - (AccountRegistrationPanel.field_C >> 1);
          LoginDialogSupport.field_d = new int[FullscreenFocusCanvas.field_d.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = AccountInterfaceSupport.field_h;
          while (FullscreenFocusCanvas.field_d.length > var4Lifetime3) {
            var6Lifetime1 = DraggableWidgetContainer.field_B[var4Lifetime3];
            if (var6Lifetime1 < 0) {
              var5Lifetime3 = var5Lifetime3 + PendingRankingRequest.field_j;
            } else {
              var7Lifetime2 = AccountNameAndMenuTextSupport.measureMenuTextWidth(true, FullscreenFocusCanvas.field_d[var4Lifetime3], 0);
              var8Lifetime1 = ClientInputAndNoticeResources.field_c - (var7Lifetime2 >> 1);
              var5Lifetime3 = var5Lifetime3 + FullscreenStatusDialog.field_N;
              LoginDialogSupport.field_d[var4Lifetime3] = new int[4];
              LoginDialogSupport.field_d[var4Lifetime3][0] = var8Lifetime1 - PendingValueRequest.field_f;
              LoginDialogSupport.field_d[var4Lifetime3][1] = var5Lifetime3;
              LoginDialogSupport.field_d[var4Lifetime3][2] = var7Lifetime2 + (PendingValueRequest.field_f << 1);
              var5Lifetime3 = var5Lifetime3 + ((DualLinkDequeIterator.field_b << 1) + FullscreenStatusDialog.field_N + DisplayNameSelectionPanel.field_D);
              LoginDialogSupport.field_d[var4Lifetime3][3] = DisplayNameSelectionPanel.field_D + (DualLinkDequeIterator.field_b << 1);
            }
            var4Lifetime3++;
          }
          if (AchievementNotification.field_m == 2) {
            CircularSliderPainter.field_j.initializeSelection(-1, -1, 0, param2);
          } else {
            CircularSliderPainter.field_j.initializeSelection(0, DefaultTextWidgetRenderer.findNoticeActionAt(AccountNameAndSpriteSupport.field_a, (byte) 71, DiskCacheWorker.field_d), 0, param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var3), "gb.F(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void putCachedValue(Object param0, byte param1, long param2) {
        try {
          this.putWeightedValue(0, param0, 1, param2);
          int var5_int = -24 % ((-26 - param1) / 63);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "gb.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void readUpdatedDisplayName(int param0) {
        field_h = NetworkArchiveRequest.field_t.readString(2);
        CharSequence var2 = (CharSequence) ((Object) field_h);
        ModalDialog.field_E = AccountNameAndSpriteSupport.normalizeAccountName(-88, var2);
        if (param0 > -27) {
          WeightedLruCache.readUpdatedDisplayName(-121);
        }
    }

    private WeightedLruCache() throws Throwable {
        throw new Error();
    }

    static {
        field_e = "WAVE";
        field_g = new String[]{"First Fight", "Pincer", "Breakout", "Dominion", "Gridlock", "Orb Central"};
    }
}
