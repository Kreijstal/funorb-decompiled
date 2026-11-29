/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientClockAndStartupResources {
    static String field_f;
    static java.math.BigInteger field_c;
    static String field_d;
    static RgbSprite field_e;
    static int field_b;
    static ResourceArchive field_a;

    public static void clearDeclaredStaticReferences(boolean param0) {
        field_c = null;
        if (param0) {
          field_e = null;
          field_a = null;
          field_f = null;
          field_d = null;
          return;
        }
        ClientClockAndStartupResources.correctedCurrentTimeMillis(8);
        field_e = null;
        field_a = null;
        field_f = null;
        field_d = null;
    }

    final static void decreaseMenuMusicVolume(byte param0) {
        if (PlayerStatsRequest.field_i <= 10) {
          MusicVolumeAndNamedTextResources.setMusicVolume(0, -12);
          if (param0 <= 96) {
            ClientClockAndStartupResources.correctedCurrentTimeMillis(78);
            return;
          }
          return;
        }
        MusicVolumeAndNamedTextResources.setMusicVolume(-10 + PlayerStatsRequest.field_i, -22);
        if (param0 <= 96) {
          ClientClockAndStartupResources.correctedCurrentTimeMillis(78);
          return;
        }
    }

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        long var1 = 0L;
        long var1Lifetime1;
        if (param0 >= 21) {
          var1 = System.currentTimeMillis();
          if (!(var1 >= IntrusiveNode.field_c)) {
            NanoFrameTimer.field_m = NanoFrameTimer.field_m + (IntrusiveNode.field_c - var1);
          }
          IntrusiveNode.field_c = var1;
          return NanoFrameTimer.field_m + var1;
        }
        ClientClockAndStartupResources.decreaseMenuMusicVolume((byte) -72);
        var1Lifetime1 = System.currentTimeMillis();
        if (!(var1Lifetime1 >= IntrusiveNode.field_c)) {
          NanoFrameTimer.field_m = NanoFrameTimer.field_m + (IntrusiveNode.field_c - var1Lifetime1);
        }
        IntrusiveNode.field_c = var1Lifetime1;
        return NanoFrameTimer.field_m + var1Lifetime1;
    }

    static {
        field_d = "Mouse over an icon for details";
        field_f = "Resume Game";
        field_c = new java.math.BigInteger("6757747274818513864204534133465045479284128469717186816691454417744823753827902036844748836683348383638677747113757906301249837209713747402067689777172847");
        field_e = new RgbSprite(540, 140);
        field_b = 10;
    }
}
