/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SharedInterfaceAssets {
    static String field_a;
    static EmailValidationError field_c;
    static int field_b;
    static boolean field_e;
    static String[] field_d;

    final static void loadCommonInterfaceAssets(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, int param3) {
        Sprite var18 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var20 = null;
        int[][] var17 = null;
        int[][] var7 = null;
        IndexedSprite[] var15 = null;
        int var11_int = 0;
        Sprite var16 = null;
        Sprite var19 = null;
        Sprite var11 = null;
        Sprite var13 = null;
        int var8 = 0;
        int var9 = 0;
        int var14 = MonkeyPuzzle2.field_F ? 1 : 0;
        int var8Lifetime1;
        int var9Lifetime1;
        try {
          HuffmanDecoder.field_a = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "commonui", param1, "frame_top");
          StandardContentDialog.field_Z = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "commonui", param1, "frame_bottom");
          CanvasInputAndNoticeSupport.field_e = SceneDistortionAndSpriteSupport.loadRgbSpriteByName(param1, "jagex_logo_grey", 16711680, "commonui");
          DiscreteSliderWidget.field_C = GuestPlayConfirmationForm.loadRgbSpriteFramesByName(false, "commonui", param1, "button");
          ActiveSoundEffect.field_i = MatchingFieldValidator.loadNamedRgbSpriteFrames("validation", param1, 0, "commonui");
          ClientClockAndRandomSupport.field_c = (BitmapFont) ((Object) GameSocketAndFontSupport.loadCoverageBitmapFontByName("commonui", param0, -103, param1, "arezzo12"));
          ButtonWidget.field_z = (BitmapFont) ((Object) GameSocketAndFontSupport.loadCoverageBitmapFontByName("commonui", param0, -99, param1, "arezzo14"));
          IntrusiveDeque.field_c = (BitmapFont) ((Object) GameSocketAndFontSupport.loadCoverageBitmapFontByName("commonui", param0, -75, param1, "arezzo14bold"));
          var18 = new Sprite(param2.getFileByName("", "button.gif", -128), (java.awt.Component) ((Object) IntHashTable.field_e));
          PasswordValidator.loadFirstIndexedSpriteByName("commonui", param1, (byte) 118, "dropdown");
          var5 = DiskCacheWorker.loadIndexedSpriteFramesByName("commonui", "screen_options", param1, false);
          ClientNoticeAndLevelHeaderSupport.field_d = new IndexedSprite[4];
          DropTargetWidgetContainer.field_D = new IndexedSprite[4];
          NoticeLayoutAndBrowserLinks.field_a = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{ClientNoticeAndLevelHeaderSupport.field_d, NoticeLayoutAndBrowserLinks.field_a, DropTargetWidgetContainer.field_D};
          var20 = new int[4][];
          var17 = var20;
          var7 = var17;
          var7[0] = var5[0].field_m;
          for (var8 = 1; var8 < var20.length; var8++) {
            var7[var8] = (int[]) ((Object) var20[0].clone());
          }
          var8Lifetime1 = var5[0].field_n[0];
          var20[2][var8Lifetime1] = 16777215;
          var20[1][var8Lifetime1] = 2394342;
          var20[3][var8Lifetime1] = 4767999;
          for (var9 = 0; 3 > var9; var9++) {
            var15 = var6[var9];
            IndexedSprite[] var10 = var15;
            for (var11_int = 0; var11_int < var15.length; var11_int++) {
              var15[var11_int] = GameAssetsAndSpriteSupport.copyIndexedSpriteWithPalette(var5[var9], true, var20[var11_int]);
            }
          }
          var9Lifetime1 = var18.field_j;
          RasterStateSupport.pushRasterState((byte) 34);
          var18.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_h, SoftwareRasterizer.field_g);
          var16 = new Sprite(var9Lifetime1, var9Lifetime1);
          var19 = var16;
          var19.bindAsRenderTarget();
          var18.drawOpaque(0, 0);
          int var12 = 16 % ((param3 - 39) / 53);
          var11 = new Sprite(var9Lifetime1, var9Lifetime1);
          var11.bindAsRenderTarget();
          var18.drawOpaque(-var18.field_k + var9Lifetime1, 0);
          var13 = new Sprite(-(var9Lifetime1 * 2) + var18.field_k, var9Lifetime1);
          var13.bindAsRenderTarget();
          var18.drawOpaque(-var9Lifetime1, 0);
          RasterRestoreAndSpriteSupport.popRasterState(653);
          DiscreteSliderWidget.field_C = new Sprite[]{var16, var13, var11};
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "lh.D(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static AccountServiceResult createAccountErrorResult(boolean param0, String param1, int param2) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new AccountServiceResult(false);
          var3.statusCode = param2;
          var3.message = param1;
          if (!param0) {
            field_e = false;
          }
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("lh.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    final static String readIncomingSessionCookie(byte param0) {
        if (param0 > -93) {
          field_b = 46;
        }
        return MonkeyPuzzle2.field_D.readString(-1);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          field_c = (EmailValidationError) null;
        }
        field_c = null;
        field_a = null;
        field_d = null;
    }

    static {
        field_a = "Discard";
        field_c = new EmailValidationError();
        field_d = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
    }
}
