/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientException extends RuntimeException {
    String context;
    static int[] field_g;
    static String field_f;
    static RgbSprite[] field_e;
    static IndexedSprite[] field_b;
    static int field_c;
    Throwable cause;

    final static void configureMembershipBenefitsLayout(int param0, int param1, byte param2, int param3, int param4, RgbSprite param5, int param6, int param7, int param8) {
        try {
          if (param2 > -91) {
            field_e = (RgbSprite[]) null;
          }
          TitleScreenResources.field_e = param6;
          ClientDisplaySupport.field_d = param0;
          InteractiveWidget.field_z = param5;
          ResizableModalDialog.field_db = param1;
          QuickChatPhraseRepository.field_a = param3;
          KeyboardInput.field_a = param7;
          PowerUpPickup.field_l = param8;
          StripedProgressWidget.field_B = param4;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "gl.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_f = null;
          field_e = null;
          field_g = null;
          field_b = null;
          return;
        }
        ClientException.clearStaticReferences(false);
        field_f = null;
        field_e = null;
        field_g = null;
        field_b = null;
    }

    ClientException(Throwable param0, String param1) {
        this.context = param1;
        this.cause = param0;
    }

    static {
        field_f = "Create a free account to start using this feature";
        field_g = new int[8192];
        field_b = new IndexedSprite[1];
        field_c = -1;
    }
}
