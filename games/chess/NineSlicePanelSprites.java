/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSlicePanelSprites {
    static LobbyWidget field_e;
    static BrowserLoginMethod field_g;
    private RgbSprite[] field_a;
    static String field_b;
    static String field_c;
    static String field_d;
    static int field_f;

    final static void openSupportPage(int param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException stackIn_10_0 = null;
          StringBuilder stackIn_10_1 = null;
          String stackIn_11_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              if (param0 < 107) {
                NineSlicePanelSprites.clearPanelSpriteAndTextReferences(96);
              }
              var2 = new java.net.URL(param1.getCodeBase(), "tosupport.ws");
              param1.getAppletContext().showDocument(ArchiveLoadingProgress.applyAppletContextToNavigationUrl(var2, param1, (byte) -87), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_10_0 = var2_ref2;
            stackIn_10_1 = new StringBuilder().append("le.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_11_2 = "null";
            } else {
              stackIn_11_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void drawNineSlicePanelFrame(int param0, int param1, int param2, boolean param3, int param4) {
        try {
          LogoMeshData.drawNineSliceFrame(param4, this.field_a, param1, param0, 24599, param2);
          if (!param3) {
            field_c = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "le.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static String updateChatInputLabelAndGetHint(byte param0) {
        String stackIn_3_0 = null;
        String stackIn_65_0 = null;
        Object stackIn_103_0 = null;
        RuntimeException decompiledCaughtException = null;
        Object var1 = null;
        Object var2 = null;
        String var3 = null;
        String var4 = null;
        String var5 = null;
        int var6 = 0;
        int var7 = 0;
        String var8 = null;
        int var9 = 0;
        int var10 = 0;
        String var8Lifetime1;
        var10 = Chess.field_G;
        try {
          var1 = null;
          var2 = null;
          if (param0 < 42) {
            stackIn_3_0 = (String) null;
            return stackIn_3_0;
          }
          if (ChatAndSpriteState.field_g == 0 &&
            null != LobbySelectionState.field_d) {
            var2 = BufferedRandomAccessFile.field_l;
          }
          if (ChatAndSpriteState.field_g == 2 &&
            !BrowserLoginMethod.isCurrentPrivateChatRecipientAvailable((byte) 75)) {
            boolean decompiledSharedTail0 = !(RichTextLayout.hasFriendWithName(PasswordLoginCredentials.field_f, 75));
            if (!decompiledSharedTail0) {
              var2 = MatchingFieldValidator.substituteIndexedPlaceholders(StrongCacheEntry.field_x, new String[]{FullscreenNoticeType.field_c}, (byte) -57);
              decompiledSharedTail0 = (var10 != 0);
            }
            if (decompiledSharedTail0) {
              var2 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyPlayerRow.field_Fb, new String[]{FullscreenNoticeType.field_c}, (byte) -69);
            }
            if (MusicVolumeAndChatState.field_c) {
              BufferedRandomAccessFile.addLocalChatMessage((String) null, (String) null, 2, 0, (String) (var2), false);
              MusicPatch.closeActiveQuickChatMenu(-98);
            }
          }
          if (var2 == null &&
            !ReflectionCheckRequest.field_j &&
            ChessAchievementSubmission.field_l == null) {
            var2 = SecondaryNodeHashTable.field_e;
          }
          if (var2 != null) {
            TextLineMetrics.setChatHeaderText((String) (var2), 0, -1, (String) null, AccountNameAvailabilityValidator.field_l);
          } else {
            var3 = LobbyWidget.field_J;
            var3 = DiskCacheWorker.prependAccountBadge(-11307, var3);
            var4 = "";
            var5 = "|";
            var6 = ChatAndSpriteState.field_g;
            var7 = 0;
            if (var6 == 2) {
              var4 = MatchingFieldValidator.substituteIndexedPlaceholders(AccountCheckboxRenderer.field_d, new String[]{FullscreenNoticeType.field_c}, (byte) -97);
              var8 = MatchingFieldValidator.substituteIndexedPlaceholders(EmailSyntaxResult.field_d, new String[]{var3}, (byte) -110);
              var7 = BoundedRandomAccessFile.field_f.field_M - (-AccountResultAndMouseInputState.field_c.field_M + 485) - (-LobbyAssetsAndRequests.field_a.stringWidth(var8) + LobbyAssetsAndRequests.field_a.stringWidth(var4));
              if (var7 < 0) {
                var7 = 0;
              }
            }
            if (var6 != 2 ||
              var10 != 0) {
              if (var6 == 0) {
                if (LobbyScrollbar.field_Rb == null &&
                  QuickChatMenuSupport.field_b) {
                  var4 = "[" + DirectByteStorage.field_c + "] ";
                }
                if (LobbyScrollbar.field_Rb != null) {
                  if (!IntrusiveDequeIterator.field_d ||
                    DraggableWidgetContainer.field_P == null) {
                    var4 = "[" + MatchingFieldValidator.substituteIndexedPlaceholders(InteractiveWidget.field_D, new String[]{LobbyScrollbar.field_Rb.field_Gb}, (byte) -112) + "] ";
                    if (var10 != 0) {
                      var4 = "[" + DraggableWidgetContainer.field_P + "] ";
                    }
                  } else {
                    var4 = "[" + DraggableWidgetContainer.field_P + "] ";
                  }
                  var6 = 1;
                }
              }
              if (!NamedSpriteAndAccountUiSupport.hasAlternateChatPrefixWidget((byte) 119)) {
                stackIn_65_0 = "<img=3>: ";
              } else {
                stackIn_65_0 = ": ";
              }
              var8Lifetime1 = stackIn_65_0;
              var4 = var4 + var3 + var8Lifetime1;
              if (!LobbyChatMenuState.field_b) {
                if (NanoFrameTimer.field_o) {
                  var4 = "<col=999999>" + var4 + SecondaryNodeDeque.field_e + "</col>";
                  var5 = "";
                  if (var10 != 0) {
                    var4 = "<col=999999>" + var4 + FullscreenFocusCanvas.field_e + "</col>";
                    var5 = "";
                  }
                }
              } else {
                var4 = "<col=999999>" + var4 + FullscreenFocusCanvas.field_e + "</col>";
                var5 = "";
              }
              var9 = LobbyAssetsAndRequests.field_a.stringWidth(var4);
              if (!NamedSpriteAndAccountUiSupport.hasAlternateChatPrefixWidget((byte) 118)) {
                if (BoundedRandomAccessFile.field_f.field_F &&
                  var9 > (-BoundedRandomAccessFile.field_f.field_U + BufferedSocket.field_k)) {
                  if (LobbyChatMenuState.field_b) {
                    var1 = "Broken!";
                  } else {
                    var1 = SecondaryNodeDeque.field_e;
                  }
                }
                if (BoundedRandomAccessFile.field_f.field_L != 0 &&
                  BoundedRandomAccessFile.field_f.field_qb < var9 &&
                  !LobbyChatMenuState.field_b) {
                  AccountAndArchiveBootstrapSupport.openDefaultQuickChatChannel(false);
                }
              }
            }
            TextLineMetrics.setChatHeaderText(var4 + BitmapFont.escapeMarkup(ChatTextAndNavigationSupport.field_c.toString()), var7, -1, var5, TextFieldValidator.field_i[var6]);
            if (!SingleChildWidgetContainer.field_L) {
              AccountResultAndMouseInputState.field_c.field_F = false;
            }
            if (AccountResultAndMouseInputState.field_c.field_F) {
              var1 = MatchingFieldValidator.substituteIndexedPlaceholders(ChatAndSpriteState.field_h, new String[]{var3, FullscreenNoticeType.field_c}, (byte) -50);
            }
          }
          stackIn_103_0 = var1;
          return (String) (stackIn_103_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) (var1), "le.B(" + param0 + ')');
        }
    }

    public static void clearPanelSpriteAndTextReferences(int param0) {
        field_g = null;
        if (param0 != -485) {
          return;
        }
        try {
          field_c = null;
          field_e = null;
          field_d = null;
          field_b = null;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "le.A(" + param0 + ')');
        }
    }

    NineSlicePanelSprites(RgbSprite[] param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_a = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("le.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void drawAlignedMenuEntries(byte param0) {
        String stackIn_16_0 = null;
        int stackIn_16_1 = 0;
        boolean stackIn_17_2 = false;
        NineSlicePanelSprites stackIn_24_0 = null;
        int stackIn_33_0 = 0;
        int stackIn_33_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        NineSlicePanelSprites var9 = null;
        int var10 = 0;
        var10 = Chess.field_G;
        try {
          var1_int = -LobbyOutputAndQuickChatSupport.field_g + DelayedGamePacket.field_o;
          LobbyOutputAndQuickChatSupport.field_g = -(var1_int >> 1) + MenuSelectionInput.field_k;
          DelayedGamePacket.field_o = var1_int + LobbyOutputAndQuickChatSupport.field_g;
          LobbyTabLayout.field_c = -(LobbyMenuAndPiecePreviewResources.field_d >> 1) + LobbyScrollbar.field_Fb;
          var2 = LobbyTabLayout.field_c;
          var3 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(var3 < LobbyMenuAndPiecePreviewResources.field_e.length)))) {
            var4 = PasswordLoginCredentials.field_l[var3];
            stackIn_33_0 = 0;
            stackIn_33_1 = var4;
            if (var10 == 0) {
              if (stackIn_33_0 <= stackIn_33_1) {
                if (~StatefulWidgetRenderer.field_u.field_h == ~var4) {
                  var5 = CacheEntry.field_w;
                } else {
                  var5 = AccountPayloadAndStartupSupport.field_d;
                }
              } else {
                var5 = SettingsTextAndOverlayState.field_b;
              }
              var6 = LobbyMenuAndPiecePreviewResources.field_e[var3];
              stackIn_16_0 = var6;
              stackIn_16_1 = 26;
              stackIn_17_2 = !(0 > var4);
              var7 = FullscreenAndMenuSupport.measureMenuTextWidth(stackIn_16_0, stackIn_16_1, stackIn_17_2);
              var8 = MenuSelectionInput.field_k - (var7 >> 1);
              if (var4 >= 0) {
                if (~StatefulWidgetRenderer.field_u.field_h == ~var4) {
                  stackIn_24_0 = ChessPieceAndFontSupport.field_b;
                } else {
                  stackIn_24_0 = AccountResultAndMouseInputState.field_g;
                }
                var9 = stackIn_24_0;
                var2 = var2 + UiWidget.field_z;
                if (var9 != null) {
                  var9.drawNineSlicePanelFrame(-FrameTimer.field_e + var8, var7 + (FrameTimer.field_e << 1), (FaceNormal.field_e << 1) + LoginCredentialType.field_a, true, var2);
                }
                var2 = var2 + FaceNormal.field_e;
              }
              if (var4 >= 0) {
                MidiPcmStream.field_M.drawString(var6, var8, var2 + QuickChatCacheSupport.field_a, var5, -1);
                var2 = var2 + (LoginCredentialType.field_a + (UiWidget.field_z + FaceNormal.field_e));
              } else {
                MarkerSliderRenderer.field_d.drawString(var6, var8, var2 + DebouncedFieldValidator.field_f, var5, -1);
                var2 = var2 + MusicPatchNode.field_r;
              }
              var3++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_33_0 = param0;
            stackIn_33_1 = -64;
          }
          if (stackIn_33_0 > stackIn_33_1) {
            field_c = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "le.E(" + param0 + ')');
        }
    }

    static {
        field_b = "Breaking real-world laws";
        field_g = new BrowserLoginMethod("usename");
        field_c = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
        field_d = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled, or try a different resolution.";
    }
}
