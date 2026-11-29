/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountFormAndCountryList {
    static AsyncUrlDownload field_b;
    static String field_a;

    final static BinaryBitmapFont createBitmapFontFromDecodedGlyphs(byte[] param0, int param1) {
        BinaryBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        Object stackIn_2_0 = null;
        BinaryBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == null) {
            stackIn_2_0 = null;
            return (BinaryBitmapFont) (stackIn_2_0);
          }
          if (param1 <= 25) {
            AccountFormAndCountryList.clearStaticReferences(-84);
          }
          var2 = new BinaryBitmapFont(param0, ConfirmedEmailAvailabilityValidator.field_s, DropTargetWidgetContainer.field_K, MidiNoteMask.field_m, ArchiveRequest.field_p, ClientStartupAndLoginServices.field_b);
          SocketConnector.clearDecodedSpriteSheet((byte) 101);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("fm.C(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final static LoginMethodPreference[] getLoginMethodPreferences(boolean param0) {
        if (!param0) {
          return new LoginMethodPreference[]{RasterBuffer.field_g, GameShell.field_u, MusicPatchEnvelope.field_j};
        }
        AccountFormAndCountryList.createAccountFormIdentifier(47);
        return new LoginMethodPreference[]{RasterBuffer.field_g, GameShell.field_u, MusicPatchEnvelope.field_j};
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 != -19266) {
          field_a = (String) null;
        }
    }

    final static AccountIdentifier createAccountFormIdentifier(int param0) {
        if (param0 != -32218) {
          return (AccountIdentifier) null;
        }
        return new AccountIdentifier(SquadEquipmentScreen.getAccountFormName(3), LoginMethodPreference.isAccountNameValidationPending(false));
    }

    static {
        field_a = "Create";
    }
}
