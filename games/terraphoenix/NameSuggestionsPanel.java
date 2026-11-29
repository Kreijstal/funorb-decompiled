/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameSuggestionsPanel extends WidgetContainer implements WidgetActivationListener {
    private InteractiveWidget[] field_L;
    private NameSuggestionListener field_G;
    static String field_H;
    static IntrusiveDeque field_F;
    static int field_J;
    static LoginCredentials field_K;
    private String[] field_I;

    NameSuggestionsPanel(NameSuggestionListener param0) {
        super(0, 0, 0, 0, (WidgetActionListener) null);
        try {
          this.field_G = param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "am.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_F = null;
        int var1 = 77 / ((param0 - 7) / 33);
        field_H = null;
        field_K = null;
    }

    final static void initializeAccountInterface(Archive param0, boolean param1, Archive param2, Archive param3, byte param4) {
        try {
          FrameTimer.field_a = UiWidget.createAccountTextValidation("", 20);
          FrameTimer.field_a.recordValidationResponse(false, param4 + 87);
          if (param4 != -22) {
            java.awt.Canvas var6 = (java.awt.Canvas) null;
            NameSuggestionsPanel.attachCanvasInputListeners((byte) 119, (java.awt.Canvas) null);
          }
          BattleProjectile.loadCommonInterfaceAssets(param3, param2, param0, param4 - 2018);
          HighscoreQuery.initializeClientDialogRoot((byte) -11);
          IsaacCipher.field_f = AccountRequestState.field_a;
          MissionDebriefLabels.field_a = AccountRequestState.field_a;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "am.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        int var6_int = 0;
        int var7 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var6_intLifetime1;
        var7 = Terraphoenix.field_V;
        try {
          for (var6_int = 0; var6_int < this.field_I.length; var6_int++) {
            if (this.field_L[var6_int] == param0) {
              this.field_G.onNameSuggestionSelected(this.field_I[var6_int], 72);
            }
          }
          if (this.field_L[this.field_I.length] == param0) {
            this.field_G.onNameSuggestionsRefreshRequested(50);
          }
          var6_intLifetime1 = 35 % ((-5 - param4) / 57);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("am.I(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void clearMeshDepthBucketCounts(byte param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = Terraphoenix.field_V;
        try {
          if (param0 != -3) {
            field_K = (LoginCredentials) null;
          }
          var5 = GrowableIntArray.field_e;
          var1 = var5;
          var2 = 0;
          var3 = var5.length;
          while (var2 < var3) {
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
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1_ref), "am.A(" + param0 + ')');
        }
    }

    final static void attachCanvasInputListeners(byte param0, java.awt.Canvas param1) {
        int var2_int = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          MissionResult.attachKeyboardListeners((java.awt.Component) ((Object) param1), (byte) 93);
          ResizableModalDialog.attachMouseListeners((java.awt.Component) ((Object) param1), -24289);
          var2_int = -55 / ((param0 + 23) / 48);
          if (null != LoginPrefillAndInputSupport.field_d) {
            LoginPrefillAndInputSupport.field_d.register(0, (java.awt.Component) ((Object) param1));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("am.J(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void setNameSuggestions(int param0, String[] param1) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        IncomingPacketState var4 = null;
        int var6 = 0;
        var6 = Terraphoenix.field_V;
        try {
          this.field_C.clear(21480);
          if (param1 != null &&
            0 != param1.length) {
            var3_int = param1.length;
            this.field_I = new String[var3_int];
            for (var4_int = 0; var4_int < var3_int; var4_int++) {
              this.field_I[var4_int] = AccountCreationResultPanel.canonicalizeDisplayName((CharSequence) ((Object) param1[var4_int]), StartupFrameRenderer.bitwiseXor(param0, -11664)).replace(' ', ' ');
            }
            if (param0 != -11678) {
              field_F = (IntrusiveDeque) null;
            }
            var4 = new IncomingPacketState(WeightedObjectCache.field_e, 0, 1);
            this.field_L = new InteractiveWidget[var3_int + 1];
            for (var5 = 0; var3_int > var5; var5++) {
              this.field_L[var5] = new InteractiveWidget(this.field_I[var5], (WidgetEventListener) (this));
              this.field_L[var5].listener = (WidgetActionListener) ((Object) var4);
              this.field_L[var5].field_x = WidgetNode.field_ab;
              this.field_L[var5].setBounds(16 * var5 + 20, (byte) 117, 80, 0, 15);
              this.addChild((byte) 95, this.field_L[var5]);
            }
            this.field_L[var3_int] = new InteractiveWidget(EquipmentDefinition.field_d, (WidgetEventListener) (this));
            this.field_L[var3_int].listener = (WidgetActionListener) ((Object) var4);
            this.field_L[var3_int].setBounds(var3_int * 16 + 16 + 20, (byte) 127, 100, 0, 15);
            this.addChild((byte) 95, this.field_L[var3_int]);
            return;
          }
          this.field_I = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("am.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final boolean handleKey(char param0, UiWidget param1, int param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2 ^ 0, param3)) {
            return true;
          }
          if (param3 == 98) {
            stackIn_7_0 = this.focusPreviousChild(48, param1);
            return stackIn_7_0;
          }
          if (param3 == 99) {
            stackIn_11_0 = this.focusNextChild(param1, (byte) 86);
            return stackIn_11_0;
          }
          if (param2 == 30) {
            return false;
          }
          field_K = (LoginCredentials) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("am.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (param1 > -106) {
          field_J = -26;
        }
        super.drawWidget(param0, -116, param2, param3);
        if (param2 != 0) {
          return;
        }
        BitmapFont var5 = WeightedObjectCache.field_e;
        if (null != this.field_I) {
          var5.drawParagraph(CachedArchiveSource.field_l, this.x + param0, this.y + param3, this.width, 20, 16777215, -1, 0, 0, var5.field_p + var5.field_s);
        }
    }

    final static boolean containsNonAsciiAlphanumeric(String param0, boolean param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        Archive var5 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Terraphoenix.field_V;
        try {
          if (!param1) {
            var5 = (Archive) null;
            NameSuggestionsPanel.initializeAccountInterface((Archive) null, false, (Archive) null, (Archive) null, (byte) 59);
          }
          for (var2_int = 0; param0.length() > var2_int; var2_int++) {
            var3 = param0.charAt(var2_int);
            if (!HighscoreQuery.isAsciiLetter((char) var3, 127) &&
              !WidgetContainer.isAsciiDigit((byte) 41, (char) var3)) {
              return true;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("am.L(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_H = "    Blocking Terrain";
        field_K = null;
    }
}
