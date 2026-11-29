/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextFieldValidator extends DebouncedFieldValidator implements TextFieldListener {
    private EditableTextField field_l;
    static IndexedSprite[] field_k;
    static GzipDecompressor field_i;
    static String field_h;
    static int field_o;
    static QuickChatParameterType field_n;
    static int[] field_m;
    static String field_j;

    public final void onTextSubmitted(EditableTextField param0, byte param1) {
        try {
          if (param1 != 83) {
            field_k = (IndexedSprite[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ei.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void onTextChanged(boolean param0, EditableTextField param1) {
        if (!param0) {
          return;
        }
        try {
          this.recordInputChange((byte) 87);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ei.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    abstract TextValidationStatus getValidationStatus(int param0, String param1);

    final String evaluateValidationMessage(byte param0) {
        if (param0 == -66) {
          return this.getValidationMessage((byte) 57, this.field_l.field_p);
        }
        field_j = (String) null;
        return this.getValidationMessage((byte) 57, this.field_l.field_p);
    }

    final TextValidationStatus evaluateValidationStatus(byte param0) {
        if (param0 <= -64) {
          return this.getValidationStatus(8192, this.field_l.field_p);
        }
        this.hasMissingInput(true);
        return this.getValidationStatus(8192, this.field_l.field_p);
    }

    TextFieldValidator(EditableTextField param0) {
        try {
          this.field_l = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ei.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final boolean hasMissingInput(boolean param0) {
        if (param0) {
          field_h = (String) null;
          if (null != this.field_l.field_p) {
            return this.field_l.field_p.length() == 0 ? true : false;
          }
          return true;
        }
        if (null == this.field_l.field_p) {
          return true;
        }
        if (this.field_l.field_p.length() != 0) {
          return false;
        }
        return true;
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_m = null;
        field_h = null;
        if (param0 == 1) {
          field_n = null;
          field_j = null;
          field_i = null;
          return;
        }
        field_i = (GzipDecompressor) null;
        field_n = null;
        field_j = null;
        field_i = null;
    }

    final static void openServerListPage(boolean param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              if (param0) {
                return;
              }
              var2 = new java.net.URL(param1.getCodeBase(), "toserverlist.ws");
              param1.getAppletContext().showDocument(CommonInterfaceResources.applyAppletContextToNavigationUrl(var2, param1, 4767999), "_top");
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
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("ei.S(").append(param0).append(',');
            if (param1 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract String getValidationMessage(byte param0, String param1);

    static {
        field_i = new GzipDecompressor();
        field_h = "Close";
        field_n = new QuickChatParameterType(1, 2, 2, 0);
        field_j = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled, or try a different resolution.";
        field_m = new int[8192];
    }
}
