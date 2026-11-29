/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameReadinessSupport {
    static int field_b;
    static int field_c;
    static char[] field_a;

    final static boolean isGameViewReady(byte param0) {
        if (param0 > -115) {
          return false;
        }
        if (TextFieldValidator.field_k < 10) {
          return false;
        }
        if (RasterStateSnapshot.field_n >= 13) {
          return true;
        }
        return false;
    }

    final static void configureNoticeFrameStyle(int param0, int param1, NineSliceFrame param2, NineSliceFrame param3, int param4, int param5) {
        try {
          HighscoreTable.field_g = param3;
          DualLinkDequeIterator.field_b = param1;
          PendingValueRequest.field_f = param4;
          FullscreenStatusDialog.field_N = param0;
          StrongCacheEntry.field_v = param2;
          if (param5 > -36) {
            GameReadinessSupport.clearStaticReferences((byte) 54);
          }
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "fe.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static String getCurrentAccountIdentifier(byte param0) {
        String var1 = "";
        int var2 = 31 % ((-45 - param0) / 46);
        if (AccountCreationResultPanel.field_ib != null) {
          var1 = AccountCreationResultPanel.field_ib.getAccountIdentifier((byte) 85);
        }
        if (var1.length() == 0) {
          var1 = AlphaWidgetContainer.getCurrentDisplayName(-112);
        }
        if (var1.length() == 0) {
          var1 = DialogMessagePane.field_F;
        }
        return var1;
    }

    final static void initializeMenuInteractionState(boolean param0) {
        TextHotspotBounds.field_f = new MenuOrbAnimation();
        if (!param0) {
          GameReadinessSupport.initializeMenuInteractionState(false);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        int var1 = -55 % ((88 - param0) / 35);
    }

    final static void sortAndLimitRankingRows(int param0, boolean param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = OrbDefence.field_D ? 1 : 0;
        try {
          TextLayout.sortRankingRowRange(param0, ClientResourceSupport.field_e, param1, TimedIncomingPacket.field_j, MusicPatchEnvelope.field_d, 0, -128);
          for (var2_int = 0; MusicPatchEnvelope.field_d > var2_int; var2_int++) {
            AccountNameAvailabilityValidator.field_o[var2_int + param0] = var2_int;
          }
          TextLayout.sortRankingRowRange(param0 + param0, KeyboardListener.field_a, false, ArchiveProvider.field_d, param0 + MusicPatchEnvelope.field_d, param0, -116);
          if (MusicPatchEnvelope.field_d <= param0) {
            return;
          }
          MusicPatchEnvelope.field_d = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var2), "fe.E(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_b = -1;
        field_a = new char[]{(char)8364, (char)0, (char)8218, (char)402, (char)8222, (char)8230, (char)8224, (char)8225, (char)710, (char)8240, (char)352, (char)8249, (char)338, (char)0, (char)381, (char)0, (char)0, (char)8216, (char)8217, (char)8220, (char)8221, (char)8226, (char)8211, (char)8212, (char)732, (char)8482, (char)353, (char)8250, (char)339, (char)0, (char)382, (char)376};
    }
}
