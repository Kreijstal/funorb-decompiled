/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxRenderer implements WidgetRenderer {
    static int field_c;
    static RgbSprite field_b;
    static String field_e;
    static String field_a;
    static int field_d;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 > -41) {
          field_b = (RgbSprite) null;
          field_e = null;
          field_b = null;
          return;
        }
        field_e = null;
        field_b = null;
    }

    public final void paintWidget(byte param0, UiWidget param1, int param2, int param3, boolean param4) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        RgbSprite var8 = null;
        try {
          if (param0 != 34) {
            field_b = (RgbSprite) null;
          }
          var6_int = param1.field_q + param2;
          var7 = param3 + param1.field_v;
          DualLinkNode.drawBeveledFrame(param0 ^ 32, var6_int, param1.field_x, param1.field_s, var7);
          var8 = MembershipStartupResources.field_c[1];
          if (param1 instanceof InteractiveWidget &&
            ((InteractiveWidget) (param1)).field_E) {
            var8.drawAdditive(var6_int + (1 + (-var8.field_E + param1.field_x >> 1)), 1 + var7 + (-var8.field_G + param1.field_s >> 1), 256);
          }
          if (!param1.isFocused((byte) 28)) {
            return;
          }
          NetworkGameClient.drawClippedDottedRectangle(2 + var6_int, -4 + param1.field_s, param1.field_x - 4, var7 + 2, param0 - 33);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_12_0 = var6;
          stackIn_12_1 = new StringBuilder().append("dk.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static VolumeAdjustedMusicTrack loadMusicTrackWithVolume(int param0, int param1, String param2) {
        MusicTrack var3 = null;
        RuntimeException var3_ref = null;
        VolumeAdjustedMusicTrack stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = MusicTrack.load(ArchiveLoadStep.field_t, "", param2);
          DungeonTileState.preloadMusicTrackSamples(param1 ^ param1, var3);
          stackIn_1_0 = new VolumeAdjustedMusicTrack(var3, param0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_4_0 = var3_ref;
          stackIn_4_1 = new StringBuilder().append("dk.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    static {
        field_e = "You do not meet the requirements for the title of <%0>.";
        field_a = "Large, hairy humanoid with a jutting lower jaw, ramshackle plate armour and a two-handed hammer. Ogres are forever hungry, but luckily for them, they can eat almost anything.";
    }
}
