/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    static volatile int field_b;
    static String field_c;
    static int field_e;
    private java.util.zip.Inflater field_d;
    static int[][] field_f;
    static ResourceArchive field_a;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 11) {
          return;
        }
        field_f = (int[][]) null;
        field_c = null;
    }

    final void decompress(int param0, byte[] param1, PacketBuffer param2) {
        try {
          Exception exception = null;
          RuntimeException runtimeException = null;
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          StringBuilder stackIn_18_1 = null;
          String stackIn_19_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (param0 != 8) {
              GzipDecompressor.clearSpriteDecodingBuffers(-58);
            }
            if (param2.payload[param2.position] == 31 &&
              -117 == param2.payload[param2.position + 1]) {
              if (this.field_d == null) {
                this.field_d = new java.util.zip.Inflater(true);
              }
              try {
                this.field_d.setInput(param2.payload, param2.position + 10, param2.payload.length - param2.position - 10 - 8);
                this.field_d.inflate(param1);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                exception = (Exception) (Object) decompiledCaughtException;
                this.field_d.reset();
                throw new RuntimeException("");
              }
              this.field_d.reset();
              return;
            }
            throw new RuntimeException("");
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            runtimeException = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = runtimeException;
            stackIn_15_1 = new StringBuilder().append("gk.B(").append(param0).append(',');
            if (param1 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
            if (param2 == null) {
              stackIn_19_2 = "null";
            } else {
              stackIn_19_2 = "{...}";
            }
            throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int floorModPositiveDivisor(int param0, int param1, byte param2) {
        int var3 = 0;
        int var3Lifetime1;
        if (param2 == 71) {
          var3 = -1 + param1 & param0 >> 31;
          return ((param0 >>> 31) + param0) % param1 + var3;
        }
        field_c = (String) null;
        var3Lifetime1 = -1 + param1 & param0 >> 31;
        return ((param0 >>> 31) + param0) % param1 + var3Lifetime1;
    }

    public GzipDecompressor() {
        this(-1, 1000000, 1000000);
    }

    final static void clearSpriteDecodingBuffers(int param0) {
        SingleChildWidgetContainer.field_x = null;
        StartupLogoRenderer.field_c = null;
        DualLinkDeque.field_b = null;
        BufferedRandomAccessFile.field_f = (byte[][]) null;
        IntegerDequeNode.field_m = null;
        if (param0 == 12428) {
          PendingLookupQuery.field_h = null;
          return;
        }
        GzipDecompressor.clearStaticReferences(-80);
        PendingLookupQuery.field_h = null;
    }

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    static {
        field_e = 64;
        field_b = 0;
        field_f = new int[][]{new int[]{17, 12, 8, 6, 6, 8, 10, 12, 11, 10}, new int[]{17, 12, 8, 6, 6, 8, 10, 13, 11, 10}, new int[]{18, 13, 8, 6, 6, 9, 10, 13, 12, 11}, new int[]{18, 13, 9, 7, 7, 10, 11, 14, 13, 11}, new int[]{19, 14, 10, 8, 8, 11, 12, 15, 14, 12}, new int[]{20, 16, 11, 9, 9, 12, 13, 16, 15, 14}, new int[]{22, 17, 13, 11, 11, 13, 15, 17, 16, 15}, new int[]{23, 19, 15, 13, 13, 15, 17, 19, 18, 17}, new int[]{25, 21, 17, 15, 15, 17, 18, 21, 20, 19}, new int[]{27, 22, 19, 17, 17, 19, 20, 23, 22, 21}, new int[]{29, 24, 21, 19, 19, 21, 22, 25, 24, 23}, new int[]{31, 27, 23, 21, 21, 23, 24, 27, 26, 25}, new int[]{33, 29, 25, 23, 23, 25, 27, 29, 28, 27}, new int[]{35, 31, 27, 25, 25, 27, 29, 31, 30, 29}, new int[]{37, 33, 29, 27, 27, 29, 31, 33, 32, 31}, new int[]{38, 34, 31, 29, 29, 31, 33, 35, 34, 33}, new int[]{40, 36, 33, 31, 31, 33, 34, 36, 36, 35}, new int[]{42, 38, 34, 33, 33, 35, 36, 38, 37, 36}, new int[]{43, 39, 36, 34, 34, 36, 38, 40, 39, 38}, new int[]{45, 41, 37, 36, 36, 38, 39, 41, 40, 39}, new int[]{46, 42, 39, 37, 37, 39, 40, 42, 41, 40}, new int[]{47, 43, 40, 38, 38, 40, 41, 43, 42, 41}, new int[]{47, 44, 40, 39, 39, 41, 42, 44, 43, 42}, new int[]{48, 44, 41, 39, 39, 41, 42, 44, 44, 43}, new int[]{48, 45, 41, 40, 40, 42, 43, 45, 44, 43}, new int[]{48, 45, 41, 40, 40, 42, 43, 45, 44, 43}, new int[]{48, 45, 41, 40, 40, 42, 43, 45, 44, 43}, new int[]{48, 44, 41, 39, 39, 41, 42, 44, 44, 43}, new int[]{47, 44, 40, 39, 39, 41, 42, 44, 43, 42}, new int[]{47, 43, 40, 38, 38, 40, 41, 43, 42, 41}, new int[]{46, 42, 39, 37, 37, 39, 40, 42, 41, 40}, new int[]{45, 41, 37, 36, 36, 38, 39, 41, 40, 39}, new int[]{43, 39, 36, 34, 34, 36, 38, 40, 39, 38}, new int[]{42, 38, 34, 33, 33, 35, 36, 38, 37, 36}, new int[]{40, 36, 33, 31, 31, 33, 34, 36, 36, 35}, new int[]{38, 34, 31, 29, 29, 31, 33, 35, 34, 33}, new int[]{37, 33, 29, 27, 27, 29, 31, 33, 32, 31}, new int[]{35, 31, 27, 25, 25, 27, 29, 31, 30, 29}, new int[]{33, 29, 25, 23, 23, 25, 27, 29, 28, 27}, new int[]{31, 27, 23, 21, 21, 23, 24, 27, 26, 25}, new int[]{29, 24, 21, 19, 19, 21, 22, 25, 24, 23}};
    }
}
