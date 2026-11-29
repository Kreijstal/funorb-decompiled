/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressDialog extends ResizableModalDialog {
    static int field_cb;
    private String field_db;
    private String field_X;
    static int field_ab;
    static ResourceArchive field_eb;
    private boolean field_fb;
    private boolean field_Y;
    private StripedProgressWidget field_W;
    static String[] field_gb;
    static ChatRecordAndNameSuggestionText[] field_bb;
    static int field_Z;
    static Sprite field_V;

    final void setProgress(String param0, boolean param1, float param2, boolean param3) {
        try {
          if ((!this.field_Y ? 1 : 0) == (param1 ? 1 : 0)) {
            this.field_Y = param1 ? true : false;
            if (this.field_Y) {
              this.field_W.setColours(8405024, 2, 4210752);
              this.field_W.field_D = true;
            } else {
              this.field_W.setColours(2113632, 2, 4210752);
              if (this.field_fb) {
                this.field_W.field_D = false;
              }
            }
          }
          this.field_W.field_x = (int)(param2 / 100.0f * 65536.0f);
          if (!param3) {
            this.freezeNormalProgressAnimation(37);
          }
          this.field_db = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "lf.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void freezeNormalProgressAnimation(int param0) {
        this.field_fb = true;
        if (param0 == 260) {
          this.field_W.field_D = false;
          return;
        }
        field_V = (Sprite) null;
        this.field_W.field_D = false;
    }

    ProgressDialog(ModalDialogHost param0, String param1) {
        super(param0, 300, 120);
        int var3_int = 0;
        try {
          this.field_X = param1;
          if (null != this.field_X) {
            var3_int = AwtRasterBuffer.field_a.textHeight(this.field_X, 260, AwtRasterBuffer.field_a.field_p);
            this.setCenteredSize(300, (byte) 57, var3_int + 150);
          }
          this.field_W = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_Y = false;
          this.field_fb = false;
          this.field_W.field_D = true;
          this.addChild(true, this.field_W);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "lf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawDialogBackground(int param0, byte param1, int param2) {
        int var4 = -66 % ((param1 + 57) / 53);
        super.drawDialogBackground(param0, (byte) -127, param2);
        AwtRasterBuffer.field_a.drawCentred(this.field_db, param0 + (this.field_i >> 1), param2 + 103, 16777215, -1);
        if (null == this.field_X) {
          return;
        }
        SoftwareRasterizer.drawHorizontalLine(param0 + 20, 120 + param2 - 7, 260, 8421504);
        AwtRasterBuffer.field_a.drawParagraph(this.field_X, param0 + 20, 120 + (param2 + 8), 260, 100, 16777215, -1, 1, 0, AwtRasterBuffer.field_a.field_p);
    }

    public static void clearStaticReferences(boolean param0) {
        field_gb = null;
        field_eb = null;
        if (!param0) {
          field_V = null;
          field_bb = null;
          return;
        }
        field_gb = (String[]) null;
        field_V = null;
        field_bb = null;
    }

    static {
        field_cb = 0;
        field_ab = 0;
        field_gb = new String[]{"Connection lost - attempting to reconnect", "Connection lost - attempting to reconnect.", "Connection lost - attempting to reconnect..", "Connection lost - attempting to reconnect..."};
    }
}
