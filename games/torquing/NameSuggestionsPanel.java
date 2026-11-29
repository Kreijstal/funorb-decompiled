/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameSuggestionsPanel extends WidgetContainer implements WidgetActivationListener {
    static int field_E;
    static ResourceArchive field_D;
    static int field_I;
    static String[] field_C;
    private NameSuggestionListener field_B;
    static int[] field_F;
    private String[] field_J;
    static String field_G;
    private InteractiveWidget[] field_H;

    final void setNameSuggestions(String[] param0, int param1) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        UnderlinedTextRenderer var4 = null;
        int var6 = 0;
        var6 = Torquing.field_u;
        try {
          this.children.clear(0);
          if (param0 != null &&
            param0.length != 0) {
            var3_int = param0.length;
            this.field_J = new String[var3_int];
            for (var4_int = 0; var3_int > var4_int; var4_int++) {
              this.field_J[var4_int] = AgeValidator.canonicalizeDisplayName((byte) -114, (CharSequence) ((Object) param0[var4_int])).replace(' ', ' ');
            }
            var4 = new UnderlinedTextRenderer(TranslucentSpriteLayer.field_e, 0, 1);
            this.field_H = new InteractiveWidget[1 + var3_int];
            if (param1 >= -41) {
              field_D = (ResourceArchive) null;
            }
            for (var5 = 0; var5 < var3_int; var5++) {
              this.field_H[var5] = new InteractiveWidget(this.field_J[var5], (WidgetEventListener) (this));
              this.field_H[var5].renderer = (WidgetRenderer) ((Object) var4);
              this.field_H[var5].field_n = DelayedIncomingPacket.field_l;
              this.field_H[var5].setBounds((byte) 123, 0, 20 + var5 * 16, 15, 80);
              this.addChild(this.field_H[var5], -6938);
            }
            this.field_H[var3_int] = new InteractiveWidget(StartupLogoRenderer.field_b, (WidgetEventListener) (this));
            this.field_H[var3_int].renderer = (WidgetRenderer) ((Object) var4);
            this.field_H[var3_int].setBounds((byte) -36, 0, (var3_int + 1) * 16 + 20, 15, 100);
            this.addChild(this.field_H[var3_int], -6938);
            return;
          }
          this.field_J = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("vp.A(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    NameSuggestionsPanel(NameSuggestionListener param0) {
        super(0, 0, 0, 0, (WidgetRenderer) null);
        try {
          this.field_B = param0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "vp.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(byte param0, InteractiveWidget param1, int param2, int param3, int param4) {
        int var6_int = 0;
        int var7 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = Torquing.field_u;
        try {
          for (var6_int = 0; var6_int < this.field_J.length; var6_int++) {
            if (param1 == this.field_H[var6_int]) {
              this.field_B.onNameSuggestionSelected((byte) 21, this.field_J[var6_int]);
            }
          }
          if (param0 > -85) {
            field_C = (String[]) null;
          }
          if (param1 == this.field_H[this.field_J.length]) {
            this.field_B.onNameSuggestionsRefreshRequested((byte) 97);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("vp.NA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        super.drawWidget(param0, (byte) -114, param2, param3);
        if (param0 != 0) {
          return;
        }
        if (param1 >= -7) {
          return;
        }
        BitmapFont var5 = TranslucentSpriteLayer.field_e;
        if (null != this.field_J) {
          var5.drawParagraph(LevelRun.field_I, param3 + this.x, param2 + this.y, this.width, 20, 16777215, -1, 0, 0, var5.field_t + var5.field_x);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_C = null;
        field_D = null;
        field_F = null;
        field_G = null;
        if (param0 != -1) {
          field_C = (String[]) null;
        }
    }

    final static void notifyBrowserResize(int param0, int param1) {
        try {
          Throwable decompiledCaughtException = null;
          Throwable var2 = null;
          try {
            JavaScriptBridge.callWithArguments(AppletContextSupport.getCurrentApplet(9), new Object[]{new Integer(param0)}, 28989, "resizing");
            if (param1 >= -57) {
              field_G = (String) null;
            }
          } catch (java.lang.Throwable decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean handleKey(int param0, UiWidget param1, char param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, -96)) {
            return true;
          }
          if (param0 == 98) {
            stackIn_6_0 = this.focusPreviousChild((byte) 66, param1);
            return stackIn_6_0;
          }
          var5_int = -103 % ((-33 - param3) / 57);
          if (param0 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param1, -9928);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("vp.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_C = new String[]{"All scores", "My scores", "Best each"};
        field_E = 0;
        field_G = "<col=2>Surfaces:</col>";
    }
}
