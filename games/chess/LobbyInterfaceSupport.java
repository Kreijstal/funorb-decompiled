/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyInterfaceSupport {
    static int field_b;
    static java.awt.Color field_e;
    static String field_c;
    static IntrusiveDeque field_d;
    static String field_a;

    final static void loadLobbyInterfaceSprites(ResourceArchive param0, IndexedSprite[] param1, ResourceArchive param2, byte param3, int[] param4) {
        RgbSprite[] dupTemp$0 = null;
        RgbSprite[] dupTemp$1 = null;
        RgbSprite[] dupTemp$2 = null;
        RgbSprite[] dupTemp$3 = null;
        IndexedSprite[] var5 = null;
        int[] var6 = null;
        IndexedSprite[] var6_array = null;
        int var7_int = 0;
        int var18 = 0;
        int[] var19 = null;
        IndexedSprite[] var20 = null;
        int[] var21 = null;
        int[] var22 = null;
        int[] var23 = null;
        int[] var24 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        StringBuilder stackIn_36_1 = null;
        String stackIn_37_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        BinaryBitmapFont var7 = null;
        LobbyWidget var8 = null;
        LobbyWidget var9 = null;
        LobbyWidget var10 = null;
        LobbyWidget var11 = null;
        RgbSprite[] var12 = null;
        RgbSprite[] var13 = null;
        RgbSprite[] var14 = null;
        LobbyWidget var15 = null;
        RgbSprite[] var16 = null;
        RgbSprite[] var17 = null;
        int var7_intLifetime1;
        var18 = Chess.field_G;
        try {
          boolean decompiledFrameRemainder0 = true;
          var20 = ChessScreenAndThemeSupport.loadIndexedSpriteFramesByName(1, "lobby", "crowns", param0);
          var5 = var20;
          ChessMatchState.field_g = var20.length;
          if (param1 != null) {
            var6_array = new IndexedSprite[ChessMatchState.field_g + param1.length];
            for (var7_int = 0; var7_int < ChessMatchState.field_g; var7_int++) {
              var6_array[var7_int] = var20[var7_int];
            }
            var5 = var6_array;
            for (var7_int = 0; var7_int < param1.length; var7_int++) {
              var6_array[var7_int + ChessMatchState.field_g] = param1[var7_int];
            }
            var23 = new int[var5.length];
            var21 = var23;
            var19 = var21;
            var24 = var19;
            var22 = var24;
            var6 = var22;
            var7_int = 0;
          } else {
            var23 = new int[var5.length];
            var21 = var23;
            var19 = var21;
            var24 = var19;
            var22 = var24;
            var6 = var22;
            var7_int = 0;
            decompiledFrameRemainder0 = !(var7_int >= ChessMatchState.field_g);
            if (decompiledFrameRemainder0) {
              var23[var7_int] = 10;
              var7_int++;
            }
          }
          if (decompiledFrameRemainder0) {
            while (var7_int < ChessMatchState.field_g) {
              var23[var7_int] = 10;
              var7_int++;
            }
          }
          if (param1 != null) {
            if (param4 == null) {
              for (var7_intLifetime1 = 0; param1.length > var7_intLifetime1; var7_intLifetime1++) {
                var6[var7_intLifetime1 + ChessMatchState.field_g] = param1[var7_intLifetime1].field_i;
              }
            } else {
              for (var7_intLifetime1 = 0; param1.length > var7_intLifetime1; var7_intLifetime1++) {
                var6[var7_intLifetime1 + ChessMatchState.field_g] = param4[var7_intLifetime1];
              }
            }
          }
          DiskCacheWorker.field_e = 2;
          BirthDateValidator.field_g = 4;
          BirthDateChatEnableForm.field_I = 11;
          SoundCache.field_g = 15;
          QuickChatPhraseCache.field_e = 2;
          var7 = LoginCredentials.loadBitmapFontByName(0, param0, "largefont", param2, "lobby");
          WeightedLruCache.field_k = LoginCredentials.loadBitmapFontByName(0, param0, "generalfont", param2, "lobby");
          MatchPointerControl.field_a = LoginCredentials.loadBitmapFontByName(param3 ^ -105, param0, "chatfont", param2, "lobby");
          var7.setInlineSprites(var5, var24);
          WeightedLruCache.field_k.setInlineSprites(var5, var24);
          MatchPointerControl.field_a.setInlineSprites(var5, var24);
          var8 = new LobbyWidget(0L, (LobbyWidget) null);
          var8.field_xb = (BitmapFont) ((Object) var7);
          var8.field_K = SoundCache.field_g;
          var8.field_ib = 16777215;
          if (param3 != -105) {
            return;
          }
          var8.field_cb = 1;
          var9 = var8;
          var9.field_fb = 1;
          var10 = new LobbyWidget(0L, (LobbyWidget) null);
          var10.field_ib = 16777215;
          var10.field_xb = (BitmapFont) ((Object) WeightedLruCache.field_k);
          var10.field_K = SoundCache.field_g;
          var11 = var10;
          var10.field_cb = 1;
          var11.field_fb = 1;
          DequeWidgetContainer.field_G = new LobbyWidget(0L, var8);
          DequeWidgetContainer.field_G.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "heading", 2993, "lobby"), param3 ^ 9527);
          ContentTransitionDialog.field_eb = new LobbyWidget(0L, (LobbyWidget) null);
          ContentTransitionDialog.field_eb.field_Ab = ClientLoadingAndRosterSupport.createGradientPanelSprites(param3 + 105, 4210752, 120, false, false, 8421504);
          ChessMatchState.field_o = new LobbyWidget(0L, (LobbyWidget) null);
          ChessMatchState.field_o.field_Ab = ChatColorAndFrameSupport.createGradientNineSliceFrame(93, 114, 3, 6316128, 6316128, 1);
          WhirlpoolAndBrowserSupport.field_V = new LobbyWidget(0L, (LobbyWidget) null);
          WhirlpoolAndBrowserSupport.field_V.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "popup", 2993, "lobby"), -9568);
          var12 = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "popup_mouseover", 2993, "lobby"), -9568);
          var13 = HighscorePlayerEntry.loadSpriteFramesByName(param0, "button", 2993, "lobby");
          var14 = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "tab_active", 2993, "lobby"), param3 - 9463);
          PendingProgressSubmission.field_s = new LobbyWidget(0L, var8);
          PendingProgressSubmission.field_s.field_Ab = var14;
          SectorCacheStore.field_b = new LobbyWidget(0L, (LobbyWidget) null);
          SectorCacheStore.field_b.field_jb = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, param3 + 106, "closebutton", "lobby");
          SectorCacheStore.field_b.field_Bb = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "closebutton_mouseover", "lobby");
          TextFieldFrameRenderer.field_B = new LobbyWidget(0L, var8);
          TextFieldFrameRenderer.field_B.field_Ab = ClientLoadingAndRosterSupport.createGradientPanelSprites(param3 + 105, 2039583, 40, true, true, 3815994);
          AccountSessionState.field_e = new LobbyWidget(0L, var10);
          AccountSessionState.field_e.field_z = 2;
          AccountSessionState.field_e.field_Ab = ClientLoadingAndRosterSupport.createGradientPanelSprites(0, 2039583, 30, true, false, 3815994);
          DialogMessagePane.field_M = new LobbyWidget(0L, var10);
          DialogMessagePane.field_M.field_z = 2;
          DialogMessagePane.field_M.field_Ab = ClientLoadingAndRosterSupport.createGradientPanelSprites(0, 2039583, 30, false, false, 3815994);
          DualLinkNode.field_j = new LobbyWidget(0L, var10);
          DualLinkNode.field_j.field_z = 2;
          DualLinkNode.field_j.field_Ab = ClientLoadingAndRosterSupport.createGradientPanelSprites(0, 2039583, 30, false, true, 3815994);
          EditableTextField.field_P = new LobbyWidget(0L, (LobbyWidget) null);
          EditableTextField.field_P.field_cb = 1;
          EditableTextField.field_P.field_xb = (BitmapFont) ((Object) WeightedLruCache.field_k);
          EditableTextField.field_P.field_ib = 13421772;
          EditableTextField.field_P.field_K = SoundCache.field_g;
          MarkerSliderRenderer.field_k = new LobbyWidget(0L, EditableTextField.field_P);
          MarkerSliderRenderer.field_k.field_P = 16777215;
          MarkerSliderRenderer.field_k.field_T = 16777215;
          MarkerSliderRenderer.field_k.field_A = 8421504;
          MarkerSliderRenderer.field_k.field_O = 16777215;
          MarkerSliderRenderer.field_k.field_ib = 16764006;
          var15 = new LobbyWidget(0L, MarkerSliderRenderer.field_k);
          var15.field_K = SoundCache.field_g;
          var15.field_ib = 16777215;
          var15.field_xb = (BitmapFont) ((Object) var7);
          LobbyFrameAndArchiveSupport.field_c = new LobbyWidget(0L, EditableTextField.field_P);
          LobbyFrameAndArchiveSupport.field_c.field_Ab = ClientLoadingAndRosterSupport.createGradientPanelSprites(0, 2236962, 16, false, false, 2236962);
          LobbyFrameAndArchiveSupport.field_c.field_z = 2;
          LobbyPlayerRow.field_Tb = new LobbyWidget(0L, EditableTextField.field_P);
          LobbyPlayerRow.field_Tb.field_Ab = ClientLoadingAndRosterSupport.createGradientPanelSprites(0, 1513239, 16, false, false, 1513239);
          LobbyPlayerRow.field_Tb.field_z = 2;
          TypeZeroEncodedNameCredentials.field_v = new LobbyWidget(0L, LobbyFrameAndArchiveSupport.field_c);
          TypeZeroEncodedNameCredentials.field_v.inheritDefinedStyleProperties(MarkerSliderRenderer.field_k, -2147483648);
          QuickChatParameterType.field_f = new LobbyWidget(0L, LobbyPlayerRow.field_Tb);
          QuickChatParameterType.field_f.inheritDefinedStyleProperties(MarkerSliderRenderer.field_k, param3 ^ 2147483543);
          var16 = HighscorePlayerEntry.loadSpriteFramesByName(param0, "button_mouseover", 2993, "lobby");
          LobbyMenuAndPiecePreviewResources.field_a = new LobbyContextMenu(WhirlpoolAndBrowserSupport.field_V, var12, EditableTextField.field_P, MarkerSliderRenderer.field_k, 3, 2, QuickChatPhraseCache.field_e, 3, SoundCache.field_g);
          GrowableIntArray.field_f = new LobbyWidget(0L, MarkerSliderRenderer.field_k);
          GrowableIntArray.field_f.field_G = 1;
          GrowableIntArray.field_f.field_Q = var16;
          GrowableIntArray.field_f.field_bb = 1;
          GrowableIntArray.field_f.field_y = 1;
          GrowableIntArray.field_f.field_R = 1;
          GrowableIntArray.field_f.field_Ab = var13;
          GrowableIntArray.field_f.field_Z = HighscorePlayerEntry.loadSpriteFramesByName(param0, "button_mouseheld", 2993, "lobby");
          GrowableIntArray.field_f.field_ab = HighscorePlayerEntry.loadSpriteFramesByName(param0, "button_active", 2993, "lobby");
          GrowableIntArray.field_f.field_D = HighscorePlayerEntry.loadSpriteFramesByName(param0, "button_disabled", 2993, "lobby");
          GrowableIntArray.field_f.field_fb = 1;
          HighscorePlayerEntry.field_a = new LobbyWidget(0L, MarkerSliderRenderer.field_k);
          HighscorePlayerEntry.field_a.field_fb = 1;
          HighscorePlayerEntry.field_a.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "tab_inactive", 2993, "lobby"), -9568);
          HighscorePlayerEntry.field_a.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "tab_mouseover", param3 ^ -3034, "lobby"), param3 - 9463);
          HighscorePlayerEntry.field_a.field_ab = var14;
          IndexedSpriteState.field_b = new LobbyWidget(0L, (LobbyWidget) null);
          IndexedSpriteState.field_b.field_Ab = ChatColorAndFrameSupport.createGradientNineSliceFrame(66, 206, 3, 1856141, 1127256, -1);
          DefaultTextWidgetRenderer.field_d = new LobbyWidget(0L, (LobbyWidget) null);
          DefaultTextWidgetRenderer.field_d.field_Ab = ChatColorAndFrameSupport.createGradientNineSliceFrame(105, 290, 3, 11579568, 6052956, -1);
          StatefulWidgetRenderer.field_x = new LobbyWidget(0L, var15);
          StatefulWidgetRenderer.field_x.field_G = 1;
          StatefulWidgetRenderer.field_x.field_bb = 1;
          StatefulWidgetRenderer.field_x.field_R = 1;
          StatefulWidgetRenderer.field_x.field_y = 1;
          StatefulWidgetRenderer.field_x.field_fb = 1;
          PacketBuffer.field_k = new LobbyWidget(0L, StatefulWidgetRenderer.field_x);
          PendingProgressQuery.field_m = new LobbyWidget(0L, MarkerSliderRenderer.field_k);
          PendingProgressQuery.field_m.field_y = 1;
          PendingProgressQuery.field_m.field_G = 1;
          PendingProgressQuery.field_m.field_bb = 1;
          PendingProgressQuery.field_m.field_R = 1;
          PendingProgressQuery.field_m.field_fb = 1;
          BrowserLoginMethod.field_b = new LobbyWidget(0L, PendingProgressQuery.field_m);
          AccountSessionState.field_b = new LobbyWidget(0L, PendingProgressQuery.field_m);
          LobbyAssetsAndRequests.field_h = new LobbyWidget(0L, StatefulWidgetRenderer.field_x);
          GameConnectionStage.field_d = new LobbyWidget(0L, PendingProgressQuery.field_m);
          ContextMenuOverlayState.field_b = new LobbyWidget(0L, PendingProgressQuery.field_m);
          BufferedRandomAccessFile.field_f = new LobbyWidget(0L, PendingProgressQuery.field_m);
          PendingProgressQuery.field_m.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "smallbutton", 2993, "lobby"), -9568);
          PendingProgressQuery.field_m.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "smallbutton_mouseover", 2993, "lobby"), -9568);
          dupTemp$0 = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "smallbutton_active", 2993, "lobby"), -9568);
          PendingProgressQuery.field_m.field_ab = dupTemp$0;
          PendingProgressQuery.field_m.field_Z = dupTemp$0;
          PendingProgressQuery.field_m.field_D = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "smallbutton_disabled", 2993, "lobby"), -9568);
          PacketBuffer.field_k.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "mediumbutton", 2993, "lobby"), param3 - 9463);
          PacketBuffer.field_k.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "mediumbutton_mouseover", 2993, "lobby"), -9568);
          PacketBuffer.field_k.field_Z = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "mediumbutton_mouseheld", param3 ^ -3034, "lobby"), -9568);
          StatefulWidgetRenderer.field_x.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "bigbutton", 2993, "lobby"), -9568);
          StatefulWidgetRenderer.field_x.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "bigbutton_mouseover", 2993, "lobby"), param3 ^ 9527);
          StatefulWidgetRenderer.field_x.field_Z = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "bigbutton_mouseheld", param3 ^ -3034, "lobby"), -9568);
          StatefulWidgetRenderer.field_x.field_D = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "bigbutton_disabled", param3 ^ -3034, "lobby"), -9568);
          BrowserLoginMethod.field_b.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "greenbutton", 2993, "lobby"), param3 - 9463);
          BrowserLoginMethod.field_b.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "greenbutton_mouseover", 2993, "lobby"), param3 ^ 9527);
          BrowserLoginMethod.field_b.field_Z = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "greenbutton_mouseheld", param3 ^ -3034, "lobby"), -9568);
          AccountSessionState.field_b.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "redbutton", param3 ^ -3034, "lobby"), -9568);
          AccountSessionState.field_b.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "redbutton_mouseover", param3 ^ -3034, "lobby"), -9568);
          AccountSessionState.field_b.field_Z = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "redbutton_mouseheld", 2993, "lobby"), param3 ^ 9527);
          LobbyAssetsAndRequests.field_h.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "backbutton", 2993, "lobby"), param3 - 9463);
          LobbyAssetsAndRequests.field_h.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "backbutton_mouseover", param3 ^ -3034, "lobby"), -9568);
          LobbyAssetsAndRequests.field_h.field_Z = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "backbutton_mouseheld", 2993, "lobby"), param3 ^ 9527);
          LobbyAssetsAndRequests.field_h.field_D = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "backbutton_disabled", 2993, "lobby"), param3 - 9463);
          BufferedRandomAccessFile.field_f.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "gameoptionbutton", 2993, "lobby"), -9568);
          BufferedRandomAccessFile.field_f.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "gameoptionbutton_mouseover", param3 + 3098, "lobby"), -9568);
          dupTemp$1 = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "gameoptionbutton_active", 2993, "lobby"), -9568);
          BufferedRandomAccessFile.field_f.field_ab = dupTemp$1;
          BufferedRandomAccessFile.field_f.field_Z = dupTemp$1;
          BufferedRandomAccessFile.field_f.field_D = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "gameoptionbutton_disabled", param3 + 3098, "lobby"), -9568);
          GameConnectionStage.field_d.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "chatbutton", param3 + 3098, "lobby"), param3 - 9463);
          GameConnectionStage.field_d.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "chatbutton_mouseover", param3 ^ -3034, "lobby"), -9568);
          dupTemp$2 = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "chatbutton_active", 2993, "lobby"), -9568);
          GameConnectionStage.field_d.field_ab = dupTemp$2;
          GameConnectionStage.field_d.field_Z = dupTemp$2;
          ContextMenuOverlayState.field_b.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "chatfilterbutton", 2993, "lobby"), -9568);
          ContextMenuOverlayState.field_b.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "chatfilterbutton_mouseover", 2993, "lobby"), -9568);
          dupTemp$3 = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "chatfilterbutton_active", 2993, "lobby"), -9568);
          ContextMenuOverlayState.field_b.field_ab = dupTemp$3;
          ContextMenuOverlayState.field_b.field_Z = dupTemp$3;
          var17 = HighscorePlayerEntry.loadSpriteFramesByName(param0, "checkbox", 2993, "lobby");
          QuickChatCategoryCache.field_g = new LobbyCheckbox(0L, var17[1], var17[0], 1, MarkerSliderRenderer.field_k, (String) null);
          ContentTransitionDialog.field_ob = new LobbyWidget(0L, (LobbyWidget) null);
          ContentTransitionDialog.field_ob.field_Ab = ChessScreenController.createSingleTileFrameSprites(NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "slideregion", "lobby"), 4);
          ContentTransitionDialog.field_ob.field_Q = ChessScreenController.createSingleTileFrameSprites(NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "slideregion_mouseover", "lobby"), 4);
          ContentTransitionDialog.field_ob.field_Z = ChessScreenController.createSingleTileFrameSprites(NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "slideregion_mouseheld", "lobby"), 4);
          ContentTransitionDialog.field_ob.field_D = ChessScreenController.createSingleTileFrameSprites(NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "slideregion_disabled", "lobby"), 4);
          DateInputWidget.field_K = new LobbyWidget(0L, (LobbyWidget) null);
          DateInputWidget.field_K.field_Ab = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "dragbar", 2993, "lobby"), -9568);
          DateInputWidget.field_K.field_Q = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "dragbar_mouseover", 2993, "lobby"), param3 - 9463);
          DateInputWidget.field_K.field_Z = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "dragbar_mouseheld", 2993, "lobby"), -9568);
          DateInputWidget.field_K.field_D = ArchiveLoadingProgress.useFullSpriteBounds(HighscorePlayerEntry.loadSpriteFramesByName(param0, "dragbar_disabled", 2993, "lobby"), -9568);
          NamedSpriteAndAccountUiSupport.field_f = new LobbyWidget(0L, (LobbyWidget) null);
          NamedSpriteAndAccountUiSupport.field_f.field_jb = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "upbutton", "lobby");
          NamedSpriteAndAccountUiSupport.field_f.field_Bb = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "upbutton_mouseover", "lobby");
          NamedSpriteAndAccountUiSupport.field_f.field_hb = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "upbutton_mouseheld", "lobby");
          NamedSpriteAndAccountUiSupport.field_f.field_nb = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "upbutton_disabled", "lobby");
          ChessMenuAndNotationSupport.field_f = new LobbyWidget(0L, (LobbyWidget) null);
          ChessMenuAndNotationSupport.field_f.field_jb = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "downbutton", "lobby");
          ChessMenuAndNotationSupport.field_f.field_Bb = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "downbutton_mouseover", "lobby");
          ChessMenuAndNotationSupport.field_f.field_hb = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "downbutton_mouseheld", "lobby");
          ChessMenuAndNotationSupport.field_f.field_nb = NamedSpriteAndAccountUiSupport.loadFirstSpriteByName(param0, 1, "downbutton_disabled", "lobby");
          Bzip2State.field_o = new LobbyScrollbar(0L, NamedSpriteAndAccountUiSupport.field_f, ChessMenuAndNotationSupport.field_f, ContentTransitionDialog.field_ob, DateInputWidget.field_K);
          SecondaryNodeDeque.field_b = new ScrollableLobbyPane(0L, (LobbyWidget) null, FrameTimer.field_b, Bzip2State.field_o, PendingProgressQuery.field_m, (String) null, (String) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_27_0 = var5_ref;
          stackIn_27_1 = new StringBuilder().append("bb.B(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param2 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          stackIn_36_1 = ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_37_2 = "null";
          } else {
            stackIn_37_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_36_1).append(stackIn_37_2).append(')').toString());
        }
    }

    final static void drawHalfBlendFlatTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9;
        var9 = Chess.field_G;
        if (param6 != 1) {
          field_d = (IntrusiveDeque) null;
        }
        if (param3 > param5) {
          if (param3 < param7) {
            ChessBoardAndInterfaceAssets.rasterizeHalfBlendTriangle((byte) -123, param7, SoftwareRasterizer.field_d, param1, param2, param5, param4, param0, param3);
          } else {
            if (param7 <= param5) {
              ChessBoardAndInterfaceAssets.rasterizeHalfBlendTriangle((byte) 108, param3, SoftwareRasterizer.field_d, param4, param2, param7, param0, param1, param5);
            } else {
              ChessBoardAndInterfaceAssets.rasterizeHalfBlendTriangle((byte) -69, param3, SoftwareRasterizer.field_d, param4, param2, param5, param1, param0, param7);
            }
          }
        } else {
          if (param7 > param5) {
            ChessBoardAndInterfaceAssets.rasterizeHalfBlendTriangle((byte) -69, param7, SoftwareRasterizer.field_d, param1, param2, param3, param0, param4, param5);
          } else {
            if (param3 >= param7) {
              ChessBoardAndInterfaceAssets.rasterizeHalfBlendTriangle((byte) -37, param5, SoftwareRasterizer.field_d, param0, param2, param7, param4, param1, param3);
            } else {
              ChessBoardAndInterfaceAssets.rasterizeHalfBlendTriangle((byte) 119, param5, SoftwareRasterizer.field_d, param0, param2, param3, param1, param4, param7);
            }
          }
        }
    }

    public static void clearLobbyInterfaceReferences(int param0) {
        field_c = null;
        if (param0 != -16987) {
          LobbyInterfaceSupport.recordMaximumHeapMegabytes(-95);
        }
        field_e = null;
        field_d = null;
        field_a = null;
    }

    final static void recordMaximumHeapMegabytes(int param0) {
        try {
          int decompiledRegionSelector0 = 0;
          Throwable decompiledCaughtException = null;
          java.lang.reflect.Method var1 = null;
          Exception var1_ref = null;
          Runtime var2 = null;
          Throwable var2_ref = null;
          Long var3 = null;
          Object[] var4 = null;
          if (param0 < 65) {
            return;
          }
          try {
            var1 = Runtime.class.getMethod("maxMemory", new Class[]{});
            if (var1 != null) {
              try {
                var2 = Runtime.getRuntime();
                var4 = (Object[]) null;
                var3 = (Long) (var1.invoke((Object) (var2), (Object[]) null));
                BirthDateChatEnableForm.field_K = (int)(var3.longValue() / 1048576L) + 1;
                decompiledRegionSelector0 = 0;
              } catch (java.lang.Throwable decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var2_ref = decompiledCaughtException;
                decompiledRegionSelector0 = 1;
              }
              if (decompiledRegionSelector0 == 0) {
              }
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var1_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int parseIntegerWithRadix(CharSequence param0, int param1, int param2) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= 85) {
            stackIn_4_0 = IndexedSpriteState.parseIntInRadix(param2, (byte) 127, true, param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = 127;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("bb.C(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void updateQuickChatMenuPointer(boolean param0, int param1, int param2, int param3) {
        if (!MusicVolumeAndChatState.field_c) {
          return;
        }
        ArchiveLoadingProgress.field_c.updateRootWidgetInput(param0, (byte) 88);
        int var4 = LobbyTextIconWidget.field_Fb.hasActiveQuickChatSelection(-90) ? 1 : 0;
        if (QuickChatCacheSupport.field_d != 0 &&
          var4 == 0) {
          MusicPatch.closeActiveQuickChatMenu(-88);
          param0 = false;
        }
        if (param0) {
          LobbyTextIconWidget.field_Fb.processQuickChatPointerSelection((byte) -44, param3, param2);
        }
        if (var4 != 0) {
          ArchiveLoadingProgress.field_c.updateRootWidgetInput(param0, (byte) 88);
        }
        if (param1 <= 1) {
          int[] var6 = (int[]) null;
          LobbyInterfaceSupport.loadLobbyInterfaceSprites((ResourceArchive) null, (IndexedSprite[]) null, (ResourceArchive) null, (byte) -56, (int[]) null);
        }
        int var5 = LobbyTextIconWidget.field_Fb.getExpandedMenuWidth(49) + LobbyTextIconWidget.field_Fb.field_U;
        if (var5 > 640) {
          ArchiveLoadingTask.field_g = ArchiveLoadingTask.field_g + 5;
        } else {
          if (var5 < 635 &&
            ArchiveLoadingTask.field_g > 0) {
            ArchiveLoadingTask.field_g = ArchiveLoadingTask.field_g - 5;
          }
        }
    }

    static {
        field_e = new java.awt.Color(10040319);
        field_c = "Add <%0> to ignore list";
        field_a = "to return to the normal view.";
    }
}
