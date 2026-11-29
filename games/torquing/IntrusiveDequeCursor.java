/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveDequeCursor {
    static int field_c;
    static double[] field_d;
    private IntrusiveDeque field_a;
    private IntrusiveNode field_b;
    static String field_e;

    final IntrusiveNode beginBackward(byte param0) {
        IntrusiveNode var2 = this.field_a.sentinel.previous;
        if (param0 < 21) {
          field_d = (double[]) null;
        }
        if (this.field_a.sentinel == var2) {
          this.field_b = null;
          return null;
        }
        this.field_b = var2.previous;
        return var2;
    }

    final IntrusiveNode beginBackwardAt(int param0, IntrusiveNode param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_7_0 = null;
        IntrusiveNode stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != null) {
            var3 = param1;
          } else {
            var3 = this.field_a.sentinel.previous;
          }
          if (param0 != 13771) {
            this.beginForward(-112);
          }
          if (this.field_a.sentinel != var3) {
            this.field_b = var3.previous;
            stackIn_9_0 = var3;
            return stackIn_9_0;
          }
          this.field_b = null;
          stackIn_7_0 = null;
          return (IntrusiveNode) (stackIn_7_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("re.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void setTextureSamplingDimensions(int param0, int param1, int param2) {
        int var3_int = 0;
        int var4 = 0;
        ResourceArchive var5 = null;
        int var6 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var3_intLifetime1;
        var4 = Torquing.field_u;
        try {
          if (AccountValidationSupport.field_c != param2) {
            IntrusiveNode.field_b = new int[param2];
            for (var3_int = 0; var3_int < param2; var3_int++) {
              IntrusiveNode.field_b[var3_int] = (var3_int << 12) / param2;
            }
            AccountValidationSupport.field_c = param2;
            SingleChildWidgetContainer.field_A = param2 - 1;
            LocalizedTextFormatter.field_b = param2 * 32;
          }
          if (param0 != MatchingFieldValidator.field_o) {
            if (AccountValidationSupport.field_c != param0) {
              ByteStorage.field_a = new int[param0];
              var6 = 0;
              var3_intLifetime1 = var6;
              while (var6 < param0) {
                ByteStorage.field_a[var6] = (var6 << 12) / param0;
                var6++;
              }
            } else {
              ByteStorage.field_a = IntrusiveNode.field_b;
            }
            MatchingFieldValidator.field_o = param0;
            NameSuggestionsPanel.field_I = param0 - 1;
          }
          if (param1 != 0) {
            var5 = (ResourceArchive) null;
            IntrusiveDequeCursor.loadSharedDialogArtwork((ResourceArchive) null, false, (ResourceArchive) null, (ResourceArchive) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var3), "re.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void loadSharedDialogArtwork(ResourceArchive param0, boolean param1, ResourceArchive param2, ResourceArchive param3) {
        int var11_int = 0;
        String stackIn_3_0 = null;
        ResourceArchive stackIn_3_1 = null;
        ResourceArchive stackIn_3_2 = null;
        boolean stackIn_4_3 = false;
        String stackIn_6_0 = null;
        ResourceArchive stackIn_6_1 = null;
        ResourceArchive stackIn_6_2 = null;
        boolean stackIn_7_3 = false;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var7 = null;
        int var8 = 0;
        int var9 = 0;
        IndexedSprite[] var10 = null;
        Sprite var11 = null;
        Sprite var12 = null;
        int var13 = 0;
        IndexedSprite[] var14 = null;
        Sprite var15 = null;
        int[][] var16 = null;
        Sprite var17 = null;
        Sprite var18 = null;
        int[][] var19 = null;
        int var8Lifetime1;
        int var9Lifetime1;
        var13 = Torquing.field_u;
        try {
          FullscreenNoticeType.field_b = SectorCacheStore.loadRgbSpriteFramesByName("frame_top", -1, "commonui", param3);
          ArchiveLoadProgress.field_i = SectorCacheStore.loadRgbSpriteFramesByName("frame_bottom", -1, "commonui", param3);
          ArchiveLoadStage.field_h = ProgressMessageDialog.loadRgbSpriteByName(param3, "commonui", "jagex_logo_grey", 114);
          TranslucentSpriteLayer.field_g = SectorCacheStore.loadRgbSpriteFramesByName("button", -1, "commonui", param3);
          AlternateUsernameLoginCredentials.field_h = ContactImpulseSolver.loadRgbOrArgbSpriteFramesByName(0, param3, "validation", "commonui");
          stackIn_3_0 = "commonui";
          stackIn_3_1 = (ResourceArchive) (param3);
          stackIn_3_2 = (ResourceArchive) (param0);
          stackIn_4_3 = !(param1);
          ProgressDialog.field_R = (BitmapFont) ((Object) DialogHostState.loadFontByName(stackIn_3_0, stackIn_3_1, stackIn_3_2, stackIn_4_3, "arezzo12"));
          TranslucentSpriteLayer.field_e = (BitmapFont) ((Object) DialogHostState.loadFontByName("commonui", param3, param0, false, "arezzo14"));
          stackIn_6_0 = "commonui";
          stackIn_6_1 = (ResourceArchive) (param3);
          stackIn_6_2 = (ResourceArchive) (param0);
          stackIn_7_3 = !(param1);
          LoginPanel.field_E = (BitmapFont) ((Object) DialogHostState.loadFontByName(stackIn_6_0, stackIn_6_1, stackIn_6_2, stackIn_7_3, "arezzo14bold"));
          if (!param1) {
            field_c = 47;
          }
          var17 = new Sprite(param2.getFileByName(-126, "", "button.gif"), (java.awt.Component) ((Object) QuickChatParameterKind.field_d));
          DelegatingCanvas.loadIndexedSpriteByName("dropdown", 31094, param3, "commonui");
          var5 = AppletContextSupport.loadIndexedSpritesByName(param3, -126, "commonui", "screen_options");
          MenuAndRankingLayout.field_c = new IndexedSprite[4];
          ShapeRasterTextureOperation.field_s = new IndexedSprite[4];
          ChecksummedPayloadRequest.field_l = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{ChecksummedPayloadRequest.field_l, ShapeRasterTextureOperation.field_s, MenuAndRankingLayout.field_c};
          var19 = new int[4][];
          var16 = var19;
          var7 = var16;
          var7[0] = var5[0].field_k;
          for (var8 = 1; var19.length > var8; var8++) {
            var7[var8] = (int[]) ((Object) var19[0].clone());
          }
          var8Lifetime1 = var5[0].field_l[0];
          var19[2][var8Lifetime1] = 16777215;
          var19[1][var8Lifetime1] = 2394342;
          var19[3][var8Lifetime1] = 4767999;
          for (var9 = 0; var9 < 3; var9++) {
            var14 = var6[var9];
            var10 = var14;
            for (var11_int = 0; var11_int < var14.length; var11_int++) {
              var14[var11_int] = FullscreenFrameSupport.copyIndexedSpriteWithPalette(var5[var9], var19[var11_int], 0);
            }
          }
          var9Lifetime1 = var17.field_t;
          EmailValidationError.pushRasterState((byte) -95);
          var17.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_j, SoftwareRasterizer.field_d);
          var15 = new Sprite(var9Lifetime1, var9Lifetime1);
          var18 = var15;
          var18.bindAsRenderTarget();
          var17.drawOpaque(0, 0);
          var11 = new Sprite(var9Lifetime1, var9Lifetime1);
          var11.bindAsRenderTarget();
          var17.drawOpaque(-var17.field_s + var9Lifetime1, 0);
          var12 = new Sprite(var17.field_s - var9Lifetime1 * 2, var9Lifetime1);
          var12.bindAsRenderTarget();
          var17.drawOpaque(-var9Lifetime1, 0);
          RasterStateSupport.popRasterState(125);
          TranslucentSpriteLayer.field_g = new Sprite[]{var15, var12, var11};
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_22_0 = var4;
          stackIn_22_1 = new StringBuilder().append("re.F(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',');
          if (param3 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(')').toString());
        }
    }

    final IntrusiveNode nextForward(boolean param0) {
        if (!param0) {
          return (IntrusiveNode) null;
        }
        IntrusiveNode var2 = this.field_b;
        if (this.field_a.sentinel == var2) {
          this.field_b = null;
          return null;
        }
        this.field_b = var2.next;
        return var2;
    }

    final IntrusiveNode beginForward(int param0) {
        IntrusiveNode var2 = this.field_a.sentinel.next;
        if (this.field_a.sentinel == var2) {
          this.field_b = null;
          return null;
        }
        if (param0 != 17514) {
          this.beginBackward((byte) 73);
        }
        this.field_b = var2.next;
        return var2;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 != 21007) {
          return;
        }
        field_e = null;
    }

    final IntrusiveNode nextBackward(boolean param0) {
        IntrusiveNode var2 = this.field_b;
        if (this.field_a.sentinel == var2) {
          this.field_b = null;
          return null;
        }
        this.field_b = var2.previous;
        if (!param0) {
          this.nextForward(true);
        }
        return var2;
    }

    final IntrusiveNode beginForwardAt(IntrusiveNode param0, int param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_5_0 = null;
        IntrusiveNode stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            var3 = this.field_a.sentinel.next;
          } else {
            var3 = param0;
          }
          if (this.field_a.sentinel == var3) {
            this.field_b = null;
            stackIn_5_0 = null;
            return (IntrusiveNode) (stackIn_5_0);
          }
          this.field_b = var3.next;
          if (param1 != -27392) {
            IntrusiveDequeCursor.setTextureSamplingDimensions(7, 38, 13);
          }
          stackIn_9_0 = var3;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("re.I(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    IntrusiveDequeCursor(IntrusiveDeque param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "re.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static int countSetBits(int param0, int param1) {
        param1 = ((param1 & -1431655766) >>> 1) + (1431655765 & param1);
        param1 = (-1288490189 & param1 >>> 2) + (858993459 & param1);
        param1 = (param1 >>> 4) + param1 & param0;
        param1 = param1 + (param1 >>> 8);
        param1 = param1 + (param1 >>> 16);
        return param1 & 255;
    }

    final static void drawAccountOverlay(boolean param0, boolean param1, boolean param2) {
        if (param1) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_j, SoftwareRasterizer.field_d, 0, 192);
        } else {
          SoftwareRasterizer.clearRaster();
        }
        DirectByteStorage.drawAccountDialogLayers(param1, -127);
        if (!param0) {
          field_d = (double[]) null;
        }
    }

    static {
        field_c = 0;
        field_d = new double[]{0.0, 80.0, 0.0};
    }
}
