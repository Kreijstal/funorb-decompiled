/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxWidget extends InteractiveWidget {
    static String field_P;
    static int[] field_O;
    static String field_J;
    static int[] field_I;
    static String field_K;
    static String field_L;
    static int field_M;
    static int[] field_N;

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        this.field_H = !this.field_H ? true : false;
        super.activateFromInput(param0, param1, param2, param3);
    }

    final static void pushRasterTarget(byte param0) {
        RasterTargetSnapshot var1 = (RasterTargetSnapshot) (DialogFadeOutState.field_g.removeLast(51510));
        if (var1 == null) {
          var1 = new RasterTargetSnapshot();
        }
        var1.captureRasterState(SoftwareRasterizer.field_c, SoftwareRasterizer.field_a, SoftwareRasterizer.field_k, 0, SoftwareRasterizer.field_g, SoftwareRasterizer.field_e, SoftwareRasterizer.field_d, SoftwareRasterizer.field_f);
        int var2 = -89 % ((66 - param0) / 60);
        ClientStartupSupport.field_f.addLast((byte) 121, var1);
    }

    final static void setNoticeCenter(byte param0, int param1, int param2) {
        GrowableIntArray.field_d = param1;
        PlaceRockEditorTool.field_e = param2;
        if (param0 < 74) {
          CheckboxWidget.pushRasterTarget((byte) 82);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_L = null;
        if (param0 == -53) {
          field_P = null;
          field_O = null;
          field_J = null;
          field_N = null;
          field_K = null;
          field_I = null;
          return;
        }
        field_I = (int[]) null;
        field_P = null;
        field_O = null;
        field_J = null;
        field_N = null;
        field_K = null;
        field_I = null;
    }

    CheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_H = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ti.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    private CheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, AccountRequestState.field_c.field_m, param1);
        try {
          this.field_A = AccountRequestState.field_c.field_e;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ti.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void writeIntegerArrayQuery(IntegerArrayQuery param0, boolean param1, int param2) {
        CipherPacketBuffer var3 = null;
        if (!param1) {
          return;
        }
        try {
          var3 = OutgoingGamePacketState.field_c;
          var3.writeCipheredByte((byte) -61, param2);
          var3.writeByte(2, 25564);
          var3.writeByte(0, 25564);
          var3.writeByte(param0.field_n, 25564);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ti.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static Sprite buildFirstDecodedRgbSprite(int param0) {
        int var4_int = 0;
        int var5 = MinerDisturbance.field_ab;
        int var1 = SpriteDecodeWidths.field_b[0] * MusicPatchEnvelope.field_e[0];
        byte[] var2 = ClientException.field_b[0];
        int[] var3 = new int[var1];
        for (var4_int = param0; var1 > var4_int; var4_int++) {
          var3[var4_int] = SavedDataReadRequest.field_p[MineResultsProcessor.bitwiseAnd(255, (int) var2[var4_int])];
        }
        Sprite var4 = new Sprite(AccountTextInput.field_c, SpriteAndAccountValidationState.field_a, QuickChatParameterType.field_d[0], EmailLoginCredentials.field_e[0], SpriteDecodeWidths.field_b[0], MusicPatchEnvelope.field_e[0], var3);
        LoginCredentialKind.clearSpriteDecodeBuffers((byte) -106);
        return var4;
    }

    private CheckboxWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_A = AccountRequestState.field_c.field_e;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "ti.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_P = "Jetpack: Hold <img=25> and <img=17> to fly.";
        field_O = new int[8192];
        field_K = "Names can only contain letters, numbers, spaces and underscores";
        field_L = "Ranking: Arctic Explorer";
        field_N = new int[11];
    }
}
