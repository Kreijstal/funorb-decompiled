/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BoundedRandomAccessFile {
    private RandomAccessFile field_e;
    static AccountConnectionPhase field_a;
    private long field_d;
    private long field_c;
    static int field_b;

    final long length(byte param0) throws IOException {
        if (param0 != -115) {
          BoundedRandomAccessFile.writeProgressMarkerRequest(-61, -87);
          return this.field_e.length();
        }
        return this.field_e.length();
    }

    final static void writeProgressMarkerRequest(int param0, int param1) {
        CipherPacketBuffer var2 = CursorNodeHashTable.field_a;
        var2.writeCipheredByte(true, param1);
        var2.writeByte(87, 1);
        var2.writeByte(115, 2);
        int var3 = 61 / ((param0 - 61) / 46);
    }

    final void seek(int param0, long param1) throws IOException {
        this.field_e.seek(param1);
        int var4 = -33 / ((47 - param0) / 50);
        this.field_c = param1;
    }

    final void write(int param0, int param1, byte[] param2, int param3) throws IOException {
        if ((this.field_c + (long)param1) > this.field_d) {
          this.field_e.seek(this.field_d);
          this.field_e.write(1);
          throw new EOFException();
        }
        this.field_e.write(param2, param3, param1);
        if (param0 != -20832) {
          return;
        }
        try {
          this.field_c = this.field_c + (long)param1;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "fm.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    protected final void finalize() throws Throwable {
        if (null != this.field_e) {
          System.out.println("");
          this.close(0);
        }
    }

    final void close(int param0) throws IOException {
        if (param0 == 0) {
          if (this.field_e != null) {
            this.field_e.close();
            this.field_e = null;
          }
          return;
        }
        this.field_e = (RandomAccessFile) null;
        if (this.field_e != null) {
          this.field_e.close();
          this.field_e = null;
        }
    }

    final int read(boolean param0, byte[] param1, int param2, int param3) throws IOException {
        int var5_int = 0;
        RuntimeException var5 = null;
        int stackIn_5_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            BoundedRandomAccessFile.clearStaticReferences(53);
          }
          var5_int = this.field_e.read(param1, param2, param3);
          if (var5_int > 0) {
            this.field_c = this.field_c + (long)var5_int;
          }
          stackIn_5_0 = var5_int;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("fm.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    BoundedRandomAccessFile(File param0, String param1, long param2) throws IOException {
        int var5_int = 0;
        try {
          if (param2 == -1L) {
            param2 = 9223372036854775807L;
          }
          if (param2 < param0.length()) {
            param0.delete();
          }
          this.field_e = new RandomAccessFile(param0, param1);
          this.field_c = 0L;
          this.field_d = param2;
          var5_int = this.field_e.read();
          if (var5_int != -1 &&
            !param1.equals("r")) {
            this.field_e.seek(0L);
            this.field_e.write(var5_int);
          }
          this.field_e.seek(0L);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "fm.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 1) {
          field_a = (AccountConnectionPhase) null;
        }
    }

    static {
        field_a = new AccountConnectionPhase();
    }
}
