/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscorePlayerEntry {
    static RgbSprite[] field_d;
    static ResourceArchive field_a;
    String field_e;
    static int[] field_f;
    static int field_h;
    String field_b;
    static int[] field_c;
    static int field_g;
    boolean field_i;

    final static void drawBenefitsScreenshotPreview(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2_int = 0;
        Object var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        RgbSprite var6 = null;
        RgbSprite var7 = null;
        RgbSprite var8 = null;
        int var3Lifetime1;
        var4 = fleas.field_A ? 1 : 0;
        try {
          SoftwareRasterizer.drawRectangleOutline(243, 197, 369, 143, 16777215);
          SoftwareRasterizer.fillRectangle(244, param0, 367, 141, 0);
          if (null == WhirlpoolHasher.field_k) {
            if (DropTargetWidgetContainer.field_H != null) {
              DropTargetWidgetContainer.field_H.drawParagraph(MouseWheelInput.field_a, 245, 199, 365, 139, 16777215, -1, 1, 1, 0);
            }
            return;
          }
          var6 = WhirlpoolHasher.field_k[LevelProgressUpdate.field_o];
          if (var6 == null) {
            if (DropTargetWidgetContainer.field_H != null) {
              DropTargetWidgetContainer.field_H.drawParagraph(MouseWheelInput.field_a, 245, 199, 365, 139, 16777215, -1, 1, 1, 0);
            }
          } else {
            var6.draw(245, 199);
          }
          if (BufferedSocket.field_i < ByteStorage.field_c) {
            var7 = WhirlpoolHasher.field_k[GameMenuController.field_a];
            if (var7 != null) {
              var2_int = BufferedSocket.field_i * (60 + var7.field_x) / ByteStorage.field_c;
              var3 = var2_int - 30;
              if (!SecondaryNodeDequeIterator.field_i) {
                MarkerSlider.drawSpriteWithHorizontalAlphaGradient(var3 * -256 / 30, 199, var7, 245, 2147483647, 256 * (-var3 + var7.field_x) / 30);
              } else {
                MarkerSlider.drawSpriteWithHorizontalAlphaGradient((-var3 + var7.field_x) * 256 / 30, 199, var7, 245, 2147483647, -256 * var3 / 30);
              }
            }
          }
          if (null != DropTargetWidgetContainer.field_H) {
            var2 = null;
            var5 = 0;
            var3Lifetime1 = var5;
            while (WhirlpoolHasher.field_k.length > var5) {
              var8 = WhirlpoolHasher.field_k[var5];
              if (var8 != null && (var8.field_x != 365 ||
                var8.field_r != 139)) {
                if (var2 != null) {
                  var2 = (String) (var2) + ", " + var5;
                } else {
                  var2 = Integer.toString(var5);
                }
              }
              var5++;
            }
            if (var2 == null) {
              return;
            }
            DropTargetWidgetContainer.field_H.drawParagraph("Screenshot(s) " + (String) (var2) + " is/are the wrong size! Should be " + 365 + "<times>" + 139, 245, 199, 365, 139, 16737843, 0, 1, 1, 0);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "il.E(" + param0 + ')');
        }
    }

    final static boolean requestConnectionAndCheckReady(byte param0) {
        int var1 = -34 / ((-35 - param0) / 60);
        return AppletCookieSupport.requestConnectionAndCheckReady(15000);
    }

    public static void clearMembershipBenefitsReferences(int param0) {
        field_a = null;
        field_d = null;
        field_c = null;
        field_f = null;
        if (param0 > -68) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          HighscorePlayerEntry.openSubscriptionPage((byte) 45, (java.applet.Applet) null);
        }
    }

    final static void attachMouseListeners(boolean param0, java.awt.Component param1) {
        if (param0) {
          return;
        }
        try {
          param1.addMouseListener(ChatMessage.field_i);
          param1.addMouseMotionListener(ChatMessage.field_i);
          param1.addFocusListener(ChatMessage.field_i);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "il.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void openSubscriptionPage(byte param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (param0 != 77) {
              return;
            }
            try {
              var2 = new java.net.URL(param1.getCodeBase(), "subscribe.ws");
              param1.getAppletContext().showDocument(MarkerSliderPainter.applySessionOverridesToUrl(param1, var2, param0 ^ -5390), "_top");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("il.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_h = -1;
        field_f = new int[4];
        field_c = new int[8192];
    }
}
