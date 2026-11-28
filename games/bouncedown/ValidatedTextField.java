/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    static int field_O;
    private FieldValidator field_N;
    private int field_M;

    final String getTooltipText(int param0) {
        if (param0 != 0) {
          UiWidget var3 = (UiWidget) null;
          this.updatePointer(57, 60, -66, (UiWidget) null);
          if (!this.field_g) {
            return null;
          }
          if (null != this.field_q) {
            StripedProgressWidget.setTooltipAnchor(DialogMessagePane.field_C - (this.field_M - this.field_k), true, StripedProgressWidget.field_y);
            return this.field_q;
          }
          return null;
        }
        if (!this.field_g) {
          return null;
        }
        if (null != this.field_q) {
          StripedProgressWidget.setTooltipAnchor(DialogMessagePane.field_C - (this.field_M - this.field_k), true, StripedProgressWidget.field_y);
          return this.field_q;
        }
        return null;
    }

    final void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        try {
          super.updatePointer(param0 ^ 0, param1, param2, param3);
          if (param0 != -1) {
            field_O = 53;
          }
          this.field_M = -param1 + (DialogMessagePane.field_C - this.field_r);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ti.P(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final void setFieldValidator(FieldValidator param0, boolean param1) {
        try {
          if (!param1) {
            String var4 = (String) null;
            ValidatedTextField.reportClientError((Throwable) null, (byte) 122, (String) null);
          }
          this.field_N = param0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ti.N(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void notifyTextChanged(byte param0) {
        super.notifyTextChanged(param0);
        if (null != this.field_N) {
          this.field_N.recordInputChange((byte) 115);
        }
    }

    final static void reportClientError(Throwable param0, byte param1, String param2) {
        try {
          PlatformTaskDispatcher stackIn_15_0;
          java.net.URL stackIn_15_1;
          java.net.URL stackIn_15_2;
          java.net.URL stackIn_15_3;
          StringBuilder stackIn_15_4;
          java.net.URL stackIn_16_1;
          java.net.URL stackIn_16_2;
          String stackIn_16_5;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          DataInputStream var5 = null;
          int var6 = 0;
          String var7 = null;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          var6 = Bounce.field_N;
          try {
            var3 = "";
            if (param0 != null) {
              var3 = HuffmanDecoder.formatCompactStackTrace((byte) -114, param0);
            }
            if (param2 != null) {
              if (param0 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param2;
            }
            if (param1 != 100) {
              return;
            }
            AccountServiceResponseHandler.printClientError(param1 ^ 0, var3);
            var7 = SingleChildWidgetContainer.replaceAllLiteralText(param1 - 57, ":", "%3a", var3);
            var8 = SingleChildWidgetContainer.replaceAllLiteralText(15, "@", "%40", var7);
            var9 = SingleChildWidgetContainer.replaceAllLiteralText(88, "&", "%26", var8);
            var10 = SingleChildWidgetContainer.replaceAllLiteralText(param1 ^ 48, "#", "%23", var9);
            if (ResourceArchive.field_j == null) {
              return;
            }
            stackIn_15_0 = ByteArrayPoolSupport.field_a;
            stackIn_15_1 = null;
            stackIn_15_2 = null;
            stackIn_15_3 = ResourceArchive.field_j.getCodeBase();
            stackIn_15_4 = new StringBuilder().append("clienterror.ws?c=").append(NameSuggestionsPanel.field_E).append("&u=");
            if (AchievementSubmission.field_m != null) {
              stackIn_16_1 = null;
              stackIn_16_2 = null;
              stackIn_16_5 = AchievementSubmission.field_m;
            } else {
              stackIn_16_1 = null;
              stackIn_16_2 = null;
              stackIn_16_5 = "" + TextFieldValidator.field_h;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_15_0).requestUrlStream(new java.net.URL(stackIn_15_3, ((StringBuilder) (Object) stackIn_15_4).append(stackIn_16_5).append("&v1=").append(PlatformTaskDispatcher.field_r).append("&v2=").append(PlatformTaskDispatcher.field_d).append("&e=").append(var10).toString()), false);
            while (0 == var4.status) {
              SecondaryNodeDeque.sleepMillis(1L, 19406);
            }
            if (1 != var4.status) {
              return;
            }
            var5 = (DataInputStream) (var4.result);
            var5.read();
            var5.close();
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void drawLeaderboardMenu(int param0) {
        int var3 = 0;
        int stackIn_20_0 = 0;
        String stackIn_26_0 = null;
        int stackIn_30_0 = 0;
        String stackIn_36_0 = null;
        NineSliceSprite stackIn_47_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        long var3_long = 0L;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        NineSliceSprite var9 = null;
        int var10 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = Bounce.field_N;
        try {
          var1_int = LoginCredentialsFactory.field_a;
          if (param0 != 6) {
            return;
          }
          var2 = 0;
          if (QuickChatPhraseDefinition.field_u == 2) {
            var3_long = ClientClock.correctedCurrentTimeMillis(-23) - KeyDisplayNames.field_a;
            var2 = (int)((10999L - var3_long) / 1000L);
            if (0 > var2) {
              var2 = 0;
            }
          }
          for (var3 = 0; DropTargetWidgetContainer.field_E.length > var3; var3++) {
            var4 = IterableNodeHashTable.field_a[var3];
            if (var4 < 0) {
              var5 = IntrusiveDeque.field_a;
            } else {
              if (var4 != LeaderboardMenuState.field_f.field_b) {
                var5 = DirectByteStorage.field_f;
              } else {
                var5 = AppletNavigation.field_c;
              }
            }
            var6 = DropTargetWidgetContainer.field_E[var3];
            if (QuickChatPhraseDefinition.field_u == 2 &&
              var2 == 1) {
              if (StrongCacheEntry.field_r.length > RegistrationAgreementPane.field_E.length) {
                stackIn_20_0 = StrongCacheEntry.field_r.length;
              } else {
                stackIn_20_0 = RegistrationAgreementPane.field_E.length;
              }
              var7 = stackIn_20_0;
              if (6 <= var3 &&
                var3 < var7 + 6) {
                if (RegistrationAgreementPane.field_E.length + (var3 - 6 - var7) < 0) {
                  stackIn_26_0 = "";
                } else {
                  stackIn_26_0 = RegistrationAgreementPane.field_E[-var7 + (var3 - 6 + RegistrationAgreementPane.field_E.length)];
                }
                var6 = stackIn_26_0;
              }
              if (StripedProgressWidget.field_E.length >= FlatCheckboxStyle.field_k.length) {
                stackIn_30_0 = StripedProgressWidget.field_E.length;
              } else {
                stackIn_30_0 = FlatCheckboxStyle.field_k.length;
              }
              var8 = stackIn_30_0;
              if (var3 >= 7 + var7 &&
                var3 < var8 + (var7 + 7)) {
                if (var3 - 7 - var7 < StripedProgressWidget.field_E.length) {
                  stackIn_36_0 = StripedProgressWidget.field_E[-7 + var3 - var7];
                } else {
                  stackIn_36_0 = "";
                }
                var6 = stackIn_36_0;
              }
            }
            if (-2 == var4) {
              var6 = Integer.toString(var2);
            }
            var7Lifetime1 = SectorCacheStore.measureMenuTextWidth(!(var4 < 0), var6, true);
            var8Lifetime1 = LoginMenuResources.field_h - (var7Lifetime1 >> 1);
            if (var4 >= 0) {
              var1_int = var1_int + SoftwareMeshFaceRenderer.field_a;
              if (LeaderboardMenuState.field_f.field_b != var4) {
                stackIn_47_0 = MarkerSliderWidget.field_F;
              } else {
                stackIn_47_0 = KeyboardListenerBinding.field_a;
              }
              var9 = stackIn_47_0;
              if (var9 != null) {
                var9.drawNineSlice(var1_int, -GameClient.field_z + var8Lifetime1, (GameClient.field_z << 1) + var7Lifetime1, param0 ^ -21909, (ConfirmedEmailAvailabilityValidator.field_m << 1) + ViewportSizingController.field_j);
              }
              var1_int = var1_int + ConfirmedEmailAvailabilityValidator.field_m;
            }
            if (var4 < 0) {
              EditableTextField.field_E.drawString(var6, var8Lifetime1, FullscreenCanvasFactory.field_b + var1_int, var5, -1);
              var1_int = var1_int + GuestPlayConfirmationForm.field_D;
            } else {
              TaggedServerDataRequest.field_h.drawString(var6, var8Lifetime1, TextLayout.field_d + var1_int, var5, -1);
              var1_int = var1_int + (ConfirmedEmailAvailabilityValidator.field_m + SoftwareMeshFaceRenderer.field_a + ViewportSizingController.field_j);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1), "ti.Q(" + param0 + ')');
        }
    }

    public final FieldValidator getFieldValidator(boolean param0) {
        if (!param0) {
          return (FieldValidator) null;
        }
        return this.field_N;
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    final static void setMenuTextColors(int param0, int param1, int param2, byte param3) {
        IntrusiveDeque.field_a = param2;
        DirectByteStorage.field_f = param0;
        AppletNavigation.field_c = param1;
        if (param3 != 102) {
          field_O = 92;
        }
    }

    static {
    }
}
