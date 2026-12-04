/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardEventState {
    private static int[] field_a;
    static int field_c;
    static String[] field_b;
    static String[] field_d;

    final static void showMasteryOrbOverview(int param0) {
        if (param0 != 1) {
          KeyboardEventState.resetStaticState((byte) 39);
        }
        QuickChatPhraseDefinition.field_y = -1;
        MusicPatchEnvelope.field_k = true;
        ScrollableWidgetContainer var4 = SpriteAnimation.field_o;
        ScrollableWidgetContainer var5 = var4;
        SpriteAnimation.field_o.field_N = false;
        var5.field_w = false;
        KeyboardInput.field_e.field_N = true;
        ScrollableWidgetContainer var2 = KeyboardInput.field_e;
        var2.field_w = true;
    }

    public static void resetStaticState(byte param0) {
        if (param0 != -67) {
          field_c = 97;
        }
        field_a = null;
        field_d = null;
        field_b = null;
    }

    static {
        int var0 = 0;
        int var1 = 0;
        int stackIn_7_0 = 0;
        int var2;
        int var3;
        long var4;
        long var6;
        field_a = new int[98304];
        for (var0 = 92682; var0 >= 46341; var0--) {
          var6 = (long)(1 + (var0 << 1));
          var4 = (long)((var0 << 1) - 1);
          var2 = (int)(-32768L + (var4 * var4 >> 18));
          var3 = (int)(-32768L + (var6 * var6 >> 18));
          if (var3 >= field_a.length) {
            var3 = -1 + field_a.length;
          }
          stackIn_7_0 = (var2 >= 0) ? var2 : 0;
          for (var1 = stackIn_7_0; var1 <= var3; var1++) {
            field_a[var1] = var0;
          }
        }
        field_d = new String[]{null, "When a raider encounters a trap, one of several things may happen. The raider may be able to <%highlight>disarm</col> the trap without triggering it - (if your raider's <%sneak> roll beats that of the room's <%detect>).<br><br>If they are unable to <%highlight>disarm</col> it, the trap will be triggered, but an agile <%raider> (that wins a <%dodge> roll against the <%trap>'s <%snare>) may be able to avoid injury. Otherwise, it will be subject to the effects of the trap.<br><br><%command>Click the shield icon (at the bottom-right) to attempt to disarm this trap.</command>"};
        field_c = 0;
        field_b = new String[]{"6M Crew Member", "Victorius Ultima", "Crystal Monarch", "Starship Commando", "Relentless 2", "Mega Champion", "Insane Pilot", "Master of Magic", "Arch Mage", "Stench of Corruption"};
    }
}
