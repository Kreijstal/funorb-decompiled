/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CommonUiResources {
    static int field_b;
    static int[] field_c;
    static int field_a;
    static int field_d;

    final static void showAccountProgressDialog(String param0, boolean param1, int param2) {
        try {
          AchievementQueueAndOverlayResources.field_g = param1;
          OutlinedTextWidgetRenderer.field_p = true;
          if (param2 != 16777215) {
            PcmStreamMixer var4 = (PcmStreamMixer) null;
            CommonUiResources.initializeStartupLogoResources((ResourceArchive) null, (PcmStreamMixer) null, -27, -28);
          }
          Crc32Table.field_a = new ProgressMessageDialog(DialogAndTextResources.field_c, QuickChatPhraseDefinition.field_p, param0, DirectByteArrayStore.field_e, AchievementQueueAndOverlayResources.field_g);
          DialogAndTextResources.field_c.showDialog(Crc32Table.field_a, (byte) -98);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ca.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void initializeStartupLogoResources(ResourceArchive param0, PcmStreamMixer param1, int param2, int param3) {
        try {
          IntrusiveNodeHashTable.field_b = SecondaryNodeDeque.getConfiguredTickRate(22018) * param2 / 1000;
          ArchiveNetworkClient.loadStartupLogoJingle(-114, param0);
          LogoMeshResources.loadLogoMeshes(-16998, param0);
          DiskArchiveRequest.loadStartupFinalFrameSlices(param0, 0);
          PendingAchievementDataRequest.initializeSpecularTable(260);
          PlayerNameAndInterfaceText.renderStartupLogoGlow((byte) -124);
          MarkerSliderWidget.field_F = param3 - IntrusiveNodeHashTable.field_b;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ca.D(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void loadCommonUiResources(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, int param3) {
        RgbSprite var17 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var19 = null;
        int[][] var16 = null;
        int[][] var7 = null;
        IndexedSprite[] var14 = null;
        int var11_int = 0;
        RgbSprite var15 = null;
        RgbSprite var18 = null;
        RgbSprite var11 = null;
        RgbSprite var12 = null;
        int var8 = 0;
        int var9 = 0;
        int var13 = Main.field_T;
        int var8Lifetime1;
        int var9Lifetime1;
        try {
          RadialSelectorWidget.field_G = ValidationStatusIcon.loadSpriteStripByName("frame_top", param1, "commonui", -13244);
          AchievementProgressRequest.field_k = ValidationStatusIcon.loadSpriteStripByName("frame_bottom", param1, "commonui", param3 + 11944);
          PacketBuffer.field_k = DelegatingCanvas.loadRgbSpriteByName(param3 ^ 25118, "jagex_logo_grey", "commonui", param1);
          ButtonSpritesAndOverlayState.field_c = ValidationStatusIcon.loadSpriteStripByName("button", param1, "commonui", -13244);
          PendingLeaderboardAcknowledgement.field_n = ProxyAuthenticationRequiredException.loadRgbSpritesByName("validation", "commonui", 0, param1);
          MenuThemeAndChatHistory.field_c = (BitmapFont) ((Object) NanoFrameTimer.loadSpriteFontByName("commonui", param2, false, "arezzo12", param1));
          ModalDialogHost.field_C = (BitmapFont) ((Object) NanoFrameTimer.loadSpriteFontByName("commonui", param2, false, "arezzo14", param1));
          QuickChatPhraseDefinition.field_p = (BitmapFont) ((Object) NanoFrameTimer.loadSpriteFontByName("commonui", param2, false, "arezzo14bold", param1));
          var17 = new RgbSprite(param0.getFileByName((byte) 7, "", "button.gif"), (java.awt.Component) ((Object) MarkerSliderRenderer.field_c));
          MenuSelectionState.loadIndexedSpriteByName("dropdown", param1, "commonui", 105);
          var5 = UiWidget.loadIndexedSpriteFramesByName("screen_options", "commonui", (byte) 98, param1);
          PlayerNameAndInterfaceText.field_d = new IndexedSprite[4];
          LeaderboardModeAndSpriteResources.field_b = new IndexedSprite[4];
          LinkButtonRenderer.field_d = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{LinkButtonRenderer.field_d, LeaderboardModeAndSpriteResources.field_b, PlayerNameAndInterfaceText.field_d};
          var19 = new int[4][];
          var16 = var19;
          var7 = var16;
          var7[0] = var5[0].field_j;
          for (var8 = 1; var8 < var19.length; var8++) {
            var7[var8] = (int[]) ((Object) var19[0].clone());
          }
          if (param3 != -25188) {
            field_c = (int[]) null;
          }
          var8Lifetime1 = var5[0].field_i[0];
          var19[2][var8Lifetime1] = 16777215;
          var19[1][var8Lifetime1] = 2394342;
          var19[3][var8Lifetime1] = 4767999;
          for (var9 = 0; var9 < 3; var9++) {
            var14 = var6[var9];
            IndexedSprite[] var10 = var14;
            for (var11_int = 0; var14.length > var11_int; var11_int++) {
              var14[var11_int] = SocketArchiveNetworkClient.copyIndexedSpriteWithPalette(var5[var9], var19[var11_int], -88);
            }
          }
          var9Lifetime1 = var17.field_o;
          CardModelRenderer.pushRasterState(true);
          var17.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_l, SoftwareRasterizer.field_g);
          var15 = new RgbSprite(var9Lifetime1, var9Lifetime1);
          var18 = var15;
          var18.bindAsRenderTarget();
          var17.drawOpaque(0, 0);
          var11 = new RgbSprite(var9Lifetime1, var9Lifetime1);
          var11.bindAsRenderTarget();
          var17.drawOpaque(var9Lifetime1 - var17.field_p, 0);
          var12 = new RgbSprite(-(2 * var9Lifetime1) + var17.field_p, var9Lifetime1);
          var12.bindAsRenderTarget();
          var17.drawOpaque(-var9Lifetime1, 0);
          RasterRestoreAndMusicSupport.popRasterState(14756);
          ButtonSpritesAndOverlayState.field_c = new RgbSprite[]{var15, var12, var11};
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ca.A(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static FrameTimer createGameClock(boolean param0) {
        if (param0) {
          return (FrameTimer) null;
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 <= 126) {
          return;
        }
        field_c = null;
    }

    static {
        field_a = -1;
        field_c = new int[16];
    }
}
