/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogFrameAndLogoTiming {
    static double field_b;
    static int[] field_d;
    static PowerupType field_a;
    static int field_c;
    static int field_e;

    final static void setMenuCenter(int param0, byte param1, int param2) {
        GameApplet.field_c = param2;
        int var3 = -34 % ((-3 - param1) / 60);
        CharacterEncodingAndFrameState.field_b = param0;
    }

    final static boolean isGameSessionConnected(byte param0) {
        ResourceArchive var2;
        boolean stackIn_6_0 = false;
        if (param0 != 57) {
          var2 = (ResourceArchive) null;
          DialogFrameAndLogoTiming.loadCommonUiResources((ResourceArchive) null, (ResourceArchive) null, (byte) 66, (ResourceArchive) null);
        }
        stackIn_6_0 = (null != StartupAndTriangleRenderingSupport.field_b) && (BossMusicAndConnectionState.field_c == IncomingChatAndAccountDialog.field_a);
        return stackIn_6_0;
    }

    public static void resetStaticState(int param0) {
        field_a = null;
        field_d = null;
        if (param0 != 20811) {
          field_c = -128;
        }
    }

    final static void loadCommonUiResources(ResourceArchive param0, ResourceArchive param1, byte param2, ResourceArchive param3) {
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
        Sprite var12 = null;
        int var8 = 0;
        int var9 = 0;
        int var14 = StarCannon.field_A;
        int var8Lifetime1;
        int var9Lifetime1;
        try {
          DelayedPcmStream.field_o = SecondaryNodeDequeIterator.loadNamedSpriteFrames("frame_top", 112, "commonui", param3);
          ArchiveProvider.field_e = SecondaryNodeDequeIterator.loadNamedSpriteFrames("frame_bottom", 122, "commonui", param3);
          DisplayMode.field_g = DequeWidgetContainer.loadNamedSprite("commonui", 63, "jagex_logo_grey", param3);
          CachedArchiveSource.field_r = SecondaryNodeDequeIterator.loadNamedSpriteFrames("button", 94, "commonui", param3);
          FrameTimer.field_g = PendingAchievementSubmission.loadRgbSpriteFramesByName(-990, "commonui", param3, "validation");
          LogoMeshAndSoftwareDrawing.field_b = (BitmapFont) ((Object) NodeHashTableWithCursor.loadNamedBitmapFont(param3, "commonui", true, "arezzo12", param1));
          LogoMeshAndSoftwareDrawing.field_c = (BitmapFont) ((Object) NodeHashTableWithCursor.loadNamedBitmapFont(param3, "commonui", true, "arezzo14", param1));
          AwtRasterBuffer.field_a = (BitmapFont) ((Object) NodeHashTableWithCursor.loadNamedBitmapFont(param3, "commonui", true, "arezzo14bold", param1));
          var18 = new Sprite(param0.getFileByName("button.gif", (byte) -95, ""), (java.awt.Component) ((Object) DialogMessagePane.field_E));
          PowerupType.loadNamedIndexedSprite(param3, "commonui", "dropdown", false);
          var5 = IndexedSpriteLoadingAndMenuGraphics.loadIndexedSpriteFramesByName(param3, "screen_options", "commonui", false);
          SpriteBackedWidgetStyle.field_e = new IndexedSprite[4];
          StatefulWidgetTheme.field_u = new IndexedSprite[4];
          PendingAchievementStatusRequest.field_i = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{SpriteBackedWidgetStyle.field_e, PendingAchievementStatusRequest.field_i, StatefulWidgetTheme.field_u};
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
          for (var9 = 0; var9 < 3; var9++) {
            var15 = var6[var9];
            IndexedSprite[] var10 = var15;
            for (var11_int = 0; var11_int < var15.length; var11_int++) {
              var15[var11_int] = GzipDecompressor.copyIndexedSpriteWithPalette((byte) -106, var5[var9], var20[var11_int]);
            }
          }
          var9Lifetime1 = var18.field_v;
          LoginAccountCreationResources.pushRasterState(true);
          var18.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_j, SoftwareRasterizer.field_f);
          var16 = new Sprite(var9Lifetime1, var9Lifetime1);
          var19 = var16;
          var19.bindAsRenderTarget();
          var18.drawOpaque(0, 0);
          var11 = new Sprite(var9Lifetime1, var9Lifetime1);
          var11.bindAsRenderTarget();
          var18.drawOpaque(-var18.field_u + var9Lifetime1, 0);
          int var13 = 50 % ((15 - param2) / 52);
          var12 = new Sprite(var18.field_u - var9Lifetime1 * 2, var9Lifetime1);
          var12.bindAsRenderTarget();
          var18.drawOpaque(-var9Lifetime1, 0);
          AchievementUnlockNotice.popRasterTarget(-80);
          CachedArchiveSource.field_r = new Sprite[]{var16, var12, var11};
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "fc.D(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void writeEncryptedPayload(PacketBuffer param0, PacketBuffer param1, java.math.BigInteger param2, java.math.BigInteger param3, int param4) {
        try {
          FullscreenStatusDialog.writeHybridEncryptedPayload(param0.payload, param4, param2, param1, param0.position, (byte) 99, param3);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "fc.E(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    static {
        field_b = 0.0;
        field_a = new PowerupType(13, 0, 1, 0);
        field_e = -2115970;
    }
}
