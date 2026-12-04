/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class RandomAccessCacheFile {
    private RandomAccessFile field_d;
    static int field_h;
    private long field_a;
    private long field_e;
    static ConnectionPhase field_f;
    static QuickChatParameterType field_g;
    static ArgbSprite field_j;
    static byte[] field_i;
    static FixedCapacityNodeCache field_c;
    static String field_b;

    final static String characterToString(int param0, char param1) {
        if (param0 != 0) {
          RandomAccessCacheFile.clearStaticReferences(true);
        }
        return String.valueOf(param1);
    }

    final void write(int param0, int param1, byte[] param2, boolean param3) throws IOException {
        try {
          if ((long)param0 + this.field_a > this.field_e) {
            this.field_d.seek(this.field_e);
            this.field_d.write(1);
            throw new EOFException();
          }
          this.field_d.write(param2, param1, param0);
          if (param3) {
            RandomAccessCacheFile.clearStaticReferences(true);
          }
          this.field_a = this.field_a + (long)param0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "bj.F(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final long length(int param0) throws IOException {
        if (param0 != 0) {
          this.field_e = 50L;
        }
        return this.field_d.length();
    }

    protected final void finalize() throws Throwable {
        if (null != this.field_d) {
          System.out.println("");
          this.close(0);
        }
    }

    final void close(int param0) throws IOException {
        if (param0 != 0) {
          field_g = (QuickChatParameterType) null;
        }
        if (this.field_d != null) {
          this.field_d.close();
          this.field_d = null;
        }
    }

    RandomAccessCacheFile(File param0, String param1, long param2) throws IOException {
        int var5_int = 0;
        try {
          if (param2 == -1L) {
            param2 = 9223372036854775807L;
          }
          if (param0.length() > param2) {
            param0.delete();
          }
          this.field_d = new RandomAccessFile(param0, param1);
          this.field_e = param2;
          this.field_a = 0L;
          var5_int = this.field_d.read();
          if (var5_int != -1 &&
            !param1.equals("r")) {
            this.field_d.seek(0L);
            this.field_d.write(var5_int);
          }
          this.field_d.seek(0L);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "bj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final int read(int param0, byte param1, byte[] param2, int param3) throws IOException {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = 29 % ((param1 - 20) / 61);
          var5_int = this.field_d.read(param2, param3, param0);
          if (var5_int > 0) {
            this.field_a = this.field_a + (long)var5_int;
          }
          stackIn_3_0 = var5_int;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("bj.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        field_g = null;
        field_f = null;
        field_i = null;
        field_b = null;
        if (param0) {
          field_c = (FixedCapacityNodeCache) null;
        }
        field_j = null;
    }

    final void seek(long param0, boolean param1) throws IOException {
        if (param1) {
          return;
        }
        this.field_d.seek(param0);
        this.field_a = param0;
    }

    static {
        int var0 = 0;
        field_h = 0;
        field_f = new ConnectionPhase();
        field_g = new QuickChatParameterType(10, 2, 2, 0);
        field_i = new byte[4096];
        for (var0 = 0; var0 < 4096; var0++) {
          field_i[var0] = (byte)-56;
        }
        field_b = "You cannot chat to <%0> because <%0> is not in your friend list.";
        field_c = new FixedCapacityNodeCache(16);
    }
}
