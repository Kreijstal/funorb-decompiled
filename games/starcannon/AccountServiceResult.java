/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    static int field_h;
    int statusCode;
    static int field_i;
    static String field_c;
    static int field_b;
    String[] suggestions;
    String message;
    boolean success;
    boolean field_g;

    final static void showSessionMenu(byte param0, int param1, boolean param2) {
        int stackIn_30_0 = 0;
        int stackIn_33_0 = 0;
        String[] stackIn_40_0 = null;
        int stackIn_40_1 = 0;
        String stackIn_41_2 = null;
        String[] stackIn_46_0 = null;
        int stackIn_46_1 = 0;
        String stackIn_47_2 = null;
        String stackIn_88_0 = null;
        int stackIn_88_1 = 0;
        boolean stackIn_89_2 = false;
        int stackIn_113_0 = 0;
        int stackIn_114_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String[] var9 = null;
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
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
        try {
          StartupAndTriangleRenderingSupport.field_c = true;
          SecondaryNodeDeque.field_a = param1;
          if (param0 < 59) {
            field_b = 5;
          }
          if (0 == SecondaryNodeDeque.field_a) {
            var3_int = MeshVertexData.wrapBalancedText(LoadingTextAndDialogState.field_c, HighscoreAndBackdropResources.field_f, ImageProducerRasterBuffer.field_m, ReflectionReplyAndUiResources.field_h, -80);
            var4 = 3 + var3_int;
            RotarySelectorRenderer.field_a = new int[var4];
            DualLinkNode.field_h = new String[var4];
            for (var5 = 0; var4 > var5; var5++) {
              RotarySelectorRenderer.field_a[var5] = -1;
            }
            UsernameLoginCredentials.field_h = new int[2];
            for (var5 = 0; var5 < var3_int; var5++) {
              DualLinkNode.field_h[var5] = HighscoreAndBackdropResources.field_f[var5];
            }
            DualLinkNode.field_h[var4 - 3] = "";
            DualLinkNode.field_h[-2 + var4] = TextHotspotBounds.field_j;
            RotarySelectorRenderer.field_a[-2 + var4] = 0;
            UsernameLoginCredentials.field_h[0] = 4;
            DualLinkNode.field_h[-1 + var4] = ByteArrayPoolSupport.field_e;
            RotarySelectorRenderer.field_a[var4 - 1] = 1;
            UsernameLoginCredentials.field_h[1] = 5;
          } else if (1 == SecondaryNodeDeque.field_a) {
            var3_int = MeshVertexData.wrapBalancedText(LoadingTextAndDialogState.field_c, HighscoreAndBackdropResources.field_f, ImageProducerRasterBuffer.field_m, ReflectionReplyAndUiResources.field_h, -128);
            var4 = var3_int + 2;
            DualLinkNode.field_h = new String[var4];
            RotarySelectorRenderer.field_a = new int[var4];
            for (var5 = 0; var5 < var4; var5++) {
              RotarySelectorRenderer.field_a[var5] = -1;
            }
            UsernameLoginCredentials.field_h = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              DualLinkNode.field_h[var5] = HighscoreAndBackdropResources.field_f[var5];
            }
            DualLinkNode.field_h[-2 + var4] = "";
            DualLinkNode.field_h[var4 - 1] = ByteArrayPoolSupport.field_e;
            RotarySelectorRenderer.field_a[var4 - 1] = 0;
            UsernameLoginCredentials.field_h[0] = 5;
          } else if (SecondaryNodeDeque.field_a != 2) {
            if (SecondaryNodeDeque.field_a == 3) {
              if (!LogoMeshAndSoftwareDrawing.field_e.privilegedTasksEnabled) {
                var3_int = MeshVertexData.wrapBalancedText(LoadingTextAndDialogState.field_c, HighscoreAndBackdropResources.field_f, GameTitleAndFullscreenText.field_h, ReflectionReplyAndUiResources.field_h, -110);
              } else {
                var3_int = MeshVertexData.wrapBalancedText(LoadingTextAndDialogState.field_c, HighscoreAndBackdropResources.field_f, StandardContentDialog.field_fb, ReflectionReplyAndUiResources.field_h, -101);
              }
              var4 = 2 + var3_int;
              DualLinkNode.field_h = new String[var4];
              RotarySelectorRenderer.field_a = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                RotarySelectorRenderer.field_a[var5] = -1;
              }
              UsernameLoginCredentials.field_h = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                DualLinkNode.field_h[var5] = HighscoreAndBackdropResources.field_f[var5];
              }
              DualLinkNode.field_h[var4 - 2] = "";
              DualLinkNode.field_h[-1 + var4] = ByteArrayPoolSupport.field_e;
              RotarySelectorRenderer.field_a[-1 + var4] = 0;
              UsernameLoginCredentials.field_h[0] = 5;
            } else if (SecondaryNodeDeque.field_a == 4) {
              var3_int = MeshVertexData.wrapBalancedText(LoadingTextAndDialogState.field_c, HighscoreAndBackdropResources.field_f, NameSuggestionsPanel.field_D, ReflectionReplyAndUiResources.field_h, -62);
              var4 = 2 + var3_int;
              RotarySelectorRenderer.field_a = new int[var4];
              DualLinkNode.field_h = new String[var4];
              for (var5 = 0; var4 > var5; var5++) {
                RotarySelectorRenderer.field_a[var5] = -1;
              }
              UsernameLoginCredentials.field_h = new int[1];
              for (var5 = 0; var3_int > var5; var5++) {
                DualLinkNode.field_h[var5] = HighscoreAndBackdropResources.field_f[var5];
              }
              DualLinkNode.field_h[-2 + var4] = "";
              DualLinkNode.field_h[var4 - 1] = ByteArrayPoolSupport.field_e;
              RotarySelectorRenderer.field_a[var4 - 1] = 0;
              UsernameLoginCredentials.field_h[0] = 5;
            } else {
              if (SecondaryNodeDeque.field_a != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = MeshVertexData.wrapBalancedText(LoadingTextAndDialogState.field_c, HighscoreAndBackdropResources.field_f, ByteArrayPoolSupport.field_a, ReflectionReplyAndUiResources.field_h, -105);
              var4 = var3_int + 3;
              DualLinkNode.field_h = new String[var4];
              RotarySelectorRenderer.field_a = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                RotarySelectorRenderer.field_a[var5] = -1;
              }
              UsernameLoginCredentials.field_h = new int[2];
              for (var5 = 0; var3_int > var5; var5++) {
                DualLinkNode.field_h[var5] = HighscoreAndBackdropResources.field_f[var5];
              }
              DualLinkNode.field_h[-3 + var4] = "";
              DualLinkNode.field_h[var4 - 2] = PowerupType.field_c;
              RotarySelectorRenderer.field_a[-2 + var4] = 0;
              UsernameLoginCredentials.field_h[0] = 3;
              DualLinkNode.field_h[var4 - 1] = ByteArrayPoolSupport.field_e;
              RotarySelectorRenderer.field_a[-1 + var4] = 1;
              UsernameLoginCredentials.field_h[1] = 5;
            }
          } else {
            var3_int = MeshVertexData.wrapBalancedText(LoadingTextAndDialogState.field_c, HighscoreAndBackdropResources.field_f, ChatRecordAndNameSuggestionText.substituteIndexedPlaceholders(ProgressMessageDialog.field_gb, 110, new String[]{"<br><%0><br>"}), ReflectionReplyAndUiResources.field_h, -82);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(HighscoreAndBackdropResources.field_f[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            RichTextLayout.field_n = new String[var4];
            ArrayBlockSupport.copyObjectRange(HighscoreAndBackdropResources.field_f, 0, RichTextLayout.field_n, 0, var4);
            ChatRecordAndNameSuggestionText.field_c = new String[-1 + var3_int - var4];
            ArrayBlockSupport.copyObjectRange(HighscoreAndBackdropResources.field_f, 1 + var4, ChatRecordAndNameSuggestionText.field_c, 0, -1 + (-var4 + var3_int));
            var3_int = MeshVertexData.wrapBalancedText(LoadingTextAndDialogState.field_c, HighscoreAndBackdropResources.field_f, ChatRecordAndNameSuggestionText.substituteIndexedPlaceholders(FullscreenCountdownAndTooltipState.field_j, 125, new String[]{"<br><%0><br>"}), ReflectionReplyAndUiResources.field_h, -64);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(HighscoreAndBackdropResources.field_f[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (-1 == var4) {
              throw new IllegalStateException();
            }
            ArchiveFactoryAndPlayerNameState.field_b = new String[var4];
            ArrayBlockSupport.copyObjectRange(HighscoreAndBackdropResources.field_f, 0, ArchiveFactoryAndPlayerNameState.field_b, 0, var4);
            BaseMenuWidgetStyle.field_q = new String[var3_int - var4 - 1];
            ArrayBlockSupport.copyObjectRange(HighscoreAndBackdropResources.field_f, 1 + var4, BaseMenuWidgetStyle.field_q, 0, var3_int + (-var4 - 1));
            if (RichTextLayout.field_n.length < ArchiveFactoryAndPlayerNameState.field_b.length) {
              stackIn_30_0 = ArchiveFactoryAndPlayerNameState.field_b.length;
            } else {
              stackIn_30_0 = RichTextLayout.field_n.length;
            }
            var5 = stackIn_30_0;
            if (ChatRecordAndNameSuggestionText.field_c.length >= BaseMenuWidgetStyle.field_q.length) {
              stackIn_33_0 = ChatRecordAndNameSuggestionText.field_c.length;
            } else {
              stackIn_33_0 = BaseMenuWidgetStyle.field_q.length;
            }
            var6 = stackIn_33_0;
            var7 = var6 + (var5 + 7);
            DualLinkNode.field_h = new String[var7];
            RotarySelectorRenderer.field_a = new int[var7];
            for (var8 = 0; var8 < var7; var8++) {
              RotarySelectorRenderer.field_a[var8] = -1;
            }
            DualLinkNode.field_h[0] = ChatRecordAndNameSuggestionText.field_f;
            DualLinkNode.field_h[1] = PowerOrbAndMembershipResources.field_g;
            UsernameLoginCredentials.field_h = new int[2];
            RotarySelectorRenderer.field_a[1] = 0;
            DualLinkNode.field_h[4] = FullscreenNoticeResources.field_s;
            UsernameLoginCredentials.field_h[0] = 5;
            DualLinkNode.field_h[5] = "";
            DualLinkNode.field_h[2] = FullscreenAndMenuSpriteState.field_e;
            DualLinkNode.field_h[3] = PendingAchievementStatusRequest.field_m;
            UsernameLoginCredentials.field_h[1] = 2;
            RotarySelectorRenderer.field_a[3] = 1;
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_40_0 = DualLinkNode.field_h;
              stackIn_40_1 = var8Lifetime2 + 6;
              if (var8Lifetime2 + ArchiveFactoryAndPlayerNameState.field_b.length - var5 < 0) {
                stackIn_41_2 = "";
              } else {
                stackIn_41_2 = ArchiveFactoryAndPlayerNameState.field_b[-var5 + (var8Lifetime2 + ArchiveFactoryAndPlayerNameState.field_b.length)];
              }
              stackIn_40_0[stackIn_40_1] = stackIn_41_2;
            }
            DualLinkNode.field_h[var5 + 6] = null;
            RotarySelectorRenderer.field_a[var5 + 6] = -2;
            for (var8Lifetime3 = 0; var6 > var8Lifetime3; var8Lifetime3++) {
              stackIn_46_0 = DualLinkNode.field_h;
              stackIn_46_1 = 7 + var5 + var8Lifetime3;
              if (var8Lifetime3 >= BaseMenuWidgetStyle.field_q.length) {
                stackIn_47_2 = "";
              } else {
                stackIn_47_2 = BaseMenuWidgetStyle.field_q[var8Lifetime3];
              }
              stackIn_46_0[stackIn_46_1] = stackIn_47_2;
            }
            DropTargetWidgetContainer.field_x = ClientClockAndFramePresentation.correctedCurrentTimeMillis(124);
          }
          SoundCache.field_c.field_b = UsernameLoginCredentials.field_h.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; DualLinkNode.field_h.length > var4Lifetime1; var4Lifetime1++) {
            stackIn_88_0 = DualLinkNode.field_h[var4Lifetime1];
            stackIn_88_1 = 26;
            stackIn_89_2 = !(RotarySelectorRenderer.field_a[var4Lifetime1] < 0);
            var5Lifetime1 = ChatRecordAndNameSuggestionText.measureSelectedFontTextWidthWithIntGuard(stackIn_88_0, stackIn_88_1, stackIn_89_2);
            if (var5Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (SecondaryNodeDeque.field_a == 2) {
            var9 = RichTextLayout.field_n;
            for (var5Lifetime2 = 0; var9.length > var5Lifetime2; var5Lifetime2++) {
              var11 = var9[var5Lifetime2];
              var7Lifetime1 = ChatRecordAndNameSuggestionText.measureSelectedFontTextWidthWithIntGuard(var11, 26, false);
              if (var7Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var10 = ChatRecordAndNameSuggestionText.field_c;
            for (var5Lifetime2Lifetime1 = 0; var10.length > var5Lifetime2Lifetime1; var5Lifetime2Lifetime1++) {
              var12 = var10[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = ChatRecordAndNameSuggestionText.measureSelectedFontTextWidthWithIntGuard(var12, 26, false);
              if (var3_intLifetime1 < var7Lifetime1Lifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          MeshMaterial.field_d = CharacterEncodingAndFrameState.field_b + var3_intLifetime1 - (var3_intLifetime1 >> 1);
          DiskCacheWorker.field_b = SoundCache.field_c.field_b * (ByteArrayPoolSupport.field_h + ResizableModalDialog.field_S << 1);
          WeaponInstructionsAndLoginMethod.field_g = -(var3_intLifetime1 >> 1) + CharacterEncodingAndFrameState.field_b;
          for (var4Lifetime2 = 0; var4Lifetime2 < DualLinkNode.field_h.length; var4Lifetime2++) {
            stackIn_113_0 = DiskCacheWorker.field_b;
            if (RotarySelectorRenderer.field_a[var4Lifetime2] >= 0) {
              stackIn_114_1 = PasswordErrorAndFrameResources.field_c;
            } else {
              stackIn_114_1 = WidgetThemeAndAccountAlphabet.field_e;
            }
            DiskCacheWorker.field_b = stackIn_113_0 + stackIn_114_1;
          }
          AccountNameAvailabilityValidator.field_m = GameApplet.field_c - (DiskCacheWorker.field_b >> 1);
          RankedRowsAndReconnectState.field_e = new int[DualLinkNode.field_h.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = AccountNameAvailabilityValidator.field_m;
          while (DualLinkNode.field_h.length > var4Lifetime3) {
            var6Lifetime1 = RotarySelectorRenderer.field_a[var4Lifetime3];
            if (0 <= var6Lifetime1) {
              var7Lifetime2 = ChatRecordAndNameSuggestionText.measureSelectedFontTextWidthWithIntGuard(DualLinkNode.field_h[var4Lifetime3], 26, true);
              var8Lifetime1 = -(var7Lifetime2 >> 1) + CharacterEncodingAndFrameState.field_b;
              var5Lifetime3 = var5Lifetime3 + ByteArrayPoolSupport.field_h;
              RankedRowsAndReconnectState.field_e[var4Lifetime3] = new int[4];
              RankedRowsAndReconnectState.field_e[var4Lifetime3][0] = var8Lifetime1 - ReflectionReplyAndUiResources.field_i;
              RankedRowsAndReconnectState.field_e[var4Lifetime3][1] = var5Lifetime3;
              RankedRowsAndReconnectState.field_e[var4Lifetime3][2] = var7Lifetime2 + (ReflectionReplyAndUiResources.field_i << 1);
              RankedRowsAndReconnectState.field_e[var4Lifetime3][3] = (ResizableModalDialog.field_S << 1) + PasswordErrorAndFrameResources.field_c;
              var5Lifetime3 = var5Lifetime3 + (PasswordErrorAndFrameResources.field_c + (ByteArrayPoolSupport.field_h + (ResizableModalDialog.field_S << 1)));
            } else {
              var5Lifetime3 = var5Lifetime3 + WidgetThemeAndAccountAlphabet.field_e;
            }
            var4Lifetime3++;
          }
          if (SecondaryNodeDeque.field_a != 2) {
            SoundCache.field_c.initializeSelection(false, param2, 0, SoundCache.findMenuActionAt(PowerupGuideAndOverlaySupport.field_c, AgeAndAchievementMenuResources.field_d, 95));
          } else {
            SoundCache.field_c.initializeSelection(false, param2, -1, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3), "ig.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static LoginIdentifier buildAccountValidationIdentifier(int param0) {
        String var1 = QuickChatPhraseDefinition.getCurrentLoginIdentifier(param0 ^ -1006262947);
        if (param0 != -1006263007) {
          field_h = -54;
        }
        if (var1 != null &&
          0 <= var1.indexOf('@')) {
          var1 = "";
        }
        return new LoginIdentifier(QuickChatPhraseDefinition.getCurrentLoginIdentifier(119), AchievementUnlockNotice.shouldValidateCurrentLoginIdentifier(-15200));
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          AccountServiceResult.clearStaticReferences(-126);
        }
        field_c = null;
    }

    final static java.net.URL rewriteAppletUrlContext(String param0, int param1, String param2, java.net.URL param3, int param4) {
        try {
          StringBuilder discarded$0 = null;
          StringBuilder discarded$1 = null;
          StringBuilder discarded$2 = null;
          StringBuilder discarded$3 = null;
          StringBuilder discarded$4 = null;
          StringBuilder discarded$5 = null;
          StringBuilder discarded$6 = null;
          StringBuilder discarded$7 = null;
          StringBuilder discarded$8 = null;
          java.net.URL stackIn_39_0 = null;
          java.net.URL stackIn_41_0 = null;
          RuntimeException stackIn_44_0 = null;
          StringBuilder stackIn_44_1 = null;
          String stackIn_45_2 = null;
          StringBuilder stackIn_47_1 = null;
          String stackIn_48_2 = null;
          StringBuilder stackIn_50_1 = null;
          String stackIn_51_2 = null;
          Throwable decompiledCaughtException = null;
          String var5 = null;
          RuntimeException var5_ref = null;
          int var6 = 0;
          int var7_int = 0;
          StringBuilder var7 = null;
          Exception var8 = null;
          try {
            var5 = param3.getFile();
            var6 = 0;
            while (true) {
              if (var5.regionMatches(var6, "/l=", 0, 3)) {
                var7_int = var5.indexOf('/', var6 + 1);
                if (var7_int >= 0) {
                  if (param1 >= 0) {
                    var5 = var5.substring(0, var6) + var5.substring(var7_int);
                    continue;
                  }
                  var6 = var7_int;
                  continue;
                }
              }
              boolean decompiledFrameRemainder0 = true;
              if (var5.regionMatches(var6, "/a=", 0, 3)) {
                var7_int = var5.indexOf('/', var6 + 1);
                decompiledFrameRemainder0 = !(0 <= var7_int);
              }
              if (decompiledFrameRemainder0) {
                if (var5.regionMatches(var6, "/p=", 0, 3)) {
                  var7_int = var5.indexOf('/', 1 + var6);
                  if ((var7_int >= 0) &&
                    (decompiledFrameRemainder0 = (param0 != null))) {
                    var5 = var5.substring(0, var6) + var5.substring(var7_int);
                    continue;
                  }
                }
                if (decompiledFrameRemainder0) {
                  if (var5.regionMatches(var6, "/s=", 0, 3) ||
                    var5.regionMatches(var6, "/c=", 0, 3)) {
                    var7_int = var5.indexOf('/', var6 + 1);
                    if (var7_int >= 0) {
                      if (param2 != null) {
                        var5 = var5.substring(0, var6) + var5.substring(var7_int);
                        continue;
                      }
                      var6 = var7_int;
                      continue;
                    }
                  }
                  var7 = new StringBuilder(var6);
                  discarded$0 = var7.append(var5.substring(0, var6));
                  if (param1 > 0) {
                    discarded$1 = var7.append("/l=");
                    discarded$2 = var7.append(Integer.toString(param1));
                  }
                  if (param0 != null &&
                    0 < param0.length()) {
                    discarded$3 = var7.append("/p=");
                    discarded$4 = var7.append(param0);
                  }
                  if (param2 != null &&
                    param2.length() > 0) {
                    discarded$5 = var7.append("/s=");
                    discarded$6 = var7.append(param2);
                  }
                  if (var5.length() > var6) {
                    discarded$7 = var7.append(var5.substring(var6, var5.length()));
                  } else {
                    discarded$8 = var7.append('/');
                  }
                  if (param4 != 1) {
                    field_h = -40;
                  }
                  try {
                    stackIn_39_0 = new java.net.URL(param3, var7.toString());
                    return stackIn_39_0;
                  } catch (java.lang.Exception decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var8 = (Exception) (Object) decompiledCaughtException;
                    var8.printStackTrace();
                    stackIn_41_0 = (java.net.URL) (param3);
                    return stackIn_41_0;
                  }
                }
              }
              var6 = var7_int;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_44_0 = var5_ref;
            stackIn_44_1 = new StringBuilder().append("ig.C(");
            if (param0 == null) {
              stackIn_45_2 = "null";
            } else {
              stackIn_45_2 = "{...}";
            }
            stackIn_47_1 = ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_48_2 = "null";
            } else {
              stackIn_48_2 = "{...}";
            }
            stackIn_50_1 = ((StringBuilder) (Object) stackIn_47_1).append(stackIn_48_2).append(',');
            if (param3 == null) {
              stackIn_51_2 = "null";
            } else {
              stackIn_51_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_50_1).append(stackIn_51_2).append(',').append(param4).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    static {
        field_c = "Attacking fleet destroyed<br><br>Level 2<br>Engage the Paragulan fleet<br>defending the Proxima system";
    }
}
