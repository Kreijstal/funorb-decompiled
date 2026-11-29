/*
 * Decompiled by CFR-JS 0.4.0.
 */
class IntrusiveNode {
    IntrusiveNode field_a;
    long field_i;
    static QuickChatParameterType field_g;
    static int field_j;
    IntrusiveNode field_h;
    static DraggableWidgetContainer field_k;
    static boolean field_f;
    static byte[][] field_c;
    static int field_d;
    static double[] field_l;
    static int field_e;
    static String field_b;

    static long bitwiseOr(long param0, long param1) {
        return param0 | param1;
    }

    final static void resetOverlayAndPendingRunResults(byte param0) {
        InteractiveWidget.field_K = false;
        if (param0 != -61) {
          return;
        }
        TunnelMesh.field_J = null;
        DebouncedFieldValidator.field_c = new PrimaryNodeDeque();
        NetworkGameClient.field_o = 0;
        StrongCacheEntry.field_B = 0;
    }

    final static void loadCommonInterfaceAssets(ResourceArchive param0, int param1, ResourceArchive param2, ResourceArchive param3) {
        RgbSprite var5 = null;
        IndexedSprite[] var6 = null;
        IndexedSprite[][] var7 = null;
        int[][] var19 = null;
        int[][] var17 = null;
        int[][] var8 = null;
        IndexedSprite[] var15 = null;
        int var12_int = 0;
        RgbSprite var16 = null;
        RgbSprite var18 = null;
        RgbSprite var12 = null;
        RgbSprite var13 = null;
        int var9 = 0;
        int var10 = 0;
        int var14 = Confined.field_J ? 1 : 0;
        int var9Lifetime1;
        int var10Lifetime1;
        try {
          BossShip.field_nc = BeamSoundSource.loadNamedRgbSpriteFrames(param3, "frame_top", 1, "commonui");
          FieldValidationStatus.field_d = BeamSoundSource.loadNamedRgbSpriteFrames(param3, "frame_bottom", 1, "commonui");
          ValidationStatusWidget.field_Z = ProgressMessageDialog.loadNamedRgbSprite(false, "jagex_logo_grey", "commonui", param3);
          LoginCredentials.field_d = BeamSoundSource.loadNamedRgbSpriteFrames(param3, "button", 1, "commonui");
          BytePayloadWriteRequest.field_q = ProgressAndSpriteArchiveSupport.loadNamedSpriteFrames("commonui", -563, param3, "validation");
          CheckboxWidget.field_Q = (BitmapFont) ((Object) AccountConnectionPhase.loadBitmapFontByName("arezzo12", param3, param2, "commonui", 0));
          HomingMissile.field_cb = (BitmapFont) ((Object) AccountConnectionPhase.loadBitmapFontByName("arezzo14", param3, param2, "commonui", 0));
          int var4_int = -4 % ((68 - param1) / 50);
          WhirlpoolHasher.field_k = (BitmapFont) ((Object) AccountConnectionPhase.loadBitmapFontByName("arezzo14bold", param3, param2, "commonui", 0));
          var5 = new RgbSprite(param0.getFileByName(110, "button.gif", ""), (java.awt.Component) ((Object) AccountFormAndClientSupport.field_b));
          TunnelEntity.loadNamedIndexedSprite(param3, "commonui", "dropdown", (byte) 112);
          var6 = StageDirector.loadIndexedSpriteGroup("commonui", (byte) 90, "screen_options", param3);
          PasswordFieldRenderer.field_B = new IndexedSprite[4];
          FrameTimer.field_d = new IndexedSprite[4];
          TextAndHitTestSupport.field_b = new IndexedSprite[4];
          var7 = new IndexedSprite[][]{TextAndHitTestSupport.field_b, PasswordFieldRenderer.field_B, FrameTimer.field_d};
          var19 = new int[4][];
          var17 = var19;
          var8 = var17;
          var8[0] = var6[0].field_m;
          for (var9 = 1; var19.length > var9; var9++) {
            var8[var9] = (int[]) ((Object) var19[0].clone());
          }
          var9Lifetime1 = var6[0].field_n[0];
          var19[2][var9Lifetime1] = 16777215;
          var19[1][var9Lifetime1] = 2394342;
          var19[3][var9Lifetime1] = 4767999;
          for (var10 = 0; var10 < 3; var10++) {
            var15 = var7[var10];
            IndexedSprite[] var11 = var15;
            for (var12_int = 0; var15.length > var12_int; var12_int++) {
              var15[var12_int] = DualLinkNode.copyIndexedSpriteWithPalette(var19[var12_int], var6[var10], 0);
            }
          }
          var10Lifetime1 = var5.field_w;
          AlternateNameLoginCredentials.pushRasterState(128);
          var5.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_g, SoftwareRasterizer.field_l);
          var16 = new RgbSprite(var10Lifetime1, var10Lifetime1);
          var18 = var16;
          var18.bindAsRenderTarget();
          var5.drawOpaque(0, 0);
          var12 = new RgbSprite(var10Lifetime1, var10Lifetime1);
          var12.bindAsRenderTarget();
          var5.drawOpaque(var10Lifetime1 - var5.field_u, 0);
          var13 = new RgbSprite(var5.field_u - 2 * var10Lifetime1, var10Lifetime1);
          var13.bindAsRenderTarget();
          var5.drawOpaque(-var10Lifetime1, 0);
          StripedProgressWidget.popSpriteRasterTarget(false);
          LoginCredentials.field_d = new RgbSprite[]{var16, var13, var12};
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "rk.AD(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearLinkedNodeStatics(int param0) {
        field_b = null;
        field_k = null;
        field_g = null;
        field_c = (byte[][]) null;
        if (param0 != 14) {
          IntrusiveNode.clearLoginScreenName((byte) -93);
        }
        field_l = null;
    }

    final void unlink(boolean param0) {
        if (this.field_a == null) {
          return;
        }
        this.field_a.field_h = this.field_h;
        this.field_h.field_a = this.field_a;
        this.field_a = null;
        if (!param0) {
          return;
        }
        this.field_h = null;
    }

    final static void clearLoginScreenName(byte param0) {
        String var2 = (String) null;
        CachedArchiveSource.showLoginFormWithPrefill(-1, "", (String) null);
        int var1 = -49 / ((82 - param0) / 34);
    }

    final boolean isLinked(byte param0) {
        if (null == this.field_a) {
          return false;
        }
        if (param0 < 98) {
          return true;
        }
        return true;
    }

    static {
        field_g = new QuickChatParameterType(14, 0, 4, 1);
        field_c = new byte[250][];
        field_b = "Setting course for Earth.";
        field_l = new double[]{0.0, 0.0, 0.0, 0.25, 0.45, 0.55, 0.6, 0.65};
    }
}
