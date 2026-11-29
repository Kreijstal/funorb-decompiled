/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReconnectDialogSupport {
    static QuickChatParameterType field_a;
    static RgbSprite field_c;
    static int[] field_d;
    static int[] field_b;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_d = null;
        if (param0 == -42) {
          field_a = null;
          field_b = null;
          return;
        }
        field_d = (int[]) null;
        field_a = null;
        field_b = null;
    }

    final static void drawClippedDottedRectangle(int param0, int param1, int param2, int param3, int param4) {
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        var13 = fleas.field_A ? 1 : 0;
        try {
          var5_int = param4 + param1;
          if (param3 != 1) {
            field_c = (RgbSprite) null;
          }
          var6 = param2 + param0;
          if (SoftwareRasterizer.field_l >= param1) {
            stackIn_6_0 = SoftwareRasterizer.field_l;
          } else {
            stackIn_6_0 = param1;
          }
          var7 = stackIn_6_0;
          if (param2 > SoftwareRasterizer.field_b) {
            stackIn_9_0 = param2;
          } else {
            stackIn_9_0 = SoftwareRasterizer.field_b;
          }
          var8 = stackIn_9_0;
          if (SoftwareRasterizer.field_h > var5_int) {
            stackIn_12_0 = var5_int;
          } else {
            stackIn_12_0 = SoftwareRasterizer.field_h;
          }
          var9 = stackIn_12_0;
          if (SoftwareRasterizer.field_i <= var6) {
            stackIn_15_0 = SoftwareRasterizer.field_i;
          } else {
            stackIn_15_0 = var6;
          }
          var10 = stackIn_15_0;
          if (SoftwareRasterizer.field_l <= param1 &&
            param1 < SoftwareRasterizer.field_h) {
            var11 = param1 + SoftwareRasterizer.field_d * var8;
            var12 = -var8 + var10 + 1 >> 1;
            while (true) {
              var12--;
              if (var12 < 0) {
                break;
              }
              SoftwareRasterizer.field_a[var11] = 16777215;
              var11 = var11 + SoftwareRasterizer.field_d * 2;
            }
          }
          if (SoftwareRasterizer.field_b <= param2 &&
            var6 < SoftwareRasterizer.field_i) {
            var11Lifetime1 = param2 * SoftwareRasterizer.field_d + var7;
            var12Lifetime1 = var9 + (1 - var7) >> 1;
            while (true) {
              var12Lifetime1--;
              if (var12Lifetime1 < 0) {
                break;
              }
              SoftwareRasterizer.field_a[var11Lifetime1] = 16777215;
              var11Lifetime1 += 2;
            }
          }
          if (SoftwareRasterizer.field_l <= var5_int &&
            var5_int < SoftwareRasterizer.field_h) {
            var11Lifetime2 = var5_int + ((var5_int - param1 & 1) + var8) * SoftwareRasterizer.field_d;
            var12Lifetime2 = var10 + 1 - var8 >> 1;
            while (true) {
              var12Lifetime2--;
              if (0 > var12Lifetime2) {
                break;
              }
              SoftwareRasterizer.field_a[var11Lifetime2] = 16777215;
              var11Lifetime2 = var11Lifetime2 + 2 * SoftwareRasterizer.field_d;
            }
          }
          if (SoftwareRasterizer.field_b <= param2) {
            if (SoftwareRasterizer.field_i <= var6) {
              return;
            }
            var11Lifetime3 = var7 + var6 * SoftwareRasterizer.field_d + (1 & -param2 + var6);
            var12Lifetime3 = -var7 + (var9 + 1) >> 1;
            while (true) {
              var12Lifetime3--;
              if (0 > var12Lifetime3) {
                return;
              }
              SoftwareRasterizer.field_a[var11Lifetime3] = 16777215;
              var11Lifetime3 += 2;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var5), "ek.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void showReconnectLoginDialog(byte param0) {
        String var1 = null;
        String var1Lifetime1;
        if (!MouseWheelInput.field_d) {
          throw new IllegalStateException();
        }
        if (FadingTooltip.field_x != null) {
          FadingTooltip.field_x.closeDialog(param0 ^ 22641);
          var1 = PacketBuffer.getBestAvailableLoginIdentifier(true);
          ClientMusicAndChatSupport.field_b = new LoginPanel(var1, (String) null, true, false, false);
          AccountDialogState.field_a.showDialog(AccountCreationStage.field_a, (byte) -35);
          if (param0 != -6) {
            ReconnectDialogSupport.showReconnectLoginDialog((byte) 6);
            AccountCreationStage.field_a.replaceContent(ClientMusicAndChatSupport.field_b, 26034);
            AccountCreationStage.field_a.finishResize(param0 ^ 5);
            return;
          }
          AccountCreationStage.field_a.replaceContent(ClientMusicAndChatSupport.field_b, 26034);
          AccountCreationStage.field_a.finishResize(param0 ^ 5);
          return;
        }
        var1Lifetime1 = PacketBuffer.getBestAvailableLoginIdentifier(true);
        ClientMusicAndChatSupport.field_b = new LoginPanel(var1Lifetime1, (String) null, true, false, false);
        AccountDialogState.field_a.showDialog(AccountCreationStage.field_a, (byte) -35);
        if (param0 == -6) {
          AccountCreationStage.field_a.replaceContent(ClientMusicAndChatSupport.field_b, 26034);
          AccountCreationStage.field_a.finishResize(param0 ^ 5);
          return;
        }
        ReconnectDialogSupport.showReconnectLoginDialog((byte) 6);
        AccountCreationStage.field_a.replaceContent(ClientMusicAndChatSupport.field_b, 26034);
        AccountCreationStage.field_a.finishResize(param0 ^ 5);
    }

    final static void selectLocalizedStartupMessages(int param0, int param1) {
        AwardServiceSupport.field_a = AppletCanvasState.field_b[param1];
        if (param0 != 10) {
          return;
        }
        ChatMessage.field_a = RankingRequest.field_p[param1];
        AccountServiceResult.field_a = LoadingMessageSupport.field_c[param1];
    }

    static {
        field_a = new QuickChatParameterType(15, 0, 1, 0);
        field_d = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071, 262143, 524287, 1048575, 2097151, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, 1073741823, 2147483647, -1};
        field_b = new int[10];
    }
}
