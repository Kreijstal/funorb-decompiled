/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SocialContact extends WidgetStyle {
    String field_V;
    static int field_sb;
    String field_qb;
    int field_tb;
    static AccountRequestState field_ub;
    static int field_pb;
    static ModalDialogHost field_S;
    static String[] field_ob;
    static int field_rb;

    final static boolean beginAccountCreation(String param0, boolean param1, int param2, byte param3, String param4, String param5, AccountRegistrationPanel param6) {
        AccountCreationResultPanel var7 = null;
        RuntimeException var7_ref = null;
        AccountCreationResultPanel var8 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -38) {
            field_pb = -128;
          }
          if (TextHotspotBounds.field_q != DequeWidgetContainer.field_D) {
            return false;
          }
          var8 = new AccountCreationResultPanel(PcmResampler.field_c, param6);
          var7 = var8;
          PcmResampler.field_c.showDialog((byte) -109, (UiWidget) (var8));
          if (WeightedCacheEntry.shouldSkipAccountForm(false)) {
            var8.showAccountCreationConnectionFailure(248);
            return true;
          }
          WeightedReferenceCache.field_j = param0;
          MenuArtworkSupport.field_d = null;
          HighscoreSubmissionRequest.field_q = param4;
          DequeCursor.field_i = param1;
          ValidationIndicatorPainter.field_d = param5;
          StrongCacheEntry.field_z = param2;
          TextHotspotBounds.field_q = field_ub;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_14_0 = var7_ref;
          stackIn_14_1 = new StringBuilder().append("hg.J(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param5 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param6 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_ob = null;
        int var1 = -51 / ((71 - param0) / 47);
        field_S = null;
        field_ub = null;
    }

    final static AccountCredentialValue getAccountNameCredential(byte param0) {
        String var1 = IntrusiveDeque.getCurrentLoginIdentifier(-120);
        if (var1 != null &&
          var1.indexOf('@') >= 0) {
          var1 = "";
        }
        if (param0 <= -11) {
          return new AccountCredentialValue(IntrusiveDeque.getCurrentLoginIdentifier(-52), ByteStorage.isValidatingAccountName((byte) -94));
        }
        SocialContact.reverseLowBits(-53, 13, (byte) 24);
        return new AccountCredentialValue(IntrusiveDeque.getCurrentLoginIdentifier(-52), ByteStorage.isValidatingAccountName((byte) -94));
    }

    static long bitwiseAnd(long param0, long param1) {
        return param0 & param1;
    }

    final static void writeAppletSessionCookie(java.applet.Applet param0, int param1, String param2) {
        try {
          String var3 = null;
          String var4 = null;
          String var5 = null;
          try {
            TrackedSoundEffect.field_h = param2;
            try {
              var3 = param0.getParameter("cookieprefix");
              var4 = param0.getParameter("cookiehost");
              var5 = var3 + "session=" + param2 + "; version=1; path=/; domain=" + var4;
              if (~param2.length() == param1) {
                var5 = var5 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              JavaScriptBridge.evaluate(true, "document.cookie=\"" + var5 + "\"", param0);
            } catch (Throwable throwable) {
            }
            AppletNavigationSupport.updateBrowserNavigationLinks((byte) -101, param0);
          } catch (RuntimeException runtimeException) {
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "hg.L(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    SocialContact() {
        super(0L, (WidgetStyle) null);
    }

    final static void resetLoginPanelWithAccountName(byte param0) {
        DialogTransitionPhase.replaceLoginPanel(HighscoreSubmissionRequest.field_q, param0 - 170, (String) null);
        if (param0 != 47) {
          SocialContact.releaseDeclaredStaticReferences(105);
        }
    }

    final static int reverseLowBits(int param0, int param1, byte param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param2 != -82) {
            field_pb = -26;
          }
          var3_int = 0;
          while (param0 > 0) {
            var3_int = param1 & 1 | var3_int << 1;
            param0--;
            param1 = param1 >>> 1;
          }
          stackIn_7_0 = var3_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var3), "hg.M(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_pb = 0;
        field_ub = new AccountRequestState();
        field_ob = new String[40];
    }
}
