/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NetworkArchiveRequest extends ArchiveRequest {
    static String field_K;
    PacketBuffer field_G;
    static int field_J;
    static String field_E;
    static String field_H;
    int field_D;
    byte field_I;

    final byte[] getData(byte param0) {
        if (param0 != -115) {
          String[] var3 = (String[]) null;
          NetworkArchiveRequest.completeAccountCreationRequest((String) null, (String[]) null, (byte) -97, -80);
          if (this.field_C) {
            throw new RuntimeException();
          }
          if (this.field_G.position >= this.field_G.payload.length - this.field_I) {
            return this.field_G.payload;
          }
          throw new RuntimeException();
        }
        if (this.field_C) {
          throw new RuntimeException();
        }
        if (this.field_G.position >= this.field_G.payload.length - this.field_I) {
          return this.field_G.payload;
        }
        throw new RuntimeException();
    }

    final int getProgressPercent(int param0) {
        if (null == this.field_G) {
          return 0;
        }
        if (param0 == 100) {
          return this.field_G.position * 100 / (-this.field_I + this.field_G.payload.length);
        }
        return -24;
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_H = null;
        if (param0 != 256) {
          field_K = (String) null;
          field_E = null;
          field_K = null;
          return;
        }
        field_E = null;
        field_K = null;
    }

    final static void drawClientNotice(int param0) {
        int var1 = DraggableWidgetContainer.getAccountDialogContentWidth(-14933);
        int var2 = NameSuggestionsPanel.getTicksSinceKeyboardInput(param0 ^ param0);
        MineFluidGrid.field_e.drawFrame(var2 + (LoginAndMineState.field_b << 1), DelimitedTextField.field_p - LoginAndMineState.field_b, var1 + (ProxyAuthenticationRequiredException.field_c << 1), 26202, MusicPatchNode.field_o - ProxyAuthenticationRequiredException.field_c);
        AccountRegistrationPanel.drawClientNoticeContents(-107);
    }

    final static void completeAccountCreationRequest(String param0, String[] param1, byte param2, int param3) {
        RuntimeException var4 = null;
        int var5 = 0;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = MinerDisturbance.field_ab;
        try {
          if (param2 != -98) {
            field_E = (String) null;
          }
          ProxySocketConnector.field_l = MembershipExpansionPanel.field_p;
          if (param3 == 255) {
            stackIn_7_0 = !(BufferedRandomAccessFile.field_j >= 13);
            DisplayMode.field_g = LoginCredentials.createAccountSuccessResult(stackIn_7_0, (byte) 105);
            return;
          }
          if (100 > param3) {
            DisplayMode.field_g = CachedArchiveSource.createAccountErrorResult(param3, param0, true);
            return;
          }
          if (param3 <= 105) {
            DisplayMode.field_g = StandardContentDialog.createAccountSuggestionsResult(124, param1);
            return;
          }
          DisplayMode.field_g = CachedArchiveSource.createAccountErrorResult(param3, param0, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("ee.B(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean handleMineEditorShortcut(byte param0) {
        int var1_int = 0;
        int var3 = 0;
        boolean stackIn_5_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        MineEditorShortcut var2 = null;
        var3 = MinerDisturbance.field_ab;
        try {
          if (53 == DelimitedTextField.field_t) {
            stackIn_5_0 = !(DelimitedTextRecord.field_o);
            DelimitedTextRecord.field_o = stackIn_5_0;
            return true;
          }
          if (!DelimitedTextRecord.field_o) {
            return false;
          }
          if (DelimitedTextField.field_t == 13) {
            DelimitedTextRecord.field_o = false;
            return true;
          }
          var1_int = 0;
          if (GuestPlayConfirmationForm.field_O[86] &&
            GuestPlayConfirmationForm.field_O[82]) {
            var1_int = 3;
          } else if (!GuestPlayConfirmationForm.field_O[86] &&
            GuestPlayConfirmationForm.field_O[82]) {
            var1_int = 1;
          } else {
            if (GuestPlayConfirmationForm.field_O[86] &&
              !GuestPlayConfirmationForm.field_O[82]) {
              var1_int = 2;
            }
          }
          var2 = (MineEditorShortcut) (ClientSoundAndShortcutSupport.field_b.beginForward(103));
          while (var2 != null) {
            if (var1_int == var2.field_q &&
              var2.field_w == DelimitedTextField.field_t) {
              var2.field_u.activateEditorAction(false);
              DelimitedTextRecord.field_o = false;
              return true;
            }
            var2 = (MineEditorShortcut) (ClientSoundAndShortcutSupport.field_b.nextForward((byte) 56));
          }
          if (param0 == 75) {
            return false;
          }
          field_J = -10;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "ee.D(" + param0 + ')');
        }
    }

    NetworkArchiveRequest() {
    }

    static {
        field_E = "Discard";
        field_J = 256;
        field_H = "Reset Tips";
        field_K = "Return to game";
    }
}
