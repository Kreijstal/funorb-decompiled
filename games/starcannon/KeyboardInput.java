/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardInput implements java.awt.event.KeyListener, java.awt.event.FocusListener {
    static int field_e;
    static PowerupType field_f;
    static String field_b;
    static int field_a;
    static String field_d;
    static Sprite field_c;

    public final void keyTyped(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        try {
          if (null != LeaderboardFilterAndInputState.field_c) {
            var2_int = param0.getKeyChar();
            if (var2_int != 0 &&
              65535 != var2_int &&
              Windows1252AndPowerupState.isSupportedCp1252KeyCharacter((char) var2_int, 0)) {
              var3 = 127 & AccountFeedbackMessages.field_b + 1;
              if (BrowserCookieAndGameResources.field_b != var3) {
                AgeAndAchievementMenuResources.field_e[AccountFeedbackMessages.field_b] = -1;
                ArchiveRequest.field_s[AccountFeedbackMessages.field_b] = (char)var2_int;
                AccountFeedbackMessages.field_b = var3;
              }
            }
          }
          param0.consume();
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "bg.keyTyped(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 123 % ((-4 - param0) / 33);
        field_f = null;
        field_c = null;
        field_d = null;
        field_b = null;
    }

    public final synchronized void keyReleased(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != LeaderboardFilterAndInputState.field_c) {
            AlphaWidgetContainer.field_D = 0;
            var2_int = param0.getKeyCode();
            if (0 <= var2_int &&
              StartupAssetLoadingSequence.field_j.length > var2_int) {
              var2_int = StartupAssetLoadingSequence.field_j[var2_int] & -129;
            } else {
              var2_int = -1;
            }
            if (QuickChatHelpAndProjection.field_c >= 0 &&
              var2_int >= 0) {
              RichTextWidget.field_A[QuickChatHelpAndProjection.field_c] = ~var2_int;
              QuickChatHelpAndProjection.field_c = 127 & QuickChatHelpAndProjection.field_c + 1;
              if (SignupAndLowGraphicsResources.field_a == QuickChatHelpAndProjection.field_c) {
                QuickChatHelpAndProjection.field_c = -1;
              }
            }
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("bg.keyReleased(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public final synchronized void keyPressed(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var3Lifetime1;
        try {
          if (LeaderboardFilterAndInputState.field_c != null) {
            AlphaWidgetContainer.field_D = 0;
            var2_int = param0.getKeyCode();
            if (var2_int >= 0 &&
              var2_int < StartupAssetLoadingSequence.field_j.length) {
              var2_int = StartupAssetLoadingSequence.field_j[var2_int];
              if (0 != (var2_int & 128)) {
                var2_int = -1;
              }
            } else {
              var2_int = -1;
            }
            if (QuickChatHelpAndProjection.field_c >= 0 &&
              var2_int >= 0) {
              RichTextWidget.field_A[QuickChatHelpAndProjection.field_c] = var2_int;
              QuickChatHelpAndProjection.field_c = 1 + QuickChatHelpAndProjection.field_c & 127;
              if (QuickChatHelpAndProjection.field_c == SignupAndLowGraphicsResources.field_a) {
                QuickChatHelpAndProjection.field_c = -1;
              }
            }
            if (var2_int >= 0) {
              var3 = 127 & AccountFeedbackMessages.field_b + 1;
              if (BrowserCookieAndGameResources.field_b != var3) {
                AgeAndAchievementMenuResources.field_e[AccountFeedbackMessages.field_b] = var2_int;
                ArchiveRequest.field_s[AccountFeedbackMessages.field_b] = (char)0;
                AccountFeedbackMessages.field_b = var3;
              }
            }
            var3Lifetime1 = param0.getModifiers();
            if ((var3Lifetime1 & 10) != 0) {
              param0.consume();
              return;
            }
            if (85 == var2_int) {
              param0.consume();
              return;
            }
            if (var2_int == 10) {
              param0.consume();
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("bg.keyPressed(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        try {
          if (null != LeaderboardFilterAndInputState.field_c) {
            QuickChatHelpAndProjection.field_c = -1;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "bg.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void drawMenuChoices(int param0) {
        int var3 = 0;
        int stackIn_20_0 = 0;
        String stackIn_25_0 = null;
        int stackIn_29_0 = 0;
        String stackIn_35_0 = null;
        String stackIn_40_0 = null;
        int stackIn_40_1 = 0;
        boolean stackIn_41_2 = false;
        HighscoreAndBackdropResources stackIn_45_0 = null;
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
        HighscoreAndBackdropResources var9 = null;
        int var10 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = StarCannon.field_A;
        try {
          if (param0 != 1000) {
            return;
          }
          var1_int = AccountNameAvailabilityValidator.field_m;
          var2 = 0;
          if (SecondaryNodeDeque.field_a == 2) {
            var3_long = ClientClockAndFramePresentation.correctedCurrentTimeMillis(57) - DropTargetWidgetContainer.field_x;
            var2 = (int)((-var3_long + 10999L) / 1000L);
            if (var2 < 0) {
              var2 = 0;
            }
          }
          for (var3 = 0; DualLinkNode.field_h.length > var3; var3++) {
            var4 = RotarySelectorRenderer.field_a[var3];
            if (var4 >= 0) {
              if (SoundCache.field_c.field_k == var4) {
                var5 = AccountServiceResult.field_b;
              } else {
                var5 = ClientExceptionSupport.field_a;
              }
            } else {
              var5 = BufferedSocket.field_m;
            }
            var6 = DualLinkNode.field_h[var3];
            if (SecondaryNodeDeque.field_a == 2 &&
              1 == var2) {
              if (RichTextLayout.field_n.length >= ArchiveFactoryAndPlayerNameState.field_b.length) {
                stackIn_20_0 = RichTextLayout.field_n.length;
              } else {
                stackIn_20_0 = ArchiveFactoryAndPlayerNameState.field_b.length;
              }
              var7 = stackIn_20_0;
              if (var3 >= 6 &&
                6 + var7 > var3) {
                if (-var7 + RichTextLayout.field_n.length + (-6 + var3) >= 0) {
                  stackIn_25_0 = RichTextLayout.field_n[-var7 + var3 + (-6 + RichTextLayout.field_n.length)];
                } else {
                  stackIn_25_0 = "";
                }
                var6 = stackIn_25_0;
              }
              if (ChatRecordAndNameSuggestionText.field_c.length >= BaseMenuWidgetStyle.field_q.length) {
                stackIn_29_0 = ChatRecordAndNameSuggestionText.field_c.length;
              } else {
                stackIn_29_0 = BaseMenuWidgetStyle.field_q.length;
              }
              var8 = stackIn_29_0;
              if (var3 >= 7 + var7 &&
                var3 < 7 + (var7 + var8)) {
                if (-var7 + (-7 + var3) >= ChatRecordAndNameSuggestionText.field_c.length) {
                  stackIn_35_0 = "";
                } else {
                  stackIn_35_0 = ChatRecordAndNameSuggestionText.field_c[-7 + (var3 - var7)];
                }
                var6 = stackIn_35_0;
              }
            }
            if (var4 == -2) {
              var6 = Integer.toString(var2);
            }
            stackIn_40_0 = var6;
            stackIn_40_1 = 26;
            stackIn_41_2 = !(var4 < 0);
            var7Lifetime1 = ChatRecordAndNameSuggestionText.measureSelectedFontTextWidthWithIntGuard(stackIn_40_0, stackIn_40_1, stackIn_41_2);
            var8Lifetime1 = -(var7Lifetime1 >> 1) + CharacterEncodingAndFrameState.field_b;
            if (var4 >= 0) {
              if (var4 == SoundCache.field_c.field_k) {
                stackIn_45_0 = AlphaWidgetContainer.field_y;
              } else {
                stackIn_45_0 = LoginAccountCreationResources.field_d;
              }
              var9 = stackIn_45_0;
              var1_int = var1_int + ByteArrayPoolSupport.field_h;
              if (var9 != null) {
                var9.drawFrame(-ReflectionReplyAndUiResources.field_i + var8Lifetime1, (ReflectionReplyAndUiResources.field_i << 1) + var7Lifetime1, param0 ^ -947, var1_int, PasswordErrorAndFrameResources.field_c + (ResizableModalDialog.field_S << 1));
              }
              var1_int = var1_int + ResizableModalDialog.field_S;
            }
            if (var4 >= 0) {
              NodeHashTableWithCursor.field_h.drawString(var6, var8Lifetime1, var1_int + LoginPanel.field_D, var5, -1);
              var1_int = var1_int + (PasswordErrorAndFrameResources.field_c + (ResizableModalDialog.field_S + ByteArrayPoolSupport.field_h));
            } else {
              ReflectionReplyAndUiResources.field_h.drawString(var6, var8Lifetime1, SingleChildWidgetContainer.field_v + var1_int, var5, -1);
              var1_int = var1_int + WidgetThemeAndAccountAlphabet.field_e;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "bg.A(" + param0 + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    static {
        field_f = new PowerupType(10, 2, 2, 0);
        field_b = "Quit to website";
        field_d = "Unfortunately you are not eligible to create an account.";
    }
}
