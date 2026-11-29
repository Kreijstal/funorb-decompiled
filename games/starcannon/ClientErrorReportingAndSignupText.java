/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ClientErrorReportingAndSignupText {
    static int field_c;
    static String field_e;
    static String field_d;
    static int field_b;
    static boolean[] field_a;

    public static void clearErrorReporterReferences(boolean param0) {
        if (!param0) {
          field_a = null;
          field_e = null;
          field_d = null;
          return;
        }
        String var2 = (String) null;
        ClientErrorReportingAndSignupText.reportClientError((Throwable) null, (String) null, (byte) 4);
        field_a = null;
        field_e = null;
        field_d = null;
    }

    final static byte[] decompressArchiveContainer(byte param0, byte[] param1) {
        byte[] stackIn_2_0 = null;
        byte[] stackIn_22_0 = null;
        byte[] stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        Throwable decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        byte[] var5 = null;
        int var5_int = 0;
        byte[] var6 = null;
        Object var7 = null;
        PacketBuffer var9 = null;
        byte[] var10 = null;
        byte[] var11 = null;
        byte[] var12 = null;
        byte[] var13 = null;
        try {
          if (param0 <= 10) {
            stackIn_2_0 = (byte[]) null;
            return stackIn_2_0;
          }
          var9 = new PacketBuffer(param1);
          var3 = var9.readUnsignedByte(7909);
          var4 = var9.readInt((byte) -97);
          if (var4 >= 0 && (TooltipAndIndexedSpriteSupport.field_c == 0 ||
            !(TooltipAndIndexedSpriteSupport.field_c < var4))) {
            if (var3 == 0) {
              var13 = new byte[var4];
              var11 = var13;
              var5 = var11;
              var9.readBytes(var4, (byte) 88, var13, 0);
              stackIn_24_0 = var5;
              return stackIn_24_0;
            }
            var5_int = var9.readInt((byte) -104);
            if (var5_int >= 0 && (TooltipAndIndexedSpriteSupport.field_c == 0 ||
              !(TooltipAndIndexedSpriteSupport.field_c < var5_int))) {
              var12 = new byte[var5_int];
              var10 = var12;
              var6 = var10;
              if (var3 != 1) {
                var7 = LoginMethodCookie.field_b;
                synchronized (var7) {
                  LoginMethodCookie.field_b.decompress(var9, true, var12);
                }
              } else {
                Bzip2Decompressor.decompress(var12, var5_int, param1, var4, 9);
              }
              stackIn_22_0 = var6;
              return stackIn_22_0;
            }
            throw new RuntimeException();
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("hc.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    final static void reportClientError(Throwable param0, String param1, byte param2) {
        try {
          PlatformTaskDispatcher stackIn_14_0;
          int stackIn_14_1;
          java.net.URL stackIn_14_2;
          java.net.URL stackIn_14_3;
          java.net.URL stackIn_14_4;
          StringBuilder stackIn_14_5;
          java.net.URL stackIn_15_2;
          java.net.URL stackIn_15_3;
          String stackIn_15_6;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          DataInputStream var5 = null;
          String var6 = null;
          String var7 = null;
          String var8 = null;
          String var9 = null;
          try {
            if (param2 < 54) {
              field_e = (String) null;
            }
            var3 = "";
            if (param0 != null) {
              var3 = SectorCacheStore.formatCompactExceptionTrace(param0, -17490);
            }
            if (param1 != null) {
              if (param0 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param1;
            }
            AppletWindowAndBenefitsState.printClientError((byte) -126, var3);
            var6 = DelayedPcmStream.replaceSubstring(-1, var3, "%3a", ":");
            var7 = DelayedPcmStream.replaceSubstring(-1, var6, "%40", "@");
            var8 = DelayedPcmStream.replaceSubstring(-1, var7, "%26", "&");
            var9 = DelayedPcmStream.replaceSubstring(-1, var8, "%23", "#");
            if (null == IterableNodeHashTable.field_b) {
              return;
            }
            stackIn_14_0 = LoginDialogAndElapsedTime.field_d;
            stackIn_14_1 = -10;
            stackIn_14_2 = null;
            stackIn_14_3 = null;
            stackIn_14_4 = IterableNodeHashTable.field_b.getCodeBase();
            stackIn_14_5 = new StringBuilder().append("clienterror.ws?c=").append(PowerOrbAndMembershipResources.field_f).append("&u=");
            if (null == PendingHighscoreSubmission.field_q) {
              stackIn_15_2 = null;
              stackIn_15_3 = null;
              stackIn_15_6 = "" + IndexedSpriteState.field_j;
            } else {
              stackIn_15_2 = null;
              stackIn_15_3 = null;
              stackIn_15_6 = PendingHighscoreSubmission.field_q;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_14_0).requestUrlStream((byte) stackIn_14_1, new java.net.URL(stackIn_14_4, ((StringBuilder) (Object) stackIn_14_5).append(stackIn_15_6).append("&v1=").append(PlatformTaskDispatcher.field_l).append("&v2=").append(PlatformTaskDispatcher.field_o).append("&e=").append(var9).toString()));
            while (var4.status == 0) {
              DebouncedFieldValidator.sleepMillis(-94, 1L);
            }
            if (var4.status == 1) {
              var5 = (DataInputStream) (var4.result);
              var5.read();
              var5.close();
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static AccountServiceResult createAccountSuggestionsResult(String[] args, int param1) {
        AccountServiceResult var2 = null;
        RuntimeException var2_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            field_e = (String) null;
          }
          var2 = new AccountServiceResult(false);
          var2.suggestions = args;
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("hc.A(");
          if (args == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void configureInterfaceTheme(int param0, BitmapFont param1, int param2, BitmapFont param3, int param4, HighscoreAndBackdropResources param5, int param6, int param7, int param8, int param9, HighscoreAndBackdropResources param10, int param11, HighscoreAndBackdropResources param12, byte param13, int param14, int param15, int param16, int param17, int param18, int param19, int param20) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        try {
          SpriteState.configureOverlayFontsAndLayout(640, param17, param1, param3);
          ProxyAuthenticationRequiredException.setMenuTextLayoutMetrics(-4797, param16, param19, param8, param15);
          if (param13 != -11) {
            field_e = (String) null;
          }
          DialogFrameAndLogoTiming.setMenuCenter(param0, (byte) -102, param20);
          MenuScreen.configureMenuButtonStyles(param12, param5, param2, -20, param18, param9);
          RadialSelectorWidget.configureDialogFrameStyle(param10, param11, param4, true);
          RotarySelectorRenderer.setMenuTextLayoutMetrics(param14, param6, (byte) -68, param7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_6_0 = var21;
          stackIn_6_1 = new StringBuilder().append("hc.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',').append(param16).append(',').append(param17).append(',').append(param18).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    final static String getLoginPasswordText(byte param0) {
        if (DualLinkNode.field_k == MenuScreen.field_a) {
          return MusicTrackData.field_D;
        }
        if (param0 < 93) {
          return (String) null;
        }
        return ClientExceptionSupport.field_b;
    }

    static {
        field_d = "Please send me news and updates (I can unsubscribe at any time)";
        field_e = "       ";
        field_b = 0;
    }
}
