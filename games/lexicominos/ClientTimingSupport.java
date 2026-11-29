/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientTimingSupport {
    static int field_c;
    static String field_b;
    static long field_a;

    final static void reloadAppletPage(int param0, java.applet.Applet param1) {
        try {
          String var2 = null;
          int var3 = 0;
          String var4 = null;
          java.net.URL var5 = null;
          RuntimeException stackIn_11_0 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              var2 = param1.getDocumentBase().getFile();
              var3 = var2.indexOf('?');
              var4 = "reload.ws";
              if (var3 >= 0) {
                var4 = var4 + var2.substring(var3);
              }
              if (param0 != 20104) {
                return;
              }
              var5 = new java.net.URL(param1.getCodeBase(), var4);
              param1.getAppletContext().showDocument(ViewportSizingController.rewriteAppletNavigationUrl(3, var5, param1), "_self");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_11_0 = var2_ref2;
            stackIn_11_1 = new StringBuilder().append("rf.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static java.net.URL rewriteAppletUrlContext(int param0, java.net.URL param1, String param2, int param3, String param4) {
        try {
          StringBuilder discarded$0 = null;
          StringBuilder discarded$1 = null;
          StringBuilder discarded$2 = null;
          StringBuilder discarded$3 = null;
          StringBuilder discarded$4 = null;
          StringBuilder discarded$5 = null;
          StringBuilder discarded$6 = null;
          StringBuilder discarded$7 = null;
          StringBuilder discarded$8 = null;
          java.net.URL stackIn_39_0 = null;
          java.net.URL stackIn_41_0 = null;
          RuntimeException stackIn_44_0 = null;
          StringBuilder stackIn_44_1 = null;
          String stackIn_45_2 = null;
          StringBuilder stackIn_47_1 = null;
          String stackIn_48_2 = null;
          StringBuilder stackIn_50_1 = null;
          String stackIn_51_2 = null;
          Throwable decompiledCaughtException = null;
          String var5 = null;
          RuntimeException var5_ref = null;
          int var6 = 0;
          int var7_int = 0;
          StringBuilder var7 = null;
          Exception var8 = null;
          int var9 = 0;
          var9 = Lexicominos.field_L ? 1 : 0;
          try {
            var5 = param1.getFile();
            var6 = 0;
            while (true) {
              boolean decompiledFrameRemainder0 = true;
              if (var5.regionMatches(var6, "/l=", 0, 3)) {
                var7_int = var5.indexOf('/', var6 + 1);
                if ((0 <= var7_int) &&
                  (decompiledFrameRemainder0 = !(0 > param0))) {
                  var5 = var5.substring(0, var6) + var5.substring(var7_int);
                  continue;
                }
              }
              if (decompiledFrameRemainder0) {
                if (var5.regionMatches(var6, "/a=", 0, 3)) {
                  var7_int = var5.indexOf('/', 1 + var6);
                  if (var7_int >= 0) {
                    var6 = var7_int;
                    continue;
                  }
                }
                if (var5.regionMatches(var6, "/p=", 0, 3)) {
                  var7_int = var5.indexOf('/', 1 + var6);
                  if ((0 <= var7_int) &&
                    (decompiledFrameRemainder0 = (param4 != null))) {
                    var5 = var5.substring(0, var6) + var5.substring(var7_int);
                    continue;
                  }
                }
                if (decompiledFrameRemainder0) {
                  if (var5.regionMatches(var6, "/s=", 0, 3) ||
                    var5.regionMatches(var6, "/c=", 0, 3)) {
                    var7_int = var5.indexOf('/', var6 + 1);
                    if ((0 <= var7_int) &&
                      (decompiledFrameRemainder0 = (param2 != null))) {
                      var5 = var5.substring(0, var6) + var5.substring(var7_int);
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    var7 = new StringBuilder(var6);
                    discarded$0 = var7.append(var5.substring(0, var6));
                    if (param3 < param0) {
                      discarded$1 = var7.append("/l=");
                      discarded$2 = var7.append(Integer.toString(param0));
                    }
                    if (param4 != null &&
                      0 < param4.length()) {
                      discarded$3 = var7.append("/p=");
                      discarded$4 = var7.append(param4);
                    }
                    if (param2 != null &&
                      param2.length() > 0) {
                      discarded$5 = var7.append("/s=");
                      discarded$6 = var7.append(param2);
                    }
                    if (var6 >= var5.length()) {
                      discarded$7 = var7.append('/');
                    } else {
                      discarded$8 = var7.append(var5.substring(var6, var5.length()));
                    }
                    try {
                      stackIn_39_0 = new java.net.URL(param1, var7.toString());
                      return stackIn_39_0;
                    } catch (java.lang.Exception decompiledCaughtParameter0) {
                      decompiledCaughtException = decompiledCaughtParameter0;
                      var8 = (Exception) (Object) decompiledCaughtException;
                      var8.printStackTrace();
                      stackIn_41_0 = (java.net.URL) (param1);
                      return stackIn_41_0;
                    }
                  }
                }
              }
              var6 = var7_int;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_44_0 = var5_ref;
            stackIn_44_1 = new StringBuilder().append("rf.D(").append(param0).append(',');
            if (param1 == null) {
              stackIn_45_2 = "null";
            } else {
              stackIn_45_2 = "{...}";
            }
            stackIn_47_1 = ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',');
            if (param2 == null) {
              stackIn_48_2 = "null";
            } else {
              stackIn_48_2 = "{...}";
            }
            stackIn_50_1 = ((StringBuilder) (Object) stackIn_47_1).append(stackIn_48_2).append(',').append(param3).append(',');
            if (param4 == null) {
              stackIn_51_2 = "null";
            } else {
              stackIn_51_2 = "{...}";
            }
            throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_50_1).append(stackIn_51_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static boolean isSupportedCp1252KeyCharacter(byte param0, char param1) {
        int var3 = 0;
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Lexicominos.field_L ? 1 : 0;
        try {
          if ((param1 <= 0 ||
            param1 >= 128) &&
            (param1 < 160 ||
            param1 > 255)) {
            if (param0 != -10) {
              ClientTimingSupport.getReconnectInputThreshold(48);
            }
            if (0 != param1) {
              var6 = LocalizedStartupState.field_d;
              var2 = var6;
              for (var3 = 0; var3 < var6.length; var3++) {
                var4 = var6[var3];
                if (var4 == param1) {
                  return true;
                }
              }
            }
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var2_ref), "rf.F(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          return;
        }
        field_b = null;
    }

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        if (param0 != 0) {
          ClientTimingSupport.correctedCurrentTimeMillis(3);
        }
        long var1 = System.currentTimeMillis();
        if (!(var1 >= WidgetThemeAndTooltipStyle.field_g)) {
          BitPacketBuffer.field_k = BitPacketBuffer.field_k + (WidgetThemeAndTooltipStyle.field_g - var1);
        }
        WidgetThemeAndTooltipStyle.field_g = var1;
        return BitPacketBuffer.field_k + var1;
    }

    final static int signum(int param0, int param1) {
        if (param1 != 47) {
          return 5;
        }
        return param0 != 0 ? param0 < 0 ? -1 : 1 : 0;
    }

    final static int getReconnectInputThreshold(int param0) {
        if (param0 != 30448) {
          field_c = 74;
        }
        return ProgressMessageDialog.field_eb;
    }

    static {
        field_a = 0L;
    }
}
