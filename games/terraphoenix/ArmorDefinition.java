/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArmorDefinition {
    static EmailValidationError field_j;
    String field_b;
    int field_f;
    static int field_h;
    String field_m;
    int field_d;
    String field_a;
    int field_g;
    boolean field_l;
    boolean field_e;
    String field_i;
    static int field_c;
    String field_k;

    public static void resetStaticState(int param0) {
        field_j = null;
        if (param0 != -2) {
          field_h = 12;
        }
    }

    ArmorDefinition(int param0) {
        int var2;
        this.field_b = "";
        this.field_l = false;
        this.field_f = 0;
        this.field_e = false;
        this.field_m = "";
        this.field_a = "";
        this.field_i = "";
        this.field_k = "";
        this.field_m = ModalDialog.field_H[param0];
        this.field_b = InstructionPanelArtwork.field_e[param0];
        this.field_k = WidgetStyleLayer.field_f[param0];
        this.field_a = StandardContentDialog.field_jb[param0];
        var2 = param0;
        if (var2 == 0) {
          this.field_l = true;
          this.field_i = PasswordFieldStyle.field_C;
          this.field_g = 5;
        } else {
          if (var2 == 1) {
            this.field_l = true;
            this.field_g = 50;
            this.field_e = true;
            this.field_i = IsaacCipher.field_j;
            this.field_f = 15;
          } else {
            if (var2 == 2) {
              this.field_f = 20;
              this.field_i = BattleMessage.field_e;
              this.field_g = 100;
              this.field_e = true;
            } else {
              if (var2 == 3) {
                this.field_i = ArchiveProvider.field_e;
                this.field_g = 100;
                this.field_e = true;
                this.field_d = 50;
                this.field_f = 25;
              }
            }
          }
        }
    }

    static {
        field_j = new EmailValidationError();
    }
}
