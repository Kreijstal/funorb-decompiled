/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ReverbCombFilterState {
    int field_b;
    int[] field_c;
    int field_a;

    final void clearDelaySamples() {
        int var1 = 0;
        this.field_b = 0;
        for (var1 = 0; var1 < this.field_c.length; var1++) {
          this.field_c[var1] = 0;
        }
    }

    ReverbCombFilterState(int param0) {
        this.field_c = new int[param0];
    }
}
