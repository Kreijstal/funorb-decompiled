/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class StrongCacheEntry extends WeightedCacheEntry {
    static String field_y;
    static String field_z;
    private Object field_A;
    static int[] field_x;

    final boolean isSoftReference(byte param0) {
        if (param0 >= -11) {
          return true;
        }
        return false;
    }

    final static void handleRankingResponsePacket(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        RankingRequest var3 = null;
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
        var12 = fleas.field_A ? 1 : 0;
        try {
          var13 = AccountRequestState.field_a;
          var15 = var13;
          var2 = var15.readUnsignedByte(false);
          if (param0 <= 62) {
            return;
          }
          var3 = (RankingRequest) (AccountCreationStage.field_d.beginForward((byte) 47));
          while (var3 != null) {
            if (var3.field_m != var2) {
              var3 = (RankingRequest) (AccountCreationStage.field_d.nextForward((byte) -105));
              continue;
            }
            break;
          }
          if (var3 == null) {
            BufferedRandomAccessFile.closeGameSocket(-28354);
            return;
          }
          var4 = var15.readUnsignedByte(false);
          if (var4 != 0) {
            SocketConnector.field_c[0] = PlayerDisplayNameState.field_e;
            var5 = var3.field_j;
            for (var6_int = 1; var4 > var6_int; var6_int++) {
              SocketConnector.field_c[var6_int] = var13.readString(0);
            }
            LevelDefinition.ensureRankingRowCapacity(var5, var4, 26721);
            for (var6_intLifetime1 = 0; var6_intLifetime1 < var4; var6_intLifetime1++) {
              BufferedSocket.readPackedScoreRow((byte) -107, var15);
              if (var6_intLifetime1 == 0) {
                ClientMusicAndChatSupport.appendRankingRow(ArchiveIndex.field_l, var6_intLifetime1, ArchiveNetworkClient.field_a, LoginPacketSupport.field_c, -103, SingleChildWidgetContainer.field_B);
              } else {
                ClientMusicAndChatSupport.appendRankingRow(ArchiveIndex.field_l, var6_intLifetime1, ArchiveNetworkClient.field_a, LoginPacketSupport.field_c, -113, SingleChildWidgetContainer.field_B);
              }
            }
            IndexedSpriteState.prepareSortedRankingRows(var5, (byte) 118);
            var6 = new String[2][var5];
            var19 = new int[2][4 * var5];
            var8 = DiskArchiveRequest.field_D;
            var9 = 0;
            var10 = 0;
            while (var8 > var9) {
              var11 = PasswordTextPainter.field_y[var9];
              var6[0][var10] = SocketConnector.field_c[var11];
              var19[0][var10 * 4] = RankingScoreColumn.field_b[var11];
              var19[0][1 + var10 * 4] = RankingRatioNumeratorColumn.field_b[var11];
              var19[0][4 * var10 + 2] = RankingRequest.field_q[var11];
              var19[0][4 * var10 + 3] = PendingControlRequest.field_i[var11];
              if (SoundCache.matchesLocalDisplayName(SocketConnector.field_c[var11], (byte) 7) &&
                RankingRatioNumeratorColumn.field_b[var11] + RankingRequest.field_q[var11] + PendingControlRequest.field_i[var11] == 0) {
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
              var11Lifetime1 = PasswordTextPainter.field_y[var5 + var9Lifetime1];
              var6[1][var14] = SocketConnector.field_c[var11Lifetime1];
              var19[1][var14 * 4] = RankingScoreColumn.field_b[var11Lifetime1];
              var19[1][var14 * 4 + 1] = RankingRatioNumeratorColumn.field_b[var11Lifetime1];
              var19[1][4 * var14 + 2] = RankingRequest.field_q[var11Lifetime1];
              var19[1][3 + 4 * var14] = PendingControlRequest.field_i[var11Lifetime1];
              if (SoundCache.matchesLocalDisplayName(SocketConnector.field_c[var11Lifetime1], (byte) 7) &&
                0 == PendingControlRequest.field_i[var11Lifetime1] + (RankingRequest.field_q[var11Lifetime1] + RankingRatioNumeratorColumn.field_b[var11Lifetime1])) {
                var6[1][var14] = null;
                var14--;
              }
              var9Lifetime1++;
              var14++;
            }
            var3.unlink(-1);
            return;
          }
          var3.unlink(-1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "pj.B(" + param0 + ')');
        }
    }

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_A = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "pj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void discardDeclaredStaticReferences(int param0) {
        field_y = null;
        field_z = null;
        field_x = null;
        int var1 = 88 / ((-41 - param0) / 58);
    }

    final static void drawGradientRectangleOutline(byte param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = fleas.field_A ? 1 : 0;
        try {
          SoftwareRasterizer.drawHorizontalLine(param3, param2, 1 + param1, 10000536);
          SoftwareRasterizer.drawHorizontalLine(param3, param4 + param2, 1 + param1, 12105912);
          var5_int = 1;
          var6 = param4;
          if (param2 + var5_int < SoftwareRasterizer.field_b) {
            var5_int = -param2 + SoftwareRasterizer.field_b;
          }
          if (SoftwareRasterizer.field_i < var6 + param2) {
            var6 = SoftwareRasterizer.field_i - param2;
          }
          for (var7 = var5_int; var6 > var7; var7++) {
            var8 = 152 + 48 * var7 / param4;
            var9 = var8 | (var8 << 16 | var8 << 8);
            SoftwareRasterizer.field_a[param3 + (param2 + var7) * SoftwareRasterizer.field_d] = var9;
            SoftwareRasterizer.field_a[param1 + ((param2 + var7) * SoftwareRasterizer.field_d + param3)] = var9;
          }
          if (param0 != 127) {
            StrongCacheEntry.discardDeclaredStaticReferences(100);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var5), "pj.A(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void closeArchiveAndCacheServices(byte param0) {
        try {
          int var1_int = 0;
          IOException iOException = null;
          IOException var2_ref = null;
          int var3 = 0;
          Throwable decompiledCaughtException = null;
          RuntimeException var1 = null;
          var3 = fleas.field_A ? 1 : 0;
          try {
            if (param0 != 60) {
              field_y = (String) null;
            }
            if (BufferedSocket.field_k != null) {
              BufferedSocket.field_k.close(param0 - 14895);
            }
            if (null != BeveledMenuButton.field_r) {
              BeveledMenuButton.field_r.shutdown(true);
            }
            if (MouseInputHandler.field_c != null) {
              try {
                MouseInputHandler.field_c.close((byte) -70);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (null != StartupScreenState.field_c) {
              for (var1_int = 0; var1_int < StartupScreenState.field_c.length; var1_int++) {
                if (StartupScreenState.field_c[var1_int] != null) {
                  try {
                    StartupScreenState.field_c[var1_int].close((byte) -70);
                  } catch (java.io.IOException decompiledCaughtParameter1) {
                    decompiledCaughtException = decompiledCaughtParameter1;
                    var2_ref = (IOException) (Object) decompiledCaughtException;
                  }
                }
              }
              return;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "pj.E(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final Object getValue(int param0) {
        if (param0 != 5) {
          return (Object) null;
        }
        return this.field_A;
    }

    static {
        field_y = "Discard";
        field_z = "Sound: ";
    }
}
