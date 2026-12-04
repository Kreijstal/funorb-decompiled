/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolSupport {
    static String field_a;
    static UiPanel field_b;

    final static void initializeDebugShortcutLabels(int param0) {
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        int var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        var5 = Vertigo2.field_L ? 1 : 0;
        try {
          for (var1_int = param0; var1_int < 11; var1_int++) {
            var2 = var1_int / 7;
            var3 = var1_int - 7 * var2;
            var4 = 12 * var2 + var3;
            MusicPatch.field_A[var4] = "F" + (var3 + 1);
            MusicPatch.field_o[var4] = var3 + 1;
            MusicPatch.field_x[var4] = var2;
          }
          for (var1_intLifetime1 = 0; var1_intLifetime1 < 10; var1_intLifetime1++) {
            var2Lifetime1 = var1_intLifetime1 / 5;
            var3Lifetime1 = -(var2Lifetime1 * 5) + (7 + var1_intLifetime1);
            var4Lifetime1 = 12 * var2Lifetime1 + var3Lifetime1;
            MusicPatch.field_A[var4Lifetime1] = "F" + (var3Lifetime1 + 1);
            MusicPatch.field_o[var4Lifetime1] = var3Lifetime1;
            MusicPatch.field_x[var4Lifetime1] = var2Lifetime1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "vc.D(" + param0 + ')');
        }
    }

    final static void advanceStartupLogoAnimation(int param0) {
        if (BumpLightingTextureFilter.field_F != 0 - LobbyRosterAndAchievementLabels.field_e &&
          -LobbyRosterAndAchievementLabels.field_e + 250 == BumpLightingTextureFilter.field_F) {
        }
        int var1 = 60 / ((param0 + 6) / 39);
        BumpLightingTextureFilter.field_F = BumpLightingTextureFilter.field_F + 1;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 0) {
          return;
        }
        field_a = null;
    }

    final static boolean containsNonAsciiAlphanumeric(int param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_intLifetime1;
        var4 = Vertigo2.field_L ? 1 : 0;
        try {
          for (var2_int = 0; param1.length() > var2_int; var2_int++) {
            var3 = param1.charAt(var2_int);
            if (!ReflectionCheckRequest.isAsciiLetter((char) var3, (byte) -115) &&
              !ArchiveProvider.isAsciiDigit(false, (char) var3)) {
              return true;
            }
          }
          var2_intLifetime1 = 35 / ((-66 - param0) / 41);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("vc.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void tickLobbyListEntryTimeouts(byte param0) {
        RuntimeException decompiledCaughtException = null;
        LobbyPlayerRow var1 = null;
        LobbyRoom var1_ref = null;
        RuntimeException var1_ref2 = null;
        int var2 = 0;
        LobbyPlayerRow var1Lifetime1;
        var2 = Vertigo2.field_L ? 1 : 0;
        try {
          var1 = (LobbyPlayerRow) (AccountRegistrationPanel.field_J.beginBackward((byte) 100));
          while (var1 != null) {
            if (var1.field_Ub > 0) {
              var1.field_Ub = var1.field_Ub - 1;
              if (var1.field_Ub == 0) {
                var1.field_Hb = 0;
                if (var1.isUnlinkedLobbyPlayer(15)) {
                  var1.unlink(param0 + 61);
                }
              }
            }
            var1 = (LobbyPlayerRow) (AccountRegistrationPanel.field_J.nextBackward(103));
          }
          if (param0 != -59) {
            field_a = (String) null;
          }
          var1_ref = (LobbyRoom) (CachedMaterialTextureSource.field_p.beginBackward((byte) 100));
          while (var1_ref != null) {
            if (var1_ref.field_ic > 0) {
              var1_ref.field_ic = var1_ref.field_ic - 1;
              if (0 == var1_ref.field_ic) {
                var1_ref.field_Lb = 0;
                if (var1_ref.isUnlinkedLobbyRoom(param0 ^ -4082)) {
                  var1_ref.unlink(2);
                }
              }
            }
            var1_ref = (LobbyRoom) (CachedMaterialTextureSource.field_p.nextBackward(47));
          }
          var1Lifetime1 = (LobbyPlayerRow) (ContextMenuWidget.field_Rb.beginBackward((byte) 100));
          while (var1Lifetime1 != null) {
            if (var1Lifetime1.field_Ub <= 0) {
              var1Lifetime1 = (LobbyPlayerRow) (ContextMenuWidget.field_Rb.nextBackward(38));
              continue;
            }
            var1Lifetime1.field_Ub = var1Lifetime1.field_Ub - 1;
            if (0 == var1Lifetime1.field_Ub) {
              var1Lifetime1.field_Hb = 0;
              if (var1Lifetime1.isUnlinkedLobbyPlayer(param0 ^ -54)) {
                var1Lifetime1.unlink(2);
              }
            }
            var1Lifetime1 = (LobbyPlayerRow) (ContextMenuWidget.field_Rb.nextBackward(38));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1_ref2), "vc.E(" + param0 + ')');
        }
    }

    final synchronized static byte[] acquireByteArray(int param0, byte param1) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int var2 = 0;
        int dupTemp$3 = 0;
        byte[][] arrayValue$4 = null;
        byte[] var2_ref_byte__;
        byte[] var3;
        byte[] var2_ref_byte__Lifetime1;
        byte[] var2_ref_byte__Lifetime2;
        if (param1 != -69) {
          return (byte[]) null;
        }
        if (param0 == 100 &&
          InvertTextureFilter.field_B > 0) {
          fieldTemp$0 = InvertTextureFilter.field_B - 1;
          InvertTextureFilter.field_B = InvertTextureFilter.field_B - 1;
          var2_ref_byte__ = DropTargetWidgetContainer.field_O[fieldTemp$0];
          DropTargetWidgetContainer.field_O[InvertTextureFilter.field_B] = null;
          return var2_ref_byte__;
        }
        if (param0 == 5000 &&
          VerticalScrollbar.field_Kb > 0) {
          fieldTemp$1 = VerticalScrollbar.field_Kb - 1;
          VerticalScrollbar.field_Kb = VerticalScrollbar.field_Kb - 1;
          var2_ref_byte__Lifetime1 = LevelSimulation.field_g[fieldTemp$1];
          LevelSimulation.field_g[VerticalScrollbar.field_Kb] = null;
          return var2_ref_byte__Lifetime1;
        }
        if (param0 == 30000 &&
          ArchiveIndex.field_b > 0) {
          fieldTemp$2 = ArchiveIndex.field_b - 1;
          ArchiveIndex.field_b = ArchiveIndex.field_b - 1;
          var2_ref_byte__Lifetime2 = QuickChatCategoryArchive.field_f[fieldTemp$2];
          QuickChatCategoryArchive.field_f[ArchiveIndex.field_b] = null;
          return var2_ref_byte__Lifetime2;
        }
        if (BirthDateValidator.field_j != null) {
          for (var2 = 0; RegistrationAgreementPane.field_M.length > var2; var2++) {
            if (param0 == RegistrationAgreementPane.field_M[var2] &&
              BitPacketBuffer.field_w[var2] > 0) {
              dupTemp$3 = BitPacketBuffer.field_w[var2] - 1;
              arrayValue$4 = BirthDateValidator.field_j[var2];
              BitPacketBuffer.field_w[var2] = dupTemp$3;
              var3 = arrayValue$4[dupTemp$3];
              BirthDateValidator.field_j[var2][BitPacketBuffer.field_w[var2]] = null;
              return var3;
            }
          }
        }
        return new byte[param0];
    }

    final static void drawUnclippedCubicBezier(int param0, int param1, int param2, int param3, int param4, int param5, int param6, byte param7, int param8, int param9) {
        int var25 = 0;
        int var10_int = 0;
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
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int var34 = 0;
        int var35 = 0;
        int var36 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        var36 = Vertigo2.field_L ? 1 : 0;
        try {
          var10_int = -83 / ((param7 + 84) / 37);
          if (param8 == param1 &&
            param4 == param5 &&
            param0 == param6 &&
            param3 == param2) {
            MenuSelectionCursor.drawRasterLine(param8, param6, param3, true, param4, param9);
            return;
          }
          var11 = param8;
          var12 = param4;
          var13 = param8 * 3;
          var14 = 3 * param4;
          var15 = param1 * 3;
          var16 = 3 * param5;
          var17 = param0 * 3;
          var18 = 3 * param2;
          var19 = var15 + param6 - (var17 + param8);
          var20 = -param4 + (var16 - var18 + param3);
          var21 = var13 + (var17 - var15 - var15);
          var22 = var14 + (-var16 + var18 - var16);
          var23 = -var13 + var15;
          var24 = -var14 + var16;
          for (var25 = 128; var25 <= 4096; var25 += 128) {
            var26 = var25 * var25 >> 12;
            var27 = var25 * var26 >> 12;
            var28 = var19 * var27;
            var29 = var20 * var27;
            var30 = var21 * var26;
            var31 = var26 * var22;
            var32 = var23 * var25;
            var33 = var25 * var24;
            var34 = (var32 + var30 + var28 >> 12) + param8;
            var35 = (var29 + (var31 + var33) >> 12) + param4;
            MenuSelectionCursor.drawRasterLine(var11, var34, var35, true, var12, param9);
            var11 = var34;
            var12 = var35;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var10), "vc.G(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_a = "Waiting for fonts";
    }
}
