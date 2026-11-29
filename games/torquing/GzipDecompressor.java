/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class GzipDecompressor {
    static int field_c;
    static int[] field_e;
    static int field_b;
    private java.util.zip.Inflater field_d;
    static boolean field_a;

    final static boolean containsTextOrReverse(boolean param0, String param1, String param2) {
        String var3 = null;
        Sprite var4 = null;
        boolean stackIn_14_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          var3 = MenuSelectionInput.reverseString(param2, 31108);
          if (!param0) {
            var4 = (Sprite) null;
            GzipDecompressor.pushSpriteRasterTarget((byte) 108, (Sprite) null);
          }
          if (param1.indexOf(param2) != -1) {
            return true;
          }
          if (param1.indexOf(var3) != -1) {
            return true;
          }
          stackIn_14_0 = (param1.startsWith(param2)) || (param1.startsWith(var3)) || (param1.endsWith(param2)) || (param1.endsWith(var3));
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("tm.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static void fillHalfAlphaSpan(int param0, int param1, int param2, int[] param3, int param4) {
        int[] var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int[] var9 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Torquing.field_u;
        try {
          while (true) {
            param0--;
            if (param0 < 0) {
              if (param2 < -91) {
                return;
              }
              field_b = -71;
              return;
            }
            var9 = param3;
            var5 = var9;
            var6 = param1;
            var7 = param4;
            var9[var6] = var7 + FixedPointTrigSupport.bitwiseAnd(8355711, var9[var6] >> 1);
            param1++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_8_0 = var5_ref;
          stackIn_8_1 = new StringBuilder().append("tm.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void pushSpriteRasterTarget(byte param0, Sprite param1) {
        try {
          EmailValidationError.pushRasterState((byte) -78);
          SoftwareRasterizer.setRasterBuffer(param1.field_y, param1.field_w, param1.field_u);
          int var2_int = 10 % ((param0 + 52) / 47);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "tm.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void decompress(byte param0, PacketBuffer param1, byte[] param2) {
        try {
          Exception exception = null;
          RuntimeException var4 = null;
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          StringBuilder stackIn_18_1 = null;
          String stackIn_19_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (param1.payload[param1.position] == 31 &&
              param1.payload[1 + param1.position] == -117) {
              if (null == this.field_d) {
                this.field_d = new java.util.zip.Inflater(true);
              }
              try {
                this.field_d.setInput(param1.payload, 10 + param1.position, -param1.position - 18 + param1.payload.length);
                this.field_d.inflate(param2);
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                exception = (Exception) (Object) decompiledCaughtException;
                this.field_d.reset();
                throw new RuntimeException("");
              }
              this.field_d.reset();
              if (param0 == -67) {
                return;
              }
              field_e = (int[]) null;
              return;
            }
            throw new RuntimeException("");
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = var4;
            stackIn_15_1 = new StringBuilder().append("tm.C(").append(param0).append(',');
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
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public GzipDecompressor() {
        this(-1, 1000000, 1000000);
    }

    public static void resetStaticState(byte param0) {
        if (param0 != -12) {
          field_c = -16;
          field_e = null;
          return;
        }
        field_e = null;
    }

    private GzipDecompressor(int param0, int param1, int param2) {
    }

    static {
        field_e = new int[8192];
        field_a = true;
    }
}
