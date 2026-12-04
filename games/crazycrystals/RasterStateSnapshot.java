/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterStateSnapshot extends IntrusiveNode {
    int field_f;
    int[] field_k;
    int field_m;
    int field_l;
    static FieldValidationState field_p;
    int field_g;
    int field_j;
    int field_o;
    static String field_n;
    static PcmSample field_h;
    static int field_i;

    final void captureRasterState(int param0, int[] param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_o = param4;
          this.field_f = param6;
          this.field_g = param0;
          this.field_l = param7;
          this.field_j = param5;
          this.field_k = param1;
          this.field_m = param2;
          if (param3 != -26690) {
            RasterStateSnapshot.clearDeclaredStaticReferences(-95);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pe.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final static void readRankingResponse(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        RankingTableRequest var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String[][] var6 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        CipherPacketBuffer var14 = null;
        int[][] var18 = null;
        int var6_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var12 = CrazyCrystals.field_B;
        try {
          var14 = ConfirmedEmailAvailabilityValidator.field_n;
          var2 = var14.readUnsignedByte(255);
          var3 = (RankingTableRequest) (ArchiveLoadingProgress.field_g.beginForward(32073));
          while (var3 != null) {
            if (var3.field_f != var2) {
              var3 = (RankingTableRequest) (ArchiveLoadingProgress.field_g.nextForward(false));
              continue;
            }
            break;
          }
          if (var3 == null) {
            GameLoginHandshake.closeGameSocket(4);
            return;
          }
          var4 = var14.readUnsignedByte(255);
          if (param0 != -1) {
            return;
          }
          if (var4 != 0) {
            AlphaWidgetContainer.field_A[0] = SessionMenuAndScoreState.field_g;
            var5 = var3.field_j;
            for (var6_int = 1; var6_int < var4; var6_int++) {
              AlphaWidgetContainer.field_A[var6_int] = var14.readString(param0 + 128);
            }
            LabeledWidgetContainer.allocateRankingWorkspace(var4, var5, false);
            for (var6_intLifetime1 = 0; var6_intLifetime1 < var4; var6_intLifetime1++) {
              TextLayout.readPackedScoreRow(-31416, var14);
              if (var6_intLifetime1 != 0) {
                AchievementSubmission.appendRankingEntry(SpriteGeometry.field_q, PasswordValidator.field_q, DialogMessagePane.field_I, var6_intLifetime1, true, CheckboxWidget.field_D);
              } else {
                AchievementSubmission.appendRankingEntry(SpriteGeometry.field_q, PasswordValidator.field_q, DialogMessagePane.field_I, var6_intLifetime1, true, CheckboxWidget.field_D);
              }
            }
            FriendlyFirePenalty.sortAndLimitRankingRows(var5, 240);
            var6 = new String[2][var5];
            var18 = new int[2][var5 * 4];
            var8 = SecondaryNodeDeque.field_c;
            var9 = 0;
            var10 = 0;
            while (var9 < var8) {
              var11 = ClientErrorReporter.field_d[var9];
              var6[0][var10] = AlphaWidgetContainer.field_A[var11];
              var18[0][var10 * 4] = TextMenuButton.field_l[var11];
              var18[0][1 + var10 * 4] = MusicPatch.field_l[var11];
              var18[0][2 + var10 * 4] = BufferedSocket.field_i[var11];
              var18[0][3 + var10 * 4] = StickyBall.field_u[var11];
              if (AsyncUrlDownload.matchesLocalDisplayName((byte) 82, AlphaWidgetContainer.field_A[var11]) &&
                0 == BufferedSocket.field_i[var11] + MusicPatch.field_l[var11] + StickyBall.field_u[var11]) {
                var6[0][var10] = null;
                var10--;
              }
              var10++;
              var9++;
            }
            var9Lifetime1 = 0;
            var13 = 0;
            var10Lifetime1 = var13;
            while (var8 > var9Lifetime1) {
              var11Lifetime1 = ClientErrorReporter.field_d[var9Lifetime1 + var5];
              var6[1][var13] = AlphaWidgetContainer.field_A[var11Lifetime1];
              var18[1][4 * var13] = TextMenuButton.field_l[var11Lifetime1];
              var18[1][var13 * 4 + 1] = MusicPatch.field_l[var11Lifetime1];
              var18[1][var13 * 4 + 2] = BufferedSocket.field_i[var11Lifetime1];
              var18[1][4 * var13 + 3] = StickyBall.field_u[var11Lifetime1];
              if (AsyncUrlDownload.matchesLocalDisplayName((byte) 82, AlphaWidgetContainer.field_A[var11Lifetime1]) &&
                BufferedSocket.field_i[var11Lifetime1] + (MusicPatch.field_l[var11Lifetime1] + StickyBall.field_u[var11Lifetime1]) == 0) {
                var6[1][var13] = null;
                var13--;
              }
              var13++;
              var9Lifetime1++;
            }
            var3.unlink(false);
            return;
          }
          var3.unlink(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "pe.A(" + param0 + ')');
        }
    }

    RasterStateSnapshot() {
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_n = null;
        if (param0 != 1) {
          field_h = (PcmSample) null;
        }
        field_h = null;
        field_p = null;
    }

    static {
        field_n = " (taster)";
        field_i = -1;
        field_p = new FieldValidationState();
    }
}
