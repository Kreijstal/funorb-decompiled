/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ve {
    static s[] field_b;
    static String field_a;

    final static String a(boolean param0) {
        if (AccountCreationResultPanel.field_fb == ht.field_k) {
          return FixedFunctionOpenGlTexture.field_e;
        }
        if (!ModalDialog.field_x.a(false)) {
          return ModalDialog.field_x.b(2);
        }
        if (!param0) {
          ve.a((byte) -55, 101);
          if (AccountCreationResultPanel.field_fb == OpenGlEffectTextureData.field_c) {
            return ModalDialog.field_x.b(2);
          }
          return se.field_a;
        }
        if (AccountCreationResultPanel.field_fb == OpenGlEffectTextureData.field_c) {
          return ModalDialog.field_x.b(2);
        }
        return se.field_a;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_a = null;
        int var1 = 101 % ((-44 - param0) / 35);
    }

    final static void a(byte param0, int param1) {
        RendererManager.field_c = param1;
        if (mg.field_d != null) {
          mg.field_d.setMasterVolume(param1, false);
        }
        if (param0 == 43) {
          if (null != DualLinkNode.field_e) {
            DualLinkNode.field_e.setVolume((byte) 125, param1);
          }
          return;
        }
    }

    static {
        field_a = "Next";
    }
}
