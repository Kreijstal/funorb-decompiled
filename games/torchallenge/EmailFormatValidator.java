/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailFormatValidator extends TextFieldValidator {
    static String[] field_s;
    static QuickChatFieldType field_n;
    static String[] field_p;
    static int[] field_o;
    static int[] field_r;
    static long field_m;
    static int[] field_q;

    EmailFormatValidator(EditableTextField param0) {
        super(param0);
    }

    final FieldValidationStatus getValidationStatus(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        FieldValidationStatus stackIn_7_0 = null;
        FieldValidationStatus stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          stackIn_3_0 = (null != AccountAndRankingSupport.validateEmailAddress(param1, true)) ? 0 : 1;
          var3_int = stackIn_3_0;
          if (param0 != 24) {
            EmailFormatValidator.getAccountEmailInput(-25);
          }
          if (var3_int != 0) {
            stackIn_9_0 = ArchiveIndex.field_w;
            return stackIn_9_0;
          }
          stackIn_7_0 = SpriteLoader.field_c;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("il.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static String getAccountEmailInput(int param0) {
        if (InterfaceAndGamePacketState.field_i == WidgetStyleLayer.field_a) {
          return GameKeyHandler.field_d;
        }
        if (!HighscoreSubmission.field_k.hasAvailabilityReply(param0 ^ param0)) {
          return HighscoreSubmission.field_k.getEmailAddress(0);
        }
        if (InterfaceAndGamePacketState.field_i == SavedGameUpdate.field_p) {
          return HighscoreSubmission.field_k.getEmailAddress(0);
        }
        return TextLayout.field_b;
    }

    final String getValidationMessage(String param0, byte param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -24) {
            stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          if (this.getValidationStatus((byte) 24, param0) != SpriteLoader.field_c) {
            stackIn_7_0 = BufferedCacheFile.field_c;
            return stackIn_7_0;
          }
          stackIn_5_0 = GameClientBase.field_r;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("il.C(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void openConfiguredGameNoticeOverlay(boolean param0, int param1) {
        if (null == HighscoreSubmission.field_p) {
          ModalDialogHost.buildGameNoticeFrameSprites((byte) 125);
        }
        if (param1 != 0) {
          return;
        }
        ArchiveAndInterfaceSupport.configureAndOpenNoticeOverlay(2, -66, SecondaryNodeDequeIterator.field_e, 32, HighscoreSubmission.field_p, HighscoreSubmission.field_p, param0, SecondaryNodeDequeIterator.field_e.field_x, ArchiveIndex.field_x, 24, 24, 8, 18, 320, 240);
    }

    final static String normalizeAccountName(CharSequence param0, byte param1) {
        int var6 = 0;
        StringBuilder discarded$0 = null;
        Object stackIn_3_0 = null;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        StringBuilder var5 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 == null) {
            stackIn_3_0 = null;
            return (String) (stackIn_3_0);
          }
          var2_int = 0;
          var3 = param0.length();
          while (var3 > var2_int) {
            if (SecondaryNodeDeque.isAccountNameSeparator(95, param0.charAt(var2_int))) {
              var2_int++;
              continue;
            }
            break;
          }
          while (var2_int < var3) {
            if (SecondaryNodeDeque.isAccountNameSeparator(95, param0.charAt(-1 + var3))) {
              var3--;
              continue;
            }
            break;
          }
          var4 = var3 - var2_int;
          if (var4 < 1) {
            return null;
          }
          if (var4 > 12) {
            return null;
          }
          var5 = new StringBuilder(var4);
          for (var6 = var2_int; var6 < var3; var6++) {
            var7 = param0.charAt(var6);
            if (RasterStateAndInterfaceResources.isValidTypedCharacter((byte) 82, (char) var7)) {
              var8 = DraggableWidgetContainer.normalizeAccountNameCharacter((char) var7, (byte) -111);
              if (0 != var8) {
                discarded$0 = var5.append((char) var8);
              }
            }
          }
          if (param1 != 21) {
            EmailFormatValidator.openConfiguredGameNoticeOverlay(true, -106);
          }
          if (var5.length() != 0) {
            return var5.toString();
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_32_0 = var2;
          stackIn_32_1 = new StringBuilder().append("il.A(");
          if (param0 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawLoadingOverlayToCanvas(int param0, java.awt.Canvas param1) {
        if (11 == WidgetStyleLayer.field_c) {
          LevelDecoder.clearDeclaredStaticReferences(-122);
        }
        if (param0 != -20895) {
          return;
        }
        try {
          LoadingDialogAndSpriteEffects.showLoadingProgressDialog(LoadingStatusAndSavePackets.field_b, 127, AmbientSoundController.field_d, LabeledWidgetContainer.field_G);
          IntrusiveDequeCursor.drawRasterToCanvas(0, 0, param1, param0 + 20895);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "il.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_q = null;
        field_s = null;
        field_o = null;
        field_r = null;
        if (param0 != 8) {
          field_p = (String[]) null;
        }
        field_n = null;
        field_p = null;
    }

    static {
        field_s = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        field_n = new QuickChatFieldType(2, 4, 4, 0);
        field_o = new int[]{3, 4, 5};
        field_p = new String[]{"4 more towers.", "2 more master monks.", "Many more seals and riches to collect."};
        field_q = new int[16];
        field_r = new int[8192];
    }
}
