/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class PendingHighscoreLookup extends IntrusiveNode {
    String[][] field_p;
    long[][] field_i;
    static String field_o;
    int field_q;
    int field_h;
    static RgbSprite field_k;
    boolean field_m;
    int[][] field_l;
    static int field_n;
    int field_j;

    final static void drawMuzzleFlash(int param0, int param1, WorldObject param2, byte param3) {
        try {
          ProgressDialog.field_fb[4].drawRotatedAroundCenter(true, 128, (int)param2.field_c, param0 + 8, 8 + param1);
          if (param3 != 107) {
            field_n = -58;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ic.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void reportClientError(byte param0, String param1, Throwable param2) {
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
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          DataInputStream var5 = null;
          int var6 = 0;
          String var7 = null;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          var6 = HostileSpawn.field_I ? 1 : 0;
          try {
            var3 = "";
            if (param2 != null) {
              var3 = DropTargetWidgetContainer.formatCompactExceptionTrace((byte) -77, param2);
            }
            if (param1 != null) {
              if (param2 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param1;
            }
            FullscreenNoticeType.printClientError(var3, (byte) 19);
            var7 = GameMenuController.replaceLiteralText(var3, ":", "%3a", -125);
            var8 = GameMenuController.replaceLiteralText(var7, "@", "%40", -124);
            var9 = GameMenuController.replaceLiteralText(var8, "&", "%26", -113);
            var10 = GameMenuController.replaceLiteralText(var9, "#", "%23", -113);
            if (HostileSpawn.field_B == null) {
              return;
            }
            stackIn_12_0 = WeightedCacheEntry.field_t;
            stackIn_12_1 = 30085;
            stackIn_12_2 = null;
            stackIn_12_3 = null;
            stackIn_12_4 = HostileSpawn.field_B.getCodeBase();
            stackIn_12_5 = new StringBuilder().append("clienterror.ws?c=").append(MissionScript.field_a).append("&u=");
            if (SecondaryNodeDequeIterator.field_e != null) {
              stackIn_13_2 = null;
              stackIn_13_3 = null;
              stackIn_13_6 = SecondaryNodeDequeIterator.field_e;
            } else {
              stackIn_13_2 = null;
              stackIn_13_3 = null;
              stackIn_13_6 = "" + AccountCreationResultPanel.field_yb;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_12_0).requestUrlStream(stackIn_12_1, new java.net.URL(stackIn_12_4, ((StringBuilder) (Object) stackIn_12_5).append(stackIn_13_6).append("&v1=").append(PlatformTaskDispatcher.field_u).append("&v2=").append(PlatformTaskDispatcher.field_h).append("&e=").append(var10).toString()));
            while (var4.status == 0) {
              InvasionMissionScript.sleepMillis(1L, (byte) -49);
            }
            if (param0 >= -114) {
              return;
            }
            if (1 == var4.status) {
              var5 = (DataInputStream) (var4.result);
              var5.read();
              var5.close();
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static AccountValidationError validateEmailDomain(String param0, byte param1) {
        int var5 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        String[] var3 = null;
        String[] var4 = null;
        String var6 = null;
        AccountValidationError var7 = null;
        int var8 = 0;
        AccountValidationError stackIn_4_0 = null;
        AccountValidationError stackIn_7_0 = null;
        AccountValidationError stackIn_10_0 = null;
        AccountValidationError stackIn_18_0 = null;
        AccountValidationError stackIn_21_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          var2_int = param0.length();
          if (var2_int == 0) {
            stackIn_4_0 = GamePacketDiagnostics.field_f;
            return stackIn_4_0;
          }
          if (var2_int > 255) {
            stackIn_7_0 = StrongReferenceCacheEntry.field_v;
            return stackIn_7_0;
          }
          var3 = RichTextWidget.splitOnCharacter(param0, -57, '.');
          if (var3.length < 2) {
            stackIn_10_0 = GamePacketDiagnostics.field_f;
            return stackIn_10_0;
          }
          var4 = var3;
          if (param1 != -36) {
            PendingHighscoreLookup.clearHighscoreLookupStatics(29);
          }
          for (var5 = 0; var5 < var4.length; var5++) {
            var6 = var4[var5];
            var7 = DualLinkNodeHashTable.validateEmailDomainLabel(var6, 99);
            if (var7 != null) {
              stackIn_18_0 = var7;
              return stackIn_18_0;
            }
          }
          stackIn_21_0 = ViewportSizingController.validateTopLevelDomain(var3[-1 + var3.length], false);
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("ic.A(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearHighscoreLookupStatics(int param0) {
        if (param0 != 128) {
          WorldObject var2 = (WorldObject) null;
          PendingHighscoreLookup.drawMuzzleFlash(43, 18, (WorldObject) null, (byte) -98);
        }
        field_o = null;
        field_k = null;
    }

    PendingHighscoreLookup() {
    }

    static {
        field_o = "Email (Login):";
    }
}
