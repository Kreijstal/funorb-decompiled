/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiWidget {
    private int field_K;
    static String field_N;
    private Sprite[] field_D;
    private int field_C;
    private Sprite field_I;
    private int field_S;
    private int field_R;
    private int field_P;
    boolean field_F;
    int field_G;
    static String field_H;
    private Sprite field_E;
    static int field_M;
    private Sprite field_Q;
    static String field_J;
    static String field_L;
    private int field_O;

    private final void drawStripeTexture(int param0, Sprite param1, boolean param2, int param3) {
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = Vertigo2.field_L ? 1 : 0;
        try {
          var5_int = this.width + param0;
          HslAdjustmentTextureFilter.setClientRasterClip(param3, var5_int - this.field_I.field_y, param0 + this.field_I.field_y, -30486, param3 + this.height);
          var6 = -this.field_P + param0;
          if (param2) {
            return;
          }
          while (var5_int > var6) {
            param1.draw(var6, param3);
            var6 = var6 + param1.field_y;
          }
          LobbyAndRasterUtilities.restoreRasterState(-28558);
          if (SoftwareRasterizer.field_d <= param0 + this.field_I.field_y) {
            TextLineMetrics.bindSpriteAsRasterTarget(this.field_Q, (byte) -94);
            param1.draw(-this.field_P, 0);
            param1.draw(-this.field_P + 2 * this.field_O, 0);
            this.field_E.drawMultiply(0, 0);
            LobbyAndRasterUtilities.restoreRasterState(-28558);
            this.field_Q.draw(param0, param3);
          }
          if (var5_int - this.field_I.field_y <= SoftwareRasterizer.field_i) {
            TextLineMetrics.bindSpriteAsRasterTarget(this.field_Q, (byte) -94);
            for (var7 = this.field_P + (this.width - this.field_I.field_y); 2 * this.field_O < var7; var7 = var7 - 2 * this.field_O) {
            }
            param1.draw(-var7, 0);
            param1.draw(-var7 + this.field_O * 2, 0);
            this.field_I.drawMultiply(0, 0);
            LobbyAndRasterUtilities.restoreRasterState(-28558);
            this.field_Q.draw(-this.field_I.field_y + var5_int, param3);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("we.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void shutdownClientConnectionAndInput(int param0) {
        FullscreenAndNameEntrySupport.leaveAlternateDisplayFrame((byte) 126);
        if (null != DisplayNameSelectionPanel.field_F) {
          Vertigo2.detachCanvasInputListeners(DisplayNameSelectionPanel.field_F, (byte) -35);
        }
        AchievementLabelsAndKeyboardState.clearKeyboardHandler(76);
        GameOverlayResources.clearSharedMouseHandler((byte) 111);
        DirectByteStorage.closeClientServices(65);
        if (ResignationAndConnectionState.isGameServiceConnectionReady(-27440)) {
          LobbyRoom.field_Wb.writeCipheredByte(1, param0 ^ -1733144137);
          HorizontalGradientTextureFilter.flushGamePacketsAndSendKeepalive(61, 0);
        }
        TileTextureFilter.closeGameServiceSocket((byte) 86);
        if (param0 != -1733144127) {
          StripedProgressWidget.shutdownClientConnectionAndInput(-65);
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_J = null;
        field_N = null;
        field_L = null;
        field_H = null;
    }

    final static int hitTestNoticeOverlayRow(int param0, boolean param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_3_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = Vertigo2.field_L ? 1 : 0;
        try {
          if (!param1) {
            stackIn_3_0 = -5;
            return stackIn_3_0;
          }
          var3_int = 0;
          var4 = TextureMaterialProperties.field_d;
          while (var3_int < MusicPatch.field_y.length) {
            var5 = ClientException.field_f[var3_int];
            if (var5 >= 0) {
              var6 = RadialSelectorWidget.measureSelectedFontTextWidth(120, MusicPatch.field_y[var3_int], true);
              var7 = -(var6 >> 1) + QuickChatAndAccountResources.field_a;
              var4 = var4 + ThreeSliceButtonStyle.field_y;
              if (MusicPatchNode.containsPointInRectangle(TextFieldStyle.field_v + (LoginDialogState.field_h << 1), var4, param0, param2, (byte) 45, -AppletNavigationSupport.field_a + var7, (AppletNavigationSupport.field_a << 1) + var6)) {
                stackIn_10_0 = var5;
                return stackIn_10_0;
              }
              var4 = var4 + ((LoginDialogState.field_h << 1) + ThreeSliceButtonStyle.field_y + TextFieldStyle.field_v);
            } else {
              var4 = var4 + ResignationAndConnectionState.field_a;
            }
            var3_int++;
          }
          stackIn_14_0 = -1;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var3), "we.G(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void initializeAccountInterfaceAssets(Archive param0, boolean param1, byte param2, Archive param3, Archive param4) {
        DisplayMode.field_c = WeightedCacheEntry.createAccountTextValidation(param2 + 7, "");
        DisplayMode.field_c.setValidationResult(0, false);
        if (param2 != -7) {
          return;
        }
        try {
          StripedProgressWidget.loadCommonInterfaceArtwork(param4, param3, param0, (byte) -57);
          LoginMethodPreference.initializeLoginPanel((byte) 44);
          ContactNamePrompt.field_Hb = ScrollableListLayout.field_a;
          ArrayWidgetContainer.field_F = ScrollableListLayout.field_a;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "we.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    private final Sprite createStripeTexture(int param0, int param1, byte param2) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = Vertigo2.field_L ? 1 : 0;
        Sprite var14 = new Sprite(this.field_O * 2, this.height);
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        TextLineMetrics.bindSpriteAsRasterTarget(var14, (byte) -94);
        int var5 = this.height >> 1;
        int var6 = 0;
        if (param2 <= 27) {
          return (Sprite) null;
        }
        while (this.height > var6) {
          var7 = (var6 >> 1) * (-1 + this.field_O * 2) % (2 * this.field_O);
          var8 = param0 & 16711935;
          var9 = param0 & 65280;
          var10 = -var5 + var6;
          var11 = (int)(128.0 * (Math.sqrt((double)(var5 * var5 - var10 * var10)) / (double)var5)) + 128;
          var12 = var11 >= 256 ? var8 | var9 : (-16711936 & var11 * var8 | 16711680 & var9 * var11) >>> 8;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_O, var12);
          SoftwareRasterizer.drawHorizontalLine(-(this.field_O * 2) + var7, var6, this.field_O, var12);
          var8Lifetime1 = 16711935 & param1;
          var9Lifetime1 = param1 & 65280;
          var12Lifetime1 = var11 >= 256 ? var8Lifetime1 | var9Lifetime1 : (16711680 & var11 * var9Lifetime1 | -16711936 & var8Lifetime1 * var11) >>> 8;
          SoftwareRasterizer.drawHorizontalLine(var7 + this.field_O, var6, this.field_O, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(-this.field_O + var7, var6, this.field_O, var12Lifetime1);
          var6++;
        }
        LobbyAndRasterUtilities.restoreRasterState(-28558);
        return var14;
    }

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, param5 >> 1 & 8355711, (16711422 & param6) >> 1);
    }

    final void updatePointer(byte param0, int param1, int param2, UiWidget param3) {
        Sprite discarded$1 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param0 <= 6) {
            discarded$1 = this.createCapMask(-93);
          }
          if (this.field_F) {
            this.field_P = this.field_P + 1;
            if (this.field_O * 2 < this.field_P) {
              this.field_P = this.field_P - 2 * this.field_O;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("we.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final void setBounds(boolean param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshTextures(85);
    }

    private final Sprite createCapMask(int param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var9 = Vertigo2.field_L ? 1 : 0;
        if (param0 != 2) {
          field_H = (String) null;
        }
        int var2 = this.height >> 1;
        Sprite var3 = new Sprite(var2, this.height);
        TextLineMetrics.bindSpriteAsRasterTarget(var3, (byte) -94);
        for (var4 = 0; var4 < this.height; var4++) {
          for (var5 = 0; var2 > var5; var5++) {
            var6 = (double)var5 * (double)var5 / (double)(var4 * (this.height - var4));
            var8 = 1;
            if (var6 < 1.0) {
              var6 = Math.sqrt(-var6 + 1.0);
              var8 = !(1.0 <= var6) ? (int)(255.0 * var6) : 255;
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 8 | var8 | var8 << 16);
          }
        }
        LobbyAndRasterUtilities.restoreRasterState(-28558);
        return var3;
    }

    final void setColours(int param0, int param1, int param2) {
        this.field_R = param2 >> 1 & 8355711;
        this.field_C = param2;
        this.field_S = 8355711 & param0 >> 1;
        if (param1 >= -43) {
          this.field_F = false;
        }
        this.field_K = param0;
        this.refreshTextures(-58);
    }

    final void drawWidget(boolean param0, int param1, int param2, int param3) {
        if (0 != param1) {
          return;
        }
        int var5 = this.x + param2;
        int var6 = this.y + param3;
        this.drawStripeTexture(var5, this.field_D[0], param0, var6);
        if (this.field_G < 65536) {
          HslAdjustmentTextureFilter.setClientRasterClip(var6, var5 + this.width, var5 + (this.field_G * this.width >> 16), -30486, var6 + this.height);
          this.drawStripeTexture(var5, this.field_D[1], false, var6);
          LobbyAndRasterUtilities.restoreRasterState(-28558);
        }
    }

    private final void refreshTextures(int param0) {
        this.field_D = new Sprite[]{this.createStripeTexture(this.field_K, this.field_C, (byte) 100), this.createStripeTexture(this.field_S, this.field_R, (byte) 48)};
        this.field_I = this.createCapMask(2);
        this.field_E = this.field_I.copyMirroredHorizontally();
        this.field_Q = new Sprite(this.height >> 1, this.height);
        int var2 = 6 % ((-7 - param0) / 48);
    }

    private final static void loadCommonInterfaceArtwork(Archive param0, Archive param1, Archive param2, byte param3) {
        Sprite var17 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var19 = null;
        int[][] var16 = null;
        int[][] var7 = null;
        IndexedSprite[] var14 = null;
        int var11_int = 0;
        Sprite var15 = null;
        Sprite var18 = null;
        Sprite var11 = null;
        Sprite var12 = null;
        int var8 = 0;
        int var9 = 0;
        int var13 = Vertigo2.field_L ? 1 : 0;
        int var8Lifetime1;
        int var9Lifetime1;
        try {
          LevelSimulation.field_a = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param1, "commonui", "frame_top", true);
          RasterSpanAndClientResources.field_b = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param1, "commonui", "frame_bottom", true);
          ShapeDrawingTextureFilter.field_y = ChatMessage.loadFirstRgbSpriteByName("jagex_logo_grey", param1, param3 - 38, "commonui");
          QuickChatPhraseDefinition.field_z = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param1, "commonui", "button", true);
          QuickChatPhraseArchive.field_b = BitPacketBuffer.loadSpriteFramesByName("validation", param1, (byte) 34, "commonui");
          if (param3 != -57) {
            field_L = (String) null;
          }
          LevelSelectionList.field_N = (BitmapFont) ((Object) ContentTransitionDialog.loadBitmapFontByName(param1, 12, param0, "commonui", "arezzo12"));
          WeightedCacheEntry.field_x = (BitmapFont) ((Object) ContentTransitionDialog.loadBitmapFontByName(param1, param3 ^ -53, param0, "commonui", "arezzo14"));
          VertexNormalAccumulator.field_a = (BitmapFont) ((Object) ContentTransitionDialog.loadBitmapFontByName(param1, param3 ^ -53, param0, "commonui", "arezzo14bold"));
          var17 = new Sprite(param2.getFileByName("button.gif", "", 0), (java.awt.Component) ((Object) DisplayNameSelectionPanel.field_F));
          HighscoreSummaryRow.loadIndexedSpriteByName(0, "commonui", param1, "dropdown");
          var5 = WidgetWrapper.loadIndexedSpriteGroupByName((byte) -39, "screen_options", "commonui", param1);
          ProxyAuthenticationRequiredException.field_e = new IndexedSprite[4];
          SpriteImageTextureFilter.field_F = new IndexedSprite[4];
          Archive.field_k = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{SpriteImageTextureFilter.field_F, Archive.field_k, ProxyAuthenticationRequiredException.field_e};
          var19 = new int[4][];
          var16 = var19;
          var7 = var16;
          var7[0] = var5[0].field_m;
          for (var8 = 1; var8 < var19.length; var8++) {
            var7[var8] = (int[]) ((Object) var19[0].clone());
          }
          var8Lifetime1 = var5[0].field_n[0];
          var19[2][var8Lifetime1] = 16777215;
          var19[1][var8Lifetime1] = 2394342;
          var19[3][var8Lifetime1] = 4767999;
          for (var9 = 0; var9 < 3; var9++) {
            var14 = var6[var9];
            IndexedSprite[] var10 = var14;
            for (var11_int = 0; var11_int < var14.length; var11_int++) {
              var14[var11_int] = SpriteOffsetsAndLobbyNotice.copyIndexedSpriteWithPalette(var5[var9], var19[var11_int], param3 + 22);
            }
          }
          var9Lifetime1 = var17.field_t;
          DelegatingCanvas.pushRasterState((byte) -123);
          var17.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_e, SoftwareRasterizer.field_j);
          var15 = new Sprite(var9Lifetime1, var9Lifetime1);
          var18 = var15;
          var18.bindAsRenderTarget();
          var17.drawOpaque(0, 0);
          var11 = new Sprite(var9Lifetime1, var9Lifetime1);
          var11.bindAsRenderTarget();
          var17.drawOpaque(-var17.field_y + var9Lifetime1, 0);
          var12 = new Sprite(var17.field_y - var9Lifetime1 * 2, var9Lifetime1);
          var12.bindAsRenderTarget();
          var17.drawOpaque(-var9Lifetime1, 0);
          LobbyAndRasterUtilities.restoreRasterState(-28558);
          QuickChatPhraseDefinition.field_z = new Sprite[]{var15, var12, var11};
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "we.A(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_C = param6;
        this.field_S = param7;
        this.field_O = param4;
        this.field_K = param5;
        this.field_R = param8;
        this.setBounds(false, param0, param1, param3, param2);
    }

    static {
        field_N = "<%0> wants to join";
        field_J = "Add friend";
        field_H = "End level:";
        field_L = "Withdraw request to join <%0>'s game";
    }
}
