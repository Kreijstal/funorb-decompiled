/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MidiNoteMask extends IntrusiveNode {
    byte[] field_k;
    static MouseInputHandler field_j;
    static int field_l;
    static boolean field_i;
    static PacketBuffer field_h;

    final static FrameTimer createFrameTimer(int param0) {
        if (param0 != -1) {
          field_l = -11;
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    final static void resetAccountDialogState(int param0) {
        int var1 = 0;
        int var2 = SolKnight.field_L ? 1 : 0;
        AccountValidationResult.field_b = false;
        WeightedObjectCache.field_a = null;
        if (param0 != 0) {
          field_i = false;
        }
        if (RegistrationAndAchievementState.field_b) {
          AccountAndGameInputState.field_e.showConnectionFailure(125);
        } else {
          var1 = StripedProgressWidget.field_H;
          if (var1 <= 0) {
          } else {
            if (1 != var1) {
              WeightedObjectCache.field_a = LoginPanel.substituteIndexedPlaceholders(MenuTextAndArchiveResponseState.field_b, new String[]{Integer.toString(var1)}, param0 ^ -63);
            } else {
              WeightedObjectCache.field_a = SpriteBackedWidgetStyle.field_m;
            }
            WeightedObjectCache.field_a = ProgressMessageDialog.joinTextParts(new CharSequence[]{(CharSequence) ((Object) WeightedObjectCache.field_a), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) RasterBuffer.field_b)}, (byte) -93);
          }
          AccountAndGameInputState.field_e.closeDialog(true);
          StatefulWidgetTheme.showAccountProgressDialog(18962);
        }
    }

    final static void drawOverlayOptionsAndCountdown(int param0) {
        int var3 = 0;
        int stackIn_21_0 = 0;
        int stackIn_24_0 = 0;
        String stackIn_29_0 = null;
        String stackIn_36_0 = null;
        String stackIn_42_0 = null;
        boolean stackIn_43_1 = false;
        ThreePieceFrameSprites stackIn_48_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        long var3_long = 0L;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        ThreePieceFrameSprites var9 = null;
        int var10 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = SolKnight.field_L ? 1 : 0;
        try {
          var1_int = DropTargetWidgetContainer.field_J;
          var2 = 0;
          if (AlphaWidgetContainer.field_M == 2) {
            var3_long = -LoginRetryAndKeyboardState.field_f + ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
            var2 = (int)((-var3_long + 10999L) / 1000L);
            if (0 > var2) {
              var2 = 0;
            }
          }
          if (param0 != -4537) {
            field_l = -128;
          }
          for (var3 = 0; var3 < MenuTextAndArchiveResponseState.field_d.length; var3++) {
            var4 = ImageProducerRasterBuffer.field_l[var3];
            if (var4 >= 0) {
              if (DraggableWidgetContainer.field_K.field_f != var4) {
                var5 = FrameTimer.field_c;
              } else {
                var5 = InputFieldPainterAndLoginFactory.field_b;
              }
            } else {
              var5 = MenuAndCacheResources.field_d;
            }
            var6 = MenuTextAndArchiveResponseState.field_d[var3];
            if (2 == AlphaWidgetContainer.field_M &&
              var2 == 1) {
              if (FullscreenAndPlanetResources.field_b.length >= ModalDialogHost.field_I.length) {
                stackIn_21_0 = FullscreenAndPlanetResources.field_b.length;
              } else {
                stackIn_21_0 = ModalDialogHost.field_I.length;
              }
              var7 = stackIn_21_0;
              if (PendingScoreSubmission.field_h.length < ConfirmedEmailAvailabilityValidator.field_o.length) {
                stackIn_24_0 = ConfirmedEmailAvailabilityValidator.field_o.length;
              } else {
                stackIn_24_0 = PendingScoreSubmission.field_h.length;
              }
              var8 = stackIn_24_0;
              if (var3 >= 6 &&
                6 + var7 > var3) {
                if (-var7 + (-6 + var3) + FullscreenAndPlanetResources.field_b.length >= 0) {
                  stackIn_29_0 = FullscreenAndPlanetResources.field_b[var3 - 6 - (-FullscreenAndPlanetResources.field_b.length + var7)];
                } else {
                  stackIn_29_0 = "";
                }
                var6 = stackIn_29_0;
              }
              if (var7 + 7 <= var3 &&
                var3 < 7 - (-var7 - var8)) {
                if (PendingScoreSubmission.field_h.length > -var7 - 7 + var3) {
                  stackIn_36_0 = PendingScoreSubmission.field_h[-var7 + var3 - 7];
                } else {
                  stackIn_36_0 = "";
                }
                var6 = stackIn_36_0;
              }
            }
            if (var4 == -2) {
              var6 = Integer.toString(var2);
            }
            stackIn_42_0 = var6;
            stackIn_43_1 = !(var4 < 0);
            var7Lifetime1 = LogoSpriteAndProjectionState.measureMenuTextWidth(stackIn_42_0, stackIn_43_1, (byte) 99);
            var8Lifetime1 = PcmOutputWorker.field_d - (var7Lifetime1 >> 1);
            if (var4 >= 0) {
              var1_int = var1_int + EditableTextField.field_N;
              if (DraggableWidgetContainer.field_K.field_f != var4) {
                stackIn_48_0 = ClientProtocolPhaseAndLevelState.field_d;
              } else {
                stackIn_48_0 = SaveResultsPromptAndUiResources.field_a;
              }
              var9 = stackIn_48_0;
              if (var9 != null) {
                var9.drawSpriteFrame(false, var7Lifetime1 + (PendingAchievementSubmission.field_i << 1), var1_int, AccountMenuPainter.field_c + (MusicPatchEnvelope.field_l << 1), var8Lifetime1 - PendingAchievementSubmission.field_i);
              }
              var1_int = var1_int + MusicPatchEnvelope.field_l;
            }
            if (var4 < 0) {
              LabeledWidgetContainer.field_H.drawString(var6, var8Lifetime1, var1_int + ArchiveIndex.field_g, var5, -1);
              var1_int = var1_int + RegistrationTextAndFrameState.field_i;
            } else {
              ClientProtocolPhaseAndLevelState.field_f.drawString(var6, var8Lifetime1, var1_int + IndexedSpriteState.field_k, var5, -1);
              var1_int = var1_int + (AccountMenuPainter.field_c + (EditableTextField.field_N + MusicPatchEnvelope.field_l));
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1), "ee.D(" + param0 + ')');
        }
    }

    MidiNoteMask(byte[] param0) {
        try {
          this.field_k = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ee.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawLogoMeshes(int param0) {
        int var15 = 0;
        int var17_int = 0;
        int var18 = 0;
        int var1_int = 0;
        int[] var2 = null;
        int var3 = 0;
        StarSpritesAndAccountText var4_ref_uh = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        double var10 = 0.0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var16 = 0;
        StarSpritesAndAccountText var17 = null;
        int var19 = 0;
        int[] var20 = null;
        int[] var21 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        StarSpritesAndAccountText var17Lifetime1;
        StarSpritesAndAccountText var17Lifetime2;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        double var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = SolKnight.field_L ? 1 : 0;
        try {
          WidgetThemeDefinition.field_m = new int[]{0, 0, -8144, 65536, 0, 0, 0, -65536, 0, 0, 0, 65536};
          var1_int = DelegatingCanvas.field_d.length;
          var21 = new int[var1_int];
          var20 = var21;
          var2 = var20;
          for (var3 = 0; var3 < var1_int; var3++) {
            var4_ref_uh = DelegatingCanvas.field_d[var3];
            var17 = var4_ref_uh;
            var17Lifetime2 = var4_ref_uh;
            var4_ref_uh.computeMeshBoundsIfNeeded(32767);
            SecondaryNodeHashTable.updateLogoMeshOrientation((byte) 126, var3);
            var5 = var4_ref_uh.field_E + var4_ref_uh.field_Q >> 1;
            var6 = var4_ref_uh.field_t + var4_ref_uh.field_m >> 1;
            var7 = var4_ref_uh.field_N + var4_ref_uh.field_G >> 1;
            var8 = WidgetThemeDefinition.field_m[9] >> 2;
            var9 = WidgetThemeDefinition.field_m[10] >> 2;
            var10_int = WidgetThemeDefinition.field_m[11] >> 2;
            var11 = var8 * AccountFeedbackAndFrameHistory.field_e[3] + var9 * AccountFeedbackAndFrameHistory.field_e[4] + AccountFeedbackAndFrameHistory.field_e[5] * var10_int >> 14;
            var12 = AccountFeedbackAndFrameHistory.field_e[8] * var10_int + AccountFeedbackAndFrameHistory.field_e[7] * var9 + var8 * AccountFeedbackAndFrameHistory.field_e[6] >> 14;
            var13 = AccountFeedbackAndFrameHistory.field_e[9] * var8 + var9 * AccountFeedbackAndFrameHistory.field_e[10] + AccountFeedbackAndFrameHistory.field_e[11] * var10_int >> 14;
            var2[var3] = var12 * var6 + var11 * var5 + var13 * var7 >> 16;
          }
          if (param0 < 30) {
            field_j = (MouseInputHandler) null;
          }
          var3Lifetime1 = WidgetThemeDefinition.field_m[9] >> 8;
          var4 = WidgetThemeDefinition.field_m[10] >> 8;
          var5Lifetime1 = WidgetThemeDefinition.field_m[11] >> 8;
          var6Lifetime1 = BufferedSocket.field_h << 4;
          var7Lifetime1 = 0;
          var8Lifetime1 = PasswordValidator.sampleFixedPointSine((byte) -64, var6Lifetime1) >> 8;
          var9Lifetime1 = RegistrationAndSoundStatusText.sampleFixedPointCosine((byte) -30, var6Lifetime1) >> 8;
          if (PacketBuffer.field_j != -1 &&
            BufferedSocket.field_m != -1) {
            var9Lifetime1 = -128;
            var7Lifetime1 = PacketBuffer.field_j - 320;
            var8Lifetime1 = 240 - BufferedSocket.field_m;
          }
          var10 = 256.0 / Math.sqrt((double)(var8Lifetime1 * var8Lifetime1 + var7Lifetime1 * var7Lifetime1 + var9Lifetime1 * var9Lifetime1));
          var8Lifetime1 = (int)((double)var8Lifetime1 * var10);
          var9Lifetime1 = (int)((double)var9Lifetime1 * var10);
          var7Lifetime1 = (int)((double)var7Lifetime1 * var10);
          var12Lifetime1 = var7Lifetime1 - var3Lifetime1;
          var13Lifetime1 = var8Lifetime1 - var4;
          var14 = var9Lifetime1 - var5Lifetime1;
          var10Lifetime1 = 256.0 / Math.sqrt((double)(var14 * var14 + var13Lifetime1 * var13Lifetime1 + var12Lifetime1 * var12Lifetime1));
          var13Lifetime1 = (int)((double)var13Lifetime1 * var10Lifetime1);
          var12Lifetime1 = (int)((double)var12Lifetime1 * var10Lifetime1);
          var14 = (int)((double)var14 * var10Lifetime1);
          for (var15 = 0; var15 < DelegatingCanvas.field_d.length; var15++) {
            var16 = 0;
            for (var17_int = 1; var17_int < DelegatingCanvas.field_d.length; var17_int++) {
              if (var21[var17_int] > var21[var16]) {
                var16 = var17_int;
              }
            }
            var2[var16] = -2147483648;
            var17Lifetime1 = DelegatingCanvas.field_d[var16];
            SecondaryNodeHashTable.updateLogoMeshOrientation((byte) 126, var16);
            for (var18 = 0; var18 < 3; var18++) {
              AccountFeedbackAndFrameHistory.field_e[var18] = AccountFeedbackAndFrameHistory.field_e[var18] + LoginFieldRenderer.field_v[var15][var18];
            }
            LoginIdentifier.projectMeshAndBucketFaces(var17Lifetime1, false, WidgetThemeDefinition.field_m, AccountFeedbackAndFrameHistory.field_e, true, false, 5);
            SectorCacheStore.drawLitMesh((byte) 77, var12Lifetime1, var14, var9Lifetime1, var17Lifetime1, var13Lifetime1, var8Lifetime1, var7Lifetime1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1), "ee.A(" + param0 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_h = null;
        field_j = null;
        int var1 = -126 % ((-79 - param0) / 34);
    }

    static {
        field_j = new MouseInputHandler();
    }
}
