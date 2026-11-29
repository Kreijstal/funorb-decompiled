/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientMusicAndChatSupport {
    static volatile int field_d;
    static String field_a;
    static IndexedSprite[] field_c;
    static LoginPanel field_b;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        if (param0 > -23) {
          field_b = (LoginPanel) null;
        }
    }

    final static void drawShadedTerrainBackdropTile(int param0, int param1, int param2, int param3) {
        SoftwareRasterizer.saveClip(TriangleMesh.field_R);
        int var4 = 16 * param3 - 4;
        int var5 = 16 * param1 - 4;
        SoftwareRasterizer.setClip(var4, var5, var4 + 16, var5 + 16);
        TerrainBackdropSprites.field_a[param2].drawWithIntensity(param0, -4, 128);
        SoftwareRasterizer.restoreClip(TriangleMesh.field_R);
    }

    final static void appendRankingRow(int param0, int param1, int param2, int param3, int param4, int param5) {
        if (param4 > -86) {
          ClientMusicAndChatSupport.appendRankingRow(80, -23, -25, 98, -100, -103);
        }
        BoundedRandomAccessFile.field_e[DiskArchiveRequest.field_D] = param1;
        PasswordTextPainter.field_y[DiskArchiveRequest.field_D] = DiskArchiveRequest.field_D;
        RankingScoreColumn.field_b[DiskArchiveRequest.field_D] = param2;
        if (AppletSettingsSupport.field_a > param2) {
          AccountCreationStage.field_f = param2;
        }
        if (!(ArchiveConnectionState.field_u >= param2)) {
          FadingTooltip.field_L = param2;
        }
        RankingRatioNumeratorColumn.field_b[DiskArchiveRequest.field_D] = param0;
        RankingRequest.field_q[DiskArchiveRequest.field_D] = param3;
        PendingControlRequest.field_i[DiskArchiveRequest.field_D] = param5;
        int var6 = param5 + param0 + param3;
        int var7 = var6 != 0 ? param0 * 1000 / var6 : 0;
        LoginCredentialType.field_a[DiskArchiveRequest.field_D] = var7;
        DiskArchiveRequest.field_D = DiskArchiveRequest.field_D + 1;
        if (!(FadingTooltip.field_L >= var7)) {
          FadingTooltip.field_L = var7;
        }
        if (!(var7 >= AccountCreationStage.field_f)) {
          AccountCreationStage.field_f = var7;
        }
    }

    final static void appendUniqueChatMessage(ChatMessage param0, int param1) {
        int var2_int = 0;
        ChatMessage var3 = null;
        int var4 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = fleas.field_A ? 1 : 0;
        try {
          if (null == param0.field_l) {
            return;
          }
          if (param0.field_b != param1 ||
            0 != param0.field_e) {
            for (var2_int = 0; var2_int < LevelProgressRequests.field_a; var2_int++) {
              var3 = BeveledMenuButton.field_H[var2_int];
              if (2 == var3.field_j &&
                var3.field_b == param0.field_b &&
                param0.field_e == var3.field_e) {
                return;
              }
            }
          }
          if (null == param0.field_c) {
          }
          UsernameLoginCredentials.appendBoundedChatHistory(param0, (byte) -101);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("lg.C(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void setMusicVolume(int param0, int param1) {
        CrossfadingMidiPcmStream.field_D = param1;
        if (DebouncedFieldValidator.field_h != null) {
          DebouncedFieldValidator.field_h.setMusicMasterVolume(-114, param1);
        }
        if (null != ClientShutdownSupport.field_b) {
          ClientShutdownSupport.field_b.setVolume(param1, (byte) 63);
        }
        if (param0 >= -82) {
          ClientMusicAndChatSupport.clearStaticReferences(-113);
        }
    }

    static {
        field_d = 0;
        field_a = "<%0>Recessed Wall:<%1> doesn't affect the fleas, but means you can't place tiles in its square.";
    }
}
