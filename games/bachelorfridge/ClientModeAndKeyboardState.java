/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientModeAndKeyboardState extends LobbySpectateAndArchiveState {
    static Sprite[] field_l;
    static int field_m;

    final static boolean pollKeyboardSnapshotEvent(int param0) {
        Object var1 = null;
        Object var1_ref = null;
        Throwable var2 = null;
        boolean stackIn_5_0 = false;
        Throwable decompiledCaughtException = null;
        var1_ref = TextLayout.field_e;
        synchronized (var1_ref) {
          if (DefaultWidgetRenderer.field_q == HazmatEvent.field_s) {
            return false;
          }
          TileSpriteParticleAnimation.field_k = RatedQueueAndKeyboardState.field_a[DefaultWidgetRenderer.field_q];
          DefeatedCreatureEntry.field_j = DefeatedCreatureEntry.field_i[DefaultWidgetRenderer.field_q];
          DefaultWidgetRenderer.field_q = param0 & 1 + DefaultWidgetRenderer.field_q;
          stackIn_5_0 = true;
        }
        return stackIn_5_0;
    }

    public static void releaseStatics(byte param0) {
        if (param0 <= 106) {
          return;
        }
        field_l = null;
    }

    final static String getLoginNamePrefill(int param0) {
        String var1 = "";
        if (FridgeScreen.field_e != null) {
          var1 = FridgeScreen.field_e.getAccountIdentifier(1);
        }
        if (var1.length() == 0) {
          var1 = TileDamageParticleCloud.getLocalPlayerDisplayNameOrEmpty((byte) -82);
        }
        if (param0 > 14) {
          if (var1.length() == 0) {
            var1 = NetworkArchiveRequest.field_t;
          }
          return var1;
        }
        String var2 = (String) null;
        ClientModeAndKeyboardState.containsNonAlphanumericCharacters((String) null, (byte) -3);
        if (var1.length() == 0) {
          var1 = NetworkArchiveRequest.field_t;
        }
        return var1;
    }

    final static boolean containsNonAlphanumericCharacters(String param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = BachelorFridge.field_y;
        try {
          if (param1 != 63) {
            ClientModeAndKeyboardState.releaseStatics((byte) -125);
          }
          for (var2_int = 0; param0.length() > var2_int; var2_int++) {
            var3 = param0.charAt(var2_int);
            if (!FridgeDoorArtworkAndPackedState.isAsciiLetter(-130697146, (char) var3) &&
              !MiniCreatureStatsPanel.isAsciiDigit((char) var3, 48)) {
              return true;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("kaa.B(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
