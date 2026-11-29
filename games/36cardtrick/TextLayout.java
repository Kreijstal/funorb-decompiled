/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextLayout {
    static int field_e;
    TextLineMetrics[] field_d;
    static String[] field_c;
    static int[] field_b;
    static String field_a;

    final int getXForTextOffset(boolean param0, int param1) {
        int var4 = 0;
        TextLineMetrics var5 = null;
        int var6 = Main.field_T;
        if (!param0) {
          return 120;
        }
        TextLineMetrics[] var7 = this.field_d;
        TextLineMetrics[] var3 = var7;
        for (var4 = 0; var7.length > var4; var4++) {
          var5 = var7[var4];
          if (var5.field_a.length > param1) {
            return var5.field_a[param1];
          }
          param1 = param1 - (-1 + var5.field_a.length);
        }
        return 0;
    }

    final static String getStartupLoadingStatusText(int param0) {
        if (!(DequeWidgetContainer.field_A >= 2)) {
          return ScoreAndDisplayNameResources.field_c;
        }
        if (param0 != -1) {
          TextLayout.getStartupLoadingStatusText(30);
        }
        if (AccountNameValidationResult.field_a != null) {
          if (!AccountNameValidationResult.field_a.ensureIndexLoaded(4)) {
            return FullscreenFocusCanvas.field_d;
          }
          return MatchingFieldValidator.field_j;
        }
        if (!AccountRequestText.field_c.ensureIndexLoaded(4)) {
          return DelayedIncomingPacket.field_j;
        }
        if (!AccountRequestText.field_c.tryLoadGroupByName(4, "commonui")) {
          return IntrusiveDeque.field_f + " - " + AccountRequestText.field_c.getGroupLoadPercentByName("commonui", 0) + "%";
        }
        if (!ContactListEntry.field_db.ensureIndexLoaded(4)) {
          return LoginPanel.field_L;
        }
        if (!ContactListEntry.field_db.tryLoadGroupByName(4, "commonui")) {
          return EmailValidationError.field_b + " - " + ContactListEntry.field_db.getGroupLoadPercentByName("commonui", 0) + "%";
        }
        if (!ValidationResultCode.field_a.ensureIndexLoaded(4)) {
          return MarkerSliderRenderer.field_e;
        }
        if (!ValidationResultCode.field_a.tryLoadAllGroups((byte) 88)) {
          return SampledMusicTrack.field_w + " - " + ValidationResultCode.field_a.getArchiveLoadPercent(2) + "%";
        }
        return GuestPlayConfirmationForm.field_H;
    }

    final int getMaxLineRightX(byte param0) {
        int var4 = 0;
        int var2;
        TextLineMetrics[] var3;
        TextLineMetrics var5;
        int var7;
        int var6;
        var7 = Main.field_T;
        if (param0 != -5) {
          return -56;
        }
        var2 = -1;
        if (null != this.field_d) {
          var3 = this.field_d;
          for (var4 = 0; var4 < var3.length; var4++) {
            var5 = var3[var4];
            if (var5 != null) {
              var6 = var5.getRightX((byte) 117);
              if (var2 < var6) {
                var2 = var6;
              }
            }
          }
        }
        return var2;
    }

    final int getTextOffsetAt(int param0, int param1, int param2) {
        int var5 = 0;
        int var4;
        TextLineMetrics var6;
        int var7;
        int var8;
        var8 = Main.field_T;
        if (null != this.field_d &&
          this.field_d.length != 0 &&
          param0 >= this.field_d[0].field_b) {
          if (param0 > this.field_d[this.field_d.length - 1].field_c) {
            return -1;
          }
          if (this.field_d.length == 1) {
            return this.field_d[0].findNearestCharacterIndex(1, param1);
          }
          if (param2 > -26) {
            TextLayout.pollAccountDialogActionWhenEnabled(42, 19, true, true);
          }
          var4 = 0;
          for (var5 = 0; this.field_d.length > var5; var5++) {
            var6 = this.field_d[var5];
            if (var6.field_b <= param0 &&
              param0 <= var6.field_c) {
              var7 = var6.findNearestCharacterIndex(1, param1);
              if (-1 != var7) {
                return var4 + var7;
              }
              return -1;
            }
            var4 = var4 + (-1 + var6.field_a.length);
          }
          return -1;
        }
        return -1;
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_b = null;
        field_a = null;
        field_c = null;
        if (param0 < 109) {
          TextLayout.pollAccountDialogActionWhenEnabled(9, 26, false, false);
        }
    }

    final int getLayoutHeight(int param0) {
        int stackIn_6_0 = 0;
        if (param0 != 0) {
          this.field_d = (TextLineMetrics[]) null;
        }
        if (this.field_d != null &&
          this.field_d.length > 0) {
          stackIn_6_0 = this.field_d[this.field_d.length - 1].field_c - this.field_d[0].field_b;
        } else {
          stackIn_6_0 = 0;
        }
        return stackIn_6_0;
    }

    final int computeJustificationStep(int param0, int param1, String param2, int param3) {
        int var8 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int stackIn_21_0 = 0;
        int stackIn_23_0 = 0;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var10 = Main.field_T;
        try {
          var5_int = 0;
          var6 = 0;
          var7 = param2.length();
          for (var8 = 0; var7 > var8; var8++) {
            var9 = param2.charAt(var8);
            if (var9 == 60) {
              var6 = 1;
            } else {
              if (var9 == 62) {
                var6 = 0;
              } else {
                if (var6 == 0 &&
                  var9 == 32) {
                  var5_int++;
                }
              }
            }
          }
          if (param3 != -53) {
            field_c = (String[]) null;
          }
          if (var5_int <= 0) {
            stackIn_23_0 = 0;
            return stackIn_23_0;
          }
          stackIn_21_0 = (-param1 + param0 << 8) / var5_int;
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_26_0 = var5;
          stackIn_26_1 = new StringBuilder().append("mj.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(')').toString());
        }
    }

    final static int pollAccountDialogActionWhenEnabled(int param0, int param1, boolean param2, boolean param3) {
        if (!param3) {
          return -86;
        }
        return ByteArrayStore.pollAccountDialogInputResult((byte) 103);
    }

    final int getLineIndexForTextOffset(int param0, int param1) {
        int var3 = 0;
        TextLineMetrics var4;
        int var5;
        var5 = Main.field_T;
        for (var3 = 0; this.field_d.length > var3; var3++) {
          var4 = this.field_d[var3];
          if (param1 < var4.field_a.length) {
            return var3;
          }
          param1 = param1 - (var4.field_a.length - 1);
        }
        if (param0 != -13453) {
          field_a = (String) null;
        }
        return this.field_d.length;
    }

    static {
        field_c = new String[]{"Showing by rating", "Showing by win percentage"};
        field_a = "Player Name: ";
    }
}
