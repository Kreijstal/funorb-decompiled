/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    private Sprite field_F;
    static QuickChatParameterType field_C;
    private String field_A;
    private int field_E;
    private FieldValidator field_B;
    static SpriteData[] scoreDigitSpriteData;

    public static void clearStaticReferences(int param0) {
        field_C = null;
        if (param0 != 1927884356) {
          field_C = (QuickChatParameterType) null;
          scoreDigitSpriteData = null;
          return;
        }
        scoreDigitSpriteData = null;
    }

    final void updatePointer(byte param0, UiWidget param1, int param2, int param3) {
        try {
          this.field_E = this.field_E + 1;
          super.updatePointer((byte) 42, param1, param2, param3);
          if (param0 < 13) {
            this.field_B = (FieldValidator) null;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "kb.S(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static String getPendingPolicyPagePath(int param0) {
        if (param0 != -1903710079) {
          return (String) null;
        }
        return RegistrationAgreementPane.field_x;
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, NodeHashTableIterator.getDefaultTextWidgetRenderer((byte) -63));
        try {
          this.field_B = param0;
          this.field_A = param1;
          this.setBounds(param5, param2, param3, param4, (byte) 123);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "kb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final boolean takeFocus(UiWidget param0, byte param1) {
        String stackIn_7_2 = null;
        try {
          if (param1 == -42) {
            return false;
          }
          this.field_E = -90;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var3;
          StringBuilder stackIn_6_1 = new StringBuilder().append("kb.U(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final void drawWidget(byte param0, int param1, int param2, int param3) {
        String var5 = null;
        Object var18 = null;
        Object var22 = null;
        Object var26 = null;
        int var13 = AceOfSkies.obfuscationControl ? 1 : 0;
        AccountValidationOutcome var6 = this.field_B.getValidationStatus(true);
        if (HardwareOpenGlRenderer.field_Pc == var6) {
          String var17 = MatchingFieldValidator.field_g;
          if (!var17.equals(this.field_f)) {
            this.field_f = var17;
            this.rebuildHotspotBounds((byte) -67);
          }
          super.drawWidget((byte) 107, param1, param2, param3);
          var6 = this.field_B.getValidationStatus(true);
          TextWidgetRenderer var30 = (TextWidgetRenderer) ((Object) this.field_e);
          int var9 = param3 + this.field_p;
          int var10 = var30.getTextOriginY(param2, false, (UiWidget) (this)) + (var30.getTextLayout((byte) 86, (UiWidget) (this)).getLayoutHeight(0) >> 1);
          if (param0 <= 64) {
            return;
          }
          if (HardwareOpenGlRenderer.field_Pc == var6 ||
            var6 == LoginPanel.field_t) {
            Sprite var19 = LoginIdentifierKind.field_c[0];
            int var11 = var19.fullWidth << 1;
            int var12 = var19.fullHeight << 1;
            if (this.field_F == null) {
              this.field_F = new Sprite(var11, var12);
              ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
              var19.drawRotatedAbout(112, 144, var19.fullWidth << 4, var19.fullHeight << 4, -this.field_E << 10, 4096);
              FramedTextFieldPainter.popSoftwareRasterState(2765);
              this.field_F.drawAdditive(var9 - (var19.fullWidth >> 1), -var19.fullHeight + var10, 256);
              return;
            }
            if (this.field_F.width < var11) {
              this.field_F = new Sprite(var11, var12);
              ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
              var19.drawRotatedAbout(112, 144, var19.fullWidth << 4, var19.fullHeight << 4, -this.field_E << 10, 4096);
              FramedTextFieldPainter.popSoftwareRasterState(2765);
              this.field_F.drawAdditive(var9 - (var19.fullWidth >> 1), -var19.fullHeight + var10, 256);
              return;
            }
            if (this.field_F.height >= var12) {
              ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
              SoftwareRasterizer.clearFramebuffer();
              var19.drawRotatedAbout(112, 144, var19.fullWidth << 4, var19.fullHeight << 4, -this.field_E << 10, 4096);
              FramedTextFieldPainter.popSoftwareRasterState(2765);
              this.field_F.drawAdditive(var9 - (var19.fullWidth >> 1), -var19.fullHeight + var10, 256);
              return;
            }
            this.field_F = new Sprite(var11, var12);
            ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
            var19.drawRotatedAbout(112, 144, var19.fullWidth << 4, var19.fullHeight << 4, -this.field_E << 10, 4096);
            FramedTextFieldPainter.popSoftwareRasterState(2765);
            this.field_F.drawAdditive(var9 - (var19.fullWidth >> 1), -var19.fullHeight + var10, 256);
            return;
          }
          if (var6 == InstructionsAndAccountPromptText.field_a) {
            Sprite var20 = LoginIdentifierKind.field_c[2];
            var20.drawAdditive(var9, -(var20.height >> 1) + var10, 256);
            return;
          }
          if (OpenGlVolumeTextureData.field_a == var6) {
            Sprite var21 = LoginIdentifierKind.field_c[1];
            var21.drawAdditive(var9, -(var21.height >> 1) + var10, 256);
            return;
          }
          return;
        }
        if (LoginPanel.field_t == var6) {
          var5 = MatchingFieldValidator.field_g;
        } else {
          var5 = this.field_B.getValidationMessage(true);
          if (var5 == null) {
            var5 = this.field_A;
          }
        }
        if (var5.equals(this.field_f)) {
          super.drawWidget((byte) 107, param1, param2, param3);
          var6 = this.field_B.getValidationStatus(true);
          TextWidgetRenderer var31 = (TextWidgetRenderer) ((Object) this.field_e);
          int var9Lifetime1 = param3 + this.field_p;
          int var10Lifetime1 = var31.getTextOriginY(param2, false, (UiWidget) (this)) + (var31.getTextLayout((byte) 86, (UiWidget) (this)).getLayoutHeight(0) >> 1);
          if (param0 <= 64) {
            return;
          }
          if (HardwareOpenGlRenderer.field_Pc == var6 ||
            var6 == LoginPanel.field_t) {
            Sprite var23 = LoginIdentifierKind.field_c[0];
            int var11Lifetime1 = var23.fullWidth << 1;
            int var12Lifetime1 = var23.fullHeight << 1;
            if (this.field_F == null) {
              this.field_F = new Sprite(var11Lifetime1, var12Lifetime1);
              ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
              var23.drawRotatedAbout(112, 144, var23.fullWidth << 4, var23.fullHeight << 4, -this.field_E << 10, 4096);
              FramedTextFieldPainter.popSoftwareRasterState(2765);
              this.field_F.drawAdditive(var9Lifetime1 - (var23.fullWidth >> 1), -var23.fullHeight + var10Lifetime1, 256);
              return;
            }
            if (this.field_F.width < var11Lifetime1) {
              this.field_F = new Sprite(var11Lifetime1, var12Lifetime1);
              ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
              var23.drawRotatedAbout(112, 144, var23.fullWidth << 4, var23.fullHeight << 4, -this.field_E << 10, 4096);
              FramedTextFieldPainter.popSoftwareRasterState(2765);
              this.field_F.drawAdditive(var9Lifetime1 - (var23.fullWidth >> 1), -var23.fullHeight + var10Lifetime1, 256);
              return;
            }
            if (this.field_F.height >= var12Lifetime1) {
              ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
              SoftwareRasterizer.clearFramebuffer();
              var23.drawRotatedAbout(112, 144, var23.fullWidth << 4, var23.fullHeight << 4, -this.field_E << 10, 4096);
              FramedTextFieldPainter.popSoftwareRasterState(2765);
              this.field_F.drawAdditive(var9Lifetime1 - (var23.fullWidth >> 1), -var23.fullHeight + var10Lifetime1, 256);
              return;
            }
            this.field_F = new Sprite(var11Lifetime1, var12Lifetime1);
            ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
            var23.drawRotatedAbout(112, 144, var23.fullWidth << 4, var23.fullHeight << 4, -this.field_E << 10, 4096);
            FramedTextFieldPainter.popSoftwareRasterState(2765);
            this.field_F.drawAdditive(var9Lifetime1 - (var23.fullWidth >> 1), -var23.fullHeight + var10Lifetime1, 256);
            return;
          }
          if (var6 == InstructionsAndAccountPromptText.field_a) {
            Sprite var24 = LoginIdentifierKind.field_c[2];
            var24.drawAdditive(var9Lifetime1, -(var24.height >> 1) + var10Lifetime1, 256);
            return;
          }
          if (OpenGlVolumeTextureData.field_a == var6) {
            Sprite var25 = LoginIdentifierKind.field_c[1];
            var25.drawAdditive(var9Lifetime1, -(var25.height >> 1) + var10Lifetime1, 256);
            return;
          }
          return;
        }
        this.field_f = var5;
        this.rebuildHotspotBounds((byte) -67);
        super.drawWidget((byte) 107, param1, param2, param3);
        var6 = this.field_B.getValidationStatus(true);
        TextWidgetRenderer var32 = (TextWidgetRenderer) ((Object) this.field_e);
        int var9Lifetime2 = param3 + this.field_p;
        int var10Lifetime2 = var32.getTextOriginY(param2, false, (UiWidget) (this)) + (var32.getTextLayout((byte) 86, (UiWidget) (this)).getLayoutHeight(0) >> 1);
        if (param0 <= 64) {
          return;
        }
        if (HardwareOpenGlRenderer.field_Pc == var6 ||
          var6 == LoginPanel.field_t) {
          Sprite var27 = LoginIdentifierKind.field_c[0];
          int var11Lifetime2 = var27.fullWidth << 1;
          int var12Lifetime2 = var27.fullHeight << 1;
          if (this.field_F == null) {
            this.field_F = new Sprite(var11Lifetime2, var12Lifetime2);
            ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
            var27.drawRotatedAbout(112, 144, var27.fullWidth << 4, var27.fullHeight << 4, -this.field_E << 10, 4096);
            FramedTextFieldPainter.popSoftwareRasterState(2765);
            this.field_F.drawAdditive(var9Lifetime2 - (var27.fullWidth >> 1), -var27.fullHeight + var10Lifetime2, 256);
            return;
          }
          if (this.field_F.width < var11Lifetime2) {
            this.field_F = new Sprite(var11Lifetime2, var12Lifetime2);
            ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
            var27.drawRotatedAbout(112, 144, var27.fullWidth << 4, var27.fullHeight << 4, -this.field_E << 10, 4096);
            FramedTextFieldPainter.popSoftwareRasterState(2765);
            this.field_F.drawAdditive(var9Lifetime2 - (var27.fullWidth >> 1), -var27.fullHeight + var10Lifetime2, 256);
            return;
          }
          if (this.field_F.height < var12Lifetime2) {
            this.field_F = new Sprite(var11Lifetime2, var12Lifetime2);
            ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
            var27.drawRotatedAbout(112, 144, var27.fullWidth << 4, var27.fullHeight << 4, -this.field_E << 10, 4096);
            FramedTextFieldPainter.popSoftwareRasterState(2765);
            this.field_F.drawAdditive(var9Lifetime2 - (var27.fullWidth >> 1), -var27.fullHeight + var10Lifetime2, 256);
            return;
          }
          ProxySocketConnector.bindSpriteAsRasterTarget(this.field_F, -14492);
          SoftwareRasterizer.clearFramebuffer();
          var27.drawRotatedAbout(112, 144, var27.fullWidth << 4, var27.fullHeight << 4, -this.field_E << 10, 4096);
          FramedTextFieldPainter.popSoftwareRasterState(2765);
          this.field_F.drawAdditive(var9Lifetime2 - (var27.fullWidth >> 1), -var27.fullHeight + var10Lifetime2, 256);
          return;
        }
        if (var6 == InstructionsAndAccountPromptText.field_a) {
          Sprite var28 = LoginIdentifierKind.field_c[2];
          var28.drawAdditive(var9Lifetime2, -(var28.height >> 1) + var10Lifetime2, 256);
          return;
        }
        if (OpenGlVolumeTextureData.field_a != var6) {
          return;
        }
        Sprite var29 = LoginIdentifierKind.field_c[1];
        var29.drawAdditive(var9Lifetime2, -(var29.height >> 1) + var10Lifetime2, 256);
    }

    final String getTooltipText(byte param0) {
        if (param0 <= -41) {
          return null;
        }
        ValidationStatusWidget.getPendingPolicyPagePath(106);
        return null;
    }

    static {
        field_C = new QuickChatParameterType(9, 0, 4, 1);
    }
}
