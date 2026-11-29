/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatMessage {
    private boolean field_l;
    int field_f;
    int field_c;
    int[] field_i;
    static int field_o;
    static int field_a;
    static int[] field_n;
    static int field_b;
    String field_k;
    private String field_h;
    int field_d;
    private int field_e;
    static ResourceArchive field_g;
    private long field_m;
    static String field_j;

    public static void clearStaticReferences(byte param0) {
        field_n = null;
        field_j = null;
        if (param0 > -9) {
          ChatMessage.clearStaticReferences((byte) -121);
          field_g = null;
          return;
        }
        field_g = null;
    }

    final int getChatMessageRetentionPriority(byte param0) {
        int var2 = 0;
        int var2Lifetime1;
        if (this.field_l) {
          return 2;
        }
        if (this.field_d == 2) {
          if (0 < this.field_e) {
            return 2;
          }
          var2 = -57 / ((53 - param0) / 43);
          if (~FullscreenFocusCanvas.field_h == ~this.field_m) {
            return 1;
          }
          if (RegistrationAgreementPane.field_H != 2) {
            return 0;
          }
          if (!ByteStorage.isIgnoredPlayerName(this.field_h, -153798488)) {
            return 0;
          }
          return 1;
        }
        var2Lifetime1 = -57 / ((53 - param0) / 43);
        if (~FullscreenFocusCanvas.field_h == ~this.field_m) {
          return 1;
        }
        if (RegistrationAgreementPane.field_H != 2) {
          return 0;
        }
        if (!ByteStorage.isIgnoredPlayerName(this.field_h, -153798488)) {
          return 0;
        }
        return 1;
    }

    ChatMessage(boolean param0) {
        this.field_l = GameMenuPage.field_e;
        this.field_k = MenuRasterAndAnimationSupport.field_a;
        this.field_e = ClientNetworkPump.field_c;
        this.field_d = DebouncedFieldValidator.field_d;
        this.field_c = StandardContentDialog.field_X;
        this.field_h = ThreeSliceButtonPainter.field_v;
        this.field_m = GameAppletShell.field_l;
        if (!param0) {
          this.field_i = null;
        } else {
          this.field_i = GuestPlayState.field_c;
        }
        this.field_f = WeightedLruCache.field_b;
    }

    static {
        field_n = new int[4];
        IntrusiveDequeCursor.setSlideshowTiming((byte) -84, 50);
        field_j = "Play the game without logging in just yet";
    }
}
