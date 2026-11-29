/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AccountValidationSupport {
    static int field_c;
    private static long[] field_a;
    static String field_b;
    static String field_d;

    final static void updateNameSuggestionPanels(int param0, String[] param1) {
        try {
          if (AccountDialogResources.field_b != null) {
            AccountDialogResources.field_b.field_M.setNameSuggestions(param1, -121);
          }
          if (UnderlinedTextRenderer.field_g != null) {
            UnderlinedTextRenderer.field_g.field_I.setNameSuggestions(param1, -123);
          }
          int var2_int = -62 % ((param0 + 12) / 62);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ci.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_b = null;
        if (param0 != 2) {
          AccountValidationSupport.clearStaticReferences(-22);
        }
        field_a = null;
    }

    final static EmailAvailabilityRequest createEmailAvailabilityRequest(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        EmailAvailabilityRequest stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 98 / ((param0 + 18) / 60);
          stackIn_1_0 = new EmailAvailabilityRequest(param1);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("ci.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final static void closeClientCacheResources(int param0) {
        try {
          int var1_int = 0;
          IOException iOException = null;
          int var3 = 0;
          Throwable decompiledCaughtException = null;
          RuntimeException var1 = null;
          IOException var2 = null;
          var3 = Torquing.field_u;
          try {
            if (param0 != 0) {
              field_b = (String) null;
            }
            if (null != ArchiveClientState.field_c) {
              ArchiveClientState.field_c.close((byte) -101);
            }
            if (null != QuickChatPhraseCache.field_a) {
              QuickChatPhraseCache.field_a.shutdown((byte) -95);
            }
            if (null != DropTargetWidgetContainer.field_F) {
              try {
                DropTargetWidgetContainer.field_F.close(false);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (TextLayout.field_b != null) {
              for (var1_int = 0; TextLayout.field_b.length > var1_int; var1_int++) {
                if (TextLayout.field_b[var1_int] != null) {
                  try {
                    TextLayout.field_b[var1_int].close(false);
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
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1), "ci.E(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int signedBitLength(int param0, int param1) {
        int var2;
        int var2Lifetime1;
        if (param0 == 0) {
          return 0;
        }
        if (param0 > 0) {
          var2 = 1;
          if (65535 < param0) {
            var2 += 16;
            param0 = param0 >> 16;
          }
          if (param0 > 255) {
            param0 = param0 >> 8;
            var2 += 8;
          }
          if (param0 > 15) {
            var2 += 4;
            param0 = param0 >> 4;
          }
          if (3 < param0) {
            param0 = param0 >> 2;
            var2 += 2;
          }
          if (param0 > 1) {
            param0 = param0 >> 1;
            var2++;
          }
          return var2;
        }
        var2Lifetime1 = param1;
        if (param0 < -65536) {
          param0 = param0 >> 16;
          var2Lifetime1 += 16;
        }
        if (param0 < -256) {
          var2Lifetime1 += 8;
          param0 = param0 >> 8;
        }
        if (param0 < -16) {
          param0 = param0 >> 4;
          var2Lifetime1 += 4;
        }
        if (param0 < -4) {
          param0 = param0 >> 2;
          var2Lifetime1 += 2;
        }
        if (param0 < -2) {
          param0 = param0 >> 1;
          var2Lifetime1++;
        }
        return var2Lifetime1;
    }

    static {
        int var2 = 0;
        int var3 = 0;
        long var0;
        field_a = new long[256];
        field_b = "Password is valid";
        for (var2 = 0; var2 < 256; var2++) {
          var0 = (long)var2;
          for (var3 = 0; 8 > var3; var3++) {
            if (1L == (var0 & 1L)) {
              var0 = var0 >>> 1 ^ -3932672073523589310L;
            } else {
              var0 = var0 >>> 1;
            }
          }
          field_a[var2] = var0;
        }
        field_d = "Waiting for extra data";
    }
}
