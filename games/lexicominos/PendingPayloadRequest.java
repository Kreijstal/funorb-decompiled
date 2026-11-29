/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingPayloadRequest extends IntrusiveNode {
    static java.applet.Applet field_i;
    static int field_j;
    int field_k;
    byte[] field_h;

    final static void writeHybridEncryptedPayload(java.math.BigInteger param0, int param1, java.math.BigInteger param2, byte param3, PacketBuffer param4, int param5, byte[] param6) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int[] var12 = null;
        int[] var13 = null;
        int var9Lifetime1;
        var10 = Lexicominos.field_L ? 1 : 0;
        try {
          if (param3 != 84) {
            field_i = (java.applet.Applet) null;
          }
          var7_int = InteractiveWidget.alignLengthToEightBytes((byte) -21, param1);
          if (null == IntrusiveNode.field_e) {
            IntrusiveNode.field_e = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          for (var9 = 0; var9 < 4; var9++) {
            var8[var9] = IntrusiveNode.field_e.nextInt();
          }
          if (null == FloatingScoreLabel.field_m ||
            !(var7_int <= FloatingScoreLabel.field_m.payload.length)) {
            FloatingScoreLabel.field_m = new PacketBuffer(var7_int);
          }
          FloatingScoreLabel.field_m.position = 0;
          FloatingScoreLabel.field_m.writeBytes(param5, param6, 255, param1);
          FloatingScoreLabel.field_m.padZerosTo(var7_int, (byte) 82);
          FloatingScoreLabel.field_m.encryptXtea(-661454965, var13);
          if (null == WordBoard.field_z ||
            !(WordBoard.field_z.payload.length >= 100)) {
            WordBoard.field_z = new PacketBuffer(100);
          }
          WordBoard.field_z.position = 0;
          WordBoard.field_z.writeByte(10, -1);
          var11 = 0;
          var9Lifetime1 = var11;
          while (var11 < 4) {
            WordBoard.field_z.writeInt(var13[var11], -32287);
            var11++;
          }
          WordBoard.field_z.writeShort(112, param1);
          WordBoard.field_z.applyRsa(param3 ^ -11, param2, param0);
          param4.writeBytes(0, WordBoard.field_z.payload, param3 + 171, WordBoard.field_z.position);
          param4.writeBytes(0, FloatingScoreLabel.field_m.payload, 255, FloatingScoreLabel.field_m.position);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_23_0 = var7;
          stackIn_23_1 = new StringBuilder().append("tg.D(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    final static void drawAccountOverlay(boolean param0, boolean param1, int param2) {
        if (param1) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_f, SoftwareRasterizer.field_a, 0, 192);
        } else {
          SoftwareRasterizer.clearRaster();
        }
        DisplayMode.drawAccountDialogLayers((byte) -65, param1);
        int var3 = -78 % ((param2 + 61) / 51);
    }

    public static void clearRequestSupportApplet(int param0) {
        field_i = null;
        if (param0 != 0) {
          PendingPayloadRequest.drawAccountOverlay(true, false, 96);
        }
    }

    final static void configureMenuFrameStyles(NineSliceFrame param0, int param1, NineSliceFrame param2, int param3, int param4, int param5) {
        try {
          FullscreenFrameSupport.field_b = param5;
          DisplayMode.field_l = param3;
          GamePacketLengthTable.field_c = param2;
          if (param4 >= -99) {
            field_j = -2;
          }
          FieldValidationState.field_d = param0;
          AppletRuntimeResources.field_e = param1;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "tg.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    private PendingPayloadRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_j = 8;
    }
}
