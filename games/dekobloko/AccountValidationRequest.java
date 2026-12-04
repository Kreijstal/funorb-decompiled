/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountValidationRequest {
    static QuickChatParameterKind mixedSupport106State0011;
    static boolean booleanState0182;
    private String stringState0521;
    private boolean booleanState0183;
    private boolean booleanState0184;
    static GameApplet gameAppletState0001;
    static String stringState0522;
    static int integerState0771;
    static ArchiveNetworkClient networkSupport003State0003;
    static int integerState0772;
    static String stringState0523;

    public static void clearStaticReferences(boolean booleanArgument1) {
        mixedSupport106State0011 = null;
        if (booleanArgument1) {
          return;
        }
        stringState0523 = null;
        networkSupport003State0003 = null;
        stringState0522 = null;
    }

    final static int hashCp1252Text(CharSequence charSequenceArgument1, int integerArgument2) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        RuntimeException runtimeExceptionLocal3 = null;
        int integerLocal4 = 0;
        int integerLocal5 = 0;
        int integerLocal6 = 0;
        int stackIntegerLocal7 = 0;
        RuntimeException stackRuntimeExceptionLocal8 = null;
        StringBuilder stackStringBuilderLocal9 = null;
        String stackStringLocal10 = null;
        RuntimeException caughtExceptionLocal11 = null;
        integerLocal6 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          integerLocal2 = -43 / ((integerArgument2 + 74) / 38);
          integerLocal4 = charSequenceArgument1.length();
          integerLocal5 = 0;
          for (integerLocal1 = 0; integerLocal1 < integerLocal4; integerLocal1++) {
            integerLocal5 = (integerLocal5 << 5) + (-integerLocal5 + LobbyConnectionAndDisplaySupport.encodeCp1252Character(charSequenceArgument1.charAt(integerLocal1), (byte) 28));
          }
          stackIntegerLocal7 = integerLocal5;
          return stackIntegerLocal7;
        } catch (java.lang.RuntimeException caughtParameterLocal12) {
          caughtExceptionLocal11 = caughtParameterLocal12;
          runtimeExceptionLocal3 = caughtExceptionLocal11;
          stackRuntimeExceptionLocal8 = runtimeExceptionLocal3;
          stackStringBuilderLocal9 = new StringBuilder().append("ta.A(");
          if (charSequenceArgument1 == null) {
            stackStringLocal10 = "null";
          } else {
            stackStringLocal10 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal8), ((StringBuilder) (Object) stackStringBuilderLocal9).append(stackStringLocal10).append(',').append(integerArgument2).append(')').toString());
        }
    }

    final static boolean shouldDrawStartupSequence(byte byteArgument1) {
        boolean stackBooleanLocal1 = false;
        if (byteArgument1 > -22) {
          AccountValidationRequest.clearStaticReferences(false);
        }
        boolean frameRemainderLocal2 = true;
        if (ContentTransitionDialog.integerState0091 >= 20 &&
          ResizableModalDialog.isMainInterfaceReady((byte) 124) && (!(LobbyAssetsAndLogoEffects.integerState0052 > 0) ||
          FunOrbClient.allowsClientStartupToContinue((byte) 31))) {
          stackBooleanLocal1 = false;
          frameRemainderLocal2 = false;
        }
        else {
          stackBooleanLocal1 = true;
        }
        return stackBooleanLocal1;
    }

    final static boolean areStartupUiAssetsReady(ResourceArchive resourceArchiveArgument1, ResourceArchive resourceArchiveArgument2, int integerArgument3, ResourceArchive resourceArchiveArgument4) {
        RuntimeException runtimeExceptionLocal1 = null;
        RuntimeException stackRuntimeExceptionLocal2 = null;
        StringBuilder stackStringBuilderLocal3 = null;
        String stackStringLocal4 = null;
        StringBuilder stackStringBuilderLocal5 = null;
        String stackStringLocal6 = null;
        StringBuilder stackStringBuilderLocal7 = null;
        String stackStringLocal8 = null;
        RuntimeException caughtExceptionLocal9 = null;
        try {
          if (!resourceArchiveArgument1.ensureIndexLoaded((byte) 121)) {
            return false;
          }
          if (!resourceArchiveArgument1.tryLoadGroupByName("commonui", (byte) -101)) {
            return false;
          }
          if (resourceArchiveArgument2.ensureIndexLoaded((byte) 121) &&
            resourceArchiveArgument2.tryLoadGroupByName("commonui", (byte) -117)) {
            if (resourceArchiveArgument4.ensureIndexLoaded((byte) 121) &&
              resourceArchiveArgument4.tryLoadGroupByName("button.gif", (byte) -34)) {
              if (integerArgument3 != -21) {
                stringState0523 = (String) null;
              }
              return true;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException caughtParameterLocal10) {
          caughtExceptionLocal9 = caughtParameterLocal10;
          runtimeExceptionLocal1 = caughtExceptionLocal9;
          stackRuntimeExceptionLocal2 = runtimeExceptionLocal1;
          stackStringBuilderLocal3 = new StringBuilder().append("ta.I(");
          if (resourceArchiveArgument1 == null) {
            stackStringLocal4 = "null";
          } else {
            stackStringLocal4 = "{...}";
          }
          stackStringBuilderLocal5 = ((StringBuilder) (Object) stackStringBuilderLocal3).append(stackStringLocal4).append(',');
          if (resourceArchiveArgument2 == null) {
            stackStringLocal6 = "null";
          } else {
            stackStringLocal6 = "{...}";
          }
          stackStringBuilderLocal7 = ((StringBuilder) (Object) stackStringBuilderLocal5).append(stackStringLocal6).append(',').append(integerArgument3).append(',');
          if (resourceArchiveArgument4 == null) {
            stackStringLocal8 = "null";
          } else {
            stackStringLocal8 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal2), ((StringBuilder) (Object) stackStringBuilderLocal7).append(stackStringLocal8).append(')').toString());
        }
    }

    final static RgbSprite[] buildThinBorderedNineSliceFrame(boolean booleanArgument1, int integerArgument2, int integerArgument3, int integerArgument4, int integerArgument5) {
        if (booleanArgument1) {
          AccountValidationRequest.buildThinBorderedNineSliceFrame(false, 17, -88, -29, -62);
        }
        return ContentTransitionDialog.buildBorderedNineSliceFrame(integerArgument4, 1, integerArgument5, 1, 1, false, integerArgument3, integerArgument2, 3);
    }

    final void completeValidation(int integerArgument1, boolean booleanArgument2) {
        this.booleanState0183 = true;
        this.booleanState0184 = booleanArgument2 ? true : false;
        if (integerArgument1 != -21) {
          AccountValidationRequest.clearStaticReferences(false);
        }
    }

    final boolean isValidationAccepted(int integerArgument1) {
        if (integerArgument1 != -3348) {
          return false;
        }
        return this.booleanState0184;
    }

    final boolean hasValidationResponse(int integerArgument1) {
        if (integerArgument1 < 49) {
          return false;
        }
        return this.booleanState0183;
    }

    AccountValidationRequest(String stringArgument1) {
        this.booleanState0183 = false;
        this.booleanState0184 = false;
        try {
          this.stringState0521 = stringArgument1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ta.<init>(" + (stringArgument1 != null ? "{...}" : "null") + ')');
        }
    }

    final String getValidationInput(byte byteArgument1) {
        if (byteArgument1 < 59) {
          this.booleanState0183 = true;
        }
        return this.stringState0521;
    }

    static {
        gameAppletState0001 = null;
        stringState0522 = "Fullscreen mode";
        integerState0771 = 0;
        mixedSupport106State0011 = new QuickChatParameterKind(1, 2, 2, 0);
        stringState0523 = "Auto-respond to <%0>";
    }
}
