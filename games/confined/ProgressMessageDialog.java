/*
 * Decompiled by CFR-JS 0.4.0.
 */
class ProgressMessageDialog extends ContentTransitionDialog implements WidgetActivationListener {
    static ArchiveSourceManager field_vb;
    private boolean field_zb;
    static double field_sb;
    private boolean field_tb;
    static int field_Ab;
    private boolean field_yb;
    private boolean field_ub;
    private StripedProgressWidget field_wb;
    private BitmapFont field_xb;

    final static RgbSprite loadNamedRgbSprite(boolean param0, String param1, String param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        RgbSprite stackIn_2_0 = null;
        RgbSprite stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            stackIn_2_0 = (RgbSprite) null;
            return stackIn_2_0;
          }
          var4_int = param3.getGroupIdByName(-37, param2);
          var5 = param3.getFileIdByName(var4_int, param1, -127);
          stackIn_4_0 = FullscreenNoticeType.loadFirstRgbSpriteById(var4_int, param3, var5, param0);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("dh.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final void showConnectionFailure(byte param0) {
        this.field_wb.setColours(2121792, false, 4210752);
        DialogMessagePane var2 = new DialogMessagePane(this, this.field_xb, CombatAndConnectionResources.field_d);
        if (param0 >= 73) {
          var2.addActionButton(0, NetworkArchiveRequest.field_C, 15);
          this.replaceContent((UiWidget) (var2), (byte) -72);
          return;
        }
    }

    final boolean handleKey(UiWidget param0, byte param1, int param2, char param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 13) {
            var5_int = -48 % ((param1 - 47) / 43);
            stackIn_4_0 = super.handleKey(param0, (byte) -2, param2, param3);
            return stackIn_4_0;
          }
          this.closeDialog(10);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("dh.Q(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void writeHighscoreQueryRequest(int param0, HighscoresRequest param1, int param2) {
        CipherPacketBuffer var3 = CursorNodeHashTable.field_a;
        var3.writeCipheredByte(true, param0);
        var3.writeByte(118, 5);
        var3.writeByte(115, 0);
        var3.writeShort(param1.field_w, 8);
        var3.writeByte(param2 ^ 21840, param1.field_o);
        if (param2 != 21821) {
          return;
        }
        try {
          var3.writeByte(120, param1.field_s);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "dh.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    ProgressMessageDialog(ModalDialogHost param0, BitmapFont param1, String param2, boolean param3, boolean param4) {
        super(param0, new DialogMessagePane((ProgressMessageDialog) null, param1, param2), 77, 10, 10);
        try {
          this.field_xb = param1;
          this.field_yb = false;
          this.field_zb = param3 ? true : false;
          this.field_tb = false;
          this.field_ub = param4 ? true : false;
          this.field_wb = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_wb.field_N = true;
          this.addChild(this.field_wb, 10);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "dh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void showResult(String param0, int param1, boolean param2) {
        boolean stackIn_6_1 = false;
        DialogMessagePane stackIn_11_0 = null;
        int stackIn_11_1 = 0;
        String stackIn_12_2 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        DialogMessagePane var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        DialogMessagePane var6 = null;
        var5 = Confined.field_J ? 1 : 0;
        try {
          if (this.field_tb) {
            return;
          }
          this.field_tb = true;
          stackIn_6_1 = (256 == param1);
          this.field_yb = stackIn_6_1;
          this.field_wb.setColours(8405024, param2, 4210752);
          var6 = new DialogMessagePane(this, this.field_xb, param0);
          var4 = var6;
          if (5 != param1) {
            if (256 == param1) {
              var6.addListenerButton(ArchiveAndAccountStartup.field_a, (WidgetEventListener) (this), false);
            } else {
              stackIn_11_0 = var6;
              stackIn_11_1 = 0;
              if (this.field_zb) {
                stackIn_12_2 = ArchiveAndAccountStartup.field_a;
              } else {
                stackIn_12_2 = GameAppletShell.field_i;
              }
              ((DialogMessagePane) (Object) stackIn_11_0).addActionButton(stackIn_11_1, stackIn_12_2, -1);
            }
          } else {
            var6.addActionButton(0, FullscreenStatusDialog.field_nb, 11);
            var6.addActionButton(0, RememberedLoginMethod.field_c, 17);
          }
          if (3 == param1) {
            var6.addActionButton(0, AccountDiagnosticsAndInterfaceResources.field_d, 7);
          } else {
            if (param1 == 4) {
              var6.addActionButton(0, ClusterMissileShell.field_hb, 8);
            } else {
              if (param1 == 6) {
                var6.addActionButton(0, NetworkArchiveRequest.field_y, 9);
              } else {
                if (param1 == 9) {
                  var6.addListenerButton(EncodedNameLoginCredentials.field_g, (WidgetEventListener) (this), param2);
                }
              }
            }
          }
          this.replaceContent((UiWidget) (var6), (byte) -72);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_26_0 = var4_ref;
          stackIn_26_1 = new StringBuilder().append("dh.E(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void closeDialog(int param0) {
        if (!this.field_H) {
          return;
        }
        if (param0 != 10) {
          return;
        }
        this.field_H = false;
        if (this.field_zb) {
          MouseInput.showLoginFormAfterNotice(2);
          return;
        }
        if (!this.field_ub) {
          return;
        }
        EndgameTunnelEffect.showAccountNameInLoginPanel(-18997);
    }

    public void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, int param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 68) {
            return;
          }
          if (!this.field_yb) {
            DialWidgetRenderer.openAppletRelativePage(EmailLoginCredentials.getActiveApplet(false), 109, "tochangedisplayname.ws");
            return;
          }
          DefaultTextWidgetRenderer.setPendingAccountAction((byte) -119, 3);
          this.closeDialog(10);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("dh.FA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearArchiveIndexLoaderReference(boolean param0) {
        if (param0) {
          HighscoresRequest var2 = (HighscoresRequest) null;
          ProgressMessageDialog.writeHighscoreQueryRequest(-49, (HighscoresRequest) null, 59);
          field_vb = null;
          return;
        }
        field_vb = null;
    }

    static {
    }
}
