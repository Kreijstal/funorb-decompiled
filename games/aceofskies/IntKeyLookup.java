/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class IntKeyLookup {
    static int field_b;
    static CipherPacketBuffer incomingPacket;
    static boolean field_a;
    private int[] field_d;

    final static char decodeCp1252Byte(byte param0, int param1) {
        int var2 = param0 & 255;
        if (param1 != 29337) {
          field_b = 43;
          if (var2 == 0) {
            throw new IllegalArgumentException("" + Integer.toString(var2, 16));
          }
          if (128 > var2) {
            return (char)var2;
          }
          if (var2 < 160) {
            int var3 = ClientTimingAndSocketCleanupState.field_e[-128 + var2];
            if (var3 == 0) {
              var3 = 63;
            }
            var2 = var3;
          }
          return (char)var2;
        }
        if (var2 == 0) {
          throw new IllegalArgumentException("" + Integer.toString(var2, 16));
        }
        if (128 > var2) {
          return (char)var2;
        }
        if (var2 >= 160) {
          return (char)var2;
        }
        int var3Lifetime1 = ClientTimingAndSocketCleanupState.field_e[-128 + var2];
        if (var3Lifetime1 == 0) {
          var3Lifetime1 = 63;
        }
        int var2Lifetime1 = var3Lifetime1;
        return (char)var2Lifetime1;
    }

    final static void readFileIntoBuffer(byte param0, int param1, File param2, byte[] param3) throws IOException {
        try {
          DataInputStream var4 = new DataInputStream((InputStream) ((Object) new BufferedInputStream((InputStream) ((Object) new FileInputStream(param2)))));
          if (param0 > -64) {
            IntKeyLookup.clearStaticReferences(115);
          }
          try {
            var4.readFully(param3, 0, param1);
          } catch (EOFException eOFException) {
          }
          var4.close();
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "nm.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        incomingPacket = null;
        if (param0 > 39) {
          return;
        }
        IntKeyLookup.clearStaticReferences(-14);
    }

    final int findIndex(boolean param0, int param1) {
        if (!param0) {
          int var3 = -1 + (this.field_d.length >> 1);
          int var4 = param1 & var3;
          while (true) {
            int var5 = this.field_d[var4 + (var4 + 1)];
            if (var5 == -1) {
              return -1;
            }
            if (this.field_d[var4 + var4] == param1) {
              return var5;
            }
            var4 = 1 + var4 & var3;
          }
        }
        incomingPacket = (CipherPacketBuffer) null;
        int var3Lifetime1 = -1 + (this.field_d.length >> 1);
        int var4Lifetime1 = param1 & var3Lifetime1;
        while (true) {
          int var5Lifetime1 = this.field_d[var4Lifetime1 + (var4Lifetime1 + 1)];
          if (var5Lifetime1 == -1) {
            return -1;
          }
          if (this.field_d[var4Lifetime1 + var4Lifetime1] == param1) {
            return var5Lifetime1;
          }
          var4Lifetime1 = 1 + var4Lifetime1 & var3Lifetime1;
        }
    }

    IntKeyLookup(int[] param0) {
        String stackIn_17_2 = null;
        try {
          int var2_int = 1;
          while (var2_int <= (param0.length >> 1) + param0.length) {
            var2_int = var2_int << 1;
          }
          this.field_d = new int[var2_int + var2_int];
          for (int var3 = 0; var2_int + var2_int > var3; var3++) {
            this.field_d[var3] = -1;
          }
          for (int var3Lifetime1 = 0; param0.length > var3Lifetime1; var3Lifetime1++) {
            int var4 = -1 + var2_int & param0[var3Lifetime1];
            while (this.field_d[1 + var4 + var4] != -1) {
              var4 = -1 + var2_int & var4 + 1;
            }
            this.field_d[var4 + var4] = param0[var3Lifetime1];
            this.field_d[1 + (var4 + var4)] = var3Lifetime1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_16_0 = var2;
          StringBuilder stackIn_16_1 = new StringBuilder().append("nm.<init>(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
    }
}
