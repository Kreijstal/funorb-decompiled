/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class ProxySocketConnector extends SocketConnector {
    private java.net.ProxySelector field_f;
    static String field_g;
    static boolean field_h;

    final static int advanceAccountLogin(int param0, String param1, String param2, int param3, int param4, boolean param5, String param6) {
        LoginFieldValue var7 = null;
        RuntimeException var7_ref = null;
        LoginFieldValue var8 = null;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 2) {
            field_g = (String) null;
          }
          var7 = new LoginFieldValue(param6);
          var8 = new LoginFieldValue(param1);
          stackIn_4_0 = ProxyAuthenticationRequiredException.advanceAccountLoginExchange(param4, var8, (byte) -9, param2, param0, param5, var7);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_8_0 = var7_ref;
          stackIn_8_1 = new StringBuilder().append("nl.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    ProxySocketConnector() {
        try {
          this.field_f = java.net.ProxySelector.getDefault();
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "nl.<init>()");
        }
    }

    private final java.net.Socket openSocketThroughProxy(int param0, java.net.Proxy param1) throws IOException {
        java.net.Socket stackIn_2_0 = null;
        Object stackIn_6_0 = null;
        java.net.Socket stackIn_19_0 = null;
        Object stackIn_24_0 = null;
        Object stackIn_26_0 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        Throwable decompiledCaughtException = null;
        java.net.SocketAddress var3 = null;
        RuntimeException var3_ref = null;
        java.net.InetSocketAddress var4 = null;
        int var5 = 0;
        Object var6 = null;
        Class var7 = null;
        Exception var7_ref = null;
        java.lang.reflect.Method var8 = null;
        Object var9 = null;
        java.lang.reflect.Method var10 = null;
        java.lang.reflect.Method var11 = null;
        java.lang.reflect.Method var12 = null;
        String var13 = null;
        String var14 = null;
        try {
          if (param1.type() == java.net.Proxy.Type.DIRECT) {
            stackIn_2_0 = this.openDirectSocket(-9008);
            return stackIn_2_0;
          }
          var3 = param1.address();
          if (!((Object) var3 instanceof java.net.InetSocketAddress)) {
            stackIn_6_0 = null;
            return (java.net.Socket) (stackIn_6_0);
          }
          var4 = (java.net.InetSocketAddress) ((Object) var3);
          var5 = 121 / ((-20 - param0) / 37);
          if (param1.type() != java.net.Proxy.Type.HTTP) {
            if (param1.type() != java.net.Proxy.Type.SOCKS) {
              stackIn_26_0 = null;
              return (java.net.Socket) (stackIn_26_0);
            }
            var6 = new java.net.Socket(param1);
            ((java.net.Socket) (var6)).connect((java.net.SocketAddress) ((Object) new java.net.InetSocketAddress(this.field_a, this.field_e)));
            stackIn_24_0 = var6;
            return (java.net.Socket) (stackIn_24_0);
          }
          var6 = null;
          try {
            var7 = Class.forName("sun.net.www.protocol.http.AuthenticationInfo");
            var8 = var7.getDeclaredMethod("getProxyAuth", new Class[]{String.class, Integer.TYPE});
            var8.setAccessible(true);
            var9 = var8.invoke((Object) null, new Object[]{var4.getHostName(), new Integer(var4.getPort())});
            if (null != var9) {
              var10 = var7.getDeclaredMethod("supportsPreemptiveAuthorization", new Class[]{});
              var10.setAccessible(true);
              if (((Boolean) (var10.invoke(var9, new Object[]{}))).booleanValue()) {
                var11 = var7.getDeclaredMethod("getHeaderName", new Class[]{});
                var11.setAccessible(true);
                var12 = var7.getDeclaredMethod("getHeaderValue", new Class[]{java.net.URL.class, String.class});
                var12.setAccessible(true);
                var13 = (String) (var11.invoke(var9, new Object[]{}));
                var14 = (String) (var12.invoke(var9, new Object[]{new java.net.URL("https://" + this.field_a + "/"), "https"}));
                var6 = var13 + ": " + var14;
              }
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var7_ref = (Exception) (Object) decompiledCaughtException;
          }
          stackIn_19_0 = this.openHttpProxyTunnel(var4.getHostName(), 32, (String) (var6), var4.getPort());
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_30_0 = var3_ref;
          stackIn_30_1 = new StringBuilder().append("nl.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    private final java.net.Socket openHttpProxyTunnel(String param0, int param1, String param2, int param3) throws IOException {
        java.net.Socket stackIn_18_0 = null;
        Object stackIn_39_0 = null;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        StringBuilder stackIn_47_1 = null;
        String stackIn_48_2 = null;
        RuntimeException decompiledCaughtException = null;
        java.net.Socket var5 = null;
        RuntimeException var5_ref = null;
        OutputStream var6 = null;
        BufferedReader var7 = null;
        String var8 = null;
        int var9 = 0;
        String var10 = null;
        int var11 = 0;
        int var12 = 0;
        var12 = Transmogrify.field_A ? 1 : 0;
        try {
          var5 = new java.net.Socket(param0, param3);
          var5.setSoTimeout(10000);
          var6 = var5.getOutputStream();
          boolean decompiledSharedTail0 = (null != param2);
          if (!decompiledSharedTail0) {
            var6.write(("CONNECT " + this.field_a + ":" + this.field_e + " HTTP/1.0\n\n").getBytes(java.nio.charset.Charset.forName("ISO-8859-1")));
            decompiledSharedTail0 = (var12 != 0);
          }
          if (decompiledSharedTail0) {
            var6.write(("CONNECT " + this.field_a + ":" + this.field_e + " HTTP/1.0\n" + param2 + "\n\n").getBytes(java.nio.charset.Charset.forName("ISO-8859-1")));
          }
          var6.flush();
          var7 = new BufferedReader((Reader) ((Object) new InputStreamReader(var5.getInputStream())));
          var8 = var7.readLine();
          if (param1 != 32) {
            this.field_f = (java.net.ProxySelector) null;
          }
          boolean decompiledFrameRemainder0 = true;
          if (null != var8) {
            if ((!var8.startsWith("HTTP/1.0 200") &&
              !var8.startsWith("HTTP/1.1 200")) &&
              (decompiledFrameRemainder0 = (var8.startsWith("HTTP/1.0 407") ||
              var8.startsWith("HTTP/1.1 407")))) {
              var9 = 0;
              var10 = "proxy-authenticate: ";
              var8 = var7.readLine();
              while (var8 != null) {
                if (var9 < 50) {
                  if (var8.toLowerCase().startsWith(var10)) {
                    var8 = var8.substring(var10.length()).trim();
                    var11 = var8.indexOf(' ');
                    if (var11 != -1) {
                      var8 = var8.substring(0, var11);
                    }
                    throw new ProxyAuthenticationRequiredException(var8);
                  }
                  var8 = var7.readLine();
                  var9++;
                  if (var12 == 0) {
                    continue;
                  }
                }
                break;
              }
              throw new ProxyAuthenticationRequiredException("");
            }
            if (decompiledFrameRemainder0) {
              stackIn_18_0 = var5;
              return stackIn_18_0;
            }
          }
          var6.close();
          var7.close();
          var5.close();
          stackIn_39_0 = null;
          return (java.net.Socket) (stackIn_39_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_43_0 = var5_ref;
          stackIn_43_1 = new StringBuilder().append("nl.B(");
          if (param0 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          stackIn_47_1 = ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_48_2 = "null";
          } else {
            stackIn_48_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_47_1).append(stackIn_48_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void handleContactUpdatePacket(byte param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        Object var3 = null;
        int var3_int = 0;
        String var4_ref_String = null;
        int var4 = 0;
        String var5 = null;
        ContactListEntry var5_ref = null;
        ContactListEntry var6 = null;
        String var6_ref = null;
        ContactListEntry var7 = null;
        String var7_ref = null;
        int var8 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          var1 = WordLanguage.field_l;
          var2 = var1.readUnsignedByte((byte) 29);
          if (param0 != -7) {
            ProxySocketConnector.clearProxyConnectorStaticState(-7);
          }
          if (var2 == 0) {
            if (GamePacketSupport.field_b == null) {
              GamePacketSupport.field_b = new SecondaryLinkHashTable(128);
              AccountNameValidationResult.field_d = 0;
            }
            stackIn_15_0 = (1 != var1.readUnsignedByte((byte) 113)) ? 0 : 1;
            var3_int = stackIn_15_0;
            var4_ref_String = var1.readString(12248);
            if (var3_int != 0) {
              var1.readString(param0 ^ -12255);
            }
            var5_ref = SingleChildWidgetContainer.findIgnoredPlayerByName(var4_ref_String, (byte) 51);
            var6_ref = var1.readString(12248);
            var7_ref = BitPacketBuffer.normalizePlayerName((byte) -128, (CharSequence) ((Object) var4_ref_String));
            if (null == var7_ref) {
              var7_ref = var4_ref_String;
            }
            if (null == var5_ref) {
              var5_ref = SingleChildWidgetContainer.findIgnoredPlayerByName(var6_ref, (byte) 51);
              if (null != var5_ref) {
                GamePacketSupport.field_b.put(19200, (long)var7_ref.hashCode(), var5_ref);
              }
            }
            if (var5_ref == null) {
              var5_ref = new ContactListEntry();
              GamePacketSupport.field_b.put(19200, (long)var7_ref.hashCode(), var5_ref);
              fieldTemp$1 = AccountNameValidationResult.field_d;
              AccountNameValidationResult.field_d = AccountNameValidationResult.field_d + 1;
              var5_ref.field_hb = fieldTemp$1;
              Bzip2State.field_C.addLast(var5_ref, param0 - 84);
            }
            var5_ref.field_eb = var4_ref_String;
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              if (1 == ContextualRuntimeException.field_c) {
                ContextualRuntimeException.field_c = 2;
              }
              return;
            }
            if (3 == var2) {
              if (ContextualRuntimeException.field_c == 2) {
                ContextualRuntimeException.field_c = 1;
              }
              return;
            }
            if (4 != var2) {
              ClientErrorReporter.reportClientError((Throwable) null, param0 - 117, "F1: " + ProgressMessageDialog.formatGamePacketDiagnostics(48));
              NamedSpriteLoader.closeGameConnection(1);
              return;
            }
            ContextualRuntimeException.field_c = 1;
            var3 = var1.readString(12248);
            AlternateUsernameLoginCredentials.field_v = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte((byte) 37);
            GameScenarioRepository.applyPackedChatFilters(param0 + 9, var4);
            return;
          }
          if (LetterTile.field_u == null) {
            LetterTile.field_u = new SecondaryLinkHashTable(128);
            DraggableWidgetContainer.field_A = 0;
          }
          var3Lifetime1 = var1.readString(12248);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString(param0 + 12255);
          var5 = var1.readString(param0 + 12255);
          var6 = ModalDialog.findFriendByName(124, var4_ref_StringLifetime1);
          if (var6 == null) {
            var6 = ModalDialog.findFriendByName(param0 ^ -111, var5);
            if (null != var6) {
              LetterTile.field_u.put(19200, (long)BitPacketBuffer.normalizePlayerName((byte) -128, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), var6);
            }
          }
          if (null == var6) {
            var6 = new ContactListEntry();
            LetterTile.field_u.put(19200, (long)BitPacketBuffer.normalizePlayerName((byte) -128, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), var6);
            fieldTemp$0 = DraggableWidgetContainer.field_A;
            DraggableWidgetContainer.field_A = DraggableWidgetContainer.field_A + 1;
            var6.field_hb = fieldTemp$0;
            PacketBuffer.field_k.addLast(var6, param0 ^ 116);
          }
          if (null != var3Lifetime1) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6.field_eb = var4_ref_StringLifetime1;
          var6.field_fb = (String) (var3Lifetime1);
          var6.unlink(param0 + 12);
          var7 = (ContactListEntry) (PacketBuffer.field_k.beginForward((byte) -95));
          while (var7 != null) {
            if (AccountNameValidationResult.compareContactOrder((byte) 118, var7, var6)) {
              var7 = (ContactListEntry) (PacketBuffer.field_k.nextForward(true));
              if (var8 == 0) {
                continue;
              }
            }
            break;
          }
          if (null == var7) {
            PacketBuffer.field_k.addLast(var6, param0 ^ 102);
            if (var8 == 0) {
              return;
            }
          }
          FrameTimer.insertNodeBefore(var7, (byte) 125, var6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1_ref), "nl.C(" + param0 + ')');
        }
    }

    final java.net.Socket openSocket(int param0) throws IOException {
        int stackIn_8_0 = 0;
        java.net.ProxySelector stackIn_12_0;
        java.net.URI stackIn_12_1;
        java.net.URI stackIn_12_2;
        StringBuilder stackIn_12_3;
        java.net.URI stackIn_13_1 = null;
        java.net.URI stackIn_13_2 = null;
        String stackIn_13_4 = null;
        java.net.ProxySelector stackIn_16_0;
        java.net.URI stackIn_16_1;
        java.net.URI stackIn_16_2;
        StringBuilder stackIn_16_3;
        java.net.URI stackIn_17_1;
        java.net.URI stackIn_17_2;
        String stackIn_17_4;
        java.net.Socket stackIn_20_0 = null;
        java.net.Socket stackIn_32_0 = null;
        java.net.Socket stackIn_41_0 = null;
        int decompiledRegionSelector0 = 0;
        Throwable decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        List var3 = null;
        List var4 = null;
        int var5 = 0;
        java.net.URISyntaxException var6 = null;
        Object[] var6_array = null;
        Object var7 = null;
        Object[] var8 = null;
        int var9 = 0;
        Object var10 = null;
        java.net.Proxy var11 = null;
        java.net.Socket var12 = null;
        ProxyAuthenticationRequiredException var12_ref = null;
        IOException var12_ref2 = null;
        int var13 = 0;
        var13 = Transmogrify.field_A ? 1 : 0;
        try {
          var2_int = Boolean.parseBoolean(System.getProperty("java.net.useSystemProxies")) ? 1 : 0;
          if (var2_int == 0) {
            System.setProperty("java.net.useSystemProxies", "true");
          }
          stackIn_8_0 = (this.field_e != 443) ? 0 : 1;
          var5 = stackIn_8_0;
          try {
            stackIn_12_0 = this.field_f;
            stackIn_12_1 = null;
            stackIn_12_2 = null;
            stackIn_12_3 = new StringBuilder();
            if (var5 != 0) {
              stackIn_13_1 = null;
              stackIn_13_2 = null;
              stackIn_13_4 = "https";
            } else {
              stackIn_13_1 = null;
              stackIn_13_2 = null;
              stackIn_13_4 = "http";
            }
            var3 = ((java.net.ProxySelector) (Object) stackIn_12_0).select(new java.net.URI(((StringBuilder) (Object) stackIn_12_3).append(stackIn_13_4).append("://").append(this.field_a).toString()));
            stackIn_16_0 = this.field_f;
            stackIn_16_1 = null;
            stackIn_16_2 = null;
            stackIn_16_3 = new StringBuilder();
            if (var5 != 0) {
              stackIn_17_1 = null;
              stackIn_17_2 = null;
              stackIn_17_4 = "http";
            } else {
              stackIn_17_1 = null;
              stackIn_17_2 = null;
              stackIn_17_4 = "https";
            }
            var4 = ((java.net.ProxySelector) (Object) stackIn_16_0).select(new java.net.URI(((StringBuilder) (Object) stackIn_16_3).append(stackIn_17_4).append("://").append(this.field_a).toString()));
          } catch (java.net.URISyntaxException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (java.net.URISyntaxException) (Object) decompiledCaughtException;
            stackIn_20_0 = this.openDirectSocket(-9008);
            return stackIn_20_0;
          }
          var3.addAll((Collection) ((Object) var4));
          var6_array = var3.toArray();
          var7 = null;
          var8 = var6_array;
          if (param0 > -41) {
            field_g = (String) null;
          }
          var9 = 0;
          scanLoop1: while (true) {
            if (var8.length > var9) {
              var10 = var8[var9];
              var11 = (java.net.Proxy) (var10);
              try {
                var12 = this.openSocketThroughProxy(-82, var11);
                stackIn_41_0 = var12;
                if (var13 != 0) {
                  decompiledRegionSelector0 = 0;
                } else {
                  if (stackIn_41_0 != null) {
                    stackIn_32_0 = var12;
                    return stackIn_32_0;
                  }
                  decompiledRegionSelector0 = 1;
                }
              } catch (ProxyAuthenticationRequiredException decompiledCaughtParameter1) {
                decompiledCaughtException = decompiledCaughtParameter1;
                var12_ref = (ProxyAuthenticationRequiredException) (Object) decompiledCaughtException;
                var7 = var12_ref;
                decompiledRegionSelector0 = 1;
              } catch (java.io.IOException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var12_ref2 = (IOException) (Object) decompiledCaughtException;
                decompiledRegionSelector0 = 1;
              }
              if (decompiledRegionSelector0 == 0) {
                break scanLoop1;
              }
              var9++;
              if (var13 == 0) {
                continue;
              }
            }
            if (var7 != null) {
              throw ProxySocketConnector.<RuntimeException>throwUnchecked((Throwable) var7);
            }
            stackIn_41_0 = this.openDirectSocket(-9008);
            break;
          }
          return stackIn_41_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
          decompiledCaughtException = decompiledCaughtParameter3;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "nl.D(" + param0 + ')');
        }
    }

    public static void clearProxyConnectorStaticState(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 >= -85) {
            field_h = false;
          }
          field_g = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "nl.E(" + param0 + ')');
        }
    }

    static {
        field_g = "<u>Tutorial complete<br>Press 'ENTER' or click the button to continue from here, or press 'ESC' to return to the main menu.";
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
