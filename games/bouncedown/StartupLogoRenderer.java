/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupLogoRenderer {
    static double field_c;
    static String field_d;
    static volatile int field_a;
    static String field_e;
    static String field_b;

    final static void renderStartupLogoPreview(int param0) {
        RgbSprite var1 = null;
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = Bounce.field_N;
        try {
          var1 = new RgbSprite(540, 140);
          QuickChatPhraseCache.setSpriteRasterTarget(var1, param0 + 1);
          SoftwareRasterViewport.syncRasterClip();
          SoftwareRasterizer.clearRaster();
          SocketConnector.field_a = 0;
          BufferedRandomAccessFile.renderClientLogo(param0);
          var2 = var1.copy();
          for (var3 = 0; var3 < 15; var3++) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          Bounce.field_G.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          LoginNameValue.restoreRasterTarget(-122);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ta.B(" + param0 + ')');
        }
    }

    final static void setAppletStartupMarker(byte param0, java.applet.Applet param1) {
        long var4 = 0L;
        NineSliceSprite.field_e = true;
        String var2 = "tuhstatbut";
        String var3 = "rvnadlm";
        if (param0 != -118) {
          return;
        }
        try {
          var4 = -1L;
          EmailValidationError.writeBrowserCookie(param1, var2, var3, (byte) -74, var4);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ta.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_b = null;
        if (param0 != 0) {
          field_c = 0.9648385806292417;
        }
        field_d = null;
        field_e = null;
    }

    final static void showPostLoginMenu(int param0) {
        int var1;
        int var2;
        java.applet.Applet var3;
        var2 = Bounce.field_N;
        AccountServiceResponseHandler.field_c = null;
        LoginCredentials.field_b = false;
        if (param0 <= 86) {
          var3 = (java.applet.Applet) null;
          StartupLogoRenderer.setAppletStartupMarker((byte) -73, (java.applet.Applet) null);
        }
        if (WidgetTheme.field_g) {
          BouncedownMenuEntry.field_a.showConnectionFailure(1);
        } else {
          var1 = UnreadMessageState.field_d;
          if (var1 > 0) {
            if (var1 != 1) {
              AccountServiceResponseHandler.field_c = BufferedRandomAccessFile.replaceIndexedTextPlaceholders(DiskArchiveRequest.field_v, new String[]{Integer.toString(var1)}, (byte) -126);
            } else {
              AccountServiceResponseHandler.field_c = AccountCreationController.field_d;
            }
            AccountServiceResponseHandler.field_c = ClientStartupResources.concatenateText(true, new CharSequence[]{(CharSequence) ((Object) AccountServiceResponseHandler.field_c), (CharSequence) ((Object) "<br>"), (CharSequence) ((Object) NameSuggestionsPanel.field_G)});
          }
          BouncedownMenuEntry.field_a.closeDialog(true);
          PostLoginMessageDialog.showUnreadMessagesDialog(808);
        }
    }

    final static byte[] decompressArchiveContainer(int param0, byte[] param1) {
        byte[] stackIn_2_0 = null;
        byte[] stackIn_10_0 = null;
        byte[] stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        Throwable decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        byte[] var5_ref_byte__ = null;
        byte[] var6 = null;
        Object var7 = null;
        PacketBuffer var9 = null;
        byte[] var10 = null;
        byte[] var11 = null;
        byte[] var12 = null;
        byte[] var13 = null;
        try {
          var9 = new PacketBuffer(param1);
          if (param0 != 21125) {
            stackIn_2_0 = (byte[]) null;
            return stackIn_2_0;
          }
          var3 = var9.readUnsignedByte((byte) -66);
          var4 = var9.readInt(-3);
          if (var4 >= 0 && (EmailValidationError.field_a == 0 ||
            !(var4 > EmailValidationError.field_a))) {
            if (var3 == 0) {
              var12 = new byte[var4];
              var10 = var12;
              var5_ref_byte__ = var10;
              var9.readBytes((byte) 126, var4, var12, 0);
              stackIn_10_0 = var5_ref_byte__;
              return stackIn_10_0;
            }
            var5 = var9.readInt(param0 ^ -21128);
            if (var5 >= 0 && (EmailValidationError.field_a == 0 ||
              !(EmailValidationError.field_a < var5))) {
              var13 = new byte[var5];
              var11 = var13;
              var6 = var11;
              if (var3 != 1) {
                var7 = PasswordFieldStyle.field_u;
                synchronized (var7) {
                  PasswordFieldStyle.field_u.decompress(var9, var13, (byte) 115);
                }
              } else {
                Bzip2Decompressor.decompress(var13, var5, param1, var4, 9);
              }
              stackIn_24_0 = var6;
              return stackIn_24_0;
            }
            throw new RuntimeException();
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("ta.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    static {
        field_a = 0;
        field_c = 1.0;
        field_d = "Your email address is used to identify this account";
        field_b = "Connection lost. <%0>";
        field_e = "Reload game";
    }
}
