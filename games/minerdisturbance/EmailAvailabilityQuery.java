/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailAvailabilityQuery {
    static int field_b;
    private boolean field_a;
    static String field_e;
    private boolean field_d;
    private String field_c;

    final static void loadSharedInterfaceAssets(ResourceArchive param0, ResourceArchive param1, byte param2, ResourceArchive param3) {
        IndexedSprite[] var14 = null;
        int var11_int = 0;
        int var8 = 0;
        int var9 = 0;
        int var13 = MinerDisturbance.field_ab;
        int var8Lifetime1;
        int var9Lifetime1;
        DisplayMode.field_e = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("frame_top", param0, "commonui", (byte) 126);
        PlaceBonesEditorTool.field_d = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("frame_bottom", param0, "commonui", (byte) 118);
        ClientStartupState.field_a = DelayedGamePacket.loadNamedRgbSprite("jagex_logo_grey", param2 - 29571, "commonui", param0);
        FullscreenNoticeType.field_a = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("button", param0, "commonui", (byte) 109);
        AccountServiceResult.field_g = NamedSpriteLoader.loadNamedRgbOrArgbSpriteFrames("validation", param0, 10, "commonui");
        AchievementSubmission.field_q = (BitmapFont) ((Object) EmailLoginCredentials.loadNamedCoverageBitmapFont(param3, (byte) 125, "commonui", "arezzo12", param0));
        FinishEditingAction.field_d = (BitmapFont) ((Object) EmailLoginCredentials.loadNamedCoverageBitmapFont(param3, (byte) 125, "commonui", "arezzo14", param0));
        Bzip2State.field_g = (BitmapFont) ((Object) EmailLoginCredentials.loadNamedCoverageBitmapFont(param3, (byte) 125, "commonui", "arezzo14bold", param0));
        Sprite var17 = new Sprite(param1.getFileByName("", param2 ^ 18, "button.gif"), (java.awt.Component) ((Object) GameCanvasState.field_c));
        SoftwareMesh.loadNamedIndexedSprite("commonui", param0, "dropdown", (byte) -77);
        IndexedSprite[] var5 = PlaceGoldOreEditorTool.loadNamedIndexedSpriteFrames("screen_options", "commonui", param0, 1);
        DequeWidgetContainer.field_F = new IndexedSprite[4];
        AccountConnectionResources.field_f = new IndexedSprite[4];
        MineEquipmentState.field_c = new IndexedSprite[4];
        IndexedSprite[][] var6 = new IndexedSprite[][]{DequeWidgetContainer.field_F, AccountConnectionResources.field_f, MineEquipmentState.field_c};
        int[][] var19 = new int[4][];
        int[][] var16 = var19;
        int[][] var7 = var16;
        var7[0] = var5[0].field_n;
        for (var8 = 1; var8 < var19.length; var8++) {
          var7[var8] = (int[]) ((Object) var19[0].clone());
        }
        var8Lifetime1 = var5[0].field_m[0];
        var19[2][var8Lifetime1] = 16777215;
        var19[1][var8Lifetime1] = 2394342;
        var19[3][var8Lifetime1] = 4767999;
        for (var9 = 0; 3 > var9; var9++) {
          var14 = var6[var9];
          IndexedSprite[] var10 = var14;
          for (var11_int = 0; var14.length > var11_int; var11_int++) {
            var14[var11_int] = AwtRasterBuffer.copyIndexedSpriteWithPalette(var5[var9], (byte) -114, var19[var11_int]);
          }
        }
        var9Lifetime1 = var17.field_C;
        CheckboxWidget.pushRasterTarget((byte) -15);
        var17.bindAsRenderTarget();
        SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_g, SoftwareRasterizer.field_c);
        Sprite var15 = new Sprite(var9Lifetime1, var9Lifetime1);
        Sprite var18 = var15;
        var18.bindAsRenderTarget();
        var17.drawOpaque(0, 0);
        Sprite var11 = new Sprite(var9Lifetime1, var9Lifetime1);
        var11.bindAsRenderTarget();
        var17.drawOpaque(-var17.field_y + var9Lifetime1, 0);
        Sprite var12 = new Sprite(-(var9Lifetime1 * 2) + var17.field_y, var9Lifetime1);
        var12.bindAsRenderTarget();
        var17.drawOpaque(-var9Lifetime1, 0);
        PlaceEffluviumOreEditorTool.popRasterTarget(true);
        if (param2 != 18) {
          return;
        }
        try {
          FullscreenNoticeType.field_a = new Sprite[]{var15, var12, var11};
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "jf.D(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -42) {
          field_e = (String) null;
        }
        field_e = null;
    }

    final boolean isComplete(int param0) {
        if (param0 != 0) {
          return false;
        }
        return this.field_d;
    }

    final String getRequestedEmail(boolean param0) {
        if (param0) {
          return (String) null;
        }
        return this.field_c;
    }

    final void setAvailabilityResult(boolean param0, boolean param1) {
        if (param0) {
          this.isComplete(-52);
        }
        this.field_d = true;
        this.field_a = param1 ? true : false;
    }

    final static int findFreeMineEntitySlot(byte param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_3_0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_11_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = MinerDisturbance.field_ab;
        try {
          if (param0 <= 48) {
            stackIn_3_0 = -28;
            return stackIn_3_0;
          }
          var1_int = 0;
          while (true) {
            if (var1_int >= 1000) {
              stackIn_11_0 = 0;
              return stackIn_11_0;
            }
            if (SocketArchiveNetworkClient.field_p[var1_int] != null) {
              var1_int++;
              continue;
            }
            break;
          }
          stackIn_8_0 = var1_int;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "jf.B(" + param0 + ')');
        }
    }

    EmailAvailabilityQuery(String param0) {
        this.field_a = false;
        this.field_d = false;
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "jf.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isEmailAvailable(int param0) {
        if (param0 >= -98) {
          field_b = 65;
        }
        return this.field_a;
    }

    static {
        field_e = "Prev";
    }
}
