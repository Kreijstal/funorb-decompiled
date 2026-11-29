/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryLinkDeque {
    static int field_h;
    private DualLinkNode field_d;
    static String field_f;
    static long field_a;
    static IntrusiveDeque field_b;
    private DualLinkNode field_c;
    static int field_e;
    static String field_g;

    final DualLinkNode nextForward(byte param0) {
        DualLinkNode var2 = this.field_c;
        if (param0 != -122) {
          return (DualLinkNode) null;
        }
        if (this.field_d == var2) {
          this.field_c = null;
          return null;
        }
        this.field_c = var2.secondaryNext;
        return var2;
    }

    final static void drawHorizontalThreeSlice(RgbSprite[] param0, int param1, byte param2, int param3, int param4) {
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = Main.field_T;
        try {
          if (param0 != null &&
            param1 > 0) {
            var5_int = param0[0].field_l;
            var6 = param0[2].field_l;
            var7 = param0[1].field_l;
            param0[0].draw(param3, param4);
            param0[2].draw(param1 + param3 - var6, param4);
            SoftwareRasterizer.saveClip(ValidationResultCode.field_c);
            SoftwareRasterizer.intersectClip(var5_int + param3, param4, -var6 + param1 + param3, param4 + param0[1].field_k);
            if (param2 != -94) {
              return;
            }
            var8 = var5_int + param3;
            var9 = -var6 + param3 + param1;
            for (param3 = var8; var9 > param3; param3 = param3 + var7) {
              param0[1].draw(param3, param4);
            }
            SoftwareRasterizer.restoreClip(ValidationResultCode.field_c);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("cd.E(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final int countNodes(int param0) {
        int var4 = Main.field_T;
        int var2 = 0;
        DualLinkNode var3 = this.field_d.secondaryNext;
        if (param0 != 1) {
          field_h = 96;
          while (this.field_d != var3) {
            var3 = var3.secondaryNext;
            var2++;
          }
          return var2;
        }
        while (this.field_d != var3) {
          var3 = var3.secondaryNext;
          var2++;
        }
        return var2;
    }

    final static void drawTriangleWithTopVertexFirst(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9;
        var9 = Main.field_T;
        if (param0 >= param2) {
          if (param1 > param0) {
            BitPacketBuffer.rasterizeClippedTriangle(SoftwareRasterizer.field_j, param6, param0, param5, true, param4, param7, param2, param1);
          } else {
            if (param1 > param2) {
              BitPacketBuffer.rasterizeClippedTriangle(SoftwareRasterizer.field_j, param6, param1, param5, true, param7, param4, param2, param0);
            } else {
              BitPacketBuffer.rasterizeClippedTriangle(SoftwareRasterizer.field_j, param6, param2, param7, true, param5, param4, param1, param0);
            }
          }
        } else {
          if (param2 < param1) {
            BitPacketBuffer.rasterizeClippedTriangle(SoftwareRasterizer.field_j, param6, param2, param4, true, param5, param7, param0, param1);
          } else {
            if (param0 >= param1) {
              BitPacketBuffer.rasterizeClippedTriangle(SoftwareRasterizer.field_j, param6, param0, param7, true, param4, param5, param1, param2);
            } else {
              BitPacketBuffer.rasterizeClippedTriangle(SoftwareRasterizer.field_j, param6, param1, param4, true, param7, param5, param0, param2);
            }
          }
        }
        if (param3 == -1) {
          return;
        }
        field_f = (String) null;
    }

    final DualLinkNode removeFirst(int param0) {
        DualLinkNode var2 = this.field_d.secondaryNext;
        if (this.field_d != var2) {
          var2.unlinkSecondary(12);
          int var3 = -95 % ((param0 - 87) / 34);
          return var2;
        }
        return null;
    }

    final DualLinkNode beginForward(byte param0) {
        if (param0 > -96) {
          return (DualLinkNode) null;
        }
        DualLinkNode var2 = this.field_d.secondaryNext;
        if (var2 != this.field_d) {
          this.field_c = var2.secondaryNext;
          return var2;
        }
        this.field_c = null;
        return null;
    }

    final void addLast(byte param0, DualLinkNode param1) {
        if (null != param1.secondaryPrevious) {
          param1.unlinkSecondary(12);
        }
        param1.secondaryPrevious = this.field_d.secondaryPrevious;
        if (param0 >= -62) {
          return;
        }
        try {
          param1.secondaryNext = this.field_d;
          param1.secondaryPrevious.secondaryNext = param1;
          param1.secondaryNext.secondaryPrevious = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "cd.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public SecondaryLinkDeque() {
        this.field_d = new DualLinkNode();
        this.field_d.secondaryPrevious = this.field_d;
        this.field_d.secondaryNext = this.field_d;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        int var1 = 46 % ((-45 - param0) / 58);
        field_g = null;
        field_f = null;
    }

    static {
        field_f = "FPS:";
    }
}
