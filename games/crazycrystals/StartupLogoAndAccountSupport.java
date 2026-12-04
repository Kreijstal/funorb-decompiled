/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupLogoAndAccountSupport {
    static String field_a;
    static String field_c;
    static int field_b;

    final static void buildStartupLogoGlowSprite(int param0) {
        RgbSprite var1 = null;
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = CrazyCrystals.field_B;
        try {
          var1 = new RgbSprite(540, 140);
          PlayerElectrocutionAnimation.pushSpriteRasterTarget((byte) 38, var1);
          RasterViewport.syncRasterClip();
          SoftwareRasterizer.clearRaster();
          ClientTextEncoding.field_c = 0;
          LevelCompleteScene.drawModelsInDepthOrder((byte) -67);
          var2 = var1.copy();
          var3 = 0;
          if (param0 > -66) {
            StartupLogoAndAccountSupport.clearStaticReferences((byte) -56);
          }
          while (var3 < 15) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
            var3++;
          }
          FirstCrystalCountStep.field_k.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          QuickChatPhraseRepository.popRasterState(1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "on.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -84) {
          StartupLogoAndAccountSupport.clearStaticReferences((byte) -80);
        }
        field_c = null;
        field_a = null;
    }

    final static void openSubscriptionPage(int param0, java.applet.Applet param1) {
        try {
          int var2_int = 0;
          java.net.URL var3 = null;
          RuntimeException stackIn_6_0 = null;
          StringBuilder stackIn_6_1 = null;
          String stackIn_7_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2 = null;
          RuntimeException var2_ref = null;
          try {
            try {
              var2_int = 10 % ((-8 - param0) / 55);
              var3 = new java.net.URL(param1.getCodeBase(), "subscribe.ws");
              param1.getAppletContext().showDocument(BouncyBall.buildAppletNavigationUrl(param1, var3, (byte) 67), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (Exception) (Object) decompiledCaughtException;
              var2.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_6_0 = var2_ref;
            stackIn_6_1 = new StringBuilder().append("on.B(").append(param0).append(',');
            if (param1 == null) {
              stackIn_7_2 = "null";
            } else {
              stackIn_7_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_a = "Names cannot start or end with space or underscore";
        field_b = 4;
        field_c = "Unfortunately you are not eligible to create an account.";
    }
}
