/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ThreePieceFrameSprites {
    private Sprite[] field_a;

    final static boolean isSupportedCp1252KeyCharacter(char param0, byte param1) {
        char[] var2 = null;
        int var2_int = 0;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = SolKnight.field_L ? 1 : 0;
        try {
          if (param0 > 0 &&
            param0 < 128) {
            return true;
          }
          if (param0 >= 160 &&
            param0 <= 255) {
            return true;
          }
          if (param0 != 0) {
            var6 = RichTextLayout.field_e;
            var2 = var6;
            var3 = 0;
            while (var3 < var6.length) {
              var4 = var6[var3];
              if (~param0 != ~var4) {
                var3++;
                continue;
              }
              return true;
            }
          }
          var2_int = -14 / ((param1 + 14) / 57);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2_ref), "hi.A(" + param0 + ',' + param1 + ')');
        }
    }

    final static void reportClientError(Throwable param0, String param1, int param2) {
        try {
          PlatformTaskDispatcher stackIn_13_0;
          java.net.URL stackIn_13_1;
          java.net.URL stackIn_13_2;
          java.net.URL stackIn_13_3;
          StringBuilder stackIn_13_4;
          java.net.URL stackIn_14_1;
          java.net.URL stackIn_14_2;
          String stackIn_14_5;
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
          var6 = SolKnight.field_L ? 1 : 0;
          try {
            var3 = "";
            if (param0 != null) {
              var3 = RichTextWidget.formatCompactExceptionTrace((byte) 105, param0);
            }
            if (param1 != null) {
              if (param0 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param1;
            }
            AccountMenuPainter.printClientError(var3, param2 ^ -2);
            var7 = ArchiveRequestDeque.replaceAllTextOccurrences(var3, "%3a", ":", true);
            var8 = ArchiveRequestDeque.replaceAllTextOccurrences(var7, "%40", "@", true);
            var9 = ArchiveRequestDeque.replaceAllTextOccurrences(var8, "%26", "&", true);
            var10 = ArchiveRequestDeque.replaceAllTextOccurrences(var9, "%23", "#", true);
            if (SecondaryNodeDeque.field_c == null) {
              return;
            }
            stackIn_13_0 = CachedArchiveSource.field_l;
            stackIn_13_1 = null;
            stackIn_13_2 = null;
            stackIn_13_3 = SecondaryNodeDeque.field_c.getCodeBase();
            stackIn_13_4 = new StringBuilder().append("clienterror.ws?c=").append(LabeledWidgetContainer.field_J).append("&u=");
            if (ProgressDialog.field_W != null) {
              stackIn_14_1 = null;
              stackIn_14_2 = null;
              stackIn_14_5 = ProgressDialog.field_W;
            } else {
              stackIn_14_1 = null;
              stackIn_14_2 = null;
              stackIn_14_5 = "" + PlayfieldHudAndArchiveSupport.field_c;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_13_0).requestUrlStream(new java.net.URL(stackIn_13_3, ((StringBuilder) (Object) stackIn_13_4).append(stackIn_14_5).append("&v1=").append(PlatformTaskDispatcher.field_a).append("&v2=").append(PlatformTaskDispatcher.field_x).append("&e=").append(var10).toString()), (byte) 68);
            while (var4.status == 0) {
              ModalDialogHost.sleepMillis((byte) 27, 1L);
            }
            if (var4.status == param2) {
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

    final static void resendSavedDataRequests(int param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        PendingAchievementSubmission var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = SolKnight.field_L ? 1 : 0;
        try {
          var4 = (PendingAchievementSubmission) (AchievementSubmissionQueueSupport.field_h.beginBackward((byte) 51));
          while (var4 != null) {
            PendingAchievementNotice.writeAchievementSubmission(0, param0, var4);
            var4 = (PendingAchievementSubmission) (AchievementSubmissionQueueSupport.field_h.nextBackward(param1 ^ 5819));
          }
          if (param1 != -5887) {
            return;
          }
          var2 = ReconnectAndVictoryState.field_a.beginBackward((byte) 51);
          while (var2 != null) {
            WeightedObjectCache.writeAchievementStatusRequest(param1 ^ -5885, param0);
            var2 = ReconnectAndVictoryState.field_a.nextBackward(-57);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2_ref), "hi.D(" + param0 + ',' + param1 + ')');
        }
    }

    final void drawSpriteFrame(boolean param0, int param1, int param2, int param3, int param4) {
        if (param0) {
          return;
        }
        DisplayMode.drawNineSliceFrame(param1, param3, param4, this.field_a, param2, 2);
    }

    ThreePieceFrameSprites(Sprite[] param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "hi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
