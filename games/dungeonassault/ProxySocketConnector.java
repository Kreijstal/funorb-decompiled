/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class ProxySocketConnector extends SocketConnector {
    static String[] field_n;
    static String[] field_j;
    private java.net.ProxySelector field_m;
    static String field_o;
    static SoundCache field_k;
    static String[] field_l;

    final static void resetTutorialPanel(int param0) {
        ArchiveRequest.field_w = 620;
        MenuScreen.field_w = 240;
        ByteArrayPoolSupport.field_g = true;
        SecondaryNodeDequeIterator.field_l = null;
        DisplayNameSelectionPanel.field_L = null;
        ProgressDialog.field_kb = 0;
        DialControlRenderer.field_l = null;
        IncomingGamePacketState.field_b = 0;
        RaiderDefinition.field_f = null;
        HighscoreServiceReplies.field_a = 0;
        FindDragonDialog.field_p = -1;
        ArchiveLoadStep.field_l = null;
        MultiStateSpriteButton.field_K = new IntrusiveDeque();
        CachedArchiveSource.field_A = ResizableModalDialog.createTutorialNavigationButton(SecondaryNodeDeque.field_a, 37);
        CachedArchiveSource.field_A.field_v = 1;
        IntroSlideshow.field_k = ResizableModalDialog.createTutorialNavigationButton(ScaledAnimationFrameCache.field_i, 107);
        PacketBuffer.field_n = ResizableModalDialog.createTutorialNavigationButton(PackedBitSet.field_h, 59);
        PacketBuffer.field_n.field_v = param0;
        MultiStateSpriteButton.field_K.addFirst(CachedArchiveSource.field_A, false);
        MultiStateSpriteButton.field_K.addFirst(IntroSlideshow.field_k, false);
        MultiStateSpriteButton.field_K.addFirst(PacketBuffer.field_n, false);
        DungeonSoundEffectPlayback.field_n.clearAllBits(1);
    }

    private final java.net.Socket openHttpProxyTunnel(int param0, byte param1, String param2, String param3) throws IOException {
        java.net.Socket stackIn_9_0 = null;
        Object stackIn_27_0 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        OutputStream var6 = null;
        BufferedReader var7 = null;
        String var8 = null;
        int var9 = 0;
        String var10 = null;
        int var11 = 0;
        int var12 = 0;
        java.net.Socket var13 = null;
        String var14 = null;
        String var15 = null;
        var12 = DungeonAssault.field_K;
        try {
          var13 = new java.net.Socket(param2, param0);
          var13.setSoTimeout(10000);
          var6 = var13.getOutputStream();
          if (param3 == null) {
            var6.write(("CONNECT " + this.field_a + ":" + this.field_f + " HTTP/1.0\n\n").getBytes(java.nio.charset.Charset.forName("ISO-8859-1")));
          } else {
            var6.write(("CONNECT " + this.field_a + ":" + this.field_f + " HTTP/1.0\n" + param3 + "\n\n").getBytes(java.nio.charset.Charset.forName("ISO-8859-1")));
          }
          boolean decompiledFrameRemainder0 = true;
          var6.flush();
          var7 = new BufferedReader((Reader) ((Object) new InputStreamReader(var13.getInputStream())));
          var14 = var7.readLine();
          if (var14 != null) {
            if ((!var14.startsWith("HTTP/1.0 200") &&
              !var14.startsWith("HTTP/1.1 200")) &&
              (decompiledFrameRemainder0 = (var14.startsWith("HTTP/1.0 407") ||
              var14.startsWith("HTTP/1.1 407")))) {
              var9 = 0;
              var10 = "proxy-authenticate: ";
              var8 = var7.readLine();
              while (var8 != null) {
                if (50 > var9) {
                  if (!var8.toLowerCase().startsWith(var10)) {
                    var9++;
                    var8 = var7.readLine();
                    continue;
                  }
                  var15 = var8.substring(var10.length()).trim();
                  var8 = var15;
                  var11 = var15.indexOf(' ');
                  if (var11 != -1) {
                    var8 = var15.substring(0, var11);
                  }
                  throw new ProxyAuthenticationRequiredException(var8);
                }
                break;
              }
              throw new ProxyAuthenticationRequiredException("");
            }
            if (decompiledFrameRemainder0) {
              stackIn_9_0 = var13;
              return stackIn_9_0;
            }
          }
          var6.close();
          var7.close();
          if (param1 < 6) {
            ProxySocketConnector.resetTutorialPanel(66);
          }
          var13.close();
          stackIn_27_0 = null;
          return (java.net.Socket) (stackIn_27_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_30_0 = var5;
          stackIn_30_1 = new StringBuilder().append("ha.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param3 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    final java.net.Socket openSocket(int param0) throws IOException {
        int var9 = 0;
        int stackIn_8_0 = 0;
        java.net.ProxySelector stackIn_11_0;
        java.net.URI stackIn_11_1;
        java.net.URI stackIn_11_2;
        StringBuilder stackIn_11_3;
        java.net.URI stackIn_12_1 = null;
        java.net.URI stackIn_12_2 = null;
        String stackIn_12_4 = null;
        java.net.ProxySelector stackIn_14_0;
        java.net.URI stackIn_14_1;
        java.net.URI stackIn_14_2;
        StringBuilder stackIn_14_3;
        java.net.URI stackIn_15_1;
        java.net.URI stackIn_15_2;
        String stackIn_15_4;
        java.net.Socket stackIn_25_0 = null;
        Throwable decompiledCaughtException = null;
        int var2 = 0;
        List var3 = null;
        List var4 = null;
        int var5 = 0;
        java.net.URISyntaxException var6 = null;
        Object[] var6_array = null;
        Object var7 = null;
        Object[] var8 = null;
        Object var10 = null;
        java.net.Proxy var11 = null;
        java.net.Socket var12 = null;
        ProxyAuthenticationRequiredException var12_ref = null;
        IOException var12_ref2 = null;
        int var13 = 0;
        var13 = DungeonAssault.field_K;
        var2 = Boolean.parseBoolean(System.getProperty("java.net.useSystemProxies")) ? 1 : 0;
        if (param0 != 13905) {
          return (java.net.Socket) null;
        }
        if (var2 == 0) {
          System.setProperty("java.net.useSystemProxies", "true");
        }
        stackIn_8_0 = (443 != this.field_f) ? 0 : 1;
        var5 = stackIn_8_0;
        try {
          stackIn_11_0 = this.field_m;
          stackIn_11_1 = null;
          stackIn_11_2 = null;
          stackIn_11_3 = new StringBuilder();
          if (var5 != 0) {
            stackIn_12_1 = null;
            stackIn_12_2 = null;
            stackIn_12_4 = "https";
          } else {
            stackIn_12_1 = null;
            stackIn_12_2 = null;
            stackIn_12_4 = "http";
          }
          var3 = ((java.net.ProxySelector) (Object) stackIn_11_0).select(new java.net.URI(((StringBuilder) (Object) stackIn_11_3).append(stackIn_12_4).append("://").append(this.field_a).toString()));
          stackIn_14_0 = this.field_m;
          stackIn_14_1 = null;
          stackIn_14_2 = null;
          stackIn_14_3 = new StringBuilder();
          if (var5 != 0) {
            stackIn_15_1 = null;
            stackIn_15_2 = null;
            stackIn_15_4 = "http";
          } else {
            stackIn_15_1 = null;
            stackIn_15_2 = null;
            stackIn_15_4 = "https";
          }
          var4 = ((java.net.ProxySelector) (Object) stackIn_14_0).select(new java.net.URI(((StringBuilder) (Object) stackIn_14_3).append(stackIn_15_4).append("://").append(this.field_a).toString()));
        } catch (java.net.URISyntaxException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (java.net.URISyntaxException) (Object) decompiledCaughtException;
          return this.openDirectSocket(-27549);
        }
        var3.addAll((Collection) ((Object) var4));
        var6_array = var3.toArray();
        var7 = null;
        var8 = var6_array;
        for (var9 = 0; var8.length > var9; var9++) {
          var10 = var8[var9];
          var11 = (java.net.Proxy) (var10);
          try {
            if (false) throw (ProxyAuthenticationRequiredException) null;
            var12 = this.openSocketThroughProxy(var11, param0 - 13285);
            if (var12 != null) {
              stackIn_25_0 = var12;
              return stackIn_25_0;
            }
          } catch (ProxyAuthenticationRequiredException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var12_ref = (ProxyAuthenticationRequiredException) (Object) decompiledCaughtException;
            var7 = var12_ref;
          } catch (java.io.IOException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var12_ref2 = (IOException) (Object) decompiledCaughtException;
          }
        }
        if (var7 != null) {
          throw ProxySocketConnector.<RuntimeException>throwUnchecked((Throwable) var7);
        }
        return this.openDirectSocket(-27549);
    }

    private final java.net.Socket openSocketThroughProxy(java.net.Proxy param0, int param1) throws IOException {
        java.net.Socket stackIn_3_0 = null;
        java.net.Socket stackIn_18_0 = null;
        Object stackIn_22_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        Throwable decompiledCaughtException = null;
        java.net.SocketAddress var3 = null;
        RuntimeException var3_ref = null;
        java.net.InetSocketAddress var4 = null;
        Object var5 = null;
        Class var6 = null;
        Exception var6_ref = null;
        java.lang.reflect.Method var7 = null;
        Object var8 = null;
        java.lang.reflect.Method var9 = null;
        java.lang.reflect.Method var10 = null;
        java.lang.reflect.Method var11 = null;
        String var12 = null;
        String var13 = null;
        Class var14 = null;
        try {
          if (param0.type() == java.net.Proxy.Type.DIRECT) {
            stackIn_3_0 = this.openDirectSocket(-27549);
            return stackIn_3_0;
          }
          var3 = param0.address();
          if (!((Object) var3 instanceof java.net.InetSocketAddress)) {
            return null;
          }
          if (param1 != 620) {
            field_o = (String) null;
          }
          var4 = (java.net.InetSocketAddress) ((Object) var3);
          if (param0.type() != java.net.Proxy.Type.HTTP) {
            if (param0.type() != java.net.Proxy.Type.SOCKS) {
              return null;
            }
            var5 = new java.net.Socket(param0);
            ((java.net.Socket) (var5)).connect((java.net.SocketAddress) ((Object) new java.net.InetSocketAddress(this.field_a, this.field_f)));
            stackIn_22_0 = var5;
            return (java.net.Socket) (stackIn_22_0);
          }
          var5 = null;
          try {
            var14 = Class.forName("sun.net.www.protocol.http.AuthenticationInfo");
            var6 = var14;
            var7 = var14.getDeclaredMethod("getProxyAuth", new Class[]{String.class, Integer.TYPE});
            var7.setAccessible(true);
            var8 = var7.invoke((Object) null, new Object[]{var4.getHostName(), new Integer(var4.getPort())});
            if (var8 != null) {
              var9 = var6.getDeclaredMethod("supportsPreemptiveAuthorization", new Class[]{});
              var9.setAccessible(true);
              if (((Boolean) (var9.invoke(var8, new Object[]{}))).booleanValue()) {
                var10 = var6.getDeclaredMethod("getHeaderName", new Class[]{});
                var10.setAccessible(true);
                var11 = var14.getDeclaredMethod("getHeaderValue", new Class[]{java.net.URL.class, String.class});
                var11.setAccessible(true);
                var12 = (String) (var10.invoke(var8, new Object[]{}));
                var13 = (String) (var11.invoke(var8, new Object[]{new java.net.URL("https://" + this.field_a + "/"), "https"}));
                var5 = var12 + ": " + var13;
              }
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6_ref = (Exception) (Object) decompiledCaughtException;
          }
          stackIn_18_0 = this.openHttpProxyTunnel(var4.getPort(), (byte) 113, var4.getHostName(), (String) (var5));
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_26_0 = var3_ref;
          stackIn_26_1 = new StringBuilder().append("ha.D(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean pollKeyboardEvent(byte param0) {
        Object var1 = null;
        Throwable var2 = null;
        boolean stackIn_8_0 = false;
        Throwable decompiledCaughtException = null;
        var1 = NetworkGameClient.field_C;
        synchronized (var1) {
          if (ArchiveSourceManager.field_i == CombatState.field_x) {
            return false;
          }
          ProgressUpdateRequest.field_t = StandardContentDialog.field_Db[ArchiveSourceManager.field_i];
          LayeredWidgetTreeNode.field_Yb = ClientException.field_a[ArchiveSourceManager.field_i];
          ArchiveSourceManager.field_i = 127 & ArchiveSourceManager.field_i + 1;
          if (param0 != 47) {
            field_j = (String[]) null;
          }
          stackIn_8_0 = true;
        }
        return stackIn_8_0;
    }

    final static double nextDungeonRandomDouble(byte param0) {
        if (param0 != -21) {
          return -1.090574406064165;
        }
        return DungeonPreviewSelection.field_f.nextDouble();
    }

    public static void clearStaticReferences(int param0) {
        field_o = null;
        field_k = null;
        field_j = null;
        int var1 = -122 / ((param0 - 7) / 48);
        field_n = null;
        field_l = null;
    }

    ProxySocketConnector() {
        this.field_m = java.net.ProxySelector.getDefault();
    }

    static {
        field_j = new String[]{"Hoard Room", "You have reached the <%highlight>hoard room</col>! You can now select <%highlight>how much gold you wish to steal</col>. For every ten pieces of gold you steal, you will gain <%highlight>one point of Renown</col> - but the chance of waking the dragon increases as your raiders become more ambitious! If the Dragon wakes, <%highlight>some of your raiders may be killed</col>."};
        field_o = "Connection lost - attempting to reconnect";
        field_n = new String[]{null, "To store your progress, you<nbsp>must", "To store your score, you<nbsp>must", "To store your score and progress, you<nbsp>must", "To store your achievements, you<nbsp>must", "To store your achievements and progress, you<nbsp>must", "To store your achievements and score, you<nbsp>must", "To store your achievements, score and progress, you<nbsp>must"};
        field_l = new String[]{"Harden Raider", "Double target <%defence> in the next room. (Single use)"};
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
