/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactListInput {
    static int field_a;

    final static SamplePlaybackEntry playSoundEffectAtRate(byte param0, PcmSample param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        SamplePlaybackEntry stackIn_1_0 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 65 / ((-27 - param0) / 52);
          stackIn_1_0 = ResizableModalDialog.addSampleToSoundMixer(SamplePlaybackStream.createForPlaybackRate(param1, 100, param2), -124);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_5_0 = var3;
          stackIn_5_1 = new StringBuilder().append("pf.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param2).append(')').toString());
        }
    }

    final static SocialListPlayerRow updateFriendListRows(boolean param0, boolean param1, int param2) {
        ScrollableWidgetPane stackIn_4_0;
        int stackIn_4_1;
        int stackIn_4_2;
        boolean stackIn_4_3;
        boolean stackIn_5_4 = false;
        SocialListPlayerRow stackIn_12_0 = null;
        UiPanel stackIn_37_0 = null;
        String stackIn_38_1 = null;
        UiPanel stackIn_41_0 = null;
        String stackIn_42_1 = null;
        int stackIn_46_0 = 0;
        Object stackIn_101_0 = null;
        RuntimeException decompiledCaughtException = null;
        SocialListPlayerRow stackOut_11_0;
        int var3_int = 0;
        RuntimeException var3 = null;
        IntrusiveDeque var4 = null;
        Object var5 = null;
        Object var6 = null;
        SocialListPlayerRow var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        String var16 = null;
        PlayerContextMenu var17 = null;
        String var18 = null;
        int var19 = 0;
        PlayerContextMenu var17Lifetime1;
        String var18Lifetime1;
        var19 = Vertigo2.field_L ? 1 : 0;
        try {
          stackIn_4_0 = ExternalTextureFilter.field_D.field_Lb;
          stackIn_4_1 = param2 * ((2 + Archive.field_f) * 3);
          stackIn_4_2 = 2;
          stackIn_4_3 = param1;
          stackIn_5_4 = (AlphaWidgetContainer.field_M == ExternalTextureFilter.field_D.field_Lb);
          var3_int = ((ScrollableWidgetPane) (Object) stackIn_4_0).layoutContentAndPollScroll(stackIn_4_1, stackIn_4_2, stackIn_4_3, stackIn_5_4, -5, 2 + Archive.field_f) ? 1 : 0;
          var4 = ExternalTextureFilter.field_D.field_Mb.field_M;
          if (param0) {
            ContactListInput.updateFriendListRows(true, true, 108);
          }
          boolean decompiledFrameCompleted0 = true;
          var5 = null;
          if (BirthDateValidationStatus.field_d == 2) {
            EmailAndPasswordLoginRequest.field_g.field_lb = true;
            IterableNodeHashTable.field_a.field_S = Vertigo2.substituteIndexedPlaceholders(new String[]{ClientException.field_d}, IntHashTable.field_a, 0);
            ExternalTextureFilter.field_D.field_Lb.field_Lb.field_S = null;
            var6 = null;
            var7 = (SocialListPlayerRow) (var4.beginBackward((byte) 100));
            while (var7 != null) {
              var8 = 0;
              stackOut_11_0 = var7;
              stackIn_101_0 = stackOut_11_0;
              stackIn_12_0 = stackOut_11_0;
              if (var19 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_12_0.field_M == null) {
                var7.field_Jb = new UiPanel(0L, IterableNodeHashTable.field_b);
                var7.addChildWidget(var7.field_Jb, 119);
                var7.field_Kb = new UiPanel(0L, PlayerListAndMusicLoadingResources.field_b);
                var7.addChildWidget(var7.field_Kb, 126);
                var7.field_Ob = new UiPanel(0L, IterableNodeHashTable.field_b);
                var7.addChildWidget(var7.field_Ob, 125);
                var7.field_Kb.field_O = 2;
                var8 = 1;
                var7.inheritParentDrawStateInChildren(-2147483648);
              }
              var7.field_Fb = ExternalTextureFilter.field_D.field_Mb.field_Fb;
              var9 = 0;
              if (null == var7.field_Lb) {
                var10 = 13369344;
                var11 = 16737894;
              } else if (var7.field_Lb == ClientException.field_d) {
                var11 = 6750054;
                var10 = 52224;
              } else {
                var11 = 16777062;
                var10 = 13421568;
              }
              var12 = 0;
              if (var7.field_Ib != null &&
                !var7.field_Ib.equals("")) {
                var7.field_Ob.field_Db = RectangleTexturePrimitive.field_q;
                var7.field_Ob.field_B = var11;
                var12 = 1;
                var7.field_Ob.setBoundsAndResetScroll(100, RectangleTexturePrimitive.field_q.field_x + 3, Archive.field_f, var9, 0);
              }
              var7.field_Kb.field_B = var11;
              var7.field_Jb.field_B = var11;
              var7.field_Kb.field_A = var10;
              var7.field_Jb.field_A = var10;
              var7.field_Kb.field_K = var11;
              var7.field_Jb.field_K = var11;
              var7.field_Kb.field_H = var11;
              var7.field_Jb.field_H = var11;
              var13 = 0;
              var14 = -2 + var7.field_Fb - 80;
              if (var12 != 0) {
                var13 = 3 + RectangleTexturePrimitive.field_q.field_x;
                var14 = var14 - var13;
              }
              stackIn_37_0 = var7.field_Jb;
              if (var14 <= 0) {
                stackIn_38_1 = var7.field_Mb;
              } else {
                stackIn_38_1 = BitmapFont.truncateWithEllipsis(var7.field_Jb.field_z, var7.field_Mb, var14);
              }
              stackIn_37_0.field_S = stackIn_38_1;
              var7.field_Jb.setBoundsAndResetScroll(81, var14, Archive.field_f, var9, var13);
              stackIn_41_0 = var7.field_Kb;
              if (null == var7.field_Lb) {
                stackIn_42_1 = MonochromeImageRowCache.field_f;
              } else {
                stackIn_42_1 = var7.field_Lb;
              }
              stackIn_41_0.field_S = stackIn_42_1;
              var7.field_Kb.setBoundsAndResetScroll(97, 80, Archive.field_f, var9, -80 + var7.field_Fb);
              stackIn_46_0 = (var7.field_Jb.field_S.equals(var7.field_Mb)) ? 0 : 1;
              var15 = stackIn_46_0;
              var9 = var9 + Archive.field_f;
              if (var3_int == 0) {
                var7.field_kb = var9 - var7.field_db;
              }
              if (var8 != 0) {
                ExternalTextureFilter.field_D.field_Mb.positionWidgetBelow((byte) 121, (UiPanel) (var6), var7, 2);
              }
              var6 = var7;
              if (var7.field_Ob == null ||
                !var7.field_Ob.field_pb) {
                if (var7.field_tb != 0) {
                  var16 = var7.field_Mb;
                  StrongCacheEntry.openClientContextMenu(ExternalTextureFilter.field_D.field_Lb, -1, 4462, -1, (String) null, (int[]) null, var7, 0L, var16);
                  if (var7.field_Lb != null &&
                    !DualLinkNodeDeque.isActivePrivateChatRecipient(76, ContactNamePrompt.field_Lb.field_k) &&
                    !MusicPatchNode.field_r) {
                    if (!AudioAndDisplayState.field_b) {
                      var17 = ContactNamePrompt.field_Lb;
                      var18 = Vertigo2.substituteIndexedPlaceholders(new String[]{var16}, YawTransformConfiguration.field_b, -23);
                      var17.field_n.addTextMenuAction(var18, 8, 0);
                    }
                    var17Lifetime1 = ContactNamePrompt.field_Lb;
                    var18Lifetime1 = Vertigo2.substituteIndexedPlaceholders(new String[]{var16}, QuickChatAndRotationSupport.field_d, 19);
                    var17Lifetime1.field_n.addTextMenuAction(var18Lifetime1, 18, 0);
                  }
                  var5 = var7;
                } else if (var7.field_Jb.field_pb &&
                  var15 != 0) {
                  NumericDateInputWidget.field_S = var7.field_Mb;
                }
              } else {
                NumericDateInputWidget.field_S = var7.field_Ib;
              }
              var7 = (SocialListPlayerRow) (var4.nextBackward(122));
            }
            if (decompiledFrameCompleted0) {
              if (ExternalTextureFilter.field_D.field_Hb.field_tb != 0) {
                PlayerNameAndMenuSupport.field_d = new ContactNamePrompt(ExternalTextureFilter.field_D.field_Hb.field_ob, ExternalTextureFilter.field_D.field_Hb.field_C, ExternalTextureFilter.field_D.field_Hb.field_Fb, ExternalTextureFilter.field_D.field_Hb.field_db, FlipTextureFilter.field_A, ArithmeticCombineTextureFilter.field_B, AccountRequestState.field_b, AccountRequestState.field_b);
                AccountNameAvailabilityValidator.field_n = 0;
              }
              if (ExternalTextureFilter.field_D.field_Kb.field_tb != 0) {
                PlayerNameAndMenuSupport.field_d = new ContactNamePrompt(ExternalTextureFilter.field_D.field_Kb.field_ob, ExternalTextureFilter.field_D.field_Kb.field_C, ExternalTextureFilter.field_D.field_Kb.field_Fb, ExternalTextureFilter.field_D.field_Kb.field_db, DisplayNameAndLobbySupport.field_a, ArithmeticCombineTextureFilter.field_B, AccountRequestState.field_b, AccountRequestState.field_b);
                AccountNameAvailabilityValidator.field_n = 1;
              }
            }
          } else {
            EmailAndPasswordLoginRequest.field_g.field_lb = false;
            IterableNodeHashTable.field_a.field_S = PlayerContextMenu.field_f;
            if (BirthDateValidationStatus.field_d != 1) {
              ExternalTextureFilter.field_D.field_Lb.field_Lb.field_S = StatefulWidgetRenderer.field_t;
              if (var19 != 0) {
                ExternalTextureFilter.field_D.field_Lb.field_Lb.field_S = ChatMessage.field_r;
              }
            } else {
              ExternalTextureFilter.field_D.field_Lb.field_Lb.field_S = ChatMessage.field_r;
            }
            DelegatingCanvas.clearChildWidgetInputState(0, ExternalTextureFilter.field_D.field_Mb);
          }
          if (decompiledFrameCompleted0) {
            stackIn_101_0 = var5;
          }
          return (SocialListPlayerRow) (stackIn_101_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var3), "pf.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_a = 2;
    }
}
