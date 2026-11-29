/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SliderRenderer implements WidgetRenderer {
    private int field_i;
    static int field_c;
    private int field_b;
    private int field_g;
    private int field_h;
    private int field_e;
    static String field_k;
    private int field_a;
    static BufferedRandomAccessFile[] field_d;
    private BitmapFont field_f;
    static String field_j;

    final static void clearSessionFlags(int param0) {
        ValidatedTextField.field_U = 0;
        if (param0 != -3) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          SliderRenderer.openQuitPage(true, (java.applet.Applet) null);
        }
    }

    public final void paintWidget(boolean param0, int param1, int param2, UiWidget param3, int param4) {
        int var10 = 0;
        UiWidget stackIn_4_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        SliderWidget var12 = null;
        var11 = stellarshard.field_B;
        try {
          if (param3 instanceof SliderWidget) {
            stackIn_4_0 = (UiWidget) (param3);
          } else {
            stackIn_4_0 = null;
          }
          var12 = (SliderWidget) (stackIn_4_0);
          SoftwareRasterizer.fillRectangle(param1 + param3.field_w, param2 + param3.field_k, param3.field_p, param3.field_t, this.field_e);
          if (var12 != null) {
          }
          var7 = param3.field_p - 2 * var12.field_G;
          var8 = var12.field_G + param3.field_w + param1;
          var9 = param3.field_k + param2 + var12.field_I;
          SoftwareRasterizer.drawLine(var8, var9, var8 + var7, var9, this.field_a);
          if (param4 != 4549) {
            SliderRenderer.clearSessionFlags(-24);
          }
          for (var10 = -1 + var12.getTickCount(true); 0 <= var10; var10--) {
            SoftwareRasterizer.fillCircle(var7 * var12.getTickValue((byte) 95, var10) / var12.getSliderMaximum(92) + var8, var9, this.field_h, this.field_g);
          }
          if (null != this.field_f) {
            this.field_f.drawCentred(var12.field_m, var7 / 2 + var8, var9 + this.field_f.field_v + var12.field_I, this.field_i, this.field_b);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("df.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        if (param0 != 11324) {
          field_d = (BufferedRandomAccessFile[]) null;
        }
        field_d = null;
        field_j = null;
    }

    final static void openQuitPage(boolean param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          if (param0) {
            String var3 = (String) null;
            SliderRenderer.setOptionalLoginText(-95, (String) null);
          }
          try {
            var2 = new java.net.URL(param1.getCodeBase(), "quit.ws");
            param1.getAppletContext().showDocument(TextFieldValidator.applyAppletSessionSettingsToUrl(param1, var2, 66), "_top");
          } catch (Exception exception) {
            exception.printStackTrace();
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void setOptionalLoginText(int param0, String param1) {
        try {
          SessionInputState.field_b = param1;
          if (param0 > -93) {
            field_d = (BufferedRandomAccessFile[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "df.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void handleRankingListResponse(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        PendingRankingListRequest var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String[][] var6 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        String var13 = null;
        CipheredBitPacketBuffer var14 = null;
        int var15 = 0;
        CipheredBitPacketBuffer var16 = null;
        int[][] var20 = null;
        int var6_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var12 = stellarshard.field_B;
        try {
          if (param0 > -66) {
            var13 = (String) null;
            SliderRenderer.setOptionalLoginText(31, (String) null);
          }
          var14 = EditableTextField.field_N;
          var16 = var14;
          var2 = var16.readUnsignedByte(4);
          var3 = (PendingRankingListRequest) (RankingRequestState.field_b.beginForward(-97));
          while (var3 != null) {
            if (var2 != var3.field_o) {
              var3 = (PendingRankingListRequest) (RankingRequestState.field_b.nextForward((byte) -48));
              continue;
            }
            break;
          }
          if (var3 == null) {
            IntrusiveDeque.closeGameSocket(-2290);
            return;
          }
          var4 = var16.readUnsignedByte(4);
          if (var4 != 0) {
            SocketArchiveNetworkClient.field_t[0] = ArchiveProvider.field_b;
            var5 = var3.field_t;
            for (var6_int = 1; var4 > var6_int; var6_int++) {
              SocketArchiveNetworkClient.field_t[var6_int] = var14.readString((byte) 93);
            }
            UiWidget.ensureRankingWorkspaceCapacity((byte) -26, var4, var5);
            for (var6_intLifetime1 = 0; var4 > var6_intLifetime1; var6_intLifetime1++) {
              MouseWheelInput.readPackedScoreRow(var16, 12726);
              if (var6_intLifetime1 != 0) {
                DualLinkDeque.appendRankingWorkspaceRow((byte) 79, NetworkGameClient.field_w, SpriteButtonRenderer.field_t, NanoFrameTimer.field_h, FrameTimer.field_b, var6_intLifetime1);
              } else {
                DualLinkDeque.appendRankingWorkspaceRow((byte) 78, NetworkGameClient.field_w, SpriteButtonRenderer.field_t, NanoFrameTimer.field_h, FrameTimer.field_b, var6_intLifetime1);
              }
            }
            BoundedRandomAccessFile.sortAndLimitRankingRows(var5, (byte) 47);
            var6 = new String[2][var5];
            var20 = new int[2][4 * var5];
            var8 = BufferedSocket.field_b;
            var9 = 0;
            var10 = 0;
            while (var9 < var8) {
              var11 = ArchiveLoadingProgress.field_b[var9];
              var6[0][var10] = SocketArchiveNetworkClient.field_t[var11];
              var20[0][var10 * 4] = GuestPlayConfirmationForm.field_B[var11];
              var20[0][4 * var10 + 1] = PcmOutputWorker.field_g[var11];
              var20[0][2 + var10 * 4] = AccountValidationStatus.field_e[var11];
              var20[0][4 * var10 + 3] = ArchiveLoadStep.field_f[var11];
              if (PendingRankingTableRequest.matchesLocalDisplayName(120, SocketArchiveNetworkClient.field_t[var11]) &&
                ArchiveLoadStep.field_f[var11] + PcmOutputWorker.field_g[var11] + AccountValidationStatus.field_e[var11] == 0) {
                var6[0][var10] = null;
                var10--;
              }
              var10++;
              var9++;
            }
            var9Lifetime1 = 0;
            var15 = 0;
            var10Lifetime1 = var15;
            while (var8 > var9Lifetime1) {
              var11Lifetime1 = ArchiveLoadingProgress.field_b[var9Lifetime1 + var5];
              var6[1][var15] = SocketArchiveNetworkClient.field_t[var11Lifetime1];
              var20[1][4 * var15] = GuestPlayConfirmationForm.field_B[var11Lifetime1];
              var20[1][4 * var15 + 1] = PcmOutputWorker.field_g[var11Lifetime1];
              var20[1][4 * var15 + 2] = AccountValidationStatus.field_e[var11Lifetime1];
              var20[1][3 + var15 * 4] = ArchiveLoadStep.field_f[var11Lifetime1];
              if (PendingRankingTableRequest.matchesLocalDisplayName(112, SocketArchiveNetworkClient.field_t[var11Lifetime1]) &&
                0 == PcmOutputWorker.field_g[var11Lifetime1] - (-AccountValidationStatus.field_e[var11Lifetime1] - ArchiveLoadStep.field_f[var11Lifetime1])) {
                var6[1][var15] = null;
                var15--;
              }
              var15++;
              var9Lifetime1++;
            }
            var3.unlink(20);
            return;
          }
          var3.unlink(20);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "df.B(" + param0 + ')');
        }
    }

    SliderRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_i = param1;
          this.field_a = param3;
          this.field_g = param6;
          this.field_f = param0;
          this.field_b = param2;
          this.field_h = param5;
          this.field_e = param4;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "df.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
        field_c = 0;
        field_k = "Fullscreen mode was cancelled after a delay of 10 seconds. If you were unable to accept fullscreen mode during this time, there may be a problem with your configuration. You could try restarting your browser and trying again.";
    }
}
