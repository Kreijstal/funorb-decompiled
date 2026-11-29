/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameEncoding {
    static int field_b;
    static IndexedSprite[] field_a;

    public static void clearStaticReferences(byte param0) {
        if (param0 > -117) {
          return;
        }
        field_a = null;
    }

    final static long encodeBase37AccountName(int param0, CharSequence param1) {
        int var5 = 0;
        long stackIn_22_0 = 0L;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        int var4 = 0;
        int var6 = 0;
        int var7 = 0;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var2_long = 0L;
          var4 = param1.length();
          if (param0 < 42) {
            field_a = (IndexedSprite[]) null;
          }
          for (var5 = 0; var5 < var4; var5++) {
            var2_long = var2_long * 37L;
            var6 = param1.charAt(var5);
            if (var6 >= 65 &&
              var6 <= 90) {
              var2_long = var2_long + (long)(1 + (var6 - 65));
            } else if (var6 >= 97 &&
              var6 <= 122) {
              var2_long = var2_long + (long)(-97 + (1 + var6));
            } else {
              if (var6 >= 48 &&
                var6 <= 57) {
                var2_long = var2_long + (long)(27 + var6 - 48);
              }
            }
            if (var2_long < 177917621779460413L) {
              continue;
            }
            break;
          }
          while (var2_long % 37L == 0L) {
            if (var2_long != 0L) {
              var2_long = var2_long / 37L;
              continue;
            }
            break;
          }
          stackIn_22_0 = var2_long;
          return stackIn_22_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("ub.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final static void initializeMenuSpriteTable(int param0) {
        FullscreenStatusDialog.field_hb = new RgbSprite[]{CheckboxPainter.field_a, PasswordValidator.field_t, MouseWheelInput.field_d, SocketArchiveNetworkClient.field_p, GameAppletShell.field_i, ClientResourceFactories.field_b, ProgressQuery.field_p, ButtonSpriteResources.field_e, SocketConnector.field_e, SocketArchiveNetworkClient.field_s, ProgressQuery.field_q, RichTextWidget.field_M, RadialSelectorWidget.field_L, QuickChatParameterType.field_c, LevelArchiveSupport.field_c, DrPhlogistonSavesTheEarth.field_J, MenuArtworkSupport.field_c, MusicPatchPcmStream.field_o, SectorCacheStore.field_b, ModalDialog.field_P, CheckboxWidget.field_K, null, BitPacketBuffer.field_p, GameProgressQuery.field_i[param0], GameLoginPacketSupport.field_d, IntHashTable.field_b, GameplayPresentationSupport.field_d, ProgressQuery.field_p, LoginPacketMethod.field_e, BitPacketBuffer.field_p};
    }

    static {
    }
}
