/*
 * Decompiled by CFR-JS 0.4.0.
 */
class PanelTextWidgetRenderer extends DefaultTextWidgetRenderer {
    static String field_v;
    static int field_s;
    static RgbSprite field_w;
    static RgbSprite field_t;
    static boolean field_u;

    final static void notifyBrowserResize(int param0, int param1) {
        try {
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          if (param1 != 0) {
            field_v = (String) null;
          }
          try {
            JavaScriptBridge.callWithArguments(BufferedRandomAccessFile.getActiveApplet(param1 - 1), new Object[]{new Integer(param0)}, "resizing", -13730);
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearSharedPanelAssets(int param0) {
        field_v = null;
        if (param0 != -822203935) {
          java.awt.Frame var2 = (java.awt.Frame) null;
          PanelTextWidgetRenderer.exitFullscreenFrame((PlatformTaskDispatcher) null, -34, (java.awt.Frame) null);
        }
        field_t = null;
        field_w = null;
    }

    final static int findSessionOptionAtPoint(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_10_0 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param0 != 2) {
            field_u = true;
          }
          var3_int = 0;
          var4 = AccountRequestIdentifier.field_g;
          while (var3_int < ByteArrayPoolSupport.field_d.length) {
            var5 = FullscreenNoticeType.field_b[var3_int];
            if (0 <= var5) {
              var6 = ResizableModalDialog.measureMenuTextWidth(111, true, ByteArrayPoolSupport.field_d[var3_int]);
              var7 = -(var6 >> 1) + BinarySubmissionAndPickupResources.field_c;
              var4 = var4 + PendingServerRequest.field_l;
              if (ArchiveProvider.containsPointInRectangle(-PendingScoreSubmission.field_l + var7, param2, var6 + (PendingScoreSubmission.field_l << 1), var4, 124, param1, (ProxyAuthenticationRequiredException.field_b << 1) + RasterAndMixerState.field_d)) {
                stackIn_10_0 = var5;
                return stackIn_10_0;
              }
              var4 = var4 + (RasterAndMixerState.field_d + PendingServerRequest.field_l + (ProxyAuthenticationRequiredException.field_b << 1));
            } else {
              var4 = var4 + MouseWheelInput.field_d;
            }
            var3_int++;
          }
          stackIn_14_0 = -1;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var3), "sd.EA(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    PanelTextWidgetRenderer(int param0) {
        this(PendingScoreSubmission.field_s, param0);
    }

    public final void paintWidget(int param0, int param1, int param2, UiWidget param3, boolean param4) {
        try {
          if (param4) {
            DisplayNameSelectionPanel.drawBeveledPanelOutline(param3.field_x, param3.field_s, param3.field_m + param0, param3.field_v + param1, false);
          }
          super.paintWidget(param0, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "sd.B(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    PanelTextWidgetRenderer(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_y, -1, 2147483647, false);
    }

    final static void exitFullscreenFrame(PlatformTaskDispatcher param0, int param1, java.awt.Frame param2) {
        PlatformTask var3 = null;
        int var4 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        java.awt.Frame var5 = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          while (true) {
            var3 = param0.requestFullscreenExit(7, param2);
            while (var3.status == 0) {
              InvasionMissionScript.sleepMillis(10L, (byte) -49);
            }
            if (var3.status != 1) {
              InvasionMissionScript.sleepMillis(100L, (byte) -49);
              continue;
            }
            break;
          }
          param2.setVisible(false);
          param2.dispose();
          if (param1 >= -98) {
            var5 = (java.awt.Frame) null;
            PanelTextWidgetRenderer.exitFullscreenFrame((PlatformTaskDispatcher) null, 120, (java.awt.Frame) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("sd.GA(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    static {
        field_v = "Loading sound effects";
    }
}
