/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextFieldValidator extends DebouncedFieldValidator implements TextFieldListener {
    static String field_g;
    static DraggableWidgetContainer field_e;
    private EditableTextField field_f;
    static ResourceArchive field_i;
    static int field_h;
    static int field_j;

    public final void onTextSubmitted(EditableTextField param0, int param1) {
        try {
          if (param1 != 0) {
            field_i = (ResourceArchive) null;
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "lk.W(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final boolean hasMissingInput(byte param0) {
        if (param0 <= 8) {
          java.net.URL var3 = (java.net.URL) null;
          TextFieldValidator.applyAppletSessionSettingsToUrl((java.applet.Applet) null, (java.net.URL) null, -125);
          if (this.field_f.field_m != null) {
            return this.field_f.field_m.length() == 0 ? true : false;
          }
          return true;
        }
        if (this.field_f.field_m == null) {
          return true;
        }
        if (this.field_f.field_m.length() != 0) {
          return false;
        }
        return true;
    }

    final OverlayUiTheme evaluateValidationStatus(byte param0) {
        int var2 = 107 / ((-36 - param0) / 52);
        return this.getValidationStatus((byte) 102, this.field_f.field_m);
    }

    final String evaluateValidationMessage(byte param0) {
        if (param0 == 36) {
          return this.getValidationMessage((byte) -76, this.field_f.field_m);
        }
        java.net.URL var3 = (java.net.URL) null;
        TextFieldValidator.applyAppletSessionSettingsToUrl((java.applet.Applet) null, (java.net.URL) null, -64);
        return this.getValidationMessage((byte) -76, this.field_f.field_m);
    }

    final static java.net.URL applyAppletSessionSettingsToUrl(java.applet.Applet param0, java.net.URL param1, int param2) {
        Object var3 = null;
        int var4 = 0;
        Object var5 = null;
        java.net.URL stackIn_8_0 = null;
        Object stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = -100 % ((param2 + 13) / 56);
          var3 = null;
          var5 = null;
          if (FaceNormal.field_g != null &&
            !FaceNormal.field_g.equals(param0.getParameter("settings"))) {
            var3 = FaceNormal.field_g;
            var5 = var3;
            var5 = var3;
          }
          if (ReflectionCheckQueue.field_a != null &&
            !ReflectionCheckQueue.field_a.equals(param0.getParameter("session"))) {
            var5 = ReflectionCheckQueue.field_a;
          }
          stackIn_8_0 = AppletUrlContext.rewriteAppletUrlContext(param1, -1, (String) (var3), (String) (var5), 30403);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("lk.T(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) (stackIn_11_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(')').toString());
        }
    }

    abstract OverlayUiTheme getValidationStatus(byte param0, String param1);

    abstract String getValidationMessage(byte param0, String param1);

    public final void onTextChanged(EditableTextField param0, int param1) {
        try {
          if (param1 != 0) {
            this.field_f = (EditableTextField) null;
          }
          this.recordInputChange(param1 - 125);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "lk.S(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    TextFieldValidator(EditableTextField param0) {
        try {
          this.field_f = param0;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "lk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void initializeLogoRasterization(int param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        var4 = stellarshard.field_B;
        try {
          TriangleRasterizer.useRasterClip();
          IndexedSpriteLoader.field_e = 11;
          GrowableIntArray.field_g = new int[260];
          if (param0 != 25536) {
            field_e = (DraggableWidgetContainer) null;
          }
          for (var1_int = 0; var1_int < 256; var1_int++) {
            var2 = 15.0;
            GrowableIntArray.field_g[var1_int] = (int)(255.0 * Math.pow((double)((float)var1_int / 256.0f), var2));
          }
          var5 = 256;
          var1_intLifetime1 = var5;
          while (GrowableIntArray.field_g.length > var5) {
            GrowableIntArray.field_g[var5] = 255;
            var5++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "lk.Q(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_i = null;
        field_g = null;
        int var1 = 85 % ((-18 - param0) / 55);
    }

    static {
        field_g = "Congratulations, stellarshard completed!<br>";
    }
}
