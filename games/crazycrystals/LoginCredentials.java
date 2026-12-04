/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static RgbSprite[] field_b;
    static String field_h;
    static PcmSample field_d;
    static int field_e;
    static ResourceArchive field_c;
    static int field_a;
    static ResourceArchive field_g;
    static String field_f;

    abstract void writeLoginCredentials(PacketBuffer param0, byte param1);

    abstract LoginRequestType getLoginRequestType(int param0);

    public static void resetStaticState(int param0) {
        if (param0 < -86) {
          field_d = null;
          field_g = null;
          field_b = null;
          field_h = null;
          field_c = null;
          field_f = null;
          return;
        }
        field_a = -24;
        field_d = null;
        field_g = null;
        field_b = null;
        field_h = null;
        field_c = null;
        field_f = null;
    }

    final static void loadForegroundTileSprites(int param0, ResourceArchive param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = CrazyCrystals.field_B;
        try {
          if (FirstTryBonus.field_g == null) {
            FirstTryBonus.field_g = new RgbSprite[4][];
            StickyBall.field_v = new int[10];
            StickyBall.field_v[2] = 8;
            StickyBall.field_v[7] = 12;
            StickyBall.field_v[6] = 8;
            StickyBall.field_v[1] = 4;
            StickyBall.field_v[5] = 4;
            StickyBall.field_v[9] = 12;
          }
          if (param0 >= -99) {
            LoginCredentials.resetStaticState(-23);
          }
          for (var2_int = 0; var2_int < 4; var2_int++) {
            if (null == FirstTryBonus.field_g[var2_int]) {
              FirstTryBonus.field_g[var2_int] = FullscreenNoticeType.loadNamedRgbSprites(-1, PlayerAndAccountResultSupport.field_d[var2_int], "", param1);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("mg.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    static {
        field_h = "Hole";
        field_e = 100;
        field_f = "Please check if address is correct";
    }
}
