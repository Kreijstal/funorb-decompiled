/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StagedArchiveLoader {
    private int field_i;
    static String field_a;
    private int field_b;
    static String field_f;
    String field_d;
    float field_h;
    static String field_j;
    private int field_g;
    private ArchiveLoadStage[] field_e;
    static int field_c;

    final static AccountServiceResult pollAccountCreationResult(byte param0) {
        if (ParagraphTextPainter.field_g == GameConnectionPhase.field_h) {
          throw new IllegalStateException();
        }
        if (param0 != -20) {
          return (AccountServiceResult) null;
        }
        if (MenuPageState.field_d == ParagraphTextPainter.field_g) {
          ParagraphTextPainter.field_g = GameConnectionPhase.field_h;
          return GameConnectionPhase.field_g;
        }
        return null;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > 123) {
          field_j = null;
          field_f = null;
          field_a = null;
          return;
        }
        field_f = (String) null;
        field_j = null;
        field_f = null;
        field_a = null;
    }

    final static char decodeCp1252Byte(int param0, byte param1) {
        int var2;
        int var3;
        String var4;
        int var2Lifetime1;
        int var2Lifetime2;
        int var3Lifetime1;
        int var2Lifetime3;
        if (param0 >= 73) {
          var2 = 255 & param1;
          if (0 == var2) {
            throw new IllegalArgumentException("" + Integer.toString(var2, 16));
          }
          if (var2 < 128) {
            return (char)var2;
          }
          if (var2 >= 160) {
            return (char)var2;
          }
          var3 = GameReadinessSupport.field_a[-128 + var2];
          if (var3 == 0) {
            var3 = 63;
          }
          var2Lifetime3 = var3;
          return (char)var2Lifetime3;
        }
        var4 = (String) null;
        StagedArchiveLoader.containsNameOrReverseWithoutUnderscores(-18, (String) null, (String) null);
        var2Lifetime1 = 255 & param1;
        if (0 == var2Lifetime1) {
          throw new IllegalArgumentException("" + Integer.toString(var2Lifetime1, 16));
        }
        if (var2Lifetime1 < 128) {
          return (char)var2Lifetime1;
        }
        if (var2Lifetime1 >= 160) {
          return (char)var2Lifetime1;
        }
        var3Lifetime1 = GameReadinessSupport.field_a[-128 + var2Lifetime1];
        if (var3Lifetime1 == 0) {
          var3Lifetime1 = 63;
        }
        var2Lifetime2 = var3Lifetime1;
        return (char)var2Lifetime2;
    }

    final static void setNoticeTextColors(int param0, int param1, int param2, int param3) {
        if (param0 == 0) {
          AccountNameAndContactState.field_e = param3;
          MusicPatchNode.field_C = param1;
          FixedPointCosineSupport.field_c = param2;
          return;
        }
        StagedArchiveLoader.pollAccountCreationResult((byte) 0);
        AccountNameAndContactState.field_e = param3;
        MusicPatchNode.field_C = param1;
        FixedPointCosineSupport.field_c = param2;
    }

    final static void attachCanvasInputListeners(java.awt.Canvas param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 47 % ((param1 + 27) / 42);
          TrackedSoundEffect.attachKeyboardListeners(false, (java.awt.Component) ((Object) param0));
          FullscreenStatusDialog.attachMouseListeners((byte) -56, (java.awt.Component) ((Object) param0));
          if (PendingValueRequest.field_i == null) {
            return;
          }
          PendingValueRequest.field_i.attach((java.awt.Component) ((Object) param0), 23678);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_5_0 = var2;
          stackIn_5_1 = new StringBuilder().append("l.A(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean pollArchiveStages(boolean param0) {
        ArchiveLoadStage var2;
        int var3;
        ArchiveLoadStage var4;
        var3 = OrbDefence.field_D ? 1 : 0;
        while (this.field_i > this.field_b) {
          var4 = this.field_e[this.field_b];
          var2 = var4;
          if (!var4.field_g.ensureIndexLoaded(-1)) {
            this.updateStageProgress(var4, (byte) 0, 0);
            return false;
          }
          if (0 <= var4.field_a &&
            !var4.field_g.tryLoadGroup((byte) 103, var4.field_a)) {
            this.updateStageProgress(var2, (byte) 0, var4.field_g.getGroupLoadPercent((byte) -69, var4.field_a));
            return false;
          }
          if (null != var4.field_f &&
            !var4.field_g.tryLoadGroupByName((byte) -128, var4.field_f)) {
            this.updateStageProgress(var2, (byte) 0, var4.field_g.getGroupLoadPercentByName((byte) -52, var4.field_f));
            return false;
          }
          if (var4.field_a < 0 &&
            null == var4.field_f &&
            null != var4.field_c &&
            !var4.field_g.tryLoadAllGroups(7715)) {
            this.updateStageProgress(var2, (byte) 0, var4.field_g.getArchiveLoadPercent(20147));
            return false;
          }
          this.field_b = this.field_b + 1;
        }
        if (param0) {
        }
        return true;
    }

    private final void updateStageProgress(ArchiveLoadStage param0, byte param1, int param2) {
        float var4_float = 0.0f;
        if (param1 != 0) {
          return;
        }
        try {
          var4_float = (float)param2 / 100.0f + (float)(1 + this.field_b);
          if (param2 == 0) {
            this.field_d = param0.field_d;
          } else {
            this.field_d = param0.field_c + " - " + param2 + "%";
          }
          this.field_h = (float)this.field_g * var4_float / (float)(this.field_i + 1);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "l.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static boolean hasSecondaryGameplayOverlay(int param0) {
        boolean stackIn_7_0 = false;
        if (param0 != -1) {
          return false;
        }
        if (WidgetThemeState.field_b != null) {
          stackIn_7_0 = true;
        } else {
          if (NameSuggestionsPanel.field_B) {
            return true;
          }
          stackIn_7_0 = false;
        }
        return stackIn_7_0;
    }

    final static boolean containsNameOrReverseWithoutUnderscores(int param0, String param1, String param2) {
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
          param2 = GameSocketAndNoticeTextSupport.replaceCharacter(param2, 119, '_', "");
          if (param0 <= 113) {
            StagedArchiveLoader.setNoticeTextColors(-42, 28, 113, 9);
          }
          var3 = ParagraphTextPainter.reverseString(param2, 1);
          stackIn_7_0 = (param1.indexOf(param2) != -1) || (param1.indexOf(var3) != -1);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("l.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private StagedArchiveLoader() throws Throwable {
        throw new Error();
    }

    static {
        field_a = "Play free version";
        field_j = "Sound: ";
    }
}
