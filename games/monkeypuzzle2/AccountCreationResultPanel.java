/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class AccountCreationResultPanel extends ProgressMessageDialog implements WidgetActivationListener {
    private AccountRegistrationPanel field_jb;
    private boolean field_mb;
    private boolean field_nb;
    static String field_kb;
    static int field_lb;

    AccountCreationResultPanel(ModalDialogHost param0, AccountRegistrationPanel param1) {
        super(param0, IntrusiveDeque.field_c, ArchiveSourceManager.field_j, false, false);
        try {
          this.field_jb = param1;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "jg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void showAccountCreationResult(AccountServiceResult param0, int param1, boolean param2) {
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        DialogMessagePane var5 = null;
        int var6 = 0;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          this.field_mb = true;
          if (param0.success) {
            var4 = IndexedSpriteState.field_h;
          } else {
            if (null == param0.suggestions) {
              var4 = param0.message;
              if (param0.statusCode == 248) {
                if (!param2) {
                  AccountCreationResultPanel.writeStartupMarkerCookie((byte) 100);
                }
                var4 = ClientNoticeTextResources.field_e;
                this.field_nb = true;
              }
            } else {
              var4 = ShortValueWriteRequest.field_l;
              if (null != this.field_jb) {
                this.field_jb.onNameSuggestionsRefreshRequested(param1 ^ 193);
              }
            }
          }
          var5 = new DialogMessagePane((ProgressMessageDialog) (this), IntrusiveDeque.field_c, var4);
          if (param1 != 9) {
            return;
          }
          if (param0.success) {
            if (param0.field_f) {
              this.replaceContent((byte) 54, new RegistrationAgreementPane(this));
              return;
            }
            var5.addListenerButton(0, (WidgetEventListener) (this), QuickChatPhraseDefinition.field_i);
          } else {
            if (!this.field_nb) {
              if (5 == param0.statusCode) {
                var5.addActionButton((byte) -9, 11, NodeHashTableIterator.field_g);
                var5.addActionButton((byte) 119, 17, ValidationStatusIcon.field_L);
              } else {
                var5.addActionButton((byte) -81, -1, ResizableModalDialog.field_E);
              }
            } else {
              var5.addListenerButton(0, (WidgetEventListener) (this), QuickChatPhraseDefinition.field_i);
            }
            if (3 != param0.statusCode) {
              if (param0.statusCode != 6) {
                this.replaceContent((byte) 46, var5);
                return;
              }
              var5.addActionButton((byte) -105, 9, NanoFrameTimer.field_k);
            } else {
              var5.addActionButton((byte) 115, 7, GameApplet.field_m);
            }
          }
          this.replaceContent((byte) 46, var5);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_34_0 = var4_ref;
          stackIn_34_1 = new StringBuilder().append("jg.OB(");
          if (param0 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void showAccountCreationConnectionFailure(byte param0) {
        if (param0 >= 79) {
          this.showAccountCreationResult(SharedInterfaceAssets.createAccountErrorResult(true, ClientNoticeTextResources.field_e, 248), 9, true);
          return;
        }
        field_kb = (String) null;
        this.showAccountCreationResult(SharedInterfaceAssets.createAccountErrorResult(true, ClientNoticeTextResources.field_e, 248), 9, true);
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        if (param0 != -249) {
          field_kb = (String) null;
          field_kb = null;
          return;
        }
        field_kb = null;
    }

    public final void onWidgetActivated(int param0, int param1, int param2, int param3, ButtonWidget param4) {
        if (param3 != 7) {
          ButtonWidget var7 = (ButtonWidget) null;
          this.onWidgetActivated(63, -42, -38, 66, (ButtonWidget) null);
        }
        if (this.field_nb) {
          AppletAndLocalizedTextSupport.showLoginDialogWithOptions((byte) 91, true, false);
          return;
        }
        try {
          SoundCache.showLoginWithRegistrationCredentials(49);
          this.closeDialog((byte) -75);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "jg.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean advanceDialogAnimation(int param0) {
        if (!this.field_z) {
          if (param0 == -23913) {
            return super.advanceDialogAnimation(param0 ^ 0);
          }
          return true;
        }
        if (this.field_mb) {
          if (param0 == -23913) {
            return super.advanceDialogAnimation(param0 ^ 0);
          }
          return true;
        }
        AccountServiceResult var2 = DualLinkNodeDeque.pollAccountCreationResult(param0 + 23913);
        if (var2 == null) {
          if (param0 == -23913) {
            return super.advanceDialogAnimation(param0 ^ 0);
          }
          return true;
        }
        this.showAccountCreationResult(var2, 9, false);
        if (param0 == -23913) {
          return super.advanceDialogAnimation(param0 ^ 0);
        }
        return true;
    }

    final static void initializeLocalizedStartupLabels(int param0, int param1) {
        MonkeyPuzzle2.field_E = HighscoreSubmission.field_h[param1];
        if (param0 == 3860) {
          IntrusiveNode.field_b = AchievementNotificationEntry.field_f[param1];
          KeyboardInputHandler.field_a = EmailFormatValidator.field_o[param1];
          return;
        }
        AccountCreationResultPanel.initializeLocalizedStartupLabels(103, 94);
        IntrusiveNode.field_b = AchievementNotificationEntry.field_f[param1];
        KeyboardInputHandler.field_a = EmailFormatValidator.field_o[param1];
    }

    private final static void writeStartupMarkerCookie(byte param0) {
        if (param0 < 73) {
          field_lb = -14;
          DelayedIncomingPacket.setAppletStartupMarker((byte) 93, WidgetStyleProperties.getActiveApplet(false));
          return;
        }
        DelayedIncomingPacket.setAppletStartupMarker((byte) 93, WidgetStyleProperties.getActiveApplet(false));
    }

    final static int nextIntBelowBound(byte param0, int param1, Random param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param1 <= 0) {
            throw new IllegalArgumentException();
          }
          if (TooltipAndWidgetTheme.hasAtMostOneSetBit(param1, (byte) -15)) {
            stackIn_6_0 = (int)(((long)param2.nextInt() & 4294967295L) * (long)param1 >> 32);
            return stackIn_6_0;
          }
          if (param0 <= 69) {
            stackIn_9_0 = 83;
            return stackIn_9_0;
          }
          var3_int = -(int)(4294967296L % (long)param1) + -2147483648;
          do {
            var4 = param2.nextInt();
          } while (var4 >= var3_int);
          stackIn_13_0 = NanoFrameTimer.floorModPositiveDivisor(-122, param1, var4);
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("jg.MB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    static {
        field_lb = 0;
        field_kb = "You have seen <%0> out of <%1> tips.";
    }
}
