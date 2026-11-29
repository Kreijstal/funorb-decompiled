/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DirectByteStorage extends ByteStorage {
    static int field_h;
    static Sprite[] field_g;
    static int field_i;
    private java.nio.ByteBuffer buffer;

    final byte[] getBytes(int param0) {
        byte[] var4 = new byte[this.buffer.capacity()];
        byte[] var2 = var4;
        this.buffer.position(0);
        int var3 = 12 / ((param0 - 74) / 44);
        this.buffer.get(var4);
        return var4;
    }

    final static boolean isAccountNameCheckRequested(byte param0) {
        if (param0 >= 72) {
          return DiskArchiveRequest.field_E == AccountUiStep.field_a ? true : false;
        }
        byte[] var2 = (byte[]) null;
        DirectByteStorage.createBitmapFontFromDecodedGlyphs(53, (byte[]) null);
        return DiskArchiveRequest.field_E == AccountUiStep.field_a ? true : false;
    }

    public static void clearBottomFrameSprites(int param0) {
        if (param0 != -17002) {
          DirectByteStorage.isAccountNameCheckRequested((byte) -29);
          field_g = null;
          return;
        }
        field_g = null;
    }

    final void setBytes(byte[] param0, byte param1) {
        try {
          this.buffer = java.nio.ByteBuffer.allocateDirect(param0.length);
          this.buffer.position(0);
          this.buffer.put(param0);
          int var3_int = -42 % ((param1 - 19) / 40);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "sa.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static CoverageBitmapFont createBitmapFontFromDecodedGlyphs(int param0, byte[] param1) {
        CoverageBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        CoverageBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            stackIn_2_0 = null;
            return (CoverageBitmapFont) (stackIn_2_0);
          }
          var2 = new CoverageBitmapFont(param1, ArchiveGroupLoadingStatus.field_c, RasterBuffer.field_c, ArchiveLoadStep.field_b, ClientClock.field_d, ObjectCacheEntry.field_w, ClientClock.field_b);
          if (param0 != 2376) {
            field_g = (Sprite[]) null;
          }
          ResizableModalDialog.clearSpriteDecoderScratch((byte) -62);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("sa.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    static int bitwiseAnd(int param0, int param1) {
        return param0 & param1;
    }

    DirectByteStorage() {
    }

    static {
    }
}
