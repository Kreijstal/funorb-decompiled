/*
 * Decompiled by CFR-JS 0.4.0.
 */
class TextFieldRenderer extends DefaultTextWidgetRenderer {
    static long[] field_t;
    static String field_q;
    static LoginHandshakeStage field_p;
    static String field_s;
    static String field_r;

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != -7392) {
          return;
        }
        field_s = null;
        field_t = null;
        field_q = null;
        field_p = null;
        field_r = null;
    }

    TextFieldRenderer(int param0) {
        this(WidgetStyleProperties.field_V, param0);
    }

    final static Sprite buildFirstDecodedRgbSprite(byte param0) {
        int var1 = 0;
        byte[] var2 = null;
        int[] var3 = null;
        int var4_int = 0;
        Sprite var4 = null;
        int var5 = stellarshard.field_B;
        if (param0 <= -80) {
          var1 = ArchiveLoadStep.field_b[0] * ClientClock.field_d[0];
          var2 = ClientClock.field_b[0];
          var3 = new int[var1];
          for (var4_int = 0; var1 > var4_int; var4_int++) {
            var3[var4_int] = ObjectCacheEntry.field_w[DirectByteStorage.bitwiseAnd(255, (int) var2[var4_int])];
          }
          var4 = new Sprite(StripedProgressWidget.field_G, AccountCreationActions.field_b, ArchiveGroupLoadingStatus.field_c[0], RasterBuffer.field_c[0], ArchiveLoadStep.field_b[0], ClientClock.field_d[0], var3);
          ResizableModalDialog.clearSpriteDecoderScratch((byte) -73);
          return var4;
        }
        return (Sprite) null;
    }

    TextFieldRenderer(BitmapFont param0, int param1) {
        super(param0, 4, 2, 2, 2, param1, -1, 0, 1, param0.field_N, -1, 2147483647, false);
    }

    public final void paintWidget(boolean param0, int param1, int param2, UiWidget param3, int param4) {
        try {
          if (param0) {
            CheckboxWidget.drawBeveledBorder(param3.field_p, param2 + param3.field_k, param3.field_t, param3.field_w + param1, (byte) -103);
          }
          super.paintWidget(param0, param1, param2, param3, param4);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "vg.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    static {
        field_t = new long[32];
        field_q = "Return to game";
        field_s = "Last score: ";
        field_p = new LoginHandshakeStage();
    }
}
