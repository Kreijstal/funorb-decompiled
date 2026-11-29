/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryNodeHashTable {
    private int field_e;
    static IntrusiveDeque field_c;
    private DualLinkNode field_b;
    static String[] field_f;
    private DualLinkNode[] field_a;
    static String field_d;
    static int field_g;
    private long field_h;

    final void put(long param0, boolean param1, DualLinkNode param2) {
        DualLinkNode var5 = null;
        try {
          if (null != param2.field_q) {
            param2.unlinkSecondary((byte) -105);
          }
          var5 = this.field_a[(int)(param0 & (long)(-1 + this.field_e))];
          param2.field_t = var5;
          if (!param1) {
            DualLinkNode var6 = (DualLinkNode) null;
            this.put(23L, true, (DualLinkNode) null);
          }
          param2.field_q = var5.field_q;
          param2.field_q.field_t = param2;
          param2.field_t.field_q = param2;
          param2.field_p = param0;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "om.E(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void clearNoticeDialogState(int param0) {
        AccountRegistrationPanel.field_N = null;
        MusicPatchNode.field_C = false;
        MineAchievementMenu.field_c = null;
        if (param0 == -22126) {
          MouseWheelInput.field_g = null;
          field_f = null;
          return;
        }
        field_g = 40;
        MouseWheelInput.field_g = null;
        field_f = null;
    }

    final DualLinkNode findFirstByKey(int param0, long param1) {
        DualLinkNode var4;
        DualLinkNode var5;
        int var6;
        var6 = MinerDisturbance.field_ab;
        this.field_h = param1;
        var4 = this.field_a[(int)((long)(this.field_e - 1) & param1)];
        this.field_b = var4.field_t;
        if (param0 != -7895) {
          return (DualLinkNode) null;
        }
        while (true) {
          if (var4 == this.field_b) {
            this.field_b = null;
            return null;
          }
          if (~this.field_b.field_p != ~param1) {
            this.field_b = this.field_b.field_t;
            continue;
          }
          break;
        }
        var5 = this.field_b;
        this.field_b = this.field_b.field_t;
        return var5;
    }

    final static void drawActiveMineHints(byte param0) {
        MineHintPopup var2 = null;
        MineHintPopup var2Lifetime1;
        MineHintPopup var2Lifetime2;
        MineHintPopup var2Lifetime3;
        if (param0 <= -89) {
          var2 = (MineHintPopup) (DebouncedFieldValidator.field_b.beginForward(94));
          if (var2 != null) {
            var2.drawPopup((byte) 94);
          }
          var2Lifetime3 = (MineHintPopup) (LoginCredentialKind.field_c.beginForward(117));
          if (var2Lifetime3 != null) {
            var2Lifetime3.drawPopup((byte) 94);
          }
          return;
        }
        field_d = (String) null;
        var2Lifetime1 = (MineHintPopup) (DebouncedFieldValidator.field_b.beginForward(94));
        if (var2Lifetime1 != null) {
          var2Lifetime1.drawPopup((byte) 94);
        }
        var2Lifetime2 = (MineHintPopup) (LoginCredentialKind.field_c.beginForward(117));
        if (var2Lifetime2 != null) {
          var2Lifetime2.drawPopup((byte) 94);
        }
    }

    final DualLinkNode findNextByKey(int param0) {
        DualLinkNode var2;
        DualLinkNode var3;
        int var4;
        var4 = MinerDisturbance.field_ab;
        if (this.field_b == null) {
          return null;
        }
        var2 = this.field_a[(int)(this.field_h & (long)(this.field_e - param0))];
        while (true) {
          if (this.field_b == var2) {
            this.field_b = null;
            return null;
          }
          if (this.field_b.field_p != this.field_h) {
            this.field_b = this.field_b.field_t;
            continue;
          }
          break;
        }
        var3 = this.field_b;
        this.field_b = this.field_b.field_t;
        return var3;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_d = null;
        field_f = null;
        if (param0 == 0) {
          return;
        }
        field_d = (String) null;
    }

    SecondaryNodeHashTable(int param0) {
        int var2 = 0;
        DualLinkNode dupTemp$1 = null;
        DualLinkNode var3;
        this.field_a = new DualLinkNode[param0];
        this.field_e = param0;
        for (var2 = 0; param0 > var2; var2++) {
          dupTemp$1 = new DualLinkNode();
          var3 = dupTemp$1;
          this.field_a[var2] = dupTemp$1;
          var3.field_t = var3;
          var3.field_q = var3;
        }
    }

    static {
        field_d = "Crampons: Grants grip on ice.";
    }
}
