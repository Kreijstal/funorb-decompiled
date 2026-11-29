/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressDialog extends ResizableModalDialog {
    static String field_gb;
    private boolean field_jb;
    private String field_cb;
    static MusicTrack field_ab;
    private String field_bb;
    static RgbSprite field_hb;
    static char[] field_db;
    static RgbSprite[] field_fb;
    private boolean field_kb;
    private StripedProgressWidget field_ib;
    static BitmapFont field_eb;

    final void freezeNormalProgressAnimation(byte param0) {
        this.field_kb = true;
        this.field_ib.field_E = false;
        if (param0 > -71) {
          field_db = (char[]) null;
        }
    }

    final static void returnToLoginForm(boolean param0) {
        String var2 = null;
        String var2Lifetime1;
        if (param0) {
          var2 = (String) null;
          DisplayMode.showLoginFormWithPrefill(false, (String) null, VerticalScrollbar.field_Sb);
          return;
        }
        field_fb = (RgbSprite[]) null;
        var2Lifetime1 = (String) null;
        DisplayMode.showLoginFormWithPrefill(false, (String) null, VerticalScrollbar.field_Sb);
    }

    final void drawDialogBackground(int param0, int param1, int param2) {
        super.drawDialogBackground(param0, param1, param2);
        field_eb.drawCentred(this.field_bb, (this.field_s >> 1) + param2, 103 + param0, 16777215, -1);
        if (null != this.field_cb) {
          SoftwareRasterizer.drawHorizontalLine(param2 + 20, -7 + (120 + param0), 260, 8421504);
          field_eb.drawParagraph(this.field_cb, param2 + 20, param0 + 128, 260, 100, 16777215, -1, 1, 0, field_eb.field_y);
        }
    }

    final void setProgress(float param0, boolean param1, int param2, String param3) {
        RuntimeException var5 = null;
        boolean stackIn_4_1 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_jb != param1) {
            stackIn_4_1 = (param1);
            this.field_jb = stackIn_4_1;
            if (!this.field_jb) {
              this.field_ib.setColours(2113632, 4210752, -1);
              if (this.field_kb) {
                this.field_ib.field_E = false;
              }
            } else {
              this.field_ib.setColours(8405024, 4210752, -1);
              this.field_ib.field_E = true;
            }
          }
          this.field_ib.field_G = (int)(65536.0f * (param0 / 100.0f));
          this.field_bb = param3;
          if (param2 > 126) {
            return;
          }
          this.drawDialogBackground(-60, -80, 35);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("pe.DA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static RememberedLoginMethod[] listRememberedLoginMethods(int param0) {
        if (param0 == 274) {
          return new RememberedLoginMethod[]{AccountConnectionPhase.field_b, DestructibleTileSupport.field_c, MidiPcmStream.field_S};
        }
        ProgressDialog.returnToLoginForm(true);
        return new RememberedLoginMethod[]{AccountConnectionPhase.field_b, DestructibleTileSupport.field_c, MidiPcmStream.field_S};
    }

    final static void writeByteArrayReadRequest(byte param0, int param1) {
        CipherPacketBuffer var2 = AccountRequestIdentifier.field_b;
        if (param0 == 51) {
          var2.writeCipheredByte(19319, param1);
          var2.writeByte(96, 1);
          var2.writeByte(125, 0);
          return;
        }
        ProgressDialog.listRememberedLoginMethods(-61);
        var2.writeCipheredByte(19319, param1);
        var2.writeByte(96, 1);
        var2.writeByte(125, 0);
    }

    ProgressDialog(ModalDialogHost param0, String param1) {
        super(param0, 300, 120);
        int var3_int = 0;
        try {
          this.field_cb = param1;
          if (null != this.field_cb) {
            var3_int = field_eb.textHeight(this.field_cb, 260, field_eb.field_y);
            this.setCenteredSize(300, 15767, var3_int + 150);
          }
          this.field_ib = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_kb = false;
          this.field_jb = false;
          this.field_ib.field_E = true;
          this.addChild(51448, this.field_ib);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "pe.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_eb = null;
        field_db = null;
        if (param0 == 8421504) {
          field_hb = null;
          field_ab = null;
          field_gb = null;
          field_fb = null;
          return;
        }
        ProgressDialog.releaseDeclaredStaticReferences(-49);
        field_hb = null;
        field_ab = null;
        field_gb = null;
        field_fb = null;
    }

    static {
        field_gb = "Play free version";
        field_db = new char[128];
    }
}
