/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountAndMenuSupport {
    static int field_a;
    static byte[][] field_b;
    static HuffmanCodec field_c;

    final static int pollAccountDetailsValidation(AccountRequestText param0, AccountRequestText param1, boolean param2) {
        RuntimeException var3 = null;
        String var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param2) {
            field_b = (byte[][]) null;
          }
          var4 = (String) null;
          stackIn_3_0 = CachedArchiveSource.pollAccountServiceRequest(0, param1, (String) null, param0, 0, (byte) -70, false);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("cg.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void configureMenuFontMetrics(int param0, int param1, BitmapFont param2, BitmapFont param3) {
        try {
          FieldValidationResult.field_a = param1;
          ChatContextAndLeaderboardSupport.field_a = param3;
          AwtRasterBuffer.field_d = param2;
          if (param0 != 0) {
            BitmapFont var5 = (BitmapFont) null;
            AccountAndMenuSupport.configureMenuFontMetrics(-72, -128, (BitmapFont) null, (BitmapFont) null);
          }
          QuickChatMenu.setInterfaceCenter(SoftwareRasterizer.field_h / 2, -104, SoftwareRasterizer.field_c / 2);
          DelegatingCanvas.setNoticeFontLineMetrics((byte) -116, param3.field_H, param2.field_t + param2.field_H, param3.field_t + param3.field_H, param2.field_H);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "cg.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isDisplayNameSeparator(int param0, char param1) {
        boolean stackIn_9_0 = false;
        if (param0 != 2) {
          field_c = (HuffmanCodec) null;
        }
        stackIn_9_0 = (param1 == 160) || (param1 == 32) || (param1 == 95) || (45 == param1);
        return stackIn_9_0;
    }

    final static void configureNoticeMenuChoices(byte param0, String param1, int param2, boolean param3, boolean param4) {
        String stackIn_4_0 = null;
        String stackIn_25_0 = null;
        int stackIn_25_1 = 0;
        boolean stackIn_26_2 = false;
        int stackIn_38_0 = 0;
        int stackIn_39_1 = 0;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        String var11 = null;
        int var7Lifetime1;
        int var9Lifetime1;
        int var8Lifetime1;
        int var8Lifetime2;
        var10 = Chess.field_G;
        try {
          FullscreenAndMenuSupport.field_a = true;
          TextLineMetrics.field_g = param2;
          var11 = param1;
          if (!param3) {
            stackIn_4_0 = EncodedNameLoginCredentials.field_m;
          } else {
            stackIn_4_0 = ChessScreenController.field_a;
          }
          var6 = stackIn_4_0;
          if (TextLineMetrics.field_g == 0) {
            var7 = TextFieldValidator.wrapTextToBalancedLines(var11, -9224, MarkerSliderRenderer.field_d, CachedArchiveSource.field_A, 480);
            var8 = 3 + var7;
            LobbyMenuAndPiecePreviewResources.field_e = new String[var8];
            PasswordLoginCredentials.field_l = new int[var8];
            for (var9 = 0; var9 < var8; var9++) {
              PasswordLoginCredentials.field_l[var9] = -1;
            }
            ModalDialog.field_L = new int[2];
            for (var9 = 0; var7 > var9; var9++) {
              LobbyMenuAndPiecePreviewResources.field_e[var9] = CachedArchiveSource.field_A[var9];
            }
            LobbyMenuAndPiecePreviewResources.field_e[-3 + var8] = "";
            LobbyMenuAndPiecePreviewResources.field_e[var8 - 2] = var6;
            PasswordLoginCredentials.field_l[-2 + var8] = 0;
            ModalDialog.field_L[0] = 1;
            LobbyMenuAndPiecePreviewResources.field_e[-1 + var8] = MarkerSliderRenderer.field_m;
            PasswordLoginCredentials.field_l[-1 + var8] = 1;
            ModalDialog.field_L[1] = 2;
          } else {
            if (TextLineMetrics.field_g != 1) {
              throw new IllegalArgumentException();
            }
            var7 = TextFieldValidator.wrapTextToBalancedLines(var11, -9224, MarkerSliderRenderer.field_d, CachedArchiveSource.field_A, 480);
            var8 = var7 + 2;
            LobbyMenuAndPiecePreviewResources.field_e = new String[var8];
            PasswordLoginCredentials.field_l = new int[var8];
            for (var9 = 0; var9 < var8; var9++) {
              PasswordLoginCredentials.field_l[var9] = -1;
            }
            ModalDialog.field_L = new int[1];
            for (var9 = 0; var9 < var7; var9++) {
              LobbyMenuAndPiecePreviewResources.field_e[var9] = CachedArchiveSource.field_A[var9];
            }
            LobbyMenuAndPiecePreviewResources.field_e[-2 + var8] = "";
            LobbyMenuAndPiecePreviewResources.field_e[var8 - 1] = MarkerSliderRenderer.field_m;
            PasswordLoginCredentials.field_l[-1 + var8] = 0;
            ModalDialog.field_L[0] = 2;
          }
          StatefulWidgetRenderer.field_u.field_f = ModalDialog.field_L.length;
          var7Lifetime1 = 0;
          for (var8Lifetime1 = 0; LobbyMenuAndPiecePreviewResources.field_e.length > var8Lifetime1; var8Lifetime1++) {
            stackIn_25_0 = LobbyMenuAndPiecePreviewResources.field_e[var8Lifetime1];
            stackIn_25_1 = param0 ^ -70;
            stackIn_26_2 = !(PasswordLoginCredentials.field_l[var8Lifetime1] < 0);
            var9Lifetime1 = FullscreenAndMenuSupport.measureMenuTextWidth(stackIn_25_0, stackIn_25_1, stackIn_26_2);
            if (-1 != PasswordLoginCredentials.field_l[var8Lifetime1]) {
              var9Lifetime1 = var9Lifetime1 + 2 * FrameTimer.field_e;
            }
            if (var7Lifetime1 < var9Lifetime1) {
              var7Lifetime1 = var9Lifetime1;
            }
          }
          LobbyMenuAndPiecePreviewResources.field_d = StatefulWidgetRenderer.field_u.field_f * (UiWidget.field_z + FaceNormal.field_e << 1);
          LobbyOutputAndQuickChatSupport.field_g = -(var7Lifetime1 >> 1) + MenuSelectionInput.field_k;
          DelayedGamePacket.field_o = -(var7Lifetime1 >> 1) + var7Lifetime1 + MenuSelectionInput.field_k;
          if (param0 != -25) {
            field_b = (byte[][]) null;
          }
          for (var8Lifetime2 = 0; var8Lifetime2 < LobbyMenuAndPiecePreviewResources.field_e.length; var8Lifetime2++) {
            stackIn_38_0 = LobbyMenuAndPiecePreviewResources.field_d;
            if (PasswordLoginCredentials.field_l[var8Lifetime2] >= 0) {
              stackIn_39_1 = LoginCredentialType.field_a;
            } else {
              stackIn_39_1 = MusicPatchNode.field_r;
            }
            LobbyMenuAndPiecePreviewResources.field_d = stackIn_38_0 + stackIn_39_1;
          }
          LobbyTabLayout.field_c = LobbyScrollbar.field_Fb - (LobbyMenuAndPiecePreviewResources.field_d >> 1);
          StatefulWidgetRenderer.field_u.initializeSelection(0, EditableTextField.getNoticeMenuRowAtPoint((byte) 107, BufferedSocket.field_k, ClientAudioAndRenderSupport.field_b), param4, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_44_0 = var5;
          stackIn_44_1 = new StringBuilder().append("cg.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void drawStartupProgressToCanvas(int param0, java.awt.Canvas param1) {
        try {
          if (~StripedProgressWidget.field_Q == param0) {
            Bzip2State.beforeStartupProgressDraw((byte) -72);
          }
          StartupProgressSupport.drawStartupProgressFrame(param0 + 11831, ViewportSizingController.field_n, FramedTextWidgetRenderer.field_o, NumericDateInputWidget.field_T);
          MusicPatch.drawRasterToCanvas(0, (byte) 98, param1, 0);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "cg.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearMenuAndChatCodecReferences(int param0) {
        field_b = (byte[][]) null;
        field_c = null;
        if (param0 != 1) {
          String var2 = (String) null;
          AccountAndMenuSupport.configureNoticeMenuChoices((byte) 53, (String) null, 88, true, false);
        }
    }

    static {
        field_b = new byte[50][];
    }
}
