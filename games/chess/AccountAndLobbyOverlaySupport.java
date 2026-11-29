/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountAndLobbyOverlaySupport {
    static int[] field_c;
    static int field_e;
    static String field_b;
    static java.awt.Frame field_a;
    static String field_f;
    static String field_d;

    final static void writeEncryptedCredentialPayload(java.math.BigInteger param0, PacketBuffer param1, PacketBuffer param2, int param3, java.math.BigInteger param4) {
        if (param3 <= 53) {
          return;
        }
        try {
          AccountPayloadAndStartupSupport.writeEncryptedCredentialBlocks(0, param1.position, param0, param2, -21105, param4, param1.data);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "lk.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearAccountAndLobbyOverlayResources(int param0) {
        field_f = null;
        field_c = null;
        field_b = null;
        field_a = null;
        field_d = null;
        if (param0 != 0) {
          java.math.BigInteger var2 = (java.math.BigInteger) null;
          AccountAndLobbyOverlaySupport.writeEncryptedCredentialPayload((java.math.BigInteger) null, (PacketBuffer) null, (PacketBuffer) null, 110, (java.math.BigInteger) null);
        }
    }

    final static void completeAccountCreationRequest(String[] args, int param1, int param2, String param3) {
        RuntimeException var4 = null;
        int var5 = 0;
        int stackIn_4_0 = 0;
        boolean stackIn_5_1 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Chess.field_G;
        try {
          DelegatingCanvas.field_a = SingleChildWidgetContainer.field_D;
          if (param1 != param2) {
            if (100 <= param2 &&
              param2 <= 105) {
              ChatVisibilityAndAccountResultState.field_a = FullscreenFocusCanvas.createAccountSuggestionsResult(args, param1 ^ -183);
              return;
            }
            ChatVisibilityAndAccountResultState.field_a = LobbyAssetsAndRequests.createAccountErrorResult(param3, param2, (byte) 90);
            return;
          }
          stackIn_4_0 = 18621;
          stackIn_5_1 = !(SecondaryNodeDeque.field_f >= 13);
          ChatVisibilityAndAccountResultState.field_a = LobbyContextMenu.createAccountSuccessResult(stackIn_4_0, stackIn_5_1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("lk.A(");
          if (args == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static boolean isLobbyOverlayActive(byte param0) {
        if (param0 < 77) {
          return true;
        }
        if (null != LobbyMenuAndLeaderboardState.field_d) {
          return true;
        }
        if (ContactListRow.isContactNamePromptOpen(-105)) {
          return true;
        }
        if (null != GzipInflater.field_h) {
          return true;
        }
        if (!ClientOverlayAndReplySupport.isQuickChatOverlayOpen(7)) {
          return false;
        }
        return true;
    }

    static {
        field_c = new int[8192];
        field_e = 0;
        field_b = "The account name you use to access RuneScape and other Jagex.com games";
        field_f = "Show lobby chat from my friends";
        field_d = "Try again";
    }
}
