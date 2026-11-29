/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingHighscoreSubmission extends IntrusiveNode {
    int field_q;
    int field_n;
    int field_i;
    int field_p;
    int field_l;
    int[] field_o;
    int field_k;
    long field_j;
    static int field_m;
    int field_r;

    final static boolean sortsAfterContact(boolean param0, SocialContactEntry param1, SocialContactEntry param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          var3_int = -param1.field_R + param2.field_R;
          if (!param0) {
            return false;
          }
          if (BitPacketBuffer.field_q != param2.field_ib) {
            if (param2.field_ib == null) {
              var3_int += 200;
            }
          } else {
            var3_int -= 200;
          }
          if (BitPacketBuffer.field_q != param1.field_ib) {
            if (param1.field_ib == null) {
              var3_int -= 200;
            }
          } else {
            var3_int += 200;
          }
          return !(0 >= var3_int);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_19_0 = var3;
          stackIn_19_1 = new StringBuilder().append("aj.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final static String readSessionCookiePacketValue(byte param0) {
        if (param0 != 107) {
          field_m = 13;
          return HyperlinkRenderer.field_a.readString(0);
        }
        return HyperlinkRenderer.field_a.readString(0);
    }

    final static void updateTooltipState(byte param0, String param1) {
        int stackIn_19_0 = 0;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = TrackController.field_F ? 1 : 0;
        try {
          ModalDialogHost.field_H = ModalDialogHost.field_H + 1;
          if (param0 >= -117) {
            field_m = -86;
          }
          if (-1 == AccountNameValidationResult.field_c &&
            PendingProgressQuery.field_l == -1) {
            PendingProgressQuery.field_l = MouseYAndWeekdayNames.mouseY;
            AccountNameValidationResult.field_c = MouseXAndInputSupport.mouseX;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param1 != null) {
            decompiledFrameRemainder0 = !(param1.equals(ClientException.field_f));
          } else {
            decompiledFrameRemainder0 = (ClientException.field_f == null);
          }
          if (decompiledFrameRemainder0) {
            if (!MenuSelectionState.field_j) {
              if (ModalDialogHost.field_H >= GameScreenState.field_d) {
                stackIn_19_0 = (PendingReflectionCheck.field_r + GameScreenState.field_d > ModalDialogHost.field_H) ? 1 : 0;
              } else {
                stackIn_19_0 = 0;
              }
            } else {
              stackIn_19_0 = 0;
            }
            var2_int = stackIn_19_0;
            if (param1 == null) {
              ModalDialogHost.field_H = 0;
            } else {
              if (MenuSelectionState.field_j) {
                ModalDialogHost.field_H = GameScreenState.field_d;
              } else {
                if (var2_int == 0) {
                  ModalDialogHost.field_H = 0;
                } else {
                  ModalDialogHost.field_H = GameScreenState.field_d;
                }
              }
            }
            field_m = PendingProgressQuery.field_l;
            if (param1 != null) {
              MenuSelectionState.field_j = false;
            } else {
              if (var2_int != 0) {
                MenuSelectionState.field_j = true;
              }
            }
            CanvasInputAndProgressSupport.field_j = AccountNameValidationResult.field_c;
          }
          ClientException.field_f = param1;
          if (!MenuSelectionState.field_j &&
            GameScreenState.field_d > ModalDialogHost.field_H &&
            GameScreen.mouseMoved) {
            CanvasInputAndProgressSupport.field_j = AccountNameValidationResult.field_c;
            ModalDialogHost.field_H = 0;
            field_m = PendingProgressQuery.field_l;
          }
          PendingProgressQuery.field_l = -1;
          AccountNameValidationResult.field_c = -1;
          if (MenuSelectionState.field_j &&
            ModalDialogHost.field_H == GameScreenState.field_f) {
            ModalDialogHost.field_H = 0;
            MenuSelectionState.field_j = false;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_42_0 = var2;
          stackIn_42_1 = new StringBuilder().append("aj.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(')').toString());
        }
    }

    PendingHighscoreSubmission(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        int fieldTemp$0 = 0;
        try {
          fieldTemp$0 = BitPacketBuffer.field_o;
          BitPacketBuffer.field_o = BitPacketBuffer.field_o + 1;
          this.field_q = fieldTemp$0 & 65535;
          this.field_i = param5;
          this.field_k = param3;
          this.field_l = param4;
          this.field_p = param0;
          this.field_r = param2;
          this.field_n = param1;
          this.field_o = param6;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "aj.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_m = -1;
    }
}
