/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameSessionSummary {
    static LetterTile field_p;
    int field_f;
    static String field_o;
    static LetterTile field_d;
    int field_i;
    static char field_n;
    String field_h;
    static String varietyBonusLabel;
    static int field_e;
    private String field_m;
    private int field_b;
    private boolean field_g;
    int[] field_j;
    private long field_c;
    int field_l;
    static int[] field_a;

    final int getSessionRetentionCategory(boolean param0) {
        byte[] var3;
        if (param0) {
          if (this.field_g) {
            return 2;
          }
          if (this.field_i == 2 &&
            this.field_b > 0) {
            return 2;
          }
          if (~this.field_c == ~TileLayoutAndRequestSupport.field_e) {
            return 1;
          }
          if (ContextualRuntimeException.field_c != 2) {
            return 0;
          }
          if (DelayedGamePacket.isPlayerInFriendsList(this.field_m, (byte) 24)) {
            return 1;
          }
          return 0;
        }
        var3 = (byte[]) null;
        GameSessionSummary.computeCrc32(97, (byte) 55, 108, (byte[]) null);
        if (this.field_g) {
          return 2;
        }
        if (this.field_i == 2 &&
          this.field_b > 0) {
          return 2;
        }
        if (~this.field_c == ~TileLayoutAndRequestSupport.field_e) {
          return 1;
        }
        if (ContextualRuntimeException.field_c != 2) {
          return 0;
        }
        if (DelayedGamePacket.isPlayerInFriendsList(this.field_m, (byte) 24)) {
          return 1;
        }
        return 0;
    }

    final static int computeCrc32(int param0, byte param1, int param2, byte[] param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int stackIn_5_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Transmogrify.field_A ? 1 : 0;
        try {
          var4_int = -1;
          var5 = param0;
          var6 = 36 / ((36 - param1) / 45);
          while (param2 > var5) {
            var4_int = var4_int >>> 8 ^ ClientConnectionState.field_f[255 & (param3[var5] ^ var4_int)];
            var5++;
          }
          var4_int = ~var4_int;
          stackIn_5_0 = var4_int;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("sg.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_p = null;
        field_o = null;
        if (param0 <= -87) {
          varietyBonusLabel = null;
          field_a = null;
          field_d = null;
          return;
        }
        byte[] var2 = (byte[]) null;
        GameSessionSummary.computeCrc32(27, (byte) 105, -29, (byte[]) null);
        varietyBonusLabel = null;
        field_a = null;
        field_d = null;
    }

    GameSessionSummary(boolean param0) {
        this.field_g = ContentTransitionDialog.field_bb;
        this.field_i = CheckboxStyle.field_a;
        this.field_l = StartupLogoAndArchiveText.field_d;
        this.field_m = MenuPageLayouts.field_i;
        if (param0) {
          this.field_j = ContentTransitionDialog.field_T;
        } else {
          this.field_j = null;
        }
        this.field_f = ProxyAuthenticationRequiredException.field_b;
        this.field_h = LogoPoseCalculator.field_c;
        this.field_c = LetterTile.field_m;
        this.field_b = FullscreenNoticeType.field_b;
    }

    static {
        field_o = "Friends can be added in multiplayer<nbsp>games";
        field_e = -1;
        varietyBonusLabel = "Variety bonus:";
        field_a = new int[8192];
    }
}
