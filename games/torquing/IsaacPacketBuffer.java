/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IsaacPacketBuffer extends PacketBuffer {
    static int field_u;
    static FrameTimer field_q;
    private IsaacCipher field_t;
    private int field_s;
    static MeshVertexCapacitySupport field_r;
    static String field_p;

    final void setCipherSeed(byte param0, int[] param1) {
        try {
          this.field_t = new IsaacCipher(param1);
          if (param0 >= -110) {
            byte[] var4 = (byte[]) null;
            this.readCipheredBytes(42, -84, (byte[]) null, 89);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "df.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 3) {
          return;
        }
        field_r = null;
        field_p = null;
        field_q = null;
    }

    final void writeCipheredOpcode(int param0, int param1) {
        int fieldTemp$0 = this.position;
        this.position = this.position + 1;
        this.payload[fieldTemp$0] = (byte)(this.field_t.nextInt((byte) -103) + param1);
        int var3 = -58 / ((param0 - 23) / 48);
    }

    final int readCipheredOpcode(boolean param0) {
        int fieldTemp$0 = 0;
        if (param0) {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          return 255 & this.payload[fieldTemp$0] - this.field_t.nextInt((byte) -103);
        }
        return -70;
    }

    IsaacPacketBuffer(byte[] param0) {
        super(param0);
    }

    final static void setStartupProgress(float param0, int param1, String param2) {
        try {
          DraggableWidgetContainer.field_E = param0;
          OutlinedBitmapFontFactory.field_b = param2;
          int var3_int = -112 % ((-29 - param1) / 32);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "df.L(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void beginBitAccess(byte param0) {
        this.field_s = this.position * 8;
        if (param0 > -1) {
          field_p = (String) null;
        }
    }

    final int readBits(int param0, int param1) {
        int incrementValue$0 = 0;
        int var7 = Torquing.field_u;
        int var3 = this.field_s >> 3;
        int var4 = -(7 & this.field_s) + 8;
        int var5 = 0;
        this.field_s = this.field_s + param0;
        while (var4 < param0) {
          incrementValue$0 = var3;
          var3++;
          var5 = var5 + ((ResourceArchive.field_h[var4] & this.payload[incrementValue$0]) << param0 - var4);
          param0 = param0 - var4;
          var4 = 8;
        }
        int var6 = -111 % ((param1 + 4) / 53);
        if (param0 != var4) {
          var5 = var5 + (this.payload[var3] >> -param0 + var4 & ResourceArchive.field_h[param0]);
        } else {
          var5 = var5 + (this.payload[var3] & ResourceArchive.field_h[var4]);
        }
        return var5;
    }

    IsaacPacketBuffer(int param0) {
        super(param0);
    }

    final static boolean readBooleanBit(IsaacPacketBuffer param0, int param1) {
        RuntimeException var2 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -23) {
            field_u = -22;
          }
          stackIn_5_0 = (1 == param0.readBits(1, 99));
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("df.E(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final void readCipheredBytes(int param0, int param1, byte[] param2, int param3) {
        int var5_int = 0;
        int fieldTemp$0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = Torquing.field_u;
        try {
          if (param1 != 8) {
            this.field_t = (IsaacCipher) null;
          }
          for (var5_int = 0; param3 > var5_int; var5_int++) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param2[var5_int + param0] = (byte)(this.payload[fieldTemp$0] - this.field_t.nextInt((byte) -103));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("df.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void drawUnclippedCubicCurve(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int var24 = 0;
        int var10_int = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int var34 = 0;
        int var35 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        var35 = Torquing.field_u;
        try {
          if (param2 != 26905) {
            IsaacPacketBuffer.drawUnclippedCubicCurve(0, -73, 61, -97, -92, -87, 106, -79, 59, 91);
          }
          if (param3 == param4 &&
            param5 == param8 &&
            param6 == param9 &&
            param1 == param0) {
            ShapeLineRasterizer.drawUnclippedShapeLine(param3, param5, param1, (byte) -128, param9, param7);
            return;
          }
          var10_int = param3;
          var11 = param5;
          var12 = 3 * param3;
          var13 = 3 * param5;
          var14 = 3 * param4;
          var15 = 3 * param8;
          var16 = 3 * param6;
          var17 = 3 * param0;
          var18 = param9 + (-var16 - (-var14 + param3));
          var19 = -var17 + (param1 + var15 - param5);
          var20 = var12 + (-var14 + var16 - var14);
          var21 = var13 + (var17 - var15) - var15;
          var22 = -var12 + var14;
          var23 = -var13 + var15;
          for (var24 = 128; 4096 >= var24; var24 += 128) {
            var25 = var24 * var24 >> 12;
            var26 = var24 * var25 >> 12;
            var27 = var18 * var26;
            var28 = var19 * var26;
            var29 = var20 * var25;
            var30 = var21 * var25;
            var31 = var22 * var24;
            var32 = var24 * var23;
            var33 = param3 + (var27 + (var29 + var31) >> 12);
            var34 = (var30 + var28 + var32 >> 12) + param5;
            ShapeLineRasterizer.drawUnclippedShapeLine(var10_int, var11, var34, (byte) -128, var33, param7);
            var11 = var34;
            var10_int = var33;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var10), "df.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    final void endBitAccess(int param0) {
        if (param0 <= -126) {
          this.position = (7 + this.field_s) / 8;
          return;
        }
        field_r = (MeshVertexCapacitySupport) null;
        this.position = (7 + this.field_s) / 8;
    }

    final static void clampAngularSpeed(int param0, double[] param1) {
        double var4 = 0.0;
        double var2_double = VectorMath3D.dotProduct3(param1, 10, param1, 10);
        if (param0 != 3) {
          return;
        }
        try {
          if (var2_double > 685.3891945200804) {
            var4 = 26.17993877991468 / Math.sqrt(var2_double);
            param1[10] = param1[10] * var4;
            param1[12] = param1[12] * var4;
            param1[11] = param1[11] * var4;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "df.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_u = 64;
        field_r = new MeshVertexCapacitySupport();
        field_p = "Type your age in years";
    }
}
