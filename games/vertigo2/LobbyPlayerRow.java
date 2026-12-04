/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyPlayerRow extends UiPanel {
    int field_Kb;
    int field_Ib;
    UiPanel field_Lb;
    static String field_ac;
    boolean field_Ob;
    boolean field_Yb;
    String field_Wb;
    UiPanel field_Sb;
    UiPanel field_Nb;
    String field_bc;
    int field_Ub;
    static String field_Vb;
    long field_Jb;
    static PendingIntegerArrayRequest field_Xb;
    UiPanel field_Qb;
    boolean field_Zb;
    UiPanel field_Tb;
    int field_Hb;
    int field_Mb;
    int field_Rb;
    long field_Pb;

    final boolean isUnlinkedLobbyPlayer(int param0) {
        if (param0 != 15) {
          this.field_Nb = (UiPanel) null;
        }
        return !this.isSecondaryLinked(param0 - 109) ? true : false;
    }

    LobbyPlayerRow(String param0, String param1, long param2) {
        super(0L, (UiPanel) null);
        CharSequence var6 = null;
        try {
          this.field_Wb = param1;
          this.field_Pb = param2;
          this.field_bc = param0;
          var6 = (CharSequence) ((Object) this.field_bc);
          PlayerNameAndMenuSupport.normalizePlayerName(var6, 320);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "bs.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void fillClippedBorderedRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var7_int = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var17 = 0;
        int[] var21 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int var15Lifetime1;
        int var15Lifetime2;
        var17 = Vertigo2.field_L ? 1 : 0;
        try {
          var11 = TextHotspotBounds.clampToRange((byte) -14, WidgetContainer.field_D, param5, LobbyStyleAndMessageResources.field_e);
          var12 = TextHotspotBounds.clampToRange((byte) -14, WidgetContainer.field_D, param3, LobbyStyleAndMessageResources.field_e);
          var13 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param4, CanvasInputAndMusicPatchSupport.field_e);
          var14 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param1, CanvasInputAndMusicPatchSupport.field_e);
          if (param6 != 0) {
            return;
          }
          var7_int = TextHotspotBounds.clampToRange((byte) -14, WidgetContainer.field_D, param5 + param0, LobbyStyleAndMessageResources.field_e);
          var8 = TextHotspotBounds.clampToRange((byte) -14, WidgetContainer.field_D, param3 - param0, LobbyStyleAndMessageResources.field_e);
          for (var15 = var11; var15 < var7_int; var15++) {
            RasterSpanAndClientResources.fillRasterSpan(-121, var13, HighscoreSummaryRow.field_e[var15], var14, param2);
          }
          for (var15Lifetime1 = var12; var8 < var15Lifetime1; var15Lifetime1--) {
            RasterSpanAndClientResources.fillRasterSpan(param6 - 126, var13, HighscoreSummaryRow.field_e[var15Lifetime1], var14, param2);
          }
          var9 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, param4 + param0, CanvasInputAndMusicPatchSupport.field_e);
          var10 = TextHotspotBounds.clampToRange((byte) -14, BitAndTextureDimensions.field_a, -param0 + param1, CanvasInputAndMusicPatchSupport.field_e);
          for (var15Lifetime2 = var7_int; var15Lifetime2 <= var8; var15Lifetime2++) {
            var21 = HighscoreSummaryRow.field_e[var15Lifetime2];
            RasterSpanAndClientResources.fillRasterSpan(param6 - 105, var13, var21, var9, param2);
            RasterSpanAndClientResources.fillRasterSpan(-84, var10, var21, var14, param2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var7), "bs.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final boolean comesBeforeLobbyPlayer(LobbyPlayerRow param0, boolean param1) {
        RuntimeException var3 = null;
        int stackIn_5_0 = 0;
        int stackIn_8_1 = 0;
        boolean stackIn_11_0 = false;
        boolean stackIn_14_0 = false;
        int stackIn_15_1 = 0;
        boolean stackIn_17_0 = false;
        boolean stackIn_21_0 = false;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            this.field_Tb = (UiPanel) null;
          }
          stackIn_5_0 = (this.field_Ob) ? 0 : 1;
          if (param0.field_Ob) {
            stackIn_8_1 = 0;
          } else {
            stackIn_8_1 = 1;
          }
          if (stackIn_5_0 != stackIn_8_1) {
            stackIn_11_0 = this.field_Ob;
            return stackIn_11_0;
          }
          stackIn_14_0 = param0.field_Yb;
          if (this.field_Yb) {
            stackIn_15_1 = 0;
          } else {
            stackIn_15_1 = 1;
          }
          if ((stackIn_14_0 ? 1 : 0) != stackIn_15_1) {
            stackIn_21_0 = !(this.field_Jb >= param0.field_Jb);
            return stackIn_21_0;
          }
          stackIn_17_0 = this.field_Yb;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_24_0 = var3;
          stackIn_24_1 = new StringBuilder().append("bs.G(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearSharedPanelAndLabels(byte param0) {
        field_Xb = null;
        if (param0 < 62) {
          LobbyPlayerRow.renderStartupLogoGlow((byte) 14);
        }
        field_Vb = null;
        field_ac = null;
    }

    final static void renderStartupLogoGlow(byte param0) {
        Sprite var1 = null;
        Sprite var2 = null;
        int var3 = 0;
        int var4 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 != -12) {
            LobbyPlayerRow.clearSharedPanelAndLabels((byte) 18);
          }
          var1 = new Sprite(540, 140);
          TextLineMetrics.bindSpriteAsRasterTarget(var1, (byte) -94);
          TriangleRasterizer.useRasterClip();
          SoftwareRasterizer.clearRaster();
          BumpLightingTextureFilter.field_F = 0;
          NormalMapTextureFilter.renderStartupLogoMeshes(-105);
          var2 = var1.copy();
          for (var3 = 0; var3 < 15; var3++) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          EllipseTexturePrimitive.field_h.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          LobbyAndRasterUtilities.restoreRasterState(-28558);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "bs.D(" + param0 + ')');
        }
    }

    final static void initializeSocialListPanels(Archive param0, int param1) {
        UiPanel var3 = null;
        UiPanel var4 = null;
        try {
          RectangleTexturePrimitive.field_q = ChatMessage.loadFirstRgbSpriteByName("display_name_changed", param0, -99, "basic");
          ExternalTextureFilter.field_D = new SocialListPane(0L, MeshRasterAndLobbyResources.field_b, StripedProgressWidget.field_J, CampaignProgressUpdate.field_o);
          RadialSelectorWidget.field_O = new SocialListPane(0L, MeshRasterAndLobbyResources.field_b, RichTextLayout.field_s, ClampTextureFilter.field_B);
          EmailAndPasswordLoginRequest.field_g = new UiPanel(0L, (UiPanel) null);
          IterableNodeHashTable.field_a = new UiPanel(0L, AccountRequestState.field_b);
          IterableNodeHashTable.field_a.field_O = 1;
          int var2_int = -113 % ((param1 - 32) / 50);
          LevelTile.field_q = new UiPanel(0L, MidiPcmStream.field_t, LevelCompletionAndScoreResources.field_c);
          DefaultTextWidgetRenderer.field_f = new UiPanel(0L, MouseInputHandler.field_a, BlastDebrisBatch.field_i);
          PlayerAvatarRenderer.field_k = new UiPanel(0L, LobbyTabAndPlayerListState.field_e);
          EmailAndPasswordLoginRequest.field_g.addChildWidget(IterableNodeHashTable.field_a, 118);
          EmailAndPasswordLoginRequest.field_g.addChildWidget(LevelTile.field_q, 127);
          EmailAndPasswordLoginRequest.field_g.addChildWidget(DefaultTextWidgetRenderer.field_f, 127);
          EmailAndPasswordLoginRequest.field_g.addChildWidget(ExternalTextureFilter.field_D, 118);
          EmailAndPasswordLoginRequest.field_g.addChildWidget(PlayerAvatarRenderer.field_k, 118);
          ExternalTextureFilter.field_D.field_Lb.field_Lb.inheritDefinedStyleProperties(AccountRequestState.field_b, -34);
          ExternalTextureFilter.field_D.field_Lb.field_Lb.field_ab = 1;
          var3 = ExternalTextureFilter.field_D.field_Lb.field_Lb;
          var3.field_O = 1;
          RadialSelectorWidget.field_O.field_Lb.field_Lb.inheritDefinedStyleProperties(AccountRequestState.field_b, -114);
          var4 = RadialSelectorWidget.field_O.field_Lb.field_Lb;
          RadialSelectorWidget.field_O.field_Lb.field_Lb.field_ab = 1;
          var4.field_O = 1;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "bs.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void setLobbyPlayerNames(int param0, String param1, String param2) {
        CharSequence var5 = null;
        try {
          if (param0 != 1) {
            LobbyPlayerRow.sendSpectateGameRequest(6, (byte) -63, 124);
          }
          this.field_Wb = param1;
          this.field_bc = param2;
          var5 = (CharSequence) ((Object) this.field_bc);
          PlayerNameAndMenuSupport.normalizePlayerName(var5, 320);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "bs.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void sendSpectateGameRequest(int param0, byte param1, int param2) {
        BitPacketBuffer var3 = LobbyRoom.field_Wb;
        var3.writeCipheredByte(param0, param1 ^ -89);
        if (param1 != -47) {
          return;
        }
        var3.writeByte(3, 105);
        var3.writeByte(10, -114);
        var3.writeShort(param2, param1 ^ 1752);
    }

    static {
        field_ac = "Reject";
        field_Vb = "Time watching:";
    }
}
