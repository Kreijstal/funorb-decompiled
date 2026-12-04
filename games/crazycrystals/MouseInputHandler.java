/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MouseInputHandler implements java.awt.event.MouseListener, java.awt.event.MouseMotionListener, java.awt.event.FocusListener {
    static int field_a;
    static FrontendMenu field_b;
    static RgbSprite field_c;
    static SpatialSoundEffect field_d;

    public final synchronized void mouseEntered(java.awt.event.MouseEvent param0) {
        try {
          if (null != IntrusiveDequeIterator.field_b) {
            PasswordFieldRenderer.field_s = 0;
            PlayerTileEntity.field_C = param0.getX();
            OffsetSparkBurstOverlay.field_s = param0.getY();
            ArchiveRequest.field_m = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "a.mouseEntered(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mousePressed(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != IntrusiveDequeIterator.field_b) {
            PasswordFieldRenderer.field_s = 0;
            FloatingScoreLabel.field_g = param0.getX();
            ValidationStatusIcon.field_I = param0.getY();
            ClientClockSupport.correctedCurrentTimeMillis((byte) -57);
            if (javax.swing.SwingUtilities.isRightMouseButton(param0)) {
              AlphaWidgetContainer.field_y = 2;
              MenuOverlay.field_b = 2;
            } else {
              AlphaWidgetContainer.field_y = 1;
              MenuOverlay.field_b = 1;
            }
            var2_int = param0.getModifiers();
            ArchiveRequest.field_m = true;
            if ((var2_int & 4) != 0) {
            }
            if (0 == (16 & var2_int)) {
            }
            if ((8 & var2_int) != 0) {
            }
          }
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("a.mousePressed(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public final synchronized void mouseExited(java.awt.event.MouseEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (IntrusiveDequeIterator.field_b != null) {
            PasswordFieldRenderer.field_s = 0;
            PlayerTileEntity.field_C = -1;
            OffsetSparkBurstOverlay.field_s = -1;
            ArchiveRequest.field_m = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("a.mouseExited(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final synchronized void mouseMoved(java.awt.event.MouseEvent param0) {
        try {
          if (IntrusiveDequeIterator.field_b != null) {
            PasswordFieldRenderer.field_s = 0;
            PlayerTileEntity.field_C = param0.getX();
            OffsetSparkBurstOverlay.field_s = param0.getY();
            ArchiveRequest.field_m = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "a.mouseMoved(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseDragged(java.awt.event.MouseEvent param0) {
        try {
          if (IntrusiveDequeIterator.field_b != null) {
            PasswordFieldRenderer.field_s = 0;
            PlayerTileEntity.field_C = param0.getX();
            OffsetSparkBurstOverlay.field_s = param0.getY();
            ArchiveRequest.field_m = true;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "a.mouseDragged(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void mouseReleased(java.awt.event.MouseEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != IntrusiveDequeIterator.field_b) {
            PasswordFieldRenderer.field_s = 0;
            MenuOverlay.field_b = 0;
            ArchiveRequest.field_m = true;
            var2_int = param0.getModifiers();
            if ((var2_int & 4) == 0) {
            }
            if ((var2_int & 8) != 0) {
            }
            if ((var2_int & 16) != 0) {
            }
          }
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("a.mouseReleased(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void configureClientNoticeTheme(int param0, int param1, int param2, int param3, int param4, BitmapFont param5, int param6, int param7, BitmapFont param8, int param9, int param10, int param11, NineSliceFrame param12, NineSliceFrame param13, int param14, NineSliceFrame param15, int param16, int param17, int param18, int param19, int param20) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        try {
          if (param2 != 0) {
            return;
          }
          OffsetEntityTile.configureOverlayFonts(param5, param8, 107, param18);
          DelayedIncomingPacket.setOverlayLineMetrics(param20, param3, param4, param0, (byte) -16);
          TextMenuButton.setSessionMenuCenter(param7, -20, param1);
          PuzzleTile.configureNoticePanelFrames(param16, param15, param17, param13, param14, (byte) 104);
          AccountRequestState.configureNoticeFrameStyle(param6, param12, 250, param9);
          KeyboardInputHandler.setOverlayTextColors(param11, (byte) 118, param10, param19);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_6_0 = var21;
          stackIn_6_1 = new StringBuilder().append("a.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param13 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param14).append(',');
          if (param15 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param16).append(',').append(param17).append(',').append(param18).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public static void clearMouseInputSharedReferences(boolean param0) {
        field_b = null;
        field_d = null;
        field_c = null;
        if (!param0) {
          NineSliceFrame var2 = (NineSliceFrame) null;
          MouseInputHandler.configureClientNoticeTheme(74, 5, -18, 74, -59, (BitmapFont) null, -54, -86, (BitmapFont) null, -31, 85, -40, (NineSliceFrame) null, (NineSliceFrame) null, 11, (NineSliceFrame) null, -17, -43, 64, -124, 62);
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (IntrusiveDequeIterator.field_b != null) {
            MenuOverlay.field_b = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("a.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void handleLoginConnectionResult(byte param0) {
        int var1;
        int var2;
        CharSequence var3;
        var2 = CrazyCrystals.field_B;
        ValidatedTextField.field_T = null;
        InheritableUiStyle.field_t = false;
        if (param0 != 63) {
          var3 = (CharSequence) null;
          MouseInputHandler.isDisplayNameValid(-70, (CharSequence) null);
        }
        if (NameCheckAndPixelEffects.field_d) {
          SectorCacheStore.field_a.showConnectionFailure(126);
        } else {
          var1 = ProgressDialog.field_V;
          if (var1 > 0) {
            if (var1 != 1) {
              ValidatedTextField.field_T = AgeValidator.substituteIndexedPlaceholders(new String[]{Integer.toString(var1)}, BouncyBall.field_t, 3);
            } else {
              ValidatedTextField.field_T = ProxyAuthenticationRequiredException.field_a;
            }
            ValidatedTextField.field_T = MusicPatch.joinText(new CharSequence[]{(CharSequence) ((Object) ValidatedTextField.field_T), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) LastCrystalBonus.field_h)}, (byte) -55);
          }
          SectorCacheStore.field_a.closeDialog((byte) -78);
          RichTextWidget.showConnectionProgressDialog(param0 - 60);
        }
    }

    final static boolean isDisplayNameValid(int param0, CharSequence param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_1_0 = false;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -38 / ((45 - param0) / 48);
          stackIn_1_0 = Bzip2State.hasValidDisplayNameCharacters((byte) -123, false, param1);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("a.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final static void openSessionOverlayMenu(int param0, int param1, boolean param2) {
        int stackIn_59_0 = 0;
        int stackIn_62_0 = 0;
        String[] stackIn_69_0 = null;
        int stackIn_69_1 = 0;
        String stackIn_70_2 = null;
        String[] stackIn_74_0 = null;
        int stackIn_74_1 = 0;
        int stackIn_74_2 = 0;
        int stackIn_74_3 = 0;
        String stackIn_77_2 = null;
        int stackIn_90_0 = 0;
        boolean stackIn_91_1 = false;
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
        var9 = CrazyCrystals.field_B;
        try {
          SpiderTallyStep.field_h = true;
          SpatialSoundEffect.field_g = param1;
          if (SpatialSoundEffect.field_g == 0) {
            var3_int = IntHashTable.wrapTextToBalancedLines(SurvivalBonus.field_m, IntrusiveNodeHashTable.field_a, -27815, LoginPanel.field_L, NetworkGameClient.field_y);
            var4 = 3 + var3_int;
            ClientContextException.field_b = new int[var4];
            SessionMenuAndScoreState.field_i = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              ClientContextException.field_b[var5] = -1;
            }
            ClientTextEncoding.field_a = new int[2];
            for (var5 = 0; var5 < var3_int; var5++) {
              SessionMenuAndScoreState.field_i[var5] = NetworkGameClient.field_y[var5];
            }
            SessionMenuAndScoreState.field_i[var4 - 3] = "";
            SessionMenuAndScoreState.field_i[-2 + var4] = ExplosionTileOverlay.field_m;
            ClientContextException.field_b[-2 + var4] = 0;
            ClientTextEncoding.field_a[0] = 4;
            SessionMenuAndScoreState.field_i[var4 - 1] = SpiderAttackPlayerAnimation.field_o;
            ClientContextException.field_b[-1 + var4] = 1;
            ClientTextEncoding.field_a[1] = 5;
          } else if (SpatialSoundEffect.field_g == 1) {
            var3_int = IntHashTable.wrapTextToBalancedLines(SurvivalBonus.field_m, IntrusiveNodeHashTable.field_a, -27815, LoginPanel.field_L, NetworkGameClient.field_y);
            var4 = var3_int + 2;
            ClientContextException.field_b = new int[var4];
            SessionMenuAndScoreState.field_i = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              ClientContextException.field_b[var5] = -1;
            }
            ClientTextEncoding.field_a = new int[1];
            for (var5 = 0; var3_int > var5; var5++) {
              SessionMenuAndScoreState.field_i[var5] = NetworkGameClient.field_y[var5];
            }
            SessionMenuAndScoreState.field_i[var4 - 2] = "";
            SessionMenuAndScoreState.field_i[var4 - 1] = SpiderAttackPlayerAnimation.field_o;
            ClientContextException.field_b[var4 - 1] = 0;
            ClientTextEncoding.field_a[0] = 5;
          } else if (SpatialSoundEffect.field_g != 2) {
            if (3 == SpatialSoundEffect.field_g) {
              if (ResultScene.field_a.privilegedTasksEnabled) {
                var3_int = IntHashTable.wrapTextToBalancedLines(SurvivalBonus.field_m, WeightedCacheEntry.field_m, -27815, LoginPanel.field_L, NetworkGameClient.field_y);
              } else {
                var3_int = IntHashTable.wrapTextToBalancedLines(SurvivalBonus.field_m, FullscreenStatusDialog.field_U, -27815, LoginPanel.field_L, NetworkGameClient.field_y);
              }
              var4 = var3_int + 2;
              ClientContextException.field_b = new int[var4];
              SessionMenuAndScoreState.field_i = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                ClientContextException.field_b[var5] = -1;
              }
              ClientTextEncoding.field_a = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                SessionMenuAndScoreState.field_i[var5] = NetworkGameClient.field_y[var5];
              }
              SessionMenuAndScoreState.field_i[var4 - 2] = "";
              SessionMenuAndScoreState.field_i[-1 + var4] = SpiderAttackPlayerAnimation.field_o;
              ClientContextException.field_b[-1 + var4] = 0;
              ClientTextEncoding.field_a[0] = 5;
            } else if (SpatialSoundEffect.field_g == 4) {
              var3_int = IntHashTable.wrapTextToBalancedLines(SurvivalBonus.field_m, NameSuggestionsPanel.field_C, -27815, LoginPanel.field_L, NetworkGameClient.field_y);
              var4 = var3_int + 2;
              ClientContextException.field_b = new int[var4];
              SessionMenuAndScoreState.field_i = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                ClientContextException.field_b[var5] = -1;
              }
              ClientTextEncoding.field_a = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                SessionMenuAndScoreState.field_i[var5] = NetworkGameClient.field_y[var5];
              }
              SessionMenuAndScoreState.field_i[var4 - 2] = "";
              SessionMenuAndScoreState.field_i[-1 + var4] = SpiderAttackPlayerAnimation.field_o;
              ClientContextException.field_b[var4 - 1] = 0;
              ClientTextEncoding.field_a[0] = 5;
            } else {
              if (SpatialSoundEffect.field_g != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = IntHashTable.wrapTextToBalancedLines(SurvivalBonus.field_m, BallClearingBonus.field_i, -27815, LoginPanel.field_L, NetworkGameClient.field_y);
              var4 = var3_int + 3;
              SessionMenuAndScoreState.field_i = new String[var4];
              ClientContextException.field_b = new int[var4];
              for (var5 = 0; var4 > var5; var5++) {
                ClientContextException.field_b[var5] = -1;
              }
              ClientTextEncoding.field_a = new int[2];
              for (var5 = 0; var3_int > var5; var5++) {
                SessionMenuAndScoreState.field_i[var5] = NetworkGameClient.field_y[var5];
              }
              SessionMenuAndScoreState.field_i[var4 - 3] = "";
              SessionMenuAndScoreState.field_i[-2 + var4] = MostCrystalsBonus.field_h;
              ClientContextException.field_b[-2 + var4] = 0;
              ClientTextEncoding.field_a[0] = 3;
              SessionMenuAndScoreState.field_i[-1 + var4] = SpiderAttackPlayerAnimation.field_o;
              ClientContextException.field_b[-1 + var4] = 1;
              ClientTextEncoding.field_a[1] = 5;
            }
          } else {
            var3_int = IntHashTable.wrapTextToBalancedLines(SurvivalBonus.field_m, AgeValidator.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, LoginResultAndFriendLookup.field_b, 3), -27815, LoginPanel.field_L, NetworkGameClient.field_y);
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(NetworkGameClient.field_y[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            ClientSessionPacketSupport.field_a = new String[var4];
            ArrayBlockSupport.copyObjectRange(NetworkGameClient.field_y, 0, ClientSessionPacketSupport.field_a, 0, var4);
            ClientClockSupport.field_c = new String[-1 + var3_int - var4];
            ArrayBlockSupport.copyObjectRange(NetworkGameClient.field_y, 1 + var4, ClientClockSupport.field_c, 0, -1 + (-var4 + var3_int));
            var3_int = IntHashTable.wrapTextToBalancedLines(SurvivalBonus.field_m, AgeValidator.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, ModelMesh.field_t, 3), -27815, LoginPanel.field_L, NetworkGameClient.field_y);
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(NetworkGameClient.field_y[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            OffsetEntityTile.field_r = new String[var4];
            ArrayBlockSupport.copyObjectRange(NetworkGameClient.field_y, 0, OffsetEntityTile.field_r, 0, var4);
            NameCheckAndPixelEffects.field_a = new String[-var4 + (var3_int - 1)];
            ArrayBlockSupport.copyObjectRange(NetworkGameClient.field_y, 1 + var4, NameCheckAndPixelEffects.field_a, 0, -1 + (-var4 + var3_int));
            if (ClientSessionPacketSupport.field_a.length < OffsetEntityTile.field_r.length) {
              stackIn_59_0 = OffsetEntityTile.field_r.length;
            } else {
              stackIn_59_0 = ClientSessionPacketSupport.field_a.length;
            }
            var5 = stackIn_59_0;
            if (ClientClockSupport.field_c.length >= NameCheckAndPixelEffects.field_a.length) {
              stackIn_62_0 = ClientClockSupport.field_c.length;
            } else {
              stackIn_62_0 = NameCheckAndPixelEffects.field_a.length;
            }
            var6 = stackIn_62_0;
            var7 = var6 + (7 + var5);
            SessionMenuAndScoreState.field_i = new String[var7];
            ClientContextException.field_b = new int[var7];
            for (var8 = 0; var8 < var7; var8++) {
              ClientContextException.field_b[var8] = -1;
            }
            SessionMenuAndScoreState.field_i[0] = AccountCreationResultPanel.field_rb;
            ClientContextException.field_b[1] = 0;
            SessionMenuAndScoreState.field_i[1] = BombTallyStep.field_h;
            ClientTextEncoding.field_a = new int[2];
            SessionMenuAndScoreState.field_i[5] = "";
            ClientTextEncoding.field_a[1] = 2;
            ClientTextEncoding.field_a[0] = 5;
            SessionMenuAndScoreState.field_i[2] = PlayerSparkBurstAnimation.field_h;
            SessionMenuAndScoreState.field_i[3] = IntrusiveNode.field_a;
            SessionMenuAndScoreState.field_i[4] = AchievementSubmission.field_g;
            ClientContextException.field_b[3] = 1;
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_69_0 = SessionMenuAndScoreState.field_i;
              stackIn_69_1 = 6 + var8Lifetime2;
              if (-var5 + (var8Lifetime2 + OffsetEntityTile.field_r.length) >= 0) {
                stackIn_70_2 = OffsetEntityTile.field_r[OffsetEntityTile.field_r.length + (var8Lifetime2 - var5)];
              } else {
                stackIn_70_2 = "";
              }
              stackIn_69_0[stackIn_69_1] = stackIn_70_2;
            }
            SessionMenuAndScoreState.field_i[var5 + 6] = null;
            ClientContextException.field_b[6 + var5] = -2;
            for (var8Lifetime3 = 0; var8Lifetime3 < var6; var8Lifetime3++) {
              stackIn_74_0 = SessionMenuAndScoreState.field_i;
              stackIn_74_1 = var8Lifetime3 + var5 + 7;
              stackIn_74_2 = NameCheckAndPixelEffects.field_a.length;
              stackIn_74_3 = var8Lifetime3;
              if (stackIn_74_2 > stackIn_74_3) {
                stackIn_77_2 = NameCheckAndPixelEffects.field_a[var8Lifetime3];
              } else {
                stackIn_77_2 = "";
              }
              stackIn_74_0[stackIn_74_1] = stackIn_77_2;
            }
            RasterClipSnapshot.field_d = ClientClockSupport.correctedCurrentTimeMillis((byte) -60);
          }
          DefaultTextWidgetRenderer.field_l.field_b = ClientTextEncoding.field_a.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < SessionMenuAndScoreState.field_i.length; var4Lifetime1++) {
            stackIn_90_0 = 90;
            stackIn_91_1 = !(ClientContextException.field_b[var4Lifetime1] < 0);
            var5Lifetime1 = ArchiveLoadingProgress.measureSelectedFontTextWidthWithIntGuard(stackIn_90_0, stackIn_91_1, SessionMenuAndScoreState.field_i[var4Lifetime1]);
            if (var3_intLifetime1 < var5Lifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (SpatialSoundEffect.field_g == 2) {
            var10 = ClientSessionPacketSupport.field_a;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var5Lifetime2 < var10.length; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = ArchiveLoadingProgress.measureSelectedFontTextWidthWithIntGuard(98, false, var11);
              if (var7Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = ClientClockSupport.field_c;
            for (var5Lifetime2Lifetime1 = 0; var5Lifetime2Lifetime1 < var4_ref_String__Lifetime1.length; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = ArchiveLoadingProgress.measureSelectedFontTextWidthWithIntGuard(-113, false, var12);
              if (var3_intLifetime1 < var7Lifetime1Lifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          DisplayModeCatalog.field_a = ViewportSizingController.field_b + (var3_intLifetime1 - (var3_intLifetime1 >> 1));
          NumericParsingSupport.field_a = (field_a + SoundCache.field_c << 1) * DefaultTextWidgetRenderer.field_l.field_b;
          FullscreenNoticeType.field_c = -(var3_intLifetime1 >> 1) + ViewportSizingController.field_b;
          for (var4Lifetime2 = 0; var4Lifetime2 < SessionMenuAndScoreState.field_i.length; var4Lifetime2++) {
            stackIn_115_0 = NumericParsingSupport.field_a;
            if (ClientContextException.field_b[var4Lifetime2] >= 0) {
              stackIn_116_1 = BouncyBall.field_w;
            } else {
              stackIn_116_1 = ValidationStatusWidget.field_O;
            }
            NumericParsingSupport.field_a = stackIn_115_0 + stackIn_116_1;
          }
          SpiderWebTile.field_n = -(NumericParsingSupport.field_a >> 1) + SpiderRevealStep.field_n;
          StickyBall.field_z = new int[SessionMenuAndScoreState.field_i.length][];
          if (param0 <= 103) {
            return;
          }
          var4Lifetime3 = 0;
          var5Lifetime3 = SpiderWebTile.field_n;
          while (SessionMenuAndScoreState.field_i.length > var4Lifetime3) {
            var6Lifetime1 = ClientContextException.field_b[var4Lifetime3];
            if (var6Lifetime1 >= 0) {
              var7Lifetime2 = ArchiveLoadingProgress.measureSelectedFontTextWidthWithIntGuard(-112, true, SessionMenuAndScoreState.field_i[var4Lifetime3]);
              var5Lifetime3 = var5Lifetime3 + field_a;
              var8Lifetime1 = -(var7Lifetime2 >> 1) + ViewportSizingController.field_b;
              StickyBall.field_z[var4Lifetime3] = new int[4];
              StickyBall.field_z[var4Lifetime3][0] = var8Lifetime1 - LoadingScreenState.field_d;
              StickyBall.field_z[var4Lifetime3][1] = var5Lifetime3;
              StickyBall.field_z[var4Lifetime3][2] = var7Lifetime2 + (LoadingScreenState.field_d << 1);
              var5Lifetime3 = var5Lifetime3 + (field_a + (SoundCache.field_c << 1) + BouncyBall.field_w);
              StickyBall.field_z[var4Lifetime3][3] = BouncyBall.field_w + (SoundCache.field_c << 1);
            } else {
              var5Lifetime3 = var5Lifetime3 + ValidationStatusWidget.field_O;
            }
            var4Lifetime3++;
          }
          if (2 == SpatialSoundEffect.field_g) {
            DefaultTextWidgetRenderer.field_l.initializeSelection((byte) 41, param2, -1, -1);
          } else {
            DefaultTextWidgetRenderer.field_l.initializeSelection((byte) 41, param2, SecondaryNodeDeque.findSessionMenuActionAtPoint(-1013410975, ScoreModifierCountStep.field_i, IsaacRandom.field_h), 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3), "a.C(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public final void mouseClicked(java.awt.event.MouseEvent param0) {
        try {
          if (param0.isPopupTrigger()) {
            param0.consume();
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "a.mouseClicked(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
