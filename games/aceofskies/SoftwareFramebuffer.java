/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoftwareFramebuffer implements Framebuffer {
    private SoftwareDepthBuffer field_f;
    static boolean field_e;
    static long field_g;
    int[] field_d;
    int field_b;
    int field_c;
    static String[] field_a;

    final static int pollJs5Connection(int param0) {
        OpenGlClientVertexSource.field_c.pollArchiveSources((byte) 95);
        if (MaskedPasswordFieldPainter.field_r.pollNetwork(param0 + param0)) {
          return 0;
        }
        return OpenGlRenderer.advanceArchiveServerHandshake(19078);
    }

    final static void openSupportWebsite(int param0, java.applet.Applet param1) {
        try {
          String stackIn_8_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              java.net.URL var2 = new java.net.URL(param1.getCodeBase(), "tosupport.ws");
              param1.getAppletContext().showDocument(CheckboxPainter.applyAppletSessionSettingsToUrl(param1, var2, -69), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              Exception var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            int var2_int = -36 / ((-4 - param0) / 53);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            RuntimeException var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            RuntimeException stackIn_7_0 = var2_ref2;
            StringBuilder stackIn_7_1 = new StringBuilder().append("lb.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_8_2 = "null";
            } else {
              stackIn_8_2 = "{...}";
            }
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    SoftwareFramebuffer(JavaSoftwareRenderer param0, RenderSprite param1, SoftwareDepthBuffer param2) {
        String stackIn_14_2 = null;
        String stackIn_17_2 = null;
        String stackIn_20_2 = null;
        try {
          boolean decompiledSharedTail0 = !(!(param1 instanceof BinaryAlphaJavaSoftwareSprite));
          if (!decompiledSharedTail0) {
            if (!(param1 instanceof AlphaBlendedJavaSoftwareSprite)) {
              throw new RuntimeException();
            }
            AlphaBlendedJavaSoftwareSprite var5 = (AlphaBlendedJavaSoftwareSprite) (param1);
            this.field_b = var5.field_p;
            this.field_c = var5.field_o;
            this.field_d = var5.field_E;
            decompiledSharedTail0 = (AceOfSkies.obfuscationControl);
          }
          if (decompiledSharedTail0) {
            BinaryAlphaJavaSoftwareSprite var6 = (BinaryAlphaJavaSoftwareSprite) (param1);
            this.field_b = var6.field_p;
            this.field_c = var6.field_o;
            this.field_d = var6.field_E;
          }
          if (param2 != null) {
            this.field_f = param2;
            if (this.field_f.field_a == this.field_c &&
              this.field_f.field_g == this.field_b) {
              return;
            }
            throw new RuntimeException();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_13_0 = runtimeException;
          StringBuilder stackIn_13_1 = new StringBuilder().append("lb.<init>(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          StringBuilder stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          StringBuilder stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static void writeAchievementStateRequest(int param0, int param1) {
        if (param1 == 0) {
          CipherPacketBuffer var2 = LegacyOpenGlCubeTexture.outgoingPacket;
          var2.writeCipheredOpcode(109, param0);
          var2.writeByte(param1 - 1336879960, 1);
          var2.writeByte(-1336879960, 2);
          return;
        }
        field_e = true;
        CipherPacketBuffer var2Lifetime1 = LegacyOpenGlCubeTexture.outgoingPacket;
        var2Lifetime1.writeCipheredOpcode(109, param0);
        var2Lifetime1.writeByte(param1 - 1336879960, 1);
        var2Lifetime1.writeByte(-1336879960, 2);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 < 18) {
          return;
        }
        field_a = null;
    }

    final static boolean containsNameOrReverse(String param0, String param1, int param2) {
        String stackIn_9_2 = null;
        String stackIn_12_2 = null;
        try {
          param0 = HardwareQuadBuffers.replaceCharacter('_', -128, param0, "");
          String var3 = IntrusiveNodeHashTable.reverseText(param0, 0);
          int var4 = -32 % ((param2 + 6) / 63);
          boolean stackIn_5_0 = (param1.indexOf(param0) != -1) || (-1 != param1.indexOf(var3));
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_8_0 = var3_ref;
          StringBuilder stackIn_8_1 = new StringBuilder().append("lb.B(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          StringBuilder stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_g = 0L;
        field_a = new String[]{"Knight of Skies", "King of Skies", "Ace of Skies", "Squadron Leader", "Flying Fortress", "Veteran", "Defender of the Realm", "Top Gun", "Kamikaze"};
        field_e = true;
    }
}
