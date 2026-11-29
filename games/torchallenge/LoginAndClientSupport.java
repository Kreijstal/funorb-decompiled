/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginAndClientSupport {
    static Sprite field_a;
    static int field_d;
    static long field_e;
    static TowerProjectionAndSpriteState field_c;
    static String field_b;

    final static void writeEncryptedCredentialPayload(java.math.BigInteger param0, byte param1, PacketBuffer param2, java.math.BigInteger param3, PacketBuffer param4) {
        try {
          DelayedGamePacket.writeHybridEncryptedPayload(0, param4, 0, param2.payload, param2.position, param3, param0);
          if (param1 != -105) {
            MusicTrack var6 = (MusicTrack) null;
            LoginAndClientSupport.transitionToMusicTrack(true, 15, (MusicTrack) null, true, -63);
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ac.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    final static FrameTimer createGameClock(boolean param0) {
        if (!param0) {
          return (FrameTimer) null;
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    final static void resetArchiveConnectionErrors(int param0) {
        if (param0 >= -106) {
          return;
        }
        ArchiveAndInterfaceSupport.field_d.field_h = 0;
        ArchiveAndInterfaceSupport.field_d.field_b = 0;
    }

    final static void transitionToMusicTrack(boolean param0, int param1, MusicTrack param2, boolean param3, int param4) {
        RuntimeException var5 = null;
        CrossfadingMidiPcmStream stackIn_2_0;
        int stackIn_2_1;
        int stackIn_2_2;
        int stackIn_2_3;
        boolean stackIn_3_4 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          stackIn_2_0 = SectorCacheStore.field_d;
          stackIn_2_1 = 12048;
          stackIn_2_2 = 1000000;
          stackIn_2_3 = param1;
          stackIn_3_4 = !(param3);
          ((CrossfadingMidiPcmStream) (Object) stackIn_2_0).switchTrack(stackIn_2_1, stackIn_2_2, stackIn_2_3, stackIn_3_4, param4, param2);
          if (!param0) {
            return;
          }
          field_e = -106L;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("ac.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 <= -50) {
          field_c = null;
          field_a = null;
          return;
        }
        MusicTrack var2 = (MusicTrack) null;
        LoginAndClientSupport.transitionToMusicTrack(true, -1, (MusicTrack) null, true, -127);
        field_c = null;
        field_a = null;
    }

    final static LoginCredentials createLoginCredentials(long param0, String param1, int param2, String param3, boolean param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        AlternateNumericLoginCredentials stackIn_6_0 = null;
        EmailLoginCredentials stackIn_8_0 = null;
        NumericLoginCredentials stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 0L &&
            param1 != null) {
            stackIn_8_0 = new EmailLoginCredentials(param1, param3);
            return (LoginCredentials) ((Object) stackIn_8_0);
          }
          if (param4) {
            stackIn_6_0 = new AlternateNumericLoginCredentials(param0, param3);
            return (LoginCredentials) ((Object) stackIn_6_0);
          }
          var6_int = 63 / ((84 - param2) / 37);
          stackIn_10_0 = new NumericLoginCredentials(param0, param3);
          return (LoginCredentials) ((Object) stackIn_10_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("ac.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_b = "Achievements";
        field_c = new TowerProjectionAndSpriteState();
    }
}
