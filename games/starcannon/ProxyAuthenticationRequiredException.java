/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static Sprite field_c;
    static String[] field_b;
    static int field_a;
    static boolean[] field_d;
    static IntrusiveDeque field_e;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_b = null;
        field_c = null;
        field_d = null;
        if (param0 != -11434) {
          field_e = (IntrusiveDeque) null;
        }
    }

    final static void initializeGameConnectionState(String param0, int param1, int param2, PlatformTaskDispatcher param3, boolean param4, int param5, long param6, boolean param7, int param8, int param9, int param10, int param11, int param12, int param13) {
        try {
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          StringBuilder stackIn_19_1 = null;
          String stackIn_20_2 = null;
          Throwable decompiledCaughtException = null;
          IOException var15 = null;
          RuntimeException var15_ref = null;
          try {
            if (param5 != 22692) {
              field_d = (boolean[]) null;
            }
            RichTextLayout.field_p = new BitPacketBuffer(param11);
            PlayfieldEffect.field_b = new BitPacketBuffer(param2);
            SliderWidget.field_I = param9;
            LoadingTextAndDialogState.field_e = param4;
            BossMusicAndConnectionState.field_d = param10;
            PowerupAndPendingRequests.field_b = param8;
            FullscreenAndMenuSpriteState.field_a = param3;
            CheckBoxWidget.field_B = param6;
            PlayfieldEntity.field_s = param12;
            MeshMaterial.field_a = param0;
            QuickChatHelpAndProjection.field_i = param7;
            ValidationStatusIcon.field_A = param1;
            AgeAndAchievementMenuResources.field_c = param13;
            if (null == FullscreenAndMenuSpriteState.field_a.field_c) {
              return;
            }
            try {
              CanvasAndAudioSetup.field_c = new BufferedRandomAccessFile(FullscreenAndMenuSpriteState.field_a.field_c, 64, 0);
              return;
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var15 = (IOException) (Object) decompiledCaughtException;
              throw new RuntimeException(var15.toString());
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var15_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_16_0 = var15_ref;
            stackIn_16_1 = new StringBuilder().append("le.F(");
            if (param0 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_20_2 = "null";
            } else {
              stackIn_20_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void dismissSessionMenu(int param0) {
        if (!CheckBoxWidget.isSessionMenuActive(-23093)) {
          return;
        }
        AccountServiceResult.showSessionMenu((byte) 94, 4, false);
        int var1 = 71 / ((param0 + 80) / 40);
    }

    final static boolean shouldShowClientLoadingView(int param0) {
        if (param0 != 4) {
          field_a = -36;
          if (IntrusiveDeque.field_d < 20) {
            return true;
          }
          if (!NodeHashTableWithCursor.isLoadingViewReady((byte) -76)) {
            return true;
          }
          if (RegistrationAgreementPane.field_F <= 0) {
            return false;
          }
          if (!PacketBuffer.alwaysTrue((byte) -72)) {
            return true;
          }
          return false;
        }
        if (IntrusiveDeque.field_d < 20) {
          return true;
        }
        if (!NodeHashTableWithCursor.isLoadingViewReady((byte) -76)) {
          return true;
        }
        if (RegistrationAgreementPane.field_F <= 0) {
          return false;
        }
        if (!PacketBuffer.alwaysTrue((byte) -72)) {
          return true;
        }
        return false;
    }

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    final static void setMenuTextLayoutMetrics(int param0, int param1, int param2, int param3, int param4) {
        if (param0 != -4797) {
          return;
        }
        PasswordErrorAndFrameResources.field_c = param4;
        LoginPanel.field_D = param3;
        WidgetThemeAndAccountAlphabet.field_e = param1;
        SingleChildWidgetContainer.field_v = param2;
    }

    final static Sprite[] loadRgbSpriteFrames(int param0, int param1, byte param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        Sprite[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!AccountValidationResult.decodeArchivedSpriteSheet((byte) 116, param1, param0, param3)) {
            return null;
          }
          var4_int = 20 / ((-39 - param2) / 36);
          stackIn_4_0 = LoginPanel.buildDecodedRgbSprites(104);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("le.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_a = 50;
        field_b = new String[]{"Connecting to update server", "Verbinde mit Aktualisierungsserver", "Connexion au serveur de mise à jour", "Conectando ao servidor de atualização", "Met updateserver verbinden", "Connecting to update server (untranslated)"};
    }
}
