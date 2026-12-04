/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureReadyMessageState {
    static String field_a;

    final static int findMenuItemAtPoint(int param0, byte param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_9_0 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = BachelorFridge.field_y;
        try {
          if (param1 > -122) {
            field_a = (String) null;
          }
          var3_int = 0;
          var4 = GasCloudSpecial.field_q;
          while (FrameAndConfirmButtonPainter.field_a.length > var3_int) {
            var5 = MessageMenuActionCodes.field_l[var3_int];
            if (var5 < 0) {
              var4 = var4 + MusicPatchEnvelope.field_i;
            } else {
              var6 = AgeValidator.measureOverlayText(true, true, FrameAndConfirmButtonPainter.field_a[var3_int]);
              var4 = var4 + DraggableWidgetContainer.field_J;
              var7 = ByteArrayPoolSupport.field_a - (var6 >> 1);
              if (SleepAnimation.containsPointInRectangle(BoardView.field_t + (ShieldEvent.field_r << 1), param2, var6 + (ConfirmedEmailAvailabilityValidator.field_k << 1), 1, var7 - ConfirmedEmailAvailabilityValidator.field_k, var4, param0)) {
                stackIn_9_0 = var5;
                return stackIn_9_0;
              }
              var4 = var4 + (DraggableWidgetContainer.field_J + (ShieldEvent.field_r << 1) + BoardView.field_t);
            }
            var3_int++;
          }
          stackIn_14_0 = -1;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "rh.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void checkAppletUsernameParameter(int param0, java.applet.Applet param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        CharSequence var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 19007) {
            return;
          }
          var2 = param1.getParameter("username");
          if (var2 != null) {
            var3 = (CharSequence) ((Object) var2);
            if (0L != MassPoisonSpecial.encodeBase37AccountName(var3, true)) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_8_0 = var2_ref;
          stackIn_8_1 = new StringBuilder().append("rh.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 0) {
          return;
        }
        field_a = null;
    }

    final static void updateBottomChatPanel(int param0, int param1, boolean param2, int param3) {
        int var4_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        UiComponent var5 = null;
        int var6 = 0;
        int var7 = 0;
        IntrusiveDeque var8 = null;
        String var9 = null;
        LobbyChatEntry var10 = null;
        var7 = BachelorFridge.field_y;
        try {
          if (FridgeInterface.field_b > FishRainSpecial.field_t) {
            FishRainSpecial.field_t = FishRainSpecial.field_t + 1;
          }
          if (ProgressDialog.field_U.field_f != QuickChatPhraseDefinition.field_p) {
            BattleSessionController.field_f = BattleSessionController.field_f + (ProgressDialog.field_U.field_f - QuickChatPhraseDefinition.field_p);
            QuickChatPhraseDefinition.field_p = ProgressDialog.field_U.field_f;
          }
          if (FishRainSpecial.field_t <= 0) {
            return;
          }
          DamageEffect.layoutChatPanelTransition(false);
          if (param1 < 45) {
            var8 = (IntrusiveDeque) null;
            CreatureReadyMessageState.writeFridgeStateUpdate(true, (IntrusiveDeque) null);
          }
          SoundCache.field_a.updateComponentTreeInput(19842, param2);
          if (BirthMonthSelector.field_d != null) {
            if (AlphaWidgetContainer.field_I) {
              BirthMonthSelector.field_d.processInput(param2, SoundCache.field_a.field_D, SoundCache.field_a.field_M, 6381);
            } else {
              BirthMonthSelector.field_d = null;
            }
          }
          for (var4_int = 0; var4_int < 5; var4_int++) {
            var5 = FridgeTutorialAndAssetState.field_l[var4_int];
            if (var5 != null) {
              if (0 != var5.field_R) {
                LineNoiseOperator.openChatFilterMenu(var4_int, var5, (byte) 124);
              }
              var6 = AccountRequestState.getChatFilterForChannel(var4_int, 26291);
              PasswordValidator.field_i[var4_int].field_v = ClientException.field_b[var6];
              ArenaIntroductionTutorialLesson.field_m[var4_int].field_Z = ChatPasswordWarningState.field_a[var6];
            }
          }
          if (FullscreenFocusCanvas.field_a.field_R != 0) {
            HslAdjustOperator.field_n = new ReportReasonDialog(FullscreenFocusCanvas.field_a.field_D, FullscreenFocusCanvas.field_a.field_M, FullscreenFocusCanvas.field_a.field_sb, FullscreenFocusCanvas.field_a.field_p, param3, BoundedRandomAccessFile.field_d, FridgeFoodListState.field_c, SlowAllEvent.field_s, CreatureArtworkAndCatalogState.field_m, RageAnimation.field_v, DefeatedCreatureEntry.field_k, (String) null, 0L);
          }
          var10 = IndexedBattleSoundAction.rebuildChatHistoryRows(param0, (byte) 114, AxisScrollbar.field_Bb, LeaderboardRequestAndNoticeState.field_h);
          if (var10 != null) {
            ShuffleAnimation.openChatMessageContextMenu(var10, (byte) -111);
          }
          var9 = HighlightedFoodIcons.updateChatComposition(2);
          if (var9 != null) {
            MusicPatchPcmStream.field_m = var9;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var4), "rh.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void writeFridgeStateUpdate(boolean param0, IntrusiveDeque param1) {
        int var2_int = 0;
        int var3 = 0;
        PendingFoodItemCount var4 = null;
        int var5 = 0;
        int var6 = BachelorFridge.field_y;
        try {
          if (AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
            throw new IllegalStateException();
          }
          StandardContentDialog.field_fb.writeCipheredByte(80, (byte) 107);
          if (param0) {
            field_a = (String) null;
          }
          StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 2;
          var2_int = StandardContentDialog.field_fb.position;
          StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 1;
          var3 = 0;
          var4 = (PendingFoodItemCount) (param1.beginForward((byte) 90));
          while (var4 != null) {
            StandardContentDialog.field_fb.writeByte(var4.field_h, 0);
            var3++;
            StandardContentDialog.field_fb.writeByte(var4.field_g, 0);
            var4 = (PendingFoodItemCount) (param1.nextForward(0));
          }
          var5 = StandardContentDialog.field_fb.position;
          StandardContentDialog.field_fb.position = var2_int;
          StandardContentDialog.field_fb.writeByte(var3, 0);
          StandardContentDialog.field_fb.position = var5;
          StandardContentDialog.field_fb.writeLengthShort((byte) -88, -var2_int + StandardContentDialog.field_fb.position);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "rh.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "<%0> ready!";
    }
}
