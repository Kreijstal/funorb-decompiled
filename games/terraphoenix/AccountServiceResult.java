/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    static int field_h;
    static IntrusiveDeque field_g;
    String message;
    boolean success;
    String[] suggestions;
    int statusCode;
    static String field_f;
    static String field_e;
    boolean field_a;

    public static void clearMouseSupportStatics(byte param0) {
        field_f = null;
        field_e = null;
        field_g = null;
        if (param0 != 122) {
          java.awt.Component var2 = (java.awt.Component) null;
          AccountServiceResult.detachMouseListeners(-110, (java.awt.Component) null);
        }
    }

    final static AccountServiceResult pollAccountCreationResult(int param0) {
        if (AccountRequestState.field_a == IsaacCipher.field_f) {
          throw new IllegalStateException();
        }
        if (param0 != -352) {
          return (AccountServiceResult) null;
        }
        if (DequeCursor.field_b == IsaacCipher.field_f) {
          IsaacCipher.field_f = AccountRequestState.field_a;
          return MidiPcmStream.field_Q;
        }
        return null;
    }

    final static boolean isAsciiLetterOrDigit(int param0, char param1) {
        boolean stackIn_28_0 = false;
        boolean stackIn_50_0 = false;
        boolean stackIn_64_0 = false;
        if (param0 <= 11) {
          field_g = (IntrusiveDeque) null;
          if (48 > param1) {
            if (param1 >= 65 &&
              param1 <= 90) {
              return true;
            }
            if (param1 < 97) {
              return false;
            }
            if (param1 > 122) {
              return false;
            }
            return true;
          }
          if (57 >= param1) {
            return true;
          }
          if (param1 < 65) {
            if (param1 < 97) {
              return false;
            }
            if (param1 <= 122) {
              return true;
            }
            return false;
          }
          if (param1 <= 90) {
            return true;
          }
          stackIn_28_0 = (param1 >= 97) && (param1 <= 122);
          return stackIn_28_0;
        }
        if (48 > param1) {
          if (param1 < 65) {
            if (param1 < 97) {
              return false;
            }
            if (param1 > 122) {
              return false;
            }
            return true;
          }
          if (param1 <= 90) {
            return true;
          }
          stackIn_64_0 = (param1 >= 97) && (param1 <= 122);
          return stackIn_64_0;
        }
        if (57 >= param1) {
          return true;
        }
        if (param1 < 65) {
          if (param1 < 97) {
            return false;
          }
          if (param1 > 122) {
            return false;
          }
          return true;
        }
        if (param1 <= 90) {
          return true;
        }
        stackIn_50_0 = (param1 >= 97) && (param1 <= 122);
        return stackIn_50_0;
    }

    final static int pollClientNoticeInput(boolean param0) {
        int stackIn_31_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        int var7 = 0;
        long var4Lifetime1;
        int var6Lifetime1;
        var7 = Terraphoenix.field_V;
        try {
          var1_int = param0 ? 1 : 0;
          var2 = 0;
          while (DefaultTextWidgetRenderer.pollKeyboardEvent(1)) {
            ClientNoticeSelectionState.field_i.handleVerticalSelectionKey((byte) -87);
            if (ClientNoticeSelectionState.field_i.isClickOrConfirmRequested((byte) -127)) {
              var1_int = 1;
            }
            if (KeyboardState.field_c != 13) {
              continue;
            }
            var2 = 1;
          }
          ClientNoticeSelectionState.field_i.updatePointerSelection(ArchiveLoadRequirement.findNoticeMenuItemAt(-88, MouseWheelInput.field_b, DisplayMode.field_j), 127, ArchiveLoadRequirement.findNoticeMenuItemAt(-110, StartupMeshRenderer.field_c, AccountFormLabels.field_c));
          if (ClientNoticeSelectionState.field_i.isClickOrConfirmRequested((byte) -118)) {
            var1_int = 1;
          }
          boolean decompiledFrameRemainder0 = true;
          var3 = 0;
          if (var1_int != 0 &&
            ClientNoticeSelectionState.field_i.field_h >= 0) {
            var3 = ViewportSizingController.field_l[ClientNoticeSelectionState.field_i.field_h];
            if (var3 == 2) {
              ReflectionCheckRequest.resetMenuAndDialogState(25501);
              decompiledFrameRemainder0 = false;
            }
            else {
              if (var3 == 5) {
                ReflectionCheckRequest.resetMenuAndDialogState(25501);
                decompiledFrameRemainder0 = false;
              }
              else {
                if (var3 == 0 &&
                  MissionDebriefLabels.field_e == 2) {
                  var4 = BrowserCookieSupport.correctedCurrentTimeMillis(1000) - DropTargetWidgetContainer.field_I;
                  var6 = (int)((-var4 + 10999L) / 1000L);
                  if (var6 <= 0) {
                    var3 = 2;
                    ClientScreenState.configureClientNotice(121, true, 5);
                  }
                }
                return var3;
              }
            }
          }
          if ((decompiledFrameRemainder0) && (var2 != 0 &&
            MissionDebriefLabels.field_e != 2)) {
            ReflectionCheckRequest.resetMenuAndDialogState(25501);
          }
          if (var3 == 0 &&
            MissionDebriefLabels.field_e == 2) {
            var4Lifetime1 = BrowserCookieSupport.correctedCurrentTimeMillis(1000) - DropTargetWidgetContainer.field_I;
            var6Lifetime1 = (int)((-var4Lifetime1 + 10999L) / 1000L);
            if (var6Lifetime1 <= 0) {
              var3 = 2;
              ClientScreenState.configureClientNotice(121, true, 5);
            }
          }
          stackIn_31_0 = var3;
          return stackIn_31_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "pd.C(" + param0 + ')');
        }
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    final static void detachMouseListeners(int param0, java.awt.Component param1) {
        param1.removeMouseListener(ClientSharedState.mouseHandler);
        if (param0 > -2) {
          return;
        }
        try {
          param1.removeMouseMotionListener(ClientSharedState.mouseHandler);
          param1.removeFocusListener(ClientSharedState.mouseHandler);
          ArmourAssetsAndSpriteOutlines.field_p = 0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "pd.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = "REC";
        field_f = "HARD MODE UNLOCKED";
        field_g = new IntrusiveDeque();
    }
}
