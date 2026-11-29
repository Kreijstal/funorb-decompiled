/*
 * Decompiled by CFR-JS 0.4.0.
 */
class RichTextWidget extends InteractiveWidget {
    static IntrusiveDeque field_H;
    private String[] field_D;
    static AccountCreationPhaseAndText field_F;
    private IntrusiveDeque field_C;
    static String field_B;
    static int[] field_G;
    static int[] field_A;
    private TextHotspotBounds field_E;

    final void setBounds(int param0, int param1, byte param2, int param3, int param4) {
        super.setBounds(param0, param1, (byte) 118, param3, param4);
        if (param2 < 115) {
          return;
        }
        this.rebuildHotspotBounds((byte) 75);
    }

    void drawWidget(int param0, int param1, byte param2, int param3) {
        int var7 = 0;
        int var8 = 0;
        super.drawWidget(param0, param1, param2, param3);
        if (0 != param0) {
          return;
        }
        TextWidgetRenderer var5 = (TextWidgetRenderer) ((Object) this.field_o);
        TextHotspotBounds var6 = this.field_E;
        if (var6 != null) {
          var7 = var5.getTextOriginX((UiWidget) (this), (byte) 12, param1);
          var8 = var5.getTextOriginY((byte) -69, (UiWidget) (this), param3);
          do {
            RasterAndIndexedSpriteHelpers.drawClippedDottedRectangle(2 + var6.field_k, 2 + var6.field_l, -140110815, -2 + (var8 + var6.field_h), -2 + var6.field_g + var7);
            var6 = var6.field_o;
          } while (var6 != null);
        }
    }

    final static Sprite[] createSolidFrameSprites(int param0, int param1, int param2, int param3, int param4) {
        if (param1 != -25343) {
          return (Sprite[]) null;
        }
        return PasswordValidator.createNineSlicePanelSprites(1, param4, 1, param3, 3, param0, 3, 1, param2);
    }

    final static void clearStaticReferences(byte param0) {
        if (param0 != -114) {
          field_A = (int[]) null;
        }
    }

