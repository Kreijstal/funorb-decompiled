/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameValidationAndGameOverResources {
    static boolean[] field_e;
    static AccountFeedbackAndFrameHistory field_f;
    static byte[][][] field_d;
    static FullscreenAndScoreMenuState field_b;
    static int field_c;
    static String field_a;

    final static EmailValidationError validateEmailDomainLabel(byte param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        int var4 = 0;
        int var5 = 0;
        EmailValidationError stackIn_3_0 = null;
        EmailValidationError stackIn_6_0 = null;
        EmailValidationError stackIn_16_0 = null;
        EmailValidationError stackIn_19_0 = null;
        Object stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        String var6 = null;
        var5 = SolKnight.field_L ? 1 : 0;
        try {
          var2_int = param1.length();
          if (var2_int == 0) {
            stackIn_3_0 = PlayfieldAndMenuResources.field_a;
            return stackIn_3_0;
          }
          if (var2_int > 63) {
            stackIn_6_0 = MatchingFieldValidator.field_o;
            return stackIn_6_0;
          }
          for (var3 = 0; var3 < var2_int; var3++) {
            var4 = param1.charAt(var3);
            if (var4 == 45) {
              if (0 == var3 ||
                var3 == var2_int - 1) {
                stackIn_16_0 = SingleChildWidgetContainer.field_C;
                return stackIn_16_0;
              }
            } else {
              if (AccountNameAlphabetAndSuggestions.field_b.indexOf(var4) == -1) {
                stackIn_19_0 = SingleChildWidgetContainer.field_C;
                return stackIn_19_0;
              }
            }
          }
          if (param0 > 102) {
            return null;
          }
          var6 = (String) null;
          NameValidationAndGameOverResources.createProxySocketConnector((String) null, -120, -30);
          stackIn_24_0 = null;
          return (EmailValidationError) (stackIn_24_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("rg.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    final static SocketConnector createProxySocketConnector(String param0, int param1, int param2) {
        ProxySocketConnector var3 = null;
        RuntimeException var3_ref = null;
        ProxySocketConnector stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new ProxySocketConnector();
          ((SocketConnector) ((Object) var3)).field_b = param1;
          if (param2 != 2525) {
            NameValidationAndGameOverResources.getCurrentAccountOrSessionValue(-91);
          }
          ((SocketConnector) ((Object) var3)).field_c = param0;
          stackIn_3_0 = var3;
          return (SocketConnector) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("rg.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void setMenuBackgroundScreenshots(Sprite[] param0, int param1) {
        try {
          int var2_int = 39 / ((param1 - 51) / 37);
          EmailLoginCredentials.field_d = param0;
          if (EmailLoginCredentials.field_d != null &&
            param0.length < 3) {
            throw new IllegalArgumentException("");
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "rg.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_e = null;
        field_d = (byte[][][]) null;
        if (param0 != -40) {
          field_a = (String) null;
        }
        field_a = null;
        field_f = null;
    }

    final static String getCurrentAccountOrSessionValue(int param0) {
        if (param0 != 0) {
          field_c = 11;
        }
        if (ContentTransitionDialog.field_Z == ComboAndScoreRowState.field_o) {
          return AlphaWidgetContainer.field_K;
        }
        if (PacketBuffer.field_i == ContentTransitionDialog.field_Z) {
          return StarSpritesAndAccountText.field_r;
        }
        if (!MenuPainterAndWeaponResources.field_h.hasValidationResponse(false)) {
          return StarSpritesAndAccountText.field_r;
        }
        return SoundCache.field_h;
    }

    static {
        field_f = new AccountFeedbackAndFrameHistory();
        field_b = new FullscreenAndScoreMenuState(8, 0, 4, 1);
        field_a = "Game over";
    }
}
