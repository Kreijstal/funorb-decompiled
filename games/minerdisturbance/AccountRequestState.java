/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountRequestState {
    static int field_k;
    static String field_a;
    static String field_j;
    static PacketBuffer field_f;
    static boolean field_b;
    static AccountRequestState field_h;
    static ProgressDialog field_e;
    static boolean field_d;
    static int field_g;
    static String field_i;
    static WidgetTheme field_c;

    public static void releaseStatics(byte param0) {
        field_j = null;
        field_a = null;
        field_h = null;
        field_f = null;
        if (param0 <= 125) {
          AccountRequestState.releaseStatics((byte) 110);
        }
        field_c = null;
        field_e = null;
        field_i = null;
    }

    final static void drawCenteredGradientText(String param0, int param1, int param2, int param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = MinerDisturbance.field_ab;
        try {
          PacketBuffer.field_n.field_T[0][ClientMetricsRequest.field_p] = 0;
          PacketBuffer.field_n.field_T[0][PlaceIronOreEditorTool.field_b] = 14540253;
          for (var4_int = param2; var4_int < PacketBuffer.field_n.field_G; var4_int++) {
            var5 = 169 + -76 * var4_int / PacketBuffer.field_n.field_G;
            PacketBuffer.field_n.field_T[0][SpriteAndAccountValidationState.field_e] = SpriteState.bitwiseOr(SpriteState.bitwiseOr(var5 << 8, var5 << 16), var5);
            SoftwareRasterizer.setClip(0, param3 - PacketBuffer.field_n.field_G + var4_int, 640, -PacketBuffer.field_n.field_G + param3 + var4_int + 1);
            PacketBuffer.field_n.drawCentred(param0, param1, param3, 0, -1);
          }
          SoftwareRasterizer.resetClip();
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "bd.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = true;
        field_a = "Ranking: Polar Prince";
        field_i = "Hard hat: Protection from falling rock.";
    }
}
