/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryLinkDeque {
    static MenuSelectionInput field_c;
    private DualLinkNode field_b;
    private DualLinkNode field_e;
    static int field_d;
    static int field_a;

    final DualLinkNode removeFirst(int param0) {
        DualLinkNode var2 = this.field_b.field_h;
        if (var2 == this.field_b) {
          return null;
        }
        if (param0 == -31914) {
          var2.unlinkSecondary((byte) -109);
          return var2;
        }
        field_d = 111;
        var2.unlinkSecondary((byte) -109);
        return var2;
    }

    final static void openAccountPromptFromMenu(int param0) {
        PendingServiceAcknowledgement.resetAccountDialogState((byte) 115);
        AccountInputAndLoginState.field_d = true;
        AccountRegistrationPanel.field_I = true;
        ResourceArchive.field_f.closeAllDialogs(param0 ^ -12743);
        if (param0 == -19317) {
          SoundEffectsAndDateLabels.showAccountPrompt(false, LabeledWidgetContainer.field_E, param0 + 21019);
          return;
        }
    }

    final DualLinkNode beginForward(byte param0) {
        DualLinkNode var2 = null;
        DualLinkNode var2Lifetime1;
        if (param0 <= 107) {
          SecondaryLinkDeque.clearStaticReferences(81);
          var2 = this.field_b.field_h;
          if (this.field_b != var2) {
            this.field_e = var2.field_h;
            return var2;
          }
          this.field_e = null;
          return null;
        }
        var2Lifetime1 = this.field_b.field_h;
        if (this.field_b != var2Lifetime1) {
          this.field_e = var2Lifetime1.field_h;
          return var2Lifetime1;
        }
        this.field_e = null;
        return null;
    }

    final int countNodes(byte param0) {
        int var2 = 0;
        DualLinkNode var3 = null;
        int var4 = Transmogrify.field_A ? 1 : 0;
        DualLinkNode var3Lifetime1;
        int var2Lifetime1;
        if (param0 == 16) {
          var2 = 0;
          var3 = this.field_b.field_h;
          while (this.field_b != var3) {
            var3 = var3.field_h;
            var2++;
          }
          return var2;
        }
        this.field_b = (DualLinkNode) null;
        var2Lifetime1 = 0;
        var3Lifetime1 = this.field_b.field_h;
        while (this.field_b != var3Lifetime1) {
          var3Lifetime1 = var3Lifetime1.field_h;
          var2Lifetime1++;
        }
        return var2Lifetime1;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -81) {
          return;
        }
        field_c = null;
    }

    final DualLinkNode nextForward(int param0) {
        DualLinkNode var2 = null;
        DualLinkNode var2Lifetime1;
        if (param0 < 80) {
          this.field_e = (DualLinkNode) null;
          var2 = this.field_e;
          if (this.field_b == var2) {
            this.field_e = null;
            return null;
          }
          this.field_e = var2.field_h;
          return var2;
        }
        var2Lifetime1 = this.field_e;
        if (this.field_b == var2Lifetime1) {
          this.field_e = null;
          return null;
        }
        this.field_e = var2Lifetime1.field_h;
        return var2Lifetime1;
    }

    final void addLast(byte param0, DualLinkNode param1) {
        try {
          if (param1.field_g != null) {
            param1.unlinkSecondary((byte) -116);
          }
          if (param0 != -128) {
            field_a = 94;
          }
          param1.field_g = this.field_b.field_g;
          param1.field_h = this.field_b;
          param1.field_g.field_h = param1;
          param1.field_h.field_g = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "bk.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public SecondaryLinkDeque() {
        this.field_b = new DualLinkNode();
        this.field_b.field_g = this.field_b;
        this.field_b.field_h = this.field_b;
    }

    static {
        field_c = new MenuSelectionInput(1);
        field_d = 50;
        field_a = 0;
    }
}
