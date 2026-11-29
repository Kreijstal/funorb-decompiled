/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CommonInterfaceResources {
    static IndexedSprite[][] field_b;
    static String[] field_c;
    static int[] field_a;
    static String[] field_d;

    final static java.net.URL applyAppletContextToNavigationUrl(java.net.URL param0, java.applet.Applet param1, int param2) {
        Object var3 = null;
        Object var4 = null;
        java.net.URL stackIn_10_0 = null;
        Object stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        Object var4Lifetime1;
        Object var4Lifetime2;
        try {
          var3 = null;
          if (RegistrationAgreementPane.field_J != null &&
            !RegistrationAgreementPane.field_J.equals(param1.getParameter("settings"))) {
            var3 = RegistrationAgreementPane.field_J;
            var4 = var3;
            var4Lifetime2 = var3;
          }
          var4Lifetime1 = null;
          if (TrackedSoundEffect.field_h != null &&
            !TrackedSoundEffect.field_h.equals(param1.getParameter("session"))) {
            var4Lifetime1 = TrackedSoundEffect.field_h;
          }
          if (param2 != 4767999) {
            field_c = (String[]) null;
          }
          stackIn_10_0 = ClientFrameQueues.rewriteAppletUrlContext((String) (var3), -1, param0, -1, (String) (var4Lifetime1));
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("kk.A(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) (stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_d = null;
        if (param0 <= 21) {
          field_d = (String[]) null;
        }
        field_c = null;
        field_b = (IndexedSprite[][]) null;
    }

    final static void loadCommonInterfaceAssets(int param0, ResourceArchive param1, ResourceArchive param2, ResourceArchive param3) {
        RgbSprite var18 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var20 = null;
        int[][] var17 = null;
        int[][] var7 = null;
        IndexedSprite[] var15 = null;
        RgbSprite var16 = null;
        RgbSprite var19 = null;
        RgbSprite var12 = null;
        RgbSprite var13 = null;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        int var14 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        int var8Lifetime1;
        int var9Lifetime1;
        int var11Lifetime1;
        try {
          ClientPreferencesSupport.field_f = SocketArchiveNetworkClient.loadRgbSpriteFramesByName("commonui", param1, -125, "frame_top");
          ProgressQuery.field_i = SocketArchiveNetworkClient.loadRgbSpriteFramesByName("commonui", param1, -115, "frame_bottom");
          ParticleTrail.field_l = ProxyAuthenticationRequiredException.loadRgbSpriteByName("commonui", param1, "jagex_logo_grey", true);
          ButtonSpriteResources.field_d = SocketArchiveNetworkClient.loadRgbSpriteFramesByName("commonui", param1, -120, "button");
          MutableModelMesh.field_n = GameplayHudResources.loadRgbSpriteFramesByName("validation", "commonui", 0, param1);
          LoginCredentials.field_d = (BitmapFont) ((Object) ValidatedTextField.loadNamedBitmapFont(param2, "arezzo12", "commonui", param1, 126));
          DualLinkNode.field_i = (BitmapFont) ((Object) ValidatedTextField.loadNamedBitmapFont(param2, "arezzo14", "commonui", param1, -100));
          AccountAndArchiveServices.field_e = (BitmapFont) ((Object) ValidatedTextField.loadNamedBitmapFont(param2, "arezzo14bold", "commonui", param1, 106));
          var18 = new RgbSprite(param3.getFileByName("button.gif", "", 24874), (java.awt.Component) ((Object) DiskCacheWorker.field_g));
          IndexedSpriteLoader.loadIndexedSpriteByName("commonui", (byte) -45, param1, "dropdown");
          var5 = IndexedSpriteFrameLoader.loadIndexedSpriteFramesByName("screen_options", (byte) 113, param1, "commonui");
          ClientResourceFactories.field_d = new IndexedSprite[4];
          AccountRequestState.field_b = new IndexedSprite[4];
          MembershipBenefitsState.field_b = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{ClientResourceFactories.field_d, AccountRequestState.field_b, MembershipBenefitsState.field_b};
          var20 = new int[4][];
          var17 = var20;
          var7 = var17;
          var7[0] = var5[0].field_l;
          for (var8 = 1; var8 < var20.length; var8++) {
            var7[var8] = (int[]) ((Object) var20[0].clone());
          }
          var8Lifetime1 = var5[0].field_m[0];
          var20[2][var8Lifetime1] = 16777215;
          var20[1][var8Lifetime1] = 2394342;
          var20[3][var8Lifetime1] = 4767999;
          for (var9 = 0; var9 < 3; var9++) {
            var15 = var6[var9];
            IndexedSprite[] var10 = var15;
            for (var11 = 0; var11 < var15.length; var11++) {
              var15[var11] = AccountCredentialValue.copyIndexedSpriteWithPalette(var5[var9], var20[var11], (byte) -122);
            }
          }
          var9Lifetime1 = var18.field_w;
          MouseInput.pushRasterState(true);
          var18.bindAsRenderTarget();
          var11Lifetime1 = 101 % ((22 - param0) / 61);
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_k, SoftwareRasterizer.field_c);
          var16 = new RgbSprite(var9Lifetime1, var9Lifetime1);
          var19 = var16;
          var19.bindAsRenderTarget();
          var18.drawOpaque(0, 0);
          var12 = new RgbSprite(var9Lifetime1, var9Lifetime1);
          var12.bindAsRenderTarget();
          var18.drawOpaque(-var18.field_y + var9Lifetime1, 0);
          var13 = new RgbSprite(var18.field_y - var9Lifetime1 * 2, var9Lifetime1);
          var13.bindAsRenderTarget();
          var18.drawOpaque(-var9Lifetime1, 0);
          SocketArchiveNetworkClient.popRasterState((byte) -73);
          ButtonSpriteResources.field_d = new RgbSprite[]{var16, var13, var12};
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "kk.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void sleepMillis(long param0, boolean param1) {
        if (0L >= param0) {
          return;
        }
        if (param0 % 10L == 0L) {
          BitPacketBuffer.sleepIgnoringInterrupts(param0 - 1L, (byte) 120);
          BitPacketBuffer.sleepIgnoringInterrupts(1L, (byte) -3);
        } else {
          BitPacketBuffer.sleepIgnoringInterrupts(param0, (byte) -124);
        }
        if (!param1) {
          CommonInterfaceResources.sleepMillis(-113L, false);
        }
    }

    static {
        field_b = new IndexedSprite[2][];
        field_d = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
    }
}
