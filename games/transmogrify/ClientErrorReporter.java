/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;
import java.util.*;

final class ClientErrorReporter {
    static Random field_c;
    static MusicTrack field_e;
    static int[] field_a;
    static PacketBuffer field_d;
    static int[] field_b;

    final static void reportClientError(Throwable param0, int param1, String param2) {
        try {
          PlatformTaskDispatcher stackIn_12_0;
          int stackIn_12_1;
          java.net.URL stackIn_12_2;
          java.net.URL stackIn_12_3;
          java.net.URL stackIn_12_4;
          StringBuilder stackIn_12_5;
          java.net.URL stackIn_13_2;
          java.net.URL stackIn_13_3;
          String stackIn_13_6;
          Throwable decompiledCaughtException = null;
          int var3 = 0;
          String var4 = null;
          Exception var4_ref = null;
          PlatformTask var5 = null;
          DataInputStream var6 = null;
          int var7 = 0;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          String var11 = null;
          var7 = Transmogrify.field_A ? 1 : 0;
          var3 = 90 % ((param1 + 65) / 45);
          try {
            var4 = "";
            if (param0 != null) {
              var4 = GameScenarioDefinition.formatCompactExceptionTrace(param0, false);
            }
            if (param2 != null) {
              if (param0 != null) {
                var4 = var4 + " | ";
              }
              var4 = var4 + param2;
            }
            AccountNameValidationResult.printClientError(121, var4);
            var8 = TintedButtonSprites.replaceSubstring(":", false, "%3a", var4);
            var9 = TintedButtonSprites.replaceSubstring("@", false, "%40", var8);
            var10 = TintedButtonSprites.replaceSubstring("&", false, "%26", var9);
            var11 = TintedButtonSprites.replaceSubstring("#", false, "%23", var10);
            if (Bzip2State.field_i == null) {
              return;
            }
            stackIn_12_0 = StartupLogoRenderer.field_b;
            stackIn_12_1 = -21377;
            stackIn_12_2 = null;
            stackIn_12_3 = null;
            stackIn_12_4 = Bzip2State.field_i.getCodeBase();
            stackIn_12_5 = new StringBuilder().append("clienterror.ws?c=").append(QueuedPayloadRequest.field_h).append("&u=");
            if (null == ArchiveAndClientRequestSupport.field_c) {
              stackIn_13_2 = null;
              stackIn_13_3 = null;
              stackIn_13_6 = "" + PendingAchievementProgressRequest.field_i;
            } else {
              stackIn_13_2 = null;
              stackIn_13_3 = null;
              stackIn_13_6 = ArchiveAndClientRequestSupport.field_c;
            }
            var5 = ((PlatformTaskDispatcher) (Object) stackIn_12_0).requestUrlStream(stackIn_12_1, new java.net.URL(stackIn_12_4, ((StringBuilder) (Object) stackIn_12_5).append(stackIn_13_6).append("&v1=").append(PlatformTaskDispatcher.field_w).append("&v2=").append(PlatformTaskDispatcher.field_c).append("&e=").append(var11).toString()));
            while (var5.status == 0) {
              NineSliceSpriteRenderer.sleepMillis(1L, -124);
            }
            if (var5.status == 1) {
              var6 = (DataInputStream) (var5.result);
              var6.read();
              var6.close();
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_b = null;
        field_c = null;
        if (param0 != 1) {
          return;
        }
        field_d = null;
        field_a = null;
    }

    static {
        field_c = new Random();
        field_a = new int[8192];
        field_d = new PacketBuffer(256);
        field_b = new int[8192];
    }
}
