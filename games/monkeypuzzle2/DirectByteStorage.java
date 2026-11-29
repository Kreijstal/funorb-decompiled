/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DirectByteStorage extends ByteStorage {
    static int field_d;
    private java.nio.ByteBuffer buffer;
    static int field_e;

    final static void setFallbackPointerActionOnGuardMismatch(int param0) {
        if (param0 != -18753) {
          field_d = 4;
        }
    }

    final byte[] getBytes(int param0) {
        byte[] var3 = new byte[this.buffer.capacity()];
        byte[] var2 = var3;
        this.buffer.position(0);
        this.buffer.get(var3);
        if (param0 == -13913) {
          return var3;
        }
        return (byte[]) null;
    }

    DirectByteStorage() {
    }

    final static QuickChatParameterType findQuickChatParameterType(byte param0, int param1) {
        QuickChatParameterType[] var2;
        int var3;
        int var4;
        int var5;
        QuickChatParameterType[] var6;
        var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        var6 = DraggableWidgetContainer.getQuickChatParameterTypes(44);
        var2 = var6;
        var3 = 0;
        var4 = 105 / ((-2 - param0) / 61);
        while (var6.length > var3) {
          if (param1 == var6[var3].field_c) {
            return var6[var3];
          }
          var3++;
        }
        return null;
    }

    final static void drawTintedHorizontalThreeSlice(int param0, int param1, Sprite[] param2, int param3, int param4, byte param5) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param2 != null &&
            param0 > 0) {
            var6_int = param2[0].field_m;
            var7 = param2[2].field_m;
            var8 = param2[1].field_m;
            param2[0].drawTintedGray(param4, param3, param1);
            param2[2].drawTintedGray(-var7 + (param0 + param4), param3, param1);
            SoftwareRasterizer.saveClip(DiskArchiveRequest.field_u);
            SoftwareRasterizer.intersectClip(var6_int + param4, param3, param4 + param0 - var7, param2[1].field_n + param3);
            var9 = param4 + var6_int;
            var10 = -var7 + param0 + param4;
            if (param5 <= 24) {
              field_d = -36;
            }
            for (param4 = var9; param4 < var10; param4 = param4 + var8) {
              param2[1].drawTintedGray(param4, param3, param1);
            }
            SoftwareRasterizer.restoreClip(DiskArchiveRequest.field_u);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("ab.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void setBytes(int param0, byte[] param1) {
        try {
          this.buffer = java.nio.ByteBuffer.allocateDirect(param1.length);
          this.buffer.position(0);
          int var3_int = 117 / ((11 - param0) / 42);
          this.buffer.put(param1);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ab.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = 0;
    }
}
