/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class EmailSyntaxResult {
    static RgbSprite[] field_c;
    static String field_d;
    static String field_f;
    static char[] field_a;
    static String[] field_b;
    static long field_e;

    final static void setChessScreenMenuLayout(int[] param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          if (param6 != 27690) {
            field_e = -20L;
          }
          ChessMatchStatsSubmission.field_q[param4] = param0;
          ChessMatchStatsSubmission.field_k[param4] = param5;
          ChessMatchStatsSubmission.field_r[param4] = param1;
          ChessMatchStatsSubmission.field_m[param4] = param3;
          ChessMatchStatsSubmission.field_y[param4] = param2;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "sa.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 != -20127) {
          return;
        }
        field_a = null;
        field_c = null;
        field_f = null;
        field_b = null;
    }

    final static void writeClientRandomSeed(PacketBuffer param0, int param1) {
        try {
          int var5 = 0;
          byte[] var2 = null;
          int var3 = 0;
          int var4_int = 0;
          Exception var4 = null;
          int var6 = 0;
          byte[] var7 = null;
          byte[] var8 = null;
          byte[] var9 = null;
          byte[] var10 = null;
          byte[] var11 = null;
          RuntimeException stackIn_19_0 = null;
          StringBuilder stackIn_19_1 = null;
          String stackIn_20_2 = null;
          Throwable decompiledCaughtException = null;
          RuntimeException var2_ref = null;
          var6 = Chess.field_G;
          try {
            var3 = 40 % ((30 - param1) / 62);
            var10 = new byte[24];
            var8 = var10;
            var7 = var8;
            var11 = var7;
            var9 = var11;
            var2 = var9;
            if (null != DiskArchiveRequest.field_z) {
              try {
                DiskArchiveRequest.field_z.seek(0L, 0);
                DiskArchiveRequest.field_z.readFully(0, var10);
                for (var4_int = 0; 24 > var4_int; var4_int++) {
                  if (0 == var11[var4_int]) {
                    continue;
                  }
                  break;
                }
                if (24 <= var4_int) {
                  throw new IOException();
                }
              } catch (java.lang.Exception decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var4 = (Exception) (Object) decompiledCaughtException;
                for (var5 = 0; var5 < 24; var5++) {
                  var2[var5] = (byte)-1;
                }
              }
              param0.writeBytes(var11, (byte) -45, 0, 24);
            } else {
              param0.writeBytes(var11, (byte) -45, 0, 24);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_19_0 = var2_ref;
            stackIn_19_1 = new StringBuilder().append("sa.C(");
            if (param0 == null) {
              stackIn_20_2 = "null";
            } else {
              stackIn_20_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static MouseWheelInput createMouseWheelInput(int param0) {
        try {
          Throwable var1 = null;
          MouseWheelInput stackIn_3_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (param0 != 24) {
              EmailSyntaxResult.createMouseWheelInput(-8);
            }
            stackIn_3_0 = (MouseWheelInput) (Class.forName("MouseWheelHandler").newInstance());
            return stackIn_3_0;
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = decompiledCaughtException;
            return null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_f = "Staff impersonation";
        field_d = "From <%0>: ";
        field_a = new char[]{(char)95, (char)97, (char)98, (char)99, (char)100, (char)101, (char)102, (char)103, (char)104, (char)105, (char)106, (char)107, (char)108, (char)109, (char)110, (char)111, (char)112, (char)113, (char)114, (char)115, (char)116, (char)117, (char)118, (char)119, (char)120, (char)121, (char)122, (char)48, (char)49, (char)50, (char)51, (char)52, (char)53, (char)54, (char)55, (char)56, (char)57};
    }
}
