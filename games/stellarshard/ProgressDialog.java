/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressDialog extends ResizableModalDialog {
    private String field_R;
    private boolean field_Q;
    private String field_P;
    private boolean field_S;
    private StripedProgressWidget field_T;

    final void freezeNormalProgressAnimation(int param0) {
        this.field_S = true;
        if (param0 != 29960) {
          return;
        }
        this.field_T.field_B = false;
    }

    final void setProgress(boolean param0, float param1, boolean param2, String param3) {
        RuntimeException var5 = null;
        boolean stackIn_7_1 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param2) {
            this.field_S = true;
          }
          if (this.field_Q == param0) {
            this.field_P = param3;
            this.field_T.field_K = (int)(param1 / 100.0f * 65536.0f);
            return;
          }
          stackIn_7_1 = (param0);
          this.field_Q = stackIn_7_1;
          if (!this.field_Q) {
            this.field_T.setColours(65280, 4210752, 2113632);
            if (this.field_S) {
              this.field_T.field_B = false;
            }
          } else {
            this.field_T.setColours(65280, 4210752, 8405024);
            this.field_T.field_B = true;
          }
          this.field_P = param3;
          this.field_T.field_K = (int)(param1 / 100.0f * 65536.0f);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("ql.I(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final void drawDialogBackground(int param0, int param1, int param2) {
        super.drawDialogBackground(param0, param1, param2);
        DualLinkDequeIterator.field_c.drawCentred(this.field_P, param2 + (this.field_p >> 1), param1 + 103, 16777215, -1);
        if (this.field_R != null) {
          SoftwareRasterizer.drawHorizontalLine(20 + param2, -7 + param1 + 120, 260, 8421504);
          DualLinkDequeIterator.field_c.drawParagraph(this.field_R, 20 + param2, 120 + (param1 + 8), 260, 100, 16777215, -1, 1, 0, DualLinkDequeIterator.field_c.field_N);
        }
    }

    ProgressDialog(ModalDialogHost param0, String param1) {
        super(param0, 300, 120);
        int var3_int = 0;
        try {
          this.field_R = param1;
          if (this.field_R != null) {
            var3_int = DualLinkDequeIterator.field_c.textHeight(this.field_R, 260, DualLinkDequeIterator.field_c.field_N);
            this.setCenteredSize(300, (byte) -107, var3_int + 150);
          }
          this.field_T = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_Q = false;
          this.field_S = false;
          this.field_T.field_B = true;
          this.addChild(4, this.field_T);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ql.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
