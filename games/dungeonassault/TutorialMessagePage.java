/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TutorialMessagePage {
    private String field_j;
    String field_f;
    String field_b;
    static RgbSprite[] field_i;
    static int field_d;
    int field_a;
    private String field_e;
    int field_g;
    static int field_h;
    static RgbSprite field_c;

    final static void detachMouseListeners(byte param0, java.awt.Component param1) {
        try {
          param1.removeMouseListener(DungeonGridDimensions.field_f);
          param1.removeMouseMotionListener(DungeonGridDimensions.field_f);
          param1.removeFocusListener(DungeonGridDimensions.field_f);
          int var2_int = -90 % ((69 - param0) / 55);
          DisplayNameValidationSupport.field_a = 0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "gn.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 194) {
          TutorialMessagePage.clearStaticReferences(3);
          field_i = null;
          field_c = null;
          return;
        }
        field_i = null;
        field_c = null;
    }

    final void refreshTutorialPageLayout(byte param0) {
        int var3 = 0;
        int var3Lifetime1;
        this.field_b = ModalDialog.field_K.substituteNamedPlaceholders(this.field_e, (byte) -48);
        this.field_f = ModalDialog.field_K.substituteNamedPlaceholders(this.field_j, (byte) -48);
        int var2 = MenuTextAndBackdropSupport.countWrappedTextLines(this.field_f, -1, new int[]{194}, ChatMessage.field_b);
        this.field_a = 10 + ChatMessage.field_b.field_H * var2;
        if (param0 > -68) {
          java.awt.Component var4 = (java.awt.Component) null;
          TutorialMessagePage.detachMouseListeners((byte) 33, (java.awt.Component) null);
          if (null == this.field_b) {
            this.field_g = 0;
            return;
          }
          var3 = null != this.field_b ? MenuTextAndBackdropSupport.countWrappedTextLines(this.field_b, -1, new int[]{194}, IntrusiveNode.field_c) : 0;
          this.field_g = var3 * IntrusiveNode.field_c.field_H;
          this.field_a = this.field_a + (IntrusiveNode.field_c.field_H * var3 + 10);
          return;
        }
        if (null == this.field_b) {
          this.field_g = 0;
          return;
        }
        var3Lifetime1 = null != this.field_b ? MenuTextAndBackdropSupport.countWrappedTextLines(this.field_b, -1, new int[]{194}, IntrusiveNode.field_c) : 0;
        this.field_g = var3Lifetime1 * IntrusiveNode.field_c.field_H;
        this.field_a = this.field_a + (IntrusiveNode.field_c.field_H * var3Lifetime1 + 10);
    }

    TutorialMessagePage(String param0, String param1) {
        try {
          this.field_j = param1;
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "gn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = 32;
    }
}
