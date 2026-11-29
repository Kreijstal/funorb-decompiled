/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogSupport {
    static String field_a;
    static String field_b;

    final static int findNoticeOptionAt(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_3_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = fleas.field_A ? 1 : 0;
        try {
          if (param2 < 85) {
            stackIn_3_0 = -18;
            return stackIn_3_0;
          }
          var3_int = 0;
          var4 = GuestPlayConfirmationForm.field_H;
          while (var3_int < ClientNoticeContent.field_d.length) {
            var5 = NoticeActionState.field_c[var3_int];
            if (0 > var5) {
              var4 = var4 + IndexedSpriteState.field_f;
            } else {
              var6 = TerrainBackdropSprites.measureMenuTextWidth(3, ClientNoticeContent.field_d[var3_int], true);
              var7 = DiskCacheWorker.field_b - (var6 >> 1);
              var4 = var4 + GrowableIntArray.field_c;
              if (IntrusiveNode.containsPointInRectangle(var4, StatefulWidgetPainter.field_t + (FleaHorizontalMotionState.field_h << 1), var6 + (AccountRequestState.field_c << 1), true, var7 - AccountRequestState.field_c, param0, param1)) {
                stackIn_10_0 = var5;
                return stackIn_10_0;
              }
              var4 = var4 + ((FleaHorizontalMotionState.field_h << 1) - (-GrowableIntArray.field_c - StatefulWidgetPainter.field_t));
            }
            var3_int++;
          }
          stackIn_15_0 = -1;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var3), "bg.C(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void drawStartupProgressFrame(byte param0, java.awt.Canvas param1) {
        AchievementUnlockRequest var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (11 == HighscoreSubmission.field_t) {
            MenuSelectionInput.clearStaticReferences(64);
          }
          TerrainBackdropSprites.drawLoadingProgressDialog(DropTargetWidgetContainer.field_I, (byte) 121, EmailLoginCredentials.field_m, WhirlpoolHasher.field_l);
          CanvasRasterSupport.drawRasterToCanvas(0, param1, (byte) -68, 0);
          if (param0 >= -12) {
            var3 = (AchievementUnlockRequest) null;
            AccountDialogSupport.queueAchievementUnlock((AchievementUnlockRequest) null, 112, 66);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("bg.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearAccountSupportText(byte param0) {
        field_b = null;
        field_a = null;
        if (param0 != -120) {
          AccountDialogSupport.pollAccountCreationResult((byte) 91);
        }
    }

    final static RgbSprite[] loadNamedBitmapSpriteFrames(String param0, ResourceArchive param1, byte param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        RgbSprite[] stackIn_2_0 = null;
        RgbSprite[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 7) {
            stackIn_2_0 = (RgbSprite[]) null;
            return stackIn_2_0;
          }
          var4_int = param1.getGroupIdByName(param3, (byte) -100);
          var5 = param1.getFileIdByName(param0, (byte) -15, var4_int);
          stackIn_4_0 = ArchiveNetworkClient.loadRgbSpriteFramesById(-37, var5, var4_int, param1);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("bg.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static AccountServiceResult pollAccountCreationResult(byte param0) {
        if (WeightedCacheEntry.field_v == LevelProgressUpdate.field_l) {
          throw new IllegalStateException();
        }
        if (StandardContentDialog.field_ob == WeightedCacheEntry.field_v) {
          WeightedCacheEntry.field_v = LevelProgressUpdate.field_l;
          return BoundedRandomAccessFile.field_b;
        }
        if (param0 == 56) {
          return null;
        }
        AchievementUnlockRequest var2 = (AchievementUnlockRequest) null;
        AccountDialogSupport.queueAchievementUnlock((AchievementUnlockRequest) null, -4, -17);
        return null;
    }

    final static void queueAchievementUnlock(AchievementUnlockRequest param0, int param1, int param2) {
        SecondaryNodeQueue.field_e.addLast(false, param0);
        if (param2 > -37) {
          return;
        }
        try {
          KeyboardSnapshotSupport.writeAchievementUnlockRequest(param1, param0, 1);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "bg.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_b = "Checking";
        field_a = "Please check if address is correct";
    }
}
