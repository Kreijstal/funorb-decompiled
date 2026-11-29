/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationResultPanel extends ProgressMessageDialog implements WidgetActivationListener {
    private boolean field_gb;
    private boolean field_hb;
    private AccountRegistrationPanel field_ib;

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, LoginPanel.field_E, ConstantColorTextureOperation.field_y, false, false);
        try {
          this.field_ib = param1;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "nm.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(byte param0, InteractiveWidget param1, int param2, int param3, int param4) {
        if (param0 >= -85) {
          InteractiveWidget var7 = (InteractiveWidget) null;
          this.onWidgetActivated((byte) 95, (InteractiveWidget) null, 85, -55, 97);
        }
        if (this.field_gb) {
          InvertTextureOperation.openLoginFormWithOptions(false, (byte) 126, true);
          return;
        }
        try {
          ViewportSizingController.showAccountRetryMessage(-103);
          this.closeDialog(true);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "nm.NA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void showAccountCreationConnectionFailure(int param0) {
        if (param0 != 11) {
          return;
        }
        this.showAccountCreationResult(true, ArchiveConnectionSupport.createAccountErrorResult(248, ClippedEllipseRasterizer.field_a, -1), (byte) -117);
    }

    final boolean advanceDialogAnimation(int param0) {
        AccountServiceResult var3 = null;
        AccountServiceResult var3Lifetime1;
        AccountServiceResult var3Lifetime2;
        AccountServiceResult var3Lifetime3;
        if (!this.field_D) {
          if (param0 == -7) {
            return super.advanceDialogAnimation(-7);
          }
          var3 = (AccountServiceResult) null;
          this.showAccountCreationResult(true, (AccountServiceResult) null, (byte) 100);
          return super.advanceDialogAnimation(-7);
        }
        if (this.field_hb) {
          if (param0 == -7) {
            return super.advanceDialogAnimation(-7);
          }
          var3Lifetime1 = (AccountServiceResult) null;
          this.showAccountCreationResult(true, (AccountServiceResult) null, (byte) 100);
          return super.advanceDialogAnimation(-7);
        }
        AccountServiceResult var2 = ClientPresentationSupport.pollAccountCreationResult(false);
        if (var2 == null) {
          if (param0 == -7) {
            return super.advanceDialogAnimation(-7);
          }
          var3Lifetime2 = (AccountServiceResult) null;
          this.showAccountCreationResult(true, (AccountServiceResult) null, (byte) 100);
          return super.advanceDialogAnimation(-7);
        }
        this.showAccountCreationResult(false, var2, (byte) -110);
        if (param0 == -7) {
          return super.advanceDialogAnimation(-7);
        }
        var3Lifetime3 = (AccountServiceResult) null;
        this.showAccountCreationResult(true, (AccountServiceResult) null, (byte) 100);
        return super.advanceDialogAnimation(-7);
    }

    private final void showAccountCreationResult(boolean param0, AccountServiceResult param1, byte param2) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        DialogMessagePane var5 = null;
        int var6 = 0;
        var6 = Torquing.field_u;
        try {
          this.field_hb = true;
          if (param1.success) {
            var4 = CacheEntry.field_q;
          } else {
            if (null != param1.suggestions) {
              var4 = ShapeRasterTextureOperation.field_u;
              if (null != this.field_ib) {
                this.field_ib.onNameSuggestionsRefreshRequested((byte) 121);
              }
            } else {
              var4 = param1.message;
              if (param1.statusCode == 248) {
                if (param0) {
                  this.field_gb = true;
                  var4 = ClippedEllipseRasterizer.field_a;
                } else {
                  LoginRequestBuilder.setAccountFormAppletMarker((byte) 57);
                  this.field_gb = true;
                  var4 = ClippedEllipseRasterizer.field_a;
                }
              }
            }
          }
          var5 = new DialogMessagePane((ProgressMessageDialog) (this), LoginPanel.field_E, var4);
          if (param2 >= -102) {
            this.field_ib = (AccountRegistrationPanel) null;
          }
          if (param1.success) {
            if (param1.field_g) {
              this.replaceContent(new RegistrationAgreementPane(this), 33);
              return;
            }
            var5.addListenerButton(0, ClientMusicState.field_d, (WidgetEventListener) (this));
          } else {
            if (!this.field_gb) {
              if (param1.statusCode == 5) {
                var5.addActionButton(DelayedPcmStream.field_n, 5177, 11);
                var5.addActionButton(PolygonShadowCaster.field_q, 5177, 17);
              } else {
                var5.addActionButton(CubicCurveRasterizer.field_a, 5177, -1);
              }
            } else {
              var5.addListenerButton(0, ClientMusicState.field_d, (WidgetEventListener) (this));
            }
            if (param1.statusCode != 3) {
              if (param1.statusCode == 6) {
                var5.addActionButton(PolygonShadowCaster.field_u, 5177, 9);
              }
            } else {
              var5.addActionButton(DialogHostState.field_b, 5177, 7);
            }
          }
          this.replaceContent(var5, 33);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_31_0 = var4_ref;
          stackIn_31_1 = new StringBuilder().append("nm.WA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(')').toString());
        }
    }

    static {
    }
}
