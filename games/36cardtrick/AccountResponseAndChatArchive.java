/*
 * Decompiled by CFR-JS 0.4.0.
 */
class AccountResponseAndChatArchive {
    static AccountServiceResult field_a;
    static ResourceArchive field_c;
    static QuickChatPhraseLoader field_d;
    static volatile int field_b;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 != -41) {
          AccountResponseAndChatArchive.clearStaticReferences((byte) 58);
        }
        field_a = null;
        field_d = null;
    }

    final static void openFullscreenAndBuildOptionsMenu(int param0, boolean param1) {
        int var2;
        int var3;
        var3 = Main.field_T;
        if (ArchiveIndex.field_c > param0) {
          if (DropTargetWidgetContainer.field_A != null) {
            DiskCacheWorker.field_a = DropTargetWidgetContainer.field_A.enterFullscreen(-1);
            QuickChatPhraseDefinition.notifyBrowserOfResize(2, -1);
          } else {
            DiskCacheWorker.field_a = LoginMethodPreference.createFullscreenCanvas(0, 480, 0, 17651, AccountRequestText.field_a, 640);
          }
          if (DiskCacheWorker.field_a != null) {
            BufferedRandomAccessFile.attachCanvasInputListeners(DiskCacheWorker.field_a, -1);
            var2 = 2;
          } else {
            var2 = 3;
          }
        } else {
          var2 = (!LeaderboardDataRequest.isGuestSessionMode(0)) ? 1 : 0;
        }
        if (null == DropTargetWidgetContainer.field_A &&
          SecondaryNodeDequeIterator.field_a) {
          AccountRequestState.buildPopupMenu(var2, (byte) 116, param1);
        }
    }

    final static int wrapTextIntoLines(boolean param0, int param1, BitmapFont param2, String param3, String[] param4) {
        int var9 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_28_0 = 0;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var10 = 0;
        String var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var6Lifetime1;
        var13 = Main.field_T;
        try {
          var5_int = param2.stringWidth(param3);
          if (var5_int <= param1 &&
            param3.indexOf("<br>") == -1) {
            param4[0] = param3;
            stackIn_5_0 = 1;
            return stackIn_5_0;
          }
          var6 = (-1 + (param1 + var5_int)) / param1;
          param1 = var5_int / var6;
          var6Lifetime1 = 0;
          var7 = 0;
          var8 = param3.length();
          if (param0) {
            stackIn_8_0 = 69;
            return stackIn_8_0;
          }
          for (var9 = 0; var9 < var8; var9++) {
            var10 = param3.charAt(var9);
            if (var10 == 32 ||
              45 == var10) {
              var11 = param3.substring(var7, var9 + 1).trim();
              var12 = param2.stringWidth(var11);
              if (param1 <= var12) {
                var7 = 1 + var9;
                incrementValue$1 = var6Lifetime1;
                var6Lifetime1++;
                param4[incrementValue$1] = var11;
              }
            }
            if (var10 == 62 &&
              param3.regionMatches(var9 - 3, "<br>", 0, 4)) {
              incrementValue$2 = var6Lifetime1;
              var6Lifetime1++;
              param4[incrementValue$2] = param3.substring(var7, -3 + var9).trim();
              var7 = 1 + var9;
            }
          }
          if (var8 > var7) {
            incrementValue$0 = var6Lifetime1;
            var6Lifetime1++;
            param4[incrementValue$0] = param3.substring(var7, var8).trim();
          }
          stackIn_28_0 = var6Lifetime1;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_31_0 = var5;
          stackIn_31_1 = new StringBuilder().append("mh.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',');
          if (param3 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          stackIn_37_1 = ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',');
          if (param4 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(')').toString());
        }
    }

    final static AccountServiceResult pollAccountNameCheck(int param0, String param1) {
        RuntimeException var2 = null;
        Object stackIn_4_0 = null;
        AccountServiceResult stackIn_8_0 = null;
        Object stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -63) {
            AccountResponseAndChatArchive.openFullscreenAndBuildOptionsMenu(125, true);
          }
          if (DirectByteArrayStore.field_d == AchievementNotification.field_g) {
            stackIn_4_0 = null;
            return (AccountServiceResult) (stackIn_4_0);
          }
          if (DirectByteArrayStore.field_d == RasterRestoreAndMusicSupport.field_b &&
            param1.equals(VertexNormal.field_e)) {
            DirectByteArrayStore.field_d = GuestPlayConfirmationForm.field_F;
            stackIn_8_0 = StrongCacheEntry.field_s;
            return stackIn_8_0;
          }
          DirectByteArrayStore.field_d = AchievementNotification.field_g;
          StrongCacheEntry.field_s = null;
          VertexNormal.field_e = param1;
          stackIn_10_0 = null;
          return (AccountServiceResult) (stackIn_10_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_13_0 = var2;
          stackIn_13_1 = new StringBuilder().append("mh.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    static {
        field_b = 0;
    }
}
