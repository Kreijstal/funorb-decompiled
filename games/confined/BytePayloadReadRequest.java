/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BytePayloadReadRequest extends IntrusiveNode {
    static EmailValidationError field_p;
    static volatile int field_n;
    static PcmSample field_o;
    static int field_q;
    static int field_m;

    final static void computeJustifiedCaretPositions(BitmapFont param0, TextLineMetrics param1, String param2, int param3, int param4) {
        int var7 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = Confined.field_J ? 1 : 0;
        try {
          if (param4 != 3694) {
            field_o = (PcmSample) null;
          }
          var5_int = 0;
          var6 = -1;
          for (var7 = 1; param2.length() > var7; var7++) {
            var8 = param2.charAt(var7);
            if (var8 == 60) {
              var6 = param1.field_e[0] + ((var5_int >> 8) + param0.stringWidth(param2.substring(0, var7)));
            }
            if (var6 == -1) {
              if (var8 == 32) {
                var5_int = var5_int + param3;
              }
              param1.field_e[var7] = param1.field_e[0] + (var5_int >> 8) + (param0.stringWidth(param2.substring(0, var7 + 1)) - param0.charWidth((char) var8));
            } else {
              param1.field_e[var7] = var6;
            }
            if (var8 == 62) {
              var6 = -1;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("pe.B(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void openSupportPage(int param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              var2 = new java.net.URL(param1.getCodeBase(), "tosupport.ws");
              if (param0 > -47) {
                BytePayloadReadRequest.clearBytePayloadSupportStatics(106);
              }
              param1.getAppletContext().showDocument(WidgetAppearance.applyAppletContextToUrl(var2, (byte) -33, param1), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("pe.C(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearBytePayloadSupportStatics(int param0) {
        if (param0 <= 24) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          BytePayloadReadRequest.clearSessionAndReloadApplet((java.applet.Applet) null, (byte) -46);
        }
        field_o = null;
        field_p = null;
    }

    final static void clearSessionAndReloadApplet(java.applet.Applet param0, byte param1) {
        try {
          FullscreenNoticeType.writeAppletSessionCookie(param0, "", -81);
          AlphaWidgetContainer.reloadAppletPage((byte) 74, param0);
          if (param1 != 11) {
            field_o = (PcmSample) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "pe.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private BytePayloadReadRequest() throws Throwable {
        throw new Error();
    }

    final static boolean pollIncomingGamePacket(int[] param0, int param1) {
        int var5_int = 0;
        int var6 = 0;
        int stackIn_18_0 = 0;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedServerPacket var4_ref_hc = null;
        int var4 = 0;
        DelayedServerPacket var5 = null;
        int var7 = 0;
        var7 = Confined.field_J ? 1 : 0;
        try {
          if (param1 >= -63) {
            field_o = (PcmSample) null;
          }
          if (SecondaryNodeDeque.field_f != AccountConnectionState.field_d) {
            return false;
          }
          var2_long = ClientTimeAndListSupport.correctedCurrentTimeMillis(-3);
          if (ArchiveProvider.field_b != 0 &&
            GuestPlayConfirmationForm.field_S < 0) {
            var4_ref_hc = (DelayedServerPacket) (StatefulWidgetStyle.field_w.beginForward(-121));
            if (var4_ref_hc != null &&
              var4_ref_hc.field_r < var2_long) {
              var4_ref_hc.unlink(true);
              EncodedNameLoginCredentials.field_i = var4_ref_hc.field_q.length;
              QuickChatParameterType.field_c.position = 0;
              for (var5_int = 0; var5_int < EncodedNameLoginCredentials.field_i; var5_int++) {
                QuickChatParameterType.field_c.payload[var5_int] = var4_ref_hc.field_q[var5_int];
              }
              ProxyAuthenticationRequiredException.field_c = AsyncUrlDownload.field_c;
              AsyncUrlDownload.field_c = PasswordFieldRenderer.field_y;
              PasswordFieldRenderer.field_y = Confined.field_F;
              Confined.field_F = var4_ref_hc.field_o;
              return true;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_42_0 = var2;
          stackIn_42_1 = new StringBuilder().append("pe.D(");
          if (param0 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',').append(param1).append(')').toString());
        }
        stackIn_18_0 = GuestPlayConfirmationForm.field_S;
        try {
          while (true) {
            if (stackIn_18_0 < 0) {
              QuickChatParameterType.field_c.position = 0;
              if (!ProgressDialog.pollIncomingBytes(1, (byte) -113)) {
                return false;
              }
              GuestPlayConfirmationForm.field_S = QuickChatParameterType.field_c.readCipheredByte(-1);
              QuickChatParameterType.field_c.position = 0;
              EncodedNameLoginCredentials.field_i = param0[GuestPlayConfirmationForm.field_S];
            }
            if (!PacketAndLoadingSupport.pollLengthPrefixedAccountPacket(-111)) {
              return false;
            }
            if (ArchiveProvider.field_b == 0) {
              ProxyAuthenticationRequiredException.field_c = AsyncUrlDownload.field_c;
              AsyncUrlDownload.field_c = PasswordFieldRenderer.field_y;
              PasswordFieldRenderer.field_y = Confined.field_F;
              Confined.field_F = GuestPlayConfirmationForm.field_S;
              GuestPlayConfirmationForm.field_S = -1;
              return true;
            }
            var4 = ArchiveProvider.field_b;
            if (0.0 != PasswordValidator.field_i) {
              var4 = (int)((double)var4 + AgeValidator.field_h.nextGaussian() * PasswordValidator.field_i);
              if (var4 < 0) {
                var4 = 0;
              }
            }
            var5 = new DelayedServerPacket((long)var4 + var2_long, GuestPlayConfirmationForm.field_S, new byte[EncodedNameLoginCredentials.field_i]);
            for (var6 = 0; var6 < EncodedNameLoginCredentials.field_i; var6++) {
              var5.field_q[var6] = QuickChatParameterType.field_c.payload[var6];
            }
            StatefulWidgetStyle.field_w.addLast((IntrusiveNode) (var5), (byte) -93);
            GuestPlayConfirmationForm.field_S = -1;
            stackIn_18_0 = GuestPlayConfirmationForm.field_S;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2 = decompiledCaughtException;
          stackIn_42_0 = var2;
          stackIn_42_1 = new StringBuilder().append("pe.D(");
          if (param0 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_n = 0;
        field_p = new EmailValidationError();
    }
}
