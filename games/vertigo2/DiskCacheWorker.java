/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskCacheWorker implements Runnable {
    static ViewportSizingController field_m;
    private DualLinkNodeDeque field_e;
    static int field_b;
    static String field_n;
    static int field_a;
    static String field_i;
    static int field_l;
    static String field_k;
    static int field_g;
    private Thread field_h;
    static int field_c;
    int field_d;
    private boolean field_j;
    static int field_f;

    private final void enqueue(DiskArchiveRequest param0, int param1) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        Throwable decompiledCaughtException = null;
        Object var3 = null;
        RuntimeException var3_ref = null;
        try {
          var3 = this.field_e;
          synchronized (var3) {
            this.field_e.addLast(false, param0);
            this.field_d = this.field_d + 1;
            this.field_e.notifyAll();
          }
          if (param1 != 0) {
            DiskCacheWorker.clearFullscreenDialogAndText(false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("t.G(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearFullscreenDialogAndText(boolean param0) {
        if (param0) {
          Archive var2 = (Archive) null;
          DiskCacheWorker.initializeStartupLogoResources((PcmStreamMixer) null, 44, 108, (Archive) null);
        }
        field_n = null;
        field_m = null;
        field_i = null;
        field_k = null;
    }

    public final void run() {
        try {
          InterruptedException interruptedException = null;
          int var5 = 0;
          DiskArchiveRequest var7 = null;
          int decompiledRegionSelector0 = 0;
          Throwable decompiledCaughtException = null;
          Object var2 = null;
          Exception var2_ref = null;
          String var6 = null;
          var5 = Vertigo2.field_L ? 1 : 0;
          while (!this.field_j) {
            var2 = this.field_e;
            synchronized (var2) {
              var7 = (DiskArchiveRequest) (this.field_e.removeLast(-112));
              if (var7 != null) {
                this.field_d = this.field_d - 1;
                decompiledRegionSelector0 = 1;
              } else {
                try {
                  this.field_e.wait();
                } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  interruptedException = (InterruptedException) (Object) decompiledCaughtException;
                }
                decompiledRegionSelector0 = 0;
              }
            }
            if (decompiledRegionSelector0 == 0) {
              continue;
            }
            try {
              if (var7.field_B == 2) {
                var7.field_F.write(var7.field_L.length, (int)var7.secondaryKey, var7.field_L, (byte) -84);
                var7.field_z = false;
              } else {
                if (3 == var7.field_B) {
                  var7.field_L = var7.field_F.read((int)var7.secondaryKey, 27176);
                  var7.field_z = false;
                } else {
                  var7.field_z = false;
                }
              }
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var6 = (String) null;
              HuffmanCodec.reportClientError((Throwable) ((Object) var2_ref), (String) null, 0);
              var7.field_z = false;
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void shutdown(int param0) {
        try {
          this.field_j = true;
          synchronized (this.field_e) {
            this.field_e.notifyAll();
          }
          if (param0 > -8) {
            Archive var4 = (Archive) null;
            DiskCacheWorker.initializeStartupLogoResources((PcmStreamMixer) null, 6, 3, (Archive) null);
          }
          try {
            this.field_h.join();
          } catch (InterruptedException interruptedException) {
          }
          this.field_h = null;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void pollCampaignProgressAndLevelUnlocks(byte param0) {
        int var1;
        Archive var2;
        if (ResizableModalDialog.field_V &&
          DisplayNameSuggestionSupport.field_h) {
          return;
        }
        if (null == AudioAndDisplayState.field_e) {
          AudioAndDisplayState.field_e = BumpLightingTextureFilter.queueCampaignProgressRequest(4, true);
        }
        if (null == LobbyPlayerRow.field_Xb) {
          LobbyPlayerRow.field_Xb = BrickPatternTextureFilter.queueIntegerArrayRequest(106, 5, 0, 1);
        }
        if (AudioAndDisplayState.field_e != null &&
          AudioAndDisplayState.field_e.field_o) {
          TextureDrawingPrimitive.field_e = TextureDrawingPrimitive.field_e & ~AudioAndDisplayState.field_e.field_p;
          TextFieldStyle.field_z = TextFieldStyle.field_z | AudioAndDisplayState.field_e.field_p;
          ResizableModalDialog.field_V = true;
          AudioAndDisplayState.field_e = null;
        }
        if (LobbyPlayerRow.field_Xb != null &&
          LobbyPlayerRow.field_Xb.field_p) {
          var1 = -1 + LobbyPlayerRow.field_Xb.field_o[0];
          DisplayNameSuggestionSupport.field_h = true;
          LobbyPlayerRow.field_Xb = null;
          if (field_l < var1) {
            field_l = var1;
          }
        }
        if (param0 != 44) {
          var2 = (Archive) null;
          DiskCacheWorker.loadLobbyInterfaceSprites((IndexedSprite[]) null, (int[]) null, (Archive) null, (Archive) null, false);
        }
        if (ResizableModalDialog.field_V &&
          DisplayNameSuggestionSupport.field_h) {
          GameHelpAndAccountText.resetClientLoginWidgets(468713154);
          QuickChatPhraseArchive.initializeLobbyActionShortcuts(param0 ^ 41);
          if (SpriteSheetDecoder.field_b == 9 &&
            TextureDrawingPrimitive.field_e == 0) {
            SpriteSheetDecoder.field_b = 5;
            MaskBlendTextureFilter.requestGameMenuTransition((byte) -123, false, LevelRenderer.field_n, 5);
          }
        }
    }

    final static void initializeStartupLogoResources(PcmStreamMixer param0, int param1, int param2, Archive param3) {
        try {
          LobbyRosterAndAchievementLabels.field_e = param2 * IterableNodeHashTable.getTargetFrameRate(true) / 1000;
          BlastDebrisModel.preloadLogoVorbisAudio(param3, 56);
          IntrusiveNodeHashTable.loadAnimatedLogoScene(param3, (byte) -85);
          RadialSelectorWidget.loadFinalFrameLayers(param1 - 1513236, param3);
          StartupLogoLightingResources.initializeLogoSpecularLookup((byte) 73);
          LobbyPlayerRow.renderStartupLogoGlow((byte) -12);
          if (param1 != 1513239) {
            field_f = 65;
          }
          BumpLightingTextureFilter.field_F = -LobbyRosterAndAchievementLabels.field_e + 0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "t.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void setLobbyThemeLayoutMetrics(int param0, int param1, int param2, int param3, byte param4) {
        if (param4 < 26) {
          Archive var6 = (Archive) null;
          DiskCacheWorker.loadLobbyInterfaceSprites((IndexedSprite[]) null, (int[]) null, (Archive) null, (Archive) null, false);
        }
        SpriteSheetLoader.field_r = param2;
        ColorGradientTextureFilter.field_G = param3;
        TextFieldStyle.field_v = param0;
        ResignationAndConnectionState.field_a = param1;
    }

    final DiskArchiveRequest readNow(boolean param0, SectorCacheStore param1, int param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        Object var5 = null;
        DiskArchiveRequest var6 = null;
        int var8 = 0;
        DiskArchiveRequest stackIn_8_0 = null;
        DiskArchiveRequest stackIn_16_0 = null;
        boolean stackIn_17_1 = false;
        DiskArchiveRequest stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        Throwable decompiledCaughtException = null;
        var8 = Vertigo2.field_L ? 1 : 0;
        try {
          var4 = new DiskArchiveRequest();
          var4.field_B = 1;
          var5 = this.field_e;
          synchronized (var5) {
            var6 = (DiskArchiveRequest) (this.field_e.beginBackward((byte) -50));
            while (var6 != null) {
              if (~var6.secondaryKey == ~(long)param2 &&
                var6.field_F == param1 &&
                2 == var6.field_B) {
                var4.field_L = var6.field_L;
                var4.field_z = false;
                stackIn_8_0 = var4;
                return stackIn_8_0;
              }
              var6 = (DiskArchiveRequest) (this.field_e.nextBackward(true));
            }
          }
          var4.field_L = param1.read(param2, 27176);
          stackIn_16_0 = var4;
          stackIn_17_1 = (param0);
          stackIn_16_0.field_u = stackIn_17_1;
          var4.field_z = false;
          stackIn_18_0 = var4;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_21_0 = var4_ref;
          stackIn_21_1 = new StringBuilder().append("t.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(')').toString());
        }
    }

    final DiskArchiveRequest requestRead(SectorCacheStore param0, int param1, byte param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        DiskArchiveRequest stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = -57 % ((3 - param2) / 35);
          var4 = new DiskArchiveRequest();
          var4.secondaryKey = (long)param1;
          var4.field_u = false;
          var4.field_B = 3;
          var4.field_F = param0;
          this.enqueue(var4, 0);
          stackIn_1_0 = var4;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_4_0 = var4_ref;
          stackIn_4_1 = new StringBuilder().append("t.D(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void loadLobbyInterfaceSprites(IndexedSprite[] param0, int[] param1, Archive param2, Archive param3, boolean param4) {
        Sprite[] dupTemp$0 = null;
        Sprite[] dupTemp$1 = null;
        Sprite[] dupTemp$2 = null;
        Sprite[] dupTemp$3 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[] var6 = null;
        int[] var6_array = null;
        int var7_int = 0;
        int var18 = 0;
        int[] var19 = null;
        IndexedSprite[] var20 = null;
        int[] var21 = null;
        int[] var22 = null;
        int[] var23 = null;
        int[] var24 = null;
        UiPanel stackIn_22_0;
        Archive stackIn_22_1;
        String stackIn_22_2;
        String stackIn_22_3;
        boolean stackIn_23_4 = false;
        UiPanel stackIn_25_0;
        Archive stackIn_25_1;
        String stackIn_25_2;
        String stackIn_25_3;
        boolean stackIn_26_4 = false;
        UiPanel stackIn_28_0;
        Archive stackIn_28_1;
        String stackIn_28_2;
        String stackIn_28_3;
        boolean stackIn_29_4 = false;
        UiPanel stackIn_31_0;
        Archive stackIn_31_1;
        String stackIn_31_2;
        String stackIn_31_3;
        boolean stackIn_32_4 = false;
        UiPanel stackIn_34_0;
        Archive stackIn_34_1;
        String stackIn_34_2;
        String stackIn_34_3;
        boolean stackIn_35_4 = false;
        UiPanel stackIn_37_0;
        Archive stackIn_37_1;
        String stackIn_37_2;
        String stackIn_37_3;
        boolean stackIn_38_4 = false;
        UiPanel stackIn_40_0;
        Archive stackIn_40_1;
        String stackIn_40_2;
        String stackIn_40_3;
        boolean stackIn_41_4 = false;
        UiPanel stackIn_43_0;
        Archive stackIn_43_1;
        String stackIn_43_2;
        String stackIn_43_3;
        boolean stackIn_44_4 = false;
        UiPanel stackIn_46_0;
        Archive stackIn_46_1;
        String stackIn_46_2;
        String stackIn_46_3;
        boolean stackIn_47_4 = false;
        UiPanel stackIn_49_0;
        Archive stackIn_49_1;
        String stackIn_49_2;
        String stackIn_49_3;
        boolean stackIn_50_4 = false;
        UiPanel stackIn_52_0;
        Archive stackIn_52_1;
        String stackIn_52_2;
        String stackIn_52_3;
        boolean stackIn_53_4 = false;
        UiPanel stackIn_55_0;
        Archive stackIn_55_1;
        String stackIn_55_2;
        String stackIn_55_3;
        boolean stackIn_56_4 = false;
        Archive stackIn_58_0 = null;
        String stackIn_58_1 = null;
        String stackIn_58_2 = null;
        boolean stackIn_59_3 = false;
        UiPanel stackIn_61_0;
        Archive stackIn_61_1;
        String stackIn_61_2;
        String stackIn_61_3;
        boolean stackIn_62_4;
        RuntimeException stackIn_66_0 = null;
        StringBuilder stackIn_66_1 = null;
        String stackIn_67_2 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        StringBuilder stackIn_72_1 = null;
        String stackIn_73_2 = null;
        StringBuilder stackIn_75_1 = null;
        String stackIn_76_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        BinaryBitmapFont var7 = null;
        UiPanel var8 = null;
        UiPanel var9 = null;
        UiPanel var10 = null;
        UiPanel var11 = null;
        Sprite[] var12 = null;
        Sprite[] var13 = null;
        Sprite[] var14 = null;
        UiPanel var15 = null;
        Sprite[] var16 = null;
        Sprite[] var17 = null;
        int var7_intLifetime1;
        int var7_intLifetime2;
        int var7_intLifetime3;
        var18 = Vertigo2.field_L ? 1 : 0;
        try {
          var20 = WidgetWrapper.loadIndexedSpriteGroupByName((byte) -39, "crowns", "lobby", param3);
          var5 = var20;
          FixedPointTrigAndRasterSupport.field_e = var20.length;
          if (param0 != null) {
            var6 = new IndexedSprite[param0.length + FixedPointTrigAndRasterSupport.field_e];
            for (var7_int = 0; FixedPointTrigAndRasterSupport.field_e > var7_int; var7_int++) {
              var6[var7_int] = var20[var7_int];
            }
            for (var7_intLifetime3 = 0; var7_intLifetime3 < param0.length; var7_intLifetime3++) {
              var6[var7_intLifetime3 + FixedPointTrigAndRasterSupport.field_e] = param0[var7_intLifetime3];
            }
            var5 = var6;
          }
          var23 = new int[var5.length];
          var21 = var23;
          var19 = var21;
          var24 = var19;
          var22 = var24;
          var6_array = var22;
          for (var7_intLifetime1 = 0; var7_intLifetime1 < FixedPointTrigAndRasterSupport.field_e; var7_intLifetime1++) {
            var23[var7_intLifetime1] = 10;
          }
          if (param0 != null) {
            if (param1 != null) {
              for (var7_intLifetime2 = 0; var7_intLifetime2 < param0.length; var7_intLifetime2++) {
                var6_array[var7_intLifetime2 + FixedPointTrigAndRasterSupport.field_e] = param1[var7_intLifetime2];
              }
            } else {
              for (var7_intLifetime2 = 0; var7_intLifetime2 < param0.length; var7_intLifetime2++) {
                var6_array[FixedPointTrigAndRasterSupport.field_e + var7_intLifetime2] = param0[var7_intLifetime2].field_h;
              }
            }
          }
          NanoFrameTimer.field_k = 2;
          Archive.field_j = 2;
          Archive.field_f = 15;
          NetworkArchiveRequest.field_G = 4;
          AppletNavigationSupport.field_b = 11;
          var7 = VerticalGradientTextureFilter.loadCoverageBitmapFontByName(param2, param3, "largefont", "lobby", 121);
          IntrusiveNode.field_e = VerticalGradientTextureFilter.loadCoverageBitmapFontByName(param2, param3, "generalfont", "lobby", 104);
          CheckboxSpriteStyle.field_c = VerticalGradientTextureFilter.loadCoverageBitmapFontByName(param2, param3, "chatfont", "lobby", 121);
          var7.setInlineSprites(var5, var24);
          IntrusiveNode.field_e.setInlineSprites(var5, var24);
          CheckboxSpriteStyle.field_c.setInlineSprites(var5, var24);
          var8 = new UiPanel(0L, (UiPanel) null);
          var8.field_z = (BitmapFont) ((Object) var7);
          var8.field_qb = Archive.field_f;
          var8.field_A = 16777215;
          var9 = var8;
          var8.field_ab = 1;
          var9.field_O = 1;
          var10 = new UiPanel(0L, (UiPanel) null);
          var10.field_z = (BitmapFont) ((Object) IntrusiveNode.field_e);
          var10.field_qb = Archive.field_f;
          var10.field_A = 16777215;
          var10.field_ab = 1;
          var11 = var10;
          var11.field_O = 1;
          IncomingGamePacketReader.field_q = new UiPanel(0L, var8);
          IncomingGamePacketReader.field_q.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "heading", true), 202);
          MusicPatchPcmStream.field_t = new UiPanel(0L, (UiPanel) null);
          MusicPatchPcmStream.field_t.field_Bb = TextFieldStyle.createGradientPanelSprites((byte) -13, 8421504, false, 4210752, 120, param4);
          RasterBuffer.field_a = new UiPanel(0L, (UiPanel) null);
          RasterBuffer.field_a.field_Bb = HighscoreSummaryRow.createGradientNineSliceFrame(114, 3, 0, 1, 6316128, 6316128);
          ArithmeticCombineTextureFilter.field_B = new UiPanel(0L, (UiPanel) null);
          ArithmeticCombineTextureFilter.field_B.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "popup", true), 202);
          var12 = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "popup_mouseover", true), 202);
          var13 = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "button", true);
          var14 = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "tab_active", true), 202);
          TextureOperator.field_s = new UiPanel(0L, var8);
          TextureOperator.field_s.field_Bb = var14;
          FixedPointTrigAndRasterSupport.field_a = new UiPanel(0L, (UiPanel) null);
          FixedPointTrigAndRasterSupport.field_a.field_Db = ChatMessage.loadFirstRgbSpriteByName("closebutton", param3, -82, "lobby");
          FixedPointTrigAndRasterSupport.field_a.field_W = ChatMessage.loadFirstRgbSpriteByName("closebutton_mouseover", param3, -90, "lobby");
          LobbyAndLoginResources.field_f = new UiPanel(0L, var8);
          LobbyAndLoginResources.field_f.field_Bb = TextFieldStyle.createGradientPanelSprites((byte) -13, 3815994, true, 2039583, 40, true);
          MidiPcmStream.field_t = new UiPanel(0L, var10);
          MidiPcmStream.field_t.field_R = 2;
          MidiPcmStream.field_t.field_Bb = TextFieldStyle.createGradientPanelSprites((byte) -13, 3815994, true, 2039583, 30, false);
          TabbedWidgetPane.field_Ib = new UiPanel(0L, var10);
          TabbedWidgetPane.field_Ib.field_R = 2;
          TabbedWidgetPane.field_Ib.field_Bb = TextFieldStyle.createGradientPanelSprites((byte) -13, 3815994, false, 2039583, 30, false);
          MouseInputHandler.field_a = new UiPanel(0L, var10);
          MouseInputHandler.field_a.field_R = 2;
          MouseInputHandler.field_a.field_Bb = TextFieldStyle.createGradientPanelSprites((byte) -13, 3815994, false, 2039583, 30, true);
          AccountRequestState.field_b = new UiPanel(0L, (UiPanel) null);
          AccountRequestState.field_b.field_qb = Archive.field_f;
          AccountRequestState.field_b.field_ab = 1;
          AccountRequestState.field_b.field_A = 13421772;
          AccountRequestState.field_b.field_z = (BitmapFont) ((Object) IntrusiveNode.field_e);
          LobbyTabAndPlayerListState.field_e = new UiPanel(0L, AccountRequestState.field_b);
          LobbyTabAndPlayerListState.field_e.field_H = 16777215;
          LobbyTabAndPlayerListState.field_e.field_B = 16777215;
          LobbyTabAndPlayerListState.field_e.field_A = 16764006;
          LobbyTabAndPlayerListState.field_e.field_D = 8421504;
          LobbyTabAndPlayerListState.field_e.field_K = 16777215;
          var15 = new UiPanel(0L, LobbyTabAndPlayerListState.field_e);
          var15.field_z = (BitmapFont) ((Object) var7);
          var15.field_qb = Archive.field_f;
          var15.field_A = 16777215;
          RichTextWidget.field_N = new UiPanel(0L, AccountRequestState.field_b);
          RichTextWidget.field_N.field_Bb = TextFieldStyle.createGradientPanelSprites((byte) -13, 2236962, false, 2236962, 16, false);
          RichTextWidget.field_N.field_R = 2;
          ChatPanelSetup.field_e = new UiPanel(0L, AccountRequestState.field_b);
          ChatPanelSetup.field_e.field_Bb = TextFieldStyle.createGradientPanelSprites((byte) -13, 1513239, false, 1513239, 16, false);
          ChatPanelSetup.field_e.field_R = 2;
          PlayerListAndMusicLoadingResources.field_b = new UiPanel(0L, RichTextWidget.field_N);
          PlayerListAndMusicLoadingResources.field_b.inheritDefinedStyleProperties(LobbyTabAndPlayerListState.field_e, -46);
          IterableNodeHashTable.field_b = new UiPanel(0L, ChatPanelSetup.field_e);
          IterableNodeHashTable.field_b.inheritDefinedStyleProperties(LobbyTabAndPlayerListState.field_e, -104);
          var16 = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "button_mouseover", true);
          ViewportSizingController.field_c = new ContextMenuWidget(ArithmeticCombineTextureFilter.field_B, var12, AccountRequestState.field_b, LobbyTabAndPlayerListState.field_e, 3, 2, Archive.field_j, 3, Archive.field_f);
          NormalMapTextureFilter.field_B = new UiPanel(0L, LobbyTabAndPlayerListState.field_e);
          NormalMapTextureFilter.field_B.field_bb = 1;
          NormalMapTextureFilter.field_B.field_Y = 1;
          NormalMapTextureFilter.field_B.field_Cb = 1;
          NormalMapTextureFilter.field_B.field_Q = var16;
          NormalMapTextureFilter.field_B.field_Bb = var13;
          NormalMapTextureFilter.field_B.field_Gb = 1;
          NormalMapTextureFilter.field_B.field_cb = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "button_mouseheld", true);
          stackIn_22_0 = NormalMapTextureFilter.field_B;
          stackIn_22_1 = (Archive) (param3);
          stackIn_22_2 = "lobby";
          stackIn_22_3 = "button_active";
          stackIn_23_4 = !(param4);
          stackIn_22_0.field_T = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_22_1, stackIn_22_2, stackIn_22_3, stackIn_23_4);
          stackIn_25_0 = NormalMapTextureFilter.field_B;
          stackIn_25_1 = (Archive) (param3);
          stackIn_25_2 = "lobby";
          stackIn_25_3 = "button_disabled";
          stackIn_26_4 = !(param4);
          stackIn_25_0.field_gb = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_25_1, stackIn_25_2, stackIn_25_3, stackIn_26_4);
          NormalMapTextureFilter.field_B.field_O = 1;
          RectangleTexturePrimitive.field_m = new UiPanel(0L, LobbyTabAndPlayerListState.field_e);
          RectangleTexturePrimitive.field_m.field_O = 1;
          stackIn_28_0 = RectangleTexturePrimitive.field_m;
          stackIn_28_1 = (Archive) (param3);
          stackIn_28_2 = "lobby";
          stackIn_28_3 = "tab_inactive";
          stackIn_29_4 = !(param4);
          stackIn_28_0.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_28_1, stackIn_28_2, stackIn_28_3, stackIn_29_4), 202);
          stackIn_31_0 = RectangleTexturePrimitive.field_m;
          stackIn_31_1 = (Archive) (param3);
          stackIn_31_2 = "lobby";
          stackIn_31_3 = "tab_mouseover";
          stackIn_32_4 = !(param4);
          stackIn_31_0.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_31_1, stackIn_31_2, stackIn_31_3, stackIn_32_4), 202);
          RectangleTexturePrimitive.field_m.field_T = var14;
          ArchiveProvider.field_d = new UiPanel(0L, (UiPanel) null);
          ArchiveProvider.field_d.field_Bb = HighscoreSummaryRow.createGradientNineSliceFrame(206, 3, 0, -1, 1856141, 1127256);
          SharedPanelAndClientSettingsResources.field_b = new UiPanel(0L, (UiPanel) null);
          SharedPanelAndClientSettingsResources.field_b.field_Bb = HighscoreSummaryRow.createGradientNineSliceFrame(290, 3, 0, -1, 11579568, 6052956);
          SpriteState.field_u = new UiPanel(0L, var15);
          SpriteState.field_u.field_bb = 1;
          SpriteState.field_u.field_Gb = 1;
          SpriteState.field_u.field_O = 1;
          SpriteState.field_u.field_Y = 1;
          SpriteState.field_u.field_Cb = 1;
          LevelScoreSubmission.field_t = new UiPanel(0L, SpriteState.field_u);
          CachedArchiveSource.field_e = new UiPanel(0L, LobbyTabAndPlayerListState.field_e);
          CachedArchiveSource.field_e.field_Cb = 1;
          CachedArchiveSource.field_e.field_O = 1;
          CachedArchiveSource.field_e.field_Y = 1;
          CachedArchiveSource.field_e.field_Gb = 1;
          CachedArchiveSource.field_e.field_bb = 1;
          YawTransformConfiguration.field_c = new UiPanel(0L, CachedArchiveSource.field_e);
          ChatMenuActions.field_b = new UiPanel(0L, CachedArchiveSource.field_e);
          ByteArrayPoolSupport.field_b = new UiPanel(0L, SpriteState.field_u);
          StartupProgressAndChatButton.field_a = new UiPanel(0L, CachedArchiveSource.field_e);
          LobbyLayoutAndPacketState.field_f = new UiPanel(0L, CachedArchiveSource.field_e);
          GameplayScreen.field_l = new UiPanel(0L, CachedArchiveSource.field_e);
          CachedArchiveSource.field_e.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "smallbutton", true), 202);
          CachedArchiveSource.field_e.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "smallbutton_mouseover", true), 202);
          dupTemp$0 = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "smallbutton_active", true), 202);
          CachedArchiveSource.field_e.field_T = dupTemp$0;
          CachedArchiveSource.field_e.field_cb = dupTemp$0;
          stackIn_34_0 = CachedArchiveSource.field_e;
          stackIn_34_1 = (Archive) (param3);
          stackIn_34_2 = "lobby";
          stackIn_34_3 = "smallbutton_disabled";
          stackIn_35_4 = !(param4);
          stackIn_34_0.field_gb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_34_1, stackIn_34_2, stackIn_34_3, stackIn_35_4), 202);
          LevelScoreSubmission.field_t.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "mediumbutton", true), 202);
          LevelScoreSubmission.field_t.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "mediumbutton_mouseover", true), 202);
          LevelScoreSubmission.field_t.field_cb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "mediumbutton_mouseheld", true), 202);
          SpriteState.field_u.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "bigbutton", true), 202);
          SpriteState.field_u.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "bigbutton_mouseover", true), 202);
          stackIn_37_0 = SpriteState.field_u;
          stackIn_37_1 = (Archive) (param3);
          stackIn_37_2 = "lobby";
          stackIn_37_3 = "bigbutton_mouseheld";
          stackIn_38_4 = !(param4);
          stackIn_37_0.field_cb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_37_1, stackIn_37_2, stackIn_37_3, stackIn_38_4), 202);
          SpriteState.field_u.field_gb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "bigbutton_disabled", true), 202);
          YawTransformConfiguration.field_c.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "greenbutton", true), 202);
          stackIn_40_0 = YawTransformConfiguration.field_c;
          stackIn_40_1 = (Archive) (param3);
          stackIn_40_2 = "lobby";
          stackIn_40_3 = "greenbutton_mouseover";
          stackIn_41_4 = !(param4);
          stackIn_40_0.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_40_1, stackIn_40_2, stackIn_40_3, stackIn_41_4), 202);
          stackIn_43_0 = YawTransformConfiguration.field_c;
          stackIn_43_1 = (Archive) (param3);
          stackIn_43_2 = "lobby";
          stackIn_43_3 = "greenbutton_mouseheld";
          stackIn_44_4 = !(param4);
          stackIn_43_0.field_cb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_43_1, stackIn_43_2, stackIn_43_3, stackIn_44_4), 202);
          ChatMenuActions.field_b.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "redbutton", true), 202);
          ChatMenuActions.field_b.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "redbutton_mouseover", true), 202);
          stackIn_46_0 = ChatMenuActions.field_b;
          stackIn_46_1 = (Archive) (param3);
          stackIn_46_2 = "lobby";
          stackIn_46_3 = "redbutton_mouseheld";
          stackIn_47_4 = !(param4);
          stackIn_46_0.field_cb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_46_1, stackIn_46_2, stackIn_46_3, stackIn_47_4), 202);
          ByteArrayPoolSupport.field_b.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "backbutton", true), 202);
          ByteArrayPoolSupport.field_b.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "backbutton_mouseover", true), 202);
          ByteArrayPoolSupport.field_b.field_cb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "backbutton_mouseheld", true), 202);
          ByteArrayPoolSupport.field_b.field_gb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "backbutton_disabled", true), 202);
          GameplayScreen.field_l.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "gameoptionbutton", true), 202);
          stackIn_49_0 = GameplayScreen.field_l;
          stackIn_49_1 = (Archive) (param3);
          stackIn_49_2 = "lobby";
          stackIn_49_3 = "gameoptionbutton_mouseover";
          stackIn_50_4 = !(param4);
          stackIn_49_0.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_49_1, stackIn_49_2, stackIn_49_3, stackIn_50_4), 202);
          dupTemp$1 = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "gameoptionbutton_active", true), 202);
          GameplayScreen.field_l.field_T = dupTemp$1;
          GameplayScreen.field_l.field_cb = dupTemp$1;
          GameplayScreen.field_l.field_gb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "gameoptionbutton_disabled", true), 202);
          StartupProgressAndChatButton.field_a.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "chatbutton", true), 202);
          StartupProgressAndChatButton.field_a.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "chatbutton_mouseover", true), 202);
          dupTemp$2 = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "chatbutton_active", true), 202);
          StartupProgressAndChatButton.field_a.field_T = dupTemp$2;
          StartupProgressAndChatButton.field_a.field_cb = dupTemp$2;
          stackIn_52_0 = LobbyLayoutAndPacketState.field_f;
          stackIn_52_1 = (Archive) (param3);
          stackIn_52_2 = "lobby";
          stackIn_52_3 = "chatfilterbutton";
          stackIn_53_4 = !(param4);
          stackIn_52_0.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_52_1, stackIn_52_2, stackIn_52_3, stackIn_53_4), 202);
          stackIn_55_0 = LobbyLayoutAndPacketState.field_f;
          stackIn_55_1 = (Archive) (param3);
          stackIn_55_2 = "lobby";
          stackIn_55_3 = "chatfilterbutton_mouseover";
          stackIn_56_4 = !(param4);
          stackIn_55_0.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_55_1, stackIn_55_2, stackIn_55_3, stackIn_56_4), 202);
          dupTemp$3 = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "chatfilterbutton_active", true), 202);
          LobbyLayoutAndPacketState.field_f.field_T = dupTemp$3;
          LobbyLayoutAndPacketState.field_f.field_cb = dupTemp$3;
          stackIn_58_0 = (Archive) (param3);
          stackIn_58_1 = "lobby";
          stackIn_58_2 = "checkbox";
          stackIn_59_3 = !(param4);
          var17 = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_58_0, stackIn_58_1, stackIn_58_2, stackIn_59_3);
          LoopingGameSoundController.field_a = new ToggleOptionWidget(0L, var17[1], var17[0], 1, LobbyTabAndPlayerListState.field_e, (String) null);
          ArchiveTextureSource.field_a = new UiPanel(0L, (UiPanel) null);
          ArchiveTextureSource.field_a.field_Bb = DialogMessagePane.createCenterOnlyFrameSprites(ChatMessage.loadFirstRgbSpriteByName("slideregion", param3, -90, "lobby"), -27140);
          ArchiveTextureSource.field_a.field_Q = DialogMessagePane.createCenterOnlyFrameSprites(ChatMessage.loadFirstRgbSpriteByName("slideregion_mouseover", param3, -95, "lobby"), -27140);
          ArchiveTextureSource.field_a.field_cb = DialogMessagePane.createCenterOnlyFrameSprites(ChatMessage.loadFirstRgbSpriteByName("slideregion_mouseheld", param3, -77, "lobby"), -27140);
          ArchiveTextureSource.field_a.field_gb = DialogMessagePane.createCenterOnlyFrameSprites(ChatMessage.loadFirstRgbSpriteByName("slideregion_disabled", param3, -89, "lobby"), -27140);
          MultiplayerRejectionOverlayState.field_c = new UiPanel(0L, (UiPanel) null);
          MultiplayerRejectionOverlayState.field_c.field_Bb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "dragbar", true), 202);
          stackIn_61_0 = MultiplayerRejectionOverlayState.field_c;
          stackIn_61_1 = (Archive) (param3);
          stackIn_61_2 = "lobby";
          stackIn_61_3 = "dragbar_mouseover";
          stackIn_62_4 = !(param4);
          stackIn_61_0.field_Q = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(stackIn_61_1, stackIn_61_2, stackIn_61_3, stackIn_62_4), 202);
          MultiplayerRejectionOverlayState.field_c.field_cb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "dragbar_mouseheld", true), 202);
          MultiplayerRejectionOverlayState.field_c.field_gb = SpriteSheetLoader.useFullSpriteBounds(SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param3, "lobby", "dragbar_disabled", true), 202);
          MultiplayerStatusMessages.field_e = new UiPanel(0L, (UiPanel) null);
          MultiplayerStatusMessages.field_e.field_Db = ChatMessage.loadFirstRgbSpriteByName("upbutton", param3, -73, "lobby");
          MultiplayerStatusMessages.field_e.field_W = ChatMessage.loadFirstRgbSpriteByName("upbutton_mouseover", param3, -107, "lobby");
          MultiplayerStatusMessages.field_e.field_Ab = ChatMessage.loadFirstRgbSpriteByName("upbutton_mouseheld", param3, -100, "lobby");
          MultiplayerStatusMessages.field_e.field_I = ChatMessage.loadFirstRgbSpriteByName("upbutton_disabled", param3, -80, "lobby");
          SpriteSheetDecoder.field_e = new UiPanel(0L, (UiPanel) null);
          SpriteSheetDecoder.field_e.field_Db = ChatMessage.loadFirstRgbSpriteByName("downbutton", param3, -101, "lobby");
          SpriteSheetDecoder.field_e.field_W = ChatMessage.loadFirstRgbSpriteByName("downbutton_mouseover", param3, -77, "lobby");
          SpriteSheetDecoder.field_e.field_Ab = ChatMessage.loadFirstRgbSpriteByName("downbutton_mouseheld", param3, -114, "lobby");
          SpriteSheetDecoder.field_e.field_I = ChatMessage.loadFirstRgbSpriteByName("downbutton_disabled", param3, -99, "lobby");
          BrickPatternTextureFilter.field_H = new VerticalScrollbar(0L, MultiplayerStatusMessages.field_e, SpriteSheetDecoder.field_e, ArchiveTextureSource.field_a, MultiplayerRejectionOverlayState.field_c);
          MeshRasterAndLobbyResources.field_b = new SocialListPane(0L, (UiPanel) null, LobbyStyleAndMessageResources.field_c, BrickPatternTextureFilter.field_H, CachedArchiveSource.field_e, (String) null, (String) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_66_0 = var5_ref;
          stackIn_66_1 = new StringBuilder().append("t.F(");
          if (param0 == null) {
            stackIn_67_2 = "null";
          } else {
            stackIn_67_2 = "{...}";
          }
          stackIn_69_1 = ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',');
          if (param1 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          stackIn_72_1 = ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',');
          if (param2 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          stackIn_75_1 = ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',');
          if (param3 == null) {
            stackIn_76_2 = "null";
          } else {
            stackIn_76_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_66_0), ((StringBuilder) (Object) stackIn_75_1).append(stackIn_76_2).append(',').append(param4).append(')').toString());
        }
    }

    final DiskArchiveRequest requestWrite(int param0, int param1, SectorCacheStore param2, byte[] param3) {
        DiskArchiveRequest var5 = null;
        RuntimeException var5_ref = null;
        DiskArchiveRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = new DiskArchiveRequest();
          var5.field_B = 2;
          var5.secondaryKey = (long)param1;
          var5.field_u = false;
          var5.field_F = param2;
          if (param0 != -19932) {
            field_i = (String) null;
          }
          var5.field_L = param3;
          this.enqueue(var5, 0);
          stackIn_3_0 = var5;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_6_0 = var5_ref;
          stackIn_6_1 = new StringBuilder().append("t.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    DiskCacheWorker(PlatformTaskDispatcher param0) {
        AsyncRequest var2 = null;
        this.field_e = new DualLinkNodeDeque();
        this.field_d = 0;
        this.field_j = false;
        try {
          var2 = param0.startThread(5, (Runnable) (this), 0);
          while (0 == var2.status) {
            ArrayWidgetContainer.sleepMillis(true, 10L);
          }
          if (var2.status == 2) {
            throw new RuntimeException();
          }
          this.field_h = (Thread) (var2.result);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "t.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_n = "Unable to delete name - system busy";
        field_k = "Clan";
        field_a = 0;
        field_b = 0;
        field_i = "Level select";
        field_f = field_a;
        field_m = null;
        field_g = 49;
    }
}
