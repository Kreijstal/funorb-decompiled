/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordLoginCredentials extends LoginCredentials {
    private String field_h;
    private String field_k;
    static LoginCredentialType field_i;
    static LobbyWidget field_j;
    static int[] field_l;
    static java.awt.Frame field_e;
    static RoundedTextButton field_d;
    static String field_f;
    static String field_g;

    final static String getAccountIdentifierWithFallback(byte param0) {
        String var1;
        String var1Lifetime1;
        if (param0 <= -42) {
          var1 = "";
          if (null != ResourceArchive.field_b) {
            var1 = ResourceArchive.field_b.getAccountIdentifier((byte) 52);
          }
          if (var1.length() == 0) {
            var1 = LobbyContactSupport.getCachedAccountIdentifier((byte) -84);
          }
          if (var1.length() == 0) {
            var1 = ByteArrayPoolSupport.field_e;
          }
          return var1;
        }
        PasswordLoginCredentials.clearStaticReferences((byte) 58);
        var1Lifetime1 = "";
        if (null != ResourceArchive.field_b) {
          var1Lifetime1 = ResourceArchive.field_b.getAccountIdentifier((byte) 52);
        }
        if (var1Lifetime1.length() == 0) {
          var1Lifetime1 = LobbyContactSupport.getCachedAccountIdentifier((byte) -84);
        }
        if (var1Lifetime1.length() == 0) {
          var1Lifetime1 = ByteArrayPoolSupport.field_e;
        }
        return var1Lifetime1;
    }

    final static int getBoardVerticalOffset(byte param0) {
        int var2 = 0;
        ChessMatchSession var1 = AccountNameAvailabilityValidator.getDisplayedChessMatch(param0 ^ -23115);
        int var2Lifetime1;
        int var2Lifetime2;
        if (param0 != -63) {
          return -28;
        }
        if (var1 == null) {
          var2 = 0;
          return var2;
        }
        if (var1.field_b) {
          var2Lifetime1 = -(480 - AccountNameAvailabilityValidator.field_m.field_wb) / 2;
          return var2Lifetime1;
        }
        var2Lifetime2 = 0;
        return var2Lifetime2;
    }

    public static void clearStaticReferences(byte param0) {
        field_i = null;
        field_e = null;
        field_f = null;
        if (param0 == 98) {
          field_l = null;
          field_j = null;
          field_g = null;
          field_d = null;
          return;
        }
        field_g = (String) null;
        field_l = null;
        field_j = null;
        field_g = null;
        field_d = null;
    }

    final static boolean rankingRowPrecedes(byte param0, int param1, int param2, boolean param3) {
        int var4;
        int var5;
        int var6;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        if (param3) {
          if (QuickChatParameterType.field_d[param1] < QuickChatParameterType.field_d[param2]) {
            return true;
          }
          if (QuickChatParameterType.field_d[param1] > QuickChatParameterType.field_d[param2]) {
            return false;
          }
          if (TextDecodingAndLobbyAssets.field_a[param1] < TextDecodingAndLobbyAssets.field_a[param2]) {
            return true;
          }
          if (TextDecodingAndLobbyAssets.field_a[param1] > TextDecodingAndLobbyAssets.field_a[param2]) {
            return false;
          }
          var5 = 28 / ((param0 - 59) / 61);
          var4 = FullscreenAndMenuSupport.field_j[param1] + (BufferedSocket.field_e[param1] + MatchingFieldValidator.field_n[param1]);
          var6 = FullscreenAndMenuSupport.field_j[param2] + BufferedSocket.field_e[param2] + MatchingFieldValidator.field_n[param2];
          if (var6 > var4) {
            return true;
          }
          if (var6 < var4) {
            return false;
          }
          return !(param2 <= param1);
        }
        if (TextDecodingAndLobbyAssets.field_a[param2] > TextDecodingAndLobbyAssets.field_a[param1]) {
          return true;
        }
        if (TextDecodingAndLobbyAssets.field_a[param1] > TextDecodingAndLobbyAssets.field_a[param2]) {
          return false;
        }
        if (QuickChatParameterType.field_d[param2] > QuickChatParameterType.field_d[param1]) {
          return true;
        }
        if (QuickChatParameterType.field_d[param1] > QuickChatParameterType.field_d[param2]) {
          return false;
        }
        var5Lifetime1 = 28 / ((param0 - 59) / 61);
        var4Lifetime1 = FullscreenAndMenuSupport.field_j[param1] + (BufferedSocket.field_e[param1] + MatchingFieldValidator.field_n[param1]);
        var6Lifetime1 = FullscreenAndMenuSupport.field_j[param2] + BufferedSocket.field_e[param2] + MatchingFieldValidator.field_n[param2];
        if (var6Lifetime1 > var4Lifetime1) {
          return true;
        }
        if (var6Lifetime1 < var4Lifetime1) {
          return false;
        }
        if (param2 <= param1) {
          return false;
        }
        return true;
    }

    final void writeCredentials(PacketBuffer param0, byte param1) {
        try {
          param0.writePrefixedString(true, this.field_k);
          param0.writeBase38String(this.field_h, false);
          if (param1 != 123) {
            this.field_k = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ec.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    PasswordLoginCredentials(String param0, String param1) {
        try {
          this.field_h = param1;
          this.field_k = param0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ec.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final LoginCredentialType getCredentialType(byte param0) {
        if (param0 <= 27) {
          PacketBuffer var3 = (PacketBuffer) null;
          this.writeCredentials((PacketBuffer) null, (byte) -84);
          return field_i;
        }
        return field_i;
    }

    static {
        field_i = new LoginCredentialType(3);
        field_g = "Rook";
    }
}
