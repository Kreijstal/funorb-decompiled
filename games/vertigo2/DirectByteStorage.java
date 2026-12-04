/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class DirectByteStorage extends ByteStorage {
    private java.nio.ByteBuffer buffer;
    static UiPanel field_j;
    static boolean field_g;
    static int field_h;

    public static void resetStaticState(byte param0) {
        field_j = null;
        if (param0 >= -40) {
          field_g = false;
        }
    }

    final static String getCurrentPlayerNameOrEmpty(int param0) {
        if (param0 != -15381) {
          field_g = false;
          if (ValidationStatusWidget.field_V == null) {
            return "";
          }
          return ValidationStatusWidget.field_V;
        }
        if (ValidationStatusWidget.field_V == null) {
          return "";
        }
        return ValidationStatusWidget.field_V;
    }

    final static void closeClientServices(int param0) {
        try {
          int var1_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var1 = null;
          RuntimeException var1_ref = null;
          IOException var2 = null;
          int var3 = 0;
          var3 = Vertigo2.field_L ? 1 : 0;
          try {
            if (param0 <= 34) {
              field_h = 5;
            }
            if (CheckboxSpriteStyle.field_e != null) {
              CheckboxSpriteStyle.field_e.close((byte) 9);
            }
            if (null != CanvasInputAndMusicPatchSupport.field_a) {
              CanvasInputAndMusicPatchSupport.field_a.shutdown(-82);
            }
            if (null != MultiplayerStatusMessages.field_g) {
              try {
                MultiplayerStatusMessages.field_g.close(-22473);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var1 = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (null != ProxyAuthenticationRequiredException.field_g) {
              for (var1_int = 0; ProxyAuthenticationRequiredException.field_g.length > var1_int; var1_int++) {
                if (ProxyAuthenticationRequiredException.field_g[var1_int] != null) {
                  try {
                    ProxyAuthenticationRequiredException.field_g[var1_int].close(-22473);
                  } catch (java.io.IOException decompiledCaughtParameter1) {
                    decompiledCaughtException = decompiledCaughtParameter1;
                    var2 = (IOException) (Object) decompiledCaughtException;
                  }
                }
              }
              return;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1_ref), "vb.E(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final byte[] getBytes(int param0) {
        byte[] var4 = new byte[this.buffer.capacity()];
        byte[] var2 = var4;
        this.buffer.position(0);
        this.buffer.get(var4);
        int var3 = 8 / ((param0 - 13) / 58);
        return var4;
    }

    final void setBytes(byte[] param0, boolean param1) {
        try {
          this.buffer = java.nio.ByteBuffer.allocateDirect(param0.length);
          if (!param1) {
            field_j = (UiPanel) null;
          }
          this.buffer.position(0);
          this.buffer.put(param0);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "vb.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    DirectByteStorage() {
    }

    static {
        field_g = true;
        field_h = 5;
    }
}
