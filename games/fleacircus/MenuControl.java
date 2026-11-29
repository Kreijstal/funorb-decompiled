/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class MenuControl {
    int field_a;
    int field_l;
    static DraggableWidgetContainer field_e;
    static String field_h;
    int field_d;
    static int field_b;
    int field_o;
    boolean field_i;
    boolean field_c;
    static GameScoreTracker field_p;
    static IntrusiveDeque field_j;
    boolean field_k;
    static String field_m;
    int field_n;
    boolean field_g;
    static AccountRequestState field_f;

    boolean containsPointer(byte param0) {
        if (param0 < 67) {
          return false;
        }
        if (this.field_l > WeightedLruCache.field_f) {
          return false;
        }
        if (this.field_a > LoginCredentials.field_b) {
          return false;
        }
        if (this.field_l + this.field_n < WeightedLruCache.field_f) {
          return false;
        }
        if (this.field_d + this.field_a >= LoginCredentials.field_b) {
          return true;
        }
        return false;
    }

    final static void loadCelebrationSound(int param0) {
        PcmResampler var1 = null;
        PcmResampler var1Lifetime1;
        if (param0 == -14277) {
          var1 = new PcmResampler(22050, AudioOutput.field_a);
          WidgetTheme.field_q = VorbisSample.loadByName(MarkerSliderPainter.field_f, "", "laura_woohoo").decodeAllToPcm().resample(var1);
          return;
        }
        MenuControl.clearStaticReferences(true);
        var1Lifetime1 = new PcmResampler(22050, AudioOutput.field_a);
        WidgetTheme.field_q = VorbisSample.loadByName(MarkerSliderPainter.field_f, "", "laura_woohoo").decodeAllToPcm().resample(var1Lifetime1);
    }

    final static DefaultTextWidgetRenderer getDefaultTextStyle(int param0) {
        if (param0 != 17641) {
          MenuControl.clearStaticReferences(false);
          if (TrigonometricLookupTables.field_e == null) {
            TrigonometricLookupTables.field_e = new DefaultTextWidgetRenderer(AccountDialogState.field_c, 20, 0, 0, 0, 11579568, -1, 0, 0, AccountDialogState.field_c.field_H, -1, 2147483647, true);
            return TrigonometricLookupTables.field_e;
          }
          return TrigonometricLookupTables.field_e;
        }
        if (TrigonometricLookupTables.field_e != null) {
          return TrigonometricLookupTables.field_e;
        }
        TrigonometricLookupTables.field_e = new DefaultTextWidgetRenderer(AccountDialogState.field_c, 20, 0, 0, 0, 11579568, -1, 0, 0, AccountDialogState.field_c.field_H, -1, 2147483647, true);
        return TrigonometricLookupTables.field_e;
    }

    public static void clearStaticReferences(boolean param0) {
        field_j = null;
        field_f = null;
        field_e = null;
        field_m = null;
        field_h = null;
        if (param0) {
          return;
        }
        field_p = null;
    }

    MenuControl() {
        this.field_c = false;
        this.field_i = false;
        this.field_k = true;
        this.field_g = false;
    }

    static {
        field_h = "Log in";
        field_b = 0;
        field_m = "We closed the connection because the game was left unattended for 20 minutes. Please feel free to reconnect immediately if you are there.";
        field_j = new IntrusiveDeque();
        field_f = new AccountRequestState();
    }
}
