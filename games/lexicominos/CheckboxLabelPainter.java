/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxLabelPainter implements WidgetRenderer {
    private int field_c;
    private int field_i;
    private int field_e;
    private int field_k;
    private int field_n;
    private int field_r;
    private BitmapFont field_b;
    private int field_a;
    static QuickChatParameterType field_l;
    private int field_s;
    static int field_g;
    private int field_d;
    static DialogTransitionPhase field_f;
    private int field_h;
    static BitmapFont field_m;
    private int field_q;
    static long[] field_o;
    static long[][] field_j;
    static boolean field_p;

    public static void clearStaticReferences(int param0) {
        field_j = (long[][]) null;
        field_l = null;
        field_f = null;
        field_o = null;
        field_m = null;
        if (param0 != 2) {
          field_j = (long[][]) null;
        }
    }

    public final void paintWidget(int param0, int param1, boolean param2, UiWidget param3, int param4) {
        UiWidget stackIn_3_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        CheckboxWidget var11 = null;
        try {
          if (!(param3 instanceof CheckboxWidget)) {
            stackIn_3_0 = null;
          } else {
            stackIn_3_0 = (UiWidget) (param3);
          }
          var11 = (CheckboxWidget) (stackIn_3_0);
          if (var11 != null) {
            param2 = param2 & var11.field_D;
          }
          var7 = 5592405;
          SoftwareRasterizer.fillRectangle(param1 + param3.field_t, param3.field_o + param0, param3.field_j, param3.field_v, this.field_a);
          if (param2) {
            var7 = 16777215;
          }
          var8 = this.field_q + (param1 + param3.field_t);
          var9 = param0 + param3.field_o + this.field_n;
          if (param4 != -3284) {
            this.field_q = 93;
          }
          SoftwareRasterizer.drawRectangleShadow(var8, var9, this.field_r, this.field_h, 5592405);
          SoftwareRasterizer.fillRectangle(var8, var9, this.field_r, this.field_h, var7);
          if (var11.field_C) {
            SoftwareRasterizer.drawLine(var8, var9, var8 + this.field_r, var9 + this.field_h, 1);
            SoftwareRasterizer.drawLine(this.field_r + var8, var9, var8, var9 + this.field_h, 1);
          }
          if (null != this.field_b) {
            var10 = this.field_k + (this.field_q + this.field_r);
            this.field_b.drawParagraph(param3.field_u, param3.field_t + param1 + var10, param0 + (param3.field_o + this.field_e), -var10 - this.field_k + param3.field_j, param3.field_v - (this.field_k << 1), this.field_c, this.field_i, this.field_d, this.field_s, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_18_0 = var6;
          stackIn_18_1 = new StringBuilder().append("fb.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param4).append(')').toString());
        }
    }

    final static PcmStreamMixer getAudioMixer(int param0) {
        if (param0 != 12898) {
          CheckboxLabelPainter.getAudioMixer(-114);
        }
        return RegistrationAgreementPane.field_G;
    }

    final static void ensureRankingRowCapacity(byte param0, int param1, int param2) {
        if (null == PayloadRequestWriter.field_d ||
          !(param2 <= PayloadRequestWriter.field_d.length)) {
          PayloadRequestWriter.field_d = new int[param2 * 2];
        }
        if (DisplayMode.field_g == null ||
          !(DisplayMode.field_g.length >= param2)) {
          DisplayMode.field_g = new int[param2 * 2];
        }
        if (DropTargetWidgetContainer.field_D == null ||
          !(param2 <= DropTargetWidgetContainer.field_D.length)) {
          DropTargetWidgetContainer.field_D = new int[2 * param2];
        }
        if (FullscreenNoticeType.field_a == null ||
          !(FullscreenNoticeType.field_a.length >= param2)) {
          FullscreenNoticeType.field_a = new int[2 * param2];
        }
        if (null == MidiPcmStream.field_N ||
          !(param2 <= MidiPcmStream.field_N.length)) {
          MidiPcmStream.field_N = new int[param2 * 2];
        }
        if (null == WordBoardDictionary.field_j ||
          !(WordBoardDictionary.field_j.length >= param2)) {
          WordBoardDictionary.field_j = new int[2 * param2];
        }
        if (param0 != -107) {
          return;
        }
        if (null == LitMeshRenderer.field_a ||
          !(param1 + param2 <= LitMeshRenderer.field_a.length)) {
          LitMeshRenderer.field_a = new int[(param2 + param1) * 2];
        }
        if (null == PendingRankingRequest.field_h ||
          !(PendingRankingRequest.field_h.length >= param2)) {
          PendingRankingRequest.field_h = new boolean[param2 * 2];
        }
        DisplayNameSelectionPanel.field_D = 2147483647;
        AlternateBase37LoginCredentials.field_o = 0;
        DropTargetWidgetContainer.field_G = -2147483648;
        DialogTransitionPhase.field_a = -2147483648;
        TextLayout.field_d = 2147483647;
    }

    CheckboxLabelPainter(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        this.field_s = 1;
        this.field_d = 1;
        try {
          this.field_b = param0;
          this.field_n = param6;
          this.field_e = param2;
          this.field_i = param4;
          this.field_a = param9;
          this.field_r = param8;
          this.field_c = param3;
          this.field_h = param7;
          this.field_k = param1;
          this.field_q = param5;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "fb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ')');
        }
    }

    static {
        int var1 = 0;
        long var2 = 0L;
        long var4 = 0L;
        long var6 = 0L;
        long var8 = 0L;
        long var10 = 0L;
        long var12 = 0L;
        int var14 = 0;
        field_l = new QuickChatParameterType(14, 0, 4, 1);
        field_f = new DialogTransitionPhase();
        field_o = new long[11];
        field_j = new long[8][256];
        int var0 = 0;
        while (256 > var0) {
            var1 = "ᠣ웨螸ŏ㚦틵祯酒悼鮎ꌌ笵ᷠퟂ⹋﹗ᕷ㟥鿰䫚壉⤊놠殅뵝ჴ쬾է䆋Ᵹ闘ﯮ籦\udd17䞞쨭뼇굚茳挂ꩱ젙䧙守騦㊰햀뻍㑈ｺ遟⁨᪮둔錢擱猒䀈쏬\udba1贽需켫皂혛떯橐䗳ワ㽕ꋪ斺⿀\ude1c﵍鉵ڊ닦ฟ拔ꢖ暈╙葲㥌幸㢌톥댡鰞䏇ﰄ写洍﫟縤㮫츑轎럫㲁铷뤓ⳓ쐃噄義⪻셓\udc0b鵬ㅴ겉ᓡᘺ椉炶탭챂颤⡜".charAt(var0 / 2);
            var2 = 0 == (1 & var0) ? (long)(var1 >>> 8) : (long)(255 & var1);
            var4 = var2 << 1;
            if (!(var4 < 256L)) {
                var4 = var4 ^ 285L;
            }
            var6 = var4 << 1;
            if (var6 >= 256L) {
                var6 = var6 ^ 285L;
            }
            var8 = var2 ^ var6;
            var10 = var6 << 1;
            if (var10 >= 256L) {
                var10 = var10 ^ 285L;
            }
            var12 = var10 ^ var2;
            field_j[0][var0] = CheckboxWidget.bitwiseOr(var12, CheckboxWidget.bitwiseOr(var4 << 8, CheckboxWidget.bitwiseOr(CheckboxWidget.bitwiseOr(var10 << 24, CheckboxWidget.bitwiseOr(CheckboxWidget.bitwiseOr(var6 << 40, CheckboxWidget.bitwiseOr(var2 << 48, var2 << 56)), var2 << 32)), var8 << 16)));
            for (var14 = 1; var14 < 8; var14++) {
                field_j[var14][var0] = CheckboxWidget.bitwiseOr(field_j[var14 - 1][var0] << 56, field_j[-1 + var14][var0] >>> 8);
            }
            var0++;
        }
        field_o[0] = 0L;
        for (var0 = 1; var0 <= 10; var0++) {
            var1 = -8 + 8 * var0;
            field_o[var0] = MeshDepthBuckets.bitwiseXor(MeshDepthBuckets.bitwiseXor(EmailValidationError.bitwiseAnd(65280L, field_j[6][6 + var1]), MeshDepthBuckets.bitwiseXor(MeshDepthBuckets.bitwiseXor(EmailValidationError.bitwiseAnd(4278190080L, field_j[4][var1 + 4]), MeshDepthBuckets.bitwiseXor(MeshDepthBuckets.bitwiseXor(MeshDepthBuckets.bitwiseXor(EmailValidationError.bitwiseAnd(-72057594037927936L, field_j[0][var1]), EmailValidationError.bitwiseAnd(71776119061217280L, field_j[1][1 + var1])), EmailValidationError.bitwiseAnd(280375465082880L, field_j[2][var1 + 2])), EmailValidationError.bitwiseAnd(field_j[3][3 + var1], 1095216660480L))), EmailValidationError.bitwiseAnd(field_j[5][var1 + 5], 16711680L))), EmailValidationError.bitwiseAnd(255L, field_j[7][var1 + 7]));
        }
    }
}
