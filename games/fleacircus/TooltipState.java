/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TooltipState {
    static RgbSprite field_b;
    static String field_c;
    static int field_a;

    final static void updateTooltipState(int param0, String param1) {
        int stackIn_17_0 = 0;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = fleas.field_A ? 1 : 0;
        try {
          EditableTextField.field_S = EditableTextField.field_S + 1;
          if (~RecentAwardUnlock.field_r == param0 &&
            ArchiveIndex.field_a == -1) {
            RecentAwardUnlock.field_r = WeightedLruCache.field_f;
            ArchiveIndex.field_a = LoginCredentials.field_b;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param1 == null) {
            decompiledFrameRemainder0 = (ByteArrayPoolSupport.field_b == null);
          } else {
            decompiledFrameRemainder0 = !(param1.equals(ByteArrayPoolSupport.field_b));
          }
          if (decompiledFrameRemainder0) {
            if (!FadingTooltip.field_w) {
              if (EditableTextField.field_S >= ContentTransitionDialog.field_db) {
                stackIn_17_0 = (LoginRsaModulus.field_b + ContentTransitionDialog.field_db > EditableTextField.field_S) ? 1 : 0;
              } else {
                stackIn_17_0 = 0;
              }
            } else {
              stackIn_17_0 = 0;
            }
            var2_int = stackIn_17_0;
            if (param1 == null) {
              EditableTextField.field_S = 0;
            } else {
              if (FadingTooltip.field_w) {
                EditableTextField.field_S = ContentTransitionDialog.field_db;
              } else {
                if (var2_int == 0) {
                  EditableTextField.field_S = 0;
                } else {
                  EditableTextField.field_S = ContentTransitionDialog.field_db;
                }
              }
            }
            OutlinedTextPainter.field_t = RecentAwardUnlock.field_r;
            DebouncedFieldValidator.field_f = ArchiveIndex.field_a;
            if (param1 == null) {
              if (var2_int != 0) {
                FadingTooltip.field_w = true;
              }
            } else {
              FadingTooltip.field_w = false;
            }
          }
          if (!FadingTooltip.field_w &&
            ContentTransitionDialog.field_db > EditableTextField.field_S &&
            MenuSelectionInput.field_c) {
            OutlinedTextPainter.field_t = RecentAwardUnlock.field_r;
            DebouncedFieldValidator.field_f = ArchiveIndex.field_a;
            EditableTextField.field_S = 0;
          }
          ByteArrayPoolSupport.field_b = param1;
          RecentAwardUnlock.field_r = -1;
          if (FadingTooltip.field_w &&
            NetworkGameClient.field_y == EditableTextField.field_S) {
            FadingTooltip.field_w = false;
            EditableTextField.field_S = 0;
          }
          ArchiveIndex.field_a = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_42_0 = var2;
          stackIn_42_1 = new StringBuilder().append("df.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(')').toString());
        }
    }

    final static void sleepIgnoringInterrupts(int param0, long param1) {
        try {
          try {
            Thread.sleep(param1);
          } catch (InterruptedException interruptedException) {
          }
          int var3 = 17 / ((-52 - param0) / 58);
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -58 % ((param0 + 7) / 47);
        field_b = null;
        field_c = null;
    }

    static int bitwiseXor(int param0, int param1) {
        return param0 ^ param1;
    }

    final static void reloadAppletPage(java.applet.Applet param0, int param1) {
        try {
          String var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          int var3 = 0;
          String var4 = null;
          java.net.URL var5 = null;
          RuntimeException stackIn_9_0 = null;
          StringBuilder stackIn_9_1 = null;
          String stackIn_10_2 = null;
          Throwable decompiledCaughtException = null;
          String var4Lifetime1;
          String var4Lifetime2;
          try {
            try {
              var2 = param0.getDocumentBase().getFile();
              var4 = var2;
              var4Lifetime1 = var2;
              var3 = var2.indexOf('?');
              var4Lifetime2 = "reload.ws";
              if (var3 >= 0) {
                var4Lifetime2 = var4Lifetime2 + var2.substring(var3);
              }
              var5 = new java.net.URL(param0.getCodeBase(), var4Lifetime2);
              param0.getAppletContext().showDocument(MarkerSliderPainter.applySessionOverridesToUrl(param0, var5, param1 ^ -15686), "_self");
              if (param1 == 10245) {
                return;
              }
              TooltipState.clearStaticReferences((byte) 57);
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
            stackIn_9_0 = var2_ref2;
            stackIn_9_1 = new StringBuilder().append("df.E(");
            if (param0 == null) {
              stackIn_10_2 = "null";
            } else {
              stackIn_10_2 = "{...}";
            }
            throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_c = "Enter the name you'd prefer. This is the name displayed to other players.";
    }
}
