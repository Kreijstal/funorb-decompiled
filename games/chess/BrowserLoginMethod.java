/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BrowserLoginMethod {
    static String field_d;
    static String field_a;
    private String field_f;
    static String field_g;
    static String field_e;
    static LobbyWidget field_b;
    static String field_h;
    static int[] field_i;
    static IndexedSprite[] field_c;

    final void rememberLoginMethod(int param0, java.applet.Applet param1) {
        try {
          TextFieldValidator.writeBrowserCookie(this.field_f, 11440, param1, 31536000L, "jagex-last-login-method");
          if (param0 != 25799) {
            field_e = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "jd.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        field_b = null;
        field_a = null;
        if (!param0) {
          field_g = null;
          field_e = null;
          field_h = null;
          field_c = null;
          field_i = null;
          return;
        }
        field_i = (int[]) null;
        field_g = null;
        field_e = null;
        field_h = null;
        field_c = null;
        field_i = null;
    }

    final static void closeArchiveAndCacheServices(byte param0) {
        try {
          int var1_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var1 = null;
          RuntimeException var1_ref = null;
          IOException var2 = null;
          int var3 = 0;
          var3 = Chess.field_G;
          try {
            if (IntHashTable.field_c != null) {
              IntHashTable.field_c.close((byte) -103);
            }
            if (null != RegistrationAgreementPane.field_O) {
              RegistrationAgreementPane.field_O.shutdown(3);
            }
            if (param0 != -91) {
              field_e = (String) null;
            }
            if (QuickChatCategoryCache.field_a != null) {
              try {
                QuickChatCategoryCache.field_a.close((byte) -87);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                var1 = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (null != ArchiveSourceManager.field_n) {
              for (var1_int = 0; ArchiveSourceManager.field_n.length > var1_int; var1_int++) {
                if (ArchiveSourceManager.field_n[var1_int] != null) {
                  try {
                    ArchiveSourceManager.field_n[var1_int].close((byte) -87);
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
            var1_ref = (RuntimeException) (Object) decompiledCaughtException;
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1_ref), "jd.A(" + param0 + ')');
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

    final static String getStartupLoadingStatusText(boolean param0) {
        if (ClientLoadingAndRosterSupport.field_a < 2) {
          return SocketArchiveNetworkClient.field_z;
        }
        if (LobbySessionSupport.field_c != null) {
          if (LobbySessionSupport.field_c.ensureIndexLoaded((byte) 122)) {
            return DialogMessagePane.field_T;
          }
          return ChessBoardState.field_a;
        }
        if (!ReflectionCheckRequest.field_m.ensureIndexLoaded((byte) 121)) {
          return NetworkGameClient.field_o;
        }
        if (!ReflectionCheckRequest.field_m.tryLoadGroupByName("commonui", 100)) {
          return ResizableModalDialog.field_V + " - " + ReflectionCheckRequest.field_m.getGroupLoadPercentByName("commonui", 0) + "%";
        }
        if (!Chess.field_B.ensureIndexLoaded((byte) 119)) {
          return HuffmanCodec.field_d;
        }
        if (!Chess.field_B.tryLoadGroupByName("commonui", 100)) {
          return MultiMarkerSliderWidget.field_P + " - " + Chess.field_B.getGroupLoadPercentByName("commonui", 0) + "%";
        }
        if (!StartupArchiveAndPanelStyle.field_a.ensureIndexLoaded((byte) 120)) {
          return LobbyChatMessage.field_a;
        }
        if (!StartupArchiveAndPanelStyle.field_a.tryLoadAllGroups((byte) -40)) {
          return SocketConnector.field_g + " - " + StartupArchiveAndPanelStyle.field_a.getArchiveLoadPercent((byte) -91) + "%";
        }
        if (!param0) {
          return ChessBoardAndScoreSupport.field_c;
        }
        return (String) null;
    }

    final static void reloadAppletPage(byte param0, java.applet.Applet param1) {
        try {
          String var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          int var3 = 0;
          String var4 = null;
          java.net.URL var5 = null;
          RuntimeException stackIn_11_0 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var2 = param1.getDocumentBase().getFile();
              if (param0 != -117) {
                return;
              }
              var3 = var2.indexOf('?');
              var4 = "reload.ws";
              if (var3 >= 0) {
                var4 = var4 + var2.substring(var3);
              }
              var5 = new java.net.URL(param1.getCodeBase(), var4);
              param1.getAppletContext().showDocument(ArchiveLoadingProgress.applyAppletContextToNavigationUrl(var5, param1, (byte) -87), "_self");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_11_0 = var2_ref2;
            stackIn_11_1 = new StringBuilder().append("jd.B(").append(param0).append(',');
            if (param1 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean matchesLoginMethod(byte param0, String param1) {
        RuntimeException var3 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > 42) {
            stackIn_4_0 = this.field_f.equals(param1);
            return stackIn_4_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("jd.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    BrowserLoginMethod(String param0) {
        try {
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "jd.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isCurrentPrivateChatRecipientAvailable(byte param0) {
        if (param0 == 75) {
          return SingleChildWidgetContainer.isPrivateChatRecipientAvailable(PasswordLoginCredentials.field_f, TextHotspotBounds.field_p, param0 ^ 29787);
        }
        field_a = (String) null;
        return SingleChildWidgetContainer.isPrivateChatRecipientAvailable(PasswordLoginCredentials.field_f, TextHotspotBounds.field_p, param0 ^ 29787);
    }

    static {
        field_e = "This is <%0>'s RuneScape clan if they have one.";
        field_g = "Just play";
        field_h = "Unrated game";
        field_a = "Suggest muting this player";
        field_i = new int[8192];
    }
}
