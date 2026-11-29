/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static int field_a;
    static int field_b;

    final static BinaryBitmapFont createBitmapFontFromGlyphSprites(byte[] param0, int param1, IndexedSprite[] param2) {
        int var9 = 0;
        int[] var3 = null;
        RuntimeException var3_ref = null;
        int[] var4 = null;
        int var5 = 0;
        int[] var6 = null;
        int[] var7 = null;
        byte[][] var8 = null;
        int var10 = 0;
        int[] var11 = null;
        int[] var12 = null;
        int[] var13 = null;
        int[] var14 = null;
        int[] var15 = null;
        byte[][] var16 = null;
        int[] var17 = null;
        int[] var18 = null;
        int[] var19 = null;
        int[] var20 = null;
        byte[][] var21 = null;
        BinaryBitmapFont stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = Transmogrify.field_A ? 1 : 0;
        try {
          if (256 != param2.length) {
            throw new IllegalArgumentException();
          }
          var17 = new int[256];
          var12 = var17;
          var11 = var12;
          var3 = var11;
          var5 = -98 / ((-28 - param1) / 54);
          var18 = new int[256];
          var13 = var18;
          var4 = var13;
          var19 = new int[256];
          var14 = var19;
          var6 = var14;
          var20 = new int[256];
          var15 = var20;
          var7 = var15;
          var21 = new byte[256][];
          var16 = var21;
          var8 = var16;
          for (var9 = 0; var9 < 256; var9++) {
            var11[var9] = param2[var9].field_c;
            var4[var9] = param2[var9].field_b;
            var6[var9] = param2[var9].field_f;
            var7[var9] = param2[var9].field_g;
            var8[var9] = param2[var9].field_i;
          }
          stackIn_7_0 = new BinaryBitmapFont(param0, var17, var18, var19, var20, var21);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("jd.D(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static void checkShutdownGuard(byte param0) {
        int var1 = -128 / ((-25 - param0) / 47);
    }

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    final static void requestLoginScreenRefresh(int param0, int param1, Sprite[] param2, int param3, int param4, int param5, BitmapFont param6, int param7, int param8, Sprite[] param9, boolean param10) {
        try {
          AccountAndLoadingPrompts.refreshLoginScreenState(-11);
          if (param10) {
            field_a = -111;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "jd.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ',' + (param9 != null ? "{...}" : "null") + ',' + param10 + ')');
        }
    }

    final static int advanceAccountLoginExchange(int param0, LoginFieldValue param1, byte param2, String param3, int param4, boolean param5, LoginFieldValue param6) {
        int var12 = 0;
        int stackIn_3_0 = 0;
        int stackIn_7_0 = 0;
        PacketBuffer stackIn_13_0 = null;
        String stackIn_14_1 = null;
        PacketBuffer stackIn_16_0 = null;
        String stackIn_17_1 = null;
        int stackIn_33_0 = 0;
        int stackIn_45_0 = 0;
        int stackIn_55_0 = 0;
        int stackIn_63_0 = 0;
        int stackIn_65_0 = 0;
        RuntimeException stackIn_68_0 = null;
        StringBuilder stackIn_68_1 = null;
        String stackIn_69_2 = null;
        StringBuilder stackIn_71_1 = null;
        String stackIn_72_2 = null;
        StringBuilder stackIn_74_1 = null;
        String stackIn_75_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        String var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        String var11_ref_String = null;
        int var11 = 0;
        int var13 = 0;
        String var14 = null;
        CharSequence var15 = null;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = Transmogrify.field_A ? 1 : 0;
        try {
          var14 = param6.getText(false);
          var8 = param1.getText(false);
          if (param2 != -9) {
            stackIn_3_0 = -40;
            return stackIn_3_0;
          }
          if (null == LoginCredentialType.field_b &&
            !UpdateHandshakeAndSpriteResources.advanceUpdateSocketHandshake(false, 127)) {
            stackIn_7_0 = -1;
            return stackIn_7_0;
          }
          if (InteractiveWidget.field_z == GuestPlayConfirmationForm.field_y) {
            ClientExceptionFactory.field_f = null;
            LoginPanel.field_D.position = 0;
            if (param3 != null) {
              var9 = 0;
              if (param5) {
                var9 = var9 | 1;
              }
              ClientErrorReporter.field_d.position = 0;
              ClientErrorReporter.field_d.writeInt(param2 - 94, ClientErrorReporter.field_c.nextInt());
              ClientErrorReporter.field_d.writeInt(param2 ^ 110, ClientErrorReporter.field_c.nextInt());
              ClientErrorReporter.field_d.writePrefixedString(var14, 123);
              ClientErrorReporter.field_d.writePrefixedString(var8, 125);
              var15 = (CharSequence) ((Object) param3);
              ClientErrorReporter.field_d.writePrefixedString(ValidationStatusWidget.sanitizeAsciiAccountName((byte) 107, var15), param2 ^ -120);
              ClientErrorReporter.field_d.writeShort(param4, -159688920);
              ClientErrorReporter.field_d.writeByte(6389, param0);
              ClientErrorReporter.field_d.writeByte(6389, var9);
              LoginPanel.field_D.writeByte(6389, 18);
              LoginPanel.field_D.position = LoginPanel.field_D.position + 2;
              var10 = LoginPanel.field_D.position;
              var11_ref_String = DialogTransitionState.readSavedAppletSettings(AppletHostLookup.getActiveApplet(116), (byte) -45);
              if (var11_ref_String == null) {
                var11_ref_String = "";
              }
              LoginPanel.field_D.writeString(92, var11_ref_String);
              WidgetStyleDefinition.writeEncryptedLoginPayload(WidgetStyleNodeBase.field_p, EmailValidationError.field_f, LoginPanel.field_D, (byte) -123, ClientErrorReporter.field_d);
              LoginPanel.field_D.backpatchShortLength(-109, LoginPanel.field_D.position - var10);
            } else {
              ClientErrorReporter.field_d.position = 0;
              ClientErrorReporter.field_d.writeInt(param2 - 96, ClientErrorReporter.field_c.nextInt());
              ClientErrorReporter.field_d.writeInt(-103, ClientErrorReporter.field_c.nextInt());
              stackIn_13_0 = ClientErrorReporter.field_d;
              if (param6.shouldSendInLogin((byte) -121)) {
                stackIn_14_1 = var14;
              } else {
                stackIn_14_1 = "";
              }
              ((PacketBuffer) (Object) stackIn_13_0).writePrefixedString(stackIn_14_1, 126);
              stackIn_16_0 = ClientErrorReporter.field_d;
              if (param1.shouldSendInLogin((byte) -121)) {
                stackIn_17_1 = var8;
              } else {
                stackIn_17_1 = "";
              }
              ((PacketBuffer) (Object) stackIn_16_0).writePrefixedString(stackIn_17_1, param2 ^ -117);
              LoginPanel.field_D.writeByte(6389, 16);
              LoginPanel.field_D.position = LoginPanel.field_D.position + 1;
              var9 = LoginPanel.field_D.position;
              WidgetStyleDefinition.writeEncryptedLoginPayload(WidgetStyleNodeBase.field_p, EmailValidationError.field_f, LoginPanel.field_D, (byte) -108, ClientErrorReporter.field_d);
              LoginPanel.field_D.backpatchByteLength((byte) -42, -var9 + LoginPanel.field_D.position);
            }
            GamePacketSupport.flushGamePacketBuffer(-1, -377);
            InteractiveWidget.field_z = LoadingProgressState.field_b;
          }
          if (LoadingProgressState.field_b == InteractiveWidget.field_z &&
            TextLayout.tryReadGameConnectionBytes(1, 0)) {
            var9Lifetime1 = WordLanguage.field_l.readUnsignedByte((byte) 97);
            WordLanguage.field_l.position = 0;
            if (var9Lifetime1 >= 100 &&
              var9Lifetime1 <= 105) {
              InteractiveWidget.field_z = AccountAndGraphicsLoadingResources.field_b;
              DialWidget.field_F = new String[var9Lifetime1 - 100];
            } else {
              if (var9Lifetime1 == 248) {
                LoginPacketAndOverlayResources.setAppletStartupMarker(AppletHostLookup.getActiveApplet(param2 ^ -66), true);
                Transmogrify.field_B = TextHotspotBounds.field_j;
                NamedSpriteLoader.closeGameConnection(1);
                MusicPatchPcmStream.field_k = false;
                stackIn_33_0 = var9Lifetime1;
                return stackIn_33_0;
              }
              if (99 != var9Lifetime1) {
                InteractiveWidget.field_z = StartupResourceLoader.field_f;
                DisplayNameAndMenuLayout.field_a = -1;
                DebouncedFieldValidator.field_e = var9Lifetime1;
              } else {
                TextLayout.tryReadGameConnectionBytes(GuestPlayConfirmationForm.getLoginResponseByteCount((byte) -114), 0);
                ClientExceptionFactory.field_f = new Boolean(GameLoadRequest.readBooleanResponse((byte) -87, WordLanguage.field_l));
                WordLanguage.field_l.position = 0;
              }
            }
          }
          if (AccountAndGraphicsLoadingResources.field_b == InteractiveWidget.field_z) {
            var9Lifetime2 = 2;
            if (TextLayout.tryReadGameConnectionBytes(var9Lifetime2, 0)) {
              var10Lifetime1 = WordLanguage.field_l.readUnsignedShort((byte) -102);
              WordLanguage.field_l.position = 0;
              if (TextLayout.tryReadGameConnectionBytes(var10Lifetime1, 0)) {
                var11 = DialWidget.field_F.length;
                for (var12 = 0; var11 > var12; var12++) {
                  DialWidget.field_F[var12] = WordLanguage.field_l.readPrefixedString(26);
                }
                NamedSpriteLoader.closeGameConnection(1);
                MusicPatchPcmStream.field_k = false;
                stackIn_45_0 = var11 + 100;
                return stackIn_45_0;
              }
            }
          }
          if (StartupResourceLoader.field_f == InteractiveWidget.field_z &&
            GameKeyHandler.tryReadVariableLengthGamePacket(0)) {
            if (DebouncedFieldValidator.field_e == 255) {
              var9_ref_String = WordLanguage.field_l.readNullableString(-1640531527);
              if (var9_ref_String != null) {
                AppletNavigationAndCookies.writeAppletSettingsCookie(0, var9_ref_String, AppletHostLookup.getActiveApplet(114));
              }
            } else {
              Transmogrify.field_B = WordLanguage.field_l.readString(param2 + 12257);
            }
            NamedSpriteLoader.closeGameConnection(1);
            MusicPatchPcmStream.field_k = false;
            stackIn_55_0 = DebouncedFieldValidator.field_e;
            return stackIn_55_0;
          }
          if (null == LoginCredentialType.field_b) {
            if (MusicPatchPcmStream.field_k) {
              if (CountdownAndDialogAssets.getMillisSinceLastPacketRead(true) <= 30000L) {
                Transmogrify.field_B = AlternateUsernameLoginCredentials.field_s;
              } else {
                Transmogrify.field_B = LoadingCanvasPresenter.field_h;
              }
              MusicPatchPcmStream.field_k = false;
              stackIn_63_0 = 249;
              return stackIn_63_0;
            }
            var9Lifetime3 = WeightedLruCache.field_c;
            WeightedLruCache.field_c = NanoFrameTimer.field_p;
            NanoFrameTimer.field_p = var9Lifetime3;
            MusicPatchPcmStream.field_k = true;
          }
          stackIn_65_0 = -1;
          return stackIn_65_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_68_0 = var7;
          stackIn_68_1 = new StringBuilder().append("jd.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_69_2 = "null";
          } else {
            stackIn_69_2 = "{...}";
          }
          stackIn_71_1 = ((StringBuilder) (Object) stackIn_68_1).append(stackIn_69_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_72_2 = "null";
          } else {
            stackIn_72_2 = "{...}";
          }
          stackIn_74_1 = ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_75_2 = "null";
          } else {
            stackIn_75_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_68_0), ((StringBuilder) (Object) stackIn_74_1).append(stackIn_75_2).append(')').toString());
        }
    }

    static {
    }
}
