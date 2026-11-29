/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupAssetAndAccountSupport {
    static String field_a;

    final static void resetArchiveConnectionCounters(byte param0) {
        IntRecordWriteRequest.field_s.field_a = 0;
        IntRecordWriteRequest.field_s.field_e = 0;
        if (param0 != -26) {
          StartupAssetAndAccountSupport.pollStartupProgressMarkers(-100);
        }
    }

    final static EmailAvailabilityQuery createEmailAvailabilityQuery(String param0, int param1) {
        RuntimeException var2 = null;
        EmailAvailabilityQuery stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -6728) {
            StartupAssetAndAccountSupport.resetArchiveConnectionCounters((byte) 115);
          }
          stackIn_3_0 = new EmailAvailabilityQuery(param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("a.E(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void pollStartupProgressMarkers(int param0) {
        if (!DisplayMode.field_g) {
          if (TextFieldValidator.field_f == null) {
            TextFieldValidator.field_f = SkeletalAnimationRig.queueProgressMarkerRequest(param0 ^ -108, 4);
          }
          if (TextFieldValidator.field_f.field_o) {
            StrongCacheEntry.field_B = StrongCacheEntry.field_B & ~TextFieldValidator.field_f.field_s;
            NetworkGameClient.field_o = NetworkGameClient.field_o | TextFieldValidator.field_f.field_s;
            TextFieldValidator.field_f = null;
            DisplayMode.field_g = true;
          }
        }
        if (DisplayMode.field_g) {
          GuestPlayConfirmationForm.settleStartupDialogs((byte) -124);
        }
        if (param0 == 0) {
          return;
        }
        StartupAssetAndAccountSupport.clearStartupAssetStatics(false);
    }

    final static IndexedSprite loadFirstIndexedSpriteById(ResourceArchive param0, int param1, int param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 83 % ((param3 + 25) / 50);
          if (RankingAndClientResources.decodeSpriteSheetFromArchive(param2, param1, param0, (byte) 119)) {
            return FullscreenStatusDialog.buildFirstDecodedIndexedSprite(85);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("a.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStartupAssetStatics(boolean param0) {
        if (param0) {
          String var2 = (String) null;
          StartupAssetAndAccountSupport.createEmailAvailabilityQuery((String) null, -30);
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_a = "<col=FFFFFF>Spread fire:</col> carefully tuned to send blasts into every corner of the tunnel, this weapon will hit everything. If you need precision, you'll get it at close range.";
    }
}
