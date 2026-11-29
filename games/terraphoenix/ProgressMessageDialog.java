/*
 * Decompiled by CFR-JS 0.4.0.
 */
class ProgressMessageDialog extends ContentTransitionDialog implements WidgetActivationListener {
    private BitmapFont field_rb;
    static QuickChatMenu field_ob;
    private boolean field_mb;
    private StripedProgressWidget field_kb;
    static String field_hb;
    static LoginMethodCode field_nb;
    private boolean field_qb;
    private boolean field_jb;
    static boolean field_gb;
    static byte[] field_ib;
    private boolean field_lb;
    static String field_pb;

    final void showConnectionFailure(int param0) {
        this.field_kb.setColours(4210752, -7062047, 2121792);
        DialogMessagePane var2 = new DialogMessagePane(this, this.field_rb, field_pb);
        var2.addActionButton(15, ValidatedTextField.field_bb, (byte) 121);
        int var3 = 93 % ((param0 + 44) / 51);
        this.replaceContent(var2, -42);
    }

    final void showResult(boolean param0, String param1, int param2) {
        boolean stackIn_7_1 = false;
        boolean stackIn_10_1 = false;
        DialogMessagePane stackIn_15_0 = null;
        int stackIn_15_1 = 0;
        String stackIn_16_2 = null;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        DialogMessagePane var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        DialogMessagePane var6 = null;
        var5 = Terraphoenix.field_V;
        try {
          if (this.field_lb) {
            return;
          }
          stackIn_7_1 = (param0);
          this.field_lb = stackIn_7_1;
          stackIn_10_1 = (256 == param2);
          this.field_jb = stackIn_10_1;
          this.field_kb.setColours(4210752, -7062047, 8405024);
          var6 = new DialogMessagePane(this, this.field_rb, param1);
          var4 = var6;
          if (param2 != 5) {
            if (param2 == 256) {
              var6.addListenerButton((byte) 23, (WidgetEventListener) (this), HighscoreFilterAndRanking.field_c);
            } else {
              stackIn_15_0 = var6;
              stackIn_15_1 = -1;
              if (this.field_qb) {
                stackIn_16_2 = HighscoreFilterAndRanking.field_c;
              } else {
                stackIn_16_2 = AccountIdentifier.field_b;
              }
              ((DialogMessagePane) (Object) stackIn_15_0).addActionButton(stackIn_15_1, stackIn_16_2, (byte) 70);
            }
          } else {
            var6.addActionButton(11, StatefulWidgetStyle.field_u, (byte) -84);
            var6.addActionButton(17, LoadingProgressState.field_c, (byte) -58);
          }
          if (param2 != 3) {
            if (param2 != 4) {
              if (param2 == 6) {
                var6.addActionButton(9, GrowableIntArray.field_b, (byte) -111);
              } else {
                if (param2 == 9) {
                  var6.addListenerButton((byte) 23, (WidgetEventListener) (this), TextValidationResult.field_c);
                }
              }
            } else {
              var6.addActionButton(8, AccountRegistrationPanel.field_V, (byte) 57);
            }
          } else {
            var6.addActionButton(7, TextNameCredentials.field_i, (byte) -51);
          }
          this.replaceContent(var6, -108);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_30_0 = var4_ref;
          stackIn_30_1 = new StringBuilder().append("si.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param2).append(')').toString());
        }
    }

    public void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = 37 / ((-5 - param4) / 57);
          if (!this.field_jb) {
            ClientOverlayPaneRenderer.openAppletRelativePage((byte) 8, "tochangedisplayname.ws", AppletAndClientServices.getHostApplet(false));
            return;
          }
          NineSliceFrame.setAccountWorkflowState(3, (byte) 1);
          this.closeDialog((byte) -126);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("si.I(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final boolean handleKey(char param0, UiWidget param1, int param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 == 13) {
            this.closeDialog((byte) -126);
            return true;
          }
          if (param2 != 30) {
            ProgressMessageDialog.discardDeclaredStaticReferences(16);
          }
          stackIn_6_0 = super.handleKey(param0, param1, 30, param3);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("si.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void queueAlternateLoginAction(int param0) {
        NineSliceFrame.setAccountWorkflowState(17, (byte) 1);
        if (param0 > -54) {
          field_gb = false;
        }
    }

    public static void discardDeclaredStaticReferences(int param0) {
        field_ob = null;
        field_hb = null;
        field_nb = null;
        if (param0 == 8) {
          field_pb = null;
          field_ib = null;
          return;
        }
        field_ob = (QuickChatMenu) null;
        field_pb = null;
        field_ib = null;
    }

    final static boolean hasOpenAccountDialog(int param0) {
        if (param0 != 10) {
          field_nb = (LoginMethodCode) null;
          if (null == RegistrationAgreementPane.field_J) {
            return false;
          }
          if (null != RegistrationAgreementPane.field_J.getTopOpenDialog(true)) {
            return true;
          }
          return false;
        }
        if (null == RegistrationAgreementPane.field_J) {
          return false;
        }
        if (null != RegistrationAgreementPane.field_J.getTopOpenDialog(true)) {
          return true;
        }
        return false;
    }

    ProgressMessageDialog(ModalDialogHost param0, BitmapFont param1, String param2, boolean param3, boolean param4) {
        super(param0, new DialogMessagePane((ProgressMessageDialog) null, param1, param2), 77, 10, 10);
        try {
          this.field_qb = param3 ? true : false;
          this.field_jb = false;
          this.field_mb = param4 ? true : false;
          this.field_lb = false;
          this.field_rb = param1;
          this.field_kb = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_kb.field_P = true;
          this.addChild((byte) 95, this.field_kb);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "si.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void onCountryListResponse(String param0, int param1) {
        try {
          if (param1 != 3) {
            ProgressMessageDialog.discardDeclaredStaticReferences(13);
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "si.N(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void closeDialog(byte param0) {
        if (!this.field_J) {
          return;
        }
        this.field_J = false;
        if (!this.field_qb) {
          if (!this.field_mb) {
            if (param0 != -126) {
              this.field_jb = false;
              return;
            }
            return;
          }
          AlphaWidgetContainer.showLoginFormWithPendingName((byte) -124);
          if (param0 != -126) {
            this.field_jb = false;
            return;
          }
          return;
        }
        HighscoreQuery.showLoginFormWithSavedName(25);
        if (param0 == -126) {
          return;
        }
        this.field_jb = false;
    }

    static {
        field_nb = new LoginMethodCode(0);
        field_ib = null;
        field_pb = "Connection restored.";
    }
}
