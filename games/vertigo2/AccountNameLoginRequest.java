/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

class AccountNameLoginRequest extends LoginCredentialRequest {
    private long field_g;
    static String field_i;
    static String field_f;
    private String field_d;
    static int field_h;
    static int field_e;

    final static boolean hasFriendWithName(String param0, byte param1) {
        RuntimeException var2 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= -43) {
            stackIn_6_0 = (null != ThreeSliceButtonStyle.findFriendByName(param0, 0));
            return stackIn_6_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("c.C(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final void writeCredentials(PacketBuffer param0, int param1) {
        try {
          param0.writeLong((byte) -126, this.field_g);
          if (param1 != 47) {
            PacketBuffer var4 = (PacketBuffer) null;
            this.writeCredentials((PacketBuffer) null, 82);
          }
          param0.writeBase38Name(param1 ^ 47, this.field_d);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "c.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static boolean pollGamePacketBytes(int param0, byte param1) {
        try {
          int var2_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          if (SoundCache.field_f.position >= param0) {
            return true;
          }
          if (WeightedObjectCache.field_k == null) {
            return false;
          }
          try {
            var2_int = WeightedObjectCache.field_k.availableBytes(15166);
            if (var2_int > 0) {
              if (param0 - SoundCache.field_f.position < var2_int) {
                var2_int = -SoundCache.field_f.position + param0;
              }
              WeightedObjectCache.field_k.readFully(SoundCache.field_f.payload, false, var2_int, SoundCache.field_f.position);
              LobbyAndLoginResources.field_b = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(89);
              SoundCache.field_f.position = SoundCache.field_f.position + var2_int;
              if (param0 > SoundCache.field_f.position) {
                return false;
              }
              SoundCache.field_f.position = 0;
              return true;
            }
            if (var2_int < 0) {
              TileTextureFilter.closeGameServiceSocket((byte) 94);
            } else {
              if (DraggableWidgetContainer.getElapsedConnectionMillis(false) > 30000L) {
                TileTextureFilter.closeGameServiceSocket((byte) 94);
              }
            }
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            TileTextureFilter.closeGameServiceSocket((byte) 114);
          }
          if (param1 != -104) {
            AccountNameLoginRequest.updateStartupLogoPieceTransform(-128, -125);
          }
          return false;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    LoginMethodPreference getLoginRequestType(byte param0) {
        if (param0 != -83) {
          return (LoginMethodPreference) null;
        }
        return MatchingFieldValidator.field_n;
    }

    final static void updateStartupLogoPieceTransform(int param0, int param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = Vertigo2.field_L ? 1 : 0;
        var2 = 0;
        var3 = BumpLightingTextureFilter.field_F;
        if (var3 >= 5) {
          if (var3 < 105) {
            var2 = (16384 * var3 - 40960) / 220;
          } else {
            if (var3 < 120) {
              var3 = 120 - var3;
              var2 = -(var3 * (var3 * 8192) / 3300) + 8192;
            }
          }
        } else {
          var2 = var3 * var3 * 8192 / 1100;
        }
        if (param1 != -3797) {
          AccountNameLoginRequest.updateStartupLogoPieceTransform(-62, -13);
        }
        var4 = 1;
        var5 = 0;
        if (param0 == 1) {
          var5 = 1;
        }
        if (param0 == 3) {
          var4 = -1;
        }
        if (param0 == 4) {
          var5 = 1;
          var4 = 1;
        }
        if (param0 == 5) {
          var5 = 1;
          var4 = -1;
        }
        if (param0 == 6) {
          var4 = 1;
          var5 = -1;
        }
        if (param0 == 7 ||
          param0 == 8) {
          var5 = -1;
          var4 = -1;
        }
        if (param0 == 11) {
          var4 = -1;
        }
        if (param0 == 12) {
          var5 = -1;
          var4 = -1;
        }
        if (param0 == 13) {
          var5 = -1;
          var4 = 1;
        }
        if (param0 == 14) {
          var4 = -1;
          var5 = 1;
        }
        if (param0 == 15) {
          var4 = 1;
          var5 = 1;
        }
        BirthDateValidationStatus.field_g = QuickChatAndRotationSupport.buildFixedPointRotationMatrix(var5 * var2, var4 * var2, false);
    }

    public static void clearSharedClientText(int param0) {
        field_i = null;
        field_f = null;
        if (param0 < 113) {
          AccountNameLoginRequest.updateStartupLogoPieceTransform(-58, -80);
        }
    }

    final static void configureInterfaceThemeFromFrameSprites(int param0, int param1, int param2, int param3, Sprite[] param4, int param5, BitmapFont param6, int param7, int param8, int param9, Sprite[] param10, int param11, int param12, Sprite[] param13, BitmapFont param14, int param15, int param16, int param17, int param18, int param19) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var20 = null;
        try {
          if (param16 != 20412) {
            return;
          }
          LobbyThemeAndLeaderboardSupport.configureInterfaceTheme(param6, param3, param9, param18, param1, param7, param12, new NineSliceFrame(param4), new NineSliceFrame(param13), param0, (byte) 24, param19, new NineSliceFrame(param10), param11, param17, param14, param8, param2, param15, param5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var20 = decompiledCaughtException;
          stackIn_6_0 = var20;
          stackIn_6_1 = new StringBuilder().append("c.F(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param11).append(',').append(param12).append(',');
          if (param13 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param14 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param15).append(',').append(param16).append(',').append(param17).append(',').append(param18).append(',').append(param19).append(')').toString());
        }
    }

    AccountNameLoginRequest(long param0, String param1) {
        try {
          this.field_d = param1;
          this.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "c.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void readMatchResultBreakdownReply(int param0) {
        String[][] dupTemp$0 = null;
        int[][] dupTemp$1 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        MatchResultsRequest var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String[][] var6 = null;
        int[][] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        BitPacketBuffer var13 = null;
        int var14 = 0;
        BitPacketBuffer var15 = null;
        int var6_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var12 = Vertigo2.field_L ? 1 : 0;
        try {
          var13 = SoundCache.field_f;
          var15 = var13;
          var2 = var15.readUnsignedByte(-11);
          if (param0 != 4) {
            return;
          }
          var3 = (MatchResultsRequest) (LoginPanel.field_M.beginBackward((byte) 100));
          while (var3 != null) {
            if (var3.field_w != var2) {
              var3 = (MatchResultsRequest) (LoginPanel.field_M.nextBackward(94));
              continue;
            }
            break;
          }
          if (var3 == null) {
            TileTextureFilter.closeGameServiceSocket((byte) -59);
            return;
          }
          var4 = var15.readUnsignedByte(-11);
          if (var4 != 0) {
            var5 = var3.field_n;
            Vertigo2.field_I[0] = ValidationStatusWidget.field_V;
            for (var6_int = 1; var4 > var6_int; var6_int++) {
              Vertigo2.field_I[var6_int] = var13.readString(128);
            }
            HighscoreSummaryRow.ensureRankingWorkspace(var5, var4, -26418);
            for (var6_intLifetime1 = 0; var6_intLifetime1 < var4; var6_intLifetime1++) {
              RoomPlayerListAndSpriteSupport.decodePlayerResultStatistics(var15, 11591);
              if (0 == var6_intLifetime1) {
                var3.field_s = ValidatedTextField.field_U;
                var3.field_y = EditableTextField.field_P;
                var3.field_u = DateInputWidget.field_E;
                var3.field_p = DisplacementTextureFilter.field_z;
                PlayerState.appendPlayerMatchStats(EditableTextField.field_P, DateInputWidget.field_E, true, var6_intLifetime1, ValidatedTextField.field_U, DisplacementTextureFilter.field_z);
              } else {
                PlayerState.appendPlayerMatchStats(EditableTextField.field_P, DateInputWidget.field_E, true, var6_intLifetime1, ValidatedTextField.field_U, DisplacementTextureFilter.field_z);
              }
            }
            JaggrabClient.sortMatchResultBreakdowns(var5, 2);
            dupTemp$0 = new String[2][var5];
            var3.field_t = dupTemp$0;
            var6 = dupTemp$0;
            dupTemp$1 = new int[2][4 * var5];
            var3.field_q = dupTemp$1;
            var7 = dupTemp$1;
            var8 = BlastEffectRenderer.field_i;
            var9 = 0;
            var10 = 0;
            while (var8 > var9) {
              var11 = DropTargetWidgetContainer.field_I[var9];
              var6[0][var10] = Vertigo2.field_I[var11];
              var7[0][var10 * 4] = LobbyThemeAndLeaderboardSupport.field_e[var11];
              var7[0][4 * var10 + 1] = IntrusiveNode.field_g[var11];
              var7[0][2 + 4 * var10] = LevelScoreSubmission.field_p[var11];
              var7[0][4 * var10 + 3] = TickMarkSlider.field_N[var11];
              if (PasswordValidator.isCurrentPlayerName(Vertigo2.field_I[var11], true) &&
                LevelScoreSubmission.field_p[var11] + IntrusiveNode.field_g[var11] + TickMarkSlider.field_N[var11] == 0) {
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
              var11Lifetime1 = DropTargetWidgetContainer.field_I[var5 + var9Lifetime1];
              var6[1][var14] = Vertigo2.field_I[var11Lifetime1];
              var7[1][4 * var14] = LobbyThemeAndLeaderboardSupport.field_e[var11Lifetime1];
              var7[1][1 + var14 * 4] = IntrusiveNode.field_g[var11Lifetime1];
              var7[1][var14 * 4 + 2] = LevelScoreSubmission.field_p[var11Lifetime1];
              var7[1][3 + 4 * var14] = TickMarkSlider.field_N[var11Lifetime1];
              if (PasswordValidator.isCurrentPlayerName(Vertigo2.field_I[var11Lifetime1], true) &&
                0 == TickMarkSlider.field_N[var11Lifetime1] + LevelScoreSubmission.field_p[var11Lifetime1] + IntrusiveNode.field_g[var11Lifetime1]) {
                var6[1][var14] = null;
                var14--;
              }
              var14++;
              var9Lifetime1++;
            }
          }
          var3.field_v = true;
          var3.unlink(2);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "c.B(" + param0 + ')');
        }
    }

    static {
        field_i = "Show all lobby chat";
    }
}
