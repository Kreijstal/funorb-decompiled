/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreRequestAndHudAssets {
    static RgbSprite field_b;
    static RgbSprite[] field_a;
    static RgbSprite field_c;

    final static int computeCrc32Prefix(int param0, int param1, byte[] param2) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 31465) {
            stackIn_4_0 = StrongReferenceCacheEntry.computeCrc32(0, -109, param2, param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = -46;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("pi.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 != 0) {
          HighscoreRequestAndHudAssets.clearStaticReferences(-10);
          field_c = null;
          return;
        }
        field_c = null;
    }

    final static PendingHighscoreLookup getOrRequestHighscores(int param0, int param1, int param2, int param3, int param4) {
        int var6 = HostileSpawn.field_I ? 1 : 0;
        PendingHighscoreLookup var5 = (PendingHighscoreLookup) (AudioPresetFader.field_p.beginForward(-23));
        while (var5 != null) {
          if (~param3 == ~var5.field_j) {
            return var5;
          }
          var5 = (PendingHighscoreLookup) (AudioPresetFader.field_p.nextForward(12684));
        }
        PendingHighscoreLookup var7 = new PendingHighscoreLookup();
        if (param1 == 6413) {
          var7.field_q = param0;
          var7.field_j = param3;
          var7.field_h = param4;
          AudioPresetFader.field_p.addLast(var7, 112);
          MissionSelectionAndResourceAccess.writeLeaderboardRequest(param2, var7, param1 + 746031541);
          return var7;
        }
        field_b = (RgbSprite) null;
        var7.field_q = param0;
        var7.field_j = param3;
        var7.field_h = param4;
        AudioPresetFader.field_p.addLast(var7, 112);
        MissionSelectionAndResourceAccess.writeLeaderboardRequest(param2, var7, param1 + 746031541);
        return var7;
    }

    static {
        field_a = new RgbSprite[3];
    }
}
