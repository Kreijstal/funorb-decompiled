/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuAndAccountSupport {
    static Sprite[] field_f;
    static String field_a;
    static boolean[] field_c;
    static boolean field_b;
    static TorChallenge field_e;
    static int field_d;

    final static void applyEmailAvailabilityReply(boolean param0, byte param1) {
        if (param1 != 86) {
          return;
        }
        HighscoreSubmission.field_k.completeAvailabilityCheck((byte) 80, param0);
    }

    final static AccountServiceResult createAccountSuccessResult(int param0, boolean param1) {
        if (param0 > -111) {
          field_e = (TorChallenge) null;
        }
        AccountServiceResult var2 = new AccountServiceResult(true);
        var2.field_c = param1 ? true : false;
        return var2;
    }

    final static void selectGameMenu(int param0, byte param1, boolean param2) {
        PcmOutputWorker.activeScreenId = param0;
        if (param1 >= -101) {
          MenuAndAccountSupport.selectGameMenu(19, (byte) -122, true);
        }
        AmbientSoundController.field_e = 0;
        if (!(PcmOutputWorker.activeScreenId < 0)) {
          GameApplet.screens[PcmOutputWorker.activeScreenId].updateMenuSelectionFromInput(3, param2);
        }
    }

    final static int drawPlayerEnergyMeter(boolean param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int stackIn_28_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var9Lifetime1;
        int var20Lifetime1;
        var21 = TorChallenge.field_F ? 1 : 0;
        try {
          var8_int = 160;
          var9 = 0;
          var10 = 30;
          var11 = 240;
          var12 = 21;
          var13 = 21;
          var14 = var13 / var12;
          var15 = 1;
          RasterStateAndInterfaceResources.field_f[param2][1].drawTransparentWithOpacity(param4, param3, 160);
          SoftwareRasterizer.saveClip(ArchiveRequest.field_w);
          var18 = RasterStateAndInterfaceResources.field_f[param2][1].fullWidth;
          if (param5 != 25) {
            field_e = (TorChallenge) null;
          }
          var19 = RasterStateAndInterfaceResources.field_f[param2][1].fullHeight;
          if (!param0) {
            if (ResourceArchive.field_b > 0) {
              var17 = var18 / 4;
              var17 = var17 * (25 + ResourceArchive.field_b / 25 * 25 - ResourceArchive.field_b) / 25;
              var18 = (param1 - ResourceArchive.field_b / 25 - 1) * var18 / 4 + var17;
              SoftwareRasterizer.setClip(param4, param3, param4 + var18, param3 + var19);
              IterableNodeHashTable.field_h.drawTransparentWithOpacity(param4, param3, var8_int);
              SoftwareRasterizer.restoreClip(ArchiveRequest.field_w);
            } else {
              if (0 < TowerAndBossState.field_d) {
                var17 = var18 / 4;
                var17 = TowerAndBossState.field_d * var17 / 200;
                var18 = var17 + param1 * var18 / 4;
                SoftwareRasterizer.setClip(param4, param3, var18 + param4, var19 + param3);
                IterableNodeHashTable.field_h.drawTransparentWithOpacity(param4, param3, var8_int);
                SoftwareRasterizer.restoreClip(ArchiveRequest.field_w);
              } else {
                var18 = var18 * param1 / 4;
                SoftwareRasterizer.setClip(param4, param3, param4 + var18, param3 + var19);
                IterableNodeHashTable.field_h.drawTransparentWithOpacity(param4, param3, var8_int);
                SoftwareRasterizer.restoreClip(ArchiveRequest.field_w);
              }
            }
          } else {
            param6++;
            var9Lifetime1 = -var13 + param6 % (var13 * 2);
            if (var9Lifetime1 < 0) {
              var9Lifetime1 = -var9Lifetime1;
              var15 = -1;
            }
            var16 = var9Lifetime1 / var14;
            LoginAndClientSupport.field_a.bindAsRenderTarget();
            if (var15 < 0) {
              var16 = var12 - var16;
              var8_int = var10;
              for (var20 = 1; var16 >= var20; var20++) {
                var8_int = var8_int + (var12 - var20);
              }
            } else {
              if (0 <= var15) {
                var8_int = var11;
                for (var20 = 1; var20 <= var16; var20++) {
                  var8_int = var8_int - var20;
                }
              }
            }
            SoftwareRasterizer.clearRaster();
            SoftwareRasterizer.setClip(0, 0, var18, var19);
            IterableNodeHashTable.field_h.drawTransparent(0, 0);
            SoftwareRasterizer.blurRectangle(2, 2, 0, 0, var18, var19);
            SoftwareRasterizer.restoreClip(ArchiveRequest.field_w);
            SectorCacheStore.field_f.bindAsTarget(-123);
            if (param1 == 4) {
              var19 += 2;
              param3--;
              var18 += 2;
              param4--;
            }
            var20Lifetime1 = param7;
            if (125 > var20Lifetime1) {
              var18 = 2 * (var18 * var20Lifetime1) / 250;
            }
            SoftwareRasterizer.setClip(param4, param3, var18 + param4, var19 + param3);
            LoginAndClientSupport.field_a.drawTransparentWithOpacity(param4, param3, var8_int);
            SoftwareRasterizer.restoreClip(ArchiveRequest.field_w);
          }
          stackIn_28_0 = param6;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var8), "be.E(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        if (param0 != 3366) {
          return;
        }
        field_f = null;
        field_c = null;
        field_a = null;
    }

    final static AccountInputValue getLoginIdentifierState(boolean param0) {
        if (!param0) {
          return (AccountInputValue) null;
        }
        String var1 = ModalDialogHost.getLoginIdentifier(-118);
        if (var1 != null &&
          0 <= var1.indexOf('@')) {
          var1 = "";
        }
        return new AccountInputValue(ModalDialogHost.getLoginIdentifier(16), ProxySocketConnector.isLoginIdentifierValidationPending(125));
    }

    final static AchievementStateRequest requestAchievementState(int param0, int param1) {
        AchievementStateRequest var2 = new AchievementStateRequest();
        if (param1 != 31315) {
          field_e = (TorChallenge) null;
        }
        HighscoreSubmission.field_q.addLast(var2, -77);
        TowerWallArtwork.writeLoadAchievementStateRequest(9245, param0);
        return var2;
    }

    static {
        field_a = "Continue";
        field_c = new boolean[]{true, true, false, true, false, false, false, false, false, false};
        field_d = 0;
    }
}
