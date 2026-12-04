/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlayerNameAndMenuSupport {
    static int field_b;
    static ContactNamePrompt field_d;
    static int[] field_c;
    static int[] field_a;

    final static void drawGameplayHelpPage(int param0) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = Vertigo2.field_L ? 1 : 0;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime1;
        int var9Lifetime2;
        int var10Lifetime1;
        int var10Lifetime2;
        int var11Lifetime1;
        int var11Lifetime2;
        TextureDrawingPrimitive.drawRoundedGameDialogFrame(70, 20, 100, 600, 320);
        BitmapFont var13 = ArchiveNetworkClient.field_c;
        int var2 = 2 + var13.field_z;
        int var3 = var13.field_z;
        int var4 = var13.field_z + var13.field_M;
        if (param0 != -32163) {
          return;
        }
        int var5 = 110 + DefaultTextWidgetRenderer.field_s.field_j;
        if (0 == TextureDrawingPrimitive.field_b) {
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 60, -1, 40, TextureOperator.field_w, var5);
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 84, -1, 410, RadialSelectorWidget.field_R, var5);
          var13.drawParagraph(ModalDialogHost.field_K, 40, var4 * 1 + (var3 + 130), 350, 225, 16777215, -1, 0, 0, var13.field_M + var13.field_z);
          NineSliceFrame.field_a.draw(60, 290);
          SoftwareRasterizer.drawVerticalLineAlpha(390, var3 + 130 + 4, 324 - (-var3 + 80), 16777215, 100);
          var13.drawParagraph(IncomingPlayerInputBatch.field_w, 410, 130 + (var3 + 1 * var4), 190, 225, 16777215, -1, 0, 0, var13.field_z + var13.field_M);
          var13.drawParagraph(ControlGuideIconResources.field_b, 410, var4 * 1 + var3 + 130, 190, 225, 16777215, -1, 2, 0, var13.field_z + var13.field_M);
          DefaultTextWidgetRenderer.field_s.renderRightAlignedText(590, param0 + 32132, 16777215, var5, 1, SavedLoginMethod.formatProgressCount((byte) 118, 1 + TextureDrawingPrimitive.field_b, 5));
          return;
        }
        if (1 == TextureDrawingPrimitive.field_b) {
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 61, -1, 40, MeshMaterial.field_b, var5);
          var6 = 30;
          var7 = var3 + 130 + 2 * var4;
          var8 = IntrusiveNode.field_i[0].field_y;
          var9 = IntrusiveNode.field_i[0].field_t;
          var10 = 0;
          var11 = 3;
          LevelSimulation.drawTutorialEntries(var10, var8, var2, MenuSelectionCursor.field_j, var11, var13, 225, var6, QuickChatMenu.field_Sb, var7, 128, IntrusiveNode.field_i, var9);
          SoftwareRasterizer.drawVerticalLineAlpha(320, var3 + 130 + 4, 320 - (80 - (var3 + 4)), 16777215, 100);
          var6 += 300;
          var11 += 3;
          var10 += 3;
          LevelSimulation.drawTutorialEntries(var10, var8, var2, MenuSelectionCursor.field_j, var11, var13, 225, var6, QuickChatMenu.field_Sb, var7, 128, IntrusiveNode.field_i, var9);
          if (var12 == 0) {
            DefaultTextWidgetRenderer.field_s.renderRightAlignedText(590, param0 + 32132, 16777215, var5, 1, SavedLoginMethod.formatProgressCount((byte) 118, 1 + TextureDrawingPrimitive.field_b, 5));
            return;
          }
        }
        if (TextureDrawingPrimitive.field_b != 2) {
          if (TextureDrawingPrimitive.field_b == 3) {
            DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 81, -1, 40, CrossfadingMidiPcmStream.field_A, var5);
            var6Lifetime1 = 30;
            var7Lifetime1 = 130 + var3 + var4 * 2;
            var8Lifetime1 = DisplayNameSuggestionSupport.field_g[0].field_y;
            var9Lifetime1 = DisplayNameSuggestionSupport.field_g[0].field_t;
            var10Lifetime1 = 0;
            var11Lifetime1 = 4;
            LevelSimulation.drawTutorialEntries(var10Lifetime1, var8Lifetime1, var2, QuickChatMenuBuilder.field_a, var11Lifetime1, var13, 225, var6Lifetime1, LevelRenderable.field_e, var7Lifetime1, 128, DisplayNameSuggestionSupport.field_g, var9Lifetime1);
            var10Lifetime1 += 4;
            var6Lifetime1 += 300;
            var11Lifetime1 += 3;
            SoftwareRasterizer.drawVerticalLineAlpha(320, 134 + var3, 320 - (80 + (-4 - var3)), 16777215, 100);
            LevelSimulation.drawTutorialEntries(var10Lifetime1, var8Lifetime1, var2, QuickChatMenuBuilder.field_a, var11Lifetime1, var13, 225, var6Lifetime1, LevelRenderable.field_e, var7Lifetime1, param0 + 32291, DisplayNameSuggestionSupport.field_g, var9Lifetime1);
            if (var12 == 0) {
              DefaultTextWidgetRenderer.field_s.renderRightAlignedText(590, param0 + 32132, 16777215, var5, 1, SavedLoginMethod.formatProgressCount((byte) 118, 1 + TextureDrawingPrimitive.field_b, 5));
              return;
            }
          }
          if (TextureDrawingPrimitive.field_b != 4) {
            DefaultTextWidgetRenderer.field_s.renderRightAlignedText(590, param0 + 32132, 16777215, var5, 1, SavedLoginMethod.formatProgressCount((byte) 118, 1 + TextureDrawingPrimitive.field_b, 5));
            return;
          }
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 98, -1, 40, GameTextAndContactActions.field_b, var5);
          var13.drawParagraph(RegistrationAgreementPane.field_K, 40, var4 * 1 + (130 + var3), 540, 225, 16777215, -1, 0, 0, var13.field_z + var13.field_M);
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(15637810, (byte) 109, -1, 40, NormalMapTextureFilter.field_H, var5 + 76);
          var13.drawParagraph(StartupProgressTracker.field_k, 40, var4 / 2 + var5 + 76, 540, 225, 16777215, -1, 0, 0, var13.field_z + var13.field_M);
          DefaultTextWidgetRenderer.field_s.renderTextToOverlay(15637810, (byte) 67, -1, 40, AccountNameAvailabilityValidator.field_r, var5 + 156);
          var13.drawParagraph(LineTexturePrimitive.field_i, 40, var4 / 2 + var5 + 156, 540, 225, 16777215, -1, 0, 0, var13.field_M + var13.field_z);
          if (var12 == 0) {
            DefaultTextWidgetRenderer.field_s.renderRightAlignedText(590, param0 + 32132, 16777215, var5, 1, SavedLoginMethod.formatProgressCount((byte) 118, 1 + TextureDrawingPrimitive.field_b, 5));
            return;
          }
        }
        DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 71, -1, 40, StatusMessageDialogSupport.field_v, var5);
        var6Lifetime2 = 30;
        var7Lifetime2 = var3 + 130 + 2 * var4;
        var8Lifetime2 = IntrusiveNode.field_i[0].field_y;
        var9Lifetime2 = IntrusiveNode.field_i[0].field_t;
        var10Lifetime2 = 6;
        var11Lifetime2 = 9;
        LevelSimulation.drawTutorialEntries(var10Lifetime2, var8Lifetime2, var2, MenuSelectionCursor.field_j, var11Lifetime2, var13, 225, var6Lifetime2, QuickChatMenu.field_Sb, var7Lifetime2, 128, IntrusiveNode.field_i, var9Lifetime2);
        var11Lifetime2 += 3;
        var10Lifetime2 += 3;
        SoftwareRasterizer.drawVerticalLineAlpha(320, 134 + var3, -80 - (-4 - var3) + 320, 16777215, 100);
        var6Lifetime2 += 300;
        LevelSimulation.drawTutorialEntries(var10Lifetime2, var8Lifetime2, var2, MenuSelectionCursor.field_j, var11Lifetime2, var13, 225, var6Lifetime2, QuickChatMenu.field_Sb, var7Lifetime2, param0 + 32291, IntrusiveNode.field_i, var9Lifetime2);
        if (var12 == 0) {
          DefaultTextWidgetRenderer.field_s.renderRightAlignedText(590, param0 + 32132, 16777215, var5, 1, SavedLoginMethod.formatProgressCount((byte) 118, 1 + TextureDrawingPrimitive.field_b, 5));
          return;
        }
        DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 60, -1, 40, TextureOperator.field_w, var5);
        DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 84, -1, 410, RadialSelectorWidget.field_R, var5);
        var13.drawParagraph(ModalDialogHost.field_K, 40, var4 * 1 + (var3 + 130), 350, 225, 16777215, -1, 0, 0, var13.field_M + var13.field_z);
        NineSliceFrame.field_a.draw(60, 290);
        SoftwareRasterizer.drawVerticalLineAlpha(390, var3 + 130 + 4, 324 - (-var3 + 80), 16777215, 100);
        var13.drawParagraph(IncomingPlayerInputBatch.field_w, 410, 130 + (var3 + 1 * var4), 190, 225, 16777215, -1, 0, 0, var13.field_z + var13.field_M);
        var13.drawParagraph(ControlGuideIconResources.field_b, 410, var4 * 1 + var3 + 130, 190, 225, 16777215, -1, 2, 0, var13.field_z + var13.field_M);
        DefaultTextWidgetRenderer.field_s.renderRightAlignedText(590, param0 + 32132, 16777215, var5, 1, SavedLoginMethod.formatProgressCount((byte) 118, 1 + TextureDrawingPrimitive.field_b, 5));
    }

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        if (!param0) {
          return;
        }
        field_d = null;
        field_c = null;
    }

    final static void fillInBoundsEllipse(int param0, int param1, int param2, int param3, int param4, byte param5) {
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        var25 = Vertigo2.field_L ? 1 : 0;
        try {
          var6_int = 0;
          var7 = param2;
          var8 = param0 * param0;
          var9 = param2 * param2;
          var10 = var9 << 1;
          var11 = var8 << 1;
          var12 = param2 << 1;
          var13 = var10 + (1 - var12) * var8;
          var14 = var9 - var11 * (-1 + var12);
          var15 = var8 << 2;
          if (param5 > -122) {
            PlayerNameAndMenuSupport.fillInBoundsEllipse(-108, -22, 106, -75, 104, (byte) 87);
          }
          var16 = var9 << 2;
          var17 = var10 * ((var6_int << 1) + 3);
          var18 = (-3 + (var7 << 1)) * var11;
          var19 = (var6_int + 1) * var16;
          var20 = (var7 - 1) * var15;
          RasterSpanAndClientResources.fillRasterSpan(-115, param4 - param0, HighscoreSummaryRow.field_e[param3], param0 + param4, param1);
          while (var7 > 0) {
            if (var25 != 0) {
              return;
            }
            if (0 > var13) {
              while (var13 < 0) {
                var13 = var13 + var17;
                var14 = var14 + var19;
                var6_int++;
                var19 = var19 + var16;
                var17 = var17 + var16;
              }
            }
            if (var14 < 0) {
              var13 = var13 + var17;
              var14 = var14 + var19;
              var17 = var17 + var16;
              var6_int++;
              var19 = var19 + var16;
            }
            var13 = var13 - var20;
            var14 = var14 - var18;
            var7--;
            var18 = var18 - var15;
            var20 = var20 - var15;
            var21 = -var7 + param3;
            var22 = param3 + var7;
            var23 = param4 + var6_int;
            var24 = -var6_int + param4;
            RasterSpanAndClientResources.fillRasterSpan(-92, var24, HighscoreSummaryRow.field_e[var21], var23, param1);
            RasterSpanAndClientResources.fillRasterSpan(-117, var24, HighscoreSummaryRow.field_e[var22], var23, param1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var6), "rc.E(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static String normalizePlayerName(CharSequence param0, int param1) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        Object stackIn_3_0 = null;
        boolean stackIn_7_0 = false;
        int stackIn_12_0 = 0;
        boolean stackIn_14_0 = false;
        int stackIn_18_0 = 0;
        Object stackIn_22_0 = null;
        boolean stackIn_26_0 = false;
        int stackIn_36_0 = 0;
        String stackIn_42_0 = null;
        RuntimeException stackIn_45_0 = null;
        StringBuilder stackIn_45_1 = null;
        String stackIn_46_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_6_0;
        boolean stackOut_13_0;
        boolean stackOut_25_0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        StringBuilder var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int stackIn_12_0Lifetime1;
        boolean stackIn_14_0Lifetime1;
        boolean stackOut_13_0Lifetime1;
        var9 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 == null) {
            stackIn_3_0 = null;
            return (String) (stackIn_3_0);
          }
          var2_int = 0;
          var3 = param0.length();
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (var2_int < var3) {
              stackOut_6_0 = TextureDrawingPrimitive.isAccountNameSeparator(param0.charAt(var2_int), -96);
              stackIn_12_0 = stackOut_6_0 ? 1 : 0;
              stackIn_7_0 = stackOut_6_0;
              if (var9 != 0) {
                if (stackIn_12_0 < ~var2_int) {
                  stackOut_13_0 = TextureDrawingPrimitive.isAccountNameSeparator(param0.charAt(var3 - 1), -96);
                  stackIn_18_0 = stackOut_13_0 ? 1 : 0;
                  stackIn_14_0 = stackOut_13_0;
                  break scanLoop1;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (stackIn_7_0) {
                  var2_int++;
                  continue;
                }
              }
            }
            if (decompiledFrameRemainder0) {
              while (true) {
                stackIn_12_0Lifetime1 = ~var3;
                if (stackIn_12_0Lifetime1 >= ~var2_int) {
                  break;
                }
                stackOut_13_0Lifetime1 = TextureDrawingPrimitive.isAccountNameSeparator(param0.charAt(var3 - 1), -96);
                stackIn_18_0 = stackOut_13_0Lifetime1 ? 1 : 0;
                stackIn_14_0Lifetime1 = stackOut_13_0Lifetime1;
                if (var9 != 0) {
                  break scanLoop1;
                }
                if (!stackIn_14_0Lifetime1) {
                  break;
                }
                var3--;
              }
            }
            stackIn_18_0 = -var2_int + var3;
            break;
          }
          var4 = stackIn_18_0;
          if (var4 < 1) {
            return null;
          }
          if (var4 > 12) {
            stackIn_22_0 = null;
            return (String) (stackIn_22_0);
          }
          var5 = new StringBuilder(var4);
          var6 = var2_int;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var6 >= var3))) {
            var7 = param0.charAt(var6);
            stackOut_25_0 = FullscreenAndNameEntrySupport.isAllowedPlayerNameCharacter((byte) 64, (char) var7);
            stackIn_36_0 = stackOut_25_0 ? 1 : 0;
            stackIn_26_0 = stackOut_25_0;
            if (var9 == 0) {
              if (stackIn_26_0) {
                var8 = KeyboardAndQuickChatResources.normalizeAccountNameCharacter((char) var7, (byte) 94);
                if (var8 != 0) {
                  discarded$0 = var5.append((char) var8);
                } else {
                }
              }
              var6++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_36_0 = var5.length();
          }
          if (stackIn_36_0 == 0) {
            return null;
          }
          if (param1 != 320) {
            field_c = (int[]) null;
          }
          stackIn_42_0 = var5.toString();
          return stackIn_42_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_45_0 = var2;
          stackIn_45_1 = new StringBuilder().append("rc.D(");
          if (param0 == null) {
            stackIn_46_2 = "null";
          } else {
            stackIn_46_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_45_0), ((StringBuilder) (Object) stackIn_45_1).append(stackIn_46_2).append(',').append(param1).append(')').toString());
        }
    }

    final static PcmStreamMixer getSharedPcmMixer(int param0) {
        if (param0 < 106) {
          return (PcmStreamMixer) null;
        }
        return MouseWheelInput.field_g;
    }

    static {
    }
}
