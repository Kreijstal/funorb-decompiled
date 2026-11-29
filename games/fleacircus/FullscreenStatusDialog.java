/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    static java.awt.Font field_bb;
    static PcmSample field_ab;
    static char[] field_db;
    private InteractiveWidget field_cb;

    private final InteractiveWidget createCloseButton(int param0, String param1, WidgetEventListener param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget var6 = null;
        InteractiveWidget stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param1, param2);
          var4.field_p = (ComponentLayout) ((Object) new TintedButtonPainter());
          var5 = -6 + this.field_j;
          this.field_j = this.field_j + 38;
          if (param0 != -28732) {
            var6 = (InteractiveWidget) null;
            this.onWidgetActivated(-90, -88, -85, 85, (InteractiveWidget) null);
          }
          var4.setBounds(15, -16 + (this.field_u - 14), var5, 30, 80);
          this.addChild((UiComponent) (var4), (byte) -43);
          this.refreshLayout(false);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("ic.BA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    private final void closeStatusNotice(int param0) {
        if (param0 != 108) {
          return;
        }
        if (!this.field_G) {
          return;
        }
        this.field_G = false;
    }

    final static void showLoadingProgressDialog(int param0) {
        if (param0 >= -118) {
          return;
        }
        AccountDialogState.field_a.closeAllDialogs(-72);
        if (ProxyAuthenticationRequiredException.field_g != null) {
          AccountDialogState.field_a.showDialog(ProxyAuthenticationRequiredException.field_g, (byte) -35);
          return;
        }
        ProxyAuthenticationRequiredException.field_g = new ProgressDialog(AccountDialogState.field_a, ResourceArchive.field_e);
        AccountDialogState.field_a.showDialog(ProxyAuthenticationRequiredException.field_g, (byte) -35);
    }

    public final void onWidgetActivated(int param0, int param1, int param2, int param3, InteractiveWidget param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 == this.field_cb) {
            this.closeStatusNotice(108);
          }
          if (param3 == 248) {
            return;
          }
          FullscreenStatusDialog.showLoadingProgressDialog(48);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("ic.JA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    FullscreenStatusDialog(ModalDialogHost param0, FullscreenNoticeType param1) {
        super(param0, 200, 150);
        Object var3 = null;
        UiComponent var4 = null;
        Object stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = null;
          if (param1 != TrigonometricLookupTables.field_h) {
            if (param1 == ClientNoticeContent.field_g) {
              this.field_j = this.field_j + 10;
              var3 = HuffmanDecoder.field_c;
              if (PendingControlRequestState.canUseAdaptiveSize(-83)) {
                this.field_j = this.field_j + 20;
                var3 = PcmOutputWorker.field_e;
              }
            } else {
              if (param1 == FleaHorizontalMotionState.field_c) {
                this.field_j = this.field_j + 30;
                var3 = TrigonometricLookupTables.field_a;
              }
            }
          } else {
            var3 = LoadingMessageSupport.field_b;
          }
          var4 = new UiComponent((String) (var3), (WidgetEventListener) null);
          var4.field_u = this.field_u;
          var4.field_j = 80;
          var4.field_z = 50;
          var4.field_y = 0;
          var4.field_p = (ComponentLayout) ((Object) new DefaultTextWidgetRenderer(AccountDialogState.field_c, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(var4, (byte) -102);
          this.field_cb = this.createCloseButton(-28732, RichTextWidget.field_O, (WidgetEventListener) (this));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("ic.<init>(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) (stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public static void discardDeclaredStaticReferences(int param0) {
        field_db = null;
        field_ab = null;
        if (param0 > -79) {
          field_bb = (java.awt.Font) null;
          field_bb = null;
          return;
        }
        field_bb = null;
    }

    final static String getGuestProgressSignInPrompt(int param0, boolean param1, boolean param2, boolean param3) {
        int var4 = 0;
        if (param3) {
          var4 += 4;
        }
        if (param1) {
          var4 += 2;
          if (!param2) {
            if (param0 >= 0) {
              return ArchiveProvider.field_a[var4];
            }
            return (String) null;
          }
          var4++;
          if (param0 >= 0) {
            return ArchiveProvider.field_a[var4];
          }
          return (String) null;
        }
        if (param2) {
          var4++;
          if (param0 >= 0) {
            return ArchiveProvider.field_a[var4];
          }
          return (String) null;
        }
        if (param0 >= 0) {
          return ArchiveProvider.field_a[var4];
        }
        return (String) null;
    }

    static {
        field_db = new char[]{(char)95, (char)97, (char)98, (char)99, (char)100, (char)101, (char)102, (char)103, (char)104, (char)105, (char)106, (char)107, (char)108, (char)109, (char)110, (char)111, (char)112, (char)113, (char)114, (char)115, (char)116, (char)117, (char)118, (char)119, (char)120, (char)121, (char)122, (char)48, (char)49, (char)50, (char)51, (char)52, (char)53, (char)54, (char)55, (char)56, (char)57};
    }
}
