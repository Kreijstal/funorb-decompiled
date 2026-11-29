/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameSuggestionsPanel extends WidgetContainer implements WidgetActivationListener {
    private String[] field_C;
    static String[] field_E;
    static Sprite[] field_F;
    private ButtonWidget[] field_A;
    static QuickChatParameterType field_D;
    static String[] field_z;
    private NameSuggestionListener field_H;
    static String field_B;
    static String field_G;

    final static void configureActiveClientNotice(int param0) {
        if (!ResourceArchive.isMessageDialogActive(false)) {
          return;
        }
        SingleChildWidgetContainer.configureClientNotice(-95, false, param0);
    }

    final static void unpackContactFilterSettings(int param0, byte param1) {
        GzipDecompressor.field_c = param0 >> 4 & 3;
        int var2 = 51 / ((param1 + 78) / 35);
        if (!(GzipDecompressor.field_c <= 2)) {
          GzipDecompressor.field_c = 2;
        }
        PcmResampler.field_a = (14 & param0) >> 2;
        if (2 < PcmResampler.field_a) {
          PcmResampler.field_a = 2;
        }
        StatefulStyledWidget.field_v = param0 & 3;
        if (!(StatefulStyledWidget.field_v <= 2)) {
          StatefulStyledWidget.field_v = 2;
        }
    }

    final void setNameSuggestions(String[] param0, int param1) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        UnderlinedLinkPainter var4 = null;
        int var6 = 0;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          this.field_u.clear((byte) 121);
          if (param0 != null &&
            0 != param0.length) {
            var3_int = param0.length;
            this.field_C = new String[var3_int];
            for (var4_int = 0; var3_int > var4_int; var4_int++) {
              this.field_C[var4_int] = IntrusiveDeque.formatCanonicalDisplayName((byte) 83, (CharSequence) ((Object) param0[var4_int])).replace(' ', ' ');
            }
            var4 = new UnderlinedLinkPainter(ButtonWidget.field_z, 0, 1);
            this.field_A = new ButtonWidget[var3_int + 1];
            if (param1 != 560186724) {
              return;
            }
            for (var5 = 0; var5 < var3_int; var5++) {
              this.field_A[var5] = new ButtonWidget(this.field_C[var5], (WidgetEventListener) (this));
              this.field_A[var5].field_h = (WidgetRenderer) ((Object) var4);
              this.field_A[var5].field_m = ResourceArchive.field_j;
              this.field_A[var5].setBounds(15, 13361, 0, 80, 20 + var5 * 16);
              this.addChild((byte) -104, this.field_A[var5]);
            }
            this.field_A[var3_int] = new ButtonWidget(ArchiveConnectionSupport.field_b, (WidgetEventListener) (this));
            this.field_A[var3_int].field_h = (WidgetRenderer) ((Object) var4);
            this.field_A[var3_int].setBounds(15, 13361, 0, 100, var3_int * 16 + 36);
            this.addChild((byte) -89, this.field_A[var3_int]);
            return;
          }
          this.field_C = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("cm.J(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    NameSuggestionsPanel(NameSuggestionListener param0) {
        super(0, 0, 0, 0, (WidgetRenderer) null);
        try {
          this.field_H = param0;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "cm.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_F = null;
        field_E = null;
        field_G = null;
        if (param0 < 104) {
          field_G = (String) null;
        }
        field_B = null;
        field_z = null;
        field_D = null;
    }

    final boolean handleKey(UiWidget param0, char param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_5_0 = false;
        boolean stackIn_8_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, -20)) {
            return true;
          }
          if (98 == param2) {
            stackIn_5_0 = this.focusPreviousChild((byte) 88, param0);
            return stackIn_5_0;
          }
          if (99 == param2) {
            stackIn_8_0 = this.focusNextChild(param0, false);
            return stackIn_8_0;
          }
          var5_int = -16 % ((param3 - 37) / 50);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("cm.V(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        super.drawWidget(param0, param1, param2, param3);
        if (param1 != 0) {
          return;
        }
        BitmapFont var5 = ButtonWidget.field_z;
        if (this.field_C != null) {
          var5.drawParagraph(ArchiveRetryAndInputState.field_a, this.field_r + param3, param2 + this.field_e, this.field_l, 20, 16777215, -1, 0, 0, var5.field_C + var5.field_D);
        }
    }

    public final void onWidgetActivated(int param0, int param1, int param2, int param3, ButtonWidget param4) {
        int var6_int = 0;
        int var7 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param3 != 7) {
            NameSuggestionsPanel.clearStaticReferences((byte) 77);
          }
          for (var6_int = 0; this.field_C.length > var6_int; var6_int++) {
            if (param4 == this.field_A[var6_int]) {
              this.field_H.onNameSuggestionSelected(this.field_C[var6_int], -94);
            }
          }
          if (param4 == this.field_A[this.field_C.length]) {
            this.field_H.onNameSuggestionsRefreshRequested(param3 ^ 207);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("cm.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static void buildStartupLogoGlow(int param0) {
        int var3 = 0;
        Sprite var1 = null;
        Sprite var2 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var1 = new Sprite(540, 140);
          SliderPainter.pushSpriteRasterTarget(param0 - 8512, var1);
          MeshViewport.syncViewportToRasterClip();
          SoftwareRasterizer.clearRaster();
          DiskCacheWorker.field_i = 0;
          ClientStartupAndDialogSupport.drawStartupLogoMeshes(-128);
          var2 = var1.copy();
          for (var3 = 0; var3 < 15; var3++) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          CachedArchiveSource.field_f.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          RasterRestoreAndSpriteSupport.popRasterState(653);
          if (param0 != 15) {
            field_E = (String[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1_ref), "cm.B(" + param0 + ')');
        }
    }

    static {
        field_z = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
        field_D = new QuickChatParameterType(4, 1, 1, 1);
        field_B = "Names should contain a maximum of 12 characters";
    }
}
