/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlphaWidgetContainer extends SingleChildWidgetContainer {
    int field_F;
    static EmailValidationError field_H;
    static IntrusiveDeque field_E;
    static EmailValidationError field_G;

    AlphaWidgetContainer(UiComponent param0) {
        super(param0.field_y, param0.field_z, param0.field_u, param0.field_j, (ComponentLayout) null, (WidgetEventListener) null);
        try {
          param0.setBounds(0, this.field_u, 0, this.field_j, 80);
          this.field_A = param0;
          this.field_F = 256;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "tf.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public AlphaWidgetContainer() {
        super(0, 0, 0, 0, (ComponentLayout) null, (WidgetEventListener) null);
        this.field_F = 256;
    }

    final static String readHuffmanCompressedText(PacketBuffer param0, int param1, int param2) {
        int var3_int = 0;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        String var5 = null;
        String stackIn_3_0 = null;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            var3_int = param0.readUnsignedSmart(-13583);
            if (var3_int > param2) {
              var3_int = param2;
            }
            var4 = new byte[var3_int];
            param0.position = param0.position + FleaPositionState.field_e.decodeHuffmanBytes(param0.payload, param0.position, 0, var3_int, var4, param1 - 1);
            var5 = Cp1252BufferSupport.decodeCp1252String(var3_int, 0, var4, param1);
            stackIn_3_0 = var5;
            return stackIn_3_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            stackIn_5_0 = "Cabbage";
            return stackIn_5_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("tf.DA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearDialogStatusReferences(int param0) {
        field_G = null;
        field_H = null;
        field_E = null;
        if (param0 == 0) {
          return;
        }
        PacketBuffer var2 = (PacketBuffer) null;
        AlphaWidgetContainer.readHuffmanCompressedText((PacketBuffer) null, 24, -4);
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        if (param3 != 0) {
          return;
        }
        if (this.field_A == null) {
          return;
        }
        if (this.field_F == 0) {
          return;
        }
        if (this.field_F == 256) {
          this.field_A.drawWidget(this.field_z + param0, this.field_y + param1, true, param3);
          return;
        }
        RgbSprite var6 = new RgbSprite(this.field_A.field_u, this.field_A.field_j);
        TextFieldValidator.pushSpriteRasterTarget(var6, 45);
        this.field_A.drawWidget(0, 0, param2, param3);
        AwardListRequest.restoreSavedRasterState(-107);
        var6.drawWithOpacity(this.field_y + param1, param0 + this.field_z, this.field_F);
    }

    final static byte[] readLocalizedGameTextResource(int param0, String param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            field_G = (EmailValidationError) null;
          }
          stackIn_3_0 = ProxyAuthenticationRequiredException.field_c.getFileByName(0, param1, "");
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("tf.EA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void resetProgressDialogAndOverlay(boolean param0) {
        if (AccountDialogState.field_a != null) {
          AccountDialogState.field_a.snapAndPruneDialogs(-110);
        }
        if (ProxyAuthenticationRequiredException.field_g != null) {
          ProxyAuthenticationRequiredException.field_g.freezeNormalProgressAnimation(100);
          if (!param0) {
            field_H = (EmailValidationError) null;
            ValidatedTextField.resetTooltipTracking(-33);
            return;
          }
          ValidatedTextField.resetTooltipTracking(-33);
          return;
        }
        if (param0) {
          ValidatedTextField.resetTooltipTracking(-33);
          return;
        }
        field_H = (EmailValidationError) null;
        ValidatedTextField.resetTooltipTracking(-33);
    }

    final static int integerPower(int param0, int param1, int param2) {
        int var3_int = 0;
        int var4 = 0;
        int stackIn_12_0 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = fleas.field_A ? 1 : 0;
        try {
          var3_int = 1;
          if (param2 != -2) {
            AlphaWidgetContainer.resetProgressDialogAndOverlay(false);
          }
          while (param1 > 1) {
            if ((1 & param1) != 0) {
              var3_int = var3_int * param0;
            }
            param0 = param0 * param0;
            param1 = param1 >> 1;
          }
          if (1 == param1) {
            stackIn_12_0 = var3_int * param0;
            return stackIn_12_0;
          }
          stackIn_14_0 = var3_int;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var3), "tf.CA(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_H = new EmailValidationError();
        field_G = new EmailValidationError();
    }
}
