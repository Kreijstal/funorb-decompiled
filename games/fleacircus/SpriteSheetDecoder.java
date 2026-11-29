/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SpriteSheetDecoder {
    static FrameTimer field_b;
    static int[] field_c;
    static String field_a;

    final static void decodeIndexedSpriteSheet(byte[] param0, byte param1) {
        byte dupTemp$0 = 0;
        byte dupTemp$1 = 0;
        int stackIn_36_0 = 0;
        int stackIn_37_1 = 0;
        int stackIn_47_0 = 0;
        int stackIn_48_1 = 0;
        RuntimeException stackIn_53_0 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        byte[] var8 = null;
        byte[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        PacketBuffer var16 = null;
        PacketBuffer var17 = null;
        byte[] var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        var15 = fleas.field_A ? 1 : 0;
        try {
          var16 = new PacketBuffer(param0);
          var17 = var16;
          var17.position = param0.length - 2;
          UsernameLoginCredentials.field_l = var17.readUnsignedShort((byte) -68);
          if (param1 != -91) {
            return;
          }
          BeveledMenuButton.field_I = new int[UsernameLoginCredentials.field_l];
          NetworkGameClient.field_t = new byte[UsernameLoginCredentials.field_l][];
          DebouncedFieldValidator.field_i = new boolean[UsernameLoginCredentials.field_l];
          ArchiveLoadProgress.field_d = new byte[UsernameLoginCredentials.field_l][];
          NameSuggestionsPanel.field_H = new int[UsernameLoginCredentials.field_l];
          EmailValidationError.field_a = new int[UsernameLoginCredentials.field_l];
          PlayerDisplayNameState.field_b = new int[UsernameLoginCredentials.field_l];
          var17.position = -(UsernameLoginCredentials.field_l * 8) + (-7 + param0.length);
          DefaultTextWidgetRenderer.field_e = var17.readUnsignedShort((byte) 75);
          ArchiveSourceManager.field_k = var17.readUnsignedShort((byte) -49);
          var3 = 1 + (255 & var17.readUnsignedByte(false));
          for (var4 = 0; UsernameLoginCredentials.field_l > var4; var4++) {
            BeveledMenuButton.field_I[var4] = var16.readUnsignedShort((byte) 62);
          }
          for (var4Lifetime1 = 0; UsernameLoginCredentials.field_l > var4Lifetime1; var4Lifetime1++) {
            PlayerDisplayNameState.field_b[var4Lifetime1] = var17.readUnsignedShort((byte) -124);
          }
          for (var4Lifetime2 = 0; var4Lifetime2 < UsernameLoginCredentials.field_l; var4Lifetime2++) {
            NameSuggestionsPanel.field_H[var4Lifetime2] = var17.readUnsignedShort((byte) 106);
          }
          for (var4Lifetime3 = 0; var4Lifetime3 < UsernameLoginCredentials.field_l; var4Lifetime3++) {
            EmailValidationError.field_a[var4Lifetime3] = var17.readUnsignedShort((byte) -74);
          }
          var17.position = -(UsernameLoginCredentials.field_l * 8) + param0.length - (7 + (-1 + var3) * 3);
          MouseInputHandler.field_d = new int[var3];
          for (var4Lifetime4 = 1; var3 > var4Lifetime4; var4Lifetime4++) {
            MouseInputHandler.field_d[var4Lifetime4] = var17.readUnsignedMedium(true);
            if (0 == MouseInputHandler.field_d[var4Lifetime4]) {
              MouseInputHandler.field_d[var4Lifetime4] = 1;
            }
          }
          var17.position = 0;
          for (var4Lifetime5 = 0; UsernameLoginCredentials.field_l > var4Lifetime5; var4Lifetime5++) {
            var5 = NameSuggestionsPanel.field_H[var4Lifetime5];
            var6 = EmailValidationError.field_a[var4Lifetime5];
            var7 = var6 * var5;
            var20 = new byte[var7];
            var18 = var20;
            var8 = var18;
            ArchiveLoadProgress.field_d[var4Lifetime5] = var20;
            var21 = new byte[var7];
            var19 = var21;
            var9 = var19;
            NetworkGameClient.field_t[var4Lifetime5] = var21;
            var10 = 0;
            var11 = var17.readUnsignedByte(false);
            if ((1 & var11) == 0) {
              for (var12 = 0; var12 < var7; var12++) {
                var8[var12] = var17.readByte(-124);
              }
              if ((var11 & 2) != 0) {
                for (var12 = 0; var7 > var12; var12++) {
                  dupTemp$0 = var17.readByte(TooltipState.bitwiseXor((int) param1, 31));
                  var9[var12] = dupTemp$0;
                  var13 = dupTemp$0;
                  stackIn_47_0 = var10;
                  if (var13 == -1) {
                    stackIn_48_1 = 0;
                  } else {
                    stackIn_48_1 = 1;
                  }
                  var10 = stackIn_47_0 | stackIn_48_1;
                }
              }
            } else {
              for (var12 = 0; var5 > var12; var12++) {
                for (var13 = 0; var13 < var6; var13++) {
                  var8[var12 + var5 * var13] = var17.readByte(-65);
                }
              }
              if ((2 & var11) != 0) {
                for (var12 = 0; var5 > var12; var12++) {
                  for (var13 = 0; var13 < var6; var13++) {
                    dupTemp$1 = var17.readByte(-107);
                    var9[var5 * var13 + var12] = dupTemp$1;
                    var14 = dupTemp$1;
                    stackIn_36_0 = var10;
                    if (var14 == -1) {
                      stackIn_37_1 = 0;
                    } else {
                      stackIn_37_1 = 1;
                    }
                    var10 = stackIn_36_0 | stackIn_37_1;
                  }
                }
              }
            }
            DebouncedFieldValidator.field_i[var4Lifetime5] = var10 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_53_0 = var2;
          stackIn_53_1 = new StringBuilder().append("l.D(");
          if (param0 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_53_0), ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void clearStartupDialogPainterReferences(byte param0) {
        ProgressMessageDialog.field_kb = null;
        FullscreenStatusDialog.field_bb = null;
        int var1 = -5 % ((param0 - 44) / 58);
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -29049) {
          return;
        }
        field_b = null;
        field_c = null;
    }

    final static void showAccountNameDialog(int param0) {
        if (FadingTooltip.field_x != null) {
          FadingTooltip.field_x.closeDialog(param0 - 22645);
        }
        if (param0 != 0) {
          field_a = (String) null;
        }
        AwtRasterBuffer.field_e = new DisplayNameSelectionPanel();
        AccountCreationStage.field_a.replaceContent(AwtRasterBuffer.field_e, param0 ^ 26034);
    }

    static {
        field_a = "Username: ";
    }
}
