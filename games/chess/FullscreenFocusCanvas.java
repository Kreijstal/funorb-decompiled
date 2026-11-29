/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    static long field_f;
    static String field_j;
    static String field_k;
    static String field_e;
    static int[] field_c;
    static String field_i;
    static boolean field_d;
    volatile boolean focusLost;
    java.awt.Frame fullscreenFrame;
    static WidgetThemeAndTooltipStyle field_a;
    static float field_h;

    final void exitFullscreen(PlatformTaskDispatcher param0, int param1) {
        try {
          LoginPanel.exitFullscreenFrame(this.fullscreenFrame, param0, param1 ^ -103);
          if (param1 != -3) {
            FullscreenFocusCanvas.repeatCharacter((byte) 81, 'O', -12);
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "a.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    final static String requestAddIgnore(int param0, String param1, byte param2) {
        RuntimeException var3 = null;
        int var4 = 0;
        BitPacketBuffer var5 = null;
        CharSequence var6 = null;
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_9_0 = null;
        String stackIn_13_0 = null;
        String stackIn_16_0 = null;
        String stackIn_19_0 = null;
        String stackIn_22_0 = null;
        Object stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = (CharSequence) ((Object) param1);
          if (!AccountRequestState.isValidAccountName(var6, 21257)) {
            stackIn_3_0 = IntrusiveDequeIterator.field_a;
            return stackIn_3_0;
          }
          if (MusicPatchNode.matchesLocalDisplayName((byte) 13, param1)) {
            stackIn_6_0 = AccountRequestState.field_a;
            return stackIn_6_0;
          }
          if (LobbyChatMessage.field_g != 2) {
            stackIn_9_0 = MidiNoteMask.field_j;
            return stackIn_9_0;
          }
          if (AccountAndContactSupport.isIgnoredPlayerName(param1, -19554)) {
            stackIn_13_0 = MatchingFieldValidator.substituteIndexedPlaceholders(LobbyContextMenuController.field_g, new String[]{param1}, (byte) -94);
            return stackIn_13_0;
          }
          if (TextFieldFrameRenderer.field_v >= 100) {
            stackIn_16_0 = ScrollableLobbyPanel.field_Hb;
            return stackIn_16_0;
          }
          if (RichTextLayout.hasFriendWithName(param1, -52)) {
            stackIn_19_0 = MatchingFieldValidator.substituteIndexedPlaceholders(UiWidget.field_B, new String[]{param1}, (byte) -85);
            return stackIn_19_0;
          }
          if (param2 != 64) {
            stackIn_22_0 = (String) null;
            return stackIn_22_0;
          }
          var5 = EditableTextField.field_U;
          var5.writeCipheredByte(param0, param2 - 165);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(2, (byte) 68);
          var5.writeString(-121, param1);
          var5.backpatchByteLength(-var4 + var5.position, -1);
          stackIn_24_0 = null;
          return (String) (stackIn_24_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_27_0 = var3;
          stackIn_27_1 = new StringBuilder().append("a.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param2).append(')').toString());
        }
    }

    final static AccountServiceResult createAccountSuggestionsResult(String[] args, int param1) {
        AccountServiceResult var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        AccountServiceResult stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new AccountServiceResult(false);
          var3 = -37 / ((-21 - param1) / 51);
          var2.suggestions = args;
          stackIn_1_0 = var2;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_4_0 = var2_ref;
          stackIn_4_1 = new StringBuilder().append("a.C(");
          if (args == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearFullscreenCanvasResources(int param0) {
        field_e = null;
        field_i = null;
        field_k = null;
        field_j = null;
        field_c = null;
        if (param0 == -9) {
          field_a = null;
          return;
        }
        String var2 = (String) null;
        FullscreenFocusCanvas.requestAddIgnore(19, (String) null, (byte) 40);
        field_a = null;
    }

    final static java.awt.Container getActiveFrameOrAppletContainer(byte param0) {
        if (param0 != -110) {
          return (java.awt.Container) null;
        }
        if (AccountAndLobbyOverlaySupport.field_a != null) {
          return (java.awt.Container) ((Object) AccountAndLobbyOverlaySupport.field_a);
        }
        return (java.awt.Container) ((Object) ArrayWidgetContainer.getActiveApplet(81));
    }

    final static String getLobbyGameClosureMessage(int param0, String param1, int param2) {
        RuntimeException var3 = null;
        String[] var4 = null;
        String stackIn_2_0 = null;
        String stackIn_5_0 = null;
        String stackIn_9_0 = null;
        String stackIn_13_0 = null;
        String stackIn_17_0 = null;
        String stackIn_21_0 = null;
        String stackIn_25_0 = null;
        String stackIn_28_0 = null;
        Object stackIn_32_0 = null;
        RuntimeException stackIn_35_0 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 3) {
            stackIn_2_0 = ProgressReplyAndPointerSupport.field_o;
            return stackIn_2_0;
          }
          if (param0 == 6) {
            stackIn_5_0 = PasswordFieldRenderer.field_L;
            return stackIn_5_0;
          }
          if (param0 == 7) {
            stackIn_9_0 = ChessMenuAndNotationSupport.field_g;
            return stackIn_9_0;
          }
          if (param0 == 8) {
            stackIn_13_0 = AlphaWidgetContainer.field_P;
            return stackIn_13_0;
          }
          if (param0 == 9) {
            stackIn_17_0 = DequeWidgetContainer.field_F;
            return stackIn_17_0;
          }
          if (param0 == 10) {
            stackIn_21_0 = QuickChatPhraseDefinition.field_q;
            return stackIn_21_0;
          }
          if (param0 == 11) {
            stackIn_25_0 = PasswordFieldRenderer.field_N;
            return stackIn_25_0;
          }
          if (param0 == 14) {
            stackIn_28_0 = MatchingFieldValidator.substituteIndexedPlaceholders(BufferedSocket.field_b, new String[]{param1}, (byte) -119);
            return stackIn_28_0;
          }
          if (param2 == -3) {
            return null;
          }
          var4 = (String[]) null;
          FullscreenFocusCanvas.createAccountSuggestionsResult((String[]) null, -18);
          stackIn_32_0 = null;
          return (String) (stackIn_32_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_35_0 = var3;
          stackIn_35_1 = new StringBuilder().append("a.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_35_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void attachKeyboardListeners(int param0, java.awt.Component param1) {
        try {
          param1.setFocusTraversalKeysEnabled(false);
          int var2_int = 15 / ((param0 - 36) / 59);
          param1.addKeyListener(ChatVisibilityAndAccountResultState.field_d);
          param1.addFocusListener(ChatVisibilityAndAccountResultState.field_d);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "a.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void update(java.awt.Graphics param0) {
    }

    public final void paint(java.awt.Graphics param0) {
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.focusLost = true;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "a.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    FullscreenFocusCanvas() {
    }

    final static String repeatCharacter(byte param0, char param1, int param2) {
        int var4 = 0;
        int var5 = Chess.field_G;
        char[] var6 = new char[param2];
        char[] var3 = var6;
        for (var4 = 0; param2 > var4; var4++) {
          var6[var4] = param1;
        }
        if (param0 >= 55) {
          return new String(var3);
        }
        field_k = (String) null;
        return new String(var3);
    }

    static {
        field_e = "Chat is currently disabled.";
        field_i = "Enter name of friend to delete from list";
        field_k = "Private";
        field_j = "You are invited to <%0>'s game.";
    }
}
