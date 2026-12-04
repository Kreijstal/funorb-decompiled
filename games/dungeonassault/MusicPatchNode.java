/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchNode extends IntrusiveNode {
    int field_p;
    static WidgetTransitionPhase field_o;
    int field_J;
    int field_E;
    int field_r;
    PcmSample field_I;
    int field_w;
    int field_u;
    int field_k;
    int field_j;
    int field_G;
    MusicPatchEnvelope field_A;
    int field_m;
    int field_y;
    static String field_n;
    int field_l;
    int field_s;
    int field_H;
    int field_D;
    static int field_z;
    int field_t;
    PcmSampleStream field_v;
    MusicPatch field_x;
    static String[] field_q;
    int field_i;
    static BitmapFont field_C;
    static int[] field_B;
    static String[] field_F;

    final void releaseReferences(boolean param0) {
        this.field_A = null;
        this.field_x = null;
        this.field_I = null;
        if (param0) {
          this.field_v = null;
          return;
        }
        BitmapFont var3 = (BitmapFont) null;
        MusicPatchNode.configureAccountThemeFromSprites(32, 13, -24, -116, -76, (RgbSprite[]) null, 99, (BitmapFont) null, -88, 17, -20, -33, (RgbSprite[]) null, 46, 59, 87, (RgbSprite[]) null, -51, (BitmapFont) null, -61, 66);
        this.field_v = null;
    }

    final static void beginLoginWithCredentials(String param0, int param1, boolean param2, String param3) {
        try {
          FullscreenFocusCanvas.field_i = param0;
          DiskArchiveRequest.field_C = param3;
          DungeonRoomDefinitions.showLoginProgressDialog(23321, MembershipStartupResources.field_a, param2);
          if (param1 > -31) {
            field_q = (String[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "lp.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_q = null;
        field_B = null;
        field_C = null;
        field_F = null;
        if (param0 != 16) {
          return;
        }
        field_o = null;
        field_n = null;
    }

    final static void configureAccountThemeFromSprites(int param0, int param1, int param2, int param3, int param4, RgbSprite[] param5, int param6, BitmapFont param7, int param8, int param9, int param10, int param11, RgbSprite[] param12, int param13, int param14, int param15, RgbSprite[] param16, int param17, BitmapFont param18, int param19, int param20) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        try {
          if (param3 < 68) {
            field_z = -40;
          }
          RaiderDetailsTooltip.configureMenuTheme(new SpriteFrameSkin(param5), param0, param6, param20, param9, param4, param15, param19, param8, param13, param10, new SpriteFrameSkin(param16), param1, param2, 124, param14, param7, new SpriteFrameSkin(param12), param11, param18, param17);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_6_0 = var21;
          stackIn_6_1 = new StringBuilder().append("lp.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',');
          if (param16 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param17).append(',');
          if (param18 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    final static int reverseLowBits(int param0, boolean param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_8_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = DungeonAssault.field_K;
        try {
          if (param1) {
            stackIn_3_0 = -112;
            return stackIn_3_0;
          }
          var3_int = 0;
          while (0 < param0) {
            var3_int = var3_int << 1 | param2 & 1;
            param2 = param2 >>> 1;
            param0--;
          }
          stackIn_8_0 = var3_int;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var3), "lp.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    MusicPatchNode() {
    }

    static {
        field_n = "FAILURE";
        field_o = new WidgetTransitionPhase();
        field_z = 50;
        field_q = new String[]{null, "Events in the dungeon are resolved by checking your raider's skills against those of the room. Raider <%attack> is matched against room <%defence>; <%defence> against <%attack>; <%dodge> against <%snare>; and <%sneak> against <%detect>. The chance of your raider winning depends on its skill level in relation to the room's."};
        field_B = new int[8192];
        field_F = new String[]{null, "A <%raider> will surprise the monster if its <%sneak> roll beats the room's <%detect>."};
    }
}
