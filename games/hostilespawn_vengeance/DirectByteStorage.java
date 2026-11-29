/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class DirectByteStorage extends ByteStorage {
    static String field_j;
    static boolean field_k;
    private java.nio.ByteBuffer buffer;
    static int field_o;
    static AmbientSoundLoop[] field_g;
    static String field_f;
    static String field_m;
    static String field_l;
    static boolean field_i;
    static java.awt.Frame field_n;

    final static String formatArchiveLoadProgress(String param0, ResourceArchive param1, String param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        String stackIn_3_0 = null;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1.ensureIndexLoaded(-15879)) {
            stackIn_3_0 = (String) (param2);
            return stackIn_3_0;
          }
          var4_int = 12 / ((3 - param3) / 60);
          stackIn_5_0 = param0 + " - " + param1.getArchiveLoadPercent(0) + "%";
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("md.K(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param3).append(')').toString());
        }
    }

    final void setBytes(int param0, byte[] param1) {
        try {
          this.buffer = java.nio.ByteBuffer.allocateDirect(param1.length);
          this.buffer.position(0);
          this.buffer.put(param1);
          if (param0 != 24) {
            field_l = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "md.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void closeArchiveServicesAndCacheFiles(int param0) {
        try {
          int var1_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var1 = null;
          RuntimeException var1_ref = null;
          IOException var2 = null;
          int var3 = 0;
          var3 = HostileSpawn.field_I ? 1 : 0;
          try {
            if (null != EditableTextField.field_N) {
              EditableTextField.field_N.close((byte) -128);
            }
            if (GameCanvas.field_c != null) {
              GameCanvas.field_c.shutdown(3);
            }
            if (null != AccountRegistrationPanel.field_K) {
              try {
                AccountRegistrationPanel.field_K.close(0);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var1 = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (param0 <= 15) {
              DirectByteStorage.closeArchiveServicesAndCacheFiles(-30);
            }
            if (null != NodeHashTableIterator.field_a) {
              for (var1_int = 0; NodeHashTableIterator.field_a.length > var1_int; var1_int++) {
                if (NodeHashTableIterator.field_a[var1_int] != null) {
                  try {
                    NodeHashTableIterator.field_a[var1_int].close(0);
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
            throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1_ref), "md.J(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void setAppletStartupMarker(int param0) {
        if (param0 >= -70) {
          field_l = (String) null;
          RichTextWidget.setAppletStartupMarker(BufferedRandomAccessFile.getActiveApplet(-1), 0);
          return;
        }
        RichTextWidget.setAppletStartupMarker(BufferedRandomAccessFile.getActiveApplet(-1), 0);
    }

    final byte[] getBytes(byte param0) {
        byte[] var3 = null;
        if (param0 <= -25) {
          var3 = new byte[this.buffer.capacity()];
          byte[] var2 = var3;
          this.buffer.position(0);
          this.buffer.get(var3);
          return var3;
        }
        return (byte[]) null;
    }

    public static void clearDirectByteStorageStatics(byte param0) {
        field_n = null;
        if (param0 >= 42) {
          field_f = null;
          field_l = null;
          field_j = null;
          field_g = null;
          field_m = null;
          return;
        }
        DirectByteStorage.setAppletStartupMarker(87);
        field_f = null;
        field_l = null;
        field_j = null;
        field_g = null;
        field_m = null;
    }

    DirectByteStorage() {
    }

    static {
        field_o = 0;
        field_k = true;
        field_m = "Completion time: <col=ffffff>";
        field_j = "Change display name";
        field_i = false;
        field_l = "The bridge console is in this room; walk up to it to download the data.";
    }
}
