/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BitPacketBuffer extends PacketBuffer {
    private int field_z;
    private IsaacCipher field_v;
    private int field_y;
    static int[] field_w;
    static String field_x;

    BitPacketBuffer(byte[] param0) {
        super(param0);
    }

    final void writeBits(byte param0, int param1, int param2) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int var4;
        int var5;
        var5 = Vertigo2.field_L ? 1 : 0;
        param2 = param2 & WidgetAppearance.field_b[param1];
        while (param1 > this.field_y) {
          param1 = param1 - this.field_y;
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte)(this.payload[fieldTemp$1] + (param2 >>> param1));
          this.payload[this.position] = (byte) 0;
          this.field_y = 8;
        }
        var4 = -41 / ((62 - param0) / 36);
        if (this.field_y != param1) {
          this.field_y = this.field_y - param1;
          this.payload[this.position] = (byte)(this.payload[this.position] + (param2 << this.field_y));
          return;
        }
        fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(this.payload[fieldTemp$0] + param2);
        this.payload[this.position] = (byte) 0;
        this.field_y = 8;
        return;
    }

    final void beginBitWrite(boolean param0) {
        this.payload[this.position] = (byte) 0;
        this.field_y = 8;
        if (param0) {
          BitPacketBuffer.releaseDeclaredStaticReferences(42);
        }
    }

    final void writeCipheredByte(int param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(this.field_v.nextInt((byte) 72) + param0);
        if (param1 <= 117) {
          this.readBits((byte) -52, 85);
        }
    }

    final int readCipheredByte(byte param0) {
        int var2 = -43 / ((param0 + 50) / 46);
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        return 255 & this.payload[fieldTemp$0] - this.field_v.nextInt((byte) 72);
    }

    final static Sprite[] loadSpriteFramesByName(String param0, Archive param1, byte param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        Sprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param1.getGroupIdByName((byte) 126, param3);
          if (param2 != 34) {
            BitPacketBuffer.releaseDeclaredStaticReferences(66);
          }
          var5 = param1.getFileIdByName(var4_int, param0, 94);
          stackIn_3_0 = AccountTextValidationRequest.loadSpriteFramesById(var4_int, var5, param1, -2724);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("mi.VA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void beginBitAccess(int param0) {
        if (param0 != 0) {
          this.beginBitWrite(false);
          this.field_z = this.position * 8;
          return;
        }
        this.field_z = this.position * 8;
    }

    final int readBits(byte param0, int param1) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = Vertigo2.field_L ? 1 : 0;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        if (param0 >= -92) {
          field_w = (int[]) null;
        } else {
          var3 = this.field_z >> 3;
          var4 = 8 - (7 & this.field_z);
          this.field_z = this.field_z + param1;
          var5 = 0;
          while (param1 > var4) {
            incrementValue$0 = var3;
            var3++;
            var5 = var5 + ((WidgetAppearance.field_b[var4] & this.payload[incrementValue$0]) << param1 - var4);
            param1 = param1 - var4;
            var4 = 8;
          }
          if (var4 != param1) {
            var5 = var5 + (this.payload[var3] >> var4 - param1 & WidgetAppearance.field_b[param1]);
          } else {
            var5 = var5 + (this.payload[var3] & WidgetAppearance.field_b[var4]);
          }
          return var5;
        }
        var3Lifetime1 = this.field_z >> 3;
        var4Lifetime1 = 8 - (7 & this.field_z);
        this.field_z = this.field_z + param1;
        var5Lifetime1 = 0;
        while (param1 > var4Lifetime1) {
          incrementValue$1 = var3Lifetime1;
          var3Lifetime1++;
          var5Lifetime1 = var5Lifetime1 + ((WidgetAppearance.field_b[var4Lifetime1] & this.payload[incrementValue$1]) << param1 - var4Lifetime1);
          param1 = param1 - var4Lifetime1;
          var4Lifetime1 = 8;
        }
        if (var4Lifetime1 != param1) {
          var5Lifetime1 = var5Lifetime1 + (this.payload[var3Lifetime1] >> var4Lifetime1 - param1 & WidgetAppearance.field_b[param1]);
        } else {
          var5Lifetime1 = var5Lifetime1 + (this.payload[var3Lifetime1] & WidgetAppearance.field_b[var4Lifetime1]);
        }
        return var5Lifetime1;
    }

    final void readCipheredBytes(byte param0, int param1, byte[] param2, int param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 < 24) {
            field_x = (String) null;
          }
          for (var5_int = 0; var5_int < param1; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param2[param3 + var5_int] = (byte)(this.payload[fieldTemp$0] - this.field_v.nextInt((byte) 72));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("mi.WA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    final void setCipherSeed(int[] param0, int param1) {
        try {
          if (param1 < 33) {
            this.writeCipheredByte(40, -119);
          }
          this.field_v = new IsaacCipher(param0);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "mi.CB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void finishBitWrite(int param0) {
        if (~this.field_y > param0) {
          this.field_y = 8;
          this.position = this.position + 1;
        }
    }

    final void endBitAccess(byte param0) {
        this.position = (this.field_z + 7) / 8;
        if (param0 > -49) {
          this.field_v = (IsaacCipher) null;
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_w = null;
        field_x = null;
        if (param0 <= 79) {
          BitPacketBuffer.releaseDeclaredStaticReferences(84);
        }
    }

    BitPacketBuffer(int param0) {
        super(param0);
    }

    final static void selectGraphicsQualityPreset(int param0, int param1) {
        int var2;
        int var3;
        var3 = Vertigo2.field_L ? 1 : 0;
        if (param0 != -32460) {
          BitPacketBuffer.releaseDeclaredStaticReferences(53);
        }
        GrayscaleAverageTextureFilter.field_B = param1;
        var2 = param1;
        if (var2 == 0) {
          RichTextWidget.field_L = 1;
          PendingIntegerArrayRequest.field_q = false;
          EllipseTexturePrimitive.field_n = 1;
          TriangleRasterizer.field_i = true;
          PendingConnectionRequest.field_t = false;
          LevelCamera.field_r = false;
          HorizontalGradientTextureFilter.field_C = false;
          return;
        }
        if (var2 == 1) {
          EllipseTexturePrimitive.field_n = 0;
          PendingIntegerArrayRequest.field_q = false;
          TriangleRasterizer.field_i = true;
          HorizontalGradientTextureFilter.field_C = true;
          RichTextWidget.field_L = 1;
          PendingConnectionRequest.field_t = true;
          LevelCamera.field_r = true;
          return;
        }
        if (var2 != 2) {
          return;
        }
        LevelCamera.field_r = true;
        PendingConnectionRequest.field_t = true;
        EllipseTexturePrimitive.field_n = 0;
        PendingIntegerArrayRequest.field_q = true;
        HorizontalGradientTextureFilter.field_C = true;
        RichTextWidget.field_L = 0;
        TriangleRasterizer.field_i = false;
    }

    static {
        field_x = "Add <%0> to ignore list";
    }
}
