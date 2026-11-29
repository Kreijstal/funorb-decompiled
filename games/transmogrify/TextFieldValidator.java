/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextFieldValidator extends DebouncedFieldValidator implements TextFieldListener {
    private EditableTextField field_h;
    static int[] field_i;

    abstract String getValidationMessage(int param0, String param1);

    public final void onTextSubmitted(int param0, EditableTextField param1) {
        try {
          if (param0 != 1330) {
            field_i = (int[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "me.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onTextChanged(EditableTextField param0, int param1) {
        PlatformTaskDispatcher var4 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1 > -55) {
            var4 = (PlatformTaskDispatcher) null;
            TextFieldValidator.initializeArchiveLoadingServices(120, 109, 17, (String) null, 22, -46, 96, -16, (PlatformTaskDispatcher) null);
            this.recordInputChange(true);
          } else {
            this.recordInputChange(true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("me.C(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    abstract InputValidationIssue getValidationStatus(int param0, String param1);

    final static void setOverlayAnchorPosition(boolean param0, int param1, int param2) {
        MidiNoteMask.field_j = param1;
        if (param0) {
          TextFieldValidator.setOverlayAnchorPosition(false, -47, 24);
          AccountInputAndLoginState.field_j = param2;
          return;
        }
        AccountInputAndLoginState.field_j = param2;
    }

    public static void clearStaticReferences(byte param0) {
        field_i = null;
        if (param0 <= 118) {
          TextFieldValidator.clearStaticReferences((byte) 112);
        }
    }

    final String evaluateValidationMessage(int param0) {
        if (param0 != 0) {
          return (String) null;
        }
        return this.getValidationMessage(param0 - 1, this.field_h.field_k);
    }

    final static boolean containsNameOrReverse(String param0, byte param1, String param2) {
        String var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          param0 = OverlayTextAndLoginSupport.replaceCharacter('_', (byte) -81, "", param0);
          var3 = DraggableWidgetContainer.reverseString(-1, param0);
          if (param1 < 85) {
            field_i = (int[]) null;
          }
          stackIn_7_0 = (param2.indexOf(param0) != -1) || (-1 != param2.indexOf(var3));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("me.W(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    TextFieldValidator(EditableTextField param0) {
        try {
          this.field_h = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "me.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final boolean hasMissingInput(int param0) {
        if (param0 != -16000) {
          return false;
        }
        if (this.field_h.field_k == null) {
          return true;
        }
        if (this.field_h.field_k.length() != 0) {
          return false;
        }
        return true;
    }

    final static void initializeArchiveLoadingServices(int param0, int param1, int param2, String param3, int param4, int param5, int param6, int param7, PlatformTaskDispatcher param8) {
        try {
          LanguageLoadingAndAchievementSupport.field_b = param6;
          RasterClipAndTutorialResources.field_b = param0;
          WordLanguage.field_i = param3;
          MouseInputHandler.field_a = param8;
          if (param2 <= 37) {
            PlatformTaskDispatcher var10 = (PlatformTaskDispatcher) null;
            TextFieldValidator.initializeArchiveLoadingServices(44, 91, 102, (String) null, 8, 17, 66, 2, (PlatformTaskDispatcher) null);
          }
          DisplayNameAndTextResources.field_c = param1;
          IntrusiveDequeIterator.field_c = param4;
          ArchiveSourceManager.field_h = param5;
          ArchiveNetworkClient.field_f = param7;
          GameLoadRequest.field_h = (ArchiveNetworkClient) ((Object) new SocketArchiveNetworkClient());
          MenuPageLayouts.field_d = new DiskCacheWorker(param8);
          BufferedRandomAccessFile.field_j = new ArchiveSourceManager(GameLoadRequest.field_h, MenuPageLayouts.field_d);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "me.U(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + (param8 != null ? "{...}" : "null") + ')');
        }
    }

    final InputValidationIssue evaluateValidationStatus(int param0) {
        if (param0 == 20456) {
          return this.getValidationStatus(95, this.field_h.field_k);
        }
        EditableTextField var3 = (EditableTextField) null;
        this.onTextSubmitted(121, (EditableTextField) null);
        return this.getValidationStatus(95, this.field_h.field_k);
    }

    static {
        field_i = new int[8192];
    }
}
