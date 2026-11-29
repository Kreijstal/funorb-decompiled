/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class DirectByteStorage extends ByteStorage {
    static int field_k;
    static Random field_j;
    private java.nio.ByteBuffer buffer;

    final static void drawClippedSpriteGlow(int param0, int param1, RgbSprite param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var9_int = 0;
        int var10 = 0;
        int var11 = 0;
        int var9_intLifetime1;
        int var10Lifetime1;
        try {
          if (param7 != 5120) {
            RgbSprite var12 = (RgbSprite) null;
            DirectByteStorage.drawClippedSpriteGlow(-46, 27, (RgbSprite) null, -27, -105, -46, -75, -59, 119);
          }
          var9_int = param4 + param8 + (param2.field_q - param3);
          var10 = param1 + (param8 + (param2.field_q + param4));
          var11 = param5 + param2.field_v + (param2.field_t >> 1);
          SoftwareRasterizer.intersectClip(var9_int, 0, var10, var11 + param0);
          param2.drawAdditive(-1 + param8, param5 - 1, param6);
          param2.drawAdditive(param8 - 1, param5 + 1, param6);
          SoftwareRasterizer.restoreClip(Cp1252TextDecoder.field_c);
          SoftwareRasterizer.intersectClip(1 + var9_int, 0, var10 + 1, var11 + param0);
          param2.drawAdditive(1 + param8, param5 - 1, param6);
          param2.drawAdditive(1 + param8, param5 + 1, param6);
          SoftwareRasterizer.restoreClip(Cp1252TextDecoder.field_c);
          var10Lifetime1 = -param3 + param8 + param2.field_q + (param2.field_w - param4);
          var9_intLifetime1 = param8 + param2.field_w + (param2.field_q - param4 - param1);
          SoftwareRasterizer.intersectClip(var9_intLifetime1, var11 - param0, var10Lifetime1, 480);
          param2.drawAdditive(param8 - 1, param5 - 1, param6);
          param2.drawAdditive(param8 - 1, 1 + param5, param6);
          SoftwareRasterizer.restoreClip(Cp1252TextDecoder.field_c);
          SoftwareRasterizer.intersectClip(1 + var9_intLifetime1, var11 - param0, 1 + var10Lifetime1, 480);
          param2.drawAdditive(param8 + 1, param5 - 1, param6);
          param2.drawAdditive(1 + param8, 1 + param5, param6);
          SoftwareRasterizer.restoreClip(Cp1252TextDecoder.field_c);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "qe.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    final byte[] getBytes(int param0) {
        byte[] var3 = null;
        if (param0 == 256) {
          var3 = new byte[this.buffer.capacity()];
          byte[] var2 = var3;
          this.buffer.position(0);
          this.buffer.get(var3);
          return var3;
        }
        return (byte[]) null;
    }

    public static void clearGlowSupportReference(int param0) {
        if (param0 == -1) {
          field_j = null;
          return;
        }
        RgbSprite var2 = (RgbSprite) null;
        DirectByteStorage.drawClippedSpriteGlow(112, -6, (RgbSprite) null, 97, -24, -108, -83, 92, -73);
        field_j = null;
    }

    final void setBytes(int param0, byte[] param1) {
        try {
          this.buffer = java.nio.ByteBuffer.allocateDirect(param1.length);
          if (param0 >= -97) {
            RgbSprite var4 = (RgbSprite) null;
            DirectByteStorage.drawClippedSpriteGlow(-71, 115, (RgbSprite) null, -77, 80, 37, 76, 99, 49);
          }
          this.buffer.position(0);
          this.buffer.put(param1);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "qe.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    DirectByteStorage() {
    }

    static {
        field_j = new Random();
    }
}
