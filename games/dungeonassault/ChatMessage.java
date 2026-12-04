/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatMessage {
    static int field_c;
    static BinaryBitmapFont field_b;
    static boolean field_f;
    static int field_g;
    private int field_h;
    static int[] field_l;
    String field_d;
    int[] field_i;
    private long field_a;
    int field_o;
    private boolean field_k;
    static String field_j;
    int field_n;
    private String field_e;
    int field_m;

    final static int getMenuOverlayTextWidth(byte param0) {
        int var1 = 66 / ((param0 + 40) / 60);
        return -GlowingOrbAnimation.field_b + DungeonLocalizationResources.field_e;
    }

    final static int lookupFixedPointSine(int param0, byte param1) {
        if (param1 != 86) {
          field_f = false;
          return RasterProjectionViewport.field_f[param0 & 2047];
        }
        return RasterProjectionViewport.field_f[param0 & 2047];
    }

    final int getChatMessageDisplayPriority(byte param0) {
        if (this.field_k) {
          return 2;
        }
        if (this.field_n == 2 &&
          0 < this.field_h) {
          return 2;
        }
        if (~this.field_a == ~BufferedSocket.field_l) {
          return 1;
        }
        if (SocialListConnectionState.field_d == 2 &&
          HighscorePlayerNameRecord.isFriendByName(this.field_e, (byte) -17)) {
          return 1;
        }
        if (param0 >= 94) {
          return 0;
        }
        this.getChatMessageDisplayPriority((byte) -110);
        return 0;
    }

    final static int getEmailValidationReplyLength(int param0) {
        if (param0 != 23940) {
          field_l = (int[]) null;
          return 1;
        }
        return 1;
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -38 / ((0 - param0) / 45);
        field_j = null;
        field_b = null;
        field_l = null;
    }

    ChatMessage(boolean param0) {
        this.field_e = IntroSlideshow.field_v;
        this.field_n = GzipDecompressor.field_a;
        this.field_o = RenownRankingEntry.field_d;
        this.field_h = SpriteAnimationPlayer.field_j;
        if (param0) {
          this.field_i = ClientShutdownSupport.field_a;
        } else {
          this.field_i = null;
        }
        this.field_a = ScreenPoint.field_d;
        this.field_d = AnimatedTooltipDisplay.field_t;
        this.field_m = FindDragonDialog.field_w;
        this.field_k = DungeonRoomType.field_l;
    }

    static {
        field_g = 0;
        field_l = new int[8192];
        field_f = true;
        field_j = "Income rate: <col=DB0100><%0> per hour</col>";
    }
}
