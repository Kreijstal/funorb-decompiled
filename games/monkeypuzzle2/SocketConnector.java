/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class SocketConnector {
    int field_a;
    String field_b;

    final static boolean tryLoadAllArchiveGroups(ResourceArchive param0, byte param1) {
        RuntimeException var2 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > 19) {
            stackIn_4_0 = param0.tryLoadAllGroups(0);
            return stackIn_4_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("al.G(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    abstract java.net.Socket openSocket(int param0) throws IOException;

    final static void drawLevelBackground(int param0, byte param1) {
        int var2;
        int var4;
        int var5;
        int var3;
        var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        var2 = -50 / ((param1 + 40) / 48);
        var4 = TextLayout.field_a;
        if (var4 == 1) {
          GameConnectionPhase.field_b.drawOpaque(0, 0);
          var4 = (int)(20.0f * ProxySocketConnector.sineRadians(true, (float)param0 * 0.009999999776482582f)) + 70;
          PlayerStatsRequest.field_k.drawAlphaWithSkipRuns(0, 0, var4);
          return;
        }
        if (var4 != 2) {
          if (var4 != 3) {
            return;
          }
          RasterRestoreAndSpriteSupport.field_a.draw(0, 0);
          return;
        }
        DomainValidationAndNoticeSupport.field_a[1].drawOpaque(0, 0);
        var3 = 50 + (int)(ProxySocketConnector.sineRadians(true, 0.14000000059604645f * (float)param0) * 30.0f + 10.0f * ProgressMessageDialog.cosineRadians((byte) 51, (float)param0 * 0.11999999731779099f));
        DomainValidationAndNoticeSupport.field_a[0].drawAlphaWithSkipRuns(0, 0, var3);
        SoftwareRasterizer.setClip(80, 0, 560, 480);
        SpriteState.field_p[ReflectionCheckRequest.field_n].drawWithOpacity(100, 0, 70);
        HighscoreAndMeshSupport.field_c[DialogMessagePane.field_G].drawWithOpacity(0, 0, 100);
        SoftwareRasterizer.resetClip();
        return;
    }

    final static String buildCharacterFilledString(char param0, int param1, int param2) {
        char[] var6 = null;
        int var4 = 0;
        int var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (param2 == 12663) {
          var6 = new char[param1];
          char[] var3 = var6;
          for (var4 = 0; param1 > var4; var4++) {
            var6[var4] = param0;
          }
          return new String(var6);
        }
        return (String) null;
    }

    final static void flushGamePackets(byte param0, int param1) {
        try {
          IOException iOException = null;
          Throwable decompiledCaughtException = null;
          if (param0 != -71) {
            SocketConnector.buildCharacterFilledString('ﾑ', -120, -100);
          }
          if (null != IsaacRandom.field_g && (0 > param1 ||
            TooltipAndWidgetTheme.field_h == QuickChatPhraseArchive.field_b)) {
            if (SectorCacheStore.field_c.position == 0 &&
              10000L + GameSocketAndFullscreenSupport.field_d < ClientClockAndRandomSupport.correctedCurrentTimeMillis(0)) {
              SectorCacheStore.field_c.writeCipheredByte(true, param1);
            }
            if (0 < SectorCacheStore.field_c.position) {
              try {
                IsaacRandom.field_g.enqueueWrite(SectorCacheStore.field_c.payload, 0, (byte) 122, SectorCacheStore.field_c.position);
                GameSocketAndFullscreenSupport.field_d = ClientClockAndRandomSupport.correctedCurrentTimeMillis(param0 + 71);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                iOException = (IOException) (Object) decompiledCaughtException;
                PacketBuffer.closeGameSocket(-1);
              }
              SectorCacheStore.field_c.position = 0;
            }
            return;
          }
          SectorCacheStore.field_c.position = 0;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int getNoticeContentHeight(byte param0) {
        if (param0 != 113) {
          SocketConnector.drawLevelBackground(-92, (byte) 8);
          return ConfirmedEmailAvailabilityValidator.field_s;
        }
        return ConfirmedEmailAvailabilityValidator.field_s;
    }

    final static void playRandomLevelAmbientSound(byte param0) {
        int var1 = ClientClockAndRandomSupport.nextBoundedRandomInt((byte) -92, 3);
        AccountServiceResult.playSoundEffect((byte) 108, AchievementNoticeAndErrorSupport.field_h[25 + var1]);
        if (param0 > -80) {
          return;
        }
    }

    final java.net.Socket openDirectSocket(byte param0) throws IOException {
        if (param0 >= 120) {
          return new java.net.Socket(this.field_b, this.field_a);
        }
        this.field_a = 127;
        return new java.net.Socket(this.field_b, this.field_a);
    }

    final static int integerPower(int param0, int param1, boolean param2) {
        int var3_int = 0;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (!param2) {
            stackIn_3_0 = -124;
            return stackIn_3_0;
          }
          var3_int = 1;
          while (param1 > 1) {
            if (0 != (param1 & 1)) {
              var3_int = var3_int * param0;
            }
            param1 = param1 >> 1;
            param0 = param0 * param0;
          }
          if (param1 != 1) {
            stackIn_15_0 = var3_int;
            return stackIn_15_0;
          }
          stackIn_13_0 = param0 * var3_int;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var3), "al.I(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
    }
}
