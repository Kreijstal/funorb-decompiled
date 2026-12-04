/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatMenuActions {
    static int field_a;
    static UiPanel field_b;
    static UiPanel[] field_d;
    static String field_c;

    final static void fillClippedCircle(int param0, int param1, int param2, int param3, int param4) {
        if (param3 != 11) {
          return;
        }
        if (-param4 + param0 < CanvasInputAndMusicPatchSupport.field_e) {
          LoginMethodPreference.rasterizeClippedSolidCircle(param0, param4, param1, param2, false);
          return;
        }
        if (BitAndTextureDimensions.field_a < param0 + param4) {
          LoginMethodPreference.rasterizeClippedSolidCircle(param0, param4, param1, param2, false);
          return;
        }
        if (LobbyStyleAndMessageResources.field_e > -param4 + param1) {
          LoginMethodPreference.rasterizeClippedSolidCircle(param0, param4, param1, param2, false);
          return;
        }
        if (param1 + param4 > WidgetContainer.field_D) {
          LoginMethodPreference.rasterizeClippedSolidCircle(param0, param4, param1, param2, false);
          return;
        }
        GrayscaleAverageTextureFilter.fillInBoundsCircle(param1, param4, (byte) -78, param2, param0);
    }

    final static boolean handleChatOverlayInput(int param0, int param1, int param2, int param3) {
        if (ContactNamePrompt.field_Lb != null) {
          if (ContactNamePrompt.field_Lb.shouldDismissContextMenu(2)) {
            BirthDateChatEnableForm.closeClientContextMenu(-109);
            return true;
          }
          if (WeaveTextureFilter.field_z != null &&
            WeaveTextureFilter.field_z.handleReportDialogDismissal(false)) {
            WeaveTextureFilter.field_z = null;
            BirthDateChatEnableForm.closeClientContextMenu(101);
            return true;
          }
          if (ContactNamePrompt.handleContactNamePromptInput((byte) -67)) {
            return true;
          }
          if (param0 != 12) {
            field_a = 13;
          }
          if (CanvasInputAndViewportState.routeLobbyChatShortcuts(param2, param1, 19466, param3)) {
            return true;
          }
          return false;
        }
        if (WeaveTextureFilter.field_z == null) {
          if (ContactNamePrompt.handleContactNamePromptInput((byte) -67)) {
            return true;
          }
          if (param0 != 12) {
            field_a = 13;
          }
          if (CanvasInputAndViewportState.routeLobbyChatShortcuts(param2, param1, 19466, param3)) {
            return true;
          }
          return false;
        }
        if (WeaveTextureFilter.field_z.handleReportDialogDismissal(false)) {
          WeaveTextureFilter.field_z = null;
          BirthDateChatEnableForm.closeClientContextMenu(101);
          return true;
        }
        if (ContactNamePrompt.handleContactNamePromptInput((byte) -67)) {
          return true;
        }
        if (param0 == 12) {
          if (CanvasInputAndViewportState.routeLobbyChatShortcuts(param2, param1, 19466, param3)) {
            return true;
          }
          return false;
        }
        field_a = 13;
        if (!CanvasInputAndViewportState.routeLobbyChatShortcuts(param2, param1, 19466, param3)) {
          return false;
        }
        return true;
    }

    final static void populateChatVisibilityMenu(UiPanel param0, byte param1, int param2) {
        PlayerContextMenu var9 = null;
        Sprite var11 = null;
        String var10 = null;
        PlayerContextMenu var12 = null;
        Sprite var14 = null;
        String var13 = null;
        PlayerContextMenu var15 = null;
        Sprite var17 = null;
        String var16 = null;
        PlayerContextMenu var18 = null;
        String var19 = null;
        PlayerContextMenu var21 = null;
        Sprite var23 = null;
        String var22 = null;
        PlayerContextMenu var24 = null;
        Sprite var26 = null;
        String var25 = null;
        PlayerContextMenu var27 = null;
        Sprite var29 = null;
        String var28 = null;
        PlayerContextMenu var30 = null;
        Sprite var32 = null;
        String var31 = null;
        PlayerContextMenu var33 = null;
        Sprite var35 = null;
        String var34 = null;
        PlayerContextMenu var36 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        Sprite var20 = null;
        Sprite var20Lifetime1;
        Sprite var20Lifetime2;
        Sprite var20Lifetime3;
        Sprite var20Lifetime4;
        Sprite var20Lifetime5;
        Sprite var20Lifetime6;
        try {
          StrongCacheEntry.openClientContextMenu((ScrollableWidgetPane) null, param2, 4462, -1, (String) null, (int[]) null, param0, 0L, (String) null);
          if (param2 == 0) {
            var9 = ContactNamePrompt.field_Lb;
            var11 = CheckboxSpriteStyle.field_d[0];
            var20 = var11;
            var20Lifetime2 = var11;
            var10 = AccountNameLoginRequest.field_i;
            var9.field_n.addMenuActionWithIcon(var10, var11, 11, -78);
            var12 = ContactNamePrompt.field_Lb;
            var14 = CheckboxSpriteStyle.field_d[1];
            var20Lifetime3 = var14;
            var20Lifetime4 = var14;
            var13 = LobbyAndChatMessages.field_i;
            var12.field_n.addMenuActionWithIcon(var13, var14, 12, -77);
            var15 = ContactNamePrompt.field_Lb;
            var17 = CheckboxSpriteStyle.field_d[2];
            var20Lifetime5 = var17;
            var20Lifetime6 = var17;
            var16 = LobbyThemeAndLeaderboardSupport.field_d;
            var15.field_n.addMenuActionWithIcon(var16, var17, 13, -88);
          }
          if (1 == param2) {
            var18 = ContactNamePrompt.field_Lb;
            var20Lifetime1 = CheckboxSpriteStyle.field_d[0];
            var19 = TiledSpriteTextureFilter.field_G;
            var18.field_n.addMenuActionWithIcon(var19, var20Lifetime1, 11, -126);
            var21 = ContactNamePrompt.field_Lb;
            var23 = CheckboxSpriteStyle.field_d[1];
            var22 = ArrayWidgetContainer.field_D;
            var21.field_n.addMenuActionWithIcon(var22, var23, 12, param1 - 122);
            var24 = ContactNamePrompt.field_Lb;
            var26 = CheckboxSpriteStyle.field_d[2];
            var25 = ResizableModalDialog.field_P;
            var24.field_n.addMenuActionWithIcon(var25, var26, 13, -60);
          }
          if (param2 == 2) {
            var27 = ContactNamePrompt.field_Lb;
            var29 = CheckboxSpriteStyle.field_d[0];
            var28 = QuickChatCategoryDefinition.field_E;
            var27.field_n.addMenuActionWithIcon(var28, var29, 11, -71);
            var30 = ContactNamePrompt.field_Lb;
            var32 = CheckboxSpriteStyle.field_d[1];
            var31 = TextureFilterFactory.field_c;
            var30.field_n.addMenuActionWithIcon(var31, var32, 12, -128);
            var33 = ContactNamePrompt.field_Lb;
            var35 = CheckboxSpriteStyle.field_d[2];
            var34 = LobbyAndChatMessages.field_d;
            var33.field_n.addMenuActionWithIcon(var34, var35, 13, -62);
          }
          var36 = ContactNamePrompt.field_Lb;
          var4 = param0.field_ob;
          var5 = param0.field_C;
          if (param1 != 42) {
            field_d = (UiPanel[]) null;
          }
          var6 = param0.field_Fb;
          var7 = param0.field_db;
          var36.field_n.layoutPopupAtAnchor(var7, var5, -1220, var4, var6);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "gh.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void setClientMusicTrackAndVolume(MusicTrack param0, byte param1, boolean param2, int param3) {
        Object var4 = null;
        int var4_int = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        Throwable decompiledCaughtException = null;
        Object var4_ref = null;
        RuntimeException var4_ref2 = null;
        try {
          if (SoftwareMesh.field_n != null) {
            MusicTransitionSupport.transitionToMusicTrack(-1, param3, 1048576, param2, param0);
          }
          if (null != WeightedCacheEntry.field_v) {
            var4_ref = MatchResultsRequest.field_r;
            synchronized (var4_ref) {
              WeightedCacheEntry.field_v.setChannelGain(param3, -1, (byte) -61);
              if (param0 == GameMenuScreen.field_e) {
                return;
              }
              WeightedCacheEntry.field_v.stopPlayback(true);
              MatchResultsRequest.field_r.flushAndMarkDrainCheck();
              GameMenuScreen.field_e = param0;
              if (null != GameMenuScreen.field_e) {
                WeightedCacheEntry.field_v.playTrack(-15, GameMenuScreen.field_e, param2);
              }
            }
          }
          var4_int = -89 % ((param1 + 87) / 34);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_18_0 = var4_ref2;
          stackIn_18_1 = new StringBuilder().append("gh.D(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        int var1 = -11 / ((86 - param0) / 34);
        field_b = null;
        field_c = null;
    }

    static {
        field_c = "Here you can set up a rated game. If you win, your rating will go up. If<nbsp>you lose, it will go down!<br><br>Please specify your preferences and click '<%0>'. Our system will then attempt to find suitable opponents in under a minute, depending on how busy the lobby<nbsp>is.<br><br>This is an excellent way to get to know new people!";
    }
}
