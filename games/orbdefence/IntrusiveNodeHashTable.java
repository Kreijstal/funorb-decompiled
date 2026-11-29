/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveNodeHashTable {
    private IntrusiveNode field_g;
    private int field_h;
    private int field_d;
    private IntrusiveNode[] field_e;
    private IntrusiveNode field_c;
    static java.awt.Frame field_b;
    static String field_f;
    static PcmSample[] field_a;

    final void put(long param0, byte param1, IntrusiveNode param2) {
        IntrusiveNode var5 = null;
        try {
          if (param2.field_c != null) {
            param2.unlink(57);
          }
          var5 = this.field_e[(int)((long)(this.field_d - 1) & param0)];
          param2.field_c = var5.field_c;
          param2.field_e = var5;
          param2.field_c.field_e = param2;
          int var6 = 4 / ((param1 + 48) / 34);
          param2.field_e.field_c = param2;
          param2.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "mh.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final IntrusiveNode next(byte param0) {
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int var3;
        IntrusiveNode var4;
        IntrusiveNode var5;
        IntrusiveNode var17;
        IntrusiveNode var18;
        IntrusiveNode var22;
        IntrusiveNode var31;
        var3 = OrbDefence.field_D ? 1 : 0;
        if (this.field_h <= 0) {
          if (param0 < -55) {
            do {
              if (this.field_h >= this.field_d) {
                return null;
              }
              fieldTemp$2 = this.field_h;
              this.field_h = this.field_h + 1;
              var4 = this.field_e[fieldTemp$2].field_e;
              var17 = var4;
            } while (var4 == this.field_e[this.field_h - 1]);
            this.field_c = var17.field_e;
            return var17;
          }
          this.first((byte) 19);
          do {
            if (this.field_h >= this.field_d) {
              return null;
            }
            fieldTemp$3 = this.field_h;
            this.field_h = this.field_h + 1;
            var4 = this.field_e[fieldTemp$3].field_e;
            var5 = var4;
          } while (var4 == this.field_e[this.field_h - 1]);
          this.field_c = var5.field_e;
          return var5;
        }
        if (this.field_e[-1 + this.field_h] != this.field_c) {
          var31 = this.field_c;
          this.field_c = var31.field_e;
          return var31;
        }
        if (param0 < -55) {
          do {
            if (this.field_h >= this.field_d) {
              return null;
            }
            fieldTemp$1 = this.field_h;
            this.field_h = this.field_h + 1;
            var4 = this.field_e[fieldTemp$1].field_e;
            var18 = var4;
          } while (var4 == this.field_e[this.field_h - 1]);
          this.field_c = var18.field_e;
          return var18;
        }
        this.first((byte) 19);
        do {
          if (this.field_h >= this.field_d) {
            return null;
          }
          fieldTemp$0 = this.field_h;
          this.field_h = this.field_h + 1;
          var4 = this.field_e[fieldTemp$0].field_e;
          var22 = var4;
        } while (var4 == this.field_e[this.field_h - 1]);
        this.field_c = var22.field_e;
        return var22;
    }

    final static void showCredentialLoginProgress(byte param0) {
        StandardContentDialog.showLoginProgressForCredentials(-1, ModalDialogHost.field_G, CheckboxWidget.field_H, true);
        DefaultTextWidgetRenderer.field_j = true;
        if (param0 == -57) {
          return;
        }
        IntrusiveNodeHashTable.showCredentialLoginProgress((byte) -116);
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_a = null;
        field_b = null;
        if (param0 == 1) {
          return;
        }
        field_b = (java.awt.Frame) null;
    }

    final IntrusiveNode first(byte param0) {
        if (param0 < 115) {
          this.first((byte) -8);
          this.field_h = 0;
          return this.next((byte) -108);
        }
        this.field_h = 0;
        return this.next((byte) -108);
    }

    IntrusiveNodeHashTable(int param0) {
        int var2 = 0;
        IntrusiveNode dupTemp$1 = null;
        IntrusiveNode var3;
        this.field_h = 0;
        this.field_d = param0;
        this.field_e = new IntrusiveNode[param0];
        for (var2 = 0; var2 < param0; var2++) {
          dupTemp$1 = new IntrusiveNode();
          var3 = dupTemp$1;
          this.field_e[var2] = dupTemp$1;
          var3.field_e = var3;
          var3.field_c = var3;
        }
    }

    final IntrusiveNode findByKey(long param0, int param1) {
        IntrusiveNode var5 = null;
        int var6 = OrbDefence.field_D ? 1 : 0;
        if (param1 != -1) {
          return (IntrusiveNode) null;
        }
        IntrusiveNode var4 = this.field_e[(int)(param0 & (long)(-1 + this.field_d))];
        this.field_g = var4.field_e;
        while (this.field_g != var4) {
          if (~this.field_g.field_d == ~param0) {
            var5 = this.field_g;
            this.field_g = this.field_g.field_e;
            return var5;
          }
          this.field_g = this.field_g.field_e;
        }
        this.field_g = null;
        return null;
    }

    static {
        field_f = "Please try again in a few minutes.";
    }
}