    final static void drawBenefitsScreenshotPreview(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var3_int = 0;
        Object var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        Sprite var7 = null;
        Sprite var8 = null;
        Sprite var9 = null;
        Sprite var8Lifetime1;
        Sprite var8Lifetime2;
        int var4Lifetime1;
        var5 = StarCannon.field_A;
        try {
          SoftwareRasterizer.drawRectangleOutline(243, 197, 369, 143, 16777215);
          SoftwareRasterizer.fillRectangle(244, 198, 367, 141, 0);
          var1_int = 34 % ((38 - param0) / 32);
          if (FullscreenAndMenuSpriteState.field_d == null) {
            if (QuickChatHelpAndProjection.field_d != null) {
              QuickChatHelpAndProjection.field_d.drawParagraph(ValidationStatusWidget.field_J, 245, 199, 365, 139, 16777215, -1, 1, 1, 0);
            }
            return;
          }
          var7 = FullscreenAndMenuSpriteState.field_d[NetworkGameClient.field_o];
          var8 = var7;
          var8Lifetime1 = var7;
          if (var7 == null) {
            if (QuickChatHelpAndProjection.field_d != null) {
              QuickChatHelpAndProjection.field_d.drawParagraph(ValidationStatusWidget.field_J, 245, 199, 365, 139, 16777215, -1, 1, 1, 0);
            }
          } else {
            var7.draw(245, 199);
          }
          if (IntrusiveDeque.field_a < ByteStorage.field_a) {
            var8Lifetime2 = FullscreenAndMenuSpriteState.field_d[UsernameLoginCredentials.field_i];
            if (var8Lifetime2 != null) {
              var3_int = (var8Lifetime2.field_x + 60) * IntrusiveDeque.field_a / ByteStorage.field_a;
              var4 = var3_int - 30;
              if (PasswordValidator.field_j) {
                MenuSelectionInput.drawSpriteWithHorizontalAlphaGradient(var4 * -256 / 30, 199, 245, 256 * (var8Lifetime2.field_x - var4) / 30, var8Lifetime2, (byte) -2);
              } else {
                MenuSelectionInput.drawSpriteWithHorizontalAlphaGradient(256 * (var8Lifetime2.field_x - var4) / 30, 199, 245, -256 * var4 / 30, var8Lifetime2, (byte) -2);
              }
            }
          }
          if (QuickChatHelpAndProjection.field_d != null) {
            var3 = null;
            var6 = 0;
            var4Lifetime1 = var6;
            while (FullscreenAndMenuSpriteState.field_d.length > var6) {
              var9 = FullscreenAndMenuSpriteState.field_d[var6];
              if (var9 != null && (var9.field_x != 365 ||
                var9.field_q != 139)) {
                if (var3 != null) {
                  var3 = (String) (var3) + ", " + var6;
                } else {
                  var3 = Integer.toString(var6);
                }
              }
              var6++;
            }
            if (var3 == null) {
              return;
            }
            QuickChatHelpAndProjection.field_d.drawParagraph("Screenshot(s) " + (String) (var3) + " is/are the wrong size! Should be " + 365 + "<times>" + 139, 245, 199, 365, 139, 16737843, 0, 1, 1, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "ab.H(" + param0 + ')');
        }
    }

    String getTooltipText(int param0) {
        if (this.field_E == null) {
          return null;
        }
        if (this.field_D == null) {
          return null;
        }
        if (param0 != 12606) {
          this.getTooltipText(-34);
        }
        if (this.field_D.length <= this.field_E.field_m) {
          return null;
        }
        return this.field_D[this.field_E.field_m];
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        super.activateFromInput(param0, 94, param2, param3);
        int var5 = param2 - this.field_s;
        if (param1 <= 59) {
          field_A = (int[]) null;
        }
        int var6 = param0 - this.field_j;
        TextHotspotBounds var7 = this.findHotspotAt(var6, -256, var5);
        if (var7 != null &&
          this.field_g != null) {
          ((TextHotspotListener) ((Object) this.field_g)).onTextHotspotActivated(var7.field_m, (byte) -123, param3, this);
        }
    }

    void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        int var5_int = 0;
        int var6 = 0;
        if (param0 <= 27) {
          return;
        }
        try {
          super.updatePointer(110, param1, param2, param3);
          this.field_E = null;
          if (this.field_h) {
            var5_int = -this.field_s - param1 + AgeAndAchievementMenuResources.field_d;
            var6 = -param3 + PowerupGuideAndOverlaySupport.field_c - this.field_j;
            this.field_E = this.findHotspotAt(var6, -256, var5_int);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ab.U(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            RichTextWidget.clearStaticReferences((byte) 85);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ab.PA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    private final TextHotspotBounds findHotspotAt(int param0, int param1, int param2) {
        TextHotspotBounds var4;
        TextHotspotBounds var5;
        int var6;
        UiWidget var7;
        var6 = StarCannon.field_A;
        if (param1 != -256) {
          var7 = (UiWidget) null;
          this.updatePointer(-66, 48, (UiWidget) null, -8);
        }
        var4 = (TextHotspotBounds) (this.field_C.beginForward(-3905));
        while (var4 != null) {
          var5 = var4;
          while (var5 != null) {
            if (param2 >= var5.field_g &&
              var5.field_h <= param0 &&
              var5.field_g + var5.field_k > param2 &&
              var5.field_l + var5.field_h >= param0) {
              return var4;
            }
            var5 = var5.field_o;
          }
          var4 = (TextHotspotBounds) (this.field_C.nextForward(-16913));
        }
        return null;
    }

    final void setTextBounds(int param0, int param1, int param2, int param3) {
        this.setBounds(param0, param3, (byte) 116, ((TextWidgetRenderer) ((Object) this.field_o)).getPreferredHeight(16293784, (UiWidget) (this)), param2);
        if (param1 <= 64) {
          this.field_D = (String[]) null;
        }
    }

    final void rebuildHotspotBounds(byte param0) {
        int var11 = 0;
        int stackIn_10_0 = 0;
        int stackIn_15_0 = 0;
        int var2;
        TextWidgetRenderer var3;
        TextLayout var4;
        int var5;
        String var6;
        int var7;
        int var8;
        int var9;
        Object var10;
        TextLineMetrics var12;
        int var13;
        int var14;
        TextHotspotBounds var15;
        int var7Lifetime1;
        this.field_C = new IntrusiveDeque();
        if (param0 < 66) {
          this.field_D = (String[]) null;
        }
        var2 = 0;
        var3 = (TextWidgetRenderer) ((Object) this.field_o);
        var4 = var3.getTextLayout((UiWidget) (this), (byte) -93);
        while (true) {
          var5 = this.field_k.indexOf("<hotspot=", var2);
          if (var5 == -1) {
            return;
          }
          var7 = this.field_k.indexOf(">", var5);
          var6 = this.field_k.substring(9 + var5, var7);
          var7Lifetime1 = Integer.parseInt(var6);
          var2 = this.field_k.indexOf("</hotspot>", var5);
          var8 = var4.getLineIndexForTextOffset(var5, 0);
          var9 = var4.getLineIndexForTextOffset(var2, 0);
          var10 = null;
          for (var11 = var8; var9 >= var11; var11++) {
            var12 = var4.field_d[var11];
            if (var11 != var8) {
              stackIn_10_0 = var12.field_d[0];
            } else {
              stackIn_10_0 = var4.getXForTextOffset((byte) -30, var5);
            }
            var13 = stackIn_10_0;
            if (var9 != var11) {
              if (var12 == null) {
                stackIn_15_0 = 0;
              } else {
                stackIn_15_0 = var12.field_d[-1 + var12.field_d.length];
              }
            } else {
              stackIn_15_0 = var4.getXForTextOffset((byte) -30, var2);
            }
            var14 = stackIn_15_0;
            var15 = new TextHotspotBounds(var7Lifetime1, var13, var12.field_g, -var13 + var14, Math.max(var3.getFontLineHeight(0), var12.field_c - var12.field_g));
            if (var10 != null) {
              ((TextHotspotBounds) (var10)).field_o = var15;
            }
            var10 = var15;
            this.field_C.addLast(110, var15);
          }
        }
    }

    RichTextWidget(String param0, WidgetRenderer param1) {
        super(param0, (WidgetEventListener) null);
        this.field_E = null;
        try {
          this.field_o = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ab.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void setHotspotTooltip(String param0, int param1, int param2) {
        String[] var6 = null;
        String[] var4 = null;
        int var5 = 0;
        try {
          if (this.field_D == null ||
            this.field_D.length <= param2) {
            var6 = new String[1 + param2];
            var4 = var6;
            if (null != this.field_D) {
              for (var5 = 0; var5 < this.field_D.length; var5++) {
                var6[var5] = this.field_D[var5];
              }
            }
            this.field_D = var4;
          }
          int var4_int = 120 / ((param1 + 49) / 36);
          this.field_D[param2] = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ab.O(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_G = null;
        field_F = null;
        field_A = null;
        int var1 = -121 / ((43 - param0) / 33);
        field_B = null;
        field_H = null;
    }

    static {
        field_H = new IntrusiveDeque();
        field_B = "Once these are at maximum power new powerups will only upgrade your lasers.";
        field_A = new int[128];
        field_F = new AccountCreationPhaseAndText();
    }
}
