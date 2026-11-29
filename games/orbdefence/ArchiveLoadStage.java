/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadStage {
    String field_d;
    String field_c;
    static KeyboardListener field_b;
    int field_a;
    String field_f;
    ResourceArchive field_g;
    static RgbSprite field_e;

    final static void handleRankingResponse(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        PendingRankingRequest var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String[][] var6 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        BitPacketBuffer var13 = null;
        int var14 = 0;
        BitPacketBuffer var15 = null;
        int[][] var19 = null;
        int var6_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var12 = OrbDefence.field_D ? 1 : 0;
        try {
          if (param0 <= 73) {
            return;
          }
          var13 = NetworkArchiveRequest.field_t;
          var15 = var13;
          var2 = var15.readUnsignedByte((byte) 90);
          var3 = (PendingRankingRequest) (ProxySocketConnector.field_h.beginForward((byte) -66));
          while (var3 != null) {
            if (var3.field_f != var2) {
              var3 = (PendingRankingRequest) (ProxySocketConnector.field_h.nextForward(853));
              continue;
            }
            break;
          }
          if (var3 == null) {
            GameSocketAndNoticeTextSupport.closeGameSocket(122);
            return;
          }
          var4 = var15.readUnsignedByte((byte) 90);
          if (var4 != 0) {
            var5 = var3.field_i;
            LoginDialogSupport.field_c[0] = WeightedLruCache.field_h;
            for (var6_int = 1; var4 > var6_int; var6_int++) {
              LoginDialogSupport.field_c[var6_int] = var13.readString(2);
            }
            GameConnectionPhase.ensureRankingRowCapacity(var4, 12105912, var5);
            for (var6_intLifetime1 = 0; var6_intLifetime1 < var4; var6_intLifetime1++) {
              AsyncUrlDownload.readPackedScoreRow((byte) -85, var15);
              if (var6_intLifetime1 != 0) {
                SocketArchiveNetworkClient.appendRankingRow(var6_intLifetime1, TextHotspotBounds.field_l, 9664, LabeledWidgetContainer.field_E, SavedAchievementState.field_b, ClientInputAndNoticeResources.field_f);
              } else {
                SocketArchiveNetworkClient.appendRankingRow(var6_intLifetime1, TextHotspotBounds.field_l, 9664, LabeledWidgetContainer.field_E, SavedAchievementState.field_b, ClientInputAndNoticeResources.field_f);
              }
            }
            GameReadinessSupport.sortAndLimitRankingRows(var5, true);
            var6 = new String[2][var5];
            var19 = new int[2][var5 * 4];
            var8 = MusicPatchEnvelope.field_d;
            var9 = 0;
            var10 = 0;
            while (var9 < var8) {
              var11 = AccountNameAvailabilityValidator.field_o[var9];
              var6[0][var10] = LoginDialogSupport.field_c[var11];
              var19[0][4 * var10] = GameConnectionPhase.field_d[var11];
              var19[0][1 + 4 * var10] = DiskCacheWorker.field_g[var11];
              var19[0][var10 * 4 + 2] = GameSocketAndNoticeTextSupport.field_f[var11];
              var19[0][var10 * 4 + 3] = RasterColorAndConnectionSupport.field_b[var11];
              if (DirectByteStorage.matchesLocalDisplayName((byte) -125, LoginDialogSupport.field_c[var11]) &&
                RasterColorAndConnectionSupport.field_b[var11] + (GameSocketAndNoticeTextSupport.field_f[var11] + DiskCacheWorker.field_g[var11]) == 0) {
                var6[0][var10] = null;
                var10--;
              }
              var10++;
              var9++;
            }
            var9Lifetime1 = 0;
            var14 = 0;
            var10Lifetime1 = var14;
            while (var9Lifetime1 < var8) {
              var11Lifetime1 = AccountNameAvailabilityValidator.field_o[var9Lifetime1 + var5];
              var6[1][var14] = LoginDialogSupport.field_c[var11Lifetime1];
              var19[1][var14 * 4] = GameConnectionPhase.field_d[var11Lifetime1];
              var19[1][1 + 4 * var14] = DiskCacheWorker.field_g[var11Lifetime1];
              var19[1][var14 * 4 + 2] = GameSocketAndNoticeTextSupport.field_f[var11Lifetime1];
              var19[1][var14 * 4 + 3] = RasterColorAndConnectionSupport.field_b[var11Lifetime1];
              if (DirectByteStorage.matchesLocalDisplayName((byte) 124, LoginDialogSupport.field_c[var11Lifetime1]) &&
                RasterColorAndConnectionSupport.field_b[var11Lifetime1] + (DiskCacheWorker.field_g[var11Lifetime1] + GameSocketAndNoticeTextSupport.field_f[var11Lifetime1]) == 0) {
                var6[1][var14] = null;
                var14--;
              }
              var9Lifetime1++;
              var14++;
            }
            var3.unlink(57);
            return;
          }
          var3.unlink(57);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "ad.C(" + param0 + ')');
        }
    }

    final static boolean isSavedAchievementStateReady(byte param0) {
        boolean stackIn_7_0 = false;
        if (param0 != -72) {
          return true;
        }
        stackIn_7_0 = (StandardContentDialog.field_cb) || (GuestPlayState.isGuestPlay((byte) -96));
        return stackIn_7_0;
    }

    final static void clearSessionAndReloadApplet(int param0, java.applet.Applet param1) {
        if (param0 != 0) {
          return;
        }
        try {
          AppletSessionCookieSupport.writeAppletSessionCookie(param1, "", false);
          AccountModalState.reloadAppletPage(12979, param1);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ad.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_e = null;
        if (!param0) {
          field_e = (RgbSprite) null;
        }
        field_b = null;
    }

    private ArchiveLoadStage() throws Throwable {
        throw new Error();
    }

    static {
        field_b = new KeyboardListener();
    }
}
