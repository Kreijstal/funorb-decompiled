/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuSelectionInput {
    int field_f;
    static String field_b;
    private int field_d;
    static int field_g;
    private int field_l;
    private int field_a;
    int field_h;
    static int field_k;
    private int field_j;
    private int field_c;
    static LobbyWidget field_i;
    boolean field_e;

    final void captureCurrentKey(byte param0) {
        this.field_a = 0;
        if (param0 > -2) {
          return;
        }
        this.field_l = 0;
        this.field_j = 0;
        if (0 == this.field_c) {
          this.field_j = AccountRequestText.field_a;
        }
    }

    final boolean isNextOptionRequested(int param0) {
        boolean stackIn_9_0 = false;
        if (param0 != 84) {
          this.updatePointerSelection(61, -108, 32);
        }
        stackIn_9_0 = (this.field_l == 1) || (this.field_j == 97) || (this.field_j == 84) || (this.field_j == 83);
        return stackIn_9_0;
    }

    final void updatePointerSelection(int param0, int param1, int param2) {
        if (param2 >= this.field_f) {
          throw new IllegalArgumentException();
        }
        if (this.field_f <= param0) {
          throw new IllegalArgumentException();
        }
        if (param1 != 99) {
          this.isPointerHeld(false);
        }
        this.field_l = 0;
        this.field_a = 0;
        this.field_j = 0;
        if (QuickChatCacheSupport.field_d != 0) {
          this.field_e = true;
          this.field_d = DropTargetWidgetContainer.field_R;
          this.field_l = QuickChatCacheSupport.field_d;
          this.field_a = QuickChatCacheSupport.field_d;
          this.field_h = param0;
          this.field_c = QuickChatCacheSupport.field_d;
        }
        if (this.field_c != 0 &&
          0 != ChatColorAndFrameSupport.field_f) {
          if (this.field_d <= 0) {
            this.field_d = LobbyOverlayState.field_f;
            this.field_l = this.field_c;
          }
          this.field_d = this.field_d - 1;
        }
        if (QuickChatCacheSupport.field_d == 0 &&
          0 == ChatColorAndFrameSupport.field_f) {
          this.field_c = 0;
        }
        if (this.field_c == 0 && (this.field_e ||
          AlphaWidgetContainer.field_O)) {
          if (param2 < 0) {
            if (this.field_e) {
              this.field_h = -1;
            }
          } else {
            if (param2 == this.field_h) {
            }
            this.field_h = param2;
            this.field_e = true;
          }
        }
    }

    final void updatePointerSelectionFromBounds(int param0, int param1, int param2, int param3, int param4) {
        int var6 = this.findOptionAt(-1, param4, param2, param1, ClientAudioAndRenderSupport.field_b, BufferedSocket.field_k, param3);
        int var7 = this.findOptionAt(param0 - 62, param4, param2, param1, StartupProgressSupport.field_f, TextHotspotBounds.field_m, param3);
        if (param0 != 61) {
          this.initializeSelection(-57, 37, false, 100);
        }
        this.updatePointerSelection(var7, 99, var6);
    }

    final boolean isPreviousOptionRequested(int param0) {
        boolean stackIn_7_0 = false;
        if (param0 != 0) {
          return false;
        }
        stackIn_7_0 = (this.field_l == 2) || (this.field_j == 96);
        return stackIn_7_0;
    }

    final boolean isRightPressed(int param0) {
        if (param0 != 97) {
          this.field_e = false;
        }
        return this.field_j == 97 ? true : false;
    }

    final static String removeIgnoredPlayer(String param0, int param1, String param2, int param3) {
        RuntimeException var4 = null;
        BitPacketBuffer var5 = null;
        int var6 = 0;
        ContactListRow var7 = null;
        CharSequence var8 = null;
        String stackIn_2_0 = null;
        String stackIn_6_0 = null;
        String stackIn_10_0 = null;
        Object stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = (CharSequence) ((Object) param2);
          if (!AccountRequestState.isValidAccountName(var8, 21257)) {
            stackIn_2_0 = IntrusiveDequeIterator.field_a;
            return stackIn_2_0;
          }
          if (2 != LobbyChatMessage.field_g) {
            stackIn_6_0 = AccountCheckboxRenderer.field_e;
            return stackIn_6_0;
          }
          var7 = PendingLobbyRequest.findIgnoredContactByName(param3 - 15023, param0);
          if (var7 == null) {
            stackIn_10_0 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyTextIconWidget.field_Ib, new String[]{param0}, (byte) -90);
            return stackIn_10_0;
          }
          var7.unlink(-2193);
          var7.unlinkSecondary(param3);
          TextFieldFrameRenderer.field_v = TextFieldFrameRenderer.field_v - 1;
          var5 = EditableTextField.field_U;
          var5.writeCipheredByte(param1, -123);
          var5.position = var5.position + 1;
          var6 = var5.position;
          var5.writeByte(3, (byte) -112);
          var5.writeString(-120, param2);
          var5.backpatchByteLength(var5.position - var6, -1);
          stackIn_12_0 = null;
          return (String) (stackIn_12_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("of.C(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param3).append(')').toString());
        }
    }

    private final int findOptionAt(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param0 != -1) {
          this.isNextOptionRequested(-39);
        }
        if (param3 <= param5 && param5 < param2 && param4 >= param1 &&
          param6 * this.field_f + param1 > param4) {
          return (-param1 + param4) / param6;
        }
        return -1;
    }

    final void initializeSelection(int param0, int param1, boolean param2, int param3) {
        this.field_c = param3;
        this.field_e = param2 ? true : false;
        if (!this.field_e) {
          this.field_h = param0;
        } else {
          this.field_h = param1;
        }
    }

    final void handleVerticalNavigation(byte param0) {
        int var2 = -119 % ((param0 - 78) / 32);
        this.field_l = 0;
        this.field_j = 0;
        this.field_a = 0;
        if (this.field_c == 0 &&
          AccountRequestText.field_a == 98) {
          if (this.field_h <= 0) {
            this.field_h = this.field_f;
          }
          this.field_e = false;
          this.field_h = this.field_h - 1;
        }
        if (this.field_c == 0) {
          this.field_j = AccountRequestText.field_a;
        }
        if (this.field_c == 0 &&
          99 == AccountRequestText.field_a) {
          this.field_h = this.field_h + 1;
          if (this.field_h >= this.field_f) {
            this.field_h = 0;
          }
          this.field_e = false;
        }
    }

    final static boolean hasTutorialStatsButtonMarker(java.applet.Applet param0, byte param1) {
        try {
          int var5 = 0;
          String var2 = null;
          String var3 = null;
          String[] var4 = null;
          int var6 = 0;
          int var7 = 0;
          String var8 = null;
          boolean stackIn_19_0 = false;
          RuntimeException stackIn_22_0 = null;
          StringBuilder stackIn_22_1 = null;
          String stackIn_23_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var2_ref = null;
          RuntimeException var2_ref2 = null;
          var7 = Chess.field_G;
          try {
            if (NumericDateInputWidget.field_U) {
              return true;
            }
            try {
              if (param1 <= 61) {
                var8 = (String) null;
                MenuSelectionInput.removeIgnoredPlayer((String) null, 68, (String) null, 35);
              }
              var2 = "tuhstatbut";
              var3 = (String) (JavaScriptBridge.callWithoutArguments(true, "getcookies", param0));
              var4 = PasswordValidationSupport.splitOnCharacter((byte) -118, ';', var3);
              for (var5 = 0; var5 < var4.length; var5++) {
                var6 = var4[var5].indexOf('=');
                if (0 <= var6 &&
                  var4[var5].substring(0, var6).trim().equals(var2)) {
                  return true;
                }
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = decompiledCaughtException;
            }
            stackIn_19_0 = (null != param0.getParameter("tuhstatbut"));
            return stackIn_19_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_22_0 = var2_ref2;
            stackIn_22_1 = new StringBuilder().append("of.S(");
            if (param0 == null) {
              stackIn_23_2 = "null";
            } else {
              stackIn_23_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean isHomePressed(byte param0) {
        if (param0 != 94) {
          return false;
        }
        return this.field_j == 102 ? true : false;
    }

    final static void resetTooltipState(int param0) {
        ChessBoardState.field_e = false;
        LobbyWidgetNode.field_u = 0;
        BoundedRandomAccessFile.field_j = null;
        if (param0 != -103) {
          return;
        }
        ProgressMessageDialog.field_Db = -1;
        ModalDialogHost.field_S = -1;
    }

    final boolean isPointerHeld(boolean param0) {
        if (param0) {
          return true;
        }
        return this.field_c != 0 ? true : false;
    }

    final boolean isClickOrConfirmRequested(byte param0) {
        java.applet.Applet var3;
        boolean stackIn_8_0 = false;
        if (param0 <= 31) {
          var3 = (java.applet.Applet) null;
          MenuSelectionInput.hasTutorialStatsButtonMarker((java.applet.Applet) null, (byte) -89);
        }
        stackIn_8_0 = (0 != this.field_a) || (this.field_j == 84) || (83 == this.field_j);
        return stackIn_8_0;
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (param0) {
          return;
        }
        field_i = null;
    }

    final static void drawMenuOverlay(boolean param0, int param1) {
        int var2 = -11 % ((-59 - param1) / 63);
        LobbyContextMenu.drawLobbyOverlayBackdrop(83, true, param0);
    }

    final boolean isLeftPressed(int param0) {
        if (param0 != -97) {
          this.field_e = false;
        }
        return this.field_j == 96 ? true : false;
    }

    final static String formatLobbyEventMessage(int param0, int param1, String param2) {
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_9_0 = null;
        String stackIn_14_0 = null;
        String stackIn_18_0 = null;
        String stackIn_21_0 = null;
        String stackIn_25_0 = null;
        String stackIn_28_0 = null;
        String stackIn_32_0 = null;
        String stackIn_36_0 = null;
        String stackIn_40_0 = null;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        java.applet.Applet var4 = null;
        try {
          if (1 == param0) {
            stackIn_3_0 = MatchingFieldValidator.substituteIndexedPlaceholders(ProgressDialog.field_eb, new String[]{param2}, (byte) -93);
            return stackIn_3_0;
          }
          if (param0 == 2) {
            stackIn_6_0 = MatchingFieldValidator.substituteIndexedPlaceholders(GuestPlayConfirmationForm.field_S, new String[]{param2}, (byte) -83);
            return stackIn_6_0;
          }
          if (param0 == 3) {
            stackIn_9_0 = MatchingFieldValidator.substituteIndexedPlaceholders(PlayerReportPacketSupport.field_a, new String[]{param2}, (byte) -121);
            return stackIn_9_0;
          }
          if (param1 != -26564) {
            var4 = (java.applet.Applet) null;
            MenuSelectionInput.hasTutorialStatsButtonMarker((java.applet.Applet) null, (byte) 31);
          }
          if (param0 == 4) {
            stackIn_14_0 = MatchingFieldValidator.substituteIndexedPlaceholders(IterableNodeHashTable.field_b, new String[]{param2}, (byte) -79);
            return stackIn_14_0;
          }
          if (5 == param0) {
            stackIn_18_0 = MatchingFieldValidator.substituteIndexedPlaceholders(MusicPatchEnvelope.field_h, new String[]{param2}, (byte) -56);
            return stackIn_18_0;
          }
          if (param0 == 6) {
            stackIn_21_0 = MatchingFieldValidator.substituteIndexedPlaceholders(TextFieldFrameRenderer.field_y, new String[]{param2}, (byte) -93);
            return stackIn_21_0;
          }
          if (7 == param0) {
            stackIn_25_0 = MatchingFieldValidator.substituteIndexedPlaceholders(NumericDateInputWidget.field_V, new String[]{param2}, (byte) -64);
            return stackIn_25_0;
          }
          if (param0 == 8) {
            stackIn_28_0 = MatchingFieldValidator.substituteIndexedPlaceholders(LoginBootstrapSupport.field_a, new String[]{param2}, (byte) -47);
            return stackIn_28_0;
          }
          if (11 == param0) {
            stackIn_32_0 = MatchingFieldValidator.substituteIndexedPlaceholders(TypeZeroEncodedNameCredentials.field_o, new String[]{param2}, (byte) -64);
            return stackIn_32_0;
          }
          if (param0 == 12) {
            stackIn_36_0 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyCheckbox.field_Lb, new String[]{param2}, (byte) -85);
            return stackIn_36_0;
          }
          if (param0 != 13) {
            return null;
          }
          stackIn_40_0 = MatchingFieldValidator.substituteIndexedPlaceholders(ModelResourceBase.field_c, new String[]{param2}, (byte) -121);
          return stackIn_40_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_44_0 = var3;
          stackIn_44_1 = new StringBuilder().append("of.M(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(')').toString());
        }
    }

    final boolean isEndPressed(boolean param0) {
        if (!param0) {
          return false;
        }
        return 103 == this.field_j ? true : false;
    }

    MenuSelectionInput(int param0) {
        this.field_h = 0;
        this.field_e = false;
        this.field_f = param0;
    }

    static {
        field_b = "You need a rating of <%1> to play with the current options.";
    }
}
