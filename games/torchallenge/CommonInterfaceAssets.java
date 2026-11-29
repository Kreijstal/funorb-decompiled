/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CommonInterfaceAssets {
    static Sprite[] field_d;
    static int field_c;
    static String field_a;
    static String field_e;
    static String field_b;

    public static void clearStaticReferences(byte param0) {
        if (param0 < 60) {
          field_d = (Sprite[]) null;
        }
        field_b = null;
        field_a = null;
        field_e = null;
        field_d = null;
    }

    final static void loadCommonInterfaceAssets(ResourceArchive param0, ResourceArchive param1, int param2, ResourceArchive param3) {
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
        int var13 = TorChallenge.field_F ? 1 : 0;
        int var8Lifetime1;
        int var9Lifetime1;
        try {
          SocketArchiveNetworkClient.field_s = SpriteLoader.loadSpriteFramesByName(-128, "frame_top", "commonui", param3);
          AccountInputValue.field_e = SpriteLoader.loadSpriteFramesByName(-127, "frame_bottom", "commonui", param3);
          FieldValidationStatus.field_a = ContactEntry.loadRgbSpriteByName("commonui", "jagex_logo_grey", param3, 0);
          HighscoreQuery.field_v = SpriteLoader.loadSpriteFramesByName(param2 ^ -23127, "button", "commonui", param3);
          BenefitsAndTileCollisionState.field_f = MidiNoteMask.loadRgbOrArgbSpriteFramesByName(param3, "commonui", 0, "validation");
          GameApplet.field_f = (BitmapFont) ((Object) TextLineMetrics.loadBitmapFontByName(param0, "commonui", param3, "arezzo12", 0));
          RasterBuffer.field_g = (BitmapFont) ((Object) TextLineMetrics.loadBitmapFontByName(param0, "commonui", param3, "arezzo14", param2 ^ param2));
          MusicPatchNode.field_H = (BitmapFont) ((Object) TextLineMetrics.loadBitmapFontByName(param0, "commonui", param3, "arezzo14bold", param2 - 23081));
          var17 = new Sprite(param1.getFileByName(-2, "", "button.gif"), (java.awt.Component) ((Object) LabeledWidgetContainer.field_P));
          DiskCacheWorker.loadNamedIndexedSprite(param3, "commonui", (byte) -114, "dropdown");
          var5 = AssetAndAccountSupport.loadNamedIndexedSpriteFrames(32, param3, "screen_options", "commonui");
          LoadingDialogAndSpriteEffects.field_d = new IndexedSprite[4];
          AsyncUrlDownload.field_o = new IndexedSprite[4];
          DelayedGamePacket.field_o = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{LoadingDialogAndSpriteEffects.field_d, AsyncUrlDownload.field_o, DelayedGamePacket.field_o};
          var19 = new int[4][];
          var16 = var19;
          var7 = var16;
          var7[0] = var5[0].field_l;
          for (var8 = 1; var8 < var19.length; var8++) {
            var7[var8] = (int[]) ((Object) var19[0].clone());
          }
          var8Lifetime1 = var5[0].field_k[0];
          var19[2][var8Lifetime1] = 16777215;
          var19[1][var8Lifetime1] = 2394342;
          var19[3][var8Lifetime1] = 4767999;
          for (var9 = 0; var9 < 3; var9++) {
            var14 = var6[var9];
            IndexedSprite[] var10 = var14;
            for (var11_int = 0; var11_int < var14.length; var11_int++) {
              var14[var11_int] = AccountInputValue.copyIndexedSpriteWithPalette(var19[var11_int], TorChallenge.bitwiseXor(param2, -23082), var5[var9]);
            }
          }
          var9Lifetime1 = var17.storedHeight;
          BufferedSocket.pushRasterState((byte) -128);
          var17.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.width, SoftwareRasterizer.height);
          var15 = new Sprite(var9Lifetime1, var9Lifetime1);
          var18 = var15;
          var18.bindAsRenderTarget();
          var17.drawOpaque(0, 0);
          var11 = new Sprite(var9Lifetime1, var9Lifetime1);
          var11.bindAsRenderTarget();
          var17.drawOpaque(var9Lifetime1 - var17.storedWidth, 0);
          var12 = new Sprite(-(2 * var9Lifetime1) + var17.storedWidth, var9Lifetime1);
          var12.bindAsRenderTarget();
          var17.drawOpaque(-var9Lifetime1, 0);
          RasterStateAndInterfaceResources.popRasterState((byte) -9);
          HighscoreQuery.field_v = new Sprite[]{var15, var12, var11};
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "vj.A(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = "Orb points: <%0>";
        field_e = "Change display name";
        field_b = "x";
    }
}
