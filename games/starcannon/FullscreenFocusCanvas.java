/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    static Sprite[] field_e;
    static PlayfieldEffect[] field_c;
    static String field_a;
    java.awt.Frame fullscreenFrame;
    volatile boolean focusLost;
    static int field_g;
    static int field_d;

    final static void configureAccountOverlayDisplay(Sprite[] param0, int param1, int param2, Sprite[] param3, int param4, int param5, int param6, int param7, boolean param8, int param9, int param10, BitmapFont param11, int param12, int param13, BitmapFont param14) {
        try {
          int var15_int = -85 / ((param5 + 30) / 62);
          Sprite[] var16 = (Sprite[]) null;
          UsernameAndConfirmationResources.configureInterfaceThemeFromFrameSprites(0, param2, 0, 31944, ClientExceptionSupport.field_a, param12, 480, param7, BufferedSocket.field_m, param1, AccountServiceResult.field_b, param14, param6, param0, param9, param13, (Sprite[]) null, param3, param11, param10, param4);
          RichTextLayout.configureFullscreenAndInput(param8, 480);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "qc.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + (param11 != null ? "{...}" : "null") + ',' + param12 + ',' + param13 + ',' + (param14 != null ? "{...}" : "null") + ')');
        }
    }

    final static void appendUniqueChatMessage(ChatRecordAndNameSuggestionText param0, byte param1) {
        int var2_int = 0;
        ChatRecordAndNameSuggestionText var3 = null;
        int var4 = 0;
        ChatRecordAndNameSuggestionText var5 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = StarCannon.field_A;
        try {
          if (param0.field_h == null) {
            return;
          }
          if (param0.field_i != 0 ||
            param0.field_b != 0) {
            for (var2_int = 0; EmailValidationAndDialogState.field_b > var2_int; var2_int++) {
              var3 = ProgressDialog.field_bb[var2_int];
              if (var3.field_q == 2 &&
                var3.field_i == param0.field_i &&
                param0.field_b == var3.field_b) {
                return;
              }
            }
          }
          if (param1 >= -36) {
            var5 = (ChatRecordAndNameSuggestionText) null;
            FullscreenFocusCanvas.appendUniqueChatMessage((ChatRecordAndNameSuggestionText) null, (byte) -81);
          }
          if (null == param0.field_a) {
          }
          ImageProducerRasterBuffer.appendChatHistory((byte) 92, param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_21_0 = var2;
          stackIn_21_1 = new StringBuilder().append("qc.C(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.focusLost = true;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "qc.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void exitFullscreen(PlatformTaskDispatcher param0, byte param1) {
        try {
          int var3_int = -27 / ((param1 - 68) / 49);
          RotarySelectorRenderer.exitFullscreenFrame(this.fullscreenFrame, (byte) -47, param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "qc.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void attachKeyboardListeners(java.awt.Component param0, byte param1) {
        try {
          int var2_int = -16 / ((-9 - param1) / 60);
          param0.setFocusTraversalKeysEnabled(false);
          param0.addKeyListener(LeaderboardFilterAndInputState.field_c);
          param0.addFocusListener(LeaderboardFilterAndInputState.field_c);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "qc.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    FullscreenFocusCanvas() {
    }

    public final void update(java.awt.Graphics param0) {
    }

    final static void showDisplayNameChangePanel(boolean param0) {
        if (null != StripedProgressWidget.field_G) {
          StripedProgressWidget.field_G.closeDialog(-110);
        }
        if (param0) {
          return;
        }
        MenuSelectionInput.field_l = new DisplayNameSelectionPanel();
        CachedArchiveSource.field_h.replaceContent(20317, MenuSelectionInput.field_l);
    }

    public final void paint(java.awt.Graphics param0) {
    }

    final static int pollGameLoginRequest(String param0, boolean param1, int param2, boolean param3, int param4, String param5) {
        try {
          int stackIn_4_0 = 0;
          int stackIn_30_0 = 0;
          boolean stackIn_43_0 = false;
          boolean stackIn_46_0 = false;
          int stackIn_73_0 = 0;
          int stackIn_82_0 = 0;
          int stackIn_84_0 = 0;
          int stackIn_92_0 = 0;
          int stackIn_95_0 = 0;
          RuntimeException stackIn_98_0 = null;
          StringBuilder stackIn_98_1 = null;
          String stackIn_99_2 = null;
          StringBuilder stackIn_101_1 = null;
          String stackIn_102_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          String var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          BitmapFont var9 = null;
          String var10 = null;
          CharSequence var11 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          try {
            if (StartupAndTriangleRenderingSupport.field_b == null &&
              !SecondaryNodeQueueWithCursor.pollAccountSocketConnection((byte) -68, param3)) {
              stackIn_4_0 = -1;
              return stackIn_4_0;
            }
            if (BossMusicAndConnectionState.field_c == Windows1252AndPowerupState.field_b) {
              if (!param3) {
                SecondaryNodeQueueWithCursor.field_h = DelayedPacketAndLoginHelpers.createLoginCredentialsFromText(false, (byte) -49, param5, param0);
              } else {
                var10 = (String) null;
                SecondaryNodeQueueWithCursor.field_h = ArchiveRequest.createLoginCredentials(param0, -66, BoundedRandomAccessFile.field_a, (String) null, false);
              }
              PlayfieldEffect.field_b.position = 0;
              PlayfieldEffect.field_b.writeByte(14, -51);
              PlayfieldEffect.field_b.writeByte(SecondaryNodeQueueWithCursor.field_h.getCredentialType((byte) 1).field_j, -92);
              WhirlpoolHasher.flushPendingGamePackets(-1, (byte) 95);
              BossMusicAndConnectionState.field_c = GameTitleAndFullscreenText.field_d;
            }
            if (param4 != -1) {
              var9 = (BitmapFont) null;
              FullscreenFocusCanvas.configureAccountOverlayDisplay((Sprite[]) null, -12, 123, (Sprite[]) null, 4, 6, -76, 11, true, -78, -110, (BitmapFont) null, 9, 62, (BitmapFont) null);
            }
            if (GameTitleAndFullscreenText.field_d == BossMusicAndConnectionState.field_c &&
              NetworkGameClient.pollIncomingPacketBytes(127, 1)) {
              var6_int = RichTextLayout.field_p.readUnsignedByte(7909);
              RichTextLayout.field_p.position = 0;
              if (var6_int == 0) {
                BossMusicAndConnectionState.field_c = UsernameLoginCredentials.field_f;
              } else {
                SocketArchiveNetworkClient.field_t = var6_int;
                BossMusicAndConnectionState.field_c = ImageProducerRasterBuffer.field_i;
                SpriteBackedWidgetStyle.field_g = -1;
              }
            }
            if (BossMusicAndConnectionState.field_c == UsernameLoginCredentials.field_f &&
              NetworkGameClient.pollIncomingPacketBytes(127, 8)) {
              WeightedCacheEntry.field_o = RichTextLayout.field_p.readLong((byte) 5);
              RichTextLayout.field_p.position = 0;
              RichTextLayout.writeLoginPacket(param3, SecondaryNodeQueueWithCursor.field_h, 0, param2, param1);
              BossMusicAndConnectionState.field_c = DebouncedFieldValidator.field_a;
            }
            boolean decompiledFrameRemainder0 = true;
            if (DebouncedFieldValidator.field_a == BossMusicAndConnectionState.field_c &&
              NetworkGameClient.pollIncomingPacketBytes(123, 1)) {
              var6_intLifetime1 = RichTextLayout.field_p.readUnsignedByte(7909);
              RegistrationAndArchiveErrorText.field_c = null;
              SocketArchiveNetworkClient.field_t = var6_intLifetime1;
              RichTextLayout.field_p.position = 0;
              if (var6_intLifetime1 != 0 &&
                1 != var6_intLifetime1) {
                if (8 != var6_intLifetime1) {
                  BossMusicAndConnectionState.field_c = ImageProducerRasterBuffer.field_i;
                  SpriteBackedWidgetStyle.field_g = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
                  BenefitsScreenResources.field_f = false;
                  stackIn_30_0 = var6_intLifetime1;
                  return stackIn_30_0;
                }
              }
              if (decompiledFrameRemainder0) {
                BossMusicAndConnectionState.field_c = ClientClockAndFramePresentation.field_b;
                SpriteBackedWidgetStyle.field_g = -1;
              }
            }
            if (BossMusicAndConnectionState.field_c == ClientClockAndFramePresentation.field_b &&
              Bzip2State.pollLengthPrefixedPacket(false)) {
              BoundedRandomAccessFile.field_a = RichTextLayout.field_p.readLong((byte) 5);
              LabeledWidgetContainer.field_y = RichTextLayout.field_p.readUnsignedByte(7909);
              RichTextLayout.field_p.readUnsignedByte(7909);
              AccountMenuAndOfferState.field_d = RichTextLayout.field_p.readUnsignedShort(param4 ^ 1174051991);
              var6 = RichTextLayout.field_p.readNullableString((byte) 108);
              var7 = RichTextLayout.field_p.readUnsignedByte(7909);
              if ((1 & var7) != 0) {
                WeightedObjectCache.persistSessionSeedBytes(24);
              }
              if (!param3) {
                stackIn_43_0 = ((8 & var7) != 0);
                WeightedObjectCache.field_g = stackIn_43_0;
                stackIn_46_0 = ((4 & var7) != 0);
                SecondaryNodeQueueWithCursor.field_d = stackIn_46_0;
                if (!WeightedObjectCache.field_g) {
                }
              }
              if (LoadingTextAndDialogState.field_e) {
                RichTextLayout.field_p.readUnsignedByte(param4 ^ -7910);
                RichTextLayout.field_p.readUnsignedByte(param4 ^ -7910);
                RichTextLayout.field_p.readInt((byte) -105);
                ScoreAndInputEventState.field_f = RichTextLayout.field_p.readUnsignedShort(-1174051992);
                AccountValidationResult.field_m = new byte[ScoreAndInputEventState.field_f];
                for (var8 = 0; var8 < ScoreAndInputEventState.field_f; var8++) {
                  AccountValidationResult.field_m[var8] = RichTextLayout.field_p.readByte(false);
                }
              }
              AccountIdentifierAndBytePoolState.field_i = RichTextLayout.field_p.readString(-110);
              var11 = (CharSequence) ((Object) AccountIdentifierAndBytePoolState.field_i);
              IntrusiveDequeIterator.field_e = CheckBoxRenderer.normalizeAccountName(param4 ^ -117, var11);
              RegistrationAgreementPane.field_F = RichTextLayout.field_p.readUnsignedByte(7909);
              BossMusicAndConnectionState.field_c = IncomingChatAndAccountDialog.field_a;
              if (SecondaryNodeQueueWithCursor.field_h.getCredentialType((byte) 1) != LoadingTextAndAchievementArtwork.field_d) {
                if (SecondaryNodeQueueWithCursor.field_h.getCredentialType((byte) 1) == ScoreAndInputEventState.field_b) {
                  SecondaryNodeDeque.field_b.rememberLoginMethod(DelayedPacketAndLoginHelpers.getActiveApplet(119), true);
                }
              } else {
                WeaponInstructionsAndLoginMethod.field_a.rememberLoginMethod(DelayedPacketAndLoginHelpers.getActiveApplet(100), true);
              }
              BenefitsScreenResources.field_f = false;
              if (var6 != null) {
                RegistrationAndArchiveErrorText.writeAppletSettingsCookie(var6, 118, DelayedPacketAndLoginHelpers.getActiveApplet(param4 + 81));
              }
              if (AccountMenuAndOfferState.field_d <= 0 &&
                !SecondaryNodeQueueWithCursor.field_d) {
                try {
                  JavaScriptBridge.callWithoutArguments(DelayedPacketAndLoginHelpers.getActiveApplet(param4 + 89), "unzap", true);
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(new Object[]{ResourceArchive.decodeBase37DisplayName(BoundedRandomAccessFile.field_a, param4 + 16779)}, DelayedPacketAndLoginHelpers.getActiveApplet(114), "zap", -27504);
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (AccountMenuAndOfferState.field_d > 0) {
                QuickChatHelpAndProjection.field_i = true;
              }
              PlayfieldEffect.field_b.setCipherSeed(MenuScreen.field_b, (byte) 122);
              for (var8Lifetime1 = 0; var8Lifetime1 < 4; var8Lifetime1++) {
                MenuScreen.field_b[var8Lifetime1] = MenuScreen.field_b[var8Lifetime1] + 50;
              }
              RichTextLayout.field_p.setCipherSeed(MenuScreen.field_b, (byte) -82);
              stackIn_73_0 = SocketArchiveNetworkClient.field_t;
              return stackIn_73_0;
            }
            if (ImageProducerRasterBuffer.field_i == BossMusicAndConnectionState.field_c &&
              Bzip2State.pollLengthPrefixedPacket(false)) {
              SignupAndLowGraphicsResources.closeGameSocket((byte) 27);
              if (SocketArchiveNetworkClient.field_t == 7 &&
                !BenefitsScreenResources.field_f) {
                BenefitsScreenResources.field_f = true;
                stackIn_84_0 = -1;
                return stackIn_84_0;
              }
              if (SocketArchiveNetworkClient.field_t == 7) {
                SocketArchiveNetworkClient.field_t = 3;
              }
              UiWidget.field_r = RichTextLayout.field_p.readString(-94);
              BenefitsScreenResources.field_f = false;
              stackIn_82_0 = SocketArchiveNetworkClient.field_t;
              return stackIn_82_0;
            }
            if (StartupAndTriangleRenderingSupport.field_b == null) {
              if (BenefitsScreenResources.field_f) {
                if (LoginDialogAndElapsedTime.getElapsedStartupMillis((byte) -71) > 30000L) {
                  UiWidget.field_r = ArchiveProvider.field_g;
                } else {
                  UiWidget.field_r = ReflectionCheckRequest.field_o;
                }
                BenefitsScreenResources.field_f = false;
                stackIn_92_0 = 3;
                return stackIn_92_0;
              }
              var6_intLifetime2 = SliderWidget.field_I;
              SliderWidget.field_I = AgeAndAchievementMenuResources.field_c;
              AgeAndAchievementMenuResources.field_c = var6_intLifetime2;
              BenefitsScreenResources.field_f = true;
            }
            stackIn_95_0 = -1;
            return stackIn_95_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_98_0 = var6_ref;
            stackIn_98_1 = new StringBuilder().append("qc.G(");
            if (param0 == null) {
              stackIn_99_2 = "null";
            } else {
              stackIn_99_2 = "{...}";
            }
            stackIn_101_1 = ((StringBuilder) (Object) stackIn_98_1).append(stackIn_99_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
            if (param5 == null) {
              stackIn_102_2 = "null";
            } else {
              stackIn_102_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_98_0), ((StringBuilder) (Object) stackIn_101_1).append(stackIn_102_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        if (param0 != -1) {
          ChatRecordAndNameSuggestionText var2 = (ChatRecordAndNameSuggestionText) null;
          FullscreenFocusCanvas.appendUniqueChatMessage((ChatRecordAndNameSuggestionText) null, (byte) -51);
        }
        field_e = null;
    }

    static {
        field_a = "Proxima liberated<br><br>Level 3<br>Destroy the Paragulan homeworld fleet";
        field_c = new PlayfieldEffect[4000];
    }
}
