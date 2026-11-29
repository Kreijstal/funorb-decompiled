/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    private int field_I;
    private FieldValidator field_X;
    static IndexedSprite[] field_W;
    static IndexedSprite[] field_U;

    public static void clearTextFieldSpriteStatics(int param0) {
        field_U = null;
        if (param0 != -1) {
          ValidatedTextField.pollClientNoticeAction((byte) 59);
        }
        field_W = null;
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    public final FieldValidator getFieldValidator(byte param0) {
        int var2 = 90 % ((param0 + 80) / 39);
        return this.field_X;
    }

    final void setFieldValidator(FieldValidator param0, byte param1) {
        if (param1 != -57) {
          return;
        }
        try {
          this.field_X = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "qg.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static int pollClientNoticeAction(byte param0) {
        int stackIn_28_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        int var7 = 0;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var1_int = 0;
          var2 = 0;
          while (ClientFrameQueues.pollKeyboardEvent(46)) {
            ViewportSizingController.field_k.handleVerticalNavigation(param0 - 5);
            if (ViewportSizingController.field_k.isClickOrConfirmRequested((byte) -82)) {
              var1_int = 1;
            }
            if (AchievementArtwork.field_c != 13) {
              continue;
            }
            var2 = 1;
          }
          ViewportSizingController.field_k.updatePointerSelection(0, ValidatedTextField.findOverlayActionAtPointer(ClientPreferencesSupport.field_g, (byte) -112, ParticleTrail.field_c), ValidatedTextField.findOverlayActionAtPointer(RegistrationAgreementPane.field_R, (byte) -112, FullscreenStatusDialog.field_gb));
          if (ViewportSizingController.field_k.isClickOrConfirmRequested((byte) -82)) {
            var1_int = 1;
          }
          var3 = 0;
          if (var1_int != 0 &&
            ViewportSizingController.field_k.field_f >= 0) {
            var3 = TextLineMetrics.field_g[ViewportSizingController.field_k.field_f];
            if (var3 == 2 ||
              5 == var3) {
              StatefulWidgetStyle.resetMenuAndDialogState(3);
            }
          } else {
            if (var2 != 0 &&
              NodeHashTableIterator.field_g != 2) {
              StatefulWidgetStyle.resetMenuAndDialogState(3);
            }
          }
          if (param0 != 46) {
            field_U = (IndexedSprite[]) null;
          }
          if (var3 == 0 &&
            2 == NodeHashTableIterator.field_g) {
            var4 = -GameSoundArchive.field_d + InterfaceThemeAndRosterSupport.correctedCurrentTimeMillis(false);
            var6 = (int)((-var4 + 10999L) / 1000L);
            if (0 >= var6) {
              var3 = 2;
              DropTargetWidgetContainer.showClientPopupMenu((byte) 49, true, 5);
            }
          }
          stackIn_28_0 = var3;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "qg.B(" + param0 + ')');
        }
    }

    final static CoverageBitmapFont loadNamedBitmapFont(ResourceArchive param0, String param1, String param2, ResourceArchive param3, int param4) {
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        CoverageBitmapFont stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6 = -127 / ((param4 - 40) / 53);
          var5_int = param3.getGroupIdByName(param2, (byte) -104);
          var7 = param3.getFileIdByName((byte) -66, param1, var5_int);
          stackIn_1_0 = IterableNodeHashTable.loadBitmapFontById(var7, param3, var5_int, param0, 65245);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("qg.E(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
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
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void submitAccountCredentials(boolean param0, String param1, String param2, byte param3) {
        try {
          IntHashTable.field_c = param1;
          RadialSelectorWidget.field_K = param2;
          if (param3 != -11) {
            ResourceArchive var5 = (ResourceArchive) null;
            ValidatedTextField.formatArchiveGroupLoadingProgress((String) null, (String) null, 112, (String) null, (ResourceArchive) null);
          }
          CheckboxWidget.showAccountDialog(LevelSession.field_Y, param0, (byte) 77);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "qg.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static int findOverlayActionAtPointer(int param0, byte param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_7_0 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var3_int = 0;
          var4 = NameSuggestionsPanel.field_N;
          while (var3_int < AppletSessionSupport.field_f.length) {
            var5 = DialPainter.field_a[var3_int];
            if (0 > var5) {
              var4 = var4 + StartupPresentation.field_g;
            } else {
              var6 = LoginCredentials.measureMenuTextWidth(AppletSessionSupport.field_f[var3_int], true, true);
              var4 = var4 + MusicPatch.field_h;
              var7 = -(var6 >> 1) + KeyboardAndHudState.field_f;
              if (AgeValidator.containsPointInRectangle((SecondaryNodeDeque.field_d << 1) + var6, (byte) -108, EmailFormatValidator.field_p + (LoginPanel.field_N << 1), var4, var7 - SecondaryNodeDeque.field_d, param0, param2)) {
                stackIn_7_0 = var5;
                return stackIn_7_0;
              }
              var4 = var4 + (EmailFormatValidator.field_p + MusicPatch.field_h + (LoginPanel.field_N << 1));
            }
            var3_int++;
          }
          if (param1 != -112) {
            field_W = (IndexedSprite[]) null;
          }
          stackIn_14_0 = -1;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var3), "qg.F(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static AccountServiceResult pollAccountCreationResult(int param0) {
        if (TextHotspotBounds.field_q == DequeWidgetContainer.field_D) {
          throw new IllegalStateException();
        }
        if (param0 != 19860) {
          return (AccountServiceResult) null;
        }
        if (TextHotspotBounds.field_q != ViewportSizingController.field_u) {
          return null;
        }
        TextHotspotBounds.field_q = DequeWidgetContainer.field_D;
        return MenuArtworkSupport.field_d;
    }

    final static void readPackedRankingRow(PacketBuffer param0, byte param1) {
        int var2_int = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        try {
          DisplayNameSelectionPanel.field_K = param0.readUnsignedShort(-788751192) << 5;
          var2_int = param0.readUnsignedByte(31760);
          DisplayNameSelectionPanel.field_K = DisplayNameSelectionPanel.field_K + (var2_int >> 3);
          DisplayNameValidation.field_b = (7 & var2_int) << 18;
          DisplayNameValidation.field_b = DisplayNameValidation.field_b + (param0.readUnsignedShort(-788751192) << 2);
          var2_intLifetime1 = param0.readUnsignedByte(31760);
          GuestSessionSupport.field_d = (63 & var2_intLifetime1) << 15;
          DisplayNameValidation.field_b = DisplayNameValidation.field_b + (var2_intLifetime1 >> 6);
          GuestSessionSupport.field_d = GuestSessionSupport.field_d + (param0.readUnsignedByte(31760) << 7);
          var2_intLifetime2 = param0.readUnsignedByte(31760);
          GuestSessionSupport.field_d = GuestSessionSupport.field_d + (var2_intLifetime2 >> 1);
          if (param1 <= 51) {
            field_W = (IndexedSprite[]) null;
          }
          LevelSession.field_e = var2_intLifetime2 << 16 & 65536;
          LevelSession.field_e = LevelSession.field_e + param0.readUnsignedShort(-788751192);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "qg.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void updatePointer(UiWidget param0, int param1, int param2, byte param3) {
        try {
          super.updatePointer(param0, param1, param2, (byte) -128);
          this.field_I = -param1 - this.field_o + ParticleTrail.field_c;
          if (param3 > -127) {
            FieldValidator var6 = (FieldValidator) null;
            this.setFieldValidator((FieldValidator) null, (byte) -8);
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "qg.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static String formatArchiveGroupLoadingProgress(String param0, String param1, int param2, String param3, ResourceArchive param4) {
        RuntimeException var5 = null;
        String stackIn_2_0 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != 34) {
            stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          if (param4.ensureIndexLoaded(0)) {
            stackIn_7_0 = param1 + " - " + param4.getGroupLoadPercentByName(10461, param3) + "%";
            return stackIn_7_0;
          }
          stackIn_5_0 = (String) (param0);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("qg.MA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param4 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static EmailValidationError validateEmailLocalPart(byte param0, String param1) {
        EmailValidationError stackIn_6_0 = null;
        EmailValidationError stackIn_10_0 = null;
        EmailValidationError stackIn_16_0 = null;
        int stackIn_24_0 = 0;
        EmailValidationError stackIn_29_0 = null;
        EmailValidationError stackIn_42_0 = null;
        EmailValidationError stackIn_47_0 = null;
        RuntimeException stackIn_53_0 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param0 <= 66) {
            field_U = (IndexedSprite[]) null;
          }
          var2_int = param1.length();
          if (var2_int == 0) {
            stackIn_6_0 = OutgoingClientTraffic.field_e;
            return stackIn_6_0;
          }
          if (var2_int > 64) {
            stackIn_10_0 = StartupMeshMaterial.field_f;
            return stackIn_10_0;
          }
          if (param1.charAt(0) == 34) {
            if (param1.charAt(var2_int - 1) != 34) {
              stackIn_16_0 = LabeledWidgetContainer.field_H;
              return stackIn_16_0;
            }
            var3 = 0;
            for (var4 = 1; var2_int - 1 > var4; var4++) {
              var5 = param1.charAt(var4);
              if (var5 != 92) {
                if (var5 == 34 &&
                  var3 == 0) {
                  stackIn_29_0 = LabeledWidgetContainer.field_H;
                  return stackIn_29_0;
                }
                var3 = 0;
              } else {
                stackIn_24_0 = (var3 != 0) ? 0 : 1;
                var3 = stackIn_24_0;
              }
            }
            return null;
          }
          var3Lifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < var2_int; var4Lifetime1++) {
            boolean decompiledFrameRemainder0 = true;
            var5Lifetime1 = param1.charAt(var4Lifetime1);
            if (46 == var5Lifetime1) {
              if (var4Lifetime1 != 0 &&
                var2_int - 1 != var4Lifetime1 &&
                var3Lifetime1 == 0) {
                var3Lifetime1 = 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                stackIn_42_0 = LabeledWidgetContainer.field_H;
                return stackIn_42_0;
              }
            }
            if (decompiledFrameRemainder0) {
              if (FrameTimer.field_b.indexOf(var5Lifetime1) == -1) {
                stackIn_47_0 = LabeledWidgetContainer.field_H;
                return stackIn_47_0;
              }
              var3Lifetime1 = 0;
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_53_0 = var2;
          stackIn_53_1 = new StringBuilder().append("qg.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_53_0), ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(')').toString());
        }
    }

    final static int getMouseIdleTicks(int param0) {
        if (param0 != 12484) {
          field_W = (IndexedSprite[]) null;
        }
        return ClientFrameQueues.field_e;
    }

    final void notifyTextChanged(byte param0) {
        super.notifyTextChanged((byte) 103);
        if (this.field_X != null) {
          this.field_X.recordInputChange((byte) 87);
        }
        int var2 = -108 % ((param0 - 35) / 33);
    }

    final String getTooltipText(int param0) {
        if (!this.field_n) {
          return null;
        }
        if (this.field_v == null) {
          return null;
        }
        GuestSessionSupport.setTooltipAnchor(26500, ClientPreferencesSupport.field_g, this.field_w - this.field_I + ParticleTrail.field_c);
        if (param0 >= -39) {
          String var3 = (String) null;
          ValidatedTextField.submitAccountCredentials(false, (String) null, (String) null, (byte) 23);
        }
        return this.field_v;
    }

    static {
    }
}
