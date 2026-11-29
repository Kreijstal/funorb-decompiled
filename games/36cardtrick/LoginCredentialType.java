/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class LoginCredentialType {
    int field_b;
    static int field_a;
    static PlatformTask field_c;
    static String field_d;

    final static long encodeBase37AccountName(CharSequence param0, int param1) {
        int var5 = 0;
        long stackIn_24_0 = 0L;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        int var4 = 0;
        int var6 = 0;
        int var7 = 0;
        var7 = Main.field_T;
        try {
          var2_long = 0L;
          var4 = param0.length();
          for (var5 = 0; var5 < var4; var5++) {
            var2_long = var2_long * 37L;
            var6 = param0.charAt(var5);
            if (65 <= var6 &&
              90 >= var6) {
              var2_long = var2_long + (long)(-65 + (var6 + 1));
            } else if (97 <= var6 &&
              122 >= var6) {
              var2_long = var2_long + (long)(-97 + (var6 + 1));
            } else {
              if (var6 >= 48 &&
                57 >= var6) {
                var2_long = var2_long + (long)(-21 + var6);
              }
            }
            if (var2_long < 177917621779460413L) {
              continue;
            }
            break;
          }
          if (param1 <= 57) {
            LoginCredentialType.flushOutgoingGamePackets((byte) 61, -85);
          }
          while (0L == var2_long % 37L) {
            if (var2_long != 0L) {
              var2_long = var2_long / 37L;
              continue;
            }
            break;
          }
          stackIn_24_0 = var2_long;
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("fe.A(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void flushOutgoingGamePackets(byte param0, int param1) {
        try {
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          if (param0 >= -22) {
            field_a = 102;
          }
          boolean decompiledFrameRemainder0 = true;
          if (GameConnectionState.field_j != null) {
            if (param1 >= 0) {
              decompiledFrameRemainder0 = (ClientRequestAndOverlayState.field_b == PendingScoreSubmission.field_q);
              if ((decompiledFrameRemainder0) && (NetworkArchiveRequest.field_r.position == 0 &&
                ClientClockAndStartupResources.correctedCurrentTimeMillis(90) > CheckboxWidget.field_E + 10000L)) {
                NetworkArchiveRequest.field_r.writeCipheredByte(param1, 0);
              }
            } else {
              if (NetworkArchiveRequest.field_r.position == 0 &&
                ClientClockAndStartupResources.correctedCurrentTimeMillis(90) > CheckboxWidget.field_E + 10000L) {
                NetworkArchiveRequest.field_r.writeCipheredByte(param1, 0);
              }
            }
            if (decompiledFrameRemainder0) {
              if (NetworkArchiveRequest.field_r.position > 0) {
                try {
                  GameConnectionState.field_j.queueWrite(0, (byte) -89, NetworkArchiveRequest.field_r.position, NetworkArchiveRequest.field_r.payload);
                  CheckboxWidget.field_E = ClientClockAndStartupResources.correctedCurrentTimeMillis(125);
                } catch (java.io.IOException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2 = (IOException) (Object) decompiledCaughtException;
                  GameConnectionCleanup.closeGameConnection((byte) -126);
                }
                NetworkArchiveRequest.field_r.position = 0;
              }
              return;
            }
          }
          NetworkArchiveRequest.field_r.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    LoginCredentialType(int param0) {
        this.field_b = param0;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_d = null;
        field_c = null;
        if (param0 != 17449) {
          LoginCredentialType.flushOutgoingGamePackets((byte) 108, 62);
        }
    }

    static {
        field_d = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled.";
        field_a = 80;
    }
}
