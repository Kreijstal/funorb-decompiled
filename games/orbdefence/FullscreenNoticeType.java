/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static RgbSprite field_a;

    final static void applyAccountDetailsValidationReply(int param0, String param1, String[] param2, int param3) {
        RuntimeException var4 = null;
        int var5 = 0;
        byte[] var6 = null;
        String[] var7 = null;
        String[] var8 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = OrbDefence.field_D ? 1 : 0;
        try {
          if (param0 > -11) {
            var6 = (byte[]) null;
            FullscreenNoticeType.buildDecodedAlphaBitmapFont(true, (byte[]) null);
          }
          FriendLookupAndAwardSupport.field_c = MenuPageState.field_d;
          if (param3 == 255) {
            stackIn_7_0 = !(13 <= AccountCreationAgeState.field_a);
            DiskArchiveRequest.field_q = LoginCredentialKind.createAccountSuccessResult(stackIn_7_0, (byte) -68);
            var7 = (String[]) null;
            ChatAndAccountNameSupport.publishAccountNameSuggestions((String[]) null, (byte) -73);
            return;
          }
          if (100 > param3) {
            DiskArchiveRequest.field_q = QuickChatPhrase.createAccountErrorResult(param3, param1, -3);
            return;
          }
          if (param3 > 105) {
            DiskArchiveRequest.field_q = QuickChatPhrase.createAccountErrorResult(param3, param1, -3);
            return;
          }
          var8 = param2;
          ChatAndAccountNameSupport.publishAccountNameSuggestions(var8, (byte) -66);
          DiskArchiveRequest.field_q = TextFieldValidator.createAccountSuggestionsResult(2, param2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_16_0 = var4;
          stackIn_16_1 = new StringBuilder().append("i.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 100) {
          FullscreenNoticeType.clearStaticReferences(8);
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static PalettedBitmapFont buildDecodedAlphaBitmapFont(boolean param0, byte[] param1) {
        PalettedBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        byte[] var3 = null;
        PalettedBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            return null;
          }
          var2 = new PalettedBitmapFont(param1, ClientFontResources.field_g, SpriteDecodeOffsetsAndPlatformState.field_a, SpriteFrameWidths.field_b, FullscreenAndDialogSupport.field_a, WhirlpoolHasher.field_g, IndexedSpritePixelPlanes.field_a);
          ProxySocketConnector.clearIndexedSpriteDecodeBuffersWithIntGuard(-118);
          if (param0) {
            var3 = (byte[]) null;
            FullscreenNoticeType.buildDecodedAlphaBitmapFont(true, (byte[]) null);
          }
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("i.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    static {
    }
}
