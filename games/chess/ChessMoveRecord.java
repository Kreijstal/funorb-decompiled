/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChessMoveRecord {
    int field_d;
    static LobbyWidget field_c;
    static String field_g;
    int field_e;
    static String field_b;
    int field_f;
    static String field_a;

    final static void setContactVisibilityPreference(int param0, byte param1, int param2, int param3) {
        if (0 == param0 &&
          ChatTextAndNavigationSupport.field_d != param2) {
          ChatTextAndNavigationSupport.field_d = param2;
          EmailFormatValidator.field_l = true;
          GzipInflater.writeChatVisibilityPreferences(-6446, param3);
        }
        if (1 == param0 &&
          GuestPlayConfirmationForm.field_Q != param2) {
          GuestPlayConfirmationForm.field_Q = param2;
          EmailFormatValidator.field_l = true;
          GzipInflater.writeChatVisibilityPreferences(-6446, param3);
        }
        if (2 == param0 &&
          param2 != WeightedLruCache.field_d) {
          WeightedLruCache.field_d = param2;
          EmailFormatValidator.field_l = true;
          GzipInflater.writeChatVisibilityPreferences(param1 - 6347, param3);
        }
        if (param1 != -99) {
          ChessMoveRecord.clearStaticReferences((byte) 15);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        int var1 = -5 / ((-50 - param0) / 60);
        field_c = null;
        field_b = null;
        field_g = null;
    }

    final static EmailSyntaxResult validateEmailDomain(String param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String[] var3 = null;
        String[] var4 = null;
        int var5 = 0;
        String var6 = null;
        EmailSyntaxResult var7 = null;
        int var8 = 0;
        EmailSyntaxResult stackIn_6_0 = null;
        EmailSyntaxResult stackIn_10_0 = null;
        EmailSyntaxResult stackIn_13_0 = null;
        EmailSyntaxResult stackIn_18_0 = null;
        EmailSyntaxResult stackIn_21_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Chess.field_G;
        try {
          var2_int = param0.length();
          if (param1 < 75) {
            field_c = (LobbyWidget) null;
          }
          if (var2_int == 0) {
            stackIn_6_0 = AchievementNotification.field_j;
            return stackIn_6_0;
          }
          if (255 < var2_int) {
            stackIn_10_0 = ScrollableLobbyPane.field_Ob;
            return stackIn_10_0;
          }
          var3 = PasswordValidationSupport.splitOnCharacter((byte) -118, '.', param0);
          if (var3.length < 2) {
            stackIn_13_0 = AchievementNotification.field_j;
            return stackIn_13_0;
          }
          var4 = var3;
          var5 = 0;
          while (true) {
            if (var5 >= var4.length) {
              stackIn_21_0 = LobbySelectionState.rejectNumericEmailDomainLabel(var3[var3.length - 1], false);
              return stackIn_21_0;
            }
            var6 = var4[var5];
            var7 = LobbyAndLogoSupport.validateEmailDomainLabel(var6, (byte) -55);
            if (var7 == null) {
              var5++;
              continue;
            }
            break;
          }
          stackIn_18_0 = var7;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("oj.D(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void openDisplayNameSelectionPanel(int param0) {
        if (ArchiveProvider.field_d != null) {
          ArchiveProvider.field_d.closeDialog((byte) -112);
        }
        BufferedSocket.field_u = new DisplayNameSelectionPanel();
        StatefulWidgetRenderer.field_w.replaceContent(BufferedSocket.field_u, 78);
        if (param0 <= 120) {
          field_a = (String) null;
        }
    }

    ChessMoveRecord(int param0, int param1, int param2) {
        this.field_d = param1;
        this.field_f = param0;
        this.field_e = param2;
    }

    static {
        field_g = "Invalid date";
        field_a = "Username: ";
        field_b = "Game full";
    }
}
