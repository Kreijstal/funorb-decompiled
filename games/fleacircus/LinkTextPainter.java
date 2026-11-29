/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LinkTextPainter implements ComponentLayout {
    static String field_e;
    private int field_d;
    static String field_b;
    private BitmapFont field_j;
    static String field_c;
    static PcmSample field_k;
    static String field_a;
    static String field_f;
    private int field_h;
    static int[] field_i;
    static RgbSprite field_g;

    public final void paintWidget(int param0, int param1, boolean param2, UiComponent param3, int param4) {
        int stackIn_7_0 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = fleas.field_A ? 1 : 0;
        try {
          if (param0 >= -36) {
            field_g = (RgbSprite) null;
          }
          if (!param3.field_x &&
            !param3.isFocused(1)) {
            stackIn_7_0 = 2188450;
          } else {
            stackIn_7_0 = 3249872;
          }
          var6_int = stackIn_7_0;
          this.field_j.drawParagraph("<u=" + Integer.toString(var6_int, 16) + ">" + param3.field_i + "</u>", param1 + param3.field_y, param4 + param3.field_z, param3.field_u, param3.field_j, var6_int, -1, this.field_h, this.field_d, this.field_j.field_H + this.field_j.field_K);
          if (!param3.isFocused(1)) {
            return;
          }
          var7 = this.field_j.stringWidth(param3.field_i);
          var8 = this.field_j.field_H + this.field_j.field_K;
          var9 = param3.field_y + param1;
          var10 = param4 + param3.field_z;
          if (this.field_h != 2) {
            if (this.field_h == 1) {
              var9 = var9 + (-var7 + param3.field_u >> 1);
            }
          } else {
            var9 = var9 + (param3.field_u - var7);
          }
          if (2 == this.field_d) {
            var10 = var10 + (-var8 + param3.field_j);
          } else {
            if (this.field_d == 1) {
              var10 = var10 + (param3.field_j - var8 >> 1);
            }
          }
          ReconnectDialogSupport.drawClippedDottedRectangle(var8, var9 - 2, 2 + var10, 1, var7 + 4);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_21_0 = var6;
          stackIn_21_1 = new StringBuilder().append("me.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void openExternalUrl(java.applet.Applet param0, int param1, String param2, boolean param3) {
        try {
          java.net.MalformedURLException var4 = null;
          RuntimeException var4_ref = null;
          RuntimeException stackIn_12_0 = null;
          StringBuilder stackIn_12_1 = null;
          String stackIn_13_2 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (PlatformTaskDispatcher.field_d.startsWith("win") &&
              DelegatingCanvas.openHttpUrlOnWindows(122, param2)) {
              return;
            }
            if (param1 >= -39) {
              field_g = (RgbSprite) null;
            }
            try {
              param0.getAppletContext().showDocument(new java.net.URL(param2), "_blank");
              return;
            } catch (java.net.MalformedURLException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = (java.net.MalformedURLException) (Object) decompiledCaughtException;
              OutgoingPacketState.reportClientError("MGR1: " + param2, (Throwable) null, 0);
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_12_0 = var4_ref;
            stackIn_12_1 = new StringBuilder().append("me.E(");
            if (param0 == null) {
              stackIn_13_2 = "null";
            } else {
              stackIn_13_2 = "{...}";
            }
            stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static RgbSprite[] buildDecodedRgbSprites(int param0) {
        int var3 = 0;
        int var4 = 0;
        byte[] var5 = null;
        int[] var6 = null;
        int var7 = 0;
        int var8 = fleas.field_A ? 1 : 0;
        int var1 = -93 / ((param0 + 66) / 37);
        RgbSprite[] var2 = new RgbSprite[UsernameLoginCredentials.field_l];
        for (var3 = 0; UsernameLoginCredentials.field_l > var3; var3++) {
          var4 = NameSuggestionsPanel.field_H[var3] * EmailValidationError.field_a[var3];
          var5 = ArchiveLoadProgress.field_d[var3];
          var6 = new int[var4];
          for (var7 = 0; var4 > var7; var7++) {
            var6[var7] = MouseInputHandler.field_d[KeyboardSnapshotSupport.bitwiseAnd((int) var5[var7], 255)];
          }
          var2[var3] = new RgbSprite(DefaultTextWidgetRenderer.field_e, ArchiveSourceManager.field_k, BeveledMenuButton.field_I[var3], PlayerDisplayNameState.field_b[var3], NameSuggestionsPanel.field_H[var3], EmailValidationError.field_a[var3], var6);
        }
        EditableTextField.clearDecodedSpriteSheetBuffers(-28210);
        return var2;
    }

    final static void startMenuTransition(int param0, int param1, boolean param2) {
        ArchiveNetworkClient.field_l = param0;
        FireworkEmitter.field_c = param1;
        CheckboxWidget.field_L = 1;
        if (param2) {
          field_g = (RgbSprite) null;
        }
    }

    public LinkTextPainter() {
        this.field_j = LoginTimingState.field_e;
        this.field_h = 1;
        this.field_d = 1;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_i = null;
        field_e = null;
        field_f = null;
        field_c = null;
        field_k = null;
        field_g = null;
        if (param0 == 4283) {
          field_a = null;
          return;
        }
    }

    LinkTextPainter(BitmapFont param0, int param1, int param2) {
        try {
          this.field_h = param1;
          this.field_d = param2;
          this.field_j = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "me.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_e = "Orb coins: <%0>";
        field_c = "Invalid password.";
        field_a = "Player Name: ";
        field_f = "Age:";
        field_i = new int[4];
    }
}
