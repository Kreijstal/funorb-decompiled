/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchStatisticsRequest extends IntrusiveNode {
    private int field_n;
    private int field_o;
    static String field_p;
    static int field_m;

    final static void handleMatchStatisticsResponse(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        MatchStatisticsRequest var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String[][] var6 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        CipherPacketBuffer var13 = null;
        int var14 = 0;
        CipherPacketBuffer var15 = null;
        int[][] var19 = null;
        int var6_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var12 = Confined.field_J ? 1 : 0;
        try {
          var13 = QuickChatParameterType.field_c;
          var15 = var13;
          var2 = var15.readUnsignedByte(32);
          var3 = (MatchStatisticsRequest) (ClusterMine.field_bb.beginForward(77));
          while (var3 != null) {
            if (var2 != var3.field_o) {
              var3 = (MatchStatisticsRequest) (ClusterMine.field_bb.nextForward(param0 ^ 2123));
              continue;
            }
            break;
          }
          if (var3 == null) {
            ProjectedBeam.closeAccountConnection(122);
            return;
          }
          var4 = var15.readUnsignedByte(32);
          if (param0 != var4) {
            var5 = var3.field_n;
            LoginCredentials.field_f[0] = ConfirmedEmailAvailabilityValidator.field_m;
            for (var6_int = 1; var6_int < var4; var6_int++) {
              LoginCredentials.field_f[var6_int] = var13.readString(true);
            }
            ContactEntry.ensureRankingWorkspace(var5, var4, (byte) -63);
            for (var6_intLifetime1 = 0; var6_intLifetime1 < var4; var6_intLifetime1++) {
              GameMenuOption.decodePackedMatchStatistics(var15, (byte) -45);
              if (0 == var6_intLifetime1) {
                PowerUpPickup.appendRankingSample(WidgetStyleProperties.field_R, AccountNameAvailabilityValidator.field_h, var6_intLifetime1, PlayerShip.field_gb, (byte) -127, CanvasAndOverlaySupport.field_d);
              } else {
                PowerUpPickup.appendRankingSample(WidgetStyleProperties.field_R, AccountNameAvailabilityValidator.field_h, var6_intLifetime1, PlayerShip.field_gb, (byte) 74, CanvasAndOverlaySupport.field_d);
              }
            }
            ArchiveLoadStep.sortMatchStatisticRows(var5, (byte) 117);
            var6 = new String[2][var5];
            var19 = new int[2][4 * var5];
            var8 = RankingAndClientResources.field_c;
            var9 = 0;
            var10 = 0;
            while (var9 < var8) {
              var11 = ContentTransitionDialog.field_rb[var9];
              var6[0][var10] = LoginCredentials.field_f[var11];
              var19[0][4 * var10] = AchievementUnlockEvent.field_n[var11];
              var19[0][4 * var10 + 1] = SingleChildWidgetContainer.field_I[var11];
              var19[0][4 * var10 + 2] = LoginCredentials.field_b[var11];
              var19[0][4 * var10 + 3] = IncomingChatMessage.field_m[var11];
              if (AccountAndLogoSupport.matchesLocalDisplayName(LoginCredentials.field_f[var11], -110) &&
                LoginCredentials.field_b[var11] + SingleChildWidgetContainer.field_I[var11] + IncomingChatMessage.field_m[var11] == 0) {
                var6[0][var10] = null;
                var10--;
              }
              var9++;
              var10++;
            }
            var9Lifetime1 = 0;
            var14 = 0;
            var10Lifetime1 = var14;
            while (var9Lifetime1 < var8) {
              var11Lifetime1 = ContentTransitionDialog.field_rb[var5 + var9Lifetime1];
              var6[1][var14] = LoginCredentials.field_f[var11Lifetime1];
              var19[1][4 * var14] = AchievementUnlockEvent.field_n[var11Lifetime1];
              var19[1][var14 * 4 + 1] = SingleChildWidgetContainer.field_I[var11Lifetime1];
              var19[1][2 + 4 * var14] = LoginCredentials.field_b[var11Lifetime1];
              var19[1][4 * var14 + 3] = IncomingChatMessage.field_m[var11Lifetime1];
              if (AccountAndLogoSupport.matchesLocalDisplayName(LoginCredentials.field_f[var11Lifetime1], param0 ^ 44) &&
                LoginCredentials.field_b[var11Lifetime1] + SingleChildWidgetContainer.field_I[var11Lifetime1] + IncomingChatMessage.field_m[var11Lifetime1] == 0) {
                var6[1][var14] = null;
                var14--;
              }
              var14++;
              var9Lifetime1++;
            }
            var3.unlink(true);
            return;
          }
          var3.unlink(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "cc.F(" + param0 + ')');
        }
    }

    final static ResourceArchive openCachedArchiveById(int param0, int param1) {
        if (param1 != -14245) {
          field_p = (String) null;
        }
        return ArchiveIndex.createCachedResourceArchive(param0, false, (byte) -106, true, 1, false);
    }

    final static boolean isOverlayMenuSuppressed(byte param0) {
        if (param0 <= 79) {
          MatchStatisticsRequest.clearMatchStatisticsStatics(true);
        }
        return null == DialogFrameAndHudResources.field_d ? CanvasRasterBufferFactory.field_e : true;
    }

    final static int pollAccountDialogAction(boolean param0, byte param1, int param2, int param3) {
        if (param1 >= -109) {
          field_p = (String) null;
        }
        return IncomingChatMessage.pollAccountUiAction(1);
    }

    public static void clearMatchStatisticsStatics(boolean param0) {
        if (!param0) {
          MatchStatisticsRequest.openCachedArchiveById(-115, 67);
        }
        field_p = null;
    }

    final static int parseDecimalInt(boolean param0, CharSequence param1) {
        RuntimeException var2 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            field_p = (String) null;
          }
          stackIn_3_0 = CheckboxRenderer.parseIntInRadix(true, 10, (byte) 16, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("cc.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    private MatchStatisticsRequest() throws Throwable {
        throw new Error();
    }

    static {
        field_p = "Swap up/down: ";
    }
}
