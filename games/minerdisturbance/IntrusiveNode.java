/*
 * Decompiled by CFR-JS 0.4.0.
 */
class IntrusiveNode {
    static int[] field_h;
    IntrusiveNode field_c;
    static GzipDecompressor field_g;
    long field_d;
    static int field_a;
    IntrusiveNode field_f;
    static int[] field_i;
    static boolean[] field_j;
    static boolean[] field_e;
    static Sprite field_b;
    static int[] field_l;
    static int[] field_m;
    static boolean[] field_k;

    final boolean isLinked(int param0) {
        if (this.field_c == null) {
          return false;
        }
        if (param0 < 115) {
          this.unlink(95);
          return true;
        }
        return true;
    }

    public static void clearStaticReferences(int param0) {
        field_m = null;
        field_i = null;
        field_b = null;
        field_e = null;
        field_l = null;
        field_k = null;
        if (param0 == 2) {
          field_g = null;
          field_j = null;
          field_h = null;
          return;
        }
    }

    final static void updateMineHintPopups(boolean param0, int param1) {
        int var3 = MinerDisturbance.field_ab;
        if (param1 != 2) {
          return;
        }
        MineHintPopup var4 = (MineHintPopup) (LoginCredentialKind.field_c.beginForward(106));
        if (var4 != null) {
          var4.advancePopupAnimation(param0, (byte) 41);
          return;
        }
        var4 = (MineHintPopup) (DebouncedFieldValidator.field_b.beginForward(127));
        if (var4 != null) {
          var4.advancePopupAnimation(param0, (byte) 37);
          if (var4.shouldRemovePopup(3)) {
            DebouncedFieldValidator.field_b.removeFirst(63854);
            return;
          }
          return;
        }
        MineHintTimingNode.field_u = MineHintTimingNode.field_u + 1;
        if (MineHintTimingNode.field_u <= 1500) {
          return;
        }
        if (!ValidatedTextField.field_X[23]) {
          MineHintAndSpriteState.queueMineHintIfEligible(true, 23, -1, -1);
          return;
        }
        MineHintAndSpriteState.queueMineHintIfEligible(true, 22, -1, -1);
    }

    final void unlink(int param0) {
        if (null == this.field_c) {
          return;
        }
        this.field_c.field_f = this.field_f;
        this.field_f.field_c = this.field_c;
        if (param0 == 34) {
          this.field_f = null;
          this.field_c = null;
          return;
        }
    }

    static {
        int var0 = 0;
        int var0Lifetime1;
        field_a = 0;
        field_g = new GzipDecompressor();
        field_i = new int[34];
        field_m = new int[34];
        field_k = new boolean[34];
        field_j = new boolean[34];
        field_e = new boolean[34];
        field_m[11] = 2;
        field_m[27] = 2;
        field_m[23] = 2;
        field_m[16] = 5;
        field_m[7] = 3;
        field_m[31] = 5;
        field_m[22] = 3;
        field_m[4] = 2;
        field_m[28] = 3;
        field_m[18] = 2;
        field_m[2] = 5;
        field_m[12] = 3;
        field_m[30] = 5;
        field_m[9] = 3;
        field_m[3] = 10;
        field_m[8] = 3;
        field_m[24] = 2;
        field_m[29] = 3;
        field_m[1] = 3;
        field_m[32] = 2;
        field_m[14] = 2;
        field_m[10] = 1;
        field_m[20] = 5;
        field_m[5] = 2;
        field_m[0] = 2;
        field_m[15] = 3;
        field_m[19] = 3;
        field_m[17] = 10;
        field_m[33] = 3;
        field_m[13] = 5;
        field_m[26] = 3;
        field_m[6] = 2;
        field_m[25] = 1;
        field_m[21] = 3;
        for (var0 = 0; var0 < 34; var0++) {
          field_i[var0] = 100 * field_m[var0];
        }
        int var1 = 14;
        var0Lifetime1 = var1;
        while (29 >= var1) {
          field_e[var1] = true;
          var1++;
        }
        field_j[22] = true;
        field_k[17] = true;
        field_j[30] = true;
        field_k[23] = true;
        field_k[32] = true;
        field_j[25] = true;
    }
}
