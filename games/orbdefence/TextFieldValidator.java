/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextFieldValidator extends DebouncedFieldValidator implements TextFieldListener {
    static String field_l;
    static int field_k;
    static String field_h;
    private EditableTextField field_j;
    static RgbSprite[] field_g;
    static String field_f;
    static String field_e;
    static int[] field_i;
    static int field_m;

    final static void switchMidiTrack(MusicTrack param0, int param1, boolean param2, int param3, boolean param4, int param5) {
        Object var6 = null;
        RuntimeException var6_ref = null;
        Throwable var7 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          if (param1 != 2) {
            field_h = (String) null;
          }
          var6 = NetworkArchiveRequest.field_w;
          synchronized (var6) {
            if (ByteStorage.field_a == param0) {
              return;
            }
            ByteStorage.field_a = param0;
            if (ByteStorage.field_a != null) {
              MenuSelectionInput.field_c.scheduleMidiTrackSwitch(param2, ByteStorage.field_a, param5, param4, param3, -107);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_17_0 = var6_ref;
          stackIn_17_1 = new StringBuilder().append("hi.Q(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static void clearMeshFaceBucketCounts(boolean param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = OrbDefence.field_D ? 1 : 0;
        try {
          if (param0) {
            return;
          }
          var5 = LoginFormAndWidgetSupport.field_a;
          var1 = var5;
          var2 = 0;
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1_ref), "hi.J(" + param0 + ')');
        }
    }

    final static AccountServiceResult createAccountSuggestionsResult(int param0, String[] param1) {
        AccountServiceResult var2 = null;
        RuntimeException var2_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new AccountServiceResult(false);
          var2.suggestions = param1;
          if (param0 != 2) {
            field_h = (String) null;
          }
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("hi.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final boolean hasMissingInput(int param0) {
        if (param0 != 25296) {
          field_e = (String) null;
          if (null != this.field_j.field_l) {
            return this.field_j.field_l.length() == 0 ? true : false;
          }
          return true;
        }
        if (null == this.field_j.field_l) {
          return true;
        }
        if (this.field_j.field_l.length() != 0) {
          return false;
        }
        return true;
    }

    final String evaluateValidationMessage(int param0) {
        int var2 = -80 / ((param0 - 25) / 58);
        return this.getValidationMessage(-11300, this.field_j.field_l);
    }

    final static String readHuffmanCompressedText(int param0, int param1, PacketBuffer param2) {
        int var3_int = 0;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        String var5 = null;
        int var6 = 0;
        String stackIn_3_0 = null;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            var3_int = param2.readUnsignedSmart(125);
            if (param0 < var3_int) {
              var3_int = param0;
            }
            var4 = new byte[var3_int];
            param2.position = param2.position + TextHotspotBounds.field_k.decodeHuffmanBytes(param2.position, var4, -1, 0, param2.payload, var3_int);
            var5 = GrowableIntArray.decodeCp1252String(var3_int, 0, 0, var4);
            var6 = 44 / ((-38 - param1) / 47);
            stackIn_3_0 = var5;
            return stackIn_3_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            stackIn_5_0 = "Cabbage";
            return stackIn_5_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("hi.P(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    TextFieldValidator(EditableTextField param0) {
        try {
          this.field_j = param0;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "hi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onTextSubmitted(EditableTextField param0, boolean param1) {
        try {
          if (param1) {
            field_f = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "hi.K(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static int pollClientNoticeInput(int param0) {
        int stackIn_28_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        int var7 = 0;
        var7 = OrbDefence.field_D ? 1 : 0;
        try {
          var1_int = 0;
          var2 = 0;
          while (WeightedCacheEntry.pollKeyboardEvent(32722)) {
            CircularSliderPainter.field_j.handleVerticalNavigation((byte) -74);
            if (CircularSliderPainter.field_j.isActivationRequested((byte) -1)) {
              var1_int = 1;
            }
            if (13 != RegistrationAgreementPane.field_K) {
              continue;
            }
            var2 = 1;
          }
          CircularSliderPainter.field_j.updatePointerSelection(DefaultTextWidgetRenderer.findNoticeActionAt(AccountCreationResultPanel.field_fb, (byte) 81, MeshProjectionSupport.field_c), ~param0, DefaultTextWidgetRenderer.findNoticeActionAt(AccountNameAndSpriteSupport.field_a, (byte) 37, DiskCacheWorker.field_d));
          if (CircularSliderPainter.field_j.isActivationRequested((byte) -1)) {
            var1_int = 1;
          }
          var3 = param0;
          if (var1_int != 0 &&
            0 <= CircularSliderPainter.field_j.field_h) {
            var3 = FullscreenStatusDialog.field_O[CircularSliderPainter.field_j.field_h];
            if (2 == var3) {
              WorldParticle.clearClientNoticeState(true);
            } else if (var3 == 5) {
              WorldParticle.clearClientNoticeState(true);
            }
          } else {
            if (var2 != 0 &&
              AchievementNotification.field_m != 2) {
              WorldParticle.clearClientNoticeState(true);
            }
          }
          if (var3 == 0 &&
            AchievementNotification.field_m == 2) {
            var4 = ClientClockAndIntroState.correctedCurrentTimeMillis(107) - ClientResourceSupport.field_a;
            var6 = (int)((-var4 + 10999L) / 1000L);
            if (0 >= var6) {
              var3 = 2;
              WeightedLruCache.showClientNotice(true, 5, true);
            }
          }
          stackIn_28_0 = var3;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "hi.O(" + param0 + ')');
        }
    }

    public static void clearTextValidatorReferences(int param0) {
        field_e = null;
        field_h = null;
        field_f = null;
        field_l = null;
        field_g = null;
        field_i = null;
        if (param0 >= -65) {
          TextFieldValidator.isAccountNameCheckPending(113);
        }
    }

    abstract String getValidationMessage(int param0, String param1);

    final static boolean isAccountNameCheckPending(int param0) {
        if (param0 == 2) {
          return !RichTextLayout.field_u.hasValidationResponse(false) ? true : false;
        }
        String[] var2 = (String[]) null;
        TextFieldValidator.createAccountSuggestionsResult(-29, (String[]) null);
        return !RichTextLayout.field_u.hasValidationResponse(false) ? true : false;
    }

    public final void onTextChanged(EditableTextField param0, int param1) {
        try {
          this.recordInputChange(-20959);
          if (param1 <= 27) {
            String var4 = (String) null;
            this.getValidationMessage(87, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "hi.N(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    abstract LoginDialogSupport getValidationStatus(String param0, byte param1);

    final LoginDialogSupport evaluateValidationStatus(byte param0) {
        if (param0 >= 68) {
          return this.getValidationStatus(this.field_j.field_l, (byte) -99);
        }
        field_f = (String) null;
        return this.getValidationStatus(this.field_j.field_l, (byte) -99);
    }

    static {
        field_l = "INSTRUCTIONS";
        field_h = "Password: ";
        field_f = "Connection lost - attempting to reconnect";
        field_e = "Loading fonts";
        field_m = -150;
        field_i = new int[8192];
    }
}
