/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChessMatchStatsSubmission extends IntrusiveNode {
    static int field_j;
    static int[][] field_q;
    static QuickChatCategoryCache field_u;
    static int[] field_y;
    static int[] field_k;
    int field_n;
    int field_w;
    int field_t;
    static String field_x;
    int field_v;
    static int[] field_r;
    int field_l;
    int field_s;
    int[] field_o;
    static int[] field_m;
    int field_p;

    static long bitwiseOr(long param0, long param1) {
        return param0 | param1;
    }

    public static void clearStaticReferences(int param0) {
        field_q = (int[][]) null;
        if (param0 == 21296) {
          field_m = null;
          field_k = null;
          field_u = null;
          field_r = null;
          field_y = null;
          field_x = null;
          return;
        }
        field_m = (int[]) null;
        field_m = null;
        field_k = null;
        field_u = null;
        field_r = null;
        field_y = null;
        field_x = null;
    }

    final static void postAwtWakeupEvent(PlatformTaskDispatcher param0, byte param1, Object param2) {
        int var4_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        Throwable decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        Exception var4 = null;
        int var5 = 0;
        var5 = Chess.field_G;
        try {
          if (param0.field_x == null) {
            return;
          }
          var3_int = -60 % ((param1 - 44) / 55);
          for (var4_int = 0; var4_int < 50; var4_int++) {
            if (param0.field_x.peekEvent() != null) {
              AudioVolumeAndLobbyText.sleepMillis(1L, (byte) -123);
              continue;
            }
            break;
          }
          try {
            if (param2 != null) {
              param0.field_x.postEvent((java.awt.AWTEvent) ((Object) new java.awt.event.ActionEvent(param2, 1001, "dummy")));
            }
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4 = (Exception) (Object) decompiledCaughtException;
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_14_0 = var3;
          stackIn_14_1 = new StringBuilder().append("ak.B(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static void openServerListPage(boolean param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          Object var3 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var2 = new java.net.URL(param1.getCodeBase(), "toserverlist.ws");
              if (param0) {
                var3 = (Object) null;
                ChessMatchStatsSubmission.postAwtWakeupEvent((PlatformTaskDispatcher) null, (byte) 6, (Object) null);
              }
              param1.getAppletContext().showDocument(ArchiveLoadingProgress.applyAppletContextToNavigationUrl(var2, param1, (byte) -87), "_top");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("ak.G(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void configureLobbyInterfaceResources(RgbSprite[][] param0, byte[] param1, int[] param2, ResourceArchive param3, byte[] param4, int param5, IndexedSprite[] param6, int param7, String[] param8, String[][] param9, int[] param10, int param11, RgbSprite[][] param12, ResourceArchive param13, ResourceArchive param14, boolean param15, String[][] param16) {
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
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        StringBuilder stackIn_36_1 = null;
        String stackIn_37_2 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var17 = null;
        String[] var18 = null;
        try {
          if (param11 != 22193) {
            ChessMatchStatsSubmission.initializeWidgetThemeAndDialogHost((byte) -125);
          }
          var18 = (String[]) null;
          Chess.configureSharedInterfaceResources(param8, (String[]) null, param1, param6, param14, param7, param2, param4, param12, param15, param9, param13, 1, param3, param10, param0, param16, 1, param5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var17 = decompiledCaughtException;
          stackIn_6_0 = var17;
          stackIn_6_1 = new StringBuilder().append("ak.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param9 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param10 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          stackIn_36_1 = ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',');
          if (param13 == null) {
            stackIn_37_2 = "null";
          } else {
            stackIn_37_2 = "{...}";
          }
          stackIn_39_1 = ((StringBuilder) (Object) stackIn_36_1).append(stackIn_37_2).append(',');
          if (param14 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          stackIn_42_1 = ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',').append(param15).append(',');
          if (param16 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(')').toString());
        }
    }

    final static void initializeWidgetThemeAndDialogHost(byte param0) {
        FullscreenFocusCanvas.field_a = DefaultWidgetThemeSupport.getDefaultWidgetTheme(-64);
        LobbyOverlayState.field_e = new ModalDialogHost();
        if (param0 >= -87) {
          return;
        }
        FullscreenAndMenuSupport.openConfiguredLoginDialog((byte) 112, true, true);
    }

    final static boolean shouldDrawClientFrame(boolean param0) {
        if (!param0) {
          Object var2 = (Object) null;
          ChessMatchStatsSubmission.postAwtWakeupEvent((PlatformTaskDispatcher) null, (byte) 23, (Object) null);
          if (!EmailFormatValidator.canDrawClientSurface(105)) {
            return false;
          }
          if ((8 & LobbyPlayerRow.field_Eb) == 0) {
            return true;
          }
          return false;
        }
        if (!EmailFormatValidator.canDrawClientSurface(105)) {
          return false;
        }
        if ((8 & LobbyPlayerRow.field_Eb) == 0) {
          return true;
        }
        return false;
    }

    final static int roundUpPowerOfTwo(int param0, int param1) {
        param0--;
        param0 = param0 | param0 >>> 1;
        if (param1 == 1045) {
          param0 = param0 | param0 >>> 2;
          param0 = param0 | param0 >>> 4;
          param0 = param0 | param0 >>> 8;
          param0 = param0 | param0 >>> 16;
          return 1 + param0;
        }
        field_u = (QuickChatCategoryCache) null;
        param0 = param0 | param0 >>> 2;
        param0 = param0 | param0 >>> 4;
        param0 = param0 | param0 >>> 8;
        param0 = param0 | param0 >>> 16;
        return 1 + param0;
    }

    ChessMatchStatsSubmission(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        int fieldTemp$0 = 0;
        try {
          this.field_w = param1;
          this.field_p = param4;
          fieldTemp$0 = QuickChatCacheSupport.field_b;
          QuickChatCacheSupport.field_b = QuickChatCacheSupport.field_b + 1;
          this.field_s = fieldTemp$0 & 65535;
          this.field_v = param2;
          this.field_l = param5;
          this.field_t = param0;
          this.field_o = param6;
          this.field_n = param3;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ak.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_q = new int[12][];
        field_y = new int[12];
        field_x = "<%0> wants to join";
        field_r = new int[12];
        field_k = new int[12];
        field_m = new int[12];
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{0, 1, 14, 15, 5, 26, 3, 16, 4, 13}, 455, 27, 170, 0, 185, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{2, 14, 15, 26, 4, 8}, 455, 27, 190, 1, 185, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{2, 14, 15, 26, 4, 9, 10, 11}, 455, 27, 190, 2, 185, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{32, 35, 11}, 208, 25, 133, 3, 31, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{17, 6}, 440, 27, 410, 4, 200, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{19, 20, 21, 22, 23, 24, 25, 35, 35, 7}, 620, 27, 155, 5, 485, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{17, 7}, 420, 27, 410, 6, 220, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{17, 18}, 540, 27, 170, 7, 50, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{6}, 590, 27, 400, 8, 500, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{30, 28, 29, 27, 31}, 480, 27, 200, 9, 160, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{32, 35, 6}, 208, 25, 133, 10, 31, 27690);
        EmailSyntaxResult.setChessScreenMenuLayout(new int[]{37, 14, 15, 26, 4, 11}, 540, 27, 190, 11, 50, 27690);
    }
}
