/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InterfaceAndGamePacketState {
    static GameConnectionState field_f;
    static int[] field_g;
    static AccountRequestState field_i;
    static GameConnectionState field_d;
    static String field_e;
    static boolean field_j;
    static int[] field_h;
    static IndexedSprite field_c;
    static String field_b;
    static TriangleMesh[] field_a;

    final static void configureOverlayFontMetrics(byte param0, int param1, int param2, int param3, int param4) {
        LoginMethodPreference.field_d = param2;
        IntrusiveDeque.field_f = param3;
        if (param0 >= -21) {
          return;
        }
        StrongCacheEntry.field_A = param4;
        OverlayLayoutState.field_e = param1;
    }

    final static void clearMeshFaceBucketCounts(int param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          var5 = MouseInputHandler.field_b;
          var1 = var5;
          var2 = param0;
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1_ref), "qc.C(" + param0 + ')');
        }
    }

    final static void setAppletStartupMarker(int param0) {
        LevelSelectionAndSoundState.setAppletStartupMarker((byte) 118, AppletAndFullscreenState.getActiveApplet(param0 ^ 12476));
        if (param0 != 0) {
          field_i = (AccountRequestState) null;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_d = null;
        field_g = null;
        field_c = null;
        if (param0 == 26) {
          field_h = null;
          field_b = null;
          field_e = null;
          field_i = null;
          field_f = null;
          return;
        }
        InterfaceAndGamePacketState.configureOverlayFontMetrics((byte) 37, 124, -19, 37, -63);
        field_h = null;
        field_b = null;
        field_e = null;
        field_i = null;
        field_f = null;
    }

    final static byte[] whirlpoolDigest(byte[] param0, int param1, byte param2, int param3) {
        int var5_int = 0;
        byte[] var4 = null;
        int var7 = 0;
        byte[] var8 = null;
        byte[] stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        WhirlpoolHasher var5 = null;
        byte[] var6 = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param3 > 0) {
            var8 = new byte[param1];
            var4 = var8;
            for (var5_int = 0; param1 > var5_int; var5_int++) {
              var8[var5_int] = param0[param3 + var5_int];
            }
          } else {
            var4 = param0;
          }
          if (param2 >= -39) {
            InterfaceAndGamePacketState.setAppletStartupMarker(-60);
          }
          var5 = new WhirlpoolHasher();
          var5.reset((byte) 0);
          var5.updateBits((long)(param1 * 8), 19668, var4);
          var6 = new byte[64];
          var5.finishDigest(var6, -6, 0);
          stackIn_9_0 = var6;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_12_0 = var4_ref;
          stackIn_12_1 = new StringBuilder().append("qc.D(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_f = new GameConnectionState();
        field_g = new int[]{0, 0};
        field_i = new AccountRequestState();
        field_e = "You are not currently logged in to the<nbsp>game.";
        field_d = new GameConnectionState();
        field_b = "To Customer Support";
        field_j = false;
        field_h = new int[256];
    }
}
