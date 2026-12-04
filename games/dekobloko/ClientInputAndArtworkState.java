/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientInputAndArtworkState {
    static PopupActionMenu sceneWidgetPart002State0001;
    static int[][] integerArrayArrayState0012;
    static RawPcmStream[] rawPcmStreamArrayState0002;
    static String[] stringArrayState0014;
    static RgbSprite[][] rgbSpriteArrayArrayState0008;
    static String stringState0261;
    static MouseInput mouseInputState0001;
    static String stringState0262;

    final static void setMembershipBannerArtwork(int integerArgument1, RgbSprite rgbSpriteArgument2, String stringArgument3) {
        try {
          PlayerBoardUpdateQueue.rgbSpriteState0030 = rgbSpriteArgument2;
          KeyboardInputHandler.stringState0358 = stringArgument3;
          if (integerArgument1 != 200) {
            mouseInputState0001 = (MouseInput) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ik.G(" + integerArgument1 + ',' + (rgbSpriteArgument2 != null ? "{...}" : "null") + ',' + (stringArgument3 != null ? "{...}" : "null") + ')');
        }
    }

    final static void playMenuSelectionSound(int integerArgument1) {
        if (integerArgument1 < 34) {
          integerArrayArrayState0012 = (int[][]) null;
          DialogMessagePane.playCenteredSoundAtFullVolume(TooltipAndAccountSupport.rawSoundState0023, 22);
          return;
        }
        DialogMessagePane.playCenteredSoundAtFullVolume(TooltipAndAccountSupport.rawSoundState0023, 22);
    }

    public static void clearStaticReferences(int integerArgument1) {
        rawPcmStreamArrayState0002 = null;
        stringState0261 = null;
        mouseInputState0001 = null;
        if (integerArgument1 >= 74) {
          stringArrayState0014 = null;
          stringState0262 = null;
          rgbSpriteArrayArrayState0008 = (RgbSprite[][]) null;
          sceneWidgetPart002State0001 = null;
          integerArrayArrayState0012 = (int[][]) null;
          return;
        }
    }

    final synchronized static long correctedCurrentTimeMillis(int integerArgument1) {
        long longLocal1 = 0L;
        if (integerArgument1 == 4) {
          longLocal1 = System.currentTimeMillis();
          if (!(StartupFrameRenderer.longState0022 <= longLocal1)) {
            PointerAndDialogHitTestState.longState0042 = PointerAndDialogHitTestState.longState0042 + (-longLocal1 + StartupFrameRenderer.longState0022);
          }
          StartupFrameRenderer.longState0022 = longLocal1;
          return PointerAndDialogHitTestState.longState0042 + longLocal1;
        }
        return -114L;
    }

    final static int calculateChainBonusScore(byte byteArgument1, int integerArgument2) {
        int integerLocal1 = -14 % ((byteArgument1 - 36) / 56);
        return 200 * (-1 + integerArgument2) * integerArgument2;
    }

    final static boolean isIgnoredPlayerName(String stringArgument1, byte byteArgument2) {
        RuntimeException runtimeExceptionLocal1 = null;
        boolean stackBooleanLocal2 = false;
        RuntimeException stackRuntimeExceptionLocal3 = null;
        StringBuilder stackStringBuilderLocal4 = null;
        String stackStringLocal5 = null;
        RuntimeException caughtExceptionLocal6 = null;
        try {
          if (byteArgument2 != -118) {
            rgbSpriteArrayArrayState0008 = (RgbSprite[][]) null;
          }
          stackBooleanLocal2 = (ValidationStatusIcon.findIgnoredPlayerByName(-3805, stringArgument1) != null);
          return stackBooleanLocal2;
        } catch (java.lang.RuntimeException caughtParameterLocal7) {
          caughtExceptionLocal6 = caughtParameterLocal7;
          runtimeExceptionLocal1 = caughtExceptionLocal6;
          stackRuntimeExceptionLocal3 = runtimeExceptionLocal1;
          stackStringBuilderLocal4 = new StringBuilder().append("ik.D(");
          if (stringArgument1 == null) {
            stackStringLocal5 = "null";
          } else {
            stackStringLocal5 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal3), ((StringBuilder) (Object) stackStringBuilderLocal4).append(stackStringLocal5).append(',').append(byteArgument2).append(')').toString());
        }
    }

    final static AccountValidationRequest getEmailAvailabilityRequest(int integerArgument1, String stringArgument2) {
        RuntimeException runtimeExceptionLocal1 = null;
        AccountValidationRequest stackMixedSupport119Local2 = null;
        AccountValidationRequest stackMixedSupport119Local3 = null;
        RuntimeException stackRuntimeExceptionLocal4 = null;
        StringBuilder stackStringBuilderLocal5 = null;
        String stackStringLocal6 = null;
        RuntimeException caughtExceptionLocal7 = null;
        try {
          if (ThemeTips.mixedSupport119State0001.hasValidationResponse(91) &&
            !stringArgument2.equals(ThemeTips.mixedSupport119State0001.getValidationInput((byte) 86))) {
            ThemeTips.mixedSupport119State0001 = MusicTrack.createAccountValidationRequest(0, stringArgument2);
          }
          if (integerArgument1 > 96) {
            stackMixedSupport119Local3 = ThemeTips.mixedSupport119State0001;
            return stackMixedSupport119Local3;
          }
          stackMixedSupport119Local2 = (AccountValidationRequest) null;
          return stackMixedSupport119Local2;
        } catch (java.lang.RuntimeException caughtParameterLocal8) {
          caughtExceptionLocal7 = caughtParameterLocal8;
          runtimeExceptionLocal1 = caughtExceptionLocal7;
          stackRuntimeExceptionLocal4 = runtimeExceptionLocal1;
          stackStringBuilderLocal5 = new StringBuilder().append("ik.F(").append(integerArgument1).append(',');
          if (stringArgument2 == null) {
            stackStringLocal6 = "null";
          } else {
            stackStringLocal6 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal4), ((StringBuilder) (Object) stackStringBuilderLocal5).append(stackStringLocal6).append(')').toString());
        }
    }

    static {
        stringArrayState0014 = new String[]{null, "Or click", "Or click", "Or click", "Or click", "Or click", "Or click", "Or click"};
        stringState0261 = "Offer unrated rematch";
        rgbSpriteArrayArrayState0008 = new RgbSprite[6][4];
        rawPcmStreamArrayState0002 = new RawPcmStream[8];
        mouseInputState0001 = new MouseInput();
        stringState0262 = "Open";
    }
}
