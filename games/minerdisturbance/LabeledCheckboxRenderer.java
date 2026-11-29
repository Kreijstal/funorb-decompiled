/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LabeledCheckboxRenderer implements WidgetRenderer {
    private int field_e;
    private int field_i;
    static int field_a;
    static boolean[] field_b;
    private int field_f;
    private int field_m;
    private int field_d;
    private int field_c;
    private int field_h;
    private int field_j;
    private int field_g;
    private int field_k;
    private int field_l;
    private BitmapFont field_n;

    public static void clearStaticReferences(byte param0) {
        int var1 = 93 / ((param0 - 30) / 58);
        field_b = null;
    }

    final static IndexedSprite buildFirstDecodedIndexedSprite(int param0) {
        IndexedSprite var1 = null;
        if (param0 > 76) {
          var1 = new IndexedSprite(AccountTextInput.field_c, SpriteAndAccountValidationState.field_a, QuickChatParameterType.field_d[0], EmailLoginCredentials.field_e[0], SpriteDecodeWidths.field_b[0], MusicPatchEnvelope.field_e[0], ClientException.field_b[0], SavedDataReadRequest.field_p);
          LoginCredentialKind.clearSpriteDecodeBuffers((byte) 24);
          return var1;
        }
        return (IndexedSprite) null;
    }

    public final void paintWidget(int param0, int param1, UiWidget param2, int param3, boolean param4) {
        UiWidget stackIn_5_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        CheckboxWidget var11 = null;
        try {
          if (param0 != 12088) {
            return;
          }
          if (!(param2 instanceof CheckboxWidget)) {
            stackIn_5_0 = null;
          } else {
            stackIn_5_0 = (UiWidget) (param2);
          }
          var11 = (CheckboxWidget) (stackIn_5_0);
          if (var11 != null) {
            param4 = param4 & var11.field_E;
          }
          var7 = 5592405;
          SoftwareRasterizer.fillRectangle(param2.field_u + param1, param3 + param2.field_t, param2.field_v, param2.field_q, this.field_d);
          if (param4) {
            var7 = 16777215;
          }
          var8 = this.field_c + (param1 + param2.field_u);
          var9 = param2.field_t + param3 + this.field_f;
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_i, this.field_j, 5592405);
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_i, this.field_j, var7);
          if (var11.field_H) {
            SoftwareRasterizer.drawLine(var8, var9, this.field_i + var8, var9 + this.field_j, 1);
            SoftwareRasterizer.drawLine(this.field_i + var8, var9, var8, var9 + this.field_j, 1);
          }
          if (null != this.field_n) {
            var10 = this.field_l + this.field_i + this.field_c;
            this.field_n.drawParagraph(param2.field_s, param1 + param2.field_u + var10, this.field_k + param2.field_t + param3, -this.field_l - var10 + param2.field_v, param2.field_q - (this.field_l << 1), this.field_e, this.field_h, this.field_g, this.field_m, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("mk.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static int getKeyboardTickCount(int param0) {
        if (param0 <= 2) {
          return 108;
        }
        return QuickChatPhraseRepository.field_b;
    }

    final static void playMusicAtFullVolume(boolean param0, MusicTrack param1, int param2) {
        try {
          ValidatedTextField.changeMusicTrack(param1, param0, 256, false);
          if (param2 != 0) {
            field_b = (boolean[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "mk.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    LabeledCheckboxRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_m = 1;
        this.field_g = 1;
        try {
          this.field_c = param5;
          this.field_f = param6;
          this.field_i = param8;
          this.field_h = param4;
          this.field_e = param3;
          this.field_j = param7;
          this.field_n = param0;
          this.field_d = param9;
          this.field_k = param2;
          this.field_l = param1;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "mk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        field_b = new boolean[64];
    }
}
